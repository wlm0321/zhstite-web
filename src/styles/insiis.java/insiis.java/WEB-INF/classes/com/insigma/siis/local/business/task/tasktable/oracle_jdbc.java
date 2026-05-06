/*    */ package WEB.com.insigma.siis.local.business.task.tasktable;
/*    */ 
/*    */ import java.sql.Connection;
/*    */ import java.sql.DriverManager;
/*    */ import java.sql.PreparedStatement;
/*    */ import java.sql.ResultSet;
/*    */ import java.sql.Statement;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class oracle_jdbc
/*    */ {
/* 16 */   private Statement stmt = null;
/*    */   
/* 18 */   private ResultSet rs = null;
/*    */   
/* 20 */   private Connection conn = null;
/*    */   
/* 22 */   private PreparedStatement pre = null;
/*    */   
/*    */   public oracle_jdbc() {
/* 25 */     getConnection();
/*    */   }
/*    */   
/*    */   public Connection getConn() {
/* 29 */     return this.conn;
/*    */   }
/*    */   
/*    */   public void setConn(Connection conn) {
/* 33 */     this.conn = conn;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void getConnection() {
/*    */     try {
/* 43 */       String url = "jdbc:oracle:thin:@10.82.10.11:1521:jxsbdb1";
/* 44 */       String user = "task";
/* 45 */       String password = "task";
/* 46 */       this.conn = DriverManager.getConnection(url, user, password);
/* 47 */     } catch (Exception e) {
/* 48 */       System.out.println("jdbc: 鏁版嵁搴撹繛鎺ュけ璐ワ紒璇锋煡鐪嬫暟鎹簱閰嶇疆锛?);
/* 49 */       System.out.println(e);
/*    */     } 
/*    */   }
/*    */   
/*    */   public void close(Connection conn, Statement stmt, ResultSet rs, PreparedStatement pre) {
/*    */     try {
/* 55 */       if (rs != null) {
/* 56 */         rs.close();
/* 57 */         rs = null;
/*    */       } 
/* 59 */       if (stmt != null) {
/* 60 */         stmt.close();
/* 61 */         stmt = null;
/*    */       } 
/* 63 */       if (pre != null) {
/* 64 */         pre.close();
/* 65 */         pre = null;
/*    */       } 
/* 67 */       if (conn != null) {
/* 68 */         conn.close();
/* 69 */         conn = null;
/*    */       }
/*    */     
/* 72 */     } catch (Exception e) {
/* 73 */       System.out.println(e);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\task\tasktable\oracle_jdbc.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
