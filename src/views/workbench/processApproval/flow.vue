<template>
  <div class="processApproval flex-box">
    <div class="content">
      <div v-if="flowType === 101" class="flex-box flex-direction-c flex1 overhidden">
        <div class="scrollBox">
          <el-backtop target=".scrollBox " :bottom="10" :right="20">
            <div class="topClassText">
              <el-icon><ArrowUpBold /></el-icon>顶部
            </div>
          </el-backtop>
          <div v-if="list?.length > 0" class="flex-box flex1 overScroll">
            <drogFlex>
              <template #left>
                <div class="left-box flex-box flex1">
                  <div class="r-list-w" style="min-width: 150px">
                    <div class="title">组织架构</div>
                    <div class="flow-auto typeName">
                      <div
                        v-for="(item, index) in list"
                        :key="index"
                        @click="rightActiveChange(index)"
                        class="list over-nowrap"
                        :class="rightActive === index ? 'bge5e' : ''"
                      >
                        {{ item.name }}
                      </div>
                    </div>
                  </div>
                  <div class="r-list-w2 flex1">
                    <div class="title">类型</div>
                    <div class="flow-auto typeName">
                      <div
                        v-for="(item, index) in midList"
                        :key="index"
                        @click="midActiveChange(index)"
                        class="list2 over-nowrap"
                        :class="midActive === index ? 'bge5e' : ''"
                      >
                        {{ item.workflowTypeName }}
                      </div>
                    </div>
                  </div>
                </div>
              </template>
              <template #right>
                <div class="right-box flex-box flex-direction-c flex1">
                  <div class="right-top flex-box flex-between">
                    <div class="flex-box">
                      <el-input
                        class="w200 mr10 search-border"
                        @clear="reset"
                        clearable
                        v-model="name"
                        @keyup.enter="search"
                        placeholder="请输入关键字"
                      >
                        <template #prefix>
                          <el-icon color="#004a9a">
                            <Search />
                          </el-icon>
                        </template>
                      </el-input>
                      <el-button type="primary" @click="search">搜索</el-button>
                      <el-button class="ml5" @click="reset">重置</el-button>
                    </div>
                    <div>
                      <div v-if="stringOperator('727763')" class="right-button font12" @click="toNewurl" type="primary">
                        <el-icon class="icon" size="16">
                          <Setting />
                        </el-icon>
                        <span>流程管理</span>
                      </div>
                    </div>
                  </div>
                  <div v-if="midList.length" class="flow-auto flex1">
                    <div class="right-con ml10" v-for="(item, index) in midList" :key="index" :ref="el => (eleRefs[index] = el)">
                      <div class="right-title flex-box flex-ver-v" :class="rightActive === index ? 'blue' : ''">
                        <div>{{ item.workflowTypeName }}</div>
                        <div v-if="eleRefsIndex === index" class="ml10 screen">筛选定位</div>
                      </div>
                      <div class="flex-box flex-wrap">
                        <div class="con mb6" v-for="item2 in item.workflowList" :key="item2.workflowId" @click="jump(item2)">
                          <!-- <el-tooltip effect="dark" :content="`${item2.workflowName}`" placement="top-start"> -->
                          <el-tooltip placement="top">
                            <template #content>{{ item2.workflowName }}</template>
                            <span class="con-title">{{ item2.workflowName }}</span>
                          </el-tooltip>

                          <!-- </el-tooltip> -->
                        </div>
                      </div>
                    </div>
                  </div>
                  <div v-else class="flex-box flex-ver flex1">
                    <noData />
                  </div>
                </div>
              </template>
            </drogFlex>
          </div>
          <div class="h100p flex-box flex-ver noData" v-else>
            <noData></noData>
          </div>
        </div>
      </div>
      <div
        v-if="flowType === 102 || flowType === 103 || flowType === 104 || flowType === 105"
        class="flex-box flex-direction-c flex1"
      >
        <iframe :src="iframeSrc" referrerPolicy="no-referrer" style="flex: 1" frameborder="0"></iframe>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import drogFlex from "@/components/dragFlex/index.vue";
