package com.mediapp.mediappstaff;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

/**
 * A general web controller for things not specific to staff, patients, or appointments.
 */
@Controller
public class WebController
{
    @GetMapping("/")
    public String index()
    {
        return "home";
    }
}
