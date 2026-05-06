<template>
  <div class="h5-orderAdd" ref="scrollBoxRef" @touchmove="handleTouch">
    <van-form :required="'auto'" :validate-first="true" :scroll-to-error="true" @submit="onSubmit">
      <van-cell-group inset>
        <van-field
          v-model="formOpts.formData.questionTypeName"
          name="questionType"
          is-link
          readonly
          label="问题类型"
          placeholder="请选择"
          :rules="[{ required: true, message: '请选择' }]"
          @click="showTypePicker = true"
        />
        <van-field
          v-model="formOpts.formData.description"
          name="description"
          rows="4"
          label-align="top"
          type="textarea"
          label="问题描述"
          :rules="[{ required: true, message: '请输入问题描述' }]"
          clearable
          maxlength="200"
          show-word-limit
          placeholder="请填写"
        />
        <van-uploader
          :max-count="maxCount"
          v-model="formOpts.formData.fileList"
          multiple
          :after-read="temp"
          :before-read="beforeRead"
          @delete="deleteFile"
          accept="video/*,image/*"
        >
          <template #preview-cover="{ file }">
            <video
              v-if="file.type.includes('video')"
              :src="attachs[0]?.url"
              controls
              width="100%"
              muted
              fit="contain"
              loop
              class="order_video"
            ></video>
          </template>
        </van-uploader>
        <!-- <van-uploader
          v-model="formOpts.formData.fileList"
          :accept="acceptType"
          preview-full-image
          :max-count="maxCount"
          :before-read="beforeRead"
          :after-read="afterRead"
          @delete="deleteFile"
        >
          <template #preview-cover="{ file }">
            <div v-if="file.type.indexOf('video') !== -1" class="none-box">
              <span></span>
            </div>
            <div v-else></div>
          </template>
        </van-uploader> -->
      </van-cell-group>
      <div class="operation">
        <van-button class="submit" round native-type="submit">
          <span>确定</span>
        </van-button>
      </div>
    </van-form>
    <!-- 问题类型弹框 -->
    <van-popup v-model:show="showTypePicker" position="bottom">
      <van-picker :columns="columns" @confirm="onConfirmType" @cancel="showTypePicker = false" />
    </van-popup>
  </div>
</template>

<script setup lang="ts">
import { h5WorkOrderAdd } from "@/api/H5/order";
// import { deepClone } from "@/utils";
import common from "@/utils/oss";
import { showToast } from "vant";
import { useRouter } from "vue-router";
import { isArray } from "@/utils/is/index";
const router = useRouter();
// import { useRouter } from "vue-router";
// const router = useRouter();

const handleTouch = (e: any) => {
  e._isScroller = true;
};
// const uploadDisabled = ref(false); //限制1个视频 || 9张照片
// const acceptType = ref("video/*,image/*");
const formOpts: any = reactive({
  formData: {
    questionTypeName: "", // 问题类型
    questionType: "", // 问题类型id
    description: "", // 问题描述
    fileList: []
  }
});

// 是否联合其他部门
const showTypePicker = ref(false);
// 问题类型选项
const columns = [
  { text: "流程审批", value: 101 },
  { text: "董事长动态", value: 102 },
  { text: "新闻动态", value: 103 },
  { text: "管理制度", value: 104 },
  { text: "文件通知", value: 105 },
  { text: "通讯录", value: 106 },
  { text: "站内信", value: 107 },
  { text: "日程", value: 108 },
  { text: "员工考勤", value: 109 },
  { text: "文档管理", value: 110 },
  { text: "出差动态", value: 111 },
  { text: "会议管理", value: 112 },
  { text: "用车管理", value: 113 },
  { text: "物资管理", value: 114 },
  { text: "集团信息", value: 115 },
  { text: "其他", value: 116 }
];
// 问题类型弹框确认
const onConfirmType = (selectedOptions: any) => {
  formOpts.formData.questionTypeName = selectedOptions.selectedOptions[0]?.text;
  formOpts.formData.questionType = selectedOptions.selectedOptions[0]?.value;
  showTypePicker.value = false;
};

