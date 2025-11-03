package com.wsk.controller.admin.subject;

import com.wsk.pojo.Selection13;
import com.wsk.pojo.Subject13;
import com.wsk.service.Stu13Service;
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

@WebServlet("/admin/subject/toadd.do")
public class AddController extends HttpServlet {
    @Override
    protected void doGet (HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String subjectName = req.getParameter("subjectName");
        String subjectDesc = req.getParameter("subjectDesc");

       Integer subjectTeaId= Integer.parseInt(req.getParameter("subjectTeaId"));
        Subject13 subject13 =new Subject13(subjectName,subjectDesc,subjectTeaId);

        ApplicationContext context= new ClassPathXmlApplicationContext("spring-*.xml");
         Subject13Service subject13Service = (Subject13Service) context.getBean("Subject13ServiceImpl");
         try{
             subject13Service.insert(subject13);
             resp.sendRedirect(req.getContextPath()+"/admin/subject/search.do");
         }catch (Exception e){
             e.printStackTrace();
             req.getRequestDispatcher("/admin/subject/toadd.do").forward(req,resp);
         }




    }
    @Override
    protected void doPost (HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException{
        req.setCharacterEncoding("utf-8");
        this.doGet(req,resp);

    }


}
