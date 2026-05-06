/*    */ package WEB.com.insigma.siis.local.business.fundcollect.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.siis.local.util.GlobalNames;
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
/*    */ public class TAXSocket
/*    */ {
/*    */   public static String request(String send) throws AppException {
/* 23 */     Socket server = null;
/* 24 */     BufferedReader in = null;
/* 25 */     PrintWriter out = null;
/* 26 */     String receive = null;
/*    */     try {
/* 28 */       server = new Socket(GlobalNames.TAX_SERVER_IP, GlobalNames.TAX_SERVER_PORT);
/*    */     
/*    */     }
/* 31 */     catch (Exception e) {
/* 32 */       throw new AppException("涓庡湴绋庡墠缃満杩炴帴澶辫触锛岃涓庣郴缁熺鐞嗗憳鑱旂郴锛?, e);
/*    */     } 
/*    */     
/*    */     try {
/* 36 */       in = new BufferedReader(new InputStreamReader(server.getInputStream()));
/* 37 */       out = new PrintWriter(server.getOutputStream());
/* 38 */       out.println(send);
/* 39 */       out.flush();
/* 40 */       receive = in.readLine();
/* 41 */     } catch (Exception e) {
/* 42 */       throw new AppException("涓庡湴绋庝氦鏄撳け璐ワ紝璇蜂笌绯荤粺绠＄悊鍛樿仈绯伙紒", e);
/*    */     } finally {
/* 44 */       if (out != null) out.close(); 
/* 45 */       if (in != null) try { in.close(); } catch (Exception exception) {} 
/* 46 */       if (server != null) try { server.close(); } catch (Exception exception) {}
/*    */     
/*    */     } 
/* 49 */     return receive;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\fundcollect\bs\TAXSocket.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
