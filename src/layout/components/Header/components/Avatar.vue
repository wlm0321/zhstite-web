<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-08-11 10:12:41
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-05-17 14:55:34
 * @Description: 
 * @FilePath: \ztportal-web\src\layout\components\Header\components\Avatar.vue
 * 
-->
<template>
  <div class="avatar">
    <img v-if="avatarImg" :src="avatarImg" class="img" alt="avatar" />
    <span v-else class="lasName">{{ lastName }}</span>
  </div>
</template>

<script setup lang="ts">
import { useUserStore } from "@/store/modules/user";
import { isString, isArray } from "@/utils/is";
const userStore = useUserStore();
const { userInfo } = storeToRefs(userStore);
const lastName = computed(() => disposeName(userInfo?.value?.name || ""));
const avatarImg = computed(() => userInfo.value.avatar);

const disposeName = (val: unknown) => {
  if (val && isString(val)) {
    return val.substring(val.length - 2);
  }
  if (isArray(val)) {
    return val;
  }
};
</script>

<style scoped lang="scss">
.avatar {
  width: 30px;
  height: 30px;
  overflow: hidden;
  text-align: center;
  cursor: pointer;
  border-radius: 50%;
  background-color: #e3ecff;
  line-height: 30px;
  color: $primary-default-color;
  .img {
    // max-width: 100%; /* 图片宽度不超过容器宽度 */
    // max-height: 100%; /* 图片高度不超过容器高度 */
    // object-fit: contain; /* 裁剪并保持宽高比 */
    object-fit: cover;
    object-position: center;
    width: 30px;
    height: 30px;
    border-radius: 50%;
  }
  .lasName {
    white-space: nowrap;
    font-size: 12px;
    font-weight: 600;
  }
}
</style>
