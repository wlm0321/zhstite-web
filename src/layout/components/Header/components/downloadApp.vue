<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2024-04-25 09:15:30
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-04-25 14:12:46
 * @Description: 
 * @FilePath: \ztportal-web\src\layout\components\Header\components\downloadApp.vue
 * 
-->
<template>
  <div class="downloadApp mr24">
    <el-dropdown :teleported="false">
      <svgIcon icon-class="icon-a-bianzu20" class="icon fff"></svgIcon>
      <template #dropdown>
        <el-dropdown-menu>
          <div class="popoverDownload flx-align-center flex-direction-c">
            <qrcode-vue :value="codeValue" size:140 class="password_img"></qrcode-vue>
            <div class="text mt13">扫描二维码下载<span style="color: #3270b3">中天控股手机端</span></div>
          </div>
        </el-dropdown-menu>
      </template>
    </el-dropdown>
  </div>
</template>

<script setup lang="ts">
import QrcodeVue from "qrcode.vue";
const codeValue = ref("");
onMounted(() => {
  if (window.location.href.split("#")) {
    let herf = window.location.href.split("#")[0];
    let jointHerf = herf + "#/h5/download";
    codeValue.value = jointHerf;
  }
});
</script>

<style scoped lang="scss">
:deep(.svg-icon:focus) {
  outline: none;
}
:deep(.el-dropdown-menu) {
  padding: 10px;
}
.password_img {
  width: 100px !important;
  height: 100px !important;
}
.downloadApp {
  width: 26px;
  height: 26px;
  cursor: pointer;

  .icon {
    width: 100%;
    height: 26px;
  }
  .fff {
    color: #fff;
  }
  :deep(.popoverDownload) {
    // padding: 12px !important;
    border-radius: 6px;
  }
  .text {
    font-size: 14px;
  }
}
</style>
