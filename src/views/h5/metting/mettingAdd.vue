<template>
  <div class="h5-metting-add" @touchmove="handleTouch">
    <van-form :required="'auto'" :validate-first="true" :scroll-to-error="true" @submit="onSubmit">
      <van-cell-group inset class="mb190">
        <van-field
          v-model="formOpts.formData.typeName"
          name="typeName"
          is-link
          readonly
          label="会议类型"
          placeholder="请选择"
          :rules="[{ required: true, message: '请选择会议类型' }]"
          @click="showTypePicker = true"
        />
        <van-field
          label="会议主题"
          placeholder="请输入"
          clearable
          :rules="[{ required: true, message: '请填写会议主题' }]"
          v-model="formOpts.formData.title"
          name="title"
        />
        <van-field
          label="发起部门"
          placeholder="请选择"
          v-model="formOpts.formData.organizeName"
          is-link
          readonly
          @click="showOrganizeIdPicker = true"
          name="organizeName"
        />
        <van-field
          label="联系人"
          placeholder="请选择"
          v-model="formOpts.formData.contactStaffName"
          is-lin
          readonly
          name="contactStaffName"
          @click="changePeoplePopup('联系人')"
        />
        <!-- 开始时间 -->
        <van-field
          label="开始时间"
          placeholder="请选择"
          :rules="[{ required: true, message: '请选择开始时间' }]"
          v-model="formOpts.formData.mettingDateTime"
          is-link
          readonly
          @click="showMDPicker = true"
        />
        <!-- 结束时间 -->
        <van-field
          label="结束时间"
          placeholder="请选择"
          :rules="[{ required: true, message: '请选择结束时间' }]"
          v-model="formOpts.formData.mettingHM"
          is-link
          readonly
          @click="showHIPicker = true"
        />
        <van-field
          v-model="formOpts.formData.meetingWayTypeName"
          name="meetingWayTypeName"
          is-link
          readonly
          label="会议方式"
          placeholder="请选择"
          :rules="[{ required: true, message: '请选择会议方式' }]"
          @click="showWayTypePicker = true"
        />
        <van-field
          v-if="formOpts.formData.meetingWayType !== 101"
          name="numberName"
          v-model="formOpts.formData.numberName"
          is-link
          readonly
          label="预估坐席"
          placeholder="请选择"
          :rules="[{ required: true, message: '请选择坐席人数' }]"
          @click="showNumberPicker = true"
        />
        <van-field
          v-if="formOpts.formData.meetingWayType !== 101"
          label="视频会议室"
          placeholder="请选择"
          :rules="[{ required: true, message: '请选择视频会议房间' }]"
          v-model="formOpts.formData.lineMeetingRoomName"
          is-link
          readonly
          @click="roomClick('视频会议房间')"
          name="lineMeetingRoomName"
        />
        <van-field
          v-if="formOpts.formData.meetingWayType !== 102"
          label="会议地点"
          placeholder="请选择"
          :rules="[{ required: true, message: '请选择会议地点' }]"
          v-model="formOpts.formData.meetingPlaceIdName"
          is-link
          readonly
          @click="showmeetingPlaceIdPicker = true"
          name="meetingPlaceIdName"
        />
        <van-field
          v-if="formOpts.formData.meetingWayType !== 102"
          label="会议室"
          placeholder="请选择"
          :rules="[{ required: true, message: '请选择会议室' }]"
          v-model="formOpts.formData.meetingRoomNames"
          is-link
          readonly
          @click="roomClick('会议室')"
          name="meetingRoomNames"
        />
        <van-field
          v-if="formOpts.formData.meetingWayType !== 102"
          label="会管人员"
          placeholder="请选择"
          :rules="[{ required: true, message: '请选择会管人员' }]"
          v-model="formOpts.formData.meetingManagerNames"
          is-lin
          readonly
          name="meetingManagerNames"
          @click="changePeoplePopup('会管')"
        />
        <van-field
          v-if="formOpts.formData.meetingWayType !== 102"
          v-model="formOpts.formData.meetingEquipmentIdsName"
          name="meetingEquipmentIdsName"
          is-link
          readonly
          label="设备要求"
          placeholder="请选择"
          @click="openEqu"
        />
        <van-field
          v-model="formOpts.formData.content"
          name="content"
          rows="3"
          label-align="top"
          type="textarea"
          label="会议内容"
          placeholder="请填写"
        />
        <van-field
          v-model="formOpts.formData.meetingStaffNames"
          name="meetingStaffNames"
          rows="3"
          label-align="top"
          type="textarea"
          readonly
          label="参会人员"
          :rules="[{ required: true, message: '请选择参会人员' }]"
          placeholder="请选择"
          @click="changePeoplePopup('参会')"
        />
        <van-field name="openSign" readonly label="启用签到码">
          <template #input> </template>
          <template #extra>
            <van-switch
              active-color="#004A9A"
              size="20px"
              :model-value="!!formOpts.formData.openSign"
              @update:model-value="onUpdateValue"
            />
          </template>
        </van-field>
        <!-- 签到开始时间 -->
        <van-field
          v-if="formOpts.formData.openSign"
          label="签到开始时间"
          placeholder="请选择"
          label-width="auto"
          :rules="[{ required: formOpts.formData.openSign ? true : false, message: '请选择签到开始时间' }]"
          v-model="formOpts.formData.signStartTime"
          is-link
          readonly
          @click="showSignSTPicker = true"
        />
        <!-- 签到开始时间 -->
        <van-popup v-model:show="showSignSTPicker" position="bottom">
          <van-picker-group
            title="签到开始时间"
            :tabs="['选择日期', '选择时间']"
            next-step-text="下一步"
            @confirm="onSignConfirm"
            @cancel="showSignSTPicker = false"
          >
            <van-date-picker v-model="signStartDate" :min-date="disabledSignStartDate" />
            <van-time-picker v-model="signStartTime" :filter="signStartFilter" />
          </van-picker-group>
        </van-popup>
        <!-- 签到结束时间 -->
        <van-field
          v-if="formOpts.formData.openSign"
          label="签到结束时间"
          placeholder="请选择"
          label-width="auto"
          :rules="[{ required: formOpts.formData.openSign ? true : false, message: '请选择签到结束时间' }]"
          v-model="formOpts.formData.signEndTime"
          is-link
          readonly
          @click="showSignEndPicker = true"
        />
        <!-- 签到结束时间 -->
        <van-popup v-model:show="showSignEndPicker" position="bottom">
          <van-picker-group
            title="签到结束时间"
            :tabs="['选择日期', '选择时间']"
            next-step-text="下一步"
            @confirm="onSignEndConfirm"
            @cancel="showSignEndPicker = false"
          >
            <van-date-picker v-model="signEndtDate" :min-date="disabledSignEndDate" />
            <van-time-picker v-model="signEndTime" :filter="signEndFilter" />
          </van-picker-group>
        </van-popup>
        <!-- 提醒人员 -->
        <van-field readonly label="提醒人员" class="signRemind"> </van-field>
        <van-field readonly label="参会人员">
          <template #extra>
            <van-switch active-color="#004A9A" size="20px" disabled :model-value="true" />
          </template>
        </van-field>
        <van-field readonly label="会管人员">
          <template #extra>
            <van-switch active-color="#004A9A" size="20px" disabled :model-value="true" />
          </template>
        </van-field>
        <van-field
          v-model="formOpts.formData.otherNames"
          name="otherNames"
          readonly
          label-align="top"
          rows="2"
          type="textarea"
          :placeholder="remindChecked ? '请选择其他人员' : ''"
          @click-input="changePeoplePopup('其他人员')"
        >
          <template #label>
            <div class="flex-box flex-between flex-ver-v w100Per">
              <label class="van-field__label label">其他人员</label>
              <van-switch
                active-color="#004A9A"
                size="20px"
                :model-value="remindChecked"
                @update:model-value="onUpdateSignValue"
              />
            </div>
          </template>
        </van-field>
        <van-field
          v-model="formOpts.formData.remindTimeName"
          name="remindTimeName"
          is-link
          readonly
          label="提醒时间"
          placeholder="请选择"
          @click="showRemindPicker = true"
        />
      </van-cell-group>
      <div class="operation">
        <van-button class="cancel" @click="router.push('/h5/metting')" round> 取消 </van-button>
        <van-button class="submit" round native-type="submit"> 确定 </van-button>
      </div>
    </van-form>
    <!-- 会议类型 -->
    <van-popup v-model:show="showTypePicker" position="bottom">
      <van-picker :columns="columnsType" @confirm="onConfirmType" @cancel="showTypePicker = false" />
    </van-popup>
    <!-- 发起部门 -->
    <van-popup v-model:show="showOrganizeIdPicker" position="bottom">
      <van-picker
        :columns="columnsOrganizeList"
        :columns-field-names="columsField"
        @confirm="onConfirmOrganizeId"
        @cancel="showOrganizeIdPicker = false"
      />
    </van-popup>
    <!-- 开始时间 -->
    <van-popup v-model:show="showMDPicker" position="bottom">
      <van-picker-group
        title="会议开始时间"
        :tabs="['选择日期', '选择时间']"
        next-step-text="下一步"
        @confirm="onConfirm"
        @cancel="showMDPicker = false"
      >
        <van-date-picker v-model="currentDate" />
        <van-time-picker v-model="currentTime" :filter="filter" />
      </van-picker-group>
    </van-popup>
    <!-- 会议结束时间 -->
    <van-popup v-model:show="showHIPicker" position="bottom">
      <van-picker-group
        title="会议结束时间"
        :tabs="['选择日期', '选择时间']"
        next-step-text="下一步"
        @confirm="onConfirmHI"
        @cancel="showHIPicker = false"
      >
        <van-date-picker v-model="currentEndDate" />
        <van-time-picker v-model="currentEndTime" :filter="filter" />
      </van-picker-group>
    </van-popup>
    <!-- 会议地点 -->
    <van-popup v-model:show="showmeetingPlaceIdPicker" position="bottom">
      <van-picker
        :columns="columnsmeetingPlaceList"
        :columns-field-names="columsmeetingPlaceId"
        @confirm="onConfirmmeetingPlaceId"
        @cancel="showmeetingPlaceIdPicker = false"
      />
    </van-popup>
    <!-- 预估坐席 -->
    <van-popup v-model:show="showNumberPicker" position="bottom">
      <van-picker :columns="columnsNumber" @confirm="onConfirmNumber" @cancel="showNumberPicker = false" />
    </van-popup>
    <!-- 视频会议房间 -->
    <van-popup v-model:show="showLineRoomIdPicker" position="bottom">
      <van-picker
        :columns-field-names="{ text: 'name', value: 'name' }"
        :columns="lineRoomList"
        @confirm="onConfirmLineRoomId"
        @cancel="showLineRoomIdPicker = false"
      >
        <template #option="option">
          <div class="flex-box flex-between">
            <div>{{ option.name }}</div>
            <div v-if="option.used === 1" class="ml20">使用中</div>
          </div>
        </template>
      </van-picker>
    </van-popup>
    <!-- 会议室 -->
    <van-popup v-model:show="showRoomIdPicker" position="bottom">
      <van-picker
        :columns-field-names="{ text: 'name', value: 'name' }"
        :columns="columnsRoomList"
        @confirm="onConfirmRoomId"
        @cancel="showRoomIdPicker = false"
      >
        <!-- <template #option="option">
          <div class="flex-box flex-between">
            <div>{{ option.floor }} {{ option.name }}</div>
            <div v-if="option.status === 1" class="ml20">{{ option.staffName }}已预约</div>
          </div>
        </template> -->
        <template #option="option">
          <van-checkbox-group v-model="checkedRoom">
            <div class="equPicker flex-box flex-between w750">
              <div>{{ option.floor }} {{ option.name }}</div>
              <div v-if="option.status === 1" class="ml20">{{ option.staffName }}已预约</div>
              <van-checkbox :name="option.meetingRoomId" @click.stop />
            </div>
          </van-checkbox-group>
        </template>
      </van-picker>
    </van-popup>
    <!-- 会议方式 -->
    <van-popup v-model:show="showWayTypePicker" position="bottom">
      <van-picker :columns="columnsWayType" @confirm="onConfirmWayType" @cancel="showWayTypePicker = false" />
    </van-popup>
    <!-- 设备要求 -->
    <van-popup v-model:show="showEquPicker" position="bottom">
      <van-picker :columns="columnsEquList" @confirm="onConfirmEqu" @cancel="showEquPicker = false">
        <template #option="option">
          <van-checkbox-group v-model="checked">
            <div class="equPicker flex-box flex-between w750">
              <div>{{ option.name }}</div>
              <van-checkbox :name="option.meetingEquipmentId" @click.stop />
            </div>
          </van-checkbox-group>
        </template>
      </van-picker>
    </van-popup>
    <!-- 会议提醒时间 -->
    <van-popup v-model:show="showRemindPicker" position="bottom">
      <van-picker :columns="columnsRemindType" @confirm="onConfirmRemindTType" @cancel="showRemindPicker = false" />
    </van-popup>
    <!-- 会管--参会人员--联系人 -->
    <peoplePopup ref="peoplePopupRef" :personList="personList" :peopleType="peopleType" @staffinfo="staffinfo"></peoplePopup>
  </div>
