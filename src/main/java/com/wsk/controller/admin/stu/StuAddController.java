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
@WebServlet("/admin/stu/stutoadd.do")
public class StuAddController extends HttpServlet {
    @Override
    protected void doGet (HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        String stuName = req.getParameter("stuName");

        String stuPass = req.getParameter("stuPass");
        String stuPhone = req.getParameter("stuPhone");
        String stuAddress = req.getParameter("stuAddress");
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

        Stu13 stu13 = new Stu13(stuPass, stuName, stuPhone, stuAddress);

        ApplicationContext context = new ClassPathXmlApplicationContext("spring-*.xml");
        Stu13Service stu13Service = (Stu13Service) context.getBean("Stu13ServiceImpl");

        try {
          stu13Service.save(stu13);

            resp.sendRedirect(req.getContextPath() + "/admin/stu/search1.do");
        } catch (Exception e) {
            e.printStackTrace();
            req.getRequestDispatcher("/admin/stu/stutoadd.do").forward(req, resp);
        }


    }
    @Override
    protected void doPost (HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException{
        req.setCharacterEncoding("utf-8");
        this.doGet(req,resp);

    }
}
