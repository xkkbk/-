<template>
  <div class="login-container">
    <!-- 投诉和购买提示按钮容器 -->
    <div class="action-buttons-container">
      <button class="purchase-tip-btn" @click="showPurchaseTipDialog">
        <span class="purchase-text">购买指南</span>
      </button>
      <button class="complaint-btn" @click="showComplaintDialog">
        <span class="complaint-text">我要投诉</span>
      </button>
    </div>

    <div class="login-card">
      <div class="card-header">
        <h2>高端蛋糕销售管理平台</h2>
        <p>选择您的身份开始使用</p>
      </div>
      
      <form @submit.prevent="handleSubmit" class="login-form">
        <div class="login-type">
          <div 
            :class="['type-item', loginType === 'user' ? 'active' : '']"
            @click="switchType('user')"
          >
            <span>用户登录</span>
          </div>
          <div 
            :class="['type-item', loginType === 'admin' ? 'active' : '']"
            @click="switchType('admin')"
          >
            <span>管理员登录</span>
          </div>
        </div>

        <!-- 管理员注册提示 -->
        <div v-if="isRegister && loginType === 'admin'" class="admin-register-tip">
          <div class="warning-message">
            管理员账号不可注册，请联系系统管理员获取账号
          </div>
        </div>

        <div class="input-group">
          <div class="input-field">
            <label>{{ loginType === 'user' ? '用户账号' : '管理员账号' }}</label>
            <input
              type="text"
              v-model="formData.username"
              :placeholder="loginType === 'user' ? '请输入用户账号' : '请输入管理员账号'"
              :disabled="isRegister && loginType === 'admin'"
              required
            />
          </div>
          
          <div class="input-field">
            <label>{{ isRegister ? '设置密码（6-20位）' : '登录密码' }}</label>
            <input
              type="password"
              v-model="formData.password"
              :placeholder="isRegister ? '请输入密码' : '请输入密码'"
              :disabled="isRegister && loginType === 'admin'"
              required
            />
          </div>

          <div v-if="isRegister" class="input-field">
            <label>确认密码</label>
            <input
              type="password"
              v-model="formData.confirmPassword"
              placeholder="请再次输入密码"
              :disabled="isRegister && loginType === 'admin'"
              required
            />
          </div>

          <div v-if="isRegister && loginType === 'user'" class="input-field">
            <label>手机号码</label>
            <input
              type="text"
              v-model="formData.phone"
              placeholder="请输入手机号码"
              required
            />
          </div>

          <div v-if="isRegister && loginType === 'user'" class="input-field">
            <label>邮箱地址</label>
            <input
              type="email"
              v-model="formData.email"
              placeholder="请输入邮箱地址"
              required
            />
          </div>

          <div v-if="isRegister && loginType === 'admin'" class="input-field">
            <label>真实姓名</label>
            <input
              type="text"
              v-model="formData.realname"
              placeholder="真实姓名"
              :disabled="true"
              required
            />
          </div>

          <div v-if="isRegister && loginType === 'admin'" class="input-field">
            <label>所属部门</label>
            <input
              type="text"
              v-model="formData.department"
              placeholder="所属部门"
              :disabled="true"
              required
            />
          </div>

          <!-- 验证码区域 -->
          <div class="captcha-group">
            <div class="captcha-input">
              <label>验证码</label>
              <input
                type="text"
                v-model="formData.captcha"
                :placeholder="isRegister ? '请输入验证码' : '请输入验证码'"
                :disabled="isRegister && loginType === 'admin'"
                maxlength="4"
                required
              />
            </div>
            <div class="captcha-display">
              <canvas ref="captchaCanvas" @click="refreshCaptcha" width="120" height="40"></canvas>
              <button type="button" @click="refreshCaptcha" class="refresh-btn">
                刷新
              </button>
            </div>
          </div>
        </div>

        <button 
          type="submit" 
          class="login-btn"
          :class="{ 'disabled-btn': isRegister && loginType === 'admin' }"
          :disabled="isRegister && loginType === 'admin'"
        >
          {{ getButtonText() }}
        </button>

        <div class="form-footer">
          <span @click="toggleMode" class="toggle-text">
            {{ getToggleText() }}
          </span>
          <span v-if="!isRegister" @click="showTip" class="help-text">忘记密码？</span>
        </div>
      </form>
    </div>

    <!-- 购买指南对话框 -->
    <div v-if="purchaseTipDialogVisible" class="dialog-overlay">
      <div class="dialog-content">
        <div class="dialog-header">
          <h3>蛋糕购买指南</h3>
          <button class="close-btn" @click="handlePurchaseTipDialogClose">×</button>
        </div>
        <div class="dialog-body">
          <div class="tip-section">
            <h4>选购前准备</h4>
            <ul>
              <li>确认您需要的蛋糕种类和尺寸</li>
              <li>了解不同蛋糕的口味和保质期</li>
              <li>查看蛋糕的配料和过敏原信息</li>
              <li>了解配送时间和范围</li>
            </ul>
          </div>

          <div class="tip-section">
            <h4>蛋糕选择</h4>
            <ul>
              <li>根据场合选择合适的蛋糕款式</li>
              <li>注意蛋糕的新鲜度和制作时间</li>
              <li>选择合适的蛋糕尺寸</li>
              <li>查看用户评价和实物图片</li>
            </ul>
          </div>

          <div class="tip-section">
            <h4>配送服务</h4>
            <ul>
              <li>选择配送时间和地址</li>
              <li>了解配送费用政策</li>
              <li>确认收货人联系方式</li>
              <li>查看配送进度</li>
            </ul>
          </div>

          <div class="safety-tips">
            <h4>购物安全提示</h4>
            <div class="safety-content">
              <p>认准官方授权店铺</p>
              <p>不要在公共网络环境下进行支付操作</p>
              <p>谨慎对待价格异常低廉的商品</p>
              <p>保存好购物凭证和订单信息</p>
            </div>
          </div>
        </div>
        <div class="dialog-footer">
          <button class="confirm-btn" @click="handlePurchaseTipDialogClose">我知道了</button>
        </div>
      </div>
    </div>

    <!-- 投诉对话框 -->
    <div v-if="complaintDialogVisible" class="dialog-overlay">
      <div class="dialog-content">
        <div class="dialog-header">
          <h3>投诉建议</h3>
          <button class="close-btn" @click="handleComplaintDialogClose">×</button>
        </div>
        <div class="dialog-body">
          <div class="complaint-form">
            <div class="form-row">
              <label>订单号</label>
              <input v-model="complaintForm.orderno" placeholder="请输入相关订单号">
            </div>
            <div class="form-row">
              <label>商品名称</label>
              <input v-model="complaintForm.productname" placeholder="请输入蛋糕名称">
            </div>
            <div class="form-row">
              <label>问题类型</label>
              <select v-model="complaintForm.issuetype">
                <option value="">请选择问题类型</option>
                <option value="蛋糕质量问题">蛋糕质量问题</option>
                <option value="蛋糕与描述不符">蛋糕与描述不符</option>
                <option value="配送延迟">配送延迟</option>
                <option value="配送问题">配送问题</option>
                <option value="蛋糕不新鲜">蛋糕不新鲜</option>
                <option value="售后服务">售后服务</option>
                <option value="其他问题">其他问题</option>
              </select>
            </div>
            <div class="form-row">
              <label>投诉内容</label>
              <textarea
                v-model="complaintForm.content"
                placeholder="请详细描述您遇到的问题..."
                rows="4"
              ></textarea>
            </div>
          </div>
        </div>
        <div class="dialog-footer">
          <button class="cancel-btn" @click="handleComplaintDialogClose">取消</button>
          <button class="confirm-btn" @click="submitComplaint">提交投诉</button>
        </div>
      </div>
    </div>

    <!-- 页脚 -->
    <div class="footer">
      <p>© 2024 高端蛋糕销售管理平台 · 专业蛋糕供应商</p>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted, reactive, nextTick } from 'vue'
