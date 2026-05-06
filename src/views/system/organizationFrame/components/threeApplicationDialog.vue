<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-12-05 16:59:29
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-06-12 16:03:55
 * @Description: 
 * @FilePath: \ztportal-web\src\views\system\organizationFrame\components\threeApplicationDialog.vue
 * 
-->
<template>
  <dialogCom v-bind="DialogProps" ref="threeApplicationDialog" :customClass="'threeApplicationDialog'" @submit="submit">
    <!-- <div v-if="props.addTitle === '删除类别'" class="delText flx-center">是否删除该类别</div> -->
    <div class="synchronizationApp" v-if="props.title === '第三方应用'">
      <el-checkbox-group v-model="synchronizationList" class="checkbox flex-box flex-direction-c">
        <el-checkbox :label="synI.name" size="large" v-for="(synI, synJ) in syncTyoeList" :key="synJ + 'syncTyoeList'" />
      </el-checkbox-group>
    </div>
    <t-layout-page v-if="props.title === '第三方同步状态'" class="threeTable flex-table">
      <t-layout-page-item>
        <t-table title="" ref="selectionTable" :table="table" :columns="table.columns" :isShowPagination="true">
          <template #result="{ scope }">
            <el-popover ref="popoverRef" placement="top-start" title="" trigger="hover" :content="scope.row.result || '暂无结果'">
              <template #reference>
                <el-button class="popover_text" type="primary" link>查看</el-button>
              </template>
            </el-popover>
          </template>
          <template #thirdId="{ scope }">
            <div class="thirdId flex-box flex-ver-v">
              <span v-if="!scope.row.editShow">{{ scope.row.thirdId }}</span>
              <el-icon
                class="Icon"
                :size="18"
                v-if="scope.row.status === 104 && !scope.row.editShow"
                @click="scope.row.editShow = !scope.row.editShow"
              >
                <Edit />
              </el-icon>
              <div v-if="scope.row.editShow" class="thirdId flex-box flex-ver-v">
                <el-input v-model="scope.row.thirdId" placeholder="请输入" />
                <el-button type="primary" size="small" text @click="saveThirdId(scope.row)">保存</el-button>
                <el-button class="ml0" size="small" text @click="clearTableData">取消</el-button>
              </div>
            </div>
          </template>
          <template #operation="{ scope }">
            <el-button v-if="scope.row.status !== 104" class="popover_text" type="primary" link @click="syncStaff(scope.row)"
              >同步</el-button
            >
          </template>
        </t-table>
      </t-layout-page-item>
    </t-layout-page>
  </dialogCom>
</template>

