<template>
  <div>
    <baidu-map class="map" center="北京" :scroll-wheel-zoom="true" :zoom="10">
      <div v-if="data">
        <bm-circle
          v-for="(item, index) in data"
          :key="index"
          :center="item.markerPoint"
          fill-color="blue"
          :fill-opacity="0.3"
          :radius="1000"
          stroke-color="blue"
          :stroke-opacity="0.1"
          :stroke-weight="1"
        />
      </div>
    </baidu-map>
  </div>
</template>

<script setup lang="ts">
withDefaults(defineProps<{
  data?: string
}>(), {
  data: ''
})
</script>

<style lang="scss" scoped>
.map {
  width: 100%;
  height: 300px;
}
</style>
