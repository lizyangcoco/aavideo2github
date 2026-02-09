<template>
  <div class="contact-page">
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
          <span class="gradient-text">Get in Touch</span>
        </h1>
        <p class="hero-subtitle">
          We'd love to hear from you. Reach out with any questions or feedback.
        </p>
      </div>
    </section>

    <!-- Content Section -->
    <section class="content-section">
      <div class="container">
        <div class="contact-grid">
          <!-- Contact Form -->
          <div class="contact-form-card">
            <h2><i class="el-icon-edit"></i> Send us a Message</h2>
            <el-form :model="contactForm" :rules="rules" ref="contactForm" label-position="top">
              <el-form-item label="Name" prop="name">
                <el-input v-model="contactForm.name" placeholder="Your name"></el-input>
              </el-form-item>
              
              <el-form-item label="Email" prop="email">
                <el-input v-model="contactForm.email" type="email" placeholder="your.email@example.com"></el-input>
              </el-form-item>
              
              <el-form-item label="Subject" prop="subject">
                <el-input v-model="contactForm.subject" placeholder="What's this about?"></el-input>
              </el-form-item>
              
              <el-form-item label="Message" prop="message">
                <el-input 
                  v-model="contactForm.message" 
                  type="textarea" 
                  :rows="6"
                  placeholder="Tell us more..."></el-input>
              </el-form-item>
              
              <el-form-item>
                <button class="btn-submit" @click="submitForm" type="button">
                  <i class="el-icon-s-promotion"></i>
                  <span>Send Message</span>
                  <div class="btn-particles"></div>
                </button>
              </el-form-item>
            </el-form>
          </div>

          <!-- Contact Information -->
          <div class="contact-info-section">
            <div class="info-card">
              <h2><i class="el-icon-location"></i> Contact Information</h2>
              <p class="info-subtitle">Reach out to us through any of the following channels:</p>
              
              <div class="contact-methods">
                <div class="contact-method">
                  <div class="method-icon">
                    <i class="el-icon-message"></i>
                  </div>
                  <div class="method-details">
                    <h3>Email</h3>
                    <a href="mailto:service@ehyaya.com">service@ehyaya.com</a>
                    <p>We typically respond within 24 hours</p>
                  </div>
                </div>
                
                <div class="contact-method">
                  <div class="method-icon">
                    <i class="el-icon-phone"></i>
                  </div>
                  <div class="method-details">
                    <h3>Phone</h3>
                    <a href="tel:18321033317">18321033317</a>
                    <p>Mon-Fri, 9:00 AM - 6:00 PM (CST)</p>
                  </div>
                </div>
                
                <div class="contact-method">
                  <div class="method-icon">
                    <i class="el-icon-service"></i>
                  </div>
                  <div class="method-details">
                    <h3>Business Inquiries</h3>
                    <a href="mailto:pay@imagine-future.com">pay@imagine-future.com</a>
                    <p>For partnerships and enterprise solutions</p>
                  </div>
                </div>
              </div>
            </div>

            <!-- FAQ Section -->
            <div class="faq-card">
              <h3><i class="el-icon-question"></i> Quick Answers</h3>
              <div class="faq-items">
                <div class="faq-item">
                  <h4>How long does it take to get API access?</h4>
                  <p>Once you register and purchase credits, you'll receive your API key immediately.</p>
                </div>
                <div class="faq-item">
                  <h4>What payment methods do you accept?</h4>
                  <p>We accept all major credit cards and various payment platforms for your convenience.</p>
                </div>
                <div class="faq-item">
                  <h4>Do you offer enterprise plans?</h4>
                  <p>Yes! Contact us at pay@imagine-future.com for custom enterprise solutions.</p>
                </div>
              </div>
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
            <span>Aud API</span>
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
import { addMessage } from '@/api/system/message'

