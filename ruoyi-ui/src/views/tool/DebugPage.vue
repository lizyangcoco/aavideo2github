<template>
  <div class="debug-page">
    <div class="page-bg">
        <div class="glow-orb orb-1"></div>
        <div class="glow-orb orb-2"></div>
    </div>

    <!-- Navigation buttons area -->
    <div class="navigation-bar">
      <div class="nav-left">
        <div class="logo-icon">
            <i class="fas fa-play"></i>
        </div>
        <span class="nav-title">API Debugger</span>
      </div>
      <div class="nav-right">
        <router-link to="/home" class="nav-link">Home</router-link>
        <a href="https://ai.feishu.cn/docx/K2ZUdVCDRoWfZjxw077cDFdjnee?from=from_copylink" target="_blank" class="nav-link">Docs</a>
      </div>
    </div>
    
    <div class="debug-container">
      <div class="debug-header">
        <h1>API Debugging Tool</h1>
        <p>Test and validate your AI video generation requests</p>
      </div>
      
      <!-- 错误消息显示 -->
      <div v-if="errorMessage" class="error-message">
        <i class="fas fa-exclamation-circle"></i>
        {{ errorMessage }}
      </div>
      
      <div class="debug-content">
        <!-- 表单区域 -->
        <div class="glass-panel debug-form">
          <div class="panel-header">
            <h3>Request Configuration</h3>
          </div>
          
          <!-- Request method selection -->
          <div class="form-group">
            <label>Request Method</label>
            <select v-model="requestMethod" class="dark-select">
              <option value="POST">POST</option>
            </select>
          </div>
          
          <!-- Request URL -->
          <div class="form-group">
            <label for="apiUrl">Request URL</label>
            <input type="text" id="apiUrl" v-model="apiUrl" placeholder="API endpoint URL" class="dark-input url-input">
          </div>
          
          <!-- API Key input -->
          <div class="form-group">
            <label for="apiKey">API Key</label>
            <input type="text" id="apiKey" v-model="apiKey" placeholder="Enter your API key" class="dark-input">
          </div>
          
          <!-- Request headers settings -->
          <div class="form-group">
            <div class="header-row">
              <label>Request Headers</label>
            </div>
            <div class="header-display">
              <span class="header-item">Content-Type: application/json</span>
              <span class="header-item">Authorization: Token {{ apiKey ? '****' : '(Empty)' }}</span>
            </div>
          </div>
          
          <!-- Request parameters JSON editor -->
          <div class="form-group">
            <div class="param-header">
              <label for="requestParams">Request Body (JSON)</label>
              <div class="param-actions">
                <button class="btn-icon" @click="formatJson" title="Format JSON">
                  <i class="fas fa-align-left"></i>
                </button>
                <button class="btn-icon" @click="clearParams" title="Clear parameters">
                  <i class="fas fa-trash-alt"></i>
                </button>
              </div>
            </div>
            <textarea 
              id="requestParams" 
              v-model="requestParams" 
              placeholder="Enter JSON request body"
              rows="12"
              class="dark-input json-editor"
            ></textarea>
          </div>
          
          <!-- Send request buttons -->
          <div class="form-actions">
            <button 
              class="btn-glow full-width" 
              @click="sendRequest" 
              :disabled="isLoading"
            >
              <i class="fas fa-paper-plane" v-if="!isLoading"></i>
              <i class="fas fa-spinner fa-spin" v-else></i>
              {{ isLoading ? 'Sending...' : 'Send Request' }}
            </button>
            <button 
              class="btn-outline full-width" 
              @click="resetForm"
            >
              Reset
            </button>
          </div>
        </div>
        
        <!-- Response results display area -->
        <div class="glass-panel debug-response">
          <div class="panel-header">
            <h3>Response</h3>
            
            <!-- Response statistics -->
            <div v-if="responseStatus || responseTime > 0" class="response-stats">
              <span class="stat-badge" :class="{'success': parseInt(responseStatus) >= 200 && parseInt(responseStatus) < 300, 'error': parseInt(responseStatus) >= 400}">
                {{ responseStatus }}
              </span>
              <span class="stat-text">{{ responseTime }}ms</span>
            </div>
          </div>
          
          <!-- Response data -->
          <div class="response-container" v-if="responseData">
            <pre>{{ formattedResponse }}</pre>
          </div>
          
          <!-- Loading state -->
          <div v-else-if="isLoading" class="loading-state">
            <div class="loader"></div>
            <p>Processing request...</p>
          </div>
          
          <!-- Initial state -->
          <div v-else class="empty-state">
            <i class="fas fa-code"></i>
            <p>Response data will appear here</p>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  name: 'DebugPage',
  data() {
    return {
      requestMethod: 'POST',
      apiKey: '',
      apiUrl: 'http://127.0.0.1:9527/ai/avu/image2video',
      requestParams: JSON.stringify({
        model: "viduq1",
        images: ["https://file.365lime.com/image/image2video.png"],
        prompt: "The astronaut waved and the camera moved up.",
        duration: 5,
        seed: 0,
        resolution: "1080p",
        movement_amplitude: "auto",
        off_peak: false
      }, null, 2),
      responseData: null,
      responseStatus: '',
      responseTime: 0,
      isLoading: false,
      errorMessage: null
    }
  },
  computed: {
    // Format response data for display
    formattedResponse() {
      if (!this.responseData) return '';
      try {
        return JSON.stringify(this.responseData, null, 2);
      } catch (e) {
        return this.responseData.toString();
      }
    },
    // Format headers for display
    displayHeaders() {
      return `Authorization: Token ${this.apiKey}`;
    }
  },
  methods: {
    // 打开文档页面
    openDocumentation() {
      // 跳转到飞书文档
      window.open('https://v5gmz5jzpk.feishu.cn/docx/YqLLdvumtofNpLxJDZuc4ZeWnWg', '_blank');
    },
    
    // Format JSON
    formatJson() {
      try {
        const parsed = JSON.parse(this.requestParams);
        this.requestParams = JSON.stringify(parsed, null, 2);
        this.errorMessage = null;
      } catch (e) {
        this.errorMessage = 'JSON format error: ' + e.message;
        console.error('JSON parse error:', e);
      }
    },
    
    // Clear parameters
    clearParams() {
      this.requestParams = '';
    },
    
    // Load example
      loadExample() {
        // Load user-provided example JSON
        const exampleData = {
          "model": "viduq1",
          "images": ["https://file.365lime.com/image/image2video.png"],
          "prompt": "The astronaut waved and the camera moved up.",
          "duration": 5,
          "seed": 0,
          "resolution": "1080p",
          "movement_amplitude": "auto",
          "off_peak": false
        };
        this.requestParams = JSON.stringify(exampleData, null, 2);
        this.requestUrl = 'http://127.0.0.1:9527/ai/avu/image2video';
      },
    
    // 发送请求
    async sendRequest() {
      // Validate form
      if (!this.apiKey) {
        this.errorMessage = 'Please enter API key';
        return;
      }
      
      if (!this.apiUrl) {
        this.errorMessage = 'Please enter request URL';
        return;
      }

      // // Validate URL format
      // try {
      //   new URL(this.requestUrl);
      // } catch (error) {
      //   this.errorMessage = 'Invalid request URL format';
      //   return;
      // }
      
      // Validate JSON format
      try {
        JSON.parse(this.requestParams);
      } catch (e) {
        this.errorMessage = 'Request parameters JSON format error: ' + e.message;
        return;
      }
      
      this.isLoading = true;
      this.errorMessage = null;
      this.responseStatus = '';
      this.responseTime = 0;
      
      const startTime = Date.now();
      
      try {
        const response = await fetch(this.apiUrl, {
          method: this.requestMethod,
          headers: {
            'Authorization': `Token ${this.apiKey}`,
            'Content-Type': 'application/json'
          },
          body: this.requestParams
        });
        
        const endTime = Date.now();
        this.responseTime = endTime - startTime;
        this.responseStatus = response.status;
        
        if (!response.ok) {
          // Try to parse error response
          try {
             const errorData = await response.json();
             this.responseData = errorData;
          } catch(e) {
             // If not JSON, just throw status
          }
          throw new Error(`HTTP error! Status: ${response.status}`);
        }
        
        const data = await response.json();
        this.responseData = data;
      } catch (error) {
        const endTime = Date.now();
        this.responseTime = endTime - startTime;
        this.errorMessage = 'Request failed: ' + error.message;
        // Keep responseData if we set it from error response
        if(!this.responseData) this.responseData = null;
      } finally {
        this.isLoading = false;
      }
    },
    
    // Reset form
    resetForm() {
      this.apiKey = '';
      this.apiUrl = 'http://127.0.0.1:9527/ai/avu/image2video';
      this.requestParams = JSON.stringify({
        model: "viduq1",
        images: ["https://file.365lime.com/image/image2video.png"],
        prompt: "The astronaut waved and the camera moved up.",
        duration: 5,
        seed: 0,
        resolution: "1080p",
        movement_amplitude: "auto",
        off_peak: false
      }, null, 2);
      this.responseData = null;
      this.errorMessage = null;
      this.responseStatus = '';
      this.responseTime = 0;
    }
  },
  // Add keyboard shortcuts when component mounts
  mounted() {
    // Add Ctrl+Enter shortcut for sending request
    const handleKeydown = (event) => {
      if ((event.ctrlKey || event.metaKey) && event.key === 'Enter') {
        this.sendRequest();
      }
    };
    
    document.addEventListener('keydown', handleKeydown);
    
    // Remove event listener when component unmounts
    this.$once('hook:beforeDestroy', () => {
      document.removeEventListener('keydown', handleKeydown);
    });
  }
}
</script>

