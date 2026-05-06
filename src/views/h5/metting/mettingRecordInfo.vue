<template>
  <div class="h5-mettingRecordInfo">
    <div class="signTime" v-if="route.path === '/h5/signMeeting' && signTimeShow">当前时间不在签到范围内，无法签到</div>
    <van-form @touchmove="handleTouch">
      <van-cell-group inset class="mb190 form_group">
        <van-field label="会议类型" v-model="formOpts.formData.MeetingTypeIntro" readonly />
        <van-field label="会议主题" v-model="formOpts.formData.title" readonly type="textarea" autosize />
        <van-field label="发起部门" v-model="formOpts.formData.organizeName" readonly />
        <van-field label="联系人" v-model="formOpts.formData.contactStaffName" readonly />
        <van-field label="开始时间" v-model="formOpts.formData.startTime" readonly />
        <van-field label="结束时间" v-model="formOpts.formData.endTime" readonly />
        <div v-if="formOpts.formData.meetingWayType !== 101" class="lineRoom">
          <div v-if="formOpts.formData?.holdUrl || formOpts.formData?.inUrl" class="lineRoom-head">视频会议房间</div>
          <div v-if="formOpts.formData?.holdUrl" class="lineRoom-text flex-box flex-between">
            <span>主持人：{{ formOpts.formData.holdUrl }}</span>
            <div class="flex-box flex-ver">
              <span
                style="color: #004a9a"
                @click="rouseApp(formOpts.formData.holdUrl)"
                v-if="(formOpts.formData.status !== 104 || formOpts.formData.status !== 105) && formOpts.formData.holdUrl"
                >入会</span
              >
              <svgIcon v-if="formOpts.formData.holdUrl" @click="copy('hold')" icon-class="icon-copy" class="icon-copy"></svgIcon>
            </div>
          </div>
          <div v-if="formOpts.formData?.inUrl" class="lineRoom-text flex-box flex-between">
            <span>参会人：{{ formOpts.formData.inUrl }}</span>
            <div class="flex-box flex-ver">
              <span
                style="color: #004a9a"
                @click="rouseApp(formOpts.formData.inUrl)"
                v-if="(formOpts.formData.status !== 104 || formOpts.formData.status !== 105) && formOpts.formData.inUrl"
                >入会</span
              >
              <svgIcon v-if="formOpts.formData.inUrl" @click="copy('in')" icon-class="icon-copy" class="icon-copy"></svgIcon>
            </div>
          </div>
        </div>
        <van-field
          v-if="formOpts.formData.meetingWayType !== 102"
          label="会议地点"
          v-model="formOpts.formData.meetingPlaceName"
          readonly
        />
        <van-field
          v-if="formOpts.formData.meetingWayType !== 102"
          label="会议室"
          v-model="formOpts.formData.meetingRoomName"
          readonly
        />
        <van-field label="会议方式" v-model="formOpts.formData.MeetingWayTypeIntro" readonly />
        <van-field label="会管人员" v-model="formOpts.formData.managerList" readonly />
        <van-field
          v-if="formOpts.formData.meetingWayType !== 102"
          label="设备要求"
          v-model="formOpts.formData.meetingEquipments"
          readonly
        />
        <van-field label="会议内容" rows="3" label-align="top" type="textarea" v-model="formOpts.formData.content" readonly />
        <van-field
          label="参会人员"
          rows="3"
          label-align="top"
          type="textarea"
          v-model="formOpts.formData.meetingStaffs"
          readonly
        />
        <van-field label="启用签到码" readonly>
          <template #extra>
            <van-switch active-color="#004A9A" size="20px" disabled :model-value="!!formOpts.formData.openSign" />
          </template>
        </van-field>
        <van-field
          v-if="formOpts.formData.openSign === 1"
          label="签到开始时间"
          v-model="formOpts.formData.signStartTime"
          readonly
        />
        <van-field
          v-if="formOpts.formData.openSign === 1"
          label="签到结束时间"
          v-model="formOpts.formData.signEndTime"
          readonly
        />
        <van-field label="签到码" @click="checkSignCode" readonly v-if="!!formOpts.formData.openSign" is-link>
          <template #button>
            <span class="signText">查看</span>
          </template>
        </van-field>
        <van-field label="签到人员" v-if="!!formOpts.formData.openSign" readonly is-link @click="checkSignStaff">
          <template #button>
            <span class="signText">{{ formOpts.formData.signNum || 0 }}/{{ formOpts.formData.signTotal || 0 }}</span>
          </template>
        </van-field>
        <!-- 提醒人员 -->
        <van-field readonly label="提醒人员" class="signRemind"> </van-field>
        <van-field readonly label="参会人员">
          <template #extra>
            <van-switch active-color="#004A9A" size="20px" disabled v-model="checked" />
          </template>
        </van-field>
        <van-field readonly label="会管人员">
          <template #extra>
            <van-switch active-color="#004A9A" size="20px" disabled v-model="checked" />
          </template>
        </van-field>
        <van-field
          v-model="formOpts.formData.otherNames"
          name="otherNames"
          readonly
          label-align="top"
          rows="2"
          type="textarea"
          label=""
        >
          <template #label>
            <div class="flex-box flex-between flex-ver-v w100Per">
              <label class="van-field__label label">其他人员</label>
              <van-switch
                active-color="#004A9A"
                size="20px"
                disabled
                :model-value="formOpts.formData.remindStaffTypeList?.includes(103)"
              />
            </div>
          </template>
        </van-field>
        <van-field label="提醒时间" v-model="formOpts.formData.MeetingRemindTimeIntro" readonly />
      </van-cell-group>
      <div
        class="operation flex-box flex-ver"
        v-if="
          (route.path === '/h5/metting/mettingRecordInfo' && formOpts.formData.MeetingStatusIntro === '未开始') ||
          formOpts.formData.MeetingStatusIntro === '即将开始'
        "
      >
        <!-- <van-button class="cancel" @click="toBack()" round> 返回 </van-button> -->
        <van-button
          class="submit"
          v-if="formOpts.formData.MeetingStatusIntro === '未开始' || formOpts.formData.MeetingStatusIntro === '即将开始'"
          round
          @click="revoke"
        >
          撤销
        </van-button>
        <van-button class="submit" v-if="formOpts.formData.MeetingStatusIntro === '已撤销'" @click="del" round> 删除 </van-button>
      </div>
      <div
        v-if="route.path === '/h5/signMeeting' && signBtnShow"
        class="operation signIn flex-box flex-ver"
        :class="signTimeShow ? 'forbiddenGesture' : ''"
      >
        <div class="signIn_btn" :class="signTimeShow ? 'forbiddenGesture' : ''" round @click="meetSign">签到</div>
      </div>
    </van-form>
    <van-dialog v-model:show="signCodeShow" class="signCodeDialog">
      <template #title>
        <div class="">
          <span>签到码</span>
          <van-icon name="cross" class="cross_icon" @click="signCodeShow = false" />
        </div>
      </template>
      <signCode v-model:codeUrl="codeUrl" ref="signCodeRef"></signCode>
      <template #footer>
        <div class="sign_saveBtn" @click="saveSignImage">保存图片</div>
      </template>
    </van-dialog>
  </div>
