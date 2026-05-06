<template>
  <div>
    <dialogCom v-bind="DialogProps" ref="mapDialog" :width="'1000px'" :top="'30px'" :customClass="'mapDialog'" @submit="save">
      <div class="attendanceTimeBox">
        <div>
          <el-autocomplete
            style="width: 300px"
            class="mb10"
            v-model="searchTitle"
            :value-key="'title'"
            :fetch-suggestions="querySearch"
            placeholder="请输入查询地点"
            @select="handleSelect"
          />
          <el-button type="primary" class="ml10" @click="search">查询</el-button>
        </div>
        <div v-if="mapDialog?.dialogVisible" id="container" class="container"></div>
        <div class="flex-box mt10">
          <div class="flex-box flex-ver-v">
            <div class="w80">地点名称</div>
            <el-input style="width: 300px" v-model="selectAddress.address" placeholder="请地点名称" />
          </div>
          <div class="flex-box flex-ver-v ml20">
            <div class="w80">打卡距离</div>
            <el-input class="mr5" v-model="selectAddress.distance" placeholder="请输入打卡范围" />米
          </div>
        </div>
      </div>
    </dialogCom>
  </div>
</template>

<script setup lang="ts">
import dialogCom from "@/components/dialog/index.vue";
import md5 from "js-md5";
import { jsonp } from "vue-jsonp";
const { proxy } = getCurrentInstance() as any;
const $ElMessage = proxy.$ElMessage;

interface personFrom {
  distance: string;
  latLng?: null | object;
}
const props = withDefaults(defineProps<Partial<personFrom>>(), {
  distance: "",
  latLng: null
});
watch(
  () => props.distance,
  newValue => {
    selectAddress.value.distance = newValue;
  }
);
const DialogProps = { title: "打卡地点设置", footer: true };
const mapDialog = ref<InstanceType<typeof dialogCom> | null>(null);
const openDialog = () => {
  mapDialog.value?.openDialog();
};

let map: any = null;
const state = reactive<any>({
  markerLayer: "",
  marker: null,
  infoWindow: null,
  value: 1
});
//初始化地图
const TMap = (window as any).TMap; // TMap地图实例
const initMap = () => {
  var center = new TMap.LatLng(30.2647585, 120.1548545);
  map = new TMap.Map("container", {
    center: center, // 设置地图中心点坐标
    zoom: 15, // 设置地图缩放级别
    viewMode: "2D", // 设置2D模式
    showControl: true // 去掉控件
  });
  if (props.distance) {
    state.marker = null;
    addImgMarker(props.latLng);
    getAddress(props);
    map.panTo(props.latLng);
  } else {
    addImgMarker(center);
  }

  // 监听地图点击事件;
  map.on("click", (e: any) => {
    // 清除点标记
    state.marker.setMap(null);
    // 关闭信息窗关闭
    // state.infoWindow.close();
    state.marker = null;
    // 添加点标记
    addImgMarker(e.latLng);
    // // 地址解析
    getAddress(e);
  });
};
/**
 * 添加点标记
 * @param data data
 */
const addImgMarker = (data: any) => {
  state.marker = new TMap.MultiMarker({
    map: map,
    geometries: [{ position: new TMap.LatLng(data.lat, data.lng) }]
  });
};

/**
 * 逆地址解析
 * @param e 待解析经纬度
 */
const sig = ref("Xxwc7pGNnNgdpCRBz5iuEfgu9pttm9cI");
const key = ref("5AWBZ-KUSLN-O7FF2-SXPBB-QSSS7-3LBQU");
// const aa = ref();
const getAddress = (e: any) => {
  const csig = md5(
    `/ws/geocoder/v1?callback=jsonpCallback&key=${key.value}&location=${e.latLng.lat},${e.latLng.lng}&output=jsonp${sig.value}`
  );
  jsonp("https://apis.map.qq.com/ws/geocoder/v1", {
    callbackQuery: "callback",
    callbackName: "jsonpCallback",
    location: `${e.latLng.lat},${e.latLng.lng}`,
    key: key.value,
    output: "jsonp",
    sig: csig
  }).then((res: any) => {
    if (res.status === 121) {
      $ElMessage.error({ message: `${res.message}` });
    } else {
      selectAddress.value.location = res.result.location;
      selectAddress.value.address = res.result.formatted_addresses.recommend;
    }
  });
};

/**
 * 地图搜索和补全
 *
 */
const searchTitle = ref("");
const selectAddress = ref({
  location: {},
  title: "",
  address: "",
  distance: ""
});
interface RestaurantItem {
  location: object;
  title: string;
  address: string;
}
let addressList = ref<RestaurantItem[]>([]);
const querySearch = (queryString: string, cb: any) => {
  const csig = md5(
    `/ws/place/v1/suggestion?callback=jsonpCallback&key=${key.value}&keyword=${queryString}&output=jsonp${sig.value}`
  );
  jsonp("https://apis.map.qq.com/ws/place/v1/suggestion", {
    callbackQuery: "callback",
    callbackName: "jsonpCallback",
    keyword: `${queryString}`,
    key: key.value,
    output: "jsonp",
    sig: csig
  }).then((res: any) => {
    if (res.status === 121) {
      $ElMessage.error({ message: `${res.message}` });
    } else {
      addressList.value = res.data;
      const results = addressList.value;
      // const results = queryString ? addressList.value.filter(createFilter(queryString)) : addressList.value;
      cb(results);
    }
  });
};
const handleSelect = (item: any) => {
  selectAddress.value = item;
  console.log(item);
};
const search = () => {
  if (selectAddress.value.title) {
    // 清除点标记
    state.marker.setMap(null);
    state.marker = null;
    // 添加点标记
    addImgMarker(selectAddress.value.location);
    map.panTo(selectAddress.value.location);
  }
};
//
const emits = defineEmits(["mapinfo"]);
const save = () => {
  if (selectAddress.value.address === "" || selectAddress.value.distance === "") {
    $ElMessage.error({ message: "请选择地点且输入打卡距离" });
    return;
  }
  emits("mapinfo", selectAddress.value);
  searchTitle.value = "";
  selectAddress.value = {
    location: {},
    title: "",
    address: "",
    distance: ""
  };
  mapDialog.value!.dialogVisible = false;
};
defineExpose({ openDialog, initMap });
</script>

<style scoped lang="scss">
.attendanceTimeBox {
  height: 600px;
  overflow: hidden;
  width: 100%;
  background: #fff;
  border-radius: 6px;
  border: 1px solid #e5e5e5;
  padding: 10px;
  .font {
    font-family: PingFangSC-Medium, PingFang SC;
    font-weight: 500;
  }
  .w80 {
    width: 80px;
  }
}
.container {
  width: 100%;
  height: 490px;
  border: 10px solid #ececec;
  position: relative;
}
:deep(.mapDialog .el-dialog__body) {
  background: #f9f9f9;
  padding: 10px;
}
</style>
