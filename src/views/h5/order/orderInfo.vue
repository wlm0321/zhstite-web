<template>
  <div class="h5-orderInfo">
    <van-form @touchmove="handleTouch">
      <van-cell-group inset class="mb190">
        <van-field label="工单号" v-model="formOpts.formData.workOrderNumber" readonly input-align="right" label-width="100px" />
        <van-field
          label="状态"
          v-model="formOpts.formData.WorkOrderStatusIntro"
          readonly
          input-align="right"
          label-width="100px"
        />
        <van-field
          label="问题类型"
          v-model="formOpts.formData.QuestionTypeIntro"
          readonly
          input-align="right"
          label-width="100px"
        />
        <van-field
          label="问题描述"
          v-model="formOpts.formData.description"
          type="textarea"
          readonly
          input-align="right"
          label-width="100px"
          autosize
        />
        <div class="lineRoom">
          <div class="lineRoom-head">照片/视频</div>
          <div class="imgBox flex-box flex-wrap">
            <div
              class="imgDiv flex-box flex-direction-c"
              v-for="(item, index) in formOpts.formData.uploadFile"
              :key="index + item"
            >
              <img
                v-if="item.url.endsWith('.jpg') || item.url.endsWith('.png') || item.url.endsWith('.jpeg')"
                class="fileImg"
                :src="item.url"
                @click="openPic(index)"
              />
              <div v-else class="fileImg fileVideo flex-box flex-ver">
                <!-- {{ item.suffix }} -->
                <video :src="item.url" controls width="100%" muted fit="contain" loop class="order_video"></video>
                <!-- <img src="@/assets/workOrderCenter/playVideo.jpeg" /> -->
              </div>
            </div>
          </div>
        </div>

        <van-field label="发起人" v-model="formOpts.formData.submitStaffName" readonly input-align="right" label-width="100px" />
        <van-field
          label="发起人所在组织"
          v-model="formOpts.formData.submitOrganizeName"
          readonly
          input-align="right"
          label-width="100px"
        />
        <van-field label="发起时间" v-model="formOpts.formData.submitTime" readonly input-align="right" label-width="100px" />

        <van-field
          v-if="formOpts.formData.workOrderStatus === 102 || formOpts.formData.workOrderStatus === 103"
          label="处理人"
          v-model="formOpts.formData.dealStaffName"
          readonly
          input-align="right"
          label-width="100px"
        />
        <van-field
          v-if="formOpts.formData.workOrderStatus === 102 || formOpts.formData.workOrderStatus === 103"
          label="处理人所在组织"
          v-model="formOpts.formData.dealOrganizeName"
          readonly
          input-align="right"
          label-width="100px"
        />
        <van-field
          v-if="formOpts.formData.workOrderStatus === 102 || formOpts.formData.workOrderStatus === 103"
          label="处理时间"
          v-model="formOpts.formData.dealTime"
          readonly
          input-align="right"
          label-width="100px"
        />

        <van-field
          v-if="formOpts.formData.workOrderStatus === 103"
          label="完结人"
          v-model="formOpts.formData.finishStaffName"
          readonly
          input-align="right"
          label-width="100px"
        />
        <van-field
          v-if="formOpts.formData.workOrderStatus === 103"
          label="完结人所在组织"
          v-model="formOpts.formData.finishOrganizeName"
          readonly
          input-align="right"
          label-width="100px"
        />
        <van-field
          v-if="formOpts.formData.workOrderStatus === 103"
          label="完结时间"
          v-model="formOpts.formData.finishTime"
          readonly
          input-align="right"
          label-width="100px"
        />
        <van-field
          v-if="formOpts.formData.workOrderStatus === 103"
          label="完结回复"
          v-model="formOpts.formData.finishReply"
          type="textarea"
          readonly
          input-align="right"
          label-width="100px"
          autosize
        />
        <div
          v-if="formOpts.formData.workOrderStatus === 101 || formOpts.formData.workOrderStatus === 102"
          class="del-box flex-box flex-ver"
          @click="cancelDialog"
        >
          <span>取消工单</span>
        </div>
        <div
          v-if="formOpts.formData.workOrderStatus === 103 || formOpts.formData.workOrderStatus === 104"
          class="del-box flex-box flex-ver"
          @click="delDialog"
        >
          <span>删除工单</span>
        </div>
        <!-- <van-image-preview v-model="showPic" :images="images.value" /> -->
      </van-cell-group>
      <div class="operation flex-box flex-ver">
        <van-button class="cancel" @click="router.push('/h5/order')" round> 返回 </van-button>
      </div>
    </van-form>
  </div>
</template>

<script setup lang="ts">
import { ref } from "vue";
import { showImagePreview, showConfirmDialog, showToast } from "vant";
import { h5WorkOrderInfo, h5WorkOrderCancel, h5WorkOrderDel } from "@/api/H5/order";
import { useRouter, useRoute } from "vue-router";
const router = useRouter();
import { parseTime } from "@/utils";
const route = useRoute();
const workOrderId = ref();

