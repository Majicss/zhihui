package com.egao.common.publicly.entity;

import lombok.Data;

import java.util.ArrayList;
import java.util.List;

/**
 * 日历对象
 * @author - -
 */
@Data
public class CalendarVO {
    public String day;

    public List<PubliclyCareerVO> list = new ArrayList<>();

}
