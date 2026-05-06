<template>
  <div class="h5-trendsAdd" ref="scrollBoxRef" @touchmove="handleTouch">
    <van-form v-if="type == 101" :required="'auto'" :validate-first="true" :scroll-to-error="true" @submit="onSubmit">
      <van-cell-group inset>
        <van-field
          label="预计出差时间"
          placeholder="请选择"
          :rules="[{ required: true, message: '请选择出差时间' }]"
          v-model="formOpts.formData.expectStartTime"
          is-link
          readonly
          @click="showStartPicker = true"
        />
        <van-field
          label="预计返岗时间"
          placeholder="请选择"
          :rules="[{ required: true, message: '请选择返岗时间' }]"
          v-model="formOpts.formData.expectEndTime"
          is-link
          readonly
          @click="showBackPicker = true"
        />
        <van-field
          v-model="formOpts.formData.content"
          name="content"
          rows="4"
          label-align="top"
          type="textarea"
          label="事项内容"
          :rules="[{ required: true, message: '请输入事项内容' }]"
          clearable
          placeholder="请填写"
        />
        <van-field
          label="发起部门"
          placeholder="请输入"
          clearable
          v-model="formOpts.formData.initiateDepartment"
          name="initiateDepartment"
        />
        <van-field
          label="出差人"
          placeholder="请输入"
          clearable
          v-model="formOpts.formData.headName"
          name="headName"
          :rules="[{ required: true, message: '请输入出差人' }]"
        />
        <van-field
          label="其他成员"
          placeholder="请输入"
          clearable
          v-model="formOpts.formData.otherMemberName"
          name="otherMemberName"
        />
        <van-field
          v-model="formOpts.formData.typeName"
          name="typeName"
          is-link
          readonly
          label="是否联合其他部门"
          placeholder="请选择"
          :rules="[{ required: true, message: '请选择' }]"
          @click="showTypePicker = true"
        />
        <van-field
          v-model="formOpts.formData.note"
          name="note"
          rows="4"
          label-align="top"
          type="textarea"
          label="备注"
          placeholder="请填写"
        />
      </van-cell-group>
      <div v-if="!route.query.businessTripId" class="operation flex-box flex-ver-h">
        <van-button class="submit" round native-type="submit">
          <span>确定</span>
        </van-button>
      </div>
      <div v-else class="operation flex-box flex-ver-h">
        <van-button class="edit" round @click="editSubmit">
          <span>修改</span>
        </van-button>
        <van-button class="del" round @click="delSubmit">
          <span>删除</span>
        </van-button>
      </div>
    </van-form>
    <van-form v-if="type == 102" :required="'auto'" :validate-first="true" :scroll-to-error="true" @submit="onSubmit">
      <van-cell-group inset>
        <van-field
          label="预计出差时间"
          placeholder="请选择"
          :rules="[{ required: true, message: '请选择出差时间' }]"
          v-model="formOpts.teamData.expectStartTime"
          is-link
          readonly
          @click="showStartPicker = true"
        />
        <van-field
          label="预计返岗时间"
          placeholder="请选择"
          :rules="[{ required: true, message: '请选择返岗时间' }]"
          v-model="formOpts.teamData.expectEndTime"
          is-link
          readonly
          @click="showBackPicker = true"
        />
        <van-field
          label="姓名"
          :rules="[{ required: true, message: '请输入姓名' }]"
          placeholder="请输入"
          clearable
          v-model="formOpts.teamData.name"
          name="name"
        />
        <van-field
          label="职务"
          :rules="[{ required: true, message: '请输入职务' }]"
          placeholder="请输入"
          clearable
          v-model="formOpts.teamData.post"
          name="post"
        />
        <van-field
          label="所属组织"
          :rules="[{ required: true, message: '请输入所属组织' }]"
          placeholder="请输入"
          clearable
          v-model="formOpts.teamData.organizeName"
          name="organizeName"
        />
        <van-field
          label="去向"
          :rules="[{ required: true, message: '请输入去向' }]"
          placeholder="请输入"
          clearable
          v-model="formOpts.teamData.destination"
          name="destination"
        />
        <van-field
          v-model="formOpts.teamData.workContent"
          name="content"
          rows="4"
          label-align="top"
          type="textarea"
          label="工作内容"
          :rules="[{ required: true, message: '请输入工作内容' }]"
          clearable
          placeholder="请填写"
        />
        <!-- <van-field v-model="operatorId" label="填报人" input-align="right" placeholder="请输入" label-align="left" readonly />
        <van-field v-model="fillingTime" label="填报时间" input-align="right" placeholder="请输入" label-align="left" readonly /> -->
      </van-cell-group>
      <div v-if="!route.query.businessTripId" class="operation flex-box flex-ver-h">
        <van-button class="submit" round native-type="submit">
          <span>确定</span>
        </van-button>
      </div>
      <div v-else class="operation flex-box flex-ver-h">
        <van-button class="edit" round @click="editSubmit">
          <span>修改</span>
        </van-button>
        <van-button class="del" round @click="delSubmit">
          <span>删除</span>
        </van-button>
      </div>
    </van-form>
    <!-- 预计出差时间 -->
    <van-popup v-model:show="showStartPicker" position="bottom">
      <van-date-picker
        v-model="fromTime"
        @confirm="fromTimeSubmit"
        @cancel="showStartPicker = false"
        title="选择出差时间"
      ></van-date-picker>
    </van-popup>
    <!-- 预计返岗时间 -->
    <van-popup v-model:show="showBackPicker" position="bottom">
      <van-date-picker
        v-model="toTime"
        @confirm="toTimeSubmit"
        @cancel="showBackPicker = false"
        title="选择出差时间"
      ></van-date-picker>
    </van-popup>
    <!-- 是否联合其他部门弹框 -->
    <van-popup v-model:show="showTypePicker" position="bottom">
      <van-picker :columns="columns" @confirm="onConfirmType" @cancel="showTypePicker = false" />
    </van-popup>
    <!-- 填写规范 -->
    <div class="tips mb200">
      <div class="tips-head">*填写规范</div>
      <span>
        1.使用规则：以部门为单位，每次出差须填写并发布行程信息；各主管员工自行登录OA查阅，形成出差动态使用工作习惯。<br />
        2.填写规则：下基层信息应提前填写，便于其他部门及时查询信息，一般建议不少于3-5天提前量，填写时间可以是待定时间或预计时间。<br />
        3.非看板范畴：属于本部门到中心/事业部等下辖二级机构的，或属于中长期专项蹲点的，涉密的工作，可不列入。<br />
        4.是否联合：根据本部门到基层办事性质，填写是否需要联合，专项专办、时间紧急等特殊情况的可以选择暂无。但填写“是否联合”，不作为是否联合的最终依据，由部门具体协商后决定最终结果，仅供其他部门信息预参考。<br />
        5.确定联合后，“事项内容、预计时间”由部门协商确定后，需二次更新行程动态。
      </span>
    </div>
  </div>
