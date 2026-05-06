<template>
  <div class="file">
    <div class="post_table flex-box flex-between">
      <el-select v-model="valueOption" class="m-2 w200" placeholder="" @change="search">
        <el-option v-for="(item, index) in options" :key="index + 'options'" :label="item.shortName" :value="item.organizeId" />
      </el-select>
      <el-date-picker
        class="w200 ml10"
        v-model="post.formData.searchPublishTime"
        @change="search"
        type="date"
        placeholder="请选择发布时间"
        value-format="x"
      />
      <div class="w100Per flex-box flex-ver-h-right">
        <el-input
          class="mr8 search-border"
          clearable
          style="width: 228px"
          @keyup.enter="search"
          @clear="search"
          v-model="post.formData.title"
          placeholder="请输入关键字"
        >
          <template #prefix>
            <el-icon color="#004a9a">
              <Search />
            </el-icon>
          </template>
        </el-input>
        <el-button type="primary" @click="search">搜索</el-button>
        <div v-if="stringOperator('156695')" round class="right-button font12" @click="toEdit">
          <el-icon class="icon" size="16">
            <Setting />
          </el-icon>
          <span class="ml4">管理后台</span>
        </div>
      </div>
    </div>
    <div class="radioBox">
      <radio-button v-model:btnDefault="btnDefault" :radioGroupList="radioGroupList" @change-btn="changeBtn"></radio-button>
    </div>
    <div class="scrollBar flex-box flex-direction-c" v-if="list.length > 0">
      <el-backtop target=".scrollBar" :visibility-height="100" :bottom="10" :right="20">
        <div class="topClassText">
          <el-icon><ArrowUpBold /></el-icon>顶部
        </div>
      </el-backtop>
      <div class="listBox flex-box flex-direction-c" id="listBox">
        <el-watermark style="flex: 1" :content="config.content" :font="config.font">
          <div class="file-box" v-for="(item, index) in list" :key="index" @click="toInfo(item)">
            <div class="file-line">
              <div class="flex-box flex-ver-v flex-between">
                <div class="flex-box flex-ver-v w80p">
                  <div v-if="item.top === 1" class="up flex-box flex-ver">置顶</div>
                  <div class="title over-nowrap" :style="{ color: item.top === 1 ? '#004a9a' : '#333333' }">
                    {{ item.title }}
                  </div>
                </div>
                <div class="w20p flex-box flex-ver-v flex-ver-h-right">
                  <div class="font12 mr8 blue" :class="item.color">{{ item.FileNoticeTypeIntro }}</div>
                  <div class="tags" v-if="item.organizeNames && item.organizeNames?.length">
                    {{ item.organizeNames?.split(",")[0] }}
                  </div>
                  <div class="color-999 font12 ml10 flex-ver-h-right flex-box" style="width: 75px">
                    {{ parseTime(item.publishTime, "{y}-{m}-{d}") }}
                  </div>
                </div>
              </div>
            </div>
          </div>
        </el-watermark>
      </div>
      <div v-if="list.length > 0" class="pagination flex-box flex-ver-h-right mt30">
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
    </div>
    <div class="h100p flex-box flex-ver" v-else>
      <noData></noData>
    </div>
  </div>
</template>
<script setup lang="ts" name="fileMessage">
import { useRouter, useRoute } from "vue-router";
import { Search } from "@element-plus/icons-vue";
import radioButton from "@/components/radioButton/index.vue";
import { fileMessageList } from "@/api/workbench/file";
import { myVisiblePortalAndAllParentList } from "@/api/home";
import { parseTime, stringOperator } from "@/utils";
import noData from "@/components/noData/index.vue";
import { useUserStore } from "@/store/modules/user";
const userStore = useUserStore();
const { userInfo } = storeToRefs(userStore);
// interface opAgency {
//   shortName: string;
//   organizeId: any;
// }
const options: any = ref([]);
const router = useRouter();
const route = useRoute();
const valueOption: any = ref(" ");
const routePath = ref();
routePath.value = route.path.split("/");
const btnDefault = ref("全部");
const toEdit = () => {
  console.log(`/${routePath.value[1]}/fileMessage/fileMessageEdit`);
  router.push({ path: `/${routePath.value[1]}/fileMessage/fileMessageEdit` });
};
const toInfo = (item: any) => {
  router.push({ path: `/${routePath.value[1]}/fileMessage/fileMessageInfo`, query: { fileNoticeId: item.fileNoticeId } });
};
// 文件通知状态
const radioGroupList = reactive([{ label: "全部", value: "" }, { label: "文件" }, { label: "通知" }, { label: "党群" }]);
const fileNoticeType = ref<number | string>("");
interface fileList {
  top: Number;
  title: string;
  organizeNames: string;
  publishOrganizeName: string;
  publishTime: string;
  FileNoticeTypeIntro: string;
  color: string;
}
// 查询
const search = () => {
  post.table.currentPage = 1;
  getList();
};
const list = ref<fileList[]>([]);
const changeBtn = (accept: any) => {
  post.table.currentPage = 1;
  switch (accept) {
    case "全部":
      fileNoticeType.value = "";
      break;
    case "党群":
      fileNoticeType.value = 103;
      break;
    case "通知":
      fileNoticeType.value = 102;
      break;
    case "文件":
      fileNoticeType.value = 101;
      break;
  }
  getList();
};

