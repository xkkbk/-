<template>
  <div class="order-management">
    <!-- 操作栏 -->
    <div class="operation-bar">
      <el-input
        v-model="searchText"
        placeholder="搜索订单编号/商品名称/下单人/电话"
        style="width: 360px"
        clearable
      >
        <template #prefix>
          <el-icon><Search /></el-icon>
        </template>
      </el-input>
      <el-button type="primary" @click="handleAdd">
        <el-icon><Plus /></el-icon>新增订单
      </el-button>
    </div>

    <!-- 数据表格 -->
    <el-table 
      :data="filteredOrders" 
      border 
      style="width: 100%"
      header-row-class-name="table-header"
      stripe
      highlight-current-row
    >
      <el-table-column prop="id" label="订单ID" width="100" sortable align="center" />
      <el-table-column prop="ordernumber" label="订单编号" width="150" />
      <el-table-column prop="name" label="商品名称" width="200" />
      <el-table-column prop="subtitle" label="商品副标题" width="250">
        <template #default="{ row }">
          <div class="content-preview">{{ row.subtitle }}</div>
        </template>
      </el-table-column>
      <el-table-column prop="mainimage" label="商品图片" width="90">
        <template #default="{ row }">
          <el-image 
            v-if="row.mainimage"
            :src="row.mainimage" 
            :preview-src-list="[row.mainimage]"
            fit="cover"
            style="width: 60px; height: 60px; border-radius: 4px;"
          />
          <span v-else style="color: #C0C4CC;">无图片</span>
        </template>
      </el-table-column>
      <el-table-column prop="orderstatus" label="订单状态" width="120" align="center">
        <template #default="{ row }">
          <el-tag :type="statusTagType[row.orderstatus]" effect="light">
            {{ statusMap[row.orderstatus] }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column prop="customerid" label="下单人ID" width="120" align="center" />
      <el-table-column prop="customername" label="下单人" width="120" />
      <el-table-column prop="phone" label="联系电话" width="130">
        <template #default="{ row }">
          <span class="phone-number">{{ row.phone }}</span>
        </template>
      </el-table-column>
      <el-table-column prop="address" label="寄件地址" width="200">
        <template #default="{ row }">
          <div class="address-preview">{{ row.address }}</div>
        </template>
      </el-table-column>
      <el-table-column prop="orderdate" label="下单时间" width="160" sortable />
      <el-table-column prop="remark" label="订单备注" width="200">
        <template #default="{ row }">
          <div class="content-preview">{{ row.remark || '-' }}</div>
        </template>
      </el-table-column>
      <el-table-column label="操作" width="200" fixed="right" align="center">
        <template #default="{ row }">
          <el-button size="small" type="info" plain @click="handleView(row)">查看</el-button>
          <el-button size="small" type="primary" plain @click="handleEdit(row)">编辑</el-button>
          <el-button
            size="small"
            type="danger"
            plain
            @click="handleDelete(row.id)"
          >
            删除
          </el-button>
        </template>
      </el-table-column>
    </el-table>

    <!-- 添加/编辑对话框 -->
    <el-dialog
      v-model="dialogVisible"
      :title="isEditMode ? '编辑订单信息' : '新增订单'"
      width="700px"
    >
      <el-form
        ref="formRef"
        :model="formData"
        :rules="formRules"
        label-width="100px"
        label-position="left"
      >
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="商品名称" prop="name">
              <el-input 
                v-model="formData.name"
                placeholder="请输入商品名称"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="订单状态" prop="orderstatus">
              <el-select 
                v-model="formData.orderstatus"
                placeholder="请选择订单状态"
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
          </el-col>
        </el-row>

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

        <el-form-item label="商品图片URL" prop="mainimage">
          <el-input 
            v-model="formData.mainimage"
            placeholder="请输入商品图片URL"
          />
        </el-form-item>

        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="下单人ID" prop="customerid">
              <el-input 
                v-model="formData.customerid"
                placeholder="请输入下单人ID"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="下单人姓名" prop="customername">
              <el-input 
                v-model="formData.customername"
                placeholder="请输入下单人姓名"
              />
            </el-form-item>
          </el-col>
        </el-row>

        <el-form-item label="联系电话" prop="phone">
          <el-input 
            v-model="formData.phone"
            placeholder="请输入联系电话"
          />
        </el-form-item>

        <el-form-item label="寄件地址" prop="address">
          <el-input 
            v-model="formData.address"
            placeholder="请输入寄件地址"
            type="textarea"
            rows="2"
          />
        </el-form-item>

        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="订单编号" prop="ordernumber">
              <el-input 
                v-model="formData.ordernumber"
                placeholder="系统自动生成"
                :disabled="isEditMode"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="下单时间" prop="orderdate">
              <el-date-picker
                v-model="formData.orderdate"
                type="datetime"
                placeholder="选择下单时间"
                value-format="YYYY-MM-DD HH:mm:ss"
                style="width: 100%"
              />
            </el-form-item>
          </el-col>
        </el-row>

        <el-form-item label="订单备注">
          <el-input 
            v-model="formData.remark"
            placeholder="请输入订单备注"
            type="textarea"
            rows="3"
            maxlength="500"
            show-word-limit
          />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="submitForm">确认提交</el-button>
      </template>
    </el-dialog>

    <!-- 查看详情对话框 -->
    <el-dialog
      v-model="detailDialogVisible"
      title="订单详情"
      width="800px"
    >
      <div v-if="currentOrder" class="order-detail">
        <el-descriptions :column="2" border>
          <el-descriptions-item label="订单ID">{{ currentOrder.id }}</el-descriptions-item>
          <el-descriptions-item label="订单编号">{{ currentOrder.ordernumber }}</el-descriptions-item>
          <el-descriptions-item label="商品名称">{{ currentOrder.name }}</el-descriptions-item>
          <el-descriptions-item label="订单状态">
            <el-tag :type="statusTagType[currentOrder.orderstatus]">
              {{ statusMap[currentOrder.orderstatus] }}
            </el-tag>
          </el-descriptions-item>
          <el-descriptions-item label="下单人ID">{{ currentOrder.customerid }}</el-descriptions-item>
          <el-descriptions-item label="下单人姓名">{{ currentOrder.customername }}</el-descriptions-item>
          <el-descriptions-item label="联系电话">{{ currentOrder.phone }}</el-descriptions-item>
          <el-descriptions-item label="下单时间">{{ currentOrder.orderdate }}</el-descriptions-item>
          <el-descriptions-item label="寄件地址" :span="2">{{ currentOrder.address }}</el-descriptions-item>
          <el-descriptions-item label="商品描述" :span="2">{{ currentOrder.subtitle }}</el-descriptions-item>
          <el-descriptions-item label="订单备注" :span="2">{{ currentOrder.remark || '无' }}</el-descriptions-item>
        </el-descriptions>
        <div class="order-image" style="text-align: center; margin-top: 20px;">
          <el-image 
            v-if="currentOrder.mainimage"
            :src="currentOrder.mainimage" 
            fit="cover"
            style="width: 200px; height: 150px; border-radius: 4px;"
          />
        </div>
      </div>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, computed, reactive } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { useCounterStore } from '@/stores/counter'
