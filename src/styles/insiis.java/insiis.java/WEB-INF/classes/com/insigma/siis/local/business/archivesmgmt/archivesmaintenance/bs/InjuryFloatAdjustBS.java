/*    */ package WEB.com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.module.oldagemgmt.oldagemedadjust.OldageMedAdjustDTO;
/*    */ import java.sql.CallableStatement;
/*    */ import java.sql.Connection;
/*    */ 
/*    */ public class InjuryFloatAdjustBS
/*    */ {
/*    */   private OldageMedAdjustDTO injuryAdjustDto;
/*    */   
/*    */   public OldageMedAdjustDTO getInjuryAdjustDto() {
/* 15 */     return this.injuryAdjustDto;
/*    */   }
/*    */   
/*    */   public void setInjuryAdjustDto(OldageMedAdjustDTO injuryAdjustDto) {
/* 19 */     this.injuryAdjustDto = injuryAdjustDto;
/*    */   }
/*    */   
/*    */   public void save() throws AppException {
/* 23 */     HBSession session = HBUtil.getHBSession();
/* 24 */     Connection conn = HBUtil.getHBSession().connection();
/*    */     try {
/* 26 */       session.flush();
/* 27 */       CallableStatement proc = conn.prepareCall("{ call SBP_FUNDCOLLECT.P_BatGenInjuryFloatRate(?,?) }");
/* 28 */       proc.setLong(1, this.injuryAdjustDto.getAae001().longValue());
/* 29 */       proc.setDouble(2, this.injuryAdjustDto.getNotFloatStandard().doubleValue());
/* 30 */       proc.execute();
/* 31 */     } catch (Exception e) {
/* 32 */       if (e instanceof AppException) {
/* 33 */         throw (AppException)e;
/*    */       }
/* 35 */       throw new AppException("璋冪敤瀛樺偍杩囩▼澶辫触", e);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\archivesmaintenance\bs\InjuryFloatAdjustBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
