<template>
  <div class="mettingAdd flex-box flex-direction-c">
    <breadcrumb class="ml20" :breadcrumbList="breadcrumbList" :breadcrumbTitle="breadcrumbTitle" @tab-back="tabBack">
    </breadcrumb>
    <div class="content w60 mt30">
      <t-layout-page class="pb10">
        <t-layout-page-item>
          <t-form ref="TFormDemo" v-model="formOpts.ref" :formOpts="formOpts" :widthSize="2">
            <template #type>
              <el-select v-model="formOpts.formData.type" placeholder="请选择会议类型">
                <!-- 0819会议类型更改 -->
                <el-option label="内部会议" :value="101" />
                <el-option label="客户接待" :value="102" />
              </el-select>
            </template>
            <!-- 会议主题-->
            <template #titleInput>
              <el-input v-model="formOpts.formData.title" placeholder="请输入会议主题" maxlength="30"> </el-input>
            </template>
            <!-- 发起部门 -->
            <template #organizeName>
              <el-select
                filterable
                v-model="formOpts.formData.organizeName"
                placeholder="请选择发起部门"
                @change="(value: any) => organizeChange(value)"
              >
                <el-option v-for="item in organizeList" :key="item.organizeId" :label="item.name" :value="item.organizeId" />
              </el-select>
            </template>
            <!-- 联系人 -->
            <template #contactStaffId>
              <el-input
                v-model="formOpts.formData.contactStaffName"
                @click="changePersonChargeIdDialog('联系人')"
                readonly
                placeholder="请选择联系人"
              ></el-input>
            </template>
            <!-- 开始时间 -->
            <template #startTime>
              <div class="flex-box flex1">
                <el-date-picker
                  v-model="formOpts.formData.mettingDate"
                  type="date"
                  placeholder="选择开始日期"
                  format="YYYY-MM-DD"
                  value-format="x"
                  :disabled-date="disabledStartDate"
                  @change="getmeetingRoomChoicelist"
                />
                <el-time-select
                  v-model="formOpts.formData.mettingTime"
                  class="ml10"
                  :start="startTimeVal"
                  end="23:45"
                  step="00:15"
                  placeholder="选择开始时间"
                  @change="getmeetingRoomChoicelist"
                />
              </div>
            </template>
            <!-- 结束时间 -->
            <template #meetingLength>
              <div class="flex-box flex1">
                <el-date-picker
                  v-model="formOpts.formData.mettingHour"
                  type="date"
                  placeholder="选择结束日期"
                  format="YYYY-MM-DD"
                  value-format="x"
                  :disabled-date="disabledEndDate"
                  @change="getmeetingRoomChoicelist"
                />
                <el-time-select
                  v-model="formOpts.formData.mettingHourMinute"
                  class="ml10"
                  :start="endTimeVal"
                  end="23:45"
                  step="00:15"
                  placeholder="选择结束时间"
                  @change="getmeetingRoomChoicelist"
                />
              </div>
            </template>
            <!-- 会议方式 -->
            <template #meetingWayType>
              <el-select v-model="formOpts.formData.meetingWayType" placeholder="请选择会议方式" @change="changeIsHideItem()">
                <el-option
                  v-for="item in formOpts.listTypeInfo.mettwayList"
                  :key="item.value"
                  :label="item.key"
                  :value="item.value"
                />
              </el-select>
            </template>
            <!-- 视频会议房间 -->
            <template #videoRoom>
              <el-input
                v-model="formOpts.formData.lineMeetingRoomName"
                readonly
                placeholder="请选择视频会议房间"
                @click="openMettingRoomDialog"
              ></el-input>
            </template>
            <!-- 会议室 -->
            <template #meetingRoom>
              <el-input
                v-model="formOpts.formData.meetingRoomName"
                readonly
                placeholder="请选择会议室"
                @click="clickMeetingRoom"
              ></el-input>
            </template>
            <!-- 会管人员 -->
            <template #managerNameSlot>
              <el-input
                v-if="formOpts.formData.meetingWayType === 101 || formOpts.formData.meetingWayType === 103"
                v-model="formOpts.formData.meetingManagerNames"
                placeholder="选择会议室带出"
                readonly
              ></el-input>
              <el-input
                v-if="formOpts.formData.meetingWayType === 102"
                v-model="formOpts.formData.meetingManagerNames"
                placeholder="请选择会管"
                readonly
                @click="changePersonChargeIdDialog('会管人员')"
              ></el-input>
            </template>
            <!-- 设备要求 -->
            <template #meetingEquipment>
              <el-select multiple v-model="formOpts.formData.meetingEquipmentIds" placeholder="请选择设备">
                <el-option
                  v-for="item in mettEqu"
                  :key="item.meetingEquipmentId"
                  :label="item.name"
                  :value="item.meetingEquipmentId"
                />
              </el-select>
            </template>
            <!-- 参会人员 -->
            <template #people>
              <el-input
                type="textarea"
                v-model="formOpts.formData.meetingStaffNames"
                @click="changePersonChargeIdDialog('参会人员')"
                readonly
                placeholder="请选择参会人员"
              ></el-input>
              <div class="changePeople">已选择{{ formOpts.formData.meetingStaffIds.length }}人</div>
            </template>
            <!-- 签到码 -->
            <template #openSign>
              <el-switch v-model="formOpts.formData.openSign" @change="signChange" />
            </template>
            <!-- 签到时间 -->
            <template #signTime>
              <div class="flex-box flex1">
                <el-date-picker
                  v-model="formOpts.formData.signStartDate"
                  type="date"
                  placeholder="选择开始签到日期"
                  format="YYYY-MM-DD"
                  value-format="YYYY-MM-DD"
                  :disabled-date="disabledStartDate"
                />
                <el-time-select
                  v-model="formOpts.formData.signStartMinute"
                  class="ml10"
                  :start="startSignTimeVal"
                  end="23:55"
                  step="00:05"
                  placeholder="选择开始时间"
                  @change="changeStartSignTime"
                />
                <span class="ml10 mr10">至</span>
                <el-date-picker
                  v-model="formOpts.formData.signEndDate"
                  type="date"
                  placeholder="选择结束签到日期"
                  format="YYYY-MM-DD"
                  value-format="YYYY-MM-DD"
                  :disabled-date="disabledSignEndDate"
                  @change="changeStartSignTime"
                />
                <el-time-select
                  v-model="formOpts.formData.signEndMinute"
                  class="ml10"
                  :start="endSignTimeVal"
                  end="23:55"
                  step="00:05"
                  placeholder="选择结束时间"
                />
              </div>
            </template>
            <!-- 提醒人员 -->
            <template #remindStaffTypeList>
              <el-checkbox-group v-model="formOpts.formData.remindStaffTypeList" class="flex-box flex1 flex-ver-v">
                <!-- @click="changeRemindPerson('其他人员')" -->
                <el-checkbox label="参会人员" :value="101" disabled />
                <el-checkbox label="会管人员" :value="102" disabled />
                <el-checkbox label="其他人员" class="mr0" :value="103" />
                <div v-if="formOpts.formData.remindStaffTypeList.includes(103)" class="others">
                  <el-input
                    v-model="formOpts.formData.otherNames"
                    readonly
                    type="textarea"
                    placeholder="请选择人员"
                    @click="changeRemindPerson"
                  ></el-input>
                </div>
              </el-checkbox-group>
            </template>
            <!-- 提醒 -->
            <template #remind>
              <el-select class="mr10" v-model="formOpts.formData.remindTime" placeholder="请选择提醒时间">
                <el-option label="不提醒" :value="''" />
                <el-option label="开始前5分钟" :value="101" />
                <el-option label="开始前30分钟" :value="102" />
                <el-option label="开始前1小时" :value="103" />
              </el-select>
            </template>
          </t-form>
        </t-layout-page-item>
      </t-layout-page>
    </div>
    <!-- 联系人 -->
    <personAddDialog
      :code="157847"
      @staffinfo="staffInfo"
      :treeTitle="'选择联系人'"
      :personList="personList"
      :firstColumnType="firstColumnType"
      ref="personAddRef"
    ></personAddDialog>
    <!-- 参会人员 -->
    <joinPersonAddDialog
      :code="157847"
      @staffinfo="staffInfo"
      :treeTitle="'选择参会人员'"
      :personList="personList"
      :firstColumnType="firstColumnType"
      ref="joinPersonAddRef"
    ></joinPersonAddDialog>
    <!-- 提醒人员 其他人员 0703新增 -->
    <joinPersonAddDialog
      :code="157847"
      @staffinfo="remindStaff"
      :treeTitle="'选择其他人员'"
      :personList="otherIdsList"
      firstColumnType="selection"
      ref="remindStaffAddRef"
    ></joinPersonAddDialog>
    <roomDialog ref="roomRef" @getid="getid" :dialogTitle="roomDialogTitle" :roomParams="roomParams"></roomDialog>
  </div>
