/*     */ package WEB.com.insigma.siis.local.business.suburbiamgmt.bs;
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
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.injury.bs.BenefitPayQueryDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.OldAgeArchivesAlterEventBS;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.Benfitconfirm222SaveDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.ListDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.NewBenefitConfirmBS;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.OldBenfitconfirmBS;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.OldBenfitconfirmDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.entity.Icn1;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.entity.Icn2;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.entity.Icn2Id;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.entity.Icn8;
/*     */ import com.insigma.siis.local.common.IEvent;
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
/*     */ public class ReBenfitconfirm222BS extends BSSupport implements IEvent {
/*     */   private List<BenefitConfirmItemDTO> items;
/*     */   
/*     */   public List<BenefitConfirmItemDTO> getItems() {
/*  52 */     return this.items;
/*     */   }
/*     */   private Benfitconfirm222SaveDTO savedto;
/*     */   public void setItems(List<BenefitConfirmItemDTO> items) {
/*  56 */     this.items = items;
/*     */   }
/*     */   
/*     */   public Benfitconfirm222SaveDTO getSavedto() {
/*  60 */     return this.savedto;
/*     */   }
/*     */   
/*     */   public void setSavedto(Benfitconfirm222SaveDTO savedto) {
/*  64 */     this.savedto = savedto;
/*     */   }
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/*  68 */     HBSession sess = HBUtil.getHBSession();
/*     */ 
/*     */     
/*  71 */     String hql1 = "from Icn1 a where a.aaz308=:aaz308";
/*  72 */     Query query1 = sess.createQuery(hql1);
/*  73 */     query1.setLong("aaz308", aaz308.longValue());
/*  74 */     Icn1 icn1 = (Icn1)query1.uniqueResult();
/*  75 */     Ac72 ac72 = (Ac72)sess.load(Ac72.class, aaz308);
/*     */     
/*  77 */     this.savedto = new Benfitconfirm222SaveDTO();
/*     */ 
/*     */ 
/*     */     
/*  81 */     CopyEventBeanExtends.copy(icn1, this.savedto);
/*  82 */     CopyEventBeanExtends.copy(ac72, this.savedto);
/*     */     
/*  84 */     String hql = "from Ac73 ac where ac.id.aaz308=:aaz308";
/*  85 */     Query query = sess.createQuery(hql);
/*  86 */     query.setLong("aaz308", aaz308.longValue());
/*  87 */     List<Ac73> list = query.list();
/*  88 */     this.items = new ArrayList<BenefitConfirmItemDTO>();
/*  89 */     for (Ac73 a : list) {
/*  90 */       BenefitConfirmItemDTO dto = new BenefitConfirmItemDTO();
/*  91 */       dto.setAaz308(a.getId().getAaz308());
/*  92 */       dto.setAaa036(a.getId().getAaa036());
/*  93 */       dto.setAae019(a.getAae019());
/*  94 */       this.items.add(dto);
/*     */     } 
/*     */   }
/*     */   
/*     */   public void audit() throws AppException {
/*  99 */     HBSession sess = HBUtil.getHBSession();
/* 100 */     Long eae007 = null;
/* 101 */     String hql = "from Ac60 ac where ac.id.aac001=:aac001 and ac.id.eae003='12'";
/* 102 */     Query query = sess.createQuery(hql);
/* 103 */     query.setLong("aac001", this.savedto.getAac001().longValue());
/* 104 */     Ac60 ac60 = (Ac60)query.uniqueResult();
/* 105 */     if (ac60 == null) {
/* 106 */       ac60 = new Ac60();
/* 107 */       BeanUtil.propertyCopy(this.savedto, ac60);
/* 108 */       Ac60Id id = new Ac60Id();
/* 109 */       id.setAac001(this.savedto.getAac001());
/* 110 */       id.setEae003("12");
/* 111 */       ac60.setId(id);
/* 112 */       ac60.setAaz001(this.savedto.getAae199());
/* 113 */       ac60.setAae116("0");
/*     */       
/* 115 */       sess.save(ac60);
/*     */     } else {
/* 117 */       eae007 = ac60.getEae007();
/* 118 */       BeanUtil.propertyCopy(this.savedto, ac60);
/* 119 */       Ac60Id id = new Ac60Id();
/* 120 */       id.setAac001(this.savedto.getAac001());
/* 121 */       id.setEae003("12");
/* 122 */       ac60.setId(id);
/* 123 */       ac60.setAaz001(this.savedto.getAae199());
/* 124 */       ac60.setAae116("0");
/*     */ 
/*     */       
/* 127 */       ac60.setEae007(eae007);
/* 128 */       sess.update(ac60);
/*     */     } 
/*     */     
/* 131 */     hql = "from Icn2 a where a.id.aac001=:aac001 and a.id.aae140='12'";
/* 132 */     query = sess.createQuery(hql);
/* 133 */     query.setLong("aac001", this.savedto.getAac001().longValue());
/* 134 */     Icn2 icn2 = (Icn2)query.uniqueResult();
/* 135 */     if (icn2 == null) {
/* 136 */       icn2 = new Icn2();
/* 137 */       BeanUtil.propertyCopy(this.savedto, icn2);
/* 138 */       Icn2Id icn2id = new Icn2Id();
/* 139 */       icn2id.setAac001(this.savedto.getAac001());
/* 140 */       icn2id.setAae140(this.savedto.getAae140());
/* 141 */       icn2.setId(icn2id);
/* 142 */       sess.save(icn2);
/*     */     } else {
/*     */       
/* 145 */       Date aic162 = icn2.getAic162();
/* 146 */       this.savedto.setAic162(DateUtil.formatDate(aic162));
/* 147 */       CopyIgnoreProperty.copy(this.savedto, icn2);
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
/*     */   }
/*     */ 
/*     */ 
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
/* 212 */     (new NewBenefitConfirmBS()).checkIsNotAudit(aac001);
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
/* 239 */     if (!ac60.getAae116().equals("0")) {
/* 240 */       throw new AppException("璇ヤ汉涓嶆槸姝ｅ父鍙戞斁鐘舵€?);
/*     */     }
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
/* 256 */       Date date = icn2.getAic162();
/* 257 */       String aic162t = DateUtil.dateToCompactString(date);
/* 258 */       dto.setAic162t(Long.valueOf(Long.valueOf(aic162t).longValue() / 100L));
/* 259 */       dto.setAic162(date);
/*     */     } else {
/* 261 */       throw new AppException("璇ヤ汉鍦ㄥ眳淇濆熀纭€妗ｆ涓棤璁板綍锛?);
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
/* 272 */     return dto;
/*     */   }
/*     */   
/*     */   public List<Icn8DTO> search222person(Long aac001) throws AppException {
/* 276 */     HBSession sess = HBUtil.getHBSession();
/* 277 */     List<Icn8DTO> dtolist = new ArrayList<Icn8DTO>();
/*     */     
/* 279 */     String hql2 = "from Icn8 ac where ac.id.aac001=:aac001 ";
/* 280 */     Query query2 = sess.createQuery(hql2);
/* 281 */     query2.setLong("aac001", aac001.longValue());
/* 282 */     List<Icn8> list_Icn8 = query2.list();
/* 283 */     if (list_Icn8.isEmpty()) {
/* 284 */       throw new AppException("璇ヤ汉鍛樺湪寰佺即鏃犲弬鍔犲悇绫诲伐浣滄椂闂存锛岃鍏堝綍鍏ワ紒");
/*     */     }
/*     */     
/* 287 */     for (int i = 0; i < list_Icn8.size(); i++) {
/* 288 */       Icn8DTO icn8dto = new Icn8DTO();
/* 289 */       CopyIgnoreProperty.copy(list_Icn8.get(i), icn8dto);
/* 290 */       CopyIgnoreProperty.copy(((Icn8)list_Icn8.get(i)).getId(), icn8dto);
/* 291 */       dtolist.add(icn8dto);
/*     */     } 
/* 293 */     return dtolist;
/*     */   }
/*     */ 
/*     */   
/*     */   public OldBenfitconfirmDTO calculateBenefit(Long aac001, Long eae007, String aac013, String enc010, Long aae201) throws AppException {
/* 298 */     OldBenfitconfirmDTO dto = new OldBenfitconfirmDTO();
/*     */     
/* 300 */     SysCal syscal = new SysCal();
/*     */ 
/*     */     
/* 303 */     HBSession sess = HBUtil.getHBSession();
/*     */ 
/*     */     
/* 306 */     Set<Long> dtolist = new HashSet<Long>();
/* 307 */     Set<Long> dtolist1 = new HashSet<Long>();
/*     */     
/* 309 */     String hql2 = "from Icn8 ac where ac.id.aac001=:aac001 ";
/* 310 */     Query query2 = sess.createQuery(hql2);
/* 311 */     query2.setLong("aac001", aac001.longValue());
/* 312 */     List<Icn8> list_Icn8 = query2.list();
/*     */ 
/*     */     
/* 315 */     Integer month = Integer.valueOf(0);
/* 316 */     if (list_Icn8.size() == 1) {
/* 317 */       month = Integer.valueOf(((Icn8)list_Icn8.get(0)).getAae009().intValue());
/*     */     } else {
/* 319 */       int k; for (k = 0; k < list_Icn8.size(); k++) {
/* 320 */         if (!((Icn8)list_Icn8.get(k)).getId().getEnc001().equals("01")) {
/* 321 */           Integer start = Integer.valueOf(((Icn8)list_Icn8.get(k)).getId().getAae007().intValue());
/* 322 */           Integer end = Integer.valueOf(((Icn8)list_Icn8.get(k)).getId().getAae008().intValue());
/* 323 */           for (int m = start.intValue(); m <= end.intValue(); m = DateUtil.addMonths(m, 1)) {
/* 324 */             dtolist.add(new Long(m));
/*     */           }
/*     */         } 
/*     */       } 
/* 328 */       for (k = 0; k < list_Icn8.size(); k++) {
/* 329 */         if (((Icn8)list_Icn8.get(k)).getId().getEnc001().equals("01")) {
/* 330 */           Integer start = Integer.valueOf(((Icn8)list_Icn8.get(k)).getId().getAae007().intValue());
/* 331 */           Integer end = Integer.valueOf(((Icn8)list_Icn8.get(k)).getId().getAae008().intValue());
/* 332 */           for (int m = start.intValue(); m <= end.intValue(); m = DateUtil.addMonths(m, 1)) {
/* 333 */             Long j_1 = Long.valueOf((new StringBuilder(String.valueOf(m))).toString());
/* 334 */             if (dtolist.contains(j_1)) {
/* 335 */               dtolist.remove(j_1);
/*     */             }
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
/* 368 */       for (int l = 0; l < dtolist.size(); l++) {
/* 369 */         month = Integer.valueOf(month.intValue() + 1);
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
/* 382 */     String month2 = String.valueOf(month);
/* 383 */     Double Year = Double.valueOf(Math.ceil(Double.valueOf(month2).doubleValue() / 12.0D));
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
/* 396 */     Long aac006 = null;
/* 397 */     OldBenfitconfirmBS bs1 = new OldBenfitconfirmBS();
/* 398 */     aac006 = bs1.findaac006(aac001);
/* 399 */     if (aac006.longValue() < 19510101L) {
/* 400 */       dto.setEnc002(Double.valueOf(Arith.mul(1145.0D, Year.doubleValue())));
/* 401 */       dto.setEnc004(Double.valueOf(Arith.mul(260.7D, Year.doubleValue())));
/* 402 */     } else if (aac006.longValue() >= 19510101L && aac006.longValue() <= 19511231L) {
/* 403 */       dto.setEnc002(Double.valueOf(Arith.mul(1235.0D, Year.doubleValue())));
/* 404 */       dto.setEnc004(Double.valueOf(Arith.mul(285.25D, Year.doubleValue())));
/* 405 */     } else if (aac006.longValue() >= 19520101L && aac006.longValue() <= 19521231L) {
/* 406 */       dto.setEnc002(Double.valueOf(Arith.mul(1355.0D, Year.doubleValue())));
/* 407 */       dto.setEnc004(Double.valueOf(Arith.mul(317.0D, Year.doubleValue())));
/* 408 */     } else if (aac006.longValue() >= 19530101L && aac006.longValue() <= 19531231L) {
/* 409 */       dto.setEnc002(Double.valueOf(Arith.mul(1512.5D, Year.doubleValue())));
/* 410 */       dto.setEnc004(Double.valueOf(Arith.mul(358.75D, Year.doubleValue())));
/* 411 */     } else if (aac006.longValue() >= 19540101L && aac006.longValue() <= 19551231L) {
/* 412 */       dto.setEnc002(Double.valueOf(Arith.mul(1700.0D, Year.doubleValue())));
/* 413 */       dto.setEnc004(Double.valueOf(Arith.mul(401.25D, Year.doubleValue())));
/*     */     } else {
/* 415 */       dto.setEnc002(Double.valueOf(Arith.mul(1800.0D, Year.doubleValue())));
/* 416 */       dto.setEnc004(Double.valueOf(Arith.mul(395.0D, Year.doubleValue())));
/*     */     } 
/*     */ 
/*     */     
/* 420 */     dto.setAac022(Long.valueOf(Year.longValue()));
/*     */ 
/*     */ 
/*     */     
/* 424 */     Long aac022 = new Long(0L);
/* 425 */     String hql = "from Icn2 a where a.id.aac001=:aac001 and a.id.aae140='12'";
/* 426 */     Query query = sess.createQuery(hql);
/* 427 */     query.setLong("aac001", aac001.longValue());
/* 428 */     Icn2 icn2 = (Icn2)query.uniqueResult();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 436 */     OldBenfitconfirmBS bs22 = new OldBenfitconfirmBS();
/* 437 */     Integer month1 = Integer.valueOf(139);
/* 438 */     if (eae007.longValue() <= 201107L) {
/* 439 */       eae007 = Long.valueOf(201107L);
/*     */     }
/* 441 */     month1 = bs22.findperson_age(aac001, eae007);
/*     */ 
/*     */     
/* 444 */     Long now_time = (new SysCal()).getPyym();
/* 445 */     List<ListDTO> list = new ArrayList<ListDTO>();
/*     */     
/* 447 */     ListDTO listdto = new ListDTO();
/*     */ 
/*     */ 
/*     */     
/* 451 */     listdto.setAaa036("122595");
/*     */     
/* 453 */     listdto.setAae019(Double.valueOf(Arith.div(dto.getEnc002().doubleValue(), month1.intValue(), 2)));
/* 454 */     listdto.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), Arith.div(dto.getEnc002().doubleValue(), month1.intValue(), 2))));
/* 455 */     listdto.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/* 456 */     list.add(listdto);
/*     */     
/* 458 */     ListDTO listdto1 = new ListDTO();
/*     */ 
/*     */ 
/*     */     
/* 462 */     listdto1.setAaa036("122596");
/*     */     
/* 464 */     listdto1.setAae019(Double.valueOf(Arith.div(dto.getEnc004().doubleValue(), month1.intValue(), 2)));
/* 465 */     listdto1.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), Arith.div(dto.getEnc004().doubleValue(), month1.intValue(), 2))));
/* 466 */     listdto1.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/* 467 */     list.add(listdto1);
/*     */ 
/*     */ 
/*     */     
/* 471 */     ListDTO listdto2 = new ListDTO();
/*     */ 
/*     */ 
/*     */     
/* 475 */     listdto2.setAaa036("122599");
/*     */     
/* 477 */     Long year_pay = null;
/* 478 */     Long Year1 = Long.valueOf(Year.longValue());
/* 479 */     if (Year1.longValue() >= 44L) {
/* 480 */       Year1 = new Long(44L);
/*     */     }
/*     */ 
/*     */     
/* 484 */     Long pay = null;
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
/* 505 */     aae201 = Long.valueOf(aae201.longValue() + aac022.longValue());
/* 506 */     if (aae201.longValue() >= 15L) {
/* 507 */       if (Year1.longValue() + aae201.longValue() >= 44L) {
/* 508 */         year_pay = Long.valueOf(3L * (44L - aae201.longValue()));
/* 509 */         pay = Long.valueOf((44L - aae201.longValue()) * 3L);
/*     */       } else {
/* 511 */         year_pay = Long.valueOf(3L * Year1.longValue());
/* 512 */         pay = Long.valueOf(Year1.longValue() * 3L);
/*     */       } 
/* 514 */     } else if (aae201.longValue() < 15L) {
/* 515 */       Long Year2 = Long.valueOf(Year1.longValue() + aae201.longValue());
/* 516 */       Long year_pay2 = null;
/* 517 */       Long year_pay3 = null;
/*     */       
/* 519 */       if (Year2.longValue() >= 44L) {
/* 520 */         Year2 = new Long(44L);
/*     */       }
/*     */       
/* 523 */       if (Year2.longValue() < 6L) {
/* 524 */         year_pay2 = Long.valueOf(Year2.longValue() * 1L);
/*     */       }
/* 526 */       else if (6L <= Year2.longValue() && Year2.longValue() < 11L) {
/*     */         
/* 528 */         year_pay2 = Long.valueOf(5L + (Year2.longValue() - 5L) * 2L);
/*     */       }
/* 530 */       else if (Year2.longValue() >= 11L) {
/* 531 */         year_pay2 = Long.valueOf(15L + (Year2.longValue() - 10L) * 3L);
/*     */       } 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 537 */       if (aae201.longValue() < 6L) {
/* 538 */         year_pay3 = Long.valueOf(aae201.longValue() * 1L);
/*     */       }
/* 540 */       else if (6L <= aae201.longValue() && aae201.longValue() < 11L) {
/*     */         
/* 542 */         year_pay3 = Long.valueOf(5L + (aae201.longValue() - 5L) * 2L);
/*     */       }
/* 544 */       else if (aae201.longValue() >= 11L) {
/* 545 */         year_pay3 = Long.valueOf(15L + (aae201.longValue() - 10L) * 3L);
/*     */       } 
/*     */       
/* 548 */       year_pay = Long.valueOf(year_pay2.longValue() - year_pay3.longValue());
/* 549 */       pay = Long.valueOf(Year2.longValue() * 3L - aae201.longValue() * 3L);
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 555 */     listdto2.setAae019(Double.valueOf(year_pay.doubleValue()));
/* 556 */     listdto2.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), year_pay.doubleValue())));
/* 557 */     listdto2.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/* 558 */     list.add(listdto2);
/*     */ 
/*     */ 
/*     */     
/* 562 */     ListDTO listdto3 = new ListDTO();
/* 563 */     listdto3.setAaa036("122601");
/* 564 */     listdto3.setAae019(Double.valueOf(pay.doubleValue()));
/* 565 */     listdto3.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), pay.doubleValue())));
/* 566 */     listdto3.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/* 567 */     list.add(listdto3);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 573 */     Double aae019old = Double.valueOf(0.0D);
/* 574 */     String hql3 = "from Ac61 ac where ac.aac001=:aac001 and ac.aaa036 in (select a.aaa036 from Aa17 a where a.eae003='12') ";
/*     */     
/* 576 */     Query query3 = sess.createQuery(hql3);
/* 577 */     query3.setLong("aac001", aac001.longValue());
/* 578 */     List<Ac61> list_ac61 = query3.list();
/*     */     
/* 580 */     List<BenefitPayQueryDTO> grid2 = new ArrayList<BenefitPayQueryDTO>();
/* 581 */     BenefitItemDTO benefitItemDTO = null;
/* 582 */     Double aa = Double.valueOf(0.0D);
/* 583 */     Double eic009 = Double.valueOf(0.0D);
/*     */     
/* 585 */     for (Ac61 ac61 : list_ac61) {
/* 586 */       int k = 0;
/* 587 */       for (ListDTO dto12 : list) {
/* 588 */         if (dto12.getAaa036().equals(ac61.getAaa036())) {
/* 589 */           k = 1;
/* 590 */           dto12.setAae019old(ac61.getAae019());
/*     */           break;
/*     */         } 
/*     */       } 
/* 594 */       if (ac61.getAaa036().equals("122603")) {
/* 595 */         aae019old = ac61.getAae019();
/*     */         continue;
/*     */       } 
/* 598 */       if (k == 1) {
/*     */         continue;
/*     */       }
/* 601 */       ListDTO dto9 = new ListDTO();
/* 602 */       if (ac61.getAae041().longValue() <= now_time.intValue() && ac61.getAae041() != null && (
/* 603 */         ac61.getAae042() == null || ac61.getAae042().longValue() >= now_time.intValue())) {
/* 604 */         BeanUtil.propertyCopy(ac61, dto9);
/* 605 */         benefitItemDTO = BenefitPayBS.getFixBenefitItem(dto9.getAaa036());
/* 606 */         dto9.setAae019old(ac61.getAae019());
/* 607 */         dto9.setAaa037(benefitItemDTO.getAaa037());
/* 608 */         aa = Double.valueOf(aa.doubleValue() + ac61.getAae019().doubleValue());
/*     */       } 
/*     */ 
/*     */       
/* 612 */       if (dto9.getAaa036() != null) {
/* 613 */         list.add(dto9);
/*     */       }
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 621 */     Double money = Double.valueOf(0.0D);
/* 622 */     Double cal = Double.valueOf(0.0D);
/* 623 */     for (int i = 0; i < list.size(); i++) {
/* 624 */       Query aa17Query = 
/* 625 */         HBUtil.getHBSession()
/* 626 */         .createQuery(
/* 627 */           "select t.aaa037 from Aa17 t where aae140='12' and aaa036=:aaa036");
/* 628 */       aa17Query.setString("aaa036", ((ListDTO)list.get(i)).getAaa036());
/* 629 */       String aaa037 = (String)aa17Query.uniqueResult();
/* 630 */       ((ListDTO)list.get(i)).setAaa037(aaa037);
/* 631 */       money = Double.valueOf(((ListDTO)list.get(i)).getAae019().doubleValue() + money.doubleValue());
/* 632 */       eic009 = Double.valueOf(Math.ceil(money.doubleValue() * 10.0D) / 10.0D);
/* 633 */       DecimalFormat df5 = new DecimalFormat("0.0");
/* 634 */       eic009 = Double.valueOf(df5.format(eic009));
/* 635 */       dto.setEic009(Double.valueOf(df5.format(eic009)));
/* 636 */       cal = Double.valueOf(Arith.round(eic009.doubleValue() - money.doubleValue(), 2));
/*     */     } 
/*     */ 
/*     */     
/* 640 */     ListDTO listdto4 = new ListDTO();
/* 641 */     listdto4.setAaa036("122603");
/* 642 */     listdto4.setAae019(Double.valueOf(Arith.round(eic009.doubleValue() - money.doubleValue(), 2)));
/* 643 */     listdto4.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), Arith.round(eic009.doubleValue() - money.doubleValue(), 2))));
/* 644 */     listdto4.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/* 645 */     listdto4.setAae019old(aae019old);
/* 646 */     list.add(listdto4);
/*     */     
/* 648 */     for (int j = 0; j < list.size(); j++) {
/*     */       
/* 650 */       Query aa17Query = 
/* 651 */         HBUtil.getHBSession()
/* 652 */         .createQuery(
/* 653 */           "select t.aaa037 from Aa17 t where aae140='12' and aaa036=:aaa036");
/* 654 */       aa17Query.setString("aaa036", ((ListDTO)list.get(j)).getAaa036());
/* 655 */       String aaa037 = (String)aa17Query.uniqueResult();
/* 656 */       ((ListDTO)list.get(j)).setAaa037(aaa037);
/*     */     } 
/* 658 */     dto.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/* 659 */     dto.setList(list);
/* 660 */     return dto;
/*     */   }
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/* 665 */     HBSession sess = HBUtil.getHBSession();
/* 666 */     Icn1 icn1 = new Icn1();
/* 667 */     BeanUtil.propertyCopy(this.savedto, icn1);
/* 668 */     icn1.setEie002("1");
/* 669 */     icn1.setAae201(Long.valueOf(12L * this.savedto.getAae201().longValue()));
/* 670 */     sess.save(icn1);
/*     */     
/* 672 */     Ac72 ac72 = new Ac72();
/* 673 */     BeanUtil.propertyCopy(this.savedto, ac72);
/* 674 */     sess.save(ac72);
/*     */     
/* 676 */     for (int i = 0; i < this.items.size(); i++) {
/* 677 */       BenefitConfirmItemDTO dto = this.items.get(i);
/* 678 */       Ac73Id id = new Ac73Id();
/* 679 */       id.setAaz308(dto.getAaz308());
/* 680 */       id.setAaa036(dto.getAaa036());
/* 681 */       Ac73 ac73 = new Ac73();
/* 682 */       ac73.setId(id);
/* 683 */       if (dto.getAae019().doubleValue() != 0.0D) {
/* 684 */         ac73.setAae019(dto.getAae019());
/* 685 */         sess.save(ac73);
/*     */       } 
/*     */     } 
/* 688 */     sess.flush();
/* 689 */     return null;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\suburbiamgmt\bs\ReBenfitconfirm222BS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
