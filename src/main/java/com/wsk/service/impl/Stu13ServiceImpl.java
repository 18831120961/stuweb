package com.wsk.service.impl;


import com.wsk.exception.NameException;
import com.wsk.exception.PasswordException;
import com.wsk.mapper.Selection13Mapper;
import com.wsk.pojo.Selection13;
import com.wsk.pojo.Stu13;
import com.wsk.service.Stu13Service;
import com.wsk.mapper.Stu13Mapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
* @author Lenovo
* @description 针对表【stu_13】的数据库操作Service实现
* @createDate 2025-07-30 14:00:22
*/
@Service("Stu13ServiceImpl")
public class Stu13ServiceImpl
    implements Stu13Service{
    @Autowired
    private Selection13Mapper selection13Mapper;
    @Autowired
    private Stu13Mapper stu13Mapper;
    @Override
    @Transactional(propagation = Propagation.REQUIRED,readOnly = true)
    public List<Stu13> selectAll() {
       return stu13Mapper.selectAll();
    }

    @Override
    @Transactional(propagation = Propagation.REQUIRED,readOnly = true)
    public Stu13 isLogin(Integer stuId, String stuPass) throws NameException, PasswordException {
        Stu13 stu13 = stu13Mapper.selectById(stuId);
        if (stu13 == null) {
            throw new NameException("用户名不存在");
        }
        if (stu13.getStuPass().equals(stuPass)) {
            return stu13;
        }else {
            throw new PasswordException("密码错误");
        }

    }

    @Override
    public void save(Stu13 stu13) {
        stu13Mapper.insert(stu13);
    }

    @Override
    public Stu13 selectById(Integer stuId) {
        return stu13Mapper.selectById(stuId);
    }

    @Override
    public void edit(Stu13 stu13) {
         stu13Mapper.update(stu13);
    }

    @Override
    public void delete(Integer stuId) {
         stu13Mapper.delete(stuId);
    }

    @Override
    public void deletes(List<Integer> stuIds) {
        stu13Mapper.deletes(stuIds);
    }
}




