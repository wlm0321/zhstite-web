<template>
  <div class="addCarousle">
    <breadcrumb
      class="ml20"
      value="roleManage"
      :breadcrumbList="breadcrumbList"
      :breadcrumbTitle="breadcrumbTitle"
      @tab-back="tabBack"
    ></breadcrumb>
    <!-- 表单 -->
    <t-layout-page class="mt20 addCarousleFrom">
      <t-layout-page-item>
        <t-form ref="addCarousle" v-model="formOpts.ref" :formOpts="formOpts" :widthSize="1">
          <template #imageUrl>
            <div class="felx-box flex-direction-c">
              <uploadOne
                v-model:imgUrl="formOpts.formData.imageUrl"
                :validFormat="['jpg', 'png']"
                :class="'news-uploader'"
              ></uploadOne>
              <div class="hint">支持扩展名：.jpg .png</div>
            </div>
          </template>
          <template #ynShow>
            <el-radio-group v-model="formOpts.formData.ynShow" class="ml-4">
              <el-radio :value="1" size="large">显示</el-radio>
              <el-radio :value="0" size="large">隐藏</el-radio>
            </el-radio-group>
          </template>
        </t-form>
      </t-layout-page-item>
    </t-layout-page>
  </div>
</template>

<script setup lang="ts">
import uploadOne from "@/components/uploadOne/index.vue";
import { useRouter, useRoute } from "vue-router";
import { sloganAdd, sloganInfo, sloganEdit } from "@/api/System/tagline/index";
const { proxy } = getCurrentInstance() as any;
const $ElMessage = proxy.$ElMessage;
import { validateLimit } from "@/utils/validate";
import { useTabsStore } from "@/store/modules/tabs";
import { enumsList } from "@/api/index";

const router = useRouter();
const route = useRoute();

import breadcrumb from "@/components/breadcrumb/index.vue";
const tabsStore = useTabsStore();
const breadcrumbTitle = ref("返回");
const breadcrumbList = reactive([
  { name: "运营中心", path: "/operation" },
  { name: "添加宣传语", path: "" }
]);
// 数字校验
const validatorNumber = (rule: { message: string | undefined }, value: string, callback: any) => {
  if (value) {
    formOpts.formData.rank = validateLimit(value);
    callback();
  } else {
    callback(new Error(rule.message));
  }
};
const tabBack = (val: any) => {
  tabsStore.setSystemState("operationValue", "carousel");
  router.push(val.path);
};
// 提交formOpts.ref 方式form表单
const submitForm = () => {
  formOpts.ref.validate(async (valid: any) => {
    if (!valid) return;
    let postData = {
      ...formOpts.formData
    };
    if (breadcrumbList[1].name === "编辑宣传语") {
      postData.roleId = route.query.roleId;
      let res = await sloganEdit(postData);
      if (res.code === 20000) {
        $ElMessage.success({ message: "修改成功" });
        tabBack(breadcrumbList[0]);
      }
    } else {
      let res = await sloganAdd(postData);
      if (res.code === 20000) {
        $ElMessage.success({ message: "新增成功" });
        tabBack(breadcrumbList[0]);
      }
    }
  });
};
// 重置form表单
const resetForm = () => {
  formOpts.formData = {
    title: null, // * 标题
    location: null,
    rank: "",
    imageUrl: "",
    ynShow: 1
  }; // 清空校验
  addCarousleForm.value.clearValidate();
};

// 获取ref
const addCarousleForm: any = ref<HTMLElement | null>(null);
const formOpts: any = reactive({
  ref: null,
  formData: {
    title: null, // * 标题
    location: null,
    rank: "",
    imageUrl: "",
    ynShow: 1
  },
  fieldList: [
    {
      label: "标题:",
      placeholder: "请输入标题",
      value: "title",
      type: "input",
      comp: "el-input",
      bind: { maxlength: 100 }
    },
    {
      label: "位置:",
      value: "location",
      type: "select-arr",
      comp: "el-select",
      list: "locationList",
      arrLabel: "key",
      arrKey: "value"
    },
    {
      label: "排序:",
      placeholder: "请输入排序",
      value: "rank",
      type: "input",
      comp: "el-input"
    },
    {
      label: "隐藏设置:",
      type: "ynShow",
      value: "ynShow",
      slotName: "ynShow"
    }
  ],
  rules: {
    title: [{ required: true, message: "请输入标题", trigger: "blur" }],
    location: [{ required: true, message: "请选择位置", trigger: "change" }],
    rank: [{ required: true, message: "请输入排序", trigger: "blur", validator: validatorNumber }],
    ynShow: [{ required: true, message: "请选择隐藏设置", trigger: "change" }]
  },
  operatorList: [
    { label: "提交", type: "primary", fun: submitForm, size: "default" },
    { label: "重置", type: "warning", fun: resetForm, size: "default" }
  ],
  // 相关列表
  listTypeInfo: {
    locationList: []
  }
});
const getTagLine = async () => {
  let postData = {
    sloganId: route.query.sloganId
  };
  let res = await sloganInfo(postData);
  if (res.code === 20000) {
    formOpts.formData = {
      ...res.data,
      rank: res.data.rank ? res.data.rank + "" : res.data.rank
    };
  }
};
let getEnumsList = async () => {
  let dataList = [123];
  Object.keys(dataList).forEach(async (item: any) => {
    let postData = {
      enumType: dataList[item]
    };
    let res = await enumsList(postData);
    if (res.code === 20000) {
      let typeList: { key: any; value: any }[] = [];
      res.data.array.map((item: { intro: any; code: any }) => {
        typeList.push({ key: item.intro, value: item.code });
      });
      if (dataList[item] === 123) {
        formOpts.listTypeInfo.locationList = typeList;
      }
    }
  });
};
watch(
  () => route.path,
  newPath => {
    if (newPath.includes("editTagLine")) {
      breadcrumbList[1].name = "编辑宣传语";
      getTagLine();
    }
  },
  { immediate: true }
);
onMounted(() => {
  getEnumsList();
});
</script>

<style scoped lang="scss">
.addCarousle {
  width: 100%;
  border-radius: 6px;
  background: #fff;

  .addCarousleFrom {
    padding: 20px 0;
    border-radius: 6px;
    width: 100%;

    .t_layout_page_item {
      width: 100%;
      min-width: 650px;
      max-width: 650px;
    }
  }
}
</style>
