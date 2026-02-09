<template>
  <div class="stripe-checkout-page">
    <div class="main-content">
      <!-- Left Column: Product Selection -->
      <div class="product-selection-section">
        <div class="section-header">
          <h1>Select Product</h1>
        </div>
        
        <!-- Product Cards -->
        <div class="product-cards">
          <div v-for="product in products" :key="product.id" class="product-card"
            :class="{ 'selected': selectedProductId === product.id }" @click="selectProduct(product.id)">
            <div class="product-price">${{ product.price }}</div>
            <div class="product-name">{{ product.name }}</div>
            <div class="product-desc">{{ product.description }}</div>
          </div>
        </div>

        <!-- Payment Method -->
        <div class="payment-method-section">
          <h3>Payment Method</h3>
          <div class="payment-method-info">
            <i class="el-icon-credit-card" style="color: #635bff; font-size: 20px;"></i>
            <span class="method-logo stripe">Stripe</span>
          </div>
        </div>

        <!-- Checkout Button -->
        <button class="checkout-btn" @click="initiateStripeCheckout" :disabled="!selectedProductId || loading">
          {{ loading ? 'Processing...' : `Proceed to Checkout ($${selectedProduct.price})` }}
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
          
          <div class="account-balance">
            <div class="balance-amount">{{ point }} Credits</div>
            <div class="balance-label">Account Balance</div>
            <div class="balance-desc">The balance never expires.</div>
          </div>
        </div>
      </div>
    </div>

    <!-- Payment Result Dialog -->
    <el-dialog title="Payment Result" :visible.sync="paymentResultVisible" width="500px" append-to-body>
       <div class="payment-result-content">
        <div class="result-icon" :class="paymentSuccess ? 'success' : 'error'">
          <i :class="paymentSuccess ? 'el-icon-success' : 'el-icon-error'" style="font-size: 48px;"></i>
        </div>
        <div class="result-message">
          {{ paymentSuccess ? 'Payment Successful' : 'Payment Failed' }}
        </div>
        <div class="result-details" v-if="paymentResultMessage">
          {{ paymentResultMessage }}
        </div>
      </div>
      <span slot="footer" class="dialog-footer">
        <el-button @click="closePaymentResult">Close</el-button>
      </span>
    </el-dialog>
  </div>
</template>

<script>
import { mapGetters } from 'vuex'
import { getUserProfile } from "@/api/system/user"
import { getPanelGroupInfo } from "@/api/ai/point"
import { createCheckoutSession } from "@/api/pay"
export default {
  name: 'StripeCheckoutPage',
  data() {
    return {
      // 商品列表
      products: [
        {
          id: 1,
          name: 'Basic Plan',
          price: 10,
          description: '1000 Credits, Generate over 50 Videos'
        },
        {
          id: 2,
          name: 'Pro Plan',
          price: 50,
          description: '10,000 Credits, Generate over 500 Videos'
        },
        {
          id: 3,
          name: 'Premium Plan',
          price: 100,
          description: '20,000 Credits, Generate over 1,000 Videos'
        }
      ],
      // 选中的商品ID
      selectedProductId: 1, // Default selection (Basic Plan)
      // 加载状态
      loading: false,
      // 用户信息
      userId: null,
      point: 0,
      // 支付结果
      paymentResultVisible: false,
      paymentSuccess: false,
      paymentResultMessage: '',
      // Stripe配置
      stripePublishableKey: 'pk_live_51RZr6kH7UjMrp0BB9RvAbsWC2m36d2k53RvUQX9M6EzJ5STPr9Gv2WBOabjRlConIThkEx7UOo6J7NjfaNtY3iAu00YLL1Od0F'
    }
  },
  computed: {
    ...mapGetters([
      'avatar',
      'name',
      'nickName'
    ]),
    // 获取选中的商品
    selectedProduct() {
      return this.products.find(product => product.id === this.selectedProductId) || this.products[0]
    }
  },
  mounted() {
    this.getPointInfo()
  },
  methods: {
    // 选择商品
    selectProduct(productId) {
      this.selectedProductId = productId
    },
    
    // 获取用户信息和积分
    getPointInfo() {
      getUserProfile().then(response => {
        this.userId = response.data.userId
        getPanelGroupInfo(this.userId).then(response => {
          this.point = response.data.point
        })
      })
      .catch(error => {
        this.$message.error('接口调用异常')
        console.error(error)
      })
    },
    
    // 初始化Stripe Checkout
    initiateStripeCheckout() {
      this.loading = true
      
      // 调用后端API创建Stripe Checkout会话
      this.createCheckoutSession()
        .then(session => {
          // 重定向到Stripe Checkout页面
          const stripe = window.Stripe(this.stripePublishableKey)
          stripe.redirectToCheckout({
            sessionId: session.id
          })
        })
        .catch(error => {
          this.handlePaymentError(error)
        })
        .finally(() => {
          this.loading = false
        })
    },
    
    // 创建Checkout会话（调用后端API）
    createCheckoutSession() {
    
      return createCheckoutSession({
        productId: this.selectedProductId,
        userId: this.userId
      }).then(response => {
        return response
      }).catch(error => {
        console.error('Error creating checkout session:', error)
        throw error
      })
    
      /* // Mock implementation for testing
      return new Promise((resolve) => {
        setTimeout(() => {
          resolve({ id: 'cs_test_1234567890' })
        }, 500)
      })
      */
    },
    
    // 处理支付错误
    handlePaymentError(error) {
      console.error('Payment error:', error)
      this.paymentSuccess = false
      this.paymentResultMessage = error.message || 'Payment failed. Please try again.'
      this.paymentResultVisible = true
    },
    
    // 关闭支付结果对话框
    closePaymentResult() {
      this.paymentResultVisible = false
      this.paymentResultMessage = ''
    }
  }
}
</script>

