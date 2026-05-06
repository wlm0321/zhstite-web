/*    */ package WEB.com.insigma.siis.local.common.Tax;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.siis.local.common.Tax.TaxInterFace;
/*    */ import java.io.IOException;
/*    */ import java.net.Socket;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public abstract class TaxFactory<returnType>
/*    */   implements TaxInterFace<returnType>
/*    */ {
/* 20 */   protected static String Tax_SERVER_IP = "10.82.2.129";
/*    */ 
/*    */ 
/*    */ 
/*    */   
/* 25 */   protected static int Tax_SERVER_PORT = 9091;
/*    */ 
/*    */ 
/*    */ 
/*    */   
/* 30 */   protected Socket socket = null;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public TaxFactory() throws AppException {
/* 37 */     if (this.socket == null) {
/*    */       try {
/* 39 */         this.socket = new Socket(Tax_SERVER_IP, Tax_SERVER_PORT);
/* 40 */       } catch (Exception e) {
/* 41 */         socketClose();
/* 42 */         throw new AppException("杩炴帴澶辫触锛岃涓庣郴缁熺鐞嗗憳鑱旂郴锛?, e);
/*    */       } 
/*    */     }
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public abstract returnType request(String paramString) throws AppException;
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public final void socketClose() throws AppException {
/* 57 */     if (this.socket != null)
/*    */       try {
/* 59 */         this.socket.close();
/* 60 */       } catch (IOException e) {
/* 61 */         throw new AppException("", e);
/*    */       }  
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\common\Tax\TaxFactory.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
