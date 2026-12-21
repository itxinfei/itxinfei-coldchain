import { onActivated, onBeforeUnmount, onDeactivated, onMounted, type Ref } from 'vue'
import type { ECharts } from 'echarts'

/**
 * 图表自适应尺寸 composable：监听窗口 resize 与侧栏展开过渡，
 * 自动调用 chart.resize()。等价于原 vue-class-component 的 ResizeMixin。
 */
export function useChartResize(chart: Ref<ECharts | null>) {
  let sidebarElm: Element | undefined

  function chartResizeHandler() {
    if (chart.value) {
      chart.value.resize()
    }
  }

  function sidebarResizeHandler(e: TransitionEvent) {
    if (e.propertyName === 'width') {
      chartResizeHandler()
    }
  }

  function initResizeEvent() {
    window.addEventListener('resize', chartResizeHandler)
  }

  function destroyResizeEvent() {
    window.removeEventListener('resize', chartResizeHandler)
  }

  function initSidebarResizeEvent() {
    sidebarElm = document.getElementsByClassName('sidebar-container')[0]
    if (sidebarElm) {
      sidebarElm.addEventListener('transitionend', sidebarResizeHandler as EventListener)
    }
  }

  function destroySidebarResizeEvent() {
    if (sidebarElm) {
      sidebarElm.removeEventListener('transitionend', sidebarResizeHandler as EventListener)
    }
  }

  onMounted(() => {
    initResizeEvent()
    initSidebarResizeEvent()
  })

  onBeforeUnmount(() => {
    destroyResizeEvent()
    destroySidebarResizeEvent()
  })

  onActivated(() => {
    initResizeEvent()
    initSidebarResizeEvent()
  })

  onDeactivated(() => {
    destroyResizeEvent()
    destroySidebarResizeEvent()
  })
}
