/*    */ package WEB.com.insigma.siis.local.business.fundcollect.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.module.fundcollection.lowdeferedapply.LowDeferedApplyDTO;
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
/*    */ 
/*    */ public class LowDeferedApplyBS
/*    */   extends BSSupport
/*    */ {
/*    */   public Long save(LowDeferedApplyDTO dto) throws AppException {
/* 25 */     Long aaz002 = BusinessLogBS.initializeBusLog("A21100", "1");
/* 26 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "AC43");
/* 27 */     HBSession sess = HBUtil.getHBSession();
/* 28 */     String aae011 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 29 */     CallableStatement proc = null;
/*    */     try {
/* 31 */       proc = sess.connection().prepareCall(
/* 32 */           "{ call Sbp_Fundcollect.p_adjustac43low(?,?,?,?,?) }");
/* 33 */       proc.setLong(1, dto.getAac001().longValue());
/* 34 */       proc.setLong(2, aaz308.longValue());
/* 35 */       proc.setString(3, aae011);
/* 36 */       proc.registerOutParameter(4, 4);
/* 37 */       proc.registerOutParameter(5, 12);
/* 38 */       proc.execute();
/* 39 */       Integer ret = Integer.valueOf(proc.getInt(4));
/* 40 */       String msg = proc.getString(5);
/* 41 */       if (ret.intValue() == -1) {
/* 42 */         throw new AppException(msg);
/*    */       }
/* 44 */       sess.flush();
/* 45 */     } catch (SQLException e) {
/* 46 */       throw new AppException("鍙屼綆杞甯稿け璐?, e);
/*    */     } finally {
/*    */       try {
/* 49 */         if (proc != null)
/* 50 */           proc.close(); 
/* 51 */       } catch (SQLException ex) {
/* 52 */         throw new AppException("", ex);
/*    */       } 
/*    */     } 
/*    */     
/* 56 */     return aaz002;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\fundcollect\bs\LowDeferedApplyBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
