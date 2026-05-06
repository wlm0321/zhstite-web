/*     */ package WEB.com.insigma.siis.local.module.medicalmgmt.medicalretirebenefit;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PeopertyDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelInsuranceBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelInsuranceDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ShuXingAlterBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac05;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac10;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac22;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac25;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.ShuXingAlterEventBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.ArchivesPublicBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.entity.Aa50;
/*     */ import com.insigma.siis.local.business.common.entity.Ea31;
/*     */ import com.insigma.siis.local.business.common.search.CorpInfoDTO;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.FreelanceFillYearBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.bs.MedicalAccountBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.bs.MedicalCommonBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.entity.Kcit;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalretirebenefit.MedInsurDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalretirebenefit.MedicalRetireBenefitBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalretirebenefit.MedicalRetireBenefitDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.SearchDTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac20DTO;
/*     */ import com.insigma.siis.local.module.medicalmgmt.medicalretirebenefit.MedicalRetireFormDTO;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Date;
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
/*     */ public class MedicalRetirebenefitVS
/*     */   extends VSSupport
/*     */ {
/*     */   public MedicalRetireBenefitDTO basicVerify(SearchDTO sdto) throws Exception {
/*  61 */     MedicalRetireBenefitDTO dto = new MedicalRetireBenefitDTO();
/*  62 */     PersonnelInsuranceDTO personnelInsuranceDTO = (new MedicalRetireBenefitBS()).getPersonnelInsuranceOne((new Long(sdto.getAac001())).longValue(), "20");
/*  63 */     if (!personnelInsuranceDTO.getAac008().equals("1")) {
/*  64 */       throw new AppException("璇ヤ汉鍛樻病鏈夊弬鍔犲尰鐤椾繚闄╋紒");
/*     */     }
/*  66 */     dto.setAaz001(personnelInsuranceDTO.getAaz001());
/*  67 */     dto.setEae007(DateUtil.sysDateToNum());
/*  68 */     MedicalRetireBenefitBS medicalRetireBenefitBS = new MedicalRetireBenefitBS();
/*  69 */     int aic162 = 0;
/*  70 */     List<Ac10> list = (new FreelanceFillYearBS()).getMedicareMonth(Long.valueOf(sdto.getAac001()));
/*  71 */     for (Ac10 ac10 : list) {
/*  72 */       if (ac10.getAac155().equals("EKC002")) {
/*  73 */         dto.setEkc002(Long.valueOf(ac10.getAac156()));
/*     */       }
/*  75 */       if (ac10.getAac155().equals("AIC162")) {
/*  76 */         dto.setAic162(DateUtil.compactStringToDate(String.valueOf(ac10.getAac156()) + "01"));
/*  77 */         aic162 = Integer.valueOf(ac10.getAac156()).intValue();
/*     */       } 
/*     */     } 
/*  80 */     if (aic162 == 0) {
/*  81 */       dto.setAic162((new SysCal()).getSysdate());
/*  82 */       aic162 = Integer.valueOf(DateUtil.sysDateToNum().toString()).intValue();
/*     */     } 
/*     */     
/*  85 */     if (personnelInsuranceDTO.getAaz001().longValue() == 1169L || personnelInsuranceDTO.getAaz001().longValue() == 47206L || personnelInsuranceDTO.getAaz001().longValue() == 19471L) {
/*  86 */       dto.setAaz001(Long.valueOf(125741L));
/*  87 */       dto.setEae007(Long.valueOf((DateUtil.addMonths(aic162, 2) * 100 + 1)));
/*     */     } 
/*     */     
/*  90 */     if (personnelInsuranceDTO.getAaz001().longValue() == 246852L) {
/*  91 */       dto.setAaz001(Long.valueOf(249042L));
/*  92 */       dto.setEae007(Long.valueOf((DateUtil.addMonths(aic162, 2) * 100 + 1)));
/*     */     } 
/*     */     
/*  95 */     if (personnelInsuranceDTO.getAaz001().longValue() == 3689L) {
/*  96 */       dto.setAaz001(Long.valueOf(216876L));
/*  97 */       dto.setEae007(Long.valueOf((DateUtil.addMonths(aic162, 2) * 100 + 1)));
/*     */     } 
/*     */     
/* 100 */     if (personnelInsuranceDTO.getAaz001().longValue() == 246853L) {
/* 101 */       dto.setAaz001(Long.valueOf(249043L));
/* 102 */       dto.setEae007(Long.valueOf((DateUtil.addMonths(aic162, 2) * 100 + 1)));
/*     */     } 
/* 104 */     CorpInfoDTO corpInfoDTO = medicalRetireBenefitBS.getCorpInfoByCode(dto.getAaz001());
/* 105 */     dto.setAab004(corpInfoDTO.getAab004());
/* 106 */     dto.setAab001(corpInfoDTO.getAab001());
/*     */     
/* 108 */     dto.setAaz289(personnelInsuranceDTO.getAaz289().toString());
/*     */ 
/*     */     
/* 111 */     String eac070 = personnelInsuranceDTO.getEac070();
/* 112 */     if (eac070.equals("0"))
/* 113 */       throw new AppException("璇ヤ汉鍛樿繕鏈姙鐞嗗尰淇濋€€浼戝噺鍛樹笟鍔★紒"); 
/* 114 */     if (eac070.equals("2"))
/* 115 */       throw new AppException("璇ヤ汉鍛樺尰淇濆凡缁忛€€浼?涓嶈兘鍦ㄥ姙鐞嗘涓氬姟锛?); 
/* 116 */     if (eac070.equals("4")) {
/* 117 */       throw new AppException("璇ヤ汉鍛樺尰淇濆凡缁忛€€鑱?涓嶈兘鍦ㄥ姙鐞嗘涓氬姟锛?);
/*     */     }
/*     */     try {
/* 120 */       Date date = new Date();
/* 121 */       HashMap hp = MedicalCommonBS.getQualification1(new Long(sdto.getAac001()), date);
/* 122 */       hp.get(Integer.valueOf(3));
/*     */ 
/*     */       
/* 125 */       dto.setEkc009((String)hp.get(Integer.valueOf(3)));
/* 126 */     } catch (Exception exception) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 133 */     dto.setEkc008(medicalRetireBenefitBS.calculateBenefit(sdto.getAac001()));
/* 134 */     dto.setFlag(personnelInsuranceDTO.getFlag());
/* 135 */     dto.setMedinsur(medicalRetireBenefitBS.getMedInsurInfo(sdto));
/*     */     
/* 137 */     String flag = "0";
/* 138 */     String s = " select  count(1) from  ac02 b,ac20ac25 a  where    a.aae140 in ('22') and a.aac031='1'  and a.aac001=b.aac001 and b.eac070='1' and a.aac001=" + sdto.getAac001();
/* 139 */     HBSession session = HBUtil.getHBSession();
/*     */     
/* 141 */     if (session.createSQLQuery(s).uniqueResult().toString().equals("0")) {
/* 142 */       s = " select  count(1) from  ac02 b,ac20ac25 a  where    a.aae140 in ('23') and a.aac031='1'  and b.eac070='1' and a.aac001=b.aac001 and a.aac001=" + sdto.getAac001();
/* 143 */       if (!session.createSQLQuery(s).uniqueResult().toString().equals("0"))
/*     */       {
/*     */         
/* 146 */         flag = "2";
/*     */       }
/*     */     } else {
/* 149 */       flag = "1";
/*     */     } 
/*     */     
/* 152 */     dto.setBzflag(flag);
/* 153 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<MedInsurDTO> doaaz289(SearchDTO sdto) throws Exception {
/* 161 */     String[] ss = (String[])null;
/*     */     
/* 163 */     HBSession session = HBUtil.getHBSession();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 175 */     SysCal syscal = new SysCal();
/* 176 */     CommonQueryBS query = new CommonQueryBS();
/* 177 */     query.setConnection(session.connection());
/* 178 */     StringBuffer buffer = new StringBuffer();
/*     */ 
/*     */     
/* 181 */     if (sdto.getFlag().equals("1")) {
/* 182 */       buffer.append(" select aaz289,aaa044,k.aae140 from aa05 k ,ka_tx b  where b.eke028='11' and inStr(b.eke030,k.aaz289,1,1)>0 and    k.aae100='1'  and  " + syscal.getPjym() + " between AAE041 and AAE042 ");
/*     */     }
/* 184 */     else if (sdto.getFlag().equals("2")) {
/* 185 */       buffer.append(" select aaz289,aaa044,k.aae140 from aa05 k ,ka_tx b  where b.eke028='12' and inStr(b.eke030,k.aaz289,1,1)>0  and   k.aae100='1'   and  " + syscal.getPjym() + " between AAE041 and AAE042  ");
/*     */     } else {
/*     */       
/* 188 */       buffer.append(" select aaz289,aaa044,k.aae140 from aa05 k ,ka_tx b  where b.eke029='" + sdto.getAaz289() + "' and inStr(b.eke030,k.aaz289,1,1)>0 and   k.aae100='1'  and  " + syscal.getPjym() + " between AAE041 and AAE042  " + "   ");
/*     */     } 
/*     */     
/* 191 */     buffer.append(" order by aaz289");
/* 192 */     query.setQuerySQL(buffer.toString());
/* 193 */     Vector<?> vector = query.query();
/* 194 */     Iterator<?> iterator = vector.iterator();
/* 195 */     List<MedInsurDTO> list = null;
/* 196 */     if (iterator.hasNext()) {
/* 197 */       list = new ArrayList<MedInsurDTO>();
/* 198 */       while (iterator.hasNext()) {
/* 199 */         MedInsurDTO meddto = new MedInsurDTO();
/* 200 */         HashMap tmp = (HashMap)iterator.next();
/*     */         
/* 202 */         CopyEventBeanExtends.copyHashMap(tmp, meddto);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 212 */         list.add(meddto);
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 217 */     return list;
/*     */   }
/*     */ 
/*     */   
/*     */   public void save(MedicalRetireFormDTO medicalRetireFormDTO) throws AppException {
/* 222 */     HBSession session = HBUtil.getHBSession();
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 227 */     Long aaz002 = BusinessLogBS.initializeBusLog("K10055", "2");
/*     */     
/* 229 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "KCIT");
/*     */ 
/*     */     
/* 232 */     PersonnelInsuranceDTO personelDto = (new PersonnelInsuranceBS())
/* 233 */       .getPersonnelInsuranceOne(medicalRetireFormDTO.getAac001().longValue(), "20");
/*     */ 
/*     */     
/* 236 */     SysCal syscal = new SysCal();
/*     */     
/* 238 */     MedicalRetireBenefitDTO dto = new MedicalRetireBenefitDTO();
/*     */     
/* 240 */     dto.setAaz002(aaz002);
/* 241 */     dto.setAaz308(aaz308);
/* 242 */     dto.setAae002(syscal.getPjym());
/*     */     
/* 244 */     CopyEventBeanExtends.copy(medicalRetireFormDTO, dto);
/* 245 */     MedicalRetireBenefitBS medicalRetireBenefitBS = new MedicalRetireBenefitBS();
/* 246 */     if (dto.getAaz001().longValue() == 125741L || dto.getAaz001().longValue() == 249042L || dto.getAaz001().longValue() == 216876L || dto.getAaz001().longValue() == 249043L) {
/* 247 */       dto.setAae013("鑷皨鑱屼笟閫€浼戝緟閬囦韩鍙楀紑濮嬩负缂磋垂涓嬫湀");
/*     */     }
/* 249 */     medicalRetireBenefitBS.save(dto);
/* 250 */     List<Ac20> dd = medicalRetireBenefitBS.saveToLong(dto);
/* 251 */     dto.setAc20(dd);
/*     */ 
/*     */     
/* 254 */     medicalRetireBenefitBS.saveToadd(dto);
/* 255 */     session.flush();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 268 */     AuditManager.addAudit(aaz002);
/*     */   }
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 273 */     String flag = "";
/* 274 */     Long aac001 = Long.valueOf(0L);
/* 275 */     String s = "20";
/* 276 */     List<Ac20DTO> list_ac20 = new ArrayList<Ac20DTO>();
/* 277 */     HBSession session = HBUtil.getHBSession();
/* 278 */     ArchivesPublicBS bs = new ArchivesPublicBS();
/* 279 */     MedicalRetireBenefitBS medicalRetireBenefitBS = new MedicalRetireBenefitBS();
/* 280 */     ShuXingAlterEventBS sxbs = new ShuXingAlterEventBS();
/* 281 */     Query query = session.createQuery(" from Aa50 a where a.aaz002 =:aaz002  and aaz309='AC05' order by a.aaz308  ");
/* 282 */     query.setLong("aaz002", aaz002.longValue());
/* 283 */     List<Aa50> listAa50 = query.list();
/* 284 */     List<Ac05> listAc05 = new ArrayList<Ac05>();
/* 285 */     for (int i = 0; i < listAa50.size(); i++) {
/* 286 */       medicalRetireBenefitBS.load(((Aa50)listAa50.get(i)).getAaz308());
/*     */     }
/*     */ 
/*     */     
/* 290 */     query = session.createQuery(" from Aa50 a where a.aaz002 =:aaz002  and aaz309='AC22' order by a.aaz308  ");
/* 291 */     query.setLong("aaz002", aaz002.longValue());
/* 292 */     listAa50 = query.list();
/* 293 */     String xianzflag = "";
/* 294 */     for (int j = 0; j < listAa50.size(); j++) {
/* 295 */       Ac22 ac22 = (Ac22)session.load(Ac22.class, ((Aa50)listAa50.get(j)).getAaz308());
/* 296 */       if (ac22.getEzd001().equals("27") && ac22.getAae140().equals("20")) {
/* 297 */         xianzflag = "27";
/*     */       }
/* 299 */       flag = ac22.getEzd002();
/* 300 */       if (flag.equals("0")) {
/*     */         
/* 302 */         Ac20DTO ac20 = new Ac20DTO();
/* 303 */         CopyEventBeanExtends.copy(ac22, ac20);
/* 304 */         flag = ac22.getEzd002();
/* 305 */         ac20.setAae031(ac22.getAae030());
/* 306 */         ac20.setAac031("1");
/* 307 */         Ea31 ea31 = new Ea31();
/* 308 */         List<Ac25> lac25 = session.createQuery("from Ac25 where aac031=1 and  aaz159=" + ac22.getAaz159()).list();
/* 309 */         if (lac25.isEmpty()) {
/* 310 */           Ac20 ac201 = (Ac20)session.createQuery("from Ac20 where aac031=1 and  aaz159=" + ac22.getAaz159()).uniqueResult();
/*     */           
/* 312 */           CopyEventBeanExtends.copy(ac201, ea31);
/* 313 */           session.delete(ac201);
/*     */         } else {
/* 315 */           Ac25 ac25 = lac25.get(0);
/* 316 */           CopyEventBeanExtends.copy(ac25, ea31);
/* 317 */           session.delete(ac25);
/*     */         } 
/* 319 */         ea31.setEac123(Long.valueOf(HBUtil.getSequence("SQ_EAC123")));
/* 320 */         ea31.setAae031(ac22.getAae030());
/*     */         
/* 322 */         session.save(ea31);
/* 323 */         Ac20 c = new Ac20();
/* 324 */         CopyEventBeanExtends.copy(ac22, c);
/* 325 */         c.setAac031("1");
/* 326 */         c.setAaz308(((Aa50)listAa50.get(j)).getAaz308());
/* 327 */         c.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 328 */         session.save(c);
/*     */       }
/*     */       else {
/*     */         
/* 332 */         Ea31 ea31 = new Ea31();
/* 333 */         List<Ac25> lac25 = session.createQuery("from Ac25 where aac031=1 and  aaz159=" + ac22.getAaz159()).list();
/* 334 */         if (lac25.isEmpty()) {
/* 335 */           Ac20 ac20 = (Ac20)session.createQuery("from Ac20 where aac031=1 and  aaz159=" + ac22.getAaz159()).uniqueResult();
/*     */           
/* 337 */           CopyEventBeanExtends.copy(ac20, ea31);
/* 338 */           ac20.setAac031("3");
/* 339 */           ac20.setAaz308(((Aa50)listAa50.get(j)).getAaz308());
/* 340 */           ac20.setEaz132("5");
/* 341 */           ac20.setAae030(ac22.getAae030());
/* 342 */           session.update(ac20);
/*     */         } else {
/* 344 */           s = "25";
/* 345 */           Ac25 ac25 = lac25.get(0);
/*     */           
/* 347 */           CopyEventBeanExtends.copy(ac25, ea31);
/* 348 */           session.delete(ac25);
/*     */         } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 358 */         ea31.setEac123(Long.valueOf(HBUtil.getSequence("SQ_EAC123")));
/* 359 */         ea31.setAae031(ac22.getAae030());
/*     */         
/* 361 */         session.save(ea31);
/* 362 */         Ac25 c = new Ac25();
/* 363 */         CopyEventBeanExtends.copy(ac22, c);
/* 364 */         c.setAac031("1");
/* 365 */         c.setAaz308(((Aa50)listAa50.get(j)).getAaz308());
/* 366 */         c.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 367 */         if (s.equals("20")) {
/* 368 */           session.save(c);
/*     */         }
/*     */         else {
/*     */           
/* 372 */           session.save(c);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 378 */     query = session.createQuery(" from Aa50 a where a.aaz002 =:aaz002  and aaz309='KCIT' order by a.aaz308  ");
/* 379 */     query.setLong("aaz002", aaz002.longValue());
/* 380 */     listAa50 = query.list();
/* 381 */     Kcit kcit = (Kcit)session.createQuery("from Kcit where aaz308=" + ((Aa50)listAa50.get(0)).getAaz308()).uniqueResult();
/*     */     
/* 383 */     ShuXingAlterBS sxAlter = new ShuXingAlterBS();
/* 384 */     PeopertyDTO dto_old = sxAlter.getPeopertyDTO(kcit.getAac001());
/* 385 */     if (!xianzflag.equals("27")) {
/*     */       
/*     */       try {
/*     */         
/* 389 */         Date date = HBUtil.getSysdate();
/* 390 */         if (kcit.getAae013() != null && kcit.getAae013().equals("鑷皨鑱屼笟閫€浼戝緟閬囦韩鍙楀紑濮嬩负缂磋垂涓嬫湀")) {
/* 391 */           date = DateUtil.addDays(DateUtil.compactStringToDate(kcit.getEac061() + "01"), -1);
/*     */         }
/* 393 */         String akc021 = MedicalCommonBS.getMedRetiredMgmtFor(kcit.getAac001().toString(), "1", dto_old.getEac076(), dto_old.getEac078(), dto_old.getEac077(), "2", date, SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 394 */       } catch (Exception e) {
/* 395 */         throw new AppException("鑾峰彇鍖荤枟绫诲埆鍑洪敊", e);
/*     */       } 
/*     */     }
/* 398 */     List sss = session.createSQLQuery(
/* 399 */         " select to_char(aaz159),ezd001 from ac20ac25   where aac031 in ('1','2')\n                         and aac001=" + 
/*     */         
/* 401 */         kcit.getAac001() + " and aae140 ='20' \n" + 
/* 402 */         "                         and substr(aae030,1,6)<=to_char(sysdate,'yyyyMM')\n" + 
/* 403 */         "                         and to_char(sysdate,'yyyyMM')<=nvl(substr(aae031,1,6),999999)")
/* 404 */       .list();
/*     */     
/* 406 */     if (!sss.isEmpty()) {
/* 407 */       String kk = (String)((Object[])sss.get(0))[0];
/*     */ 
/*     */ 
/*     */       
/* 411 */       MedicalAccountBS.initMeAccuInfo(new Long(DateUtil.sysDateToNum().toString().substring(0, 4)), kcit.getAac001(), new Long(kk), (String)((Object[])sss.get(0))[1]);
/*     */     } 
/* 413 */     PersonmedaccountFill(aaz002);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void PersonmedaccountFill(Long aaz002) throws AppException {
/* 420 */     HBSession session = HBUtil.getHBSession();
/* 421 */     session.flush();
/* 422 */     SysCal syscal = new SysCal();
/* 423 */     String aae011 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/*     */     try {
/* 425 */       CallableStatement proc = session.connection().prepareCall(
/* 426 */           "{call sbp_fundcollect.p_personmedaccounfill(?,?,?,?,?)}");
/* 427 */       proc.setLong(1, aaz002.longValue());
/* 428 */       proc.setLong(2, syscal.getOpym().longValue());
/* 429 */       proc.setString(3, aae011);
/* 430 */       proc.registerOutParameter(4, 4);
/* 431 */       proc.registerOutParameter(5, 12);
/* 432 */       proc.execute();
/* 433 */       int return_ret = proc.getInt(4);
/* 434 */       String return_msg = proc.getString(5);
/* 435 */       proc.close();
/* 436 */       if (return_ret == -1) {
/* 437 */         throw new AppException(return_msg);
/*     */       }
/* 439 */     } catch (Exception e) {
/* 440 */       throw new AppException("璋冪敤鍖讳繚涓处琛ュ垝瀛樺偍杩囩▼寮傚父", e);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\medicalretirebenefit\MedicalRetirebenefitVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
