package com.wsk.controller.admin.subject;

import com.wsk.pojo.Subject13;
import com.wsk.service.Subject13Service;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;
@WebServlet("/admin/subject/search.do")
public class SubjectController extends HttpServlet {
    @Override
    protected void doGet (HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        ApplicationContext context= new ClassPathXmlApplicationContext("spring-*.xml");

        Subject13Service subject13Service = (Subject13Service) context.getBean("Subject13ServiceImpl");
        List<Subject13> subject13List =subject13Service.selectAll();
        req.setAttribute("subject13List",subject13List);
        req.getRequestDispatcher("/admin/subject/list.jsp").forward(req,resp);

    }
    @Override
    protected void doPost (HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException{
        req.setCharacterEncoding("utf-8");
        this.doGet(req,resp);

    }
}
