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
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.injury.bs.BenefitPayQueryDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.OldAgeArchivesAlterEventBS;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.Benfitconfirm222SaveDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.ListDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.OldBenfitconfirmBS;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.OldBenfitconfirmDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.entity.Icn1;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.entity.Icn2;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.entity.Icn2Id;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.entity.Icn8;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.common.qmcb.QmcbService;
/*     */ import com.insigma.siis.local.module.oldagemgmt.chengxiangjubao.Icn8DTO;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.text.DecimalFormat;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Date;
/*     */ import java.util.HashMap;
/*     */ import java.util.HashSet;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Set;
/*     */ import java.util.Vector;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ public class Benfitconfirm222BS extends BSSupport implements IEvent {
/*     */   private List<BenefitConfirmItemDTO> items;
/*     */   
/*     */   public List<BenefitConfirmItemDTO> getItems() {
/*  54 */     return this.items;
/*     */   }
/*     */   private Benfitconfirm222SaveDTO savedto;
/*     */   public void setItems(List<BenefitConfirmItemDTO> items) {
/*  58 */     this.items = items;
/*     */   }
/*     */   
/*     */   public Benfitconfirm222SaveDTO getSavedto() {
/*  62 */     return this.savedto;
/*     */   }
/*     */   
/*     */   public void setSavedto(Benfitconfirm222SaveDTO savedto) {
/*  66 */     this.savedto = savedto;
/*     */   }
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/*  70 */     HBSession sess = HBUtil.getHBSession();
/*     */ 
/*     */     
/*  73 */     String hql1 = "from Icn1 a where a.aaz308=:aaz308";
/*  74 */     Query query1 = sess.createQuery(hql1);
/*  75 */     query1.setLong("aaz308", aaz308.longValue());
/*  76 */     Icn1 icn1 = (Icn1)query1.uniqueResult();
/*  77 */     Ac72 ac72 = (Ac72)sess.load(Ac72.class, aaz308);
/*     */     
/*  79 */     this.savedto = new Benfitconfirm222SaveDTO();
/*     */ 
/*     */ 
/*     */     
/*  83 */     CopyEventBeanExtends.copy(icn1, this.savedto);
/*  84 */     CopyEventBeanExtends.copy(ac72, this.savedto);
/*     */     
/*  86 */     String hql = "from Ac73 ac where ac.id.aaz308=:aaz308";
/*  87 */     Query query = sess.createQuery(hql);
/*  88 */     query.setLong("aaz308", aaz308.longValue());
/*  89 */     List<Ac73> list = query.list();
/*  90 */     this.items = new ArrayList<BenefitConfirmItemDTO>();
/*  91 */     for (Ac73 a : list) {
/*  92 */       BenefitConfirmItemDTO dto = new BenefitConfirmItemDTO();
/*  93 */       dto.setAaz308(a.getId().getAaz308());
/*  94 */       dto.setAaa036(a.getId().getAaa036());
/*  95 */       dto.setAae019(a.getAae019());
/*  96 */       this.items.add(dto);
/*     */     } 
/*     */   }
/*     */   
/*     */   public void audit() throws AppException {
/* 101 */     HBSession sess = HBUtil.getHBSession();
/* 102 */     Long eae007 = null;
/* 103 */     String hql = "from Ac60 ac where ac.id.aac001=:aac001 and ac.id.eae003='12'";
/* 104 */     Query query = sess.createQuery(hql);
/* 105 */     query.setLong("aac001", this.savedto.getAac001().longValue());
/* 106 */     Ac60 ac60 = (Ac60)query.uniqueResult();
/* 107 */     if (ac60 == null) {
/* 108 */       ac60 = new Ac60();
/* 109 */       BeanUtil.propertyCopy(this.savedto, ac60);
/* 110 */       Ac60Id id = new Ac60Id();
/* 111 */       id.setAac001(this.savedto.getAac001());
/* 112 */       id.setEae003("12");
/* 113 */       ac60.setId(id);
/* 114 */       ac60.setAaz001(this.savedto.getAae199());
/* 115 */       ac60.setAae116("0");
/*     */       
/* 117 */       sess.save(ac60);
/*     */     } else {
/* 119 */       eae007 = ac60.getEae007();
/* 120 */       BeanUtil.propertyCopy(this.savedto, ac60);
/* 121 */       Ac60Id id = new Ac60Id();
/* 122 */       id.setAac001(this.savedto.getAac001());
/* 123 */       id.setEae003("12");
/* 124 */       ac60.setId(id);
/* 125 */       ac60.setAaz001(this.savedto.getAae199());
/* 126 */       ac60.setAae116("0");
/*     */ 
/*     */       
/* 129 */       ac60.setEae007(eae007);
/* 130 */       sess.update(ac60);
/*     */     } 
/*     */     
/* 133 */     hql = "from Icn2 a where a.id.aac001=:aac001 and a.id.aae140='12'";
/* 134 */     query = sess.createQuery(hql);
/* 135 */     query.setLong("aac001", this.savedto.getAac001().longValue());
/* 136 */     Icn2 icn2 = (Icn2)query.uniqueResult();
/* 137 */     if (icn2 == null) {
/* 138 */       icn2 = new Icn2();
/* 139 */       BeanUtil.propertyCopy(this.savedto, icn2);
/* 140 */       Icn2Id icn2id = new Icn2Id();
/* 141 */       icn2id.setAac001(this.savedto.getAac001());
/* 142 */       icn2id.setAae140(this.savedto.getAae140());
/* 143 */       icn2.setId(icn2id);
/* 144 */       sess.save(icn2);
/*     */     } else {
/* 146 */       Date aic162 = icn2.getAic162();
/* 147 */       BeanUtil.propertyCopy(this.savedto, icn2);
/* 148 */       Icn2Id icn2id = new Icn2Id();
/* 149 */       icn2id.setAac001(this.savedto.getAac001());
/* 150 */       icn2id.setAae140(this.savedto.getAae140());
/* 151 */       icn2.setAic162(aic162);
/* 152 */       icn2.setId(icn2id);
/* 153 */       sess.update(icn2);
/*     */     } 
/*     */ 
/*     */     
/* 157 */     hql = "from Ac61 ac where ac.aac001=:aac001 and ac.aaa036 in (select a.aaa036 from Aa17 a where a.eae003='12')";
/* 158 */     query = sess.createQuery(hql);
/* 159 */     query.setLong("aac001", this.savedto.getAac001().longValue());
/* 160 */     List<Ac61> list = query.list();
/* 161 */     if (list != null && !list.isEmpty()) {
/* 162 */       for (Ac61 a : list) {
/* 163 */         sess.delete(a);
/*     */       }
/*     */     }
/* 166 */     sess.flush();
/*     */     
/* 168 */     for (BenefitConfirmItemDTO dto : this.items) {
/* 169 */       Ac61 ac61 = new Ac61();
/* 170 */       ac61.setAaz179(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ179"))));
/* 171 */       ac61.setAac001(this.savedto.getAac001());
/* 172 */       ac61.setAaa036(dto.getAaa036());
/* 173 */       ac61.setAae019(dto.getAae019());
/* 174 */       if (dto.getAaa036().equals("122595") || dto.getAaa036().equals("122596") || 
/* 175 */         dto.getAaa036().equals("122597") || 
/* 176 */         dto.getAaa036().equals("122598") || 
/* 177 */         dto.getAaa036().equals("122599") || 
/* 178 */         dto.getAaa036().equals("122600") || 
/* 179 */         dto.getAaa036().equals("122601") || 
/* 180 */         dto.getAaa036().equals("122602") || 
/* 181 */         dto.getAaa036().equals("122603") || 
/* 182 */         dto.getAaa036().equals("122604")) {
/*     */         
/* 184 */         ac61.setAae041(Long.valueOf(this.savedto.getEae007()));
/*     */       } else {
/* 186 */         ac61.setAae041(eae007);
/*     */       } 
/*     */       
/* 189 */       sess.save(ac61);
/*     */     } 
/*     */     
/* 192 */     (new QmcbService()).qmcb_send(Long.valueOf(OpLogManager.getOpseno()));
/*     */   }
/*     */   
/*     */   public List<OldBenfitconfirmDTO> basicVerify(Long aac001) throws AppException {
/* 196 */     HBSession session = HBUtil.getHBSession();
/* 197 */     CommonQueryBS query = new CommonQueryBS();
/* 198 */     query.setConnection(session.connection());
/* 199 */     String sql = "select (select a.aaa103  from Aa10 a where a.aaa102= t.eae003 and a.aaa100='EAE003'   )  eae003 , (select a.aaa103  from Aa10 a where a.aaa102= t.aae116 and a.aaa100='AAE116'   )  aae116 , t.eae007 from ac60 t  where t.aac001= " + aac001;
/* 200 */     query.setQuerySQL(sql);
/* 201 */     Vector<?> vector = query.query();
/* 202 */     Iterator<?> iterator = vector.iterator();
/* 203 */     List<OldBenfitconfirmDTO> dtolist = new ArrayList<OldBenfitconfirmDTO>();
/* 204 */     while (iterator.hasNext()) {
/* 205 */       HashMap tmp = (HashMap)iterator.next();
/* 206 */       OldBenfitconfirmDTO dto = new OldBenfitconfirmDTO();
/* 207 */       CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 208 */       dtolist.add(dto);
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 213 */     return dtolist;
/*     */   }
/*     */ 
/*     */   
/*     */   public OldBenfitconfirmDTO searchperson(Long aac001) throws AppException {
/* 218 */     OldBenfitconfirmDTO dto = new OldBenfitconfirmDTO();
/* 219 */     HBSession sess = HBUtil.getHBSession();
/* 220 */     String hql = "from Ac20 a where a.aac001=:aac001 and a.aae140='12' ";
/* 221 */     Query query = sess.createQuery(hql);
/* 222 */     query.setLong("aac001", aac001.longValue());
/* 223 */     Ac20 ac20 = (Ac20)query.uniqueResult();
/* 224 */     if (ac20 != null) {
/* 225 */       CopyIgnoreProperty.copy(ac20, dto);
/*     */     }
/* 227 */     dto.setAic162t((new SysCal()).getPjym());
/* 228 */     dto.setAic162(DateUtil.compactStringToDate((new SysCal()).getPjym() + "01"));
/*     */ 
/*     */     
/* 231 */     String hql1 = " from Ac60 a where a.id.aac001=:aac001 and a.id.eae003='12' ";
/* 232 */     Query query1 = sess.createQuery(hql1);
/* 233 */     query1.setLong("aac001", aac001.longValue());
/* 234 */     Ac60 ac60 = (Ac60)query1.uniqueResult();
/*     */     
/* 236 */     if (ac60 == null) {
/* 237 */       throw new AppException("璇ヤ汉鏈€€浼?);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 242 */     if (ac60 != null) {
/* 243 */       CopyIgnoreProperty.copy(ac60, dto);
/* 244 */       OldAgeArchivesAlterEventBS orgInfoPublicBS = new OldAgeArchivesAlterEventBS();
/* 245 */       SaveOrgInsDTO orgInfoPublicDTO = orgInfoPublicBS.getInfoByAaz001(ac60.getAaz001());
/* 246 */       dto.setAab001(orgInfoPublicDTO.getAab001());
/* 247 */       dto.setAab004(orgInfoPublicDTO.getAab004());
/*     */     } 
/*     */     
/* 250 */     String hql2 = " from Icn2 a where a.id.aac001=:aac001";
/* 251 */     Query query2 = sess.createQuery(hql2);
/* 252 */     query2.setLong("aac001", aac001.longValue());
/* 253 */     Icn2 icn2 = (Icn2)query2.uniqueResult();
/* 254 */     if (icn2 != null) {
/* 255 */       CopyIgnoreProperty.copy(icn2, dto);
/*     */ 
/*     */ 
/*     */       
/* 259 */       Date date = icn2.getAic162();
/* 260 */       String aic162t = DateUtil.dateToCompactString(date);
/* 261 */       dto.setAic162t(Long.valueOf(Long.valueOf(aic162t).longValue() / 100L));
/* 262 */       dto.setAic162(date);
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 267 */     String hql3 = "from Ac61 ac where ac.aac001=:aac001 and ac.aaa036 in (select a.aaa036 from Aa17 a where a.eae003='12')";
/* 268 */     Query query3 = sess.createQuery(hql3);
/* 269 */     query3.setLong("aac001", aac001.longValue());
/* 270 */     List<Ac61> list3 = query3.list();
/* 271 */     if (list3 != null && !list3.isEmpty()) {
/* 272 */       for (Ac61 a : list3) {
/* 273 */         if (a.getAaa036().equals("122595") || a.getAaa036().equals("122597")) {
/* 274 */           throw new AppException("璇ヤ汉宸茬粡鏄?22浜哄憳锛岃鍘婚噸鍏堣鍙?22浜哄憳妯″潡鏍稿畾锛?);
/*     */         }
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/* 280 */     return dto;
/*     */   }
/*     */   
/*     */   public List<Icn8DTO> search222person(Long aac001) throws AppException {
/* 284 */     HBSession sess = HBUtil.getHBSession();
/* 285 */     List<Icn8DTO> dtolist = new ArrayList<Icn8DTO>();
/*     */     
/* 287 */     String hql2 = "from Icn8 ac where ac.id.aac001=:aac001 ";
/* 288 */     Query query2 = sess.createQuery(hql2);
/* 289 */     query2.setLong("aac001", aac001.longValue());
/* 290 */     List<Icn8> list_Icn8 = query2.list();
/* 291 */     if (list_Icn8.isEmpty()) {
/* 292 */       throw new AppException("璇ヤ汉鍛樺湪寰佺即鏃犲弬鍔犲悇绫诲伐浣滄椂闂存锛岃鍏堝綍鍏ワ紒");
/*     */     }
/*     */     
/* 295 */     for (int i = 0; i < list_Icn8.size(); i++) {
/* 296 */       Icn8DTO icn8dto = new Icn8DTO();
/* 297 */       CopyIgnoreProperty.copy(list_Icn8.get(i), icn8dto);
/* 298 */       CopyIgnoreProperty.copy(((Icn8)list_Icn8.get(i)).getId(), icn8dto);
/* 299 */       dtolist.add(icn8dto);
/*     */     } 
/* 301 */     return dtolist;
/*     */   }
/*     */   public OldBenfitconfirmDTO calculateBenefit(Long aac001, Long eae007, String aac013, String enc010, Long aae201) throws AppException {
/* 304 */     OldBenfitconfirmDTO dto = new OldBenfitconfirmDTO();
/*     */     
/* 306 */     SysCal syscal = new SysCal();
/*     */ 
/*     */     
/* 309 */     HBSession sess = HBUtil.getHBSession();
/*     */ 
/*     */     
/* 312 */     Set<Long> dtolist = new HashSet<Long>();
/*     */     
/* 314 */     String hql2 = "from Icn8 ac where ac.id.aac001=:aac001 ";
/* 315 */     Query query2 = sess.createQuery(hql2);
/* 316 */     query2.setLong("aac001", aac001.longValue());
/* 317 */     List<Icn8> list_Icn8 = query2.list();
/*     */ 
/*     */     
/* 320 */     Integer month = Integer.valueOf(0);
/* 321 */     if (list_Icn8.size() == 1) {
/* 322 */       month = Integer.valueOf(((Icn8)list_Icn8.get(0)).getAae009().intValue());
/*     */     } else {
/* 324 */       for (int k = 0; k < list_Icn8.size(); k++) {
/* 325 */         if (!((Icn8)list_Icn8.get(k)).getId().getEnc001().equals("01")) {
/* 326 */           Integer start = Integer.valueOf(((Icn8)list_Icn8.get(k)).getId().getAae007().intValue());
/* 327 */           Integer end = Integer.valueOf(((Icn8)list_Icn8.get(k)).getId().getAae008().intValue());
/* 328 */           for (int m = start.intValue(); m <= end.intValue(); m = DateUtil.addMonths(m, 1)) {
/* 329 */             dtolist.add(new Long(m));
/*     */           }
/*     */         } 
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
/* 361 */       for (int l = 0; l < dtolist.size(); l++) {
/* 362 */         month = Integer.valueOf(month.intValue() + 1);
/*     */       }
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
/* 375 */     String month2 = String.valueOf(month);
/* 376 */     Double Year = Double.valueOf(Math.ceil(Double.valueOf(month2).doubleValue() / 12.0D));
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
/* 389 */     Long aac006 = null;
/* 390 */     OldBenfitconfirmBS bs1 = new OldBenfitconfirmBS();
/* 391 */     aac006 = bs1.findaac006(aac001);
/* 392 */     if (aac006.longValue() < 19510101L) {
/* 393 */       dto.setEnc002(Double.valueOf(1145.0D * Year.doubleValue()));
/* 394 */       dto.setEnc004(Double.valueOf(260.7D * Year.doubleValue()));
/* 395 */     } else if (aac006.longValue() >= 19510101L && aac006.longValue() <= 19511231L) {
/* 396 */       dto.setEnc002(Double.valueOf(1235.0D * Year.doubleValue()));
/* 397 */       dto.setEnc004(Double.valueOf(285.25D * Year.doubleValue()));
/* 398 */     } else if (aac006.longValue() >= 19520101L && aac006.longValue() <= 19521231L) {
/* 399 */       dto.setEnc002(Double.valueOf(Arith.mul(1355.0D, Year.doubleValue())));
/* 400 */       dto.setEnc004(Double.valueOf(Arith.mul(317.0D, Year.doubleValue())));
/* 401 */     } else if (aac006.longValue() >= 19530101L && aac006.longValue() <= 19531231L) {
/* 402 */       dto.setEnc002(Double.valueOf(Arith.mul(1512.5D, Year.doubleValue())));
/* 403 */       dto.setEnc004(Double.valueOf(Arith.mul(358.75D, Year.doubleValue())));
/* 404 */     } else if (aac006.longValue() >= 19540101L && aac006.longValue() <= 19551231L) {
/* 405 */       dto.setEnc002(Double.valueOf(Arith.mul(1700.0D, Year.doubleValue())));
/* 406 */       dto.setEnc004(Double.valueOf(Arith.mul(401.25D, Year.doubleValue())));
/*     */     } else {
/* 408 */       dto.setEnc002(Double.valueOf(Arith.mul(1800.0D, Year.doubleValue())));
/* 409 */       dto.setEnc004(Double.valueOf(Arith.mul(395.0D, Year.doubleValue())));
/*     */     } 
/*     */ 
/*     */     
/* 413 */     dto.setAac022(Long.valueOf(Year.longValue()));
/*     */ 
/*     */ 
/*     */     
/* 417 */     Long aac022 = new Long(0L);
/* 418 */     String hql = "from Icn2 a where a.id.aac001=:aac001 and a.id.aae140='12'";
/* 419 */     Query query = sess.createQuery(hql);
/* 420 */     query.setLong("aac001", aac001.longValue());
/* 421 */     Icn2 icn2 = (Icn2)query.uniqueResult();
/* 422 */     if (icn2 != null)
/*     */     {
/* 424 */       aac022 = icn2.getAac022();
/*     */     }
/*     */ 
/*     */     
/* 428 */     OldBenfitconfirmBS bs22 = new OldBenfitconfirmBS();
/* 429 */     Integer month1 = Integer.valueOf(139);
/* 430 */     if (eae007.longValue() <= 201107L) {
/* 431 */       eae007 = Long.valueOf(201107L);
/*     */     }
/* 433 */     month1 = bs22.findperson_age(aac001, eae007);
/*     */ 
/*     */     
/* 436 */     Long now_time = (new SysCal()).getPyym();
/* 437 */     List<ListDTO> list = new ArrayList<ListDTO>();
/*     */     
/* 439 */     ListDTO listdto = new ListDTO();
/*     */ 
/*     */ 
/*     */     
/* 443 */     listdto.setAaa036("122595");
/*     */     
/* 445 */     listdto.setAae019(Double.valueOf(Arith.div(dto.getEnc002().doubleValue(), month1.intValue(), 2)));
/* 446 */     listdto.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), Arith.div(dto.getEnc002().doubleValue(), month1.intValue(), 2))));
/* 447 */     listdto.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/* 448 */     list.add(listdto);
/*     */     
/* 450 */     ListDTO listdto1 = new ListDTO();
/*     */ 
/*     */ 
/*     */     
/* 454 */     listdto1.setAaa036("122596");
/*     */     
/* 456 */     listdto1.setAae019(Double.valueOf(Arith.div(dto.getEnc004().doubleValue(), month1.intValue(), 2)));
/* 457 */     listdto1.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), Arith.div(dto.getEnc004().doubleValue(), month1.intValue(), 2))));
/* 458 */     listdto1.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/* 459 */     list.add(listdto1);
/*     */ 
/*     */ 
/*     */     
/* 463 */     ListDTO listdto2 = new ListDTO();
/*     */ 
/*     */ 
/*     */     
/* 467 */     listdto2.setAaa036("122599");
/*     */     
/* 469 */     Long year_pay = null;
/* 470 */     Long Year1 = Long.valueOf(Year.longValue());
/* 471 */     if (Year1.longValue() >= 44L) {
/* 472 */       Year1 = new Long(44L);
/*     */     }
/*     */ 
/*     */     
/* 476 */     Long pay = null;
/*     */     
/* 478 */     if (aae201.longValue() >= 15L) {
/* 479 */       if (Year1.longValue() + aae201.longValue() >= 44L) {
/* 480 */         year_pay = Long.valueOf(3L * (44L - aae201.longValue()));
/* 481 */         pay = Long.valueOf((44L - aae201.longValue()) * 3L);
/*     */       } else {
/* 483 */         year_pay = Long.valueOf(3L * Year1.longValue());
/* 484 */         pay = Long.valueOf(Year1.longValue() * 3L);
/*     */       } 
/* 486 */     } else if (aae201.longValue() < 15L) {
/* 487 */       Long Year2 = Long.valueOf(Year1.longValue() + aae201.longValue());
/* 488 */       Long year_pay2 = null;
/* 489 */       Long year_pay3 = null;
/*     */       
/* 491 */       if (Year2.longValue() >= 44L) {
/* 492 */         Year2 = new Long(44L);
/*     */       }
/*     */       
/* 495 */       if (Year2.longValue() < 6L) {
/* 496 */         year_pay2 = Long.valueOf(Year2.longValue() * 1L);
/*     */       }
/* 498 */       else if (6L <= Year2.longValue() && Year2.longValue() < 11L) {
/*     */         
/* 500 */         year_pay2 = Long.valueOf(5L + (Year2.longValue() - 5L) * 2L);
/*     */       }
/* 502 */       else if (Year2.longValue() >= 11L) {
/* 503 */         year_pay2 = Long.valueOf(15L + (Year2.longValue() - 10L) * 3L);
/*     */       } 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 509 */       if (aae201.longValue() < 6L) {
/* 510 */         year_pay3 = Long.valueOf(aae201.longValue() * 1L);
/*     */       }
/* 512 */       else if (6L <= aae201.longValue() && aae201.longValue() < 11L) {
/*     */         
/* 514 */         year_pay3 = Long.valueOf(5L + (aae201.longValue() - 5L) * 2L);
/*     */       }
/* 516 */       else if (aae201.longValue() >= 11L) {
/* 517 */         year_pay3 = Long.valueOf(15L + (aae201.longValue() - 10L) * 3L);
/*     */       } 
/*     */       
/* 520 */       year_pay = Long.valueOf(year_pay2.longValue() - year_pay3.longValue());
/* 521 */       pay = Long.valueOf(Year2.longValue() * 3L - aae201.longValue() * 3L);
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 527 */     listdto2.setAae019(Double.valueOf(year_pay.doubleValue()));
/* 528 */     listdto2.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), year_pay.doubleValue())));
/* 529 */     listdto2.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/* 530 */     list.add(listdto2);
/*     */ 
/*     */ 
/*     */     
/* 534 */     ListDTO listdto3 = new ListDTO();
/* 535 */     listdto3.setAaa036("122601");
/* 536 */     listdto3.setAae019(Double.valueOf(pay.doubleValue()));
/* 537 */     listdto3.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), pay.doubleValue())));
/* 538 */     listdto3.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/* 539 */     list.add(listdto3);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 545 */     String hql3 = "from Ac61 ac where ac.aac001=:aac001 and ac.aaa036 in (select a.aaa036 from Aa17 a where a.eae003='12')";
/*     */     
/* 547 */     Query query3 = sess.createQuery(hql3);
/* 548 */     query3.setLong("aac001", aac001.longValue());
/* 549 */     List<Ac61> list_ac61 = query3.list();
/*     */     
/* 551 */     List<BenefitPayQueryDTO> grid2 = new ArrayList<BenefitPayQueryDTO>();
/* 552 */     BenefitItemDTO benefitItemDTO = null;
/* 553 */     Double aa = Double.valueOf(0.0D);
/* 554 */     Double eic009 = Double.valueOf(0.0D);
/*     */     
/* 556 */     for (Ac61 ac61 : list_ac61) {
/* 557 */       ListDTO dto9 = new ListDTO();
/* 558 */       if (ac61.getAae041().longValue() <= now_time.intValue() && ac61.getAae041() != null && (
/* 559 */         ac61.getAae042() == null || ac61.getAae042().longValue() >= now_time.intValue())) {
/* 560 */         BeanUtil.propertyCopy(ac61, dto9);
/* 561 */         benefitItemDTO = BenefitPayBS.getFixBenefitItem(dto9.getAaa036());
/* 562 */         dto9.setAaa037(benefitItemDTO.getAaa037());
/* 563 */         aa = Double.valueOf(aa.doubleValue() + ac61.getAae019().doubleValue());
/*     */       } 
/*     */ 
/*     */       
/* 567 */       if (dto9.getAaa036() != null) {
/* 568 */         list.add(dto9);
/*     */       }
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 576 */     Double money = Double.valueOf(0.0D);
/* 577 */     Double cal = Double.valueOf(0.0D);
/* 578 */     for (int i = 0; i < list.size(); i++) {
/*     */       
/* 580 */       Query aa17Query = 
/* 581 */         HBUtil.getHBSession()
/* 582 */         .createQuery(
/* 583 */           "select t.aaa037 from Aa17 t where aae140='12' and aaa036=:aaa036");
/* 584 */       aa17Query.setString("aaa036", ((ListDTO)list.get(i)).getAaa036());
/* 585 */       String aaa037 = (String)aa17Query.uniqueResult();
/* 586 */       ((ListDTO)list.get(i)).setAaa037(aaa037);
/* 587 */       money = Double.valueOf(((ListDTO)list.get(i)).getAae019().doubleValue() + money.doubleValue());
/* 588 */       eic009 = Double.valueOf(Math.ceil(money.doubleValue() * 10.0D) / 10.0D);
/* 589 */       DecimalFormat df5 = new DecimalFormat("0.0");
/* 590 */       eic009 = Double.valueOf(df5.format(eic009));
/* 591 */       dto.setEic009(Double.valueOf(df5.format(eic009)));
/* 592 */       cal = Double.valueOf(Arith.round(eic009.doubleValue() - money.doubleValue(), 2));
/*     */     } 
/*     */ 
/*     */     
/* 596 */     ListDTO listdto4 = new ListDTO();
/* 597 */     listdto4.setAaa036("122603");
/* 598 */     listdto4.setAae019(Double.valueOf(Arith.round(eic009.doubleValue() - money.doubleValue(), 2)));
/* 599 */     listdto4.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), Arith.round(eic009.doubleValue() - money.doubleValue(), 2))));
/* 600 */     listdto4.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/* 601 */     list.add(listdto4);
/*     */     
/* 603 */     for (int j = 0; j < list.size(); j++) {
/*     */       
/* 605 */       Query aa17Query = 
/* 606 */         HBUtil.getHBSession()
/* 607 */         .createQuery(
/* 608 */           "select t.aaa037 from Aa17 t where aae140='12' and aaa036=:aaa036");
/* 609 */       aa17Query.setString("aaa036", ((ListDTO)list.get(j)).getAaa036());
/* 610 */       String aaa037 = (String)aa17Query.uniqueResult();
/* 611 */       ((ListDTO)list.get(j)).setAaa037(aaa037);
/*     */     } 
/* 613 */     dto.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/* 614 */     dto.setList(list);
/* 615 */     return dto;
/*     */   }
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/* 620 */     HBSession sess = HBUtil.getHBSession();
/* 621 */     Icn1 icn1 = new Icn1();
/* 622 */     BeanUtil.propertyCopy(this.savedto, icn1);
/* 623 */     icn1.setEie002("1");
/* 624 */     icn1.setAae201(Long.valueOf(12L * this.savedto.getAae201().longValue()));
/* 625 */     sess.save(icn1);
/*     */     
/* 627 */     Ac72 ac72 = new Ac72();
/* 628 */     BeanUtil.propertyCopy(this.savedto, ac72);
/* 629 */     sess.save(ac72);
/*     */     
/* 631 */     for (int i = 0; i < this.items.size(); i++) {
/* 632 */       BenefitConfirmItemDTO dto = this.items.get(i);
/* 633 */       Ac73Id id = new Ac73Id();
/* 634 */       id.setAaz308(dto.getAaz308());
/* 635 */       id.setAaa036(dto.getAaa036());
/* 636 */       Ac73 ac73 = new Ac73();
/* 637 */       ac73.setId(id);
/* 638 */       if (dto.getAae019().doubleValue() != 0.0D) {
/* 639 */         ac73.setAae019(dto.getAae019());
/* 640 */         sess.save(ac73);
/*     */       } 
/*     */     } 
/* 643 */     sess.flush();
/* 644 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void checkJubaoStatus(Long aac001) throws AppException {
/* 653 */     HBSession sess = HBUtil.getHBSession();
/* 654 */     String hql1 = " from Ac60 a where a.id.aac001=:aac001 and a.id.eae003='12' ";
/* 655 */     Query query1 = sess.createQuery(hql1);
/* 656 */     query1.setLong("aac001", aac001.longValue());
/* 657 */     Ac60 ac60 = (Ac60)query1.uniqueResult();
/*     */     
/* 659 */     if (ac60 == null) {
/* 660 */       throw new AppException("璇ヤ汉鏈€€浼?);
/*     */     }
/* 662 */     if (!ac60.getAae116().equals("0"))
/* 663 */       throw new AppException("璇ヤ汉涓嶆槸姝ｅ父鍙戞斁鐘舵€?); 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\suburbiamgmt\bs\Benfitconfirm222BS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
