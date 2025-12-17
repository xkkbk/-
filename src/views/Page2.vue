<template>
  <div class="goods-management">
    <!-- 操作栏 -->
    <div class="operation-bar">
      <el-input
        v-model="searchText"
        placeholder="搜索商品ID/名称/分类"
        style="width: 360px"
        clearable
      >
        <template #prefix>
          <el-icon><Search /></el-icon>
        </template>
      </el-input>
      <el-button type="primary" @click="handleAdd">
        <el-icon><Plus /></el-icon>新增商品
      </el-button>
    </div>

    <!-- 卡片布局 -->
    <div class="cards-container">
      <div 
        v-for="product in filteredProducts" 
        :key="product.id" 
        class="product-card"
      >
        <!-- 商品图片 -->
        <div class="card-image">
          <el-image 
            v-if="product.mainimage"
            :src="product.mainimage" 
            :preview-src-list="[product.mainimage]"
            fit="contain"
            class="product-image"
          >
            <template #error>
              <div class="image-error">
                <el-icon><Picture /></el-icon>
                <span>图片加载失败</span>
              </div>
            </template>
          </el-image>
          <div v-else class="no-image">
            <el-icon><Picture /></el-icon>
            <span>暂无图片</span>
          </div>
          <div class="card-status">
            <el-tag :type="statusTagType[product.status]" effect="dark" size="small">
              {{ statusMap[product.status] }}
            </el-tag>
          </div>
        </div>

        <!-- 商品信息 -->
        <div class="card-content">
          <div class="product-id">ID: {{ product.id }}</div>
          <h3 class="product-name">{{ product.name }}</h3>
          <p class="product-subtitle">{{ product.subtitle }}</p>
          
          <div class="product-category">
            <el-tag type="info" effect="plain" size="small">{{ product.categoryid }}</el-tag>
          </div>

          <!-- 价格信息 -->
          <div class="price-section">
            <div class="price-row">
              <span class="price-label">成本价:</span>
              <span v-if="product.costprice" class="cost-price">¥{{ product.costprice.toFixed(2) }}</span>
              <span v-else class="price-empty">-</span>
            </div>
            <div class="price-row">
              <span class="price-label">市场价:</span>
              <span v-if="product.marketprice" class="market-price">¥{{ product.marketprice.toFixed(2) }}</span>
              <span v-else class="price-empty">-</span>
            </div>
            <div class="price-row">
              <span class="price-label">销售价:</span>
              <span class="sale-price">¥{{ product.saleprice.toFixed(2) }}</span>
            </div>
          </div>
        </div>

        <!-- 操作按钮 -->
        <div class="card-actions">
          <el-button size="small" type="info" plain @click="handleDetail(product)" class="action-btn">
            <el-icon><View /></el-icon>详细
          </el-button>
          <el-button size="small" type="primary" plain @click="handleEdit(product)" class="action-btn">
            <el-icon><Edit /></el-icon>编辑
          </el-button>
          <el-button size="small" type="danger" plain @click="handleDelete(product.id)" class="action-btn">
            <el-icon><Delete /></el-icon>删除
          </el-button>
        </div>
      </div>
    </div>

    <!-- 空状态 -->
    <div v-if="filteredProducts.length === 0" class="empty-state">
      <el-empty description="暂无商品数据" />
    </div>

    <!-- 添加/编辑对话框 -->
    <el-dialog
      v-model="dialogVisible"
      :title="isEditMode ? '编辑商品信息' : '新增商品'"
      width="600px"
    >
      <el-form
        ref="formRef"
        :model="formData"
        :rules="formRules"
        label-width="100px"
        label-position="left"
      >
        <el-form-item label="商品名称" prop="name">
          <el-input 
            v-model="formData.name"
            placeholder="请输入商品名称"
          />
        </el-form-item>
        <el-form-item label="商品副标题" prop="subtitle">
          <el-input 
            v-model="formData.subtitle"
            placeholder="请输入商品副标题"
            type="textarea"
            rows="2"
            maxlength="500"
            show-word-limit
          />
        </el-form-item>
        <el-form-item label="分类" prop="categoryid">
          <el-select 
            v-model="formData.categoryid"
            placeholder="请选择分类"
            style="width: 100%"
          >
            <el-option
              v-for="item in categoryOptions"
              :key="item"
              :label="item"
              :value="item"
            />
          </el-select>
        </el-form-item>
        <el-form-item label="成本价">
          <el-input-number
            v-model="formData.costprice"
            :min="0"
            :step="100"
            controls-position="right"
            style="width: 100%"
            :precision="2"
            placeholder="请输入成本价"
          >
            <template #prefix>¥</template>
          </el-input-number>
        </el-form-item>
        <el-form-item label="市场价">
          <el-input-number
            v-model="formData.marketprice"
            :min="0"
            :step="100"
            controls-position="right"
            style="width: 100%"
            :precision="2"
            placeholder="请输入市场价"
          >
            <template #prefix>¥</template>
          </el-input-number>
        </el-form-item>
        <el-form-item label="销售价" prop="saleprice">
          <el-input-number
            v-model="formData.saleprice"
            :min="0"
            :step="100"
            controls-position="right"
            style="width: 100%"
            :precision="2"
            placeholder="请输入销售价"
          >
            <template #prefix>¥</template>
          </el-input-number>
        </el-form-item>
        <el-form-item label="状态" prop="status">
          <el-select 
            v-model="formData.status"
            placeholder="请选择状态"
            style="width: 100%"
          >
            <el-option
              v-for="item in statusOptions"
              :key="item.value"
              :label="item.label"
              :value="item.value"
            />
          </el-select>
        </el-form-item>
        <el-form-item label="主图URL">
          <el-input 
            v-model="formData.mainimage"
            placeholder="请输入主图URL地址"
          />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="submitForm">确认提交</el-button>
      </template>
    </el-dialog>

    <!-- 详细对话框 -->
    <el-dialog
      v-model="detailDialogVisible"
      title="商品详细信息"
      width="500px"
    >
      <el-descriptions :column="1" border>
        <el-descriptions-item label="商品ID">{{ detailData.id }}</el-descriptions-item>
        <el-descriptions-item label="商品名称">{{ detailData.name }}</el-descriptions-item>
        <el-descriptions-item label="商品副标题">{{ detailData.subtitle }}</el-descriptions-item>
        <el-descriptions-item label="分类">{{ detailData.categoryid }}</el-descriptions-item>
        <el-descriptions-item label="成本价">
          <span v-if="detailData.costprice">¥{{ detailData.costprice.toFixed(2) }}</span>
          <span v-else style="color: #C0C4CC;">-</span>
        </el-descriptions-item>
        <el-descriptions-item label="市场价">
          <span v-if="detailData.marketprice">¥{{ detailData.marketprice.toFixed(2) }}</span>
          <span v-else style="color: #C0C4CC;">-</span>
        </el-descriptions-item>
        <el-descriptions-item label="销售价">¥{{ detailData.saleprice.toFixed(2) }}</el-descriptions-item>
        <el-descriptions-item label="状态">
          <el-tag :type="statusTagType[detailData.status]" effect="light">
            {{ statusMap[detailData.status] }}
          </el-tag>
        </el-descriptions-item>
        <el-descriptions-item label="主图">
          <el-image 
            v-if="detailData.mainimage"
            :src="detailData.mainimage" 
            fit="contain"
            style="width: 100px; height: 100px; border-radius: 4px;"
          />
          <span v-else style="color: #C0C4CC;">无图片</span>
        </el-descriptions-item>
      </el-descriptions>
      <template #footer>
        <el-button type="primary" @click="detailDialogVisible = false">关闭</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, computed, reactive } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { useCounterStore } from '@/stores/counter'