const channel = useCounterStore();
import request from '@/axios/request'

// 订单状态配置
const statusOptions = [
  { value: 0, label: '待发货' },
  { value: 1, label: '已发货' },
  { value: 2, label: '待签收' },
  { value: 3, label: '已完成' },
  { value: 4, label: '已取消' }
]

// 标签样式映射
const statusTagType = {
  0: 'warning',
  1: 'primary',
  2: 'info',
  3: 'success',
  4: 'danger'
}

const statusMap = {
  0: '待发货',
  1: '已发货',
  2: '待签收',
  3: '已完成',
  4: '已取消'
}


// 搜索功能
const searchText = ref('')
const filteredOrders = computed(() => {
  const search = searchText.value.toLowerCase()
  return channel.ordersList.filter(order => 
    order.id.toString().includes(search) ||
    order.name.toLowerCase().includes(search) ||
    (order.subtitle && order.subtitle.toLowerCase().includes(search)) ||
    order.ordernumber.toLowerCase().includes(search) ||
    order.customerid.toLowerCase().includes(search) ||
    order.customername.toLowerCase().includes(search) ||
    order.phone.includes(search) ||
    (order.remark && order.remark.toLowerCase().includes(search))
  )
})

// 对话框相关状态
const dialogVisible = ref(false)
const detailDialogVisible = ref(false)
const isEditMode = ref(false)
const formRef = ref(null)
const currentOrder = ref(null)

const formData = reactive({
  id: null,
  name: '',
  subtitle: '',
  mainimage: '',
  orderstatus: 0,
  ordernumber: '',
  orderdate: new Date().toISOString().replace('T', ' ').substring(0, 19),
  customerid: '',
  customername: '',
  phone: '',
  address: '',
  remark: ''
})

// 生成订单编号
const generateOrderNumber = () => {
  const date = new Date()
  const year = date.getFullYear()
  const month = String(date.getMonth() + 1).padStart(2, '0')
  const day = String(date.getDate()).padStart(2, '0')
  const random = String(Math.floor(Math.random() * 1000)).padStart(3, '0')
  return `ORD${year}${month}${day}${random}`
}

