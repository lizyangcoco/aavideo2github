<template>
  <div class="app-container">
    <div class="refund-container">
      <div class="back-button-container">
        <el-button type="primary" icon="el-icon-arrow-left" @click="goHome">返回首页</el-button>
      </div>
      <h1 class="refund-title">退款政策</h1>
      
      <div class="refund-content">
        <section>
          <h2>引言</h2>
          <p>感谢您使用AI视频生成器的服务。我们希望您对购买完全满意。本退款政策说明了我们关于退款和取消的指导原则。</p>
        </section>
        
        <section>
          <h2>退款资格</h2>
          <p>由于我们服务的数字性质，我们通常不提供积分或订阅购买的退款，除非在以下情况下：</p>
          <ul>
            <li><strong>服务不可用：</strong>如果由于我们方面的技术问题，我们的服务在较长时间内（超过24小时）不可用</li>
            <li><strong>技术错误：</strong>如果您遇到技术错误，阻止您使用您购买的服务，并且我们无法在48小时内解决问题</li>
            <li><strong>重复收费：</strong>如果您因同一交易意外被多次收费</li>
            <li><strong>欺诈性交易：</strong>如果您的账户被用于未授权购买</li>
          </ul>
        </section>
        
        <section>
          <h2>积分购买退款政策</h2>
          <p>为视频生成购买的积分被视为虚拟商品，一旦使用即不可退款。未使用的积分自购买之日起有效期为365天。</p>
          <p>未使用积分的退款请求必须在购买后14天内提交，并遵守以下条件：</p>
          <ul>
            <li>您不得使用购买的任何积分</li>
            <li>您必须提供购买证明</li>
            <li>请求必须通过我们的客户支持渠道提交</li>
            <li>我们保留根据我们的自行决定批准或拒绝退款请求的权利</li>
          </ul>
        </section>
        
        <section>
          <h2>订阅退款政策</h2>
          <p>对于基于订阅的服务，我们为首次订阅者提供7天退款保证。如果您对我们的服务不满意，您可以在初始订阅付款后7天内请求全额退款。</p>
          <p>在7天期限后，订阅费用不可退款。但是，您可以随时取消订阅，并在当前账单周期结束前继续访问服务。</p>
        </section>
        
        <section>
          <h2>退款请求流程</h2>
          <p>要请求退款，请按照以下步骤操作：</p>
          <ol>
            <li>在合格的退款期限内联系我们的客户支持团队</li>
            <li>提供您的账户信息、订单号和购买证明</li>
            <li>清楚地解释您的退款请求原因</li>
            <li>我们的客户支持团队将审核您的请求，并在3个工作日内回应</li>
          </ol>
          <p>退款请求可以通过以下方式提交：</p>
          <ul>
            <li>邮箱：service@ehyaya.com</li>
            <li>电话：18321033317</li>
          </ul>
        </section>
        
        <section>
          <h2>退款处理</h2>
          <p>一旦您的退款请求获得批准，我们将处理退款到您的原始支付方式。退款在您账户中显示的时间可能因您的支付提供商和银行的处理时间而异，通常为3-7个工作日。</p>
        </section>
        
        <section>
          <h2>不提供退款的情况</h2>
          <p>在以下情况下，我们不提供退款：</p>
          <ul>
            <li>购买后改变主意</li>
            <li>在积分过期前未能使用购买的积分</li>
            <li>由您的设备、互联网连接或第三方软件引起的技术问题</li>
            <li>使用不符合您期望但按描述正常运行的服务</li>
            <li>因违反我们的服务条款而被暂停或终止的账户</li>
          </ul>
        </section>
        
        <section>
          <h2>退款政策修改</h2>
          <p>我们保留随时修改本退款政策的权利。任何变更将在我们的网站上发布，修订后的政策将在发布后立即生效。我们鼓励您定期查看本政策。</p>
        </section>
        
        <section>
          <h2>联系我们</h2>
          <p>如果您对我们的退款政策有任何问题或疑虑，请联系我们的客户支持团队：</p>
          <p>邮箱：service@ehyaya.com</p>
          <p>电话：18321033317</p>
        </section>
      </div>
    </div>
  </div>
</template>

<script>
import { ElButton } from 'element-ui'


export default {
  name: 'RefundPolicyCn',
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
    // 设置页面标题
    document.title = '退款政策 - AI视频生成器'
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