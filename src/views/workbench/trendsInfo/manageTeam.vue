<template>
  <div class="manageTeam flex-box flex-direction-c">
    <div class="manageTeam-head mb16 flex-box flex-between">
      <div class="datePicker">
        <el-date-picker clearable value-format="x" v-model="fromStartTime" type="month" @change="search" placeholder="全部" />
        <!-- <el-input
          v-model="content"
          clearable
          @keyup.enter="search"
          class="ml10 mr9"
          style="width: 228px"
          placeholder="请输入关键词"
        >
          <template #suffix>
            <div @click="search()" class="flex-box">
              <el-icon class="el-input__icon"><Search /></el-icon> <span class="el-input__icon">查询</span>
            </div>
          </template>
        </el-input> -->
      </div>
      <div class="buttons">
        <el-input
          class="ml10 mr10 search-border"
          v-model="content"
          style="width: 228px"
          clearable
          @clear="search"
          placeholder="请输入关键字"
          @keyup.enter="search"
        >
          <template #prefix>
            <el-icon color="#004A9A">
              <Search />
            </el-icon>
          </template>
        </el-input>
        <el-button @click="search" type="primary">搜索</el-button>
        <el-button v-if="stringOperator('577558')" class="add" @click="add()">
          <el-icon class="mr5">
            <CirclePlus />
          </el-icon>
          <span>新增</span>
        </el-button>
        <el-button v-if="stringOperator('562710')" :class="currentIndex ? 'edit-click' : 'edit'" @click="edit()">
          <span>修改</span>
        </el-button>
        <el-button v-if="stringOperator('064494')" :class="currentIndex ? 'del-click' : 'del'" @click="trendDelete()">
          <span>删除</span>
        </el-button>
      </div>
    </div>
    <div v-if="list && list.length > 0" class="flex1" id="listBox" style="overflow-y: auto">
      <el-watermark class="flex1" :content="config.content" :font="config.font">
        <div class="mt16 content">
          <el-backtop target=".content" :visibility-height="10" :bottom="10" :right="20">
            <div class="topClassText">
              <el-icon> <ArrowUpBold /> </el-icon>顶部
            </div>
          </el-backtop>
          <el-timeline>
            <el-timeline-item
              v-for="(item, index) in list"
              :key="index"
              :timestamp="parseTime(item.expectStartTime, '{m}.{d}') || item.mouth"
              :class="{ active: item === currentIndex }"
              :placement="item.top"
              :hollow="item.hollow"
              :type="item.color"
              @click="checkTemplate(item)"
            >
              <div v-if="!item.hollow" class="snag"></div>
              <div v-if="!item.hollow" class="trends flex-box flex-between flex-ver-v">
                <div style="width: 240px">
                  <span class="content-text" style="font-size: 14px; font-weight: 400">{{ item.name }}</span>
                  ({{ item.post }})
                </div>
                <div style="color: grey; width: 180px">
                  去向：
                  <span style="color: black">{{ item.destination }}</span>
                </div>
                <div>
                  时间：{{ parseTime(item.expectStartTime, "{y}-{m}-{d}") }} 至 {{ parseTime(item.expectEndTime, "{y}-{m}-{d}") }}
                </div>
                <div style="color: grey; width: 280px">
                  工作内容：
                  <span class="content-text" style="font-weight: 400">{{ item.workContent }}</span>
                </div>
              </div>
            </el-timeline-item>
          </el-timeline>
        </div>
      </el-watermark>
    </div>

    <div v-else class="flex1 flex-box flex-ver">
      <noData></noData>
    </div>

    <dialogCom v-bind="DialogProps" ref="addForm" class="addForm" @submit="submitForm" @cancel="cancel" @close="closeForm">
      <t-layout-page>
        <t-layout-page-item>
          <t-form ref="TFormDemo" v-model="formOpts.ref" :formOpts="formOpts" :labelWidth="'110px'" />
        </t-layout-page-item>
      </t-layout-page>
    </dialogCom>
    <dialogCom v-bind="delDialogProps" ref="delDialog" :customClass="'delDialog'" @submit="deleteSubmit" title="删除">
      <div class="delText flx-center">是否删除该动态？</div>
    </dialogCom>
  </div>
</template>

