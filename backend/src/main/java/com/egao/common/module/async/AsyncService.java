package com.egao.common.module.async;

import com.egao.common.module.aolan.service.AoLanService;
import com.egao.common.module.recommendation.service.PositionRecommendService;
import com.egao.common.module.student.entity.Student;
import com.egao.common.module.student.entity.StudentSign;
import com.egao.common.module.student.entity.StudentSignSet;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.AsyncResult;
import org.springframework.stereotype.Service;

import java.util.concurrent.Future;

@Service
@Slf4j
public class AsyncService {

    @Autowired
    private AoLanService aoLanService;

    @Autowired
    private ApplicationContext applicationContext;

    @Async
    public Future<String> aolanAfterForCollege(StudentSignSet studentSignSet, StudentSign studentSign, Student student){
        if (0 == studentSignSet.getAoLan()) {
            aoLanService.insert(studentSign);
        }
        if (0 != studentSignSet.getAoLan()) {
            boolean b = aoLanService.verify(student.getYearId(), student.getXh());
            if (!b) {
                aoLanService.insert(studentSign);
            }
        }
        return new AsyncResult<>("奥兰异步任务执行完成");
    }

    @Async
    public Future<String> aolanDelete(Student student) {
        aoLanService.delete(student.getYearId(), student.getXh());
        return new AsyncResult<>("奥兰异步任务执行完成");
    }

    /**
     * 学生提交就业意愿后，异步触发岗位推荐计算
     * 通过 ApplicationContext 懒加载获取 PositionRecommendService，避免循环依赖
     */
    @Async
    public Future<String> triggerPositionRecommendAfterIntenSubmit(Integer userId) {
        try {
            PositionRecommendService svc = applicationContext.getBean(PositionRecommendService.class);
            long start = System.currentTimeMillis();
            svc.recommendPositions(userId, null);
            log.info("学生 {} 提交意愿后推荐计算完成，耗时 {}ms", userId, System.currentTimeMillis() - start);
        } catch (Exception e) {
            log.error("学生 {} 推荐计算异常: {}", userId, e.getMessage(), e);
        }
        return new AsyncResult<>("推荐触发完成");
    }
}