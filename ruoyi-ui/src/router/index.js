import Vue from 'vue'
import Router from 'vue-router'

Vue.use(Router)

/* Layout */
import Layout from '@/layout'

/**
 * Note: 路由配置项
 *
 * hidden: true                     // 当设置 true 的时候该路由不会再侧边栏出现 如401，login等页面，或者如一些编辑页面/edit/1
 * alwaysShow: true                 // 当你一个路由下面的 children 声明的路由大于1个时，自动会变成嵌套的模式--如组件页面
 *                                  // 只有一个时，会将那个子路由当做根路由显示在侧边栏--如引导页面
 *                                  // 若你想不管路由下面的 children 声明的个数都显示你的根路由
 *                                  // 你可以设置 alwaysShow: true，这样它就会忽略之前定义的规则，一直显示根路由
 * redirect: noRedirect             // 当设置 noRedirect 的时候该路由在面包屑导航中不可被点击
 * name:'router-name'               // 设定路由的名字，一定要填写不然使用<keep-alive>时会出现各种问题
 * query: '{"id": 1, "name": "ry"}' // 访问路由的默认传递参数
 * roles: ['admin', 'common']       // 访问路由的角色权限
 * permissions: ['a:a:a', 'b:b:b']  // 访问路由的菜单权限
 * meta : {
    noCache: true                   // 如果设置为true，则不会被 <keep-alive> 缓存(默认 false)
    title: 'title'                  // 设置该路由在侧边栏和面包屑中展示的名字
    icon: 'svg-name'                // 设置该路由的图标，对应路径src/assets/icons/svg
    breadcrumb: false               // 如果设置为false，则不会在breadcrumb面包屑中显示
    activeMenu: '/system/user'      // 当路由设置了该属性，则会高亮相对应的侧边栏。
  }
 */

// 公共路由
export const constantRoutes = [
    {
      path: '/redirect',
      component: Layout,
      hidden: true,
      children: [
        {
          path: '/redirect/:path(.*)',
          component: () => import('@/views/redirect')
        }
      ]
    },
    {
      path: '/login',
      component: () => import('@/views/login'),
      hidden: true
    },
    {
      path: '/register',
      component: () => import('@/views/register'),
      hidden: true
    },
    {
      path: '/404',
      component: () => import('@/views/error/404'),
      hidden: true
    },
    {
      path: '/401',
      component: () => import('@/views/error/401'),
      hidden: true
    },
    {
      path: '/home',
      component: () => import('@/views/home'),
      hidden: true
    },
    // 根路径重定向到首页
    {
      path: '/',
      redirect: '/index',
      hidden: true
    },
    // 首页
    {
      path: '/index',
      component: Layout,
      children: [
        {
          path: '',
          component: () => import('@/views/index'),
          name: 'Index',
          meta: { title: 'Dashboard', icon: 'dashboard', affix: true }
        }
      ]
    },
    // 官网页
    {
      path: '/gohome',
      component: Layout,
      children: [
        {
          path: '',
          component: () => import('@/views/home'),
          name: 'GoHome',
          meta: { title: 'Homepage', icon: 'guide' }
        }
      ]
    },
    // Token生成
    {
      path: '/token',
      component: Layout,
      children: [
        {
          path: '',
          component: () => import('@/views/ai/token/index'),
          name: 'AiToken',
          meta: { title: 'Token', icon: 'lock' }
        }
      ]
    },
    // 支付页
    {
      path: '/pay',
      component: Layout,
      children: [
        {
          path: '',
          component: () => import('@/views/pay/index'),
          name: 'Pay',
          meta: { title: 'Payment', icon: 'money' }
        }
      ]
    },
    // 任务查询页
    {
      path: '/task',
      component: Layout,
      children: [
        {
          path: '',
          component: () => import('@/views/ai/task/index'),
          name: 'Task',
          meta: { title: 'Task Query', icon: 'list' }
        }
      ]
    },
    // 积分日志页
    {
      path: '/log',
      component: Layout,
      children: [
        {
          path: '',
          component: () => import('@/views/ai/pointLog/index'),
          name: 'Log',
          meta: { title: 'Point Log', icon: 'log' }
        }
      ]
    },

  // 文档页面
  {
    path: '/doc/index',
    hidden: true,
    component: () => import('@/views/doc/Documentation'),
    name: 'Documentation',
    meta: { title: 'Documentation', noCache: true }
  },

  // API调试工具页面（无侧边栏和导航头）
  {
    path: '/debug/index',
    hidden: true,
    component: () => import('@/views/tool/DebugPage'),
    name: 'DebugPage',
    meta: { title: 'API Debug Tool', noCache: true }
  },

  // 支付成功页面
  {
    path: '/payment-success',
    hidden: true,
    component: () => import('@/views/pay/payment-success'),
    name: 'PaymentSuccess',
    meta: { title: 'Payment Success', noCache: true }
  },
  // 支付失败页面
  {
    path: '/payment-failed',
    hidden: true,
    component: () => import('@/views/pay/payment-failed'),
    name: 'PaymentFailed',
    meta: { title: 'Payment Failed', noCache: true }
  },
  // 隐私政策页面（英文版）
  {
    path: '/PrivacyPolicy',
    hidden: true,
    component: () => import('@/views/PrivacyPolicy'),
    name: 'PrivacyPolicy',
    meta: { title: 'Privacy Policy', noCache: true }
  },
  // 服务条款页面（英文版）
  {
    path: '/TermsOfService',
    hidden: true,
    component: () => import('@/views/TermsOfService'),
    name: 'TermsOfService',
    meta: { title: 'Terms of Service', noCache: true }
  },
  // 退款政策页面（英文版）
  {
    path: '/RefundPolicy',
    hidden: true,
    component: () => import('@/views/RefundPolicy'),
    name: 'RefundPolicy',
    meta: { title: 'Refund Policy', noCache: true }
  },
  // 隐私政策页面（中文版）
  {
    path: '/PrivacyPolicyCn',
    hidden: true,
    component: () => import('@/views/PrivacyPolicyCn'),
    name: 'PrivacyPolicyCn',
    meta: { title: '隐私政策', noCache: true }
  },
  // 服务条款页面（中文版）
  {
    path: '/TermsOfServiceCn',
    hidden: true,
    component: () => import('@/views/TermsOfServiceCn'),
    name: 'TermsOfServiceCn',
    meta: { title: '服务条款', noCache: true }
  },
  // 退款政策页面（中文版）
  {
    path: '/RefundPolicyCn',
    hidden: true,
    component: () => import('@/views/RefundPolicyCn'),
    name: 'RefundPolicyCn',
    meta: { title: '退款政策', noCache: true }
  },
  // 联系我们页面
  {
    path: '/Contact',
    hidden: true,
    component: () => import('@/views/Contact'),
    name: 'Contact',
    meta: { title: 'Contact Us', noCache: true }
  },
  // 个人资料页面
  {
    path: '/system/user/profile',
    component: Layout,
    hidden: true,
    children: [
      {
        path: '',
        component: () => import('@/views/system/user/profile/index'),
        name: 'Profile',
        meta: { title: 'Personal Profile', activeMenu: '/system/user' }
      }
    ]
  }
]

