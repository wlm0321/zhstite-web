<template>
  <div class="mettingManage">
    <breadcrumb :breadcrumbList="breadcrumbList" :breadcrumbTitle="breadcrumbTitle" @tab-back="tabBack"></breadcrumb>
    <div class="post_table flex-box flex-between">
      <div class="w70Per ml10">
        <t-query-condition :opts="opts" @submit="conditionEnter" :isExpansion="true" :isShowOpen="false">
          <template #meetingPlaceId="{ param }">
            <el-select v-model="param.meetingPlaceId" placeholder="请选择地址">
              <el-option
                v-for="item in formOpts.placeList"
                :key="item.meetingPlaceId"
                :label="item.placeName"
                :value="item.meetingPlaceId"
              />
            </el-select>
          </template>
        </t-query-condition>
      </div>
      <div class="mr20 w30Per flex-ver-h-right flex-box">
        <el-button v-if="userInfo.accessCodes?.includes('169920')" type="primary" round @click="addRoom">
          <el-icon class="mr5"><CirclePlus /></el-icon>
          <span>新增</span>
        </el-button>
        <el-button round v-if="userInfo.accessCodes?.includes('464302')" class="buttons" @click="toAddress">地点维护</el-button>
        <el-button round v-if="userInfo.accessCodes?.includes('145501')" class="buttons" @click="toDevice">设备维护</el-button>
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
          <template #images="{ scope }">
            <div class="flx-just-start">
              <el-button v-if="scope.row.images" type="primary" link @click="toSeeImg(scope.row)">查看</el-button>
            </div>
          </template>
          <template #meetingEquipments="{ scope }">
            <div>{{ scope.row.meetingEquipments.map((v: any) => v.name).toString() }}</div>
          </template>
          <template #manager="{ scope }">
            <div>{{ scope.row.managerList.map((item: any) => item.meetingStaffName).join(",") }}</div>
          </template>
        </t-table>
      </t-layout-page-item>
    </t-layout-page>

    <dialogCom
      v-bind="DialogProps"
      :title="DialogPropsTitle"
      ref="Dialog"
      :width="'600px'"
      :top="'16vh'"
      @submit="submitForm"
      @cancel="resetForm"
      :customClass="'mettingRecordDialog'"
    >
      <t-form class="tForm" ref="TFormDemo" v-model="formOpts.ref" :formOpts="formOpts" :widthSize="1">
        <template #meetingPlaceId>
          <div class="w435 flex-box">
            <el-select @change="placeChange" v-model="formOpts.formData.meetingPlaceId" placeholder="请选择地址">
              <el-option
                v-for="item in formOpts.placeList"
                :key="item.meetingPlaceId"
                :label="item.placeName"
                :value="item.meetingPlaceId"
              />
            </el-select>
            <!-- <el-select class="ml10" v-model="formOpts.formData.floor" placeholder="请选择楼层">
              <el-option v-for="item in formOpts.floorList" :key="item" :label="item" :value="item" />
            </el-select> -->
          </div>
        </template>
        <template #floor>
          <div class="flex-box" style="width: 60%">
            <el-select class="ml10" v-model="formOpts.formData.floor" placeholder="请选择楼层">
              <el-option v-for="item in formOpts.floorList" :key="item" :label="item" :value="item" />
            </el-select>
          </div>
        </template>
        <template #management>
          <el-input v-model="formOpts.formData.managerName" @click="openManagement" placeholder="请选择会管"></el-input>
        </template>
        <template #meetingEquipmentIds>
          <el-checkbox-group v-model="formOpts.formData.meetingEquipmentIds">
            <el-checkbox v-for="item in formOpts.equList" :key="item.meetingEquipmentId" :label="item.meetingEquipmentId">{{
              item.name
            }}</el-checkbox>
          </el-checkbox-group>
        </template>
        <template #pic>
          <uploadOne v-model:imgUrl="formOpts.formData.images" :class="'avatar-uploader'"></uploadOne>
        </template>
      </t-form>
    </dialogCom>
    <personAddDialog
      @staffinfo="staffInfo"
      :firstColumnType="'selection'"
      :personList="personList"
      ref="personAddRef"
    ></personAddDialog>
    <dialogCom v-bind="delDialogProps" ref="delDialog" :customClass="'delDialog'" @submit="deleteSubmit" title="删除">
      <div class="delText flx-center">是否删除该会议室？</div>
    </dialogCom>
  </div>
</template>

