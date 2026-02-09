<template>
  <div class="privacy-policy-page">
    <!-- Navigation -->
    <nav class="navbar">
      <div class="nav-container">
        <div class="nav-logo" @click="goHome">
          <div class="logo-icon">
            <span class="logo-letter">A</span>
          </div>
          <span>Aud API</span>
        </div>
        <button class="btn-back" @click="goHome">
          <i class="el-icon-arrow-left"></i> Back to Home
        </button>
      </div>
    </nav>

    <!-- Hero Section -->
    <section class="hero">
      <div class="hero-bg">
        <div class="glow-orb orb-1"></div>
        <div class="glow-orb orb-2"></div>
      </div>
      <div class="hero-content">
        <h1 class="hero-title">
          <span class="gradient-text">Privacy Policy</span>
        </h1>
        <p class="hero-subtitle">
          Your privacy is important to us. Learn how we protect your data.
        </p>
      </div>
    </section>

    <!-- Content Section -->
    <section class="content-section">
      <div class="container">
        <div class="policy-card">
          <div class="last-updated">
            <i class="el-icon-time"></i> Last Updated: December 2, 2025
          </div>

          <div class="policy-content">
            <section class="policy-section">
              <h2><i class="el-icon-info"></i> Introduction</h2>
              <p>Welcome to <strong>Aud API</strong> (the "Service"). This Privacy Policy explains how we collect, use, disclose, and safeguard your information when you visit our website, use our services, or interact with us. Please read this privacy policy carefully. If you do not agree with the terms of this privacy policy, please do not access the Service.</p>
            </section>

            <section class="policy-section">
              <h2><i class="el-icon-folder"></i> Information We Collect</h2>
              <p>We may collect information about you in a variety of ways, including:</p>
              
              <div class="info-grid">
                <div class="info-card">
                  <div class="info-icon">
                    <i class="el-icon-user"></i>
                  </div>
                  <h3>Personal Information</h3>
                  <p>Name, email address, phone number, billing address, and payment information when you register an account or make a purchase.</p>
                </div>
                
                <div class="info-card">
                  <div class="info-icon">
                    <i class="el-icon-data-analysis"></i>
                  </div>
                  <h3>Usage Information</h3>
                  <p>Information about how you access and use our services, including browsing history, search queries, and API usage patterns.</p>
                </div>
                
                <div class="info-card">
                  <div class="info-icon">
                    <i class="el-icon-mobile-phone"></i>
                  </div>
                  <h3>Device Information</h3>
                  <p>Hardware model, operating system, unique device identifiers, IP address, and mobile network information.</p>
                </div>
                
                <div class="info-card">
                  <div class="info-icon">
                    <i class="el-icon-pie-chart"></i>
                  </div>
                  <h3>Cookies & Tracking</h3>
                  <p>We use cookies and similar tracking technologies to track activity on our website and store certain information.</p>
                </div>
              </div>
            </section>

            <section class="policy-section">
              <h2><i class="el-icon-setting"></i> How We Use Your Information</h2>
              <p>We use the information we collect to:</p>
              <ul class="feature-list">
                <li><i class="el-icon-check"></i> Provide, maintain, and improve our AI video generation services</li>
                <li><i class="el-icon-check"></i> Process your transactions and manage API credits</li>
                <li><i class="el-icon-check"></i> Send you technical notices, updates, and security alerts</li>
                <li><i class="el-icon-check"></i> Respond to your comments, questions, and customer service requests</li>
                <li><i class="el-icon-check"></i> Monitor and analyze usage trends and activities</li>
                <li><i class="el-icon-check"></i> Detect, investigate, and prevent fraudulent transactions</li>
                <li><i class="el-icon-check"></i> Personalize your experience with our services</li>
              </ul>
            </section>

            <section class="policy-section">
              <h2><i class="el-icon-share"></i> Information Sharing and Disclosure</h2>
              <p>We may share your information with:</p>
              
              <div class="sharing-cards">
                <div class="sharing-card">
                  <h4><i class="el-icon-service"></i> Service Providers</h4>
                  <p>Third-party service providers who perform services on our behalf, such as payment processing and cloud hosting.</p>
                </div>
                
                <div class="sharing-card">
                  <h4><i class="el-icon-connection"></i> Business Partners</h4>
                  <p>Our business partners to offer you certain products, services, or promotions that may be of interest to you.</p>
                </div>
                
                <div class="sharing-card">
                  <h4><i class="el-icon-document"></i> Legal Requirements</h4>
                  <p>When required by law or in response to valid requests by public authorities or legal processes.</p>
                </div>
                
                <div class="sharing-card">
                  <h4><i class="el-icon-office-building"></i> Business Transfers</h4>
                  <p>In connection with any merger, sale of company assets, or acquisition of all or a portion of our business.</p>
                </div>
              </div>
            </section>

            <section class="policy-section">
              <h2><i class="el-icon-lock"></i> Data Security</h2>
              <p>We use administrative, technical, and physical security measures to help protect your personal information. We implement industry-standard encryption protocols (SSL/TLS) for data transmission and storage. While we have taken reasonable steps to secure the personal information you provide to us, please be aware that despite our efforts, no security measures are perfect or impenetrable, and no method of data transmission can be guaranteed against any interception or other type of misuse.</p>
            </section>

            <section class="policy-section">
              <h2><i class="el-icon-s-tools"></i> Your Rights and Choices</h2>
              <p>Depending on your location, you may have the right to:</p>
              <ul class="feature-list">
                <li><i class="el-icon-view"></i> Access the personal information we hold about you</li>
                <li><i class="el-icon-edit"></i> Request correction of your personal information</li>
                <li><i class="el-icon-delete"></i> Request deletion of your personal information</li>
                <li><i class="el-icon-close"></i> Object to or restrict our processing of your personal information</li>
                <li><i class="el-icon-download"></i> Request portability of your personal information</li>
                <li><i class="el-icon-switch-button"></i> Withdraw your consent where we rely on it to process your personal information</li>
              </ul>
              <p>To exercise any of these rights, please contact us using the information provided below.</p>
            </section>

            <section class="policy-section">
              <h2><i class="el-icon-link"></i> Third-Party Links</h2>
              <p>Our website may contain links to third-party websites and services that are not operated by us. The information practices of those third parties are not covered by this Privacy Policy. We have no control over and assume no responsibility for the content, privacy policies, or practices of any third-party sites or services. We encourage you to review the privacy policies of those third parties.</p>
            </section>

            <section class="policy-section">
              <h2><i class="el-icon-magic-stick"></i> Children's Privacy</h2>
              <p>Our services are not intended for children under the age of 13. We do not knowingly collect personal information from children under 13. If you are a parent or guardian and you are aware that your child has provided us with personal information, please contact us. If we become aware that we have collected personal information from a child under age 13 without verification of parental consent, we will take steps to remove that information from our servers.</p>
            </section>

            <section class="policy-section">
              <h2><i class="el-icon-refresh"></i> Changes to This Privacy Policy</h2>
              <p>We may update this Privacy Policy from time to time in order to reflect changes to our practices or for other operational, legal, or regulatory reasons. We will notify you of any changes by posting the new Privacy Policy on this page and updating the "Last Updated" date at the top of this Privacy Policy. You are advised to review this Privacy Policy periodically for any changes. Changes to this Privacy Policy are effective when they are posted on this page.</p>
            </section>

            <section class="policy-section contact-section">
              <h2><i class="el-icon-message"></i> Contact Us</h2>
              <p>If you have any questions or concerns about this Privacy Policy or our data practices, please don't hesitate to contact us:</p>
              
              <div class="contact-cards">
                <div class="contact-card">
                  <i class="el-icon-message"></i>
                  <h4>Email</h4>
                  <a href="mailto:service@ehyaya.com">service@ehyaya.com</a>
                </div>
                
                <div class="contact-card">
                  <i class="el-icon-phone"></i>
                  <h4>Phone</h4>
                  <a href="tel:18321033317">18321033317</a>
                </div>
              </div>
            </section>
          </div>
        </div>
      </div>
    </section>

    <!-- Footer -->
    <footer class="footer">
      <div class="container">
        <div class="footer-content">
          <div class="footer-brand">
            <span>Aud API</span>
            <p>Empowering creativity with AI.</p>
          </div>
          <div class="footer-links">
            <router-link to="/TermsOfService">Terms</router-link>
            <router-link to="/PrivacyPolicy">Privacy</router-link>
            <a href="mailto:service@ehyaya.com">Contact</a>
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
export default {
  name: 'PrivacyPolicy',
  methods: {
    goHome() {
      this.$router.push('/home')
    }
  },
  mounted() {
    document.title = 'Privacy Policy - Aud API';
    window.scrollTo(0, 0);
  }
}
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

