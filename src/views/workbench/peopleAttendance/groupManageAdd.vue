<template>
  <div class="groupManageAdd flex-box flex-direction-c">
    <breadcrumb
      class="ml20"
      :breadcrumbList="breadcrumbList"
      :value="groupManageAddValue"
      :breadcrumbTitle="breadcrumbTitle"
      @tab-back="tabBack"
    ></breadcrumb>
    <t-layout-page class="w70 mt20">
      <t-layout-page-item>
        <t-form ref="TFormDemo" v-model="formOpts.ref" :formOpts="formOpts" :width-size="1">
          <template #needAttendance>
            <div class="color-333">考勤部门</div>
            <el-input
              v-model="formOpts.formData.organizeIdsName"
              @click="changeOrganizationDialog()"
              readonly
              placeholder="请选择部门"
            ></el-input>
            <div class="color-333">考勤员工</div>
            <el-input
              v-model="formOpts.formData.staffIdsName"
              type="textarea"
              :autosize="{ minRows: 1, maxRows: 4 }"
              resize="none"
              class="groupPeople"
              @click="changePersonChargeIdDialog()"
              readonly
              placeholder="请选择联系人"
            ></el-input>
          </template>
          <template #unStaffIds>
            <el-input
              v-model="formOpts.formData.unStaffIdName"
              @click="changeNoCheckPeopleDailog"
              readonly
              placeholder="请选择无需考勤人员"
            ></el-input>
            <!-- <el-select v-model="formOpts.formData.unStaffIds" filterable multiple placeholder="请选择无需考勤人员">
              <el-option
                v-for="item in formOpts.formData.unStaffIdList"
                :key="item.staffId"
                :label="item.name"
                :value="item.staffId"
              />
            </el-select> -->
          </template>
          <template #principalId>
            <el-select v-model="formOpts.formData.principalId" filterable placeholder="请选择考勤组负责人">
              <el-option
                v-for="item in formOpts.formData.principalList"
                :key="item.staffId"
                :label="item.name"
                :value="item.staffId"
              />
            </el-select>
          </template>
          <template #attendanceType>
            <el-select v-model="formOpts.formData.attendanceType" disabled>
              <el-option label="固定上下班时间" :value="101" />
            </el-select>
            <!-- <el-input v-model="formOpts.formData.attendanceType" readonly placeholder="请选择联系人"></el-input> -->
          </template>
          <template #attendanceTimesName>
            <el-input
              v-model="formOpts.formData.attendanceTimesName"
              @click="changeTimeDialog()"
              readonly
              placeholder="请选择考勤时间"
            ></el-input>
          </template>
          <template #fangshi>
            <div class="w100 flex-box flex-between">
              <el-select v-model="formOpts.formData.checkInType" disabled>
                <el-option label="地点打卡" :value="101" />
              </el-select>
              <el-button class="ml10" type="primary" link @click="changeMapDialog">添加打卡地点</el-button>
            </div>
            <!-- mapInfoList -->
            <div v-for="(item, index) in mapInfoList" :key="index" class="w100 flex-box color-999 map-list">
              <div>{{ item.address }}</div>
              <div class="ml20">打卡距离{{ item.distance }}米</div>
              <div>
                <el-button class="ml10" type="primary" link @click="setMap(item, index)">设置</el-button>
                <el-button class="ml10" type="primary" link @click="delMap(index)">删除</el-button>
              </div>
            </div>
          </template>
          <template #replacement>
            <div class="flex-box">
              <el-input v-model="formOpts.formData.replenishNumber" type="number"></el-input>
              <div class="ml10">次</div>
            </div>
          </template>
          <template #field>
            <el-radio-group v-model="formOpts.formData.fieldWork">
              <el-radio :value="1">允许</el-radio>
              <el-radio :value="0">不允许</el-radio>
            </el-radio-group>
          </template>
        </t-form>
      </t-layout-page-item>
    </t-layout-page>
    <!-- 考勤人员 -->
    <personAddDialog
      @staffinfo="staffInfo"
      :code="996450"
      :treeTitle="'选择考勤人员'"
      :personList="personList"
      ref="personAddRef"
    ></personAddDialog>
    <!-- 考勤部门 -->
    <organizationDialog
      :code="996450"
      @organize="organize"
      :defaultChecked="formOpts.formData.organizeIds"
      ref="organizationRef"
    ></organizationDialog>
    <!-- 无需考勤人员 -->
    <noCheckPeople
      ref="noCheckPeopleRef"
      @nocheckinfo="nocheckinfo"
      :unStaffs="formOpts.formData.unStaffIds"
      :unStaffIdList="formOpts.formData.unStaffIdList"
    ></noCheckPeople>
    <!-- 考勤时间 -->
    <attendanceTimeDialog
      ref="attendanceTimeRef"
      :autoSetRest="formOpts.formData.autoSetRest"
      :attendanceTimes="attendanceTimesList"
      @timeinfo="timeinfo"
    ></attendanceTimeDialog>
    <!-- 地图 -->
    <mapDialog
      ref="mapDialogRef"
      :distance="setInfo.info.distance"
      :latLng="setInfo.info.location"
      @mapinfo="mapInfo"
    ></mapDialog>
  </div>
