<template>
  <div class="home-container">
    <el-container>
      <!-- 侧边栏 -->
      <el-aside width="280px">
        <el-menu
          active-text-color="#8B4513"
          background-color="#ffffff"
          class="el-menu-vertical"
          default-active="1"
          text-color="#5D4037"
          router
        >
          <!-- 平台标题 -->
          <div class="platform-title">
            <div class="logo">
              <span class="logo-icon">🎂</span>
            </div>
            <h3>高端蛋糕销售管理平台</h3>
            <p>Premium Cake Admin</p>
          </div>
          
          <el-menu-item index="/home/page1" class="menu-item">
            <el-icon><DataAnalysis /></el-icon>
            <span>数据统计看板</span>
          </el-menu-item>
          
          <el-menu-item index="/home/page2" class="menu-item">
            <el-icon><Goods /></el-icon>
            <span>蛋糕库存管理</span>
          </el-menu-item>
          
          <el-menu-item index="/home/page3" class="menu-item">
            <el-icon><Document /></el-icon>
            <span>订单数据管理</span>
          </el-menu-item>
          
          <el-menu-item index="/home/page4" class="menu-item">
            <el-icon><Promotion /></el-icon>
            <span>营销活动管理</span>
          </el-menu-item>
          
          <el-menu-item index="/home/page5" class="menu-item">
            <el-icon><ChatDotRound /></el-icon>
            <span>客户服务反馈</span>
          </el-menu-item>
          
          <el-menu-item index="/home/page6" class="menu-item">
            <el-icon><User /></el-icon>
            <span>个人信息设置</span>
          </el-menu-item>
          
          <div class="logout-section">
            <el-menu-item index="/" class="menu-item logout-item">
              <el-icon><SwitchButton /></el-icon>
              <span>安全退出系统</span>
            </el-menu-item>
          </div>
        </el-menu>
      </el-aside>

      <!-- 主内容区 -->
      <el-main>
        <div class="content-wrapper">
          <router-view></router-view>
        </div>
      </el-main>
    </el-container>
  </div>
</template>

<script setup>
import {
  DataAnalysis,
  Goods,
  Document,
  Promotion,
  ChatDotRound,
  User,
  SwitchButton
} from '@element-plus/icons-vue'
</script>

<style scoped>
.home-container {
  height: 100vh;
  background: linear-gradient(135deg, #fdf6f0 0%, #f8f4f0 100%);
}

.el-container {
  height: 100%;
}

.el-aside {
  background: linear-gradient(180deg, #ffffff 0%, #fefaf7 100%);
  border-right: 1px solid #f0e6df;
  box-shadow: 2px 0 12px rgba(139, 69, 19, 0.08);
  position: relative;
  overflow: hidden;
}

.el-aside::before {
  content: '';
  position: absolute;
  top: 0;
  left: 0;
  right: 0;
  height: 4px;
  background: linear-gradient(90deg, #D4A574 0%, #8B4513 50%, #D4A574 100%);
}

.el-menu-vertical {
  border: none;
  height: 100%;
  padding: 0 20px;
  background: transparent;
}

.platform-title {
  text-align: center;
  padding: 35px 20px;
  border-bottom: 1px solid #f5efe9;
  margin-bottom: 20px;
  background: linear-gradient(135deg, #fffaf5 0%, #fff 100%);
  border-radius: 0 0 15px 15px;
  margin: 0 -20px 20px -20px;
  box-shadow: 0 4px 12px rgba(139, 69, 19, 0.05);
}

.logo {
  margin-bottom: 18px;
}

.logo-icon {
  font-size: 2.5rem;
  display: inline-block;
  background: linear-gradient(135deg, #D4A574 0%, #8B4513 100%);
  -webkit-background-clip: text;
  -webkit-text-fill-color: transparent;
  filter: drop-shadow(0 4px 8px rgba(139, 69, 19, 0.15));
  animation: float 3s ease-in-out infinite;
}

@keyframes float {
  0%, 100% { transform: translateY(0px); }
  50% { transform: translateY(-5px); }
}

.platform-title h3 {
  margin: 0;
  font-size: 1.3rem;
  color: #5D4037;
  font-weight: 700;
  letter-spacing: 0.5px;
}

.platform-title p {
  margin: 8px 0 0 0;
  font-size: 0.85rem;
  color: #A1887F;
  font-weight: 400;
  letter-spacing: 1px;
}

.menu-item {
  margin: 8px 0;
  border-radius: 12px;
  transition: all 0.3s cubic-bezier(0.4, 0, 0.2, 1);
  border: 1px solid transparent;
  position: relative;
  overflow: hidden;
}

.menu-item::before {
  content: '';
  position: absolute;
  left: 0;
  top: 0;
  height: 100%;
  width: 3px;
  background: linear-gradient(180deg, #D4A574 0%, #8B4513 100%);
  transform: scaleY(0);
  transition: transform 0.3s ease;
}

.menu-item:hover::before {
  transform: scaleY(1);
}

.menu-item:hover {
  background-color: #fff9f5;
  border-color: #f0e6df;
  transform: translateX(8px);
  box-shadow: 0 4px 12px rgba(139, 69, 19, 0.1);
}

.menu-item:deep(.el-menu-item) {
  display: flex;
  align-items: center;
  gap: 12px;
  height: 48px;
  font-size: 0.95rem;
  position: relative;
  z-index: 1;
}

.menu-item.is-active {
  background: linear-gradient(135deg, #fff9f5 0%, #fdf6f0 100%);
  color: #8B4513 !important;
  border-color: #e8d5c4;
  box-shadow: 0 4px 12px rgba(139, 69, 19, 0.08);
}

.menu-item.is-active::before {
  transform: scaleY(1);
}

.menu-item.is-active:deep(.el-icon) {
  color: #8B4513;
}

.logout-section {
  position: absolute;
  bottom: 25px;
  left: 20px;
  right: 20px;
  border-top: 1px solid #f5efe9;
  padding-top: 20px;
  background: linear-gradient(180deg, transparent 0%, #fffaf5 100%);
}

.logout-item {
  background: linear-gradient(135deg, #fff5f5 0%, #fef0f0 100%) !important;
  border: 1px solid #f8d7da;
}

.logout-item:hover {
  background: linear-gradient(135deg, #ffeaea 0%, #fde2e2 100%) !important;
  border-color: #f5c6cb;
  transform: translateX(8px);
}

.el-main {
  padding: 0;
  background: transparent;
}

.content-wrapper {
  height: 100%;
  padding: 25px;
  background: rgba(255, 255, 255, 0.95);
  margin: 20px;
  border-radius: 16px;
  box-shadow: 0 8px 32px rgba(139, 69, 19, 0.08);
  border: 1px solid #f0e6df;
  backdrop-filter: blur(10px);
}

:deep(.el-icon) {
  font-size: 1.15rem;
  color: #8B4513;
}

.menu-item:deep(span) {
  font-weight: 500;
  letter-spacing: 0.3px;
}

.menu-item.is-active:deep(span) {
  font-weight: 600;
}

/* 响应式设计 */
@media (max-height: 700px) {
  .platform-title {
    padding: 25px 20px;
  }
  
  .menu-item:deep(.el-menu-item) {
    height: 44px;
  }
}
</style>