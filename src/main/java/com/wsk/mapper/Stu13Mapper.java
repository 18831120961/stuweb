package com.wsk.mapper;

import com.wsk.pojo.Admin13;
import com.wsk.pojo.Selection13;
import com.wsk.pojo.Stu13;
import org.springframework.stereotype.Repository;

import java.util.List;


/**
* @author Lenovo
* @description 针对表【stu_13】的数据库操作Mapper
* @createDate 2025-07-30 14:00:22
* @Entity com.wsk.pojo.Stu13
*/
@Repository("Stu13Mapper")
public interface Stu13Mapper  {

    List<Stu13> selectAll();
  Stu13 selectById(Integer stuId);

    void insert(Stu13 stu13);

    void update(Stu13 stu13);

    void delete(Integer stuId);

    void deletes(List<Integer> stuIds);
}




