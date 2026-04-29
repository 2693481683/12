package com.example.registration.config;

import com.example.registration.entity.Program;
import com.example.registration.repository.ProgramRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

/**
 * 数据初始化类
 * 系统启动时初始化一些报名项目
 */
@Component
public class DataInitializer implements CommandLineRunner {
    
    @Autowired
    private ProgramRepository programRepository;
    
    @Override
    public void run(String... args) throws Exception {
        // 检查是否已有数据，如果没有则初始化
        if (programRepository.count() == 0) {
            System.out.println("正在初始化报名项目数据...");
            
            // 创建一些示例报名项目
            Program program1 = new Program();
            program1.setName("Java开发培训课程");
            program1.setDescription("面向初学者的Java开发基础培训课程，包含Java语法、面向对象编程、集合框架等内容。");
            program1.setMaxParticipants(50);
            program1.setCurrentParticipants(0);
            
            Program program2 = new Program();
            program2.setName("前端开发实战课程");
            program2.setDescription("前端开发实战课程，涵盖HTML、CSS、JavaScript基础以及React/Vue框架实战。");
            program2.setMaxParticipants(40);
            program2.setCurrentParticipants(0);
            
            Program program3 = new Program();
            program3.setName("数据分析与挖掘");
            program3.setDescription("数据分析与挖掘课程，学习Python数据分析、数据可视化以及机器学习基础。");
            program3.setMaxParticipants(30);
            program3.setCurrentParticipants(0);
            
            Program program4 = new Program();
            program4.setName("软件测试工程师培训");
            program4.setDescription("软件测试工程师培训课程，包含测试基础、自动化测试、性能测试等内容。");
            program4.setMaxParticipants(35);
            program4.setCurrentParticipants(0);
            
            // 保存到数据库
            programRepository.save(program1);
            programRepository.save(program2);
            programRepository.save(program3);
            programRepository.save(program4);
            
            System.out.println("报名项目数据初始化完成！共创建了4个报名项目。");
        } else {
            System.out.println("检测到已有报名项目数据，跳过初始化步骤。");
        }
    }
}
