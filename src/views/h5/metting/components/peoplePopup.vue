<template>
  <div class="peoplePop" ref="peoplePopRef">
    <van-popup
      v-model:show="show"
      :close-on-click-overlay="false"
      position="bottom"
      :style="{ height: '80%', background: '#F2F4F7' }"
    >
      <van-overlay :show="overlayShow">
        <div class="wrapper" @click.stop>
          <van-loading size="24px" vertical>加载中...</van-loading>
        </div>
      </van-overlay>
      <div class="breadCrumb-box flex-box flex-ver-v">
        <el-breadcrumb class="breadCrumb" :separator-icon="ArrowRight">
          <el-breadcrumb-item v-for="(item, index) in breadcrumbList" :key="index" @click="toList(item, index)">
            {{ item.name }}
          </el-breadcrumb-item>
        </el-breadcrumb>
      </div>
      <div class="flex1 flex-box flex-direction-c overhidden" v-if="companyList.length || peopleList.length">
        <div class="h-con" v-if="companyList.length">
          <div class="flex-box flex-ver h100p color-999" v-if="isPeople">暂无数据</div>
          <div v-else class="overScroll hConmt">
            <van-cell v-for="(item, index) in companyList" :key="index" :title="item.shortName" is-link @click="toNext(item)" />
          </div>
        </div>
        <div class="h-con" v-if="peopleList.length">
          <div
            v-if="props.peopleType === '联系人' || props.peopleType === '会管'"
            class="flex1 flex-box flex-direction-c overhidden"
          >
            <div class="h5-chairman-con" v-if="peopleList.length > 0" @touchmove="handleTouch">
              <div class="scrollBox">
                <mobileSlippableList
                  ref="mobileSlippableListRef"
                  :backTopType="{ backTop: true, customBack: true }"
                  @on-refresh="onRefresh"
                  id="scrollBoxRef"
                >
                  <van-list
                    :offset="10"
                    :immediate-check="false"
                    v-model:loading="listLoading"
                    :finished="finished"
                    finished-text="没有更多了"
                    @load="onLoad"
                  >
                    <van-radio-group v-model="checked">
                      <van-cell-group inset>
                        <van-cell
                          v-for="(item, index) in peopleList"
                          :key="index"
                          @click="chosePeo(item, index)"
                          :title="item.name"
                        >
                          <template #right-icon>
                            <van-radio :name="item.staffId"></van-radio>
                          </template>
                        </van-cell>
                      </van-cell-group>
                    </van-radio-group>
                  </van-list>
                </mobileSlippableList>
              </div>
            </div>
          </div>
          <div v-else class="flex1 flex-box flex-direction-c overhidden">
            <div class="h5-chairman-con" v-if="peopleList.length > 0" @touchmove="handleTouch">
              <div class="scrollBox">
                <mobileSlippableList
                  ref="mobileSlippableListRef"
                  :backTopType="{ backTop: true, customBack: true }"
                  @on-refresh="onRefresh"
                  id="scrollBoxRef"
                >
                  <van-list
                    :offset="10"
                    :immediate-check="false"
                    v-model:loading="listLoading"
                    :finished="finished"
                    finished-text="没有更多了"
                    @load="onLoad"
                  >
                    <van-checkbox-group v-model="checkedBox">
                      <van-cell-group inset>
                        <van-cell v-for="(item, index) in peopleList" :key="index" :title="item.name">
                          <template #right-icon>
                            <van-checkbox
                              :name="item.staffId"
                              shape="square"
                              @click="chosePeo(item, index)"
                              :ref="(el:any) => (checkboxRefs[index] = el)"
                            />
                          </template>
                        </van-cell>
                      </van-cell-group>
                    </van-checkbox-group>
                  </van-list>
                </mobileSlippableList>
              </div>
            </div>
          </div>
        </div>
      </div>

      <div v-if="!companyList.length && !peopleList.length" class="flex1 flex-box flex-ver h100p color-999 flex-ver-h">
        暂无数据
      </div>
      <div class="operation flex-box flex-ver-v flex-between">
        <div>
          <div v-show="props.peopleType === '参会' || props.peopleType === '其他人员'" class="chosenow">
            已选({{ checkedBox.length }})
          </div>
        </div>
        <div class="flex-box flex-ver-v">
          <div @click="closeBox" class="cancel">关闭</div>
          <div v-show="props.peopleType === '参会' || props.peopleType === '其他人员'" @click="clearBox" class="cancel">清空</div>
          <div class="submit" @click="submitPop">确定</div>
        </div>
      </div>
    </van-popup>
  </div>
