package com.healthalert.womanhealthalert;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class HelloController {

     @GetMapping("/check")
    @ResponseBody
    public String check() {
        return "Backend connection successful!";
    }

    @GetMapping("/")
    public String homePage() {
        return "index";   // loads index.html
    }

    @GetMapping("/user")
    public String userPage() {
        return "user";    // loads user.html
    }

    @GetMapping("/admin")
    public String adminPage() {
        return "admin";   // loads admin.html
    }
}