</template>

<script setup lang="ts">
import { useUserStore } from "@/store/modules/user";
import moment from "moment";
const userStore = useUserStore();
const { userInfo } = storeToRefs(userStore);
const { proxy } = getCurrentInstance() as any;
const $ElMessage = proxy.$ElMessage;
import personAddDialog from "@/views/workbench/chairmanDynamic/components/personAddDialog.vue";
import joinPersonAddDialog from "@/views/workbench/metting/components/joinPersonAddDialog.vue";
import roomDialog from "@/views/workbench/metting/components/roomDialog.vue";
import { myCompanyOrganizeList, meetingRoomChoicelist, meetingRecordAdd } from "@/api/workbench/metting";
import { reactive, ref } from "vue";
import { useRouter, useRoute } from "vue-router";
const router = useRouter();
const route = useRoute();
const routePath = ref();
routePath.value = route.path.split("/");
import breadcrumb from "@/components/breadcrumb/index.vue";
import { deepClone, parseTime } from "@/utils";
const breadcrumbTitle = ref("返回");
const breadcrumbList = reactive([
  { name: "会议管理", path: `/${routePath.value[1]}/metting` },
  { name: "新建会议", path: "" }
]);
const tabBack = () => {
  router.push(`/${routePath.value[1]}/metting`);
};