</template>

<script setup lang="ts">
import { ref } from "vue";
import { ArrowRight } from "@element-plus/icons-vue";
import { organizeTreeList } from "@/api";
import { staffList } from "@/api/LayoutClassic/workbench/cooperate/index";
import mobileSlippableList from "@/components/mobileSlippableList/index.vue";
const overlayShow = ref(false);
interface breadcrumbType {
  name: any;
  id: number;
}
const breadcrumbList = ref<breadcrumbType[]>([]);
interface companyListType {
  shortName: string;
}
const companyList = ref<companyListType[]>([]);
interface peopleListType {
  name: string;
  staffId: number;
}
const peopleList = ref<peopleListType[]>([]);
const emits = defineEmits(["staffinfo"]);
interface personFrom {
  peopleType: string;
  personList?: [];
}
const props = withDefaults(defineProps<Partial<personFrom>>(), {
  peopleType: "",
  personList: () => []
});
watch(
  () => props.personList,
  (newValue: any) => {
    if (props.peopleType === "联系人" || props.peopleType === "会管") {
      checked.value = Number(newValue[0].staffId);
      checkedName.value = newValue;
    } else {
      checkedBox.value = newValue.map((v: any) => v.staffId);
      checkBoxName.value = newValue;
    }
  }
);
const show = ref(false);
const openDialog = () => {
  page.value = 1;
  getorganizeTreeList("initialize");
  show.value = true;
};
const toList = (item: any, index: number) => {
  peopleList.value = [];
  page.value = 1;
  isPeople.value = false;
  getorganizeTreeList(item.id);
  breadcrumbList.value.splice(index + 1, breadcrumbList.value.length);
};
const toNext = (item: any) => {
  peopleList.value = [];
  page.value = 1;
  getorganizeTreeList(item.organizeId);
  breadcrumbList.value.push({
    name: item.shortName,
    id: item.organizeId
  });
};
const checked = ref();
const checkedBox: any = ref([]);
interface checkBoxNameType {
  name: string;
  staffId: number;
}
const checkedName = ref<checkBoxNameType[]>([]);
const checkBoxName = ref<checkBoxNameType[]>([]);
const checkboxRefs: any = ref([]);
const chosePeo = (item: any, index: number) => {
  if (props.peopleType === "联系人" || props.peopleType === "会管") {
    let arr: any = [];
    arr.push(item);
    checked.value = item.staffId;
    checkedName.value = arr;
  } else {
    checkboxRefs.value[index].toggle();
    let haveIndex = checkBoxName.value.findIndex((item: any) => item.staffId === checkboxRefs.value[index].name);
    if (haveIndex === -1) {
      checkBoxName.value.push(item);
    } else {
      checkBoxName.value.splice(haveIndex, 1);
    }
  }
};
const clearBox = () => {
  checkedBox.value = [];
  checkboxRefs.value = [];
  isPeople.value = false;
};
const peoplePopRef = ref();
const closeBox = () => {
  checked.value = "";
  checkedBox.value = [];
  checkboxRefs.value = [];
  show.value = false;
  isPeople.value = false;
};
const submitPop = () => {
  if (props.peopleType === "联系人" || props.peopleType === "会管") {
    emits("staffinfo", checkedName);
  } else {
    let arr: any = [];
    checkBoxName.value.map((v: any) => {
      if (checkedBox.value.includes(v.staffId)) {
        arr.push(v);
      }
    });
    emits("staffinfo", arr);
  }
  show.value = false;
  isPeople.value = false;
};
const handleTouch = (e: any) => {
  e._isScroller = true;
};
const isPeople = ref(false);
let organizeVal = ref();
const getorganizeTreeList = (val: any) => {
  organizeVal.value = val;
  overlayShow.value = true;
  let postData = {
    parentId: val === "initialize" ? "" : val || ""
  };
  organizeTreeList(postData).then((res: any) => {
    if (res.code === 20000) {
      if (val === "initialize") {
        // 默认第一次 请求下级
        breadcrumbList.value.push({
          name: res.data.array[0].shortName,
          id: res.data.array[0].organizeId
        });
        getorganizeTreeList(res.data.array[0]?.organizeId);
        overlayShow.value = false;
      } else {
        // 组织和人员列表 共同请求
        getStaffList(val);
        companyList.value = res.data.array;
        overlayShow.value = false;
      }
      //  if (res.data.array.length === 1 && !res.data.array[0].parentId) {
      //   breadcrumbList.value.push({
      //     name: res.data.array[0].shortName,
      //     id: res.data.array[0].organizeId
      //   });
      //   getorganizeTreeList(res.data.array[0]?.organizeId);
      //   overlayShow.value = false;
      // } else {
      //   companyList.value = res.data.array;
      //   overlayShow.value = false;
      // }
    } else {
      overlayShow.value = false;
    }
  });
};
let page = ref(1);
let totalSize = ref();
const listLoading = ref(false);
const getStaffList = (val: any) => {
  finished.value = false;
  if (page.value === 1) {
    peopleList.value = [];
  }
  staffList({ organizeId: val, size: 10, page: page.value }).then((res: any) => {
    if (res.code === 20000) {
      if (res.data.array.length === 0) {
        isPeople.value = true;
      }
      if (page.value !== 1) {
        peopleList.value.push(...res.data.array);
      } else {
        peopleList.value = res.data.array;
        if (res.data.totalSize < 10) {
          finished.value = true;
        }
      }
      listLoading.value = false;
      totalSize.value = res.data.totalSize;
      overlayShow.value = false;
    }
  });
};
const onRefresh = async () => {
  page.value = 1;
  await onLoad(page.value);
};
const finished = ref(false);
const mobileSlippableListRef: any = ref<InstanceType<typeof mobileSlippableList> | null>(null);
const onLoad = (val: number) => {
  console.log(page.value * 10 < totalSize.value, listLoading.value);
  setTimeout(() => {
    if (mobileSlippableListRef.value?.loading) {
      // 下拉刷新触发
      peopleList.value = [];
      mobileSlippableListRef.value.loading = false;
      getStaffList(organizeVal.value);
      return;
    }
    if (page.value * 10 < totalSize.value && listLoading.value) {
      page.value = val ? val : ++page.value;
      listLoading.value = true;
      getStaffList(organizeVal.value);
    } else {
      finished.value = true;
    }
  }, 600);
};
onMounted(() => {});

