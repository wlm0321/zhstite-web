<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-09-09 15:41:01
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-04-11 16:00:59
 * @Description: 
 * @FilePath: \ztportal-web\src\views\system\organizationFrame\components\freeComponent.vue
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
      :check-strictly="true"
      :default-expanded-keys="defaultExpandedKeys"
      class="frame_tree"
      :height="height"
      :expand-on-click-node="false"
      :item-size="props.itemSize"
      :filter-method="filterMethod"
    >
      <template #default="{ data }">
        <div class="treeData flex-box flex-between">
          <div>{{ data.shortName }}</div>
          <div class="flex-box flex-ver-v" v-if="data.isChild === false || data.isChild === true">
            <el-switch
              @change="changeSwitch(data)"
              v-model="data.isChild"
              class="ml5 mr5"
              style="--el-switch-on-color: #0063ce; --el-switch-off-color: #edf3f9"
            />
            全选
          </div>
        </div>
      </template>
    </el-tree-v2>
  </div>
</template>

<script setup lang="ts">
import { ref } from "vue";
import { ElTreeV2 } from "element-plus";
import { organization } from "./type";
import { myScopeTree } from "@/api/index";
import { TreeKey } from "element-plus/es/components/tree/src/tree.type";
import { relevanceFree, getTreeLis } from "@/utils/index";
const props = withDefaults(defineProps<organization.FrameCom>(), {
  width: "187px",
  itemSize: 47,
  accessCode: null,
  defaultExpandedKeys: () => [],
  defaultCheckedKeys: () => [],
  showCheckbox: false, //	节点是否可被选择 展示复选框
  slotName: null,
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
// const setChecked = (val: TreeKey, bol: boolean) => {
//   treeRef.value!.setChecked(val, bol);
// };
const setCheckedKeys = (val: TreeKey[]) => {
  treeRef.value!.setCheckedKeys(val);
};
const filterMethod = (query: string, node: any) => {
  return node.shortName!.includes(query);
};
const getNode = () => {
  return treeRef.value!.getCheckedNodes();
};
let treeData = ref<organization.TreeData[]>([]);
const changeSwitch = (data: any) => {
  if (data.isChild) {
    let idsList = getTreeLis(data.childrens);
    nextTick(() => {
      idsList.forEach((item: any) => {
        treeRef.value!.setChecked(data.id, true);
        treeRef.value!.setChecked(item.id, true);
      });
    });
  } else {
    let idsList = getTreeLis(data.childrens);
    nextTick(() => {
      idsList.forEach((item: any) => {
        treeRef.value!.setChecked(data.id, false);
        treeRef.value!.setChecked(item.id, false);
      });
    });
  }
};
const getTree = async () => {
  let postData = {
    accessCode: props.accessCode
  };
  let data = await myScopeTree(postData);
  if (data.code === 20000) {
    treeData.value = relevanceFree([data.data]);
  }
  if (props.height) {
    height.value = props.height;
  } else {
    height.value = frameComponentHeight.value?.offsetHeight;
  }
  return;
};

//默认 当前选中的节点
const currentNodeKey = ref();
onMounted(() => {
  // getTree();
});
defineExpose({ filterMethod, onChangeQueryChanged, getNode, treeRef, setCheckedKeys, treeData, getTree });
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
      align-items: center;
      .type {
        margin-right: 15px;
        color: var(--el-color-primary);
      }
    }
  }
}
</style>
