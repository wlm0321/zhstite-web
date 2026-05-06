<template>
  <div class="agencyCenter flex-box">
    <!-- <div class="flex-box flex-ver-v back" @click="toBack">
      <img src="@/assets/workbench/back.png" />
      <div class="color-333 font16">返回</div>
    </div> -->
    <breadcrumb class="" :breadcrumbList="breadcrumbList" :breadcrumbTitle="breadcrumbTitle" @tab-back="tabBack"></breadcrumb>
    <div class="flex-box flex-between mt20">
      <div class="flex-box">
        <div class="tab" :class="active === 0 ? 'active' : ''" @click="change(0)">待办</div>
        <!-- <div class="tab" :class="active === 2 ? 'active' : ''" @click="change(2)">待阅</div> -->
        <div class="tab" :class="active === 1 ? 'active' : ''" @click="change(1)">已办</div>
      </div>
      <div>
        <!-- 0819 新增筛选类型 -->
        <el-select class="w150 mr10" v-model="type" placeholder="请选择">
          <el-option v-for="item in typeOptions" :key="item.value" :label="item.label" :value="item.value" />
        </el-select>
        <el-input class="w300" v-model="title" :suffix-icon="Search" placeholder="请输入搜索标题" />
        <el-button class="ml10" type="primary" @click="getToDoList()">查询</el-button>
        <el-button class="ml10" @click="reset()">重置</el-button>
      </div>
    </div>

    <!-- <el-table class="table-height mt10" ref="multipleTableRef" :data="tableData" style="width: 100%" @row-click="rowClick">
      <el-table-column label="序号" prop="sequence" width="55" />
      <el-table-column label="时间">
        <template #default="scope">
          {{ parseTime(scope.row.createTime, "{y}-{m}-{d} {h}:{i}") }}
        </template>
      </el-table-column>
      <el-table-column property="title" label="待办标题" />
      <el-table-column property="promoterName" label="发起人" />
      <el-table-column property="processTime" label="处理时间">
        <template #default="scope">
          {{ parseTime(scope.row.processTime, "{y}-{m}-{d} {h}:{i}") }}
        </template>
      </el-table-column>
      <el-table-column property="ToDoStatusIntro" label="类型" />
    </el-table>
    <div class="flex-box flex-ver mt30">
      <el-pagination
        v-model:current-page="currentPage"
        v-model:page-size="pageSize"
        background
        layout="prev, pager, next, jumper"
        :total="totalSize"
        @current-change="handleCurrentChange"
      />
    </div> -->
    <t-layout-page>
      <t-layout-page-item style="padding: 0; height: 100%">
        <t-table
          :table="state.table"
          :columns="state.table.columns"
          @size-change="handlesSizeChange"
          @page-change="handlesCurrentChange"
          @row-click="rowClick"
        >
        </t-table>
      </t-layout-page-item>
    </t-layout-page>
  </div>
</template>

<script setup lang="ts">
import { ref } from "vue";
import { useRouter } from "vue-router";
import { parseTime } from "@/utils";
import breadcrumb from "@/components/breadcrumb/index.vue";
import { Search } from "@element-plus/icons-vue";
import { toDoList } from "@/api/LayoutClassic/workbench/cooperate/index";
import { jumpUrl } from "@/api/message/index";

