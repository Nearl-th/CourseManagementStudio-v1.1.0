package com.zjgsu.sjs.CourseManagementSystem.controller;

import com.zjgsu.sjs.CourseManagementSystem.controller.Response;
import com.zjgsu.sjs.CourseManagementSystem.model.Course;
import com.zjgsu.sjs.CourseManagementSystem.service.CourseService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/courses")
@RequiredArgsConstructor
public class CourseController {
    private final CourseService courseService;

    // 创建课程
    @PostMapping
    public ResponseEntity<Response<Course>> createCourse(@RequestBody Course course) {
        Course savedCourse = courseService.createCourse(course);
        return new ResponseEntity<>(
                Response.success(HttpStatus.CREATED.value(), "Course created successfully", savedCourse),
                HttpStatus.CREATED
        );
    }

    // 查询所有课程
    @GetMapping
    public ResponseEntity<Response<List<Course>>> getAllCourses() {
        List<Course> courses = courseService.getAllCourses();
        return ResponseEntity.ok(Response.success(courses));
    }
    
    // 按标题搜索课程
    @GetMapping("/search")
    public ResponseEntity<Response<List<Course>>> searchCourses(@RequestParam String keyword) {
        List<Course> courses = courseService.searchCoursesByTitle(keyword);
        return ResponseEntity.ok(Response.success(courses));
    }
    
    // 获取有剩余容量的课程
    @GetMapping("/available")
    public ResponseEntity<Response<List<Course>>> getAvailableCourses() {
        List<Course> courses = courseService.getAvailableCourses();
        return ResponseEntity.ok(Response.success(courses));
    }

    // 根据ID查询课程
    @GetMapping("/{id}")
    public ResponseEntity<Response<Course>> getCourseById(@PathVariable UUID id) {
        Course course = courseService.getCourseById(id)
                .orElseThrow(() -> new RuntimeException("课程不存在（ID：" + id + "）"));
        return ResponseEntity.ok(Response.success(course));
    }

    // 更新课程
    @PutMapping("/{id}")
    public ResponseEntity<Response<Void>> updateCourse(
            @PathVariable UUID id,
            @RequestBody Course updatedCourse
    ) {
        courseService.updateCourse(id, updatedCourse);
        return ResponseEntity.ok(Response.success());
    }

    // 删除课程
    @DeleteMapping("/{id}")
    public ResponseEntity<Response<Void>> deleteCourse(@PathVariable UUID id) {
        courseService.deleteCourse(id);
        return new ResponseEntity<>(
                Response.success(HttpStatus.NO_CONTENT.value(), "Course deleted successfully", null),
                HttpStatus.NO_CONTENT
        );
    }
}