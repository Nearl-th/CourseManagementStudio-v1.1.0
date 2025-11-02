-- 课程表索引
-- 更新 courses 表结构，添加 title 字段
CREATE TABLE IF NOT EXISTS courses (
    id VARCHAR(255) PRIMARY KEY,
    code VARCHAR(255) NOT NULL,
    title VARCHAR(255),
    instructor_id VARCHAR(255),
    instructor_name VARCHAR(255),
    instructor_email VARCHAR(255),
    schedule_day VARCHAR(50),
    start_time VARCHAR(50),
    end_time VARCHAR(50),
    expected_attendance INT,
    capacity INT,
    enrolled INT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
-- 创建表
CREATE TABLE IF NOT EXISTS students (
    id VARCHAR(255) PRIMARY KEY,
    student_id VARCHAR(255) NOT NULL,
    name VARCHAR(255),
    major VARCHAR(255),
    grade INT,
    email VARCHAR(255),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
-- 完整的 enrollments 表定义示例
CREATE TABLE IF NOT EXISTS enrollments (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    student_id BIGINT NOT NULL,
    course_id BIGINT NOT NULL,
    enrollment_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    status VARCHAR(50) DEFAULT 'ACTIVE',
    FOREIGN KEY (student_id) REFERENCES students(id),
    FOREIGN KEY (course_id) REFERENCES courses(id)
);
CREATE INDEX IF NOT EXISTS idx_course_code ON courses(code);
CREATE INDEX IF NOT EXISTS idx_instructor_id ON courses(instructor_id);

-- 学生表索引
CREATE INDEX IF NOT EXISTS idx_student_id ON students(student_id);
CREATE INDEX IF NOT EXISTS idx_student_email ON students(email);
CREATE INDEX IF NOT EXISTS idx_student_major ON students(major);
CREATE INDEX IF NOT EXISTS idx_student_grade ON students(grade);

-- 选课表索引
CREATE INDEX IF NOT EXISTS idx_enrollment_course ON enrollments(course_id);
CREATE INDEX IF NOT EXISTS idx_enrollment_student ON enrollments(student_id);
CREATE INDEX IF NOT EXISTS idx_enrollment_status ON enrollments(status);
ALTER TABLE enrollments ADD CONSTRAINT IF NOT EXISTS uk_course_student UNIQUE (course_id, student_id);