</template>
<script setup lang="ts">
const { proxy } = getCurrentInstance() as any;
const $ElMessage = proxy.$ElMessage;
import { reactive, ref, nextTick } from "vue";
import { useRouter, useRoute } from "vue-router";
import { staffScopList, attendanceGroupAdd, attendanceGroupInfo, attendanceGroupEdit } from "@/api/workbench/peopleAttendance";
const router = useRouter();
const route = useRoute();
const routePath = ref();
routePath.value = route.path.split("/");
import organizationDialog from "@/views/workbench/chairmanDynamic/components/organizationDialog.vue";
import personAddDialog from "@/views/workbench/chairmanDynamic/components/personAddDialog.vue";
import attendanceTimeDialog from "@/views/workbench/peopleAttendance/components/attendanceTimeDialog.vue";
import mapDialog from "@/views/workbench/peopleAttendance/components/mapDialog.vue";
import noCheckPeople from "@/views/workbench/peopleAttendance/components/noCheckPeople.vue";
import breadcrumb from "@/components/breadcrumb/index.vue";
import { deepClone } from "@/utils";
import { useTabsStore } from "@/store/modules/tabs";
const attendanceGroupId = ref();
const tabsStore = useTabsStore();
const breadcrumbTitle = ref("返回");
const groupManageAddValue = ref("organizationFrame"); // 返回 下标标志
const breadcrumbList = reactive([
  { name: "", path: `/${routePath.value[1]}/peopleAttendance` },
  { name: "新增考勤组", path: "" }
]);
const tabBack = () => {
  let value = breadcrumbValue();
  tabsStore.setSystemState("peopleAttendanceValue", value);
  router.push(`/${routePath.value[1]}/peopleAttendance`);
};

const saveGrounp = () => {
  formOpts.ref.validate((valid: any) => {
    if (!valid) return;
    let params = deepClone(formOpts.formData);
    if (mapInfoList.value.length === 0) {
      $ElMessage.error({ message: "请选择打卡地点" });
      return;
    }
    let newPlace: any = [];
    mapInfoList.value.map((v: any) => {
      newPlace.push({
        name: v.address,
        distance: v.distance,
        longitude: v.location.lng,
        latitude: v.location.lat
      });
    });
    params.checkInPlace = JSON.stringify(newPlace);
    params.attendanceShiftId = params.attendanceTimes[0].attendanceShiftId;
    // return;
    if (attendanceGroupId.value) {
      attendanceGroupEdit(params).then((res: any) => {
        if (res.code === 20000) {
          $ElMessage.success({ message: "编辑成功" });
          tabBack();
        }
      });
    } else {
      attendanceGroupAdd(params).then((res: any) => {
        if (res.code === 20000) {
          $ElMessage.success({ message: "新增成功" });
          tabBack();
        }
      });
    }
  });
};

