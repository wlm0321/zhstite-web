/*     */ package WEB.com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.CollectRuleDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.InsureDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PeopertyDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ShuXingAlterBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac05;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac10;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac21;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac22;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac23;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac25;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ac24;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.ArchivesPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.InsuranceRelation;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.InsuranceRelationDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.InsuranceRelationInterFace;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.YearCal;
/*     */ import com.insigma.siis.local.business.common.entity.Ea31;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.bs.MedicalAccountBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.bs.MedicalCommonBS;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurealter.PersonInsrueAlterDTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac02DTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac20DTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.CheckAae140DTO;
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
/*     */ public class PersonInsueAlterEventBS extends BSSupport {
/*     */   public PersonInsueAlterEventBS() {
/*  47 */     if (this.ac05List == null)
/*  48 */       this.ac05List = new ArrayList<Ac05>(); 
/*  49 */     if (this.ac24List == null) {
/*  50 */       this.ac24List = new ArrayList<Ac24>();
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private List<Ac05> ac05List;
/*     */ 
/*     */   
/*     */   private List<Ac24> ac24List;
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/*  64 */     HBSession session = HBUtil.getHBSession();
/*  65 */     String aae011 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/*  66 */     SysCal syscal = new SysCal();
/*  67 */     ArchivesPublicBS bs = new ArchivesPublicBS();
/*  68 */     List<Ac20DTO> list_ac20 = new ArrayList<Ac20DTO>();
/*  69 */     for (int i = 0; i < this.ac05List.size(); i++) {
/*  70 */       Long aaz157 = ((Ac05)this.ac05List.get(i)).getAaz157();
/*  71 */       Query query_ac20 = session.createQuery("from Ac20 a where a.aaz157=:aaz157");
/*  72 */       query_ac20.setLong("aaz157", aaz157.longValue());
/*  73 */       List<Ac20> ac20Lst = query_ac20.list();
/*  74 */       if (ac20Lst != null && !ac20Lst.isEmpty()) {
/*  75 */         Ac20 ac20 = ac20Lst.get(0);
/*  76 */         Ac20DTO ac20dto = new Ac20DTO();
/*  77 */         CopyEventBeanExtends.copy(ac20, ac20dto);
/*  78 */         ac20dto.setAac031("3");
/*  79 */         ac20dto.setAae031(((Ac05)this.ac05List.get(i)).getAae035());
/*  80 */         ac20dto.setAaz308(((Ac05)this.ac05List.get(i)).getAaz308());
/*  81 */         ac20dto.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  82 */         ac20dto.setAae036(HBUtil.getSysdate());
/*  83 */         list_ac20.add(ac20dto);
/*     */       } else {
/*  85 */         Query query_ac25 = session.createQuery("from Ac25 a where a.aaz157=:aaz157");
/*  86 */         query_ac25.setLong("aaz157", aaz157.longValue());
/*  87 */         List<Ac25> ac25Lst = query_ac25.list();
/*  88 */         Ac25 ac25 = ac25Lst.get(0);
/*  89 */         Ea31 ea31 = new Ea31();
/*  90 */         CopyEventBeanExtends.copy(ac25, ea31);
/*  91 */         ea31.setEac123(Long.valueOf(HBUtil.getSequence("SQ_EAC123")));
/*  92 */         ea31.setAae031(((Ac05)this.ac05List.get(i)).getAae035());
/*  93 */         ea31.setAae002(syscal.getOpym());
/*  94 */         session.save(ea31);
/*  95 */         ac25.setAac031("3");
/*  96 */         ac25.setAae002(syscal.getOpym());
/*  97 */         session.update(ac25);
/*     */       } 
/*     */     } 
/* 100 */     if (list_ac20 != null && !list_ac20.isEmpty()) {
/* 101 */       bs.entrustRelationMaintain(list_ac20, ((Ac20DTO)list_ac20.get(0)).getEac066(), (InsuranceRelationInterFace)new InsuranceRelation());
/*     */     }
/*     */     
/* 104 */     session.flush();
/*     */ 
/*     */     
/*     */     try {
/* 108 */       CallableStatement proc = session.connection().prepareCall(
/* 109 */           "{call SBP_FUNDCOLLECT.p_Personmedaccounthandle(?,?,?,?,?,?)}");
/* 110 */       proc.setLong(1, aaz002.longValue());
/* 111 */       proc.setLong(2, syscal.getOpym().longValue());
/* 112 */       proc.setString(3, "1");
/* 113 */       proc.setString(4, aae011);
/* 114 */       proc.registerOutParameter(5, 4);
/* 115 */       proc.registerOutParameter(6, 12);
/* 116 */       proc.execute();
/* 117 */       int return_ret = proc.getInt(5);
/* 118 */       String return_msg = proc.getString(6);
/* 119 */       proc.close();
/* 120 */       if (return_ret == -1) {
/* 121 */         throw new AppException(return_msg);
/*     */       }
/* 123 */     } catch (Exception e) {
/* 124 */       throw new AppException("璋冪敤鍖讳繚涓笎棰勫垝娓呴€€瀛樺偍杩囩▼寮傚父", e);
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 133 */     int h = 0;
/* 134 */     for (int j = 0; j < list_ac20.size(); j++) {
/* 135 */       if (((Ac20DTO)list_ac20.get(j)).getAae140().substring(0, 1).equals("2")) {
/* 136 */         h = 1;
/*     */         break;
/*     */       } 
/*     */     } 
/* 140 */     if (h == 1) {
/* 141 */       List<Long> aac001Lst = new ArrayList<Long>();
/* 142 */       for (int k = 0; k < list_ac20.size(); k++) {
/* 143 */         if (aac001Lst == null || aac001Lst.isEmpty()) {
/* 144 */           String akc021; Long aac001 = ((Ac20DTO)list_ac20.get(k)).getAac001();
/* 145 */           ShuXingAlterBS sxAlter = new ShuXingAlterBS();
/* 146 */           PeopertyDTO dto_old = sxAlter.getPeopertyDTO(aac001);
/* 147 */           Date aae035 = DateUtil.compactStringToDate(String.valueOf(syscal.getOpym() + "01"));
/*     */           
/*     */           try {
/* 150 */             akc021 = MedicalCommonBS.getChangeQualification(String.valueOf(aac001), "2", dto_old.getEac076(), dto_old.getEac078(), dto_old.getEac077(), "0", aae035, SysUtil.getCacheCurrentUser().getUser().getUsername(), Long.valueOf(0L));
/* 151 */           } catch (Exception e) {
/* 152 */             throw new AppException("鑾峰彇鍖荤枟绫诲埆鍑洪敊", e);
/*     */           } 
/* 154 */           if (akc021 != null) {
/* 155 */             if (dto_old.getAkc021() != null && !dto_old.getAkc021().equals("akc021")) {
/* 156 */               Query query_ac10 = session.createQuery("from Ac10 a where a.aac001=:aac001 and a.aac155='AKC021'");
/* 157 */               query_ac10.setLong("aac001", aac001.longValue());
/* 158 */               Ac10 ac10 = query_ac10.list().get(0);
/* 159 */               ac10.setAac156(akc021);
/* 160 */               session.update(ac10);
/* 161 */             } else if (dto_old.getAkc021() == null) {
/* 162 */               Ac10 ac10 = new Ac10();
/* 163 */               ac10.setAac155("AKC021");
/* 164 */               ac10.setAac156(akc021);
/* 165 */               ac10.setAac001(aac001);
/* 166 */               ac10.setAaz305(Long.valueOf(HBUtil.getSequence("SQ_AAZ305")));
/* 167 */               session.save(ac10);
/*     */             } 
/*     */           }
/* 170 */           aac001Lst.add(aac001);
/*     */         } else {
/* 172 */           int s = 0;
/* 173 */           Long aac001 = ((Ac20DTO)list_ac20.get(k)).getAac001();
/* 174 */           for (int m = 0; m < aac001Lst.size(); m++) {
/* 175 */             if (((Long)aac001Lst.get(m)).longValue() == aac001.longValue()) {
/* 176 */               s = 1;
/*     */               break;
/*     */             } 
/*     */           } 
/* 180 */           if (s == 0) {
/* 181 */             String akc021; ShuXingAlterBS sxAlter = new ShuXingAlterBS();
/* 182 */             PeopertyDTO dto_old = sxAlter.getPeopertyDTO(aac001);
/* 183 */             Date aae035 = DateUtil.compactStringToDate(String.valueOf(syscal.getOpym() + "01"));
/*     */             
/*     */             try {
/* 186 */               akc021 = MedicalCommonBS.getChangeQualification(String.valueOf(aac001), "2", dto_old.getEac076(), dto_old.getEac078(), dto_old.getEac077(), "0", aae035, SysUtil.getCacheCurrentUser().getUser().getUsername(), Long.valueOf(0L));
/* 187 */             } catch (Exception e) {
/* 188 */               throw new AppException("鑾峰彇鍖荤枟绫诲埆鍑洪敊", e);
/*     */             } 
/* 190 */             if (akc021 != null) {
/* 191 */               if (dto_old.getAkc021() != null && !dto_old.getAkc021().equals("akc021")) {
/* 192 */                 Query query_ac10 = session.createQuery("from Ac10 a where a.aac001=:aac001 and a.aac155='AKC021'");
/* 193 */                 query_ac10.setLong("aac001", aac001.longValue());
/* 194 */                 Ac10 ac10 = query_ac10.list().get(0);
/* 195 */                 ac10.setAac156(akc021);
/* 196 */                 session.update(ac10);
/* 197 */               } else if (dto_old.getAkc021() == null) {
/* 198 */                 Ac10 ac10 = new Ac10();
/* 199 */                 ac10.setAac155("AKC021");
/* 200 */                 ac10.setAac156(akc021);
/* 201 */                 ac10.setAac001(aac001);
/* 202 */                 ac10.setAaz305(Long.valueOf(HBUtil.getSequence("SQ_AAZ305")));
/* 203 */                 session.save(ac10);
/*     */               } 
/*     */             }
/* 206 */             aac001Lst.add(aac001);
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
/*     */   public void audit(Long aaz002, List<Ac02DTO> listac02, List<Ac20DTO> listac20) throws AppException {
/* 219 */     HBSession sess = HBUtil.getHBSession();
/* 220 */     String aae011 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 221 */     SysCal syscal = new SysCal();
/* 222 */     List<Ac20DTO> list = new ArrayList<Ac20DTO>();
/* 223 */     List<Ac20DTO> listac20new = new ArrayList<Ac20DTO>();
/* 224 */     List<Ac20DTO> list_ac20 = new ArrayList<Ac20DTO>();
/* 225 */     ArchivesPublicBS bs = new ArchivesPublicBS();
/* 226 */     ShuXingAlterBS ppbs = new ShuXingAlterBS();
/*     */     
/* 228 */     YearCal year = new YearCal();
/* 229 */     for (int i = 0; i < this.ac05List.size(); i++) {
/* 230 */       Long aaz157 = ((Ac05)this.ac05List.get(i)).getAaz157();
/* 231 */       Long aaz308 = ((Ac05)this.ac05List.get(i)).getAaz308();
/* 232 */       Query query_ac20 = sess.createQuery("from Ac20 a where a.aaz157=:aaz157");
/* 233 */       query_ac20.setLong("aaz157", aaz157.longValue());
/* 234 */       List<Ac20> ac20Lst = query_ac20.list();
/* 235 */       if (ac20Lst != null && !ac20Lst.isEmpty() && !((Ac20)ac20Lst.get(0)).getAae140().equals("22") && !((Ac20)ac20Lst.get(0)).getAae140().equals("23")) {
/* 236 */         Ac20 ac20 = ac20Lst.get(0);
/* 237 */         Ac20DTO ac20dto = new Ac20DTO();
/* 238 */         Ea31 ea31 = new Ea31();
/*     */         
/* 240 */         CopyEventBeanExtends.copy(ac20, ea31);
/*     */         
/* 242 */         ea31.setEac123(Long.valueOf(HBUtil.getSequence("SQ_EAC123")));
/* 243 */         ea31.setAae031(((Ac05)this.ac05List.get(i)).getAae035());
/* 244 */         ea31.setAae002(syscal.getOpym());
/* 245 */         ea31.setAaz308(aaz308);
/* 246 */         ea31.setAac031("3");
/* 247 */         sess.save(ea31);
/* 248 */         String aaz289new = null;
/* 249 */         String ezd001new = null;
/* 250 */         String aab033new = null;
/* 251 */         Double aic020new = Double.valueOf(0.0D);
/* 252 */         for (int k = 0; k < this.ac24List.size(); k++) {
/* 253 */           if (((Ac24)this.ac24List.get(k)).getAaz308().equals(aaz308) && ((Ac24)this.ac24List.get(k)).getAae122().equalsIgnoreCase("AAZ289")) {
/* 254 */             aaz289new = ((Ac24)this.ac24List.get(k)).getAae124();
/*     */           }
/* 256 */           if (((Ac24)this.ac24List.get(k)).getAaz308().equals(aaz308) && ((Ac24)this.ac24List.get(k)).getAae122().equalsIgnoreCase("EZD001")) {
/* 257 */             ezd001new = ((Ac24)this.ac24List.get(k)).getAae124();
/*     */           }
/* 259 */           if (((Ac24)this.ac24List.get(k)).getAaz308().equals(aaz308) && ((Ac24)this.ac24List.get(k)).getAae122().equalsIgnoreCase("AAB033")) {
/* 260 */             aab033new = ((Ac24)this.ac24List.get(k)).getAae124();
/*     */           }
/* 262 */           if (((Ac24)this.ac24List.get(k)).getAaz308().equals(aaz308) && ((Ac24)this.ac24List.get(k)).getAae122().equalsIgnoreCase("AIC020")) {
/* 263 */             aic020new = Double.valueOf(((Ac24)this.ac24List.get(k)).getAae124());
/*     */           }
/*     */         } 
/* 266 */         if (ezd001new != null)
/* 267 */           ac20.setEzd001(ezd001new); 
/* 268 */         if (aab033new != null)
/* 269 */           ac20.setAab033(aab033new); 
/* 270 */         if (!aic020new.toString().equals(Double.valueOf(0.0D).toString()))
/* 271 */           ac20.setAic020(aic020new); 
/* 272 */         ac20.setAaz289(Long.valueOf(aaz289new));
/* 273 */         for (int m = 0; m < listac20.size(); m++) {
/* 274 */           if (((Ac20DTO)listac20.get(m)).getAae140().equals(ac20.getAae140())) {
/* 275 */             ac20.setAaz308(((Ac20DTO)listac20.get(m)).getAaz308());
/*     */             break;
/*     */           } 
/*     */         } 
/* 279 */         ac20.setAae030(((Ac05)this.ac05List.get(i)).getAae035());
/* 280 */         ac20.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 281 */         ac20.setAae036(HBUtil.getSysdate());
/* 282 */         ac20.setEaz132("1");
/* 283 */         ac20.setAae002(syscal.getOpym());
/* 284 */         sess.update(ac20);
/*     */         
/* 286 */         if (ac20.getAae140().equalsIgnoreCase("20")) {
/* 287 */           Long aae001 = year.getYear("20", (new SysCal()).getOpym());
/* 288 */           MedicalAccountBS.initMeAccuInfo(aae001, ac20.getAac001(), ac20.getAaz159(), ac20.getEzd001());
/*     */         } 
/*     */         
/* 291 */         CopyEventBeanExtends.copy(ac20, ac20dto);
/* 292 */         list.add(ac20dto);
/*     */ 
/*     */ 
/*     */         
/* 296 */         if (ac20dto.getAae140().equals("20")) {
/* 297 */           String flag = ppbs.medicalInsuranceInterrupt(ac20dto.getAac001(), "20");
/* 298 */           if (!flag.equalsIgnoreCase("false")) {
/* 299 */             Ac23 ac23 = new Ac23();
/* 300 */             ac23.setAaz308(Long.valueOf(HBUtil.getSequence("SQ_AAZ308")));
/* 301 */             ac23.setAaz002(aaz002);
/* 302 */             ac23.setAac001(ac20dto.getAac001());
/* 303 */             ac23.setEac159(Long.valueOf(flag));
/* 304 */             ac23.setEad164("0");
/* 305 */             ac23.setAae030(syscal.getOpym());
/* 306 */             sess.save(ac23);
/*     */           } 
/*     */         } 
/*     */       } else {
/*     */         
/* 311 */         Ac20 ac20 = ac20Lst.get(0);
/* 312 */         Ac20DTO ac20dto = new Ac20DTO();
/* 313 */         CopyEventBeanExtends.copy(ac20, ac20dto);
/* 314 */         ac20dto.setAac031("3");
/* 315 */         ac20dto.setAae031(((Ac05)this.ac05List.get(i)).getAae035());
/* 316 */         ac20dto.setAaz308(aaz308);
/* 317 */         ac20dto.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 318 */         ac20dto.setAae036(HBUtil.getSysdate());
/* 319 */         list_ac20.add(ac20dto);
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 326 */     sess.flush();
/*     */     
/* 328 */     if (listac20 != null && !listac20.isEmpty()) {
/* 329 */       if (listac02 != null && !listac02.isEmpty()) {
/* 330 */         bs.insuredRelationMaintain(listac02, ((Ac20DTO)listac20.get(0)).getEac066(), (InsuranceRelationInterFace)new InsuranceRelation());
/*     */       }
/*     */       
/* 333 */       for (int k = 0; k < listac20.size(); k++) {
/* 334 */         if (((Ac20DTO)listac20.get(k)).getAae140().equals("22") || ((Ac20DTO)listac20.get(k)).getAae140().equals("23")) {
/* 335 */           listac20new.add(listac20.get(k));
/*     */         }
/*     */       } 
/* 338 */       if (listac20new != null && !listac20new.isEmpty()) {
/* 339 */         bs.entrustRelationMaintain(listac20new, ((Ac20DTO)listac20new.get(0)).getEac066(), (InsuranceRelationInterFace)new InsuranceRelation());
/*     */       }
/*     */     } 
/* 342 */     sess.flush();
/*     */ 
/*     */     
/* 345 */     int h = 0;
/* 346 */     for (int j = 0; j < list.size(); j++) {
/* 347 */       if (((Ac20DTO)list.get(j)).getAae140().equals("20")) {
/* 348 */         h = 1;
/*     */         break;
/*     */       } 
/*     */     } 
/* 352 */     if (h == 1) {
/* 353 */       List<Long> aac001Lst = new ArrayList<Long>();
/* 354 */       for (int k = 0; k < list.size(); k++) {
/* 355 */         if (aac001Lst == null || aac001Lst.isEmpty()) {
/* 356 */           String akc021; Long aac001 = ((Ac20DTO)list.get(k)).getAac001();
/* 357 */           ShuXingAlterBS sxAlter = new ShuXingAlterBS();
/* 358 */           PeopertyDTO dto_old = sxAlter.getPeopertyDTO(aac001);
/* 359 */           Date aae035 = DateUtil.compactStringToDate(String.valueOf(syscal.getOpym() + "01"));
/*     */           
/*     */           try {
/* 362 */             akc021 = MedicalCommonBS.getChangeQualification(String.valueOf(aac001), "5", dto_old.getEac076(), dto_old.getEac078(), dto_old.getEac077(), "0", aae035, SysUtil.getCacheCurrentUser().getUser().getUsername(), Long.valueOf(0L));
/* 363 */           } catch (Exception e) {
/* 364 */             throw new AppException("鑾峰彇鍖荤枟绫诲埆鍑洪敊", e);
/*     */           } 
/* 366 */           if (akc021 != null) {
/* 367 */             if (dto_old.getAkc021() != null && !dto_old.getAkc021().equals("akc021")) {
/* 368 */               Query query_ac10 = sess.createQuery("from Ac10 a where a.aac001=:aac001 and a.aac155='AKC021'");
/* 369 */               query_ac10.setLong("aac001", aac001.longValue());
/* 370 */               Ac10 ac10 = query_ac10.list().get(0);
/* 371 */               ac10.setAac156(akc021);
/* 372 */               sess.update(ac10);
/* 373 */             } else if (dto_old.getAkc021() == null) {
/* 374 */               Ac10 ac10 = new Ac10();
/* 375 */               ac10.setAac155("AKC021");
/* 376 */               ac10.setAac156(akc021);
/* 377 */               ac10.setAac001(aac001);
/* 378 */               ac10.setAaz305(Long.valueOf(HBUtil.getSequence("SQ_AAZ305")));
/* 379 */               sess.save(ac10);
/*     */             } 
/*     */           }
/* 382 */           aac001Lst.add(aac001);
/*     */         } else {
/* 384 */           int s = 0;
/* 385 */           Long aac001 = ((Ac20DTO)list.get(k)).getAac001();
/* 386 */           for (int m = 0; m < aac001Lst.size(); m++) {
/* 387 */             if (((Long)aac001Lst.get(m)).longValue() == aac001.longValue()) {
/* 388 */               s = 1;
/*     */               break;
/*     */             } 
/*     */           } 
/* 392 */           if (s == 0) {
/* 393 */             String akc021; ShuXingAlterBS sxAlter = new ShuXingAlterBS();
/* 394 */             PeopertyDTO dto_old = sxAlter.getPeopertyDTO(aac001);
/* 395 */             Date aae035 = DateUtil.compactStringToDate(String.valueOf(syscal.getOpym() + "01"));
/*     */             
/*     */             try {
/* 398 */               akc021 = MedicalCommonBS.getChangeQualification(String.valueOf(aac001), "5", dto_old.getEac076(), dto_old.getEac078(), dto_old.getEac077(), "0", aae035, SysUtil.getCacheCurrentUser().getUser().getUsername(), Long.valueOf(0L));
/* 399 */             } catch (Exception e) {
/* 400 */               throw new AppException("鑾峰彇鍖荤枟绫诲埆鍑洪敊", e);
/*     */             } 
/* 402 */             if (akc021 != null) {
/* 403 */               if (dto_old.getAkc021() != null && !dto_old.getAkc021().equals("akc021")) {
/* 404 */                 Query query_ac10 = sess.createQuery("from Ac10 a where a.aac001=:aac001 and a.aac155='AKC021'");
/* 405 */                 query_ac10.setLong("aac001", aac001.longValue());
/* 406 */                 Ac10 ac10 = query_ac10.list().get(0);
/* 407 */                 ac10.setAac156(akc021);
/* 408 */                 sess.update(ac10);
/* 409 */               } else if (dto_old.getAkc021() == null) {
/* 410 */                 Ac10 ac10 = new Ac10();
/* 411 */                 ac10.setAac155("AKC021");
/* 412 */                 ac10.setAac156(akc021);
/* 413 */                 ac10.setAac001(aac001);
/* 414 */                 ac10.setAaz305(Long.valueOf(HBUtil.getSequence("SQ_AAZ305")));
/* 415 */                 sess.save(ac10);
/*     */               } 
/*     */             }
/* 418 */             aac001Lst.add(aac001);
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
/*     */   public void load(Long aaz308) throws AppException {
/* 433 */     Query query_ac05 = HBUtil.getHBSession().createQuery(
/* 434 */         "from Ac05 a where a.aaz308=:aaz308");
/* 435 */     query_ac05.setLong("aaz308", aaz308.longValue());
/* 436 */     List<Ac05> ac05Lst = query_ac05.list();
/* 437 */     if (ac05Lst != null && !ac05Lst.isEmpty()) {
/* 438 */       this.ac05List.addAll(ac05Lst);
/*     */     }
/*     */     
/* 441 */     Query query_ac24 = HBUtil.getHBSession().createQuery(
/* 442 */         "from Ac24 a where a.aaz308=:aaz308");
/* 443 */     query_ac24.setLong("aaz308", aaz308.longValue());
/* 444 */     List<Ac24> ac24Lst = query_ac24.list();
/* 445 */     if (ac24Lst != null && !ac24Lst.isEmpty()) {
/* 446 */       this.ac24List.addAll(ac24Lst);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(PersonInsrueAlterDTO dto) throws AppException {
/* 456 */     HBSession sess = HBUtil.getHBSession();
/* 457 */     SysCal syscal = new SysCal();
/* 458 */     UnitsPublicBS upbs = new UnitsPublicBS();
/* 459 */     String name = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 460 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 461 */     eventDto.setAaz002(dto.getAaz002());
/* 462 */     eventDto.setAaz309("AC05");
/* 463 */     Long aaz308 = null;
/* 464 */     List<Ac20DTO> list1 = dto.getList1Data();
/* 465 */     List<InsureDTO> list2 = dto.getList2Data();
/* 466 */     for (int i = 0; i < list1.size(); i++) {
/* 467 */       String aae140 = ((Ac20DTO)list1.get(i)).getAae140();
/* 468 */       String ezd001 = ((Ac20DTO)list1.get(i)).getEzd001();
/* 469 */       String aab033 = ((Ac20DTO)list1.get(i)).getAab033();
/* 470 */       Long aae157 = ((Ac20DTO)list1.get(i)).getAaz157();
/* 471 */       Long aaz289 = ((Ac20DTO)list1.get(i)).getAaz289();
/*     */       
/*     */       try {
/* 474 */         aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 475 */       } catch (Exception e) {
/* 476 */         throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */       } 
/* 478 */       Ac05 ac05 = new Ac05();
/* 479 */       ac05.setAaz308(aaz308);
/* 480 */       ac05.setAac050(dto.getAac050());
/* 481 */       ac05.setAaz159(Long.valueOf(((Ac20DTO)list1.get(i)).getAaz159().longValue()));
/* 482 */       ac05.setAaz157(aae157);
/* 483 */       ac05.setAae035(dto.getAae035());
/* 484 */       ac05.setAae160(dto.getAae160());
/* 485 */       ac05.setAae036(HBUtil.getSysdate());
/* 486 */       ac05.setAae011(name);
/* 487 */       sess.save(ac05);
/*     */       
/* 489 */       if (aae140.equals("22") || aae140.equals("23")) {
/* 490 */         Ac24 ac24 = new Ac24();
/* 491 */         ac24.setAaz308(aaz308);
/* 492 */         ac24.setEae001("AC20");
/* 493 */         ac24.setAaz162(Long.valueOf(HBUtil.getSequence("SQ_AAZ162")));
/* 494 */         ac24.setAae122("AAC031");
/* 495 */         ac24.setAae124("3");
/* 496 */         ac24.setAae121("涓汉缂磋垂鐘舵€?);
/* 497 */         sess.save(ac24);
/*     */       } else {
/* 499 */         Long aaz289new = Long.valueOf(0L);
/* 500 */         String ezd001new = null;
/* 501 */         String aab033new = null;
/* 502 */         for (int m = 0; m < list2.size(); m++) {
/* 503 */           if (((InsureDTO)list2.get(m)).getAae140().equals(aae140)) {
/* 504 */             aaz289new = ((InsureDTO)list2.get(m)).getAaz289();
/* 505 */             ezd001new = ((InsureDTO)list2.get(m)).getEzd001();
/* 506 */             aab033new = ((InsureDTO)list2.get(m)).getAab033();
/*     */             break;
/*     */           } 
/*     */         } 
/* 510 */         if (aaz289new.longValue() != 0L && ezd001new != null && aab033new != null) {
/* 511 */           Ac24 ac24 = new Ac24();
/* 512 */           ac24.setAaz308(aaz308);
/* 513 */           ac24.setEae001("AC20");
/* 514 */           ac24.setAaz162(Long.valueOf(HBUtil.getSequence("SQ_AAZ162")));
/* 515 */           ac24.setAae122("AAZ289");
/* 516 */           ac24.setAae123((String)aaz289);
/* 517 */           ac24.setAae124((String)aaz289new);
/* 518 */           ac24.setAae121("寰佺即瑙勫垯鍙傛暟ID");
/* 519 */           sess.save(ac24);
/* 520 */           if (!ezd001new.equalsIgnoreCase(ezd001)) {
/* 521 */             Ac24 ac24_1 = new Ac24();
/* 522 */             ac24_1.setAaz308(aaz308);
/* 523 */             ac24_1.setEae001("AC20");
/* 524 */             ac24_1.setAaz162(Long.valueOf(HBUtil.getSequence("SQ_AAZ162")));
/* 525 */             ac24_1.setAae122("EZD001");
/* 526 */             ac24_1.setAae123(ezd001);
/* 527 */             ac24_1.setAae124(ezd001new);
/* 528 */             ac24_1.setAae121("鐗规畩鏍囧織");
/* 529 */             sess.save(ac24_1);
/*     */           } 
/*     */           
/* 532 */           if (!aab033new.equalsIgnoreCase(aab033)) {
/* 533 */             Ac24 ac24_2 = new Ac24();
/* 534 */             ac24_2.setAaz308(aaz308);
/* 535 */             ac24_2.setEae001("AC20");
/* 536 */             ac24_2.setAaz162(Long.valueOf(HBUtil.getSequence("SQ_AAZ162")));
/* 537 */             ac24_2.setAae122("AAB033");
/* 538 */             ac24_2.setAae123(aab033);
/* 539 */             ac24_2.setAae124(aab033new);
/* 540 */             ac24_2.setAae121("寰佹敹鏂瑰紡");
/* 541 */             sess.save(ac24_2);
/*     */           } 
/*     */           
/* 544 */           if (aaz289new.longValue() == 1002L || aaz289new.longValue() == 1003L || aaz289new.longValue() == 1004L || aaz289new.longValue() == 1006L || aaz289new.longValue() == 1011L) {
/*     */             
/* 546 */             Long aae035 = syscal.getOpym();
/* 547 */             CollectRuleDTO ruledto = upbs.getAic020ByPayBaseControl(aaz289new, aae035);
/* 548 */             Ac24 ac24_1 = new Ac24();
/* 549 */             ac24_1.setAaz308(aaz308);
/* 550 */             ac24_1.setEae001("AC20");
/* 551 */             ac24_1.setAaz162(Long.valueOf(HBUtil.getSequence("SQ_AAZ162")));
/* 552 */             ac24_1.setAae122("AIC020");
/* 553 */             ac24_1.setAae124((String)ruledto.getAae180_lower());
/* 554 */             ac24_1.setAae121("缂磋垂鍩烘暟");
/* 555 */             sess.save(ac24_1);
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 563 */     List<Ac02DTO> list = new ArrayList<Ac02DTO>();
/* 564 */     InsuranceRelationDTO relationdto = new InsuranceRelationDTO();
/* 565 */     InsuranceRelation insurance = new InsuranceRelation();
/* 566 */     String aaa027 = null;
/* 567 */     String eac066 = null;
/* 568 */     String aac013 = null;
/* 569 */     Double aic020 = Double.valueOf(0.0D);
/* 570 */     int flag1 = 0;
/* 571 */     for (int k = 0; k < list1.size(); k++) {
/* 572 */       if (((Ac20DTO)list1.get(k)).getAae140().equals("20")) {
/* 573 */         Long aaz157 = ((Ac20DTO)list1.get(k)).getAaz157();
/* 574 */         Query query_ac20 = sess.createQuery("from Ac20 a where a.aaz157=:aaz157");
/* 575 */         query_ac20.setLong("aaz157", aaz157.longValue());
/* 576 */         List<Ac20> ac20Lst = query_ac20.list();
/* 577 */         if (ac20Lst != null && ac20Lst.isEmpty()) {
/* 578 */           aaa027 = ((Ac20)ac20Lst.get(0)).getAaa027();
/* 579 */           eac066 = ((Ac20)ac20Lst.get(0)).getEac066();
/* 580 */           aac013 = ((Ac20)ac20Lst.get(0)).getAac013();
/* 581 */           aic020 = ((Ac20)ac20Lst.get(0)).getAic020();
/*     */         } 
/*     */       } 
/*     */     } 
/* 585 */     for (int j = 0; j < list2.size(); j++) {
/*     */ 
/*     */       
/* 588 */       Query query_ac02 = sess.createQuery("from Ac02 a where a.aae140=:aae140 and a.aac001=:aac001 and a.aac008='1'");
/* 589 */       query_ac02.setString("aae140", ((InsureDTO)list2.get(j)).getAae140());
/* 590 */       query_ac02.setLong("aac001", dto.getAac001().longValue());
/* 591 */       List<Ac02> ac02Lst = query_ac02.list();
/*     */       
/* 593 */       Ac02DTO ac02dto = new Ac02DTO();
/* 594 */       ac02dto.setAae140(((InsureDTO)list2.get(j)).getAae140());
/* 595 */       ac02dto.setAaa027(aaa027);
/* 596 */       ac02dto.setAac001(dto.getAac001());
/* 597 */       ac02dto.setEac086("1");
/* 598 */       list.add(ac02dto);
/* 599 */       relationdto.setAc02(list);
/*     */       
/* 601 */       Long aaz159 = Long.valueOf(0L);
/* 602 */       if (ac02Lst == null || ac02Lst.isEmpty()) {
/* 603 */         eventDto.setAaz309("AC21");
/* 604 */         Long aaz308_ac21 = null;
/*     */         try {
/* 606 */           aaz308_ac21 = BusinessLogBS.initializeBusEvent(eventDto);
/* 607 */         } catch (Exception e) {
/* 608 */           throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */         } 
/* 610 */         Ac21 ac21 = new Ac21();
/* 611 */         ac21.setAaa027(aaa027);
/* 612 */         ac21.setAac001(dto.getAac001());
/* 613 */         ac21.setAae140(((InsureDTO)list2.get(j)).getAae140());
/* 614 */         ac21.setAac050(dto.getAac050());
/* 615 */         ac21.setAae030(Long.valueOf(dto.getAae035().longValue()));
/* 616 */         ac21.setAab050(Long.valueOf(dto.getAae035().longValue()));
/* 617 */         ac21.setAac033(Long.valueOf(dto.getAae035().longValue()));
/* 618 */         ac21.setAic001(Long.valueOf(0L));
/* 619 */         ac21.setAac033(Long.valueOf(dto.getAae035().longValue()));
/* 620 */         ac21.setEac086("1");
/* 621 */         ac21.setAae206(Long.valueOf(dto.getAae035().toString().substring(0, 6)));
/* 622 */         aaz159 = Long.valueOf(HBUtil.getSequence("SQ_AAZ159"));
/* 623 */         ac21.setAaz159(aaz159);
/* 624 */         ac21.setAaz308(aaz308_ac21);
/* 625 */         ac21.setAae036(HBUtil.getSysdate());
/* 626 */         ac21.setAae011(name);
/* 627 */         ac21.setEac070(dto.getEac070());
/* 628 */         if (Long.valueOf(dto.getAae035().longValue()).longValue() > DateUtil.sysDateToNum().longValue()) {
/* 629 */           throw new AppException("鍙樺姩鏃堕棿澶т簬缁忓姙鏃堕棿锛?);
/*     */         }
/* 631 */         sess.save(ac21);
/*     */       } else {
/* 633 */         aaz159 = ((Ac02)ac02Lst.get(0)).getAaz159();
/*     */       } 
/*     */ 
/*     */ 
/*     */       
/* 638 */       eventDto.setAaz309("AC22");
/* 639 */       Long aaz308_ac22 = null;
/*     */       try {
/* 641 */         aaz308_ac22 = 
/* 642 */           BusinessLogBS.initializeBusEvent(eventDto);
/* 643 */       } catch (Exception e) {
/* 644 */         throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */       } 
/* 646 */       Ac22 ac22 = new Ac22();
/* 647 */       ac22.setAaa027(aaa027);
/* 648 */       ac22.setAaz001(dto.getAaz001());
/* 649 */       ac22.setAac001(dto.getAac001());
/* 650 */       ac22.setAae140(((InsureDTO)list2.get(j)).getAae140());
/* 651 */       ac22.setEzd001(((InsureDTO)list2.get(j)).getEzd001());
/* 652 */       ac22.setEac066(eac066);
/* 653 */       ac22.setAac050(dto.getAac050());
/* 654 */       ac22.setAac013(aac013);
/* 655 */       ac22.setAaz289(Long.valueOf(((InsureDTO)list2.get(j)).getAaz289().longValue()));
/* 656 */       ac22.setAab033(((InsureDTO)list2.get(j)).getAab033());
/* 657 */       ac22.setAae030(Long.valueOf(dto.getAae035().longValue()));
/* 658 */       if (((InsureDTO)list2.get(j)).getAae140().substring(0, 1).equalsIgnoreCase("2")) {
/*     */         
/* 660 */         CollectRuleDTO ruledto = (new UnitsPublicBS()).getAic020ByPayBaseControl(Long.valueOf(((InsureDTO)list2.get(j)).getAaz289().longValue()), syscal.getOpym());
/* 661 */         if (ruledto != null) {
/* 662 */           ac22.setAic020(ruledto.getAae180_lower());
/*     */         } else {
/* 664 */           ac22.setAic020(Double.valueOf(0.0D));
/*     */         } 
/*     */       } else {
/*     */         
/* 668 */         ac22.setAic020(aic020);
/*     */       } 
/*     */       
/* 671 */       ac22.setAaz308(aaz308_ac22);
/* 672 */       ac22.setAaz159(aaz159);
/* 673 */       ac22.setAaz157(Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/* 674 */       ac22.setAae036(HBUtil.getSysdate());
/* 675 */       ac22.setAae011(name);
/* 676 */       sess.save(ac22);
/* 677 */       flag1 = 1;
/*     */     } 
/*     */     
/* 680 */     if (flag1 == 1) {
/* 681 */       insurance.Relation(relationdto, eac066);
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
/*     */   public List<CheckAae140DTO> checkgetdDiscontinueThreeMonths(Long aac001, String aae140) throws AppException {
/* 695 */     HBSession session = HBUtil.getHBSession();
/* 696 */     Query query = session.createQuery("Select a.aae003 from Ac43 a where a.aaz001>0 and a.aac001=:aac001 and a.aae140=:aae140 and a.aae017 = '0' and a.eac002 = '0'  order by a.aae003");
/* 697 */     query.setLong("aac001", aac001.longValue());
/* 698 */     query.setString("aae140", aae140);
/* 699 */     List<Long> list = query.list();
/* 700 */     if (list == null || list.isEmpty())
/* 701 */       return null; 
/* 702 */     List<CheckAae140DTO> list_months = null;
/*     */ 
/*     */     
/* 705 */     int end_month = (new SysCal()).getOpym().intValue();
/* 706 */     while (list != null && !list.isEmpty()) {
/* 707 */       int next_month, begin_month = ((Long)list.get(0)).intValue();
/* 708 */       if (list.size() > 1) {
/* 709 */         next_month = ((Long)list.get(1)).intValue();
/*     */       } else {
/* 711 */         next_month = end_month;
/* 712 */       }  int between = DateUtil.monthsBetween(begin_month, next_month);
/* 713 */       if (between > 4) {
/* 714 */         for (int i = DateUtil.addMonths(begin_month, 4); i < next_month; i = DateUtil.addMonths(i, 1)) {
/* 715 */           if (list_months == null)
/* 716 */             list_months = new ArrayList<CheckAae140DTO>(); 
/* 717 */           CheckAae140DTO dto = new CheckAae140DTO();
/* 718 */           dto.setAae003(Long.valueOf(i));
/* 719 */           dto.setAae140(aae140);
/* 720 */           list_months.add(dto);
/*     */         } 
/*     */       }
/* 723 */       list.remove(0);
/*     */     } 
/* 725 */     return list_months;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean ybcheckInsure(Long aac001) throws AppException {
/* 734 */     HBSession sess = HBUtil.getHBSession();
/* 735 */     SysCal syscal = new SysCal();
/* 736 */     Query query = sess.createQuery("Select a.aae003 from Ac43 a where a.aaz001>0 and a.aac001=:aac001 and a.aae140='20' and a.aae017 = '0' and a.eac002 = '0' order by a.aae003");
/* 737 */     query.setLong("aac001", aac001.longValue());
/* 738 */     List<Long> list = query.list();
/* 739 */     if (list == null || list.isEmpty()) {
/* 740 */       return false;
/*     */     }
/* 742 */     List<CheckAae140DTO> list2 = checkgetdDiscontinueThreeMonths(aac001, "20");
/* 743 */     if (list2 != null && !list2.isEmpty()) {
/* 744 */       return true;
/*     */     }
/* 746 */     Query query_1 = sess.createQuery("Select a.aae003 from Ac43 a where a.aaz001>0 and a.aac001=:aac001 and a.aae140='20' and a.aae017 = '0' and a.eac002 = '0'  order by a.aae003");
/* 747 */     query_1.setLong("aac001", aac001.longValue());
/* 748 */     List<Long> list1 = query_1.list();
/* 749 */     if (list1 != null && !list1.isEmpty()) {
/* 750 */       int aae003 = ((Long)list1.get(list1.size() - 1)).intValue();
/* 751 */       int between = DateUtil.monthsBetween(aae003, syscal.getOpym().intValue());
/* 752 */       if (between > 3) {
/* 753 */         return true;
/*     */       }
/* 755 */       return false;
/*     */     } 
/*     */     
/* 758 */     return false;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\archivesbuild\bs\PersonInsueAlterEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
