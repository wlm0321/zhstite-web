/*
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-09-14 16:44:42
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-09-11 14:51:21
 * @Description:
 * @FilePath: \ztportal-web\src\utils\oss.ts
 *
 */
import { aliyunToken } from "@/api/index";
import OSS from "ali-oss";
import { ifPc } from "@/utils/index";
// const getStsToken = async () => {
//   return await aliyunToken();
// };
//转bolb对象
const toBlob = (urlData: any, fileType: any) => {
  let bytes = window.atob(urlData);
  let n = bytes.length;
  let u8arr = new Uint8Array(n);
  while (n--) {
    u8arr[n] = bytes.charCodeAt(n);
  }
  return new Blob([u8arr], { type: fileType });
};

export default {
  /**
   * 阿里云oss sdk文件上传  dir 上传到的文件位置
   * @param {*} file 文件流
   * @param {*} successCallback 成功回调
   * @param {*} errCallBack 失败回调
   * @param {*} bucketName 阿里云桶名（可以指定多个桶名）
   * @param {*} dir 上传文件夹路径  譬如images
   */

  async bucketUpload(file: any, successCallback = new Function(), errCallBack = new Function()) {
    const fileName = file.name; // 先获取上传要的资料签名
    const res = await aliyunToken();
    if (res.code === 20000) {
      // 实例化一个上传客户端
      const client = new OSS({
        // yourRegion填写Bucket所在地域。以华东1（杭州）为例，Region填写为oss-cn-hangzhou。
        region: res.data.region,
        // 从STS服务获取的临时访问密钥（AccessKey ID和AccessKey Secret）。
        accessKeyId: res.data.accessKeyId,
        accessKeySecret: res.data.accessKeySecret,
        // 从STS服务获取的安全令牌（SecurityToken）。
        stsToken: res.data.securityToken,
        // 填写Bucket名称。
        bucket: res.data.bucket,
        refreshSTSToken: async () => {
          // 向您搭建的STS服务获取临时访问凭证。
          const { data: res } = await aliyunToken();
          return {
            accessKeyId: res.data.accessKeyId, // 自己账户的accessKeyId或临时秘钥
            accessKeySecret: res.data.accessKeySecret, // 自己账户的accessKeySecret或临时秘钥
            stsToken: res.data.securityToken //  从STS服务获取的安全令牌（SecurityToken）。
          };
        },
        // 刷新临时访问凭证的时间间隔，单位为毫秒。
        refreshSTSTokenInterval: 3600 * 1000
      });
      let mobile = ifPc();
      res.data.dir += "/";
      let result: any;
      let timetemp = new Date().getTime();
      if (!mobile) {
        //pc
        const size = file.size;
        result = client.put(res.data.dir + timetemp + "_" + fileName, file);
        console.log(result, "result");
        result
          .then((aa: { name: string }) => {
            successCallback({
              attachment: fileName,
              aliyunAddress: res.data.domain + "/" + aa.name,
              size: size
            });
          })
          .catch((err: any) => {
            errCallBack(err);
          });
      } else {
        const fileN = file.content; //上面图片中有
        const base64 = fileN?.split(",").pop();
        const fileType = fileN.split(";").shift().split(":").pop();
        const blob = toBlob(base64, fileType);
        //blob转arrayBuffer
        const reader = new FileReader();
        reader.readAsArrayBuffer(blob);
        reader.onload = function (event: any) {
          const buffer = new OSS.Buffer(event.target.result);
          const size = file.file.size || file.size;
          const fileName = file.name || file.file.name; // 先获取上传要的资料签名
          result = client.put(res.data.dir + timetemp + "_" + fileName, buffer);
          result
            .then((aa: { name: string }) => {
              successCallback({
                attachment: fileName,
                aliyunAddress: res.data.domain + "/" + aa.name,
                size: size
              });
            })
            .catch((err: any) => {
              errCallBack(err);
            });
        };
      }
    }
  }
};