<style scoped>
.stripe-checkout-page {
  min-height: 100vh;
  background-color: #f5f7fa;
  padding: 20px;
  display: flex;
  justify-content: center;
  align-items: center;
}

.main-content {
  max-width: 1200px;
  width: 100%;
  display: flex;
  gap: 20px;
  background-color: #fff;
  border-radius: 8px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.1);
  overflow: hidden;
}

/* Product Selection Section */
.product-selection-section {
  flex: 2;
  padding: 30px;
}

.section-header {
  margin-bottom: 30px;
}

.section-header h1 {
  font-size: 24px;
  font-weight: bold;
  color: #333;
}

.product-cards {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(250px, 1fr));
  gap: 20px;
  margin-bottom: 30px;
}

.product-card {
  padding: 25px;
  background-color: #f9f9f9;
  border: 2px solid #e6e6e6;
  border-radius: 8px;
  cursor: pointer;
  transition: all 0.3s ease;
  text-align: center;
}

.product-card:hover {
  border-color: #635bff;
  transform: translateY(-5px);
  box-shadow: 0 5px 15px rgba(0, 0, 0, 0.1);
}

.product-card.selected {
  border-color: #635bff;
  background-color: rgba(99, 91, 255, 0.05);
  box-shadow: 0 5px 15px rgba(99, 91, 255, 0.15);
}

.product-price {
  font-size: 28px;
  font-weight: bold;
  color: #635bff;
  margin-bottom: 10px;
}

.product-name {
  font-size: 18px;
  font-weight: bold;
  color: #333;
  margin-bottom: 10px;
}

.product-desc {
  font-size: 14px;
  color: #666;
}

/* Payment Method Section */
.payment-method-section {
  margin-bottom: 30px;
}

.payment-method-section h3 {
  font-size: 16px;
  font-weight: bold;
  color: #333;
  margin-bottom: 15px;
}

.payment-method-info {
  display: flex;
  align-items: center;
  gap: 10px;
  padding: 15px;
  background-color: #f9f9f9;
  border-radius: 8px;
}

.method-logo.stripe {
  font-size: 18px;
  font-weight: bold;
  color: #008cff;
}

/* Checkout Button */
.checkout-btn {
  width: 100%;
  padding: 15px;
  background-color: #635bff;
  color: #fff;
  border: none;
  border-radius: 8px;
  font-size: 16px;
  font-weight: bold;
  cursor: pointer;
  transition: background-color 0.3s ease;
}

.checkout-btn:hover:not(:disabled) {
  background-color: #5248e8;
}

.checkout-btn:disabled {
  background-color: #c4c4c4;
  cursor: not-allowed;
}

/* My Account Section */
.my-account-section {
  flex: 1;
  padding: 30px;
  background-color: #f9f9f9;
  border-left: 1px solid #e6e6e6;
}

.my-account-section h2 {
  font-size: 20px;
  font-weight: bold;
  color: #333;
  margin-bottom: 20px;
}

.account-card {
  background-color: #fff;
  padding: 25px;
  border-radius: 8px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
  text-align: center;
}

.user-avatar {
  width: 80px;
  height: 80px;
  border-radius: 50%;
  background-color: #f0f0f0;
  display: flex;
  justify-content: center;
  align-items: center;
  margin: 0 auto 15px;
  overflow: hidden;
}

.user-avatar img {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

.user-avatar i {
  font-size: 40px;
  color: #999;
}

.user-name {
  font-size: 18px;
  font-weight: bold;
  color: #333;
  margin-bottom: 20px;
}

.account-balance {
  margin-top: 20px;
  padding-top: 20px;
  border-top: 1px solid #e6e6e6;
}

.balance-amount {
  font-size: 24px;
  font-weight: bold;
  color: #635bff;
  margin-bottom: 5px;
}

.balance-label {
  font-size: 14px;
  color: #333;
  margin-bottom: 5px;
}

.balance-desc {
  font-size: 12px;
  color: #666;
}

/* Payment Result Dialog */
.payment-result-content {
  text-align: center;
  padding: 20px 0;
}

.result-icon {
  margin-bottom: 20px;
}

.result-icon.success {
  color: #67c23a;
}

.result-icon.error {
  color: #f56c6c;
}

.result-message {
  font-size: 18px;
  font-weight: bold;
  color: #333;
  margin-bottom: 10px;
}

.result-details {
  font-size: 14px;
  color: #666;
}
</style>
