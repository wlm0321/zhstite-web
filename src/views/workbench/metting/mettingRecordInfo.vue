<template>
  <div class="mettingRecordInfo">
    <breadcrumb
      class="mb40 ml20"
      :breadcrumbList="breadcrumbList"
      :breadcrumbTitle="breadcrumbTitle"
      @tab-back="tabBack"
    ></breadcrumb>
    <t-form class="w80" ref="TFormDemo" v-model="formOpts.ref" :formOpts="formOpts" :widthSize="2">
      <template #organizeId="{ scope }"> {{ scope }}</template>
      <template #lineMeetingRoomName>
        <div style="width: 100%">
          <el-input v-model="formOpts.formData.lineMeetingRoomName" readonly />
          <div v-if="formOpts.formData?.holdUrl">
            <span class="mettingurl mr10">主持人：{{ formOpts.formData?.holdUrl }}</span>
            <span class="clone mr10" @click="copy('hold')">复制</span>
            <span class="join" @click="join('hold')">入会</span>
          </div>
          <div v-if="formOpts.formData?.inUrl">
            <span class="mettingurl mr10">参会人：{{ formOpts.formData?.inUrl }}</span>
            <span class="clone mr10" @click="copy('in')">复制</span>
            <span class="join" @click="join('in')">入会</span>
          </div>
        </div>
      </template>
      <!-- 签到码 -->
      <template #openSign>
        <el-switch :model-value="!!formOpts.formData?.openSign" />
      </template>
      <template #remindStaffTypeList>
        <el-checkbox-group v-model="formOpts.formData.remindStaffTypeList" :disabled="true" class="flex-box flex1 flex-ver-v">
          <el-checkbox label="参会人员" class="mr0" :value="101" />
          <el-checkbox label="会管人员" class="mr0" :value="102" />
          <el-checkbox label="其他人员" class="mr0" :value="103" />
          <div v-if="formOpts.formData?.remindStaffTypeList?.includes(103)" class="others">
            <el-input v-model="formOpts.formData.otherNames" readonly type="textarea" placeholder="请选择人员"></el-input>
          </div>
        </el-checkbox-group>
      </template>
    </t-form>
    <div class="ml20">
      <el-button
        v-if="formOpts.formData.MeetingStatusIntro == '即将开始' || formOpts.formData.MeetingStatusIntro == '未开始'"
        @click="revoke"
        type="danger"
        >取消会议</el-button
      >
    </div>
    <dialogCom v-bind="delDialogProps" ref="delDialog" :customClass="'delDialog'" @submit="deleteSubmit" title="取消会议">
      <div class="delText flx-center">是否取消该会议？</div>
    </dialogCom>
  </div>
</template>

<script setup lang="ts">
import dialogCom from "@/components/dialog/index.vue";
import { ref, reactive } from "vue";
import { parseTime } from "@/utils";
import moment from "moment";
import { meetingRecordInfo, meetingRecordCancel } from "@/api/workbench/metting";
const { proxy } = getCurrentInstance() as any;
const $ElMessage = proxy.$ElMessage;
import { useRouter, useRoute } from "vue-router";
const router = useRouter();
const route = useRoute();
const routePath = ref();
routePath.value = route.path.split("/");
const breadcrumbTitle = ref("返回");
const breadcrumbList = reactive([
  { name: "会议管理", path: `/${routePath.value[1]}/metting` },
  { name: "会议列表", path: `/${routePath.value[1]}/metting/mettingRecord` },
  { name: "会议详情", path: "" }
]);
const tabBack = () => {
  // router.push(val.path);
  router.push(breadcrumbList[1].path);
};

const copy = async (item: any) => {
  let text = "";
  if (item === "hold") {
    text = formOpts.formData.holdUrl;
  } else {
    text = formOpts.formData.inUrl;
  }
  navigator.clipboard.writeText(text).then(() => {
    $ElMessage.success({ message: "复制成功" });
  });
};
const join = (item: any) => {
  if (item === "hold") {
    window.open(formOpts.formData.holdUrl, "_blank");
  } else {
    window.open(formOpts.formData.inUrl, "_blank");
  }
};

