<template>
  <div class="auditConfig">
    <Breadcrumb class="ml20" :breadcrumbList="breadcrumbList" :breadcrumbTitle="breadcrumbTitle" @tab-back="tabBack"></Breadcrumb>
    <div class="configBox flex-box">
      <div :class="['approver', !infoList.info1 || !infoList.info1.firstLevelApprovalName ? '' : 'active']">
        <img
          v-if="!infoList.info1 || !infoList.info1.firstLevelApprovalAvatar"
          src="@/assets/workbench/head.png"
          alt=""
          @click="changePersonChargeIdDialog"
        />
        <img v-else :src="infoList.info1.firstLevelApprovalAvatar" alt="" />
        <div class="add" v-if="!infoList.info1 || !infoList.info1.firstLevelApprovalName" @click="changePersonChargeIdDialog">
          添加
        </div>
        <div class="add" v-else>{{ infoList.info1.firstLevelApprovalName }}</div>
        <div class="vacancy" v-if="!infoList.info1 || !infoList.info1.firstLevelApprovalPostName">- - -- - -</div>
        <div class="position" v-else>{{ infoList.info1.firstLevelApprovalPostName }}</div>
        <div class="approver-t">一级审批人</div>
        <div class="cancel" v-if="!infoList.info1 || infoList.info1.firstLevelApprovalName" @click="cancel1">取消</div>
      </div>
      <div class="line"></div>
      <div :class="['approver', !infoList.info2 || !infoList.info2.twoLevelApprovalName ? '' : 'active']">
        <img
          v-if="!infoList.info2 || !infoList.info2.twoLevelApprovalAvatar"
          src="@/assets/workbench/head.png"
          alt=""
          @click="changePersonChargeIdDialog2"
        />
        <img v-else :src="infoList.info2.twoLevelApprovalAvatar" alt="" />
        <div class="add" v-if="!infoList.info2 || !infoList.info2.twoLevelApprovalName" @click="changePersonChargeIdDialog2">
          添加
        </div>
        <div class="add" v-else>{{ infoList.info2.twoLevelApprovalName }}</div>
        <div class="vacancy" v-if="!infoList.info2 || !infoList.info2.twoLevelApprovalPostName">- - -- - -</div>
        <div class="position" v-else>{{ infoList.info2.twoLevelApprovalPostName }}</div>
        <div class="approver-t">二级审批人</div>
        <div class="cancel" v-if="!infoList.info2 || infoList.info2.twoLevelApprovalName" @click="cancel2">取消</div>
      </div>
    </div>
    <div class="button1 flex1">
      <el-button type="primary" @click="save">保存</el-button>
      <el-button @click="tabBack">返回</el-button>
    </div>
    <personAddDialog
      :code="'051100'"
      @staffinfo="staffInfo"
      :firstColumnType="'radio'"
      :personList="personList"
      ref="personAddRef"
    ></personAddDialog>
  </div>
</template>

