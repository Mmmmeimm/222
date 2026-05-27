<template>
  <!-- 管理后台容器 -->
  <div class="admin-container">
    <!-- 侧边栏导航 -->
    <div class="admin-sidebar">
      <h2>管理后台</h2>
      <nav>
        <!-- 导航按钮列表 -->
        <button 
          v-for="tab in tabs" 
          :key="tab.id" 
          :class="['nav-btn', activeTab === tab.id ? 'active' : '']"
          @click="activeTab = tab.id"
        >
          {{ tab.name }}
        </button>
      </nav>
    </div>

    <!-- 主内容区域 -->
    <div class="admin-content">
      <!-- 数据统计面板 -->
      <div v-if="activeTab === 'stats'" class="stats-panel">
        <h1>数据统计</h1>
        <div class="stats-grid">
          <div class="stat-card">
            <span class="stat-num">{{ stats.totalUsers }}</span>
            <span class="stat-label">注册用户</span>
          </div>
          <div class="stat-card">
            <span class="stat-num">{{ stats.playmateCount }}</span>
            <span class="stat-label">陪玩用户</span>
          </div>
          <div class="stat-card">
            <span class="stat-num">{{ stats.gameCount }}</span>
            <span class="stat-label">游戏数量</span>
          </div>
          <div class="stat-card">
            <span class="stat-num">{{ stats.postCount }}</span>
            <span class="stat-label">帖子数量</span>
          </div>
          <div class="stat-card">
            <span class="stat-num">{{ stats.orderCount }}</span>
            <span class="stat-label">订单数量</span>
          </div>
          <div class="stat-card">
            <span class="stat-num">{{ stats.adminCount }}</span>
            <span class="stat-label">管理员</span>
          </div>
        </div>
      </div>

      <!-- 游戏管理面板 -->
      <div v-if="activeTab === 'games'" class="games-panel">
        <h1>游戏管理</h1>
        
        <!-- 游戏分类管理 -->
        <div class="sub-section">
          <div class="sub-section-header">
            <h2>游戏分类管理</h2>
            <button @click="showAddGameCategoryModal = true" class="add-btn small">添加分类</button>
          </div>
          <div class="scrollable-container">
            <table class="data-table small-table">
              <thead>
                <tr>
                  <th>ID</th>
                  <th>分类名称</th>
                  <th>操作</th>
                </tr>
              </thead>
              <tbody>
                <tr v-for="cat in gameCategories" :key="cat.id">
                  <td>{{ cat.id }}</td>
                  <td>{{ cat.name }}</td>
                  <td>
                    <button @click="editGameCategory(cat)" class="action-btn">编辑</button>
                    <button @click="deleteGameCategory(cat.id)" class="action-btn delete">删除</button>
                  </td>
                </tr>
              </tbody>
            </table>
          </div>
        </div>

        <div class="divider"></div>

        <!-- 游戏列表管理 -->
        <div class="sub-section">
          <h2>游戏列表管理</h2>
          <button @click="showAddGameModal = true" class="add-btn small">添加游戏</button>
          <div class="scrollable-container">
            <table class="data-table">
              <thead>
                <tr>
                  <th>ID</th>
                  <th>名称</th>
                  <th>分类</th>
                  <th>开发商</th>
                  <th>状态</th>
                  <th>操作</th>
                </tr>
              </thead>
              <tbody>
                <tr v-for="game in games" :key="game.id">
                  <td>{{ game.id }}</td>
                  <td>{{ game.name }}</td>
                  <td>{{ getGameCategoryName(game.categoryId) }}</td>
                  <td>{{ game.developer }}</td>
                  <td>{{ game.status === 1 ? '上架' : '下架' }}</td>
                  <td>
                    <button @click="editGame(game)" class="action-btn">编辑</button>
                    <button @click="deleteGame(game.id)" class="action-btn delete">删除</button>
                  </td>
                </tr>
              </tbody>
            </table>
          </div>
        </div>
      </div>

      <!-- 帖子管理面板 -->
      <div v-if="activeTab === 'posts'" class="posts-panel">
        <h1>帖子管理</h1>
        
        <!-- 帖子分类管理 -->
        <div class="sub-section">
          <div class="sub-section-header">
            <h2>帖子分类管理</h2>
            <button @click="showAddPostCategoryModal = true" class="add-btn small">添加分类</button>
          </div>
          <div class="scrollable-container">
            <table class="data-table small-table">
              <thead>
                <tr>
                  <th>ID</th>
                  <th>分类名称</th>
                  <th>操作</th>
                </tr>
              </thead>
              <tbody>
                <tr v-for="cat in postCategories" :key="cat.id">
                  <td>{{ cat.id }}</td>
                  <td>{{ cat.name }}</td>
                  <td>
                    <button @click="editPostCategory(cat)" class="action-btn">编辑</button>
                    <button @click="deletePostCategory(cat.id)" class="action-btn delete">删除</button>
                  </td>
                </tr>
              </tbody>
            </table>
          </div>
        </div>

        <div class="divider"></div>

        <!-- 帖子列表管理 -->
        <div class="sub-section">
          <h2>帖子列表管理</h2>
          <div class="scrollable-container">
            <table class="data-table">
              <thead>
                <tr>
                  <th>ID</th>
                  <th>标题</th>
                  <th>分类</th>
                  <th>作者</th>
                  <th>浏览量</th>
                  <th>状态</th>
                  <th>操作</th>
                </tr>
              </thead>
              <tbody>
                <tr v-for="post in posts" :key="post.id">
                  <td>{{ post.id }}</td>
                  <td>{{ post.title }}</td>
                  <td>{{ getPostCategoryName(post.categoryId) }}</td>
                  <td>用户{{ post.userId }}</td>
                  <td>{{ post.views }}</td>
                  <td>{{ post.status === 1 ? '发布' : '隐藏' }}</td>
                  <td>
                    <button @click="viewPost(post)" class="action-btn">查看</button>
                    <button @click="editPostCategorySelect(post)" class="action-btn">编辑分类</button>
                    <button @click="togglePostStatus(post)" class="action-btn">
                    {{ post.status === 1 ? '隐藏' : '发布' }}
                  </button>
                    <button @click="deletePost(post.id)" class="action-btn delete">删除</button>
                  </td>
                </tr>
              </tbody>
            </table>
          </div>
        </div>
      </div>

      <!-- 陪玩管理面板 -->
      <div v-if="activeTab === 'playmates'" class="playmates-panel">
        <h1>陪玩管理</h1>
        
        <!-- 陪玩游戏分类管理 -->
        <div class="sub-section">
          <div class="sub-section-header">
            <h2>陪玩游戏分类</h2>
            <button @click="showAddPlaymateGameCategoryModal = true" class="add-btn small">添加分类</button>
          </div>
          <div class="scrollable-container">
            <table class="data-table small-table">
              <thead>
                <tr>
                  <th>ID</th>
                  <th>游戏名称</th>
                  <th>操作</th>
                </tr>
              </thead>
              <tbody>
                <tr v-for="cat in playmateGameCategories" :key="cat.id">
                  <td>{{ cat.id }}</td>
                  <td>{{ cat.name }}</td>
                  <td>
                    <button @click="editPlaymateGameCategory(cat)" class="action-btn">编辑</button>
                    <button @click="deletePlaymateGameCategory(cat.id)" class="action-btn delete">删除</button>
                  </td>
                </tr>
              </tbody>
            </table>
          </div>
        </div>

        <div class="divider"></div>

        <!-- 陪玩段位分类管理 -->
        <div class="sub-section">
          <div class="sub-section-header">
            <h2>陪玩段位分类</h2>
            <button @click="showAddPlaymateRankCategoryModal = true" class="add-btn small">添加分类</button>
          </div>
          <div class="scrollable-container">
            <table class="data-table small-table">
              <thead>
                <tr>
                  <th>ID</th>
                  <th>游戏</th>
                  <th>段位名称</th>
                  <th>操作</th>
                </tr>
              </thead>
              <tbody>
                <tr v-for="cat in playmateRankCategories" :key="cat.id">
                  <td>{{ cat.id }}</td>
                  <td>{{ getPlaymateGameName(cat.gameCategoryId) }}</td>
                  <td>{{ cat.name }}</td>
                  <td>
                    <button @click="editPlaymateRankCategory(cat)" class="action-btn">编辑</button>
                    <button @click="deletePlaymateRankCategory(cat.id)" class="action-btn delete">删除</button>
                  </td>
                </tr>
              </tbody>
            </table>
          </div>
        </div>

        <div class="divider"></div>

        <!-- 陪玩价格分类管理 -->
        <div class="sub-section">
          <div class="sub-section-header">
            <h2>陪玩价格分类</h2>
            <button @click="showAddPlaymatePriceCategoryModal = true" class="add-btn small">添加分类</button>
          </div>
          <div class="scrollable-container">
            <table class="data-table small-table">
              <thead>
                <tr>
                  <th>ID</th>
                  <th>价格区间</th>
                  <th>操作</th>
                </tr>
              </thead>
              <tbody>
                <tr v-for="cat in playmatePriceCategories" :key="cat.id">
                  <td>{{ cat.id }}</td>
                  <td>{{ cat.name }}</td>
                  <td>
                    <button @click="editPlaymatePriceCategory(cat)" class="action-btn">编辑</button>
                    <button @click="deletePlaymatePriceCategory(cat.id)" class="action-btn delete">删除</button>
                  </td>
                </tr>
              </tbody>
            </table>
          </div>
        </div>

        <div class="divider"></div>

        <!-- 陪玩列表管理 -->
        <div class="sub-section">
          <h2>陪玩列表管理</h2>
          <div class="scrollable-container">
            <table class="data-table">
              <thead>
                <tr>
                  <th>ID</th>
                  <th>用户</th>
                  <th>游戏</th>
                  <th>段位</th>
                  <th>价格</th>
                  <th>状态</th>
                  <th>操作</th>
                </tr>
              </thead>
              <tbody>
                <tr v-for="playmate in playmates" :key="playmate.id">
                  <td>{{ playmate.id }}</td>
                  <td>用户{{ playmate.userId }}</td>
                  <td>{{ getPlaymateGameName(playmate.gameCategoryId) }}</td>
                  <td>{{ getPlaymateRankName(playmate.rankCategoryId) }}</td>
                  <td>¥{{ playmate.pricePerHour }}/小时</td>
                  <td>{{ playmate.status === 1 ? '在线' : '离线' }}</td>
                  <td>
                    <button @click="viewPlaymate(playmate)" class="action-btn">查看</button>
                    <button @click="togglePlaymateStatus(playmate)" class="action-btn">
                    {{ playmate.status === 1 ? '离线' : '在线' }}
                  </button>
                    <button @click="deletePlaymate(playmate.id)" class="action-btn delete">删除</button>
                  </td>
                </tr>
              </tbody>
            </table>
          </div>
        </div>
      </div>

      <!-- 陪玩申请审核面板 -->
      <div v-if="activeTab === 'applications'" class="applications-panel">
        <h1>陪玩申请审核</h1>
        <div class="scrollable-container">
          <table class="data-table">
            <thead>
              <tr>
                <th>ID</th>
                <th>用户</th>
                <th>游戏</th>
                <th>段位</th>
                <th>价格</th>
                <th>状态</th>
                <th>操作</th>
              </tr>
            </thead>
            <tbody>
              <tr v-for="app in applications" :key="app.id">
                <td>{{ app.id }}</td>
                <td>用户{{ app.userId }}</td>
                <td>{{ getPlaymateGameName(app.gameCategoryId) }}</td>
                <td>{{ getPlaymateRankName(app.rankCategoryId) }}</td>
                <td>¥{{ app.pricePerHour }}/小时</td>
                <td>{{ getApplicationStatus(app.status) }}</td>
                <td>
                  <button @click="viewApplication(app)" class="action-btn">查看</button>
                  <button v-if="app.status === 0" @click="approveApplication(app.id)" class="action-btn approve">通过</button>
                  <button v-if="app.status === 0" @click="rejectApplication(app.id)" class="action-btn reject">拒绝</button>
                  <button v-if="app.status !== 0" @click="deleteApplication(app.id)" class="action-btn delete">删除</button>
                </td>
              </tr>
            </tbody>
          </table>
        </div>
      </div>

      <!-- 订单管理面板 -->
      <div v-if="activeTab === 'orders'" class="orders-panel">
        <h1>订单管理</h1>
        <div class="scrollable-container">
          <table class="data-table">
            <thead>
              <tr>
                <th>ID</th>
                <th>用户</th>
                <th>陪玩</th>
                <th>游戏</th>
                <th>时长</th>
                <th>总价</th>
                <th>状态</th>
                <th>操作</th>
              </tr>
            </thead>
            <tbody>
              <tr v-for="order in orders" :key="order.id">
                <td>{{ order.id }}</td>
                <td>用户{{ order.userId }}</td>
                <td>陪玩{{ order.playmateId }}</td>
                <td>{{ getPlaymateGameName(order.gameCategoryId) }}</td>
                <td>{{ order.hours }}小时</td>
                <td>¥{{ order.totalPrice }}</td>
                <td>{{ getOrderStatus(order.status) }}</td>
                <td>
                  <button @click="updateOrderStatus(order)" class="action-btn">
                  {{ getNextStatus(order.status) }}
                </button>
                </td>
              </tr>
            </tbody>
          </table>
        </div>
      </div>

      <!-- 添加/编辑游戏模态框 -->
      <div class="modal" v-if="showAddGameModal">
        <div class="modal-content">
          <h3>{{ editingGame ? '编辑游戏' : '添加游戏' }}</h3>
          <div class="form-group">
            <label>名称</label>
            <input v-model="gameForm.name" type="text" required />
          </div>
          <div class="form-group">
            <label>分类</label>
            <select v-model="gameForm.categoryId" required>
              <option v-for="cat in gameCategories" :key="cat.id" :value="cat.id">{{ cat.name }}</option>
            </select>
          </div>
          <div class="form-group">
            <label>开发商</label>
            <input v-model="gameForm.developer" type="text" />
          </div>
          <div class="form-group">
            <label>封面图片</label>
            <div class="image-upload">
              <input type="file" accept="image/*" @change="handleImageUpload" id="gameImage" />
              <label for="gameImage" class="upload-label">
                <span v-if="gameForm.coverImage">📷 更换图片</span>
                <span v-else>📷 点击上传图片</span>
              </label>
              <div v-if="gameForm.coverImage" class="image-preview">
                <img :src="gameForm.coverImage.startsWith('http') ? gameForm.coverImage : 'http://localhost:8080' + gameForm.coverImage" alt="封面预览" />
                <button @click="gameForm.coverImage = ''" class="remove-image">×</button>
              </div>
            </div>
          </div>
          <div class="form-group">
            <label>描述</label>
            <textarea v-model="gameForm.description" rows="3"></textarea>
          </div>
          <div class="modal-actions">
            <button @click="saveGame" class="submit-btn">保存</button>
            <button @click="closeGameModal" class="cancel-btn">取消</button>
          </div>
        </div>
      </div>

      <!-- 查看帖子详情模态框 -->
      <div class="modal large-modal" v-if="showViewPostModal">
        <div class="modal-content">
          <h3>帖子详情</h3>
          <div class="post-detail">
            <div class="post-header">
              <h4>{{ viewingPost?.title }}</h4>
              <span class="post-meta">用户{{ viewingPost?.userId }} · {{ formatDate(viewingPost?.createdAt) }}</span>
            </div>
            <div class="post-content">
              {{ viewingPost?.content }}
            </div>
          </div>

          <div class="comments-section">
            <h4>评论管理</h4>
            <div v-if="comments.length === 0" class="empty-tip">暂无评论</div>
            <div v-else class="comments-list">
              <div v-for="comment in comments" :key="comment.id" class="comment-item">
                <div class="comment-header">
                  <span>用户{{ comment.userId }}</span>
                  <span class="comment-time">{{ formatDate(comment.createdAt) }}</span>
                </div>
                <div class="comment-content">{{ comment.content }}</div>
                <div class="comment-actions">
                  <button @click="toggleCommentStatus(comment)" class="action-btn">
                    {{ comment.status === 1 ? '隐藏' : '显示' }}
                  </button>
                  <button @click="deleteComment(comment.id)" class="action-btn delete">删除</button>
                </div>
              </div>
            </div>
          </div>

          <div class="modal-actions">
            <button @click="closeViewPostModal" class="cancel-btn">关闭</button>
          </div>
        </div>
      </div>

      <!-- 编辑帖子分类模态框 -->
      <div class="modal" v-if="showEditPostCategoryModal">
        <div class="modal-content">
          <h3>编辑帖子分类</h3>
          <div class="form-group">
            <label>选择分类</label>
            <select v-model="selectedCategoryId">
              <option v-for="cat in postCategories" :key="cat.id" :value="cat.id">
              {{ cat.name }}
            </option>
            </select>
          </div>
          <div class="modal-actions">
            <button @click="showEditPostCategoryModal = false" class="cancel-btn">取消</button>
            <button @click="savePostCategoryChange" class="submit-btn">保存</button>
          </div>
        </div>
      </div>

      <!-- 游戏分类添加/编辑模态框 -->
      <div class="modal" v-if="showAddGameCategoryModal">
        <div class="modal-content">
          <h3>{{ editingGameCategory ? '编辑游戏分类' : '添加游戏分类' }}</h3>
          <div class="form-group">
            <label>分类名称</label>
            <input v-model="gameCategoryForm.name" type="text" required />
          </div>
          <div class="modal-actions">
            <button @click="saveGameCategory" class="submit-btn">保存</button>
            <button @click="closeGameCategoryModal" class="cancel-btn">取消</button>
          </div>
        </div>
      </div>

      <!-- 帖子分类添加/编辑模态框 -->
      <div class="modal" v-if="showAddPostCategoryModal">
        <div class="modal-content">
          <h3>{{ editingPostCategory ? '编辑帖子分类' : '添加帖子分类' }}</h3>
          <div class="form-group">
            <label>分类名称</label>
            <input v-model="postCategoryForm.name" type="text" required />
          </div>
          <div class="modal-actions">
            <button @click="savePostCategory" class="submit-btn">保存</button>
            <button @click="closePostCategoryModal" class="cancel-btn">取消</button>
          </div>
        </div>
      </div>

      <!-- 陪玩游戏分类添加/编辑模态框 -->
      <div class="modal" v-if="showAddPlaymateGameCategoryModal">
        <div class="modal-content">
          <h3>{{ editingPlaymateGameCategory ? '编辑游戏分类' : '添加游戏分类' }}</h3>
          <div class="form-group">
            <label>游戏名称</label>
            <input v-model="playmateGameCategoryForm.name" type="text" required />
          </div>
          <div class="modal-actions">
            <button @click="savePlaymateGameCategory" class="submit-btn">保存</button>
            <button @click="closePlaymateGameCategoryModal" class="cancel-btn">取消</button>
          </div>
        </div>
      </div>

      <!-- 陪玩段位分类添加/编辑模态框 -->
      <div class="modal" v-if="showAddPlaymateRankCategoryModal">
        <div class="modal-content">
          <h3>{{ editingPlaymateRankCategory ? '编辑段位分类' : '添加段位分类' }}</h3>
          <div class="form-group">
            <label>所属游戏</label>
            <select v-model="playmateRankCategoryForm.gameCategoryId" required>
              <option value="">请选择游戏</option>
              <option v-for="cat in playmateGameCategories" :key="cat.id" :value="cat.id">{{ cat.name }}</option>
            </select>
          </div>
          <div class="form-group">
            <label>段位名称</label>
            <input v-model="playmateRankCategoryForm.name" type="text" required />
          </div>
          <div class="modal-actions">
            <button @click="savePlaymateRankCategory" class="submit-btn">保存</button>
            <button @click="closePlaymateRankCategoryModal" class="cancel-btn">取消</button>
          </div>
        </div>
      </div>

      <!-- 陪玩价格分类添加/编辑模态框 -->
      <div class="modal" v-if="showAddPlaymatePriceCategoryModal">
        <div class="modal-content">
          <h3>{{ editingPlaymatePriceCategory ? '编辑价格分类' : '添加价格分类' }}</h3>
          <div class="form-group">
            <label>价格区间</label>
            <input v-model="playmatePriceCategoryForm.name" type="text" placeholder="如：0-50元/小时" required />
          </div>
          <div class="modal-actions">
            <button @click="savePlaymatePriceCategory" class="submit-btn">保存</button>
            <button @click="closePlaymatePriceCategoryModal" class="cancel-btn">取消</button>
          </div>
        </div>
      </div>

      <!-- 陪玩详情查看/编辑模态框 -->
      <div class="modal large-modal" v-if="showViewPlaymateModal">
        <div class="modal-content">
          <h3>陪玩详情</h3>
          <div class="playmate-detail">
            <div class="detail-item">
              <label>用户ID：</label>
              <span>{{ viewingPlaymate?.userId }}</span>
            </div>
            <div class="detail-item">
              <label>游戏：</label>
              <span>{{ getPlaymateGameName(viewingPlaymate?.gameCategoryId) }}</span>
            </div>
            <div class="detail-item">
              <label>段位：</label>
              <span>{{ getPlaymateRankName(viewingPlaymate?.rankCategoryId) }}</span>
            </div>
            <div class="detail-item">
              <label>价格：</label>
              <span>¥{{ viewingPlaymate?.pricePerHour }}/小时</span>
            </div>
            <div class="detail-item">
              <label>个人介绍：</label>
              <p>{{ viewingPlaymate?.bio }}</p>
            </div>
          </div>
          
          <div class="edit-section" v-if="showEditPlaymateForm">
            <h4>编辑信息</h4>
            <div class="form-group">
              <label>价格（元/小时）</label>
              <input v-model="playmateEditForm.pricePerHour" type="number" min="1" required />
            </div>
            <div class="form-group">
              <label>个人介绍</label>
              <textarea v-model="playmateEditForm.bio" rows="4"></textarea>
            </div>
          </div>

          <div class="modal-actions">
            <button v-if="!showEditPlaymateForm" @click="showEditPlaymateForm = true" class="submit-btn">编辑</button>
            <button v-if="showEditPlaymateForm" @click="savePlaymateEdit" class="submit-btn">保存</button>
            <button v-if="showEditPlaymateForm" @click="showEditPlaymateForm = false" class="cancel-btn">取消</button>
            <button v-if="!showEditPlaymateForm" @click="closeViewPlaymateModal" class="cancel-btn">关闭</button>
          </div>
        </div>
      </div>

      <!-- 申请详情查看模态框 -->
      <div class="modal large-modal" v-if="showViewApplicationModal">
        <div class="modal-content">
          <h3>申请详情</h3>
          <div class="application-detail">
            <div class="detail-item">
              <label>申请ID：</label>
              <span>{{ viewingApplication?.id }}</span>
            </div>
            <div class="detail-item">
              <label>用户ID：</label>
              <span>{{ viewingApplication?.userId }}</span>
            </div>
            <div class="detail-item">
              <label>申请游戏：</label>
              <span>{{ getPlaymateGameName(viewingApplication?.gameCategoryId) }}</span>
            </div>
            <div class="detail-item">
              <label>最高段位：</label>
              <span>{{ getPlaymateRankName(viewingApplication?.rankCategoryId) }}</span>
            </div>
            <div class="detail-item">
              <label>服务定价：</label>
              <span>¥{{ viewingApplication?.pricePerHour }}/小时</span>
            </div>
            <div class="detail-item">
              <label>个人介绍：</label>
              <p>{{ viewingApplication?.bio }}</p>
            </div>
            <div class="detail-item">
              <label>申请状态：</label>
              <span>{{ getApplicationStatus(viewingApplication?.status) }}</span>
            </div>
            <div class="detail-item">
              <label>申请时间：</label>
              <span>{{ formatDate(viewingApplication?.createdAt) }}</span>
            </div>
          </div>

          <div class="modal-actions">
            <button v-if="viewingApplication?.status === 0" @click="approveApplication(viewingApplication.id); closeViewApplicationModal();" class="submit-btn approve">通过</button>
            <button v-if="viewingApplication?.status === 0" @click="rejectApplication(viewingApplication.id); closeViewApplicationModal();" class="submit-btn reject">拒绝</button>
            <button @click="closeViewApplicationModal" class="cancel-btn">关闭</button>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
