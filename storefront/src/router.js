import { createRouter, createWebHistory } from 'vue-router'

const shop = () => import('./pages/Shop.vue')
const checkout = () => import('./pages/Checkout.vue')
const account = () => import('./pages/Account.vue')
const orders = () => import('./pages/Orders.vue')
const support = () => import('./pages/Support.vue')

export default createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  scrollBehavior: (to, from, saved) => saved || { top: 0 },
  routes: [
    { path: '/', name: 'home', component: shop },
    { path: '/products', name: 'catalog', component: shop },
    { path: '/products/:id', name: 'product', component: shop },
    { path: '/cart', name: 'cart', component: checkout },
    { path: '/checkout', name: 'checkout', component: checkout },
    { path: '/payment/:id', name: 'payment', component: checkout },
    { path: '/payment/:id/result', name: 'result', component: checkout },
    { path: '/login', name: 'login', component: account },
    { path: '/register', name: 'register', component: account },
    { path: '/account', name: 'account', component: account },
    { path: '/addresses', name: 'addresses', component: account },
    { path: '/addresses/edit/:id?', name: 'address', component: account },
    { path: '/orders', name: 'orders', component: orders },
    { path: '/orders/:id', name: 'order', component: orders },
    { path: '/orders/:id/logistics', name: 'logistics', component: orders },
    { path: '/orders/:id/support', name: 'chat', component: support },
    { path: '/orders/:id/after-sale', name: 'request', component: support },
    { path: '/after-sales', name: 'cases', component: support },
    { path: '/after-sales/:id', name: 'case', component: support },
    { path: '/after-sales/:id/materials', name: 'materials', component: support },
    { path: '/:pathMatch(.*)*', redirect: '/' },
  ],
})
