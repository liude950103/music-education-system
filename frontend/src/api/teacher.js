import api from './auth'

// 获取所有学生
export const getAllStudents = () => {
  return api.get('/api/teachers/students')
}

// 获取所有成绩
export const getAllScores = () => {
  return api.get('/api/teachers/scores')
}

// 获取考试名称列表
export const getExamNames = () => {
  return api.get('/api/teachers/exams')
}

// 根据考试名称获取成绩
export const getScoresByExamName = (examName) => {
  return api.get(`/api/teachers/scores/exam/${encodeURIComponent(examName)}`)
}

// 更新成绩
export const updateScore = (id, scoreData) => {
  return api.put(`/api/teachers/scores/${id}`, scoreData)
}

// 上传成绩
export const uploadScores = (formData) => {
  return api.post('/api/teachers/upload', formData, {
    headers: {
      'Content-Type': 'multipart/form-data'
    }
  })
}

export default {
  getAllStudents,
  getAllScores,
  getExamNames,
  getScoresByExamName,
  updateScore,
  uploadScores
}