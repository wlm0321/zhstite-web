<template>
  <div class="versionInfo flex-box flex-direction-c">
    <div class="file_header flex-box flex-between flex-ver-v">
      <div class="breadcrumb-box">
        <breadcrumb class="flex-box" :breadcrumbList="breadcrumbList" :breadcrumbTitle="breadcrumbTitle" @tab-back="tabBack">
        </breadcrumb>
      </div>
    </div>
    <div class="detail flex-box flex1 flex-direction-c">
      <div class="title">{{ info?.title }}</div>
      <div style="word-break: break-all user-select; text-align: justify" v-html="info.content"></div>
    </div>
  </div>
</template>

<script setup lang="ts">
//引入相关样式
import "@vue-office/docx/lib/index.css";
import "@vue-office/excel/lib/index.css";
import { ref } from "vue";
import router from "@/router";
import { versionUpdateInfo } from "@/api/update/index";
import { onMounted } from "vue";
const route = useRoute();
const routePath = ref();
routePath.value = route.path.split("/");

const breadcrumbTitle = ref("");
const breadcrumbList: any = ref([]);
const tabBack = () => {
  router.push(breadcrumbList.value[0].path);
};

let info = ref({
  introduction: "",
  title: "",
  content: "",
  publishTime: "",
  file: [{ name: "" }]
});
// const homeIndex = ref();
// homeIndex.value = fileNoticeId.query.homeIndex;
const getInfo = async () => {
  let params = {
    versionUpdateId: route.query.versionUpdateId
  };
  const res = await versionUpdateInfo(params);
  info.value = res.data;
  breadcrumbList.value = reactive([
    { name: "版本更新", path: `/${routePath.value[1]}/versionUpdate` },
    { name: "更新详情", path: "" }
    // { name: info.value.title, path: "" }
  ]);
};

onMounted(() => {
  getInfo();
});
</script>

<style scoped lang="scss">
* {
  user-select: none;
}
.versionInfo {
  width: 100%;
  background: #fff;
  height: 100%;
  padding: 20px;
  border-radius: 6px;
  .file_header {
    width: 100%;
    .breadcrumb-box {
      width: 80%;
      overflow: hidden;
      text-overflow: ellipsis;
      white-space: nowrap;
    }
    :deep(.el-breadcrumb) {
      display: flex !important;
    }
    :deep(.breadcrumb) {
      flex-wrap: nowrap;
      padding: 4px 0;
      .el-breadcrumb__item {
        width: auto;
      }
    }
  }
  .icon-back {
    width: 26px;
    height: 26px;
    background: #ffffff;
    border-radius: 4px;
    border: 1px solid #e9e9e9;
  }
  .icon-back:hover {
    background: #f2f2f2;
  }
  .icon-back:active {
    background: #f2f2f2;
  }

  .detail {
    overflow-y: auto;
    padding: 20px;
    flex: 1;
  }
  .tc {
    margin-left: 118px;
  }
  .red {
    color: #ee5d55 !important;
  }

  .title {
    width: 100%;
    text-align: center;
    font-size: 24px;
    font-family: PingFangSC-Medium, PingFang SC;
    font-weight: 500;
    color: #333333;
    line-height: 34px;
    user-select: none;
  }
  .user-select {
    user-select: none;
  }
  .content {
    width: 1151px;
    font-size: 14px;
    font-family: PingFangSC-Medium, PingFang SC;
    font-weight: 500;
    color: #333333;
    line-height: 22px;
    margin-left: 29px;
    user-select: none;
  }

  .name {
    width: 100%;
    font-size: 14px;
    font-family: PingFangSC-Medium, PingFang SC;
    font-weight: 500;
    color: #333333;
    text-align: right;
    margin-top: 30px;
  }
  .annex {
    font-size: 14px;
    font-family: PingFangSC-Medium, PingFang SC;
    font-weight: 500;
    margin-top: 30px;
    color: #333333;
    cursor: pointer;
    .color {
      color: #2e65df;
    }
    img {
      width: 26px;
      height: 26px;
      margin-right: 14px;
    }
  }
  .downloadDialog {
    position: relative;
    .packDownload {
      position: absolute;
      top: 8px;
      left: 100px;
    }
  }
}
</style>
