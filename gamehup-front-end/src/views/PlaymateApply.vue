<template>
  <!-- 陪玩申请容器 -->
  <div class="playmate-apply-container">
    <h1>申请成为陪玩</h1>
    <!-- 申请表单 -->
    <form @submit.prevent="submitApply" class="apply-form">
      <div class="form-group">
        <label>常用游戏</label>
        <select v-model="gameCategoryId" @change="updateRankCategories" required>
          <option value="">请选择游戏</option>
          <option v-for="cat in gameCategories" :key="cat.id" :value="cat.id">
            {{ cat.name }}
          </option>
        </select>
        <span v-if="loading" class="loading-text">加载中...</span>
      </div>
      <div class="form-group">
        <label>最高段位</label>
        <select v-model="rankCategoryId" required>
          <option value="">请选择段位</option>
          <option v-for="rank in rankCategories" :key="rank.id" :value="rank.id">
            {{ rank.name }}
          </option>
        </select>
      </div>
      <div class="form-group">
        <label>服务定价（元/小时）</label>
        <input v-model="pricePerHour" type="number" min="1" step="0.01" required />
      </div>
      <div class="form-group">
        <label>个人介绍</label>
        <textarea v-model="bio" placeholder="请介绍一下自己..." rows="5" required></textarea>
      </div>
      <button type="submit" class="submit-btn">提交申请</button>
    </form>
  </div>
</template>

<script setup>
// 导入 Vue 组合式 API 和依赖
import { ref, onMounted } from 'vue'
import request from '../utils/request'
import { ElMessage } from 'element-plus'

// 响应式数据
const gameCategories = ref([])
const rankCategories = ref([])
const gameCategoryId = ref('')
const rankCategoryId = ref('')
const pricePerHour = ref('')
const bio = ref('')
const loading = ref(false)

// 获取当前登录用户
const currentUser = JSON.parse(localStorage.getItem('user') || '{}')

// 获取游戏分类
const fetchGameCategories = async () => {
  loading.value = true
  try {
    const response = await request.get('/playmates/game-categories')
    if (response.code === 200) {
      gameCategories.value = response.data
    } else {
      ElMessage.error('加载游戏列表失败')
    }
  } catch (error) {
    ElMessage.error('加载游戏列表失败: ' + error.message)
  } finally {
    loading.value = false
  }
}

// 更新段位分类
const updateRankCategories = async () => {
  if (gameCategoryId.value) {
    const response = await request.get(`/playmates/rank-categories?gameCategoryId=${gameCategoryId.value}`)
    if (response.code === 200) {
      rankCategories.value = response.data
    }
    rankCategoryId.value = ''
  }
}

// 提交申请
const submitApply = async () => {
  if (!currentUser.id) {
    ElMessage.warning('请先登录')
    return
  }
  const response = await request.post('/playmates/apply', {
    userId: currentUser.id,
    gameCategoryId: gameCategoryId.value,
    rankCategoryId: rankCategoryId.value,
    pricePerHour: pricePerHour.value,
    bio: bio.value
  })
  if (response.code === 200) {
    ElMessage.success('申请提交成功，等待审核')
    setTimeout(() => {
      window.location.href = '/playmates'
    }, 1000)
  } else {
    ElMessage.error('申请失败')
  }
}

// 组件挂载时初始化
onMounted(() => {
  fetchGameCategories()
})
</script>

<style scoped>
/* 陪玩申请容器样式 */
.playmate-apply-container {
  max-width: 500px;
  margin: 0 auto;
  padding: 1rem 0;
}

.playmate-apply-container h1 {
  margin-bottom: 2rem;
}

/* 申请表单样式 */
.apply-form {
  background-color: #16213e;
  padding: 2rem;
  border-radius: 12px;
}

/* 表单组样式 */
.form-group {
  margin-bottom: 1.5rem;
}

.form-group label {
  display: block;
  margin-bottom: 0.5rem;
  color: #ddd;
}

.form-group input,
.form-group select,
.form-group textarea {
  width: 100%;
  padding: 0.75rem;
  border: 1px solid #333;
  border-radius: 6px;
  background-color: #1a1a2e !important;
  color: #fff !important;
  font-size: 1rem;
}

.form-group select option {
  background-color: #1a1a2e !important;
  color: #fff !important;
  padding: 8px !important;
}

.form-group textarea {
  resize: none;
}

/* 加载文字样式 */
.loading-text {
  color: #e94560;
  font-size: 0.8rem;
  margin-left: 0.5rem;
}

/* 提交按钮样式 */
.submit-btn {
  background-color: #e94560;
  color: white;
  border: none;
  padding: 0.75rem 2rem;
  border-radius: 6px;
  cursor: pointer;
  font-size: 1rem;
  width: 100%;
}
</style>
