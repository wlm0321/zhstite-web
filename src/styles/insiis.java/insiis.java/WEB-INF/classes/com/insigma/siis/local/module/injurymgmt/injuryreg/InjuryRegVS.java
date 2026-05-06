/*     */ package WEB.com.insigma.siis.local.module.injurymgmt.injuryreg;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sysmanager.business.sysoprightacl.SysOpRightCommonBS;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PeopleInsuranceDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20ac25;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BankAccountInfoBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BankAccountInfoDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.finance.bs.PerBankAccountDTO;
/*     */ import com.insigma.siis.local.business.finance.bs.PerBankAccountMgmtBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.CollectArrearageDTO;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.PersonnelCollectBS;
/*     */ import com.insigma.siis.local.business.injury.bs.AlreadyRegisterDTO;
/*     */ import com.insigma.siis.local.business.injury.bs.CompanyInfoDTO;
/*     */ import com.insigma.siis.local.business.injury.bs.InjuryRegDTO;
/*     */ import com.insigma.siis.local.business.injury.bs.InjuryRegEventBS;
/*     */ import com.insigma.siis.local.business.injury.entity.SYWMessage;
/*     */ import com.insigma.siis.local.module.injurymgmt.injuryreg.InjuryRegActionFormDTO;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Date;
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
/*     */ 
/*     */ 
/*     */ public class InjuryRegVS
/*     */   extends VSSupport
/*     */ {
/*     */   public int findDay(String date_str, String date_end) throws AppException {
/*  49 */     Date date_s = DateUtil.stringToDate(date_str, "yyyy-MM-dd");
/*  50 */     Date date_e = DateUtil.stringToDate(date_end, "yyyy-MM-dd");
/*  51 */     return DateUtil.getDaysBetween(date_s, date_e);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(InjuryRegActionFormDTO dto) throws AppException {
/*  62 */     InjuryRegDTO IRDto = new InjuryRegDTO();
/*     */ 
/*     */     
/*  65 */     Long aaz002 = BusinessLogBS.initializeBusLog("L10001", "2");
/*     */     
/*  67 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "LC31");
/*     */     
/*  69 */     if (dto.getSendflag() != null && !"".equals(dto.getSendflag())) {
/*  70 */       SYWMessage sywm = new SYWMessage();
/*  71 */       sywm.setAac001(dto.getAac001());
/*  72 */       sywm.setEac101(dto.getEac101s());
/*  73 */       sywm.setAae006(dto.getAae006s());
/*  74 */       sywm.setAae007(dto.getAae007s());
/*  75 */       sywm.setMessagecontent(dto.getMessagecontents());
/*  76 */       sywm.setAddressee(dto.getAddressee());
/*  77 */       sywm.setSendflag(dto.getSendflag());
/*  78 */       sywm.setAaz002(aaz002);
/*  79 */       sywm.setAaz308(aaz308);
/*  80 */       sywm.setAaa121("L10001");
/*  81 */       sywm.save();
/*     */     } 
/*  83 */     InjuryRegEventBS event = new InjuryRegEventBS();
/*     */     
/*  85 */     PerBankAccountMgmtBS bs = new PerBankAccountMgmtBS();
/*  86 */     PerBankAccountDTO personaccount = new PerBankAccountDTO();
/*  87 */     List<PerBankAccountDTO> list_acount = bs.search(dto.getAac001());
/*  88 */     for (PerBankAccountDTO peraccountdto : list_acount) {
/*  89 */       if (peraccountdto.getAae100().equals("1") && peraccountdto.getAaa082().equals("230")) {
/*  90 */         BeanUtil.propertyCopy(peraccountdto, personaccount);
/*     */       }
/*     */     } 
/*  93 */     boolean flag = true;
/*  94 */     if ((!dto.getAae008gr().equals(personaccount.getAae008()) || 
/*  95 */       !dto.getAae009gr().equals(personaccount.getAae009()) || 
/*  96 */       !dto.getAae010gr().equals(personaccount.getAae010())) && 
/*  97 */       dto.getAae010gr() != null && !dto.getAae010gr().equals("")) {
/*  98 */       flag = false;
/*  99 */       PerBankAccountDTO acoount_new = new PerBankAccountDTO();
/* 100 */       acoount_new.setAaz304(Long.valueOf(0L));
/* 101 */       acoount_new.setAac001(dto.getAac001());
/* 102 */       acoount_new.setAaa082("230");
/* 103 */       acoount_new.setAae008(dto.getAae008gr());
/* 104 */       acoount_new.setAae009(dto.getAae009gr());
/* 105 */       acoount_new.setAae010(dto.getAae010gr());
/* 106 */       acoount_new.setAae100("1");
/* 107 */       acoount_new.setAae036(HBUtil.getSysdate());
/* 108 */       bs.save(acoount_new);
/*     */       
/* 110 */       if (personaccount.getAaz304() != null && personaccount.getAaz304().longValue() != 0L) {
/* 111 */         personaccount.setAae100("0");
/* 112 */         personaccount.setAae036(HBUtil.getSysdate());
/* 113 */         bs.save(personaccount);
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 118 */     if (dto.getAae008dw() != null && !dto.getAae008dw().equals("") && 
/* 119 */       dto.getAae009dw() != null && !dto.getAae009dw().equals("") && 
/* 120 */       dto.getAae010dw() != null && !dto.getAae010dw().equals("")) {
/* 121 */       BankAccountInfoDTO orgbankdto = new BankAccountInfoDTO();
/* 122 */       orgbankdto.setEaz049(dto.getAae008dw());
/* 123 */       orgbankdto.setAae009(dto.getAae009dw());
/* 124 */       orgbankdto.setAae010(dto.getAae010dw());
/* 125 */       event.updateOrgBank(dto.getAaz001(), aaz308, orgbankdto);
/*     */     } 
/*     */ 
/*     */     
/* 129 */     BeanUtil.propertyCopy(dto, IRDto);
/* 130 */     IRDto.setAaz002(aaz002);
/* 131 */     IRDto.setAaz308(aaz308);
/* 132 */     String alc020c = dto.getAlc020().toString().substring(0, 10);
/* 133 */     Date alc020b = DateUtil.parseDateTime(String.valueOf(alc020c) + " " + dto.getAlc020y() + ":" + dto.getAlc020m() + ":" + dto.getAlc020s());
/* 134 */     Date alc019b = DateUtil.parseDateTime(String.valueOf(dto.getAlc019().toString().substring(0, 10)) + " " + dto.getAlc019y() + ":" + dto.getAlc019m() + ":" + dto.getAlc019s());
/* 135 */     IRDto.setAlc019(alc019b);
/* 136 */     IRDto.setAlc020(alc020b);
/* 137 */     if (dto.getAlc040() != null && !dto.getAlc040().equals("")) {
/* 138 */       String alc040c = dto.getAlc040().toString().substring(0, 10);
/* 139 */       Date alc040b = DateUtil.parseDateTime(String.valueOf(alc040c) + " " + dto.getAlc040y() + ":" + dto.getAlc040m() + ":" + dto.getAlc040s());
/* 140 */       IRDto.setAlc040(alc040b);
/*     */     } 
/* 142 */     if (dto.getElc203().equals("") || dto.getElc203().equals(null)) {
/* 143 */       IRDto.setElc054("0");
/*     */     } else {
/* 145 */       IRDto.setElc054("1");
/*     */     } 
/*     */     
/* 148 */     event.setInjuryRegDTO(IRDto);
/* 149 */     event.save();
/*     */ 
/*     */     
/* 152 */     AuditManager.addAudit(aaz002);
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
/* 164 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 177 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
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
/*     */   public boolean loadInjuryTimeFlag() throws AppException {
/* 189 */     return SysOpRightCommonBS.checkIsHoldTheRight("300001");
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
/*     */   public List<CollectArrearageDTO> retrieveOwe(Long aac001) throws AppException {
/* 205 */     String aae140 = "30";
/* 206 */     List<CollectArrearageDTO> oweList = (new PersonnelCollectBS())
/* 207 */       .getCollectArrearage(aac001.longValue(), aae140);
/*     */     
/* 209 */     if (oweList == null) {
/* 210 */       oweList = new ArrayList<CollectArrearageDTO>();
/*     */     }
/*     */     
/* 213 */     return oweList;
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
/*     */   public CompanyInfoDTO checkJoinInsurance(String aac001) throws AppException {
/* 229 */     Long injury_aac001 = Long.valueOf(Long.parseLong(aac001));
/*     */ 
/*     */ 
/*     */     
/* 233 */     PeopleInsuranceDTO dto = new PeopleInsuranceDTO();
/* 234 */     PersonnelCollectBS personnelCollectBS = new PersonnelCollectBS();
/* 235 */     dto = personnelCollectBS.getPersonInsureInfo(injury_aac001, "30");
/* 236 */     if (dto.getAaz159() == null) {
/* 237 */       throw new AppException("璇ヤ汉鍛樻病鏈夊弬鍔犲伐浼や繚闄╋紒");
/*     */     }
/*     */ 
/*     */     
/* 241 */     CompanyInfoDTO companyInfoDTO = new CompanyInfoDTO();
/* 242 */     companyInfoDTO.setAaz001(((Ac20ac25)dto.getAc20List().get(0)).getAaz001());
/* 243 */     companyInfoDTO.setAac001(injury_aac001);
/* 244 */     InjuryRegEventBS injuryRegEventBS = new InjuryRegEventBS();
/* 245 */     injuryRegEventBS.checkFuneral(injury_aac001);
/* 246 */     return injuryRegEventBS.findCompanyCode(companyInfoDTO);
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
/*     */   public AlreadyRegisterDTO checkAlreadyRegister(Long aac001) throws AppException {
/* 260 */     InjuryRegEventBS injuryRegEventBS = new InjuryRegEventBS();
/* 261 */     return injuryRegEventBS.retrieveInjuryRegInfo(aac001);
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
/*     */   public Boolean checkInjuryDate(Long aac001, Long aaz001, String alc020, String alc020y, String alc020m, String alc020s) throws AppException {
/* 276 */     Long injury_date = DateUtil.strDateToNum(alc020);
/*     */ 
/*     */     
/* 279 */     PersonnelCollectBS personnelCollectBS = new PersonnelCollectBS();
/* 280 */     Boolean flag = personnelCollectBS.checkPersonInsureStateByAppointOrgAndDate(aac001, "30", aaz001, injury_date);
/* 281 */     return flag;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean checkInjuryDates(Long aac001, String alc020, String alc020y, String alc020m, String alc020s) throws AppException {
/* 289 */     Long injury_date = DateUtil.strDateToNum(alc020);
/*     */ 
/*     */     
/* 292 */     InjuryRegEventBS personnelCollectBS = new InjuryRegEventBS();
/* 293 */     Boolean flag = personnelCollectBS.checkPersonInsureStateByAppointOrgAndDate(aac001, injury_date);
/* 294 */     return flag;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void getPersonInsuranceInfo(Long aac001, Long aaz001) throws AppException {
/* 305 */     InjuryRegEventBS injuryRegEventBS = new InjuryRegEventBS();
/* 306 */     injuryRegEventBS.checkInjuryDate(aac001, aaz001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public PerBankAccountDTO getPersonAccount(Long aac001) throws AppException {
/* 316 */     PerBankAccountMgmtBS bs = new PerBankAccountMgmtBS();
/* 317 */     PerBankAccountDTO personaccount = new PerBankAccountDTO();
/* 318 */     List<PerBankAccountDTO> list = bs.search(aac001);
/* 319 */     for (PerBankAccountDTO dto : list) {
/* 320 */       if (dto.getAae100().equals("1") && dto.getAaa082().equals("230")) {
/* 321 */         BeanUtil.propertyCopy(dto, personaccount);
/*     */       }
/*     */     } 
/* 324 */     return personaccount;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BankAccountInfoDTO getBankAccountInfo(Long aaz001) throws AppException {
/* 334 */     return BankAccountInfoBS.getBankAccountInfo(aaz001, "230");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\injurymgmt\injuryreg\InjuryRegVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
