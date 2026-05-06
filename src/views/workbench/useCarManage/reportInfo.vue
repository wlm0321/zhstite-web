<template>
  <div class="reportInfo flex-box flex-direction-c">
    <div class="head-box flex-box flex-between">
      <Breadcrumb
        class="ml20"
        :breadcrumbList="breadcrumbList"
        :breadcrumbTitle="breadcrumbTitle"
        @tab-back="tabBack"
      ></Breadcrumb>
    </div>
    <div class="content flex-box flex1 flex-direction-c mt10">
      <div class="w75" @wheel.stop @touchmove.prevent>
        <div>
          <span class="con-tit mr10">上报信息</span>
          <span :class="formOpts.formData.status === 109 ? 'done' : 'undone'">{{
            formOpts.formData.status === 109 ? "已确认" : "未确认"
          }}</span>
        </div>
        <div>
          <t-layout-page>
            <t-layout-page-item>
              <t-form ref="TFormDemo" v-model="formOpts.ref" :formOpts="formOpts" :labelWidth="'110px'">
                <!-- 用车人 -->
                <template #staffName>
                  <span>{{ formOpts.formData.staffName }}</span>
                </template>
                <!-- 开始时间 -->
                <template #startTime>
                  <span>{{ parseTime(formOpts.formData.startTime, "{y}-{m}-{d} {h}:{i}") }}</span>
                </template>
                <!-- 结束时间 -->
                <template #endTime>
                  <span>{{ parseTime(formOpts.formData.endTime, "{y}-{m}-{d} {h}:{i}") }}</span>
                </template>
                <!-- 用车人数 -->
                <template #amount>
                  <span>{{ formOpts.formData.amount }}</span>
                </template>
                <!-- 始发地 -->
                <template #startPlace>
                  <el-input type="textarea" v-model="formOpts.formData.startPlace" disabled placeholder=""></el-input>
                  <!-- <span>{{ formOpts.formData.startPlace }}</span> -->
                </template>
                <!-- 目的地 -->
                <template #endPlace>
                  <el-input type="textarea" v-model="formOpts.formData.endPlace" disabled placeholder=""></el-input>
                  <!-- <span>{{ formOpts.formData.endPlace }}</span> -->
                </template>
                <!-- 备注 -->
                <template #remark>
                  <span>{{ formOpts.formData.remark }}</span>
                </template>
              </t-form>
            </t-layout-page-item>
          </t-layout-page>
        </div>
        <span class="con-tit">关联任务信息</span>
        <!-- relation -->
        <div v-if="formOpts.formData.dispatchCarDetailVo">
          <t-layout-page>
            <t-layout-page-item>
              <t-form ref="relationForm" v-model="relationFormOpts.ref" :formOpts="relationFormOpts" :labelWidth="'110px'">
                <!-- 用车人 -->
                <template #staffName>
                  <span>{{ relationFormOpts.formData.staffName }}</span>
                </template>
                <!-- 开始时间 -->
                <template #useCarTime>
                  <span>{{ parseTime(relationFormOpts.formData.useCarTime, "{y}-{m}-{d} {h}:{i}") }}</span>
                </template>
                <!-- 始发地 -->
                <template #origination>
                  <span>{{ relationFormOpts.formData.origination }}</span>
                </template>
                <!-- 备注 -->
                <template #remark>
                  <span>{{ relationFormOpts.formData.remark }}</span>
                </template>
              </t-form>
            </t-layout-page-item>
          </t-layout-page>
        </div>
        <div v-else class="mt30 mb30 flex-box flex-ver-h noDispatch">没有关联任务</div>
        <span class="con-tit">出车记录</span>
        <div class="overhidden flex1" @wheel.stop @touchmove.prevent>
          <div class="mileage flex-box flex-between flex-ver-v mt15">
            <div class="mileage-left flex-box flex-ver-v">
              <div class="carNumber mr18">
                {{ formOpts.formData.carNumber }}
                <span>( {{ formOpts.formData.CarTypeIntro }} | {{ formOpts.formData.driverStaffName }} )</span>
              </div>
              <span class="mileage-text">预估里程:</span>
              <span class="mileage-number ml10">{{ selectedValueMileage }}公里</span>
            </div>
            <div class="mileage-right">
              <el-select v-model="selectedValue" class="mileage-select" placeholder=" " @change="recodeChange">
                <el-option v-for="item in recordList" :key="item.sort" :label="'记录' + item.sort" :value="item.sort">
                </el-option>
              </el-select>
            </div>
          </div>
          <div class="buttonBox flex-box mt15">
            <div
              v-for="(item, index) in buttonList"
              :key="index"
              @click="changeButton(item.value)"
              class="btn flex-box flex-ver"
              :class="activeButton === item.value ? ' btnActive' : ''"
            >
              <span>{{ item.label }}</span>
            </div>
          </div>
          <div v-if="activeButton === 0" class="recordBox">
            <!-- 操作记录 -->
            <div v-for="(item, index) in carRecordList" :key="index" class="mt20">
              <div class="flex-box flex-ver-v">
                <span class="done mr20">{{ parseTime(item.createTime, "{y}-{m}-{d} {h}:{i}") }}</span>
                {{ item.DrivingRecordStatusIntro }}
              </div>
              <div class="mt10">
                <svgIcon v-if="item.address" icon-class="icon-didian" class="info-icon"></svgIcon>
                {{ item.address }}
              </div>
              <div v-if="item.attachment">
                <!-- 异常内容 -->
                <div class="mt20 con-tit">上报内容：{{ item.content }}</div>
                <div class="mt15">
                  <!-- <img class="attachment-pic" :src="item.attachment[0].url" /> -->
                  <div v-for="(file, index2) in item.attachment" :key="index2 + file" class="mt10">
                    <img v-if="file?.url" class="attachment-pic" :src="file?.url" @click="onPreview(item.attachment, index2)" />
                  </div>
                </div>
              </div>
            </div>
          </div>
          <div id="container" class="container mt10" v-if="recordList.length && activeButton === 1">
            <tMap
              v-if="TMApHShow"
              :entity_id="recordList[selectedValue - 1]?.driverStaffId"
              :start_time="recordList[selectedValue - 1]?.start_time"
              :end_time="recordList[selectedValue - 1]?.end_time"
            ></tMap>
          </div>
        </div>
      </div>
    </div>
  </div>
  <el-image-viewer
    v-if="showViewer"
    style="width: 100px; height: 100px"
    :zoom-rate="1.2"
    :max-scale="7"
    :min-scale="0.2"
    :on-close="closeViewer"
    :url-list="srcList.value"
    :initial-index="imgIndex"
    @close="closeViewer"
  />
