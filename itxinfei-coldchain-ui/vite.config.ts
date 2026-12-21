import { defineConfig } from 'vite'
import vue from '@vitejs/plugin-vue'
import { resolve } from 'path'

export default defineConfig({
  plugins: [vue()],
  resolve: {
    alias: {
      '@': resolve(__dirname, 'src')
    }
  },
  css: {
    preprocessorOptions: {
      scss: {
        loadPaths: [resolve(__dirname, 'src/styles')],
        additionalData: (source: string, filename: string) => {
          const normalized = filename.replace(/\\/g, '/')
          if (normalized.includes('variables.scss') || normalized.includes('mixins.scss')) {
            return source
          }
          return `@use "variables.scss" as *;\n@use "mixins.scss" as *;\n` + source
        },
        api: 'modern-compiler'
      }
    }
  },
  server: {
    host: '0.0.0.0',
    port: 5199,
    open: false,
    proxy: {
      '/cold': {
        target: 'http://localhost:8080',
        changeOrigin: true
      }
    }
  },
  build: {
    outDir: 'dist',
    sourcemap: true
  }
})
