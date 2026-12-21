import { ref, reactive } from 'vue'
import { defineStore } from 'pinia'
import { getSidebarStatus, setSidebarStatus } from '@/utils/cookies'

export enum DeviceType {
  Mobile,
  Desktop,
}

interface SidebarState {
  opened: boolean
  withoutAnimation: boolean
}

export const useAppStore = defineStore('app', () => {
  const sidebar = reactive<SidebarState>({
    opened: getSidebarStatus() !== 'closed',
    withoutAnimation: false
  })
  const device = ref<DeviceType>(DeviceType.Desktop)

  function toggleSidebar(withoutAnimation: boolean) {
    sidebar.opened = !sidebar.opened
    sidebar.withoutAnimation = withoutAnimation
    setSidebarStatus(sidebar.opened ? 'opened' : 'closed')
  }

  function closeSidebar(withoutAnimation: boolean) {
    sidebar.opened = false
    sidebar.withoutAnimation = withoutAnimation
    setSidebarStatus('closed')
  }

  function toggleDevice(d: DeviceType) {
    device.value = d
  }

  return { sidebar, device, toggleSidebar, closeSidebar, toggleDevice }
})
