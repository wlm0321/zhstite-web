<template>
  <div id="news-notice" ref="newsNotice">
    <div class="flex-box flex-between mb20 noticeHeader">
      <!--  -->
      <div class="flex-box">
        <el-select v-model="(valueOption as any)" @change="search()" placeholder="全部" style="width: 163px">
          <el-option v-for="(item, index) in options" :key="'options' + index" :label="item.shortName" :value="item.organizeId" />
        </el-select>
        <el-date-picker
          class="ml10"
          style="width: 199px"
          v-model="dataPicker"
          type="date"
          @change="search()"
          placeholder="请选择时间"
        />
        <el-button class="ml10" @click="reset()">重置</el-button>
      </div>
      <div class="flex-box">
        <el-input
          class="mr10 w200 search-border"
          clearable
          @keyup.enter="search()"
          @clear="search"
          v-model="titleInput"
          placeholder="请输入关键字"
        >
          <template #prefix>
            <el-icon color="#004a9a">
              <Search />
            </el-icon>
          </template>
        </el-input>
        <el-button type="primary" @click="search">搜索</el-button>
        <div v-if="stringOperator('609983')" round class="right-button font12" @click="toManage">
          <el-icon class="icon" size="16">
            <Setting />
          </el-icon>
          <span class="ml4">管理后台</span>
        </div>
      </div>
    </div>

    <div class="listBox flex-box flex-direction-c" v-if="list.length > 0" id="listBox">
      <el-watermark style="flex: 1" :content="config.content" :font="config.font">
        <div class="news-box" v-for="(item, index) in list" :key="index" @click="toDetail(item.newsNoticeId)">
          <div class="news-line">
            <div class="flex-box flex-ver-v flex-between">
              <div class="flex-box flex-ver-v w80p">
                <div class="now" v-if="item.top === 1">置顶</div>
                <div class="now" v-else-if="item.now === 1">NEW</div>
                <div class="title over-nowrap" :style="{ color: item.top === 1 ? '#004a9a' : '#333333' }">
                  {{ item.title }}
                </div>
              </div>
              <div class="mw flex-box flex-ver-v flex-ver-h-right">
                <div class="tags">{{ item.organizeName }}</div>
                <div class="color-999 font12 ml10">{{ parseTime(item.publishTime, "{y}-{m}-{d}") }}</div>
              </div>
            </div>
          </div>
        </div>
      </el-watermark>
    </div>
    <div v-if="list.length > 0" class="pageFoot flex-box flex-ver-h-right mt30">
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

<script setup lang="ts" name="newsBulletin">
import { ref } from "vue";
import { parseTime, stringOperator } from "@/utils";
import noData from "@/components/noData/index.vue";
// import manageBackend from "./manageBackend.vue";
import { useRouter, useRoute } from "vue-router";
import { Search } from "@element-plus/icons-vue";
import { onMounted } from "vue";
import { homePageNewsList } from "@/api/workbench/news";
import { myVisiblePortalAndAllParentList } from "@/api/home";
import { useUserStore } from "@/store/modules/user";

