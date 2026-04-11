package com.example.myblogs.controller;

import com.example.myblogs.config.JwtUtils;
import com.example.myblogs.dto.LoginRequest;
import com.example.myblogs.dto.RegisterRequest;
import com.example.myblogs.entity.User;
import com.example.myblogs.response.ApiResponse;
import com.example.myblogs.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

/**
 * 认证控制器
 */
@RestController
@RequestMapping("/api/auth")
@Tag(name = "认证接口", description = "用户登录、注册相关接口")
public class AuthController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private UserService userService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    /**
     * 用户登录
     * @param loginRequest 登录请求
     * @return 登录结果（包含token和用户信息）
     */
    @PostMapping("/login")
    @Operation(summary = "用户登录", description = "通过用户名和密码进行登录，成功后返回JWT令牌")
    public ApiResponse<?> login(@Parameter(description = "登录请求体") @Validated @RequestBody LoginRequest loginRequest) {
        // 认证用户
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequest.getUsername(), loginRequest.getPassword())
        );

        // 设置认证信息到上下文
        SecurityContextHolder.getContext().setAuthentication(authentication);

        // 查找用户
        User user = userService.findByUsername(loginRequest.getUsername());

        // 生成JWT令牌
        String token = JwtUtils.generateToken(user.getId(), user.getUsername());

        // 构建响应
        Map<String, Object> data = new HashMap<>();
        data.put("token", token);
        data.put("user", user);

        return ApiResponse.success(data);
    }

    /**
     * 用户注册
     * @param registerRequest 注册请求
     * @return 注册结果
     */
    @PostMapping("/register")
    @Operation(summary = "用户注册", description = "创建新用户账号，包含用户名、密码和邮箱")
    public ApiResponse<?> register(@Parameter(description = "注册请求体") @Validated @RequestBody RegisterRequest registerRequest) {
        // 检查用户名是否已存在
        if (userService.findByUsername(registerRequest.getUsername()) != null) {
            return ApiResponse.error(400, "用户名已存在");
        }

        // 创建用户
        User user = new User();
        user.setUsername(registerRequest.getUsername());
        user.setPassword(passwordEncoder.encode(registerRequest.getPassword()));
        user.setEmail(registerRequest.getEmail());

        // 保存用户
        userService.save(user);

        return ApiResponse.success("注册成功");
    }
}
