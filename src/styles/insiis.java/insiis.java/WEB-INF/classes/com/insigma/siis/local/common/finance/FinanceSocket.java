/*    */ package WEB.com.insigma.siis.local.common.finance;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import java.io.BufferedReader;
/*    */ import java.io.InputStreamReader;
/*    */ import java.io.PrintWriter;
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
/*    */ 
/*    */ 
/*    */ public class FinanceSocket
/*    */ {
/*    */   public static String request(String send) throws AppException {
/* 23 */     Socket server = null;
/* 24 */     BufferedReader in = null;
/* 25 */     PrintWriter out = null;
/* 26 */     String receive = null;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/*    */     try {
/* 34 */       in = new BufferedReader(new InputStreamReader(server.getInputStream()));
/* 35 */       out = new PrintWriter(server.getOutputStream());
/* 36 */       out.println(send);
/* 37 */       out.flush();
/* 38 */       receive = in.readLine();
/* 39 */     } catch (Exception e) {
/* 40 */       throw new AppException("涓庤储鏀夸氦鏄撳け璐ワ紝璇蜂笌绯荤粺绠＄悊鍛樿仈绯伙紒", e);
/*    */     } finally {
/* 42 */       if (out != null) out.close(); 
/* 43 */       if (in != null) try { in.close(); } catch (Exception exception) {} 
/* 44 */       if (server != null) try { server.close(); } catch (Exception exception) {}
/*    */     
/*    */     } 
/* 47 */     return receive;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\common\finance\FinanceSocket.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
