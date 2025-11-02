package com.zjgsu.sjs.CourseManagementSystem.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "students",
       indexes = {
           @Index(name = "idx_student_id", columnList = "student_id", unique = true),
           @Index(name = "idx_student_email", columnList = "email", unique = true),
           @Index(name = "idx_student_major", columnList = "major"),
           @Index(name = "idx_student_grade", columnList = "grade")
       })
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;
    
    @Column(name = "student_id", nullable = false, unique = true)
    private String studentId; // 学号（全局唯一）
    
    @Column(nullable = false)
    private String name;      // 姓名
    
    @Column(nullable = false)
    private String major;     // 专业
    
    @Column(nullable = false)
    private Integer grade;    // 入学年份
    
    @Column(nullable = false, unique = true)
    private String email;     // 邮箱
    
    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt; // 创建时间
}