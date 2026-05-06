/*    */ package WEB.com.insigma.siis.local.module.Qmcb.LxInfoSelect;
/*    */ 
/*    */ public class Util {
/*    */   public static String getPostfix(String path) {
/*  5 */     if (path == null || "".equals(path.trim())) {
/*  6 */       return "";
/*    */     }
/*  8 */     if (path.contains(".")) {
/*  9 */       return path.substring(path.lastIndexOf(".") + 1, path.length());
/*    */     }
/* 11 */     return "";
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\Qmcb\LxInfoSelect\Util.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
