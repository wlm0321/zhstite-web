/*    */ package WEB.com.insigma.siis.local.business.ruralmgmt.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.benefitpay.entity.Ac72;
/*    */ import com.insigma.siis.local.business.benefitpay.entity.Ac73;
/*    */ import com.insigma.siis.local.business.benefitpay.entity.Ac73Id;
/*    */ import com.insigma.siis.local.business.ruralmgmt.bs.BenefitConfirmDTO;
/*    */ import com.insigma.siis.local.business.ruralmgmt.bs.BenefitOncePayDTO;
/*    */ import com.insigma.siis.local.common.IEvent;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class QuitInsuranceBS
/*    */   extends BSSupport
/*    */   implements IEvent
/*    */ {
/*    */   private BenefitOncePayDTO benefitOncePayDTO;
/*    */   
/*    */   public BenefitOncePayDTO getBenefitOncePayDTO() {
/* 24 */     return this.benefitOncePayDTO;
/*    */   }
/*    */   
/*    */   public void setBenefitOncePayDTO(BenefitOncePayDTO benefitOncePayDTO) {
/* 28 */     this.benefitOncePayDTO = benefitOncePayDTO;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public BenefitConfirmDTO calculateBenefit(BenefitConfirmDTO benefitConfirmDTO) throws AppException {
/* 45 */     return benefitConfirmDTO;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Object save() throws AppException {
/* 56 */     HBSession sess = HBUtil.getHBSession();
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 64 */     Ac72 ac72 = new Ac72();
/* 65 */     BeanUtil.propertyCopy(this.benefitOncePayDTO, ac72);
/* 66 */     sess.save(ac72);
/*    */     
/* 68 */     Ac73Id id = null;
/* 69 */     Ac73 ac73 = null;
/*    */ 
/*    */     
/* 72 */     if (this.benefitOncePayDTO.getEac046().doubleValue() != 0.0D) {
/* 73 */       id = new Ac73Id();
/* 74 */       id.setAaz308(this.benefitOncePayDTO.getAaz308());
/* 75 */       id.setAaa036("140002");
/* 76 */       ac73 = new Ac73();
/* 77 */       ac73.setId(id);
/* 78 */       ac73.setAae019(this.benefitOncePayDTO.getEac046());
/* 79 */       sess.save(ac73);
/*    */     } 
/*    */     
/* 82 */     return null;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void load(Long aaz308) throws AppException {
/* 92 */     HBSession sess = HBUtil.getHBSession();
/*    */     
/* 94 */     Ac72 ac72 = (Ac72)sess.load(Ac72.class, aaz308);
/* 95 */     this.benefitOncePayDTO = new BenefitOncePayDTO();
/*    */     
/* 97 */     BeanUtil.propertyCopy(ac72, this.benefitOncePayDTO);
/*    */   }
/*    */   
/*    */   public void audit() throws AppException {}
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\ruralmgmt\bs\QuitInsuranceBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
