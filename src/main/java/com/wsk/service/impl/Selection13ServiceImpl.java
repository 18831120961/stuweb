package com.wsk.service.impl;

import com.wsk.pojo.Selection13;
import com.wsk.service.Selection13Service;
import com.wsk.mapper.Selection13Mapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
* @author Lenovo
* @description 针对表【selection_13】的数据库操作Service实现
* @createDate 2025-07-30 14:00:22
*/
@Service("Selection13ServiceImpl")
public class Selection13ServiceImpl
    implements Selection13Service{
    @Autowired
private Selection13Mapper Selection13Mapper;
    @Override
    public void insert(Selection13 selection13) {
         Selection13Mapper.insert(selection13);
    }

    @Override
    public void del(Selection13 selection13) {
        Selection13Mapper.del(selection13);
    }
}