// 导入 Vue 组合式 API 和依赖
import { ref, reactive, onMounted, watch } from 'vue'
import request from '../utils/request'
import { ElMessage } from 'element-plus'

// 标签页配置
const tabs = [
  { id: 'stats', name: '数据统计' },
  { id: 'games', name: '游戏管理' },
  { id: 'posts', name: '帖子管理' },
  { id: 'playmates', name: '陪玩管理' },
  { id: 'applications', name: '申请审核' },
  { id: 'orders', name: '订单管理' }
]

// 当前激活的标签页
const activeTab = ref('stats')

// 数据统计
const stats = ref({})

// 各种数据列表
const games = ref([])
const posts = ref([])
const playmates = ref([])
const applications = ref([])
const orders = ref([])
const gameCategories = ref([])
const postCategories = ref([])
const playmateGameCategories = ref([])
const playmateRankCategories = ref([])
const playmatePriceCategories = ref([])

// 模态框显示状态
const showAddGameModal = ref(false)
const showAddGameCategoryModal = ref(false)
const showAddPostCategoryModal = ref(false)
const showEditPostCategoryModal = ref(false)
const showAddPlaymateGameCategoryModal = ref(false)
const showAddPlaymateRankCategoryModal = ref(false)
const showAddPlaymatePriceCategoryModal = ref(false)
const showViewPlaymateModal = ref(false)
const showViewApplicationModal = ref(false)
const showViewPostModal = ref(false)