<script setup lang="ts">
import dialogCom from "@/components/dialog/index.vue";
import { parseTime, stringOperator } from "@/utils";
import { storeToRefs } from "pinia";
import noData from "@/components/noData/index.vue";
import { useUserStore } from "@/store/modules/user";
const { proxy } = getCurrentInstance() as any;
const $ElMessage = proxy.$ElMessage;
import { cloneDeep } from "lodash";
import {
  businessTripTeamAdd,
  businessTripTeamList,
  businessTripTeamDelete,
  businessTripTeamInfo,
  businessTripTeamEdit
} from "@/api/workbench/businessTrip";

const userStore = useUserStore();
const { userInfo } = storeToRefs(userStore);
// const waterMark = ref(userInfo.value.name);
const config = reactive({
  content: `${userInfo.value.name} 中天控股`,
  font: {
    fontSize: 16,
    color: "rgba(51, 51, 51, 0.08)",
    fontFamily: "Vedana"
  }
});
const isEdit: any = ref();
const DialogProps = computed(() => {
  return {
    title: "新建行程",
    footer: true,
    width: "800px",
    footerBtnText: isEdit.value === true ? "修改" : "创建"
  };
});
const addForm = ref();
// addform
let start = parseTime(Date.now(), "{y}-{m}-{d}");
let end = parseTime(Date.now() + 86400000, "{y}-{m}-{d}");
let time = [start, end];
// getList
const content = ref();
const fromStartTime = ref();
const searchData: any = {
  fromStartTime: null,
  search: ""
};
// 搜索
const search = () => {
  searchData.search = content.value;
  searchData.fromStartTime = fromStartTime.value;
  getList(searchData);
};

const list = ref();
const getList = async (val: any) => {
  handleScroll();
  let postData = val;
  let res = await businessTripTeamList(postData);
  if (res.code === 20000) {
    let newList: any = [];
    let cloneList = cloneDeep(res.data.array);
    cloneList.reduce((newVal: any, oldVal: any) => {
      if (!newVal) {
        newList.push({
          mouth: parseTime(oldVal.createTime, "{y}-{m}"),
          hollow: true,
          color: "primary",
          top: "top"
        });
        newList.push({
          mouth: parseTime(oldVal.createTime, "{y}-{m}"),
          ...oldVal
        });
        return oldVal;
      } else {
        let oldMouth = parseTime(oldVal.createTime, "{y}-{m}");
        let currentMouth = parseTime(newVal.createTime, "{y}-{m}");
        let flag = oldMouth === currentMouth;
        let currentOldVal = { ...oldVal, mouth: parseTime(oldVal.createTime, "{y}-{m}") };
        if (!flag) newList.push({ mouth: parseTime(oldVal.createTime, "{y}-{m}"), hollow: true, color: "primary", top: "top" });
        newList.push(currentOldVal);
        return oldVal;
      }
    }, null);
    list.value = newList;
  }
};
const handleScroll = () => {
  let parents: any = document.getElementById("listBox");
  nextTick(() => {
    parents?.scrollTo({
      top: 0,
      behavior: "smooth" // 可选，使滚动平滑});
    });
  });
};
// 添加
const add = async () => {
  isEdit.value = false;
  await addForm.value?.openDialog();
  formOpts.formData.isEdit = false;
  formOpts.formData.operatorId = userInfo.value.userId;
  formOpts.formData.operatorName = userInfo.value.name;
  formOpts.formData.date = time;
  formOpts.formData.date1 = start;
  TFormDemo.value?.clearValidate();
};
// 编辑
const edit = async () => {
  isEdit.value = true;
  if (businessTripTeamId.value) {
    addForm.value?.openDialog();

    let res = await businessTripTeamInfo({ businessTripTeamId: businessTripTeamId.value });
    formOpts.formData = res.data;
    formOpts.formData.isEdit = true;
    formOpts.formData.date = [
      parseTime(res.data.expectStartTime, "{y}-{m}-{d}"),
      parseTime(res.data.expectEndTime, "{y}-{m}-{d}")
    ];
    formOpts.formData.date1 = res.data.createTime;
  } else {
    $ElMessage.warning({
      message: "请选择动态"
    });
  }
};
// 删除
const trendDelete = async () => {
  if (businessTripTeamId.value) {
    delDialog.value?.openDialog();
  } else {
    $ElMessage.warning({
      message: "请选择动态"
    });
  }
};
const delDialog = ref();
const delDialogProps = { footer: true };
const deleteSubmit = async () => {
  let postData = {
    businessTripTeamId: businessTripTeamId.value
  };
  let res = await businessTripTeamDelete(postData);
  if (res.code === 20000) {
    $ElMessage.success({ message: "操作成功" });
    getList(null);
  }
  delDialog.value.dialogVisible = false;
};