const companyId = ref();
companyId.value = userInfo.value.companyId;

const TFormDemo: any = ref<HTMLElement | null>(null);
const submitForm = () => {
  formOpts.ref.validate((valid: any) => {
    if (!valid) return;
    let params = deepClone(formOpts.formData);
    params.companyId = companyId.value;
    let mettingDate = parseTime(new Date(params.mettingDate).getTime(), "{y}-{m}-{d}");
    let mettingHour = parseTime(new Date(params.mettingHour).getTime(), "{y}-{m}-{d}");
    params.startTime = Date.parse(`${mettingDate} ${params.mettingTime}`);
    params.endTime = Date.parse(`${mettingHour} ${params.mettingHourMinute}`);
    params.signStartTime = moment(`${params.signStartDate} ${params.signStartMinute}`).valueOf();
    params.signEndTime = moment(`${params.signEndDate} ${params.signEndMinute}`).valueOf();
    params.openSign = params.openSign ? 1 : 0;
    if (params.meetingRoomAddId) {
    } else {
      meetingRecordAdd(params).then((res: any) => {
        if (res.code === 20000) {
          $ElMessage.success({ message: "新增成功" });
          router.push(`/${routePath.value[1]}/metting/mettingRecord`);
        }
      });
    }
  });
};
const isOffline1 = (rule: any, value: string, callback: any) => {
  if (formOpts.formData.meetingWayType === 101 || formOpts.formData.meetingWayType === 103) {
    if (!formOpts.formData.meetingPlaceId) {
      callback(new Error("请选择会议地点"));
    } else callback();
  } else {
    callback();
  }
};
const isOffline2 = (rule: any, value: string, callback: any) => {
  if (formOpts.formData.meetingWayType === 101 || formOpts.formData.meetingWayType === 103) {
    if (!formOpts.formData.meetingRoomIds) {
      callback(new Error("请选择会议室"));
    } else callback();
  } else {
    callback();
  }
};
interface opAgency {
  placeName: string;
  meetingPlaceId: number | string;
  name: string;
  meetingEquipmentId: number | string;
}
const mettAddress = ref<opAgency[]>([]);
const mettEqu = ref<opAgency[]>([]);
const validatorSignTime = (rule: any, value: any, callback: any) => {
  if (
    formOpts.formData.openSign &&
    (!formOpts.formData.signEndDate ||
      !formOpts.formData.signEndMinute ||
      !formOpts.formData.signStartDate ||
      !formOpts.formData.signStartMinute)
  ) {
    callback(new Error("请选择签到时间"));
  } else {
    callback();
  }
};
const validatorRemindStaff = (rule: any, value: any, callback: any) => {
  if (formOpts.formData.remindStaffTypeList.includes(103) && !formOpts.formData.otherNames.length) {
    callback(new Error("请选择其他人员"));
  } else {
    callback();
  }
};
const formOpts: any = reactive({
  ref: null,
  formData: {
    type: 101, //会议类型
    title: "", // 会议主题
    organizeName: userInfo.value.organizeName, //发起部门
    organizeId: userInfo.value.organizeId, //发起部门
    contactStaffId: userInfo.value.staffId, //联系人id
    contactStaffName: userInfo.value.name, //联系人姓名
    mettingDate: new Date(), //开始日期
    mettingTime: "", //开始时间
    mettingHour: "", //开始小时
    mettingHourMinute: "", //开始分钟
    meetingPlaceId: "", //会议地点
    meetingPlaceName: "", //会议地点
    meetingRoomIds: "", //会议室
    meetingRoomNames: "", //会议室名字
    meetingWayType: 101, //会议方式
    lineMeetingRoomName: "", // 视频会议房间名字
    lineMeetingRoomId: null, // 视频会议房间id
    meetingManagerIds: "", //会管人员id
    meetingManagerNames: "", //会管人员name
    meetingEquipmentIds: [], //设备要求
    content: "", //会议内容
    meetingStaffIds: [], //参会人员id
    meetingStaffNames: [], //参会人员姓名
    // openSign: true,
    openSign: false, // 24.08.02 签到码默认关闭
    signStartDate: "", //签到的日期
    signStartMinute: "", //签到的开始时间
    signEndDate: "",
    signEndMinute: "", //签到的开始时间
    remindStaffTypeList: [101, 102],
    otherNames: [],
    otherIds: [], //其他人员
    remindTime: 101, //会议提醒时间
    remindTypes: "" //会议提醒类型
  },
  fieldList: [
    { label: "会议类型", value: "type", slotName: "type" },
    {
      label: "会议主题",
      value: "title",
      slotName: "titleInput"
    },
    {
      label: "发起部门",
      value: "organizeId",
      slotName: "organizeName"
    },
    {
      label: "联系人",
      value: "contactStaffId",
      slotName: "contactStaffId"
    },
    {
      label: "开始时间",
      value: "mettingTime",
      slotName: "startTime"
    },
    {
      label: "结束时间",
      value: "mettingHourMinute",
      slotName: "meetingLength"
    },
    {
      label: "会议方式",
      value: "meetingWayType",
      slotName: "meetingWayType"
    },
    {
      label: "视频会议房间",
      value: "lineMeetingRoomName",
      isHideItem: true,
      slotName: "videoRoom"
    },
    {
      label: "会议室",
      value: "meetingRoomIds",
      isHideItem: true,
      slotName: "meetingRoom"
    },
    {
      label: "会管人员",
      value: "meetingManagerNames",
      slotName: "managerNameSlot"
    },
    {
      label: "设备要求",
      value: "meetingEquipmentIds",
      slotName: "meetingEquipment"
    },
    {
      label: "会议内容",
      value: "content",
      type: "textarea",
      comp: "el-input",
      widthSize: 1
    },
    {
      label: "参会人员",
      value: "meetingStaffIds",
      slotName: "people",
      widthSize: 1
    },
    {
      label: "启用签到码",
      value: "openSign",
      slotName: "openSign",
      widthSize: 1
    },
    {
      label: "签到时间",
      value: "signTime",
      slotName: "signTime",
      widthSize: 1
    },
    {
      label: "提醒人员",
      value: "remindStaffTypeList",
      slotName: "remindStaffTypeList",
      widthSize: 1
    },
    {
      label: "提醒时间",
      value: "desc",
      slotName: "remind"
    }
  ],
  listTypeInfo: {
    placeList: mettAddress,
    mettwayList: [
      { key: "线下会议", value: 101 },
      { key: "视频会议", value: 102 },
      { key: "线下+视频会议", value: 103 }
    ]
  },
  rules: {
    type: [{ required: true, message: "请选择会议类型", trigger: "change" }],
    title: [{ required: true, message: "请输入会议主题", trigger: "blur" }],
    mettingTime: [{ required: true, message: "请选择开始时间", trigger: "change" }],
    mettingHourMinute: [{ required: true, message: "请选择结束时间", trigger: "change" }],
    // meetingPlaceId: [{ required: true, message: "请选择会议地点", trigger: "change", validator: isOffline1 }],
    meetingRoomIds: [{ required: true, message: "请选择会议室", trigger: "change", validator: isOffline2 }],
    lineMeetingRoomName: [{ required: true, message: "请选择视频会议房间", trigger: "change" }],
    meetingManagerNames: [{ required: true, message: "请选择会管人员", trigger: "change" }],
    meetingWayType: [{ required: true, message: "请选择会议方式", trigger: "change" }],
    meetingStaffIds: [{ required: true, message: "请选择参会人员", trigger: "change" }],
    // openSign: [{ required: true, message: "请选择", trigger: "change" }], // 24.08.02 签到码非必填
    signTime: [{ validator: validatorSignTime, message: "请选择签到时间", trigger: ["change", "blur"] }],
    remindStaffTypeList: [{ validator: validatorRemindStaff, message: "请选择其他人员", trigger: ["change"] }]
  },
  operatorList: [
    { label: "提交", type: "primary", size: "large", fun: submitForm }
    // { label: "取消", type: "default", size: "large", fun: resetForm }
  ]
});
// 发起部门
const organizeList = ref();
const getorganizeList = () => {
  myCompanyOrganizeList().then((res: any) => {
    organizeList.value = res.data.array;
    formOpts.formData.organizeId = userInfo.value.organizeId;
  });
};
getorganizeList();

