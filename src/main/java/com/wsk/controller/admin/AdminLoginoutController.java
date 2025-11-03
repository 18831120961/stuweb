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

@WebServlet("/adminLoginout.do")
public class AdminLoginoutController extends HttpServlet
{
    @Override
    protected void doGet (HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
            HttpSession session=req.getSession();
             session.removeAttribute("admin13");
            session.invalidate();
            resp.sendRedirect(req.getContextPath()+"/adminLogin.jsp");


    }


    @Override
    protected void doPost (HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException{
        req.setCharacterEncoding("utf-8");
        this.doGet(req,resp);

    }
}
