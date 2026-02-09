<template>
  <div :class="classObj" class="app-wrapper" :style="{'--current-color': theme}">
    <div v-if="device==='mobile'&&sidebar.opened" class="drawer-bg" @click="handleClickOutside"/>
    <div :class="{hasTagsView:needTagsView,sidebarHide:sidebar.hide}" class="layout-container">
      <div :class="{'fixed-header':fixedHeader}" class="header-container">
        <navbar @setLayout="setLayout"/>
        <tags-view v-if="needTagsView"/>
      </div>
      <div class="content-wrapper">
        <sidebar v-if="!sidebar.hide" class="sidebar-container"/>
        <div class="main-container">
          <app-main/>
          <!-- <settings ref="settingRef"/> -->
        </div>
      </div>
    </div>
  </div>
</template>

<script>
import { AppMain, Navbar, Settings, Sidebar, TagsView } from './components'
import ResizeMixin from './mixin/ResizeHandler'
import { mapState } from 'vuex'
import variables from '@/assets/styles/variables.scss'

export default {
  name: 'Layout',
  components: {
    AppMain,
    Navbar,
    Settings,
    Sidebar,
    TagsView
  },
  mixins: [ResizeMixin],
  computed: {
    ...mapState({
      theme: state => state.settings.theme,
      sideTheme: state => state.settings.sideTheme,
      sidebar: state => state.app.sidebar,
      device: state => state.app.device,
      needTagsView: state => state.settings.tagsView,
      fixedHeader: state => state.settings.fixedHeader
    }),
    classObj() {
      return {
        hideSidebar: !this.sidebar.opened,
        openSidebar: this.sidebar.opened,
        withoutAnimation: this.sidebar.withoutAnimation,
        mobile: this.device === 'mobile',
        [this.sideTheme]: true
      }
    },
    variables() {
      return variables
    }
  },
  methods: {
    handleClickOutside() {
      this.$store.dispatch('app/closeSideBar', { withoutAnimation: false })
    },
    setLayout() {
      // this.$refs.settingRef.openSetting()
    }
  }
}
</script>

<style lang="scss" scoped>
  @import "~@/assets/styles/mixin.scss";
  @import "~@/assets/styles/variables.scss";

  .app-wrapper {
    @include clearfix;
    position: relative;
    height: 100vh;
    width: 100%;
    background-color: $darker;
    color: #E2E8F0;
    overflow: hidden;
  }

  .layout-container {
    display: flex;
    flex-direction: column;
    height: 100%;
  }

  .header-container {
    z-index: 100;
  }

  .content-wrapper {
    display: flex;
    flex: 1;
    overflow: hidden;
  }

  .sidebar-container {
    position: sticky;
    top: 50px;
    height: calc(100vh - 50px);
    width: $base-sidebar-width !important;
    flex-shrink: 0;
    overflow-y: auto;
    z-index: 99;
    transition: width 0.28s;
  }

  .main-container {
    flex: 1;
    padding: 20px;
    overflow-y: auto;
    background-color: transparent;
    transition: all 0.28s;
  }

  /* 侧边栏隐藏时的样式 */
  .sidebarHide {
    .sidebar-container {
      width: 0 !important;
    }

    .main-container {
      width: 100% !important;
    }
  }

  /* 侧边栏折叠时的样式 */
  .hideSidebar {
    .sidebar-container {
      width: 54px !important;
    }
  }

  .hasTagsView {
    .main-container {
      padding-top: 60px;
    }

    .sidebar-container {
      top: 90px;
      height: calc(100vh - 90px);
    }
  }

  .fixed-header {
    box-shadow: 0 1px 4px rgba(0, 0, 0, 0.08);
  }

  .mobile {
    .content-wrapper {
      flex-direction: column;
    }

    .sidebar-container {
      position: fixed;
      top: 0;
      left: 0;
      height: 100vh;
    }

    .main-container {
      padding: 10px;
    }
  }
</style>
