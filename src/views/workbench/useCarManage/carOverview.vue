<template>
  <div class="carOverview flex-box flex-direction-c">
    <div class="head-box">
      <div class="flex-box flex-ver-h-left">
        <div class="flex-box flex-between w100Per">
          <div class="flex-box flex-ver-v">
            <div class="icon-back flex-box flex-ver">
              <el-icon class="back" color="#999" @click="toBack">
                <ArrowLeft />
              </el-icon>
            </div>
            <span class="ml8">车辆安排总览</span>
            <el-date-picker
              class="datePicker ml10"
              v-model="weeklyDate"
              type="week"
              :clearable="false"
              :picker-options="{ firstDayOfWeek: 1 }"
              @change="newDateWeekHandle"
              :format="startDate + ' 至 ' + endDate"
              placeholder="请选择"
              style="width: 240px"
            >
            </el-date-picker>
          </div>
          <div class="flex-box flex-ver">
            <el-checkbox class="checked1" v-model="checked1" label="占用" />
            <el-checkbox class="checked2" v-model="checked2" label="冲突" />
            <!-- <el-button type="primary" class="head-button ml20" round @click="toDispatch">派车中心</el-button>
            <el-button type="default" class="head-button ml10" round @click="toManage">车务管理</el-button> -->
          </div>
        </div>
      </div>
    </div>
    <div class="content flex1 mt10">
      <t-layout-page class="flex-table">
        <t-layout-page-item>
          <t-table
            :table="postState.table"
            :columns="postState.table.columns"
            :cell-style="{ background: 'revert' }"
            :show-overflow-tooltip="false"
          >
            <template #one="{ scope }">
              <div v-for="(item, index) in scope.row.one" class="caruse-item" :key="index" @click="openInfo(item, $event)">
                {{ item.name }}
              </div>
              <!-- <div style="margin-top: 5px; width: 100px; height: 20px; background: #dfdfff; border-radius: 2px">
                {{ scope.row.carNumber }}
              </div> -->
            </template>
            <template #two="{ scope }">
              <div v-for="(item, index) in scope.row.two" class="caruse-item" :key="index" @click="openInfo(item, $event)">
                {{ item.name }}
              </div>
            </template>
            <template #three="{ scope }">
              <div v-for="(item, index) in scope.row.three" class="caruse-item" :key="index" @click="openInfo(item, $event)">
                {{ item.name }}
              </div>
            </template>
            <template #four="{ scope }">
              <div v-for="(item, index) in scope.row.four" class="caruse-item" :key="index" @click="openInfo(item, $event)">
                {{ item.name }}
              </div>
            </template>
            <template #five="{ scope }">
              <div v-for="(item, index) in scope.row.five" class="caruse-item" :key="index" @click="openInfo(item, $event)">
                {{ item.name }}
              </div>
            </template>
            <template #six="{ scope }">
              <div v-for="(item, index) in scope.row.six" class="caruse-item" :key="index" @click="openInfo(item, $event)">
                {{ item.name }}
              </div>
            </template>
            <template #seven="{ scope }">
              <div v-for="(item, index) in scope.row.seven" class="caruse-item" :key="index" @click="openInfo(item, $event)">
                {{ item.name }}
              </div>
            </template>
          </t-table>
        </t-layout-page-item>
      </t-layout-page>
      <div class="content-show" v-if="carUseInfoView" :style="`top:${contentFrom.top}px;left:${contentFrom.left}px`">
        <div class="flex-box flex-between flex-ver-v">
          <div class="flex-box flex-ver-v">
            <img src="@/assets/fullcalendar/richeng.png" class="richeng" />
            <div class="name ml10 font14">用车</div>
          </div>
          <img src="@/assets/fullcalendar/close.png" class="close" @click="carUseInfoView = false" />
        </div>
        <div class="flex-box flex-ver-v mt15">
          <img src="@/assets/fullcalendar/shijian.png" class="richeng" />
          <div class="font12 name ml10">
            <!-- {{ parseTime(contentInfo.info.startTime, "{y}-{m}-{d} {h}:{i}") }}-{{
              parseTime(contentInfo.info.endTime, "{y}-{m}-{d} {h}:{i}")
            }} -->
            {{ contentInfo.info.startTime }}-{{ contentInfo.info.endTime }}
          </div>
        </div>
        <div class="flex-box flex-ver-v mt15">
          <img src="@/assets/fullcalendar/neirong.png" class="richeng" />
          <div class="font12 name ml10 over-nowrap">{{ contentInfo.info.content }}</div>
        </div>
      </div>
    </div>
  </div>
