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
@Table(name = "enrollments",
       uniqueConstraints = {
           @UniqueConstraint(name = "uk_course_student", columnNames = {"course_id", "student_id"})
       },
       indexes = {
           @Index(name = "idx_enrollment_course", columnList = "course_id"),
           @Index(name = "idx_enrollment_student", columnList = "student_id"),
           @Index(name = "idx_enrollment_status", columnList = "status")
       })
public class Enrollment {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;
    
    @Column(name = "course_id", nullable = false)
    private UUID courseId; // 课程ID
    
    @Column(name = "student_id", nullable = false)
    private UUID studentId; // 学生ID
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EnrollmentStatus status = EnrollmentStatus.ACTIVE; // 选课状态
    
    @CreationTimestamp
    @Column(name = "enrolled_at", nullable = false, updatable = false)
    private LocalDateTime enrolledAt; // 选课时间
    
    @Column(name = "dropped_at")
    private LocalDateTime droppedAt; // 退课时间
}