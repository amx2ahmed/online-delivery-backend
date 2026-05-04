package com.delivert._00002_controllers._001_access_servlets;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import java.io.IOException;

@WebFilter("/*")
public class CorsFilter implements Filter {

    @Override
    public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain)
            throws IOException, ServletException {

        HttpServletResponse response = (HttpServletResponse) res;
        HttpServletRequest request = (HttpServletRequest) req;

        // ✅ السماح للفرونت
        response.setHeader("Access-Control-Allow-Origin", "http://localhost:5173");

        // ✅ مهم جدًا للـ session
        response.setHeader("Access-Control-Allow-Credentials", "true");

        // ✅ methods
        response.setHeader("Access-Control-Allow-Methods", "GET, POST, PUT, DELETE, OPTIONS");

        // ✅ headers
        response.setHeader("Access-Control-Allow-Headers", "Content-Type, Authorization");

        // ✅ مهم: OPTIONS request
        if ("OPTIONS".equalsIgnoreCase(request.getMethod())) {
            response.setStatus(HttpServletResponse.SC_OK);
            return;
        }

        chain.doFilter(req, res);
    }
}