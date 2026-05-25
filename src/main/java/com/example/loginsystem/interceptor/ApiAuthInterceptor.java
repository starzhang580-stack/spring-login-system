package com.example.loginsystem.interceptor;

import com.example.loginsystem.auth.TokenService;
import com.example.loginsystem.common.ApiResponse;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class ApiAuthInterceptor implements HandlerInterceptor {

    public static final String REQUEST_USERNAME = "CURRENT_USERNAME";

    private final TokenService tokenService;
    private final ObjectMapper objectMapper;

    public ApiAuthInterceptor(TokenService tokenService, ObjectMapper objectMapper) {
        this.tokenService = tokenService;
        this.objectMapper = objectMapper;
    }

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
            throws Exception {
        // CORS 预检请求直接放行
        if ("OPTIONS".equalsIgnoreCase(request.getMethod())) {
            return true;
        }

        String token = TokenService.extractBearerToken(request.getHeader("Authorization"));
        return tokenService.getUsernameByToken(token)
                .map(username -> {
                    request.setAttribute(REQUEST_USERNAME, username);
                    return true;
                })
                .orElseGet(() -> {
                    writeUnauthorized(response);
                    return false;
                });
    }

    private void writeUnauthorized(HttpServletResponse response) {
        try {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.setContentType("application/json;charset=UTF-8");
            response.getWriter().write(
                    objectMapper.writeValueAsString(ApiResponse.fail(401, "未登录或 Token 无效"))
            );
        } catch (Exception ignored) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        }
    }
}