<style scoped>
@import url('https://fonts.googleapis.com/css2?family=Inter:wght@300;400;600;700&display=swap');

.debug-page {
  min-height: 100vh;
  background-color: #0f172a;
  background: linear-gradient(to bottom, #0f172a, #1e1b4b);
  position: relative;
  font-family: 'Inter', sans-serif;
  color: #fff;
  overflow-x: hidden;
}

.page-bg {
    position: fixed;
    top: 0;
    left: 0;
    width: 100%;
    height: 100%;
    z-index: 0;
    pointer-events: none;
}

.glow-orb {
    position: absolute;
    border-radius: 50%;
    filter: blur(80px);
    opacity: 0.3;
}

.orb-1 {
    width: 600px;
    height: 600px;
    background: #6366f1;
    top: -200px;
    left: -200px;
    animation: float 10s infinite ease-in-out;
}

.orb-2 {
    width: 500px;
    height: 500px;
    background: #ec4899;
    bottom: -100px;
    right: -100px;
    animation: float 12s infinite ease-in-out reverse;
}

@keyframes float {
    0%, 100% { transform: translate(0, 0); }
    50% { transform: translate(30px, -30px); }
}

/* Navigation */
.navigation-bar {
  position: fixed;
  top: 0;
  left: 0;
  right: 0;
  background: rgba(15, 23, 42, 0.8);
  backdrop-filter: blur(10px);
  padding: 1rem 2rem;
  display: flex;
  justify-content: space-between;
  align-items: center;
  z-index: 100;
  border-bottom: 1px solid rgba(255, 255, 255, 0.05);
}

.nav-left {
    display: flex;
    align-items: center;
    gap: 1rem;
}

.logo-icon {
    width: 32px;
    height: 32px;
    background: linear-gradient(135deg, #6366f1, #ec4899);
    border-radius: 8px;
    display: flex;
    align-items: center;
    justify-content: center;
    color: white;
    font-size: 14px;
}

.nav-title {
    font-weight: 700;
    font-size: 1.2rem;
    background: linear-gradient(to right, #fff, #94a3b8);
    -webkit-background-clip: text;
    background-clip: text;
    -webkit-text-fill-color: transparent;
}

.nav-right {
    display: flex;
    gap: 1.5rem;
}

.nav-link {
    color: #94a3b8;
    text-decoration: none;
    font-weight: 500;
    transition: color 0.3s;
}

.nav-link:hover {
    color: #fff;
}

/* Main Container */
.debug-container {
  max-width: 1400px;
  margin: 0 auto;
  padding: 100px 20px 40px;
  position: relative;
  z-index: 1;
}

.debug-header {
  text-align: center;
  margin-bottom: 40px;
}

.debug-header h1 {
  font-size: 2.5rem;
  font-weight: 800;
  margin-bottom: 0.5rem;
  background: linear-gradient(to right, #818cf8, #f472b6);
  -webkit-background-clip: text;
  background-clip: text;
  -webkit-text-fill-color: transparent;
}

.debug-header p {
  color: #94a3b8;
  font-size: 1.1rem;
}

/* Content Layout */
.debug-content {
  display: grid;
  grid-template-columns: 450px 1fr;
  gap: 30px;
  align-items: start;
}

/* Glass Panel */
.glass-panel {
  background: rgba(30, 41, 59, 0.4);
  backdrop-filter: blur(12px);
  border: 1px solid rgba(255, 255, 255, 0.05);
  border-radius: 16px;
  padding: 24px;
  box-shadow: 0 4px 20px rgba(0, 0, 0, 0.2);
}

.panel-header {
    display: flex;
    justify-content: space-between;
    align-items: center;
    margin-bottom: 20px;
    padding-bottom: 15px;
    border-bottom: 1px solid rgba(255, 255, 255, 0.05);
}

.panel-header h3 {
    margin: 0;
    font-size: 1.1rem;
    font-weight: 600;
    color: #fff;
}

/* Form Elements */
.form-group {
  margin-bottom: 20px;
}

.form-group label {
  display: block;
  margin-bottom: 8px;
  font-weight: 500;
  color: #94a3b8;
  font-size: 0.9rem;
}

.dark-input, .dark-select {
  width: 100%;
  padding: 10px 14px;
  background: rgba(15, 23, 42, 0.6);
  border: 1px solid rgba(255, 255, 255, 0.1);
  border-radius: 8px;
  color: #fff;
  font-size: 14px;
  transition: all 0.3s;
  font-family: 'Inter', sans-serif;
}

.dark-input:focus, .dark-select:focus {
  outline: none;
  border-color: #6366f1;
  box-shadow: 0 0 0 2px rgba(99, 102, 241, 0.2);
}

.url-input {
    font-family: 'Consolas', monospace;
    color: #a5b4fc;
}

.json-editor {
    font-family: 'Consolas', monospace;
    font-size: 13px;
    line-height: 1.5;
    resize: vertical;
    min-height: 300px;
}

/* Headers Display */
.header-display {
    background: rgba(15, 23, 42, 0.4);
    border-radius: 8px;
    padding: 10px;
    display: flex;
    flex-direction: column;
    gap: 5px;
}

.header-item {
    font-family: 'Consolas', monospace;
    font-size: 12px;
    color: #64748b;
}

/* Param Actions */
.param-header {
    display: flex;
    justify-content: space-between;
    align-items: center;
    margin-bottom: 8px;
}

.param-actions {
    display: flex;
    gap: 5px;
}

.btn-icon {
    background: transparent;
    border: none;
    color: #64748b;
    cursor: pointer;
    padding: 4px;
    border-radius: 4px;
    transition: all 0.2s;
}

.btn-icon:hover {
    color: #fff;
    background: rgba(255, 255, 255, 0.1);
}

/* Buttons */
.form-actions {
    display: flex;
    gap: 12px;
    margin-top: 24px;
}

.full-width {
    flex: 1;
}

.btn-glow {
    background: linear-gradient(90deg, #6366f1, #ec4899);
    border: none;
    border-radius: 8px;
    color: white;
    font-weight: 600;
    padding: 12px 20px;
    cursor: pointer;
    transition: all 0.3s;
    display: flex;
    align-items: center;
    justify-content: center;
    gap: 8px;
}

.btn-glow:hover:not(:disabled) {
    transform: translateY(-2px);
    box-shadow: 0 0 20px rgba(99, 102, 241, 0.5);
    opacity: 0.9;
}

.btn-glow:disabled {
    opacity: 0.6;
    cursor: not-allowed;
}

.btn-outline {
    background: transparent;
    border: 1px solid rgba(255, 255, 255, 0.2);
    color: #fff;
    border-radius: 8px;
    padding: 12px 20px;
    cursor: pointer;
    transition: all 0.3s;
    font-weight: 600;
}

.btn-outline:hover {
    border-color: #fff;
    background: rgba(255, 255, 255, 0.05);
}

/* Response Area */
.response-container {
    background: rgba(15, 23, 42, 0.8);
    border-radius: 8px;
    padding: 16px;
    overflow: auto;
    max-height: 600px;
    min-height: 200px;
    border: 1px solid rgba(255, 255, 255, 0.05);
}

.response-container pre {
    margin: 0;
    font-family: 'Consolas', monospace;
    font-size: 13px;
    color: #e2e8f0;
    white-space: pre-wrap;
    word-break: break-word;
}

/* Stats */
.response-stats {
    display: flex;
    align-items: center;
    gap: 12px;
}

.stat-badge {
    padding: 4px 10px;
    border-radius: 20px;
    font-size: 12px;
    font-weight: 600;
    background: #334155;
    color: #94a3b8;
}

.stat-badge.success {
    background: rgba(34, 197, 94, 0.2);
    color: #4ade80;
}

.stat-badge.error {
    background: rgba(239, 68, 68, 0.2);
    color: #f87171;
}

.stat-text {
    font-size: 13px;
    color: #94a3b8;
}

/* Empty & Loading States */
.empty-state {
    display: flex;
    flex-direction: column;
    align-items: center;
    justify-content: center;
    height: 300px;
    color: #475569;
}

.empty-state i {
    font-size: 48px;
    margin-bottom: 16px;
    opacity: 0.5;
}

.loading-state {
    display: flex;
    flex-direction: column;
    align-items: center;
    justify-content: center;
    height: 300px;
    color: #94a3b8;
}

.loader {
    width: 40px;
    height: 40px;
    border: 3px solid rgba(99, 102, 241, 0.3);
    border-radius: 50%;
    border-top-color: #6366f1;
    animation: spin 1s ease-in-out infinite;
    margin-bottom: 16px;
}

@keyframes spin {
    to { transform: rotate(360deg); }
}

/* Error Message */
.error-message {
    background: rgba(239, 68, 68, 0.1);
    border: 1px solid rgba(239, 68, 68, 0.2);
    color: #f87171;
    padding: 12px 16px;
    border-radius: 8px;
    margin-bottom: 24px;
    display: flex;
    align-items: center;
    gap: 10px;
}

/* Scrollbar */
::-webkit-scrollbar {
    width: 8px;
    height: 8px;
}

::-webkit-scrollbar-track {
    background: rgba(15, 23, 42, 0.4);
}

::-webkit-scrollbar-thumb {
    background: rgba(255, 255, 255, 0.1);
    border-radius: 4px;
}

::-webkit-scrollbar-thumb:hover {
    background: rgba(255, 255, 255, 0.2);
}

@media (max-width: 1024px) {
  .debug-content {
    grid-template-columns: 1fr;
  }
}

@media (max-width: 768px) {
  .debug-container {
    padding: 16px;
  }
  
  .debug-header {
    margin-bottom: 30px;
  }
  
  .debug-header h1 {
    font-size: 24px;
  }
  
  .debug-form,
  .debug-response {
    padding: 20px;
  }
  
  .param-header,
  .header-row,
  .panel-header {
    flex-direction: column;
    align-items: flex-start;
    gap: 8px;
  }
  
  .response-stats {
    width: 100%;
    gap: 12px;
  }
  
  .form-actions {
    flex-direction: column;
  }
  
  .btn-glow, .btn-outline {
    width: 100%;
  }
  
  .json-editor {
    height: 250px;
  }
  
  .response-container {
    max-height: 350px;
  }
}
</style>