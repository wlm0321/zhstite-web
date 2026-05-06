<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2024-09-02 10:37:20
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-09-05 15:46:24
 * @Description: 
 * @FilePath: \ztportal-web\src\views\h5\metting\mettingSchedule.vue
 * 
-->
<template>
  <div class="h5_schdule flex-box">
    <schduleWeek
      ref="schduleWeekRef"
      @on-change-day="changeDay"
      :selectDot="selectDot"
      @onchange-week="onchangeWeek"
    ></schduleWeek>
    <!-- search -->
    <div class="schdule_search flex-box">
      <div class="search">
        <form action="/">
          <van-search
            v-model="schedule.form.operatorName"
            placeholder="搜索预约人"
            class="search_input flx-align-center"
            background="#f2f2f5"
            @search="onSearch"
            @cancel="onCancel"
            @blur="onInput"
            @clear="onClear"
          />
        </form>
      </div>
      <div class="organizeId">
        <van-cell
          :title="cellTitle"
          is-link
          arrow-direction="down"
          position="bottom"
          @click="showPopup"
          class="cell_popup flx-align-center"
        />
        <van-popup v-model:show="organizeShow" round position="bottom">
          <van-picker
            :columns="schedule.columns"
            title="选择组织"
            :columns-field-names="{ text: 'shortName', value: 'organizeId' }"
            @cancel="organizeShow = false"
            @confirm="onConfirm"
          />
        </van-popup>
      </div>
    </div>
    <!-- content -->
    <schduleContent
      v-model:form="schedule.form"
      v-model:selectDay="selectDay"
      ref="schduleContentRef"
      @on-change-calendar-dot="onChangeCalendarDot"
    ></schduleContent>
  </div>
</template>

<script setup lang="ts">
import { ref } from "vue";
import schduleWeek from "./components/h5SchduleWeek/index.vue";
import schduleContent from "./components/schduleContent.vue";
import { myScopePortalAndRootOrganizes } from "@/api/workbench/metting";
import moment from "moment";
import { isIosOrAndroid } from "@/utils/is";

const schduleWeekRef = ref();
// day 选中的天
const selectDay = ref(moment(new Date()).startOf("day").format("YYYY-MM-DD"));
// content
const schduleContentRef = ref<InstanceType<typeof schduleContent>>();
const organizeShow = ref(false);
const cellTitle = ref("请选择门户单位");
// search from
const schedule: any = reactive({
  form: {
    roomOrganizeId: "",
    operatorName: "",
    weekStartTime: moment().isoWeekday(1).startOf("day").valueOf(),
    weekEndTime: moment().isoWeekday(7).endOf("day").valueOf()
  },
  columns: []
});
const showPopup = () => {
  organizeShow.value = true;
};
// 我有权限的门户单位列表+集团
const getMyScopePortalAndRootOrganizes = async () => {
  let postData = {
    accessCode: 705694
  };
  let res = await myScopePortalAndRootOrganizes(postData);
  if (res.code === 20000) {
    schedule.columns = res.data.array;
    if (schedule.columns.length > 0) {
      schedule.form.roomOrganizeId = schedule.columns[0].organizeId;
      cellTitle.value = schedule.columns[0].shortName;
    }
    nextTick(() => {
      schduleContentRef.value?.getMeetingRecordSchedule();
    });
  }
};

/**
 * { selectedValues, selectedOptions, selectedIndexes }
 */
const onConfirm = (val: any) => {
  cellTitle.value = val.selectedOptions[0].shortName;
  schedule.form.roomOrganizeId = val.selectedOptions[0].organizeId;
  organizeShow.value = false;
  nextTick(() => {
    schduleContentRef.value?.getMeetingRecordSchedule();
  });
};
const onSearch = () => {
  nextTick(() => {
    schduleContentRef.value?.getMeetingRecordSchedule();
  });
};
const onCancel = () => {
  nextTick(() => {
    schduleContentRef.value?.getMeetingRecordSchedule();
  });
};
const onClear = async () => {
  schduleContentRef.value!.list.page = 1;
  await schduleContentRef.value?.handleScroll();
};
/**
 *
 * @param val date
 */
const changeDay = (val: string) => {
  selectDay.value = val;
};
const onchangeWeek = (val: any) => {
  schedule.form.weekStartTime = val.weekStartTime;
  schedule.form.weekEndTime = val.weekEndTime;
  schduleContentRef.value!.list.page = 1;
  nextTick(() => {
    schduleContentRef.value?.getMeetingRecordSchedule();
  });
};
/**
 * val 有会议的索引
 */
const selectDot = ref([]);
const onChangeCalendarDot = (val: any) => {
  selectDot.value = val;
};
// ios 点完成触发
const onInput = () => {
  let ifIosOrAndroid = isIosOrAndroid();
  // console.log(ifIosOrAndroid, "ifIosOrAndroid");
  if (ifIosOrAndroid === "ios") {
    nextTick(() => {
      schduleContentRef.value?.getMeetingRecordSchedule();
    });
  }
};
onMounted(async () => {
  await getMyScopePortalAndRootOrganizes();
});
</script>

<style scoped lang="scss">
.h5_schdule {
  width: 100%;
  height: 100vh;
  display: flex;
  flex-direction: column;
  overflow: hidden;
  :deep(.schdule_search) {
    height: 140px;
    padding: 30px 20px;
    background: #f2f2f5;
    justify-content: space-between;
    .search,
    .organizeId {
      width: 345px;
      height: 80px;
      overflow: hidden;
    }
    .search_input {
      padding: 0;
      height: 80px;
      border-radius: 40px;
    }
    .cell_popup {
      height: 80px;
      border-radius: 40px;
    }
    .van-search__content {
      background: #fff;
    }
    .organizeList {
      height: 40px;
    }
  }
}
</style>
