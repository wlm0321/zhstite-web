<!--
 * @Author: zhangdi mkdeeee@gmail.com
 * @Date: 2023-09-14 15:45:09
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-07-15 16:01:24
 * @FilePath: \ztportal-web\src\views\workbench\fileMessage\fileMessageInfo.vue
 * @Description: 这是默认设置,请设置`customMade`, 打开koroFileHeader查看配置 进行设置: https://github.com/OBKoro1/koro1FileHeader/wiki/%E9%85%8D%E7%BD%AE
-->
<template>
  <div id="file-detail" class="flex-box flex-direction-c">
    <div class="file_header flex-box flex-between flex-ver-v">
      <div class="breadcrumb-box">
        <breadcrumb class="flex-box" :breadcrumbList="breadcrumbList" :breadcrumbTitle="breadcrumbTitle" @tab-back="tabBack">
        </breadcrumb>
      </div>
      <div class="flex-box">
        <!-- （0否1是） -->
        <el-dropdown>
          <el-button class="default_btn mr10" v-if="info?.copy === 1">复制</el-button>
          <template #dropdown>
            <el-dropdown-menu>
              <el-dropdown-item @click="OriginalCopy('OriBtn')" class="OriBtn">原文复制</el-dropdown-item>
              <el-dropdown-item class="textBtn" @click="OriginalCopy('textBtn')">仅文本复制</el-dropdown-item>
            </el-dropdown-menu>
          </template>
        </el-dropdown>
        <el-button v-if="state.table.total > 0" @click="downloadFiles" type="default"
          >附件下载<span>({{ state.table.total }})</span></el-button
        >
      </div>
    </div>
    <el-watermark class="flex-box flex1" style="overflow-y: auto" :content="config.content" :font="config.font">
      <div class="detail flex-box flex1 flex-direction-c">
        <!-- <div :class="info.fileNoticeType == '103' ? 'title red' : 'title'">{{ info.title }}</div> -->
        <div style="word-break: break-all user-select; text-align: justify" v-html="info.content"></div>
        <!-- <div class="name user-select">
          <div>{{ info.publishOrganizeName }}</div>
          <div>{{ parseTime(info.publishTime, "{y}.{m}.{d}") }}</div>
        </div> -->
        <div v-if="1 > 2" class="annex">
          附件：
          <div class="flex-box flex-ver-v mt15" v-for="(item, index) in info.file" :key="index" @click="downFile(item)">
            <img src="https://test-bucket.zhihanyun.com/portal/fileMessageFujian.png" alt="" />
            <div class="color">{{ item.name }}</div>
          </div>
        </div>
      </div>
    </el-watermark>
    <dialogCom v-bind="fileProps" ref="fileRef">
      <div class="mb10"><el-button type="default" @click="downloadModelFunction">打包下载</el-button></div>
      <t-layout-page>
        <t-layout-page-item>
          <t-table :table="state.table" :columns="state.table.columns">
            <template #size="{ scope }">
              <div class="flex-box">
                <div class="text-ellipsis">{{ filterUnit(scope?.row.fileSize || 0) }}</div>
              </div>
            </template>
          </t-table>
        </t-layout-page-item>
      </t-layout-page>
    </dialogCom>
    <dialogCom v-bind="fileProps" ref="fileRef">
      <div class="mb10"><el-button type="default" @click="downloadModelFunction">打包下载</el-button></div>
      <t-layout-page>
        <t-layout-page-item>
          <t-table :table="state.table" :columns="state.table.columns">
            <template #size="{ scope }">
              <div class="flex-box">
                <div class="text-ellipsis">{{ filterUnit(scope?.row.fileSize || 0) }}</div>
              </div>
            </template>
          </t-table>
        </t-layout-page-item>
      </t-layout-page>
    </dialogCom>
    <dialogCom v-bind="docxProps" ref="docxRef">
      <vue-office-docx
        :src="priviewURL"
        style="height: 80vh"
        @rendered="renderedHandler"
        @error="errorHandler"
        v-if="priviewURL.includes('docx')"
      />
      <vue-office-excel
        v-if="priviewURL.includes('xlsx')"
        :src="priviewURL"
        :options="options"
        style="height: 80vh"
        @rendered="renderedHandler"
        @error="errorHandler"
      />
      <vue-office-pdf
        v-if="priviewURL.includes('pdf')"
        :src="priviewURL"
        style="height: 80vh"
        @rendered="renderedHandler"
        @error="errorHandler"
      />
      <div class="flex-box flex-ver">
        <img
          :src="priviewURL"
          alt=""
          style="height: 80vh; object-fit: scale-down"
          v-if="priviewURL.includes('png') || priviewURL.includes('jpg') || priviewURL.includes('jpeg')"
        />
      </div>
    </dialogCom>
  </div>
