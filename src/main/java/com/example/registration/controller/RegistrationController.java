package com.example.registration.controller;

import com.example.registration.entity.Program;
import com.example.registration.entity.Registration;
import com.example.registration.service.ProgramService;
import com.example.registration.service.RegistrationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 报名控制器
 */
@Controller
@RequestMapping("/registration")
public class RegistrationController {
    
    @Autowired
    private RegistrationService registrationService;
    
    @Autowired
    private ProgramService programService;
    
    /**
     * 显示报名表单
     */
    @GetMapping("/form")
    public String showRegistrationForm(Model model) {
        List<Program> programs = programService.getAllPrograms();
        model.addAttribute("programs", programs);
        model.addAttribute("registration", new Registration());
        return "registration-form";
    }
    
    /**
     * 提交报名表单
     */
    @PostMapping("/submit")
    public String submitRegistration(@ModelAttribute("registration") Registration registration, Model model) {
        try {
            Registration savedRegistration = registrationService.submitRegistration(registration);
            model.addAttribute("message", "报名成功！您的报名ID是: " + savedRegistration.getId());
            model.addAttribute("success", true);
        } catch (RuntimeException e) {
            model.addAttribute("message", "报名失败: " + e.getMessage());
            model.addAttribute("success", false);
        }
        
        // 重新获取项目列表
        List<Program> programs = programService.getAllPrograms();
        model.addAttribute("programs", programs);
        
        return "registration-form";
    }
}