import { useCounterStore } from '@/stores/counter'
const channel = useCounterStore();
import request from '@/axios/request'
import { useRouter } from 'vue-router'
const router = useRouter()

const loginType = ref('user')
const isRegister = ref(false)
const captchaText = ref('')
const captchaCanvas = ref(null)
const complaintDialogVisible = ref(false)
const purchaseTipDialogVisible = ref(false)

const formData = reactive({
  username: '',
  password: '',
  confirmPassword: '',
  phone: '',
  email: '',
  realname: '',
  department: '',
  captcha: ''
})

const complaintForm = reactive({
  orderno: '',
  productname: '',
  issuetype: '',
  content: ''
})

const generateCaptcha = () => {
  if (!captchaCanvas.value) return;
  
  const canvas = captchaCanvas.value;
  const ctx = canvas.getContext('2d');
  
  // 清除画布
  ctx.clearRect(0, 0, canvas.width, canvas.height);
  
  // 生成随机验证码（4位数字字母混合）
  const chars = 'ABCDEFGHJKLMNPQRSTUVWXYZabcdefghjkmnpqrstuvwxyz23456789';
  let newCaptcha = '';
  
  // 添加干扰线和点
  for (let i = 0; i < 5; i++) {
    ctx.beginPath();
    ctx.moveTo(Math.random() * canvas.width, Math.random() * canvas.height);
    ctx.lineTo(Math.random() * canvas.width, Math.random() * canvas.height);
    ctx.strokeStyle = `rgba(${Math.random() * 100},${Math.random() * 100},${Math.random() * 100},0.5)`;
    ctx.stroke();
  }
  
  for (let i = 0; i < 30; i++) {
    ctx.beginPath();
    ctx.arc(Math.random() * canvas.width, Math.random() * canvas.height, 1, 0, 2 * Math.PI);
    ctx.fillStyle = `rgba(${Math.random() * 100},${Math.random() * 100},${Math.random() * 100},0.3)`;
    ctx.fill();
  }
  
  // 绘制验证码文本
  for (let i = 0; i < 4; i++) {
    const char = chars.charAt(Math.floor(Math.random() * chars.length));
    newCaptcha += char;
    
    ctx.font = `${20 + Math.random() * 10}px Arial`;
    ctx.fillStyle = `rgb(${Math.random() * 100},${Math.random() * 100},${Math.random() * 100})`;
    ctx.textBaseline = 'middle';
    
    // 添加旋转效果
    const angle = Math.random() * 30 - 15;
    const x = 20 + i * 25;
    const y = canvas.height / 2;
    
    ctx.save();
    ctx.translate(x, y);
    ctx.rotate(angle * Math.PI / 180);
    ctx.fillText(char, 0, 0);
    ctx.restore();
  }
  
  captchaText.value = newCaptcha;
}

