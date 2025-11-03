package com.wsk.controller.admin;

import com.wsk.exception.NameException;
import com.wsk.exception.PasswordException;
import com.wsk.pojo.Admin13;
import com.wsk.service.Admin13Service;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/adminLogin.do")
public class AdminLoginController extends HttpServlet {
    @Override
    protected void doGet (HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String adminName = req.getParameter("adminName");
        String adminPass = req.getParameter("adminPass");

            ApplicationContext context= new ClassPathXmlApplicationContext("spring-*.xml");
            Admin13Service admin13Service = (Admin13Service) context.getBean("Admin13ServiceImpl");

            try {
                Admin13 admin13=admin13Service.isLogin(adminName,adminPass);
                HttpSession session=req.getSession();
                session.setAttribute("admin13",admin13);
                resp.sendRedirect(req.getContextPath()+"/admin/index.jsp");
            } catch (NameException | PasswordException e) {
                req.setAttribute("errorMsg",e.getMessage());
                req.getRequestDispatcher("/adminLogin.jsp").forward(req,resp);
            }

        }


    @Override
    protected void doPost (HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException{
        req.setCharacterEncoding("utf-8");
        this.doGet(req,resp);

    }
}
