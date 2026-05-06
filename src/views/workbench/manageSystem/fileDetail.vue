<template>
  <div class="fileDetail w100Per">
    <div class="rightBox flex-box flex-direction-c">
      <!-- 头部 -->
      <div class="box-top flex-box flex-direction-c">
        <div class="rightBox-head flex-box flex-between">
          <div class="left flex-box">
            <div class="title-box flex-box flex-ver-v flex-ver-h-left">
              <div class="icon-back flex-box flex-ver">
                <el-icon class="back" color="#999" @click="tabBack"><ArrowLeft /></el-icon>
              </div>
              <span class="ml8 mt1">{{ detailData.title }}</span>
            </div>
            <div class="time mr20 flex-box flex-ver-v">
              <div class="organizeName mr10 flex-box flex-ver">
                <span>{{ detailData.shortName }}</span>
              </div>
              <div class="createTime">
                <span>
                  {{ parseTime(detailData.createTime, "{y}-{m}-{d}") }}
                </span>
              </div>
            </div>
            <div class="countRead flex-box flex-ver-v">
              <img src="@/assets/manageSystem/viewsNum.png" />
              <span class="ml6 mt3">{{ detailData.countRead }}</span>
            </div>
          </div>
          <div class="right flex-box flex-ver-v flex-ver-h-right">
            <div v-if="isPDF(detailData.managementSystemFile.suffix)" class="page-controls mr20 flex-box flex-ver">
              <!-- <el-button class="mr10">上一页</el-button> -->
              <img class="page-controls-buttons mr10" src="@/assets/manageSystem/previous.png" @click="previousPageClick" />
              <span class="pages flex-box flex-ver mr10">{{ pdfData?.currentPage }}/{{ pdfData?.totalPages }}</span>
              <img class="page-controls-buttons" src="@/assets/manageSystem/next.png" @click="nextPageClick" />
              <div class="zoom-controls flex-box ml35">
                <img class="page-controls-buttons mr20" src="@/assets/manageSystem/zoomOut.png" @click="zoomOutClick" />
                <img class="page-controls-buttons ml20" src="@/assets/manageSystem/zoomIn.png" @click="zoomInClick" />
              </div>
            </div>
            <div class="flex-box">
              <div
                v-if="detailData?.managementSystemFile?.download"
                class="downloadButton mr10 flex-box flex-ver"
                @click="downloadFile"
              >
                <img class="mr6" src="https://test-bucket.zhihanyun.com/portal/1715916599310_download.png" />
                <span class="download">下载</span>
              </div>
              <div v-if="state.table.total > 0" class="annexButton flex-box flex-ver" @click="openAnnex">
                <img class="mr6" src="https://test-bucket.zhihanyun.com/portal/1713858605816_download.png" />
                <span class="annex-text">附件({{ state.table.total }})</span>
              </div>
            </div>
          </div>
        </div>
      </div>
      <div class="file flex-box flex1 flex-ver-h">
        <div v-if="!isPPT(detailData.managementSystemFile.suffix)">
          <div class="file-info flex-box flex-ver-h" v-if="detailData?.managementSystemFile?.url">
            <pdfPreview
              ref="pdfViewRef"
              v-if="isPDF(detailData.managementSystemFile.suffix)"
              :height="'100%'"
              :width="'100%'"
              :url="detailData?.managementSystemFile?.url"
              @data="getPdfData"
            ></pdfPreview>
            <wordPreview
              v-else-if="isWord(detailData.managementSystemFile.suffix)"
              :height="'100%'"
              :width="'100%'"
              :url="detailData?.managementSystemFile?.url"
            ></wordPreview>
          </div>
        </div>

        <div class="file-ppt flex-box" v-if="isPPT(detailData.managementSystemFile.suffix)">
          <pptxPreview :url="detailData?.managementSystemFile?.url"></pptxPreview>
        </div>
      </div>
      <!-- <div class="annex mt10 flex-box flex-direction-c" v-if="1 > 2">
        <span class="annex-tit mb3">附件</span>
        <div class="annexs flex-box flex1 flex-direction-c">
          <div
            class="annex-item mt16 flex-box flex-between"
            v-for="(item, index) in detailData.managementSystemFile.attachments"
            :key="index"
          >
            <img class="annex-img mr14" src="@/assets/manageSystem/annex-xlsx.png" />
            <div class="annex-left flex-box flex-ver-v">
              <img v-if="isWordFile(item.suffix)" class="annex-img mr14" src="@/assets/manageSystem/word.png" />
              <img v-else-if="isPPTFile(item.suffix)" class="annex-img mr14" src="@/assets/manageSystem/ppt.png" />
              <img v-else-if="isPDFFile(item.suffix)" class="annex-img mr14" src="@/assets/manageSystem/pdf.png" />
              <span class="annex-name" @click="toAnnex(item)">{{ item.name + item.suffix }}</span>
            </div>
            <div v-if="detailData.managementSystemFile?.attachDownload == 1">
              <span class="annex-download" @click="downFile(item)">下载</span>
            </div>
          </div>
        </div>
      </div> -->
      <!-- <div class="joinComment mt10">
        <span class="joinComment-tit">参与评论</span>
        <el-input
          v-model="joinComment"
          class="mt16"
          type="textarea"
          placeholder="评论千万条，需要你的发声"
          maxlength="300"
          resize="none"
          show-word-limit
        ></el-input>
        <el-button class="mt16"><span>立即发送</span></el-button>
      </div> -->
      <!-- <div class="comment mt10">
        <span class="comment-tit">评论（21条）</span>
        <div class="comment-list mt27">
          <div class="flex-box">
            <div class="avatar"></div>
            <div class="comment-info">
              <span class="comment-name">张小碗</span>
              <span class="organize">中天控股集团/测试部备份</span>
              <span class="content"
                >今年市场景气度、产品需求都在下滑，还会长期低迷。要丢掉幻想。在这种市场景气度、产品需求低迷的环境下，如何守住底线？这个底线就是不能落后于大势，在行业里人家下降5%，我们下降25%，人家没利润，我们亏了一块，人家小亏，我们大亏，那就活不下去！所以要守住底线，这个底线就是要跑赢大势，跑不赢大势就活不下去。</span
              >
            </div>
            <span class="time">2023/7/23 21:45</span>
          </div>
        </div>
      </div> -->
    </div>
    <dialogCom v-bind="fileProps" ref="fileRef">
      <div v-if="detailData.managementSystemFile.attachDownload === 1" class="mb10">
        <el-button @click="downloadModelFunction" type="default">打包下载</el-button>
      </div>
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
      <img
        :src="priviewURL"
        alt=""
        style="height: 80vh; width: 100%"
        v-if="priviewURL.includes('png') || priviewURL.includes('jpg') || priviewURL.includes('jpeg')"
      />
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
import { parseTime, filterUnit } from "@/utils";
import pdfPreview from "@/components/pdfPreview/index.vue";
import wordPreview from "@/components/wordPreview/index.vue";
import pptxPreview from "@/components/pptxPreview/index.vue";
import { downloadRes, exportStatement } from "@/utils/index";
import JSZip from "jszip";
import FileSaver from "file-saver";
import axios from "axios";
import dialogCom from "@/components/dialog/index.vue";
import { homePageInfo } from "@/api/workbench/manageSystem";
// import { useUserStore } from "@/store/modules/user";
const { proxy } = getCurrentInstance() as any;
const $ElMessage = proxy.$ElMessage;
import { useRouter, useRoute } from "vue-router";
// const userStore = useUserStore();
const router = useRouter();
const route = useRoute();
const tabBack = () => {
  router.push("/workbench/manageSystem");
};
// 附件预览
// const toAnnex = async (item: any) => {
//   let data = {
//     fileName: item.name,
//     fileUrl: item.url,
//     suffix: item.suffix,
//     type: 101
//   };
//   // let res = await download(data);
//   userStore.setUserState("annexPostData", data);
//   nextTick(() => {
//     router.push({ path: "/workbench/manageSystem/pdfView" });
//   });
// };
const priviewURL = ref("");
const renderedHandler = () => {};
const errorHandler = (item: any) => {
  console.log(item);
  console.log("errorHandler");
};

