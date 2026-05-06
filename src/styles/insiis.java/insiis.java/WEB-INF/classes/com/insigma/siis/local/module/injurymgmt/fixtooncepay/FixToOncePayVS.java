/*     */ package WEB.com.insigma.siis.local.module.injurymgmt.fixtooncepay;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.print.PrintManager;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.odin.framework.util.DateUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BankAccountInfoBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BankAccountInfoDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitChangeDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitEventBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitItemDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.common.bs.YearPolicyParaBS;
/*     */ import com.insigma.siis.local.business.injury.bs.AverageSalaryDTO;
/*     */ import com.insigma.siis.local.business.injury.bs.BenefitTerminateBS;
/*     */ import com.insigma.siis.local.business.injury.bs.CompanyInfoDTO;
/*     */ import com.insigma.siis.local.business.injury.bs.FixToOncePayBS;
/*     */ import com.insigma.siis.local.business.injury.bs.FixToOncePayDTO;
/*     */ import com.insigma.siis.local.business.injury.bs.FixToOncePayItemsDTO;
/*     */ import com.insigma.siis.local.business.injury.bs.FixToOncePaySaveDTO;
/*     */ import com.insigma.siis.local.business.injury.bs.InjuryRegEventBS;
/*     */ import com.insigma.siis.local.module.injurymgmt.fixtooncepay.FixToOncePayFormDTO;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class FixToOncePayVS
/*     */   extends VSSupport
/*     */ {
/*     */   public BankAccountInfoDTO getBankAccountInfo(Long aaz001) throws AppException {
/*  40 */     return BankAccountInfoBS.getBankAccountInfo(aaz001, "230");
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
/*     */   public FixToOncePayDTO loadBasicMessage(Long aac001) throws AppException {
/*  54 */     FixToOncePayBS fixToOncePayBS = new FixToOncePayBS();
/*  55 */     FixToOncePayDTO dto = fixToOncePayBS.loadBasicMessage(aac001);
/*     */     
/*  57 */     CompanyInfoDTO companyInfoDTO = new CompanyInfoDTO();
/*  58 */     companyInfoDTO.setAaz001(dto.getAaz001());
/*     */     
/*  60 */     InjuryRegEventBS injuryRegEventBS = new InjuryRegEventBS();
/*  61 */     companyInfoDTO = injuryRegEventBS.findCompanyCode(companyInfoDTO);
/*     */     
/*  63 */     dto.setEab001(companyInfoDTO.getAab001());
/*  64 */     dto.setAae044(companyInfoDTO.getAab004());
/*     */     
/*  66 */     return dto;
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
/*     */   public AverageSalaryDTO selectLocalavg(String alc020) throws Exception {
/*  80 */     AverageSalaryDTO averageSalaryDTO = new AverageSalaryDTO();
/*     */     
/*  82 */     Double localavg = null;
/*     */     
/*  84 */     YearPolicyParaBS yearPolicyParaBS = new YearPolicyParaBS();
/*  85 */     String alc020s = alc020.replaceAll("-", "").substring(0, 6);
/*     */     
/*  87 */     localavg = Double.valueOf(yearPolicyParaBS.getYearPolicyPara("01", Long.valueOf(alc020s)));
/*  88 */     averageSalaryDTO.setEac001s(localavg);
/*  89 */     return averageSalaryDTO;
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
/*     */   public Long save(FixToOncePayFormDTO fixToOncePayFormDTO) throws AppException {
/* 102 */     Long aaz002 = BusinessLogBS.initializeBusLog("L10009", "2");
/*     */     
/* 104 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "LCA2");
/*     */ 
/*     */     
/* 107 */     SysCal syscal = new SysCal();
/* 108 */     int date = DateUtil.addMonths(syscal.getPjym().intValue(), 1);
/*     */     
/* 110 */     FixToOncePaySaveDTO fixToOncePaySaveDTO = new FixToOncePaySaveDTO();
/* 111 */     BeanUtil.propertyCopy(fixToOncePayFormDTO, fixToOncePaySaveDTO);
/* 112 */     fixToOncePaySaveDTO.setAaz308(aaz308);
/* 113 */     fixToOncePaySaveDTO.setAaz002(aaz002);
/* 114 */     fixToOncePaySaveDTO.setAae002(syscal.getPjym());
/*     */     
/* 116 */     FixToOncePayBS fixToOncePayBS = new FixToOncePayBS();
/* 117 */     fixToOncePayBS.setFixToOncePaySaveDTO(fixToOncePaySaveDTO);
/*     */     
/* 119 */     List<FixToOncePayItemsDTO> items = new ArrayList<FixToOncePayItemsDTO>();
/*     */     
/* 121 */     FixToOncePayItemsDTO dto = new FixToOncePayItemsDTO();
/* 122 */     dto.setAaz308(aaz308);
/* 123 */     dto.setAaa036("300006");
/* 124 */     dto.setAae019(fixToOncePayFormDTO.getElc016());
/*     */     
/* 126 */     items.add(dto);
/* 127 */     fixToOncePayBS.setItems(items);
/*     */ 
/*     */     
/* 130 */     fixToOncePayBS.save();
/*     */ 
/*     */ 
/*     */     
/* 134 */     long terminate_aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD7").longValue();
/*     */ 
/*     */ 
/*     */     
/* 138 */     BenefitChangeDTO benefitChangeDTO = new BenefitChangeDTO();
/* 139 */     BeanUtil.propertyCopy(fixToOncePayFormDTO, benefitChangeDTO);
/*     */     
/* 141 */     benefitChangeDTO.setAaz308(Long.valueOf(terminate_aaz308));
/* 142 */     benefitChangeDTO.setAaz002(aaz002);
/* 143 */     benefitChangeDTO.setAae002(syscal.getPjym());
/* 144 */     benefitChangeDTO.setEae003("30");
/* 145 */     benefitChangeDTO.setEac059("3003");
/* 146 */     benefitChangeDTO.setEac060("300301");
/* 147 */     benefitChangeDTO.setEac061(Long.valueOf(date));
/*     */     
/* 149 */     BenefitTerminateBS benefitTerminateBS = new BenefitTerminateBS();
/* 150 */     benefitTerminateBS.setBenefitChangeDTO(benefitChangeDTO);
/*     */     
/* 152 */     benefitTerminateBS.save();
/*     */ 
/*     */ 
/*     */     
/* 156 */     long one_benefit_aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD1").longValue();
/*     */     
/* 158 */     OnceBenefitItemDTO onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 159 */     onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 160 */     onceBenefitItemDTO.setAaa036("300006");
/* 161 */     onceBenefitItemDTO.setAaa037("宸ヤ激瀹氭湡杞竴娆℃€у緟閬?);
/* 162 */     onceBenefitItemDTO.setAae019(fixToOncePayFormDTO.getElc016());
/* 163 */     onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 164 */     onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 165 */     onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 166 */     onceBenefitItemDTO.setEac063(fixToOncePayFormDTO.getElc016());
/*     */     
/* 168 */     List<OnceBenefitItemDTO> onceBenefitList = new ArrayList<OnceBenefitItemDTO>();
/* 169 */     onceBenefitList.add(onceBenefitItemDTO);
/*     */     
/* 171 */     OnceBenefitEventBS onceBenefitEventBS = new OnceBenefitEventBS();
/* 172 */     onceBenefitEventBS.setItems(onceBenefitList);
/*     */ 
/*     */     
/* 175 */     OnceBenefitDTO onceBenefitDTO = new OnceBenefitDTO();
/* 176 */     BeanUtil.propertyCopy(fixToOncePayFormDTO, onceBenefitDTO);
/* 177 */     onceBenefitDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 178 */     onceBenefitDTO.setAaz002(aaz002);
/* 179 */     onceBenefitDTO.setAae002(syscal.getPjym());
/* 180 */     onceBenefitDTO.setEae003("30");
/* 181 */     onceBenefitDTO.setEac046(fixToOncePayFormDTO.getElc016());
/* 182 */     onceBenefitEventBS.setOnceBenefitDTO(onceBenefitDTO);
/* 183 */     onceBenefitEventBS.save();
/*     */     
/* 185 */     AuditManager.addAudit(aaz002);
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
/* 201 */     if (fixToOncePayFormDTO.getAae145().trim().equals("0"))
/*     */     {
/* 203 */       PrintManager.addBillPrint("YW02010003", "", "YWRZID " + aaz002, true, 1);
/*     */     }
/* 205 */     return aaz002;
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
/*     */   public void audit(Long aaz002) throws AppException {
/* 217 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 247 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\injurymgmt\fixtooncepay\FixToOncePayVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
