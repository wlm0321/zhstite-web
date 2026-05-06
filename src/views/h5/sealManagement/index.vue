<template>
  <div class="h5-myCar">
    <mobileSlippableList ref="mobileSlippableListRef" :backTopType="{ backTop: true, customBack: true }" @on-refresh="onRefresh">
      <div class="myCar-box">
        <div v-if="carUseList.length">
          <div class="myCar-item" v-for="(item, index) in carUseList" :key="index">
            <div class="inImg">
              <div class="oneline flex-box flex-between">
                <!-- <span class="carNumber">{{ item?.applyTime }}</span> -->
                <span class="firstSpan">申请时间：</span>
                <span class="date">{{ parseTime(item?.applyTime, "{y}-{m}-{d} {h}:{i}") }}</span>
              </div>
              <div class="twoline flex-box flex-between">
                <span class="firstSpan">用印单位：</span>
                <span class="secondSpan">{{ item?.organizeId }}</span>
              </div>
              <div class="threeline flex-box flex-between">
                <span class="firstSpan">用印地点：</span>
                <span class="secondSpan">{{ item?.position }}</span>
              </div>
              <div class="fourline mt10 flex-box flex-between">
                <span class="firstSpan">验证码：</span>
                <span class="safeCode">{{ item?.safeCode }}</span>
              </div>
            </div>
          </div>
        </div>
        <van-empty v-else class="h100p" style="margin-top: 50%" description="暂无数据" />
      </div>
    </mobileSlippableList>
  </div>
</template>

<script setup lang="ts">
import { parseTime } from "@/utils";
import { h5SealApplyRecordList } from "@/api/H5/sealManagement";
import mobileSlippableList from "@/components/mobileSlippableList/index.vue";
const mobileSlippableListRef = ref<InstanceType<typeof mobileSlippableList> | null>(null);
const carUseList: any = ref([]);
const getList = async () => {
  let postData = {
    fromTime: null,
    toTime: null
  };
  let res = await h5SealApplyRecordList(postData);
  if (res.code === 20000) {
    carUseList.value = res.data.array;
  }
};
const onRefresh = async () => {
  // await getHomepage();
  setTimeout(() => {
    mobileSlippableListRef.value?.finshReFresh();
  }, 100);
};
onMounted(() => {
  getList();
});
</script>

<style scoped lang="scss">
.h100 {
  height: 100%;
}
.h5-myCar {
  height: 100%;
  display: flex;
  flex-direction: column;
  background: #f2f2f5;
  :deep(.van-row .van-pull-refresh) {
    width: 100%;
  }
  .myCar-box {
    height: 100%;
    padding: 0 20px;
    .myCar-item {
      // padding: 30px 30px 27px 30px;
      margin-top: 20px;
      height: 240px;
      width: 100%;
      background: #fff;
      border-radius: 6px;
      padding: 10px 20px;
      .oneline {
        .carNumber {
          //   height: 32px;
          font-family: PingFangSC, PingFang SC;
          //   font-weight: 500;
          //   font-size: 32px;
          color: #000;
          //   line-height: 32px;
          text-align: left;
          font-style: normal;
        }
        .date {
          height: 26px;
          //   font-size: 26px;
          font-weight: 400;
          color: #333333;
          //   line-height: 26px;
        }
      }
      .twoline,
      .threeline,
      .fourline {
        .firstSpan {
          height: 32px;
          font-size: 26px;
          font-weight: 400;
          color: #999999;
          line-height: 32px;
        }
        .secondSpan {
          height: 26px;
          font-size: 26px;
          font-weight: 400;
          color: #333333;
          line-height: 26px;
        }
      }
      .twoline {
        margin-top: 24px;
      }
      .threeline,
      .fourline {
        margin-top: 18px;
      }
      .safeCode {
        font-size: 32px;
        line-height: 32px;
        font-weight: 600;
      }
    }
  }
}
</style>
