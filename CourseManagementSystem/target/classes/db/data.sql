-- 初始化课程数据（H2兼容语法）
INSERT INTO courses (id, code, title, instructor_id, instructor_name, instructor_email,
                     schedule_day, start_time, end_time, expected_attendance,
                     capacity, enrolled, created_at)
VALUES
-- H2中直接使用字符串UUID，无需特殊函数
('a1b2c3d4-5678-90ef-ghij-klmnopqrstuv', 'CS101', '计算机科学导论', 'T001', '张教授', 'zhang@example.edu.cn',
 'MONDAY', '08:00', '10:00', 50, 60, 0, NOW()),
('b2c3d4e5-6789-01fg-hijk-lmnopqrstuvw', 'CS102', '数字逻辑', 'T002', '李教授', 'li@example.edu.cn',
 'MONDAY', '10:30', '12:30', 50, 60, 0, NOW()),
('c3d4e5f6-7890-12gh-ijkl-mnopqrstuvwx', 'CS103', '数据结构', 'T001', '张教授', 'zhang@example.edu.cn',
 'TUESDAY', '08:00', '10:00', 50, 60, 0, NOW());

-- 初始化学生数据
-- 使用 NULL 让数据库自动生成ID（如果设置为自增）
INSERT INTO students (id, student_id, name, major, grade, email, created_at)
VALUES
(1, '2024001', '张三', '计算机科学与技术', 2024, 'zhangsan@example.com', NOW()),
(2, '2024002', '李四', '软件工程', 2024, 'lisi@example.com', NOW()),
(3, '2024003', '王五', '计算机科学与技术', 2024, 'wangwu@example.com', NOW());
