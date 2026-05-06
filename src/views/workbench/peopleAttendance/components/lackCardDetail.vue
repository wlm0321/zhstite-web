<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2024-01-16 15:28:56
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-01-16 17:06:52
 * @Description: 
 * @FilePath: \ztportal-web\src\views\workbench\peopleAttendance\components\lackCardDetail.vue
 * 
-->
<template>
  <div class="lackCardDetail">
    <dialogCom
      v-bind="DialogProps"
      ref="lackCardDetailDialog"
      :width="'600px'"
      :top="'15vh'"
      :customClass="'lackCardDetailDialog'"
    >
      <div class="detailInfoBox flex-box flex-direction-c">
        <!-- detailInfo message -->
        <div class="message flex-box flex-direction-c mb10">
          <div class="flx-just-start mb10">
            <div class="staffName mr10">{{ lackCardRowInfo?.staffName }}</div>
            <div class="organizeName">{{ lackCardRowInfo?.organizeName }}</div>
          </div>
          <div class="flx-just-start groupBox">
            <div class="attendanceGroupName mr20 flx-just-start">
              <div class="group_wid mr10">考勤组：</div>
              {{ lackCardRowInfo?.attendanceGroupName }}
            </div>
            <div class="checkInTimes flex-box">
              班次：
              <div v-for="(cheI, cheJ) in lackCardRowInfo?.checkInTimeList" :key="cheJ + 'checkInTimeList'" class="mr8">
                {{ cheI.signInTime }} - {{ cheI.signOutTime }}
              </div>
            </div>
          </div>
        </div>
        <!-- table -->
        <t-layout-page>
          <t-layout-page-item>
            <t-table ref="lackCardTableRef" :table="table" :columns="table.columns" row-key="week" :isShowPagination="false">
              <template #shSignTime="{ scope }">
                {{ parseTime(scope.row.shSignTime, "{h}:{i}") }}
              </template>
              <template #realSignTime="{ scope }">
                {{ scope.row.realSignTime ? parseTime(scope.row.realSignTime, "{h}:{i}") : "" }}
              </template>
            </t-table>
          </t-layout-page-item>
        </t-layout-page>
      </div>
    </dialogCom>
  </div>
</template>

<script setup lang="ts">
import dialogCom from "@/components/dialog/index.vue";
import { parseTime } from "@/utils";

interface lackCardDetailType {
  title: string;
  //   failType: null | number;
  lackCardRowInfo: any;
}
// const lackCardRowInfo = ref();
const lackCardDetailDialog = ref();
const props = withDefaults(defineProps<Partial<lackCardDetailType>>(), {
  title: "",
  //   failType: null,
  lackCardRowInfo: () => {}
});
const DialogProps = { title: "", footer: false };
const table = reactive({
  data: [],
  // 表头数据
  columns: [
    { prop: "shSignTime", label: "考勤时间", slotName: "shSignTime" },
    { prop: "realSignTime", label: "打卡时间", slotName: "realSignTime" },
    { prop: "SignStatusIntro", label: "打卡结果", noShowTip: false },
    { prop: "signPlace", label: "打卡地址" }
  ]
});
const openDialog = () => {
  lackCardDetailDialog.value?.openDialog();
};
watch(
  () => props.title,
  (newValue: any) => {
    console.log(props.title, "props.title");
    DialogProps.title = newValue;
  }
);
watch(
  () => props.lackCardRowInfo,
  (newValue: any) => {
    table.data = newValue.attendanceRecords;
  }
);
defineExpose({ openDialog });
</script>

<style scoped lang="scss">
:deep(.detailInfoBox) {
  padding: 10px 20px;
  background: #fff;
  border-radius: 6px;
  .message {
    .staffName {
      color: #000;
      width: 60px;
      font-size: 18px;
    }
    .organizeName {
      color: #333;
    }
    .groupBox {
      color: #666;
      .attendanceGroupName {
        .group_wid {
          width: 60px;
        }
      }
    }
  }
  .t_layout_page .t_layout_page_item {
    padding: 0 !important;
    .el-table__header-wrapper tr th {
      background: var(--el-table-row-hover-bg-color);
    }
  }
}
</style>
