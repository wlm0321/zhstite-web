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
import { bannerAdd, bannerInfo, bannerEdit } from "@/api/System/carousel/index";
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
  { name: "添加轮播", path: "" }
]);
// 数字校验
const validatorNumber = (rule: { message: string | undefined }, value: string, callback: () => void) => {
  if (value) {
    console.log(validateLimit(value));
    formOpts.formData.rank = validateLimit(value);
    callback();
  } else {
    callback();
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
    if (breadcrumbList[1].name === "编辑轮播") {
      postData.roleId = route.query.roleId;
      let res = await bannerEdit(postData);
      if (res.code === 20000) {
        $ElMessage.success({ message: "修改成功" });
        tabBack(breadcrumbList[0]);
      }
    } else {
      let res = await bannerAdd(postData);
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
      bind: { maxlength: 10 }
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
      label: "新闻封面:",
      type: "imageUrl",
      value: "imageUrl",
      slotName: "imageUrl"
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
    imageUrl: [{ required: true, message: "请选择图片", trigger: "change" }],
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
const getCarousle = async () => {
  let postData = {
    bannerId: route.query.bannerId
  };
  let res = await bannerInfo(postData);
  if (res.code === 20000) {
    formOpts.formData = {
      ...res.data,
      rank: res.data.rank ? res.data.rank + "" : res.data.rank
    };
  }
};
let getEnumsList = async () => {
  let dataList = [122];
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
      if (dataList[item] === 122) {
        formOpts.listTypeInfo.locationList = typeList;
        console.log(formOpts.listTypeInfo.locationList);
      }
    }
  });
};
watch(
  () => route.path,
  newPath => {
    if (newPath.includes("editCarousle")) {
      breadcrumbList[1].name = "编辑轮播";
      getCarousle();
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

:deep(.news-uploader) {
  .el-upload {
    width: 120px;
    height: 120px;
    border: 1px dashed var(--el-border-color);
    border-radius: 6px;
    cursor: pointer;
    position: relative;
    overflow: hidden;
    -webkit-transition: var(--el-transition-duration-fast);
    transition: var(--el-transition-duration-fast);
  }

  img {
    width: 120px;
    height: 120px;
    border-radius: 6px;
  }
}
</style>
