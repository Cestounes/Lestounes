package com.lefredy.lestounes.filters;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.filter.CommonsRequestLoggingFilter;

public class GlobalRequestLoggingFilter extends CommonsRequestLoggingFilter {

    @Override
    protected boolean shouldLog(HttpServletRequest request) {
        return super.shouldLog(request) && !request.getRequestURI().contains("/auth/public/");
    }
}