package com.wsk.controller.admin.tea;

import com.wsk.pojo.Tea13;
import com.wsk.service.Tea13Service;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;
@WebServlet("/admin/tea/search2.do")
public class Tea13Controller extends HttpServlet {
    @Override
    protected void doGet (HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        ApplicationContext context= new ClassPathXmlApplicationContext("spring-*.xml");

        Tea13Service tea13Service = (Tea13Service) context.getBean("Tea13ServiceImpl");
        List<Tea13> tea13List =tea13Service.selectAll();
        req.setAttribute("tea13List",tea13List);
        req.getRequestDispatcher("/admin/tea/tealist.jsp").forward(req,resp);
       // req.getServletContext().setAttribute("teaList",tea13List);
    }
    @Override
    protected void doPost (HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException{
        req.setCharacterEncoding("utf-8");
        this.doGet(req,resp);

    }
}
