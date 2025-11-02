package com.zjgsu.sjs.CourseManagementSystem.repository;

import com.zjgsu.sjs.CourseManagementSystem.model.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface CourseRepository extends JpaRepository<Course, UUID> {
    // 按课程代码查询
    Optional<Course> findByCode(String code);
    
    // 按讲师ID查询
    List<Course> findByInstructorId(String instructorId);
    
    // 查找有剩余容量的课程
    List<Course> findByCapacityGreaterThanEqual(Integer enrolled);
    
    // 标题关键字模糊查询
    List<Course> findByTitleContainingIgnoreCase(String keyword);
}