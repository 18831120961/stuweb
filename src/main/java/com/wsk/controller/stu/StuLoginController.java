package com.wsk.controller.stu;

import com.wsk.exception.NameException;
import com.wsk.exception.PasswordException;
import com.wsk.pojo.Stu13;
import com.wsk.service.Stu13Service;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/stu13Login.do")
public class StuLoginController extends HttpServlet {
    @Override
    protected void doGet (HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
Integer stuId = Integer.parseInt(req.getParameter("stuId"));
String stuPass = req.getParameter("stuPass");

            ApplicationContext context= new ClassPathXmlApplicationContext("spring-*.xml");
        Stu13Service stu13Service = (Stu13Service) context.getBean("Stu13ServiceImpl");

            try {
                Stu13 stu13 = stu13Service.isLogin(stuId,stuPass);
                HttpSession session=req.getSession();
           session.setAttribute("stu13",stu13);
                resp.sendRedirect(req.getContextPath()+"/stu/index.jsp");
            } catch (NameException | PasswordException e) {
                req.setAttribute("errorMsg",e.getMessage());
                req.getRequestDispatcher("/stuLogin.jsp").forward(req,resp);
            }

        }


    @Override
    protected void doPost (HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException{
        req.setCharacterEncoding("utf-8");
        this.doGet(req,resp);

    }
}
