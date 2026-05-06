<template>
  <div class="mySeal flex-box flex-direction-c">
    <div class="flex-box flex-between mb10">
      <div class="title">用印事项分类统计</div>
      <el-button v-if="stringOperator('733531')" type="primary" style="position: absolute; right: 20px" @click="listExport">
        导出
      </el-button>
      <el-button style="position: absolute; right: 85px" @click="resetFrom"> 重置 </el-button>
      <el-button type="primary" style="position: absolute; right: 150px" @click="conditionEnter"> 查询 </el-button>
    </div>
    <div class="frame_table mt10">
      <t-adaptive-page
        class="table"
        :opts="opts"
        row-key="id"
        @size-change="handlesSizeChange"
        @page-change="handlesCurrentChange"
        :table="postState.table"
        :columns="postState.table.columns"
        height="100%"
      >
        <template #title>
          <t-query-condition
            :opts="opts"
            isShowWidthSize
            :widthSize="4"
            :labelWidth="'70px'"
            :isExpansion="true"
            :isShowOpen="false"
          >
            <template #fwOrganizeName>
              <el-input v-model="postState.queryData.fwOrganizeName" placeholder="请输入所属机构"></el-input>
            </template>
            <template #projectName>
              <el-input v-model="postState.queryData.projectName" placeholder="请输入项目名称"></el-input>
            </template>
            <template #sealName>
              <el-input v-model="postState.queryData.sealName" placeholder="请输入印章名称"></el-input>
            </template>
            <template #projectManager>
              <el-input v-model="postState.queryData.projectManager" placeholder="请输入项目经理"></el-input>
            </template>
            <template #codes>
              <el-select v-model="valueOption" multiple placeholder="请选择所属组织">
                <el-option v-for="(item, index) in options" :key="'options' + index" :label="item.shortName" :value="item.code" />
              </el-select>
            </template>
            <template #projectTypes>
              <el-select v-model="projectTypes" multiple placeholder="请选择">
                <el-option
                  v-for="(item, index) in postState.projectTypeList"
                  :value="item.value"
                  :label="item.name"
                  :key="index"
                />
              </el-select>
            </template>
            <template #sealTypes>
              <el-select v-model="sealTypes" multiple placeholder="请选择">
                <el-option v-for="(item, index) in postState.sealTypeList" :value="item.value" :label="item.name" :key="index" />
              </el-select>
            </template>
            <template #projectPhaseTypes>
              <el-select v-model="projectState" multiple placeholder="请选择">
                <el-option v-for="(item, index) in postState.stateList" :value="item.value" :label="item.name" :key="index" />
              </el-select>
            </template>
            <template #sealUsageTypes>
              <el-select v-model="sealUsageTypes" multiple placeholder="请选择">
                <el-option
                  v-for="(item, index) in postState.useSealTypeList"
                  :value="item.value"
                  :label="item.name"
                  :key="index"
                />
              </el-select>
            </template>
            <template #dateRange>
              <el-date-picker
                v-model="postState.queryData.date"
                type="daterange"
                range-separator="-"
                start-placeholder="开始日期"
                end-placeholder="结束日期"
                value-format="YYYY-MM-DD"
                unlink-panels
                @change="dateChange"
              ></el-date-picker>
            </template>
          </t-query-condition>
        </template>
        <template #projectType="{ scope }">
          {{
            {
              101: "承包",
              102: "直营",
              103: "分包"
            }[scope.row.projectType as number] || ""
          }}
        </template>
        <template #projectPhaseType="{ scope }">
          {{
            {
              101: "停工",
              102: "项目前期",
              103: "地基与基础施工阶段",
              104: "主体阶段",
              105: "装饰阶段",
              106: "竣工阶段"
            }[scope.row.projectPhaseType as number] || ""
          }}
        </template>
      </t-adaptive-page>
    </div>
  </div>
</template>

<script setup lang="ts">
import { stringOperator } from "@/utils";
import { myVisiblePortalAndAllParentList } from "@/api/home";
import { sealReportFormMatteList, sealReportFormMatteExport } from "@/api/workbench/sealManagment";
import { ElMessage } from "element-plus";
// import { useRouter } from "vue-router";
import moment from "moment";
// const router = useRouter();

