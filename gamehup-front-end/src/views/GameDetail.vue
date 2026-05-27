<template>
  <!-- 游戏详情容器 -->
  <div class="game-detail-container" v-if="game">
    <!-- 游戏头部信息 -->
    <div class="game-header">
        <div class="game-cover-large">
          <img v-if="game.coverImage" :src="game.coverImage.startsWith('http') ? game.coverImage : 'http://localhost:8080' + game.coverImage" :alt="game.name" />
          <span v-else class="game-icon">🎮</span>
        </div>
        <div class="game-info-large">
          <h1>{{ game.name }}</h1>
          <span class="game-category">{{ categoryName }}</span>
          <p>{{ game.description }}</p>
          <div class="game-details">
            <div class="detail-item">
              <span class="detail-label">开发商</span>
              <span class="detail-value">{{ game.developer }}</span>
            </div>
            <div class="detail-item">
              <span class="detail-label">发布日期</span>
              <span class="detail-value">{{ game.releaseDate || '未知' }}</span>
            </div>
          </div>
        </div>
      </div>

    <!-- 游戏内容区域 -->
    <div class="game-content">
      <div class="section">
        <h2>游戏介绍</h2>
        <p>{{ game.description }}</p>
      </div>
    </div>
  </div>
</template>

<script setup>
// 导入 Vue 组合式 API 和依赖
import { ref, computed, onMounted } from 'vue'
import { useRoute } from 'vue-router'
import request from '../utils/request'

// 获取路由实例
const route = useRoute()

// 响应式数据
const game = ref(null)
const category = ref(null)

// 计算属性：获取分类名称
const categoryName = computed(() => category.value?.name || '未知')

// 获取游戏详情
const fetchGame = async () => {
  const response = await request.get(`/games/${route.params.id}`)
  if (response.code === 200) {
    game.value = response.data
    // 如果有分类ID，获取分类信息
    if (game.value.categoryId) {
      const catResponse = await request.get(`/games/categories`)
      if (catResponse.code === 200) {
        category.value = catResponse.data.find(c => c.id === game.value.categoryId)
      }
    }
  }
}

// 组件挂载时初始化
onMounted(() => {
  fetchGame()
})
</script>

<style scoped>
/* 游戏详情容器样式 */
.game-detail-container {
  padding: 1rem 0;
}

/* 游戏头部样式 */
.game-header {
  display: flex;
  gap: 2rem;
  background-color: #16213e;
  padding: 2rem;
  border-radius: 12px;
  margin-bottom: 2rem;
}

/* 大封面样式 */
.game-cover-large {
  width: 300px;
  height: 200px;
  background: linear-gradient(135deg, #333 0%, #555 100%);
  border-radius: 8px;
  display: flex;
  justify-content: center;
  align-items: center;
  flex-shrink: 0;
  overflow: hidden;
}

/* 大封面图片样式 */
.game-cover-large img {
  width: 100%;
  height: 100%;
  object-fit: cover;
  border-radius: 8px;
}

/* 游戏图标样式 */
.game-icon {
  font-size: 6rem;
}

/* 大游戏信息样式 */
.game-info-large {
  flex: 1;
}

.game-info-large h1 {
  font-size: 2rem;
  margin-bottom: 0.5rem;
}

/* 游戏分类标签样式 */
.game-category {
  background-color: #e94560;
  padding: 0.25rem 0.75rem;
  border-radius: 4px;
  font-size: 0.9rem;
  margin-right: 1rem;
}

.game-info-large p {
  margin: 1rem 0;
  color: #888;
}

/* 游戏详情样式 */
.game-details {
  display: flex;
  gap: 2rem;
}

.detail-item {
  display: flex;
  flex-direction: column;
}

.detail-label {
  font-size: 0.8rem;
  color: #888;
}

.detail-value {
  font-size: 1rem;
}

/* 游戏内容区域样式 */
.game-content {
  background-color: #16213e;
  padding: 2rem;
  border-radius: 12px;
}

/* 区块样式 */
.section {
  margin-bottom: 2rem;
}

.section h2 {
  margin-bottom: 1rem;
  color: #e94560;
}

.section p {
  line-height: 1.6;
  color: #ddd;
}
</style>
