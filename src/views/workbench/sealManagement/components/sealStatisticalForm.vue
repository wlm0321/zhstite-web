<template>
  <div class="mySeal flex-box flex-direction-c">
    <div class="flex-box flex-between mb10">
      <div class="title">用印统计表</div>
      <el-button v-if="stringOperator('966237')" type="primary" style="position: absolute; right: 20px" @click="listExport">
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
            :widthSize="3"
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
            <template #codes>
              <el-select v-model="valueOption" multiple placeholder="请选择所属组织">
                <el-option v-for="(item, index) in options" :key="'options' + index" :label="item.shortName" :value="item.code" />
              </el-select>
            </template>
            <template #range>
              <el-radio-group v-model="postState.queryData.dateType" style="min-width: 1px" @change="dateTypeChange">
                <el-radio-button label="日" :value="101" />
                <el-radio-button label="月" :value="102" />
                <el-radio-button label="季" :value="103" />
                <el-radio-button label="年" :value="104" />
              </el-radio-group>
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
      </t-adaptive-page>
    </div>
  </div>
</template>

<script setup lang="ts">
import { stringOperator } from "@/utils";
import { myVisiblePortalAndAllParentList } from "@/api/home";
import { statistics, statisticsExport } from "@/api/workbench/sealManagment";
import { ElMessage } from "element-plus";
import moment from "moment";
// import { useRouter } from "vue-router";
// const router = useRouter();
const dateTypeChange = () => {
  postState.queryData.date = [];
  getList();
};
const opts = computed(() => {
  return {
    codes: {
      label: "所属组织",
      slotName: "codes"
    },
    fwOrganizeName: {
      label: "所属机构",
      slotName: "fwOrganizeName"
    },
    projectName: {
      label: "项目名称",
      slotName: "projectName",
      span: 2
    },
    range: {
      label: "统计区间",
      value: "dateRange",
      slotName: "range",
      span: 2
    },
    date: {
      label: "自定义统计区间",
      slotName: "dateRange",
      span: 2
    }
  };
});

const postState = reactive({
  queryData: {
    codes: [], // 所属组织
    fwOrganizeName: null, // 所属机构
    projectName: null, // 项目名称
    dateType: 102,
    date: [] as any,
    fromTime: null,
    toTime: null
  },
  table: {
    total: 0,
    currentPage: 1,
    firstColumn: { type: "index", fixed: true },
    pageSize: 20,
    data: [],
    // 表头数据
    columns: [
      { prop: "organizeName", label: "所属机构", minWidth: "100" },
      { prop: "projectName", label: "项目名称", minWidth: "240" },
      { prop: "marketOperationsNum", label: "市场经营", minWidth: "100" },
      { prop: "engineeringNum", label: "工程", minWidth: "100" },
      { prop: "technologyNum", label: "技术", minWidth: "100" },
      { prop: "financialFundsNum", label: "财务资金类", minWidth: "100" },
      { prop: "otherFundsNum", label: "资金其他类", minWidth: "100" },
      { prop: "legalAffairsNum", label: "法务", minWidth: "100" },
      { prop: "administrationNum", label: "行政", minWidth: "100" },
      { prop: "humanResourcesNum", label: "人力", minWidth: "100" },
      { prop: "settlementNum", label: "结算", minWidth: "100" },
      { prop: "otherNum", label: "其他", minWidth: "100" },
      { prop: "total", label: "流程完成总数", minWidth: "110" },
      { prop: "usageNum", label: "用印次数合计", minWidth: "110", fixed: "right" }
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
  // 设置表格的当前页为第一页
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
  valueOption.value = [];
  postState.queryData.dateType = 102;
  postState.queryData.fwOrganizeName = null; // 所属机构
  postState.queryData.projectName = null; // 项目名称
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
    fwOrganizeName: postState.queryData.fwOrganizeName, // 所属机构
    projectName: postState.queryData.projectName, // 项目名称
    dateType: postState.queryData.dateType as any,
    fromTime: postState.queryData.fromTime,
    toTime: postState.queryData.toTime
  };
  if (postState.queryData.fromTime && postState.queryData.toTime) {
    postData.dateType = null;
  }
  let data = await statisticsExport(postData);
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
const getOrganizes = async () => {
  let res = await myVisiblePortalAndAllParentList();
  if (res.code === 20000) {
    options.value = res.data.array;
    // options.value.unshift({ shortName: "全部", organizeId: " " });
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
    fwOrganizeName: postState.queryData.fwOrganizeName, // 所属机构
    projectName: postState.queryData.projectName, // 项目名称
    dateType: postState.queryData.dateType as any,
    fromTime: postState.queryData.fromTime,
    toTime: postState.queryData.toTime,
    page: postState.table.currentPage,
    size: postState.table.pageSize
  };
  if (postState.queryData.fromTime && postState.queryData.toTime) {
    postData.dateType = null;
  }
  let res = await statistics(postData);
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