const channel = useCounterStore();
import request from '@/axios/request'
import { View, Edit, Delete, Picture } from '@element-plus/icons-vue'

// 状态配置
const statusOptions = [
  { value: 0, label: '下架' },
  { value: 1, label: '上架' },
  { value: 2, label: '待审核' }
]

// 分类选项
const categoryOptions = [
  '手机数码',
  '电脑办公',
  '家用电器',
  '服装鞋帽',
  '食品生鲜',
  '美妆个护',
  '家居家装',
  '母婴玩具',
  '运动户外',
  '汽车用品'
]

// 标签样式映射
const statusTagType = {
  0: 'info',
  1: 'success',
  2: 'warning'
}

const statusMap = {
  0: '下架',
  1: '上架',
  2: '待审核'
}

// 搜索功能
const searchText = ref('')
const filteredProducts = computed(() => {
  const search = searchText.value.toLowerCase()
  return channel.productsList.filter(product => 
    product.id.toString().includes(search) ||
    product.name.toLowerCase().includes(search) ||
    (product.subtitle && product.subtitle.toLowerCase().includes(search)) ||
    product.categoryid.toLowerCase().includes(search)
  )
})

// 对话框相关状态
const dialogVisible = ref(false)
const detailDialogVisible = ref(false)
const isEditMode = ref(false)
const formRef = ref(null)
const formData = reactive({
  id: null,
  name: '',
  subtitle: '',
  categoryid: '',
  costprice: null,
  marketprice: null,
  saleprice: null,
  mainimage: '',
  status: 1
})

