<template>
  <div class="login-page">
    <div class="login-card">
      <div class="card-header">
        <span class="logo-icon">◆</span>
        <h2>管理系统</h2>
        <p>请输入账号密码登录</p>
      </div>
      <el-form ref="formRef" :model="form" :rules="rules" @submit.prevent="handleLogin">
        <el-form-item prop="username">
          <el-input
            v-model="form.username"
            placeholder="用户名"
            prefix-icon="User"
            size="large"
          />
        </el-form-item>
        <el-form-item prop="password">
          <el-input
            v-model="form.password"
            type="password"
            placeholder="密码"
            prefix-icon="Lock"
            size="large"
            show-password
            @keyup.enter="handleLogin"
          />
        </el-form-item>
        <el-form-item>
          <div class="remember-row">
            <el-checkbox v-model="remember">记住密码</el-checkbox>
          </div>
        </el-form-item>
        <el-button
          type="primary"
          size="large"
          :loading="loading"
          class="login-btn"
          @click="handleLogin"
        >
          登 录
        </el-button>
      </el-form>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import type { FormInstance } from 'element-plus'
import { login } from '@/api/auth'
import { setToken } from '@/utils/auth'

const router = useRouter()
const formRef = ref<FormInstance>()
const loading = ref(false)
const remember = ref(false)

const form = reactive({
  username: '',
  password: ''
})

const rules = {
  username: [{ required: true, message: '请输入用户名', trigger: 'blur' }],
  password: [{ required: true, message: '请输入密码', trigger: 'blur' }]
}

onMounted(() => {
  const saved = localStorage.getItem('remember_user')
  if (saved) {
    const data = JSON.parse(saved)
    form.username = data.username
    form.password = data.password
    remember.value = true
  }
})

async function handleLogin() {
  const valid = await formRef.value?.validate().catch(() => false)
  if (!valid) return

  loading.value = true
  try {
    const res: any = await login(form)
    setToken(res.data.token)
    if (remember.value) {
      localStorage.setItem('remember_user', JSON.stringify(form))
    } else {
      localStorage.removeItem('remember_user')
    }
    router.push('/dashboard')
  } finally {
    loading.value = false
  }
}
</script>

<style scoped>
.login-page {
  height: 100vh;
  display: flex;
  align-items: center;
  justify-content: center;
  background: linear-gradient(135deg, #0f1117 0%, #1a1d26 50%, #0f1117 100%);
  position: relative;
  overflow: hidden;
}

/* 背景光晕效果 */
.login-page::before {
  content: '';
  position: absolute;
  top: -50%;
  left: -50%;
  width: 200%;
  height: 200%;
  background: radial-gradient(circle at 30% 40%, rgba(212, 168, 83, 0.05) 0%, transparent 50%),
              radial-gradient(circle at 70% 60%, rgba(212, 168, 83, 0.03) 0%, transparent 50%);
  animation: glow 10s ease-in-out infinite alternate;
}

@keyframes glow {
  from { transform: rotate(0deg); }
  to { transform: rotate(3deg); }
}

.login-card {
  position: relative;
  width: 400px;
  padding: 48px 40px;
  background: var(--bg-secondary);
  border: 1px solid var(--border-color);
  border-radius: var(--radius-lg);
  box-shadow: 0 20px 60px rgba(0, 0, 0, 0.5), 0 0 40px rgba(212, 168, 83, 0.05);
}

.card-header {
  text-align: center;
  margin-bottom: 36px;
}

.card-header .logo-icon {
  font-size: 32px;
  color: var(--gold-primary);
}

.card-header h2 {
  margin: 12px 0 8px;
  font-size: 24px;
  font-weight: 700;
  color: var(--text-primary);
}

.card-header p {
  font-size: 14px;
  color: var(--text-secondary);
}

.remember-row {
  display: flex;
  justify-content: space-between;
  width: 100%;
}

.login-btn {
  width: 100%;
  height: 44px;
  font-size: 16px;
  border-radius: var(--radius);
}

:deep(.el-form-item) {
  margin-bottom: 24px;
}

:deep(.el-checkbox__label) {
  color: var(--text-secondary);
}
</style>
