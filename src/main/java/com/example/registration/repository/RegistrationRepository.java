package com.example.registration.repository;

import com.example.registration.entity.Registration;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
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
    
    // 按时间范围查询报名记录
    @Query("SELECT r FROM Registration r WHERE r.registrationTime >= :startTime AND r.registrationTime <= :endTime ORDER BY r.registrationTime DESC")
    List<Registration> findByRegistrationTimeBetween(@Param("startTime") LocalDateTime startTime, @Param("endTime") LocalDateTime endTime);
    
    // 按项目ID和时间范围查询报名记录
    @Query("SELECT r FROM Registration r WHERE r.program.id = :programId AND r.registrationTime >= :startTime AND r.registrationTime <= :endTime ORDER BY r.registrationTime DESC")
    List<Registration> findByProgramIdAndRegistrationTimeBetween(
            @Param("programId") Long programId,
            @Param("startTime") LocalDateTime startTime,
            @Param("endTime") LocalDateTime endTime);
    
    // 按姓名和时间范围查询
    @Query("SELECT r FROM Registration r WHERE r.name = :name AND r.registrationTime >= :startTime AND r.registrationTime <= :endTime ORDER BY r.registrationTime DESC")
    List<Registration> findByNameAndRegistrationTimeBetween(
            @Param("name") String name,
            @Param("startTime") LocalDateTime startTime,
            @Param("endTime") LocalDateTime endTime);
    
    // 按项目ID和姓名查询
    @Query("SELECT r FROM Registration r WHERE r.program.id = :programId AND r.name = :name ORDER BY r.registrationTime DESC")
    List<Registration> findByProgramIdAndName(
            @Param("programId") Long programId,
            @Param("name") String name);
    
    // 组合查询：项目ID + 姓名 + 时间范围
    @Query("SELECT r FROM Registration r WHERE " +
           "(:programId IS NULL OR r.program.id = :programId) AND " +
           "(:name IS NULL OR r.name LIKE %:name%) AND " +
           "(:startTime IS NULL OR r.registrationTime >= :startTime) AND " +
           "(:endTime IS NULL OR r.registrationTime <= :endTime) " +
           "ORDER BY r.registrationTime DESC")
    List<Registration> findByConditions(
            @Param("programId") Long programId,
            @Param("name") String name,
            @Param("startTime") LocalDateTime startTime,
            @Param("endTime") LocalDateTime endTime);
}