let disabledStartDate = (time: any) => {
  return time.getTime() < Date.now() - 8.64e7; // 8.64e7 毫秒数代表一天
};
let disabledEndDate = (time: any) => {
  if (formOpts.formData.mettingDate) {
    return time.getTime() <= formOpts.formData.mettingDate - 8.64e7;
  }
};
const disabledSignEndDate = (time: any) => {
  if (formOpts.formData.signStartDate) {
    return time.getTime() <= moment(formOpts.formData.signStartDate).valueOf() - 8.64e7;
  } else {
    return time.getTime() <= formOpts.formData.mettingDate - 8.64e7;
  }
};
const startTimeVal = ref();

let startTime = () => {
  const hour = moment().get("hour"); // 获取当前hour
  const minutes = moment().get("minutes"); // 当前分钟
  if (minutes < 15) {
    startTimeVal.value = hour + ":15";
  } else if (minutes < 30) {
    startTimeVal.value = hour + ":30";
  } else if (minutes < 45) {
    startTimeVal.value = hour + ":45";
  } else {
    startTimeVal.value = hour + 1 + ":00";
  }
  if (formOpts.formData.mettingDate) {
    // 不是当天 不限制start
    if (moment(formOpts.formData.mettingDate).valueOf() > moment().endOf("day").valueOf()) {
      startTimeVal.value = "00:00";
    } else {
      if (minutes < 15) {
        startTimeVal.value = hour + ":15";
      } else if (minutes < 30) {
        startTimeVal.value = hour + ":30";
      } else if (minutes < 45) {
        startTimeVal.value = hour + ":45";
      } else {
        startTimeVal.value = hour + 1 + ":00";
      }
    }
  }
};
const endTimeVal = ref();
let endTime = () => {
  endTimeVal.value = "00:00";
  if (formOpts.formData.mettingTime) {
    let array = formOpts.formData.mettingTime.split(":");
    const hour = Number(array[0]);
    const minutes = array[1];
    if (minutes < 15) {
      endTimeVal.value = hour + ":15";
    } else if (minutes < 30) {
      endTimeVal.value = hour + ":30";
    } else if (minutes < 45) {
      endTimeVal.value = hour + ":45";
    } else {
      endTimeVal.value = hour + 1 + ":00";
    }
    if (formOpts.formData.mettingHour) {
      if (moment(formOpts.formData.mettingHour).valueOf() > moment(formOpts.formData.mettingDate).valueOf()) {
        endTimeVal.value = "00:00";
      }
    }
  }
};

