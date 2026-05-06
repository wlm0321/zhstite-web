/*    */ package WEB.com.insigma.siis.local.business.finance.bs;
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
/*    */ public class CCBSocket
/*    */ {
/*    */   public static String request(String send) throws AppException {
/* 22 */     Socket server = null;
/* 23 */     BufferedReader in = null;
/* 24 */     PrintWriter out = null;
/* 25 */     String receive = null;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/*    */     try {
/* 33 */       in = new BufferedReader(new InputStreamReader(server.getInputStream()));
/* 34 */       out = new PrintWriter(server.getOutputStream());
/* 35 */       out.println(send);
/* 36 */       out.flush();
/* 37 */       receive = in.readLine();
/* 38 */     } catch (Exception e) {
/* 39 */       throw new AppException("涓庡缓琛屼氦鏄撳け璐ワ紝璇蜂笌绯荤粺绠＄悊鍛樿仈绯伙紒", e);
/*    */     } finally {
/* 41 */       if (out != null) out.close(); 
/* 42 */       if (in != null) try { in.close(); } catch (Exception exception) {} 
/* 43 */       if (server != null) try { server.close(); } catch (Exception exception) {}
/*    */     
/*    */     } 
/* 46 */     return receive;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\finance\bs\CCBSocket.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