<script setup lang="ts">
import dialogCom from "@/components/dialog/index.vue";
import uploadOne from "@/components/uploadOne/index.vue";
import personAddDialog from "@/views/workbench/chairmanDynamic/components/personAddDialog.vue";
import { limitsOperator } from "@/utils";
import { cloneDeep } from "lodash";
const { proxy } = getCurrentInstance() as any;
const $ElMessage = proxy.$ElMessage;
import {
  meetingPlaceList,
  meetingEquipmentlist,
  meetingRoomAdd,
  meetingRoomList,
  meetingRoomEdit,
  meetingRoomDelete
} from "@/api/workbench/metting";
import { reactive, ref } from "vue";
import { useRouter, useRoute } from "vue-router";
const router = useRouter();
const route = useRoute();
const routePath = ref();
routePath.value = route.path.split("/");
import { useUserStore } from "@/store/modules/user";
const userStore = useUserStore();
const { userInfo } = storeToRefs(userStore);
import breadcrumb from "@/components/breadcrumb/index.vue";
import { deepClone } from "@/utils";
// parseTime
// const companyId = ref();
// companyId.value = userInfo.value.companyId;
//
const breadcrumbTitle = ref("返回");
const breadcrumbList = reactive([
  { name: "会议管理", path: `/${routePath.value[1]}/metting` },
  { name: "会议室管理", path: "" }
]);
const tabBack = (val: any) => {
  router.push(val.path);
};
const toAddress = () => {
  router.push(`/${routePath.value[1]}/metting/mettingAddress`);
};
const toDevice = () => {
  router.push(`/${routePath.value[1]}/metting/mettingDevice`);
};
const toSeeImg = (row: any) => {
  window.open(`${row.images}`, "_blank");
};
// 筛选条件
const opts = computed(() => {
  return {
    meetingPlaceId: {
      placeholder: "请选择所在地点",
      value: "meetingPlaceId",
      slotName: "meetingPlaceId"
    },
    name: {
      placeholder: "请输入会议室名称",
      value: "name",
      comp: "el-input"
    }
  };
});
// 查询
const conditionEnter = (data: any) => {
  getmeetingRoom(data);
};
const handlesSizeChange = (val: number) => {
  post.table.pageSize = val;
  getmeetingRoom("");
};
const handlesCurrentChange = (val: number) => {
  post.table.currentPage = val;
  getmeetingRoom("");
};
const addRoom = () => {
  formOpts.formData = {};
  DialogPropsTitle.value = "新增会议室";
  // 清空已选
  personList.value = [];
  TFormDemo.value?.clearValidate();
  Dialog.value?.openDialog();
};
const DialogPropsTitle = ref("");
const editRoom = (data: any) => {
  placeChange(data.meetingPlaceId);
  formOpts.formData = deepClone(data);
  // 已选择回显
  let arr: any = [];
  if (formOpts.formData.managerIds.length) {
    formOpts.formData.managerIds.map((v: any, index: number) => {
      arr.push({
        name: formOpts.formData.managerName[index],
        staffId: v
      });
    });
    personList.value = arr;
  }
  DialogPropsTitle.value = "编辑会议室";
  TFormDemo.value?.clearValidate();
  Dialog.value?.openDialog();
};
const delRoom = (data: any) => {
  if (data.meetingRoomId) {
    meetingRoomId.value = data.meetingRoomId;
    delDialog.value?.openDialog();
  }
};
const delDialog = ref();
const meetingRoomId = ref();
const delDialogProps = { footer: true };
const deleteSubmit = async () => {
  let postData = {
    meetingRoomId: meetingRoomId.value
  };
  let res = await meetingRoomDelete(postData);
  if (res.code === 20000) {
    $ElMessage.success({ message: "操作成功" });
    meetingRoomId.value = null;
    delDialog.value.dialogVisible = false;
    getmeetingRoom("");
  }
};

let operator = [
  {
    text: "编辑",
    fun: editRoom,
    code: "250528"
  },
  {
    text: "删除",
    type: "danger",
    fun: delRoom,
    code: "662004"
  }
];
const post = reactive({
  table: {
    total: 0,
    currentPage: 1,
    pageSize: 20,
    data: [],
    firstColumn: { type: "index", fixed: true },
    // 表头数据
    columns: [
      { prop: "name", label: "会议室名称" },
      { prop: "meetingPlaceName", label: "所在地点" },
      { prop: "floor", label: "所在楼层", width: "140px" },
      { prop: "managerName", label: "会管人员", width: "100px", slotName: "manager" },
      { prop: "personNumber", label: "可容纳人数", width: "100px" },
      { prop: "meetingEquipments", label: "设备", slotName: "meetingEquipments" },
      { prop: "images", label: "图片", slotName: "images", width: "100px" }
    ],
    // 操作
    operator: [],
    operatorConfig: {
      label: "操作",
      width: 140
    }
  }
});
const getmeetingRoom = async (data: any) => {
  let params = {
    ...data,
    page: post.table.currentPage,
    size: post.table.pageSize
  };
  let res = await meetingRoomList(params);
  if (res.code === 20000) {
    res.data.array.forEach((item: any) => {
      item.managerName = item.managerList.map((item2: any) => item2.meetingStaffName);
    });
    post.table.data = res.data.array;
    post.table.operator = limitsOperator(cloneDeep(operator));
    post.table.total = res.data.totalSize;
  }
  // meetingRoomList(params).then((res: any) => {
  //   if (res.code === 20000) {
  //     post.table.data = res.data.array;
  //     post.table.operator = limitsOperator(cloneDeep(operator));
  //     post.table.total = res.data.totalSize;
  //   }
  // });
};

