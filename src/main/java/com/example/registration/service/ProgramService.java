package com.example.registration.service;

import com.example.registration.entity.Program;
import com.example.registration.repository.ProgramRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * 报名项目业务逻辑层
 */
@Service
public class ProgramService {
    
    @Autowired
    private ProgramRepository programRepository;
    
    /**
     * 获取所有报名项目
     */
    public List<Program> getAllPrograms() {
        return programRepository.findAll();
    }
    
    /**
     * 根据ID获取报名项目
     */
    public Optional<Program> getProgramById(Long id) {
        return programRepository.findById(id);
    }
    
    /**
     * 创建报名项目
     */
    public Program createProgram(Program program) {
        return programRepository.save(program);
    }
    
    /**
     * 更新报名项目
     */
    public Program updateProgram(Long id, Program programDetails) {
        return programRepository.findById(id)
                .map(program -> {
                    program.setName(programDetails.getName());
                    program.setDescription(programDetails.getDescription());
                    program.setMaxParticipants(programDetails.getMaxParticipants());
                    return programRepository.save(program);
                })
                .orElseThrow(() -> new RuntimeException("项目不存在，ID: " + id));
    }
    
    /**
     * 删除报名项目
     */
    public void deleteProgram(Long id) {
        programRepository.deleteById(id);
    }
    
    /**
     * 增加项目当前报名人数
     */
    public void incrementParticipants(Long programId) {
        programRepository.findById(programId).ifPresent(program -> {
            if (program.getCurrentParticipants() < program.getMaxParticipants()) {
                program.setCurrentParticipants(program.getCurrentParticipants() + 1);
                programRepository.save(program);
            }
        });
    }
    
    /**
     * 检查项目是否还能报名
     */
    public boolean canRegister(Long programId) {
        return programRepository.findById(programId)
                .map(program -> program.getCurrentParticipants() < program.getMaxParticipants())
                .orElse(false);
    }
}
