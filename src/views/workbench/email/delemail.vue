<template>
  <div class="draft flex-box flex-direction-c">
    <div class="flex-box flex-ver-v flex-between">
      <div>
        <!-- <el-dropdown @command="handleCommand">
          <span class="pointer" style="outline: none">
            <span class="font font14">全部消息</span>
            <el-icon class="el-icon--right"><arrow-down /></el-icon>
          </span>
          <template #dropdown>
            <el-dropdown-menu>
              <el-dropdown-item :command="'del'">彻底删除</el-dropdown-item>
              <el-dropdown-item :command="'reset'">恢复</el-dropdown-item>
            </el-dropdown-menu>
          </template>
        </el-dropdown> -->
      </div>
      <div class="flex-box flex-ver-v">
        <el-input
          class="mr10 w200 search-border"
          clearable
          @keyup.enter="getdelEmailRecordList"
          @clear="getdelEmailRecordList"
          v-model="titleInput"
          placeholder="请输入关键字"
        >
          <template #prefix>
            <el-icon color="#999">
              <Search />
            </el-icon>
          </template>
        </el-input>
        <el-button type="primary" @click="getdelEmailRecordList">搜索</el-button>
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
          <template #createTime="{ scope }"> {{ scope.row.newTime }} </template>
        </t-table>
      </t-layout-page-item>
    </t-layout-page>
  </div>
</template>

<script setup lang="ts">
import { ref } from "vue";
// import { ArrowDown } from "@element-plus/icons-vue";
import { delEmailRecordList } from "@/api/workbench/email";
// import { stringOperator } from "@/utils";
import { parseTime } from "@/utils";
// import { Search } from "@element-plus/icons-vue";
// import noData from "@/components/noData/index.vue";
// const router = useRouter();
const route = useRoute();
const routePath = ref();
routePath.value = route.path.split("/");

const emits = defineEmits(["changeactivetype"]);
const titleInput = ref("");

// const handleCommand = (row: any) => {
//   console.log(row);
// };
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
    // firstColumn: { type: "selection", fixed: true },
    // 表头数据
    columns: [
      { prop: "recipientsName", label: "收信人/发件人", width: 240 },
      { prop: "titleCon", label: "主题" },
      { prop: "createTime", label: "时间", slotName: "createTime", width: 200 }
    ]
  }
});
const handlesSizeChange = (val: number) => {
  post.table.pageSize = val;
  getdelEmailRecordList();
};
const handlesCurrentChange = (val: number) => {
  post.table.currentPage = val;
  getdelEmailRecordList();
};
const rowClick = (row: any) => {
  let info = {
    type: 5,
    prevType: 3,
    id: row.delEmailRecordId
  };
  emits("changeactivetype", info);
};

const getdelEmailRecordList = () => {
  let params = {
    search: titleInput.value,
    page: post.table.currentPage,
    size: post.table.pageSize
  };
  delEmailRecordList(params).then((res: any) => {
    res.data.array.map((v: any) => {
      if (v.EmailTypeIntro === "发件" && v.emailRecord.recipientIds.length > 0) {
        v.titleCon = v.emailRecord.title;
        v.recipientsName = v.emailRecord.recipients.map((v: any) => v.staffName).toString();
        v.newTime = parseTime(v.emailRecord.pushTime, "{y}年{m}月{d}日");
      } else if (v.EmailTypeIntro === "收件" && v.inboxRecord.recipientIds.length > 0) {
        v.titleCon = v.inboxRecord.title;
        v.newTime = parseTime(v.inboxRecord.pushTime, "{y}年{m}月{d}日");
        v.recipientsName = v.inboxRecord.senderName;
      }
    });
    post.table.data = res.data.array;
    post.table.total = res.data.totalSize;
  });
};
getdelEmailRecordList();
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
  .w200 {
    width: 200px;
  }
}
</style>