const pdfViewRef = ref();
const pdfData = ref();
const nextPageClick = () => {
  pdfViewRef.value.nextPage();
};
const previousPageClick = () => {
  pdfViewRef.value.previousPage();
};
const zoomOutClick = () => {
  pdfViewRef.value.zoomOut();
};
const zoomInClick = () => {
  pdfViewRef.value.zoomIn();
};
const getPdfData = (data: any): void => {
  pdfData.value = data;
};

const exportNotify = ref(); // Notification 通知
let exportTimer = ref(); //定时开关
const closeExport = () => {
  exportNotify.value.close();
  clearInterval(exportTimer.value);
};
const downloadFile = async () => {
  exportNotify.value = exportStatement("提示", "warning", true, 2000, closeExport, "bottom-right", "正在下载中");
  exportTimer.value = setTimeout(async () => {
    downloadRes(
      detailData.value.managementSystemFile.url,
      detailData.value.managementSystemFile.name + detailData.value.managementSystemFile.suffix
    );
  }, 200);
};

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
const openAnnex = async () => {
  fileRef.value.dialogVisible = true;
};

const managementSystemId = route.query.managementSystemId;
let detailData: any = ref({
  organizeName: "",
  createTime: "",
  title: "",
  countRead: "",
  countComment: "",
  managementSystemFile: {
    attachments: [
      {
        name: "",
        suffix: "",
        url: ""
      }
    ],
    suffix: "",
    url: ""
  }
});

