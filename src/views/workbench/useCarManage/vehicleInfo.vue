<template>
  <div class="vehicleInfo flex-box flex-direction-c">
    <div class="head-box flex-box flex-between">
      <Breadcrumb
        class="ml20"
        :breadcrumbList="breadcrumbList"
        :breadcrumbTitle="breadcrumbTitle"
        @tab-back="tabBack"
      ></Breadcrumb>
    </div>
    <div class="content flex-box flex1 flex-direction-c mt10">
      <span class="con-tit">车务信息</span>
      <div>
        <t-layout-page>
          <t-layout-page-item>
            <t-form ref="TFormDemo" v-model="formOpts.ref" :formOpts="formOpts" :labelWidth="'110px'">
              <template #staffName>
                <span>{{ formOpts.formData.staffName }}</span>
              </template>
              <template #amount>
                <span>{{ formOpts.formData.amount }}</span>
              </template>
              <template #origination>
                <span>{{ formOpts.formData.origination }}</span>
              </template>
              <template #destination>
                <span>{{ formOpts.formData.destination }}</span>
              </template>
              <template #useCarTime>
                <span>{{ formOpts.formData.useCarTime }}</span>
              </template>
              <template #returnTime>
                <span>{{ formOpts.formData.returnTime }}</span>
              </template>
            </t-form>
          </t-layout-page-item>
        </t-layout-page>
      </div>
      <span class="con-tit">任务派车</span>
      <div class="carGroup">
        <div v-for="(item, index) in carGroup" :key="index" class="carGroup-item flex-box flex-between">
          <div class="left item-text" :class="item.reportStatus === 103 ? 'done' : ''">
            <span class="mr10">{{ item.carNumber }}</span>
            <span>( {{ item.CarTypeIntro }} | {{ item.driverStaffName }} )</span>
          </div>
          <div class="right item-text" :class="item.reportStatus === 103 ? 'done' : ''">
            <span class="mr20">
              {{ parseTime(item.createTime, "{y}-{m}-{d} {h}:{i}") }}
            </span>
            {{ item.ReportStatusIntro }}
          </div>
        </div>
      </div>
      <!-- <div class="mt16">
        <el-button
          v-for="(item, index) in carGroup"
          :key="index"
          class="btn"
          :class="newCarId === item.carId ? 'btnActive' : ''"
          round
          @click="changeCar(item)"
        >
          <span>{{ item?.carNumber }} {{ item.driverStaffName }}</span>
        </el-button>
      </div>
      <div class="taskBox mt20">
        <div class="taskInfo" v-for="(item, index) in taskList" :key="index">
          <div class="info-tit">
            <span class="info-status mr10">{{ item.DispatchCarDetailStatusIntro }}</span>
            <span class="info-time">{{ parseTime(item.operateTime, "{y}-{m}-{d} {h}:{i}") }}</span>
          </div>
          <div class="info-body mt16">
            <svgIcon v-if="item.address" icon-class="icon-didian" class="info-icon mr6"></svgIcon>
            <span class="address">{{ item.address }}</span>
            <div v-if="item.content" class="content">{{ item?.content }}</div>
            <div class="photo-box flex-box flex-wrap">
              <div v-for="(file, index2) in item.attachment" :key="index2 + file" class="photo mt10">
                <img v-if="file?.url" class="info-img" :src="file?.url" @click="onPreview(item.attachment, index2)" />
              </div>
            </div>
          </div>
        </div>
      </div> -->
    </div>
    <!-- <el-image-viewer
      v-if="showViewer"
      style="width: 100px; height: 100px"
      :zoom-rate="1.2"
      :max-scale="7"
      :min-scale="0.2"
      :on-close="closeViewer"
      :url-list="srcList.value"
      :initial-index="imgIndex"
      @close="closeViewer"
    /> -->
  </div>
</template>

