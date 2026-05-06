/*     */ package WEB.com.insigma.siis.local.module.oldagemgmt.terminationpayment;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.print.PrintManager;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.odin.framework.util.DateUtil;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.AccoutPublicBS;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.MedCollectApplyDTO;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.OldageAccountBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ArchiveregDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.InsureEventDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PeopleInsuranceDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonInsureCheckBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelInsuranceBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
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
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ic30;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.dependant.bs.BenefitOncePayDTO;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.PersonnelCollectBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.bs.MedicalAccountBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.bs.MedicalCommonBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.ArchiveInsureDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitCalculateDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitOncePayBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitOncePaySaveDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitOncePay_1BS;
/*     */ import com.insigma.siis.local.business.oldage.bs.TerminationPaymentBS;
/*     */ import com.insigma.siis.local.module.oldagemgmt.terminationpayment.TerminationPaymentCalcDTO;
/*     */ import com.insigma.siis.local.module.oldagemgmt.terminationpayment.TerminationPaymentFormDTO;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.KeyAndValueDTO;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class TerminationPaymentVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<KeyAndValueDTO<String, String>> findEac044() throws AppException {
/*  67 */     return (new BenefitOncePayBS()).getEac044();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void selectIc30(String aac001) throws AppException {
/*  73 */     (new TerminationPaymentBS()).selectIc30(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean checkPersonIsOldageTransferOrNot(Long aac001) throws AppException {
/*  82 */     PersonInsureCheckBS checkBs = new PersonInsureCheckBS();
/*  83 */     if (!checkBs.checkOldInsureIsTerminateOrNot(aac001)) {
/*  84 */       throw new AppException("璇ヤ汉鍛樺吇鑰佹湭缁堟锛屾棤娉曞仛涓€娆℃€ф敮浠橈紒");
/*     */     }
/*  86 */     PersonnelInsuranceBS insureBs = new PersonnelInsuranceBS();
/*  87 */     List<ArchiveregDTO.ArchiveInsurePara> ac02Lst = insureBs.getPersonnelInsuranceInfo(aac001, "4", "3", "10");
/*  88 */     if (ac02Lst.size() == 0) {
/*  89 */       ac02Lst = insureBs.getPersonnelInsuranceInfo(aac001, "4", "3", "11");
/*     */     }
/*  91 */     String aaa121 = null;
/*  92 */     for (int i = 0; i < ac02Lst.size(); i++) {
/*  93 */       ArchiveregDTO.ArchiveInsurePara p = ac02Lst.get(i);
/*  94 */       if (p.getAae140().equalsIgnoreCase("10")) {
/*  95 */         aaa121 = "A20027";
/*     */         break;
/*     */       } 
/*  98 */       if (p.getAae140().equalsIgnoreCase("11")) {
/*  99 */         aaa121 = "A20028";
/*     */         break;
/*     */       } 
/*     */     } 
/* 103 */     if (!AuditingBS.checkPersonAuditingIsDoneOrNot(aac001, "ic03", aaa121).booleanValue()) {
/* 104 */       throw new AppException("璇ヤ汉鍛樺凡缁忓仛杩囧吇鑰佸紓鍦拌浆鍑虹敵璇凤紝浣嗘湭瀹℃牳锛岃鍘诲鏍哥獥鍙ｏ紒");
/*     */     }
/* 106 */     AccoutPublicBS bs = new AccoutPublicBS();
/* 107 */     return bs.checkPersonIsOldageTransferOrNot(aac001, "4", "3", "out");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public KeyAndValueDTO<Double, Long> getCalcAvgWageIndex(Long aac001, Long aae042, String eac044) throws AppException {
/* 117 */     UnitsPublicBS bs = new UnitsPublicBS();
/* 118 */     return bs.getCalcAvgWageIndex(aac001, aae042, eac044);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getEad184(Long aac001) throws AppException {
/* 128 */     return (new BenefitOncePayBS()).getEad184(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BankAccountInfoDTO getBankAccountInfo(Long aaz001) throws AppException {
/* 138 */     return BankAccountInfoBS.getBankAccountInfo(aaz001, "210");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BankAccountInfoDTO getBankAccountInfo1(Long aaz001) throws AppException {
/* 148 */     return BankAccountInfoBS.getBankAccountInfo(aaz001, "211");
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
/*     */   public ArchiveInsureDTO checkJoinInsurance(Long aac001, String param1) throws AppException {
/* 161 */     ArchiveInsureDTO archiveInsureDTO = new ArchiveInsureDTO();
/* 162 */     PersonnelCollectBS personnelCollectBS = new PersonnelCollectBS();
/* 163 */     PeopleInsuranceDTO personelDto = null;
/* 164 */     if (param1.equals("RTTRMT_CALC_CORP")) {
/* 165 */       personelDto = personnelCollectBS.getPersonInsureInfoByStatus4((new BenefitOncePayBS()).getAaz159(aac001));
/* 166 */     } else if (param1.equals("RTTRMT_CALC_GOV")) {
/* 167 */       personelDto = personnelCollectBS.getPersonInsureInfoByStatus1(aac001, "11");
/* 168 */     } else if (param1.equals("RTTRMT_CALC_CORP_ONCEPAY")) {
/* 169 */       personelDto = personnelCollectBS.getPersonInsureInfoBy(aac001);
/* 170 */       if (!personelDto.getEac070().equals("0")) {
/* 171 */         throw new AppException("璇ヤ汉鍛樼殑浜彈寰呴亣鐘舵€佷笉鏄湪鑱岀姸鎬侊紒");
/*     */       }
/* 173 */       if (personelDto.getEac070().equals("0") && !personelDto.getAac008().equals("4")) {
/* 174 */         throw new AppException("璇峰厛鍔炵悊浜哄憳缁堟涓氬姟锛?);
/*     */       }
/*     */     } else {
/* 177 */       throw new AppException("缁堟鏀粯涓氬姟绫诲瀷璁剧疆涓嶆纭紒");
/*     */     } 
/*     */     
/* 180 */     if (param1.equals("RTTRMT_CALC_CORP") || param1.equals("RTTRMT_CALC_GOV")) {
/* 181 */       if (!personelDto.getEac070().equals("2") && !personelDto.getEac070().equals("4")) {
/* 182 */         throw new AppException("璇ヤ汉鍛樼殑浜彈寰呴亣鐘舵€佷笉鏄€€浼戞垨閫€鑱岀姸鎬侊紒");
/*     */       }
/* 184 */       if ((personelDto.getEac070().equals("2") || personelDto.getEac070().equals("4")) && personelDto.getAac008().equals("4")) {
/* 185 */         throw new AppException("璇ヤ汉鍛樺凡缁忕粓姝紒");
/*     */       }
/* 187 */       (new BenefitOncePayBS()).checkNewRetire(aac001);
/*     */     } 
/*     */     
/* 190 */     BeanUtil.propertyCopy(personelDto, archiveInsureDTO);
/* 191 */     archiveInsureDTO.setAaz001(((Ac20ac25)personelDto.getAc20List().get(0)).getAaz001());
/* 192 */     archiveInsureDTO.setAac001(aac001);
/*     */     
/* 194 */     if (archiveInsureDTO.getEac070().equals("2") || personelDto.getEac070().equals("4")) {
/* 195 */       archiveInsureDTO = (new BenefitOncePayBS()).getAic161(archiveInsureDTO);
/*     */     }
/*     */     
/* 198 */     if (param1.equals("RTTRMT_CALC_CORP")) {
/* 199 */       if (!BenefitPublicBS.isUserArea(archiveInsureDTO.getAaz001())) {
/* 200 */         throw new AppException("鎮ㄦ病鏈夎鍗曚綅鐨勬搷浣滄潈闄愶紒");
/*     */       }
/* 202 */     } else if (param1.equals("RTTRMT_CALC_GOV") && 
/* 203 */       !BenefitPublicBS.isUserAreaSYYL(archiveInsureDTO.getAaz001())) {
/* 204 */       throw new AppException("鎮ㄦ病鏈夎鍗曚綅鐨勬搷浣滄潈闄愶紒");
/*     */     } 
/*     */ 
/*     */     
/* 208 */     Long eie999 = null;
/*     */     
/* 210 */     if (param1.equals("RTTRMT_CALC_CORP")) {
/* 211 */       eie999 = (new BenefitOncePayBS()).getAaz159s(aac001);
/*     */     }
/*     */     
/* 214 */     archiveInsureDTO.setEie999(eie999);
/*     */ 
/*     */     
/* 217 */     String aae140 = "";
/* 218 */     if (param1.equals("RTTRMT_CALC_CORP")) {
/* 219 */       aae140 = "10";
/* 220 */     } else if (param1.equals("RTTRMT_CALC_GOV")) {
/* 221 */       aae140 = "11";
/* 222 */     } else if (param1.equals("RTTRMT_CALC_CORP_ONCEPAY")) {
/* 223 */       aae140 = "";
/*     */     } else {
/* 225 */       throw new AppException("缁堟鏀粯涓氬姟绫诲瀷璁剧疆涓嶆纭紒");
/*     */     } 
/* 227 */     HBSession sess = HBUtil.getHBSession();
/* 228 */     CommonQueryBS query = new CommonQueryBS();
/* 229 */     query.setConnection(sess.connection());
/* 230 */     String sql = "select to_char(eic022) eic022 from ic10 where aac001=" + aac001 + " and aae140='" + aae140 + "'";
/* 231 */     query.setQuerySQL(sql);
/* 232 */     Vector<?> vector = query.query();
/* 233 */     Iterator<?> iterator = vector.iterator();
/* 234 */     if (iterator != null)
/*     */     {
/* 236 */       while (iterator.hasNext()) {
/*     */         
/* 238 */         HashMap tmp = (HashMap)iterator.next();
/* 239 */         Long eic022 = Long.valueOf(Long.parseLong(tmp.get("eic022").toString()));
/* 240 */         archiveInsureDTO.setEic022(eic022);
/*     */       } 
/*     */     }
/* 243 */     List<Ic30> li_ic30 = sess.createQuery("from Ic30 where aac001=" + aac001).list();
/* 244 */     if (li_ic30.size() > 0) {
/* 245 */       archiveInsureDTO.setErr("0");
/*     */     }
/* 247 */     return archiveInsureDTO;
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
/* 261 */     BenefitCalculateDTO benefitCalculateDTO = new BenefitCalculateDTO();
/* 262 */     benefitCalculateDTO.setAac001(aac001);
/* 263 */     benefitCalculateDTO.setAaz159(aaz159);
/*     */     
/* 265 */     BenefitOncePayBS benefitOncePayBS = new BenefitOncePayBS();
/* 266 */     benefitOncePayBS.checkAlreadyConfirm(benefitCalculateDTO);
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
/*     */   public BenefitCalculateDTO calculateBenefit(TerminationPaymentCalcDTO terminationPaymentCalcDTO) throws AppException {
/* 284 */     if ((terminationPaymentCalcDTO.getEac070().equals("2") || terminationPaymentCalcDTO.getEac070().equals("4")) && (
/* 285 */       terminationPaymentCalcDTO.getAae140().equals("10") || terminationPaymentCalcDTO.getAae140().equals("11"))) {
/* 286 */       OldageAccountBS.calculatertOldAgeAccount(terminationPaymentCalcDTO.getAaz159(), terminationPaymentCalcDTO.getAae042(), "2");
/*     */     }
/*     */     
/* 289 */     BenefitCalculateDTO benefitCalculateDTO = new BenefitCalculateDTO();
/* 290 */     BeanUtil.propertyCopy(terminationPaymentCalcDTO, benefitCalculateDTO);
/*     */     
/* 292 */     BenefitOncePay_1BS benefitOncePayBS = new BenefitOncePay_1BS();
/* 293 */     return benefitOncePayBS.calculateBenefit(benefitCalculateDTO);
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
/*     */   public Long save(TerminationPaymentFormDTO terminationPaymentFormDTO) throws AppException {
/* 309 */     Long aaz002 = null;
/* 310 */     if (terminationPaymentFormDTO.getAae140().equals("11")) {
/* 311 */       aaz002 = BusinessLogBS.initializeBusLog("I10014", "2");
/*     */     } else {
/* 313 */       aaz002 = BusinessLogBS.initializeBusLog("I10009", "2");
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 318 */     SysCal syscal = new SysCal();
/*     */     
/* 320 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "IC05");
/* 321 */     BenefitOncePayBS benefitOncePayBS = new BenefitOncePayBS();
/*     */     
/* 323 */     if (terminationPaymentFormDTO.getEac044().equals("05") || terminationPaymentFormDTO.getEac044().equals("06") || 
/* 324 */       terminationPaymentFormDTO.getEac044().equals("11") || terminationPaymentFormDTO.getEac044().equals("12")) {
/* 325 */       BenefitChangeDTO benefitChangeDTO = new BenefitChangeDTO();
/* 326 */       BeanUtil.propertyCopy(terminationPaymentFormDTO, benefitChangeDTO);
/* 327 */       benefitChangeDTO.setAaz002(aaz002);
/* 328 */       benefitChangeDTO.setAaz308(aaz308);
/* 329 */       benefitChangeDTO.setAae002(syscal.getPyym());
/* 330 */       benefitChangeDTO.setEae003(terminationPaymentFormDTO.getAae140());
/* 331 */       benefitChangeDTO.setEac059("1003");
/* 332 */       if (terminationPaymentFormDTO.getEac044().equals("05")) {
/* 333 */         benefitChangeDTO.setEac060("100301");
/* 334 */       } else if (terminationPaymentFormDTO.getEac044().equals("06")) {
/* 335 */         benefitChangeDTO.setEac060("100302");
/* 336 */       } else if (terminationPaymentFormDTO.getEac044().equals("12")) {
/* 337 */         benefitChangeDTO.setEac060("100303");
/*     */       } else {
/* 339 */         benefitChangeDTO.setEac060("100304");
/*     */       } 
/* 341 */       benefitChangeDTO.setEac061(terminationPaymentFormDTO.getAae042());
/* 342 */       benefitOncePayBS.setBenefitChangeDTO(benefitChangeDTO);
/*     */     } 
/*     */     
/* 345 */     BenefitOncePaySaveDTO benefitOncePaySaveDTO = new BenefitOncePaySaveDTO();
/* 346 */     benefitOncePaySaveDTO.setAaz002(aaz002);
/* 347 */     benefitOncePaySaveDTO.setAaz308(aaz308);
/* 348 */     benefitOncePaySaveDTO.setAae002(syscal.getPyym());
/*     */     
/* 350 */     CopyIgnoreProperty.copy(terminationPaymentFormDTO, benefitOncePaySaveDTO);
/* 351 */     benefitOncePaySaveDTO.setEic014(terminationPaymentFormDTO.getEic300());
/*     */ 
/*     */     
/* 354 */     benefitOncePaySaveDTO.setEae009(new Long(0L));
/*     */ 
/*     */     
/* 357 */     benefitOncePayBS.setBenefitOncePaySaveDTO(benefitOncePaySaveDTO);
/*     */ 
/*     */     
/* 360 */     benefitOncePayBS.save();
/*     */     
/* 362 */     if (!terminationPaymentFormDTO.getEac044().equals("06") && 
/* 363 */       !terminationPaymentFormDTO.getEac044().equals("11") && !terminationPaymentFormDTO.getEac044().equals("12")) {
/*     */       
/* 365 */       long one_benefit_aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD1").longValue();
/*     */       
/* 367 */       List<OnceBenefitItemDTO> onceBenefitList = new ArrayList<OnceBenefitItemDTO>();
/*     */       
/* 369 */       BenefitItemDTO benefitItemDTO = null;
/* 370 */       OnceBenefitItemDTO onceBenefitItemDTO = null;
/*     */ 
/*     */       
/* 373 */       if (terminationPaymentFormDTO.getAic249().doubleValue() != 0.0D) {
/* 374 */         onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 375 */         onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 376 */         if (terminationPaymentFormDTO.getEac044().equals("05") || terminationPaymentFormDTO.getEac044().equals("06")) {
/* 377 */           if (terminationPaymentFormDTO.getAae140().equals("11")) {
/* 378 */             onceBenefitItemDTO.setAaa036("111330");
/* 379 */           } else if (terminationPaymentFormDTO.getAae140().equals("13")) {
/* 380 */             onceBenefitItemDTO.setAaa036("131930");
/* 381 */           } else if (terminationPaymentFormDTO.getAae140().equals("16")) {
/* 382 */             onceBenefitItemDTO.setAaa036("161930");
/*     */           } else {
/* 384 */             onceBenefitItemDTO.setAaa036("101930");
/*     */           }
/*     */         
/* 387 */         } else if (terminationPaymentFormDTO.getAae140().equals("11")) {
/* 388 */           onceBenefitItemDTO.setAaa036("111330");
/* 389 */         } else if (terminationPaymentFormDTO.getAae140().equals("13")) {
/* 390 */           onceBenefitItemDTO.setAaa036("131930");
/* 391 */         } else if (terminationPaymentFormDTO.getAae140().equals("16")) {
/* 392 */           onceBenefitItemDTO.setAaa036("161930");
/*     */         } else {
/* 394 */           onceBenefitItemDTO.setAaa036("109010");
/*     */         } 
/*     */         
/* 397 */         benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 398 */         onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 399 */         onceBenefitItemDTO.setAae019(terminationPaymentFormDTO.getAic249());
/* 400 */         onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 401 */         onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 402 */         onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 403 */         onceBenefitItemDTO.setEac063(terminationPaymentFormDTO.getAic249());
/* 404 */         onceBenefitList.add(onceBenefitItemDTO);
/*     */       } 
/*     */       
/* 407 */       if (terminationPaymentFormDTO.getAic250().doubleValue() != 0.0D) {
/* 408 */         onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 409 */         onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 410 */         if (terminationPaymentFormDTO.getEac044().equals("05") || terminationPaymentFormDTO.getEac044().equals("06")) {
/* 411 */           if (terminationPaymentFormDTO.getAae140().equals("11")) {
/* 412 */             onceBenefitItemDTO.setAaa036("111340");
/* 413 */           } else if (terminationPaymentFormDTO.getAae140().equals("13")) {
/* 414 */             onceBenefitItemDTO.setAaa036("131930");
/* 415 */           } else if (terminationPaymentFormDTO.getAae140().equals("16")) {
/* 416 */             onceBenefitItemDTO.setAaa036("161930");
/*     */           } else {
/* 418 */             onceBenefitItemDTO.setAaa036("101940");
/*     */           }
/*     */         
/* 421 */         } else if (terminationPaymentFormDTO.getAae140().equals("11")) {
/* 422 */           onceBenefitItemDTO.setAaa036("111340");
/* 423 */         } else if (terminationPaymentFormDTO.getAae140().equals("13")) {
/* 424 */           onceBenefitItemDTO.setAaa036("131930");
/* 425 */         } else if (terminationPaymentFormDTO.getAae140().equals("16")) {
/* 426 */           onceBenefitItemDTO.setAaa036("161930");
/*     */         } else {
/* 428 */           onceBenefitItemDTO.setAaa036("109020");
/*     */         } 
/*     */         
/* 431 */         benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 432 */         onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 433 */         onceBenefitItemDTO.setAae019(terminationPaymentFormDTO.getAic250());
/* 434 */         onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 435 */         onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 436 */         onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 437 */         onceBenefitItemDTO.setEac063(terminationPaymentFormDTO.getAic250());
/* 438 */         onceBenefitList.add(onceBenefitItemDTO);
/*     */       } 
/*     */       
/* 441 */       if (terminationPaymentFormDTO.getEic007().doubleValue() != 0.0D) {
/* 442 */         onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 443 */         onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 444 */         if (terminationPaymentFormDTO.getEac044().equals("05") || terminationPaymentFormDTO.getEac044().equals("06")) {
/* 445 */           if (terminationPaymentFormDTO.getAae140().equals("11")) {
/* 446 */             onceBenefitItemDTO.setAaa036("111320");
/* 447 */           } else if (terminationPaymentFormDTO.getAae140().equals("13")) {
/* 448 */             onceBenefitItemDTO.setAaa036("139030");
/* 449 */           } else if (terminationPaymentFormDTO.getAae140().equals("16")) {
/* 450 */             onceBenefitItemDTO.setAaa036("169030");
/*     */           } else {
/* 452 */             onceBenefitItemDTO.setAaa036("109030");
/*     */           }
/*     */         
/* 455 */         } else if (terminationPaymentFormDTO.getAae140().equals("11")) {
/* 456 */           onceBenefitItemDTO.setAaa036("111320");
/* 457 */         } else if (terminationPaymentFormDTO.getAae140().equals("13")) {
/* 458 */           onceBenefitItemDTO.setAaa036("139030");
/* 459 */         } else if (terminationPaymentFormDTO.getAae140().equals("16")) {
/* 460 */           onceBenefitItemDTO.setAaa036("169030");
/*     */         } else {
/* 462 */           onceBenefitItemDTO.setAaa036("109031");
/*     */         } 
/*     */         
/* 465 */         benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 466 */         onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 467 */         onceBenefitItemDTO.setAae019(terminationPaymentFormDTO.getEic007());
/* 468 */         onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 469 */         onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 470 */         onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 471 */         onceBenefitItemDTO.setEac063(terminationPaymentFormDTO.getEic007());
/* 472 */         onceBenefitList.add(onceBenefitItemDTO);
/*     */       } 
/*     */ 
/*     */       
/* 476 */       if (terminationPaymentFormDTO.getEic300().doubleValue() != 0.0D) {
/* 477 */         onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 478 */         onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 479 */         if (terminationPaymentFormDTO.getAae140().equals("11")) {
/* 480 */           onceBenefitItemDTO.setAaa036("119060");
/*     */         } else {
/* 482 */           onceBenefitItemDTO.setAaa036("109060");
/*     */         } 
/* 484 */         benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 485 */         onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 486 */         onceBenefitItemDTO.setAae019(terminationPaymentFormDTO.getEic300());
/* 487 */         onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 488 */         onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 489 */         onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 490 */         onceBenefitItemDTO.setEac063(terminationPaymentFormDTO.getEic300());
/* 491 */         onceBenefitList.add(onceBenefitItemDTO);
/*     */       } 
/*     */       
/* 494 */       if (terminationPaymentFormDTO.getAic251().doubleValue() != 0.0D) {
/* 495 */         onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 496 */         onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 497 */         onceBenefitItemDTO.setAaa036("111803");
/* 498 */         benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 499 */         onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 500 */         onceBenefitItemDTO.setAae019(terminationPaymentFormDTO.getAic251());
/* 501 */         onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 502 */         onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 503 */         onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 504 */         onceBenefitItemDTO.setEac063(terminationPaymentFormDTO.getAic251());
/* 505 */         onceBenefitList.add(onceBenefitItemDTO);
/*     */       } 
/*     */ 
/*     */       
/* 509 */       if (terminationPaymentFormDTO.getEic008().doubleValue() != 0.0D) {
/* 510 */         onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 511 */         onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 512 */         if (terminationPaymentFormDTO.getAae140().equals("13")) {
/* 513 */           onceBenefitItemDTO.setAaa036("139805");
/*     */         } else {
/* 515 */           onceBenefitItemDTO.setAaa036("109805");
/*     */         } 
/* 517 */         benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 518 */         onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 519 */         onceBenefitItemDTO.setAae019(terminationPaymentFormDTO.getEic008());
/* 520 */         onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 521 */         onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 522 */         onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 523 */         onceBenefitItemDTO.setEac063(terminationPaymentFormDTO.getEic008());
/* 524 */         onceBenefitList.add(onceBenefitItemDTO);
/*     */       } 
/*     */       
/* 527 */       if (terminationPaymentFormDTO.getEic015().doubleValue() != 0.0D) {
/* 528 */         if (benefitOncePaySaveDTO.getAae140().equals("13")) {
/* 529 */           onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 530 */           onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 531 */           onceBenefitItemDTO.setAaa036("131920");
/* 532 */           benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 533 */           onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 534 */           onceBenefitItemDTO.setAae019(terminationPaymentFormDTO.getEic015());
/* 535 */           onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 536 */           onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 537 */           onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 538 */           onceBenefitItemDTO.setEac063(terminationPaymentFormDTO.getEic015());
/* 539 */           onceBenefitList.add(onceBenefitItemDTO);
/* 540 */         } else if (benefitOncePaySaveDTO.getAae140().equals("16")) {
/* 541 */           onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 542 */           onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 543 */           onceBenefitItemDTO.setAaa036("161920");
/* 544 */           benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 545 */           onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 546 */           onceBenefitItemDTO.setAae019(terminationPaymentFormDTO.getEic015());
/* 547 */           onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 548 */           onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 549 */           onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 550 */           onceBenefitItemDTO.setEac063(terminationPaymentFormDTO.getEic015());
/* 551 */           onceBenefitList.add(onceBenefitItemDTO);
/* 552 */         } else if (benefitOncePaySaveDTO.getAae140().equals("10") && terminationPaymentFormDTO.getAic161().equals("30")) {
/* 553 */           onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 554 */           onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 555 */           onceBenefitItemDTO.setAaa036("101920");
/* 556 */           benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 557 */           onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 558 */           onceBenefitItemDTO.setAae019(terminationPaymentFormDTO.getEic015());
/* 559 */           onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 560 */           onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 561 */           onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 562 */           onceBenefitItemDTO.setEac063(terminationPaymentFormDTO.getEic015());
/* 563 */           onceBenefitList.add(onceBenefitItemDTO);
/* 564 */         } else if (benefitOncePaySaveDTO.getAae140().equals("10") && terminationPaymentFormDTO.getAic161().equals("10")) {
/* 565 */           onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 566 */           onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 567 */           onceBenefitItemDTO.setAaa036("101922");
/* 568 */           benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 569 */           onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 570 */           onceBenefitItemDTO.setAae019(terminationPaymentFormDTO.getEic015());
/* 571 */           onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 572 */           onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 573 */           onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 574 */           onceBenefitItemDTO.setEac063(terminationPaymentFormDTO.getEic015());
/* 575 */           onceBenefitList.add(onceBenefitItemDTO);
/* 576 */         } else if (benefitOncePaySaveDTO.getAae140().equals("10") && !terminationPaymentFormDTO.getAic161().equals("10") && !terminationPaymentFormDTO.getAic161().equals("30")) {
/* 577 */           onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 578 */           onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 579 */           onceBenefitItemDTO.setAaa036("101921");
/* 580 */           benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 581 */           onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 582 */           onceBenefitItemDTO.setAae019(terminationPaymentFormDTO.getEic015());
/* 583 */           onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 584 */           onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 585 */           onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 586 */           onceBenefitItemDTO.setEac063(terminationPaymentFormDTO.getEic015());
/* 587 */           onceBenefitList.add(onceBenefitItemDTO);
/*     */         } else {
/* 589 */           List<BenefitItemDTO> items = benefitOncePayBS.queryAnnuitiesItems(terminationPaymentFormDTO.getAac001(), terminationPaymentFormDTO.getAae140(), 
/* 590 */               terminationPaymentFormDTO.getAae042());
/*     */           
/* 592 */           for (int i = 0; i < items.size(); i++) {
/* 593 */             OnceBenefitItemDTO onceBenefitItemDTO_old = new OnceBenefitItemDTO();
/* 594 */             onceBenefitItemDTO_old.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 595 */             onceBenefitItemDTO_old.setAaa036(((BenefitItemDTO)items.get(i)).getAaa036());
/* 596 */             benefitItemDTO = BenefitPayBS.getFixBenefitItem(((BenefitItemDTO)items.get(i)).getAaa036());
/* 597 */             onceBenefitItemDTO_old.setAaa037(benefitItemDTO.getAaa037());
/* 598 */             onceBenefitItemDTO_old.setAae019(new Double(0.0D));
/* 599 */             onceBenefitItemDTO_old.setAae041(new Long(DateUtil.addMonths(terminationPaymentFormDTO.getAae042().intValue(), 1)));
/* 600 */             onceBenefitItemDTO_old.setAae042(Long.valueOf(Long.parseLong(((BenefitItemDTO)items.get(i)).getAaa037())));
/* 601 */             onceBenefitItemDTO_old.setEac062(new Long(0L));
/* 602 */             onceBenefitItemDTO_old.setEac063(new Double(0.0D));
/* 603 */             onceBenefitList.add(onceBenefitItemDTO_old);
/*     */           } 
/*     */         } 
/*     */       }
/*     */       
/* 608 */       OnceBenefitEventBS onceBenefitEventBS = new OnceBenefitEventBS();
/* 609 */       onceBenefitEventBS.setItems(onceBenefitList);
/*     */       
/* 611 */       OnceBenefitDTO onceBenefitDTO = new OnceBenefitDTO();
/* 612 */       BeanUtil.propertyCopy(benefitOncePaySaveDTO, onceBenefitDTO);
/* 613 */       onceBenefitDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 614 */       onceBenefitDTO.setEae003(benefitOncePaySaveDTO.getAae140());
/* 615 */       onceBenefitEventBS.setOnceBenefitDTO(onceBenefitDTO);
/* 616 */       onceBenefitEventBS.save();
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 651 */     AuditManager.addAudit(aaz002);
/* 652 */     System.out.println(aaz002);
/*     */     
/* 654 */     if (terminationPaymentFormDTO.getAae145().trim().equals("21") && terminationPaymentFormDTO.getEac044().equals("05") && terminationPaymentFormDTO.getParam1().equals("RTTRMT_CALC_CORP"))
/*     */     {
/* 656 */       if (terminationPaymentFormDTO.getFlag2() != null && terminationPaymentFormDTO.getFlag2().equals("1")) {
/* 657 */         PrintManager.addBillPrint("JX02010101", "", "YWRZID " + aaz002, false, 1);
/* 658 */         PrintManager.addBillPrint("JX02010102", "", "YWRZID " + aaz002, false, 2);
/* 659 */         PrintManager.addBillPrint("JX02010103", "", "YWRZID " + aaz002, false, 3);
/*     */       } else {
/* 661 */         PrintManager.addBillPrint("JX02010004", "", "YWRZID " + aaz002, false, 1);
/* 662 */         PrintManager.addBillPrint("JX02010013", "", "YWRZID " + aaz002, false, 2);
/* 663 */         PrintManager.addBillPrint("JX02010014", "", "YWRZID " + aaz002, false, 3);
/*     */       } 
/*     */     }
/* 666 */     if (terminationPaymentFormDTO.getAae145().trim().equals("21") && terminationPaymentFormDTO.getEac044().equals("05") && terminationPaymentFormDTO.getParam1().equals("RTTRMT_CALC_GOV")) {
/*     */ 
/*     */       
/* 669 */       PrintManager.addBillPrint("JX02010037", "", "YWRZID " + aaz002, false, 1);
/* 670 */       PrintManager.addBillPrint("JX02010038", "", "YWRZID " + aaz002, false, 2);
/* 671 */       PrintManager.addBillPrint("JX02010039", "", "YWRZID " + aaz002, false, 3);
/*     */     } 
/*     */ 
/*     */     
/* 675 */     if (terminationPaymentFormDTO.getParam1().equals("RTTRMT_CALC_CORP_ONCEPAY")) {
/* 676 */       PrintManager.addBillPrint("JX01051601", "", " AAC001 " + terminationPaymentFormDTO.getAac001() + " GRCBID " + terminationPaymentFormDTO.getAaz159(), true, 1);
/* 677 */       PrintManager.addBillPrint("JX01051602", "", " AAC001 " + terminationPaymentFormDTO.getAac001() + " GRCBID " + terminationPaymentFormDTO.getAaz159(), true, 1);
/* 678 */       PrintManager.addBillPrint("JX01051603", "", " AAC001 " + terminationPaymentFormDTO.getAac001() + " GRCBID " + terminationPaymentFormDTO.getAaz159(), true, 1);
/*     */     } 
/*     */     
/* 681 */     BankAccountInfoBS.setInsureStateIsTerminate1(benefitOncePaySaveDTO.getAac001(), benefitOncePaySaveDTO.getAaz308(), benefitOncePaySaveDTO.getAaz002());
/*     */     try {
/* 683 */       MedicalCommonBS.getChangeQualification(
/* 684 */           String.valueOf(benefitOncePaySaveDTO.getAac001()), "4", "0", "0", 
/* 685 */           "0", "0", HBUtil.getSysdate(), 
/* 686 */           SysUtil.getCacheCurrentUser().getUser().getUsername(), Long.valueOf(0L));
/* 687 */     } catch (Exception e) {
/* 688 */       if (e instanceof AppException) {
/* 689 */         throw (AppException)e;
/*     */       }
/* 691 */       throw new AppException("鍖讳繚寰呴亣缁堟澶辫触!", e);
/*     */     } 
/*     */     
/* 694 */     return aaz002;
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
/* 706 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 737 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean checkUnemploy(Long aac001) throws AppException {
/* 748 */     BenefitOncePayBS benefitOncePayBS = new BenefitOncePayBS();
/* 749 */     return benefitOncePayBS.checkUnemploy(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public InsureEventDTO getInsureEventInfoFromAc05(Long aac001) throws AppException {
/* 760 */     if (!AuditingBS.checkPersonAuditingIsDoneOrNot(aac001, "ac94", "A20043").booleanValue()) {
/* 761 */       throw new AppException("璇ヤ汉鍛樺凡缁忓仛杩囧尰淇濅釜浜鸿处鎴锋彁鐜扮敵璇凤紝浣嗘湭瀹℃牳锛岃鍘诲鏍哥獥鍙ｏ紒");
/*     */     }
/* 763 */     AccoutPublicBS accountBs = new AccoutPublicBS();
/* 764 */     if (accountBs.checkPersonIsMedicalTransferOrNot(aac001, "4", "3", "out2").booleanValue()) {
/* 765 */       throw new AppException("璇ヤ汉鍛樺凡缁忓仛杩囧尰淇濇彁鐜帮紒");
/*     */     }
/* 767 */     PersonPublicBS bs = new PersonPublicBS();
/* 768 */     return bs.getInsureEventInfoFromAc05_2(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<KeyAndValueDTO> getAae140KeyAndValue(Long aac001) throws AppException {
/* 779 */     PersonPublicBS bs = new PersonPublicBS();
/* 780 */     AccoutPublicBS accoutBs = new AccoutPublicBS();
/* 781 */     List<KeyAndValueDTO> keyLst = new ArrayList<KeyAndValueDTO>();
/*     */ 
/*     */     
/* 784 */     Long aaz159 = null;
/* 785 */     HBSession sess = HBUtil.getHBSession();
/* 786 */     CommonQueryBS query = new CommonQueryBS();
/* 787 */     query.setConnection(sess.connection());
/* 788 */     query.setQuerySQL("select * from V_Ac02 a where a.aac001=" + aac001 + "  and a.aae140 ='20'  ");
/* 789 */     Vector<?> vector = query.query();
/* 790 */     Iterator<?> iterator = vector.iterator();
/* 791 */     List<Ac02> ac02Lst = new ArrayList<Ac02>();
/* 792 */     while (iterator.hasNext()) {
/*     */       
/* 794 */       HashMap tmp = (HashMap)iterator.next();
/* 795 */       Ac02 ac02 = new Ac02();
/* 796 */       CopyIgnoreProperty.copyHashMap(tmp, ac02);
/* 797 */       ac02Lst.add(ac02);
/*     */     } 
/* 799 */     if (ac02Lst.size() > 0) {
/* 800 */       aaz159 = ((Ac02)ac02Lst.get(0)).getAaz159();
/*     */     }
/*     */ 
/*     */     
/* 804 */     List<KeyAndValueDTO> keyLst1 = new ArrayList<KeyAndValueDTO>();
/* 805 */     List<KeyAndValueDTO> keyLst2 = new ArrayList<KeyAndValueDTO>();
/* 806 */     List<KeyAndValueDTO> keyLst3 = new ArrayList<KeyAndValueDTO>();
/* 807 */     if (aaz159 != null) {
/* 808 */       keyLst1 = bs.getAae140KeyAndValueOther(aaz159);
/*     */     }
/* 810 */     aaz159 = accoutBs.getPersonMedicalInsureId2(aac001, "25");
/* 811 */     if (aaz159 != null) {
/* 812 */       keyLst2 = bs.getAae140KeyAndValueOther(aaz159);
/*     */     }
/* 814 */     aaz159 = accoutBs.getPersonMedicalInsureId2(aac001, "26");
/* 815 */     if (aaz159 != null) {
/* 816 */       keyLst3 = bs.getAae140KeyAndValueOther(aaz159);
/*     */     }
/* 818 */     if (keyLst1.size() > 0) {
/* 819 */       KeyAndValueDTO dto = keyLst1.get(0);
/* 820 */       keyLst.add(dto);
/*     */     } 
/* 822 */     if (keyLst2.size() > 0) {
/* 823 */       KeyAndValueDTO dto = keyLst2.get(0);
/* 824 */       keyLst.add(dto);
/*     */     } 
/* 826 */     if (keyLst3.size() > 0) {
/* 827 */       KeyAndValueDTO dto = keyLst3.get(0);
/* 828 */       keyLst.add(dto);
/*     */     } 
/* 830 */     return keyLst;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long getAaz159(Long aac001, String aae140) throws AppException {
/* 841 */     PersonnelInsuranceBS bs = new PersonnelInsuranceBS();
/*     */     
/* 843 */     String aac008 = null;
/* 844 */     String aac031 = null;
/* 845 */     List<ArchiveregDTO.ArchiveInsurePara> lst = bs.getPersonnelInsuranceInfo(aac001, aac008, aac031, aae140);
/* 846 */     Long aaz159 = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 855 */     if (lst.size() > 0) {
/* 856 */       aaz159 = ((ArchiveregDTO.ArchiveInsurePara)lst.get(0)).getAaz159();
/*     */     } else {
/* 858 */       aaz159 = Long.valueOf(0L);
/*     */     } 
/* 860 */     return aaz159;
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
/*     */   public MedCollectApplyDTO computeMedAccount(Long aac001, String eae020, Double aae241) throws Exception, AppException {
/* 873 */     HashMap hp = MedicalAccountBS.computeMedAccount(aac001, eae020);
/* 874 */     Double principal_d = (Double)hp.get("principal_d");
/* 875 */     Double principal_l = (Double)hp.get("principal_l");
/* 876 */     Double principal = Double.valueOf(principal_d.doubleValue() + principal_l.doubleValue());
/* 877 */     Double interest = (Double)hp.get("interest");
/* 878 */     Double money = Double.valueOf(Arith.add(principal.doubleValue(), interest.doubleValue()));
/* 879 */     MedCollectApplyDTO medDto = new MedCollectApplyDTO();
/* 880 */     medDto.setAae019(principal);
/* 881 */     medDto.setAae239(interest);
/* 882 */     money = Double.valueOf(Arith.sub(money.doubleValue(), aae241.doubleValue()));
/* 883 */     medDto.setMoney(money);
/* 884 */     return medDto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BenefitOncePayDTO takeBindingBankCard(String aae135) throws AppException {
/* 894 */     TerminationPaymentBS bs = new TerminationPaymentBS();
/* 895 */     return bs.takeBindingBankCard(aae135);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\terminationpayment\TerminationPaymentVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
