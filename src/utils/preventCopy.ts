// h5禁止复制

const preventCopy = {
  mounted(el: any) {
    el.addEventListener("contextmenu", (e: any) => e.preventDefault());
    el.addEventListener("touchstart", (e: any) => {
      console.log(e);
      let timer = setTimeout(() => {
        e.preventDefault();
        e.stopPropagation();
        return false;
      }, 500);
      // 在touchend事件中清除计时器
      el.addEventListener("touchend", () => {
        clearTimeout(timer);
      });
    });
  },
  unmounted(el: any) {
    el.removeEventListener("contextmenu", (e: any) => e.preventDefault());
    el.removeEventListener("touchstart", (e: any) => e.preventDefault());
    el.removeEventListener("touchend", (e: any) => e.preventDefault());
  }
};
// 挂载，注册
const directivesCopy = {
  install: function (app: any) {
    app.directive("preventCopy", preventCopy);
  }
};
export default directivesCopy;