const formOpts: any = reactive({
  ref: null,
  formData: {
    attendanceShiftId: "",
    name: [], //名称
    organizeIds: [], //部门id
    organizeIdsName: "", //部门名字
    staffIds: [], //考勤人id
    staffIdsName: "", //考勤人姓名
    staffIdsList: [],
    unStaffIdName: [], //无需考勤人员Name
    unStaffIds: [], //无需考勤人员Ids
    unStaffIdList: [],
    principalId: "", //负责人id
    principalList: [],
    attendanceType: 101,
    autoSetRest: false,
    attendanceTimes: "", //考勤时间
    attendanceTimesName: "",
    checkInPlace: [], //打卡地点
    checkInType: 101,
    replenishNumber: 10,
    fieldWork: 0
  },
  fieldList: [
    { label: "考勤组名称", value: "name", comp: "el-input", bind: { maxlength: 30 } },
    { label: "参与考勤人员", value: "needAttendance", slotName: "needAttendance" },
    { label: "无需考勤人员", value: "unStaffIds", slotName: "unStaffIds" },
    {
      label: "考勤组负责人",
      value: "principalId",
      slotName: "principalId"
    },
    { label: "考勤类型", value: "attendanceType", slotName: "attendanceType" },
    { label: "考勤时间", value: "attendanceTimesName", slotName: "attendanceTimesName" },
    { label: "打卡方式", value: "fangshi", slotName: "fangshi" },
    { label: "补卡次数", value: "replenishNumber", slotName: "replacement" },
    { label: "允许外勤", value: "field", slotName: "field" }
  ],
  rules: {
    name: [{ required: true, message: "请输入考勤组名称", trigger: "blur" }],
    principalId: [{ required: true, message: "请选择考勤组负责人", trigger: "change" }],
    attendanceTimesName: [{ required: true, message: "请选择考勤时间", trigger: "change" }],
    meetingEquipmentIds: [{ required: true, message: "请选择设施设备", trigger: "change" }],
    replenishNumber: [{ required: true, message: "请输入补卡次数", trigger: "blur" }]
  },
  operatorList: [
    { label: "提交", type: "primary", size: "large", fun: saveGrounp },
    { label: "取消", type: "default", size: "large", fun: tabBack }
  ]
});
//考勤人员
const personAddRef = ref();
const changePersonChargeIdDialog = () => {
  personAddRef.value?.openDialog();
  // formOpts.formData.unStaffIds = [];
  // formOpts.formData.unStaffIdName = "";
  // formOpts.formData.principalId = "";
};
const personList: any = ref([]);
const staffInfo = (val: any) => {
  formOpts.formData.staffIdsList = val.value;
  formOpts.formData.staffIdsName = val.value.map((v: any) => v.name);
  formOpts.formData.staffIds = val.value.map((v: any) => v.staffId);
  getstaffScopList();
};
// 考勤部门
const organizationRef = ref();
const changeOrganizationDialog = () => {
  organizationRef.value?.openDialog();
  // formOpts.formData.unStaffIds = [];
  // formOpts.formData.unStaffIdName = "";
  // formOpts.formData.principalId = "";
};
const organize = (obj: any) => {
  console.log(obj);
  formOpts.formData.organizeIdsName = obj.map((v: any) => v.name);
  formOpts.formData.organizeIds = obj.map((v: any) => v.id);
  getstaffScopList();
};
const getstaffScopList = async () => {
  let params = {
    organizeIds: formOpts.formData.organizeIds,
    staffIds: formOpts.formData.staffIds
  };
  let res = await staffScopList(params);
  if (res.code === 20000) {
    formOpts.formData.unStaffIdList = res.data.array;
    formOpts.formData.principalList = res.data.array;
  }
};
// 无需考勤人员
const noCheckPeopleRef = ref();
const changeNoCheckPeopleDailog = () => {
  noCheckPeopleRef.value?.openDialog();
};
const nocheckinfo = (val: any) => {
  console.log(val);

  formOpts.formData.unStaffIdName = val.map((v: any) => v.name);
  formOpts.formData.unStaffIds = val.map((v: any) => v.staffId);
};
// 考勤时间
const attendanceTimeRef = ref();
const attendanceTimesList = ref();
const changeTimeDialog = () => {
  attendanceTimeRef.value?.openDialog();
  nextTick(() => {
    let list = formOpts.formData.attendanceTimes.filter((v: any) => v.setAttendance === 1);
    attendanceTimesList.value = JSON.stringify(list);
  });
};
const timeinfo = (val: any) => {
  formOpts.formData.autoSetRest = val[1];
  formOpts.formData.attendanceTimes = val[0];
  let name = val[0].map((v: any) => v.weekName);
  let time = val[0][0].attendanceShiftName;
  formOpts.formData.attendanceTimesName = `${name} ${time}`;
};
// 地图
interface mapInfoList {
  address: string;
  distance: string;
  location: object;
}
const mapInfoList = ref<mapInfoList[]>([]);
const setIndex = ref();
const setInfo = reactive({
  info: {
    distance: "",
    location: {}
  }
});
const mapDialogRef = ref();
const changeMapDialog = () => {
  mapDialogRef.value?.openDialog();
  setInfo.info.distance = "";
  setInfo.info.location = {};
  setIndex.value = "";
  nextTick(() => {
    mapDialogRef.value?.initMap();
  });
};
const mapInfo = (val: any) => {
  if (setIndex.value !== "") {
    mapInfoList.value[setIndex.value] = val;
  } else {
    mapInfoList.value.push(val);
  }
};
const setMap = (item: any, index: number) => {
  setInfo.info = item;
  setIndex.value = index;
  mapDialogRef.value?.openDialog();
  nextTick(() => {
    mapDialogRef.value?.initMap();
  });
};
const delMap = (index: number) => {
  mapInfoList.value.splice(index, 1);
};
const getInfo = () => {
  attendanceGroupInfo({ attendanceGroupId: attendanceGroupId.value }).then(async (res: any) => {
    formOpts.formData.organizeIds = res.data.organizeIds;
    formOpts.formData.staffIds = res.data.staffIds;
    await getstaffScopList();
    formOpts.formData = { ...formOpts.formData, ...res.data };
    if (res.data.organizes) {
      formOpts.formData.organizeIdsName = res.data.organizes.map((v: any) => v.organizeName);
    }
    if (res.data.unStaffs) {
      let arr: any = [];
      res.data.unStaffs.map((item: any) => {
        arr.push(item.staffName);
      });
      formOpts.formData.unStaffIdName = arr;
    }
    if (res.data.staffs) {
      formOpts.formData.staffIdsName = res.data.staffs.map((v: any) => v.staffName);
      let arr: any = [];
      res.data.staffs.map((v: any) => {
        arr.push({
          name: v.staffName,
          staffId: v.staffId
        });
      });
      personList.value = arr;
    }

    res.data.checkInPlaces.map((v: any) => {
      mapInfoList.value.push({
        address: v.name,
        distance: v.distance,
        location: {
          lat: v.latitude,
          lng: v.longitude
        }
      });
    });
    formOpts.formData.autoSetRest = res.data.autoSetRest === 1 ? true : false;
    let weekarr: any = [];
    let weekTime = JSON.parse(res.data.attendanceTimes[0].attendanceShift.checkInTimes);
    let attendanceTimes: any = []; //详情里过滤掉没选中的日期 编辑时给后端
    res.data.attendanceTimes.map((v: any) => {
      if (v.setAttendance === 1) {
        attendanceTimes.push(v);
        switch (v.week) {
          case 1:
            weekarr.push("周一");
            break;
          case 2:
            weekarr.push("周二");
            break;
          case 3:
            weekarr.push("周三");
            break;
          case 4:
            weekarr.push("周四");
            break;
          case 5:
            weekarr.push("周五");
            break;
          case 6:
            weekarr.push("周六");
            break;
          case 7:
            weekarr.push("周日");
            break;
        }
      }
    });
    let times = `${weekarr} ${res.data.attendanceTimes[0].attendanceShift.name} `;
    weekTime.map((v: any) => {
      times = times + `${v.signInTime}~${v.signOutTime} `;
    });
    formOpts.formData.attendanceTimes = attendanceTimes;
    formOpts.formData.attendanceTimesName = `${times}`;
  });
};
const breadcrumbValue = () => {
  let value = "";
  if (Number(route.query.type) === 1) {
    value = "attendanceOverview";
    breadcrumbList[0].name = "考勤概览";
  } else if (Number(route.query.type) === 2) {
    breadcrumbList[0].name = "考勤管理";
    value = "groupManage";
  }
  groupManageAddValue.value = value;
  return value;
};
onMounted(() => {
  attendanceGroupId.value = route.query.id;
  if (attendanceGroupId.value) {
    breadcrumbList[1].name = "编辑考勤组";
    getInfo();
  } else {
    breadcrumbList[1].name = "新增考勤组";
  }
  breadcrumbValue();
});
</script>

<style scoped lang="scss">
.groupManageAdd {
  width: 100%;
  height: 100%;
  background: #fff;
  border-radius: 6px;
  overflow-y: auto;
  .w100 {
    width: 100%;
  }
  .w70 {
    width: 70%;
  }
  .map-list {
    height: 25px;
    line-height: 25px;
  }
}
.groupPeople ::-webkit-scrollbar {
  display: none !important;
}
</style>
