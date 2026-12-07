package com.egao.common.core.utils;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

import com.egao.common.module.student.constants.StudentResumeConstants;
import com.egao.common.module.student.entity.vo.StudentResumeItemVO;
import com.egao.common.module.student.entity.vo.StudentResumeVO;
import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.Image;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.BaseFont;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;


/**
 * itextPDF
 *
 * @author warmwind
 */

public class PdfUtil {

    public static final String splitVline = " | ";

    private static final String FONT_PATH = "H:\\website\\program\\service\\ttf\\";
    //private static final String FONT_PATH = "D:\\components\\ttf\\";


    //判断是否为16进制颜色
    public static boolean isHexColor(String color) {
        String HEX_PATTERN = "[0-9A-Fa-f]+";
        return color != null && color.length() == 6 && color.matches(HEX_PATTERN);
    }

    /**
     * 设置字体，及大小
     *
     * @param size
     * @param style
     * @return
     * @throws DocumentException
     * @throws IOException
     */
    public static Font myfont(float size, int style) throws DocumentException, IOException {
        BaseFont bfChinese = BaseFont.createFont(FONT_PATH + "simsun.ttf", BaseFont.IDENTITY_H, BaseFont.NOT_EMBEDDED);
        com.itextpdf.text.Font myFont = new com.itextpdf.text.Font(bfChinese, size, style);
        return myFont;
    }

    //将16进制颜色转换为Color对象
    public static BaseColor myColor(String hexColor) {
        hexColor = hexColor.replace("#", "");
        if (hexColor.length() == 3) {
            hexColor = hexColor + hexColor;
        }
        if (!isHexColor(hexColor)) {
            hexColor = "ffffff";
        }
        int r = Integer.valueOf(hexColor.substring(0, 2), 16);
        int g = Integer.valueOf(hexColor.substring(2, 4), 16);
        int b = Integer.valueOf(hexColor.substring(4, 6), 16);
        return new BaseColor(r, g, b);
    }

    public static Font myfont(float size, int style, String color) throws DocumentException, IOException {
        BaseFont bfChinese = BaseFont.createFont(FONT_PATH + "simsun.ttf", BaseFont.IDENTITY_H, BaseFont.NOT_EMBEDDED);
        com.itextpdf.text.Font myFont = new com.itextpdf.text.Font(bfChinese, size, style);
        myFont.setColor(myColor(color));
        return myFont;
    }

    public static Font defaultFont(float size, int style, String color) throws DocumentException, IOException {
        BaseFont bfChinese = BaseFont.createFont(FONT_PATH + "simsun.ttf", BaseFont.IDENTITY_H, BaseFont.NOT_EMBEDDED);
        com.itextpdf.text.Font myFont = new com.itextpdf.text.Font(bfChinese, size, style);
        myFont.setColor(myColor(color));
        return myFont;
    }

    /**
     * 标题一
     *
     * @param text
     * @return
     * @throws DocumentException
     * @throws IOException
     */
    private static Paragraph h1(String text) throws DocumentException, IOException {
        Paragraph p = new Paragraph(text, myfont(16, Font.BOLD));
        //p.setSpacingBefore(30f);
        return p;
    }

    /**
     * 带前导图的标题
     *
     * @param text 标题文字
     * @return
     * @throws Exception
     */
    public static PdfPTable add_headtitle_1(String text) throws Exception {
        PdfPTable table = new PdfPTable(2);
        // 实现单元格跨页显示
        table.setSplitLate(false);
        table.setSplitRows(true);
        //设置每列宽度比例
        int width_ht1[] = {2, 98};
        table.setWidths(width_ht1);
        table.getDefaultCell().setBorder(0);
        //带前导图(方法1)地址
        //String imagePath2 = "/home/hadoop/Pictures/line.png"; //图片为2px*11px
        //Image image21 = Image.getInstance(imagePath2);
        //带前导图(方法2)用Java画
        BufferedImage image = new BufferedImage(2, 11, BufferedImage.TYPE_INT_RGB);
        Graphics g = image.getGraphics();
        g.setColor(new Color(83, 202, 195)); // #53cac3
        g.fillRect(0, 0, 2, 11);
        Image image21 = Image.getInstance(image, null);

        PdfPCell cellHt1img = new PdfPCell();
        cellHt1img.setBorder(0);
        cellHt1img.setImage(image21);
        cellHt1img.setFixedHeight(1);
        cellHt1img.setPaddingTop(5);
        PdfPCell cellHt1Content = new PdfPCell(h1(text));
        cellHt1Content.setBorder(0);
        //cell21.setLeading(5, 1);
        table.addCell(cellHt1img);
        table.addCell(cellHt1Content);
        return table;
    }

