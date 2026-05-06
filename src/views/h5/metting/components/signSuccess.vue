<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2024-07-15 16:38:55
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-07-31 15:06:54
 * @Description: 
 * @FilePath: \ztportal-web\src\views\h5\metting\components\signSuccess.vue
 * 
-->
<template>
  <div class="successDialog">
    <van-dialog
      v-model:show="signSuccessShow"
      title=""
      :show-cancel-button="false"
      :show-confirm-button="false"
      className="signPopup"
    >
      <div class="sign">
        <img src="https://test-bucket.zhihanyun.com/portal/1720769330997_signSuccess.png" class="signSuccess" />
        <div class="flex-box signStaff">
          <div class="text">签到成功</div>
          <div class="time">{{ parseTime(time, "{y}-{m}-{d} {h}:{i}") }}</div>
        </div>
      </div>
    </van-dialog>
  </div>
</template>

<script setup lang="ts">
import { ref } from "vue";
import { useRoute } from "vue-router";
import { parseTime } from "@/utils";
const route = useRoute();
const signSuccessShow = ref(true);
const time: any = ref("");
const signInfo = async () => {
  time.value = route.query.time;
};
onMounted(() => {
  signInfo();
});
defineExpose({ signSuccessShow });
</script>

<style scoped lang="scss">
.sign {
  width: 100%;
  height: 619px;
  position: relative;
  .signSuccess {
    position: absolute;
    width: 100%;
    height: 100%;
    top: 0;
    left: 0;
    z-index: -1;
  }
  .signStaff {
    align-items: center;
    justify-content: center;
    flex-direction: column;
    .text {
      font-size: 38px;
      padding-top: 339px;
      color: #333333;
      font-weight: 600;
    }
    .time {
      font-weight: 400;
      font-size: 32px;
      color: #333333;
      margin-top: 30px;
    }
  }
}
</style>
<style>
.signPopup {
  background: transparent;
}
</style>
