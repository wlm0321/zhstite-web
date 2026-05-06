<template>
  <div id="myFlexBox">
    <div id="silderLeft">
      <slot name="left"></slot>
    </div>
    <div class="moveBtn" v-move></div>
    <div id="silderRight">
      <slot name="right"></slot>
    </div>
  </div>
</template>
<script setup lang="ts" name="LayoutSlider">
const vMove = {
  mounted: (el: any) => {
    el.onmousedown = function (e: { clientX: any }) {
      //清除选中文字
      window.getSelection()?.empty();
      let init = e.clientX;
      let parent = document.getElementById("silderLeft");
      //外部盒子
      let box = document.getElementById("myFlexBox");
      //右边盒子
      let rightContent = document.getElementById("silderRight");
      let initWidth = parent?.offsetWidth;
      let boxWidth = box!.offsetWidth;
      //最大拖动宽度
      // let maxWidth = Number(boxWidth) * 0.95;
      let maxWidth = 487;
      document.onmousemove = function (e) {
        window.getSelection ? window.getSelection()?.removeAllRanges() : document.getSelection()?.empty();
        let end = e.clientX;
        let newWidth = end - init + initWidth!;
        if (newWidth > 187 && newWidth < maxWidth) {
          parent!.style.width = newWidth + "px";
          rightContent!.style.width = boxWidth - newWidth + "px";
        } else if (newWidth >= maxWidth) {
          end = maxWidth;
          parent!.style.width = maxWidth + "px";
          rightContent!.style.width = boxWidth - maxWidth + "px";
        } else {
          end = 250;
          // 最小宽度242
          parent!.style.width = 187 + "px";
          rightContent!.style.width = boxWidth - 187 + "px";
        }
      };
      document.onmouseup = function () {
        document.onmousemove = document.onmouseup = null;
      };
    };
  }
};
</script>
<style lang="scss">
#myFlexBox {
  width: 100%;
  height: 100%;
  min-height: inherit;
  display: flex;
  overflow: hidden;
}
#silderLeft {
  height: 100%;
  min-width: 187px;
  width: 187px;
  position: relative;
  overflow: auto;
  overflow-x: auto;
  background-color: var(--el-fill-color-blank);
  border-radius: 6px;
}

/* 拖动条 */
.moveBtn {
  height: 100%;
  width: 10px;
  border-top: 1px solid #f2f4f7;
  cursor: col-resize;
  background-color: #f2f4f7;
  opacity: 1;
  min-width: 10px;
  display: flex;
  align-items: center;
  .drag {
    width: 100%;
    height: 20px;
  }
}

.menuList {
  /* background-color: yellowgreen; */
  min-height: inherit;
}

#silderRight {
  height: 100%;
  overflow: hidden;
  flex: 1;
  /* flex: 1; */
  & > :deep(*) {
    height: 100%;
  }
}
</style>