    /**
     * 空行
     *
     * @return
     * @throws Exception
     */
    public static Paragraph blankRow() throws Exception {
        Paragraph blankRow = new Paragraph(20f, " ", myfont(20, Font.BOLD));
        return blankRow;
    }

    /**
     * 空行
     *
     * @param leading 行间距
     * @return
     * @throws Exception
     */
    public static Paragraph blankRow(float leading) throws Exception {
        Paragraph blankRow = new Paragraph(leading, " ", myfont(20, Font.BOLD));
        return blankRow;
    }

    public static PdfPCell add_cell(Object obj, float lead) throws Exception {
        PdfPCell cell = new PdfPCell(new Paragraph(obj + "", myfont(12, Font.NORMAL)));
        cell.setBorder(0);
        cell.setLeading(lead, 1);
        return cell;
    }

    public static PdfPCell add_cell(Object obj, String color, float lead) throws Exception {
        color = color == null ? "#000000" : color;
        PdfPCell cell = new PdfPCell(new Paragraph(obj + "", myfont(12, Font.NORMAL, color)));
        cell.setBorder(0);
        cell.setLeading(lead, 1);
        return cell;
    }

    public static PdfPCell add_cell(Object obj, TBCell tbCell) throws Exception {
        PdfPCell cell = new PdfPCell(new Paragraph(obj + "", myfont(tbCell.getFontSize(), tbCell.getFontStyle(), tbCell.getTextColor())));
        cell.setBorder(tbCell.getBorder());
        cell.setLeading(tbCell.getLead(), 1);
        if (tbCell.getBgcolor() != null && !"".equals(tbCell.getBgcolor())) {
            cell.setBackgroundColor(myColor(tbCell.getBgcolor()));
        }
        if (tbCell.getColspan() != 0) {
            cell.setColspan(tbCell.getColspan());
        }
        if (tbCell.getRowspan() != 0) {
            cell.setRowspan(tbCell.getRowspan());
        }
        if (tbCell.getBorderColor() != null && !"".equals(tbCell.getBorderColor())) {
            cell.setBorderColor(myColor(tbCell.getBorderColor()));
        }
        if (tbCell.getIndent() > 0) {
            cell.setIndent(tbCell.getIndent());
        }
        return cell;
    }

    public static PdfPCell add_cell_speace(TBCell tbCell) throws Exception {
        PdfPCell cell = new PdfPCell(new Paragraph(" ", myfont(tbCell.getFontSize(), tbCell.getFontStyle(), tbCell.getTextColor())));
        cell.setBorder(tbCell.getBorder());
        cell.setLeading(tbCell.getLead(), 1);
        if (tbCell.getBgcolor() != null && !"".equals(tbCell.getBgcolor())) {
            cell.setBackgroundColor(myColor(tbCell.getBgcolor()));
        }
        if (tbCell.getColspan() != 0) {
            cell.setColspan(tbCell.getColspan());
        }
        if (tbCell.getRowspan() != 0) {
            cell.setRowspan(tbCell.getRowspan());
        }
        if (tbCell.getBorderColor() != null && !"".equals(tbCell.getBorderColor())) {
            cell.setBorderColor(myColor(tbCell.getBorderColor()));
        }
        if (tbCell.getIndent() > 0) {
            cell.setIndent(tbCell.getIndent());
        }
        return cell;
    }