</template>

<script setup lang="ts">
//引入VueOfficeDocx组件
import VueOfficeDocx from "@vue-office/docx";
//引入相关样式
import "@vue-office/docx/lib/index.css";
//引入VueOfficeExcel组件
import VueOfficeExcel from "@vue-office/excel";
//引入相关样式
import VueOfficePdf from "@vue-office/pdf";
import ClipboardJS from "clipboard";
import "@vue-office/excel/lib/index.css";
import { ref } from "vue";
import router from "@/router";
import dialogCom from "@/components/dialog/index.vue";
import { fileMessageInfo } from "@/api/workbench/file";
import { downloadRes, exportStatement } from "@/utils/index";
import { download } from "@/api/index";
import { filterUnit } from "@/utils";
import { useUserStore } from "@/store/modules/user";
import { onMounted } from "vue";
import JSZip from "jszip";
import FileSaver from "file-saver";
import axios from "axios";
const route = useRoute();
const routePath = ref();
routePath.value = route.path.split("/");
const userStore = useUserStore();
const { userInfo } = storeToRefs(userStore);

const breadcrumbTitle = ref("");
const breadcrumbList: any = ref([]);
const tabBack = () => {
  router.push(breadcrumbList.value[0].path);
};

let info = ref({
  copy: null,
  introduction: "",
  title: "",
  content: "",
  publishTime: "",
  fileNoticeType: "",
  publishOrganizeName: "",
  file: [{ name: "" }]
});

const fileNoticeId = useRoute();
const homeIndex = ref();
homeIndex.value = fileNoticeId.query.homeIndex;
const getInfo = async () => {
  const res = await fileMessageInfo(fileNoticeId.query);
  info.value = res.data;
  state.table.data = res.data?.file;
  state.table.total = res.data?.file?.length || 0;
  if (route.query.isBackend) {
    breadcrumbList.value = reactive([
      { name: "文件通知", path: `/${routePath.value[1]}/fileMessage` },
      { name: "后台管理", path: `/${routePath.value[1]}/fileMessage/fileMessageEdit` },
      { name: info.value.title, path: "" }
    ]);
  } else {
    breadcrumbList.value = reactive([
      { name: "文件通知", path: `/${routePath.value[1]}/fileMessage` },
      { name: info.value.title, path: "" }
    ]);
  }
};
const config = reactive({
  content: `${userInfo.value.name} 中天控股`,
  font: {
    fontSize: 16,
    color: "rgba(51, 51, 51, 0.08)",
    fontFamily: "Vedana"
  }
});
const { proxy } = getCurrentInstance() as any;
const $ElMessage = proxy.$ElMessage;
const downloadModelFile: any = ref([]);
const downloadModelFunction = () => {
  downloadModelFile.value = [];
  state.table.data.map((item: any) => {
    downloadModelFile.value.push(item.url);
  });
  console.log(downloadModelFile.value);
  let zip = new JSZip();
  let promises: any = [];
  downloadModelFile.value.forEach((item: any) => {
    const promise = getFile(item).then((data: any) => {
      // 下载文件, 并存成ArrayBuffer对象
      const file_name = item.slice(item.lastIndexOf("/") + 1); // 获取文件名
      zip.file(file_name, data, { binary: true }); // 逐个添加文件
    });

    promises.push(promise);
  });
  Promise.all(promises)
    .then(() => {
      zip.generateAsync({ type: "blob" }).then((content: any) => {
        console.log(content);
        FileSaver.saveAs(content, "批量下载.zip"); // 利用file-saver保存文件
      });
    })
    .catch(res => {
      // alert("文件压缩失败");
      console.log(res, "文件压缩失败----");
    });
};
const getFile = (url: any) => {
  return new Promise((resolve, reject) => {
    axios({
      method: "get",
      url,
      responseType: "arraybuffer"
    })
      .then(data => {
        resolve(data.data);
      })
      .catch(error => {
        console.log(error, "error");
        $ElMessage.error({ message: "文件未找到！" });
        reject(error.toString());
      });
  });
};

