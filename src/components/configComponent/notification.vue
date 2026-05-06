<!--
 * @Author: zhangdi mkdeeee@gmail.com
 * @Date: 2023-09-26 18:51:05
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-06-03 10:48:00
 * @Description: 
 * @FilePath: \ztportal-web\src\components\configComponent\notification.vue
 * 
-->
<template>
  <div class="chairman" ref="chairmanRef">
    <!-- <img src="@/assets/logo/home_semicircle.png" class="home_semicircle" /> -->
    <homeHeader title="" :identifying="'trendsLeft'" @even-more="evenMore" slotName="paging">
      <template #btnGroup>
        <div class="fileType flex-box mr10 mb0">
          <el-button
            v-for="(item, index) in btnGroup"
            :key="index + 'btnGroup'"
            class="btn group-btn"
            :class="{ activeGroup: fileType === item.status }"
            round
            @click="changeType(item)"
          >
            <span>{{ item.name }}</span>
          </el-button>
        </div>
      </template>
      <template #paging>
        <paging
          :current-page="formData.page"
          layout="prev, jumper, next"
          :total="formData.total"
          @check-current-change="checkCurrentChange"
        ></paging>
      </template>
    </homeHeader>
    <div v-if="list.length > 0" class="w100Per mt9 chairmanList">
      <div @click="toDetail(item)" v-for="(item, index) in list" :key="index">
        <div class="chairman-line flex-box flex-between flex-ver-v">
          <div class="flex-box flex-ver-v flex1 overhidden">
            <svgIcon v-if="item.top === 1" icon-class="icon-a-zhidingbeifen4" class="up-icon" style="width: 29px"></svgIcon>
            <div v-else class="ponits"></div>
            <div class="t text-ellipsis color-333 font14 ml6">
              {{ item.title }} <svgIcon v-if="item.now === 1" icon-class="icon-a-zhidingbeifen6" class="up-icon"></svgIcon>
            </div>
          </div>
          <div class="mw70 color-999 font12">{{ parseTime(item.publishTime, "{y}-{m}-{d}") }}</div>
        </div>
      </div>
    </div>
    <el-empty
      v-else
      class="no-padding"
      image="https://oss.zhihanyun.com/1698975037106_noData.png"
      description="暂无数据"
      :image-size="160"
    />
  </div>
</template>

<script setup lang="ts">
import { fileMessageList } from "@/api/workbench/file";
import paging from "@/components/paging/index.vue";
import homeHeader from "@/views/companyPortal/home/components/header.vue";
import { parseTime } from "@/utils";
import { useRouter } from "vue-router";
import { useGlobalStore } from "@/store/modules/global";
const globalStore = useGlobalStore();
const { selectOrganizeId } = storeToRefs(globalStore);
const organizeId = ref(selectOrganizeId.value);
watch(
  () => selectOrganizeId.value,
  (newVal: any) => {
    organizeId.value = newVal;
    getNumberSize();
  }
);
const router = useRouter();
interface shows {
  title: string;
  publishTime: string;
  top: number;
  now: number;
}
const formData: any = reactive({
  page: 1,
  total: 1
});
const list = ref<shows[]>([]);
const fileType = ref(101);
const changeType = (row: any) => {
  fileType.value = row.status;
  formData.page = 1;
  nextTick(() => {
    getNumberSize();
  });
};
const btnGroup = ref([
  { name: "文件", status: 101 },
  { name: "通知", status: 102 },
  { name: "党群", status: 103 }
]);
const getFileMessageList = async (size: number) => {
  let postData = {
    page: formData.page,
    size: size,
    fileNoticeType: fileType.value,
    organizeId: organizeId.value
  };
  let res = await fileMessageList(postData);
  if (res.code === 20000) {
    list.value = res.data.array;
    formData.total = res.data.totalSize;
  }
};
const checkCurrentChange = (val: number) => {
  formData.page = val;
  getNumberSize();
};
const toDetail = (item: any) => {
  router.push({
    path: "/workbench/fileMessage/fileMessageInfo",
    query: { fileNoticeId: item.id, homeIndex: 1 }
  });
};
const evenMore = () => {
  router.push({
    path: "/workbench/fileMessage"
  });
};
const chairmanRef = ref();
const getNumberSize = () => {
  let size = Math.round((chairmanRef.value?.clientHeight - 64) / 32);
  getFileMessageList(size || 15);
};
onMounted(() => {
  getNumberSize();
});
</script>

