/*    */ package WEB.com.insigma.siis.local.module.task.overdueitems;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.module.task.overdueitems.OverdueItemsDTO;
/*    */ import com.insigma.siis.local.module.task.taskzw20.oracle_jdbc;
/*    */ import java.sql.CallableStatement;
/*    */ import java.sql.Connection;
/*    */ import java.sql.PreparedStatement;
/*    */ import java.sql.ResultSet;
/*    */ import java.sql.SQLException;
/*    */ 
/*    */ public class OverdueItemsVS
/*    */   extends VSSupport
/*    */ {
/*    */   public void Zw8008(String aaz3008) throws AppException {
/* 17 */     oracle_jdbc jdbc = new oracle_jdbc();
/* 18 */     jdbc.getConnection();
/* 19 */     CallableStatement proc = null;
/*    */     try {
/* 21 */       proc = jdbc.getConn().prepareCall("{ call Pkg_Callback_ZW20.Pro_Zw8008(?,?,?) }");
/* 22 */       proc.setString(1, aaz3008);
/* 23 */       proc.registerOutParameter(2, 4);
/* 24 */       proc.registerOutParameter(3, 12);
/* 25 */       proc.execute();
/* 26 */       int ret = proc.getInt(2);
/* 27 */       String msg = proc.getString(3);
/* 28 */       if (jdbc.getConn() != null) {
/* 29 */         jdbc.getConn().close();
/*    */       }
/* 31 */       if (proc != null) {
/* 32 */         proc.close();
/* 33 */         proc = null;
/*    */       } 
/* 35 */       if (ret < 0) {
/* 36 */         throw new AppException(msg);
/*    */       }
/* 38 */     } catch (SQLException e) {
/* 39 */       e.printStackTrace();
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public int Conclude(OverdueItemsDTO dto) throws AppException {
/* 45 */     oracle_jdbc jdbc = new oracle_jdbc();
/* 46 */     jdbc.getConnection();
/* 47 */     Connection con = null;
/* 48 */     PreparedStatement pre = null;
/* 49 */     ResultSet result = null;
/*    */     
/* 51 */     int flag = 0;
/*    */     try {
/* 53 */       String sql = "select aaz308 from zw_8008 where PROJID='" + dto.getProjid() + "'";
/* 54 */       con = jdbc.getConn();
/* 55 */       pre = con.prepareStatement(sql);
/* 56 */       result = pre.executeQuery();
/* 57 */       while (result.next()) {
/* 58 */         flag++;
/* 59 */         String aaz308 = result.getString(1);
/* 60 */         Zw8008(aaz308);
/*    */       } 
/* 62 */     } catch (Exception e) {
/* 63 */       e.printStackTrace();
/*    */     } finally {
/*    */       try {
/* 66 */         if (result != null)
/* 67 */           result.close(); 
/* 68 */         if (pre != null)
/* 69 */           pre.close(); 
/* 70 */         if (con != null)
/* 71 */           con.close(); 
/* 72 */         System.out.println("鏁版嵁搴撹繛鎺ュ凡鍏抽棴锛?);
/* 73 */       } catch (Exception e) {
/* 74 */         e.printStackTrace();
/*    */       } 
/*    */     } 
/*    */     
/* 78 */     return flag;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\task\overdueitems\OverdueItemsVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
