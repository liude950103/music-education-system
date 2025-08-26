<template>
  <div class="teacher-dashboard">
    <el-container>
      <el-header>
        <div class="header-content">
          <h2>音乐教学法学生评价管理系统</h2>
          <div class="user-actions">
            <span class="welcome-text">欢迎，{{ teacherName }}</span>
            <el-button @click="logout" type="danger" size="small">退出登录</el-button>
          </div>
        </div>
      </el-header>
      
      <el-main>
        <div class="toolbar">
          <el-select v-model="selectedExam" placeholder="请选择考试" @change="handleExamChange" :loading="loading">
            <el-option
              v-for="exam in examList"
              :key="exam"
              :label="exam"
              :value="exam">
            </el-option>
          </el-select>
          
          <el-button type="primary" @click="showUploadDialog">上传成绩</el-button>
        </div>
        
        <div class="students-table">
          <el-table :data="students" border style="width: 100%" max-height="500" v-loading="loading">
            <el-table-column prop="studentId" label="学号" width="100" fixed></el-table-column>
            <el-table-column prop="password" label="密码" width="100" fixed></el-table-column>
            <el-table-column prop="name" label="姓名" width="100" fixed>
              <template slot-scope="scope">
                <el-link @click="viewStudentDetail(scope.row.studentId)">{{ scope.row.name }}</el-link>
              </template>
            </el-table-column>
            <el-table-column prop="totalScore" label="总分" width="80"></el-table-column>
            
            <!-- 一级指标 -->
            <el-table-column prop="professionalConcept" label="专业理念" width="100">
              <template slot-scope="scope">
                <span @click="editScoreField(scope.row, 'professionalConcept')" class="editable-cell">
                  {{ scope.row.professionalConcept }}
                </span>
              </template>
            </el-table-column>
            <el-table-column prop="professionalKnowledge" label="专业知识" width="100">
              <template slot-scope="scope">
                <span @click="editScoreField(scope.row, 'professionalKnowledge')" class="editable-cell">
                  {{ scope.row.professionalKnowledge }}
                </span>
              </template>
            </el-table-column>
            <el-table-column prop="professionalAbility" label="专业能力" width="100">
              <template slot-scope="scope">
                <span @click="editScoreField(scope.row, 'professionalAbility')" class="editable-cell">
                  {{ scope.row.professionalAbility }}
                </span>
              </template>
            </el-table-column>
            
            <!-- 二级指标 -->
            <el-table-column prop="careerUnderstanding" label="1.1职业理解" width="120">
              <template slot-scope="scope">
                <span @click="editScoreField(scope.row, 'careerUnderstanding')" class="editable-cell">
                  {{ scope.row.careerUnderstanding }}
                </span>
              </template>
            </el-table-column>
            <el-table-column prop="careChildren" label="1.2关爱幼儿" width="120">
              <template slot-scope="scope">
                <span @click="editScoreField(scope.row, 'careChildren')" class="editable-cell">
                  {{ scope.row.careChildren }}
                </span>
              </template>
            </el-table-column>
            <el-table-column prop="demeanorQuality" label="1.3仪态素质" width="120">
              <template slot-scope="scope">
                <span @click="editScoreField(scope.row, 'demeanorQuality')" class="editable-cell">
                  {{ scope.row.demeanorQuality }}
                </span>
              </template>
            </el-table-column>
            <el-table-column prop="childDevelopment" label="2.1幼儿发展" width="120">
              <template slot-scope="scope">
                <span @click="editScoreField(scope.row, 'childDevelopment')" class="editable-cell">
                  {{ scope.row.childDevelopment }}
                </span>
              </template>
            </el-table-column>
            <el-table-column prop="musicEducationKnowledge" label="2.2音教专业知识" width="150">
              <template slot-scope="scope">
                <span @click="editScoreField(scope.row, 'musicEducationKnowledge')" class="editable-cell">
                  {{ scope.row.musicEducationKnowledge }}
                </span>
              </template>
            </el-table-column>
            <el-table-column prop="musicSkills" label="3.1音乐专业技能" width="140">
              <template slot-scope="scope">
                <span @click="editScoreField(scope.row, 'musicSkills')" class="editable-cell">
                  {{ scope.row.musicSkills }}
                </span>
              </template>
            </el-table-column>
            <el-table-column prop="curriculumPlanning" label="3.2课程计划与实施" width="150">
              <template slot-scope="scope">
                <span @click="editScoreField(scope.row, 'curriculumPlanning')" class="editable-cell">
                  {{ scope.row.curriculumPlanning }}
                </span>
              </template>
            </el-table-column>
            <el-table-column prop="evaluationReflection" label="3.3评价与反思" width="140">
              <template slot-scope="scope">
                <span @click="editScoreField(scope.row, 'evaluationReflection')" class="editable-cell">
                  {{ scope.row.evaluationReflection }}
                </span>
              </template>
            </el-table-column>
            
            <!-- 三级指标 -->
            <el-table-column prop="lawCompliance" label="1.1.1遵守法规" width="120">
              <template slot-scope="scope">
                <span @click="editScoreField(scope.row, 'lawCompliance')" class="editable-cell">
                  {{ scope.row.lawCompliance }}
                </span>
              </template>
            </el-table-column>
            <el-table-column prop="professionalEthics" label="1.1.2职业道德" width="120">
              <template slot-scope="scope">
                <span @click="editScoreField(scope.row, 'professionalEthics')" class="editable-cell">
                  {{ scope.row.professionalEthics }}
                </span>
              </template>
            </el-table-column>
            <el-table-column prop="childHealth" label="1.2.1身心健康" width="120">
              <template slot-scope="scope">
                <span @click="editScoreField(scope.row, 'childHealth')" class="editable-cell">
                  {{ scope.row.childHealth }}
                </span>
              </template>
            </el-table-column>
            <el-table-column prop="respectIndividuality" label="1.2.2尊重个体" width="120">
              <template slot-scope="scope">
                <span @click="editScoreField(scope.row, 'respectIndividuality')" class="editable-cell">
                  {{ scope.row.respectIndividuality }}
                </span>
              </template>
            </el-table-column>
            <el-table-column prop="positivePersonality" label="1.3.1乐观开朗" width="120">
              <template slot-scope="scope">
                <span @click="editScoreField(scope.row, 'positivePersonality')" class="editable-cell">
                  {{ scope.row.positivePersonality }}
                </span>
              </template>
            </el-table-column>
            <el-table-column prop="properDemeanor" label="1.3.2仪态得体" width="120">
              <template slot-scope="scope">
                <span @click="editScoreField(scope.row, 'properDemeanor')" class="editable-cell">
                  {{ scope.row.properDemeanor }}
                </span>
              </template>
            </el-table-column>
            <el-table-column prop="childDevelopmentMastery" label="2.1.1发展特点" width="120">
              <template slot-scope="scope">
                <span @click="editScoreField(scope.row, 'childDevelopmentMastery')" class="editable-cell">
                  {{ scope.row.childDevelopmentMastery }}
                </span>
              </template>
            </el-table-column>
            <el-table-column prop="individualDifferences" label="2.1.2个体差异" width="120">
              <template slot-scope="scope">
                <span @click="editScoreField(scope.row, 'individualDifferences')" class="editable-cell">
                  {{ scope.row.individualDifferences }}
                </span>
              </template>
            </el-table-column>
            <el-table-column prop="musicIssueKnowledge" label="2.2.1问题对策" width="120">
              <template slot-scope="scope">
                <span @click="editScoreField(scope.row, 'musicIssueKnowledge')" class="editable-cell">
                  {{ scope.row.musicIssueKnowledge }}
                </span>
              </template>
            </el-table-column>
            <el-table-column prop="musicTeachingKnowledge" label="2.2.2教学法知识" width="120">
              <template slot-scope="scope">
                <span @click="editScoreField(scope.row, 'musicTeachingKnowledge')" class="editable-cell">
                  {{ scope.row.musicTeachingKnowledge }}
                </span>
              </template>
            </el-table-column>
            <el-table-column prop="musicEducationTheory" label="2.2.3教育理论" width="120">
              <template slot-scope="scope">
                <span @click="editScoreField(scope.row, 'musicEducationTheory')" class="editable-cell">
                  {{ scope.row.musicEducationTheory }}
                </span>
              </template>
            </el-table-column>
            <el-table-column prop="musicSkillsMastery" label="3.1.1技能素养" width="120">
              <template slot-scope="scope">
                <span @click="editScoreField(scope.row, 'musicSkillsMastery')" class="editable-cell">
                  {{ scope.row.musicSkillsMastery }}
                </span>
              </template>
            </el-table-column>
            <el-table-column prop="activityDesign" label="3.2.1活动设计" width="120">
              <template slot-scope="scope">
                <span @click="editScoreField(scope.row, 'activityDesign')" class="editable-cell">
                  {{ scope.row.activityDesign }}
                </span>
              </template>
            </el-table-column>
            <el-table-column prop="resourceIntegration" label="3.2.2资源整合" width="120">
              <template slot-scope="scope">
                <span @click="editScoreField(scope.row, 'resourceIntegration')" class="editable-cell">
                  {{ scope.row.resourceIntegration }}
                </span>
              </template>
            </el-table-column>
            <el-table-column prop="objectiveEvaluation" label="3.3.1客观评价" width="120">
              <template slot-scope="scope">
                <span @click="editScoreField(scope.row, 'objectiveEvaluation')" class="editable-cell">
                  {{ scope.row.objectiveEvaluation }}
                </span>
              </template>
            </el-table-column>
            <el-table-column prop="improvementSuggestions" label="3.3.2改善建议" width="120">
              <template slot-scope="scope">
                <span @click="editScoreField(scope.row, 'improvementSuggestions')" class="editable-cell">
                  {{ scope.row.improvementSuggestions }}
                </span>
              </template>
            </el-table-column>
            
            <el-table-column label="操作" width="150" fixed="right">
              <template slot-scope="scope">
                <el-button size="mini" @click="editScore(scope.row)">编辑</el-button>
              </template>
            </el-table-column>
          </el-table>
        </div>
      </el-main>
    </el-container>
    
    <!-- 上传成绩对话框 -->
    <el-dialog title="上传成绩" :visible.sync="uploadDialogVisible" width="40%">
      <el-form :model="uploadForm" ref="uploadForm" label-width="80px">
        <el-form-item label="考试名称" prop="examName" :rules="[{ required: true, message: '请输入考试名称', trigger: 'blur' }]">
          <el-input v-model="uploadForm.examName" placeholder="请输入考试名称"></el-input>
        </el-form-item>
        <div class="upload-container">
          <el-button type="primary" @click="downloadTemplate">下载模板</el-button>
          <el-upload
            class="upload-demo"
            action="/api/teachers/upload"
            :on-success="handleUploadSuccess"
            :on-error="handleUploadError"
            :before-upload="beforeUpload"
            :data="{examName: uploadForm.examName}"
            :auto-upload="false"
            ref="upload"
            style="margin-top: 20px;">
            <el-button size="small" type="success" slot="trigger">选取文件</el-button>
            <el-button size="small" type="primary" @click="submitUpload" :loading="uploadLoading" style="margin-left: 10px;">上传到服务器</el-button>
            <div slot="tip" class="el-upload__tip">只能上传xls/xlsx文件，且不超过10MB</div>
          </el-upload>
        </div>
      </el-form>
      <span slot="footer" class="dialog-footer">
        <el-button @click="uploadDialogVisible = false">取 消</el-button>
      </span>
    </el-dialog>
    
    <!-- 编辑成绩对话框 -->
    <el-dialog title="编辑成绩" :visible.sync="editDialogVisible" width="60%">
      <el-form :model="currentStudent" label-width="160px" max-height="400" :rules="rules" ref="scoreForm">
        <el-form-item label="学号">
          <el-input v-model="currentStudent.studentId" disabled></el-input>
        </el-form-item>
        <el-form-item label="密码">
          <el-input v-model="currentStudent.password"></el-input>
        </el-form-item>
        <el-form-item label="姓名">
          <el-input v-model="currentStudent.name" disabled></el-input>
        </el-form-item>
        <el-form-item label="总分">
          <el-input v-model="currentStudent.totalScore" disabled></el-input>
        </el-form-item>
        
        <h3>一级指标</h3>
        <el-row :gutter="20">
          <el-col :span="8">
            <el-form-item label="专业理念">
              <el-input v-model="currentStudent.professionalConcept"></el-input>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="专业知识">
              <el-input v-model="currentStudent.professionalKnowledge"></el-input>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="专业能力">
              <el-input v-model="currentStudent.professionalAbility"></el-input>
            </el-form-item>
          </el-col>
        </el-row>
        
        <h3>二级指标</h3>
        <el-row :gutter="20">
          <el-col :span="8">
            <el-form-item label="1.1职业理解">
              <el-input v-model="currentStudent.careerUnderstanding"></el-input>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="1.2关爱幼儿">
              <el-input v-model="currentStudent.careChildren"></el-input>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="1.3仪态素质">
              <el-input v-model="currentStudent.demeanorQuality"></el-input>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="2.1幼儿发展">
              <el-input v-model="currentStudent.childDevelopment"></el-input>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="2.2音教专业知识">
              <el-input v-model="currentStudent.musicEducationKnowledge"></el-input>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="3.1音乐专业技能">
              <el-input v-model="currentStudent.musicSkills"></el-input>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="3.2课程计划与实施">
              <el-input v-model="currentStudent.curriculumPlanning"></el-input>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="3.3评价与反思">
              <el-input v-model="currentStudent.evaluationReflection"></el-input>
            </el-form-item>
          </el-col>
        </el-row>
        
        <h3>三级指标</h3>
        <el-row :gutter="20">
          <el-col :span="8">
            <el-form-item label="1.1.1遵守法规">
              <el-input v-model="currentStudent.lawCompliance"></el-input>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="1.1.2职业道德">
              <el-input v-model="currentStudent.professionalEthics"></el-input>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="1.2.1身心健康">
              <el-input v-model="currentStudent.childHealth"></el-input>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="1.2.2尊重个体">
              <el-input v-model="currentStudent.respectIndividuality"></el-input>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="1.3.1乐观开朗">
              <el-input v-model="currentStudent.positivePersonality"></el-input>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="1.3.2仪态得体">
              <el-input v-model="currentStudent.properDemeanor"></el-input>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="2.1.1发展特点">
              <el-input v-model="currentStudent.childDevelopmentMastery"></el-input>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="2.1.2个体差异">
              <el-input v-model="currentStudent.individualDifferences"></el-input>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="2.2.1问题对策">
              <el-input v-model="currentStudent.musicIssueKnowledge"></el-input>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="2.2.2教学法知识">
              <el-input v-model="currentStudent.musicTeachingKnowledge"></el-input>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="2.2.3教育理论">
              <el-input v-model="currentStudent.musicEducationTheory"></el-input>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="3.1.1技能素养">
              <el-input v-model="currentStudent.musicSkillsMastery"></el-input>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="3.2.1活动设计">
              <el-input v-model="currentStudent.activityDesign"></el-input>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="3.2.2资源整合">
              <el-input v-model="currentStudent.resourceIntegration"></el-input>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="3.3.1客观评价">
              <el-input v-model="currentStudent.objectiveEvaluation"></el-input>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="3.3.2改善建议">
              <el-input v-model="currentStudent.improvementSuggestions"></el-input>
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
      <span slot="footer" class="dialog-footer">
        <el-button @click="editDialogVisible = false">取 消</el-button>
        <el-button type="primary" @click="saveScore">保 存</el-button>
      </span>
    </el-dialog>
  </div>
