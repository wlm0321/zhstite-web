/*    */ package WEB.com.insigma.siis.local.business.shortmessage.bs;
/*    */ 
/*    */ import java.sql.Connection;
/*    */ import java.sql.DriverManager;
/*    */ import java.sql.PreparedStatement;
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
/*    */ public class ConnectionManager
/*    */ {
/* 18 */   private static final ThreadLocal connShCache = new ThreadLocal();
/*    */ 
/*    */ 
/*    */   
/*    */   public Connection getConnection() {
/* 23 */     Connection conn = null;
/* 24 */     PreparedStatement stmt = null;
/*    */ 
/*    */     
/*    */     try {
/* 28 */       String dbdriver = "net.sourceforge.jtds.jdbc.Driver";
/* 29 */       String connstr3 = "jdbc:jtds:sqlserver://10.82.2.109:2127;DatabaseName=OpenMas";
/* 30 */       String username3 = "openmas3";
/* 31 */       String password3 = "1qaz@WSX@3";
/*    */       
/* 33 */       Class.forName(dbdriver);
/* 34 */       conn = DriverManager.getConnection(connstr3, username3, password3);
/* 35 */       conn.setAutoCommit(false);
/*    */     }
/* 37 */     catch (Exception e) {
/*    */       
/* 39 */       System.err.println(e.getMessage());
/* 40 */       return null;
/*    */     } 
/* 42 */     return conn;
/*    */   }
/*    */   
/*    */   public void closePreparedStatement(PreparedStatement stmt) {
/*    */     try {
/* 47 */       stmt.close();
/*    */     }
/* 49 */     catch (Exception e) {
/* 50 */       e.printStackTrace();
/*    */     } 
/*    */   }
/*    */   
/*    */   public void closeConnection(Connection conn) {
/*    */     try {
/* 56 */       conn.close();
/*    */     }
/* 58 */     catch (Exception e) {
/* 59 */       e.printStackTrace();
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\shortmessage\bs\ConnectionManager.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
