<template>
  <div class="app-container">
    <div class="payment-success-container">
      <div class="success-icon">
        <i class="el-icon-success" style="font-size: 80px; color: #67c23a;"></i>
      </div>
      <h2 class="success-title">Payment Successful</h2>

      <div class="success-details">
        <div class="detail-item">
          <span class="label">Order Number:</span>
          <span class="value">{{ orderInfo.orderNo }}</span>
        </div>
        <div class="detail-item">
          <span class="label">Recharge Amount:</span>
          <span class="value amount">${{ amount }}</span>
        </div>
        <div class="detail-item">
          <span class="label">Points Earned:</span>
          <span class="value points">{{ points }}</span>
        </div>
        <div class="detail-item">
          <span class="label">Payment Time:</span>
          <span class="value">{{ paymentTime }}</span>
        </div>
      </div>

      <div class="success-tips">
        <p>Congratulations! Points have been successfully credited to your account</p>
        <p>Points Validity: 365 days, please use them before expiration</p>
      </div>

      <div class="action-buttons">
        <el-button type="primary" size="large" @click="goToHome">Back to Home</el-button>
        <el-button size="large" @click="goToOrder">View Orders</el-button>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  name: 'PaymentSuccess',
  data() {
    return {
      orderInfo: {
        orderNo: ''
      },
      amount: '',
      points: '',
      paymentTime: ''
    }
  },
  mounted() {
    // 从URL参数或会话存储中获取支付信息
    this.parsePaymentInfo()
    // 设置支付时间为当前时间
    this.paymentTime = this.formatDateTime(new Date())
  },
  methods: {
    // Parse payment information from URL parameters or session storage
    parsePaymentInfo() {
      // 从URL参数中获取
      const query = this.$route.query
      if (query.orderNo) {
        this.orderInfo.orderNo = query.orderNo
        this.amount = query.amount || ''
        this.points = query.points || ''
      } else {
        // 从会话存储中获取（如果之前保存过）
        const paymentData = sessionStorage.getItem('paymentSuccessData')
        if (paymentData) {
          try {
            const data = JSON.parse(paymentData)
            this.orderInfo.orderNo = data.orderNo || ''
            this.amount = data.amount || ''
            this.points = data.points || ''
          } catch (error) {
            console.error('解析支付数据失败:', error)
          }
          // 清除会话存储中的数据
          sessionStorage.removeItem('paymentSuccessData')
        }
      }
    },

    // Format date and time
    formatDateTime(date) {
      const year = date.getFullYear()
      const month = String(date.getMonth() + 1).padStart(2, '0')
      const day = String(date.getDate()).padStart(2, '0')
      const hours = String(date.getHours()).padStart(2, '0')
      const minutes = String(date.getMinutes()).padStart(2, '0')
      const seconds = String(date.getSeconds()).padStart(2, '0')

      return `${year}-${month}-${day} ${hours}:${minutes}:${seconds}`
    },

    // Go back to home page
    goToHome() {
      this.$router.push('/')
    },

    // View orders
    goToOrder() {
      // Should redirect to order details page or order list page
      // If there's no dedicated order page, can return to recharge page
      this.$router.push('/ai/pointLog')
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

.payment-success-container {
  background: #fff;
  border-radius: 8px;
  padding: 40px;
  max-width: 600px;
  width: 100%;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.1);
  text-align: center;
}

.success-icon {
  margin-bottom: 20px;
}

.success-title {
  font-size: 24px;
  color: #333;
  margin-bottom: 30px;
  font-weight: 500;
}

.success-details {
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

.detail-item .value.points {
  color: #409eff;
  font-size: 18px;
  font-weight: bold;
}

.success-tips {
  margin-bottom: 30px;
  color: #666;
}

.success-tips p {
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
