package com.zjgsu.sjs.CourseManagementSystem.repository;

import com.zjgsu.sjs.CourseManagementSystem.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface StudentRepository extends JpaRepository<Student, UUID> {
    // 按学号查询
    Optional<Student> findByStudentId(String studentId);
    
    // 按邮箱查询
    Optional<Student> findByEmail(String email);
    
    // 检查学号是否存在
    boolean existsByStudentId(String studentId);
    
    // 检查邮箱是否存在
    boolean existsByEmail(String email);
    
    // 按专业筛选
    List<Student> findByMajor(String major);
    
    // 按年级筛选
    List<Student> findByGrade(Integer grade);
}