<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-08-28 16:14:38
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-03-19 09:09:30
 * @Description: 
 * @FilePath: \ztportal-web\src\layout\components\Header\components\information.vue
 * 
-->
<template>
  <div class="information mr24">
    <el-dropdown>
      <el-badge :value="Number(newInforVal)" class="item" :max="99" :hidden="newInforVal > 0 ? false : true">
        <svgIcon
          icon-class="icon-a-xingzhuangjiehe2"
          class="logo_bell"
          v-if="defaultRouter === 'configurationSystem'"
          @click="changeConfigurationSystem('message')"
        ></svgIcon>
        <svgIcon
          v-else
          icon-class="icon-a-xingzhuangjiehe2"
          class="logo_bell fff"
          @click="changeConfigurationSystem('message')"
        ></svgIcon>
      </el-badge>
      <template #dropdown>
        <el-dropdown-menu>
          <div class="title pt10 font12 color-999" v-if="tableData.length > 0">站内消息通知</div>
          <div class="font12 pd10 color-999" v-else>暂无消息</div>
          <el-dropdown-item v-for="(item, index) in tableData" :key="index">
            <div class="notice flex-box flex-ver-v">
              <div class="w130">
                <div class="font14 color-333">{{ item.title }}</div>
                <div class="font14 color-999">{{ parseTime(item.createTime, "{y}年{m}月{d}日") }}</div>
              </div>
              <div class="ml10"></div>
            </div>
          </el-dropdown-item>
        </el-dropdown-menu>
      </template>
    </el-dropdown>
  </div>
</template>

<script setup lang="ts">
// import { computed } from "vue";
import { getToken } from "@/utils/cookies";
import { useUserStore } from "@/store/modules/user";
import { useGlobalStore } from "@/store/modules/global";
import { noticeCountRead, noticeList } from "@/api/message/index";
import { parseTime } from "@/utils";
import { useTheme } from "@/hooks/useTheme";
const userStore = useUserStore();
const globalStore = useGlobalStore();
const { defaultRouter } = storeToRefs(globalStore);
const newInforVal = computed(() => userStore.readNum);
const { configurationSystem } = useTheme();
const changeConfigurationSystem = async (val: string) => {
  configurationSystem(val);
};
const getNoticeCountRead = () => {
  noticeCountRead().then((res: any) => {
    userStore.readNum = res.data?.value;
  });
};
interface tableData {
  title: string;
  createTime: string;
}
const tableData = ref<tableData[]>([]);
const getNoticeList = () => {
  let params = {
    page: 1,
    size: 5
  };
  noticeList(params).then((res: any) => {
    tableData.value = res.data?.array;
  });
};

onMounted(() => {
  if (getToken()) {
    getNoticeCountRead();
    getNoticeList();
  }
});
</script>

<style scoped lang="scss">
.information {
  width: 26px;
  height: 26px;
  cursor: pointer;

  .logo_bell {
    width: 100%;
    height: 26px;
  }
  .fff {
    color: #fff;
  }

  .notice {
    background: red;
    padding: 10px 14px;

    .w130 {
      width: 130px;
    }
  }

  :deep(.el-badge__content--danger) {
    background-color: #ff3b30;
  }

  :deep(.el-dropdown-menu) {
    padding: 0px;
  }

  :deep(.el-badge__content) {
    width: 20px;
    height: 20px;
    border-radius: 50%;
    border: 0;
    color: var(--el-color-white);
    font-size: 12px;
    line-height: 12px;
    font-family: HelveticaNeue;
  }
}

.title {
  padding-left: 15px;
}
.el-dropdown-menu {
  padding: 0;
}
.pt10 {
  padding-top: 10px;
}
.pd10 {
  padding: 10px;
}
</style>