// 编辑状态
const editingGame = ref(null)
const editingGameCategory = ref(null)
const editingPostCategory = ref(null)
const editingPlaymateGameCategory = ref(null)
const editingPlaymateRankCategory = ref(null)
const editingPlaymatePriceCategory = ref(null)
const editingPost = ref(null)
const viewingPlaymate = ref(null)
const viewingApplication = ref(null)
const viewingPost = ref(null)
const showEditPlaymateForm = ref(false)
const selectedCategoryId = ref('')
const comments = ref([])

// 表单数据
const gameForm = reactive({
  name: '',
  categoryId: '',
  developer: '',
  description: '',
  coverImage: ''
})

const gameCategoryForm = reactive({ name: '' })
const postCategoryForm = reactive({ name: '' })
const playmateGameCategoryForm = reactive({ name: '' })
const playmateRankCategoryForm = reactive({ gameCategoryId: '', name: '' })
const playmatePriceCategoryForm = reactive({ name: '' })
const playmateEditForm = reactive({ pricePerHour: '', bio: '' })

// 获取统计数据
const fetchStats = async () => {
  const response = await request.get('/admin/stats')
  if (response.code === 200) {
    stats.value = response.data
  }
}

// 获取游戏列表
const fetchGames = async () => {
  const response = await request.get('/admin/games')
  if (response.code === 200) {
    games.value = response.data
  }
}

