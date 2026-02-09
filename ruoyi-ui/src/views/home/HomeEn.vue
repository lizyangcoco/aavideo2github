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
          <li><a href="#features" class="nav-link">Features</a></li>
          <li><a href="#showcase" class="nav-link">Showcase</a></li>
          <li><a href="#pricing" class="nav-link">Pricing</a></li>
          <li><a href="#api" class="nav-link">API</a></li>
          <li><router-link to="/debug/index" class="nav-link">Debug</router-link></li>
          <li><a href="https://ai.feishu.cn/docx/K2ZUdVCDRoWfZjxw077cDFdjnee?from=from_copylink" target="_blank" class="nav-link">Docs</a></li>
          <li><router-link to="/Contact" class="nav-link">Contact</router-link></li>
        </ul>
        <div class="nav-actions">
           <div class="language-switch">
                <button class="lang-btn active" data-lang="en" @click="changeLanguage('en')">EN</button>
            </div>
          <template v-if="token">
             <div class="user-info-display">
                <span class="user-credits">Credits: {{ userPoints }}</span>
                <el-dropdown class="avatar-container" trigger="hover">
                  <div class="avatar-wrapper">
                    <img :src="avatar" class="user-avatar">
                    <span class="user-name">{{ nickName }}</span>
                  </div>
                  <el-dropdown-menu slot="dropdown">
                    <router-link to="/user/profile">
                      <el-dropdown-item>Profile</el-dropdown-item>
                    </router-link>
                    <router-link to="/index">
                      <el-dropdown-item>Dashboard</el-dropdown-item>
                    </router-link>
                    <el-dropdown-item divided @click.native="logout">
                      <span>Logout</span>
                    </el-dropdown-item>
                  </el-dropdown-menu>
                </el-dropdown>
             </div>
          </template>
          <template v-else>
            <button class="btn-glow" @click="login">Get Started</button>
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
          Enterprise-grade <span class="gradient-text">Future Labs API</span>
        </h1>
        <p class="hero-subtitle">
          Stable, High-Concurrency, Easy-to-Use. The infrastructure for your AI video applications.
        </p>
        
        <!-- Prompt Simulation -->
        <div class="prompt-box">
          <div class="prompt-input-wrapper">
            <i class="fas fa-magic magic-icon"></i>
            <input type="text" placeholder="curl -X POST https://api.audapi.com/v1/videos/generate ..." class="prompt-input" readonly>
          </div>
          <button class="generate-btn" @click="login">
            <span>Get Key</span>
            <div class="btn-particles"></div>
          </button>
        </div>

        <div class="hero-stats">
          <div class="stat-item">
            <span class="stat-num">99.99%</span>
            <span class="stat-desc">Uptime SLA</span>
          </div>
           <div class="stat-divider"></div>
          <div class="stat-item">
            <span class="stat-num">TP99</span>
            <span class="stat-desc">Low Latency</span>
          </div>
           <div class="stat-divider"></div>
          <div class="stat-item">
            <span class="stat-num">10M+</span>
            <span class="stat-desc">Daily Requests</span>
          </div>
        </div>
      </div>
    </section>

    <!-- Features Section -->
    <section id="features" class="features">
      <div class="container">
        <h2 class="section-title">Why Choose Us</h2>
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

    <!-- Model Groups Section
    <section id="model-groups" class="model-groups">
      <div class="container">
        <h2 class="section-title">Model Groups</h2>
        <div class="model-grid">
          <div class="model-card" v-for="(group, index) in modelGroups" :key="index">
            <div class="model-icon-wrapper">
               <i :class="group.icon"></i>
            </div>
            <div class="model-content">
                <h3>{{ group.title }}</h3>
                <p>{{ group.desc }}</p>
            </div>
          </div>
        </div>
      </div>
    </section> -->

    <!-- Showcase Section -->
    <section id="showcase" class="showcase">
      <div class="container">
        <h2 class="section-title">Made with AI</h2>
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
                    <h2 class="section-title">Pricing</h2>
                    <p>Flexible plans for every creator</p>
                </div>
                 <div class="pricing-cards">
                    <div class="pricing-card">
                        <div class="price">$10</div>
                        <div class="points">2,000 Credits</div>
                        <div class="discount">Generate over 100 Videos</div>
                        <button class="btn-outline" @click="login">Purchase</button>
                    </div>
                    <div class="pricing-card">
                        <div class="price">$50</div>
                        <div class="points">10,000 Credits</div>
                        <div class="discount">Generate over 500 Videos</div>
                        <button class="btn-outline" @click="login">Purchase</button>
                    </div>
                    <div class="pricing-card">
                        <div class="price">$100</div>
                        <div class="points">20,000 Credits</div>
                        <div class="discount">Generate over 1,000 Videos</div>
                        <button class="btn-outline" @click="login">Purchase</button>
                    </div>
                    <div class="pricing-card custom-card">
                        <div class="price">Custom</div>
                        <div class="points">Minimum $2</div>
                        <div class="discount">$1 increments</div>
                        <button class="btn-outline" @click="login">Purchase</button>
                    </div>
                </div>
            </div>
     </section>

    <!-- API Section -->
    <section id="api" class="api-section">
      <div class="container">
        <h2 class="section-title">API Reference</h2>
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
                <span class="view-doc">View Documentation <i class="fas fa-arrow-right"></i></span>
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
                <p>Empowering creativity with AI.</p>
            </div>
            <div class="footer-links">
                <router-link to="/TermsOfService">Terms</router-link>
                <router-link to="/PrivacyPolicy">Privacy</router-link>
                <router-link to="/Contact">Contact</router-link>
            </div>
        </div>
        <div class="copyright">
            &copy; 2025 Future Labs API. All rights reserved.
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
  name: 'HomeEn',
  data() {
    return {
      language: 'en',
      isScrolled: false,
      userPoints: 0,
      features: [
        { image: require('@/assets/images/icons/high-stability.png'), title: 'High Stability', desc: 'Distributed architecture ensuring 99.99% availability for your critical applications.' },
        { image: require('@/assets/images/icons/easy-integration.png'), title: 'Easy Integration', desc: 'Standard OpenAPI specification with multi-language SDKs for rapid development.' },
        { image: require('@/assets/images/icons/smart-monitoring.png'), title: 'Smart Monitoring', desc: 'Real-time usage analytics, multi-dimensional statistics, and trend analysis.' },
        { image: require('@/assets/images/icons/token-system.png'), title: 'Token System', desc: 'Flexible pay-as-you-go pricing. Pay only for what you generate with transparent costs.' }
      ],
      modelGroups: [
        { icon: 'fas fa-robot', title: 'OpenAI Models', desc: "OpenAI's state-of-the-art AI models for text, image, and multimodal applications, Sora2 is..." },
        { icon: 'fas fa-cube', title: 'Wan 2.5 Models', desc: 'Wan 2.5 enables synchronized audio-video generation in a single step, delivering richer...' },
        { icon: 'fas fa-chart-bar', title: 'Seedream AI Models', desc: 'Seedream integrates image generation and image editing capabilities into a single, unified...' },
        { icon: 'fas fa-layer-group', title: 'Wan 2.2 Models', desc: 'WAN 2.2, optimized by WaveSpeedAI, delivers cutting-edge AI content generation with super...' },
        { icon: 'fas fa-star', title: 'Dreamina AI Models', desc: "ByteDance Dreamina's advanced AI technology for image and video generation" },
        { icon: 'fas fa-video', title: 'Seedance Video Models', desc: 'ByteDance Seedance provides professional AI video generation and creative tools.' },
        { icon: 'fas fa-pen-nib', title: 'Flux Image Tools', desc: 'Black Forest\'s Flux, optimized by WaveSpeedAI, delivers high-speed AI image generation with...' },
        { icon: 'fas fa-circle-notch', title: 'Minmax Hailuo Models', desc: 'Minimax Hailuo 2.3 for professional video generation, plus speech synthesis models.' },
        { icon: 'fas fa-film', title: 'Kling Models', desc: "Kuaishou's Kling delivers state-of-the-art AI video generation with superior realism." },
        { icon: 'fab fa-google', title: 'Google Models', desc: "Google's cutting-edge AI models deliver high-performance image and video models" },
        { icon: 'fas fa-image', title: 'Flux Kontext Models', desc: "Black Forest Labs' FLUX.1 Kontext delivers state-of-the-art AI image editing with context..." },
        { icon: 'fas fa-running', title: 'Runwayml AI Models', desc: 'AI-Powered Picture Magic — Generate videos from images with AI. Perfect for stories and...' }
      ],
      apiList: [
        {
          image: require('@/assets/images/icons/api-text2video.png'),
          title: 'Text-to-Video',
          method: 'POST',
          url: 'https://www.imagine-future.com/prod-api/ai/avu/text2video',
          desc: 'Generate videos from text descriptions. Supports general and anime styles.',
          code: 'curl -X POST .../text2video -d \'{"prompt": "A cinematic shot..."}\'',
          docUrl: 'https://ai.feishu.cn/docx/K2ZUdVCDRoWfZjxw077cDFdjnee'
        },
        {
          image: require('@/assets/images/icons/api-image2video.png'),
          title: 'Image-to-Video',
          method: 'POST',
          url: 'https://www.imagine-future.com/prod-api/ai/avu/image2video',
          desc: 'Animate static images. Use the first frame to generate a video.',
          code: 'curl -X POST .../image2video -d \'{"images": ["url..."], "prompt": "..."}\'',
          docUrl: 'https://ai.feishu.cn/docx/K2ZUdVCDRoWfZjxw077cDFdjnee'
        },
        {
          image: require('@/assets/images/icons/api-reference.png'),
          title: 'Reference Video',
          method: 'POST',
          url: 'https://www.imagine-future.com/prod-api/ai/avu/reference2video',
          desc: 'Generate videos with consistent subjects using reference images.',
          code: 'curl -X POST .../reference2video -d \'{"images": ["ref1", "ref2"], "prompt": "..."}\'',
          docUrl: 'https://ai.feishu.cn/docx/K2ZUdVCDRoWfZjxw077cDFdjnee'
        },
        {
          image: require('@/assets/images/icons/api-image2video.png'),
          title: 'Start-End Video',
          method: 'POST',
          url: 'https://www.imagine-future.com/prod-api/ai/avu/start-end2video',
          desc: 'Generate video transitions between a first and last frame image.',
          code: 'curl -X POST .../start-end2video -d \'{"images": ["start", "end"], "prompt": "..."}\'',
          docUrl: 'https://ai.feishu.cn/docx/K2ZUdVCDRoWfZjxw077cDFdjnee'
        },
        {
          image: require('@/assets/images/icons/api-reference.png'),
          title: 'Scene Template',
          method: 'POST',
          url: 'https://www.imagine-future.com/prod-api/ai/avu/template2video',
          desc: 'Create videos using pre-defined scene templates like "Hug" or "Kiss".',
          code: 'curl -X POST .../template2video -d \'{"template": "hug", "images": ["..."]}\'',
          docUrl: 'https://ai.feishu.cn/docx/K2ZUdVCDRoWfZjxw077cDFdjnee'
        },
        {
          image: require('@/assets/images/icons/api-text2video.png'),
          title: 'Template Story',
          method: 'POST',
          url: 'https://www.imagine-future.com/prod-api/ai/avu/template-story',
          desc: 'Generate complete stories or finished films from templates.',
          code: 'curl -X POST .../template-story -d \'{"story": "love_story", "images": ["..."]}\'',
          docUrl: 'https://ai.feishu.cn/docx/K2ZUdVCDRoWfZjxw077cDFdjnee'
        },
        {
          image: require('@/assets/images/icons/api-image2video.png'),
          title: 'Intelligent Ultra HD',
          method: 'POST',
          url: 'https://www.imagine-future.com/prod-api/ai/avu/upscale-new',
          desc: 'Upscale videos to 4K/8K resolution using AI super-resolution.',
          code: 'curl -X POST .../upscale-new -d \'{"video_creation_id": "...", "upscale_resolution": "4K"}\'',
          docUrl: 'https://ai.feishu.cn/docx/K2ZUdVCDRoWfZjxw077cDFdjnee'
        }
      ],
      showcaseItems: [
        { image: require('@/assets/images/ai-showcase/cyberpunk.png'), tag: 'Cyberpunk', prompt: 'Futuristic city' },
        { image: require('@/assets/images/ai-showcase/nature.png'), tag: 'Nature', prompt: 'Mountain lake' },
        { image: require('@/assets/images/ai-showcase/anime.png'), tag: 'Anime', prompt: 'Magical girl' },
        { image: require('@/assets/images/ai-showcase/abstract.png'), tag: 'Abstract', prompt: 'Fluid art' }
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
      // Implement language switching logic here
      // In a real app, you might emit an event or use a store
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
    overflow: hidden;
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