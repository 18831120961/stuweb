package com.wsk.mapper;

import com.wsk.pojo.Subject13;
import com.wsk.pojo.Tea13;
import org.springframework.stereotype.Repository;

import java.util.List;


/**
* @author Lenovo
* @description 针对表【tea_13】的数据库操作Mapper
* @createDate 2025-07-30 14:00:22
* @Entity com.wsk.pojo.Tea13
*/
@Repository("Tea13Mapper")
public interface Tea13Mapper  {
    List<Tea13> selectAll();
    public void insert(Tea13 tea13);

    Tea13 selectById(Integer teaId);

    void update(Tea13 tea13);

    void delete(Integer teaId);
}




