-- 创建学生表
CREATE TABLE IF NOT EXISTS students (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    student_id VARCHAR(8) UNIQUE NOT NULL,
    name VARCHAR(50) NOT NULL,
    password VARCHAR(100) NOT NULL
);

-- 创建教师表
CREATE TABLE IF NOT EXISTS teachers (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    teacher_id VARCHAR(8) UNIQUE NOT NULL,
    name VARCHAR(50) NOT NULL,
    password VARCHAR(100) NOT NULL
);

-- 创建成绩表
CREATE TABLE IF NOT EXISTS exam_scores (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    exam_name VARCHAR(100),
    exam_date DATETIME,
    student_id VARCHAR(8),
    student_name VARCHAR(50),
    total_score DOUBLE,
    professional_concept DOUBLE,
    professional_knowledge DOUBLE,
    professional_ability DOUBLE,
    career_understanding DOUBLE,
    care_children DOUBLE,
    demeanor_quality DOUBLE,
    child_development DOUBLE,
    music_education_knowledge DOUBLE,
    music_skills DOUBLE,
    curriculum_planning DOUBLE,
    evaluation_reflection DOUBLE,
    law_compliance DOUBLE,
    professional_ethics DOUBLE,
    child_health DOUBLE,
    respect_individuality DOUBLE,
    positive_personality DOUBLE,
    proper_demeanor DOUBLE,
    child_development_mastery DOUBLE,
    individual_differences DOUBLE,
    music_issue_knowledge DOUBLE,
    music_teaching_knowledge DOUBLE,
    music_education_theory DOUBLE,
    music_skills_mastery DOUBLE,
    activity_design DOUBLE,
    resource_integration DOUBLE,
    objective_evaluation DOUBLE,
    improvement_suggestions DOUBLE
);