</template>

<script setup lang="ts">
import {
  h5businessTripAdd,
  h5businessTripInfo,
  h5businessTripEdit,
  h5businessTripDel,
  h5businessTripTeamAdd,
  h5businessTripTeamInfo,
  h5businessTripTeamEdit,
  h5businessTripTeamDel
} from "@/api/H5/trends";
import { useRouter } from "vue-router";
import { showConfirmDialog, showToast } from "vant";
import { parseTime, deepClone } from "@/utils";
import moment from "moment";
// import { useUserStore } from "@/store/modules/user";
// const userStore = useUserStore();
// const { userInfo } = storeToRefs(userStore);
const router = useRouter();
const route = useRoute();
const type: any = route.query.type;

const handleTouch = (e: any) => {
  e._isScroller = true;
};

const formOpts: any = reactive({
  formData: {
    expectStartTime: "", // 预计出差时间
    expectEndTime: "", //预计返岗时间
    jointType: "", // 是否联合其他部门
    content: "", // 内容
    headName: "", // 出差人
    initiateDepartment: "", // 发起部门
    otherMemberName: "", // 其他成员
    note: "" // 备注
  },
  teamData: {
    expectStartTime: "", // 预计出差时间
    expectEndTime: "", // 预计返岗时间
    name: "", // 姓名
    post: "", // 职务
    organizeName: "", // 所属组织
    destination: "", // 去向
    workContent: "" // 工作内容
    // operatorId: userInfo.value.userId // 填报人
  }
});
// 出差时间
const showStartPicker = ref(false);
const fromTime: any = ref([new Date().getFullYear(), new Date().getMonth() + 1, new Date().getDate()]); // 默认选中当天
const fromTimeSubmit = (res: any) => {
  if (type == 101) {
    formOpts.formData.expectStartTime = res.selectedValues.join("-");
  } else {
    formOpts.teamData.expectStartTime = res.selectedValues.join("-");
  }
  showStartPicker.value = false;
};

