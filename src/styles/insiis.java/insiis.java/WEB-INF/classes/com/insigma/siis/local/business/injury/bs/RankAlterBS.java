/*     */ package WEB.com.insigma.siis.local.business.injury.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.odin.framework.util.DateUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitConfirmItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitPayBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.CalcOnceBenefitBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60Id;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac61;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac72;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac73;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac73Id;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac83;
/*     */ import com.insigma.siis.local.business.common.bs.YearPolicyParaBS;
/*     */ import com.insigma.siis.local.business.injury.bs.BenefitConfirmDTO;
/*     */ import com.insigma.siis.local.business.injury.bs.CalculateBenefitDTO;
/*     */ import com.insigma.siis.local.business.injury.bs.RankAlterDTO;
/*     */ import com.insigma.siis.local.business.injury.bs.RankAlterSaveDTO;
/*     */ import com.insigma.siis.local.business.injury.entity.La03;
/*     */ import com.insigma.siis.local.business.injury.entity.Lc01;
/*     */ import com.insigma.siis.local.business.injury.entity.Lc31;
/*     */ import com.insigma.siis.local.business.injury.entity.Lca1;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ public class RankAlterBS extends BSSupport implements IEvent {
/*     */   private RankAlterSaveDTO rankAlterSaveDTO;
/*     */   private List<BenefitConfirmItemDTO> items;
/*     */   
/*     */   public RankAlterSaveDTO getRankAlterSaveDTO() {
/*  42 */     return this.rankAlterSaveDTO;
/*     */   }
/*     */   
/*     */   public void setRankAlterSaveDTO(RankAlterSaveDTO rankAlterSaveDTO) {
/*  46 */     this.rankAlterSaveDTO = rankAlterSaveDTO;
/*     */   }
/*     */   
/*     */   public List<BenefitConfirmItemDTO> getItems() {
/*  50 */     return this.items;
/*     */   }
/*     */   
/*     */   public void setItems(List<BenefitConfirmItemDTO> items) {
/*  54 */     this.items = items;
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
/*     */   public void checkAlreadyConfirm(Long aaz127) throws AppException {
/*  67 */     HBSession session = HBUtil.getHBSession();
/*  68 */     String hql = "from Lca1 a where a.aaz127=:aaz127";
/*  69 */     Query query = session.createQuery(hql);
/*  70 */     query.setLong("aaz127", aaz127.longValue());
/*  71 */     List<Lca1> list = query.list();
/*  72 */     if (list != null && !list.isEmpty()) {
/*  73 */       throw new AppException("璇ヤ汉鍛樺凡缁忓姙鐞嗚繃宸ヤ激绛夌骇锛?);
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
/*     */   public RankAlterDTO loadBasicMessage(Long aac001) throws AppException {
/*  89 */     HBSession sess = HBUtil.getHBSession();
/*  90 */     String hql = "from Ac60 ac where ac.id.aac001=:aac001 and ac.id.eae003=:eae003";
/*  91 */     Query query = sess.createQuery(hql);
/*  92 */     query.setLong("aac001", aac001.longValue());
/*  93 */     query.setString("eae003", "30");
/*  94 */     Ac60 ac60 = (Ac60)query.uniqueResult();
/*     */     
/*  96 */     if (ac60 == null) {
/*  97 */       throw new AppException("璇ヤ汉鍛樹笉鏄伐浼ゅ畾鏈熶韩鍙椾汉鍛橈紒");
/*     */     }
/*     */     
/* 100 */     hql = "from Lc01 lc where lc.aac001=:aac001";
/* 101 */     query = sess.createQuery(hql);
/* 102 */     query.setLong("aac001", aac001.longValue());
/* 103 */     Lc01 lc01 = (Lc01)query.uniqueResult();
/* 104 */     if (lc01 == null) {
/* 105 */       throw new AppException("璇ヤ汉鍛樹笉瀛樺湪锛?);
/*     */     }
/* 107 */     hql = "from Lc31 lc where lc.aaz127=:aaz127";
/* 108 */     query = sess.createQuery(hql);
/* 109 */     query.setLong("aaz127", lc01.getAaz127().longValue());
/* 110 */     Lc31 lc31 = (Lc31)query.uniqueResult();
/* 111 */     if (lc31 == null) {
/* 112 */       throw new AppException("璇ヤ汉鍛樻湭杩涜宸ヤ激璁ゅ畾锛?);
/*     */     }
/*     */     
/* 115 */     RankAlterDTO rankAlterDTO = new RankAlterDTO();
/* 116 */     BeanUtil.propertyCopy(ac60, rankAlterDTO);
/* 117 */     rankAlterDTO.setElc008(lc01.getAla040());
/* 118 */     rankAlterDTO.setElc009(lc01.getAlc060());
/* 119 */     rankAlterDTO.setAaz127(lc01.getAaz127());
/* 120 */     rankAlterDTO.setElc001(lc01.getElc001());
/* 121 */     rankAlterDTO.setAae013(lc01.getAae013());
/* 122 */     rankAlterDTO.setAlc020(DateUtil.formatDate(lc01.getAlc020()));
/* 123 */     if (lc31.getAlc034() != null) {
/* 124 */       rankAlterDTO.setAlc034old(DateUtil.formatDate(lc31.getAlc034()));
/*     */     }
/* 126 */     if (lc31.getElc013() != null) {
/* 127 */       rankAlterDTO.setElc013old(DateUtil.formatDate(lc31.getElc013()));
/*     */     }
/*     */     
/* 130 */     return rankAlterDTO;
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
/*     */   public BenefitConfirmDTO calculateBenefit(CalculateBenefitDTO calculateBenefitDTO) throws AppException {
/* 145 */     HBSession session = HBUtil.getHBSession();
/* 146 */     String hql = "from La03 a where a.ala041=:ala041 and (a.ala040=:ala040 or a.ala040 is null) and (a.alc060=:alc060 or a.alc060 is null) and (a.aae042>=:aae041 or a.aae042 is null) and a.aae041<=:aae041 order by a.aaa036";
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 151 */     Query query = session.createQuery(hql);
/*     */     
/* 153 */     query.setString("ala041", calculateBenefitDTO.getAla041());
/*     */     
/* 155 */     query.setString("ala040", calculateBenefitDTO.getAla040());
/*     */     
/* 157 */     query.setString("alc060", calculateBenefitDTO.getAlc060());
/*     */     
/* 159 */     query.setLong("aae041", Long.valueOf(calculateBenefitDTO.getAlc020()).longValue());
/*     */     
/* 161 */     List<La03> list = query.list();
/*     */     
/* 163 */     if (list.size() <= 0) {
/* 164 */       throw new AppException("娌℃湁绗﹀悎鏉′欢鐨勫緟閬囦俊鎭紒");
/*     */     }
/*     */ 
/*     */     
/* 168 */     BenefitConfirmDTO benefitConfirmDTO = new BenefitConfirmDTO();
/*     */     
/* 170 */     benefitConfirmDTO.setEac046(Double.valueOf("0.00"));
/*     */     
/* 172 */     List<OnceBenefitItemDTO> list_dto = new ArrayList<OnceBenefitItemDTO>();
/*     */     
/* 174 */     YearPolicyParaBS yearPolicyParaBS = new YearPolicyParaBS();
/*     */     
/* 176 */     Double localavg = null;
/*     */     
/* 178 */     BenefitItemDTO benefitItemDTO = null;
/*     */     
/* 180 */     CalcOnceBenefitBS calcOnceBenefitBS = new CalcOnceBenefitBS();
/*     */     
/* 182 */     SysCal sysCal = new SysCal();
/*     */     
/* 184 */     for (La03 la : list) {
/* 185 */       if (calculateBenefitDTO.getBiaoji().equals("1")) {
/* 186 */         if (!la.getAaa036().equals("300003")) {
/*     */           
/* 188 */           OnceBenefitItemDTO onceBenefitItemDTO1 = new OnceBenefitItemDTO();
/*     */           
/* 190 */           onceBenefitItemDTO1.setAaa036(la.getAaa036());
/*     */           
/* 192 */           onceBenefitItemDTO1.setAae041(Long.valueOf(calculateBenefitDTO.getAlc020()));
/*     */           
/* 194 */           if (la.getEae011().equals("0")) {
/*     */ 
/*     */             
/* 197 */             localavg = Double.valueOf(yearPolicyParaBS.getYearPolicyPara("01", Long.valueOf(calculateBenefitDTO.getEae007().longValue())));
/*     */             
/* 199 */             onceBenefitItemDTO1.setAae019(Double.valueOf(Arith.round(Arith.mul(la.getEae010().doubleValue(), Arith.div(localavg.doubleValue(), 12.0D)), 2)));
/* 200 */           } else if (la.getEae011().equals("1")) {
/*     */             
/* 202 */             onceBenefitItemDTO1.setAae019(Double.valueOf(Arith.round(Arith.mul(la.getEae010().doubleValue(), calculateBenefitDTO.getElc001().doubleValue()), 2)));
/* 203 */           } else if (la.getEae011().equals("2")) {
/*     */             
/* 205 */             onceBenefitItemDTO1.setAae019(Double.valueOf(Arith.round(la.getEae010().doubleValue(), 2)));
/*     */           } 
/*     */ 
/*     */           
/* 209 */           benefitItemDTO = BenefitPayBS.getFixBenefitItem(la.getAaa036());
/*     */ 
/*     */           
/* 212 */           onceBenefitItemDTO1.setAaa037(benefitItemDTO.getAaa037());
/* 213 */           if (benefitItemDTO.getEae004().equals("0")) {
/* 214 */             calcOnceBenefitBS.setAac001(calculateBenefitDTO.getAac001());
/* 215 */             calcOnceBenefitBS.setAaa036(la.getAaa036());
/* 216 */             calcOnceBenefitBS.setAae019(onceBenefitItemDTO1.getAae019());
/* 217 */             calcOnceBenefitBS.setAae041(calculateBenefitDTO.getEae007());
/* 218 */             calcOnceBenefitBS.setAae042(null);
/* 219 */           } else if (benefitItemDTO.getEae004().equals("1")) {
/* 220 */             calcOnceBenefitBS.setAac001(calculateBenefitDTO.getAac001());
/* 221 */             calcOnceBenefitBS.setAaa036(la.getAaa036());
/* 222 */             calcOnceBenefitBS.setAae019(onceBenefitItemDTO1.getAae019());
/*     */ 
/*     */             
/* 225 */             hql = "from Ac83 ac where ac.aaa036=:aaa036 and ac.eaz047 in (select a.eaz047 from Ac82 a where a.aac001=:aac001 and a.eae003='30') order by ac.eac064 desc";
/* 226 */             query = session.createQuery(hql);
/* 227 */             query.setLong("aac001", calculateBenefitDTO.getAac001().longValue());
/* 228 */             query.setString("aaa036", la.getAaa036());
/*     */             
/* 230 */             List<Ac83> l = query.list();
/*     */             
/* 232 */             if (l.isEmpty()) {
/* 233 */               calcOnceBenefitBS.setAae041(sysCal.getPjym());
/* 234 */               calcOnceBenefitBS.setAae042(sysCal.getPjym());
/*     */             } else {
/* 236 */               calcOnceBenefitBS.setAae041(((Ac83)l.get(0)).getEac064());
/* 237 */               calcOnceBenefitBS.setAae042(((Ac83)l.get(0)).getEac064());
/*     */             } 
/*     */           } 
/*     */ 
/*     */           
/* 242 */           calcOnceBenefitBS.calc();
/*     */           
/* 244 */           onceBenefitItemDTO1.setEac062(calcOnceBenefitBS.getEac062());
/*     */           
/* 246 */           onceBenefitItemDTO1.setEac063(calcOnceBenefitBS.getEac063());
/*     */ 
/*     */           
/* 249 */           benefitConfirmDTO.setEac046(Double.valueOf(Arith.add(benefitConfirmDTO.getEac046().doubleValue(), onceBenefitItemDTO1.getEac063().doubleValue())));
/* 250 */           list_dto.add(onceBenefitItemDTO1);
/*     */         }  continue;
/*     */       } 
/* 253 */       calculateBenefitDTO.getBiaoji2().equals("1");
/*     */       
/* 255 */       OnceBenefitItemDTO onceBenefitItemDTO = new OnceBenefitItemDTO();
/*     */       
/* 257 */       onceBenefitItemDTO.setAaa036(la.getAaa036());
/*     */       
/* 259 */       onceBenefitItemDTO.setAae041(Long.valueOf(calculateBenefitDTO.getAlc020()));
/*     */       
/* 261 */       if (la.getEae011().equals("0")) {
/*     */         
/* 263 */         if (calculateBenefitDTO.getAla040().equals("00")) {
/*     */           
/* 265 */           if (calculateBenefitDTO.getAlc040() == null) {
/* 266 */             localavg = Double.valueOf(yearPolicyParaBS.getYearPolicyPara("01", (new SysCal()).getPyym()));
/*     */           } else {
/* 268 */             localavg = Double.valueOf(yearPolicyParaBS.getYearPolicyPara("01", Long.valueOf(calculateBenefitDTO.getAlc040())));
/*     */           } 
/*     */         } else {
/*     */           
/* 272 */           localavg = Double.valueOf(yearPolicyParaBS.getYearPolicyPara("01", Long.valueOf(calculateBenefitDTO.getAlc020())));
/*     */         } 
/*     */ 
/*     */         
/* 276 */         onceBenefitItemDTO.setAae019(Double.valueOf(Arith.round(Arith.mul(la.getEae010().doubleValue(), Arith.div(localavg.doubleValue(), 12.0D)), 2)));
/* 277 */       } else if (la.getEae011().equals("1")) {
/*     */         
/* 279 */         onceBenefitItemDTO.setAae019(Double.valueOf(Arith.round(Arith.mul(la.getEae010().doubleValue(), calculateBenefitDTO.getElc001().doubleValue()), 2)));
/* 280 */       } else if (la.getEae011().equals("2")) {
/*     */         
/* 282 */         onceBenefitItemDTO.setAae019(Double.valueOf(Arith.round(la.getEae010().doubleValue(), 2)));
/*     */       } 
/*     */ 
/*     */       
/* 286 */       benefitItemDTO = BenefitPayBS.getFixBenefitItem(la.getAaa036());
/*     */ 
/*     */       
/* 289 */       onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 290 */       if (benefitItemDTO.getEae004().equals("0")) {
/* 291 */         calcOnceBenefitBS.setAac001(calculateBenefitDTO.getAac001());
/* 292 */         calcOnceBenefitBS.setAaa036(la.getAaa036());
/* 293 */         calcOnceBenefitBS.setAae019(onceBenefitItemDTO.getAae019());
/* 294 */         calcOnceBenefitBS.setAae041(calculateBenefitDTO.getEae007());
/* 295 */         calcOnceBenefitBS.setAae042(null);
/* 296 */       } else if (benefitItemDTO.getEae004().equals("1")) {
/* 297 */         calcOnceBenefitBS.setAac001(calculateBenefitDTO.getAac001());
/* 298 */         calcOnceBenefitBS.setAaa036(la.getAaa036());
/* 299 */         calcOnceBenefitBS.setAae019(onceBenefitItemDTO.getAae019());
/*     */ 
/*     */         
/* 302 */         hql = "from Ac83 ac where ac.aaa036=:aaa036 and ac.eaz047 in (select a.eaz047 from Ac82 a where a.aac001=:aac001 and a.eae003='30') order by ac.eac064 desc";
/* 303 */         query = session.createQuery(hql);
/* 304 */         query.setLong("aac001", calculateBenefitDTO.getAac001().longValue());
/* 305 */         query.setString("aaa036", la.getAaa036());
/*     */         
/* 307 */         List<Ac83> l = query.list();
/*     */         
/* 309 */         if (l.isEmpty()) {
/* 310 */           calcOnceBenefitBS.setAae041(sysCal.getPjym());
/* 311 */           calcOnceBenefitBS.setAae042(sysCal.getPjym());
/*     */         } else {
/* 313 */           calcOnceBenefitBS.setAae041(((Ac83)l.get(0)).getEac064());
/* 314 */           calcOnceBenefitBS.setAae042(((Ac83)l.get(0)).getEac064());
/*     */         } 
/*     */       } 
/*     */ 
/*     */       
/* 319 */       calcOnceBenefitBS.calc();
/*     */       
/* 321 */       onceBenefitItemDTO.setEac062(calcOnceBenefitBS.getEac062());
/*     */       
/* 323 */       onceBenefitItemDTO.setEac063(calcOnceBenefitBS.getEac063());
/*     */ 
/*     */       
/* 326 */       benefitConfirmDTO.setEac046(Double.valueOf(Arith.add(benefitConfirmDTO.getEac046().doubleValue(), onceBenefitItemDTO.getEac063().doubleValue())));
/* 327 */       list_dto.add(onceBenefitItemDTO);
/*     */     } 
/*     */ 
/*     */     
/* 331 */     benefitConfirmDTO.setList(list_dto);
/*     */     
/* 333 */     return benefitConfirmDTO;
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
/* 345 */     HBSession sess = HBUtil.getHBSession();
/* 346 */     Lca1 lca1 = new Lca1();
/* 347 */     BeanUtil.propertyCopy(this.rankAlterSaveDTO, lca1);
/* 348 */     sess.save(lca1);
/*     */     
/* 350 */     Ac72 ac72 = new Ac72();
/* 351 */     BeanUtil.propertyCopy(this.rankAlterSaveDTO, ac72);
/* 352 */     sess.save(ac72);
/*     */     
/* 354 */     for (BenefitConfirmItemDTO dto : this.items) {
/* 355 */       Ac73Id id = new Ac73Id();
/* 356 */       id.setAaz308(dto.getAaz308());
/* 357 */       id.setAaa036(dto.getAaa036());
/* 358 */       Ac73 ac73 = new Ac73();
/* 359 */       ac73.setId(id);
/* 360 */       if (dto.getAae019().doubleValue() != 0.0D) {
/* 361 */         ac73.setAae019(dto.getAae019());
/* 362 */         sess.save(ac73);
/*     */       } 
/*     */     } 
/* 365 */     return null;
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
/* 379 */     HBSession sess = HBUtil.getHBSession();
/* 380 */     Lca1 lca1 = (Lca1)sess.load(Lca1.class, aaz308);
/* 381 */     Ac72 ac72 = (Ac72)sess.load(Ac72.class, aaz308);
/* 382 */     this.rankAlterSaveDTO = new RankAlterSaveDTO();
/* 383 */     BeanUtil.propertyCopy(lca1, this.rankAlterSaveDTO);
/* 384 */     BeanUtil.propertyCopy(ac72, this.rankAlterSaveDTO);
/*     */     
/* 386 */     String hql = "from Ac73 ac where ac.id.aaz308=:aaz308";
/* 387 */     Query query = sess.createQuery(hql);
/* 388 */     query.setLong("aaz308", aaz308.longValue());
/* 389 */     List<Ac73> list = query.list();
/* 390 */     this.items = new ArrayList<BenefitConfirmItemDTO>();
/* 391 */     for (Ac73 a : list) {
/* 392 */       BenefitConfirmItemDTO dto = new BenefitConfirmItemDTO();
/* 393 */       dto.setAaz308(a.getId().getAaz308());
/* 394 */       dto.setAaa036(a.getId().getAaa036());
/* 395 */       dto.setAae019(a.getAae019());
/* 396 */       this.items.add(dto);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {
/* 403 */     String ala040 = this.rankAlterSaveDTO.getAla040();
/*     */     
/* 405 */     if (!ala040.equals("01") && !ala040.equals("02") && !ala040.equals("03") && 
/* 406 */       !ala040.equals("04")) {
/*     */       return;
/*     */     }
/*     */     
/* 410 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 412 */     String hql = "from Lc31 lc where lc.aaz127=:aaz127";
/* 413 */     Query query = sess.createQuery(hql);
/* 414 */     query.setLong("aaz127", this.rankAlterSaveDTO.getAaz127().longValue());
/* 415 */     Lc31 lc31 = (Lc31)query.uniqueResult();
/*     */     
/* 417 */     hql = "from Ac60 ac where ac.id.aac001=:aac001 and ac.id.eae003=:eae003";
/* 418 */     query = sess.createQuery(hql);
/* 419 */     query.setLong("aac001", this.rankAlterSaveDTO.getAac001().longValue());
/* 420 */     query.setString("eae003", "30");
/* 421 */     Ac60 ac60 = (Ac60)query.uniqueResult();
/* 422 */     if (ac60 == null) {
/* 423 */       ac60 = new Ac60();
/* 424 */       BeanUtil.propertyCopy(this.rankAlterSaveDTO, ac60);
/* 425 */       Ac60Id id = new Ac60Id();
/* 426 */       id.setAac001(this.rankAlterSaveDTO.getAac001());
/* 427 */       id.setEae003("30");
/* 428 */       ac60.setId(id);
/* 429 */       ac60.setAae116("0");
/*     */       
/* 431 */       sess.save(ac60);
/*     */     } else {
/* 433 */       BeanUtil.propertyCopy(this.rankAlterSaveDTO, ac60);
/* 434 */       Ac60Id id = new Ac60Id();
/* 435 */       id.setAac001(this.rankAlterSaveDTO.getAac001());
/* 436 */       id.setEae003("30");
/* 437 */       ac60.setId(id);
/*     */ 
/*     */       
/* 440 */       sess.update(ac60);
/*     */     } 
/*     */     
/* 443 */     hql = "from Lc01 lc where lc.aac001=:aac001";
/* 444 */     query = sess.createQuery(hql);
/* 445 */     query.setLong("aac001", this.rankAlterSaveDTO.getAac001().longValue());
/* 446 */     Lc01 lc01 = (Lc01)query.uniqueResult();
/*     */     
/* 448 */     if (lc01 == null) {
/* 449 */       lc01 = new Lc01();
/* 450 */       BeanUtil.propertyCopy(this.rankAlterSaveDTO, lc01);
/* 451 */       lc01.setAlc020(lc31.getAlc020());
/*     */       
/* 453 */       sess.save(lc01);
/*     */     } else {
/* 455 */       BeanUtil.propertyCopy(this.rankAlterSaveDTO, lc01);
/* 456 */       lc01.setAlc020(lc31.getAlc020());
/*     */       
/* 458 */       sess.update(lc01);
/*     */     } 
/*     */     
/* 461 */     BenefitItemDTO benefitItemDTO = null;
/* 462 */     for (BenefitConfirmItemDTO dto : this.items) {
/*     */       
/* 464 */       benefitItemDTO = BenefitPayBS.getFixBenefitItem(dto.getAaa036());
/* 465 */       if (benefitItemDTO.getEae004().equals("0")) {
/*     */         
/* 467 */         hql = "from Ac61 a where a.aac001=:aac001 and a.aaa036=:aaa036";
/* 468 */         query = sess.createQuery(hql);
/* 469 */         query.setLong("aac001", this.rankAlterSaveDTO.getAac001().longValue());
/* 470 */         query.setString("aaa036", dto.getAaa036());
/* 471 */         Ac61 ac61 = (Ac61)query.uniqueResult();
/*     */         
/* 473 */         if (ac61 != null) {
/* 474 */           sess.delete(ac61);
/* 475 */           sess.flush();
/*     */         } 
/*     */         
/* 478 */         ac61 = new Ac61();
/* 479 */         ac61.setAaz179(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ179"))));
/* 480 */         ac61.setAac001(this.rankAlterSaveDTO.getAac001());
/* 481 */         ac61.setAaa036(dto.getAaa036());
/* 482 */         ac61.setAae019(dto.getAae019());
/* 483 */         ac61.setAae041(this.rankAlterSaveDTO.getEae007());
/*     */         
/* 485 */         sess.save(ac61);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\injury\bs\RankAlterBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
