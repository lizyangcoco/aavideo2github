<template>
  <div class="login">
    <div class="login-bg">
        <div class="glow-orb orb-1"></div>
        <div class="glow-orb orb-2"></div>
    </div>
    
    <el-form ref="loginForm" :model="loginForm" :rules="loginRules" class="login-form">
      <div class="login-header">
        <div class="logo-icon">
            <i class="fas fa-play"></i>
        </div>
        <h3 class="title">AIVideo Login</h3>
      </div>
      
      <lang-select class="set-language" />
      
      <el-form-item prop="username">
        <el-input
          v-model="loginForm.username"
          type="text"
          auto-complete="off"
          :placeholder="$t('login.username')"
          class="dark-input"
        >
          <svg-icon slot="prefix" icon-class="user" class="el-input__icon input-icon" />
        </el-input>
      </el-form-item>
      
      <el-form-item prop="password">
        <el-input
          v-model="loginForm.password"
          type="password"
          auto-complete="off"
          :placeholder="$t('login.password')"
          @keyup.enter.native="handleLogin"
          class="dark-input"
        >
          <svg-icon slot="prefix" icon-class="password" class="el-input__icon input-icon" />
        </el-input>
      </el-form-item>
      
      <el-form-item prop="code" v-if="captchaEnabled">
        <el-input
          v-model="loginForm.code"
          auto-complete="off"
          :placeholder="$t('login.code')"
          style="width: 63%"
          @keyup.enter.native="handleLogin"
          class="dark-input"
        >
          <svg-icon slot="prefix" icon-class="validCode" class="el-input__icon input-icon" />
        </el-input>
        <div class="login-code">
          <img :src="codeUrl" @click="getCode" class="login-code-img"/>
        </div>
      </el-form-item>
      
      <el-checkbox v-model="loginForm.rememberMe" class="dark-checkbox">{{ $t('login.rememberMe') }}</el-checkbox>
      
      <el-form-item style="width:100%;">
        <el-button
          :loading="loading"
          size="medium"
          class="btn-glow"
          style="width:100%;"
          @click.native.prevent="handleLogin"
        >
          <span v-if="!loading">{{ $t('login.logIn') }}</span>
          <span v-else>Logging in...</span>
        </el-button>
        <div style="float: right; margin-top: 10px;" v-if="register">
          <router-link class="link-type" :to="'/register'">Register Now</router-link>
        </div>
      </el-form-item>
    </el-form>
    
    <!--  底部  -->
    <div class="el-login-footer">
      <span>Copyright © 2015-2026 imagine-future All Rights Reserved.</span>
    </div>
  </div>
</template>

<script>
import LangSelect from '@/components/LangSelect'
import { getCodeImg } from "@/api/login";
import Cookies from "js-cookie";
import { encrypt, decrypt } from '@/utils/jsencrypt'

export default {
  name: "Login",
  components: { LangSelect },
  data() {
    return {
      codeUrl: "",
      loginForm: {
        username: "",
        password: "",
        rememberMe: false,
        code: "",
        uuid: ""
      },
      loginRules: {
        username: [
          { required: true, trigger: "blur", message: this.$t('login.enterUsername') }
        ],
        password: [
          { required: true, trigger: "blur", message: this.$t('login.enterPassword') }
        ],
        code: [{ required: true, trigger: "change", message: this.$t('login.enterCode') }]
      },
      loading: false,
      // 验证码开关
      captchaEnabled: true,
      // 注册开关
      register: true,
      redirect: undefined
    };
  },
  watch: {
    $route: {
      handler: function(route) {
        this.redirect = route.query && route.query.redirect;
      },
      immediate: true
    }
  },
  created() {
    this.getCode();
    this.getCookie();
  },
  methods: {
    getCode() {
      getCodeImg().then(res => {
        this.captchaEnabled = res.captchaEnabled === undefined ? true : res.captchaEnabled;
        if (this.captchaEnabled) {
          this.codeUrl = "data:image/gif;base64," + res.img;
          this.loginForm.uuid = res.uuid;
        }
      });
    },
    getCookie() {
      const username = Cookies.get("username");
      const password = Cookies.get("password");
      const rememberMe = Cookies.get('rememberMe')
      this.loginForm = {
        username: username === undefined ? this.loginForm.username : username,
        password: password === undefined ? this.loginForm.password : decrypt(password),
        rememberMe: rememberMe === undefined ? false : Boolean(rememberMe)
      };
    },
    handleLogin() {
      this.$refs.loginForm.validate(valid => {
        if (valid) {
          this.loading = true;
          if (this.loginForm.rememberMe) {
            Cookies.set("username", this.loginForm.username, { expires: 30 });
            Cookies.set("password", encrypt(this.loginForm.password), { expires: 30 });
            Cookies.set('rememberMe', this.loginForm.rememberMe, { expires: 30 });
          } else {
            Cookies.remove("username");
            Cookies.remove("password");
            Cookies.remove('rememberMe');
          }
          this.$store.dispatch("Login", this.loginForm).then(() => {
            this.$router.push({ path: this.redirect || "/" }).catch(()=>{});
          }).catch(() => {
            this.loading = false;
            if (this.captchaEnabled) {
              this.getCode();
            }
          });
        }
      });
    }
  }
};
</script>

