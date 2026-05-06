/*     */ package WEB.com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.Ab02DataDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.CutInsureDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PeopertyDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PropertyAlterDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ShuXingAlterBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac05;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac10;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac25;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ac24;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.ArchivesPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.InsuranceRelation2;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.InsuranceRelationInterFace;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ea31;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac13;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac14;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac43;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.bs.MedicalCommonBS;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac20DTO;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class CutInsureEventBS
/*     */   extends BSSupport
/*     */ {
/*     */   private List<Ac05> ac05List;
/*     */   private Long aaz308_all;
/*     */   private List<Long> aaz308Lst;
/*     */   
/*     */   public CutInsureEventBS() {
/*  55 */     if (this.ac05List == null)
/*  56 */       this.ac05List = new ArrayList<Ac05>(); 
/*  57 */     if (this.aaz308Lst == null)
/*  58 */       this.aaz308Lst = new ArrayList<Long>(); 
/*     */   }
/*     */   
/*     */   public int getzimoudanwei(Long aaz002) throws AppException {
/*  62 */     HBSession session = HBUtil.getHBSession();
/*  63 */     String aae011 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/*  64 */     Long aaz001 = Long.valueOf(0L);
/*  65 */     SysCal syscal = new SysCal();
/*  66 */     int flag = 0;
/*  67 */     ArchivesPublicBS bs = new ArchivesPublicBS();
/*  68 */     List<Ac20DTO> list_ac20 = new ArrayList<Ac20DTO>();
/*  69 */     for (int i = 0; i < this.ac05List.size(); i++) {
/*  70 */       Long aaz157 = ((Ac05)this.ac05List.get(i)).getAaz157();
/*  71 */       Query query_ac20 = session.createQuery("from Ac20 a where a.aaz157=:aaz157");
/*  72 */       query_ac20.setLong("aaz157", aaz157.longValue());
/*  73 */       List<Ac20> ac20Lst = query_ac20.list();
/*  74 */       if (ac20Lst != null && !ac20Lst.isEmpty()) {
/*  75 */         aaz001 = ((Ac20)ac20Lst.get(0)).getAaz001();
/*  76 */         if (aaz001.toString().equals("1169") || aaz001.toString().equals("3689")) {
/*  77 */           flag = 1;
/*     */           break;
/*     */         } 
/*     */       } else {
/*  81 */         Query query_ac25 = session.createQuery("from Ac25 a where a.aaz157=:aaz157");
/*  82 */         query_ac25.setLong("aaz157", aaz157.longValue());
/*  83 */         List<Ac25> ac25Lst = query_ac25.list();
/*  84 */         aaz001 = ((Ac25)ac25Lst.get(0)).getAaz001();
/*  85 */         if (aaz001.toString().equals("1169") || aaz001.toString().equals("3689")) {
/*  86 */           flag = 1;
/*     */           break;
/*     */         } 
/*     */       } 
/*     */     } 
/*  91 */     return flag;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 102 */     HBSession session = HBUtil.getHBSession();
/* 103 */     String aae011 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 104 */     Long aaz001 = Long.valueOf(0L);
/* 105 */     SysCal syscal = new SysCal();
/* 106 */     ArchivesPublicBS bs = new ArchivesPublicBS();
/* 107 */     List<Ac20DTO> list_ac20 = new ArrayList<Ac20DTO>(); int i;
/* 108 */     for (i = 0; i < this.ac05List.size(); i++) {
/* 109 */       Long aaz157 = ((Ac05)this.ac05List.get(i)).getAaz157();
/* 110 */       Query query_ac20 = session.createQuery("from Ac20 a where a.aaz157=:aaz157");
/* 111 */       query_ac20.setLong("aaz157", aaz157.longValue());
/* 112 */       List<Ac20> ac20Lst = query_ac20.list();
/* 113 */       if (ac20Lst != null && !ac20Lst.isEmpty()) {
/* 114 */         Ac20 ac20 = ac20Lst.get(0);
/* 115 */         Ac20DTO ac20dto = new Ac20DTO();
/* 116 */         CopyEventBeanExtends.copy(ac20, ac20dto);
/* 117 */         ac20dto.setAac031("3");
/* 118 */         ac20dto.setAae031(((Ac05)this.ac05List.get(i)).getAae035());
/* 119 */         ac20dto.setAaz308(((Ac05)this.ac05List.get(i)).getAaz308());
/* 120 */         ac20dto.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 121 */         ac20dto.setAae036(HBUtil.getSysdate());
/* 122 */         list_ac20.add(ac20dto);
/* 123 */         aaz001 = ac20.getAaz001();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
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
/*     */       else {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 154 */         Query query_ac25 = session.createQuery("from Ac25 a where a.aaz157=:aaz157");
/* 155 */         query_ac25.setLong("aaz157", aaz157.longValue());
/* 156 */         List<Ac25> ac25Lst = query_ac25.list();
/* 157 */         Ac25 ac25 = ac25Lst.get(0);
/* 158 */         Ea31 ea31 = new Ea31();
/* 159 */         CopyEventBeanExtends.copy(ac25, ea31);
/* 160 */         ea31.setEac123(Long.valueOf(HBUtil.getSequence("SQ_EAC123")));
/* 161 */         ea31.setAae031(((Ac05)this.ac05List.get(i)).getAae035());
/* 162 */         ea31.setAae002(syscal.getOpym());
/* 163 */         session.save(ea31);
/* 164 */         ac25.setAac031("3");
/* 165 */         ac25.setAae002(syscal.getOpym());
/* 166 */         session.update(ac25);
/*     */       } 
/*     */     } 
/* 169 */     if (list_ac20 != null && !list_ac20.isEmpty()) {
/* 170 */       bs.entrustRelationMaintain(list_ac20, ((Ac20DTO)list_ac20.get(0)).getEac066(), (InsuranceRelationInterFace)new InsuranceRelation2());
/*     */     }
/*     */     
/* 173 */     session.flush();
/*     */     
/* 175 */     if (aaz001.longValue() == 47231L) {
/*     */       
/*     */       try {
/* 178 */         Long aae003 = Long.valueOf(DateUtil.addMonths(syscal.getOpym().intValue(), 0));
/* 179 */         CallableStatement proc = session.connection().prepareCall(
/* 180 */             "{call SBP_FUNDCOLLECT.p_Personmedaccounthandle(?,?,?,?,?,?)}");
/* 181 */         proc.setLong(1, aaz002.longValue());
/* 182 */         proc.setLong(2, aae003.longValue());
/* 183 */         proc.setString(3, "1");
/* 184 */         proc.setString(4, aae011);
/* 185 */         proc.registerOutParameter(5, 4);
/* 186 */         proc.registerOutParameter(6, 12);
/* 187 */         proc.execute();
/* 188 */         int return_ret = proc.getInt(5);
/* 189 */         String return_msg = proc.getString(6);
/* 190 */         proc.close();
/* 191 */         if (return_ret == -1) {
/* 192 */           throw new AppException(return_msg);
/*     */         }
/* 194 */       } catch (Exception e) {
/* 195 */         throw new AppException("璋冪敤鍖讳繚涓笎棰勫垝娓呴€€瀛樺偍杩囩▼寮傚父", e);
/*     */       } 
/*     */     } else {
/*     */       try {
/* 199 */         CallableStatement proc = session.connection().prepareCall(
/* 200 */             "{call SBP_FUNDCOLLECT.p_Personmedaccounthandle(?,?,?,?,?,?)}");
/* 201 */         proc.setLong(1, aaz002.longValue());
/* 202 */         proc.setLong(2, syscal.getOpym().longValue());
/* 203 */         proc.setString(3, "1");
/* 204 */         proc.setString(4, aae011);
/* 205 */         proc.registerOutParameter(5, 4);
/* 206 */         proc.registerOutParameter(6, 12);
/* 207 */         proc.execute();
/* 208 */         int return_ret = proc.getInt(5);
/* 209 */         String return_msg = proc.getString(6);
/* 210 */         proc.close();
/* 211 */         if (return_ret == -1) {
/* 212 */           throw new AppException(return_msg);
/*     */         }
/* 214 */       } catch (Exception e) {
/* 215 */         throw new AppException("璋冪敤鍖讳繚涓笎棰勫垝娓呴€€瀛樺偍杩囩▼寮傚父", e);
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 222 */     if (this.aaz308Lst != null && !this.aaz308Lst.isEmpty()) {
/* 223 */       for (i = 0; i < this.aaz308Lst.size(); i++) {
/*     */         
/* 225 */         Long aae002 = Long.valueOf(0L);
/* 226 */         String aaa121 = "A20022";
/* 227 */         aae002 = syscal.getOpym();
/*     */         try {
/* 229 */           CallableStatement proc = session.connection().prepareCall(
/* 230 */               "{call SBP_FUNDCOLLECT.p_Backfee(?,?,?,?,?,?)}");
/* 231 */           proc.setLong(1, ((Long)this.aaz308Lst.get(i)).longValue());
/* 232 */           proc.setLong(2, aae002.longValue());
/* 233 */           proc.setString(3, aaa121);
/* 234 */           proc.setString(4, aae011);
/* 235 */           proc.registerOutParameter(5, 4);
/* 236 */           proc.registerOutParameter(6, 12);
/* 237 */           proc.execute();
/* 238 */           int return_ret = proc.getInt(5);
/* 239 */           String return_msg = proc.getString(6);
/* 240 */           proc.close();
/* 241 */           if (return_ret == -1) {
/* 242 */             throw new AppException(return_msg);
/*     */           }
/* 244 */         } catch (Exception e) {
/* 245 */           throw new AppException("璋冪敤鍩洪噾閫€杩樺瓨鍌ㄨ繃绋嬪紓甯?, e);
/*     */         }
/*     */       
/*     */       } 
/* 249 */     } else if (this.aaz308_all != null) {
/* 250 */       Long aae002 = Long.valueOf(0L);
/* 251 */       String aaa121 = "A20022";
/* 252 */       aae002 = syscal.getOpym();
/*     */       try {
/* 254 */         CallableStatement proc = session.connection().prepareCall(
/* 255 */             "{call SBP_FUNDCOLLECT.p_Backfee(?,?,?,?,?,?)}");
/* 256 */         proc.setLong(1, this.aaz308_all.longValue());
/* 257 */         proc.setLong(2, aae002.longValue());
/* 258 */         proc.setString(3, aaa121);
/* 259 */         proc.setString(4, aae011);
/* 260 */         proc.registerOutParameter(5, 4);
/* 261 */         proc.registerOutParameter(6, 12);
/* 262 */         proc.execute();
/* 263 */         int return_ret = proc.getInt(5);
/* 264 */         String return_msg = proc.getString(6);
/* 265 */         proc.close();
/* 266 */         if (return_ret == -1) {
/* 267 */           throw new AppException(return_msg);
/*     */         }
/* 269 */       } catch (Exception e) {
/* 270 */         throw new AppException("璋冪敤鍩洪噾閫€杩樺瓨鍌ㄨ繃绋嬪紓甯?, e);
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 277 */     int h = 0;
/* 278 */     Long aac001s = Long.valueOf(0L);
/* 279 */     for (int j = 0; j < list_ac20.size(); j++) {
/* 280 */       aac001s = ((Ac20DTO)list_ac20.get(j)).getAac001();
/* 281 */       if (((Ac20DTO)list_ac20.get(j)).getAae140().substring(0, 1).equals("2")) {
/* 282 */         h = 1;
/*     */         break;
/*     */       } 
/*     */     } 
/* 286 */     if (h == 1) {
/* 287 */       List<Long> aac001Lst = new ArrayList<Long>();
/*     */ 
/*     */       
/* 290 */       HBSession sess = HBUtil.getHBSession();
/* 291 */       String ln_count = sess.createSQLQuery("select count(1) from ac43 where aac001='" + aac001s + "' and aae140=20 and aae003='" + syscal.getOpym() + "' and aae017='0' and  aaa121='A10020'").list().get(0).toString();
/* 292 */       Long aae003 = syscal.getOpym();
/* 293 */       if (Long.parseLong(ln_count) > 0L) {
/* 294 */         aae003 = Long.valueOf(DateUtil.addMonths(syscal.getOpym().intValue(), 1));
/*     */       }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 302 */       for (int k = 0; k < list_ac20.size(); k++) {
/* 303 */         if (aac001Lst == null || aac001Lst.isEmpty()) {
/* 304 */           String akc021; Long aac001 = ((Ac20DTO)list_ac20.get(k)).getAac001();
/* 305 */           ShuXingAlterBS sxAlter = new ShuXingAlterBS();
/* 306 */           PeopertyDTO dto_old = sxAlter.getPeopertyDTO(aac001);
/*     */ 
/*     */           
/* 309 */           Date aae035 = DateUtil.compactStringToDate(String.valueOf(aae003 + "01"));
/*     */           
/*     */           try {
/* 312 */             akc021 = MedicalCommonBS.getChangeQualification(String.valueOf(aac001), "2", dto_old.getEac076(), dto_old.getEac078(), dto_old.getEac077(), "0", aae035, SysUtil.getCacheCurrentUser().getUser().getUsername(), Long.valueOf(0L));
/* 313 */           } catch (Exception e) {
/* 314 */             throw new AppException("鑾峰彇鍖荤枟绫诲埆鍑洪敊锛屼汉鍛業D锛? + String.valueOf(aac001), e);
/*     */           } 
/* 316 */           if (akc021 != null) {
/* 317 */             if (dto_old.getAkc021() != null && !dto_old.getAkc021().equals("akc021")) {
/* 318 */               Query query_ac10 = session.createQuery("from Ac10 a where a.aac001=:aac001 and a.aac155='AKC021'");
/* 319 */               query_ac10.setLong("aac001", aac001.longValue());
/* 320 */               Ac10 ac10 = query_ac10.list().get(0);
/* 321 */               ac10.setAac156(akc021);
/* 322 */               session.update(ac10);
/* 323 */             } else if (dto_old.getAkc021() == null) {
/* 324 */               Ac10 ac10 = new Ac10();
/* 325 */               ac10.setAac155("AKC021");
/* 326 */               ac10.setAac156(akc021);
/* 327 */               ac10.setAac001(aac001);
/* 328 */               ac10.setAaz305(Long.valueOf(HBUtil.getSequence("SQ_AAZ305")));
/* 329 */               session.save(ac10);
/*     */             } 
/*     */           }
/* 332 */           aac001Lst.add(aac001);
/*     */         } else {
/* 334 */           int s = 0;
/* 335 */           Long aac001 = ((Ac20DTO)list_ac20.get(k)).getAac001();
/* 336 */           for (int m = 0; m < aac001Lst.size(); m++) {
/* 337 */             if (((Long)aac001Lst.get(m)).longValue() == aac001.longValue()) {
/* 338 */               s = 1;
/*     */               break;
/*     */             } 
/*     */           } 
/* 342 */           if (s == 0) {
/* 343 */             String akc021; ShuXingAlterBS sxAlter = new ShuXingAlterBS();
/* 344 */             PeopertyDTO dto_old = sxAlter.getPeopertyDTO(aac001);
/* 345 */             Date aae035 = DateUtil.compactStringToDate(String.valueOf(aae003 + "01"));
/*     */             
/*     */             try {
/* 348 */               akc021 = MedicalCommonBS.getChangeQualification(String.valueOf(aac001), "2", dto_old.getEac076(), dto_old.getEac078(), dto_old.getEac077(), "0", aae035, SysUtil.getCacheCurrentUser().getUser().getUsername(), Long.valueOf(0L));
/* 349 */             } catch (Exception e) {
/* 350 */               throw new AppException("鑾峰彇鍖荤枟绫诲埆鍑洪敊锛屼汉鍛業D锛? + String.valueOf(aac001), e);
/*     */             } 
/* 352 */             if (akc021 != null) {
/* 353 */               if (dto_old.getAkc021() != null && !dto_old.getAkc021().equals("akc021")) {
/* 354 */                 Query query_ac10 = session.createQuery("from Ac10 a where a.aac001=:aac001 and a.aac155='AKC021'");
/* 355 */                 query_ac10.setLong("aac001", aac001.longValue());
/* 356 */                 Ac10 ac10 = query_ac10.list().get(0);
/* 357 */                 ac10.setAac156(akc021);
/* 358 */                 session.update(ac10);
/* 359 */               } else if (dto_old.getAkc021() == null) {
/* 360 */                 Ac10 ac10 = new Ac10();
/* 361 */                 ac10.setAac155("AKC021");
/* 362 */                 ac10.setAac156(akc021);
/* 363 */                 ac10.setAac001(aac001);
/* 364 */                 ac10.setAaz305(Long.valueOf(HBUtil.getSequence("SQ_AAZ305")));
/* 365 */                 session.save(ac10);
/*     */               } 
/*     */             }
/* 368 */             aac001Lst.add(aac001);
/*     */           } 
/*     */         } 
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
/*     */   public void load(Long aaz308) throws AppException {
/* 386 */     Query query_ac05 = HBUtil.getHBSession().createQuery(
/* 387 */         "from Ac05 a where a.aaz308=:aaz308");
/* 388 */     query_ac05.setLong("aaz308", aaz308.longValue());
/* 389 */     List<Ac05> ac05Lst = query_ac05.list();
/* 390 */     if (ac05Lst != null && !ac05Lst.isEmpty()) {
/* 391 */       this.ac05List.addAll(ac05Lst);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void load1(Long aaz308) throws AppException {
/* 398 */     if (this.aaz308_all == null) {
/* 399 */       this.aaz308_all = new Long(aaz308.longValue());
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void load2(Long aaz308) throws AppException {
/* 405 */     List<Long> list = new ArrayList<Long>();
/* 406 */     list.add(aaz308);
/* 407 */     this.aaz308Lst.addAll(list);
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
/*     */   public Object save(CutInsureDTO dto) throws AppException {
/* 424 */     HBSession sess = HBUtil.getHBSession();
/* 425 */     UnitsPublicBS bs = new UnitsPublicBS();
/* 426 */     SysCal syscal = new SysCal();
/* 427 */     Long aaz001 = ((Ab02DataDTO)dto.getAb02List().get(0)).getAaz001();
/* 428 */     String name = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 429 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 430 */     eventDto.setAaz002(dto.getAaz002());
/* 431 */     eventDto.setAaz309("AC05");
/* 432 */     Long aaz308 = null;
/* 433 */     for (int i = 0; i < dto.getAb02List().size(); i++) {
/*     */ 
/*     */       
/*     */       try {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 443 */         aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 444 */       } catch (Exception e) {
/* 445 */         throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */       } 
/* 447 */       Ac05 ac05 = new Ac05();
/* 448 */       ac05.setAaz308(aaz308);
/* 449 */       ac05.setAac050(dto.getAac050());
/* 450 */       ac05.setAaz159(Long.valueOf(((Ab02DataDTO)dto.getAb02List().get(i)).getAaz159()));
/* 451 */       ac05.setAaz157(Long.valueOf(((Ab02DataDTO)dto.getAb02List().get(i)).getAaz157()));
/* 452 */       ac05.setAae035(syscal.getOpym());
/* 453 */       ac05.setAae160(dto.getAae160());
/* 454 */       ac05.setAae036(HBUtil.getSysdate());
/* 455 */       ac05.setAae011(name);
/*     */       
/* 457 */       if (dto.getAae013() != null && !dto.getAae013().equals("")) {
/* 458 */         ac05.setAae013(dto.getAae013());
/*     */       }
/*     */ 
/*     */       
/* 462 */       sess.save(ac05);
/*     */       
/* 464 */       Ac24 ac24 = new Ac24();
/* 465 */       ac24.setAaz308(aaz308);
/* 466 */       ac24.setEae001("AC20");
/* 467 */       ac24.setAaz162(Long.valueOf(HBUtil.getSequence("SQ_AAZ162")));
/* 468 */       ac24.setAae122("AAC031");
/* 469 */       ac24.setAae123(((Ab02DataDTO)dto.getAb02List().get(i)).getAac031());
/* 470 */       ac24.setAae124("3");
/* 471 */       ac24.setAae121("涓汉缂磋垂鐘舵€?);
/* 472 */       sess.save(ac24);
/*     */     } 
/*     */     
/* 475 */     ShuXingAlterBS ppbs = new ShuXingAlterBS();
/* 476 */     if (ppbs.getEab014(((Ab02DataDTO)dto.getAb02List().get(0)).getAaz001()).equalsIgnoreCase("0") && 
/* 477 */       dto.getChecked().equals("1")) {
/*     */       
/* 479 */       UnitsPublicBS upbs = new UnitsPublicBS();
/*     */       
/* 481 */       for (int j = 0; j < dto.getAb02List().size(); j++) {
/* 482 */         if (((Ab02DataDTO)dto.getAb02List().get(j)).getAae140().equals("10") || ((Ab02DataDTO)dto.getAb02List().get(j)).getAae140().equals("11")) {
/* 483 */           List<Ac43> ac43Lst = upbs.checkac43two(dto.getAac001(), Long.valueOf(dto.getAae035()), syscal.getOpym(), ((Ab02DataDTO)dto.getAb02List().get(j)).getAae140(), aaz001);
/* 484 */           if (ac43Lst != null && !ac43Lst.isEmpty()) {
/* 485 */             PropertyAlterDTO propertydto = ppbs.getPersonInfotoo(dto.getAac001(), ((Ab02DataDTO)dto.getAb02List().get(0)).getAaz001());
/*     */             
/* 487 */             eventDto.setAaz309("AC13");
/* 488 */             Long aaz308_ac13 = BusinessLogBS.initializeBusEvent(eventDto);
/* 489 */             Ac13 ac13 = new Ac13();
/* 490 */             ac13.setAab033(dto.getAab033());
/* 491 */             ac13.setAaz308(aaz308_ac13);
/* 492 */             ac13.setEaa035(dto.getEaa035());
/* 493 */             ac13.setEaz040("浜哄憳鍑忓皯浜х敓閫€璐癸紒");
/* 494 */             if (propertydto.getEab014().equals("0")) {
/* 495 */               ac13.setEaz133("1");
/*     */             } else {
/* 497 */               ac13.setEaz133("2");
/*     */             } 
/* 499 */             sess.save(ac13);
/* 500 */             for (int k = 0; k < ac43Lst.size(); k++) {
/* 501 */               Ac14 ac14 = new Ac14();
/* 502 */               ac14.setAaz223(((Ac43)ac43Lst.get(k)).getAaz223());
/* 503 */               ac14.setAaz308(ac13.getAaz308());
/* 504 */               ac14.setEaz039(Long.valueOf(HBUtil.getSequence("SQ_EAZ039")));
/* 505 */               sess.save(ac14);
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
/* 516 */     return null;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\archivesmaintenance\bs\CutInsureEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