const organizeChange = (val: any) => {
  formOpts.formData.organizeId = val;
};
// 会议室列表

const mettingRoomList = ref();
const getmeetingRoomChoicelist = () => {
  signStartTime();
  startTime();
  endTime();
  if (roomParams.startTime && roomParams.endTime) {
    // 时间改变 清空会议室、线上会议室、会管
    roomParams.timeChange = true;
    formOpts.formData.meetingRoomName = null;
    formOpts.formData.meetingRoomIds = null;
    formOpts.formData.meetingManagerIds = null;
    formOpts.formData.meetingManagerNames = null;
    formOpts.formData.lineMeetingRoomId = null;
    formOpts.formData.lineMeetingRoomName = null;
  }

  let params: any = deepClone({
    mettingDate: formOpts.formData.mettingDate,
    mettingTime: formOpts.formData.mettingTime,
    mettingHour: formOpts.formData.mettingHour,
    mettingHourMinute: formOpts.formData.mettingHourMinute,
    meetingPlaceId: formOpts.formData.meetingPlaceId
  });
  if (params.mettingDate && params.mettingTime) {
    let mettingDate = parseTime(new Date(params.mettingDate).getTime(), "{y}-{m}-{d}");
    params.meetingStartTime = Date.parse(`${mettingDate} ${params.mettingTime}`);
  }
  if (params.mettingHour && params.mettingHourMinute) {
    let mettingHour = parseTime(new Date(params.mettingHour).getTime(), "{y}-{m}-{d}");
    params.meetingEndTime = Date.parse(`${mettingHour} ${params.mettingHourMinute}`);
  }
  if (Date.now() > params.meetingStartTime) {
    $ElMessage.warning({ message: "开始时间已过" });
    formOpts.formData.mettingTime = null;
    return;
  }

  // 获取会议室list
  if (params.meetingStartTime && params.meetingEndTime && formOpts.formData.meetingPlaceId) {
    if (params.meetingStartTime > params.meetingEndTime) {
      $ElMessage.warning({ message: "开始时间不能大于结束时间" });
      return;
    }
    formOpts.formData.meetingRoomIds = null;
    meetingRoomChoicelist(params).then((res: any) => {
      mettingRoomList.value = res.data.array;
    });
  }
  roomParams.startTime = params.meetingStartTime;
  roomParams.endTime = params.meetingEndTime;
};
// 根据会议类型显示
const changeIsHideItem = () => {
  if (formOpts.formData.meetingWayType === 101) {
    formOpts.fieldList[7].isHideItem = true;
    formOpts.fieldList[8].isHideItem = false;
    formOpts.fieldList[9].isHideItem = false;
    formOpts.fieldList[11].isHideItem = false;
    formOpts.formData.rules = {
      type: [{ required: true, message: "请选择会议类型", trigger: "change" }],
      title: [{ required: true, message: "请输入会议主题", trigger: "blur" }],
      mettingTime: [{ required: true, message: "请选择开始时间", trigger: "change" }],
      mettingHourMinute: [{ required: true, message: "请选择结束时间", trigger: "change" }],
      meetingPlaceId: [{ required: true, message: "请选择会议地点", trigger: "change", validator: isOffline1 }],
      meetingRoomName: [{ required: true, message: "请选择会议室", trigger: "change", validator: isOffline2 }],
      lineMeetingRoomName: [{ message: "请选择视频会议房间", trigger: "change" }],
      meetingManagerNames: [{ required: true, message: "请选择会管人员", trigger: "change" }],
      meetingWayType: [{ required: true, message: "请选择会议方式", trigger: "change" }],
      meetingStaffIds: [{ required: true, message: "请选择参会人员", trigger: "change" }]
    };
  } else if (formOpts.formData.meetingWayType === 102) {
    formOpts.fieldList[7].isHideItem = false;
    formOpts.fieldList[8].isHideItem = true;
    formOpts.fieldList[9].isHideItem = true;
    formOpts.fieldList[11].isHideItem = true;
    formOpts.formData.rules = {
      type: [{ required: true, message: "请选择会议类型", trigger: "change" }],
      title: [{ required: true, message: "请输入会议主题", trigger: "blur" }],
      mettingTime: [{ required: true, message: "请选择开始时间", trigger: "change" }],
      mettingHourMinute: [{ required: true, message: "请选择结束时间", trigger: "change" }],
      meetingPlaceId: [{ message: "请选择会议地点", trigger: "change", validator: isOffline1 }],
      meetingRoomName: [{ message: "请选择会议室", trigger: "change", validator: isOffline2 }],
      lineMeetingRoomName: [{ required: true, message: "请选择视频会议房间", trigger: "change" }],
      meetingManagerNames: [{ required: true, message: "请选择会管人员", trigger: "change" }],
      meetingWayType: [{ required: true, message: "请选择会议方式", trigger: "change" }],
      meetingStaffIds: [{ required: true, message: "请选择参会人员", trigger: "change" }]
    };
  } else {
    formOpts.fieldList[7].isHideItem = false;
    formOpts.fieldList[8].isHideItem = false;
    formOpts.fieldList[9].isHideItem = false;
    formOpts.fieldList[11].isHideItem = false;
  }
};
const signChange = () => {
  if (formOpts.formData.openSign === true) {
    formOpts.fieldList[14].isHideItem = false;
  } else {
    formOpts.fieldList[14].isHideItem = true;
  }
};