const TFormDemo: any = ref<HTMLElement | null>(null);
// 提交form表单
const submitForm = async () => {
  formOpts.ref.validate(async (valid: any) => {
    if (!valid) return;
    if (formOpts.formData.isEdit) {
      if (businessTripTeamId.value) {
        // 编辑
        let editData = cloneDeep(formOpts.formData);
        editData.businessTripTeamId = businessTripTeamId.value;
        editData.expectStartTime = Date.parse(formOpts.formData.date[0]);
        editData.expectEndTime = Date.parse(formOpts.formData.date[1]);
        let res = await businessTripTeamEdit(editData);
        if (res.code === 20000) {
          $ElMessage.success({ message: "修改成功" });
          addForm.value.dialogVisible = false;
        }
      }
    } else {
      // 新增
      let addData = cloneDeep(formOpts.formData);
      addData.operatorId = userInfo.value.userId;
      addData.operatorName = userInfo.value.name;
      addData.expectStartTime = Date.parse(formOpts.formData.date[0]);
      addData.expectEndTime = Date.parse(formOpts.formData.date[1]);
      addData.createTime = Date.parse(formOpts.formData.date1);
      let res = await businessTripTeamAdd(addData);
      if (res.code === 20000) {
        $ElMessage.success({ message: "添加成功" });
        formOpts.formData = {};
        addForm.value.dialogVisible = false;
      }
    }
    getList(null);
  });
};
// 取消
const cancel = () => {
  formOpts.formData = {};
  addForm.value.dialogVisible = false;
};
const closeForm = () => {
  formOpts.formData = {};
  addForm.value.dialogVisible = false;
};
const formOpts: any = reactive({
  ref: null,
  formData: {
    isEdit: null,
    date: null, // [预计出差开始时间,预计出差结束时间]
    expectStartTime: null, // 预计出差开始时间
    expectEndTime: null, // 预计出差结束时间
    name: null, // 姓名
    organizeName: null, // 所属组织
    post: null, // 职务
    destination: null, // 去向
    workContent: null, // 工作内容
    operatorId: null, // 填报人id
    operatorName: null, // 填报人name
    date1: null, // 填报时间回显
    createTime: null, // 填报时间
    businessTripTeamId: null // 动态id
  },
  fieldList: [
    {
      label: "预计出差时间",
      value: "date",
      type: "daterange",
      comp: "el-date-picker",
      widthSize: 1,
      bind: {
        rangeSeparator: "至",
        valueFormat: "YYYY-MM-DD"
      }
    },
    { label: "姓名", value: "name", type: "input", comp: "el-input", bind: { maxlength: 50 } },
    { label: "所属组织", value: "organizeName", type: "input", comp: "el-input", bind: { maxlength: 50 } },
    { label: "职务", value: "post", type: "input", comp: "el-input", bind: { maxlength: 50 } },
    { label: "去向", value: "destination", type: "input", comp: "el-input", bind: { maxlength: 50 } },
    { label: "工作内容", value: "workContent", type: "input", comp: "el-input", widthSize: 1, bind: { maxlength: 100 } },
    { label: "填报人", value: "operatorName", type: "input", comp: "el-input", bind: { maxlength: 50, disabled: true } },
    {
      label: "填报时间",
      value: "date1",
      comp: "el-date-picker",
      bind: { disabled: true }
    }
  ],
  rules: {
    date: [{ required: true, message: "请选择", trigger: "change" }],
    name: [{ required: true, message: "请输入姓名", trigger: "blur" }],
    organizeName: [{ required: true, message: "请输入所属组织", trigger: "blur" }],
    post: [{ required: true, message: "请输入职务", trigger: "blur" }],
    destination: [{ required: true, message: "请输入去向", trigger: "blur" }],
    workContent: [{ required: true, message: "请输入工作内容", trigger: "blur" }],
    operatorName: [{ required: true, message: "请输入填报人", trigger: "blur" }],
    date1: [{ required: true, message: "请选择填报时间", trigger: "change" }]
  }
  // operatorList: [
  //   { label: "创建", type: "primary", fun: submitForm, size: "large" },
  //   { label: "取消", type: "default", fun: cancel, size: "large" }
  // ]
});
// 设置选中默认为空
let currentIndex = ref();
// 设置动态ID默认为空
const businessTripTeamId = ref();
const checkTemplate = (item: any) => {
  if (businessTripTeamId.value === item.businessTripTeamId) {
    currentIndex.value = null;
    businessTripTeamId.value = null;
    return;
  }
  if (item.businessTripTeamId) {
    currentIndex.value = item;
    businessTripTeamId.value = item.businessTripTeamId;
  }
};
onMounted(() => {
  getList(null);
});
</script>

