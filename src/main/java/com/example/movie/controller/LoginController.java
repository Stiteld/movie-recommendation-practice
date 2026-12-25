package com.example.movie.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import javax.servlet.http.HttpSession;

@Controller
public class LoginController {
    private static final String ADMIN_USERNAME = "admin";
    private static final String ADMIN_PASSWORD = "123456";

    // 打开登录页，已经登录时直接进入后台
    @GetMapping("/login")
    public String loginPage(HttpSession session) {
        if (session.getAttribute("loginUser") != null) {
            return "redirect:/admin";
        }
        return "login";
    }

    // 校验管理员账号，成功后把登录状态保存到 session
    @PostMapping("/login")
    public String login(@RequestParam(required = false) String username,
                        @RequestParam(required = false) String password,
                        HttpSession session,
                        Model model) {
        String name = username == null ? "" : username.trim();
        if (ADMIN_USERNAME.equals(name) && ADMIN_PASSWORD.equals(password)) {
            session.setAttribute("loginUser", name);
            return "redirect:/admin";
        }
        model.addAttribute("username", name);
        model.addAttribute("error", "账号或密码错误，请重新输入。");
        return "login";
    }

    // 退出登录并清除 session
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/";
    }
}