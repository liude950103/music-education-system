<template>
  <div class="student-dashboard">
    <el-container>
      <el-header>
        <div class="header-content">
          <h2>音乐教学法成绩分析</h2>
          <el-button @click="logout">退出登录</el-button>
        </div>
      </el-header>
      
      <el-main>
        <!-- 指标选择 -->
        <div class="indicator-selector">
          <el-select v-model="selectedIndicatorLevel" @change="updateCharts" placeholder="请选择指标级别">
            <el-option label="一级指标" value="level1"></el-option>
            <el-option label="二级指标" value="level2"></el-option>
          </el-select>
        </div>

        <!-- 成绩图表 -->
        <div class="charts-container">
          <el-row :gutter="20">
            <el-col :span="12">
              <div class="chart-wrapper">
                <h3>总成绩变化趋势</h3>
                <div ref="scoreChart" class="chart"></div>
              </div>
            </el-col>
            <el-col :span="12">
              <div class="chart-wrapper">
                <h3>知识点掌握情况</h3>
                <div ref="knowledgeChart" class="chart"></div>
              </div>
            </el-col>
          </el-row>
        </div>
        
        <!-- 成绩列表 -->
        <div class="scores-table">
          <h3>历次考试成绩详情</h3>
          <el-table :data="examScores" border style="width: 100%">
            <el-table-column prop="examName" label="考试名称" width="180"></el-table-column>
            <el-table-column prop="totalScore" label="总分" width="100"></el-table-column>
            <el-table-column prop="professionalConcept" label="专业理念" width="120"></el-table-column>
            <el-table-column prop="professionalKnowledge" label="专业知识" width="120"></el-table-column>
            <el-table-column prop="professionalAbility" label="专业能力" width="120"></el-table-column>
            <el-table-column prop="examDate" label="考试日期" width="180"></el-table-column>
          </el-table>
        </div>
        
        <!-- AI分析建议 -->
        <div class="ai-analysis">
          <h3>AI分析与建议</h3>
          <el-card class="analysis-content">
            <div v-html="aiAnalysis"></div>
          </el-card>
        </div>
      </el-main>
    </el-container>
  </div>
</template>

<script>
import * as echarts from 'echarts'

