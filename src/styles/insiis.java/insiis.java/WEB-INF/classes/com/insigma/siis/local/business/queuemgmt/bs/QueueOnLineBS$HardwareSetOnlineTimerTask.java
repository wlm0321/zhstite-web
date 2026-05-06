/*    */ package WEB.com.insigma.siis.local.business.queuemgmt.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.queuemgmt.bs.QueueDataBase;
/*    */ import com.insigma.siis.local.business.queuemgmt.bs.QueueOnLineBS;
/*    */ import java.sql.ResultSet;
/*    */ import java.util.TimerTask;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ class HardwareSetOnlineTimerTask
/*    */   extends TimerTask
/*    */ {
/* 49 */   Log log = LogFactory.getLog(QueueOnLineBS.UserSetOnlineTimerTask.class);
/*    */   
/*    */   public void run() {
/* 52 */     System.out.println("姝ｅ父妫€绱㈡煖鍙版湇鍔＄姸鎬佸垪琛?.....");
/* 53 */     HBSession sess = HBUtil.getHBSession();
/*    */     try {
/* 55 */       QueueOnLineBS.this.trans = sess.beginTransaction();
/* 56 */       QueueOnLineBS.this.database = new QueueDataBase();
/* 57 */       String deleteSql = "delete from hardwareset ";
/* 58 */       HBUtil.executeUpdate(deleteSql);
/*    */       
/* 60 */       String sql = "SELECT * FROM hardwareset";
/* 61 */       ResultSet rs = QueueOnLineBS.this.database.executeQuery(sql);
/* 62 */       while (rs.next()) {
/* 63 */         String sql2 = "insert into hardwareset(hardwareid,roomno,userid,id,pause) values(" + rs.getLong("hardwareid") + ",'" + rs.getLong("roomno") + "','" + rs.getString("userid") + "'," + 
/* 64 */           rs.getLong("id") + ",'" + rs.getString("pause") + "')";
/* 65 */         HBUtil.executeUpdate(sql2);
/*    */       } 
/* 67 */       QueueOnLineBS.this.trans.commit();
/* 68 */     } catch (Exception e) {
/*    */       try {
/* 70 */         QueueOnLineBS.this.trans.rollback();
/* 71 */       } catch (AppException appException) {
/*    */         return;
/*    */       } 
/*    */     } finally {
/*    */       try {
/* 76 */         sess.closeSession();
/* 77 */         QueueOnLineBS.this.database.close();
/* 78 */       } catch (Exception ex) {
/*    */         return;
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\queuemgmt\bs\QueueOnLineBS$HardwareSetOnlineTimerTask.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
