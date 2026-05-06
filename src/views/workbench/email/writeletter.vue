<template>
  <!-- flex-direction-c -->
  <div class="writeletter flex-box flex1">
    <div class="write-left flex-box flex-direction-c">
      <div class="flx-justify-between mb10">
        <div class="font font16 writeText">{{ writeType === 1 ? "写信" : "个性群发" }}</div>
        <el-button class="" @click="individualitySend" v-if="writeType === 1">个性群发</el-button>
      </div>

      <div class="write-con flex1">
        <!-- 收件 -->
        <div class="flex-box flex-ver-v mb10">
          <div class="font mw40 color-333 font14 mr10">收件人</div>
          <div
            class="flex1 con-r flex-box flex-between flex-ver-v"
            @click="dialogType = 'shou'"
            :class="dialogType === 'shou' ? 'selectBor' : ''"
          >
            <div class="maxh150 flx-align-center">
              <el-tag
                v-for="(tag, index) in shous"
                :key="tag.staffId"
                class="mr6 mb6"
                closable
                :disable-transitions="false"
                @close="handleClose(index, 'shou')"
              >
                {{ tag.name }}
              </el-tag>
              <!-- 0915 -->
              <div v-if="writeType === 2" class="file_name mb6">{{ post.table.fileUrl?.name }}</div>
            </div>
            <div class="clear flex-box flex-ver" v-if="writeType === 1">
              <svgIcon @click="showDialog('shou')" class="pointer color-par" icon-class="icon-tongxunlu"></svgIcon>
            </div>
          </div>
        </div>
        <!-- 0915 重新导入 -->
        <div class="carbonCopy font ml60 mb10" v-if="writeType === 2" @click="individualitySend">重新导入</div>
        <!-- 抄送 -->
        <div class="flex-box flex-ver-v mb10" v-if="post.table.addCC">
          <div class="font mw40 color-333 font14 mr10">抄送</div>
          <div
            class="flex1 con-r flex-box flex-between flex-ver-v"
            @click="dialogType = 'chao'"
            :class="dialogType === 'chao' ? 'selectBor' : ''"
          >
            <div class="maxh150">
              <el-tag
                v-for="(tag, index) in chaos"
                :key="tag.staffId"
                class="mr6 mb6"
                closable
                :disable-transitions="false"
                @close="handleClose(index, 'chao')"
              >
                {{ tag.name }}
              </el-tag>
            </div>
            <div class="clear flex-box flex-ver">
              <svgIcon @click="showDialog('chao')" class="pointer color-par" icon-class="icon-tongxunlu"></svgIcon>
            </div>
          </div>
        </div>
        <div class="carbonCopy font ml60 mb10" @click="changeCC">{{ post.table.addCC ? "取消抄送" : "添加抄送" }}</div>
        <!-- 主题 -->
        <div class="flex-box flex-ver-v mb10">
          <div class="font mw40 color-333 font14 mr10">主题</div>
          <el-input class="con-title" v-model="post.table.title" maxlength="100" placeholder="请输入主题" />
          <div v-if="replayemail !== ''" @click="checkReplay" class="w100r carbonCopy font">查看回复邮件</div>
        </div>
        <!-- 附件 -->
        <div class="flex-box flex-ver-v mb10">
          <div class="font mw40 color-333 font14 mr10"></div>
          <div class="Operation flex1">
            <!-- <div class="flex-box"> -->
            <UploadFileEmail :text="'添加附件'" :imgUrl="fujian" v-model:list="post.table.attachs" :size="50" />
          </div>
        </div>
        <!-- 正文 -->
        <div class="flex-box flex-ver-v mb10">
          <div class="font mw40 color-333 font14 mr10">正文</div>
          <div class="flex1">
            <el-input
              v-model="post.table.content"
              class="write-text"
              :rows="18"
              type="textarea"
              :placeholder="writeType === 1 ? '请输入正文' : '以下内容为表格文件中数据'"
              :disabled="writeType === 2"
            />
          </div>
        </div>
      </div>
      <!-- 0915 写信 -->
      <div class="write-button mt10 flex-box" v-if="writeType === 1">
        <el-button type="primary" @click="toSend(1)" class="wr-bt font">发送</el-button>
        <el-button @click="saveDraft" class="wr-bt font">存草稿</el-button>
        <el-button @click="closeWrite" class="wr-bt font">关闭</el-button>
      </div>
      <!-- 0915 个性群发 -->
      <div class="write-button mt10 flex-box" v-else>
        <div class="wr-bt font parimay" @click="toSend(2)">发送</div>
        <div class="wr-bt font color-333" @click="writeType = 1">返回</div>
      </div>
    </div>
    <!-- 历史联系人 写信 show -->
    <div class="write-right flex-box flex-direction-c" v-if="writeType === 1">
      <div class="font font16 color-333 ml10 mt10">历史联系人</div>
      <div class="flex1 over mt10" v-infinite-scroll="load">
        <noData v-if="historyContacts.length === 0"></noData>
        <div v-else v-for="item in historyContacts" :key="item.staffId" @click="addShousList(item)" class="his-name">
          {{ item.contactName }}
        </div>
      </div>
    </div>
    <!-- 收件 -->
    <emailPersonAdd @staffinfo="staffInfo" :showCheckd="true" :personList="personList" ref="personAddRef" />
    <!-- 抄送 -->
    <emailCopyPersonAdd
      v-if="post.table.addCC"
      @staffinfo="staffCopyInfo"
      :showCheckd="true"
      :personList="personCopyList"
      ref="personCopyRef"
    />
    <!-- 查看回复邮件 -->
    <checkReplayEmail v-if="replayId" ref="checkReplayEmailRef" :pid="replayId" :proprev="prevType" />
    <!-- 个性群发 -->
    <massInformationDialog ref="massInformationRef" @on-change-mass="onChangeMass"></massInformationDialog>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted } from "vue";
