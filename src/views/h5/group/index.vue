<template>
  <div class="group">
    <div class="search">
      <!-- <van-cell title="选择时间" is-link @click="showPopup">
        <span v-if="!selectTime" class="search-time">全部</span>
        <span v-else class="search-time">{{ selectTime }}</span>
      </van-cell> -->
      <div class="flex-box flex-between search-time" @click="showPopup">
        <div class="select-time">{{ selectTime }}</div>
        <img src="https://test-bucket.zhihanyun.com/portal/1709190605031_h5GroupDown.png" />
      </div>
      <van-popup v-model:show="show" position="bottom" round>
        <van-date-picker
          v-model="currentDateStrings"
          @confirm="datePickerSubmit"
          @cancel="datePickerCancel"
          title="选择年月"
          :columns-type="columnsType"
        />
      </van-popup>
    </div>
    <div class="group-header">
      <div class="con-header">
        <span>控股集团信息</span>
      </div>
    </div>
    <div class="con" @touchmove="handleTouch">
      <el-watermark :content="config.content" :font="config.font">
        <div class="con-bg">
          <div class="organizes">
            <div
              v-for="(item, index) in organizeList1"
              :key="index"
              :class="index == 0 ? 'organize margin0' : 'organize'"
              @click="toDetail(item)"
            >
              <div>{{ item.organizeName }}</div>
            </div>
          </div>
        </div>
      </el-watermark>
    </div>
    <div class="group-header">
      <div class="con-header">
        <span>建设集团信息</span>
      </div>
    </div>
    <div class="con" @touchmove="handleTouch">
      <el-watermark :content="config.content" :font="config.font">
        <div class="con-bg">
          <div class="organizes">
            <div
              v-for="(item, index) in organizeList2"
              :key="index"
              :class="index == 0 ? 'organize margin0' : 'organize'"
              @click="toDetail(item)"
            >
              <div>{{ item.organizeName }}</div>
            </div>
          </div>
        </div></el-watermark
      >
    </div>
  </div>
</template>
<script setup lang="ts" name="h5GroupInformation">
import { ref } from "vue";
import { h5OrganizeList } from "@/api/H5/group";
import { useRouter } from "vue-router";
const router = useRouter();
import { useUserStore } from "@/store/modules/user";
const userStore = useUserStore();
const { userInfo } = storeToRefs(userStore);

interface organizeListData {
  organizeName: string;
  id: number;
}
const organizeList1 = ref<organizeListData[]>([]);
const organizeList2 = ref<organizeListData[]>([]);
let currentYear = new Date().getFullYear();
let currentMonth = new Date().getMonth() + 1;
const selectTime = ref(`${currentYear}年${currentMonth}月`);
const show = ref(false);
const columnsType: any = ["year", "month"];
const currentDate = ref([new Date().getFullYear(), new Date().getMonth() + 1]);

// 将 number[] 转换为 string[]
const currentDateStrings = currentDate.value.map(num => String(num));
const showPopup = () => {
  show.value = true;
};
const datePickerCancel = () => {
  show.value = false;
};
const handleTouch = (e: any) => {
  e._isScroller = true;
};
const config = reactive({
  content: `${userInfo.value.name} 中天控股`,
  font: {
    fontSize: 16,
    color: "rgba(51, 51, 51, 0.08)",
    fontFamily: "Vedana"
  }
});
const datePickerSubmit = (res: any) => {
  const selectedDate = res.selectedValues.join("-");
  const timeDate = new Date(selectedDate);
  currentYear = timeDate.getFullYear();
  currentMonth = timeDate.getMonth() + 1;
  const formattedDate = `${currentYear}年${currentMonth}月`;
  selectTime.value = formattedDate;
  show.value = false;
};
const getOrganizeList1 = () => {
  h5OrganizeList({ groupInformationIndexOrganizeId: 1 }).then((res: any) => {
    organizeList1.value = res.data.array;
  });
};
const getOrganizeList2 = () => {
  h5OrganizeList({ groupInformationIndexOrganizeId: 2 }).then((res: any) => {
    organizeList2.value = res.data.array;
  });
};
const toDetail = (item: any) => {
  router.push({
    path: "/h5/groupInformation/info",
    query: {
      name: item.organizeName,
      year: currentYear,
      month: currentMonth,
      organizeId: item.organizeId
    }
  });
};
onMounted(() => {
  console.log("getOrganizeList1");
  getOrganizeList1();
  getOrganizeList2();
});
onActivated(() => {
  console.log("onActivated");
});
</script>
<style scoped lang="scss">
.group {
  height: 100vh;
  background: #f2f2f5;
  display: flex;
  flex-direction: column;
  overflow: hidden;
  ::-webkit-scrollbar {
    display: none;
  }
  .search {
    overflow: hidden;
    background: #ffffff;
    .search-time {
      width: 100%;
      height: 90px;
      background: #ffffff;
      padding: 30px 40px;
      .select-time {
        height: 32px;
        font-size: 32px;
        font-weight: 500;
        color: #333333;
        line-height: 32px;
        font-family: PingFangSC, PingFang SC;
        font-style: normal;
      }
      img {
        width: 30px;
        height: 30px;
      }
    }
  }
  .group-header {
    margin-top: 20px;
    padding: 0 20px;
  }
  .con-header {
    width: 100%;
    height: 90px;
    background: #c4cde1;
    border-radius: 12px 12px 0px 0px;
    padding: 0 20px;
    span {
      width: 256px;
      height: 90px;
      font-size: 32px;
      font-family: PingFangSC, PingFang SC;
      font-weight: 500;
      color: #333333;
      line-height: 90px;
      margin-left: 35px;
    }
  }
  .con {
    width: 100%;
    padding: 0 20px 0 20px;
    height: 43%;
    overflow: auto;
    .con-bg {
      width: 100%;
      height: 100%;
      background: #ffffff;
      border-radius: 12px 12px 0px 0px;
      padding: 10px 0;
    }
    .organizes {
      padding: 0 24px 0 24px;
      width: 100%;
      background: #ffffff;
      .organize {
        width: 100%;
        height: 80px;
        background: #f2f2f5;
        border-radius: 8px;
        padding: 0 30px 0 30px;
        margin-top: 20px;
        div {
          height: 80px;
          font-size: 28px;
          font-family: PingFangSC, PingFang SC;
          font-weight: 500;
          color: #333333;
          line-height: 80px;
        }
      }
      .mt24 {
        margin-top: 24px !important;
      }
      .margin0 {
        margin: auto;
      }
    }
  }
  ::-webkit-scrollbar {
    width: 0;
  }
}
</style>
