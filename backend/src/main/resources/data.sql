-- 初始化教师数据
INSERT INTO teachers (teacher_id, name, password) VALUES ('00000001', '张老师', '123456');

-- 初始化学生数据
INSERT INTO students (student_id, name, password) VALUES ('10000001', '张三', '123456');
INSERT INTO students (student_id, name, password) VALUES ('10000002', '李四', '123456');

-- 初始化成绩数据
-- 张三的成绩
INSERT INTO exam_scores (student_id, exam_name, exam_date, professional_concept, professional_knowledge, 
                         professional_ability, career_understanding, care_children, demeanor_quality, 
                         child_development, music_education_knowledge, music_skills, curriculum_planning, 
                         evaluation_reflection, total_score) 
VALUES ('10000001', '期中考试', '2023-04-15 09:00:00', 80.0, 90.0, 85.0, 80.0, 85.0, 75.0, 90.0, 95.0, 80.0, 85.0, 90.0, 85.0);

INSERT INTO exam_scores (student_id, exam_name, exam_date, professional_concept, professional_knowledge, 
                         professional_ability, career_understanding, care_children, demeanor_quality, 
                         child_development, music_education_knowledge, music_skills, curriculum_planning, 
                         evaluation_reflection, total_score) 
VALUES ('10000001', '期末考试', '2023-06-20 09:00:00', 88.0, 95.0, 93.0, 85.0, 90.0, 88.0, 95.0, 98.0, 90.0, 92.0, 95.0, 92.0);

-- 李四的成绩
INSERT INTO exam_scores (student_id, exam_name, exam_date, professional_concept, professional_knowledge, 
                         professional_ability, career_understanding, care_children, demeanor_quality, 
                         child_development, music_education_knowledge, music_skills, curriculum_planning, 
                         evaluation_reflection, total_score) 
VALUES ('10000002', '期中考试', '2023-04-15 09:00:00', 85.0, 88.0, 90.0, 82.0, 88.0, 80.0, 92.0, 90.0, 85.0, 88.0, 92.0, 88.0);

INSERT INTO exam_scores (student_id, exam_name, exam_date, professional_concept, professional_knowledge, 
                         professional_ability, career_understanding, care_children, demeanor_quality, 
                         child_development, music_education_knowledge, music_skills, curriculum_planning, 
                         evaluation_reflection, total_score) 
VALUES ('10000002', '期末考试', '2023-06-20 09:00:00', 90.0, 92.0, 95.0, 88.0, 92.0, 85.0, 95.0, 94.0, 92.0, 94.0, 96.0, 92.0);