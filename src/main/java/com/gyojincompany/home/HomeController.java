package com.gyojincompany.home;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String index() {
        return "index";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/home")
    public String home(@AuthenticationPrincipal OAuth2User user, Model model) {
        model.addAttribute("nickname", user.getAttribute("nickname"));
//        model.addAttribute("email", user.getAttribute("email"));
        //카카오는 이메일을 기본적으로 제공하지 않으므로 따로 신청해야만 이메일 정보를 받을 수 있음
        return "home";
    }
}

