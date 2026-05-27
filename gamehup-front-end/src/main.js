// 导入Vue核心库和创建应用实例的函数
import { createApp } from 'vue'
// 导入根组件App
import App from './App.vue'
// 导入路由配置
import router from './router'
// 导入Element Plus UI组件库
import ElementPlus from 'element-plus'
// 导入Element Plus的样式
import 'element-plus/dist/index.css'
// 导入全局自定义样式
import './style.css'

// 创建Vue应用实例
const app = createApp(App)
// 注册路由插件
app.use(router)
// 注册Element Plus UI组件库
app.use(ElementPlus)
// 将Vue应用挂载到id为app的DOM元素上
app.mount('#app')