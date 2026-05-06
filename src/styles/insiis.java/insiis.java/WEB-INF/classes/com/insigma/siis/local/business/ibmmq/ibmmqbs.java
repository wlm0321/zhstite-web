/*    */ package WEB.com.insigma.siis.local.business.ibmmq;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.siis.local.business.ibmmq.SendMessage;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ibmmqbs
/*    */ {
/*    */   public void send() throws AppException {
/* 13 */     SendMessage s = new SendMessage();
/* 14 */     s.SendMessageFiscal(Long.valueOf(2015L), Long.valueOf(5L), Long.valueOf(13L), Long.valueOf(2L), "1001");
/*    */     
/* 16 */     s.SendMessageFiscal(Long.valueOf(2015L), Long.valueOf(5L), Long.valueOf(13L), Long.valueOf(2L), "1002");
/*    */     
/* 18 */     s.SendMessageFiscal(Long.valueOf(2015L), Long.valueOf(5L), Long.valueOf(13L), Long.valueOf(2L), "1004");
/*    */     
/* 20 */     s.SendMessageFiscal(Long.valueOf(2015L), Long.valueOf(5L), Long.valueOf(13L), Long.valueOf(2L), "1005");
/*    */     
/* 22 */     s.SendMessageFiscal(Long.valueOf(2015L), Long.valueOf(5L), Long.valueOf(13L), Long.valueOf(2L), "1008");
/*    */     
/* 24 */     s.SendMessageFiscal(Long.valueOf(2015L), Long.valueOf(5L), Long.valueOf(13L), Long.valueOf(2L), "1009");
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\ibmmq\ibmmqbs.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
