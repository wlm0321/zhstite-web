<template>
  <div class="mySeal flex-box flex-direction-c">
    <div class="flex-box flex-between mb10">
      <div class="title flex-ver">建设公章授权表</div>
      <el-button v-if="stringOperator('655726')" type="primary" style="position: absolute; right: 20px" @click="listExport">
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
          <t-query-condition :opts="opts" isShowWidthSize :widthSize="3" labelWidth="70" :isExpansion="true" :isShowOpen="false">
            <template #sealJsAuthOrganizeName>
              <el-input v-model="postState.queryData.sealJsAuthOrganizeName" placeholder="请输入建设公章授权印章"></el-input>
            </template>
            <template #sealJsAuthName>
              <el-input v-model="postState.queryData.sealJsAuthName" placeholder="请输入授权印章名称"></el-input>
            </template>
            <template #authorizationMatter>
              <el-input v-model="postState.queryData.authorizationMatter" placeholder="请输入授权事项"></el-input>
            </template>
            <template #branchOfficeName>
              <el-input v-model="postState.queryData.branchOfficeName" placeholder="请输入分公司名称"></el-input>
            </template>
            <template #projectName>
              <el-input v-model="postState.queryData.projectName" placeholder="请输入项目名称"></el-input>
            </template>
            <template #projectPhaseTypes>
              <el-select v-model="projectState" multiple placeholder="请选择">
                <el-option v-for="(item, index) in postState.stateList" :value="item.value" :label="item.name" :key="index" />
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
import { sealJsAuthList, sealJsAuthExport } from "@/api/workbench/sealManagment";
import { ElMessage } from "element-plus";
// import { useRouter } from "vue-router";
import moment from "moment";
// const router = useRouter();

// const sealType = ref();
const projectState = ref();
const opts = computed(() => {
  return {
    sealJsAuthOrganizeName: {
      label: "建设公章授权印章",
      slotName: "sealJsAuthOrganizeName"
    },
    sealJsAuthName: {
      label: "授权印章名称",
      slotName: "sealJsAuthName"
    },
    authorizationMatter: {
      label: "授权事项",
      slotName: "authorizationMatter"
    },
    branchOfficeName: {
      label: "分公司名称",
      slotName: "branchOfficeName"
    },
    projectName: {
      label: "项目名称",
      slotName: "projectName"
    },
    projectPhaseTypes: {
      label: "项目阶段",
      slotName: "projectPhaseTypes"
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
    sealJsAuthOrganizeName: null, //建设公章授权印章
    sealJsAuthName: null, // 授权印章名称
    authorizationMatter: null, // 授权事项
    branchOfficeName: null, // 分公司名称
    projectName: null, // 项目名称
    projectPhaseTypes: [], // 项目阶段
    date: [] as any,
    fromTime: null,
    toTime: null
  },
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
      { prop: "sealJsAuthOrganizeTypeIntro", label: "建设公章授权印章", minWidth: "80" },
      { prop: "branchOfficeName", label: "分公司名称", minWidth: "80" },
      { prop: "authorizationMatter", label: "授权事项", minWidth: "80" },
      { prop: "FwSealJsAuthTypeIntro", label: "授权印章名称", minWidth: "160" },
      { prop: "projectName", label: "项目名称", minWidth: "100" },
      { prop: "projectPhaseType", label: "项目阶段", minWidth: "80", slotName: "projectPhaseType" }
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
  projectState.value = [];
  // postState.queryData.date = [];
  const [firstDay, lastDay] = getMonthFirstAndLastDate();
  postState.queryData.date = [firstDay, lastDay];

  postState.queryData.sealJsAuthOrganizeName = null; // 建设公章授权印章
  postState.queryData.sealJsAuthName = null; // 授权印章名称
  postState.queryData.authorizationMatter = null; // 授权事项
  postState.queryData.branchOfficeName = null; // 分公司名称
  postState.queryData.projectName = null; // 项目名称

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
    projectPhaseTypes: projectState.value ? projectState.value : [], // 项目阶段
    sealJsAuthOrganizeName: postState.queryData.sealJsAuthOrganizeName, //建设公章授权印章
    sealJsAuthName: postState.queryData.sealJsAuthName, // 授权印章名称
    authorizationMatter: postState.queryData.authorizationMatter, // 授权事项
    branchOfficeName: postState.queryData.branchOfficeName, // 分公司名称
    projectName: postState.queryData.projectName, // 项目名称
    fromTime: postState.queryData.fromTime,
    toTime: postState.queryData.toTime
  };
  let data = await sealJsAuthExport(postData);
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
    projectPhaseTypes: projectState.value ? projectState.value : [], // 项目阶段
    sealJsAuthOrganizeName: postState.queryData.sealJsAuthOrganizeName, //建设公章授权印章
    sealJsAuthName: postState.queryData.sealJsAuthName, // 授权印章名称
    authorizationMatter: postState.queryData.authorizationMatter, // 授权事项
    branchOfficeName: postState.queryData.branchOfficeName, // 分公司名称
    projectName: postState.queryData.projectName, // 项目名称
    fromTime: postState.queryData.fromTime,
    toTime: postState.queryData.toTime,
    page: postState.table.currentPage,
    size: postState.table.pageSize
  };
  let res = await sealJsAuthList(postData);
  if (res.code === 20000) {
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
  height: calc(100%);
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
