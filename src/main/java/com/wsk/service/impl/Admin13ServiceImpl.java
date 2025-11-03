package com.wsk.service.impl;


import com.wsk.exception.NameException;
import com.wsk.exception.PasswordException;
import com.wsk.pojo.Admin13;
import com.wsk.service.Admin13Service;
import com.wsk.mapper.Admin13Mapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

/**
* @author Lenovo
* @description 针对表【admin_13】的数据库操作Service实现
* @createDate 2025-07-30 14:00:22
*/
@Service("Admin13ServiceImpl")
public class Admin13ServiceImpl
    implements Admin13Service{
@Autowired
 private Admin13Mapper admin13Mapper;
    @Override
@Transactional(propagation = Propagation.REQUIRED,readOnly = true)
    public Admin13 isLogin(String adminName, String adminPass) throws NameException, PasswordException {
        Admin13 admin13 = admin13Mapper.selectByName(adminName);
        if (admin13 == null) {
            throw new NameException("用户名不存在");
        }
        if (admin13.getAdminPass().equals(adminPass)) {
            return admin13;
        }else {
            throw new PasswordException("密码错误");
        }

    }
}




