package com.example.jwtdemo.service;

import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    // 模拟数据库用户存储
    private final Map<String, String> users = new HashMap<>();

    public CustomUserDetailsService() {
        // 用户名: admin, 密码: password (BCrypt加密后的值需要由外部提供，但在本例中我们将简化处理，
        // 实际上Spring
        // Security需要PasswordEncoder来匹配。这里我们将在配置类中定义一个NoOpPasswordEncoder或者BCryptPasswordEncoder)
        // 为了演示方便，我们假设密码存储的是明文，并且配置 NoOpPasswordEncoder (仅用于演示，生产环境严禁使用)
        // 或者我们手动生成一个 BCrypt 密码。
        // $2a$10$slYQmyNdGzTn7ZLBXBChFOC9f6kFjAqPhccnP6DxlWXx2lPk1C3G6 -> password
        users.put("admin", "$2a$10$slYQmyNdGzTn7ZLBXBChFOC9f6kFjAqPhccnP6DxlWXx2lPk1C3G6");
        users.put("user", "$2a$10$slYQmyNdGzTn7ZLBXBChFOC9f6kFjAqPhccnP6DxlWXx2lPk1C3G6");
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        if (users.containsKey(username)) {
            // 根据用户名分配不同角色和权限
            // 注意：角色名必须以 "ROLE_" 开头，这是 Spring Security 的默认约定
            // 而权限字符串通常不需要 "ROLE_" 前缀，例如 "user:read", "user:write"
            List<SimpleGrantedAuthority> authorities = new ArrayList<>();
            if ("admin".equals(username)) {
                authorities.add(new SimpleGrantedAuthority("ROLE_ADMIN"));
                authorities.add(new SimpleGrantedAuthority("ROLE_USER"));
                // admin 用户拥有所有权限
                authorities.add(new SimpleGrantedAuthority("user:read"));
                authorities.add(new SimpleGrantedAuthority("user:write"));
                authorities.add(new SimpleGrantedAuthority("user:delete"));
            } else if ("user".equals(username)) {
                authorities.add(new SimpleGrantedAuthority("ROLE_USER"));
                // user 用户只有只读权限
                authorities.add(new SimpleGrantedAuthority("user:read"));
            }

            // 返回一个 UserDetails 对象，包含用户名、密码和权限列表
            return new User(username, users.get(username), authorities);
        } else {
            throw new UsernameNotFoundException("User not found with username: " + username);
        }
    }
}
