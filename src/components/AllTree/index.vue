<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-09-09 15:41:01
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-09-13 15:26:25
 * @Description: 
 * @FilePath: \ztportal-web\src\components\AllTree\index.vue
 * 
-->
<template>
  <div class="frameComponent_tree" ref="frameComponentHeight">
    <!-- :check-strictly="props.special === 'scope'" -->
    <el-tree-v2
      :data="treeData"
      accordion
      ref="treeRef"
      :show-checkbox="showCheckbox"
      :props="{ ...props.defaultProps }"
      node-key="id"
      highlight-current
      :current-node-key="currentNodeKey"
      @node-click="handleNodeClick"
      @check-change="checkChange"
      @check="handleCheck"
      :default-expanded-keys="defaultExpandedKeys"
      :default-checked-keys="props.defaultCheckedKeys"
      class="frame_tree"
      :height="height"
      :expand-on-click-node="false"
      :item-size="props.itemSize"
      :filter-method="filterMethod"
    >
      <template #default="{ data: { shortName, type, organizeId, enableSelect } }" v-if="props.slotName">
        <div class="treeData flex-box flex-between">
          <div>{{ shortName }}</div>
          <!-- 根据type 类型 -->
          <template v-if="props.type || props.type === ''">
            <!-- type -->
            <div class="type" v-if="type === props.type" @click="chooseTree(type, organizeId, shortName)">选择</div>
            <div class="type" v-else-if="props.type === ''" @click="chooseTree(type, organizeId, shortName)">选择</div>
          </template>
          <!-- 4.15 新增全选组织不带上级目录 相对应的子目录不能勾选没有勾选的上级目录 展示传过来的指 或 手动改造需求的值 -->
          <template v-if="props.enableSelect">
            <div
              class="type"
              :class="enableSelect === 0 ? 'forbiddenGesture' : ''"
              v-if="enableSelect === props.enableSelect"
              @click="chooseTree(type, organizeId, shortName)"
            >
              选择
            </div>
          </template>
        </div>
      </template>
    </el-tree-v2>
  </div>
</template>

<script setup lang="ts">
import { ref } from "vue";
import { ElTreeV2 } from "element-plus";
import { organization } from "./type";
import { organizeTree, myScopeTree } from "@/api/index";
import { TreeNodeData, TreeKey, TreeData } from "element-plus/es/components/tree/src/tree.type";
import { disposeTreeRecursion } from "@/utils/index";
const props = withDefaults(defineProps<organization.FrameCom>(), {
  width: "187px",
  itemSize: 47,
  enableSelect: null,
  accessCode: null,
  defaultExpandedKeys: () => [],
  defaultCheckedKeys: () => [],
  showCheckbox: false, //	节点是否可被选择 展示复选框
  slotName: null,
  type: "101", //可用值:101:单位,102:部门
  defaultProps: () => ({}),
  scopeOrganizeIds: () => [],
  notSelectedScopeOrganizeIds: () => []
});
let defaultExpandedKeys = ref(props.defaultExpandedKeys); // 默认展开的节点数组
const frameComponentHeight = ref();
const height = ref(400 || props.height);
const treeRef = ref<InstanceType<typeof ElTreeV2>>();
const onChangeQueryChanged = (query: string) => {
  treeRef.value!.filter(query);
};
const setChecked = (val: TreeKey, bol: boolean) => {
  treeRef.value!.setChecked(val, bol);
};
const setCheckedKeys = (val: TreeKey[]) => {
  treeRef.value!.setCheckedKeys(val);
};
const filterMethod = (query: string, node: any) => {
  // console.log(query, node);
  return node.shortName!.includes(query);
};
const getNode = () => {
  return treeRef.value!.getCheckedNodes();
};
const emits = defineEmits(["update:organizeId", "staffList", "chooseParentId", "handleCheck", "checkChange"]);
let treeData = ref<organization.TreeData[]>([]);
const checkChange = (data: any, checked: boolean) => {
  // console.log(data, checked);
  // if (!props.special) {
  let info = {
    ...data,
    checked: checked
  };
  emits("checkChange", { info });
};
const handleNodeClick = (data: any) => {
  // 特殊处理 special 只有范围配置弹框走switch
  // 所有组织列表
  if (!props.accessCode) {
    updateId(data.id);
    updateStaffList(data.id);
  }
  // 有权限的组织接口 且能点击
  if (data.enableSelect === 1 && props.accessCode) {
    //有权限
    updateId(data.id);
    updateStaffList(data.id);
  }
};
const handleCheck = (
  data: TreeNodeData,
  info: { checkedKeys: TreeKey[]; checkedNodes: TreeData; halfCheckedKeys: TreeKey[]; halfCheckedNodes: TreeData }
) => {
  // if (!props.special) {
  emits("handleCheck", { info });
  // }
};
const getTree = async () => {
  if (props.accessCode) {
    let postData = {
      accessCode: props.accessCode
    };
    let data = await myScopeTree(postData);
    if (data.code === 20000) {
      treeData.value = [data.data];
      // 递归 有权限的 enableSelect为1
      let treeResult: any = disposeTreeRecursion([data.data], "enableSelect", 1, "id", true);
      currentNodeKey.value = treeResult.val;
      nextTick(() => {
        treeRef.value?.setExpandedKeys(treeResult.TreeKeyArray);
      });
      treeResult.val && updateId(treeResult.val);
      treeResult.val && updateStaffList(treeResult.val);
    }
  } else {
    let data = await organizeTree();
    if (data.code === 20000) {
      treeData.value = [data.data];
      currentNodeKey.value = data.data.id;
      updateId(data.data.id);
      updateStaffList(data.data.id);
      if (props.scopeOrganizeIds) {
        props.scopeOrganizeIds.map((item: any) => {
          setTimeout(() => {
            treeRef.value!.setChecked(item, true);
          }, 10);
        });
      }
      if (props.notSelectedScopeOrganizeIds) {
        props.notSelectedScopeOrganizeIds.map((item: any) => {
          setTimeout(() => {
            treeRef.value!.setChecked(item, false);
          }, 10);
        });
      }
    }
  }
  if (props.height) {
    height.value = props.height;
  } else {
    height.value = frameComponentHeight.value?.offsetHeight;
  }
};
const chooseTree = (val: number, organizeId: number, shortName: string) => {
  emits("chooseParentId", organizeId, shortName);
};
const updateId = (id: number) => {
  // console.log(id, "id");
  emits("update:organizeId", id);
};
const updateStaffList = (id: number) => {
  emits("staffList", id);
};
//默认 当前选中的节点
const currentNodeKey = ref();
onMounted(() => {
  getTree();
});
defineExpose({ filterMethod, onChangeQueryChanged, getNode, treeRef, setChecked, setCheckedKeys });
</script>

<style scoped lang="scss">
.frameComponent_tree {
  background-color: var(--el-color-white);
  // border-radius: 6px;
  flex: 1;
  min-width: 187px;
  width: 100%;
  display: flex;
  flex-direction: column;
  box-sizing: border-box;

  :deep(.frame_tree) {
    color: var(--el-menu-text-color);
    flex: auto;

    ::-webkit-scrollbar {
      right: 0;
      width: 1px;
    }

    .el-icon {
      font-size: 14px;
    }

    :deep(.el-tree-node__content) {
      line-height: 47px;
      height: 47px;
      box-shadow: inset 0px -1px 0px 0px #f0f0f0;
    }

    .el-tree-node {
      width: max-content;
    }

    .treeData {
      width: 100%;
      padding: 0 10px;

      .type {
        margin-right: 15px;
        color: var(--el-color-primary);
      }
    }
  }
}
</style>
