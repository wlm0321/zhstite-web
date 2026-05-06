<template>
  <div class="framework flex-box">
    <div class="header">
      <div class="flex-box flex-ver-left">
        <div class="header-title">集团信息</div>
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
    <div class="content flex-box flex-direction-c">
      <div class="statistics flex-box">
        <div class="box">
          <div class="box-number text-c">{{ statisticsList?.month }}</div>
          <div class="box-text text-c">本月内容数</div>
        </div>
        <div class="box ml10">
          <div class="box-number text-c">{{ statisticsList?.year }}</div>
          <div class="box-text text-c">本年内容数</div>
        </div>
        <div class="box ml10">
          <div class="box-number text-c" style="color: #2e65df">{{ statisticsList?.total }}</div>
          <div class="box-text text-c">累计内容数</div>
        </div>
      </div>
      <div class="flex-box group">
        <div v-for="(item, index) in groupInformationTabs" :key="index">
          <el-button
            class="ml10"
            :class="active === item.groupInformationIndexOrganizeId ? 'active-group' : 'group-btn'"
            round
            @click="changeTab(item.groupInformationIndexOrganizeId)"
            ><div :class="active === item.groupInformationIndexOrganizeId ? 'active-t' : 'group-t'">
              {{ item.name }}
            </div></el-button
          >
        </div>
      </div>

      <div class="organizes flex-box flex-wrap">
        <el-watermark
          class="flex1 flex-box flex-wrap"
          :content="config.content"
          :font="config.font"
          v-if="groupInformationList.length > 0"
        >
          <div v-for="(item, index) in groupInformationList" :key="index" class="organizeBox" @click="toList(item)">
            <div class="box-header flex-box">
              <div class="line"></div>
              <div class="title flex-box flex-between">
                <div class="name">{{ item.organizeName }}</div>
                <div class="home_main_more flex-box flex-ver">
                  更多<el-icon>
                    <ArrowRight />
                  </el-icon>
                </div>
              </div>
            </div>
            <div class="box-subtitle flex-box">
              <div class="organize-t">本月内容数：</div>
              <div class="organizeNumber">{{ item.month }}</div>
              <div class="organize-t">本年内容数：</div>
              <div class="organizeNumber">{{ item.year }}</div>
            </div>
            <div class="box-content">
              <div
                v-for="(v, innerIndex) in item.groupInformationList"
                :key="innerIndex"
                class="organizeTitle"
                @click.stop="toInfo(v)"
              >
                <div class="organizeTitle-t">
                  {{ v.title }}
                </div>
              </div>
            </div>
          </div>
        </el-watermark>
      </div>
    </div>
    <contribute ref="contributeDialog"></contribute>
    <myContribute ref="myContributeDialog"></myContribute>
  </div>
</template>

<script setup lang="ts">
import contribute from "./components/contribute.vue";
import myContribute from "./components/myContribute.vue";
import { groupInformationStatistics, groupInformationTab, groupInformationTabList } from "@/api/workbench/groupInformation";
import { stringOperator } from "@/utils";
import { useRouter, useRoute } from "vue-router";
const router = useRouter();
const routePath = ref();
const route = useRoute();
import { useUserStore } from "@/store/modules/user";
const userStore = useUserStore();
const { userInfo } = storeToRefs(userStore);
routePath.value = route.path.split("/");
const contributeDialog = ref<InstanceType<typeof contribute> | null>(null);
const myContributeDialog = ref<InstanceType<typeof myContribute> | null>(null);
const config = reactive({
  content: `${userInfo.value.name} 中天控股`,
  font: {
    fontSize: 16,
    color: "rgba(51, 51, 51, 0.08)",
    fontFamily: "Vedana"
  }
});
const statisticsList = ref();
const active = ref(1);
const groupInformationList: any = ref([]);
const groupInformationTabs: any = ref([]);
const openMyDialog = () => {
  myContributeDialog.value?.openMyDialog();
};
const openDialog = () => {
  contributeDialog.value?.openDialog();
};
const toEdit = () => {
  router.push({ path: "/workbench/groupInformation/groupInformationEdit" });
};
const toList = (item: any) => {
  router.push({
    path: "/workbench/groupInformation/groupInformationList",
    query: { organizeId: item.organizeId, organizeName: item.organizeName, tabId: active.value }
  });
};
const toInfo = (item: any) => {
  const url = router.resolve({
    path: `/${routePath.value[1]}/groupInformation/groupInformationInfo`,
    query: { groupInformationId: item.groupInformationId, organizeId: item.organizeId }
  });
  window.open(url.href, "_blank");
};
// 切换集团
const changeTab = (id: any) => {
  active.value = id;
  getOrganizeList();
};
const getStatisticsList = async () => {
  let res = await groupInformationStatistics();
  if (res.code === 20000) {
    statisticsList.value = res.data;
  }
};
getStatisticsList();
// 获取集团信息tab
const getGroupInformationTab = async () => {
  let res = await groupInformationTab();
  if (res.code === 20000) {
    groupInformationTabs.value = res.data.array;
  }
};
getGroupInformationTab();
// 获取集团下组织列表
const getOrganizeList = async () => {
  let res = await groupInformationTabList({ groupInformationIndexOrganizeId: active.value });
  if (res.code === 20000) {
    groupInformationList.value = res.data.array;
  }
};
onMounted(() => {
  getOrganizeList();
});
</script>