//复制
const OriginalCopy = async (btn: any) => {
  if (btn === "textBtn") {
    const content = info.value.content;
    const parser = new DOMParser();
    const doc = parser.parseFromString(content, "text/html");
    const textContent: any = doc.body.textContent || doc.documentElement.textContent || doc.body.innerText;
    const clipboard = new ClipboardJS(`.${btn}`, {
      text() {
        return textContent;
      }
    });
    clipboard.on("success", () => {
      $ElMessage.success({ message: "复制成功" });
    });
    clipboard.on("error", () => {
      $ElMessage.error({ message: "复制失败" });
    });
  } else {
    const content = info.value.content;
    const blob = new Blob([content], { type: "text/html" });
    const clipboardItem = new ClipboardItem({ "text/html": blob });
    try {
      await navigator.clipboard.write([clipboardItem]);
      $ElMessage.success({ message: "复制成功" });
    } catch (error) {
      $ElMessage.error({ message: "复制失败" });
    }
  }
};
const downloadFiles = () => {
  reasonTFormDemo.value?.clearValidate();
  fileRef.value.dialogVisible = true;
};
const docxRef = ref();
const options = ref({
  xls: false, //预览xlsx文件设为false；预览xls文件设为true
  minColLength: 0, // excel最少渲染多少列，如果想实现xlsx文件内容有几列，就渲染几列，可以将此值设置为0.
  minRowLength: 0, // excel最少渲染多少行，如果想实现根据xlsx实际函数渲染，可以将此值设置为0.
  // widthOffset: 10, //如果渲染出来的结果感觉单元格宽度不够，可以在默认渲染的列表宽度上再加 Npx宽
  // heightOffset: 10, //在默认渲染的列表高度上再加 Npx高
  beforeTransformData: (workbookData: any) => {
    return workbookData;
  }, //底层通过exceljs获取excel文件内容，通过该钩子函数，可以对获取的excel文件内容进行修改，比如某个单元格的数据显示不正确，可以在此自行修改每个单元格的value值。
  transformData: (workbookData: any) => {
    return workbookData;
  } //将获取到的excel数据进行处理之后且渲染到页面之前，可通过transformData对即将渲染的数据及样式进行修改，此时每个单元格的text值就是即将渲染到页面上的内容
});
const priviewURL = ref("");
const renderedHandler = () => {};
const errorHandler = () => {};
const exportNotify = ref(); // Notification 通知
let exportTimer = ref(); //定时开关

const downFile = (item: any) => {
  let params = {
    fileUrl: item.url,
    fileName: item.name,
    type: 102
  };
  download(params).then((res: any) => {
    if (res.code === 20000) {
      exportNotify.value = exportStatement("提示", "warning", true, 2000, closeExport, "bottom-right", "正在下载中");
      exportTimer.value = setTimeout(async () => {
        downloadRes(res.data.downloadUrl, res.data.fileName + "." + res.data.suffix);
      }, 200);
      // const link = document.createElement("a");
      // fetch(res.data.downloadUrl)
      //   .then(res => res.blob())
      //   .then(blob => {
      //     link.href = URL.createObjectURL(blob);
      //     // 下载文件的名称及文件类型后缀
      //     link.download = res.data.fileName;
      //     document.body.appendChild(link);
      //     link.click();
      //     //在资源下载完成后 清除 占用的缓存资源
      //     window.URL.revokeObjectURL(link.href);
      //     document.body.removeChild(link);
      //   });
    }
  });
};
const viewFile = (item: any) => {
  let suffix = [".docx", ".xlsx", ".pdf", ".png", ".jpg", ".jpeg"];
  let urlSuffix = suffix.findIndex((val: any) => val === item.suffix);
  if (urlSuffix > -1) {
    priviewURL.value = item.url;
    nextTick(() => {
      docxRef.value.openDialog();
    });
  } else {
    window.open("https://view.officeapps.live.com/op/view.aspx?src=" + encodeURIComponent(item.url));
  }
  // window.open("http://www.pfile.com.cn/api/profile/onlinePreview?url=" + encodeURIComponent(item.url));
};
const closeExport = () => {
  exportNotify.value.close();
  clearInterval(exportTimer.value);
};

