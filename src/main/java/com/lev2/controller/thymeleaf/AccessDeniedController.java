package com.lev2.controller.thymeleaf;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Renders the page Spring Security forwards to when an authenticated user
 * lacks the role a request requires (HTTP 403). See SecurityConfig#filterChain.
 */
@Controller
public class AccessDeniedController {

    @GetMapping("/access-denied")
    public String accessDenied(Authentication authentication, Model model){
        if(authentication != null){
            model.addAttribute("username" , authentication.getName());
        }
        return "error/access-denied";
    }
}
