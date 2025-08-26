package com.education.music.controller;

import com.education.music.entity.ExamScore;
import com.education.music.entity.Student;
import com.education.music.repository.ExamScoreRepository;
import com.education.music.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStream;
import java.time.LocalDateTime;
import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import java.util.HashMap;
import java.util.Optional;
import java.util.stream.Collectors;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;

@RestController
@RequestMapping("/api/teachers")
@CrossOrigin(origins = "*", allowedHeaders = "*", methods = {RequestMethod.GET, RequestMethod.POST, RequestMethod.PUT, RequestMethod.DELETE, RequestMethod.OPTIONS})
public class TeacherController {
    
    @Autowired
    private StudentRepository studentRepository;
    
    @Autowired
    private ExamScoreRepository examScoreRepository;
    
    @GetMapping("/students")
    public ResponseEntity<?> getAllStudents() {
        List<Student> students = studentRepository.findAll();
        return ResponseEntity.ok(students);
    }
    
    @GetMapping("/scores")
    public ResponseEntity<?> getAllScores() {
        List<ExamScore> scores = examScoreRepository.findAllByOrderByExamDateAsc();
        return ResponseEntity.ok(scores);
    }
    
    // 添加获取考试名称列表的接口
    @GetMapping("/exams")
    public ResponseEntity<?> getExamNames() {
        List<ExamScore> scores = examScoreRepository.findAll();
        List<String> examNames = scores.stream()
            .map(ExamScore::getExamName)
            .distinct()
            .collect(Collectors.toList());
        return ResponseEntity.ok(examNames);
    }
    
    // 添加根据考试名称获取成绩的接口
    @GetMapping("/scores/exam/{examName}")
    public ResponseEntity<?> getScoresByExamName(@PathVariable String examName) {
        List<ExamScore> scores = examScoreRepository.findAll();
        List<ExamScore> filteredScores = scores.stream()
            .filter(score -> examName.equals(score.getExamName()))
            .collect(Collectors.toList());
        return ResponseEntity.ok(filteredScores);
    }
    
    @PutMapping("/scores/{id}")
    public ResponseEntity<?> updateScore(@PathVariable Long id, @RequestBody ExamScore updatedScore) {
        return examScoreRepository.findById(id)
            .map(score -> {
                // 更新成绩字段
                score.setProfessionalConcept(updatedScore.getProfessionalConcept());
                score.setProfessionalKnowledge(updatedScore.getProfessionalKnowledge());
                score.setProfessionalAbility(updatedScore.getProfessionalAbility());
                score.setCareerUnderstanding(updatedScore.getCareerUnderstanding());
                score.setCareChildren(updatedScore.getCareChildren());
                score.setDemeanorQuality(updatedScore.getDemeanorQuality());
                score.setChildDevelopment(updatedScore.getChildDevelopment());
                score.setMusicEducationKnowledge(updatedScore.getMusicEducationKnowledge());
                score.setMusicSkills(updatedScore.getMusicSkills());
                score.setCurriculumPlanning(updatedScore.getCurriculumPlanning());
                score.setEvaluationReflection(updatedScore.getEvaluationReflection());
                
                // 更新三级指标
                score.setLawCompliance(updatedScore.getLawCompliance());
                score.setProfessionalEthics(updatedScore.getProfessionalEthics());
                score.setChildHealth(updatedScore.getChildHealth());
                score.setRespectIndividuality(updatedScore.getRespectIndividuality());
                score.setPositivePersonality(updatedScore.getPositivePersonality());
                score.setProperDemeanor(updatedScore.getProperDemeanor());
                score.setChildDevelopmentMastery(updatedScore.getChildDevelopmentMastery());
                score.setIndividualDifferences(updatedScore.getIndividualDifferences());
                score.setMusicIssueKnowledge(updatedScore.getMusicIssueKnowledge());
                score.setMusicTeachingKnowledge(updatedScore.getMusicTeachingKnowledge());
                score.setMusicEducationTheory(updatedScore.getMusicEducationTheory());
                score.setMusicSkillsMastery(updatedScore.getMusicSkillsMastery());
                score.setActivityDesign(updatedScore.getActivityDesign());
                score.setResourceIntegration(updatedScore.getResourceIntegration());
                score.setObjectiveEvaluation(updatedScore.getObjectiveEvaluation());
                score.setImprovementSuggestions(updatedScore.getImprovementSuggestions());
                
                score.setTotalScore(updatedScore.getTotalScore());
                
                ExamScore savedScore = examScoreRepository.save(score);
                return ResponseEntity.ok(savedScore);
            })
            .orElse(ResponseEntity.notFound().build());
    }
    
