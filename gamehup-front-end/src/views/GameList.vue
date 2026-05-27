<template>
  <!-- 游戏列表页面容器 -->
  <div class="game-list-container">
    <!-- 搜索栏：包含搜索输入框和搜索按钮 -->
    <div class="search-bar">
      <input v-model="keyword" type="text" placeholder="搜索游戏..." @keyup.enter="searchGames" />
      <button @click="searchGames" class="search-btn">搜索</button>
    </div>

    <!-- 分类筛选：显示所有游戏分类按钮 -->
    <div class="category-filter">
      <button 
        v-for="cat in categories" 
        :key="cat.id" 
        :class="['filter-btn', selectedCategory === cat.id ? 'active' : '']"
        @click="selectCategory(cat.id)"
      >
        {{ cat.name }}
      </button>
    </div>

    <!-- 游戏网格：以网格布局展示所有游戏卡片 -->
    <div class="games-grid">
      <div v-for="game in games" :key="game.id" class="game-card" @click="goGameDetail(game.id)">
        <!-- 游戏封面区域 -->
        <div class="game-cover">
          <img v-if="game.coverImage" :src="game.coverImage.startsWith('http') ? game.coverImage : 'http://localhost:8080' + game.coverImage" :alt="game.name" />
          <span v-else class="game-icon">🎮</span>
        </div>
        <!-- 游戏信息区域 -->
        <div class="game-info">
          <h3>{{ game.name }}</h3>
          <p>{{ game.description }}</p>
          <div class="game-meta">
            <span class="game-category">{{ getCategoryName(game.categoryId) }}</span>
            <span class="game-developer">{{ game.developer }}</span>
          </div>
        </div>
      </div>
    </div>

    <!-- 分页控件：当总页数大于1时显示 -->
    <div class="pagination" v-if="totalPages > 1">
      <button @click="prevPage" :disabled="currentPage === 1">上一页</button>
      <span>第 {{ currentPage }} / {{ totalPages }} 页</span>
      <button @click="nextPage" :disabled="currentPage === totalPages">下一页</button>
    </div>
  </div>
</template>

<script setup>
// 导入Vue的响应式API和生命周期钩子
import { ref, onMounted } from 'vue'
// 导入HTTP请求工具
import request from '../utils/request'

// 定义响应式变量
const games = ref([]) // 游戏列表数据
const categories = ref([]) // 游戏分类数据
const keyword = ref('') // 搜索关键词
const selectedCategory = ref(null) // 当前选中的分类ID
const currentPage = ref(1) // 当前页码
const totalPages = ref(1) // 总页数

// 获取游戏列表的函数
const fetchGames = async () => {
  const response = await request.get(`/games?page=${currentPage.value}&size=6&categoryId=${selectedCategory.value || ''}&keyword=${keyword.value || ''}`)
  if (response.code === 200) {
    games.value = response.data.records
    totalPages.value = response.data.pages
  }
}

// 获取游戏分类列表的函数
const fetchCategories = async () => {
  const response = await request.get('/games/categories')
  if (response.code === 200) {
    categories.value = response.data
  }
}

// 搜索游戏的函数：重置到第一页并重新获取数据
const searchGames = () => {
  currentPage.value = 1
  fetchGames()
}

// 选择/取消选择分类的函数
const selectCategory = (id) => {
  // 如果再次点击同一个分类，则取消选择；否则选择该分类
  selectedCategory.value = selectedCategory.value === id ? null : id
  currentPage.value = 1
  fetchGames()
}

// 上一页函数
const prevPage = () => {
  if (currentPage.value > 1) {
    currentPage.value--
    fetchGames()
  }
}

// 下一页函数
const nextPage = () => {
  if (currentPage.value < totalPages.value) {
    currentPage.value++
    fetchGames()
  }
}

// 根据分类ID获取分类名称的函数
const getCategoryName = (id) => {
  const cat = categories.value.find(c => c.id === id)
  return cat ? cat.name : '未知'
}

// 跳转到游戏详情页的函数
const goGameDetail = (id) => {
  window.location.href = `/games/${id}`
}

// 组件挂载时获取分类和游戏列表
onMounted(() => {
  fetchCategories()
  fetchGames()
})
</script>

<style scoped>
/* 游戏列表页面容器样式 */
.game-list-container {
  padding: 1rem 0;
}

/* 搜索栏样式 */
.search-bar {
  display: flex;
  gap: 1rem;
  margin-bottom: 1rem;
}

/* 搜索输入框样式 */
.search-bar input {
  flex: 1;
  padding: 0.75rem;
  border: 1px solid #333;
  border-radius: 6px;
  background-color: rgba(255, 255, 255, 0.1);
  color: #fff;
  font-size: 1rem;
}

/* 搜索按钮样式 */
.search-btn {
  background-color: #e94560;
  color: white;
  border: none;
  padding: 0.75rem 1.5rem;
  border-radius: 6px;
  cursor: pointer;
}

/* 分类筛选区域样式 */
.category-filter {
  display: flex;
  gap: 0.5rem;
  margin-bottom: 1rem;
  flex-wrap: wrap;
}

/* 分类筛选按钮样式 */
.filter-btn {
  padding: 0.5rem 1rem;
  border: 1px solid #333;
  border-radius: 4px;
  background-color: transparent;
  color: #fff;
  cursor: pointer;
  transition: background-color 0.3s;
}

/* 分类筛选按钮激活状态样式 */
.filter-btn.active {
  background-color: #e94560;
  border-color: #e94560;
}

/* 游戏网格布局样式 */
.games-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(300px, 1fr));
  gap: 1.5rem;
}

/* 游戏卡片样式 */
.game-card {
  background-color: #16213e;
  padding: 1.5rem;
  border-radius: 8px;
  cursor: pointer;
  transition: transform 0.3s;
}

/* 游戏卡片悬停效果：向上移动 */
.game-card:hover {
  transform: translateY(-5px);
}

/* 游戏封面样式 */
.game-cover {
  height: 180px;
  background: linear-gradient(135deg, #333 0%, #555 100%);
  border-radius: 8px;
  display: flex;
  justify-content: center;
  align-items: center;
  margin-bottom: 1rem;
}

/* 游戏图标样式 */
.game-icon {
  font-size: 5rem;
}

/* 游戏信息标题样式 */
.game-info h3 {
  margin-bottom: 0.5rem;
}

/* 游戏信息描述样式 */
.game-info p {
  color: #888;
  font-size: 0.9rem;
  margin-bottom: 1rem;
}

/* 游戏元信息区域样式 */
.game-meta {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

/* 游戏分类标签样式 */
.game-category {
  background-color: #e94560;
  padding: 0.25rem 0.5rem;
  border-radius: 4px;
  font-size: 0.8rem;
}

/* 游戏开发商信息样式 */
.game-developer {
  color: #888;
  font-size: 0.9rem;
}

/* 分页控件样式 */
.pagination {
  display: flex;
  justify-content: center;
  align-items: center;
  gap: 1rem;
  margin-top: 2rem;
}

/* 分页按钮样式 */
.pagination button {
  padding: 0.5rem 1rem;
  border: 1px solid #333;
  border-radius: 4px;
  background-color: transparent;
  color: #fff;
  cursor: pointer;
}

/* 分页按钮禁用状态样式 */
.pagination button:disabled {
  opacity: 0.5;
  cursor: not-allowed;
}
</style>
