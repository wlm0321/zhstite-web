<!--
 * @Author: zhangdi mkdeeee@gmail.com
 * @Date: 2023-11-22 16:49:40
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-05-09 16:08:16
 * @Description: 
 * @FilePath: \ztportal-web\src\views\h5\group\detail.vue
 * 
-->
<template>
  <div class="groupDetail">
    <div @touchmove="handleTouch" class="flex-box flex-direction-c flex1">
      <el-watermark :content="config.content" :font="config.font" class="flex-box flex-direction-c flex1">
        <!-- <div class="header" v-if="name">{{ name }}</div> -->
        <div class="trends flex1 flex-box flex-direction-c">
          <div v-if="groupInfo">
            <mobileSlippableList
              ref="mobileSlippableListRef"
              :backTopType="{ backTop: true, customBack: true }"
              @on-refresh="onRefresh"
            >
              <div class="flex-box flex-direction-c">
                <div v-html="groupInfo.content" class="article"></div>
              </div>
              <!-- <div class="flex-box flex-direction-c">
                <div v-for="(i, index) in typeList" :key="index" class="con">
                  <div v-for="(item, index1) in i.children" :key="index1">
                    <div class="title">{{ item.title }}</div>
                    <div class="type flex-box" v-if="i.type">
                      <div class="type-txt">{{ i.type }}</div>
                    </div>
                  </div>
                </div>
              </div> -->
            </mobileSlippableList>
          </div>
          <van-empty v-else class="h100p" description="暂无数据" />
        </div>
      </el-watermark>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref } from "vue";
import { useRoute } from "vue-router";
import { h5groupInformation, h5groupInformationInfo } from "@/api/H5/group";
import mobileSlippableList from "@/components/mobileSlippableList/index.vue";
import { useUserStore } from "@/store/modules/user";
const userStore = useUserStore();
const { userInfo } = storeToRefs(userStore);

const mobileSlippableListRef = ref<InstanceType<typeof mobileSlippableList> | null>(null);
const route = useRoute();
const name = ref();
const year = ref();
const month = ref();
const organizeId = ref();
name.value = route.query.name;
year.value = route.query.year;
month.value = route.query.month;
organizeId.value = route.query.organizeId;
interface childrenType {
  title: string;
  content: string;
}
interface fileList {
  type: string;
  children: childrenType[];
}
const handleTouch = (e: any) => {
  e._isScroller = true;
};
const typeList = ref<fileList[]>([]);
const detailCon = ref();
const getH5groupInformation = async () => {
  let params = {
    year: year.value,
    month: month.value,
    organizeId: organizeId.value
  };
  let res = await h5groupInformation(params);
  if (res.code === 20000) {
    getInfo(res.data?.array[0].groupInformationId);
  }
  return;
  h5groupInformation({ year: year.value, month: month.value, organizeId: organizeId.value }).then((res: any) => {
    detailCon.value = res.data.array;
    console.log(detailCon.value);
    let newArray: any[] = [];
    detailCon.value.reduce((previous: any[], current: { type: any }) => {
      if (!previous.length) {
        previous.push(current.type);
        newArray.push({ type: current.type, children: [{ ...current }] });
        return previous;
      } else {
        if (previous.includes(current.type)) {
          console.log(newArray, "newArray");
          let filterArray = newArray.filter(item => item.type === current.type);
          filterArray[0].children = [...filterArray[0].children, { ...current }];
          return previous;
        } else {
          previous.push(current.type);
          newArray.push({ type: current.type, children: [{ ...current }] });
          return previous;
        }
      }
    }, []);
    typeList.value = newArray;
  });
};

const config = reactive({
  content: `${userInfo.value.name} 中天控股`,
  font: {
    fontSize: 16,
    color: "rgba(51, 51, 51, 0.08)",
    fontFamily: "Vedana"
  }
});
const groupInfo = ref();
const getInfo = async (id: any) => {
  let params = {
    groupInformationId: id
  };
  let res = await h5groupInformationInfo(params);
  if (res.code === 20000) {
    console.log(res.data);
    groupInfo.value = res.data;
  }
};
const onRefresh = async () => {
  await getH5groupInformation();
  setTimeout(() => {
    mobileSlippableListRef.value?.finshReFresh();
  }, 100);
};
onMounted(() => {
  getH5groupInformation();
});
</script>
<style scoped lang="scss">
.groupDetail {
  height: 100vh;
  background: #ffffff;
  display: flex;
  flex-direction: column;
  padding: 0 30px 0 30px;
  .header {
    font-size: 32px;
    font-family: PingFangSC, PingFang SC;
    font-weight: 500;
    color: #333333;
    margin-top: 40px;
  }
  .trends {
    overflow: auto;
    .con {
      padding: 0 10px 0 10px;
      border-top: 1px solid #f2f2f5;
      .type {
        height: 36px;
        background: #dfe9ff;
        border-radius: 8px;
        border: none;
        margin-top: 20px;
        width: fit-content;
        padding: 0 12px;
        .type-txt {
          height: 36px;
          font-size: 24px;
          font-family: PingFangSC, PingFang SC;
          font-weight: 400;
          color: #2e65df;
          line-height: 36px;
        }
      }
      .title {
        font-size: 40px;
        font-family: PingFangSC, PingFang SC;
        font-weight: 500;
        color: #333333;
        margin-top: 42px;
      }
      .article {
        margin-top: 30px;
      }
    }
  }
}
</style>
