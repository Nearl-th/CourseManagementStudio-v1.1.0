package com.zjgsu.sjs.CourseManagementSystem.controller;

import com.zjgsu.sjs.CourseManagementSystem.controller.Response;
import com.zjgsu.sjs.CourseManagementSystem.model.Enrollment;
import com.zjgsu.sjs.CourseManagementSystem.model.EnrollmentStatus;
import com.zjgsu.sjs.CourseManagementSystem.service.EnrollmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/enrollments")
@RequiredArgsConstructor
public class EnrollmentController {
    private final EnrollmentService enrollmentService;

    // 学生选课
    @PostMapping
    public ResponseEntity<Response<Enrollment>> enrollCourse(@RequestBody Enrollment enrollment) {
        Enrollment savedEnrollment = enrollmentService.enrollCourse(enrollment);
        return new ResponseEntity<>(
                Response.success(HttpStatus.CREATED.value(), "Enrolled successfully", savedEnrollment),
                HttpStatus.CREATED
        );
    }

    // 学生退课
    @DeleteMapping("/{id}")
    public ResponseEntity<Response<Void>> dropCourse(@PathVariable UUID id) {
        enrollmentService.dropCourse(id);
        return new ResponseEntity<>(
                Response.success(HttpStatus.NO_CONTENT.value(), "Dropped successfully", null),
                HttpStatus.NO_CONTENT
        );
    }

    // 查询所有选课记录
    @GetMapping
    public ResponseEntity<Response<List<Enrollment>>> getAllEnrollments() {
        List<Enrollment> enrollments = enrollmentService.getAllEnrollments();
        return ResponseEntity.ok(Response.success(enrollments));
    }

    // 按课程ID查询选课记录
    @GetMapping("/course/{courseId}")
    public ResponseEntity<Response<List<Enrollment>>> getEnrollmentsByCourseId(@PathVariable UUID courseId) {
        List<Enrollment> enrollments = enrollmentService.getEnrollmentsByCourseId(courseId);
        return ResponseEntity.ok(Response.success(enrollments));
    }
    
    // 按课程ID和状态查询选课记录
    @GetMapping("/course/{courseId}/status/{status}")
    public ResponseEntity<Response<List<Enrollment>>> getEnrollmentsByCourseIdAndStatus(
            @PathVariable UUID courseId, 
            @PathVariable EnrollmentStatus status) {
        List<Enrollment> enrollments = enrollmentService.getEnrollmentsByCourseIdAndStatus(courseId, status);
        return ResponseEntity.ok(Response.success(enrollments));
    }
    
    // 统计课程活跃人数
    @GetMapping("/course/{courseId}/count/active")
    public ResponseEntity<Response<Long>> countActiveEnrollmentsByCourseId(@PathVariable UUID courseId) {
        long count = enrollmentService.countActiveEnrollmentsByCourseId(courseId);
        return ResponseEntity.ok(Response.success(count));
    }

    // 按学生ID查询选课记录
    @GetMapping("/student/{studentId}")
    public ResponseEntity<Response<List<Enrollment>>> getEnrollmentsByStudentId(@PathVariable UUID studentId) {
        List<Enrollment> enrollments = enrollmentService.getEnrollmentsByStudentId(studentId);
        return ResponseEntity.ok(Response.success(enrollments));
    }
}