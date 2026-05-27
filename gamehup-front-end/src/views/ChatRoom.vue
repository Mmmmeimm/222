<template>
  <!-- 聊天室容器 -->
  <div class="chat-room-container">
    <!-- 聊天头部 -->
    <div class="chat-header">
      <h2>{{ otherUser?.nickname || '聊天' }}</h2>
      <button @click="goBack" class="back-btn">返回</button>
    </div>

    <!-- 聊天消息区域 -->
    <div class="chat-messages" ref="messagesContainer">
      <!-- 消息列表 -->
      <div v-for="(item, index) in messages" :key="index" 
           :class="['message', isCurrentUser(item.sender) ? 'self' : 'other']">
        <div class="message-content">
          <div class="sender-name">{{ item.sender?.nickname }}</div>
          <div class="content">{{ item.message.content }}</div>
          <div class="time">{{ formatTime(item.message.createdAt) }}</div>
        </div>
      </div>
    </div>

    <!-- 聊天输入区域 -->
    <div class="chat-input">
      <input v-model="newMessage" @keyup.enter="sendMessage" placeholder="输入消息..." />
      <button @click="sendMessage" class="send-btn">发送</button>
    </div>
  </div>
</template>

<script setup>
// 导入 Vue 组合式 API 和依赖
import { ref, onMounted, computed, nextTick } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import request from '../utils/request'
import { ElMessage } from 'element-plus'

// 获取路由实例
const route = useRoute()
const router = useRouter()

// 响应式数据
const messages = ref([])
const chatRoom = ref(null)
const otherUser = ref(null)
const newMessage = ref('')
const messagesContainer = ref(null)

// 计算属性：获取当前登录用户
const currentUser = computed(() => {
  return JSON.parse(localStorage.getItem('user') || 'null')
})

// 获取聊天室和消息
const fetchChatRoomAndMessages = async () => {
  // 先获取当前用户的所有聊天室，找到当前的聊天室
  if (currentUser.value?.id) {
    const roomsResponse = await request.get(`/chats/rooms/${currentUser.value.id}`)
    if (roomsResponse.code === 200) {
      const foundRoom = roomsResponse.data.find(r => r.room.id === parseInt(route.params.roomId))
      if (foundRoom) {
        chatRoom.value = foundRoom.room
        otherUser.value = foundRoom.otherUser
      }
    }
  }
  
  // 获取消息
  const response = await request.get(`/chats/room/${route.params.roomId}/messages`)
  if (response.code === 200) {
    messages.value = response.data
    scrollToBottom()
  }
}

// 发送消息
const sendMessage = async () => {
  if (!newMessage.value.trim()) return
  
  const response = await request.post('/chats/message', {
    roomId: route.params.roomId,
    senderId: currentUser.value?.id,
    content: newMessage.value
  })
  
  if (response.code === 200) {
    newMessage.value = ''
    await fetchChatRoomAndMessages()
  }
}

// 判断是否是当前用户
const isCurrentUser = (sender) => {
  return sender && sender.id === currentUser.value?.id
}

// 格式化时间
const formatTime = (time) => {
  if (!time) return ''
  const date = new Date(time)
  return date.toLocaleString()
}

// 滚动到底部
const scrollToBottom = () => {
  nextTick(() => {
    if (messagesContainer.value) {
      messagesContainer.value.scrollTop = messagesContainer.value.scrollHeight
    }
  })
}

// 返回上一页
const goBack = () => {
  router.back()
}

// 组件挂载时初始化
onMounted(() => {
  fetchChatRoomAndMessages()
})
</script>

<style scoped>
/* 聊天室容器样式 */
.chat-room-container {
  height: 80vh;
  display: flex;
  flex-direction: column;
  background-color: #16213e;
  border-radius: 12px;
  overflow: hidden;
}

/* 聊天头部样式 */
.chat-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 1rem;
  background-color: #0f3460;
  border-bottom: 1px solid #333;
}

/* 返回按钮样式 */
.back-btn {
  background-color: transparent;
  color: white;
  border: 1px solid #e94560;
  padding: 0.5rem 1rem;
  border-radius: 6px;
  cursor: pointer;
}

/* 聊天消息区域样式 */
.chat-messages {
  flex: 1;
  padding: 1rem;
  overflow-y: auto;
}

/* 消息样式 */
.message {
  margin-bottom: 1rem;
  display: flex;
}

/* 自己的消息样式 */
.message.self {
  justify-content: flex-end;
}

/* 对方的消息样式 */
.message.other {
  justify-content: flex-start;
}

/* 消息内容样式 */
.message-content {
  max-width: 70%;
  padding: 0.75rem;
  border-radius: 12px;
}

/* 自己的消息内容样式 */
.message.self .message-content {
  background-color: #e94560;
  color: white;
}

/* 对方的消息内容样式 */
.message.other .message-content {
  background-color: #0f3460;
  color: white;
}

/* 发送者名称样式 */
.sender-name {
  font-size: 0.8rem;
  color: #ddd;
  margin-bottom: 0.25rem;
}

/* 消息时间样式 */
.time {
  font-size: 0.7rem;
  color: #aaa;
  margin-top: 0.5rem;
  text-align: right;
}

/* 聊天输入区域样式 */
.chat-input {
  display: flex;
  gap: 0.5rem;
  padding: 1rem;
  background-color: #0f3460;
  border-top: 1px solid #333;
}

/* 输入框样式 */
.chat-input input {
  flex: 1;
  padding: 0.75rem;
  border: 1px solid #333;
  border-radius: 6px;
  background-color: rgba(255, 255, 255, 0.1);
  color: white;
}

/* 发送按钮样式 */
.send-btn {
  background-color: #e94560;
  color: white;
  border: none;
  padding: 0.75rem 1.5rem;
  border-radius: 6px;
  cursor: pointer;
}
</style>