defineExpose({ openDialog });
</script>

<style scoped lang="scss">
.peoplePop {
  display: flex;
  flex-direction: column;
  overflow: hidden;
  :deep(.el-breadcrumb__item .el-breadcrumb__inner) {
    white-space: nowrap;
  }
  :deep(.van-popup) {
    overflow: hidden;
    display: flex;
    flex-direction: column;
  }
  .breadCrumb-box {
    background: #fff;
    overflow: hidden;
    width: 100%;
    padding: 30px 40px 20px;
    // margin-bottom: 10px;
    :deep(.breadCrumb) {
      display: flex;
      width: 100%;
      height: 32px;
      overflow: hidden;
      line-height: 32px;
      overflow-x: scroll;
    }
    ::-webkit-scrollbar {
      height: 0px;
    }
  }
  .wrapper {
    display: flex;
    align-items: center;
    justify-content: center;
    height: 100%;
  }
  .chose {
    font-size: 32px;
    color: #2e65df;
    cursor: pointer;
  }
  .h-con {
    display: flex;
    flex-direction: column;
    padding: 0 10px;
    padding-right: 0;
    border-radius: 10px;
    margin-bottom: 2px;
    overflow: hidden;
    flex: inherit;
    .hConmt {
      margin-top: 10px;
    }
  }
  .operation {
    width: 100%;
    height: 150px;
    background: #fff;
    border-top: 1px solid #f5f5f5;
    .chosenow {
      margin-left: 40px;
    }
    .cancel {
      color: #2e65df;
      margin-right: 40px;
    }
    .submit {
      display: flex;
      justify-content: center;
      align-items: center;
      border-radius: 100px;
      width: 326px;
      height: 96px;
      background: $primary-default-color;
      color: #fff;
      margin-left: 18px;
      font-size: 34px;
      margin-right: 40px;
    }
  }
}
.h5-chairman-con {
  display: flex;
  width: 100%;
  flex: 1;
  overflow: hidden;
  background: #fff;
  margin-top: 10px;
  padding: 0px 20px 0 20px;

  .scrollBox {
    overflow: hidden;
    display: flex;
    flex: 1;
  }
}
</style>
