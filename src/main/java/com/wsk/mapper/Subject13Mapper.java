package com.wsk.mapper;

import com.wsk.VO.SearchVO;
import com.wsk.pojo.Subject13;
import org.springframework.stereotype.Repository;

import java.util.List;


/**
* @author Lenovo
* @description 针对表【subject_13】的数据库操作Mapper
* @createDate 2025-07-30 14:00:22
* @Entity com.wsk.pojo.Subject13
*/
@Repository("Subject13Mapper")
public interface Subject13Mapper {
    List<Subject13> selectAll();
    public void insert(Subject13 subject13);
    public Subject13 selectById(int id);
    public void update(Subject13 subject13);
    public void deleteById(Integer id);
    public List<Subject13> selectBySearchVO(SearchVO searchVO);

    List<Subject13> selectBySearchVO1(SearchVO searchVO);
}




