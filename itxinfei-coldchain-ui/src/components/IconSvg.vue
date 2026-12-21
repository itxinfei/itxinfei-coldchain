<template>
  <span class="icon-svg" :class="className" v-html="svgContent" />
</template>

<script setup lang="ts">
import { computed } from 'vue'

const props = defineProps<{
  name: string
  className?: string
}>()

const svgModules = import.meta.glob('../../icons/svg/*.svg', {
  query: '?raw',
  import: 'default',
  eager: true
}) as Record<string, string>

const svgContent = computed(() => {
  const key = Object.keys(svgModules).find((k) => k.endsWith('/' + props.name + '.svg'))
  if (!key) return ''
  return svgModules[key]
    .replace(/<\?xml[^>]*>/g, '')
    .replace(/<!DOCTYPE[^>]*>/g, '')
})
</script>

<style>
.icon-svg {
  display: inline-block;
  width: 1em;
  height: 1em;
  fill: currentColor;
  vertical-align: -0.15em;
  overflow: hidden;
}
</style>