import { stringOperator } from "@/utils";
import { Search } from "@element-plus/icons-vue";
import noData from "@/components/noData/index.vue";
import { myWorkflowTierList } from "@/api/workbench/processApproval";
import { jumpUrl } from "@/api/message/index";
import { useUserStore } from "@/store/modules/user";
import { storeToRefs } from "pinia";

const userStore = useUserStore();
const route = useRoute();
const { flowType } = storeToRefs(userStore);
const routePath = ref();
routePath.value = route.path.split("/");
const active = ref(0);
const list: any = ref([]);
const name = ref("");
const search = () => {
  if (name.value === "") {
    name.value = "";
    active.value = 0;
  }
  let arr: any = []; //全部数据
  midList.value.map((out: any) => {
    out.workflowList?.map((inner: any) => {
      if (inner.workflowName.toLowerCase().match(name.value.toLowerCase())) {
        inner.workflowTypeName = out.workflowTypeName;
        inner.parentId = out.workflowTypeId;
        arr.push(inner);
      }
    });
  });
  nextTick(() => {
    let filterArray: any = [];
    arr.reduce((cur: any, next: any) => {
      if (!cur) {
        filterArray.push({
          parentId: next.parentId,
          workflowId: next.workflowId,
          workflowList: [{ ...next }],
          workflowTypeName: next.workflowTypeName
        });
        return next;
      } else {
        if (next.parentId === cur.parentId) {
          let filterIndex = filterArray.findIndex((item: any) => item.parentId === next.parentId);
          filterArray[filterIndex].workflowList.push({ ...next });
        } else {
          filterArray.push({
            parentId: next.parentId,
            workflowId: next.workflowId,
            workflowList: [{ ...next }],
            workflowTypeName: next.workflowTypeName
          });
        }
        return next;
      }
    }, null);
    midList.value = filterArray;
    active.value = 0;
  });
};
const reset = () => {
  midActive.value = 0;
  name.value = "";
  midList.value = list.value[rightActive.value].typeList;
};

const toNewurl = () => {
  jumpUrl({ type: 105 }).then((res: any) => {
    window.open(res.data.url, "_blank");
  });
};
const iframeSrc = ref("");
const activeChange = () => {
  if (flowType.value === 102) {
    jumpUrl({ type: 106 }).then((res: any) => {
      iframeSrc.value = res.data.url;
    });
  } else if (flowType.value === 103) {
    jumpUrl({ type: 107 }).then((res: any) => {
      iframeSrc.value = res.data.url;
    });
  } else if (flowType.value === 104) {
    jumpUrl({ type: 108 }).then((res: any) => {
      iframeSrc.value = res.data.url;
    });
  } else if (flowType.value === 105) {
    jumpUrl({ type: 109 }).then((res: any) => {
      iframeSrc.value = res.data.url;
    });
  }
};

const eleRefs: any = ref([]);
const eleRefsIndex = ref();
const eleRefsTop = ref(0);
const rightActive = ref(0);
const midActive = ref(0);

const midList: any = ref([]);
const rightActiveChange = (index: any) => {
  name.value = "";
  midList.value = list.value[index].typeList;
  rightActive.value = index;
  midActive.value = 0;
};
const midActiveChange = (index: any) => {
  name.value = "";
  midActive.value = index;
  eleRefsTop.value = 1;
  eleRefs.value[index].scrollIntoView({ behavior: "smooth", block: "start" });
};

const jump = (item: any) => {
  jumpUrl({ dataId: item.workflowId, type: 104 }).then((res: any) => {
    window.open(res.data.url, "_blank");
  });
};

