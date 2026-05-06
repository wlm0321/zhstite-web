<template>
  <div class="framework flex-box">
    <div class="datePicker">
      <div class="flex-box flex-ver-left">
        <breadcrumb
          :breadcrumbList="breadcrumbList"
          :breadcrumbTitle="breadcrumbTitle"
          @tab-back="tabBack"
          class="pd"
        ></breadcrumb>
      </div>

      <div class="btns">
        <el-button class="btn" round @click="openDialog()" v-if="stringOperator('983012')">
          <div class="btn-t">投稿</div>
        </el-button>
        <el-button class="btn" round @click="openMyDialog()" v-if="stringOperator('557891')">
          <div class="btn-t">我的投稿</div>
        </el-button>
        <el-button class="btn" round @click="toEdit()" v-if="stringOperator('002669')">
          <div class="btn-t">管理后台</div>
        </el-button>
      </div>
    </div>
    <div class="flex-box group">
      <div v-for="(item, index) in groupInformationTabs" :key="index">
        <el-button
          class="ml10"
          :class="tabId == item.groupInformationIndexOrganizeId ? 'active-group' : 'group-btn'"
          round
          @click="changeTab(item.groupInformationIndexOrganizeId)"
          ><div :class="tabId == item.groupInformationIndexOrganizeId ? 'active-t' : 'group-t'">
            {{ item.name }}
          </div></el-button
        >
      </div>
    </div>
    <div class="flex-box content">
      <div class="frameworkTree flex-box flex-direction-c">
        <div class="over">
          <div class="organizeTree">
            <div
              v-for="(item, index) in groupInformationList"
              :key="index"
              @click="changeOrganize(item.organizeId, item.organizeName)"
              :class="active == item.organizeId ? 'organize active' : 'organize'"
            >
              <div :class="active == item.organizeId ? 'organize-t active-t' : 'organize-t'">{{ item.organizeName }}</div>
            </div>
          </div>
        </div>
      </div>
      <!-- right table -->
      <div class="frame_table flex-box flex-direction-c">
        <div class="flex-box flex-between">
          <div class="flex-box flex-ver-h-left">
            <div class="rightTitle mt14 ml18">{{ organize }}</div>
            <div class="flex-box w100per ml18 mt5">
              <el-input
                class="search-border"
                clearable
                style="width: 186px; height: 32px"
                @keyup.enter="getGroupInformationList"
                @clear="getGroupInformationList"
                v-model="title"
                placeholder="请输入关键字"
              >
                <template #prefix>
                  <el-icon color="#004a9a">
                    <Search />
                  </el-icon>
                </template>
              </el-input>
              <el-button type="primary" class="ml8" @click="getGroupInformationList">搜索</el-button>
            </div>
          </div>
          <div class="flex-box time-select flex-ver-h-right">
            <el-select class="dateYear mr4" v-model="selectedYear" @change="getGroupInformationList" placeholder="年份" round>
              <el-option v-for="year in yearList" :key="year" :label="yearText(year)" :value="year"></el-option>
            </el-select>
            <el-select class="dateMonth" v-model="selectedMonth" @change="getMonth" placeholder="月份" round>
              <el-option v-for="month in monthList" :key="month" :label="monthText(month)" :value="month"></el-option>
            </el-select>
          </div>
        </div>
        <t-layout-page class="flex-table mt20">
          <t-layout-page-item class="ml14">
            <t-table
              :table="postState.table"
              :columns="postState.table.columns"
              height="430px"
              @size-change="handlesSizeChange"
              @page-change="handlesCurrentChange"
            >
              <template #title="{ scope }">
                <div class="flex-box" @click="toInfo(scope?.row)">
                  <div class="text-ellipsis pointer">{{ scope?.row.title }}</div>
                </div>
              </template>
            </t-table>
          </t-layout-page-item>
        </t-layout-page>
      </div>
    </div>
    <contribute ref="contributeDialog"></contribute>
    <myContribute ref="myContributeDialog"></myContribute>
  </div>
</template>

