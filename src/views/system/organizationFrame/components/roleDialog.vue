<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-09-28 11:23:37
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2023-11-20 14:56:09
 * @Description: 
 * @FilePath: \ztportal-web\src\views\system\organizationFrame\components\roleDialog.vue
 * 
-->
<template>
  <div class="roleDialog">
    <dialogCom v-bind="DialogProps" ref="Dialog" :customClass="'organizationDialog'" @submit="submit">
      <div class="stationRole flex-box flex-direction-c">
        <el-input :suffix-icon="Search" v-model="searchName" placeholder="请输入搜索关键词" @input="filterMethod" />
        <div class="checkboxList mt10">
          <el-checkbox-group v-model="checkList">
            <el-checkbox :label="rolI.name" v-for="(rolI, rolJ) in searchRoleArray" :key="rolJ + 'roleArray'" class="checkbox" />
          </el-checkbox-group>
        </div>
        <!-- submit btn -->
        <!-- <div class="btnSub flex-box flex-ver-h flex-ver-v">
          <el-button type="primary" >提交</el-button>
          <el-button @click="Dialog!.dialogVisible = false">取消</el-button>
        </div> -->
      </div>
    </dialogCom>
  </div>
</template>

<script setup lang="ts">
import dialogCom from "@/components/dialog/index.vue";
import { Search } from "@element-plus/icons-vue";
import { roleList } from "@/api/System/role";
const { proxy } = getCurrentInstance() as any;
const $ElMessage = proxy.$ElMessage;
import { typeList, typeEdit } from "@/api/System/typeManage/index";
import { postEdit } from "@/api/System/station";
import { cloneDeep } from "lodash";
import { organization } from "../type";
const searchName = ref("");
const checkList = ref([]);
const roleArray = ref<organization.roleArray[]>([]);
const searchRoleArray = ref<organization.roleArray[]>([]);
const Dialog = ref<InstanceType<typeof dialogCom> | null>(null);
const DialogProps = { title: "角色配置", footer: true };
const openDialog = () => {
  searchName.value = "";
  checkList.value = [];
  Dialog.value?.openDialog();
  getRoleList();
};
//注册emit
const emits = defineEmits(["refresh"]);
let props = withDefaults(defineProps<{ currentRow: any; name: string }>(), {
  name: "",
  currentRow: () => ({})
});
// filter 角色列表
const filterMethod = (query: string) => {
  searchRoleArray.value = roleArray.value.filter(item => item.name.includes(query));
};
const submit = async () => {
  if (!checkList.value.length) {
    $ElMessage.warning({ message: "请选择角色" });
  }
  let res;
  let nameRole: any = roleArray.value.filter(item => checkList.value.some((che: string) => item.name === che));
  let roleIds: string[] = [];
  nameRole.map((item: { roleId: string }) => {
    roleIds.push(item.roleId);
  });
  if (props.name === "typeManage") {
    let postData = {
      type: props.currentRow.type,
      roleIds: roleIds
    };
    res = await typeEdit(postData);
  }
  if (props.name === "station") {
    let postData = {
      ...props.currentRow,
      roleIds: roleIds
    };
    // console.log(postData, "postData");
    res = await postEdit(postData);
  }

  if (res.code === 20000) {
    $ElMessage.success({ message: "配置成功" });
    Dialog.value!.dialogVisible = false;
    emits("refresh");
  }
};
const getRoleList = async () => {
  let res;
  if (props.name === "typeManage") {
    res = await typeList();
  }
  if (props.name === "station") {
    res = await roleList();
  }

  if (res && res.code === 20000) {
    let array = cloneDeep(res.data.array);
    roleArray.value = array;
    searchRoleArray.value = array;
    checkList.value = props.currentRow?.roleNames || [];
  }
};
onMounted(() => {});
defineExpose({ openDialog });
</script>

<style scoped lang="scss">
.checkboxList {
  height: 400px;
  background: #fff;
  border-radius: 6px;
  overflow: hidden;
  overflow-y: scroll;
  :deep(.el-checkbox-group) {
    flex-direction: column;
    flex-wrap: wrap;
    display: flex;
    .checkbox {
      height: 47px;
      line-height: 47px;
      font-size: 16px;
      margin-left: 6px;
      margin-right: 0;
      border-bottom: 1px solid #d9d9d9;
    }
  }
}
.stationRole {
  padding: 10px;
  box-shadow: 0px 0px 14px 0px rgba(0, 0, 0, 0.05);
  border-radius: 8px;
  border: 1px solid #e5e5e5;
  height: 450px;
  overflow-y: scroll;
  overflow: hidden;
  box-sizing: content-box;
  background: #fff;
}
.btnSub {
  width: 100%;
  height: 47px;
}
</style>