    /**
     * 工作经验主体方法
     *
     * @param doc Document对象
     * @throws Exception
     */
    public static void add_workExpTable(Document doc, StudentResumeItemVO studentResumeItemVO, String type) throws Exception {
        PdfPTable workExpTable = new PdfPTable(1);
        // 实现单元格跨页显示
        workExpTable.setSplitLate(false);
        workExpTable.setSplitRows(true);
        int workExpTableWidth[] = {100};
        workExpTable.setWidths(workExpTableWidth);
        workExpTable.getDefaultCell().setBorder(0);
        TBCell tbcs1 = TBCell.NEW().bgcolor("#FFFFFF").lead(5).borderColor("#FFFFFF").fontStyle(Font.BOLD);
        TBCell tbcs2 = TBCell.NEW().bgcolor("#FFFFFF").lead(10).borderColor("#FFFFFF").colspan(2).rowspan(1).fontStyle(Font.BOLD);
        TBCell tbcs4 = TBCell.NEW().bgcolor("#FFFFFF").lead(10).borderColor("#FFFFFF").colspan(2).rowspan(1).indent(20);
        TBCell tbcs5 = TBCell.NEW().bgcolor("#FFFFFF").lead(1).borderColor("#FFFFFF").colspan(2).rowspan(1);
        workExpTable.addCell(add_cell(studentResumeItemVO.getA2(), tbcs1));
        StringBuffer sbf = new StringBuffer();
        sbf.append(studentResumeItemVO.getA1());
        sbf.append(splitVline);
        sbf.append(studentResumeItemVO.getA3());
        workExpTable.addCell(add_cell(sbf.toString(), tbcs4));
        if (type.equals('0')) {
            workExpTable.addCell(add_cell("工作描述：", tbcs2));
        }
        if (type.equals('1')) {
            workExpTable.addCell(add_cell("项目描述：", tbcs2));
        }
        StringBuffer sbd = new StringBuffer();
        sbd.append(studentResumeItemVO.getContent());
        workExpTable.addCell(add_cell(sbd.toString(), tbcs4));
        workExpTable.addCell(add_cell_speace(tbcs5));
        doc.add(workExpTable);
        doc.add(blankRow(5));
    }

    /**
     * 校内职位
     *
     * @param doc Document对象
     * @throws Exception
     */
    public static void addPosition(Document doc, StudentResumeItemVO studentResumeItemVO) throws Exception {
        PdfPTable workExpTable = new PdfPTable(1);
        // 实现单元格跨页显示
        workExpTable.setSplitLate(false);
        workExpTable.setSplitRows(true);
        int workExpTableWidth[] = {100};
        workExpTable.setWidths(workExpTableWidth);
        workExpTable.getDefaultCell().setBorder(0);
        TBCell tbcs1 = TBCell.NEW().bgcolor("#FFFFFF").lead(5).borderColor("#FFFFFF").fontStyle(Font.BOLD);
        TBCell tbcs2 = TBCell.NEW().bgcolor("#FFFFFF").lead(10).borderColor("#FFFFFF").colspan(2).rowspan(1).fontStyle(Font.BOLD);
        TBCell tbcs4 = TBCell.NEW().bgcolor("#FFFFFF").lead(10).borderColor("#FFFFFF").colspan(2).rowspan(1).indent(20);
        TBCell tbcs5 = TBCell.NEW().bgcolor("#FFFFFF").lead(1).borderColor("#FFFFFF").colspan(2).rowspan(1);
        workExpTable.addCell(add_cell(studentResumeItemVO.getA2(), tbcs1));
        StringBuffer sbf = new StringBuffer();
        sbf.append(studentResumeItemVO.getA1());
        workExpTable.addCell(add_cell(sbf.toString(), tbcs4));
        workExpTable.addCell(add_cell("描述：", tbcs2));
        StringBuffer sbd = new StringBuffer();
        sbd.append(studentResumeItemVO.getContent());
        workExpTable.addCell(add_cell(sbd.toString(), tbcs4));
        workExpTable.addCell(add_cell_speace(tbcs5));
        doc.add(workExpTable);
        doc.add(blankRow(5));
    }