.privacy-policy-page {
  font-family: 'Inter', sans-serif;
  background-color: #0f172a;
  background: linear-gradient(to bottom, #0f172a, #1e1b4b);
  color: #f8fafc;
  min-height: 100vh;
}

/* Navbar */
.navbar {
  position: fixed;
  top: 0;
  left: 0;
  width: 100%;
  z-index: 1000;
  padding: 1.5rem 0;
  background: rgba(15, 23, 42, 0.8);
  backdrop-filter: blur(12px);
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
  cursor: pointer;
  transition: opacity 0.3s;
}

.nav-logo:hover {
  opacity: 0.8;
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

.btn-back {
  background: linear-gradient(90deg, #6366f1, #ec4899);
  border: none;
  padding: 0.6rem 1.5rem;
  border-radius: 99px;
  color: white;
  font-weight: 600;
  cursor: pointer;
  transition: transform 0.2s, box-shadow 0.2s;
  box-shadow: 0 0 15px rgba(99, 102, 241, 0.5);
  font-size: 0.95rem;
}

.btn-back:hover {
  transform: translateY(-2px);
  box-shadow: 0 0 25px rgba(99, 102, 241, 0.7);
}

/* Hero */
.hero {
  position: relative;
  padding-top: 140px;
  padding-bottom: 80px;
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

.glow-orb {
  position: absolute;
  border-radius: 50%;
  filter: blur(80px);
  z-index: 0;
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

@keyframes float {
  0%, 100% {
    transform: translate(0, 0);
  }
  50% {
    transform: translate(30px, 30px);
  }
}

.hero-content {
  position: relative;
  z-index: 1;
  max-width: 800px;
  margin: 0 auto;
  padding: 0 20px;
}

.hero-title {
  font-size: 3.5rem;
  line-height: 1.1;
  font-weight: 800;
  margin-bottom: 1rem;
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
  margin-bottom: 2rem;
}

/* Content Section */
.content-section {
  padding: 60px 0 100px;
  position: relative;
}

.container {
  max-width: 1200px;
  margin: 0 auto;
  padding: 0 20px;
}

.policy-card {
  background: rgba(30, 41, 59, 0.4);
  border: 1px solid rgba(255, 255, 255, 0.1);
  border-radius: 20px;
  padding: 50px;
  backdrop-filter: blur(12px);
  box-shadow: 0 20px 40px rgba(0, 0, 0, 0.2);
}

.last-updated {
  text-align: center;
  color: #94a3b8;
  font-size: 0.9rem;
  margin-bottom: 40px;
  padding-bottom: 30px;
  border-bottom: 1px solid rgba(255, 255, 255, 0.1);
}

.last-updated i {
  margin-right: 8px;
}

.policy-content {
  line-height: 1.8;
}

.policy-section {
  margin-bottom: 50px;
}

.policy-section h2 {
  font-size: 1.8rem;
  font-weight: 700;
  margin-bottom: 20px;
  color: #fff;
  display: flex;
  align-items: center;
  gap: 12px;
}

.policy-section h2 i {
  color: #818cf8;
  font-size: 1.5rem;
}

.policy-section p {
  color: #cbd5e1;
  margin-bottom: 20px;
}

.policy-section strong {
  color: #fff;
  font-weight: 600;
}

/* Info Grid */
.info-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(250px, 1fr));
  gap: 20px;
  margin-top: 30px;
}

.info-card {
  background: rgba(99, 102, 241, 0.1);
  border: 1px solid rgba(99, 102, 241, 0.2);
  border-radius: 16px;
  padding: 25px;
  transition: all 0.3s;
}

.info-card:hover {
  background: rgba(99, 102, 241, 0.15);
  transform: translateY(-5px);
  border-color: rgba(99, 102, 241, 0.4);
}

.info-icon {
  width: 50px;
  height: 50px;
  background: rgba(99, 102, 241, 0.2);
  border-radius: 12px;
  display: flex;
  align-items: center;
  justify-content: center;
  margin-bottom: 15px;
}

.info-icon i {
  font-size: 24px;
  color: #818cf8;
}

.info-card h3 {
  font-size: 1.1rem;
  font-weight: 600;
  margin-bottom: 10px;
  color: #fff;
}

.info-card p {
  font-size: 0.9rem;
  color: #cbd5e1;
  margin: 0;
}

/* Feature List */
.feature-list {
  list-style: none;
  padding: 0;
  margin: 20px 0;
}

.feature-list li {
  padding: 12px 0;
  color: #cbd5e1;
  display: flex;
  align-items: flex-start;
  gap: 12px;
}

.feature-list li i {
  color: #10b981;
  font-size: 18px;
  margin-top: 2px;
}

/* Sharing Cards */
.sharing-cards {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(280px, 1fr));
  gap: 20px;
  margin-top: 30px;
}

.sharing-card {
  background: rgba(236, 72, 153, 0.1);
  border: 1px solid rgba(236, 72, 153, 0.2);
  border-radius: 16px;
  padding: 25px;
  transition: all 0.3s;
}

.sharing-card:hover {
  background: rgba(236, 72, 153, 0.15);
  transform: translateY(-5px);
  border-color: rgba(236, 72, 153, 0.4);
}

.sharing-card h4 {
  font-size: 1.1rem;
  font-weight: 600;
  margin-bottom: 12px;
  color: #fff;
  display: flex;
  align-items: center;
  gap: 10px;
}

.sharing-card h4 i {
  color: #f472b6;
}

.sharing-card p {
  font-size: 0.9rem;
  color: #cbd5e1;
  margin: 0;
}

/* Contact Section */
.contact-section {
  background: rgba(99, 102, 241, 0.05);
  border: 1px solid rgba(99, 102, 241, 0.2);
  border-radius: 16px;
  padding: 40px;
}

.contact-cards {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(250px, 1fr));
  gap: 20px;
  margin-top: 30px;
}

.contact-card {
  background: rgba(99, 102, 241, 0.1);
  border: 1px solid rgba(99, 102, 241, 0.2);
  border-radius: 12px;
  padding: 30px;
  text-align: center;
  transition: all 0.3s;
}

.contact-card:hover {
  background: rgba(99, 102, 241, 0.15);
  transform: translateY(-5px);
  border-color: rgba(99, 102, 241, 0.4);
}

.contact-card i {
  font-size: 36px;
  color: #818cf8;
  margin-bottom: 15px;
}

.contact-card h4 {
  font-size: 1rem;
  font-weight: 600;
  color: #94a3b8;
  margin-bottom: 10px;
  text-transform: uppercase;
  letter-spacing: 0.05em;
}

.contact-card a {
  font-size: 1.1rem;
  color: #fff;
  text-decoration: none;
  font-weight: 500;
  transition: color 0.3s;
}

.contact-card a:hover {
  color: #818cf8;
}

/* Footer */
.footer {
  background: rgba(15, 23, 42, 0.8);
  border-top: 1px solid rgba(255, 255, 255, 0.1);
  padding: 2rem 0;
  position: relative;
}

.footer-content {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 1.5rem;
  flex-wrap: wrap;
  gap: 20px;
}

.footer-brand span {
  font-weight: 700;
  font-size: 1.2rem;
}

.footer-brand p {
  color: #94a3b8;
  margin-top: 0.5rem;
  font-size: 0.9rem;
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
  color: #64748b;
  font-size: 0.875rem;
  padding-top: 1.5rem;
  border-top: 1px solid rgba(255, 255, 255, 0.05);
}

/* Responsive */
@media (max-width: 768px) {
  .hero-title {
    font-size: 2.5rem;
  }
  
  .policy-card {
    padding: 30px 20px;
  }
  
  .policy-section h2 {
    font-size: 1.4rem;
  }
  
  .info-grid,
  .sharing-cards,
  .contact-cards {
    grid-template-columns: 1fr;
  }
  
  .footer-content {
    flex-direction: column;
    text-align: center;
  }
  
  .footer-links {
    flex-direction: column;
    gap: 1rem;
  }
}
</style>