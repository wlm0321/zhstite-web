<template>
  <dialogCom
    v-bind="DialogProps"
    ref="personDialog"
    :width="'600px'"
    :customClass="'personAddDialog'"
    @submit="save"
    @cancel="cancel"
  >
    <div class="dialogBody flex-box flex-direction-c">
      <div v-if="props.dialogTitle === '会议室'">
        <span class="typeTitle mr10">会议地点</span>
        <el-select filterable v-model="meetingPlaceId" placeholder="请选择会议地点" @change="meetingPlaceChange">
          <el-option v-for="item in optionList" :key="item.meetingPlaceId" :label="item.placeName" :value="item.meetingPlaceId" />
        </el-select>
      </div>
      <div v-if="props.dialogTitle === '会议室'" class="content-box mt20 flex-box flex1">
        <div v-if="mettingRoomList.length" class="con-body flex-box flex-wrap">
          <div
            v-for="item in mettingRoomList"
            :key="item.id"
            class="videoRoomBox flex-box flex-ver-v flex-between"
            :class="
              radioList.some((room: any) => room.meetingRoomId === item.id)
                ? 'boxActive'
                : '' || item.status === 1
                ? 'used flex-wrap'
                : ''
            "
            @click="selectItem(item)"
          >
            <div class="roomName" :style="item.status === 1 ? 'width: 100%' : ''">{{ item?.floor }} {{ item.name }}</div>
            <!-- <el-radio-group v-model="item.meetingRoomId" class="ml-4">
              <el-radio v-if="item.status !== 1" :value="radioList[item.sequence - 1]?.mettingRoomId"></el-radio>
            </el-radio-group> -->
            <div v-if="item.status === 1" class="usedName mt5">{{ item.staffName }} 占用</div>
          </div>
        </div>
        <div v-else class="flex-box flex-ver flex1">暂无会议室</div>
      </div>
      <div v-if="props.dialogTitle === '视频会议房间'">
        <span class="typeTitle mr10">预估坐席</span>
        <el-select v-model="number" class="mr14" @change="getList">
          <el-option label="小于等于60人" :value="101" />
          <el-option label="大于60人" :value="102" />
        </el-select>
        <span v-if="number == 101" class="tips">支持最多60人同时加入</span>
        <span v-if="number == 102" class="tips">支持最多200人同时加入</span>
      </div>
      <div v-if="props.dialogTitle === '视频会议房间'" class="content-box mt20 flex-box flex1">
        <div v-if="videoRoomList.length" class="con-body flex-box flex-wrap">
          <div
            v-for="item in videoRoomList"
            :key="item.id"
            class="videoRoomBox flex-box flex-ver-v flex-between"
            :class="radio2 === item.id ? 'boxActive' : '' || item.used ? 'used flex-wrap' : ''"
            @click="selectItem(item)"
          >
            <div class="roomName" :style="item.used ? 'width: 100%' : ''">{{ item.name }}</div>
            <el-radio-group v-model="radio2" class="ml-4">
              <el-radio v-if="!item.used" :value="item.id"></el-radio>
            </el-radio-group>
            <div v-if="item.used" class="usedName mr5">占用</div>
          </div>
        </div>
        <div v-else class="flex-box flex-ver flex1">暂无视频会议房间</div>
      </div>
    </div>
  </dialogCom>
</template>

<script setup lang="ts">
import { lineMeetingRoomList, meetingPlaceList, meetingRoomChoicelist } from "@/api/workbench/metting";
import dialogCom from "@/components/dialog/index.vue";
interface roomDialog {
  dialogTitle?: string;
  roomParams?: any;
}
const props = withDefaults(defineProps<Partial<roomDialog>>(), {
  dialogTitle: "视频会议房间",
  roomParams: {}
});
const number = ref(101); // 线上会议人数type
const meetingPlaceId = ref(); // 会议地点
const chooseMeetingPlaceId = ref(); // 选中的会议室的 会议地点
const managerName = ref(); // 会管人员name
const managerId = ref(); // 会管人员id
const mettingRoomNames: any = ref([]); // 会议室names
const mettingRoomIds: any = ref([]); // 会议室ids
const mettEqu: any = ref([]); // 设备

