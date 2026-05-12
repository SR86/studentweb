//
//
//
//
//
// import {createRouter, createWebHistory} from 'vue-router'
// import Login from '../views/begin/Login.vue';
// import Register from '../views/begin/Register.vue';
// import {Message} from "@element-plus/icons-vue";
//
// const router = createRouter({
//   history: createWebHistory(import.meta.env.BASE_URL),
//   routes: [
//     {
//       path: '/', name: 'Manager', component: () => import('@/views/Manager.vue'),
//       redirect: '/login',
//       children: [
//         { path: 'home', name: 'Home', component: () => import('@/views/manager/Home.vue')},
//         { path: 'course', name: 'Course', component: () => import('@/views/manager/Course.vue')},
//         { path: 'experimentitems', name: 'Experimentitems', component: () => import('@/views/manager/Experimentitems.vue')},
//       ]
//     },    {
//       path: '/', name: 'Manager0', component: () => import('@/views/Manager0.vue'),
//       redirect: '/login',
//       children: [
//         { path: 'home0', name: 'Home0', component: () => import('@/views/student0/Home0.vue')},
//         { path: 'course0', name: 'Course0', component: () => import('@/views/student0/Course0.vue')},
//         { path: 'experimentitems0', name: 'Experimentitems0', component: () => import('@/views/student0/Experimentitems0.vue')},
//         { path:'password0',name:'password0',meta:{ name:'修改密码' },component:()=>import('../views/student0/Password1.vue')}
//       ]
//     },
//     {path: '/password', name: 'Password', component: Password,},
//     {path: '/register', name: 'Register', component: Register,},
//     {path: '/login', name: 'Login', component: Login,},
//
//   ]
// })
// // 导航守卫，前置处理
// router.beforeEach((to, from, next) => {
//   // let isAuthenticated = !!sessionStorage.getItem('userInfo');
//   let isAuthenticated = sessionStorage.getItem('userInfo')
//   // 如果路由要跳转到除了登录和注册的界面的话就判断是否已经登录，如果没有登录就强制跳到登录界面
//   if (to.path !== '/login'  && !isAuthenticated) {
//     next({ path: '/login' })
//     Message({
//       message: '请先登录！',
//       type: "warning",
//     });
//   } else next()
// })
//
//
// export default router



import {createRouter, createWebHistory} from 'vue-router'
import Login from '../views/begin/Login.vue';
import Register from '../views/begin/Register.vue';
import {Message} from "@element-plus/icons-vue";
import Password from "../views/begin/Password.vue";

const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes: [
    {
      path: '/', name: 'Manager', component: () => import('@/views/Manager.vue'),
      redirect: '/login',
      children: [
        { path: 'home', name: 'Home', component: () => import('@/views/manager/Home.vue')},
        { path: 'course', name: 'Course', component: () => import('@/views/manager/Course.vue')},
        { path: 'experimentitems', name: 'Experimentitems', component: () => import('@/views/manager/Experimentitems.vue')},
        { path:'password1',name:'password1',meta:{ name:'修改密码' },component:()=>import('../views/manager/Password1.vue')}
      ]
    },
    {
      path: '/', name: 'Manager0', component: () => import('@/views/Manager0.vue'),
      redirect: '/login',
      children: [
        { path: 'home0', name: 'Home0', component: () => import('@/views/student0/Home0.vue')},
        { path: 'course0', name: 'Course0', component: () => import('@/views/student0/Course0.vue')},
        { path: 'experimentitems0', name: 'Experimentitems0', component: () => import('@/views/student0/Experimentitems0.vue')},
        { path:'password0',name:'password0',meta:{ name:'修改密码' },component:()=>import('../views/student0/Password0.vue')}
      ]
    },
    {path: '/password', name: 'Password', component: Password,},
    {path: '/register', name: 'Register', component: Register,},
    {path: '/login', name: 'Login', component: Login,},

  ]
})
// 导航守卫，前置处理
router.beforeEach((to, from, next) => {
  // let isAuthenticated = !!sessionStorage.getItem('userInfo');
  let isAuthenticated = sessionStorage.getItem('userInfo')
  // 如果路由要跳转到除了登录和注册的界面的话就判断是否已经登录，如果没有登录就强制跳到登录界面
  if (to.path !== '/login'  && to.path !== '/register' &&to.path !== '/password'&&!isAuthenticated) {
    next({ path: '/login' })
    Message({
      message: '请先登录！',
      type: "warning",
    });
  } else next()
})


export default router