    @PostMapping("/upload")
    public ResponseEntity<?> uploadScores(@RequestParam("file") MultipartFile file, 
                                         @RequestParam("examName") String examName) {
        try {
            // 解析Excel文件
            List<ExamScore> scores = parseExcelFile(file, examName);
            
            // 保存到数据库
            for (ExamScore score : scores) {
                // 检查学生是否存在，如果不存在则创建新学生
                Optional<Student> existingStudent = studentRepository.findByStudentId(
                    score.getStudent().getStudentId());
                
                Student student;
                if (existingStudent.isPresent()) {
                    student = existingStudent.get();
                    // 更新学生姓名（如果Excel中提供了）
                    if (score.getStudent().getName() != null && 
                        !score.getStudent().getName().isEmpty()) {
                        student.setName(score.getStudent().getName());
                        studentRepository.save(student);
                    }
                } else {
                    // 创建新学生，使用学号作为默认密码
                    student = new Student();
                    student.setStudentId(score.getStudent().getStudentId());
                    student.setName(score.getStudent().getName());
                    student.setPassword(score.getStudent().getStudentId()); // 默认密码为学号
                    student = studentRepository.save(student);
                }
                
                // 关联学生和成绩
                score.setStudent(student);
                examScoreRepository.save(score);
            }
            
            return ResponseEntity.ok(Map.of(
                "success", true,
                "message", "成绩上传成功，共处理 " + scores.size() + " 条记录"
            ));
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(500).body(Map.of(
                "success", false,
                "message", "上传失败: " + e.getMessage()
            ));
        }
    }
    