const refreshCaptcha = () => {
  generateCaptcha()
  formData.captcha = ''
}

const switchType = (type) => {
  loginType.value = type
  resetForm()
}

const toggleMode = () => {
  if (loginType.value === 'admin' && !isRegister.value) {
    alert('管理员账号不可注册，请联系系统管理员')
    return
  }
  isRegister.value = !isRegister.value
  resetForm()
}

const resetForm = () => {
  Object.keys(formData).forEach(key => {
    formData[key] = ''
  })
  refreshCaptcha()
}

const showTip = () => {
  alert('请联系系统管理员重置密码')
}

// 购买指南相关方法
const showPurchaseTipDialog = () => {
  purchaseTipDialogVisible.value = true
}

const handlePurchaseTipDialogClose = () => {
  purchaseTipDialogVisible.value = false
}

// 投诉相关方法
const showComplaintDialog = () => {
  complaintDialogVisible.value = true
}

const handleComplaintDialogClose = () => {
  complaintDialogVisible.value = false
  // 重置表单
  Object.keys(complaintForm).forEach(key => {
    complaintForm[key] = ''
  })
}

// 格式化日期时间为 YYYY-MM-DD HH:mm:ss 格式
const formatDateTime = (date) => {
  const year = date.getFullYear();
  const month = String(date.getMonth() + 1).padStart(2, '0');
  const day = String(date.getDate()).padStart(2, '0');
  const hours = String(date.getHours()).padStart(2, '0');
  const minutes = String(date.getMinutes()).padStart(2, '0');
  const seconds = String(date.getSeconds()).padStart(2, '0');
  
  return `${year}-${month}-${day} ${hours}:${minutes}:${seconds}`;
}

