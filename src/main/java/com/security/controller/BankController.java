package com.security.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BankController {
    @GetMapping("/transfer")
    public String transferAmount(){
        return "I am transfering the amount..";
    }

    @GetMapping("/user-login")
    public String login(){
        return "I am login.";
    }

    @GetMapping("/contact")
    public String contact(){
      return   "anni@gmail.com is my contact details";
    }

    @GetMapping("/balance")
    public String balance(){
        return "I am checking balance";
    }


}
