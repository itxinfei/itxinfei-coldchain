<template>
  <div
    :id="id"
    :class="className"
    :style="{ height, width }"
  />
</template>

<script setup lang="ts">
import { onBeforeUnmount, onMounted, ref } from 'vue'
import * as echarts from 'echarts'
import type { ECharts } from 'echarts'
import { useChartResize } from './mixins/resize'

const props = withDefaults(defineProps<{
  className?: string
  id?: string
  width?: string
  height?: string
}>(), {
  className: 'chart',
  id: 'chart',
  width: '200px',
  height: '200px'
})

const chart = ref<ECharts | null>(null)
useChartResize(chart)

function initChart() {
  const dom = document.getElementById(props.id) as HTMLDivElement
  if (!dom) return
  if (chart.value) {
    chart.value.dispose()
  }
  chart.value = echarts.init(dom)
  chart.value.setOption({
    backgroundColor: '#fff',
    title: undefined,
    tooltip: {
      trigger: 'item',
      formatter: '{a} <br/>{b} : {c} ({d}%)'
    },
    legend: {
      orient: 'vertical',
      x: 'left',
      data: ['正常运行', '离线', '报警', '预报警']
    },
    toolbox: {
      show: true,
      feature: {
        mark: { show: true },
        magicType: {
          show: true,
          type: ['pie', 'funnel'],
          option: {
            funnel: {
              x: '25%',
              width: '50%',
              funnelAlign: 'left',
              max: 1548
            }
          }
        }
      }
    },
    series: [
      {
        name: '访问来源',
        type: 'pie',
        radius: '70%',
        center: ['50%', '50%'],
        data: [
          { value: 235, name: '正常运行', itemStyle: { color: '#536acc' } },
          { value: 10, name: '离线', itemStyle: { color: '#ed9875' } },
          { value: 34, name: '报警', itemStyle: { color: '#5cb7c7' } },
          { value: 35, name: '预报警', itemStyle: { color: '#8598e8' } }
        ]
      }
    ]
  })
}

onMounted(() => {
  initChart()
})

onBeforeUnmount(() => {
  if (chart.value) {
    chart.value.dispose()
    chart.value = null
  }
})
</script>
