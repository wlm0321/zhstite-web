<template>
  <div class="chairman" ref="chairmanRef">
    <img src="@/assets/logo/home_semicircle.png" class="home_semicircle" />
    <homeHeader title="动态" :identifying="'trendsLeft'" @even-more="evenMore" slotName="paging">
      <template #paging>
        <paging
          :current-page="formData.page"
          layout="prev, jumper, next"
          :total="formData.total"
          @check-current-change="checkCurrentChange"
        ></paging>
      </template>
    </homeHeader>
    <div v-if="list.length > 0" class="chairman_detail w100Per mt9">
      <div @click="toDetail(item)" v-for="(item, index) in list" :key="index">
        <div class="chairman-line flex-box flex-between flex-ver-v">
          <div class="flex-box flex-ver-v flex1 overhidden">
            <svgIcon v-if="item.top === 1" icon-class="icon-a-zhidingbeifen4" class="up-icon"></svgIcon>
            <div v-else class="points"></div>
            <div class="tit text-ellipsis color-333 font14 ml6">{{ item.title }}</div>
          </div>
          <div class="mw70 color-999 font12">{{ parseTime(item.publishTime, "{y}-{m}-{d}") }}</div>
        </div>
      </div>
    </div>
    <el-empty
      v-else
      class="no-padding flex-box flex-ver"
      style="flex: 1"
      image="https://zh-test-bucket.oss-cn-hangzhou.aliyuncs.com/portal/1712717797857_noDynamic.png"
      description="暂无动态"
      :image-size="160"
    />
  </div>
</template>

<script setup lang="ts">
import { chairmanList } from "@/api/chairman";
import paging from "@/components/paging/index.vue";
import { parseTime } from "@/utils";
import { useRouter } from "vue-router";
const router = useRouter();
import homeHeader from "@/views/companyPortal/home/components/header.vue";
export interface shows {
  title: string;
  top: number;
  publishTime: string;
  introduction: string;
}
const list = ref<shows[]>([]);
const formData: any = reactive({
  page: 1,
  total: 1
});
const getChairmanList = async (size: number) => {
  let postData = {
    page: formData.page,
    size: size
  };
  let res = await chairmanList(postData);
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
    path: "/workbench/chairmanDynamic/dynamicInfo",
    query: { trendsOfChairmanId: item.trendsOfChairmanId, isHome: 1, homeIndex: 1 }
  });
};
const chairmanRef = ref();
const getNumberSize = () => {
  let size = Math.round((chairmanRef.value?.clientHeight - 64) / 32);
  getChairmanList(size || 15);
};
const evenMore = () => {
  router.push({
    path: "/workbench/chairmanDynamic"
  });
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
  .chairman_detail {
    overflow: hidden;
    flex: 1;
    & > div {
      padding: 0 20px;
      &:hover {
        background: #edf3f9;
      }
    }
  }
  :deep(.home_main_headline) {
    padding-left: 4px;
  }
  :deep(.home_main_headline)::before {
    content: "董事长";
    color: #004a9a;
  }
  .important-title {
    overflow: hidden;
    text-overflow: ellipsis;
    white-space: nowrap;
    font-size: 20px;
    font-family: PingFangSC-Medium, PingFang SC;
    font-weight: 600;
    color: #333333;
  }

  .important-file {
    overflow: hidden;
    text-overflow: ellipsis;
    white-space: nowrap;
    font-size: 14px;
    font-family: PingFangSC-Medium, PingFang SC;
    font-weight: 400;
    color: #666666;
    // margin-bottom: 22px;
  }

  .chairman-line {
    width: 100%;
    height: 27px;
    margin-bottom: 5px;
    position: relative;
    padding-left: 2px;
    .up-icon {
      width: 25px;
      height: 16px;
    }
    .top {
      width: 32px;
      background: #ff5851;
      color: #fff;
      font-size: 12px;
      text-align: center;
      border-radius: 4px;
      min-width: 32px;
      padding: 2px;
    }
    .points {
      width: 6px;
      height: 6px;
      background: #dcdcdc;
      border-radius: 50%;
    }
    .tit {
      width: 95%;
      overflow: hidden;
      text-overflow: ellipsis;
      white-space: nowrap;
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
    background: #edf3f9;
    .tit {
      color: $primary-color;
    }
  }
}
.chairman-head {
  height: 70px;
  line-height: 50px;
  background: #f8faff;
  border-radius: 6px;
  width: 100%;
  padding: 10px 16px;
}
.chairman-head:hover {
  cursor: pointer;
  .important-title {
    color: $primary-color;
  }
  .important-file {
    color: $primary-color;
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