<script setup lang="ts">
import { useRoute } from "vue-router";
const route = useRoute();
const routePath = ref();
routePath.value = route.path.split("/");
import { infoConfig, saveConfig } from "@/api/workbench/groupInformation";
import Breadcrumb from "@/components/breadcrumb/index.vue";
import personAddDialog from "@/views/workbench/chairmanDynamic/components/personAddDialog.vue";
// import personAddDialog from "./components/personAddDialog.vue";
// import personAddDialog2 from "./components/personAddDialog2.vue";
const { proxy } = getCurrentInstance() as any;
const personAddRef = ref();
const type = ref();
const $ElMessage = proxy.$ElMessage;
// this.$route.path
const breadcrumbList = reactive([
  { name: "集团信息", path: `/${routePath.value[1]}/groupInformation` },
  { name: "信息管理", path: `/${routePath.value[1]}/groupInformation/groupInformationEdit` },
  { name: "审批配置", path: "" }
]);
const tabBack = () => {
  router.push({ path: `/${routePath.value[1]}/groupInformation/groupInformationEdit` });
};
const breadcrumbTitle = ref("返回");
const personList: any = ref([]);
// const personList2: any = ref([]);
// const personAddRef = ref();
// const personAddRef2 = ref();
const infoList = reactive({
  applicationApprovalId: "",
  info1: {
    firstLevelApprovalAvatar: "",
    firstLevelApprovalId: "",
    firstLevelApprovalName: "",
    firstLevelApprovalPostName: ""
  },
  info2: {
    twoLevelApprovalAvatar: "",
    twoLevelApprovalId: "",
    twoLevelApprovalName: "",
    twoLevelApprovalPostName: ""
  }
});
const router = useRouter();
// const changePersonChargeIdDialog = () => {
//   personAddRef.value?.openDialog();
// };
// const changePersonChargeIdDialog2 = () => {
//   personAddRef2.value?.openDialog();
// };
// const cancel1 = () => {
//   infoList.value.firstLevelApprovalAvatar = "";
//   infoList.value.firstLevelApprovalId = "";
//   infoList.value.firstLevelApprovalName = "";
//   infoList.value.firstLevelApprovalPostName = "";
// };
// const cancel2 = () => {
//   infoList.value.twoLevelApprovalAvatar = "";
//   infoList.value.twoLevelApprovalId = "";
//   infoList.value.twoLevelApprovalName = "";
//   infoList.value.twoLevelApprovalPostName = "";
// };
// const staffInfo = (val: any) => {
//   infoList.value.firstLevelApprovalAvatar = val.value[0].firstLevelApprovalAvatar;
//   infoList.value.firstLevelApprovalId = val.value[0].firstLevelApprovalId;
//   infoList.value.firstLevelApprovalName = val.value[0].firstLevelApprovalName;
//   infoList.value.firstLevelApprovalPostName = val.value[0].firstLevelApprovalPostName;
// };
// const staffInfo2 = (val: any) => {
//   infoList.value.twoLevelApprovalAvatar = val.value[0].twoLevelApprovalAvatar;
//   infoList.value.twoLevelApprovalId = val.value[0].twoLevelApprovalId;
//   infoList.value.twoLevelApprovalName = val.value[0].twoLevelApprovalName;
//   infoList.value.twoLevelApprovalPostName = val.value[0].twoLevelApprovalPostName;
// };
// const save = () => {
//   const data = {
//     applicationApprovalId: infoList.value.applicationApprovalId,
//     firstLevelApprovalId: infoList.value.firstLevelApprovalId,
//     twoLevelApprovalId: infoList.value.twoLevelApprovalId,
//     type: 102
//   };
//   let res = saveConfig(data);
//   if (res.code === 20000) {
//     $ElMessage.success({ message: "发布成功" });
//     tabBack();
//   }
// };
// const getInfo = async () => {
//   let res = await infoConfig();
//   if (res.code === 20000) {
//     infoList.value = res.data;
//   }
// };
// getInfo();
// const refresh = () => {
//   //刷新
// };
// const refresh2 = () => {
//   //刷新
// };
const changePersonChargeIdDialog = () => {
  type.value = 1;
  personAddRef.value?.openDialog();
};
const changePersonChargeIdDialog2 = () => {
  type.value = 2;
  personAddRef.value?.openDialog();
};
const cancel1 = () => {
  infoList.info1.firstLevelApprovalAvatar = "";
  infoList.info1.firstLevelApprovalId = "";
  infoList.info1.firstLevelApprovalName = "";
  infoList.info1.firstLevelApprovalPostName = "";
};
const cancel2 = () => {
  infoList.info2.twoLevelApprovalAvatar = "";
  infoList.info2.twoLevelApprovalId = "";
  infoList.info2.twoLevelApprovalName = "";
  infoList.info2.twoLevelApprovalPostName = "";
};
const staffInfo = (val: any) => {
  // console.log(type.value, "type.value");
  if (type.value === 1) {
    console.log(val);
    infoList.info1.firstLevelApprovalAvatar = val.value[0].avatar
      ? val.value[0]?.avatar
      : "https://oss.zhihanyun.com/1595388363923_default_avatar.png";
    infoList.info1.firstLevelApprovalId = val.value[0].staffId;
    infoList.info1.firstLevelApprovalName = val.value[0].name;
    infoList.info1.firstLevelApprovalPostName = val.value[0].postName;
  } else {
    infoList.info2.twoLevelApprovalAvatar = val.value[0]?.avatar
      ? val.value[0].avatar
      : "https://oss.zhihanyun.com/1595388363923_default_avatar.png";
    infoList.info2.twoLevelApprovalId = val.value[0].staffId;
    infoList.info2.twoLevelApprovalName = val.value[0].name;
    infoList.info2.twoLevelApprovalPostName = val.value[0].postName;
  }
};
// const staffInfo2 = (val: any) => {
//   infoList.value.twoLevelApprovalAvatar = val.value[0].twoLevelApprovalAvatar;
//   infoList.value.twoLevelApprovalId = val.value[0].twoLevelApprovalId;
//   infoList.value.twoLevelApprovalName = val.value[0].twoLevelApprovalName;
//   infoList.value.twoLevelApprovalPostName = val.value[0].twoLevelApprovalPostName;
// };
const save = () => {
  const data = {
    applicationApprovalId: infoList.applicationApprovalId,
    firstLevelApprovalId: infoList.info1.firstLevelApprovalId,
    twoLevelApprovalId: infoList.info2.twoLevelApprovalId,
    type: 101
  };
  saveConfig(data).then((res: any) => {
    if (res.code === 20000) {
      $ElMessage.success({ message: "发布成功" });
      tabBack();
    }
  });
};
const getInfo = async () => {
  let res = await infoConfig();
  if (res.code === 20000 && res.data) {
    infoList.applicationApprovalId = res.data.applicationApprovalId;
    infoList.info1.firstLevelApprovalAvatar = res.data.firstLevelApprovalAvatar;
    infoList.info1.firstLevelApprovalId = res.data.firstLevelApprovalId;
    infoList.info1.firstLevelApprovalName = res.data.firstLevelApprovalName;
    infoList.info1.firstLevelApprovalPostName = res.data.firstLevelApprovalPostName;
    infoList.info2.twoLevelApprovalAvatar = res.data.twoLevelApprovalAvatar;
    infoList.info2.twoLevelApprovalId = res.data.twoLevelApprovalId;
    infoList.info2.twoLevelApprovalName = res.data.twoLevelApprovalName;
    infoList.info2.twoLevelApprovalPostName = res.data.twoLevelApprovalPostName;
  }
  // console.log(infoList.value.firstLevelApprovalName, 999);
};
getInfo();
</script>

