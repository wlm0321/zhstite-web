<template>
  <div class="emailDetail">
    <div class="flex-box flex-ver-v">
      <div class="icon-back flex-box flex-ver" @click="toBack">
        <el-icon color="#999"><ArrowLeft /></el-icon>
      </div>
      <el-dropdown @command="handleReplayEmail">
        <el-button class="reply flex-box flex-ver" type="primary">
          <span>回复</span>
          <el-icon class="el-icon--right">
            <CaretBottom />
          </el-icon>
        </el-button>
        <template #dropdown>
          <el-dropdown-menu>
            <el-dropdown-item :command="'sender'">回复发件人</el-dropdown-item>
            <el-dropdown-item :command="'all'">回复所有人</el-dropdown-item>
          </el-dropdown-menu>
        </template>
      </el-dropdown>
      <div class="del-button" @click="delEmail">{{ prevType === 3 ? "彻底删除" : "删除" }}</div>
      <div v-if="prevType === 3" class="del-button" @click="resetEmail">恢复</div>
    </div>
    <div class="email-info">
      <div class="pd-ver">
        <span class="font font12 color-000">主<span style="opacity: 0">占</span>题：{{ info.data.title }}</span>
        <span v-if="info.data.replayId" @click="checkReplay" class="font font12 color-primary ml10 pointer">查看回复邮件</span>
      </div>
      <div class="pd-ver">
        <span class="font font12 color-666">发件人：</span>
        <span class="font font12 color-primary">{{ info.data.senderName }}</span>
      </div>
      <div class="pd-ver">
        <span class="font font12 color-666">时<span style="opacity: 0">占</span>间：</span>
        <span class="font font12 color-333">{{ parseTime(info.data.pushTime, "{y}年{m}月{d}日  {h}:{i}") }}</span>
      </div>
      <div class="pd-ver flex-box flex-between recipients">
        <div class="recipients_left">
          <span class="font font12 color-666">收件人：</span>
          <span class="font font12 color-primary name" @click="openReadDialog">
            <span class="mr10" v-for="(item, index) in info.data.recipientsName" :key="index">{{ item }}</span>
            <span v-if="info.data.recipients.length > 16">等{{ info.data.recipients.length }}人</span>
          </span>
        </div>
        <!-- 0915 已读/未读 -->
        <div class="message_read flex-box" v-if="props.prevType === 1">
          <div class="read_text font12">
            <span class="read">已读 :</span><span class="readNum">{{ info.data?.readNum }}</span>
          </div>
          <span class="font12">/</span>
          <div class="read_Num font12">
            <span class="unread">未读 :</span><span class="unreadNum">{{ info.data?.unreadNum }}</span>
          </div>
        </div>
      </div>
      <div v-if="info.data.copysName" class="pd-ver">
        <span class="font font12 color-666">抄送人：</span>
        <span class="font font12 color-000">
          <span class="mr10" v-for="(item, index) in info.data.copysName" :key="index">{{ item }}</span>
          <span v-if="info.data.copys.length > 16">等{{ info.data.copys.length }}人</span>
        </span>
      </div>
    </div>
    <div class="font mt10" v-if="info.data.content">
      <el-input :rows="18" type="textarea" v-model="info.data.content" :disabled="true"></el-input>
    </div>
    <!-- <div class="email-con font" v-else>{{ info.data.content }}</div> -->
    <div class="email-file" v-if="info.data.attachs && info.data.attachs.length !== 0 && info.data.attachs[0].url !== ''">
      <div class="file flex-box flex-ver-v mb4" v-for="(item, index) in info.data.attachs" :key="index" @click="downFile(item)">
        <img class="file-img mr8" src="@/assets/workbench/email/wendang.png" />
        <div class="font12 color-000">{{ item.name }}{{ item.suffix }}</div>
      </div>
    </div>
    <!-- 查看群发详情 -->
    <div class="btn_detail mt30" v-if="props.prevType === 1 && info.data.emailSendType === 102">
      <el-button type="primary" @click="lookMassDetail">查看群发详情</el-button>
    </div>
    <!-- 查看回复邮件 -->
    <checkReplayEmail v-if="info.data.replayId" ref="checkReplayEmailRef" :pid="info.data.replayId" :proprev="prevType" />
    <dialogCom v-bind="delDialogProps" ref="delDialog" :customClass="'delDialog'" @submit="deleteSubmit" title="删除">
      <div class="delText flx-center">是否删除？</div>
    </dialogCom>
    <!-- 是否已读 弹框 table-->
    <readSearchDialog ref="readSearchDialogRef" v-model:emailId="emailRecordId"></readSearchDialog>
    <!-- 群发详情 -->
    <massDetailsDialog
      ref="massDetailsDialogRef"
      v-model:emailId="emailRecordId"
      v-model:infoData="info.data"
    ></massDetailsDialog>
  </div>
