/*    */ package WEB.com.insigma.siis.local.business.queuemgmt.bs;
/*    */ 
/*    */ import java.sql.CallableStatement;
/*    */ import java.sql.Connection;
/*    */ import java.sql.DriverManager;
/*    */ import java.sql.PreparedStatement;
/*    */ import java.sql.ResultSet;
/*    */ import java.sql.SQLException;
/*    */ import java.sql.Statement;
/*    */ 
/*    */ public class QueueDataBase
/*    */ {
/* 13 */   private String driverName = "";
/* 14 */   private String connURL = "";
/* 15 */   private String loginName = "";
/* 16 */   private String loginPass = "";
/*    */   
/* 18 */   private Connection conn = null;
/* 19 */   private PreparedStatement pstmt = null;
/* 20 */   private CallableStatement cstmt = null;
/* 21 */   private Statement stmt = null;
/* 22 */   private ResultSet rs = null;
/*    */ 
/*    */   
/*    */   public QueueDataBase() throws SQLException {
/*    */     try {
/* 27 */       this.driverName = "net.sourceforge.jtds.jdbc.Driver";
/* 28 */       this.connURL = "jdbc:jtds:sqlserver://10.83.160.1:1433/autoqdb;TDS=8.0;charset=GBK;";
/* 29 */       this.loginName = "sa";
/* 30 */       this.loginPass = "";
/* 31 */       Class.forName(this.driverName);
/* 32 */       this.conn = DriverManager.getConnection(this.connURL, this.loginName, this.loginPass);
/* 33 */       this.stmt = this.conn.createStatement(1004, 1007);
/*    */     }
/* 35 */     catch (Exception e) {
/* 36 */       System.out.println("DATABASE.DATABASE()" + e);
/* 37 */       throw new SQLException("杩炴帴鎺掗槦鍙彿绯荤粺鍑洪敊锛侊紒");
/*    */     } 
/*    */   }
/*    */   
/*    */   public Connection getConn() throws SQLException {
/* 42 */     return this.conn;
/*    */   }
/*    */   public Statement getStmt() throws SQLException {
/* 45 */     return this.stmt;
/*    */   }
/*    */   public PreparedStatement getPstmt(String sql) throws SQLException {
/* 48 */     this.pstmt = this.conn.prepareStatement(sql, 1004, 1007);
/* 49 */     return this.pstmt;
/*    */   }
/*    */   public CallableStatement getCstmt(String sql) throws SQLException {
/* 52 */     this.cstmt = this.conn.prepareCall(sql);
/* 53 */     return this.cstmt;
/*    */   }
/*    */ 
/*    */   
/*    */   public ResultSet executeQuery(String sql) throws SQLException {
/* 58 */     this.rs = this.stmt.executeQuery(sql);
/* 59 */     return this.rs;
/*    */   }
/*    */   
/*    */   public boolean close() {
/*    */     
/* 64 */     try { if (this.stmt != null) this.stmt.close(); 
/* 65 */       if (this.cstmt != null) this.cstmt.close(); 
/* 66 */       if (this.pstmt != null) this.pstmt.close(); 
/* 67 */       if (this.conn != null) this.conn.close();  }
/* 68 */     catch (SQLException e) { System.out.println("DATABASE.close()" + e); return false; }
/* 69 */      return true;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\queuemgmt\bs\QueueDataBase.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
