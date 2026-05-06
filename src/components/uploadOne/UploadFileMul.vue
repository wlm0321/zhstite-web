<template>
  <div v-if="props.insuranceIsView !== 1">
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
      <el-button size="small" :icon="Upload">{{ props.text }}</el-button>
      <template #tip>
        <div>
          只能上传{{ props.accept }}格式的文件 <span v-if="size !== Infinity">，且不超过{{ props.size }}MB</span>
        </div>
      </template>
    </el-upload>
    <el-table :data="tableData">
      <el-table-column label="文件名" prop="name">
        <template #default="{ row }">
          <div style="width: 450px">
            <el-icon style="padding-top: 8px"><Tickets /></el-icon>
            {{ row.name }}
          </div>
        </template>
      </el-table-column>
      <el-table-column label="文件格式" prop="suffix">
        <template #default="{ row }">
          <div style="width: 450px">
            {{ row.suffix }}
          </div>
        </template>
      </el-table-column>
      <el-table-column label="文件大小" prop="size">
        <template #default="{ row }">
          <div style="width: 450px">{{ row.fileSize }}MB</div>
        </template>
      </el-table-column>
      <el-table-column label="操作">
        <template #default="{ row }">
          <div class="fileManage">
            <el-icon v-if="props.insuranceIsView != 1" class="pointer mr5" @click="moveUp(row)"><ArrowUp /></el-icon>
            <el-icon v-if="props.insuranceIsView != 1" class="pointer mr5" @click="moveDown(row)"><ArrowDown /></el-icon>
            <el-icon v-if="props.insuranceIsView != 1" class="pointer" @click="handleRemove(row)"><Close /></el-icon>
            <span v-if="props.download === 1" class="down ml5" @click="downFile(row)">下载</span>
          </div>
        </template>
      </el-table-column>
    </el-table>
  </div>
</template>

<script lang="ts" setup>
import Sortable from "sortablejs";
import { ref } from "vue";
const { proxy } = getCurrentInstance() as any;
const $ElMessage = proxy.$ElMessage;
import common from "@/utils/oss";
import { Upload, Close, Tickets, ArrowUp, ArrowDown } from "@element-plus/icons-vue";
import type { UploadProps, UploadInstance } from "element-plus";
import { UploadAli } from "./type";

const uploadRef = ref<UploadInstance>();
const fileData: any = ref([]);
const tableData: any = ref([]);

const props = withDefaults(defineProps<Partial<UploadAli.uploadMul>>(), {
  text: "上传文件",
  limit: 1,
  size: Infinity,
  list: () => [],
  accept: ".doc,.docx,.pdf,.txt,.xls,.xlsx,.ppt,pptx,.png,.jpeg,.jpg,.m3u8,.mp4,.mov,.mp3,.gif.wav,.zip,.rar",
  download: "",
  insurance: "",
  insuranceIsView: ""
});
watch(
  () => props.list,
  newValue => {
    fileData.value = newValue;
    tableData.value = newValue.map(item => ({ ...item }));
  },
  { immediate: true }
);

const downFile = (item: any) => {
  const link = document.createElement("a");
  // 这里是将链接地址url转成blob地址，
  fetch(item.url)
    .then(res => res.blob())
    .then(blob => {
      link.href = URL.createObjectURL(blob);
      // 下载文件的名称及文件类型后缀
      link.download = item.name;
      document.body.appendChild(link);
      link.click();
      // 在资源下载完成后 清除 占用的缓存资源
      window.URL.revokeObjectURL(link.href);
      document.body.removeChild(link);
    });
};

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
  let newFileData = fileData.value.filter((obj: any) => obj.url !== item.url);
  let newTableData = tableData.value.filter((obj: any) => obj.url !== item.url);
  fileData.value = newFileData;
  tableData.value = newTableData;
  handlerFileList(newFileData);
};

// 注册 emit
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
      let sizeMB = res.size / (1024 * 1024);
      let temp = {
        // name: substring(res.attachment.lastIndexOf(".")),
        name: "",
        url: res.aliyunAddress,
        size: res.size,
        fileSize: parseFloat(sizeMB.toFixed(2)),
        suffix: "." + fileType
      };
      let arr = res.attachment.split(".");
      temp.name = arr.slice(0, arr.length - 1).join(".");
      fileData.value.push(temp);
      tableData.value.push(temp);
      handlerFileList(fileData);
    },
    (err: any) => {
      console.log(err);
    }
  );
  return op;
};

const moveUp = (row: any) => {
  const index = tableData.value.indexOf(row);
  if (index > 0) {
    const temp = tableData.value[index];
    tableData.value[index] = tableData.value[index - 1];
    tableData.value[index - 1] = temp;
    handlerFileList(tableData.value);
  }
};

const moveDown = (row: any) => {
  const index = tableData.value.indexOf(row);
  if (index < tableData.value.length - 1) {
    const temp = tableData.value[index];
    tableData.value[index] = tableData.value[index + 1];
    tableData.value[index + 1] = temp;
    handlerFileList(tableData.value);
  }
};

const fileContainer: any = ref(null);
onMounted(() => {
  console.log(props);
  if (props.insurance !== 1 && fileContainer.value) {
    Sortable.create(fileContainer.value as HTMLElement, {
      onEnd: (event: any) => {
        console.log(event);
        const newOrder = Array.from(fileContainer.value!.children).map((element: any) => {
          return fileData.value[element.dataset.index];
        });
        fileData.value = newOrder;
        tableData.value = newOrder.map(item => ({ ...item }));
        handlerFileList(fileData.value);
      }
    });
  }
});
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
.pointer {
  height: 23px;
  width: 23px;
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
  width: 110px;
}
</style>
