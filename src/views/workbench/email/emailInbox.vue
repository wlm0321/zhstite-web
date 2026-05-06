<template>
  <div class="inbox flex-box flex-direction-c">
    <div class="flex-box flex-ver-v flex-between header">
      <div class="font font16 color-000">收件箱</div>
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
        <el-radio-button @click="readAll" class="all-read" value="">
          <template #default>
            <img src="@/assets/images/read.png" class="read" />
            <span class="font12">全部已读</span>
          </template>
        </el-radio-button>
      </div>
    </div>
    <!--  -->
    <div v-if="list.length > 0" class="listBox flex-box flex-direction-c mt10">
      <div class="inbox-con" v-for="item in list" :key="item.emailId" @click="toDetail(item)">
        <div class="flex-box flex-ver-v flex-between mb5">
          <div class="points mr6" :class="item.readRecord === 0 ? 'pointsbg' : 'pointdb'"></div>
          <div class="font12 w90p over-nowrap">
            <span class="font" :class="item.readRecord === 0 ? 'color-000' : 'color-666'">{{ item.title }}</span>
            <span>—</span>
            <span :class="item.readRecord === 0 ? 'color-666' : 'color-999'">{{ item.content }}</span>
          </div>
          <div class="font font12 mindate flex-box flex-ver-v">
            <img v-if="item.attachs && item.attachs.length > 0" class="date-img" src="@/assets/workbench/email/fujian.png" />
            <div v-else class="date-img"></div>
            <div class="ml5">{{ parseTime(item.pushTime, "{m}月{d}日") }}</div>
          </div>
        </div>
        <div class="flex-box flex-ver-v">
          <div class="font font12" :class="item.readRecord === 0 ? 'color-000' : 'color-999'">{{ item.senderName }}</div>
        </div>
      </div>
    </div>
    <div v-if="list.length > 0" class="flex-box flex-ver-h-right mt30">
      <el-pagination
        v-model:current-page="post.table.currentPage"
        v-model:page-size="post.table.pageSize"
        background
        :small="true"
        :page-sizes="[10, 20, 50, 100]"
        layout="total, sizes,prev, pager, next, jumper"
        :total="post.table.total"
        @size-change="handlesSizeChange"
        @current-change="handlesCurrentChange"
      />
    </div>
    <div class="flex1 flex-box flex-ver" v-else>
      <noData></noData>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref } from "vue";
const { proxy } = getCurrentInstance() as any;
const $ElMessage = proxy.$ElMessage;
import noData from "@/components/noData/index.vue";
const emits = defineEmits(["changeactivetype"]);
import { parseTime } from "@/utils";
import { inboxRecordList, inboxRecordallRead } from "@/api/workbench/email";
import { useUserStore } from "@/store/modules/user";
const userStore = useUserStore();
// import { stringOperator } from "@/utils";
// import { Search } from "@element-plus/icons-vue";
// import noData from "@/components/noData/index.vue";
// const router = useRouter();
const route = useRoute();
const routePath = ref();
routePath.value = route.path.split("/");

const readAll = () => {
  titleInput.value = "";
  inboxRecordallRead().then((res: any) => {
    if (res.code === 20000) {
      $ElMessage.success({ message: "全部已读成功" });
      userStore.inboxUnReadNumber = 0;
      getinboxRecordList();
    }
  });
};

const titleInput = ref("");
const search = () => {
  getinboxRecordList();
};
interface dynamicList {
  emailId: number;
  senderName: string;
  content: string;
  title: string;
  pushTime: string;
  readRecord: number;
  attachs: string;
}
const list = ref<dynamicList[]>([]);
const post = reactive({
  table: {
    total: 0,
    currentPage: 1,
    pageSize: 20
  }
});
const handlesSizeChange = (val: number) => {
  post.table.pageSize = val;
  getinboxRecordList();
};
const handlesCurrentChange = (val: number) => {
  post.table.currentPage = val;
  getinboxRecordList();
};

const getinboxRecordList = () => {
  let params = {
    search: titleInput.value,
    page: post.table.currentPage,
    size: post.table.pageSize
  };
  inboxRecordList(params).then((res: any) => {
    list.value = res.data.array;
    post.table.total = res.data.totalSize;
  });
};
getinboxRecordList();

const toDetail = (item: any) => {
  let info = {
    type: 5,
    prevType: 0,
    id: item.inboxRecordId
  };
  if (item.readRecord === 0) {
    userStore.inboxUnReadNumber =
      Number(userStore.inboxUnReadNumber) > 0 ? Number(userStore.inboxUnReadNumber) - 1 : Number(userStore.inboxUnReadNumber);
  }
  emits("changeactivetype", info);
};
</script>
<style scoped lang="scss">
.inbox {
  width: 100%;
  height: 100%;
  padding: 10px 0px;
  .header {
    padding: 0 20px;
  }
  .font {
    font-family: PingFangSC, PingFang SC;
    font-weight: 500;
  }
  .w200 {
    width: 200px;
  }
  .w90p {
    width: 92%;
  }
  .listBox {
    overflow: hidden;
    overflow-y: auto;
    flex: 1;
  }
  .all-read {
    width: 95px;
    height: 30px;
    line-height: 26px;
    border-radius: 15px;
    margin-left: 20px;
    text-align: center;
    cursor: pointer;
    :deep(.el-radio-button__inner) {
      border-left: var(--el-border);
      border-radius: var(--el-border-radius-base);
    }
    .read {
      width: 16px;
      height: 16px;
      vertical-align: middle;
      margin-right: 4px;
    }
  }
  .blue-top {
    width: 100%;
    border-bottom: 1px solid #a5c1ff;
    padding-bottom: 5px;
    color: #2e65df;
  }
  .inbox-con {
    width: 100%;
    border-bottom: 1px solid #f0f0f0;
    padding: 9px 20px;
    cursor: pointer;
    .points {
      width: 6px;
      height: 6px;
      border-radius: 50%;
    }
    .pointsbg {
      background: #2e65df;
    }
    .pointdb {
      background: #dbdbdb;
    }
    .mindate {
      min-width: 80px;
      // background: red;
      .date-img {
        width: 14px;
        height: 14px;
      }
    }
  }
  .inbox-con:hover {
    background-color: #f5f7fa;
  }
  .color-000 {
    color: #000;
  }
}
</style>
