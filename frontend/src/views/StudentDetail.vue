<template>
  <div class="student-detail">
    <el-container>
      <el-header>
        <div class="header-content">
          <h2>学生 {{ student.name }} 成绩详情</h2>
          <el-button @click="goBack">返回</el-button>
        </div>
      </el-header>
      
      <el-main>
        <!-- 学生基本信息 -->
        <el-card class="student-info">
          <div slot="header">学生基本信息</div>
          <el-row :gutter="20">
            <el-col :span="8">学号: {{ student.id }}</el-col>
            <el-col :span="8">姓名: {{ student.name }}</el-col>
            <el-col :span="8">班级: 音乐教育2023级1班</el-col>
          </el-row>
        </el-card>
        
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
  name: 'StudentDetail',
  data() {
    return {
      student: {
        id: '001',
        name: '张三'
      },
      examScores: [
        {
          examName: '期中考试',
          totalScore: 85,
          professionalConcept: 80,
          professionalKnowledge: 90,
          professionalAbility: 85,
          examDate: '2023-04-15'
        },
        {
          examName: '期末考试',
          totalScore: 92,
          professionalConcept: 88,
          professionalKnowledge: 95,
          professionalAbility: 93,
          examDate: '2023-06-20'
        }
      ],
      aiAnalysis: `<p>该学生在专业知识方面表现优秀，建议继续保持并加强对专业理念的学习。</p>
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
      
      // 知识点掌握情况图
      const knowledgeChart = echarts.init(this.$refs.knowledgeChart)
      const knowledgeOption = {
        tooltip: {
          trigger: 'axis'
        },
        legend: {
          data: ['专业理念', '专业知识', '专业能力']
        },
        xAxis: {
          type: 'category',
          data: this.examScores.map(item => item.examName)
        },
        yAxis: {
          type: 'value'
        },
        series: [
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
      }
      knowledgeChart.setOption(knowledgeOption)
    },
    
    goBack() {
      this.$router.go(-1)
    }
  }
}
</script>

<style scoped>
.student-detail {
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

.student-info {
  margin-bottom: 20px;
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