package com.wsk.controller.admin.stu;

import com.wsk.pojo.Selection13;
import com.wsk.pojo.Stu13;
import com.wsk.service.Stu13Service;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;
@WebServlet("/admin/stu/search1.do")
public class Stu13Controller extends HttpServlet {
    @Override
    protected void doGet (HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        ApplicationContext context= new ClassPathXmlApplicationContext("spring-*.xml");

        Stu13Service stu13Service = (Stu13Service) context.getBean("Stu13ServiceImpl");
      List<Stu13> stu13List = stu13Service.selectAll();
        req.setAttribute("stu13List",stu13List);
        req.getRequestDispatcher("/admin/stu/stulist.jsp").forward(req,resp);

    }
    @Override
    protected void doPost (HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException{
        req.setCharacterEncoding("utf-8");
        this.doGet(req,resp);

    }
}