const meetingRecordId = ref();
meetingRecordId.value = route.query.id;
// 获取ref
const TFormDemo: any = ref<HTMLElement | null>(null);
const formOpts: any = reactive({
  ref: null,
  formData: {
    title: "",
    MeetingTypeIntro: "",
    organizeName: "",
    contactStaffName: "",
    startTime: ""
  },
  fieldList: [
    {
      label: "会议类型",
      value: "MeetingTypeIntro",
      type: "input",
      comp: "el-input",
      bind: { readonly: true },
      placeholder: " "
    },
    { label: "会议主题", type: "input", comp: "el-input", bind: { readonly: true }, placeholder: " ", value: "title" },
    { label: "发起部门", type: "input", comp: "el-input", bind: { readonly: true }, placeholder: " ", value: "organizeName" },
    { label: "联系人", type: "input", comp: "el-input", bind: { readonly: true }, placeholder: " ", value: "contactStaffName" },
    { label: "会议开始时间", type: "input", comp: "el-input", bind: { readonly: true }, placeholder: " ", value: "startTime" },
    {
      label: "会议结束时间",
      type: "input",
      comp: "el-input",
      bind: { readonly: true },
      placeholder: " ",
      value: "endTime"
    },
    {
      label: "会议地点",
      type: "input",
      comp: "el-input",
      bind: { readonly: true },
      placeholder: " ",
      value: "meetingPlaceName"
    },
    { label: "会议室", type: "input", comp: "el-input", bind: { readonly: true }, placeholder: " ", value: "meetingRoomName" },
    {
      label: "会议方式",
      type: "input",
      comp: "el-input",
      bind: { readonly: true },
      placeholder: " ",
      value: "MeetingWayTypeIntro",
      widthSize: 1
    },
    {
      label: "视频会议房间",
      value: "lineMeetingRoomName",
      widthSize: 1,
      slotName: "lineMeetingRoomName"
    },
    {
      label: "会管人员",
      type: "input",
      comp: "el-input",
      bind: { readonly: true },
      placeholder: " ",
      value: "meetingManagerName"
    },
    {
      label: "设备要求",
      type: "input",
      comp: "el-input",
      bind: { readonly: true },
      placeholder: " ",
      value: "meetingEquipments"
    },
    {
      label: "会议内容",
      type: "textarea",
      comp: "el-input",
      bind: { readonly: true, autosize: { minRows: 1, maxRows: 4 }, resize: "none" },
      placeholder: " ",
      value: "content",
      widthSize: 1
    },
    {
      label: "参会人员",
      type: "textarea",
      comp: "el-input",
      bind: { readonly: true, autosize: { minRows: 1, maxRows: 4 }, resize: "none" },
      placeholder: " ",
      value: "meetingStaffs",
      widthSize: 1
    },
    {
      label: "启用签到码",
      value: "openSign",
      slotName: "openSign",
      widthSize: 1
    },
    {
      label: "签到开始时间",
      type: "input",
      comp: "el-input",
      bind: { readonly: true },
      placeholder: " ",
      value: "signStartTime"
    },
    {
      label: "签到结束时间",
      type: "input",
      comp: "el-input",
      bind: { readonly: true },
      placeholder: " ",
      value: "signEndTime"
    },
    {
      label: "提醒人员",
      value: "remindStaffTypeList",
      widthSize: 1,
      slotName: "remindStaffTypeList"
    },
    {
      label: "会议提醒",
      type: "input",
      comp: "el-input",
      bind: { readonly: true },
      placeholder: " ",
      value: "MeetingRemindTimeIntro"
    }
  ]
});
const getmeetingRecordInfo = () => {
  meetingRecordInfo({ meetingRecordId: meetingRecordId.value }).then((res: any) => {
    if (res.code === 20000) {
      formOpts.formData = res.data;
      formOpts.formData.startTime = parseTime(res.data.startTime, "{y}-{m}-{d} {h}:{i}");
      formOpts.formData.endTime = parseTime(res.data.endTime, "{y}-{m}-{d} {h}:{i}");
      formOpts.formData.signStartTime = res.data.signStartTime ? moment(res.data.signStartTime).format("YYYY-MM-DD HH:mm") : "";
      formOpts.formData.signEndTime = res.data.signEndTime ? moment(res.data.signEndTime).format("YYYY-MM-DD HH:mm") : "";
      if (res.data.meetingEquipments) {
        formOpts.formData.meetingEquipments = res.data.meetingEquipments.map((v: any) => v.name).toString();
      }
      formOpts.formData.meetingStaffs = res.data.meetingStaffs.map((v: any) => v.meetingStaffName).toString();
      formOpts.formData.meetingManagerName = res.data.managerList?.map((v: any) => v.meetingStaffName).toString();
      formOpts.formData.meetingWayType = res.data.meetingWayType;
      formOpts.formData.meetingWayTypeName = res.data.meetingWayTypeName === 101 ? "线下会议" : "视频会议";
      formOpts.formData.holdUrl = res.data.holdUrl;
      formOpts.formData.inUrl = res.data.inUrl;

      if (res.data.MeetingRemindTimeIntro && res.data.MeetingRemindTimeIntro !== "无") {
        formOpts.formData.MeetingRemindTimeIntro = "开始前" + res.data.MeetingRemindTimeIntro;
      }
      if (formOpts.formData.meetingWayType === 101) {
        // 线下会议
        formOpts.fieldList[9].isHideItem = true;
        formOpts.fieldList[6].isHideItem = false;
        formOpts.fieldList[7].isHideItem = false;
        formOpts.fieldList[10].isHideItem = false;
        formOpts.fieldList[11].isHideItem = false;
      } else if (formOpts.formData.meetingWayType === 102) {
        // 线上会议
        formOpts.fieldList[9].isHideItem = false;
        formOpts.fieldList[6].isHideItem = true;
        formOpts.fieldList[7].isHideItem = true;
        formOpts.fieldList[10].isHideItem = true;
        formOpts.fieldList[11].isHideItem = true;
      } else {
        formOpts.fieldList[6].isHideItem = false;
        formOpts.fieldList[9].isHideItem = false;
        formOpts.fieldList[7].isHideItem = false;
        formOpts.fieldList[10].isHideItem = false;
        formOpts.fieldList[11].isHideItem = false;
      }
      // 开启签到码
      if (formOpts.formData.openSign === 1) {
        formOpts.fieldList[15].isHideItem = false;
        formOpts.fieldList[16].isHideItem = false;
        // formOpts.fieldList[17].isHideItem = false;
        // formOpts.fieldList[18].isHideItem = false;
      } else {
        // 未开启签到码
        formOpts.fieldList[15].isHideItem = true;
        formOpts.fieldList[16].isHideItem = true;
        // formOpts.fieldList[17].isHideItem = true;
        // formOpts.fieldList[18].isHideItem = true;
      }
      // formOpts.formData.meetingRoomName = res.data?.meetingRoom?.floor + " " + res.data?.meetingRoom?.name;
      formOpts.formData.meetingRoomName = res.data?.meetingRoomList?.map((item: any) => item.floor + " " + item.name) || [];
      //其他人员
      formOpts.formData.otherNames = formOpts.formData?.otherList?.map((item: any) => item.meetingStaffName) || [];
    }
  });
};
const revoke = async () => {
  if (formOpts.formData.meetingRecordId) {
    delDialog.value?.openDialog();
  }
};
const delDialog = ref();
const delDialogProps = { footer: true };
const deleteSubmit = async () => {
  let postData = {
    meetingRecordId: meetingRecordId.value
  };
  let res = await meetingRecordCancel(postData);
  if (res.code === 20000) {
    $ElMessage.success({ message: "操作成功" });
    delDialog.value.dialogVisible = false;
    router.push(breadcrumbList[1].path);
  }
};

onMounted(() => {
  getmeetingRecordInfo();
});
</script>
<style scoped lang="scss">
.mettingRecordInfo {
  width: 100%;
  height: 100%;
  background: #fff;
  border-radius: 6px;
  .w80 {
    width: 80%;
  }
  .clone {
    cursor: pointer;
    height: 12px;
    font-family: PingFangSC, PingFang SC;
    font-weight: 400;
    font-size: 12px;
    color: #999999;
    line-height: 12px;
    text-align: left;
    font-style: normal;
  }
  .join {
    cursor: pointer;
    height: 12px;
    font-family: PingFangSC, PingFang SC;
    font-weight: 400;
    font-size: 12px;
    color: #004a9a;
    line-height: 12px;
    text-align: left;
    font-style: normal;
  }
  .others {
    width: 80%;
    ::-webkit-scrollbar {
      width: 0; /* 隐藏滚动条 */
      height: 0;
    }
  }
}
</style>
