<template>
  <div v-if="props.insuranceIsView !== 1">
    <el-upload
      action=""
      ref="uploadRef"
      :before-upload="beforeAvatarUpload"
      :http-request="handleUpload"
      :accept="uploadAccept"
      :multiple="limit !== 1"
      :limit="uploadLimit"
      :show-file-list="false"
      :on-exceed="handleExceed"
      :file-list="fileData"
    >
      <el-button size="small" :icon="Upload">{{ props.text }}</el-button>
      <template #tip>
        <div>
          只能上传{{ uploadAccept }}格式的文件 <span v-if="size !== Infinity">，且不超过{{ props.size }}MB</span>
        </div>
      </template>
    </el-upload>
    <slot v-if="props.insurance !== 1" name="default">
      <div class="flies">
        <div v-for="(item, index) in fileData" :key="index" class="file-class flex-box flex-ver-v">
          <div style="width: 450px">
            <el-icon style="padding-top: 8px"><Tickets /></el-icon>
            {{ item.name }}
          </div>
          <div class="fileManage">
            <el-icon class="pointer" @click="handleRemove(item)"><Close /></el-icon>
          </div>
        </div>
      </div>
    </slot>
  </div>
</template>

<script lang="ts" setup>
import { ref } from "vue";
const { proxy } = getCurrentInstance() as any;
const $ElMessage = proxy.$ElMessage;
import common from "@/utils/oss";
import { Upload, Close, Tickets } from "@element-plus/icons-vue";
import type { UploadProps, UploadInstance } from "element-plus";
import { UploadAli } from "./type";

const uploadRef = ref<UploadInstance>();
const fileData: any = ref([]);

const props = withDefaults(defineProps<Partial<UploadAli.uploadMul>>(), {
  text: "上传文件",
  limit: 1,
  size: Infinity,
  list: () => [],
  accept: ".png,.jpeg,.jpg,.m3u8,.mp4,.mov,.avi",
  download: "",
  insurance: "",
  insuranceIsView: ""
});

const beforeAvatarUpload: UploadProps["beforeUpload"] = file => {
  const spl = file.name.split(".");
  const suffix = ("." + spl[spl.length - 1]).toLowerCase();
  const isInSize = file.size / 1024 / 1024 < props.size;
  if (!isInSize) {
    $ElMessage.error({ message: `文件大小不能超过${props.size}MB!` });
  }
  const accept = props.accept.split(",");
  let isSuffix = accept.indexOf(suffix) > -1;
  if (props.accept === "*") isSuffix = true;
  if (!isSuffix) {
    $ElMessage.error({ message: "文件格式错误！" });
  }
  return isInSize && isSuffix;
};
const handleExceed = (files: any, fileList: any[]) => {
  console.log(files, fileList);
  $ElMessage.warning({
    message: `当前限制选择${props.limit}个文件，本次选择了 ${files.length} 个文件，共选择了 ${
      files.length + fileList.length
    } 个文件`
  });
};
const handleRemove = async (item: any) => {
  let newFileData: any = fileData.value.filter((obj: any) => obj.url !== item.url);

  if (newFileData.length === 0) {
    uploadAccept.value = ".png,.jpeg,.jpg,.m3u8,.mp4,.mov,.avi";
  }
  handlerFileList(newFileData);
};

//注册emit
const emits = defineEmits(["update:list"]);
const uploadLimit = ref(9);
const uploadAccept = ref(".png,.jpeg,.jpg,.m3u8,.mp4,.mov,.avi");
const handlerFileList = (temp: any) => {
  // console.log(temp, "handlerFileList");
  emits("update:list", temp);
};
const handleUpload = (op: any) => {
  let fileName = op.file.name;
  let fileArr = fileName.split(".");
  let fileType = fileArr[fileArr.length - 1];

  common.bucketUpload(
    op.file,
    (res: any) => {
      let temp = {
        // name: substring(res.attachment.lastIndexOf(".")),
        name: "",
        url: res.aliyunAddress,
        size: res.size,
        fileSize: res.size,
        suffix: "." + fileType
      };
      let arr = res.attachment.split(".");
      temp.name = arr.slice(0, arr.length - 1).join(".");
      fileData.value.push(temp);
      if (fileData.value) {
        fileData.value.forEach((item: any) => {
          if (
            item.suffix.toString().includes(".png") ||
            item.suffix.toString().includes(".jpeg") ||
            item.suffix.toString().includes(".jpg")
          ) {
            uploadLimit.value = 9;
            uploadAccept.value = ".png,.jpeg,.jpg";
          } else if (
            item.suffix.toString().includes(".m3u8") ||
            item.suffix.toString().includes(".mp4") ||
            item.suffix.toString().includes(".mov") ||
            item.suffix.toString().includes(".avi")
          ) {
            uploadLimit.value = 1;
            uploadAccept.value = ".m3u8,.mp4,.mov,.avi";
          }
        });
      }
      handlerFileList(fileData);
    },
    (err: any) => {
      console.log(err);
    }
  );
  return op;
};
watch(
  () => props.list,
  newValue => {
    fileData.value = newValue;
  },
  { immediate: true }
);
onMounted(() => {});
</script>

<style scoped lang="scss">
.avatar-uploader .avatar {
  width: 70px;
  height: 70px;
  display: block;
  border-radius: 50%;
}
.file-class {
  padding: 0px 10px;
  &:hover {
    background: #f6f7fb;
  }
}
.down {
  color: #2e65df;
  font-size: 12px;
  margin-left: 10px;
  cursor: pointer;
}
</style>

<style lang="scss">
.avatar-uploader .el-upload {
  border: 1px dashed var(--el-border-color);
  border-radius: 6px;
  border-radius: 50%;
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
.fileManage {
  width: 80px;
}
</style>
