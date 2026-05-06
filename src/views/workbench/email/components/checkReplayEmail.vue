<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-09-27 18:43:01
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-06-25 11:26:19
 * @Description: 
 * @FilePath: \ztportal-web\src\views\workbench\email\components\checkReplayEmail.vue
 * 
-->
<template>
  <dialogCom v-bind="DialogProps" ref="personDialog" :width="'1000px'" :top="'30px'" :customClass="'personAddDialog'">
    <div class="personAddBox">
      <div class="email-info">
        <div>
          <span class="font font12 color-333">主题：{{ info.data.title }}</span>
          <!-- <span v-if="info.data.replayId" class="font font12 color-par ml10 pointer">查看回复邮件</span> -->
        </div>
        <div>
          <span class="font font12 color-666">发件人：</span>
          <span class="font font12 color-par">{{ info.data.senderName }}</span>
        </div>
        <div>
          <span class="font font12 color-666">时间：</span>
          <span class="font font12 color-333">{{ parseTime(info.data.pushTime, "{y}年{m}月{d}日  {h}:{i}") }}</span>
        </div>
        <div>
          <span class="font font12 color-666">收件人：</span>
          <span class="font font12 color-333">
            <span class="mr10" v-for="(item, index) in info.data.recipientsName" :key="index">{{ item }}</span>
            <span v-if="info.data.recipients.length > 16">等{{ info.data.recipients.length }}人</span>
          </span>
        </div>
      </div>
      <div class="email-con font">{{ info.data?.content }}</div>
      <div class="email-file" v-if="info.data.attachs && info.data.attachs.length > 0 && info.data.attachs[0].url !== ''">
        <div class="file flex-box flex-ver-v mb4" v-for="(item, index) in info.data.attachs" :key="index">
          <img class="file-img mr8" src="@/assets/workbench/email/wendang.png" />
          <div class="font12 color-333">{{ item.name }}{{ item.suffix }}</div>
        </div>
      </div>
    </div>
  </dialogCom>
</template>

<script setup lang="ts">
import { ref } from "vue";
import dialogCom from "@/components/dialog/index.vue";
import { parseTime } from "@/utils";
import { useUserStore } from "@/store/modules/user";
const userStore = useUserStore();
const { userInfo } = storeToRefs(userStore);

const personDialog = ref<InstanceType<typeof dialogCom> | null>(null);
const DialogProps = { title: "查看回复邮件", footer: false, width: "856x" };
const openDialog = () => {
  personDialog.value?.openDialog();
};
interface propsFrom {
  pid: null | number;
  proprev: null | number;
}
const props = withDefaults(defineProps<Partial<propsFrom>>(), {
  pid: null,
  proprev: null
});
console.log(props.pid, props.proprev, "ttttttt");
import { emailRecordInfo } from "@/api/workbench/email";
// inboxRecordInfo, delEmailRecordInfo，
// const emits = defineEmits(["staffinfo"]);

const info: any = reactive({
  data: {
    title: "",
    replayId: "",
    senderName: "",
    pushTime: "",
    content: "",
    senderId: "",
    attachs: [
      {
        url: "",
        name: "",
        suffix: ""
      }
    ],
    recipientsName: "",
    recipients: []
  }
});
// 收件详情
// const getinboxRecordInfo = () => {
//   inboxRecordInfo({ inboxRecordId: props.pid }).then((res: any) => {
//     if (res.code === 20000) {
//       info.data = res.data;
//       if (res.data.recipients.length > 16) {
//         // let arr = res.data.recipients.splice(0, 16);
//         info.data.recipientsName = res.data.recipients.slice(0, 16).map((v: any) => v.staffName);
//       } else {
//         info.data.recipientsName = res.data.recipients.map((v: any) => v.staffName);
//       }
//     }
//   });
// };
// 发件、草稿详情
const getemailRecordInfo = () => {
  emailRecordInfo({ emailRecordId: props.pid }).then((res: any) => {
    if (res.code === 20000) {
      info.data = res.data;
      let name: any = userInfo.value.name;
      info.data.senderName = name;
      if (res.data.attachs) {
        info.data.attachs = res.data.attachs;
      } else {
        info.data.attachs = [
          {
            url: "",
            name: "",
            suffix: ""
          }
        ];
      }
      if (res.data.recipients.length > 16) {
        info.data.recipientsName = res.data.recipients.slice(0, 16).map((v: any) => v.staffName);
      } else {
        info.data.recipientsName = res.data.recipients.map((v: any) => v.staffName);
      }
    }
  });
};
// 回收站详情
// const getdelEmailRecordInfo = () => {
//   delEmailRecordInfo({ delEmailRecordId: props.pid }).then((res: any) => {
//     if (res.code === 20000) {
//       if (res.data.EmailTypeIntro === "收件") {
//         info.data = res.data.inboxRecord;
//         if (res.data.attachs) {
//           info.data.attachs = res.data.inboxRecord.attachs;
//         } else {
//           info.data.attachs = [
//             {
//               url: "",
//               name: "",
//               suffix: ""
//             }
//           ];
//         }
//         if (res.data.inboxRecord.recipients.length > 16) {
//           let arr = res.data.inboxRecord.recipients.splice(0, 16);
//           info.data.recipientsName = arr.map((v: any) => v.staffName);
//         } else {
//           info.data.recipientsName = res.data.inboxRecord.recipients.map((v: any) => v.staffName);
//         }
//       } else {
//         info.data = res.data.emailRecord;
//         let name: any = userInfo.value.name;
//         info.data.senderName = name;
//         if (res.data.attachList) {
//           info.data.attachs = res.data.emailRecord.attachList;
//         } else {
//           info.data.attachs = [
//             {
//               url: "",
//               name: "",
//               suffix: ""
//             }
//           ];
//         }
//         if (res.data.emailRecord.recipients.length > 16) {
//           let arr = res.data.emailRecord.recipients.splice(0, 16);
//           info.data.recipientsName = arr.map((v: any) => v.staffName);
//         } else {
//           info.data.recipientsName = res.data.emailRecord.recipients.map((v: any) => v.staffName);
//         }
//       }
//     }
//   });
// };

onMounted(() => {
  // if (props.pid && props.proprev === 0) {
  //   getinboxRecordInfo();
  // } else
  if (props.pid) {
    getemailRecordInfo();
  }
  // else if (props.pid && props.proprev === 3) {
  //   getdelEmailRecordInfo();
  // }
});

defineExpose({ openDialog });
</script>

<style scoped lang="scss">
.personAddBox {
  background: #fff;
  border-radius: 6px;
  padding: 10px;
}
.email-info {
  width: 100%;
  // height: 106px;
  background: #e5edff;
  border-radius: 6px;
  padding: 7px 20px;
}
.email-con {
  font-size: 14px;
  color: #333333;
  height: max-content;
  max-height: 470px;
  margin-top: 16px;
  overflow-y: auto;
  padding: 0px 10px;
  text-align: justify;
  //   background: #e5edff;
}
.email-file {
  height: 120px;
  margin-top: 10px;
  overflow-y: auto;
  .file {
    width: 70%;
    height: 30px;
    background: #e5edff;
    border-radius: 4px;
    padding: 0px 10px;
    cursor: pointer;
    .file-img {
      width: 16px;
      height: 16px;
    }
  }
}
</style>
