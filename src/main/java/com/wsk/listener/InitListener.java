package com.wsk.listener;

import com.wsk.pojo.Tea13;
import com.wsk.service.Tea13Service;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener;
import java.util.List;
@WebListener
public class InitListener implements ServletContextListener {
    public void contextInitialized(ServletContextEvent sce) {
        System.out.println("InitListen.contextInitialized()@#$%^&");
        ApplicationContext context= new ClassPathXmlApplicationContext("spring-*.xml");

        Tea13Service tea13Service = (Tea13Service) context.getBean("Tea13ServiceImpl");
        List<Tea13> teaList =tea13Service.selectAll();
      sce.getServletContext().setAttribute("teaList",teaList);

    }
    public void contextDestroyed(ServletContextEvent sce) {
        System.out.println("InitListen.contextDestroyed()@#$%^&");
    }
}