const userStore = useUserStore();
const route = useRoute();
const { userInfo } = storeToRefs(userStore);
const { newsBulletinType } = storeToRefs(userStore);
const router = useRouter();
const newsNotice = ref();
const valueOption: any = ref(" ");
// interface opAgency {
//   shortName: string;
//   organizeId: number | string;
// }
const config = reactive({
  content: `${userInfo.value.name} 中天控股`,
  font: {
    fontSize: 16,
    color: "rgba(51, 51, 51, 0.08)",
    fontFamily: "Vedana"
  }
});
const options: any = ref([]);
interface dynamicList {
  newsNoticeId: Number;
  introduction: string;
  publishTime: string;
  top: Number;
  now: Number;
  title: string;
  organizeName: string;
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
  getList();
};
const handlesCurrentChange = (val: number) => {
  post.table.currentPage = val;
  getList();
};
const reset = () => {
  titleInput.value = "";
  valueOption.value = " ";
  dataPicker.value = "";
  post.table.currentPage = 1;
  getList();
};
const getList = async () => {
  handleScroll();
  let postData = {
    title: titleInput.value,
    publishFromTime: dataPicker.value ? Date.parse(dataPicker.value) : "",
    organizeId: valueOption.value,
    page: post.table.currentPage,
    size: post.table.pageSize,
    type: newsBulletinType.value
  };
  postData.organizeId = postData.organizeId === " " ? "" : postData.organizeId;
  let res = await homePageNewsList(postData);
  if (res.code === 20000) {
    list.value = res.data.array;
    post.table.total = res.data.totalSize;
  }
};
const handleScroll = () => {
  let parents: any = document.getElementById("listBox");
  nextTick(() => {
    parents?.scrollTo({
      top: 0,
      behavior: "smooth" // 可选，使滚动平滑});
    });
  });
};
const getMyPortalAndRootOrganizes = async () => {
  let res = await myVisiblePortalAndAllParentList();
  options.value = res.data.array;
  options.value.unshift({ shortName: "全部", organizeId: " " });
};
const titleInput = ref("");
const dataPicker = ref("");
// 查询
const search = () => {
  post.table.currentPage = 1;
  getList();
};
// 管理后台
const toManage = () => {
  let full = route.path.split("/");
  router.push({
    path: `/${full[1]}/newsBulletin/manageBackend`,
    query: {
      newsBulletinType: newsBulletinType.value
    }
  });
};
onMounted(() => {
  console.log("onMounted");
  getList();
  getMyPortalAndRootOrganizes();
});
onActivated(() => {
  console.log("onActivated");
});
// 点击进入详情
const toDetail = (item: any) => {
  let full = route.path.split("/");
  router.push({
    path: `/${full[1]}/newsBulletin/newsNoticeDetail`,
    query: { newsNoticeId: item, newsBulletinType: newsBulletinType.value }
  });
};
</script>

<style scoped lang="scss">
* {
  user-select: none;
}

#news-notice {
  width: 100%;
  height: 100%;
  background: #fff;
  padding: 20px 0;
  border-radius: 6px;
  overflow: hidden;
  display: flex;
  flex-direction: column;
  .noticeHeader,
  .pageFoot {
    padding: 0 20px;
  }
  .listBox {
    overflow: hidden;
    overflow-y: auto;
    flex: 1;
  }
  .active {
    background: #e5edff;
    color: $primary-color;
  }
  ::-webkit-scrollbar {
    display: none;
  }
  .right-button {
    display: flex;
    cursor: pointer;
    justify-content: center; /* 水平居中 */
    align-items: center; /* 垂直居中 */
    width: 95px;
    height: 30px;
    border-radius: 15px;
    border: 1px solid $primary-color;
    text-align: center;
    line-height: 26px;
    cursor: pointer;
    color: $primary-color;
    margin-left: 20px;
  }
  .w200 {
    width: 200px;
  }
  .w80p {
    width: 80%;
  }
  .tabs-right:hover {
    background: #e5edff;
  }
  .news-box {
    padding: 0 20px;
    &:hover {
      background: #edf3f9;
    }
    .news-line {
      cursor: pointer;
      padding: 10px 0;
      width: 100%;
      border-bottom: 1px solid #f0f0f0;
      &:hover {
        background: #edf3f9;
        color: $primary-color !important;
      }
      .up {
        width: 16px;
        height: 16px;
        margin-right: 6px;
      }
      .now {
        min-width: 30px;
        display: flex;
        align-items: center;
        justify-content: center;
        background: #ff5851;
        border-radius: 3px;
        color: #fff;
        font-size: 10px;
        height: 14px;
        text-align: center;
        margin-right: 10px;
      }
      .mw {
        min-width: 20%;
      }
      .title {
        // color: #333333;
        font-size: 14px;
        font-family: PingFangSC-Medium, PingFang SC;
        font-weight: 500;
        line-height: 14px;
      }
      .tags {
        background: #e8f3ff;
        color: #1c7ee7;
        padding: 3px;
        font-size: 12px;
        border-radius: 4px;
      }
    }
  }

  // .news-line:hover {
  //   color: #004a9a;
  // }
}
</style>
