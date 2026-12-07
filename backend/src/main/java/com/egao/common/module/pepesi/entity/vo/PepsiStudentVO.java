package com.egao.common.module.pepesi.entity.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

/**
 * @author pyx
 */
@Data
public class PepsiStudentVO implements Serializable {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty("学生事项id")
    private Integer id;

    @ApiModelProperty("事项id")
    private Integer pepsiId;

    @ApiModelProperty("父id")
    private Integer parentPepsiId;

    @ApiModelProperty("标题")
    private String title;

    @ApiModelProperty(value = "是否完成",notes = " 0完成 1未完成")
    private Integer finishState;

    @ApiModelProperty("排序")
    private Integer sort;

    @ApiModelProperty(value = "是否需要上传",notes = "0需要 1不需要")
    private Integer uploadState;

    @ApiModelProperty("备注")
    private String remarks;

    @ApiModelProperty("文件一名称")
    private String fileNameOne;

    @ApiModelProperty("文件一地址")
    private String fileUrlOne;

    @ApiModelProperty("文件二名称")
    private String fileNameSecond;

    @ApiModelProperty("文件二地址")
    private String fileUrlSecond;

    @ApiModelProperty("文件集合")
    private List<HashMap<String,String>> listFile;

    @ApiModelProperty("更新时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm")
    private Date updateTime;

    @ApiModelProperty("修改状态时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm")
    private Date changeTime;

    @ApiModelProperty("字段是否有效 0无效 1有效")
    private Integer valid;

}