const Dialog = ref<InstanceType<typeof dialogCom> | null>(null);
const DialogProps = { footer: true };
const TFormDemo: any = ref<HTMLElement | null>(null);
// 获取地点
const getmeetingPlaceList = () => {
  meetingPlaceList({ page: 1, size: 9999 }).then((res: any) => {
    formOpts.placeList = res.data.array;
  });
};
getmeetingPlaceList();
const placeChange = (data: any) => {
  formOpts.formData.floor = "";
  formOpts.placeList.map((v: any) => {
    if (v.meetingPlaceId === data) {
      formOpts.floorList = v.floors.split(",");
    }
  });
};
// 设备列表
const getmeetingEquipmentlist = () => {
  meetingEquipmentlist({ page: 1, size: 9999 }).then((res: any) => {
    formOpts.equList = res.data.array;
  });
};
getmeetingEquipmentlist();
const submitForm = () => {
  formOpts.ref.validate((valid: any) => {
    if (!valid) return;
    let params = deepClone(formOpts.formData);
    // params.companyId = companyId.value;
    if (params.meetingRoomId) {
      meetingRoomEdit(params).then(() => {
        $ElMessage.success({ message: "编辑成功" });
        TFormDemo.value.clearValidate();
        Dialog.value!.dialogVisible = false;
        getmeetingRoom("");
      });
    } else {
      meetingRoomAdd(params).then(() => {
        $ElMessage.success({ message: "新增成功" });
        TFormDemo.value.clearValidate();
        Dialog.value!.dialogVisible = false;
        getmeetingRoom("");
      });
    }
    console.log("最终数据", formOpts.formData);
  });
};
const personAddRef = ref();
const personList: any = ref([]);
const openManagement = () => {
  personAddRef.value?.openDialog();
};
const staffInfo = (val: any) => {
  formOpts.formData.managerName = val.value.map((item: any) => {
    return item.name;
  });
  formOpts.formData.managerIds = val.value.map((item: any) => {
    return item.staffId;
  });
};

const resetForm = () => {
  formOpts.formData = {};
  // 清空校验
  TFormDemo.value?.clearValidate();
  Dialog.value!.dialogVisible = false;
};
const formOpts: any = reactive({
  ref: null,
  placeList: [], //地点列表
  floorList: [],
  // managerList: [],
  equList: [],
  formData: {
    managerIds: null, // 会管id
    managerName: null, // 会管name
    name: null, // *会议室名称
    meetingPlaceId: null, // *地点
    floor: null,
    meetingEquipmentIds: [], // 设施设备
    personNumber: null, // 可容纳人数
    remark: null, // 备注
    images: ""
  },
  fieldList: [
    {
      label: "会议室名称",
      value: "name",
      type: "input",
      comp: "el-input"
    },
    { label: "地点", value: "meetingPlaceId", slotName: "meetingPlaceId", widthSize: 2 },
    { value: "floor", slotName: "floor", widthSize: 2 },
    { label: "可容纳人数", value: "personNumber", type: "number", comp: "el-input" },
    {
      label: "设施设备",
      value: "meetingEquipmentIds",
      slotName: "meetingEquipmentIds"
    },
    {
      label: "备注",
      value: "remark",
      type: "textarea",
      comp: "el-input"
    },
    {
      label: "选择会管",
      value: "managerIds",
      slotName: "management"
    },
    {
      label: "会议室图片",
      value: "images",
      slotName: "pic"
    }
  ],
  rules: {
    name: [{ required: true, message: "请输入会议室名称", trigger: "blur" }],
    meetingPlaceId: [{ required: true, message: "请选择地点", trigger: "change" }],
    floor: [{ required: true, message: "请选择楼层", trigger: "change" }],
    personNumber: [{ required: true, message: "请输入可容纳人数", trigger: "blur" }],
    meetingEquipmentIds: [{ required: true, message: "请选择设施设备", trigger: "change" }],
    managerIds: [{ required: true, message: "请选择会管", trigger: "change" }]
  }
});
onMounted(() => {
  getmeetingRoom("");
});
</script>
<style scoped lang="scss">
:deep(.el-scrollbar__view) {
  height: 100%;
}
:deep(.el-form .el-form-item__content) {
  margin-left: 0px !important;
}
.mettingManage {
  width: 100%;
  height: 100%;
  background: #fff;
  border-radius: 6px;
  display: flex;
  flex-direction: column;
  .breadcrumb {
    padding-left: 20px;
  }
  .buttons:hover {
    color: #fff;
    background: $primary-hover-color;
    border: 1px solid $primary-hover-color;
  }
  .t-query-condition.el-form {
    display: flex;
    flex: none;
  }
  :deep(.post_table) {
    width: 100%;
    margin-top: 30px;
    margin-bottom: 1px;
  }
  .w435 {
    width: 100%;
  }
}
.tForm {
  background: #fff;
  padding: 10px;
  border-radius: 6px;
}
</style>
