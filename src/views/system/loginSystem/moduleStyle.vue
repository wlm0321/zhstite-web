<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-09-07 15:44:19
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2023-10-24 17:02:58
 * @Description: 
 * @FilePath: \ztportal-web\src\views\system\loginSystem\moduleStyle.vue
 * 
-->
<template>
  <div class="moduleStyle">
    <!-- btn_header -->
    <radioGroupBtn v-model:btnDefault="btnDefault" @change-btn="changeBtn" :radioGroupList="radioGroupList"></radioGroupBtn>
    <!-- content -->
    <!-- 组件样式 -->
    <div class="module_styleCon flex-box flex-wrap mt14" v-if="defaultShowTab['组件样式']">
      <div v-for="(modI, modJ) in moduleImg" :key="modJ + 'moduleImg'" class="moduleImg mr20">
        <img :src="modI.imageUrl" alt="" class="img" />
        <div class="module_text">{{ modI.intro }}</div>
      </div>
    </div>
    <!-- 组件库 -->
    <div class="commponent_library" v-if="defaultShowTab['组件库']">
      <t-layout-page>
        <t-layout-page-item>
          <t-table
            :table="commponentTable"
            :columns="commponentTable.columns"
            @size-change="handlesSizeChange"
            @page-change="handlesCurrentChange"
          >
            <template #supports="{ scope }">
              <span class="mr10" v-if="scope.row.supports.includes(101)">PC</span>
              <span class="mr10" v-if="scope.row.supports.includes(102)">移动</span>
            </template>
            <template #adaptations="{ scope }">
              <span class="mr10" v-if="scope.row.adaptations.includes(101)">大</span>
              <span class="mr10" v-if="scope.row.adaptations.includes(102)">中</span>
              <span class="mr10" v-if="scope.row.adaptations.includes(103)">小</span>
            </template>
          </t-table>
        </t-layout-page-item>
      </t-layout-page>
    </div>
    <dialogCom v-bind="DialogProps" ref="moduleRef" @submit="saveModelChange" class="moduleDialog">
      <div class="moduleStyleDialog flex-box flex-ver-h-left flex-ver-v">
        <el-checkbox-group v-model="checkList">
          <el-checkbox :label="101">大型模块</el-checkbox>
          <el-checkbox :label="102">中型模块</el-checkbox>
          <el-checkbox :label="103">小型模块</el-checkbox>
        </el-checkbox-group>
      </div>
    </dialogCom>
  </div>
</template>

<script setup lang="ts">
import dialogCom from "@/components/dialog/index.vue";
import { reactive, ref } from "vue";
const { proxy } = getCurrentInstance() as any;
const $ElMessage = proxy.$ElMessage;
import { organization } from "./type";
import radioGroupBtn from "@/components/radioButton/index.vue";
import { useI18n } from "vue-i18n";
import { limitsOperator } from "@/utils";
import { cloneDeep } from "lodash";
const { t } = useI18n();
import { componentList, componentEdit, componentStyleList } from "@/api/System/moduleStyle";
const btnDefault = ref("组件样式");
const moduleRef = ref();
const DialogProps = { title: "适配模块选择", footer: true, width: "500px" };
const defaultShowTab = computed(() => {
  return { [btnDefault.value]: true };
});
const radioGroupList = reactive([
  { label: "组件样式", code: "211138" },
  { label: "组件库", code: "213219" }
]);
// 选择当前展示的总页码
const handlesSizeChange = (val: number) => {
  commponentTable.pageSize = val;
  getComponentList();
};
// 选择当前页码
const handlesCurrentChange = (val: number) => {
  commponentTable.currentPage = val;
  getComponentList();
};
// const moduleImg = [{ img: new URL("@/assets/system/moduleStyle/style.png", import.meta.url).href, text: "极简" }];
const moduleImg = ref<organization.moduleStyleImage[]>([]);
const getComponentStyleList = () => {
  componentStyleList().then((res: any) => {
    moduleImg.value = res.data.array;
  });
};
// 预览
const preview = () => {};
// 适配模块
const adaptivemodule = (val: any) => {
  moduleRef.value?.openDialog();
  checkList.value = val.adaptations;
  componentId.value = val.componentId;
};
const changeStatus = async (val: any) => {
  let postData = {
    componentId: val.componentId,
    status: val.status === 101 ? 102 : 101
  };
  let res = await componentEdit(postData);
  if (res.code === 20000) {
    $ElMessage.success({
      message: "操作成功"
    });
    changeBtn(btnDefault.value);
  }
};
let operator = [
  {
    code: true,
    text: "预览",
    fun: preview
  },
  {
    code: true,
    text: "适配模块",
    fun: adaptivemodule
  },
  {
    code: "296251",
    text: "开启",
    noshow: [{ key: "status", val: [101] }],
    fun: changeStatus
  },
  {
    code: "296251",
    text: "关闭",
    noshow: [{ key: "status", val: [102] }],
    fun: changeStatus
  }
];
const commponentTable = reactive({
  firstColumn: { type: "index", fixed: true },
  total: 0,
  currentPage: 1,
  pageSize: 20,
  data: [],
  // 表头数据
  columns: [
    { prop: "name", label: "组件名称" },
    { prop: "remark", label: "描述" },
    { prop: "supports", label: "支持端", slotName: "supports" },
    { prop: "adaptations", label: "适配模块", slotName: "adaptations" },
    {
      prop: "status",
      label: "状态",
      filters: { list: "statusList", key: "id", label: "label" }
    }
  ],
  operator: [],
  listTypeInfo: {
    statusList: [
      { label: "开启", id: 101 },
      { label: "关闭", id: 102 }
    ]
  }
});
// 获取组件库列表
const dialogVisible = ref(false);
const checkList = ref([]);
const componentId = ref();
const getComponentList = () => {
  let postData = {
    size: commponentTable.pageSize,
    page: commponentTable.currentPage
  };
  componentList(postData).then((res: any) => {
    commponentTable.data = res.data.array;
    commponentTable.total = res.data.totalSize;
    commponentTable.operator = limitsOperator(cloneDeep(operator));
  });
};
const saveModelChange = () => {
  componentEdit({
    componentId: componentId.value,
    adaptations: checkList.value
  }).then(() => {
    $ElMessage.success({
      message: "操作成功"
    });
    dialogVisible.value = false;
    commponentTable.data = [];
    changeBtn(btnDefault.value);
  });
};
const changeBtn = async (val: string) => {
  switch (val) {
    case t("组件样式"):
      getComponentStyleList();
      break;
    case t("组件库"):
      getComponentList();
      break;
  }
};
onMounted(() => {
  getComponentStyleList();
});
</script>

<style scoped lang="scss">
.moduleStyle {
  background-color: var(--el-color-white);
  height: 100%;
  overflow: auto;
  .module_styleCon {
    width: 100%;
    padding-left: 20px;
    .img {
      width: 389px;
      height: 268px;
    }
    .module_text {
      padding: 0 12px 12px;
      font-size: 14px;
      font-family: PingFangSC-Medium, PingFang SC;
      font-weight: 500;
      color: #333333;
      line-height: 14px;
    }
  }
}
.moduleStyleDialog {
  background: #fff;
  border-radius: 6px;
  padding: 10px;
  height: 100px;
}
:deep(.moduleDialog .el-dialog__body) {
  padding: 10px;
}
</style>
