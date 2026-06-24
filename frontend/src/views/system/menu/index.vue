<template>
  <div class="page-container">
    <div class="page-header">
      <h3>菜单管理</h3>
      <el-button type="primary" @click="showDialog()">新增菜单</el-button>
    </div>

    <el-table :data="menuTree" row-key="id" default-expand-all stripe>
      <el-table-column prop="name" label="菜单名称" width="180" />
      <el-table-column prop="icon" label="图标" width="80">
        <template #default="{ row }">
          <el-icon v-if="row.icon"><component :is="row.icon" /></el-icon>
        </template>
      </el-table-column>
      <el-table-column prop="path" label="路径" />
      <el-table-column prop="component" label="组件" />
      <el-table-column prop="sort" label="排序" width="70" />
      <el-table-column prop="type" label="类型" width="80">
        <template #default="{ row }">
          <el-tag size="small" :type="['warning', 'success', 'info'][row.type]">
            {{ ['目录', '菜单', '按钮'][row.type] }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column label="操作" width="160" fixed="right">
        <template #default="{ row }">
          <el-button link type="primary" @click="showDialog(row)">编辑</el-button>
          <el-popconfirm title="确定删除？" @confirm="handleDelete(row.id)">
            <template #reference>
              <el-button link type="danger">删除</el-button>
            </template>
          </el-popconfirm>
        </template>
      </el-table-column>
    </el-table>

    <el-dialog v-model="dialogVisible" :title="editingMenu ? '编辑菜单' : '新增菜单'" width="520px">
      <el-form :model="formData" label-width="80px">
        <el-form-item label="上级菜单">
          <el-tree-select
            v-model="formData.parentId"
            :data="menuTree"
            :props="{ label: 'name', value: 'id', children: 'children' }"
            check-strictly
            clearable
            placeholder="无（顶级）"
          />
        </el-form-item>
        <el-form-item label="类型">
          <el-radio-group v-model="formData.type">
            <el-radio :value="0">目录</el-radio>
            <el-radio :value="1">菜单</el-radio>
            <el-radio :value="2">按钮</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="名称">
          <el-input v-model="formData.name" />
        </el-form-item>
        <el-form-item v-if="formData.type !== 2" label="路径">
          <el-input v-model="formData.path" />
        </el-form-item>
        <el-form-item v-if="formData.type === 1" label="组件">
          <el-input v-model="formData.component" />
        </el-form-item>
        <el-form-item label="图标">
          <el-input v-model="formData.icon" />
        </el-form-item>
        <el-form-item label="排序">
          <el-input-number v-model="formData.sort" :min="0" />
        </el-form-item>
        <el-form-item v-if="formData.type === 2" label="权限标识">
          <el-input v-model="formData.perm" placeholder="如 user:list" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handleSubmit">确定</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import { getMenuTree, createMenu, updateMenu, deleteMenu } from '@/api/menu'

const menuTree = ref<any[]>([])
const dialogVisible = ref(false)
const editingMenu = ref<any>(null)
const formData = reactive({
  parentId: 0, name: '', path: '', component: '',
  icon: '', sort: 0, type: 1, perm: '', visible: 1
})

onMounted(loadData)

async function loadData() {
  const res: any = await getMenuTree()
  menuTree.value = res.data
}

function showDialog(menu?: any) {
  editingMenu.value = menu || null
  if (menu) {
    Object.assign(formData, menu)
  } else {
    Object.assign(formData, { parentId: 0, name: '', path: '', component: '', icon: '', sort: 0, type: 1, perm: '', visible: 1 })
  }
  dialogVisible.value = true
}

async function handleSubmit() {
  if (editingMenu.value) {
    await updateMenu(editingMenu.value.id, formData)
    ElMessage.success('更新成功')
  } else {
    await createMenu(formData)
    ElMessage.success('创建成功')
  }
  dialogVisible.value = false
  loadData()
}

async function handleDelete(id: number) {
  await deleteMenu(id)
  ElMessage.success('删除成功')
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
.page-header h3 { font-size: 20px; font-weight: 600; color: var(--text-primary); }
</style>
