package com.wsk.service;

import com.wsk.exception.NameException;
import com.wsk.exception.PasswordException;
import com.wsk.pojo.Admin13;


/**
* @author Lenovo
* @description 针对表【admin_13】的数据库操作Service
* @createDate 2025-07-30 14:00:22
*/
public interface Admin13Service  {
    public Admin13 isLogin(String adminName,String adminPass) throws NameException, PasswordException;
}
