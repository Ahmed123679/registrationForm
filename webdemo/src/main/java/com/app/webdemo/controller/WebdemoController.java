package com.app.webdemo.controller;

import com.app.webdemo.model.RegistrationForm;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;



@Controller
public class WebdemoController {

    static final Logger logger = LoggerFactory.getLogger(WebdemoController.class);
    @PostMapping("/register")
    public String register(@Valid @ModelAttribute RegistrationForm registrationForm, BindingResult result, Model model)
    {
        logger.info("POST /register");
        if(result.hasErrors())
        {
            model.addAttribute("registrationForm",registrationForm);
            return "registration";
        }
        logger.info("Successful registration");
        model.addAttribute("reg",registrationForm);
        return "succeed";
    }
    // Serve the index.html page
    @GetMapping("/")
    public String home() {
        logger.info("GET /");
        return "index"; // returns Thymeleafe template index.html
    }

   // Display the registration form
    @GetMapping("/registration")
    public String showRegistrationForm(Model model) {
        logger.info("GET /registration");
        model.addAttribute("registrationForm",new RegistrationForm());
        return "registration"; // returns Thymeleafe template registration.html
    }
}
