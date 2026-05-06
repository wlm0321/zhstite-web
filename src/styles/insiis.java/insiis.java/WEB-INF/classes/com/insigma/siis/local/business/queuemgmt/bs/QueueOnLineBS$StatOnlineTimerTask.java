/*     */ package WEB.com.insigma.siis.local.business.queuemgmt.bs;
/*     */ 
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ class StatOnlineTimerTask
/*     */   extends TimerTask
/*     */ {
/* 240 */   Log log = LogFactory.getLog(QueueOnLineBS.QueueOnlineTimerTask.class);
/*     */   
/*     */   public void run() {
/* 243 */     System.out.println("姝ｅ父妫€绱㈢粺璁¤〃......");
/* 244 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/*     */     try {
/* 247 */       QueueOnLineBS.this.database = new QueueDataBase();
/* 248 */       QueueOnLineBS.this.trans = sess.beginTransaction();
/* 249 */       String sql2 = "SELECT * FROM stat WHERE (RegDateTime > '2009-07-17 08:00:00') AND (RegDateTime < '2009-07-26 18:00:00') and (STATUS ='0') and (curedatetime is not null)";
/* 250 */       ResultSet rs = QueueOnLineBS.this.database.executeQuery(sql2);
/* 251 */       while (rs.next()) {
/* 252 */         String sql3 = "insert into stat(serialid,curegroupno,custname,custno,qno,serialno,regdatetime,curedatetime,status,userid,specail,appqstatus,curestatus,reggroupno,bynumber1,bynumber2,bytext1,bytext2,id)values (" + 
/*     */ 
/*     */           
/* 255 */           rs.getLong("serialid") + 
/* 256 */           "," + 
/* 257 */           rs.getLong("curegroupno") + 
/* 258 */           ",'" + 
/* 259 */           rs.getString("custname") + 
/* 260 */           "','" + 
/* 261 */           rs.getString("custno") + 
/* 262 */           "'," + 
/* 263 */           "'" + 
/* 264 */           rs.getString("qno") + 
/* 265 */           "'," + 
/* 266 */           rs.getLong("serialno") + 
/* 267 */           ",to_date(substr('" + 
/* 268 */           rs.getTimestamp("regdatetime") + 
/* 269 */           "',1,19),'yyyy-mm-dd hh24:mi:ss')," + 
/* 270 */           " to_date(substr('" + 
/* 271 */           rs.getTimestamp("curedatetime") + 
/* 272 */           "',1,19),'yyyy-mm-dd hh24:mi:ss')," + 
/* 273 */           " '" + 
/* 274 */           rs.getString("status") + 
/* 275 */           "','" + 
/* 276 */           rs.getString("userid") + 
/* 277 */           "'," + 
/* 278 */           rs.getLong("specail") + 
/* 279 */           "," + 
/* 280 */           rs.getLong("appqstatus") + 
/* 281 */           "," + 
/*     */           
/* 283 */           rs.getLong("curestatus") + 
/* 284 */           "," + 
/* 285 */           rs.getLong("reggroupno") + 
/* 286 */           "," + 
/* 287 */           rs.getLong("bynumber1") + 
/* 288 */           "," + 
/* 289 */           rs.getLong("bynumber2") + 
/* 290 */           ",'" + 
/* 291 */           rs.getString("bytext1") + 
/* 292 */           "','" + 
/* 293 */           rs.getString("bytext2") + 
/* 294 */           "'," + 
/*     */           
/* 296 */           rs.getLong("id") + ")";
/* 297 */         HBUtil.executeUpdate(sql3);
/*     */       } 
/* 299 */       QueueOnLineBS.this.trans.commit();
/*     */     }
/* 301 */     catch (Exception e) {
/*     */       try {
/* 303 */         QueueOnLineBS.this.trans.rollback();
/* 304 */       } catch (Exception exception) {
/*     */         return;
/*     */       } 
/*     */     } finally {
/*     */       try {
/* 309 */         QueueOnLineBS.this.database.close();
/* 310 */       } catch (Exception ex) {
/*     */         return;
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\queuemgmt\bs\QueueOnLineBS$StatOnlineTimerTask.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
