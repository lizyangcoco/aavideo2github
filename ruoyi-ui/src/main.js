import Vue from 'vue'
import VueCompositionAPI from '@vue/composition-api'
import { StripePlugin, StripeElementsPlugin } from '@vue-stripe/vue-stripe'

import Cookies from 'js-cookie'

Vue.use(VueCompositionAPI)

// Initialize Stripe Plugin
Vue.use(StripePlugin, {
  pk: 'pk_test_51RZr6wQdeBIsdu7QtpL6JuQStaQsT3H2oFa7YzxMjbEIaD2HQX33Kx1J6Io2bK2ivLJousEwrhI8JMJma1I80LIx00tp4U8TVE',
  apiVersion: '2020-08-27',
  locale: 'en'
})
Vue.use(StripeElementsPlugin)

import Element from 'element-ui'
import './assets/styles/element-variables.scss'

import '@/assets/styles/index.scss' // global css
import '@/assets/styles/ruoyi.scss' // ruoyi css
import App from './App'
import store from './store'
import router from './router'
import directive from './directive' // directive
import plugins from './plugins' // plugins
import { download } from '@/utils/request'

import './assets/icons' // icon
import './permission' // permission control
import { getDicts } from "@/api/system/dict/data"
import { getConfigKey } from "@/api/system/config"
import { parseTime, resetForm, addDateRange, selectDictLabel, selectDictLabels, handleTree } from "@/utils/ruoyi"
// 分页组件
import Pagination from "@/components/Pagination"
// 自定义表格工具组件
import RightToolbar from "@/components/RightToolbar"
// 富文本组件
import Editor from "@/components/Editor"
// 文件上传组件
import FileUpload from "@/components/FileUpload"
// 图片上传组件
import ImageUpload from "@/components/ImageUpload"
// 图片预览组件
import ImagePreview from "@/components/ImagePreview"
// 字典标签组件
import DictTag from '@/components/DictTag'
// 字典数据组件
import DictData from '@/components/DictData'

import i18n from './lang'
// 全局方法挂载
Vue.prototype.getDicts = getDicts
Vue.prototype.getConfigKey = getConfigKey
Vue.prototype.parseTime = parseTime
Vue.prototype.resetForm = resetForm
Vue.prototype.addDateRange = addDateRange
Vue.prototype.selectDictLabel = selectDictLabel
Vue.prototype.selectDictLabels = selectDictLabels
Vue.prototype.download = download
Vue.prototype.handleTree = handleTree

// 全局组件挂载
Vue.component('DictTag', DictTag)
Vue.component('Pagination', Pagination)
Vue.component('RightToolbar', RightToolbar)
Vue.component('Editor', Editor)
Vue.component('FileUpload', FileUpload)
Vue.component('ImageUpload', ImageUpload)
Vue.component('ImagePreview', ImagePreview)

Vue.use(directive)
Vue.use(plugins)
DictData.install()

// 导入并初始化 Airwallex SDK
import { init } from '@airwallex/components-sdk';

// 创建一个异步函数来初始化 Airwallex SDK，避免顶层 await 错误
async function initAirwallex() {
  try {
    const options = {
      locale: 'en',
      env: 'demo',
      enabledElements: ['payments'],
    };
    await init(options);
    console.log('Airwallex SDK initialized successfully');
  } catch (error) {
    console.error('Failed to initialize Airwallex SDK:', error);
  }
}

// 调用异步初始化函数
initAirwallex();

/**
 * If you don't want to use mock-server
 * you want to use MockJs for mock api
 * you can execute: mockXHR()
 *
 * Currently MockJs will be used in the production environment,
 * please remove it before going online! ! !
 */

Vue.use(Element, {
  i18n: (key, value) => i18n.t(key, value),
  size: Cookies.get('size') || 'medium'
})

Vue.config.productionTip = false

new Vue({
  el: '#app',
  router,
  store,
  i18n,
  render: h => h(App)
})
