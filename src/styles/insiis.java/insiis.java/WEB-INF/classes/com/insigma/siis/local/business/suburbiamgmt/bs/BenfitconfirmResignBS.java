/*     */ package WEB.com.insigma.siis.local.business.suburbiamgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.oplog.OpLogManager;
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
/*     */ import com.insigma.siis.local.business.injury.bs.BenefitPayQueryDTO;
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
/*     */ import com.insigma.siis.local.common.qmcb.QmcbService;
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
/*     */ public class BenfitconfirmResignBS
/*     */   extends BSSupport
/*     */ {
/*     */   private List<BenefitConfirmItemDTO> items;
/*     */   private Benfitconfirm222SaveDTO savedto;
/*     */   
/*     */   public List<BenefitConfirmItemDTO> getItems() {
/*  55 */     return this.items;
/*     */   }
/*     */   
/*     */   public void setItems(List<BenefitConfirmItemDTO> items) {
/*  59 */     this.items = items;
/*     */   }
/*     */   
/*     */   public Benfitconfirm222SaveDTO getSavedto() {
/*  63 */     return this.savedto;
/*     */   }
/*     */   
/*     */   public void setSavedto(Benfitconfirm222SaveDTO savedto) {
/*  67 */     this.savedto = savedto;
/*     */   }
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/*  71 */     HBSession sess = HBUtil.getHBSession();
/*     */ 
/*     */     
/*  74 */     String hql1 = "from Icn1 a where a.aaz308=:aaz308";
/*  75 */     Query query1 = sess.createQuery(hql1);
/*  76 */     query1.setLong("aaz308", aaz308.longValue());
/*  77 */     Icn1 icn1 = (Icn1)query1.uniqueResult();
/*  78 */     Ac72 ac72 = (Ac72)sess.load(Ac72.class, aaz308);
/*     */     
/*  80 */     this.savedto = new Benfitconfirm222SaveDTO();
/*     */ 
/*     */ 
/*     */     
/*  84 */     CopyEventBeanExtends.copy(icn1, this.savedto);
/*  85 */     CopyEventBeanExtends.copy(ac72, this.savedto);
/*     */     
/*  87 */     String hql = "from Ac73 ac where ac.id.aaz308=:aaz308";
/*  88 */     Query query = sess.createQuery(hql);
/*  89 */     query.setLong("aaz308", aaz308.longValue());
/*  90 */     List<Ac73> list = query.list();
/*  91 */     this.items = new ArrayList<BenefitConfirmItemDTO>();
/*  92 */     for (Ac73 a : list) {
/*  93 */       BenefitConfirmItemDTO dto = new BenefitConfirmItemDTO();
/*  94 */       dto.setAaz308(a.getId().getAaz308());
/*  95 */       dto.setAaa036(a.getId().getAaa036());
/*  96 */       dto.setAae019(a.getAae019());
/*  97 */       this.items.add(dto);
/*     */     } 
/*     */   }
/*     */   
/*     */   public void audit() throws AppException {
/* 102 */     HBSession sess = HBUtil.getHBSession();
/* 103 */     Long eae007 = null;
/* 104 */     String hql = "from Ac60 ac where ac.id.aac001=:aac001 and ac.id.eae003='12'";
/* 105 */     Query query = sess.createQuery(hql);
/* 106 */     query.setLong("aac001", this.savedto.getAac001().longValue());
/* 107 */     Ac60 ac60 = (Ac60)query.uniqueResult();
/* 108 */     if (ac60 == null) {
/* 109 */       ac60 = new Ac60();
/* 110 */       BeanUtil.propertyCopy(this.savedto, ac60);
/* 111 */       Ac60Id id = new Ac60Id();
/* 112 */       id.setAac001(this.savedto.getAac001());
/* 113 */       id.setEae003("12");
/* 114 */       ac60.setId(id);
/* 115 */       ac60.setAaz001(this.savedto.getAae199());
/* 116 */       ac60.setAae116("0");
/*     */       
/* 118 */       sess.save(ac60);
/*     */     } else {
/* 120 */       eae007 = ac60.getEae007();
/* 121 */       BeanUtil.propertyCopy(this.savedto, ac60);
/* 122 */       Ac60Id id = new Ac60Id();
/* 123 */       id.setAac001(this.savedto.getAac001());
/* 124 */       id.setEae003("12");
/* 125 */       ac60.setId(id);
/* 126 */       ac60.setAaz001(this.savedto.getAae199());
/* 127 */       ac60.setAae116("0");
/*     */ 
/*     */       
/* 130 */       ac60.setEae007(eae007);
/* 131 */       sess.update(ac60);
/*     */     } 
/*     */     
/* 134 */     hql = "from Icn2 a where a.id.aac001=:aac001 and a.id.aae140='12'";
/* 135 */     query = sess.createQuery(hql);
/* 136 */     query.setLong("aac001", this.savedto.getAac001().longValue());
/* 137 */     Icn2 icn2 = (Icn2)query.uniqueResult();
/* 138 */     if (icn2 == null) {
/* 139 */       icn2 = new Icn2();
/* 140 */       BeanUtil.propertyCopy(this.savedto, icn2);
/* 141 */       Icn2Id icn2id = new Icn2Id();
/* 142 */       icn2id.setAac001(this.savedto.getAac001());
/* 143 */       icn2id.setAae140(this.savedto.getAae140());
/* 144 */       icn2.setId(icn2id);
/* 145 */       sess.save(icn2);
/*     */     } else {
/* 147 */       Date aic162 = icn2.getAic162();
/* 148 */       BeanUtil.propertyCopy(this.savedto, icn2);
/* 149 */       Icn2Id icn2id = new Icn2Id();
/* 150 */       icn2id.setAac001(this.savedto.getAac001());
/* 151 */       icn2id.setAae140(this.savedto.getAae140());
/* 152 */       icn2.setAic162(aic162);
/* 153 */       icn2.setId(icn2id);
/* 154 */       sess.update(icn2);
/*     */     } 
/*     */ 
/*     */     
/* 158 */     hql = "from Ac61 ac where ac.aac001=:aac001 and ac.aaa036 in (select a.aaa036 from Aa17 a where a.eae003='12')";
/* 159 */     query = sess.createQuery(hql);
/* 160 */     query.setLong("aac001", this.savedto.getAac001().longValue());
/* 161 */     List<Ac61> list = query.list();
/* 162 */     if (list != null && !list.isEmpty()) {
/* 163 */       for (Ac61 a : list) {
/* 164 */         sess.delete(a);
/*     */       }
/*     */     }
/* 167 */     sess.flush();
/*     */     
/* 169 */     for (BenefitConfirmItemDTO dto : this.items) {
/* 170 */       Ac61 ac61 = new Ac61();
/* 171 */       ac61.setAaz179(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ179"))));
/* 172 */       ac61.setAac001(this.savedto.getAac001());
/* 173 */       ac61.setAaa036(dto.getAaa036());
/* 174 */       ac61.setAae019(dto.getAae019());
/* 175 */       if (dto.getAaa036().equals("122904") || 
/* 176 */         dto.getAaa036().equals("122609") || 
/* 177 */         dto.getAaa036().equals("122901") || 
/* 178 */         dto.getAaa036().equals("122902") || 
/* 179 */         dto.getAaa036().equals("122903")) {
/*     */         
/* 181 */         ac61.setAae041(Long.valueOf(this.savedto.getEae007()));
/*     */       } else {
/* 183 */         ac61.setAae041(eae007);
/*     */       } 
/*     */       
/* 186 */       sess.save(ac61);
/*     */     } 
/*     */     
/* 189 */     (new QmcbService()).qmcb_send(Long.valueOf(OpLogManager.getOpseno()));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public OldBenfitconfirmDTO searchperson(Long aac001) throws AppException {
/* 196 */     OldBenfitconfirmDTO dto = new OldBenfitconfirmDTO();
/* 197 */     HBSession sess = HBUtil.getHBSession();
/* 198 */     String hql = "from Ac20 a where a.aac001=:aac001 and a.aae140='12' ";
/* 199 */     Query query = sess.createQuery(hql);
/* 200 */     query.setLong("aac001", aac001.longValue());
/* 201 */     Ac20 ac20 = (Ac20)query.uniqueResult();
/* 202 */     if (ac20 != null) {
/* 203 */       CopyIgnoreProperty.copy(ac20, dto);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 208 */     String hql1 = " from Ac60 a where a.id.aac001=:aac001 and a.id.eae003='12' ";
/* 209 */     Query query1 = sess.createQuery(hql1);
/* 210 */     query1.setLong("aac001", aac001.longValue());
/* 211 */     Ac60 ac60 = (Ac60)query1.uniqueResult();
/*     */     
/* 213 */     if (ac60 == null) {
/* 214 */       throw new AppException("璇ヤ汉鏈€€浼?);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 219 */     if (ac60 != null) {
/* 220 */       CopyIgnoreProperty.copy(ac60, dto);
/* 221 */       OldAgeArchivesAlterEventBS orgInfoPublicBS = new OldAgeArchivesAlterEventBS();
/* 222 */       SaveOrgInsDTO orgInfoPublicDTO = orgInfoPublicBS.getInfoByAaz001(ac60.getAaz001());
/* 223 */       dto.setAab001(orgInfoPublicDTO.getAab001());
/* 224 */       dto.setAab004(orgInfoPublicDTO.getAab004());
/*     */     } 
/*     */     
/* 227 */     String hql2 = " from Icn2 a where a.id.aac001=:aac001";
/* 228 */     Query query2 = sess.createQuery(hql2);
/* 229 */     query2.setLong("aac001", aac001.longValue());
/* 230 */     Icn2 icn2 = (Icn2)query2.uniqueResult();
/* 231 */     if (icn2 != null) {
/* 232 */       CopyIgnoreProperty.copy(icn2, dto);
/* 233 */       dto.setAic162t(Long.valueOf(DateUtil.getYM(icn2.getAic162()).intValue()));
/* 234 */       dto.setAic162(DateUtil.compactStringToDate((new SysCal()).getPjym() + "01"));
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
/* 256 */     return dto;
/*     */   }
/*     */   
/*     */   public List<IcncDTO> searchresignperson(Long aac001) throws AppException {
/* 260 */     HBSession sess = HBUtil.getHBSession();
/* 261 */     List<IcncDTO> dtolist = new ArrayList<IcncDTO>();
/*     */ 
/*     */ 
/*     */     
/* 265 */     String hql2 = "from Icnc ac where ac.aac001=:aac001 ";
/* 266 */     Query query2 = sess.createQuery(hql2);
/* 267 */     query2.setLong("aac001", aac001.longValue());
/* 268 */     List<Icnc> list_Icnc = query2.list();
/* 269 */     if (list_Icnc.isEmpty()) {
/* 270 */       throw new AppException("璇ヤ汉鍛樺湪寰佺即鏃犲弬鍔犲悇绫诲伐浣滄椂闂存锛岃鍏堝綍鍏ワ紒");
/*     */     }
/*     */     
/* 273 */     for (int i = 0; i < list_Icnc.size(); i++) {
/* 274 */       IcncDTO icncdto = new IcncDTO();
/* 275 */       CopyIgnoreProperty.copy(list_Icnc.get(i), icncdto);
/* 276 */       dtolist.add(icncdto);
/*     */     } 
/*     */ 
/*     */     
/* 280 */     JubaoResignMonthRegBS bs = new JubaoResignMonthRegBS();
/* 281 */     bs.updateYear(aac001);
/* 282 */     sess.flush();
/*     */     
/* 284 */     dtolist.clear();
/* 285 */     hql2 = "from Icnc ac where ac.aac001=:aac001 ";
/* 286 */     query2 = sess.createQuery(hql2);
/* 287 */     query2.setLong("aac001", aac001.longValue());
/* 288 */     list_Icnc = query2.list();
/* 289 */     if (list_Icnc.isEmpty()) {
/* 290 */       throw new AppException("璇ヤ汉鍛樺湪寰佺即鏃犲弬鍔犲悇绫诲伐浣滄椂闂存锛岃鍏堝綍鍏ワ紒");
/*     */     }
/* 292 */     for (int j = 0; j < list_Icnc.size(); j++) {
/* 293 */       IcncDTO icncdto = new IcncDTO();
/* 294 */       CopyIgnoreProperty.copy(list_Icnc.get(j), icncdto);
/* 295 */       dtolist.add(icncdto);
/*     */     } 
/*     */ 
/*     */     
/* 299 */     hql2 = "from Icn8 ac where ac.id.aac001=:aac001 ";
/* 300 */     query2 = sess.createQuery(hql2);
/* 301 */     query2.setLong("aac001", aac001.longValue());
/* 302 */     List<Icn8> list_Icn8 = query2.list();
/* 303 */     for (Icn8 icn8 : list_Icn8) {
/* 304 */       IcncDTO icncdto = new IcncDTO();
/* 305 */       CopyIgnoreProperty.copy(icn8, icncdto);
/* 306 */       icncdto.setAae007(icn8.getId().getAae007());
/* 307 */       icncdto.setAae008(icn8.getId().getAae008());
/* 308 */       icncdto.setEnc001(icn8.getId().getEnc001());
/* 309 */       dtolist.add(icncdto);
/*     */     } 
/*     */     
/* 312 */     return dtolist;
/*     */   }
/*     */   public OldBenfitconfirmDTO calculateBenefit(Long aac001, Long eae007, String aac013, String enc010, Long aae201) throws AppException {
/* 315 */     OldBenfitconfirmDTO dto = new OldBenfitconfirmDTO();
/*     */     
/* 317 */     SysCal syscal = new SysCal();
/*     */ 
/*     */     
/* 320 */     HBSession sess = HBUtil.getHBSession();
/* 321 */     Set<Long> dtolist = new HashSet<Long>();
/* 322 */     String hql2 = "from Icnc ac where ac.aac001=:aac001 ";
/* 323 */     Query query2 = sess.createQuery(hql2);
/* 324 */     query2.setLong("aac001", aac001.longValue());
/* 325 */     List<Icnc> list_Icnc = query2.list();
/*     */     
/* 327 */     Long year_tzzys = Long.valueOf(0L);
/* 328 */     Long Year = Long.valueOf(0L);
/* 329 */     for (int i = 0; i < list_Icnc.size(); i++) {
/* 330 */       Year = Long.valueOf(((Icnc)list_Icnc.get(i)).getAae010().longValue() + Year.longValue());
/* 331 */       year_tzzys = Long.valueOf(year_tzzys.longValue() + ((Icnc)list_Icnc.get(i)).getAae009().longValue());
/*     */       
/* 333 */       Integer start = Integer.valueOf(((Icnc)list_Icnc.get(i)).getAae007().intValue());
/* 334 */       Integer end = Integer.valueOf(((Icnc)list_Icnc.get(i)).getAae008().intValue());
/* 335 */       for (int m = start.intValue(); m <= end.intValue(); m = DateUtil.addMonths(m, 1)) {
/* 336 */         dtolist.add(new Long(m));
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/* 341 */     if (eae007.longValue() < 201201L) {
/* 342 */       eae007 = Long.valueOf(201201L);
/*     */     }
/*     */ 
/*     */     
/* 346 */     Double year_tzznf = Double.valueOf(Year.doubleValue());
/*     */     
/* 348 */     Long aac006 = null;
/* 349 */     OldBenfitconfirmBS bs1 = new OldBenfitconfirmBS();
/* 350 */     aac006 = bs1.findaac006(aac001);
/* 351 */     if (aac006.longValue() < 19510101L) {
/* 352 */       dto.setEnc002(Double.valueOf(1145.0D * year_tzznf.doubleValue()));
/* 353 */       dto.setEnc004(Double.valueOf(260.7D * year_tzznf.doubleValue()));
/* 354 */     } else if (aac006.longValue() >= 19510101L && aac006.longValue() <= 19511231L) {
/* 355 */       dto.setEnc002(Double.valueOf(1235.0D * year_tzznf.doubleValue()));
/* 356 */       dto.setEnc004(Double.valueOf(285.25D * year_tzznf.doubleValue()));
/* 357 */     } else if (aac006.longValue() >= 19520101L && aac006.longValue() <= 19521231L) {
/* 358 */       dto.setEnc002(Double.valueOf(Arith.mul(1355.0D, year_tzznf.doubleValue())));
/* 359 */       dto.setEnc004(Double.valueOf(Arith.mul(317.0D, year_tzznf.doubleValue())));
/* 360 */     } else if (aac006.longValue() >= 19530101L && aac006.longValue() <= 19531231L) {
/* 361 */       dto.setEnc002(Double.valueOf(Arith.mul(1512.5D, year_tzznf.doubleValue())));
/* 362 */       dto.setEnc004(Double.valueOf(Arith.mul(358.75D, year_tzznf.doubleValue())));
/* 363 */     } else if (aac006.longValue() >= 19540101L && aac006.longValue() <= 19551231L) {
/* 364 */       dto.setEnc002(Double.valueOf(Arith.mul(1700.0D, Year.longValue())));
/* 365 */       dto.setEnc004(Double.valueOf(Arith.mul(401.25D, Year.longValue())));
/*     */     } else {
/* 367 */       dto.setEnc002(Double.valueOf(Arith.mul(1800.0D, Year.longValue())));
/* 368 */       dto.setEnc004(Double.valueOf(Arith.mul(395.0D, Year.longValue())));
/*     */     } 
/*     */ 
/*     */     
/* 372 */     dto.setAac022(Long.valueOf(Year.longValue()));
/*     */ 
/*     */     
/* 375 */     OldBenfitconfirmBS oldbs = new OldBenfitconfirmBS();
/* 376 */     Integer month1 = Integer.valueOf(139);
/*     */     
/* 378 */     month1 = oldbs.findperson_age(aac001, eae007);
/*     */ 
/*     */     
/* 381 */     Long now_time = (new SysCal()).getPyym();
/* 382 */     List<ListDTO> list = new ArrayList<ListDTO>();
/*     */     
/* 384 */     ListDTO listdto = new ListDTO();
/* 385 */     listdto.setAaa036("122901");
/* 386 */     listdto.setAae019(Double.valueOf(Arith.div(dto.getEnc002().doubleValue(), month1.intValue(), 2)));
/* 387 */     listdto.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), Arith.div(dto.getEnc002().doubleValue(), month1.intValue(), 2))));
/* 388 */     listdto.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/* 389 */     list.add(listdto);
/*     */ 
/*     */ 
/*     */     
/* 393 */     ListDTO listdto1 = new ListDTO();
/* 394 */     listdto1.setAaa036("122902");
/* 395 */     listdto1.setAae019(Double.valueOf(Arith.div(dto.getEnc004().doubleValue(), month1.intValue(), 2)));
/* 396 */     listdto1.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), Arith.div(dto.getEnc004().doubleValue(), month1.intValue(), 2))));
/* 397 */     listdto1.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/* 398 */     list.add(listdto1);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 403 */     Query query = sess.createQuery("from Icn8 a where a.id.aac001=:aac001");
/* 404 */     query.setLong("aac001", aac001.longValue());
/* 405 */     List<Icn8> list_Icn8 = query.list();
/*     */     
/* 407 */     Set<Long> dtolist222 = new HashSet<Long>();
/* 408 */     for (int j = 0; j < list_Icn8.size(); j++) {
/* 409 */       Integer start = Integer.valueOf(((Icn8)list_Icn8.get(j)).getId().getAae007().intValue());
/* 410 */       Integer end = Integer.valueOf(((Icn8)list_Icn8.get(j)).getId().getAae008().intValue());
/* 411 */       for (int m = start.intValue(); m <= end.intValue(); m = DateUtil.addMonths(m, 1)) {
/* 412 */         dtolist.add(new Long(m));
/* 413 */         dtolist222.add(new Long(m));
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 418 */     Icn2 icn2 = (Icn2)sess.createQuery("from Icn2 a where a.id.aac001=" + aac001 + " and a.id.aae140='12'").uniqueResult();
/*     */     
/* 420 */     Double year_zs = Double.valueOf(Math.ceil(dtolist.size() / 12.0D));
/* 421 */     Double year_222 = Double.valueOf(Math.ceil(dtolist222.size() / 12.0D));
/* 422 */     Long year_pay = Long.valueOf(year_zs.longValue() + aae201.longValue() + icn2.getAac022().longValue() - year_222.longValue());
/*     */     
/* 424 */     if (year_pay.longValue() >= 44L) {
/* 425 */       year_pay = new Long(44L);
/*     */     }
/*     */     
/* 428 */     Long pay = null;
/*     */     
/* 430 */     if (year_pay.longValue() < 6L) {
/* 431 */       pay = Long.valueOf(year_pay.longValue() * 1L);
/*     */     }
/* 433 */     else if (6L <= year_pay.longValue() && year_pay.longValue() < 11L) {
/*     */       
/* 435 */       pay = Long.valueOf(5L + (year_pay.longValue() - 5L) * 2L);
/*     */     }
/* 437 */     else if (year_pay.longValue() >= 11L) {
/* 438 */       pay = Long.valueOf(15L + (year_pay.longValue() - 10L) * 3L);
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 447 */     String hql3 = "from Ac61 ac where ac.aac001=:aac001 and ac.aaa036 in ('120004','121011','122501','122505','122599','122600')";
/* 448 */     Query query3 = sess.createQuery(hql3);
/* 449 */     query3.setLong("aac001", aac001.longValue());
/* 450 */     List<Ac61> list_ac61 = query3.list();
/* 451 */     Double jfnxylj = Double.valueOf(pay.doubleValue());
/*     */     
/* 453 */     for (Ac61 ac61 : list_ac61) {
/* 454 */       jfnxylj = Double.valueOf(jfnxylj.doubleValue() - ac61.getAae019().doubleValue());
/*     */     }
/* 456 */     if (jfnxylj.doubleValue() != 0.0D) {
/* 457 */       ListDTO listdto3 = new ListDTO();
/* 458 */       listdto3.setAaa036("122903");
/* 459 */       listdto3.setAae019(Double.valueOf(jfnxylj.doubleValue()));
/* 460 */       listdto3.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), jfnxylj.doubleValue())));
/* 461 */       listdto3.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/* 462 */       list.add(listdto3);
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 468 */     String hql4 = "from Ac61 ac where ac.aac001=:aac001 and ac.aaa036 in ('121923','122504','122601','122602')";
/* 469 */     Query query4 = sess.createQuery(hql4);
/* 470 */     query4.setLong("aac001", aac001.longValue());
/* 471 */     list_ac61 = query4.list();
/* 472 */     Double jfnxybt = Double.valueOf(Arith.mul(year_pay.longValue(), 3.0D));
/* 473 */     for (Ac61 ac61 : list_ac61) {
/* 474 */       jfnxybt = Double.valueOf(jfnxybt.doubleValue() - ac61.getAae019().doubleValue());
/*     */     }
/* 476 */     ListDTO listdto5 = new ListDTO();
/* 477 */     listdto5.setAaa036("122609");
/* 478 */     listdto5.setAae019(jfnxybt);
/* 479 */     listdto5.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), jfnxybt.doubleValue())));
/* 480 */     listdto5.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/* 481 */     list.add(listdto5);
/*     */ 
/*     */ 
/*     */     
/* 485 */     hql3 = "from Ac61 ac where ac.aac001=:aac001 and ac.aaa036 in (select a.aaa036 from Aa17 a where a.eae003='12')";
/* 486 */     query3 = sess.createQuery(hql3);
/* 487 */     query3.setLong("aac001", aac001.longValue());
/* 488 */     list_ac61 = query3.list();
/*     */     
/* 490 */     List<BenefitPayQueryDTO> grid2 = new ArrayList<BenefitPayQueryDTO>();
/* 491 */     BenefitItemDTO benefitItemDTO = null;
/* 492 */     Double aa = Double.valueOf(0.0D);
/* 493 */     Double eic009 = Double.valueOf(0.0D);
/*     */     
/* 495 */     for (Ac61 ac61 : list_ac61) {
/* 496 */       ListDTO dto9 = new ListDTO();
/* 497 */       if (ac61.getAae041().longValue() <= now_time.intValue() && ac61.getAae041() != null && (
/* 498 */         ac61.getAae042() == null || ac61.getAae042().longValue() >= now_time.intValue())) {
/* 499 */         BeanUtil.propertyCopy(ac61, dto9);
/* 500 */         benefitItemDTO = BenefitPayBS.getFixBenefitItem(dto9.getAaa036());
/* 501 */         dto9.setAaa037(benefitItemDTO.getAaa037());
/* 502 */         aa = Double.valueOf(aa.doubleValue() + ac61.getAae019().doubleValue());
/*     */       } 
/*     */ 
/*     */       
/* 506 */       if (dto9.getAaa036() != null) {
/* 507 */         list.add(dto9);
/*     */       }
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 515 */     Double money = Double.valueOf(0.0D);
/* 516 */     Double cal = Double.valueOf(0.0D); int k;
/* 517 */     for (k = 0; k < list.size(); k++) {
/*     */       
/* 519 */       Query aa17Query = 
/* 520 */         HBUtil.getHBSession()
/* 521 */         .createQuery(
/* 522 */           "select t.aaa037 from Aa17 t where aae140='12' and aaa036=:aaa036");
/* 523 */       aa17Query.setString("aaa036", ((ListDTO)list.get(k)).getAaa036());
/* 524 */       String aaa037 = (String)aa17Query.uniqueResult();
/* 525 */       ((ListDTO)list.get(k)).setAaa037(aaa037);
/* 526 */       money = Double.valueOf(((ListDTO)list.get(k)).getAae019().doubleValue() + money.doubleValue());
/* 527 */       eic009 = Double.valueOf(Math.ceil(money.doubleValue() * 10.0D) / 10.0D);
/* 528 */       DecimalFormat df5 = new DecimalFormat("0.0");
/* 529 */       eic009 = Double.valueOf(df5.format(eic009));
/* 530 */       dto.setEic009(Double.valueOf(df5.format(eic009)));
/* 531 */       cal = Double.valueOf(Arith.round(eic009.doubleValue() - money.doubleValue(), 2));
/*     */     } 
/*     */     
/* 534 */     if (Arith.round(eic009.doubleValue() - money.doubleValue(), 2) != 0.0D) {
/*     */       
/* 536 */       ListDTO listdto4 = new ListDTO();
/* 537 */       listdto4.setAaa036("122904");
/* 538 */       listdto4.setAae019(Double.valueOf(Arith.round(eic009.doubleValue() - money.doubleValue(), 2)));
/* 539 */       listdto4.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), Arith.round(eic009.doubleValue() - money.doubleValue(), 2))));
/* 540 */       listdto4.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/* 541 */       list.add(listdto4);
/*     */     } 
/*     */ 
/*     */     
/* 545 */     for (k = 0; k < list.size(); k++) {
/*     */       
/* 547 */       Query aa17Query = 
/* 548 */         HBUtil.getHBSession()
/* 549 */         .createQuery(
/* 550 */           "select t.aaa037 from Aa17 t where aae140='12' and aaa036=:aaa036");
/* 551 */       aa17Query.setString("aaa036", ((ListDTO)list.get(k)).getAaa036());
/* 552 */       String aaa037 = (String)aa17Query.uniqueResult();
/* 553 */       ((ListDTO)list.get(k)).setAaa037(aaa037);
/*     */     } 
/* 555 */     dto.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/* 556 */     dto.setList(list);
/* 557 */     return dto;
/*     */   }
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/* 562 */     HBSession sess = HBUtil.getHBSession();
/* 563 */     Icn1 icn1 = new Icn1();
/* 564 */     BeanUtil.propertyCopy(this.savedto, icn1);
/* 565 */     icn1.setEie002("1");
/* 566 */     icn1.setAae201(Long.valueOf(12L * this.savedto.getAae201().longValue()));
/* 567 */     sess.save(icn1);
/*     */     
/* 569 */     Ac72 ac72 = new Ac72();
/* 570 */     BeanUtil.propertyCopy(this.savedto, ac72);
/* 571 */     sess.save(ac72);
/*     */     
/* 573 */     for (int i = 0; i < this.items.size(); i++) {
/* 574 */       BenefitConfirmItemDTO dto = this.items.get(i);
/* 575 */       Ac73Id id = new Ac73Id();
/* 576 */       id.setAaz308(dto.getAaz308());
/* 577 */       id.setAaa036(dto.getAaa036());
/* 578 */       Ac73 ac73 = new Ac73();
/* 579 */       ac73.setId(id);
/* 580 */       if (dto.getAae019().doubleValue() != 0.0D) {
/* 581 */         ac73.setAae019(dto.getAae019());
/* 582 */         sess.save(ac73);
/*     */       } 
/*     */     } 
/* 585 */     sess.flush();
/* 586 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void checkJubaoStatus(Long aac001) throws AppException {
/* 595 */     HBSession sess = HBUtil.getHBSession();
/* 596 */     String hql1 = " from Ac60 a where a.id.aac001=:aac001 and a.id.eae003='12' ";
/* 597 */     Query query1 = sess.createQuery(hql1);
/* 598 */     query1.setLong("aac001", aac001.longValue());
/* 599 */     Ac60 ac60 = (Ac60)query1.uniqueResult();
/*     */     
/* 601 */     if (ac60 == null) {
/* 602 */       throw new AppException("璇ヤ汉鏈€€浼?);
/*     */     }
/* 604 */     if (!ac60.getAae116().equals("0"))
/* 605 */       throw new AppException("璇ヤ汉涓嶆槸姝ｅ父鍙戞斁鐘舵€?); 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\suburbiamgmt\bs\BenfitconfirmResignBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