<style scope lang="scss">
::-webkit-scrollbar {
  width: 0; /* 隐藏滚动条 */
  height: 0;
}
.content-text {
  color: $primary-default-color;
}
.manageTeam {
  overflow: auto;
  width: 100%;
  height: 100%;
  padding: 20px;
  border-radius: 6px;
  background: #fff;

  .active {
    .trends {
      box-sizing: border-box;
      background: #edf3f9;
      border: 1px solid #004a9a;
    }
    .snag {
      box-sizing: border-box;
      background: #edf3f9;
      border-left: 1px solid #004a9a;
      border-bottom: 1px solid #004a9a;
    }
  }

  .manageTeam-head {
    .el-input__icon {
      cursor: pointer;
      color: $primary-default-color;
    }

    .buttons {
      .add {
        width: 80px;
        height: 30px;
        background: $primary-default-color;
        border-radius: 15px;
        span {
          font-weight: 400;
          color: #ffffff;
        }
      }

      .edit {
        width: 80px;
        height: 30px;
        background: #ffffff;
        border-radius: 15px;
        border: 1px solid #999;

        span {
          height: 12px;
          font-weight: 400;
          color: #999;
          line-height: 12px;
        }
      }
      .edit-click {
        width: 80px;
        height: 30px;
        background: #ffffff;
        border-radius: 15px;
        border: 1px solid $primary-default-color;

        span {
          height: 12px;
          font-weight: 400;
          color: $primary-default-color;
          line-height: 12px;
        }
      }

      .del {
        width: 80px;
        height: 30px;
        background: #ffffff;
        border-radius: 15px;
        border: 1px solid #999999;

        span {
          height: 12px;
          font-weight: 400;
          color: #999999;
          line-height: 12px;
        }
      }
      .del-click {
        width: 80px;
        height: 30px;
        background: #ffffff;
        border-radius: 15px;
        border: 1px solid #f56c6c;
        span {
          height: 12px;
          font-size: 14px;
          font-weight: 400;
          color: #f56c6c;
          line-height: 12px;
        }
      }
    }
    .buttons .add:hover {
      background: $primary-hover-color;
    }
  }

  .trends {
    cursor: pointer;
    padding: 13px 15px;
    width: 100%;
    border-radius: 6px;
    background: #f0f2f5;
    border: 1px solid transparent;
  }

  .content {
    flex: 1;
    overflow: hidden;
    overflow-y: scroll;
    padding: 10px 0;
  }

  .snag {
    position: absolute;
    top: 12px;
    left: 23px;
    width: 10px;
    height: 10px;

    background: #f0f2f5;
    transform: rotateZ(45deg);
  }

  // 时间线
  .el-timeline {
    padding-left: 84px;
  }

  .el-timeline-item__timestamp.is-top {
    position: relative;
    right: 110px;
    top: 3px;
    height: 18px;
    font-size: 18px;
    font-family: PingFangSC-Medium, PingFang SC;
    font-weight: 500;
    color: #333333;
    line-height: 18px;
  }

  .el-timeline-item {
    position: relative;

    .el-timeline-item__wrapper {
      top: -11px;
    }

    .el-timeline-item__timestamp.is-bottom {
      position: absolute;
      left: -40px;
      top: 3px;
    }
  }
  .t-form {
    padding: 20px 20px 0 0;
  }
  .t-form .asterisk-left .el-form-item__label {
    margin-left: 15px;
  }
}
</style>