</template>

<script setup lang="ts">
import { ref } from "vue";
import { showToast } from "vant";
import { getInfo } from "@/api/login";
import { useUserStore } from "@/store/modules/user";
const userStore = useUserStore();
const { userInfo } = storeToRefs(userStore);
import peoplePopup from "@/views/h5/metting/components/peoplePopup.vue";
import { useRouter } from "vue-router";
const router = useRouter();
import { deepClone } from "@/utils";
import { myCompanyOrganizeList } from "@/api/workbench/metting";
import { meetingPlaceList, meetingRoomChoicelist, meetingRecordAdd, lineMeetingRoomList } from "@/api/H5/metting";
import moment from "moment";

const handleTouch = (e: any) => {
  e._isScroller = true;
};

const formOpts: any = reactive({
  formData: {
    type: 101, //会议类型id
    typeName: "内部会议", //会议类型name
    title: "", // 会议主题
    organizeName: userInfo.value.organizeName,
    organizeId: "", //发起部门
    contactStaffId: userInfo.value.staffId, //联系人id
    contactStaffName: userInfo.value.name, //联系人姓名
    mettingDateTime: "",
    mettingDate: "", //开始日期
    mettingTime: "", //开始时间
    mettingHM: "",
    mettingHour: "", //开始小时
    mettingHourMinute: "", //开始分钟
    meetingPlaceIdName: "",
    meetingPlaceId: "", //会议地点
    lineMeetingRoomName: "", // 视频会议房间name
    lineMeetingRoomId: "", // 视频会议房间id
    meetingRoomNames: "", // 会议室name
    meetingRoomIds: "", //会议室id
    meetingWayTypeName: "线下会议",
    numberId: "",
    numberName: "",
    meetingWayType: 101, //会议方式
    meetingManagerIds: [], //会管人员id
    meetingManagerNames: "", //会管人员name
    meetingEquipmentIdsName: "", //设备要求
    meetingEquipmentIds: "", //设备要求
    content: "", //会议内容
    meetingStaffIds: [], //参会人员id
    meetingStaffNames: "", //参会人员姓名
    remindTimeName: "", //会议提醒时间
    remindTime: "", //会议提醒时间
    remindTypes: "", //会议提醒类型
    openSign: 0, //0709 签到码 0819 签到码默认关闭
    signStartTime: "", //0709
    signEndTime: "", //0709
    otherIds: [], //0709
    remindStaffTypeList: [101, 102],
    otherNames: "" //0709
  }
});
const onUpdateValue = (newValue: any) => {
  formOpts.formData.openSign = newValue;
};
const onUpdateSignValue = (newValue: any) => {
  remindChecked.value = newValue;
};
const personList: any = ref([]);
const peoplePopupRef = ref();
const peopleType = ref();
const changePeoplePopup = (val: string) => {
  peopleType.value = val;
  if (val === "联系人") {
    let arr: any = [];
    arr.push({
      name: formOpts.formData.contactStaffName,
      staffId: formOpts.formData.contactStaffId
    });
    personList.value = arr;
    nextTick(() => {
      peoplePopupRef.value?.openDialog();
    });
  } else if (val === "参会") {
    let arr: any = [];
    formOpts.formData.meetingStaffIds.map((v: any, index: number) => {
      arr.push({
        name: formOpts.formData.meetingStaffNames.split(",")[index],
        staffId: v
      });
    });
    personList.value = arr;
    nextTick(() => {
      peoplePopupRef.value?.openDialog();
    });
  } else if (val === "其他人员") {
    if (!!remindChecked.value) {
      // 0709 签到码
      let arr: any = [];
      formOpts.formData.otherIds.map((v: any, index: number) => {
        arr.push({
          name: formOpts.formData.otherNames.split(",")[index],
          staffId: v
        });
      });
      personList.value = arr;
      nextTick(() => {
        peoplePopupRef.value?.openDialog();
      });
    }
  } else if (val === "会管") {
    let arr: any = [];
    arr.push({
      name: formOpts.formData.meetingManagerNames,
      staffId: formOpts.formData.meetingManagerIds
    });
    personList.value = arr;
    if (formOpts.formData.meetingWayType === 102) {
      peoplePopupRef.value?.openDialog();
    } else {
      showToast("线下会议会管由会议室带入");
    }
  }
};

