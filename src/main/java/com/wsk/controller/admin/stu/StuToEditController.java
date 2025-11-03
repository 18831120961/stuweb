package com.wsk.controller.admin.stu;

import com.wsk.pojo.Stu13;
import com.wsk.pojo.Tea13;
import com.wsk.service.Stu13Service;
import com.wsk.service.Tea13Service;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
@WebServlet("/admin/stu/stutoedit.do")
public class StuToEditController extends HttpServlet {
    protected void doGet (HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Integer stuId = Integer.parseInt(req.getParameter("stuId"));
        ApplicationContext context= new ClassPathXmlApplicationContext("spring-*.xml");
        Stu13Service stu13Service = context.getBean("Stu13ServiceImpl", Stu13Service.class);
        Stu13 stu13=stu13Service.selectById(stuId);
        req.setAttribute("stu13",stu13);
        req.getRequestDispatcher("/admin/stu/stuedit.jsp").forward(req,resp);
    }
    @Override
    protected void doPost (HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException{
        req.setCharacterEncoding("utf-8");
        this.doGet(req,resp);

    }
}
