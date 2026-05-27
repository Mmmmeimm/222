<template>
  <!-- 登录页面容器 -->
  <div class="login-container">
    <!-- 登录卡片 -->
    <div class="login-card">
      <!-- 登录页面头部：包含Logo和欢迎语 -->
      <div class="login-header">
        <span class="logo-icon">🎮</span>
        <h1>GameHub</h1>
        <p>欢迎回来，玩家</p>
      </div>
      <!-- 登录表单 -->
      <form @submit.prevent="handleLogin" class="login-form">
        <!-- 用户名输入框 -->
        <div class="form-group">
          <label>用户名</label>
          <input v-model="username" type="text" placeholder="请输入用户名" required />
        </div>
        <!-- 密码输入框，带显示/隐藏密码功能 -->
        <div class="form-group password-group">
          <label>密码</label>
          <div class="password-input-wrapper">
            <input v-model="password" :type="showPassword ? 'text' : 'password'" placeholder="请输入密码" required />
            <!-- 密码显示/隐藏切换按钮 -->
            <span class="password-toggle" @click="showPassword = !showPassword">
              {{ showPassword ? '🙈' : '👁️' }}
            </span>
          </div>
        </div>
        <!-- 登录按钮 -->
        <button type="submit" class="login-btn">登录</button>
      </form>
      <!-- 跳转到注册页的链接 -->
      <p class="register-link">
        还没有账号？<router-link to="/register">立即注册</router-link>
      </p>
    </div>
  </div>
</template>

<script setup>
// 导入Vue的响应式API
import { ref } from 'vue'
// 导入HTTP请求工具
import request from '../utils/request'
// 导入Element Plus的消息提示组件
import { ElMessage } from 'element-plus'

// 定义响应式变量
const username = ref('') // 用户名输入
const password = ref('') // 密码输入
const showPassword = ref(false) // 是否显示密码的开关

// 处理登录的函数
const handleLogin = async () => {
  try {
    // 发送登录请求
    const response = await request.post('/auth/login', {
      username: username.value,
      password: password.value
    })
    if (response.code === 200) {
      // 登录成功：保存token和用户信息到本地存储
      localStorage.setItem('token', response.data.token)
      localStorage.setItem('user', JSON.stringify(response.data.user))
      // 显示成功提示
      ElMessage.success('登录成功')
      // 延迟1秒后跳转到首页
      setTimeout(() => {
        window.location.href = '/'
      }, 1000)
    } else {
      // 登录失败：显示后端返回的错误信息
      ElMessage.error(response.message)
    }
  } catch (error) {
    // 网络错误或其他异常
    ElMessage.error('登录失败，请检查用户名和密码')
  }
}
</script>

<style scoped>
/* 登录页面容器：垂直居中布局 */
.login-container {
  display: flex;
  justify-content: center;
  align-items: center;
  min-height: 80vh;
}

/* 登录卡片样式 */
.login-card {
  background: linear-gradient(135deg, #16213e 0%, #0f3460 100%);
  padding: 2rem;
  border-radius: 12px;
  box-shadow: 0 10px 40px rgba(0, 0, 0, 0.3);
  width: 400px;
}

/* 登录页面头部样式 */
.login-header {
  text-align: center;
  margin-bottom: 2rem;
}

/* Logo图标样式 */
.logo-icon {
  font-size: 3rem;
}

/* 登录页面标题样式 */
.login-header h1 {
  color: #e94560;
  margin: 0.5rem 0;
}

/* 登录页面欢迎语样式 */
.login-header p {
  color: #888;
}

/* 登录表单样式：垂直布局 */
.login-form {
  display: flex;
  flex-direction: column;
}

/* 表单组样式 */
.form-group {
  margin-bottom: 1rem;
}

/* 表单标签样式 */
.form-group label {
  display: block;
  margin-bottom: 0.5rem;
  color: #ddd;
}

/* 表单输入框样式 */
.form-group input {
  width: 100%;
  padding: 0.75rem;
  border: 1px solid #333;
  border-radius: 6px;
  background-color: rgba(255, 255, 255, 0.1);
  color: #fff;
  font-size: 1rem;
}

/* 密码输入框包装器样式（用于定位密码显示/隐藏按钮） */
.password-input-wrapper {
  position: relative;
}

/* 密码输入框样式：留出右侧空间给切换按钮 */
.password-input-wrapper input {
  padding-right: 2.5rem;
}

/* 密码显示/隐藏切换按钮样式 */
.password-toggle {
  position: absolute;
  right: 0.75rem;
  top: 50%;
  transform: translateY(-50%);
  cursor: pointer;
  font-size: 1rem;
}

/* 输入框占位符样式 */
.form-group input::placeholder {
  color: #666;
}

/* 登录按钮样式 */
.login-btn {
  background-color: #e94560;
  color: white;
  border: none;
  padding: 0.75rem;
  border-radius: 6px;
  font-size: 1rem;
  cursor: pointer;
  transition: background-color 0.3s;
}

/* 登录按钮悬停效果 */
.login-btn:hover {
  background-color: #c73e54;
}

/* 注册链接样式 */
.register-link {
  text-align: center;
  margin-top: 1rem;
  color: #888;
}

/* 注册链接文字样式 */
.register-link a {
  color: #e94560;
  text-decoration: none;
}
</style>
