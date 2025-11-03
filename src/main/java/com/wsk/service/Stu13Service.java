package com.wsk.service;

import com.wsk.exception.NameException;
import com.wsk.exception.PasswordException;
import com.wsk.pojo.Selection13;
import com.wsk.pojo.Stu13;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;


/**
* @author Lenovo
* @description 针对表【stu_13】的数据库操作Service
* @createDate 2025-07-30 14:00:22
*/
public interface Stu13Service  {

    List<Stu13> selectAll();


    Stu13 isLogin(Integer stuId,String stuPass) throws NameException, PasswordException;

    void save(Stu13 stu13);

    Stu13 selectById(Integer stuId);

    void edit(Stu13 stu13);

    void delete(Integer stuId);

    void deletes(List<Integer> stuIds);
}
