<template>
  <div class="h5-download flex-box flex-direction-c" @touchmove="handleTouch">
    <van-image src="https://test-bucket.zhihanyun.com/portal/1700899061471_download.png" class="downloadBk" />
    <div class="download_content flex-box flex-direction-c">
      <van-image src="https://test-bucket.zhihanyun.com/portal/downloadLogo.png" class="downloadLogo" fit="contain" />
      <div class="download_text">中天控股App</div>
      <div class="download_hint flex-box flex-ver">
        <van-image src="https://test-bucket.zhihanyun.com/portal/download_iconLeft.png" class="download_iconLeft" />
        <div class="download_hintText">手机客户端下载</div>
        <van-image src="https://test-bucket.zhihanyun.com/portal/download_iconRight.png" class="download_iconRight" />
      </div>
    </div>
    <van-button type="primary" class="download_btn flx-center" @touchstart.prevent="download">立即下载</van-button>
    <div class="download_official flx-center mt30">真心缔造美好家园</div>
    <!-- <div class="download_btn flx-center" @touchstart="download($event)">立即下载</div> -->

    <div v-if="isWX" class="isWX">
      <van-image src="https://test-bucket.zhihanyun.com/portal/download_help.png" class="download_help" />
    </div>
  </div>
</template>

<script setup lang="ts">
import { isIosOrAndroid, isWeixin } from "@/utils/is";
import { version } from "@/api/H5/download";
const isWX = ref(false);
const ifWXin = () => {
  isWX.value = isWeixin();
};
const handleTouch = (e: any) => {
  e._isScroller = true;
};
const download = async () => {
  let ifIosOrAndroid = isIosOrAndroid();
  let postData: any;
  if (ifIosOrAndroid === "ios") {
    postData = {
      appType: 101,
      clientType: 101
    };
  } else {
    postData = {
      appType: 101,
      clientType: 102
    };
  }
  let res = await version(postData);
  if (res.code === 20000) {
    if (ifIosOrAndroid === "ios") {
      window.location.href = res.data.downloadUrl;
    } else {
      window.open(res.data.downloadUrl, "_blank");
    }
  }
};
onMounted(() => {
  ifWXin();
});
</script>

<style scoped lang="scss">
.h5-download {
  align-items: center;
  height: 100vh;
  width: 100%;
  overflow: hidden;
  text-align: center;
  position: relative;
  .downloadBk {
    position: absolute;
    top: 0;
    left: 0;
    width: 100%;
    height: 100vh;
    z-index: 1;
    pointer-events: none;
  }
  .isWX {
    z-index: 100;
    position: absolute;
    right: 0;
    top: 0;

    .download_help {
      width: 301px;
      height: 120px;
    }
  }

  .download_content {
    margin-top: 250px;
    align-items: center;
    z-index: 100;
    .downloadLogo {
      border-radius: 46px;
      width: 200px;
      height: 200px;
      pointer-events: none;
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
    color: #6d99fa;
    letter-spacing: 45px;
    // margin-bottom: 119px;
    font-size: 28px;
    font-weight: 400;
    margin-left: 45px;
    z-index: 100;
  }

  .download_btn {
    cursor: pointer;
    -webkit-tap-highlight-color: transparent; //防止cursor加了部分IOS出现背景
    z-index: 1000;
    width: 590px;
    margin-top: 100px;
    margin-bottom: 119px;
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