const submitComplaint = () => {
  if (!complaintForm.orderno || !complaintForm.productname || !complaintForm.issuetype || !complaintForm.content) {
    alert('请填写完整的投诉信息')
    return
  }

  // 生成新的投诉记录
  const newComplaint = {
    id: channel.complaints.length + 1,
    complaintid: `EC${new Date().getFullYear()}${String(new Date().getMonth() + 1).padStart(2, '0')}${String(channel.complaints.length + 1).padStart(3, '0')}`,
    orderno: complaintForm.orderno,
    productname: complaintForm.productname,
    issuetype: complaintForm.issuetype,
    submitDate: formatDateTime(new Date()),
    content: complaintForm.content,
    status: 0
  }

  channel.complaints.push(newComplaint)

  console.log(newComplaint);
   const addcomplaints = function(){
     request({
      url: 'http://localhost:8321/addComplaints',
      method: 'post',
      data: newComplaint
    }).then(res => {
      console.log(res);
    })
  }
  addcomplaints();
    setTimeout(() => {
    channel.getcomplaints(); 
  }, 300)

  alert('投诉提交成功！我们会尽快处理您的投诉')
  handleComplaintDialogClose()
}

// 获取按钮文字
const getButtonText = () => {
  if (isRegister.value) {
    return loginType.value === 'user' ? '用户注册' : '管理员注册（不可用）'
  } else {
    return loginType.value === 'user' ? '用户登录' : '管理员登录'
  }
}

// 获取切换文字
const getToggleText = () => {
  if (loginType.value === 'admin') {
    return '没有账号？请联系管理员'
  }
  return isRegister.value ? '已有账号？去登录' : '没有账号？立即注册'
}

const validateForm = () => {
  if (isRegister.value && loginType.value === 'admin') {
    alert('管理员账号不可注册，请联系系统管理员')
    return false
  }

  if (formData.captcha.toUpperCase() !== captchaText.value.toUpperCase()) {
    alert('验证码错误')
    refreshCaptcha()
    return false
  }

  if (isRegister.value) {
    if (formData.password.length < 6 || formData.password.length > 20) {
      alert('密码长度应为6-20位')
      return false
    }

    if (formData.password !== formData.confirmPassword) {
      alert('两次输入的密码不一致')
      return false
    }

    if (loginType.value === 'user') {
      if (!formData.phone || !/^1[3-9]\d{9}$/.test(formData.phone)) {
        alert('请输入正确的手机号码')
        return false
      }

      if (!formData.email || !/^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(formData.email)) {
        alert('请输入正确的邮箱地址')
        return false
      }
    }
  }

  return true
}

const handleSubmit = () => {
  if (!validateForm()) return

  if (isRegister.value) {
    if (loginType.value === 'user') {
      const newUser = {
        username: formData.username,
        password: formData.password,
        phone: formData.phone,
        email: formData.email,
        level: '普通用户',
        points: 100
      }

      channel.users.push(newUser)

      console.log(newUser);
     const addusers = function(){
     request({
      url: 'http://localhost:8321/addUsers',
      method: 'post',
      data: newUser
    }).then(res => {
      console.log(res);
    })
  }
  addusers();

      alert('用户注册成功！')
      toggleMode()
    }
  } else {
    const accounts = loginType.value === 'user' ? channel.users : channel.admins
    const user = accounts.find(acc => acc.username === formData.username && acc.password === formData.password)
    
    if (user) {
      console.log(user)
      channel.loginid = user.id
      channel.loginusername = user.username
      channel.loginpassword = user.password
      channel.loginrealname = user.realname
      channel.logindepartment = user.department
      channel.loginrole = user.role
      channel.loginpermission = user.permission

      alert('登录成功')
      if (loginType.value === 'user') {
        router.push('/user')
      } else {
        router.push('/home/page1')
      }
    } else {
      alert('账号或密码错误')
      formData.password = ''
      refreshCaptcha()
    }
  }
}

