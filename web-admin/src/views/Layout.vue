<template>
    <el-container class="layout-container">
      <el-aside width="200px" class="aside">
        <div class="logo">自习室管理后台</div>
        <el-menu
          default-active="/admin/home"
          class="el-menu-vertical"
          background-color="#304156"
          text-color="#bfcbd9"
          active-text-color="#409EFF"
          router
        >
          <el-menu-item index="/admin/home">
            <el-icon><DataBoard /></el-icon>
            <span>数据工作台</span>
          </el-menu-item>
          <el-menu-item index="/admin/meet">
            <el-icon><Location /></el-icon>
            <span>自习室管理</span>
          </el-menu-item>
          <el-menu-item index="/admin/user">
            <el-icon><User /></el-icon>
            <span>学生管理</span>
          </el-menu-item>
        </el-menu>
      </el-aside>
  
      <el-container>
        <el-header class="header">
          <div class="header-left">欢迎使用校园自习室预约系统</div>
          <div class="header-right">
            <el-button type="danger" size="small" @click="handleLogout">退出登录</el-button>
          </div>
        </el-header>
  
        <el-main class="main">
          <router-view />
        </el-main>
      </el-container>
    </el-container>
  </template>
  
  <script setup>
  import { useRouter } from 'vue-router'
  import { DataBoard, Location, User } from '@element-plus/icons-vue'
  
  const router = useRouter()
  
  const handleLogout = () => {
    localStorage.removeItem('token') // 清除钥匙
    router.push('/login') // 踢回登录页
  }
  </script>
  
  <style scoped>
  .layout-container {
    height: 100vh;
  }
  .aside {
    background-color: #304156;
  }
  .logo {
    height: 60px;
    line-height: 60px;
    text-align: center;
    color: #fff;
    font-size: 18px;
    font-weight: bold;
    background-color: #2b3649;
  }
  .el-menu-vertical {
    border-right: none;
  }
  .header {
    background-color: #fff;
    border-bottom: 1px solid #e6e6e6;
    display: flex;
    justify-content: space-between;
    align-items: center;
    padding: 0 20px;
  }
  .main {
    background-color: #f0f2f5;
    padding: 20px;
  }
  </style>