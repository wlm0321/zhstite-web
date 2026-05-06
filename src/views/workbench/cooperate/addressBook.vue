<template>
  <div class="personnelManage flex-box">
    <!-- left tree -->
    <drogFlex>
      <template #left>
        <div class="personnelTree flex-box flex-direction-c">
          <div class="tree_title flex-box mb14 ml14">
            <span class="titlt">{{ title }}</span>
            <span v-if="stringOperator('029335')" class="flex-box tongxunluIcon" @click="gotoAddress"
              ><svgIcon icon-class="icon-tongxundizhi-01" class="tongxunlu-icon"></svgIcon>
              <span class="text ml4">通讯地址</span>
            </span>
          </div>
          <frameComponentTree
            v-model:organizeId="organizeId"
            :defaultProps="defaultProps"
            :defaultExpandedKeys="[1]"
            :level="2"
            :access-code="null"
            @staff-list="resetStaffList"
          ></frameComponentTree>
        </div>
      </template>
      <template #right>
        <!-- right table -->
        <div class="post_table flex-box flex-direction-c">
          <t-adaptive-page
            class="table"
            :opts="opts"
            row-key="id"
            @page-change="handlesCurrentChange"
            @size-change="handlesSizeChange"
            :table="postState.table"
            :columns="postState.table.columns"
            height="100%"
            :header-cell-style="headerCellStyle"
            stripe
          >
            <template #title>
              <el-input
                class="mr10"
                v-model="postState.queryData.search"
                style="width: 228px"
                clearable
                placeholder="请输入关键字"
              >
                <template #prefix>
                  <el-icon color="#2E65DF">
                    <Search />
                  </el-icon>
                </template>
              </el-input>
              <el-button @click="conditionEnter" type="primary">搜索</el-button>
            </template>

            <template #name="{ scope }">
              <div class="name">{{ scope.row.name }}</div>
            </template>
            <template #postName="{ scope }">
              <el-popover
                v-if="scope.row.posts.length > 1"
                trigger="click"
                popper-style="width: 380px;
                  background: #efefef !important;
                  box-shadow: 0px 13px 27px 0px rgba(0,0,0,0.15);
                  border-radius: 8px;
                  border: 1px solid #E6E6E6;"
              >
                <!-- 表格 -->
                <template #reference>
                  <div class="flex-box flex-ver-v" style="cursor: pointer">
                    <svgIcon
                      class="svgIcon"
                      icon-class="icon-gangweixuqiuguanli-gangweixuqiuguanli-danweixuqiu-gangweixiangqing"
                    ></svgIcon>
                    <div class="postName">{{ scope.row.postName }}</div>
                  </div>
                </template>
                <!-- 弹框 -->
                <template #default>
                  <div class="infoDialog flex-box flex-direction-c">
                    <div class="flex-box">
                      <!-- <div class="avatar">
                        <img v-if="scope.row.avatar" class="avatarImg mr12" :src="scope.row?.avatar" />
                        <span v-else class="lasName">{{ disposeName(scope?.row?.name || "") }}</span>
                      </div> -->
                      <!-- <el-avatar  :size="50" :src="" /> -->
                      <!-- <div class="text-box mt9">
                        <div class="strongText">{{ scope.row.name }}</div>
                        <div class="phontNumber mt6">{{ scope.row.phone }}</div>
                      </div> -->
                      <!-- <img src="@/assets/fullcalendar/close.png" class="close" /> -->
                    </div>
                    <!-- 职位 -->
                    <div class="flex-box">
                      <img class="dialogIcon" src="@/assets/workbench/addressBook/postName.png" />
                      <div>
                        <div v-for="(item, index) in scope.row.posts" :key="index + item" class="posts">
                          <div v-if="item.onJob === 1">
                            <div class="strongText flex-box flex-ver-v">
                              {{ item.postName }}
                              <div v-if="item.type === 101" class="up ml5 flex-box flex-ver">主</div>
                            </div>

                            <div class="thinText mt10">{{ item.companyName }} / {{ item.organizeName }}</div>
                          </div>
                        </div>
                      </div>
                    </div>
                    <!-- <div class="flex-box flex-ver-v mt12">座机
                      <img class="dialogIcon" src="@/assets/workbench/addressBook/landLine.png" />
                      <div class="numberText">{{ scope.row.landLine ? scope.row.landLine : "-" }}</div>
                    </div>
                    <div class="flex-box flex-ver-v mt11">邮箱
                      <img class="dialogIcon" src="@/assets/workbench/addressBook/mail.png" />
                      <div class="numberText">{{ scope.row.email ? scope.row.email : "-" }}</div>
                    </div> -->
                  </div>
                </template>
              </el-popover>
              <div v-else class="postName">{{ scope.row.postName }}</div>
            </template>
            <template #message="{ scope }">
              <div class="message flex-box flex-ver" @click="goSend(scope.row)">
                <el-icon><Message /></el-icon>
              </div>
            </template>
          </t-adaptive-page>
        </div>
      </template>
    </drogFlex>
  </div>
