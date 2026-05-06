/*    */ package WEB.com.insigma.siis.local.business.unemployment.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import java.sql.CallableStatement;
/*    */ import java.sql.Connection;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class BenefitPaymentBS
/*    */   extends BSSupport
/*    */ {
/*    */   public void dochanges(Long aae002) throws AppException {
/* 17 */     Connection conn = HBUtil.getHBSession().connection();
/*    */     try {
/* 19 */       CallableStatement proc = conn.prepareCall("{ call SBP_BENEFITPAYBALA.P_UnemploymentJcb1(?) }");
/* 20 */       proc.setLong(1, aae002.longValue());
/* 21 */       proc.execute();
/* 22 */     } catch (Exception e) {
/* 23 */       e.printStackTrace();
/* 24 */       throw new AppException("搴斿彂鍚嶅唽鐢熸垚澶辫触锛?);
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void payBalance(Long aae002) throws AppException {
/* 35 */     Connection conn = HBUtil.getHBSession().connection();
/*    */     
/*    */     try {
/* 38 */       CallableStatement proc = conn.prepareCall("{ call SBP_BENEFITPAYBALA.P_PayUnemployment(?) }");
/* 39 */       proc.setLong(1, aae002.longValue());
/* 40 */       proc.execute();
/* 41 */     } catch (Exception e) {
/* 42 */       e.printStackTrace();
/* 43 */       throw new AppException("寰呴亣鏀粯缁撶畻澶辫触锛?);
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void rollback(Long aae002) throws AppException {
/* 54 */     Connection conn = HBUtil.getHBSession().connection();
/*    */     
/*    */     try {
/* 57 */       CallableStatement proc = conn.prepareCall("{ call SBP_BENEFITPAYBALA.P_PayUnemployment_Rollback(?) }");
/* 58 */       proc.setLong(1, aae002.longValue());
/* 59 */       proc.execute();
/* 60 */     } catch (Exception e) {
/* 61 */       e.printStackTrace();
/* 62 */       throw new AppException("寰呴亣缁撶畻鍥為€€澶辫触锛?);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\busines\\unemployment\bs\BenefitPaymentBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
