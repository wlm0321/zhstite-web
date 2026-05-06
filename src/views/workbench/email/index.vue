<template>
  <div class="emailManage flex-box">
    <div class="left flex-box">
      <el-button type="primary" class="left-write flex-box flex-ver-v" @click="toWrite"
        ><img src="@/assets/workbench/email/xie.png" class="write" /> 写信</el-button
      >
      <div class="mt10">
        <!-- active -->
        <div
          v-for="(item, index) in leftMenu"
          :key="index + 'leftMenu'"
          @click="changeType(index)"
          :class="activeType === index ? 'active' : ''"
          class="pos-r left-tab flex-box flex-between flex-ver-v"
        >
          <div class="flex-box flex-ver-v">
            <img :src="item.url" class="tab-img" />
            <div class="font">{{ item.name }}</div>
          </div>
          <div v-if="item.num" class="num">{{ item.num }}</div>
          <div class="left-blue"></div>
        </div>
      </div>
    </div>
    <div class="right ml10" :style="activeType === 4 ? 'overflow-y: hidden' : 'overflow-y: auto'">
      <!-- 收件 -->
      <emailInbox v-if="activeType === 0" @changeactivetype="changeactiveType" />
      <!-- 已发送 -->
      <sent v-if="activeType === 1" @changeactivetype="changeactiveType" />
      <!-- 草稿 -->
      <draft v-if="activeType === 2" @changeactivetype="changeactiveType" />
      <!-- 删除 -->
      <delemail v-if="activeType === 3" @changeactivetype="changeactiveType" />
      <!-- 写信 -->
      <writeletter
        v-if="activeType === 4"
        :id="detailId"
        :replayemail="replayEmail"
        :prevType="prevType"
        @changeactivetype="changeactiveType"
      />
      <!-- 详情 -->
      <emailDetail v-if="activeType === 5" :id="detailId" :prevType="prevType" @changeactivetype="changeactiveType" />
    </div>
  </div>
</template>

<script setup lang="ts">
import emailInbox from "@/views/workbench/email/emailInbox.vue";
import sent from "@/views/workbench/email/sent.vue";
import draft from "@/views/workbench/email/draft.vue";
import delemail from "@/views/workbench/email/delemail.vue";
import writeletter from "@/views/workbench/email/writeletter.vue";
import emailDetail from "@/views/workbench/email/emailDetail.vue";
import { emailCommonStatistic } from "@/api/workbench/email";

import { ref } from "vue";
import { useUserStore } from "@/store/modules/user";
const userStore = useUserStore();
const unRead = computed(() => userStore.inboxUnReadNumber);
// import { stringOperator } from "@/utils";
// const router = useRouter();
const route = useRoute();
const routePath = ref();
routePath.value = route.path.split("/");
const activeType = ref(0); //切换type
const prevType = ref(); //返回上一页type
const changeType = (index: number) => {
  activeType.value = index;
};
const leftMenu = ref([
  {
    name: "收信箱",
    url: new URL("@/assets/workbench/email/shou.png", import.meta.url).href,
    num: unRead,
    type: 0
  },
  { name: "已发送", url: new URL("@/assets/workbench/email/fa.png", import.meta.url).href, num: 0, type: 1 },
  { name: "草稿", url: new URL("@/assets/workbench/email/caogao.png", import.meta.url).href, num: 0, type: 2 },
  { name: "已删除", url: new URL("@/assets/workbench/email/shan.png", import.meta.url).href, num: 0, type: 3 }
]);
// 收件箱 邮件统计
const getemailCommonStatistic = () => {
  emailCommonStatistic().then((res: any) => {
    if (res.code === 20000) {
      userStore.inboxUnReadNumber = res.data.inboxUnReadNumber;
    }
  });
};
const detailId = ref();
const replayEmail = ref();
const toWrite = () => {
  activeType.value = 4;
  prevType.value = 0;
  detailId.value = null;
  replayEmail.value = "";
};
const changeactiveType = (val: any) => {
  activeType.value = val.type;
  prevType.value = val.prevType;
  if (val.id) {
    detailId.value = val.id;
  } else {
    detailId.value = null;
  }
  if (val.replayEmail) {
    replayEmail.value = val.replayEmail;
  } else {
    replayEmail.value = "";
  }
};

onMounted(() => {
  getemailCommonStatistic();
  // 跳转收件详情
  if (route.query.id) {
    detailId.value = Number(route.query.id);
    activeType.value = 5;
    prevType.value = 0;
  }
  if (route.query.staffId) {
    activeType.value = 4;
    prevType.value = 0;
    detailId.value = null;
    replayEmail.value = "";
  }
});
</script>
<style scoped lang="scss">
.emailManage {
  height: 100%;
  .left {
    width: 187px;
    flex-direction: column;
    background: #fff;
    border-radius: 6px;
    border-right: 1px solid #f0f0f0;
    overflow-y: auto;
    .left-write {
      width: 113px;
      height: 34px;
      border-radius: 4px;
      margin: 12px auto 0 auto;
      font-size: 14px;
      color: #fff;
      cursor: pointer;
      .write {
        width: 16px;
        height: 16px;
        margin-right: 12px;
      }
    }
    .left-tab {
      width: 100%;
      height: 47px;
      padding: 15px 18px;
      cursor: pointer;
      .tab-img {
        width: 18px;
        height: 18px;
      }
      .font {
        font-size: 14px;
        font-family: PingFangSC, PingFang SC;
        font-weight: 500;
        color: rgba(0, 0, 0, 0.88);
        margin-left: 8px;
      }
      .num {
        width: 22px;
        height: 22px;
        text-align: center;
        /* padding: 0px 7px 0px 6px; */
        background: #ee5d55;
        border-radius: 50%;
        line-height: 22px;
        color: #fff;
        font-size: 12px;
      }
      .left-blue {
        width: 4px;
        height: 47px;
        background: #2e65df;
        position: absolute;
        left: 0;
        display: none;
      }
      &:hover {
        background: #f0f2f5;
        .left-blue {
          display: block;
        }
      }
    }
    .active {
      background: #f0f2f5;
      .left-blue {
        display: block;
      }
    }
  }

  .right {
    flex: 1;
    height: 100%;
    border-radius: 6px;
    background: #fff;
    display: flex;
    flex-direction: column;
  }
}
</style>
