package com.wsk.service.impl;


import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.wsk.VO.SearchVO;
import com.wsk.pojo.Subject13;
import com.wsk.service.Subject13Service;
import com.wsk.mapper.Subject13Mapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
* @author Lenovo
* @description 针对表【subject_13】的数据库操作Service实现
* @createDate 2025-07-30 14:00:22
*/
@Service("Subject13ServiceImpl")
public class Subject13ServiceImpl
    implements Subject13Service{
@Autowired
private Subject13Mapper subject13Mapper;

    @Override
    @Transactional(propagation = Propagation.REQUIRED,readOnly = true)
    public List<Subject13> selectAll() {
        return subject13Mapper.selectAll();
    }

    @Override
    @Transactional(propagation = Propagation.REQUIRED,rollbackFor = {Exception.class})
    public void insert(Subject13 subject13) {
      subject13Mapper.insert(subject13);
    }

    @Override
    @Transactional(propagation = Propagation.REQUIRED,readOnly = true)
    public Subject13 selectById(int id) {
        return subject13Mapper.selectById(id);
    }

    @Override
    public void edit(Subject13 subject13) {
        subject13Mapper.update(subject13);
    }

    @Override
    public void delete(int id) {
         subject13Mapper.deleteById(id);
    }

    @Override
    @Transactional(propagation = Propagation.REQUIRED,readOnly = true)
    public PageInfo<Subject13> search(SearchVO searchVO, Integer pageNum, Integer pageSize) {
        PageHelper.startPage(pageNum,pageSize);
        List<Subject13> list = subject13Mapper.selectBySearchVO(searchVO);
        PageInfo<Subject13> pageInfo = new PageInfo<>(list);
        return pageInfo;
    }

    @Override
    @Transactional(propagation = Propagation.REQUIRED,readOnly = true)
    public PageInfo<Subject13> search1(SearchVO searchVO, Integer pageNum, Integer pageSize) {
        PageHelper.startPage(pageNum,pageSize);
        List<Subject13> list = subject13Mapper.selectBySearchVO1(searchVO);
        PageInfo<Subject13> pageInfo = new PageInfo<>(list);
        return pageInfo;
    }


}




