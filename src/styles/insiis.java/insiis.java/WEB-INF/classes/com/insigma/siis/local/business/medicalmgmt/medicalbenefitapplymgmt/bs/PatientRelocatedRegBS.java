/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.bs.MedicalCommonBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs.CheckRegDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs.HisPatientRelocatedDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs.PatientRelocatedRegDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs.RetCodeDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.entity.Kc41;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.entity.Kc45;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.entity.Kc48;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.entity.Kc49;
/*     */ import com.insigma.siis.local.business.ygzwutil.bs.YgBS;
/*     */ import com.insigma.siis.local.business.ygzwutil.bs.YgDTO;
/*     */ import com.insigma.siis.local.module.task.taskzw20.TaskZw20VS;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.Calendar;
/*     */ import java.util.HashMap;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ import org.hibernate.SQLQuery;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class PatientRelocatedRegBS
/*     */   extends BSSupport
/*     */ {
/*     */   private List<Kc41> kc41List;
/*     */   private Long aaz308;
/*     */   
/*     */   public void invalidRegister(Long aaz267) throws AppException {
/*  41 */     HBSession sess = HBUtil.getHBSession();
/*  42 */     Query query = sess.createQuery("from Kc41 a where a.aae016='1' and a.aaz267=:aaz267");
/*  43 */     query.setLong("aaz267", aaz267.longValue());
/*  44 */     List<Kc41> kc41Lst = query.list();
/*  45 */     Kc41 kc41 = kc41Lst.get(0);
/*  46 */     kc41.setAae016("6");
/*  47 */     kc41.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  48 */     kc41.setAae036(HBUtil.getSysdate());
/*  49 */     sess.update(kc41);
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
/*     */   public void doSave(PatientRelocatedRegDTO prrdto) throws Exception {
/*  62 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/*  64 */     Kc41 kc41 = new Kc41();
/*  65 */     HashMap<Object, Object> tmp = new HashMap<Object, Object>();
/*     */     try {
/*  67 */       tmp = MedicalCommonBS.getQualification1(prrdto.getAac001(), DateUtil.stringToDate(prrdto.getAae030(), "yyyy-MM-dd"));
/*  68 */     } catch (Exception e) {
/*  69 */       throw (AppException)e;
/*     */     } 
/*  71 */     kc41.setAae140((String)tmp.get(Integer.valueOf(1)));
/*  72 */     kc41.setEae020((String)tmp.get(Integer.valueOf(2)));
/*  73 */     prrdto.setAae140(kc41.getAae140());
/*  74 */     prrdto.setEae020(kc41.getEae020());
/*  75 */     CopyIgnoreProperty.copy(prrdto, kc41);
/*  76 */     if (kc41.getAae031() == null) {
/*  77 */       kc41.setAae031(new Long(99999999L));
/*     */     }
/*  79 */     kc41.setAka083(prrdto.getAka083());
/*  80 */     kc41.setAaa027("330400");
/*     */ 
/*     */     
/*  83 */     if (prrdto.getProjid() != null && !"".equals(prrdto.getProjid())) {
/*  84 */       kc41.setAae189(prrdto.getProjid());
/*     */     }
/*     */     
/*  87 */     kc41.setAae127(new Long(DateUtil.dateToString(HBUtil.getSysdate(), "yyyyMMdd")));
/*  88 */     kc41.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  89 */     kc41.setAae036(HBUtil.getSysdate());
/*  90 */     if (prrdto.getFlaglbf() != null && prrdto.getFlaglbf().equals("27")) {
/*  91 */       kc41.setAae016("1");
/*     */     }
/*  93 */     else if (prrdto.getAaz267() != null) {
/*  94 */       kc41.setAae016("4");
/*     */     } else {
/*  96 */       kc41.setAae016("0");
/*     */     } 
/*     */     
/*  99 */     kc41.setEka010("0");
/* 100 */     this.aaz308 = kc41.getAaz308();
/* 101 */     kc41.setAaz267(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ267"))));
/* 102 */     sess.save(kc41);
/*     */     
/* 104 */     Kc45 kc45 = new Kc45();
/* 105 */     CopyIgnoreProperty.copy(prrdto, kc45);
/* 106 */     kc45.setAaz071(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ071"))));
/* 107 */     kc45.setAaz267(kc41.getAaz267());
/* 108 */     kc45.setAaa130(prrdto.getAaa170());
/*     */     
/* 110 */     sess.save(kc45);
/*     */     
/* 112 */     Kc49 kc49 = new Kc49();
/* 113 */     if (prrdto.getAke004_1() != null || prrdto.getAke005_1() != null || 
/* 114 */       !"".equals(prrdto.getAke004_1()) || !"".equals(prrdto.getAke005_1())) {
/* 115 */       kc49.setEkz005(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EKZ005"))));
/* 116 */       kc49.setAaz267(kc45.getAaz267());
/* 117 */       kc49.setAaz071(kc45.getAaz071());
/* 118 */       kc49.setAac001(prrdto.getAac001());
/* 119 */       if (prrdto.getAke004_1() != null)
/* 120 */         kc49.setAae004(prrdto.getAke004_1()); 
/* 121 */       if (prrdto.getAke005_1() != null) {
/* 122 */         kc49.setAae005(prrdto.getAke005_1());
/*     */       }
/* 124 */       sess.save(kc49);
/*     */     } 
/* 126 */     if (prrdto.getAke004_2() != null || prrdto.getAke005_2() != null || 
/* 127 */       !"".equals(prrdto.getAke004_2()) || !"".equals(prrdto.getAke005_2())) {
/* 128 */       Kc49 kc491 = new Kc49();
/* 129 */       kc491.setEkz005(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EKZ005"))));
/* 130 */       kc491.setAaz267(kc45.getAaz267());
/* 131 */       kc491.setAaz071(kc45.getAaz071());
/* 132 */       kc491.setAac001(prrdto.getAac001());
/* 133 */       if (prrdto.getAke004_2() != null)
/* 134 */         kc491.setAae004(prrdto.getAke004_2()); 
/* 135 */       if (prrdto.getAke005_2() != null) {
/* 136 */         kc491.setAae005(prrdto.getAke005_2());
/*     */       }
/* 138 */       sess.save(kc491);
/*     */     } 
/* 140 */     if (prrdto.getAke004_3() != null || prrdto.getAke005_3() != null || 
/* 141 */       !"".equals(prrdto.getAke004_3()) || !"".equals(prrdto.getAke005_3())) {
/* 142 */       Kc49 kc492 = new Kc49();
/* 143 */       kc492.setEkz005(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EKZ005"))));
/* 144 */       kc492.setAaz267(kc45.getAaz267());
/* 145 */       kc492.setAaz071(kc45.getAaz071());
/* 146 */       kc492.setAac001(prrdto.getAac001());
/* 147 */       if (prrdto.getAke004_3() != null)
/* 148 */         kc492.setAae004(prrdto.getAke004_3()); 
/* 149 */       if (prrdto.getAke005_3() != null) {
/* 150 */         kc492.setAae005(prrdto.getAke005_3());
/*     */       }
/* 152 */       sess.save(kc492);
/*     */     } 
/*     */     
/* 155 */     if (prrdto.getAka083() != null && prrdto.getAka083().equals("36")) {
/*     */       return;
/*     */     }
/*     */     
/* 159 */     for (int i = 0; i < 4; i++) {
/* 160 */       Kc48 kc48new = new Kc48();
/* 161 */       kc48new.setAaz071(kc45.getAaz071());
/* 162 */       kc48new.setAaz267(kc45.getAaz267());
/* 163 */       kc48new.setAac001(prrdto.getAac001());
/* 164 */       kc48new.setEkz005(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EKZ005"))));
/*     */       
/* 166 */       try { switch (i)
/*     */         { case 0:
/* 168 */             if (prrdto.getAkb021_1() == null || "".equals(prrdto.getAkb021_1())) {
/*     */               break;
/*     */             }
/* 171 */             kc48new.setAkb021(prrdto.getAkb021_1());
/* 172 */             kc48new.setAaz107(Long.valueOf(Long.parseLong(prrdto.getAkb0201())));
/*     */ 
/*     */           
/*     */           case 1:
/* 176 */             if (prrdto.getAkb021_2() == null || "".equals(prrdto.getAkb021_2())) {
/*     */               break;
/*     */             }
/* 179 */             kc48new.setAkb021(prrdto.getAkb021_2());
/* 180 */             kc48new.setAaz107(Long.valueOf(Long.parseLong(prrdto.getAkb0202())));
/*     */ 
/*     */           
/*     */           case 2:
/* 184 */             if (prrdto.getAkb021_3() == null || "".equals(prrdto.getAkb021_3())) {
/*     */               break;
/*     */             }
/* 187 */             kc48new.setAkb021(prrdto.getAkb021_3());
/*     */             
/* 189 */             kc48new.setAaz107(Long.valueOf(Long.parseLong(prrdto.getAkb0203())));
/*     */ 
/*     */ 
/*     */           
/*     */           case 3:
/* 194 */             if (prrdto.getAkb021_4() == null || "".equals(prrdto.getAkb021_4())) {
/*     */               break;
/*     */             }
/* 197 */             kc48new.setAkb021(prrdto.getAkb021_4());
/*     */             
/* 199 */             kc48new.setAaz107(Long.valueOf(Long.parseLong(prrdto.getAkb0204())));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           default:
/* 207 */             sess.save(kc48new); break; }  }
/*     */       catch (Exception e) { throw new AppException("璇烽€夋嫨瀹氱偣鏈烘瀯绫诲瀷 锛?); }
/*     */     
/* 210 */     }  if (prrdto.getFlaglbf() == null || !prrdto.getFlaglbf().equals("27")) {
/* 211 */       YgBS bs = new YgBS();
/* 212 */       YgDTO ygdto = new YgDTO();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 222 */       if (prrdto.getAka083().equals("31")) {
/* 223 */         ygdto.setFunctionid("4028c72016cc598e0116cc758d0f0002");
/* 224 */         ygdto.setAaa121("K10010");
/*     */       } else {
/* 226 */         ygdto.setFunctionid("7066BB870E3EED0E7CDC6E39200B17C5");
/* 227 */         ygdto.setAaa121("K10015");
/*     */       } 
/* 229 */       ygdto.setAac001(prrdto.getAac001().toString());
/* 230 */       ygdto.setSyncStatus("I");
/* 231 */       ygdto.setSystemid("005");
/* 232 */       ygdto.setFromdata("0");
/* 233 */       ygdto.setEae024("0");
/* 234 */       bs.shouli(ygdto);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {
/* 245 */     HBSession sess = HBUtil.getHBSession();
/* 246 */     if (this.kc41List.size() <= 0) {
/* 247 */       throw new AppException("鏃犲紓鍦板畨缃敵璇蜂簨浠?);
/*     */     }
/* 249 */     Kc41 kc41 = this.kc41List.get(0);
/* 250 */     kc41.setAae014(SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/* 251 */     kc41.setAae015(HBUtil.getSysdate());
/* 252 */     kc41.setAae016("1");
/* 253 */     sess.update(kc41);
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
/*     */   public void doAudit() throws Exception {
/* 281 */     HBSession sess = HBUtil.getHBSession();
/* 282 */     if (this.kc41List.size() <= 0) {
/* 283 */       throw new AppException("鏃犲紓鍦板畨缃敵璇蜂簨浠?);
/*     */     }
/* 285 */     Kc41 kc41 = this.kc41List.get(0);
/* 286 */     kc41.setAae014(SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/* 287 */     kc41.setAae015(HBUtil.getSysdate());
/* 288 */     if (kc41.getAae016().equals("5")) {
/* 289 */       kc41.setAae016("2");
/* 290 */     } else if (kc41.getAae016().equals("4")) {
/* 291 */       kc41.setAae016("1");
/* 292 */       Query query = sess.createQuery("from Kc41 a where a.aae016='6' and a.aac001=" + kc41.getAac001());
/* 293 */       List<Kc41> kc41Lst = query.list();
/* 294 */       Kc41 kc41_1 = kc41Lst.get(0);
/* 295 */       kc41_1.setAae016("2");
/* 296 */       kc41_1.setAae014(SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/* 297 */       kc41_1.setAae015(HBUtil.getSysdate());
/* 298 */       sess.update(kc41_1);
/*     */     } else {
/* 300 */       kc41.setAae016("1");
/*     */     } 
/* 302 */     sess.update(kc41);
/*     */ 
/*     */     
/* 305 */     if (kc41.getAae189() != null && !"".equals(kc41.getAae189())) {
/* 306 */       (new TaskZw20VS()).Bjzw8008(SysUtil.getCacheCurrentUser().getUser().getUsername(), kc41.getAae189(), "10");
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 340 */     YgBS bs = new YgBS();
/* 341 */     YgDTO ygdto = new YgDTO();
/*     */ 
/*     */     
/* 344 */     if (kc41.getAka083().equals("31")) {
/* 345 */       ygdto.setFunctionid("44f036c8cf5bad7340b9c7a8da3168fe");
/* 346 */       ygdto.setAaa121("K10018");
/*     */     } else {
/* 348 */       ygdto.setFunctionid("126e6c41462efa95715f596089cae39a");
/* 349 */       ygdto.setAaa121("K10019");
/*     */     } 
/* 351 */     ygdto.setAac001(kc41.getAac001().toString());
/* 352 */     ygdto.setSyncStatus("U");
/* 353 */     ygdto.setSystemid("005");
/* 354 */     ygdto.setFromdata("0");
/* 355 */     ygdto.setEae024("1");
/* 356 */     bs.banli(ygdto);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void noAudit() throws Exception {
/* 365 */     HBSession sess = HBUtil.getHBSession();
/* 366 */     if (this.kc41List.size() <= 0) {
/* 367 */       throw new AppException("鏃犲紓鍦板畨缃敵璇蜂簨浠?);
/*     */     }
/* 369 */     Kc41 kc41 = this.kc41List.get(0);
/* 370 */     kc41.setAae014(SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/* 371 */     kc41.setAae015(HBUtil.getSysdate());
/* 372 */     if (kc41.getAae016().equals("5")) {
/* 373 */       kc41.setAae016("1");
/* 374 */     } else if (kc41.getAae016().equals("4")) {
/* 375 */       kc41.setAae016("2");
/* 376 */       Query query = sess.createQuery("from Kc41 a where a.aae016='6' and a.aac001=" + kc41.getAac001());
/* 377 */       List<Kc41> kc41Lst = query.list();
/* 378 */       Kc41 kc41_1 = kc41Lst.get(0);
/* 379 */       kc41_1.setAae016("1");
/* 380 */       kc41_1.setAae014(SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/* 381 */       kc41_1.setAae015(HBUtil.getSysdate());
/* 382 */       sess.update(kc41_1);
/*     */     } else {
/* 384 */       kc41.setAae016("2");
/*     */     } 
/* 386 */     sess.update(kc41);
/*     */     
/* 388 */     YgBS bs = new YgBS();
/* 389 */     YgDTO ygdto = new YgDTO();
/*     */ 
/*     */     
/* 392 */     if (kc41.getAka083().equals("31")) {
/* 393 */       ygdto.setFunctionid("44f036c8cf5bad7340b9c7a8da3168fe");
/* 394 */       ygdto.setAaa121("K10018");
/*     */     } else {
/* 396 */       ygdto.setFunctionid("126e6c41462efa95715f596089cae39a");
/* 397 */       ygdto.setAaa121("K10019");
/*     */     } 
/* 399 */     ygdto.setAac001(kc41.getAac001().toString());
/* 400 */     ygdto.setSyncStatus("U");
/* 401 */     ygdto.setSystemid("005");
/* 402 */     ygdto.setFromdata("0");
/* 403 */     ygdto.setEae024("1");
/* 404 */     bs.banli(ygdto);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void load(Long aaz267) throws AppException {
/* 413 */     Query query = HBUtil.getHBSession().createQuery("from Kc41 a where a.aaz267=:aaz267");
/* 414 */     query.setLong("aaz267", aaz267.longValue());
/* 415 */     this.kc41List = query.list();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void doLoad(Long aaz308) throws AppException {
/* 425 */     Query query = HBUtil.getHBSession().createQuery("from Kc41 a where a.aaz308=:aaz308");
/* 426 */     query.setLong("aaz308", aaz308.longValue());
/* 427 */     this.kc41List = query.list();
/*     */   }
/*     */   
/*     */   public Object save() throws AppException {
/* 431 */     return null;
/*     */   }
/*     */   public List<Kc41> getKc41List() {
/* 434 */     return this.kc41List;
/*     */   }
/*     */   public void setKc41List(List<Kc41> kc41List) {
/* 437 */     this.kc41List = kc41List;
/*     */   }
/*     */   public Long getAaz308() {
/* 440 */     return this.aaz308;
/*     */   }
/*     */   public void setAaz308(Long aaz308) {
/* 443 */     this.aaz308 = aaz308;
/*     */   }
/*     */   
/*     */   public Kc41 isTheBody(PatientRelocatedRegDTO prrdto) throws AppException {
/* 447 */     StringBuffer sql = new StringBuffer();
/* 448 */     Long nowDate = DateUtil.sysDateToNum();
/* 449 */     sql.append("from Kc41 a where a.aka083='31' and a.aae016='1' and a.aac001 = " + prrdto.getAac001());
/* 450 */     sql.append(" and (a.aae031 is null or a.aae031 >" + nowDate + ")");
/* 451 */     HBSession sess = HBUtil.getHBSession();
/* 452 */     Query query = sess.createQuery(sql.toString());
/* 453 */     List<?> queryList = query.list();
/* 454 */     if (queryList.size() == 0) {
/* 455 */       return null;
/*     */     }
/* 457 */     Kc41 kc41 = (Kc41)queryList.get(0);
/* 458 */     return kc41;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void goBack(PatientRelocatedRegDTO prrdto) throws Exception {
/* 466 */     StringBuffer sql = new StringBuffer();
/* 467 */     Long nowDate = DateUtil.sysDateToNum();
/* 468 */     sql.append("from Kc41 a where a.aae016='1' and a.aaz267 = " + prrdto.getAaz267());
/* 469 */     HBSession sess = HBUtil.getHBSession();
/* 470 */     Query query = sess.createQuery(sql.toString());
/* 471 */     List<?> queryList = query.list();
/* 472 */     if (queryList.size() == 0) {
/* 473 */       throw new AppException("鏃犲紓鍦板畨缃敵璇蜂簨浠?);
/*     */     }
/* 475 */     Kc41 kc41 = (Kc41)queryList.get(0);
/* 476 */     if (prrdto.getAae031() != null) {
/*     */ 
/*     */       
/* 479 */       kc41.setAae031(nowDate);
/*     */     } else {
/* 481 */       kc41.setAae031(nowDate);
/*     */     } 
/* 483 */     kc41.setAae016("5");
/* 484 */     kc41.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 485 */     kc41.setAae036(HBUtil.getSysdate());
/* 486 */     sess.update(kc41);
/*     */     
/* 488 */     YgBS bs = new YgBS();
/* 489 */     YgDTO ygdto = new YgDTO();
/* 490 */     if (prrdto.getAka083().equals("31")) {
/* 491 */       ygdto.setFunctionid("4028c72016cc598e0116cc758d0f0002");
/* 492 */       ygdto.setAaa121("K10010");
/*     */     } else {
/* 494 */       ygdto.setFunctionid("7066BB870E3EED0E7CDC6E39200B17C5");
/* 495 */       ygdto.setAaa121("K10015");
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 504 */     ygdto.setAac001(prrdto.getAac001().toString());
/* 505 */     ygdto.setSyncStatus("U");
/* 506 */     ygdto.setSystemid("005");
/* 507 */     ygdto.setFromdata("0");
/* 508 */     ygdto.setEae024("1");
/* 509 */     bs.shouli(ygdto);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Kc45 getKc45(PatientRelocatedRegDTO prrdto) throws AppException {
/* 518 */     StringBuffer sql = new StringBuffer();
/* 519 */     sql.append("from Kc45 a where a.aaz267 = " + prrdto.getAaz267());
/* 520 */     HBSession sess = HBUtil.getHBSession();
/* 521 */     Query query = sess.createQuery(sql.toString());
/* 522 */     List<?> queryList = query.list();
/* 523 */     if (queryList.size() == 0) {
/* 524 */       throw new AppException("鏃犲紓鍦板畨缃敵璇稫C45");
/*     */     }
/* 526 */     Kc45 kc45 = (Kc45)queryList.get(0);
/* 527 */     return kc45;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List getKc48(PatientRelocatedRegDTO prrdto) throws AppException {
/* 537 */     StringBuffer sql = new StringBuffer();
/* 538 */     sql.append("from Kc48 a,Kb01 b where a.aaz107=b.aaz107 and a.aaz267 = " + prrdto.getAaz267());
/* 539 */     HBSession sess = HBUtil.getHBSession();
/* 540 */     Query query = sess.createQuery(sql.toString());
/* 541 */     List<?> queryList = query.list();
/* 542 */     queryList.size();
/*     */ 
/*     */     
/* 545 */     return queryList;
/*     */   }
/*     */   public List getKc49(PatientRelocatedRegDTO prrdto) throws AppException {
/* 548 */     StringBuffer sql = new StringBuffer();
/* 549 */     sql.append("from Kc49 a where a.aaz267 = " + prrdto.getAaz267());
/* 550 */     HBSession sess = HBUtil.getHBSession();
/* 551 */     Query query = sess.createQuery(sql.toString());
/* 552 */     List<?> queryList = query.list();
/* 553 */     queryList.size();
/*     */ 
/*     */     
/* 556 */     return queryList;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void update(PatientRelocatedRegDTO prrdto) throws AppException {
/* 565 */     HBSession sess = HBUtil.getHBSession();
/* 566 */     List<Kc45> kc20List = sess.createQuery("from Kc45 a where aaz267=" + prrdto.getAaz267()).list();
/* 567 */     List<Kc41> kc41List = sess.createQuery("from Kc41 a where aaz267=" + prrdto.getAaz267()).list();
/* 568 */     Kc41 kc41 = kc41List.get(0);
/* 569 */     Kc45 kc45 = kc20List.get(0);
/* 570 */     kc41.setAae030(DateUtil.strDateToNum(prrdto.getAae030()));
/* 571 */     if (prrdto.getAae031() == null || prrdto.getAae031().equals("")) {
/* 572 */       kc41.setAae031(Long.valueOf(Long.parseLong("99999999")));
/*     */     } else {
/* 574 */       kc41.setAae031(DateUtil.strDateToNum(prrdto.getAae031()));
/*     */     } 
/* 576 */     kc45.setAae006(prrdto.getAae006());
/* 577 */     kc45.setAae005(prrdto.getAae005());
/*     */     
/* 579 */     kc45.setAaa130(prrdto.getAaa170());
/* 580 */     kc45.setAkc030(prrdto.getAkc030());
/* 581 */     kc45.setAae004(prrdto.getAae004());
/* 582 */     kc45.setAae013(prrdto.getAae013());
/* 583 */     sess.update(kc41);
/* 584 */     sess.update(kc45);
/* 585 */     StringBuffer sql = new StringBuffer();
/* 586 */     sql.append("from Kc48 a where a.aaz267 = " + prrdto.getAaz267());
/* 587 */     Query query = sess.createQuery(sql.toString());
/* 588 */     List<Kc48> kc48List = query.list(); int i;
/* 589 */     for (i = 0; i < kc48List.size(); i++) {
/* 590 */       Kc48 kc48 = kc48List.get(i);
/* 591 */       sess.delete(kc48);
/*     */     } 
/* 593 */     for (i = 0; i < 3; i++) {
/* 594 */       Kc48 kc48 = new Kc48();
/* 595 */       kc48.setEkz005(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EKZ005"))));
/* 596 */       kc48.setAaz071(kc45.getAaz071());
/* 597 */       kc48.setAaz267(kc45.getAaz267());
/* 598 */       kc48.setAac001(prrdto.getAac001());
/* 599 */       switch (i) {
/*     */         case 0:
/* 601 */           if (prrdto.getAkb021_1().equals("") || prrdto.getAkb021_1().equals(null)) {
/*     */             break;
/*     */           }
/* 604 */           kc48.setAkb021(prrdto.getAkb021_1());
/*     */           
/* 606 */           kc48.setAaz107(Long.valueOf(Long.parseLong(prrdto.getAkb0201())));
/*     */ 
/*     */ 
/*     */         
/*     */         case 1:
/* 611 */           if (prrdto.getAkb021_2().equals("") || prrdto.getAkb021_2().equals(null)) {
/*     */             break;
/*     */           }
/* 614 */           kc48.setAkb021(prrdto.getAkb021_2());
/*     */           
/* 616 */           kc48.setAaz107(Long.valueOf(Long.parseLong(prrdto.getAkb0202())));
/*     */ 
/*     */ 
/*     */         
/*     */         case 2:
/* 621 */           if (prrdto.getAkb021_3().equals("") || prrdto.getAkb021_3().equals(null)) {
/*     */             break;
/*     */           }
/* 624 */           kc48.setAkb021(prrdto.getAkb021_3());
/*     */           
/* 626 */           kc48.setAaz107(Long.valueOf(Long.parseLong(prrdto.getAkb0203())));
/*     */ 
/*     */ 
/*     */         
/*     */         case 3:
/* 631 */           if (prrdto.getAkb021_4().equals("") || prrdto.getAkb021_4().equals(null)) {
/*     */             break;
/*     */           }
/* 634 */           kc48.setAkb021(prrdto.getAkb021_4());
/*     */           
/* 636 */           kc48.setAaz107(Long.valueOf(Long.parseLong(prrdto.getAkb0204())));
/*     */ 
/*     */ 
/*     */         
/*     */         default:
/* 641 */           sess.save(kc48);
/*     */           break;
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public HisPatientRelocatedDTO getHisPatientInfo(CheckRegDTO chrDTO) throws AppException {
/* 648 */     HisPatientRelocatedDTO dto = new HisPatientRelocatedDTO();
/* 649 */     StringBuffer sql = new StringBuffer();
/*     */     try {
/* 651 */       MedicalCommonBS.getQualification1(chrDTO.getAac001(), HBUtil.getSysdate());
/* 652 */     } catch (Exception e) {
/* 653 */       if (e instanceof AppException) {
/* 654 */         dto.setFlag("-1");
/*     */       }
/*     */     } 
/* 657 */     sql.append("from Kc41 a,Kc45 b,Sysuser s where a.aka083='" + chrDTO.getAka083() + 
/* 658 */         "' and a.aae016='1' and a.aac001 = " + chrDTO.getAac001() + " and a.aae011=s.username(+)");
/* 659 */     sql.append(" and a.aaz267=b.aaz267 ");
/* 660 */     if ("27".equals(chrDTO.getFlaglbf())) {
/* 661 */       sql = sql.append(" and a.eae020='27' ");
/*     */     }
/* 663 */     else if (!chrDTO.getAka083().equals("31") && !chrDTO.getAka083().equals("36")) {
/*     */       
/* 665 */       sql = sql.append(" and a.eae020!='27' ");
/*     */     } 
/*     */     
/* 668 */     HBSession sess = HBUtil.getHBSession();
/* 669 */     Query query = sess.createQuery(sql.toString());
/* 670 */     List<?> queryList = query.list();
/* 671 */     if (queryList.size() != 0)
/*     */     {
/*     */       
/* 674 */       dto.setHisPatientRelocatedList(queryList);
/*     */     }
/* 676 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public HisPatientRelocatedDTO getHisPatientVerifyInfo(CheckRegDTO chrDTO) throws AppException {
/* 683 */     HisPatientRelocatedDTO dto = new HisPatientRelocatedDTO();
/* 684 */     StringBuffer sql = new StringBuffer();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 692 */     if (chrDTO.getAac001().longValue() == -1L) {
/* 693 */       sql.append("from Kc41 a,Kc45 b,Sysuser s,Ac01 d where a.aka083='" + chrDTO.getAka083() + 
/* 694 */           "' and a.aae016 in ('0','4','5') and a.aae011=s.username(+) and a.aac001=d.aac001");
/*     */     } else {
/* 696 */       sql.append("from Kc41 a,Kc45 b,Sysuser s,Ac01 d where a.aka083='" + chrDTO.getAka083() + 
/* 697 */           "' and a.aae016 in ('0','4','5') and a.aac001 = " + chrDTO.getAac001() + 
/* 698 */           " and a.aae011=s.username(+) and a.aac001=d.aac001");
/*     */     } 
/* 700 */     sql.append(" and a.aaz267=b.aaz267 ");
/* 701 */     if ("27".equals(chrDTO.getFlaglbf())) {
/* 702 */       sql = sql.append(" and a.eae020='27' ");
/*     */     }
/* 704 */     else if (!chrDTO.getAka083().equals("31") && !chrDTO.getAka083().equals("34")) {
/*     */       
/* 706 */       sql = sql.append(" and a.eae020!='27' ");
/*     */     } 
/*     */     
/* 709 */     HBSession sess = HBUtil.getHBSession();
/* 710 */     Query query = sess.createQuery(sql.toString());
/* 711 */     List<?> queryList = query.list();
/* 712 */     if (queryList.size() != 0)
/*     */     {
/*     */       
/* 715 */       dto.setHisPatientRelocatedList(queryList);
/*     */     }
/* 717 */     return dto;
/*     */   }
/*     */   
/*     */   public RetCodeDTO checkPatRelReg(CheckRegDTO chrDTO) throws AppException {
/* 721 */     HBSession sess = HBUtil.getHBSession();
/*     */ 
/*     */     
/* 724 */     String sql = new String();
/* 725 */     String sql1 = new String();
/* 726 */     String sql2 = new String();
/* 727 */     String sql3 = new String();
/* 728 */     RetCodeDTO dto = new RetCodeDTO();
/* 729 */     if ("27".equals(chrDTO.getFlaglbf())) {
/* 730 */       dto.setLbfflag(checklbf(chrDTO.getAae030(), chrDTO.getAac001(), chrDTO.getEae020()));
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 740 */     if (chrDTO.getAaz267() != null && !chrDTO.getAaz267().equals(""))
/*     */     {
/*     */       
/* 743 */       sql = String.valueOf(sql) + " and a.aaz267<>" + chrDTO.getAaz267() + " ";
/*     */     }
/*     */ 
/*     */     
/* 747 */     if (!"".equals(chrDTO.getAaz294()) && chrDTO.getAaz294() != null) {
/* 748 */       sql = String.valueOf(sql) + " and exists(select b.aaz267 from Kc42 b where b.aaz267=a.aaz267 and b.aaz294=" + chrDTO.getAaz294() + ") ";
/*     */     }
/* 750 */     if (chrDTO.getAae031() == null || chrDTO.getAae031().equals("")) {
/* 751 */       chrDTO.setAae031("99999999");
/*     */     }
/*     */     
/* 754 */     sql1 = " and a.aac001=" + chrDTO.getAac001() + sql;
/* 755 */     sql1 = String.valueOf(sql1) + " and a.aae031>= " + chrDTO.getAae030();
/* 756 */     sql1 = String.valueOf(sql1) + " and a.aae030<=" + chrDTO.getAae030();
/* 757 */     Query queryList1 = sess.createQuery("select count(*)from Kc41 a where a.aka083='" + chrDTO.getAka083() + "' and a.aae140='20' and a.aae016='1' " + sql1);
/* 758 */     long l = ((Long)queryList1.uniqueResult()).longValue();
/* 759 */     sql3 = " and a.aac001=" + chrDTO.getAac001() + sql;
/* 760 */     sql3 = String.valueOf(sql3) + " and a.aae031<= " + chrDTO.getAae031();
/* 761 */     sql3 = String.valueOf(sql3) + " and a.aae030>=" + chrDTO.getAae030();
/* 762 */     Query queryList3 = sess.createQuery("select count(*)from Kc41 a where a.aka083='" + chrDTO.getAka083() + "' and a.aae140='20' and a.aae016='1' " + sql3);
/* 763 */     l = ((Long)queryList3.uniqueResult()).longValue() + l;
/* 764 */     sql2 = " and a.aac001=" + chrDTO.getAac001() + sql;
/* 765 */     sql2 = String.valueOf(sql2) + " and a.aae031>=" + chrDTO.getAae031();
/* 766 */     sql2 = String.valueOf(sql2) + " and a.aae030<=" + chrDTO.getAae031();
/* 767 */     Query queryList2 = sess.createQuery("select count(*)from Kc41 a where a.aka083='" + chrDTO.getAka083() + "' and a.aae140='20' and a.aae016='1' " + sql2);
/* 768 */     long l1 = ((Long)queryList2.uniqueResult()).longValue() + l;
/* 769 */     dto.setL1(Long.valueOf(l1));
/* 770 */     return dto;
/*     */   }
/*     */   
/*     */   public Long checklbf(String aae030, Long aac001, String eae020) throws AppException {
/* 774 */     HBSession sess = HBUtil.getHBSession();
/* 775 */     SQLQuery sQLQuery = sess.createSQLQuery(
/* 776 */         "select count(1) from kc51 where aac001=" + aac001 + " and aae100='1' and eae020='" + eae020 + "'" + 
/* 777 */         " and((aae030<=" + aae030 + " and nvl(aae031,99999999)>=" + aae030 + ") " + 
/* 778 */         "or (aae030<=to_char(sysdate,'yyyymmdd') and nvl(aae031,99999999)>=to_char(sysdate,'yyyymmdd')))");
/* 779 */     return Long.valueOf(sQLQuery.list().get(0).toString());
/*     */   }
/*     */   
/*     */   public String getEffectAae030(String aae030) throws AppException {
/* 783 */     Calendar cal = Calendar.getInstance();
/* 784 */     cal.setTime(DateUtil.stringToDate(aae030, "yyyy-MM-dd"));
/* 785 */     cal.add(2, 3);
/* 786 */     cal.getTime();
/* 787 */     String s = DateUtil.dateToString(cal.getTime(), "yyyy-MM-dd");
/* 788 */     return s;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\medicalbenefitapplymgmt\bs\PatientRelocatedRegBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
