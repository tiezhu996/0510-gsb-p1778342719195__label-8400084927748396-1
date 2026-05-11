<template>
  <div class="profile-container">
    <div class="profile-box">
      <div class="header">
        <h2>个人中心</h2>
        <button class="back-btn" @click="goBack">返回</button>
      </div>
      
      <form @submit.prevent="handleSubmit">
        <div class="form-group">
          <label>用户名</label>
          <input 
            type="text" 
            :value="user.username" 
            disabled
          />
        </div>
        
        <div class="form-group">
          <label for="nickname">昵称</label>
          <input 
            type="text" 
            id="nickname" 
            v-model="form.nickname" 
            placeholder="请输入昵称"
          />
        </div>
        
        <div class="form-group">
          <label for="email">邮箱</label>
          <input 
            type="email" 
            id="email" 
            v-model="form.email" 
            placeholder="请输入邮箱"
          />
        </div>
        
        <div class="form-group">
          <label for="phone">手机号</label>
          <input 
            type="tel" 
            id="phone" 
            v-model="form.phone" 
            placeholder="请输入手机号"
          />
        </div>
        
        <div v-if="errorMsg" class="error-msg">{{ errorMsg }}</div>
        <div v-if="successMsg" class="success-msg">{{ successMsg }}</div>
        
        <button type="submit" class="submit-btn" :disabled="loading">
          {{ loading ? '保存中...' : '保存修改' }}
        </button>
      </form>
    </div>
  </div>
</template>

<script>
import { getUserInfo, updateUserInfo } from '@/api/user'

export default {
  name: 'Profile',
  data() {
    return {
      user: {
        id: null,
        username: ''
      },
      form: {
        nickname: '',
        email: '',
        phone: ''
      },
      loading: false,
      errorMsg: '',
      successMsg: ''
    }
  },
  created() {
    this.loadUserInfo()
  },
  methods: {
    loadUserInfo() {
      const userStr = localStorage.getItem('user')
      if (!userStr) {
        this.$router.push('/login')
        return
      }
      
      const localUser = JSON.parse(userStr)
      this.user.id = localUser.id
      this.user.username = localUser.username
      
      getUserInfo(localUser.id).then(res => {
        if (res.data.code === 200) {
          const userData = res.data.data
          this.form.nickname = userData.nickname || ''
          this.form.email = userData.email || ''
          this.form.phone = userData.phone || ''
        }
      }).catch(error => {
        console.error(error)
        this.errorMsg = '加载用户信息失败'
      })
    },
    async handleSubmit() {
      this.errorMsg = ''
      this.successMsg = ''
      this.loading = true
      
      try {
        const res = await updateUserInfo(this.user.id, this.form)
        if (res.data.code === 200) {
          this.successMsg = '保存成功'
          const userStr = localStorage.getItem('user')
          if (userStr) {
            const localUser = JSON.parse(userStr)
            localUser.nickname = this.form.nickname
            localStorage.setItem('user', JSON.stringify(localUser))
          }
          setTimeout(() => {
            this.successMsg = ''
          }, 2000)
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
    }
  }
}
</script>

<style scoped>
.profile-container {
  display: flex;
  justify-content: center;
  align-items: center;
  min-height: 100vh;
  padding: 20px;
}

.profile-box {
  background: white;
  padding: 40px;
  border-radius: 10px;
  box-shadow: 0 15px 35px rgba(0, 0, 0, 0.2);
  width: 100%;
  max-width: 500px;
}

.header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 30px;
}

.header h2 {
  color: #333;
  font-size: 24px;
  margin: 0;
}

.back-btn {
  padding: 8px 16px;
  background: #f0f0f0;
  color: #333;
  border: none;
  border-radius: 5px;
  font-size: 14px;
  cursor: pointer;
  transition: background 0.3s;
}

.back-btn:hover {
  background: #e0e0e0;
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

.form-group input:disabled {
  background: #f5f5f5;
  color: #999;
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

.submit-btn {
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

.submit-btn:hover:not(:disabled) {
  transform: translateY(-2px);
  box-shadow: 0 5px 15px rgba(102, 126, 234, 0.4);
}

.submit-btn:disabled {
  opacity: 0.7;
  cursor: not-allowed;
}
</style>
