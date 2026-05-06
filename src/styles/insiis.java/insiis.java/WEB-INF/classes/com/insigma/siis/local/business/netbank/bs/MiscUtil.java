/*    */ package WEB.com.insigma.siis.local.business.netbank.bs;
/*    */ 
/*    */ import java.text.SimpleDateFormat;
/*    */ import java.util.Date;
/*    */ 
/*    */ 
/*    */ public class MiscUtil
/*    */ {
/*    */   public static String getCurrentTimeStr() {
/* 10 */     long currentTime = System.currentTimeMillis();
/* 11 */     SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddkkmmssSSS");
/* 12 */     return sdf.format(Long.valueOf(currentTime));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static String getCurrentTimeStr(String now) {
/* 19 */     long currentTime = System.currentTimeMillis();
/* 20 */     SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddkkmmssSSS");
/* 21 */     return sdf.format(Long.valueOf(currentTime));
/*    */   }
/*    */   
/*    */   public static String formatTime(Date date) {
/* 25 */     SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddkkmmssSSS");
/* 26 */     return sdf.format(date);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\netbank\bs\MiscUtil.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
