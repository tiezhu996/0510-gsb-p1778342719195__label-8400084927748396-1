<template>
  <div class="profile-container">
    <header class="header">
      <h1>个人中心</h1>
      <div class="nav-links">
        <button @click="goToItem" class="nav-btn">返回首页</button>
        <button @click="logout" class="logout-btn">退出登录</button>
      </div>
    </header>

    <main class="main-content">
      <div class="profile-card">
        <div class="profile-header">
          <div class="avatar">
            {{ displayName.charAt(0).toUpperCase() }}
          </div>
          <div class="user-basic">
            <h2>{{ displayName }}</h2>
            <p class="username">@{{ user.username }}</p>
          </div>
        </div>

        <form @submit.prevent="handleSave" class="profile-form">
          <div class="form-group">
            <label for="nickname">昵称</label>
            <input
              type="text"
              id="nickname"
              v-model="form.nickname"
              placeholder="请输入昵称"
              maxlength="50"
            />
          </div>

          <div class="form-group">
            <label for="email">邮箱</label>
            <input
              type="email"
              id="email"
              v-model="form.email"
              placeholder="请输入邮箱"
              maxlength="100"
            />
          </div>

          <div class="form-group">
            <label for="phone">手机号</label>
            <input
              type="tel"
              id="phone"
              v-model="form.phone"
              placeholder="请输入手机号"
              maxlength="20"
            />
          </div>

          <div v-if="errorMsg" class="error-msg">{{ errorMsg }}</div>
          <div v-if="successMsg" class="success-msg">{{ successMsg }}</div>

          <div class="form-actions">
            <button type="button" @click="resetForm" class="reset-btn" :disabled="loading">
              重置
            </button>
            <button type="submit" class="submit-btn" :disabled="loading">
              {{ loading ? '保存中...' : '保存修改' }}
            </button>
          </div>
        </form>
      </div>
    </main>
  </div>
</template>

<script>
import { getUserById, updateUser } from '@/api/user'

export default {
  name: 'Profile',
  data() {
    return {
      user: {
        id: null,
        username: '',
        nickname: '',
        email: '',
        phone: ''
      },
      form: {
        id: null,
        nickname: '',
        email: '',
        phone: ''
      },
      loading: false,
      errorMsg: '',
      successMsg: ''
    }
  },
  computed: {
    displayName() {
      return this.user.nickname || this.user.username || '用户'
    }
  },
  created() {
    this.loadUserInfo()
  },
  methods: {
    async loadUserInfo() {
      const userStr = localStorage.getItem('user')
      if (!userStr) {
        this.$router.push('/login')
        return
      }

      const storedUser = JSON.parse(userStr)
      if (!storedUser.id) {
        this.$router.push('/login')
        return
      }

      try {
        const res = await getUserById(storedUser.id)
        if (res.data.code === 200) {
          this.user = res.data.data
          this.form = {
            id: this.user.id,
            nickname: this.user.nickname || '',
            email: this.user.email || '',
            phone: this.user.phone || ''
          }
        } else {
          this.errorMsg = res.data.message || '加载用户信息失败'
        }
      } catch (error) {
        this.errorMsg = '网络错误，请稍后重试'
        console.error(error)
      }
    },
    resetForm() {
      this.errorMsg = ''
      this.successMsg = ''
      this.form = {
        id: this.user.id,
        nickname: this.user.nickname || '',
        email: this.user.email || '',
        phone: this.user.phone || ''
      }
    },
    async handleSave() {
      this.errorMsg = ''
      this.successMsg = ''

      if (this.form.email && !this.isValidEmail(this.form.email)) {
        this.errorMsg = '请输入有效的邮箱地址'
        return
      }

      if (this.form.phone && !this.isValidPhone(this.form.phone)) {
        this.errorMsg = '请输入有效的手机号'
        return
      }

      this.loading = true

      try {
        const res = await updateUser(this.form)
        if (res.data.code === 200) {
          this.successMsg = '保存成功'
          this.user = res.data.data

          const storedUser = JSON.parse(localStorage.getItem('user') || '{}')
          storedUser.nickname = this.user.nickname
          storedUser.email = this.user.email
          storedUser.phone = this.user.phone
          localStorage.setItem('user', JSON.stringify(storedUser))

          setTimeout(() => {
            this.successMsg = ''
          }, 3000)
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
    isValidEmail(email) {
      const emailRegex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/
      return emailRegex.test(email)
    },
    isValidPhone(phone) {
      const phoneRegex = /^1[3-9]\d{9}$/
      return phoneRegex.test(phone)
    },
    goToItem() {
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
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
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

.nav-links {
  display: flex;
  gap: 15px;
}

.nav-btn {
  padding: 8px 20px;
  background: #667eea;
  color: white;
  border: none;
  border-radius: 5px;
  cursor: pointer;
  transition: background 0.3s;
}

.nav-btn:hover {
  background: #5a67d8;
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

.profile-card {
  background: white;
  padding: 40px;
  border-radius: 15px;
  box-shadow: 0 10px 40px rgba(0, 0, 0, 0.2);
  width: 100%;
  max-width: 500px;
}

.profile-header {
  display: flex;
  align-items: center;
  gap: 20px;
  margin-bottom: 30px;
  padding-bottom: 20px;
  border-bottom: 1px solid #e1e1e1;
}

.avatar {
  width: 70px;
  height: 70px;
  border-radius: 50%;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  color: white;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 28px;
  font-weight: bold;
}

.user-basic h2 {
  color: #333;
  font-size: 24px;
  margin: 0 0 5px 0;
}

.username {
  color: #999;
  font-size: 14px;
  margin: 0;
}

.profile-form {
  display: flex;
  flex-direction: column;
  gap: 20px;
}

.form-group {
  display: flex;
  flex-direction: column;
  gap: 8px;
}

.form-group label {
  color: #555;
  font-size: 14px;
  font-weight: 500;
}

.form-group input {
  width: 100%;
  padding: 12px 15px;
  border: 2px solid #e1e1e1;
  border-radius: 8px;
  font-size: 14px;
  transition: border-color 0.3s;
  box-sizing: border-box;
}

.form-group input:focus {
  outline: none;
  border-color: #667eea;
}

.error-msg {
  color: #e74c3c;
  font-size: 14px;
  text-align: center;
}

.success-msg {
  color: #27ae60;
  font-size: 14px;
  text-align: center;
}

.form-actions {
  display: flex;
  gap: 15px;
  margin-top: 10px;
}

.reset-btn {
  flex: 1;
  padding: 12px;
  background: #95a5a6;
  color: white;
  border: none;
  border-radius: 8px;
  font-size: 16px;
  cursor: pointer;
  transition: background 0.3s;
}

.reset-btn:hover:not(:disabled) {
  background: #7f8c8d;
}

.reset-btn:disabled {
  opacity: 0.7;
  cursor: not-allowed;
}

.submit-btn {
  flex: 2;
  padding: 12px;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  color: white;
  border: none;
  border-radius: 8px;
  font-size: 16px;
  cursor: pointer;
  transition: transform 0.2s, box-shadow 0.2s;
}

.submit-btn:hover:not(:disabled) {
  transform: translateY(-2px);
  box-shadow: 0 5px 15px rgba(102, 126, 234, 0.4);
}

.submit-btn:disabled {
  opacity: 0.7;
  cursor: not-allowed;
}
</style>
