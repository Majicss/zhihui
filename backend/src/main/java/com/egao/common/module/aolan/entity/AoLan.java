package com.egao.common.module.aolan.entity;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * 奥兰表对象
 *
 * @author lym
 */
@ApiModel(description = "奥兰表")
@Data
public class AoLan {

    @ApiModelProperty("毕业年份")
    private Integer yearId;

    @ApiModelProperty("院系代码")
    private String xdm;
    @ApiModelProperty("班级号码")
    private String bjhm;
    @ApiModelProperty("学号")
    private String xh;
    @ApiModelProperty("姓名")
    private String xm;
    @ApiModelProperty("毕业去向分类代码")
    private String byqxfldm;
    @ApiModelProperty("档案托管去向代码")
    private String datgqxdm;
    @ApiModelProperty("毕业去向代码")
    private String byqxdm;
    @ApiModelProperty("报到证签发类别代码")
    private String bdzqflbdm;
    @ApiModelProperty("单位名称")
    private String dwmc;
    @ApiModelProperty("单位代码")
    private String dwdm;
    @ApiModelProperty("单位隶属部门代码")
    private String dwlsbmdm;
    @ApiModelProperty("单位所在地代码")
    private String dwszddm;
    @ApiModelProperty("单位性质代码")
    private String dwxzdm;
    @ApiModelProperty("就业状况代码")
    private String jyzkdm;
    @ApiModelProperty("就业类别代码")
    private String jylbdm;
    @ApiModelProperty("未就业类别代码")
    private String wjylbdm;
    @ApiModelProperty("扩展项1")
    private String kzx1;
    @ApiModelProperty("扩展性5")
    private String kzx5;
    @ApiModelProperty("录取院校代码")
    private String lqyxdm;
    @ApiModelProperty("单位组织机构")
    private String dwzzjg;
    @ApiModelProperty("单位行业代码")
    private String dwhydm;
    @ApiModelProperty("工作职位类别代码")
    private String gzzwlbdm;
    @ApiModelProperty("实际所在地代码")
    private String sjdwszddm;
    @ApiModelProperty("湖北重点产业代码")
    private String hbzdcydm;
    @ApiModelProperty("派遣报到证号")
    private String pqbdzh;
    @ApiModelProperty("派遣时间")
    private String pqsj;
    @ApiModelProperty("审核意见")
    private String shyj;
    @ApiModelProperty("单位地址")
    private String dwdz;
    @ApiModelProperty("单位邮政编码")
    private String dwyzbm;
    @ApiModelProperty("单位联系人")
    private String dwlxr;
    @ApiModelProperty("单位联系方式")
    private String dwlxfs;
    @ApiModelProperty("档案转递单位名称")
    private String daclqk;
    @ApiModelProperty("档案转递地址")
    private String dazddz;
    @ApiModelProperty("档案转递邮编")
    private String dazdyb;
    @ApiModelProperty("档案转递电话")
    private String dazddh;
    @ApiModelProperty("户口去向")
    private String hkqx;
    @ApiModelProperty("获取途径代码")
    private String hqtjdm;
    @ApiModelProperty("月薪等级代码")
    private String yxdjdm;
    @ApiModelProperty("签约满意度代码")
    private String qymyddm;
    @ApiModelProperty("工作专业相关度代码")
    private String gzzyxgdm;
    @ApiModelProperty("人职匹配代码")
    private String rzppdm;
    @ApiModelProperty("获得offer数量代码")
    private String hdodsldm;
    @ApiModelProperty("就业工作满意度代码")
    private String jygzmyddm;
    @ApiModelProperty("协议书")
    private Integer ckXys;
    @ApiModelProperty("生源地托管")
    private Integer ckSydtg;
    @ApiModelProperty("省就业中心托管")
    private Integer ckSbbtg;
    @ApiModelProperty("省人才托管")
    private Integer ckSrctg;
    @ApiModelProperty("武汉市人才托管")
    private Integer ckWhsrctg;
    @ApiModelProperty("其他人才机构接收函")
    private Integer qtrcjgjsh;
    @ApiModelProperty("出国证明、国外大学录取通知书或护照复印件")
    private Integer ckCgzm;
    @ApiModelProperty("国内大学录取通知书")
    private Integer ckSxcl;
    @ApiModelProperty("灵活就业材料证明")
    private Integer ckJyzm;
    @ApiModelProperty("操作时间")
    private String czsj;
    @ApiModelProperty("辅导员审批")
    private Integer fdysp;
    @ApiModelProperty("辅导员姓名")
    private String fdy;
    @ApiModelProperty("辅导员审批时间")
    private String fdyspsj;
    @ApiModelProperty("院系审批状态")
    private Integer yxsp;
    @ApiModelProperty("院系审批人")
    private String yxspr;
    @ApiModelProperty("院系审批时间")
    private String yxspsj;
    @ApiModelProperty("校级审批")
    private Integer xjsp;
    @ApiModelProperty("校级审批人")
    private String xjspr;
    @ApiModelProperty("校级审批时间")
    private String xjspsj;
    @ApiModelProperty("专业代码")
    private String zydm;

    @ApiModelProperty(value = "留学国家/地区", notes = "长度50")
    private String lxgjordq;
    @ApiModelProperty(value = "留学院校外文名称", notes = "长度300")
    private String lxyxwwmc;
    @ApiModelProperty(value = "留学专业中文名称", notes = "长度100")
    private String lxzyzwmc;
    @ApiModelProperty(value = "留学专业外文名称", notes = "长度300")
    private String lxzywwmc;
    @ApiModelProperty(value = "留学学历代码", notes = "长度2")
    private String xlzwmcdm;

    @ApiModelProperty("户口迁转类型")
    private String hkqzlxdm;
    @ApiModelProperty("户口迁转所在地")
    private String hkqzszddm;

}