const projectTypes = ref(); // 项目类型
const sealTypes = ref(); // 印章类型
const sealUsageTypes = ref(); // 用印类型
const projectState = ref(); // 项目状态
const opts = computed(() => {
  return {
    codes: {
      label: "所属组织",
      slotName: "codes"
    },
    fwOrganizeName: {
      label: "所属机构",
      // comp: "el-input",
      slotName: "fwOrganizeName"
    },
    projectName: {
      label: "项目名称",
      slotName: "projectName"
    },
    projectTypes: {
      label: "项目类型",
      slotName: "projectTypes"
    },
    sealName: {
      label: "印章名称",
      slotName: "sealName"
    },
    sealTypes: {
      label: "印章类型",
      slotName: "sealTypes"
    },
    projectManager: {
      label: "项目经理",
      slotName: "projectManager"
    },
    projectPhaseTypes: {
      label: "项目阶段",
      slotName: "projectPhaseTypes"
    },
    sealUsageTypes: {
      label: "用印类型",
      slotName: "sealUsageTypes"
    },
    date: {
      label: "用印日期",
      slotName: "dateRange",
      span: 2
    }
  };
});

const postState = reactive({
  queryData: {
    codes: [], // 所属组织
    fwOrganizeName: null as any, // 所属机构
    projectName: null, // 项目名称
    projectTypes: [], // 项目类型
    sealName: null, // 印章名称
    sealTypes: [], // 印章类型
    projectManager: null, // 项目经理
    projectPhaseTypes: [], // 项目阶段
    sealUsageTypes: [], // 用印类型
    date: [] as any,
    fromTime: null,
    toTime: null
  },
  // 项目类型
  projectTypeList: [
    {
      name: "承包",
      value: 101
    },
    {
      name: "直营",
      value: 102
    },
    {
      name: "分包",
      value: 103
    }
  ],
  // 印章类型
  sealTypeList: [
    {
      name: "物理印章",
      value: 101
    },
    {
      name: "电子印章",
      value: 102
    }
  ],
  // 用印类型
  useSealTypeList: [
    {
      name: "项目用印",
      value: 101
    },
    {
      name: "非项目用印",
      value: 102
    }
  ],
  // 项目阶段
  stateList: [
    {
      name: "停工",
      value: 101
    },
    {
      name: "项目前期",
      value: 102
    },
    {
      name: "地基与基础施工阶段",
      value: 103
    },
    {
      name: "主体阶段",
      value: 104
    },
    {
      name: "装饰阶段",
      value: 105
    },
    {
      name: "竣工阶段",
      value: 106
    }
  ],
  table: {
    total: 0,
    currentPage: 1,
    firstColumn: { type: "index", fixed: true },
    pageSize: 20,
    data: [],
    // 表头数据
    columns: [
      { prop: "FwSealUsageTypeIntro", label: "用印类型", minWidth: "110" },
      { prop: "organizeName", label: "所属机构", minWidth: "130" },
      { prop: "projectName", label: "项目名称", minWidth: "240" },
      { prop: "projectType", label: "项目类型", minWidth: "100", slotName: "projectType" },
      { prop: "sealName", label: "印章名称", minWidth: "180" },
      { prop: "FwSealTypeIntro", label: "印章类型", minWidth: "100" },
      { prop: "projectPhaseType", label: "项目阶段", minWidth: "100", slotName: "projectPhaseType" },
      { prop: "projectManager", label: "项目经理", minWidth: "100" },
      {
        prop: "",
        label: "用印类型及流程次数",
        minWidth: "80",
        children: [
          {
            prop: "marketOperationsNum",
            label: "市场经营",
            minWidth: "100"
          },
          {
            prop: "engineeringNum",
            label: "工程",
            minWidth: "100"
          },
          {
            prop: "technologyNum",
            label: "技术",
            minWidth: "100"
          },
          {
            prop: "financialFundsNum",
            label: "财务资金类",
            minWidth: "100"
          },
          {
            prop: "otherFundsNum",
            label: "资金其他类",
            minWidth: "100"
          },
          {
            prop: "legalAffairsNum",
            label: "法务",
            minWidth: "100"
          },
          {
            prop: "administrationNum",
            label: "行政",
            minWidth: "100"
          },
          {
            prop: "humanResourcesNum",
            label: "人力",
            minWidth: "100"
          },
          {
            prop: "settlementNum",
            label: "结算",
            minWidth: "100"
          },
          {
            prop: "otherNum",
            label: "其他",
            minWidth: "100"
          },
          {
            prop: "total",
            label: "流程合计",
            minWidth: "100"
          },
          {
            prop: "usageNum",
            label: "用印次数",
            minWidth: "100"
          }
        ]
      }
    ]
  }
});
// 选择当前展示的总页码
const handlesSizeChange = (val: number) => {
  postState.table.pageSize = val;
  getList();
};
// 选择当前页码
const handlesCurrentChange = (val: number) => {
  postState.table.currentPage = val;
  getList();
};
// 查询
const conditionEnter = () => {
  postState.table.currentPage = 1;
  getList();
};
const dateChange = (item: any) => {
  // 处理日期数组，转换为moment对象，并设置日期范围的开始和结束时间
  if (item) {
    const processedDates = item.map((dateString: any, index: any) => {
      const dateMoment = moment(dateString);
      if (index === 0) {
        dateMoment.startOf("day");
      } else if (index === 1) {
        dateMoment.endOf("day");
      }
      return dateMoment;
    });
    const timeStamps = processedDates.map((item: any) => item.valueOf());
    postState.queryData.fromTime = timeStamps[0];
    postState.queryData.toTime = timeStamps[1];
  } else {
    postState.queryData.fromTime = null;
    postState.queryData.toTime = null;
  }
};
// 重置
const resetFrom = async () => {
  valueOption.value = []; // 所属组织
  projectTypes.value = []; // 项目类型
  sealTypes.value = []; // 印章类型
  projectState.value = []; // 项目阶段
  sealUsageTypes.value = []; // 用印类型
  postState.queryData.fwOrganizeName = null; // 所属机构
  postState.queryData.projectName = null; // 项目名称
  postState.queryData.sealName = null; // 印章名称
  postState.queryData.projectManager = null; // 项目经理
  const [firstDay, lastDay] = getMonthFirstAndLastDate();
  postState.queryData.date = [firstDay, lastDay];
  postState.queryData.fromTime = null;
  postState.queryData.toTime = null;
  postState.table.currentPage = 1;
  postState.table.pageSize = 20;
  await getList();
};

