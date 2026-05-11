<template>
  <div class="profile-container">
    <header class="header">
      <h1>个人中心</h1>
      <div class="user-info">
        <button @click="goBack" class="back-btn">返回</button>
        <button @click="logout" class="logout-btn">退出登录</button>
      </div>
    </header>

    <main class="main-content">
      <div class="profile-box">
        <h2>个人资料</h2>
        <form @submit.prevent="handleSave">
          <div class="form-group">
            <label for="username">用户名</label>
            <input type="text" id="username" :value="form.username" disabled class="disabled-input" />
          </div>

          <div class="form-group">
            <label for="nickname">昵称</label>
            <input type="text" id="nickname" v-model="form.nickname" placeholder="请输入昵称" />
          </div>

          <div class="form-group">
            <label for="email">邮箱</label>
            <input type="email" id="email" v-model="form.email" placeholder="请输入邮箱" />
          </div>

          <div class="form-group">
            <label for="phone">手机号</label>
            <input type="tel" id="phone" v-model="form.phone" placeholder="请输入手机号" />
          </div>

          <div v-if="errorMsg" class="error-msg">{{ errorMsg }}</div>
          <div v-if="successMsg" class="success-msg">{{ successMsg }}</div>

          <button type="submit" class="save-btn" :disabled="loading">
            {{ loading ? '保存中...' : '保存修改' }}
          </button>
        </form>
      </div>
    </main>
  </div>
</template>

<script>
import { getProfile, updateProfile } from '@/api/user'

export default {
  name: 'Profile',
  data() {
    return {
      loading: false,
      errorMsg: '',
      successMsg: '',
      form: {
        id: null,
        username: '',
        nickname: '',
        email: '',
        phone: ''
      }
    }
  },
  created() {
    this.loadProfile()
  },
  methods: {
    async loadProfile() {
      const userStr = localStorage.getItem('user')
      if (!userStr) {
        this.$router.push('/login')
        return
      }
      const user = JSON.parse(userStr)
      try {
        const res = await getProfile(user.id)
        if (res.data.code === 200) {
          const data = res.data.data
          this.form.id = data.id
          this.form.username = data.username
          this.form.nickname = data.nickname || ''
          this.form.email = data.email || ''
          this.form.phone = data.phone || ''
        } else {
          this.errorMsg = res.data.message || '获取个人资料失败'
        }
      } catch (error) {
        this.errorMsg = '网络错误，请稍后重试'
        console.error(error)
      }
    },
    async handleSave() {
      this.errorMsg = ''
      this.successMsg = ''

      if (this.form.email && !/^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(this.form.email)) {
        this.errorMsg = '邮箱格式不正确'
        return
      }

      if (this.form.phone && !/^1[3-9]\d{9}$/.test(this.form.phone)) {
        this.errorMsg = '手机号格式不正确'
        return
      }

      this.loading = true
      try {
        const res = await updateProfile({
          id: this.form.id,
          nickname: this.form.nickname,
          email: this.form.email,
          phone: this.form.phone
        })
        if (res.data.code === 200) {
          this.successMsg = '保存成功'
          const userStr = localStorage.getItem('user')
          if (userStr) {
            const user = JSON.parse(userStr)
            user.nickname = this.form.nickname
            user.email = this.form.email
            user.phone = this.form.phone
            localStorage.setItem('user', JSON.stringify(user))
          }
        } else {
          this.errorMsg = res.data.message || '保存失败'
        }
      } catch (error) {
        this.errorMsg = '网络错误，请稍后重试'
        console.error(error)
      } finally {
        this.loading = false
      }
    },
    goBack() {
      this.$router.push('/item')
    },
    logout() {
      localStorage.removeItem('user')
      this.$router.push('/login')
    }
  }
}
</script>

<style scoped>
.profile-container {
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
  gap: 12px;
}

.back-btn {
  padding: 8px 20px;
  background: #95a5a6;
  color: white;
  border: none;
  border-radius: 5px;
  cursor: pointer;
  transition: background 0.3s;
}

.back-btn:hover {
  background: #7f8c8d;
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
  align-items: flex-start;
  padding: 50px 20px;
}

.profile-box {
  background: white;
  padding: 40px;
  border-radius: 10px;
  box-shadow: 0 10px 30px rgba(0, 0, 0, 0.1);
  width: 100%;
  max-width: 500px;
}

.profile-box h2 {
  text-align: center;
  color: #333;
  margin-bottom: 30px;
  font-size: 24px;
}

.form-group {
  margin-bottom: 20px;
}

.form-group label {
  display: block;
  margin-bottom: 8px;
  color: #555;
  font-size: 14px;
}

.form-group input {
  width: 100%;
  padding: 12px 15px;
  border: 2px solid #e1e1e1;
  border-radius: 5px;
  font-size: 14px;
  transition: border-color 0.3s;
}

.form-group input:focus {
  outline: none;
  border-color: #667eea;
}

.disabled-input {
  background: #f5f5f5;
  color: #999;
  cursor: not-allowed;
}

.error-msg {
  color: #e74c3c;
  font-size: 14px;
  margin-bottom: 15px;
  text-align: center;
}

.success-msg {
  color: #27ae60;
  font-size: 14px;
  margin-bottom: 15px;
  text-align: center;
}

.save-btn {
  width: 100%;
  padding: 12px;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  color: white;
  border: none;
  border-radius: 5px;
  font-size: 16px;
  cursor: pointer;
  transition: transform 0.2s, box-shadow 0.2s;
}

.save-btn:hover:not(:disabled) {
  transform: translateY(-2px);
  box-shadow: 0 5px 15px rgba(102, 126, 234, 0.4);
}

.save-btn:disabled {
  opacity: 0.7;
  cursor: not-allowed;
}
</style>
