/*     */ package WEB.com.insigma.siis.local.module.ruralmgmt.benefitoncepay;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.print.PrintManager;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitChangeDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitPayBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitEventBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitItemDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.ruralmgmt.bs.BenefitConfirmDTO;
/*     */ import com.insigma.siis.local.business.ruralmgmt.bs.BenefitOncePayBS;
/*     */ import com.insigma.siis.local.business.ruralmgmt.bs.BenefitOncePayDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.BenefitChangedDTO;
/*     */ import com.insigma.siis.local.module.ruralmgmt.benefitoncepay.RuralBenefitOncePayFormDTO;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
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
/*     */ public class BenefitOncePayVS
/*     */   extends VSSupport
/*     */ {
/*     */   public BenefitChangedDTO basicVerify(Long aac001, Long aac006, String aac004) throws AppException {
/*  43 */     BenefitChangedDTO dto = new BenefitChangedDTO();
/*  44 */     BenefitOncePayBS benefitOncePayBS = new BenefitOncePayBS();
/*  45 */     dto = benefitOncePayBS.loadBasicMessage(aac001);
/*     */     
/*  47 */     return dto;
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
/*     */   public BenefitConfirmDTO calculateBenefit(Long aac001, String aic162) throws AppException {
/*  62 */     BenefitConfirmDTO benefitConfirmDTO = new BenefitConfirmDTO();
/*  63 */     benefitConfirmDTO.setAac001(aac001);
/*  64 */     BenefitOncePayBS benefitOncePayBS = new BenefitOncePayBS();
/*  65 */     return benefitOncePayBS.calculateBenefit(benefitConfirmDTO);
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
/*     */   public void save(RuralBenefitOncePayFormDTO benefitOncePayFormDTO) throws AppException {
/*  80 */     Long aaz002 = BusinessLogBS.initializeBusLog("T30013", "2");
/*     */     
/*  82 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ICT2");
/*     */ 
/*     */     
/*  85 */     SysCal syscal = new SysCal();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  93 */     BenefitOncePayDTO benefitOncePayDTO = new BenefitOncePayDTO();
/*  94 */     BeanUtil.propertyCopy(benefitOncePayFormDTO, benefitOncePayDTO);
/*  95 */     benefitOncePayDTO.setAaz308(aaz308);
/*  96 */     benefitOncePayDTO.setAaz002(aaz002);
/*  97 */     benefitOncePayDTO.setAae002(syscal.getPyym());
/*     */ 
/*     */     
/* 100 */     benefitOncePayDTO.setEac059("9003");
/* 101 */     BenefitOncePayBS benefitOncePayBS = new BenefitOncePayBS();
/* 102 */     benefitOncePayBS.setBenefitOncePayDTO(benefitOncePayDTO);
/* 103 */     BenefitChangeDTO benefitChangeDTO = new BenefitChangeDTO();
/* 104 */     CopyIgnoreProperty.copy(benefitOncePayDTO, benefitChangeDTO);
/* 105 */     benefitChangeDTO.setEae003("14");
/* 106 */     benefitOncePayBS.setBenefitChangeDTO(benefitChangeDTO);
/*     */ 
/*     */     
/* 109 */     benefitOncePayBS.save();
/*     */ 
/*     */     
/* 112 */     long one_benefit_aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD1").longValue();
/*     */     
/* 114 */     List<OnceBenefitItemDTO> onceBenefitList = new ArrayList<OnceBenefitItemDTO>();
/*     */     
/* 116 */     if (benefitOncePayFormDTO.getEac046().doubleValue() != 0.0D) {
/* 117 */       OnceBenefitItemDTO onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 118 */       onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 119 */       onceBenefitItemDTO.setAaa036("140002");
/* 120 */       BenefitItemDTO benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 121 */       onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 122 */       onceBenefitItemDTO.setAae019(benefitOncePayFormDTO.getEac046());
/* 123 */       onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 124 */       onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 125 */       onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 126 */       onceBenefitItemDTO.setEac063(benefitOncePayFormDTO.getEac046());
/* 127 */       onceBenefitList.add(onceBenefitItemDTO);
/*     */     } 
/*     */     
/* 130 */     OnceBenefitEventBS onceBenefitEventBS = new OnceBenefitEventBS();
/* 131 */     onceBenefitEventBS.setItems(onceBenefitList);
/*     */     
/* 133 */     OnceBenefitDTO onceBenefitDTO = new OnceBenefitDTO();
/* 134 */     BeanUtil.propertyCopy(benefitOncePayDTO, onceBenefitDTO);
/* 135 */     onceBenefitDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 136 */     onceBenefitDTO.setEae003("14");
/* 137 */     onceBenefitEventBS.setOnceBenefitDTO(onceBenefitDTO);
/* 138 */     onceBenefitEventBS.save();
/* 139 */     PrintManager.addBillPrint("JX02010098", "", "aaz002 " + aaz002, true, 1);
/* 140 */     AuditManager.addAudit(aaz002);
/*     */   }
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 145 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 162 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public OnceBenefitDTO takeBindingBankCard(Long aac001) throws AppException {
/* 173 */     BenefitOncePayBS bs = new BenefitOncePayBS();
/* 174 */     return bs.takeBindingBankCard(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public OnceBenefitDTO getReciAcc(String aae136) {
/* 184 */     return (new BenefitOncePayBS()).getReciAcc(aae136);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\ruralmgmt\benefitoncepay\BenefitOncePayVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