// 动态路由，基于用户权限动态去加载
export const dynamicRoutes = [
  {
    path: '/system/user-auth',
    component: Layout,
    hidden: true,
    permissions: ['system:user:edit'],
    children: [
      {
        path: 'role/:userId(\\d+)',
        component: () => import('@/views/system/user/authRole'),
        name: 'AuthRole',
        meta: { title: 'Assign Role', activeMenu: '/system/user' }
      }
    ]
  },
  {
    path: '/system/role-auth',
    component: Layout,
    hidden: true,
    permissions: ['system:role:edit'],
    children: [
      {
        path: 'user/:roleId(\\d+)',
        component: () => import('@/views/system/role/authUser'),
        name: 'AuthUser',
        meta: { title: 'Assign User', activeMenu: '/system/role' }
      }
    ]
  },
  {
    path: '/system/dict-data',
    component: Layout,
    hidden: true,
    permissions: ['system:dict:list'],
    children: [
      {
        path: 'index/:dictId(\\d+)',
        component: () => import('@/views/system/dict/data'),
        name: 'Data',
        meta: { title: 'Dict Data', activeMenu: '/system/dict' }
      }
    ]
  },
  {
    path: '/monitor/job-log',
    component: Layout,
    hidden: true,
    permissions: ['monitor:job:list'],
    children: [
      {
        path: 'index/:jobId(\\d+)',
        component: () => import('@/views/monitor/job/log'),
        name: 'JobLog',
        meta: { title: 'Scheduling Log', activeMenu: '/monitor/job' }
      }
    ]
  },
  {
    path: '/tool/gen-edit',
    component: Layout,
    hidden: true,
    permissions: ['tool:gen:edit'],
    children: [
      {
        path: 'index/:tableId(\\d+)',
        component: () => import('@/views/tool/gen/editTable'),
        name: 'GenEdit',
        meta: { title: 'Edit Generation Config', activeMenu: '/tool/gen' }
      }
    ]
  }
]

// 防止连续点击多次路由报错
let routerPush = Router.prototype.push
let routerReplace = Router.prototype.replace
// push
Router.prototype.push = function push(location) {
  return routerPush.call(this, location).catch(err => err)
}
// replace
Router.prototype.replace = function push(location) {
  return routerReplace.call(this, location).catch(err => err)
}

export default new Router({
  mode: 'hash', // 使用hash模式避免打包后404问题
  scrollBehavior: () => ({ y: 0 }),
  routes: constantRoutes
})