</template>

<script setup lang="ts">
import { ref } from "vue";
import drogFlex from "@/components/dragFlex/index.vue";
// import { isString, isArray } from "@/utils/is";
import { stringOperator } from "@/utils";
import { useRouter } from "vue-router";
import frameComponentTree from "./components/frameComponent.vue";
const router = useRouter();
const title = ref("组织架构");
const organizeId = ref();

//默认 当前选中的节点

const defaultProps = {
  children: "childrens",
  label: "shortName",
  isLeaf: "leaf"
};
// 表头样式
const headerCellStyle = ref({
  background: "#EFEFEF"
});
// const disposeName = (val: unknown) => {
//   if (val && isString(val)) {
//     return val.substring(val.length - 2);
//   }
//   if (isArray(val)) {
//     return val;
//   }
// };
// frame_table
const postState = reactive({
  queryData: {
    name: "", // 组织名称
    phone: "",
    search: ""
  },
  table: {
    // firstColumn: { type: "index", fixed: true },
    total: 0,
    currentPage: 1,
    pageSize: 20,
    data: [],
    // 表头数据
    columns: [
      { prop: "name", label: "姓名", width: "100px", slotName: "name" },
      { prop: "companyName", label: "单位", width: "375px" },
      { prop: "organizeName", label: "部门" },
      { prop: "postName", label: "岗位", width: "180px", slotName: "postName" },
      { prop: "phone", label: "手机", width: "135px" },
      { prop: "areaCode", label: "区号" },
      { prop: "landLine", label: "座机" },
      { prop: "message", label: "信息", width: "60px", fixed: "right", slotName: "message" }
    ]
  }
});
const opts = computed(() => {
  return {};
});
const { proxy } = getCurrentInstance() as any;