const staffinfo = (val: any) => {
  if (peopleType.value === "联系人") {
    formOpts.formData.contactStaffName = val.value.map((v: any) => v.name).toString();
    formOpts.formData.contactStaffId = val.value.map((v: any) => v.staffId).toString();
  } else if (peopleType.value === "参会") {
    formOpts.formData.meetingStaffNames = val.map((v: any) => v.name).join(",");
    formOpts.formData.meetingStaffIds = val.map((v: any) => v.staffId);
  } else if (peopleType.value === "会管") {
    formOpts.formData.meetingManagerNames = val.value.map((v: any) => v.name).toString();
    formOpts.formData.meetingManagerIds = val.value.map((v: any) => v.staffId).toString();
  } else if (peopleType.value === "其他人员") {
    formOpts.formData.otherNames = val.map((v: any) => v.name).join(",");
    formOpts.formData.otherIds = val.map((v: any) => v.staffId);
  }
};

const companyId = ref();

const onSubmit = () => {
  console.log(formOpts.formData);
  let params = deepClone(formOpts.formData);
  params.companyId = companyId.value;
  params.mettingDate = moment(params.mettingDate).format("YYYY-MM-DD");
  params.startTime = moment(`${params.mettingDate} ${params.mettingTime}`).valueOf();
  params.endTime = moment(`${params.mettingHour} ${params.mettingHourMinute}`).valueOf();
  params.signStartTime = moment(`${params.signStartTime}`).valueOf();
  params.signEndTime = moment(`${params.signEndTime}`).valueOf();
  // 0709 签到码 其他人员勾选 传给后端 负责清空
  if (remindChecked.value) {
    params.remindStaffTypeList = [101, 102, 103];
  } else {
    params.remindStaffTypeList = [101, 102];
    params.otherIds = [];
  }
  if (params.startTime > params.endTime) {
    showToast("会议开始时间不能大于结束时间");
    return;
  }
  meetingRecordAdd(params).then((res: any) => {
    if (res.code === 20000) {
      showToast("会议新建成功");
      router.push(`/h5/metting`);
    }
  });
};
// 会议类型
const showTypePicker = ref(false);
const columnsType = [
  // <!-- 0819会议类型更改 -->
  { text: "内部会议", value: 101 },
  { text: "客户接待", value: 102 }
];
const onConfirmType = (typeOptions: any) => {
  formOpts.formData.typeName = typeOptions.selectedOptions[0]?.text;
  formOpts.formData.type = typeOptions.selectedOptions[0]?.value;
  showTypePicker.value = false;
};
// 预估坐席
const showNumberPicker = ref(false);
const columnsNumber = [
  { text: "小于等于60人", value: 101 },
  { text: "大于60人", value: 102 }
];
const onConfirmNumber = (typeOptions: any) => {
  formOpts.formData.numberName = typeOptions.selectedOptions[0]?.text;
  formOpts.formData.numberId = typeOptions.selectedOptions[0]?.value;
  showNumberPicker.value = false;
  getLineMettingRoomList();
};
// 发起部门
const columsField = {
  text: "name",
  value: "organizeId"
};
const showOrganizeIdPicker = ref(false);
const columnsOrganizeList = ref();
const onConfirmOrganizeId = (selectedOptions: any) => {
  formOpts.formData.organizeName = selectedOptions.selectedOptions[0]?.name;
  formOpts.formData.organizeId = selectedOptions.selectedOptions[0]?.organizeId;
  showOrganizeIdPicker.value = false;
};
const getorganizeList = () => {
  myCompanyOrganizeList().then((res: any) => {
    columnsOrganizeList.value = res?.data.array;
    formOpts.formData.organizeId = userInfo.value.organizeId;
  });
};
getorganizeList();
// 开始时间
const showMDPicker = ref(false);
const years: any = moment().get("year");
const minths: any = moment().get("month") + 1;
const days: any = moment().get("date");
const currentDate = ref([years, minths, days]);
const currentTime = ref([]);
const filter = (type: any, options: any) => {
  if (type === "minute") {
    return options.filter((option: { value: any }) => Number(option.value) % 15 === 0);
  }
  return options;
};
const roomClick = (text: any) => {
  if (text == "会议室") {
    if (formOpts.formData.meetingStartTime && formOpts.formData.meetingEndTime && formOpts.formData.meetingPlaceId) {
      if (columnsRoomList.value.length === 0) {
        showToast("该地点暂无会议室");
      } else {
        showRoomIdPicker.value = true;
      }
    } else {
      showToast("还有信息未填写");
    }
  } else if (text == "视频会议房间") {
    if (formOpts.formData.meetingStartTime && formOpts.formData.meetingEndTime && formOpts.formData.numberId) {
      showLineRoomIdPicker.value = true;
    } else {
      showToast("还有信息未填写");
    }
  }
};
// 开始时间
const onConfirm = () => {
  let newTime = `${currentDate.value.join("-")} ${currentTime.value.join(":")}`;
  // 当前时间   选择的时间
  if (moment().valueOf() > moment(newTime).valueOf()) {
    showToast("开始时间已过");
    return;
  }
  formOpts.formData.mettingDate = currentDate.value.join("-");
  formOpts.formData.mettingTime = currentTime.value.join(":");
  formOpts.formData.mettingDateTime = `${currentDate.value.join("-")} ${currentTime.value.join(":")}`;
  formOpts.formData.meetingStartTime = moment(newTime).valueOf();
  if (formOpts.formData.meetingWayType !== 102) {
    getmeetingRoomChoicelist();
  }
  if (formOpts.formData.meetingWayType !== 101) {
    getLineMettingRoomList();
  }
  showMDPicker.value = false;
};
// 结束时间
const showHIPicker = ref(false);
const currentEndDate = ref([years, minths, days]);
const currentEndTime = ref([]);
const onConfirmHI = () => {
  if (!formOpts.formData.meetingStartTime) {
    showToast("请选择开始时间");
    return;
  }

  let endTime = `${currentEndDate.value.join("-")} ${currentEndTime.value.join(":")}`;
  if (formOpts.formData.meetingStartTime >= moment(endTime).valueOf()) {
    showToast("结束时间不能早于开始时间");
    return;
  }
  formOpts.formData.mettingHour = currentEndDate.value.join("-");
  formOpts.formData.mettingHourMinute = currentEndTime.value.join(":");
  formOpts.formData.mettingHM = `${currentEndDate.value.join("-")} ${currentEndTime.value.join(":")}`;
  let meetingEndTime = `${formOpts.formData.mettingHour} ${formOpts.formData.mettingHourMinute}`;
  formOpts.formData.meetingEndTime = moment(meetingEndTime).valueOf();
  if (formOpts.formData.meetingWayType !== 102) {
    getmeetingRoomChoicelist();
  }
  if (formOpts.formData.meetingWayType !== 101) {
    getLineMettingRoomList();
  }
  showHIPicker.value = false;
};
//签到开始时间
const showSignSTPicker = ref(false);
const showSignEndPicker = ref(false);
const signStartDate = ref([years, minths, days]);
const signStartTime = ref([]);
const signEndtDate = ref([years, minths, days]);
const signEndTime = ref([]);
const disabledSignStartDate = ref();
const disabledSignEndDate = ref();
// 签到开始日期 > 当前日期
const disabledStartDate = () => {
  let year: any = moment().get("year");
  let month: any = moment().get("month");
  let day: any = moment().get("date");
  disabledSignStartDate.value = new Date(year, month, day);
  disabledSignEndDate.value = new Date(year, month, day);
};
// 签到结束日期 > 签到开始日期
const disabledEndDate = () => {
  if (formOpts.formData.signStartTime) {
    let year: any = moment(formOpts.formData.signStartTime).get("year");
    let month: any = moment(formOpts.formData.signStartTime).get("month");
    let day: any = moment(formOpts.formData.signStartTime).get("date");
    let hour: any = moment(formOpts.formData.signStartTime).get("hour");
    let min: any = moment(formOpts.formData.signStartTime).get("minute");
    if (hour === 23 && min === 45) {
      // 当天没有选项 day+1天
      day = moment(formOpts.formData.signStartTime).get("date") + 1;
    }
    disabledSignEndDate.value = new Date(year, month, day);
  }
};

