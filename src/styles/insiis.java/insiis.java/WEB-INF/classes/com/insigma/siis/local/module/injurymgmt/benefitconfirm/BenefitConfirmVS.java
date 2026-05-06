/*     */ package WEB.com.insigma.siis.local.module.injurymgmt.benefitconfirm;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.oplog.OpLogManager;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.odin.framework.util.DateUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PeopleInsuranceDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BankAccountInfoBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BankAccountInfoDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitConfirmItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitPayBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitEventBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitItemDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.common.bs.YearPolicyParaBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.CollectArrearageDTO;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.PersonnelCollectBS;
/*     */ import com.insigma.siis.local.business.injury.bs.AverageSalaryDTO;
/*     */ import com.insigma.siis.local.business.injury.bs.BenefitConfirmDTO;
/*     */ import com.insigma.siis.local.business.injury.bs.BenefitConfirmEventBS;
/*     */ import com.insigma.siis.local.business.injury.bs.BenefitConfirmSaveDTO;
/*     */ import com.insigma.siis.local.business.injury.bs.CalculateBenefitDTO;
/*     */ import com.insigma.siis.local.business.injury.bs.CompanyInfoDTO;
/*     */ import com.insigma.siis.local.business.injury.bs.InjuryRegEventBS;
/*     */ import com.insigma.siis.local.business.injury.entity.Lc13;
/*     */ import com.insigma.siis.local.business.injury.entity.Lc13Id;
/*     */ import com.insigma.siis.local.business.injury.entity.Lc31;
/*     */ import com.insigma.siis.local.business.ygzwutil.bs.YgBS;
/*     */ import com.insigma.siis.local.business.ygzwutil.bs.YgDTO;
/*     */ import com.insigma.siis.local.common.BankAccount.BankAccountDTO;
/*     */ import com.insigma.siis.local.common.BankAccount.BankAccountPublic;
/*     */ import com.insigma.siis.local.common.qmcb.QmcbService;
/*     */ import com.insigma.siis.local.module.injurymgmt.benefitconfirm.BenefitConfirmFormDTO;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Date;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class BenefitConfirmVS
/*     */   extends VSSupport
/*     */ {
/*  58 */   String aac001 = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public CompanyInfoDTO loadCompanyInfo(Long aaz001) throws AppException {
/*  71 */     CompanyInfoDTO companyInfoDTO = new CompanyInfoDTO();
/*  72 */     companyInfoDTO.setAaz001(aaz001);
/*     */     
/*  74 */     InjuryRegEventBS injuryRegEventBS = new InjuryRegEventBS();
/*  75 */     return injuryRegEventBS.findCompanyCode(companyInfoDTO);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BankAccountInfoDTO getBankAccountInfo(Long aaz001) throws AppException {
/*  85 */     return BankAccountInfoBS.getBankAccountInfo(aaz001, "230");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BankAccountDTO getBankAcc(String aae136) throws AppException {
/*  95 */     return BankAccountPublic.getBankAcc(aae136);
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
/*     */   public void checkJoinInsurance(Long aac001) throws AppException {
/* 109 */     PeopleInsuranceDTO insurePara = new PeopleInsuranceDTO();
/* 110 */     PersonnelCollectBS personnelCollectBS = new PersonnelCollectBS();
/* 111 */     insurePara = personnelCollectBS.getPersonInsureInfo(aac001, "30");
/* 112 */     if (insurePara.getAaz159() == null) {
/* 113 */       throw new AppException("璇ヤ汉鍛樻病鏈夊弬鍔犲伐浼や繚闄╋紒");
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
/*     */   public void checkAlreadyConfirm(Long aaz127) throws AppException {
/* 127 */     BenefitConfirmEventBS benefitConfirmEventBS = new BenefitConfirmEventBS();
/* 128 */     benefitConfirmEventBS.checkAlreadyConfirm(aaz127);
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
/*     */   public List<CollectArrearageDTO> checkArrearage(Long aac001, Long aaz001) throws AppException {
/* 141 */     PersonnelCollectBS personnelCollectBS = new PersonnelCollectBS();
/* 142 */     List<CollectArrearageDTO> list = 
/* 143 */       personnelCollectBS.getCollect(aac001.longValue(), "30");
/*     */     
/* 145 */     if (list == null) {
/* 146 */       list = new ArrayList<CollectArrearageDTO>();
/*     */     }
/*     */     
/* 149 */     return list;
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
/*     */   public boolean checkCollectIsSequential(Long aac001, Long aaz001, String alc020) throws AppException {
/* 165 */     int lastMonth = DateUtil.getYM(alc020).intValue();
/*     */     
/* 167 */     PersonnelCollectBS personnelCollectBS = new PersonnelCollectBS();
/* 168 */     return personnelCollectBS
/* 169 */       .checkCollectIsSequential(aac001.longValue(), "30", aaz001, lastMonth, 12);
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
/*     */   public AverageSalaryDTO calculateAverageSalary(Long aac001, Long aaz001, String alc020, Long aaz127) throws AppException {
/* 184 */     AverageSalaryDTO averageSalaryDTO = new AverageSalaryDTO();
/* 185 */     HBSession sess = HBUtil.getHBSession();
/* 186 */     String hql = "from Lc31 a where a.aac001=" + aac001 + " and a.aaz127='" + aaz127 + "'";
/* 187 */     Query query = sess.createQuery(hql);
/* 188 */     Lc31 lc31 = (Lc31)query.uniqueResult();
/* 189 */     if (lc31.getElc013() != null) {
/* 190 */       averageSalaryDTO.setElc013(DateUtil.formatDate(lc31.getElc013()));
/* 191 */       averageSalaryDTO.setEae007_hlf(DateUtil.getYM(DateUtil.addMonths(DateUtil.parseDate(DateUtil.formatDate(lc31.getElc013())), 1)));
/*     */     } 
/*     */     
/* 194 */     int aae003 = 0;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 201 */     Date date1 = DateUtil.addMonths(DateUtil.parseDate(alc020), -1);
/* 202 */     aae003 = DateUtil.getYM(date1).intValue();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 210 */     Date date = DateUtil.addMonths(DateUtil.parseDate(alc020), 1);
/* 211 */     if (lc31.getAla040().equals("01") || lc31.getAla040().equals("02") || lc31.getAla040().equals("03") || lc31.getAla040().equals("04")) {
/* 212 */       averageSalaryDTO.setAlc034(DateUtil.getYM(DateUtil.addMonths(DateUtil.parseDate(DateUtil.formatDate(lc31.getAlc034())), 1)));
/*     */     }
/* 214 */     averageSalaryDTO.setEae007int(DateUtil.getYM(date));
/* 215 */     PersonnelCollectBS personnelCollectBS = new PersonnelCollectBS();
/*     */ 
/*     */     
/* 218 */     double salary = personnelCollectBS.getAveragePay(aac001, "10", aaz001, aae003, 12).doubleValue();
/* 219 */     averageSalaryDTO.setSalary(Double.valueOf(Math.ceil(salary)));
/* 220 */     return averageSalaryDTO;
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
/*     */   public AverageSalaryDTO selectLocalavg(String ala040, String alc040, String alc020, String ala041, String alc034) throws Exception {
/* 234 */     AverageSalaryDTO averageSalaryDTO = new AverageSalaryDTO();
/*     */     
/* 236 */     Double localavg = null;
/*     */     
/* 238 */     YearPolicyParaBS yearPolicyParaBS = new YearPolicyParaBS();
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 243 */     if (ala040.equals("00")) {
/* 244 */       String alc040s = alc040.replaceAll("-", "").substring(0, 6);
/*     */       
/* 246 */       localavg = Double.valueOf(yearPolicyParaBS.getYearPolicyPara("01", Long.valueOf(alc040s)));
/* 247 */       averageSalaryDTO.setEac001a(Double.valueOf(yearPolicyParaBS.getYearPolicyPara("03", Long.valueOf(alc040s))));
/*     */     } else {
/* 249 */       if (ala041.equals("03") || ala041.equals("05")) {
/* 250 */         String alc020s = alc020.replaceAll("-", "").substring(0, 6);
/*     */         
/* 252 */         localavg = Double.valueOf(yearPolicyParaBS.getYearPolicyPara("01", Long.valueOf(alc020s)));
/*     */       } else {
/* 254 */         String alc034s = alc034.replaceAll("-", "").substring(0, 6);
/*     */         
/* 256 */         localavg = Double.valueOf(yearPolicyParaBS.getYearPolicyPara("01", Long.valueOf(alc034s)));
/*     */       } 
/* 258 */       averageSalaryDTO.setEac001a(new Double(0.0D));
/*     */     } 
/* 260 */     averageSalaryDTO.setEac001s(localavg);
/*     */     
/* 262 */     return averageSalaryDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Double allPrAr(String alc020) throws Exception {
/* 271 */     String alc020s = alc020.replaceAll("-", "").substring(0, 6);
/*     */ 
/*     */     
/* 274 */     Double elc001 = Double.valueOf((new YearPolicyParaBS()).getYearPolicyPara("02", Long.valueOf(alc020s)));
/* 275 */     return elc001;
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
/*     */   public BenefitConfirmDTO calculateBenefit(Long aac001, Long eae007, Double elc001, String ala041, String ala040, String alc060, String alc040, String alc020, Double aae019, String alc034, String alc031, Long eae007_hlf) throws AppException {
/* 296 */     CalculateBenefitDTO calculateBenefitDTO = new CalculateBenefitDTO();
/* 297 */     calculateBenefitDTO.setAac001(aac001);
/* 298 */     calculateBenefitDTO.setAla040(ala040);
/* 299 */     calculateBenefitDTO.setAla041(ala041);
/* 300 */     calculateBenefitDTO.setAlc020(alc020.replaceAll("-", "").substring(0, 6));
/* 301 */     calculateBenefitDTO.setAlc040(alc040.replaceAll("-", "").substring(0, 6));
/* 302 */     calculateBenefitDTO.setAlc060(alc060);
/* 303 */     calculateBenefitDTO.setEae007(eae007);
/* 304 */     calculateBenefitDTO.setElc001(elc001);
/* 305 */     calculateBenefitDTO.setAae019(aae019);
/* 306 */     if (alc034 != null && !alc034.equals("") && !alc034.equals("null")) {
/* 307 */       calculateBenefitDTO.setAlc034(alc034.replaceAll("-", "").substring(0, 6));
/*     */     }
/*     */     
/* 310 */     calculateBenefitDTO.setAlc031(alc031.replaceAll("-", "").substring(0, 6));
/* 311 */     calculateBenefitDTO.setEae007_hlf(eae007_hlf);
/* 312 */     BenefitConfirmEventBS benefitConfirmEventBS = new BenefitConfirmEventBS();
/* 313 */     BenefitConfirmDTO benefitConfirmDTO = benefitConfirmEventBS.calculateBenefit(calculateBenefitDTO);
/* 314 */     return benefitConfirmDTO;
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
/*     */   public Long save(BenefitConfirmFormDTO benefitConfirmFormDTO) throws Exception {
/* 331 */     Long aaz002 = BusinessLogBS.initializeBusLog("L10002", "2");
/*     */     
/* 333 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "LC04");
/*     */     
/* 335 */     this.aac001 = benefitConfirmFormDTO.getAac001().toString();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 343 */     PeopleInsuranceDTO insurePara = new PeopleInsuranceDTO();
/* 344 */     PersonnelCollectBS personnelCollectBS = new PersonnelCollectBS();
/* 345 */     insurePara = personnelCollectBS.getPersonInsureInfo(benefitConfirmFormDTO.getAac001(), "30");
/* 346 */     if (insurePara.getAaz159() == null) {
/* 347 */       throw new AppException("璇ヤ汉鍛樻病鏈夊弬鍔犲伐浼や繚闄╋紒");
/*     */     }
/*     */ 
/*     */     
/* 351 */     SysCal syscal = new SysCal();
/*     */ 
/*     */     
/* 354 */     String ala041 = benefitConfirmFormDTO.getAla041();
/*     */     
/* 356 */     BenefitConfirmSaveDTO benefitConfirmSaveDTO = new BenefitConfirmSaveDTO();
/* 357 */     BeanUtil.propertyCopy(benefitConfirmFormDTO, benefitConfirmSaveDTO);
/* 358 */     benefitConfirmSaveDTO.setAae002(syscal.getPyym());
/* 359 */     benefitConfirmSaveDTO.setAaz002(aaz002);
/* 360 */     benefitConfirmSaveDTO.setAaz308(aaz308);
/* 361 */     benefitConfirmSaveDTO.setAaz159(insurePara.getAaz159());
/*     */     
/* 363 */     if (!ala041.equals("02")) {
/*     */ 
/*     */       
/* 366 */       benefitConfirmSaveDTO.setEae007(syscal.getPjym());
/* 367 */       benefitConfirmSaveDTO.setEae008(syscal.getPjym());
/*     */     } 
/*     */     
/* 370 */     if (ala041.equals("02") && benefitConfirmFormDTO.getAae008dq() != null && !benefitConfirmFormDTO.getAae008dq().equals("")) {
/* 371 */       benefitConfirmSaveDTO.setAae008(benefitConfirmFormDTO.getAae008dq());
/* 372 */       benefitConfirmSaveDTO.setAae009(benefitConfirmFormDTO.getAae009dq());
/* 373 */       benefitConfirmSaveDTO.setAae010(benefitConfirmFormDTO.getAae010dq());
/* 374 */       benefitConfirmSaveDTO.setAae145("11");
/* 375 */       benefitConfirmSaveDTO.setEaz049("");
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 380 */     BenefitConfirmEventBS benefitConfirmEventBS = new BenefitConfirmEventBS();
/* 381 */     benefitConfirmEventBS.setBenefitConfirmSaveDTO(benefitConfirmSaveDTO);
/*     */ 
/*     */     
/* 384 */     List<BenefitConfirmItemDTO> items = new ArrayList<BenefitConfirmItemDTO>();
/* 385 */     JSONArray jList = JSONArray.fromObject(benefitConfirmFormDTO.getListData());
/*     */     
/* 387 */     for (int i = 0; i < jList.size(); i++) {
/* 388 */       JSONObject jObj = jList.getJSONObject(i);
/* 389 */       BenefitConfirmItemDTO dto = new BenefitConfirmItemDTO();
/* 390 */       dto.setAaz308(aaz308);
/* 391 */       dto.setAaa036(jObj.getString("aaa036"));
/* 392 */       dto.setAae019(Double.valueOf(jObj.getDouble("aae019")));
/* 393 */       items.add(dto);
/*     */     } 
/*     */ 
/*     */     
/* 397 */     benefitConfirmEventBS.setItems(items);
/*     */     
/* 399 */     benefitConfirmEventBS.save();
/*     */     
/* 401 */     benefitConfirmSaveDTO.setAae008(benefitConfirmFormDTO.getAae008());
/* 402 */     benefitConfirmSaveDTO.setAae009(benefitConfirmFormDTO.getAae009());
/* 403 */     benefitConfirmSaveDTO.setAae010(benefitConfirmFormDTO.getAae010());
/* 404 */     benefitConfirmSaveDTO.setEaz049(benefitConfirmFormDTO.getEaz049());
/*     */     
/* 406 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 408 */     if (benefitConfirmFormDTO.getElc054().equals("1") && (ala041.equals("01") || ala041.equals("05") || ala041.equals("03"))) {
/* 409 */       for (int j = 0; j < items.size(); j++) {
/* 410 */         Lc13Id lc13id = new Lc13Id();
/* 411 */         lc13id.setAac001(benefitConfirmSaveDTO.getAac001());
/* 412 */         lc13id.setAaa036(((BenefitConfirmItemDTO)items.get(j)).getAaa036());
/* 413 */         lc13id.setAaz308(benefitConfirmSaveDTO.getAaz308());
/* 414 */         Lc13 lc13 = new Lc13();
/* 415 */         lc13.setId(lc13id);
/* 416 */         BeanUtil.propertyCopy(benefitConfirmSaveDTO, lc13);
/* 417 */         lc13.setAae019(((BenefitConfirmItemDTO)items.get(j)).getAae019());
/* 418 */         lc13.setEjc005("0");
/* 419 */         sess.save(lc13);
/*     */       } 
/*     */       
/* 422 */       AuditManager.addAudit(aaz002);
/* 423 */     } else if (benefitConfirmFormDTO.getElc054().equals("1") && (ala041.equals("02") || ala041.equals("05"))) {
/*     */       
/* 425 */       long one_benefit_aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD1").longValue();
/*     */       
/* 427 */       List<OnceBenefitItemDTO> onceBenefitList = new ArrayList<OnceBenefitItemDTO>();
/*     */       
/* 429 */       double eac046 = benefitConfirmSaveDTO.getEac046().doubleValue();
/* 430 */       for (int k = 0; k < items.size(); k++) {
/* 431 */         if (((BenefitConfirmItemDTO)items.get(k)).getAaa036().equals("300003")) {
/* 432 */           Lc13Id lc13id = new Lc13Id();
/* 433 */           lc13id.setAac001(benefitConfirmSaveDTO.getAac001());
/* 434 */           lc13id.setAaa036(((BenefitConfirmItemDTO)items.get(k)).getAaa036());
/* 435 */           lc13id.setAaz308(benefitConfirmSaveDTO.getAaz308());
/* 436 */           Lc13 lc13 = new Lc13();
/* 437 */           lc13.setId(lc13id);
/* 438 */           BeanUtil.propertyCopy(benefitConfirmSaveDTO, lc13);
/* 439 */           lc13.setAae019(((BenefitConfirmItemDTO)items.get(k)).getAae019());
/* 440 */           lc13.setEjc005("0");
/* 441 */           sess.save(lc13);
/*     */         } 
/*     */       } 
/*     */ 
/*     */       
/* 446 */       for (int j = 0; j < jList.size(); j++) {
/* 447 */         JSONObject jObj = jList.getJSONObject(j);
/*     */         
/* 449 */         if (jObj.getDouble("aae019") != 0.0D)
/*     */         {
/*     */           
/* 452 */           if (!ala041.equals("02") || !jObj.getString("aaa036").equals("300003")) {
/*     */ 
/*     */ 
/*     */             
/* 456 */             OnceBenefitItemDTO onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 457 */             onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 458 */             onceBenefitItemDTO.setAaa036(jObj.getString("aaa036"));
/* 459 */             onceBenefitItemDTO.setAae019(Double.valueOf(jObj.getDouble("aae019")));
/* 460 */             if (BenefitPayBS.getFixBenefitItem(jObj.getString("aaa036")).getEae004().equals("0")) {
/*     */               
/* 462 */               onceBenefitItemDTO.setAae041(benefitConfirmSaveDTO.getEae007());
/* 463 */               onceBenefitItemDTO.setAae042(null);
/* 464 */             } else if (BenefitPayBS.getFixBenefitItem(jObj.getString("aaa036")).getEae004().equals("1")) {
/*     */               
/* 466 */               onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 467 */               onceBenefitItemDTO.setAae042(syscal.getPjym());
/*     */             } 
/* 469 */             onceBenefitItemDTO.setEac062(Long.valueOf(jObj.getLong("eac062")));
/* 470 */             onceBenefitItemDTO.setEac063(Double.valueOf(jObj.getDouble("eac063")));
/* 471 */             onceBenefitList.add(onceBenefitItemDTO);
/*     */           } 
/*     */         }
/*     */       } 
/* 475 */       OnceBenefitEventBS onceBenefitEventBS = new OnceBenefitEventBS();
/* 476 */       onceBenefitEventBS.setItems(onceBenefitList);
/*     */       
/* 478 */       OnceBenefitDTO onceBenefitDTO = new OnceBenefitDTO();
/* 479 */       BeanUtil.propertyCopy(benefitConfirmSaveDTO, onceBenefitDTO);
/* 480 */       onceBenefitDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 481 */       onceBenefitDTO.setEae003("30");
/* 482 */       onceBenefitDTO.setEac046(Double.valueOf(eac046));
/* 483 */       onceBenefitEventBS.setOnceBenefitDTO(onceBenefitDTO);
/* 484 */       onceBenefitEventBS.save();
/*     */ 
/*     */       
/* 487 */       AuditManager.addAudit(aaz002);
/*     */     } else {
/*     */       
/* 490 */       long one_benefit_aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD1").longValue();
/*     */       
/* 492 */       List<OnceBenefitItemDTO> onceBenefitList = new ArrayList<OnceBenefitItemDTO>();
/*     */       
/* 494 */       double eac046 = benefitConfirmSaveDTO.getEac046().doubleValue();
/*     */       
/* 496 */       for (int j = 0; j < jList.size(); j++) {
/* 497 */         JSONObject jObj = jList.getJSONObject(j);
/*     */ 
/*     */         
/* 500 */         if (jObj.getDouble("aae019") != 0.0D)
/*     */         {
/*     */ 
/*     */           
/* 504 */           if (ala041.equals("02") && jObj.getString("aaa036").equals("300003")) {
/*     */ 
/*     */             
/* 507 */             long one_benefit_aaz308s = BusinessLogBS.initializeBusEvent(aaz002, "ACD2").longValue();
/*     */             
/* 509 */             List<OnceBenefitItemDTO> onceBenefitList1 = new ArrayList<OnceBenefitItemDTO>();
/* 510 */             OnceBenefitItemDTO onceBenefitItemDTO1 = new OnceBenefitItemDTO();
/* 511 */             onceBenefitItemDTO1.setAaz308(Long.valueOf(one_benefit_aaz308s));
/* 512 */             onceBenefitItemDTO1.setAaa036(jObj.getString("aaa036"));
/* 513 */             onceBenefitItemDTO1.setAae019(Double.valueOf(jObj.getDouble("aae019")));
/* 514 */             onceBenefitItemDTO1.setAae041(syscal.getPjym());
/* 515 */             onceBenefitItemDTO1.setAae042(syscal.getPjym());
/* 516 */             onceBenefitItemDTO1.setEac062(Long.valueOf(jObj.getLong("eac062")));
/* 517 */             onceBenefitItemDTO1.setEac063(Double.valueOf(jObj.getDouble("eac063")));
/* 518 */             onceBenefitList1.add(onceBenefitItemDTO1);
/*     */             
/* 520 */             OnceBenefitEventBS onceBenefitEventBS1 = new OnceBenefitEventBS();
/* 521 */             onceBenefitEventBS1.setItems(onceBenefitList1);
/*     */             
/* 523 */             OnceBenefitDTO onceBenefitDTO1 = new OnceBenefitDTO();
/* 524 */             BeanUtil.propertyCopy(benefitConfirmSaveDTO, onceBenefitDTO1);
/* 525 */             onceBenefitDTO1.setAaz308(Long.valueOf(one_benefit_aaz308s));
/* 526 */             onceBenefitDTO1.setEae003("30");
/* 527 */             onceBenefitDTO1.setAae145("21");
/* 528 */             onceBenefitDTO1.setEac046(Double.valueOf(jObj.getDouble("aae019")));
/* 529 */             eac046 = Arith.sub(eac046, onceBenefitDTO1.getEac046().doubleValue());
/* 530 */             onceBenefitEventBS1.setOnceBenefitDTO(onceBenefitDTO1);
/* 531 */             onceBenefitEventBS1.save();
/*     */           }
/*     */           else {
/*     */             
/* 535 */             OnceBenefitItemDTO onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 536 */             onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 537 */             onceBenefitItemDTO.setAaa036(jObj.getString("aaa036"));
/* 538 */             onceBenefitItemDTO.setAae019(Double.valueOf(jObj.getDouble("aae019")));
/* 539 */             if (BenefitPayBS.getFixBenefitItem(jObj.getString("aaa036")).getEae004().equals("0")) {
/*     */               
/* 541 */               onceBenefitItemDTO.setAae041(benefitConfirmSaveDTO.getEae007());
/* 542 */               if (onceBenefitItemDTO.getAaa036().equals("300002")) {
/* 543 */                 onceBenefitItemDTO.setAae041(Long.valueOf(benefitConfirmSaveDTO.getEae007_hlf()));
/*     */               }
/* 545 */               onceBenefitItemDTO.setAae042(null);
/* 546 */             } else if (BenefitPayBS.getFixBenefitItem(jObj.getString("aaa036")).getEae004().equals("1")) {
/*     */               
/* 548 */               onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 549 */               onceBenefitItemDTO.setAae042(syscal.getPjym());
/*     */             } 
/* 551 */             onceBenefitItemDTO.setEac062(Long.valueOf(jObj.getLong("eac062")));
/* 552 */             onceBenefitItemDTO.setEac063(Double.valueOf(jObj.getDouble("eac063")));
/* 553 */             onceBenefitList.add(onceBenefitItemDTO);
/*     */           }  } 
/*     */       } 
/* 556 */       OnceBenefitEventBS onceBenefitEventBS = new OnceBenefitEventBS();
/* 557 */       onceBenefitEventBS.setItems(onceBenefitList);
/*     */       
/* 559 */       OnceBenefitDTO onceBenefitDTO = new OnceBenefitDTO();
/* 560 */       BeanUtil.propertyCopy(benefitConfirmSaveDTO, onceBenefitDTO);
/* 561 */       onceBenefitDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 562 */       onceBenefitDTO.setEae003("30");
/* 563 */       onceBenefitDTO.setEac046(Double.valueOf(eac046));
/* 564 */       onceBenefitEventBS.setOnceBenefitDTO(onceBenefitDTO);
/* 565 */       onceBenefitEventBS.save();
/* 566 */       AuditManager.addAudit(aaz002);
/*     */     } 
/*     */     
/* 569 */     YgBS bs = new YgBS();
/* 570 */     YgDTO ygdto = new YgDTO();
/* 571 */     ygdto.setAaa121("L10002");
/* 572 */     ygdto.setAac001(benefitConfirmFormDTO.getAac001().toString());
/* 573 */     ygdto.setEae024("0");
/* 574 */     ygdto.setFunctionid("4028c97d16c6e3b50116c700436b0002");
/* 575 */     ygdto.setFromdata("0");
/* 576 */     ygdto.setSyncStatus("I");
/* 577 */     ygdto.setSystemid("003");
/* 578 */     bs.jfjlbanli(ygdto);
/*     */     
/* 580 */     return aaz002;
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
/* 592 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 647 */     (new QmcbService()).qmcb_send(Long.valueOf(OpLogManager.getOpseno()));
/* 648 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\injurymgmt\benefitconfirm\BenefitConfirmVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
