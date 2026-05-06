/*    */ package WEB.com.insigma.siis.local.common.shortmessage;
/*    */ 
/*    */ import com.insigma.siis.local.common.shortmessage.ShortMessageTask;
/*    */ import java.util.Timer;
/*    */ import java.util.TimerTask;
/*    */ 
/*    */ 
/*    */ public class ShortMessageTimer
/*    */   extends Timer
/*    */ {
/* 11 */   public static int interal = 1000;
/*    */   static TimerTask task;
/*    */   
/*    */   public void start() {
/* 15 */     stop();
/*    */ 
/*    */     
/* 18 */     task = (TimerTask)new ShortMessageTask();
/* 19 */     schedule(task, 1000L, interal);
/*    */   }
/*    */   
/*    */   public void stop() {
/* 23 */     if (task != null) {
/* 24 */       task.cancel();
/* 25 */       task = null;
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\common\shortmessage\ShortMessageTimer.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
