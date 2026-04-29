package com.example.registration.controller;

import com.example.registration.entity.Program;
import com.example.registration.entity.Registration;
import com.example.registration.service.ProgramService;
import com.example.registration.service.RegistrationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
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
    public String submitRegistration(@Valid @ModelAttribute("registration") Registration registration, 
                                      BindingResult bindingResult, 
                                      Model model) {
        // 检查表单验证错误
        if (bindingResult.hasErrors()) {
            StringBuilder errorMessage = new StringBuilder();
            for (FieldError error : bindingResult.getFieldErrors()) {
                errorMessage.append(error.getDefaultMessage()).append("；");
            }
            model.addAttribute("message", "报名失败: " + errorMessage.toString());
            model.addAttribute("success", false);
            
            // 重新获取项目列表
            List<Program> programs = programService.getAllPrograms();
            model.addAttribute("programs", programs);
            
            return "registration-form";
        }
        
        try {
            Registration savedRegistration = registrationService.submitRegistration(registration);
            model.addAttribute("message", "报名成功！您的报名ID是: " + savedRegistration.getId());
            model.addAttribute("success", true);
            // 清除表单数据，避免重复提交
            model.addAttribute("registration", new Registration());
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