// 签到开始时间 > 当前时间
const signStartFilter = (type: any, options: any, value: any) => {
  let year: any = moment().get("year");
  let month: any = moment().get("month") + 1;
  let day: any = moment().get("date");
  let hour: any = moment().get("hour");
  let min: any = moment().get("minute");
  if (type === "hour") {
    if (
      year === Number(signStartDate.value[0]) &&
      month === Number(signStartDate.value[1]) &&
      day === Number(signStartDate.value[2])
    ) {
      if (min >= 45) {
        return options.filter((option: any) => Number(option.value) >= hour + 1);
      } else {
        return options.filter((option: any) => Number(option.value) >= hour);
      }
    }
  }
  if (type === "minute") {
    // 15分钟一个选项
    options = options.filter((option: any) => Number(option.value) % 15 === 0);
    // 当天
    if (
      year === Number(signStartDate.value[0]) &&
      month === Number(signStartDate.value[1]) &&
      day === Number(signStartDate.value[2])
    ) {
      // 选中的小时 = 当前小时 限制分钟选择
      if (hour === Number(value[0])) {
        if (min < 15) {
          return options.filter((option: any) => Number(option.value) >= 15);
        } else if (min < 30) {
          return options.filter((option: any) => Number(option.value) >= 30);
        } else if (min < 45) {
          return options.filter((option: any) => Number(option.value) >= 45);
        }
      }
    }
  }
  return options;
};
// 签到结束时间 > 签到开始时间
const signEndFilter = (type: any, options: any, value: any) => {
  let year: any = moment().get("year");
  let month: any = moment().get("month") + 1;
  let day: any = moment().get("date");
  let hour: any = moment().get("hour");
  let min: any = moment().get("minute");
  if (formOpts.formData.signStartTime) {
    year = moment(formOpts.formData.signStartTime).get("year");
    month = moment(formOpts.formData.signStartTime).get("month") + 1;
    day = moment(formOpts.formData.signStartTime).get("date");
    hour = moment(formOpts.formData.signStartTime).get("hour");
    min = moment(formOpts.formData.signStartTime).get("minute");
  }
  if (type === "hour") {
    if (
      year === Number(signEndtDate.value[0]) &&
      month === Number(signEndtDate.value[1]) &&
      day === Number(signEndtDate.value[2])
    ) {
      if (min >= 45) {
        return options.filter((option: any) => Number(option.value) >= hour + 1);
      } else {
        return options.filter((option: any) => Number(option.value) >= hour);
      }
    }
  }
  if (type === "minute") {
    options = options.filter((option: any) => Number(option.value) % 15 === 0);
    if (
      year === Number(signEndtDate.value[0]) &&
      month === Number(signEndtDate.value[1]) &&
      day === Number(signEndtDate.value[2])
    ) {
      if (hour === Number(value[0])) {
        if (min < 15) {
          return options.filter((option: any) => Number(option.value) >= 15);
        } else if (min < 30) {
          return options.filter((option: any) => Number(option.value) >= 30);
        } else if (min < 45) {
          return options.filter((option: any) => Number(option.value) >= 45);
        }
      }
    }
  }
  return options;
};
//签到 时间
const onSignConfirm = () => {
  formOpts.formData.signStartTime = `${signStartDate.value.join("-")} ${signStartTime.value.join(":")}`;
  disabledEndDate();
  showSignSTPicker.value = false;
};
const onSignEndConfirm = () => {
  if (!formOpts.formData.signStartTime) {
    showToast("请选择签到开始时间");
    return;
  }
  let newSignEndTime = `${signEndtDate.value.join("-")} ${signEndTime.value.join(":")}`;
  if (moment(formOpts.formData.signStartTime).valueOf() >= moment(newSignEndTime).valueOf()) {
    showToast("结束时间不能早于开始时间");
    return;
  }
  formOpts.formData.signEndTime = newSignEndTime;
  showSignEndPicker.value = false;
};
// 提醒人员
const remindChecked = ref(false);
// 会议地点
const columsmeetingPlaceId = {
  text: "placeName",
  value: "meetingPlaceId"
};
const showmeetingPlaceIdPicker = ref(false);
const columnsmeetingPlaceList = ref();
const onConfirmmeetingPlaceId = (selectedOptions: any) => {
  formOpts.formData.meetingPlaceIdName = selectedOptions.selectedOptions[0]?.placeName;
  formOpts.formData.meetingPlaceId = selectedOptions.selectedOptions[0]?.meetingPlaceId;
  getmeetingRoomChoicelist();
  showmeetingPlaceIdPicker.value = false;
  formOpts.formData.meetingRoomNames = null;
  formOpts.formData.meetingRoomId = null;
};
// 会议地点list
const getmeetingPlaceList = () => {
  meetingPlaceList({ page: 1, size: 99999 }).then((res: any) => {
    columnsmeetingPlaceList.value = res?.data.array;
  });
};
// 视频会议房间列表
const showLineRoomIdPicker = ref(false);
const lineRoomList = ref();
const onConfirmLineRoomId = (selectedOptions: any) => {
  if (selectedOptions.selectedOptions[0]?.name) {
    formOpts.formData.lineMeetingRoomName = `${selectedOptions.selectedOptions[0]?.name}`;
    formOpts.formData.lineMeetingRoomId = selectedOptions.selectedOptions[0]?.lineMeetingRoomId;
  }
  showLineRoomIdPicker.value = false;
};
const getLineMettingRoomList = async () => {
  let params = deepClone({
    meetingStartTime: formOpts.formData.meetingStartTime,
    meetingEndTime: formOpts.formData.meetingEndTime,
    number: formOpts.formData.numberId // 人数id
  });
  if (params.meetingStartTime && params.meetingEndTime && params.number) {
    let res = await lineMeetingRoomList(params);
    lineRoomList.value = res.data.array;
    lineRoomList.value.forEach((item: any) => {
      if (item.used === 1) {
        item.disabled = true;
      }
    });
  }
};
// 会议室列表
const showRoomIdPicker = ref(false);
const columnsRoomList = ref();
const checkedRoom: any = ref([]); // 选中的会议室list
const mettingRoomNames: any = ref([]); // 会议室names
const meetingRoomIds: any = ref([]); // 会议室ids
const onConfirmRoomId = () => {
  mettingRoomNames.value = [];
  meetingRoomIds.value = [];
  columnsRoomList.value.map((v: any) => {
    if (checkedRoom.value.includes(v.meetingRoomId)) {
      mettingRoomNames.value.push(v.floor + " " + v.name);
      meetingRoomIds.value.push(v.meetingRoomId);
    }
  });
  formOpts.formData.meetingRoomNames = mettingRoomNames.value;
  formOpts.formData.meetingRoomIds = meetingRoomIds.value;
  if (meetingRoomIds.value) {
    changeRoom(meetingRoomIds.value);
  }
  showRoomIdPicker.value = false;
};

