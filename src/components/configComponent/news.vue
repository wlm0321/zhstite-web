<!--
 *  ┌─────────────────────────────────────────────────────────────┐
 *  │┌───┬───┬───┬───┬───┬───┬───┬───┬───┬───┬───┬───┬───┬───┬───┐│
 *  ││Esc│!1 │@2 │#3 │$4 │%5 │^6 │&7 │*8 │(9 │)0 │_- │+= │|\ │`~ ││
 *  │├───┴─┬─┴─┬─┴─┬─┴─┬─┴─┬─┴─┬─┴─┬─┴─┬─┴─┬─┴─┬─┴─┬─┴─┬─┴─┬─┴───┤│
 *  ││ Tab │ Q │ W │ E │ R │ T │ Y │ U │ I │ O │ P │{[ │}] │ BS  ││
 *  │├─────┴┬──┴┬──┴┬──┴┬──┴┬──┴┬──┴┬──┴┬──┴┬──┴┬──┴┬──┴┬──┴─────┤│
 *  ││ Ctrl │ A │ S │ D │ F │ G │ H │ J │ K │ L │: ;│" '│ Enter  ││
 *  │├──────┴─┬─┴─┬─┴─┬─┴─┬─┴─┬─┴─┬─┴─┬─┴─┬─┴─┬─┴─┬─┴─┬─┴────┬───┤│
 *  ││ Shift  │ Z │ X │ C │ V │ B │ N │ M │< ,│> .│? /│Shift │Fn ││
 *  │└─────┬──┴┬──┴──┬┴───┴───┴───┴───┴───┴──┬┴───┴┬──┴┬─────┴───┘│
 *  │      │Fn │ Alt │         Space         │ Alt │Win│   HHKB   │
 *  │      └───┴─────┴───────────────────────┴─────┴───┘          │
 *  └─────────────────────────────────────────────────────────────┘
 -->

<!--
 * @Author: zhangdi mkdeeee@gmail.com
 * @Date: 2023-09-26 18:51:05
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-07-31 14:58:57
 * @Description: 
 * @FilePath: \ztportal-web\src\components\configComponent\news.vue
 * 
-->
<template>
  <div class="chairman" ref="chairman">
    <!-- <img src="@/assets/logo/home_semicircle.png" class="home_semicircle" /> -->
    <homeHeader title="" :identifying="'trendsLeft'" @even-more="evenMore" slotName="paging">
      <template #btnGroup>
        <div class="fileType flex-box mr10 mb0">
          <el-button
            v-for="(item, index) in btnGroup"
            :key="index + 'btnGroup'"
            class="btn group-btn"
            :class="{ activeGroup: newsType === item.status }"
            round
            @click="changeType(item)"
          >
            <span>{{ item.name }}</span>
          </el-button>
        </div>
      </template>
      <template #paging>
        <paging
          :current-page="formData.page"
          layout="prev, jumper, next"
          :total="formData.total"
          @check-current-change="checkCurrentChange"
        ></paging>
      </template>
    </homeHeader>
    <div v-if="list.length > 0" class="w100Per mt9 chairmanList">
      <div @click="toDetail(item)" v-for="(item, index) in list" :key="index">
        <div class="chairman-line flex-box flex-between flex-ver-v">
          <div class="flex-box flex-ver-v flex1 overhidden">
            <svgIcon v-if="item.top === 1" icon-class="icon-a-zhidingbeifen4" class="up-icon"></svgIcon>
            <div v-else class="ponits"></div>
            <div class="color-333 font14 ml6 news-title">{{ item.title }}</div>
            <!-- <div class="now" v-if="item.now === 1">NEW</div> -->
            <svgIcon v-if="item.now === 1" icon-class="icon-a-zhidingbeifen6" class="up-icon ml6"></svgIcon>
          </div>
          <div class="mw70 color-999 font12">{{ parseTime(item.publishTime, "{y}-{m}-{d}") }}</div>
        </div>
      </div>
    </div>
    <el-empty
      v-else
      class="no-padding flex-box flex-ver"
      style="flex: 1"
      image="https://zh-test-bucket.oss-cn-hangzhou.aliyuncs.com/portal/1712717320352_noNews.png"
      description="暂无新闻"
      :image-size="160"
    />
  </div>
</template>