const isPDF = (suffix: any) => {
  return [".pdf"].includes(suffix.toLowerCase());
};
const isWord = (suffix: any) => {
  return [".doc", ".docx"].includes(suffix.toLowerCase());
};
const isPPT = (suffix: any) => {
  return [".ppt", ".pptx"].includes(suffix.toLowerCase());
};
const getHomePageInfo = async () => {
  let res = await homePageInfo({ managementSystemId: managementSystemId });
  if (res.code === 20000) {
    detailData.value = res.data;
    state.table.data = res.data.managementSystemFile?.attachments;
    state.table.total = res.data.managementSystemFile?.attachments?.length || 0;
    if (res.data.managementSystemFile.attachDownload === 1) {
      state.table.data = state.table.data.map((item: any) => {
        return {
          ...item,
          annexDownload: 1
        };
      });
    }
  }
};

// 参与评论
// const joinComment = ref();
// const isWordFile = (suffix: any) => {
//   // 判断文件后缀是否为Word文档
//   return [".doc", ".docx"].includes(suffix.toLowerCase());
// };
// const isPPTFile = (suffix: any) => {
//   // 判断文件后缀是否为PPT文档
//   return [".ppt", ".pptx"].includes(suffix.toLowerCase());
// };
// const isPDFFile = (suffix: any) => {
//   // 判断文件后缀是否为PDF文档
//   return [".pdf"].includes(suffix.toLowerCase());
// };
const toAnnex = (item: any) => {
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

  // console.log(item);
  // if (item.suffix === ".pdf") {
  //   window.open(item.url);
  // } else {
  //   window.open("https://view.officeapps.live.com/op/view.aspx?src=" + encodeURIComponent(item.url));
  // }
  return;
  // let data = {
  //   fileName: item.name,
  //   fileUrl: item.url,
  //   suffix: item.suffix,
  //   type: 101
  // };
  // // let res = await download(data);
  // userStore.setUserState("annexPostData", data);
  // nextTick(() => {
  //   router.push({ path: "/workbench/manageSystem/pdfView" });
  //   // window.open(res.data.url, "_blank");
  // });
};

