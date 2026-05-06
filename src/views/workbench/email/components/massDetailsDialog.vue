<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2024-09-12 15:18:40
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-09-19 14:01:11
 * @Description: 
 * @FilePath: \ztportal-web\src\views\workbench\email\components\massDetailsDialog.vue
 * 
-->
<template>
  <dialogCom v-bind="DialogProps" :title="title" ref="massDetailsDialogRef">
    <!-- 0915 群发详情 -->
    <div class="massDetail flex-box">
      <drogFlex>
        <template #left>
          <!-- left 收件人 -->
          <div class="recipients flex-box">
            <!-- search -->
            <div class="search">
              <el-input placeholder="请输入" v-model="info.queryData.recipientName">
                <template #append>
                  <el-icon @click="search"><Search /></el-icon>
                </template>
              </el-input>
            </div>
            <!-- staffList -->
            <div class="staffList" v-infinite-scroll="load" :infinite-scroll-distance="20">
              <div
                v-for="(item, index) in info.table.data"
                :key="index + 'staffList'"
                class="staffName flex-box"
                :class="activeIndex === index ? 'select' : ''"
                @click="changeActiveIndex(index)"
              >
                <div class="name" :class="item.readRecord === 1 ? 'readName' : ''">{{ item.recipientName }}</div>
                <el-icon size="12" color="#6bbc23" v-if="item.readRecord === 1"><Select /></el-icon>
              </div>
            </div>
            <!-- 查看更多 -->
            <div class="more" v-if="noMoreData">没有更多了</div>
          </div>
        </template>
        <template #right>
          <!-- right content-->
          <div class="content flex-box">
            <!-- 主题 -->
            <div class="mass_detail">
              <div class="data flex-box" v-for="(item, index) in themeContent" :key="index + 'themeContent'">
                <div class="padd flex-box" v-if="item.content">
                  <div class="name flex-box" :class="index === 0 ? 'color-000' : 'color-666'">
                    {{ item.name }}
                  </div>
                  <div class="detail_content" :class="index === 1 ? 'recipientName' : index === 0 ? 'color-000' : 'color-333'">
                    {{ item.content }}<span v-if="index === 4 && item.content.length > 16">等{{ item.content.length }}人</span>
                  </div>
                </div>
              </div>
            </div>
            <!--textarea -->
            <div class="font mt10" v-if="info.table.data[activeIndex]?.content">
              <el-input :rows="18" type="textarea" v-model="info.table.data[activeIndex].content" :disabled="true"></el-input>
            </div>
            <!-- attachs -->
            <div
              class="email-file"
              v-if="
                info.table.data[activeIndex]?.attachs &&
                info.table.data[activeIndex]?.attachs.length !== 0 &&
                info.table.data[activeIndex]?.attachs[0].url !== ''
              "
            >
              <div
                class="file flex-box flex-ver-v mb4"
                v-for="(item, index) in info.table.data[activeIndex]?.attachs"
                :key="index"
                @click="downFile(item)"
              >
                <img class="file-img mr8" src="@/assets/workbench/email/wendang.png" />
                <div class="font12 color-333">{{ item.name }}{{ item.suffix }}</div>
              </div>
            </div>
          </div>
        </template>
      </drogFlex>
    </div>
  </dialogCom>
</template>

<script setup lang="ts">
import { ref } from "vue";
import drogFlex from "@/components/dragFlex/index.vue";
import { emailRecordReadList } from "@/api/workbench/email";
import dialogCom from "@/components/dialog/index.vue";
import { Select, Search } from "@element-plus/icons-vue";
import { downloadRes, parseTime } from "@/utils/index";
const props = withDefaults(
  defineProps<{
    emailId: number | null;
    infoData: { title: string; senderName: string; pushTime: string | number; copysName: any };
  }>(),
  {
    emailId: null,
    infoData: () => ({ title: "", senderName: "", pushTime: "", copysName: [] })
  }
);
const title = ref();
const massDetailsDialogRef = ref();
// let a = `&nbsp`;
// 选中的active
const activeIndex = ref(0);
const DialogProps = { footer: false, width: "800px" };
// 人员数据
const info: any = reactive({
  data: {
    totalSize: ""
  },
  queryData: {
    recipientName: ""
  },
  table: {
    total: 0,
    currentPage: 1,
    pageSize: 20,
    data: []
  }
});
/**
 * 收件主题 对应单条数据
 */
