<template>
  <el-upload
    :class="props.class"
    action=""
    :http-request="handleUpload"
    :show-file-list="false"
    :before-upload="beforeAvatarUpload"
  >
    <template #default v-if="!props.slotName">
      <img v-if="props.imgUrl" :src="props.imgUrl" class="isNochoose" />
      <img v-else src="@/assets/workbench/useCarManage/carImg.png" class="isNochoose" />
    </template>
    <template #trigger v-if="props.slotName === 'trigger'"> <slot></slot> </template>
  </el-upload>
</template>

<script lang="ts" setup>
const { proxy } = getCurrentInstance() as any;
const $ElMessage = proxy.$ElMessage;
import common from "@/utils/oss";
import type { UploadProps } from "element-plus";
import { UploadAli } from "./type";

const props = withDefaults(defineProps<Partial<UploadAli.uploadProps>>(), {
  imgUrl: "",
  limit: 1,
  class: "",
  slotName: null
});
const beforeAvatarUpload: UploadProps["beforeUpload"] = file => {
  if (!props.slotName) {
    const format = file.name.substring(file.name.lastIndexOf(".") + 1, file.name.length).toLocaleLowerCase();
    const validFormat = ["bmp", "gif", "jpg", "jpeg", "png"].indexOf(format) > -1;
    if (!validFormat) {
      $ElMessage.error({ message: "上传图片格式不正确！" });
      return false;
    } else if (file.size / 1024 / 1024 > 10) {
      $ElMessage.error({ message: "上传图片大小不能超过10MB" });
      return false;
    }
    return true;
  } else if (props.slotName === "trigger") {
    return true;
  }
};

//注册emit
const emits = defineEmits(["update:imgUrl"]);
const handlerFileList = (imgUrl: any) => {
  console.log(imgUrl, "handlerFileList");
  emits("update:imgUrl", imgUrl);
};

const handleUpload = (op: any) => {
  common.bucketUpload(
    op.file,
    (res: any) => {
      const temp = {
        name: res.attachment,
        url: res.aliyunAddress,
        size: res.size
      };
      handlerFileList(temp.url);
      console.log(res);
      return temp.url;
    },
    (err: any) => {
      console.log(err);
    }
  );
  return op;
};
</script>

<style scoped lang="scss">
.avatar-uploader {
  img {
    width: 70px;
    height: 70px;
    display: block;
    border-radius: 50%;
  }
}
.isNochoose {
  width: 134px;
  height: 100px;
  display: block;
}
</style>

<style lang="scss">
.avatar-uploader .el-upload {
  border: 1px dashed var(--el-border-color);
  border-radius: 6px;
  // border-radius: 50%;
  cursor: pointer;
  position: relative;
  overflow: hidden;
  transition: var(--el-transition-duration-fast);
}

.avatar-uploader .el-upload:hover {
  border-color: var(--el-color-primary);
}
</style>
