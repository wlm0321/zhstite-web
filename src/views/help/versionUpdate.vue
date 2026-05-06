<template>
  <div class="versionUpdate">
    <div class="header flex-box flex-between">
      <div class="header-tit flex-box flex-ver mt5 ml5">版本更新动态</div>
      <el-button v-if="stringOperator('986928')" round class="add-button" @click="add">新增动态</el-button>
    </div>
    <div class="content mt20">
      <div class="versionList">
        <el-timeline>
          <el-timeline-item
            v-for="(item, index) in versionList"
            :key="index"
            :hollow="item.hollow"
            :type="item.color"
            @click="goInfo(item)"
          >
            <div v-if="!item.hollow" class="version-box flex-box flex-ver-v flex-between">
              <div class="title">
                {{ item.title }}
              </div>
              <div>
                <span class="time">{{ parseTime(item.releaseTime, "{y}-{m}-{d}") }}</span>
                <span v-if="stringOperator('938966')" @click.stop="edit(item)" class="operate ml20" style="color: #004a9a"
                  >编辑</span
                >
                <span v-if="stringOperator('620522')" @click.stop="del(item)" class="operate ml13" style="color: #f56c6c"
                  >删除</span
                >
              </div>
            </div>
            <div v-else class="timeline-month">{{ item.month }}</div>
          </el-timeline-item>
        </el-timeline>
      </div>
    </div>
    <dialogCom v-bind="delDialogProps" ref="delDialog" :customClass="'delDialog'" @submit="deleteSubmit" title="删除">
      <div class="delText flx-center">是否删除该动态？</div>
    </dialogCom>
  </div>
</template>

<script setup lang="ts">
import { parseTime, stringOperator } from "@/utils";
import { cloneDeep } from "lodash";
import { useRouter } from "vue-router";
import dialogCom from "@/components/dialog/index.vue";
import { versionUpdateList, versionUpdateDel } from "@/api/update/index";
const { proxy } = getCurrentInstance() as any;
const $ElMessage = proxy.$ElMessage;
const router = useRouter();

const versionList: any = ref();
const add = () => {
  router.push({
    path: "/help/versionAdd",
    query: {}
  });
};
const edit = (item: any) => {
  router.push({
    path: "/help/versionAdd",
    query: { versionUpdateId: item.versionUpdateId }
  });
};
const versionUpdateId = ref();
const delDialog = ref();
const delDialogProps = { footer: true };
const del = (item: any) => {
  if (item.versionUpdateId) {
    versionUpdateId.value = item.versionUpdateId;
    delDialog.value?.openDialog();
  }
};
const deleteSubmit = async () => {
  let postData = {
    versionUpdateId: versionUpdateId.value
  };
  let res = await versionUpdateDel(postData);
  if (res.code === 20000) {
    $ElMessage.success({ message: "删除成功" });
    versionUpdateId.value = null;
    delDialog.value.dialogVisible = false;
    getList();
  }
};

const goInfo = (item: any) => {
  if (item.versionUpdateId) {
    router.push({
      path: "/help/versionInfo",
      query: { versionUpdateId: item.versionUpdateId }
    });
  }
};
const getList = async () => {
  let res = await versionUpdateList();
  if (res.code === 20000) {
    res.data.array.sort((a: any, b: any) => b.releaseTime - a.releaseTime);
    let newList: any = [];
    let cloneList = cloneDeep(res.data.array);
    cloneList.reduce((newVal: any, oldVal: any) => {
      if (!newVal) {
        newList.push({
          month: parseTime(oldVal.releaseTime, "{y}-{m}"),
          hollow: true,
          color: "primary",
          top: "top"
        });
        newList.push({
          month: parseTime(oldVal.releaseTime, "{y}-{m}"),
          ...oldVal
        });
        return oldVal;
      } else {
        let oldMouth = parseTime(oldVal.releaseTime, "{y}-{m}");
        let currentMouth = parseTime(newVal.releaseTime, "{y}-{m}");
        let flag = oldMouth === currentMouth;
        let currentOldVal = { ...oldVal, month: parseTime(oldVal.releaseTime, "{y}-{m}") };
        if (!flag) newList.push({ month: parseTime(oldVal.releaseTime, "{y}-{m}"), hollow: true, color: "primary", top: "top" });
        newList.push(currentOldVal);
        return oldVal;
      }
    }, null);
    versionList.value = newList;
  }
};
onMounted(() => {
  getList();
});
</script>

<style scoped lang="scss">
:deep(.el-timeline-item) {
  position: relative;
  .el-timeline-item__wrapper {
    top: 0px;
  }
  .el-timeline-item__timestamp.is-bottom {
    position: absolute;
    left: -35px;
    top: 3px;
  }
}
.versionUpdate {
  padding: 12px 20px;
  overflow: hidden;
  width: 100%;
  height: 100%;
  background: #fff;
  border-radius: 6px;
  .header {
    .header-tit {
      color: #333333;
      line-height: 16px;
      height: 26px;
      font-size: 18px;
      font-weight: 700;
    }
    .add-button {
      color: $primary-hover-color;
      border: 1px solid $primary-hover-color;
    }
    .add-button:hover {
      color: #fff;
      background: $primary-hover-color;
    }
  }
  .content {
    height: calc(100% - 42px);
    overflow-y: auto;
    .versionList {
      padding: 0 21px 0 36px;
      .date {
        margin: 14px 0;
        height: 14px;
        font-family: PingFangSC, PingFang SC;
        font-weight: 500;
        font-size: 14px;
        color: #999999;
        line-height: 14px;
        text-align: left;
        font-style: normal;
        text-transform: none;
      }
      .timeline-month {
        height: 14px;
        font-family: PingFangSC, PingFang SC;
        font-weight: 500;
        font-size: 14px;
        color: #999999;
        line-height: 14px;
        text-align: left;
        font-style: normal;
        text-transform: none;
      }
      .version-box {
        padding: 15px 20px;
        margin-bottom: 10px;
        width: 100%;
        min-height: 44px;
        background: #fbfbfb;
        border-radius: 4px;
        cursor: pointer;
        .title {
          max-width: 75%;
          min-height: 14px;
          font-family: PingFangSC, PingFang SC;
          font-weight: 600;
          font-size: 14px;
          color: #303133;
          line-height: 18px;
          text-align: left;
          font-style: normal;
          text-transform: none;
        }
        .time {
          height: 14px;
          font-family: PingFangSC, PingFang SC;
          font-weight: 400;
          font-size: 14px;
          color: #999999;
          line-height: 14px;
          text-align: center;
          font-style: normal;
          text-transform: none;
        }
        .operate {
          height: 14px;
          font-family: PingFangSC, PingFang SC;
          font-weight: 400;
          font-size: 12px;
          line-height: 14px;
          text-align: center;
          font-style: normal;
        }
      }
      .version-box:last-child {
        margin-bottom: 0;
      }
      .version-box:hover {
        background: #edf3f9;
      }
    }
  }
}
</style>
