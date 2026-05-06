/*    */ package WEB.com.insigma.siis.local.business.suburbiamgmt.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.suburbiamgmt.bs.BenefitPayBalanceDTO;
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
/*    */ 
/*    */ public class BenefitPayBalanceBS
/*    */   extends BSSupport
/*    */   implements IEvent
/*    */ {
/*    */   public void payBalance(BenefitPayBalanceDTO dto) throws AppException {
/* 23 */     Connection conn = HBUtil.getHBSession().connection();
/*    */ 
/*    */     
/*    */     try {
/* 27 */       CallableStatement proc = conn.prepareCall("{ call SBP_BENEFITPAYBALA.P_PayBalance_Main_Jb(?) }");
/* 28 */       System.out.println("灞呬繚缁撶畻寮€濮嬶紒");
/* 29 */       proc.setLong(1, dto.getAae002().longValue());
/* 30 */       proc.execute();
/* 31 */     } catch (Exception e) {
/* 32 */       e.printStackTrace();
/* 33 */       throw new AppException("寰呴亣鏀粯缁撶畻澶辫触锛?);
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
/* 45 */     Connection conn = HBUtil.getHBSession().connection();
/*    */ 
/*    */ 
/*    */     
/*    */     try {
/* 50 */       CallableStatement proc = conn.prepareCall("{ call SBP_BENEFITPAYBALA.P_PayBalance_Rollback_Main_Jb(?) }");
/* 51 */       proc.setLong(1, dto.getEaz035().longValue());
/* 52 */       proc.execute();
/* 53 */     } catch (Exception e) {
/* 54 */       e.printStackTrace();
/* 55 */       throw new AppException("寰呴亣缁撶畻鍥為€€澶辫触锛?);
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
/* 67 */     Connection conn = HBUtil.getHBSession().connection();
/*    */     
/*    */     try {
/* 70 */       CallableStatement proc = conn.prepareCall("{ call SBP_BENEFITPAYBALA.P_MedRetire_Account(?,?) }");
/* 71 */       proc.setLong(1, dto.getAae002().longValue());
/* 72 */       proc.setString(2, SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 73 */       proc.execute();
/* 74 */     } catch (Exception e) {
/* 75 */       e.printStackTrace();
/* 76 */       throw new AppException("鍖讳繚閫€浼戜汉鍛樺垝甯愬け璐ワ紒");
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
/* 97 */     return null;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\suburbiamgmt\bs\BenefitPayBalanceBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
