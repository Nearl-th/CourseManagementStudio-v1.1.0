package com.zjgsu.sjs.CourseManagementSystem.controller;

import com.zjgsu.sjs.CourseManagementSystem.controller.Response;
import com.zjgsu.sjs.CourseManagementSystem.model.Student;
import com.zjgsu.sjs.CourseManagementSystem.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/students")
@RequiredArgsConstructor
public class StudentController {
    private final StudentService studentService;

    // 创建学生
    @PostMapping
    public ResponseEntity<Response<Student>> createStudent(@RequestBody Student student) {
        Student savedStudent = studentService.createStudent(student);
        return new ResponseEntity<>(
                Response.success(HttpStatus.CREATED.value(), "Student created successfully", savedStudent),
                HttpStatus.CREATED
        );
    }

    // 查询所有学生
    @GetMapping
    public ResponseEntity<Response<List<Student>>> getAllStudents() {
        List<Student> students = studentService.getAllStudents();
        return ResponseEntity.ok(Response.success(students));
    }
    
    // 按专业查询学生
    @GetMapping("/major/{major}")
    public ResponseEntity<Response<List<Student>>> getStudentsByMajor(@PathVariable String major) {
        List<Student> students = studentService.getStudentsByMajor(major);
        return ResponseEntity.ok(Response.success(students));
    }
    
    // 按年级查询学生
    @GetMapping("/grade/{grade}")
    public ResponseEntity<Response<List<Student>>> getStudentsByGrade(@PathVariable Integer grade) {
        List<Student> students = studentService.getStudentsByGrade(grade);
        return ResponseEntity.ok(Response.success(students));
    }

    // 根据ID查询学生
    @GetMapping("/{id}")
    public ResponseEntity<Response<Student>> getStudentById(@PathVariable UUID id) {
        Student student = studentService.getStudentById(id)
                .orElseThrow(() -> new RuntimeException("学生不存在（ID：" + id + "）"));
        return ResponseEntity.ok(Response.success(student));
    }

    // 更新学生
    @PutMapping("/{id}")
    public ResponseEntity<Response<Void>> updateStudent(
            @PathVariable UUID id,
            @RequestBody Student updatedStudent
    ) {
        studentService.updateStudent(id, updatedStudent);
        return ResponseEntity.ok(Response.success());
    }

    // 删除学生
    @DeleteMapping("/{id}")
    public ResponseEntity<Response<Void>> deleteStudent(@PathVariable UUID id) {
        studentService.deleteStudent(id);
        return new ResponseEntity<>(
                Response.success(HttpStatus.NO_CONTENT.value(), "Student deleted successfully", null),
                HttpStatus.NO_CONTENT
        );
    }
}