<style scoped lang="scss">
.auditConfig {
  width: 100%;
  height: 100%;
  background-color: #fff;
  display: flex;
  border-radius: 6px;
  flex-direction: column;
  .configBox {
    padding: 20px;
  }
  .approver {
    width: 174px;
    height: 230px;
    background: #f0f2f5;
    border-radius: 12px;
    display: flex;
    flex-direction: column;
    align-items: center;
    position: relative;
    img {
      width: 60px;
      height: 60px;
      margin-top: 22px;
    }
    .add {
      height: 14px;
      font-size: 14px;
      font-family: PingFangSC-Medium, PingFang SC;
      font-weight: 500;
      color: #333333;
      line-height: 14px;
      margin-top: 16px;
      cursor: pointer;
    }
    .vacancy {
      width: 30px;
      height: 32px;
      font-size: 12px;
      font-family: PingFangSC-Regular, PingFang SC;
      font-weight: 400;
      color: #999999;
      line-height: 16px;
      margin-top: 8px;
    }
    .position {
      width: 72px;
      height: 32px;
      font-size: 12px;
      font-family: PingFangSC-Regular, PingFang SC;
      font-weight: 400;
      color: #999999;
      line-height: 16px;
      text-align: center;
      margin-top: 8px;
    }
    .approver-t {
      width: 80px;
      height: 16px;
      font-size: 16px;
      font-family: PingFangSC-Semibold, PingFang SC;
      font-weight: 600;
      color: #333333;
      line-height: 16px;
      margin-top: 32px;
    }
    .cancel {
      position: absolute;
      top: 12px;
      right: 10px;
      width: 28px;
      height: 14px;
      font-size: 14px;
      font-family: PingFangSC-Regular, PingFang SC;
      font-weight: 400;
      color: #999999;
      line-height: 14px;
      cursor: pointer;
    }
  }
  .active {
    background: #edf3f9 !important;
    border: 1px solid #004a9a !important;
  }
  .line {
    width: 60px;
    height: 1px;
    border: 1px dashed #edf3f9;
    margin: 115px 10px 0 10px;
  }
  .button1 {
    margin-top: 340px;
    margin-left: 20px;
  }
}
</style>