const getmeetingRoomChoicelist = () => {
  let params = deepClone({
    meetingStartTime: formOpts.formData.meetingStartTime,
    meetingEndTime: formOpts.formData.meetingEndTime,
    meetingPlaceId: formOpts.formData.meetingPlaceId
  });
  if (params.meetingStartTime && params.meetingEndTime && params.meetingPlaceId) {
    formOpts.formData.meetingRoomId = null;
    meetingRoomChoicelist(params).then((res: any) => {
      res.data.array.map((v: any) => {
        if (v.status === 1) {
          v.disabled = true;
        }
      });
      columnsRoomList.value = res.data.array;
    });
  }
};
// 会议方式
const showWayTypePicker = ref(false);
const columnsWayType = [
  { text: "线下会议", value: 101 },
  { text: "视频会议 ", value: 102 },
  { text: "线下+视频会议", value: 103 }
];
const onConfirmWayType = (wayTypeOption: any) => {
  formOpts.formData.meetingWayTypeName = wayTypeOption.selectedOptions[0]?.text;
  formOpts.formData.meetingWayType = wayTypeOption.selectedOptions[0]?.value;
  showWayTypePicker.value = false;
  formOpts.formData.meetingRoomId = null;
  formOpts.formData.meetingRoomName = null;
  formOpts.formData.meetingManagerIds = null;
  formOpts.formData.meetingManagerNames = null;
};
// 设备要求
const openEqu = () => {
  if (formOpts.formData.meetingPlaceId) {
    showEquPicker.value = true;
  } else {
    showToast("请选择会议室");
  }
};
const showEquPicker = ref(false);
const columnsEquList = ref();
const checked: any = ref([]);
const onConfirmEqu = () => {
  let arr: any = [];
  columnsEquList.value.map((v: any) => {
    if (checked.value.includes(v.meetingEquipmentId)) {
      arr.push(v.name);
    }
  });
  formOpts.formData.meetingEquipmentIdsName = arr.join(",");
  formOpts.formData.meetingEquipmentIds = checked.value;
  showEquPicker.value = false;
};
const managerName = ref(); // 会管人员name
const managerId = ref(); // 会管人员id
const mettEqu: any = ref([]); // 设备

