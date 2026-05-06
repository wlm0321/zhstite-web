<template>
  <div>
    <dialogCom v-bind="DialogProps" ref="mettingInfoDialog" :width="'700px'" :customClass="'mettingInfoDialog'" @cancel="cancel">
      <div class="mettingRecordInfo">
        <t-form ref="TFormDemo" v-model="formOpts.ref" :formOpts="formOpts" :widthSize="2">
          <template #organizeId="{ scope }"> {{ scope }}</template>
          <template #lineMeetingRoomName>
            <div style="width: 100%">
              <el-input v-model="formOpts.formData.lineMeetingRoomName" readonly />
              <div v-if="formOpts.formData?.holdUrl">
                <span class="mettingurl mr10">主持人：{{ formOpts.formData?.holdUrl }}</span>
                <span class="clone mr10" @click="copy('hold')">复制</span>
                <span class="join" @click="join('hold')">入会</span>
              </div>
              <div>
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
      </div>
    </dialogCom>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive } from "vue";
import dialogCom from "@/components/dialog/index.vue";
import { meetingRecordInfo } from "@/api/workbench/metting";
import moment from "moment";
const { proxy } = getCurrentInstance() as any;
const $ElMessage = proxy.$ElMessage;

const DialogProps = { title: "会议详情", footer: false };
interface personFrom {
  id: null | number;
}
const props = withDefaults(defineProps<Partial<personFrom>>(), {
  id: null
});

// 复制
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
// 加入会议
const join = (item: any) => {
  if (item === "hold") {
    window.open(formOpts.formData.holdUrl, "_blank");
  } else {
    window.open(formOpts.formData.inUrl, "_blank");
  }
};

const mettingInfoDialog = ref();
const openDialog = async () => {
  await getmeetingRecordInfo();
};
const cancel = () => {};
defineExpose({ openDialog });

// 获取ref
const TFormDemo: any = ref<HTMLElement | null>(null);
const formOpts: any = reactive({
  ref: null,
  formData: {
    title: "",
    MeetingTypeIntro: "",
    organizeName: "",
    contactStaffName: "",
    startTime: "",
    meetingWayType: null,
    meetingWayTypeName: "",
    holdUrl: null,
    inUrl: null,
    openSign: 0,
    remindStaffTypeList: [],
    otherNames: []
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
  meetingRecordInfo({ meetingRecordId: props.id }).then((res: any) => {
    if (res.code === 20000) {
      formOpts.formData = res.data;
      nextTick(() => {
        mettingInfoDialog.value?.openDialog();
      });
      formOpts.formData.startTime = res.data.startTime ? moment(res.data.startTime).format("YYYY-MM-DD HH:mm") : "";
      formOpts.formData.endTime = res.data.endTime ? moment(res.data.endTime).format("YYYY-MM-DD HH:mm") : "";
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
      formOpts.formData.meetingRoomName =
        formOpts.formData?.meetingRoomList?.map((item: any) => item.floor + " " + item.name) || [];
      //其他人员
      formOpts.formData.otherNames = formOpts.formData?.otherList?.map((item: any) => item.meetingStaffName) || [];
    }
  });
};
</script>
<style scoped lang="scss">
:deep(.mettingInfoDialog) {
  z-index: 9999;
}

.mettingRecordInfo {
  width: 100%;
  height: 100%;
  background: #fff;
  border-radius: 6px;
  padding: 20px 20px 20px 0px;
  .w80 {
    width: 80%;
  }
  .mettingurl {
    margin-top: 10px;
    width: 270px;
    overflow: hidden;
    text-overflow: ellipsis;
    white-space: nowrap;
    height: 12px;
    font-family: PingFangSC, PingFang SC;
    font-weight: 400;
    font-size: 12px;
    color: #333333;
    line-height: 12px;
    text-align: left;
    font-style: normal;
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
