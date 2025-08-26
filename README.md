# 音乐教学法学生评价系统

## 项目介绍

这是一个基于前后端分离架构的音乐教学法学生评价系统，用于评估幼教专业学生在音乐教学法课程中的学习成果。系统基于评价指标体系，对学生的学习成绩进行增值性评价，并提供AI分析与学习建议。

## 技术架构

### 前端
- Vue.js 2.x
- Element UI
- ECharts 数据可视化
- Vue Router 路由管理
- Axios HTTP 客户端

### 后端
- Spring Boot 2.6.3
- Spring Data JPA
- MySQL 8.0 数据库
- Redis 缓存
- Spring Security 安全框架
- JWT Token 认证

## 功能模块

### 1. 登录模块
- 学生登录
- 教师登录

### 2. 学生成绩展示模块
- 学生成绩变化趋势图（可选择一级、二级、三级指标）
- 知识点掌握情况图表
- 历次考试成绩列表
- AI分析与学习建议

### 3. 教师管理模块
- 学生成绩列表展示
- 考试成绩切换
- 成绩编辑功能
- Excel成绩导入导出

## 评价指标体系

### 一级指标
1. 专业理念
2. 专业知识
3. 专业能力

### 二级指标
1. 职业理解（1.1）
2. 关爱幼儿（1.2）
3. 仪态素质（1.3）
4. 幼儿发展（2.1）
5. 音教专业知识（2.2）
6. 音乐专业技能（3.1）
7. 课程计划与实施（3.2）
8. 评价与反思（3.3）

### 三级指标

#### 1.1 职业理解
1. 遵守教育法律法规，落实立德树人根本任务（1.1.1）
2. 具有良好的职业道德修养，为人师表（1.1.2）

#### 1.2 关爱幼儿
1. 重视幼儿身心健康（1.2.1）
2. 尊重幼儿人格，尊重个体差异，创造条件满足益于幼儿身心发展的不同需求（1.2.2）

#### 1.3 仪态素质
1. 乐观向上、热情开朗，有亲和力（1.3.1）
2. 衣着整洁得体，语言规范健康，举止文明（1.3.2）

#### 2.1 幼儿发展
1. 掌握不同年龄幼儿身心发展特点、规律和促进幼儿全面发展的策略与方法（2.1.1）
2. 了解幼儿在发展水平、速度与优势领域等方面的个体差异，掌握对应的策略与方法（2.1.2）

#### 2.2 音教专业知识
1. 了解幼儿在各种音乐活动中最容易出现的问题与适宜的对策（2.2.1）
2. 掌握幼儿园音乐教育的乐理与教学法知识，包括概念、意义、特点、目标、内容、原则和方法（2.2.2）
3. 了解幼儿音乐教育相关的理论，掌握幼儿音乐教育的最新教育理念（2.2.3）

#### 3.1 音乐专业技能
1. 具有良好的"弹"、"唱"、"跳"、"赏"的音乐技能与素养（3.1.1）

#### 3.2 课程计划与实施
1. 具备合理设计幼儿园歌唱活动、音乐欣赏活动、节奏乐活动、韵律活动的能力（3.2.1）
2. 能整合不同的资源开展高结构化与低结构化幼儿园音乐活动，具备自我探索能力、合作能力和创新能力（3.2.2）

#### 3.3 评价与反思
1. 能对教育活动、教育行为和学习情况进行客观情况（3.3.1）
2. 能根据评价结果提出进一步改善的意见（3.3.2）

## 系统界面

### 登录页面
![登录页面](frontend/src/assets/login.png)

### 学生成绩页面
![学生成绩页面](frontend/src/assets/student-dashboard.png)

### 教师管理页面
![教师管理页面](frontend/src/assets/teacher-dashboard.png)

## 快速开始

### 环境要求
- Node.js 12+
- Java 8+
- Maven 3.6+
- MySQL 8.0
- Redis 5.0+

### 安装步骤

#### 后端服务启动
```bash
# 进入后端目录
cd backend

# 修改数据库配置
# 编辑 src/main/resources/application.yml 文件，配置数据库连接信息

# 创建数据库
mysql -u root -p -e "CREATE DATABASE music_education CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;"

# 编译并运行
mvn spring-boot:run
```

#### 前端服务启动
```bash
# 进入前端目录
cd frontend

# 安装依赖
npm install

# 启动开发服务器
npm run dev
```

### 默认账户

#### 学生账户
- 学号: 00000001
- 密码: 123456

#### 教师账户
- 工号: 10000001
- 密码: 123456

## API 接口文档

### 认证接口
- POST /api/auth/login - 用户登录

### 学生接口
- GET /api/students/{id} - 获取学生信息
- GET /api/students/{id}/scores - 获取学生成绩列表

### 教师接口
- GET /api/teachers/students - 获取所有学生列表
- GET /api/teachers/scores - 获取所有成绩列表
- PUT /api/teachers/scores/{id} - 更新成绩
- POST /api/teachers/upload - 上传成绩文件

## 数据库设计

### students 表
```sql
CREATE TABLE students (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    student_id VARCHAR(50) UNIQUE NOT NULL,
    name VARCHAR(100) NOT NULL,
    password VARCHAR(100) NOT NULL
);
```

### teachers 表
```sql
CREATE TABLE teachers (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    teacher_id VARCHAR(50) UNIQUE NOT NULL,
    name VARCHAR(100) NOT NULL,
    password VARCHAR(100) NOT NULL
);
```

### exam_scores 表
```sql
CREATE TABLE exam_scores (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    student_id BIGINT,
    exam_name VARCHAR(100),
    exam_date DATETIME,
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
    total_score DOUBLE,
    FOREIGN KEY (student_id) REFERENCES students(id)
);
```

## 开发指南

### 前端开发
1. 组件结构
   - views: 页面级组件
   - components: 可复用组件
   - api: API接口封装
   - router: 路由配置
   - store: 状态管理

2. 代码规范
   - 使用ESLint进行代码检查
   - 组件命名使用大驼峰命名法
   - 变量命名使用小驼峰命名法

### 后端开发
1. 包结构
   - controller: 控制器层
   - service: 业务逻辑层
   - repository: 数据访问层
   - entity: 实体类
   - config: 配置类

2. 代码规范
   - 遵循阿里巴巴Java开发手册
   - 使用Swagger生成接口文档
   - 统一异常处理

## 部署说明

### 生产环境部署
1. 构建前端项目
```bash
cd frontend
npm run build
```

2. 将构建产物部署到Web服务器

3. 部署后端服务
```bash
cd backend
mvn package
java -jar target/music-education-system-1.0.0.jar
```

## 系统特点

1. **多维度评价**: 系统支持一级、二级、三级指标的多维度评价体系
2. **可视化展示**: 通过ECharts图表展示学生成绩变化趋势和知识点掌握情况
3. **个性化分析**: AI根据学生成绩变化提供个性化学习建议
4. **灵活管理**: 教师可以方便地管理学生信息和成绩数据
5. **数据导入**: 支持Excel格式的成绩数据导入导出
6. **指标筛选**: 学生成绩页面支持按不同级别指标筛选和展示图表# music-education-system