onMounted(() => {
  nextTick(() => {
    generateCaptcha()
  })
})
</script>

<style scoped>
.login-container {
  min-height: 100vh;
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  background-image: url('../../assets/2.png');
  background-size: cover;
  background-position: center;
  background-repeat: no-repeat;
  padding: 20px;
  position: relative;
}

.action-buttons-container {
  position: absolute;
  top: 20px;
  right: 20px;
  display: flex;
  gap: 12px;
  z-index: 10;
}

.purchase-tip-btn, .complaint-btn {
  padding: 10px 16px;
  border: 1px solid #ddd;
  border-radius: 6px;
  cursor: pointer;
  font-size: 14px;
  background: white;
  color: #333;
  transition: all 0.3s ease;
}

.purchase-tip-btn:hover, .complaint-btn:hover {
  background: #f5f5f5;
  border-color: #ccc;
}

.login-card {
  background: white;
  border-radius: 8px;
  padding: 40px;
  box-shadow: 0 2px 10px rgba(0, 0, 0, 0.5);
  width: 100%;
  max-width: 480px;
}

.card-header {
  text-align: center;
  margin-bottom: 30px;
}

.card-header h2 {
  color: #333;
  font-size: 24px;
  font-weight: 600;
  margin: 0 0 8px 0;
}

.card-header p {
  color: #666;
  margin: 0;
  font-size: 14px;
}

.login-form {
  width: 100%;
}

.login-type {
  display: flex;
  background: #f5f5f5;
  border-radius: 6px;
  padding: 4px;
  margin-bottom: 24px;
  gap: 4px;
}

.type-item {
  flex: 1;
  padding: 12px 16px;
  text-align: center;
  cursor: pointer;
  border-radius: 4px;
  transition: all 0.3s ease;
  font-weight: 500;
  color: #666;
}

.type-item.active {
  background: white;
  color: #333;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.3);
}

.admin-register-tip {
  margin-bottom: 20px;
}

.warning-message {
  background: #fff9e6;
  border: 1px solid #ffe58f;
  border-radius: 4px;
  padding: 12px;
  color: #d48806;
  font-size: 14px;
}

.input-group {
  margin-bottom: 24px;
}

.input-field {
  margin-bottom: 20px;
}

.input-field label {
  display: block;
  margin-bottom: 6px;
  color: #333;
  font-weight: 500;
  font-size: 14px;
}

.input-field input {
  width: 100%;
  padding: 12px 16px;
  border: 1px solid #ddd;
  border-radius: 4px;
  font-size: 14px;
  transition: all 0.3s ease;
  background: white;
  box-sizing: border-box;
}

.input-field input:focus {
  outline: none;
  border-color: #409eff;
}

.input-field input:disabled {
  background-color: #f5f5f5;
  color: #999;
  cursor: not-allowed;
}

.captcha-group {
  display: flex;
  gap: 12px;
  align-items: flex-end;
}

.captcha-input {
  flex: 1;
}

.captcha-input label {
  display: block;
  margin-bottom: 6px;
  color: #333;
  font-weight: 500;
  font-size: 14px;
}

.captcha-input input {
  width: 100%;
  padding: 12px 16px;
  border: 1px solid #ddd;
  border-radius: 4px;
  font-size: 14px;
  box-sizing: border-box;
}

.captcha-display {
  display: flex;
  align-items: center;
  gap: 8px;
  margin-top: 24px;
}

.captcha-display canvas {
  border: 1px solid #ddd;
  border-radius: 4px;
  cursor: pointer;
  background: white;
}

.refresh-btn {
  padding: 10px;
  border: 1px solid #ddd;
  background: white;
  border-radius: 4px;
  cursor: pointer;
  transition: all 0.3s ease;
  height: 44px;
  font-size: 12px;
}

.refresh-btn:hover {
  background: #f5f5f5;
}

.login-btn {
  width: 100%;
  padding: 14px;
  background: #409eff;
  color: white;
  border: none;
  border-radius: 4px;
  font-size: 16px;
  font-weight: 600;
  cursor: pointer;
  transition: all 0.3s ease;
  margin-bottom: 20px;
}

