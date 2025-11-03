package com.wsk.pojo;


import java.sql.Timestamp;
import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 
 * @TableName selection_13
 */

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Selection13 {
    /**
     * 
     */

    private Integer selId;

    /**
     * 
     */
    private Integer selStuId;

    /**
     * 
     */
    private Integer selSubjectId;

    /**
     * 
     */
    private Timestamp selDate;

    /**
     * 
     */
    private Double selScore;
    private Stu13 selStu;
    private Subject13 selSubject;

    public Selection13(Integer selStuId, Integer selSubjectId) {
        this.selStuId = selStuId;
        this.selSubjectId = selSubjectId;
    }
}