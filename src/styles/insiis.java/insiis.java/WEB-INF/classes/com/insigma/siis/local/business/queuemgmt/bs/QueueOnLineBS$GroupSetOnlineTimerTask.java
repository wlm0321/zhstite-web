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
/*     */ class GroupSetOnlineTimerTask
/*     */   extends TimerTask
/*     */ {
/* 127 */   Log log = LogFactory.getLog(GroupSetOnlineTimerTask.class);
/*     */   
/*     */   public void run() {
/* 130 */     System.out.println("姝ｅ父妫€绱㈤槦鍒楄〃......");
/* 131 */     HBSession sess = HBUtil.getHBSession();
/*     */     try {
/* 133 */       QueueOnLineBS.this.trans = sess.beginTransaction();
/* 134 */       QueueOnLineBS.this.database = new QueueDataBase();
/* 135 */       String deleteSql = "delete from groupset ";
/* 136 */       HBUtil.executeUpdate(deleteSql);
/*     */       
/* 138 */       String sql = "SELECT * FROM GroupSet";
/* 139 */       ResultSet rs = QueueOnLineBS.this.database.executeQuery(sql);
/* 140 */       while (rs.next()) {
/* 141 */         String sql2 = "insert into groupset(groupno,groupname,qno,startqno,id,sldm) values(" + rs.getLong("groupno") + ",'" + rs.getString("groupname") + "','" + rs.getString("qno") + "'," + 
/* 142 */           "'" + rs.getString("startqno") + "'," + rs.getLong("id") + ",'" + rs.getString("sldm") + "')";
/* 143 */         HBUtil.executeUpdate(sql2);
/*     */       } 
/* 145 */       QueueOnLineBS.this.trans.commit();
/* 146 */     } catch (Exception e) {
/*     */       try {
/* 148 */         QueueOnLineBS.this.trans.rollback();
/* 149 */       } catch (AppException appException) {
/*     */         return;
/*     */       } 
/*     */     } finally {
/*     */       try {
/* 154 */         sess.closeSession();
/* 155 */         QueueOnLineBS.this.database.close();
/* 156 */       } catch (Exception ex) {
/*     */         return;
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\queuemgmt\bs\QueueOnLineBS$GroupSetOnlineTimerTask.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
