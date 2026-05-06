<template>
  <div id="news-notice">
    <div class="flex-box flex-between">
      <!--  -->
      <div class="flex-box">
        <el-select v-model="valueOption" class="m-2" placeholder="Select">
          <el-option v-for="item in options" :key="item.value" :label="item.label" :value="item.value" />
        </el-select>
        <el-date-picker class="ml10" v-model="dataPicker" type="date" placeholder="请选择时间" />
        <el-input class="ml10" v-model="titleInput" @keyup.enter="search()" placeholder="请输入标题"></el-input>
        <el-button class="ml10" type="primary" @click="search()">查询</el-button>
        <el-button class="ml10" @click="reset()">重置</el-button>
      </div>
      <div>
        <el-button class="tabs-right" @click="toManage()">管理后台</el-button>
      </div>
      <!--  -->
    </div>
    <div v-if="list?.length">
      <div
        class="news-line"
        v-for="(item, index) in list"
        :key="index + new Date().getTime()"
        @click="toDetail(item.newsNoticeId)"
      >
        <div class="flex-box flex-ver-v mb10">
          <div v-if="item.top === 1" class="up">置顶</div>
          <div class="title">{{ item.title }}</div>
        </div>
        <div class="color-666 font12 mle">{{ item.content }}</div>
        <div class="flex-box flex-ver-v mt10">
          <div class="color-999 font12 mr10">{{ parseTime(item.createTime, "{y}-{m}-{d}") }}</div>
          <div class="tags">{{ item.NewsNoticeTypeIntro }}</div>
        </div>
      </div>
    </div>
  </div>
  <!-- 管理后台 -->
  <!-- <manage-backend></manage-backend> -->
</template>

<script setup lang="ts">
import { ref } from "vue";
import { parseTime } from "@/utils";
// import manageBackend from "./manageBackend.vue";
import { useRouter } from "vue-router";
import { homePageNewsList } from "@/api/workbench/news";
const router = useRouter();

const valueOption = ref("全部");
const options = [
  {
    value: "1",
    label: "全部"
  },
  {
    value: "2",
    label: "1"
  }
];
const list: any = ref();
const getList = async (val: any) => {
  console.log("getList");
  let postData = {
    type: val
  };
  let res = await homePageNewsList(postData);
  if (res.code === 20000) {
    list.value = res.data.array;
    console.log(list.value);
  }
};

// 标题输入框
const titleInput = ref("");
const dataPicker = ref("");
// 查询
const search = () => {
  let time;
  if (dataPicker.value) {
    time = Date.parse(dataPicker.value);
  } else {
    time = "";
  }
  let val = {
    title: titleInput.value,
    time: time,
    type: type.value.type
  };
  // console.log(type.value.type, val);
  getList(val);
};
// 重置
const reset = () => {
  titleInput.value = "";
  dataPicker.value = "";
  let val = {
    title: "",
    time: "",
    type: type.value
  };
  getList(val);
};
// 管理后台
const toManage = () => {
  router.push("/workbench/newsBulletin/manageBackend");
};

// 默认新闻中心
let type = ref();
// 接收type并调接口

// const getNewList = async (val: any) => {
//   console.log(val, "getNewList");
//   let res = await homePageNewsList(val);
//   if (res.code === 20000) {
//     list.value = res.data.array;
//   }
// };
// const filterList = computed(() => {
//   // return Object.values(list.value).filter((item: any) => item.type === 101);
//   return Object.values(list.value);
// });
// console.log(filterList);

// 置顶的动态
// const upNewList = list.filter(item => item.up === 1);
// upNewList.forEach(item => {
//   const index = list.indexOf(item);
//   list.splice(index, 1);
// });
// 前置置顶动态
// const list = [...upNewList, ...list];

// 点击进入详情
const toDetail = (item: any) => {
  router.push({ path: "/workbench/newsBulletin/newsNoticeDetail", query: { newsNoticeId: item } });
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
  padding: 20px;

  .top-title {
    width: 80px;
    height: 26px;
    line-height: 26px;
    border-radius: 15px;
    border: 1px solid #e9e9e9;
    color: #333;
    font-size: 12px;
    margin-right: 10px;
    text-align: center;
    cursor: pointer;
    margin-bottom: 20px;
  }

  .active {
    background: #e5edff;
    color: $primary-color;
  }

  .news-line {
    cursor: pointer;
    width: 100%;
    height: 105px;
    // border: 1px solid #f0f0f0;
    padding-top: 15px;
    border-bottom: 1px solid #f0f0f0;

    .up {
      width: 28px;
      height: 20px;
      background: #ff3b30;
      color: #fff;
      font-size: 12px;
      padding: 2px;
      margin-right: 10px;
    }

    .title {
      font-size: 14px;
      font-family: PingFangSC-Medium, PingFang SC;
      font-weight: 500;
      color: $primary-color;
      line-height: 14px;
    }

    .tags {
      background: #e5edff;
      color: $primary-color;
      padding: 3px;
      font-size: 12px;
      border-radius: 4px;
    }
  }
}
</style>
