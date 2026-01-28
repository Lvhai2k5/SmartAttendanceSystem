package com.smartattendance.system.controller;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home() {
        return "index"; // resources/templates/index.html
    }
    
    @GetMapping("/homepage")
    public String homepage()
    {
    	return "index";
    }
    
    @GetMapping("/attendance")
    public String attendance()
    {
    	return "registration/registration";
    }
    
    @GetMapping("/registration")
    public String registration()
    {
    	return "registration/registration";
    }
    
    @GetMapping("/contact")
    public String contact()
    {
    	return "index";
    }
    
}
