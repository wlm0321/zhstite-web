<template>
  <div class="travelTrends flex-box flex-direction-c">
    <div class="travelTrends-head mb16 flex-box flex-between">
      <div class="datePicker">
        <el-date-picker clearable value-format="x" v-model="fromStartTime" type="month" @change="search" placeholder="全部" />
        <!-- <el-input
          v-model="content"
          clearable
          @keyup.enter="search"
          class="ml10 mr9 search-border"
          @clear="search"
          style="width: 228px"
          placeholder="请输入搜索内容"
        >
          <template #suffix>
            <div @click="search()" class="flex-box">
              <el-icon class="el-input__icon"><Search /></el-icon> <span class="el-input__icon">查询</span>
            </div>
          </template>
        </el-input> -->

        <div class="myself ml10"><span>查看自己发布的</span><el-switch class="ml5" v-model="myself" @click="viewMyself()" /></div>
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
        <el-button v-if="stringOperator('430509')" class="add" @click="add()">
          <el-icon class="mr5"><CirclePlus /></el-icon>
          <span>新增</span>
        </el-button>
        <el-button v-if="stringOperator('491285')" :class="currentIndex ? 'edit-click' : 'edit'" @click="edit()">
          <span>修改</span>
        </el-button>
        <el-button v-if="stringOperator('021751')" :class="currentIndex ? 'del-click' : 'del'" @click="trendDelete()">
          <span>删除</span>
        </el-button>
      </div>
    </div>

    <div v-if="list && list.length > 0" class="flex1" id="listBox" style="overflow-y: auto">
      <el-watermark class="flex1 w100Per" :content="config.content" :font="config.font">
        <div class="mt16 content">
          <el-backtop target=".content" :visibility-height="10" :bottom="10" :right="20">
            <div class="topClassText">
              <el-icon><ArrowUpBold /></el-icon>顶部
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
              <div v-if="!item.hollow" class="trends flex-box flex-between">
                <div style="width: 50px">
                  <div class="trends-tit">出差人</div>
                  <div class="trends-text mt10">{{ item.headName }}</div>
                </div>
                <div style="width: 100px">
                  <div class="trends-tit">其他成员</div>
                  <div class="trends-text mt10 overText" :title="item.otherMemberName">{{ item.otherMemberName }}</div>
                </div>
                <div style="width: 100px">
                  <div class="trends-tit">预计出差时间</div>
                  <div class="trends-text mt10">{{ parseTime(item.expectStartTime, "{y}-{m}-{d}") }}</div>
                </div>
                <div style="width: 100px">
                  <div class="trends-tit">预计返岗时间</div>
                  <div class="trends-text mt10">{{ parseTime(item.expectEndTime, "{y}-{m}-{d}") }}</div>
                </div>
                <div style="width: 200px">
                  <div class="trends-tit">事项内容</div>
                  <div class="trends-con mt10 overText" :title="item.content">{{ item.content }}</div>
                </div>
                <div style="width: 150px">
                  <div class="trends-tit">事项发起部门</div>
                  <div class="trends-text mt10">{{ item.initiateDepartment }}</div>
                </div>

                <div style="width: 100px">
                  <div class="trends-tit">联合其他部门</div>
                  <div class="trends-text mt10">{{ item.jointType }}</div>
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
      <div class="tips">
        <span>
          *填写规范<br />
          1.使用规则：以部门为单位，每次出差须填写并发布行程信息；各主管员工自行登录OA查阅，形成出差动态使用工作习惯。<br />
          2.填写规则：下基层信息应提前填写，便于其他部门及时查询信息，一般建议不少于3-5天提前量，填写时间可以是待定时间或预计时间。<br />
          3.非看板范畴：属于本部门到中心/事业部等下辖二级机构的，或属于中长期专项蹲点的，涉密的工作，可不列入。<br />
          4.是否联合：根据本部门到基层办事性质，填写是否需要联合，专项专办、时间紧急等特殊情况的可以选择暂无。但填写“是否联合”，不作为是否联合的最终依据，由部门具体协商后决定最终结果，仅供其他部门信息预参考。<br />
          5.确定联合后，“事项内容、预计时间”由部门协商确定后，需二次更新行程动态。
        </span>
      </div>
    </dialogCom>
    <dialogCom v-bind="delDialogProps" ref="delDialog" :customClass="'delDialog'" @submit="deleteSubmit" title="删除">
      <div class="delText flx-center">是否删除该动态？</div>
    </dialogCom>
  </div>