<style scoped lang="scss">
.framework {
  overflow: auto;
  height: 100%;
  width: 100%;
  background: #fff;
  padding: 20px 0;
  flex-direction: column;

  :deep(.el-dialog .el-dialog__body) {
    padding: 0px !important;
  }

  :deep(.el-form-item__label) {
    width: 80px !important;
  }

  .header {
    display: flex;
    justify-content: space-between;
    padding: 0px 20px;
    margin-bottom: 25px;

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

    :deep(.el-input__wrapper) {
      border-radius: 15px;
      font-size: 12px;
      font-weight: 400;
    }

    .btns {
      .contribute {
        width: 80px;
        height: 30px;
        background: #004a9a;
        border-radius: 15px;
        border: 1px solid #004a9a;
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
        border: 1px solid #004a9a;
      }

      .btn-t {
        height: 12px;
        font-size: 14px;
        font-family: PingFangSC-Regular, PingFang SC;
        font-weight: 400;
        color: #004a9a;
        line-height: 12px;
      }

      .btn:hover .btn-t {
        color: #ffffff;
      }

      .btn:hover {
        background: #004a9a;
      }
    }
  }

  .content {
    width: 100%;
    height: 100%;
    .statistics {
      padding: 0 20px;
      margin-bottom: 20px;
      .box {
        width: 230px;
        height: 100px;
        background: #ffffff;
        box-shadow: 0px 3px 15px 0px rgba(26, 71, 148, 0.18);
        border-radius: 8px;
        .box-number {
          text-align: center;
          font-size: 31px;
          font-family: PingFangSC, PingFang SC;
          font-weight: 500;
          color: #333333;
          line-height: 32px;
          padding-top: 19px;
        }
        .box-text {
          text-align: center;
          font-size: 14px;
          font-family: PingFangSC, PingFang SC;
          font-weight: 400;
          color: #666666;
          line-height: 14px;
          margin-top: 14px;
        }
      }
    }
    .group {
      margin-bottom: 4px;
      padding: 0 20px 0 10px;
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
    .organizes {
      width: 100%;
      // height: 510px
      padding: 0 0 20px 6px;
      .organizeBox {
        width: 31.5%;
        height: 180px;
        background: #ffffff;
        box-shadow: 0px 3px 15px 0px rgba(26, 71, 148, 0.18);
        border-radius: 8px;
        padding-right: 10px;
        margin-left: 14px;
        margin-top: 14px;
        cursor: pointer;
        transform: scale(1);
        transition: 0.8s;
        &:hover {
          transform: scale(1.05);
          transition: 0.5s;
        }
        .box-header {
          margin: 19px 0;
          .line {
            width: 4px;
            height: 18px;
            background: #004a9a;
          }
          .title {
            margin-left: 20px;
            width: 100%;
            .name {
              font-size: 18px;
              font-family: PingFangSC, PingFang SC;
              font-weight: 500;
              color: #333330;
              line-height: 18px;
            }
            .more {
              font-size: 12px;
              font-family: PingFangSC, PingFang SC;
              font-weight: 400;
              color: #999999;
              line-height: 18px;
            }
            .home_main_more {
              width: 56px;
              height: 24px;
              background: #f9f9f9;
              border-radius: 12px;
              color: var(--el-color-info);
              font-size: 12px;
              cursor: pointer;
              text-align: right;
              padding-left: 5px;
            }
            .home_main_more:hover {
              background: #f1f1f1;
            }
          }
        }
        .box-subtitle {
          margin-bottom: 13px;
          .organize-t {
            font-size: 14px;
            font-family: PingFangSC, PingFang SC;
            font-weight: 400;
            color: #999999;
            line-height: 14px;
            margin-left: 20px;
          }
          .organizeNumber {
            font-size: 14px;
            font-family: PingFangSC, PingFang SC;
            font-weight: 400;
            color: #333330;
            line-height: 14px;
          }
        }
        .box-content {
          width: 100%;
          .organizeTitle {
            padding: 0 20px;
            height: 28px;
            .organizeTitle-t {
              font-size: 14px;
              font-family: PingFangSC, PingFang SC;
              font-weight: 400;
              color: #666666;
              line-height: 28px;
            }
            .organizeTitle-t:hover {
              color: #004a9a;
            }
          }
          .organizeTitle:hover {
            background-color: #edf3f9;
          }
        }
      }
    }
  }
}
</style>