import { deepClone, setVal } from "@/utils";
import noData from "@/components/noData/index.vue";
import { useRoute } from "vue-router";
const { proxy } = getCurrentInstance() as any;
const $ElMessage = proxy.$ElMessage;
import { useUserStore } from "@/store/modules/user";
const userStore = useUserStore();
const { userInfo } = storeToRefs(userStore);
import {
  emailRecordPush,
  emailRecordAdd,
  recentContactList,
  emailRecordInfo,
  emailRecordEdit,
  emailRecordAddGroup
} from "@/api/workbench/email";
import UploadFileEmail from "@/components/uploadEmail/UploadFileEmail.vue";
import checkReplayEmail from "@/views/workbench/email/components/checkReplayEmail.vue";
import emailPersonAdd from "@/views/workbench/email/components/emailPersonAdd.vue";
import emailCopyPersonAdd from "@/views/workbench/email/components/emailPersonAdd.vue";
import massInformationDialog from "./components/massInformationDialog.vue";
const router = useRouter();

const emits = defineEmits(["changeactivetype"]);
const route = useRoute();
const routePath = ref();
routePath.value = route.path.split("/");
//0915
// 写信1  个性群发2
const writeType = ref(1);
const massInformationRef = ref();
interface propsFrom {
  id: null | number;
  prevType: null | number;
  replayemail: string;
}
const props = withDefaults(defineProps<Partial<propsFrom>>(), {
  id: null,
  prevType: null,
  replayemail: ""
});
// console.log(props.id, "idididididi");
// console.log(props.prevType, "prevType");
// console.log(props.replayemail, "replayEmailreplayEmail");

const fujian = ref(new URL("@/assets/workbench/email/fujian.png", import.meta.url).href);
const replayId = ref();

const changeCC = () => {
  chaos.value.length = 0;
  post.table.addCC = !post.table.addCC;
};
interface personFromType {
  name: string;
  staffId: number;
}
const shous = ref<personFromType[]>([]);
const chaos = ref<personFromType[]>([]);
const post = reactive({
  table: {
    recipientIds: "", //收件人id
    copyIds: "", // 抄送人id
    title: "", //主题
    replayId: "", //回复邮件id
    addCC: false,
    attachs: [], //附件
    content: "", //内容
    senderId: userInfo.value.staffId, //发件人id
    //0915
    inboxRecordList: [],
    fileUrl: {
      name: "",
      url: "",
      fileSize: ""
    }
  }
});
const handleClose = (index: number, type: string) => {
  if (type === "shou") {
    shous.value.splice(index, 1);
  } else {
    chaos.value.splice(index, 1);
  }
  dialogType.value = type;
};

