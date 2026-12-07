package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class UserApiController {

    @GetMapping("/userdata/{id}")
    public String getUserPage(@PathVariable("id") Integer userId, Model model) {
        model.addAttribute("dataId", userId);
        return "consumeApi";
    }

}
