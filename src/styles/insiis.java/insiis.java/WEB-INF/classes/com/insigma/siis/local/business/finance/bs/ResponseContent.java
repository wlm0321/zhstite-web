/*    */ package WEB.com.insigma.siis.local.business.finance.bs;
/*    */ 
/*    */ import com.insigma.siis.local.business.finance.bs.RespHead;
/*    */ 
/*    */ public class ResponseContent<T> {
/*    */   private RespHead respHead;
/*    */   
/*    */   public RespHead getRespHead() {
/*  9 */     return this.respHead;
/*    */   } private T responseBody;
/*    */   public void setRespHead(RespHead respHead) {
/* 12 */     this.respHead = respHead;
/*    */   }
/*    */   public T getResponseBody() {
/* 15 */     return this.responseBody;
/*    */   }
/*    */   public void setResponseBody(T responseBody) {
/* 18 */     this.responseBody = responseBody;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\finance\bs\ResponseContent.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