<script setup lang="ts">
import contribute from "./components/contribute.vue";
import { parseTime } from "@/utils";
import myContribute from "./components/myContribute.vue";
import { groupInformation, groupInformationTab, groupInformationTabList } from "@/api/workbench/groupInformation";
import { stringOperator } from "@/utils";
import { useRouter, useRoute } from "vue-router";
const router = useRouter();
const breadcrumbTitle = ref("返回");
const contributeDialog = ref<InstanceType<typeof contribute> | null>(null);
const myContributeDialog = ref<InstanceType<typeof myContribute> | null>(null);
const title = ref("");
const yearList = ref();
const selectedYear = ref();
const routePath = ref();
const monthList = ref();
const groupInformationList = ref();
const groupInformationTabs = ref();
const selectedMonth = ref();
const route = useRoute();
let active = ref();
const organize = ref();
const tabId = ref();
active.value = route.query.organizeId;
routePath.value = route.path.split("/");
organize.value = route.query.organizeName;
tabId.value = route.query.tabId;
const breadcrumbList = reactive([
  { name: "集团信息", path: `/${routePath.value[1]}/groupInformation` },
  { name: "信息列表", path: "" }
]);
const tabBack = (val: any) => {
  router.push(val.path);
};
const openMyDialog = () => {
  myContributeDialog.value?.openMyDialog();
};
const openDialog = () => {
  contributeDialog.value?.openDialog();
};
const postState = reactive({
  table: {
    // firstColumn: { type: "selection", fixed: true },
    firstColumn: { type: "index", fixed: true },
    total: 0,
    currentPage: 1,
    pageSize: 20,
    data: [],
    // 表头数据
    columns: [
      { prop: "title", label: "标题", slotName: "title", width: "600px" },
      { prop: "createTime", label: "发表日期", width: "250px" },
      { prop: "manTime", label: "阅读量" }
    ]
  }
});
const getYearList = () => {
  const currentYear = new Date().getFullYear();
  const lastTenYears: number[] = [];
  for (let i = 0; i <= 10; i++) {
    lastTenYears.push(currentYear - i);
  }
  yearList.value = lastTenYears;
  // selectedYear.value = currentYear; // 默认选择当年
};
const toEdit = () => {
  router.push({ path: "/workbench/groupInformation/groupInformationEdit" });
};
const toInfo = (item: any) => {
  const url = router.resolve({
    path: `/${routePath.value[1]}/groupInformation/groupInformationInfo`,
    query: { groupInformationId: item.groupInformationId, organizeId: item.organizeId }
  });
  window.open(url.href, "_blank");
};
const yearText = (year: any) => {
  // 将数字月份转换为文本（可选）
  return `${year}年`;
};
getYearList();
const getMonthList = () => {
  // 生成月份列表
  const months = Array.from({ length: 12 }, (_, index) => index + 1);
  monthList.value = months;
};
const monthText = (month: any) => {
  // 将数字月份转换为文本（可选）
  return `${month}月`;
};
getMonthList();
const getMonth = () => {
  if (selectedYear.value) {
    getGroupInformationList("");
  } else {
    selectedYear.value = new Date().getFullYear();
    getGroupInformationList("");
  }
};
const changeOrganize = (organizeId: any, name: any) => {
  active.value = organizeId;
  organize.value = name;
  selectedYear.value = "";
  selectedMonth.value = "";
  getGroupInformationList("");
};
const handlesSizeChange = (val: number) => {
  postState.table.pageSize = val;
  getGroupInformationList("");
};
const handlesCurrentChange = (val: number) => {
  postState.table.currentPage = val;
  getGroupInformationList("");
};
// 获取集团信息tab
const getGroupInformationTab = async () => {
  let res = await groupInformationTab();
  if (res.code === 20000) {
    groupInformationTabs.value = res.data.array;
  }
};
const changeTab = async (id: any) => {
  tabId.value = id;
  let res = await groupInformationTabList({ groupInformationIndexOrganizeId: tabId.value });
  if (res.code === 20000) {
    groupInformationList.value = res.data.array;
  }
  active.value = res.data.array[0].organizeId;
  organize.value = res.data.array[0].organizeName;
  selectedYear.value = "";
  selectedMonth.value = "";
  getGroupInformationList("");
};
// 获取集团下组织列表
const getOrganizeList = async () => {
  let res = await groupInformationTabList({ groupInformationIndexOrganizeId: tabId.value });
  if (res.code === 20000) {
    groupInformationList.value = res.data.array;
  }
};
getOrganizeList();
const getGroupInformationList = (data: any) => {
  let params = {
    ...data,
    year: selectedYear.value,
    month: selectedMonth.value,
    page: postState.table.currentPage,
    size: postState.table.pageSize,
    title: title.value,
    organizeId: active.value
  };
  groupInformation(params).then((res: any) => {
    const aList = res.data?.array.map((item: any) => {
      return {
        ...item,
        createTime: parseTime(item.createTime, "{y}-{m}-{d}")
      };
    });
    postState.table.data = aList;
    postState.table.total = res.data.totalSize;
  });
};
onMounted(() => {
  getGroupInformationList("");
  getGroupInformationTab();
  getOrganizeList();
});
onActivated(() => {
  getGroupInformationList("");
});
</script>

