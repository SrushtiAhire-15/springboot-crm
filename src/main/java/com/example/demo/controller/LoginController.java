package com.example.demo.controller;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class LoginController {

	@GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @GetMapping("/default")
    public String redirectAfterLogin(Authentication auth) {
        String role = auth.getAuthorities().iterator().next().getAuthority();

        if (role.equals("ADMIN")) {
            return "redirect:/admin/home";
        } else if (role.equals("COUNSELLOR")) {
            return "redirect:/counsellor/home";
        } else {
            return "redirect:/login?error";
        }
    }

    @GetMapping("/admin/home")
    public String adminHome() {
        return "admin/home";
    }

    @GetMapping("/counsellor/home")
    public String counsellorHome() {
        return "counsellor/home";
    }
}