const changeRoom = (data: any) => {
  managerName.value = [];
  managerId.value = [];
  mettEqu.value = [];
  formOpts.formData.meetingEquipmentIds = [];
  formOpts.formData.meetingEquipmentIdsName = "";
  data.map((data: any) => {
    // 当前地点下的全部会议室 columnsRoomList
    columnsRoomList.value.map((item: any) => {
      if (item.meetingRoomId === data) {
        console.log(item);
        // 获取会议设备的唯一标识符
        const equipmentIds = Array.from(new Set(item.meetingEquipments.map((equipments: any) => equipments.meetingEquipmentId)));
        // 根据唯一标识符获取对应的会议设备对象
        const meetingEquipments = equipmentIds.map(meetingEquipmentId => {
          return item.meetingEquipments.find((equipments: any) => equipments.meetingEquipmentId === meetingEquipmentId);
        });
        // 移除已存在的会议设备对象
        mettEqu.value = mettEqu.value.filter((existingEquipment: any) => {
          return !meetingEquipments.some(
            (newEquipment: any) => newEquipment.meetingEquipmentId === existingEquipment.meetingEquipmentId
          );
        });
        // 新的会议设备对象添加到mettEqu数组中
        mettEqu.value.push(...meetingEquipments);
        item.managerList.forEach((res: any) => {
          managerName.value.push(res.meetingStaffName);
          managerId.value.push(res.meetingStaffId);
        });
      }
    });
  });
  columnsEquList.value = mettEqu.value;
  formOpts.formData.meetingManagerNames = managerName.value;
  formOpts.formData.meetingManagerIds = managerId.value;
};
// 参会人员
const showRemindPicker = ref(false);
const columnsRemindType: any = [
  { text: "无", value: "" },
  { text: "开始前5分钟 ", value: 101 },
  { text: "开始前30分钟", value: 102 },
  { text: "开始前1小时 ", value: 103 }
];
const onConfirmRemindTType = (selectedOptions: any) => {
  console.log(selectedOptions);
  formOpts.formData.remindTimeName = selectedOptions.selectedOptions[0]?.text;
  formOpts.formData.remindTime = selectedOptions.selectedOptions[0]?.value;
  showRemindPicker.value = false;
};