// 联系人、参会
const firstColumnType = ref();
const personAddRef = ref();
const joinPersonAddRef = ref();
const personType = ref();
const personList: any = ref([]);
const changePersonChargeIdDialog = (data: any) => {
  personType.value = data;
  personList.value = [];
  if (data === "联系人") {
    firstColumnType.value = "radio";
    let arr: any = [];
    arr.push({
      name: formOpts.formData.contactStaffName,
      staffId: formOpts.formData.contactStaffId
    });
    personList.value = arr;
  } else if (data === "参会人员") {
    firstColumnType.value = "selection";
    let arr: any = [];
    if (formOpts.formData.meetingStaffIds.length) {
      formOpts.formData.meetingStaffIds.map((v: any, index: number) => {
        arr.push({
          name: formOpts.formData.meetingStaffNames[index],
          staffId: v
        });
      });
      personList.value = arr;
    }
  } else if (data === "会管人员") {
    firstColumnType.value = "radio";
    let arr: any = [];
    arr.push({
      name: formOpts.formData.meetingManagerNames,
      staffId: formOpts.formData.meetingManagerIds
    });
    personList.value = arr;
  }
  if (data === "参会人员") {
    joinPersonAddRef.value?.openDialog();
  } else {
    personAddRef.value?.openDialog();
  }
};
// 会议 0703 新增提醒人员
const otherIdsList: any = ref([]); // 其他人员
const remindStaffAddRef = ref();
const changeRemindPerson = (data: any) => {
  console.log(data);
  remindStaffAddRef.value?.openDialog();
};

