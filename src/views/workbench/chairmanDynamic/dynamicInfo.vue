<!--
 * @Author: zhangdi mkdeeee@gmail.com
 * @Date: 2023-09-14 15:45:09
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-04-12 18:17:10
 * @FilePath: \ztportal-web\src\views\workbench\chairmanDynamic\dynamicInfo.vue
 * @Description: 这是默认设置,请设置`customMade`, 打开koroFileHeader查看配置 进行设置: https://github.com/OBKoro1/koro1FileHeader/wiki/%E9%85%8D%E7%BD%AE
-->
<template>
  <div class="dynamic-detail flex-box flex-direction-c">
    <!-- <div class="flex-box flex-ver-v pointer" @click="toBack">
      <img src="@/assets/workbench/back.png" alt="" class="back" />
      <div class="color-333 font16">返回</div>
    </div> -->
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
    <el-watermark class="flex-box flex1" style="overflow-y: auto" :content="config?.content" :font="config.font">
      <div class="detail flex-box flex1 flex-direction-c">
        <div class="title">{{ info?.title }}</div>
        <div style="word-break: break-all; text-align: justify" v-html="info.content"></div>
        <div class="name">
          <div>中天控股集团有限公司</div>
          <div>{{ parseTime(info.publishTime, "{y}.{m}.{d}") }}</div>
        </div>
      </div>
    </el-watermark>
  </div>
</template>

<script setup lang="ts">
import { ref } from "vue";
import router from "@/router";
import { useRoute } from "vue-router";
import ClipboardJS from "clipboard";
const { proxy } = getCurrentInstance() as any;
const $ElMessage = proxy.$ElMessage;

const route = useRoute();
const routePath = ref();
routePath.value = route.path.split("/");
import { chairmanInfo, chairmanInfoHome } from "@/api/chairman";
import { parseTime } from "@/utils";
import { useUserStore } from "@/store/modules/user";
const userStore = useUserStore();
const { userInfo } = storeToRefs(userStore);
interface dynamicInfoType {
  title?: string;
  content?: string;
  publishTime: string;
}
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
let info: any = ref<dynamicInfoType>({ publishTime: "" });
const trendsOfChairman = useRoute();
const trendsOfChairmanId = ref();
const isHome = ref();
const homeIndex = ref();
trendsOfChairmanId.value = trendsOfChairman.query.trendsOfChairmanId;
isHome.value = trendsOfChairman.query.isHome;
homeIndex.value = trendsOfChairman.query.homeIndex;
const getChairmanInfo = async () => {
  if (isHome.value) {
    const res = await chairmanInfoHome({ trendsOfChairmanId: trendsOfChairmanId.value });
    info.value = res.data;
  } else {
    const res = await chairmanInfo({ trendsOfChairmanId: trendsOfChairmanId.value });
    info.value = res.data;
  }
};
const toBack = () => {
  if (Number(isHome.value) === 1) {
    if (Number(homeIndex.value) === 1) {
      // router.push(`/${full[1]}/chairmanDynamic`);
      router.push(`/${routePath.value[1]}`);
    } else {
      // router.push(`/${full[1]}/chairmanDynamic/dynamicEdit`);
      router.push(`/${routePath.value[1]}/chairmanDynamic`);
    }
  } else {
    router.push(`/${routePath.value[1]}/chairmanDynamic`);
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

import { onMounted } from "vue";
onMounted(() => {
  getChairmanInfo();
});
</script>

<style scoped lang="scss">
.dynamic-detail {
  -moz-user-select: none; /* Firefox */
  -webkit-user-select: none; /* WebKit内核 */
  -ms-user-select: none; /* IE10及以后 */
  -khtml-user-select: none; /* 早期浏览器 */
  -o-user-select: none; /* Opera */
  user-select: none; /* CSS3属性 */
  width: 100%;
  height: 100%;
  background: #fff;
  padding: 20px;
  border-radius: 6px;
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
  .detail {
    overflow-y: auto;
    padding: 20px;
  }
  .title {
    width: 826px;
    text-align: center;
    margin: 0 auto;
    font-size: 24px;
    font-family: PingFangSC-Medium, PingFang SC;
    font-weight: 500;
    color: #333333;
    line-height: 34px;
  }
  .name {
    width: 100%;
    font-size: 14px;
    font-family: PingFangSC-Medium, PingFang SC;
    font-weight: 500;
    color: #333333;
    line-height: 24px;
    text-align: right;
  }
}
</style>
