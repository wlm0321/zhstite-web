<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-09-09 15:41:01
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-03-20 17:20:30
 * @Description: 
 * @FilePath: \ztportal-web\src\views\workbench\manageSystem\components\freeComponent.vue
 * 
-->
<template>
  <div class="frameComponent_tree" ref="frameComponentHeight">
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
        <div class="treeData flex-box flex-between">
          <div>{{ data.shortName }}</div>
          <!-- 根据type 类型 -->
          <div class="flex-box flex-ver-v" v-if="data.isChild === false || data.isChild === true">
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
  console.log(data, checked);
  //全选
  // if (!data.isChild) {
  //   // 选中 勾选 所有下级
  //   if (checked) {
  //     //返回的下级一维数组集合
  //     let idsList = getTreeLis(data.childrens);
  //     console.log(idsList, "idsList");
  //     nextTick(() => {
  //       idsList.forEach((item: any) => {
  //         treeRef.value!.setChecked(item.id, true);
  //       });
  //     });
  //   } else {
  //     let idsList = getTreeLis(data.childrens);
  //     console.log(idsList, "idsList");
  //     nextTick(() => {
  //       idsList.forEach((item: any) => {
  //         treeRef.value!.setChecked(item.id, false);
  //       });
  //     });
  //   }
  // }
  nextTick(() => {
    treeRef.value!.setChecked(data.id, checked);
  });
};
const handleCheck = (curPerNode: any, status: any) => {
  console.log(curPerNode, status);
  // if (curPerNode.isChild) {
  //   //全选
  // } else {
  //   //单选
  // }
  // // 获取被选择节点ID数组
  // let selectedNodeKeyArr = status.checkedKeys;
  // console.log(selectedNodeKeyArr, "selectedNodeKeyArr");
  // 初始化被选择节点的各层级父节点ID集合
  // 这里要使用set集合，而不能用数组，因为权限树分为三层，会出现二层和三层节点拥有相同顶层节点的情况，需要去重
  // let selectedNodeParentKeySet: any = new Set();
  // selectedNodeKeyArr.forEach((nodeKey: any) => {
  //   // 获取当前节点的ID
  //   let curNodeKey = nodeKey;
  //   // 循环遍历当前节点各层级父节点，直到顶层节点为止，顶层节点的父节点ID为0
  //   while (currentNodeKey.value != curNodeKey) {
  //     // 根据当前节点ID，获得当前节点对象
  //     let curNode: any = treeRef.value!.getNode(curNodeKey);
  //     console.log(curNode, "curNode");
  //     // 从当前节点对象中获取父节点ID
  //     // 不能使用node.parent.data.id方法获取父节点id，原因是当遍历到顶层节点时，parent方法会报错，因为顶层节点没有父节点
  //     let parentID = curNode.data.parentId;
  //     // 判断当前节点的父节点ID是否为0，若为零说明已经遍历到顶层节点，不需要将ID添加到父节点ID集合
  //     if (currentNodeKey.value != parentID) {
  //       selectedNodeParentKeySet.add(parentID);
  //     }
  //     // 将当前节点的父节点ID赋值给当前节点ID参数，以便下一次循环遍历时作为获取目标节点对象的参数
  //     curNodeKey = parentID;
  //   }
  // });
  // console.log(selectedNodeParentKeySet, "selectedNodeParentKeySet");
  // // 将被选中节点的各层级父节点也置于选中状态
  // selectedNodeParentKeySet.forEach((parentKey: any) => {
  //   treeRef.value!.setChecked(parentKey, true);
  // });
  // 初始化取消选中节点id数组，该数组记录的是被取消选中节点以及下级各层子节点的ID
  //   let unSelectedNodeKeyArr = [];
  // 根据当前节点id是否包含在被选择节点id集合中判断，当前被操作节点是被选中，还是被取消选中
  // 当取消选择时才进行子节点状态变更

  //   emits("handleCheck");
};
const getTree = async () => {
  console.log(props.accessCode, "props.accessCode");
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
      // console.log(treeResult, "treeResult");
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
