<template>
  <div class="mettingAddress">
    <breadcrumb class="ml20" :breadcrumbList="breadcrumbList" :breadcrumbTitle="breadcrumbTitle" @tab-back="tabBack"></breadcrumb>
    <div class="post_table flex-box flex-between">
      <t-query-condition :opts="opts" @submit="conditionEnter" :isExpansion="true" :isShowOpen="false"></t-query-condition>
      <div class="mr20">
        <el-button type="primary" round @click="addAddress">
          <el-icon class="mr5"><CirclePlus /></el-icon>新增</el-button
        >
      </div>
    </div>
    <t-layout-page class="flex-table pd020">
      <t-layout-page-item>
        <t-table
          :table="post.table"
          @size-change="handlesSizeChange"
          @page-change="handlesCurrentChange"
          :columns="post.table.columns"
        >
        </t-table>
      </t-layout-page-item>
    </t-layout-page>
    <dialogCom
      v-bind="DialogProps"
      ref="Dialog"
      :title="DialogPropsTitle"
      :width="'600px'"
      :top="'24vh'"
      @submit="submitForm"
      @cancel="resetForm"
    >
      <t-form class="tForm" ref="TFormDemo" v-model="formOpts.ref" :formOpts="formOpts" :widthSize="1">
        <template #companyIds>
          <el-select v-model="formOpts.formData.companyIds" placeholder="请选择" multiple>
            <el-option
              v-for="(item, index) in companyList"
              :key="item.name + index"
              :label="item.shortName ? item.shortName : item.name"
              :value="item.organizeId"
            />
          </el-select>
        </template>
        <template #floors>
          <el-input v-model.trim="formOpts.formData.floors" placeholder="请输入楼层数字用,分割"></el-input>
          <div class="font14">例：15F,18F,20F</div>
        </template>
      </t-form>
    </dialogCom>
    <dialogCom v-bind="delDialogProps" ref="delDialog" :customClass="'delDialog'" @submit="deleteSubmit" title="删除">
      <div class="delText flx-center">是否删除该地点？</div>
    </dialogCom>
  </div>
</template>

<script setup lang="ts">
import { meetingPlaceScopList, meetingPlaceAdd, meetingPlaceEdit, meetingPlaceDelete } from "@/api/workbench/metting";
import { myScopePortalOrganizes } from "@/api";
import dialogCom from "@/components/dialog/index.vue";
import { reactive, ref } from "vue";
import { useRouter, useRoute } from "vue-router";
const router = useRouter();
const route = useRoute();
const routePath = ref();
routePath.value = route.path.split("/");
import breadcrumb from "@/components/breadcrumb/index.vue";
import { deepClone } from "@/utils";
const { proxy } = getCurrentInstance() as any;
const $ElMessage = proxy.$ElMessage;
// parseTime
import { storeToRefs } from "pinia";
import { useUserStore } from "@/store/modules/user";
const userStore = useUserStore();
const { userInfo } = storeToRefs(userStore);
const companyId = ref();
companyId.value = userInfo.value.companyId;
//
const breadcrumbTitle = ref("返回");
const breadcrumbList = reactive([
  { name: "会议管理", path: `/${routePath.value[1]}/metting` },
  { name: "会议室管理", path: `/${routePath.value[1]}/metting/mettingManage` },
  { name: "地点维护", path: "" }
]);
const tabBack = () => {
  router.push(`/${routePath.value[1]}/metting/mettingManage`);
};

// 筛选条件
const opts = computed(() => {
  return {
    placeName: {
      label: "所在地点",
      value: "placeName",
      comp: "el-input",
      labelWidth: "90px"
    }
  };
});
// 表格操作
const conditionEnter = (data: any) => {
  getList(data);
};
const handlesSizeChange = (val: number) => {
  post.table.pageSize = val;
  getList("");
};
const handlesCurrentChange = (val: number) => {
  post.table.currentPage = val;
  getList("");
};
// 编辑
const DialogPropsTitle = ref("");
const editAddress = (data: any) => {
  console.log(data);
  formOpts.formData = deepClone(data);
  DialogPropsTitle.value = "编辑地点";
  Dialog.value?.openDialog();
};
const delAddress = (data: any) => {
  if (data.meetingPlaceId) {
    meetingPlaceId.value = data.meetingPlaceId;
    delDialog.value?.openDialog();
  }
};
const delDialog = ref();
const meetingPlaceId = ref();
const delDialogProps = { footer: true };
const deleteSubmit = async () => {
  let postData = {
    meetingPlaceId: meetingPlaceId.value
  };
  let res = await meetingPlaceDelete(postData);
  if (res.code === 20000) {
    $ElMessage.success({ message: "操作成功" });
    meetingPlaceId.value = null;
    delDialog.value.dialogVisible = false;
    getList("");
  }
};

