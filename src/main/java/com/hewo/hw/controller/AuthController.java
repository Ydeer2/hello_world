package com.hewo.hw.controller;

import com.hewo.hw.domain.dto.LoginRequest;
import com.hewo.hw.result.Result;
import com.hewo.hw.utils.JwtUtil;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;

@RestController
@Tag(name = "用户相关接口")
public class AuthController {

    @Autowired
    private AuthenticationManager authenticationManager;


    @Autowired
    private JwtUtil jwtUtil;

    @Operation(summary = "登录接口",description = "登录接口")
    @PostMapping("/login")
    public Result login(@RequestBody LoginRequest loginRequest) {
        // 手动触发认证
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginRequest.getUsername(),
                        loginRequest.getPassword()
                )
        );
        SecurityContextHolder.getContext().setAuthentication(authentication);

        // 生成 JWT
        String jwt = jwtUtil.generateToken(loginRequest.getUsername());
        HashMap<String, String> map = new HashMap<>();
        map.put("taken",jwt);
        return  Result.success(map,"登录成功");
    }

    @Operation(summary = "获取hello world",description = "获取hello world")
    @GetMapping("/hello")
    public String hello() {
        return "HelloWorld";
    }
}