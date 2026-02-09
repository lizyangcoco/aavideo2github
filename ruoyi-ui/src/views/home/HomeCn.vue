<template>
  <div class="home-container">
    <!-- Navigation -->
    <nav class="navbar" :class="{ 'scrolled': isScrolled }">
      <div class="nav-container">
        <div class="nav-logo">
          <div class="logo-icon">
            <span class="logo-letter">A</span>
          </div>
          <span>Future Labs API</span>
        </div>
        <ul class="nav-menu">
          <li><a href="#features" class="nav-link">功能特性</a></li>
          <li><a href="#showcase" class="nav-link">案例展示</a></li>
          <li><a href="#pricing" class="nav-link">价格方案</a></li>
          <li><a href="#api" class="nav-link">API 文档</a></li>
          <li><router-link to="/debug/index" class="nav-link">调试工具</router-link></li>
          <li><a href="https://ai.feishu.cn/docx/K2ZUdVCDRoWfZjxw077cDFdjnee?from=from_copylink" target="_blank" class="nav-link">帮助文档</a></li>
          <li><router-link to="/Contact" class="nav-link">联系我们</router-link></li>
        </ul>
        <div class="nav-actions">
           <div class="language-switch">
                <button class="lang-btn active" data-lang="zh" @click="changeLanguage('en')">CN</button>
            </div>
          <template v-if="token">
             <div class="user-info-display">
                <span class="user-credits">积分: {{ userPoints }}</span>
                <el-dropdown class="avatar-container" trigger="hover">
                  <div class="avatar-wrapper">
                    <img :src="avatar" class="user-avatar">
                    <span class="user-name">{{ nickName }}</span>
                  </div>
                  <el-dropdown-menu slot="dropdown">
                    <router-link to="/user/profile">
                      <el-dropdown-item>个人中心</el-dropdown-item>
                    </router-link>
                    <router-link to="/index">
                      <el-dropdown-item>控制台</el-dropdown-item>
                    </router-link>
                    <el-dropdown-item divided @click.native="logout">
                      <span>退出登录</span>
                    </el-dropdown-item>
                  </el-dropdown-menu>
                </el-dropdown>
             </div>
          </template>
          <template v-else>
            <button class="btn-glow" @click="login">立即开始</button>
          </template>
        </div>
         <div class="hamburger" @click="toggleMenu">
            <span></span>
            <span></span>
            <span></span>
        </div>
      </div>
    </nav>

    <!-- Hero Section -->
    <section class="hero">
      <div class="hero-bg">
        <div class="hero-animate-bg"></div>
        <div class="hero-overlay"></div>
        <div class="glow-orb orb-1"></div>
        <div class="glow-orb orb-2"></div>
      </div>
      <div class="hero-content">
        <h1 class="hero-title">
          企业级 <span class="gradient-text">AI 视频 API</span>
        </h1>
        <p class="hero-subtitle">
          稳定、高并发、易用。为您构建 AI 视频应用的坚实基础设施。
        </p>
        
        <!-- Prompt Simulation -->
        <div class="prompt-box">
          <div class="prompt-input-wrapper">
            <i class="fas fa-magic magic-icon"></i>
            <input type="text" placeholder="curl -X POST https://api.audapi.com/v1/videos/generate ..." class="prompt-input" readonly>
          </div>
          <button class="generate-btn" @click="login">
            <span>获取 Key</span>
            <div class="btn-particles"></div>
          </button>
        </div>

        <div class="hero-stats">
          <div class="stat-item">
            <span class="stat-num">99.99%</span>
            <span class="stat-desc">可用性 SLA</span>
          </div>
           <div class="stat-divider"></div>
          <div class="stat-item">
            <span class="stat-num">TP99</span>
            <span class="stat-desc">低延迟</span>
          </div>
           <div class="stat-divider"></div>
          <div class="stat-item">
            <span class="stat-num">10M+</span>
            <span class="stat-desc">日请求量</span>
          </div>
        </div>
      </div>
    </section>

    <!-- Features Section -->
    <section id="features" class="features">
      <div class="container">
        <h2 class="section-title">为什么选择我们</h2>
        <div class="features-grid">
          <div class="feature-card" v-for="(feature, index) in features" :key="index">
            <div class="feature-icon-wrapper">
              <img v-if="feature.image" :src="feature.image" :alt="feature.title" class="feature-icon-img">
              <i v-else :class="feature.icon"></i>
            </div>
            <h3>{{ feature.title }}</h3>
            <p>{{ feature.desc }}</p>
          </div>
        </div>
      </div>
    </section>

    <!-- Showcase Section -->
    <section id="showcase" class="showcase">
      <div class="container">
        <h2 class="section-title">AI 创作案例</h2>
        <div class="video-grid">
            <div class="video-card" v-for="(item, index) in showcaseItems" :key="index">
                <div class="video-placeholder">
                    <img :src="item.image" :alt="item.prompt" class="showcase-image">
                    <div class="play-overlay">
                        <i class="fas fa-play-circle"></i>
                    </div>
                </div>
                <div class="video-info">
                    <span class="prompt-tag">{{ item.tag }}</span>
                    <span class="prompt-tag">4K</span>
                </div>
            </div>
        </div>
      </div>
    </section>
    
    <!-- Pricing Section -->
     <section id="pricing" class="pricing">
            <div class="container">
                <div class="section-header">
                    <h2 class="section-title">价格方案</h2>
                    <p>为每位创作者提供灵活的方案</p>
                </div>
                 <div class="pricing-cards">
                    <div class="pricing-card">
                        <div class="price">$10</div>
                        <div class="points">2,000 积分</div>
                        <div class="discount">可生成超过 100 个视频</div>
                        <button class="btn-outline" @click="login">购买</button>
                    </div>
                    <div class="pricing-card">
                        <div class="price">$50</div>
                        <div class="points">10,000 积分</div>
                        <div class="discount">可生成超过 500 个视频</div>
                        <button class="btn-outline" @click="login">购买</button>
                    </div>
                    <div class="pricing-card">
                        <div class="price">$100</div>
                        <div class="points">20,000 积分</div>
                        <div class="discount">可生成超过 1,000 个视频</div>
                        <button class="btn-outline" @click="login">购买</button>
                    </div>
                    <div class="pricing-card custom-card">
                        <div class="price">自定义</div>
                        <div class="points">最低 $2 起充</div>
                        <div class="discount">$1 递增</div>
                        <button class="btn-outline" @click="login">购买</button>
                    </div>
                </div>
            </div>
     </section>

    <!-- API Section -->
    <section id="api" class="api-section">
      <div class="container">
        <h2 class="section-title">API 参考</h2>
        <div class="api-grid">
          <div class="api-card" v-for="(api, index) in apiList" :key="index" @click="openDoc(api.docUrl)">
            <div class="api-header">
              <div class="api-icon-box">
                <img :src="api.image" :alt="api.title" class="api-icon-img">
              </div>
              <div class="api-title-box">
                <span class="api-title">{{ api.title }}</span>
                <span class="api-method">{{ api.method }}</span>
              </div>
            </div>
            <p class="api-desc">{{ api.desc }}</p>
            <div class="api-footer">
                <span class="view-doc">查看文档 <i class="fas fa-arrow-right"></i></span>
            </div>
          </div>
        </div>
      </div>
    </section>


    <!-- Footer -->
    <footer class="footer">
      <div class="container">
        <div class="footer-content">
            <div class="footer-brand">
                <span>Future Labs API</span>
                <p>AI 赋能创造力。</p>
            </div>
            <div class="footer-links">
                <router-link to="/TermsOfService">服务条款</router-link>
                <router-link to="/PrivacyPolicy">隐私协议</router-link>
                <router-link to="/Contact">联系我们</router-link>
            </div>
        </div>
        <div class="copyright">
            &copy; 2025 AI Video Generator. 版权所有.
        </div>
      </div>
    </footer>
  </div>
