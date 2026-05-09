package com.anjuleye.guyuanguanli.service;

import com.anjuleye.guyuanguanli.dto.auth.LoginResponse;
import com.anjuleye.guyuanguanli.dto.auth.UserInfo;
import com.anjuleye.guyuanguanli.entity.User;
import com.anjuleye.guyuanguanli.exception.BusinessException;
import com.anjuleye.guyuanguanli.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public LoginResponse login(String username, String password) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new BusinessException("用户名或密码错误"));
        if (!Boolean.TRUE.equals(user.getEnabled())) {
            throw new BusinessException("当前账号已禁用");
        }
        if (!passwordEncoder.matches(password, user.getPasswordHash())) {
            throw new BusinessException("用户名或密码错误");
        }
        String token = jwtService.generateToken(user);
        return new LoginResponse(token, new UserInfo(user.getId(), user.getUsername(), user.getDisplayName(), user.getRole().name()));
    }
}

