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

@WebServlet("/admin/subject/toedit.do")
public class ToEditController extends HttpServlet {
    protected void doGet (HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Integer subjectId = Integer.parseInt(req.getParameter("subjectId"));
        ApplicationContext context= new ClassPathXmlApplicationContext("spring-*.xml");
        Subject13Service subject13Service = context.getBean("Subject13ServiceImpl", Subject13Service.class);
        Subject13 subject13 = subject13Service.selectById(subjectId);
        req.setAttribute("subject13",subject13);
        req.getRequestDispatcher("/admin/subject/edit.jsp").forward(req,resp);
    }
    @Override
    protected void doPost (HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException{
        req.setCharacterEncoding("utf-8");
        this.doGet(req,resp);

    }
}
