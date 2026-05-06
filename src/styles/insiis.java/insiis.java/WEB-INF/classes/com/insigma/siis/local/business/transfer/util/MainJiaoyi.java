/*    */ package WEB.com.insigma.siis.local.business.transfer.util;
/*    */ 
/*    */ import java.io.BufferedReader;
/*    */ import java.io.InputStreamReader;
/*    */ import java.io.OutputStreamWriter;
/*    */ import java.io.PrintWriter;
/*    */ import java.net.Socket;
/*    */ 
/*    */ public class MainJiaoyi {
/*    */   public String serv(String info1) throws Exception {
/* 11 */     Socket sk = new Socket("10.82.15.55", 19527);
/* 12 */     PrintWriter pw = new PrintWriter(new OutputStreamWriter(sk.getOutputStream(), "UTF-8"));
/* 13 */     pw.write(info1);
/* 14 */     pw.flush();
/* 15 */     sk.shutdownOutput();
/* 16 */     BufferedReader br = new BufferedReader(new InputStreamReader(sk.getInputStream(), "UTF-8"));
/* 17 */     String aa = "";
/* 18 */     String info = null;
/* 19 */     while ((info = br.readLine()) != null) {
/* 20 */       aa = String.valueOf(aa) + info + "\n";
/*    */     }
/*    */     
/* 23 */     br.close();
/* 24 */     pw.close();
/* 25 */     sk.close();
/* 26 */     return aa;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\transfe\\util\MainJiaoyi.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
