import { createRouter, createWebHistory } from 'vue-router'

const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes: [
    { path: '/', redirect: '/login' },
    {
      path: '/manager',
      component: () => import('@/views/Manager.vue'),
      meta: { requireAdmin: true },
      children: [
        { path: 'home', meta: { name: '系统首页' }, component: () => import('@/views/manager/Home.vue'),  },
        { path: 'admin', meta: { name: '用户信息' }, component: () => import('@/views/manager/Admin.vue'), },
        { path: 'notice', meta: { name: '系统公告' }, component: () => import('@/views/manager/Notice.vue'), },
        { path: 'garbageKnowledge', meta: { name: '垃圾分类科普' }, component: () => import('@/views/manager/GarbageKnowledge.vue'), },
        { path: 'garbageGuide', meta: { name: '垃圾分类引导' }, component: () => import('@/views/manager/GarbageGuide.vue'), },
        { path: 'person', meta: { name: '个人资料' }, component: () => import('@/views/manager/Person.vue'), },
        { path: 'password', meta: { name: '修改密码' }, component: () => import('@/views/manager/Password.vue'), },
        { path: 'prize', meta: { name: '奖品管理' }, component: () => import('@/views/manager/Prize.vue'), },
        { path: 'points', meta: { name: '积分记录' }, component: () => import('@/views/manager/Points.vue'), },
        { path: 'exchange', meta: { name: '兑换管理' }, component: () => import('@/views/manager/Exchange.vue'), },
        { path: 'supervision', meta: { name: '督导管理' }, component: () => import('@/views/manager/Supervision.vue'), },
        { path: 'feedback', meta: { name: '用户反馈管理' }, component: () => import('@/views/manager/Feedback.vue'), },
        { path: 'garbageStation', meta: { name: '投放点管理' }, component: () => import('@/views/manager/GarbageStation.vue'), },
        { path: 'statistics', meta: { name: '统计分析' }, component: () => import('@/views/manager/Statistics.vue'), },
        { path: 'ranking', meta: { name: '积分排行榜' }, component: () => import('@/views/manager/Ranking.vue'), },
        { path: 'recycleApply', meta: { name: '回收申请审核' }, component: () => import('@/views/manager/RecycleApply.vue'), },
      ]
    },
    {
      path: '/front',
      component: () => import('@/views/Front.vue'),
      meta: { requireAuth: true },
      children: [
        { path: 'home', component: () => import('@/views/front/Home.vue'),  },
        { path: 'knowledge', component: () => import('@/views/front/Knowledge.vue'),  },
        { path: 'guide', component: () => import('@/views/front/Guide.vue'),  },
        { path: 'person', component: () => import('@/views/front/Person.vue'),  },
        { path: 'points', component: () => import('@/views/front/Points.vue'),  },
        { path: 'mall', component: () => import('@/views/front/Mall.vue'),  },
        { path: 'ranking', component: () => import('@/views/front/Ranking.vue'),  },
        { path: 'supervision', component: () => import('@/views/front/Supervision.vue'),  },
        { path: 'feedback', component: () => import('@/views/front/Feedback.vue'),  },
        { path: 'map', component: () => import('@/views/front/Map.vue'),  },
        { path: 'recycleApply', component: () => import('@/views/front/RecycleApply.vue'),  }
      ]
    },
    { path: '/login', component: () => import('@/views/Login.vue') },
    { path: '/register', component: () => import('@/views/Register.vue') },
    { path: '/404', component: () => import('@/views/404.vue') },
    { path: '/:pathMatch(.*)', redirect: '/404' }
  ]
})

router.beforeEach((to, from, next) => {
  const user = JSON.parse(localStorage.getItem('xm-user') || '{}')
  
  if (to.path === '/login' || to.path === '/register') {
    next()
    return
  }
  
  if (to.meta.requireAdmin) {
    if (!user.id) {
      next('/login')
      return
    }
    if (user.role !== 'ADMIN') {
      next('/front/home')
      return
    }
  }
  
  if (to.meta.requireAuth) {
    if (!user.id) {
      next('/login')
      return
    }
  }
  
  next()
})

export default router
