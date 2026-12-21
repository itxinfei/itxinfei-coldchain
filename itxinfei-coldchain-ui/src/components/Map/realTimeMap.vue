<template>
  <div>
    <baidu-map class="map" center="北京" :scroll-wheel-zoom="true" :zoom="7">
      <div v-if="mapData.length">
        <bm-marker
          v-for="(item, index) in mapData"
          :key="index"
          :clicking="true"
          :position="item.markerPoint"
          :dragging="false"
          @click="infoWindowOpen(item)"
        >
          <bm-info-window
            :show="item.infoWindowShowFlag"
            @close="infoWindowClose(item)"
            @open="infoWindowOpen(item)"
          >
            <div class="info">
              <div class="itemList">
                <div><span>仓库名称：</span>{{ item.housename }}</div>
                <div><span>企业全称：</span>{{ item.companyname }}</div>
              </div>
              <div class="itemList">
                <div><span>质管人员：</span>{{ item.principalname }}</div>
                <div><span>质管电话：</span>{{ item.principaltel }}</div>
              </div>
              <div class="link">
                <router-link :to="{ path: '/monitoring/storehouse', query: { id: item.companyid } }">仓库实时监控</router-link>
              </div>
            </div>
          </bm-info-window>
        </bm-marker>
      </div>
    </baidu-map>
  </div>
</template>

<script setup lang="ts">
import { ref, watch } from 'vue'

interface MarkerItem {
  id: number
  companyid: string
  housename: string
  companyname: string
  principalname: string
  principaltel: string
  markerPoint: [number, number]
  infoWindowShowFlag: boolean
}

const props = withDefaults(defineProps<{
  data?: MarkerItem[]
}>(), {
  data: () => []
})

const mapData = ref<MarkerItem[]>([])

function syncData() {
  mapData.value = (props.data || []).map((n) => ({
    ...n,
    infoWindowShowFlag: false
  }))
}

syncData()

watch(() => props.data, syncData, { deep: true })

function infoWindowClose(position: MarkerItem) {
  mapData.value.forEach((n) => {
    if (position.id === n.id) {
      n.infoWindowShowFlag = false
    }
  })
}

function infoWindowOpen(position: MarkerItem) {
  mapData.value.forEach((n) => {
    n.infoWindowShowFlag = position.id === n.id
  })
}
</script>

<style lang="scss" scoped>
.map {
  width: 100%;
  height: 700px;
}
.info {
  font-size: 14px;
  width: 400px;
  line-height: 30px;
  .itemList {
    display: flex;
    div {
      margin: 0 5px;
      flex: 1;
    }
  }
  .link a {
    color: #186bd0;
    text-decoration: underline;
  }
}
</style>
