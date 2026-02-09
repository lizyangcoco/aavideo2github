<template>
  <div class="payment-page">
    <div class="main-content">
      <!-- Left Column: Top Up -->
      <div class="top-up-section">
        <div class="section-header">
          <h1>Top Up <span class="subtitle">$2 minimum, $1 increments</span></h1>
        </div>

        <!-- Amount Cards -->
        <div class="amount-cards">
          <div v-for="option in amountOptions" :key="option.amount" class="amount-card"
            :class="{ 'selected': selectedAmount === option.amount }" @click="selectAmount(option.amount)">
            <div class="amount-value">${{ option.amount }}</div>
            <div class="amount-desc">{{ option.videos }}</div>
          </div>
          <!-- Custom Amount Card -->
          <div class="amount-card custom-card"
            :class="{ 'selected': selectedAmount === 'custom' }"
            @click="selectAmount('custom')">
            <template v-if="selectedAmount !== 'custom'">
              <div class="amount-value">Custom</div>
              <div class="amount-desc">Minimum $2<br>$1 increments</div>
            </template>
            <template v-else>
              <div class="custom-contact-info">
                <div class="contact-title">Contact Business</div>
                <div class="contact-email">pay@imagine-future.com</div>
                <a href="mailto:pay@imagine-future.com" class="contact-btn" @click.stop>Contact Us</a>
              </div>
            </template>
          </div>
        </div>

        <!-- Payment Method -->
        <div class="payment-method-section">
          <h3>Payment Method</h3>
          <div class="payment-method-selector">
            <div class="selected-method">
              <i class="el-icon-credit-card" style="color: #635bff; font-size: 20px;"></i>
              <span class="method-logo stripe">Stripe</span>
              <i class="el-icon-arrow-down"></i>
            </div>
            <div class="other-methods">
              <i class="fab fa-cc-visa"></i>
              <i class="fab fa-cc-mastercard"></i>
              <i class="fab fa-cc-amex"></i>
              <span>and more...</span>
            </div>
          </div>
        </div>

        <!-- Buy Button -->
        <button class="buy-btn" @click="submitPayment" :disabled="(!selectedAmount && selectedAmount !== 'custom') || loading || selectedAmount === 'custom'">
          {{ loading ? 'Processing...' : (selectedAmount === 'custom' ? 'Contact Business Support' : `Buy (Get $${totalValue})`) }}
        </button>
      </div>

      <!-- Right Column: My Account -->
      <div class="my-account-section">
        <h2>My Account</h2>
        <div class="account-card">
          <div class="user-avatar">
             <img :src="avatar" v-if="avatar">
             <i class="el-icon-user-solid" v-else></i>
          </div>
          <div class="user-name">{{ name || nickName || 'User' }}</div>
          <!-- <div class="user-email">yansama429@gmail.com</div> Placeholder as per design -->

          <div class="account-balance">
            <div class="balance-amount">{{ point }} Credits</div>
            <div class="balance-label">Account Balance</div>
            <div class="balance-desc">The balance never expires.</div>
          </div>
        </div>
      </div>
    </div>

    <!-- Bottom: Auto Top-up -->
    <!-- <div class="auto-top-up-banner">
      <div class="banner-content">
        <span class="banner-label">Auto top-up:</span>
        <span class="banner-text">You can set up auto top-up to avoid running out of credits.</span>
      </div>
      <button class="enable-btn">Enable</button>
    </div> -->

    <!-- Hidden Dialogs (Keep existing logic) -->
    <el-dialog title="Recharge Agreement" :visible.sync="agreementVisible" width="800px" append-to-body>
       <!-- Keep existing agreement content -->
       <div class="agreement-content">...</div>
       <span slot="footer" class="dialog-footer">
        <el-button @click="agreementVisible = false">Close</el-button>
      </span>
    </el-dialog>

    <el-dialog title="Payment Result" :visible.sync="paymentResultVisible" width="500px" append-to-body>
       <!-- Keep existing result content -->
       <div class="payment-result-content">
        <div class="result-icon" :class="paymentSuccess ? 'success' : 'error'">
          <i :class="paymentSuccess ? 'el-icon-success' : 'el-icon-error'" style="font-size: 48px;"></i>
        </div>
        <div class="result-message">
          {{ paymentSuccess ? 'Payment Successful' : 'Payment Failed' }}
        </div>
      </div>
      <span slot="footer" class="dialog-footer">
        <el-button @click="closePaymentResult">Close</el-button>
      </span>
    </el-dialog>
  </div>
