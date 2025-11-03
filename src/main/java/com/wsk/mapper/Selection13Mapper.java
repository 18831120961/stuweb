package com.wsk.mapper;

import com.wsk.pojo.Selection13;
import com.wsk.pojo.Stu13;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
* @author Lenovo
* @description 针对表【selection_13】的数据库操作Mapper
* @createDate 2025-07-30 14:00:22
* @Entity com.wsk.pojo.Selection13
*/
@Repository("Selection13Mapper")
public interface Selection13Mapper  {
  void insert(Selection13 selection13) ;

    List<Selection13> selectAll();



  void del(Selection13 selection13);
}




