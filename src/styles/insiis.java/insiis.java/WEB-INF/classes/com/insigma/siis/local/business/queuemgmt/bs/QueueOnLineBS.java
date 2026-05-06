/*    */ package WEB.com.insigma.siis.local.business.queuemgmt.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.persistence.HBTransaction;
/*    */ import com.insigma.siis.local.business.queuemgmt.bs.QueueDataBase;
/*    */ import java.util.Timer;
/*    */ import java.util.TimerTask;
/*    */ import javax.servlet.ServletContextEvent;
/*    */ import javax.servlet.ServletContextListener;
/*    */ import javax.servlet.http.HttpServlet;
/*    */ import org.apache.commons.logging.Log;
/*    */ import org.apache.commons.logging.LogFactory;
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
/*    */ public class QueueOnLineBS
/*    */   extends HttpServlet
/*    */   implements ServletContextListener
/*    */ {
/*    */   private static final long serialVersionUID = 1L;
/* 27 */   Log log = LogFactory.getLog(com.insigma.siis.local.business.queuemgmt.bs.QueueOnLineBS.class);
/* 28 */   Timer timer = new Timer();
/* 29 */   QueueDataBase database = null;
/* 30 */   HBTransaction trans = null;
/*    */   public void contextDestroyed(ServletContextEvent arg0) {
/* 32 */     System.out.println("destory context....");
/* 33 */     this.timer.cancel();
/*    */   }
/*    */   
/*    */   public void contextInitialized(ServletContextEvent arg0) {
/* 37 */     System.out.println("initial context....");
/* 38 */     this.timer.schedule((TimerTask)new QueueOnlineTimerTask(this), 40000L, 60000L);
/*    */     
/* 40 */     this.timer.schedule((TimerTask)new HardwareSetOnlineTimerTask(this), 40000L, 60000L);
/*    */     
/* 42 */     this.timer.schedule((TimerTask)new GroupSetOnlineTimerTask(this), 40000L, 43200000L);
/*    */     
/* 44 */     this.timer.schedule((TimerTask)new UserSetOnlineTimerTask(this), 40000L, 43200000L);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\queuemgmt\bs\QueueOnLineBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
