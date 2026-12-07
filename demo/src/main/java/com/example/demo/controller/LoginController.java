package com.example.demo.controller;

import com.example.demo.model.User;
import com.example.demo.model.Project;

import com.example.demo.service.ProjectService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.Calendar;
import java.util.Date;
import java.util.List;

@Controller
public class LoginController {

    @Autowired
    ProjectService projService;

    @GetMapping("/")
    public String index(Model model) {
        Date startDate;
        Date endDate;

        Calendar calendar = Calendar.getInstance();
        int curMonth = calendar.get(Calendar.MONTH);
        int curYear = calendar.get(Calendar.YEAR);
        calendar.set(Calendar.MONTH, curMonth);
        calendar.set(Calendar.YEAR, curYear);
        calendar.set(Calendar.DAY_OF_MONTH, 1);
        startDate = calendar.getTime();
        calendar.set(Calendar.DAY_OF_MONTH, calendar.getActualMaximum(Calendar.DAY_OF_MONTH));
        endDate = calendar.getTime();

        List<Project> projects = projService.allProjects(startDate, endDate, startDate, endDate);
        model.addAttribute("projects", projects);
        return "projects";
    }

    @GetMapping("/login")
    public String showLoginForm(Model model) {
        User user = new User();
        model.addAttribute("user", user);
        return "login";
    }

}
