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
@WebServlet("/admin/tea/teaedit.do")
public class TeaEditController extends HttpServlet {
    @Override
    protected void doGet (HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Integer teaId = Integer.parseInt(req.getParameter("teaId"));
        String teaName = req.getParameter("teaName");

        String teaPass = req.getParameter("teaPass");
        Tea13 tea13 = new Tea13(teaId,teaName, teaPass, null);
        //2
        //获得Spring框架的容器对象context
        ApplicationContext context =
                new ClassPathXmlApplicationContext("spring-*.xml");
        //从Spring框架的窗口对象context中获得Impl实现类
        Tea13Service tea13Service = context.getBean(Tea13Service.class);
        try {
            tea13Service.edit(tea13);
            //3 修改成功之后的页面导航
            resp.sendRedirect(req.getContextPath() + "/admin/tea/search2.do");
        } catch (Exception e) {
            e.printStackTrace();
            //3 修改失败之后的页面导航
            req.setAttribute("error","修改失败！");
            req.getRequestDispatcher("/admin/tea/teaedit.do").forward(req,resp);
        }




    }
    @Override
    protected void doPost (HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException{
        req.setCharacterEncoding("utf-8");
        this.doGet(req,resp);

    }
}