// 反岗时间
const showBackPicker = ref(false);
const toTime: any = ref([new Date().getFullYear(), new Date().getMonth() + 1, new Date().getDate()]); // 默认选中当天
const toTimeSubmit = (res: any) => {
  if (type == 101) {
    formOpts.formData.expectEndTime = res.selectedValues.join("-");
  } else {
    formOpts.teamData.expectEndTime = res.selectedValues.join("-");
  }
  showBackPicker.value = false;
};

// 是否联合其他部门
const showTypePicker = ref(false);
const columns = [
  { text: "是", value: 101 },
  { text: "否", value: 102 }
];
const onConfirmType = (selectedOptions: any) => {
  formOpts.formData.typeName = selectedOptions.selectedOptions[0]?.text;
  formOpts.formData.jointType = selectedOptions.selectedOptions[0]?.value;
  showTypePicker.value = false;
};

// 经营机构默认
// const operatorId: any = ref(userInfo.value.name); // 填报人
// const fillingTime: any = parseTime(new Date().getTime(), "{y}-{m}-{d}"); // 填报时间

const onSubmit = async () => {
  if (type == 101) {
    let params = deepClone(formOpts.formData);
    params.expectStartTime = moment(params.expectStartTime).startOf("day").valueOf();
    params.expectEndTime = moment(params.expectStartTime).startOf("day").valueOf();
    if (params.expectStartTime <= params.expectEndTime) {
      let res = await h5businessTripAdd(params);
      if (res.code === 20000) {
        router.push({
          path: "/h5/trends"
        });
      }
    } else {
      showToast("返岗时间不能早于出差时间");
    }
  } else {
    let params = deepClone(formOpts.teamData);
    params.expectStartTime = moment(params.expectStartTime).startOf("day").valueOf();
    params.expectEndTime = moment(params.expectStartTime).startOf("day").valueOf();
    if (params.expectStartTime <= params.expectEndTime) {
      let res = await h5businessTripTeamAdd(params);
      if (res.code === 20000) {
        router.push({
          path: "/h5/trends"
        });
      }
    } else {
      showToast("返岗时间不能早于出差时间");
    }
  }
};
const editSubmit = async () => {
  showConfirmDialog({
    title: "确定修改动态？",
    confirmButtonColor: "#004A9A",
    width: "80%"
  })
    .then(async () => {
      // 确认.
      if (type == 101) {
        console.log("总部");
        let params = deepClone(formOpts.formData);
        params.businessTripId = route.query.businessTripId;
        params.expectStartTime = moment(params.expectStartTime).startOf("day").valueOf();
        params.expectEndTime = moment(params.expectEndTime).startOf("day").valueOf();
        if (params.expectStartTime <= params.expectEndTime) {
          let res = await h5businessTripEdit(params);
          if (res.code === 20000) {
            showToast("修改成功");
            setTimeout(() => {
              router.push("/h5/trends");
            }, 500);
          }
        } else {
          showToast("返岗时间不能早于出差时间");
        }
      } else {
        console.log("经营班子");
        let params = deepClone(formOpts.teamData);
        params.businessTripTeamId = route.query.businessTripId;
        params.expectStartTime = moment(params.expectStartTime).startOf("day").valueOf();
        params.expectEndTime = moment(params.expectEndTime).startOf("day").valueOf();
        if (params.expectStartTime <= params.expectEndTime) {
          let res = await h5businessTripTeamEdit(params);
          if (res.code === 20000) {
            showToast("修改成功");
            setTimeout(() => {
              router.push("/h5/trends");
            }, 500);
          }
        } else {
          showToast("返岗时间不能早于出差时间");
        }
      }
    })
    .catch(() => {
      // 取消
    });
};
const delSubmit = async () => {
  showConfirmDialog({
    title: "确定删除动态？",
    confirmButtonColor: "#004A9A",
    width: "80%"
  })
    .then(async () => {
      // 确认
      if (type == 101) {
        let params = {
          businessTripId: route.query.businessTripId
        };
        let res = await h5businessTripDel(params);
        if (res.code === 20000) {
          showToast("删除成功");
          setTimeout(() => {
            router.push("/h5/trends");
          }, 500);
        }
      } else {
        let params = {
          businessTripTeamId: route.query.businessTripId
        };
        let res = await h5businessTripTeamDel(params);
        if (res.code === 20000) {
          showToast("删除成功");
          setTimeout(() => {
            router.push("/h5/trends");
          }, 500);
        }
      }
    })
    .catch(() => {
      // 取消
    });
};

