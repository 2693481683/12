package com.example.registration.controller;

import com.example.registration.entity.Program;
import com.example.registration.entity.Registration;
import com.example.registration.service.ProgramService;
import com.example.registration.service.RegistrationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.io.ByteArrayOutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * 记录查询控制器
 */
@Controller
@RequestMapping("/records")
public class RecordController {
    
    @Autowired
    private RegistrationService registrationService;
    
    @Autowired
    private ProgramService programService;
    
    /**
     * 显示记录查询页面
     */
    @GetMapping
    public String showRecordPage(Model model) {
        // 显示所有记录
        List<Registration> registrations = registrationService.getAllRegistrations();
        List<Program> programs = programService.getAllPrograms();
        
        model.addAttribute("registrations", registrations);
        model.addAttribute("programs", programs);
        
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
            @RequestParam(required = false) Long programId,
            @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate startDate,
            @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate endDate,
            Model model) {
        
        List<Registration> registrations;
        List<Program> programs = programService.getAllPrograms();
        
        // 优先使用组合查询（项目ID + 姓名 + 时间范围）
        if (programId != null || (name != null && !name.trim().isEmpty()) || startDate != null || endDate != null) {
            registrations = registrationService.searchRegistrations(programId, name, startDate, endDate);
        } else if (idCard != null && !idCard.isEmpty()) {
            registrations = registrationService.getRegistrationsByIdCard(idCard);
        } else if (phone != null && !phone.isEmpty()) {
            registrations = registrationService.getRegistrationsByPhone(phone);
        } else {
            // 如果没有查询条件，显示所有记录
            registrations = registrationService.getAllRegistrations();
        }
        
        model.addAttribute("registrations", registrations);
        model.addAttribute("programs", programs);
        model.addAttribute("name", name);
        model.addAttribute("idCard", idCard);
        model.addAttribute("phone", phone);
        model.addAttribute("programId", programId);
        model.addAttribute("startDate", startDate);
        model.addAttribute("endDate", endDate);
        
        return "records";
    }
    
    /**
     * 导出报名记录为CSV文件（包含完整数据）
     */
    @GetMapping("/export")
    public ResponseEntity<byte[]> exportToCSV(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String idCard,
            @RequestParam(required = false) String phone,
            @RequestParam(required = false) Long programId,
            @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate startDate,
            @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate endDate) {
        
        // 获取要导出的数据
        List<Registration> registrations;
        
        if (programId != null || (name != null && !name.trim().isEmpty()) || startDate != null || endDate != null) {
            registrations = registrationService.searchRegistrations(programId, name, startDate, endDate);
        } else if (idCard != null && !idCard.isEmpty()) {
            registrations = registrationService.getRegistrationsByIdCard(idCard);
        } else if (phone != null && !phone.isEmpty()) {
            registrations = registrationService.getRegistrationsByPhone(phone);
        } else {
            registrations = registrationService.getAllRegistrations();
        }
        
        // 生成CSV内容
        try {
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            // 写入BOM以支持中文
            baos.write(0xEF);
            baos.write(0xBB);
            baos.write(0xBF);
            
            OutputStreamWriter osw = new OutputStreamWriter(baos, StandardCharsets.UTF_8);
            PrintWriter writer = new PrintWriter(osw);
            
            // 写入表头
            writer.println("序号,姓名,身份证号,联系电话,电子邮箱,联系地址,报名项目,报名时间,状态");
            
            // 写入数据
            DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            for (int i = 0; i < registrations.size(); i++) {
                Registration reg = registrations.get(i);
                StringBuilder line = new StringBuilder();
                
                line.append(i + 1).append(",");
                line.append(escapeCSV(reg.getName())).append(",");
                line.append(reg.getIdCard()).append(",");
                line.append(reg.getPhone()).append(",");
                line.append(escapeCSV(reg.getEmail() != null ? reg.getEmail() : "")).append(",");
                line.append(escapeCSV(reg.getAddress() != null ? reg.getAddress() : "")).append(",");
                line.append(escapeCSV(reg.getProgram().getName())).append(",");
                line.append(reg.getRegistrationTime() != null ? reg.getRegistrationTime().format(dateFormatter) : "").append(",");
                line.append(reg.getStatus() != null ? reg.getStatus() : "");
                
                writer.println(line.toString());
            }
            
            writer.flush();
            writer.close();
            
            byte[] content = baos.toByteArray();
            
            // 生成文件名
            String timestamp = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"));
            String filename = "报名记录_" + timestamp + ".csv";
            
            // 返回文件
            return ResponseEntity.ok()
                    .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + new String(filename.getBytes(StandardCharsets.UTF_8), StandardCharsets.ISO_8859_1))
                    .contentType(MediaType.parseMediaType("text/csv; charset=UTF-8"))
                    .contentLength(content.length)
                    .body(content);
                    
        } catch (Exception e) {
            throw new RuntimeException("导出CSV失败: " + e.getMessage(), e);
        }
    }
    
    /**
     * 转义CSV字段中的特殊字符
     */
    private String escapeCSV(String value) {
        if (value == null) {
            return "";
        }
        // 如果包含逗号、引号或换行符，需要用引号包裹
        if (value.contains(",") || value.contains("\"") || value.contains("\n") || value.contains("\r")) {
            return "\"" + value.replace("\"", "\"\"") + "\"";
        }
        return value;
    }
}
