// 导入Vue Router的路由创建和历史模式创建函数
import { createRouter, createWebHistory } from 'vue-router'

// 定义路由配置数组
const routes = [
  {
    // 首页路由
    path: '/',
    name: 'Home',
    // 路由懒加载：只有访问该路由时才会加载对应的组件
    component: () => import('../views/Home.vue')
  },
  {
    // 游戏列表页路由
    path: '/games',
    name: 'GameList',
    component: () => import('../views/GameList.vue')
  },
  {
    // 游戏详情页路由，带动态参数id
    path: '/games/:id',
    name: 'GameDetail',
    component: () => import('../views/GameDetail.vue')
  },
  {
    // 帖子列表页路由
    path: '/posts',
    name: 'PostList',
    component: () => import('../views/PostList.vue')
  },
  {
    // 帖子详情页路由，带动态参数id
    path: '/posts/:id',
    name: 'PostDetail',
    component: () => import('../views/PostDetail.vue')
  },
  {
    // 创建帖子页路由
    path: '/posts/create',
    name: 'PostCreate',
    component: () => import('../views/PostCreate.vue')
  },
  {
    // 陪玩列表页路由
    path: '/playmates',
    name: 'PlaymateList',
    component: () => import('../views/PlaymateList.vue')
  },
  {
    // 陪玩详情页路由，带动态参数id
    path: '/playmates/:id',
    name: 'PlaymateDetail',
    component: () => import('../views/PlaymateDetail.vue')
  },
  {
    // 申请成为陪玩页路由
    path: '/playmates/apply',
    name: 'PlaymateApply',
    component: () => import('../views/PlaymateApply.vue')
  },
  {
    // 用户个人中心页路由
    path: '/profile',
    name: 'Profile',
    component: () => import('../views/Profile.vue')
  },
  {
    // 管理后台页路由
    path: '/admin',
    name: 'Admin',
    component: () => import('../views/Admin.vue')
  },
  {
    // 登录页路由
    path: '/login',
    name: 'Login',
    component: () => import('../views/Login.vue')
  },
  {
    // 注册页路由
    path: '/register',
    name: 'Register',
    component: () => import('../views/Register.vue')
  },
  {
    // 聊天室路由，带动态参数roomId
    path: '/chat/:roomId',
    name: 'ChatRoom',
    component: () => import('../views/ChatRoom.vue')
  }
]

// 创建路由实例
const router = createRouter({
  // 使用HTML5 History模式的路由
  history: createWebHistory(),
  // 传入路由配置
  routes
})

// 导出路由实例供应用使用
export default router