const themeContent: any = ref([
  { name: `主\u2003题:`, content: "" },
  { name: "发件人:", content: "" },
  { name: "时\u2003间:", content: "" },
  { name: "收件人:", content: "" },
  { name: "抄\u2003送:", content: "" }
]);
const openDialog = async () => {
  themeContent.value[0].content = props.infoData?.title;
  themeContent.value[1].content = props.infoData?.senderName;
  themeContent.value[2].content = props.infoData?.pushTime ? parseTime(props.infoData.pushTime, "{y}年{m}月{d}日  {h}:{i}") : "";
  themeContent.value[4].content = props.infoData?.copysName?.join(",");

  await getReadList();
  nextTick(() => {
    massDetailsDialogRef.value?.openDialog();
  });
};
// 列表
const getReadList = async () => {
  let postData = {
    page: info.table.currentPage,
    size: info.table.pageSize,
    emailId: props.emailId,
    ...info.queryData
  };
  let res = await emailRecordReadList(postData);
  if (res.code === 20000) {
    // 最后一页 || 无数据
    if (info.table.currentPage * info.table.pageSize > res.data.totalSize) {
      noMoreData.value = true;
    }
    if (info.table.currentPage !== 1) {
      info.table.data.push(...res.data.array);
    } else {
      // 第一页 默认赋值收件人自己
      themeContent.value[3].content = res.data.array[0]?.recipientName;
      info.table.data = res.data.array;
    }
    title.value = "收件人:" + res.data.totalSize + "人";
    info.table.total = res.data.totalSize;
  }
};
const changeActiveIndex = (index: number) => {
  activeIndex.value = index;
  themeContent.value[3].content = info.table.data[index].recipientName;
};
// 下载附件
const downFile = (row: any) => {
  downloadRes(row.url, row.name);
};
// 重置搜索
const search = () => {
  info.table.currentPage = 1;
  getReadList();
};
// 加载
const noMoreData = ref(false);
const load = () => {
  if (!noMoreData.value) {
    info.table.currentPage++;
    getReadList();
  }
};
defineExpose({ openDialog });
</script>

<style scoped lang="scss">
.massDetail {
  width: 100%;
  min-height: 500px;
  height: 659px;
  overflow: hidden;
  background: #fff;
  border-radius: 6px;
  :deep(#silderLeft) {
    display: flex;
    overflow: hidden;
  }
  .recipients {
    flex-direction: column;
    overflow: hidden;
    flex: 1;
    :deep(.search) {
      margin-bottom: 14px;
      padding: 10px 10px 0 10px;
      .el-input-group__append {
        cursor: pointer;
        padding: 0 10px;
        background: transparent;
      }
      .el-input__wrapper {
        border: 1px solid var(--el-input-border-color, var(--el-border-color));
        border-right: 0;
        box-shadow: none;
      }
    }
    .staffList {
      display: flex;
      flex: 1;
      flex-direction: column;
      overflow: scroll;
      .staffName {
        height: 34px;
        min-width: 150px;
        align-items: center;
        justify-content: space-between;
        padding: 0 11px 0 20px;
        line-height: 34px;
        cursor: pointer;
        .name {
          color: #000;
          font-size: 13px;
        }
        .readName {
          color: #999999;
        }
        &:hover {
          background: #f0f2f5;
        }
      }
      .select {
        background: #f0f2f5;
      }
    }
    .more {
      text-align: center;
      color: #666;
      margin: 10px 0;
      font-size: 12px;
    }
  }
  .color-666 {
    color: #666;
  }
  .color-000 {
    color: #000;
  }
  .color-333 {
    color: #333;
  }
  .content {
    width: 100%;
    padding: 10px;
    flex-direction: column;
    .mass_detail {
      width: 100%;
      background: #edf3f9;
      border-radius: 6px;
      padding: 11px 20px 0 20px;
      overflow: hidden;
      .data {
        font-size: 12px;
        width: 100%;
        align-items: center;
        flex: 1;
      }
      .padd {
        height: 12px;
        margin-bottom: 10px;
        flex: 1;
        line-height: 12px;
      }
      .data:nth-last-child(1) {
        margin-bottom: 6px;
      }
      .name {
        width: 42px;
        min-width: 42px;
      }
      .detail_content {
        margin-left: 6px;
      }
      .recipientName {
        color: #004a9a;
      }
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
}
</style>
