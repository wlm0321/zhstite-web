/*     */ package WEB.com.insigma.siis.local.module.ruralmgmt.quitinsurance;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.odin.framework.util.DateUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelInsuranceBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelInsuranceDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitPayBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitEventBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitItemDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.ruralmgmt.bs.BenefitConfirmDTO;
/*     */ import com.insigma.siis.local.business.ruralmgmt.bs.BenefitOncePayDTO;
/*     */ import com.insigma.siis.local.business.ruralmgmt.bs.QuitInsuranceBS;
/*     */ import com.insigma.siis.local.module.ruralmgmt.quitinsurance.QuitInsuranceFormDTO;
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
/*     */ public class QuitInsuranceVS
/*     */   extends VSSupport
/*     */ {
/*     */   public BenefitConfirmDTO basicVerify(Long aac001) throws AppException {
/*  43 */     PersonnelInsuranceDTO personelDto = (new PersonnelInsuranceBS())
/*  44 */       .getPersonnelInsuranceOne(aac001.longValue(), "14");
/*     */ 
/*     */     
/*  47 */     BenefitConfirmDTO dto = new BenefitConfirmDTO();
/*  48 */     dto.setAae042(new Long(DateUtil.getYM(HBUtil.getSysdate()).intValue()));
/*     */ 
/*     */     
/*  51 */     dto.setAaz159(personelDto.getAaz159());
/*     */     
/*  53 */     return dto;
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
/*     */   public BenefitConfirmDTO calculateBenefit(Long aac001, Long aae042) throws AppException {
/*  68 */     BenefitConfirmDTO benefitConfirmDTO = new BenefitConfirmDTO();
/*  69 */     benefitConfirmDTO.setAac001(aac001);
/*  70 */     benefitConfirmDTO.setAae042(aae042);
/*     */     
/*  72 */     QuitInsuranceBS quitInsuranceBS = new QuitInsuranceBS();
/*  73 */     return quitInsuranceBS.calculateBenefit(benefitConfirmDTO);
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
/*     */   public void save(QuitInsuranceFormDTO quitInsuranceFormDTO) throws AppException {
/*  87 */     Long aaz002 = BusinessLogBS.initializeBusLog("T30003", "2");
/*     */     
/*  89 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ICN1");
/*     */ 
/*     */     
/*  92 */     SysCal syscal = new SysCal();
/*     */ 
/*     */     
/*  95 */     PersonnelInsuranceDTO personelDto = (new PersonnelInsuranceBS())
/*  96 */       .getPersonnelInsuranceOne(quitInsuranceFormDTO.getAac001().longValue(), "14");
/*     */ 
/*     */     
/*  99 */     BenefitOncePayDTO benefitOncePayDTO = new BenefitOncePayDTO();
/* 100 */     BeanUtil.propertyCopy(quitInsuranceFormDTO, benefitOncePayDTO);
/* 101 */     benefitOncePayDTO.setAaz308(aaz308);
/* 102 */     benefitOncePayDTO.setAaz002(aaz002);
/* 103 */     benefitOncePayDTO.setAae002(syscal.getPjym());
/* 104 */     benefitOncePayDTO.setAaz001(personelDto.getAaz001());
/* 105 */     benefitOncePayDTO.setAaz159(personelDto.getAaz159());
/*     */     
/* 107 */     QuitInsuranceBS quitInsuranceBS = new QuitInsuranceBS();
/* 108 */     quitInsuranceBS.setBenefitOncePayDTO(benefitOncePayDTO);
/*     */ 
/*     */     
/* 111 */     quitInsuranceBS.save();
/*     */ 
/*     */     
/* 114 */     long one_benefit_aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD1").longValue();
/*     */     
/* 116 */     List<OnceBenefitItemDTO> onceBenefitList = new ArrayList<OnceBenefitItemDTO>();
/*     */     
/* 118 */     if (quitInsuranceFormDTO.getEac046().doubleValue() != 0.0D) {
/* 119 */       OnceBenefitItemDTO onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 120 */       onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 121 */       onceBenefitItemDTO.setAaa036("140002");
/* 122 */       BenefitItemDTO benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 123 */       onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 124 */       onceBenefitItemDTO.setAae019(quitInsuranceFormDTO.getEac046());
/* 125 */       onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 126 */       onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 127 */       onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 128 */       onceBenefitItemDTO.setEac063(quitInsuranceFormDTO.getEac046());
/* 129 */       onceBenefitList.add(onceBenefitItemDTO);
/*     */     } 
/*     */     
/* 132 */     OnceBenefitEventBS onceBenefitEventBS = new OnceBenefitEventBS();
/* 133 */     onceBenefitEventBS.setItems(onceBenefitList);
/*     */     
/* 135 */     OnceBenefitDTO onceBenefitDTO = new OnceBenefitDTO();
/* 136 */     BeanUtil.propertyCopy(benefitOncePayDTO, onceBenefitDTO);
/* 137 */     onceBenefitDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 138 */     onceBenefitDTO.setEae003("14");
/* 139 */     onceBenefitEventBS.setOnceBenefitDTO(onceBenefitDTO);
/* 140 */     onceBenefitEventBS.save();
/*     */     
/* 142 */     AuditManager.addAudit(aaz002);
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
/*     */   public void audit(Long aaz002) throws AppException {
/* 156 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 173 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\ruralmgmt\quitinsurance\QuitInsuranceVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
