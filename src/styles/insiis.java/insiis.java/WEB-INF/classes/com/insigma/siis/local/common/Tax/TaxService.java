/*    */ package WEB.com.insigma.siis.local.common.Tax;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.siis.local.common.Tax.TaxFactory;
/*    */ import java.io.BufferedReader;
/*    */ import java.io.InputStreamReader;
/*    */ import java.io.PrintWriter;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class TaxService
/*    */   extends TaxFactory<String>
/*    */ {
/* 17 */   private PrintWriter out = null;
/*    */   
/* 19 */   private BufferedReader in = null;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public String request(String param) throws AppException {
/* 36 */     String receive = null;
/*    */     try {
/* 38 */       this.out = new PrintWriter(this.socket.getOutputStream());
/* 39 */       this.out.println(param);
/* 40 */       this.out.flush();
/* 41 */       this.in = new BufferedReader(new InputStreamReader(this.socket.getInputStream()));
/* 42 */       receive = this.in.readLine();
/* 43 */     } catch (Exception e) {
/* 44 */       throw new AppException(e.toString());
/*    */     } finally {
/* 46 */       socketClose();
/* 47 */       close();
/*    */     } 
/* 49 */     return receive;
/*    */   }
/*    */   
/*    */   private void close() throws AppException {
/* 53 */     if (this.out != null)
/* 54 */       this.out.close(); 
/* 55 */     if (this.in != null)
/*    */       try {
/* 57 */         this.in.close();
/* 58 */       } catch (Exception e) {
/* 59 */         throw new AppException(e.toString());
/*    */       }  
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\common\Tax\TaxService.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
