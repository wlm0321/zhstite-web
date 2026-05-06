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
/*    */ public class BANKSocket
/*    */ {
/*    */   public static String request(String send, String aae008) throws AppException {
/* 23 */     Socket server = null;
/* 24 */     BufferedReader in = null;
/* 25 */     PrintWriter out = null;
/* 26 */     String receive = null;
/*    */     try {
/* 28 */       if (aae008 == null || aae008.equals(""))
/* 29 */         throw new AppException("閾惰浠ｇ爜鍑洪敊"); 
/* 30 */       if (aae008.equals("1000")) {
/*    */         
/* 32 */         server = new Socket(GlobalNames.BANK_SERVER_IP, GlobalNames.BANK_SERVER_PORT_GH);
/* 33 */       } else if (aae008.equals("2000") || aae008.equals("2020")) {
/*    */         
/* 35 */         server = new Socket(GlobalNames.BANK_SERVER_IP, GlobalNames.BANK_SERVER_PORT_NH);
/* 36 */       } else if (aae008.equals("3000")) {
/*    */         
/* 38 */         server = new Socket(GlobalNames.BANK_SERVER_IP, GlobalNames.BANK_SERVER_PORT_JH);
/* 39 */       } else if (aae008.equals("4000")) {
/*    */         
/* 41 */         server = new Socket(GlobalNames.BANK_SERVER_IP, GlobalNames.BANK_SERVER_PORT_ZHONGH);
/* 42 */       } else if (aae008.equals("5000")) {
/*    */         
/* 44 */         server = new Socket(GlobalNames.BANK_SERVER_IP, GlobalNames.BANK_SERVER_PORT_HS);
/* 45 */       } else if (aae008.equals("6000")) {
/*    */         
/* 47 */         server = new Socket(GlobalNames.BANK_SERVER_IP, GlobalNames.BANK_SERVER_PORT_YC);
/* 48 */       } else if (aae008.equals("7000")) {
/*    */         
/* 50 */         server = new Socket(GlobalNames.BANK_SERVER_IP, GlobalNames.BANK_SERVER_PORT_JX);
/* 51 */       } else if (aae008.equals("9100")) {
/*    */         
/* 53 */         server = new Socket(GlobalNames.BANK_SERVER_IP, GlobalNames.BANK_SERVER_PORT_ZH);
/*    */       }
/*    */     
/* 56 */     } catch (Exception e) {
/* 57 */       throw new AppException("涓庨摱琛屽墠缃満杩炴帴澶辫触锛岃涓庣郴缁熺鐞嗗憳鑱旂郴锛?, e);
/*    */     } 
/*    */     
/*    */     try {
/* 61 */       in = new BufferedReader(new InputStreamReader(server.getInputStream()));
/* 62 */       out = new PrintWriter(server.getOutputStream());
/* 63 */       out.println(send);
/* 64 */       out.flush();
/* 65 */       receive = in.readLine();
/* 66 */     } catch (Exception e) {
/* 67 */       throw new AppException("涓庨摱琛屼氦鏄撳け璐ワ紝璇蜂笌绯荤粺绠＄悊鍛樿仈绯伙紒", e);
/*    */     } finally {
/* 69 */       if (out != null) out.close(); 
/* 70 */       if (in != null) try { in.close(); } catch (Exception exception) {} 
/* 71 */       if (server != null) try { server.close(); } catch (Exception exception) {}
/*    */     
/*    */     } 
/* 74 */     return receive;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\fundcollect\bs\BANKSocket.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
