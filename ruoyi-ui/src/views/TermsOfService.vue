<template>
  <div class="app-container">
    <div class="terms-container">
      <div class="back-button-container">
        <el-button type="primary" icon="el-icon-arrow-left" @click="goHome">Back to Home</el-button>
      </div>
      <h1 class="terms-title">Terms of Service</h1>
      
      <div class="terms-content">
        <section>
          <h2>Introduction</h2>
          <p>Welcome to Future Labs API. These Terms of Service ("Terms") govern your access to and use of our website, products, and services (collectively, "Services"). By accessing or using our Services, you agree to be bound by these Terms. If you disagree with any part of the terms, you may not access the Services.</p>
        </section>
        
        <section>
          <h2>Account Registration</h2>
          <p>To access certain features of our Services, you may be required to register for an account. You agree to provide accurate, current, and complete information during the registration process and to update such information to keep it accurate, current, and complete.</p>
          <p>You are responsible for safeguarding your account, including the password you use to access the Services. You agree not to disclose your password to any third party. You must notify us immediately upon becoming aware of any breach of security or unauthorized use of your account.</p>
        </section>
        
        <section>
          <h2>Use of Services</h2>
          <p>You agree to use our Services only for purposes that are permitted by these Terms and any applicable law, regulation, or generally accepted practices or guidelines in the relevant jurisdictions.</p>
          <p>You agree not to:</p>
          <ul>
            <li>Use our Services in any way that violates any applicable federal, state, local, or international law or regulation</li>
            <li>Use our Services for the purpose of exploiting, harming, or attempting to exploit or harm minors in any way</li>
            <li>Transmit, or procure the sending of, any advertising or promotional material without our prior written consent</li>
            <li>Engage in any other conduct that restricts or inhibits anyone's use or enjoyment of the Services</li>
            <li>Impersonate or attempt to impersonate us, our employees, another user, or any other person or entity</li>
            <li>Use our Services in any manner that could disable, overburden, damage, or impair the site or interfere with any other party's use of the Services</li>
            <li>Attempt to gain unauthorized access to, interfere with, damage, or disrupt any parts of the Services, the server on which the Services are stored, or any server, computer, or database connected to the Services</li>
          </ul>
        </section>
        
        <section>
          <h2>Intellectual Property Rights</h2>
          <p>The Services and their original content, features, and functionality are owned by Future Labs API and are protected by international copyright, trademark, patent, trade secret, and other intellectual property or proprietary rights laws.</p>
          <p>You may not reproduce, distribute, modify, create derivative works of, publicly display, publicly perform, republish, download, store, or transmit any of the material on our website, except as follows:</p>
          <ul>
            <li>Your computer may temporarily store copies of such materials in RAM incidental to your accessing and viewing those materials</li>
            <li>You may store files that are automatically cached by your Web browser for display enhancement purposes</li>
            <li>You may print or download one copy of a reasonable number of pages of the website for your own personal, non-commercial use and not for further reproduction, publication, or distribution</li>
          </ul>
        </section>
        
        <section>
          <h2>Payment and Billing</h2>
          <p>By purchasing any of our paid services, you agree to pay all fees and charges associated with your purchase. All payments are due immediately upon purchase. We may change our fees and charges at any time, but we will provide notice of any changes to you in advance.</p>
          <p>We use third-party payment processors to handle all payment transactions. You agree to the terms and conditions of these payment processors. We are not responsible for any errors or issues with the payment processing.</p>
        </section>
        
        <section>
          <h2>Termination</h2>
          <p>We may terminate or suspend access to our Services immediately, without prior notice or liability, for any reason whatsoever, including without limitation if you breach the Terms.</p>
          <p>All provisions of the Terms which by their nature should survive termination shall survive termination, including, without limitation, ownership provisions, warranty disclaimers, indemnity, and limitations of liability.</p>
        </section>
        
        <section>
          <h2>Disclaimer of Warranties</h2>
          <p>Your use of the Services is at your sole risk. The Services are provided on an "AS IS" and "AS AVAILABLE" basis. The Services are provided without warranties of any kind, whether express or implied, including, but not limited to, implied warranties of merchantability, fitness for a particular purpose, non-infringement or course of performance.</p>
          <p>We do not warrant that a) the Services will function uninterrupted, secure, or available at any particular time or location; b) any errors or defects will be corrected; c) the Services are free of viruses or other harmful components; or d) the results of using the Services will meet your requirements.</p>
        </section>
        
        <section>
          <h2>Limitation of Liability</h2>
          <p>In no event shall Future Labs API, nor its directors, employees, partners, agents, suppliers, or affiliates, be liable for any indirect, incidental, special, consequential, or punitive damages, including without limitation, loss of profits, data, use, goodwill, or other intangible losses, resulting from (i) your access to or use of or inability to access or use the Services; (ii) any conduct or content of any third party on the Services; (iii) any content obtained from the Services; and (iv) unauthorized access, use, or alteration of your transmissions or content, whether based on warranty, contract, tort (including negligence), product liability, or any other legal theory, whether or not we have been informed of the possibility of such damage.</p>
        </section>
        
        <section>
          <h2>Indemnification</h2>
          <p>You agree to defend, indemnify, and hold harmless Future Labs API, its officers, directors, employees, and agents, from and against any claims, liabilities, damages, losses, and expenses, including, without limitation, reasonable legal and accounting fees, arising out of or in any way connected with your access to or use of the Services, your violation of these Terms, or your violation of any third-party right, including without limitation any copyright, property, or privacy right.</p>
        </section>
        
        <section>
          <h2>Governing Law</h2>
          <p>These Terms shall be governed and construed in accordance with the laws of the jurisdiction where we are headquartered, without regard to its conflict of law provisions.</p>
          <p>Any legal suit, action, or proceeding arising out of or related to these Terms or our Services shall be instituted exclusively in the federal courts of the jurisdiction where we are headquartered, although we retain the right to bring any suit, action, or proceeding against you for breach of these Terms in your country of residence or any other relevant country.</p>
        </section>
        
        <section>
          <h2>Changes to Terms</h2>
          <p>We reserve the right, at our sole discretion, to modify or replace these Terms at any time. If a revision is material, we will provide at least 30 days' notice prior to any new terms taking effect. What constitutes a material change will be determined at our sole discretion.</p>
          <p>By continuing to access or use our Services after those revisions become effective, you agree to be bound by the revised terms. If you do not agree to the new terms, please stop using the Services.</p>
        </section>
        
        <section>
          <h2>Contact Us</h2>
          <p>If you have any questions or concerns about these Terms, please contact us at:</p>
          <p>Email: service@ehyaya.com</p>
          <p>Phone: 18321033317</p>
        </section>
      </div>
    </div>
  </div>
