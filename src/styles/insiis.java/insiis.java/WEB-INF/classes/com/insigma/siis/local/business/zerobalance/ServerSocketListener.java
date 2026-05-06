/*    */ package WEB.com.insigma.siis.local.business.zerobalance;
/*    */ 
/*    */ import com.insigma.odin.framework.util.GlobalNames;
/*    */ import com.insigma.siis.local.business.zerobalance.ServerThread;
/*    */ import javax.servlet.ServletContextEvent;
/*    */ import javax.servlet.ServletContextListener;
/*    */ 
/*    */ 
/*    */ public class ServerSocketListener
/*    */   implements ServletContextListener
/*    */ {
/*    */   public void contextInitialized(ServletContextEvent event) {
/* 13 */     String value = (String)GlobalNames.sysConfig.get("TRADE_PORT");
/* 14 */     if (value == null) {
/* 15 */       value = "7777";
/*    */     }
/*    */ 
/*    */ 
/*    */     
/* 20 */     (new ServerThread(Integer.parseInt(value))).start();
/*    */   }
/*    */   
/*    */   public void contextDestroyed(ServletContextEvent event) {}
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\zerobalance\ServerSocketListener.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
