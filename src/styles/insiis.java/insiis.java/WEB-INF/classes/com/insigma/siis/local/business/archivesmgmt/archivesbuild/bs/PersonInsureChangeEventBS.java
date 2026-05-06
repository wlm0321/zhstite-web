/*     */ package WEB.com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs;
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.Ac01DataDTO;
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
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.bs.YearCal;
/*     */ import com.insigma.siis.local.business.common.entity.Ea31;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.Ac43DTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.bs.MedicalAccountBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.bs.MedicalCommonBS;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac02DTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac20DTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.personinsurechange.PersonInsureChangeDTO;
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
/*     */ public class PersonInsureChangeEventBS extends BSSupport {
/*     */   public PersonInsureChangeEventBS() {
/*  52 */     if (this.ac05List == null)
/*  53 */       this.ac05List = new ArrayList<Ac05>(); 
/*  54 */     if (this.ac24List == null) {
/*  55 */       this.ac24List = new ArrayList<Ac24>();
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private List<Ac05> ac05List;
/*     */   
/*     */   private List<Ac24> ac24List;
/*     */ 
/*     */   
/*     */   public List<Ac20DTO> findAlterInsure(Long aac001, Long aaz001) throws AppException {
/*  67 */     Query query = 
/*  68 */       HBUtil.getHBSession()
/*  69 */       .createQuery(
/*  70 */         "Select a from Ac20 a where   a.aaz001=:aaz001 and a.aac031 in ('1','2') and  a.aac001=:aac001 ");
/*  71 */     query.setLong("aac001", aac001.longValue());
/*  72 */     query.setLong("aaz001", aaz001.longValue());
/*  73 */     List<Ac20DTO> ac20Lst = query.list();
/*  74 */     if (ac20Lst == null || ac20Lst.isEmpty()) {
/*  75 */       return null;
/*     */     }
/*  77 */     return ac20Lst;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String medicalInsuranceInterrupt(Long aac001, String aae140) throws AppException {
/*  84 */     StringBuffer sql = new StringBuffer();
/*  85 */     sql.append("select a.* from Ac43 a where  a.aaz001>0 and a.aac001=" + aac001 + " and a.aae140='" + aae140 + "' and a.aae017 = '0' and a.eac002 = '0' and a.aaa115 not in ('009','029','039') order by a.aae003");
/*  86 */     HBSession sess = HBUtil.getHBSession();
/*  87 */     CommonQueryBS query = new CommonQueryBS();
/*  88 */     query.setConnection(sess.connection());
/*  89 */     query.setQuerySQL(sql.toString());
/*  90 */     Vector<?> vector = query.query();
/*  91 */     Iterator<?> iterator = vector.iterator();
/*  92 */     List<Ac43DTO> list = new ArrayList<Ac43DTO>();
/*  93 */     if (iterator.hasNext()) {
/*  94 */       while (iterator.hasNext()) {
/*  95 */         HashMap tmp = (HashMap)iterator.next();
/*  96 */         Ac43DTO dto = new Ac43DTO();
/*  97 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/*  98 */         list.add(dto);
/*     */       } 
/*     */       
/* 101 */       Long end_month = Long.valueOf(String.valueOf((new SysCal()).getOpym().toString()) + "01");
/* 102 */       Long begin_month = Long.valueOf(String.valueOf(((Ac43DTO)list.get(list.size() - 1)).getAae003().toString()) + "01");
/* 103 */       int between = DateUtil.monthsBetween_D(end_month, begin_month);
/* 104 */       if (between > 4) {
/* 105 */         return (new StringBuilder(String.valueOf(between - 1))).toString();
/*     */       }
/* 107 */       return "false";
/*     */     } 
/*     */ 
/*     */     
/* 111 */     return "false";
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
/* 122 */     Query query_ac05 = HBUtil.getHBSession().createQuery(
/* 123 */         "from Ac05 a where a.aaz308=:aaz308");
/* 124 */     query_ac05.setLong("aaz308", aaz308.longValue());
/* 125 */     List<Ac05> ac05Lst = query_ac05.list();
/* 126 */     if (ac05Lst != null && !ac05Lst.isEmpty()) {
/* 127 */       this.ac05List.addAll(ac05Lst);
/*     */     }
/*     */     
/* 130 */     Query query_ac24 = HBUtil.getHBSession().createQuery(
/* 131 */         "from Ac24 a where a.aaz308=:aaz308");
/* 132 */     query_ac24.setLong("aaz308", aaz308.longValue());
/* 133 */     List<Ac24> ac24Lst = query_ac24.list();
/* 134 */     if (ac24Lst != null && !ac24Lst.isEmpty()) {
/* 135 */       this.ac24List.addAll(ac24Lst);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 145 */     HBSession session = HBUtil.getHBSession();
/* 146 */     String aae011 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 147 */     SysCal syscal = new SysCal();
/* 148 */     ArchivesPublicBS bs = new ArchivesPublicBS();
/* 149 */     List<Ac20DTO> list_ac20 = new ArrayList<Ac20DTO>();
/* 150 */     for (int i = 0; i < this.ac05List.size(); i++) {
/* 151 */       Long aaz157 = ((Ac05)this.ac05List.get(i)).getAaz157();
/* 152 */       Query query_ac20 = session.createQuery("from Ac20 a where a.aaz157=:aaz157");
/* 153 */       query_ac20.setLong("aaz157", aaz157.longValue());
/* 154 */       List<Ac20> ac20Lst = query_ac20.list();
/* 155 */       if (ac20Lst != null && !ac20Lst.isEmpty()) {
/* 156 */         Ac20 ac20 = ac20Lst.get(0);
/* 157 */         Ac20DTO ac20dto = new Ac20DTO();
/* 158 */         CopyEventBeanExtends.copy(ac20, ac20dto);
/* 159 */         ac20dto.setAac031("3");
/* 160 */         ac20dto.setAae031(((Ac05)this.ac05List.get(i)).getAae035());
/* 161 */         ac20dto.setAaz308(((Ac05)this.ac05List.get(i)).getAaz308());
/* 162 */         ac20dto.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 163 */         ac20dto.setAae036(HBUtil.getSysdate());
/* 164 */         list_ac20.add(ac20dto);
/*     */       } else {
/* 166 */         Query query_ac25 = session.createQuery("from Ac25 a where a.aaz157=:aaz157");
/* 167 */         query_ac25.setLong("aaz157", aaz157.longValue());
/* 168 */         List<Ac25> ac25Lst = query_ac25.list();
/* 169 */         Ac25 ac25 = ac25Lst.get(0);
/* 170 */         Ea31 ea31 = new Ea31();
/* 171 */         CopyEventBeanExtends.copy(ac25, ea31);
/* 172 */         ea31.setEac123(Long.valueOf(HBUtil.getSequence("SQ_EAC123")));
/* 173 */         ea31.setAae031(((Ac05)this.ac05List.get(i)).getAae035());
/* 174 */         ea31.setAae002(syscal.getOpym());
/* 175 */         session.save(ea31);
/* 176 */         ac25.setAac031("3");
/* 177 */         ac25.setAae002(syscal.getOpym());
/* 178 */         session.update(ac25);
/*     */       } 
/*     */     } 
/* 181 */     if (list_ac20 != null && !list_ac20.isEmpty()) {
/* 182 */       bs.entrustRelationMaintain(list_ac20, ((Ac20DTO)list_ac20.get(0)).getEac066(), (InsuranceRelationInterFace)new InsuranceRelation());
/*     */     }
/*     */     
/* 185 */     session.flush();
/*     */     
/*     */     try {
/* 188 */       CallableStatement proc = session.connection().prepareCall(
/* 189 */           "{call SBP_FUNDCOLLECT.p_Personmedaccounthandle(?,?,?,?,?,?)}");
/* 190 */       proc.setLong(1, aaz002.longValue());
/* 191 */       proc.setLong(2, syscal.getOpym().longValue());
/* 192 */       proc.setString(3, "1");
/* 193 */       proc.setString(4, aae011);
/* 194 */       proc.registerOutParameter(5, 4);
/* 195 */       proc.registerOutParameter(6, 12);
/* 196 */       proc.execute();
/* 197 */       int return_ret = proc.getInt(5);
/* 198 */       String return_msg = proc.getString(6);
/* 199 */       proc.close();
/* 200 */       if (return_ret == -1) {
/* 201 */         throw new AppException(return_msg);
/*     */       }
/* 203 */     } catch (Exception e) {
/* 204 */       throw new AppException("璋冪敤鍖讳繚涓笎棰勫垝娓呴€€瀛樺偍杩囩▼寮傚父", e);
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 213 */     int h = 0;
/* 214 */     for (int j = 0; j < list_ac20.size(); j++) {
/* 215 */       if (((Ac20DTO)list_ac20.get(j)).getAae140().substring(0, 1).equals("2")) {
/* 216 */         h = 1;
/*     */         break;
/*     */       } 
/*     */     } 
/* 220 */     if (h == 1) {
/* 221 */       List<Long> aac001Lst = new ArrayList<Long>();
/* 222 */       for (int k = 0; k < list_ac20.size(); k++) {
/* 223 */         if (aac001Lst == null || aac001Lst.isEmpty()) {
/* 224 */           String akc021; Long aac001 = ((Ac20DTO)list_ac20.get(k)).getAac001();
/* 225 */           ShuXingAlterBS sxAlter = new ShuXingAlterBS();
/* 226 */           PeopertyDTO dto_old = sxAlter.getPeopertyDTO(aac001);
/* 227 */           Date aae035 = DateUtil.compactStringToDate(String.valueOf(syscal.getOpym() + "01"));
/*     */           
/*     */           try {
/* 230 */             akc021 = MedicalCommonBS.getChangeQualification(String.valueOf(aac001), "2", dto_old.getEac076(), dto_old.getEac078(), dto_old.getEac077(), "0", aae035, SysUtil.getCacheCurrentUser().getUser().getUsername(), Long.valueOf(0L));
/* 231 */           } catch (Exception e) {
/* 232 */             throw new AppException("鑾峰彇鍖荤枟绫诲埆鍑洪敊", e);
/*     */           } 
/* 234 */           if (akc021 != null) {
/* 235 */             if (dto_old.getAkc021() != null && !dto_old.getAkc021().equals("akc021")) {
/* 236 */               Query query_ac10 = session.createQuery("from Ac10 a where a.aac001=:aac001 and a.aac155='AKC021'");
/* 237 */               query_ac10.setLong("aac001", aac001.longValue());
/* 238 */               Ac10 ac10 = query_ac10.list().get(0);
/* 239 */               ac10.setAac156(akc021);
/* 240 */               session.update(ac10);
/* 241 */             } else if (dto_old.getAkc021() == null) {
/* 242 */               Ac10 ac10 = new Ac10();
/* 243 */               ac10.setAac155("AKC021");
/* 244 */               ac10.setAac156(akc021);
/* 245 */               ac10.setAac001(aac001);
/* 246 */               ac10.setAaz305(Long.valueOf(HBUtil.getSequence("SQ_AAZ305")));
/* 247 */               session.save(ac10);
/*     */             } 
/*     */           }
/* 250 */           aac001Lst.add(aac001);
/*     */         } else {
/* 252 */           int s = 0;
/* 253 */           Long aac001 = ((Ac20DTO)list_ac20.get(k)).getAac001();
/* 254 */           for (int m = 0; m < aac001Lst.size(); m++) {
/* 255 */             if (((Long)aac001Lst.get(m)).longValue() == aac001.longValue()) {
/* 256 */               s = 1;
/*     */               break;
/*     */             } 
/*     */           } 
/* 260 */           if (s == 0) {
/* 261 */             String akc021; ShuXingAlterBS sxAlter = new ShuXingAlterBS();
/* 262 */             PeopertyDTO dto_old = sxAlter.getPeopertyDTO(aac001);
/* 263 */             Date aae035 = DateUtil.compactStringToDate(String.valueOf(syscal.getOpym() + "01"));
/*     */             
/*     */             try {
/* 266 */               akc021 = MedicalCommonBS.getChangeQualification(String.valueOf(aac001), "2", dto_old.getEac076(), dto_old.getEac078(), dto_old.getEac077(), "0", aae035, SysUtil.getCacheCurrentUser().getUser().getUsername(), Long.valueOf(0L));
/* 267 */             } catch (Exception e) {
/* 268 */               throw new AppException("鑾峰彇鍖荤枟绫诲埆鍑洪敊", e);
/*     */             } 
/* 270 */             if (akc021 != null) {
/* 271 */               if (dto_old.getAkc021() != null && !dto_old.getAkc021().equals("akc021")) {
/* 272 */                 Query query_ac10 = session.createQuery("from Ac10 a where a.aac001=:aac001 and a.aac155='AKC021'");
/* 273 */                 query_ac10.setLong("aac001", aac001.longValue());
/* 274 */                 Ac10 ac10 = query_ac10.list().get(0);
/* 275 */                 ac10.setAac156(akc021);
/* 276 */                 session.update(ac10);
/* 277 */               } else if (dto_old.getAkc021() == null) {
/* 278 */                 Ac10 ac10 = new Ac10();
/* 279 */                 ac10.setAac155("AKC021");
/* 280 */                 ac10.setAac156(akc021);
/* 281 */                 ac10.setAac001(aac001);
/* 282 */                 ac10.setAaz305(Long.valueOf(HBUtil.getSequence("SQ_AAZ305")));
/* 283 */                 session.save(ac10);
/*     */               } 
/*     */             }
/* 286 */             aac001Lst.add(aac001);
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
/* 299 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 301 */     SysCal syscal = new SysCal();
/* 302 */     List<Ac20DTO> list = new ArrayList<Ac20DTO>();
/* 303 */     List<Ac20DTO> listac20new = new ArrayList<Ac20DTO>();
/* 304 */     List<Ac20DTO> list_ac20 = new ArrayList<Ac20DTO>();
/* 305 */     ArchivesPublicBS bs = new ArchivesPublicBS();
/* 306 */     ShuXingAlterBS ppbs = new ShuXingAlterBS();
/*     */     
/* 308 */     YearCal year = new YearCal();
/* 309 */     for (int i = 0; i < this.ac05List.size(); i++) {
/* 310 */       Long aaz157 = ((Ac05)this.ac05List.get(i)).getAaz157();
/* 311 */       Long aaz308 = ((Ac05)this.ac05List.get(i)).getAaz308();
/* 312 */       Query query_ac20 = sess.createQuery("from Ac20 a where a.aaz157=:aaz157");
/* 313 */       query_ac20.setLong("aaz157", aaz157.longValue());
/* 314 */       List<Ac20> ac20Lst = query_ac20.list();
/* 315 */       if (ac20Lst != null && !ac20Lst.isEmpty() && !((Ac20)ac20Lst.get(0)).getAae140().equals("22") && !((Ac20)ac20Lst.get(0)).getAae140().equals("23")) {
/* 316 */         Ac20 ac20 = ac20Lst.get(0);
/* 317 */         Ac20DTO ac20dto = new Ac20DTO();
/* 318 */         Ea31 ea31 = new Ea31();
/*     */         
/* 320 */         CopyEventBeanExtends.copy(ac20, ea31);
/*     */         
/* 322 */         ea31.setEac123(Long.valueOf(HBUtil.getSequence("SQ_EAC123")));
/* 323 */         ea31.setAae031(((Ac05)this.ac05List.get(i)).getAae035());
/* 324 */         ea31.setAae002(syscal.getOpym());
/* 325 */         ea31.setAaz308(aaz308);
/* 326 */         ea31.setAac031("3");
/* 327 */         sess.save(ea31);
/* 328 */         String aaz289new = null;
/* 329 */         String ezd001new = null;
/* 330 */         String aab033new = null;
/* 331 */         Double aic020new = Double.valueOf(0.0D);
/* 332 */         for (int k = 0; k < this.ac24List.size(); k++) {
/* 333 */           if (((Ac24)this.ac24List.get(k)).getAaz308().equals(aaz308) && ((Ac24)this.ac24List.get(k)).getAae122().equalsIgnoreCase("AAZ289")) {
/* 334 */             aaz289new = ((Ac24)this.ac24List.get(k)).getAae124();
/*     */           }
/* 336 */           if (((Ac24)this.ac24List.get(k)).getAaz308().equals(aaz308) && ((Ac24)this.ac24List.get(k)).getAae122().equalsIgnoreCase("EZD001")) {
/* 337 */             ezd001new = ((Ac24)this.ac24List.get(k)).getAae124();
/*     */           }
/* 339 */           if (((Ac24)this.ac24List.get(k)).getAaz308().equals(aaz308) && ((Ac24)this.ac24List.get(k)).getAae122().equalsIgnoreCase("AAB033")) {
/* 340 */             aab033new = ((Ac24)this.ac24List.get(k)).getAae124();
/*     */           }
/* 342 */           if (((Ac24)this.ac24List.get(k)).getAaz308().equals(aaz308) && ((Ac24)this.ac24List.get(k)).getAae122().equalsIgnoreCase("AIC020")) {
/* 343 */             aic020new = Double.valueOf(((Ac24)this.ac24List.get(k)).getAae124());
/*     */           }
/*     */         } 
/* 346 */         if (ezd001new != null)
/* 347 */           ac20.setEzd001(ezd001new); 
/* 348 */         if (aab033new != null)
/* 349 */           ac20.setAab033(aab033new); 
/* 350 */         if (!aic020new.toString().equals(Double.valueOf(0.0D).toString()))
/* 351 */           ac20.setAic020(aic020new); 
/* 352 */         ac20.setAaz289(Long.valueOf(aaz289new));
/* 353 */         for (int m = 0; m < listac20.size(); m++) {
/* 354 */           if (((Ac20DTO)listac20.get(m)).getAae140().equals(ac20.getAae140())) {
/* 355 */             ac20.setAaz308(((Ac20DTO)listac20.get(m)).getAaz308());
/*     */             break;
/*     */           } 
/*     */         } 
/* 359 */         ac20.setAae030(((Ac05)this.ac05List.get(i)).getAae035());
/* 360 */         ac20.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 361 */         ac20.setAae036(HBUtil.getSysdate());
/* 362 */         ac20.setEaz132("1");
/* 363 */         ac20.setAae002(syscal.getOpym());
/* 364 */         sess.update(ac20);
/*     */         
/* 366 */         if (ac20.getAae140().equalsIgnoreCase("20")) {
/* 367 */           Long aae001 = year.getYear("20", (new SysCal()).getOpym());
/* 368 */           MedicalAccountBS.initMeAccuInfo(aae001, ac20.getAac001(), ac20.getAaz159(), ac20.getEzd001());
/*     */         } 
/*     */         
/* 371 */         CopyEventBeanExtends.copy(ac20, ac20dto);
/* 372 */         list.add(ac20dto);
/*     */ 
/*     */ 
/*     */         
/* 376 */         if (ac20dto.getAae140().equals("20")) {
/* 377 */           String flag = ppbs.medicalInsuranceInterrupt(ac20dto.getAac001(), "20");
/* 378 */           if (!flag.equalsIgnoreCase("false")) {
/* 379 */             Ac23 ac23 = new Ac23();
/* 380 */             ac23.setAaz308(Long.valueOf(HBUtil.getSequence("SQ_AAZ308")));
/* 381 */             ac23.setAaz002(aaz002);
/* 382 */             ac23.setAac001(ac20dto.getAac001());
/* 383 */             ac23.setEac159(Long.valueOf(flag));
/* 384 */             ac23.setEad164("0");
/* 385 */             ac23.setAae030(syscal.getOpym());
/* 386 */             sess.save(ac23);
/*     */           } 
/*     */         } 
/*     */       } else {
/*     */         
/* 391 */         Ac20 ac20 = ac20Lst.get(0);
/* 392 */         Ac20DTO ac20dto = new Ac20DTO();
/* 393 */         CopyEventBeanExtends.copy(ac20, ac20dto);
/* 394 */         ac20dto.setAac031("3");
/* 395 */         ac20dto.setAae031(((Ac05)this.ac05List.get(i)).getAae035());
/* 396 */         ac20dto.setAaz308(aaz308);
/* 397 */         ac20dto.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 398 */         ac20dto.setAae036(HBUtil.getSysdate());
/* 399 */         list_ac20.add(ac20dto);
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 406 */     sess.flush();
/*     */     
/* 408 */     if (listac20 != null && !listac20.isEmpty()) {
/* 409 */       if (listac02 != null && !listac02.isEmpty()) {
/* 410 */         bs.insuredRelationMaintain(listac02, ((Ac20DTO)listac20.get(0)).getEac066(), (InsuranceRelationInterFace)new InsuranceRelation());
/*     */       }
/*     */       
/* 413 */       for (int k = 0; k < listac20.size(); k++) {
/* 414 */         if (((Ac20DTO)listac20.get(k)).getAae140().equals("22") || ((Ac20DTO)listac20.get(k)).getAae140().equals("23")) {
/* 415 */           listac20new.add(listac20.get(k));
/*     */         }
/*     */       } 
/* 418 */       if (listac20new != null && !listac20new.isEmpty()) {
/* 419 */         bs.entrustRelationMaintain(listac20new, ((Ac20DTO)listac20new.get(0)).getEac066(), (InsuranceRelationInterFace)new InsuranceRelation());
/*     */       }
/*     */     } 
/* 422 */     sess.flush();
/*     */ 
/*     */     
/* 425 */     int h = 0;
/* 426 */     for (int j = 0; j < list.size(); j++) {
/* 427 */       if (((Ac20DTO)list.get(j)).getAae140().equals("20")) {
/* 428 */         h = 1;
/*     */         break;
/*     */       } 
/*     */     } 
/* 432 */     if (h == 1) {
/* 433 */       List<Long> aac001Lst = new ArrayList<Long>();
/* 434 */       for (int k = 0; k < list.size(); k++) {
/* 435 */         if (aac001Lst == null || aac001Lst.isEmpty()) {
/* 436 */           String akc021; Long aac001 = ((Ac20DTO)list.get(k)).getAac001();
/* 437 */           ShuXingAlterBS sxAlter = new ShuXingAlterBS();
/* 438 */           PeopertyDTO dto_old = sxAlter.getPeopertyDTO(aac001);
/* 439 */           Date aae035 = DateUtil.compactStringToDate(String.valueOf(syscal.getOpym() + "01"));
/*     */           
/*     */           try {
/* 442 */             akc021 = MedicalCommonBS.getChangeQualification(String.valueOf(aac001), "5", dto_old.getEac076(), dto_old.getEac078(), dto_old.getEac077(), "0", aae035, SysUtil.getCacheCurrentUser().getUser().getUsername(), Long.valueOf(0L));
/* 443 */           } catch (Exception e) {
/* 444 */             throw new AppException("鑾峰彇鍖荤枟绫诲埆鍑洪敊", e);
/*     */           } 
/* 446 */           if (akc021 != null) {
/* 447 */             if (dto_old.getAkc021() != null && !dto_old.getAkc021().equals("akc021")) {
/* 448 */               Query query_ac10 = sess.createQuery("from Ac10 a where a.aac001=:aac001 and a.aac155='AKC021'");
/* 449 */               query_ac10.setLong("aac001", aac001.longValue());
/* 450 */               Ac10 ac10 = query_ac10.list().get(0);
/* 451 */               ac10.setAac156(akc021);
/* 452 */               sess.update(ac10);
/* 453 */             } else if (dto_old.getAkc021() == null) {
/* 454 */               Ac10 ac10 = new Ac10();
/* 455 */               ac10.setAac155("AKC021");
/* 456 */               ac10.setAac156(akc021);
/* 457 */               ac10.setAac001(aac001);
/* 458 */               ac10.setAaz305(Long.valueOf(HBUtil.getSequence("SQ_AAZ305")));
/* 459 */               sess.save(ac10);
/*     */             } 
/*     */           }
/* 462 */           aac001Lst.add(aac001);
/*     */         } else {
/* 464 */           int s = 0;
/* 465 */           Long aac001 = ((Ac20DTO)list.get(k)).getAac001();
/* 466 */           for (int m = 0; m < aac001Lst.size(); m++) {
/* 467 */             if (((Long)aac001Lst.get(m)).longValue() == aac001.longValue()) {
/* 468 */               s = 1;
/*     */               break;
/*     */             } 
/*     */           } 
/* 472 */           if (s == 0) {
/* 473 */             String akc021; ShuXingAlterBS sxAlter = new ShuXingAlterBS();
/* 474 */             PeopertyDTO dto_old = sxAlter.getPeopertyDTO(aac001);
/* 475 */             Date aae035 = DateUtil.compactStringToDate(String.valueOf(syscal.getOpym() + "01"));
/*     */             
/*     */             try {
/* 478 */               akc021 = MedicalCommonBS.getChangeQualification(String.valueOf(aac001), "5", dto_old.getEac076(), dto_old.getEac078(), dto_old.getEac077(), "0", aae035, SysUtil.getCacheCurrentUser().getUser().getUsername(), Long.valueOf(0L));
/* 479 */             } catch (Exception e) {
/* 480 */               throw new AppException("鑾峰彇鍖荤枟绫诲埆鍑洪敊", e);
/*     */             } 
/* 482 */             if (akc021 != null) {
/* 483 */               if (dto_old.getAkc021() != null && !dto_old.getAkc021().equals("akc021")) {
/* 484 */                 Query query_ac10 = sess.createQuery("from Ac10 a where a.aac001=:aac001 and a.aac155='AKC021'");
/* 485 */                 query_ac10.setLong("aac001", aac001.longValue());
/* 486 */                 Ac10 ac10 = query_ac10.list().get(0);
/* 487 */                 ac10.setAac156(akc021);
/* 488 */                 sess.update(ac10);
/* 489 */               } else if (dto_old.getAkc021() == null) {
/* 490 */                 Ac10 ac10 = new Ac10();
/* 491 */                 ac10.setAac155("AKC021");
/* 492 */                 ac10.setAac156(akc021);
/* 493 */                 ac10.setAac001(aac001);
/* 494 */                 ac10.setAaz305(Long.valueOf(HBUtil.getSequence("SQ_AAZ305")));
/* 495 */                 sess.save(ac10);
/*     */               } 
/*     */             }
/* 498 */             aac001Lst.add(aac001);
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
/*     */   public void save(PersonInsureChangeDTO dto) throws AppException {
/* 512 */     HBSession sess = HBUtil.getHBSession();
/* 513 */     UnitsPublicBS upbs = new UnitsPublicBS();
/* 514 */     String name = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 515 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 516 */     SysCal syscal = new SysCal();
/* 517 */     eventDto.setAaz002(dto.getAaz002());
/* 518 */     List<Ac01DataDTO> ac01List = dto.getAc01List();
/* 519 */     List<InsureDTO> ab02List = dto.getAb02List();
/* 520 */     List<InsureDTO> ab03List = dto.getAb03List();
/* 521 */     for (int i = 0; i < ac01List.size(); i++) {
/* 522 */       Long aac001 = ((Ac01DataDTO)ac01List.get(i)).getAac001();
/* 523 */       eventDto.setAaz309("AC05");
/* 524 */       Long aaz308 = null;
/* 525 */       for (int j = 0; j < ab02List.size(); j++) {
/* 526 */         String aae140 = ((InsureDTO)ab02List.get(j)).getAae140();
/* 527 */         String ezd001 = ((InsureDTO)ab02List.get(j)).getEzd001();
/* 528 */         String aab033 = ((InsureDTO)ab02List.get(j)).getAab033();
/* 529 */         Long aaz289 = ((InsureDTO)ab02List.get(j)).getAaz289();
/* 530 */         Query query_ac20 = sess.createQuery("from Ac20 a where a.aac001=:aac001 and a.aae140=:aae140 and  a.aaz289=:aaz289");
/* 531 */         query_ac20.setLong("aac001", aac001.longValue());
/* 532 */         query_ac20.setLong("aaz289", aaz289.longValue());
/* 533 */         query_ac20.setString("aae140", aae140);
/* 534 */         List<Ac20> ac20Lst = query_ac20.list();
/* 535 */         if (ac20Lst != null && !ac20Lst.isEmpty()) {
/*     */           try {
/* 537 */             aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 538 */           } catch (Exception e) {
/* 539 */             throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */           } 
/* 541 */           Ac05 ac05 = new Ac05();
/* 542 */           ac05.setAaz308(aaz308);
/* 543 */           ac05.setAac050(dto.getAac050());
/* 544 */           ac05.setAaz159(Long.valueOf(((Ac20)ac20Lst.get(0)).getAaz159().longValue()));
/* 545 */           ac05.setAaz157(Long.valueOf(((Ac20)ac20Lst.get(0)).getAaz157().longValue()));
/* 546 */           ac05.setAae035(dto.getAae035());
/* 547 */           ac05.setAae160(dto.getAae160());
/* 548 */           ac05.setAae036(HBUtil.getSysdate());
/* 549 */           ac05.setAae011(name);
/* 550 */           sess.save(ac05);
/*     */           
/* 552 */           if (aae140.equals("22") && aae140.equals("23")) {
/* 553 */             Ac24 ac24 = new Ac24();
/* 554 */             ac24.setAaz308(aaz308);
/* 555 */             ac24.setEae001("AC20");
/* 556 */             ac24.setAaz162(Long.valueOf(HBUtil.getSequence("SQ_AAZ162")));
/* 557 */             ac24.setAae122("AAC031");
/* 558 */             ac24.setAae124("3");
/* 559 */             ac24.setAae121("涓汉缂磋垂鐘舵€?);
/* 560 */             sess.save(ac24);
/*     */           } else {
/* 562 */             Long aaz289new = Long.valueOf(0L);
/* 563 */             String ezd001new = null;
/* 564 */             String aab033new = null;
/* 565 */             for (int n = 0; n < ab03List.size(); n++) {
/* 566 */               if (((InsureDTO)ab03List.get(n)).getAae140().equals(aae140)) {
/* 567 */                 aaz289new = ((InsureDTO)ab03List.get(n)).getAaz289();
/* 568 */                 ezd001new = ((InsureDTO)ab03List.get(n)).getEzd001();
/* 569 */                 aab033new = ((InsureDTO)ab03List.get(n)).getAab033();
/*     */                 break;
/*     */               } 
/*     */             } 
/* 573 */             if (aaz289new.longValue() != 0L && ezd001new != null && aab033new != null) {
/* 574 */               Ac24 ac24 = new Ac24();
/* 575 */               ac24.setAaz308(aaz308);
/* 576 */               ac24.setEae001("AC20");
/* 577 */               ac24.setAaz162(Long.valueOf(HBUtil.getSequence("SQ_AAZ162")));
/* 578 */               ac24.setAae122("AAZ289");
/* 579 */               ac24.setAae123((String)aaz289);
/* 580 */               ac24.setAae124((String)aaz289new);
/* 581 */               ac24.setAae121("寰佺即瑙勫垯鍙傛暟ID");
/* 582 */               sess.save(ac24);
/* 583 */               if (!ezd001new.equalsIgnoreCase(ezd001)) {
/* 584 */                 Ac24 ac24_1 = new Ac24();
/* 585 */                 ac24_1.setAaz308(aaz308);
/* 586 */                 ac24_1.setEae001("AC20");
/* 587 */                 ac24_1.setAaz162(Long.valueOf(HBUtil.getSequence("SQ_AAZ162")));
/* 588 */                 ac24_1.setAae122("EZD001");
/* 589 */                 ac24_1.setAae123(ezd001);
/* 590 */                 ac24_1.setAae124(ezd001new);
/* 591 */                 ac24_1.setAae121("鐗规畩鏍囧織");
/* 592 */                 sess.save(ac24_1);
/*     */               } 
/*     */               
/* 595 */               if (!aab033new.equalsIgnoreCase(aab033)) {
/* 596 */                 Ac24 ac24_2 = new Ac24();
/* 597 */                 ac24_2.setAaz308(aaz308);
/* 598 */                 ac24_2.setEae001("AC20");
/* 599 */                 ac24_2.setAaz162(Long.valueOf(HBUtil.getSequence("SQ_AAZ162")));
/* 600 */                 ac24_2.setAae122("AAB033");
/* 601 */                 ac24_2.setAae123(aab033);
/* 602 */                 ac24_2.setAae124(aab033new);
/* 603 */                 ac24_2.setAae121("寰佹敹鏂瑰紡");
/* 604 */                 sess.save(ac24_2);
/*     */               } 
/*     */               
/* 607 */               if (aaz289new.longValue() == 1002L || aaz289new.longValue() == 1003L || aaz289new.longValue() == 1004L || aaz289new.longValue() == 1006L) {
/* 608 */                 Long aae035 = syscal.getOpym();
/* 609 */                 CollectRuleDTO ruledto = upbs.getAic020ByPayBaseControl(aaz289new, aae035);
/* 610 */                 Ac24 ac24_1 = new Ac24();
/* 611 */                 ac24_1.setAaz308(aaz308);
/* 612 */                 ac24_1.setEae001("AC20");
/* 613 */                 ac24_1.setAaz162(Long.valueOf(HBUtil.getSequence("SQ_AAZ162")));
/* 614 */                 ac24_1.setAae122("AIC020");
/* 615 */                 ac24_1.setAae124((String)ruledto.getAae180_lower());
/* 616 */                 ac24_1.setAae121("缂磋垂鍩烘暟");
/* 617 */                 sess.save(ac24_1);
/*     */               } 
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/*     */ 
/*     */       
/* 625 */       List<Ac02DTO> list = new ArrayList<Ac02DTO>();
/* 626 */       InsuranceRelationDTO relationdto = new InsuranceRelationDTO();
/* 627 */       InsuranceRelation insurance = new InsuranceRelation();
/* 628 */       String aaa027 = null;
/* 629 */       String eac066 = null;
/* 630 */       String aac013 = null;
/* 631 */       Double aic020 = Double.valueOf(0.0D);
/* 632 */       int flag1 = 0;
/* 633 */       for (int k = 0; k < ab02List.size(); k++) {
/* 634 */         if (((InsureDTO)ab02List.get(k)).getAae140().equals("20")) {
/* 635 */           String aae140 = ((InsureDTO)ab02List.get(k)).getAae140();
/* 636 */           Long aaz289 = ((InsureDTO)ab02List.get(k)).getAaz289();
/* 637 */           Query query_ac20 = sess.createQuery("from Ac20 a where a.aac001=:aac001 and a.aae140=:aae140 and  a.aaz289=:aaz289");
/* 638 */           query_ac20.setLong("aac001", aac001.longValue());
/* 639 */           query_ac20.setLong("aaz289", aaz289.longValue());
/* 640 */           query_ac20.setString("aae140", aae140);
/* 641 */           List<Ac20> ac20Lst = query_ac20.list();
/* 642 */           if (ac20Lst != null && !ac20Lst.isEmpty()) {
/* 643 */             aaa027 = ((Ac20)ac20Lst.get(0)).getAaa027();
/* 644 */             eac066 = ((Ac20)ac20Lst.get(0)).getEac066();
/* 645 */             aac013 = ((Ac20)ac20Lst.get(0)).getAac013();
/* 646 */             aic020 = ((Ac20)ac20Lst.get(0)).getAic020();
/*     */           } 
/*     */         } 
/*     */       } 
/* 650 */       for (int m = 0; m < ab03List.size(); m++) {
/*     */ 
/*     */         
/* 653 */         Query query_ac02 = sess.createQuery("from Ac02 a where a.aae140=:aae140 and a.aac001=:aac001 and a.aac008='1'");
/* 654 */         query_ac02.setString("aae140", ((InsureDTO)ab03List.get(m)).getAae140());
/* 655 */         query_ac02.setLong("aac001", aac001.longValue());
/* 656 */         List<Ac02> ac02Lst = query_ac02.list();
/*     */         
/* 658 */         Ac02DTO ac02dto = new Ac02DTO();
/* 659 */         ac02dto.setAae140(((InsureDTO)ab03List.get(m)).getAae140());
/* 660 */         ac02dto.setAaa027(aaa027);
/* 661 */         ac02dto.setAac001(aac001);
/* 662 */         ac02dto.setEac086("1");
/* 663 */         list.add(ac02dto);
/* 664 */         relationdto.setAc02(list);
/*     */         
/* 666 */         Long aaz159 = Long.valueOf(0L);
/* 667 */         if (ac02Lst == null || ac02Lst.isEmpty()) {
/* 668 */           eventDto.setAaz309("AC21");
/* 669 */           Long aaz308_ac21 = null;
/*     */           try {
/* 671 */             aaz308_ac21 = BusinessLogBS.initializeBusEvent(eventDto);
/* 672 */           } catch (Exception e) {
/* 673 */             throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */           } 
/* 675 */           Ac21 ac21 = new Ac21();
/* 676 */           ac21.setAaa027(aaa027);
/* 677 */           ac21.setAac001(aac001);
/* 678 */           ac21.setAae140(((InsureDTO)ab03List.get(m)).getAae140());
/* 679 */           ac21.setAac050(dto.getAac050());
/* 680 */           ac21.setAae030(Long.valueOf(dto.getAae035().longValue()));
/* 681 */           ac21.setAab050(Long.valueOf(dto.getAae035().longValue()));
/* 682 */           ac21.setAac033(Long.valueOf(dto.getAae035().longValue()));
/* 683 */           ac21.setAic001(Long.valueOf(0L));
/* 684 */           ac21.setAac033(Long.valueOf(dto.getAae035().longValue()));
/* 685 */           ac21.setEac086("1");
/* 686 */           ac21.setAae206(Long.valueOf(dto.getAae035().toString().substring(0, 6)));
/* 687 */           aaz159 = Long.valueOf(HBUtil.getSequence("SQ_AAZ159"));
/* 688 */           ac21.setAaz159(aaz159);
/* 689 */           ac21.setAaz308(aaz308_ac21);
/* 690 */           ac21.setAae036(HBUtil.getSysdate());
/* 691 */           ac21.setAae011(name);
/* 692 */           ac21.setEac070("0");
/* 693 */           if (Long.valueOf(dto.getAae035().longValue()).longValue() > DateUtil.sysDateToNum().longValue()) {
/* 694 */             throw new AppException("鍙樺姩鏃堕棿澶т簬缁忓姙鏃堕棿锛?);
/*     */           }
/* 696 */           sess.save(ac21);
/*     */         } else {
/* 698 */           aaz159 = ((Ac02)ac02Lst.get(0)).getAaz159();
/*     */         } 
/*     */ 
/*     */ 
/*     */         
/* 703 */         eventDto.setAaz309("AC22");
/* 704 */         Long aaz308_ac22 = null;
/*     */         try {
/* 706 */           aaz308_ac22 = 
/* 707 */             BusinessLogBS.initializeBusEvent(eventDto);
/* 708 */         } catch (Exception e) {
/* 709 */           throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */         } 
/* 711 */         Ac22 ac22 = new Ac22();
/* 712 */         ac22.setAaa027(aaa027);
/* 713 */         ac22.setAaz001(dto.getAaz001());
/* 714 */         ac22.setAac001(aac001);
/* 715 */         ac22.setAae140(((InsureDTO)ab03List.get(m)).getAae140());
/* 716 */         ac22.setEzd001(((InsureDTO)ab03List.get(m)).getEzd001());
/* 717 */         ac22.setEac066(eac066);
/* 718 */         ac22.setAac050(dto.getAac050());
/* 719 */         ac22.setAac013(aac013);
/* 720 */         ac22.setAaz289(Long.valueOf(((InsureDTO)ab03List.get(m)).getAaz289().longValue()));
/* 721 */         ac22.setAab033(((InsureDTO)ab03List.get(m)).getAab033());
/* 722 */         ac22.setAae030(Long.valueOf(dto.getAae035().longValue()));
/*     */         
/* 724 */         if (((InsureDTO)ab03List.get(m)).getAae140().substring(0, 1).equalsIgnoreCase("2")) {
/*     */           
/* 726 */           CollectRuleDTO ruledto = (new UnitsPublicBS()).getAic020ByPayBaseControl(Long.valueOf(((InsureDTO)ab03List.get(m)).getAaz289().longValue()), syscal.getOpym());
/* 727 */           if (ruledto != null) {
/* 728 */             ac22.setAic020(ruledto.getAae180_lower());
/*     */           } else {
/* 730 */             ac22.setAic020(Double.valueOf(0.0D));
/*     */           } 
/*     */         } else {
/*     */           
/* 734 */           ac22.setAic020(aic020);
/*     */         } 
/*     */         
/* 737 */         ac22.setAaz308(aaz308_ac22);
/* 738 */         ac22.setAaz159(aaz159);
/* 739 */         ac22.setAaz157(Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/* 740 */         ac22.setAae036(HBUtil.getSysdate());
/* 741 */         ac22.setAae011(name);
/* 742 */         sess.save(ac22);
/* 743 */         flag1 = 1;
/*     */       } 
/*     */       
/* 746 */       if (flag1 == 1)
/* 747 */         insurance.Relation(relationdto, eac066); 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\archivesbuild\bs\PersonInsureChangeEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