</template>

<script>
import axios from 'axios'
import api from '@/api/teacher'

export default {
  name: 'TeacherDashboard',
  data() {
    return {
      teacherName: '教师',
      selectedExam: '',
      examList: [],
      students: [],
      uploadDialogVisible: false,
      editDialogVisible: false,
      fieldEditDialogVisible: false,
      uploadFile: null,
      uploadLoading: false,
      uploadForm: {
        examName: ''
      },
      currentStudent: {},
      fieldEditForm: {
        studentId: '',
        field: '',
        value: ''
      },
      fieldEditLabel: '',
      loading: false, // 添加加载状态
      rules: {
        professionalConcept: [
          { required: true, message: '请输入专业理念分数', trigger: 'blur' }
        ],
        professionalKnowledge: [
          { required: true, message: '请输入专业知识分数', trigger: 'blur' }
        ],
        professionalAbility: [
          { required: true, message: '请输入专业能力分数', trigger: 'blur' }
        ]
      }
    }
  },
  mounted() {
    this.loadExamList()
    this.loadTeacherInfo()
  },
  methods: {
    // 生成指定范围的随机分数
    getRandomScore(min = 60, max = 100) {
      return Math.floor(Math.random() * (max - min + 1)) + min;
    },
    
    // 创建学生数据
    createStudentData(studentId, name) {
      const data = {
        studentId,
        password: '123456',
        name,
        // 一级指标
        professionalConcept: this.getRandomScore(70, 95), // 专业理念
        professionalKnowledge: this.getRandomScore(70, 95), // 专业知识
        professionalAbility: this.getRandomScore(70, 95), // 专业能力
        
        // 二级指标
        careerUnderstanding: this.getRandomScore(70, 95), // 1.1职业理解
        careChildren: this.getRandomScore(70, 95), // 1.2关爱幼儿
        demeanorQuality: this.getRandomScore(70, 95), // 1.3仪态素质
        childDevelopment: this.getRandomScore(70, 95), // 2.1幼儿发展
        musicEducationKnowledge: this.getRandomScore(70, 95), // 2.2音教专业知识
        musicSkills: this.getRandomScore(70, 95), // 3.1音乐专业技能
        curriculumPlanning: this.getRandomScore(70, 95), // 3.2课程计划与实施
        evaluationReflection: this.getRandomScore(70, 95), // 3.3评价与反思
        
        // 三级指标
        lawCompliance: this.getRandomScore(70, 95), // 1.1.1遵守法规
        professionalEthics: this.getRandomScore(70, 95), // 1.1.2职业道德
        childHealth: this.getRandomScore(70, 95), // 1.2.1身心健康
        respectIndividuality: this.getRandomScore(70, 95), // 1.2.2尊重个体
        positivePersonality: this.getRandomScore(70, 95), // 1.3.1乐观开朗
        properDemeanor: this.getRandomScore(70, 95), // 1.3.2仪态得体
        childDevelopmentMastery: this.getRandomScore(70, 95), // 2.1.1发展特点
        individualDifferences: this.getRandomScore(70, 95), // 2.1.2个体差异
        musicIssueKnowledge: this.getRandomScore(70, 95), // 2.2.1问题对策
        musicTeachingKnowledge: this.getRandomScore(70, 95), // 2.2.2教学法知识
        musicEducationTheory: this.getRandomScore(70, 95), // 2.2.3教育理论
        musicSkillsMastery: this.getRandomScore(70, 95), // 3.1.1技能素养
        activityDesign: this.getRandomScore(70, 95), // 3.2.1活动设计
        resourceIntegration: this.getRandomScore(70, 95), // 3.2.2资源整合
        objectiveEvaluation: this.getRandomScore(70, 95), // 3.3.1客观评价
        improvementSuggestions: this.getRandomScore(70, 95) // 3.3.2改善建议
      };
      
      // 计算总分（这里简单取平均分）
      const scores = Object.values(data).filter(v => typeof v === 'number');
      data.totalScore = Math.round(scores.reduce((sum, score) => sum + score, 0) / scores.length);
      
      return data;
    },
    
    loadStudents() {
      // 模拟加载学生数据
      this.students = [
        {
          studentId: '10000001',
          password: '123456',
          name: '张三',
          totalScore: 85,
          professionalConcept: 80,
          professionalKnowledge: 90,
          professionalAbility: 85,
          careerUnderstanding: 80,
          careChildren: 85,
          demeanorQuality: 75,
          childDevelopment: 90,
          musicEducationKnowledge: 95,
          musicSkills: 80,
          curriculumPlanning: 85,
          evaluationReflection: 90,
          lawCompliance: 85,
          professionalEthics: 80,
          childHealth: 85,
          respectIndividuality: 85,
          positivePersonality: 80,
          properDemeanor: 75,
          childDevelopmentMastery: 90,
          individualDifferences: 85,
          musicIssueKnowledge: 90,
          musicTeachingKnowledge: 95,
          musicEducationTheory: 90,
          musicSkillsMastery: 85,
          activityDesign: 90,
          resourceIntegration: 85,
          objectiveEvaluation: 90,
          improvementSuggestions: 85
        },
        {
          studentId: '10000002',
          password: '123456',
          name: '李四',
          totalScore: 92,
          professionalConcept: 88,
          professionalKnowledge: 95,
          professionalAbility: 93,
          careerUnderstanding: 85,
          careChildren: 90,
          demeanorQuality: 88,
          childDevelopment: 95,
          musicEducationKnowledge: 98,
          musicSkills: 90,
          curriculumPlanning: 92,
          evaluationReflection: 95,
          lawCompliance: 88,
          professionalEthics: 90,
          childHealth: 92,
          respectIndividuality: 90,
          positivePersonality: 88,
          properDemeanor: 85,
          childDevelopmentMastery: 95,
          individualDifferences: 92,
          musicIssueKnowledge: 95,
          musicTeachingKnowledge: 98,
          musicEducationTheory: 95,
          musicSkillsMastery: 90,
          activityDesign: 92,
          resourceIntegration: 90,
          objectiveEvaluation: 95,
          improvementSuggestions: 92
        }
      ];
    },
    
    loadTeacherInfo() {
      // 从localStorage获取教师信息
      const user = JSON.parse(localStorage.getItem('user') || '{}')
      this.teacherName = user.name || '教师'
    },
    
    // 加载考试列表
    loadExamList() {
      // 获取考试名称列表
      api.getExamNames()
        .then(response => {
          this.examList = response.data
          if (this.examList.length > 0) {
            // 默认选择最近一次考试（最后一个）
            this.selectedExam = this.examList[this.examList.length - 1]
            this.loadStudentsByExam(this.selectedExam)
          }
        })
        .catch(error => {
          console.error('获取考试列表失败:', error)
          // 修复可选链操作符语法错误
          var errorMessage = '获取考试列表失败';
          if (error.response && error.response.data && error.response.data.message) {
            errorMessage += ': ' + error.response.data.message;
          } else if (error.message) {
            errorMessage += ': ' + error.message;
          }
          this.$message.error(errorMessage);
        })
    },
    
    // 根据考试名称加载学生成绩
    loadStudentsByExam(examName) {
      // 显示加载状态
      this.loading = true;
      
      // 使用专门的API函数替代直接axios调用
      api.getScoresByExamName(examName)
        .then(response => {
          // 将成绩数据转换为学生数据格式
          this.students = response.data.map(score => {
            return {
              id: score.id,
              studentId: score.studentId,
              password: score.studentId, // 默认密码为学号
              name: score.studentName,
              totalScore: score.totalScore,
              professionalConcept: score.professionalConcept,
              professionalKnowledge: score.professionalKnowledge,
              professionalAbility: score.professionalAbility,
              careerUnderstanding: score.careerUnderstanding,
              careChildren: score.careChildren,
              demeanorQuality: score.demeanorQuality,
              childDevelopment: score.childDevelopment,
              musicEducationKnowledge: score.musicEducationKnowledge,
              musicSkills: score.musicSkills,
              curriculumPlanning: score.curriculumPlanning,
              evaluationReflection: score.evaluationReflection,
              lawCompliance: score.lawCompliance,
              professionalEthics: score.professionalEthics,
              childHealth: score.childHealth,
              respectIndividuality: score.respectIndividuality,
              positivePersonality: score.positivePersonality,
              properDemeanor: score.properDemeanor,
              childDevelopmentMastery: score.childDevelopmentMastery,
              individualDifferences: score.individualDifferences,
              musicIssueKnowledge: score.musicIssueKnowledge,
              musicTeachingKnowledge: score.musicTeachingKnowledge,
              musicEducationTheory: score.musicEducationTheory,
              musicSkillsMastery: score.musicSkillsMastery,
              activityDesign: score.activityDesign,
              resourceIntegration: score.resourceIntegration,
              objectiveEvaluation: score.objectiveEvaluation,
              improvementSuggestions: score.improvementSuggestions
            }
          })
        })
        .catch(error => {
          console.error('获取学生成绩失败:', error)
          // 修复可选链操作符语法错误
          var errorMessage = '获取学生成绩失败';
          if (error.response && error.response.data && error.response.data.message) {
            errorMessage += ': ' + error.response.data.message;
          } else if (error.message) {
            errorMessage += ': ' + error.message;
          }
          this.$message.error(errorMessage);
        })
        .finally(() => {
          // 结束加载状态
          this.loading = false;
        })
    },
    
    // 处理考试切换
    handleExamChange(value) {
      if (value) {
        this.loadStudentsByExam(value)
      } else {
        this.students = []
      }
    },
    
    showUploadDialog() {
      this.uploadForm.examName = '';
      this.uploadDialogVisible = true;
    },
    
    downloadTemplate() {
      // 下载模板文件
      const link = document.createElement('a');
      link.href = '/api/files/template';
      link.download = '成绩导入模板.xlsx';
      link.click();
      this.$message.success('模板下载成功');
    },
    
    beforeUpload(file) {
      const isXls = file.type === 'application/vnd.ms-excel' || 
                   file.type === 'application/vnd.openxmlformats-officedocument.spreadsheetml.sheet';
      const isLt10M = file.size / 1024 / 1024 < 10;
      
      if (!isXls) {
        this.$message.error('上传文件只能是 xls/xlsx 格式!');
      }
      if (!isLt10M) {
        this.$message.error('上传文件大小不能超过 10MB!');
      }
      
      this.uploadFile = file;
      return isXls && isLt10M;
    },
    
    submitUpload() {
      this.$refs.uploadForm.validate((valid) => {
        if (valid) {
          if (!this.uploadFile) {
            this.$message.error('请先选择文件');
            return;
          }
          
          this.uploadLoading = true;
          this.$refs.upload.submit();
        }
      });
    },
    
    handleUploadSuccess(response, file, fileList) {
      this.uploadLoading = false;
      if (response.success) {
        this.$message.success(response.message);
        this.uploadDialogVisible = false;
        // 重新加载当前考试的学生数据
        this.loadStudentsByExam(this.selectedExam);
      } else {
        this.$message.error(response.message);
      }
    },
    
    handleUploadError(err, file, fileList) {
      this.uploadLoading = false;
      this.$message.error('上传失败: ' + (err.message || '未知错误'));
    },
    
    editScore(row) {
      this.currentStudent = { ...row };
      this.editDialogVisible = true;
    },
    
    editScoreField(row, field) {
      this.fieldEditForm.studentId = row.studentId;
      this.fieldEditForm.field = field;
      this.fieldEditForm.value = row[field];
      
      // 设置标签
      const fieldLabels = {
        'professionalConcept': '专业理念',
        'professionalKnowledge': '专业知识',
        'professionalAbility': '专业能力',
        'careerUnderstanding': '1.1职业理解',
        'careChildren': '1.2关爱幼儿',
        'demeanorQuality': '1.3仪态素质',
        'childDevelopment': '2.1幼儿发展',
        'musicEducationKnowledge': '2.2音教专业知识',
        'musicSkills': '3.1音乐专业技能',
        'curriculumPlanning': '3.2课程计划与实施',
        'evaluationReflection': '3.3评价与反思',
        'lawCompliance': '1.1.1遵守法规',
        'professionalEthics': '1.1.2职业道德',
        'childHealth': '1.2.1身心健康',
        'respectIndividuality': '1.2.2尊重个体',
        'positivePersonality': '1.3.1乐观开朗',
        'properDemeanor': '1.3.2仪态得体',
        'childDevelopmentMastery': '2.1.1发展特点',
        'individualDifferences': '2.1.2个体差异',
        'musicIssueKnowledge': '2.2.1问题对策',
        'musicTeachingKnowledge': '2.2.2教学法知识',
        'musicEducationTheory': '2.2.3教育理论',
        'musicSkillsMastery': '3.1.1技能素养',
        'activityDesign': '3.2.1活动设计',
        'resourceIntegration': '3.2.2资源整合',
        'objectiveEvaluation': '3.3.1客观评价',
        'improvementSuggestions': '3.3.2改善建议'
      };
      
      this.fieldEditLabel = fieldLabels[field] || field;
      this.fieldEditDialogVisible = true;
    },
    
    saveFieldEdit() {
      // 更新学生数据
      const studentIndex = this.students.findIndex(s => s.studentId === this.fieldEditForm.studentId);
      if (studentIndex !== -1) {
        this.students[studentIndex][this.fieldEditForm.field] = parseFloat(this.fieldEditForm.value) || 0;
        this.$message.success('成绩更新成功');
      }
      this.fieldEditDialogVisible = false;
    },
    
    saveEdit() {
      this.$refs.scoreForm.validate((valid) => {
        if (valid) {
          // 更新学生数据
          const studentIndex = this.students.findIndex(s => s.studentId === this.currentStudent.studentId);
          if (studentIndex !== -1) {
            this.students.splice(studentIndex, 1, { ...this.currentStudent });
            this.$message.success('成绩更新成功');
          }
          this.editDialogVisible = false;
        }
      });
    },
    
    viewStudentDetail(studentId) {
      this.$router.push(`/student/${studentId}`);
    },
    
    logout() {
      localStorage.removeItem('token');
      localStorage.removeItem('userRole');
      localStorage.removeItem('user');
      this.$router.push('/');
    }
  }
}
</script>

<style scoped>
.teacher-dashboard {
  background-color: #f0f2f5;
  min-height: calc(100vh - 60px);
  padding: 20px;
}

.el-header {
  background-color: #409EFF;
  color: #fff;
  line-height: 60px;
}

.header-content {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.toolbar {
  margin-bottom: 20px;
  display: flex;
  justify-content: space-between;
  align-items: center;
}
      
.toolbar-buttons {
  display: flex;
  gap: 10px;
}

.students-table {
  background: #fff;
  padding: 20px;
  border-radius: 4px;
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);
}

.upload-container {
  text-align: center;
}

h3 {
  margin: 20px 0 10px 0;
  padding-bottom: 5px;
  border-bottom: 1px solid #eee;
}

.editable-cell {
  cursor: pointer;
  padding: 4px;
  border-radius: 4px;
}

.editable-cell:hover {
  background-color: #ecf5ff;
  color: #409eff;
}
</style>