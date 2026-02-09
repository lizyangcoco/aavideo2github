<template>
  <div class="doc-page">
    <div class="page-bg">
      <div class="glow-orb orb-1"></div>
      <div class="glow-orb orb-2"></div>
    </div>

    <!-- Navigation -->
    <div class="navigation-bar">
      <div class="nav-left">
        <div class="logo-icon">
          <i class="fas fa-book"></i>
        </div>
        <span class="nav-title">API Documentation</span>
      </div>
      <div class="nav-right">
        <router-link to="/home" class="nav-link">Home</router-link>
        <router-link to="/debug/index" class="nav-link">Debug Tool</router-link>
      </div>
    </div>

    <div class="doc-container">
      <div class="doc-layout">
        <!-- Sidebar TOC -->
        <aside class="doc-sidebar">
          <div class="sidebar-header">
            <h3>Table of Contents</h3>
          </div>
          <nav class="toc-nav">
            <ul class="toc-list">
              <li
                v-for="heading in tableOfContents"
                :key="heading.id"
                :class="['toc-item', `toc-level-${heading.level}`, { active: activeHeading === heading.id }]"
              >
                <a :href="`#${heading.id}`" @click.prevent="scrollToHeading(heading.id)">
                  {{ heading.text }}
                </a>
              </li>
            </ul>
          </nav>
        </aside>

        <!-- Main Content -->
        <main class="doc-content">
          <div class="glass-panel">
            <div v-if="loading" class="loading-state">
              <i class="el-icon-loading"></i>
              <p>Loading documentation...</p>
            </div>
            <div v-else-if="error" class="error-state">
              <i class="el-icon-warning"></i>
              <p>{{ error }}</p>
            </div>
            <div v-else class="markdown-body" v-html="renderedMarkdown"></div>
          </div>
        </main>
      </div>
    </div>
  </div>
</template>

<script>
import * as marked from 'marked'

export default {
  name: 'Documentation',
  data() {
    return {
      markdownContent: '',
      renderedMarkdown: '',
      tableOfContents: [],
      activeHeading: '',
      loading: true,
      error: null
    }
  },
  mounted() {
    console.log('Documentation component mounted')
    this.loadMarkdown()
    window.addEventListener('scroll', this.updateActiveHeading)
  },
  beforeDestroy() {
    window.removeEventListener('scroll', this.updateActiveHeading)
  },
  methods: {
    preprocessMarkdown(text) {
      // Clean up the markdown text
      let processed = text
      
      // 1. Convert Windows line endings to Unix
      processed = processed.replace(/\r\n/g, '\n').replace(/\r/g, '\n')
      
      // 2. Convert bold text that looks like headers to actual headers
      // Match lines that are just **Text** with optional anchor tags
      processed = processed.replace(/^(?:<a[^>]*><\/a>)?(\*\*[^*]+\*\*)\s*$/gm, (match, boldText) => {
        // Remove the ** markers
        const text = boldText.replace(/\*\*/g, '')
        // Convert to h2 header
        return `## ${text}`
      })
      
      // 3. Fix table separators - replace :- with proper markdown table syntax
      processed = processed.replace(/\|\s*:-\s*\|/g, '| --- |')
      processed = processed.replace(/\|\s*:-\s*/g, '| --- ')
      processed = processed.replace(/\s*:-\s*\|/g, ' --- |')
      
      // 4. Ensure tables have proper spacing
      processed = processed.replace(/(\|[^\n]+\|)\n(\|[^\n]+\|)/g, '$1\n$2')
      
      return processed
    },
    
    async loadMarkdown() {
      try {
        this.loading = true
        this.error = null
        
        console.log('Loading markdown file...')
        // Load markdown file using fetch from public directory
        const response = await fetch('/Aud-API-EN.md')
        if (!response.ok) {
          throw new Error(`HTTP error! status: ${response.status}`)
        }
        const text = await response.text()
        console.log('Markdown file loaded, size:', text.length)
        
        // Preprocess the markdown
        this.markdownContent = this.preprocessMarkdown(text)
        console.log('Markdown preprocessed, size:', this.markdownContent.length)
        
        // Configure marked for version 4.x with full HTML and GFM support
        marked.marked.setOptions({
          breaks: true,           // Convert \n to <br>
          gfm: true,             // GitHub Flavored Markdown
          headerIds: true,       // Add IDs to headings
          mangle: false,         // Don't escape autolinked email addresses
          sanitize: false,       // Don't sanitize HTML (allow raw HTML)
          smartLists: true,      // Use smarter list behavior
          smartypants: false,    // Don't use smart typography
          tables: true,          // Support GFM tables
          pedantic: false        // Don't conform to obscure markdown.pl bugs
        })
        
        console.log('Rendering markdown...')
        // Render markdown to HTML using marked 4.x API
        this.renderedMarkdown = marked.marked(this.markdownContent)
        console.log('Rendered HTML length:', this.renderedMarkdown.length)
        
        console.log('Markdown rendered, extracting TOC...')
        // Extract TOC after rendering
        this.$nextTick(() => {
          this.extractTableOfContents()
        })
        
        this.loading = false
        console.log('Documentation loaded successfully')
      } catch (err) {
        console.error('Error loading markdown:', err)
        console.error('Error details:', err.message, err.stack)
        this.error = `Failed to load documentation: ${err.message}`
        this.loading = false
      }
    },
    
    extractTableOfContents() {
      const headings = []
      const contentEl = this.$el.querySelector('.markdown-body')
      
      if (!contentEl) return
      
      // Find all h1, h2, h3 headings
      const headingElements = contentEl.querySelectorAll('h1, h2, h3')
      
      headingElements.forEach((heading, index) => {
        const level = parseInt(heading.tagName.substring(1))
        const text = heading.textContent.trim()
        
        // Create or use existing ID
        let id = heading.id
        if (!id) {
          id = `heading-${index}`
          heading.id = id
        }
        
        headings.push({
          id,
          text,
          level,
          element: heading
        })
      })
      
      this.tableOfContents = headings
    },
    
    scrollToHeading(id) {
      const element = document.getElementById(id)
      if (element) {
        const navHeight = 80 // Height of fixed navigation
        const elementPosition = element.getBoundingClientRect().top + window.pageYOffset
        const offsetPosition = elementPosition - navHeight
        
        window.scrollTo({
          top: offsetPosition,
          behavior: 'smooth'
        })
        
        this.activeHeading = id
      }
    },
    
    updateActiveHeading() {
      const scrollPosition = window.scrollY + 100
      
      for (let i = this.tableOfContents.length - 1; i >= 0; i--) {
        const heading = this.tableOfContents[i]
        const element = document.getElementById(heading.id)
        
        if (element && element.offsetTop <= scrollPosition) {
          this.activeHeading = heading.id
          break
        }
      }
    }
  }
}
</script>