</template>

<script setup lang="ts">
import { cloneDeep } from "lodash";
import dialogCom from "@/components/dialog/index.vue";
import { ref } from "vue";
import { parseTime, stringOperator } from "@/utils";
import { storeToRefs } from "pinia";
import { useUserStore } from "@/store/modules/user";
import { Search } from "@element-plus/icons-vue";
import {
  businessTripAdd,
  businessTripList,
  businessTripDelete,
  businessTripInfo,
  businessTripEdit
} from "@/api/workbench/businessTrip";
import noData from "@/components/noData/index.vue";
const { proxy } = getCurrentInstance() as any;
const $ElMessage = proxy.$ElMessage;

const userStore = useUserStore();
const { userInfo } = storeToRefs(userStore);
const config = reactive({
  content: `${userInfo.value.name} 中天控股`,
  font: {
    fontSize: 16,
    color: "rgba(51, 51, 51, 0.08)",
    fontFamily: "Vedana"
  }
});
// const DialogProps = { title: "", footer: true, width: "800px", footerBtnText: "确认" };
const DialogProps = computed(() => {
  return {
    title: isAdd.value ? "新建行程" : "修改行程",
    footer: true,
    width: "800px",
    footerBtnText: "确认"
  };
});

const isAdd = ref(true);
const addForm = ref();

const content = ref();
const fromStartTime = ref();
const searchData: any = {
  own: 0,
  fromStartTime: null
};
// 清除搜索
// const onClear = () => {};
// 搜索
const search = () => {
  searchData.content = content.value;
  searchData.fromStartTime = fromStartTime.value;
  getList(searchData);
};
// 查看自己发布的
const myself = ref(false);
const viewMyself = () => {
  if (myself.value == false) {
    searchData.own = 0;
  } else {
    searchData.own = 1;
  }
  searchData.content = content.value;
  getList(searchData);
};
// 添加弹框
const add = async () => {
  formOpts.formData = {};
  isAdd.value = true;
  formOpts.formData.isEdit = false;
  formOpts.formData.operatorId = userInfo.value.userId;
  formOpts.formData.operatorName = userInfo.value.name;
  formOpts.formData.date = time;
  formOpts.formData.date1 = start;
  await addForm.value?.openDialog();
  TFormDemo.value?.clearValidate();
};
const edit = async () => {
  if (businessTripId.value) {
    isAdd.value = false;
    addForm.value?.openDialog();
    TFormDemo.value?.clearValidate();
    let res = await businessTripInfo({ businessTripId: businessTripId.value });
    if (res.code === 20000) {
      formOpts.formData = res.data;
      formOpts.formData.isEdit = true;
      formOpts.formData.date = [
        parseTime(res.data.expectStartTime, "{y}-{m}-{d}"),
        parseTime(res.data.expectEndTime, "{y}-{m}-{d}")
      ];
      formOpts.formData.date1 = res.data.createTime;
    }
  } else {
    $ElMessage.warning({
      message: "请选择动态"
    });
  }
};
// 删除
const trendDelete = async () => {
  if (businessTripId.value) {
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
    businessTripId: businessTripId.value
  };
  let res = await businessTripDelete(postData);
  if (res.code === 20000) {
    $ElMessage.success({ message: "操作成功" });
    delDialog.value.dialogVisible = false;
    if (myself.value == false) {
      searchData.own = 0;
    } else {
      searchData.own = 1;
    }
    getList(searchData);
  }
};

