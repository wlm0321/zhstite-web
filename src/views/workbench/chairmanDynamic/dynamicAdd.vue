<template>
  <div id="dynamic-detail">
    <breadcrumb
      class="breadcrumb"
      :breadcrumbList="breadcrumbList"
      :breadcrumbTitle="breadcrumbTitle"
      @tab-back="tabBack(breadcrumbList[1])"
    ></breadcrumb>
    <el-scrollbar>
      <t-layout-page class="mt20 pb60" style="width: 80%">
        <t-layout-page-item>
          <t-form ref="TFormDemo" v-model="formOpts.ref" :formOpts="formOpts">
            <template #slotTree>
              <el-radio-group v-model="formOpts.formData.portalType">
                <el-radio :value="101" @click="open">集团公开</el-radio>
                <el-radio :value="102" @click="changeParentIdDialog">指定组织查看</el-radio>
                <el-radio :value="103" @click="changePersonChargeIdDialog">指定人员查看</el-radio>
              </el-radio-group>
              <el-input style="width: 60%" readonly v-model="formOpts.formData.publishStaffName" placeholder="请选择"></el-input>
            </template>
            <template #content>
              <t-editor ref="editor" :value="formOpts.formData.content" :disabled="disabled" @get-content="getContent" />
            </template>
            <template #hideTime>
              <div class="flex-box" style="width: 200%">
                <el-select
                  v-model="formOpts.formData.portalHideType"
                  placeholder="请选择"
                  style="width: 20%"
                  @change="changeHideTime"
                >
                  <el-option v-for="item in hideTimeOptions" :key="item.value" :label="item.label" :value="item.value" />
                </el-select>
                <el-date-picker
                  v-if="formOpts.formData.portalHideType !== 101"
                  class="ml20"
                  style="width: 40%"
                  v-model="formOpts.formData.startHideTime"
                  type="date"
                  placeholder="请选择时间"
                />
              </div>
            </template>
            <template #isUp>
              <el-radio-group v-model="formOpts.formData.top" class="ml-4">
                <el-radio :value="1" size="large">是</el-radio>
                <el-radio :value="0" size="large">否</el-radio>
              </el-radio-group>
            </template>
          </t-form>
        </t-layout-page-item>
      </t-layout-page>
    </el-scrollbar>
    <parentIdAddDialog
      :code="124489"
      @organize="organize"
      :defaultChecked="formOpts.formData.organizeIds"
      ref="organizationRef"
      @refresh="refresh"
    ></parentIdAddDialog>
    <personAddDialog
      :code="124489"
      @staffinfo="staffInfo"
      :personList="personList"
      ref="personAddRef"
      @refresh="refresh"
    ></personAddDialog>
  </div>
</template>
<script setup lang="ts">
import breadcrumb from "@/components/breadcrumb/index.vue";
import { ref, reactive } from "vue";
import { parseTime, deepClone } from "@/utils";
import parentIdAddDialog from "./components/organizationDialog.vue";
import personAddDialog from "./components/personAddDialog.vue";
import TEditor from "@/components/TEditor/index.vue";
import { useRouter, useRoute } from "vue-router";
// import moment from "moment";
import { addChairman, chairmanInfo, chairmanEdit } from "@/api/chairman";
const { proxy } = getCurrentInstance() as any;
const $ElMessage = proxy.$ElMessage;
const route = useRoute();
const routePath = ref();
routePath.value = route.path.split("/");
const router = useRouter();
const breadcrumbTitle = ref("返回");
const breadcrumbList: any = ref([]);
if (route.query.trendsOfChairmanId) {
  breadcrumbList.value = reactive([
    { name: "董事长动态", path: `/${routePath.value[1]}/chairmanDynamic` },
    { name: "董事长动态管理", path: `/${routePath.value[1]}/chairmanDynamic/dynamicEdit` },
    { name: "编辑", path: "" }
  ]);
} else {
  breadcrumbList.value = reactive([
    { name: "董事长动态", path: `/${routePath.value[1]}/chairmanDynamic` },
    { name: "董事长动态管理", path: `/${routePath.value[1]}/chairmanDynamic/dynamicEdit` },
    { name: "新增", path: "" }
  ]);
}
const trendsOfChairmanId = useRoute();
const getChairmanInfo = () => {
  chairmanInfo(trendsOfChairmanId.query).then((res: any) => {
    formOpts.formData = res.data;

    formOpts.formData.topExpirationTime = parseTime(formOpts.formData.topExpirationTime, "{y}-{m}-{d}");
    formOpts.formData.body = "中天控股集团单位";
    if (formOpts.formData.portalType === 101) {
      formOpts.formData.publishStaffName = "集团公开";
    } else if (formOpts.formData.portalType === 102) {
      formOpts.formData.publishStaffName = res.data.organizeNames.toString();
    } else {
      formOpts.formData.publishStaffName = res.data.staffNames.toString();
      let arr: any = [];
      res.data.staffIds.map((v: any, index: number) => {
        arr.push({
          name: res.data.staffNames[index],
          staffId: v
        });
      });
      personList.value = arr;
    }
  });
};
if (trendsOfChairmanId.query.trendsOfChairmanId) {
  getChairmanInfo();
}