</template>

<script>
import { mapGetters } from 'vuex'
import { getUserProfile } from "@/api/system/user";
import { getPanelGroupInfo } from "@/api/ai/point";

export default {
  name: 'HomeCn',
  data() {
    return {
      language: 'zh',
      isScrolled: false,
      userPoints: 0,
      features: [
        { image: require('@/assets/images/icons/high-stability.png'), title: '高稳定性', desc: '分布式架构，确保关键应用 99.99% 可用性。' },
        { image: require('@/assets/images/icons/easy-integration.png'), title: '易于集成', desc: '标准 OpenAPI 规范，多语言 SDK 助力快速开发。' },
        { image: require('@/assets/images/icons/smart-monitoring.png'), title: '智能监控', desc: '实时用量分析，多维度统计与趋势分析。' },
        { image: require('@/assets/images/icons/token-system.png'), title: 'Token 计费', desc: '灵活的按量付费模式。仅为生成内容付费，费用透明。' }
      ],
      modelGroups: [
        { icon: 'fas fa-robot', title: 'OpenAI 模型', desc: "OpenAI 领先的 AI 模型，适用于文本、图像和多模态应用..." },
        { icon: 'fas fa-cube', title: 'Wan 2.5 模型', desc: 'Wan 2.5 可单步即时生成音视频同步内容，提供更丰富...' },
        { icon: 'fas fa-chart-bar', title: 'Seedream AI 模型', desc: 'Seedream 将图像生成与编辑功能集成于统一平台...' },
        { icon: 'fas fa-layer-group', title: 'Wan 2.2 模型', desc: 'WAN 2.2 由 WaveSpeedAI 优化，提供尖端的超高速 AI 内容生成...' },
        { icon: 'fas fa-star', title: 'Dreamina AI 模型', desc: "字节跳动 Dreamina 先进的 AI 图像与视频生成技术" },
        { icon: 'fas fa-video', title: 'Seedance 视频模型', desc: '字节跳动 Seedance 提供专业的 AI 视频生成与创意工具。' },
        { icon: 'fas fa-pen-nib', title: 'Flux 图像工具', desc: 'Black Forest 的 Flux 由 WaveSpeedAI 优化，提供高速 AI 图像生成...' },
        { icon: 'fas fa-circle-notch', title: 'Minmax Hailuo 模型', desc: 'Minimax Hailuo 2.3 专业视频生成，外加语音合成模型。' },
        { icon: 'fas fa-film', title: 'Kling 模型', desc: "快手 Kling 提供具有卓越真实感的尖端 AI 视频生成。" },
        { icon: 'fab fa-google', title: 'Google 模型', desc: "Google 的尖端 AI 模型提供高性能图像与视频模型" },
        { icon: 'fas fa-image', title: 'Flux Kontext 模型', desc: "Black Forest Labs 的 FLUX.1 Kontext 提供具有上下文感知的一流 AI 图像编辑..." },
        { icon: 'fas fa-running', title: 'Runwayml AI 模型', desc: 'AI 驱动的图片魔法 — 使用 AI 将图片生成视频。非常适合故事讲述和...' }
      ],
      apiList: [
        {
          image: require('@/assets/images/icons/api-text2video.png'),
          title: '文生视频',
          method: 'POST',
          url: 'https://www.imagine-future.com/prod-api/ai/avu/text2video',
          desc: '根据文本描述生成视频。支持通用和动漫风格。',
          code: 'curl -X POST .../text2video -d \'{"prompt": "A cinematic shot..."}\'',
          docUrl: 'https://ai.feishu.cn/docx/K2ZUdVCDRoWfZjxw077cDFdjnee'
        },
        {
          image: require('@/assets/images/icons/api-image2video.png'),
          title: '图生视频',
          method: 'POST',
          url: 'https://www.imagine-future.com/prod-api/ai/avu/image2video',
          desc: '让静态图片动起来。使用首帧生成视频。',
          code: 'curl -X POST .../image2video -d \'{"images": ["url..."], "prompt": "..."}\'',
          docUrl: 'https://ai.feishu.cn/docx/K2ZUdVCDRoWfZjxw077cDFdjnee'
        },
        {
          image: require('@/assets/images/icons/api-reference.png'),
          title: '参考视频',
          method: 'POST',
          url: 'https://www.imagine-future.com/prod-api/ai/avu/reference2video',
          desc: '使用参考图生成主体一致的视频。',
          code: 'curl -X POST .../reference2video -d \'{"images": ["ref1", "ref2"], "prompt": "..."}\'',
          docUrl: 'https://ai.feishu.cn/docx/K2ZUdVCDRoWfZjxw077cDFdjnee'
        },
        {
          image: require('@/assets/images/icons/api-image2video.png'),
          title: '首尾帧视频',
          method: 'POST',
          url: 'https://www.imagine-future.com/prod-api/ai/avu/start-end2video',
          desc: '生成首帧和尾帧之间的过渡视频。',
          code: 'curl -X POST .../start-end2video -d \'{"images": ["start", "end"], "prompt": "..."}\'',
          docUrl: 'https://ai.feishu.cn/docx/K2ZUdVCDRoWfZjxw077cDFdjnee'
        },
        {
          image: require('@/assets/images/icons/api-reference.png'),
          title: '场景模板',
          method: 'POST',
          url: 'https://www.imagine-future.com/prod-api/ai/avu/template2video',
          desc: '使用预定义场景模板创建视频，如“拥抱”或“亲吻”。',
          code: 'curl -X POST .../template2video -d \'{"template": "hug", "images": ["..."]}\'',
          docUrl: 'https://ai.feishu.cn/docx/K2ZUdVCDRoWfZjxw077cDFdjnee'
        },
        {
          image: require('@/assets/images/icons/api-text2video.png'),
          title: '模板故事',
          method: 'POST',
          url: 'https://www.imagine-future.com/prod-api/ai/avu/template-story',
          desc: '从模板生成完整故事或成片。',
          code: 'curl -X POST .../template-story -d \'{"story": "love_story", "images": ["..."]}\'',
          docUrl: 'https://ai.feishu.cn/docx/K2ZUdVCDRoWfZjxw077cDFdjnee'
        },
        {
          image: require('@/assets/images/icons/api-image2video.png'),
          title: '智能超高清',
          method: 'POST',
          url: 'https://www.imagine-future.com/prod-api/ai/avu/upscale-new',
          desc: '使用 AI 超分辨率将视频提升至 4K/8K。',
          code: 'curl -X POST .../upscale-new -d \'{"video_creation_id": "...", "upscale_resolution": "4K"}\'',
          docUrl: 'https://ai.feishu.cn/docx/K2ZUdVCDRoWfZjxw077cDFdjnee'
        }
      ],
      showcaseItems: [
        { image: require('@/assets/images/ai-showcase/cyberpunk.png'), tag: '赛博朋克', prompt: 'Futuristic city' },
        { image: require('@/assets/images/ai-showcase/nature.png'), tag: '自然', prompt: 'Mountain lake' },
        { image: require('@/assets/images/ai-showcase/anime.png'), tag: '动漫', prompt: 'Magical girl' },
        { image: require('@/assets/images/ai-showcase/abstract.png'), tag: '抽象', prompt: 'Fluid art' }
      ]
    };
  },
  computed: {
    ...mapGetters([
      'token',
      'avatar',
      'nickName'
    ])
  },
  mounted() {
    window.addEventListener('scroll', this.handleScroll);
    if (this.token) {
      this.getUserPoints();
    }
  },
  destroyed() {
    window.removeEventListener('scroll', this.handleScroll);
  },
  methods: {
    getUserPoints() {
      getUserProfile().then(response => {
        const userId = response.data.userId;
        getPanelGroupInfo(userId).then(res => {
          this.userPoints = res.data.point;
        });
      });
    },
    logout() {
      this.$store.dispatch('LogOut').then(() => {
        location.reload();
      });
    },
    changeLanguage(lang) {
      console.log('Switching to', lang);
      // In a real app this would probably change locale
      // Here we might just redirect if needed, or user handles it
      // Let's assume we want to route to HomeEn if 'en' is clicked
      if (lang === 'en') {
        // Assuming there's a route for English home, often just '/' or specific
        // Since this file is HomeCn.vue which likely maps to a specific route
        // I will just log for now as the mechanics depend on router config
         this.$router.push('/en'); 
      }
    },
    openDoc(url) {
      window.open(url, '_blank');
    },
    login() {
      this.$router.push('/login');
    },
    handleScroll() {
      this.isScrolled = window.scrollY > 50;
    },
    toggleMenu() {
        // Implement mobile menu toggle if needed
    }
  }
};
</script>