const TFormDemo: any = ref<HTMLElement | null>(null);
// 提交form表单
const submitForm = async () => {
  formOpts.ref.validate(async (valid: any) => {
    if (!valid) return;
    if (formOpts.formData.isEdit) {
      if (businessTripId.value) {
        // 编辑
        let editForm = cloneDeep(formOpts.formData);
        editForm.businessTripId = businessTripId.value;
        editForm.expectStartTime = Date.parse(formOpts.formData.date[0]);
        editForm.expectEndTime = Date.parse(formOpts.formData.date[1]);
        let res = await businessTripEdit(editForm);
        if (res.code === 20000) {
          $ElMessage.success({ message: "修改成功" });
          addForm.value.dialogVisible = false;
        }
      } else {
        return;
      }
    } else {
      // 新增
      let addData = cloneDeep(formOpts.formData);
      addData.operatorId = userInfo.value.userId;
      addData.operatorName = userInfo.value.name;
      addData.expectStartTime = Date.parse(formOpts.formData.date[0]);
      addData.expectEndTime = Date.parse(formOpts.formData.date[1]);
      addData.createTime = Date.parse(formOpts.formData.date1);
      let res = await businessTripAdd(addData);
      if (res.code === 20000) {
        $ElMessage.success({ message: "添加成功" });
        formOpts.formData = {};
        addForm.value.dialogVisible = false;
      }
    }
    if (myself.value == false) {
      searchData.own = 0;
    } else {
      searchData.own = 1;
    }
    getList(searchData);
  });
};
// 取消
const cancel = () => {
  formOpts.formData = {};
};
const closeForm = () => {
  formOpts.formData = {};
};

