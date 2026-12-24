package com.rslrj.filterDemo.filter;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.UUID;

@Component
@Order(2)
public class LoggingFilter implements Filter {
    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse,
                         FilterChain filterChain) throws IOException, ServletException {

        long startTime = System.currentTimeMillis();
        HttpServletRequest request = (HttpServletRequest) servletRequest;
        HttpServletResponse response = (HttpServletResponse) servletResponse;

        System.out.println("request entered the logging filter");

        System.out.println("Incoming request : "
        + request.getMethod() + " " + request.getRequestURI());

        String requestId= UUID.randomUUID().toString();
        response.setHeader("X-Request-ID", requestId);

        try{
            filterChain.doFilter(servletRequest,servletResponse);

        }
        finally{
            long duration = System.currentTimeMillis() - startTime;
            System.out.println("API response time : " + duration);
            System.out.println("Response status : " + response.getStatus());
            System.out.println("request exit the logging filter");
        }

    }
}
