/*
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-09-16 16:21:18
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2023-09-22 16:33:13
 * @Description:
 * @FilePath: \ztportal-web\src\api\LayoutClassic\workbench\index.ts
 *
 */
import * as cooperate from "./cooperate/index"; //
import * as processApproval from "./processApproval/index"; //

// console.log({ ...cooperate }, "cooperate");
export default {
  ...cooperate,
  ...processApproval
};
