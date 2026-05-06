<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-08-29 14:56:15
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-08-26 16:03:02
 * @Description: 
 * @FilePath: \ztportal-web\src\layout\components\Header\components\userName.vue
 * 
-->
<template>
  <div class="userName ml10">
    <el-dropdown @visible-change="openDropdown" ref="dropdown" v-if="dropdownShow">
      <div class="dropdown_name flx-center">
        <!-- <img src="@/assets/logo/logo.png" alt="avatar" /> -->
        <div class="flex-direction-c headline">
          <div class="name" :style="{ color: nameStyle[globalStore.navTitle!] }">{{ name }}</div>
          <div class="post mt6" :style="{ color: postStyle[globalStore.navTitle!] }">{{ userInfo.postName || "" }}</div>
        </div>
        <el-icon
          :size="12"
          :color="globalStore.navTitle === 'portalSystem' ? 'var(--el-color-white)' : 'var(--el-menu-text-color)'"
          class="el-icon--right ml10"
          :class="activeDropdown ? 'tran-rotata180' : 'tran-rotata0'"
          ><arrow-down />
          <!-- <ArrowUp /> -->
        </el-icon>
      </div>
      <template #dropdown>
        <el-dropdown-menu class="user_info">
          <!-- 集团管理 只出现经典布局 -->
          <!-- <el-dropdown-item @click="changeConfigurationSystem('groupHome')" v-if="groupHomeShow()">
            <el-icon>
              <OfficeBuilding />
            </el-icon>
            {{ $t("header.groupHome") }}
          </el-dropdown-item> -->
          <el-dropdown-item
            @click="changeConfigurationSystem('workbench')"
            v-if="globalStore.navTitle === 'configurationSystem' || globalStore.layout === 'transverse'"
          >
            <el-icon>
              <Monitor />
            </el-icon>
            {{ $t("header.workbenchTitle") }}
          </el-dropdown-item>
          <!-- 后台管理  出现横向布局 或 不属于经典布局-->
          <el-dropdown-item
            @click="changeConfigurationSystem('configurationSystem')"
            v-if="globalStore.navTitle !== 'configurationSystem' && accessCodesInclude(['426313'])"
          >
            <el-icon>
              <Monitor />
            </el-icon>
            {{ $t("header.configurationSystem") }}
          </el-dropdown-item>
          <!-- 后台管理  出现横向布局 或 不属于经典布局-->
          <!-- <el-dropdown-item
            @click="changeConfigurationSystem('workbenchConfiguration')"
            v-if="globalStore.navTitle !== 'workbenchConfiguration'"
          >
            <el-icon>
              <Setting />
            </el-icon>
            {{ $t("header.workbenchTitle") }}
          </el-dropdown-item> -->
          <!-- 个人信息 -->
          <el-dropdown-item
            @click="changeConfigurationSystem('information')"
            v-if="route.path !== '/information' && userInfo.type !== 105"
          >
            <el-icon>
              <User />
            </el-icon>
            {{ $t("header.personalData") }}
          </el-dropdown-item>
          <!-- <el-dropdown-item @click="openDialog('passwordRef')">
            {{ $t("header.changePassword") }}
          </el-dropdown-item> -->
          <!--         
        <el-dropdown-item>
          <el-icon><Memo /></el-icon>
          <a href="https://wocwin.github.io/t-ui-plus/" target="_blank">vue3基础组件文档</a>
        </el-dropdown-item> -->
          <el-dropdown-item @click="goWorkOrderCenter" v-if="accessCodesInclude(['259506'])">
            <el-icon><DocumentChecked /></el-icon>
            {{ $t("header.workOrderCenter") }}
          </el-dropdown-item>
          <el-dropdown-item @click="logout" divided>
            <el-icon>
              <SwitchButton />
            </el-icon>
            {{ $t("header.logout") }}
          </el-dropdown-item>
        </el-dropdown-menu>
      </template>
    </el-dropdown>
    <!-- infoDialog -->
    <InfoDialog ref="infoRef"></InfoDialog>
    <!-- passwordDialog -->
    <PasswordDialog ref="passwordRef"></PasswordDialog>
    <dialogCom v-bind="DialogProps" ref="loginOutRef" @submit="loginOutSubmit">
      <div class="loginOut_title flx-center">你确定要退出登录吗?</div>
    </dialogCom>
  </div>