</template>

<script setup lang="ts">
import { ref } from "vue";
import { showToast } from "vant";
import { showConfirmDialog } from "vant";
import {
  meetingRecordh5Info,
  meetingRecordH5Cancel,
  meetingRecordH5Delete,
  meetingSignRecordSign,
  meetingSignRecordSignInfo
} from "@/api/H5/metting";
import signCode from "./components/signCode.vue";
import { useRouter, useRoute } from "vue-router";
const router = useRouter();
import { openOtherApp } from "@/utils/is";
import moment from "moment";
const route = useRoute();
const signTimeShow = ref(false); //签到时间 是否过时
const meetingRecordId = ref(route.query.id);
const checked = ref(true);

const formOpts: any = reactive({
  formData: {
    MeetingTypeIntro: "",
    title: "",
    organizeName: "",
    contactStaffName: "",
    startTime: "",
    meetingLength: "",
    meetingPlaceName: "",
    meetingRoomName: "",
    MeetingWayTypeIntro: "",
    managerList: "",
    meetingEquipments: "",
    content: "",
    meetingStaffs: "",
    MeetingRemindTimeIntro: "",
    MeetingStatusIntro: "",
    holdUrl: "",
    inUrl: "",
    openSign: 0,
    signStartTime: "",
    signEndTime: "",
    otherNames: ""
  }
});
//唤醒app
const rouseApp = (val: any) => {
  openOtherApp(val);
};
// 签到码查看
const signCodeRef = ref();
const codeUrl = ref();
const signCodeShow = ref(false);
const checkSignCode = () => {
  codeUrl.value = formOpts.formData.signUrl;
  nextTick(() => {
    signCodeShow.value = true;
  });
};
const saveSignImage = () => {
  signCodeRef.value?.downLoadUrl();
};
const signBtnShow = ref(true); //签到按钮
const getmeetingRecordInfo = async () => {
  let routeName = route.path;
  if (routeName === "/h5/metting/mettingRecordInfo") {
    //会议详情
    meetingRecordh5Info({ meetingRecordId: meetingRecordId.value }).then((res: any) => {
      if (res.code === 20000) {
        resData(res.data);
      }
    });
  } else {
    //签到详情 接口不一样 页面一样
    let postData = {
      id: route.query.id
    };
    let res = await meetingSignRecordSignInfo(postData);
    if (res.code === 20000) {
      resData(res.data);
    } else {
      //不是签到人员
      if (res.code === 60100) {
        signBtnShow.value = false;
        showToast("您不是签到人员，无法签到");
      }
    }
  }
};
//赋值
const resData = (row: any) => {
  formOpts.formData = row;
  formOpts.formData.startTime = row.startTime ? moment(formOpts.formData.startTime).format("YYYY-MM-DD HH:mm") : "";
  formOpts.formData.endTime = row.endTime ? moment(formOpts.formData.endTime).format("YYYY-MM-DD HH:mm") : "";
  formOpts.formData.signStartTime = row.signStartTime ? moment(formOpts.formData.signStartTime).format("YYYY-MM-DD HH:mm") : "";
  formOpts.formData.signEndTime = row.signEndTime ? moment(formOpts.formData.signEndTime).format("YYYY-MM-DD HH:mm") : "";
  if (row.meetingEquipments) {
    formOpts.formData.meetingEquipments = row.meetingEquipments.map((item: any) => item.name);
  }
  formOpts.formData.meetingStaffs = row.meetingStaffs?.map((item: any) => item.meetingStaffName).toString();
  formOpts.formData.otherNames = row.otherList?.map((item: any) => item.meetingStaffName).toString();
  if (row.MeetingRemindTimeIntro && row.MeetingRemindTimeIntro !== "无") {
    formOpts.formData.MeetingRemindTimeIntro = "开始前" + row.MeetingRemindTimeIntro;
  }
  formOpts.formData.managerList = row.managerList?.map((item: any) => item.meetingStaffName).join(",");
  formOpts.formData.meetingRoomName = row.meetingRoomList
    ?.map((meetI: any) => (meetI.floor || "") + " " + (meetI.name || ""))
    .toString();
  if (moment().valueOf() < moment(row.signStartTime).valueOf() || moment().valueOf() > moment(row.signEndTime).valueOf()) {
    // 如果当前时间小于签到开始时间或大于签到结束时间，将 signTimeShow.value 设置为 true
    signTimeShow.value = true;
  }
  // 将 signBtnShow.value 设置为 row.sign 的布尔值
  signBtnShow.value = !row.sign; //(value = "是否签到 0-否 1-是")
};
// const toBack = () => {
//   router.go(-1);
// };
const revoke = () => {
  showConfirmDialog({
    title: "提示",
    confirmButtonColor: "#004a9a",
    message: "是否撤销选中的会议?"
  }).then(() => {
    meetingRecordH5Cancel({ meetingRecordId: meetingRecordId.value }).then(() => {
      router.push("/h5/metting/mettingRecord");
    });
  });
};
const del = () => {
  showConfirmDialog({
    title: "提示",
    confirmButtonColor: "#004a9a",
    message: "是否删除选中的会议?"
  }).then(() => {
    meetingRecordH5Delete({ meetingRecordId: meetingRecordId.value }).then(() => {
      router.push("/h5/metting/mettingRecord");
    });
  });
};

