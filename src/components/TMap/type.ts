export declare namespace TMapType {
  interface propsType {
    entity_id: number; //终端id
    service_id: string | number; //服务id，要添加终端的轨迹服务id，需验证轨迹服务是否存在
    start_time: number; //开始时间戳，单位：秒
    end_time: number; //结束时间戳，单位：秒 ，距离开始时间不能超过24小时
    url: string;
  }
}
