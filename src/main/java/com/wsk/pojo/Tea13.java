package com.wsk.pojo;


import java.sql.Timestamp;
import java.util.Date;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 
 * @TableName tea_13
 */

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Tea13 {
    /**
     * 
     */

    private Integer teaId;

    /**
     * 
     */
    private String teaName;

    /**
     * 
     */
    private String teaPass;

    /**
     * 
     */
    private Timestamp teaDate;

    public Tea13(String teaName, String teaPass) {
        this.teaName = teaName;
        this.teaPass = teaPass;

    }


}