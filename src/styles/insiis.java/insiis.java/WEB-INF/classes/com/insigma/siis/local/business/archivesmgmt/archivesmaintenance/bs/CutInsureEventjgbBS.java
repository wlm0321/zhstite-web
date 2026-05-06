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
/*     */ import com.insigma.siis.local.util.KeyAndValueDTO;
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
/*     */ public class CutInsureEventjgbBS
/*     */   extends BSSupport
/*     */ {
/*     */   private List<Ac05> ac05List;
/*     */   private Long aaz308_all;
/*     */   private List<Long> aaz308Lst;
/*     */   
/*     */   public CutInsureEventjgbBS() {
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
/* 175 */     if (this.aaz308Lst != null && !this.aaz308Lst.isEmpty()) {
/* 176 */       for (i = 0; i < this.aaz308Lst.size(); i++) {
/*     */         
/* 178 */         Long aae002 = Long.valueOf(0L);
/* 179 */         String aaa121 = "A20022";
/* 180 */         aae002 = syscal.getOpym();
/*     */         try {
/* 182 */           CallableStatement proc = session.connection().prepareCall(
/* 183 */               "{call SBP_FUNDCOLLECT.p_Backfee(?,?,?,?,?,?)}");
/* 184 */           proc.setLong(1, ((Long)this.aaz308Lst.get(i)).longValue());
/* 185 */           proc.setLong(2, aae002.longValue());
/* 186 */           proc.setString(3, aaa121);
/* 187 */           proc.setString(4, aae011);
/* 188 */           proc.registerOutParameter(5, 4);
/* 189 */           proc.registerOutParameter(6, 12);
/* 190 */           proc.execute();
/* 191 */           int return_ret = proc.getInt(5);
/* 192 */           String return_msg = proc.getString(6);
/* 193 */           proc.close();
/* 194 */           if (return_ret == -1) {
/* 195 */             throw new AppException(return_msg);
/*     */           }
/* 197 */         } catch (Exception e) {
/* 198 */           throw new AppException("璋冪敤鍩洪噾閫€杩樺瓨鍌ㄨ繃绋嬪紓甯?, e);
/*     */         }
/*     */       
/*     */       } 
/* 202 */     } else if (this.aaz308_all != null) {
/* 203 */       Long aae002 = Long.valueOf(0L);
/* 204 */       String aaa121 = "A20022";
/* 205 */       aae002 = syscal.getOpym();
/*     */       try {
/* 207 */         CallableStatement proc = session.connection().prepareCall(
/* 208 */             "{call SBP_FUNDCOLLECT.p_Backfee(?,?,?,?,?,?)}");
/* 209 */         proc.setLong(1, this.aaz308_all.longValue());
/* 210 */         proc.setLong(2, aae002.longValue());
/* 211 */         proc.setString(3, aaa121);
/* 212 */         proc.setString(4, aae011);
/* 213 */         proc.registerOutParameter(5, 4);
/* 214 */         proc.registerOutParameter(6, 12);
/* 215 */         proc.execute();
/* 216 */         int return_ret = proc.getInt(5);
/* 217 */         String return_msg = proc.getString(6);
/* 218 */         proc.close();
/* 219 */         if (return_ret == -1) {
/* 220 */           throw new AppException(return_msg);
/*     */         }
/* 222 */       } catch (Exception e) {
/* 223 */         throw new AppException("璋冪敤鍩洪噾閫€杩樺瓨鍌ㄨ繃绋嬪紓甯?, e);
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 230 */     int h = 0;
/* 231 */     Long aac001s = Long.valueOf(0L);
/* 232 */     for (int j = 0; j < list_ac20.size(); j++) {
/* 233 */       aac001s = ((Ac20DTO)list_ac20.get(j)).getAac001();
/* 234 */       if (((Ac20DTO)list_ac20.get(j)).getAae140().substring(0, 1).equals("2")) {
/* 235 */         h = 1;
/*     */         break;
/*     */       } 
/*     */     } 
/* 239 */     if (h == 1) {
/* 240 */       List<Long> aac001Lst = new ArrayList<Long>();
/*     */ 
/*     */       
/* 243 */       HBSession sess = HBUtil.getHBSession();
/* 244 */       String ln_count = sess.createSQLQuery("select count(1) from ac43 where aac001='" + aac001s + "' and aae140=20 and aae003='" + syscal.getOpym() + "' and aae017='0' and  aaa121='A10020'").list().get(0).toString();
/* 245 */       Long aae003 = syscal.getOpym();
/* 246 */       if (Long.parseLong(ln_count) > 0L) {
/* 247 */         aae003 = Long.valueOf(DateUtil.addMonths(syscal.getOpym().intValue(), 1));
/*     */       }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 255 */       for (int k = 0; k < list_ac20.size(); k++) {
/* 256 */         if (aac001Lst == null || aac001Lst.isEmpty()) {
/* 257 */           String akc021; Long aac001 = ((Ac20DTO)list_ac20.get(k)).getAac001();
/* 258 */           ShuXingAlterBS sxAlter = new ShuXingAlterBS();
/* 259 */           PeopertyDTO dto_old = sxAlter.getPeopertyDTO(aac001);
/*     */ 
/*     */           
/* 262 */           Date aae035 = DateUtil.compactStringToDate(String.valueOf(aae003 + "01"));
/*     */           
/*     */           try {
/* 265 */             akc021 = MedicalCommonBS.getChangeQualification(String.valueOf(aac001), "2", dto_old.getEac076(), dto_old.getEac078(), dto_old.getEac077(), "0", aae035, SysUtil.getCacheCurrentUser().getUser().getUsername(), Long.valueOf(0L));
/* 266 */           } catch (Exception e) {
/* 267 */             throw new AppException("鑾峰彇鍖荤枟绫诲埆鍑洪敊锛屼汉鍛業D锛? + String.valueOf(aac001), e);
/*     */           } 
/* 269 */           if (akc021 != null) {
/* 270 */             if (dto_old.getAkc021() != null && !dto_old.getAkc021().equals("akc021")) {
/* 271 */               Query query_ac10 = session.createQuery("from Ac10 a where a.aac001=:aac001 and a.aac155='AKC021'");
/* 272 */               query_ac10.setLong("aac001", aac001.longValue());
/* 273 */               Ac10 ac10 = query_ac10.list().get(0);
/* 274 */               ac10.setAac156(akc021);
/* 275 */               session.update(ac10);
/* 276 */             } else if (dto_old.getAkc021() == null) {
/* 277 */               Ac10 ac10 = new Ac10();
/* 278 */               ac10.setAac155("AKC021");
/* 279 */               ac10.setAac156(akc021);
/* 280 */               ac10.setAac001(aac001);
/* 281 */               ac10.setAaz305(Long.valueOf(HBUtil.getSequence("SQ_AAZ305")));
/* 282 */               session.save(ac10);
/*     */             } 
/*     */           }
/* 285 */           aac001Lst.add(aac001);
/*     */         } else {
/* 287 */           int s = 0;
/* 288 */           Long aac001 = ((Ac20DTO)list_ac20.get(k)).getAac001();
/* 289 */           for (int m = 0; m < aac001Lst.size(); m++) {
/* 290 */             if (((Long)aac001Lst.get(m)).longValue() == aac001.longValue()) {
/* 291 */               s = 1;
/*     */               break;
/*     */             } 
/*     */           } 
/* 295 */           if (s == 0) {
/* 296 */             String akc021; ShuXingAlterBS sxAlter = new ShuXingAlterBS();
/* 297 */             PeopertyDTO dto_old = sxAlter.getPeopertyDTO(aac001);
/* 298 */             Date aae035 = DateUtil.compactStringToDate(String.valueOf(aae003 + "01"));
/*     */             
/*     */             try {
/* 301 */               akc021 = MedicalCommonBS.getChangeQualification(String.valueOf(aac001), "2", dto_old.getEac076(), dto_old.getEac078(), dto_old.getEac077(), "0", aae035, SysUtil.getCacheCurrentUser().getUser().getUsername(), Long.valueOf(0L));
/* 302 */             } catch (Exception e) {
/* 303 */               throw new AppException("鑾峰彇鍖荤枟绫诲埆鍑洪敊锛屼汉鍛業D锛? + String.valueOf(aac001), e);
/*     */             } 
/* 305 */             if (akc021 != null) {
/* 306 */               if (dto_old.getAkc021() != null && !dto_old.getAkc021().equals("akc021")) {
/* 307 */                 Query query_ac10 = session.createQuery("from Ac10 a where a.aac001=:aac001 and a.aac155='AKC021'");
/* 308 */                 query_ac10.setLong("aac001", aac001.longValue());
/* 309 */                 Ac10 ac10 = query_ac10.list().get(0);
/* 310 */                 ac10.setAac156(akc021);
/* 311 */                 session.update(ac10);
/* 312 */               } else if (dto_old.getAkc021() == null) {
/* 313 */                 Ac10 ac10 = new Ac10();
/* 314 */                 ac10.setAac155("AKC021");
/* 315 */                 ac10.setAac156(akc021);
/* 316 */                 ac10.setAac001(aac001);
/* 317 */                 ac10.setAaz305(Long.valueOf(HBUtil.getSequence("SQ_AAZ305")));
/* 318 */                 session.save(ac10);
/*     */               } 
/*     */             }
/* 321 */             aac001Lst.add(aac001);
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
/* 339 */     Query query_ac05 = HBUtil.getHBSession().createQuery(
/* 340 */         "from Ac05 a where a.aaz308=:aaz308");
/* 341 */     query_ac05.setLong("aaz308", aaz308.longValue());
/* 342 */     List<Ac05> ac05Lst = query_ac05.list();
/* 343 */     if (ac05Lst != null && !ac05Lst.isEmpty()) {
/* 344 */       this.ac05List.addAll(ac05Lst);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void load1(Long aaz308) throws AppException {
/* 351 */     if (this.aaz308_all == null) {
/* 352 */       this.aaz308_all = new Long(aaz308.longValue());
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void load2(Long aaz308) throws AppException {
/* 358 */     List<Long> list = new ArrayList<Long>();
/* 359 */     list.add(aaz308);
/* 360 */     this.aaz308Lst.addAll(list);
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
/* 377 */     HBSession sess = HBUtil.getHBSession();
/* 378 */     UnitsPublicBS bs = new UnitsPublicBS();
/* 379 */     SysCal syscal = new SysCal();
/* 380 */     Long aaz001 = ((Ab02DataDTO)dto.getAb02List().get(0)).getAaz001();
/* 381 */     String name = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 382 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 383 */     eventDto.setAaz002(dto.getAaz002());
/* 384 */     eventDto.setAaz309("AC05");
/* 385 */     Long aaz308 = null;
/* 386 */     for (int i = 0; i < dto.getAb02List().size(); i++) {
/* 387 */       if (((Ab02DataDTO)dto.getAb02List().get(i)).getAae140().equals("10") || ((Ab02DataDTO)dto.getAb02List().get(i)).getAae140().equals("11")) {
/* 388 */         KeyAndValueDTO<Long, String> kvdto = bs.checkac20(dto.getAac001(), ((Ab02DataDTO)dto.getAb02List().get(i)).getAae140());
/* 389 */         if (Long.valueOf(((Long)kvdto.getKey()).toString().substring(0, 6)).longValue() > Long.valueOf(dto.getAae035()).longValue()) {
/* 390 */           throw new AppException(String.valueOf((String)kvdto.getValue()) + "鐨勫弬淇濈即璐圭殑寮€濮嬫椂闂? + kvdto.getKey() + "澶т簬瑕佸噺灏戞椂闂?);
/*     */         }
/*     */       } 
/*     */ 
/*     */       
/*     */       try {
/* 396 */         aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 397 */       } catch (Exception e) {
/* 398 */         throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */       } 
/* 400 */       Ac05 ac05 = new Ac05();
/* 401 */       ac05.setAaz308(aaz308);
/* 402 */       ac05.setAac050(dto.getAac050());
/* 403 */       ac05.setAaz159(Long.valueOf(((Ab02DataDTO)dto.getAb02List().get(i)).getAaz159()));
/* 404 */       ac05.setAaz157(Long.valueOf(((Ab02DataDTO)dto.getAb02List().get(i)).getAaz157()));
/* 405 */       if (((Ab02DataDTO)dto.getAb02List().get(i)).getAae140().equalsIgnoreCase("10") || ((Ab02DataDTO)dto.getAb02List().get(i)).getAae140().equalsIgnoreCase("11")) {
/* 406 */         ac05.setAae035(Long.valueOf(dto.getAae035()));
/*     */       } else {
/* 408 */         ac05.setAae035(syscal.getOpym());
/*     */       } 
/* 410 */       ac05.setAae160(dto.getAae160());
/* 411 */       ac05.setAae036(HBUtil.getSysdate());
/* 412 */       ac05.setAae011(name);
/*     */       
/* 414 */       if (dto.getAae013() != null && !dto.getAae013().equals("")) {
/* 415 */         ac05.setAae013(dto.getAae013());
/*     */       }
/*     */ 
/*     */       
/* 419 */       sess.save(ac05);
/*     */       
/* 421 */       Ac24 ac24 = new Ac24();
/* 422 */       ac24.setAaz308(aaz308);
/* 423 */       ac24.setEae001("AC20");
/* 424 */       ac24.setAaz162(Long.valueOf(HBUtil.getSequence("SQ_AAZ162")));
/* 425 */       ac24.setAae122("AAC031");
/* 426 */       ac24.setAae123(((Ab02DataDTO)dto.getAb02List().get(i)).getAac031());
/* 427 */       ac24.setAae124("3");
/* 428 */       ac24.setAae121("涓汉缂磋垂鐘舵€?);
/* 429 */       sess.save(ac24);
/*     */     } 
/*     */     
/* 432 */     ShuXingAlterBS ppbs = new ShuXingAlterBS();
/* 433 */     if (ppbs.getEab014(((Ab02DataDTO)dto.getAb02List().get(0)).getAaz001()).equalsIgnoreCase("0") && 
/* 434 */       dto.getChecked().equals("1")) {
/*     */       
/* 436 */       UnitsPublicBS upbs = new UnitsPublicBS();
/*     */       
/* 438 */       for (int j = 0; j < dto.getAb02List().size(); j++) {
/* 439 */         if (((Ab02DataDTO)dto.getAb02List().get(j)).getAae140().equals("10") || ((Ab02DataDTO)dto.getAb02List().get(j)).getAae140().equals("11")) {
/* 440 */           List<Ac43> ac43Lst = upbs.checkac43two(dto.getAac001(), Long.valueOf(dto.getAae035()), syscal.getOpym(), ((Ab02DataDTO)dto.getAb02List().get(j)).getAae140(), aaz001);
/* 441 */           if (ac43Lst != null && !ac43Lst.isEmpty()) {
/* 442 */             PropertyAlterDTO propertydto = ppbs.getPersonInfotoo(dto.getAac001(), ((Ab02DataDTO)dto.getAb02List().get(0)).getAaz001());
/*     */             
/* 444 */             eventDto.setAaz309("AC13");
/* 445 */             Long aaz308_ac13 = BusinessLogBS.initializeBusEvent(eventDto);
/* 446 */             Ac13 ac13 = new Ac13();
/* 447 */             ac13.setAab033(dto.getAab033());
/* 448 */             ac13.setAaz308(aaz308_ac13);
/* 449 */             ac13.setEaa035(dto.getEaa035());
/* 450 */             ac13.setEaz040("浜哄憳鍑忓皯浜х敓閫€璐癸紒");
/* 451 */             if (propertydto.getEab014().equals("0")) {
/* 452 */               ac13.setEaz133("1");
/*     */             } else {
/* 454 */               ac13.setEaz133("2");
/*     */             } 
/* 456 */             sess.save(ac13);
/* 457 */             for (int k = 0; k < ac43Lst.size(); k++) {
/* 458 */               Ac14 ac14 = new Ac14();
/* 459 */               ac14.setAaz223(((Ac43)ac43Lst.get(k)).getAaz223());
/* 460 */               ac14.setAaz308(ac13.getAaz308());
/* 461 */               ac14.setEaz039(Long.valueOf(HBUtil.getSequence("SQ_EAZ039")));
/* 462 */               sess.save(ac14);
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
/* 473 */     return null;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\archivesmaintenance\bs\CutInsureEventjgbBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
