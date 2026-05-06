<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-10-07 13:50:43
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-04-28 10:40:22
 * @Description: 
 * @FilePath: \ztportal-web\src\views\system\organizationFrame\components\addStaff.vue
 * 
-->
<template>
  <div class="addStaff">
    <breadcrumb
      class="ml20"
      value="personnelManage"
      :breadcrumbList="breadcrumbList"
      :breadcrumbTitle="breadcrumbTitle"
      @tab-back="tabBack"
    >
    </breadcrumb>
    <el-scrollbar>
      <t-layout-page class="t_module_form mt10">
        <t-layout-page-item>
          <t-module-form ref="sourceForm" :widthSize="3" :formOpts="formOpts" :submit="submit">
            <template #slotPhone>
              <el-input
                v-model="formOpts.essentialInformation.opts.formData.phone"
                placeholder="请输入手机号"
                show-password
                type="password"
                :disabled="StaffInfoData?.source === 102"
              >
                <template #append>
                  <el-button
                    class="phone_btn"
                    :class="{ phone_active: formOpts.essentialInformation.opts.formData.hidePhone === 1 }"
                    @click="
                      formOpts.essentialInformation.opts.formData.hidePhone = formOpts.essentialInformation.opts.formData
                        .hidePhone
                        ? 0
                        : 1
                    "
                    >隐藏</el-button
                  >
                </template>
              </el-input>
            </template>
            <template #postInformation>
              <el-form :inline="true" :model="postInformationForm" label-width="120px" ref="ruleFormRef" class="posts">
                <div v-for="(post, index) in postInformationForm.posts" :key="index + new Date().getTime()">
                  <el-form-item
                    label="岗位"
                    :prop="'posts.' + index + '.postId'"
                    :rules="{
                      required: true,
                      message: '请选择岗位',
                      trigger: 'blur'
                    }"
                  >
                    <div class="flex-box">
                      <el-input
                        @click="changeParentIdDialog(index)"
                        readonly
                        v-model="post.postName"
                        class="w-50 m-2"
                        placeholder="请选择"
                        :suffix-icon="Search"
                        :disabled="StaffInfoData?.source === 102"
                      ></el-input>
                      <el-checkbox
                        v-model="post.type"
                        label="主任职"
                        class="ml20"
                        @click="changePostType(index)"
                        :disabled="StaffInfoData?.source === 102"
                      ></el-checkbox>
                    </div>
                  </el-form-item>
                  <el-form-item
                    label="单位"
                    :prop="'posts.' + index + '.companyName'"
                    disabled
                    :rules="{
                      required: true,
                      message: '请选择岗位',
                      trigger: 'blur'
                    }"
                  >
                    <el-input disabled v-model="post.companyName" class="w-50 m-2" placeholder="请选择"></el-input>
                  </el-form-item>
                  <el-form-item
                    label="部门/项目部"
                    :prop="'posts.' + index + '.organizeName'"
                    disabled
                    :rules="{
                      required: true,
                      message: '请选择岗位',
                      trigger: 'blur'
                    }"
                  >
                    <div class="flex-box widthAll">
                      <el-input disabled v-model="post.organizeName" class="widthAll m-2" placeholder="请选择"></el-input>
                      <el-button
                        :disabled="StaffInfoData?.source === 102"
                        type="danger"
                        round
                        class="btn_delete ml20"
                        v-if="index !== 0"
                        @click="deletePost(index)"
                        >删除</el-button
                      >
                    </div>
                  </el-form-item>
                </div>
                <el-form-item label="增加岗位" class="hiddenText">
                  <el-button
                    type="primary"
                    round
                    icon="Plus"
                    class="mt10"
                    @click="addPost"
                    :disabled="StaffInfoData?.source === 102"
                    >增加岗位</el-button
                  >
                </el-form-item>
              </el-form>
            </template>
            <template #placeList>
              <el-cascader
                v-model="placeId"
                :options="cascaderList"
                :props="placeIdProps"
                @change="handlePlaceChange"
                :disabled="StaffInfoData?.source === 102"
              />
            </template>
            <template #areaList>
              <el-cascader
                v-model="areaId"
                :options="cascaderList"
                :props="placeIdProps"
                @change="handleAreaChange"
                :disabled="StaffInfoData?.source === 102"
              />
            </template>
            <template #footer>
              <el-button type="primary" @click="submitForm()">保存</el-button>
              <el-button @click="clearValidate">重置</el-button>
            </template>
          </t-module-form>
        </t-layout-page-item>
      </t-layout-page>
    </el-scrollbar>

    <postIdAddDialog
      v-if="dialogVisible"
      @refresh="refresh"
      @close-dialog-visible="closeDialogVisible"
      ref="postIdAddRef"
      :type="102"
    ></postIdAddDialog>
  </div>
