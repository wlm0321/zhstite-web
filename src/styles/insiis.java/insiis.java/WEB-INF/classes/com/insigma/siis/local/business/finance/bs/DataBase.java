/*    */ package WEB.com.insigma.siis.local.business.finance.bs;
/*    */ 
/*    */ import java.sql.CallableStatement;
/*    */ import java.sql.Connection;
/*    */ import java.sql.DriverManager;
/*    */ import java.sql.PreparedStatement;
/*    */ import java.sql.ResultSet;
/*    */ import java.sql.SQLException;
/*    */ import java.sql.Statement;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class DataBase
/*    */ {
/* 17 */   private String driverName = "";
/* 18 */   private String connURL = "";
/* 19 */   private String loginName = "";
/* 20 */   private String loginPass = "";
/*    */   
/* 22 */   private Connection conn = null;
/* 23 */   private PreparedStatement pstmt = null;
/* 24 */   private CallableStatement cstmt = null;
/* 25 */   private Statement stmt = null;
/* 26 */   private ResultSet rs = null;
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
/*    */   public DataBase(String database_name) throws SQLException {
/*    */     try {
/* 55 */       this.driverName = "net.sourceforge.jtds.jdbc.Driver";
/* 56 */       this.connURL = "jdbc:jtds:sqlserver://10.82.2.72:1433/" + database_name + ";TDS=8.0;charset=GBK;";
/* 57 */       this.loginName = "sa";
/*    */       
/* 59 */       this.loginPass = "Jxxhadmin!@#";
/* 60 */       Class.forName(this.driverName);
/* 61 */       this.conn = DriverManager.getConnection(this.connURL, this.loginName, this.loginPass);
/* 62 */       this.stmt = this.conn.createStatement(1004, 1007);
/*    */     }
/* 64 */     catch (Exception e) {
/* 65 */       System.out.println("DATABASE.DATABASE()" + e);
/* 66 */       throw new SQLException("杩炴帴鐢ㄥ弸鏁版嵁搴撳け璐?);
/*    */     } 
/*    */   }
/*    */   
/*    */   public Connection getConn() throws SQLException {
/* 71 */     return this.conn;
/*    */   }
/*    */   public Statement getStmt() throws SQLException {
/* 74 */     return this.stmt;
/*    */   }
/*    */   public PreparedStatement getPstmt(String sql) throws SQLException {
/* 77 */     this.pstmt = this.conn.prepareStatement(sql, 1004, 1007);
/* 78 */     return this.pstmt;
/*    */   }
/*    */   public CallableStatement getCstmt(String sql) throws SQLException {
/* 81 */     this.cstmt = this.conn.prepareCall(sql);
/* 82 */     return this.cstmt;
/*    */   }
/*    */ 
/*    */   
/*    */   public ResultSet executeQuery(String sql) throws SQLException {
/* 87 */     this.rs = this.stmt.executeQuery(sql);
/* 88 */     return this.rs;
/*    */   }
/*    */   
/*    */   public boolean close() {
/*    */     
/* 93 */     try { if (this.stmt != null) this.stmt.close(); 
/* 94 */       if (this.cstmt != null) this.cstmt.close(); 
/* 95 */       if (this.pstmt != null) this.pstmt.close(); 
/* 96 */       if (this.conn != null) this.conn.close();  }
/* 97 */     catch (SQLException e) { System.out.println("DATABASE.close()" + e); return false; }
/* 98 */      return true;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\finance\bs\DataBase.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