    /**
     * 项目经验主体
     *
     * @param doc Document对象
     * @throws Exception
     */
    private static void add_projectExpTable(Document doc) throws Exception {
        PdfPTable workExpTable = new PdfPTable(1);
        // 实现单元格跨页显示
        workExpTable.setSplitLate(false);
        workExpTable.setSplitRows(true);
        int workExpTableWidth[] = {100};
        workExpTable.setWidths(workExpTableWidth);
        workExpTable.getDefaultCell().setBorder(0);
        TBCell tbcs1 = TBCell.NEW().bgcolor("#FFFFFF").lead(5).borderColor("#FFFFFF").fontStyle(Font.BOLD);
        TBCell tbcs2 = TBCell.NEW().bgcolor("#FFFFFF").lead(10).borderColor("#FFFFFF").colspan(2).rowspan(1).fontStyle(Font.BOLD);
        TBCell tbcs3 = TBCell.NEW().bgcolor("#FFFFFF").lead(10).borderColor("#FFFFFF").colspan(2).rowspan(1);
        TBCell tbcs4 = TBCell.NEW().bgcolor("#FFFFFF").lead(10).borderColor("#FFFFFF").colspan(2).rowspan(1).indent(20);
        TBCell tbcs5 = TBCell.NEW().bgcolor("#FFFFFF").lead(1).borderColor("#FFFFFF").colspan(2).rowspan(1);
        workExpTable.addCell(add_cell("基于人工智能的智慧校园平台", tbcs1));
        StringBuffer sbf = new StringBuffer();
        sbf.append("项目时间：2019年11月11日0点－2019年11月20日24点");
        sbf.append(splitVline);
        sbf.append("担任角色：项目经理");
        sbf.append(splitVline);
        sbf.append("所属单位：贵州大数据研究所");
        workExpTable.addCell(add_cell(sbf.toString(), tbcs3));
        workExpTable.addCell(add_cell("项目描述：", tbcs2));
        StringBuffer sbd = new StringBuffer();
        sbd.append("在公司参与营销中心财务系统的设计与开发。\n" +
                "系统基于spring cloud的微服务平台，前端是使用vue框架，后台使用spring cloud与Mybatis，前后台使用json数据交换。还使用了mysql分布式数据库，Oracle数据库以及redis集群，\n" +
                "系统使用docker容器部署。使用git代码管理，maven构建系统，devops自动化部署");
        workExpTable.addCell(add_cell(sbd.toString(), tbcs4));
        workExpTable.addCell(add_cell("个人职责：", tbcs2));
        StringBuffer sbgr = new StringBuffer();
        sbgr.append("在公司参与营销中心财务系统的设计与开发。\n" +
                "系统基于spring cloud的微服务平台，前端是使用vue框架，后台使用spring cloud与Mybatis，前后台使用json数据交换。还使用了mysql分布式数据库，Oracle数据库以及redis集群，\n" +
                "系统使用docker容器部署。使用git代码管理，maven构建系统，devops自动化部署");
        workExpTable.addCell(add_cell(sbgr.toString(), tbcs4));
        workExpTable.addCell(add_cell_speace(tbcs5));
        doc.add(workExpTable);
        doc.add(blankRow(5));
    }

