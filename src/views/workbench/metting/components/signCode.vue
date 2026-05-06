<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2024-07-05 16:24:16
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-07-09 10:14:42
 * @Description: 
 * @FilePath: \ztportal-web\src\views\workbench\metting\components\signCode.vue
 * 
-->
<template>
  <dialogCom v-bind="signCodeDialogProps" ref="signCodeDialogRef" customClass="signInDialog" title="签到码">
    <div class="signCode flex-box">
      <img :src="props.codeUrl" alt="" class="img mb10" />
      <div ref="poster" class="trans_box" :style="{ width: imgSize + 'px', height: imgSize + 'px' }">
        <img :src="props.codeUrl" alt="" :style="{ width: imgSize + 'px', height: imgSize + 'px' }" />
      </div>
      <t-table
        class="signCode_table"
        ref="signCodeTableRef"
        :stripe="true"
        :isShowPagination="false"
        :table="postState.table"
        :columns="postState.table.columns"
        row-key="print"
      >
        <template #download="{ scope }">
          <svgIcon icon-class="icon-xiazai" class="xiazai" @click="downLoad(scope.row)"></svgIcon>
        </template>
      </t-table>
    </div>
  </dialogCom>
  <div></div>
</template>

<script setup lang="ts">
import { reactive, ref } from "vue";
import dialogCom from "@/components/dialog/index.vue";
import html2canvas from "html2canvas";
import { downloadRes } from "@/utils";
const signCodeDialogProps = { footer: false, width: "500px" };
const props = defineProps({
  codeUrl: {
    // 原始图片路径
    type: String,
    default: () => {
      return "";
    }
  }
});
// 列表数据
const postState = reactive({
  table: {
    data: [
      { print: "15cm*15cm", screen: "430px*430px", size: 430 },
      { print: "30cm*30cm", screen: "860px*860px", size: 860 },
      { print: "50cm*50cm", screen: "1280px*1280px", size: 1280 }
    ],
    // 表头数据
    columns: [
      { prop: "print", label: "打印尺寸" },
      { prop: "screen", label: "屏幕尺寸" },
      { prop: "download", label: "下载", width: 120, slotName: "download" }
    ]
  }
});
const signCodeDialogRef = ref();
const signCodeTableRef = ref();
const posterimg = ref();
const imgSize = ref(0);
// 绑定内容生成图片
const poster = ref();
const downloadFun = (size: number) => {
  // 海报图默认是  2倍尺寸
  html2canvas(poster.value, {
    backgroundColor: "#f5f5f5", //海报的背景颜色
    useCORS: true, // 允许跨域
    width: size, //生成海报的w  默认是px
    height: size //生成海报的h 默认是px
  }).then((res: any) => {
    // res其实就是我们所讲的res 的意思 返回报文的意思
    let baseImg = res.toDataURL("image/png");
    posterimg.value = baseImg;
    downloadRes(baseImg, `${size}*${size}.png`);
  });
};

const openDialog = () => {
  signCodeDialogRef.value?.openDialog();
};
const downLoad = async (row: any) => {
  imgSize.value = row.size;
  nextTick(() => {
    downloadFun(row.size);
  });
};
defineExpose({ openDialog });
</script>

<style scoped lang="scss">
.signCode {
  width: 100%;
  overflow: hidden;
  position: relative;
  flex-direction: column;
  align-items: center;
  background: #fff;
  :deep(.signCode_table) {
    width: 100%;
  }
  .trans_box {
    z-index: -1;
    position: absolute;
  }
  .img {
    width: 300px;
    height: 300px;
  }
  .xiazai {
    cursor: pointer;
    color: $primary-color;
  }
}
</style>
