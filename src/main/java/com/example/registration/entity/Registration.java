package com.example.registration.entity;

import javax.persistence.*;
import java.time.LocalDateTime;

/**
 * 报名记录实体类
 */
@Entity
@Table(name = "registrations")
public class Registration {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "name", nullable = false, length = 50)
    private String name;
    
    @Column(name = "id_card", nullable = false, length = 18)
    private String idCard;
    
    @Column(name = "phone", nullable = false, length = 11)
    private String phone;
    
    @Column(name = "email", length = 100)
    private String email;
    
    @Column(name = "address", length = 200)
    private String address;
    
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "program_id", nullable = false)
    private Program program;
    
    @Column(name = "registration_time")
    private LocalDateTime registrationTime;
    
    @Column(name = "status", length = 20)
    private String status;
    
    @PrePersist
    protected void onCreate() {
        registrationTime = LocalDateTime.now();
        if (status == null) {
            status = "已报名";
        }
    }
    
    // 构造函数
    public Registration() {
    }
    
    public Registration(String name, String idCard, String phone, String email, String address, Program program) {
        this.name = name;
        this.idCard = idCard;
        this.phone = phone;
        this.email = email;
        this.address = address;
        this.program = program;
        this.status = "已报名";
    }
    
    // Getter和Setter方法
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getIdCard() {
        return idCard;
    }
    
    public void setIdCard(String idCard) {
        this.idCard = idCard;
    }
    
    public String getPhone() {
        return phone;
    }
    
    public void setPhone(String phone) {
        this.phone = phone;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public String getAddress() {
        return address;
    }
    
    public void setAddress(String address) {
        this.address = address;
    }
    
    public Program getProgram() {
        return program;
    }
    
    public void setProgram(Program program) {
        this.program = program;
    }
    
    public LocalDateTime getRegistrationTime() {
        return registrationTime;
    }
    
    public void setRegistrationTime(LocalDateTime registrationTime) {
        this.registrationTime = registrationTime;
    }
    
    public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }
    
    @Override
    public String toString() {
        return "Registration{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", idCard='" + idCard + '\'' +
                ", phone='" + phone + '\'' +
                ", email='" + email + '\'' +
                ", address='" + address + '\'' +
                ", program=" + program +
                ", registrationTime=" + registrationTime +
                ", status='" + status + '\'' +
                '}';
    }
}
