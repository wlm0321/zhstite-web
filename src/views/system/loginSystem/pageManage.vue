<template>
  <div class="pageManage">
    <!-- btn_header -->
    <radioGroupBtn v-model:btnDefault="btnDefault" @change-btn="changeBtn" :radioGroupList="radioGroupList"> </radioGroupBtn>
    <!-- content -->
    <!-- 默认页配置 -->
    <div class="defaultPageConfig" v-if="defaultShowTab['默认页配置']">
      <t-layout-page>
        <t-layout-page-item>
          <t-table
            :table="defaultTable"
            :columns="defaultTable.columns"
            @size-change="handlesSizeChange"
            @page-change="handlesCurrentChange"
          >
            <template #operationTime="{ scope }">
              <div>{{ parseTime(scope.row.operationTime, "{y}.{m}.{d}") }}</div>
            </template>
          </t-table>
        </t-layout-page-item>
      </t-layout-page>
    </div>
    <!-- 组织页配置 -->
    <div class="organizationConfig" v-if="defaultShowTab['组织页配置']">
      <t-adaptive-page
        class="adaptivePage"
        row-key="id"
        isTree
        :table="organizationState.table"
        :columns="organizationState.table.columns"
        :tree-props="{ children: 'childrens' }"
        height="100%"
      >
      </t-adaptive-page>
    </div>
  </div>
</template>

<script setup lang="ts">
// import { defineComponent ,reactive,ref} from "vue";
const { proxy } = getCurrentInstance() as any;
const $ElMessage = proxy.$ElMessage;
import radioGroupBtn from "@/components/radioButton/index.vue";
import { portalDefaulList, myScopePortalAndRootOrganizes, organizeEdit } from "@/api/System/pageManage";
import { parseTime } from "@/utils";
import { useI18n } from "vue-i18n";
import { limitsOperator } from "@/utils";
import { cloneDeep } from "lodash";
const { t } = useI18n();
const btnDefault = ref("默认页配置");
const defaultShowTab = computed(() => {
  return { [btnDefault.value]: true };
});
const radioGroupList = reactive(
  limitsOperator(
    cloneDeep([
      { label: "默认页配置", code: "484137" },
      { label: "组织页配置", code: "344042" }
    ])
  )
);

// 预览
// const preview = () => {};
// 默认页配置
const config = () => {};
//组织页配置
const organizationConfig = () => {};
// 选择当前展示的总页码
const handlesSizeChange = (val: number) => {
  defaultTable.pageSize = val;
};
// 选择当前页码
const handlesCurrentChange = (val: number) => {
  console.log("选择当前页码", val);
  defaultTable.currentPage = val;
};
let defaultOperator = [
  {
    code: "025701",
    text: "配置",
    fun: config
  }
];

const getPortalDefaulList = () => {
  portalDefaulList().then((res: any) => {
    defaultTable.data = res.data.array;
    defaultTable.total = res.data.totalSize;
    defaultTable.operator = limitsOperator(cloneDeep(defaultOperator));
  });
};

const defaultTable = reactive({
  firstColumn: { type: "index", fixed: true },
  total: 0,
  currentPage: 1,
  pageSize: 10,
  data: [],
  // 表头数据
  columns: [
    { prop: "name", label: "名称", minWidth: "180" },
    { prop: "operatorName", label: "操作人", minWidth: "80" },
    { prop: "operationTime", label: "最后修改时间", minWidth: "220", slotName: "operationTime" }
  ],
  operator: [],
  operatorConfig: {
    label: "操作"
  }
});

const setOrganizeEdit = (val: any) => {
  console.log(val, 123131);
  organizeEdit({ organizeId: val.organizeId, portalStatus: val.portalStatus === 1 ? 0 : 1 }).then(() => {
    $ElMessage.success({
      message: "操作成功"
    });
    getMyScopePortalAndRootOrganizes();
  });
};
let organizationStateOperator = [
  {
    text: "配置",
    code: "292640",
    fun: organizationConfig
  },
  {
    code: true,
    text: "开启",
    noshow: [{ key: "portalStatus", val: [1] }],
    fun: setOrganizeEdit
  },
  {
    code: true,
    text: "关闭",
    noshow: [{ key: "portalStatus", val: [0] }],
    fun: setOrganizeEdit
  }
];
const organizationState = reactive({
  table: {
    // border: true,
    total: 0,
    currentPage: 1,
    pageSize: 10,
    data: [],
    // 表头数据
    columns: [
      { prop: "code", label: "编号" },
      { prop: "name", label: "组织架构", minWidth: "220" },
      { prop: "portalStatus", label: "状态", filters: { list: "statusList", key: "id", label: "label" } }
    ],
    // 操作列样式
    operatorConfig: {
      label: "展示门户页面"
    },
    operator: [],
    listTypeInfo: {
      statusList: [
        { label: "启用", id: 1 },
        { label: "禁用 ", id: 0 }
      ]
    }
  }
});
const getMyScopePortalAndRootOrganizes = () => {
  myScopePortalAndRootOrganizes({ accessCode: 769535 }).then((res: any) => {
    organizationState.table.data = res.data.array;
    organizationState.table.total = res.data.totalSize;
    organizationState.table.operator = limitsOperator(cloneDeep(organizationStateOperator));
  });
};
const changeBtn = async (val: string) => {
  switch (val) {
    case t("默认页配置"):
      getPortalDefaulList();
      break;
    case t("组织页配置"):
      getMyScopePortalAndRootOrganizes();
      break;
  }
};
onMounted(() => {
  getPortalDefaulList();
});
</script>

<style scoped lang="scss">
.pageManage {
  background-color: var(--el-color-white);
  height: 100%;
  display: flex;
  flex-direction: column;
  .adaptivePage {
    :deep(.t-table) {
      .el-table__header-wrapper {
        .el-table__header {
          thead {
            .cell {
              text-align: left;
            }
          }
        }
      }

      .el-table__cell > .cell {
        padding-left: 14px;
        padding-right: 20px;
      }
    }
  }
  .defaultPageConfig {
    flex: 1;
    :deep(.t_layout_page) {
      flex: 1;
      .t_layout_page_item {
        height: 100%;
        display: flex;
        flex-direction: column;

        .t-table {
          height: 100%;
          display: flex;
          flex-direction: column;
        }
      }
    }
  }
}
</style>