// 详细数据
const detailData = reactive({
  id: null,
  name: '',
  subtitle: '',
  categoryid: '',
  costprice: null,
  marketprice: null,
  saleprice: null,
  mainimage: '',
  status: 1
})

// 表单验证规则
const formRules = {
  name: [
    { required: true, message: '商品名称不能为空', trigger: 'blur' },
    { min: 2, max: 255, message: '长度在2到255个字符', trigger: 'blur' }
  ],
  subtitle: [
    { max: 500, message: '副标题不能超过500个字符', trigger: 'blur' }
  ],
  categoryid: [
    { required: true, message: '请选择分类', trigger: 'change' }
  ],
  saleprice: [
    { required: true, message: '销售价不能为空', trigger: 'blur' },
    { type: 'number', min: 0, message: '销售价不能为负数', trigger: 'blur' }
  ],
  status: { required: true, message: '请选择状态', trigger: 'change' }
}

// 操作函数
const handleAdd = () => {
  isEditMode.value = false
  resetForm()
  dialogVisible.value = true
}

const handleEdit = (row) => {
  isEditMode.value = true
  Object.assign(formData, { ...row })
  dialogVisible.value = true
}

const handleDetail = (row) => {
  Object.assign(detailData, { ...row })
  detailDialogVisible.value = true
}

const handleDelete = (id) => {
  ElMessageBox.confirm('确定要删除该商品？', '警告', {
    confirmButtonText: '确认删除',
    cancelButtonText: '取消',
    type: 'warning',
    confirmButtonClass: 'el-button--danger'
  }).then(() => {
    channel.productsList = channel.productsList.filter(p => p.id !== id)
  //删除商品
  request({
    url: 'http://localhost:8321/deleteProducts',
    method: 'post',
    data: {
      id: id
    }
  }).then(res => {
    console.log(res);
  })


    ElMessage.success('商品删除成功')
  }).catch(() => {})
}

const submitForm = async () => {
  await formRef.value.validate()
  
  if (isEditMode.value) {
 //更新请求
 console.log(formData)
   const updateproducts = function(){
     request({
      url: 'http://localhost:8321/updateProducts',
      method: 'post',
      data: formData
    }).then(res => {
      console.log(res);
    })
  }
  updateproducts();

    const index = channel.productsList.findIndex(p => p.id === formData.id)
    channel.productsList.splice(index, 1, { ...formData })
  } else {

 console.log(formData)
 //新增
 const addproducts = function(){
     request({
      url: 'http://localhost:8321/addProducts',
      method: 'post',
      data: formData
    }).then(res => {
      console.log(res);
    })
  }
addproducts();

    const newId = Math.max(...channel.productsList.map(p => p.id)) + 1
    const productData = { ...formData, id: newId }
    channel.productsList.push(productData)
  }
  
  dialogVisible.value = false
  ElMessage.success(isEditMode.value ? '更新成功' : '新增成功')
}

const resetForm = () => {
  Object.assign(formData, {
    id: null,
    name: '',
    subtitle: '',
    categoryid: '',
    costprice: null,
    marketprice: null,
    saleprice: null,
    mainimage: '',
    status: 1
  })
}
</script>

<style scoped>
.goods-management {
  padding: 24px;
  background: #f8fafc;
  min-height: 100vh;
}

.operation-bar {
  padding: 20px 24px;
  background: #ffffff;
  border-radius: 12px;
  box-shadow: 0 2px 12px rgba(0,0,0,0.05);
  margin-bottom: 24px;
  display: flex;
  align-items: center;
  gap: 16px;
  border: 1px solid #f1f5f9;
}

