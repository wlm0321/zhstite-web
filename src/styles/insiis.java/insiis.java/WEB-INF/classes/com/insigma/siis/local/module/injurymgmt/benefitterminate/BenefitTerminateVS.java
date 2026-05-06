/*     */ package WEB.com.insigma.siis.local.module.injurymgmt.benefitterminate;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BankAccountInfoBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BankAccountInfoDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitChangeDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitEventBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitItemDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.injury.bs.BenefitConfirmDTO;
/*     */ import com.insigma.siis.local.business.injury.bs.BenefitPauseDTO;
/*     */ import com.insigma.siis.local.business.injury.bs.BenefitTerminateBS;
/*     */ import com.insigma.siis.local.business.injury.bs.CalculateBenefitDTO;
/*     */ import com.insigma.siis.local.business.injury.bs.CompanyInfoDTO;
/*     */ import com.insigma.siis.local.business.injury.bs.InjuryRegEventBS;
/*     */ import com.insigma.siis.local.module.injurymgmt.benefitterminate.BenefitTerminateFormDTO;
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
/*     */ public class BenefitTerminateVS
/*     */   extends VSSupport
/*     */ {
/*     */   public BenefitPauseDTO loadBasicMessage(Long aac001) throws AppException {
/*  42 */     BenefitTerminateBS benefitTerminateBS = new BenefitTerminateBS();
/*  43 */     BenefitPauseDTO dto = benefitTerminateBS.loadBasicMessage(aac001);
/*     */     
/*  45 */     CompanyInfoDTO companyInfoDTO = new CompanyInfoDTO();
/*  46 */     companyInfoDTO.setAaz001(dto.getAaz001());
/*     */     
/*  48 */     InjuryRegEventBS injuryRegEventBS = new InjuryRegEventBS();
/*  49 */     companyInfoDTO = injuryRegEventBS.findCompanyCode(companyInfoDTO);
/*     */     
/*  51 */     dto.setAab001(companyInfoDTO.getAab001());
/*  52 */     dto.setAab004(companyInfoDTO.getAab004());
/*     */     
/*  54 */     return dto;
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
/*     */   public BenefitConfirmDTO calculateBenefit(String eac060, String eac061) throws AppException {
/*  75 */     CalculateBenefitDTO calculateBenefitDTO = new CalculateBenefitDTO();
/*  76 */     calculateBenefitDTO.setEac060(eac060);
/*  77 */     calculateBenefitDTO.setEac061(eac061);
/*  78 */     BenefitTerminateBS benefitTerminateBS = new BenefitTerminateBS();
/*  79 */     return benefitTerminateBS.calculateBenefit(calculateBenefitDTO);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BankAccountInfoDTO getBankAccountInfo(Long aaz001) throws AppException {
/*  89 */     return BankAccountInfoBS.getBankAccountInfo(aaz001, "230");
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
/*     */   public void save(BenefitTerminateFormDTO benefitTerminateFormDTO) throws AppException {
/* 102 */     Long aaz002 = BusinessLogBS.initializeBusLog("L10007", "2");
/*     */     
/* 104 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD7");
/*     */ 
/*     */     
/* 107 */     SysCal syscal = new SysCal();
/*     */     
/* 109 */     BenefitChangeDTO benefitChangeDTO = new BenefitChangeDTO();
/* 110 */     BeanUtil.propertyCopy(benefitTerminateFormDTO, benefitChangeDTO);
/*     */     
/* 112 */     benefitChangeDTO.setAaz308(aaz308);
/* 113 */     benefitChangeDTO.setAaz002(aaz002);
/* 114 */     benefitChangeDTO.setAae002(syscal.getPjym());
/* 115 */     benefitChangeDTO.setEae003("30");
/* 116 */     benefitChangeDTO.setEac059("3003");
/*     */     
/* 118 */     BenefitTerminateBS benefitTerminateBS = new BenefitTerminateBS();
/* 119 */     benefitTerminateBS.setBenefitChangeDTO(benefitChangeDTO);
/*     */     
/* 121 */     benefitTerminateBS.save();
/*     */ 
/*     */ 
/*     */     
/* 125 */     if (benefitChangeDTO.getAlc060().equals("300302")) {
/*     */       
/* 127 */       long one_benefit_aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "LC05").longValue();
/*     */       
/* 129 */       List<OnceBenefitItemDTO> onceBenefitList = new ArrayList<OnceBenefitItemDTO>();
/* 130 */       OnceBenefitItemDTO onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 131 */       onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 132 */       onceBenefitItemDTO.setAaa036("300102");
/* 133 */       onceBenefitItemDTO.setAae019(benefitChangeDTO.getAic250());
/* 134 */       onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 135 */       onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 136 */       onceBenefitItemDTO.setEac062(new Long(6L));
/* 137 */       onceBenefitItemDTO.setEac063(benefitChangeDTO.getEac046());
/* 138 */       onceBenefitList.add(onceBenefitItemDTO);
/* 139 */       OnceBenefitEventBS onceBenefitEventBS = new OnceBenefitEventBS();
/* 140 */       onceBenefitEventBS.setItems(onceBenefitList);
/*     */       
/* 142 */       OnceBenefitDTO onceBenefitDTO = new OnceBenefitDTO();
/* 143 */       BeanUtil.propertyCopy(benefitChangeDTO, onceBenefitDTO);
/* 144 */       onceBenefitDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 145 */       onceBenefitDTO.setEae003("30");
/* 146 */       onceBenefitEventBS.setOnceBenefitDTO(onceBenefitDTO);
/* 147 */       onceBenefitEventBS.save();
/*     */     } 
/* 149 */     AuditManager.addAudit(aaz002);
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
/*     */   public void audit(Long aaz002) throws AppException {
/* 162 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 174 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\injurymgmt\benefitterminate\BenefitTerminateVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
