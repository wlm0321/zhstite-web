<template>
  <div class="attendanceOverview">
    <div class="flex-box flex-between">
      <div>
        <span class="font16 color-333 font">今日考勤数据</span>
        <span class="font12 color-666 ml10 font">数据统计时间：{{ today }}</span>
      </div>
      <div class="flex-box flex-ver-v">
        <div class="font12 color-666 font mr10 text-right" style="width: 65px">考勤组</div>
        <el-select v-model="groupValue" placeholder=" " @change="gettodayStatistic" style="width: 120px">
          <el-option v-for="item in options" :key="item.attendanceGroupId" :label="item.name" :value="item.attendanceGroupId" />
        </el-select>
      </div>
    </div>
    <div class="flex-box flex-between mt20">
      <div class="list">
        <div class="num color-333 font">{{ list.nums.signNumber }}</div>
        <div class="font14 font color-666 mt5">打卡人数</div>
      </div>
      <div class="list">
        <div class="num color-333 font">{{ list.nums.realNumber }}</div>
        <div class="font14 font color-666 mt5">应到人数</div>
      </div>
      <div class="list">
        <div class="num color-333 font">{{ list.nums.unSignNumber }}</div>
        <div class="font14 font color-666 mt5">未打卡人数</div>
      </div>
      <div class="list">
        <div class="num color-333 font">{{ list.nums.lateNumber }}</div>
        <div class="font14 font color-666 mt5">迟到人数</div>
      </div>
      <div class="list">
        <div class="num color-333 font">{{ list.nums.fieldWorkNumber }}</div>
        <div class="font14 font color-666 mt5">外勤人数</div>
      </div>
    </div>
    <div class="font16 color-333 font mt30">更多管理</div>
    <div class="more-content flex-box">
      <div v-for="item in list.conList" :key="item.name" @click="toUrl(item)" class="more-list pointer flex-box flex-ver-v mr30">
        <img :src="item.img" class="imgs mr10" />
        <div class="font14 color-333 name">{{ item.name }}</div>
      </div>
    </div>
    <div class="font16 color-333 font mt30">常见问题</div>
    <div class="flex-box flex-ver-v mt15 quesList">
      <div class="points mr8"></div>
      <div class="font font14 color-333 ques-name">如何使用考勤功能？</div>
    </div>
  </div>
</template>
<script setup lang="ts">
import { ref } from "vue";
import { useRouter, useRoute } from "vue-router";
const router = useRouter();
const route = useRoute();
const routePath = ref();
routePath.value = route.path.split("/");
import { attendanceGroupList, todayStatistic } from "@/api/workbench/peopleAttendance";
import { parseTime } from "@/utils";
const today = ref();
today.value = parseTime(new Date().getTime(), "{y}-{m}-{d}");
const groupValue = ref("");
const options = ref();
const list = reactive({
  nums: {
    signNumber: 0,
    realNumber: 0,
    unSignNumber: 0,
    lateNumber: 0,
    fieldWorkNumber: 0
  },
  conList: [
    {
      img: new URL("@/assets/workbench/peopleAttendance/new-kaoqin.png", import.meta.url).href,
      name: "新增考勤组",
      url: "/peopleAttendance/groupManageAdd?type=1"
    },
    {
      img: new URL("@/assets/workbench/peopleAttendance/new-banci.png", import.meta.url).href,
      name: "新增班次",
      url: "/peopleAttendance/classesManageAdd?type=1"
    }
  ]
});
const toUrl = (item: any) => {
  router.push(`/${routePath.value[1]}${item.url}`);
};
const getattendanceGroupList = (size: number) => {
  let params = {
    page: 1,
    size: size
  };
  attendanceGroupList(params, { noLoading: size === 1 ? false : true }).then((res: any) => {
    if (res.code === 20000) {
      options.value = res.data.array;
      if (res.data.array.length > 0) {
        groupValue.value = res.data.array[0].attendanceGroupId;
        if (size === 1) {
          gettodayStatistic();
          setTimeout(() => {
            getattendanceGroupList(10000);
          });
        }
      }
    }
  });
};
const gettodayStatistic = () => {
  todayStatistic({ attendanceGroupId: groupValue.value }).then((res: any) => {
    list.nums = res.data;
    console.log(res);
  });
};
onMounted(() => {
  getattendanceGroupList(1);
});
</script>

<style scoped lang="scss">
.attendanceOverview {
  width: 100%;
  height: 100%;
  background: #fff;
  padding: 20px;
  border-radius: 6px;

  .font {
    font-family: PingFangSC-Medium, PingFang SC;
    font-weight: 500;
  }

  .list {
    width: 19%;
    height: 100px;
    background: #ffffff;
    box-shadow: 0px 3px 15px 0px rgba(26, 71, 148, 0.18);
    border-radius: 8px;
    text-align: center;

    .num {
      font-size: 31px;
      margin-top: 15px;
    }
  }

  .more-content {
    width: 100%;
    height: 81px;
    background: #ffffff;
    border-radius: 6px;
    border: 1px solid #f1f1f1;
    margin-top: 16px;
    padding: 20px;

    .more-list {
      .imgs {
        width: 40px;
        height: 40px;
      }

      &:hover {
        .name {
          color: $primary-color;
        }
      }
    }
  }

  .quesList {
    cursor: pointer;

    .points {
      width: 6px;
      height: 6px;
      background: #faa100;
      border-radius: 50%;
    }

    &:hover {
      .ques-name {
        color: $primary-color;
      }
    }
  }
}
</style>
