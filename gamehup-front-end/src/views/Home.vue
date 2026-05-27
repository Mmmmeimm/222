<template>
  <!-- 首页容器 -->
  <div class="home-container">
    <!-- 首页顶部横幅区域 -->
    <section class="hero">
      <div class="hero-content">
        <h1>欢迎来到 GameHub</h1>
        <p>探索精彩游戏世界，与志同道合的玩家一起畅玩</p>
        <div class="hero-buttons">
          <router-link to="/games" class="btn-primary">浏览游戏</router-link>
          <router-link to="/playmates" class="btn-secondary">寻找陪玩</router-link>
        </div>
      </div>
    </section>

    <!-- 热门游戏展示区域 -->
    <section class="games-section">
      <h2>热门游戏</h2>
      <div class="games-grid">
        <!-- 遍历游戏列表，渲染每个游戏卡片 -->
        <div v-for="game in games" :key="game.id" class="game-card" @click="goGameDetail(game.id)">
          <div class="game-cover">
            <span class="game-icon">🎮</span>
          </div>
          <div class="game-info">
            <h3>{{ game.name }}</h3>
            <p>{{ game.description }}</p>
            <span class="game-category">{{ getCategoryName(game.categoryId) }}</span>
          </div>
        </div>
      </div>
    </section>

    <!-- 最新帖子展示区域 -->
    <section class="posts-section">
      <div class="section-header">
        <h2>最新帖子</h2>
        <router-link to="/posts" class="view-all">查看全部 →</router-link>
      </div>
      <div class="posts-list">
        <!-- 遍历帖子列表，渲染每个帖子项 -->
        <div v-for="post in posts" :key="post.id" class="post-item" @click="goPostDetail(post.id)">
          <div class="post-content">
            <h3>{{ post.title }}</h3>
            <p>{{ post.content.substring(0, 100) }}...</p>
          </div>
          <div class="post-meta">
            <span>👁️ {{ post.views }}</span>
            <span>❤️ {{ post.likes }}</span>
          </div>
        </div>
      </div>
    </section>

    <!-- 热门陪玩展示区域 -->
    <section class="playmates-section">
      <div class="section-header">
        <h2>热门陪玩</h2>
        <router-link to="/playmates" class="view-all">查看全部 →</router-link>
      </div>
      <div class="playmates-grid">
        <!-- 遍历陪玩列表，渲染每个陪玩卡片 -->
        <div v-for="playmate in playmates" :key="playmate.id" class="playmate-card" @click="goPlaymateDetail(playmate.id)">
          <div class="playmate-avatar">
            <span class="avatar-icon">👤</span>
          </div>
          <div class="playmate-info">
            <h3>{{ getPlaymateNickname(playmate.userId) }}</h3>
            <p>{{ getGameName(playmate.gameCategoryId) }}</p>
            <div class="playmate-stats">
              <span>⭐ {{ getRankName(playmate.rankCategoryId) }}</span>
              <span>💰 ¥{{ playmate.pricePerHour }}/小时</span>
            </div>
          </div>
        </div>
      </div>
    </section>
  </div>
</template>

<script setup>
// 导入Vue的响应式API和生命周期钩子
import { ref, onMounted } from 'vue'
// 导入HTTP请求工具
import request from '../utils/request'

// 定义响应式变量存储数据
const games = ref([]) // 游戏列表
const posts = ref([]) // 帖子列表
const playmates = ref([]) // 陪玩列表
const categories = ref([]) // 游戏分类
const users = ref([]) // 用户列表
const gameCategories = ref([]) // 陪玩游戏分类
const rankCategories = ref([]) // 段位分类

// 批量获取首页所需数据的函数
const fetchData = async () => {
  console.log('开始获取数据...')
  try {
    // 逐个获取数据，避免一个失败影响其他
    const gamesRes = await request.get('/games?page=1&size=4')
    console.log('游戏数据:', gamesRes)
    if (gamesRes?.code === 200) games.value = gamesRes.data.records

    const postsRes = await request.get('/posts?page=1&size=5')
    console.log('帖子数据:', postsRes)
    if (postsRes?.code === 200) posts.value = postsRes.data.records

    const playmatesRes = await request.get('/playmates?page=1&size=4')
    console.log('陪玩数据:', playmatesRes)
    if (playmatesRes?.code === 200) playmates.value = playmatesRes.data.records

    const categoriesRes = await request.get('/games/categories')
    console.log('分类数据:', categoriesRes)
    if (categoriesRes?.code === 200) categories.value = categoriesRes.data

    const gameCatRes = await request.get('/playmates/game-categories')
    console.log('陪玩游戏分类:', gameCatRes)
    if (gameCatRes?.code === 200) gameCategories.value = gameCatRes.data

    const rankCatRes = await request.get('/playmates/rank-categories?gameCategoryId=1')
    console.log('段位分类:', rankCatRes)
    if (rankCatRes?.code === 200) rankCategories.value = rankCatRes.data

    try {
      const usersRes = await request.get('/admin/users')
      console.log('用户数据:', usersRes)
      if (usersRes?.code === 200) users.value = usersRes.data
    } catch (e) {
      console.log('用户数据获取失败:', e)
    }

    console.log('数据获取完成')
  } catch (error) {
    console.error('数据获取失败:', error)
  }
}

// 根据分类ID获取分类名称的函数
const getCategoryName = (id) => {
  const cat = categories.value.find(c => c.id === id)
  return cat ? cat.name : '未知'
}

// 根据用户ID获取陪玩昵称的函数
const getPlaymateNickname = (userId) => {
  const user = users.value.find(u => u.id === userId)
  return user ? user.nickname : '用户' + userId
}

