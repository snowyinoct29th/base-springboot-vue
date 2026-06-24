<template>
  <div class="page-container">
    <div class="page-header">
      <h3>个人中心</h3>
    </div>

    <div class="profile-grid">
      <!-- 头像区域 -->
      <div class="avatar-card">
        <el-avatar :size="80" :src="userStore.userInfo?.avatar || undefined">
          {{ userStore.userInfo?.nickname?.charAt(0) }}
        </el-avatar>
        <h4>{{ userStore.userInfo?.nickname }}</h4>
        <p>@{{ userStore.userInfo?.username }}</p>
        <el-upload
          action="/api/file/upload"
          :headers="{ Authorization: `Bearer ${getToken()}` }"
          :show-file-list="false"
          :on-success="handleAvatarSuccess"
          accept="image/*"
        >
          <el-button size="small">更换头像</el-button>
        </el-upload>
      </div>

      <!-- 基本信息 -->
      <div class="info-card">
        <h4>基本信息</h4>
        <el-form :model="infoForm" label-width="80px">
          <el-form-item label="昵称">
            <el-input v-model="infoForm.nickname" />
          </el-form-item>
          <el-form-item label="邮箱">
            <el-input v-model="infoForm.email" />
          </el-form-item>
          <el-form-item label="手机号">
            <el-input v-model="infoForm.phone" />
          </el-form-item>
          <el-form-item>
            <el-button type="primary" @click="saveInfo">保存</el-button>
          </el-form-item>
        </el-form>
      </div>

      <!-- 修改密码 -->
      <div class="info-card">
        <h4>修改密码</h4>
        <el-form :model="pwdForm" label-width="80px">
          <el-form-item label="原密码">
            <el-input v-model="pwdForm.oldPassword" type="password" show-password />
          </el-form-item>
          <el-form-item label="新密码">
            <el-input v-model="pwdForm.newPassword" type="password" show-password />
          </el-form-item>
          <el-form-item>
            <el-button type="primary" @click="savePwd">修改密码</el-button>
          </el-form-item>
        </el-form>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { reactive, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import { useUserStore } from '@/store/user'
import { updateUser, changePassword } from '@/api/user'
import { getToken } from '@/utils/auth'

const userStore = useUserStore()

const infoForm = reactive({ nickname: '', email: '', phone: '' })
const pwdForm = reactive({ oldPassword: '', newPassword: '' })

onMounted(() => {
  if (userStore.userInfo) {
    infoForm.nickname = userStore.userInfo.nickname || ''
  }
})

async function saveInfo() {
  await updateUser(userStore.userInfo!.id, infoForm)
  ElMessage.success('保存成功')
  await userStore.fetchUserInfo()
}

async function savePwd() {
  if (!pwdForm.oldPassword || !pwdForm.newPassword) {
    ElMessage.warning('请填写完整')
    return
  }
  await changePassword(pwdForm)
  ElMessage.success('密码修改成功，请重新登录')
  pwdForm.oldPassword = ''
  pwdForm.newPassword = ''
}

function handleAvatarSuccess(response: any) {
  if (response.code === 200) {
    updateUser(userStore.userInfo!.id, { avatar: response.data })
    userStore.fetchUserInfo()
    ElMessage.success('头像更新成功')
  }
}
</script>

<style scoped>
.page-container { padding: 4px; }
.page-header h3 { font-size: 20px; font-weight: 600; margin-bottom: 20px; color: var(--text-primary); }

.profile-grid {
  display: grid;
  grid-template-columns: 240px 1fr 1fr;
  gap: 20px;
}

.avatar-card, .info-card {
  background: var(--bg-card);
  border: 1px solid var(--border-color);
  border-radius: var(--radius-lg);
  padding: 24px;
}

.avatar-card {
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 12px;
}

.avatar-card h4 {
  font-size: 16px;
  color: var(--text-primary);
  margin-top: 8px;
}

.avatar-card p {
  color: var(--text-secondary);
  font-size: 13px;
}

.info-card h4 {
  font-size: 15px;
  font-weight: 600;
  color: var(--text-primary);
  margin-bottom: 20px;
  padding-bottom: 12px;
  border-bottom: 1px solid var(--border-color);
}
</style>
