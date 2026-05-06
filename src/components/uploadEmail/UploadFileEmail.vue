<template>
  <div>
    <el-upload
      action=""
      ref="uploadRef"
      :before-upload="beforeAvatarUpload"
      :http-request="handleUpload"
      :accept="props.accept"
      :multiple="limit !== 1"
      :limit="limit"
      :show-file-list="false"
      :on-exceed="handleExceed"
      :file-list="fileData"
    >
      <div class="flex-box flex-ver-v">
        <img class="file-upload-img" :src="props.imgUrl" />
        <div class="ml2 color-par font14">{{ props.text }}</div>
      </div>
    </el-upload>
    <slot name="default">
      <div class="flies">
        <div v-for="(item, index) in fileData" :key="index" class="file-class flex-box flex-ver-v">
          <div class="flex-box flex-ver-v flex1">
            <img class="file-upload-img mr8" src="@/assets/workbench/email/wendang.png" />
            <div class="font12">{{ item.name }}{{ item.suffix }}</div>
          </div>
          <div class="fileManage flex-box flex-ver-v">
            <img class="file-upload-img pointer" src="@/assets/workbench/email/del.png" @click="handleRemove(item)" />
          </div>
        </div>
      </div>
    </slot>
    <!-- <div class="down" @click="downFile(item)">下载</div> -->
  </div>
</template>

<script lang="ts" setup>
import { ref } from "vue";
const { proxy } = getCurrentInstance() as any;
const $ElMessage = proxy.$ElMessage;
import common from "@/utils/oss";
import type { UploadProps, UploadInstance } from "element-plus";
import { UploadAli } from "./type";

const uploadRef = ref<UploadInstance>();
const fileData: any = ref([]);

const props = withDefaults(defineProps<Partial<UploadAli.uploadMul>>(), {
  text: "上传文件",
  limit: 50,
  imgUrl: "",
  size: Infinity,
  list: () => [],
  accept: "*"
});
watch(
  () => props.list,
  newValue => {
    fileData.value = newValue;
  },
  { immediate: true }
);

// const downFile = (item: any) => {
//   const link = document.createElement("a");
//   // 这里是将链接地址url转成blob地址，
//   fetch(item.url)
//     .then(res => res.blob())
//     .then(blob => {
//       link.href = URL.createObjectURL(blob);
//       // 下载文件的名称及文件类型后缀
//       link.download = item.name;
//       document.body.appendChild(link);
//       link.click();
//       //在资源下载完成后 清除 占用的缓存资源
//       window.URL.revokeObjectURL(link.href);
//       document.body.removeChild(link);
//     });
// };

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
  $ElMessage.warning({
    message: `当前限制选择${props.limit}个文件，本次选择了 ${files.length} 个文件，共选择了 ${
      files.length + fileList.length
    } 个文件`
  });
};
const handleRemove = async (item: any) => {
  let newFileData: any = fileData.value.filter((obj: any) => obj.url !== item.url);
  // await fileData.value.splice(index, 1);
  handlerFileList(newFileData);
};

//注册emit
const emits = defineEmits(["update:list"]);
const handlerFileList = (temp: any) => {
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
        suffix: "." + fileType
      };
      let arr = res.attachment.split(".");
      temp.name = arr.slice(0, arr.length - 1).join(".");
      fileData.value.push(temp);
      handlerFileList(fileData);
    },
    (err: any) => {
      console.log(err);
    }
  );
  return op;
};
</script>

<style scoped lang="scss">
.avatar-uploader .avatar {
  width: 70px;
  height: 70px;
  display: block;
  border-radius: 50%;
}
.file-upload-img {
  width: 14px;
  height: 14px;
}
.file-class {
  padding: 8px 10px;
  background: #e5edff;
  margin-bottom: 4px;
  .fileManage {
    min-width: 20px;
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
</style>
