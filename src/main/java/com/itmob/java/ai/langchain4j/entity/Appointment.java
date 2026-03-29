package com.itmob.java.ai.langchain4j.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 预约挂号信息实体类
 * 对应数据库中的 appointment 表 [cite: 1506, 1537, 1541]
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Appointment {

    /**
     * 预约单唯一标识 ID
     * 设置为数据库自增模式 [cite: 1508, 1543-1545]
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 用户姓名（必填） [cite: 1365, 1509, 1546]
     */
    private String username;

    /**
     * 身份证号（必填） [cite: 1365, 1510, 1547]
     */
    private String idCard;

    /**
     * 预约科室（必填），例如：内科、神经内科 [cite: 1365, 1510, 1548]
     */
    private String department;

    /**
     * 预约日期（必填），格式举例：2025-04-14 [cite: 1365, 1366, 1510, 1549]
     */
    private String date;

    /**
     * 预约时间段（必填），可选值：上午、下午 [cite: 1366, 1511, 1550]
     */
    private String time;

    /**
     * 预约医生姓名（可选） [cite: 1366, 1512, 1551]
     */
    private String doctorName;
}