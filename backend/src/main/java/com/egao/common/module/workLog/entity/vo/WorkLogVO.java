package com.egao.common.module.workLog.entity.vo;


import com.egao.common.module.workLog.entity.WorkLogItem;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
public class WorkLogVO {

    private static final long serialVersionUID = 1L;

    /**model字段
     **/
    private Integer id;

    private Integer userId;

    private Integer createUser;

    private Integer updateUser;

    private Integer userDepartment;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date updateTime;

    /**
     * vo字段
     */
    private String userCode;

    private String createUserCode;

    private String updateUserCode;

    private String userName;

    private String createUserName;

    private String updateUserName;

    private List<WorkLogItemVO> items;

    private List<Integer> delItems;

}
