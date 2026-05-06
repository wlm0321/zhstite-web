// import { useAuthStore } from "./auth"; //多个不同需缓存的方法
import { useGlobalStore } from "./global"; //多个不同需缓存的方法
import { useUserStore } from "./user"; //多个不同需缓存的方法
export interface PiniaStore {
  // useAuthStore: ReturnType<typeof useAuthStore>;
  useGlobalStore: ReturnType<typeof useGlobalStore>;
  useUserStore: ReturnType<typeof useUserStore>;
}
const piniaStore: PiniaStore = {} as PiniaStore;
/**
 * 注册app状态库
 */
// console.log(useAuthStore());
export const registerStore = () => {
  // piniaStore.useAuthStore = useAuthStore();
  piniaStore.useGlobalStore = useGlobalStore();
  piniaStore.useUserStore = useUserStore();
};
export default piniaStore;