const post = reactive({
  table: {
    total: 0,
    currentPage: 1,
    pageSize: 20,
    data: [],
    // 表头数据
    columns: [
      { prop: "placeName", label: "地点名称" },
      {
        label: "所在单位",
        render: (text: any, row: any) => {
          return h("div", {}, { default: () => row.companys.map((obj: any) => obj.companyName).join(" ") });
        }
      },
      { prop: "floors", label: "楼层范围" }
    ],
    // 操作
    operator: [
      {
        text: "编辑",
        fun: editAddress
      },
      {
        text: "删除",
        type: "danger",
        fun: delAddress
        // noshow: [{ key: "status", val: [101, 103, 105, 106, 107, 102] }]
      }
    ],
    operatorConfig: {
      label: "操作"
    }
  }
});
const getList = async (data: any) => {
  let params = {
    ...data,
    accessCode: 464302,
    companyId: companyId.value,
    page: post.table.currentPage,
    size: post.table.pageSize
  };
  let res = await meetingPlaceScopList(params);
  if (res.code === 20000) {
    post.table.data = res.data.array;
    post.table.total = res.data.totalSize;
  }
};
getList("");
// 弹框数据
const Dialog = ref<InstanceType<typeof dialogCom> | null>(null);
const DialogProps = { footer: true };
const TFormDemo: any = ref<HTMLElement | null>(null);
const addAddress = () => {
  formOpts.formData = formOpts.formData = Object.assign(formOpts.formData, {
    companyIds: [],
    companyName: "",
    placeName: "",
    floors: ""
  });
  DialogPropsTitle.value = "新增地点";
  Dialog.value?.openDialog();
};
interface companyList {
  name: string;
  shortName: string;
  organizeId: number;
}
const companyList = ref<companyList[]>([]);
const getmyCompanyList = async () => {
  // 我有权限的门户列表（不包含集团）
  let res = await myScopePortalOrganizes({ accessCode: "157847" });
  if (res.code === 20000) {
    companyList.value = res.data.array;
  }
  // myCompanyList().then((res: any) => {
  //   companyList.value = res.data.array;
  // });
};
getmyCompanyList();
const submitForm = () => {
  formOpts.ref.validate((valid: any) => {
    if (!valid) return;
    let params = deepClone(formOpts.formData);
    if (params.meetingPlaceId) {
      meetingPlaceEdit(params).then(() => {
        $ElMessage.success({ message: "编辑成功" });
        TFormDemo.value.clearValidate();
        Dialog.value!.dialogVisible = false;
        getList("");
      });
    } else {
      meetingPlaceAdd(params).then(() => {
        $ElMessage.success({ message: "新增成功" });
        TFormDemo.value.clearValidate();
        Dialog.value!.dialogVisible = false;
        getList("");
      });
    }
  });
};
const resetForm = () => {
  formOpts.formData = formOpts.formData = Object.assign(formOpts.formData, {
    companyIds: [],
    companyName: "",
    placeName: "",
    floors: ""
  });
  // 清空校验
  TFormDemo.value?.clearValidate();
  Dialog.value!.dialogVisible = false;
};
const formOpts: any = reactive({
  ref: null,
  formData: {
    companyIds: [],
    companyName: "",
    placeName: "",
    floors: ""
  },
  fieldList: [
    {
      label: "地点名称",
      value: "placeName",
      type: "input",
      comp: "el-input"
    },
    { label: "所属单位", value: "companyIds", slotName: "companyIds" },
    {
      label: "楼层选择",
      value: "floors",
      slotName: "floors"
    }
  ],
  rules: {
    placeName: [{ required: true, message: "请输入地点名称", trigger: "blur" }],
    companyIds: [{ required: true, message: "请选择所属单位", trigger: "change" }],
    floors: [{ required: true, message: "请输入楼层", trigger: "blur" }]
  }
});
// const parentName = (obj: any) => {
//   formOpts.formData.companyId = obj.id;
//   formOpts.formData.companyName = obj.name;
//   console.log(obj);
// };
// const organizationRef = ref();
// const changeOrganizDialog = () => {
//   organizationRef.value?.openDialog();
// };
</script>
<style scoped lang="scss">
.mettingAddress {
  width: 100%;
  height: 100%;
  background: #fff;
  border-radius: 6px;
  display: flex;
  flex-direction: column;
  :deep(.t_layout_page) {
    flex: 1;
  }
  // .t-query-condition.el-form {
  //   display: flex;
  //   flex: none;
  // }
  :deep(.post_table) {
    width: 100%;
    margin-top: 30px;
    padding-bottom: 2px;
    // .el-form {
    //   width: auto;
    // }

    .t-table .header_wrap {
      margin-bottom: 35px;
    }
  }
}
.tForm {
  background: #fff;
  padding: 10px;
  border-radius: 6px;
}
</style>