</template>

<style scoped>
/* 原有的样式保持不变 */

/* 新增的二维码支付相关样式 */
.qr-code-content {
  text-align: center;
  padding: 20px 0;
}

.qr-code-container {
  display: flex;
  justify-content: center;
  align-items: center;
  background-color: #fff;
  padding: 20px;
  border: 1px solid #e6e6e6;
  border-radius: 8px;
  margin-bottom: 20px;
  height: 220px;
}

.qr-code-image {
  width: 180px;
  height: 180px;
}

.qr-code-placeholder {
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  height: 100%;
  color: #666;
}

.qr-code-placeholder i {
  font-size: 48px;
  margin-bottom: 10px;
}

.qr-code-instructions {
  margin-bottom: 20px;
}

.qr-code-instructions p {
  margin: 5px 0;
  color: #333;
}

.payment-amount {
  font-size: 16px;
  font-weight: bold;
  color: #f56c6c;
}

.polling-tips {
  font-size: 12px;
  color: #999;
  text-align: left;
}

.polling-tips p {
  margin: 3px 0;
}
</style>

<script>
import { rechargePoint } from '@/api/pay'
import { mapGetters } from 'vuex'
import { getUserProfile } from "@/api/system/user";
import { getPanelGroupInfo } from "@/api/ai/point";
import { createCheckoutSession } from "@/api/pay"

