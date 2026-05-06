<template>
  <div class="classesManage">
    <div class="flex-box flex-between flex-ver-v">
      <div class="font16 color-333 font">班次管理</div>
      <el-button type="primary" round v-if="stringOperator('033819')" @click="toClassesAdd">新增班次</el-button>
    </div>
    <t-layout-page class="flex-table">
      <t-layout-page-item>
        <t-table
          :table="post.table"
          @size-change="handlesSizeChange"
          @page-change="handlesCurrentChange"
          :columns="post.table.columns"
        >
          <template #checkInTimes="{ scope }">
            <div v-for="(item, index) in JSON.parse(scope.row.checkInTimes)" :key="index">
              {{ item.signInTime }} - {{ item.signOutTime }}
            </div>
          </template>
        </t-table>
      </t-layout-page-item>
    </t-layout-page>
    <dialogCom v-bind="DialogProps" ref="delRef" @submit="delClasses">
      <div class="font16 color-333 flx-center">是否删除该班次</div>
    </dialogCom>
  </div>
</template>
<script setup lang="ts">
import { reactive } from "vue";
import { stringOperator, limitsOperator } from "@/utils";
import { cloneDeep } from "lodash";
import dialogCom from "@/components/dialog/index.vue";
const { proxy } = getCurrentInstance() as any;
const $ElMessage = proxy.$ElMessage;
import { attendanceShiftList, attendanceShiftDelete } from "@/api/workbench/peopleAttendance";
import { useRouter, useRoute } from "vue-router";
const router = useRouter();
const route = useRoute();
const routePath = ref();
routePath.value = route.path.split("/");
const delRef = ref<InstanceType<typeof dialogCom> | null>(null);
const DialogProps = { title: "提示", footer: true, width: "380px", height: "199px", top: "20vh" };
// import { parseTime } from "@/utils";
const toClassesAdd = () => {
  router.push({
    path: `/${routePath.value[1]}/peopleAttendance/classesManageAdd`,
    query: {
      type: 2
    }
  });
};
const handlesSizeChange = (val: number) => {
  post.table.pageSize = val;
  getattendanceShiftList();
};
const handlesCurrentChange = (val: number) => {
  post.table.currentPage = val;
  getattendanceShiftList();
};
const editClasses = (row: any) => {
  router.push({
    path: `/${routePath.value[1]}/peopleAttendance/classesManageAdd`,
    query: {
      type: 2,
      attendanceShiftId: row.attendanceShiftId
    }
  });
};
const attendanceShiftId = ref();
const delDialog = (row: any) => {
  delRef.value?.openDialog();
  attendanceShiftId.value = row.attendanceShiftId;
};
const delClasses = () => {
  attendanceShiftDelete({ attendanceShiftId: attendanceShiftId.value }).then((res: any) => {
    if (res.code === 20000) {
      $ElMessage.success({ message: "删除成功" });
      delRef.value!.dialogVisible = false;
      getattendanceShiftList();
    }
  });
};
let operator = [
  {
    text: "编辑",
    fun: editClasses,
    code: "452559"
  },
  {
    text: "删除",
    type: "danger",
    fun: delDialog,
    code: "255188"
  }
];
const post = reactive({
  table: {
    total: 0,
    currentPage: 1,
    pageSize: 10,
    data: [],
    // 表头数据
    columns: [
      { prop: "name", label: "班次名称" },
      { prop: "checkInTimes", label: "考勤时间", width: "300px", slotName: "checkInTimes" }
    ],
    // 操作
    operator: [],
    operatorConfig: {
      label: "操作"
    }
  }
});
const getattendanceShiftList = () => {
  let params = {
    page: post.table.currentPage,
    size: post.table.pageSize
  };
  attendanceShiftList(params).then((res: any) => {
    post.table.data = res.data.array;
    post.table.total = res.data.totalSize;
    post.table.operator = limitsOperator(cloneDeep(operator));
  });
};
getattendanceShiftList();
</script>

<style scoped lang="scss">
.classesManage {
  width: 100%;
  height: 100%;
  background: #fff;
  padding: 20px;
  border-radius: 6px;
  display: flex;
  flex-direction: column;
  .font {
    font-family: PingFangSC-Medium, PingFang SC;
    font-weight: 500;
  }
}
:deep(.el-table .cell) {
  margin-left: -12px;
}
</style>