const startSignTimeVal = ref();

let signStartTime = () => {
  const hour = moment().get("hour"); // 获取当前hour
  const minutes = moment().get("minutes"); // 当前分钟
  const remainder = minutes % 5; // 计算分钟数除以5的余数

  if (remainder === 0) {
    // 当分钟数是5的倍数时
    startSignTimeVal.value = hour + ":" + minutes.toString().padStart(2, "0");
  } else {
    // 取整到下一个5的倍数
    const nextMultiple = Math.ceil(minutes / 5) * 5;
    startSignTimeVal.value = hour + ":" + nextMultiple.toString().padStart(2, "0");
  }

  if (formOpts.formData.mettingDate) {
    // 不是当天 不限制start
    if (moment(formOpts.formData.mettingDate).valueOf() > moment().endOf("day").valueOf()) {
      startSignTimeVal.value = "00:00";
    } else {
      const remainder = minutes % 5; // 计算分钟数除以5的余数

      if (remainder === 0) {
        // 当分钟数是5的倍数时
        startSignTimeVal.value = hour + ":" + minutes.toString().padStart(2, "0");
      } else {
        // 取整到下一个5的倍数
        const nextMultiple = Math.ceil(minutes / 5) * 5;
        startSignTimeVal.value = hour + ":" + nextMultiple.toString().padStart(2, "0");
      }
    }
  }
};

const endSignTimeVal = ref("00:00");
const changeStartSignTime = () => {
  //存在 签到开始> 结束  结束重置
  signStartTime();
  signEndTime();
};
//签到结束时间
let signEndTime = () => {
  //开始 截止日期存在
  if (formOpts.formData.signStartDate && formOpts.formData.signEndDate && formOpts.formData.signStartMinute) {
    //同一天
    if (formOpts.formData.signStartDate === formOpts.formData.signEndDate) {
      let time = formOpts.formData.signStartMinute.split(":");
      if (time[1] === 55) {
        // 下一个小时
        endSignTimeVal.value = Number(time[0]) + 1 + ":00";
      } else {
        endSignTimeVal.value = Number(time[0]) + ":" + (Number(time[1]) + 5);
      }
    } else {
      //不同天 结束日期一定大于起始日期
      endSignTimeVal.value = "00:00";
    }
  }
  if (
    formOpts.formData.signStartDate &&
    formOpts.formData.signStartMinute &&
    formOpts.formData.signEndDate &&
    formOpts.formData.signEndMinute
  ) {
    if (
      moment(`${formOpts.formData.signStartDate} ${formOpts.formData.signStartMinute}`).valueOf() >
      moment(`${formOpts.formData.signEndDate} ${formOpts.formData.signEndMinute}`).valueOf()
    ) {
      formOpts.formData.signEndMinute = "";
    }
  }
};
const remindStaff = (val: any): void => {
  formOpts.formData.otherIds = val.value.map((v: any) => v.staffId);
  formOpts.formData.otherNames = val.value.map((v: any) => v.name);
};
const roomRef = ref();
const roomDialogTitle = ref(); // 选择会议室弹框title
const roomParams: any = {
  startTime: null,
  endTime: null
};
const clickMeetingRoom = () => {
  if (!roomParams.startTime && !roomParams.endTime) {
    $ElMessage.warning({ message: "请选择开始时间、结束时间" });
  } else {
    if (roomParams.startTime === undefined || roomParams.endTime === undefined) {
      $ElMessage.warning({ message: "请选择开始时间、结束时间" });
    } else {
      roomDialogTitle.value = "会议室";
      roomRef.value?.openDialog();
    }
  }
};
const openMettingRoomDialog = () => {
  if (!roomParams.startTime && !roomParams.endTime) {
    $ElMessage.warning({ message: "请选择开始时间、结束时间" });
  } else {
    if (roomParams.startTime === undefined || roomParams.endTime === undefined) {
      $ElMessage.warning({ message: "请选择开始时间、结束时间" });
    } else {
      roomDialogTitle.value = "视频会议房间";
      roomRef.value?.openDialog();
    }
  }
};