</template>
<script setup lang="ts">
import { useRouter } from "vue-router";
// import { Search } from "@element-plus/icons-vue";
// import Child from "@/views/workbench/useCarManage/child.vue";
import dayjs from "dayjs";
import { ElInput } from "element-plus";

const router = useRouter();
const toBack = () => {
  router.push({ path: "/workbench/useCarManage" });
};
// const toDispatch = () => {
//   router.push({ path: "/workbench/useCarManage/dispatchCarManage" });
// };
// const toManage = () => {
//   router.push({ path: "/workbench/useCarManage/vehicleManage" });
// };

const checked1 = ref(true);
const checked2 = ref(true);

const weeklyDate = ref();
const startDate = ref();
const endDate = ref();
const getDateWeek = () => {
  const now = new Date();
  const nowTime = now.getTime();
  const day = now.getDay();
  const oneDayTime = 24 * 60 * 60 * 1000;
  const mondayTime = nowTime - (day - 2) * oneDayTime;
  weeklyDate.value = new Date(mondayTime);
  newDateWeekHandle();
};
const input = "";
const newDateWeekHandle = () => {
  const now = new Date(weeklyDate.value);
  const nowTime = now.getTime();
  const day = now.getDay();
  const oneDayTime = 24 * 60 * 60 * 1000;
  const mondayTime = nowTime - (day - 1) * oneDayTime;
  const sundayTime = nowTime + (7 - day) * oneDayTime;
  startDate.value = dayjs(mondayTime).format("YYYY-MM-DD");
  endDate.value = dayjs(sundayTime).format("YYYY-MM-DD");
};

const postState = reactive({
  table: {
    data: [
      {
        carNumber: "浙A·11111",
        one: [{ time: "1", name: "我是a", content: "1111111" }],
        two: [],
        three: [],
        four: [],
        five: [],
        six: [{ time: "1", name: "我是a", content: "6666666" }],
        seven: []
      },
      {
        carNumber: "浙A·22222",
        one: [],
        two: [],
        three: [],
        four: [],
        five: [
          { time: "1", name: "我是a", content: "555" },
          { time: "2", name: "我是b", content: "5555" }
        ],
        six: [],
        seven: []
      },
      {
        carNumber: "浙A·33333",
        one: [],
        two: [],
        three: [{ time: "1", name: "我是a", content: "333333" }],
        four: [],
        five: [],
        six: [],
        seven: []
      },
      {
        carNumber: "浙A·44444",
        one: [],
        two: [
          { time: "1", name: "我是a", content: "222222" },
          { time: "2", name: "我是b", content: "222222222" }
        ],
        three: [],
        four: [],
        five: [],
        six: [],
        seven: []
      },
      {
        carNumber: "浙A·55555",
        one: [],
        two: [],
        three: [],
        four: [{ time: "1", name: "我是a", content: "4444444" }],
        five: [],
        six: [],
        seven: []
      }
    ],
    columns: [
      {
        prop: "carNumber",
        label: "车牌号",
        // slotName: "carNumber",
        renderHeader: () => {
          const Child = () => {
            // return (
            //   <div>
            //     <ElInput v-model={input} class="tableHead-input" placeholder="请输入车牌号" prefix-icon="Search"></ElInput>
            //   </div>
            // );
            return h(
              "div",
              {},
              {
                default: () => [
                  h(ElInput, { value: input, class: "tableHead-input", placeholder: "请输入车牌号", prefixIcon: "Search" })
                ]
              }
            );
          };

          // return () => (
          //   <div>
          //     <Child />
          //   </div>
          // );
          return h(Child, {}, { default: () => "" });
          // <el-input v-model="input2" class="tableHead-input" placeholder="请输入车牌号" :prefix-icon="Search" />
          // <el-input class="tableHead-input" placeholder="请输入车牌号">
          //   <template #prefix>
          //     <el-icon color="#2E65DF">
          //       <Search />
          //     </el-icon>
          //   </template>
          // </el-input>
        }
      },
      // { prop: "carNumber", label: "车牌号" },
      { prop: "one", label: "星期一", slotName: "one" },
      { prop: "two", label: "星期二", slotName: "two" },
      { prop: "three", label: "星期三", slotName: "three" },
      { prop: "four", label: "星期四", slotName: "four" },
      { prop: "five", label: "星期五", slotName: "five" },
      { prop: "six", label: "星期六", slotName: "six" },
      { prop: "seven", label: "星期日", slotName: "seven" }
    ]
  }
});