<style scoped lang="scss">
.framework {
  height: 100%;
  width: 100%;
  background-color: #fff;
  border-radius: 6px;
  height: 100%;
  background: #fff;
  flex-direction: column;
  :deep(.el-dialog .el-dialog__body) {
    padding: 0px !important;
  }

  :deep(.el-form-item__label) {
    width: 80px !important;
  }

  .datePicker {
    display: flex;
    justify-content: space-between;
    padding: 0 20px;
    margin-bottom: 20px;
    .header-title {
      height: 16px;
      font-size: 16px;
      font-family: PingFangSC, PingFang SC;
      font-weight: 600;
      color: #333333;
      line-height: 16px;
      margin-top: 7px;
      margin-right: 10px;
    }

    .btns {
      margin-top: 16px;
      .contribute {
        width: 80px;
        height: 30px;
        background: $primary-color;
        border-radius: 15px;
        border: 1px solid $primary-color;
      }

      .contribute-t {
        height: 12px;
        font-size: 14px;
        font-family: PingFangSC-Regular, PingFang SC;
        font-weight: 400;
        color: #ffffff;
        line-height: 12px;
      }

      .btn {
        width: 80px;
        height: 30px;
        background: #ffffff;
        border-radius: 15px;
        border: 1px solid $primary-color;
      }

      .btn-t {
        height: 12px;
        font-size: 14px;
        font-family: PingFangSC-Regular, PingFang SC;
        font-weight: 400;
        color: $primary-color;
        line-height: 12px;
      }

      .btn:hover .btn-t {
        color: #ffffff;
      }

      .btn:hover {
        background: $primary-color;
      }
    }

    .myself {
      display: inline-block;
    }
  }

  //   background-color: var(--el-color-white);
  .group {
    padding: 0 20px 0 10px;
    margin-bottom: 20px;
    .group-t {
      font-family: PingFangSC, PingFang SC;
      font-weight: 400;
      font-size: 14px;
      color: #333333;
      line-height: 14px;
      text-align: center;
      font-style: normal;
    }
    .active-group {
      background: #004a9a;
      border: 1px solid #004a9a;
    }
    .active-t {
      color: #ffffff;
      line-height: 14px;
      text-align: center;
      font-style: normal;
      font-family: PingFangSC, PingFang SC;
      font-weight: 400;
      font-size: 14px;
    }
    .group-btn:hover {
      background: #2364c2;
      border: 1px solid #2364c2;
      .group-t {
        font-family: PingFangSC, PingFang SC;
        font-weight: 400;
        font-size: 14px;
        color: #ffffff;
        line-height: 14px;
        text-align: center;
        font-style: normal;
      }
    }
  }
  .content {
    overflow: hidden;
    flex: 1;
    .frameworkTree {
      width: 20%;
      height: 100%;
      overflow: auto;
      border-right: 1px solid #f0f0f0;
    }
    .tree_title {
      height: 16px;
      font-size: 16px;
      font-family: PingFangSC-Semibold, PingFang SC;
      font-weight: 600;
      color: #333333;
      line-height: 16px;
      margin-left: 17px;
      margin-bottom: 18px;
    }
    .over {
      overflow: auto;
      .organizeTree {
        background-color: var(--el-color-white);
        flex: 1;
        min-width: 194px;
        width: 100%;
        display: flex;
        flex-direction: column;
        box-sizing: border-box;
        overflow: hidden;
        cursor: pointer;
        .organize {
          height: 47px;
          line-height: 47px;
          .organize-t {
            font-size: 14px;
            font-family: PingFangSC-Medium, PingFang SC;
            font-weight: 500;
            color: rgba(0, 0, 0, 0.88);
            padding-left: 20px;
            box-shadow: inset 0px -1px 0px 0px #f0f0f0;
            // border-bottom: 1px solid #f0f0f0;
            margin-right: 14px;
          }
          .organize-t:hover {
            color: $primary-color;
          }
        }
      }
      .active {
        background: #edf3f9;
        .active-t {
          color: $primary-color !important;
        }
      }
    }
  }

  .frame_table {
    overflow: hidden;
    padding-right: 20px;

    .rightTitle {
      height: 16px;
      font-size: 16px;
      font-family: PingFangSC-Semibold, PingFang SC;
      font-weight: 600;
      color: #333333;
      line-height: 16px;
      // position: fixed; /* 将元素设置为 sticky 定位 */
      // top: 150px; /* 保持元素在容器顶部 */
    }
    .time-select {
      :deep(.el-select .el-input__wrapper) {
        border-radius: 15px;
        font-size: 12px;
        font-weight: 400;
      }
      .dateYear {
        width: 115px;
        height: 26px;
      }

      .dateMonth {
        width: 90px;

        // height: 26px;
        .el-input__prefix-inner {
          display: none;
        }

        .custom-option {
          font-size: 12px;
          /* 设置字体大小 */
        }
      }
    }

    .scrollBar {
      overflow-y: scroll;
      height: 100%;

      .listBox {
        height: 100%;
        overflow: hidden;
        overflow-y: scroll;
        flex: 1;
      }
    }
  }

  :deep(.frame_table) {
    width: 100%;
    height: 100%;

    .element-with-scroll {
      overflow: hidden;
    }
    .header_title {
      // margin-left: 0;
      // flex: none;
      // width: 80%;
      display: none;

      .el-form {
        width: 100%;
      }
    }

    .el-form-item__content {
      justify-content: flex-start;
    }

    .toolbar_top {
      flex: none;
      width: 20%;
    }
  }

  :deep(.t-table .header_wrap) {
    display: none;
  }

  ::-webkit-scrollbar {
    display: none;
  }
}
:deep(.el-table__row) {
  cursor: pointer;
}
</style>