// 获取帖子列表
const fetchPosts = async () => {
  const response = await request.get('/admin/posts')
  if (response.code === 200) {
    posts.value = response.data
  }
}

// 获取陪玩列表
const fetchPlaymates = async () => {
  const response = await request.get('/admin/playmates')
  if (response.code === 200) {
    playmates.value = response.data
  }
}

// 获取陪玩申请列表
const fetchApplications = async () => {
  const response = await request.get('/admin/playmate-applications')
  if (response.code === 200) {
    applications.value = response.data
  }
}

// 获取订单列表
const fetchOrders = async () => {
  const response = await request.get('/admin/orders')
  if (response.code === 200) {
    orders.value = response.data
  }
}

// 获取游戏分类
const fetchGameCategories = async () => {
  const response = await request.get('/admin/game-categories')
  if (response.code === 200) {
    gameCategories.value = response.data
  }
}

// 获取陪玩游戏分类
const fetchPlaymateGameCategories = async () => {
  const response = await request.get('/playmates/game-categories')
  if (response.code === 200) {
    playmateGameCategories.value = response.data
  }
}

// 获取陪玩段位分类
const fetchPlaymateRankCategories = async () => {
  const response = await request.get('/playmates/rank-categories')
  if (response.code === 200) {
    playmateRankCategories.value = response.data
  }
}

