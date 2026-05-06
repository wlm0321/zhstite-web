/*    */ package WEB.com.insigma.siis.local.common.finance;
/*    */ 
/*    */ import com.insigma.siis.local.util.DateUtil;
/*    */ import java.util.Date;
/*    */ import java.util.TimerTask;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class FinanceInAcctTask
/*    */   extends TimerTask
/*    */ {
/*    */   public void run() {
/* 14 */     System.out.println(DateUtil.formatDateTime(new Date()));
/*    */     try {
/* 16 */       Thread.currentThread(); Thread.sleep(7000L);
/* 17 */     } catch (Exception exception) {}
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\common\finance\FinanceInAcctTask.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
