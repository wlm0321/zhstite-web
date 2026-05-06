/*    */ package WEB.com.insigma.siis.local.business.civilmgmt.benefitpaybalance;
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
/*    */ 
/*    */ public class BenefitPayBalanceBS
/*    */   extends BSSupport
/*    */   implements IEvent
/*    */ {
/*    */   public void payBalance(Long aae002, String aab301) throws AppException {
/* 22 */     Connection conn = HBUtil.getHBSession().connection();
/*    */     try {
/* 24 */       CallableStatement proc = conn.prepareCall("{ call SBP_Mz.P_PayBalance_Main(?,?) }");
/* 25 */       proc.setLong(1, aae002.longValue());
/* 26 */       proc.setString(2, aab301);
/* 27 */       proc.execute();
/* 28 */     } catch (Exception e) {
/* 29 */       e.printStackTrace();
/* 30 */       throw new AppException("寰呴亣鏀粯缁撶畻澶辫触锛?);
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
/* 42 */     Connection conn = HBUtil.getHBSession().connection();
/*    */ 
/*    */ 
/*    */     
/*    */     try {
/* 47 */       CallableStatement proc = conn.prepareCall("{ call SBP_Mz.P_PayBalance_Rollback_Main(?) }");
/* 48 */       proc.setLong(1, dto.getEaz035().longValue());
/* 49 */       proc.execute();
/* 50 */     } catch (Exception e) {
/* 51 */       e.printStackTrace();
/* 52 */       throw new AppException("寰呴亣缁撶畻鍥為€€澶辫触锛?);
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
/* 64 */     Connection conn = HBUtil.getHBSession().connection();
/*    */     
/*    */     try {
/* 67 */       CallableStatement proc = conn.prepareCall("{ call SBP_BENEFITPAYBALA.P_MedRetire_Account(?,?) }");
/* 68 */       proc.setLong(1, dto.getAae002().longValue());
/* 69 */       proc.setString(2, SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 70 */       proc.execute();
/* 71 */     } catch (Exception e) {
/* 72 */       e.printStackTrace();
/* 73 */       throw new AppException("鍖讳繚閫€浼戜汉鍛樺垝甯愬け璐ワ紒");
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
/* 94 */     return null;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\civilmgmt\benefitpaybalance\BenefitPayBalanceBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
