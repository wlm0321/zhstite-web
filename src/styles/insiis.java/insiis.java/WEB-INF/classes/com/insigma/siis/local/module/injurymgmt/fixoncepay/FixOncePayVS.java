/*     */ package WEB.com.insigma.siis.local.module.injurymgmt.fixoncepay;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PeopleInsuranceDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BankAccountInfoBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BankAccountInfoDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitEventBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitItemDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.common.bs.YearPolicyParaBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.PersonnelCollectBS;
/*     */ import com.insigma.siis.local.business.injury.bs.AverageSalaryDTO;
/*     */ import com.insigma.siis.local.business.injury.bs.CompanyInfoDTO;
/*     */ import com.insigma.siis.local.business.injury.bs.FixOncePayBS;
/*     */ import com.insigma.siis.local.business.injury.bs.FixOncePayDTO;
/*     */ import com.insigma.siis.local.business.injury.bs.FixOncePaySaveDTO;
/*     */ import com.insigma.siis.local.business.injury.bs.InjuryRegEventBS;
/*     */ import com.insigma.siis.local.business.ygzwutil.bs.YgBS;
/*     */ import com.insigma.siis.local.business.ygzwutil.bs.YgDTO;
/*     */ import com.insigma.siis.local.common.BankAccount.BankAccountDTO;
/*     */ import com.insigma.siis.local.common.BankAccount.BankAccountPublic;
/*     */ import com.insigma.siis.local.module.injurymgmt.fixoncepay.FixOncePayFormDTO;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class FixOncePayVS
/*     */   extends VSSupport
/*     */ {
/*     */   public BankAccountInfoDTO getBankAccountInfo(Long aaz001) throws AppException {
/*  37 */     return BankAccountInfoBS.getBankAccountInfo(aaz001, "230");
/*     */   }
/*     */   public List<String> getLdsj(Long aac001, Long aaz127) {
/*  40 */     FixOncePayBS bs = new FixOncePayBS();
/*  41 */     return bs.getLdsj(aac001, aaz127);
/*     */   }
/*     */   
/*     */   public FixOncePayDTO loadBasicMessage(Long aac001, String ldsj, Long aaz127) throws AppException {
/*  45 */     FixOncePayBS fixOncePayBS = new FixOncePayBS();
/*  46 */     FixOncePayDTO dto = fixOncePayBS.loadBasicMessage(aac001, ldsj, aaz127);
/*     */     
/*  48 */     CompanyInfoDTO companyInfoDTO = new CompanyInfoDTO();
/*  49 */     companyInfoDTO.setAaz001(dto.getAaz001());
/*     */     
/*  51 */     InjuryRegEventBS injuryRegEventBS = new InjuryRegEventBS();
/*  52 */     companyInfoDTO = injuryRegEventBS.findCompanyCode(companyInfoDTO);
/*     */     
/*  54 */     dto.setEab001(companyInfoDTO.getAab001());
/*  55 */     dto.setAae044(companyInfoDTO.getAab004());
/*     */     
/*  57 */     return dto;
/*     */   }
/*     */ 
/*     */   
/*     */   public AverageSalaryDTO selectLocalavg(String ldgx) throws Exception {
/*  62 */     AverageSalaryDTO averageSalaryDTO = new AverageSalaryDTO();
/*     */     
/*  64 */     Double localavg = null;
/*     */     
/*  66 */     YearPolicyParaBS yearPolicyParaBS = new YearPolicyParaBS();
/*  67 */     String alc020s = ldgx.replaceAll("-", "").substring(0, 6);
/*     */     
/*  69 */     localavg = Double.valueOf(yearPolicyParaBS.getYearPolicyPara("02", Long.valueOf(alc020s)));
/*  70 */     averageSalaryDTO.setEac001s(localavg);
/*  71 */     return averageSalaryDTO;
/*     */   }
/*     */ 
/*     */   
/*     */   public Long save(FixOncePayFormDTO fixOncePayFormDTO) throws Exception {
/*  76 */     Long aaz002 = BusinessLogBS.initializeBusLog("L10029", "2");
/*     */     
/*  78 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "LCB2");
/*     */ 
/*     */     
/*  81 */     SysCal syscal = new SysCal();
/*  82 */     FixOncePaySaveDTO fixOncePaySaveDTO = new FixOncePaySaveDTO();
/*  83 */     BeanUtil.propertyCopy(fixOncePayFormDTO, fixOncePaySaveDTO);
/*  84 */     fixOncePaySaveDTO.setAaz308(aaz308);
/*  85 */     fixOncePaySaveDTO.setAaz002(aaz002);
/*  86 */     fixOncePaySaveDTO.setAae002(syscal.getPyym());
/*     */     
/*  88 */     PeopleInsuranceDTO dto = (new PersonnelCollectBS()).getPersonInsureInfo(fixOncePayFormDTO.getAac001(), "30");
/*  89 */     if (dto.getAaz159() == null) {
/*  90 */       throw new AppException("璇ヤ汉鍛樻病鏈夊弬鍔犲伐浼や繚闄╋紒");
/*     */     }
/*     */ 
/*     */     
/*  94 */     fixOncePaySaveDTO.setAaz159(dto.getAaz159());
/*  95 */     FixOncePayBS fixOncePayBS = new FixOncePayBS();
/*  96 */     fixOncePayBS.setFixOncePaySaveDTO(fixOncePaySaveDTO);
/*     */     
/*  98 */     fixOncePayBS.save();
/*     */ 
/*     */     
/* 101 */     long one_benefit_aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD1").longValue();
/*     */     
/* 103 */     OnceBenefitItemDTO onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 104 */     onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 105 */     onceBenefitItemDTO.setAaa036("305010");
/* 106 */     onceBenefitItemDTO.setAaa037("涓€娆℃€у尰鐤楄ˉ鍔╅噾");
/* 107 */     onceBenefitItemDTO.setAae019(fixOncePayFormDTO.getElc014());
/* 108 */     onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 109 */     onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 110 */     onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 111 */     onceBenefitItemDTO.setEac063(fixOncePayFormDTO.getElc014());
/*     */     
/* 113 */     List<OnceBenefitItemDTO> onceBenefitList = new ArrayList<OnceBenefitItemDTO>();
/* 114 */     onceBenefitList.add(onceBenefitItemDTO);
/*     */     
/* 116 */     OnceBenefitEventBS onceBenefitEventBS = new OnceBenefitEventBS();
/* 117 */     onceBenefitEventBS.setItems(onceBenefitList);
/*     */ 
/*     */     
/* 120 */     OnceBenefitDTO onceBenefitDTO = new OnceBenefitDTO();
/* 121 */     BeanUtil.propertyCopy(fixOncePayFormDTO, onceBenefitDTO);
/* 122 */     onceBenefitDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 123 */     onceBenefitDTO.setAaz002(aaz002);
/* 124 */     onceBenefitDTO.setAae002(syscal.getPjym());
/* 125 */     onceBenefitDTO.setEae003("30");
/* 126 */     onceBenefitDTO.setEac046(fixOncePayFormDTO.getElc014());
/* 127 */     onceBenefitEventBS.setOnceBenefitDTO(onceBenefitDTO);
/* 128 */     onceBenefitEventBS.save();
/*     */     
/* 130 */     YgBS bs = new YgBS();
/* 131 */     YgDTO ygdto = new YgDTO();
/* 132 */     ygdto.setAaa121("L10029");
/* 133 */     ygdto.setAac001(fixOncePayFormDTO.getAac001().toString());
/* 134 */     ygdto.setEae024("0");
/* 135 */     ygdto.setFunctionid("250ae1a929d4c409369311cb84ffe8d7");
/* 136 */     ygdto.setFromdata("0");
/* 137 */     ygdto.setSyncStatus("I");
/* 138 */     ygdto.setSystemid("003");
/* 139 */     bs.jfjlbanli(ygdto);
/*     */ 
/*     */ 
/*     */     
/* 143 */     AuditManager.addAudit(aaz002);
/* 144 */     return aaz002;
/*     */   }
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 148 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 185 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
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
/*     */   public BankAccountDTO getBankAcc(String aae136) throws AppException {
/* 197 */     return BankAccountPublic.getBankAcc(aae136);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\injurymgmt\fixoncepay\FixOncePayVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
