/*     */ package WEB.com.insigma.siis.local.module.oldagemgmt.benefitoncepaytown;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.oplog.OpLogManager;
/*     */ import com.insigma.odin.framework.sys.print.PrintManager;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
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
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitEventBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitItemDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.dependant.bs.BenefitOncePayDTO;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.PersonnelCollectBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.blacklistmgmt.entity.Kc51;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.bs.MedicalAccountBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.bs.MedicalCommonBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.ArchiveInsureDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitCalculateDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitOncePayBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitOncePaySaveDTO;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ic10;
/*     */ import com.insigma.siis.local.common.qmcb.QmcbService;
/*     */ import com.insigma.siis.local.module.oldagemgmt.benefitoncepay.BenefitOncePayCalcDTO;
/*     */ import com.insigma.siis.local.module.oldagemgmt.benefitoncepaytown.BenefitOncePayTownFormDTO;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.KeyAndValueDTO;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class BenefitOncePayTownVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<KeyAndValueDTO<String, String>> findEac044() throws AppException {
/*  74 */     return (new BenefitOncePayBS()).getEac044();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean checkPersonIsOldageTransferOrNot(Long aac001) throws AppException {
/*  84 */     PersonInsureCheckBS checkBs = new PersonInsureCheckBS();
/*  85 */     if (!checkBs.checkOldInsureIsTerminateOrNot(aac001)) {
/*  86 */       throw new AppException("璇ヤ汉鍛樺吇鑰佹湭缁堟锛屾棤娉曞仛涓€娆℃€ф敮浠橈紒");
/*     */     }
/*  88 */     PersonnelInsuranceBS insureBs = new PersonnelInsuranceBS();
/*  89 */     List<ArchiveregDTO.ArchiveInsurePara> ac02Lst = insureBs.getPersonnelInsuranceInfo(aac001, "4", "3", "10");
/*  90 */     if (ac02Lst.size() == 0) {
/*  91 */       ac02Lst = insureBs.getPersonnelInsuranceInfo(aac001, "4", "3", "11");
/*     */     }
/*  93 */     String aaa121 = null;
/*  94 */     for (int i = 0; i < ac02Lst.size(); i++) {
/*  95 */       ArchiveregDTO.ArchiveInsurePara p = ac02Lst.get(i);
/*  96 */       if (p.getAae140().equalsIgnoreCase("10")) {
/*  97 */         aaa121 = "A20027";
/*     */         break;
/*     */       } 
/* 100 */       if (p.getAae140().equalsIgnoreCase("11")) {
/* 101 */         aaa121 = "A20028";
/*     */         break;
/*     */       } 
/*     */     } 
/* 105 */     if (!AuditingBS.checkPersonAuditingIsDoneOrNot(aac001, "ic03", aaa121).booleanValue()) {
/* 106 */       throw new AppException("璇ヤ汉鍛樺凡缁忓仛杩囧吇鑰佸紓鍦拌浆鍑虹敵璇凤紝浣嗘湭瀹℃牳锛岃鍘诲鏍哥獥鍙ｏ紒");
/*     */     }
/* 108 */     AccoutPublicBS bs = new AccoutPublicBS();
/* 109 */     return bs.checkPersonIsOldageTransferOrNot(aac001, "4", "3", "out");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BenefitOncePayDTO getReciAcc(String aae136) throws AppException {
/* 120 */     return (new BenefitOncePayBS()).takeBindingBankCard(aae136);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public KeyAndValueDTO<Double, Long> getCalcAvgWageIndex(Long aac001, Long aae042, String eac044) throws AppException {
/* 129 */     UnitsPublicBS bs = new UnitsPublicBS();
/* 130 */     return bs.getCalcAvgWageIndex(aac001, aae042, eac044);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getEad184(Long aac001) throws AppException {
/* 140 */     return (new BenefitOncePayBS()).getEad184(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BankAccountInfoDTO getBankAccountInfo(Long aaz001) throws AppException {
/* 150 */     return BankAccountInfoBS.getBankAccountInfo(aaz001, "210");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BankAccountInfoDTO getBankAccountInfo1(Long aaz001) throws AppException {
/* 160 */     return BankAccountInfoBS.getBankAccountInfo(aaz001, "211");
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
/* 173 */     ArchiveInsureDTO archiveInsureDTO = new ArchiveInsureDTO();
/* 174 */     PersonnelCollectBS personnelCollectBS = new PersonnelCollectBS();
/* 175 */     PeopleInsuranceDTO personelDto = null;
/* 176 */     if (param1.equals("RTTRMT_CALC_CORP")) {
/* 177 */       personelDto = personnelCollectBS.getPersonInsureInfoByStatus4((new BenefitOncePayBS()).getAaz159(aac001));
/* 178 */     } else if (param1.equals("RTTRMT_CALC_GOV")) {
/* 179 */       personelDto = personnelCollectBS.getPersonInsureInfoByStatus1(aac001, "11");
/* 180 */     } else if (param1.equals("RTTRMT_CALC_CORP_ONCEPAY")) {
/* 181 */       personelDto = personnelCollectBS.getPersonInsureInfoBy(aac001);
/* 182 */       if (!personelDto.getEac070().equals("0")) {
/* 183 */         throw new AppException("璇ヤ汉鍛樼殑浜彈寰呴亣鐘舵€佷笉鏄湪鑱岀姸鎬侊紒");
/*     */       }
/* 185 */       if (personelDto.getEac070().equals("0") && !personelDto.getAac008().equals("4")) {
/* 186 */         throw new AppException("璇峰厛鍔炵悊浜哄憳缁堟涓氬姟锛?);
/*     */       }
/*     */     } else {
/* 189 */       throw new AppException("缁堟鏀粯涓氬姟绫诲瀷璁剧疆涓嶆纭紒");
/*     */     } 
/*     */     
/* 192 */     if (param1.equals("RTTRMT_CALC_CORP") || param1.equals("RTTRMT_CALC_GOV")) {
/* 193 */       if (!personelDto.getEac070().equals("2") && !personelDto.getEac070().equals("4")) {
/* 194 */         throw new AppException("璇ヤ汉鍛樼殑浜彈寰呴亣鐘舵€佷笉鏄€€浼戞垨閫€鑱岀姸鎬侊紒");
/*     */       }
/* 196 */       if ((personelDto.getEac070().equals("2") || personelDto.getEac070().equals("4")) && personelDto.getAac008().equals("4")) {
/* 197 */         throw new AppException("璇ヤ汉鍛樺凡缁忕粓姝紒");
/*     */       }
/* 199 */       (new BenefitOncePayBS()).checkNewRetire(aac001);
/*     */     } 
/*     */     
/* 202 */     BeanUtil.propertyCopy(personelDto, archiveInsureDTO);
/* 203 */     archiveInsureDTO.setAaz001(((Ac20ac25)personelDto.getAc20List().get(0)).getAaz001());
/* 204 */     archiveInsureDTO.setAac001(aac001);
/*     */     
/* 206 */     if (archiveInsureDTO.getEac070().equals("2") || personelDto.getEac070().equals("4")) {
/* 207 */       archiveInsureDTO = (new BenefitOncePayBS()).getAic161(archiveInsureDTO);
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
/* 220 */     Long eie999 = null;
/*     */     
/* 222 */     if (param1.equals("RTTRMT_CALC_CORP")) {
/* 223 */       eie999 = (new BenefitOncePayBS()).getAaz159s(aac001);
/*     */     }
/*     */     
/* 226 */     archiveInsureDTO.setEie999(eie999);
/*     */ 
/*     */     
/* 229 */     String aae140 = "";
/* 230 */     if (param1.equals("RTTRMT_CALC_CORP")) {
/* 231 */       aae140 = "10";
/* 232 */     } else if (param1.equals("RTTRMT_CALC_GOV")) {
/* 233 */       aae140 = "11";
/* 234 */     } else if (param1.equals("RTTRMT_CALC_CORP_ONCEPAY")) {
/* 235 */       aae140 = "";
/*     */     } else {
/* 237 */       throw new AppException("缁堟鏀粯涓氬姟绫诲瀷璁剧疆涓嶆纭紒");
/*     */     } 
/* 239 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 241 */     Query query1 = sess.createQuery("from Ic10 a where a.id.aac001=:aac001 and a.id.aae140=:aae140");
/* 242 */     query1.setLong("aac001", aac001.longValue());
/* 243 */     query1.setString("aae140", aae140);
/* 244 */     List<Ic10> list = query1.list();
/* 245 */     if (list.size() > 0 && (
/* 246 */       (Ic10)list.get(0)).getAic161().equals("10")) {
/* 247 */       throw new AppException("绂讳紤浜哄憳涓嶅厑璁镐埂闀囨敮浠橈紒");
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 252 */     CommonQueryBS query = new CommonQueryBS();
/* 253 */     query.setConnection(sess.connection());
/* 254 */     String sql = "select to_char(eic022) eic022 from ic10 where aac001=" + aac001 + " and aae140='" + aae140 + "'";
/* 255 */     query.setQuerySQL(sql);
/* 256 */     Vector<?> vector = query.query();
/* 257 */     Iterator<?> iterator = vector.iterator();
/* 258 */     if (iterator != null)
/*     */     {
/* 260 */       while (iterator.hasNext()) {
/*     */         
/* 262 */         HashMap tmp = (HashMap)iterator.next();
/* 263 */         Long eic022 = Long.valueOf(Long.parseLong(tmp.get("eic022").toString()));
/* 264 */         archiveInsureDTO.setEic022(eic022);
/*     */       } 
/*     */     }
/*     */     
/* 268 */     return archiveInsureDTO;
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
/* 282 */     BenefitCalculateDTO benefitCalculateDTO = new BenefitCalculateDTO();
/* 283 */     benefitCalculateDTO.setAac001(aac001);
/* 284 */     benefitCalculateDTO.setAaz159(aaz159);
/*     */     
/* 286 */     BenefitOncePayBS benefitOncePayBS = new BenefitOncePayBS();
/* 287 */     benefitOncePayBS.checkAlreadyConfirm(benefitCalculateDTO);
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
/* 305 */     if ((benefitOncePayCalcDTO.getEac070().equals("2") || benefitOncePayCalcDTO.getEac070().equals("4")) && (
/* 306 */       benefitOncePayCalcDTO.getAae140().equals("10") || benefitOncePayCalcDTO.getAae140().equals("11"))) {
/* 307 */       OldageAccountBS.calculatertOldAgeAccount(benefitOncePayCalcDTO.getAaz159(), benefitOncePayCalcDTO.getAae042(), "2");
/*     */     }
/*     */     
/* 310 */     BenefitCalculateDTO benefitCalculateDTO = new BenefitCalculateDTO();
/* 311 */     BeanUtil.propertyCopy(benefitOncePayCalcDTO, benefitCalculateDTO);
/*     */     
/* 313 */     BenefitOncePayBS benefitOncePayBS = new BenefitOncePayBS();
/* 314 */     return benefitOncePayBS.calculateBenefit(benefitCalculateDTO);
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long save(BenefitOncePayTownFormDTO benefitOncePayFormDTO) throws AppException {
/* 340 */     Long aaz002 = null;
/* 341 */     if (benefitOncePayFormDTO.getAae140().equals("11")) {
/* 342 */       aaz002 = BusinessLogBS.initializeBusLog("I10014", "2");
/*     */     } else {
/* 344 */       aaz002 = BusinessLogBS.initializeBusLog("I10009", "2");
/*     */     } 
/*     */ 
/*     */     
/* 348 */     if ("05".equals(benefitOncePayFormDTO.getEac044())) {
/* 349 */       HBSession sess = HBUtil.getHBSession();
/* 350 */       Query queryKc51 = sess.createQuery("from Kc51 a where a.aae100='1' and a.aae140 in ('20','25') and a.aac001=:aac001 and to_char(sysdate,'yyyymmdd')>=aae030 and (to_char(sysdate,'yyyymmdd')<=aae031 or aae031 is null)");
/* 351 */       queryKc51.setLong("aac001", benefitOncePayFormDTO.getAac001().longValue());
/* 352 */       List<Kc51> kc51List = queryKc51.list();
/* 353 */       if (kc51List.size() > 0) {
/* 354 */         for (Kc51 kc51 : kc51List) {
/* 355 */           kc51.setAae031(Long.valueOf(DateUtil.dateToString(HBUtil.getSysdate(), "yyyyMMdd")));
/* 356 */           kc51.setAae013("浜哄憳姝讳骸");
/* 357 */           kc51.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 358 */           kc51.setAae036(HBUtil.getSysdate());
/* 359 */           sess.update(kc51);
/* 360 */           sess.flush();
/*     */         } 
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/* 366 */     SysCal syscal = new SysCal();
/*     */     
/* 368 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "IC05");
/* 369 */     BenefitOncePayBS benefitOncePayBS = new BenefitOncePayBS();
/*     */     
/* 371 */     if (benefitOncePayFormDTO.getEac044().equals("05") || benefitOncePayFormDTO.getEac044().equals("06") || 
/* 372 */       benefitOncePayFormDTO.getEac044().equals("11") || benefitOncePayFormDTO.getEac044().equals("12")) {
/* 373 */       BenefitChangeDTO benefitChangeDTO = new BenefitChangeDTO();
/* 374 */       BeanUtil.propertyCopy(benefitOncePayFormDTO, benefitChangeDTO);
/* 375 */       benefitChangeDTO.setAaz002(aaz002);
/* 376 */       benefitChangeDTO.setAaz308(aaz308);
/* 377 */       benefitChangeDTO.setAae002(syscal.getPyym());
/* 378 */       benefitChangeDTO.setEae003(benefitOncePayFormDTO.getAae140());
/* 379 */       benefitChangeDTO.setEac059("1003");
/* 380 */       if (benefitOncePayFormDTO.getEac044().equals("05")) {
/* 381 */         benefitChangeDTO.setEac060("100301");
/* 382 */       } else if (benefitOncePayFormDTO.getEac044().equals("06")) {
/* 383 */         benefitChangeDTO.setEac060("100302");
/* 384 */       } else if (benefitOncePayFormDTO.getEac044().equals("12")) {
/* 385 */         benefitChangeDTO.setEac060("100303");
/*     */       } else {
/* 387 */         benefitChangeDTO.setEac060("100304");
/*     */       } 
/* 389 */       benefitChangeDTO.setEac061(benefitOncePayFormDTO.getAae042());
/* 390 */       benefitOncePayBS.setBenefitChangeDTO(benefitChangeDTO);
/*     */     } 
/*     */     
/* 393 */     BenefitOncePaySaveDTO benefitOncePaySaveDTO = new BenefitOncePaySaveDTO();
/* 394 */     benefitOncePaySaveDTO.setAaz002(aaz002);
/* 395 */     benefitOncePaySaveDTO.setAaz308(aaz308);
/* 396 */     benefitOncePaySaveDTO.setAae002(syscal.getPyym());
/*     */     
/* 398 */     CopyIgnoreProperty.copy(benefitOncePayFormDTO, benefitOncePaySaveDTO);
/* 399 */     benefitOncePaySaveDTO.setEic014(benefitOncePayFormDTO.getEic300());
/*     */ 
/*     */     
/* 402 */     benefitOncePaySaveDTO.setEae009(new Long(0L));
/*     */ 
/*     */     
/* 405 */     benefitOncePayBS.setBenefitOncePaySaveDTO(benefitOncePaySaveDTO);
/*     */ 
/*     */     
/* 408 */     benefitOncePayBS.save();
/*     */     
/* 410 */     if (!benefitOncePayFormDTO.getEac044().equals("06") && 
/* 411 */       !benefitOncePayFormDTO.getEac044().equals("11") && !benefitOncePayFormDTO.getEac044().equals("12")) {
/*     */       
/* 413 */       long one_benefit_aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD1").longValue();
/*     */       
/* 415 */       List<OnceBenefitItemDTO> onceBenefitList = new ArrayList<OnceBenefitItemDTO>();
/*     */       
/* 417 */       BenefitItemDTO benefitItemDTO = null;
/* 418 */       OnceBenefitItemDTO onceBenefitItemDTO = null;
/*     */ 
/*     */       
/* 421 */       if (benefitOncePayFormDTO.getAic249().doubleValue() != 0.0D) {
/* 422 */         onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 423 */         onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 424 */         if (benefitOncePayFormDTO.getEac044().equals("05") || benefitOncePayFormDTO.getEac044().equals("06")) {
/* 425 */           if (benefitOncePayFormDTO.getAae140().equals("11")) {
/* 426 */             onceBenefitItemDTO.setAaa036("111330");
/* 427 */           } else if (benefitOncePayFormDTO.getAae140().equals("13")) {
/* 428 */             onceBenefitItemDTO.setAaa036("131930");
/* 429 */           } else if (benefitOncePayFormDTO.getAae140().equals("16")) {
/* 430 */             onceBenefitItemDTO.setAaa036("161930");
/*     */           } else {
/* 432 */             onceBenefitItemDTO.setAaa036("101930");
/*     */           }
/*     */         
/* 435 */         } else if (benefitOncePayFormDTO.getAae140().equals("11")) {
/* 436 */           onceBenefitItemDTO.setAaa036("111330");
/* 437 */         } else if (benefitOncePayFormDTO.getAae140().equals("13")) {
/* 438 */           onceBenefitItemDTO.setAaa036("131930");
/* 439 */         } else if (benefitOncePayFormDTO.getAae140().equals("16")) {
/* 440 */           onceBenefitItemDTO.setAaa036("161930");
/*     */         } else {
/* 442 */           onceBenefitItemDTO.setAaa036("109010");
/*     */         } 
/*     */         
/* 445 */         benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 446 */         onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 447 */         onceBenefitItemDTO.setAae019(benefitOncePayFormDTO.getAic249());
/* 448 */         onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 449 */         onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 450 */         onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 451 */         onceBenefitItemDTO.setEac063(benefitOncePayFormDTO.getAic249());
/* 452 */         onceBenefitList.add(onceBenefitItemDTO);
/*     */       } 
/*     */       
/* 455 */       if (benefitOncePayFormDTO.getAic250().doubleValue() != 0.0D) {
/* 456 */         onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 457 */         onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 458 */         if (benefitOncePayFormDTO.getEac044().equals("05") || benefitOncePayFormDTO.getEac044().equals("06")) {
/* 459 */           if (benefitOncePayFormDTO.getAae140().equals("11")) {
/* 460 */             onceBenefitItemDTO.setAaa036("111340");
/* 461 */           } else if (benefitOncePayFormDTO.getAae140().equals("13")) {
/* 462 */             onceBenefitItemDTO.setAaa036("131930");
/* 463 */           } else if (benefitOncePayFormDTO.getAae140().equals("16")) {
/* 464 */             onceBenefitItemDTO.setAaa036("161930");
/*     */           } else {
/* 466 */             onceBenefitItemDTO.setAaa036("101940");
/*     */           }
/*     */         
/* 469 */         } else if (benefitOncePayFormDTO.getAae140().equals("11")) {
/* 470 */           onceBenefitItemDTO.setAaa036("111340");
/* 471 */         } else if (benefitOncePayFormDTO.getAae140().equals("13")) {
/* 472 */           onceBenefitItemDTO.setAaa036("131930");
/* 473 */         } else if (benefitOncePayFormDTO.getAae140().equals("16")) {
/* 474 */           onceBenefitItemDTO.setAaa036("161930");
/*     */         } else {
/* 476 */           onceBenefitItemDTO.setAaa036("109020");
/*     */         } 
/*     */         
/* 479 */         benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 480 */         onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 481 */         onceBenefitItemDTO.setAae019(benefitOncePayFormDTO.getAic250());
/* 482 */         onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 483 */         onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 484 */         onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 485 */         onceBenefitItemDTO.setEac063(benefitOncePayFormDTO.getAic250());
/* 486 */         onceBenefitList.add(onceBenefitItemDTO);
/*     */       } 
/*     */       
/* 489 */       if (benefitOncePayFormDTO.getEic007().doubleValue() != 0.0D) {
/* 490 */         onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 491 */         onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 492 */         if (benefitOncePayFormDTO.getEac044().equals("05") || benefitOncePayFormDTO.getEac044().equals("06")) {
/* 493 */           if (benefitOncePayFormDTO.getAae140().equals("11")) {
/* 494 */             onceBenefitItemDTO.setAaa036("111320");
/* 495 */           } else if (benefitOncePayFormDTO.getAae140().equals("13")) {
/* 496 */             onceBenefitItemDTO.setAaa036("139030");
/* 497 */           } else if (benefitOncePayFormDTO.getAae140().equals("16")) {
/* 498 */             onceBenefitItemDTO.setAaa036("169030");
/*     */           } else {
/* 500 */             onceBenefitItemDTO.setAaa036("109030");
/*     */           }
/*     */         
/* 503 */         } else if (benefitOncePayFormDTO.getAae140().equals("11")) {
/* 504 */           onceBenefitItemDTO.setAaa036("111320");
/* 505 */         } else if (benefitOncePayFormDTO.getAae140().equals("13")) {
/* 506 */           onceBenefitItemDTO.setAaa036("139030");
/* 507 */         } else if (benefitOncePayFormDTO.getAae140().equals("16")) {
/* 508 */           onceBenefitItemDTO.setAaa036("169030");
/*     */         } else {
/* 510 */           onceBenefitItemDTO.setAaa036("109031");
/*     */         } 
/*     */         
/* 513 */         benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 514 */         onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 515 */         onceBenefitItemDTO.setAae019(benefitOncePayFormDTO.getEic007());
/* 516 */         onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 517 */         onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 518 */         onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 519 */         onceBenefitItemDTO.setEac063(benefitOncePayFormDTO.getEic007());
/* 520 */         onceBenefitList.add(onceBenefitItemDTO);
/*     */       } 
/*     */ 
/*     */       
/* 524 */       if (benefitOncePayFormDTO.getEic300().doubleValue() != 0.0D) {
/* 525 */         onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 526 */         onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 527 */         if (benefitOncePayFormDTO.getAae140().equals("11")) {
/* 528 */           onceBenefitItemDTO.setAaa036("119060");
/*     */         } else {
/* 530 */           onceBenefitItemDTO.setAaa036("109060");
/*     */         } 
/* 532 */         benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 533 */         onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 534 */         onceBenefitItemDTO.setAae019(benefitOncePayFormDTO.getEic300());
/* 535 */         onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 536 */         onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 537 */         onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 538 */         onceBenefitItemDTO.setEac063(benefitOncePayFormDTO.getEic300());
/* 539 */         onceBenefitList.add(onceBenefitItemDTO);
/*     */       } 
/*     */       
/* 542 */       if (benefitOncePayFormDTO.getAic251().doubleValue() != 0.0D) {
/* 543 */         onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 544 */         onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 545 */         onceBenefitItemDTO.setAaa036("111803");
/* 546 */         benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 547 */         onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 548 */         onceBenefitItemDTO.setAae019(benefitOncePayFormDTO.getAic251());
/* 549 */         onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 550 */         onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 551 */         onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 552 */         onceBenefitItemDTO.setEac063(benefitOncePayFormDTO.getAic251());
/* 553 */         onceBenefitList.add(onceBenefitItemDTO);
/*     */       } 
/*     */ 
/*     */       
/* 557 */       if (benefitOncePayFormDTO.getEic008().doubleValue() != 0.0D) {
/* 558 */         onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 559 */         onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 560 */         if (benefitOncePayFormDTO.getAae140().equals("13")) {
/* 561 */           onceBenefitItemDTO.setAaa036("139805");
/*     */         } else {
/* 563 */           onceBenefitItemDTO.setAaa036("109805");
/*     */         } 
/* 565 */         benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 566 */         onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 567 */         onceBenefitItemDTO.setAae019(benefitOncePayFormDTO.getEic008());
/* 568 */         onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 569 */         onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 570 */         onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 571 */         onceBenefitItemDTO.setEac063(benefitOncePayFormDTO.getEic008());
/* 572 */         onceBenefitList.add(onceBenefitItemDTO);
/*     */       } 
/*     */       
/* 575 */       if (benefitOncePayFormDTO.getEic015().doubleValue() != 0.0D) {
/* 576 */         if (benefitOncePaySaveDTO.getAae140().equals("13")) {
/* 577 */           onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 578 */           onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 579 */           onceBenefitItemDTO.setAaa036("131920");
/* 580 */           benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 581 */           onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 582 */           onceBenefitItemDTO.setAae019(benefitOncePayFormDTO.getEic015());
/* 583 */           onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 584 */           onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 585 */           onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 586 */           onceBenefitItemDTO.setEac063(benefitOncePayFormDTO.getEic015());
/* 587 */           onceBenefitList.add(onceBenefitItemDTO);
/* 588 */         } else if (benefitOncePaySaveDTO.getAae140().equals("16")) {
/* 589 */           onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 590 */           onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 591 */           onceBenefitItemDTO.setAaa036("161920");
/* 592 */           benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 593 */           onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 594 */           onceBenefitItemDTO.setAae019(benefitOncePayFormDTO.getEic015());
/* 595 */           onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 596 */           onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 597 */           onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 598 */           onceBenefitItemDTO.setEac063(benefitOncePayFormDTO.getEic015());
/* 599 */           onceBenefitList.add(onceBenefitItemDTO);
/* 600 */         } else if (benefitOncePaySaveDTO.getAae140().equals("10") && benefitOncePayFormDTO.getAic161().equals("30")) {
/* 601 */           onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 602 */           onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 603 */           onceBenefitItemDTO.setAaa036("101920");
/* 604 */           benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 605 */           onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 606 */           onceBenefitItemDTO.setAae019(benefitOncePayFormDTO.getEic015());
/* 607 */           onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 608 */           onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 609 */           onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 610 */           onceBenefitItemDTO.setEac063(benefitOncePayFormDTO.getEic015());
/* 611 */           onceBenefitList.add(onceBenefitItemDTO);
/* 612 */         } else if (benefitOncePaySaveDTO.getAae140().equals("10") && benefitOncePayFormDTO.getAic161().equals("10")) {
/* 613 */           onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 614 */           onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 615 */           onceBenefitItemDTO.setAaa036("101922");
/* 616 */           benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 617 */           onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 618 */           onceBenefitItemDTO.setAae019(benefitOncePayFormDTO.getEic015());
/* 619 */           onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 620 */           onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 621 */           onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 622 */           onceBenefitItemDTO.setEac063(benefitOncePayFormDTO.getEic015());
/* 623 */           onceBenefitList.add(onceBenefitItemDTO);
/* 624 */         } else if (benefitOncePaySaveDTO.getAae140().equals("10") && !benefitOncePayFormDTO.getAic161().equals("10") && !benefitOncePayFormDTO.getAic161().equals("30")) {
/* 625 */           onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 626 */           onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 627 */           onceBenefitItemDTO.setAaa036("101921");
/* 628 */           benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 629 */           onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 630 */           onceBenefitItemDTO.setAae019(benefitOncePayFormDTO.getEic015());
/* 631 */           onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 632 */           onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 633 */           onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 634 */           onceBenefitItemDTO.setEac063(benefitOncePayFormDTO.getEic015());
/* 635 */           onceBenefitList.add(onceBenefitItemDTO);
/*     */         } else {
/* 637 */           List<BenefitItemDTO> items = benefitOncePayBS.queryAnnuitiesItems(benefitOncePayFormDTO.getAac001(), benefitOncePayFormDTO.getAae140(), 
/* 638 */               benefitOncePayFormDTO.getAae042());
/*     */           
/* 640 */           for (int i = 0; i < items.size(); i++) {
/* 641 */             OnceBenefitItemDTO onceBenefitItemDTO_old = new OnceBenefitItemDTO();
/* 642 */             onceBenefitItemDTO_old.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 643 */             onceBenefitItemDTO_old.setAaa036(((BenefitItemDTO)items.get(i)).getAaa036());
/* 644 */             benefitItemDTO = BenefitPayBS.getFixBenefitItem(((BenefitItemDTO)items.get(i)).getAaa036());
/* 645 */             onceBenefitItemDTO_old.setAaa037(benefitItemDTO.getAaa037());
/* 646 */             onceBenefitItemDTO_old.setAae019(new Double(0.0D));
/* 647 */             onceBenefitItemDTO_old.setAae041(new Long(DateUtil.addMonths(benefitOncePayFormDTO.getAae042().intValue(), 1)));
/* 648 */             onceBenefitItemDTO_old.setAae042(Long.valueOf(Long.parseLong(((BenefitItemDTO)items.get(i)).getAaa037())));
/* 649 */             onceBenefitItemDTO_old.setEac062(new Long(0L));
/* 650 */             onceBenefitItemDTO_old.setEac063(new Double(0.0D));
/* 651 */             onceBenefitList.add(onceBenefitItemDTO_old);
/*     */           } 
/*     */         } 
/*     */       }
/*     */       
/* 656 */       OnceBenefitEventBS onceBenefitEventBS = new OnceBenefitEventBS();
/* 657 */       onceBenefitEventBS.setItems(onceBenefitList);
/*     */       
/* 659 */       OnceBenefitDTO onceBenefitDTO = new OnceBenefitDTO();
/* 660 */       BeanUtil.propertyCopy(benefitOncePaySaveDTO, onceBenefitDTO);
/* 661 */       onceBenefitDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 662 */       onceBenefitDTO.setEae003(benefitOncePaySaveDTO.getAae140());
/* 663 */       onceBenefitEventBS.setOnceBenefitDTO(onceBenefitDTO);
/* 664 */       onceBenefitEventBS.save();
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 669 */     AuditManager.addAudit(aaz002);
/* 670 */     System.out.println(aaz002);
/*     */     
/* 672 */     if (benefitOncePayFormDTO.getAae145().trim().equals("21") && benefitOncePayFormDTO.getEac044().equals("05") && benefitOncePayFormDTO.getParam1().equals("RTTRMT_CALC_CORP"))
/*     */     {
/* 674 */       if (benefitOncePayFormDTO.getFlag2() != null && benefitOncePayFormDTO.getFlag2().equals("1")) {
/*     */ 
/*     */ 
/*     */         
/* 678 */         PrintManager.addBillPrint("JX02010250", "", "YWRZID " + aaz002, false, 1);
/* 679 */         PrintManager.addBillPrint("JX02010251", "", "YWRZID " + aaz002, false, 2);
/* 680 */         PrintManager.addBillPrint("JX02010252", "", "YWRZID " + aaz002, false, 3);
/*     */       
/*     */       }
/*     */       else {
/*     */         
/* 685 */         PrintManager.addBillPrint("JX02010250", "", "YWRZID " + aaz002, false, 1);
/* 686 */         PrintManager.addBillPrint("JX02010251", "", "YWRZID " + aaz002, false, 2);
/* 687 */         PrintManager.addBillPrint("JX02010252", "", "YWRZID " + aaz002, false, 3);
/*     */       } 
/*     */     }
/* 690 */     if (benefitOncePayFormDTO.getAae145().trim().equals("21") && benefitOncePayFormDTO.getEac044().equals("05") && benefitOncePayFormDTO.getParam1().equals("RTTRMT_CALC_GOV")) {
/*     */ 
/*     */       
/* 693 */       PrintManager.addBillPrint("JX02010037", "", "YWRZID " + aaz002, false, 1);
/* 694 */       PrintManager.addBillPrint("JX02010038", "", "YWRZID " + aaz002, false, 2);
/* 695 */       PrintManager.addBillPrint("JX02010039", "", "YWRZID " + aaz002, false, 3);
/*     */     } 
/*     */ 
/*     */     
/* 699 */     if (benefitOncePayFormDTO.getParam1().equals("RTTRMT_CALC_CORP_ONCEPAY")) {
/* 700 */       PrintManager.addBillPrint("JX01051601", "", " AAC001 " + benefitOncePayFormDTO.getAac001() + " GRCBID " + benefitOncePayFormDTO.getAaz159(), true, 1);
/* 701 */       PrintManager.addBillPrint("JX01051602", "", " AAC001 " + benefitOncePayFormDTO.getAac001() + " GRCBID " + benefitOncePayFormDTO.getAaz159(), true, 1);
/* 702 */       PrintManager.addBillPrint("JX01051603", "", " AAC001 " + benefitOncePayFormDTO.getAac001() + " GRCBID " + benefitOncePayFormDTO.getAaz159(), true, 1);
/*     */     } 
/*     */ 
/*     */     
/* 706 */     BankAccountInfoBS.setInsureStateIsTerminate1(benefitOncePaySaveDTO.getAac001(), benefitOncePaySaveDTO.getAaz308(), benefitOncePaySaveDTO.getAaz002());
/*     */     try {
/* 708 */       MedicalCommonBS.getChangeQualification(String.valueOf(benefitOncePaySaveDTO.getAac001()), "4", "0", "0", "0", "0", HBUtil.getSysdate(), SysUtil.getCacheCurrentUser().getUser().getUsername(), Long.valueOf(0L));
/* 709 */     } catch (Exception e) {
/* 710 */       if (e instanceof AppException) {
/* 711 */         throw (AppException)e;
/*     */       }
/* 713 */       throw new AppException("鍖讳繚寰呴亣缁堟澶辫触!", e);
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 721 */     return aaz002;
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
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 744 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 814 */     (new QmcbService()).qmcb_send(Long.valueOf(OpLogManager.getOpseno()));
/*     */     
/* 816 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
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
/* 827 */     BenefitOncePayBS benefitOncePayBS = new BenefitOncePayBS();
/* 828 */     return benefitOncePayBS.checkUnemploy(aac001);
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
/* 839 */     if (!AuditingBS.checkPersonAuditingIsDoneOrNot(aac001, "ac94", "A20043").booleanValue()) {
/* 840 */       throw new AppException("璇ヤ汉鍛樺凡缁忓仛杩囧尰淇濅釜浜鸿处鎴锋彁鐜扮敵璇凤紝浣嗘湭瀹℃牳锛岃鍘诲鏍哥獥鍙ｏ紒");
/*     */     }
/* 842 */     AccoutPublicBS accountBs = new AccoutPublicBS();
/* 843 */     if (accountBs.checkPersonIsMedicalTransferOrNot(aac001, "4", "3", "out2").booleanValue()) {
/* 844 */       throw new AppException("璇ヤ汉鍛樺凡缁忓仛杩囧尰淇濇彁鐜帮紒");
/*     */     }
/* 846 */     PersonPublicBS bs = new PersonPublicBS();
/* 847 */     return bs.getInsureEventInfoFromAc05_2(aac001);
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
/* 858 */     PersonPublicBS bs = new PersonPublicBS();
/* 859 */     AccoutPublicBS accoutBs = new AccoutPublicBS();
/* 860 */     List<KeyAndValueDTO> keyLst = new ArrayList<KeyAndValueDTO>();
/*     */ 
/*     */     
/* 863 */     Long aaz159 = null;
/* 864 */     HBSession sess = HBUtil.getHBSession();
/* 865 */     CommonQueryBS query = new CommonQueryBS();
/* 866 */     query.setConnection(sess.connection());
/* 867 */     query.setQuerySQL("select * from V_Ac02 a where a.aac001=" + aac001 + "  and a.aae140 ='20'  ");
/* 868 */     Vector<?> vector = query.query();
/* 869 */     Iterator<?> iterator = vector.iterator();
/* 870 */     List<Ac02> ac02Lst = new ArrayList<Ac02>();
/* 871 */     while (iterator.hasNext()) {
/*     */       
/* 873 */       HashMap tmp = (HashMap)iterator.next();
/* 874 */       Ac02 ac02 = new Ac02();
/* 875 */       CopyIgnoreProperty.copyHashMap(tmp, ac02);
/* 876 */       ac02Lst.add(ac02);
/*     */     } 
/* 878 */     if (ac02Lst.size() > 0) {
/* 879 */       aaz159 = ((Ac02)ac02Lst.get(0)).getAaz159();
/*     */     }
/*     */ 
/*     */     
/* 883 */     List<KeyAndValueDTO> keyLst1 = new ArrayList<KeyAndValueDTO>();
/* 884 */     List<KeyAndValueDTO> keyLst2 = new ArrayList<KeyAndValueDTO>();
/* 885 */     List<KeyAndValueDTO> keyLst3 = new ArrayList<KeyAndValueDTO>();
/* 886 */     if (aaz159 != null) {
/* 887 */       keyLst1 = bs.getAae140KeyAndValueOther(aaz159);
/*     */     }
/* 889 */     aaz159 = accoutBs.getPersonMedicalInsureId2(aac001, "25");
/* 890 */     if (aaz159 != null) {
/* 891 */       keyLst2 = bs.getAae140KeyAndValueOther(aaz159);
/*     */     }
/* 893 */     aaz159 = accoutBs.getPersonMedicalInsureId2(aac001, "26");
/* 894 */     if (aaz159 != null) {
/* 895 */       keyLst3 = bs.getAae140KeyAndValueOther(aaz159);
/*     */     }
/* 897 */     if (keyLst1.size() > 0) {
/* 898 */       KeyAndValueDTO dto = keyLst1.get(0);
/* 899 */       keyLst.add(dto);
/*     */     } 
/* 901 */     if (keyLst2.size() > 0) {
/* 902 */       KeyAndValueDTO dto = keyLst2.get(0);
/* 903 */       keyLst.add(dto);
/*     */     } 
/* 905 */     if (keyLst3.size() > 0) {
/* 906 */       KeyAndValueDTO dto = keyLst3.get(0);
/* 907 */       keyLst.add(dto);
/*     */     } 
/* 909 */     return keyLst;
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
/* 920 */     PersonnelInsuranceBS bs = new PersonnelInsuranceBS();
/*     */     
/* 922 */     String aac008 = null;
/* 923 */     String aac031 = null;
/* 924 */     List<ArchiveregDTO.ArchiveInsurePara> lst = bs.getPersonnelInsuranceInfo(aac001, aac008, aac031, aae140);
/* 925 */     Long aaz159 = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 934 */     if (lst.size() > 0) {
/* 935 */       aaz159 = ((ArchiveregDTO.ArchiveInsurePara)lst.get(0)).getAaz159();
/*     */     } else {
/* 937 */       aaz159 = Long.valueOf(0L);
/*     */     } 
/* 939 */     return aaz159;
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
/* 952 */     HashMap hp = MedicalAccountBS.computeMedAccount(aac001, eae020);
/* 953 */     Double principal_d = (Double)hp.get("principal_d");
/* 954 */     Double principal_l = (Double)hp.get("principal_l");
/* 955 */     Double principal = Double.valueOf(principal_d.doubleValue() + principal_l.doubleValue());
/* 956 */     Double interest = (Double)hp.get("interest");
/* 957 */     Double money = Double.valueOf(Arith.add(principal.doubleValue(), interest.doubleValue()));
/* 958 */     MedCollectApplyDTO medDto = new MedCollectApplyDTO();
/* 959 */     medDto.setAae019(principal);
/* 960 */     medDto.setAae239(interest);
/* 961 */     money = Double.valueOf(Arith.sub(money.doubleValue(), aae241.doubleValue()));
/* 962 */     medDto.setMoney(money);
/* 963 */     return medDto;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\benefitoncepaytown\BenefitOncePayTownVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