<style scoped>
@import url('https://fonts.googleapis.com/css2?family=Inter:wght@300;400;600;700&display=swap');

.doc-page {
  min-height: 100vh;
  background-color: #0f172a;
  background: linear-gradient(to bottom, #0f172a, #1e1b4b);
  position: relative;
  font-family: 'Inter', sans-serif;
  color: #e2e8f0;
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
.doc-container {
  max-width: 1400px;
  margin: 0 auto;
  padding: 80px 20px 60px;
  position: relative;
  z-index: 1;
}

.doc-layout {
  display: grid;
  grid-template-columns: 280px 1fr;
  gap: 2rem;
  align-items: start;
}

/* Sidebar */
.doc-sidebar {
  position: sticky;
  top: 100px;
  background: rgba(30, 41, 59, 0.4);
  backdrop-filter: blur(12px);
  border: 1px solid rgba(255, 255, 255, 0.05);
  border-radius: 12px;
  padding: 1.5rem;
  max-height: calc(100vh - 120px);
  overflow-y: auto;
}

.sidebar-header h3 {
  font-size: 1rem;
  font-weight: 600;
  color: #fff;
  margin: 0 0 1rem 0;
  padding-bottom: 0.75rem;
  border-bottom: 1px solid rgba(255, 255, 255, 0.1);
}

.toc-nav {
  overflow-y: auto;
}

.toc-list {
  list-style: none;
  padding: 0;
  margin: 0;
}

.toc-item {
  margin-bottom: 0.5rem;
}

.toc-item a {
  display: block;
  color: #94a3b8;
  text-decoration: none;
  font-size: 0.875rem;
  line-height: 1.5;
  padding: 0.375rem 0.5rem;
  border-radius: 4px;
  transition: all 0.2s;
}

.toc-item a:hover {
  color: #fff;
  background: rgba(255, 255, 255, 0.05);
}

.toc-item.active a {
  color: #818cf8;
  background: rgba(129, 140, 248, 0.1);
  font-weight: 500;
}

.toc-level-1 {
  margin-left: 0;
}

.toc-level-2 {
  margin-left: 1rem;
}

.toc-level-3 {
  margin-left: 2rem;
  font-size: 0.8125rem;
}

/* Main Content */
.doc-content {
  min-width: 0;
}

.glass-panel {
  background: rgba(30, 41, 59, 0.4);
  backdrop-filter: blur(12px);
  border: 1px solid rgba(255, 255, 255, 0.05);
  border-radius: 16px;
  padding: 3rem;
  box-shadow: 0 4px 20px rgba(0, 0, 0, 0.2);
}

/* Loading & Error States */
.loading-state,
.error-state {
  text-align: center;
  padding: 4rem 2rem;
  color: #94a3b8;
}

.loading-state i,
.error-state i {
  font-size: 3rem;
  margin-bottom: 1rem;
  display: block;
}

.error-state {
  color: #f87171;
}

/* Markdown Styles */
.markdown-body {
  color: #cbd5e1;
  line-height: 1.7;
}

.markdown-body h1,
.markdown-body h2,
.markdown-body h3,
.markdown-body h4,
.markdown-body h5,
.markdown-body h6 {
  color: #fff;
  font-weight: 600;
  margin-top: 2rem;
  margin-bottom: 1rem;
  scroll-margin-top: 100px;
}

.markdown-body h1 {
  font-size: 2.25rem;
  background: linear-gradient(to right, #818cf8, #f472b6);
  -webkit-background-clip: text;
  background-clip: text;
  -webkit-text-fill-color: transparent;
  border-bottom: 1px solid rgba(255, 255, 255, 0.1);
  padding-bottom: 0.5rem;
}

.markdown-body h2 {
  font-size: 1.75rem;
  color: #e2e8f0;
}

.markdown-body h3 {
  font-size: 1.375rem;
  color: #cbd5e1;
}

.markdown-body p {
  margin-bottom: 1rem;
}

.markdown-body a {
  color: #818cf8;
  text-decoration: none;
  transition: color 0.2s;
}

.markdown-body a:hover {
  color: #a5b4fc;
  text-decoration: underline;
}

.markdown-body code {
  background: rgba(15, 23, 42, 0.6);
  padding: 0.2rem 0.4rem;
  border-radius: 4px;
  font-family: 'Consolas', 'Monaco', monospace;
  font-size: 0.875em;
  color: #a5b4fc;
}

.markdown-body pre {
  background: #1e293b;
  padding: 1rem;
  border-radius: 8px;
  overflow-x: auto;
  margin: 1rem 0;
  border: 1px solid rgba(255, 255, 255, 0.1);
}

.markdown-body pre code {
  background: none;
  padding: 0;
  color: #e2e8f0;
}

.markdown-body table {
  width: 100%;
  border-collapse: collapse;
  margin: 1.5rem 0;
  background: rgba(15, 23, 42, 0.3);
  border-radius: 8px;
  overflow: hidden;
}

.markdown-body th,
.markdown-body td {
  padding: 0.75rem 1rem;
  text-align: left;
  border-bottom: 1px solid rgba(255, 255, 255, 0.05);
}

.markdown-body th {
  background: rgba(255, 255, 255, 0.05);
  color: #fff;
  font-weight: 600;
}

.markdown-body td {
  color: #cbd5e1;
}

.markdown-body ul,
.markdown-body ol {
  margin: 1rem 0;
  padding-left: 2rem;
}

.markdown-body li {
  margin-bottom: 0.5rem;
}

.markdown-body blockquote {
  border-left: 4px solid #6366f1;
  padding-left: 1rem;
  margin: 1rem 0;
  color: #94a3b8;
  font-style: italic;
}

.markdown-body hr {
  border: none;
  border-top: 1px solid rgba(255, 255, 255, 0.1);
  margin: 2rem 0;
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

/* Responsive */
@media (max-width: 1024px) {
  .doc-layout {
    grid-template-columns: 1fr;
  }
  
  .doc-sidebar {
    position: relative;
    top: 0;
    max-height: 400px;
  }
}

@media (max-width: 768px) {
  .glass-panel {
    padding: 1.5rem;
  }
  
  .markdown-body h1 {
    font-size: 1.75rem;
  }
  
  .markdown-body h2 {
    font-size: 1.5rem;
  }
  
  .markdown-body h3 {
    font-size: 1.25rem;
  }
}
</style>
