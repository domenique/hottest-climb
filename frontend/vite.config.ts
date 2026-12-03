import { defineConfig } from 'vite'
import vue from '@vitejs/plugin-vue'

export default defineConfig({
  plugins: [vue()],
  build: {
    cssTarget: 'chrome80',
  },
  server: {
    proxy: {
      '/api': 'http://localhost:8080',
    },
  },
})
