package com.wsk.controller.admin.tea;
import com.wsk.pojo.Selection13;
import com.wsk.pojo.Subject13;
import com.wsk.pojo.Tea13;
import com.wsk.service.Stu13Service;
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
import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

@WebServlet("/admin/tea/teatoadd.do")
public class TeaAddController extends HttpServlet {
    @Override
    protected void doGet (HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        String teaName = req.getParameter("teaName");

        String teaPass = req.getParameter("teaPass");
//        String DateVal = req.getParameter("teaDate");
//        System.out.println(DateVal);
//        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
//        Timestamp teaDate = null;
//        try {
//            Date date = sdf.parse(DateVal);
//            teaDate = new Timestamp(date.getTime());
//        } catch (ParseException e) {
//            e.printStackTrace();
//        }

        Tea13 tea13 = new Tea13(teaName, teaPass);

        ApplicationContext context = new ClassPathXmlApplicationContext("spring-*.xml");
        Tea13Service tea13Service = (Tea13Service) context.getBean("Tea13ServiceImpl");

        try {
            tea13Service.save(tea13);

            resp.sendRedirect(req.getContextPath() + "/admin/tea/search2.do");
        } catch (Exception e) {
            e.printStackTrace();
            req.getRequestDispatcher("/admin/tea/teatoadd.do").forward(req, resp);
        }


    }
    @Override
    protected void doPost (HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException{
        req.setCharacterEncoding("utf-8");
        this.doGet(req,resp);

    }


}