export default {
  name: 'AccountRecharge',
  data() {
    return {
      // 金额选项
      amountOptions: [
        {
          id: 1,
          amount: 10,
          points: 2000,
          videos: '2,000 Credits, Generate over 100 Videos'
        },
        {
          id: 2,
          amount: 50,
          points: 10000,
          videos: '10,000 Credits, Generate over 500 Videos'
        },
        {
          id: 3,
          amount: 100,
          points: 20000,
          videos: '20,000 Credits, Generate over 1,000 Videos'
        }
      ],
      // 选中的金额
      selectedAmount: 50, // Default selection
      // Custom amount value
      customAmount: 2,
      // 选中的支付方式
      selectedMethod: 'stripe', // Default to stripe
      // Stripe配置
      stripePublishableKey: 'pk_live_51RZr6kH7UjMrp0BB9RvAbsWC2m36d2k53RvUQX9M6EzJ5STPr9Gv2WBOabjRlConIThkEx7UOo6J7NjfaNtY3iAu00YLL1Od0F',
      // 是否同意协议
      agreed: true, // Auto agree for smoother UX in this design
      // 订单信息
      orderInfo: {
        orderNo: ''
      },
      // 支付结果对话框
      paymentResultVisible: false,
      paymentSuccess: false,
      // 充值协议对话框
      agreementVisible: false,
      // 二维码支付相关
      qrCodeVisible: false,
      qrCodeUrl: '',
      pollingTimer: null,
      pollingCount: 0,
      maxPollingCount: 60, // 最多轮询60次，每次5秒，共5分钟
      loading: false, // 加载状态
      // User Point Info
      point: 0,
      pointTotal: 0,
      total: 0,
      taskTotal: 0,
      userId: null
    }
  },
  beforeDestroy() {
    // 组件销毁时清除轮询定时器
    if (this.pollingTimer) {
      clearInterval(this.pollingTimer)
    }
  },
  computed: {
    ...mapGetters([
      'avatar',
      'name',
      'nickName'
    ]),
    // Custom points calculation
    customPoints() {
      return this.customAmount * 200
    },
    // 获取选中的金额选项
    selectedOption() {
      if (this.selectedAmount === 'custom') {
        return {
          amount: this.customAmount,
          points: this.customPoints
        }
      }
      return this.amountOptions.find(option => option.amount === this.selectedAmount)
    },
    // 获取选中的商品
    selectedProduct() {
      return this.amountOptions.find(product => product.amount === this.selectedAmount) || this.amountOptions[0]
    },
    totalValue() {
      if (this.selectedAmount === 'custom') {
        return this.customAmount
      }
      return this.selectedAmount ? this.selectedAmount : 0
    }
  },
  mounted() {
    this.getPointInfo();
  },
  methods: {
    // 选择金额
    selectAmount(amount) {
      if (amount === 'custom') {
        if (this.selectedAmount !== 'custom') {
          this.customAmount = 2
        }
      }
      this.selectedAmount = amount
    },
    // 获取用户信息和面板数据
    getPointInfo() {
      this.loading = true;
      // 获取用户信息
      getUserProfile().then(response => {
        if (response && response.data) {
          this.userId = response.data.userId || '';
          if (this.userId) {
            getPanelGroupInfo(this.userId).then(response => {
              if (response && response.data) {
                this.point = response.data.point || 0;
                this.pointTotal = response.data.pointTotal || 0;
                this.total = response.data.total || 0;
                this.taskTotal = response.data.taskTotal || 0;
              }
            })
          }
        }
      })
      .catch(error => {
        this.$message.error('接口调用异常');
        console.error(error);
      })
      .finally(() => {
        this.loading = false;
      });
    },
    // Handle custom amount change
    handleCustomAmountChange(value) {
      this.customAmount = value
      // Force re-evaluation of computed properties if needed
      this.$forceUpdate()
    },

    // 选择支付方式
    selectMethod(method) {
      this.selectedMethod = method
    },

    // 提交支付
    async submitPayment() {
      if (!this.selectedAmount || this.selectedAmount === 'custom') {
        this.$message.warning('Please select a valid payment amount')
        return
      }

      if (!this.agreed) {
        this.$message.warning('Please read and agree to the Recharge Agreement')
        return
      }

      // 确保userId已获取
      if (!this.userId) {
        this.$message.warning('User information not available. Please refresh the page and try again.')
        return
      }

      // 生成订单编号
      this.orderInfo.orderNo = 'ORD' + Date.now() + Math.floor(Math.random() * 1000)

      this.loading = true

      try {
        // 调用后端API创建Stripe Checkout会话
        const session = await this.createCheckoutSession()

        // 重定向到Stripe Checkout页面
        const stripe = window.Stripe(this.stripePublishableKey)
        stripe.redirectToCheckout({
          sessionId: session.id
        })
      } catch (error) {
        this.handlePaymentFailed(error.message || 'Payment request failed')
      } finally {
        this.loading = false
      }
    },

    // 创建Checkout会话（调用后端API）
    createCheckoutSession() {
      const selectedProduct = this.selectedProduct

      // 确保productId和userId都有值
      const checkoutData = {
        productId: selectedProduct?.id || 1, // 默认使用第一个产品ID
        userId: this.userId || '', // 确保userId不为null，传递空字符串而不是null
        credits: selectedProduct?.points || 0 // 将选中商品的points值传递给credits参数
      }

      return createCheckoutSession(checkoutData)
        .then(response => {
          return response
        })
        .catch(error => {
          console.error('Error creating checkout session:', error)
          throw error
        })
    },

    // 开始轮询支付状态
    startPollingPaymentStatus() {
      // 清除之前的定时器（如果存在）
      if (this.pollingTimer) {
        clearInterval(this.pollingTimer)
      }

      this.pollingCount = 0
      // 每5秒轮询一次
      this.pollingTimer = setInterval(() => {
        this.pollingCount++

        // Check if maximum polling count is exceeded
        if (this.pollingCount > this.maxPollingCount) {
          this.stopPollingPaymentStatus()
          this.qrCodeVisible = false
          this.$message.error('Payment timeout, please initiate payment again')
          return
        }

        // 调用查询支付状态的API
        this.checkPaymentStatus()
      }, 5000)
    },

    // 停止轮询支付状态
    stopPollingPaymentStatus() {
      if (this.pollingTimer) {
        clearInterval(this.pollingTimer)
        this.pollingTimer = null
      }
    },

    // 检查支付状态
    checkPaymentStatus() {
      // 这里应该调用查询支付状态的API
      // 由于目前没有提供这个API，我们模拟支付成功的情况
      // 在实际项目中，应该调用真实的支付状态查询API

      // Simulate payment success situation (real API should be called in actual project)
      // Example: The API for querying order status might look like this:
      /*
      checkPaymentStatusAPI({ orderNo: this.orderInfo.orderNo }).then(res => {
        if (res.code === 200 && res.data.status === 'SUCCESS') {
          this.handlePaymentSuccess()
        }
      }).catch(error => {
        console.error('Failed to query payment status:', error)
      })
      */

      // For demonstration purposes, we simply simulate payment status query
      // This is just an example, in a real application, you should call the backend API for querying payment status

      // Randomly simulate payment success (this code should be removed in actual project)
      if (Math.random() > 0.8) {
        this.handlePaymentSuccess()
      }
    },

    // 处理支付成功
    handlePaymentSuccess() {
      this.stopPollingPaymentStatus()
      this.qrCodeVisible = false

      const finalAmount = this.selectedAmount === 'custom' ? this.customAmount : this.selectedAmount

      // Save payment information to session storage
      const paymentData = {
        orderNo: this.orderInfo.orderNo,
        amount: finalAmount,
        points: this.selectedOption ? this.selectedOption.points : 0
      };
      sessionStorage.setItem('paymentSuccessData', JSON.stringify(paymentData));

      // Redirect to payment success page
      this.$router.push('/payment-success');
    },

    // 处理支付失败
    handlePaymentFailed(errorMessage = '支付失败') {
      this.stopPollingPaymentStatus()
      this.qrCodeVisible = false

      // Save failure information to session storage
      const paymentData = {
        orderNo: this.orderInfo.orderNo,
        amount: this.selectedAmount,
        message: errorMessage
      };
      sessionStorage.setItem('paymentFailedData', JSON.stringify(paymentData));

      // Redirect to payment failed page
      this.$router.push('/payment-failed');
    },

    // Close QR code dialog
    closeQrCodeDialog() {
      this.qrCodeVisible = false
      this.stopPollingPaymentStatus()
    },

    // Close payment result dialog
    closePaymentResult() {
      this.paymentResultVisible = false
      // If payment is successful, reset the form
      if (this.paymentSuccess) {
        this.$emit('paymentSuccess')
        this.selectedAmount = null
        this.agreed = false
      }
    },

    // Open recharge agreement dialog
    openAgreementDialog() {
      this.agreementVisible = true
    }
  }
}
</script>

