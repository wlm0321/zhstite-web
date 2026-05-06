/*     */ package WEB.com.insigma.siis.local.webservice;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import java.sql.Connection;
/*     */ import java.sql.PreparedStatement;
/*     */ import java.sql.SQLException;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class CZCollecttionTradeBathBS
/*     */ {
/*     */   private String getFtpPath(String functionname, String senddate) {
/*  78 */     return "330400/" + senddate + "/" + 
/*  79 */       functionname;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private List<String> getPCFileIDS(String pch) {
/*  87 */     String sql = "";
/*  88 */     sql = String.valueOf(sql) + "select distinct fileid  as maininfo from cz23 where banthpc = '" + 
/*  89 */       pch + "'";
/*     */     
/*  91 */     List<String> list = HBUtil.getHBSession().createSQLQuery(sql).list();
/*     */     
/*  93 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private List<String> getMFileList(String pch, String fileid) {
/* 115 */     String sql = "";
/* 116 */     sql = String.valueOf(sql) + "select '330400' ||'|'||";
/* 117 */     sql = String.valueOf(sql) + "'330401003'||aae001||aaz223 ||'|'||";
/*     */     
/* 119 */     sql = String.valueOf(sql) + "aae001||aaz223 ||'|'||";
/* 120 */     sql = String.valueOf(sql) + "'330401003' ||'|'||";
/* 121 */     sql = String.valueOf(sql) + "aac003 ||'|'||";
/* 122 */     sql = String.valueOf(sql) + "aac002 ||'|'||";
/* 123 */     sql = String.valueOf(sql) + "eac101 ||'|'||";
/* 124 */     sql = String.valueOf(sql) + "aae010 ||'|'||";
/* 125 */     sql = String.valueOf(sql) + "MAKEDATE ||'|'||";
/* 126 */     sql = String.valueOf(sql) + "MAKETIME ||'|'||";
/* 127 */     sql = String.valueOf(sql) + "to_char(aae022) ||'|'||";
/* 128 */     sql = String.valueOf(sql) + "YWCODE ||'|'||";
/* 129 */     sql = String.valueOf(sql) + "'109001' ||'|'||";
/* 130 */     sql = String.valueOf(sql) + "'鍢夊叴甯傚尰鐤椾繚闅滃眬' ||'|'||";
/* 131 */     sql = String.valueOf(sql) + "'6' ||'|'||";
/* 132 */     sql = String.valueOf(sql) + "'0' ||'|'||";
/* 133 */     sql = String.valueOf(sql) + "EXPIREDPAYDATE ||'|'||";
/* 134 */     sql = String.valueOf(sql) + "EXPIREDPAYTIME ||'|'||";
/* 135 */     sql = String.valueOf(sql) + "'0' ||'|'||";
/* 136 */     sql = String.valueOf(sql) + "PRINTINFO ||'|'||";
/* 137 */     sql = String.valueOf(sql) + "FJ1 ||'|'||";
/* 138 */     sql = String.valueOf(sql) + "FJCONTENT1 ||'|'||";
/* 139 */     sql = String.valueOf(sql) + "FJ2 ||'|'||";
/* 140 */     sql = String.valueOf(sql) + "FJCONTENT2 ||'|'||";
/* 141 */     sql = String.valueOf(sql) + "FJ3 ||'|'||";
/* 142 */     sql = String.valueOf(sql) + "FJCONTENT3 ||'|'||";
/* 143 */     sql = String.valueOf(sql) + "FJ4 ||'|'||";
/* 144 */     sql = String.valueOf(sql) + "FJCONTENT4 ||'|'||";
/* 145 */     sql = String.valueOf(sql) + "FJ5 ||'|'||";
/* 146 */     sql = String.valueOf(sql) + "FJCONTENT5 ||'|'||'|' ";
/* 147 */     sql = String.valueOf(sql) + " as maininfo from cz23 where banthpc = '" + pch + 
/* 148 */       "' and fileid = '" + fileid + "' order by aaz223";
/*     */     
/* 150 */     System.out.println("涓绘煡璇㈣鍙ワ細" + sql);
/*     */     
/* 152 */     List<String> list = HBUtil.getHBSession().createSQLQuery(sql).list();
/*     */     
/* 154 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private List<String> getCFileList(String pch, String fileid) {
/* 162 */     String sql = "";
/* 163 */     sql = String.valueOf(sql) + "select ";
/* 164 */     sql = String.valueOf(sql) + "'330401003'||a.aae001||a.aaz223 ||'|'||";
/*     */ 
/*     */ 
/*     */     
/* 168 */     sql = String.valueOf(sql) + "'0' ||'|'||";
/* 169 */     sql = String.valueOf(sql) + "'0' ||'|'||";
/* 170 */     sql = String.valueOf(sql) + "'' ||'|'||";
/* 171 */     sql = String.valueOf(sql) + "'' ||'|'||";
/* 172 */     sql = String.valueOf(sql) + "'浜烘皯甯? ||'|'||";
/* 173 */     sql = String.valueOf(sql) + "'1' ||'|'||";
/* 174 */     sql = String.valueOf(sql) + "to_char(a.aae022) ||'|'||";
/* 175 */     sql = String.valueOf(sql) + "to_char(a.aae022) ||'|'||";
/*     */ 
/*     */     
/* 178 */     sql = String.valueOf(sql) + " as maininfo from cz23 a where a.banthpc = '" + pch + 
/* 179 */       "' and a.fileid = '" + fileid + "' order by a.aaz223";
/*     */     
/* 181 */     System.out.println("鏄庣粏鏌ヨ璇彞锛? + sql);
/*     */     
/* 183 */     List<String> list = HBUtil.getHBSession().createSQLQuery(sql).list();
/*     */     
/* 185 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void saveTradeDetails(String tradeid, String[] details) throws AppException {
/* 239 */     String sql = "Insert Into Cz_Transdata (Transdataid, Transid, Sendtype, Datatype, Datacontent) Values (Sq_Cztradedataid.Nextval, " + 
/* 240 */       tradeid + ", '1', '2', ? )";
/* 241 */     HBSession sess = HBUtil.getHBSession();
/* 242 */     Connection conn = null;
/* 243 */     PreparedStatement pstmt = null;
/*     */     try {
/* 245 */       conn = sess.connection();
/* 246 */       conn.setAutoCommit(false);
/* 247 */       pstmt = conn.prepareStatement(sql, 
/* 248 */           1004, 
/* 249 */           1007);
/*     */       
/* 251 */       int tmp = 0;
/* 252 */       String tmpstr = "";
/* 253 */       for (int i = 0; i < details.length; i++) {
/* 254 */         tmpstr = details[i];
/* 255 */         if (tmpstr != null && !"".equals(tmpstr)) {
/* 256 */           pstmt.setString(1, tmpstr.trim());
/* 257 */           pstmt.addBatch();
/* 258 */           tmp++;
/* 259 */           if (tmp >= 200) {
/* 260 */             pstmt.executeBatch();
/* 261 */             conn.commit();
/* 262 */             tmp = 0;
/*     */           } 
/*     */         } 
/*     */       } 
/* 266 */       if (tmp > 0) {
/* 267 */         pstmt.executeBatch();
/* 268 */         conn.commit();
/*     */       } 
/* 270 */       conn.setAutoCommit(true);
/*     */       
/* 272 */       if (pstmt != null) {
/* 273 */         pstmt.close();
/*     */       }
/* 275 */       if (conn != null) {
/* 276 */         conn.close();
/*     */       }
/* 278 */     } catch (SQLException e) {
/*     */       try {
/* 280 */         conn.rollback();
/* 281 */       } catch (SQLException ee) {
/* 282 */         throw new AppException("鍥炴粴鎵ц澶辫触!!!");
/*     */       } 
/*     */     } finally {
/*     */       
/*     */       try {
/* 287 */         if (pstmt != null)
/* 288 */           pstmt.close(); 
/* 289 */         if (conn != null)
/* 290 */           conn.close(); 
/* 291 */       } catch (SQLException e) {
/* 292 */         throw new AppException("璧勬簮鍏抽棴澶辫触!!!");
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private String getAppDateByBatchno(String batchno) {
/* 344 */     String sql = "select max(appdate) as appdate from cz23 where batchno = '" + 
/* 345 */       batchno + "'";
/* 346 */     String appdate = HBUtil.getHBSession().createSQLQuery(sql)
/* 347 */       .uniqueResult().toString();
/* 348 */     return appdate;
/*     */   }
/*     */   
/*     */   public void downloadSingleAccountFile(String tradeid, String appdate, String styDbZsModel) {}
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\webservice\CZCollecttionTradeBathBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