// 根据游戏分类ID获取游戏名称的函数
const getGameName = (id) => {
  const game = gameCategories.value.find(g => g.id === id)
  return game ? game.name : '未知游戏'
}

// 根据段位分类ID获取段位名称的函数
const getRankName = (id) => {
  const rank = rankCategories.value.find(r => r.id === id)
  return rank ? rank.name : '未知段位'
}

// 跳转到游戏详情页的函数
const goGameDetail = (id) => {
  window.location.href = `/games/${id}`
}

// 跳转到帖子详情页的函数
const goPostDetail = (id) => {
  window.location.href = `/posts/${id}`
}

// 跳转到陪玩详情页的函数
const goPlaymateDetail = (id) => {
  window.location.href = `/playmates/${id}`
}

// 组件挂载时获取数据
onMounted(() => {
  fetchData()
})
</script>

<style scoped>
/* 首页容器样式 */
.home-container {
  padding: 2rem 0;
}

/* 首页横幅区域样式：渐变背景 */
.hero {
  background: linear-gradient(135deg, #e94560 0%, #0f3460 100%);
  padding: 4rem;
  border-radius: 12px;
  text-align: center;
  margin-bottom: 2rem;
}

/* 横幅标题样式 */
.hero h1 {
  font-size: 3rem;
  margin-bottom: 1rem;
}

/* 横幅描述文字样式 */
.hero p {
  font-size: 1.2rem;
  color: #ddd;
  margin-bottom: 2rem;
}

/* 横幅按钮容器样式 */
.hero-buttons {
  display: flex;
  gap: 1rem;
  justify-content: center;
}

/* 主按钮样式 */
.btn-primary {
  background-color: #e94560;
  color: white;
  padding: 0.75rem 2rem;
  border-radius: 6px;
  text-decoration: none;
  transition: background-color 0.3s;
}

/* 主按钮悬停效果 */
.btn-primary:hover {
  background-color: #c73e54;
}

/* 次要按钮样式 */
.btn-secondary {
  background-color: transparent;
  color: white;
  border: 1px solid white;
  padding: 0.75rem 2rem;
  border-radius: 6px;
  text-decoration: none;
  transition: background-color 0.3s;
}

/* 次要按钮悬停效果 */
.btn-secondary:hover {
  background-color: rgba(255, 255, 255, 0.1);
}

/* 区块头部样式：包含标题和"查看全部"链接 */
.section-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 1rem;
}

/* 区块标题样式 */
.section-header h2 {
  font-size: 1.5rem;
}

/* "查看全部"链接样式 */
.view-all {
  color: #e94560;
  text-decoration: none;
}

/* 通用区块间距 */
.games-section, .posts-section, .playmates-section {
  margin-bottom: 2rem;
}

/* 游戏网格布局 */
.games-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(280px, 1fr));
  gap: 1rem;
}

/* 游戏卡片样式 */
.game-card {
  background-color: #16213e;
  padding: 1rem;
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
  height: 150px;
  background: linear-gradient(135deg, #333 0%, #555 100%);
  border-radius: 8px;
  display: flex;
  justify-content: center;
  align-items: center;
  margin-bottom: 1rem;
}

/* 游戏图标样式 */
.game-icon {
  font-size: 4rem;
}

/* 游戏信息标题样式 */
.game-info h3 {
  margin-bottom: 0.5rem;
}

/* 游戏信息描述样式 */
.game-info p {
  color: #888;
  font-size: 0.9rem;
  margin-bottom: 0.5rem;
}

/* 游戏分类标签样式 */
.game-category {
  background-color: #e94560;
  padding: 0.25rem 0.5rem;
  border-radius: 4px;
  font-size: 0.8rem;
}

/* 帖子列表样式 */
.posts-list {
  display: flex;
  flex-direction: column;
  gap: 1rem;
}

/* 帖子项样式 */
.post-item {
  background-color: #16213e;
  padding: 1rem;
  border-radius: 8px;
  cursor: pointer;
  display: flex;
  justify-content: space-between;
  align-items: center;
  transition: background-color 0.3s;
}

/* 帖子项悬停效果 */
.post-item:hover {
  background-color: #1f2f4e;
}

/* 帖子内容标题样式 */
.post-content h3 {
  margin-bottom: 0.5rem;
}

/* 帖子内容描述样式 */
.post-content p {
  color: #888;
  font-size: 0.9rem;
}

/* 帖子元数据样式（浏览数、点赞数等） */
.post-meta {
  display: flex;
  gap: 1rem;
  color: #888;
}

/* 陪玩网格布局 */
.playmates-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(200px, 1fr));
  gap: 1rem;
}

/* 陪玩卡片样式 */
.playmate-card {
  background-color: #16213e;
  padding: 1rem;
  border-radius: 8px;
  cursor: pointer;
  text-align: center;
  transition: transform 0.3s;
}

/* 陪玩卡片悬停效果 */
.playmate-card:hover {
  transform: translateY(-5px);
}

/* 陪玩头像样式 */
.playmate-avatar {
  width: 80px;
  height: 80px;
  background: linear-gradient(135deg, #e94560 0%, #c73e54 100%);
  border-radius: 50%;
  display: flex;
  justify-content: center;
  align-items: center;
  margin: 0 auto 1rem;
}

/* 头像图标样式 */
.avatar-icon {
  font-size: 2.5rem;
}

/* 陪玩信息标题样式 */
.playmate-info h3 {
  margin-bottom: 0.5rem;
}

/* 陪玩信息描述样式 */
.playmate-info p {
  color: #888;
  font-size: 0.9rem;
  margin-bottom: 0.5rem;
}

/* 陪玩统计信息样式 */
.playmate-stats {
  display: flex;
  gap: 0.5rem;
  justify-content: center;
  font-size: 0.85rem;
}
</style>
