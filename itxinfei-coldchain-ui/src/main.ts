import { createApp } from 'vue'
import { createPinia } from 'pinia'
import ElementPlus from 'element-plus'
import 'element-plus/dist/index.css'
import 'normalize.css'

import App from './App.vue'
import router from './router'
import IconSvg from './components/IconSvg.vue'
import '@/styles/index.scss'
import '@/permission'

const app = createApp(App)

app.use(createPinia())
app.use(router)
app.use(ElementPlus)
app.component('svg-icon', IconSvg)

app.mount('#app')