// 获取陪玩价格分类
const fetchPlaymatePriceCategories = async () => {
  const response = await request.get('/playmates/price-categories')
  if (response.code === 200) {
    playmatePriceCategories.value = response.data
  }
}

// 获取帖子分类
const fetchPostCategories = async () => {
  const response = await request.get('/posts/categories')
  if (response.code === 200) {
    postCategories.value = response.data
  }
}

// 根据ID获取游戏分类名称
const getGameCategoryName = (id) => {
  const cat = gameCategories.value.find(c => c.id === id)
  return cat ? cat.name : '未知'
}

// 根据ID获取陪玩游戏名称
const getPlaymateGameName = (id) => {
  const game = playmateGameCategories.value.find(g => g.id === id)
  return game ? game.name : '未知'
}

// 根据ID获取陪玩段位名称
const getPlaymateRankName = (id) => {
  const rank = playmateRankCategories.value.find(r => r.id === id)
  return rank ? rank.name : '未知'
}

// 获取申请状态文本
const getApplicationStatus = (status) => {
  const map = { 0: '待审核', 1: '已通过', 2: '已拒绝' }
  return map[status] || '未知'
}

// 获取订单状态文本
const getOrderStatus = (status) => {
  const map = { 0: '待确认', 1: '进行中', 2: '已完成', 3: '已取消' }
  return map[status] || '未知'
}

// 获取下一个状态操作文本
const getNextStatus = (status) => {
  const map = { 0: '确认', 1: '完成', 2: '取消', 3: '确认' }
  return map[status] || '操作'
}

// 根据ID获取帖子分类名称
const getPostCategoryName = (categoryId) => {
  if (!categoryId) return '未分类'
  const category = postCategories.value.find(cat => Number(cat.id) === Number(categoryId))
  return category ? category.name : '未分类'
}

// 编辑游戏分类
const editGameCategory = (cat) => {
  editingGameCategory.value = cat
  gameCategoryForm.name = cat.name
  showAddGameCategoryModal.value = true
}

// 关闭游戏分类模态框
const closeGameCategoryModal = () => {
  showAddGameCategoryModal.value = false
  editingGameCategory.value = null
  gameCategoryForm.name = ''
}

// 保存游戏分类
const saveGameCategory = async () => {
  if (editingGameCategory.value) {
    await request.put(`/games/categories/${editingGameCategory.value.id}`, gameCategoryForm)
    ElMessage.success('修改成功')
  } else {
    await request.post('/games/categories', gameCategoryForm)
    ElMessage.success('添加成功')
  }
  closeGameCategoryModal()
  fetchGameCategories()
}

// 删除游戏分类
const deleteGameCategory = async (id) => {
  await request.delete(`/games/categories/${id}`)
  ElMessage.success('删除成功')
  fetchGameCategories()
}

