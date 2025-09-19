package com.usetaskfy.MimeMessage.Sender;

import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;


@Configuration
@RequiredArgsConstructor
public class WebConfig implements WebMvcConfigurer {

    private final MInterceptor mInterceptor;

    @Override
    public void addInterceptors(@NonNull InterceptorRegistry registry) {
        registry.addInterceptor(mInterceptor)
                .addPathPatterns("/api/**"); // Apply to specific endpoints
//                .excludePathPatterns("/api/auth/**"); // Exclude specific endpoints
    }

}
