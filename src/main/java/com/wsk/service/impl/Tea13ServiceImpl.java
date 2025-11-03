package com.wsk.service.impl;


import com.wsk.mapper.Subject13Mapper;
import com.wsk.pojo.Tea13;
import com.wsk.service.Tea13Service;
import com.wsk.mapper.Tea13Mapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;
import java.util.Collections;
import java.util.Date;
import java.util.List;

/**
* @author Lenovo
* @description 针对表【tea_13】的数据库操作Service实现
* @createDate 2025-07-30 14:00:22
*/
@Service("Tea13ServiceImpl")
public class Tea13ServiceImpl
    implements Tea13Service{
    @Autowired
    private Tea13Mapper Tea13Mapper;
    @Override
    public List<Tea13> selectAll() {
        return Tea13Mapper.selectAll();
    }
    @Override
    public void save(Tea13 tea13) {
         Tea13Mapper.insert(tea13);
    }

    @Override
    public Tea13 selectById(Integer teaId) {
        return Tea13Mapper.selectById(teaId);
    }

    @Override
    public void edit(Tea13 tea13) {
        Tea13Mapper.update(tea13);
    }

    @Override
    public void delete(Integer teaId) {
        Tea13Mapper.delete(teaId);
    }
}




