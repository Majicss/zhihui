package com.egao.common.module.recommendation.client;

import cn.hutool.core.util.StrUtil;
import cn.hutool.http.HttpRequest;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * 调用独立 Python 岗位匹配模型服务（见仓库根目录 job-match-service）。
 * 大列表按 chunk 分多次请求，避免 CPU 推理超时。
 */
@Slf4j
@Component
public class JobMatchModelClient {

    @Value("${model.job-match.enabled:false}")
    private boolean enabled;

    @Value("${model.job-match.base-url:}")
    private String baseUrl;

    /** 单次 HTTP 超时（毫秒）；CPU 批量推理建议 ≥60s */
    @Value("${model.job-match.timeout-ms:120000}")
    private int timeoutMs;

    /** 每次 POST 携带的岗位条数，减小单次推理耗时 */
    @Value("${model.job-match.chunk-size:25}")
    private int chunkSize;

    public boolean isConfigured() {
        return enabled && StrUtil.isNotBlank(baseUrl);
    }

    /**
     * @param studentText 学生侧拼接文本
     * @param jobsOrdered positionId -> job_text，顺序与批量推理一致
     * @return positionId -> 模型分（0-100）；失败或未启用时返回 empty map（部分 chunk 失败时可能为部分结果）
     */
    public Map<Integer, BigDecimal> scoreBatch(String studentText, LinkedHashMap<Integer, String> jobsOrdered) {
        Map<Integer, BigDecimal> out = new LinkedHashMap<>();
        if (!isConfigured() || jobsOrdered.isEmpty()) {
            return out;
        }
        int step = Math.max(1, chunkSize);
        List<Map.Entry<Integer, String>> entries = new ArrayList<>(jobsOrdered.entrySet());
        for (int i = 0; i < entries.size(); i += step) {
            LinkedHashMap<Integer, String> sub = new LinkedHashMap<>();
            int end = Math.min(i + step, entries.size());
            for (int j = i; j < end; j++) {
                Map.Entry<Integer, String> e = entries.get(j);
                sub.put(e.getKey(), e.getValue());
            }
            Map<Integer, BigDecimal> part = postScoreChunk(studentText, sub);
            out.putAll(part);
        }
        return out;
    }

    private Map<Integer, BigDecimal> postScoreChunk(String studentText, LinkedHashMap<Integer, String> jobs) {
        Map<Integer, BigDecimal> out = new LinkedHashMap<>();
        String url = StrUtil.removeSuffix(baseUrl.trim(), "/") + "/job-match/score";
        JSONObject body = JSONUtil.createObj();
        body.set("student_text", studentText == null ? "" : studentText);
        JSONArray arr = JSONUtil.createArray();
        for (Map.Entry<Integer, String> e : jobs.entrySet()) {
            JSONObject item = JSONUtil.createObj();
            item.set("position_id", e.getKey());
            item.set("job_text", e.getValue() == null ? "" : e.getValue());
            arr.add(item);
        }
        body.set("jobs", arr);

        try {
            String resp = HttpRequest.post(url)
                    .header("Content-Type", "application/json; charset=UTF-8")
                    .body(body.toString())
                    .timeout(timeoutMs)
                    .execute()
                    .body();
            if (StrUtil.isBlank(resp)) {
                log.warn("job-match API empty response (chunk size={})", jobs.size());
                return out;
            }
            JSONObject json = JSONUtil.parseObj(resp);
            JSONArray scores = json.getJSONArray("scores");
            if (scores == null) {
                log.warn("job-match API missing scores (chunk size={}): {}", jobs.size(), resp);
                return out;
            }
            for (int i = 0; i < scores.size(); i++) {
                JSONObject one = scores.getJSONObject(i);
                Integer pid = one.getInt("position_id");
                BigDecimal ms = one.getBigDecimal("model_score");
                if (pid != null && ms != null) {
                    out.put(pid, ms.setScale(2, RoundingMode.HALF_UP));
                }
            }
        } catch (Exception e) {
            log.warn("job-match API chunk failed (size={}, timeoutMs={}): {}", jobs.size(), timeoutMs, e.getMessage());
        }
        return out;
    }
}
