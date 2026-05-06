<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-09-09 15:41:01
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-06-13 10:17:28
 * @Description: 
 * @FilePath: \ztportal-web\src\views\workbench\cooperate\components\frameComponent.vue
 * 
-->
<template>
  <div class="frameComponent_tree">
    <el-tree
      v-if="props.accessCode"
      ref="treeRef"
      :data="treeData"
      accordion
      :props="{ class: customNodeClass, ...props.defaultProps }"
      node-key="id"
      highlight-current
      :current-node-key="currentNodeKey"
      :default-expanded-keys="defaultExpandedKeys"
      @node-click="handleNodeClick"
      class="frame_tree"
    >
      <template #default="{ data }">
        <span :class="data.enableSelect === 0 ? 'forbiddenGesture' : ''">{{ data.shortName }}</span>
      </template>
    </el-tree>
    <el-tree
      v-else
      :data="treeData"
      accordion
      :props="{ class: customNodeClass, ...props.defaultProps }"
      lazy
      node-key="id"
      highlight-current
      :load="load"
      :default-expanded-keys="props.defaultExpandedKeys"
      :current-node-key="currentNodeKey"
      @node-click="handleNodeClick"
      class="frame_tree"
    />
  </div>
</template>

<script setup lang="ts">
import { ref } from "vue";
import { ElTree } from "element-plus";
import { organization } from "../type";
import { organizeTree } from "@/api/index";
import { organizeTreeList, myScopeTree } from "@/api";
import { disposeTreeRecursion } from "@/utils";
// import type Node from "element-plus/es/components/tree/src/model/node";
const props = withDefaults(defineProps<organization.FrameCom>(), {
  title: "组织架构",
  level: 1,
  accessCode: null,
  defaultExpandedKeys: () => [],
  defaultProps: () => ({})
});
const defaultExpandedKeys: any = ref([]);
// , node: Node
const customNodeClass = (data: any) => {
  if (data.isPenultimate) {
    return "is-penultimate";
  }
  return "is-penultimate";
};
const treeRef = ref();
const lazyData = ref();
let treeData = ref<organization.TreeData[]>([]);
const { proxy } = getCurrentInstance() as any;
const $ElMessage = proxy.$ElMessage;
const handleNodeClick = (data: { id: number; enableSelect: number }) => {
  //有accessCode 说明是后台页面 区分 通讯录页面 没有accessCode
  if (data.enableSelect === 0 && props.accessCode) {
    $ElMessage.warning({ message: "暂无查看权限" });
    return false;
  } else {
    updateId(data.id);
    updateStaffList(data.id);
  }
};
const emits = defineEmits(["update:organizeId", "staffList"]);
const getTree = async (val: any) => {
  // console.log(val, "getTree");
  let data;
  if (props.level === 1) {
    data = await organizeTree();
    if (data.code === 20000) {
      treeData.value = [data.data];
      currentNodeKey.value = data.data.id;
      updateId(data.data.id);
      updateStaffList(data.data.id);
    }
  } else if (props.level === 2) {
    if (props.accessCode) {
      let postData = {
        accessCode: props.accessCode
      };
      data = await myScopeTree(postData);
      if (data.code === 20000) {
        treeData.value = [data.data];
        lazyData.value = [data.data];
        currentNodeKey.value = val;
        // enableSelect 1 可选 //递归出来 enableSelect为1的数据 一级一级查
        let treeResult: any = disposeTreeRecursion([data.data], "enableSelect", 1, "id", true);
        nextTick(() => {
          console.log(treeRef.value);
          treeRef.value && treeRef.value?.setCurrentKey(treeResult.TreeKeyArray[0], true);
        });
        defaultExpandedKeys.value = treeResult.TreeKeyArray;
        treeResult.val && updateId(treeResult.val);
        treeResult.val && updateStaffList(treeResult.val);
      }
    } else {
      let postData = {
        parentId: val || ""
      };
      data = await organizeTreeList(postData);
      if (data.code === 20000) {
        if (!val) {
          //只有第一级的时候赋值
          treeData.value = data.data.array;
        }
        if (data.data.array.length) {
          data.data.array.forEach((item: { leaf: number | boolean }) => {
            item.leaf = item.leaf === 1 ? false : true;
          });
        }
        lazyData.value = data.data.array;
        currentNodeKey.value = val;
        updateId(val || data.data.array[0]?.id);
        updateStaffList(val || data.data.array[0]?.id);
      }
    }
  }
  // console.log(data, "data");
};
const load = (node: any, resolve: any) => {
  if (props.level === 2 && node.level !== 0) {
    setTimeout(async () => {
      await getTree(node.data.organizeId);
      resolve(lazyData.value);
    }, 400);
  }
};

const updateId = (id: number) => {
  // console.log(id, "id");
  emits("update:organizeId", id);
};
const updateStaffList = (id: number) => {
  emits("staffList", id, "refresh");
};
//默认 当前选中的节点

const currentNodeKey: any = ref();
onMounted(() => {
  getTree("");
});
defineExpose({ getTree });
</script>

<style scoped lang="scss">
.frameComponent_tree {
  background-color: var(--el-color-white);
  min-width: 187px;
  max-width: 487px;
  flex: 1;
  width: 100%;
  overflow: auto;
  // border-radius: 6px;

  .tree_title {
    font-size: 16px;
    font-weight: 600;
    color: var(--el-menu-text-color);
  }

  :deep(.frame_tree) {
    flex: auto;
    color: var(--el-menu-text-color);

    .el-icon {
      font-size: 14px;
    }
    .el-tree-node__content {
      line-height: 47px;
      height: 47px;
      // width: max-content;
      box-shadow: inset 0px -1px 0px 0px #f0f0f0;
    }
  }
  ::-webkit-scrollbar {
    width: 0; /* 隐藏滚动条 */
    height: 0;
  }

  ::-webkit-scrollbar-thumb {
    background: transparent; /* 滚动条thumb颜色 */
    border-radius: 5px; /* 滚动条thumb圆角 */
  }

  ::-webkit-scrollbar-track {
    background: #eee; /* 滚动条轨道颜色 */
    border-radius: 5px; /* 滚动条轨道圆角 */
  }
}
</style>
