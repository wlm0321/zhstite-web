/*    */ package WEB.com.insigma.siis.local.business.oldage.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.oldage.bs.BenefitPayBalanceDTO;
/*    */ import com.insigma.siis.local.common.IEvent;
/*    */ import com.lbs.leaf.cp.util.SysUtil;
/*    */ import java.sql.CallableStatement;
/*    */ import java.sql.Connection;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class BenefitPayBalanceBS2
/*    */   extends BSSupport
/*    */   implements IEvent
/*    */ {
/*    */   public void payBalance(BenefitPayBalanceDTO dto) throws AppException {
/* 21 */     Connection conn = HBUtil.getHBSession().connection();
/*    */     
/*    */     try {
/* 24 */       CallableStatement proc = conn.prepareCall("{ call sbp_benefitpaybala_jg.P_PayBalance_Main(?) }");
/* 25 */       proc.setLong(1, dto.getAae002().longValue());
/* 26 */       proc.execute();
/* 27 */     } catch (Exception e) {
/* 28 */       e.printStackTrace();
/* 29 */       throw new AppException("寰呴亣鏀粯缁撶畻澶辫触锛?);
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void rollback(BenefitPayBalanceDTO dto) throws AppException {
/* 41 */     Connection conn = HBUtil.getHBSession().connection();
/*    */ 
/*    */ 
/*    */     
/*    */     try {
/* 46 */       CallableStatement proc = conn.prepareCall("{ call sbp_benefitpaybala_jg.P_PayBalance_Rollback_Main(?) }");
/* 47 */       proc.setLong(1, dto.getEaz035().longValue());
/* 48 */       proc.execute();
/* 49 */     } catch (Exception e) {
/* 50 */       e.printStackTrace();
/* 51 */       throw new AppException("寰呴亣缁撶畻鍥為€€澶辫触锛?);
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void transfer(BenefitPayBalanceDTO dto) throws AppException {
/* 63 */     Connection conn = HBUtil.getHBSession().connection();
/*    */     
/*    */     try {
/* 66 */       CallableStatement proc = conn.prepareCall("{ call SBP_BENEFITPAYBALA.P_MedRetire_Account(?,?) }");
/* 67 */       proc.setLong(1, dto.getAae002().longValue());
/* 68 */       proc.setString(2, SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 69 */       proc.execute();
/* 70 */     } catch (Exception e) {
/* 71 */       e.printStackTrace();
/* 72 */       throw new AppException("鍖讳繚閫€浼戜汉鍛樺垝甯愬け璐ワ紒");
/*    */     } 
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
/*    */   
/*    */   public Object save() throws AppException {
/* 93 */     return null;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\oldage\bs\BenefitPayBalanceBS2.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