export default {
  name: 'Contact',
  data() {
    return {
      contactForm: {
        name: '',
        email: '',
        subject: '',
        message: ''
      },
      rules: {
        name: [
          { required: true, message: 'Please enter your name', trigger: 'blur' }
        ],
        email: [
          { required: true, message: 'Please enter your email', trigger: 'blur' },
          { type: 'email', message: 'Please enter a valid email', trigger: 'blur' }
        ],
        subject: [
          { required: true, message: 'Please enter a subject', trigger: 'blur' }
        ],
        message: [
          { required: true, message: 'Please enter your message', trigger: 'blur' },
          { min: 10, message: 'Message should be at least 10 characters', trigger: 'blur' }
        ]
      }
    }
  },
  methods: {
    goHome() {
      this.$router.push('/home')
    },
    submitForm() {
      this.$refs.contactForm.validate((valid) => {
        if (valid) {
          // Create mailto link with form data
          const subject = encodeURIComponent(this.contactForm.subject);
          const body = encodeURIComponent(
            `Name: ${this.contactForm.name}\n` +
            `Email: ${this.contactForm.email}\n\n` +
            `Message:\n${this.contactForm.message}`
          );
          // const mailtoLink = `mailto:service@ehyaya.com?subject=${subject}&body=${body}`;
          
          // Open email client
          // window.location.href = mailtoLink;

      addMessage({
        name: this.contactForm.name,
        email: this.contactForm.email,
        subject: this.contactForm.subject,
        message: this.contactForm.message
      }).then(response => {
        if (response.code === 200) {
          this.$message({
            message: 'Message sent successfully!',
            type: 'success',
            duration: 3000
          });
        } else {
          this.$message.error('Failed to send message. Please try again.');
        }
       })
          
          // Reset form after a delay
          setTimeout(() => {
            this.$refs.contactForm.resetFields();
          }, 1000);
        } else {
          this.$message.error('Please fill in all required fields correctly');
          return false;
        }
      });
    }
  },
  mounted() {
    document.title = 'Contact Us - Aud API';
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

.contact-page {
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

.contact-grid {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 40px;
}

/* Contact Form Card */
.contact-form-card {
  background: rgba(30, 41, 59, 0.4);
  border: 1px solid rgba(255, 255, 255, 0.1);
  border-radius: 20px;
  padding: 40px;
  backdrop-filter: blur(12px);
  box-shadow: 0 20px 40px rgba(0, 0, 0, 0.2);
}

.contact-form-card h2 {
  font-size: 1.8rem;
  font-weight: 700;
  margin-bottom: 30px;
  color: #fff;
  display: flex;
  align-items: center;
  gap: 12px;
}

.contact-form-card h2 i {
  color: #818cf8;
  font-size: 1.5rem;
}

/* Form Styling */
.contact-form-card >>> .el-form-item__label {
  color: #cbd5e1;
  font-weight: 500;
  padding-bottom: 8px;
}

.contact-form-card >>> .el-input__inner,
.contact-form-card >>> .el-textarea__inner {
  background: rgba(15, 23, 42, 0.6);
  border: 1px solid rgba(255, 255, 255, 0.1);
  color: #f8fafc;
  border-radius: 12px;
  padding: 12px 16px;
  transition: all 0.3s;
}

.contact-form-card >>> .el-input__inner:focus,
.contact-form-card >>> .el-textarea__inner:focus {
  border-color: #6366f1;
  background: rgba(15, 23, 42, 0.8);
}

.contact-form-card >>> .el-input__inner::placeholder,
.contact-form-card >>> .el-textarea__inner::placeholder {
  color: #64748b;
}

.btn-submit {
  background: linear-gradient(135deg, #6366f1, #8b5cf6);
  border: none;
  padding: 14px 32px;
  border-radius: 12px;
  color: white;
  font-weight: 600;
  cursor: pointer;
  position: relative;
  overflow: hidden;
  transition: all 0.3s;
  width: 100%;
  font-size: 1rem;
  display: flex;
  align-items: center;
  justify-content: center;
  gap: 10px;
}

.btn-submit:hover {
  filter: brightness(1.1);
  transform: translateY(-2px);
  box-shadow: 0 10px 30px rgba(99, 102, 241, 0.4);
}

.btn-submit i {
  font-size: 1.2rem;
}

/* Contact Info Section */
.contact-info-section {
  display: flex;
  flex-direction: column;
  gap: 30px;
}

.info-card,
.faq-card {
  background: rgba(30, 41, 59, 0.4);
  border: 1px solid rgba(255, 255, 255, 0.1);
  border-radius: 20px;
  padding: 40px;
  backdrop-filter: blur(12px);
  box-shadow: 0 20px 40px rgba(0, 0, 0, 0.2);
}

.info-card h2 {
  font-size: 1.8rem;
  font-weight: 700;
  margin-bottom: 10px;
  color: #fff;
  display: flex;
  align-items: center;
  gap: 12px;
}

.info-card h2 i {
  color: #818cf8;
  font-size: 1.5rem;
}

.info-subtitle {
  color: #94a3b8;
  margin-bottom: 30px;
  font-size: 0.95rem;
}

.contact-methods {
  display: flex;
  flex-direction: column;
  gap: 25px;
}

.contact-method {
  display: flex;
  gap: 20px;
  padding: 20px;
  background: rgba(99, 102, 241, 0.1);
  border: 1px solid rgba(99, 102, 241, 0.2);
  border-radius: 16px;
  transition: all 0.3s;
}

.contact-method:hover {
  background: rgba(99, 102, 241, 0.15);
  transform: translateY(-2px);
  border-color: rgba(99, 102, 241, 0.4);
}

.method-icon {
  width: 50px;
  height: 50px;
  background: rgba(99, 102, 241, 0.2);
  border-radius: 12px;
  display: flex;
  align-items: center;
  justify-content: center;
  flex-shrink: 0;
}

.method-icon i {
  font-size: 24px;
  color: #818cf8;
}

.method-details h3 {
  font-size: 1rem;
  font-weight: 600;
  margin-bottom: 8px;
  color: #fff;
}

.method-details a {
  font-size: 1.1rem;
  color: #818cf8;
  text-decoration: none;
  font-weight: 500;
  display: block;
  margin-bottom: 5px;
  transition: color 0.3s;
}

.method-details a:hover {
  color: #a5b4fc;
}

.method-details p {
  font-size: 0.85rem;
  color: #94a3b8;
  margin: 0;
}

/* FAQ Card */
.faq-card h3 {
  font-size: 1.5rem;
  font-weight: 700;
  margin-bottom: 25px;
  color: #fff;
  display: flex;
  align-items: center;
  gap: 12px;
}

.faq-card h3 i {
  color: #f472b6;
  font-size: 1.3rem;
}

.faq-items {
  display: flex;
  flex-direction: column;
  gap: 20px;
}

.faq-item {
  padding: 20px;
  background: rgba(236, 72, 153, 0.1);
  border: 1px solid rgba(236, 72, 153, 0.2);
  border-radius: 12px;
  transition: all 0.3s;
}

.faq-item:hover {
  background: rgba(236, 72, 153, 0.15);
  border-color: rgba(236, 72, 153, 0.4);
}

.faq-item h4 {
  font-size: 1rem;
  font-weight: 600;
  margin-bottom: 10px;
  color: #fff;
}

.faq-item p {
  font-size: 0.9rem;
  color: #cbd5e1;
  margin: 0;
  line-height: 1.6;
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
@media (max-width: 968px) {
  .contact-grid {
    grid-template-columns: 1fr;
  }
}

@media (max-width: 768px) {
  .hero-title {
    font-size: 2.5rem;
  }
  
  .contact-form-card,
  .info-card,
  .faq-card {
    padding: 25px 20px;
  }
  
  .contact-method {
    flex-direction: column;
    text-align: center;
  }
  
  .method-icon {
    margin: 0 auto;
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
