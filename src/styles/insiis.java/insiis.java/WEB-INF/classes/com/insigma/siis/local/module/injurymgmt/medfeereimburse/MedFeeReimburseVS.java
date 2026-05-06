/*     */ package WEB.com.insigma.siis.local.module.injurymgmt.medfeereimburse;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sysmanager.business.sysoprightacl.SysOpRightCommonBS;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PeopleInsuranceDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BankAccountInfoBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BankAccountInfoDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitPayBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitEventBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitItemDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.common.search.HospitalInfoDTO;
/*     */ import com.insigma.siis.local.business.common.search.HospitalInfoSearchBS;
/*     */ import com.insigma.siis.local.business.finance.bs.PerBankAccountDTO;
/*     */ import com.insigma.siis.local.business.finance.bs.PerBankAccountMgmtBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.CollectArrearageDTO;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.PersonnelCollectBS;
/*     */ import com.insigma.siis.local.business.injury.bs.CompanyInfoDTO;
/*     */ import com.insigma.siis.local.business.injury.bs.InjuryRegEventBS;
/*     */ import com.insigma.siis.local.business.injury.bs.MedFeeReimburseBS;
/*     */ import com.insigma.siis.local.business.injury.bs.MedFeeReimburseDTO;
/*     */ import com.insigma.siis.local.business.injury.bs.MedFeeReimburseKz09DTO;
/*     */ import com.insigma.siis.local.business.injury.bs.MedFeeReimburseQueryDTO;
/*     */ import com.insigma.siis.local.business.injury.entity.Lc31;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.ExpenseItemDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.MedicineDetailsDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.MedicineSearchCandidateDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.QueryExpMasterDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.RetCodeDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.SearchDTO;
/*     */ import com.insigma.siis.local.business.ygzwutil.bs.YgBS;
/*     */ import com.insigma.siis.local.business.ygzwutil.bs.YgDTO;
/*     */ import com.insigma.siis.local.common.BankAccount.BankAccountDTO;
/*     */ import com.insigma.siis.local.common.BankAccount.BankAccountPublic;
/*     */ import com.insigma.siis.local.module.injurymgmt.medfeereimburse.MedFeeReimburseFormDTO;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Date;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class MedFeeReimburseVS
/*     */   extends VSSupport
/*     */ {
/*     */   protected static final int MIN_SEARCH_LEN = 2;
/*  62 */   String aac001 = null;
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
/*     */   public MedicineSearchCandidateDTO searchMedicine(String searchText, int start, int limit) throws AppException {
/*  74 */     SearchDTO searchDTO = new SearchDTO();
/*  75 */     searchDTO.setSearchText((searchText == null) ? "" : searchText.trim());
/*  76 */     searchDTO.setStart(start);
/*  77 */     searchDTO.setLimit(limit);
/*     */ 
/*     */     
/*  80 */     if ((searchText.getBytes()).length < 2) {
/*  81 */       return makeEmptyCandidateDTO();
/*     */     }
/*     */ 
/*     */     
/*  85 */     return (new MedFeeReimburseBS()).searchMedicine(searchDTO);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BankAccountDTO getBankAcc(String aae136) throws AppException {
/*  96 */     return BankAccountPublic.getBankAcc(aae136);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private MedicineSearchCandidateDTO makeEmptyCandidateDTO() {
/* 104 */     MedicineSearchCandidateDTO dto = new MedicineSearchCandidateDTO();
/* 105 */     dto.setTotalCount(0L);
/* 106 */     dto.setData(new ArrayList());
/* 107 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public MedicineDetailsDTO getMedicineById(ExpenseItemDTO eiDTO) throws AppException {
/* 118 */     return (new MedFeeReimburseBS()).getMedicineById(eiDTO);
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
/*     */   public List<HospitalInfoDTO> getHospitalInfo(HospitalInfoDTO dto) throws AppException {
/* 130 */     return (new HospitalInfoSearchBS()).getHospitalInfo(dto);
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
/*     */   public HospitalInfoDTO getHospitalInfoByAkb020(String akb020) throws AppException {
/* 144 */     HospitalInfoSearchBS hospitalInfoSearchBS = new HospitalInfoSearchBS();
/* 145 */     return hospitalInfoSearchBS.getHospitalInfoByAkb020(akb020);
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
/*     */   public BankAccountInfoDTO getBankAccountInfo(Long aaz001) throws AppException {
/* 157 */     return BankAccountInfoBS.getBankAccountInfo(aaz001, "230");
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
/*     */   public CompanyInfoDTO loadCompanyInfo(Long aaz001, String aae135) throws AppException {
/* 174 */     CompanyInfoDTO companyInfoDTO = new CompanyInfoDTO();
/* 175 */     companyInfoDTO.setAaz001(aaz001);
/* 176 */     companyInfoDTO.setAae135(aae135);
/* 177 */     InjuryRegEventBS injuryRegEventBS = new InjuryRegEventBS();
/* 178 */     return injuryRegEventBS.findCompanyCode(companyInfoDTO);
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
/*     */   public List<CollectArrearageDTO> checkArrearage(Long aac001, Long aaz001) throws AppException {
/* 194 */     PersonnelCollectBS personnelCollectBS = new PersonnelCollectBS();
/* 195 */     List<CollectArrearageDTO> list = personnelCollectBS
/* 196 */       .getCollectArrearage(aac001.longValue(), "30");
/* 197 */     if (list == null) {
/* 198 */       list = new ArrayList<CollectArrearageDTO>();
/*     */     }
/* 200 */     return list;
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
/*     */   public boolean checkCollectIsSequential(Long aac001, Long aaz001, String alc020) throws AppException {
/* 220 */     int lastMonth = DateUtil.getYM(alc020).intValue();
/* 221 */     PersonnelCollectBS personnelCollectBS = new PersonnelCollectBS();
/* 222 */     return personnelCollectBS.checkCollectIsSequential(aac001.longValue(), "30", 
/* 223 */         aaz001, lastMonth, 12);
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
/*     */   public boolean loadInjuryArrearageFlag() throws AppException {
/* 236 */     return SysOpRightCommonBS.checkIsHoldTheRight("300002");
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
/*     */   public int findDay(String date_str, String date_end) throws AppException {
/* 249 */     Date date_s = DateUtil.stringToDate(date_str, "yyyy-MM-dd");
/* 250 */     Date date_e = DateUtil.stringToDate(date_end, "yyyy-MM-dd");
/* 251 */     return DateUtil.getDaysBetween(date_s, date_e);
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
/*     */   public Long save(MedFeeReimburseFormDTO medFeeReimburseFormDTO) throws Exception {
/* 266 */     this.aac001 = medFeeReimburseFormDTO.getAac001().toString();
/* 267 */     MedFeeReimburseBS medFeeReimburseBS = new MedFeeReimburseBS();
/* 268 */     if (medFeeReimburseFormDTO.getAaz002() != null && 
/* 269 */       !medFeeReimburseBS.checkIsRollback(
/* 270 */         medFeeReimburseFormDTO.getAaz002())) {
/* 271 */       throw new AppException("璇峰厛鍥為€€淇敼鍓嶇殑涓氬姟,鍐嶄繚瀛橈紒");
/*     */     }
/*     */     
/* 274 */     Long aaz002 = null;
/* 275 */     HBSession session = HBUtil.getHBSession();
/* 276 */     String hql = "from Lc31 where aac001=" + medFeeReimburseFormDTO.getAac001() + " and aaz127=" + medFeeReimburseFormDTO.getAaz127();
/* 277 */     Query query = session.createQuery(hql);
/* 278 */     List<Lc31> LGSlist = query.list();
/* 279 */     if (LGSlist.size() > 0) {
/* 280 */       for (int i = 0; i < LGSlist.size(); i++) {
/* 281 */         if (((Lc31)LGSlist.get(i)).getElc080() != null && ((Lc31)LGSlist.get(i)).getElc080().equals("1")) {
/* 282 */           aaz002 = BusinessLogBS.initializeBusLog("L10025", "2");
/*     */         } else {
/* 284 */           aaz002 = BusinessLogBS.initializeBusLog("L10003", "2");
/*     */         } 
/*     */       } 
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 294 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "LC12");
/*     */     
/* 296 */     PeopleInsuranceDTO dto1 = new PeopleInsuranceDTO();
/* 297 */     PersonnelCollectBS personnelCollectBS = new PersonnelCollectBS();
/* 298 */     dto1 = personnelCollectBS.getPersonInsureInfo(
/* 299 */         medFeeReimburseFormDTO.getAac001(), "30");
/* 300 */     if (dto1.getAaz159() == null) {
/* 301 */       throw new AppException("璇ヤ汉鍛樻病鏈夊弬鍔犲伐浼や繚闄╋紒");
/*     */     }
/*     */     
/* 304 */     SysCal syscal = new SysCal();
/* 305 */     MedFeeReimburseDTO medFeeReimburseDTO = new MedFeeReimburseDTO();
/* 306 */     BeanUtil.propertyCopy(medFeeReimburseFormDTO, medFeeReimburseDTO);
/* 307 */     medFeeReimburseDTO.setAaz002(aaz002);
/* 308 */     medFeeReimburseDTO.setAaz308(aaz308);
/* 309 */     Long aaz308Kc25 = BusinessLogBS.initializeBusEvent(aaz002, "KC25");
/* 310 */     medFeeReimburseDTO.setAaz308Kc25(aaz308Kc25);
/* 311 */     medFeeReimburseDTO.setAae002(syscal.getPyym());
/* 312 */     medFeeReimburseDTO.setAaz159(dto1.getAaz159());
/* 313 */     medFeeReimburseBS.setMedFeeReimburseDTO(medFeeReimburseDTO);
/*     */     
/* 315 */     medFeeReimburseBS.save();
/* 316 */     if (medFeeReimburseFormDTO.getElc054().equals("0")) {
/*     */       
/* 318 */       long one_benefit_aaz308 = BusinessLogBS.initializeBusEvent(aaz002, 
/* 319 */           "ACD1").longValue();
/*     */       
/* 321 */       BenefitItemDTO benefitItemDTO = null;
/* 322 */       OnceBenefitItemDTO onceBenefitItemDTO = null;
/*     */ 
/*     */       
/* 325 */       List<OnceBenefitItemDTO> onceBenefitList = new ArrayList<OnceBenefitItemDTO>();
/* 326 */       if (medFeeReimburseFormDTO.getElc075().doubleValue() != 0.0D) {
/* 327 */         onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 328 */         onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 329 */         onceBenefitItemDTO.setAaa036("300020");
/* 330 */         benefitItemDTO = 
/* 331 */           BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 332 */         onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 333 */         onceBenefitItemDTO
/* 334 */           .setAae019(medFeeReimburseFormDTO.getElc075());
/* 335 */         onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 336 */         onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 337 */         onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 338 */         onceBenefitItemDTO
/* 339 */           .setEac063(medFeeReimburseFormDTO.getElc075());
/* 340 */         onceBenefitList.add(onceBenefitItemDTO);
/*     */       } 
/*     */       
/* 343 */       if (medFeeReimburseFormDTO.getElc020().doubleValue() != 0.0D) {
/* 344 */         onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 345 */         onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 346 */         onceBenefitItemDTO.setAaa036("300007");
/* 347 */         benefitItemDTO = 
/* 348 */           BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 349 */         onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 350 */         onceBenefitItemDTO
/* 351 */           .setAae019(medFeeReimburseFormDTO.getElc020());
/* 352 */         onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 353 */         onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 354 */         onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 355 */         onceBenefitItemDTO
/* 356 */           .setEac063(medFeeReimburseFormDTO.getElc020());
/* 357 */         onceBenefitList.add(onceBenefitItemDTO);
/*     */       } 
/* 359 */       if (medFeeReimburseFormDTO.getAlc178().doubleValue() != 0.0D) {
/* 360 */         onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 361 */         onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 362 */         onceBenefitItemDTO.setAaa036("300009");
/* 363 */         benefitItemDTO = 
/* 364 */           BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 365 */         onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 366 */         onceBenefitItemDTO
/* 367 */           .setAae019(medFeeReimburseFormDTO.getAlc178());
/* 368 */         onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 369 */         onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 370 */         onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 371 */         onceBenefitItemDTO
/* 372 */           .setEac063(medFeeReimburseFormDTO.getAlc178());
/* 373 */         onceBenefitList.add(onceBenefitItemDTO);
/*     */       } 
/* 375 */       if (medFeeReimburseFormDTO.getElc021().doubleValue() != 0.0D) {
/* 376 */         onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 377 */         onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 378 */         onceBenefitItemDTO.setAaa036("300008");
/* 379 */         benefitItemDTO = 
/* 380 */           BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 381 */         onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 382 */         onceBenefitItemDTO
/* 383 */           .setAae019(medFeeReimburseFormDTO.getElc021());
/* 384 */         onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 385 */         onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 386 */         onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 387 */         onceBenefitItemDTO
/* 388 */           .setEac063(medFeeReimburseFormDTO.getElc021());
/* 389 */         onceBenefitList.add(onceBenefitItemDTO);
/*     */       } 
/* 391 */       OnceBenefitEventBS onceBenefitEventBS = new OnceBenefitEventBS();
/* 392 */       onceBenefitEventBS.setItems(onceBenefitList);
/*     */ 
/*     */       
/* 395 */       OnceBenefitDTO onceBenefitDTO = new OnceBenefitDTO();
/* 396 */       BeanUtil.propertyCopy(medFeeReimburseDTO, onceBenefitDTO);
/* 397 */       onceBenefitDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 398 */       onceBenefitDTO.setEae003("30");
/* 399 */       onceBenefitDTO.setEac046(medFeeReimburseFormDTO.getElc007());
/* 400 */       onceBenefitEventBS.setOnceBenefitDTO(onceBenefitDTO);
/* 401 */       onceBenefitEventBS.save();
/*     */       
/* 403 */       List<OnceBenefitItemDTO> onceBenefitList1 = new ArrayList<OnceBenefitItemDTO>();
/* 404 */       long one_aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD2").longValue();
/*     */       
/* 406 */       if (medFeeReimburseFormDTO.getElc076().doubleValue() != 0.0D) {
/* 407 */         onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 408 */         onceBenefitItemDTO.setAaz308(Long.valueOf(one_aaz308));
/* 409 */         onceBenefitItemDTO.setAaa036("300021");
/* 410 */         benefitItemDTO = 
/* 411 */           BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 412 */         onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 413 */         onceBenefitItemDTO
/* 414 */           .setAae019(medFeeReimburseFormDTO.getElc076());
/* 415 */         onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 416 */         onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 417 */         onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 418 */         onceBenefitItemDTO
/* 419 */           .setEac063(medFeeReimburseFormDTO.getElc076());
/* 420 */         onceBenefitList1.add(onceBenefitItemDTO);
/*     */       } 
/* 422 */       if (medFeeReimburseFormDTO.getElc056().doubleValue() != 0.0D) {
/* 423 */         onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 424 */         onceBenefitItemDTO.setAaz308(Long.valueOf(one_aaz308));
/* 425 */         onceBenefitItemDTO.setAaa036("300010");
/* 426 */         benefitItemDTO = 
/* 427 */           BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 428 */         onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 429 */         onceBenefitItemDTO
/* 430 */           .setAae019(medFeeReimburseFormDTO.getElc056());
/* 431 */         onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 432 */         onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 433 */         onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 434 */         onceBenefitItemDTO
/* 435 */           .setEac063(medFeeReimburseFormDTO.getElc056());
/* 436 */         onceBenefitList1.add(onceBenefitItemDTO);
/*     */       } 
/* 438 */       if (medFeeReimburseFormDTO.getElc057().doubleValue() != 0.0D) {
/* 439 */         onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 440 */         onceBenefitItemDTO.setAaz308(Long.valueOf(one_aaz308));
/* 441 */         onceBenefitItemDTO.setAaa036("300011");
/* 442 */         benefitItemDTO = 
/* 443 */           BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 444 */         onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 445 */         onceBenefitItemDTO
/* 446 */           .setAae019(medFeeReimburseFormDTO.getElc057());
/* 447 */         onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 448 */         onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 449 */         onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 450 */         onceBenefitItemDTO
/* 451 */           .setEac063(medFeeReimburseFormDTO.getElc057());
/* 452 */         onceBenefitList1.add(onceBenefitItemDTO);
/*     */       } 
/*     */       
/* 455 */       if (medFeeReimburseFormDTO.getElc058().doubleValue() != 0.0D) {
/* 456 */         onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 457 */         onceBenefitItemDTO.setAaz308(Long.valueOf(one_aaz308));
/* 458 */         onceBenefitItemDTO.setAaa036("300012");
/* 459 */         benefitItemDTO = 
/* 460 */           BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 461 */         onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 462 */         onceBenefitItemDTO
/* 463 */           .setAae019(medFeeReimburseFormDTO.getElc058());
/* 464 */         onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 465 */         onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 466 */         onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 467 */         onceBenefitItemDTO
/* 468 */           .setEac063(medFeeReimburseFormDTO.getElc058());
/* 469 */         onceBenefitList1.add(onceBenefitItemDTO);
/*     */       } 
/*     */       
/* 472 */       if (Double.valueOf(medFeeReimburseFormDTO.getElc090()).doubleValue() != 0.0D) {
/* 473 */         onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 474 */         onceBenefitItemDTO.setAaz308(Long.valueOf(one_aaz308));
/* 475 */         onceBenefitItemDTO.setAaa036("300022");
/* 476 */         benefitItemDTO = 
/* 477 */           BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 478 */         onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 479 */         onceBenefitItemDTO
/* 480 */           .setAae019(Double.valueOf(medFeeReimburseFormDTO.getElc090()));
/* 481 */         onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 482 */         onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 483 */         onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 484 */         onceBenefitItemDTO
/* 485 */           .setEac063(Double.valueOf(medFeeReimburseFormDTO.getElc090()));
/* 486 */         onceBenefitList1.add(onceBenefitItemDTO);
/*     */       } 
/*     */       
/* 489 */       if (Double.valueOf(medFeeReimburseFormDTO.getElc094()).doubleValue() != 0.0D) {
/* 490 */         onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 491 */         onceBenefitItemDTO.setAaz308(Long.valueOf(one_aaz308));
/* 492 */         onceBenefitItemDTO.setAaa036("300023");
/* 493 */         benefitItemDTO = 
/* 494 */           BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 495 */         onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 496 */         onceBenefitItemDTO
/* 497 */           .setAae019(Double.valueOf(medFeeReimburseFormDTO.getElc094()));
/* 498 */         onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 499 */         onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 500 */         onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 501 */         onceBenefitItemDTO
/* 502 */           .setEac063(Double.valueOf(medFeeReimburseFormDTO.getElc094()));
/* 503 */         onceBenefitList1.add(onceBenefitItemDTO);
/*     */       } 
/*     */       
/* 506 */       if (Double.valueOf(medFeeReimburseFormDTO.getElc095()).doubleValue() != 0.0D) {
/* 507 */         onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 508 */         onceBenefitItemDTO.setAaz308(Long.valueOf(one_aaz308));
/* 509 */         onceBenefitItemDTO.setAaa036("300024");
/* 510 */         benefitItemDTO = 
/* 511 */           BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 512 */         onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 513 */         onceBenefitItemDTO
/* 514 */           .setAae019(Double.valueOf(medFeeReimburseFormDTO.getElc095()));
/* 515 */         onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 516 */         onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 517 */         onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 518 */         onceBenefitItemDTO
/* 519 */           .setEac063(Double.valueOf(medFeeReimburseFormDTO.getElc095()));
/* 520 */         onceBenefitList1.add(onceBenefitItemDTO);
/*     */       } 
/*     */       
/* 523 */       OnceBenefitEventBS onceBenefitEventBS1 = new OnceBenefitEventBS();
/* 524 */       onceBenefitEventBS1.setItems(onceBenefitList1);
/*     */ 
/*     */       
/* 527 */       OnceBenefitDTO onceBenefitDTO1 = new OnceBenefitDTO();
/* 528 */       BeanUtil.propertyCopy(medFeeReimburseDTO, onceBenefitDTO1);
/* 529 */       onceBenefitDTO1.setAaz308(Long.valueOf(one_aaz308));
/* 530 */       onceBenefitDTO1.setEae003("30");
/* 531 */       onceBenefitDTO1.setEac046(medFeeReimburseFormDTO.getElc007());
/* 532 */       onceBenefitEventBS1.setOnceBenefitDTO(onceBenefitDTO1);
/* 533 */       onceBenefitEventBS1.save();
/*     */     } 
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
/* 551 */     AuditManager.addAudit(aaz002);
/*     */     
/* 553 */     YgBS bs = new YgBS();
/* 554 */     YgDTO ygdto = new YgDTO();
/* 555 */     ygdto.setAaa121("L10003");
/* 556 */     ygdto.setAac001(medFeeReimburseFormDTO.getAac001().toString());
/* 557 */     ygdto.setEae024("0");
/* 558 */     ygdto.setFunctionid("4028c97d16eb0c0b0116eb29c3d40002");
/* 559 */     ygdto.setFromdata("0");
/* 560 */     ygdto.setSyncStatus("I");
/* 561 */     ygdto.setSystemid("003");
/* 562 */     bs.jfjlbanli(ygdto);
/*     */     
/* 564 */     return aaz002;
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
/* 577 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 637 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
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
/*     */   public RetCodeDTO checkMedReiReg1(QueryExpMasterDTO qemDTO) throws AppException {
/* 650 */     return (new MedFeeReimburseBS()).checkMedReiReg1(qemDTO);
/*     */   }
/*     */   
/*     */   public int compare(String alc019, String alc020) throws AppException {
/* 654 */     MedFeeReimburseBS medFeeReimburseBS = new MedFeeReimburseBS();
/* 655 */     return medFeeReimburseBS.compare(alc019, alc020);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public MedFeeReimburseQueryDTO queryChange(String eke009) throws AppException {
/* 661 */     return (new MedFeeReimburseBS()).queryChange(eke009);
/*     */   }
/*     */   
/*     */   public List<MedFeeReimburseKz09DTO> getKz09Info(String eke009, String aaz107) throws AppException {
/* 665 */     return (new MedFeeReimburseBS()).getKz09Info(eke009, aaz107);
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
/*     */   public Double getBuzuBz(String bzlx, String bzcs, String aae031) throws AppException {
/* 678 */     return (new MedFeeReimburseBS()).getBuzuBz(bzlx, bzcs, DateUtil.strDateToNum(aae031));
/*     */   }
/*     */   
/*     */   public PerBankAccountDTO getPersonAccount(Long aac001) throws AppException {
/* 682 */     PerBankAccountMgmtBS bs = new PerBankAccountMgmtBS();
/* 683 */     PerBankAccountDTO personaccount = new PerBankAccountDTO();
/* 684 */     List<PerBankAccountDTO> list = bs.search(aac001);
/* 685 */     for (PerBankAccountDTO dto : list) {
/* 686 */       if (dto.getAae100().equals("1") && dto.getAaa082().equals("230")) {
/* 687 */         BeanUtil.propertyCopy(dto, personaccount);
/*     */       }
/*     */     } 
/* 690 */     return personaccount;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\injurymgmt\medfeereimburse\MedFeeReimburseVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