<script setup lang="ts">
import { syncList, batchSync, syncStaffList, updateThirdId } from "@/api/System/staff";
import dialogCom from "@/components/dialog/index.vue";
import { parseTime } from "@/utils";
import { cloneDeep } from "lodash";
const { proxy } = getCurrentInstance() as any;
const $ElMessage = proxy.$ElMessage;
const props = withDefaults(defineProps<{ title: string; staffIds: number[]; staffId?: number | null }>(), {
  title: "",
  staffId: null,
  staffIds: () => []
});
const DialogProps = ref<{ title: string; footer: boolean; width: string; top: string; footerBtnText?: string }>({
  title: "",
  footer: true,
  width: "400px",
  top: "15%",
  footerBtnText: "同步"
});
const syncTyoeList = ref<{ name: string }[]>([]);
const synchronizationList = ref([]);
const threeApplicationDialog = ref<InstanceType<typeof dialogCom> | null>(null);
const openDialog = async () => {
  threeApplicationDialog.value?.openDialog();
};
const getSyncList = async () => {
  let res = await syncList();
  if (res.code === 20000) {
    syncTyoeList.value = res.data.array;
  }
};
let table = reactive({
  // 接口返回数据
  data: [],
  total: 0,
  currentPage: 1,
  pageSize: 20,
  // 表头数据
  columns: [
    { prop: "customAppName", label: "同步应用" },
    { prop: "SyncThirdStatusIntro", label: "同步状态" },
    { prop: "updateTime", label: "最后同步时间", minWidth: 130 },
    { prop: "thirdId", label: "第三方ID", slotName: "thirdId", minWidth: 150 },
    { prop: "result", label: "返回结果", slotName: "result" },
    { label: "操作", slotName: "operation" }
  ]
});
const clearTable = ref([]);
defineExpose({ openDialog });
const emits = defineEmits(["update:staffIds", "clearSelection"]);
const submit = async () => {
  if (!synchronizationList.value.length) {
    $ElMessage.warning({ message: "请选择第三方应用" });
    return;
  }
  let customAppList = syncTyoeList.value.filter((item: any) => synchronizationList.value.some(soI => soI === item.name));
  let customAppIds = customAppList.reduce((amt: any, item: any) => {
    amt.push(item.customAppId);
    return amt;
  }, []);
  let postData = {
    customAppIds: customAppIds,
    staffIds: props.staffIds
  };
  let res = await batchSync(postData);
  if (res.code === 20000) {
    $ElMessage.success({ message: "同步操作成功，请稍后查看同步结果" });
    threeApplicationDialog.value!.dialogVisible = false;
    emits("update:staffIds", []);
    emits("clearSelection");
  }
};
const saveThirdId = async (item: any) => {
  let postData = {
    customAppId: item.customAppId,
    staffId: item.staffId,
    thirdId: item.thirdId
  };
  let res = await updateThirdId(postData);
  if (res.code === 20000) {
    $ElMessage.success({ message: "修改成功" });
    getsyncStaffList();
  }
};
const syncStaff = async (item: any) => {
  let postData = {
    customAppIds: [item.customAppId],
    staffIds: [item.staffId]
  };
  let res = await batchSync(postData);
  if (res.code === 20000) {
    $ElMessage.success({ message: "同步操作成功，请稍后查看同步结果" });
  }
};
const getsyncStaffList = async () => {
  table.data = [];
  let postData = {
    staffId: props.staffId,
    page: table.currentPage,
    size: table.pageSize
  };
  let res = await syncStaffList(postData);
  if (res.code === 20000) {
    table.data = res.data?.array.map((item: any) => {
      return {
        ...item,
        editShow: false,
        updateTime: parseTime(item.updateTime, "{y}-{m}-{d} {h}:{i}")
      };
    });
    clearTable.value = cloneDeep(table.data);
    table.total = res.data.totalSize;
  }
};
const clearTableData = () => {
  table.data = cloneDeep(clearTable.value);
};

watch(
  () => props.title,
  (newVal: string) => {
    if (props.title === "第三方应用") {
      getSyncList();
      DialogProps.value = { title: "", footer: true, width: "400px", top: "15%", footerBtnText: "同步" };
    }
    if (props.title === "第三方同步状态") {
      table.currentPage = 1;
      DialogProps.value = { title: "", footer: false, width: "750px", top: "10%" };
      getsyncStaffList();
    }
    DialogProps.value.title = newVal;
  },
  { immediate: true }
);
watch(
  () => props.staffId,
  (newVal: any) => {
    console.log(newVal, props.title);
    if (props.title === "第三方同步状态") {
      table.currentPage = 1;
      DialogProps.value = { title: "", footer: false, width: "750px", top: "10%" };
      getsyncStaffList();
    }
    DialogProps.value.title = props.title;
  },
  { immediate: true }
);
</script>

<style scoped lang="scss">
.synchronizationApp {
  background: #fff;
  margin: auto;
  padding: 20px;
  border-radius: 6px;
}
.threeTable {
  overflow: hidden;
  height: 400px;
}
:deep(.thirdId) {
  height: 100%;
  justify-content: flex-start;
  .el-button,
  .el-input__inner {
    padding: 5px;
  }
  .Icon {
    cursor: pointer;
  }
}
</style>