    /**
     * 教育经历
     *
     * @param doc Document对象
     * @throws Exception
     */
    public static void add_eduExpTable(Document doc, StudentResumeItemVO itemVO) throws Exception {
        PdfPTable workExpTable = new PdfPTable(1);
        // 实现单元格跨页显示
        workExpTable.setSplitLate(false);
        workExpTable.setSplitRows(true);

        int workExpTableWidth[] = {100};
        workExpTable.setWidths(workExpTableWidth);
        workExpTable.getDefaultCell().setBorder(0);
        TBCell tbcs1 = TBCell.NEW().bgcolor("#FFFFFF").lead(5).borderColor("#FFFFFF").fontStyle(Font.BOLD);
        TBCell tbcs2 = TBCell.NEW().bgcolor("#FFFFFF").lead(10).borderColor("#FFFFFF").colspan(2).rowspan(1).fontStyle(Font.BOLD);
        TBCell tbcs3 = TBCell.NEW().bgcolor("#FFFFFF").lead(10).borderColor("#FFFFFF").colspan(2).rowspan(1);
        TBCell tbcs4 = TBCell.NEW().bgcolor("#FFFFFF").lead(10).borderColor("#FFFFFF").colspan(2).rowspan(1).indent(20);
        TBCell tbcs5 = TBCell.NEW().bgcolor("#FFFFFF").lead(1).borderColor("#FFFFFF").colspan(2).rowspan(1);
        workExpTable.addCell(add_cell(itemVO.getA2(), tbcs1));
        StringBuffer sbf = new StringBuffer();
        sbf.append(itemVO.getA1());
        sbf.append(splitVline);
        sbf.append(itemVO.getA3());
        sbf.append(splitVline);
        sbf.append(itemVO.getA4());
        if (StudentResumeConstants.VIEW_YES.equals(itemVO.getA6())) {
            sbf.append(splitVline);
            sbf.append("GPA：" + itemVO.getA5());
        }
        if (StudentResumeConstants.VIEW_YES.equals(itemVO.getA8())) {
            sbf.append(splitVline);
            sbf.append("专业排名：" + itemVO.getA7() + "%");
        }
        workExpTable.addCell(add_cell(sbf.toString(), tbcs3));
        workExpTable.addCell(add_cell_speace(tbcs5));
        workExpTable.addCell(add_cell("专业描述：", tbcs2));
        StringBuffer sbgr = new StringBuffer();
        sbgr.append(itemVO.getContent());
        workExpTable.addCell(add_cell(sbgr.toString(), tbcs4));
        doc.add(workExpTable);
        doc.add(blankRow(5));
    }

    /**
     * 荣誉
     *
     * @param doc Document对象
     * @throws Exception
     */
    public static void add_trainExpTable(Document doc, StudentResumeItemVO itemVO) throws Exception {
        PdfPTable workExpTable = new PdfPTable(1);
        // 实现单元格跨页显示
        workExpTable.setSplitLate(false);
        workExpTable.setSplitRows(true);
        int workExpTableWidth[] = {100};
        workExpTable.setWidths(workExpTableWidth);
        workExpTable.getDefaultCell().setBorder(0);
        TBCell tbcs1 = TBCell.NEW().bgcolor("#FFFFFF").lead(5).borderColor("#FFFFFF").fontStyle(Font.BOLD);
        TBCell tbcs2 = TBCell.NEW().bgcolor("#FFFFFF").lead(10).borderColor("#FFFFFF").colspan(2).rowspan(1).fontStyle(Font.BOLD);
        TBCell tbcs3 = TBCell.NEW().bgcolor("#FFFFFF").lead(10).borderColor("#FFFFFF").colspan(2).rowspan(1);
        TBCell tbcs4 = TBCell.NEW().bgcolor("#FFFFFF").lead(10).borderColor("#FFFFFF").colspan(2).rowspan(1).indent(20);
        TBCell tbcs5 = TBCell.NEW().bgcolor("#FFFFFF").lead(1).borderColor("#FFFFFF").colspan(2).rowspan(1);
        workExpTable.addCell(add_cell(itemVO.getA2(), tbcs1));
        StringBuffer sbf = new StringBuffer();
        sbf.append(itemVO.getA1());
        sbf.append(splitVline);
        sbf.append(itemVO.getA3());
        workExpTable.addCell(add_cell(sbf.toString(), tbcs3));
        workExpTable.addCell(add_cell_speace(tbcs5));
        doc.add(workExpTable);
        doc.add(blankRow(5));
    }

    /**
     * 专业技能
     *
     * @param doc Document对象
     * @throws Exception
     */
    public static void add_majorSkillExpTable(Document doc, StudentResumeItemVO item) throws Exception {
        PdfPTable workExpTable = new PdfPTable(1);
        //配置单元格跨页显示
        workExpTable.setSplitLate(false);
        workExpTable.setSplitRows(true);

        int workExpTableWidth[] = {100};
        workExpTable.setWidths(workExpTableWidth);
        workExpTable.getDefaultCell().setBorder(0);
        TBCell tbcs3 = TBCell.NEW().bgcolor("#FFFFFF").lead(10).borderColor("#FFFFFF").colspan(2).rowspan(1);
        TBCell tbcs5 = TBCell.NEW().bgcolor("#FFFFFF").lead(1).borderColor("#FFFFFF").colspan(2).rowspan(1);
        StringBuffer sbf = new StringBuffer();
        sbf.append(item.getA1());
        sbf.append(splitVline);
        sbf.append(item.getA2());
        workExpTable.addCell(add_cell(sbf.toString(), tbcs3));
        workExpTable.addCell(add_cell_speace(tbcs5));
        doc.add(workExpTable);
        doc.add(blankRow(5));
    }