<style scoped>
@import url('https://fonts.googleapis.com/css2?family=Inter:wght@300;400;600;700&display=swap');

:root {
    --primary-color: #6366f1;
    --secondary-color: #ec4899;
    --bg-color: #0f172a;
    --card-bg: rgba(30, 41, 59, 0.7);
    --text-color: #f8fafc;
    --text-muted: #94a3b8;
}

.home-container {
    font-family: 'Inter', sans-serif;
    background-color: #0f172a;
    background: linear-gradient(to bottom, #0f172a, #1e1b4b);
    color: #f8fafc;
    min-height: 100vh;
    overflow-x: hidden;
}

/* Navbar */
.navbar {
    position: fixed;
    top: 0;
    left: 0;
    width: 100%;
    z-index: 1000;
    padding: 1.5rem 0;
    transition: all 0.3s ease;
}

.navbar.scrolled {
    background: rgba(15, 23, 42, 0.8);
    backdrop-filter: blur(12px);
    padding: 1rem 0;
    border-bottom: 1px solid rgba(255, 255, 255, 0.1);
}

.nav-container {
    max-width: 1200px;
    margin: 0 auto;
    padding: 0 2rem;
    display: flex;
    justify-content: space-between;
    align-items: center;
}

.nav-logo {
    display: flex;
    align-items: center;
    gap: 0.75rem;
    font-weight: 700;
    font-size: 1.5rem;
    letter-spacing: -0.02em;
}

.logo-icon {
    width: 40px;
    height: 40px;
    background: linear-gradient(135deg, #6366f1, #ec4899);
    border-radius: 12px;
    display: flex;
    align-items: center;
    justify-content: center;
    box-shadow: 0 0 20px rgba(99, 102, 241, 0.5);
}

.logo-letter {
    font-size: 1.5rem;
    font-weight: 900;
    color: #fff;
    font-family: 'Inter', sans-serif;
    letter-spacing: -0.05em;
}

.nav-menu {
    display: flex;
    gap: 2.5rem;
    list-style: none;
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

.nav-actions {
    display: flex;
    align-items: center;
    gap: 1.5rem;
}

.lang-btn {
    background: transparent;
    border: 1px solid rgba(255,255,255,0.2);
    color: #fff;
    padding: 0.25rem 0.5rem;
    border-radius: 4px;
    cursor: pointer;
    font-size: 0.8rem;
}

.lang-btn.active {
    background: rgba(255,255,255,0.1);
    border-color: #fff;
}

.btn-glow {
    background: linear-gradient(90deg, #6366f1, #ec4899);
    border: none;
    padding: 0.75rem 1.5rem;
    border-radius: 99px;
    color: white;
    font-weight: 600;
    cursor: pointer;
    transition: transform 0.2s, box-shadow 0.2s;
    box-shadow: 0 0 15px rgba(99, 102, 241, 0.5);
}

.btn-glow:hover {
    transform: translateY(-2px);
    box-shadow: 0 0 25px rgba(99, 102, 241, 0.7);
}

/* Hero */
.hero {
    position: relative;
    padding-top: 180px;
    padding-bottom: 100px;
    text-align: center;
    overflow: hidden;
}

.hero-bg {
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  overflow: hidden;
  z-index: 0;
}

.hero-video {
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  object-fit: cover;
  z-index: 0;
}

.hero-animate-bg {
  position: absolute;
  top: -10%;
  left: -10%;
  width: 120%;
  height: 120%;
  background-image: url('~@/assets/images/ai-bg.png');
  background-size: cover;
  background-position: center;
  z-index: 0;
  animation: bgPan 20s ease-in-out infinite alternate;
}

@keyframes bgPan {
  0% {
    transform: scale(1) translate(0, 0);
  }
  100% {
    transform: scale(1.1) translate(-2%, -2%);
  }
}

.hero-overlay {
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  background: rgba(15, 23, 42, 0.6); /* Dark overlay for text readability */
  z-index: 1;
}

.glow-orb {
    position: absolute;
    border-radius: 50%;
    filter: blur(80px);
    z-index: 2; /* Ensure orbs are above video/overlay */
    opacity: 0.6;
}

.orb-1 {
    width: 400px;
    height: 400px;
    background: #6366f1;
    top: -100px;
    left: -100px;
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

.hero-content {
    position: relative;
    z-index: 1;
    max-width: 800px;
    margin: 0 auto;
    padding: 0 20px;
}

.hero-title {
    font-size: 4rem;
    line-height: 1.1;
    font-weight: 800;
    margin-bottom: 1.5rem;
    letter-spacing: -0.03em;
}

.gradient-text {
    background: linear-gradient(to right, #818cf8, #f472b6);
    -webkit-background-clip: text;
    background-clip: text;
    -webkit-text-fill-color: transparent;
}

.hero-subtitle {
    font-size: 1.25rem;
    color: #94a3b8;
    margin-bottom: 3rem;
    max-width: 600px;
    margin-left: auto;
    margin-right: auto;
}

/* Prompt Box */
.prompt-box {
    background: rgba(30, 41, 59, 0.6);
    backdrop-filter: blur(12px);
    border: 1px solid rgba(255, 255, 255, 0.1);
    padding: 0.75rem;
    border-radius: 16px;
    display: flex;
    gap: 1rem;
    box-shadow: 0 20px 40px rgba(0, 0, 0, 0.2);
    margin-bottom: 4rem;
    transition: transform 0.3s, border-color 0.3s;
}

.prompt-box:hover {
    transform: translateY(-2px);
    border-color: rgba(99, 102, 241, 0.5);
}

.prompt-input-wrapper {
    flex: 1;
    display: flex;
    align-items: center;
    padding: 0 1rem;
    gap: 1rem;
}

.magic-icon {
    color: #818cf8;
    font-size: 1.2rem;
}

.prompt-input {
    width: 100%;
    background: transparent;
    border: none;
    color: #fff;
    font-size: 1.1rem;
    outline: none;
}

.prompt-input::placeholder {
    color: #64748b;
}

.generate-btn {
    background: linear-gradient(135deg, #6366f1, #8b5cf6);
    border: none;
    padding: 1rem 2rem;
    border-radius: 12px;
    color: white;
    font-weight: 600;
    cursor: pointer;
    position: relative;
    overflow: hidden;
    transition: all 0.3s;
}

.generate-btn:hover {
    filter: brightness(1.1);
}

/* Stats */
.hero-stats {
    display: flex;
    justify-content: center;
    align-items: center;
    gap: 3rem;
}

.stat-item {
    display: flex;
    flex-direction: column;
    align-items: center;
}

.stat-num {
    font-size: 2rem;
    font-weight: 700;
    color: #fff;
}

.stat-desc {
    color: #94a3b8;
    font-size: 0.9rem;
    text-transform: uppercase;
    letter-spacing: 0.05em;
}

.stat-divider {
    width: 1px;
    height: 40px;
    background: rgba(255,255,255,0.1);
}

/* Features */
.section-header {
    text-align: center;
    margin-bottom: 4rem;
}

.section-header .section-title {
    margin-bottom: 1rem;
}

.section-header p {
    color: #94a3b8;
    font-size: 1.1rem;
}

/* Features */
.section-title {
    text-align: center;
    font-size: 2.5rem;
    font-weight: 700;
    margin-bottom: 4rem;
}

.features-grid {
    display: grid;
    grid-template-columns: repeat(auto-fit, minmax(250px, 1fr));
    gap: 2rem;
    padding: 0 20px;
}

.feature-card {
    background: rgba(30, 41, 59, 0.4);
    border: 1px solid rgba(255, 255, 255, 0.05);
    padding: 2rem;
    border-radius: 20px;
    transition: all 0.3s;
}

.feature-card:hover {
    background: rgba(30, 41, 59, 0.8);
    transform: translateY(-5px);
    border-color: rgba(99, 102, 241, 0.3);
}

.feature-icon-wrapper {
    width: 60px;
    height: 60px;
    background: rgba(99, 102, 241, 0.1);
    border-radius: 16px;
    display: flex;
    align-items: center;
    justify-content: center;
    margin-bottom: 1.5rem;
    color: #818cf8;
    font-size: 1.5rem;
}

.feature-icon-img {
    width: 100%;
    height: 100%;
    object-fit: cover;
}

.feature-card h3 {
    font-size: 1.25rem;
    margin-bottom: 0.75rem;
}

.feature-card p {
    color: #94a3b8;
    line-height: 1.6;
}

/* Model Groups */
.model-groups {
    padding: 6rem 0;
}

.model-grid {
    display: grid;
    grid-template-columns: repeat(auto-fit, minmax(350px, 1fr));
    gap: 1.5rem;
    padding: 0 20px;
}

.model-card {
    background: rgba(30, 41, 59, 0.4);
    border: 1px solid rgba(255, 255, 255, 0.05);
    border-radius: 16px;
    padding: 1.5rem;
    display: flex;
    align-items: flex-start;
    gap: 1rem;
    transition: all 0.3s ease;
    cursor: pointer;
}

.model-card:hover {
    background: rgba(30, 41, 59, 0.8);
    border-color: rgba(99, 102, 241, 0.3);
    transform: translateY(-2px);
}

.model-icon-wrapper {
    width: 48px;
    height: 48px;
    flex-shrink: 0;
    display: flex;
    align-items: center;
    justify-content: center;
    font-size: 2rem;
}

.model-card:nth-child(1) .model-icon-wrapper { color: #fff; }
.model-card:nth-child(2) .model-icon-wrapper { color: #8b5cf6; }
.model-card:nth-child(3) .model-icon-wrapper { color: #3b82f6; }
.model-card:nth-child(4) .model-icon-wrapper { color: #fff; }
.model-card:nth-child(5) .model-icon-wrapper { color: #06b6d4; }
.model-card:nth-child(6) .model-icon-wrapper { color: #3b82f6; }
.model-card:nth-child(7) .model-icon-wrapper { color: #fff; }
.model-card:nth-child(8) .model-icon-wrapper { color: #f59e0b; }
.model-card:nth-child(9) .model-icon-wrapper { color: #10b981; }
.model-card:nth-child(10) .model-icon-wrapper { color: #ea4335; }
.model-card:nth-child(11) .model-icon-wrapper { color: #fff; }
.model-card:nth-child(12) .model-icon-wrapper { color: #fff; }

.model-content h3 {
    font-size: 1.2rem;
    font-weight: 700;
    color: #fff;
    margin-bottom: 0.5rem;
}

.model-content p {
    font-size: 0.9rem;
    color: #94a3b8;
    line-height: 1.5;
    margin: 0;
}

/* API Section */
.api-section {
  padding: 100px 0;
}

.api-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(300px, 1fr));
  gap: 30px;
  margin-top: 50px;
}

.api-card {
  background: rgba(30, 41, 59, 0.4);
  border: 1px solid rgba(255, 255, 255, 0.05);
  border-radius: 16px;
  padding: 30px;
  transition: all 0.3s ease;
  cursor: pointer;
  display: flex;
  flex-direction: column;
  position: relative;
  overflow: hidden;
}

.api-card::before {
    content: '';
    position: absolute;
    top: 0;
    left: 0;
    width: 100%;
    height: 100%;
    background: linear-gradient(45deg, transparent, rgba(255, 255, 255, 0.03), transparent);
    transform: translateX(-100%);
    transition: 0.5s;
}

.api-card:hover::before {
    transform: translateX(100%);
}

.api-card:hover {
  border-color: #4facfe;
  background: rgba(30, 41, 59, 0.8);
  transform: translateY(-5px);
  box-shadow: 0 10px 30px rgba(0, 0, 0, 0.3);
}

.api-header {
  display: flex;
  align-items: center;
  margin-bottom: 20px;
}

.api-icon-box {
    width: 60px;
    height: 60px;
    background: rgba(79, 172, 254, 0.1);
    border-radius: 12px;
    display: flex;
    align-items: center;
    justify-content: center;
    margin-right: 15px;
    overflow: hidden;
}

.api-icon-img {
    width: 100%;
    height: 100%;
    object-fit: cover;
}

.api-title-box {
    display: flex;
    flex-direction: column;
}

.api-title {
  font-size: 18px;
  font-weight: 600;
  color: #fff;
  margin-bottom: 5px;
}

.api-method {
  background: rgba(79, 172, 254, 0.2);
  color: #4facfe;
  padding: 2px 8px;
  border-radius: 4px;
  font-weight: 700;
  font-size: 12px;
  align-self: flex-start;
  text-transform: uppercase;
}

.api-desc {
  color: #aaa;
  margin-bottom: 25px;
  line-height: 1.6;
  flex-grow: 1;
  font-size: 14px;
}

.api-footer {
    border-top: 1px solid rgba(255, 255, 255, 0.05);
    padding-top: 20px;
    display: flex;
    justify-content: flex-end;
}

.view-doc {
    color: #fff;
    font-size: 14px;
    font-weight: 500;
    display: flex;
    align-items: center;
    gap: 8px;
    transition: color 0.3s;
}

.api-card:hover .view-doc {
    color: #4facfe;
}

@media (max-width: 768px) {
    .api-grid {
        grid-template-columns: 1fr;
    }
}
/* Showcase */
.showcase {
    padding: 6rem 0;
}

.video-grid {
    display: grid;
    grid-template-columns: repeat(auto-fit, minmax(280px, 1fr));
    gap: 2rem;
    padding: 0 20px;
}

.video-card {
    background: #1e293b;
    border-radius: 16px;
    overflow: hidden;
    position: relative;
    aspect-ratio: 16/9;
    cursor: pointer;
}

.video-placeholder {
    width: 100%;
    height: 100%;
    background: #0f172a;
    display: flex;
    align-items: center;
    justify-content: center;
    transition: all 0.3s;
}

.video-card:hover .video-placeholder {
    background: #000;
}

.video-placeholder i {
    font-size: 3rem;
    color: rgba(255,255,255,0.2);
    transition: all 0.3s;
}

.video-card:hover .video-placeholder i {
    color: #fff;
    transform: scale(1.1);
}

.showcase-image {
    width: 100%;
    height: 100%;
    object-fit: cover;
    transition: transform 0.5s;
}

.video-card:hover .showcase-image {
    transform: scale(1.1);
}

.play-overlay {
    position: absolute;
    top: 0;
    left: 0;
    width: 100%;
    height: 100%;
    background: rgba(0,0,0,0.3);
    display: flex;
    align-items: center;
    justify-content: center;
    opacity: 0;
    transition: opacity 0.3s;
}

.video-card:hover .play-overlay {
    opacity: 1;
}

.play-overlay i {
    font-size: 3rem;
    color: #fff;
    transform: scale(0.8);
    transition: transform 0.3s;
}

.video-card:hover .play-overlay i {
    transform: scale(1);
}

.video-info {
    position: absolute;
    bottom: 0;
    left: 0;
    width: 100%;
    padding: 1rem;
    background: linear-gradient(to top, rgba(0,0,0,0.8), transparent);
    display: flex;
    gap: 0.5rem;
    opacity: 0;
    transition: opacity 0.3s;
}

.video-card:hover .video-info {
    opacity: 1;
}

.prompt-tag {
    background: rgba(255,255,255,0.2);
    backdrop-filter: blur(4px);
    padding: 0.25rem 0.75rem;
    border-radius: 99px;
    font-size: 0.75rem;
    font-weight: 500;
}

/* Pricing */
.pricing {
    padding: 6rem 0;
}

.pricing-cards {
    display: flex;
    justify-content: center;
    gap: 2rem;
    flex-wrap: wrap;
    padding: 0 20px;
}

.pricing-card {
    background: rgba(30, 41, 59, 0.4);
    border: 1px solid rgba(255, 255, 255, 0.05);
    padding: 2rem;
    border-radius: 24px;
    width: 220px;
    text-align: center;
    transition: all 0.3s;
    display: flex;
    flex-direction: column;
    justify-content: space-between;
}

.pricing-card:hover {
    background: rgba(30, 41, 59, 0.8);
    transform: translateY(-5px);
    border-color: rgba(99, 102, 241, 0.3);
}

.price {
    font-size: 2rem;
    font-weight: 700;
    margin-bottom: 1rem;
    color: #fff;
}

.points {
    color: #6366f1;
    font-size: 1.1rem;
    font-weight: 600;
    margin-bottom: 0.5rem;
}

.discount {
    color: #ec4899;
    font-size: 0.9rem;
    margin-bottom: 2rem;
}

.btn-outline {
    background: transparent;
    border: 1px solid rgba(255,255,255,0.2);
    color: #fff;
    padding: 0.75rem 1.5rem;
    border-radius: 99px;
    width: 100%;
    cursor: pointer;
    transition: all 0.3s;
}

.btn-outline:hover {
    border-color: #fff;
    background: rgba(255,255,255,0.05);
}

/* Footer */
.footer {
    padding: 4rem 0 2rem;
    border-top: 1px solid rgba(255,255,255,0.05);
}

.footer-content {
    display: flex;
    justify-content: space-between;
    align-items: center;
    margin-bottom: 3rem;
    padding: 0 20px;
}

.footer-brand span {
    font-size: 1.5rem;
    font-weight: 700;
    color: #fff;
}

.footer-brand p {
    color: #64748b;
    margin-top: 0.5rem;
}

.footer-links {
    display: flex;
    gap: 2rem;
}

.footer-links a {
    color: #94a3b8;
    text-decoration: none;
    transition: color 0.3s;
}

.footer-links a:hover {
    color: #fff;
}

.copyright {
    text-align: center;
    color: #475569;
    font-size: 0.9rem;
}

/* Animations */
@keyframes float {
    0%, 100% { transform: translate(0, 0); }
    50% { transform: translate(30px, -30px); }
}

/* Mobile Responsive */
@media (max-width: 768px) {
    .hero-title {
        font-size: 2.5rem;
    }
    
    .nav-menu {
        display: none;
    }
    
    .hero-stats {
        flex-direction: column;
        gap: 1.5rem;
    }
    
    .stat-divider {
        width: 40px;
        height: 1px;
    }
    
    .pricing-card.popular {
        transform: scale(1);
    }
}

.user-info-display {
  display: flex;
  align-items: center;
  gap: 15px;
}

.user-credits {
  font-size: 14px;
  font-weight: 600;
  color: #409EFF;
}

.avatar-container {
  cursor: pointer;
}

.avatar-wrapper {
  display: flex;
  align-items: center;
  gap: 8px;
}

.user-avatar {
  width: 32px;
  height: 32px;
  border-radius: 50%;
  object-fit: cover;
  border: 2px solid rgba(255, 255, 255, 0.2);
}

.user-name {
  color: #fff;
  font-size: 14px;
  font-weight: 500;
}
</style>