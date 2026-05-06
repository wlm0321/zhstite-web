<template>
  <div class="mySeal flex-box flex-direction-c">
    <div class="title mb10">我的用印</div>
    <div class="frame_table">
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
          <t-query-condition :opts="opts" @submit="conditionEnter" @reset="resetFrom">
            <template #applyTime="{ param }">
              <el-date-picker v-model="param.applyTime" type="date" placeholder="请选择申请时间" value-format="YYYY-MM-DD" />
            </template>
          </t-query-condition>
        </template>
        <template #toolbar>
          <el-button v-if="stringOperator('089260')" type="primary" round @click="goSealManage">印章管理</el-button>
        </template>
        <template #operator="{ scope }">
          <div class="operator" ref="downloadRef" @click="getCode">验证码</div>
          <el-popover
            ref="popoverRef"
            :virtual-ref="downloadRef"
            trigger="click"
            virtual-triggering
            :width="220"
            placement="bottom-start"
          >
            <span class="safeCode">验证码:</span>
            <h2 class="safeCode-num">{{ scope.row.safeCode }}</h2>
            <span class="tips">仅限申请人使用，请妥善保管</span>
          </el-popover>
        </template>
      </t-adaptive-page>
    </div>
  </div>
</template>

<script setup lang="ts">
import { parseTime, stringOperator } from "@/utils";
import { sealApplyRecordList } from "@/api/workbench/sealManagment";
import { useRouter } from "vue-router";
const router = useRouter();
const opts = computed(() => {
  return {
    applyTime: {
      label: "",
      placeholder: "请选择申请时间",
      comp: "el-date-picker",
      labelWidth: "80px"
    }
  };
});
const downloadRef = ref();
const popoverRef = ref();
const getCode = () => {
  unref(popoverRef).popperRef?.delayHide?.();
};
// const toDetail = () => {
//   console.log("查看详情");
// };
const postState = reactive({
  queryData: {
    applyTime: null, // 申请时间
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
      { prop: "applyTime", label: "申请时间" },
      { prop: "organizeId", label: "用印单位", minWidth: "120" },
      { prop: "position", label: "用印地点" },
      {
        prop: "operator",
        label: "操作",
        slotName: "operator"
      }
    ]
    // 操作
    // 100:立即发布,101:已发布,102:待发布,103:待审核,104:审核中,105:草稿,106:已删除,107:待修改
    // operator: [
    //   {
    //     text: "验证码",
    //     fun: getCode
    //   }
    //   // {
    //   //   text: "查看详情",
    //   //   fun: toDetail
    //   // }
    // ],
    // // // 操作列样式
    // operatorConfig: {
    //   // fixed: "right", // 固定列表右边（left则固定在左边）
    //   // width: 200,
    //   label: "操作"
    // }
  }
});
// 选择当前展示的总页码
const handlesSizeChange = (val: number) => {
  postState.table.pageSize = val;
  getMyseal();
};
// 选择当前页码
const handlesCurrentChange = (val: number) => {
  postState.table.currentPage = val;
  getMyseal();
};
// 点击查询按钮
const conditionEnter = (item: any) => {
  postState.table.currentPage = 1;
  postState.queryData = item;
  postState.queryData.fromTime = item?.applyTime?.setHours(0, 0, 0, 0);
  postState.queryData.toTime = item?.applyTime?.setHours(23, 59, 59, 999);
  getMyseal();
};
const goSealManage = () => {
  router.push({
    path: "/companyPortal/sealManagement/list"
  });
};
const resetFrom = () => {
  postState.queryData.fromTime = null;
  postState.queryData.toTime = null;
  postState.table.currentPage = 1;
  postState.table.pageSize = 20;
  getMyseal();
};

const getMyseal = async () => {
  let postData = {
    fromTime: postState.queryData.fromTime,
    toTime: postState.queryData.toTime,
    page: postState.table.currentPage,
    size: postState.table.pageSize
  };
  let res = await sealApplyRecordList(postData);
  if (res.code === 20000) {
    postState.table.data = res.data.array.map((item: any) => {
      return {
        ...item,
        applyTime: parseTime(item.applyTime, "{y}-{m}-{d} {h}:{i}")
      };
    });
    postState.table.total = res.data.totalSize;
  }
};
onMounted(() => {
  getMyseal();
});
</script>

<style scoped lang="scss">
.safeCode {
  font-size: 16px;
  font-family: PingFangSC, PingFang SC;
  font-weight: 400;
  color: #333;
  line-height: 16px;
}
.safeCode-num {
  margin: 5px 0;
  font-size: 30px;
  font-family: PingFangSC, PingFang SC;
  font-weight: 600;
  color: #333;
  line-height: 30px;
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
    :deep(.t_layout_page_item) {
      padding: 0 !important;
      .header_title {
        margin-left: 0;
      }
    }
  }

  :deep(.frame_table .el-form) {
    .el-form-item > label {
      display: none;
    }
  }
  :deep(.table) {
    .header_title {
      flex: 0 70%;
    }
    .toolbar_top {
      flex: 0 30%;
    }
  }
}
</style>