<script setup lang="ts">
import { useRoute } from "vue-router";
import { parseTime } from "@/utils";
import Breadcrumb from "@/components/breadcrumb/index.vue";
import { dispatchCarInfo } from "@/api/workbench/useCarManage";

const router = useRouter();
const route = useRoute();
const routePath = ref();
routePath.value = route.path.split("/");
// const { proxy } = getCurrentInstance() as any;
// const $ElMessage = proxy.$ElMessage;
const breadcrumbTitle = ref("返回");
const breadcrumbList = reactive([
  { name: "车辆管理", path: `/${routePath.value[1]}/useCarManage` },
  { name: "车务管理", path: `/${routePath.value[1]}/useCarManage/carManage` },
  { name: "车务信息", path: "" }
]);
const tabBack = () => {
  router.push({ path: `/${routePath.value[1]}/useCarManage/carManage` });
};

const TFormDemo: any = ref<HTMLElement | null>(null);
const formOpts: any = reactive({
  ref: null,
  formData: {
    staffName: null, // 申请人
    staffId: null,
    driverNames: null,
    origination: null, // 始发地
    destination: null, // 目的地
    useCarTime: null, // 用车日期
    returnTime: null, // 返程日期
    remark: null // 用车事由及其他需求
  },
  fieldList: [
    {
      label: "用车人",
      value: "staffName",
      slotName: "staffName"
    },
    {
      label: "乘车人数",
      value: "amount",
      slotName: "amount"
    },
    {
      label: "始发地",
      value: "origination",
      slotName: "origination"
    },
    {
      label: "目的地",
      value: "destination",
      slotName: "destination"
    },
    {
      label: "用车日期",
      value: "useCarTime",
      slotName: "useCarTime"
    },
    {
      label: "返程日期",
      value: "returnTime",
      slotName: "returnTime"
    },
    {
      label: "用车事由及其他需求",
      value: "remark",
      type: "textarea",
      comp: "el-input",
      widthSize: 1,
      bind: { disabled: true, placeholder: "" }
    }
  ]
});

// const imgIndex = ref();
// const srcList: any = [];
// const showViewer = ref(false);

// const onPreview = (item: any, index: any) => {
//   imgIndex.value = index;
//   srcList.value = item.map((item: any) => item.url);
//   showViewer.value = true;
// };
// 关闭查看器
// const closeViewer = () => {
//   showViewer.value = false;
// };