.login-btn:hover:not(:disabled) {
  background: #337ecc;
}

.login-btn:disabled {
  background: #c0c4cc;
  cursor: not-allowed;
}

.disabled-btn {
  background: #c0c4cc !important;
  cursor: not-allowed !important;
}

.form-footer {
  display: flex;
  justify-content: space-between;
  align-items: center;
  font-size: 14px;
}

.toggle-text {
  color: #409eff;
  cursor: pointer;
  transition: color 0.3s ease;
  font-weight: 500;
}

.toggle-text:hover {
  color: #337ecc;
  text-decoration: underline;
}

.help-text {
  color: #666;
  cursor: pointer;
  transition: color 0.3s ease;
}

.help-text:hover {
  color: #333;
  text-decoration: underline;
}

.dialog-overlay {
  position: fixed;
  top: 0;
  left: 0;
  right: 0;
  bottom: 0;
  background: rgba(0, 0, 0, 0.9);
  display: flex;
  align-items: center;
  justify-content: center;
  z-index: 1000;
}

.dialog-content {
  background: white;
  border-radius: 8px;
  width: 90%;
  max-width: 600px;
  max-height: 80vh;
  overflow-y: auto;
}

.dialog-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 20px;
  border-bottom: 1px solid #eee;
}

.dialog-header h3 {
  margin: 0;
  color: #333;
}

.close-btn {
  background: none;
  border: none;
  font-size: 24px;
  cursor: pointer;
  color: #999;
}

.close-btn:hover {
  color: #333;
}

.dialog-body {
  padding: 20px;
}

.tip-section {
  margin-bottom: 20px;
  padding-bottom: 15px;
  border-bottom: 1px solid #eee;
}

.tip-section h4 {
  color: #333;
  margin-bottom: 10px;
  font-size: 15px;
}

.tip-section ul {
  margin: 0;
  padding-left: 20px;
  color: #333;
}

.tip-section li {
  margin-bottom: 5px;
  line-height: 1.5;
}

.safety-tips {
  background: #fff9e6;
  padding: 15px;
  border-radius: 4px;
  border-left: 4px solid #e6a23c;
}

.safety-tips h4 {
  color: #e6a23c;
  margin-bottom: 10px;
}

.safety-content p {
  margin: 5px 0;
  color: #d48806;
}

.complaint-form {
  display: flex;
  flex-direction: column;
  gap: 16px;
}

.form-row {
  display: flex;
  flex-direction: column;
  gap: 6px;
}

.form-row label {
  color: #333;
  font-weight: 500;
  font-size: 14px;
}

.form-row input,
.form-row select,
.form-row textarea {
  padding: 10px;
  border: 1px solid #ddd;
  border-radius: 4px;
  font-size: 14px;
}

.form-row textarea {
  resize: vertical;
  min-height: 80px;
}

.dialog-footer {
  padding: 20px;
  border-top: 1px solid #eee;
  display: flex;
  justify-content: flex-end;
  gap: 12px;
}

.cancel-btn {
  padding: 10px 20px;
  border: 1px solid #ddd;
  background: white;
  border-radius: 4px;
  cursor: pointer;
  color: #333;
}

.confirm-btn {
  padding: 10px 20px;
  border: none;
  background: #409eff;
  color: white;
  border-radius: 4px;
  cursor: pointer;
}

.cancel-btn:hover {
  background: #f5f5f5;
}

.confirm-btn:hover {
  background: #337ecc;
}

.footer {
  margin-top: 30px;
  text-align: center;
  color: #666;
  font-size: 12px;
}

@media (max-width: 768px) {
  .login-container {
    padding: 10px;
  }
  
  .login-card {
    padding: 30px 20px;
    margin: 20px;
  }
  
  .action-buttons-container {
    position: relative;
    top: 0;
    right: 0;
    justify-content: center;
    margin-bottom: 20px;
  }
  
  .type-item {
    padding: 10px 12px;
    font-size: 14px;
  }
  
  .dialog-content {
    width: 95%;
    margin: 20px;
  }
}
</style>