// 点击查询按钮
const conditionEnter = () => {
  postState.table.currentPage = 1;
  // postState.queryData = data;
  getStaffList(organizeId.value);
};
// 0416 新增临时账号 不查临时账号
const getStaffList = async (id: number, val?: string) => {
  let postData = {
    organizeId: id,
    page: val === "refresh" ? 1 : postState.table.currentPage,
    size: postState.table.pageSize,
    ...postState.queryData
  };
  let res = await proxy.$api.staffList(postData);
  if (res.code === 20000) {
    // postState.table.data = res.data.array;
    postState.table.data = res.data.array.map((item: any) => ({
      ...item,
      posts: item.posts.filter((post: any) => post.onJob === 1)
    }));
    postState.table.total = res.data.totalSize;
  }
};
const resetStaffList = () => {
  postState.table.currentPage = 1;
  getStaffList(organizeId.value);
};
const handlesCurrentChange = (val: number) => {
  postState.table.currentPage = val;
  getStaffList(organizeId.value);
};
const handlesSizeChange = (val: number) => {
  postState.table.pageSize = val;
  getStaffList(organizeId.value);
};
const gotoAddress = () => {
  router.push({
    path: "/workbench/mailingAddress"
  });
};
const goSend = (item: any) => {
  router.push({
    path: "/workbench/email",
    query: { staffId: item.staffId, name: item.name }
  });
};
onMounted(() => {
  // getStaffList();
});
</script>
<style lang="scss">
.el-popper.is-light,
.el-popper.is-light > .el-popper__arrow:before {
  background: #efefef !important;
}
</style>
<style scoped lang="scss">
.el-popover.el-popper {
  .infoDialog {
    padding: 6px;
  }
  .avatar {
    margin-right: 12px;
    width: 50px;
    height: 50px;
    overflow: hidden;
    text-align: center;
    border-radius: 50%;
    background-color: #e3ecff;
    line-height: 50px;
    color: $primary-default-color;
    .avatarImg {
      // max-width: 100%; /* 图片宽度不超过容器宽度 */
      // max-height: 100%; /* 图片高度不超过容器高度 */
      // object-fit: contain; /* 裁剪并保持宽高比 */
      object-fit: cover;
      object-position: center;
      width: 50px !important;
      height: 50px !important;
      border-radius: 50%;
    }
    .lasName {
      white-space: nowrap;
      font-size: 12px;
      font-weight: 600;
    }
  }
  .dialogIcon {
    margin-right: 6px;
    height: 14px;
    width: 14px;
  }
  .posts {
    margin-top: 12px;
  }
  .posts:first-child {
    margin-top: 0px;
  }
  .strongText {
    font-family: PingFangSC, PingFang SC;
    font-weight: 500;
    font-size: 14px;
    color: #333333;
    line-height: 14px;
    text-align: left;
    font-style: normal;
    .up {
      background: #ff7671;
      color: #fff;
      font-size: 11px;
      font-weight: 600;
      text-align: center;
      border-radius: 50%;
      width: 15px;
      height: 15px;
    }
  }
  .strongText:first-child {
    margin-top: 0;
  }
  .thinText {
    font-family: PingFangSC, PingFang SC;
    font-weight: 400;
    font-size: 12px;
    color: #999999;
    line-height: 12px;
    text-align: left;
    font-style: normal;
  }
  .phontNumber {
    height: 12px;
    font-family: PingFangSC, PingFang SC;
    font-weight: 400;
    font-size: 12px;
    color: #333333;
    line-height: 12px;
    text-align: left;
    font-style: normal;
  }
  .numberText {
    height: 12px;
    font-family: PingFangSC, PingFang SC;
    font-weight: 400;
    font-size: 12px;
    color: #333333;
    line-height: 12px;
    text-align: left;
    font-style: normal;
  }
}
.personnelManage {
  height: 100%;

  .personnelTree {
    padding: 13px 0 0px 0px;
    width: auto;
    height: 100%;
    .tree_title {
      cursor: pointer;
      justify-content: space-between;
      margin-right: 10px;
      .titlt {
        font-size: 16px;
        font-weight: 600;
        color: var(--el-menu-text-color);
      }
      .tongxunluIcon {
        justify-content: center;
        padding: 5px 6px;
        width: 76px;
        height: 22px;
        background: #dee8f4;
        border-radius: 4px;
        font-size: 16px;
        font-weight: 600;
        color: var(--el-menu-text-color);
        cursor: pointer;
      }
      .tongxunlu-icon {
        width: 12px;
        height: 12px;
        color: #00489f;
      }
      .text {
        font-weight: 400;
        font-size: 12px;
        color: #004a9a;
        line-height: 12px;
        height: 12px;
      }
    }
  }

  :deep(.post_table) {
    width: 100%;
    height: 100%;
    .name {
      font-weight: 600;
    }
    .postName {
      padding-left: 20px;
      font-weight: 400;
    }
    .message {
      cursor: pointer;
      font-size: 16px;
      color: #004a9a;
    }
    .svgIcon {
      cursor: pointer;
      margin-right: 5px;
      width: 16px;
      height: 16px;
      min-width: 16px;
      min-height: 16px;
    }

    .right-button {
      width: 95px;
      height: 30px;
      border-radius: 15px;
      border: 1px solid $primary-color;
      text-align: center;
      line-height: 26px;
      cursor: pointer;
      color: $primary-color;
      margin-left: 20px;
      .icon {
        vertical-align: middle;
        margin-right: 4px;
      }
    }
    .header_title {
      margin-left: 0;
      flex: none;
      width: 80%;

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
}
</style>