</template>

<script>
import { ElButton } from 'element-ui'


export default {
  name: 'TermsOfService',
  data() {
    return {
    }
  },
  methods: {
    goHome() {
      this.$router.push('/home')
    }
  },
  mounted() {
    // Set page title
    document.title = 'Terms of Service - Future Labs API'
  }
}
</script>

<style scoped>
.app-container {
  min-height: 80vh;
  padding: 40px 20px;
  background-color: #f5f7fa;
}

.terms-container {
  max-width: 1000px;
  margin: 0 auto;
  background-color: #ffffff;
  border-radius: 8px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.1);
  padding: 40px;
}

.terms-title {
  font-size: 32px;
  font-weight: 600;
  color: #303133;
  margin-bottom: 30px;
  text-align: center;
}

.terms-content {
  line-height: 1.8;
  color: #606266;
}

section {
  margin-bottom: 30px;
  padding-bottom: 20px;
  border-bottom: 1px solid #ebeef5;
}

section:last-child {
  border-bottom: none;
}

h2 {
  font-size: 20px;
  font-weight: 600;
  color: #303133;
  margin-bottom: 15px;
  margin-top: 30px;
}

p {
  margin-bottom: 15px;
  text-align: justify;
}

ul {
  margin-left: 20px;
  margin-bottom: 15px;
}

li {
  margin-bottom: 8px;
}

strong {
  color: #303133;
  font-weight: 600;
}

@media (max-width: 768px) {
  .terms-container {
    padding: 20px;
  }
  
  .terms-title {
    font-size: 24px;
  }
  
  h2 {
    font-size: 18px;
  }
}
</style>