package com.wsk.controller.admin.subject;

import com.wsk.pojo.Subject13;
import com.wsk.service.Subject13Service;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import javax.security.auth.Subject;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
@WebServlet("/admin/subject/edit.do")
public class EditController extends HttpServlet {
    @Override
    protected void doGet (HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Integer subjectId = Integer.parseInt(req.getParameter("subjectId"));
        String subjectName = req.getParameter("subjectName");
        String subjectDesc = req.getParameter("subjectDesc");
        Integer subjectTeaId = Integer.parseInt(req.getParameter("subjectTeaId"));
        Subject13 subject13 = new Subject13(subjectId, subjectName, subjectDesc, subjectTeaId, null, null);
        //2
        //获得Spring框架的容器对象context
        ApplicationContext context =
                new ClassPathXmlApplicationContext("spring-*.xml");
        //从Spring框架的窗口对象context中获得Impl实现类
        Subject13Service subject13Service = context.getBean(Subject13Service.class);
        try {
            subject13Service.edit(subject13);
            //3 修改成功之后的页面导航
            resp.sendRedirect(req.getContextPath() + "/admin/subject/search.do");
        } catch (Exception e) {
            e.printStackTrace();
            //3 修改失败之后的页面导航
            req.setAttribute("error","修改失败！");
            req.getRequestDispatcher("/admin/subject/toedit.do").forward(req,resp);
        }




    }
    @Override
    protected void doPost (HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException{
        req.setCharacterEncoding("utf-8");
        this.doGet(req,resp);

    }


}