<style scoped lang="scss">
.chairman {
  width: 100%;
  height: 100%;
  background: #fff;
  border-radius: 6px;
  padding: 14px 0px 10px 0px;
  display: flex;
  flex-direction: column;
  position: relative;
  overflow: hidden;
  ::-webkit-scrollbar-thumb {
    background: #eee; /* 滚动条thumb颜色 */
  }
  ::-webkit-scrollbar {
    // top: 3px;
    width: 100%;
    cursor: pointer;
    height: 5px;
  }
  .fileType {
    overflow: hidden;
    align-items: center;
    flex: 1;
    overflow-x: scroll;
    .activeGroup {
      background: #004a9a;
      border: 1px solid #004a9a;
      span {
        color: #ffffff;
        line-height: 14px;
        text-align: center;
        font-style: normal;
        font-family: PingFangSC, PingFang SC;
        font-weight: 400;
        font-size: 14px;
      }
    }

    .btn {
      max-width: 60px;
      height: 26px;
    }
    .group-btn {
      font-family: PingFangSC, PingFang SC;
      font-weight: 400;
      font-size: 14px;
      color: #333333;
      line-height: 14px;
      text-align: center;
      font-style: normal;
      &:hover {
        background: #2364c2;
        border: 1px solid #2364c2;
        span {
          font-family: PingFangSC, PingFang SC;
          font-weight: 400;
          font-size: 14px;
          color: #ffffff;
          line-height: 14px;
          text-align: center;
          font-style: normal;
        }
      }
    }
  }
  // .home_semicircle {
  //   position: absolute;
  //   width: 17px;
  //   height: 17px;
  //   left: 20px;
  //   top: 14px;
  // }
  .chairmanList {
    overflow: hidden;
    flex: 1;
    & > div {
      padding: 0 20px;
      &:hover {
        background: #edf3f9;
      }
    }
  }
  .chairman-line {
    padding-left: 2px;
    width: 100%;
    height: 27px;
    margin-bottom: 5px;
    .ponits {
      width: 6px;
      height: 6px;
      background: #dcdcdc;
      border-radius: 50%;
    }
    .up-icon {
      width: 25px;
      height: 16px;
    }
    .up {
      width: 32px;
      background: #ff5851;
      color: #fff;
      font-size: 12px;
      text-align: center;
      border-radius: 4px;
      min-width: 32px;
      padding: 2px;
    }
    .now {
      min-width: 34px;
      padding: 2px 2px;
      background: #ff5851;
      border-radius: 3px;
      color: #fff;
      font-size: 12px;
      text-align: center;
      margin-right: 5px;
    }
    .mw70 {
      min-width: 85px;
      width: 85px;
      overflow: hidden;
      text-overflow: ellipsis;
      white-space: nowrap;
      text-align: right;
    }
  }
  .chairman-line:hover {
    cursor: pointer;
    .t {
      color: $primary-color;
    }
  }
  .news-head:hover {
    cursor: pointer;
  }
}
:deep(.el-pagination) {
  background: #f9f9f9;
  border-radius: 12px;
  height: 24px;
  overflow: hidden;
  .btn-prev,
  .btn-next,
  .el-input__wrapper {
    background: #f9f9f9;
  }
  .el-input__wrapper,
  .el-input__wrapper.is-focus {
    padding: 0;
    border-radius: 0;
    box-shadow: none;
  }
}
:deep(.el-pagination__jump) {
  margin: 0;
  .el-pagination__goto,
  .el-pagination__classifier {
    display: none;
  }
  .el-pagination__editor.el-input {
    width: auto;
  }
}
</style>
