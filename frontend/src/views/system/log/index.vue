<template>
  <div class="page-container">
    <div class="page-header">
      <h3>操作日志</h3>
    </div>

    <div class="search-bar">
      <el-input
        v-model="moduleFilter"
        placeholder="按模块筛选"
        clearable
        style="width: 200px"
        @keyup.enter="loadData"
      />
      <el-button type="primary" @click="loadData">查询</el-button>
    </div>

    <el-table :data="tableData" stripe>
      <el-table-column prop="id" label="ID" width="70" />
      <el-table-column prop="module" label="模块" width="100" />
      <el-table-column prop="action" label="操作" width="120" />
      <el-table-column prop="method" label="方法" />
      <el-table-column prop="ip" label="IP" width="130" />
      <el-table-column prop="costTime" label="耗时(ms)" width="90" />
      <el-table-column prop="status" label="状态" width="80">
        <template #default="{ row }">
          <el-tag :type="row.status === 1 ? 'success' : 'danger'" size="small">
            {{ row.status === 1 ? '成功' : '失败' }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column prop="createTime" label="时间" width="170" />
    </el-table>

    <div class="pagination">
      <el-pagination
        v-model:current-page="page"
        :total="total"
        layout="total, prev, pager, next"
        @current-change="loadData"
      />
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue'
import { getLogList } from '@/api/log'

const moduleFilter = ref('')
const page = ref(1)
const total = ref(0)
const tableData = ref<any[]>([])

onMounted(loadData)

async function loadData() {
  const res: any = await getLogList({ page: page.value, size: 20, module: moduleFilter.value || undefined })
  tableData.value = res.data.records
  total.value = res.data.total
}
</script>

<style scoped>
.page-container { padding: 4px; }
.page-header h3 { font-size: 20px; font-weight: 600; margin-bottom: 20px; color: var(--text-primary); }
.search-bar { display: flex; gap: 12px; margin-bottom: 16px; }
.pagination { margin-top: 16px; display: flex; justify-content: flex-end; }
</style>
