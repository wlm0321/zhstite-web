<template>
  <dialogCom v-bind="DialogProps" ref="personelDialogRef" :customClass="'personelDialog'" @submit="submit">
    <div class="personelDialog">
      <el-form-item label="用户类型" label-width="80px">
        <el-select v-model="type" placeholder="请选择" style="width: 100%">
          <el-option v-for="(item, index) in typeList" :key="index + 'typeList'" :label="item.key" :value="item.value" />
        </el-select>
      </el-form-item>
      <el-form-item label="座机" label-width="80px">
        <div class="flex-box flex-ver-v flex1">
          <div class="flex-box flex-ver-v w150">
            <el-input v-model="areaCode" placeholder="请输入区号" maxlength="10" />
            <span class="spaceCharacter ml5 mr5">-</span>
          </div>

          <el-input class="w250" v-model="landLine" placeholder="请输入座机号" maxlength="20" />
        </div>
      </el-form-item>
    </div>
  </dialogCom>
</template>

<script setup lang="ts">
import { ref } from "vue";
import dialogCom from "@/components/dialog/index.vue";
import { enumsList } from "@/api/index";
import { useUserStore } from "@/store/modules/user";

const userStore = useUserStore();
const props = withDefaults(defineProps<{ personelParams: any }>(), {
  personelParams: []
  // personelType: null,
  // landLine: null,
  // areaCode: null
});
const DialogProps = ref<{
  title: string;
  footer: boolean;
  width: string;
  top: string;
  footerBtnText?: string;
  appendToBody?: boolean;
}>({
  title: "自定义配置",
  footer: true,
  width: "400px",
  // width: "550px",
  top: "15%",
  footerBtnText: "保存",
  appendToBody: true
});
watch(
  () => props.personelParams?.type,
  (newVal: any) => {
    type.value = newVal;
  }
);
watch(
  () => props.personelParams?.areaCode,
  (newVal: any) => {
    areaCode.value = newVal;
  }
);
watch(
  () => props.personelParams?.landLine,
  (newVal: any) => {
    landLine.value = newVal;
  }
);
const typeList: any = ref([]);
const type: any = ref(props.personelParams?.personelType);
const areaCode: any = ref();
const landLine: any = ref();
const personelDialogRef = ref();
const emits = defineEmits(["dialogSubmit"]);
const submit = async () => {
  let params = {
    type: type.value,
    areaCode: areaCode.value,
    landLine: landLine.value
  };
  emits("dialogSubmit", params);
  userStore.GetInfo();
};
const openDialog = async () => {
  type.value = props.personelParams?.type;
  areaCode.value = props.personelParams?.areaCode;
  landLine.value = props.personelParams?.landLine;
  personelDialogRef.value?.openDialog();
  console.log(123);
};
const closeDialog = async () => {
  personelDialogRef.value?.cancel();
};
let getEnumsList = async () => {
  let dataList = [118, 116];
  Object.keys(dataList).forEach(async (item: any) => {
    let postData = {
      enumType: dataList[item]
    };
    let res = await enumsList(postData);
    if (res.code === 20000) {
      let newTypeList: { key: any; value: any }[] = [];
      res.data.array.map((item: { intro: any; code: any }) => {
        newTypeList.push({ key: item.intro, value: item.code });
      });
      if (dataList[item] === 118) {
        typeList.value = newTypeList;
      }
    }
  });
};
onMounted(() => {
  getEnumsList();
});
defineExpose({ openDialog, closeDialog });
</script>

<style scoped lang="scss">
.personelDialog {
  background: #fff;
  margin: auto;
  padding: 20px;
  border-radius: 6px;
}
// :deep(.el-form-item__label) {
//   width: 70px !important;
// }
// .spaceCharacter {
//   padding: 0 10px;
// }
:deep(.personelDialog) {
  width: 100%;
  .el-dialog__footer {
    padding: 0;
  }
  .dialog-footer {
    height: 62px;
    display: flex;
    align-items: center;
    justify-content: center;
    background: #f2f4f7;
  }
}
</style>