</template>

<script setup lang="ts">
import { useRoute } from "vue-router";
import { parseTime } from "@/utils";
import Breadcrumb from "@/components/breadcrumb/index.vue";
import { driverReportInfo } from "@/api/workbench/useCarManage";
import tMap from "@/components/TMap/index.vue";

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
  { name: "上报信息", path: "" }
]);
const tabBack = () => {
  router.push({ path: `/${routePath.value[1]}/useCarManage/carManage` });
};

const imgIndex = ref();
const srcList: any = [];
const showViewer = ref(false);

const onPreview = (item: any, index: any) => {
  imgIndex.value = index;
  srcList.value = item.map((item: any) => item.url);
  showViewer.value = true;
};
// 关闭查看器
const closeViewer = () => {
  showViewer.value = false;
};

const TFormDemo: any = ref<HTMLElement | null>(null);
const formOpts: any = reactive({
  ref: null,
  formData: {
    staffName: null, // 用车人
    staffId: null,
    startTime: null, // 用车时间
    endTime: null, // 结束时间
    startPlace: null, // 始发地
    endPlace: null, // 目的地
    remark: null // 用车事由及其他需求
  },
  fieldList: [
    {
      label: "用车人",
      value: "staffName",
      // slotName: "staffName"
      comp: "el-input",
      bind: { disabled: true, placeholder: "" }
    },
    {
      label: "乘车人数",
      value: "amount",
      // slotName: "amount"
      comp: "el-input",
      bind: { disabled: true, placeholder: "" }
    },
    {
      label: "用车时间",
      value: "startTime",
      // slotName: "startTime"
      comp: "el-input",
      bind: { disabled: true, placeholder: "" }
    },
    {
      label: "结束时间",
      value: "endTime",
      // slotName: "endTime"
      comp: "el-input",
      bind: { disabled: true, placeholder: "" }
    },
    {
      label: "始发地",
      value: "startPlace",
      slotName: "startPlace"
      // comp: "el-input",
      // bind: { disabled: true, placeholder: "" }
    },
    {
      label: "目的地",
      value: "endPlace",
      slotName: "endPlace"
      // comp: "el-input",
      // bind: { disabled: true, placeholder: "" }
    },
    {
      label: "用车事由及其他需求",
      widthSize: 1,
      value: "remark",
      type: "textarea",
      comp: "el-input",
      bind: { disabled: true, placeholder: "" }
    }
  ]
});
const relationForm: any = ref<HTMLElement | null>(null);
const relationFormOpts: any = reactive({
  ref: null,
  formData: {
    staffName: null, // 用车人
    staffId: null,
    useCarTime: null, // 用车时间
    origination: null, // 始发地
    remark: null // 用车事由及其他需求
  },
  fieldList: [
    {
      label: "用车人",
      value: "staffName",
      // slotName: "staffName"
      comp: "el-input",
      bind: { disabled: true, placeholder: "" }
    },
    {
      label: "用车时间",
      value: "useCarTime",
      // slotName: "useCarTime"
      comp: "el-input",
      bind: { disabled: true, placeholder: "" }
    },
    {
      label: "始发地",
      value: "origination",
      // slotName: "origination"
      comp: "el-input",
      bind: { disabled: true, placeholder: "" }
    },
    {
      label: "用车事由及其他需求",
      widthSize: 1,
      value: "remark",
      // slotName: "remark"
      type: "textarea",
      comp: "el-input",
      bind: { disabled: true, placeholder: "" }
    }
  ]
});

