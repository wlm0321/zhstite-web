/*     */ package WEB.com.insigma.siis.local.business.suburbiamgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.SaveOrgInsDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitConfirmItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitPayBS;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60Id;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac61;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac72;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac73;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac73Id;
/*     */ import com.insigma.siis.local.business.oldage.bs.OldAgeArchivesAlterEventBS;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.Benfitconfirm222SaveDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.IcncDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.JubaoResignMonthRegBS;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.ListDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.OldBenfitconfirmBS;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.OldBenfitconfirmDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.entity.Icn1;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.entity.Icn2;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.entity.Icn2Id;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.entity.Icn8;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.entity.Icnc;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.text.DecimalFormat;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Date;
/*     */ import java.util.HashSet;
/*     */ import java.util.List;
/*     */ import java.util.Set;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class BenfitconfirmResignAgainBS
/*     */   extends BSSupport
/*     */ {
/*     */   private List<BenefitConfirmItemDTO> items;
/*     */   private Benfitconfirm222SaveDTO savedto;
/*     */   
/*     */   public List<BenefitConfirmItemDTO> getItems() {
/*  53 */     return this.items;
/*     */   }
/*     */   
/*     */   public void setItems(List<BenefitConfirmItemDTO> items) {
/*  57 */     this.items = items;
/*     */   }
/*     */   
/*     */   public Benfitconfirm222SaveDTO getSavedto() {
/*  61 */     return this.savedto;
/*     */   }
/*     */   
/*     */   public void setSavedto(Benfitconfirm222SaveDTO savedto) {
/*  65 */     this.savedto = savedto;
/*     */   }
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/*  69 */     HBSession sess = HBUtil.getHBSession();
/*     */ 
/*     */     
/*  72 */     String hql1 = "from Icn1 a where a.aaz308=:aaz308";
/*  73 */     Query query1 = sess.createQuery(hql1);
/*  74 */     query1.setLong("aaz308", aaz308.longValue());
/*  75 */     Icn1 icn1 = (Icn1)query1.uniqueResult();
/*  76 */     Ac72 ac72 = (Ac72)sess.load(Ac72.class, aaz308);
/*     */     
/*  78 */     this.savedto = new Benfitconfirm222SaveDTO();
/*     */ 
/*     */ 
/*     */     
/*  82 */     CopyEventBeanExtends.copy(icn1, this.savedto);
/*  83 */     CopyEventBeanExtends.copy(ac72, this.savedto);
/*     */     
/*  85 */     String hql = "from Ac73 ac where ac.id.aaz308=:aaz308";
/*  86 */     Query query = sess.createQuery(hql);
/*  87 */     query.setLong("aaz308", aaz308.longValue());
/*  88 */     List<Ac73> list = query.list();
/*  89 */     this.items = new ArrayList<BenefitConfirmItemDTO>();
/*  90 */     for (Ac73 a : list) {
/*  91 */       BenefitConfirmItemDTO dto = new BenefitConfirmItemDTO();
/*  92 */       dto.setAaz308(a.getId().getAaz308());
/*  93 */       dto.setAaa036(a.getId().getAaa036());
/*  94 */       dto.setAae019(a.getAae019());
/*  95 */       this.items.add(dto);
/*     */     } 
/*     */   }
/*     */   
/*     */   public void audit() throws AppException {
/* 100 */     HBSession sess = HBUtil.getHBSession();
/* 101 */     Long eae007 = null;
/* 102 */     String hql = "from Ac60 ac where ac.id.aac001=:aac001 and ac.id.eae003='12'";
/* 103 */     Query query = sess.createQuery(hql);
/* 104 */     query.setLong("aac001", this.savedto.getAac001().longValue());
/* 105 */     Ac60 ac60 = (Ac60)query.uniqueResult();
/* 106 */     if (ac60 == null) {
/* 107 */       ac60 = new Ac60();
/* 108 */       BeanUtil.propertyCopy(this.savedto, ac60);
/* 109 */       Ac60Id id = new Ac60Id();
/* 110 */       id.setAac001(this.savedto.getAac001());
/* 111 */       id.setEae003("12");
/* 112 */       ac60.setId(id);
/* 113 */       ac60.setAaz001(this.savedto.getAae199());
/* 114 */       ac60.setAae116("0");
/*     */       
/* 116 */       sess.save(ac60);
/*     */     } else {
/* 118 */       eae007 = ac60.getEae007();
/* 119 */       BeanUtil.propertyCopy(this.savedto, ac60);
/* 120 */       Ac60Id id = new Ac60Id();
/* 121 */       id.setAac001(this.savedto.getAac001());
/* 122 */       id.setEae003("12");
/* 123 */       ac60.setId(id);
/* 124 */       ac60.setAaz001(this.savedto.getAae199());
/* 125 */       ac60.setAae116("0");
/*     */ 
/*     */       
/* 128 */       ac60.setEae007(eae007);
/* 129 */       sess.update(ac60);
/*     */     } 
/*     */     
/* 132 */     hql = "from Icn2 a where a.id.aac001=:aac001 and a.id.aae140='12'";
/* 133 */     query = sess.createQuery(hql);
/* 134 */     query.setLong("aac001", this.savedto.getAac001().longValue());
/* 135 */     Icn2 icn2 = (Icn2)query.uniqueResult();
/* 136 */     if (icn2 == null) {
/* 137 */       icn2 = new Icn2();
/* 138 */       BeanUtil.propertyCopy(this.savedto, icn2);
/* 139 */       Icn2Id icn2id = new Icn2Id();
/* 140 */       icn2id.setAac001(this.savedto.getAac001());
/* 141 */       icn2id.setAae140(this.savedto.getAae140());
/* 142 */       icn2.setId(icn2id);
/* 143 */       sess.save(icn2);
/*     */     } else {
/* 145 */       Date aic162 = icn2.getAic162();
/* 146 */       BeanUtil.propertyCopy(this.savedto, icn2);
/* 147 */       Icn2Id icn2id = new Icn2Id();
/* 148 */       icn2id.setAac001(this.savedto.getAac001());
/* 149 */       icn2id.setAae140(this.savedto.getAae140());
/* 150 */       icn2.setAic162(aic162);
/* 151 */       icn2.setId(icn2id);
/* 152 */       sess.update(icn2);
/*     */     } 
/*     */ 
/*     */     
/* 156 */     hql = "from Ac61 ac where ac.aac001=:aac001 and ac.aaa036 in (select a.aaa036 from Aa17 a where a.eae003='12')";
/* 157 */     query = sess.createQuery(hql);
/* 158 */     query.setLong("aac001", this.savedto.getAac001().longValue());
/* 159 */     List<Ac61> list = query.list();
/* 160 */     if (list != null && !list.isEmpty()) {
/* 161 */       for (Ac61 a : list) {
/* 162 */         sess.delete(a);
/*     */       }
/*     */     }
/* 165 */     sess.flush();
/*     */     
/* 167 */     for (BenefitConfirmItemDTO dto : this.items) {
/* 168 */       Ac61 ac61 = new Ac61();
/* 169 */       ac61.setAaz179(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ179"))));
/* 170 */       ac61.setAac001(this.savedto.getAac001());
/* 171 */       ac61.setAaa036(dto.getAaa036());
/* 172 */       ac61.setAae019(dto.getAae019());
/* 173 */       if (dto.getAaa036().equals("122904") || 
/* 174 */         dto.getAaa036().equals("122609") || 
/* 175 */         dto.getAaa036().equals("122901") || 
/* 176 */         dto.getAaa036().equals("122902") || 
/* 177 */         dto.getAaa036().equals("122903")) {
/*     */         
/* 179 */         ac61.setAae041(Long.valueOf(this.savedto.getEae007()));
/*     */       } else {
/* 181 */         ac61.setAae041(eae007);
/*     */       } 
/*     */       
/* 184 */       sess.save(ac61);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public OldBenfitconfirmDTO searchperson(Long aac001) throws AppException {
/* 194 */     OldBenfitconfirmDTO dto = new OldBenfitconfirmDTO();
/* 195 */     HBSession sess = HBUtil.getHBSession();
/* 196 */     String hql = "from Ac20 a where a.aac001=:aac001 and a.aae140='12' ";
/* 197 */     Query query = sess.createQuery(hql);
/* 198 */     query.setLong("aac001", aac001.longValue());
/* 199 */     Ac20 ac20 = (Ac20)query.uniqueResult();
/* 200 */     if (ac20 != null) {
/* 201 */       CopyIgnoreProperty.copy(ac20, dto);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 206 */     String hql1 = " from Ac60 a where a.id.aac001=:aac001 and a.id.eae003='12' ";
/* 207 */     Query query1 = sess.createQuery(hql1);
/* 208 */     query1.setLong("aac001", aac001.longValue());
/* 209 */     Ac60 ac60 = (Ac60)query1.uniqueResult();
/*     */     
/* 211 */     if (ac60 == null) {
/* 212 */       throw new AppException("璇ヤ汉鏈€€浼?);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 217 */     if (ac60 != null) {
/* 218 */       CopyIgnoreProperty.copy(ac60, dto);
/* 219 */       OldAgeArchivesAlterEventBS orgInfoPublicBS = new OldAgeArchivesAlterEventBS();
/* 220 */       SaveOrgInsDTO orgInfoPublicDTO = orgInfoPublicBS.getInfoByAaz001(ac60.getAaz001());
/* 221 */       dto.setAab001(orgInfoPublicDTO.getAab001());
/* 222 */       dto.setAab004(orgInfoPublicDTO.getAab004());
/*     */     } 
/*     */     
/* 225 */     String hql2 = " from Icn2 a where a.id.aac001=:aac001";
/* 226 */     Query query2 = sess.createQuery(hql2);
/* 227 */     query2.setLong("aac001", aac001.longValue());
/* 228 */     Icn2 icn2 = (Icn2)query2.uniqueResult();
/* 229 */     if (icn2 != null) {
/* 230 */       CopyIgnoreProperty.copy(icn2, dto);
/* 231 */       dto.setAic162t(Long.valueOf(DateUtil.getYM(icn2.getAic162()).intValue()));
/* 232 */       dto.setAic162(DateUtil.compactStringToDate((new SysCal()).getPjym() + "01"));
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
/* 254 */     return dto;
/*     */   }
/*     */   
/*     */   public List<IcncDTO> searchresignperson(Long aac001) throws AppException {
/* 258 */     HBSession sess = HBUtil.getHBSession();
/* 259 */     List<IcncDTO> dtolist = new ArrayList<IcncDTO>();
/*     */ 
/*     */ 
/*     */     
/* 263 */     String hql2 = "from Icnc ac where ac.aac001=:aac001 ";
/* 264 */     Query query2 = sess.createQuery(hql2);
/* 265 */     query2.setLong("aac001", aac001.longValue());
/* 266 */     List<Icnc> list_Icnc = query2.list();
/* 267 */     if (list_Icnc.isEmpty()) {
/* 268 */       throw new AppException("璇ヤ汉鍛樺湪寰佺即鏃犲弬鍔犲悇绫诲伐浣滄椂闂存锛岃鍏堝綍鍏ワ紒");
/*     */     }
/*     */     
/* 271 */     for (int i = 0; i < list_Icnc.size(); i++) {
/* 272 */       IcncDTO icncdto = new IcncDTO();
/* 273 */       CopyIgnoreProperty.copy(list_Icnc.get(i), icncdto);
/* 274 */       dtolist.add(icncdto);
/*     */     } 
/*     */ 
/*     */     
/* 278 */     JubaoResignMonthRegBS bs = new JubaoResignMonthRegBS();
/* 279 */     bs.updateYear(aac001);
/* 280 */     sess.flush();
/*     */     
/* 282 */     dtolist.clear();
/* 283 */     hql2 = "from Icnc ac where ac.aac001=:aac001 ";
/* 284 */     query2 = sess.createQuery(hql2);
/* 285 */     query2.setLong("aac001", aac001.longValue());
/* 286 */     list_Icnc = query2.list();
/* 287 */     if (list_Icnc.isEmpty()) {
/* 288 */       throw new AppException("璇ヤ汉鍛樺湪寰佺即鏃犲弬鍔犲悇绫诲伐浣滄椂闂存锛岃鍏堝綍鍏ワ紒");
/*     */     }
/* 290 */     for (int j = 0; j < list_Icnc.size(); j++) {
/* 291 */       IcncDTO icncdto = new IcncDTO();
/* 292 */       CopyIgnoreProperty.copy(list_Icnc.get(j), icncdto);
/* 293 */       dtolist.add(icncdto);
/*     */     } 
/*     */ 
/*     */     
/* 297 */     hql2 = "from Icn8 ac where ac.id.aac001=:aac001 ";
/* 298 */     query2 = sess.createQuery(hql2);
/* 299 */     query2.setLong("aac001", aac001.longValue());
/* 300 */     List<Icn8> list_Icn8 = query2.list();
/* 301 */     for (Icn8 icn8 : list_Icn8) {
/* 302 */       IcncDTO icncdto = new IcncDTO();
/* 303 */       CopyIgnoreProperty.copy(icn8, icncdto);
/* 304 */       icncdto.setAae007(icn8.getId().getAae007());
/* 305 */       icncdto.setAae008(icn8.getId().getAae008());
/* 306 */       icncdto.setEnc001(icn8.getId().getEnc001());
/* 307 */       dtolist.add(icncdto);
/*     */     } 
/*     */     
/* 310 */     return dtolist;
/*     */   }
/*     */   public OldBenfitconfirmDTO calculateBenefit(Long aac001, Long eae007, String aac013, String enc010, Long aae201) throws AppException {
/* 313 */     OldBenfitconfirmDTO dto = new OldBenfitconfirmDTO();
/*     */     
/* 315 */     SysCal syscal = new SysCal();
/*     */ 
/*     */     
/* 318 */     HBSession sess = HBUtil.getHBSession();
/* 319 */     Set<Long> dtolist = new HashSet<Long>();
/* 320 */     String hql2 = "from Icnc ac where ac.aac001=:aac001 ";
/* 321 */     Query query2 = sess.createQuery(hql2);
/* 322 */     query2.setLong("aac001", aac001.longValue());
/* 323 */     List<Icnc> list_Icnc = query2.list();
/*     */     
/* 325 */     Long year_tzzys = Long.valueOf(0L);
/* 326 */     Long Year = Long.valueOf(0L);
/* 327 */     for (int i = 0; i < list_Icnc.size(); i++) {
/* 328 */       Year = Long.valueOf(((Icnc)list_Icnc.get(i)).getAae010().longValue() + Year.longValue());
/* 329 */       year_tzzys = Long.valueOf(year_tzzys.longValue() + ((Icnc)list_Icnc.get(i)).getAae009().longValue());
/*     */       
/* 331 */       Integer start = Integer.valueOf(((Icnc)list_Icnc.get(i)).getAae007().intValue());
/* 332 */       Integer end = Integer.valueOf(((Icnc)list_Icnc.get(i)).getAae008().intValue());
/* 333 */       for (int m = start.intValue(); m <= end.intValue(); m = DateUtil.addMonths(m, 1)) {
/* 334 */         dtolist.add(new Long(m));
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/* 339 */     if (eae007.longValue() < 201201L) {
/* 340 */       eae007 = Long.valueOf(201201L);
/*     */     }
/*     */ 
/*     */     
/* 344 */     Double year_tzznf = Double.valueOf(Year.doubleValue());
/*     */     
/* 346 */     Long aac006 = null;
/* 347 */     OldBenfitconfirmBS bs1 = new OldBenfitconfirmBS();
/* 348 */     aac006 = bs1.findaac006(aac001);
/* 349 */     if (aac006.longValue() < 19510101L) {
/* 350 */       dto.setEnc002(Double.valueOf(1145.0D * year_tzznf.doubleValue()));
/* 351 */       dto.setEnc004(Double.valueOf(260.7D * year_tzznf.doubleValue()));
/* 352 */     } else if (aac006.longValue() >= 19510101L && aac006.longValue() <= 19511231L) {
/* 353 */       dto.setEnc002(Double.valueOf(1235.0D * year_tzznf.doubleValue()));
/* 354 */       dto.setEnc004(Double.valueOf(285.25D * year_tzznf.doubleValue()));
/* 355 */     } else if (aac006.longValue() >= 19520101L && aac006.longValue() <= 19521231L) {
/* 356 */       dto.setEnc002(Double.valueOf(Arith.mul(1355.0D, year_tzznf.doubleValue())));
/* 357 */       dto.setEnc004(Double.valueOf(Arith.mul(317.0D, year_tzznf.doubleValue())));
/* 358 */     } else if (aac006.longValue() >= 19530101L && aac006.longValue() <= 19531231L) {
/* 359 */       dto.setEnc002(Double.valueOf(Arith.mul(1512.5D, year_tzznf.doubleValue())));
/* 360 */       dto.setEnc004(Double.valueOf(Arith.mul(358.75D, year_tzznf.doubleValue())));
/* 361 */     } else if (aac006.longValue() >= 19540101L && aac006.longValue() <= 19551231L) {
/* 362 */       dto.setEnc002(Double.valueOf(Arith.mul(1700.0D, Year.longValue())));
/* 363 */       dto.setEnc004(Double.valueOf(Arith.mul(401.25D, Year.longValue())));
/*     */     } else {
/* 365 */       dto.setEnc002(Double.valueOf(Arith.mul(1800.0D, Year.longValue())));
/* 366 */       dto.setEnc004(Double.valueOf(Arith.mul(395.0D, Year.longValue())));
/*     */     } 
/* 368 */     dto.setAac022(Long.valueOf(Year.longValue()));
/*     */ 
/*     */     
/* 371 */     OldBenfitconfirmBS oldbs = new OldBenfitconfirmBS();
/* 372 */     Integer month1 = Integer.valueOf(139);
/*     */     
/* 374 */     month1 = oldbs.findperson_age(aac001, eae007);
/*     */ 
/*     */     
/* 377 */     Long now_time = (new SysCal()).getPyym();
/* 378 */     List<ListDTO> list = new ArrayList<ListDTO>();
/*     */     
/* 380 */     ListDTO listdto = new ListDTO();
/* 381 */     listdto.setAaa036("122901");
/* 382 */     listdto.setAae019(Double.valueOf(Arith.div(dto.getEnc002().doubleValue(), month1.intValue(), 2)));
/* 383 */     listdto.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), Arith.div(dto.getEnc002().doubleValue(), month1.intValue(), 2))));
/* 384 */     listdto.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/* 385 */     list.add(listdto);
/*     */ 
/*     */ 
/*     */     
/* 389 */     ListDTO listdto1 = new ListDTO();
/* 390 */     listdto1.setAaa036("122902");
/* 391 */     listdto1.setAae019(Double.valueOf(Arith.div(dto.getEnc004().doubleValue(), month1.intValue(), 2)));
/* 392 */     listdto1.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), Arith.div(dto.getEnc004().doubleValue(), month1.intValue(), 2))));
/* 393 */     listdto1.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/* 394 */     list.add(listdto1);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 399 */     Query query = sess.createQuery("from Icn8 a where a.id.aac001=:aac001");
/* 400 */     query.setLong("aac001", aac001.longValue());
/* 401 */     List<Icn8> list_Icn8 = query.list();
/*     */     
/* 403 */     Set<Long> dtolist222 = new HashSet<Long>();
/* 404 */     for (int j = 0; j < list_Icn8.size(); j++) {
/* 405 */       Integer start = Integer.valueOf(((Icn8)list_Icn8.get(j)).getId().getAae007().intValue());
/* 406 */       Integer end = Integer.valueOf(((Icn8)list_Icn8.get(j)).getId().getAae008().intValue());
/* 407 */       for (int m = start.intValue(); m <= end.intValue(); m = DateUtil.addMonths(m, 1)) {
/* 408 */         dtolist.add(new Long(m));
/* 409 */         dtolist222.add(new Long(m));
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 416 */     Double year_zs = Double.valueOf(Math.ceil(dtolist.size() / 12.0D));
/* 417 */     Double year_222 = Double.valueOf(Math.ceil(dtolist222.size() / 12.0D));
/* 418 */     Long year_pay = Long.valueOf(year_zs.longValue() + aae201.longValue());
/*     */     
/* 420 */     if (year_pay.longValue() >= 44L) {
/* 421 */       year_pay = new Long(44L);
/*     */     }
/*     */     
/* 424 */     Long pay = null;
/*     */     
/* 426 */     if (year_pay.longValue() < 6L) {
/* 427 */       pay = Long.valueOf(year_pay.longValue() * 1L);
/*     */     }
/* 429 */     else if (6L <= year_pay.longValue() && year_pay.longValue() < 11L) {
/*     */       
/* 431 */       pay = Long.valueOf(5L + (year_pay.longValue() - 5L) * 2L);
/*     */     }
/* 433 */     else if (year_pay.longValue() >= 11L) {
/* 434 */       pay = Long.valueOf(15L + (year_pay.longValue() - 10L) * 3L);
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 443 */     String hql3 = "from Ac61 ac where ac.aac001=:aac001 and ac.aaa036 in ('120004','121011','122501','122505','122599','122600')";
/* 444 */     Query query3 = sess.createQuery(hql3);
/* 445 */     query3.setLong("aac001", aac001.longValue());
/* 446 */     List<Ac61> list_ac61 = query3.list();
/* 447 */     Double jfnxylj = Double.valueOf(pay.doubleValue());
/*     */     
/* 449 */     for (Ac61 ac61 : list_ac61) {
/* 450 */       jfnxylj = Double.valueOf(jfnxylj.doubleValue() - ac61.getAae019().doubleValue());
/*     */     }
/*     */     
/* 453 */     ListDTO listdto3 = new ListDTO();
/* 454 */     listdto3.setAaa036("122903");
/* 455 */     listdto3.setAae019(Double.valueOf(jfnxylj.doubleValue()));
/* 456 */     listdto3.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), jfnxylj.doubleValue())));
/* 457 */     listdto3.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/* 458 */     list.add(listdto3);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 464 */     String hql4 = "from Ac61 ac where ac.aac001=:aac001 and ac.aaa036 in ('121923','122504','122601','122602')";
/* 465 */     Query query4 = sess.createQuery(hql4);
/* 466 */     query4.setLong("aac001", aac001.longValue());
/* 467 */     list_ac61 = query4.list();
/* 468 */     Double jfnxybt = Double.valueOf(Arith.mul(year_pay.longValue(), 3.0D));
/* 469 */     for (Ac61 ac61 : list_ac61) {
/* 470 */       jfnxybt = Double.valueOf(jfnxybt.doubleValue() - ac61.getAae019().doubleValue());
/*     */     }
/* 472 */     ListDTO listdto5 = new ListDTO();
/* 473 */     listdto5.setAaa036("122609");
/* 474 */     listdto5.setAae019(jfnxybt);
/* 475 */     listdto5.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), jfnxybt.doubleValue())));
/* 476 */     listdto5.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/* 477 */     list.add(listdto5);
/*     */ 
/*     */ 
/*     */     
/* 481 */     hql3 = "from Ac61 ac where ac.aac001=:aac001 and ac.aaa036 in (select a.aaa036 from Aa17 a where a.eae003='12')";
/* 482 */     query3 = sess.createQuery(hql3);
/* 483 */     query3.setLong("aac001", aac001.longValue());
/* 484 */     list_ac61 = query3.list();
/*     */     
/* 486 */     BenefitItemDTO benefitItemDTO = null;
/* 487 */     Double aa = Double.valueOf(0.0D);
/* 488 */     Double eic009 = Double.valueOf(0.0D);
/*     */     
/* 490 */     for (Ac61 ac61 : list_ac61) {
/* 491 */       int m = 0;
/* 492 */       for (ListDTO dto12 : list) {
/* 493 */         if (dto12.getAaa036().equals(ac61.getAaa036())) {
/* 494 */           m = 1;
/* 495 */           dto12.setAae019old(ac61.getAae019());
/*     */           break;
/*     */         } 
/*     */       } 
/* 499 */       if (m == 1) {
/*     */         continue;
/*     */       }
/* 502 */       ListDTO dto9 = new ListDTO();
/* 503 */       if (ac61.getAae041().longValue() <= now_time.intValue() && ac61.getAae041() != null && (
/* 504 */         ac61.getAae042() == null || ac61.getAae042().longValue() >= now_time.intValue())) {
/* 505 */         BeanUtil.propertyCopy(ac61, dto9);
/* 506 */         dto9.setAae019old(ac61.getAae019());
/* 507 */         benefitItemDTO = BenefitPayBS.getFixBenefitItem(dto9.getAaa036());
/* 508 */         dto9.setAaa037(benefitItemDTO.getAaa037());
/* 509 */         aa = Double.valueOf(aa.doubleValue() + ac61.getAae019().doubleValue());
/*     */       } 
/*     */ 
/*     */       
/* 513 */       if (dto9.getAaa036() != null) {
/* 514 */         list.add(dto9);
/*     */       }
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 522 */     Double money = Double.valueOf(0.0D);
/* 523 */     Double cal = Double.valueOf(0.0D);
/* 524 */     Double cal_old = Double.valueOf(0.0D); int k;
/* 525 */     for (k = 0; k < list.size(); k++) {
/*     */       
/* 527 */       Query aa17Query = 
/* 528 */         HBUtil.getHBSession()
/* 529 */         .createQuery(
/* 530 */           "select t.aaa037 from Aa17 t where aae140='12' and aaa036=:aaa036");
/* 531 */       aa17Query.setString("aaa036", ((ListDTO)list.get(k)).getAaa036());
/* 532 */       String aaa037 = (String)aa17Query.uniqueResult();
/* 533 */       ((ListDTO)list.get(k)).setAaa037(aaa037);
/* 534 */       if (!((ListDTO)list.get(k)).getAaa036().equals("122904")) {
/* 535 */         money = Double.valueOf(((ListDTO)list.get(k)).getAae019().doubleValue() + money.doubleValue());
/*     */       }
/*     */       
/* 538 */       eic009 = Double.valueOf(Math.ceil(money.doubleValue() * 10.0D) / 10.0D);
/* 539 */       DecimalFormat df5 = new DecimalFormat("0.0");
/* 540 */       eic009 = Double.valueOf(df5.format(eic009));
/* 541 */       dto.setEic009(Double.valueOf(df5.format(eic009)));
/* 542 */       cal = Double.valueOf(Arith.round(eic009.doubleValue() - money.doubleValue(), 2));
/* 543 */       if (((ListDTO)list.get(k)).getAaa036().equals("122904")) {
/* 544 */         cal_old = ((ListDTO)list.get(k)).getAae019();
/* 545 */         ((ListDTO)list.get(k)).setAae019old(cal_old);
/* 546 */         ((ListDTO)list.get(k)).setAae019(cal);
/* 547 */         ((ListDTO)list.get(k)).setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/* 548 */         ((ListDTO)list.get(k)).setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), Arith.round(cal.doubleValue(), 2))));
/*     */       } 
/*     */     } 
/*     */     
/* 552 */     if (Arith.round(eic009.doubleValue() - money.doubleValue(), 2) != 0.0D && cal_old.doubleValue() == 0.0D) {
/*     */       
/* 554 */       ListDTO listdto4 = new ListDTO();
/* 555 */       listdto4.setAaa036("122904");
/* 556 */       listdto4.setAae019(Double.valueOf(Arith.round(cal.doubleValue(), 2)));
/* 557 */       listdto4.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), Arith.round(cal.doubleValue(), 2))));
/* 558 */       listdto4.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/* 559 */       list.add(listdto4);
/*     */     } 
/*     */ 
/*     */     
/* 563 */     for (k = 0; k < list.size(); k++) {
/* 564 */       Query aa17Query = 
/* 565 */         HBUtil.getHBSession()
/* 566 */         .createQuery(
/* 567 */           "select t.aaa037 from Aa17 t where aae140='12' and aaa036=:aaa036");
/* 568 */       aa17Query.setString("aaa036", ((ListDTO)list.get(k)).getAaa036());
/* 569 */       String aaa037 = (String)aa17Query.uniqueResult();
/* 570 */       ((ListDTO)list.get(k)).setAaa037(aaa037);
/*     */       
/* 572 */       if (((ListDTO)list.get(k)).getEac062() == null) {
/* 573 */         ((ListDTO)list.get(k)).setEac062(Integer.valueOf(0));
/*     */       }
/*     */ 
/*     */       
/* 577 */       Integer aaaa = ((ListDTO)list.get(k)).getEac062();
/* 578 */       Double aae019 = Double.valueOf(0.0D);
/* 579 */       Double aae019old = Double.valueOf(0.0D);
/* 580 */       if (((ListDTO)list.get(k)).getAae019() != null) {
/* 581 */         aae019 = ((ListDTO)list.get(k)).getAae019();
/*     */       }
/* 583 */       if (((ListDTO)list.get(k)).getAae019old() != null) {
/* 584 */         aae019old = ((ListDTO)list.get(k)).getAae019old();
/*     */       }
/* 586 */       Double bbbb = Double.valueOf(aae019.doubleValue() - aae019old.doubleValue());
/* 587 */       ((ListDTO)list.get(k)).setEac063(Double.valueOf(Arith.mul(aaaa.intValue(), bbbb.doubleValue())));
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
/* 598 */     dto.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/* 599 */     dto.setList(list);
/* 600 */     return dto;
/*     */   }
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/* 605 */     HBSession sess = HBUtil.getHBSession();
/* 606 */     Icn1 icn1 = new Icn1();
/* 607 */     BeanUtil.propertyCopy(this.savedto, icn1);
/* 608 */     icn1.setEie002("1");
/* 609 */     icn1.setAae201(Long.valueOf(12L * this.savedto.getAae201().longValue()));
/* 610 */     sess.save(icn1);
/*     */     
/* 612 */     Ac72 ac72 = new Ac72();
/* 613 */     BeanUtil.propertyCopy(this.savedto, ac72);
/* 614 */     sess.save(ac72);
/*     */     
/* 616 */     for (int i = 0; i < this.items.size(); i++) {
/* 617 */       BenefitConfirmItemDTO dto = this.items.get(i);
/* 618 */       Ac73Id id = new Ac73Id();
/* 619 */       id.setAaz308(dto.getAaz308());
/* 620 */       id.setAaa036(dto.getAaa036());
/* 621 */       Ac73 ac73 = new Ac73();
/* 622 */       ac73.setId(id);
/* 623 */       if (dto.getAae019().doubleValue() != 0.0D) {
/* 624 */         ac73.setAae019(dto.getAae019());
/* 625 */         sess.save(ac73);
/*     */       } 
/*     */     } 
/* 628 */     sess.flush();
/* 629 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void checkJubaoStatus(Long aac001) throws AppException {
/* 638 */     HBSession sess = HBUtil.getHBSession();
/* 639 */     String hql1 = " from Ac60 a where a.id.aac001=:aac001 and a.id.eae003='12' ";
/* 640 */     Query query1 = sess.createQuery(hql1);
/* 641 */     query1.setLong("aac001", aac001.longValue());
/* 642 */     Ac60 ac60 = (Ac60)query1.uniqueResult();
/*     */     
/* 644 */     if (ac60 == null) {
/* 645 */       throw new AppException("璇ヤ汉鏈€€浼?);
/*     */     }
/* 647 */     if (!ac60.getAae116().equals("0"))
/* 648 */       throw new AppException("璇ヤ汉涓嶆槸姝ｅ父鍙戞斁鐘舵€?); 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\suburbiamgmt\bs\BenfitconfirmResignAgainBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
