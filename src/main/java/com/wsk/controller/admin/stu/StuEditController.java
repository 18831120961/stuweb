package com.wsk.controller.admin.stu;

import com.wsk.pojo.Stu13;
import com.wsk.pojo.Tea13;
import com.wsk.service.Stu13Service;
import com.wsk.service.Tea13Service;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/admin/stu/stuedit.do")
public class StuEditController extends HttpServlet {
    @Override
    protected void doGet (HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Integer stuId = Integer.parseInt(req.getParameter("stuId"));
        String stuName = req.getParameter("stuName");
        String stuPass = req.getParameter("stuPass");
         String stuPhone = req.getParameter("stuPhone");
        String stuAddress = req.getParameter("stuAddress");
         Stu13 stu13 = new Stu13( stuId,stuPass, stuName, stuPhone, stuAddress,null, null);

        //2
        //获得Spring框架的容器对象context
        ApplicationContext context =
                new ClassPathXmlApplicationContext("spring-*.xml");
        //从Spring框架的窗口对象context中获得Impl实现类
        Stu13Service stu13Service = context.getBean(Stu13Service.class);
        try {
            stu13Service.edit(stu13);
            //3 修改成功之后的页面导航
            resp.sendRedirect(req.getContextPath() + "/admin/stu/search1.do");
        } catch (Exception e) {
            e.printStackTrace();
            //3 修改失败之后的页面导航
            req.setAttribute("error","修改失败！");
            req.getRequestDispatcher("/admin/stu/stuedit.do").forward(req,resp);
        }




    }
    @Override
    protected void doPost (HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException{
        req.setCharacterEncoding("utf-8");
        this.doGet(req,resp);

    }
}