const radio1 = ref();
const radioList: any = ref([]);
const radio2 = ref();
const roomName = ref();
const selectItem = (item: any) => {
  if (!item.used) {
    if (props.dialogTitle === "视频会议房间") {
      radio2.value = item.lineMeetingRoomId;
      roomName.value = item.name;
    } else if (props.dialogTitle === "会议室") {
      if (item.status !== 1) {
        if (radioList.value.some((room: any) => room.meetingRoomId === item.meetingRoomId)) {
          radioList.value = radioList.value.filter((room: any) => room.meetingRoomId !== item.meetingRoomId);
        } else {
          radioList.value.push({
            meetingRoomId: item.meetingRoomId,
            meetingRoomName: item.name,
            meetingPlaceId: item.meetingPlaceId,
            meetingPlaceName: item.meetingPlaceName,
            managerId: item.managerIds
          });
        }
        radio1.value = item.meetingRoomId;
        chooseMeetingPlaceId.value = item.meetingPlaceId;
        roomName.value = item.name;
      }
    }
  }
};

const videoRoomList: any = ref([]);
const mettingRoomList: any = ref([]);
const emits = defineEmits(["getid"]);
const save = () => {
  if (props.dialogTitle === "会议室") {
    if (chooseMeetingPlaceId.value !== meetingPlaceId.value) {
    } else {
      mettingRoomNames.value = [];
      mettingRoomIds.value = [];
      managerName.value = [];
      managerId.value = [];
      mettEqu.value = [];
    }

    radioList.value.forEach((meetingRooms: any) => {
      // 选中的会议室name、id
      mettingRoomNames.value.push(meetingRooms.meetingRoomName);
      mettingRoomIds.value.push(meetingRooms.meetingRoomId);
      mettingRoomList.value.map((item: any) => {
        if (item.meetingRoomId === meetingRooms.meetingRoomId) {
          // 获取会议设备的唯一标识符
          const equipmentIds = Array.from(
            new Set(item.meetingEquipments.map((equipments: any) => equipments.meetingEquipmentId))
          );
          // 根据唯一标识符获取对应的会议设备对象
          const meetingEquipments = equipmentIds.map(meetingEquipmentId => {
            return item.meetingEquipments.find((equipments: any) => equipments.meetingEquipmentId === meetingEquipmentId);
          });
          // 移除已存在的会议设备对象
          mettEqu.value = mettEqu.value.filter((existingEquipment: any) => {
            return !meetingEquipments.some(
              (newEquipment: any) => newEquipment.meetingEquipmentId === existingEquipment.meetingEquipmentId
            );
          });
          // 新的会议设备对象添加到mettEqu数组中
          mettEqu.value.push(...meetingEquipments);

          item.managerList.forEach((res: any) => {
            managerName.value.push(res.meetingStaffName);
            managerId.value.push(res.meetingStaffId);
          });
        }
      });
    });
    // 去除重复项
    managerName.value = [...new Set(managerName.value)];
    managerId.value = [...new Set(managerId.value)];

    let params = {
      meetingPlaceId: chooseMeetingPlaceId.value,
      mettingRoomNames: mettingRoomNames.value,
      mettingRoomIds: mettingRoomIds.value,
      meetingManagerNames: managerName.value,
      meetingManagerIds: managerId.value,
      mettEqu: mettEqu.value
    };
    emits("getid", params);
    nextTick(() => {
      personDialog.value!.cancel();
    });
  }
  if (props.dialogTitle === "视频会议房间") {
    let params = {
      lineMeetingRoomId: radio2.value,
      name: roomName.value
    };
    emits("getid", params);
    nextTick(() => {
      personDialog.value!.cancel();
    });
  }
};

