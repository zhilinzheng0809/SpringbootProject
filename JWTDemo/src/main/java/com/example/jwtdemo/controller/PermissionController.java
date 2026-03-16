package com.example.jwtdemo.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/resource")
public class PermissionController {

    // 只有拥有 'user:read' 权限的用户才能访问
    @GetMapping
    @PreAuthorize("hasAuthority('user:read')")
    public String readResource() {
        return "You can READ this resource.";
    }

    // 只有拥有 'user:write' 权限的用户才能访问
    @PostMapping
    @PreAuthorize("hasAuthority('user:write')")
    public String writeResource() {
        return "You can WRITE to this resource.";
    }

    // 只有拥有 'user:delete' 权限的用户才能访问
    @DeleteMapping
    @PreAuthorize("hasAuthority('user:delete')")
    public String deleteResource() {
        return "You can DELETE this resource.";
    }
}
