/*     */ package WEB.com.insigma.siis.local.business.bzd.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.odin.framework.util.DateUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Aa17;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac61;
/*     */ import com.insigma.siis.local.business.bzd.entity.Dy0010;
/*     */ import com.insigma.siis.local.business.bzd.entity.Dy0010Ret;
/*     */ import com.insigma.siis.local.business.bzd.entity.Dy0011Base;
/*     */ import com.insigma.siis.local.business.bzd.entity.Dy0011Item;
/*     */ import com.insigma.siis.local.business.bzd.entity.Dy0012;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.common.entity.Ae10;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac43;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac43Dy0010;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ic10;
/*     */ import com.insigma.siis.local.module.insuredmgmt.bzddownload.Ac43ItemDTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.bzddownload.DownloadCollectionDTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.bzdrollback.RollbackBenefitDTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.bzdupload.BenefitItemDTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.bzdupload.UploadBenefitDTO;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ import org.apache.commons.lang.StringUtils;
/*     */ import org.hibernate.Hibernate;
/*     */ import org.hibernate.Query;
/*     */ import org.hibernate.SQLQuery;
/*     */ import org.hibernate.type.Type;
/*     */ 
/*     */ 
/*     */ public class DataInteractionBS
/*     */   extends BSSupport
/*     */ {
/*     */   private static final String FSBZ = "0";
/*  45 */   private HBSession session = HBUtil.getHBSession();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public DownloadCollectionDTO getAc43List(Long aac001) throws AppException {
/*  55 */     List<Ac43ItemDTO> ac43items = new ArrayList<Ac43ItemDTO>();
/*     */     
/*  57 */     String hql = "from Ac43 a where a.aac001 = :aac001 and a.aae140 = '10' order by aae003 desc ";
/*  58 */     Query query = this.session.createQuery(hql);
/*  59 */     query.setLong("aac001", aac001.longValue());
/*  60 */     List<Ac43> ac43List = query.list();
/*  61 */     for (Ac43 ac43 : ac43List) {
/*  62 */       Ac43ItemDTO dto = new Ac43ItemDTO();
/*  63 */       BeanUtil.propertyCopy(ac43, dto);
/*  64 */       if (ac43.getAae079() != null) {
/*  65 */         dto.setAae079s(DateUtil.formatDate(ac43.getAae079()));
/*     */       }
/*  67 */       ac43items.add(dto);
/*     */     } 
/*  69 */     DownloadCollectionDTO ret = new DownloadCollectionDTO();
/*  70 */     ret.setAc43items(ac43items);
/*  71 */     return ret;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public DownloadCollectionDTO getDy0010RetList(Long aac001) throws AppException {
/*  82 */     String hql = "from Ac01 where aac001 = ?";
/*  83 */     Query query = this.session.createQuery(hql);
/*  84 */     query.setLong(0, aac001.longValue());
/*  85 */     Ac01 ac01 = (Ac01)query.uniqueResult();
/*  86 */     if (ac01 == null) {
/*  87 */       throw new AppException("涓嶅瓨鍦ㄨ浜哄憳");
/*     */     }
/*  89 */     List<Ac43ItemDTO> ac43items = new ArrayList<Ac43ItemDTO>();
/*     */     
/*  91 */     hql = "from Dy0010Ret a where a.aac002 = :aac002 and a.aae140 = '110' and a.baa115 not in ('3120','2240','2241')  order by aae003 desc ";
/*  92 */     query = this.session.createQuery(hql);
/*  93 */     query.setString("aac002", ac01.getAae135());
/*  94 */     List<Dy0010Ret> retList = query.list();
/*  95 */     for (Dy0010Ret dy0010Ret : retList) {
/*  96 */       Ac43ItemDTO dto = new Ac43ItemDTO();
/*  97 */       BeanUtil.propertyCopy(dy0010Ret, dto);
/*  98 */       dto.setAic020(dy0010Ret.getAae180());
/*  99 */       dto.setEac003(dy0010Ret.getAae202());
/* 100 */       if (dy0010Ret.getAae079() != null) {
/* 101 */         dto.setAae079s(dy0010Ret.getAae079().toString());
/*     */       }
/* 103 */       dto.setBaa115(dy0010Ret.getBaa115());
/* 104 */       ac43items.add(dto);
/*     */     } 
/* 106 */     DownloadCollectionDTO ret = new DownloadCollectionDTO();
/* 107 */     ret.setAc43items(ac43items);
/* 108 */     return ret;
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
/*     */   public void saveDy0010ByAac001(Long aac001) throws AppException {
/* 122 */     String hql = "from Ac01 where aac001 = ?";
/* 123 */     Query query = this.session.createQuery(hql);
/* 124 */     query.setLong(0, aac001.longValue());
/* 125 */     Ac01 ac01 = (Ac01)query.uniqueResult();
/* 126 */     if (ac01 == null) {
/* 127 */       throw new AppException("涓嶅瓨鍦ㄨ浜哄憳");
/*     */     }
/*     */     
/* 130 */     hql = "from Dy0010 where aac002 = ? and fsbz = ?";
/* 131 */     query = this.session.createQuery(hql);
/* 132 */     query.setString(0, ac01.getAae135());
/* 133 */     query.setString(1, "0");
/* 134 */     int size = query.list().size();
/* 135 */     if (size > 0) {
/* 136 */       throw new AppException("宸茬粡鎻愪氦涓嬭浇浠诲姟锛屾棤闇€鍐嶆鎻愪氦");
/*     */     }
/*     */     
/* 139 */     Dy0010 dy0010 = new Dy0010();
/* 140 */     dy0010.setAac002(ac01.getAae135());
/* 141 */     dy0010.setAac003(ac01.getAac003());
/* 142 */     dy0010.setAaa027("330499");
/* 143 */     dy0010.setFsbz("0");
/* 144 */     dy0010.setDya001(Long.valueOf(HBUtil.getSequence("SEQ_SBJ001")));
/* 145 */     this.session.save(dy0010);
/* 146 */     this.session.flush();
/*     */     
/* 148 */     String sql = "delete from dy0010_ret where aac002 = :aac002";
/* 149 */     SQLQuery sQLQuery = this.session.createSQLQuery(sql);
/* 150 */     sQLQuery.setString("aac002", ac01.getAae135());
/* 151 */     sQLQuery.executeUpdate();
/* 152 */     this.session.flush();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void saveAc43FromDy0010Ret(Long aac001, Long aaz308) throws AppException {
/* 163 */     String hql = " from Ac43Dy0010 where aac001 = ? ";
/* 164 */     Query query = this.session.createQuery(hql);
/* 165 */     query.setLong(0, aac001.longValue());
/* 166 */     List<Ac43Dy0010> ads = query.list();
/* 167 */     String sql = "";
/* 168 */     if (ads.size() > 0) {
/* 169 */       sql = " delete from Ac43_Dy0010 where aac001 = ? ";
/* 170 */       SQLQuery sQLQuery1 = this.session.createSQLQuery(sql);
/* 171 */       sQLQuery1.setLong(0, aac001.longValue());
/* 172 */       sQLQuery1.executeUpdate();
/*     */     } 
/*     */     
/* 175 */     hql = " from Ac43 where aac001 = ? and aae140 = '10' ";
/* 176 */     query = this.session.createQuery(hql);
/* 177 */     query.setLong(0, aac001.longValue());
/* 178 */     List<Ac43> ac43s = query.list();
/* 179 */     for (Ac43 ac43 : ac43s) {
/* 180 */       Ac43Dy0010 ad = new Ac43Dy0010();
/* 181 */       BeanUtil.propertyCopy(ac43, ad);
/* 182 */       ad.setAaz308(aaz308);
/* 183 */       this.session.save(ad);
/*     */     } 
/*     */     
/* 186 */     sql = " delete from Ac43 where aac001 = ? and aae140 = '10' ";
/* 187 */     SQLQuery sQLQuery = this.session.createSQLQuery(sql);
/* 188 */     sQLQuery.setLong(0, aac001.longValue());
/* 189 */     sQLQuery.executeUpdate();
/*     */ 
/*     */     
/* 192 */     hql = "from Ac01 where aac001 = ?";
/* 193 */     Query query1 = this.session.createQuery(hql);
/* 194 */     query1.setLong(0, aac001.longValue());
/* 195 */     Ac01 ac01 = (Ac01)query1.uniqueResult();
/* 196 */     if (ac01 == null) {
/* 197 */       throw new AppException("涓嶅瓨鍦ㄨ浜哄憳");
/*     */     }
/* 199 */     hql = "from Ac20 where aac001 = ? and aae140 = '10' ";
/* 200 */     query1 = this.session.createQuery(hql);
/* 201 */     query1.setLong(0, aac001.longValue());
/* 202 */     List<Ac20> ac20s = query1.list();
/* 203 */     Ac20 ac20 = ac20s.get(0);
/*     */     
/* 205 */     List<Ac43ItemDTO> ac43items = new ArrayList<Ac43ItemDTO>();
/*     */     
/* 207 */     hql = "from Dy0010Ret a where a.aac002 = :aac002 and a.aae140 = '110' and baa115  not in ('3120','2240','2241') ";
/* 208 */     query1 = this.session.createQuery(hql);
/* 209 */     query1.setString("aac002", ac01.getAae135());
/* 210 */     List<Dy0010Ret> retList = query1.list();
/* 211 */     for (Dy0010Ret ret : retList) {
/* 212 */       Ac43 ac43 = new Ac43();
/* 213 */       ac43.setAaz223(Long.valueOf(HBUtil.getSequence("SQ_AAZ223")));
/* 214 */       ac43.setEaz058(Long.valueOf(0L));
/* 215 */       ac43.setEaz035(Long.valueOf(0L));
/* 216 */       ac43.setAaa027(ac20.getAaa027());
/* 217 */       ac43.setAae002(ret.getAae002());
/* 218 */       ac43.setAae003(ret.getAae003());
/* 219 */       ac43.setAaa115(baa1152aaa115((String)ret.getBaa115()));
/* 220 */       ac43.setAab033("2");
/* 221 */       ac43.setAac001(ac01.getAac001());
/* 222 */       ac43.setAaz001(ac20.getAaz001());
/* 223 */       ac43.setAae140("10");
/* 224 */       ac43.setEac002("0");
/* 225 */       ac43.setEac003(ret.getAae202());
/* 226 */       ac43.setAic020(ret.getAae180());
/* 227 */       ac43.setAae020(ret.getAae020());
/* 228 */       ac43.setAae021(ret.getAae021());
/* 229 */       ac43.setAae022(ret.getAae022());
/* 230 */       ac43.setAae023(ret.getAae023());
/* 231 */       ac43.setAae024(ret.getAae024());
/* 232 */       ac43.setAae025(ret.getAae025());
/* 233 */       ac43.setAae026(ret.getAae026());
/* 234 */       ac43.setAae027(ret.getAae027());
/* 235 */       ac43.setAae028(ret.getAae028());
/* 236 */       ac43.setAae029(ret.getAae029());
/* 237 */       ac43.setAae058(ret.getAae058());
/* 238 */       ac43.setEac066(ret.getAac066());
/* 239 */       ac43.setAac013(ac20.getAac013());
/* 240 */       ac43.setAaz157(ac20.getAaz157());
/* 241 */       ac43.setAaz159(ac20.getAaz159());
/* 242 */       ac43.setAaz289(ac20.getAaz289());
/* 243 */       ac43.setAae017(ret.getAae017());
/* 244 */       ac43.setEzd001("00");
/* 245 */       ac43.setAaz308(aaz308);
/* 246 */       ac43.setAae078(ret.getAae078());
/* 247 */       if (ret.getAae079() != null) {
/* 248 */         if (ret.getAae079().toString().length() == 6) {
/* 249 */           ac43.setAae079(DateUtil.compactStringToDate(String.valueOf(ret.getAae079().toString()) + "01"));
/*     */         }
/* 251 */         if (ret.getAae079().toString().length() == 8) {
/* 252 */           ac43.setAae079(DateUtil.compactStringToDate(ret.getAae079().toString()));
/*     */         }
/*     */       } 
/* 255 */       ac43.setAae300(null);
/* 256 */       ac43.setAaa121("DYA001");
/* 257 */       ac43.setEaz137("0");
/* 258 */       this.session.save(ac43);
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
/*     */   private String baa1152aaa115(String baa115) {
/* 284 */     String aaa115 = "";
/* 285 */     if ("4120".equals(baa115)) {
/* 286 */       aaa115 = "83";
/* 287 */     } else if ("4000".equals(baa115)) {
/* 288 */       aaa115 = "6";
/* 289 */     } else if ("1000".equals(baa115)) {
/* 290 */       aaa115 = "1";
/* 291 */     } else if ("3000".equals(baa115)) {
/* 292 */       aaa115 = "010";
/* 293 */     } else if ("3090".equals(baa115)) {
/* 294 */       aaa115 = "009";
/* 295 */     } else if ("2143".equals(baa115) || "2141".equals(baa115) || "2142".equals(baa115) || "2161".equals(baa115) || "2190".equals(baa115) || "2191".equals(baa115) || 
/* 296 */       "2200".equals(baa115) || "2180".equals(baa115) || "2140".equals(baa115) || "2150".equals(baa115) || "2160".equals(baa115)) {
/* 297 */       aaa115 = "4";
/* 298 */     } else if ("2000".equals(baa115) || "2010".equals(baa115) || "2020".equals(baa115) || "2030".equals(baa115) || "2040".equals(baa115) || "2050".equals(baa115) || 
/* 299 */       "2060".equals(baa115) || "2061".equals(baa115) || "2070".equals(baa115) || "2071".equals(baa115) || "2080".equals(baa115) || 
/* 300 */       "2110".equals(baa115) || "2111".equals(baa115) || "2112".equals(baa115) || "2120".equals(baa115) || "2121".equals(baa115) || 
/* 301 */       "2130".equals(baa115) || "2140".equals(baa115) || "2143".equals(baa115) || "2150".equals(baa115) || "2160".equals(baa115) || 
/* 302 */       "2161".equals(baa115) || "2170".equals(baa115) || "2180".equals(baa115) || "2190".equals(baa115) || "2191".equals(baa115) || 
/* 303 */       "2192".equals(baa115) || "2200".equals(baa115) || "2201".equals(baa115)) {
/*     */       
/* 305 */       aaa115 = "8";
/*     */     } else {
/*     */       
/* 308 */       aaa115 = baa115.substring(0, 3);
/*     */     } 
/* 310 */     return aaa115;
/*     */   }
/*     */   
/*     */   public UploadBenefitDTO getBenefitInfo(Long aac001) throws AppException {
/* 314 */     UploadBenefitDTO dto = new UploadBenefitDTO();
/*     */     
/* 316 */     String hql = "from Ac01 where aac001 = ?";
/* 317 */     Query query = this.session.createQuery(hql);
/* 318 */     query.setLong(0, aac001.longValue());
/* 319 */     Ac01 ac01 = (Ac01)query.uniqueResult();
/* 320 */     if (ac01 == null) {
/* 321 */       throw new AppException("涓嶅瓨鍦ㄨ浜哄憳");
/*     */     }
/*     */     
/* 324 */     hql = "from Ic10 where aac001 = ?";
/* 325 */     query = this.session.createQuery(hql);
/* 326 */     query.setLong(0, aac001.longValue());
/* 327 */     Ic10 ic10 = (Ic10)query.uniqueResult();
/* 328 */     if (ic10 == null) {
/* 329 */       throw new AppException("鏃犳硶鑾峰彇閫€浼戜汉鍛樹俊鎭?);
/*     */     }
/* 331 */     dto.setIc10(ic10);
/*     */     
/* 333 */     dto.setAaz001(ic10.getAae199());
/*     */     
/* 335 */     String aic162str = DateUtil.dateToString(ic10.getAic162(), "yyyyMM");
/* 336 */     dto.setAic162str(aic162str);
/*     */     
/* 338 */     hql = "from Ae10 where aaz001 = ? ";
/* 339 */     query = this.session.createQuery(hql);
/* 340 */     query.setLong(0, ic10.getAae199().longValue());
/* 341 */     Ae10 ae10 = (Ae10)query.uniqueResult();
/* 342 */     dto.setAe10(ae10);
/*     */     
/* 344 */     hql = " from Ac60 where aac001 = ? and eae003 = '10' ";
/* 345 */     query = this.session.createQuery(hql);
/* 346 */     query.setLong(0, aac001.longValue());
/* 347 */     Ac60 ac60 = (Ac60)query.uniqueResult();
/* 348 */     if (ac60 == null) {
/* 349 */       throw new AppException("鏃犳硶鑾峰彇瀹氭湡寰呴亣鍙戞斁妗ｆ");
/*     */     }
/* 351 */     dto.setAc60(ac60);
/*     */ 
/*     */ 
/*     */     
/* 355 */     hql = " from Ac61 where aac001 = ? ";
/* 356 */     query = this.session.createQuery(hql);
/* 357 */     query.setLong(0, aac001.longValue());
/* 358 */     List<Ac61> ac61List = query.list();
/* 359 */     if (ac61List.size() == 0) {
/* 360 */       throw new AppException("鏃犳硶鑾峰彇寰呴亣椤圭洰");
/*     */     }
/* 362 */     List<BenefitItemDTO> items = new ArrayList<BenefitItemDTO>();
/* 363 */     Double aae019TotalMoney = Double.valueOf(0.0D);
/* 364 */     for (Ac61 ac61 : ac61List) {
/* 365 */       Aa17 aa17 = getAa17(ac61.getAaa036());
/* 366 */       if (aa17 == null) {
/*     */         continue;
/*     */       }
/* 369 */       BenefitItemDTO item = new BenefitItemDTO();
/* 370 */       BeanUtil.propertyCopy(ac61, item);
/* 371 */       item.setAaa085("瀹氭湡寰呴亣");
/* 372 */       item.setAaa037(getAAA037(ac61.getAaa036()));
/*     */       
/* 374 */       Long bac062 = getBac062(ac61.getAae041());
/* 375 */       if (bac062.longValue() > 0L) {
/* 376 */         item.setBac062(bac062);
/* 377 */         item.setBac063(Double.valueOf(bac062.longValue() * ac61.getAae019().doubleValue()));
/*     */       } 
/* 379 */       items.add(item);
/* 380 */       aae019TotalMoney = Double.valueOf(aae019TotalMoney.doubleValue() + ac61.getAae019().doubleValue());
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 385 */     String sql = "select sum(eac003) eac003 from ac43 where aac001=? and aae140= '10' and aae017 = '0' ";
/* 386 */     SQLQuery sQLQuery = this.session.createSQLQuery(sql).addScalar("eac003", (Type)Hibernate.LONG);
/* 387 */     sQLQuery.setLong(0, aac001.longValue());
/* 388 */     Long A = (Long)sQLQuery.uniqueResult();
/*     */     
/* 390 */     Long B = ic10.getAae200();
/*     */     
/* 392 */     hql = "from Ac02 where aac001 = ? and aae140 = '10' ";
/* 393 */     Query query1 = this.session.createQuery(hql);
/* 394 */     query1.setLong(0, aac001.longValue());
/* 395 */     Ac02 ac02 = (Ac02)query1.uniqueResult();
/* 396 */     if (ac02 == null) {
/* 397 */       throw new AppException("鏃犳硶鑾峰彇浜哄憳鍙備繚淇℃伅");
/*     */     }
/* 399 */     Long C = ac02.getAab050();
/*     */     
/* 401 */     Long D = ac60.getEae007();
/*     */     
/* 403 */     Long E = Long.valueOf(180L - ((A == null) ? 0L : A.longValue()) - ((B == null) ? 0L : B.longValue()) - 1L);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 411 */     Double aae019 = aae019TotalMoney;
/* 412 */     Long aae041 = D;
/* 413 */     Long aae042 = Long.valueOf(0L);
/*     */     
/* 415 */     if (E.longValue() >= 0L) {
/* 416 */       if (C.longValue() < 201107L) {
/* 417 */         if (E.longValue() < 60L) {
/* 418 */           aae042 = getAae042(D, E);
/*     */         } else {
/* 420 */           E = Long.valueOf(60L);
/* 421 */           aae042 = getAae042(D, E);
/*     */         } 
/*     */       } else {
/* 424 */         aae042 = getAae042(D, E);
/*     */       } 
/*     */     } else {
/* 427 */       aae041 = null;
/* 428 */       aae042 = null;
/*     */     } 
/*     */     
/* 431 */     dto.setAae041g(aae041);
/* 432 */     dto.setAae042g(aae042);
/* 433 */     dto.setAae019g(aae019);
/*     */ 
/*     */     
/* 436 */     String bic111 = null;
/* 437 */     if (aae041 == null && aae042 == null) {
/* 438 */       bic111 = "2";
/* 439 */       String sqld = " select count(1) as count from ac61 a , aa17 b where a.aaa036 = b.aaa036 and aac001 = ? and aaa037 like '%棰勫彂%' ";
/* 440 */       SQLQuery sQLQuery1 = this.session.createSQLQuery(sqld).addScalar("count", (Type)Hibernate.INTEGER);
/* 441 */       sQLQuery1.setLong(0, aac001.longValue());
/* 442 */       Integer count = (Integer)sQLQuery1.uniqueResult();
/* 443 */       if (count.intValue() > 0) {
/* 444 */         bic111 = "1";
/*     */       }
/*     */     } else {
/* 447 */       bic111 = "7";
/* 448 */       String sqld = " select count(1) as count from ac61 a , aa17 b where a.aaa036 = b.aaa036 and aac001 = ? and aaa037 like '%棰勫彂%' ";
/* 449 */       SQLQuery sQLQuery1 = this.session.createSQLQuery(sqld).addScalar("count", (Type)Hibernate.INTEGER);
/* 450 */       sQLQuery1.setLong(0, aac001.longValue());
/* 451 */       Integer count = (Integer)sQLQuery1.uniqueResult();
/* 452 */       if (count.intValue() > 0) {
/* 453 */         bic111 = "6";
/*     */       }
/*     */     } 
/*     */     
/* 457 */     dto.setBic111(bic111);
/*     */ 
/*     */     
/* 460 */     dto.setItems(items);
/* 461 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private Long getAae042(Long D, Long E) {
/* 472 */     String sql = "select to_char(ADD_MONTHS(to_date(?,'yyyyMM'), ?),'yyyyMM') aae042 from dual";
/* 473 */     SQLQuery sQLQuery = this.session.createSQLQuery(sql).addScalar("aae042", (Type)Hibernate.STRING);
/* 474 */     sQLQuery.setLong(0, D.longValue());
/* 475 */     sQLQuery.setLong(1, E.longValue());
/* 476 */     Long aae042 = Long.valueOf(sQLQuery.uniqueResult().toString());
/* 477 */     return aae042;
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
/*     */   private Long getBac062(Long aae041) {
/* 490 */     String sql = "select sbp_common.F_AddMonths(sbp_common.F_GetSysPyym(sysdate),to_number(sbp_common.F_GetSysOperParam('RULE_PAY'))-1) as curdate from dual";
/* 491 */     SQLQuery sQLQuery = this.session.createSQLQuery(sql).addScalar("curdate", (Type)Hibernate.LONG);
/* 492 */     Long curdate = (Long)sQLQuery.uniqueResult();
/*     */     
/* 494 */     sql = "select sbp_common.F_CalcMonthsMar(?,?) as bac062 from dual";
/* 495 */     sQLQuery = null;
/* 496 */     sQLQuery = this.session.createSQLQuery(sql).addScalar("bac062", (Type)Hibernate.LONG);
/* 497 */     sQLQuery.setLong(0, aae041.longValue());
/* 498 */     sQLQuery.setLong(1, curdate.longValue());
/* 499 */     Long bac062 = (Long)sQLQuery.uniqueResult();
/* 500 */     return bac062;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private String getAAA037(String aaa036) throws AppException {
/* 510 */     String hql = "from Aa17 where aaa036 = ?";
/* 511 */     Query query = this.session.createQuery(hql);
/* 512 */     query.setString(0, aaa036);
/* 513 */     Aa17 aa17 = (Aa17)query.uniqueResult();
/* 514 */     if (aa17 == null) {
/* 515 */       throw new AppException("涓嶅瓨鍦ㄨ銆? + aaa036 + "銆戝緟閬囬」鐩悕绉?);
/*     */     }
/* 517 */     return aa17.getAaa037();
/*     */   }
/*     */   
/*     */   private Aa17 getAa17(String aaa036) throws AppException {
/* 521 */     String hql = "from Aa17 where aaa036 = ? and aae140 = '10' ";
/* 522 */     Query query = this.session.createQuery(hql);
/* 523 */     query.setString(0, aaa036);
/* 524 */     Aa17 aa17 = (Aa17)query.uniqueResult();
/* 525 */     return aa17;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void saveDy0011(Long aac001, Long aaz001, JSONArray jList, UploadBenefitDTO dto) throws AppException {
/* 531 */     String hql = "from Ac01 where aac001 = ?";
/* 532 */     Query query = this.session.createQuery(hql);
/* 533 */     query.setLong(0, aac001.longValue());
/* 534 */     Ac01 ac01 = (Ac01)query.uniqueResult();
/* 535 */     if (ac01 == null) {
/* 536 */       throw new AppException("涓嶅瓨鍦ㄨ浜哄憳");
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 544 */     hql = "from Ic10 where aac001 = ? ";
/* 545 */     query = this.session.createQuery(hql);
/* 546 */     query.setLong(0, aac001.longValue());
/* 547 */     Ic10 ic10 = (Ic10)query.uniqueResult();
/* 548 */     if (ic10 == null) {
/* 549 */       throw new AppException("鏃犳硶鑾峰彇閫€浼戜汉鍛樹俊鎭?);
/*     */     }
/*     */     
/* 552 */     hql = " from Ac60 where aac001 = ? and eae003 = '10' ";
/* 553 */     query = this.session.createQuery(hql);
/* 554 */     query.setLong(0, aac001.longValue());
/* 555 */     Ac60 ac60 = (Ac60)query.uniqueResult();
/* 556 */     if (ac60 == null) {
/* 557 */       throw new AppException("鏃犳硶鑾峰彇瀹氭湡寰呴亣鍙戞斁妗ｆ");
/*     */     }
/*     */     
/* 560 */     hql = " from Dy0010Ret where aac002 = ? and baa115  not in ('3120','2240','2241') order by aae003 desc";
/* 561 */     query = this.session.createQuery(hql);
/* 562 */     query.setString(0, ac01.getAae135());
/* 563 */     List<Dy0010Ret> dy0010Rets = query.list();
/* 564 */     if (dy0010Rets.size() < 1) {
/* 565 */       throw new AppException("璇ヤ汉鍛樻病鏈変笅杞界渷閲岀殑鍏昏€佺即璐规槑缁嗭紒");
/*     */     }
/* 567 */     Dy0010Ret dy0010Ret = dy0010Rets.get(0);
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
/* 579 */     String bic111 = dto.getBic111();
/*     */ 
/*     */     
/* 582 */     Long aic162 = Long.valueOf(DateUtil.dateToString(ic10.getAic162(), "yyyyMM"));
/* 583 */     String sql = " select round(sbp_common.F_GetYearParam('02',? )/12,2) as aaa018  from dual ";
/* 584 */     SQLQuery sQLQuery = this.session.createSQLQuery(sql).addScalar("aaa018", (Type)Hibernate.DOUBLE);
/* 585 */     sQLQuery.setLong(0, aic162.longValue());
/* 586 */     Double aaa018 = (Double)sQLQuery.uniqueResult();
/*     */     
/* 588 */     sql = "select c.aab301 from ac01 a, ac20 b , ae10 c where a.aac001 = b.aac001  and b.aae140 = '10' and b.aaz001 = c.aaz001 and a.aac001 = ?";
/* 589 */     sQLQuery = this.session.createSQLQuery(sql).addScalar("aab301", (Type)Hibernate.STRING);
/* 590 */     sQLQuery.setLong(0, aac001.longValue());
/* 591 */     String aab301 = (String)sQLQuery.uniqueResult();
/* 592 */     if (aab301 == null) {
/* 593 */       throw new AppException("鏃犳硶鑾峰彇鍙備繚鍗曚綅鎵€鍦ㄨ鏀垮尯鍒?);
/*     */     }
/*     */     
/* 596 */     Dy0011Base base = new Dy0011Base();
/* 597 */     Long dyb001 = Long.valueOf(HBUtil.getSequence("SQ_SJK001"));
/* 598 */     base.setDyb001(dyb001);
/* 599 */     base.setAac002(ac01.getAae135());
/* 600 */     base.setAac003(ac01.getAac003());
/* 601 */     base.setAaa027("330499");
/* 602 */     base.setAab301(aab301);
/* 603 */     base.setAac001(dy0010Ret.getAac001());
/* 604 */     base.setAab001(Long.valueOf(dy0010Ret.getAab001()));
/* 605 */     base.setAab071(Long.valueOf(dy0010Ret.getAab001()));
/* 606 */     base.setBac006(ic10.getAic334().toString());
/* 607 */     base.setAac007(ac01.getAac007());
/* 608 */     base.setAic161(changeAic161("AIC161", "AIC161", ic10.getAic161()));
/* 609 */     base.setAic162(Long.valueOf(DateUtil.dateToString(ic10.getAic162(), "yyyyMMdd")));
/* 610 */     base.setAic160(ac60.getEae007());
/* 611 */     base.setAic090(ic10.getAae201());
/* 612 */     base.setAic001(ic10.getAae200());
/* 613 */     base.setBic100(Long.valueOf(0L));
/* 614 */     base.setBae201(ic10.getEac065());
/* 615 */     base.setBic130(getBic130(ac01.getAac001(), aic162, ic10.getAae201()));
/* 616 */     base.setAac056(ic10.getAae203());
/* 617 */     base.setAae140("110");
/* 618 */     base.setAaa018(aaa018);
/* 619 */     base.setAic164(ic10.getAic164());
/* 620 */     base.setAic165(ic10.getAic165());
/* 621 */     base.setAic166(ic10.getAic166());
/* 622 */     base.setAic167(ic10.getAic167());
/* 623 */     base.setAic169(ic10.getEic009());
/* 624 */     base.setBic111(bic111);
/*     */ 
/*     */     
/* 627 */     if (dto.getAae041g() != null && dto.getAae041g().longValue() > 0L) {
/*     */       
/* 629 */       base.setAae041(dto.getAae041g());
/* 630 */       base.setAae042(dto.getAae042g());
/*     */     } 
/* 632 */     base.setAae019(dto.getAae019g());
/*     */     
/* 634 */     base.setAae145(ac60.getAae145());
/* 635 */     base.setAae010(ac60.getAae010());
/*     */     
/* 637 */     if (StringUtils.isEmpty(ac60.getAae009())) {
/* 638 */       base.setAae009(ac01.getAac003());
/*     */     } else {
/* 640 */       base.setAae009(ac60.getAae009());
/*     */     } 
/*     */     
/* 643 */     sql = " select  f_getcode('AAE008','AAF200',?) as aaf200 from dual";
/* 644 */     sQLQuery = this.session.createSQLQuery(sql).addScalar("aaf200", (Type)Hibernate.STRING);
/* 645 */     sQLQuery.setString(0, ac60.getAae008());
/* 646 */     String aaf200 = (String)sQLQuery.uniqueResult();
/* 647 */     base.setAaf200(aaf200);
/*     */     
/* 649 */     sql = " select  f_getcode_yh('AAE008','AAF200',?,'1') as aaf002 from dual";
/* 650 */     sQLQuery = this.session.createSQLQuery(sql).addScalar("aaf002", (Type)Hibernate.STRING);
/* 651 */     sQLQuery.setString(0, ac60.getAae008());
/* 652 */     String aaf002 = (String)sQLQuery.uniqueResult();
/* 653 */     base.setAaf002(aaf002);
/*     */     
/* 655 */     sql = " select  f_getcode_yh('AAE008','AAF200',?,'0') as bac049 from dual";
/* 656 */     sQLQuery = this.session.createSQLQuery(sql).addScalar("bac049", (Type)Hibernate.STRING);
/* 657 */     sQLQuery.setString(0, ac60.getAae008());
/* 658 */     String bac049 = (String)sQLQuery.uniqueResult();
/* 659 */     base.setBac049(bac049);
/*     */     
/* 661 */     base.setFsbz("0");
/*     */ 
/*     */     
/* 664 */     this.session.save(base);
/*     */ 
/*     */     
/* 667 */     for (int i = 0; i < jList.size(); i++) {
/* 668 */       JSONObject jObj = jList.getJSONObject(i);
/* 669 */       Dy0011Item item = new Dy0011Item();
/* 670 */       item.setDyd001(Long.valueOf(HBUtil.getSequence("SQ_SJK001")));
/* 671 */       item.setDyb001(dyb001);
/* 672 */       item.setAaa036(changeAaa036(base.getAab301(), jObj.getString("aaa036")));
/* 673 */       item.setAaa085("2");
/* 674 */       item.setAae019(Double.valueOf(jObj.getDouble("aae019")));
/* 675 */       item.setAae041(Long.valueOf(jObj.getLong("aae041")));
/*     */ 
/*     */       
/* 678 */       if (bic111.equals("6") || bic111.equals("7")) {
/* 679 */         item.setAae041(getAae042(base.getAae042(), Long.valueOf(1L)));
/*     */       }
/*     */       
/* 682 */       item.setAae042(null);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 691 */       if (jObj.getLong("bac062") == 0L) {
/* 692 */         item.setBac063(null);
/*     */       } else {
/* 694 */         item.setBac062(Long.valueOf(jObj.getLong("bac062")));
/*     */       } 
/* 696 */       if (jObj.getDouble("bac063") == 0.0D) {
/* 697 */         item.setBac063(null);
/*     */       } else {
/* 699 */         item.setBac063(Double.valueOf(jObj.getDouble("bac063")));
/*     */       } 
/* 701 */       this.session.save(item);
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
/*     */ 
/*     */ 
/*     */   
/*     */   private String changeAic161(String aaa100old, String aaa100new, String value) throws AppException {
/* 719 */     String sql = "select f_GetChangeCode(?,?,?) as aaa102 from dual ";
/* 720 */     SQLQuery sQLQuery = this.session.createSQLQuery(sql).addScalar("aaa102", (Type)Hibernate.STRING);
/* 721 */     sQLQuery.setString(0, aaa100old);
/* 722 */     sQLQuery.setString(1, aaa100new);
/* 723 */     sQLQuery.setString(2, value);
/* 724 */     String aaa102 = (String)sQLQuery.uniqueResult();
/* 725 */     return aaa102;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private String changeAaa036(String aab301, String aaa036) throws AppException {
/* 736 */     String sql = "select aaa036new as aaa036new from aa17code where aaa036old = ? and (aab301 = ? or aab301 = '000000') ";
/* 737 */     SQLQuery sQLQuery = this.session.createSQLQuery(sql).addScalar("aaa036new", (Type)Hibernate.STRING);
/* 738 */     sQLQuery.setString(0, aaa036);
/* 739 */     sQLQuery.setString(1, aab301);
/* 740 */     String aaa036new = (String)sQLQuery.uniqueResult();
/*     */     
/* 742 */     System.out.println("琛屾斂鍖哄垝 = " + aab301 + "* 鍘熺郴缁熷緟閬囩紪鐮?= " + aaa036 + "* 瀵瑰簲鐪佺郴缁熺紪鐮?= " + aaa036new);
/* 743 */     System.out.println("SQL鑴氭湰 = " + sql);
/*     */     
/* 745 */     return aaa036new;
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
/*     */   private Long getBic130(Long aac001, Long aic162, Long aic090) throws AppException {
/* 757 */     String sql = "select sbp_common.F_CalcMonthsMar(floor((select AAC007 from ac01 where aac001 = ? )/100),?) as bic130 from dual";
/* 758 */     SQLQuery sQLQuery = this.session.createSQLQuery(sql).addScalar("bic130", (Type)Hibernate.LONG);
/* 759 */     sQLQuery.setLong(0, aac001.longValue());
/* 760 */     sQLQuery.setString(1, aic162.toString());
/* 761 */     Long bic130 = Long.valueOf(((Long)sQLQuery.uniqueResult()).longValue() - aic090.longValue());
/* 762 */     return bic130;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public RollbackBenefitDTO getDy0011Base(Long aac001) throws AppException {
/* 769 */     String hql = "from Ac01 where aac001 = ?";
/* 770 */     Query query = this.session.createQuery(hql);
/* 771 */     query.setLong(0, aac001.longValue());
/* 772 */     Ac01 ac01 = (Ac01)query.uniqueResult();
/* 773 */     if (ac01 == null) {
/* 774 */       throw new AppException("涓嶅瓨鍦ㄨ浜哄憳");
/*     */     }
/*     */     
/* 777 */     hql = "from Dy0011Base where aac002 = ? and fsbz = '1' order by dyb001 desc   ";
/* 778 */     query = this.session.createQuery(hql);
/* 779 */     query.setString(0, ac01.getAae135());
/* 780 */     List<Dy0011Base> dy0011Bases = query.list();
/*     */     
/* 782 */     if (dy0011Bases.size() == 0) {
/* 783 */       throw new AppException("璇ヤ汉鍛樻病鏈夐渶瑕佸洖閫€淇℃伅");
/*     */     }
/*     */ 
/*     */     
/* 787 */     List<Dy0011Base> bases = new ArrayList<Dy0011Base>();
/* 788 */     bases.add(dy0011Bases.get(0));
/*     */ 
/*     */     
/* 791 */     for (Dy0011Base base : bases) {
/* 792 */       if (base.getFsbz().equals("1")) {
/* 793 */         base.setFsbz("宸蹭笂浼?); continue;
/* 794 */       }  if (base.getFsbz().equals("9")) {
/* 795 */         base.setFsbz("宸插洖閫€"); continue;
/* 796 */       }  if (base.getFsbz().equals("2")) {
/* 797 */         base.setFsbz("鏈笂浼狅紙娴嬭瘯锛?); continue;
/*     */       } 
/* 799 */       base.setFsbz("鏈笂浼?);
/*     */     } 
/*     */     
/* 802 */     RollbackBenefitDTO dto = new RollbackBenefitDTO();
/* 803 */     dto.setBases(bases);
/* 804 */     return dto;
/*     */   }
/*     */ 
/*     */   
/*     */   public void saveDy0012(Long aac001) throws AppException {
/* 809 */     String hql = "from Ac01 where aac001 = ?";
/* 810 */     Query query = this.session.createQuery(hql);
/* 811 */     query.setLong(0, aac001.longValue());
/* 812 */     Ac01 ac01 = (Ac01)query.uniqueResult();
/* 813 */     if (ac01 == null) {
/* 814 */       throw new AppException("涓嶅瓨鍦ㄨ浜哄憳");
/*     */     }
/* 816 */     hql = "from Dy0011Base where aac002 = ? and fsbz = '1' order by dyb001 desc  ";
/* 817 */     query = this.session.createQuery(hql);
/* 818 */     query.setString(0, ac01.getAae135());
/* 819 */     Dy0011Base base = query.list().get(0);
/* 820 */     base.setFsbz("9");
/* 821 */     this.session.saveOrUpdate(base);
/* 822 */     JSONObject json = JSONObject.fromObject(base.getEndbw());
/* 823 */     String aaz002 = json.getString("aaz002");
/* 824 */     Dy0012 dy0012 = new Dy0012();
/* 825 */     dy0012.setDyc001(Long.valueOf(HBUtil.getSequence("SQ_SJK001")));
/* 826 */     dy0012.setAaz002(Long.valueOf(aaz002));
/* 827 */     dy0012.setAac001(base.getAac001());
/* 828 */     dy0012.setAab301(base.getAab301());
/* 829 */     dy0012.setAaa027(base.getAaa027());
/* 830 */     dy0012.setFsbz("0");
/* 831 */     this.session.save(dy0012);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\bzd\bs\DataInteractionBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
