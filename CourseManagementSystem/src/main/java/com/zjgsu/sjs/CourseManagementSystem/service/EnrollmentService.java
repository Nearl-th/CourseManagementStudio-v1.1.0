package com.zjgsu.sjs.CourseManagementSystem.service;

import com.zjgsu.sjs.CourseManagementSystem.model.Course;
import com.zjgsu.sjs.CourseManagementSystem.model.Enrollment;
import com.zjgsu.sjs.CourseManagementSystem.model.EnrollmentStatus;
import com.zjgsu.sjs.CourseManagementSystem.model.Student;
import com.zjgsu.sjs.CourseManagementSystem.repository.EnrollmentRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class EnrollmentService {
    private final EnrollmentRepository enrollmentRepository;
    private final CourseService courseService;
    private final StudentService studentService;

    // 学生选课
    @Transactional
    public Enrollment enrollCourse(Enrollment enrollment) {
        UUID courseId = enrollment.getCourseId();
        UUID studentId = enrollment.getStudentId();

        // 1. 校验课程存在
        Course course = courseService.getCourseById(courseId)
                .orElseThrow(() -> new RuntimeException("课程不存在（ID：" + courseId + "）"));
        
        // 2. 校验学生存在
        Student student = studentService.getStudentById(studentId)
                .orElseThrow(() -> new RuntimeException("学生不存在（ID：" + studentId + "）"));
        
        // 3. 校验重复选课
        if (enrollmentRepository.existsByCourseIdAndStudentIdAndStatus(courseId, studentId, EnrollmentStatus.ACTIVE)) {
            throw new RuntimeException("学生已选该课程（学生ID：" + studentId + "，课程ID：" + courseId + "）");
        }
        
        // 4. 校验课程容量
        if (course.getEnrolled() >= course.getCapacity()) {
            throw new RuntimeException("课程容量已满（当前：" + course.getEnrolled() + "，容量：" + course.getCapacity() + "）");
        }

        // 5. 设置选课状态
        enrollment.setStatus(EnrollmentStatus.ACTIVE);
        
        // 6. 创建选课记录 + 更新课程已选人数
        Enrollment savedEnrollment = enrollmentRepository.save(enrollment);
        courseService.incrementEnrolled(courseId);
        
        return savedEnrollment;
    }

    // 学生退课
    @Transactional
    public void dropCourse(UUID enrollmentId) {
        Enrollment enrollment = enrollmentRepository.findById(enrollmentId)
                .orElseThrow(() -> new RuntimeException("选课记录不存在（ID：" + enrollmentId + "）"));
        
        // 如果已经退课，无需重复操作
        if (enrollment.getStatus() == EnrollmentStatus.DROPPED) {
            return;
        }
        
        // 更新选课状态为已退课
        enrollment.setStatus(EnrollmentStatus.DROPPED);
        enrollment.setDroppedAt(LocalDateTime.now());
        enrollmentRepository.save(enrollment);
        
        // 减少课程已选人数
        courseService.decrementEnrolled(enrollment.getCourseId());
    }

    // 查询所有选课记录
    public List<Enrollment> getAllEnrollments() {
        return enrollmentRepository.findAll();
    }

    // 按课程ID查询选课记录
    public List<Enrollment> getEnrollmentsByCourseId(UUID courseId) {
        // 校验课程存在
        if (!courseService.getCourseById(courseId).isPresent()) {
            throw new RuntimeException("课程不存在（ID：" + courseId + "）");
        }
        return enrollmentRepository.findByCourseId(courseId);
    }
    
    // 按课程ID和状态查询选课记录
    public List<Enrollment> getEnrollmentsByCourseIdAndStatus(UUID courseId, EnrollmentStatus status) {
        return enrollmentRepository.findByCourseIdAndStatus(courseId, status);
    }

    // 按学生ID查询选课记录
    public List<Enrollment> getEnrollmentsByStudentId(UUID studentId) {
        // 校验学生存在
        if (!studentService.getStudentById(studentId).isPresent()) {
            throw new RuntimeException("学生不存在（ID：" + studentId + "）");
        }
        return enrollmentRepository.findByStudentId(studentId);
    }
    
    // 统计课程活跃人数
    public long countActiveEnrollmentsByCourseId(UUID courseId) {
        return enrollmentRepository.countByCourseIdAndStatus(courseId, EnrollmentStatus.ACTIVE);
    }
}