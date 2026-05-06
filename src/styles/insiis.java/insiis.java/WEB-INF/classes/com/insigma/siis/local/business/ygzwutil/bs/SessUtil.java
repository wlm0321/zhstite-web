/*    */ package WEB.com.insigma.siis.local.business.ygzwutil.bs;
/*    */ 
/*    */ import org.hibernate.Session;
/*    */ import org.hibernate.SessionFactory;
/*    */ import org.hibernate.cfg.Configuration;
/*    */ import org.hibernate.classic.Session;
/*    */ 
/*    */ public class SessUtil {
/*  9 */   private static final ThreadLocal<Session> threadLock = new ThreadLocal<Session>();
/*    */   
/* 11 */   private static final SessionFactory factory = buildFactory();
/*    */ 
/*    */   
/*    */   private static SessionFactory buildFactory() {
/* 15 */     Configuration cfg = (new Configuration()).configure();
/* 16 */     return cfg.buildSessionFactory();
/*    */   }
/*    */   
/*    */   public static Session getSession() {
/*    */     Session session1;
/* 21 */     Session session = threadLock.get();
/*    */     
/* 23 */     if (session == null) {
/* 24 */       session1 = factory.openSession();
/*    */       
/* 26 */       threadLock.set(session1);
/*    */     } 
/* 28 */     return (Session)session1;
/*    */   }
/*    */ 
/*    */   
/*    */   public static void closeSession() {
/* 33 */     Session session = threadLock.get();
/*    */     
/* 35 */     if (session != null) {
/* 36 */       session.close();
/* 37 */       threadLock.set(null);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\ygzwutil\bs\SessUtil.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
