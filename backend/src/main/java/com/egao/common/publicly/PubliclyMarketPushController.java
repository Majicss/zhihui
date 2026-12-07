package com.egao.common.publicly;

import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.egao.common.core.web.JsonResult;
import com.egao.common.module.marketPush.entity.MarketPush;
import com.egao.common.module.marketPush.entity.MarketPushRecord;
import com.egao.common.module.marketPush.service.MarketPushRecordService;
import com.egao.common.module.marketPush.service.MarketPushService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Date;

/**
 * @author lym
 * @date 2024/5/28 21:55
 */
@Api(tags = "公开就业推送信息")
@RestController
@RequestMapping("${api}")
public class PubliclyMarketPushController {

    @Autowired
    private MarketPushService marketPushService;
    @Autowired
    private MarketPushRecordService marketPushRecordService;

    @ApiOperation("详情")
    @GetMapping("/publicly/market-push/get")
    public JsonResult get(Integer id, String xh) {
        if (id == null) {
            return JsonResult.error("参数异常");
        }

        MarketPush marketPush = marketPushService.getById(id);
        if (marketPush == null) {
            return JsonResult.error("信息不存在");
        }

//        marketPushRecordService.update(new LambdaUpdateWrapper<MarketPushRecord>()
//                .set(MarketPushRecord::getReadState, "0")
//                .set(MarketPushRecord::getReadTime, new Date())
//                .eq(MarketPushRecord::getMarketPushId, id)
//                .eq(MarketPushRecord::getXh, xh)
//        );


//        return JsonResult.ok().setData(marketPush);
        return JsonResult.ok()
                .setData(marketPush)
                .put("startTime", System.currentTimeMillis())
                .put("marketPushId", id)
                .put("xh", xh);
    }

    @ApiOperation("标记为已读")
    @PostMapping("/publicly/market-push/mark-as-read")
    public JsonResult markAsRead(
            @RequestParam Integer marketPushId,
            @RequestParam String xh,
            @RequestParam Long startTime         // 前端传入的开始时间
    ) {
        // 1. 参数校验
        if (marketPushId == null || xh == null || startTime == null) {
            return JsonResult.error("参数异常");
        }

//        // 2. 计算阅读时长（毫秒）
//        long readDuration = System.currentTimeMillis() - startTime;
//        boolean isRead = readDuration > 20 * 1000;
//
//        // 3. 仅当阅读达标时更新状态
//        if (isRead) {
//            marketPushRecordService.update(new LambdaUpdateWrapper<MarketPushRecord>()
//                    .set(MarketPushRecord::getReadState, "0")
//                    .set(MarketPushRecord::getReadTime, new Date())
//                    .eq(MarketPushRecord::getMarketPushId, marketPushId)
//                    .eq(MarketPushRecord::getXh, xh)
//            );
//            return JsonResult.ok("标记成功");
//        } else {
//            return JsonResult.error("阅读时间不足20秒");
//        }

        // 2. 直接更新为已读状态（后端除时长校验逻辑）
        marketPushRecordService.update(new LambdaUpdateWrapper<MarketPushRecord>()
                .set(MarketPushRecord::getReadState, "0")       // "0"表示已读
                .set(MarketPushRecord::getReadTime, new Date()) // 记录当前时间
                .eq(MarketPushRecord::getMarketPushId, marketPushId)
                .eq(MarketPushRecord::getXh, xh)
        );

        return JsonResult.ok("标记成功");
    }

}
