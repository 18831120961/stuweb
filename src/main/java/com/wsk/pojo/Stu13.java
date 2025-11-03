package com.wsk.pojo;


import java.sql.Timestamp;
import java.util.Date;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 
 * @TableName stu_13
 */

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Stu13 {
    /**
     * 
     */

    private Integer stuId;

    /**
     * 
     */
    private String stuPass;

    /**
     * 
     */
    private String stuName;

    /**
     * 
     */
    private String stuPhone;

    /**
     * 
     */
    private String stuAddress;

    public Stu13(String stuPass, String stuName, String stuPhone, String stuAddress) {
        this.stuPass = stuPass;
        this.stuName = stuName;
        this.stuPhone = stuPhone;
        this.stuAddress = stuAddress;
    }

    /**
     * 
     */
    private Timestamp stuDate;

    private List<Selection13> selection13List;
}