<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-11-13 11:48:57
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-05-23 14:42:36
 * @Description: 
 * @FilePath: \ztportal-web\src\components\configComponent\shortcut.vue
 * 
-->
<template>
  <div class="shortcut-frame dialog_content flex-box">
    <el-popover placement="top-end" :width="62" trigger="click" :visible="showOpen" :teleported="false">
      <template #reference>
        <div
          class="fast_img dialog_header flex-box flex-ver"
          @click="showOpen = !showOpen"
          :class="delayedShowOpen ? 'openImg' : ''"
        >
          <svgIcon icon-class="icon-yingyong" class="img"></svgIcon>
        </div>
      </template>
      <div
        class="shortcutFadeBox"
        :class="delayedShowOpen ? 'boxShadow' : 'boxNone'"
        v-show="showOpen"
        :style="{ height: list.length === 4 ? '300px' : '228px' }"
      >
        <transition name="shortcutFade">
          <div class="shortcut" v-show="showOpen" :style="{ height: list.length === 4 ? '300px' : '228px' }">
            <div class="content" v-for="(item, index) in list" :key="index" @click="toJump(item)">
              <img :src="item?.img" alt="" class="img" />
              <div class="color-333 font12 text">{{ item.name }}</div>
            </div>
          </div>
        </transition>
      </div>
    </el-popover>
  </div>
</template>

<script setup lang="ts">
const showOpen = ref(true); // 0819 浮窗默认打开
const delayedShowOpen = ref(false);
import { limitsOperator } from "@/utils";
import { cloneDeep } from "lodash";
let list = reactive([
  {
    name: "通讯录",
    img: "https://test-bucket.zhihanyun.com/portal/1710830243986_tongxun.png",
    url: "/workbench/addressBook",
    code: "422519"
    // code: true
  },
  {
    name: "站内信",
    img: "https://test-bucket.zhihanyun.com/portal/1710830378364_zhanneixin.png",
    url: "/workbench/email",
    code: true
  },
  {
    name: "待办",
    img: "https://test-bucket.zhihanyun.com/portal/1710830423333_daiban.png",
    url: "/workbench/agencyCenter",
    code: true
  },
  {
    name: "日程",
    img: "https://test-bucket.zhihanyun.com/portal/1710830457635_richeng.png",
    url: "/workbench/scheduleManage",
    code: true
  }
]);
import { useRouter } from "vue-router";
const router = useRouter();
// const openShrink = () => {
//   showOpen.value = !showOpen.value;
//   if (delayedShowOpen.value) {
//     delayedShowOpen.value = !delayedShowOpen.value;
//   } else {
//     setTimeout(() => {
//       delayedShowOpen.value = !delayedShowOpen.value;
//     }, 0);
//   }
// };
// const shrinkShort = () => {
//   showOpen.value = false;
// };
const toJump = (item: any) => {
  if (item.url) {
    router.push(item.url);
  }
};
onMounted(() => {
  list = limitsOperator(cloneDeep(list));
});
</script>

<style scoped lang="scss">
:deep(.el-popover.el-popper) {
  padding: 0;
  min-width: 62px;
}
.shortcut-frame {
  width: 62px;
  height: 38px;
  max-height: 352px;
  flex-direction: column;
  align-items: center;
  position: relative;
}

.shortcutFadeBox {
  height: 300px;
  max-height: 300px;
  width: 62px;
  position: relative;
  display: flex;
  overflow-y: hidden;
  align-items: flex-end;
  background: transparent;
}
.boxShadow {
  box-shadow: 0px 0px 10px 0px rgba(24, 67, 164, 0.2);
}
.boxNone {
  z-index: 0;
  box-shadow: none;
}

.shortcut {
  position: absolute;
  flex: 1;
  z-index: 2;
  width: 62px;
  max-height: 300px;
  height: 300px;
  background: #fff;
  box-shadow: var(--el-box-shadow-light);
  border-radius: 8px;
  padding: 7px 6px 7px 6px;
  overflow: hidden;

  .content {
    height: 72px;
    width: 50px;
    text-align: center;
    position: relative;
    cursor: pointer;
    padding: 5px 6px 6px 6px;

    &:hover {
      background: #f2f4f7;
      border-radius: 6px;
    }

    .img {
      width: 38px;
      height: 38px;
      vertical-align: middle;
    }

    .text {
      height: 12px;
      line-height: 12px;
      margin: 10px auto 6px;
    }

    .points {
      width: 8px;
      height: 8px;
      background: #ff3b30;
      border-radius: 50%;
      position: absolute;
      top: 7px;
      right: 0;
    }
  }
}

.occupied {
  overflow: hidden;
  width: 62px;
  height: 300px;
  // height: auto;
  z-index: -1;
}

.fast_img {
  z-index: 1;
  position: absolute;
  bottom: 0;
  cursor: pointer;
  width: 38px;
  height: 38px;
  border-radius: 50%;
  padding: 8px;
  background-color: #004a9a;
  box-shadow: 0px 0px 10px 0px rgba(0, 0, 0, 0.19);
  text-align: right;

  .img {
    width: 18px;
    height: 18px;
    color: #fff;
  }
}
.fast_img .img:hover,
.openImg .img:hover {
  transform: rotate(90deg);
  box-shadow: 0px 0px 10px 0px rgba(0, 0, 0, 0.19);
  transition: transform 0.7s;
}
.openImg {
  background-color: #fff;
  .img {
    color: #004a9a;
  }
}

.shortcutFade-enter,
.shortcutFade-leave-to {
  overflow: hidden;
}

.shortcutFade-enter {
  opacity: 0;
  transform: translateY(100%);
}

@keyframes shrink {
  0% {
    transform: translateY(0%);
  }

  25% {
    transform: translateY(25%);
  }

  50% {
    transform: translateY(50%);
  }

  75% {
    transform: translateY(75%);
  }

  100% {
    transform: translateY(100%);
    // box-shadow: 0px 0px 10px 0px rgba(24, 67, 164, 0.2);
  }
}

@keyframes reduction {
  0% {
    transform: translateY(100%);
  }

  25% {
    transform: translateY(75%);
  }

  50% {
    transform: translateY(50%);
  }

  75% {
    transform: translateY(25%);
  }

  100% {
    transform: translateY(0%);
  }
}

.shortcutFade-leave-active {
  overflow: hidden;
  animation: shrink linear 0s forwards;
}

.shortcutFade-enter-active {
  transform: translateY(100%);
  animation: reduction linear 0s;
}

.dialog_content {
  position: absolute;
  right: 10px;
  top: 50%;
  text-align: center;
}
</style>
