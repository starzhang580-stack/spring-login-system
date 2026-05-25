package com.example.loginsystem.api.controller;

import com.example.loginsystem.api.dto.LoginVO;
import com.example.loginsystem.api.dto.RegisterVO;
import com.example.loginsystem.api.dto.UserVO;
import com.example.loginsystem.auth.TokenService;
import com.example.loginsystem.common.ApiResponse;
import com.example.loginsystem.dto.LoginForm;
import com.example.loginsystem.dto.RegisterForm;
import com.example.loginsystem.entity.User;
import com.example.loginsystem.interceptor.ApiAuthInterceptor;
import com.example.loginsystem.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthApiController {

    private final UserService userService;
    private final TokenService tokenService;

    public AuthApiController(UserService userService, TokenService tokenService) {
        this.userService = userService;
        this.tokenService = tokenService;
    }

    @PostMapping("/register")
    public ApiResponse<RegisterVO> register(@Valid @RequestBody RegisterForm form) {
        userService.register(form);
        return ApiResponse.success("注册成功", new RegisterVO(form.getUsername().trim()));
    }

    @PostMapping("/login")
    public ApiResponse<LoginVO> login(@Valid @RequestBody LoginForm form) {
        User user = userService.login(form);
        String token = tokenService.createToken(user.getUsername());
        return ApiResponse.success(new LoginVO(user.getUsername(), token));
    }

    @PostMapping("/logout")
    public ApiResponse<Void> logout(@RequestHeader(value = "Authorization", required = false) String authorization) {
        tokenService.removeToken(TokenService.extractBearerToken(authorization));
        return ApiResponse.success("已退出登录", null);
    }

    @GetMapping("/me")
    public ApiResponse<UserVO> me(HttpServletRequest request) {
        String username = (String) request.getAttribute(ApiAuthInterceptor.REQUEST_USERNAME);
        return ApiResponse.success(new UserVO(username));
    }
}
