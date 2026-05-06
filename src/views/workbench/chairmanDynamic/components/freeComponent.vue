<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-09-09 15:41:01
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-04-19 15:27:14
 * @Description: 
 * @FilePath: \ztportal-web\src\views\workbench\chairmanDynamic\components\freeComponent.vue
 * 
-->
<template>
  <div class="frameComponent_tree" ref="frameComponentHeight">
    <el-tree-v2
      :data="treeData"
      accordion
      ref="treeRef"
      :show-checkbox="showCheckbox"
      :props="{ ...props.defaultProps, disabled: 'disabled' }"
      node-key="id"
      highlight-current
      :current-node-key="currentNodeKey"
      :check-strictly="true"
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
      <template #default="{ data }">
        <div class="treeData flex-box flex-between" :class="data.enableSelect === 0 ? 'forbiddenGesture' : ''">
          <div>{{ data.shortName }}</div>
          <!-- 根据type 类型 -->
          <div class="flex-box flex-ver-v" v-if="(data.isChild === false || data.isChild === true) && data.enableSelect === 1">
            <el-switch
              @change="changeSwitch(data)"
              v-model="data.isChild"
              class="ml5 mr5"
              style="--el-switch-on-color: #0063ce; --el-switch-off-color: #edf3f9"
            />
            全选
            <!-- <div class="type" :class="{ select: isChild === false }" @click="chooseTree(type, organizeId, shortName)">全选</div>
            <div class="type" :class="{ select: isChild === true }" @click="chooseTree(type, organizeId, shortName)">单选</div> -->
          </div>
        </div>
      </template>
    </el-tree-v2>
  </div>
</template>

<script setup lang="ts">
import { ref } from "vue";
import { ElTreeV2 } from "element-plus";
import { organization } from "@/components/AllTree/type";
import { myScopeTree } from "@/api/index";
import { TreeKey } from "element-plus/es/components/tree/src/tree.type";
import { disposeTreeRecursion, relevanceFree, getTreeLis } from "@/utils/index";
const props = withDefaults(defineProps<organization.FrameCom>(), {
  width: "187px",
  itemSize: 47,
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
const emits = defineEmits(["update:organizeId", "staffList", "chooseParentId", "checkChange"]);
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
const checkChange = (data: any, checked: boolean) => {
  nextTick(() => {
    treeRef.value!.setChecked(data.id, checked);
  });
};
const handleCheck = (curPerNode: any, status: any) => {
  console.log(curPerNode, status);
};
const getTree = async () => {
  if (props.accessCode) {
    let postData = {
      accessCode: props.accessCode
    };
    let data = await myScopeTree(postData);
    if (data.code === 20000) {
      treeData.value = relevanceFree([data.data]);
      console.log(treeData.value);
      // 递归 有权限的 enableSelect为1
      let treeResult: any = disposeTreeRecursion([data.data], "enableSelect", 1, "id", true);
      currentNodeKey.value = treeResult.val;
      nextTick(() => {
        treeRef.value?.setExpandedKeys(treeResult.TreeKeyArray);
      });
      treeResult.val && updateId(treeResult.val);
      treeResult.val && updateStaffList(treeResult.val);
    }
  }
  if (props.height) {
    height.value = props.height;
  } else {
    height.value = frameComponentHeight.value?.offsetHeight;
  }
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
        cursor: pointer;
        margin-right: 15px;
        color: var(--el-color-primary);
      }
      .select {
      }
    }
  }
}
</style>