const fileRef = ref();
const fileProps = ref({ title: "文件预览", footer: false, width: "800px" });
const docxProps = ref({ title: "文件预览", footer: false, width: "80%" });
const reasonTFormDemo: any = ref<HTMLElement | null>(null);
let state: any = reactive({
  table: {
    total: 0,
    data: [],
    columns: [
      {
        prop: "name",
        label: "文件名"
      },
      {
        prop: "suffix",
        label: "文件类型",
        width: 100
      },
      {
        prop: "fileSize",
        label: "大小",
        width: 100,
        slotName: "size"
      }
    ],
    operator: [
      {
        text: "预览",
        fun: viewFile
      },
      {
        // type: "view",
        text: "下载",
        fun: downFile
      }
    ],
    operatorConfig: {
      width: 100
    }
  }
});

onMounted(() => {
  getInfo();
});
</script>

<style scoped lang="scss">
* {
  user-select: none;
}
#file-detail {
  width: 100%;
  background: #fff;
  height: 100%;
  padding: 20px;
  border-radius: 6px;
  .file_header {
    width: 100%;
    .breadcrumb-box {
      width: 80%;
      overflow: hidden;
      text-overflow: ellipsis;
      white-space: nowrap;
    }
    :deep(.el-breadcrumb) {
      display: flex !important;
    }
    :deep(.breadcrumb) {
      flex-wrap: nowrap;
      padding: 4px 0;
      .el-breadcrumb__item {
        width: auto;
      }
    }
  }
  .icon-back {
    width: 26px;
    height: 26px;
    background: #ffffff;
    border-radius: 4px;
    border: 1px solid #e9e9e9;
  }
  .icon-back:hover {
    background: #f2f2f2;
  }
  .icon-back:active {
    background: #f2f2f2;
  }

  .detail {
    overflow-y: auto;
    padding: 20px;
    flex: 1;
  }
  .tc {
    margin-left: 118px;
  }
  .red {
    color: #ee5d55 !important;
  }

  .title {
    width: 100%;
    text-align: center;
    font-size: 24px;
    font-family: PingFangSC-Medium, PingFang SC;
    font-weight: 500;
    color: #333333;
    line-height: 34px;
    user-select: none;
  }
  .user-select {
    user-select: none;
  }
  .content {
    width: 1151px;
    font-size: 14px;
    font-family: PingFangSC-Medium, PingFang SC;
    font-weight: 500;
    color: #333333;
    line-height: 22px;
    margin-left: 29px;
    user-select: none;
  }

  .name {
    width: 100%;
    font-size: 14px;
    font-family: PingFangSC-Medium, PingFang SC;
    font-weight: 500;
    color: #333333;
    text-align: right;
    margin-top: 30px;
  }
  .annex {
    font-size: 14px;
    font-family: PingFangSC-Medium, PingFang SC;
    font-weight: 500;
    margin-top: 30px;
    color: #333333;
    cursor: pointer;
    .color {
      color: #2e65df;
    }
    img {
      width: 26px;
      height: 26px;
      margin-right: 14px;
    }
  }
  .downloadDialog {
    position: relative;
    .packDownload {
      position: absolute;
      top: 8px;
      left: 100px;
    }
  }
}
</style>
