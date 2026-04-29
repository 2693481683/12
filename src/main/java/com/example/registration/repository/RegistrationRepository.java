package com.example.registration.repository;

import com.example.registration.entity.Registration;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 报名记录数据访问层
 */
@Repository
public interface RegistrationRepository extends JpaRepository<Registration, Long> {
    
    // 根据姓名查询报名记录
    List<Registration> findByName(String name);
    
    // 根据身份证号查询报名记录
    List<Registration> findByIdCard(String idCard);
    
    // 根据电话查询报名记录
    List<Registration> findByPhone(String phone);
    
    // 根据项目ID查询报名记录
    List<Registration> findByProgramId(Long programId);
}