const staffInfo = (val: any) => {
  // 区分所选
  if (personType.value === "联系人") {
    formOpts.formData.contactStaffName = val.value.map((v: any) => v.name).toString();
    formOpts.formData.contactStaffId = val.value.map((v: any) => v.staffId).toString();
  } else if (personType.value === "会管人员") {
    formOpts.formData.meetingManagerNames = val.value.map((v: any) => v.name);
    formOpts.formData.meetingManagerIds = Number(val.value.map((v: any) => v.staffId));
  } else if (personType.value === "参会人员") {
    formOpts.formData.meetingStaffNames = val.value.map((v: any) => v.name);
    formOpts.formData.meetingStaffIds = val.value.map((v: any) => v.staffId);
  }
};
const getid = async (val: any) => {
  // 返回选中的线上会议室名和id
  if (val.lineMeetingRoomId) {
    formOpts.formData.lineMeetingRoomId = val.lineMeetingRoomId;
    formOpts.formData.lineMeetingRoomName = val.name;
  }
  if (val.mettingRoomIds) {
    formOpts.formData.meetingEquipmentIds = [];
    formOpts.formData.meetingPlaceId = val.meetingPlaceId;
    formOpts.formData.meetingRoomIds = val.mettingRoomIds;
    formOpts.formData.meetingRoomName = val.mettingRoomNames;
    formOpts.formData.meetingManagerNames = val.meetingManagerNames;
    formOpts.formData.meetingManagerIds = val.meetingManagerIds;
    mettEqu.value = val.mettEqu;
    if (!val.mettEqu) {
      formOpts.formData.meetingEquipmentIds = [];
    }
  }
};

watch(
  () => formOpts.formData.mettingDate,
  () => {
    // 开始日期 > 结束日期 重置结束日期
    if (formOpts.formData.mettingDate > formOpts.formData.mettingHour) {
      formOpts.formData.mettingHour = null;
    }
    // 开始日期改变 置空结束时间
    formOpts.formData.mettingHourMinute = null;
  }
);
watch(
  // 结束日期改变 置空结束时间
  () => formOpts.formData.mettingHour,
  () => {
    formOpts.formData.mettingHourMinute = null;
  }
);
watch(
  () => formOpts.formData.mettingTime,
  () => {
    // 如果是同一天
    if (
      moment(moment(formOpts.formData.mettingDate).valueOf()).format("YYYY-MM-DD") ===
      moment(formOpts.formData.mettingHour).format("YYYY-MM-DD")
    ) {
      // 开始时间 > 结束时间 重置结束时间
      if (formOpts.formData.mettingTime >= formOpts.formData.mettingHourMinute) {
        formOpts.formData.mettingHourMinute = null;
      }
    }
  }
);
watch(
  () => formOpts.formData.meetingPlaceId,
  () => {
    console.log(formOpts.formData);
    formOpts.formData.meetingEquipmentIds = [];
  }
);
onMounted(() => {
  changeIsHideItem();
  signChange();
  signStartTime();
  startTime();
  endTime();
});
</script>
<style scoped lang="scss">
.mettingAdd {
  overflow: hidden;
  width: 100%;
  background: #fff;
  border-radius: 6px;
  height: 100%;
  :deep(.signTime_select) {
    width: 25% !important;
  }
  .content {
    overflow: auto;
  }
  .w60 {
    width: 70%;
  }

  .changePeople {
    font-size: 12px;
    font-family: PingFangSC-Regular, PingFang SC;
    font-weight: 400;
    color: #999999;
  }
  .others {
    width: 80%;
    ::-webkit-scrollbar {
      width: 0; /* 隐藏滚动条 */
      height: 0;
    }
  }
  .signTime_text {
    margin: 0 10px;
  }
}
</style>
