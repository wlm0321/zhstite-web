<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-09-13 10:02:30
 * @LastEditors: zhangdi mkdeeee@gmail.com
 * @LastEditTime: 2024-03-19 15:42:30
 * @Description: 
 * @FilePath: /ztportal-web/src/views/workbench/chairmanDynamic/index.vue
 * 
-->
<template>
  <div id="chairman-dynamic">
    <div class="flex-box flex-between">
      <div class="head-title">董事长动态</div>
      <div class="flex-box">
        <el-input
          class="search search-border"
          clearable
          style="width: 228px"
          @keyup.enter="getChairmanList"
          v-model="title"
          @clear="getChairmanList"
          placeholder="请输入关键字"
        >
          <template #prefix>
            <el-icon color="#004A9A">
              <Search />
            </el-icon>
          </template>
        </el-input>
        <el-button type="primary" @click="getChairmanList" @keyup.enter="getChairmanList">搜索</el-button>
        <div v-if="stringOperator('124489')" round class="right-button" @click="toEdit">
          <el-icon class="icon" size="16">
            <Setting />
          </el-icon>
          <span class="font14">管理后台</span>
        </div>
        <!-- <div class="edit" v-if="stringOperator('')" @click="()"><img src="@/assets/images/edit.png" /></div> -->
      </div>
    </div>
    <el-scrollbar style="height: 60px">
      <div class="year flex-box mt15">
        <div ref="allYear" class="top-year" @click="changeYear('')" :class="active === '' ? 'top-year active' : 'top-year'">
          全部
        </div>
        <div
          v-for="(item, index) in yearList"
          :key="index"
          @click="changeYear(item.value)"
          :class="active === item.value ? 'top-year active' : 'top-year'"
        >
          {{ item.value }}
        </div>
        <el-dropdown trigger="hover" @command="handleCommand">
          <span class="top-year" :class="moreYear == active ? 'active' : ''">
            {{ moreYear }}
            <el-icon class="el-icon--right">
              <arrow-down />
            </el-icon>
          </span>
          <template #dropdown>
            <el-dropdown-menu>
              <el-dropdown-item v-for="(item, index) in moreyearList" :command="item.value" :key="index">{{
                item.value
              }}</el-dropdown-item>
            </el-dropdown-menu>
          </template>
        </el-dropdown>
      </div>
    </el-scrollbar>
    <div class="content flex-box flex-direction-c" ref="content" id="chairmanContent">
      <el-watermark class="flex1" :content="config.content" :font="config.font" v-if="contentList.length > 0">
        <div v-for="(item, index) in topList" :key="index">
          <div class="dynamic-box mb8" @click="toInfo(item)">
            <div class="flex-box flex-ver-v h100">
              <div class="up">置顶</div>
              <div class="dynamic-title over-nowrap" :style="{ color: item.top === 1 ? '#004A9A' : '#333333' }">
                {{ item.title }}
              </div>
            </div>
          </div>
        </div>
        <div v-for="(item, index) in dynamicList" :key="index + 'dynamicList'">
          <div :class="item.isExtra ? 'time-header' : 'dynamic-box mb8'" @click="toInfo(item)">
            <div class="flex-box" v-if="item.isExtra">{{ item.year }}年{{ item.month }}月</div>
            <div class="flex-box flex-ver-v h100">
              <div class="date-m-d">{{ parseTime(item.publishTime, "{m}/{d}") }}</div>
              <div class="dynamic-title over-nowrap" :style="{ color: item.top === 1 ? '#004A9A' : '#333333' }">
                {{ item.title }}
              </div>
            </div>
          </div>
        </div>
      </el-watermark>
      <div v-else class="flex1 flex-box flex-ver">
        <noData></noData>
      </div>
      <el-backtop target=".content" :visibility-height="10" :bottom="10" :right="20">
        <div class="topClassText">
          <el-icon><ArrowUpBold /></el-icon>顶部
        </div>
      </el-backtop>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref } from "vue";
import { cloneDeep } from "lodash";
import { useRouter, useRoute } from "vue-router";
const route = useRoute();
const routePath = ref();
routePath.value = route.path.split("/");
import { parseTime, stringOperator } from "@/utils";
import { Search, ArrowDown } from "@element-plus/icons-vue";
import { chairmanList, chairmanYear } from "@/api/chairman";
import noData from "@/components/noData/index.vue";
import { useUserStore } from "@/store/modules/user";
const userStore = useUserStore();
const { userInfo } = storeToRefs(userStore);
const router = useRouter();
const title = ref("");
let active = ref("");
const yearList = ref();
const moreyearList = ref();
const moreYear = ref("更多");
const changeYear = (year: string) => {
  active.value = year;
  moreYear.value = "更多";
  getChairmanList();
};
const handleCommand = (row: any) => {
  active.value = row;
  moreYear.value = row;
  getChairmanList();
};
const config = reactive({
  content: `${userInfo.value.name} 中天控股`,
  font: {
    fontSize: 16,
    color: "rgba(51, 51, 51, 0.08)",
    fontFamily: "Vedana"
  }
});
interface dynamicListType {
  trendsOfChairmanId: Number;
  publishTime: string;
  top: Number;
  title: string;
  isExtra: any;
  year: any;
  month: any;
}

