<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-09-19 17:06:50
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-09-10 16:55:00
 * @Description: 
 * @FilePath: \ztportal-web\src\components\uploadOne\index.vue
 * 
-->
<template>
  <el-upload
    :class="props.class"
    action=""
    :http-request="handleUpload"
    :show-file-list="false"
    :before-upload="beforeAvatarUpload"
  >
    <template #default v-if="!props.slotName">
      <div class="image-container flex-box flex-ver" @mouseenter="onImageHover" @mouseleave="onImageLeave">
        <img v-if="props.imgUrl" :src="props.imgUrl" class="avatar" />
        <el-icon v-else class="avatar-uploader-icon">
          <Plus />
        </el-icon>
        <el-icon
          v-if="props.imgUrl"
          class="trash-icon flex-box flex-ver"
          v-show="showTrashIcon === true"
          @click.stop="removeImage"
        >
          <el-icon><CloseBold /></el-icon>
        </el-icon>
      </div>
    </template>
    <template #trigger v-if="props.slotName === 'trigger'">
      <slot></slot>
    </template>
  </el-upload>
</template>

<script lang="ts" setup>
// import { toRefs } from "vue";
const { proxy } = getCurrentInstance() as any;
const $ElMessage = proxy.$ElMessage;
import { Plus } from "@element-plus/icons-vue";
import common from "@/utils/oss";
import type { UploadProps } from "element-plus";
import { UploadAli } from "./type";

const props: any = withDefaults(defineProps<Partial<UploadAli.uploadProps>>(), {
  imgUrl: "",
  limit: 1,
  class: "",
  slotName: null,
  validFormat: () => ["bmp", "gif", "jpg", "jpeg", "png"]
});
const beforeAvatarUpload: UploadProps["beforeUpload"] = file => {
  if (!props.slotName) {
    const format = file.name.substring(file.name.lastIndexOf(".") + 1, file.name.length).toLocaleLowerCase();
    const validFormat = props.validFormat.indexOf(format) > -1;
    if (!validFormat) {
      $ElMessage.error({ message: "上传图片格式不正确！" });
      return false;
    } else if (file.size / 1024 / 1024 > 10) {
      $ElMessage.error({ message: "上传图片大小不能超过 10MB" });
      return false;
    }
    return true;
  } else if (props.slotName === "trigger") {
    const format = file.name.substring(file.name.lastIndexOf(".") + 1, file.name.length).toLocaleLowerCase();
    const validFormat = props.validFormat.indexOf(format) > -1;
    if (!validFormat) {
      $ElMessage.error({ message: "上传格式不正确！" });
      return false;
    } else {
      return true;
    }
  }
};

// 注册 emit
const emits = defineEmits(["update:imgUrl", "changeImgList"]);
const handlerFileList = (imgUrl: any, row: any) => {
  emits("update:imgUrl", imgUrl);
  emits("changeImgList", row);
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
      handlerFileList(temp.url, temp);
      return temp.url;
    },
    (err: any) => {
      console.log(err);
    }
  );
  return op;
};

const showTrashIcon = ref(false);
const onImageHover = () => {
  showTrashIcon.value = true;
};
const onImageLeave = () => {
  showTrashIcon.value = false;
};

const removeImage = () => {
  props.imgUrl = "";
  emits("update:imgUrl", "");
};
</script>

<style scoped lang="scss">
.avatar-uploader {
  img {
    object-fit: cover; /* 图片将被裁剪以填充容器，可能部分图片会被隐藏 */
    object-position: center; /* 图片位于容器的中心 */
    background-color: lightblue;
    width: 70px;
    height: 70px;
    border-radius: 50%;
  }
}
</style>

<style lang="scss">
.image-container {
  position: relative;
}

.trash-icon {
  position: absolute;
  top: 0px;
  right: 0px;
  width: 30px;
  height: 30px;
  border-top: 30px solid #eee;
  border-left: 30px solid transparent;
  .el-icon {
    position: absolute;
    top: -27px;
    right: 2px;
  }
}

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

.el-icon.avatar-uploader-icon {
  font-size: 28px;
  color: #8c939d;
  width: 70px;
  height: 70px;
  text-align: center;
  border-radius: 50%;
}
</style>
