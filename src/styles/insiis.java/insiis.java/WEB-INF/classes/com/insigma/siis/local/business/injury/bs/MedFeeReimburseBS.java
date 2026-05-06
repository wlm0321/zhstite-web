/*     */ package WEB.com.insigma.siis.local.business.injury.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.comm.CodeManager;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.entity.Operationaudit;
/*     */ import com.insigma.odin.framework.sys.entity.SbdsUserlog;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.OrgInfoPublicBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitConfirmItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac72;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.injury.bs.MedFeeDetailsDTO;
/*     */ import com.insigma.siis.local.business.injury.bs.MedFeeReimburseDTO;
/*     */ import com.insigma.siis.local.business.injury.bs.MedFeeReimburseKz09DTO;
/*     */ import com.insigma.siis.local.business.injury.bs.MedFeeReimburseQueryDTO;
/*     */ import com.insigma.siis.local.business.injury.entity.Kz08;
/*     */ import com.insigma.siis.local.business.injury.entity.Kz09;
/*     */ import com.insigma.siis.local.business.injury.entity.Lc02;
/*     */ import com.insigma.siis.local.business.injury.entity.Lc12;
/*     */ import com.insigma.siis.local.business.injury.entity.Lc13;
/*     */ import com.insigma.siis.local.business.injury.entity.Lc13Id;
/*     */ import com.insigma.siis.local.business.injury.entity.Lc17;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.entity.Ka05;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.entity.Ka02;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.entity.Ka03;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.entity.Ka21;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpenseverifymgmt.entity.Kcz3;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.entity.Kb01;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.entity.Ke12;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.entity.Kf06;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.AllocateDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.ExpenseItemDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.MedFundPaySectionDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.MedicineBrief;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.MedicineDetailsDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.MedicineSearchCandidateDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.QueryExpMasterDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.RetCodeDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.SearchDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.entity.Kc22;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.entity.Kc25;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.entity.Kc29;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.Date;
/*     */ import java.sql.SQLException;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ import org.hibernate.Query;
/*     */ import org.hibernate.SQLQuery;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class MedFeeReimburseBS
/*     */   extends BSSupport
/*     */   implements IEvent
/*     */ {
/*     */   protected static final int MAX_RETURN_ROWS = 2147483647;
/*     */   private MedFeeReimburseDTO medFeeReimburseDTO;
/*     */   private ExpenseItemDTO eiDTO;
/*     */   private AllocateDTO aeDTO;
/*     */   private List<BenefitConfirmItemDTO> benefitItems;
/*     */   private List<MedFeeDetailsDTO> items;
/*     */   
/*     */   public List<BenefitConfirmItemDTO> getBenefitItems() {
/*  79 */     return this.benefitItems;
/*     */   }
/*     */   
/*     */   public void setBenefitItems(List<BenefitConfirmItemDTO> benefitItems) {
/*  83 */     this.benefitItems = benefitItems;
/*     */   }
/*     */   
/*     */   public MedFeeReimburseDTO getMedFeeReimburseDTO() {
/*  87 */     return this.medFeeReimburseDTO;
/*     */   }
/*     */   
/*     */   public void setMedFeeReimburseDTO(MedFeeReimburseDTO medFeeReimburseDTO) {
/*  91 */     this.medFeeReimburseDTO = medFeeReimburseDTO;
/*     */   }
/*     */   
/*     */   public ExpenseItemDTO getEiDTO() {
/*  95 */     return this.eiDTO;
/*     */   }
/*     */   
/*     */   public void setEiDTO(ExpenseItemDTO eiDTO) {
/*  99 */     this.eiDTO = eiDTO;
/*     */   }
/*     */   
/*     */   public AllocateDTO getAeDTO() {
/* 103 */     return this.aeDTO;
/*     */   }
/*     */   
/*     */   public void setAeDTO(AllocateDTO aeDTO) {
/* 107 */     this.aeDTO = aeDTO;
/*     */   }
/*     */   
/*     */   public List<MedFeeDetailsDTO> getItems() {
/* 111 */     return this.items;
/*     */   }
/*     */   
/*     */   public void setItems(List<MedFeeDetailsDTO> items) {
/* 115 */     this.items = items;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean checkIsRollback(Long aaz002) throws AppException {
/* 124 */     HBSession session = HBUtil.getHBSession();
/* 125 */     String hql = "from Operationaudit a where a.seno=:seno";
/* 126 */     Query query = session.createQuery(hql);
/* 127 */     query.setLong("seno", aaz002.longValue());
/* 128 */     List<Operationaudit> list = query.list();
/*     */     
/* 130 */     for (Operationaudit o : list) {
/* 131 */       hql = "from SbdsUserlog a where a.opseno=:opseno";
/* 132 */       query = session.createQuery(hql);
/* 133 */       query.setLong("opseno", o.getOpseno().longValue());
/* 134 */       SbdsUserlog log = (SbdsUserlog)query.uniqueResult();
/* 135 */       if (log != null && log.getEae024().equals("0")) {
/* 136 */         return false;
/*     */       }
/*     */     } 
/*     */     
/* 140 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/* 151 */     HBSession sess = HBUtil.getHBSession();
/* 152 */     SysCal syscal = new SysCal();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 160 */     if (!this.medFeeReimburseDTO.getAke023().equals("")) {
/* 161 */       List<Kf06> kf06List = sess.createQuery("from Kf06 where akf001=:akf001").setString("akf001", this.medFeeReimburseDTO.getAke023()).list();
/* 162 */       Kf06 kf06 = kf06List.get(0);
/* 163 */       this.medFeeReimburseDTO.setAkf001(this.medFeeReimburseDTO.getAke023());
/* 164 */       this.medFeeReimburseDTO.setAke023(kf06.getAkf002());
/*     */     } 
/* 166 */     MedFundPaySectionDTO mfpsDTO = new MedFundPaySectionDTO();
/* 167 */     JSONArray jList = JSONArray.fromObject(this.medFeeReimburseDTO.getGrid1Data());
/* 168 */     JSONArray jList2 = JSONArray.fromObject(this.medFeeReimburseDTO.getGrid2Data());
/* 169 */     JSONArray jList3 = JSONArray.fromObject(this.medFeeReimburseDTO.getGrid3Data());
/* 170 */     this.medFeeReimburseDTO.setAkc194(HBUtil.getSysdate());
/* 171 */     if (this.medFeeReimburseDTO.getAae030() != null && !this.medFeeReimburseDTO.getAae030().equals(""))
/* 172 */       this.medFeeReimburseDTO.setAae030(this.medFeeReimburseDTO.getAae030().substring(0, 10).replace("-", "")); 
/* 173 */     if (this.medFeeReimburseDTO.getAae031() != null && !this.medFeeReimburseDTO.getAae031().equals(""))
/* 174 */       this.medFeeReimburseDTO.setAae031(this.medFeeReimburseDTO.getAae031().substring(0, 10).replace("-", "")); 
/* 175 */     this.medFeeReimburseDTO.setEae020("30");
/* 176 */     this.medFeeReimburseDTO.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 177 */     this.medFeeReimburseDTO.setAae036(HBUtil.getSysdate());
/* 178 */     List<Kb01> kb01List = sess.createQuery("from Kb01 where aaz107=:aaz107").setLong("aaz107", this.medFeeReimburseDTO.getAaz107().longValue()).list();
/* 179 */     Kb01 kb01 = kb01List.get(0);
/* 180 */     this.medFeeReimburseDTO.setAkb020(kb01.getAkb020());
/* 181 */     this.medFeeReimburseDTO.setSakb020(kb01.getAae044());
/* 182 */     if (kb01.getAaa027().substring(0, 2).equals("33")) {
/* 183 */       if (kb01.getAaa027().substring(0, 4).equals("3300")) {
/* 184 */         this.medFeeReimburseDTO.setAkc184("23");
/* 185 */       } else if (kb01.getAaa027().substring(0, 4).equals("3304")) {
/* 186 */         if (kb01.getAaa027().equals("330400")) {
/* 187 */           this.medFeeReimburseDTO.setAkc184("10");
/*     */         } else {
/* 189 */           this.medFeeReimburseDTO.setAkc184("21");
/*     */         } 
/*     */       } else {
/*     */         
/* 193 */         this.medFeeReimburseDTO.setAkc184("22");
/*     */       } 
/*     */     } else {
/* 196 */       this.medFeeReimburseDTO.setAkc184("23");
/*     */     } 
/*     */     
/* 199 */     List<Ac01> ac01List = sess.createQuery("from Ac01 where aac001=:aac001").setLong("aac001", this.medFeeReimburseDTO.getAac001().longValue()).list();
/* 200 */     Ac01 ac01 = ac01List.get(0);
/* 201 */     this.medFeeReimburseDTO.setEac001(ac01.getEac001());
/* 202 */     this.medFeeReimburseDTO.setAac003(ac01.getAac003());
/* 203 */     this.medFeeReimburseDTO.setAac004(ac01.getAac004());
/* 204 */     this.medFeeReimburseDTO.setAkc196(this.medFeeReimburseDTO.getJbbm());
/* 205 */     this.medFeeReimburseDTO.setEkc005(this.medFeeReimburseDTO.getAka120());
/* 206 */     this.medFeeReimburseDTO.setAaz217(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ217"))));
/* 207 */     this.medFeeReimburseDTO.setAaz218(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ218"))));
/* 208 */     this.medFeeReimburseDTO.setAaz216(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ216"))));
/*     */ 
/*     */     
/* 211 */     Lc12 lc12 = new Lc12();
/* 212 */     BeanUtil.propertyCopy(this.medFeeReimburseDTO, lc12);
/* 213 */     lc12.setElc002(DateUtil.compactStringToDate(this.medFeeReimburseDTO.getAae030()));
/* 214 */     lc12.setElc003(DateUtil.compactStringToDate(this.medFeeReimburseDTO.getAae031()));
/* 215 */     lc12.setAae044(this.medFeeReimburseDTO.getSakb020());
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 220 */     lc12.setElc017(new Double(0.0D));
/* 221 */     lc12.setElc018(new Double(0.0D));
/* 222 */     lc12.setElc019(new Double(0.0D));
/*     */ 
/*     */ 
/*     */     
/* 226 */     if (this.medFeeReimburseDTO.getElc091() != null && !this.medFeeReimburseDTO.getElc091().equals("")) {
/* 227 */       lc12.setElc091(DateUtil.stringToDate(this.medFeeReimburseDTO.getElc091(), "yyyy-MM-dd"));
/*     */     }
/*     */     
/* 230 */     if (this.medFeeReimburseDTO.getElc092() != null && !this.medFeeReimburseDTO.getElc092().equals("")) {
/* 231 */       lc12.setElc092(DateUtil.stringToDate(this.medFeeReimburseDTO.getElc092(), "yyyy-MM-dd"));
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 241 */     sess.save(lc12);
/* 242 */     sess.flush();
/*     */     
/* 244 */     OrgInfoPublicBS opBS = new OrgInfoPublicBS();
/* 245 */     this.medFeeReimburseDTO.setAab019(opBS.getInfoByAaz001(this.medFeeReimburseDTO.getAaz001()).getAab019());
/* 246 */     if (this.medFeeReimburseDTO.getAka130() != null && !this.medFeeReimburseDTO.getAka130().equals("")) {
/* 247 */       Kc25 kc25 = new Kc25();
/* 248 */       BeanUtil.propertyCopy(this.medFeeReimburseDTO, kc25);
/* 249 */       kc25.setAaa027(kb01.getAaa027());
/* 250 */       kc25.setAae283(new Long(1L));
/* 251 */       kc25.setAka030("1");
/* 252 */       kc25.setAae140("30");
/* 253 */       kc25.setAkc021("60");
/* 254 */       kc25.setEke054(Long.valueOf(syscal.getPyym().longValue() / 100L));
/* 255 */       kc25.setAke010(DateUtil.sysDateToNum());
/* 256 */       kc25.setAkc264(Double.valueOf(this.medFeeReimburseDTO.getElc059().doubleValue() + this.medFeeReimburseDTO.getElc005().doubleValue()));
/* 257 */       kc25.setEke060(new Double(0.0D));
/* 258 */       kc25.setAkc253(this.medFeeReimburseDTO.getElc005());
/* 259 */       kc25.setElc006(new Double(0.0D));
/* 260 */       kc25.setAkb081(new Double(0.0D));
/* 261 */       kc25.setAka151(new Double(0.0D));
/* 262 */       kc25.setEke018(new Double(0.0D));
/* 263 */       kc25.setEke019(new Double(0.0D));
/* 264 */       kc25.setEke020(new Double(0.0D));
/* 265 */       kc25.setAke034(new Double(0.0D));
/* 266 */       kc25.setAke038(new Double(0.0D));
/* 267 */       kc25.setAke036(new Double(0.0D));
/* 268 */       kc25.setAke039(new Double(0.0D));
/* 269 */       kc25.setAke029(new Double(0.0D));
/* 270 */       kc25.setAke035(new Double(0.0D));
/* 271 */       kc25.setAke026(new Double(0.0D));
/* 272 */       kc25.setEke024(new Double(0.0D));
/* 273 */       kc25.setAke043(new Double(0.0D));
/* 274 */       kc25.setAke032(new Double(0.0D));
/* 275 */       kc25.setAle001(this.medFeeReimburseDTO.getElc059());
/* 276 */       kc25.setAje001(new Double(0.0D));
/* 277 */       kc25.setAme001(new Double(0.0D));
/* 278 */       kc25.setEke045(new Double(0.0D));
/* 279 */       kc25.setEke046(new Double(0.0D));
/* 280 */       kc25.setEke048(new Double(0.0D));
/* 281 */       kc25.setEke049(new Double(0.0D));
/* 282 */       kc25.setEkb065(new Double(0.0D));
/* 283 */       kc25.setEkb066(this.medFeeReimburseDTO.getElc005());
/* 284 */       kc25.setAkb067(this.medFeeReimburseDTO.getElc005());
/* 285 */       kc25.setElc007(this.medFeeReimburseDTO.getElc059());
/* 286 */       kc25.setAka077("0");
/* 287 */       sess.save(kc25);
/*     */       
/* 289 */       Kc29 kc29 = new Kc29();
/* 290 */       BeanUtil.propertyCopy(this.medFeeReimburseDTO, kc29);
/*     */       
/* 292 */       kc29.setAka078("1");
/*     */ 
/*     */ 
/*     */       
/* 296 */       kc29.setAkc184(this.medFeeReimburseDTO.getAkc184());
/* 297 */       kc29.setEke009(this.medFeeReimburseDTO.getEke009());
/* 298 */       kc29.setAke013(this.medFeeReimburseDTO.getAke013());
/* 299 */       kc29.setAae044(this.medFeeReimburseDTO.getSakb020());
/* 300 */       kc29.setEke131(DateUtil.compactStringToDate(this.medFeeReimburseDTO.getAae031()));
/* 301 */       kc29.setEke130(DateUtil.compactStringToDate(this.medFeeReimburseDTO.getAae030()));
/* 302 */       kc29.setEaz002("0");
/* 303 */       sess.save(kc29);
/*     */     } 
/*     */     
/* 306 */     if (this.medFeeReimburseDTO.getAka130s() != null && !this.medFeeReimburseDTO.getAka130s().equals("")) {
/* 307 */       Kc25 kc25 = new Kc25();
/* 308 */       BeanUtil.propertyCopy(this.medFeeReimburseDTO, kc25);
/* 309 */       this.medFeeReimburseDTO.setAaz217(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ217"))));
/* 310 */       kc25.setAaz217(this.medFeeReimburseDTO.getAaz217());
/* 311 */       kc25.setAaz308(this.medFeeReimburseDTO.getAaz308Kc25());
/* 312 */       kc25.setAka130(this.medFeeReimburseDTO.getAka130s());
/* 313 */       kc25.setAaa027(kb01.getAaa027());
/* 314 */       kc25.setAae283(new Long(1L));
/* 315 */       kc25.setAka030("1");
/* 316 */       kc25.setAae140("30");
/* 317 */       kc25.setAkc021("60");
/* 318 */       kc25.setEke054(Long.valueOf(syscal.getPyym().longValue() / 100L));
/* 319 */       kc25.setAke010(DateUtil.sysDateToNum());
/* 320 */       kc25.setAkc264(Double.valueOf(this.medFeeReimburseDTO.getElc060().doubleValue() + this.medFeeReimburseDTO.getElc006().doubleValue()));
/* 321 */       kc25.setEke060(new Double(0.0D));
/* 322 */       kc25.setAkc253(this.medFeeReimburseDTO.getElc006());
/* 323 */       kc25.setElc006(new Double(0.0D));
/* 324 */       kc25.setAkb081(new Double(0.0D));
/* 325 */       kc25.setAka151(new Double(0.0D));
/* 326 */       kc25.setEke018(new Double(0.0D));
/* 327 */       kc25.setEke019(new Double(0.0D));
/* 328 */       kc25.setEke020(new Double(0.0D));
/* 329 */       kc25.setAke034(new Double(0.0D));
/* 330 */       kc25.setAke038(new Double(0.0D));
/* 331 */       kc25.setAke036(new Double(0.0D));
/* 332 */       kc25.setAke039(new Double(0.0D));
/* 333 */       kc25.setAke029(new Double(0.0D));
/* 334 */       kc25.setAke035(new Double(0.0D));
/* 335 */       kc25.setAke026(new Double(0.0D));
/* 336 */       kc25.setEke024(new Double(0.0D));
/* 337 */       kc25.setAke043(new Double(0.0D));
/* 338 */       kc25.setAke032(new Double(0.0D));
/* 339 */       kc25.setAle001(this.medFeeReimburseDTO.getElc060());
/* 340 */       kc25.setAje001(new Double(0.0D));
/* 341 */       kc25.setAme001(new Double(0.0D));
/* 342 */       kc25.setEke045(new Double(0.0D));
/* 343 */       kc25.setEke046(new Double(0.0D));
/* 344 */       kc25.setEke048(new Double(0.0D));
/* 345 */       kc25.setEke049(new Double(0.0D));
/* 346 */       kc25.setEkb065(new Double(0.0D));
/* 347 */       kc25.setEkb066(this.medFeeReimburseDTO.getElc006());
/* 348 */       kc25.setAkb067(this.medFeeReimburseDTO.getElc006());
/* 349 */       kc25.setElc007(this.medFeeReimburseDTO.getElc060());
/* 350 */       kc25.setAka077("0");
/* 351 */       sess.save(kc25);
/*     */       
/* 353 */       Kc29 kc29 = new Kc29();
/* 354 */       BeanUtil.propertyCopy(this.medFeeReimburseDTO, kc29);
/*     */ 
/*     */ 
/*     */       
/* 358 */       kc29.setAka078("2");
/*     */       
/* 360 */       kc29.setAaz217(this.medFeeReimburseDTO.getAaz217());
/* 361 */       kc29.setAkc184(this.medFeeReimburseDTO.getAkc184());
/* 362 */       kc29.setEke009(this.medFeeReimburseDTO.getEke009());
/* 363 */       kc29.setAke013(this.medFeeReimburseDTO.getAke013());
/* 364 */       kc29.setAae044(this.medFeeReimburseDTO.getSakb020());
/* 365 */       kc29.setEke131(DateUtil.compactStringToDate(this.medFeeReimburseDTO.getAae031()));
/* 366 */       kc29.setEke130(DateUtil.compactStringToDate(this.medFeeReimburseDTO.getAae030()));
/* 367 */       kc29.setEaz002("0");
/* 368 */       sess.save(kc29);
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 373 */     Ac72 ac72 = new Ac72();
/* 374 */     BeanUtil.propertyCopy(this.medFeeReimburseDTO, ac72);
/* 375 */     sess.save(ac72);
/*     */     
/* 377 */     if (this.medFeeReimburseDTO.getElc054().equals("1")) {
/* 378 */       Lc13Id lc13id = new Lc13Id();
/* 379 */       lc13id.setAac001(this.medFeeReimburseDTO.getAac001());
/* 380 */       lc13id.setAaa036("300007");
/* 381 */       lc13id.setAaz308(this.medFeeReimburseDTO.getAaz308());
/* 382 */       Lc13 lc13 = new Lc13();
/* 383 */       lc13.setId(lc13id);
/* 384 */       BeanUtil.propertyCopy(this.medFeeReimburseDTO, lc13);
/* 385 */       lc13.setAae019(this.medFeeReimburseDTO.getElc020());
/* 386 */       lc13.setEjc005("0");
/* 387 */       sess.save(lc13);
/*     */       
/* 389 */       Lc13Id lc13id1 = new Lc13Id();
/* 390 */       lc13id1.setAac001(this.medFeeReimburseDTO.getAac001());
/* 391 */       lc13id1.setAaa036("300008");
/* 392 */       lc13id1.setAaz308(this.medFeeReimburseDTO.getAaz308());
/* 393 */       Lc13 lc131 = new Lc13();
/* 394 */       lc131.setId(lc13id1);
/* 395 */       BeanUtil.propertyCopy(this.medFeeReimburseDTO, lc131);
/* 396 */       lc131.setAae019(this.medFeeReimburseDTO.getElc021());
/* 397 */       lc131.setEjc005("0");
/* 398 */       sess.save(lc131);
/*     */       
/* 400 */       Lc13Id lc13id2 = new Lc13Id();
/* 401 */       lc13id2.setAac001(this.medFeeReimburseDTO.getAac001());
/* 402 */       lc13id2.setAaa036("300009");
/* 403 */       lc13id2.setAaz308(this.medFeeReimburseDTO.getAaz308());
/* 404 */       Lc13 lc132 = new Lc13();
/* 405 */       lc132.setId(lc13id2);
/* 406 */       BeanUtil.propertyCopy(this.medFeeReimburseDTO, lc132);
/* 407 */       lc132.setAae019(this.medFeeReimburseDTO.getAlc178());
/* 408 */       lc132.setEjc005("0");
/* 409 */       sess.save(lc132);
/*     */       
/* 411 */       Lc13Id lc13id3 = new Lc13Id();
/* 412 */       lc13id3.setAac001(this.medFeeReimburseDTO.getAac001());
/* 413 */       lc13id3.setAaa036("300010");
/* 414 */       lc13id3.setAaz308(this.medFeeReimburseDTO.getAaz308());
/* 415 */       Lc13 lc133 = new Lc13();
/* 416 */       lc133.setId(lc13id3);
/* 417 */       BeanUtil.propertyCopy(this.medFeeReimburseDTO, lc133);
/* 418 */       lc133.setAae019(this.medFeeReimburseDTO.getElc056());
/* 419 */       lc133.setEjc005("0");
/* 420 */       sess.save(lc133);
/*     */       
/* 422 */       Lc13Id lc13id4 = new Lc13Id();
/* 423 */       lc13id4.setAac001(this.medFeeReimburseDTO.getAac001());
/* 424 */       lc13id4.setAaa036("300011");
/* 425 */       lc13id4.setAaz308(this.medFeeReimburseDTO.getAaz308());
/* 426 */       Lc13 lc134 = new Lc13();
/* 427 */       lc134.setId(lc13id4);
/* 428 */       BeanUtil.propertyCopy(this.medFeeReimburseDTO, lc134);
/* 429 */       lc134.setAae019(this.medFeeReimburseDTO.getElc057());
/* 430 */       lc134.setEjc005("0");
/* 431 */       sess.save(lc134);
/*     */       
/* 433 */       Lc13Id lc13id5 = new Lc13Id();
/* 434 */       lc13id5.setAac001(this.medFeeReimburseDTO.getAac001());
/* 435 */       lc13id5.setAaa036("300012");
/* 436 */       lc13id5.setAaz308(this.medFeeReimburseDTO.getAaz308());
/* 437 */       Lc13 lc135 = new Lc13();
/* 438 */       lc135.setId(lc13id5);
/* 439 */       BeanUtil.propertyCopy(this.medFeeReimburseDTO, lc135);
/* 440 */       lc135.setAae019(this.medFeeReimburseDTO.getElc058());
/* 441 */       lc135.setEjc005("0");
/* 442 */       sess.save(lc135);
/*     */       
/* 444 */       Lc13Id lc13id6 = new Lc13Id();
/* 445 */       lc13id6.setAac001(this.medFeeReimburseDTO.getAac001());
/* 446 */       lc13id6.setAaa036("300020");
/* 447 */       lc13id6.setAaz308(this.medFeeReimburseDTO.getAaz308());
/* 448 */       Lc13 lc136 = new Lc13();
/* 449 */       lc136.setId(lc13id6);
/* 450 */       BeanUtil.propertyCopy(this.medFeeReimburseDTO, lc136);
/* 451 */       lc136.setAae019(this.medFeeReimburseDTO.getElc075());
/* 452 */       lc136.setEjc005("0");
/* 453 */       sess.save(lc136);
/*     */       
/* 455 */       Lc13Id lc13id7 = new Lc13Id();
/* 456 */       lc13id7.setAac001(this.medFeeReimburseDTO.getAac001());
/* 457 */       lc13id7.setAaa036("300021");
/* 458 */       lc13id7.setAaz308(this.medFeeReimburseDTO.getAaz308());
/* 459 */       Lc13 lc137 = new Lc13();
/* 460 */       lc137.setId(lc13id7);
/* 461 */       BeanUtil.propertyCopy(this.medFeeReimburseDTO, lc137);
/* 462 */       lc137.setAae019(this.medFeeReimburseDTO.getElc076());
/* 463 */       lc137.setEjc005("0");
/* 464 */       sess.save(lc137);
/*     */       
/* 466 */       Lc13Id lc13id8 = new Lc13Id();
/* 467 */       lc13id8.setAac001(this.medFeeReimburseDTO.getAac001());
/* 468 */       lc13id8.setAaa036("300025");
/* 469 */       lc13id8.setAaz308(this.medFeeReimburseDTO.getAaz308());
/* 470 */       Lc13 lc138 = new Lc13();
/* 471 */       lc138.setId(lc13id8);
/* 472 */       BeanUtil.propertyCopy(this.medFeeReimburseDTO, lc138);
/* 473 */       lc138.setAae019(Double.valueOf(this.medFeeReimburseDTO.getElc094()));
/* 474 */       lc138.setEjc005("0");
/* 475 */       sess.save(lc138);
/*     */       
/* 477 */       Lc13Id lc13id9 = new Lc13Id();
/* 478 */       lc13id9.setAac001(this.medFeeReimburseDTO.getAac001());
/* 479 */       lc13id9.setAaa036("300024");
/* 480 */       lc13id9.setAaz308(this.medFeeReimburseDTO.getAaz308());
/* 481 */       Lc13 lc139 = new Lc13();
/* 482 */       lc139.setId(lc13id9);
/* 483 */       BeanUtil.propertyCopy(this.medFeeReimburseDTO, lc139);
/* 484 */       lc139.setAae019(Double.valueOf(this.medFeeReimburseDTO.getElc090()));
/* 485 */       lc139.setEjc005("0");
/* 486 */       sess.save(lc139);
/*     */       
/* 488 */       Lc13Id lc13ida = new Lc13Id();
/* 489 */       lc13ida.setAac001(this.medFeeReimburseDTO.getAac001());
/* 490 */       lc13ida.setAaa036("300026");
/* 491 */       lc13ida.setAaz308(this.medFeeReimburseDTO.getAaz308());
/* 492 */       Lc13 lc13a = new Lc13();
/* 493 */       lc13a.setId(lc13ida);
/* 494 */       BeanUtil.propertyCopy(this.medFeeReimburseDTO, lc13a);
/* 495 */       lc13a.setAae019(Double.valueOf(this.medFeeReimburseDTO.getElc095()));
/* 496 */       lc13a.setEjc005("0");
/* 497 */       sess.save(lc13a);
/*     */     } 
/*     */ 
/*     */     
/* 501 */     if (jList.size() > 0) {
/* 502 */       for (int i = 0; i < jList.size(); i++) {
/* 503 */         JSONObject jObj = jList.getJSONObject(i);
/* 504 */         if (!jObj.getString("aka020").equals("")) {
/* 505 */           Kc22 kc22 = new Kc22();
/* 506 */           kc22.setAaz216(this.medFeeReimburseDTO.getAaz216());
/* 507 */           kc22.setEke054(Long.valueOf(syscal.getPyym().longValue() / 100L));
/* 508 */           kc22.setAke005(jObj.getString("ake001"));
/* 509 */           kc22.setAke006(jObj.getString("aka020"));
/* 510 */           kc22.setAka063(jObj.getString("aka063"));
/* 511 */           kc22.setAka065(jObj.getString("aka065"));
/* 512 */           kc22.setAke003(jObj.getString("ake003"));
/* 513 */           kc22.setAka070(jObj.getString("aka070"));
/* 514 */           kc22.setAka067(jObj.getString("aka052"));
/* 515 */           kc22.setAka074(jObj.getString("aka074"));
/* 516 */           kc22.setAka068(Double.valueOf(jObj.getDouble("aka068")));
/* 517 */           kc22.setAkc226(Double.valueOf(jObj.getDouble("akc226")));
/* 518 */           kc22.setAae019(Double.valueOf(jObj.getDouble("aae019")));
/* 519 */           kc22.setAka069(Double.valueOf(jObj.getDouble("aka069")));
/* 520 */           kc22.setAkc228(Double.valueOf(jObj.getDouble("akc228")));
/* 521 */           kc22.setEke022(new Double(0.0D));
/* 522 */           kc22.setAkc268(new Double(0.0D));
/* 523 */           kc22.setEke010(new Long(0L));
/* 524 */           kc22.setEke044(new Double(0.0D));
/* 525 */           kc22.setAaz210(new Long(0L));
/* 526 */           kc22.setAaz217(this.medFeeReimburseDTO.getAaz217());
/* 527 */           kc22.setAac001(this.medFeeReimburseDTO.getAac001());
/* 528 */           kc22.setAaz107(this.medFeeReimburseDTO.getAaz107());
/* 529 */           kc22.setAaz218(this.medFeeReimburseDTO.getAaz218());
/* 530 */           kc22.setAke007(DateUtil.sysDateToNum());
/* 531 */           kc22.setAae283(new Long(1L));
/* 532 */           kc22.setEkz007("1");
/* 533 */           kc22.setAaz213(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ213"))));
/* 534 */           kc22.setEke057(new Long(i));
/* 535 */           kc22.setAkb020(this.medFeeReimburseDTO.getAkb020());
/* 536 */           kc22.setEke063("1");
/* 537 */           kc22.setAke001(jObj.getString("ake001"));
/* 538 */           kc22.setEke056(new Double(1.0D));
/* 539 */           kc22.setAae013(this.medFeeReimburseDTO.getAae013());
/* 540 */           sess.save(kc22);
/*     */         } 
/*     */       } 
/*     */     }
/* 544 */     if (jList2.size() > 0) {
/* 545 */       for (int i = 0; i < jList2.size(); i++) {
/* 546 */         JSONObject jObj = jList2.getJSONObject(i);
/* 547 */         if (!jObj.getString("aka020").equals("")) {
/* 548 */           Kc22 kc22 = new Kc22();
/* 549 */           kc22.setAaz216(this.medFeeReimburseDTO.getAaz216());
/* 550 */           kc22.setEke054(Long.valueOf(syscal.getPyym().longValue() / 100L));
/* 551 */           kc22.setAke005(jObj.getString("ake001"));
/* 552 */           kc22.setAke006(jObj.getString("aka020"));
/* 553 */           kc22.setAka063(jObj.getString("aka063"));
/* 554 */           kc22.setAka065(jObj.getString("aka065"));
/* 555 */           kc22.setAke003(jObj.getString("ake003"));
/* 556 */           kc22.setAka070(jObj.getString("aka070"));
/* 557 */           kc22.setAka067(jObj.getString("aka052"));
/* 558 */           kc22.setAka074(jObj.getString("aka074"));
/* 559 */           kc22.setAka068(Double.valueOf(jObj.getDouble("aka068")));
/* 560 */           kc22.setAkc226(Double.valueOf(jObj.getDouble("akc226")));
/* 561 */           kc22.setAae019(Double.valueOf(jObj.getDouble("aae019")));
/* 562 */           kc22.setAka069(Double.valueOf(jObj.getDouble("aka069")));
/* 563 */           kc22.setAkc228(Double.valueOf(jObj.getDouble("akc228")));
/* 564 */           kc22.setEke022(new Double(0.0D));
/* 565 */           kc22.setAkc268(new Double(0.0D));
/* 566 */           kc22.setEke010(new Long(0L));
/* 567 */           kc22.setEke044(new Double(0.0D));
/* 568 */           kc22.setAaz210(new Long(0L));
/* 569 */           kc22.setAaz217(this.medFeeReimburseDTO.getAaz217());
/* 570 */           kc22.setAac001(this.medFeeReimburseDTO.getAac001());
/* 571 */           kc22.setAaz107(this.medFeeReimburseDTO.getAaz107());
/* 572 */           kc22.setAaz218(this.medFeeReimburseDTO.getAaz218());
/* 573 */           kc22.setAke007(DateUtil.sysDateToNum());
/* 574 */           kc22.setAae283(new Long(1L));
/* 575 */           kc22.setEkz007("1");
/* 576 */           kc22.setAaz213(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ213"))));
/* 577 */           kc22.setEke057(new Long(i));
/* 578 */           kc22.setAkb020(this.medFeeReimburseDTO.getAkb020());
/* 579 */           kc22.setEke063("1");
/* 580 */           kc22.setAke001(jObj.getString("ake001"));
/* 581 */           kc22.setEke056(new Double(1.0D));
/* 582 */           kc22.setAae013(this.medFeeReimburseDTO.getAae013());
/* 583 */           sess.save(kc22);
/*     */         } 
/*     */       } 
/*     */     }
/* 587 */     if (jList3.size() > 0) {
/* 588 */       for (int i = 0; i < jList3.size(); i++) {
/* 589 */         JSONObject jObj = jList3.getJSONObject(i);
/* 590 */         Lc17 lc17 = new Lc17();
/* 591 */         lc17.setElc100(Long.valueOf(HBUtil.getSequence("SQ_ELC100")));
/* 592 */         lc17.setAaz308(lc12.getAaz308());
/* 593 */         lc17.setAaz002(lc12.getAaz002());
/* 594 */         lc17.setAac001(lc12.getAac001());
/* 595 */         lc17.setAae002(lc12.getAae002());
/* 596 */         lc17.setAaz127(lc12.getAaz127());
/*     */         
/* 598 */         lc17.setElc300(jObj.getString("elc300"));
/* 599 */         String elc055 = jObj.getString("elc055");
/*     */         
/* 601 */         if (elc055 != null && !elc055.equals("")) {
/* 602 */           lc17.setElc055(Long.valueOf(elc055));
/*     */         }
/*     */         
/* 605 */         lc17.setAae019(Double.valueOf(jObj.getDouble("aae019")));
/* 606 */         lc17.setAae013(jObj.getString("aae013"));
/* 607 */         sess.save(lc17);
/*     */       } 
/*     */     }
/* 610 */     sess.flush();
/* 611 */     return mfpsDTO;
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
/* 625 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 627 */     Lc12 lc12 = sess.createQuery("from Lc12 where aaz308=" + aaz308).list().get(0);
/*     */     
/* 629 */     Ac72 ac72 = sess.createQuery("from Ac72 where aaz308=" + aaz308).list().get(0);
/* 630 */     this.medFeeReimburseDTO = new MedFeeReimburseDTO();
/*     */     
/* 632 */     CopyIgnoreProperty.copy(lc12, this.medFeeReimburseDTO);
/*     */     
/* 634 */     CopyIgnoreProperty.copy(ac72, this.medFeeReimburseDTO);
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
/*     */   public void audit() throws AppException {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public RetCodeDTO checkMedReiReg1(QueryExpMasterDTO qemDTO) throws AppException {
/* 656 */     HBSession sess = HBUtil.getHBSession();
/* 657 */     RetCodeDTO rcDTO = new RetCodeDTO();
/* 658 */     if (qemDTO.getAka130().equals("15") || qemDTO.getAka130().equals("12")) {
/* 659 */       String sql = new String();
/* 660 */       sql = " and a.aac001=" + qemDTO.getAac001();
/* 661 */       sql = String.valueOf(sql) + " and a.eke131>=to_date(" + qemDTO.getAae030() + ",'yyyymmdd')";
/* 662 */       sql = String.valueOf(sql) + " and a.eke130<=to_date(" + qemDTO.getAae030() + ",'yyyymmdd')";
/* 663 */       List<Kc29> queryList = sess.createQuery("from Kc29 a where a.aka078='2'" + sql).list();
/* 664 */       if (queryList.size() > 0) {
/* 665 */         rcDTO.setFlag("-1");
/*     */       } else {
/* 667 */         rcDTO.setFlag("0");
/*     */       } 
/*     */     } 
/* 670 */     if (qemDTO.getAka130().equals("21") || qemDTO.getAka130().equals("22") || qemDTO.getAka130().equals("23") || qemDTO.getAka130().equals("24") || qemDTO.getAka130().equals("25")) {
/* 671 */       String sql1 = new String();
/* 672 */       sql1 = " and a.aac001=" + qemDTO.getAac001();
/* 673 */       sql1 = String.valueOf(sql1) + " and a.eke131>=to_date(" + qemDTO.getAae031() + ",'yyyymmdd')";
/* 674 */       sql1 = String.valueOf(sql1) + " and a.eke130<=to_date(" + qemDTO.getAae031() + ",'yyyymmdd')";
/* 675 */       List<Kc29> queryList = sess.createQuery("from Kc29 a where a.aka078='2'" + sql1).list();
/* 676 */       if (queryList.size() > 0) {
/* 677 */         rcDTO.setFlag2("-1");
/*     */       } else {
/* 679 */         rcDTO.setFlag2("0");
/*     */       } 
/*     */     } 
/* 682 */     if (qemDTO.getAka130().equals("21") || qemDTO.getAka130().equals("22") || qemDTO.getAka130().equals("23") || qemDTO.getAka130().equals("24") || qemDTO.getAka130().equals("25")) {
/* 683 */       String sql1 = new String();
/* 684 */       sql1 = " and a.aac001=" + qemDTO.getAac001();
/* 685 */       sql1 = String.valueOf(sql1) + " and a.eke131>=to_date(" + qemDTO.getAae031() + ",'yyyymmdd')";
/* 686 */       sql1 = String.valueOf(sql1) + " and a.eke130<=to_date(" + qemDTO.getAae031() + ",'yyyymmdd')";
/* 687 */       List<Kc29> queryList = sess.createQuery("from Kc29 a where a.aka078='2'" + sql1).list();
/* 688 */       if (queryList.size() > 0) {
/* 689 */         rcDTO.setFlag3("-1");
/*     */       } else {
/* 691 */         rcDTO.setFlag3("0");
/*     */       } 
/*     */     } 
/* 694 */     String sub = qemDTO.getEke009();
/* 695 */     String[] eke009_data = (String[])null;
/* 696 */     if (sub.indexOf(",") >= 0) {
/* 697 */       eke009_data = sub.split(",");
/* 698 */       for (int i = 0; i < eke009_data.length; i++) {
/* 699 */         Query query1 = sess
/* 700 */           .createQuery("from Kc29 a where  a.eke009 like ? and a.aaz107=?  ");
/* 701 */         query1.setString(0, "%" + eke009_data[i] + "%");
/* 702 */         query1.setLong(1, qemDTO.getAaz107().longValue());
/* 703 */         List<Kc29> kc29Lst = query1.list();
/* 704 */         if (kc29Lst.size() > 0) {
/* 705 */           rcDTO.setFlag1("1");
/*     */           break;
/*     */         } 
/* 708 */         rcDTO.setFlag1("0");
/*     */ 
/*     */         
/* 711 */         Query query2 = sess
/* 712 */           .createQuery("from Kcz3 a where a.aac001=:aac001 and a.aka130=:aka130 and a.aaz107=:aaz107 and a.eke009=:eke009 and a.eaz030='2'");
/* 713 */         query2.setLong("aac001", qemDTO.getAac001().longValue());
/* 714 */         query2.setString("aka130", qemDTO.getAka130());
/* 715 */         query2.setString("eke009", eke009_data[i]);
/* 716 */         query2.setLong("aaz107", qemDTO.getAaz107().longValue());
/*     */ 
/*     */         
/* 719 */         List<Kcz3> kcz3Lst = query2.list();
/* 720 */         if (kcz3Lst.size() > 0) {
/* 721 */           rcDTO.setFlag4("1");
/*     */           break;
/*     */         } 
/* 724 */         rcDTO.setFlag4("0");
/*     */       } 
/*     */     } 
/*     */     
/* 728 */     return rcDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public MedicineDetailsDTO getMedicineById(ExpenseItemDTO eiDTO) throws AppException {
/* 738 */     MedicineDetailsDTO detailsDTO = new MedicineDetailsDTO();
/* 739 */     eiDTO.setAaz217(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ217"))));
/*     */     
/* 741 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 743 */     Query query = sess
/* 744 */       .createQuery("from Ka03 a where a.ake001='" + eiDTO.getAke001() + "'");
/* 745 */     List<Ka03> Ka03Lst = query.list();
/* 746 */     eiDTO.getAke001();
/*     */     
/* 748 */     if (Ka03Lst.size() != 0) {
/* 749 */       Ka03 ka03 = Ka03Lst.get(0);
/* 750 */       BeanUtil.propertyCopy(ka03, detailsDTO);
/* 751 */       detailsDTO.setAka068(ka03.getAka068());
/* 752 */       detailsDTO.setAka052(ka03.getAka052());
/* 753 */       detailsDTO.setAke004(ka03.getAke004());
/* 754 */       detailsDTO.setAaz231(ka03.getAaz231());
/* 755 */       detailsDTO.setAka063(ka03.getAka063());
/* 756 */       detailsDTO.setAke003(ka03.getAke003());
/* 757 */       detailsDTO.setAke001(ka03.getAke001());
/*     */     } else {
/* 759 */       Query query2 = sess
/* 760 */         .createQuery("from Ka02 a where a.ake001='" + eiDTO.getAke001() + "'");
/* 761 */       List<Ka02> Ka02Lst = query2.list();
/* 762 */       if (Ka02Lst.size() != 0) {
/* 763 */         Ka02 ka02 = Ka02Lst.get(0);
/* 764 */         BeanUtil.propertyCopy(ka02, detailsDTO);
/* 765 */         detailsDTO.setAka068(ka02.getAka068());
/* 766 */         detailsDTO.setAka074(ka02.getAka074());
/* 767 */         detailsDTO.setAka052(ka02.getAka052());
/* 768 */         detailsDTO.setAke004(ka02.getAke004());
/* 769 */         detailsDTO.setAka070(ka02.getAka070());
/* 770 */         detailsDTO.setAaz231(ka02.getAaz231());
/* 771 */         detailsDTO.setAka063(ka02.getAka063());
/* 772 */         detailsDTO.setAke003(ka02.getAke003());
/*     */         
/* 774 */         detailsDTO.setAke001(ka02.getAke001());
/*     */       }
/* 776 */       else if (eiDTO.getAke001().length() <= 3) {
/* 777 */         String c = eiDTO.getAke001().trim();
/* 778 */         Query query5 = sess
/* 779 */           .createQuery("from Ka05 a where a.eka007='" + c + "'");
/* 780 */         List<Ka05> Ka05Lst = query5.list();
/* 781 */         Ka05 ka05 = Ka05Lst.get(0);
/*     */         
/* 783 */         BeanUtil.propertyCopy(ka05, detailsDTO);
/* 784 */         detailsDTO.setAaz231(ka05.getEka034());
/* 785 */         detailsDTO.setAka063(ka05.getAka063());
/* 786 */         detailsDTO.setAke003(ka05.getAke003());
/*     */         
/* 788 */         detailsDTO.setAke001(ka05.getEka007());
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/*     */     try {
/* 794 */       CallableStatement proc = sess.connection().prepareCall("{? = call ORAFGETDJXE(?,?,?)}");
/* 795 */       proc.setString(2, eiDTO.getAke001());
/*     */       
/* 797 */       proc.setString(3, "60");
/*     */       
/* 799 */       if (eiDTO.getAae031() == null) {
/* 800 */         eiDTO.getAaa027();
/*     */       }
/* 802 */       Date sqlDate = new Date(DateUtil.parseDate(eiDTO.getAae031()).getTime());
/* 803 */       proc.setDate(4, sqlDate);
/* 804 */       proc.registerOutParameter(1, 8);
/* 805 */       proc.execute();
/* 806 */       Double xe = Double.valueOf(proc.getDouble(1));
/* 807 */       detailsDTO.setDjxe(xe);
/* 808 */     } catch (SQLException e) {
/* 809 */       e.printStackTrace();
/*     */     } 
/*     */     
/*     */     try {
/* 813 */       CallableStatement cs = sess.connection().prepareCall("{? = call ORAFGETZFBLCENTER(?,?,?,?,?,?,?,?,?,? )}");
/*     */       
/* 815 */       cs.setString(2, "30");
/*     */       
/* 817 */       cs.setString(3, "60");
/* 818 */       cs.setString(4, eiDTO.getAka130());
/* 819 */       cs.setString(5, eiDTO.getJbbm());
/* 820 */       cs.setString(6, detailsDTO.getAke003());
/* 821 */       cs.setString(7, detailsDTO.getAke001());
/* 822 */       cs.setDouble(8, DateUtil.strDateToNum(eiDTO.getAae031()).longValue());
/* 823 */       cs.registerOutParameter(1, 8);
/*     */ 
/*     */ 
/*     */       
/* 827 */       cs.registerOutParameter(9, 8);
/* 828 */       cs.registerOutParameter(10, 12);
/*     */       
/* 830 */       cs.registerOutParameter(11, 12);
/* 831 */       cs.execute();
/* 832 */       Double zfbl = Double.valueOf(cs.getDouble(9));
/* 833 */       detailsDTO.setAka065(cs.getString(10));
/*     */       
/* 835 */       String errmsg = cs.getString(11);
/* 836 */       detailsDTO.setAka069(zfbl);
/* 837 */       Double retValue = Double.valueOf(cs.getDouble(1));
/* 838 */     } catch (SQLException e) {
/* 839 */       e.printStackTrace();
/*     */     } 
/* 841 */     return detailsDTO;
/*     */   }
/*     */   public int compare(String alc019, String alc020) throws AppException {
/* 844 */     HBSession sess = HBUtil.getHBSession();
/* 845 */     String hql = "select to_date(:sDate2,'yyyy-mm-dd') -to_date(:sDate1,'yyyy-mm-dd') from dual";
/* 846 */     SQLQuery sQLQuery = sess.createSQLQuery(hql);
/* 847 */     sQLQuery.setString("sDate2", alc019);
/* 848 */     sQLQuery.setString("sDate1", alc020);
/* 849 */     Long days = Long.valueOf(sQLQuery.list().get(0).toString());
/* 850 */     return days.intValue();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public MedFeeReimburseQueryDTO queryChange(String eke009) throws AppException {
/* 856 */     HBSession sess = HBUtil.getHBSession();
/* 857 */     MedFeeReimburseQueryDTO dto = new MedFeeReimburseQueryDTO();
/* 858 */     String hql = "from Kz08 a where a.eke009='" + eke009 + "'";
/* 859 */     Query query = sess.createQuery(hql);
/*     */     
/* 861 */     List<Kz08> list = query.list();
/* 862 */     if (list == null || list.isEmpty()) {
/* 863 */       throw new AppException("鏃犺鍙戠エ淇℃伅 璇锋墜宸ヨ緭鍏ワ紒");
/*     */     }
/*     */     
/* 866 */     Kz08 kz08 = list.get(0);
/* 867 */     BeanUtil.propertyCopy(kz08, dto);
/* 868 */     dto.setEke131s(DateUtil.formatDate(kz08.getEke131()));
/* 869 */     dto.setEke130s(DateUtil.formatDate(kz08.getEke130()));
/*     */     
/* 871 */     hql = "from Kb01 a where a.aaz107='" + dto.getAaz107() + "'";
/* 872 */     query = sess.createQuery(hql);
/* 873 */     Kb01 kb01 = (Kb01)query.uniqueResult();
/* 874 */     if (kb01 == null) {
/* 875 */       throw new AppException("璇ュ尰鐤楀崟浣嶄笉瀛樺湪");
/*     */     }
/* 877 */     dto.setAae044(kb01.getAae044());
/* 878 */     return dto;
/*     */   }
/*     */ 
/*     */   
/*     */   public List<MedFeeReimburseKz09DTO> getKz09Info(String eke009, String aaz107) throws AppException {
/* 883 */     HBSession session = HBUtil.getHBSession();
/* 884 */     Query kz09Query = session.createQuery("from Kz09 a where a.eke009='" + eke009 + "' and a.aaz107='" + aaz107 + "'");
/*     */     
/* 886 */     List<Kz09> kz09List = kz09Query.list();
/* 887 */     List<MedFeeReimburseKz09DTO> dtolst = new ArrayList<MedFeeReimburseKz09DTO>();
/* 888 */     if (kz09List.size() > 0)
/*     */     {
/* 890 */       for (int i = 0; i < kz09List.size(); i++) {
/* 891 */         MedFeeReimburseKz09DTO dto = new MedFeeReimburseKz09DTO();
/* 892 */         CopyIgnoreProperty.copy(kz09List.get(i), dto);
/* 893 */         String hql = "from Ke12 a where a.ake005='" + ((Kz09)kz09List.get(i)).getAke005() + "' and a.aaz107='" + ((Kz09)kz09List.get(i)).getAaz107() + "' and a.ake003='" + ((Kz09)kz09List.get(i)).getAke003() + "'";
/* 894 */         Query query = session.createQuery(hql);
/* 895 */         List<Ke12> ke12List = query.list();
/* 896 */         if (ke12List.size() > 0) {
/* 897 */           for (int j = 0; j < ke12List.size(); j++) {
/* 898 */             Ke12 ke12 = ke12List.get(j);
/* 899 */             dto.setAka063(ke12.getAka063());
/* 900 */             dto.setAke003(ke12.getAke003());
/* 901 */             hql = "from Ka21 a where a.ake001='" + ke12.getAke001() + "' and a.eae020=30";
/* 902 */             query = session.createQuery(hql);
/* 903 */             Ka21 ka21 = (Ka21)query.uniqueResult();
/* 904 */             dto.setAka057(ka21.getAka057());
/* 905 */             dto.setAka065(ka21.getAka065());
/* 906 */             dto.setAkc226(Double.valueOf(Arith.round(Arith.mul(((Kz09)kz09List.get(i)).getAkc226().doubleValue(), ((Kz09)kz09List.get(i)).getEke056().doubleValue()), 2)));
/* 907 */             dto.setAkc228(Double.valueOf(Arith.round(Arith.mul(ka21.getAka057().doubleValue(), ((Kz09)kz09List.get(i)).getAka068().doubleValue()), 2)));
/* 908 */             dtolst.add(dto);
/*     */           } 
/*     */         }
/*     */       } 
/*     */     }
/* 913 */     return dtolst;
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
/*     */   public MedicineSearchCandidateDTO searchMedicine(SearchDTO searchDTO) throws AppException {
/* 925 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 927 */     ArrayList<MedicineBrief> returnList = new ArrayList<MedicineBrief>();
/*     */     
/* 929 */     long totalCount = 0L;
/* 930 */     StringBuffer sb = new StringBuffer();
/* 931 */     HBSession session = HBUtil.getHBSession();
/* 932 */     sb.append("select count(*)   from VCataloglist a where a.id.ala011='1' or a.id.ala011='1' and a.id.aka020 like '%" + searchDTO.getSearchText().toUpperCase() + "%' " + 
/* 933 */         " and rownum<" + 2147483647);
/*     */     
/* 935 */     Query query = session.createQuery(sb.toString());
/* 936 */     totalCount = ((Long)query.uniqueResult()).longValue();
/* 937 */     StringBuffer sbq = new StringBuffer();
/*     */     
/* 939 */     HBSession session1 = HBUtil.getHBSession();
/* 940 */     sbq.append("select a.id.ake001,a.id.ake002,a.id.ake003 ,a.id.aka063 ,a.id.aka020 ,a.id.aka021,a.id.aka065  from VCataloglist a where a.id.ala011='1' and  a.id.aka020 like '%" + searchDTO.getSearchText().toUpperCase() + "%' " + 
/* 941 */         " and rownum<" + 2147483647);
/* 942 */     Query query1 = session.createQuery(sbq.toString());
/* 943 */     query1.setFirstResult(searchDTO.getStart());
/* 944 */     query1.setMaxResults(searchDTO.getLimit());
/* 945 */     List<?> YPList = query1.list();
/* 946 */     if (YPList.size() > 0)
/*     */     {
/* 948 */       for (int i = 0; i < YPList.size(); i++) {
/* 949 */         MedicineBrief mb = new MedicineBrief();
/* 950 */         mb.setAke001((String)((Object[])YPList.get(i))[0]);
/* 951 */         mb.setAke002((String)((Object[])YPList.get(i))[1]);
/*     */         
/* 953 */         mb.setAke003(CodeManager.getValueByCode("AKE003", (String)((Object[])YPList.get(i))[2]));
/* 954 */         mb.setAka063((String)((Object[])YPList.get(i))[3]);
/* 955 */         mb.setAka020((String)((Object[])YPList.get(i))[4]);
/* 956 */         mb.setAka021((String)((Object[])YPList.get(i))[5]);
/*     */         
/* 958 */         mb.setAka065(CodeManager.getValueByCode("AKA065", (String)((Object[])YPList.get(i))[6]));
/* 959 */         returnList.add(mb);
/*     */       } 
/*     */     }
/* 962 */     MedicineSearchCandidateDTO candidate = new MedicineSearchCandidateDTO();
/* 963 */     candidate.setData(returnList);
/* 964 */     candidate.setTotalCount(totalCount);
/* 965 */     return candidate;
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
/*     */   public Double getBuzuBz(String bzlx, String bzcs, Long aae031) throws AppException {
/* 977 */     HBSession sess = HBUtil.getHBSession();
/* 978 */     String hql = "from Lc02 a where upper(a.elc303)=upper('" + bzlx + "') and a.elc306='" + bzcs + 
/* 979 */       "' and a.elc304<=" + (aae031.longValue() / 100L) + " and nvl(a.elc305,'999999')>=" + (aae031.longValue() / 100L);
/*     */     
/* 981 */     Query query = sess.createQuery(hql);
/* 982 */     List<Lc02> list = query.list();
/* 983 */     if (list.size() == 0) {
/* 984 */       throw new AppException("鏈壘鍒颁紮椋熷拰閫斾腑琛ュ姪鍙傛暟");
/*     */     }
/* 986 */     if (list.size() > 1) {
/* 987 */       throw new AppException("鎵惧埌澶氭潯浼欓鍜岄€斾腑琛ュ姪鍙傛暟");
/*     */     }
/* 989 */     return Double.valueOf(((Lc02)list.get(0)).getElc307().longValue());
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\injury\bs\MedFeeReimburseBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