// 编辑帖子分类
const editPostCategory = (cat) => {
  editingPostCategory.value = cat
  postCategoryForm.name = cat.name
  showAddPostCategoryModal.value = true
}

// 关闭帖子分类模态框
const closePostCategoryModal = () => {
  showAddPostCategoryModal.value = false
  editingPostCategory.value = null
  postCategoryForm.name = ''
}

// 保存帖子分类
const savePostCategory = async () => {
  if (editingPostCategory.value) {
    await request.put(`/posts/categories/${editingPostCategory.value.id}`, postCategoryForm)
    ElMessage.success('修改成功')
  } else {
    await request.post('/posts/categories', postCategoryForm)
    ElMessage.success('添加成功')
  }
  closePostCategoryModal()
  fetchPostCategories()
}

// 删除帖子分类
const deletePostCategory = async (id) => {
  await request.delete(`/posts/categories/${id}`)
  ElMessage.success('删除成功')
  fetchPostCategories()
}

// 编辑帖子分类选择
const editPostCategorySelect = (post) => {
  editingPost.value = post
  selectedCategoryId.value = String(post.categoryId)
  showEditPostCategoryModal.value = true
}

// 保存帖子分类更改
const savePostCategoryChange = async () => {
  if (!editingPost.value || !selectedCategoryId.value) return
  
  await request.put(`/posts/${editingPost.value.id}/category`, {}, { params: { categoryId: selectedCategoryId.value } })
  editingPost.value.categoryId = Number(selectedCategoryId.value)
  showEditPostCategoryModal.value = false
  ElMessage.success('分类已更新')
}

// 编辑陪玩游戏分类
const editPlaymateGameCategory = (cat) => {
  editingPlaymateGameCategory.value = cat
  playmateGameCategoryForm.name = cat.name
  showAddPlaymateGameCategoryModal.value = true
}

// 关闭陪玩游戏分类模态框
const closePlaymateGameCategoryModal = () => {
  showAddPlaymateGameCategoryModal.value = false
  editingPlaymateGameCategory.value = null
  playmateGameCategoryForm.name = ''
}

// 保存陪玩游戏分类
const savePlaymateGameCategory = async () => {
  if (editingPlaymateGameCategory.value) {
    await request.put(`/playmates/game-categories/${editingPlaymateGameCategory.value.id}`, playmateGameCategoryForm)
    ElMessage.success('修改成功')
  } else {
    await request.post('/playmates/game-categories', playmateGameCategoryForm)
    ElMessage.success('添加成功')
  }
  closePlaymateGameCategoryModal()
  fetchPlaymateGameCategories()
}

// 删除陪玩游戏分类
const deletePlaymateGameCategory = async (id) => {
  await request.delete(`/playmates/game-categories/${id}`)
  ElMessage.success('删除成功')
  fetchPlaymateGameCategories()
}

// 编辑陪玩段位分类
const editPlaymateRankCategory = (cat) => {
  editingPlaymateRankCategory.value = cat
  playmateRankCategoryForm.gameCategoryId = cat.gameCategoryId
  playmateRankCategoryForm.name = cat.name
  showAddPlaymateRankCategoryModal.value = true
}

// 关闭陪玩段位分类模态框
const closePlaymateRankCategoryModal = () => {
  showAddPlaymateRankCategoryModal.value = false
  editingPlaymateRankCategory.value = null
  playmateRankCategoryForm.gameCategoryId = ''
  playmateRankCategoryForm.name = ''
}

// 保存陪玩段位分类
const savePlaymateRankCategory = async () => {
  if (editingPlaymateRankCategory.value) {
    await request.put(`/playmates/rank-categories/${editingPlaymateRankCategory.value.id}`, playmateRankCategoryForm)
    ElMessage.success('修改成功')
  } else {
    await request.post('/playmates/rank-categories', playmateRankCategoryForm)
    ElMessage.success('添加成功')
  }
  closePlaymateRankCategoryModal()
  fetchPlaymateRankCategories()
}

// 删除陪玩段位分类
const deletePlaymateRankCategory = async (id) => {
  await request.delete(`/playmates/rank-categories/${id}`)
  ElMessage.success('删除成功')
  fetchPlaymateRankCategories()
}

// 编辑陪玩价格分类
const editPlaymatePriceCategory = (cat) => {
  editingPlaymatePriceCategory.value = cat
  playmatePriceCategoryForm.name = cat.name
  showAddPlaymatePriceCategoryModal.value = true
}

// 关闭陪玩价格分类模态框
const closePlaymatePriceCategoryModal = () => {
  showAddPlaymatePriceCategoryModal.value = false
  editingPlaymatePriceCategory.value = null
  playmatePriceCategoryForm.name = ''
}

// 保存陪玩价格分类
const savePlaymatePriceCategory = async () => {
  if (editingPlaymatePriceCategory.value) {
    await request.put(`/playmates/price-categories/${editingPlaymatePriceCategory.value.id}`, playmatePriceCategoryForm)
    ElMessage.success('修改成功')
  } else {
    await request.post('/playmates/price-categories', playmatePriceCategoryForm)
    ElMessage.success('添加成功')
  }
  closePlaymatePriceCategoryModal()
  fetchPlaymatePriceCategories()
}

// 删除陪玩价格分类
const deletePlaymatePriceCategory = async (id) => {
  await request.delete(`/playmates/price-categories/${id}`)
  ElMessage.success('删除成功')
  fetchPlaymatePriceCategories()
}

// 查看陪玩详情
const viewPlaymate = (playmate) => {
  viewingPlaymate.value = playmate
  playmateEditForm.pricePerHour = playmate.pricePerHour
  playmateEditForm.bio = playmate.bio || ''
  showEditPlaymateForm.value = false
  showViewPlaymateModal.value = true
}

// 关闭陪玩详情模态框
const closeViewPlaymateModal = () => {
  showViewPlaymateModal.value = false
  viewingPlaymate.value = null
  showEditPlaymateForm.value = false
}

// 保存陪玩编辑
const savePlaymateEdit = async () => {
  await request.put(`/admin/playmates/${viewingPlaymate.value.id}`, {
    id: viewingPlaymate.value.id,
    pricePerHour: playmateEditForm.pricePerHour,
    bio: playmateEditForm.bio
  })
  ElMessage.success('修改成功')
  closeViewPlaymateModal()
  fetchPlaymates()
}

// 查看申请详情
const viewApplication = (app) => {
  viewingApplication.value = app
  showViewApplicationModal.value = true
}

