<template>
  <div class="h5-download flex-box flex-direction-c">
    <div class="download_content flex-box flex-direction-c">
      <van-image src="https://test-bucket.zhihanyun.com/portal/downloadLogo.png" class="downloadLogo" />

      <div class="download_text">中天控股App</div>
      <div class="download_hint flex-box flex-ver">
        <div class="download_hintText">手机客户端下载</div>
      </div>
    </div>
    <div class="download_official flx-center">真心缔造美好家园</div>
    <div class="download_btn flx-center" @click="download">立即下载</div>
  </div>
</template>

<script setup lang="ts">
// import { isIosOrAndroid } from "@/utils/is";
// import { version } from "@/api/H5/download";
// const ifWXin = () => {
//   isWX.value = isWeixin();
// };
const download = async () => {
  // let ifIosOrAndroid = isIosOrAndroid();
  // let postData: any;
  // if (ifIosOrAndroid === "ios") {
  //   postData = {
  //     appType: 101,
  //     clientType: 101
  //   };
  // } else {
  //   postData = {
  //     appType: 101,
  //     clientType: 101
  //   };
  // }
  // let res = await version(postData);
  // if (res.code === 20000) {
  //   window.open(res.data.downloadUrl);
  // }
};
onMounted(() => {
  // ifWXin();
});
</script>

<style scoped lang="scss">
.h5-download {
  align-items: center;
  height: 100vh;
  //   background: url("https://test-bucket.zhihanyun.com/portal/1700899061471_download.png") no-repeat;
  //   background-size: cover;
  overflow: hidden;
  text-align: center;
  position: relative;

  .isWX {
    position: absolute;
    right: 0;
    top: 0;

    .download_help {
      width: 301px;
      height: 120px;
    }
  }

  .download_content {
    margin-top: 353px;
    align-items: center;

    .downloadLogo {
      border-radius: 46px;
      width: 200px;
      height: 200px;
      box-shadow: 0px 7px 30px 0px rgba(16, 63, 168, 0.22);
    }

    .download_text {
      margin-top: 50px;
      height: 46px;
      font-size: 54px;
      font-family: PingFangSC, PingFang SC;
      font-weight: 500;
      color: #000000;
      line-height: 46px;
    }

    .download_hint {
      margin-top: 50px;

      .download_iconLeft,
      .download_iconRight {
        width: 14px;
        height: 14px;
      }

      .download_hintText {
        margin: 0 27px;
        height: 48px;
        font-size: 34px;
        font-family: PingFangSC, PingFang SC;
        font-weight: 400;
        color: #000000;
        line-height: 48px;
      }
    }
  }

  .download_official {
    width: 100%;
    margin-top: 358px;
    color: #6d99fa;
    letter-spacing: 45px;
    margin-bottom: 119px;
    font-size: 28px;
    font-weight: 400;
    margin-left: 45px;
  }

  .download_btn {
    width: 590px;
    height: 106px;
    background: #2e65df;
    border-radius: 100px;
    font-size: 36px;
    font-family: PingFangSC, PingFang SC;
    font-weight: 500;
    color: #ffffff;
  }
}
</style>
