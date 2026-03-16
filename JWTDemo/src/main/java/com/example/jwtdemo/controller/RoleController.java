package com.example.jwtdemo.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RoleController {

    // 只有拥有 'ROLE_ADMIN' 权限的用户才能访问
    @GetMapping("/admin")
    @PreAuthorize("hasRole('ADMIN')")
    public String adminEndpoint() {
        return "Hello Admin! You have admin access.";
    }

    // 拥有 'ROLE_USER' 或 'ROLE_ADMIN' 权限的用户都能访问
    @GetMapping("/user")
    @PreAuthorize("hasRole('USER')")
    public String userEndpoint() {
        return "Hello User! You have user access.";
    }
}
