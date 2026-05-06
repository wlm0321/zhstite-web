<template>
  <div class="auditConfig">
    <Breadcrumb class="ml20" :breadcrumbList="breadcrumbList" :breadcrumbTitle="breadcrumbTitle" @tab-back="tabBack"></Breadcrumb>
    <div class="configBox flex-box">
      <div :class="['approver', !infoList[0] || !infoList[0].name ? '' : 'active']" @click="changePersonChargeIdDialog">
        <img src="https://oss.zhihanyun.com/1595388363923_default_avatar.png" />
        <div class="add" v-if="!infoList[0] || !infoList[0].name">添加</div>
        <div class="add" v-else>{{ infoList[0].name }}</div>
        <div class="position">{{ infoList[0]?.postName }}</div>
        <div class="approver-t">一级审批人</div>
        <div class="cancel" v-if="infoList[0]?.staffId" @click.stop="cancel1">取消</div>
      </div>
      <div class="line"></div>
      <div :class="['approver', !infoList[1] || !infoList[1].name ? '' : 'active']" @click="changePersonChargeIdDialog2">
        <img src="https://oss.zhihanyun.com/1595388363923_default_avatar.png" />
        <div class="add" v-if="!infoList[1] || !infoList[1].name">添加</div>
        <div class="add" v-else>{{ infoList[1].name }}</div>
        <div class="position">{{ infoList[1]?.postName }}</div>
        <div class="approver-t">二级审批人</div>
        <div class="cancel" v-if="infoList[1]?.staffId" @click.stop="cancel2">取消</div>
      </div>
    </div>
    <div class="button1 flex1">
      <el-button v-if="stringOperator('328430')" type="primary" @click="save">保存</el-button>
      <el-button @click="tabBack">返回</el-button>
    </div>
    <personAddDialog
      @staffinfo="staffInfo"
      :firstColumnType="'radio'"
      :personList="personList"
      ref="personAddRef"
      :code="'328430'"
    ></personAddDialog>
  </div>
</template>

<script setup lang="ts">
import { useRoute } from "vue-router";
import { stringOperator } from "@/utils";
import { carApprovalSetList, carApprovalSet } from "@/api/workbench/useCarManage";
import Breadcrumb from "@/components/breadcrumb/index.vue";
import personAddDialog from "@/views/workbench/chairmanDynamic/components/personAddDialog.vue";
const router = useRouter();
const route = useRoute();
const routePath = ref();
routePath.value = route.path.split("/");
const { proxy } = getCurrentInstance() as any;
const $ElMessage = proxy.$ElMessage;
const breadcrumbTitle = ref("返回");
const breadcrumbList = reactive([
  { name: "车辆管理", path: `/${routePath.value[1]}/useCarManage` },
  { name: "车务管理", path: `/${routePath.value[1]}/useCarManage/carManage` },
  { name: "审批配置", path: "" }
]);
const tabBack = () => {
  router.push({ path: `/${routePath.value[1]}/useCarManage/carManage` });
};
const personList: any = ref([]);
const personAddRef = ref();
const infoList: any = reactive([
  {
    level: 101,
    staffId: null,
    companyId: null
  },
  {
    level: 102,
    staffId: null,
    companyId: null
  }
]);
const type = ref();
const changePersonChargeIdDialog = () => {
  type.value = 1;
  personAddRef.value?.openDialog();
};
const changePersonChargeIdDialog2 = () => {
  type.value = 2;
  personAddRef.value?.openDialog();
};
const cancel1 = () => {
  infoList[0].level = 101;
  infoList[0].approvalSetId = null;
  infoList[0].name = null;
  infoList[0].postName = null;
  infoList[0].staffId = null;
};
const cancel2 = () => {
  infoList[1].level = 102;
  infoList[1].approvalSetId = null;
  infoList[1].name = null;
  infoList[1].postName = null;
  infoList[1].staffId = null;
};
const staffInfo = (val: any) => {
  if (type.value === 1) {
    infoList[0].staffId = val.value[0].staffId;
    infoList[0].name = val.value[0].name;
    infoList[0].postName = val.value[0].postName;
  } else {
    infoList[1].staffId = val.value[0].staffId;
    infoList[1].name = val.value[0].name;
    infoList[1].postName = val.value[0].postName;
  }
};
const save = async () => {
  const filteredList = infoList.filter((item: any) => {
    if (item.level === 101 && !item.staffId) {
      return false; // 过滤掉level为101且staffId为空的对象
    }
    if (item.level === 102 && !item.staffId) {
      return false; // 过滤掉level为102且staffId为空的对象
    }
    return true; // 保留其他对象
  });

  infoList.splice(0, infoList.length, ...filteredList);
  let data = {
    approvalSetForms: infoList
  };
  console.log(infoList);
  let res = await carApprovalSet(data);
  if (res.code === 20000) {
    $ElMessage.success({ message: "发布成功" });
    tabBack();
  }
};
const getInfo = async () => {
  let res = await carApprovalSetList();
  if (res.code === 20000) {
    // infoList.value = res.data.array;
    if (res.data.array[0].staffId) {
      infoList[0].approvalSetId = res.data.array[0].approvalSetId;
      infoList[0].name = res.data.array[0].staffName;
      infoList[0].staffId = res.data.array[0].staffId;
      infoList[0].companyId = res.data.array[0].companyId;
      infoList[0].postName = res.data.array[0].postName;
    }
    if (res.data.array[1].staffId) {
      infoList[1].approvalSetId = res.data.array[1].approvalSetId;
      infoList[1].name = res.data.array[1].staffName;
      infoList[1].staffId = res.data.array[1].staffId;
      infoList[1].companyId = res.data.array[1].companyId;
      infoList[1].postName = res.data.array[1].postName;
    }
  }
};
onMounted(() => {
  getInfo();
});
</script>

<style scoped lang="scss">
::-webkit-scrollbar {
  width: 0; /* 隐藏滚动条 */
  height: 0;
}
.auditConfig {
  width: 100%;
  height: 100%;
  border-radius: 6px;
  background-color: #fff;
  display: flex;
  flex-direction: column;
  overflow: scroll;
  .configBox {
    padding: 20px;
    flex: 80%;
  }
  .approver {
    cursor: pointer;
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
      border-radius: 50%;
    }
    .add {
      height: 14px;
      font-size: 14px;
      font-family: PingFangSC-Medium, PingFang SC;
      font-weight: 500;
      color: #333333;
      line-height: 14px;
      margin-top: 16px;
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
    border: 1px solid $primary-color !important;
  }
  .line {
    width: 60px;
    height: 1px;
    border: 1px dashed #edf3f9;
    margin: 115px 10px 0 10px;
  }
  .button1 {
    // margin-top: 340px;
    margin-left: 20px;
  }
}
</style>
