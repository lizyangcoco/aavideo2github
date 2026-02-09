<template>
  <div class="navbar">
    <!-- Logo -->
    <div class="logo-container">
      <div class="logo-wrapper">
        <i class="fa fa-play-circle text-primary text-2xl"></i>
        <h1 class="logo-text">Future Labs API</h1>
      </div>
    </div>

    <!-- 用户信息和充值按钮 -->
    <div class="user-section">
      <el-dropdown trigger="click" @command="handleDropdownCommand">
        <div class="user-info cursor-pointer">
          <div class="user-avatar-wrapper">
            <div class="user-avatar">
              <span class="avatar-text">{{ nickName.charAt(0) }}</span>
            </div>
          </div>
          <div class="user-details">
            <p class="user-name">{{ nickName }}</p>
            <p class="user-points">Remaining Points: {{ userPoints }}</p>
          </div>
          <i class="fa fa-chevron-down ml-2 text-sm"></i>
        </div>
        <el-dropdown-menu slot="dropdown">
          <el-dropdown-item command="profile">
            <i class="fa fa-user mr-2"></i>Personal Profile
          </el-dropdown-item>
          <el-dropdown-item command="logout">
            <i class="fa fa-sign-out-alt mr-2"></i>Logout
          </el-dropdown-item>
        </el-dropdown-menu>
      </el-dropdown>
      <el-button type="primary" class="recharge-btn" @click="handleRecharge">
        <i class="fa fa-plus mr-2"></i>Recharge Points
      </el-button>
    </div>
  </div>
</template>

<script>
import { mapGetters } from 'vuex'
import { getUserProfile } from "@/api/system/user";
import { getPanelGroupInfo } from "@/api/ai/point";

export default {
  emits: ['setLayout'],
  data() {
    return {
      userPoints: 0
    }
  },
  computed: {
    ...mapGetters([
      'sidebar',
      'nickName'
    ])
  },
  mounted() {
    this.getUserPoints();
  },
  methods: {
    getUserPoints() {
      getUserProfile().then(response => {
        const userId = response.data.userId;
        getPanelGroupInfo(userId).then(res => {
          this.userPoints = res.data.point;
        });
      });
    },
    handleRecharge() {
      this.$router.push('/pay')
    },

    handleDropdownCommand(command) {
      switch (command) {
        case 'profile':
          // 跳转到个人资料页面
          this.$router.push('/system/user/profile');
          break;
        case 'logout':
          // 调用退出登录接口
          this.$store.dispatch('LogOut').then(() => {
            this.$router.push('/login');
          });
          break;
        default:
          break;
      }
    }
  }
}
</script>

<style lang="scss" scoped>
.navbar {
  height: 60px;
  display: flex;
  justify-content: space-between;
  align-items: center;
  background: #0F172A;
  border-bottom: 1px solid #333333;
  padding: 0 20px;
  box-shadow: 0 1px 4px rgba(0, 0, 0, 0.3);

  .logo-container {
    display: flex;
    align-items: center;
    gap: 10px;
  }

  .logo-wrapper {
    display: flex;
    align-items: center;
    gap: 8px;
  }

  .logo-text {
    font-size: 20px;
    font-weight: bold;
    background: linear-gradient(to right, #165DFF, #3B82F6);
    -webkit-background-clip: text;
    background-clip: text;
    color: transparent;
    margin: 0;
  }

  .user-section {
    display: flex;
    align-items: center;
    gap: 24px;
  }

  .user-info {
      display: flex;
      align-items: center;
      gap: 12px;
    }

    .cursor-pointer {
      cursor: pointer;
    }

    .user-section .text-sm {
      font-size: 0.875rem;
    }

    .user-section .ml-2 {
      margin-left: 0.5rem;
    }

    /* 下拉菜单样式 */
    .el-dropdown-menu {
      background-color: #1E293B !important;
      border-color: #334155 !important;
      box-shadow: 0 4px 12px rgba(0, 0, 0, 0.15) !important;
    }

    .el-dropdown-item {
      color: #bfcbd9 !important;
      background-color: transparent !important;
      transition: all 0.2s ease !important;

      &:hover {
        background-color: #273449 !important;
        color: #165DFF !important;
      }
    }

    .el-dropdown-item__icon {
      margin-right: 8px !important;
    }

  .user-avatar-wrapper {
    display: flex;
    align-items: center;
  }

  .user-avatar {
    width: 32px;
    height: 32px;
    border-radius: 50%;
    background: rgba(22, 93, 255, 0.2);
    display: flex;
    align-items: center;
    justify-content: center;
  }

  .avatar-text {
    font-weight: medium;
    color: #165DFF;
  }

  .user-details {
    display: flex;
    flex-direction: column;
  }

  .user-name {
    margin: 0;
    font-size: 14px;
    font-weight: medium;
    color: #ffffff;
  }

  .user-points {
    margin: 0;
    font-size: 12px;
    color: #999999;
  }

  .recharge-btn {
    background-color: #165DFF !important;
    color: #ffffff !important;
    font-weight: 500 !important;
    padding: 0.5rem 1.25rem !important;
    border-radius: 0.5rem !important;
    transition: all 0.3s ease !important;
    border: none !important;

    &:hover {
      background-color: rgba(22, 93, 255, 0.9) !important;
      transform: translateY(-1px);
      box-shadow: 0 4px 12px rgba(22, 93, 255, 0.3);
    }
  }
}
</style>
