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
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitConfirmItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60Id;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac61;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac72;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac73;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac73Id;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.oldage.bs.OldAgeArchivesAlterEventBS;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.OldBenfitconfirmDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.OldBenfitconfirmSaveDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.entity.Icn1;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.entity.Icn2;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.entity.Icn2Id;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.common.qmcb.QmcbService;
/*     */ import com.insigma.siis.local.module.oldagemgmt.benefitoncepay.BenefitOncePayFormDTO;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Date;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
/*     */ import org.hibernate.Query;
/*     */ import org.hibernate.SQLQuery;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class OldBenfitconfirmBS
/*     */   extends BSSupport
/*     */   implements IEvent
/*     */ {
/*     */   private OldBenfitconfirmSaveDTO savedto;
/*     */   private List<BenefitConfirmItemDTO> items;
/*     */   
/*     */   public List<BenefitConfirmItemDTO> getItems() {
/*  54 */     return this.items;
/*     */   }
/*     */   
/*     */   public void setItems(List<BenefitConfirmItemDTO> items) {
/*  58 */     this.items = items;
/*     */   }
/*     */   
/*     */   public OldBenfitconfirmSaveDTO getSavedto() {
/*  62 */     return this.savedto;
/*     */   }
/*     */   
/*     */   public void setSavedto(OldBenfitconfirmSaveDTO savedto) {
/*  66 */     this.savedto = savedto;
/*     */   }
/*     */   
/*     */   public void audit() throws AppException {
/*  70 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/*  72 */     String hql = "from Ac60 ac where ac.id.aac001=:aac001 and ac.id.eae003='12'";
/*  73 */     Query query = sess.createQuery(hql);
/*  74 */     query.setLong("aac001", this.savedto.getAac001().longValue());
/*  75 */     Ac60 ac60 = (Ac60)query.uniqueResult();
/*  76 */     if (ac60 == null) {
/*  77 */       ac60 = new Ac60();
/*  78 */       BeanUtil.propertyCopy(this.savedto, ac60);
/*  79 */       Ac60Id id = new Ac60Id();
/*  80 */       id.setAac001(this.savedto.getAac001());
/*  81 */       id.setEae003("12");
/*  82 */       ac60.setId(id);
/*  83 */       ac60.setAaz001(this.savedto.getAae199());
/*  84 */       ac60.setAae116("0");
/*     */       
/*  86 */       sess.save(ac60);
/*     */     } else {
/*  88 */       BeanUtil.propertyCopy(this.savedto, ac60);
/*  89 */       Ac60Id id = new Ac60Id();
/*  90 */       id.setAac001(this.savedto.getAac001());
/*  91 */       id.setEae003("12");
/*  92 */       ac60.setId(id);
/*  93 */       ac60.setAaz001(this.savedto.getAae199());
/*  94 */       ac60.setAae116("0");
/*     */       
/*  96 */       sess.update(ac60);
/*     */     } 
/*     */     
/*  99 */     hql = "from Icn2 a where a.id.aac001=:aac001 and a.id.aae140='12'";
/* 100 */     query = sess.createQuery(hql);
/* 101 */     query.setLong("aac001", this.savedto.getAac001().longValue());
/* 102 */     Icn2 icn2 = (Icn2)query.uniqueResult();
/* 103 */     if (icn2 == null) {
/* 104 */       icn2 = new Icn2();
/* 105 */       CopyIgnoreProperty.copy(this.savedto, icn2);
/* 106 */       Icn2Id icn2id = new Icn2Id();
/* 107 */       icn2id.setAac001(this.savedto.getAac001());
/* 108 */       icn2id.setAae140(this.savedto.getAae140());
/* 109 */       icn2.setId(icn2id);
/* 110 */       icn2.setEnc111("0");
/* 111 */       sess.save(icn2);
/*     */     } else {
/* 113 */       CopyIgnoreProperty.copy(this.savedto, icn2);
/* 114 */       Icn2Id icn2id = new Icn2Id();
/* 115 */       icn2id.setAac001(this.savedto.getAac001());
/* 116 */       icn2id.setAae140(this.savedto.getAae140());
/* 117 */       icn2.setId(icn2id);
/* 118 */       icn2.setEnc111("0");
/* 119 */       sess.update(icn2);
/*     */     } 
/*     */ 
/*     */     
/* 123 */     hql = "from Ac61 ac where ac.aac001=:aac001 and ac.aaa036 in (select a.aaa036 from Aa17 a where a.eae003='12')";
/* 124 */     query = sess.createQuery(hql);
/* 125 */     query.setLong("aac001", this.savedto.getAac001().longValue());
/* 126 */     List<Ac61> list = query.list();
/* 127 */     if (list != null && !list.isEmpty()) {
/* 128 */       for (Ac61 a : list) {
/* 129 */         sess.delete(a);
/*     */       }
/*     */     }
/* 132 */     sess.flush();
/*     */     
/* 134 */     for (BenefitConfirmItemDTO dto : this.items) {
/* 135 */       Ac61 ac61 = new Ac61();
/* 136 */       ac61.setAaz179(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ179"))));
/* 137 */       ac61.setAac001(this.savedto.getAac001());
/* 138 */       ac61.setAaa036(dto.getAaa036());
/* 139 */       ac61.setAae019(dto.getAae019());
/* 140 */       ac61.setAae041(Long.valueOf(this.savedto.getEae007()));
/* 141 */       sess.save(ac61);
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 147 */     (new QmcbService()).qmcb_send(Long.valueOf(OpLogManager.getOpseno()));
/*     */   }
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/* 152 */     HBSession sess = HBUtil.getHBSession();
/*     */ 
/*     */     
/* 155 */     String hql1 = "from Icn1 a where a.aaz308=:aaz308";
/* 156 */     Query query1 = sess.createQuery(hql1);
/* 157 */     query1.setLong("aaz308", aaz308.longValue());
/* 158 */     Icn1 icn1 = (Icn1)query1.uniqueResult();
/*     */ 
/*     */     
/* 161 */     Ac72 ac72 = (Ac72)sess.load(Ac72.class, aaz308);
/*     */     
/* 163 */     this.savedto = new OldBenfitconfirmSaveDTO();
/*     */ 
/*     */     
/* 166 */     CopyEventBeanExtends.copy(icn1, this.savedto);
/* 167 */     CopyEventBeanExtends.copy(ac72, this.savedto);
/*     */     
/* 169 */     String hql = "from Ac73 ac where ac.id.aaz308=:aaz308";
/* 170 */     Query query = sess.createQuery(hql);
/* 171 */     query.setLong("aaz308", aaz308.longValue());
/* 172 */     List<Ac73> list = query.list();
/* 173 */     this.items = new ArrayList<BenefitConfirmItemDTO>();
/* 174 */     for (Ac73 a : list) {
/* 175 */       BenefitConfirmItemDTO dto = new BenefitConfirmItemDTO();
/* 176 */       dto.setAaz308(a.getId().getAaz308());
/* 177 */       dto.setAaa036(a.getId().getAaa036());
/* 178 */       dto.setAae019(a.getAae019());
/* 179 */       this.items.add(dto);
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
/*     */   public Object save() throws AppException {
/* 192 */     SysCal syscal = new SysCal();
/* 193 */     HBSession sess = HBUtil.getHBSession();
/* 194 */     Icn1 icn1 = new Icn1();
/* 195 */     BeanUtil.propertyCopy(this.savedto, icn1);
/* 196 */     icn1.setEnc111("0");
/* 197 */     icn1.setEie002("0");
/* 198 */     icn1.setAae199(this.savedto.getAaz001());
/* 199 */     sess.save(icn1);
/*     */     
/* 201 */     Ac72 ac72 = new Ac72();
/* 202 */     BeanUtil.propertyCopy(this.savedto, ac72);
/* 203 */     sess.save(ac72);
/*     */     
/* 205 */     for (int i = 0; i < this.items.size(); i++) {
/* 206 */       BenefitConfirmItemDTO dto = this.items.get(i);
/* 207 */       Ac73Id id = new Ac73Id();
/* 208 */       id.setAaz308(dto.getAaz308());
/* 209 */       id.setAaa036(dto.getAaa036());
/* 210 */       Ac73 ac73 = new Ac73();
/* 211 */       ac73.setId(id);
/* 212 */       if (dto.getAae019().doubleValue() != 0.0D) {
/* 213 */         ac73.setAae019(dto.getAae019());
/* 214 */         sess.save(ac73);
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 219 */     String hql = "from Ac02 ac where ac.aac001=:aac001 and ac.aae140='12'";
/* 220 */     Query query = sess.createQuery(hql);
/* 221 */     query.setLong("aac001", this.savedto.getAac001().longValue());
/* 222 */     Ac02 ac02_12 = (Ac02)query.uniqueResult();
/*     */     
/* 224 */     String hql1 = "from Ac20 ac where ac.aac001=:aac001 and ac.aae140='12'";
/* 225 */     Query query1 = sess.createQuery(hql1);
/* 226 */     query1.setLong("aac001", this.savedto.getAac001().longValue());
/* 227 */     Ac20 ac20_12 = (Ac20)query1.uniqueResult();
/*     */     
/* 229 */     if (ac02_12 == null && ac20_12 == null) {
/*     */       
/* 231 */       Ac02 ac02 = new Ac02();
/* 232 */       Long aaz159 = Long.valueOf(HBUtil.getSequence("SQ_AAZ159"));
/* 233 */       ac02.setAaz159(aaz159);
/* 234 */       ac02.setAaz308(Long.valueOf(0L));
/* 235 */       ac02.setEaz132("1");
/* 236 */       ac02.setAaa027("330400");
/* 237 */       ac02.setAac001(this.savedto.getAac001());
/* 238 */       ac02.setAae140("12");
/* 239 */       ac02.setAae030(syscal.getOpym());
/* 240 */       ac02.setAic001(Long.valueOf(0L));
/* 241 */       ac02.setAac033(syscal.getOpym());
/* 242 */       ac02.setAae206(syscal.getOpym());
/* 243 */       ac02.setEac070("2");
/* 244 */       ac02.setAac008("1");
/* 245 */       ac02.setAab050(syscal.getOpym());
/* 246 */       ac02.setAae011("linf");
/* 247 */       ac02.setAae036(HBUtil.getSysdate());
/* 248 */       ac02.setEac086("1");
/* 249 */       ac02.setAae002(syscal.getOpym());
/* 250 */       sess.save(ac02);
/*     */ 
/*     */       
/* 253 */       Ac20 ac20 = new Ac20();
/* 254 */       ac20.setAaz157(Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/* 255 */       ac20.setAaz159(aaz159);
/* 256 */       ac20.setAaz308(Long.valueOf(0L));
/* 257 */       ac20.setEaz132("1");
/* 258 */       ac20.setAaa027("330400");
/* 259 */       ac20.setAaz001(this.savedto.getAaz001());
/* 260 */       ac20.setAac001(this.savedto.getAac001());
/* 261 */       ac20.setAae140("12");
/* 262 */       ac20.setEac066("70");
/* 263 */       ac20.setAac013("");
/* 264 */       ac20.setAaz289(Long.valueOf("0"));
/* 265 */       ac20.setAab033("1");
/* 266 */       ac20.setAae030(syscal.getOpym());
/* 267 */       ac20.setAic020(Double.valueOf("0.0"));
/* 268 */       ac20.setAac031("3");
/* 269 */       ac20.setAae011("linfj");
/* 270 */       ac20.setAae036(HBUtil.getSysdate());
/* 271 */       ac20.setEzd001("00");
/* 272 */       ac20.setAae002(syscal.getOpym());
/* 273 */       ac20.setAac013(this.savedto.getAac013());
/*     */       
/* 275 */       sess.save(ac20);
/*     */     } 
/*     */     
/* 278 */     String hql2 = "from Ac02 ac where ac.aac001=:aac001 and ac.aae140='17'";
/* 279 */     Query query2 = sess.createQuery(hql2);
/* 280 */     query2.setLong("aac001", this.savedto.getAac001().longValue());
/* 281 */     Ac02 ac02_17 = (Ac02)query2.uniqueResult();
/*     */     
/* 283 */     String hql3 = "from Ac20 ac where ac.aac001=:aac001 and ac.aae140='17'";
/* 284 */     Query query3 = sess.createQuery(hql3);
/* 285 */     query3.setLong("aac001", this.savedto.getAac001().longValue());
/* 286 */     Ac20 ac20_17 = (Ac20)query3.uniqueResult();
/*     */     
/* 288 */     if (ac02_17 == null && ac20_17 == null) {
/*     */       
/* 290 */       Ac02 ac02_1 = new Ac02();
/* 291 */       Long aaz159_1 = Long.valueOf(HBUtil.getSequence("SQ_AAZ159"));
/* 292 */       ac02_1.setAaz159(aaz159_1);
/* 293 */       ac02_1.setAaz308(Long.valueOf(0L));
/* 294 */       ac02_1.setEaz132("1");
/* 295 */       ac02_1.setAaa027("330400");
/* 296 */       ac02_1.setAac001(this.savedto.getAac001());
/* 297 */       ac02_1.setAae140("17");
/* 298 */       ac02_1.setAae030(syscal.getOpym());
/* 299 */       ac02_1.setAic001(Long.valueOf(0L));
/* 300 */       ac02_1.setAac033(syscal.getOpym());
/* 301 */       ac02_1.setAae206(syscal.getOpym());
/* 302 */       ac02_1.setEac070("2");
/* 303 */       ac02_1.setAac008("1");
/* 304 */       ac02_1.setAab050(syscal.getOpym());
/* 305 */       ac02_1.setAae011("linfj");
/* 306 */       ac02_1.setAae036(HBUtil.getSysdate());
/* 307 */       ac02_1.setEac086("1");
/* 308 */       ac02_1.setAae002(syscal.getOpym());
/* 309 */       sess.save(ac02_1);
/*     */ 
/*     */       
/* 312 */       Ac20 ac20_1 = new Ac20();
/* 313 */       ac20_1.setAaz157(Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/* 314 */       ac20_1.setAaz159(aaz159_1);
/* 315 */       ac20_1.setAaz308(Long.valueOf(0L));
/* 316 */       ac20_1.setEaz132("1");
/* 317 */       ac20_1.setAaa027("330400");
/* 318 */       ac20_1.setAaz001(this.savedto.getAaz001());
/* 319 */       ac20_1.setAac001(this.savedto.getAac001());
/* 320 */       ac20_1.setAae140("17");
/* 321 */       ac20_1.setEac066("10");
/* 322 */       ac20_1.setAac013("2");
/* 323 */       ac20_1.setAaz289(Long.valueOf("2102"));
/* 324 */       ac20_1.setAab033("2");
/* 325 */       ac20_1.setAae030(syscal.getOpym());
/* 326 */       ac20_1.setAic020(Double.valueOf("0.0"));
/* 327 */       ac20_1.setAac031("3");
/* 328 */       ac20_1.setAae011("linfj");
/* 329 */       ac20_1.setAae036(HBUtil.getSysdate());
/* 330 */       ac20_1.setEzd001("00");
/* 331 */       ac20_1.setAae002(syscal.getOpym());
/* 332 */       ac20_1.setAac013(this.savedto.getAac013());
/* 333 */       sess.save(ac20_1);
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 341 */     String hql1111 = " from Ac60 a where a.id.aac001=:aac001 and a.id.eae003='12' ";
/* 342 */     Query query1111 = sess.createQuery(hql1111);
/* 343 */     query1111.setLong("aac001", this.savedto.getAac001().longValue());
/* 344 */     Ac60 ac60 = (Ac60)query1111.uniqueResult();
/* 345 */     if (ac60 != null) {
/* 346 */       icn1.setEie002("1");
/*     */     } else {
/* 348 */       icn1.setEie002("0");
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 357 */     sess.flush();
/* 358 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public List<OldBenfitconfirmDTO> basicVerify(Long aac001) throws AppException {
/* 363 */     HBSession session = HBUtil.getHBSession();
/* 364 */     CommonQueryBS query = new CommonQueryBS();
/* 365 */     query.setConnection(session.connection());
/* 366 */     String sql = "select (select a.aaa103  from Aa10 a where a.aaa102= t.eae003 and a.aaa100='EAE003'   )  eae003 , (select a.aaa103  from Aa10 a where a.aaa102= t.aae116 and a.aaa100='AAE116'   )  aae116 , t.eae007 from ac60 t  where t.aac001= " + aac001 + 
/* 367 */       "and t.eae003 not in (select b.eae003 from Acd7 b where b.aac001=" + aac001 + " and b.eae003='10' and b.eac059='1003' and b.eac060='100305')";
/* 368 */     query.setQuerySQL(sql);
/* 369 */     Vector<?> vector = query.query();
/* 370 */     Iterator<?> iterator = vector.iterator();
/* 371 */     List<OldBenfitconfirmDTO> dtolist = new ArrayList<OldBenfitconfirmDTO>();
/* 372 */     while (iterator.hasNext()) {
/* 373 */       HashMap tmp = (HashMap)iterator.next();
/* 374 */       OldBenfitconfirmDTO dto = new OldBenfitconfirmDTO();
/* 375 */       CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 376 */       dtolist.add(dto);
/*     */     } 
/*     */     
/* 379 */     return dtolist;
/*     */   }
/*     */ 
/*     */   
/*     */   public List<OldBenfitconfirmDTO> getEae003(String aac001) throws AppException {
/* 384 */     HBSession session = HBUtil.getHBSession();
/* 385 */     CommonQueryBS query = new CommonQueryBS();
/* 386 */     query.setConnection(session.connection());
/* 387 */     String sql = "select d.aac003,d.aae135,c.aaa037 eae003,b.aae019 from ac82 a,ac83 b,aa17 c,ac01 d where a.eaz047 = b.eaz047 and b.aaa036 = c.aaa036 and a.aae002 = to_char(sysdate,'yyyymm') and a.aac001 = d.aac001 and a.aac001 = " + 
/* 388 */       aac001;
/* 389 */     query.setQuerySQL(sql);
/* 390 */     Vector<?> vector = query.query();
/* 391 */     Iterator<?> iterator = vector.iterator();
/* 392 */     List<OldBenfitconfirmDTO> dtolist = new ArrayList<OldBenfitconfirmDTO>();
/* 393 */     while (iterator.hasNext()) {
/* 394 */       HashMap tmp = (HashMap)iterator.next();
/* 395 */       OldBenfitconfirmDTO dto = new OldBenfitconfirmDTO();
/* 396 */       CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 397 */       dtolist.add(dto);
/*     */     } 
/*     */     
/* 400 */     return dtolist;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public OldBenfitconfirmDTO calculateBenefit(OldBenfitconfirmDTO dto) throws AppException {
/* 408 */     SysCal syscal = new SysCal();
/* 409 */     int month = DateUtil.monthsBetween(dto.getEae007()
/* 410 */         .intValue(), syscal.getPjym().intValue()) + 1;
/* 411 */     if (month < 0) {
/* 412 */       month = 0;
/*     */     }
/*     */     
/* 415 */     dto.setEac062(Integer.valueOf(month));
/*     */ 
/*     */     
/* 418 */     dto.setEac063(Double.valueOf(Arith.round(Arith.mul(dto.getEic009().doubleValue(), month), 2)));
/*     */     
/* 420 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public OldBenfitconfirmDTO searchperson(Long aac001) throws AppException {
/* 426 */     OldBenfitconfirmDTO dto = new OldBenfitconfirmDTO();
/* 427 */     HBSession sess = HBUtil.getHBSession();
/* 428 */     String hql = "from Ac20 a where a.aac001=:aac001 and a.aae140='12' ";
/* 429 */     Query query = sess.createQuery(hql);
/* 430 */     query.setLong("aac001", aac001.longValue());
/* 431 */     Ac20 ac20 = (Ac20)query.uniqueResult();
/* 432 */     if (ac20 != null) {
/* 433 */       CopyIgnoreProperty.copy(ac20, dto);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 438 */     dto.setAic162t((new SysCal()).getPjym());
/* 439 */     dto.setAic162(DateUtil.compactStringToDate((new SysCal()).getPjym() + "01"));
/*     */ 
/*     */     
/* 442 */     String hql1 = " from Ac60 a where a.id.aac001=:aac001 and a.id.eae003='12' ";
/* 443 */     Query query1 = sess.createQuery(hql1);
/* 444 */     query1.setLong("aac001", aac001.longValue());
/* 445 */     Ac60 ac60 = (Ac60)query1.uniqueResult();
/*     */     
/* 447 */     if (ac60 != null) {
/* 448 */       CopyIgnoreProperty.copy(ac60, dto);
/* 449 */       OldAgeArchivesAlterEventBS orgInfoPublicBS = new OldAgeArchivesAlterEventBS();
/* 450 */       SaveOrgInsDTO orgInfoPublicDTO = orgInfoPublicBS.getInfoByAaz001(ac60.getAaz001());
/* 451 */       dto.setAab001(orgInfoPublicDTO.getAab001());
/* 452 */       dto.setAab004(orgInfoPublicDTO.getAab004());
/*     */     } 
/* 454 */     return dto;
/*     */   }
/*     */   
/*     */   public Integer findoldperson_record(Long aac001, Long eae007) throws AppException {
/* 458 */     Integer month = null;
/* 459 */     Long now_time = (new SysCal()).getPyym();
/* 460 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 462 */     String hql = "from Ac61 ac where ac.aac001=:aac001";
/* 463 */     Query query = sess.createQuery(hql);
/*     */     
/* 465 */     query.setLong("aac001", aac001.longValue());
/* 466 */     List<Ac61> list = query.list();
/* 467 */     if (list != null && !list.isEmpty()) {
/* 468 */       for (Ac61 a : list) {
/* 469 */         if (a != null && a.getAaa036().equals("120001")) {
/* 470 */           if (a.getAae041().longValue() < now_time.intValue()) {
/*     */             
/* 472 */             month = Integer.valueOf(1); break;
/*     */           } 
/*     */           continue;
/*     */         } 
/* 476 */         month = Integer.valueOf(0);
/*     */       } 
/*     */     } else {
/*     */       
/* 480 */       month = Integer.valueOf(0);
/*     */     } 
/* 482 */     sess.flush();
/* 483 */     return month;
/*     */   }
/*     */   public Integer findoldperson_record1(Long aac001) throws AppException {
/* 486 */     Integer month = null;
/* 487 */     Long now_time = (new SysCal()).getPyym();
/* 488 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 490 */     String hql = "from Ac61 ac where ac.aac001=:aac001";
/* 491 */     Query query = sess.createQuery(hql);
/*     */     
/* 493 */     query.setLong("aac001", aac001.longValue());
/* 494 */     List<Ac61> list = query.list();
/* 495 */     if (list != null && !list.isEmpty()) {
/* 496 */       for (Ac61 a : list) {
/* 497 */         if (a != null && a.getAaa036().equals("120001")) {
/* 498 */           if (a.getAae041().longValue() < now_time.intValue()) {
/*     */             
/* 500 */             month = Integer.valueOf(1); break;
/*     */           } 
/*     */           continue;
/*     */         } 
/* 504 */         month = Integer.valueOf(0);
/*     */       } 
/*     */     } else {
/*     */       
/* 508 */       month = Integer.valueOf(0);
/*     */     } 
/* 510 */     sess.flush();
/* 511 */     return month;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer findperson_age(Long aac001, Long eae007) throws AppException {
/* 522 */     Long aac006 = null;
/* 523 */     Integer aa = null;
/*     */ 
/*     */     
/* 526 */     HBSession sess = HBUtil.getHBSession();
/* 527 */     String hql = "from Ac01 a where a.aac001=:aac001";
/* 528 */     Query query = sess.createQuery(hql);
/* 529 */     query.setLong("aac001", aac001.longValue());
/* 530 */     Ac01 ac01 = (Ac01)query.uniqueResult();
/* 531 */     aac006 = ac01.getAac006();
/* 532 */     Integer birthDay = DateUtil.getYM(DateUtil.compactStringToDate(String.valueOf(aac006)));
/*     */     
/* 534 */     int pp = 1;
/* 535 */     pp = Integer.parseInt(eae007.toString());
/* 536 */     Date birthDay1 = DateUtil.compactStringToDate(String.valueOf(aac006));
/* 537 */     pp = DateUtil.addMonths(pp, -1);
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
/* 592 */     String s = Integer.toString(pp);
/*     */ 
/*     */     
/* 595 */     long yearNow = Long.valueOf(s.substring(0, 4)).longValue() * 12L;
/* 596 */     long monthNow = Long.valueOf(s.substring(4, 6)).longValue();
/*     */     
/* 598 */     long dayOfMonthNow = yearNow + monthNow;
/*     */     
/* 600 */     long yearBirth = Long.valueOf(birthDay.toString().substring(0, 4)).longValue() * 12L;
/* 601 */     long monthBirth = Long.valueOf(birthDay.toString().substring(4, 6)).longValue();
/* 602 */     long dayOfMonthBirth = yearBirth + monthBirth;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 608 */     Long age = Long.valueOf((dayOfMonthNow - dayOfMonthBirth) / 12L);
/*     */ 
/*     */     
/* 611 */     if (age.longValue() > 70L) {
/* 612 */       aa = Integer.valueOf("56");
/*     */     } else {
/* 614 */       SQLQuery sQLQuery = sess.createSQLQuery(" select to_char(a.eia016) from iaa4 a where a.eia015=:age ");
/* 615 */       sQLQuery.setLong("age", age.longValue());
/* 616 */       sQLQuery.uniqueResult();
/* 617 */       String asa = (String)sQLQuery.uniqueResult();
/* 618 */       aa = new Integer(asa);
/*     */     } 
/*     */ 
/*     */     
/* 622 */     return aa;
/*     */   }
/*     */   
/*     */   public Ac01 foundsfz(Long aac001) throws AppException {
/* 626 */     Ac01 ac01_1 = new Ac01();
/* 627 */     String aae135 = null;
/* 628 */     Long aac006 = null;
/* 629 */     Long aaa = null;
/* 630 */     HBSession sess = HBUtil.getHBSession();
/* 631 */     String hql = "from Ac01 a where a.aac001=:aac001";
/* 632 */     Query query = sess.createQuery(hql);
/* 633 */     query.setLong("aac001", aac001.longValue());
/* 634 */     Ac01 ac01 = (Ac01)query.uniqueResult();
/* 635 */     aae135 = ac01.getAae135();
/* 636 */     aac006 = ac01.getAac006();
/* 637 */     if (aae135.substring(0, 6).equals("330402") || aae135.substring(0, 6).equals("330411")) {
/*     */       
/* 639 */       aaa = new Long(1L);
/*     */     } else {
/* 641 */       aaa = new Long(2L);
/*     */     } 
/*     */     
/* 644 */     ac01_1.setAac006(aac006);
/* 645 */     ac01_1.setAac007(aaa);
/* 646 */     return ac01_1;
/*     */   }
/*     */ 
/*     */   
/*     */   public Long findaac006(Long aac001) throws AppException {
/* 651 */     Long aac006 = null;
/*     */     
/* 653 */     HBSession sess = HBUtil.getHBSession();
/* 654 */     String hql = "from Ac01 a where a.aac001=:aac001";
/* 655 */     Query query = sess.createQuery(hql);
/* 656 */     query.setLong("aac001", aac001.longValue());
/* 657 */     Ac01 ac01 = (Ac01)query.uniqueResult();
/* 658 */     aac006 = ac01.getAac006();
/*     */     
/* 660 */     return aac006;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String findaac013(Long aac001) throws AppException {
/* 666 */     HBSession sess = HBUtil.getHBSession();
/* 667 */     String hql = "from Ac02 a where a.aac001=:aac001 and aae140='12' and aac008='1'";
/* 668 */     Query query = sess.createQuery(hql);
/* 669 */     query.setLong("aac001", aac001.longValue());
/* 670 */     Ac02 ac02 = (Ac02)query.uniqueResult();
/* 671 */     String hq2 = "from Ac20 a where a.aaz159=:aaz159";
/* 672 */     Query query2 = sess.createQuery(hq2);
/* 673 */     query2.setLong("aaz159", ac02.getAaz159().longValue());
/* 674 */     Ac20 ac20 = (Ac20)query2.uniqueResult();
/*     */     
/* 676 */     return ac20.getAac013();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BenefitOncePayFormDTO takeBindingBankCard(Long aac001) throws AppException {
/* 687 */     BenefitOncePayFormDTO dto = new BenefitOncePayFormDTO();
/* 688 */     String sql_kc54 = "select aae008 ,aae010,eaz049,aae009  from kc54 where aac001='" + aac001 + "'" + 
/* 689 */       " and (aae145='11' or aae145 ='51')and eaz050='1' and aae100='1'";
/* 690 */     HBSession sess = HBUtil.getHBSession();
/* 691 */     SQLQuery sQLQuery = sess.createSQLQuery(sql_kc54);
/* 692 */     Iterator<Object[]> ite = sQLQuery.list().iterator();
/* 693 */     if (ite.hasNext()) {
/* 694 */       Object[] obj = ite.next();
/* 695 */       if (obj[0] != null && !obj[0].equals("")) {
/* 696 */         dto.setAae008(obj[0].toString());
/* 697 */         dto.setAae010(obj[1].toString());
/* 698 */         if (obj[2] != null) {
/* 699 */           dto.setEaz049(obj[2].toString());
/*     */         }
/* 701 */         dto.setAae009(obj[3].toString());
/*     */       } 
/*     */     } 
/* 704 */     return dto;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\suburbiamgmt\bs\OldBenfitconfirmBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