const getmyWorkflowTierList = async () => {
  let res = await myWorkflowTierList();
  if (res.code === 20000) {
    list.value = res.data.array;
  }
};
const goFirst = () => {
  midList.value = list.value[0]?.typeList;
};
onMounted(async () => {
  await getmyWorkflowTierList();
  activeChange();
  goFirst();
});
</script>
<style scoped lang="scss">
:deep(#silderLeft) {
  width: 25%;
  display: flex;
}
:deep(#silderRight) {
  display: flex;
  border-radius: 6px;
  background: #fff;
}
.processApproval {
  height: 100%;
  flex-direction: column;
  overflow: hidden;
  .content {
    flex: 1;
    overflow: hidden;
    // background: #fff;
    border-radius: 6px;
    display: flex;
    flex-direction: column;
    .r-list-w {
      position: relative;
      overflow: scroll;
      // border-right: 1px solid #f1f1f1;
    }
    .r-list-w2 {
      position: relative;
      overflow: scroll;
      border-top-right-radius: 6px;
      border-bottom-right-radius: 6px;
      // border-right: 1px solid #f1f1f1;
    }
    .r-list-w:before {
      content: "";
      position: absolute;
      right: 0px;
      bottom: 20px;
      height: calc(100% - 40px);
      width: 1px;
      background-color: #f1f1f1;
    }
    ::-webkit-scrollbar {
      width: 0; /* 隐藏滚动条 */
      height: 0;
    }
    .title {
      overflow: hidden;
      text-overflow: ellipsis;
      white-space: nowrap;
      width: 100%;
      height: 47px;
      line-height: 47px;
      padding-left: 20px;
      font-size: 16px;
      font-family: PingFangSC-Medium, PingFang SC;
      font-weight: 500;
      color: #000;
      // margin-bottom: 5px;
      cursor: pointer;
    }
    .typeName::-webkit-scrollbar {
      width: 0px; /* 设置滚动条的宽度 */
    }
    .list {
      width: 100%;
      height: 47px;
      line-height: 47px;
      padding-left: 20px;
      font-size: 14px;
      font-weight: 500;
      color: #333;
      font-family: PingFangSC-Medium, PingFang SC;
      cursor: pointer;
    }
    .list2 {
      width: 100%;
      height: 47px;
      line-height: 47px;
      padding-left: 20px;
      font-size: 14px;
      font-weight: 300;
      color: #333;
      cursor: pointer;
    }

    .bge5e {
      background: #edf3f9;
      font-weight: bold;
      color: $primary-color;
    }
    .scrollBox {
      display: flex;
      flex-direction: column;
      flex: 1;
      overflow: hidden;
    }
    .flow-auto {
      overflow-y: auto;
    }

    .right-top {
      padding: 10px;
      .w200 {
        width: 240px;
      }

      .right-button {
        display: flex;
        cursor: pointer;
        justify-content: center; /* 水平居中 */
        align-items: center; /* 垂直居中 */
        width: 95px;
        height: 30px;
        border-radius: 15px;
        border: 1px solid $primary-color;
        text-align: center;
        line-height: 26px;
        cursor: pointer;
        color: $primary-color;
        margin-left: 20px;
      }
    }

    .right-con {
      margin-bottom: 12px;
      // width: 334px;
      height: max-content;
      background: #f9f9f9;
      border-radius: 6px;
      padding: 17px 10px 5px 0px;
      .right-title {
        font-size: 16px;
        font-family: PingFangSC-Semibold, PingFang SC;
        font-weight: 600;
        color: #333333;
        padding-left: 18px;
        position: relative;
        margin-bottom: 20px;

        &::before {
          content: "";
          width: 4px;
          height: 18px;
          background: $primary-color;
          border-radius: 2px;
          position: absolute;
          left: 0;
          top: 3px;
        }
        .screen {
          color: #ff4b4b;
          font-size: 12px;
          font-family: PingFangSC, PingFang SC;
          font-weight: 400;
        }
      }
      .blue {
        color: $primary-color;
      }

      .con {
        width: 48%;
        background: #fff;
        height: 40px;
        margin-left: 10px;
        padding: 11px 14px 13px 10px;
        border-radius: 6px;
        font-size: 14px;
        color: #666;
        cursor: pointer;
        &:hover {
          background: #edf3f9;
          color: $primary-color;
          font-family: PingFangSC-Semibold, PingFang SC;
          font-weight: 500;
        }
      }
      .con-title {
        width: 100%;
        display: block;
        overflow: hidden;
        text-overflow: ellipsis;
        white-space: nowrap;
      }
    }
    .noData {
      position: relative;
      .return {
        position: absolute;
        top: 70%;
      }
    }
  }
}
</style>
