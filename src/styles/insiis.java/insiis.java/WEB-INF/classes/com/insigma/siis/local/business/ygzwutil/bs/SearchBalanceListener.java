/*    */ package WEB.com.insigma.siis.local.business.ygzwutil.bs;
/*    */ import com.insigma.siis.local.business.ygzwutil.bs.ScheduledExceutorTest2;
/*    */ import java.util.Calendar;
/*    */ import java.util.Timer;
/*    */ import java.util.TimerTask;
/*    */ import javax.servlet.ServletContext;
/*    */ import javax.servlet.ServletContextEvent;
/*    */ import javax.servlet.ServletContextListener;
/*    */ 
/*    */ public class SearchBalanceListener implements ServletContextListener {
/* 11 */   private Timer timer = null;
/*    */   
/*    */   public void contextInitialized(ServletContextEvent event) {
/* 14 */     this.timer = new Timer(true);
/* 15 */     ServletContext context = event.getServletContext();
/*    */     
/* 17 */     event.getServletContext().log("瀹氭椂鍣ㄥ凡鍚姩");
/*    */     
/* 19 */     int earliestDateLong = 84661000;
/* 20 */     Calendar now = Calendar.getInstance();
/*    */     
/* 22 */     int hour = now.get(11);
/* 23 */     int minute = now.get(12);
/* 24 */     int second = now.get(13);
/* 25 */     int currentDateLong = (hour * 60 * 60 + minute * 60 + second) * 1000;
/*    */ 
/*    */     
/* 28 */     long delay = (earliestDateLong - currentDateLong);
/* 29 */     if (delay < 0L) {
/* 30 */       delay += 86400000L;
/*    */     }
/*    */     
/* 33 */     long period = 86400000L;
/*    */ 
/*    */ 
/*    */     
/* 37 */     this.timer.schedule((TimerTask)new ScheduledExceutorTest2(context), delay, period);
/* 38 */     event.getServletContext().log("宸茬粡娣诲姞浠诲姟");
/*    */   }
/*    */ 
/*    */   
/*    */   public void contextDestroyed(ServletContextEvent event) {
/* 43 */     this.timer.cancel();
/* 44 */     event.getServletContext().log("瀹氭椂鍣ㄩ攢姣?);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\ygzwutil\bs\SearchBalanceListener.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
