/*     */ package WEB.com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.BatchInsureAndTerminateDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PeopertyDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ShuXingAlterBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac05;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac10;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac21;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac22;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac25;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ac24;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ac30;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ac31;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.ArchivesPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.InsuranceRelation;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.InsuranceRelationInterFace;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.YearCal;
/*     */ import com.insigma.siis.local.business.common.entity.Ea30;
/*     */ import com.insigma.siis.local.business.common.entity.Ea31;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.bs.MedicalAccountBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.bs.MedicalCommonBS;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac20DTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insuresynthesizeone.Ab02DTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insuresynthesizeone.InsurePayDTO;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Date;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ public class InsurePayEventOneBS
/*     */   extends BSSupport
/*     */ {
/*     */   private List<Ac05> ac05List;
/*     */   
/*     */   public InsurePayEventOneBS() {
/*  49 */     if (this.ac05List == null) {
/*  50 */       this.ac05List = new ArrayList<Ac05>();
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/*  57 */     String aae011 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/*  58 */     SysCal syscal = new SysCal();
/*  59 */     HBSession session = HBUtil.getHBSession();
/*  60 */     if (this.ac05List != null && !this.ac05List.isEmpty()) {
/*     */       
/*  62 */       ArchivesPublicBS bs = new ArchivesPublicBS();
/*  63 */       List<Ac20DTO> list_ac20 = new ArrayList<Ac20DTO>();
/*  64 */       Long aae035 = Long.valueOf(0L);
/*  65 */       for (int i = 0; i < this.ac05List.size(); i++) {
/*  66 */         Long aaz157 = ((Ac05)this.ac05List.get(i)).getAaz157();
/*  67 */         Query query_ac20 = session.createQuery("from Ac20 a where a.aaz157=:aaz157");
/*  68 */         query_ac20.setLong("aaz157", aaz157.longValue());
/*  69 */         List<Ac20> ac20Lst = query_ac20.list();
/*  70 */         if (ac20Lst != null && !ac20Lst.isEmpty()) {
/*  71 */           Ac20 ac20 = ac20Lst.get(0);
/*  72 */           Ac20DTO ac20dto = new Ac20DTO();
/*  73 */           CopyEventBeanExtends.copy(ac20, ac20dto);
/*  74 */           ac20dto.setAac031("3");
/*  75 */           ac20dto.setAae031(((Ac05)this.ac05List.get(i)).getAae035());
/*  76 */           aae035 = ((Ac05)this.ac05List.get(i)).getAae035();
/*  77 */           ac20dto.setAaz308(((Ac05)this.ac05List.get(i)).getAaz308());
/*  78 */           ac20dto.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  79 */           ac20dto.setAae036(HBUtil.getSysdate());
/*  80 */           list_ac20.add(ac20dto);
/*     */         } 
/*     */       } 
/*     */       
/*  84 */       if (list_ac20 != null && !list_ac20.isEmpty()) {
/*  85 */         bs.entrustRelationMaintain(list_ac20, ((Ac20DTO)list_ac20.get(0)).getEac066(), (InsuranceRelationInterFace)new InsuranceRelation());
/*     */       }
/*     */       
/*  88 */       session.flush();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  95 */       int h = 0;
/*  96 */       for (int j = 0; j < list_ac20.size(); j++) {
/*  97 */         if (((Ac20DTO)list_ac20.get(j)).getAae140().substring(0, 1).equals("2")) {
/*  98 */           h = 1;
/*     */           break;
/*     */         } 
/*     */       } 
/* 102 */       if (h == 1) {
/* 103 */         List<Long> aac001Lst = new ArrayList<Long>();
/* 104 */         for (int k = 0; k < list_ac20.size(); k++) {
/* 105 */           if (aac001Lst == null || aac001Lst.isEmpty()) {
/* 106 */             Long aac001 = ((Ac20DTO)list_ac20.get(k)).getAac001();
/* 107 */             if (((Ac20DTO)list_ac20.get(k)).getAae140().equalsIgnoreCase("20")) {
/*     */               String akc021; try {
/* 109 */                 CallableStatement proc = session.connection().prepareCall(
/* 110 */                     "{call SBP_FUNDCOLLECT.p_Personmedaccounthandless(?,?,?,?,?,?)}");
/* 111 */                 proc.setLong(1, aac001.longValue());
/* 112 */                 proc.setLong(2, syscal.getOpym().longValue());
/* 113 */                 proc.setString(3, "1");
/* 114 */                 proc.setString(4, aae011);
/* 115 */                 proc.registerOutParameter(5, 4);
/* 116 */                 proc.registerOutParameter(6, 12);
/* 117 */                 proc.execute();
/* 118 */                 int return_ret = proc.getInt(5);
/* 119 */                 String return_msg = proc.getString(6);
/* 120 */                 proc.close();
/* 121 */                 if (return_ret == -1) {
/* 122 */                   throw new AppException(return_msg);
/*     */                 }
/* 124 */               } catch (Exception e) {
/* 125 */                 throw new AppException("璋冪敤鍖讳繚涓笎棰勫垝娓呴€€瀛樺偍杩囩▼寮傚父", e);
/*     */               } 
/*     */ 
/*     */ 
/*     */ 
/*     */               
/* 131 */               ShuXingAlterBS sxAlter = new ShuXingAlterBS();
/* 132 */               PeopertyDTO dto_old = sxAlter.getPeopertyDTO(aac001);
/* 133 */               Date aae035_1 = DateUtil.compactStringToDate(String.valueOf(aae035 + "01"));
/*     */               
/*     */               try {
/* 136 */                 akc021 = MedicalCommonBS.getChangeQualification(String.valueOf(aac001), "2", dto_old.getEac076(), dto_old.getEac078(), dto_old.getEac077(), "0", aae035_1, SysUtil.getCacheCurrentUser().getUser().getUsername(), Long.valueOf(0L));
/* 137 */               } catch (Exception e) {
/* 138 */                 throw new AppException("鑾峰彇鍖荤枟绫诲埆鍑洪敊", e);
/*     */               } 
/* 140 */               if (akc021 != null) {
/* 141 */                 if (dto_old.getAkc021() != null && !dto_old.getAkc021().equals("akc021")) {
/* 142 */                   Query query_ac10 = session.createQuery("from Ac10 a where a.aac001=:aac001 and a.aac155='AKC021'");
/* 143 */                   query_ac10.setLong("aac001", aac001.longValue());
/* 144 */                   Ac10 ac10 = query_ac10.list().get(0);
/* 145 */                   ac10.setAac156(akc021);
/* 146 */                   session.update(ac10);
/* 147 */                 } else if (dto_old.getAkc021() == null) {
/* 148 */                   Ac10 ac10 = new Ac10();
/* 149 */                   ac10.setAac155("AKC021");
/* 150 */                   ac10.setAac156(akc021);
/* 151 */                   ac10.setAac001(aac001);
/* 152 */                   ac10.setAaz305(Long.valueOf(HBUtil.getSequence("SQ_AAZ305")));
/* 153 */                   session.save(ac10);
/*     */                 } 
/*     */               }
/* 156 */               aac001Lst.add(aac001);
/*     */             } 
/*     */           } else {
/*     */             
/* 160 */             int s = 0;
/* 161 */             Long aac001 = ((Ac20DTO)list_ac20.get(k)).getAac001();
/*     */             
/* 163 */             for (int m = 0; m < aac001Lst.size(); m++) {
/* 164 */               if (((Long)aac001Lst.get(m)).longValue() == aac001.longValue()) {
/* 165 */                 s = 1;
/*     */                 break;
/*     */               } 
/*     */             } 
/* 169 */             if (s == 0)
/*     */             {
/* 171 */               if (((Ac20DTO)list_ac20.get(k)).getAae140().equalsIgnoreCase("20")) {
/*     */                 String akc021;
/*     */                 try {
/* 174 */                   CallableStatement proc = session.connection().prepareCall(
/* 175 */                       "{call SBP_FUNDCOLLECT.p_Personmedaccounthandless(?,?,?,?,?,?)}");
/* 176 */                   proc.setLong(1, aac001.longValue());
/* 177 */                   proc.setLong(2, syscal.getOpym().longValue());
/* 178 */                   proc.setString(3, "1");
/* 179 */                   proc.setString(4, aae011);
/* 180 */                   proc.registerOutParameter(5, 4);
/* 181 */                   proc.registerOutParameter(6, 12);
/* 182 */                   proc.execute();
/* 183 */                   int return_ret = proc.getInt(5);
/* 184 */                   String return_msg = proc.getString(6);
/* 185 */                   proc.close();
/* 186 */                   if (return_ret == -1) {
/* 187 */                     throw new AppException(return_msg);
/*     */                   }
/* 189 */                 } catch (Exception e) {
/* 190 */                   throw new AppException("璋冪敤鍖讳繚涓笎棰勫垝娓呴€€瀛樺偍杩囩▼寮傚父", e);
/*     */                 } 
/*     */ 
/*     */ 
/*     */ 
/*     */                 
/* 196 */                 ShuXingAlterBS sxAlter = new ShuXingAlterBS();
/* 197 */                 PeopertyDTO dto_old = sxAlter.getPeopertyDTO(aac001);
/* 198 */                 Date aae035_1 = DateUtil.compactStringToDate(String.valueOf(aae035 + "01"));
/*     */                 
/*     */                 try {
/* 201 */                   akc021 = MedicalCommonBS.getChangeQualification(String.valueOf(aac001), "2", dto_old.getEac076(), dto_old.getEac078(), dto_old.getEac077(), "0", aae035_1, SysUtil.getCacheCurrentUser().getUser().getUsername(), Long.valueOf(0L));
/* 202 */                 } catch (Exception e) {
/* 203 */                   throw new AppException("鑾峰彇鍖荤枟绫诲埆鍑洪敊", e);
/*     */                 } 
/* 205 */                 if (akc021 != null) {
/* 206 */                   if (dto_old.getAkc021() != null && !dto_old.getAkc021().equals("akc021")) {
/* 207 */                     Query query_ac10 = session.createQuery("from Ac10 a where a.aac001=:aac001 and a.aac155='AKC021'");
/* 208 */                     query_ac10.setLong("aac001", aac001.longValue());
/* 209 */                     Ac10 ac10 = query_ac10.list().get(0);
/* 210 */                     ac10.setAac156(akc021);
/* 211 */                     session.update(ac10);
/* 212 */                   } else if (dto_old.getAkc021() == null) {
/* 213 */                     Ac10 ac10 = new Ac10();
/* 214 */                     ac10.setAac155("AKC021");
/* 215 */                     ac10.setAac156(akc021);
/* 216 */                     ac10.setAac001(aac001);
/* 217 */                     ac10.setAaz305(Long.valueOf(HBUtil.getSequence("SQ_AAZ305")));
/* 218 */                     session.save(ac10);
/*     */                   } 
/*     */                 }
/* 221 */                 aac001Lst.add(aac001);
/*     */               } 
/*     */             }
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 233 */     session.flush();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Ac20 ac20) throws AppException {
/* 243 */     Long time = (new SysCal()).getOpym();
/* 244 */     HBSession session = HBUtil.getHBSession();
/* 245 */     Ac25 ac25 = new Ac25();
/* 246 */     Query query_ac20 = session.createQuery("from Ac25 a where a.aac001=:aac001 and a.aae140=:aae140");
/* 247 */     query_ac20.setLong("aac001", ac20.getAac001().longValue());
/* 248 */     query_ac20.setString("aae140", ac20.getAae140());
/* 249 */     List<Ac25> ac20Lst = query_ac20.list();
/* 250 */     if (ac20Lst == null || ac20Lst.isEmpty()) {
/* 251 */       CopyEventBeanExtends.copy(ac20, ac25);
/* 252 */       ac25.setAab033("0");
/* 253 */       ac25.setAae002(time);
/* 254 */       session.save(ac25);
/*     */     } else {
/* 256 */       ac25 = ac20Lst.get(0);
/* 257 */       Ea31 ea31 = new Ea31();
/* 258 */       CopyEventBeanExtends.copy(ac25, ea31);
/* 259 */       ea31.setEac123(Long.valueOf(HBUtil.getSequence("SQ_EAC123")));
/* 260 */       ea31.setAae031(ac20.getAae030());
/* 261 */       ea31.setAae002(time);
/* 262 */       session.save(ea31);
/* 263 */       session.delete(ac25);
/* 264 */       Ac25 ac25new = new Ac25();
/* 265 */       CopyEventBeanExtends.copy(ac20, ac25new);
/* 266 */       ac25new.setAab033("0");
/* 267 */       ac25new.setAae002(time);
/* 268 */       session.save(ac25new);
/*     */     } 
/* 270 */     if (ac20.getAae140().equals("20")) {
/* 271 */       YearCal year = new YearCal();
/* 272 */       Long aae001 = year.getYear("20", time);
/* 273 */       MedicalAccountBS.initMeAccuInfo(aae001, ac20.getAac001(), ac20.getAaz159(), ac20.getEzd001());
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
/*     */   public void load(Long aaz308) throws AppException {
/* 286 */     Query query_ac05 = HBUtil.getHBSession().createQuery(
/* 287 */         "from Ac05 a where a.aaz308=:aaz308");
/* 288 */     query_ac05.setLong("aaz308", aaz308.longValue());
/* 289 */     List<Ac05> ac05Lst = query_ac05.list();
/* 290 */     if (ac05Lst != null && !ac05Lst.isEmpty()) {
/* 291 */       this.ac05List.addAll(ac05Lst);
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
/*     */   public Object save(InsurePayDTO dto) throws AppException {
/* 305 */     HBSession sess = HBUtil.getHBSession();
/* 306 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 307 */     String name = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 308 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/* 309 */     SysCal syscal = new SysCal();
/* 310 */     eventDto.setAaz002(dto.getAaz002());
/* 311 */     List<BatchInsureAndTerminateDTO> ac01Lst = dto.getAc01Data();
/* 312 */     List<Ab02DTO> listLst = dto.getListData();
/* 313 */     if (ac01Lst == null || ac01Lst.isEmpty()) {
/* 314 */       List<Ac20DTO> list = bs.checkAae140Byaaz001two(dto.getAac001());
/* 315 */       for (int j = 0; j < listLst.size(); j++) {
/* 316 */         if (((Ab02DTO)listLst.get(j)).getAae140().equals("10")) {
/* 317 */           List<Ac02> ac02list = bs.checkInsureInfo(dto.getAac001(), ((Ab02DTO)listLst.get(j)).getAae140());
/* 318 */           if (list != null && !list.isEmpty())
/*     */           {
/* 320 */             if (!((Ac02)ac02list.get(0)).getEac070().equals(dto.getEac070())) {
/* 321 */               Ac02 ac02 = ac02list.get(0);
/* 322 */               ac02.setEac070(dto.getEac070());
/* 323 */               sess.update(ac02);
/*     */             } 
/*     */             
/* 326 */             Ac20DTO ac20 = new Ac20DTO();
/* 327 */             for (int h = 0; h < list.size(); h++) {
/* 328 */               if (((Ac20DTO)list.get(h)).getAae140().equals("10")) {
/* 329 */                 ac20 = list.get(h);
/*     */               }
/*     */             } 
/* 332 */             Long aaz159 = Long.valueOf(0L);
/* 333 */             if (ac20 == null || ac20.getAaz159() == null) {
/* 334 */               aaz159 = Long.valueOf(HBUtil.getSequence("SQ_AAZ159"));
/*     */             } else {
/* 336 */               aaz159 = ac20.getAaz159();
/*     */             } 
/*     */             
/* 339 */             eventDto.setAaz309("AC22");
/* 340 */             Long aaz308_ac22 = null;
/*     */             try {
/* 342 */               aaz308_ac22 = 
/* 343 */                 BusinessLogBS.initializeBusEvent(eventDto);
/* 344 */             } catch (Exception e) {
/* 345 */               throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */             } 
/* 347 */             Ac22 ac22 = new Ac22();
/* 348 */             ac22.setAaz308(aaz308_ac22);
/* 349 */             ac22.setAaz159(aaz159);
/* 350 */             ac22.setAaa027(ac20.getAaa027());
/* 351 */             ac22.setAac013(ac20.getAac013());
/* 352 */             ac22.setAaz001(dto.getAaz001());
/* 353 */             ac22.setAac001(((Ac20DTO)list.get(0)).getAac001());
/* 354 */             ac22.setAae140(((Ab02DTO)listLst.get(j)).getAae140());
/* 355 */             ac22.setEzd001(((Ab02DTO)listLst.get(j)).getEzd001());
/* 356 */             ac22.setEac066("110");
/* 357 */             ac22.setAae030(Long.valueOf(dto.getAae035().longValue()));
/* 358 */             ac22.setAac050(dto.getAac050());
/* 359 */             ac22.setAaz289(Long.valueOf(((Ab02DTO)listLst.get(j)).getAaz289().longValue()));
/* 360 */             ac22.setAab033(((Ab02DTO)listLst.get(j)).getAab033());
/* 361 */             ac22.setAic020(((Ab02DTO)listLst.get(j)).getAae180_lower());
/* 362 */             ac22.setAaz157(Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/* 363 */             ac22.setAae036(HBUtil.getSysdate());
/* 364 */             ac22.setAae011(name);
/* 365 */             ac22.setAae002(syscal.getOpym());
/* 366 */             sess.save(ac22);
/*     */           }
/*     */         
/* 369 */         } else if (((Ab02DTO)listLst.get(j)).getAae140().equals("20") || ((Ab02DTO)listLst.get(j)).getAae140().equals("21")) {
/* 370 */           if (((Ab02DTO)listLst.get(j)).getAae140().equals("20") && 
/* 371 */             list != null && !list.isEmpty()) {
/* 372 */             for (int k = 0; k < list.size(); k++) {
/* 373 */               if (((Ac20DTO)list.get(k)).getAae140().substring(0, 1).equals("2") && !((Ac20DTO)list.get(k)).getAae140().equals("25") && ((
/* 374 */                 (Ac20DTO)list.get(k)).getAac031().equals("1") || ((Ac20DTO)list.get(k)).getAac031().equals("2"))) {
/* 375 */                 Long aaz308 = null;
/* 376 */                 eventDto.setAaz309("AC05");
/*     */                 try {
/* 378 */                   aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 379 */                 } catch (Exception e) {
/* 380 */                   throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */                 } 
/* 382 */                 Ac05 ac05 = new Ac05();
/* 383 */                 ac05.setAaz308(aaz308);
/* 384 */                 ac05.setAac050(dto.getAac050());
/* 385 */                 ac05.setAaz159(Long.valueOf(((Ac20DTO)list.get(k)).getAaz159().longValue()));
/* 386 */                 ac05.setAaz157(Long.valueOf(((Ac20DTO)list.get(k)).getAaz157().longValue()));
/* 387 */                 ac05.setAae035(Long.valueOf(dto.getAae035().longValue()));
/* 388 */                 ac05.setAae160(dto.getAae160());
/* 389 */                 ac05.setAae036(HBUtil.getSysdate());
/* 390 */                 ac05.setAae011(name);
/* 391 */                 sess.save(ac05);
/*     */                 
/* 393 */                 Ac24 ac24 = new Ac24();
/* 394 */                 ac24.setAaz308(aaz308);
/* 395 */                 ac24.setEae001("AC20");
/* 396 */                 ac24.setAaz162(Long.valueOf(HBUtil.getSequence("SQ_AAZ162")));
/* 397 */                 ac24.setAae122("AAC031");
/* 398 */                 ac24.setAae123(((Ac20DTO)list.get(k)).getAac031());
/* 399 */                 ac24.setAae124("3");
/* 400 */                 ac24.setAae121("涓汉缂磋垂鐘舵€?);
/* 401 */                 sess.save(ac24);
/*     */               } 
/*     */             } 
/*     */           }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 410 */           List<Ac02> ac02Lst1 = bs.checkInsureInfo(dto.getAac001(), ((Ab02DTO)listLst.get(j)).getAae140());
/* 411 */           Long aaz159 = Long.valueOf(0L);
/* 412 */           if (ac02Lst1 == null || ac02Lst1.isEmpty()) {
/* 413 */             eventDto.setAaz309("AC21");
/* 414 */             Long aaz308 = null;
/*     */             try {
/* 416 */               aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 417 */             } catch (Exception e) {
/* 418 */               throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */             } 
/* 420 */             Ac21 ac21 = new Ac21();
/* 421 */             ac21.setAac033(dto.getAae035());
/* 422 */             ac21.setAic001(Long.valueOf(0L));
/* 423 */             aaz159 = Long.valueOf(HBUtil.getSequence("SQ_AAZ159"));
/* 424 */             ac21.setAaz159(aaz159);
/* 425 */             ac21.setAaz308(aaz308);
/* 426 */             ac21.setAac001(dto.getAac001());
/* 427 */             ac21.setAae140(((Ab02DTO)dto.getListData().get(j)).getAae140());
/* 428 */             ac21.setAac050(dto.getAac050());
/* 429 */             ac21.setAae030(dto.getAae035());
/* 430 */             ac21.setAab050(dto.getAae035());
/* 431 */             ac21.setEac086(((Ab02DTO)listLst.get(j)).getEac086());
/* 432 */             ac21.setAae206(dto.getAae035());
/* 433 */             ac21.setEac070(dto.getEac070());
/* 434 */             ac21.setAae036(HBUtil.getSysdate());
/* 435 */             ac21.setAae011(name);
/* 436 */             ac21.setAae002(syscal.getOpym());
/* 437 */             sess.save(ac21);
/*     */           } else {
/* 439 */             Ac02 ac02 = ac02Lst1.get(0);
/* 440 */             if (!ac02.getAac008().equals("1")) {
/* 441 */               eventDto.setAaz309("AC21");
/* 442 */               Long aaz308 = null;
/*     */               try {
/* 444 */                 aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 445 */               } catch (Exception e) {
/* 446 */                 throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */               } 
/* 448 */               aaz159 = ((Ac02)ac02Lst1.get(0)).getAaz159();
/* 449 */               Ac21 ac21 = new Ac21();
/* 450 */               CopyEventBeanExtends.copy(ac02, ac21);
/* 451 */               ac21.setAaz308(aaz308);
/* 452 */               ac21.setEac086(((Ab02DTO)listLst.get(j)).getEac086());
/* 453 */               ac21.setAac050(dto.getAac050());
/* 454 */               if (ac21.getAae036() == null) {
/* 455 */                 ac21.setAae036(HBUtil.getSysdate());
/*     */               }
/* 457 */               ac21.setEac070(dto.getEac070());
/* 458 */               ac21.setAae030(dto.getAae035());
/* 459 */               ac21.setAae002(syscal.getOpym());
/* 460 */               sess.save(ac21);
/*     */             }
/*     */             else {
/*     */               
/* 464 */               Ea30 ea30 = new Ea30();
/* 465 */               CopyEventBeanExtends.copy(ac02, ea30);
/* 466 */               ea30.setEac124(Long.valueOf(HBUtil.getSequence("SQ_EAC124")));
/* 467 */               ea30.setAae031(dto.getAae035());
/* 468 */               ea30.setAae002(syscal.getOpym());
/* 469 */               sess.save(ea30);
/*     */ 
/*     */               
/* 472 */               aaz159 = ac02.getAaz159();
/* 473 */               ac02.setEac070(dto.getEac070());
/* 474 */               ac02.setAae030(dto.getAae035());
/* 475 */               ac02.setEac086(((Ab02DTO)listLst.get(j)).getEac086());
/* 476 */               sess.update(ac02);
/*     */             } 
/*     */           } 
/*     */ 
/*     */           
/* 481 */           if (list != null && !list.isEmpty()) {
/* 482 */             Ac20DTO ac20 = new Ac20DTO();
/* 483 */             int o = 0;
/* 484 */             for (int h = 0; h < list.size(); h++) {
/* 485 */               if (((Ac20DTO)list.get(h)).getAae140().equals(((Ab02DTO)listLst.get(j)).getAae140())) {
/* 486 */                 ac20 = list.get(h);
/* 487 */                 o = 1;
/*     */                 break;
/*     */               } 
/*     */             } 
/* 491 */             if (o == 0) {
/* 492 */               ac20 = null;
/*     */             }
/*     */             
/* 495 */             eventDto.setAaz309("AC22");
/* 496 */             Long aaz308_ac22 = null;
/*     */             try {
/* 498 */               aaz308_ac22 = 
/* 499 */                 BusinessLogBS.initializeBusEvent(eventDto);
/* 500 */             } catch (Exception e) {
/* 501 */               throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */             } 
/* 503 */             Ac22 ac22 = new Ac22();
/* 504 */             ac22.setAaz308(aaz308_ac22);
/* 505 */             ac22.setAaz159(aaz159);
/* 506 */             if (ac20 != null) {
/* 507 */               ac22.setAaa027(ac20.getAaa027());
/* 508 */               ac22.setAac013(ac20.getAac013());
/*     */             } 
/* 510 */             ac22.setAaz001(dto.getAaz001());
/* 511 */             ac22.setAac001(((Ac20DTO)list.get(0)).getAac001());
/* 512 */             ac22.setAae140(((Ab02DTO)listLst.get(j)).getAae140());
/* 513 */             ac22.setEzd001(((Ab02DTO)listLst.get(j)).getEzd001());
/* 514 */             ac22.setEac066("110");
/* 515 */             ac22.setAae030(Long.valueOf(dto.getAae035().longValue()));
/* 516 */             ac22.setAac050(dto.getAac050());
/* 517 */             if (((Ab02DTO)listLst.get(j)).getAae140().equals("20")) {
/* 518 */               List<Ac02> ac02Lst = bs.findAc02(((Ac20DTO)list.get(0)).getAac001(), "20");
/* 519 */               if (ac02Lst != null && !ac02Lst.isEmpty()) {
/* 520 */                 if (((Ac02)ac02Lst.get(0)).getEac070().equals("2")) {
/* 521 */                   if (Long.valueOf(((Ab02DTO)listLst.get(j)).getAaz289().longValue()).longValue() == 2009L) {
/* 522 */                     ac22.setAaz289(Long.valueOf(2010L));
/* 523 */                   } else if (Long.valueOf(((Ab02DTO)listLst.get(j)).getAaz289().longValue()).longValue() == 2013L) {
/* 524 */                     ac22.setAaz289(Long.valueOf(2014L));
/*     */                   } else {
/* 526 */                     ac22.setAaz289(Long.valueOf(((Ab02DTO)listLst.get(j)).getAaz289().longValue()));
/*     */                   } 
/*     */                 } else {
/* 529 */                   ac22.setAaz289(Long.valueOf(((Ab02DTO)listLst.get(j)).getAaz289().longValue()));
/*     */                 } 
/*     */               } else {
/* 532 */                 ac22.setAaz289(Long.valueOf(((Ab02DTO)listLst.get(j)).getAaz289().longValue()));
/*     */               } 
/*     */             } else {
/* 535 */               ac22.setAaz289(Long.valueOf(((Ab02DTO)listLst.get(j)).getAaz289().longValue()));
/*     */             } 
/* 537 */             ac22.setAab033(((Ab02DTO)listLst.get(j)).getAab033());
/* 538 */             ac22.setAic020(((Ab02DTO)listLst.get(j)).getAae180_lower());
/* 539 */             ac22.setAaz157(Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/* 540 */             ac22.setAae036(HBUtil.getSysdate());
/* 541 */             ac22.setAae002(syscal.getOpym());
/* 542 */             ac22.setAae011(name);
/* 543 */             sess.save(ac22);
/*     */           } else {
/* 545 */             eventDto.setAaz309("AC22");
/* 546 */             Long aaz308_ac22 = null;
/*     */             try {
/* 548 */               aaz308_ac22 = 
/* 549 */                 BusinessLogBS.initializeBusEvent(eventDto);
/* 550 */             } catch (Exception e) {
/* 551 */               throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */             } 
/* 553 */             Ac22 ac22 = new Ac22();
/* 554 */             ac22.setAaz308(aaz308_ac22);
/* 555 */             ac22.setAaz159(aaz159);
/* 556 */             ac22.setAaz001(dto.getAaz001());
/* 557 */             ac22.setAac001(dto.getAac001());
/* 558 */             ac22.setAae140(((Ab02DTO)listLst.get(j)).getAae140());
/* 559 */             ac22.setEzd001(((Ab02DTO)listLst.get(j)).getEzd001());
/* 560 */             ac22.setAae030(Long.valueOf(dto.getAae035().longValue()));
/* 561 */             ac22.setAac050(dto.getAac050());
/* 562 */             ac22.setAaz289(Long.valueOf(((Ab02DTO)listLst.get(j)).getAaz289().longValue()));
/* 563 */             ac22.setAab033(((Ab02DTO)listLst.get(j)).getAab033());
/* 564 */             ac22.setAic020(((Ab02DTO)listLst.get(j)).getAae180_lower());
/* 565 */             ac22.setAaz157(Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/* 566 */             ac22.setAae036(HBUtil.getSysdate());
/* 567 */             ac22.setAae011(name);
/* 568 */             ac22.setAae002(syscal.getOpym());
/* 569 */             sess.save(ac22);
/*     */           } 
/*     */         } 
/*     */       } 
/*     */ 
/*     */       
/* 575 */       ShuXingAlterBS sxbs = new ShuXingAlterBS();
/* 576 */       PeopertyDTO dto_old = sxbs.getPeopertyDTO1(dto.getAac001());
/* 577 */       if (dto_old.getEac145() == null || !dto_old.getEac145().equals(dto.getEac145())) {
/* 578 */         eventDto.setAaz309("AC30");
/* 579 */         Long aaz308_ac30 = null;
/*     */         try {
/* 581 */           aaz308_ac30 = BusinessLogBS.initializeBusEvent(eventDto);
/* 582 */         } catch (Exception e) {
/* 583 */           throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */         } 
/*     */         
/* 586 */         Ac30 ac30 = new Ac30();
/* 587 */         ac30.setAaz308(aaz308_ac30);
/* 588 */         ac30.setAac001(Long.valueOf(dto.getAac001().longValue()));
/* 589 */         ac30.setAae035(Long.valueOf(dto.getAae035().longValue()));
/* 590 */         ac30.setAae160(dto.getAae160());
/* 591 */         ac30.setAae036(HBUtil.getSysdate());
/* 592 */         ac30.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 593 */         sess.save(ac30);
/*     */         
/* 595 */         Ac31 ac31 = new Ac31();
/* 596 */         ac31.setAae122("EAC145");
/* 597 */         ac31.setAaz205(Long.valueOf(HBUtil.getSequence("SQ_AAZ205")));
/* 598 */         ac31.setAae123(dto_old.getEac145());
/* 599 */         ac31.setAae124(dto.getEac145());
/* 600 */         ac31.setAaz308(aaz308_ac30);
/* 601 */         sess.save(ac31);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     }
/*     */     else {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 643 */       for (int i = 0; i < ac01Lst.size(); i++) {
/* 644 */         List<Ac20DTO> list = bs.checkPersontwo(((BatchInsureAndTerminateDTO)ac01Lst.get(i)).getAae135());
/* 645 */         for (int j = 0; j < listLst.size(); j++) {
/* 646 */           if (((Ab02DTO)listLst.get(j)).getAae140().equals("10")) {
/* 647 */             if (((BatchInsureAndTerminateDTO)ac01Lst.get(i)).getFlag1().equals("2") && ((BatchInsureAndTerminateDTO)ac01Lst.get(i)).getFlag3().equals("0")) {
/* 648 */               List<Ac02> ac02list = bs.checkInsureInfo(((Ac20DTO)list.get(0)).getAac001(), ((Ab02DTO)listLst.get(j)).getAae140());
/* 649 */               if (!((Ac02)ac02list.get(0)).getEac070().equals(dto.getEac070())) {
/* 650 */                 Ac02 ac02 = ac02list.get(0);
/* 651 */                 ac02.setEac070(dto.getEac070());
/* 652 */                 sess.update(ac02);
/*     */               } 
/* 654 */               Ac20DTO ac20 = new Ac20DTO();
/* 655 */               for (int h = 0; h < list.size(); h++) {
/* 656 */                 if (((Ac20DTO)list.get(h)).getAae140().equals("10")) {
/* 657 */                   ac20 = list.get(h);
/*     */                 }
/*     */               } 
/* 660 */               Long aaz159 = Long.valueOf(0L);
/* 661 */               if (ac20 == null || ac20.getAaz159() == null) {
/* 662 */                 aaz159 = Long.valueOf(HBUtil.getSequence("SQ_AAZ159"));
/*     */               } else {
/* 664 */                 aaz159 = ac20.getAaz159();
/*     */               } 
/*     */ 
/*     */               
/* 668 */               eventDto.setAaz309("AC22");
/* 669 */               Long aaz308_ac22 = null;
/*     */               try {
/* 671 */                 aaz308_ac22 = 
/* 672 */                   BusinessLogBS.initializeBusEvent(eventDto);
/* 673 */               } catch (Exception e) {
/* 674 */                 throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */               } 
/* 676 */               Ac22 ac22 = new Ac22();
/* 677 */               ac22.setAaz308(aaz308_ac22);
/* 678 */               ac22.setAaz159(aaz159);
/* 679 */               ac22.setAaa027(ac20.getAaa027());
/* 680 */               ac22.setAac013(ac20.getAac013());
/* 681 */               ac22.setAaz001(dto.getAaz001());
/* 682 */               ac22.setAac001(((Ac20DTO)list.get(0)).getAac001());
/* 683 */               ac22.setAae140(((Ab02DTO)listLst.get(j)).getAae140());
/* 684 */               ac22.setEzd001(((Ab02DTO)listLst.get(j)).getEzd001());
/* 685 */               ac22.setEac066("110");
/*     */ 
/*     */               
/* 688 */               ac22.setAae030(((BatchInsureAndTerminateDTO)ac01Lst.get(i)).getAae035());
/*     */               
/* 690 */               ac22.setAac050(dto.getAac050());
/* 691 */               ac22.setAaz289(Long.valueOf(((Ab02DTO)listLst.get(j)).getAaz289().longValue()));
/* 692 */               ac22.setAab033(((Ab02DTO)listLst.get(j)).getAab033());
/* 693 */               ac22.setAic020(((Ab02DTO)listLst.get(j)).getAae180_lower());
/* 694 */               ac22.setAaz157(Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/* 695 */               ac22.setAae036(HBUtil.getSysdate());
/* 696 */               ac22.setAae002(syscal.getOpym());
/* 697 */               ac22.setAae011(name);
/* 698 */               sess.save(ac22);
/*     */             } 
/* 700 */           } else if (((Ab02DTO)listLst.get(j)).getAae140().equals("20") || ((Ab02DTO)listLst.get(j)).getAae140().equals("21")) {
/* 701 */             if (((Ab02DTO)listLst.get(j)).getAae140().equals("20")) {
/* 702 */               for (int k = 0; k < list.size(); k++) {
/* 703 */                 if (((Ac20DTO)list.get(k)).getAae140().substring(0, 1).equals("2") && ((
/* 704 */                   (Ac20DTO)list.get(k)).getAac031().equals("1") || ((Ac20DTO)list.get(k)).getAac031().equals("2"))) {
/* 705 */                   Long aaz308 = null;
/* 706 */                   eventDto.setAaz309("AC05");
/*     */                   try {
/* 708 */                     aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 709 */                   } catch (Exception e) {
/* 710 */                     throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */                   } 
/* 712 */                   Ac05 ac05 = new Ac05();
/* 713 */                   ac05.setAaz308(aaz308);
/* 714 */                   ac05.setAac050(dto.getAac050());
/* 715 */                   ac05.setAaz159(Long.valueOf(((Ac20DTO)list.get(k)).getAaz159().longValue()));
/* 716 */                   ac05.setAaz157(Long.valueOf(((Ac20DTO)list.get(k)).getAaz157().longValue()));
/*     */ 
/*     */                   
/* 719 */                   ac05.setAae035(((BatchInsureAndTerminateDTO)ac01Lst.get(i)).getAae035());
/*     */                   
/* 721 */                   ac05.setAae160(dto.getAae160());
/* 722 */                   ac05.setAae036(HBUtil.getSysdate());
/* 723 */                   ac05.setAae011(name);
/* 724 */                   sess.save(ac05);
/*     */                   
/* 726 */                   Ac24 ac24 = new Ac24();
/* 727 */                   ac24.setAaz308(aaz308);
/* 728 */                   ac24.setEae001("AC20");
/* 729 */                   ac24.setAaz162(Long.valueOf(HBUtil.getSequence("SQ_AAZ162")));
/* 730 */                   ac24.setAae122("AAC031");
/* 731 */                   ac24.setAae123(((Ac20DTO)list.get(k)).getAac031());
/* 732 */                   ac24.setAae124("3");
/* 733 */                   ac24.setAae121("涓汉缂磋垂鐘舵€?);
/* 734 */                   sess.save(ac24);
/*     */                 } 
/*     */               } 
/*     */             }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 743 */             List<Ac02> ac02Lst1 = bs.checkInsureInfo(((Ac20DTO)list.get(0)).getAac001(), ((Ab02DTO)listLst.get(j)).getAae140());
/* 744 */             Long aaz159 = Long.valueOf(0L);
/* 745 */             if (ac02Lst1 == null || ac02Lst1.isEmpty()) {
/* 746 */               eventDto.setAaz309("AC21");
/* 747 */               Long aaz308 = null;
/*     */               try {
/* 749 */                 aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 750 */               } catch (Exception e) {
/* 751 */                 throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */               } 
/* 753 */               Ac21 ac21 = new Ac21();
/*     */ 
/*     */               
/* 756 */               ac21.setAac033(((BatchInsureAndTerminateDTO)ac01Lst.get(i)).getAae035());
/*     */               
/* 758 */               ac21.setAic001(Long.valueOf(0L));
/* 759 */               aaz159 = Long.valueOf(HBUtil.getSequence("SQ_AAZ159"));
/* 760 */               ac21.setAaz159(aaz159);
/* 761 */               ac21.setAaz308(aaz308);
/* 762 */               ac21.setAac001(((Ac20DTO)list.get(0)).getAac001());
/* 763 */               ac21.setAae140(((Ab02DTO)listLst.get(j)).getAae140());
/* 764 */               ac21.setAac050(dto.getAac050());
/*     */ 
/*     */ 
/*     */ 
/*     */               
/* 769 */               ac21.setAae030(((BatchInsureAndTerminateDTO)ac01Lst.get(i)).getAae035());
/* 770 */               ac21.setAab050(((BatchInsureAndTerminateDTO)ac01Lst.get(i)).getAae035());
/*     */               
/* 772 */               ac21.setEac086(((Ab02DTO)listLst.get(j)).getEac086());
/* 773 */               ac21.setAae206(dto.getAae035());
/* 774 */               ac21.setEac070(dto.getEac070());
/* 775 */               ac21.setAae036(HBUtil.getSysdate());
/* 776 */               ac21.setAae011(name);
/* 777 */               ac21.setAae002(syscal.getOpym());
/* 778 */               sess.save(ac21);
/*     */             } else {
/* 780 */               Ac02 ac02 = ac02Lst1.get(0);
/* 781 */               if (!ac02.getAac008().equals("1")) {
/* 782 */                 eventDto.setAaz309("AC21");
/* 783 */                 Long aaz308 = null;
/*     */                 try {
/* 785 */                   aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 786 */                 } catch (Exception e) {
/* 787 */                   throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */                 } 
/* 789 */                 aaz159 = ((Ac02)ac02Lst1.get(0)).getAaz159();
/* 790 */                 Ac21 ac21 = new Ac21();
/* 791 */                 CopyEventBeanExtends.copy(ac02Lst1.get(0), ac21);
/* 792 */                 ac21.setAaz308(aaz308);
/* 793 */                 ac21.setEac086(((Ab02DTO)listLst.get(j)).getEac086());
/* 794 */                 ac21.setEac070(dto.getEac070());
/* 795 */                 ac21.setAac050(dto.getAac050());
/*     */                 
/* 797 */                 ac21.setAae030(((BatchInsureAndTerminateDTO)ac01Lst.get(i)).getAae035());
/*     */                 
/* 799 */                 ac21.setAae002(syscal.getOpym());
/* 800 */                 sess.save(ac21);
/*     */               } else {
/* 802 */                 Ea30 ea30 = new Ea30();
/* 803 */                 CopyEventBeanExtends.copy(ac02, ea30);
/* 804 */                 ea30.setEac124(Long.valueOf(HBUtil.getSequence("SQ_EAC124")));
/*     */                 
/* 806 */                 ea30.setAae031(((BatchInsureAndTerminateDTO)ac01Lst.get(i)).getAae035());
/*     */                 
/* 808 */                 ea30.setAae002(syscal.getOpym());
/* 809 */                 sess.save(ea30);
/*     */ 
/*     */                 
/* 812 */                 aaz159 = ac02.getAaz159();
/* 813 */                 ac02.setEac070(dto.getEac070());
/*     */                 
/* 815 */                 ac02.setAae030(((BatchInsureAndTerminateDTO)ac01Lst.get(i)).getAae035());
/* 816 */                 ac02.setEac086(((Ab02DTO)listLst.get(j)).getEac086());
/* 817 */                 sess.update(ac02);
/*     */               } 
/*     */             } 
/*     */ 
/*     */             
/* 822 */             Ac20DTO ac20 = new Ac20DTO();
/* 823 */             int ss = 0;
/* 824 */             for (int h = 0; h < list.size(); h++) {
/* 825 */               if (((Ac20DTO)list.get(h)).getAae140().equals(((Ab02DTO)listLst.get(j)).getAae140())) {
/* 826 */                 ac20 = list.get(h);
/* 827 */                 ss = 1;
/*     */                 break;
/*     */               } 
/*     */             } 
/* 831 */             if (ss == 0) {
/* 832 */               ac20 = null;
/*     */             }
/*     */ 
/*     */             
/* 836 */             eventDto.setAaz309("AC22");
/* 837 */             Long aaz308_ac22 = null;
/*     */             try {
/* 839 */               aaz308_ac22 = 
/* 840 */                 BusinessLogBS.initializeBusEvent(eventDto);
/* 841 */             } catch (Exception e) {
/* 842 */               throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */             } 
/* 844 */             Ac22 ac22 = new Ac22();
/* 845 */             ac22.setAaz308(aaz308_ac22);
/* 846 */             ac22.setAaz159(aaz159);
/* 847 */             if (ac20 != null) {
/* 848 */               ac22.setAaa027(ac20.getAaa027());
/* 849 */               ac22.setAac013(ac20.getAac013());
/*     */             } 
/* 851 */             ac22.setAaz001(dto.getAaz001());
/* 852 */             ac22.setAac001(((Ac20DTO)list.get(0)).getAac001());
/* 853 */             ac22.setAae140(((Ab02DTO)listLst.get(j)).getAae140());
/* 854 */             ac22.setEzd001(((Ab02DTO)listLst.get(j)).getEzd001());
/* 855 */             ac22.setEac066("110");
/*     */             
/* 857 */             ac22.setAae030(((BatchInsureAndTerminateDTO)ac01Lst.get(i)).getAae035());
/*     */             
/* 859 */             ac22.setAac050(dto.getAac050());
/* 860 */             if (((Ab02DTO)listLst.get(j)).getAae140().equals("20")) {
/* 861 */               List<Ac02> ac02Lst = bs.findAc02(((Ac20DTO)list.get(0)).getAac001(), "20");
/* 862 */               if (ac02Lst != null && !ac02Lst.isEmpty()) {
/* 863 */                 if (((Ac02)ac02Lst.get(0)).getEac070().equals("2")) {
/* 864 */                   if (Long.valueOf(((Ab02DTO)listLst.get(j)).getAaz289().longValue()).longValue() == 2009L) {
/* 865 */                     ac22.setAaz289(Long.valueOf(2010L));
/* 866 */                   } else if (Long.valueOf(((Ab02DTO)listLst.get(j)).getAaz289().longValue()).longValue() == 2013L) {
/* 867 */                     ac22.setAaz289(Long.valueOf(2014L));
/*     */                   } else {
/* 869 */                     ac22.setAaz289(Long.valueOf(((Ab02DTO)listLst.get(j)).getAaz289().longValue()));
/*     */                   } 
/*     */                 } else {
/* 872 */                   ac22.setAaz289(Long.valueOf(((Ab02DTO)listLst.get(j)).getAaz289().longValue()));
/*     */                 } 
/*     */               } else {
/* 875 */                 ac22.setAaz289(Long.valueOf(((Ab02DTO)listLst.get(j)).getAaz289().longValue()));
/*     */               } 
/*     */             } else {
/* 878 */               ac22.setAaz289(Long.valueOf(((Ab02DTO)listLst.get(j)).getAaz289().longValue()));
/*     */             } 
/* 880 */             ac22.setAab033(((Ab02DTO)listLst.get(j)).getAab033());
/* 881 */             ac22.setAic020(((Ab02DTO)listLst.get(j)).getAae180_lower());
/* 882 */             ac22.setAaz157(Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/* 883 */             ac22.setAae036(HBUtil.getSysdate());
/* 884 */             ac22.setAae011(name);
/* 885 */             ac22.setAae002(syscal.getOpym());
/* 886 */             sess.save(ac22);
/*     */           } 
/*     */         } 
/*     */ 
/*     */         
/* 891 */         ShuXingAlterBS sxbs = new ShuXingAlterBS();
/* 892 */         PeopertyDTO dto_old = sxbs.getPeopertyDTO1(((Ac20DTO)list.get(0)).getAac001());
/* 893 */         if (dto_old.getEac145() == null || !dto_old.getEac145().equals(dto.getEac145())) {
/* 894 */           eventDto.setAaz309("AC30");
/* 895 */           Long aaz308_ac30 = null;
/*     */           try {
/* 897 */             aaz308_ac30 = BusinessLogBS.initializeBusEvent(eventDto);
/* 898 */           } catch (Exception e) {
/* 899 */             throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */           } 
/*     */           
/* 902 */           Ac30 ac30 = new Ac30();
/* 903 */           ac30.setAaz308(aaz308_ac30);
/* 904 */           ac30.setAac001(Long.valueOf(((Ac20DTO)list.get(0)).getAac001().longValue()));
/*     */           
/* 906 */           ac30.setAae035(((BatchInsureAndTerminateDTO)ac01Lst.get(i)).getAae035());
/*     */           
/* 908 */           ac30.setAae160(dto.getAae160());
/* 909 */           ac30.setAae036(HBUtil.getSysdate());
/* 910 */           ac30.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 911 */           sess.save(ac30);
/*     */           
/* 913 */           Ac31 ac31 = new Ac31();
/* 914 */           ac31.setAae122("EAC145");
/* 915 */           ac31.setAaz205(Long.valueOf(HBUtil.getSequence("SQ_AAZ205")));
/* 916 */           ac31.setAae123(dto_old.getEac145());
/* 917 */           ac31.setAae124(dto.getEac145());
/* 918 */           ac31.setAaz308(aaz308_ac30);
/* 919 */           sess.save(ac31);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 924 */     return null;
/*     */   }
/*     */   
/*     */   public String getEac070(Long aac001, String aae140) throws AppException {
/*     */     String eac070;
/* 929 */     Query query_ac05 = HBUtil.getHBSession().createQuery("from Ac02 a where a.aac001=:aac001 and a.aae140=:aae140");
/* 930 */     query_ac05.setLong("aac001", aac001.longValue());
/* 931 */     query_ac05.setString("aae140", aae140);
/* 932 */     List<Ac02> ac05Lst = query_ac05.list();
/*     */     
/* 934 */     if (ac05Lst != null && !ac05Lst.isEmpty()) {
/* 935 */       eac070 = ((Ac02)ac05Lst.get(0)).getEac070();
/*     */     } else {
/* 937 */       return null;
/*     */     } 
/* 939 */     return eac070;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\archivesmaintenance\bs\InsurePayEventOneBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
