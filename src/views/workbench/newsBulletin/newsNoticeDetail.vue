<template>
  <div class="news-detail flex-box">
    <div id="left" class="flex-box flex-direction-c" ref="left">
      <div class="iconImg flex-box flex-ver-v flex-ver-h-left">
        <div class="icon-back flex-box flex-ver" @click="toBack()">
          <el-icon color="#999"><ArrowLeft /></el-icon>
        </div>
        <!-- （0否1是） -->
        <el-dropdown>
          <el-button class="default_btn" v-if="info?.copy === 1">复制</el-button>
          <template #dropdown>
            <el-dropdown-menu>
              <el-dropdown-item @click="OriginalCopy('OriBtn')" class="OriBtn">原文复制</el-dropdown-item>
              <el-dropdown-item class="textBtn" @click="OriginalCopy('textBtn')">仅文本复制</el-dropdown-item>
            </el-dropdown-menu>
          </template>
        </el-dropdown>
      </div>
      <el-watermark style="flex: 1; overflow-y: auto" :content="config.content" :font="config.font">
        <div class="con flex-box flex-direction-c">
          <div class="new-title text-c mb10">{{ info.title }}</div>
          <div style="word-break: break-all; padding: 0 20px; text-align: justify" v-html="info.content"></div>
          <!-- 0819 新闻公告详情里的后缀隐藏掉 0829 取消隐藏 -->
          <div class="text-right new-intro">
            <div>{{ info.publishOrganizeName }}</div>
            <div>{{ parseTime(info.createTime, "{y}-{m}-{d}") }}</div>
          </div>
          <div v-if="info?.newsNoticeAttachList?.length" class="annex">
            附件：
            <div
              class="cursor flex-box flex-ver-v mt15"
              v-for="(item, index) in info.newsNoticeAttachList"
              :key="index"
              @click="downFile(item)"
            >
              <img src="@/assets/workbench/commission/feiyong.png" alt="" />
              <div class="color">{{ item.name }}</div>
            </div>
          </div>
        </div>
      </el-watermark>
    </div>
    <!-- 右侧新闻 -->
    <div class="right flex-box flex-direction-c">
      <div class="title ml16 mt15 mb12">{{ rightTitle }}</div>
      <div class="flex1" style="overflow-y: auto">
        <div class="right-list" v-for="(item, index) in list" :key="index" @click="toDetail(item.newsNoticeId)">
          <div class="flex-box flex-ver-v mb10">
            <div v-if="item.top === 1" class="up flx-center">置顶</div>
            <div class="list-title text-ellipsis" :class="item.top === 1 ? 'top-title' : 'w260'">{{ item.title }}</div>
          </div>
          <div class="font12 color-666 mle mb10">{{ item.introduction }}</div>
          <div class="flex-box flex-ver-v mb10">
            <div class="color-999 font12 mr10">{{ parseTime(item.createTime, "{y}-{m}-{d}") }}</div>
            <div class="tags">{{ item.NewsNoticeTypeIntro }}</div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { useRouter, useRoute } from "vue-router";
import { homePageNewsList } from "@/api/workbench/news";
import ClipboardJS from "clipboard";
import { download } from "@/api/index";
import moment from "moment";
const { proxy } = getCurrentInstance() as any;
const $ElMessage = proxy.$ElMessage;
const router = useRouter();
const route = useRoute();

import { parseTime } from "@/utils";
import { useUserStore } from "@/store/modules/user";
const userStore = useUserStore();
const { userInfo } = storeToRefs(userStore);

const config = reactive({
  content: `${userInfo.value.name} 中天控股`,
  font: {
    fontSize: 16,
    color: "rgba(51, 51, 51, 0.08)",
    fontFamily: "Vedana"
  }
});

// 获取新闻id
const homeIndex = ref();
homeIndex.value = route.query.homeIndex;
const newsNoticeId = ref();
newsNoticeId.value = route.query.newsNoticeId;
const newsBulletinType = ref();
newsBulletinType.value = route.query.newsBulletinType;
import { homePageNewsInfo } from "@/api/workbench/news";
let info = ref({
  title: "",
  introduction: "",
  content: "",
  organizeName: "",
  publishOrganizeName: "",
  createTime: "",
  newsNoticeAttachList: [{ name: "" }],
  copy: null
});
const getNewsInfo = () => {
  homePageNewsInfo({ newsNoticeId: newsNoticeId.value }).then((res: any) => {
    info.value = res.data;
  });
};

