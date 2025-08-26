package com.education.music.entity;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "exam_scores")
public class ExamScore {
    @Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;

@Column(name = "exam_name")
private String examName;

@Column(name = "exam_date")
private LocalDateTime examDate;

// 学生姓名
@Column(name = "student_name")
private String studentName;

// 学号
@Column(name = "student_id")
private String studentId;

// 总成绩
@Column(name = "total_score")
private Double totalScore;

// 一级指标
@Column(name = "professional_concept")
private Double professionalConcept; // 1.专业理念

@Column(name = "professional_knowledge")
private Double professionalKnowledge; // 2.专业知识

@Column(name = "professional_ability")
private Double professionalAbility; // 3.专业能力

// 二级指标
@Column(name = "career_understanding")
private Double careerUnderstanding; // 1.1职业理解

@Column(name = "care_children")
private Double careChildren; // 1.2关爱幼儿

@Column(name = "demeanor_quality")
private Double demeanorQuality; // 1.3仪态素质

@Column(name = "child_development")
private Double childDevelopment; // 2.1幼儿发展

@Column(name = "music_education_knowledge")
private Double musicEducationKnowledge; // 2.2音教专业知识

@Column(name = "music_skills")
private Double musicSkills; // 3.1音乐专业技能

@Column(name = "curriculum_planning")
private Double curriculumPlanning; // 3.2课程计划与实施

@Column(name = "evaluation_reflection")
private Double evaluationReflection; // 3.3评价与反思

// 三级指标
@Column(name = "law_compliance")
private Double lawCompliance; // 1.1.1遵守教育法律法规，落实立德树人根本任务

@Column(name = "professional_ethics")
private Double professionalEthics; // 1.1.2具有良好的职业道德修养，为人师表

@Column(name = "child_health")
private Double childHealth; // 1.2.1重视幼儿身心健康

@Column(name = "respect_individuality")
private Double respectIndividuality; // 1.2.2尊重幼儿人格，尊重个体差异，创造条件满足益于幼儿身心发展的不同需求

@Column(name = "positive_personality")
private Double positivePersonality; // 1.3.1乐观向上、热情开朗，有亲和力

@Column(name = "proper_demeanor")
private Double properDemeanor; // 1.3.2衣着整洁得体，语言规范健康，举止文明

@Column(name = "child_development_mastery")
private Double childDevelopmentMastery; // 2.1.1掌握不同年龄幼儿身心发展特点、规律和促进幼儿全面发展的策略与方法

@Column(name = "individual_differences")
private Double individualDifferences; // 2.1.2了解幼儿在发展水平、速度与优势领域等方面的个体差异，掌握对应的策略与方法

@Column(name = "music_issue_knowledge")
private Double musicIssueKnowledge; // 2.2.1了解幼儿在各种音乐活动中最容易出现的问题与适宜的对策

@Column(name = "music_teaching_knowledge")
private Double musicTeachingKnowledge; // 2.2.2掌握幼儿园音乐教育的乐理与教学法知识，包括概念、意义、特点、目标、内容、原则和方法

@Column(name = "music_education_theory")
private Double musicEducationTheory; // 2.2.3了解幼儿音乐教育相关的理论，掌握幼儿音乐教育的最新教育理念

@Column(name = "music_skills_mastery")
private Double musicSkillsMastery; // 3.1.1具有良好的"弹"、"唱"、"跳"、"赏"的音乐技能与素养

@Column(name = "activity_design")
private Double activityDesign; // 3.2.1具备合理设计幼儿园歌唱活动、音乐欣赏活动、节奏乐活动、韵律活动的能力

@Column(name = "resource_integration")
private Double resourceIntegration; // 3.2.2能整合不同的资源开展高结构化与低结构化幼儿园音乐活动，具备自我探索能力、合作能力和创新能力

@Column(name = "objective_evaluation")
private Double objectiveEvaluation; // 3.3.1能对教育活动、教育行为和学习情况进行客观情况

@Column(name = "improvement_suggestions")
private Double improvementSuggestions; // 3.3.2能根据评价结果提出进一步改善的意见

// 关联学生
@ManyToOne(fetch = FetchType.LAZY)
@JoinColumn(name = "student_id", insertable = false, updatable = false)
private Student student;

// Constructors
public ExamScore() {}

// Getters and Setters
public Long getId() {
    return id;
}

public void setId(Long id) {
    this.id = id;
}

public String getExamName() {
    return examName;
}

public void setExamName(String examName) {
    this.examName = examName;
}

public LocalDateTime getExamDate() {
    return examDate;
}

public void setExamDate(LocalDateTime examDate) {
    this.examDate = examDate;
}

public String getStudentName() {
    return studentName;
}

public void setStudentName(String studentName) {
    this.studentName = studentName;
}

public String getStudentId() {
    return studentId;
}

public void setStudentId(String studentId) {
    this.studentId = studentId;
}

public Double getTotalScore() {
    return totalScore;
}

public void setTotalScore(Double totalScore) {
    this.totalScore = totalScore;
}

public Double getProfessionalConcept() {
    return professionalConcept;
}

public void setProfessionalConcept(Double professionalConcept) {
    this.professionalConcept = professionalConcept;
}

public Double getProfessionalKnowledge() {
    return professionalKnowledge;
}

public void setProfessionalKnowledge(Double professionalKnowledge) {
    this.professionalKnowledge = professionalKnowledge;
}

public Double getProfessionalAbility() {
    return professionalAbility;
}

public void setProfessionalAbility(Double professionalAbility) {
    this.professionalAbility = professionalAbility;
}

public Double getCareerUnderstanding() {
    return careerUnderstanding;
}

public void setCareerUnderstanding(Double careerUnderstanding) {
    this.careerUnderstanding = careerUnderstanding;
}

public Double getCareChildren() {
    return careChildren;
}

public void setCareChildren(Double careChildren) {
    this.careChildren = careChildren;
}

public Double getDemeanorQuality() {
    return demeanorQuality;
}

public void setDemeanorQuality(Double demeanorQuality) {
    this.demeanorQuality = demeanorQuality;
}

public Double getChildDevelopment() {
    return childDevelopment;
}

public void setChildDevelopment(Double childDevelopment) {
    this.childDevelopment = childDevelopment;
}

public Double getMusicEducationKnowledge() {
    return musicEducationKnowledge;
}

public void setMusicEducationKnowledge(Double musicEducationKnowledge) {
    this.musicEducationKnowledge = musicEducationKnowledge;
}

public Double getMusicSkills() {
    return musicSkills;
}

public void setMusicSkills(Double musicSkills) {
    this.musicSkills = musicSkills;
}

public Double getCurriculumPlanning() {
    return curriculumPlanning;
}

public void setCurriculumPlanning(Double curriculumPlanning) {
    this.curriculumPlanning = curriculumPlanning;
}

public Double getEvaluationReflection() {
    return evaluationReflection;
}

public void setEvaluationReflection(Double evaluationReflection) {
    this.evaluationReflection = evaluationReflection;
}

public Double getLawCompliance() {
    return lawCompliance;
}

public void setLawCompliance(Double lawCompliance) {
    this.lawCompliance = lawCompliance;
}

public Double getProfessionalEthics() {
    return professionalEthics;
}

public void setProfessionalEthics(Double professionalEthics) {
    this.professionalEthics = professionalEthics;
}

public Double getChildHealth() {
    return childHealth;
}

public void setChildHealth(Double childHealth) {
    this.childHealth = childHealth;
}

public Double getRespectIndividuality() {
    return respectIndividuality;
}

public void setRespectIndividuality(Double respectIndividuality) {
    this.respectIndividuality = respectIndividuality;
}

public Double getPositivePersonality() {
    return positivePersonality;
}

public void setPositivePersonality(Double positivePersonality) {
    this.positivePersonality = positivePersonality;
}

public Double getProperDemeanor() {
    return properDemeanor;
}

public void setProperDemeanor(Double properDemeanor) {
    this.properDemeanor = properDemeanor;
}

public Double getChildDevelopmentMastery() {
    return childDevelopmentMastery;
}

public void setChildDevelopmentMastery(Double childDevelopmentMastery) {
    this.childDevelopmentMastery = childDevelopmentMastery;
}

public Double getIndividualDifferences() {
    return individualDifferences;
}

public void setIndividualDifferences(Double individualDifferences) {
    this.individualDifferences = individualDifferences;
}

public Double getMusicIssueKnowledge() {
    return musicIssueKnowledge;
}

public void setMusicIssueKnowledge(Double musicIssueKnowledge) {
    this.musicIssueKnowledge = musicIssueKnowledge;
}

public Double getMusicTeachingKnowledge() {
    return musicTeachingKnowledge;
}

public void setMusicTeachingKnowledge(Double musicTeachingKnowledge) {
    this.musicTeachingKnowledge = musicTeachingKnowledge;
}

public Double getMusicEducationTheory() {
    return musicEducationTheory;
}

public void setMusicEducationTheory(Double musicEducationTheory) {
    this.musicEducationTheory = musicEducationTheory;
}

public Double getMusicSkillsMastery() {
    return musicSkillsMastery;
}

public void setMusicSkillsMastery(Double musicSkillsMastery) {
    this.musicSkillsMastery = musicSkillsMastery;
}

public Double getActivityDesign() {
    return activityDesign;
}

public void setActivityDesign(Double activityDesign) {
    this.activityDesign = activityDesign;
}

public Double getResourceIntegration() {
    return resourceIntegration;
}

public void setResourceIntegration(Double resourceIntegration) {
    this.resourceIntegration = resourceIntegration;
}

public Double getObjectiveEvaluation() {
    return objectiveEvaluation;
}

public void setObjectiveEvaluation(Double objectiveEvaluation) {
    this.objectiveEvaluation = objectiveEvaluation;
}

public Double getImprovementSuggestions() {
    return improvementSuggestions;
}

public void setImprovementSuggestions(Double improvementSuggestions) {
    this.improvementSuggestions = improvementSuggestions;
}

public Student getStudent() {
    return student;
}

public void setStudent(Student student) {
    this.student = student;
}
}