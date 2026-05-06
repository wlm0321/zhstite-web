/*    */ package WEB.com.insigma.siis.local.common.shortmessage;
/*    */ 
/*    */ import com.insigma.siis.local.business.common.entity.Aa01;
/*    */ import com.insigma.siis.local.common.shortmessage.ShortMessageService;
/*    */ import com.insigma.siis.local.util.ComParameter;
/*    */ import java.util.TimerTask;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ShortMessageTask
/*    */   extends TimerTask
/*    */ {
/*    */   public void run() {
/* 16 */     ShortMessageService.netcontinueaddverify();
/*    */ 
/*    */     
/*    */     try {
/* 20 */       Aa01 aa01 = ComParameter.getAa01("SHORTMSG_SLEEPTIME");
/* 21 */       Thread.currentThread(); Thread.sleep(Long.valueOf(aa01.getAaa005()).longValue() * 60L * 1000L);
/* 22 */     } catch (Exception exception) {}
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\common\shortmessage\ShortMessageTask.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
