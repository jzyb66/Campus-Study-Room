import { defineConfig } from 'vite'
import vue from '@vitejs/plugin-vue'

export default defineConfig({
  plugins: [vue()],
  server: {
    port: 5173,
    proxy: {
      '/api': {
        target: 'http://127.0.0.1:8888', 
        changeOrigin: true,
        // 这里极其关键：把 /api 替换为空字符串，然后再拼上后面的路径
        rewrite: (path) => path.replace(/^\/api/, '') 
      }
    }
  }
})