const dynamicList = ref<dynamicListType[]>([]);
const contentList = ref<dynamicListType[]>([]);
const topList = ref<dynamicListType[]>([]);
const toInfo = (item: any) => {
  if (!item.isExtra) {
    router.push({
      path: `/${routePath.value[1]}/chairmanDynamic/dynamicInfo`,
      query: { trendsOfChairmanId: item.trendsOfChairmanId, isHome: 1 }
    });
  }
};
const toEdit = () => {
  router.push({ path: `/${routePath.value[1]}/chairmanDynamic/dynamicEdit` });
};
// 获取董事长动态列表
const getChairmanList = async () => {
  handleScroll();
  let postData = {
    title: title.value,
    year: active.value
  };
  let res = await chairmanList(postData);
  contentList.value = res.data.array;
  let cloneList = cloneDeep(res.data.array.filter((item: any) => item.top === 0));
  topList.value = res.data.array.filter((item: any) => item.top === 1);
  let addDynamicList: any = [];
  let currentYearMonth: any = null;

  cloneList.forEach((item: any) => {
    const yearMonth = parseTime(item.publishTime, `{y}-{m}`);
    const year = parseTime(item.publishTime, `{y}`);
    const month = parseTime(item.publishTime, `{m}`);

    if (yearMonth !== currentYearMonth) {
      addDynamicList.push({
        year,
        month,
        isExtra: true
      });
      currentYearMonth = yearMonth;
    }

    addDynamicList.push({
      yearMonth,
      isTeam: true,
      ...item
    });
  });
  dynamicList.value = addDynamicList;
};
const handleScroll = () => {
  let parents: any = document.getElementById("chairmanContent");
  nextTick(() => {
    parents?.scrollTo({
      top: 0,
      behavior: "smooth" // 可选，使滚动平滑});
    });
  });
};
// 获取董事长动态年份
const getChairmanYear = () => {
  chairmanYear().then((res: any) => {
    yearList.value = res.data.array.slice(0, 4);
    moreyearList.value = res.data.array.slice(4);
  });
};
import { onMounted } from "vue";
const content = ref();
onMounted(() => {
  getChairmanYear();
  getChairmanList();
});
</script>

<style scoped lang="scss">
#chairman-dynamic {
  width: 100%;
  height: 100%;
  background: #fff;
  padding: 20px;
  border-radius: 6px;
  overflow: hidden;
  display: flex;
  flex-direction: column;
  .head-title {
    margin-top: 2px;
    height: 22px;
    font-size: 16px;
    font-family: PingFangSC-Semibold, PingFang SC;
    font-weight: 600;
    color: #333333;
    line-height: 22px;
  }
  .search {
    float: right;
    margin-right: 8px;
  }
  .right-button {
    width: 95px;
    height: 30px;
    border-radius: 15px;
    border: 1px solid $primary-color;
    text-align: center;
    line-height: 26px;
    cursor: pointer;
    color: $primary-color;
    margin-left: 20px;
    .icon {
      vertical-align: middle;
      margin-right: 4px;
    }
  }
  .edit {
    width: 32px;
    height: 32px;
    border: #e5edff 2px solid;
    border-radius: 2px;
    display: flex;
    justify-content: center; /* 水平居中 */
    align-items: center; /* 垂直居中 */
    img {
      cursor: pointer;
      width: 18px;
      height: 19px;
    }
  }
  .edit:hover {
    background: #edf3f9;
  }
  .year {
    width: 100%;
    margin-bottom: 15px;

    .top-year {
      flex-shrink: 0;
      display: flex;
      align-items: center;
      justify-content: center;
      margin-right: 8px;
      width: 74px;
      height: 30px;
      border-radius: 4px;
      border: 1px solid $primary-color;
      font-size: 14px;
      font-family: PingFangSC-Regular, PingFang SC;
      font-weight: 400;
      color: $primary-color;
      line-height: 14px;
      cursor: pointer;
      &:hover {
        background: $primary-color;
        color: #ffffff;
      }
    }
    .top-year:last-child {
      margin-right: 0px;
    }

    .active {
      background: $primary-color;
      color: #ffffff;
    }
  }
  .scrollBar {
    height: 100%;
  }

  .content {
    width: 100%;
    flex: 1;
    overflow: hidden;
    overflow-y: auto;
    .pdt10 {
      padding-top: 10px;
    }
    .up {
      width: 32px;
      background: #ff5851;
      color: #fff;
      font-size: 12px;
      text-align: center;
      border-radius: 4px;
      min-width: 32px;
      padding: 2px;
      margin-right: 10px;
    }

    .dynamic-box {
      cursor: pointer;
      position: relative;
      padding: 8px 14px;
      height: 50px;
      background: #fbfbfb;
      border-radius: 4px;
      &:hover {
        background: #edf3f9;
      }
      .date-m-d {
        font-size: 14px;
        font-family: PingFangSC, PingFang SC;
        font-weight: 500;
        color: #333333;
        margin-right: 10px;
      }
      .dynamic-title {
        font-size: 14px;
        font-family: PingFangSC-Medium, PingFang SC;
        font-weight: 500;
        color: $primary-color;
      }
    }
    .time-header {
      height: 16px;
      font-size: 16px;
      font-family: PingFangSC, PingFang SC;
      font-weight: 500;
      color: #333333;
      line-height: 16px;
      margin: 20px 0 20px 0;
      text-align: left;
      .ml {
        position: relative;
        right: 7px;
      }
    }
  }
}
.scrollBar {
  overflow: hidden;
  height: 100%;
}
.h100 {
  height: 100%;
}
</style>
