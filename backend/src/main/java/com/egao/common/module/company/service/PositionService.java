package com.egao.common.module.company.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.egao.common.core.web.JsonResult;
import com.egao.common.core.web.PageParam;
import com.egao.common.module.company.entity.Company;
import com.egao.common.module.company.entity.Position;
import com.egao.common.module.company.entity.vo.PositionFormVO;
import com.egao.common.module.company.entity.vo.PositionListVO;

import java.util.List;

/**
 * 职位信息(Recruit)表服务接口
 * @author dl
 */
public interface PositionService extends IService<Position> {

    /**
     * 职位列表查询
     * @param pageParam 分页对象
     * @return PositionListVO 职位列表VO
     */
    List<PositionListVO> listPage(PageParam<PositionListVO> pageParam);
    /**
     * 添加职位
     * @param positionFormVO 职位表单
     * @return JsonResult 结果对象
     */
    JsonResult savePosition(PositionFormVO positionFormVO);
    /**
     * 修改职位
     * @param positionFormVO 职位表单
     * @return JsonResult 结果对象
     */
    JsonResult updatePosition(PositionFormVO positionFormVO);
    /**
     * 修改职位状态
     * @param positionFormVO 职位表单
     * @return JsonResult 结果对象
     */
    JsonResult updatePositionState(PositionFormVO positionFormVO);
    /**
     * 查询职位详情
     * @param id 职位编号
     * @return JsonResult 结果对象
     */
    JsonResult detail(Integer id);
    /**
     * 查询单位所有有效职位
     * @param loginUserId 用户编号
     * @return JsonResult 职位集合
     */
    JsonResult list(Integer loginUserId);
    /**
     * 根据用户编号查询单位编号
     * @param userId 用户编号
     * @return Company 单位信息
     */
    Company getCompanyByUserId(Integer userId);
    /**
     * 根据单位编号查询职位
     * @param companyId 单位编号
     * @return List<Position> 职位集合
     */
    List<Position> getPositionByCompanyId(Integer companyId);

    /**
     * 根据职位编号查询职位
     * @param ids 编号
     * @return List<Position> 职位集合
     */
    List<Position> getPositionByIds(String ids);

    /**
     * 根据职位招聘数量
     * @return List<Position> 职位集合
     */
    List<Position> getPositionNumber();


    /**
     * 获取学信网字典映射
     * 该方法用于获取字典数据映射，以便在系统中使用
     * @return JsonResult 包含字典映射数据的JsonResult对象
     */
    JsonResult getChsiDictMap();

    /**
     * 上传添加职位信息至学信网
     * 该方法用于上传新的职位信息，职位由其ID标识
     * @param id 要添加的职位的ID
     * @return JsonResult 表示添加操作结果的JsonResult对象
     */
    JsonResult uploadAddPosition(Integer id);

    /**
     * 上传更新职位信息至学信网
     * 该方法用于上传更新后的职位信息，职位由其ID标识
     * @param id 要更新的职位的ID
     * @return JsonResult 表示更新操作结果的JsonResult对象
     */
    JsonResult uploadUpdatePosition(Integer id);

    /**
     * 上传下线职位信息至学信网
     * 该方法用于上传并下线职位信息，职位由其ID标识下线意味着职位不再可用或显示
     * @param id 要下线的职位的ID
     * @return JsonResult 表示下线操作结果的JsonResult对象
     */
    JsonResult uploadOfflinePosition(Integer id);




    List<Integer> uploadOldPositions(PageParam<Position> pageParam);


    JsonResult uploadFailed();

}
