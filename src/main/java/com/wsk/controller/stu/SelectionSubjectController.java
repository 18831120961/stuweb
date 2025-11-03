package com.wsk.controller.stu;

import com.wsk.VO.SearchVO;
import com.wsk.pojo.Selection13;
import com.wsk.pojo.Stu13;
import com.wsk.pojo.Subject13;
import com.wsk.service.Selection13Service;
import com.wsk.service.Subject13Service;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/stu/subject/select.do")
public class SelectionSubjectController extends HttpServlet {
    @Override
    protected void doGet (HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Integer subjectId = Integer.parseInt(req.getParameter("subjectId"));
Stu13 stu13 = (Stu13) req.getSession().getAttribute("stu13");
Integer stuId = stu13.getStuId();
        System.out.println("接收到subjectId参数: " + req.getParameter("subjectId"));
        System.out.println("Session中的stu13对象: " + req.getSession().getAttribute("stu13"));
        Selection13 selection13 = new Selection13();
        selection13.setSelStuId(stuId);       // 学生ID
        selection13.setSelSubjectId(subjectId); // 科目ID
        ApplicationContext context= new ClassPathXmlApplicationContext("spring-*.xml");
      Selection13Service subject13Service = (Selection13Service) context.getBean("Selection13ServiceImpl");
        try{
            subject13Service.insert(selection13);
            resp.sendRedirect(req.getContextPath()+"/stu/subject/searchsel.do");
        }catch (Exception e){
            e.printStackTrace();
            req.getRequestDispatcher("/stu/subject/searchsel.do").forward(req,resp);
        }




    }
    @Override
    protected void doPost (HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException{
        req.setCharacterEncoding("utf-8");
        this.doGet(req,resp);

    }

}
