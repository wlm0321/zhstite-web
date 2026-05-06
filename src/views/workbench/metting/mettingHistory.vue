<template>
  <div class="mettingRecord">
    <breadcrumb :breadcrumbList="breadcrumbList" :breadcrumbTitle="breadcrumbTitle" @tab-back="tabBack"></breadcrumb>
    <el-form :inline="true" :model="formInline" class="mt20 ml20" label-width="80px">
      <el-form-item label="会议主题">
        <el-input v-model="formInline.user" placeholder="会议主题" clearable />
      </el-form-item>
      <el-form-item label="创建人">
        <el-input v-model="formInline.user" placeholder="创建人" clearable />
      </el-form-item>
      <el-form-item label="会议方式">
        <el-select v-model="formInline.region" placeholder="请选择会议方式">
          <el-option label="线下会议" value="shanghai" />
          <el-option label="视频会议" value="beijing" />
        </el-select>
      </el-form-item>
      <el-form-item label="开始时间">
        <el-date-picker v-model="formInline.region" type="dates" placeholder="请选择时间" value-format="x" />
      </el-form-item>
      <el-form-item class="ml10">
        <el-button type="primary" @click="onSubmit">查询</el-button>
        <el-button @click="reset">重置</el-button>
      </el-form-item>
    </el-form>
    <t-layout-page>
      <t-layout-page-item>
        <t-table :table="post.table" :columns="post.table.columns" height="100%"> </t-table>
      </t-layout-page-item>
    </t-layout-page>
    <!-- @size-change="handlesSizeChange"
          @page-change="handlesCurrentChange" -->
  </div>
</template>

<script setup lang="ts">
import { reactive } from "vue";
import { useRouter, useRoute } from "vue-router";
const router = useRouter();
const route = useRoute();
const routePath = ref();
routePath.value = route.path.split("/");
import breadcrumb from "@/components/breadcrumb/index.vue";
// import { deepClone } from "@/utils";
// parseTime
const breadcrumbTitle = ref("返回");
const breadcrumbList = reactive([
  { name: "会议管理", path: `/${routePath.value[1]}/metting` },
  { name: "历史会议", path: "" }
]);
const tabBack = (val: any) => {
  router.push(val.path);
};
const formInline = reactive({
  user: "",
  region: "",
  date: ""
});
const onSubmit = () => {
  console.log("submit!");
};
const reset = () => {};

const post = reactive({
  table: {
    total: 0,
    currentPage: 1,
    pageSize: 20,
    data: [],
    firstColumn: { type: "index", fixed: true },
    // 表头数据
    columns: [
      { prop: "title", label: "会议主题" },
      { prop: "creatorName", label: "创建人" },
      { prop: "createTime", label: "发起部门" },
      { prop: "NewsNoticeStatusIntro", label: "会议方式" },
      { prop: "publishTime", label: "开始时间" }
    ],
    // 操作
    operator: [
      {
        text: "查看"
      },
      {
        text: "撤销"
        // fun: resetFile,
        // noshow: [{ key: "status", val: [101, 103, 105, 106, 107, 102] }]
      }
    ]
  }
});
</script>
<style scoped lang="scss">
.mettingRecord {
  width: 100%;
  height: 100%;
  background: #fff;
  border-radius: 6px;
  :deep(.el-form--inline .el-form-item) {
    margin-right: 0px;
  }
}
</style>
