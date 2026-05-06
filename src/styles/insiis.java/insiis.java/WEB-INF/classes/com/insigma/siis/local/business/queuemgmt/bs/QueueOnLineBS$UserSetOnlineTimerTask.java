/*     */ package WEB.com.insigma.siis.local.business.queuemgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.queuemgmt.bs.QueueDataBase;
/*     */ import com.insigma.siis.local.business.queuemgmt.bs.QueueOnLineBS;
/*     */ import java.sql.ResultSet;
/*     */ import java.util.TimerTask;
/*     */ import org.apache.commons.logging.Log;
/*     */ import org.apache.commons.logging.LogFactory;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ class UserSetOnlineTimerTask
/*     */   extends TimerTask
/*     */ {
/*  87 */   Log log = LogFactory.getLog(UserSetOnlineTimerTask.class);
/*     */   
/*     */   public void run() {
/*  90 */     System.out.println("姝ｅ父妫€绱㈢敤鎴峰垪琛?.....");
/*  91 */     HBSession sess = HBUtil.getHBSession();
/*     */     try {
/*  93 */       QueueOnLineBS.this.trans = sess.beginTransaction();
/*  94 */       QueueOnLineBS.this.database = new QueueDataBase();
/*  95 */       String deleteSql = "delete from userset ";
/*  96 */       HBUtil.executeUpdate(deleteSql);
/*     */       
/*  98 */       String sql = "SELECT * FROM userset";
/*  99 */       ResultSet rs = QueueOnLineBS.this.database.executeQuery(sql);
/* 100 */       while (rs.next()) {
/* 101 */         String sql2 = "insert into userset (userid,username,pwd,power,id,sldm,lx) values(" + rs.getString("userid") + ",'" + rs.getString("username") + "','" + rs.getString("pwd") + "'," + 
/* 102 */           "'" + rs.getString("power") + "'," + rs.getLong("id") + ",'" + rs.getString("sldm") + "','" + rs.getString("lx") + "')";
/* 103 */         HBUtil.executeUpdate(sql2);
/*     */       } 
/* 105 */       QueueOnLineBS.this.trans.commit();
/* 106 */     } catch (Exception e) {
/*     */       try {
/* 108 */         QueueOnLineBS.this.trans.rollback();
/* 109 */       } catch (AppException appException) {
/*     */         return;
/*     */       } 
/*     */     } finally {
/*     */       try {
/* 114 */         sess.closeSession();
/* 115 */         QueueOnLineBS.this.database.close();
/* 116 */       } catch (Exception ex) {
/*     */         return;
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\queuemgmt\bs\QueueOnLineBS$UserSetOnlineTimerTask.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