export default {
  name: 'StudentDashboard',
  data() {
    return {
      selectedIndicatorLevel: 'level1', // 默认显示一级指标
      examScores: [
        {
          examName: '期中考试',
          totalScore: 85,
          professionalConcept: 80,
          professionalKnowledge: 90,
          professionalAbility: 85,
          careerUnderstanding: 75,
          careChildren: 80,
          demeanorQuality: 85,
          childDevelopment: 85,
          musicEducationKnowledge: 90,
          musicSkills: 95,
          curriculumPlanning: 80,
          evaluationReflection: 85,
          examDate: '2023-04-15'
        },
        {
          examName: '期末考试',
          totalScore: 92,
          professionalConcept: 88,
          professionalKnowledge: 95,
          professionalAbility: 93,
          careerUnderstanding: 85,
          careChildren: 88,
          demeanorQuality: 90,
          childDevelopment: 90,
          musicEducationKnowledge: 95,
          musicSkills: 98,
          curriculumPlanning: 90,
          evaluationReflection: 92,
          examDate: '2023-06-20'
        }
      ],
      aiAnalysis: `<p>根据您的成绩分析，您在专业知识方面表现优秀，建议继续保持并加强对专业理念的学习。</p>
                   <p>具体建议：</p>
                   <ol>
                     <li>加强音乐教育相关理论知识的学习，特别是幼儿发展规律相关内容</li>
                     <li>多参与实际教学活动，提升专业能力中的实践应用能力</li>
                     <li>关注教育法律法规更新，提升专业理念素养</li>
                   </ol>`
    }
  },
  mounted() {
    this.initCharts()
  },
  methods: {
    initCharts() {
      this.renderScoreChart()
      this.renderKnowledgeChart()
    },
    renderScoreChart() {
      // 总成绩变化趋势图
      const scoreChart = echarts.init(this.$refs.scoreChart)
      const scoreOption = {
        tooltip: {
          trigger: 'axis'
        },
        xAxis: {
          type: 'category',
          data: this.examScores.map(item => item.examName)
        },
        yAxis: {
          type: 'value'
        },
        series: [{
          data: this.examScores.map(item => item.totalScore),
          type: 'line',
          smooth: true
        }]
      }
      scoreChart.setOption(scoreOption)
    },
    renderKnowledgeChart() {
      // 知识点掌握情况图
      const knowledgeChart = echarts.init(this.$refs.knowledgeChart)
      
      let seriesData = []
      let legendData = []
      
      if (this.selectedIndicatorLevel === 'level1') {
        // 一级指标
        legendData = ['专业理念', '专业知识', '专业能力']
        seriesData = [
          {
            name: '专业理念',
            data: this.examScores.map(item => item.professionalConcept),
            type: 'line',
            smooth: true
          },
          {
            name: '专业知识',
            data: this.examScores.map(item => item.professionalKnowledge),
            type: 'line',
            smooth: true
          },
          {
            name: '专业能力',
            data: this.examScores.map(item => item.professionalAbility),
            type: 'line',
            smooth: true
          }
        ]
      } else {
        // 二级指标
        legendData = [
          '职业理解', '关爱幼儿', '仪态素质', 
          '幼儿发展', '音教专业知识', '音乐专业技能', 
          '课程计划与实施', '评价与反思'
        ]
        seriesData = [
          {
            name: '职业理解',
            data: this.examScores.map(item => item.careerUnderstanding),
            type: 'line',
            smooth: true
          },
          {
            name: '关爱幼儿',
            data: this.examScores.map(item => item.careChildren),
            type: 'line',
            smooth: true
          },
          {
            name: '仪态素质',
            data: this.examScores.map(item => item.demeanorQuality),
            type: 'line',
            smooth: true
          },
          {
            name: '幼儿发展',
            data: this.examScores.map(item => item.childDevelopment),
            type: 'line',
            smooth: true
          },
          {
            name: '音教专业知识',
            data: this.examScores.map(item => item.musicEducationKnowledge),
            type: 'line',
            smooth: true
          },
          {
            name: '音乐专业技能',
            data: this.examScores.map(item => item.musicSkills),
            type: 'line',
            smooth: true
          },
          {
            name: '课程计划与实施',
            data: this.examScores.map(item => item.curriculumPlanning),
            type: 'line',
            smooth: true
          },
          {
            name: '评价与反思',
            data: this.examScores.map(item => item.evaluationReflection),
            type: 'line',
            smooth: true
          }
        ]
      }
      
      const knowledgeOption = {
        tooltip: {
          trigger: 'axis'
        },
        legend: {
          data: legendData
        },
        xAxis: {
          type: 'category',
          data: this.examScores.map(item => item.examName)
        },
        yAxis: {
          type: 'value'
        },
        series: seriesData
      }
      knowledgeChart.setOption(knowledgeOption)
    },
    updateCharts() {
      this.renderKnowledgeChart()
    },
    logout() {
      localStorage.removeItem('token')
      localStorage.removeItem('userRole')
      this.$router.push('/')
    }
  }
}
</script>

<style scoped>
.student-dashboard {
  height: 100vh;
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

.indicator-selector {
  margin-bottom: 20px;
  text-align: right;
}

.charts-container {
  margin-bottom: 30px;
}

.chart-wrapper {
  background: #fff;
  padding: 20px;
  border-radius: 4px;
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);
}

.chart {
  width: 100%;
  height: 300px;
}

.scores-table {
  margin-bottom: 30px;
}

.ai-analysis {
  background: #fff;
  padding: 20px;
  border-radius: 4px;
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);
}

.analysis-content {
  min-height: 150px;
}
</style>