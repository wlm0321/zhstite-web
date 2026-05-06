<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-10-13 15:09:27
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-04-26 15:43:10
 * @Description: 
 * @FilePath: \ztportal-web\src\views\system\operation\carousel.vue
 * 
-->
<template>
  <div class="carousel post_table">
    <t-adaptive-page
      class="table"
      row-key="id"
      :opts="opts"
      :table="postState.table"
      :columns="postState.table.columns"
      height="100%"
      @size-change="handlesSizeChange"
      @page-change="handlesCurrentChange"
    >
      <template #imageUrl="{ scope }">
        <div class="text">
          查看
          <el-image
            :preview-teleported="true"
            class="image"
            :zIndex="1000"
            @click="look(scope.row.imageUrl)"
            :src="scope.row.imageUrl"
            :zoom-rate="1.2"
            :max-scale="7"
            :min-scale="0.2"
            :preview-src-list="srcList"
            fit="cover"
          />
        </div>
      </template>
      <template #title>
        <t-query-condition :opts="opts" @submit="conditionEnter" @reset="resetFrom"> </t-query-condition>
      </template>
      <template #toolbar>
        <el-button type="primary" v-if="stringOperator('809298')" @click="addCarousle" round
          ><el-icon class="mr5"> <CirclePlus /> </el-icon>新增</el-button
        >
      </template>
    </t-adaptive-page>
    <dialogCom v-bind="delDialogProps" ref="delDialog" :customClass="'delDialog'" @submit="deleteSubmit" title="删除">
      <div class="delText flx-center">是否删除？</div>
    </dialogCom>
  </div>
</template>

<script setup lang="ts">
import dialogCom from "@/components/dialog/index.vue";
import { limitsOperator, stringOperator } from "@/utils";
import { cloneDeep } from "lodash";
import { bannerList, bannerDelete, bannerEdit } from "@/api/System/carousel/index";
const { proxy } = getCurrentInstance() as any;
const $ElMessage = proxy.$ElMessage;

import { useRouter } from "vue-router";
const router = useRouter();
const addCarousle = () => {
  router.push("/operation/addCarousle");
};
const edit = (row: { bannerId: any }) => {
  router.push({
    path: "/operation/editCarousle",
    query: {
      bannerId: row.bannerId
    }
  });
};
const srcList: any = ref([]);
const deleteCarousel = async (row: { bannerId: any }) => {
  if (row.bannerId) {
    bannerId.value = row.bannerId;
    delDialog.value?.openDialog();
  }
};
const delDialog = ref();
const bannerId = ref();
const delDialogProps = { footer: true };
const deleteSubmit = async () => {
  let postData = {
    bannerId: bannerId.value
  };
  let res = await bannerDelete(postData);
  if (res.code === 20000) {
    $ElMessage.success({ message: "操作成功" });
    bannerId.value = null;
    delDialog.value.dialogVisible = false;
    getBannerList();
  }
};

const show = async (row: any) => {
  let ynShow = row.ynShow === 0 ? 1 : 0;
  let postData = { ...row, ynShow: ynShow };
  let data = await bannerEdit(postData);
  if (data.code === 20000) {
    $ElMessage.success({ message: "操作成功" });
    getBannerList();
  }
};
let operator = [
  {
    code: "617531",
    text: "编辑",
    fun: edit
  },
  {
    code: "617531",
    text: "显示",
    fun: show,
    show: { key: "ynShow", val: [0] }
  },
  {
    code: "617531",
    text: "隐藏",
    fun: show,
    show: { key: "ynShow", val: [1] }
  },
  {
    code: "356700",
    type: "danger",
    text: "删除",
    noshow: [{ key: "admin", val: [1] }],
    fun: deleteCarousel
  }
];
const resetFrom = () => {
  postState.table.pageSize = 20;
};
// frame_table
const postState = reactive({
  queryData: {
    title: "" // 标题名称
  },
  table: {
    firstColumn: { type: "index", fixed: true },
    total: 0,
    currentPage: 1,
    pageSize: 20,
    data: [],
    // 表头数据
    columns: [
      {
        prop: "title",
        label: "标题"
      },
      {
        prop: "imageUrl",
        label: "图片",
        slotName: "imageUrl"
      },
      {
        prop: "ynShow",
        label: "显示",
        render: (val: any) => {
          return val === 1 ? "显示" : " 隐藏";
        }
      },
      {
        prop: "BannerLocationIntro",
        label: "位置"
      },
      {
        prop: "rank",
        label: "排序"
      }
    ],
    operator: [],
    operatorConfig: {
      label: "操作"
    },
    listTypeInfo: {
      statusList: [
        { label: "启用", status: 1 },
        { label: "禁用", status: 0 }
      ]
    }
  }
});
const opts = computed(() => {
  return {
    title: {
      labelWidth: "80px",
      label: "标题",
      placeholder: "请输入标题",
      comp: "el-input"
    }
  };
});
// 选择当前展示的总页码
const handlesSizeChange = (val: number) => {
  postState.table.pageSize = val;
  getBannerList();
};
// 点击查询按钮
const conditionEnter = (data: any) => {
  postState.table.currentPage = 1;
  postState.queryData = data;
  getBannerList();
};
// 选择当前页码
const handlesCurrentChange = (val: number) => {
  postState.table.currentPage = val;
  getBannerList();
};
const getBannerList = async () => {
  let postData = {
    title: postState.queryData.title
  };
  let res = await bannerList(postData);
  if (res.code === 20000) {
    postState.table.data = res.data.array;
    postState.table.total = res.data.totalSize;
    postState.table.operator = limitsOperator(cloneDeep(operator));
  }
};
const look = (row: any) => {
  srcList.value = [];
  srcList.value.push(row);
};
onMounted(() => {
  getBannerList();
});
</script>

<style scoped lang="scss">
.carousel {
  height: 100%;

  :deep(.t-query-condition.el-form .btn .el-form-item__content) {
    justify-content: flex-start;
  }
}

.post_table {
  width: 100%;
  height: 100%;

  .text {
    position: relative;
    color: $primary-color;
    cursor: pointer;

    .image {
      position: absolute;
      opacity: 0;
      left: 0;
      right: 0;
      width: 30px;
      height: 20px;
    }
  }

  :deep(.header_title) {
    margin-left: 0;
    flex: none !important;
    width: 80%;

    .el-form {
      width: 100%;
    }
  }

  :deep(.toolbar_top) {
    flex: none !important;
    width: 20%;
  }
}
</style>
