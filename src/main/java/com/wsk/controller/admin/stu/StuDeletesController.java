package com.wsk.controller.admin.stu;

import com.wsk.service.Stu13Service;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/admin/stu/studels.do")
public class StuDeletesController extends HttpServlet {
    @Override
    protected void doGet (HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String stuIdsParam = req.getParameter("stuIds");

        // 添加空值和有效性检查
        if (stuIdsParam == null || stuIdsParam.trim().isEmpty()) {
            req.setAttribute("error", "请选择要删除的学生记录");
            req.getRequestDispatcher("/admin/stu/search1.do").forward(req, resp);
            return;
        }

        // 分割ID字符串并转换为Integer列表
        String[] ids = stuIdsParam.split(",");
        List<Integer> idList = new ArrayList<>();
        boolean hasValidId = false;

        for (String idStr : ids) {
            if (idStr != null && !idStr.trim().isEmpty()) {
                try {
                    Integer id = Integer.parseInt(idStr.trim());
                    idList.add(id);
                    hasValidId = true;
                } catch (NumberFormatException e) {
                    // 跳过无效的ID
                    continue;
                }
            }
        }

        // 检查是否有有效的ID
        if (!hasValidId) {
            req.setAttribute("error", "请选择有效的学生记录");
            req.getRequestDispatcher("/admin/stu/search1.do").forward(req, resp);
            return;
        }

        // 获得Spring框架的容器对象context
        ApplicationContext context =
                new ClassPathXmlApplicationContext("spring-*.xml");
        // 从Spring框架的窗口对象context中获得Impl实现类
        Stu13Service stu13Service = context.getBean(Stu13Service.class);
        try {
            // 假设您的service有一个批量删除方法
            // 如果没有，您可能需要修改service层来支持批量删除
            stu13Service.deletes(idList);
            // 或者如果service支持批量删除，可以这样调用:
            // stu13Service.batchDelete(idList);

            // 修改成功之后的页面导航
            resp.sendRedirect(req.getContextPath() + "/admin/stu/search1.do");
        } catch (Exception e) {
            e.printStackTrace();
            // 修改失败之后的页面导航
            req.setAttribute("error","删除失败！");
            req.getRequestDispatcher("/admin/stu/search1.do").forward(req,resp);
        }
    }
    @Override
    protected void doPost (HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException{
        req.setCharacterEncoding("utf-8");
        this.doGet(req,resp);

    }
}
