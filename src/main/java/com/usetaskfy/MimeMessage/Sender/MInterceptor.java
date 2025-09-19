package com.usetaskfy.MimeMessage.Sender;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.NonNull;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class MInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(@NonNull  HttpServletRequest request, @NonNull HttpServletResponse response,@NonNull Object handler) throws Exception {
        try {
            System.out.println("1 - preHandle() : Before sending request to the Controller");
            System.out.println("Method Type: " + request.getMethod());
            System.out.println("Request URL: " + request.getRequestURI());
            String token = request.getHeader("Token");
            return "sometime".equals(token);
//            return true;
        }
        catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
