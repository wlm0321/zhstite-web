/*     */ package WEB.com.insigma.siis.local.business.queuemgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.queuemgmt.bs.QueueDataBase;
/*     */ import com.insigma.siis.local.business.queuemgmt.bs.QueueOnLineBS;
/*     */ import com.insigma.siis.local.util.DateUtil;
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
/*     */ class QueueOnlineTimerTask
/*     */   extends TimerTask
/*     */ {
/* 167 */   Log log = LogFactory.getLog(QueueOnlineTimerTask.class);
/*     */   
/*     */   public void run() {
/* 170 */     System.out.println("姝ｅ父妫€绱㈡帓闃熷彨鍙疯〃......");
/* 171 */     String date = null;
/* 172 */     HBSession sess = HBUtil.getHBSession();
/*     */     try {
/* 174 */       date = DateUtil.numDateToStr(DateUtil.sysDateToNum());
/* 175 */     } catch (AppException e) {
/* 176 */       e.printStackTrace();
/*     */     } 
/*     */     
/*     */     try {
/* 180 */       QueueOnLineBS.this.trans = sess.beginTransaction();
/* 181 */       String deleteSql = "SELECT count(1) as num FROM WaitQue WHERE (RegDateTime > '" + date + " 08:00:00') AND (RegDateTime < '" + date + " 18:00:00')";
/* 182 */       QueueOnLineBS.this.database = new QueueDataBase();
/* 183 */       ResultSet deleteRs = QueueOnLineBS.this.database.executeQuery(deleteSql);
/* 184 */       if (deleteRs.next() && deleteRs.getInt("num") > 0) {
/* 185 */         deleteSql = "delete from WaitQue where RegDateTime > to_date('" + date + " 08:00:00','yyyy-mm-dd hh24:mi:ss') " + 
/* 186 */           "AND RegDateTime < to_date('" + date + " 18:00:00','yyyy-mm-dd hh24:mi:ss')";
/* 187 */         HBUtil.executeUpdate(deleteSql);
/*     */       } 
/*     */       
/* 190 */       String sql = "SELECT * FROM WaitQue WHERE (RegDateTime > '" + date + " 08:00:00') AND (RegDateTime < '" + date + " 18:00:00') and (STATUS ='1')";
/*     */ 
/*     */       
/* 193 */       ResultSet rs = QueueOnLineBS.this.database.executeQuery(sql);
/*     */       
/* 195 */       while (rs.next()) {
/* 196 */         String sql3 = "insert into WaitQue(serialid,curegroupno,custname,custno,qno,serialno,regdatetime,status,userid,specail,appqstatus,curestatus,reggroupno,bynumber1,bynumber2,bytext1,bytext2,id)values (" + 
/*     */           
/* 198 */           rs.getLong("serialid") + "," + rs.getLong("curegroupno") + ",'" + rs.getString("custname") + "','" + rs.getString("custno") + "'," + 
/* 199 */           "'" + rs.getString("qno") + "'," + rs.getLong("serialno") + ",to_date(substr('" + rs.getTimestamp("regdatetime") + "',1,19),'yyyy-mm-dd hh24:mi:ss')," + 
/* 200 */           " '" + rs.getString("status") + "','" + rs.getString("userid") + "'," + rs.getLong("specail") + "," + rs.getLong("appqstatus") + "," + 
/* 201 */           rs.getLong("curestatus") + "," + rs.getLong("reggroupno") + "," + rs.getLong("bynumber1") + "," + rs.getLong("bynumber2") + ",'" + rs.getString("bytext1") + "','" + rs.getString("bytext2") + "'," + 
/* 202 */           rs.getLong("id") + ")";
/* 203 */         HBUtil.executeUpdate(sql3);
/*     */       } 
/* 205 */       String sql2 = "SELECT * FROM WaitQue WHERE (RegDateTime > '" + date + " 08:00:00') AND (RegDateTime < '" + date + " 18:00:00') and (STATUS ='0') and (curedatetime is not null)";
/* 206 */       rs = QueueOnLineBS.this.database.executeQuery(sql2);
/* 207 */       while (rs.next()) {
/* 208 */         String sql3 = "insert into WaitQue(serialid,curegroupno,custname,custno,qno,serialno,regdatetime,curedatetime,status,userid,specail,appqstatus,curestatus,reggroupno,bynumber1,bynumber2,bytext1,bytext2,id)values (" + 
/*     */           
/* 210 */           rs.getLong("serialid") + "," + rs.getLong("curegroupno") + ",'" + rs.getString("custname") + "','" + rs.getString("custno") + "'," + 
/* 211 */           "'" + rs.getString("qno") + "'," + rs.getLong("serialno") + ",to_date(substr('" + rs.getTimestamp("regdatetime") + "',1,19),'yyyy-mm-dd hh24:mi:ss')," + 
/* 212 */           " to_date(substr('" + rs.getTimestamp("curedatetime") + "',1,19),'yyyy-mm-dd hh24:mi:ss')," + 
/* 213 */           " '" + rs.getString("status") + "','" + rs.getString("userid") + "'," + rs.getLong("specail") + "," + rs.getLong("appqstatus") + "," + 
/* 214 */           rs.getLong("curestatus") + "," + rs.getLong("reggroupno") + "," + rs.getLong("bynumber1") + "," + rs.getLong("bynumber2") + ",'" + rs.getString("bytext1") + "','" + rs.getString("bytext2") + "'," + 
/* 215 */           rs.getLong("id") + ")";
/* 216 */         HBUtil.executeUpdate(sql3);
/*     */       } 
/* 218 */       QueueOnLineBS.this.trans.commit();
/* 219 */     } catch (Exception e) {
/*     */       try {
/* 221 */         QueueOnLineBS.this.trans.rollback();
/* 222 */       } catch (AppException appException) {
/*     */         return;
/*     */       } 
/*     */     } finally {
/*     */       try {
/* 227 */         sess.closeSession();
/* 228 */         QueueOnLineBS.this.database.close();
/* 229 */       } catch (Exception ex) {
/*     */         return;
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\queuemgmt\bs\QueueOnLineBS$QueueOnlineTimerTask.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