// 发送
const toSend = async (val: number) => {
  let params = deepClone(post.table);
  if (shous.value.length === 0) {
    $ElMessage.warning({ message: "请选择收信人" });
    return;
  }
  if (params.title === "") {
    $ElMessage.warning({ message: "请输入主题" });
    return;
  }
  params.recipientIds = shous.value.map((v: any) => v.staffId);
  if (chaos.value.length > 0) {
    params.copyIds = chaos.value.map((v: any) => v.staffId);
  }
  // 0915
  if (val === 1) {
    let res = await emailRecordPush(params);
    if (res.code === 20000) {
      $ElMessage.success({ message: "发送成功" });
      messageRefresh(params);
    }
  } else {
    let res = await emailRecordAddGroup(params);
    if (res.code === 20000) {
      $ElMessage.success({ message: "发送成功" });
      messageRefresh(params);
    }
  }
};
//发送成功 收件箱 消息新增
const messageRefresh = (params: any) => {
  if (params.recipientIds.includes(userInfo.value.staffId) || params.copyIds.includes(userInfo.value.staffId)) {
    userStore.inboxUnReadNumber = Number(userStore.inboxUnReadNumber) + 1;
  }
  if (route.query.staffId) {
    router.push({
      path: "/workbench/email"
    });
    return;
  }
  let info = { type: 1 };
  emits("changeactivetype", info);
};
// 草稿
const saveDraft = () => {
  let params = deepClone(post.table);
  params.recipientIds = shous.value.map((v: any) => v.staffId);
  if (chaos.value.length > 0) {
    params.copyIds = chaos.value.map((v: any) => v.staffId);
  }
  if (props.id) {
    params.emailRecordId = props.id;
    emailRecordEdit(params).then((res: any) => {
      if (res.code === 20000) {
        $ElMessage.success({ message: "草稿保存成功" });
        let info = { type: 2 };
        emits("changeactivetype", info);
      }
    });
  } else {
    emailRecordAdd(params).then((res: any) => {
      if (res.code === 20000) {
        $ElMessage.success({ message: "草稿保存成功" });
        let info = { type: 2 };
        emits("changeactivetype", info);
      }
    });
  }
};
//关闭
const closeWrite = () => {
  let info = { type: props.prevType };
  emits("changeactivetype", info);
};

// 草稿详情
const getemailRecordInfo = () => {
  emailRecordInfo({ emailRecordId: props.id }).then((res: any) => {
    if (res.code === 20000) {
      if (res.data.recipientIds.length > 0) {
        let arr: any = [];
        res.data.recipients.map((v: any) => {
          arr.push({
            name: v.staffName,
            staffId: v.staffId
          });
        });
        shous.value = arr;
        personList.value = arr;
      }
      if (res.data.copys) {
        let arr: any = [];
        res.data.copys.map((v: any) => {
          arr.push({
            name: v.staffName,
            staffId: v.staffId
          });
        });
        chaos.value = arr;
        personCopyList.value = arr;
      }
      setVal(post.table, res.data);
      if (res.data.copyIds) {
        post.table.addCC = res.data.copyIds.length > 0;
      }
    }
  });
};

// 弹框
const personAddRef = ref();
const personCopyRef = ref();
const dialogType = ref("shou");
const personList: any = ref([]);
const personCopyList: any = ref([]);
const showDialog = (type: string) => {
  dialogType.value = type;
  if (type === "shou") {
    personList.value = shous.value;
    personAddRef.value?.openDialog();
  } else {
    personCopyList.value = chaos.value;
    personCopyRef.value?.openDialog();
  }
};
const staffInfo = (val: any) => {
  shous.value = val.value;
};
const staffCopyInfo = (val: any) => {
  chaos.value = val.value;
};
// 最近联系人
interface historyContacts {
  contactName: string;
  staffId: number;
}
const historyContacts = ref<historyContacts[]>([]);
const copyHistoryContacts = ref<historyContacts[]>([]);
const titleInput = ref();

const addShousList = (item: any) => {
  console.log(dialogType.value, "dialogType.value");
  if (dialogType.value === "shou") {
    if (shous.value.length === 0) {
      shous.value.push({
        name: item.contactName,
        staffId: item.contactId
      });
    } else {
      let ids = shous.value.map((v: any) => v.staffId);
      if (!ids.includes(item.contactId)) {
        shous.value.push({
          name: item.contactName,
          staffId: item.contactId
        });
      }
    }
    personList.value = shous.value;
  } else {
    if (chaos.value.length === 0) {
      chaos.value.push({
        name: item.contactName,
        staffId: item.contactId
      });
    } else {
      let ids = chaos.value.map((v: any) => v.staffId);
      if (!ids.includes(item.contactId)) {
        chaos.value.push({
          name: item.contactName,
          staffId: item.contactId
        });
      }
    }
    personList.value = chaos.value;
  }
};

