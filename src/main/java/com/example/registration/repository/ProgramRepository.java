package com.example.registration.repository;

import com.example.registration.entity.Program;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * 报名项目数据访问层
 */
@Repository
public interface ProgramRepository extends JpaRepository<Program, Long> {
    
    // 可以根据需要添加自定义查询方法
}
