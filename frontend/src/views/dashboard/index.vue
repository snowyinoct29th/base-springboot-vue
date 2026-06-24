<template>
  <div class="dashboard">
    <!-- 统计卡片 -->
    <div class="stat-cards">
      <div class="stat-card main">
        <div class="stat-icon"><el-icon><User /></el-icon></div>
        <div class="stat-body">
          <span class="stat-value">1,286</span>
          <span class="stat-label">总用户数</span>
        </div>
      </div>
      <div class="stat-card">
        <div class="stat-icon blue"><el-icon><Document /></el-icon></div>
        <div class="stat-body">
          <span class="stat-value">368</span>
          <span class="stat-label">今日访问</span>
        </div>
      </div>
      <div class="stat-card">
        <div class="stat-icon green"><el-icon><DataLine /></el-icon></div>
        <div class="stat-body">
          <span class="stat-value">52</span>
          <span class="stat-label">新增用户</span>
        </div>
      </div>
      <div class="stat-card">
        <div class="stat-icon orange"><el-icon><Warning /></el-icon></div>
        <div class="stat-body">
          <span class="stat-value">3</span>
          <span class="stat-label">待处理</span>
        </div>
      </div>
    </div>

    <!-- 图表区域 -->
    <div class="chart-row">
      <div class="chart-card large">
        <h4>近7天访问趋势</h4>
        <div ref="lineChartRef" class="chart-area"></div>
      </div>
      <div class="chart-card">
        <h4>用户来源</h4>
        <div ref="pieChartRef" class="chart-area"></div>
      </div>
    </div>

    <div class="chart-row">
      <div class="chart-card full">
        <h4>月度数据统计</h4>
        <div ref="barChartRef" class="chart-area"></div>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted, onUnmounted } from 'vue'
import * as echarts from 'echarts'

const lineChartRef = ref<HTMLElement>()
const pieChartRef = ref<HTMLElement>()
const barChartRef = ref<HTMLElement>()

let lineChart: echarts.ECharts
let pieChart: echarts.ECharts
let barChart: echarts.ECharts

const goldColor = '#d4a853'
const goldLight = '#e8c97a'
const textMuted = '#8b8fa3'
const bgCard = '#1e2130'

onMounted(() => {
  initLineChart()
  initPieChart()
  initBarChart()
  window.addEventListener('resize', handleResize)
})

onUnmounted(() => {
  window.removeEventListener('resize', handleResize)
  lineChart?.dispose()
  pieChart?.dispose()
  barChart?.dispose()
})

function handleResize() {
  lineChart?.resize()
  pieChart?.resize()
  barChart?.resize()
}

function initLineChart() {
  if (!lineChartRef.value) return
  lineChart = echarts.init(lineChartRef.value)
  lineChart.setOption({
    grid: { top: 20, right: 20, bottom: 30, left: 50 },
    xAxis: {
      type: 'category',
      data: ['周一', '周二', '周三', '周四', '周五', '周六', '周日'],
      axisLine: { lineStyle: { color: '#2e3142' } },
      axisLabel: { color: textMuted }
    },
    yAxis: {
      type: 'value',
      splitLine: { lineStyle: { color: '#2e3142' } },
      axisLabel: { color: textMuted }
    },
    series: [{
      data: [320, 432, 401, 534, 490, 530, 620],
      type: 'line',
      smooth: true,
      lineStyle: { color: goldColor, width: 3 },
      itemStyle: { color: goldColor },
      areaStyle: {
        color: new echarts.graphic.LinearGradient(0, 0, 0, 1, [
          { offset: 0, color: 'rgba(212, 168, 83, 0.3)' },
          { offset: 1, color: 'rgba(212, 168, 83, 0)' }
        ])
      }
    }]
  })
}

function initPieChart() {
  if (!pieChartRef.value) return
  pieChart = echarts.init(pieChartRef.value)
  pieChart.setOption({
    series: [{
      type: 'pie',
      radius: ['40%', '70%'],
      data: [
        { value: 45, name: '直接访问', itemStyle: { color: goldColor } },
        { value: 25, name: '搜索引擎', itemStyle: { color: '#6366f1' } },
        { value: 20, name: '外部链接', itemStyle: { color: '#52c41a' } },
        { value: 10, name: '其他', itemStyle: { color: '#8b8fa3' } }
      ],
      label: { color: textMuted, fontSize: 12 }
    }]
  })
}

function initBarChart() {
  if (!barChartRef.value) return
  barChart = echarts.init(barChartRef.value)
  barChart.setOption({
    grid: { top: 20, right: 20, bottom: 30, left: 50 },
    xAxis: {
      type: 'category',
      data: ['1月', '2月', '3月', '4月', '5月', '6月'],
      axisLine: { lineStyle: { color: '#2e3142' } },
      axisLabel: { color: textMuted }
    },
    yAxis: {
      type: 'value',
      splitLine: { lineStyle: { color: '#2e3142' } },
      axisLabel: { color: textMuted }
    },
    series: [
      {
        name: '新增用户',
        type: 'bar',
        data: [120, 200, 150, 180, 210, 250],
        itemStyle: { color: goldColor, borderRadius: [4, 4, 0, 0] }
      },
      {
        name: '活跃用户',
        type: 'bar',
        data: [80, 150, 120, 140, 160, 190],
        itemStyle: { color: 'rgba(212, 168, 83, 0.4)', borderRadius: [4, 4, 0, 0] }
      }
    ]
  })
}
</script>

<style scoped>
.dashboard {
  display: flex;
  flex-direction: column;
  gap: 20px;
}

.stat-cards {
  display: grid;
  grid-template-columns: 1.2fr 1fr 1fr 1fr;
  gap: 16px;
}

.stat-card {
  background: var(--bg-card);
  border: 1px solid var(--border-color);
  border-radius: var(--radius-lg);
  padding: 24px;
  display: flex;
  align-items: center;
  gap: 16px;
  transition: border-color 0.2s;
}

.stat-card:hover {
  border-color: var(--gold-dark);
}

.stat-card.main {
  border-color: var(--gold-primary);
  box-shadow: 0 0 20px var(--gold-glow);
}

.stat-icon {
  width: 48px;
  height: 48px;
  border-radius: 12px;
  background: var(--gold-glow);
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 22px;
  color: var(--gold-primary);
}

.stat-icon.blue { background: rgba(99, 102, 241, 0.15); color: #6366f1; }
.stat-icon.green { background: rgba(82, 196, 26, 0.15); color: #52c41a; }
.stat-icon.orange { background: rgba(250, 173, 20, 0.15); color: #faad14; }

.stat-body {
  display: flex;
  flex-direction: column;
}

.stat-value {
  font-size: 28px;
  font-weight: 700;
  color: var(--text-primary);
  line-height: 1.2;
}

.stat-card.main .stat-value {
  color: var(--gold-primary);
}

.stat-label {
  font-size: 13px;
  color: var(--text-secondary);
  margin-top: 4px;
}

.chart-row {
  display: grid;
  grid-template-columns: 2fr 1fr;
  gap: 16px;
}

.chart-row:last-child {
  grid-template-columns: 1fr;
}

.chart-card {
  background: var(--bg-card);
  border: 1px solid var(--border-color);
  border-radius: var(--radius-lg);
  padding: 20px;
}

.chart-card h4 {
  font-size: 14px;
  font-weight: 600;
  color: var(--text-secondary);
  margin-bottom: 12px;
}

.chart-area {
  height: 260px;
}

.chart-card.full .chart-area {
  height: 220px;
}
</style>
