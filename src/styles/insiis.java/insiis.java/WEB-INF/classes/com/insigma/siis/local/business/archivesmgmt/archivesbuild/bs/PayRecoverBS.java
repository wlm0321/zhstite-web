/*     */ package WEB.com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.Ab02DataDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.Ac25DTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.BatchInsureAndTerminateDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PayRecoverDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PeopertyDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ShuXingAlterBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac05;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac10;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac21;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac22;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac25;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ac24;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ac30;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ac31;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ea31;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.bs.MedicalCommonBS;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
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
/*     */ public class PayRecoverBS
/*     */   extends BSSupport
/*     */ {
/*     */   private List<Ac05> ac05List;
/*     */   
/*     */   public PayRecoverBS() {
/*  54 */     if (this.ac05List == null) {
/*  55 */       this.ac05List = new ArrayList<Ac05>();
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Ac25DTO> checkPerson(Long aac001) throws AppException {
/*  62 */     StringBuffer sql = new StringBuffer();
/*  63 */     sql
/*  64 */       .append("select a.aae140,a.aac008,decode(b.aac031,null,'3',b.aac031) aac031 from ac02 a,ac25 b where a.aaz159=b.aaz159(+) and a.aae140 like '2%' and a.aac008='1' and b.aac001=" + 
/*  65 */         aac001);
/*  66 */     HBSession sess = HBUtil.getHBSession();
/*  67 */     CommonQueryBS query = new CommonQueryBS();
/*  68 */     query.setConnection(sess.connection());
/*  69 */     query.setQuerySQL(sql.toString());
/*  70 */     Vector<?> vector = query.query();
/*  71 */     Iterator<?> iterator = vector.iterator();
/*  72 */     List<Ac25DTO> list = new ArrayList<Ac25DTO>();
/*  73 */     if (iterator.hasNext()) {
/*  74 */       while (iterator.hasNext()) {
/*  75 */         HashMap tmp = (HashMap)iterator.next();
/*  76 */         Ac25DTO dto = new Ac25DTO();
/*  77 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/*  78 */         list.add(dto);
/*     */       } 
/*     */     } else {
/*  81 */       return null;
/*     */     } 
/*  83 */     return list;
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
/*     */   public List<Ac25DTO> personinsurecheck(Long aac001) throws AppException {
/*  95 */     HBSession session = HBUtil.getHBSession();
/*  96 */     Query query_ac25 = session
/*  97 */       .createQuery("SELECT a FROM Ac25 a,Ac02 b WHERE a.aaz159=b.aaz159 and a.aae140 like '2%' and a.aac031 ='3' and  a.aac001=" + 
/*     */         
/*  99 */         aac001);
/* 100 */     List<Ac25DTO> ac25Lst = query_ac25.list();
/* 101 */     if (ac25Lst != null && !ac25Lst.isEmpty()) {
/* 102 */       return ac25Lst;
/*     */     }
/* 104 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean checkAac008(Long aac001) throws AppException {
/* 109 */     HBSession session = HBUtil.getHBSession();
/* 110 */     Query query_ac02 = session.createQuery("SELECT a FROM Ac02 a WHERE a.aac008='1' and  a.aac001=" + 
/* 111 */         aac001);
/* 112 */     List<Ac02> ac02Lst = query_ac02.list();
/* 113 */     if (ac02Lst.size() < 1) {
/* 114 */       return false;
/*     */     }
/* 116 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Ac25DTO> checkAae140Byaaz001two(Long aac001) throws AppException {
/* 124 */     StringBuffer sql = new StringBuffer();
/* 125 */     sql.append("select b.* from ac25 b where b.aac001=" + aac001);
/* 126 */     HBSession sess = HBUtil.getHBSession();
/* 127 */     CommonQueryBS query = new CommonQueryBS();
/* 128 */     query.setConnection(sess.connection());
/* 129 */     query.setQuerySQL(sql.toString());
/* 130 */     Vector<?> vector = query.query();
/* 131 */     Iterator<?> iterator = vector.iterator();
/* 132 */     List<Ac25DTO> list = new ArrayList<Ac25DTO>();
/* 133 */     if (iterator.hasNext()) {
/* 134 */       while (iterator.hasNext()) {
/* 135 */         HashMap tmp = (HashMap)iterator.next();
/* 136 */         Ac25DTO dto = new Ac25DTO();
/* 137 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 138 */         list.add(dto);
/*     */       } 
/*     */     } else {
/* 141 */       return null;
/*     */     } 
/* 143 */     return list;
/*     */   }
/*     */   
/*     */   public boolean checkAac001(Long aac001) throws AppException {
/* 147 */     HBSession session = HBUtil.getHBSession();
/* 148 */     Query query_ac02 = session
/* 149 */       .createQuery("select a from ac02 a where a.aac008='1' and a.aac001=" + 
/* 150 */         aac001);
/* 151 */     List<Ac02> ac02Lst = query_ac02.list();
/* 152 */     if (ac02Lst != null && !ac02Lst.isEmpty()) {
/* 153 */       return true;
/*     */     }
/* 155 */     return false;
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
/*     */   public List<Ac25> checkInsuPay(Long aac001) throws AppException {
/* 167 */     HBSession session = HBUtil.getHBSession();
/* 168 */     Query query_ac25 = session
/* 169 */       .createQuery("from Ac25 where  aac001=:aac001 and aac031='1'");
/* 170 */     query_ac25.setLong("aac001", aac001.longValue());
/* 171 */     List<Ac25> list = query_ac25.list();
/* 172 */     if (list == null || list.isEmpty()) {
/* 173 */       return null;
/*     */     }
/* 175 */     List<Ac25> list1 = new ArrayList<Ac25>();
/* 176 */     for (int j = 0; j < list.size(); j++) {
/* 177 */       if (((Ac25)list.get(j)).getAae140().equals("20")) {
/* 178 */         list1.add(list.get(j));
/*     */       }
/*     */     } 
/* 181 */     return list1;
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
/*     */   public List<BatchInsureAndTerminateDTO> checkPersonUnits(Long aaz001) throws AppException {
/* 196 */     StringBuffer sql = new StringBuffer();
/* 197 */     sql
/* 198 */       .append("select distinct a.aac001,a.aac003,a.aae135 from ac01 a,ac25 b where a.aac001=b.aac001 and b.aaz001=" + 
/* 199 */         aaz001);
/* 200 */     sql
/* 201 */       .append(" union All select distinct a.aac001,a.aac003,a.aae135 from ac01 a, ea31 b where a.aac001=b.aac001  and b.aaz001=" + 
/* 202 */         aaz001);
/* 203 */     HBSession sess = HBUtil.getHBSession();
/* 204 */     CommonQueryBS query = new CommonQueryBS();
/* 205 */     query.setConnection(sess.connection());
/* 206 */     query.setQuerySQL(sql.toString());
/* 207 */     Vector<?> vector = query.query();
/* 208 */     Iterator<?> iterator = vector.iterator();
/* 209 */     List<BatchInsureAndTerminateDTO> list = new ArrayList<BatchInsureAndTerminateDTO>();
/* 210 */     if (iterator.hasNext()) {
/* 211 */       while (iterator.hasNext()) {
/* 212 */         HashMap tmp = (HashMap)iterator.next();
/* 213 */         BatchInsureAndTerminateDTO ac01 = new BatchInsureAndTerminateDTO();
/* 214 */         CopyIgnoreProperty.copyHashMap(tmp, ac01);
/* 215 */         list.add(ac01);
/*     */       } 
/*     */     } else {
/* 218 */       return null;
/*     */     } 
/* 220 */     return list;
/*     */   }
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 225 */     if (this.ac05List != null && !this.ac05List.isEmpty()) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 249 */       HBSession session = HBUtil.getHBSession();
/* 250 */       String aae011 = SysUtil.getCacheCurrentUser().getUser()
/* 251 */         .getUsername();
/* 252 */       SysCal syscal = new SysCal();
/* 253 */       Long aac001 = Long.valueOf(0L);
/* 254 */       for (int i = 0; i < this.ac05List.size(); i++) {
/* 255 */         Long aaz157 = ((Ac05)this.ac05List.get(i)).getAaz157();
/* 256 */         Query query_ac25 = session
/* 257 */           .createQuery("from Ac25 a where a.aaz157=:aaz157");
/* 258 */         query_ac25.setLong("aaz157", aaz157.longValue());
/* 259 */         List<Ac25> ac25Lst = query_ac25.list();
/* 260 */         if (ac25Lst != null && !ac25Lst.isEmpty()) {
/* 261 */           Ac25 ac25 = ac25Lst.get(0);
/* 262 */           aac001 = ac25.getAac001();
/* 263 */           Ea31 ea31 = new Ea31();
/* 264 */           CopyEventBeanExtends.copy(ac25, ea31);
/* 265 */           ea31.setEac123(
/* 266 */               Long.valueOf(HBUtil.getSequence("SQ_EAC123")));
/* 267 */           ea31.setAae031(((Ac05)this.ac05List.get(i)).getAae035());
/* 268 */           ea31.setAae002(syscal.getOpym());
/* 269 */           session.save(ea31);
/* 270 */           ac25.setAac031("1");
/* 271 */           ac25.setAae002(syscal.getOpym());
/* 272 */           session.update(ac25);
/*     */         } 
/*     */       } 
/*     */ 
/*     */       
/* 277 */       Ac10 ac10 = new Ac10();
/* 278 */       if (aac001.longValue() != 0L) {
/* 279 */         Query query_ac10 = session
/* 280 */           .createQuery("from Ac10 a where a.aac001 =:aac001 and a.aac155='EAC201'");
/* 281 */         query_ac10.setLong("aac001", aac001.longValue());
/* 282 */         List<Ac10> ac10Lst = query_ac10.list();
/* 283 */         if (ac10Lst != null && !ac10Lst.isEmpty()) {
/* 284 */           ac10 = ac10Lst.get(0);
/* 285 */           ac10.setAac156("1");
/* 286 */           session.update(ac10);
/*     */         } else {
/* 288 */           ac10.setAaz305(
/* 289 */               Long.valueOf(HBUtil.getSequence("SQ_AAZ305")));
/* 290 */           ac10.setAac001(aac001);
/* 291 */           ac10.setAac155("EAC201");
/* 292 */           ac10.setAac156("1");
/* 293 */           session.save(ac10);
/*     */         } 
/*     */         
/* 296 */         ShuXingAlterBS sxAlter = new ShuXingAlterBS();
/* 297 */         PeopertyDTO dto_old = sxAlter.getPeopertyDTO(aac001);
/* 298 */         Date aae035 = DateUtil.compactStringToDate(
/* 299 */             String.valueOf(syscal.getOpym() + "01"));
/*     */         try {
/* 301 */           String akc021 = MedicalCommonBS.getChangeQualification(
/* 302 */               String.valueOf(aac001), "2", dto_old.getEac076(), 
/* 303 */               dto_old.getEac078(), dto_old.getEac077(), "0", 
/* 304 */               aae035, 
/* 305 */               SysUtil.getCacheCurrentUser().getUser().getUsername(), Long.valueOf(0L));
/* 306 */         } catch (Exception e) {
/* 307 */           throw new AppException("鑾峰彇鍖荤枟绫诲埆鍑洪敊", e);
/*     */         } 
/*     */       } 
/* 310 */       session.flush();
/*     */       
/*     */       try {
/* 313 */         CallableStatement proc = session
/* 314 */           .connection()
/* 315 */           .prepareCall(
/* 316 */             "{call SBP_FUNDCOLLECT.p_Personmedaccounthandle(?,?,?,?,?,?)}");
/* 317 */         proc.setLong(1, aaz002.longValue());
/* 318 */         proc.setLong(2, syscal.getOpym().longValue());
/* 319 */         proc.setString(3, "0");
/* 320 */         proc.setString(4, aae011);
/* 321 */         proc.registerOutParameter(5, 4);
/* 322 */         proc.registerOutParameter(6, 12);
/* 323 */         proc.execute();
/* 324 */         int return_ret = proc.getInt(5);
/* 325 */         String return_msg = proc.getString(6);
/* 326 */         proc.close();
/* 327 */         if (return_ret == -1) {
/* 328 */           throw new AppException(return_msg);
/*     */         }
/* 330 */       } catch (Exception e) {
/* 331 */         throw new AppException("璋冪敤鍖讳繚涓笎棰勫垝娓呴€€瀛樺偍杩囩▼寮傚父", e);
/*     */       } 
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/* 439 */     Query query_ac05 = HBUtil.getHBSession().createQuery(
/* 440 */         "from Ac05 a where a.aaz308=:aaz308");
/* 441 */     query_ac05.setLong("aaz308", aaz308.longValue());
/* 442 */     List<Ac05> ac05Lst = query_ac05.list();
/* 443 */     if (ac05Lst != null && !ac05Lst.isEmpty()) {
/* 444 */       this.ac05List.addAll(ac05Lst);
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
/*     */   public Object save(PayRecoverDTO dto) throws AppException {
/* 458 */     HBSession sess = HBUtil.getHBSession();
/* 459 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 460 */     String name = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 461 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/* 462 */     SysCal syscal = new SysCal();
/* 463 */     eventDto.setAaz002(dto.getAaz002());
/* 464 */     List<Ab02DataDTO> listLst = dto.getAb02List();
/* 465 */     List<Ac25DTO> list = checkAae140Byaaz001two(dto.getAac001());
/* 466 */     for (int j = 0; j < listLst.size(); j++) {
/* 467 */       if (list != null && !list.isEmpty()) {
/* 468 */         for (int k = 0; k < list.size(); k++) {
/* 469 */           if (((Ac25DTO)list.get(k)).getAae140().substring(0, 1).equals("2") && (
/* 470 */             (Ac25DTO)list.get(k)).getAac031().equals("3")) {
/* 471 */             Long aaz308 = null;
/* 472 */             eventDto.setAaz309("AC05");
/*     */             try {
/* 474 */               aaz308 = 
/* 475 */                 BusinessLogBS.initializeBusEvent(eventDto);
/* 476 */             } catch (Exception e) {
/* 477 */               throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */             } 
/* 479 */             Ac05 ac05 = new Ac05();
/* 480 */             ac05.setAaz308(aaz308);
/* 481 */             ac05.setAac050(dto.getAac050());
/* 482 */             ac05.setAaz159(
/* 483 */                 Long.valueOf(((Ac25DTO)list.get(k)).getAaz159().longValue()));
/* 484 */             ac05.setAaz157(
/* 485 */                 Long.valueOf(((Ac25DTO)list.get(k)).getAaz157().longValue()));
/* 486 */             ac05.setAae035(Long.valueOf(dto.getAae035().longValue()));
/* 487 */             ac05.setAae160(dto.getAae160());
/* 488 */             ac05.setAae036(HBUtil.getSysdate());
/* 489 */             ac05.setAae011(name);
/* 490 */             sess.save(ac05);
/*     */             
/* 492 */             Ac24 ac24 = new Ac24();
/* 493 */             ac24.setAaz308(aaz308);
/* 494 */             ac24.setEae001("AC25");
/* 495 */             ac24.setAaz162(Long.valueOf(
/* 496 */                   HBUtil.getSequence("SQ_AAZ162")));
/* 497 */             ac24.setAae122("AAC031");
/* 498 */             ac24.setAae123(((Ac25DTO)list.get(k)).getAac031());
/* 499 */             ac24.setAae124("1");
/* 500 */             ac24.setAae121("涓汉缂磋垂鐘舵€?);
/* 501 */             sess.save(ac24);
/*     */           } 
/*     */         } 
/*     */       }
/*     */ 
/*     */ 
/*     */       
/* 508 */       List<Ac02> ac02Lst1 = bs.checkInsureInfo(dto.getAac001(), (
/* 509 */           (Ab02DataDTO)listLst.get(j)).getAae140());
/* 510 */       Long aaz159 = Long.valueOf(0L);
/* 511 */       if (ac02Lst1 == null || ac02Lst1.isEmpty()) {
/* 512 */         eventDto.setAaz309("AC21");
/* 513 */         Long aaz308 = null;
/*     */         try {
/* 515 */           aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 516 */         } catch (Exception e) {
/* 517 */           throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */         } 
/* 519 */         Ac21 ac21 = new Ac21();
/* 520 */         ac21.setAac033(dto.getAae035());
/* 521 */         ac21.setAic001(Long.valueOf(0L));
/* 522 */         aaz159 = Long.valueOf(HBUtil.getSequence("SQ_AAZ159"));
/* 523 */         ac21.setAaz159(aaz159);
/* 524 */         ac21.setAaz308(aaz308);
/* 525 */         ac21.setAac001(dto.getAac001());
/* 526 */         ac21.setAae140(((Ab02DataDTO)dto.getAb02List().get(j)).getAae140());
/* 527 */         ac21.setAac050(dto.getAac050());
/* 528 */         ac21.setAae030(dto.getAae035());
/* 529 */         ac21.setAab050(dto.getAae035());
/* 530 */         ac21.setEac086(((Ab02DataDTO)listLst.get(j)).getEac086());
/* 531 */         ac21.setAae206(dto.getAae035());
/* 532 */         ac21.setAae036(HBUtil.getSysdate());
/* 533 */         ac21.setAae011(name);
/* 534 */         ac21.setAae002(syscal.getOpym());
/* 535 */         sess.save(ac21);
/*     */       } else {
/* 537 */         Ac02 ac02 = ac02Lst1.get(0);
/* 538 */         if (!ac02.getAac008().equals("1")) {
/* 539 */           eventDto.setAaz309("AC21");
/* 540 */           Long aaz308 = null;
/*     */           try {
/* 542 */             aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 543 */           } catch (Exception e) {
/* 544 */             throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */           } 
/* 546 */           aaz159 = ((Ac02)ac02Lst1.get(0)).getAaz159();
/* 547 */           Ac21 ac21 = new Ac21();
/* 548 */           CopyEventBeanExtends.copy(ac02, ac21);
/* 549 */           ac21.setAaz308(aaz308);
/* 550 */           ac21.setEac086(((Ab02DataDTO)listLst.get(j)).getEac086());
/* 551 */           ac21.setAac050(dto.getAac050());
/* 552 */           if (ac21.getAae036() == null) {
/* 553 */             ac21.setAae036(HBUtil.getSysdate());
/*     */           }
/* 555 */           ac21.setAae030(dto.getAae035());
/* 556 */           ac21.setAae002(syscal.getOpym());
/* 557 */           sess.save(ac21);
/*     */         } else {
/* 559 */           aaz159 = ac02.getAaz159();
/* 560 */           ac02.setAae030(dto.getAae035());
/* 561 */           ac02.setEac086(((Ab02DataDTO)listLst.get(j)).getEac086());
/* 562 */           sess.update(ac02);
/*     */         } 
/*     */       } 
/*     */       
/* 566 */       if (list != null && !list.isEmpty()) {
/* 567 */         Ac25DTO ac25 = new Ac25DTO();
/* 568 */         int o = 0;
/* 569 */         for (int h = 0; h < list.size(); h++) {
/* 570 */           if (((Ac25DTO)list.get(h)).getAae140().equals((
/* 571 */               (Ab02DataDTO)listLst.get(j)).getAae140())) {
/* 572 */             ac25 = list.get(h);
/* 573 */             o = 1;
/*     */             break;
/*     */           } 
/*     */         } 
/* 577 */         if (o == 0) {
/* 578 */           ac25 = null;
/*     */         }
/*     */         
/* 581 */         eventDto.setAaz309("AC22");
/* 582 */         Long aaz308_ac22 = null;
/*     */         try {
/* 584 */           aaz308_ac22 = BusinessLogBS.initializeBusEvent(eventDto);
/* 585 */         } catch (Exception e) {
/* 586 */           throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */         } 
/* 588 */         Ac22 ac22 = new Ac22();
/* 589 */         ac22.setAaz308(aaz308_ac22);
/* 590 */         ac22.setAaz159(aaz159);
/* 591 */         if (ac25 != null) {
/* 592 */           ac22.setAaa027(ac25.getAaa027());
/* 593 */           ac22.setAac013(ac25.getAac013());
/*     */         } 
/* 595 */         ac22.setAaz001(dto.getAaz001());
/* 596 */         ac22.setAac001(((Ac25DTO)list.get(0)).getAac001());
/* 597 */         ac22.setAae140(((Ab02DataDTO)listLst.get(j)).getAae140());
/* 598 */         ac22.setEzd001(((Ab02DataDTO)listLst.get(j)).getEzd001());
/* 599 */         ac22.setEac066("110");
/* 600 */         ac22.setAae030(Long.valueOf(dto.getAae035().longValue()));
/* 601 */         ac22.setAac050(dto.getAac050());
/* 602 */         if (((Ab02DataDTO)listLst.get(j)).getAae140().equals("20")) {
/* 603 */           List<Ac02> ac02Lst = bs.findAc02(((Ac25DTO)list.get(0)).getAac001(), 
/* 604 */               "20");
/* 605 */           if (ac02Lst != null && !ac02Lst.isEmpty()) {
/* 606 */             if (((Ac02)ac02Lst.get(0)).getEac070().equals("2")) {
/* 607 */               if (Long.valueOf(((Ab02DataDTO)listLst.get(j)).getAaz289().longValue())
/* 608 */                 .longValue() == 2009L) {
/* 609 */                 ac22.setAaz289(Long.valueOf(2010L));
/* 610 */               } else if (Long.valueOf(((Ab02DataDTO)listLst.get(j)).getAaz289().longValue())
/* 611 */                 .longValue() == 2013L) {
/* 612 */                 ac22.setAaz289(Long.valueOf(2014L));
/*     */               } else {
/* 614 */                 ac22.setAaz289(Long.valueOf((
/* 615 */                       (Ab02DataDTO)listLst.get(j)).getAaz289().longValue()));
/*     */               } 
/*     */             } else {
/* 618 */               ac22.setAaz289(Long.valueOf((
/* 619 */                     (Ab02DataDTO)listLst.get(j)).getAaz289().longValue()));
/*     */             } 
/*     */           } else {
/* 622 */             ac22
/* 623 */               .setAaz289(Long.valueOf(((Ab02DataDTO)listLst.get(j))
/* 624 */                   .getAaz289().longValue()));
/*     */           } 
/*     */         } else {
/* 627 */           ac22.setAaz289(Long.valueOf(((Ab02DataDTO)listLst.get(j)).getAaz289().longValue()));
/*     */         } 
/* 629 */         ac22.setAab033(((Ab02DataDTO)listLst.get(j)).getAab033());
/* 630 */         ac22.setAic020(Double.valueOf(((Ab02DataDTO)listLst.get(j)).getAic020()));
/* 631 */         ac22.setAaz157(Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/* 632 */         ac22.setAae036(HBUtil.getSysdate());
/* 633 */         ac22.setAae002(syscal.getOpym());
/* 634 */         ac22.setAae011(name);
/* 635 */         sess.save(ac22);
/*     */       } else {
/* 637 */         eventDto.setAaz309("AC22");
/* 638 */         Long aaz308_ac22 = null;
/*     */         try {
/* 640 */           aaz308_ac22 = BusinessLogBS.initializeBusEvent(eventDto);
/* 641 */         } catch (Exception e) {
/* 642 */           throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */         } 
/* 644 */         Ac22 ac22 = new Ac22();
/* 645 */         ac22.setAaz308(aaz308_ac22);
/* 646 */         ac22.setAaz159(aaz159);
/* 647 */         ac22.setAaz001(dto.getAaz001());
/* 648 */         ac22.setAac001(dto.getAac001());
/* 649 */         ac22.setAae140(((Ab02DataDTO)listLst.get(j)).getAae140());
/* 650 */         ac22.setEzd001(((Ab02DataDTO)listLst.get(j)).getEzd001());
/* 651 */         ac22.setAae030(Long.valueOf(dto.getAae035().longValue()));
/* 652 */         ac22.setAac050(dto.getAac050());
/* 653 */         ac22.setAaz289(Long.valueOf(((Ab02DataDTO)listLst.get(j)).getAaz289().longValue()));
/* 654 */         ac22.setAab033(((Ab02DataDTO)listLst.get(j)).getAab033());
/* 655 */         ac22.setAic020(Double.valueOf(((Ab02DataDTO)listLst.get(j)).getAic020()));
/* 656 */         ac22.setAaz157(Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/* 657 */         ac22.setAae036(HBUtil.getSysdate());
/* 658 */         ac22.setAae011(name);
/* 659 */         ac22.setAae002(syscal.getOpym());
/* 660 */         sess.save(ac22);
/*     */       } 
/*     */     } 
/*     */     
/* 664 */     eventDto.setAaz309("AC30");
/* 665 */     Long aaz308_ac30 = null;
/*     */     try {
/* 667 */       aaz308_ac30 = BusinessLogBS.initializeBusEvent(eventDto);
/* 668 */     } catch (Exception e) {
/* 669 */       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */     } 
/*     */     
/* 672 */     Ac30 ac30 = new Ac30();
/* 673 */     ac30.setAaz308(aaz308_ac30);
/* 674 */     ac30.setAac001(Long.valueOf(dto.getAac001().longValue()));
/* 675 */     ac30.setAae035(Long.valueOf(dto.getAae035().longValue()));
/* 676 */     ac30.setAae160(dto.getAae160());
/* 677 */     ac30.setAae036(HBUtil.getSysdate());
/* 678 */     ac30.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 679 */     sess.save(ac30);
/*     */     
/* 681 */     Ac31 ac31 = new Ac31();
/* 682 */     ac31.setAae122("EAC201");
/* 683 */     ac31.setAaz205(Long.valueOf(HBUtil.getSequence("SQ_AAZ205")));
/* 684 */     ac31.setAae123("0");
/* 685 */     ac31.setAae124("1");
/* 686 */     ac31.setAaz308(aaz308_ac30);
/* 687 */     sess.save(ac31);
/*     */     
/* 689 */     return null;
/*     */   }
/*     */   
/*     */   public String getEac070(Long aac001, String aae140) throws AppException {
/*     */     String eac070;
/* 694 */     Query query_ac05 = HBUtil.getHBSession().createQuery(
/* 695 */         "from Ac02 a where a.aac001=:aac001 and a.aae140=:aae140");
/* 696 */     query_ac05.setLong("aac001", aac001.longValue());
/* 697 */     query_ac05.setString("aae140", aae140);
/* 698 */     List<Ac02> ac05Lst = query_ac05.list();
/*     */     
/* 700 */     if (ac05Lst != null && !ac05Lst.isEmpty()) {
/* 701 */       eac070 = ((Ac02)ac05Lst.get(0)).getEac070();
/*     */     } else {
/* 703 */       return null;
/*     */     } 
/* 705 */     return eac070;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\archivesbuild\bs\PayRecoverBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
