<template>
  <div class="app-container">
    <div class="policy-container">
      <div class="back-button-container">
        <el-button type="primary" icon="el-icon-arrow-left" @click="goHome">返回首页</el-button>
      </div>
      <h1 class="policy-title">隐私政策</h1>
      
      <div class="policy-content">
        <section>
          <h2>引言</h2>
          <p>欢迎使用AI视频生成器。本隐私政策旨在说明我们如何收集、使用、披露和保护您在访问我们的网站、使用我们的服务或与我们互动时提供的信息。请仔细阅读本隐私政策。</p>
        </section>
        
        <section>
          <h2>我们收集的信息</h2>
          <p>我们可能通过多种方式收集关于您的信息，包括：</p>
          <ul>
            <li><strong>个人信息：</strong>当您注册账户或进行购买时提供的姓名、电子邮件地址、电话号码、账单地址和支付信息。</li>
            <li><strong>使用信息：</strong>关于您如何访问和使用我们服务的信息，包括您的浏览历史、搜索查询和设备信息。</li>
            <li><strong>设备信息：</strong>关于您用于访问我们服务的设备的信息，包括硬件型号、操作系统、唯一设备标识符和移动网络信息。</li>
            <li><strong>Cookies和跟踪技术：</strong>我们使用cookies和类似的跟踪技术来跟踪我们网站上的活动并保留某些信息。</li>
          </ul>
        </section>
        
        <section>
          <h2>我们如何使用您的信息</h2>
          <p>我们使用收集的信息来：</p>
          <ul>
            <li>提供、维护和改进我们的服务</li>
            <li>处理您的交易并向您发送相关信息</li>
            <li>向您发送营销通讯</li>
            <li>回应您的评论、问题和请求</li>
            <li>监控和分析与我们服务相关的趋势、使用情况和活动</li>
            <li>检测、调查和防止欺诈交易和其他非法活动</li>
            <li>个性化您使用我们服务的体验</li>
          </ul>
        </section>
        
        <section>
          <h2>信息共享和披露</h2>
          <p>我们可能与以下方共享您的信息：</p>
          <ul>
            <li><strong>服务提供商：</strong>我们可能与代表我们提供服务的第三方服务提供商共享您的信息。</li>
            <li><strong>业务合作伙伴：</strong>我们可能与我们的业务合作伙伴共享您的信息，以便为您提供某些产品、服务或促销。</li>
            <li><strong>法律要求：</strong>如果法律要求我们这样做，或者响应公共当局的有效请求，我们可能会披露您的信息。</li>
            <li><strong>业务转让：</strong>与任何合并、出售公司资产或另一公司收购我们全部或部分业务有关。</li>
          </ul>
        </section>
        
        <section>
          <h2>数据安全</h2>
          <p>我们使用行政、技术和物理安全措施来帮助保护您的个人信息。虽然我们已采取合理步骤保护您提供给我们的个人信息，但请注意，尽管我们做出了努力，没有任何安全措施是完美或不可穿透的。</p>
        </section>
        
        <section>
          <h2>您的权利和选择</h2>
          <p>根据您所在的位置，您可能有权：</p>
          <ul>
            <li>访问我们持有的关于您的个人信息</li>
            <li>要求更正您的个人信息</li>
            <li>要求删除您的个人信息</li>
            <li>反对或限制我们处理您的个人信息</li>
            <li>要求您的个人信息可携带</li>
            <li>在我们依赖您的同意处理您的个人信息的情况下撤回您的同意</li>
          </ul>
        </section>
        
        <section>
          <h2>第三方链接</h2>
          <p>我们的网站可能包含指向第三方网站和服务的链接。这些第三方的信息实践不受本隐私政策的约束。我们鼓励您查看这些第三方的隐私政策。</p>
        </section>
        
        <section>
          <h2>儿童隐私</h2>
          <p>我们的服务不适用于13岁以下的儿童。我们不会故意收集13岁以下儿童的个人信息。如果我们发现我们已经收集了13岁以下儿童的个人信息，我们将采取步骤删除这些信息。</p>
        </section>
        
        <section>
          <h2>本隐私政策的更改</h2>
          <p>我们可能会不时更新本隐私政策。我们将通过在本页面上发布新的隐私政策来通知您任何更改。建议您定期查看本隐私政策以了解任何更改。</p>
        </section>
        
        <section>
          <h2>联系我们</h2>
          <p>如果您对本隐私政策有任何问题或疑虑，请通过以下方式联系我们：</p>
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
  name: 'PrivacyPolicyCn',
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
    document.title = '隐私政策 - AI视频生成器'
  }
}
</script>

<style scoped>
.app-container {
  min-height: 80vh;
  padding: 40px 20px;
  background-color: #f5f7fa;
}

.policy-container {
  max-width: 1000px;
  margin: 0 auto;
  background-color: #ffffff;
  border-radius: 8px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.1);
  padding: 40px;
}

.policy-title {
  font-size: 32px;
  font-weight: 600;
  color: #303133;
  margin-bottom: 30px;
  text-align: center;
}

.policy-content {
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
  .policy-container {
    padding: 20px;
  }
  
  .policy-title {
    font-size: 24px;
  }
  
  h2 {
    font-size: 18px;
  }
}
</style>