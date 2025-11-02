package com.zjgsu.sjs.CourseManagementSystem.service;

import com.zjgsu.sjs.CourseManagementSystem.model.Enrollment;
import com.zjgsu.sjs.CourseManagementSystem.model.EnrollmentStatus;
import com.zjgsu.sjs.CourseManagementSystem.model.Student;
import com.zjgsu.sjs.CourseManagementSystem.repository.EnrollmentRepository;
import com.zjgsu.sjs.CourseManagementSystem.repository.StudentRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.regex.Pattern;

@Service
@RequiredArgsConstructor
public class StudentService {
    private final StudentRepository studentRepository;
    private final EnrollmentRepository enrollmentRepository;
    // 邮箱格式正则
    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");

    // 创建学生
    @Transactional
    public Student createStudent(Student student) {
        // 1. 校验必填字段
        if (!StringUtils.hasText(student.getStudentId()) || !StringUtils.hasText(student.getName())
                || !StringUtils.hasText(student.getMajor()) || student.getGrade() == null
                || !StringUtils.hasText(student.getEmail())) {
            throw new IllegalArgumentException("学号、姓名、专业、入学年份、邮箱为必填字段");
        }
        // 2. 校验学号唯一性
        if (studentRepository.existsByStudentId(student.getStudentId())) {
            throw new IllegalArgumentException("学号已存在：" + student.getStudentId());
        }
        // 3. 校验邮箱格式和唯一性
        if (!EMAIL_PATTERN.matcher(student.getEmail()).matches()) {
            throw new IllegalArgumentException("邮箱格式无效：" + student.getEmail());
        }
        
        if (studentRepository.existsByEmail(student.getEmail())) {
            throw new IllegalArgumentException("邮箱已被使用：" + student.getEmail());
        }
        
        return studentRepository.save(student);
    }

    // 查询所有学生
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    // 根据ID查询学生
    public Optional<Student> getStudentById(UUID id) {
        return studentRepository.findById(id);
    }

    // 根据学号查询学生
    public Optional<Student> getStudentByStudentId(String studentId) {
        return studentRepository.findByStudentId(studentId);
    }
    
    // 按专业筛选学生
    public List<Student> getStudentsByMajor(String major) {
        return studentRepository.findByMajor(major);
    }
    
    // 按年级筛选学生
    public List<Student> getStudentsByGrade(Integer grade) {
        return studentRepository.findByGrade(grade);
    }

    // 更新学生
    @Transactional
    public void updateStudent(UUID id, Student updatedStudent) {
        Student existingStudent = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("学生不存在（ID：" + id + "）"));
        
        // 1. 校验字段合法性
        if (updatedStudent.getStudentId() != null && !StringUtils.hasText(updatedStudent.getStudentId())) {
            throw new IllegalArgumentException("学号不能为空");
        }
        
        if (updatedStudent.getEmail() != null && !EMAIL_PATTERN.matcher(updatedStudent.getEmail()).matches()) {
            throw new IllegalArgumentException("邮箱格式无效：" + updatedStudent.getEmail());
        }
        
        // 2. 校验学号唯一性（若学号变更）
        if (updatedStudent.getStudentId() != null && !updatedStudent.getStudentId().equals(existingStudent.getStudentId())
                && studentRepository.existsByStudentId(updatedStudent.getStudentId())) {
            throw new IllegalArgumentException("学号已存在：" + updatedStudent.getStudentId());
        }
        
        // 3. 校验邮箱唯一性（若邮箱变更）
        if (updatedStudent.getEmail() != null && !updatedStudent.getEmail().equals(existingStudent.getEmail())
                && studentRepository.existsByEmail(updatedStudent.getEmail())) {
            throw new IllegalArgumentException("邮箱已被使用：" + updatedStudent.getEmail());
        }
        
        // 4. 更新字段
        if (updatedStudent.getStudentId() != null) {
            existingStudent.setStudentId(updatedStudent.getStudentId());
        }
        if (updatedStudent.getName() != null) {
            existingStudent.setName(updatedStudent.getName());
        }
        if (updatedStudent.getMajor() != null) {
            existingStudent.setMajor(updatedStudent.getMajor());
        }
        if (updatedStudent.getGrade() != null) {
            existingStudent.setGrade(updatedStudent.getGrade());
        }
        if (updatedStudent.getEmail() != null) {
            existingStudent.setEmail(updatedStudent.getEmail());
        }
        
        studentRepository.save(existingStudent);
    }

    // 删除学生
    @Transactional
    public void deleteStudent(UUID id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("学生不存在（ID：" + id + "）"));
        
        // 检查是否有活跃选课记录
        List<Enrollment> activeEnrollments = enrollmentRepository
                .findByStudentIdAndStatus(id, EnrollmentStatus.ACTIVE);
        
        if (!activeEnrollments.isEmpty()) {
            throw new RuntimeException("无法删除：该学生存在选课记录");
        }
        
        studentRepository.deleteById(id);
    }
}