/*     */ package WEB.com.insigma.siis.local.business.benefitpay.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitChangeDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Acd7;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ic30;
/*     */ import com.insigma.siis.local.business.common.bs.YearPolicyParaBS;
/*     */ import com.insigma.siis.local.business.injury.bs.BenefitConfirmDTO;
/*     */ import com.insigma.siis.local.business.injury.bs.CalculateBenefitDTO;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class IndividualRolloutEventBS
/*     */   implements IEvent
/*     */ {
/*     */   BenefitChangeDTO benefitChangeDTO;
/*     */   
/*     */   public BenefitConfirmDTO calculateBenefit(CalculateBenefitDTO calculateBenefitDTO) throws AppException {
/*  44 */     BenefitConfirmDTO benefitConfirmDTO = new BenefitConfirmDTO();
/*     */     
/*  46 */     benefitConfirmDTO.setEac046(Double.valueOf("0.00"));
/*     */     
/*  48 */     YearPolicyParaBS yearPolicyParaBS = new YearPolicyParaBS();
/*     */     
/*  50 */     Double localavg = null;
/*     */     
/*  52 */     OnceBenefitItemDTO onceBenefitItemDTO = new OnceBenefitItemDTO();
/*     */     
/*  54 */     localavg = Double.valueOf(yearPolicyParaBS.getYearPolicyPara("01", Long.valueOf(calculateBenefitDTO.getEac061())));
/*  55 */     benefitConfirmDTO.setLocalavg(localavg);
/*  56 */     if (calculateBenefitDTO.getEac060().equals("300302")) {
/*  57 */       onceBenefitItemDTO.setAaa036("300102");
/*     */ 
/*     */       
/*  60 */       onceBenefitItemDTO.setAae019(Double.valueOf(Arith.round(Arith.div(localavg.doubleValue(), 2.0D), 2)));
/*  61 */       benefitConfirmDTO.setEac046(onceBenefitItemDTO.getAae019());
/*     */     } 
/*     */     
/*  64 */     benefitConfirmDTO.setEic015(Double.valueOf("0.00"));
/*     */     
/*  66 */     return benefitConfirmDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/*  75 */     HBSession sess = HBUtil.getHBSession();
/*  76 */     Ic30 ic30 = new Ic30();
/*  77 */     BeanUtil.propertyCopy(this.benefitChangeDTO, ic30);
/*  78 */     sess.save(ic30);
/*     */     
/*  80 */     Acd7 acd7 = new Acd7();
/*  81 */     BeanUtil.propertyCopy(this.benefitChangeDTO, acd7);
/*  82 */     sess.save(acd7);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 130 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/* 140 */     HBSession sess = HBUtil.getHBSession();
/* 141 */     Ic30 ic30 = (Ic30)sess.createQuery("from  Ic30 where aaz308 = " + aaz308).uniqueResult();
/* 142 */     this.benefitChangeDTO = new BenefitChangeDTO();
/* 143 */     this.benefitChangeDTO.setAaz001(ic30.getAaz001());
/* 144 */     this.benefitChangeDTO.setAac001(ic30.getAac001());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {
/* 154 */     HBSession sess = HBUtil.getHBSession();
/* 155 */     Ac60 ac60 = (Ac60)sess.createQuery("from  Ac60 where aae116 = '0' and aac001=" + this.benefitChangeDTO.getAac001() + " and aaz001=" + this.benefitChangeDTO.getAaz001()).uniqueResult();
/* 156 */     if (ac60 != null) {
/* 157 */       ac60.setAae116("1");
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BenefitChangeDTO getBenefitChangeDTO() {
/* 185 */     return this.benefitChangeDTO;
/*     */   }
/*     */   
/*     */   public void setBenefitChangeDTO(BenefitChangeDTO benefitChangeDTO) {
/* 189 */     this.benefitChangeDTO = benefitChangeDTO;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\benefitpay\bs\IndividualRolloutEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