</template>

<script setup lang="ts">
import dialogCom from "@/components/dialog/index.vue";
import { ref, onMounted } from "vue";
import { CaretBottom } from "@element-plus/icons-vue";
import checkReplayEmail from "@/views/workbench/email/components/checkReplayEmail.vue";
import readSearchDialog from "./components/readSearchDialog.vue";
import massDetailsDialog from "./components/massDetailsDialog.vue";
const emits = defineEmits(["changeactivetype"]);
const { proxy } = getCurrentInstance() as any;
const $ElMessage = proxy.$ElMessage;
import {
  inboxRecordInfo,
  emailRecordInfo,
  inboxRecordDelete,
  emailRecordDelete,
  delEmailRecordInfo,
  delEmailRecordDelete,
  delEmailRecordRecover
} from "@/api/workbench/email";
import { parseTime, downloadRes } from "@/utils";
import { useUserStore } from "@/store/modules/user";
const userStore = useUserStore();
const { userInfo } = storeToRefs(userStore);
const route = useRoute();
const routePath = ref();
routePath.value = route.path.split("/");

interface personFrom {
  id: null | number;
  prevType: null | number;
}
const props = withDefaults(defineProps<Partial<personFrom>>(), {
  id: null,
  prevType: null //0收件，1已发送，3已删除
});

// 查看回复邮件
const checkReplayEmailRef = ref();
const checkReplay = () => {
  checkReplayEmailRef.value?.openDialog();
};

const info = reactive({
  data: {
    title: "",
    replayId: null,
    senderName: "",
    emailRecordId: null,
    pushTime: "",
    content: "",
    emailId: null,
    senderId: "",
    attachs: [
      {
        url: "",
        name: "",
        suffix: ""
      }
    ],
    recipientsName: "",
    recipients: [],
    copysName: "",
    copys: [],
    emailSendType: null,
    inboxRecord: {
      emailId: null
    },
    readNum: "",
    unreadNum: ""
  }
});

const toBack = () => {
  let info = {
    type: props.prevType
  };
  emits("changeactivetype", info);
};

// 回复邮件
const handleReplayEmail = (row: any) => {
  let newinfo = {
    type: 4,
    prevType: props.prevType,
    id: null,
    replayEmail: ""
  };
  if (row === "sender") {
    let obj = {
      title: info.data.title,
      replayId: null,
      recipients: [
        {
          name: info.data.senderName,
          staffId: info.data.senderId
        }
      ]
    };
    if (props.prevType === 0) {
      obj.replayId = info.data.emailId;
    } else if (props.prevType === 1) {
      obj.replayId = info.data.emailRecordId;
    } else {
      obj.replayId = info.data.emailId;
    }
    newinfo.replayEmail = JSON.stringify(obj);
  } else {
    let obj = {
      title: info.data.title,
      replayId: info.data.replayId,
      recipients: [{ name: "", staffId: "" }]
    };
    let newsa: any = [];
    info.data.recipients.map((v: any) => {
      newsa.push({
        name: v.staffName,
        staffId: v.staffId
      });
    });
    obj.recipients = newsa;
    let staffIds = info.data.recipients.map((v: any) => v.staffId);
    if (!staffIds.includes(info.data.senderId)) {
      obj.recipients.push({
        name: info.data.senderName,
        staffId: info.data.senderId
      });
    }
    if (props.prevType === 0) {
      obj.replayId = info.data.emailId;
    } else if (props.prevType === 1) {
      obj.replayId = info.data.emailRecordId;
    } else {
      obj.replayId = info.data.emailId;
    }
    newinfo.replayEmail = JSON.stringify(obj);
  }
  emits("changeactivetype", newinfo);
};

