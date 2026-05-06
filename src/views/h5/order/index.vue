<template>
  <div class="order">
    <van-tabs class="tabs" v-model:active="active" color="#004a9a" title-active-color="#004a9a" @click-tab="onClickTab">
      <van-tab title="未处理"></van-tab>
      <van-tab title="处理中"></van-tab>
      <van-tab title="已完结"></van-tab>
      <van-tab title="已取消"></van-tab>
    </van-tabs>
    <div class="content" v-if="list.length > 0" @touchmove="handleTouch">
      <div class="scrollBox">
        <mobileSlippableList
          ref="mobileSlippableListRef"
          :backTopType="{ backTop: true, customBack: true }"
          @on-refresh="onRefresh"
          id="scrollBoxRef"
        >
          <van-list
            :offset="50"
            :immediate-check="false"
            v-model:loading="listLoading"
            :finished="finished"
            finished-text="没有更多了"
            @load="onLoad"
          >
            <div class="list" v-for="item in list" :key="item.workOrderId" @click="toDetail(item)">
              <div class="list-item flex-box flex-ver-v">
                <div class="list-tit">工单号</div>
                <span class="list-con">{{ item.workOrderNumber }}</span>
              </div>
              <div class="list-item flex-box flex-ver-v">
                <div class="list-tit">问题类型</div>
                <span class="list-con">{{ item.QuestionTypeIntro }}</span>
              </div>
              <div class="list-item flex-box flex-ver-v">
                <div class="list-tit">问题描述</div>
                <span class="list-con flex1">{{ item.description }}</span>
              </div>
              <div class="list-item flex-box flex-ver-v">
                <div class="list-tit">提交时间</div>
                <span class="list-time">{{ parseTime(item.submitTime, "{y}-{m}-{d} {h}:{i}") }}</span>
              </div>
              <div
                v-if="workOrderStatus === 101 || workOrderStatus === 102"
                class="del-box flex-box flex-ver"
                @click.stop="cancelDialog(item)"
              >
                <span>取消工单</span>
              </div>
              <div
                v-if="workOrderStatus === 103 || workOrderStatus === 104"
                class="del-box flex-box flex-ver"
                @click.stop="delDialog(item)"
              >
                <span>删除工单</span>
              </div>
            </div>
          </van-list>
        </mobileSlippableList>
      </div>
    </div>
    <van-empty v-else class="h100p" description="暂无数据" />
    <div class="add-box flex-box flex-ver" @click="addOrder">
      <span>提工单</span>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref } from "vue";
import { parseTime } from "@/utils";
import { useRouter } from "vue-router";
import { h5WorkOrderList, h5WorkOrderCancel, h5WorkOrderDel } from "@/api/H5/order";
import mobileSlippableList from "@/components/mobileSlippableList/index.vue";
import { showConfirmDialog, showToast } from "vant";

const mobileSlippableListRef: any = ref<InstanceType<typeof mobileSlippableList> | null>(null);

const page = ref(1);
const pageSize = ref(10);
const totalSize = ref(1);
const listLoading = ref(false);
const finished = ref(false);
const router = useRouter();

const workOrderStatus = ref(101);
const onLoad = (val: number) => {
  console.log("onLoad", val);
  setTimeout(() => {
    if (mobileSlippableListRef.value?.loading) {
      // 下拉刷新触发
      list.value = [];
      mobileSlippableListRef.value.loading = false;
      getList();
      return;
    }
    if (page.value * pageSize.value < totalSize.value && listLoading.value) {
      page.value = val ? val : ++page.value;
      listLoading.value = true;
      getList();
    } else {
      finished.value = true;
    }
  }, 600);
};
const list: any = ref([]);
const active = ref(101);
const toDetail = (item: any) => {
  router.push({
    path: "/h5/order/orderInfo",
    query: {
      workOrderId: item.workOrderId
    }
  });
};
const addOrder = () => {
  router.push({
    path: "/h5/order/orderAdd",
    query: {}
  });
};

