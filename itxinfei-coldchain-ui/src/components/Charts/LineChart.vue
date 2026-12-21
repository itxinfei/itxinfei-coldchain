<template>
  <div
    :label="data.name"
    :id="id"
    :class="className"
    :style="{ height, width }"
  />
</template>

<script setup lang="ts">
import { onBeforeUnmount, onMounted, ref, watch } from 'vue'
import * as echarts from 'echarts'
import type { ECharts } from 'echarts'
import { useChartResize } from './mixins/resize'

const props = withDefaults(defineProps<{
  className?: string
  id?: string
  width?: string
  height?: string
  data?: {
    name: string
    xAxis: string[]
    data: number[]
  }
}>(), {
  className: 'chart',
  id: 'chart',
  width: '200px',
  height: '200px',
  data: () => ({
    name: '测试数据',
    xAxis: ['13:00', '13:05', '13:10', '13:15', '13:20', '13:25', '13:30', '13:35', '13:40', '13:45', '13:50', '13:55'],
    data: [120, 110, 125, 145, 122, 165, 122, 220, 182, 191, 134, 150]
  })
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
    title: false,
    tooltip: {
      trigger: 'axis'
    },
    grid: {
      top: 10,
      left: '2%',
      right: '2%',
      bottom: '2%',
      containLabel: true
    },
    xAxis: [{
      type: 'category',
      boundaryGap: false,
      axisLine: {
        lineStyle: {
          color: '#57617B'
        }
      },
      data: props.data.xAxis
    }],
    yAxis: [{
      type: 'value',
      name: '',
      axisTick: {
        show: false
      },
      axisLine: {
        lineStyle: {
          color: '#57617B'
        }
      },
      axisLabel: {
        margin: 10,
        fontSize: 14
      },
      splitLine: {
        lineStyle: {
          color: '#eef3f8'
        }
      }
    }],
    series: [{
      name: props.data.name,
      type: 'line',
      smooth: true,
      symbol: 'circle',
      symbolSize: 5,
      showSymbol: false,
      lineStyle: {
        width: 1
      },
      areaStyle: {
        color: new echarts.graphic.LinearGradient(0, 0, 0, 1, [{
          offset: 0,
          color: 'rgba(148, 200, 251, 0.2)'
        }, {
          offset: 0.8,
          color: 'rgba(0, 136, 212, 0)'
        }], false),
        shadowColor: 'rgba(0, 0, 0, 0.1)',
        shadowBlur: 10
      },
      itemStyle: {
        color: 'rgb(0,146,250)',
        borderColor: 'rgba(0,136,212,0.2)',
        borderWidth: 12
      },
      data: props.data.data
    }]
  })
}

function render() {
  initChart()
}

onMounted(() => {
  render()
})

watch(() => props.data, () => {
  render()
}, { deep: true })

onBeforeUnmount(() => {
  if (chart.value) {
    chart.value.dispose()
    chart.value = null
  }
})
</script>