const getCominfo = () => {
  getInfo().then((res: any) => {
    if (res?.code === 20000) {
      companyId.value = res.data.companyId;
    }
  });
};
onMounted(() => {
  disabledStartDate();
  getCominfo();
  getmeetingPlaceList();
});
</script>

<style scoped lang="scss">
.van-form {
  padding-bottom: 120px;
}
.h5-metting-add {
  height: 100vh;
  padding-bottom: 200px;
  display: flex;
  flex-direction: column;
  position: relative;
  .w750 {
    width: 750px;
  }
  .mb190 {
    margin-bottom: 240px;
  }
  .operation {
    width: 100%;
    height: 150px;
    background: #fff;
    border-top: 1px solid #f2f2f5;
    position: fixed;
    bottom: 0;
    padding: 23px 40px;
    text-align: center;
    .submit {
      width: 326px;
      height: 96px;
      background: $primary-default-color;
      color: #fff;
      margin-left: 18px;
      font-size: 34px;
    }
    .cancel {
      width: 326px;
      font-size: 34px;
      height: 96px;
    }
  }
  .equPicker {
    padding: 0 60px;
  }
  .division {
    background: #ebebeb;
    height: 20px;
  }
  :deep(.signRemind) {
    background: #f2f2f5;
  }
  :deep(.van-cell-group--inset) {
    margin: 0;
    padding: 0 var(--van-cell-group-inset-padding);
  }
}
</style>