    private List<ExamScore> parseExcelFile(MultipartFile file, String examName) throws Exception {
        List<ExamScore> scores = new ArrayList<>();
        
        Workbook workbook = null;
        try (InputStream inputStream = file.getInputStream()) {
            if (file.getOriginalFilename().endsWith(".xlsx")) {
                workbook = new XSSFWorkbook(inputStream);
            } else if (file.getOriginalFilename().endsWith(".xls")) {
                workbook = new HSSFWorkbook(inputStream);
            } else {
                throw new IllegalArgumentException("不支持的文件格式，仅支持 .xls 和 .xlsx 文件");
            }
            
            Sheet sheet = workbook.getSheetAt(0); // 读取第一个工作表
            
            // 跳过标题行，从第二行开始读取数据
            for (int i = 1; i <= sheet.getLastRowNum(); i++) {
                Row row = sheet.getRow(i);
                if (row == null) continue;
                
                // 检查是否是空行
                boolean isEmptyRow = true;
                for (int j = 0; j < 30; j++) { // 增加检查的列数
                    Cell cell = row.getCell(j);
                    if (cell != null && cell.getCellType() != CellType.BLANK) {
                        isEmptyRow = false;
                        break;
                    }
                }
                if (isEmptyRow) continue;
                
                ExamScore score = new ExamScore();
                
                // 读取考试名称 (第1列)
                Cell examNameCell = row.getCell(0);
                String examNameFromFile = examNameCell != null ? examNameCell.getStringCellValue().trim() : "";
                score.setExamName(!examNameFromFile.isEmpty() ? examNameFromFile : examName);
                
                // 读取考试时间 (第2列)
                Cell examDateCell = row.getCell(1);
                if (examDateCell != null) {
                    if (examDateCell.getCellType() == CellType.STRING) {
                        // 尝试解析字符串格式的时间
                        try {
                            String dateStr = examDateCell.getStringCellValue().trim();
                            // 这里可以添加具体的日期解析逻辑，根据实际格式调整
                            score.setExamDate(LocalDateTime.now()); // 简化处理，实际应解析具体日期
                        } catch (Exception e) {
                            score.setExamDate(LocalDateTime.now());
                        }
                    } else if (examDateCell.getCellType() == CellType.NUMERIC) {
                        // Excel日期格式
                        if (DateUtil.isCellDateFormatted(examDateCell)) {
                            score.setExamDate(examDateCell.getDateCellValue().toInstant()
                                .atZone(java.time.ZoneId.systemDefault())
                                .toLocalDateTime());
                        } else {
                            score.setExamDate(LocalDateTime.now());
                        }
                    } else {
                        score.setExamDate(LocalDateTime.now());
                    }
                } else {
                    score.setExamDate(LocalDateTime.now());
                }
                
                // 读取学号 (第3列)
                Cell studentIdCell = row.getCell(2);
                if (studentIdCell == null) {
                    throw new IllegalArgumentException("第" + (i+1) + "行学号不能为空");
                }
                
                String studentId;
                if (studentIdCell.getCellType() == CellType.NUMERIC) {
                    studentId = String.valueOf((long) studentIdCell.getNumericCellValue());
                } else {
                    studentId = studentIdCell.getStringCellValue().trim();
                }
                
                // 验证学号格式 (8位数字，以1开头)
                if (!studentId.matches("^1\\d{7}$")) {
                    throw new IllegalArgumentException("第" + (i+1) + "行学号格式不正确: " + studentId + " (应为8位数字且以1开头)");
                }
                
                score.setStudentId(studentId);
                
                // 读取姓名 (第4列)
                Cell nameCell = row.getCell(3);
                if (nameCell == null) {
                    throw new IllegalArgumentException("第" + (i+1) + "行姓名不能为空");
                }
                String name = nameCell.getStringCellValue().trim();
                score.setStudentName(name);
                
                // 读取各项成绩
                score.setProfessionalConcept(getNumericCellValue(row.getCell(4))); // 1.专业理念
                score.setProfessionalKnowledge(getNumericCellValue(row.getCell(5))); // 2.专业知识
                score.setProfessionalAbility(getNumericCellValue(row.getCell(6))); // 3.专业能力
                score.setCareerUnderstanding(getNumericCellValue(row.getCell(7))); // 1.1职业理解
                score.setCareChildren(getNumericCellValue(row.getCell(8))); // 1.2关爱幼儿
                score.setDemeanorQuality(getNumericCellValue(row.getCell(9))); // 1.3仪态素质
                score.setChildDevelopment(getNumericCellValue(row.getCell(10))); // 2.1幼儿发展
                score.setMusicEducationKnowledge(getNumericCellValue(row.getCell(11))); // 2.2音教专业知识
                score.setMusicSkills(getNumericCellValue(row.getCell(12))); // 3.1音乐专业技能
                score.setCurriculumPlanning(getNumericCellValue(row.getCell(13))); // 3.2课程计划与实施
                score.setEvaluationReflection(getNumericCellValue(row.getCell(14))); // 3.3评价与反思
                
                // 三级指标
                score.setLawCompliance(getNumericCellValue(row.getCell(15))); // 1.1.1遵守教育法律法规
                score.setProfessionalEthics(getNumericCellValue(row.getCell(16))); // 1.1.2职业道德修养
                score.setChildHealth(getNumericCellValue(row.getCell(17))); // 1.2.1重视幼儿身心健康
                score.setRespectIndividuality(getNumericCellValue(row.getCell(18))); // 1.2.2尊重幼儿人格
                score.setPositivePersonality(getNumericCellValue(row.getCell(19))); // 1.3.1乐观向上
                score.setProperDemeanor(getNumericCellValue(row.getCell(20))); // 1.3.2衣着整洁
                score.setChildDevelopmentMastery(getNumericCellValue(row.getCell(21))); // 2.1.1掌握幼儿身心发展特点
                score.setIndividualDifferences(getNumericCellValue(row.getCell(22))); // 2.1.2了解个体差异
                score.setMusicIssueKnowledge(getNumericCellValue(row.getCell(23))); // 2.2.1了解音乐活动问题
                score.setMusicTeachingKnowledge(getNumericCellValue(row.getCell(24))); // 2.2.2掌握乐理与教学法
                score.setMusicEducationTheory(getNumericCellValue(row.getCell(25))); // 2.2.3了解音乐教育理论
                score.setMusicSkillsMastery(getNumericCellValue(row.getCell(26))); // 3.1.1音乐技能与素养
                score.setActivityDesign(getNumericCellValue(row.getCell(27))); // 3.2.1设计音乐活动能力
                score.setResourceIntegration(getNumericCellValue(row.getCell(28))); // 3.2.2整合资源能力
                score.setObjectiveEvaluation(getNumericCellValue(row.getCell(29))); // 3.3.1客观评价能力
                score.setImprovementSuggestions(getNumericCellValue(row.getCell(30))); // 3.3.2改善建议能力
                
                // 计算总分
                double totalScore = 0;
                totalScore += (score.getProfessionalConcept() != null ? score.getProfessionalConcept() : 0);
                totalScore += (score.getProfessionalKnowledge() != null ? score.getProfessionalKnowledge() : 0);
                totalScore += (score.getProfessionalAbility() != null ? score.getProfessionalAbility() : 0);
                totalScore += (score.getCareerUnderstanding() != null ? score.getCareerUnderstanding() : 0);
                totalScore += (score.getCareChildren() != null ? score.getCareChildren() : 0);
                totalScore += (score.getDemeanorQuality() != null ? score.getDemeanorQuality() : 0);
                totalScore += (score.getChildDevelopment() != null ? score.getChildDevelopment() : 0);
                totalScore += (score.getMusicEducationKnowledge() != null ? score.getMusicEducationKnowledge() : 0);
                totalScore += (score.getMusicSkills() != null ? score.getMusicSkills() : 0);
                totalScore += (score.getCurriculumPlanning() != null ? score.getCurriculumPlanning() : 0);
                totalScore += (score.getEvaluationReflection() != null ? score.getEvaluationReflection() : 0);
                totalScore += (score.getLawCompliance() != null ? score.getLawCompliance() : 0);
                totalScore += (score.getProfessionalEthics() != null ? score.getProfessionalEthics() : 0);
                totalScore += (score.getChildHealth() != null ? score.getChildHealth() : 0);
                totalScore += (score.getRespectIndividuality() != null ? score.getRespectIndividuality() : 0);
                totalScore += (score.getPositivePersonality() != null ? score.getPositivePersonality() : 0);
                totalScore += (score.getProperDemeanor() != null ? score.getProperDemeanor() : 0);
                totalScore += (score.getChildDevelopmentMastery() != null ? score.getChildDevelopmentMastery() : 0);
                totalScore += (score.getIndividualDifferences() != null ? score.getIndividualDifferences() : 0);
                totalScore += (score.getMusicIssueKnowledge() != null ? score.getMusicIssueKnowledge() : 0);
                totalScore += (score.getMusicTeachingKnowledge() != null ? score.getMusicTeachingKnowledge() : 0);
                totalScore += (score.getMusicEducationTheory() != null ? score.getMusicEducationTheory() : 0);
                totalScore += (score.getMusicSkillsMastery() != null ? score.getMusicSkillsMastery() : 0);
                totalScore += (score.getActivityDesign() != null ? score.getActivityDesign() : 0);
                totalScore += (score.getResourceIntegration() != null ? score.getResourceIntegration() : 0);
                totalScore += (score.getObjectiveEvaluation() != null ? score.getObjectiveEvaluation() : 0);
                totalScore += (score.getImprovementSuggestions() != null ? score.getImprovementSuggestions() : 0);
                score.setTotalScore(totalScore);
                
                scores.add(score);
            }
        } finally {
            if (workbook != null) {
                workbook.close();
            }
        }
        
        return scores;
    }
    
    private Double getNumericCellValue(Cell cell) {
        if (cell == null) return 0.0;
        
        switch (cell.getCellType()) {
            case NUMERIC:
                return cell.getNumericCellValue();
            case STRING:
                try {
                    return Double.parseDouble(cell.getStringCellValue().trim());
                } catch (NumberFormatException e) {
                    return 0.0;
                }
            default:
                return 0.0;
        }
    }
    
    // 导入需要的类
    private static class Map<K, V> extends java.util.HashMap<K, V> {
        public static <K, V> Map<K, V> of(K k1, V v1, K k2, V v2) {
            Map<K, V> map = new Map<>();
            map.put(k1, v1);
            map.put(k2, v2);
            return map;
        }
        
        public static <K, V> Map<K, V> of(K k1, V v1, K k2, V v2, K k3, V v3) {
            Map<K, V> map = new Map<>();
            map.put(k1, v1);
            map.put(k2, v2);
            map.put(k3, v3);
            return map;
        }
    }
}