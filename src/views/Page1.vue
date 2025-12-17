<template>
  <div class="charts-container">
    <div ref="barChart" class="chart-item"></div>
  </div>
</template>

<script>
import { onMounted, onBeforeUnmount, ref } from 'vue';
import * as echarts from 'echarts';
import { useCounterStore } from '@/stores/counter'
const channel = useCounterStore();

export default {
  setup() {
    const barChart = ref(null);
    let barInstance = null;

    const initChart = () => {
      // 创建柱状图实例
      barInstance = echarts.init(barChart.value);
      
      // 柱状图配置
      barInstance.setOption({
        title: { 
          text: '高端蛋糕销售管理平台数据统计', 
          left: 'center', 
          textStyle: { 
            color: '#8B4513',
            fontWeight: '600',
            fontSize: 20
          },
          subtext: '实时更新蛋糕销售运营数据',
          subtextStyle: {
            color: '#A1887F',
            fontSize: 14
          }
        },
        tooltip: { 
          trigger: 'axis',
          formatter: '{b}: {c}数量',
          backgroundColor: 'rgba(255,255,255,0.98)',
          borderColor: '#f0e6df',
          textStyle: { color: '#5D4037' },
          borderRadius: 8,
          padding: 12,
          borderWidth: 1
        },
        xAxis: {
          type: 'category',
          data: ['管理员数', '用户数', '投诉数量', '订单数量', '商品数量','轮播图量'],
          axisLine: {
            lineStyle: {
              color: '#e8d5c4'
            }
          },
          axisLabel: {
            color: '#8B4513',
            fontWeight: 500,
            fontSize: 12
          }
        },
        yAxis: {
          type: 'value',
          axisLine: {
            lineStyle: {
              color: '#e8d5c4'
            }
          },
          axisLabel: {
            color: '#8B4513',
            fontWeight: 500
          },
          splitLine: {
            lineStyle: {
              color: '#f8f4f0',
              type: 'solid'
            }
          }
        },
        series: [{
          name: '数量',
          type: 'bar',
          data: [channel.admins.length, channel.users.length, channel.complaints.length, channel.ordersList.length, channel.productsList.length,channel.ads.length],
          itemStyle: {
            color: new echarts.graphic.LinearGradient(0, 0, 0, 1, [
              { offset: 0, color: '#D4A574' },
              { offset: 1, color: '#8B4513' }
            ]),
            borderRadius: [6, 6, 0, 0],
            shadowColor: 'rgba(139, 69, 19, 0.15)',
            shadowBlur: 8,
            shadowOffsetY: 2
          },
          barWidth: '45%',
          label: {
            show: true,
            position: 'top',
            color: '#5D4037',
            fontWeight: '600',
            fontSize: 12
          },
          emphasis: {
            itemStyle: {
              shadowColor: 'rgba(139, 69, 19, 0.3)',
              shadowBlur: 12,
              shadowOffsetY: 4
            }
          }
        }],
        grid: {
          left: '5%',
          right: '5%',
          bottom: '8%',
          top: '18%',
          containLabel: true
        }
      });
    };

    const handleResize = () => {
      if (barInstance) barInstance.resize();
    };

    onMounted(() => {
      initChart();
      window.addEventListener('resize', handleResize);
    });

    onBeforeUnmount(() => {
      window.removeEventListener('resize', handleResize);
      if (barInstance) barInstance.dispose();
    });

    return { barChart };
  }
}
</script>

