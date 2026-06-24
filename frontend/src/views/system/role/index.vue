<template>
  <div class="page-container">
    <div class="page-header">
      <h3>角色管理</h3>
      <el-button type="primary" @click="showDialog()">新增角色</el-button>
    </div>

    <el-table :data="tableData" stripe>
      <el-table-column prop="id" label="ID" width="70" />
      <el-table-column prop="name" label="角色名称" width="150" />
      <el-table-column prop="code" label="角色标识" width="120" />
      <el-table-column prop="remark" label="备注" />
      <el-table-column label="操作" width="240" fixed="right">
        <template #default="{ row }">
          <el-button link type="primary" @click="showDialog(row)">编辑</el-button>
          <el-button link type="primary" @click="showPermDialog(row)">分配权限</el-button>
          <el-popconfirm title="确定删除？" @confirm="handleDelete(row.id)">
            <template #reference>
              <el-button link type="danger">删除</el-button>
            </template>
          </el-popconfirm>
        </template>
      </el-table-column>
    </el-table>

    <!-- 新增/编辑弹窗 -->
    <el-dialog v-model="dialogVisible" :title="editingRole ? '编辑角色' : '新增角色'" width="450px">
      <el-form :model="formData" label-width="80px">
        <el-form-item label="角色名称">
          <el-input v-model="formData.name" />
        </el-form-item>
        <el-form-item label="角色标识">
          <el-input v-model="formData.code" />
        </el-form-item>
        <el-form-item label="备注">
          <el-input v-model="formData.remark" type="textarea" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handleSubmit">确定</el-button>
      </template>
    </el-dialog>

    <!-- 分配权限弹窗（菜单树） -->
    <el-dialog v-model="permDialogVisible" title="分配菜单权限" width="450px">
      <el-tree
        ref="treeRef"
        :data="menuTree"
        :props="{ label: 'name', children: 'children' }"
        show-checkbox
        node-key="id"
        :default-checked-keys="checkedMenuIds"
      />
      <template #footer>
        <el-button @click="permDialogVisible = false">取消</el-button>
        <el-button type="primary" @click="submitPerms">确定</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import type { ElTree } from 'element-plus'
import { getRoleList, createRole, updateRole, deleteRole, assignMenus } from '@/api/role'
import { getMenuTree } from '@/api/menu'

const tableData = ref<any[]>([])
const dialogVisible = ref(false)
const editingRole = ref<any>(null)
const formData = reactive({ name: '', code: '', remark: '' })

const permDialogVisible = ref(false)
const menuTree = ref<any[]>([])
const checkedMenuIds = ref<number[]>([])
const currentRoleId = ref<number>(0)
const treeRef = ref<InstanceType<typeof ElTree>>()

onMounted(loadData)

async function loadData() {
  const res: any = await getRoleList({ page: 1, size: 100 })
  tableData.value = res.data.records
}

function showDialog(role?: any) {
  editingRole.value = role || null
  if (role) {
    Object.assign(formData, role)
  } else {
    Object.assign(formData, { name: '', code: '', remark: '' })
  }
  dialogVisible.value = true
}

async function handleSubmit() {
  if (editingRole.value) {
    await updateRole(editingRole.value.id, formData)
    ElMessage.success('更新成功')
  } else {
    await createRole(formData)
    ElMessage.success('创建成功')
  }
  dialogVisible.value = false
  loadData()
}

async function handleDelete(id: number) {
  await deleteRole(id)
  ElMessage.success('删除成功')
  loadData()
}

async function showPermDialog(role: any) {
  currentRoleId.value = role.id
  checkedMenuIds.value = role.menuIds || []
  const res: any = await getMenuTree()
  menuTree.value = res.data
  permDialogVisible.value = true
}

async function submitPerms() {
  const checked = treeRef.value?.getCheckedKeys(false) as number[]
  const halfChecked = treeRef.value?.getHalfCheckedKeys() as number[]
  await assignMenus(currentRoleId.value, [...checked, ...halfChecked])
  ElMessage.success('权限分配成功')
  permDialogVisible.value = false
  loadData()
}
</script>

<style scoped>
.page-container { padding: 4px; }
.page-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
}
.page-header h3 {
  font-size: 20px;
  font-weight: 600;
  color: var(--text-primary);
}
</style>