const annexDownload = (item: any) => {
  exportNotify.value = exportStatement("提示", "warning", true, 2000, closeExport, "bottom-right", "正在下载中");
  exportTimer.value = setTimeout(async () => {
    downloadRes(item.url, item.name + item.suffix);
  }, 200);
};
const fileRef = ref();
const fileProps = ref({ title: "附件下载", footer: false, width: "800px" });
const docxProps = ref({ title: "文件预览", footer: false, width: "80%" });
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
        fun: toAnnex
      },
      {
        text: "下载",
        fun: annexDownload,
        show: { key: "annexDownload", val: [1] }
      }
    ],
    operatorConfig: {
      width: 60
    }
  }
});

onMounted(async () => {
  getHomePageInfo();
});
</script>

<style scoped lang="scss">
:deep(.t-table .header_wrap) {
  display: none;
}
.fileDetail {
  border-radius: 6px;
  height: 100%;
  .tree {
    padding: 13px 0 0px 0px;
    width: auto;
    .tree-title {
      font-size: 16px;
      font-weight: 600;
      color: var(--el-menu-text-color);
    }
  }
  .rightBox {
    width: 100%;
    height: 100%;
    .box-top {
      width: 100%;
    }
    .rightBox-head {
      padding: 16px;
      width: 100%;
      height: 50px;
      background: #fff;
      border-radius: 6px 6px 0 0;
      .left {
        width: 50%;
        .title-box {
          max-width: 50%;
          margin-right: 20px;
          height: 18px;
          .icon-back {
            cursor: pointer;
            width: 26px;
            height: 26px;
            background: #ffffff;
            border-radius: 4px;
            border: 1px solid #e9e9e9;
          }
          span {
            width: calc(100% - 26px);
            overflow: hidden;
            text-overflow: ellipsis;
            white-space: nowrap;
            height: 16px;
            font-size: 16px;
            font-weight: 600;
            color: #333333;
            line-height: 16px;
          }
        }
        .time {
          max-width: 40%;
          background: #fff;
          .organizeName {
            min-width: 20%;
            overflow: hidden;
            text-overflow: ellipsis;
            white-space: nowrap;
            color: $primary-default-color;
            padding: 4px 5px;
            border-radius: 6px;
            font-size: 14px;
            background: #e8f3ff;
            span {
              min-width: 100%;
              height: 12px;
              font-weight: 400;
              font-size: 12px;
              color: #1c7ee7;
              line-height: 12px;
              text-align: left;
              font-style: normal;
            }
          }
          .createTime {
            min-width: 20%;
            overflow: hidden;
            text-overflow: ellipsis;
            white-space: nowrap;
            color: #999;
            font-size: 14px;
            span {
              min-width: 100px;
              height: 12px;
              font-weight: 400;
              font-size: 12px;
              color: #999999;
              line-height: 12px;
              text-align: left;
              font-style: normal;
            }
          }
        }
        .countRead {
          img {
            width: 18px;
            height: 18px;
          }
          span {
            height: 14px;
            font-size: 14px;
            font-weight: 400;
            color: #909399;
            line-height: 14px;
          }
        }
      }
      .right {
        width: 50%;
        .page-controls {
          min-width: 45%;
          overflow: hidden;
          height: 30px;
          background: #f2f4f7;
          border-radius: 4px;
          .page-controls-buttons {
            cursor: pointer;
            height: 12px;
            width: 12px;
          }
          .pages {
            padding: 4px 34px;
            height: 20px;
            background: #ffffff;
            border: 1px solid #e8eaec;
          }
        }
        .downloadButton {
          cursor: pointer;
          width: 77px;
          height: 30px;
          background: #004a9a;
          border-radius: 15px;
          border: 1px solid #004a9a;
          text-align: center;
          line-height: 26px;
          cursor: pointer;
          img {
            height: 16px;
            width: 16px;
          }
          .download {
            height: 12px;
            font-family: PingFangSC, PingFang SC;
            font-weight: 400;
            font-size: 12px;
            color: #ffffff;
            line-height: 12px;
            text-align: center;
            font-style: normal;
          }
        }
        .annexButton {
          cursor: pointer;
          height: 30px;
          min-width: 88px;
          border-radius: 15px;
          border: 1px solid #004a9a;
          text-align: center;
          line-height: 26px;
          cursor: pointer;
          background: #ffffff;
          border-radius: 15px;
          border: 1px solid #004a9a;
          img {
            height: 16px;
            width: 16px;
          }
          .annex-text {
            height: 12px;
            font-family: PingFangSC, PingFang SC;
            font-weight: 400;
            font-size: 12px;
            color: #004a9a;
            line-height: 12px;
            text-align: center;
            font-style: normal;
          }
        }
      }
    }
    .file {
      width: 100%;
      // height: max-content;
      overflow-y: auto;
      background: #e8eaf0;
      .file-info {
        width: 100%;
        height: max-content;
        box-shadow: 0 4px 8px rgba(0, 0, 0, 0.1);
      }
      .file-ppt {
        width: 100%;
        box-shadow: 0 4px 8px rgba(0, 0, 0, 0.1);
      }
    }
    .annex {
      width: 100%;
      max-height: 140px;
      padding: 14px;
      background: #fff;
      border-radius: 6px;
      overflow: hidden;
      .annexs {
        overflow-y: auto;
      }
      .annex-tit {
        height: 16px;
        font-size: 16px;
        font-weight: 600;
        color: #333333;
        line-height: 16px;
      }
      .annex-item {
        width: 100%;
        .annex-left {
          width: 80%;
          overflow: hidden;
          text-overflow: ellipsis;
          white-space: nowrap;
        }
        .annex-img {
          height: 26px;
          width: 26px;
        }
        .annex-name {
          width: 100%;
          overflow: hidden;
          text-overflow: ellipsis;
          white-space: nowrap;
          cursor: pointer;
          height: 14px;
          font-size: 14px;
          font-weight: 400;
          color: $primary-default-color;
          line-height: 14px;
        }
        .annex-download {
          cursor: pointer;
          height: 14px;
          font-size: 14px;
          font-weight: 400;
          color: $primary-default-color;
          line-height: 14px;
        }
      }
    }
    .joinComment {
      padding: 14px;
      width: 100%;
      height: 221px;
      background: #ffffff;
      border-radius: 6px;
      .joinComment-tit {
        height: 16px;
        font-size: 16px;
        font-weight: 600;
        color: #333333;
        line-height: 16px;
      }
      .el-textarea {
        height: 111px;
        :deep(.el-textarea__inner) {
          height: 111px;
        }
      }
      .el-button {
        float: right;
        width: 80px;
        height: 30px;
        background: $primary-default-color;
        border-radius: 15px;
        span {
          height: 14px;
          font-size: 14px;
          font-weight: 400;
          color: #ffffff;
          line-height: 14px;
        }
      }
    }
    .comment {
      padding: 14px 19px 10px 14px;
      width: 100%;
      background: #fff;
      border-radius: 6px;
      .comment-tit {
        height: 16px;
        font-size: 16px;
        font-weight: 600;
        color: #333333;
        line-height: 16px;
      }
      .comment-list {
        .avatar {
          object-fit: cover; /* 图片将被裁剪以填充容器，可能部分图片会被隐藏 */
          object-position: center; /* 图片位于容器的中心 */
          background-color: lightblue;
          width: 50px;
          height: 50px;
          border-radius: 50%;
        }
      }
    }
  }
}
</style>
