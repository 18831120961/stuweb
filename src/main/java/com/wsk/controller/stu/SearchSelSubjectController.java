package com.wsk.controller.stu;

import com.github.pagehelper.PageInfo;
import com.wsk.VO.SearchVO;
import com.wsk.pojo.Stu13;
import com.wsk.pojo.Subject13;
import com.wsk.service.Subject13Service;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/stu/subject/searchsel.do")
public class SearchSelSubjectController extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        SearchVO searchVO = new SearchVO();
        if (req.getParameter("subjectName")!= null){
            searchVO.setSubjectName(req.getParameter("subjectName"));
        }
        if (req.getParameter("teaId")!= null){
            searchVO.setTeaId(Integer.valueOf(req.getParameter("teaId")));
        }
        Stu13 stu13 = (Stu13) req.getSession().getAttribute("stu13");
        searchVO.setStuId(stu13.getStuId());
        Integer pageNum = 1;
        if (req.getParameter("pageNum")!= null){
            pageNum = Integer.valueOf(req.getParameter("pageNum"));
        }
        Integer pageSize = 3;
        ApplicationContext context =
                new ClassPathXmlApplicationContext("spring-*.xml");
                Subject13Service subject13Service = (Subject13Service) context.getBean("Subject13ServiceImpl");
                PageInfo<Subject13> pageInfo = subject13Service.search(searchVO, pageNum, pageSize);
                req.setAttribute("pageInfo", pageInfo);
                req.getRequestDispatcher("/stu/list.jsp").forward(req, resp);
        //1 接收请求参数：多条件查询的参数

    }
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        this.doGet(req, resp);
    }
}