const carUseInfoView = ref(false);
// const input = ref("");
const contentInfo = reactive({
  info: {
    content: "",
    endTime: "",
    startTime: ""
  }
});
const contentFrom = reactive({
  top: 0,
  left: 0
});

const openInfo = (item: any, event: any) => {
  // 获取鼠标位置
  const mouseX = event.clientX;
  const mouseY = event.clientY;

  // 设置contentFrom的top和left属性
  contentFrom.top = mouseY;
  contentFrom.left = mouseX;

  contentInfo.info.content = item.content;
  contentInfo.info.startTime = item.time;
  contentInfo.info.endTime = item.name;
  carUseInfoView.value = true;
};
onMounted(() => {
  getDateWeek();
});
</script>

<style scoped lang="scss">
// 修改选择框颜色
:deep(.checked1) .is-checked .el-checkbox__inner {
  background-color: #dfdfff;
  border-color: #dfdfff;
}

:deep(.checked2) .is-checked .el-checkbox__inner {
  background-color: #ffe8be;
  border-color: #ffe8be;
}

:deep(.el-checkbox__input).is-checked + .el-checkbox__label {
  color: #333333;
}

:deep(.el-checkbox__inner):hover {
  border-color: #a8abb2 !important;
}

.carOverview {
  height: 100%;
  border-radius: 6px;
  background: #fff;

  .head-box {
    width: 100%;
    padding: 16px;
    height: 50px;

    .icon-back {
      cursor: pointer;
      width: 26px;
      height: 26px;
      background: #ffffff;
      border-radius: 4px;
      border: 1px solid #e9e9e9;
    }

    span {
      height: 16px;
      font-size: 16px;
      font-weight: 600;
      color: #333333;
      line-height: 16px;
    }
    :deep(.datePicker) {
      .el-input__icon {
        color: $primary-default-color;
      }
    }
  }
  .head-button {
    width: 80px;
    height: 30px;
    // background: #004a9a;
    border-radius: 15px;
  }

  .content {
    .caruse-item {
      cursor: pointer;
      margin-top: 4px;
      width: 100%;
      height: 20px;
      background: #dfdfff;
      border-radius: 2px;
    }

    .caruse-item:first-child {
      margin-top: 0;
    }
  }

  :deep(.tableHead-input) {
    width: 100%;
    // height: 47px;
    border: none;
    background: #fafafa;
    box-shadow: inset 0px -1px 0px 0px #f0f0f0;
    .el-input__icon {
      margin-left: 10px;
      color: $primary-default-color;
    }
  }

  :deep(.t-table .el-pagination) {
    display: none;
  }

  :deep(.t-table .header_wrap) {
    display: none;
  }

  .content-show {
    width: 300px;
    background: #fff;
    box-shadow: 0px 13px 27px 0px rgba(0, 0, 0, 0.15);
    border-radius: 8px;
    border: 1px solid #e6e6e6;
    padding: 15px 12px;
    z-index: 9999;
    position: absolute;

    .richeng {
      width: 20px;
      height: 19px;
    }

    .name {
      font-family: PingFangSC-Semibold, PingFang SC;
      font-weight: 600;
      color: #333333;
    }

    .close {
      width: 12px;
      height: 12px;
      cursor: pointer;
    }

    .mess {
      border-top: 1px solid #e6e6e6;
      margin-top: 10px;
      padding-top: 10px;

      .num {
        color: $primary-default-color;
      }
    }
  }
}
</style>