let exportLoading = ref(false);
let exportTimer = ref(); //定时开关
const exportNotify = ref(); // Notification 通知
// 导出
const listExport = async () => {
  let postData = {
    codes: valueOption.value ? valueOption.value : [], // 所属组织
    projectTypes: projectTypes.value ? projectTypes.value : [], // 项目类型
    sealTypes: sealTypes.value ? sealTypes.value : [], // 印章类型
    projectPhaseTypes: projectState.value ? projectState.value : [], // 项目阶段
    sealUsageTypes: sealUsageTypes.value ? sealUsageTypes.value : [], // 用印类型
    fwOrganizeName: postState.queryData.fwOrganizeName, // 所属机构
    sealName: postState.queryData.sealName, // 印章名称
    projectManager: postState.queryData.projectManager, // 项目经理
    projectName: postState.queryData.projectName, // 项目名称
    fromTime: postState.queryData.fromTime,
    toTime: postState.queryData.toTime
  };
  let data = await sealReportFormMatteExport(postData);
  if (data.code === 901060) {
    exportLoading.value = false;
    exportNotify.value.close();
    ElMessage.error("数据导出失败，请稍后重试或联系系统管理员");
    clearInterval(exportTimer.value);
  } else {
    if (data.code !== 20000) {
      exportLoading.value = false;
      ElMessage.error("数据导出失败，请稍后重试或联系系统管理员");
      clearInterval(exportTimer.value);
    }
    if (data?.data.value) {
      window.location.href = data.data.value;
      exportLoading.value = false;
      clearInterval(exportTimer.value);
    }
  }
};
const options: any = ref([]);
const valueOption: any = ref();
// 权限下组织
const getOrganizes = async () => {
  let res = await myVisiblePortalAndAllParentList();
  if (res.code === 20000) {
    options.value = res.data.array;
  }
};
const getList = async () => {
  if (postState.queryData.date.length) {
    const processedDates = postState.queryData.date.map((dateString: any, index: any) => {
      const dateMoment = moment(dateString);
      if (index === 0) {
        dateMoment.startOf("day");
      } else if (index === 1) {
        dateMoment.endOf("day");
      }
      return dateMoment;
    });
    const timeStamps = processedDates.map((item: any) => item.valueOf());
    postState.queryData.fromTime = timeStamps[0];
    postState.queryData.toTime = timeStamps[1];
  } else {
    postState.queryData.fromTime = null;
    postState.queryData.toTime = null;
  }
  let postData = {
    codes: valueOption.value ? valueOption.value : [], // 所属组织
    projectTypes: projectTypes.value ? projectTypes.value : [], // 项目类型
    sealTypes: sealTypes.value ? sealTypes.value : [], // 印章类型
    projectPhaseTypes: projectState.value ? projectState.value : [], // 项目阶段
    sealUsageTypes: sealUsageTypes.value ? sealUsageTypes.value : [], // 用印类型
    fwOrganizeName: postState.queryData.fwOrganizeName, // 所属机构
    sealName: postState.queryData.sealName, // 印章名称
    projectManager: postState.queryData.projectManager, // 项目经理
    projectName: postState.queryData.projectName, // 项目名称
    fromTime: postState.queryData.fromTime,
    toTime: postState.queryData.toTime,
    page: postState.table.currentPage,
    size: postState.table.pageSize
  };
  let res = await sealReportFormMatteList(postData);
  if ((res.code = 20000)) {
    postState.table.data = res.data.array;
    postState.table.total = res.data.totalSize;
  }
};
// 计算当月第一天和当前日期
const getMonthFirstAndLastDate = () => {
  const today = new Date();
  const firstDay = new Date(today.getFullYear(), today.getMonth(), 2);
  const lastDay = new Date(today.getFullYear(), today.getMonth(), today.getDate() + 1);

  return [firstDay.toISOString().split("T")[0], lastDay.toISOString().split("T")[0]];
};
onMounted(() => {
  const [firstDay, lastDay] = getMonthFirstAndLastDate();
  postState.queryData.date = [firstDay, lastDay];
  getOrganizes();
  getList();
});
</script>

