package com.egao.common.module.workLog.entity.vo;

import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * 
 * </p>
 *
 * @author shu
 * @since 2025-03-09
 */
@Data
public class WorkLogItemVO implements Serializable {

    private static final long serialVersionUID = 1L;

    private Integer id;

    private Integer logId;

    private String type;

    private Integer userId;

    private String content;

    private Integer userDepartment;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date updateTime;

    private Integer annualPlanId;

    private String remark;

    /**
     * vo
     */
    private String annualPlanTitle;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date planStartTime;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date planEndTime;
}
