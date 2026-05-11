<template>
  <div class="item-container">
    <header class="header">
      <h1>商品页面</h1>
      <div class="user-info">
        <span>欢迎，{{ displayName }}</span>
        <button @click="goProfile" class="profile-btn">个人中心</button>
        <button @click="logout" class="logout-btn">退出登录</button>
      </div>
    </header>
    
    <main class="main-content">
      <div class="welcome-box">
        <h2>登录成功！</h2>
        <p>欢迎来到商品页面，该页面暂时未设计。</p>
        <p class="hint">这是一个简单的登录练习项目。</p>
      </div>
    </main>
  </div>
</template>

<script>
export default {
  name: 'Item',
  data() {
    return {
      username: '',
      nickname: ''
    }
  },
  computed: {
    displayName() {
      return this.nickname || this.username
    }
  },
  created() {
    const userStr = localStorage.getItem('user')
    if (userStr) {
      const user = JSON.parse(userStr)
      this.username = user.username
      this.nickname = user.nickname || ''
    }
  },
  methods: {
    goProfile() {
      this.$router.push('/profile')
    },
    logout() {
      localStorage.removeItem('user')
      this.$router.push('/login')
    }
  }
}
</script>

<style scoped>
.item-container {
  min-height: 100vh;
}

.header {
  background: white;
  padding: 15px 30px;
  display: flex;
  justify-content: space-between;
  align-items: center;
  box-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);
}

.header h1 {
  color: #333;
  font-size: 24px;
}

.user-info {
  display: flex;
  align-items: center;
  gap: 20px;
}

.user-info span {
  color: #666;
}

.profile-btn {
  padding: 8px 20px;
  background: #667eea;
  color: white;
  border: none;
  border-radius: 5px;
  cursor: pointer;
  transition: background 0.3s;
}

.profile-btn:hover {
  background: #5a6fd6;
}

.logout-btn {
  padding: 8px 20px;
  background: #e74c3c;
  color: white;
  border: none;
  border-radius: 5px;
  cursor: pointer;
  transition: background 0.3s;
}

.logout-btn:hover {
  background: #c0392b;
}

.main-content {
  display: flex;
  justify-content: center;
  align-items: center;
  padding: 50px 20px;
}

.welcome-box {
  background: white;
  padding: 50px;
  border-radius: 10px;
  box-shadow: 0 10px 30px rgba(0, 0, 0, 0.1);
  text-align: center;
  max-width: 500px;
}

.welcome-box h2 {
  color: #27ae60;
  font-size: 32px;
  margin-bottom: 20px;
}

.welcome-box p {
  color: #666;
  font-size: 16px;
  line-height: 1.6;
}

.welcome-box .hint {
  margin-top: 20px;
  color: #999;
  font-size: 14px;
}
</style>