<style scoped>
.payment-page {
  padding: 24px;
  background-color: #070B19;
  min-height: 100vh;
  font-family: 'Inter', -apple-system, BlinkMacSystemFont, "Segoe UI", Roboto, sans-serif;
  color: #E2E8F0;
}

.main-content {
  display: flex;
  gap: 24px;
  max-width: 1200px;
  margin: 0 auto;
}

/* Left Column */
.top-up-section {
  flex: 1;
}

.section-header h1 {
  font-size: clamp(1.5rem, 3vw, 2rem);
  font-weight: 700;
  margin-bottom: 24px;
  color: #FFFFFF;
  display: flex;
  align-items: baseline;
  gap: 12px;
}

.subtitle {
  font-size: 14px;
  color: #94A3B8;
  font-weight: 400;
}

/* Amount Cards */
.amount-cards {
  display: grid;
  grid-template-columns: repeat(4, 1fr);
  gap: 16px;
  margin-bottom: 24px;
}

.amount-card {
  border: 1px solid #334155;
  border-radius: 12px;
  padding: 24px 16px;
  text-align: center;
  cursor: pointer;
  transition: all 0.3s ease;
  background: #1E293B;
  display: flex;
  flex-direction: column;
  justify-content: center;
  align-items: center;
  min-height: 140px;
}

.amount-card:hover {
  border-color: #165DFF;
  background-color: #334155;
  transform: translateY(-1px);
  box-shadow: 0 10px 15px -3px rgba(0, 0, 0, 0.1), 0 4px 6px -2px rgba(0, 0, 0, 0.05);
}

.amount-card.selected {
  border: 2px solid #165DFF;
  background-color: #334155;
  box-shadow: 0 0 0 1px #165DFF;
}

.amount-value {
  font-size: 32px;
  font-weight: 700;
  margin-bottom: 12px;
  color: #FFFFFF;
}

.amount-desc {
  font-size: 12px;
  color: #CBD5E1;
  line-height: 1.4;
}

/* Custom Card Specifics */
.custom-card .amount-value {
  font-size: 24px;
}

.custom-input-container {
  display: flex;
  align-items: center;
  justify-content: center;
  margin-bottom: 8px;
}

.currency-prefix {
  font-size: 20px;
  font-weight: 700;
  margin-right: 4px;
  color: #FFFFFF;
}

.custom-input {
  width: 100px;
}

.custom-input >>> .el-input__inner {
  text-align: center;
  padding: 0 10px;
  font-weight: 700;
  font-size: 18px;
  color: #E2E8F0;
  background-color: #334155;
  border-color: #475569;
}

/* Custom Contact Info */
.custom-contact-info {
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  gap: 8px;
  width: 100%;
}

.contact-title {
  font-size: 16px;
  font-weight: 700;
  color: #FFFFFF;
}

.contact-email {
  font-size: 12px;
  color: #94A3B8;
  word-break: break-all;
}

.contact-btn {
  margin-top: 8px;
  padding: 6px 16px;
  background-color: #165DFF;
  color: white;
  border-radius: 8px;
  text-decoration: none;
  font-size: 12px;
  font-weight: 600;
  transition: all 0.3s ease;
}

