package com.edw;

import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;

/**
 * <pre>
 *  com.edw.CustomContextListener
 * </pre>
 *
 * @author Muhammad Edwin < edwin at redhat dot com >
 * 31 Jul 2025 10:43
 */
@WebListener
public class CustomContextListener implements ServletContextListener {

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        try {
            System.out.println("begin CustomContextListener.contextInitialized ");
            Thread.sleep(30_000L);
            System.out.println("finish CustomContextListener.contextInitialized ");
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

}