const router = useRouter();
const tabBack = () => {
  router.go(-1);
};
const breadcrumbTitle = ref("返回");
const breadcrumbList = reactive([{ name: "待办", path: "" }]);
const title = ref(""); // 筛选标题
const type = ref(""); // 0819 新增筛选类型
const typeOptions = [
  { label: "流程审批", value: "101801" },
  { label: "报销系统", value: "102101" },
  { label: "旧版 OA 流程", value: "102501" },
  { label: "美好项目部", value: "102502" },
  { label: "客户诉求", value: "102503" },
  { label: "标杆验评", value: "102504" },
  { label: "隐患督办", value: "102505" },
  { label: "工程荣誉", value: "102506" },
  { label: "大客户评估", value: "102507" },
  { label: "工程月报", value: "102508" },
  { label: "成本系统", value: "103601" }
];
const active = ref(0);
const change = (index: number) => {
  active.value = index;
  state.table.currentPage = 1;
  state.table.pageSize = 20;
  title.value = "";
  getToDoList();
};
let state: any = reactive({
  table: {
    data: [],
    total: 20,
    currentPage: 1,
    pageSize: 10,
    firstColumn: { type: "index", fixed: true },
    columns: [
      {
        prop: "createTime",
        label: "时间",
        render: (val: string | number) => {
          return parseTime(val, "{y}-{m}-{d} {h}:{i}");
        }
      },
      {
        prop: "title",
        label: "待办标题",
        event: "rowClick",
        render: (val: any) => {
          return h("div", { class: "title" }, { default: () => val });
        }
      },
      {
        prop: "promoterName",
        label: "发起人"
      },
      {
        prop: "processTime",
        label: "处理时间",
        render: (val: string | number) => {
          return parseTime(val, "{y}-{m}-{d} {h}:{i}");
        }
      },
      {
        prop: "ToDoTypeIntro",
        label: "类型"
      }
    ]
  }
});
const getToDoList = () => {
  let params = {
    page: state.table.currentPage,
    size: state.table.pageSize,
    title: title.value,
    type: type.value, // 0819 新增筛选类型
    status: active.value === 0 ? 101 : 102
    // status: active.value === 0 ? 101 : active.value === 1 ? 102 : active.value === 2 ? 103 : null
  };
  toDoList(params).then((res: any) => {
    state.table.data = res.data.array;
    state.table.total = res.data.totalSize;
  });
};
const rowClick = (row: any) => {
  // if (row.status === 101) {
  jumpUrl({ dataId: row.toDoId, type: 102 }).then((res: any) => {
    window.open(res.data.url, "_blank");
  });
  // }
};
// 选择当前展示的总页码
const handlesSizeChange = (val: any) => {
  console.log("选择当前展示的总页码", val);
  state.table.pageSize = val;
  getToDoList();
};
// 选择当前页码
const handlesCurrentChange = (val: any) => {
  console.log("选择当前页码", val);
  state.table.currentPage = val;
  getToDoList();
};
const reset = () => {
  state.table.currentPage = 1;
  state.table.pageSize = 20;
  title.value = "";
  type.value = "";
  getToDoList();
};
onMounted(() => {
  getToDoList();
});
</script>

<style scoped lang="scss">
:deep(.el-table__row) {
  cursor: pointer;
}
:deep(.t_layout_page_item) {
  margin-top: 10px !important;
}
:deep(.t-table .header_wrap) {
  display: none !important;
}
.agencyCenter {
  width: 100%;
  height: 100%;
  background: #fff;
  padding: 0 20px;
  border-radius: 6px;
  flex-direction: column;
  .back {
    cursor: pointer;
    img {
      width: 18px;
      height: 18px;
      margin-right: 5px;
    }
  }
  .tab {
    width: 80px;
    height: 32px;
    border-radius: 16px;
    border: 1px solid #e9e9e9;
    color: #333;
    text-align: center;
    line-height: 32px;
    font-size: 14px;
    margin-right: 10px;
    cursor: pointer;
  }
  .tab:hover {
    background: #0063ce;
    color: #fff;
  }
  .t-table {
    height: 100%;
    display: flex;
    flex-direction: column;
    :deep(.el-table) {
      flex: 1;
      .title {
        cursor: pointer;
      }
    }
  }
  .active {
    background: $primary-default-color;
    color: #fff;
  }

  .w300 {
    width: 300px;
  }
  .w150 {
    width: 150px;
  }
}
:deep(.el-table__row) {
  cursor: pointer;
}
</style>