<style scoped lang="scss">
:deep(.t-table) .el-pagination {
  margin-right: 0px !important;
}
:deep(.t-query-condition).el-form .btn_check,
:deep(.t-query-condition).el-form .btn_reset {
  display: none;
}
:deep(.el-form) .el-form-item__label {
  line-height: 16px !important;
  font-size: 12px !important;
}
:deep(.el-input__inner) {
  font-size: 12px !important;
}
:deep(.el-select__placeholder).is-transparent {
  font-size: 12px !important;
}
.t_adaptive_page {
  height: calc(100% - 50px);
}
.t-query-condition.el-form {
  text-align: right !important;
  padding: 2px 0;
  :deep(.el-form-item__label) {
    display: flex !important;
    align-items: center;
  }
}
.mySeal {
  background: var(--el-bg-color);
  width: 100%;
  height: 100%;
  padding: 20px;
  border-radius: 6px;

  .title {
    font-size: 16px;
    font-family: PingFangSC, PingFang SC;
    font-weight: 600;
  }
  .frame_table {
    flex: 1;
    height: 100%;
    :deep(.t_layout_page_item) {
      padding: 0 !important;
      .header_title {
        margin-left: 0;
      }
    }
    .search-title {
      width: 110px;
      font-size: 14px;
    }
  }

  :deep(.frame_table .el-form) {
    .el-form-item > label {
      display: none;
    }
  }
  :deep(.table) {
    // flex: 1;
    // .t-table .header_wrap {
    //   display: none;
    // }
    .header_title {
      flex: 0 100%;
    }
    .toolbar_top {
      flex: 0 0%;
    }
  }
}
</style>
