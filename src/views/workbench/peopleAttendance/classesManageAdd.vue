<template>
  <div class="groupManageAdd">
    <breadcrumb
      class="ml20"
      :value="classesManageAdd"
      :breadcrumbList="breadcrumbList"
      :breadcrumbTitle="breadcrumbTitle"
      @tab-back="tabBack"
    ></breadcrumb>
    <t-layout-page class="w70 mt20">
      <t-layout-page-item>
        <t-form ref="TFormDemo" v-model="formOpts.ref" :formOpts="formOpts" :width-size="1">
          <template #checkInTimeList>
            <div class="times-con">
              <div class="font font14 color-333">一天{{ formOpts.formData.checkInTimeList.length * 2 }}次考勤</div>
              <div class="flex-box flex-between mb20" v-for="(item, index) in formOpts.formData.checkInTimeList" :key="index">
                <div>
                  <div class="flex-box flex-ver-v">
                    <div>
                      <div class="points bg357"></div>
                    </div>
                    <div class="w80px ml5 color-666">上班时间</div>
                    <el-time-picker
                      style="width: 230px"
                      value-format="HH:mm"
                      v-model="item.signInTime"
                      format="HH:mm"
                      placeholder="选择时间"
                    />
                  </div>
                  <div class="flex-box flex-ver-v mt10">
                    <div>
                      <div class="points"></div>
                    </div>
                    <div class="w80px ml5 color-666">下班时间</div>
                    <el-time-picker
                      style="width: 230px"
                      value-format="HH:mm"
                      v-model="item.signOutTime"
                      format="HH:mm"
                      placeholder="选择时间"
                    />
                  </div>
                </div>
                <div>
                  <div class="add" v-if="formOpts.formData.checkInTimeList.length === 1" @click="add">添加</div>
                  <div
                    class="add del mt15"
                    v-if="index === formOpts.formData.checkInTimeList.length - 1 && index > 0"
                    @click="del(index)"
                  >
                    删除
                  </div>
                </div>
              </div>
              <div>
                <span class="font font14 color-333">休息时间</span> <el-switch class="ml20" v-model="formOpts.formData.setRest" />
              </div>
              <div class="flex-box flex-ver-v mt10">
                <div class="w80px ml5 color-666">休息开始</div>
                <el-time-picker
                  style="width: 230px"
                  v-model="formOpts.formData.resetStartTime"
                  :disabled="!formOpts.formData.setRest"
                  format="HH:mm"
                  value-format="HH:mm"
                  placeholder="选择时间"
                />
              </div>
              <div class="flex-box flex-ver-v mt10">
                <div class="w80px ml5 color-666">休息结束</div>
                <el-time-picker
                  style="width: 230px"
                  v-model="formOpts.formData.resetEndTime"
                  :disabled="!formOpts.formData.setRest"
                  format="HH:mm"
                  value-format="HH:mm"
                  placeholder="选择时间"
                />
              </div>
            </div>
          </template>
        </t-form>
      </t-layout-page-item>
    </t-layout-page>
  </div>
</template>
<script setup lang="ts">
const { proxy } = getCurrentInstance() as any;
const $ElMessage = proxy.$ElMessage;
import { reactive, ref } from "vue";
import { deepClone } from "@/utils";
import { attendanceShiftAdd, attendanceShiftInfo, attendanceShiftEdit } from "@/api/workbench/peopleAttendance";
import { useRouter, useRoute } from "vue-router";
import { useTabsStore } from "@/store/modules/tabs";

const router = useRouter();
const route = useRoute();
const routePath = ref();
routePath.value = route.path.split("/");
import breadcrumb from "@/components/breadcrumb/index.vue";
const tabsStore = useTabsStore();
const breadcrumbTitle = ref("返回");
const classesManageAdd = ref();
const breadcrumbList = reactive([
  { name: "", path: `/${routePath.value[1]}/peopleAttendance` },
  { name: "新增班次", path: "" }
]);
const tabBack = () => {
  let value = breadcrumbValue();
  tabsStore.setSystemState("peopleAttendanceValue", value);
  router.push(`/${routePath.value[1]}/peopleAttendance`);
};

