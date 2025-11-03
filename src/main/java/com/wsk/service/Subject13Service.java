package com.wsk.service;

import com.github.pagehelper.PageInfo;
import com.wsk.VO.SearchVO;
import com.wsk.pojo.Subject13;

import java.util.List;


/**
* @author Lenovo
* @description 针对表【subject_13】的数据库操作Service
* @createDate 2025-07-30 14:00:22
*/
public interface Subject13Service  {
   List<Subject13> selectAll();
 void insert(Subject13 subject13);
 Subject13 selectById(int id);
 void edit(Subject13 subject13);
 void delete(int id);
  PageInfo<Subject13> search(SearchVO searchVO, Integer pageNum,Integer pageSize);

    PageInfo<Subject13> search1(SearchVO searchVO, Integer pageNum, Integer pageSize);
}
