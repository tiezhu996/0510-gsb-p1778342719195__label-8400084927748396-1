<template>
  <div class="login-container">
    <div class="login-box">
      <h2>{{ isLogin ? '用户登录' : '用户注册' }}</h2>
      
      <form @submit.prevent="handleSubmit">
        <div class="form-group">
          <label for="username">用户名</label>
          <input 
            type="text" 
            id="username" 
            v-model="form.username" 
            placeholder="请输入用户名"
            required
          />
        </div>
        
        <div class="form-group">
          <label for="password">密码</label>
          <input 
            type="password" 
            id="password" 
            v-model="form.password" 
            placeholder="请输入密码"
            required
          />
        </div>
        
        <div v-if="!isLogin" class="form-group">
          <label for="confirmPassword">确认密码</label>
          <input 
            type="password" 
            id="confirmPassword" 
            v-model="form.confirmPassword" 
            placeholder="请再次输入密码"
            required
          />
        </div>
        
        <div v-if="errorMsg" class="error-msg">{{ errorMsg }}</div>
        <div v-if="successMsg" class="success-msg">{{ successMsg }}</div>
        
        <button type="submit" class="submit-btn" :disabled="loading">
          {{ loading ? '处理中...' : (isLogin ? '登录' : '注册') }}
        </button>
      </form>
      
      <div class="switch-mode">
        <span v-if="isLogin">
          还没有账号？
          <a href="#" @click.prevent="switchMode">立即注册</a>
        </span>
        <span v-else>
          已有账号？
          <a href="#" @click.prevent="switchMode">立即登录</a>
        </span>
      </div>
    </div>
  </div>
</template>

<script>
import { login, register } from '@/api/user'

export default {
  name: 'Login',
  data() {
    return {
      isLogin: true,
      loading: false,
      errorMsg: '',
      successMsg: '',
      form: {
        username: '',
        password: '',
        confirmPassword: ''
      }
    }
  },
  created() {
    // 如果已登录，跳转到商品页
    const user = localStorage.getItem('user')
    if (user) {
      this.$router.push('/item')
    }
  },
  methods: {
    switchMode() {
      this.isLogin = !this.isLogin
      this.errorMsg = ''
      this.successMsg = ''
      this.form = {
        username: '',
        password: '',
        confirmPassword: ''
      }
    },
    async handleSubmit() {
      this.errorMsg = ''
      this.successMsg = ''
      
      // 表单验证
      if (!this.form.username.trim()) {
        this.errorMsg = '请输入用户名'
        return
      }
      if (!this.form.password) {
        this.errorMsg = '请输入密码'
        return
      }
      
      if (!this.isLogin) {
        // 注册模式验证
        if (this.form.password !== this.form.confirmPassword) {
          this.errorMsg = '两次输入的密码不一致'
          return
        }
      }
      
      this.loading = true
      
      try {
        if (this.isLogin) {
          // 登录
          const res = await login(this.form.username, this.form.password)
          if (res.data.code === 200) {
            // 保存用户信息到 localStorage
            localStorage.setItem('user', JSON.stringify(res.data.data))
            // 跳转到商品页
            this.$router.push('/item')
          } else {
            this.errorMsg = res.data.message || '登录失败'
          }
        } else {
          // 注册
          const res = await register(this.form.username, this.form.password)
          if (res.data.code === 200) {
            this.successMsg = '注册成功，请登录'
            this.isLogin = true
            this.form.password = ''
            this.form.confirmPassword = ''
          } else {
            this.errorMsg = res.data.message || '注册失败'
          }
        }
      } catch (error) {
        this.errorMsg = '网络错误，请稍后重试'
        console.error(error)
      } finally {
        this.loading = false
      }
    }
  }
}
</script>

<style scoped>
.login-container {
  display: flex;
  justify-content: center;
  align-items: center;
  min-height: 100vh;
  padding: 20px;
}

.login-box {
  background: white;
  padding: 40px;
  border-radius: 10px;
  box-shadow: 0 15px 35px rgba(0, 0, 0, 0.2);
  width: 100%;
  max-width: 400px;
}

.login-box h2 {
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

.switch-mode {
  text-align: center;
  margin-top: 20px;
  color: #666;
  font-size: 14px;
}

.switch-mode a {
  color: #667eea;
  text-decoration: none;
  font-weight: bold;
}

.switch-mode a:hover {
  text-decoration: underline;
}
</style>