const attendanceShiftId = ref();
attendanceShiftId.value = route.query.attendanceShiftId;
const add = () => {
  formOpts.formData.checkInTimeList.push({
    signInTime: "",
    signOutTime: ""
  });
};
const del = (index: number) => {
  formOpts.formData.checkInTimeList.splice(index, 1);
};

const saveSubmit = () => {
  let params = deepClone(formOpts.formData);
  if (params.name === "") {
    $ElMessage.error({ message: "请输入班次名称" });
    return;
  }
  const newtime = ref(false);
  params.checkInTimeList.map((v: any) => {
    if (v.signInTime === "" || v.signOutTime === "") {
      newtime.value = true;
    }
  });
  if (newtime.value) {
    $ElMessage.error({ message: "请选择时间" });
    return;
  }
  // console.log(params);
  if (attendanceShiftId.value) {
    attendanceShiftEdit(params).then((res: any) => {
      if (res.code === 20000) {
        $ElMessage.success({ message: "班次编辑成功" });
        tabBack();
      }
    });
  } else {
    attendanceShiftAdd(params).then((res: any) => {
      if (res.code === 20000) {
        $ElMessage.success({ message: "班次新增成功" });
        tabBack();
      }
    });
  }
};
const formOpts: any = reactive({
  ref: null,
  formData: {
    name: "",
    checkInTimeList: [{ signInTime: "", signOutTime: "" }],
    resetStartTime: "",
    resetEndTime: "",
    setRest: false
  },
  fieldList: [
    { label: "班次名称", value: "name", comp: "el-input", bind: { maxlength: 30 } },
    { label: "考勤时间", value: "checkInTimeList", slotName: "checkInTimeList" }
  ],
  operatorList: [{ label: "提交", type: "primary", size: "large", fun: saveSubmit }]
});

const getattendanceShiftInfo = () => {
  attendanceShiftInfo({ attendanceShiftId: attendanceShiftId.value }).then((res: any) => {
    if (res.code === 20000) {
      formOpts.formData = res.data;
      formOpts.formData.setRest = res.data.setRest === 1 ? true : false;
      console.log(res);
    }
  });
};
const breadcrumbValue = () => {
  let value = "";
  if (Number(route.query.type) === 1) {
    value = "attendanceOverview";
    breadcrumbList[0].name = "考勤概览";
  } else if (Number(route.query.type) === 2) {
    breadcrumbList[0].name = "班次管理";
    value = "classesManage";
  }
  classesManageAdd.value = value;
  return value;
};
onMounted(() => {
  if (attendanceShiftId.value) getattendanceShiftInfo();
  breadcrumbValue();
});
</script>

<style scoped lang="scss">
.groupManageAdd {
  width: 100%;
  height: 100%;
  background: #fff;
  border-radius: 6px;
  display: flex;
  flex-direction: column;

  :deep(.t_layout_page) {
    flex: 1;
  }

  .w70 {
    width: 50%;
  }

  .times-con {
    width: 100%;
    // max-height: 50%;
    background: #f0f2f5;
    border-radius: 6px;
    padding: 16px;

    // overflow-y: auto;
    .font {
      font-family: PingFangSC-Medium, PingFang SC;
      font-weight: 500;
    }

    .add {
      width: 56px;
      height: 30px;
      background: #ffffff;
      border-radius: 15px;
      border: 1px solid $primary-color;
      color: $primary-color;
      text-align: center;
      line-height: 28px;
      cursor: pointer;
    }

    .del {
      border: 1px solid #f23737;
      color: #f23737;
    }

    .points {
      width: 6px;
      height: 6px;
      background: #faa100;
      border-radius: 50%;
    }

    .bg357 {
      background: #357df5;
    }

    .w80px {
      width: 80px;
    }
  }
}
</style>
