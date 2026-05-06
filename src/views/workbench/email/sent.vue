<template>
  <div class="sent flex-box flex-direction-c">
    <div class="flex-box flex-ver-v flex-between header">
      <div class="font font16 color-333">已发送</div>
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
    <div v-if="list.length > 0" class="listBox flex-box flex-direction-c">
      <div class="inbox-con" v-for="item in list" :key="item.emailRecordId" @click="toDetail(item)">
        <div class="flex-box flex-ver-v flex-between mb5">
          <div class="font12 w90p over-nowrap">
            <span class="font color-333">{{ item.title }}</span>
            <span>—</span>
            <span class="color-666">{{ item.content }}</span>
          </div>
          <div class="font font12 mindate mr15 flex-box flex-ver-v">
            <div>{{ parseTime(item.pushTime, "{m}月{d}日") }}</div>
          </div>
        </div>
        <div class="flex-box flex-ver-v flex-between">
          <div class="font color-333 font12">
            收件人：<span v-for="(it2, in2) in item.recipientsName" :key="in2" class="mr6"> {{ it2 }}</span>
            <span v-if="item.recipientsLength > 16">等{{ item.recipientsLength }}人</span>
          </div>
          <div class="font font12 checkData flex-box flex-ver-v">
            <div class="mr15">
              <span class="readNum">{{ item.readNum }}</span> / <span class="unreadNum">{{ item.unreadNum }}</span>
            </div>
          </div>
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
import { ref, onMounted } from "vue";
import noData from "@/components/noData/index.vue";
import { parseTime } from "@/utils";
import { emailRecordList } from "@/api/workbench/email";
// import { stringOperator } from "@/utils";
// import { Search } from "@element-plus/icons-vue";
// import noData from "@/components/noData/index.vue";
// const router = useRouter();
const emits = defineEmits(["changeactivetype"]);
const route = useRoute();
const routePath = ref();
routePath.value = route.path.split("/");

const titleInput = ref("");
const search = () => {
  getemailRecordList();
};
interface dynamicList {
  emailRecordId: number;
  recipientsLength: number;
  content: string;
  pushTime: string;
  title: string;
  recipientsName: string;
  readNum: number;
  unreadNum: number;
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
  getemailRecordList();
};
const handlesCurrentChange = (val: number) => {
  post.table.currentPage = val;
  getemailRecordList();
};
const getemailRecordList = () => {
  let params = {
    search: titleInput.value,
    pushRecord: 1,
    page: post.table.currentPage,
    size: post.table.pageSize
  };
  emailRecordList(params).then((res: any) => {
    res.data.array.map((v: any) => {
      v.recipientsLength = v.recipients.length;
      if (v.recipients.length > 16) {
        v.recipientsName = v.recipients.slice(0, 16).map((v: any) => v.staffName);
      } else {
        v.recipientsName = v.recipients.map((v: any) => v.staffName);
      }
    });
    list.value = res.data.array;
    post.table.total = res.data.totalSize;
  });
};

const toDetail = (item: any) => {
  let info = {
    type: 5,
    prevType: 1,
    id: item.emailRecordId
  };
  emits("changeactivetype", info);
};

onMounted(() => {
  getemailRecordList();
});
</script>
<style scoped lang="scss">
.sent {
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
    width: 90%;
  }
  .listBox {
    overflow: hidden;
    overflow-y: auto;
    flex: 1;
  }
  .blue-top {
    width: 100%;
    border-bottom: 1px solid #a5c1ff;
    padding-bottom: 5px;
    color: #2e65df;
  }
  .inbox-con {
    width: 100%;
    cursor: pointer;
    border-bottom: 1px solid #f0f0f0;
    padding: 9px 20px;
    .points {
      width: 6px;
      height: 6px;
      background: #faa100;
      border-radius: 50%;
    }
    .mindate {
      text-align: right;
    }
    .readNum {
      color: #004a9a;
    }
    .unreadNum {
      color: #ee5d55;
    }
  }
  .inbox-con:hover {
    background-color: #f5f7fa;
  }
}
</style>