// 关闭申请详情模态框
const closeViewApplicationModal = () => {
  showViewApplicationModal.value = false
  viewingApplication.value = null
}

// 编辑游戏
const editGame = (game) => {
  editingGame.value = game
  gameForm.name = game.name
  gameForm.categoryId = game.categoryId
  gameForm.developer = game.developer || ''
  gameForm.description = game.description || ''
  gameForm.coverImage = game.coverImage || ''
  showAddGameModal.value = true
}

// 关闭游戏模态框
const closeGameModal = () => {
  showAddGameModal.value = false
  editingGame.value = null
  gameForm.name = ''
  gameForm.categoryId = ''
  gameForm.developer = ''
  gameForm.description = ''
  gameForm.coverImage = ''
}

// 处理图片上传
const handleImageUpload = async (event) => {
  const file = event.target.files[0]
  if (!file) return

  const formData = new FormData()
  formData.append('file', file)

  try {
    const response = await request.post('/files/upload', formData, {
      headers: { 'Content-Type': 'multipart/form-data' }
    })
    if (response.code === 200) {
      gameForm.coverImage = response.data
      ElMessage.success('图片上传成功')
    }
  } catch (error) {
    ElMessage.error('图片上传失败')
  }
}

// 保存游戏
const saveGame = async () => {
  if (editingGame.value) {
    await request.put(`/admin/games/${editingGame.value.id}`, {
      id: editingGame.value.id,
      name: gameForm.name,
      categoryId: gameForm.categoryId,
      developer: gameForm.developer,
      description: gameForm.description,
      coverImage: gameForm.coverImage
    })
    ElMessage.success('修改成功')
  } else {
    await request.post('/admin/games', gameForm)
    ElMessage.success('添加成功')
  }
  closeGameModal()
  fetchGames()
}

// 删除游戏
const deleteGame = async (id) => {
  await request.delete(`/admin/games/${id}`)
  ElMessage.success('删除成功')
  fetchGames()
}

// 切换帖子状态
const togglePostStatus = async (post) => {
  await request.put(`/admin/posts/${post.id}/status`, {}, { params: { status: post.status === 1 ? 0 : 1 } })
  post.status = post.status === 1 ? 0 : 1
  ElMessage.success('状态已更新')
}

// 删除帖子
const deletePost = async (id) => {
  await request.delete(`/admin/posts/${id}`)
  ElMessage.success('删除成功')
  fetchPosts()
}

// 切换陪玩状态
const togglePlaymateStatus = async (playmate) => {
  await request.put(`/admin/playmates/${playmate.id}/status`, {}, { params: { status: playmate.status === 1 ? 0 : 1 } })
  playmate.status = playmate.status === 1 ? 0 : 1
  ElMessage.success('状态已更新')
}

// 删除陪玩
const deletePlaymate = async (id) => {
  await request.delete(`/admin/playmates/${id}`)
  ElMessage.success('删除成功')
  fetchPlaymates()
}

// 审核通过申请
const approveApplication = async (id) => {
  await request.put(`/admin/playmate-applications/${id}/review`, {}, { params: { status: 1 } })
  ElMessage.success('审核通过')
  fetchApplications()
}

// 拒绝申请
const rejectApplication = async (id) => {
  await request.put(`/admin/playmate-applications/${id}/review`, {}, { params: { status: 2 } })
  ElMessage.success('已拒绝')
  fetchApplications()
}

// 删除申请
const deleteApplication = async (id) => {
  await request.delete(`/admin/playmate-applications/${id}`)
  ElMessage.success('删除成功')
  fetchApplications()
}

// 更新订单状态
const updateOrderStatus = async (order) => {
  let newStatus = order.status + 1
  if (newStatus > 3) newStatus = 0
  await request.put(`/admin/orders/${order.id}/status`, {}, { params: { status: newStatus } })
  order.status = newStatus
  ElMessage.success('状态已更新')
}

// 查看帖子
const viewPost = async (post) => {
  viewingPost.value = post
  showViewPostModal.value = true
  
  const response = await request.get(`/admin/posts/${post.id}/comments`)
  if (response.code === 200) {
    comments.value = response.data
  }
}

// 关闭查看帖子模态框
const closeViewPostModal = () => {
  showViewPostModal.value = false
  viewingPost.value = null
  comments.value = []
}

// 切换评论状态
const toggleCommentStatus = async (comment) => {
  await request.put(`/admin/comments/${comment.id}/status`, {}, { params: { status: comment.status === 1 ? 0 : 1 } })
  comment.status = comment.status === 1 ? 0 : 1
  ElMessage.success('状态已更新')
}

// 删除评论
const deleteComment = async (id) => {
  await request.delete(`/admin/comments/${id}`)
  ElMessage.success('删除成功')
  comments.value = comments.value.filter(c => c.id !== id)
}

// 格式化日期
const formatDate = (dateStr) => {
  if (!dateStr) return ''
  return new Date(dateStr).toLocaleString()
}

// 监听标签页切换
watch(activeTab, (newTab) => {
  if (newTab === 'stats') fetchStats()
  if (newTab === 'games') {
    fetchGames()
    fetchGameCategories()
  }
  if (newTab === 'posts') {
    fetchPosts()
    fetchPostCategories()
  }
  if (newTab === 'playmates') {
    fetchPlaymates()
    fetchPlaymateGameCategories()
    fetchPlaymateRankCategories()
    fetchPlaymatePriceCategories()
  }
  if (newTab === 'applications') fetchApplications()
  if (newTab === 'orders') fetchOrders()
})

// 组件挂载时初始化
onMounted(() => {
  fetchStats()
  fetchGameCategories()
  fetchPlaymateGameCategories()
  fetchPostCategories()
  fetchPlaymatePriceCategories()
})
</script>

<style scoped>
/* 管理后台容器样式 */
.admin-container {
  display: flex;
  min-height: 80vh;
}

/* 侧边栏样式 */
.admin-sidebar {
  width: 200px;
  background-color: #16213e;
  padding: 1rem;
}

.admin-sidebar h2 {
  margin-bottom: 1rem;
  color: #e94560;
}

/* 导航按钮样式 */
.nav-btn {
  display: block;
  width: 100%;
  padding: 0.75rem;
  border: none;
  background-color: transparent;
  color: #fff;
  text-align: left;
  cursor: pointer;
  border-radius: 4px;
  margin-bottom: 0.5rem;
  transition: background-color 0.3s;
}

