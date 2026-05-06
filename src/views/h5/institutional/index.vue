<template>
  <div class="h5-institutional">
    <div ref="scrollBoxRef" class="content" @touchmove="handleTouch">
      <mobileSlippableList
        ref="mobileSlippableListRef"
        :backTopType="{ backTop: true, customBack: true }"
        @on-refresh="onRefresh"
        id="scrollBoxRef"
      >
        <div class="typePicker flex-box flex-ver">
          <div class="trendsHead-time flex-box flex-ver" @click="changeShowType">
            <svgIcon v-if="showType == 101" icon-class="icon-shitu1" class="img"></svgIcon>
            <svgIcon v-else icon-class="icon-shitu2" class="img"></svgIcon>
          </div>
        </div>
        <van-list
          :offset="0"
          :immediate-check="false"
          v-model:loading="listLoading"
          :finished="finished"
          finished-text="没有更多了"
          @load="onLoad"
        >
          <div class="conList flex-box flex1 flex-direction-c">
            <div v-for="item in fileList.value" :key="item" class="con-item">
              <span class="con-tit">{{ item.shortName }}</span>
              <div v-if="showType == 101" class="fileBox flex-box flex-wrap">
                <div v-for="item2 in item.managementSystemCatalogs" :key="item2" class="file-item-type1" @click="toFile(item2)">
                  <img src="@/assets/H5/institutional/file.png" />
                  <div class="file-name">{{ item2.name }}</div>
                </div>
              </div>
              <div v-else class="fileBox flex-box flex-wrap">
                <div
                  v-for="item2 in item.managementSystemCatalogs"
                  :key="item2"
                  class="file-item-type2 flex-box flex-ver-v"
                  @click="toFile(item2)"
                >
                  <img src="@/assets/H5/institutional/file.png" />
                  <div class="file-name">{{ item2.name }}</div>
                </div>
              </div>
            </div>
          </div>
        </van-list>
      </mobileSlippableList>
    </div>
  </div>
</template>

<script setup lang="ts">
import { useRouter } from "vue-router";
import { h5ManagementSystemHomePage } from "@/api/H5/institutional";
import mobileSlippableList from "@/components/mobileSlippableList/index.vue";
import { useUserStore } from "@/store/modules/user";
const userStore = useUserStore();

const handleTouch = (e: any) => {
  e._isScroller = true;
};
const router = useRouter();
const listLoading = ref(false);
const finished = ref(false);

const { showType } = storeToRefs(userStore);
const changeShowType = () => {
  if (showType.value == 101) {
    userStore.setUserState("showType", 102);
  } else {
    userStore.setUserState("showType", 101);
  }
};

const onLoad = (val: number) => {
  setTimeout(() => {
    console.log(mobileSlippableListRef.value?.loading);
    if (mobileSlippableListRef.value?.loading) {
      // 下拉刷新触发
      fileList.value = [];
      getHomepage();
      mobileSlippableListRef.value.loading = false;
    }
    if (page.value * pageSize.value < totalSize.value && !listLoading.value) {
      page.value = val ? val : ++page.value;
      listLoading.value = true;
      getHomepage();
    } else {
      finished.value = true;
    }
  }, 600);
};
const toFile = (a: any) => {
  router.push({
    path: "/h5/institutional/file",
    query: { managementSystemCatalogId: a.managementSystemCatalogId, name: a.name, organizeId: a.organizeId }
  });
};
const fileList: any = reactive([]);
const mobileSlippableListRef = ref<InstanceType<typeof mobileSlippableList> | null>(null);
const page = ref(1);
const pageSize = ref(10);
const totalSize = ref(1);
const getHomepage = async () => {
  finished.value = false;
  h5ManagementSystemHomePage({
    size: pageSize.value,
    page: page.value
  }).then((res: any) => {
    if (page.value !== 1) {
      fileList.value.push(...res.data.array);
    } else {
      fileList.value = res.data.array;
      if (res.data.totalSize < pageSize.value) {
        finished.value = true;
      }
    }
    listLoading.value = false;
    totalSize.value = res.data.totalSize;
  });
  // let res = await h5ManagementSystemHomePage("");
  // fileList.value = res.data.array;
};
const onRefresh = async () => {
  // await getHomepage();
  page.value = 1;
  finished.value = false;
  listLoading.value = true;
  await onLoad(page.value);
  setTimeout(() => {
    mobileSlippableListRef.value?.finshReFresh();
  }, 100);
};
onMounted(() => {
  getHomepage();
});
</script>

<style scoped lang="scss">
.slippableList {
  height: 100%;
}
:deep(.van-row) {
  height: calc(100vh - 20px);
}
.h5-institutional {
  overflow: hidden;
  height: 100vh;
  display: flex;
  flex-direction: column;
  background: #f2f2f5;
  .typePicker {
    position: fixed;
    right: 25px;
    top: 25px;
    z-index: 1;
    width: 70px;
    height: 70px;
    background: #fff;
    box-shadow: 0px 2px 15px 0px rgba(0, 0, 0, 0.08);
    border-radius: 40px;
  }
  .content {
    overflow-y: auto;
    flex: 1;
    padding: 20px;
    padding-bottom: 0;
    :deep(.van-row .van-pull-refresh) {
      width: 100%;
    }
    .conList {
      width: 100%;
      .con-item {
        margin-top: 20px;
        padding: 0 40px;
        padding-top: 30px;
        padding-bottom: 40px;
        width: 100%;
        background: #ffffff;
        border-radius: 20px;
        .con-tit {
          height: 32px;
          font-family: PingFangSC, PingFang SC;
          font-weight: 500;
          font-size: 32px;
          color: #000;
          line-height: 32px;
          text-align: left;
          font-style: normal;
        }
        .fileBox {
          .file-item-type1 {
            margin-top: 30px;
            width: 33.3%;
            text-align: center;
            img {
              height: 140px;
              width: 140px;
            }
            .file-name {
              display: -webkit-box;
              overflow: hidden;
              -webkit-box-orient: vertical;
              -webkit-line-clamp: 2;
              min-height: 30px;
              max-height: 60px;
              width: 100%;
              font-family: PingFangSC, PingFang SC;
              font-weight: 400;
              font-size: 30px;
              color: #333333;
              line-height: 30px;
              font-style: normal;
            }
            .file-num {
              margin-top: 20px;
              height: 28px;
              font-size: 28px;
              font-weight: 400;
              color: #999999;
              line-height: 28px;
            }
          }
          .file-item-type2 {
            margin-top: 10px;
            height: 126px;
            width: 100%;
            img {
              width: 64px;
              height: 64px;
            }
            .file-name {
              max-width: 75%;
              overflow: hidden;
              text-overflow: ellipsis;
              white-space: nowrap;
              margin-left: 16px;
              height: 30px;
              font-family: PingFangSC, PingFang SC;
              font-weight: 400;
              font-size: 30px;
              color: #333333;
              line-height: 30px;
              text-align: left;
              font-style: normal;
            }
          }
        }
      }
      .con-item:first-child {
        margin-top: 0px;
      }
    }
  }
}
</style>
