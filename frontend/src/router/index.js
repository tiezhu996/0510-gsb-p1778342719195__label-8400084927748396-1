import Vue from 'vue'
import VueRouter from 'vue-router'
import Login from '../views/Login.vue'
import Item from '../views/Item.vue'
import Profile from '../views/Profile.vue'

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
      const user = localStorage.getItem('user')
      if (user) {
        next()
      } else {
        next('/login')
      }
    }
  },
  {
    path: '/profile',
    name: 'Profile',
    component: Profile,
    beforeEnter: (to, from, next) => {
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