const recordList: any = ref([]); // 记录列表
const selectedValue = ref(); // 选中的记录
const selectedValueMileage = ref(); // 选中的里程
const TMApHShow = ref(true);
const recodeChange = (data: any) => {
  TMApHShow.value = false;
  if (recordList.value && recordList.value.length > 0) {
    let selectedRecord = recordList.value.find((item: any) => item.sort === data);
    if (selectedRecord) {
      selectedValueMileage.value = selectedRecord.estimateMileage;
      carRecordList.value = selectedRecord.drivingOperateVos;
    }
  }
  nextTick(() => {
    TMApHShow.value = true;
  });
};

const buttonList = reactive([
  { label: "操作记录", value: 0 },
  { label: "出车轨迹", value: 1 }
]);
const activeButton = ref(0); // 默认选中操作记录
// 按钮切换
const changeButton = (data: any) => {
  activeButton.value = data;
};

const carRecordList = ref(); // 操作记录
const getInfo = async () => {
  let params = {
    driverReportId: route.query.driverReportId
  };
  let res = await driverReportInfo(params);
  if (res.code === 20000) {
    formOpts.formData = res.data;
    formOpts.formData.startTime = parseTime(formOpts.formData.startTime, "{y}-{m}-{d} {h}:{i}");
    formOpts.formData.endTime = parseTime(formOpts.formData.endTime, "{y}-{m}-{d} {h}:{i}");
    if (res.data.dispatchCarDetailVo) {
      // 关联任务信息
      relationFormOpts.formData = res.data.dispatchCarDetailVo;
    }
    if (res.data.drivingRecordVos) {
      // 出车记录
      recordList.value = res.data.drivingRecordVos;
      let count = 1;
      recordList.value.forEach((item: any) => {
        item.sort = count++;
        // 毫秒转秒
        item.start_time = Math.floor(item.startTime / 1000);
        item.end_time = Math.floor(item.endTime / 1000);
      });
      selectedValue.value = recordList.value[0]?.sort; // 默认选中记录1
      selectedValueMileage.value = recordList.value[0]?.estimateMileage; // 默认展示记录1的里程
      carRecordList.value = recordList.value[0]?.drivingOperateVos; // 默认选中记录1的操作记录
      relationFormOpts.formData.useCarTime = parseTime(relationFormOpts.formData.useCarTime, "{y}-{m}-{d} {h}:{i}");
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
:deep(.el-textarea .el-textarea__inner) {
  resize: none; // 文本域禁止拉伸
}
:deep(.el-form-item) {
  margin-bottom: 10px;
}
:deep(.el-form-item__label) {
  display: flex;
  height: 100%;
  align-items: flex-start;
  justify-content: flex-end;
  line-height: 24px;
  text-align: right;
}
.reportInfo {
  width: 100%;
  height: 100%;
  border-radius: 6px;
  background-color: #fff;
  .head-box {
    margin-bottom: 10px;
  }
  .content {
    flex: 1;
    padding: 20px;
    padding-top: 10px;
    overflow-y: auto;
    .w75 {
      width: 75%;
    }
    .carNumber {
      height: 15px;
      font-family: PingFangSC, PingFang SC;
      font-weight: 500;
      font-size: 15px;
      color: #004a9a;
      line-height: 15px;
      text-align: right;
      font-style: normal;
      text-transform: none;
    }
    .mileage {
      width: 100%;
      padding: 0 20px;
      height: 40px;
      background: #f9f9f9;
      border-radius: 2px;
      .mileage-text {
        height: 15px;
        font-family: PingFangSC, PingFang SC;
        font-weight: 400;
        font-size: 15px;
        color: #666666;
        line-height: 15px;
        text-align: left;
        font-style: normal;
        text-transform: none;
      }
      .mileage-number {
        height: 15px;
        font-family: PingFangSC, PingFang SC;
        font-weight: 500;
        font-size: 15px;
        color: #333333;
        line-height: 15px;
        text-align: left;
        font-style: normal;
        text-transform: none;
      }
      .mileage-select {
        width: 90px;
      }
    }
    .con-tit {
      height: 18px;
      font-family: PingFangSC, PingFang SC;
      font-weight: 600;
      font-size: 18px;
      color: #333333;
      line-height: 18px;
      text-align: left;
      font-style: normal;
    }
    .done {
      height: 14px;
      font-family: PingFangSC, PingFang SC;
      font-weight: 400;
      font-size: 14px;
      color: grey;
      line-height: 14px;
      text-align: left;
      font-style: normal;
    }
    .info-icon {
      width: 16px;
      height: 16px;
      color: #aec0dc;
    }
    .undone {
      height: 14px;
      font-family: PingFangSC, PingFang SC;
      font-weight: 400;
      font-size: 14px;
      color: red;
      line-height: 14px;
      text-align: left;
      font-style: normal;
    }
    .noDispatch {
      height: 14px;
      font-family: PingFangSC, PingFang SC;
      font-weight: 400;
      font-size: 14px;
      color: grey;
      line-height: 14px;
      text-align: left;
      font-style: normal;
    }
    .top-year {
      flex-shrink: 0;
      display: flex;
      align-items: center;
      justify-content: center;
      margin-right: 8px;
      width: 74px;
      height: 30px;
      border-radius: 4px;
      border: 1px solid $primary-color;
      font-size: 14px;
      font-family: PingFangSC-Regular, PingFang SC;
      font-weight: 400;
      color: $primary-color;
      line-height: 14px;
      cursor: pointer;
      &:hover {
        background: $primary-color;
        color: #ffffff;
      }
    }
    .top-year:last-child {
      margin-right: 0px;
    }
    .active {
      background: $primary-color;
      color: #ffffff;
    }
    .container {
      width: 100%;
      height: 490px;
      border: 10px solid #ececec;
      overflow: hidden;
      z-index: 0;
    }
  }
  .btn {
    margin-right: 10px;
    cursor: pointer;
    padding: 0 15px;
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
  .btn:last-child {
    margin-right: 0;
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
  .recordBox {
    .attachment-pic {
      cursor: pointer;
      width: 200px;
      height: 200px;
      margin-right: 10px;
    }
  }
}
</style>
