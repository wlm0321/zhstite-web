<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-10-13 17:07:13
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-06-13 10:33:22
 * @Description: 
 * @FilePath: \ztportal-web\src\views\system\organizationFrame\components\configRoleManage.vue
 * 
-->
<template>
  <div class="configRoleManage">
    <breadcrumb
      class="ml20"
      :breadcrumbList="breadcrumbList"
      value="roleManage"
      :breadcrumbTitle="breadcrumbTitle"
      @tab-back="tabBack"
    ></breadcrumb>
    <el-scrollbar>
      <div class="role_detail">
        <div class="text">角色信息</div>
        <t-layout-page class="content">
          <t-detail :descData="DataSource.descData" :descColumn="3">
            <template #createTime>
              <span>{{ parseTime(DataSource.descData[2].value, "{y}-{m}-{d} {h}:{i}") }}</span>
            </template>
          </t-detail>
        </t-layout-page>
        <!-- 权限配置 -->
        <div class="text">权限配置</div>
        <div class="configRoleTree">
          <div class="checkLabel">
            <el-checkbox
              :indeterminate="isIndeterminate"
              v-model="AllTree"
              label="全部配置"
              size="large"
              @change="changeTreeStatus"
            />
          </div>
          <el-tree-v2
            ref="rollTree"
            :data="data"
            :props="roleProps"
            :height="478"
            :item-size="47"
            node-key="id"
            @check="handleCheck"
            show-checkbox
            :default-expanded-keys="defaultExpandedKeys"
          >
          </el-tree-v2>
        </div>
        <!-- btn -->
        <div class="role_btn mt10 flex-box">
          <el-button class="save" type="primary" :loading="loading" @click="saveRoleConfig">保存</el-button>
          <el-button class="save" @click="reset">重置</el-button>
        </div>
      </div>
    </el-scrollbar>
    <!-- 详情 -->
  </div>
</template>

