import Vue from 'vue'
import VueRouter from 'vue-router'

Vue.use(VueRouter)

const routes = [
  {
    path: '/login',
    name: 'Login',
    component: () => import('@/views/Login.vue')
  },
  {
    path: '/register',
    name: 'Register',
    component: () => import('@/views/Register.vue')
  },
  {
    path: '/',
    component: () => import('@/views/portal/PortalLayout.vue'),
    children: [
      {
        path: '',
        name: 'PortalHome',
        component: () => import('@/views/portal/PortalHome.vue')
      },
      {
        path: 'activities',
        name: 'PortalActivities',
        component: () => import('@/views/portal/PortalActivities.vue')
      },
      {
        path: 'activity/:id',
        name: 'PortalActivityDetail',
        component: () => import('@/views/portal/PortalActivityDetail.vue')
      },
      {
        path: 'about',
        name: 'About',
        component: () => import('@/views/portal/About.vue')
      }
    ]
  },
  {
    path: '/user',
    component: () => import('@/views/user/UserLayout.vue'),
    redirect: '/user/dashboard',
    children: [
      {
        path: 'dashboard',
        name: 'UserDashboard',
        component: () => import('@/views/user/Dashboard.vue')
      },
      {
        path: 'registrations',
        name: 'MyRegistrations',
        component: () => import('@/views/user/MyRegistrations.vue')
      },
      {
        path: 'checkins',
        name: 'MyCheckIns',
        component: () => import('@/views/user/MyCheckIns.vue')
      },
      {
        path: 'statistics',
        name: 'Statistics',
        component: () => import('@/views/user/Statistics.vue')
      },
      {
        path: 'profile',
        name: 'Profile',
        component: () => import('@/views/user/Profile.vue')
      }
    ]
  },
  {
    path: '/admin',
    component: () => import('@/views/admin/AdminLayout.vue'),
    redirect: '/admin/dashboard',
    children: [
      {
        path: 'dashboard',
        name: 'AdminDashboard',
        component: () => import('@/views/admin/Dashboard.vue')
      },
      {
        path: 'users',
        name: 'AdminUsers',
        component: () => import('@/views/admin/Users.vue')
      },
      {
        path: 'activities',
        name: 'AdminActivities',
        component: () => import('@/views/admin/Activities.vue')
      },
      {
        path: 'registrations',
        name: 'AdminRegistrations',
        component: () => import('@/views/admin/Registrations.vue')
      },
      {
        path: 'checkins',
        name: 'AdminCheckIns',
        component: () => import('@/views/admin/CheckIns.vue')
      },
      {
        path: 'announcements',
        name: 'AdminAnnouncements',
        component: () => import('@/views/admin/Announcements.vue')
      }
    ]
  }
]

const router = new VueRouter({
  mode: 'hash',
  routes
})

router.beforeEach((to, from, next) => {
  const token = localStorage.getItem('token')
  const user = JSON.parse(localStorage.getItem('user') || '{}')
  
  // 登录注册页面
  if (to.path === '/login' || to.path === '/register') {
    // 如果已登录，根据角色跳转
    if (token && user.role) {
      if (user.role === 'admin') {
        next('/admin/dashboard')
      } else {
        next('/') // 志愿者返回首页
      }
      return
    }
    next()
    return
  }
  
  // 门户页面（/, /activities, /activity/:id, /about）
  if (to.path === '/' || 
      to.path === '/activities' || 
      to.path.startsWith('/activity/') || 
      to.path === '/about') {
    // 如果是管理员，禁止访问门户页面，强制跳转到管理后台
    if (token && user.role === 'admin') {
      next('/admin/dashboard')
      return
    }
    next()
    return
  }
  
  // 用户中心和管理后台需要登录
  if (to.path.startsWith('/user') || to.path.startsWith('/admin')) {
    if (!token) {
      next('/login')
      return
    }
    
    // 管理员页面权限检查
    if (to.path.startsWith('/admin') && user.role !== 'admin') {
      next('/') // 非管理员返回首页
      return
    }
    
    next()
    return
  }
  
  next()
})

export default router