window.onload = function () {
  document.addEventListener("touchstart", function (event) {
    if (event.touches.length > 1) {
      event.preventDefault();
    }
  });

  document.addEventListener("gesturestart", function (event) {
    event.preventDefault();
  });
};

const getInfo = async () => {
  if (type == 101) {
    console.log("总部");
    let params = {
      businessTripId: route.query.businessTripId
    };
    let res = await h5businessTripInfo(params);
    if (res.code === 20000) {
      formOpts.formData = res.data;
      formOpts.formData.expectStartTime = parseTime(res.data.expectStartTime, "{y}-{m}-{d}");
      formOpts.formData.expectEndTime = parseTime(res.data.expectEndTime, "{y}-{m}-{d}");
      if (res.data.jointType === 101) {
        formOpts.formData.typeName = "是";
      } else if (res.data.jointType === 102) {
        formOpts.formData.typeName = "否";
      }
    }
  } else {
    console.log("经营班子");
    let params = {
      businessTripTeamId: route.query.businessTripId
    };
    let res = await h5businessTripTeamInfo(params);
    if (res.code === 20000) {
      formOpts.teamData = res.data;
      formOpts.teamData.expectStartTime = parseTime(res.data.expectStartTime, "{y}-{m}-{d}");
      formOpts.teamData.expectEndTime = parseTime(res.data.expectEndTime, "{y}-{m}-{d}");
    }
  }
};
onMounted(() => {
  if (route.query.businessTripId) {
    getInfo();
  }
});
</script>

<style scoped lang="scss">
:deep(.van-cell.van-field) {
  padding-left: 0;
  padding-right: 0;
}
:deep(.van-cell__title).van-field__label {
  width: 220px;
}
// :deep(.van-cell__title).van-field__label.van-field__label--top label {
//   font-weight: 400;
// }
// :deep(.van-cell__title).van-field__label.van-field__label--left label {
//   font-weight: 400;
// }
// :deep(.van-cell__title) {
//   display: flex;
//   align-items: center;
//   font-family: PingFangSC, PingFang SC;
//   font-weight: 400;
//   font-size: 30px;
//   color: #333;
//   line-height: 30px;
//   text-align: left;
//   font-style: normal;
// }
.mb200 {
  margin-bottom: 200px;
}
html,
body {
  touch-action: manipulation;
  overflow: hidden;
  width: 100%;
  height: 100%;
}

body {
  position: fixed;
  zoom: 100%;
}
.h5-trendsAdd {
  height: auto;
  display: flex;
  flex-direction: column;
  //   background: #f2f2f5;
  background: #fff;
  .submit {
    margin-top: auto;
    margin-bottom: 70px;
    .button {
      width: 590px;
      height: 106px;
      background: $primary-default-color;
      border-radius: 100px;
      span {
        height: 50px;
        font-size: 36px;
        font-weight: 500;
        color: #ffffff;
        line-height: 50px;
      }
    }
  }
  .operation {
    width: 100%;
    height: 190px;
    background: rgba($color: #fff, $alpha: 0);
    position: fixed;
    bottom: 0;
    padding: 23px 40px;
    .submit {
      width: 590px;
      height: 106px;
      background: $primary-default-color;
      border-radius: 100px;
      span {
        height: 50px;
        font-size: 36px;
        font-weight: 500;
        color: #ffffff;
        line-height: 50px;
      }
    }
    .edit {
      margin-right: 20px;
      width: calc(50% - 10px);
      height: 106px;
      background: $primary-default-color;
      span {
        height: 50px;
        font-size: 36px;
        font-weight: 500;
        color: #ffffff;
        line-height: 50px;
      }
    }
    .del {
      width: calc(50% - 10px);
      height: 106px;
      span {
        height: 50px;
        font-size: 36px;
        font-weight: 500;
        color: $primary-default-color;
        line-height: 50px;
      }
    }
  }
  .tips {
    padding: 40px 16px;
    background: #fff;
    .tips-head {
      margin-bottom: 20px;
      font-weight: 700;
      height: 50px;
    }
    span {
      font-size: 30px;
    }
  }
}
</style>
