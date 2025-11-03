package com.wsk.controller.admin.tea;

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

@WebServlet("/admin/tea/teadel.do")
public class TeaDeleteController extends HttpServlet {
    @Override
    protected void doGet (HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Integer teaId = Integer.parseInt(req.getParameter("teaId"));
        //2
        //获得Spring框架的容器对象context
        ApplicationContext context =
                new ClassPathXmlApplicationContext("spring-*.xml");
        //从Spring框架的窗口对象context中获得Impl实现类
        Tea13Service tea13Service = context.getBean(Tea13Service.class);
        try {
            tea13Service.delete(teaId);
            //3 修改成功之后的页面导航
            resp.sendRedirect(req.getContextPath() + "/admin/tea/search2.do");
        } catch (Exception e) {
            e.printStackTrace();
            //3 修改失败之后的页面导航
            req.setAttribute("error","删除失败！");
            req.getRequestDispatcher("/admin/tea/search2.do").forward(req,resp);
        }
    }
    @Override
    protected void doPost (HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException{
        req.setCharacterEncoding("utf-8");
        this.doGet(req,resp);

    }
}
