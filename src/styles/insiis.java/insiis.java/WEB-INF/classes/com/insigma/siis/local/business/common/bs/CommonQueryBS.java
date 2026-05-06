/*     */ package WEB.com.insigma.siis.local.business.common.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import java.sql.Connection;
/*     */ import java.sql.PreparedStatement;
/*     */ import java.sql.ResultSet;
/*     */ import java.sql.ResultSetMetaData;
/*     */ import java.sql.SQLException;
/*     */ import java.sql.Statement;
/*     */ import java.util.HashMap;
/*     */ import java.util.Vector;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class CommonQueryBS
/*     */ {
/*     */   String querySQL;
/*     */   Connection conn;
/*  28 */   PreparedStatement statement = null;
/*     */ 
/*     */   
/*     */   public CommonQueryBS() {}
/*     */ 
/*     */   
/*     */   public CommonQueryBS(Connection conn, String sql) {
/*  35 */     this.conn = conn;
/*  36 */     this.querySQL = sql;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Vector query() throws AppException {
/*  43 */     Statement stmt = null;
/*  44 */     ResultSet rs = null;
/*  45 */     ResultSetMetaData rsmd = null;
/*  46 */     Vector<HashMap<Object, Object>> rtnVector = new Vector();
/*     */     
/*     */     try {
/*  49 */       stmt = this.conn.createStatement();
/*  50 */       rs = stmt.executeQuery(this.querySQL);
/*  51 */       rsmd = rs.getMetaData();
/*  52 */       int cols = rsmd.getColumnCount();
/*     */       
/*  54 */       while (rs.next()) {
/*  55 */         HashMap<Object, Object> hm = new HashMap<Object, Object>();
/*  56 */         for (int j = 1; j <= cols; j++) {
/*  57 */           hm.put(rsmd.getColumnName(j).toLowerCase(), rs.getString(j));
/*     */         }
/*  59 */         rtnVector.add(hm);
/*     */       }
/*     */     
/*     */     }
/*  63 */     catch (Exception e) {
/*  64 */       throw new AppException("鏌ヨ澶辫触", e);
/*     */     } finally {
/*     */       try {
/*  67 */         if (rs != null) rs.close(); 
/*  68 */         if (stmt != null) stmt.close(); 
/*  69 */       } catch (SQLException ex) {
/*  70 */         throw new AppException(ex.toString());
/*     */       } 
/*     */     } 
/*  73 */     return rtnVector;
/*     */   }
/*     */ 
/*     */   
/*     */   public Vector queryPrep() throws AppException {
/*  78 */     ResultSet rs = null;
/*  79 */     ResultSetMetaData rsmd = null;
/*  80 */     Vector<HashMap<Object, Object>> rtnVector = new Vector();
/*     */     
/*     */     try {
/*  83 */       rs = this.statement.executeQuery();
/*  84 */       rsmd = rs.getMetaData();
/*  85 */       int cols = rsmd.getColumnCount();
/*  86 */       while (rs.next()) {
/*  87 */         HashMap<Object, Object> hm = new HashMap<Object, Object>();
/*  88 */         for (int j = 1; j <= cols; j++) {
/*  89 */           hm.put(rsmd.getColumnName(j).toLowerCase(), rs.getString(j));
/*     */         }
/*  91 */         rtnVector.add(hm);
/*     */       }
/*     */     
/*     */     }
/*  95 */     catch (Exception e) {
/*  96 */       throw new AppException("鏌ヨ澶辫触", e);
/*     */     } finally {
/*     */       try {
/*  99 */         if (rs != null) rs.close(); 
/* 100 */         if (this.statement != null) this.statement.close(); 
/* 101 */       } catch (SQLException ex) {
/* 102 */         throw new AppException(ex.toString());
/*     */       } 
/*     */     } 
/* 105 */     return rtnVector;
/*     */   }
/*     */   
/*     */   public PreparedStatement getPreparedStatement(Connection connection, String sql) throws AppException {
/*     */     try {
/* 110 */       this.conn = connection;
/* 111 */       this.statement = this.conn.prepareStatement(sql);
/* 112 */     } catch (SQLException e) {
/*     */       try {
/* 114 */         if (this.statement != null)
/* 115 */           this.statement.close(); 
/* 116 */       } catch (SQLException ex) {
/* 117 */         throw new AppException(ex.toString());
/*     */       } 
/*     */     } 
/* 120 */     return this.statement;
/*     */   }
/*     */   
/*     */   public void isColse() throws AppException {
/*     */     try {
/* 125 */       if (this.statement != null)
/* 126 */         this.statement.close(); 
/* 127 */     } catch (SQLException ex) {
/* 128 */       throw new AppException(ex.toString());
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
/*     */   public void setConnection(Connection connection) {
/* 148 */     this.conn = connection;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setQuerySQL(String string) {
/* 155 */     this.querySQL = string;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\common\bs\CommonQueryBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
