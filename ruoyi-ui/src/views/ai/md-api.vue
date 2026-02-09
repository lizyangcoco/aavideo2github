<template>
  <div class="md-api-container">
    <div class="md-content" v-if="!loading" v-html="renderedContent"></div>
    <div v-if="loading" class="loading-overlay">
      <div class="loading-content">
        <el-icon><loading /></el-icon>
        <p>Loading document, please wait...</p>
      </div>
    </div>
  </div>
</template>

<script>
import { Loading } from 'element-ui'
import axios from 'axios'

export default {
  name: 'MdApi',
  components: {
    Loading
  },
  data() {
    return {
      markdown: '',
      renderedContent: '',
      loading: true
    }
  },
  created() {
    // Set page title
    this.$store.dispatch('settings/setTitle', 'Aud API Documentation')
    this.loadMarkdownFile()
  },
  methods: {
    async loadMarkdownFile() {
      try {
        // 加载public目录下的Markdown文件
        const response = await axios.get('/Aud-API .md')
        this.markdown = response.data
        this.renderContent()
      } catch (error) {
        console.error('Failed to load Markdown file:', error)
        this.renderedContent = '<div style="text-align: center; padding: 60px 20px; color: #f56c6c;">Failed to load document, please try again later</div>'
      } finally {
        this.loading = false
      }
    },
    renderContent() {
      try {
        // 使用简单的替换实现基础Markdown渲染
        let html = this.markdown
          // 标题
          .replace(/#{6}\s+([^\n]+)/g, '<h6>$1</h6>')
          .replace(/#{5}\s+([^\n]+)/g, '<h5>$1</h5>')
          .replace(/#{4}\s+([^\n]+)/g, '<h4>$1</h4>')
          .replace(/#{3}\s+([^\n]+)/g, '<h3>$1</h3>')
          .replace(/#{2}\s+([^\n]+)/g, '<h2>$1</h2>')
          .replace(/#{1}\s+([^\n]+)/g, '<h1>$1</h1>')
          // 加粗
          .replace(/\*\*([^*]+)\*\*/g, '<strong>$1</strong>')
          // 斜体
          .replace(/\*([^*]+)\*/g, '<em>$1</em>')
          // 无序列表
          .replace(/^\s*[-*+]\s+([^\n]+)/gm, '<li>$1</li>')
          // 有序列表
          .replace(/^\s*\d+\.\s+([^\n]+)/gm, '<li>$1</li>')
          // 替换连续的li为ul
          .replace(/(<li>[\s\S]+?<\/li>)+/g, '<ul>$&</ul>')
          // 代码块
          .replace(/```([\s\S]*?)```/g, '<pre><code>$1</code></pre>')
          // 行内代码
          .replace(/`([^`]+)`/g, '<code>$1</code>')
          // 段落
          .replace(/^(?!<h|<ul|<pre|<li)([^\n]+)/gm, '<p>$1</p>')
          // 换行
          .replace(/\n/g, '<br>')
          
        this.renderedContent = html
      } catch (error) {
        console.error('Failed to render content:', error)
        this.renderedContent = '<div style="text-align: center; padding: 60px 20px; color: #f56c6c;">Failed to render content, please try again later</div>'
      }
    }
  }
}
</script>

<style scoped>
.md-api-container {
  height: 100%;
  padding: 20px;
  background-color: #f0f2f5;
  position: relative;
  overflow-y: auto;
}

.md-content {
  max-width: 100%;
  background-color: #fff;
  padding: 40px;
  border-radius: 8px;
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);
  line-height: 1.8;
  font-family: -apple-system, BlinkMacSystemFont, 'Segoe UI', Roboto, 'Helvetica Neue', Arial, sans-serif;
  color: #303133;
}

/* Markdown基础样式 */
.md-content h1 {
  font-size: 28px;
  margin: 30px 0 20px;
  font-weight: 600;
  color: #303133;
  border-bottom: 2px solid #ebeef5;
  padding-bottom: 10px;
}

.md-content h2 {
  font-size: 24px;
  margin: 25px 0 15px;
  font-weight: 600;
  color: #303133;
  border-bottom: 1px solid #ebeef5;
  padding-bottom: 8px;
}

.md-content h3 {
  font-size: 20px;
  margin: 20px 0 15px;
  font-weight: 600;
  color: #303133;
}

.md-content h4, .md-content h5, .md-content h6 {
  margin: 15px 0 10px;
  font-weight: 600;
  color: #303133;
}

.md-content strong {
  color: #303133;
  font-weight: 600;
}

.md-content em {
  color: #606266;
  font-style: italic;
}

.md-content code {
  background-color: #f5f7fa;
  padding: 2px 6px;
  border-radius: 3px;
  font-family: 'Monaco', 'Menlo', 'Ubuntu Mono', monospace;
  font-size: 13px;
  color: #e96900;
}

.md-content pre {
  background-color: #f5f7fa;
  border-radius: 4px;
  padding: 16px;
  overflow-x: auto;
  margin: 15px 0;
  font-family: 'Monaco', 'Menlo', 'Ubuntu Mono', monospace;
  font-size: 13px;
}

.md-content pre code {
  background-color: transparent;
  padding: 0;
  color: inherit;
}

/* 列表样式 */
.md-content ul {
  padding-left: 2em;
  margin: 15px 0;
}

.md-content ul li {
  margin: 8px 0;
  position: relative;
}

/* 段落样式 */
.md-content p {
  margin: 15px 0;
  line-height: 1.8;
}

/* 表格样式 */
.md-content table {
  width: 100%;
  border-collapse: collapse;
  margin: 20px 0;
}

.md-content th, .md-content td {
  border: 1px solid #ebeef5;
  padding: 8px 12px;
  text-align: left;
}

.md-content th {
  background-color: #f7f8fa;
  font-weight: 600;
  color: #303133;
}

/* 加载状态样式 */
.loading-overlay {
  position: absolute;
  top: 0;
  left: 0;
  right: 0;
  bottom: 0;
  background-color: rgba(255, 255, 255, 0.9);
  display: flex;
  justify-content: center;
  align-items: center;
  z-index: 10;
}

.loading-content {
  text-align: center;
  color: #606266;
}

.loading-content i {
  font-size: 48px;
  margin-bottom: 16px;
  color: #409eff;
  animation: rotating 1.5s linear infinite;
}

.loading-content p {
  margin: 0;
  font-size: 16px;
}

/* 响应式设计 */
@media (max-width: 768px) {
  .md-api-container {
    padding: 10px;
  }
  
  .md-content {
    padding: 20px;
  }
  
  .md-content h1 {
    font-size: 24px;
  }
  
  .md-content h2 {
    font-size: 20px;
  }
  
  .md-content h3 {
    font-size: 18px;
  }
  
  .api-table {
    font-size: 12px;
  }
  
  .api-table th, .api-table td {
    padding: 8px;
  }
}

/* 滚动条样式 */
.md-api-container::-webkit-scrollbar {
  width: 8px;
  height: 8px;
}

.md-api-container::-webkit-scrollbar-track {
  background: #f1f1f1;
  border-radius: 4px;
}

.md-api-container::-webkit-scrollbar-thumb {
  background: #c0c4cc;
  border-radius: 4px;
}

.md-api-container::-webkit-scrollbar-thumb:hover {
  background: #909399;
}
</style>