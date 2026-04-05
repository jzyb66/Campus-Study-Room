import { createRouter, createWebHistory } from 'vue-router'

const routes = [
  {
    path: '/login',
    name: 'Login',
    component: () => import('../views/Login.vue')
  },
  {
    path: '/admin',
    name: 'AdminLayout',
    component: () => import('../views/Layout.vue'),
    // 子路由：它们会显示在 Layout.vue 的 <router-view /> 里面
    children: [
      {
        path: 'home',
        name: 'AdminHome',
        component: () => import('../views/Home.vue')
      }
    ]
  },
  {
    path: '/',
    redirect: '/login'
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

// 路由守卫：也就是“门卫大爷”
router.beforeEach((to, from, next) => {
  const token = localStorage.getItem('token')
  // 如果你想去的地方不是登录页，并且你身上没有 token，那就把你踹回登录页
  if (to.path !== '/login' && !token) {
    next('/login')
  } else {
    next() // 有 token，放行！
  }
})

export default router