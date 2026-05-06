<template>
  <div class="groupManage">
    <div class="flex-box flex-between flex-ver-v">
      <div class="font16 color-333 font">考勤组管理</div>
      <el-button type="primary" round v-if="stringOperator('567040')" @click="toGroupAdd">新增考勤组</el-button>
    </div>
    <t-layout-page class="flex-table">
      <t-layout-page-item>
        <t-table
          :table="post.table"
          @size-change="handlesSizeChange"
          @page-change="handlesCurrentChange"
          :columns="post.table.columns"
        >
          <template #attendanceTimes="{ scope }">
            <span> {{ scope.row.attendanceTimesList?.toString() ?? "" }}</span>
            <span class="ml10">{{ scope.row.attendanceTimesName }}</span>
          </template>
        </t-table>
      </t-layout-page-item>
    </t-layout-page>
    <dialogCom v-bind="DialogProps" ref="delRef" @submit="delGroup">
      <div class="font16 color-333 flx-center">是否删除该考勤组</div>
    </dialogCom>
  </div>
</template>
<script setup lang="ts">
import { reactive, ref } from "vue";
import dialogCom from "@/components/dialog/index.vue";
const { proxy } = getCurrentInstance() as any;
const $ElMessage = proxy.$ElMessage;
import { stringOperator, limitsOperator } from "@/utils";
import { cloneDeep } from "lodash";
import { useRouter, useRoute } from "vue-router";
import { attendanceGroupList, attendanceGroupDelete } from "@/api/workbench/peopleAttendance";

const router = useRouter();
const route = useRoute();
const routePath = ref();
routePath.value = route.path.split("/");
const delRef = ref<InstanceType<typeof dialogCom> | null>(null);
const DialogProps = { title: "提示", footer: true, width: "380px", height: "199px", top: "20vh" };
// import { parseTime } from "@/utils";
const toGroupAdd = () => {
  router.push({
    path: `/${routePath.value[1]}/peopleAttendance/groupManageAdd`,
    query: {
      type: 2
    }
  });
};
const handlesSizeChange = (val: number) => {
  post.table.pageSize = val;
  getattendanceGroupList(val);
};
const handlesCurrentChange = (val: number) => {
  post.table.currentPage = val;
  getattendanceGroupList(val);
};
const editGroup = (row: any) => {
  router.push(`/${routePath.value[1]}/peopleAttendance/groupManageAdd?id=${row.attendanceGroupId}&type=2`);
};
const attendanceGroupId = ref();
const delDialog = (row: any) => {
  delRef.value?.openDialog();
  attendanceGroupId.value = row.attendanceGroupId;
};
const delGroup = () => {
  attendanceGroupDelete({ attendanceGroupId: attendanceGroupId.value }).then((res: any) => {
    if (res.code === 20000) {
      $ElMessage.success({ message: "删除成功" });
      delRef.value!.dialogVisible = false;
      getattendanceGroupList(post.table.pageSize);
    }
  });
};
let operator = [
  {
    text: "编辑",
    fun: editGroup,
    code: "646702"
  },
  {
    text: "删除",
    fun: delDialog,
    type: "danger",
    code: "492365"
  }
];
const post = reactive({
  table: {
    total: 0,
    currentPage: 1,
    pageSize: 20,
    data: [],
    firstColumn: { type: "index", fixed: true },
    // 表头数据
    columns: [
      { prop: "name", label: "名称", width: 260 },
      { prop: "attendanceTimes", label: "考勤时间", slotName: "attendanceTimes" }
    ],
    // 操作
    operator: [],
    operatorConfig: {
      label: "操作",
      width: 150
    }
  }
});
const getattendanceGroupList = (size: number) => {
  let params = {
    page: post.table.currentPage,
    size: size
  };
  attendanceGroupList(params, { noLoading: size === 1 ? false : true }).then((res: any) => {
    if (res.code === 20000) {
      post.table.total = res.data.totalSize;
      post.table.operator = limitsOperator(cloneDeep(operator));
      res.data.array.map((v: any) => {
        let times = JSON.parse(v.attendanceTimes[0].attendanceShift?.checkInTimes);
        v.attendanceTimesList = [];
        v.attendanceTimesName = `${v.attendanceTimes[0].attendanceShift.name}: `;
        times.map((vv: any) => {
          v.attendanceTimesName = v.attendanceTimesName + `${vv.signInTime}~${vv.signOutTime} `;
        });
        v.attendanceTimes.map((vv: any) => {
          if (vv.setAttendance === 1) {
            switch (vv.week) {
              case 1:
                v.attendanceTimesList.push("周一");
                break;
              case 2:
                v.attendanceTimesList.push("周二");
                break;
              case 3:
                v.attendanceTimesList.push("周三");
                break;
              case 4:
                v.attendanceTimesList.push("周四");
                break;
              case 5:
                v.attendanceTimesList.push("周五");
                break;
              case 6:
                v.attendanceTimesList.push("周六");
                break;
              case 7:
                v.attendanceTimesList.push("周日");
                break;
            }
          }
        });
      });
      if (size === 1) {
        setTimeout(() => {
          getattendanceGroupList(10000);
        });
      }
      post.table.data = res.data.array;
    }
  });
};
onMounted(() => {
  getattendanceGroupList(1);
});
</script>

<style scoped lang="scss">
.groupManage {
  width: 100%;
  height: 100%;
  padding: 20px;
  background: #fff;
  border-radius: 6px;
  display: flex;
  flex-direction: column;
  :deep(.t_layout_page) {
    flex: 1;
  }
  .font {
    font-family: PingFangSC-Medium, PingFang SC;
    font-weight: 500;
  }
}
</style>
