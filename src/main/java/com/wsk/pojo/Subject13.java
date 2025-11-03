package com.wsk.pojo;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * 
 * @TableName subject_13
 */

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Subject13 {
    /**
     * 
     */

    private Integer subjectId;

    /**
     * 
     */
    private String subjectName;

    /**
     * 
     */
    private String subjectDesc;

    /**
     * 
     */
    private Integer subjectTeaId;
    private Tea13 subjectTea;
    private List<Selection13> selection13List;

    public Subject13(String subjectName, String subjectDesc, Integer subjectTeaId) {
        this.subjectName = subjectName;
        this.subjectDesc = subjectDesc;
        this.subjectTeaId = subjectTeaId;
    }
}