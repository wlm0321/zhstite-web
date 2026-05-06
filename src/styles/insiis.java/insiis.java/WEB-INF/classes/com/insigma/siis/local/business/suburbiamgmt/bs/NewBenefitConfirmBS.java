/*     */ package WEB.com.insigma.siis.local.business.suburbiamgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ArchiveQueryDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.ArchivesCommonBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitConfirmItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60Id;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac61;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac72;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac73;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac73Id;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.entity.Aa50;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.injury.bs.CompanyInfoDTO;
/*     */ import com.insigma.siis.local.business.injury.bs.InjuryRegEventBS;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.BenefitConfirmDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.BenefitConfirmSaveDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.entity.Icn1;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.entity.Icn2;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.entity.Icn2Id;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.module.oldagemgmt.benefitoncepay.BenefitOncePayFormDTO;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
/*     */ import org.hibernate.Query;
/*     */ import org.hibernate.SQLQuery;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class NewBenefitConfirmBS
/*     */   extends BSSupport
/*     */   implements IEvent
/*     */ {
/*     */   private BenefitConfirmSaveDTO benefitConfirmSaveDTO;
/*     */   private List<BenefitConfirmItemDTO> items;
/*     */   
/*     */   public BenefitConfirmSaveDTO getBenefitConfirmSaveDTO() {
/*  55 */     return this.benefitConfirmSaveDTO;
/*     */   }
/*     */   public void setBenefitConfirmSaveDTO(BenefitConfirmSaveDTO benefitConfirmSaveDTO) {
/*  58 */     this.benefitConfirmSaveDTO = benefitConfirmSaveDTO;
/*     */   }
/*     */   public List<BenefitConfirmItemDTO> getItems() {
/*  61 */     return this.items;
/*     */   }
/*     */   public void setItems(List<BenefitConfirmItemDTO> items) {
/*  64 */     this.items = items;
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
/*     */   public void checkIsNotAudit(Long aac001) throws AppException {
/*  79 */     HBSession session = HBUtil.getHBSession();
/*  80 */     String hql = "from Icn1 a where a.aac001=:aac001 and a.aae140='12'";
/*  81 */     Query query = session.createQuery(hql);
/*  82 */     query.setLong("aac001", aac001.longValue());
/*  83 */     List<Icn1> list = query.list();
/*     */ 
/*     */     
/*  86 */     if (list.size() > 0) {
/*  87 */       String hql1 = "from Aa50 a where a.aaz308=:aaz308 '";
/*  88 */       Query query1 = session.createQuery(hql1);
/*  89 */       query1.setLong("aaz308", ((Icn1)list.get(0)).getAaz308().longValue());
/*  90 */       List<Aa50> list1 = query1.list();
/*     */       
/*  92 */       if (!((Aa50)list1.get(0)).getAae016().equals("1")) {
/*  93 */         throw new AppException("璇ヤ汉鍛樺姙鐞嗚繃鍩庝埂灞呮皯鍏昏€侀€€浼戝緟閬囨牳瀹?浣嗘湭瀹℃牳锛?);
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
/*     */ 
/*     */   
/*     */   public void checkIsRetire(Long aac001) throws AppException {
/* 108 */     HBSession session = HBUtil.getHBSession();
/* 109 */     SQLQuery sQLQuery = session.createSQLQuery("select a.bac150 from Bc15 a where a.aac147 in (select aae135 from ac01 where aac001 =:aac001 ) ");
/* 110 */     sQLQuery.setLong("aac001", aac001.longValue());
/* 111 */     if (sQLQuery.uniqueResult() == null || sQLQuery.uniqueResult().equals("")) {
/*     */ 
/*     */ 
/*     */       
/* 115 */       String hql = "from Ac60 a where a.id.aac001=:aac001 and a.id.eae003 in ('10','11')";
/* 116 */       Query query = session.createQuery(hql);
/* 117 */       query.setLong("aac001", aac001.longValue());
/* 118 */       List<Ac60> list = query.list();
/* 119 */       if (list.size() > 0) {
/* 120 */         throw new AppException("璇ヤ汉鍛樺凡缁忎韩鍙楀吇鑰佸緟閬囷紝涓嶈兘鍐嶄韩鍙楀煄涔″眳淇濆緟閬囷紒");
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
/*     */   public BenefitConfirmDTO calage(Long aac001) throws AppException {
/* 133 */     BenefitConfirmDTO dto = new BenefitConfirmDTO();
/* 134 */     HBSession session = HBUtil.getHBSession();
/* 135 */     String hql = "from Ac02 a where a.aac001=:aac001 and aae140='12'";
/* 136 */     Query query = session.createQuery(hql);
/* 137 */     query.setLong("aac001", aac001.longValue());
/* 138 */     Ac02 ac02 = (Ac02)query.uniqueResult();
/* 139 */     CopyIgnoreProperty.copy(ac02, dto);
/* 140 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {
/* 149 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 151 */     String hql = "from Ac60 ac where ac.id.aac001=:aac001 and ac.id.eae003='12'";
/* 152 */     Query query = sess.createQuery(hql);
/* 153 */     query.setLong("aac001", this.benefitConfirmSaveDTO.getAac001().longValue());
/* 154 */     Ac60 ac60 = (Ac60)query.uniqueResult();
/* 155 */     if (ac60 == null) {
/* 156 */       ac60 = new Ac60();
/* 157 */       BeanUtil.propertyCopy(this.benefitConfirmSaveDTO, ac60);
/* 158 */       Ac60Id id = new Ac60Id();
/* 159 */       id.setAac001(this.benefitConfirmSaveDTO.getAac001());
/* 160 */       id.setEae003("12");
/* 161 */       ac60.setId(id);
/* 162 */       ac60.setAaz001(this.benefitConfirmSaveDTO.getAae199());
/* 163 */       ac60.setAae116("0");
/*     */       
/* 165 */       sess.save(ac60);
/*     */     } else {
/* 167 */       BeanUtil.propertyCopy(this.benefitConfirmSaveDTO, ac60);
/* 168 */       Ac60Id id = new Ac60Id();
/* 169 */       id.setAac001(this.benefitConfirmSaveDTO.getAac001());
/* 170 */       id.setEae003("12");
/* 171 */       ac60.setId(id);
/* 172 */       ac60.setAaz001(this.benefitConfirmSaveDTO.getAae199());
/* 173 */       ac60.setAae116("0");
/*     */       
/* 175 */       sess.update(ac60);
/*     */     } 
/*     */     
/* 178 */     hql = "from Icn2 a where a.id.aac001=:aac001 and a.id.aae140='12'";
/* 179 */     query = sess.createQuery(hql);
/* 180 */     query.setLong("aac001", this.benefitConfirmSaveDTO.getAac001().longValue());
/* 181 */     Icn2 icn2 = (Icn2)query.uniqueResult();
/* 182 */     if (icn2 == null) {
/* 183 */       icn2 = new Icn2();
/* 184 */       BeanUtil.propertyCopy(this.benefitConfirmSaveDTO, icn2);
/* 185 */       Icn2Id icn2id = new Icn2Id();
/* 186 */       icn2id.setAac001(this.benefitConfirmSaveDTO.getAac001());
/* 187 */       icn2id.setAae140(this.benefitConfirmSaveDTO.getAae140());
/* 188 */       icn2.setId(icn2id);
/* 189 */       sess.save(icn2);
/*     */     } else {
/* 191 */       BeanUtil.propertyCopy(this.benefitConfirmSaveDTO, icn2);
/* 192 */       Icn2Id icn2id = new Icn2Id();
/* 193 */       icn2id.setAac001(this.benefitConfirmSaveDTO.getAac001());
/* 194 */       icn2id.setAae140(this.benefitConfirmSaveDTO.getAae140());
/* 195 */       icn2.setId(icn2id);
/* 196 */       sess.update(icn2);
/*     */     } 
/*     */     
/* 199 */     for (BenefitConfirmItemDTO dto : this.items) {
/*     */       
/* 201 */       hql = "from Ac61 ac where ac.aac001=:aac001 and ac.aaa036 =" + dto.getAaa036();
/* 202 */       query = sess.createQuery(hql);
/* 203 */       query.setLong("aac001", this.benefitConfirmSaveDTO.getAac001().longValue());
/* 204 */       List<Ac61> list = query.list();
/* 205 */       if (list != null && !list.isEmpty()) {
/* 206 */         for (Ac61 a : list) {
/* 207 */           sess.delete(a);
/*     */         }
/*     */       }
/* 210 */       sess.flush();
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
/* 225 */     for (BenefitConfirmItemDTO dto : this.items) {
/* 226 */       Ac61 ac61 = new Ac61();
/* 227 */       ac61.setAaz179(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ179"))));
/* 228 */       ac61.setAac001(this.benefitConfirmSaveDTO.getAac001());
/* 229 */       ac61.setAaa036(dto.getAaa036());
/* 230 */       ac61.setAae019(dto.getAae019());
/* 231 */       ac61.setAae041(Long.valueOf(this.benefitConfirmSaveDTO.getEae007()));
/* 232 */       sess.save(ac61);
/*     */     } 
/*     */ 
/*     */     
/* 236 */     ArchivesCommonBS.setTreatmentIsRetire(this.benefitConfirmSaveDTO.getAaz159());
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
/*     */   public void load(Long aaz308) throws AppException {
/* 256 */     HBSession sess = HBUtil.getHBSession();
/*     */ 
/*     */     
/* 259 */     String hql1 = "from Icn1 a where a.aaz308=:aaz308";
/* 260 */     Query query1 = sess.createQuery(hql1);
/* 261 */     query1.setLong("aaz308", aaz308.longValue());
/* 262 */     Icn1 icn1 = (Icn1)query1.uniqueResult();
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
/* 274 */     Ac72 ac72 = (Ac72)sess.load(Ac72.class, aaz308);
/*     */     
/* 276 */     this.benefitConfirmSaveDTO = new BenefitConfirmSaveDTO();
/*     */ 
/*     */     
/* 279 */     CopyEventBeanExtends.copy(icn1, this.benefitConfirmSaveDTO);
/* 280 */     CopyEventBeanExtends.copy(ac72, this.benefitConfirmSaveDTO);
/*     */     
/* 282 */     String hql = "from Ac73 ac where ac.id.aaz308=:aaz308";
/* 283 */     Query query = sess.createQuery(hql);
/* 284 */     query.setLong("aaz308", aaz308.longValue());
/* 285 */     List<Ac73> list = query.list();
/* 286 */     this.items = new ArrayList<BenefitConfirmItemDTO>();
/* 287 */     for (Ac73 a : list) {
/* 288 */       BenefitConfirmItemDTO dto = new BenefitConfirmItemDTO();
/* 289 */       dto.setAaz308(a.getId().getAaz308());
/* 290 */       dto.setAaa036(a.getId().getAaa036());
/* 291 */       dto.setAae019(a.getAae019());
/* 292 */       this.items.add(dto);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/* 299 */     HBSession sess = HBUtil.getHBSession();
/* 300 */     Icn1 icn1 = new Icn1();
/*     */     
/* 302 */     BeanUtil.propertyCopy(this.benefitConfirmSaveDTO, icn1);
/* 303 */     icn1.setAic165(Double.valueOf(icn1.getAic165().doubleValue() + icn1.getEnc003().doubleValue()));
/* 304 */     icn1.setEnc003(Double.valueOf(0.0D));
/*     */     
/* 306 */     if (this.benefitConfirmSaveDTO.getEnc001().equals("61")) {
/* 307 */       icn1.setAic165(this.benefitConfirmSaveDTO.getAic165());
/* 308 */       icn1.setEnc003(this.benefitConfirmSaveDTO.getEnc003());
/*     */     } 
/* 310 */     sess.save(icn1);
/*     */     
/* 312 */     Ac72 ac72 = new Ac72();
/* 313 */     BeanUtil.propertyCopy(this.benefitConfirmSaveDTO, ac72);
/* 314 */     sess.save(ac72);
/*     */ 
/*     */ 
/*     */     
/* 318 */     for (int i = 0; i < this.items.size(); i++) {
/* 319 */       BenefitConfirmItemDTO dto = this.items.get(i);
/* 320 */       Ac73Id id = new Ac73Id();
/* 321 */       id.setAaz308(dto.getAaz308());
/* 322 */       id.setAaa036(dto.getAaa036());
/* 323 */       Ac73 ac73 = new Ac73();
/* 324 */       ac73.setId(id);
/* 325 */       if (dto.getAae019().doubleValue() != 0.0D) {
/* 326 */         ac73.setAae019(dto.getAae019());
/* 327 */         sess.save(ac73);
/*     */       } 
/*     */     } 
/*     */     
/* 331 */     sess.flush();
/*     */ 
/*     */ 
/*     */     
/* 335 */     return null;
/*     */   }
/*     */   public BenefitConfirmDTO findStreet(Long aac001) throws AppException {
/* 338 */     BenefitConfirmDTO dto = new BenefitConfirmDTO();
/*     */     
/* 340 */     HBSession sess = HBUtil.getHBSession();
/* 341 */     String hql = "from Ac01 a where a.aac001=:aac001";
/* 342 */     Query query = sess.createQuery(hql);
/* 343 */     query.setLong("aac001", aac001.longValue());
/* 344 */     Ac01 ac01 = (Ac01)query.uniqueResult();
/* 345 */     CopyIgnoreProperty.copy(ac01, dto);
/*     */ 
/*     */     
/* 348 */     String hql_1 = "from Ac20 a where a.aac001=:aac001 and a.aae140='12' ";
/* 349 */     Query query1 = sess.createQuery(hql_1);
/* 350 */     query1.setLong("aac001", aac001.longValue());
/* 351 */     Ac20 ac20 = (Ac20)query1.uniqueResult();
/* 352 */     if (ac20 != null) {
/* 353 */       CopyIgnoreProperty.copy(ac20, dto);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 362 */     return dto;
/*     */   }
/*     */   
/*     */   public BenefitConfirmDTO checkReCalc(Long aac001) throws AppException {
/* 366 */     BenefitConfirmDTO recalDTO = new BenefitConfirmDTO();
/*     */     
/* 368 */     Query query = HBUtil.getHBSession().createQuery("from Icn2 a where a.id.aac001=:aac001 ");
/* 369 */     query.setLong("aac001", aac001.longValue());
/* 370 */     List<Icn2> oldLst = query.list();
/*     */     
/* 372 */     if (!oldLst.isEmpty()) {
/* 373 */       CopyIgnoreProperty.copy(oldLst.get(0), recalDTO);
/* 374 */       Query ac60Query = HBUtil.getHBSession().createQuery("from Ac60 t where t.id.aac001=:aac001 and t.id.eae003 in('12')").setLong("aac001", aac001.longValue());
/* 375 */       if (ac60Query.list().isEmpty()) {
/* 376 */         throw new AppException("瀹氭湡寰呴亣妗ｆ鏁版嵁鏈夎锛?);
/*     */       }
/* 378 */       Ac60 ac60 = ac60Query.list().get(0);
/* 379 */       if (ac60.getAae116().equals("1"))
/* 380 */         throw new AppException("璇ヤ汉鍛樺綋鍓嶆槸鏆傚仠鐘舵€?涓嶈兘浜屾璁″彂锛?); 
/* 381 */       if (ac60.getAae116().equals("2")) {
/* 382 */         throw new AppException("璇ヤ汉鍛樺綋鍓嶆槸缁堟鐘舵€?涓嶈兘浜屾璁″彂锛?);
/*     */       }
/*     */ 
/*     */       
/* 386 */       BeanUtil.propertyCopy(ac60Query.list().get(0), recalDTO);
/*     */       
/* 388 */       CompanyInfoDTO companyInfoDTO = new CompanyInfoDTO();
/* 389 */       companyInfoDTO.setAaz001(recalDTO.getAaz001());
/* 390 */       InjuryRegEventBS injuryRegEventBS = new InjuryRegEventBS();
/* 391 */       companyInfoDTO = injuryRegEventBS.findCompanyCode(companyInfoDTO);
/* 392 */       recalDTO.setAab001(companyInfoDTO.getAab001());
/* 393 */       recalDTO.setAab004(companyInfoDTO.getAab004());
/*     */     } 
/*     */ 
/*     */     
/* 397 */     return recalDTO;
/*     */   }
/*     */   
/*     */   public Double findac82(Long aac001) throws AppException {
/* 401 */     Double aa = Double.valueOf(0.0D);
/*     */     
/* 403 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 405 */     String sql = "select nvl(sum(a.aae019),0) from Ac82 t ,Ac83 a where t.aac001=" + aac001 + " and t.eaz047=a.eaz047 and t.eae003='12' ";
/*     */     
/* 407 */     Query query = sess.createQuery(sql);
/* 408 */     Iterator<?> iterator_s = query.iterate();
/*     */     
/* 410 */     while (iterator_s.hasNext()) {
/* 411 */       aa = (Double)iterator_s.next();
/*     */     }
/*     */ 
/*     */     
/* 415 */     return aa;
/*     */   }
/*     */ 
/*     */   
/*     */   public Double findac82_1(Long aac001) throws AppException {
/* 420 */     Double aa = Double.valueOf(0.0D);
/*     */     
/* 422 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 424 */     String sql = "select sum(a.aae019) from Ac82 t ,Ac83 a where t.aac001=" + aac001 + " and t.eaz047=a.eaz047 and t.eae003='14' ";
/* 425 */     System.out.println(sql);
/* 426 */     Query query = sess.createQuery(sql);
/* 427 */     Iterator<?> iterator_s = query.iterate();
/*     */     
/* 429 */     while (iterator_s.hasNext()) {
/* 430 */       aa = (Double)iterator_s.next();
/*     */     }
/*     */ 
/*     */     
/* 434 */     return aa;
/*     */   }
/*     */ 
/*     */   
/*     */   public String findac82eic013(Long aac001) throws AppException {
/* 439 */     String aa = null;
/* 440 */     HBSession sess = HBUtil.getHBSession();
/* 441 */     CommonQueryBS query = new CommonQueryBS();
/* 442 */     query.setConnection(sess.connection());
/*     */     
/* 444 */     String sql = "select  nvl(sum(t.eic013),0) as eic013 from Ac82 t  where t.aac001=" + aac001 + " and t.eae003='12' ";
/* 445 */     query.setQuerySQL(sql);
/* 446 */     Vector<?> vector = query.query();
/* 447 */     Iterator<?> iterator = vector.iterator();
/* 448 */     while (iterator.hasNext()) {
/* 449 */       HashMap tmp = (HashMap)iterator.next();
/* 450 */       aa = String.valueOf(tmp.get("eic013").toString());
/*     */     } 
/*     */ 
/*     */     
/* 454 */     return aa;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String findac82eic013_1(Long aac001) throws AppException {
/* 460 */     String aa = null;
/* 461 */     HBSession sess = HBUtil.getHBSession();
/* 462 */     CommonQueryBS query = new CommonQueryBS();
/* 463 */     query.setConnection(sess.connection());
/*     */     
/* 465 */     String sql = "select  sum(t.eic013) as eic013 from Ac82 t  where t.aac001=" + aac001 + " and t.eae003='14' ";
/* 466 */     query.setQuerySQL(sql);
/* 467 */     Vector<?> vector = query.query();
/* 468 */     Iterator<?> iterator = vector.iterator();
/* 469 */     while (iterator.hasNext()) {
/* 470 */       HashMap tmp = (HashMap)iterator.next();
/* 471 */       aa = String.valueOf(tmp.get("eic013").toString());
/*     */     } 
/*     */ 
/*     */     
/* 475 */     return aa;
/*     */   }
/*     */   public Double findac61(Long aac001) throws AppException {
/* 478 */     Double bb = Double.valueOf(0.0D);
/*     */     
/* 480 */     HBSession sess = HBUtil.getHBSession();
/* 481 */     String hql = "from Ac61 a where a.aac001=:aac001 and  a.aaa036='120002' ";
/* 482 */     Query query = sess.createQuery(hql);
/* 483 */     query.setLong("aac001", aac001.longValue());
/* 484 */     Ac61 ac61 = (Ac61)query.uniqueResult();
/* 485 */     bb = ac61.getAae019();
/* 486 */     return bb;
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
/*     */   public ArchiveQueryDTO getOldAgeAccountInfo(Long aac001, String aae140) throws AppException {
/* 498 */     HBSession sess = HBUtil.getHBSession();
/* 499 */     ArchiveQueryDTO archiveQueryDTO = new ArchiveQueryDTO();
/*     */ 
/*     */     
/* 502 */     CommonQueryBS query_ic02 = new CommonQueryBS();
/* 503 */     query_ic02.setConnection(sess.connection());
/* 504 */     if (aae140.equals("") || aae140 == null) {
/* 505 */       query_ic02.setQuerySQL("select t.aaz117,t.aaa119,t.aae001,t.eac040,t.aae253+t.aae256+t.aae254+t.aae257 as lastYearMoney,t.aae254+t.aae257 as lastYearPersonMoney,t.aae259+t.aae260 as lastYearAccrual,t.aae260 as lastYearPersonAccrual,t.aic080+t.eac012 as payBase,t.aic079+t.eac013+t.eac020 as payMonths,t.eac058,t.aae262+t.aae264+t.eac033+t.eac017+t.eac021+t.eac022 as thisYearMoney,t.aae264+t.eac017+t.eac022 as thisYearPersonMoney,t.aae263+t.aae265+t.eac034+t.eac018+t.eac023+t.eac024 as thisYearAccrual,t.aae265+t.eac018+t.eac024 as thisYearPersonAccrual,t.eac027+t.eac029+t.eac028+t.eac030 as laterYearMoney,t.eac028+t.eac030 as laterYearPersonMoney,t.eia001 as eia001,t.eac038 as eac038,t.eic209,t.eic208 from Ic02 t where t.aac001=" + 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 512 */           aac001 + " and t.aaz159 in (select b.aaz159 from ac02 b where b.aac001=" + aac001 + 
/* 513 */           "and b.aae140 in ('12','17') ) order by t.aaa119 asc,t.aae001 desc");
/*     */     } else {
/* 515 */       query_ic02.setQuerySQL("select t.aaz117,t.aaa119,t.aae001,t.eac040,t.aae253+t.aae256+t.aae254+t.aae257 as lastYearMoney,t.aae254+t.aae257 as lastYearPersonMoney,t.aae259+t.aae260 as lastYearAccrual,t.aae260 as lastYearPersonAccrual,t.aic080+t.eac012 as payBase,t.aic079+t.eac013+t.eac020 as payMonths,t.eac058,t.aae262+t.aae264+t.eac033+t.eac017+t.eac021+t.eac022 as thisYearMoney,t.aae264+t.eac017+t.eac022 as thisYearPersonMoney,t.aae263+t.aae265+t.eac034+t.eac018+t.eac023+t.eac024 as thisYearAccrual,t.aae265+t.eac018+t.eac024 as thisYearPersonAccrual,t.eac027+t.eac029+t.eac028+t.eac030 as laterYearMoney,t.eac028+t.eac030 as laterYearPersonMoney,t.eia001 as eia001,t.eac038 as eac038,t.eic209,t.eic208 from Ic02 t where t.aac001=" + 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 522 */           aac001 + " and t.aaz159 in (select b.aaz159 from ac02 b where b.aac001=" + aac001 + 
/* 523 */           "and b.aae140='" + aae140 + "' ) order by t.aaa119 asc,t.aae001 desc");
/*     */     } 
/* 525 */     Vector<?> vector_ic02 = query_ic02.query();
/* 526 */     Iterator<?> iterator_ic02 = vector_ic02.iterator();
/* 527 */     List<ArchiveQueryDTO.ArchiveQueryOrgAccountPara> pLst = new ArrayList<ArchiveQueryDTO.ArchiveQueryOrgAccountPara>();
/* 528 */     while (iterator_ic02.hasNext()) {
/* 529 */       HashMap obj = (HashMap)iterator_ic02.next();
/* 530 */       archiveQueryDTO.getClass(); ArchiveQueryDTO.ArchiveQueryOrgAccountPara p = new ArchiveQueryDTO.ArchiveQueryOrgAccountPara(archiveQueryDTO);
/* 531 */       CopyIgnoreProperty.copyHashMap(obj, p);
/* 532 */       pLst.add(p);
/*     */     } 
/* 534 */     archiveQueryDTO.setIc02Lst(pLst);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 542 */     return archiveQueryDTO;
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
/* 553 */     BenefitOncePayFormDTO dto = new BenefitOncePayFormDTO();
/* 554 */     String sql_kc54 = "select aae008 ,aae010,eaz049,aae009  from kc54 where aac001='" + aac001 + "'" + 
/* 555 */       " and (aae145='11' or aae145 ='51')and eaz050='1' and aae100='1'";
/* 556 */     HBSession sess = HBUtil.getHBSession();
/* 557 */     SQLQuery sQLQuery = sess.createSQLQuery(sql_kc54);
/* 558 */     Iterator<Object[]> ite = sQLQuery.list().iterator();
/* 559 */     if (ite.hasNext()) {
/* 560 */       Object[] obj = ite.next();
/* 561 */       if (obj[0] != null && !obj[0].equals("")) {
/* 562 */         dto.setAae008(obj[0].toString());
/* 563 */         dto.setAae010(obj[1].toString());
/* 564 */         if (obj[2] != null) {
/* 565 */           dto.setEaz049(obj[2].toString());
/*     */         }
/* 567 */         dto.setAae009(obj[3].toString());
/*     */       } 
/*     */     } 
/* 570 */     return dto;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\suburbiamgmt\bs\NewBenefitConfirmBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