const organizationRef = ref();
const personAddRef = ref();
const hideTimeOptions = ref([
  { label: "不隐藏", value: 101 },
  { label: "3个月后", value: 102 },
  { label: "半年后", value: 103 },
  { label: "一年后", value: 104 },
  { label: "自定义日期", value: 105 }
]);
const TFormDemo: any = ref<HTMLElement | null>(null);
// 草稿
const saveDraft = () => {
  formOpts.ref.validate(async (valid: any) => {
    if (!valid) return;
    let formData = deepClone(formOpts.formData);
    formData.trendsOfChairmanStatus = 101;
    // formOpts.formData.startHideTime = "\u00A0";
    if (formOpts.formData.portalHideType === 101) {
      formData.startHideTime = null;
      formData.hide = 0;
    } else {
      formData.startHideTime = new Date(formData.startHideTime).getTime();
    }
    formData.portalHideType = formOpts.formData.portalHideType;
    formData.topExpirationTime = new Date(formData.topExpirationTime).getTime();
    formData.publishTime = new Date(formData.publishTime).getTime();
    if (trendsOfChairmanId.query.trendsOfChairmanId) {
      // 编辑
      chairmanEdit(formData).then((res: any) => {
        if (res.code === 20000) {
          $ElMessage.success({ message: "保存成功" });
          tabBack(breadcrumbList.value[1]);
        }
      });
    } else {
      // 新增
      addChairman(formData).then((res: any) => {
        if (res.code === 20000) {
          $ElMessage.success({ message: "保存成功" });
          tabBack(breadcrumbList.value[1]);
        }
      });
    }
  });
};

