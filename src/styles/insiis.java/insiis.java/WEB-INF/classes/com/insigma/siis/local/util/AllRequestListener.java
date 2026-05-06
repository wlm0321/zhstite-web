/*    */ package WEB.com.insigma.siis.local.util;
/*    */ 
/*    */ import javax.servlet.ServletRequestEvent;
/*    */ import javax.servlet.ServletRequestListener;
/*    */ import javax.servlet.http.HttpServletRequest;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class AllRequestListener
/*    */   implements ServletRequestListener
/*    */ {
/*    */   private HttpServletRequest request;
/* 13 */   private long time = 0L;
/* 14 */   private long tip = 300L;
/*    */   private Thread t;
/*    */   private boolean flag = false;
/*    */   
/*    */   public void requestDestroyed(ServletRequestEvent arg0) {
/* 19 */     this.request = (HttpServletRequest)arg0.getServletRequest();
/* 20 */     this.flag = true;
/* 21 */     this.t.interrupt();
/* 22 */     if (this.time > 300L) {
/* 23 */       System.out.println(this.request.getRequestURL() + "璇ヨ姹傛甯哥粨鏉?);
/*    */     }
/*    */   }
/*    */ 
/*    */   
/*    */   public void requestInitialized(ServletRequestEvent arg0) {
/* 29 */     this.request = (HttpServletRequest)arg0.getServletRequest();
/* 30 */     this.t = (Thread)new Object(this);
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 51 */     this.t.start();
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\loca\\util\AllRequestListener.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