<style rel="stylesheet/scss" lang="scss">
@import url('https://fonts.googleapis.com/css2?family=Inter:wght@300;400;600;700&display=swap');

.login {
  display: flex;
  justify-content: center;
  align-items: center;
  height: 100%;
  background-color: #0f172a;
  background: linear-gradient(to bottom, #0f172a, #1e1b4b);
  position: relative;
  overflow: hidden;
  font-family: 'Inter', sans-serif;
}

.login-bg {
    position: absolute;
    top: 0;
    left: 0;
    width: 100%;
    height: 100%;
    z-index: 0;
    pointer-events: none;
}

.glow-orb {
    position: absolute;
    border-radius: 50%;
    filter: blur(80px);
    opacity: 0.4;
}

.orb-1 {
    width: 600px;
    height: 600px;
    background: #6366f1;
    top: -200px;
    left: -200px;
    animation: float 10s infinite ease-in-out;
}

.orb-2 {
    width: 500px;
    height: 500px;
    background: #ec4899;
    bottom: -100px;
    right: -100px;
    animation: float 12s infinite ease-in-out reverse;
}

@keyframes float {
    0%, 100% { transform: translate(0, 0); }
    50% { transform: translate(30px, -30px); }
}

.login-form {
  border-radius: 16px;
  background: rgba(30, 41, 59, 0.6);
  backdrop-filter: blur(12px);
  border: 1px solid rgba(255, 255, 255, 0.1);
  width: 400px;
  padding: 30px 35px;
  z-index: 1;
  box-shadow: 0 20px 40px rgba(0, 0, 0, 0.3);
  
  .el-input {
    height: 40px;
    input {
      height: 40px;
      background: rgba(15, 23, 42, 0.6);
      border: 1px solid rgba(255, 255, 255, 0.1);
      color: #fff;
      border-radius: 8px;
      
      &:focus {
        border-color: #6366f1;
      }
      
      &::placeholder {
        color: #64748b;
      }
    }
    
    .el-input__prefix {
        left: 10px;
    }
    
    .el-input__inner {
        padding-left: 40px;
    }
  }
  
  .input-icon {
    height: 39px;
    width: 14px;
    margin-left: 0;
    color: #94a3b8;
  }
}

.login-header {
    display: flex;
    align-items: center;
    justify-content: center;
    gap: 10px;
    margin-bottom: 30px;
}

.logo-icon {
    width: 32px;
    height: 32px;
    background: linear-gradient(135deg, #6366f1, #ec4899);
    border-radius: 8px;
    display: flex;
    align-items: center;
    justify-content: center;
    color: white;
    font-size: 14px;
}

.title {
  margin: 0;
  text-align: center;
  color: #fff;
  font-weight: 700;
  font-size: 24px;
}

.login-tip {
  font-size: 13px;
  text-align: center;
  color: #bfbfbf;
}

.login-code {
  width: 33%;
  height: 40px;
  float: right;
  img {
    cursor: pointer;
    vertical-align: middle;
    border-radius: 8px;
    height: 40px;
    opacity: 0.8;
    
    &:hover {
        opacity: 1;
    }
  }
}

.el-login-footer {
  height: 40px;
  line-height: 40px;
  position: fixed;
  bottom: 0;
  width: 100%;
  text-align: center;
  color: #64748b;
  font-family: 'Inter', sans-serif;
  font-size: 12px;
  letter-spacing: 1px;
}

.login-code-img {
  height: 40px;
}

.btn-glow {
    background: linear-gradient(90deg, #6366f1, #ec4899);
    border: none;
    border-radius: 8px;
    font-weight: 600;
    font-size: 16px;
    height: 44px;
    transition: all 0.3s;
    
    &:hover, &:focus {
        transform: translateY(-2px);
        box-shadow: 0 0 20px rgba(99, 102, 241, 0.5);
        background: linear-gradient(90deg, #6366f1, #ec4899);
        opacity: 0.9;
    }
}

.dark-checkbox {
    color: #94a3b8;
    margin-bottom: 20px;
    
    .el-checkbox__label {
        color: #94a3b8;
    }
    
    .el-checkbox__input.is-checked + .el-checkbox__label {
        color: #6366f1;
    }
    
    .el-checkbox__inner {
        background: rgba(15, 23, 42, 0.6);
        border-color: rgba(255, 255, 255, 0.2);
    }
    
    .el-checkbox__input.is-checked .el-checkbox__inner {
        background-color: #6366f1;
        border-color: #6366f1;
    }
}

.link-type {
    color: #6366f1;
    text-decoration: none;
    font-size: 14px;
    
    &:hover {
        color: #ec4899;
        text-decoration: underline;
    }
}

.set-language {
    position: absolute;
    top: 20px;
    right: 20px;
    color: #fff;
    
    .el-dropdown-link {
        color: #fff;
    }
}
</style>