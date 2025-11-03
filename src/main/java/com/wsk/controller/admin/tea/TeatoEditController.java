package com.wsk.controller.admin.tea;

import com.wsk.pojo.Subject13;
import com.wsk.pojo.Tea13;
import com.wsk.service.Subject13Service;
import com.wsk.service.Tea13Service;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
@WebServlet("/admin/tea/teatoedit.do")
public class TeatoEditController extends HttpServlet {
    protected void doGet (HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
       Integer teaId = Integer.parseInt(req.getParameter("teaId"));
        ApplicationContext context= new ClassPathXmlApplicationContext("spring-*.xml");
       Tea13Service tea13Service = context.getBean("Tea13ServiceImpl", Tea13Service.class);
       Tea13 tea13=tea13Service.selectById(teaId);
        req.setAttribute("tea13",tea13);
        req.getRequestDispatcher("/admin/tea/teaedit.jsp").forward(req,resp);
    }
    @Override
    protected void doPost (HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException{
        req.setCharacterEncoding("utf-8");
        this.doGet(req,resp);

    }
}