<script setup lang="ts">
import { homePageNewsList } from "@/api/workbench/news";
import homeHeader from "@/views/companyPortal/home/components/header.vue";
import paging from "@/components/paging/index.vue";
import { parseTime } from "@/utils";
import { useRouter } from "vue-router";
import { useUserStore } from "@/store/modules/user";
import { useGlobalStore } from "@/store/modules/global";
const globalStore = useGlobalStore();
const userStore = useUserStore();
const { newsBulletinType } = storeToRefs(userStore);
const { selectOrganizeId } = storeToRefs(globalStore);
const chairman = ref();
const router = useRouter();
const organizeId = ref(selectOrganizeId.value);
watch(
  () => selectOrganizeId.value,
  (newVal: any) => {
    organizeId.value = newVal;
    getNumberSize();
  }
);
export interface shows {
  title: string;
  publishTime: string;
  top: number;
  now: number;
}
const list = ref<shows[]>([]);
const newsType = ref(101);
const changeType = (row: any) => {
  newsType.value = row.status;
  formData.page = 1;
  nextTick(() => {
    getNumberSize();
  });
};
const btnGroup = ref([
  { name: "新闻", status: 101 },
  { name: "一线", status: 102 },
  { name: "评述", status: 103 },
  { name: "公告", status: 104 }
]);
const formData: any = reactive({
  page: 1,
  total: 1
});
const getHomePageNewsList = async (size: number) => {
  let postData = {
    page: formData.page,
    size: size,
    type: newsType.value,
    organizeId: organizeId.value
  };
  let res = await homePageNewsList(postData);
  if (res.code === 20000) {
    list.value = res.data.array;
    formData.total = res.data.totalSize;
  }
};
const checkCurrentChange = (val: number) => {
  formData.page = val;
  getNumberSize();
};
const toDetail = (item: any) => {
  router.push({
    path: "/workbench/newsBulletin/newsNoticeDetail",
    query: { newsNoticeId: item.newsNoticeId, homeIndex: 1, newsBulletinType: newsBulletinType.value }
  });
};
const evenMore = () => {
  router.push({
    path: "/workbench/newsBulletin"
  });
};
const getNumberSize = () => {
  let size = Math.round((chairman.value?.clientHeight - 64) / 32);
  getHomePageNewsList(size || 15);
};
onMounted(() => {
  getNumberSize();
});
</script>

<style scoped lang="scss">
.chairman {
  width: 100%;
  height: 100%;
  background: #fff;
  border-radius: 6px;
  padding: 14px 0px 10px 0px;
  display: flex;
  flex-direction: column;
  position: relative;
  ::-webkit-scrollbar-thumb {
    cursor: pointer;
    background: #eee; /* 滚动条thumb颜色 */
  }
  ::-webkit-scrollbar {
    width: 100%;
    cursor: pointer;
    height: 5px;
  }
  .fileType {
    align-items: center;
    flex: 1;
    height: 31px;
    overflow: scroll;
    .activeGroup {
      background: #004a9a;
      border: 1px solid #004a9a;
      span {
        color: #ffffff;
        line-height: 14px;
        text-align: center;
        font-style: normal;
        font-family: PingFangSC, PingFang SC;
        font-weight: 400;
        font-size: 14px;
      }
    }

    .btn {
      max-width: 60px;
      height: 26px;
    }
    .group-btn {
      font-family: PingFangSC, PingFang SC;
      font-weight: 400;
      font-size: 14px;
      color: #333333;
      line-height: 14px;
      text-align: center;
      font-style: normal;
      &:hover {
        background: #2364c2;
        border: 1px solid #2364c2;
        span {
          font-family: PingFangSC, PingFang SC;
          font-weight: 400;
          font-size: 14px;
          color: #ffffff;
          line-height: 14px;
          text-align: center;
          font-style: normal;
        }
      }
    }
  }

  .chairmanList {
    overflow: hidden;
    flex: 1;
    & > div {
      padding: 0 20px;
      &:hover {
        background: #edf3f9;
      }
    }
  }
  .chairman-line {
    width: 100%;
    height: 27px;
    margin-bottom: 5px;
    padding-left: 2px;
    .ponits {
      width: 6px;
      height: 6px;
      background: #dcdcdc;
      border-radius: 50%;
    }
    .news-title {
      max-width: 95%;
      white-space: nowrap;
      text-overflow: ellipsis;
      overflow: hidden;
    }
    .up-icon {
      min-width: 25px;
      height: 16px;
    }
    .up {
      width: 24px;
      height: 16px;
      background: #ff5851;
      color: #fff;
      font-size: 8px;
      text-align: center;
      min-width: 24px;
      border-radius: 4px;
      padding: 2px;
    }
    .now {
      min-width: 24px;
      padding: 2px 2px;
      background: #f6bc42;
      border-radius: 3px;
      color: #fff;
      font-size: 8px;
      text-align: center;
      margin-left: 8px;
    }
    .mw70 {
      min-width: 85px;
      width: 85px;
      overflow: hidden;
      text-overflow: ellipsis;
      white-space: nowrap;
      text-align: right;
    }
  }
  .chairman-line:hover {
    cursor: pointer;
    background: #edf3f9;
    .news-title {
      color: $primary-color;
    }
  }
  .news-head:hover {
    cursor: pointer;
  }
}
:deep(.el-pagination) {
  background: #f9f9f9;
  border-radius: 12px;
  height: 24px;
  overflow: hidden;
  .btn-prev,
  .btn-next,
  .el-input__wrapper {
    background: #f9f9f9;
  }
  .el-input__wrapper,
  .el-input__wrapper.is-focus {
    padding: 0;
    border-radius: 0;
    box-shadow: none;
  }
}
:deep(.el-pagination__jump) {
  margin: 0;
  .el-pagination__goto,
  .el-pagination__classifier {
    display: none;
  }
  .el-pagination__editor.el-input {
    width: auto;
  }
}
</style>