const cancel = () => {};
const personDialog: any = ref<InstanceType<typeof dialogCom> | null>(null);
const DialogProps = computed(() => {
  return {
    title: props.dialogTitle,
    footer: true,
    width: "856x"
  };
});
const openDialog = async () => {
  if (props.roomParams.timeChange === true) {
    radio1.value = null;
    radio2.value = null;
    props.roomParams.timeChange = false;
  }
  await getList();
  nextTick(() => {
    personDialog.value?.openDialog();
    if (props.dialogTitle === "会议室") {
      if (optionList.value.length > 0) {
        getRoomList();
      }
    }
  });
};
const getList = async () => {
  if (props.dialogTitle === "视频会议房间") {
    let params = {
      number: number.value,
      meetingStartTime: props.roomParams.startTime,
      meetingEndTime: props.roomParams.endTime
    };
    let res = await lineMeetingRoomList(params);
    videoRoomList.value = res.data.array;
    videoRoomList.value.sort((a: any, b: any) => {
      if (a.used && !b.used) {
        return 1;
      } else if (!a.used && b.used) {
        return -1;
      } else {
        return 0;
      }
    });
  }
};
const meetingPlaceChange = async () => {
  if (chooseMeetingPlaceId.value !== meetingPlaceId.value) {
    // 会议地点改变 置空选中list
    radioList.value = [];
  }
  getRoomList();
};
const getRoomList = async () => {
  let params = {
    meetingPlaceId: meetingPlaceId.value,
    meetingStartTime: props.roomParams.startTime,
    meetingEndTime: props.roomParams.endTime
  };
  let res = await meetingRoomChoicelist(params);
  if (res.code === 20000) {
    mettingRoomList.value = res.data.array
      .map((item: any) => ({
        ...item,
        floorNumber: parseInt(item.floor.match(/\d+/))
      }))
      .sort((a: any, b: any) => {
        if (a.status === 1 && b.status !== 1) {
          return 1;
        } else if (a.status !== 1 && b.status === 1) {
          return -1;
        } else {
          return a.floorNumber - b.floorNumber; // 根据楼层号排序
        }
      });
  }
};

// 会议地点
const optionList = ref();
const getmeetingPlaceList = async () => {
  let params = {};
  let res = await meetingPlaceList(params);
  if (res.code === 20000) {
    optionList.value = res.data.array;
    if (optionList.value.length > 0) {
      meetingPlaceId.value = optionList?.value[0].meetingPlaceId; // 将初始值设为第一个选项的ID
    }
  }
};
defineExpose({ openDialog });
onMounted(() => {
  getmeetingPlaceList();
});
</script>

<style scoped lang="scss">
:deep(.personAddDialog .el-dialog__body) {
  background: #f9f9f9;
  padding: 10px;
}
.dialogBody {
  padding: 20px;
  min-height: 260px;
  width: 100%;
  background: #fff;
  border-radius: 6px;
  .typeTitle {
    height: 14px;
    font-family: PingFangSC, PingFang SC;
    font-weight: 400;
    font-size: 12px;
    color: #666666;
    line-height: 14px;
    text-align: right;
    font-style: normal;
  }
  .el-select {
    width: 235px;
    height: 30px;
    background: #ffffff;
    // border: 1px solid #dbdbdb;
  }
  .tips {
    height: 17px;
    font-family: PingFangSC, PingFang SC;
    font-weight: 400;
    font-size: 12px;
    color: #999999;
    line-height: 17px;
    text-align: left;
    font-style: normal;
  }
  .con-body {
    align-content: flex-start;
  }
  .videoRoomBox {
    padding: 15px 10px;
    margin-right: 10px;
    margin-top: 14px;
    cursor: pointer;
    width: 172px;
    // height: 45px;
    background: #fafafa;
    border-radius: 4px;
    border: 1px solid #d0d0d0;
    .roomName {
      // max-width: 75%;
      overflow: hidden;
      text-overflow: ellipsis;
      white-space: nowrap;
      height: 12px;
      font-family: PingFangSC, PingFang SC;
      font-weight: 400;
      font-size: 12px;
      color: #333333;
      line-height: 12px;
      text-align: left;
      font-style: normal;
    }
    .usedName {
      // height: 12px;
      font-family: PingFangSC, PingFang SC;
      font-weight: 400;
      font-size: 12px;
      color: #ee5d55;
      line-height: 12px;
      text-align: left;
      font-style: normal;
    }
  }
  .boxActive {
    position: relative;
    background: #e2f0ff;
    border: 1px solid #004a9a;
  }
  .boxActive::before {
    content: "";
    position: absolute;
    top: 50%;
    right: 5%;
    transform: translate(-50%, -50%);
    width: 14px;
    height: 14px;
    border-radius: 50%;
    background-color: #fff;
    border: 3px solid #004a9a;
  }
  .noActive::before {
    content: "";
    position: absolute;
    top: 50%;
    right: 5%;
    transform: translate(-50%, -50%);
    width: 14px;
    height: 14px;
    border-radius: 50%;
    background-color: #fff;
    // border: 3px solid #004a9a;
  }
  .used {
    background: #ffe3e3;
    border: 1px solid #ee5d55;
  }
  .videoRoomBox:nth-child(3n) {
    margin-right: 0;
  }
  .videoRoomBox:nth-child(1),
  .videoRoomBox:nth-child(2),
  .videoRoomBox:nth-child(3) {
    margin-top: 0;
  }
}
</style>
