package com.example.InterceptorDemo.interceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

@Component
public class LoggingInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request,
                             HttpServletResponse response,
                             Object handler) throws Exception {

        System.out.println("icoming request---------");

        System.out.println("HTTP method: " + request.getMethod());
        System.out.println("HTTP URI: " + request.getRequestURI());
        System.out.println("request parameters: " + request.getQueryString());
        System.out.println("client ip: " + request.getRemoteAddr());
        System.out.println("Token headers: " + request.getHeader("token"));

        if(handler instanceof HandlerMethod){
            HandlerMethod handlerMethod = (HandlerMethod) handler;
            System.out.println("preaHadle called");
            System.out.println("controllerName: " + handlerMethod.getBeanType().getName());
            System.out.println("methodName: " + handlerMethod.getMethod().getName());
        }


        return true;
    }

    @Override
    public void postHandle(HttpServletRequest request,
                           HttpServletResponse response,
                           Object handler,
                           ModelAndView modelAndView) throws Exception {
        System.out.println("postHadle called");
    }
    @Override
    public void afterCompletion(HttpServletRequest request,
                                HttpServletResponse response,
                                Object handler,
                                Exception ex) throws Exception {
        if(ex != null){
            System.out.println("afterCompletion called");

            if(ex!=null){
                System.out.println(ex.getMessage());
            }
        }
    }

}
