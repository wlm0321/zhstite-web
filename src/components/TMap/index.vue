<template>
  <div id="map_container" class="map_container" ref="mapRef" @wheel.stop="handleWheel" @scroll.stop="handleWheel"></div>
</template>

<script setup lang="ts">
import { ref } from "vue";
const mapRef = ref();
const TMap = (window as any).TMap; // TMap地图实例
// import axios from "axios";
import { jsonp } from "vue-jsonp";

import { TMapType } from "./type";
import md5 from "js-md5";
const props = withDefaults(defineProps<Partial<TMapType.propsType>>(), {
  url: "/TMap",
  entity_id: undefined,
  service_id: "66d670f1825265b3ca8bb9a2",
  start_time: undefined,
  end_time: undefined
});
/**
 * 开发密钥（Key）
 */
const key = "JVZBZ-VRBCG-GM4QO-Q7E5S-FJYZ2-WKBX5";
/**
 *  SecretKey (SK)
 */
const sercretKey = "tIwWEltxKfnR7SnzuYR2RZbuN7nwJFdG";
// 地图实例
let map: any = null;
// marker图层
// let markerLayer = null;
// 创建线路的起点和终点坐标
let path: any = ref([]);
//经纬度
const formData = ref({
  lat: 30.291604,
  lng: 120.117152
});
/**
 * 轨迹查询/优化
 */
const getTraceSearch = async () => {
  let service_id = props.service_id;
  let entity_id = props.entity_id;
  let start_time = props.start_time || 1726651994;
  let end_time = props.end_time || 1726653251;
  // let url = props.url;
  //  请求路径+”?”+请求参数
  let getUrl = `/tracks/trace/search?callback=jsonpCallback&end_time=${end_time}&entity_id=${entity_id}&key=${key}&output=jsonp&service_id=${service_id}&start_time=${start_time}`;
  // 签名计算(sig)
  let sig = md5(getUrl + sercretKey);
  //计算得到的签名sig，放到请求中
  // let sigUrl = getUrl + "&sig=" + sig;
  let params = {
    end_time: end_time,
    entity_id: entity_id,
    key: key,
    output: "jsonp",
    service_id: service_id,
    start_time: start_time,
    sig: sig
  };
  await jsonp("https://apis.map.qq.com/tracks/trace/search", {
    callbackQuery: "callback",
    callbackName: "jsonpCallback",
    ...params
  }).then((result: any) => {
    //状态码，0代表成功，其他为失败
    if (result.status === 0) {
      result.result.track?.map((item: any) => {
        path.value.push(new TMap.LatLng(item.lat, item.lng));
      });
    }
  });
};
const handleWheel = (event: any) => {
  event.stopImmediatePropagation();
  event.preventDefault();
  // 你可以在这里处理滚轮事件
};
const initMap = async () => {
  window.addEventListener("scroll", handleWheel, { passive: false });
  await getTraceSearch();
  nextTick(() => {
    let center =
      new TMap.LatLng(
        (path.value[0].lat + path.value[path.value.length - 1].lat) / 2,
        (path.value[0].lng + path.value[path.value.length - 1].lng) / 2
      ) || new TMap.LatLng(formData.value);
    map = new TMap.Map("map_container", {
      key: key,
      center: center,
      zoom: 14, // 设置地图缩放级别
      viewMode: "3D", // 设置2D模式
      showControl: true // 去掉控件
    });
    let polylineLayer = new TMap.MultiPolyline({
      map, // 绘制到目标地图
      // 折线样式定义
      styles: {
        style_blue: new TMap.PolylineStyle({
          color: "#356FFF", // 线填充色
          width: 5, // 折线宽度
          borderWidth: 2, // 边线宽度
          borderColor: "#FFF", // 边线颜色
          lineCap: "round", // 线端头方式
          eraseColor: "rgba(190,188,188,1)",
          showArrow: true
        })
      },
      geometries: [
        {
          id: "erasePath",
          styleId: "style_blue",
          paths: path.value
        }
      ]
    });
    let marker = new TMap.MultiMarker({
      id: "map_container", //图层唯一标识
      map: map, //设置折线图层显示到哪个地图实例中
      styles: {
        "car-down": new TMap.MarkerStyle({
          width: 40, //小车图片宽度（像素）
          height: 40, //高度
          anchor: {
            //图片中心的像素位置（小车会保持车头朝前，会以中心位置进行转向）
            x: 20,
            y: 20
          },
          faceTo: "map", //取’map’让小车贴于地面，faceTo取值说明请见下文图示
          rotate: 180, //初始小车朝向（正北0度，逆时针一周为360度，180为正南）
          src: "https://test-bucket.zhihanyun.com/portal/1726650042263_trackCar.png" //小车图片（图中小车车头向上，即正北0度）
        }),
        start: new TMap.MarkerStyle({
          width: 28,
          height: 28,
          anchor: { x: 16, y: 32 },
          src: "https://test-bucket.zhihanyun.com/portal/1726711538855_trackStart.png"
        }),
        end: new TMap.MarkerStyle({
          width: 28,
          height: 28,
          anchor: { x: 16, y: 32 },
          src: "https://test-bucket.zhihanyun.com/portal/1726711811561_trackEnd.png"
        })
      },
      //折线数据定义
      geometries: [
        {
          //第1条线
          id: "car", //折线唯一标识，删除时使用
          styleId: "car-down", //绑定样式名
          position: path.value[0]
        },
        {
          id: "start",
          styleId: "start",
          position: path.value[0]
        },
        {
          id: "end",
          styleId: "end",
          position: path.value[path.value.length - 1]
        }
      ]
    });
    marker.moveAlong(
      {
        car: {
          //设置让"car"沿"path"移动，速度70公里/小时
          path: path.value,
          speed: 250,
          polylineLayer
        }
      },
      {
        autoRotation: true //车头始终向前（沿路线自动旋转）
      }
    );
    marker.on("moving", (e: any) => {
      var passedLatLngs = e.car && e.car.passedLatLngs;
      if (passedLatLngs) {
        // 使用路线擦除接口 eraseTo, https://lbs.qq.com/webApi/javascriptGL/glDoc/glDocVector
        polylineLayer.eraseTo("erasePath", passedLatLngs.length - 1, passedLatLngs[passedLatLngs.length - 1]);
      }
    });
    nextTick(() => {
      // map.addEventListener("scroll", handleScroll);
    });
  });
};
onMounted(() => {
  // 渲染地图
  nextTick(() => {
    initMap();
  });
});
</script>

<style scoped lang="scss">
.map_container {
  width: 100%;
  height: 100%;
  overflow: hidden;
  z-index: 1;

  // 阻止复制
  -webkit-user-select: none; /* Safari */
  -moz-user-select: none; /* Firefox */
  -ms-user-select: none; /* IE/Edge */
  user-select: none; /* 标准语法 */
}
</style>