.nav-btn.active, .nav-btn:hover {
  background-color: #e94560;
}

/* 主内容区域样式 */
.admin-content {
  flex: 1;
  padding: 1rem;
}

/* 子区域样式 */
.sub-section {
  margin-bottom: 1.5rem;
}

.sub-section-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 1rem;
}

.sub-section h2 {
  margin: 0;
  font-size: 1.2rem;
}

/* 分隔线样式 */
.divider {
  height: 1px;
  background-color: #333;
  margin: 1.5rem 0;
}

/* 小表格样式 */
.small-table {
  font-size: 0.9rem;
}

.small-table th, .small-table td {
  padding: 0.5rem;
}

/* 小添加按钮样式 */
.add-btn.small {
  padding: 0.3rem 0.8rem;
  font-size: 0.85rem;
}

/* 陪玩详情和申请详情样式 */
.playmate-detail, .application-detail {
  background-color: rgba(255, 255, 255, 0.05);
  padding: 1.5rem;
  border-radius: 8px;
  margin-bottom: 1rem;
}

.detail-item {
  display: flex;
  margin-bottom: 1rem;
}

.detail-item label {
  width: 120px;
  font-weight: bold;
  color: #888;
}

.detail-item span {
  color: #fff;
}

.detail-item p {
  color: #ddd;
  margin: 0;
  flex: 1;
}

/* 添加按钮样式 */
.add-btn {
  background-color: #e94560;
  color: white;
  border: none;
  padding: 0.5rem 1.5rem;
  border-radius: 6px;
  cursor: pointer;
  margin-bottom: 1rem;
}

/* 数据表格样式 */
.data-table {
  width: 100%;
  border-collapse: collapse;
}

.data-table th, .data-table td {
  padding: 0.75rem;
  text-align: left;
  border-bottom: 1px solid #333;
}

.data-table th {
  background-color: #16213e;
}

/* 操作按钮样式 */
.action-btn {
  padding: 0.25rem 0.75rem;
  border: none;
  border-radius: 4px;
  cursor: pointer;
  margin-right: 0.5rem;
  background-color: #0f3460;
  color: #fff;
}

.action-btn.delete {
  background-color: #e94560;
}

.action-btn.approve {
  background-color: #2ecc71;
}

.action-btn.reject {
  background-color: #e74c3c;
}

/* 统计面板样式 */
.stats-panel h1 {
  margin-bottom: 1rem;
}

.stats-grid {
  display: grid;
  grid-template-columns: repeat(3, 1fr);
  gap: 1rem;
}

.stat-card {
  background-color: #16213e;
  padding: 1.5rem;
  border-radius: 8px;
  text-align: center;
}

.stat-num {
  display: block;
  font-size: 2.5rem;
  font-weight: bold;
  color: #e94560;
}

.stat-label {
  color: #888;
}

/* 模态框样式 */
.modal {
  position: fixed;
  top: 0;
  left: 0;
  right: 0;
  bottom: 0;
  background-color: rgba(0, 0, 0, 0.5);
  display: flex;
  justify-content: center;
  align-items: center;
}

.modal-content {
  background-color: #16213e;
  padding: 2rem;
  border-radius: 12px;
  width: 400px;
}

.modal-content h3 {
  margin-bottom: 1.5rem;
}

/* 表单组样式 */
.form-group {
  margin-bottom: 1rem;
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
  padding: 0.5rem;
  border: 1px solid #333;
  border-radius: 4px;
  background-color: #1a1a2e !important;
  color: #fff !important;
}

.form-group select option {
  background-color: #1a1a2e !important;
  color: #fff !important;
  padding: 8px !important;
}

/* 模态框操作按钮样式 */
.modal-actions {
  display: flex;
  gap: 1rem;
  margin-top: 1.5rem;
}

.submit-btn {
  flex: 1;
  background-color: #e94560;
  color: white;
  border: none;
  padding: 0.75rem;
  border-radius: 6px;
  cursor: pointer;
}

.cancel-btn {
  flex: 1;
  background-color: transparent;
  color: #fff;
  border: 1px solid #333;
  padding: 0.75rem;
  border-radius: 6px;
  cursor: pointer;
}

/* 图片上传样式 */
.image-upload {
  position: relative;
}

.upload-label {
  display: inline-block;
  padding: 0.5rem 1rem;
  background-color: #0f3460;
  color: #fff;
  border-radius: 4px;
  cursor: pointer;
  margin-bottom: 0.5rem;
}

.upload-label:hover {
  background-color: #1a4a8a;
}

.image-preview {
  position: relative;
  max-width: 200px;
}

.image-preview img {
  width: 100%;
  height: auto;
  border-radius: 4px;
}

.remove-image {
  position: absolute;
  top: -10px;
  right: -10px;
  width: 24px;
  height: 24px;
  background-color: #e94560;
  color: #fff;
  border: none;
  border-radius: 50%;
  cursor: pointer;
  font-size: 16px;
  line-height: 20px;
}

#gameImage {
  display: none;
}

/* 大模态框样式 */
.large-modal .modal-content {
  width: 800px;
  max-height: 80vh;
  overflow-y: auto;
}

/* 帖子详情样式 */
.post-detail {
  margin-bottom: 2rem;
  padding-bottom: 1rem;
  border-bottom: 1px solid #333;
}

.post-header {
  margin-bottom: 1rem;
}

.post-header h4 {
  margin: 0 0 0.5rem 0;
}

.post-meta {
  color: #888;
  font-size: 0.9rem;
}

.post-content {
  color: #ddd;
  line-height: 1.6;
}

/* 评论区域样式 */
.comments-section h4 {
  margin-bottom: 1rem;
}

.comments-list {
  display: flex;
  flex-direction: column;
  gap: 1rem;
}

.comment-item {
  background-color: rgba(255, 255, 255, 0.05);
  padding: 1rem;
  border-radius: 6px;
}

.comment-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 0.5rem;
}

.comment-time {
  color: #888;
  font-size: 0.9rem;
}

.comment-content {
  color: #ddd;
  margin-bottom: 1rem;
}

.comment-actions {
  display: flex;
  gap: 0.5rem;
}

/* 空提示样式 */
.empty-tip {
  color: #888;
  text-align: center;
  padding: 2rem;
}
</style>