const newCarId = ref();
// 切换车辆
// const changeCar = (row: any) => {
//   newCarId.value = row.carId;
// };
const taskList = ref();
const carGroup: any = ref([]);
const getInfo = async () => {
  let params = {
    dispatchCarId: route.query.dispatchCarId
  };
  let res = await dispatchCarInfo(params);
  if (res.code === 20000) {
    formOpts.formData = res.data;
    formOpts.formData.useCarTime = parseTime(res.data.useCarTime, "{y}-{m}-{d} {h}:{i}");
    formOpts.formData.returnTime = parseTime(res.data.returnTime, "{y}-{m}-{d} {h}:{i}");
    formOpts.formData.driverNames = res.data.detailVos.map((item: any) => item.driverStaffName).join(",");
    carGroup.value = res.data.detailVos;
    newCarId.value = res.data.detailVos[0]?.carId; // 默认选中第一辆车

    taskList.value = res.data.detailVos.find((item: any) => item?.carId === newCarId.value)?.operateVos;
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
:deep(.el-textarea .el-textarea__inner) {
  resize: none; // 文本域禁止拉伸
}
:deep(.el-form-item__label) {
  display: flex;
  height: 100%;
  align-items: center;
  justify-content: flex-end;
  line-height: 24px;
  text-align: right;
}
.vehicleInfo {
  width: 100%;
  height: 100%;
  border-radius: 6px;
  background-color: #fff;
  overflow: hidden;
  .head-box {
    margin-bottom: 10px;
  }
  .content {
    height: 100%;
    width: 65%;
    overflow-y: auto;
    padding: 20px;
    padding-top: 10px;
    .con-tit {
      height: 14px;
      font-family: PingFangSC, PingFang SC;
      font-weight: 600;
      font-size: 14px;
      color: #333333;
      line-height: 14px;
      text-align: left;
      font-style: normal;
    }
    .carGroup {
      padding: 20px;
      .item-text {
        height: 14px;
        font-family: PingFangSC, PingFang SC;
        font-weight: 500;
        font-size: 14px;
        line-height: 14px;
        text-align: left;
        font-style: normal;
      }
      .done {
        color: $primary-default-color;
      }
      .carGroup-item {
        border-radius: 10px;
        background: #f8f8f8;
        padding: 15px;
        margin-bottom: 10px;
      }
      .carGroup-item:last-child {
        margin-bottom: 0;
      }
    }
    .btn {
      height: 24px;
      background: #f4f4f5;
      border-radius: 12px;
      border: 1px solid #e9e9eb;
      span {
        height: 12px;
        font-family: PingFangSC, PingFang SC;
        font-weight: 500;
        font-size: 12px;
        color: #909399;
        line-height: 12px;
        text-align: center;
        font-style: normal;
        text-transform: none;
      }
    }
    .btnActive {
      background: #e5f1ff;
      border: 1px solid #004a9a;
      span {
        height: 12px;
        font-family: PingFangSC, PingFang SC;
        font-weight: 500;
        font-size: 12px;
        color: #004a9a;
        line-height: 12px;
        text-align: center;
        font-style: normal;
        text-transform: none;
      }
    }
  }

  .taskBox {
    .taskInfo {
      margin-top: 20px;
      padding-left: 17px;
      position: relative;
      .info-tit {
        .info-status {
          height: 14px;
          font-family: PingFangSC, PingFang SC;
          font-weight: 500;
          font-size: 14px;
          color: #0048a0;
          line-height: 14px;
          text-align: left;
          font-style: normal;
          text-transform: none;
        }
        .info-time {
          height: 12px;
          font-family: PingFangSC, PingFang SC;
          font-weight: 400;
          font-size: 12px;
          color: #909399;
          line-height: 12px;
          text-align: center;
          font-style: normal;
          text-transform: none;
        }
      }
      .info-body {
        .info-icon {
          width: 12px;
          height: 14px;
          color: #aec0dc;
        }
        .address {
          height: 12px;
          font-family: PingFangSC, PingFang SC;
          font-weight: 400;
          font-size: 12px;
          color: #333333;
          line-height: 12px;
          text-align: center;
          font-style: normal;
          text-transform: none;
        }
        .content {
          height: 12px;
          font-family: PingFangSC, PingFang SC;
          font-weight: 400;
          font-size: 12px;
          color: #333333;
          line-height: 12px;
          font-style: normal;
          text-transform: none;
        }
        .photo-box {
          width: 540px;
          .photo {
            cursor: pointer;
          }
        }
        .info-img {
          margin-right: 10px;
          width: 170px;
          height: 100px;
        }
        .info-img:nth-child(3n + 3) {
          margin-right: 0;
        }
      }
    }
    .taskInfo:first-child {
      margin-top: 0;
    }
    .taskInfo:before {
      z-index: 2;
      content: "";
      position: absolute;
      left: 0;
      top: 6px;
      width: 11px;
      height: 11px;
      background: #fff;
      border: #004a9a 2px solid;
      border-radius: 50%;
    }
    .taskInfo:after {
      z-index: 1;
      content: "";
      position: absolute;
      left: 5px;
      top: 6px;
      width: 1px;
      height: calc(100% + 20px);
      background: #cedaf0;
    }
    .taskInfo:last-child::after {
      z-index: 1;
      content: "";
      position: absolute;
      left: 5px;
      top: 3px;
      width: 0;
      height: 0;
    }
  }
}
</style>
