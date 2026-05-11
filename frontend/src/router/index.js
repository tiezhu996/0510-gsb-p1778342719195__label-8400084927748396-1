import Vue from 'vue'
import VueRouter from 'vue-router'
import Login from '../views/Login.vue'
import Item from '../views/Item.vue'

Vue.use(VueRouter)

const routes = [
  {
    path: '/',
    redirect: '/login'
  },
  {
    path: '/login',
    name: 'Login',
    component: Login
  },
  {
    path: '/item',
    name: 'Item',
    component: Item,
    beforeEnter: (to, from, next) => {
      // 检查是否已登录
      const user = localStorage.getItem('user')
      if (user) {
        next()
      } else {
        next('/login')
      }
    }
  }
]

const router = new VueRouter({
  mode: 'history',
  base: process.env.BASE_URL,
  routes
})

export default router
