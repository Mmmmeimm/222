<template>
  <!-- 应用容器，使用flex布局实现头部、主体、底部的垂直排列 -->
  <div class="app-container">
    <!-- 页面头部：包含Logo、导航菜单和用户操作 -->
    <header class="header">
      <div class="header-content">
        <!-- Logo区域，点击可跳转到首页 -->
        <div class="logo" @click="goHome">
          <span class="logo-icon">🎮</span>
          <span class="logo-text">GameHub</span>
        </div>
        <!-- 主导航菜单 -->
        <nav class="nav">
          <router-link to="/" class="nav-link">首页</router-link>
          <router-link to="/games" class="nav-link">游戏库</router-link>
          <router-link to="/posts" class="nav-link">论坛</router-link>
          <router-link to="/playmates" class="nav-link">陪玩</router-link>
        </nav>
        <!-- 用户操作区域，根据登录状态显示不同内容 -->
        <div class="user-actions">
          <!-- 已登录状态 -->
          <template v-if="currentUser">
            <span class="user-info">{{ currentUser.nickname }}</span>
            <router-link to="/profile" class="nav-link">个人中心</router-link>
            <!-- 仅管理员可见的管理后台按钮 -->
            <button v-if="currentUser.isAdmin === 1" @click="goAdmin" class="admin-btn">管理后台</button>
            <button @click="logout" class="logout-btn">退出</button>
          </template>
          <!-- 未登录状态 -->
          <template v-else>
            <router-link to="/login" class="nav-link">登录</router-link>
            <router-link to="/register" class="nav-link">注册</router-link>
          </template>
        </div>
      </div>
    </header>
    <!-- 页面主体内容区域，通过路由视图动态加载不同页面 -->
    <main class="main-content">
      <router-view :key="$route.fullPath" />
    </main>
    <!-- 页面底部：版权信息 -->
    <footer class="footer">
      <div class="footer-content">
        <p>&copy; 2024 GameHub 游戏社区平台</p>
      </div>
    </footer>
  </div>
</template>

<script setup>
// 导入Vue的响应式API和生命周期钩子
import { ref, onMounted } from 'vue'
// 导入HTTP请求工具
import request from './utils/request'

// 定义当前登录用户的响应式变量
const currentUser = ref(null)

// 跳转到首页的函数
const goHome = () => {
  window.location.href = '/'
}

// 跳转到管理后台的函数
const goAdmin = () => {
  window.location.href = '/admin'
}

// 用户退出登录的函数
const logout = () => {
  // 从本地存储中移除token和用户信息
  localStorage.removeItem('token')
  localStorage.removeItem('user')
  // 清空当前用户状态
  currentUser.value = null
  // 跳转到首页
  window.location.href = '/'
}

// 组件挂载时执行的钩子
onMounted(() => {
  // 从本地存储中获取用户信息
  const userStr = localStorage.getItem('user')
  // 如果用户信息存在，解析后赋值给currentUser
  if (userStr) {
    currentUser.value = JSON.parse(userStr)
  }
})
</script>

<style>
/* 全局样式重置：统一各浏览器的默认样式 */
* {
  margin: 0;
  padding: 0;
  box-sizing: border-box;
}

/* 页面整体样式 */
body {
  font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
  background-color: #1a1a2e;
  color: #ffffff;
}

/* 应用容器样式：占满视口高度，使用flex纵向排列 */
.app-container {
  min-height: 100vh;
  display: flex;
  flex-direction: column;
}

/* 头部样式：渐变背景，带阴影效果 */
.header {
  background: linear-gradient(135deg, #16213e 0%, #0f3460 100%);
  padding: 1rem 0;
  box-shadow: 0 2px 10px rgba(0, 0, 0, 0.3);
}

/* 头部内容容器：最大宽度1200px，居中对齐，flex布局 */
.header-content {
  max-width: 1200px;
  margin: 0 auto;
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 0 2rem;
}

/* Logo区域样式 */
.logo {
  display: flex;
  align-items: center;
  cursor: pointer;
}

/* Logo图标样式 */
.logo-icon {
  font-size: 2rem;
  margin-right: 0.5rem;
}

/* Logo文字样式 */
.logo-text {
  font-size: 1.5rem;
  font-weight: bold;
  color: #e94560;
}

/* 导航菜单样式 */
.nav {
  display: flex;
  gap: 2rem;
}

/* 导航链接样式 */
.nav-link {
  color: #ffffff;
  text-decoration: none;
  padding: 0.5rem 1rem;
  border-radius: 4px;
  transition: background-color 0.3s;
}

/* 导航链接悬停效果 */
.nav-link:hover {
  background-color: rgba(255, 255, 255, 0.1);
}

/* 用户操作区域样式 */
.user-actions {
  display: flex;
  align-items: center;
  gap: 1rem;
}

/* 用户昵称显示样式 */
.user-info {
  color: #e94560;
  font-weight: bold;
}

/* 管理后台按钮样式 */
.admin-btn {
  background-color: #e94560;
  color: white;
  border: none;
  padding: 0.5rem 1rem;
  border-radius: 4px;
  cursor: pointer;
  transition: background-color 0.3s;
}

/* 管理后台按钮悬停效果 */
.admin-btn:hover {
  background-color: #c73e54;
}

/* 退出按钮样式 */
.logout-btn {
  background-color: transparent;
  color: #e94560;
  border: 1px solid #e94560;
  padding: 0.5rem 1rem;
  border-radius: 4px;
  cursor: pointer;
  transition: background-color 0.3s;
}

/* 退出按钮悬停效果 */
.logout-btn:hover {
  background-color: rgba(233, 69, 96, 0.1);
}

/* 主体内容区域样式：flex-grow:1占据剩余空间，居中对齐，最大宽度1200px */
.main-content {
  flex: 1;
  max-width: 1200px;
  margin: 0 auto;
  padding: 2rem;
  width: 100%;
}

/* 底部样式 */
.footer {
  background-color: #16213e;
  padding: 1rem 0;
  text-align: center;
  margin-top: auto;
}

/* 底部内容样式 */
.footer-content {
  color: #888;
}

/* 淡入淡出过渡动画：进入和离开时的激活状态 */
.fade-enter-active,
.fade-leave-active {
  transition: opacity 0.3s ease;
}

/* 淡入淡出过渡动画：进入前和离开后的状态（完全透明） */
.fade-enter-from,
.fade-leave-to {
  opacity: 0;
}
</style>