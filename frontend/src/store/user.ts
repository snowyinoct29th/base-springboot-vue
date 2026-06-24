import { defineStore } from 'pinia'
import { ref } from 'vue'
import { getUserInfo, getUserMenus } from '@/api/auth'
import { getToken, removeToken } from '@/utils/auth'

interface UserInfo {
  id: number
  username: string
  nickname: string
  avatar: string
}

interface MenuItem {
  id: number
  parentId: number
  name: string
  path: string
  component: string
  icon: string
  type: number
  children?: MenuItem[]
}

export const useUserStore = defineStore('user', () => {
  const userInfo = ref<UserInfo | null>(null)
  const menus = ref<MenuItem[]>([])
  const token = ref(getToken())

  async function fetchUserInfo() {
    const res: any = await getUserInfo()
    userInfo.value = res.data
  }

  async function fetchMenus() {
    const res: any = await getUserMenus()
    menus.value = res.data
  }

  function logout() {
    userInfo.value = null
    menus.value = []
    token.value = null
    removeToken()
  }

  return { userInfo, menus, token, fetchUserInfo, fetchMenus, logout }
})
