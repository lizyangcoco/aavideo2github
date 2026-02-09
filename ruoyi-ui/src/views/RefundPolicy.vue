<template>
  <div class="app-container">
    <div class="refund-container">
      <div class="back-button-container">
        <el-button type="primary" icon="el-icon-arrow-left" @click="goHome">Back to Home</el-button>
      </div>
      <h1 class="refund-title">Refund Policy</h1>
      
      <div class="refund-content">
        <section>
          <h2>Introduction</h2>
          <p>Thank you for using Future Labs API's services. We want you to be completely satisfied with your purchase. This Refund Policy explains our guidelines regarding refunds and cancellations.</p>
        </section>
        
        <section>
          <h2>Refund Eligibility</h2>
          <p>Due to the digital nature of our services, we generally do not offer refunds for purchases of points or subscriptions, except under the following circumstances:</p>
          <ul>
            <li><strong>Service Unavailability:</strong> If our services are unavailable for an extended period of time (more than 24 hours) due to technical issues on our end</li>
            <li><strong>Technical Errors:</strong> If you experience technical errors that prevent you from using the services you purchased, and we are unable to resolve the issue within 48 hours</li>
            <li><strong>Duplicate Charges:</strong> If you are accidentally charged multiple times for the same transaction</li>
            <li><strong>Fraudulent Transactions:</strong> If your account is used for unauthorized purchases</li>
          </ul>
        </section>
        
        <section>
          <h2>Points Purchase Refund Policy</h2>
          <p>Points purchased for video generation are considered virtual goods and are non-refundable once used. Unused points are valid for 365 days from the date of purchase.</p>
          <p>Refund requests for unused points must be submitted within 14 days of purchase and are subject to the following conditions:</p>
          <ul>
            <li>You must not have used any of the points from the purchase</li>
            <li>You must provide proof of purchase</li>
            <li>The request must be submitted through our customer support channels</li>
            <li>We reserve the right to approve or deny refund requests based on our sole discretion</li>
          </ul>
        </section>
        
        <section>
          <h2>Subscription Refund Policy</h2>
          <p>For subscription-based services, we offer a 7-day money-back guarantee for first-time subscribers. If you are not satisfied with our services, you may request a full refund within 7 days of your initial subscription payment.</p>
          <p>After the 7-day period, subscription fees are non-refundable. However, you may cancel your subscription at any time, and you will continue to have access to the services until the end of your current billing period.</p>
        </section>
        
        <section>
          <h2>Refund Request Process</h2>
          <p>To request a refund, please follow these steps:</p>
          <ol>
            <li>Contact our customer support team within the eligible refund period</li>
            <li>Provide your account information, order number, and proof of purchase</li>
            <li>Clearly explain the reason for your refund request</li>
            <li>Our customer support team will review your request and respond within 3 business days</li>
          </ol>
          <p>Refund requests can be submitted via:</p>
          <ul>
            <li>Email: service@ehyaya.com</li>
            <li>Phone: 18321033317</li>
          </ul>
        </section>
        
        <section>
          <h2>Refund Processing</h2>
          <p>Once your refund request is approved, we will process the refund to your original payment method. The time it takes for the refund to appear in your account may vary depending on your payment provider and bank's processing times, typically 3-7 business days.</p>
        </section>
        
        <section>
          <h2>No Refund Scenarios</h2>
          <p>We do not provide refunds in the following cases:</p>
          <ul>
            <li>Change of mind after making a purchase</li>
            <li>Failure to use purchased points before their expiration date</li>
            <li>Technical issues caused by your device, internet connection, or third-party software</li>
            <li>Use of services that do not meet your expectations but are functioning as described</li>
            <li>Accounts suspended or terminated due to violation of our Terms of Service</li>
          </ul>
        </section>
        
        <section>
          <h2>Modification of Refund Policy</h2>
          <p>We reserve the right to modify this Refund Policy at any time. Any changes will be posted on our website, and the revised policy will take effect immediately upon posting. We encourage you to review this policy periodically.</p>
        </section>
        
        <section>
          <h2>Contact Us</h2>
          <p>If you have any questions or concerns about our Refund Policy, please contact our customer support team:</p>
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
  name: 'RefundPolicy',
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
    document.title = 'Refund Policy - Future Labs API'
  }
}
</script>

<style scoped>
.app-container {
  min-height: 80vh;
  padding: 40px 20px;
  background-color: #f5f7fa;
}

.refund-container {
  max-width: 1000px;
  margin: 0 auto;
  background-color: #ffffff;
  border-radius: 8px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.1);
  padding: 40px;
}

.refund-title {
  font-size: 32px;
  font-weight: 600;
  color: #303133;
  margin-bottom: 30px;
  text-align: center;
}

.refund-content {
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

ul,
ol {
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
  .refund-container {
    padding: 20px;
  }
  
  .refund-title {
    font-size: 24px;
  }
  
  h2 {
    font-size: 18px;
  }
}
</style>