.contact-btn:hover {
  background-color: #1354E5;
}

/* Payment Method */
.payment-method-section {
  margin-bottom: 24px;
}

.payment-method-section h3 {
  font-size: 16px;
  font-weight: 600;
  color: #E2E8F0;
  margin-bottom: 16px;
}

.payment-method-selector {
  display: flex;
  align-items: center;
  gap: 16px;
}

.selected-method {
  border: 1px solid #334155;
  border-radius: 8px;
  padding: 8px 16px;
  display: flex;
  align-items: center;
  gap: 8px;
  cursor: pointer;
  min-width: 120px;
  justify-content: space-between;
  background-color: #334155;
}

.method-logo.stripe {
      color: #FFFFFF;
      font-weight: 600;
      font-size: 16px;
    }

    .other-methods {
      display: flex;
      align-items: center;
      gap: 12px;
      color: #94A3B8;
      font-size: 14px;
    }

    .other-methods i {
      font-size: 20px;
    }

    .fa-cc-visa { color: #165DFF; }
    .fa-cc-mastercard { color: #FF5F00; }
    .fa-cc-amex { color: #108168; }

/* Buy Button */
.buy-btn {
  width: 100%;
  background-color: #165DFF;
  color: white;
  border: none;
  border-radius: 8px;
  padding: 14px 20px;
  font-size: 16px;
  font-weight: 600;
  cursor: pointer;
  transition: all 0.3s ease;
  box-shadow: 0 4px 6px -1px rgba(0, 0, 0, 0.1), 0 2px 4px -1px rgba(0, 0, 0, 0.06);
}

.buy-btn:hover:not(:disabled) {
  background-color: #1354E5;
  transform: translateY(-1px);
  box-shadow: 0 10px 15px -3px rgba(22, 93, 255, 0.4), 0 4px 6px -2px rgba(22, 93, 255, 0.05);
}

.buy-btn:disabled {
  background-color: #475569;
  cursor: not-allowed;
}

/* Right Column */
.my-account-section {
  width: 300px;
  flex-shrink: 0;
}

.my-account-section h2 {
  font-size: 18px;
  font-weight: 600;
  margin-bottom: 24px;
  color: #FFFFFF;
}

.account-card {
  background-color: #1E293B;
  border-radius: 12px;
  box-shadow: 0 4px 6px -1px rgba(0, 0, 0, 0.1), 0 2px 4px -1px rgba(0, 0, 0, 0.06);
  transition: all 0.3s ease;
  border: 1px solid #334155;
  padding: 32px 24px;
  text-align: center;
}

.user-avatar {
  width: 80px;
  height: 80px;
  margin: 0 auto 16px;
  border-radius: 50%;
  overflow: hidden;
  background: #334155;
}

.user-avatar img {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

.user-avatar i {
  font-size: 40px;
  line-height: 80px;
  color: #94A3B8;
}

.user-name {
  font-size: 18px;
  font-weight: 600;
  color: #FFFFFF;
  margin-bottom: 4px;
}

.user-email {
  font-size: 14px;
  color: #94A3B8;
  margin-bottom: 24px;
  padding-bottom: 24px;
  border-bottom: 1px solid #334155;
}

.balance-amount {
  font-size: 36px;
  font-weight: 700;
  color: #165DFF;
  margin-bottom: 4px;
}

.balance-label {
  font-size: 14px;
  color: #94A3B8;
  margin-bottom: 8px;
}

.balance-desc {
  font-size: 12px;
  color: #64748B;
}

/* Auto Top-up Banner */
.auto-top-up-banner {
  max-width: 1200px;
  margin: 40px auto 0;
  background-color: #f8fafc;
  border: 1px solid #e5e7eb;
  border-radius: 8px;
  padding: 16px 24px;
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.banner-label {
  font-weight: 600;
  margin-right: 8px;
  color: #111;
}

.banner-text {
  color: #4b5563;
  font-size: 14px;
}

.enable-btn {
  background-color: #2563eb;
  color: white;
  border: none;
  border-radius: 6px;
  padding: 8px 16px;
  font-size: 14px;
  font-weight: 500;
  cursor: pointer;
}

.enable-btn:hover {
  background-color: #1d4ed8;
}

/* Responsive */
@media (max-width: 768px) {
  .main-content {
    flex-direction: column;
  }

  .my-account-section {
    width: 100%;
  }

  .amount-cards {
    grid-template-columns: repeat(2, 1fr);
  }
}
</style>
