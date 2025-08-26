<template>
  <div class="login-container">
    <div class="login-box">
      <div class="logo-container">
        <img src="@/assets/logo.svg" alt="音乐教学系统" class="logo" />
        <h2>音乐教学法学生评价管理系统</h2>
      </div>
      <el-form :model="loginForm" :rules="loginRules" ref="loginForm" class="login-form">
        <el-form-item label="账号" prop="id">
          <el-input v-model="loginForm.id" placeholder="请输入学号或工号">
            <i slot="prefix" class="el-input__icon el-icon-user"></i>
          </el-input>
        </el-form-item>
        
        <el-form-item label="密码" prop="password">
          <el-input type="password" v-model="loginForm.password" placeholder="请输入密码" show-password>
            <i slot="prefix" class="el-input__icon el-icon-lock"></i>
          </el-input>
        </el-form-item>
        
        <el-form-item>
          <el-button type="primary" @click="handleLogin" :loading="loading" class="login-button">登录</el-button>
        </el-form-item>
      </el-form>
    </div>
  </div>
</template>

<script>
import axios from 'axios'

export default {
  name: 'Login',
  data() {
    return {
      loginForm: {
        id: '',
        password: ''
      },
      loginRules: {
        id: [
          { required: true, message: '请输入学号或工号', trigger: 'blur' }
        ],
        password: [
          { required: true, message: '请输入密码', trigger: 'blur' }
        ]
      },
      loading: false
    }
  },
  methods: {
    handleLogin() {
      this.$refs.loginForm.validate((valid) => {
        if (valid) {
          this.loading = true
          
          // 构造登录凭据对象
          const credentials = {
            id: this.loginForm.id,
            password: this.loginForm.password
          }
          
          // 发送登录请求
          axios.post('http://localhost:9090/api/auth/login', credentials)
            .then(response => {
              this.loading = false
              if (response.data.success) {
                // 保存 token 和用户角色到本地存储
                localStorage.setItem('token', response.data.token)
                localStorage.setItem('userRole', response.data.role)
                
                // 跳转到对应的角色页面
                if (response.data.role === 'student') {
                  this.$router.push('/student')
                } else {
                  this.$router.push('/teacher')
                }
              } else {
                this.$message.error(response.data.message || '登录失败')
              }
            })
            .catch(error => {
              this.loading = false
              console.error('登录请求失败:', error)
              if (error.response) {
                // 服务器返回了错误响应
                if (error.response.status === 404) {
                  this.$message.error('登录接口未找到，请检查后端服务是否正常运行')
                } else if (error.response.status === 401) {
                  this.$message.error('用户名或密码错误')
                } else {
                  this.$message.error(`登录失败: ${error.response.statusText}`)
                }
              } else if (error.request) {
                // 请求已发出但没有收到响应
                this.$message.error('无法连接到服务器，请检查网络连接和后端服务')
              } else {
                // 其他错误
                this.$message.error('登录请求发生错误: ' + error.message)
              }
            })
        } else {
          console.log('表单验证失败')
          return false
        }
      })
    }
  }
}
</script>

<style scoped>
.login-container {
  display: flex;
  justify-content: center;
  align-items: center;
  height: 100vh;
  background: url('../assets/login-bg.svg') no-repeat center center;
  background-size: cover;
}

.login-box {
  width: 400px;
  padding: 40px 30px;
  background: rgba(255, 255, 255, 0.9);
  border-radius: 10px;
  box-shadow: 0 15px 35px rgba(0, 0, 0, 0.2);
  backdrop-filter: blur(10px);
}

.logo-container {
  text-align: center;
  margin-bottom: 30px;
}

.logo {
  width: 100px;
  height: 100px;
  margin-bottom: 15px;
}

.login-box h2 {
  color: #333;
  font-size: 22px;
  margin-bottom: 5px;
}

.login-form {
  margin-top: 20px;
}

.login-form .el-form-item {
  margin-bottom: 20px;
}

.login-form .el-form-item >>> .el-form-item__label {
  color: #555;
}

.login-button {
  width: 100%;
  margin-top: 10px;
  background: #409EFF;
  border-color: #409EFF;
  height: 45px;
  font-size: 16px;
}
</style>