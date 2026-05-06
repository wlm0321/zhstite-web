<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2024-05-10 10:53:22
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-07-01 14:52:12
 * @Description: 
 * @FilePath: \ztportal-web\src\components\wordPreview\index.vue
 * 
-->
<template>
  <div class="docPreview">
    <el-watermark style="flex: 1" :content="config.content" :font="config.font">
      <div class="docxRef" ref="docxRef"></div>
    </el-watermark>
  </div>
</template>

<script setup lang="ts">
import { onMounted } from "vue";
import { renderAsync } from "docx-preview";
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
const props = withDefaults(defineProps<{ url: string; height: string; width: string }>(), {
  url: "",
  height: "100%",
  width: "100%"
});
const docxRef = ref();
const fn = async () => {
  nextTick(() => {
    fetch(props.url)
      .then(response => {
        let docData = response.blob(); //将文件转换成bolb形式 //选择要渲染的元素
        let childRef: any = document.getElementsByClassName("docxRef"); //用docx-preview渲染
        renderAsync(docData, childRef[0]).then((res: any) => {
          console.log("res---->", res);
        });
      })
      .catch(error => {
        console.log(error);
      });
  });
  // nextTick(() => {
  //   fetch("https://test-bucket.zhihanyun.com/portal/模板的副本3.doc")
  //     .then(response => {
  //       let docData = response.blob(); //将文件转换成bolb形式 //选择要渲染的元素
  //       let childRef = document.getElementsByClassName("docxRef"); //用docx-preview渲染
  //       renderAsync(docData, childRef[0]).then(res => {
  //         console.log("res--->", res);
  //       });
  //     })
  //     .catch(error => {
  //       console.log(error);
  //     });
  // });
};
onMounted(() => {
  fn();
});
</script>

<style lang="scss" scope>
.docPreview {
  height: 100%;
  width: 50%;
  .docxRef {
    position: relative;
    .docx-wrapper {
      background: none;
      padding: 0;
    }
    .docx-wrapper > section.docx {
      box-shadow: none;
    }
    .docx-wrapper > section.docx {
      margin: 0;
    }
  }
}
</style>
