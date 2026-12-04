<script setup>
import { computed, reactive, watch } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import AccountSidebar from '../AccountSidebar.vue'
import Breadcrumbs from '../Breadcrumbs.vue'
import { useStore } from '../store'

const route = useRoute()
const router = useRouter()
const store = useStore()

const auth = computed(() => ['login', 'register'].includes(route.name))
const register = computed(() => route.name === 'register')
const credentials = reactive({ name: '', password: '', confirmation: '' })
const form = reactive({})
const error = reactive({ text: '' })

const resume = computed(() => (route.query.next === '/checkout' ? '/checkout' : '/account'))
const titles = { account: '个人中心', addresses: '收货地址', address: '编辑收货地址' }
const title = computed(() =>
  route.name === 'address' && !route.params.id ? '新增收货地址' : titles[route.name]
)
const accountParents = computed(() => {
  if (route.name === 'account') return [['首页精选', '/']]
  const parents = [['我的账户', '/account']]
  if (route.name === 'address') parents.push(['收货地址', '/addresses'])
  return parents
})

watch(
  () => route.fullPath,
  () => {
    error.text = ''
    Object.assign(
      form,
      { id: null, name: '', phone: '', region: '', street: '', primary: false },
      store.addresses.find(item => item.id === Number(route.params.id))
    )
    credentials.password = ''
    credentials.confirmation = ''
  },
  { immediate: true }
)

function signIn() {
  if (!credentials.name.trim()) {
    error.text = '请输入用户名'
    return
  }
  if (register.value && credentials.password !== credentials.confirmation) {
    error.text = '两次输入的密码不一致'
    return
  }
  store.user = credentials.name.trim()
  credentials.password = ''
  credentials.confirmation = ''
  router.push(resume.value)
}

function save() {
  if (!form.name.trim() || !form.region.trim() || !form.street.trim()) {
    error.text = '请填写完整的收件信息'
    return
  }
  store.saveAddress({ ...form })
  router.push(route.query.next === '/checkout' ? '/checkout' : '/addresses')
}
</script>

<template>
  <!-- 登录 / 注册 -->
  <div v-if="auth" class="auth">
    <figure>
      <img
        :src="register ? '/products/automatic-espresso-machine.png' : '/products/noise-cancelling-earbuds.png'"
        alt="本期精选商品"
      >
      <figcaption>
        <b>{{ register ? '咖啡工坊全自动咖啡机' : '降噪蓝牙耳机' }}</b><br>
        <small>本期精选</small>
      </figcaption>
    </figure>

    <form class="stack" @submit.prevent="signIn">
      <h1>{{ register ? '创建账户' : '登录见山商城' }}</h1>
      <p>{{ register ? '使用账户购买商品并查看订单。' : '登录后可继续结算或查看你的订单。' }}</p>

      <label>
        用户名
        <input
          v-model="credentials.name"
          required
          maxlength="30"
          autocomplete="username"
          placeholder="输入用户名"
        >
      </label>
      <label>
        密码
        <input
          v-model="credentials.password"
          type="password"
          :autocomplete="register ? 'new-password' : 'current-password'"
          required
          maxlength="64"
          placeholder="输入密码"
        >
      </label>
      <label v-if="register">
        确认密码
        <input
          v-model="credentials.confirmation"
          type="password"
          autocomplete="new-password"
          required
          maxlength="64"
          placeholder="再次输入密码"
        >
      </label>

      <p v-if="error.text" role="alert">{{ error.text }}</p>
      <button class="btn wide">{{ register ? '注册并登录' : '登录' }}</button>
      <p>
        {{ register ? '已有账户？' : '还没有账户？' }}
        <RouterLink :to="{ name: register ? 'login' : 'register', query: route.query }">
          {{ register ? '去登录' : '创建账户' }} →
        </RouterLink>
      </p>
    </form>
  </div>

  <!-- 个人中心 / 地址管理 -->
  <template v-else>
    <Breadcrumbs :parents="accountParents" :current="title" />
    <h1 class="page-title">{{ title }}</h1>

    <div class="account-layout">
      <AccountSidebar />

      <!-- 个人中心 -->
      <div v-if="route.name === 'account'" class="stack">
        <section class="panel tinted between">
          <div>
            <h2>{{ store.user || '访客' }}</h2>
            <p>我的购物账户</p>
          </div>
          <RouterLink v-if="!store.user" class="btn" to="/login">登录</RouterLink>
          <button v-else class="btn outline" @click="store.user = ''">退出登录</button>
        </section>

        <section class="panel stack">
          <div class="between">
            <h3>我的订单</h3>
            <RouterLink to="/orders">全部订单　→</RouterLink>
          </div>
          <hr>
          <div class="spec-row">
            <RouterLink
              v-for="state in ['待付款', '待发货', '待收货', '已完成']"
              :key="state"
              :to="{ name: 'orders', query: { status: state } }"
            >
              {{ state }}
            </RouterLink>
          </div>
        </section>

        <section class="panel">
          <div class="between">
            <h3>最近物流</h3>
            <span class="badge">运输中</span>
          </div>
          <div class="line-item">
            <img src="/products/noise-cancelling-earbuds.png" alt="">
            <div class="grow">
              降噪蓝牙耳机<br>
              <small>包裹已到达中转站</small>
            </div>
            <RouterLink class="btn outline" to="/orders/DEMO-0618/logistics">查看物流</RouterLink>
          </div>
        </section>
      </div>

      <!-- 地址列表 -->
      <div v-else-if="route.name === 'addresses'" class="stack">
        <div class="between">
          <h3>常用地址</h3>
          <RouterLink class="btn" to="/addresses/edit">＋ 新增收货地址</RouterLink>
        </div>
        <div v-if="!store.addresses.length" class="panel">还没有收货地址。</div>
        <section v-for="item in store.addresses" :key="item.id" class="panel address-card between">
          <div>
            <h3>{{ item.name }}　<small>{{ item.phone }}</small></h3>
            <p>{{ item.region }}　{{ item.street }}</p>
            <span v-if="item.primary" class="badge">默认地址</span>
          </div>
          <div class="actions">
            <RouterLink class="btn outline" :to="'/addresses/edit/' + item.id">编辑</RouterLink>
            <button
              v-if="!item.primary"
              class="btn outline"
              @click="store.saveAddress({ ...item, primary: true })"
            >
              设为默认
            </button>
            <button
              class="text-button"
              @click="store.addresses = store.addresses.filter(address => address.id !== item.id)"
            >
              删除
            </button>
          </div>
        </section>
      </div>

      <!-- 新增 / 编辑地址 -->
      <form v-else class="panel stack" @submit.prevent="save">
        <h3>收件信息</h3>
        <hr>
        <div class="fields">
          <label>
            收件人
            <input v-model="form.name" required maxlength="30">
          </label>
          <label>
            联系电话
            <input v-model="form.phone" type="tel" required pattern="[0-9]{7,20}">
          </label>
        </div>
        <label>
          所在地区
          <input v-model="form.region" required placeholder="省 / 市 / 区">
        </label>
        <label>
          详细地址
          <input v-model="form.street" required maxlength="100">
        </label>
        <label class="inline">
          <input v-model="form.primary" type="checkbox"> 设为默认收货地址
        </label>
        <p v-if="error.text" role="alert">{{ error.text }}</p>
        <div class="actions">
          <button class="btn">保存地址</button>
          <RouterLink
            :to="route.query.next === '/checkout' ? '/checkout' : '/addresses'"
            class="btn outline"
          >
            取消
          </RouterLink>
        </div>
      </form>
    </div>
  </template>
</template>