// 发布
const submitForm = () => {
  formOpts.ref.validate(async (valid: any) => {
    if (!valid) return;
    let formData = deepClone(formOpts.formData);
    formData.trendsOfChairmanStatus = 103;
    if (formOpts.formData.portalHideType === 101) {
      formData.startHideTime = null;
      formData.hide = 0;
    } else {
      formData.startHideTime = new Date(formData.startHideTime).getTime();
    }
    formData.portalHideType = formOpts.formData.portalHideType;
    formData.topExpirationTime = new Date(formData.topExpirationTime).getTime();
    formData.publishTime = new Date(formData.publishTime).getTime();
    if (trendsOfChairmanId.query.trendsOfChairmanId) {
      // 编辑
      let res = await chairmanEdit(formData);
      if (res.code === 20000) {
        $ElMessage.success({ message: "发布成功" });
        tabBack(breadcrumbList.value[1]);
      }
    } else {
      // 新增
      let res = await addChairman(formData);
      if (res.code === 20000) {
        $ElMessage.success({ message: "发布成功" });
        tabBack(breadcrumbList.value[1]);
      }
    }
  });
};
const tabBack = (val: any) => {
  router.push(val.path);
};
const refresh = () => {
  //刷新
};
// 改变隐藏时间
const changeHideTime = () => {
  const currentDate = new Date(new Date(new Date().toLocaleDateString()).getTime());
  // const currentDate = new Date(new Date(new Date().toLocaleDateString()).getTime() + 24 * 60 * 60 * 1000 - 1); //23.59
  let monthsToAdd = 0;
  if (formOpts.formData.portalHideType === 101) {
    formOpts.formData.startHideTime = null;
  } else {
    switch (formOpts.formData.portalHideType) {
      case 102:
        monthsToAdd = 3;
        break;
      case 103:
        monthsToAdd = 6;
        break;
      case 104:
        monthsToAdd = 12;
        break;
      case 105:
        formOpts.formData.startHideTime = "";
        return;
      default:
        return;
    }
    formOpts.formData.startHideTime = new Date(currentDate.getTime() + 30 * 24 * 60 * 60 * 1000 * monthsToAdd);
  }
};
const changeParentIdDialog = () => {
  organizationRef.value?.openDialog();
  if (formOpts.formData.portalType !== 102) {
    formOpts.formData.publishStaffName = "";
    formOpts.formData.staffIds = [];
    personList.value = [];
  }
};
const open = () => {
  formOpts.formData.publishStaffName = "集团公开";
  formOpts.formData.organizeIds = [];
  formOpts.formData.staffIds = [];
};
const organize = (obj: any) => {
  formOpts.formData.publishStaffName = obj.map((v: any) => v.name);
  formOpts.formData.organizeIds = obj.map((v: any) => v.id);
};
const personList: any = ref([]);
const changePersonChargeIdDialog = () => {
  personAddRef.value?.openDialog();
  if (formOpts.formData.portalType !== 103) {
    formOpts.formData.publishStaffName = "";
    formOpts.formData.organizeIds = [];
  }
};
const staffInfo = (val: any) => {
  formOpts.formData.publishStaffName = val.value.map((v: any) => v.name);
  formOpts.formData.staffIds = val.value.map((v: any) => v.staffId);
};
//自定义时间校验
const isTime = (rule: any, value: string, callback: any) => {
  if (formOpts.formData.portalHideType === 105 && formOpts.formData.startHideTime === "") {
    callback(new Error("请选择"));
  } else {
    callback();
  }
};
const formOpts: any = reactive({
  ref: null,
  formData: {
    title: null, // *标题
    content: "", // 内容
    introduction: "",
    body: "中天控股集团单位", //发布主体
    top: null, // 置顶
    publishTime: new Date().getTime(), // 发布时间
    topExpirationTime: new Date().getTime(), // 截止时间
    portalType: "",
    portalHideType: 101,
    startHideTime: null,
    hide: 0,
    trendsOfChairmanStatus: null,
    staffIds: "",
    organizeIds: [],
    parentId: ""
  },
  fieldList: [
    { label: "发布标题", value: "title", type: "input", comp: "el-input", bind: { maxlength: 200 }, widthSize: 1 },
    {
      label: "发布对象",
      value: "publishStaffName",
      widthSize: 1,
      slotName: "slotTree"
    },
    { label: "发布内容", value: "content", slotName: "content", widthSize: 1 },
    {
      label: "发布时间",
      value: "publishTime",
      type: "date",
      comp: "el-date-picker",
      widthSize: 2
    },
    {
      label: "发布主体",
      value: "body",
      type: "input",
      comp: "el-input",
      readonly,
      widthSize: 2,
      bind: () => {
        return {
          disabled: true
        };
      }
    },
    {
      label: "自动隐藏设置",
      value: "startHideTime",
      slotName: "hideTime",
      widthSize: 1
    },
    {
      label: "是否置顶",
      value: "top",
      // type: "switch",
      // comp: "el-switch",
      slotName: "isUp",
      widthSize: 1
      // event: "radio"
    },
    {
      label: "置顶截止时间",
      value: "topExpirationTime",
      type: "date",
      comp: "el-date-picker",
      widthSize: 2,
      bind: {
        valueFormat: "YYYY-MM-DD"
      }
    }
  ],
  operatorList: [
    { label: "立即发布", type: "primary", fun: submitForm, size: "large" },
    { label: "存草稿", type: "default", fun: saveDraft, size: "large" }
  ],
  rules: {
    title: [{ required: true, message: "请输入发布标题", trigger: "blur" }],
    content: [{ required: true, message: "请输入内容", trigger: "blur" }],
    publishStaffName: [{ required: true, message: "请选择发布对象", trigger: "change" }],
    publishTime: [{ required: true, message: "请选择发布时间", trigger: "change" }],
    top: [{ required: true, message: "请选择是否置顶", trigger: "change" }],
    startHideTime: [{ message: "请选择时间", trigger: "change", validator: isTime }]
  },
  // 相关列表
  listTypeInfo: {
    hobbyList: [
      { label: "集团公开", value: "101" },
      { label: "指定组织查看", value: "102" },
      { label: "指定人员查看", value: "103" }
    ],
    topList: [{ label: "置顶" }]
  }
});

const disabled = ref(false);

const getContent = (v: any) => {
  console.log(v.text);
  formOpts.formData.introduction = v.text;
  formOpts.formData.content = v.value;
};
</script>

<style scoped lang="scss">
.breadcrumb {
  padding: 20px 0px 10px 0px;
}
#dynamic-detail {
  overflow: hidden;
  width: 100%;
  height: 100%;
  background: #fff;
  padding: 0px 0px 20px 20px;
  border-radius: 6px;
  .back {
    width: 18px;
    height: 18px;
    margin-right: 5px;
  }
  .header-t {
    margin-top: 30px;
    margin-left: 20px;
    margin-bottom: 30px;
  }
}
.t_layout_page_item {
  padding: 0 !important;
}
</style>
