package com.zjgsu.sjs.CourseManagementSystem.service;

import com.zjgsu.sjs.CourseManagementSystem.model.Course;
import com.zjgsu.sjs.CourseManagementSystem.repository.CourseRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CourseService {
    private final CourseRepository courseRepository;

    // 创建课程
    @Transactional
    public Course createCourse(Course course) {
        // 校验必填字段
        if (!StringUtils.hasText(course.getCode()) || !StringUtils.hasText(course.getTitle())
                || course.getInstructor() == null || course.getCapacity() == null) {
            throw new IllegalArgumentException("课程编码、名称、讲师信息、容量为必填字段");
        }
        
        // 校验课程编码唯一性
        if (courseRepository.findByCode(course.getCode()).isPresent()) {
            throw new IllegalArgumentException("课程编码已存在：" + course.getCode());
        }
        
        return courseRepository.save(course);
    }

    // 查询所有课程
    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    // 根据ID查询课程
    public Optional<Course> getCourseById(UUID id) {
        return courseRepository.findById(id);
    }
    
    // 按课程代码查询
    public Optional<Course> getCourseByCode(String code) {
        return courseRepository.findByCode(code);
    }
    
    // 按标题关键字查询
    public List<Course> searchCoursesByTitle(String keyword) {
        return courseRepository.findByTitleContainingIgnoreCase(keyword);
    }
    
    // 查找有剩余容量的课程
    public List<Course> getAvailableCourses() {
        return courseRepository.findByCapacityGreaterThanEqual(100);
    }

    // 更新课程
    @Transactional
    public void updateCourse(UUID id, Course updatedCourse) {
        Course existingCourse = courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("课程不存在（ID：" + id + "）"));
        
        // 检查课程编码是否变更且已存在
        if (updatedCourse.getCode() != null && !updatedCourse.getCode().equals(existingCourse.getCode())
                && courseRepository.findByCode(updatedCourse.getCode()).isPresent()) {
            throw new IllegalArgumentException("课程编码已存在：" + updatedCourse.getCode());
        }
        
        // 仅更新允许修改的字段
        if (updatedCourse.getCode() != null) {
            existingCourse.setCode(updatedCourse.getCode());
        }
        if (updatedCourse.getTitle() != null) {
            existingCourse.setTitle(updatedCourse.getTitle());
        }
        if (updatedCourse.getInstructor() != null) {
            existingCourse.setInstructor(updatedCourse.getInstructor());
        }
        if (updatedCourse.getScheduleSlot() != null) {
            existingCourse.setScheduleSlot(updatedCourse.getScheduleSlot());
        }
        if (updatedCourse.getCapacity() != null) {
            existingCourse.setCapacity(updatedCourse.getCapacity());
        }
        
        courseRepository.save(existingCourse);
    }

    // 删除课程
    @Transactional
    public void deleteCourse(UUID id) {
        if (!courseRepository.existsById(id)) {
            throw new RuntimeException("课程不存在（ID：" + id + "）");
        }
        courseRepository.deleteById(id);
    }

    // 选课成功后更新已选人数
    @Transactional
    public void incrementEnrolled(UUID courseId) {
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("课程不存在（ID：" + courseId + "）"));
        
        if (course.getEnrolled() >= course.getCapacity()) {
            throw new RuntimeException("课程容量已满");
        }
        
        course.setEnrolled(course.getEnrolled() + 1);
        courseRepository.save(course);
    }

    // 退课成功后更新已选人数
    @Transactional
    public void decrementEnrolled(UUID courseId) {
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("课程不存在（ID：" + courseId + "）"));
        
        course.setEnrolled(Math.max(0, course.getEnrolled() - 1));
        courseRepository.save(course);
    }
}