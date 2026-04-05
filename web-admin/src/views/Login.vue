<template>
    <div class="login-container">
      <div class="login-box">
        <div class="title-area">
          <h2>校园自习室预约系统</h2>
          <p>Web端统一登录门户</p>
        </div>
  
        <el-tabs v-model="activeRole" class="login-tabs">
          <el-tab-pane label="学生登录" name="student"></el-tab-pane>
          <el-tab-pane label="管理员登录" name="admin"></el-tab-pane>
        </el-tabs>
  
        <el-form :model="loginForm" :rules="rules" ref="formRef" size="large">
          <el-form-item prop="account">
            <el-input 
              v-model="loginForm.account" 
              :placeholder="activeRole === 'student' ? '请输入学号 (如: 2205010319)' : '请输入管理员账号 (如: admin)'"
              clearable>
            </el-input>
          </el-form-item>
  
          <el-form-item prop="password">
            <el-input 
              v-model="loginForm.password" 
              type="password" 
              placeholder="请输入密码" 
              show-password
              @keyup.enter="handleLogin">
            </el-input>
          </el-form-item>
  
          <el-form-item>
            <el-button type="primary" class="login-btn" @click="handleLogin" :loading="loading">
              登 录
            </el-button>
          </el-form-item>
        </el-form>
      </div>
    </div>
  </template>
  
  <script setup>
import { ref, reactive } from 'vue'
import { ElMessage } from 'element-plus'
import { useRouter } from 'vue-router'
import request from '../api/request' // 引入我们封装的网络请求

const router = useRouter()
const activeRole = ref('admin') // 咱们先测试管理员登录，默认切到 admin
const loading = ref(false)
const formRef = ref(null)

const loginForm = reactive({
  account: '',
  password: ''
})

const rules = reactive({
  account: [{ required: true, message: '账号不能为空', trigger: 'blur' }],
  password: [{ required: true, message: '密码不能为空', trigger: 'blur' }]
})

const handleLogin = () => {
  formRef.value.validate((valid) => {
    if (valid) {
      loading.value = true
      
      // 1. 动态判断请求的 URL 和 传递的参数
      let url = ''
      let payload = {}

      if (activeRole.value === 'admin') {
        url = '/meetroom/admin/login'          // 管理员接口
        payload = {
          name: loginForm.account,    // 管理员后端需要的账号字段叫 name
          password: loginForm.password
        }
      } else {
        url = '/meetroom/passport/login'       // 学生接口
        payload = {
          account: loginForm.account, // 学生后端需要的账号字段叫 account
          password: loginForm.password
        }
      }

      // 2. 发起最终的请求
      request.post(url, payload).then(res => {
        ElMessage.success('登录成功！拿到了后端的通行证。')
        
        // 保存 Token (先尝试几种常见的后端返回格式)
        let token = res.data?.token || res.data || res.token
        localStorage.setItem('token', token) 
        console.log("太棒了！拿到的后端完整响应是：", res)
        
        localStorage.setItem('role', activeRole.value === 'admin' ? 'admin' : 'user')
        
        // TODO: 下一步，我们将在这里写代码，让它跳转到管理主页面
        if (activeRole.value === 'admin') {
          router.push('/admin/home')
        } else {
          router.push('/student/home')
        }

      }).catch(err => {
        console.error("登录失败", err)
      }).finally(() => {
        loading.value = false
      })

    } else {
      ElMessage.error('请填写完整的账号和密码！')
      return false
    }
  })
}
</script>
  
  <style scoped>
  /* 整个页面的背景样式 */
  .login-container {
    display: flex;
    justify-content: center;
    align-items: center;
    height: 100vh;
    background: linear-gradient(135deg, #e0c3fc 0%, #8ec5fc 100%); /* 现代渐变背景 */
  }
  
  /* 中间的白色登录框 */
  .login-box {
    width: 400px;
    padding: 40px;
    background: white;
    border-radius: 12px;
    box-shadow: 0 10px 25px rgba(0, 0, 0, 0.1);
  }
  
  .title-area {
    text-align: center;
    margin-bottom: 30px;
  }
  
  .title-area h2 {
    margin: 0 0 10px;
    color: #333;
    font-size: 24px;
  }
  
  .title-area p {
    margin: 0;
    color: #888;
    font-size: 14px;
  }
  
  .login-tabs {
    margin-bottom: 20px;
  }
  
  .login-btn {
    width: 100%;
    font-size: 16px;
    border-radius: 8px;
  }
  </style>