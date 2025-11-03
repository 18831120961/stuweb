package com.wsk.mapper;

import com.wsk.pojo.Admin13;
import org.springframework.stereotype.Repository;


/**
* @author Lenovo
* @description 针对表【admin_13】的数据库操作Mapper
* @createDate 2025-07-30 14:00:22
* @Entity com.wsk.pojo.Admin13
*/
@Repository("Admin13Mapper")
public interface Admin13Mapper  {
    public Admin13 selectByName(String adminName);
}