// 返回
const toBack = () => {
  let full = route.path.split("/");
  if (Number(homeIndex.value) === 1) {
    router.push({ path: `/${full[1]}` });
  } else {
    router.push({ path: `/${full[1]}/newsBulletin` });
  }
};
//复制
const OriginalCopy = async (btn: any) => {
  if (btn === "textBtn") {
    const content = info.value.content;
    const parser = new DOMParser();
    const doc = parser.parseFromString(content, "text/html");
    const textContent: any = doc.body.textContent || doc.documentElement.textContent || doc.body.innerText;
    const clipboard = new ClipboardJS(`.${btn}`, {
      text() {
        return textContent;
      }
    });
    clipboard.on("success", () => {
      $ElMessage.success({ message: "复制成功" });
    });
    clipboard.on("error", () => {
      $ElMessage.error({ message: "复制失败" });
    });
  } else {
    const content = info.value.content;
    const blob = new Blob([content], { type: "text/html" });
    const clipboardItem = new ClipboardItem({ "text/html": blob });
    try {
      await navigator.clipboard.write([clipboardItem]);
      $ElMessage.success({ message: "复制成功" });
    } catch (error) {
      $ElMessage.error({ message: "复制失败" });
    }
  }
};
// 右侧新闻
const rightTitle = ref("");
const list = ref();
const getNewsList = async () => {
  switch (newsBulletinType.value) {
    case "101":
      rightTitle.value = "新闻公告";
      break;
    case "102":
      rightTitle.value = "直击一线";
      break;
    case "103":
      rightTitle.value = "转型评述";
      break;
    case "104":
      rightTitle.value = "公告公示";
      break;
    default:
      break;
  }
  let postData = {
    type: newsBulletinType.value,
    publishFromTime: moment().subtract(7, "days").endOf("day").valueOf(),
    publishToTime: moment().startOf("day").valueOf() // 当天0点的时间格式);
  };
  let data = await homePageNewsList(postData);
  if (data.code === 20000) {
    list.value = data.data.array;
  }
};
// 点击进入详情
const toDetail = (item: any) => {
  newsNoticeId.value = item;
  // router.replace({ path: "/newsBulletin/newsNoticeDetail", query: { newsNoticeId: item } });
  getNewsInfo();
};

const downFile = (item: any) => {
  // const link = document.createElement("a");
  // 这里是将链接地址url转成blob地址，
  let params = {
    fileUrl: item.url,
    fileName: item.name,
    type: 102
  };
  download(params).then((res: any) => {
    if (res.code === 20000) {
      const link = document.createElement("a");
      fetch(res.data.downloadUrl)
        .then(res => res.blob())
        .then(blob => {
          link.href = URL.createObjectURL(blob);
          // 下载文件的名称及文件类型后缀
          link.download = res.data.fileName;
          document.body.appendChild(link);
          link.click();
          //在资源下载完成后 清除 占用的缓存资源
          window.URL.revokeObjectURL(link.href);
          document.body.removeChild(link);
        });
    }
  });
};
onMounted(() => {
  getNewsInfo();
  getNewsList();
});
</script>

<style scoped lang="scss">
* {
  user-select: none;
}
::-webkit-scrollbar {
  width: 0px;
}
.cursor {
  cursor: pointer;
}
.news-detail {
  width: 100%;
  height: 100%;
  .icon-back {
    width: 26px;
    height: 26px;
    background: #ffffff;
    border-radius: 4px;
    border: 1px solid #e9e9e9;
    cursor: pointer;
  }
  #left {
    width: 80%;
    height: 100%;
    background: #fff;
    border-radius: 6px;
    padding: 20px;
    overflow: hidden;
    .iconImg {
      margin-right: 20px;
      margin-bottom: 20px;
      height: 18px;
      cursor: pointer;
      justify-content: space-between;
      .icon-back {
        width: 26px;
        height: 26px;
        background: #ffffff;
        border-radius: 4px;
        border: 1px solid #e9e9e9;
      }
    }
    .back {
      width: 18px;
      height: 18px;
      margin-right: 5px;
    }
    .con {
      :deep(img) {
        width: 100%;
      }
    }
    .new-title {
      margin-top: 20px;
      font-size: 24px;
      font-family: PingFangSC-Medium, PingFang SC;
      font-weight: 500;
      color: #333333;
      line-height: 34px;
      text-align: center;
    }
    .new-intro {
      font-size: 14px;
      font-family: PingFangSC-Medium, PingFang SC;
      font-weight: 500;
      color: #333333;
      margin-top: 25px;
      margin-right: 20px;
    }
    .annex {
      padding: 0 20px;
      font-size: 14px;
      font-family: PingFangSC-Medium, PingFang SC;
      font-weight: 500;
      margin-top: 30px;
      color: #333333;
      .color {
        color: #2e65df;
      }
      img {
        width: 26px;
        height: 26px;
        margin-right: 14px;
      }
    }
  }
  .right {
    width: 20%;
    height: 100%;
    background: #fff;
    border-radius: 6px;
    overflow-y: auto;
    margin-left: 10px;
    .title {
      height: 16px;
      font-size: 16px;
      font-family: PingFangSC-Semibold, PingFang SC;
      font-weight: 600;
      color: #333333;
    }
    .right-list {
      width: 100%;
      cursor: pointer;
      padding: 0 12px;
      border-bottom: 1px solid #f0f0f0;
      padding-top: 12px;
      &:hover {
        background: #f6f7fb;
      }
      .up {
        width: 30px;
        min-width: 30px;
        height: 20px;
        background: #ff3b30;
        color: #fff;
        font-size: 12px;
        padding: 2px;
        margin-right: 10px;
        border-radius: 4px;
      }
      .list-title {
        font-size: 14px;
        font-family: PingFangSC-Medium, PingFang SC;
        font-weight: 500;
      }
      .top-title {
        color: $primary-color !important;
        width: 220px;
      }
      .w260 {
        width: 260px;
        color: #333333 !important;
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
}
</style>
