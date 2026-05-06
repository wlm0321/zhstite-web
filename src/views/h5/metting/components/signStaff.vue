<template>
  <div class="signStaff">
    <van-tabs v-model:active="active" color="#004a9a" title-active-color="#004a9a" @click-tab="onClickTab">
      <van-tab :title="item.title" :name="item.name" v-for="(item, index) in tabList" :key="index + 'staffList'"> </van-tab>
    </van-tabs>
    <div class="content" @touchmove="handleTouch">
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
            <div class="list" v-for="(item, index) in postTable.list" :key="item?.id + index">
              <div class="staffBox flex-box">
                <div class="name flex-box flex-between">
                  <div class="staffName flex-box">{{ item.staffName }}</div>
                  <div class="organizeName flex1">{{ item.organizeName }}</div>
                </div>
                <div class="organizeName-Box flex-box flex-between">
                  <div class="postName">{{ item.postName }}</div>
                </div>
                <div class="time">
                  {{ item.signTime ? parseTime(item.signTime, "{y}-{m}-{d} {h}:{i}") : "" }}
                </div>
              </div>
            </div>
          </van-list>
        </mobileSlippableList>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { reactive, ref } from "vue";
import { useRoute } from "vue-router";
import { meetingSignRecordList } from "@/api/H5/metting";
import { parseTime } from "@/utils";
import mobileSlippableList from "@/components/mobileSlippableList/index.vue";
const route = useRoute();
const active = ref(103);
const tabList = ref([
  { title: "未迟到", name: 103 },
  { title: "迟到", name: 102 },
  { title: "未签到", name: 101 }
]);
const postTable: any = reactive({
  page: 1,
  pageSize: 10,
  totalSize: 1,
  list: [{ staffName: "1" }]
});
const mobileSlippableListRef: any = ref<InstanceType<typeof mobileSlippableList> | null>(null);
const listLoading = ref(false);
const finished = ref(false);
const handleTouch = (e: any) => {
  e._isScroller = true;
};
const onClickTab = () => {
  console.log(active.value);
  postTable.page = 1;
  postTable.pageSize = 10;
  postTable.totalSize = 1;
  postTable.list = [];
  getSignStaffList();
};
const onRefresh = async () => {
  postTable.page = 1;
  await onLoad(postTable.page);
};
const onLoad = (val: number) => {
  setTimeout(() => {
    if (mobileSlippableListRef.value?.loading) {
      // 下拉刷新触发
      postTable.list = [];
      mobileSlippableListRef.value.loading = false;
      getSignStaffList();
      return;
    }
    if (postTable.page * postTable.pageSize < postTable.totalSize && listLoading.value) {
      postTable.page = val ? val : ++postTable.page;
      listLoading.value = true;
      getSignStaffList();
    } else {
      finished.value = true;
    }
  }, 600);
};
const getSignStaffList = async () => {
  finished.value = false;
  if (postTable.page === 1) {
    postTable.list = [];
  }
  let postData = {
    meetingRecordParentId: route.query.meetingRecordParentId,
    meetingSignStatus: active.value,
    size: postTable.pageSize,
    page: postTable.page
  };
  let res = await meetingSignRecordList(postData);
  if (res.code === 20000) {
    if (postTable.page !== 1) {
      postTable.list.push(...res.data.array);
    } else {
      postTable.list = res.data.array;
      if (res.data.totalSize < postTable.pageSize * postTable.page) {
        finished.value = true;
      }
    }
    listLoading.value = false;
    postTable.totalSize = res.data.totalSize;
  }
};
onMounted(() => {
  getSignStaffList();
});
</script>

<style scoped lang="scss">
.signStaff {
  height: 100vh;
  background: #f2f2f5;
  display: flex;
  flex-direction: column;
  overflow: hidden;
  ::-webkit-scrollbar {
    display: none;
  }
  .content {
    display: flex;
    width: 100%;
    background: #fff;
    margin-top: 10px;
    padding: 0px 40px;
    flex: 1;
    overflow: hidden;

    .list {
      overflow: auto;
      border-bottom: 1px solid #e5e5e5;

      .staffBox {
        // min-height: 120px;
        width: 100%;
        overflow: hidden;
        padding: 10px 20px;
        flex-direction: column;
        // align-items: flex-start;
        // justify-content: flex-end;
      }
      .organizeName-Box {
        width: 100%;
        overflow: hidden;
      }

      .name {
        margin-top: 20px;
        width: 100%;
        height: 100%;
        // align-items: center;
        line-height: 32px;
        .staffName {
          margin-right: 20px;
          max-width: calc(40% - 20px);
          display: flex;
          height: 100%;
          align-items: flex-start;
          color: #333333;
          font-size: 32px;
        }
      }
      .organizeName {
        width: 100%;
        display: flex;
        justify-content: flex-end;
        align-items: flex-end;
        color: #666666;
        font-size: 26px;
      }
      .postName {
        width: 100%;
        display: flex;
        justify-content: flex-end;
        align-items: flex-end;
        margin-top: 10px;
        color: #666666;
        font-size: 26px;
      }
      .time {
        width: 100%;
        display: flex;
        justify-content: flex-end;
        align-items: flex-end;
        margin-top: 10px;
        color: #999;
        font-size: 26px;
        line-height: 26px;
      }
    }
    .scrollBox {
      overflow: scroll;
      display: flex;
      flex: 1;
    }
  }
}
</style>
