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
@Table(name = "courses", 
       indexes = {
           @Index(name = "idx_course_code", columnList = "code", unique = true),
           @Index(name = "idx_instructor_id", columnList = "instructor_id")
       })
public class Course {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;
    
    @Column(nullable = false, unique = true)
    private String code;          // 课程编码（如CS101）
    
    @Column(nullable = false)
    private String title;         // 课程名称
    
    @Embedded
    @AttributeOverrides({
        @AttributeOverride(name = "id", column = @Column(name = "instructor_id")),
        @AttributeOverride(name = "name", column = @Column(name = "instructor_name")),
        @AttributeOverride(name = "email", column = @Column(name = "instructor_email"))
    })
    private Instructor instructor; // 讲师信息
    
    @Embedded
    @AttributeOverrides({
        @AttributeOverride(name = "dayOfWeek", column = @Column(name = "schedule_day")),
        @AttributeOverride(name = "startTime", column = @Column(name = "start_time")),
        @AttributeOverride(name = "endTime", column = @Column(name = "end_time")),
        @AttributeOverride(name = "expectedAttendance", column = @Column(name = "expected_attendance"))
    })
    private ScheduleSlot scheduleSlot; // 课程安排
    
    @Column(nullable = false)
    private Integer capacity;     // 课程容量
    
    @Column(nullable = false)
    private Integer enrolled = 0; // 已选课人数
    
    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt; // 创建时间
}