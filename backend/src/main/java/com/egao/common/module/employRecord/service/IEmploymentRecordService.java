package com.egao.common.module.employRecord.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.egao.common.core.web.JsonResult;
import com.egao.common.core.web.PageResult;
import com.egao.common.module.employRecord.entity.EmployRecordParam;
import com.egao.common.module.employRecord.entity.EmployRecordVO;
import com.egao.common.module.employRecord.entity.EmploymentRecord;
import com.egao.common.core.web.PageParam;


/**
 * 学生就业台账表 服务接口
 * @author Athrun
 */
public interface IEmploymentRecordService extends IService<EmploymentRecord> {

    /**
     * 查询学生就业台账表列表-学校
     * @param param
     * @return List<EmploymentRecordVO>
     */
    JsonResult exportSchool(EmployRecordParam param);

    /**
     * 查询学生就业台账表列表-学校
     * @param param
     * @return List<EmploymentRecordVO>
     */
    JsonResult exportCollege(EmployRecordParam param);

    /**
     * 查询学生就业台账表列表-学校
     * @param page
     * @return PageResult<EmploymentRecordVO>
     */
    PageResult<EmployRecordVO> listAdmin(PageParam<EmployRecordVO> page);

    /**
     * 查询学生就业台账表列表-学院
     * @param page
     * @return PageResult<EmploymentRecord>
     */
    PageResult<EmployRecordVO> listCollege(PageParam<EmployRecordVO> page);

    /**
     * 查询学生就业台账表列表
     * @param page
     * @return PageResult<EmploymentRecord>
     */
    PageResult<EmploymentRecord> list(PageParam<EmploymentRecord> page);

    /**
     * 查询当前学生就业台账表信息
     * @param
     * @return JsonResult
     */
    JsonResult read();

    /**
     * 根据id查询单个学生就业台账表信息
     * @param id 学生就业台账表id
     * @return JsonResult
     */
    JsonResult read(Integer id);

    /**
     * 添加学生就业台账表
     * @param model 学生就业台账表信息
     * @return JsonResult
     */
    JsonResult add(EmploymentRecord model);

    /**
     * 修改学生就业台账表信息
     * @param model 学生就业台账表信息
     * @return JsonResult
     */
    JsonResult update(EmploymentRecord model);

    /**
     * 根据ids删除学生就业台账表
     * @param ids 学生就业台账表ids
     * @return JsonResult
     */
    JsonResult delete(Integer[] ids);

}