/*    */ package WEB.com.insigma.siis.local.business.unemployment.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.unemployment.bs.BenefitBatchAdjustDTO;
/*    */ import com.insigma.siis.local.business.unemployment.entity.Jca5;
/*    */ import java.sql.CallableStatement;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class BenefitBatchAdjustEventBS
/*    */   extends BSSupport
/*    */ {
/*    */   private BenefitBatchAdjustDTO benefitBatchAdjustDTO;
/*    */   
/*    */   public Object save() throws AppException {
/* 22 */     Jca5 jca5 = new Jca5();
/* 23 */     BeanUtil.propertyCopy(this.benefitBatchAdjustDTO, jca5);
/* 24 */     HBUtil.getHBSession().save(jca5);
/* 25 */     HBUtil.getHBSession().flush();
/*    */     
/*    */     try {
/* 28 */       CallableStatement proc = HBUtil.getHBSession().connection().prepareCall(
/* 29 */           "{call SBP_BENEFITPAY.P_UnemployBenefitAdj(?)}");
/* 30 */       proc.setLong(1, this.benefitBatchAdjustDTO.getAaz308().longValue());
/* 31 */       proc.execute();
/* 32 */       proc.close();
/* 33 */     } catch (Exception e) {
/* 34 */       throw new AppException("璋冪敤瀛樺偍杩囩▼寮傚父", e);
/*    */     } 
/* 36 */     return null;
/*    */   }
/*    */   
/*    */   public BenefitBatchAdjustDTO getBenefitBatchAdjustDTO() {
/* 40 */     return this.benefitBatchAdjustDTO;
/*    */   }
/*    */   
/*    */   public void setBenefitBatchAdjustDTO(BenefitBatchAdjustDTO benefitBatchAdjustDTO) {
/* 44 */     this.benefitBatchAdjustDTO = benefitBatchAdjustDTO;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\busines\\unemployment\bs\BenefitBatchAdjustEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
