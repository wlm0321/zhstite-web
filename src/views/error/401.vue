<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2024-09-10 11:29:57
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-09-23 15:55:18
 * @Description: 
 * @FilePath: \ztportal-web\src\views\error\401.vue
 * 
-->
<template>
  <div class="errPage-container">
    <el-button type="primary" icon="arrow-left" @click="back"> 返回 </el-button>
    <el-row>
      <el-col :span="24">
        <h1 class="text-jumbo text-ginormous">401错误!</h1>
        <h2>您没有访问权限！</h2>
        <h6>对不起，您没有访问权限，请不要进行非法操作！您可以返回主页面</h6>
        <ul class="list-unstyled">
          <li class="link-type">
            <el-button type="primary" @click="router.push(HOME_URL)">返回首页</el-button>
          </li>
        </ul>
      </el-col>
      <!-- <el-col :span="12">
        <img class="img" :src="errGif" width="313" height="428" alt="Girl has dropped her ice cream." />
      </el-col> -->
    </el-row>
  </div>
</template>

<script lang="ts" setup name="401">
// import errImage from "@/assets/401_images/401.gif";
import { HOME_URL } from "@/config";
const router = useRouter();
let { proxy } = getCurrentInstance() as any;

// const errGif = ref("https://test-bucket.zhihanyun.com/portal/1701227635678_401.gif" + "?" + +new Date());

function back() {
  if (proxy.$route.query.noGoBack) {
    proxy.$router.push({ path: "/" });
  } else {
    proxy.$router.go(-1);
  }
}
</script>

<style lang="scss" scoped>
.errPage-container {
  width: 800px;
  max-width: 100%;
  margin: 100px auto;
  // .pan-back-btn {
  //   color: #ffffff;
  //   background: #008489;
  //   border: none !important;
  // }
  .pan-gif {
    display: block;
    margin: 0 auto;
  }
  .pan-img {
    display: block;
    width: 100%;
    margin: 0 auto;
  }
  .text-jumbo {
    font-size: 60px;
    font-weight: 700;
    color: #484848;
  }
  .list-unstyled {
    font-size: 14px;
    li {
      padding-bottom: 5px;
    }
    a {
      color: #008489;
      text-decoration: none;
      &:hover {
        text-decoration: underline;
      }
    }
  }
  .img {
    background: #000;
  }
}
</style>