</template>

<script setup lang="ts">
import breadcrumb from "@/components/breadcrumb/index.vue";
import { useRouter, useRoute } from "vue-router";
import { enumsList, areaTree } from "@/api/index";
import { Search } from "@element-plus/icons-vue";
import postIdAddDialog from "./postIdAddDialog.vue";
import { useTabsStore } from "@/store/modules/tabs";
import { deepClone } from "@/utils";
const { proxy } = getCurrentInstance() as any;
const $ElMessage = proxy.$ElMessage;
import type { FormInstance } from "element-plus";
import { staffAdd, staffInfo, staffEdit } from "@/api/System/staff/index";
import { isvalidatePhone, isvalidateIdCard, isvalidateEmail } from "@/utils/validate";
const tabsStore = useTabsStore();
const sourceForm: any = ref<HTMLElement | null>();
const ruleFormRef = ref<FormInstance>();
// 第一种：获取最终form表单数据
const submit = (form: any) => {
  console.log("最终提交数据", form);
};
const submitForm = async () => {
  sourceForm.value.saveHandle();
  ruleFormRef.value?.validate(async (valid: any) => {
    if (valid) {
      let posts = deepClone(postInformationForm.posts);
      posts.forEach((item: { type: any }) => {
        item.type = item.type ? 101 : 102;
      });
      let postData = {
        ...formOpts.essentialInformation.opts.formData,
        posts: posts,
        ...formOpts.education.opts.formData,
        placeId: placeId.value || "",
        areaId: areaId.value || "",
        ...formOpts.otherInformation.opts.formData
      };
      if (breadcrumbList[1].name === "编辑人员") {
        postData.staffId = route.query.staffId;
        let res = await staffEdit(postData);
        if (res.code === 20000) {
          $ElMessage.success({ message: "编辑成功" });
          tabBack(breadcrumbList[0]);
        }
      } else {
        let res = await staffAdd(postData);
        if (res.code === 20000) {
          $ElMessage.success({ message: "添加成功" });
          tabBack(breadcrumbList[0]);
        }
      }
    }
  });
};
const dialogVisible = ref(true);
const placeId = ref(); //籍贯id
const areaId = ref(); //住址id
const cascaderList = ref();
const placeIdProps = {
  checkStrictly: true,
  label: "name",
  value: "id"
};
const breadcrumbTitle = ref("返回");
const breadcrumbList = reactive([
  { name: "人员管理", path: "/organizationFrame" },
  { name: "添加人员", path: "" }
]);
const postIndex = ref(); //岗位选择的index
const postInformationForm: any = reactive<{
  posts: postsItem[];
}>({
  posts: [
    {
      companyName: "",
      organizeName: "",
      postId: "",
      postName: "",
      type: true
    }
  ]
});
interface postsItem {
  companyName: string;
  organizeName: string;
  postId: number | string; //岗位id
  postName: string;
  type: boolean; //可用值:101:主任职,102:兼职
}

