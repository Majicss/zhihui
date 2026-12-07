package com.egao.common.module.student.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.egao.common.core.web.PageParam;
import com.egao.common.module.student.entity.StudentRecord;

import java.util.List;

/**
 * 学生记录服务接口
 * @author lym
 */
public interface StudentRecordService extends IService<StudentRecord> {

    /**
     * 查询分页 创建时间倒序
     * @param page StudentRecord
     * @return 集合
     */
    List<StudentRecord> listPage(PageParam<StudentRecord> page);
}
