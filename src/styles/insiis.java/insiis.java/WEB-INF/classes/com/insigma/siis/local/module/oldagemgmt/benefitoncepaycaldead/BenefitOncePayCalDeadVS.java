/*     */ package WEB.com.insigma.siis.local.module.oldagemgmt.benefitoncepaycaldead;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.print.PrintManager;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.odin.framework.util.DateUtil;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.AccoutPublicBS;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.OldageAccountBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ArchiveregDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PeopleInsuranceDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonInsureCheckBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelInsuranceBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20ac25;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.AuditingBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BankAccountInfoBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BankAccountInfoDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitChangeDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitPayBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitPublicBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitEventBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitItemDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.PersonnelCollectBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.ArchiveInsureDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitCalculateDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitOncePayCalDeadBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitOncePaySaveDTO;
/*     */ import com.insigma.siis.local.module.oldagemgmt.benefitoncepay.BenefitOncePayCalcDTO;
/*     */ import com.insigma.siis.local.module.oldagemgmt.benefitoncepay.BenefitOncePayFormDTO;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.KeyAndValueDTO;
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
/*     */ public class BenefitOncePayCalDeadVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<KeyAndValueDTO<String, String>> findEac044() throws AppException {
/*  52 */     return (new BenefitOncePayCalDeadBS()).getEac044();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean checkPersonIsOldageTransferOrNot(Long aac001) throws AppException {
/*  62 */     PersonInsureCheckBS checkBs = new PersonInsureCheckBS();
/*  63 */     if (!checkBs.checkOldInsureIsTerminateOrNot(aac001)) {
/*  64 */       throw new AppException("璇ヤ汉鍛樺吇鑰佹湭缁堟锛屾棤娉曞仛涓€娆℃€ф敮浠橈紒");
/*     */     }
/*  66 */     PersonnelInsuranceBS insureBs = new PersonnelInsuranceBS();
/*  67 */     List<ArchiveregDTO.ArchiveInsurePara> ac02Lst = insureBs.getPersonnelInsuranceInfo(aac001, "4", "3", "10");
/*  68 */     if (ac02Lst.size() == 0) {
/*  69 */       ac02Lst = insureBs.getPersonnelInsuranceInfo(aac001, "4", "3", "11");
/*     */     }
/*  71 */     String aaa121 = null;
/*  72 */     for (int i = 0; i < ac02Lst.size(); i++) {
/*  73 */       ArchiveregDTO.ArchiveInsurePara p = ac02Lst.get(i);
/*  74 */       if (p.getAae140().equalsIgnoreCase("10")) {
/*  75 */         aaa121 = "A20027";
/*     */         break;
/*     */       } 
/*  78 */       if (p.getAae140().equalsIgnoreCase("11")) {
/*  79 */         aaa121 = "A20028";
/*     */         break;
/*     */       } 
/*     */     } 
/*  83 */     if (!AuditingBS.checkPersonAuditingIsDoneOrNot(aac001, "ic03", aaa121).booleanValue()) {
/*  84 */       throw new AppException("璇ヤ汉鍛樺凡缁忓仛杩囧吇鑰佸紓鍦拌浆鍑虹敵璇凤紝浣嗘湭瀹℃牳锛岃鍘诲鏍哥獥鍙ｏ紒");
/*     */     }
/*  86 */     AccoutPublicBS bs = new AccoutPublicBS();
/*  87 */     return bs.checkPersonIsOldageTransferOrNot(aac001, "4", "3", "out");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public KeyAndValueDTO<Double, Long> getCalcAvgWageIndex(Long aac001, Long aae042, String eac044) throws AppException {
/*  97 */     UnitsPublicBS bs = new UnitsPublicBS();
/*  98 */     return bs.getCalcAvgWageIndex(aac001, aae042, eac044);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getEad184(Long aac001) throws AppException {
/* 108 */     return (new BenefitOncePayCalDeadBS()).getEad184(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BankAccountInfoDTO getBankAccountInfo(Long aaz001) throws AppException {
/* 118 */     return BankAccountInfoBS.getBankAccountInfo(aaz001, "210");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BankAccountInfoDTO getBankAccountInfo1(Long aaz001) throws AppException {
/* 128 */     return BankAccountInfoBS.getBankAccountInfo(aaz001, "211");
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
/*     */   public ArchiveInsureDTO checkJoinInsurance(Long aac001, String param1) throws AppException {
/* 140 */     ArchiveInsureDTO archiveInsureDTO = new ArchiveInsureDTO();
/* 141 */     PersonnelCollectBS personnelCollectBS = new PersonnelCollectBS();
/* 142 */     PeopleInsuranceDTO personelDto = null;
/* 143 */     if (param1.equals("RTTRMT_CALC_CORP")) {
/* 144 */       personelDto = personnelCollectBS.getPersonInsureInfoByStatus4((new BenefitOncePayCalDeadBS()).getAaz159(aac001));
/* 145 */     } else if (param1.equals("RTTRMT_CALC_GOV")) {
/* 146 */       personelDto = personnelCollectBS.getPersonInsureInfoByStatus1(aac001, "11");
/* 147 */     } else if (param1.equals("RTTRMT_CALC_CORP_ONCEPAY")) {
/* 148 */       personelDto = personnelCollectBS.getPersonInsureInfoBy(aac001);
/* 149 */       if (!personelDto.getEac070().equals("0")) {
/* 150 */         throw new AppException("璇ヤ汉鍛樼殑浜彈寰呴亣鐘舵€佷笉鏄湪鑱岀姸鎬侊紒");
/*     */       }
/* 152 */       if (personelDto.getEac070().equals("0") && !personelDto.getAac008().equals("4")) {
/* 153 */         throw new AppException("璇峰厛鍔炵悊浜哄憳缁堟涓氬姟锛?);
/*     */       }
/*     */     } else {
/* 156 */       throw new AppException("缁堟鏀粯涓氬姟绫诲瀷璁剧疆涓嶆纭紒");
/*     */     } 
/*     */     
/* 159 */     if (param1.equals("RTTRMT_CALC_CORP") || param1.equals("RTTRMT_CALC_GOV")) {
/* 160 */       if (!personelDto.getEac070().equals("2") && !personelDto.getEac070().equals("4")) {
/* 161 */         throw new AppException("璇ヤ汉鍛樼殑浜彈寰呴亣鐘舵€佷笉鏄€€浼戞垨閫€鑱岀姸鎬侊紒");
/*     */       }
/*     */       
/* 164 */       BenefitOncePayCalDeadBS benefitOncePayBS = new BenefitOncePayCalDeadBS();
/* 165 */       benefitOncePayBS.findaac001(aac001);
/*     */       
/* 167 */       if ((personelDto.getEac070().equals("2") || personelDto.getEac070().equals("4")) && personelDto.getAac008().equals("4")) {
/* 168 */         throw new AppException("璇ヤ汉鍛樺凡缁忕粓姝紒");
/*     */       }
/*     */     } 
/*     */     
/* 172 */     BeanUtil.propertyCopy(personelDto, archiveInsureDTO);
/* 173 */     archiveInsureDTO.setAaz001(((Ac20ac25)personelDto.getAc20List().get(0)).getAaz001());
/* 174 */     archiveInsureDTO.setAac001(aac001);
/*     */     
/* 176 */     if (param1.equals("RTTRMT_CALC_CORP")) {
/* 177 */       if (!BenefitPublicBS.isUserArea(((Ac20ac25)personelDto.getAc20List().get(0)).getAaz001())) {
/* 178 */         throw new AppException("鎮ㄦ病鏈夎鍗曚綅鐨勬搷浣滄潈闄愶紒");
/*     */       }
/* 180 */     } else if (param1.equals("RTTRMT_CALC_GOV") && 
/* 181 */       !BenefitPublicBS.isUserArea(((Ac20ac25)personelDto.getAc20List().get(0)).getAaz001())) {
/* 182 */       throw new AppException("鎮ㄦ病鏈夎鍗曚綅鐨勬搷浣滄潈闄愶紒");
/*     */     } 
/*     */ 
/*     */     
/* 186 */     if (archiveInsureDTO.getEac070().equals("2") || personelDto.getEac070().equals("4")) {
/* 187 */       archiveInsureDTO = (new BenefitOncePayCalDeadBS()).getAic161(archiveInsureDTO);
/*     */     }
/*     */     
/* 190 */     return archiveInsureDTO;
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
/*     */   public void checkAlreadyConfirm(Long aac001, Long aaz159) throws AppException {
/* 204 */     BenefitCalculateDTO benefitCalculateDTO = new BenefitCalculateDTO();
/* 205 */     benefitCalculateDTO.setAac001(aac001);
/* 206 */     benefitCalculateDTO.setAaz159(aaz159);
/*     */     
/* 208 */     BenefitOncePayCalDeadBS benefitOncePayBS = new BenefitOncePayCalDeadBS();
/* 209 */     benefitOncePayBS.checkAlreadyConfirm(benefitCalculateDTO);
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
/*     */   public BenefitCalculateDTO calculateBenefit(BenefitOncePayCalcDTO benefitOncePayCalcDTO) throws AppException {
/* 227 */     if ((benefitOncePayCalcDTO.getEac070().equals("2") || benefitOncePayCalcDTO.getEac070().equals("4")) && (
/* 228 */       benefitOncePayCalcDTO.getAae140().equals("10") || benefitOncePayCalcDTO.getAae140().equals("11"))) {
/* 229 */       OldageAccountBS.calculatertOldAgeAccount(benefitOncePayCalcDTO.getAaz159(), benefitOncePayCalcDTO.getAae042(), "2");
/*     */     }
/*     */     
/* 232 */     BenefitCalculateDTO benefitCalculateDTO = new BenefitCalculateDTO();
/* 233 */     BeanUtil.propertyCopy(benefitOncePayCalcDTO, benefitCalculateDTO);
/*     */     
/* 235 */     BenefitOncePayCalDeadBS benefitOncePayBS = new BenefitOncePayCalDeadBS();
/* 236 */     return benefitOncePayBS.calculateBenefit(benefitCalculateDTO);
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
/*     */   public Long save(BenefitOncePayFormDTO benefitOncePayFormDTO) throws AppException {
/* 252 */     Long aaz002 = null;
/* 253 */     if (benefitOncePayFormDTO.getAae140().equals("11")) {
/* 254 */       aaz002 = BusinessLogBS.initializeBusLog("I10014", "2");
/*     */     } else {
/* 256 */       aaz002 = BusinessLogBS.initializeBusLog("I10037", "2");
/*     */     } 
/*     */ 
/*     */     
/* 260 */     SysCal syscal = new SysCal();
/*     */     
/* 262 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "IC16");
/* 263 */     BenefitOncePayCalDeadBS benefitOncePayBS = new BenefitOncePayCalDeadBS();
/*     */     
/* 265 */     if (benefitOncePayFormDTO.getEac044().equals("05") || benefitOncePayFormDTO.getEac044().equals("06") || 
/* 266 */       benefitOncePayFormDTO.getEac044().equals("11") || benefitOncePayFormDTO.getEac044().equals("12")) {
/* 267 */       BenefitChangeDTO benefitChangeDTO = new BenefitChangeDTO();
/* 268 */       BeanUtil.propertyCopy(benefitOncePayFormDTO, benefitChangeDTO);
/* 269 */       benefitChangeDTO.setAaz002(aaz002);
/* 270 */       benefitChangeDTO.setAaz308(aaz308);
/* 271 */       benefitChangeDTO.setAae002(syscal.getPyym());
/* 272 */       benefitChangeDTO.setEae003(benefitOncePayFormDTO.getAae140());
/* 273 */       benefitChangeDTO.setEac059("1003");
/* 274 */       if (benefitOncePayFormDTO.getEac044().equals("05")) {
/* 275 */         benefitChangeDTO.setEac060("100301");
/* 276 */       } else if (benefitOncePayFormDTO.getEac044().equals("06")) {
/* 277 */         benefitChangeDTO.setEac060("100302");
/* 278 */       } else if (benefitOncePayFormDTO.getEac044().equals("12")) {
/* 279 */         benefitChangeDTO.setEac060("100303");
/*     */       } else {
/* 281 */         benefitChangeDTO.setEac060("100304");
/*     */       } 
/* 283 */       benefitChangeDTO.setEac061(benefitOncePayFormDTO.getAae042());
/* 284 */       benefitOncePayBS.setBenefitChangeDTO(benefitChangeDTO);
/*     */     } 
/*     */     
/* 287 */     BenefitOncePaySaveDTO benefitOncePaySaveDTO = new BenefitOncePaySaveDTO();
/* 288 */     benefitOncePaySaveDTO.setAaz002(aaz002);
/* 289 */     benefitOncePaySaveDTO.setAaz308(aaz308);
/* 290 */     benefitOncePaySaveDTO.setAae002(syscal.getPyym());
/*     */     
/* 292 */     CopyIgnoreProperty.copy(benefitOncePayFormDTO, benefitOncePaySaveDTO);
/* 293 */     benefitOncePaySaveDTO.setEic014(benefitOncePayFormDTO.getEic300());
/*     */ 
/*     */     
/* 296 */     benefitOncePaySaveDTO.setEae009(new Long(0L));
/*     */ 
/*     */     
/* 299 */     benefitOncePayBS.setBenefitOncePaySaveDTO(benefitOncePaySaveDTO);
/*     */ 
/*     */     
/* 302 */     benefitOncePayBS.save();
/*     */     
/* 304 */     if (!benefitOncePayFormDTO.getEac044().equals("06") && 
/* 305 */       !benefitOncePayFormDTO.getEac044().equals("11") && !benefitOncePayFormDTO.getEac044().equals("12")) {
/*     */       
/* 307 */       long one_benefit_aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD1").longValue();
/*     */       
/* 309 */       List<OnceBenefitItemDTO> onceBenefitList = new ArrayList<OnceBenefitItemDTO>();
/*     */       
/* 311 */       BenefitItemDTO benefitItemDTO = null;
/* 312 */       OnceBenefitItemDTO onceBenefitItemDTO = null;
/*     */ 
/*     */       
/* 315 */       if (benefitOncePayFormDTO.getAic249().doubleValue() != 0.0D) {
/* 316 */         onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 317 */         onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 318 */         if (benefitOncePayFormDTO.getEac044().equals("05") || benefitOncePayFormDTO.getEac044().equals("06")) {
/* 319 */           if (benefitOncePayFormDTO.getAae140().equals("11")) {
/* 320 */             onceBenefitItemDTO.setAaa036("111330");
/* 321 */           } else if (benefitOncePayFormDTO.getAae140().equals("13")) {
/* 322 */             onceBenefitItemDTO.setAaa036("131930");
/* 323 */           } else if (benefitOncePayFormDTO.getAae140().equals("16")) {
/* 324 */             onceBenefitItemDTO.setAaa036("161930");
/*     */           } else {
/* 326 */             onceBenefitItemDTO.setAaa036("101930");
/*     */           }
/*     */         
/* 329 */         } else if (benefitOncePayFormDTO.getAae140().equals("11")) {
/* 330 */           onceBenefitItemDTO.setAaa036("111330");
/* 331 */         } else if (benefitOncePayFormDTO.getAae140().equals("13")) {
/* 332 */           onceBenefitItemDTO.setAaa036("131930");
/* 333 */         } else if (benefitOncePayFormDTO.getAae140().equals("16")) {
/* 334 */           onceBenefitItemDTO.setAaa036("161930");
/*     */         } else {
/* 336 */           onceBenefitItemDTO.setAaa036("109010");
/*     */         } 
/*     */         
/* 339 */         benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 340 */         onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 341 */         onceBenefitItemDTO.setAae019(benefitOncePayFormDTO.getAic249());
/* 342 */         onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 343 */         onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 344 */         onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 345 */         onceBenefitItemDTO.setEac063(benefitOncePayFormDTO.getAic249());
/* 346 */         onceBenefitList.add(onceBenefitItemDTO);
/*     */       } 
/*     */       
/* 349 */       if (benefitOncePayFormDTO.getAic250().doubleValue() != 0.0D) {
/* 350 */         onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 351 */         onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 352 */         if (benefitOncePayFormDTO.getEac044().equals("05") || benefitOncePayFormDTO.getEac044().equals("06")) {
/* 353 */           if (benefitOncePayFormDTO.getAae140().equals("11")) {
/* 354 */             onceBenefitItemDTO.setAaa036("111340");
/* 355 */           } else if (benefitOncePayFormDTO.getAae140().equals("13")) {
/* 356 */             onceBenefitItemDTO.setAaa036("131930");
/* 357 */           } else if (benefitOncePayFormDTO.getAae140().equals("16")) {
/* 358 */             onceBenefitItemDTO.setAaa036("161930");
/*     */           } else {
/* 360 */             onceBenefitItemDTO.setAaa036("101940");
/*     */           }
/*     */         
/* 363 */         } else if (benefitOncePayFormDTO.getAae140().equals("11")) {
/* 364 */           onceBenefitItemDTO.setAaa036("111340");
/* 365 */         } else if (benefitOncePayFormDTO.getAae140().equals("13")) {
/* 366 */           onceBenefitItemDTO.setAaa036("131930");
/* 367 */         } else if (benefitOncePayFormDTO.getAae140().equals("16")) {
/* 368 */           onceBenefitItemDTO.setAaa036("161930");
/*     */         } else {
/* 370 */           onceBenefitItemDTO.setAaa036("109020");
/*     */         } 
/*     */         
/* 373 */         benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 374 */         onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 375 */         onceBenefitItemDTO.setAae019(benefitOncePayFormDTO.getAic250());
/* 376 */         onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 377 */         onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 378 */         onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 379 */         onceBenefitItemDTO.setEac063(benefitOncePayFormDTO.getAic250());
/* 380 */         onceBenefitList.add(onceBenefitItemDTO);
/*     */       } 
/*     */       
/* 383 */       if (benefitOncePayFormDTO.getEic007().doubleValue() != 0.0D) {
/* 384 */         onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 385 */         onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 386 */         if (benefitOncePayFormDTO.getEac044().equals("05") || benefitOncePayFormDTO.getEac044().equals("06")) {
/* 387 */           if (benefitOncePayFormDTO.getAae140().equals("11")) {
/* 388 */             onceBenefitItemDTO.setAaa036("111320");
/* 389 */           } else if (benefitOncePayFormDTO.getAae140().equals("13")) {
/* 390 */             onceBenefitItemDTO.setAaa036("139030");
/* 391 */           } else if (benefitOncePayFormDTO.getAae140().equals("16")) {
/* 392 */             onceBenefitItemDTO.setAaa036("169030");
/*     */           } else {
/* 394 */             onceBenefitItemDTO.setAaa036("109030");
/*     */           }
/*     */         
/* 397 */         } else if (benefitOncePayFormDTO.getAae140().equals("11")) {
/* 398 */           onceBenefitItemDTO.setAaa036("111320");
/* 399 */         } else if (benefitOncePayFormDTO.getAae140().equals("13")) {
/* 400 */           onceBenefitItemDTO.setAaa036("139030");
/* 401 */         } else if (benefitOncePayFormDTO.getAae140().equals("16")) {
/* 402 */           onceBenefitItemDTO.setAaa036("169030");
/*     */         } else {
/* 404 */           onceBenefitItemDTO.setAaa036("109031");
/*     */         } 
/*     */         
/* 407 */         benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 408 */         onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 409 */         onceBenefitItemDTO.setAae019(benefitOncePayFormDTO.getEic007());
/* 410 */         onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 411 */         onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 412 */         onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 413 */         onceBenefitItemDTO.setEac063(benefitOncePayFormDTO.getEic007());
/* 414 */         onceBenefitList.add(onceBenefitItemDTO);
/*     */       } 
/*     */ 
/*     */       
/* 418 */       if (benefitOncePayFormDTO.getEic300().doubleValue() != 0.0D) {
/* 419 */         onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 420 */         onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 421 */         if (benefitOncePayFormDTO.getAae140().equals("11")) {
/* 422 */           onceBenefitItemDTO.setAaa036("119060");
/*     */         } else {
/* 424 */           onceBenefitItemDTO.setAaa036("109060");
/*     */         } 
/* 426 */         benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 427 */         onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 428 */         onceBenefitItemDTO.setAae019(benefitOncePayFormDTO.getEic300());
/* 429 */         onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 430 */         onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 431 */         onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 432 */         onceBenefitItemDTO.setEac063(benefitOncePayFormDTO.getEic300());
/* 433 */         onceBenefitList.add(onceBenefitItemDTO);
/*     */       } 
/*     */ 
/*     */       
/* 437 */       if (benefitOncePayFormDTO.getEic008().doubleValue() != 0.0D) {
/* 438 */         onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 439 */         onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 440 */         if (benefitOncePayFormDTO.getAae140().equals("13")) {
/* 441 */           onceBenefitItemDTO.setAaa036("139805");
/*     */         } else {
/* 443 */           onceBenefitItemDTO.setAaa036("109805");
/*     */         } 
/* 445 */         benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 446 */         onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 447 */         onceBenefitItemDTO.setAae019(benefitOncePayFormDTO.getEic008());
/* 448 */         onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 449 */         onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 450 */         onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 451 */         onceBenefitItemDTO.setEac063(benefitOncePayFormDTO.getEic008());
/* 452 */         onceBenefitList.add(onceBenefitItemDTO);
/*     */       } 
/*     */       
/* 455 */       if (benefitOncePayFormDTO.getEic015().doubleValue() != 0.0D) {
/* 456 */         if (benefitOncePaySaveDTO.getAae140().equals("13")) {
/* 457 */           onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 458 */           onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 459 */           onceBenefitItemDTO.setAaa036("131920");
/* 460 */           benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 461 */           onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 462 */           onceBenefitItemDTO.setAae019(benefitOncePayFormDTO.getEic015());
/* 463 */           onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 464 */           onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 465 */           onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 466 */           onceBenefitItemDTO.setEac063(benefitOncePayFormDTO.getEic015());
/* 467 */           onceBenefitList.add(onceBenefitItemDTO);
/* 468 */         } else if (benefitOncePaySaveDTO.getAae140().equals("16")) {
/* 469 */           onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 470 */           onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 471 */           onceBenefitItemDTO.setAaa036("161920");
/* 472 */           benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 473 */           onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 474 */           onceBenefitItemDTO.setAae019(benefitOncePayFormDTO.getEic015());
/* 475 */           onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 476 */           onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 477 */           onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 478 */           onceBenefitItemDTO.setEac063(benefitOncePayFormDTO.getEic015());
/* 479 */           onceBenefitList.add(onceBenefitItemDTO);
/* 480 */         } else if (benefitOncePaySaveDTO.getAae140().equals("10") && benefitOncePayFormDTO.getAic161().equals("30")) {
/* 481 */           onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 482 */           onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 483 */           onceBenefitItemDTO.setAaa036("101920");
/* 484 */           benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 485 */           onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 486 */           onceBenefitItemDTO.setAae019(benefitOncePayFormDTO.getEic015());
/* 487 */           onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 488 */           onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 489 */           onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 490 */           onceBenefitItemDTO.setEac063(benefitOncePayFormDTO.getEic015());
/* 491 */           onceBenefitList.add(onceBenefitItemDTO);
/* 492 */         } else if (benefitOncePaySaveDTO.getAae140().equals("10") && benefitOncePayFormDTO.getAic161().equals("10")) {
/* 493 */           onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 494 */           onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 495 */           onceBenefitItemDTO.setAaa036("101922");
/* 496 */           benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 497 */           onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 498 */           onceBenefitItemDTO.setAae019(benefitOncePayFormDTO.getEic015());
/* 499 */           onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 500 */           onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 501 */           onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 502 */           onceBenefitItemDTO.setEac063(benefitOncePayFormDTO.getEic015());
/* 503 */           onceBenefitList.add(onceBenefitItemDTO);
/* 504 */         } else if (benefitOncePaySaveDTO.getAae140().equals("10") && !benefitOncePayFormDTO.getAic161().equals("10") && !benefitOncePayFormDTO.getAic161().equals("30")) {
/* 505 */           onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 506 */           onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 507 */           onceBenefitItemDTO.setAaa036("101921");
/* 508 */           benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 509 */           onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 510 */           onceBenefitItemDTO.setAae019(benefitOncePayFormDTO.getEic015());
/* 511 */           onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 512 */           onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 513 */           onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 514 */           onceBenefitItemDTO.setEac063(benefitOncePayFormDTO.getEic015());
/* 515 */           onceBenefitList.add(onceBenefitItemDTO);
/*     */         } else {
/* 517 */           List<BenefitItemDTO> items = benefitOncePayBS.queryAnnuitiesItems(benefitOncePayFormDTO.getAac001(), benefitOncePayFormDTO.getAae140(), 
/* 518 */               benefitOncePayFormDTO.getAae042());
/*     */           
/* 520 */           for (int i = 0; i < items.size(); i++) {
/* 521 */             OnceBenefitItemDTO onceBenefitItemDTO_old = new OnceBenefitItemDTO();
/* 522 */             onceBenefitItemDTO_old.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 523 */             onceBenefitItemDTO_old.setAaa036(((BenefitItemDTO)items.get(i)).getAaa036());
/* 524 */             benefitItemDTO = BenefitPayBS.getFixBenefitItem(((BenefitItemDTO)items.get(i)).getAaa036());
/* 525 */             onceBenefitItemDTO_old.setAaa037(benefitItemDTO.getAaa037());
/* 526 */             onceBenefitItemDTO_old.setAae019(new Double(0.0D));
/* 527 */             onceBenefitItemDTO_old.setAae041(new Long(DateUtil.addMonths(benefitOncePayFormDTO.getAae042().intValue(), 1)));
/* 528 */             onceBenefitItemDTO_old.setAae042(Long.valueOf(Long.parseLong(((BenefitItemDTO)items.get(i)).getAaa037())));
/* 529 */             onceBenefitItemDTO_old.setEac062(new Long(0L));
/* 530 */             onceBenefitItemDTO_old.setEac063(new Double(0.0D));
/* 531 */             onceBenefitList.add(onceBenefitItemDTO_old);
/*     */           } 
/*     */         } 
/*     */       }
/*     */       
/* 536 */       OnceBenefitEventBS onceBenefitEventBS = new OnceBenefitEventBS();
/* 537 */       onceBenefitEventBS.setItems(onceBenefitList);
/*     */       
/* 539 */       OnceBenefitDTO onceBenefitDTO = new OnceBenefitDTO();
/* 540 */       BeanUtil.propertyCopy(benefitOncePaySaveDTO, onceBenefitDTO);
/* 541 */       onceBenefitDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 542 */       onceBenefitDTO.setEae003(benefitOncePaySaveDTO.getAae140());
/* 543 */       onceBenefitEventBS.setOnceBenefitDTO(onceBenefitDTO);
/* 544 */       onceBenefitEventBS.save();
/* 545 */       onceBenefitEventBS.audit();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 554 */     AuditManager.addAudit(aaz002);
/*     */ 
/*     */     
/* 557 */     if (benefitOncePayFormDTO.getAae145().trim().equals("21") && benefitOncePayFormDTO.getEac044().equals("05") && benefitOncePayFormDTO.getParam1().equals("RTTRMT_CALC_CORP")) {
/*     */       
/* 559 */       System.out.println("aaaaaaaaaaaaaaaaaaaaaaaa");
/* 560 */       PrintManager.addBillPrint("JX02010069", "", "YWRZID " + aaz002, false, 1);
/* 561 */       PrintManager.addBillPrint("JX02010070", "", "YWRZID " + aaz002, false, 2);
/* 562 */       PrintManager.addBillPrint("JX02010071", "", "YWRZID " + aaz002, false, 3);
/*     */     } 
/*     */     
/* 565 */     if (benefitOncePayFormDTO.getAae145().trim().equals("21") && benefitOncePayFormDTO.getEac044().equals("05") && benefitOncePayFormDTO.getParam1().equals("RTTRMT_CALC_GOV")) {
/*     */ 
/*     */       
/* 568 */       PrintManager.addBillPrint("JX02010037", "", "YWRZID " + aaz002, false, 1);
/* 569 */       PrintManager.addBillPrint("JX02010038", "", "YWRZID " + aaz002, false, 2);
/* 570 */       PrintManager.addBillPrint("JX02010039", "", "YWRZID " + aaz002, false, 3);
/*     */     } 
/*     */ 
/*     */     
/* 574 */     if (benefitOncePayFormDTO.getParam1().equals("RTTRMT_CALC_CORP_ONCEPAY")) {
/* 575 */       PrintManager.addBillPrint("JX01051601", "", " AAC001 " + benefitOncePayFormDTO.getAac001() + " GRCBID " + benefitOncePayFormDTO.getAaz159(), true, 1);
/* 576 */       PrintManager.addBillPrint("JX01051602", "", " AAC001 " + benefitOncePayFormDTO.getAac001() + " GRCBID " + benefitOncePayFormDTO.getAaz159(), true, 1);
/* 577 */       PrintManager.addBillPrint("JX01051603", "", " AAC001 " + benefitOncePayFormDTO.getAac001() + " GRCBID " + benefitOncePayFormDTO.getAaz159(), true, 1);
/*     */     } 
/*     */ 
/*     */     
/* 581 */     return aaz002;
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
/* 593 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 615 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\benefitoncepaycaldead\BenefitOncePayCalDeadVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
