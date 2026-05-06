/*    */ package WEB.com.insigma.siis.local.business.cooperativemedicalcare.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.module.cooperativemedicalcare.relativeNursingClac.RelativeNursingClacDTO;
/*    */ import java.sql.CallableStatement;
/*    */ import java.sql.Connection;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class RelativeNursingClacBS
/*    */   extends BSSupport
/*    */ {
/*    */   public void payBalance(RelativeNursingClacDTO dto) throws AppException {
/* 19 */     Connection conn = HBUtil.getHBSession().connection();
/*    */     
/*    */     try {
/* 22 */       CallableStatement proc = conn.prepareCall("{ call SBP_BENEFITPAYBALA_27.P_PayBalance_27_Main(?) }");
/* 23 */       proc.setLong(1, dto.getAae002().longValue());
/* 24 */       proc.execute();
/* 25 */     } catch (Exception e) {
/* 26 */       e.printStackTrace();
/* 27 */       throw new AppException("寰呴亣鏀粯缁撶畻澶辫触锛?);
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void rollback(RelativeNursingClacDTO dto) throws AppException {
/* 37 */     Connection conn = HBUtil.getHBSession().connection();
/*    */ 
/*    */ 
/*    */     
/*    */     try {
/* 42 */       CallableStatement proc = conn.prepareCall("{ call SBP_BENEFITPAYBALA_27.P_PayBalance_Rollback_Main(?) }");
/* 43 */       proc.setLong(1, dto.getEaz035().longValue());
/* 44 */       proc.execute();
/* 45 */     } catch (Exception e) {
/* 46 */       e.printStackTrace();
/* 47 */       throw new AppException("寰呴亣缁撶畻鍥為€€澶辫触锛?);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\cooperativemedicalcare\bs\RelativeNursingClacBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