const post = reactive({
  table: {
    total: 0,
    currentPage: 1,
    pageSize: 20
  },
  formData: {
    searchPublishTime: "",
    title: ""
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
// 点击查询按钮

const getMyScopeTree = async () => {
  let res = await myVisiblePortalAndAllParentList();
  if (res.code === 20000) {
    options.value = res.data.array;
    options.value.unshift({ shortName: "全部", organizeId: " " });
  }
};

const config = reactive({
  content: `${userInfo.value.name} 中天控股`,
  font: {
    fontSize: 16,
    color: "rgba(51, 51, 51, 0.08)",
    fontFamily: "Vedana"
  }
});
const getList = async () => {
  handleScroll();
  let postData = {
    ...post.formData,
    page: post.table.currentPage,
    size: post.table.pageSize,
    organizeId: valueOption.value,
    fileNoticeType: fileNoticeType.value
  };
  postData.organizeId = postData.organizeId === " " ? "" : postData.organizeId;
  fileMessageList(postData).then((res: any) => {
    const aList = res.data?.array.map((item: any) => {
      // 将 item.organizeNames 转换为字符串，然后使用正则表达式去除方括号和双引号
      const cleanedOrganizeNames = JSON.stringify(item.organizeNames).replace(/[\[\]"]/g, "");
      let color = "";
      switch (item.fileNoticeType) {
        case 101:
          color = "green";
          break;
        case 102:
          color = "blue";
          break;
        case 103:
          color = "red";
          break;
        default:
          break;
      }
      return {
        ...item,
        organizeNames: cleanedOrganizeNames,
        color: color
      };
    });
    list.value = aList;
    post.table.total = res.data.totalSize;
  });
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
import { onMounted } from "vue";
onMounted(() => {
  getList();
  getMyScopeTree();
});
</script>

<style scoped lang="scss">
.file .listBox::-webkit-scrollbar {
  display: none !important;
}
.file {
  height: 100%;
  position: relative;
  background: #fff;
  padding: 20px 0;
  display: flex;
  border-radius: 6px;
  flex-direction: column;

  .w200 {
    width: 200px;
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
  .file-box {
    padding: 0 20px;
    &:hover {
      background: #edf3f9;
    }
    .file-line {
      cursor: pointer;
      padding: 10px 0;
      width: 100%;
      border-bottom: 1px solid #f0f0f0;
      &:hover {
        background: #edf3f9;
      }
      .w80p {
        width: 75%;
      }
      .w20p {
        width: 25%;
      }
      .up {
        width: 28px;
        height: 20px;
        background: #ff3b30;
        border-radius: 4px;
        color: #fff;
        font-size: 12px;
        padding: 2px;
        margin-right: 10px;
        min-width: 28px;
      }

      .title {
        font-size: 14px;
        font-family: PingFangSC-Medium, PingFang SC;
        font-weight: 500;
        line-height: 14px;
      }

      .tags {
        background: #dfe9ff;
        color: $primary-color;
        padding: 3px;
        font-size: 12px;
        border-radius: 4px;
      }
      .blue {
        background: #ebf4ff;
        color: #4c9dff;
        padding: 4px 6px;
        border-radius: 4px;
      }
      .red {
        background: #ffeded;
        color: #ff4c4c;
        padding: 4px 6px;
        border-radius: 4px;
      }
      .green {
        background: #e5faf0;
        color: #56b889;
        padding: 4px 6px;
        border-radius: 4px;
      }
    }
  }
  .scrollBar {
    overflow: hidden;
    height: 100%;
    .listBox {
      height: 100%;
      overflow: hidden;
      overflow-y: scroll;
      flex: 1;
    }
  }
  .pagination {
    padding: 0 20px;
  }
  .noCopy {
    user-select: none;
  }

  // 导航栏添加
  .add-pic {
    position: relative;
    width: 16px;
    height: 16px;
  }

  .t-query-condition.el-form {
    display: flex;
    flex: none;
  }

  .header_title {
    margin: 0;
    padding: 0;
  }

  .add-box {
    position: absolute;
    right: 20px;
    top: 18px;
  }

  :deep(.post_table) {
    width: 100%;
    padding: 0 20px;

    .t-table .header_wrap {
      margin-bottom: 35px;
    }
  }
}
.radioBox {
  margin-bottom: 10px;
  padding: 0 20px;
  .radioButton {
    padding-left: 0;
  }
}
</style>
