<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-09-28 16:02:07
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-04-11 16:01:47
 * @Description: 
 * @FilePath: \ztportal-web\src\views\system\organizationFrame\components\ScopeConfigDialog.vue
 * 
-->
<template>
  <dialogCom v-bind="DialogProps" ref="ScopeDialog" :customClass="'organizationDialog'" @submit="submit" @cancel="cancel">
    <div class="ScopeConfig flex-box flex-direction-c">
      <el-input :suffix-icon="Search" v-model="name" placeholder="请输入搜索关键词" @input="filterMethod" />
      <frameComponentTree
        v-if="ScopeDialog!.dialogVisible"
        :title="title"
        ref="dialogComTree"
        :type="props.type"
        :defaultExpandedKeys="[1]"
        :width="'100%'"
        class="mt10 mb10"
        :showCheckbox="true"
        :scopeOrganizeIds="props.currentRow.scopeOrganizeIds"
        :defaultCheckedKeys="props.currentRow.scopeOrganizeIds || []"
        :defaultProps="defaultProps"
        @handle-check="handleCheck"
        :accessCode="270916"
      >
      </frameComponentTree>
      <!-- submit btn -->
      <!-- <div class="btnSub flex-box flex-ver-h flex-ver-v">
        <el-button type="primary" @click="submit">提交</el-button>
        <el-button @click="ScopeDialog!.dialogVisible = false">取消</el-button>
      </div> -->
    </div>
  </dialogCom>
</template>

<script setup lang="ts">
import dialogCom from "@/components/dialog/index.vue";
import { Search } from "@element-plus/icons-vue";
import frameComponentTree from "./freeComponent.vue";
import { postEdit } from "@/api/System/station";
const { proxy } = getCurrentInstance() as any;
const $ElMessage = proxy.$ElMessage;
const DialogProps = { title: "范围配置", footer: true };
const name = ref("");
//注册emit
// const emits = defineEmits(["refresh"]);
let props = withDefaults(defineProps<{ type: number; currentRow: any }>(), {
  type: 102,
  currentRow: () => ({})
});
const dialogComTree = ref();
const ScopeDialog = ref<InstanceType<typeof dialogCom> | null>(null);
const title = ref("");
const defaultProps = {
  children: "childrens",
  label: "shortName"
};
const handleCheckData = ref();
//注册emit
const emits = defineEmits(["refresh"]);
const submit = async () => {
  console.log(dialogComTree.value.treeRef?.getCheckedKeys(), "submit");
  // 选中的 节点 key 的数组
  let scopeOrganizeIds = dialogComTree.value.treeRef?.getCheckedKeys();
  if (!scopeOrganizeIds) {
    $ElMessage.warning({ message: "请选择范围配置" });
    return;
  }
  let postData = {
    postId: props.currentRow.postId,
    scopeOrganizeIds: [...scopeOrganizeIds]
  };
  let res = await postEdit(postData);
  if (res.code === 20000) {
    $ElMessage.success({ message: "配置成功" });
    ScopeDialog.value!.dialogVisible = false;
    emits("refresh");
  }
};
const handleCheck = (val: any) => {
  console.log(val, "handleCheck");
  handleCheckData.value = val;
};
const filterMethod = (query: string) => {
  dialogComTree.value!.onChangeQueryChanged(query);
};
const openDialog = () => {
  name.value = "";
  ScopeDialog.value?.openDialog();
  nextTick(async () => {
    //初始化组织列表
    if (!dialogComTree.value?.treeData.length) {
      await dialogComTree.value.getTree();
      nextTick(() => {
        console.log(dialogComTree.value?.treeRef, props.currentRow.scopeOrganizeIds);
        props.currentRow.scopeOrganizeIds?.map((item: any) => {
          // setTimeout(() => {
          dialogComTree.value?.treeRef?.setChecked(item, true);
          // }, 10);
        });
      });
    } else {
      nextTick(() => {
        console.log(dialogComTree.value?.treeRef, props.currentRow.scopeOrganizeIds);
        props.currentRow.scopeOrganizeIds?.map((item: any) => {
          dialogComTree.value?.treeRef?.setChecked(item, true);
        });
      });
    }
  });
};
const cancel = () => {
  props.currentRow.scopeOrganizeIds?.map((item: any) => {
    dialogComTree.value?.treeRef?.setChecked(item, false);
  });
};
defineExpose({ openDialog });
</script>

<style scoped lang="scss">
:deep(.organizationDialog) {
  height: 660px;
}

.ScopeConfig {
  padding: 10px;
  box-shadow: 0px 0px 14px 0px rgba(0, 0, 0, 0.05);
  border-radius: 8px;
  border: 1px solid #e5e5e5;
  height: 505px;
  overflow: hidden;
  box-sizing: content-box;
  background: #fff;
}
</style>
