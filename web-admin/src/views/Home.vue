<template>
    <div class="home-container">
      <el-card shadow="never">
        <div class="header-actions">
          <h3>自习室管理面板</h3>
          <el-button type="primary" icon="Plus" @click="handleAdd">新增自习室</el-button>
        </div>
  
        <el-table :data="tableData" style="width: 100%" v-loading="loading" border stripe>
          <el-table-column prop="meetTitle" label="自习室名称" min-width="180" />
          <el-table-column prop="meetCateName" label="区域分类" width="120">
            <template #default="scope">
              <el-tag :type="scope.row.meetCateId === 1 ? 'danger' : (scope.row.meetCateId === 2 ? 'warning' : 'success')">
                {{ scope.row.meetCateName }}
              </el-tag>
            </template>
          </el-table-column>
          <el-table-column prop="meetMaxCnt" label="座位上限" width="100" align="center" />
          <el-table-column prop="meetViewCnt" label="浏览量" width="100" align="center" />
          <el-table-column prop="meetOrder" label="排序号" width="80" align="center" />
          
          <el-table-column prop="meetStatus" label="状态" width="100" align="center">
            <template #default="scope">
              <el-switch 
                v-model="scope.row.meetStatus" 
                :active-value="1" 
                :inactive-value="0"
                @change="handleStatusChange(scope.row)"
              />
            </template>
          </el-table-column>
  
          <el-table-column label="操作" width="150" fixed="right" align="center">
            <template #default="scope">
              <el-button size="small" type="primary" link @click="handleEdit(scope.row)">编辑</el-button>
              <el-button size="small" type="danger" link @click="handleDelete(scope.row)">删除</el-button>
            </template>
          </el-table-column>
        </el-table>
  
        <div class="pagination-wrapper">
          <el-pagination
            v-model:current-page="pageParams.page"
            v-model:page-size="pageParams.size"
            :page-sizes="[10, 20, 50]"
            layout="total, sizes, prev, pager, next, jumper"
            :total="totalCount"
            @size-change="fetchData"
            @current-change="fetchData"
          />
        </div>
      </el-card>
  
      <el-dialog :title="dialogType === 'add' ? '新增自习室' : '编辑自习室'" v-model="dialogVisible" width="500px">
        <el-form :model="formData" :rules="rules" ref="formRef" label-width="100px">
          <el-form-item label="自习室名称" prop="title">
            <el-input v-model="formData.title" placeholder="如：第一图书馆考研室" />
          </el-form-item>
          
          <el-form-item label="区域分类" prop="cateId">
            <el-select v-model="formData.cateId" placeholder="请选择分类" style="width: 100%" @change="handleCateChange">
              <el-option label="沉浸自习区" :value="1" />
              <el-option label="团队讨论区" :value="2" />
              <el-option label="公共自习区" :value="3" />
            </el-select>
          </el-form-item>
  
          <el-form-item label="座位上限" prop="maxCnt">
            <el-input-number v-model="formData.maxCnt" :min="1" :max="500" />
          </el-form-item>
  
          <el-form-item label="排序号" prop="order">
            <el-input-number v-model="formData.order" :min="1" :max="9999" />
            <div class="tip-text">数字越小越靠前</div>
          </el-form-item>
        </el-form>
        
        <template #footer>
          <span class="dialog-footer">
            <el-button @click="dialogVisible = false">取 消</el-button>
            <el-button type="primary" @click="submitForm" :loading="submitLoading">确 定</el-button>
          </span>
        </template>
      </el-dialog>
    </div>
  </template>
  
  <script setup>
  import { ref, reactive, onMounted } from 'vue'
  import { ElMessage, ElMessageBox } from 'element-plus'
  import request from '../api/request'
  
  // --- 表格与分页数据 ---
  const tableData = ref([])
  const loading = ref(false)
  const totalCount = ref(0)
  const pageParams = ref({ page: 1, size: 10, search: '' })
  
  // --- 弹窗与表单数据 ---
  const dialogVisible = ref(false)
  const dialogType = ref('add') // 'add' 或 'edit'
  const submitLoading = ref(false)
  const formRef = ref(null)
  
  const formData = reactive({
    id: null,
    title: '',
    cateId: null,
    cateName: '',
    maxCnt: 50,
    order: 99,
    forms: '[]', // 后端要求的默认空数组字符串
    obj: '{}'    // 后端要求的默认空对象字符串
  })
  
  const rules = {
    title: [{ required: true, message: '请输入自习室名称', trigger: 'blur' }, { min: 4, max: 50, message: '长度在 4 到 50 个字符', trigger: 'blur' }],
    cateId: [{ required: true, message: '请选择区域分类', trigger: 'change' }]
  }
  
  // 1. 获取列表 (Read)
  const fetchData = async () => {
    loading.value = true
    try {
      const res = await request.post('/meetroom/admin/meet/list', pageParams.value)
      tableData.value = res.data.list || []
      totalCount.value = res.data.total || 0
    } catch (error) {
      console.error(error)
    } finally {
      loading.value = false
    }
  }
  
  // 2. 修改状态 (Update Status)
  const handleStatusChange = async (row) => {
    try {
      await request.post('/meetroom/admin/meet/status', { id: row.meetId, status: row.meetStatus })
      ElMessage.success('状态更新成功')
    } catch (error) {
      row.meetStatus = row.meetStatus === 1 ? 0 : 1 // 失败则把开关状态还原
    }
  }
  
  // 3. 删除记录 (Delete)
  const handleDelete = (row) => {
    ElMessageBox.confirm(`确定要永久删除【${row.meetTitle}】吗?`, '危险操作', {
      confirmButtonText: '确定删除', cancelButtonText: '取消', type: 'error',
    }).then(async () => {
      try {
        await request.post('/meetroom/admin/meet/del', { id: row.meetId })
        ElMessage.success('删除成功')
        fetchData() // 刷新表格
      } catch (error) {}
    }).catch(() => {})
  }
  
  // 4. 打开新增弹窗
  const handleAdd = () => {
    dialogType.value = 'add'
    // 重置表单
    Object.assign(formData, { id: null, title: '', cateId: null, cateName: '', maxCnt: 50, order: 99, forms: '[]', obj: '{}' })
    dialogVisible.value = true
    if (formRef.value) formRef.value.clearValidate()
  }
  
  // 5. 打开编辑弹窗
  const handleEdit = (row) => {
    dialogType.value = 'edit'
    // 将表格当前行的数据回填到表单中
    Object.assign(formData, {
      id: row.meetId, title: row.meetTitle, cateId: row.meetCateId, cateName: row.meetCateName, maxCnt: row.meetMaxCnt, order: row.meetOrder, forms: '[]', obj: '{}'
    })
    dialogVisible.value = true
  }
  
  // 自动补全分类名称（因为后端既要 ID 又要 Name）
  const handleCateChange = (val) => {
    const cateMap = { 1: '沉浸自习区', 2: '团队讨论区', 3: '公共自习区' }
    formData.cateName = cateMap[val]
  }
  
  // 6. 提交表单 (Create / Update)
  const submitForm = () => {
    formRef.value.validate(async (valid) => {
      if (valid) {
        submitLoading.value = true
        const url = dialogType.value === 'add' ? '/meetroom/admin/meet/insert' : '/meetroom/admin/meet/edit'
        try {
          await request.post(url, formData)
          ElMessage.success(dialogType.value === 'add' ? '新增自习室成功！' : '编辑成功！')
          dialogVisible.value = false
          fetchData() // 刷新表格
        } catch (error) {
        } finally {
          submitLoading.value = false
        }
      }
    })
  }
  
  onMounted(() => {
    fetchData()
  })
  </script>
  
  <style scoped>
  .header-actions { display: flex; justify-content: space-between; align-items: center; margin-bottom: 20px; }
  .header-actions h3 { margin: 0; color: #333; }
  .pagination-wrapper { margin-top: 20px; display: flex; justify-content: flex-end; }
  .tip-text { font-size: 12px; color: #999; margin-left: 10px; display: inline-block; }
  </style>