const loadPage = ref(1);
const total = ref(0);
const load = () => {
  loadPage.value = loadPage.value + 1;
  recentContactList({ page: loadPage.value, size: 20, search: titleInput.value }).then((res: any) => {
    res.data.array.map((v: any) => {
      historyContacts.value.push(v);
    });
  });
};
const getrecentContactList = () => {
  recentContactList({ page: loadPage.value, size: 20, search: titleInput.value }).then((res: any) => {
    historyContacts.value = res.data.array;
    total.value = res.data.totalSize;
    copyHistoryContacts.value = res.data.array;
  });
};
// 查看回复邮件
const checkReplayEmailRef = ref();
const checkReplay = () => {
  checkReplayEmailRef.value?.openDialog();
};
// 0915 个性群发
const individualitySend = () => {
  // writeType.value = 2;
  nextTick(() => {
    massInformationRef.value?.openDialog();
  });
};

//0915 个性群发 模版回显
const onChangeMass = (res: any) => {
  writeType.value = 2;
  // 赋值
  post.table.content = "";
  shous.value = [];
  res.data?.map((item: any) => {
    shous.value.push({
      name: item.recipientName,
      staffId: item.recipientId
    });
  });
  post.table.content = res.data[0]?.content;
  post.table.content += "\n" + "以上为文件内容自动填充";
  post.table.fileUrl = { fileSize: res.size, url: res.url, name: "( 文件：" + res.name + " )" };
  post.table.inboxRecordList = res.data || [];
};
onMounted(() => {
  getrecentContactList();
  if (props.id) {
    getemailRecordInfo();
  }
  if (props.replayemail) {
    let replayCon = JSON.parse(props.replayemail);
    shous.value = replayCon.recipients;
    replayId.value = replayCon.replayId;
    post.table.replayId = replayCon.replayId;
    personList.value = replayCon.recipients;
    post.table.title = `回复：${replayCon.title}`;
  } else {
    replayId.value = null;
  }
  if (route.query.staffId) {
    shous.value.push({
      name: route.query.name as string,
      staffId: Number(route.query.staffId)
    });
  }
});
</script>
<style></style>
<style scoped lang="scss">
.write-text ::-webkit-scrollbar {
  display: none !important;
}
.writeletter {
  border-radius: 6px;
  background: #f2f4f7;
  overflow-y: auto;
  .font {
    font-family: PingFangSC, PingFang SC;
    font-weight: 500;
  }
  .write-left {
    flex: 1;
    border-radius: 6px;
    padding: 10px 20px;
    background: #fff;
    .writeText {
      color: #000;
    }
    .write-con {
      overflow-y: auto;
      .mw40 {
        min-width: 40px;
        text-align: right;
      }
      .w100r {
        width: 100px;
        text-align: right;
      }
      .selectBor {
        border: 0.5px solid #004a9a;
        box-sizing: border-box;
      }
      .con-r {
        min-height: 30px;
        background: #f9f9f9;
        padding: 6px 6px 0px 6px;
        border-radius: 4px;
        .maxh150 {
          max-height: 150px;
          overflow-y: auto;
          flex-wrap: wrap;
          .file_name {
            font-size: 12px;
            font-weight: 400;
            color: #999;
          }
        }
        .clear {
          min-width: 30px;
          margin-bottom: 6px;
        }
      }
      :deep(.con-title .el-input__wrapper) {
        box-shadow: none;
        background: #f9f9f9;
      }
      .carbonCopy {
        cursor: pointer;
        color: #2e65df;
        font-size: 12px;
      }
      .Operation {
        background: #f9f9f9;
        border-radius: 4px;
        padding: 8px 10px;
      }

      .file-class {
        padding: 8px 10px;
        background: #e5edff;
        margin-bottom: 4px;
        .file-upload-img {
          width: 14px;
          height: 14px;
        }
        .fileManage {
          min-width: 20px;
        }
      }
    }

    :deep(.write-text .el-textarea__inner) {
      box-shadow: none;
      background: #f9f9f9;
      color: #333;
    }
    .write-button {
      .wr-bt {
        width: 83px;
        height: 30px;
        border: 1px solid #cccccc;
        border-radius: 4px;
        font-size: 14px;
        text-align: center;
        margin-right: 10px;
        line-height: 28px;
        cursor: pointer;
      }
      .parimay {
        background: #2e65df;
        color: #fff;
      }
    }
  }
  .write-right {
    width: 249px;
    height: 100%;
    margin-left: 10px;
    border-radius: 6px;
    background: #fff;
    .over {
      overflow: hidden;
      overflow-y: auto;
    }
    .his-name {
      width: 100%;
      height: 47px;
      font-size: 12px;
      font-family: PingFangSC, PingFang SC;
      font-weight: 500;
      color: rgba(0, 0, 0, 0.88);
      padding: 14px 20px;
      cursor: pointer;
      &:hover {
        background: #f0f2f5;
      }
    }
    .his-ac {
      background: #f0f2f5;
    }
  }
}
</style>
