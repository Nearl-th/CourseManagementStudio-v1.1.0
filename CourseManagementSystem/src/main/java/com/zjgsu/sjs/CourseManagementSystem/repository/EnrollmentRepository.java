package com.zjgsu.sjs.CourseManagementSystem.repository;

import com.zjgsu.sjs.CourseManagementSystem.model.Enrollment;
import com.zjgsu.sjs.CourseManagementSystem.model.EnrollmentStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface EnrollmentRepository extends JpaRepository<Enrollment, UUID> {
    // 按课程ID查询
    List<Enrollment> findByCourseId(UUID courseId);
    
    // 按学生ID查询
    List<Enrollment> findByStudentId(UUID studentId);
    
    // 按状态查询
    List<Enrollment> findByStatus(EnrollmentStatus status);
    
    // 按课程、学生、状态组合查询
    List<Enrollment> findByCourseIdAndStudentIdAndStatus(UUID courseId, UUID studentId, EnrollmentStatus status);
    
    // 统计课程活跃人数
    @Query("SELECT COUNT(e) FROM Enrollment e WHERE e.courseId = :courseId AND e.status = :status")
    long countByCourseIdAndStatus(@Param("courseId") UUID courseId, @Param("status") EnrollmentStatus status);
    
    // 判断学生是否已选该课程（且状态为活跃）
    boolean existsByCourseIdAndStudentIdAndStatus(UUID courseId, UUID studentId, EnrollmentStatus status);
    
    // 按课程ID和状态查询
    List<Enrollment> findByCourseIdAndStatus(UUID courseId, EnrollmentStatus status);
    
    // 按学生ID和状态查询
    List<Enrollment> findByStudentIdAndStatus(UUID studentId, EnrollmentStatus status);
    
    // 查找特定学生和课程的选课记录
    Optional<Enrollment> findByCourseIdAndStudentId(UUID courseId, UUID studentId);
}