<style scoped>
.charts-container {
  display: flex;
  justify-content: center;
  align-items: center;
  width: 100%;
  height: 100vh;
  padding: 20px;
  box-sizing: border-box;
  background: linear-gradient(135deg, #fdf6f0 0%, #f8f4f0 100%);
  font-family: 'Inter', 'SF Pro Display', -apple-system, sans-serif;
  position: relative;
  overflow: hidden;
}

.charts-container::before {
  content: '';
  position: absolute;
  top: 0;
  left: 0;
  right: 0;
  height: 1px;
  background: linear-gradient(90deg, transparent, #e8d5c4, transparent);
  opacity: 0.6;
}

.chart-item {
  width: 90%;
  max-width: 900px;
  height: 70%;
  min-height: 500px;
  padding: 28px;
  box-shadow: 
    0 4px 20px rgba(139, 69, 19, 0.08),
    0 2px 8px rgba(139, 69, 19, 0.04),
    inset 0 1px 0 rgba(255, 255, 255, 0.9);
  border-radius: 16px;
  background: rgba(255, 255, 255, 0.95);
  transition: all 0.3s cubic-bezier(0.4, 0, 0.2, 1);
  border: 1px solid rgba(139, 69, 19, 0.12);
  position: relative;
  overflow: hidden;
  backdrop-filter: blur(8px);
}

.chart-item::before {
  content: '';
  position: absolute;
  top: 0;
  left: 0;
  right: 0;
  height: 3px;
  background: linear-gradient(90deg, #D4A574, #8B4513, #D4A574);
  border-radius: 16px 16px 0 0;
  opacity: 0.8;
}

.chart-item::after {
  content: '';
  position: absolute;
  top: 50%;
  left: 50%;
  width: 150px;
  height: 150px;
  background: radial-gradient(circle, rgba(212, 165, 116, 0.03) 0%, transparent 70%);
  transform: translate(-50%, -50%);
  z-index: 0;
}

.chart-item:hover {
  transform: translateY(-2px);
  box-shadow: 
    0 8px 32px rgba(139, 69, 19, 0.12),
    0 4px 16px rgba(139, 69, 19, 0.08),
    inset 0 1px 0 rgba(255, 255, 255, 0.95);
  border-color: rgba(139, 69, 19, 0.18);
}

/* 蛋糕主题装饰 */
.charts-container::after {
  content: '🎂';
  position: absolute;
  top: 30px;
  right: 30px;
  font-size: 20px;
  color: rgba(139, 69, 19, 0.2);
  animation: cakeFloat 8s ease-in-out infinite;
}

@keyframes cakeFloat {
  0%, 100% {
    transform: translateY(0px) rotate(0deg) scale(1);
    opacity: 0.2;
  }
  25% {
    transform: translateY(-8px) rotate(90deg) scale(1.1);
    opacity: 0.3;
  }
  50% {
    transform: translateY(-4px) rotate(180deg) scale(1);
    opacity: 0.25;
  }
  75% {
    transform: translateY(-6px) rotate(270deg) scale(1.05);
    opacity: 0.35;
  }
}

/* 响应式设计 */
@media (max-width: 768px) {
  .charts-container {
    padding: 16px;
    height: 100vh;
  }
  
  .chart-item {
    width: 95%;
    height: 65%;
    min-height: 450px;
    padding: 24px;
  }
  
  .charts-container::after {
    top: 20px;
    right: 20px;
    font-size: 18px;
  }
}

@media (max-width: 480px) {
  .chart-item {
    height: 60%;
    min-height: 400px;
    padding: 20px;
    border-radius: 12px;
  }
  
  .charts-container::after {
    font-size: 16px;
  }
}

/* 滚动条美化 */
.charts-container::-webkit-scrollbar {
  width: 6px;
}

.charts-container::-webkit-scrollbar-track {
  background: #f8f4f0;
  border-radius: 3px;
}

.charts-container::-webkit-scrollbar-thumb {
  background: #e8d5c4;
  border-radius: 3px;
}

.charts-container::-webkit-scrollbar-thumb:hover {
  background: #D4A574;
}

/* 加载动画 */
.chart-item {
  animation: gentleFadeIn 0.6s ease-out;
}

@keyframes gentleFadeIn {
  from {
    opacity: 0;
    transform: scale(0.96) translateY(10px);
  }
  to {
    opacity: 1;
    transform: scale(1) translateY(0);
  }
}

/* 深色模式支持 */
@media (prefers-color-scheme: dark) {
  .charts-container {
    background: linear-gradient(135deg, #2d2d2d 0%, #3d3d3d 100%);
  }
  
  .chart-item {
    background: rgba(45, 45, 45, 0.95);
    border-color: rgba(139, 69, 19, 0.3);
    box-shadow: 0 4px 20px rgba(0, 0, 0, 0.3);
  }
  
  .chart-item:hover {
    box-shadow: 0 8px 32px rgba(0, 0, 0, 0.4);
  }
  
  .charts-container::before {
    background: linear-gradient(90deg, transparent, #5D4037, transparent);
  }
  
  .chart-item::before {
    background: linear-gradient(90deg, #5D4037, #8B4513, #5D4037);
  }
}

/* 简约的呼吸效果 */
.chart-item::before {
  transition: all 0.4s ease;
}

.chart-item:hover::before {
  opacity: 1;
  height: 4px;
}

/* 性能优化 */
.chart-item {
  will-change: transform;
}

/* 添加蛋糕屑装饰 */
.chart-item::after {
  animation: sparkle 4s ease-in-out infinite;
}

@keyframes sparkle {
  0%, 100% {
    opacity: 0.03;
    transform: translate(-50%, -50%) scale(1);
  }
  50% {
    opacity: 0.06;
    transform: translate(-50%, -50%) scale(1.1);
  }
}

/* 边框光泽效果 */
.chart-item {
  position: relative;
}

.chart-item::after {
  content: '';
  position: absolute;
  top: 1px;
  left: 1px;
  right: 1px;
  bottom: 1px;
  border-radius: 15px;
  background: linear-gradient(135deg, rgba(255,255,255,0.4) 0%, transparent 50%);
  pointer-events: none;
  z-index: 1;
}
</style>