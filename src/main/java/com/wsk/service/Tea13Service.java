package com.wsk.service;

import com.wsk.pojo.Subject13;
import com.wsk.pojo.Tea13;

import java.util.List;


/**
* @author Lenovo
* @description 针对表【tea_13】的数据库操作Service
* @createDate 2025-07-30 14:00:22
*/
public interface Tea13Service  {
    List<Tea13> selectAll();
    public void save(Tea13 tea13);

    Tea13 selectById(Integer teaId);

    void edit(Tea13 tea13);

    void delete(Integer teaId);
}
