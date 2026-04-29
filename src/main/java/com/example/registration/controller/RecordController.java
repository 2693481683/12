package com.example.registration.controller;

import com.example.registration.entity.Registration;
import com.example.registration.service.RegistrationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 记录查询控制器
 */
@Controller
@RequestMapping("/records")
public class RecordController {
    
    @Autowired
    private RegistrationService registrationService;
    
    /**
     * 显示记录查询页面
     */
    @GetMapping
    public String showRecordPage(Model model) {
        // 显示所有记录
        List<Registration> registrations = registrationService.getAllRegistrations();
        model.addAttribute("registrations", registrations);
        return "records";
    }
    
    /**
     * 根据条件查询报名记录
     */
    @GetMapping("/search")
    public String searchRecords(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String idCard,
            @RequestParam(required = false) String phone,
            Model model) {
        
        List<Registration> registrations;
        
        if (name != null && !name.isEmpty()) {
            registrations = registrationService.getRegistrationsByName(name);
        } else if (idCard != null && !idCard.isEmpty()) {
            registrations = registrationService.getRegistrationsByIdCard(idCard);
        } else if (phone != null && !phone.isEmpty()) {
            registrations = registrationService.getRegistrationsByPhone(phone);
        } else {
            // 如果没有查询条件，显示所有记录
            registrations = registrationService.getAllRegistrations();
        }
        
        model.addAttribute("registrations", registrations);
        model.addAttribute("name", name);
        model.addAttribute("idCard", idCard);
        model.addAttribute("phone", phone);
        
        return "records";
    }
}
