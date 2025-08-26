package com.education.music.controller;

import com.education.music.entity.Student;
import com.education.music.entity.Teacher;
import com.education.music.repository.StudentRepository;
import com.education.music.repository.TeacherRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.regex.Pattern;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*", allowedHeaders = "*", methods = {RequestMethod.GET, RequestMethod.POST, RequestMethod.PUT, RequestMethod.DELETE, RequestMethod.OPTIONS})
public class AuthController {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private TeacherRepository teacherRepository;

    // 学号格式: 8位数字，以1开头
    private static final Pattern STUDENT_ID_PATTERN = Pattern.compile("^1\\d{7}$");
    
    // 工号格式: 8位数字，以0开头
    private static final Pattern TEACHER_ID_PATTERN = Pattern.compile("^0\\d{7}$");

    @PostMapping("/login")
    public ResponseEntity<Map<String, Object>> login(@RequestBody Map<String, String> credentials) {
        String id = credentials.get("id");
        String password = credentials.get("password");
        
        Map<String, Object> response = new HashMap<>();
        
        try {
            // 根据ID格式自动判断是学生还是教师
            if (id != null && STUDENT_ID_PATTERN.matcher(id).matches()) {
                // 学生登录
                Optional<Student> studentOpt = studentRepository.findByStudentId(id);
                if (studentOpt.isPresent()) {
                    Student student = studentOpt.get();
                    if (student.getPassword().equals(password)) {
                        response.put("success", true);
                        response.put("message", "登录成功");
                        response.put("token", "student_" + id); // 简单的token生成，实际项目中应使用JWT
                        response.put("user", Map.of("id", student.getId(), "studentId", student.getStudentId(), "name", student.getName()));
                        response.put("role", "student");
                        return ResponseEntity.ok(response);
                    }
                }
                
                response.put("success", false);
                response.put("message", "学号或密码错误");
                return ResponseEntity.status(401).body(response);
            } else if (id != null && TEACHER_ID_PATTERN.matcher(id).matches()) {
                // 教师登录
                Optional<Teacher> teacherOpt = teacherRepository.findByTeacherId(id);
                if (teacherOpt.isPresent()) {
                    Teacher teacher = teacherOpt.get();
                    if (teacher.getPassword().equals(password)) {
                        response.put("success", true);
                        response.put("message", "登录成功");
                        response.put("token", "teacher_" + id); // 简单的token生成，实际项目中应使用JWT
                        response.put("user", Map.of("id", teacher.getId(), "teacherId", teacher.getTeacherId(), "name", teacher.getName()));
                        response.put("role", "teacher");
                        return ResponseEntity.ok(response);
                    }
                }
                
                response.put("success", false);
                response.put("message", "工号或密码错误");
                return ResponseEntity.status(401).body(response);
            } else {
                response.put("success", false);
                response.put("message", "账号格式不正确");
                return ResponseEntity.badRequest().body(response);
            }
        } catch (Exception e) {
            e.printStackTrace(); // 打印异常堆栈信息以便调试
            response.put("success", false);
            response.put("message", "登录过程中发生错误: " + e.getMessage());
            return ResponseEntity.status(500).body(response);
        }
    }
}