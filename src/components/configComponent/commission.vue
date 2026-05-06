<template>
  <div class="commission flex-box flex-direction-c" ref="commissionRef">
    <!-- <img src="@/assets/logo/home_semicircle.png" class="home_semicircle" /> -->
    <homeHeader :identifying="'trendsLeft'" @even-more="evenMore">
      <template #btnGroup>
        <div class="fileType flex-box mr10 mb0">
          <el-button
            v-for="(item, index) in btnGroup"
            :key="index + 'btnGroup'"
            class="btn group-btn"
            :class="{ activeGroup: type === item.status }"
            round
            @click="changeType(item)"
          >
            <span>{{ item.name }}</span>
          </el-button>
        </div>
      </template></homeHeader
    >
    <!-- <radioGroupBtn
      class="pd0 radioGroupBtn"
      v-model:btnDefault="btnDefault"
      @change-btn="changeBtn"
      :radioGroupList="radioGroupList"
    >
    </radioGroupBtn> -->
    <!-- <div class="mt20 commissionBox" v-if="type === 101 || type === 102"> -->
    <div v-if="list.length > 0" class="mt9">
      <div v-for="(item, index) in list" :key="index" @click="toJump(item)" class="line flex-box flex-between flex-ver-v mb6">
        <div class="flex-box flex-ver-v max-w65Per flex-ver-h-left">
          <div class="title text-ellipsis">{{ item.title }}</div>
        </div>
        <div class="max-w35Per flex-ver-h-right flx-align-center text-ellipsis">
          <div class="flex-box" v-if="item.promoterName">
            <div class="color-666 font12 name">{{ item.promoterName }}</div>
          </div>
          <div class="flex-box flex-ver-h-right flex-ver-v flex1 overhidden">
            <div class="color-999 font12 time">{{ parseTime(item.createTime, "{y}-{m}-{d} {h}:{i}") }}</div>
          </div>
        </div>
      </div>
    </div>
    <el-empty
      v-else
      class="no-padding flex-box flex-ver"
      style="flex: 1"
      image="https://test-bucket.zhihanyun.com/portal/1712655134386_noCommission.png"
      description="暂无待办"
      :image-size="160"
    />
    <!-- </div> -->
  </div>
</template>

<script setup lang="ts">
// import radioGroupBtn from "@/components/radioButton/index.vue";
// import noData from "@/components/noData/index.vue";
// import { useI18n } from "vue-i18n";
// const { t } = useI18n();
import { useRouter } from "vue-router";
import { parseTime } from "@/utils";
import homeHeader from "@/views/companyPortal/home/components/header.vue";
import { toDoList } from "@/api/LayoutClassic/workbench/cooperate/index";
import { jumpUrl } from "@/api/message/index";
const router = useRouter();
const evenMore = () => {
  router.push("/workbench/agencyCenter");
};
// const btnDefault = ref("待办");
// const radioGroupList = reactive([{ label: "待办" }, { label: "已办" }]);
const type = ref(101);
// const defaultShowTab = computed(() => {
//   return { [btnDefault.value]: true };
// });
const btnGroup = ref([
  { name: "待办", status: 101 },
  { name: "已办", status: 102 }
]);
const toJump = (item: any) => {
  // console.log(item.status);
  // if (item.status === 101) {
  jumpUrl({ dataId: item.toDoId, type: 102 }).then((res: any) => {
    window.open(res.data.url, "_blank");
  });
  // }
};
interface listAgency {
  imageUrl: string;
  title: string;
  promoterName: string;
  createTime: string;
}
const list = ref<listAgency[]>([]);
const changeType = (row: any) => {
  type.value = row.status;
  nextTick(() => {
    getNumberSize();
  });
};
const getToDoList = (size: number) => {
  let params = {
    page: 1,
    size: size,
    status: type.value
  };
  toDoList(params).then((res: any) => {
    res.data.array?.map((v: any) => {
      v.imageUrl = new URL("@/assets/workbench/commission/center1.png", import.meta.url).href;
    });
    list.value = res.data.array;
  });
};
const commissionRef = ref();
const getNumberSize = () => {
  let size = Math.round((commissionRef.value?.clientHeight - 64) / 40);
  getToDoList(size || 15);
};

// 0819 首页代办5秒刷新一次
let timer: any = null;
const startTimer = () => {
  timer = setInterval(() => {
    getNumberSize();
  }, 5000);
};

const stopTimer = () => {
  if (timer) {
    clearInterval(timer);
    timer = null;
  }
};
onMounted(() => {
  getNumberSize();
  startTimer();
});
onUnmounted(() => {
  stopTimer();
});
</script>

<style scoped lang="scss">
.font12 {
  font-size: 12px;
}

.pad0 {
  padding: 0px;
}

.commission {
  width: 100%;
  height: 100%;
  background: #fff;
  border-radius: 6px;
  padding: 14px 20px 10px 20px;
  overflow: hidden;
  position: relative;
  ::-webkit-scrollbar {
    width: 100%;
    cursor: pointer;
    height: 5px;
  }
  .fileType {
    align-items: center;
    flex: 1;
    height: 31px;
    overflow: scroll;
    .activeGroup {
      background: #004a9a;
      border: 1px solid #004a9a;
      span {
        color: #ffffff;
        line-height: 14px;
        text-align: center;
        font-style: normal;
        font-family: PingFangSC, PingFang SC;
        font-weight: 400;
        font-size: 14px;
      }
    }

    .btn {
      max-width: 60px;
      height: 26px;
    }
    .group-btn {
      font-family: PingFangSC, PingFang SC;
      font-weight: 400;
      font-size: 14px;
      color: #333333;
      line-height: 14px;
      text-align: center;
      font-style: normal;
      &:hover {
        background: #2364c2;
        border: 1px solid #2364c2;
        span {
          font-family: PingFangSC, PingFang SC;
          font-weight: 400;
          font-size: 14px;
          color: #ffffff;
          line-height: 14px;
          text-align: center;
          font-style: normal;
        }
      }
    }
  }
  :deep(.home_main_header) {
    padding-left: 0;
    padding-right: 0;
  }
  // :deep(.home_main_headline) {
  //   padding-left: 4px;
  //   margin-top: 2px;
  // }
  // :deep(.home_main_headline)::before {
  //   content: "待办";
  //   color: #004a9a;
  // }
  .radioGroupBtn {
    position: absolute;
    left: 100px;
    top: 0;
  }

  .commissionBox {
    padding-bottom: 10px;
    overflow: hidden;
  }

  .pd0 {
    padding: 0px;
    margin-top: 8px;
    height: 26px;
  }

  .line {
    border-radius: 6px;
    width: 100%;
    height: 34px;
    background: #f8f8f8;
    border-radius: 4px;
    padding: 10px 16px;

    .title {
      font-weight: 500;
      color: #333333;
      line-height: 14px;
      font-size: 14px;
      font-family: PingFangSC-Medium, PingFang SC;
    }

    .time {
      text-align: right;
      overflow: hidden;
      text-overflow: ellipsis;
      white-space: nowrap;
      width: 104px;
    }

    .name {
      overflow: hidden;
      text-overflow: ellipsis;
      white-space: nowrap;
      max-width: 60px;
      min-width: 45px;
      text-align: center;
    }
  }

  .line:hover {
    background: #edf3f9;
    cursor: pointer;
  }
  .max-w65Per {
    width: 65%;
  }
  .max-w35Per {
    max-width: 35%;
  }
}
</style>