const copy = (item: any) => {
  let text = "";
  if (item === "hold") {
    text = formOpts.formData.holdUrl;
  } else {
    text = formOpts.formData.inUrl;
  }
  navigator.clipboard.writeText(text).then(() => {
    showToast("复制成功");
  });
};

const handleTouch = (e: any) => {
  e._isScroller = true;
};
//签到人员 查看
const checkSignStaff = () => {
  router.push({
    path: "/h5/metting/signStaff",
    query: {
      meetingRecordParentId: formOpts.formData.meetingRecordParentId
    }
  });
};
//签到
const meetSign = async () => {
  let postData = {
    id: route.query.id
  };
  let res = await meetingSignRecordSign(postData);
  if (res.code === 20000) {
    router.push({
      path: "/h5/metting/signSuccess",
      query: {
        id: route.query.id,
        time: res.data.signTime
      }
    });
  }
};
onMounted(() => {
  getmeetingRecordInfo();
});
</script>

<style scoped lang="scss">
.h5-mettingRecordInfo {
  height: 100vh;
  display: flex;
  flex-direction: column;
  position: relative;
  .signTime {
    background: #fff2e2;
    height: 80px;
    width: 100%;
    text-align: center;
    line-height: 80px;
    font-size: 30px;
    color: #ff800b;
  }
  .mb190 {
    margin-bottom: 240px;
  }
  .signText {
    color: #004a9a;
  }
  :deep(.van-cell-group--inset) {
    margin: 0;
  }
  :deep(.signRemind) {
    background: #f2f2f5;
  }
  :deep(.signCodeDialog) {
    .van-dialog__header {
      padding-top: 20px;
      position: relative;
      justify-content: center;
    }
    .cross_icon {
      position: absolute;
      right: 10px;
      margin-right: 10px;
    }
    .sign_saveBtn {
      height: 98px;
      font-size: 36px;
      border-top: 1px solid #e5e5e5;
      color: #004a9a;
      text-align: center;
      line-height: 98px;
      font-weight: 600;
    }
  }
  .lineRoom {
    margin: 20px 30px;
    .lineRoom-head {
      font-size: 28px;
      font-weight: 700;
    }
    .lineRoom-text {
      margin-top: 10px;
      margin-left: 10px;
      font-size: 26px;
      span {
        width: 90%;
        overflow: hidden;
        text-overflow: ellipsis;
        white-space: nowrap;
      }
    }
  }
  .form_group {
    padding-bottom: 150px;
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
      height: 106px;
      background: $primary-color;
      color: #fff;
      margin-left: 18px;
    }
    .cancel {
      width: 326px;
      height: 106px;
    }
    .forbiddenGesture {
      pointer-events: none;
    }
  }
  .signIn {
    width: calc(100% - 160px);
    height: 106px;
    background: #004a9a;
    border-radius: 100px;
    margin: 0px 80px 50px 80px;
    .signIn_btn {
      width: 100%;
      color: #fff;
      font-size: 36px;
    }
  }
}
</style>
