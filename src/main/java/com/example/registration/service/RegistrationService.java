package com.example.registration.service;

import com.example.registration.entity.Program;
import com.example.registration.entity.Registration;
import com.example.registration.repository.ProgramRepository;
import com.example.registration.repository.RegistrationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * 报名记录业务逻辑层
 */
@Service
public class RegistrationService {
    
    @Autowired
    private RegistrationRepository registrationRepository;
    
    @Autowired
    private ProgramRepository programRepository;
    
    @Autowired
    private ProgramService programService;
    
    /**
     * 获取所有报名记录
     */
    public List<Registration> getAllRegistrations() {
        return registrationRepository.findAll();
    }
    
    /**
     * 根据ID获取报名记录
     */
    public Optional<Registration> getRegistrationById(Long id) {
        return registrationRepository.findById(id);
    }
    
    /**
     * 根据姓名查询报名记录
     */
    public List<Registration> getRegistrationsByName(String name) {
        return registrationRepository.findByName(name);
    }
    
    /**
     * 根据身份证号查询报名记录
     */
    public List<Registration> getRegistrationsByIdCard(String idCard) {
        return registrationRepository.findByIdCard(idCard);
    }
    
    /**
     * 根据电话查询报名记录
     */
    public List<Registration> getRegistrationsByPhone(String phone) {
        return registrationRepository.findByPhone(phone);
    }
    
    /**
     * 提交报名
     */
    @Transactional
    public Registration submitRegistration(Registration registration) {
        // 检查项目是否存在
        Program program = programRepository.findById(registration.getProgram().getId())
                .orElseThrow(() -> new RuntimeException("项目不存在"));
        
        // 检查项目是否还能报名
        if (!programService.canRegister(program.getId())) {
            throw new RuntimeException("该项目已报满，无法报名");
        }
        
        // 保存报名记录
        Registration savedRegistration = registrationRepository.save(registration);
        
        // 更新项目报名人数
        programService.incrementParticipants(program.getId());
        
        return savedRegistration;
    }
    
    /**
     * 删除报名记录
     */
    @Transactional
    public void deleteRegistration(Long id) {
        Optional<Registration> registration = registrationRepository.findById(id);
        if (registration.isPresent()) {
            // 减少项目报名人数
            Program program = registration.get().getProgram();
            if (program.getCurrentParticipants() > 0) {
                program.setCurrentParticipants(program.getCurrentParticipants() - 1);
                programRepository.save(program);
            }
            registrationRepository.deleteById(id);
        }
    }
}