// 删除
const delEmail = () => {
  if (props.id) {
    delDialog.value?.openDialog();
  }
};
const delDialog = ref();
const delDialogProps = { footer: true };
const deleteSubmit = async () => {
  if (props.prevType === 0) {
    inboxRecordDelete({ inboxRecordId: props.id }).then((res: any) => {
      if (res.code === 20000) {
        $ElMessage.success({ message: "删除成功" });
        delDialog.value.dialogVisible = false;
        toBack();
      }
    });
  } else if (props.prevType === 1) {
    emailRecordDelete({ emailRecordId: props.id }).then((res: any) => {
      if (res.code === 20000) {
        $ElMessage.success({ message: "删除成功" });
        delDialog.value.dialogVisible = false;
        toBack();
      }
    });
  } else {
    delEmailRecordDelete({ delEmailRecordId: props.id }).then((res: any) => {
      if (res.code === 20000) {
        $ElMessage.success({ message: "删除成功" });
        delDialog.value.dialogVisible = false;
        toBack();
      }
    });
  }
};

const resetEmail = () => {
  delEmailRecordRecover({ delEmailRecordIds: [props.id] }).then((res: any) => {
    if (res.code === 20000) {
      $ElMessage.success({ message: "恢复成功" });
      toBack();
    }
  });
};
// 收件详情
const getinboxRecordInfo = () => {
  inboxRecordInfo({ inboxRecordId: props.id }).then((res: any) => {
    if (res.code === 20000) {
      info.data = res.data;
      if (res.data.recipients.length > 16) {
        info.data.recipientsName = res.data.recipients.slice(0, 16).map((v: any) => v.staffName);
      } else {
        info.data.recipientsName = res.data.recipients.map((v: any) => v.staffName);
      }
      if (res.data.copys) {
        if (res.data.copys.length > 16) {
          info.data.copysName = res.data.copys.slice(0, 16).map((v: any) => v.staffName);
        } else {
          info.data.copysName = res.data.copys.map((v: any) => v.staffName);
        }
      }
    }
  });
};
// 发件、草稿详情
const getemailRecordInfo = () => {
  emailRecordInfo({ emailRecordId: props.id }).then((res: any) => {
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
      if (res.data.copys) {
        if (res.data.copys.length > 16) {
          info.data.copysName = res.data.copys.slice(0, 16).map((v: any) => v.staffName);
        } else {
          info.data.copysName = res.data.copys.map((v: any) => v.staffName);
        }
      }
    }
  });
};
// 回收站详情
const getdelEmailRecordInfo = () => {
  delEmailRecordInfo({ delEmailRecordId: props.id }).then((res: any) => {
    if (res.code === 20000) {
      if (res.data.EmailTypeIntro === "收件") {
        info.data = res.data.inboxRecord;
        if (res.data.attachs) {
          info.data.attachs = res.data.inboxRecord.attachs;
        } else {
          info.data.attachs = [
            {
              url: "",
              name: "",
              suffix: ""
            }
          ];
        }
        if (res.data.inboxRecord.recipients.length > 16) {
          let arr = res.data.inboxRecord.recipients.splice(0, 16);
          info.data.recipientsName = arr.map((v: any) => v.staffName);
        } else {
          info.data.recipientsName = res.data.inboxRecord.recipients.map((v: any) => v.staffName);
        }
      } else {
        info.data = res.data.emailRecord;
        let name: any = userInfo.value.name;
        info.data.senderName = name;
        if (res.data.attachs) {
          info.data.attachs = res.data.emailRecord.attachs;
        } else {
          info.data.attachs = [
            {
              url: "",
              name: "",
              suffix: ""
            }
          ];
        }
        if (res.data.emailRecord.recipients.length > 16) {
          let arr = res.data.emailRecord.recipients.splice(0, 16);
          info.data.recipientsName = arr.map((v: any) => v.staffName);
        } else {
          info.data.recipientsName = res.data.emailRecord.recipients.map((v: any) => v.staffName);
        }
      }
    }
  });
};
// 0915 站内信 已读弹框
const readSearchDialogRef = ref();
const emailRecordId = ref(null);
const openReadDialog = () => {
  if (props.prevType === 1) {
    emailRecordId.value = info.data.emailRecordId;
    nextTick(() => {
      readSearchDialogRef.value?.openDialog();
    });
  }
};
// 0915 群发详情弹框
const massDetailsDialogRef = ref();
const lookMassDetail = () => {
  emailRecordId.value = info.data.emailRecordId;
  nextTick(() => {
    massDetailsDialogRef.value?.openDialog();
  });
};
onMounted(() => {
  if (props.id && props.prevType === 0) {
    getinboxRecordInfo();
  } else if (props.id && props.prevType === 1) {
    getemailRecordInfo();
  } else if (props.id && props.prevType === 3) {
    getdelEmailRecordInfo();
  }
});

