<template>
  <div class="page-container">
    <div class="page-header">
      <h3>用户管理</h3>
    </div>

    <!-- 搜索栏 -->
    <div class="search-bar">
      <el-input
        v-model="keyword"
        placeholder="搜索用户名/昵称"
        prefix-icon="Search"
        clearable
        style="width: 240px"
        @keyup.enter="loadData"
      />
      <el-button type="primary" @click="showDialog()">新增用户</el-button>
    </div>

    <!-- 表格 -->
    <el-table :data="tableData" stripe style="width: 100%">
      <el-table-column prop="id" label="ID" width="70" />
      <el-table-column prop="username" label="用户名" width="120" />
      <el-table-column prop="nickname" label="昵称" width="120" />
      <el-table-column prop="email" label="邮箱" />
      <el-table-column prop="phone" label="手机号" width="130" />
      <el-table-column prop="status" label="状态" width="80">
        <template #default="{ row }">
          <el-tag :type="row.status === 1 ? 'success' : 'danger'" size="small">
            {{ row.status === 1 ? '正常' : '禁用' }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column prop="createTime" label="创建时间" width="170" />
      <el-table-column label="操作" width="200" fixed="right">
        <template #default="{ row }">
          <el-button link type="primary" @click="showDialog(row)">编辑</el-button>
          <el-button link type="primary" @click="handleAssignRole(row)">分配角色</el-button>
          <el-popconfirm title="确定删除？" @confirm="handleDelete(row.id)">
            <template #reference>
              <el-button link type="danger">删除</el-button>
            </template>
          </el-popconfirm>
        </template>
      </el-table-column>
    </el-table>

    <!-- 分页 -->
    <div class="pagination">
      <el-pagination
        v-model:current-page="page"
        v-model:page-size="size"
        :total="total"
        layout="total, prev, pager, next"
        @current-change="loadData"
      />
    </div>

    <!-- 新增/编辑弹窗 -->
    <el-dialog v-model="dialogVisible" :title="editingUser ? '编辑用户' : '新增用户'" width="480px">
      <el-form :model="formData" label-width="80px">
        <el-form-item label="用户名">
          <el-input v-model="formData.username" :disabled="!!editingUser" />
        </el-form-item>
        <el-form-item label="昵称">
          <el-input v-model="formData.nickname" />
        </el-form-item>
        <el-form-item label="邮箱">
          <el-input v-model="formData.email" />
        </el-form-item>
        <el-form-item label="手机号">
          <el-input v-model="formData.phone" />
        </el-form-item>
        <el-form-item label="状态">
          <el-switch v-model="formData.status" :active-value="1" :inactive-value="0" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handleSubmit">确定</el-button>
      </template>
    </el-dialog>

    <!-- 分配角色弹窗 -->
    <el-dialog v-model="roleDialogVisible" title="分配角色" width="400px">
      <el-checkbox-group v-model="selectedRoleIds">
        <el-checkbox v-for="role in allRoles" :key="role.id" :value="role.id">
          {{ role.name }}
        </el-checkbox>
      </el-checkbox-group>
      <template #footer>
        <el-button @click="roleDialogVisible = false">取消</el-button>
        <el-button type="primary" @click="submitRoles">确定</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import { getUserList, createUser, updateUser, deleteUser } from '@/api/user'
import { getAllRoles, assignRoles } from '@/api/role'

const keyword = ref('')
const page = ref(1)
const size = ref(20)
const total = ref(0)
const tableData = ref<any[]>([])
const dialogVisible = ref(false)
const editingUser = ref<any>(null)
const formData = reactive({ username: '', nickname: '', email: '', phone: '', status: 1 })

const roleDialogVisible = ref(false)
const allRoles = ref<any[]>([])
const selectedRoleIds = ref<number[]>([])
const currentUserId = ref<number>(0)

onMounted(() => {
  loadData()
  loadRoles()
})

async function loadData() {
  const res: any = await getUserList({ page: page.value, size: size.value, keyword: keyword.value })
  tableData.value = res.data.records
  total.value = res.data.total
}

async function loadRoles() {
  const res: any = await getAllRoles()
  allRoles.value = res.data
}

function showDialog(user?: any) {
  editingUser.value = user || null
  if (user) {
    Object.assign(formData, user)
  } else {
    Object.assign(formData, { username: '', nickname: '', email: '', phone: '', status: 1 })
  }
  dialogVisible.value = true
}

async function handleSubmit() {
  if (editingUser.value) {
    await updateUser(editingUser.value.id, formData)
    ElMessage.success('更新成功')
  } else {
    await createUser(formData)
    ElMessage.success('创建成功，默认密码 123456')
  }
  dialogVisible.value = false
  loadData()
}

async function handleDelete(id: number) {
  await deleteUser(id)
  ElMessage.success('删除成功')
  loadData()
}

function handleAssignRole(user: any) {
  currentUserId.value = user.id
  selectedRoleIds.value = []
  roleDialogVisible.value = true
}

async function submitRoles() {
  await assignRoles(currentUserId.value, selectedRoleIds.value)
  ElMessage.success('角色分配成功')
  roleDialogVisible.value = false
}
</script>

<style scoped>
.page-container {
  padding: 4px;
}
.page-header h3 {
  font-size: 20px;
  font-weight: 600;
  margin-bottom: 20px;
  color: var(--text-primary);
}
.search-bar {
  display: flex;
  gap: 12px;
  margin-bottom: 16px;
}
.pagination {
  margin-top: 16px;
  display: flex;
  justify-content: flex-end;
}
</style>
