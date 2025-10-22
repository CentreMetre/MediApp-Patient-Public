package com.mediapp.mediappstaff.staff.web;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/staff/auth") // Using @Controller instead of @RestController because we want to return HTML views, not JSON. @RestController returns response bodies by default.
public class AuthController
{
    @GetMapping("/login")
    public String getLoginPage()
    {
        return "/staff/auth/login";
    }
}
