package com.lna.filters;

import com.lna.utils.JwtUtils;
import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;

public class JwtFilter implements Filter {
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;
        String uri = httpRequest.getRequestURI();
        String ctx = httpRequest.getContextPath();

        // Các API public (không cần JWT)
     boolean isPublic =
     uri.startsWith(ctx + "/api/login") ||
     uri.startsWith(ctx + "/api/users") ||
    (uri.startsWith(ctx + "/api/classrooms") && httpRequest.getMethod().equals("GET")) ||
    (uri.startsWith(ctx + "/api/materials") && httpRequest.getMethod().equals("GET")) ||
    (uri.startsWith(ctx + "/api/exams") && httpRequest.getMethod().equals("GET")) ||
    (uri.startsWith(ctx + "/api/subjects") && httpRequest.getMethod().equals("GET")) ||   // 👈 thêm
    (uri.startsWith(ctx + "/api/topics") && httpRequest.getMethod().equals("GET")) || 
    (uri.startsWith(ctx + "/api/questions") && httpRequest.getMethod().equals("GET")) || // 👈 thêm dòng này
    (uri.startsWith(ctx + "/api/answers") && httpRequest.getMethod().equals("GET")) ||   // 👈 thêm dòng này
    (uri.startsWith(ctx + "/api/levels") && httpRequest.getMethod().equals("GET")) ||
     uri.startsWith(ctx + "/api/enrollment-payment/vnpay-return");


        // Nếu là API public, cho qua
        if (isPublic) {
            chain.doFilter(request, response);
            return;
        }

        // Nếu là API cần bảo vệ (ví dụ: /api/secure/** hoặc các API khác)
        if (uri.startsWith(ctx + "/api")) {
            String header = httpRequest.getHeader("Authorization");
            if (header == null || !header.startsWith("Bearer ")) {
                httpResponse.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Missing or invalid Authorization header.");
                return;
            }
            String token = header.substring(7);
            try {
                String username = JwtUtils.validateTokenAndGetUsername(token);
                if (username != null) {
                    httpRequest.setAttribute("username", username);
                    UsernamePasswordAuthenticationToken authentication =
                        new UsernamePasswordAuthenticationToken(
                            username,
                            null,
                            List.of(new SimpleGrantedAuthority("ROLE_USER"))
                        );
                    SecurityContextHolder.getContext().setAuthentication(authentication);
                    chain.doFilter(request, response);
                    return;
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            httpResponse.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Token không hợp lệ hoặc hết hạn");
            return;
        }

        // Các request khác (không phải /api), cho qua
        chain.doFilter(request, response);
    }
}