.cards-container {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(320px, 1fr));
  gap: 20px;
  padding: 0;
}

.product-card {
  background: #ffffff;
  border-radius: 16px;
  box-shadow: 0 4px 20px rgba(0, 0, 0, 0.08);
  border: 1px solid #f1f5f9;
  transition: all 0.3s ease;
  overflow: hidden;
  display: flex;
  flex-direction: column;
  height: fit-content;
}

.product-card:hover {
  transform: translateY(-4px);
  box-shadow: 0 8px 32px rgba(0, 0, 0, 0.12);
  border-color: #e2e8f0;
}

.card-image {
  position: relative;
  height: 220px;
  overflow: hidden;
  background: #f8fafc;
  display: flex;
  align-items: center;
  justify-content: center;
  padding: 20px;
}

.product-image {
  width: 100%;
  height: 100%;
  object-fit: contain;
  transition: transform 0.3s ease;
}

.product-image:hover {
  transform: scale(1.05);
}

.image-error,
.no-image {
  width: 100%;
  height: 100%;
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  color: #94a3b8;
  background: #f8fafc;
}

.image-error .el-icon,
.no-image .el-icon {
  font-size: 48px;
  margin-bottom: 8px;
  opacity: 0.6;
}

.image-error span,
.no-image span {
  font-size: 14px;
  color: #64748b;
}

.card-status {
  position: absolute;
  top: 12px;
  right: 12px;
  z-index: 2;
}

.card-content {
  padding: 20px;
  flex: 1;
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.product-id {
  font-size: 12px;
  color: #94a3b8;
  font-weight: 500;
}

.product-name {
  font-size: 16px;
  font-weight: 600;
  color: #1e293b;
  margin: 0;
  line-height: 1.4;
  display: -webkit-box;
  -webkit-line-clamp: 2;
  -webkit-box-orient: vertical;
  overflow: hidden;
}

.product-subtitle {
  font-size: 14px;
  color: #64748b;
  line-height: 1.5;
  margin: 0;
  display: -webkit-box;
  -webkit-line-clamp: 2;
  -webkit-box-orient: vertical;
  overflow: hidden;
  min-height: 42px;
}

.product-category {
  margin: 4px 0;
}

.price-section {
  background: #f8fafc;
  border-radius: 8px;
  padding: 12px;
  margin-top: 8px;
}

.price-row {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 6px;
}

.price-row:last-child {
  margin-bottom: 0;
}

.price-label {
  font-size: 13px;
  color: #64748b;
  font-weight: 500;
}

.cost-price {
  color: #94a3b8;
  font-size: 13px;
  font-weight: 500;
}

.market-price {
  color: #f43f5e;
  text-decoration: line-through;
  font-size: 13px;
  font-weight: 500;
}

.sale-price {
  color: #10b981;
  font-weight: 600;
  font-size: 14px;
}

.price-empty {
  color: #cbd5e1;
  font-size: 13px;
  font-style: italic;
}

.card-actions {
  padding: 0 20px 20px;
  display: flex;
  gap: 8px;
}

.action-btn {
  flex: 1;
  font-size: 12px;
}

.action-btn .el-icon {
  margin-right: 4px;
}

.empty-state {
  padding: 60px 0;
  text-align: center;
}

/* 响应式设计 */
@media (max-width: 768px) {
  .goods-management {
    padding: 16px;
  }
  
  .cards-container {
    grid-template-columns: 1fr;
    gap: 16px;
  }
  
  .operation-bar {
    flex-direction: column;
    gap: 12px;
    padding: 16px;
  }
  
  .operation-bar .el-input {
    width: 100% !important;
  }
  
  .card-image {
    height: 180px;
    padding: 16px;
  }
  
  .card-content {
    padding: 16px;
  }
  
  .card-actions {
    padding: 0 16px 16px;
    flex-direction: column;
    gap: 8px;
  }
  
  .action-btn {
    width: 100%;
  }
}

@media (max-width: 480px) {
  .product-card {
    border-radius: 12px;
  }
  
  .card-image {
    height: 160px;
  }
  
  .image-error .el-icon,
  .no-image .el-icon {
    font-size: 36px;
  }
}
</style>