const router = useRouter();
const route = useRoute();
const tabBack = (val: any) => {
  tabsStore.setSystemState("organizationValue", "personnelManage");
  router.push(val.path);
};
const clearValidate = () => {
  sourceForm.value.clearValidate();
};
const deletePost = (index: number) => {
  postInformationForm.posts.splice(index, 1);
  let every_result = postInformationForm.posts.every((item: any) => item.type === true);
  if (!every_result) {
    // 没有主任值标志
    let newPostInfor = deepClone(postInformationForm.posts);
    newPostInfor[0].type = true;
    postInformationForm.posts = newPostInfor;
  }
};
//手机号校验
const validatorPhone = (rule: any, value: string, callback: any) => {
  if ((value && !isvalidatePhone(value)) || !value) {
    callback(new Error(rule.message));
  } else {
    callback();
  }
};
// 身份证校验
const validatorIdCard = (rule: any, value: string, callback: any) => {
  if ((value && !isvalidateIdCard(value)) || !value) {
    callback(new Error(rule.message));
  } else {
    callback();
  }
};
// 邮箱校验
const validatorEmail = (rule: any, value: string, callback: any) => {
  if (value && !isvalidateEmail(value)) {
    callback(new Error(rule.message));
  } else {
    callback();
  }
};
const addPost = () => {
  postInformationForm.posts.push({
    companyName: "",
    organizeName: "",
    postId: "",
    postName: "",
    type: false
  });
};
const refresh = (val: any) => {
  //刷新
  postInformationForm.posts[postIndex.value] = {
    companyName: val.companyName,
    organizeName: val.organizeName,
    postId: val.postId,
    postName: val.name,
    type: postInformationForm.posts[postIndex.value].type
  };
  dialogVisible.value = false;
};
const closeDialogVisible = () => {
  dialogVisible.value = false;
};
const postIdAddRef = ref();
const changeParentIdDialog = async (index: number) => {
  postIndex.value = index;
  await (dialogVisible.value = true);
  postIdAddRef.value?.openDialog();
};
const changePostType = (index: number) => {
  let newPostInfor: postsItem[] = [];
  postInformationForm.posts.map((item: any, j: number) => {
    newPostInfor.push({ ...item, type: index === j ? true : false });
  });
  postInformationForm.posts = newPostInfor;
};
const handlePlaceChange = (val: any) => {
  if (val.length === 1) {
    $ElMessage.warning({ message: "请选择市级市区以下" });
  } else {
    placeId.value = val[val.length - 1];
  }
};
const handleAreaChange = (val: any) => {
  if (val.length === 1) {
    $ElMessage.warning({ message: "请选择市级市区以下" });
  } else {
    areaId.value = val[val.length - 1];
  }
};
// 数字校验
const validatorNumber = (rule: { message: string | undefined }, value: string, callback: () => void) => {
  if (value) {
    formOpts.essentialInformation.opts.formData.sortNumber = value.replace(/[^0-9]/g, "");
    callback();
  } else {
    callback();
  }
};
const formOpts: any = reactive({
  essentialInformation: {
    title: "基本信息",
    name: "essentialInformation",
    disabled: true,
    ref: null,
    opts: {
      formData: {
        hidePhone: 0,
        name: "", //姓名
        phone: "", // 手机号
        idCardNumber: "", // 身份证号
        gender: null, // *性别: 101:男 102:女
        email: "", // 邮箱
        sortNumber: null, // 排序码
        type: 105 // *用户类型  默认临时账号
      },
      fieldList: [
        {
          label: "姓名",
          value: "name",
          type: "input",
          comp: "el-input",
          bind: () => {
            return {
              disabled: StaffInfoData.value?.source === 102,
              maxlength: 10
            };
          }
        },
        {
          label: "手机号",
          value: "phone",
          type: "input",
          comp: "el-input",
          slotName: "slotPhone",
          bind: () => {
            return {
              disabled: StaffInfoData.value?.source === 102,
              maxlength: 11
            };
          }
        },
        {
          label: "身份证号码",
          value: "idCardNumber",
          type: "input",
          comp: "el-input",
          bind: () => {
            return {
              disabled: StaffInfoData.value?.source === 102,
              maxlength: 18
            };
          }
        },
        {
          label: "性别",
          value: "gender",
          type: "select-arr",
          comp: "el-select",
          list: "sexList",
          arrLabel: "key",
          arrKey: "value",
          bind: () => {
            return {
              disabled: StaffInfoData.value?.source === 102
            };
          }
        },
        {
          label: "邮箱",
          value: "email",
          type: "input",
          comp: "el-input",
          bind: () => {
            return {
              disabled: StaffInfoData.value?.source === 102
            };
          }
        },
        {
          label: "排序码",
          value: "sortNumber",
          type: "input",
          comp: "el-input",
          bind: () => {
            return {
              disabled: StaffInfoData.value?.source === 102,
              maxlength: 4
            };
          }
        }
        // {
        //   label: "用户类型",
        //   value: "type",
        //   type: "select-arr",
        //   comp: "el-select",
        //   list: "typeList",
        //   arrLabel: "key",
        //   arrKey: "value",
        //   bind: () => {
        //     return {
        //       disabled: true
        //     };
        //   }
        // }
      ],
      rules: {
        name: [{ required: true, message: "请输入姓名", trigger: "blur" }],
        phone: [{ required: true, message: "请输入手机号", trigger: "blur", validator: validatorPhone }],
        idCardNumber: [{ required: true, message: "请输入身份证号码", trigger: "blur", validator: validatorIdCard }],
        type: [{ required: true, message: "请选择用户类型", trigger: "change" }],
        gender: [{ required: true, message: "请选择", trigger: "change" }],
        email: [{ message: "请输入邮箱", trigger: "blur", validator: validatorEmail }],
        sortNumber: [{ message: "请输入", trigger: "blur", validator: validatorNumber }]
      },
      // 相关列表
      listTypeInfo: {
        sexList: [
          { key: "男", value: 101 },
          { key: "女", value: 102 }
        ],
        typeList: []
      }
    }
  },
  postInformation: {
    title: "岗位信息",
    name: "postInformation",
    disabled: true,
    ref: null,
    slotName: "postInformation"
  },
  education: {
    title: "学历/住址",
    name: "education",
    disabled: true,
    ref: null,
    opts: {
      formData: {
        education: "", //学历
        placeId: "", // 籍贯
        areaId: "",
        address: ""
      },
      fieldList: [
        {
          label: "最高学历",
          value: "education",
          type: "select-arr",
          comp: "el-select",
          list: "educationList",
          arrLabel: "key",
          arrKey: "value",
          bind: () => {
            return {
              disabled: StaffInfoData.value?.source === 102
            };
          }
        },
        {
          label: "籍贯",
          value: "placeId",
          slotName: "placeList"
        },
        {
          label: "住址",
          value: "areaId",
          slotName: "areaList"
        },
        {
          label: "详细地址",
          value: "address",
          type: "input",
          widthSize: 2,
          comp: "el-input",
          bind: () => {
            return {
              disabled: StaffInfoData.value?.source === 102,
              maxlength: 50
            };
          }
        }
      ],
      // 相关列表
      listTypeInfo: {
        educationList: [],
        cascaderList: []
      }
    }
  },
  otherInformation: {
    title: "其他信息",
    name: "otherInformation",
    disabled: true,
    ref: null,
    opts: {
      formData: {
        remark: "" // 备注
      },
      fieldList: [
        {
          label: "备注",
          value: "remark",
          type: "textarea",
          comp: "el-input",
          widthSize: 1,
          bind: () => {
            return {
              disabled: StaffInfoData.value?.source === 102,
              maxlength: 100
            };
          }
        }
      ]
    }
  }
});
let getEnumsList = async () => {
  let dataList = [118, 116];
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
      if (dataList[item] === 118) {
        formOpts.essentialInformation.opts.listTypeInfo.typeList = typeList;
      }
      if (dataList[item] === 116) {
        formOpts.education.opts.listTypeInfo.educationList = typeList;
      }
    }
  });
};
const getAreaTree = async () => {
  let res: any = await areaTree();
  if (res.code === 20000) {
    cascaderList.value = res.data.children;
  }
};
const StaffInfoData: any = ref({});
const getStaffInfo = async () => {
  let postData = {
    staffId: route.query.staffId
  };
  let res = await staffInfo(postData);
  if (res.code === 20000) {
    StaffInfoData.value = res.data;
    formOpts.essentialInformation.opts.formData = {
      name: res.data.name,
      phone: res.data.phone,
      idCardNumber: res.data.idCardNumber,
      gender: res.data.gender,
      email: res.data.email,
      sortNumber: res.data.sortNumber,
      type: res.data.type,
      hidePhone: res.data.hidePhone
    };
    formOpts.education.opts.formData = {
      education: res.data.education,
      placeId: res.data.placeId,
      areaId: res.data.areaId,
      address: res.data.address
    };
    placeId.value = res.data.placeId;
    areaId.value = res.data.areaId;
    res.data.posts.forEach((item: { type: any }) => (item.type = item.type === 101 ? true : false));
    postInformationForm.posts = res.data.posts || postInformationForm.posts;
    formOpts.otherInformation.opts.formData.remark = res.data.remark;
  }
};
watch(
  () => route.path,
  newPath => {
    if (newPath.includes("editStaff")) {
      breadcrumbList[1].name = "编辑人员";
      getStaffInfo();
    }
  },
  { immediate: true }
);
onMounted(() => {
  getEnumsList();
  getAreaTree();
});
</script>

<style scoped lang="scss">
.addStaff {
  display: flex;
  overflow: hidden;
  height: 100%;
  flex-direction: column;
  background: #fff;
  border-radius: 6px;

  .t_module_form {
    overflow: hidden;

    .handle_wrap .el-button {
      width: 100px;
      height: 32px;
    }
  }

  :deep(.posts) {
    .el-form-item {
      width: 33.3%;
      margin-right: 0;
    }

    .el-cascader {
      width: 100%;
    }
  }

  :deep(.el-collapse-item) {
    margin-top: 0;

    .collapse-item_title {
      font-weight: 600;
    }

    .hiddenText {
      .el-form-item__label {
        opacity: 0;
      }
    }
  }

  :deep(.handle_wrap) {
    justify-content: center;
  }

  :deep(.el-input-group__append) {
    background: transparent;
    box-shadow: none;
    border: 0;
  }

  .phone_btn {
    margin-left: 10px;
    border: 1px solid var(--el-border-color);
    background: #fff;
    color: var(--el-text-color-regular);

    &:hover {
      background: var(--el-color-primary);
      color: var(--el-color-white);
    }
  }

  .phone_active {
    background: var(--el-color-primary);
    color: var(--el-color-white);
  }
}
</style>