// 下载
const downFile = (item: any) => {
  let nameSuffix = item.url.split(".")[item.url.split(".").length - 1];
  console.log(nameSuffix, "nameSuffix");
  downloadRes(item.url, item.name + "." + nameSuffix);
};
//
</script>
<style scoped lang="scss">
.emailDetail {
  width: 100%;
  height: 100%;
  padding: 10px 10px;
  .color-000 {
    color: #000;
  }
  .color-primary {
    color: #004a9a;
  }
  .w50 {
    width: 50px;
  }
  .font {
    font-family: PingFangSC, PingFang SC;
    font-weight: 500;
  }
  .pd-ver {
    padding: 5px 0;
    line-height: 12px;
  }
  :deep(.el-textarea__inner) {
    background: #f9f9f9;
    color: #333;
  }
  .recipients {
    cursor: pointer;
    align-items: center;
    .name:hover {
      color: #004a9a;
    }
  }
  .message_read {
    align-items: center;
    .unread,
    .unreadNum {
      color: #ee5d55;
    }
    .readNum,
    .read {
      color: #004a9a;
    }
  }
  .icon-back {
    width: 26px;
    height: 26px;
    background: #ffffff;
    border-radius: 4px;
    border: 1px solid #e9e9e9;
    cursor: pointer;
  }
  .reply {
    width: 79px;
    height: 30px;
    border-radius: 15px;
    color: #fff;
    text-align: center;
    line-height: 30px;
    margin-left: 14px;
  }
  .del-button {
    width: 79px;
    height: 30px;
    line-height: 28px;
    border: 1px solid #2e65df;
    color: #2e65df;
    background: #ffffff;
    font-size: 14px;
    border-radius: 15px;
    margin-left: 10px;
    text-align: center;
    cursor: pointer;
  }
  .email-info {
    width: 100%;
    background: #edf3f9;
    border-radius: 6px;
    margin-top: 10px;
    padding: 7px 20px;
  }
  .email-con {
    font-size: 14px;
    color: #333333;
    height: 470px;
    margin-top: 16px;
    overflow-y: auto;
    padding: 0px 10px;
    text-align: justify;
  }
  .emailSendType {
    padding: 0px;
  }
  .email-file {
    height: 120px;
    margin-top: 10px;
    overflow-y: auto;
    .file {
      width: 100%;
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
}
</style>
