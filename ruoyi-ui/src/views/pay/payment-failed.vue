<template>
  <div class="app-container">
    <div class="payment-failed-container">
      <div class="failed-icon">
        <i class="el-icon-error" style="font-size: 80px; color: #f56c6c;"></i>
      </div>
      <h2 class="failed-title">Payment Failed</h2>

      <div class="failed-message">
        {{ errorMessage }}
      </div>

      <div class="failed-details" v-if="orderInfo.orderNo">
        <div class="detail-item">
          <span class="label">Order Number:</span>
          <span class="value">{{ orderInfo.orderNo }}</span>
        </div>
        <div class="detail-item">
          <span class="label">Payment Amount:</span>
          <span class="value amount">${{ amount }}</span>
        </div>
      </div>

      <div class="failed-tips">
        <p>Your payment has not been completed, please retry or select another payment method</p>
        <p>For assistance, please contact customer service</p>
      </div>

      <div class="action-buttons">
        <el-button type="primary" size="large" @click="retryPayment">Retry Payment</el-button>
        <el-button size="large" @click="goToHome">Back to Home</el-button>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  name: 'PaymentFailed',
  data() {
    return {
      orderInfo: {
        orderNo: ''
      },
      amount: '',
      errorMessage: 'There was an issue processing your payment, please try again'
    }
  },
  mounted() {
    // 从URL参数或会话存储中获取支付信息
    this.parsePaymentInfo()
  },
  methods: {
    // Parse payment information from URL parameters or session storage
    parsePaymentInfo() {
      // Get from URL parameters
      const query = this.$route.query
      if (query.orderNo) {
        this.orderInfo.orderNo = query.orderNo
        this.amount = query.amount || ''
        if (query.message) {
          this.errorMessage = query.message
        }
      } else {
        // Get from session storage (if previously saved)
        const paymentData = sessionStorage.getItem('paymentFailedData')
        if (paymentData) {
          try {
            const data = JSON.parse(paymentData)
            this.orderInfo.orderNo = data.orderNo || ''
            this.amount = data.amount || ''
            this.errorMessage = data.message || this.errorMessage
          } catch (error) {
            console.error('Failed to parse payment failure data:', error)
          }
          // Clear data from session storage
          sessionStorage.removeItem('paymentFailedData')
        }
      }
    },

    // Retry payment
    retryPayment() {
      // Return to payment page with order information
      this.$router.push({
        path: '/pay',
        query: {
          orderNo: this.orderInfo.orderNo,
          amount: this.amount
        }
      })
    },

    // Go back to home page
    goToHome() {
      this.$router.push('/')
    }
  }
}
</script>

<style scoped>
.app-container {
  padding: 40px 20px;
  background-color: #f5f7fa;
  min-height: 100vh;
  display: flex;
  justify-content: center;
  align-items: center;
}

.payment-failed-container {
  background: #fff;
  border-radius: 8px;
  padding: 40px;
  max-width: 600px;
  width: 100%;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.1);
  text-align: center;
}

.failed-icon {
  margin-bottom: 20px;
}

.failed-title {
  font-size: 24px;
  color: #333;
  margin-bottom: 20px;
  font-weight: 500;
}

.failed-message {
  color: #f56c6c;
  font-size: 16px;
  margin-bottom: 25px;
  padding: 15px;
  background-color: #fff2f0;
  border: 1px solid #ffccc7;
  border-radius: 6px;
}

.failed-details {
  background-color: #f8f9fa;
  border-radius: 6px;
  padding: 20px;
  margin-bottom: 25px;
  text-align: left;
}

.detail-item {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 15px;
}

.detail-item:last-child {
  margin-bottom: 0;
}

.detail-item .label {
  color: #666;
  font-size: 14px;
}

.detail-item .value {
  color: #333;
  font-size: 14px;
  font-weight: 500;
}

.detail-item .value.amount {
  color: #f56c6c;
  font-size: 18px;
  font-weight: bold;
}

.failed-tips {
  margin-bottom: 30px;
  color: #666;
}

.failed-tips p {
  margin: 5px 0;
  font-size: 14px;
}

.action-buttons {
  display: flex;
  justify-content: center;
  gap: 20px;
}

.action-buttons .el-button {
  padding: 10px 30px;
  font-size: 16px;
}
</style>