const images: any = [];
// const showPic = ref(false);
const openPic = (index: any) => {
  // showPic.value = true;
  showImagePreview({
    images: images.value,
    startPosition: index,
    closeable: true
  });
};
const cancelDialog = () => {
  showConfirmDialog({
    title: "确定取消工单？",
    message: "取消工单后，工单将不再进行处理。",
    confirmButtonColor: "#004A9A"
  })
    .then(async () => {
      // 确认
      if (formOpts.formData.workOrderId) {
        let params = {
          workOrderId: formOpts.formData.workOrderId
        };
        let res = await h5WorkOrderCancel(params);
        if (res.code === 20000) {
          showToast("取消成功");
          setTimeout(() => {
            router.push("/h5/order");
          }, 1000);
        }
      }
    })
    .catch(() => {
      // 取消
    });
};
const delDialog = () => {
  showConfirmDialog({
    title: "确定删除工单？",
    message: "删除工单后，工单将从系统中删除。",
    confirmButtonColor: "#004A9A"
  })
    .then(async () => {
      // 确认
      if (formOpts.formData.workOrderId) {
        let params = {
          workOrderId: formOpts.formData.workOrderId
        };
        let res = await h5WorkOrderDel(params);
        if (res.code === 20000) {
          showToast("删除成功");
          setTimeout(() => {
            router.push("/h5/order");
          }, 1000);
        }
      }
    })

    .catch(() => {
      // 取消
    });
};
// const openPic = (item: any, index: any) => {
//   console.log(item, index);
//   ImagePreview({
//     images: images,
//     showIndex: true,
//     loop: false,
//     startPosition: index,
//     closeOnPopstate: true // 是否在页面回退时自动关闭
//   });
// };
const formOpts: any = reactive({
  formData: {
    workOrderNumber: "",
    WorkOrderStatusIntro: "",
    QuestionTypeIntro: "",
    description: "",
    submitStaffName: "",
    submitOrganizeName: "",
    submitTime: "",
    dealStaffName: "",
    dealOrganizeName: "",
    dealTime: "",
    finishStaffName: "",
    finishOrganizeName: "",
    finishTime: ""
  }
});

const getInfo = async () => {
  let params = {
    workOrderId: workOrderId.value
  };
  let res = await h5WorkOrderInfo(params);
  if (res.code === 20000) {
    formOpts.formData = res.data;
    formOpts.formData.submitTime = parseTime(res.data.submitTime, "{y}-{m}-{d} {h}:{i}");
    formOpts.formData.dealTime = parseTime(res.data?.dealTime, "{y}-{m}-{d} {h}:{i}");
    formOpts.formData.finishTime = parseTime(res.data?.finishTime, "{y}-{m}-{d} {h}:{i}");
    images.value = formOpts.formData.uploadFile.map((item: any) => item.url);
  }
};

const handleTouch = (e: any) => {
  e._isScroller = true;
};
onMounted(() => {
  workOrderId.value = route.query.workOrderId;
  if (route.query.id) {
    workOrderId.value = route.query.id;
  }
  getInfo();
});
</script>

<style scoped lang="scss">
.h5-orderInfo {
  height: 100vh;
  display: flex;
  flex-direction: column;
  position: relative;
  .imgBox {
    width: 100%;
    height: auto;
    display: flex;
    flex-wrap: wrap;
  }

  .imgDiv {
    margin-top: 20px;
    margin-right: 2%;
    width: 32%;
    padding-top: 32%; /* 设置上内边距与宽度相等 */
    position: relative; /* 如果需要在预览区域内居中显示图片，请添加此样式 */
    // width: 32%;
    // aspect-ratio: 1/1; /* 设置宽高比为1:1 */
  }
  .fileVideo {
    background: rgb(245, 245, 245);
  }
  .fileImg {
    position: absolute;
    top: 0;
    left: 0;
    width: 100%;
    height: 100%;
    object-fit: cover; /* 可选，根据需要设置图片的填充方式 */
    // height: 100%;
    // cursor: pointer;
  }
  .imgDiv:nth-child(3n + 3) {
    margin-right: 0;
  }
  .fileVideo {
    background: rgb(245, 245, 245);
    height: 100%;
    cursor: pointer;
    img {
      height: 40px;
      width: 40px;
    }
  }
  .mb190 {
    margin-bottom: 240px;
  }
  .lineRoom {
    margin: 20px 30px;
    .lineRoom-head {
      font-size: 28px;
      font-weight: 700;
    }
    .lineRoom-text {
      margin-top: 10px;
      margin-left: 10px;
      font-size: 26px;
      span {
        width: 90%;
        overflow: hidden;
        text-overflow: ellipsis;
        white-space: nowrap;
      }
    }
  }
  .del-box {
    margin: 0 auto;
    margin-top: 30px;
    border-radius: 15px;
    width: 65%;
    height: 100px;
    background: $primary-default-color;
    span {
      height: 28px;
      font-family: PingFangSC, PingFang SC;
      font-weight: 400;
      font-size: 28px;
      color: #fff;
      line-height: 28px;
    }
  }
  .operation {
    width: 100%;
    height: 150px;
    background: #fff;
    border-top: 1px solid #f2f2f5;
    position: fixed;
    bottom: 0;
    padding: 23px 40px;
    text-align: center;
    .submit {
      width: 326px;
      height: 106px;
      background: $primary-color;
      color: #fff;
      margin-left: 18px;
    }
    .cancel {
      width: 326px;
      height: 106px;
    }
  }
  :deep(.order_video) {
    width: 100%;
    height: 100%;
    overflow: hidden;
    background: #fff;
  }
}
</style>