<script setup lang="ts">
import breadcrumb from "@/components/breadcrumb/index.vue";
import { roleInfo, accessTree, roleEdit } from "@/api/System/roleManage/index";
import { useRouter, useRoute } from "vue-router";
import { parseTime } from "@/utils";
import { useTabsStore } from "@/store/modules/tabs";
import { ElMessage } from "element-plus";
import { cloneDeep } from "lodash";
import { useUserStore } from "@/store/modules/user";
import { TreeNodeData, TreeKey, TreeData } from "element-plus/es/components/tree/src/tree.type";
const tabsStore = useTabsStore();
const router = useRouter();
const route = useRoute();
const rollTree = ref();
const userStore = useUserStore();
let isIndeterminate = ref(false); //全选按钮
const parentIdKeys = ref<number[]>([]); //树级 第一类大菜单
const breadcrumbTitle = ref("返回");
const breadcrumbList = reactive([
  { name: "角色管理", path: "/organizationFrame" },
  { name: "权限配置", path: "" }
]);
const roleProps = {
  value: "accessId",
  label: "name",
  children: "children"
};
const loading = ref(false);
const AllTree = ref(true);
const changeTreeStatus = (val: any) => {
  isIndeterminate.value = false; //设置全选按钮样式不为半选
  if (val) {
    let CurrentKey = rollTree.value.getCurrentKey() || [];
    parentIdKeys.value.map(item => {
      !CurrentKey.includes(item) ? rollTree.value.setChecked(item, true) : "";
    });
  } else {
    rollTree.value.setCheckedKeys([]);
  }
};
const parentAccessIds = ref();
const accessIds = ref<TreeKey[]>([]); //重置勾选的数组 包含未勾选
const AllAccessIds = ref<TreeKey[]>([]); //重置勾选的数组
const notSelectedAccessIds = ref<TreeKey[]>([]); //重置勾选的数组
const defaultExpandedKeys = ref(); //默认展开的节点的 key 的数组
const handleCheck = (
  data: TreeNodeData,
  info: { checkedKeys: TreeKey[]; checkedNodes: TreeData; halfCheckedKeys: TreeKey[]; halfCheckedNodes: TreeData }
) => {
  // 判断全选
  let selectAll = parentIdKeys.value.every(item => info.checkedKeys.includes(item));
  parentAccessIds.value = info.halfCheckedKeys;
  accessIds.value = info.checkedKeys;
  //选择框
  isIndeterminate.value = !info.checkedKeys.length ? false : !selectAll; //设置全选按钮样式不为半选
  AllTree.value = selectAll;
};
const saveRoleConfig = async () => {
  let postData = {
    roleId: route.query.roleId,
    accessIds: [...accessIds.value, ...rollTree.value?.getHalfCheckedKeys()]
    // parentAccessIds: parentAccessIds.value
  };
  let res = await roleEdit(postData);
  if (res.code === 20000) {
    ElMessage({ type: "success", message: "编辑成功" });
    await userStore.GetInfo();
    tabBack(breadcrumbList[0]);
  }
};
let data = ref([]);
const tabBack = (val: any) => {
  console.log(val);
  tabsStore.setSystemState("organizationValue", "roleManage");
  router.push(val.path);
};
const DataSource: any = reactive({
  descData: [
    {
      label: "角色名称:",
      fieldName: "name",
      value: ""
    },
    {
      label: "创建人:",
      fieldName: "operatorName",
      value: ""
    },
    {
      label: "创建时间:",
      fieldName: "createTime",
      slotName: "createTime",
      value: ""
    },
    {
      label: "角色描述:",
      fieldName: "description",
      value: ""
    }
  ]
});
const getRoleInfo = async () => {
  let postData = {
    roleId: route.query.roleId
  };
  let res = await roleInfo(postData);
  if (res.code === 20000) {
    DataSource.descData.map((item: { value: any; fieldName: string | number }) => {
      item.value = res.data[item.fieldName];
    });
    accessIds.value = cloneDeep(res.data.accessIds);
    AllAccessIds.value = cloneDeep(res.data.accessIds);
    notSelectedAccessIds.value = res.data.notSelectedAccessIds;
    rollTree.value.setCheckedKeys(res.data.accessIds, true);
    nextTick(() => {
      res.data.notSelectedAccessIds.map((item: any) => {
        rollTree.value?.setChecked(item, false);
      });
      let checkStatus = parentIdKeys.value.every((item: any) => res.data.accessIds.includes(item));
      isIndeterminate.value = !res.data.accessIds.length ? false : checkStatus; //设置全选按钮样
      AllTree.value = checkStatus;
    });
  }
};
const reset = () => {
  getRoleInfo();
};
const getAccessTree = async () => {
  let res = await accessTree();
  if (res.code === 20000) {
    data.value = res.data.children;
    res.data?.children.map((item: { accessId: any }) => {
      parentIdKeys.value.push(item.accessId);
    });
    getRoleInfo();
  }
};
onMounted(async () => {
  await getAccessTree();
});
</script>

<style scoped lang="scss">
.configRoleManage {
  width: 100%;
  overflow: hidden;
  background: #fff;
  display: flex;
  flex-direction: column;
  border-radius: 6px;
  .role_detail {
    padding: 30px 50px;
    display: flex;
    flex-direction: column;

    .text {
      font-weight: 600;
      font-size: 18px;
    }

    .content {
      padding: 20px 0;
    }
    .configRoleTree {
      width: 60%;
      background: #f9f9f9;
      border-radius: 6px;
      padding: 10px;
      .checkLabel {
        padding: 0 6px;
        height: 47px;
        line-height: 47px;
        background: #efefef;
        box-shadow: inset 0px -1px 0px 0px #f0f0f0;
        border-radius: 6px 6px 0px 0px;
      }
      :deep(.el-tree) {
        overflow-y: scroll;
        .el-tree-node__content,
        .el-tree-node {
          box-shadow: inset 0px -1px 0px 0px #f0f0f0;
          border-bottom: 1px solid #f0f0f0;
        }
      }
    }
    .role_btn {
      justify-content: flex-start;
      width: 60%;
      .el-button {
        width: 100px;
        height: 32px;
      }
    }
  }
}
</style>
