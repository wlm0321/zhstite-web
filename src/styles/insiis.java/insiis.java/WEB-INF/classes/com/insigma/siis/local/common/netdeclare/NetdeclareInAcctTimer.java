/*    */ package WEB.com.insigma.siis.local.common.netdeclare;
/*    */ 
/*    */ import com.insigma.siis.local.common.netdeclare.NetdeclareInAcctTask;
/*    */ import com.insigma.siis.local.util.DateUtil;
/*    */ import java.util.Date;
/*    */ import java.util.Timer;
/*    */ import java.util.TimerTask;
/*    */ 
/*    */ public class NetdeclareInAcctTimer extends Timer {
/* 10 */   public static int interal = 1000;
/*    */   static TimerTask task;
/*    */   
/*    */   public void start() {
/* 14 */     stop();
/* 15 */     System.out.println("---");
/* 16 */     System.out.println(DateUtil.formatDateTime(new Date()));
/* 17 */     task = (TimerTask)new NetdeclareInAcctTask();
/* 18 */     schedule(task, 1000L, interal);
/*    */   }
/*    */   
/*    */   public void stop() {
/* 22 */     if (task != null) {
/* 23 */       task.cancel();
/* 24 */       task = null;
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\common\netdeclare\NetdeclareInAcctTimer.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
