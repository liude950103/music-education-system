<template>
  <div class="layout-container">
    <!-- 侧边栏 -->
    <el-aside :width="isCollapse ? '64px' : '220px'" class="sidebar-container">
      <div class="sidebar-logo-container" :class="{'collapse': isCollapse}">
        <transition name="sidebarLogoFade">
          <router-link v-if="isCollapse" key="collapse" class="sidebar-logo-link" to="/">
            <img src="@/assets/logo.svg" class="sidebar-logo" />
          </router-link>
          <router-link v-else key="expand" class="sidebar-logo-link" to="/">
            <img src="@/assets/logo.svg" class="sidebar-logo" />
            <h1 class="sidebar-title">音乐教学系统</h1>
          </router-link>
        </transition>
      </div>
      <el-menu
        :default-active="activeMenu"
        :collapse="isCollapse"
        :background-color="variables.menuBg"
        :text-color="variables.menuText"
        :active-text-color="variables.menuActiveText"
        :unique-opened="false"
        :collapse-transition="false"
        mode="vertical"
      >
        <el-menu-item index="/dashboard" @click="handleMenuItemClick('/dashboard')">
          <i class="el-icon-data-line"></i>
          <span slot="title">仪表盘</span>
        </el-menu-item>
        
        <el-menu-item 
          v-if="userRole === 'student'" 
          index="/profile" 
          @click="handleMenuItemClick('/student')">
          <i class="el-icon-user"></i>
          <span slot="title">个人中心</span>
        </el-menu-item>
        
        <el-menu-item 
          v-if="userRole === 'teacher'" 
          index="/students" 
          @click="handleMenuItemClick('/teacher')">
          <i class="el-icon-user-solid"></i>
          <span slot="title">学生管理</span>
        </el-menu-item>
        
        <el-menu-item index="/analysis" @click="handleMenuItemClick('/analysis')">
          <i class="el-icon-pie-chart"></i>
          <span slot="title">数据分析</span>
        </el-menu-item>
        
        <el-menu-item index="/settings" @click="handleMenuItemClick('/settings')">
          <i class="el-icon-setting"></i>
          <span slot="title">系统设置</span>
        </el-menu-item>
      </el-menu>
    </el-aside>

    <!-- 主体区域 -->
    <div class="main-container">
      <!-- 头部导航 -->
      <div class="navbar">
        <div class="hamburger-container" @click="toggleSideBar">
          <i :class="isCollapse ? 'el-icon-s-unfold' : 'el-icon-s-fold'"></i>
        </div>
        
        <div class="right-menu">
          <div class="user-info">
            <i class="el-icon-user"></i>
            <span class="user-name">{{ userName }}</span>
          </div>
          <el-dropdown class="avatar-container" trigger="click">
            <div class="avatar-wrapper">
              <i class="el-icon-arrow-down el-icon--right"></i>
            </div>
            <el-dropdown-menu slot="dropdown">
              <router-link to="/profile">
                <el-dropdown-item>个人中心</el-dropdown-item>
              </router-link>
              <el-dropdown-item divided @click.native="logout">
                <span style="display:block;">退出登录</span>
              </el-dropdown-item>
            </el-dropdown-menu>
          </el-dropdown>
        </div>
      </div>

      <!-- 内容区域 -->
      <div class="app-main">
        <transition name="fade-transform" mode="out-in">
          <router-view :key="$route.path" />
        </transition>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  name: 'Layout',
  data() {
    return {
      isCollapse: false,
      variables: {
        menuBg: '#304156',
        menuText: '#bfcbd9',
        menuActiveText: '#409EFF'
      }
    }
  },
  computed: {
    activeMenu() {
      const { meta, path } = this.$route
      if (meta.activeMenu) {
        return meta.activeMenu
      }
      return path
    },
    userRole() {
      return localStorage.getItem('userRole') || 'student'
    },
    userName() {
      const user = JSON.parse(localStorage.getItem('user') || '{}')
      return user.name || '用户'
    }
  },
  methods: {
    toggleSideBar() {
      this.isCollapse = !this.isCollapse
    },
    handleMenuItemClick(path) {
      this.$router.push(path)
    },
    logout() {
      localStorage.removeItem('token')
      localStorage.removeItem('userRole')
      localStorage.removeItem('user')
      this.$router.push('/')
    }
  }
}
</script>

<style scoped>
.layout-container {
  height: 100%;
  width: 100%;
  display: flex;
}

.sidebar-container {
  transition: width 0.28s;
  width: 220px !important;
  background-color: #304156;
  height: 100%;
  position: fixed;
  top: 0;
  bottom: 0;
  left: 0;
  z-index: 1001;
  overflow: hidden;
}

.sidebar-logo-container {
  position: relative;
  width: 100%;
  height: 60px;
  line-height: 60px;
  background: #2b2f3a;
  text-align: center;
  overflow: hidden;
  transition: all 0.3s ease;
}

.sidebar-logo-container.collapse {
  height: 50px;
  line-height: 50px;
}

.sidebar-logo-link {
  height: 100%;
  width: 100%;
  display: inline-block;
}

.sidebar-logo {
  width: 32px;
  height: 32px;
  vertical-align: middle;
  margin-right: 12px;
}

.sidebar-title {
  display: inline-block;
  margin: 0;
  color: #fff;
  font-weight: 600;
  line-height: 50px;
  font-size: 14px;
  font-family: Avenir, Helvetica Neue, Arial, Helvetica, sans-serif;
  vertical-align: middle;
}

.sidebar-logo-container.collapse .sidebar-logo {
  margin-right: 0px;
}

.main-container {
  min-height: 100%;
  margin-left: 220px;
  position: relative;
  transition: margin-left 0.28s;
  width: calc(100% - 220px);
}

.main-container.hideSidebar {
  margin-left: 64px;
  width: calc(100% - 64px);
}

.navbar {
  height: 60px;
  overflow: hidden;
  position: relative;
  background: #fff;
  box-shadow: 0 1px 4px rgba(0, 21, 41, 0.08);
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 0 20px;
}

.hamburger-container {
  cursor: pointer;
  transition: background 0.3s;
  font-size: 20px;
  color: #333;
}

.hamburger-container:hover {
  background: rgba(0, 0, 0, 0.025);
}

.right-menu {
  display: flex;
  align-items: center;
}

.user-info {
  margin-right: 20px;
  font-size: 14px;
  color: #666;
}

.user-name {
  margin-left: 5px;
}

.avatar-container {
  cursor: pointer;
}

.app-main {
  min-height: calc(100vh - 60px);
  width: 100%;
  position: relative;
  overflow: hidden;
  padding: 20px;
  background-color: #f0f2f5;
}

.sidebarLogoFade-enter-active {
  transition: opacity 1.5s;
}

.sidebarLogoFade-enter,
.sidebarLogoFade-leave-to {
  opacity: 0;
}

.fade-transform-leave-active,
.fade-transform-enter-active {
  transition: all 0.3s;
}

.fade-transform-enter {
  opacity: 0;
  transform: translateX(-30px);
}

.fade-transform-leave-to {
  opacity: 0;
  transform: translateX(30px);
}
</style>