    /**
     * 语言能力
     *
     * @param doc Document对象
     * @throws Exception
     */
    private static void add_langSkillExpTable(Document doc) throws Exception {
        PdfPTable workExpTable = new PdfPTable(1);
        //配置单元格跨页显示
        workExpTable.setSplitLate(false);
        workExpTable.setSplitRows(true);

        int workExpTableWidth[] = {100};
        workExpTable.setWidths(workExpTableWidth);
        workExpTable.getDefaultCell().setBorder(0);
        TBCell tbcs3 = TBCell.NEW().bgcolor("#FFFFFF").lead(10).borderColor("#FFFFFF").colspan(2).rowspan(1);
        TBCell tbcs5 = TBCell.NEW().bgcolor("#FFFFFF").lead(1).borderColor("#FFFFFF").colspan(2).rowspan(1);
        StringBuffer sbf = new StringBuffer();
        sbf.append("英语");
        sbf.append(splitVline);
        sbf.append("听说能力：熟练");
        sbf.append(splitVline);
        sbf.append("读写能力：熟练");
        workExpTable.addCell(add_cell(sbf.toString(), tbcs3));
        workExpTable.addCell(add_cell_speace(tbcs5));
        doc.add(workExpTable);
        doc.add(blankRow(5));
    }

    /**
     * 资格证书
     *
     * @param doc Document对象
     * @throws Exception
     */
    public static void add_certExpTable(Document doc, StudentResumeItemVO item) throws Exception {
        PdfPTable workExpTable = new PdfPTable(1);
        int workExpTableWidth[] = {100};
        workExpTable.setWidths(workExpTableWidth);
        workExpTable.getDefaultCell().setBorder(0);
        TBCell tbcs3 = TBCell.NEW().lead(10).colspan(2).rowspan(1);
        //TBCell tbcs5= TBCell.NEW().lead(1).colspan(2).rowspan(1);
        StringBuffer sbf = new StringBuffer();
        sbf.append(item.getA2());
        sbf.append(splitVline);
        sbf.append(item.getA1());
        sbf.append(splitVline);
        sbf.append(item.getA3());
        workExpTable.addCell(add_cell(sbf.toString(), tbcs3));
//        String certImgPath = "http://127.0.0.1:9000/demo/article/ueditor/default-cert.png";
////        String certImgPath = "d:\\test\\wwwww.png";
//        Image certImg = Image.getInstance(certImgPath);
//        //设置图片缩放(让超过文档宽度的图片自适应宽度)
//        float imgWidth = certImg.getScaledWidth();
//        BigDecimal bdiw = new BigDecimal("480").divide(new BigDecimal(imgWidth),2, RoundingMode.HALF_UP);
//        BigDecimal bdrs = bdiw.multiply(new BigDecimal("100"));
//        certImg.scalePercent(bdrs.floatValue());
//        PdfPCell cellCert=new PdfPCell();
//        cellCert.setBorder(0);
//        cellCert.setImage(certImg);
//        workExpTable.addCell(add_cell_speace(tbcs5));
//        workExpTable.addCell(cellCert);
//        workExpTable.addCell(add_cell_speace(tbcs5));
        doc.add(workExpTable);
        doc.add(blankRow(5));
    }


    /**
     * 资格证书
     *
     * @param doc Document对象
     * @throws Exception
     */
    public static void addEvaluation(Document doc, String content) throws Exception {
        PdfPTable workExpTable = new PdfPTable(1);
        // 实现单元格跨页显示
        workExpTable.setSplitLate(false);
        workExpTable.setSplitRows(true);
        int workExpTableWidth[] = {100};
        workExpTable.setWidths(workExpTableWidth);
        workExpTable.getDefaultCell().setBorder(0);
        TBCell tbcs4 = TBCell.NEW().bgcolor("#FFFFFF").lead(10).borderColor("#FFFFFF").colspan(2).rowspan(1).indent(20);
        StringBuffer sbd = new StringBuffer();
        sbd.append(content);
        workExpTable.addCell(add_cell(sbd.toString(), tbcs4));
        doc.add(workExpTable);
        doc.add(blankRow(5));
    }