const onClickTab = (res: any) => {
  page.value = 1;
  pageSize.value = 10;
  totalSize.value = 1;
  list.value = [];
  switch (res.title) {
    case "未处理":
      workOrderStatus.value = 101;
      break;
    case "处理中":
      workOrderStatus.value = 102;
      break;
    case "已完结":
      workOrderStatus.value = 103;
      break;
    case "已取消":
      workOrderStatus.value = 104;
      break;
    default:
      break;
  }
  getList();
};
const cancelDialog = (item: any) => {
  showConfirmDialog({
    title: "确定取消工单？",
    message: "取消工单后，工单将不再进行处理。",
    confirmButtonColor: "#004A9A"
  })
    .then(async () => {
      // 确认
      if (item.workOrderId) {
        let params = {
          workOrderId: item.workOrderId
        };
        let res = await h5WorkOrderCancel(params);
        if (res.code === 20000) {
          showToast("取消成功");
          getList();
        }
      }
    })
    .catch(() => {
      // 取消
    });
};
const delDialog = (item: any) => {
  showConfirmDialog({
    title: "确定删除工单？",
    message: "删除工单后，工单将从系统中删除。",
    confirmButtonColor: "#004A9A"
  })
    .then(async () => {
      // 确认
      if (item.workOrderId) {
        let params = {
          workOrderId: item.workOrderId
        };
        let res = await h5WorkOrderDel(params);
        if (res.code === 20000) {
          showToast("删除成功");
          getList();
        }
      }
    })

    .catch(() => {
      // 取消
    });
};
const getList = async () => {
  finished.value = false;
  if (page.value === 1) {
    list.value = [];
  }
  let params = {
    workOrderStatus: workOrderStatus.value,
    size: pageSize.value,
    page: page.value
  };
  let res = await h5WorkOrderList(params);
  if (res.code === 20000) {
    if (page.value !== 1) {
      list.value.push(...res.data.array);
    } else {
      list.value = res.data.array;
      if (res.data.totalSize < pageSize.value) {
        finished.value = true;
      }
    }
    listLoading.value = false;
    totalSize.value = res.data.totalSize;
  }
};
const handleTouch = (e: any) => {
  e._isScroller = true;
};
const onRefresh = async () => {
  page.value = 1;
  await onLoad(page.value);
};
onMounted(() => {
  getList();
});
</script>

<style scoped lang="scss">
.order {
  height: 100vh;
  background: #f2f2f5;
  display: flex;
  flex-direction: column;
  overflow: hidden;

  ::-webkit-scrollbar {
    display: none;
  }

  .tabs {
    font-size: 32px;
    color: #333;
  }
  .tabs-active {
    color: $primary-color !important;
  }

  .font {
    font-family: PingFangSC-Medium, PingFang SC;
    font-weight: 500;
  }

  .content {
    overflow: hidden;
    display: flex;
    width: 100%;
    padding: 20px;
    flex: 1;

    .list {
      overflow: auto;
      padding: 30px;
      margin-top: 20px;
      width: 100%;
      background: #fff;
      border-radius: 20px;
      .del-box {
        position: relative;
        left: calc(100% - 140px);
        margin-top: 20px;
        border-radius: 6px;
        width: 140px;
        height: 50px;
        background: $primary-default-color;
        span {
          height: 28px;
          font-family: PingFangSC, PingFang SC;
          font-weight: 400;
          font-size: 28px;
          color: #fff;
          line-height: 28px;
        }
      }
      .list-item {
        margin-top: 26px;
      }
      .list-item:first-child {
        margin-top: 0;
      }
      .list-tit {
        width: 150px;
        height: 28px;
        font-family: PingFangSC, PingFang SC;
        font-weight: 400;
        font-size: 28px;
        color: #999999;
        line-height: 28px;
        text-align: left;
        font-style: normal;
      }
      .list-con {
        display: -webkit-box;
        overflow: hidden;
        -webkit-box-orient: vertical;
        -webkit-line-clamp: 2;
        font-family: PingFangSC, PingFang SC;
        font-weight: 400;
        font-size: 28px;
        color: #333333;
        line-height: 36px;
        text-align: left;
        font-style: normal;
      }
      .list-time {
        white-space: nowrap;
        height: 28px;
        font-family: PingFangSC, PingFang SC;
        font-weight: 400;
        font-size: 28px;
        color: #999999;
        line-height: 28px;
        text-align: left;
        font-style: normal;
      }
    }
    .list:first-child {
      margin-top: 0px;
    }
  }

  .scrollBox {
    overflow: scroll;
    display: flex;
    flex: 1;
  }
  .add-box {
    z-index: 2;
    position: fixed;
    bottom: 20px;
    width: 590px;
    height: 106px;
    background: $primary-default-color;
    border-radius: 100px;
    left: 0;
    right: 0;
    margin: 0 auto;
    span {
      height: 50px;
      font-family: PingFangSC, PingFang SC;
      font-weight: 500;
      font-size: 36px;
      color: #ffffff;
      line-height: 50px;
      text-align: center;
      font-style: normal;
    }
  }
}
:deep(.van-back-top.van-back-top--active.cu) {
  position: absolute;
  bottom: 146px;
}

:deep(.van-tab__text--ellipsis) {
  height: 32px;
  font-family: PingFangSC, PingFang SC;
  font-weight: 400;
  font-size: 32px;
  line-height: 32px;
  text-align: center;
  font-style: normal;
}
</style>
