package com.anjuleye.guyuanguanli.controller;

import com.anjuleye.guyuanguanli.common.ApiResponse;
import com.anjuleye.guyuanguanli.dto.auth.LoginRequest;
import com.anjuleye.guyuanguanli.dto.auth.LoginResponse;
import com.anjuleye.guyuanguanli.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public ApiResponse<LoginResponse> login(@RequestBody @Valid LoginRequest request) {
        return ApiResponse.ok("登录成功", authService.login(request.username(), request.password()));
    }
}
