<template>
  <div class="management flex-box" ref="management">
    <breadcrumb
      class="breadcrumb"
      :breadcrumbList="breadcrumbList"
      :breadcrumbTitle="breadcrumbTitle"
      @tab-back="tabBack"
    ></breadcrumb>
    <drogFlex>
      <template #left>
        <div class="personnelTree flex-box flex-direction-c">
          <div class="tree_title mb14 ml14">{{ title }}</div>
          <el-input
            :suffix-icon="Search"
            v-model="parentId"
            placeholder="请输入搜索关键词"
            class="treeInput mb10"
            @input="onQueryChanged"
          />
          <frameComponentTree
            v-model:organizeId="organizeId"
            :access-code="708018"
            ref="dialogComTree"
            :width="'100%'"
            :defaultProps="defaultProps"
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
          >
            <template #title>
              <el-input
                class="mr10"
                v-model="postState.queryData.search"
                style="width: 228px"
                clearable
                placeholder="请输入关键词"
              >
                <template #prefix>
                  <el-icon color="#2E65DF">
                    <Search />
                  </el-icon>
                </template>
              </el-input>
              <el-button @click="conditionEnter" type="primary">搜索</el-button>
            </template>
            <template #toolbar>
              <el-button v-if="stringOperator('445383')" round type="primary" @click="addPerson()">
                <el-icon class="mr5"><CirclePlus /></el-icon>
                <span>新增人员</span>
              </el-button>
            </template>
            <template #name="{ scope }">
              <div class="name">{{ scope.row.name }}</div>
            </template>
          </t-adaptive-page>
        </div>
      </template>
    </drogFlex>
    <addPersonCom ref="addPersonRef"></addPersonCom>
  </div>
</template>

<script setup lang="ts">
import { ref } from "vue";
import frameComponentTree from "@/components/AllTree/index.vue";
import { Search } from "@element-plus/icons-vue";
import breadcrumb from "@/components/breadcrumb/index.vue";
import drogFlex from "@/components/dragFlex/index.vue";
import { useRouter } from "vue-router";
import { stringOperator } from "@/utils";
import addPersonCom from "./components/addPerson.vue";
const router = useRouter();
const parentId = ref();
const defaultProps = {
  children: "childrens",
  label: "shortName"
};
const addPersonRef = ref();
const organizeId = ref();
const title = ref("组织架构");
const dialogComTree = ref();
const onQueryChanged = (query: string) => {
  dialogComTree.value!.onChangeQueryChanged(query);
};
const breadcrumbTitle = ref("返回");
const breadcrumbList: any = reactive([
  { name: "通讯录", path: -1 },
  { name: "通讯录管理", path: "" }
]);
const tabBack = (val: any) => {
  router.push(val.path);
};
const opts = computed(() => {
  return {};
});
const postState = reactive({
  queryData: {
    search: "" // 姓名
  },
  table: {
    firstColumn: { type: "index", fixed: true },
    total: 0,
    currentPage: 1,
    pageSize: 20,
    data: [],
    // 表头数据
    columns: [
      { prop: "name", label: "姓名", width: "100px", slotName: "name" },
      { prop: "companyName", label: "单位", width: "220px" },
      { prop: "organizeName", label: "部门" },
      { prop: "postName", label: "岗位" },
      { prop: "phone", label: "手机" }
    ]
  }
});
const handlesCurrentChange = (val: number) => {
  postState.table.currentPage = val;
  getStaffList(organizeId.value);
};
const handlesSizeChange = (val: number) => {
  postState.table.pageSize = val;
  getStaffList(organizeId.value);
};
// 点击查询按钮
const conditionEnter = () => {
  // postState.queryData = data;
  getStaffList(organizeId.value);
};
const resetStaffList = () => {
  postState.table.currentPage = 1;
  getStaffList(organizeId.value);
};
const { proxy } = getCurrentInstance() as any;
const getStaffList = async (id: number, val?: string) => {
  let postData = {
    organizeId: id,
    page: val === "refresh" ? 1 : postState.table.currentPage,
    size: postState.table.pageSize,
    ...postState.queryData
  };
  let res = await proxy.$api.staffList(postData);
  if (res.code === 20000) {
    postState.table.data = res.data.array;
    postState.table.total = res.data.totalSize;
  }
};
const addPerson = () => {
  addPersonRef.value?.openDialog();
};
</script>

<style scoped lang="scss">
.management {
  width: 100%;
  height: 100%;
  flex-direction: column;
  .breadcrumb {
    padding: 10px 0px 10px 20px;
    background: #fff;
    height: 48px;
    margin-bottom: 10px;
  }
  .personnelTree {
    padding: 13px 0 0px 0px;
    width: auto;
    height: 100%;
    .tree_title {
      font-size: 16px;
      font-weight: 600;
      color: var(--el-menu-text-color);
    }
  }
  .treeInput {
    padding: 0 10px;
  }
  :deep(.post_table) {
    width: 100%;
    height: 100%;
    .name {
      font-weight: 600;
    }
    .header_wrap {
      justify-content: space-between;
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
      width: 30%;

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