let start = parseTime(Date.now(), "{y}-{m}-{d}");
let end = parseTime(Date.now() + 86400000, "{y}-{m}-{d}");
let time = [start, end];
const formOpts: any = reactive({
  ref: null,
  formData: {
    isEdit: null,
    date: null, // [预计出差开始时间,预计出差结束时间]
    expectStartTime: null, // 预计出差开始时间
    expectEndTime: null, // 预计出差结束时间
    content: null, // 事项内容
    initiateDepartment: null, // 发起部门
    headName: null, // 出差人
    otherMemberName: null, // 其他成员
    jointType: null, // 联合其他部门
    operatorName: null, // 填报人name
    operatorId: null, // 填报人id
    date1: null, // 填报时间回显
    createTime: null, // 填报时间
    note: null, // 描述
    businessTripId: null // 动态id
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
    { label: "事项内容", value: "content", type: "input", comp: "el-input", widthSize: 1, bind: { maxlength: 50 } },
    { label: "发起部门", value: "initiateDepartment", type: "input", comp: "el-input", bind: { maxlength: 50 } },
    { label: "出差人", value: "headName", type: "input", comp: "el-input", bind: { maxlength: 50 } },
    { label: "其他成员", value: "otherMemberName", type: "input", comp: "el-input", bind: { maxlength: 50 } },
    {
      label: "联合其他部门",
      value: "jointType",
      list: "jointTypeList",
      comp: "el-select",
      type: "select-arr",
      arrLabel: "key",
      arrKey: "value"
    },
    { label: "填报人", value: "operatorName", type: "input", comp: "el-input", bind: { maxlength: 50, disabled: true } },
    {
      label: "填报时间",
      value: "date1",
      comp: "el-date-picker",
      bind: { disabled: true }
    },
    {
      label: "备注",
      value: "note",
      type: "textarea",
      comp: "el-input",
      widthSize: 1,
      bind: { maxlength: 100 }
    }
  ],
  rules: {
    date: [{ required: true, message: "请选择", trigger: "change" }],
    content: [{ required: true, message: "请输入事项内容", trigger: "blur" }],
    headName: [{ required: true, message: "请输入出差人", trigger: "blur" }],
    jointType: [{ required: true, message: "请选择是否联合其他部门", trigger: "change" }],
    operatorName: [{ required: true, message: "", trigger: "blur" }],
    date1: [{ required: true, message: "", trigger: "change" }]
  },
  operatorList: [
    // { label: "创建", type: "primary", fun: submitForm, size: "large" },
    // { label: "取消", type: "default", fun: cancel, size: "large" }
  ],
  listTypeInfo: {
    // 联合其他部门
    jointTypeList: [
      { key: "已联合", value: 101 },
      { key: "暂无", value: 102 }
    ]
  }
});
const list = ref();
// 动态信息列表
const getList = async (val: any) => {
  handleScroll();
  let postData = val;
  let res = await businessTripList(postData);
  if (res.code === 20000) {
    const aList = res.data.array;
    const bList = aList.map((item: any) => {
      if (item.jointType === 101) {
        return { ...item, jointType: "已联合" };
      }
      if (item.jointType === 102) {
        return { ...item, jointType: "暂无" };
      }
    });
    let newList: any = [];
    let cloneList = cloneDeep(bList);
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
onMounted(() => {
  getList(null);
});
// 设置选中默认为空
let currentIndex = ref();
// 设置动态ID默认为空
const businessTripId = ref();
const checkTemplate = (item: any) => {
  if (businessTripId.value === item.businessTripId) {
    currentIndex.value = null;
    businessTripId.value = null;
    return;
  }
  if (item.businessTripId) {
    currentIndex.value = item;
    businessTripId.value = item.businessTripId;
  }
};
</script>

<style scope lang="scss">
::-webkit-scrollbar {
  width: 0; /* 隐藏滚动条 */
  height: 0;
}
.travelTrends::-webkit-scrollbar {
  width: 0;
  height: 0;
}
.travelTrends {
  overflow: auto;
  height: 100%;
  padding: 20px;
  border-radius: 6px;
  width: 100%;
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
  .el-timeline-item__node--normal {
    height: 7px;
    width: 7px;
    left: 1.5px;
  }
  .el-timeline-item__node.is-hollow {
    height: 11px !important;
    width: 11px !important;
    left: -0.5px !important;
  }
  .travelTrends-head {
    // height: 30px;
    .datePicker {
      .myself {
        display: inline-block;
        font-size: 14px;
      }
      .el-input__icon {
        cursor: pointer;
        color: $primary-default-color;
      }
    }
    .buttons {
      .add {
        width: 80px;
        height: 30px;
        background: $primary-default-color;
        border-radius: 15px;
        border: none;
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
        // border: 1px solid #2e65df;
        span {
          height: 12px;
          font-size: 14px;
          font-weight: 400;
          color: #999;
          // color: #2e65df;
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
          font-size: 14px;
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
          font-size: 14px;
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
    box-sizing: border-box;
    cursor: pointer;
    padding: 13px 15px;
    width: 100%;
    // height: 60px;
    border-radius: 6px;
    border: 1px solid transparent;
    background: #f0f2f5;
    .trends-tit {
      height: 12px;
      font-size: 14px;
      font-weight: 400;
      color: #666666;
      line-height: 12px;
    }
    .trends-text {
      width: 100%;
      height: auto;
      font-size: 14px;
      font-weight: 400;
      color: #333333;
      // line-height: 12px;
    }
    .overText {
      // white-space: nowrap; /* 设置文字在一行显示，不能换行 */
      // overflow: hidden; /* 文字长度超出限定宽度，则隐藏超出的内容 */
      // text-overflow: ellipsis; /* 规定当文本溢出时，显示省略符号来代表被修剪的文本 */
      display: -webkit-box;
      overflow: hidden;
      -webkit-box-orient: vertical;
      -webkit-line-clamp: 2;
    }
    // 事项内容
    .trends-con {
      height: auto;
      font-size: 14px;
      font-weight: 400;
      color: $primary-default-color;
      // line-height: 12px;
    }
  }
  .content {
    flex: 1;
    width: 100%;
    overflow: hidden;
    // overflow-y: scroll;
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
  .addForm {
    .tips {
      background: #f0f2f5;
      border-radius: 3px;
      padding: 10px 13px 6px;
      span {
        font-size: 12px;
        font-weight: 400;
        color: #666666;
        line-height: 16px;
      }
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
