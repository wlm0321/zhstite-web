/*    */ package WEB.com.insigma.siis.local.business.civilmgmt.shujujiaohuan;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.common.IEvent;
/*    */ import java.sql.CallableStatement;
/*    */ import java.sql.Connection;
/*    */ import java.sql.PreparedStatement;
/*    */ import java.sql.SQLException;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ShujujiaohuanBS
/*    */   extends BSSupport
/*    */   implements IEvent
/*    */ {
/*    */   public void payBalance(Long aae002, String aab301) throws AppException {
/* 24 */     Connection conn = HBUtil.getHBSession().connection();
/*    */     try {
/* 26 */       boolean a = delUser(aae002, aab301);
/* 27 */       CallableStatement proc = conn.prepareCall("{ call SBK_Mzscg.MZSCDS(?,?) }");
/* 28 */       proc.setString(1, aae002.toString());
/* 29 */       proc.setString(2, aab301);
/* 30 */       proc.execute();
/* 31 */     } catch (Exception e) {
/* 32 */       e.printStackTrace();
/* 33 */       throw new AppException("涓婁紶鏁版嵁鐢熸垚澶辫触锛?);
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean delUser(Long aae002, String aab301) {
/* 40 */     boolean flag = false;
/* 41 */     String sql = "delete from sr_detail_da_x where s_ny=? and s_qxbm =? ";
/* 42 */     String sql1 = "delete from sr_main_da_x where s_ny=? and s_qxbm =? ";
/* 43 */     Connection conn = null;
/* 44 */     PreparedStatement pstmt = null;
/* 45 */     PreparedStatement pstmt1 = null;
/*    */     try {
/* 47 */       conn = HBUtil.getHBSession().connection();
/* 48 */       pstmt = conn.prepareStatement(sql);
/* 49 */       pstmt.setLong(1, aae002.longValue());
/* 50 */       pstmt.setString(2, aab301);
/* 51 */       if (pstmt.executeUpdate() > 0) {
/* 52 */         flag = true;
/*    */       }
/*    */       
/* 55 */       pstmt1 = conn.prepareStatement(sql1);
/* 56 */       pstmt1.setLong(1, aae002.longValue());
/* 57 */       pstmt1.setString(2, aab301);
/* 58 */       if (pstmt1.executeUpdate() > 0) {
/* 59 */         flag = true;
/*    */       }
/* 61 */     } catch (SQLException e) {
/* 62 */       e.printStackTrace();
/*    */     } 
/* 64 */     return flag;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit() throws AppException {}
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void load(Long aaz308) throws AppException {}
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Object save() throws AppException {
/* 83 */     return null;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\civilmgmt\shujujiaohuan\ShujujiaohuanBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