const maxCount = ref(9);
const beforeRead = (file: any) => {
  // 单选 | 多选 || 区分图片和视频
  let multipleFile = isArray(file);
  if (multipleFile) {
    let inconformity = file.some((item: any) => item.type.includes("video"));
    if (inconformity) {
      showToast("只能上传 9 张图片或 1 个视频");
      return false;
    }
    if (file.length > 9 || formOpts.formData.fileList.length + file.length > 9) {
      showToast("只能上传 9 张图片或 1 个视频");
      return false;
    }
    return true;
  } else {
    let uploadType = file.type.includes("video");
    if (uploadType && formOpts.formData.fileList.length > 0) {
      showToast("只能上传 9 张图片或 1 个视频");
      return false;
    }
    return true;
  }
};
const temp = async (item: any) => {
  // console.log(item, "item");
  let multipleFile = isArray(item);
  if (multipleFile) {
    item.map(async (multipleItem: any) => {
      multipleItem.status = "uploading";
      multipleItem.message = "上传中...";
      uploadOSS(multipleItem);
    });
  } else {
    item.status = "uploading";
    item.message = "上传中...";
    setTimeout(() => uploadOSS(item), 100);
    // console.log(status, "status");
  }
};
const attachs: any = ref([]); // 完整参数
const uploadOSS = async (item: any) => {
  if (item.file.type.startsWith("video/")) {
    maxCount.value = 1; // 如果是视频只能上传 1 个
  } else {
    maxCount.value = 9; // 否则最多上传 9 个
  }
  common.bucketUpload(
    item,
    (res: any) => {
      const temp = {
        fileId: item.file.lastModified,
        name: res.attachment,
        url: res.aliyunAddress,
        size: res.size,
        suffix: res.aliyunAddress.substring(res.aliyunAddress.lastIndexOf("."))
      };
      item.status = "success";
      item.message = "上传成功";
      attachs.value.push(temp);
    },
    (err: any) => {
      item.status = "failed";
      item.message = "上传失败";
      console.log(err);
    }
  );
};

const deleteFile = (item: any) => {
  attachs.value.splice(
    attachs.value.findIndex((file: any) => file.fileId === item.file.lastModified),
    1
  );
};
const onSubmit = async () => {
  let params: any = {
    questionTypeName: formOpts.formData.questionTypeName,
    questionType: formOpts.formData.questionType,
    description: formOpts.formData.description,
    uploadFile: attachs.value
  };
  let res = await h5WorkOrderAdd(params);
  if (res.code === 20000) {
    showToast("上传成功");
    router.push({
      path: "/h5/order"
    });
  }
};
window.onload = function () {
  document.addEventListener("touchstart", function (event) {
    if (event.touches.length > 1) {
      event.preventDefault();
    }
  });

  document.addEventListener("gesturestart", function (event) {
    event.preventDefault();
  });
};
onActivated(() => {
  // 重置数据
  formOpts.formData.questionTypeName = "";
  formOpts.formData.questionType = "";
  formOpts.formData.description = "";
  formOpts.formData.fileList = [];
  attachs.value = [];
});

onMounted(() => {});
</script>

<style scoped lang="scss">
:deep(.van-cell.van-field) {
  padding-left: 0;
  padding-right: 0;
}
:deep(.van-cell__title).van-field__label {
  width: 220px;
}
:deep(.van-uploader__wrapper) {
  margin-top: 20px;
}
.mb200 {
  margin-bottom: 200px;
}
html,
body {
  touch-action: manipulation;
  overflow: hidden;
  width: 100%;
  height: 100%;
}

body {
  position: fixed;
  zoom: 100%;
}
.h5-orderAdd {
  height: auto;
  display: flex;
  flex-direction: column;
  //   background: #f2f2f5;
  background: #fff;
  .submit {
    margin-top: auto;
    margin-bottom: 70px;
    .button {
      width: 590px;
      height: 106px;
      background: $primary-default-color;
      border-radius: 100px;
      span {
        height: 50px;
        font-size: 36px;
        font-weight: 500;
        color: #ffffff;
        line-height: 50px;
      }
    }
  }
  .operation {
    width: 100%;
    height: 190px;
    background: rgba($color: #fff, $alpha: 0);
    position: fixed;
    bottom: 0;
    padding: 23px 40px;
    text-align: center;
    .submit {
      width: 590px;
      height: 106px;
      background: $primary-default-color;
      border-radius: 100px;
      span {
        height: 50px;
        font-size: 36px;
        font-weight: 500;
        color: #ffffff;
        line-height: 50px;
      }
    }
  }
  .tips {
    padding: 40px 16px;
    background: #fff;
    .tips-head {
      margin-bottom: 20px;
      font-weight: 700;
      height: 50px;
    }
    span {
      font-size: 30px;
    }
  }
}
:deep(.order_video) {
  width: 100%;
  height: 100%;
  overflow: hidden;
  background: #fff;
}
:deep(.van-uploader__file-name) {
  display: none;
}
</style>
