/*    */ package WEB.com.insigma.siis.local.business.suburbiamgmt.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.lbs.leaf.cp.util.SysUtil;
/*    */ import java.sql.CallableStatement;
/*    */ import java.sql.SQLException;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class JubaoSpecialBatchFundCalcBS
/*    */   extends BSSupport
/*    */ {
/*    */   public void save(String eab009, Long aaz001) throws AppException {
/* 23 */     HBSession session = HBUtil.getHBSession();
/* 24 */     Long aaz002 = BusinessLogBS.initializeBusLog("T20090", "1");
/* 25 */     CallableStatement proc = null;
/*    */     try {
/* 27 */       proc = session
/* 28 */         .connection()
/* 29 */         .prepareCall(
/* 30 */           "{ call Sbp_Denizenoldmgmt.p_JubaoSpecialfundcollection(?,?,?,?,?,?,?) }");
/*    */       
/* 32 */       proc.setLong(1, 0L);
/* 33 */       proc.setLong(2, aaz001.longValue());
/* 34 */       proc.setString(3, eab009);
/* 35 */       proc.setString(4, "T20094");
/* 36 */       proc.setString(5, SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 37 */       proc.registerOutParameter(6, 4);
/* 38 */       proc.registerOutParameter(7, 12);
/* 39 */       proc.execute();
/* 40 */       Integer ret = Integer.valueOf(proc.getInt(6));
/* 41 */       String msg = proc.getString(7);
/* 42 */       if (ret.intValue() == -1) {
/* 43 */         throw new AppException(msg);
/*    */       }
/* 45 */       session.flush();
/* 46 */     } catch (SQLException e) {
/* 47 */       throw new AppException("涓汉缂磋垂鏍稿畾澶辫触", e);
/*    */     } finally {
/*    */       try {
/* 50 */         if (proc != null)
/* 51 */           proc.close(); 
/* 52 */       } catch (SQLException ex) {
/* 53 */         throw new AppException("", ex);
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\suburbiamgmt\bs\JubaoSpecialBatchFundCalcBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