</template>

<script setup lang="ts" name="userName">
import { ref } from "vue";
import dialogCom from "@/components/dialog/index.vue";
import { accessCodesInclude } from "@/utils";
import { useUserStore } from "@/store/modules/user";
// import { useAuthStore } from "@/store/modules/auth";
import InfoDialog from "./InfoDialog.vue";
import PasswordDialog from "./PasswordDialog.vue";
import { useRoute, useRouter } from "vue-router";
import { useGlobalStore } from "@/store/modules/global";
import { useTheme } from "@/hooks/useTheme";
import type { DropdownInstance } from "element-plus";
import { storeToRefs } from "pinia";
import { useI18n } from "vue-i18n";
const { t } = useI18n();
let $t = t;
const route = useRoute();
const router = useRouter();
const { proxy } = getCurrentInstance() as any;
const $ElMessage = proxy.$ElMessage;
const dropdown = ref<DropdownInstance>();
const dropdownShow = ref(true);
const userStore = useUserStore();
const loginOutRef = ref<InstanceType<typeof dialogCom> | null>(null);
// const username = computed(() => userStore.name + ", 你好" || "欢迎回来");
// const userInfo = computed(() => userStore.userInfo);
const { name, userInfo } = storeToRefs(userStore);
const globalStore = useGlobalStore();
// const selectList = computed(() => globalStore.selectList);
const changeConfigurationSystem = async (val: string) => {
  const { configurationSystem } = useTheme();
  dropdownShow.value = false;
  openDropdown(false);
  nextTick(() => {
    dropdownShow.value = true;
  });
  configurationSystem(val);
};
const activeDropdown = ref(false);
const openDropdown = (visible: any) => {
  if (visible) activeDropdown.value = true;
  if (!visible) activeDropdown.value = false;
};
//
const nameStyle: Record<string, string> = {
  configurationSystem: "#333333",
  portalSystem: "#ffffff",
  workbenchConfiguration: "#ffffff",
  workOrderSystem: "#ffffff",
  helpSystem: "#ffffff"
};
const postStyle: Record<string, string> = {
  configurationSystem: "#999999",
  portalSystem: "#D5D5D5",
  workbenchConfiguration: "#D5D5D5",
  workOrderSystem: "#D5D5D5",
  helpSystem: "#D5D5D5"
};
const DialogProps = { title: "温馨提示", footer: true, width: "380px", height: "199px", top: "20vh" };

const goWorkOrderCenter = () => {
  router.push({
    path: "/workOrderCenter",
    query: {}
  });
};
// 退出登录
const logout = () => {
  loginOutRef.value?.openDialog();
};
const loginOutSubmit = () => {
  userStore.FedLogOut();
  window.location.href = import.meta.env.VITE_APP_ENV === "development" ? "/#/login" : "/#/login";
  $ElMessage.success({ message: "退出登录成功！" });
};
// 打开修改密码和个人信息弹窗
const infoRef = ref<InstanceType<typeof InfoDialog> | null>(null);
const passwordRef = ref<InstanceType<typeof PasswordDialog> | null>(null);
// const openDialog = (ref: string) => {
//   if (ref == "infoRef") infoRef.value?.openDialog();
//   // console.log(passwordRef, passwordRef.value);
//   if (ref == "passwordRef") passwordRef.value?.openDialog();
// };
</script>

<style scoped lang="scss">
.userName {
  cursor: pointer;
  overflow: hidden;

  .name_post {
    color: var(--el-menu-text-color);
  }

  .tran-rotata180 {
    transform: rotate(-180deg);
    transition: all 0.5s;
  }

  .tran-rotata0 {
    transform: rotate(0deg);
    transition: all 0.5s;
  }

  :deep(.headline) {
    align-items: flex-start;

    .name {
      font-weight: bold;
    }
  }
}

.user_info {
  cursor: pointer;

  :deep(.el-dropdown-menu__item) {
    display: flex;
    align-items: center;
    flex-direction: inherit;

    a {
      user-select: none;
    }
  }
}

.loginOut_title {
  height: 86px;
  font-size: 16px;
  color: #333333;
}
:deep(.el-dialog) .el-dialog__header {
  // margin-top: -3px;
  // padding-top: 0px;
  // padding-left: 16px;
  // padding-bottom: 14px;
}
</style>