// 生成客户ID
const generateCustomerId = () => {
  return 'CUS' + String(Math.floor(Math.random() * 9000) + 1000)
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

const handleView = (row) => {
  currentOrder.value = { ...row }
  detailDialogVisible.value = true
}

const handleDelete = (id) => {
  ElMessageBox.confirm('确定要删除该订单？', '警告', {
    confirmButtonText: '确认删除',
    cancelButtonText: '取消',
    type: 'warning',
    confirmButtonClass: 'el-button--danger'
  }).then(() => {
    channel.ordersList = channel.ordersList.filter(p => p.id !== id)

  //删除
  request({
    url: 'http://localhost:8321/deleteOrders',
    method: 'post',
    data: { id }
  }).then(() => {})
    ElMessage.success('订单删除成功')
  }).catch(() => {})
}

const submitForm = async () => {
  await formRef.value.validate()
  
  if (isEditMode.value) {
   //更新
    const updateorders = function(){
     request({
      url: 'http://localhost:8321/updateOrders',
      method: 'post',
      data: formData
    }).then(res => {
      console.log(res);
    })
  }
  updateorders();


    const index = channel.ordersList.findIndex(p => p.id === formData.id)
    channel.ordersList.splice(index, 1, { ...formData })
  } else {

    console.log(formData);
  //新增
    const addorders = function(){
     request({
      url: 'http://localhost:8321/addOrders',
      method: 'post',
      data: formData
    }).then(res => {
      console.log(res);
    })
  }
  addorders();


    const newId = Math.max(...channel.ordersList.map(p => p.id)) + 1
    const orderData = { 
      ...formData, 
      id: newId,
      ordernumber: formData.ordernumber || generateOrderNumber()
    }
    channel.ordersList.push(orderData)
  }
  
  dialogVisible.value = false
  ElMessage.success(isEditMode.value ? '更新成功' : '新增成功')
}

const resetForm = () => {
  Object.assign(formData, {
    id: null,
    name: '',
    subtitle: '',
    mainimage: '',
    orderstatus: 0,
    ordernumber: generateOrderNumber(),
    orderdate: new Date().toISOString().replace('T', ' ').substring(0, 19),
    customerid: generateCustomerId(),
    customername: '',
    phone: '',
    address: '',
    remark: ''
  })
}
</script>

<style scoped lang="scss">
.order-management {
  padding: 24px;
  background: #ffffff;
  min-height: 100vh;

  .operation-bar {
    padding: 16px 24px;
    background: #ffffff;
    border-radius: 8px;
    box-shadow: 0 2px 12px rgba(0,0,0,0.05);
    margin-bottom: 24px;
    display: flex;
    align-items: center;
    gap: 16px;
    border: 1px solid #f0f0f0;
  }

  :deep(.table-header) th {
    background-color: #f8f9fa !important;
    color: #606266;
    font-weight: 600;
  }

  .el-table {
    border-radius: 8px;
    overflow: hidden;
    box-shadow: 0 2px 12px rgba(0,0,0,0.05);
    background: #ffffff;
    border: 1px solid #f0f0f0;
    
    .el-tag {
      font-size: 13px;
      padding: 0 8px;
      height: 26px;
      line-height: 24px;
    }
  }

  .content-preview {
    display: -webkit-box;
    -webkit-line-clamp: 2;
    -webkit-box-orient: vertical;
    overflow: hidden;
    line-height: 1.5;
    color: #606266;
  }

  .address-preview {
    display: -webkit-box;
    -webkit-line-clamp: 2;
    -webkit-box-orient: vertical;
    overflow: hidden;
    line-height: 1.4;
    color: #606266;
  }

  .phone-number {
    font-family: 'Courier New', monospace;
    color: #409eff;
  }
}

.el-dialog {
  border-radius: 12px;
  background: #ffffff;
  
  .el-dialog__header {
    border-bottom: 1px solid #f0f0f0;
    margin: 0 24px;
    padding: 24px 0 16px;
    color: #303133;
  }
  
  .el-dialog__body {
    padding: 24px 32px;
    color: #606266;
  }
  
  .el-dialog__footer {
    border-top: 1px solid #f0f0f0;
    padding: 16px 24px;
  }
}

.el-form-item {
  margin-bottom: 20px;
  :deep(.el-form-item__label) {
    color: #606266;
  }
}

.order-detail {
  :deep(.el-descriptions) {
    .el-descriptions__label {
      font-weight: 600;
      color: #606266;
    }
    
    .el-descriptions__content {
      color: #303133;
    }
  }
}
</style>