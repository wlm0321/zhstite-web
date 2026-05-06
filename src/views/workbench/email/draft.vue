<template>
  <div class="draft flex-box flex-direction-c">
    <div class="flex-box flex-ver-v flex-between">
      <div class="font font16 color-333">草稿</div>
      <div class="flex-box flex-ver-v">
        <el-input
          class="mr10 w200 search-border"
          clearable
          @keyup.enter="search()"
          @clear="search"
          v-model="titleInput"
          placeholder="请输入关键字"
        >
          <template #prefix>
            <el-icon color="#999">
              <Search />
            </el-icon>
          </template>
        </el-input>
        <el-button type="primary" @click="search">搜索</el-button>
      </div>
    </div>
    <!--  -->
    <t-layout-page class="flex-table">
      <t-layout-page-item>
        <t-table
          :table="post.table"
          @size-change="handlesSizeChange"
          @page-change="handlesCurrentChange"
          @row-click="rowClick"
          :columns="post.table.columns"
        >
          <template #cTime="{ scope }"> {{ parseTime(scope.row.createTime, "{y}年{m}月{d}日") }} </template>
        </t-table>
      </t-layout-page-item>
    </t-layout-page>
  </div>
</template>

<script setup lang="ts">
import { ref } from "vue";
import { emailRecordList } from "@/api/workbench/email";
import { parseTime } from "@/utils";
const emits = defineEmits(["changeactivetype"]);
// import { stringOperator } from "@/utils";
// import { Search } from "@element-plus/icons-vue";
// import noData from "@/components/noData/index.vue";
// const router = useRouter();
const route = useRoute();
const routePath = ref();
routePath.value = route.path.split("/");

const titleInput = ref("");
const search = () => {
  getemailRecordList();
};
// interface dynamicList {
//   newsNoticeId: Number;
//   introduction: string;
//   publishTime: string;
//   top: Number;
//   now: Number;
//   title: string;
//   organizeName: string;
// }
// const list = ref<dynamicList[]>([]);
const post = reactive({
  table: {
    total: 0,
    currentPage: 1,
    pageSize: 20,
    data: [],
    // 表头数据
    columns: [
      { prop: "recipientsName", label: "收信人", width: 250 },
      { prop: "title", label: "主题" },
      { prop: "createTime", slotName: "cTime", label: "时间", width: 200 }
    ]
  }
});
const rowClick = (row: any) => {
  let info = {
    type: 4,
    prevType: 2,
    id: row.emailRecordId
  };
  emits("changeactivetype", info);
};
const handlesSizeChange = (val: number) => {
  post.table.pageSize = val;
  getemailRecordList();
};
const handlesCurrentChange = (val: number) => {
  post.table.currentPage = val;
  getemailRecordList();
};
const getemailRecordList = () => {
  let params = {
    search: titleInput.value,
    pushRecord: 0,
    page: post.table.currentPage,
    size: post.table.pageSize
  };
  emailRecordList(params).then((res: any) => {
    res.data.array.map((v: any) => {
      if (v.recipients) {
        v.recipientsName = v.recipients.map((v: any) => v.staffName).toString();
      }
    });
    post.table.data = res.data.array;
    post.table.total = res.data.totalSize;
  });
};
getemailRecordList();
</script>
<style scoped lang="scss">
.draft {
  width: 100%;
  height: 100%;
  padding: 10px 20px;
  .font {
    font-family: PingFangSC, PingFang SC;
    font-weight: 500;
  }
}
</style>