    public static void main(String[] args) {
        try {

            StudentResumeVO studentResumeVO = new StudentResumeVO();
            studentResumeVO.setStudentName("测试");
            //创建文档
            Document document = new Document(PageSize.A4, 5, 5, 36, 36);
            //设置文档保存路径
            PdfWriter.getInstance(document, new FileOutputStream("D:\\test\\demo.pdf"));
            document.open();
            Paragraph title = new Paragraph(18f, "个人简历", myfont(22, Font.BOLD));
            title.setAlignment(Element.ALIGN_CENTER);
            document.add(title);
            document.add(blankRow(30));
            //基本信息
            PdfPTable tbBaseInfo = new PdfPTable(2);
            PdfPCell cell11 = new PdfPCell(new Paragraph("朱丽芸", myfont(18, Font.NORMAL)));
            cell11.setBorder(0);
            //cell11.setPaddingTop(5);
            cell11.setPaddingBottom(10);
            cell11.setPaddingLeft(15);
            //头像
            String headImgPath = "http://127.0.0.1:9000/demo/layout/default-avatar.png";
            Image headImg = Image.getInstance(headImgPath);
            //设置每列宽度比例
            int width11[] = {15, 85};
            tbBaseInfo.setWidths(width11);
            tbBaseInfo.getDefaultCell().setBorder(0);
            PdfPCell cellHimg = new PdfPCell();
            cellHimg.setBorder(0);
            cellHimg.setImage(headImg);
            cellHimg.setColspan(1);//合并单元格
            cellHimg.setRowspan(3);
            tbBaseInfo.addCell(cellHimg);
            tbBaseInfo.addCell(cell11);
            PdfPCell cell12 = new PdfPCell(new Paragraph("女" + splitVline + "1997-09-22" + splitVline + "武汉" + splitVline + "党员", myfont(12, Font.NORMAL)));
            cell12.setPaddingBottom(5);
            cell12.setPaddingLeft(15);
            cell12.setBorder(0);
            tbBaseInfo.addCell(cell12);
            PdfPCell cell13 = new PdfPCell(new Paragraph(System.getenv().getOrDefault("ZHIHUI_DOCUMENT_CONTACT_PHONE", "") + splitVline + "lindaiyu@exapme.com", myfont(12, Font.NORMAL)));
            cell13.setBorder(0);
            cell13.setPaddingLeft(15);
            tbBaseInfo.addCell(cell13);
            document.add(tbBaseInfo);

            //加入空行
            document.add(blankRow());

            //工作经验
            document.add(add_headtitle_1("实践经历"));
            document.add(blankRow(5));
            //工作经验 主体 Begin
//            add_workExpTable(document);
//            add_workExpTable(document);
            //工作经验 主体 END

            document.add(blankRow());
            //教育经历
//            document.add(add_headtitle_1("教育背景"));
//            document.add(blankRow(5));
//            add_eduExpTable(document);

            document.add(blankRow());
            //培训经历
            document.add(add_headtitle_1("在校情况"));
            document.add(blankRow(5));
//            add_trainExpTable(document);

            document.add(blankRow());
            //专业技能
            document.add(add_headtitle_1("专业技能"));
            document.add(blankRow(5));
//            add_majorSkillExpTable(document);

            document.add(blankRow());
            //语言能力
            document.add(add_headtitle_1("语言能力"));
            document.add(blankRow(5));
            add_langSkillExpTable(document);

            document.add(blankRow());
            //资格证书
            document.add(add_headtitle_1("资格证书"));
            document.add(blankRow(5));
//            add_certExpTable(document);
            // 自我平台
            document.add(blankRow());
            document.add(add_headtitle_1("自我评价"));
            document.add(blankRow(5));
//            addEvaluation(document);

            document.close();
            System.out.println("创建成功");
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}
