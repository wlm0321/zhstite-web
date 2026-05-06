/*     */ package WEB.com.insigma.siis.local.module.insuredmgmt.archivequery;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.AccoutPublicBS;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.Ica5DTO;
/*     */ import com.insigma.siis.local.business.accountmanage.entity.GG21;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ArchiveQueryDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelInsuranceBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelInsuranceDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelShuXingDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PropertyAlterBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PropertyAlterDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ShuXingAlterBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac04YB;
/*     */ import com.insigma.siis.local.business.archivesmgmt.cardmgmt.bs.CardInfoBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.cardmgmt.bs.CardRegDTO;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.bs.YearCal;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac43;
/*     */ import com.insigma.siis.local.business.medicalmgmt.blacklistmgmt.bs.BlackListMgmtBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.entity.Ac58;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.entity.Kc41;
/*     */ import com.insigma.siis.local.module.insuredmgmt.archivequery.Ac60ac61DTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.archivequery.Ac82ac83DTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.archivequery.BzdxxDTO;
/*     */ import com.insigma.siis.local.module.organizationmgmt.abnormalunit.UnitInsureDTO;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.KeyAndValueDTO;
/*     */ import com.insigma.siis.local.util.SysCal;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ArchiveQueryVS
/*     */   extends VSSupport
/*     */ {
/*     */   public PropertyAlterDTO getPersonnelBasicInfo(Long aac001) throws AppException {
/*  60 */     PropertyAlterBS bs = new PropertyAlterBS();
/*  61 */     PropertyAlterDTO dto = bs.getPersonInfo(aac001);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  71 */     HBSession sess = HBUtil.getHBSession();
/*  72 */     List<Ac58> list = new ArrayList<Ac58>();
/*  73 */     list = sess.createQuery("from Kc58 a where a.aac001='" + aac001 + "' and to_char(sysdate,'yyyymmdd')>=aae030 and to_char(sysdate,'yyyymmdd')<=nvl(aae031,'99991231') and aae100=1").list();
/*  74 */     if (list.size() > 0) {
/*  75 */       dto.setAkc058("1");
/*     */     } else {
/*  77 */       dto.setAkc058("0");
/*     */     } 
/*  79 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getTel(Long aac001) throws AppException {
/*  88 */     PropertyAlterBS bs = new PropertyAlterBS();
/*  89 */     String tel = bs.getTel(aac001);
/*  90 */     return tel;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public PersonnelShuXingDTO getPersonnelProperty(Long aac001) throws AppException {
/*  99 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/* 100 */     return bs.getPersonnelShuXing1(aac001);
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
/*     */   public List<PersonnelInsuranceDTO> getPersonnelInsuranceInfo(Long aac001, String eac070, String queryFlag) throws AppException {
/* 113 */     PersonnelInsuranceBS bs = new PersonnelInsuranceBS();
/* 114 */     return bs.getPersonnelInsuranceInfoFromAc02AndAc20(aac001, eac070, queryFlag);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<PersonnelInsuranceDTO> getPersonnelHistoryInsuranceInfo(Long aac001) throws AppException {
/* 125 */     PersonnelInsuranceBS bs = new PersonnelInsuranceBS();
/* 126 */     return bs.getPersonnelHistoryInsuranceInfo(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<PersonnelInsuranceDTO> getPersonnelNaturalInsuranceInfo(Long aac001) throws AppException {
/* 137 */     return (new PersonnelInsuranceBS()).getPersonnelNaturalInsuranceInfo(aac001);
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
/*     */   public ArchiveQueryDTO getMedicalAccumulativeInfo(Long aac001, Long year, String medicalAccountState) throws AppException {
/* 149 */     PersonPublicBS bs = new PersonPublicBS();
/* 150 */     return bs.getMedicalAccumulativeInfo(aac001, year, medicalAccountState);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<KeyAndValueDTO> getAae140KeyAndValue(Long aac001) throws AppException {
/* 160 */     PersonPublicBS bs = new PersonPublicBS();
/* 161 */     return bs.getAae140KeyAndValue(aac001);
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
/*     */   public List<KeyAndValueDTO> getMedicalInsureKeyAndValue(Long aac001, String medicalAccountState) throws AppException {
/* 173 */     PersonPublicBS bs = new PersonPublicBS();
/* 174 */     return bs.getMedicalInsureKeyAndValue(aac001, medicalAccountState);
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
/*     */   public ArchiveQueryDTO getInsureCollectInfo(Long aac001, String aae140, String aae003beg, String aae003end, String aae078, String aac008, String aae017) throws AppException {
/* 188 */     PersonnelInsuranceBS bs = new PersonnelInsuranceBS();
/* 189 */     Long aae003begin = null;
/* 190 */     Long aae003en = null;
/* 191 */     if (aae003beg != null && !aae003beg.equalsIgnoreCase("")) {
/* 192 */       aae003begin = DateUtil.strDateToNum(aae003beg);
/*     */     }
/* 194 */     if (aae003end != null && !aae003end.equalsIgnoreCase("")) {
/* 195 */       aae003en = DateUtil.strDateToNum(aae003end);
/*     */     }
/* 197 */     return bs.getInsureCollectInfotwo(aac001, aae140, aae003begin, aae003en, aae078, aac008, aae017);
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
/*     */   public ArchiveQueryDTO getPersonChangeInfo(Long aaz002, Boolean changeFlag, Boolean archiveFlag, Boolean propertyFlag) throws AppException {
/* 209 */     PersonPublicBS bs = new PersonPublicBS();
/* 210 */     return bs.getPersonChangeInfo(aaz002, changeFlag, archiveFlag, propertyFlag);
/*     */   }
/*     */   
/*     */   public String getAaa005() throws AppException {
/* 214 */     PersonPublicBS bs = new PersonPublicBS();
/* 215 */     return bs.getAaa005();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ArchiveQueryDTO getPersonArchiveQuery(Long aac001) throws AppException {
/* 225 */     PersonPublicBS bs = new PersonPublicBS();
/* 226 */     return bs.getPersonArchiveQuery(aac001, "change");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Ica5DTO> getIca5Info(Long aac001, String aae140) throws AppException {
/* 236 */     UnitsPublicBS bs = new UnitsPublicBS();
/* 237 */     return bs.getIca5Info(aac001, aae140);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ArchiveQueryDTO getOldAgeAccountInfo(Long aac001, String aae140) throws AppException {
/* 248 */     AccoutPublicBS bs = new AccoutPublicBS();
/* 249 */     return bs.getOldAgeAccountInfo(aac001, aae140);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ArchiveQueryDTO getMedicalAccountInfo(Long aac001, String aae140) throws AppException {
/* 260 */     AccoutPublicBS bs = new AccoutPublicBS();
/* 261 */     return bs.getMedicalAccountInfo(aac001, aae140);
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
/*     */   public ArchiveQueryDTO getMedicalDeskAccountInfo(Long aac001, String eke054, String ake010beg, String ake010end, String aka078, String aka030, String medicalAccountState) throws AppException {
/* 277 */     AccoutPublicBS bs = new AccoutPublicBS();
/* 278 */     return bs.getMedicalDeskAccountInfo(aac001, eke054, ake010beg, ake010end, aka078, aka030, medicalAccountState);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ArchiveQueryDTO getMedicalBlackList(Long aac001) throws AppException {
/* 288 */     PersonPublicBS bs = new PersonPublicBS();
/* 289 */     return bs.getPersonArchiveQuery(aac001, "black");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Kc41> getSpecialMedicalBlackList(Long aac001) throws AppException {
/* 299 */     BlackListMgmtBS bs = new BlackListMgmtBS();
/* 300 */     List<Kc41> kc41Lst = bs.getDYHMD(aac001);
/* 301 */     return kc41Lst;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long getMedicalYearPara() throws AppException {
/* 310 */     YearCal bs = new YearCal();
/* 311 */     SysCal sysCal = new SysCal();
/* 312 */     Long year = bs.getYear("20", sysCal.getOpym());
/* 313 */     return year;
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
/*     */   public ArchiveQueryDTO getMedicalAccountListInfo(Long aac001, Long aae001, String aae036beg, String aae036end, String medicalAccountState) throws AppException {
/* 327 */     AccoutPublicBS bs = new AccoutPublicBS();
/* 328 */     return bs.getMedicalAccountInfo(aac001, aae001, aae036beg, aae036end, medicalAccountState);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Double getMedicalAccountByAccountState(Long aac001, String medicalAccountState) throws AppException {
/* 339 */     AccoutPublicBS bs = new AccoutPublicBS();
/* 340 */     return bs.getMedicalAccountByAccountState(aac001, medicalAccountState);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ArchiveQueryDTO getMedicalTreatmentInfo(Long aac001, String medicalAccountState) throws AppException {
/* 351 */     return (new PersonnelInsuranceBS()).getMedicalTreatmentInfo(aac001, medicalAccountState);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ArchiveQueryDTO getArchivePersonMedicalBase(Long aac001) throws AppException {
/* 362 */     PersonPublicBS bs = new PersonPublicBS();
/* 363 */     return bs.getArchivePersonMedicalBase(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public CardRegDTO getReceiveCardInfo(Long aac001) throws AppException {
/* 374 */     CardInfoBS bs = new CardInfoBS();
/* 375 */     return bs.getReceiveCardInfo(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<PersonnelInsuranceDTO> getAc02Ac20Info(Long aac001, String aae140, String aae030, String aae031, String aac008, String aac031) throws AppException {
/* 385 */     PersonnelInsuranceBS bs = new PersonnelInsuranceBS();
/* 386 */     Long aae030_begin = null;
/* 387 */     Long aae031_end = null;
/* 388 */     if (aae030 != null && !aae030.equalsIgnoreCase("")) {
/* 389 */       aae030_begin = DateUtil.strDateToNum(aae030);
/*     */     }
/* 391 */     if (aae031 != null && !aae031.equalsIgnoreCase("")) {
/* 392 */       aae031_end = DateUtil.strDateToNum(aae031);
/*     */     }
/* 394 */     return bs.getInsureInfo(aac001, aae140, aae030_begin, aae031_end, aac008, aac031);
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
/*     */   public List<PersonnelInsuranceDTO> getHangAccountInfo(Long aac001, String aae140, String aae030, String aae031, String aac008, String aac031) throws AppException {
/* 409 */     PersonnelInsuranceBS bs = new PersonnelInsuranceBS();
/* 410 */     Long aae030_begin = null;
/* 411 */     Long aae031_end = null;
/* 412 */     if (aae030 != null && !aae030.equalsIgnoreCase("")) {
/* 413 */       aae030_begin = DateUtil.strDateToNum(aae030);
/*     */     }
/* 415 */     if (aae031 != null && !aae031.equalsIgnoreCase("")) {
/* 416 */       aae031_end = DateUtil.strDateToNum(aae031);
/*     */     }
/* 418 */     return bs.getHangAccountInfo(aac001, aae140, aae030_begin, aae031_end, aac008, aac031);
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
/*     */   public ArchiveQueryDTO getInsureCollectInfonos(Long aac001, String aae140, String aae003beg, String aae003end) throws AppException {
/* 430 */     PersonnelInsuranceBS bs = new PersonnelInsuranceBS();
/* 431 */     Long aae003begin = null;
/* 432 */     Long aae003en = null;
/* 433 */     if (aae003beg != null && !aae003beg.equalsIgnoreCase("")) {
/* 434 */       aae003begin = DateUtil.strDateToNum(aae003beg);
/*     */     }
/* 436 */     if (aae003end != null && !aae003end.equalsIgnoreCase("")) {
/* 437 */       aae003en = DateUtil.strDateToNum(aae003end);
/*     */     }
/* 439 */     return bs.getInsureCollectInfonos(aac001, aae140, aae003begin, aae003en);
/*     */   }
/*     */   
/*     */   public List<UnitInsureDTO> getAbnormalInsure(Long aac001) throws AppException {
/* 443 */     PersonnelInsuranceBS bs = new PersonnelInsuranceBS();
/* 444 */     return bs.getAbnormalInsure(aac001);
/*     */   }
/*     */   
/*     */   public Double getaic020yb(Long aac001) throws AppException {
/* 448 */     HBSession sess = HBUtil.getHBSession();
/* 449 */     Query query = sess.createQuery("from Ac04YB a where a.aac001=:aac001 and a.aae140=:aae140");
/* 450 */     query.setLong("aac001", aac001.longValue());
/* 451 */     query.setString("aae140", "20");
/* 452 */     List<Ac04YB> ac04Lst = query.list();
/* 453 */     if (ac04Lst != null && !ac04Lst.isEmpty()) {
/* 454 */       Ac04YB ac04_1 = ac04Lst.get(0);
/* 455 */       return ac04_1.getAic020();
/*     */     } 
/* 457 */     return null;
/*     */   }
/*     */   public GG21 getAic004(Long aac001) throws AppException {
/* 460 */     HBSession sess = HBUtil.getHBSession();
/* 461 */     Query query = sess.createQuery("from GG21 a where a.aac001=:aac001 and a.yxbj='1' ");
/* 462 */     query.setLong("aac001", aac001.longValue());
/* 463 */     List<GG21> gg21Lst = query.list();
/* 464 */     if (gg21Lst != null && !gg21Lst.isEmpty()) {
/* 465 */       GG21 gg21 = gg21Lst.get(0);
/* 466 */       return gg21;
/*     */     } 
/* 468 */     return null;
/*     */   }
/*     */   
/*     */   public String getAic005(Long aac001) throws AppException {
/* 472 */     return null;
/*     */   }
/*     */   
/*     */   public BzdxxDTO getBZDxx(Long aac001) throws AppException {
/* 476 */     String querySQL = "Select B.BAB107,B.BAB110,a.bac148,A.AAC049,F_GETAA10('AAB301',A.AAB301) AAB301,B.AAF013,B.AAF030,A.BAE332,nvl(a.bae333,0) bae333,a.bac150,a.aae013  from BC15 A,BB10 B Where A.BAZ216=B.BAZ216  And a.AAC147=(select aae135 from ac01 where aac001=" + 
/*     */       
/* 478 */       aac001 + ")";
/* 479 */     HBSession sess = HBUtil.getHBSession();
/* 480 */     CommonQueryBS query = new CommonQueryBS();
/* 481 */     query.setConnection(sess.connection());
/* 482 */     query.setQuerySQL(querySQL);
/* 483 */     Vector<?> vector = query.query();
/* 484 */     Iterator<?> iterator = vector.iterator();
/* 485 */     BzdxxDTO outdto = new BzdxxDTO();
/* 486 */     while (iterator.hasNext()) {
/* 487 */       HashMap tmp = (HashMap)iterator.next();
/* 488 */       CopyIgnoreProperty.copyHashMap(tmp, outdto);
/*     */     } 
/*     */     
/* 491 */     List<Ac43> ac43List = sess.createQuery("from Ac43 where aac001=" + aac001 + " and aaa121='A20999'").list();
/* 492 */     outdto.setAc43List(ac43List);
/*     */     
/* 494 */     String querySQL_ac60ac61 = "Select a.eae007,a.eae008,Decode(a.aae116,'0','姝ｅ父鍙戞斁','1','寰呴亣鏆傚仠') aae116,f_getaa10('AAE145',a.aae145) aae145,f_getaa10('AAE008',a.aae008) aae008,a.aae010,a.eaz049,a.aae009,a.eac014,a.eac015,b.aae019,b.aaa037,b.aae041,b.aae042 from ac60 a ,(Select * from  ac61 t,aa17 f Where t.aaa036=f.aaa036) b Where a.aac001=b.aac001(+) And a.eae003='12' And a.aae116 In ('0','1') and b.aae140='12' And a.aac001=" + 
/*     */ 
/*     */ 
/*     */       
/* 498 */       aac001;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 504 */     query.setQuerySQL(querySQL_ac60ac61);
/* 505 */     vector = query.query();
/* 506 */     List<Ac60ac61DTO> ac60ac61list = new ArrayList<Ac60ac61DTO>();
/* 507 */     Iterator<?> iterator_ac60ac61 = vector.iterator();
/* 508 */     while (iterator_ac60ac61.hasNext()) {
/* 509 */       Ac60ac61DTO ac60ac61dto = new Ac60ac61DTO();
/* 510 */       HashMap tmp = (HashMap)iterator_ac60ac61.next();
/* 511 */       CopyIgnoreProperty.copyHashMap(tmp, ac60ac61dto);
/* 512 */       ac60ac61list.add(ac60ac61dto);
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 521 */     String querySQL_ac82ac83 = "Select eaz047,Decode(a.eae014,'0','瀹氭湡寰呴亣','1','涓€娆℃€у緟閬?) eae014,a.eac046,f_getaa10('AAE145',a.aae145) aae145,f_getaa10('AAE008',a.aae008) aae008,a.aae010,a.eaz049,a.aae009,a.aae002 from ac82 a Where  a.eae003='12'And aac001=" + 
/*     */       
/* 523 */       aac001;
/* 524 */     query.setQuerySQL(querySQL_ac82ac83);
/* 525 */     vector = query.query();
/* 526 */     List<Ac82ac83DTO> ac82ac83list = new ArrayList<Ac82ac83DTO>();
/* 527 */     Iterator<?> iterator_ac82ac83 = vector.iterator();
/* 528 */     while (iterator_ac82ac83.hasNext()) {
/* 529 */       Ac82ac83DTO ac82ac83dto = new Ac82ac83DTO();
/* 530 */       HashMap tmp = (HashMap)iterator_ac82ac83.next();
/* 531 */       CopyIgnoreProperty.copyHashMap(tmp, ac82ac83dto);
/* 532 */       ac82ac83list.add(ac82ac83dto);
/*     */     } 
/* 534 */     outdto.setAc60ac61List(ac60ac61list);
/* 535 */     outdto.setAc82ac83List(ac82ac83list);
/* 536 */     return outdto;
/*     */   }
/*     */   
/*     */   public BzdxxDTO tab8_1dbclick(Long aac001) throws AppException {
/* 540 */     BzdxxDTO outdto = new BzdxxDTO();
/* 541 */     HBSession sess = HBUtil.getHBSession();
/* 542 */     String querySQL_ac61 = "select a.aae019,b.aaa037 from ac61 a,aa17 b where a.aaa036=b.aaa036 and  a.aac001=" + aac001;
/* 543 */     CommonQueryBS query = new CommonQueryBS();
/* 544 */     query.setConnection(sess.connection());
/* 545 */     query.setQuerySQL(querySQL_ac61);
/* 546 */     Vector<?> vector = query.query();
/* 547 */     List<Ac60ac61DTO> ac60ac61list = new ArrayList<Ac60ac61DTO>();
/* 548 */     Iterator<?> iterator = vector.iterator();
/* 549 */     while (iterator.hasNext()) {
/* 550 */       Ac60ac61DTO ac60ac61dto = new Ac60ac61DTO();
/* 551 */       HashMap tmp = (HashMap)iterator.next();
/* 552 */       CopyIgnoreProperty.copyHashMap(tmp, ac60ac61dto);
/* 553 */       ac60ac61list.add(ac60ac61dto);
/*     */     } 
/* 555 */     outdto.setAc60ac61List(ac60ac61list);
/* 556 */     return outdto;
/*     */   }
/*     */   
/*     */   public BzdxxDTO tab8_2dbclick(Long eaz047) throws AppException {
/* 560 */     BzdxxDTO outdto = new BzdxxDTO();
/* 561 */     HBSession sess = HBUtil.getHBSession();
/* 562 */     String querySQL_ac83 = "select a.aae019,b.aaa037 from ac83 a,aa17 b where a.aaa036=b.aaa036 and a.eaz047=" + eaz047;
/* 563 */     CommonQueryBS query = new CommonQueryBS();
/* 564 */     query.setConnection(sess.connection());
/* 565 */     query.setQuerySQL(querySQL_ac83);
/* 566 */     Vector<?> vector = query.query();
/* 567 */     List<Ac82ac83DTO> ac82ac83list = new ArrayList<Ac82ac83DTO>();
/* 568 */     Iterator<?> iterator = vector.iterator();
/* 569 */     while (iterator.hasNext()) {
/* 570 */       Ac82ac83DTO ac82ac83dto = new Ac82ac83DTO();
/* 571 */       HashMap tmp = (HashMap)iterator.next();
/* 572 */       CopyIgnoreProperty.copyHashMap(tmp, ac82ac83dto);
/* 573 */       ac82ac83list.add(ac82ac83dto);
/*     */     } 
/* 575 */     outdto.setAc82ac83List(ac82ac83list);
/* 576 */     return outdto;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\archivequery\ArchiveQueryVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
