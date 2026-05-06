/*     */ package WEB.com.insigma.siis.local.business.injury.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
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
/*     */ import com.insigma.siis.local.business.common.bs.YearPolicyParaBS;
/*     */ import com.insigma.siis.local.business.injury.bs.BenefitConfirmDTO;
/*     */ import com.insigma.siis.local.business.injury.bs.BenefitConfirmSaveDTO;
/*     */ import com.insigma.siis.local.business.injury.bs.CalculateBenefitDTO;
/*     */ import com.insigma.siis.local.business.injury.entity.La03;
/*     */ import com.insigma.siis.local.business.injury.entity.Lc01;
/*     */ import com.insigma.siis.local.business.injury.entity.Lc04;
/*     */ import com.insigma.siis.local.business.injury.entity.Lc31;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ public class BenefitConfirmEventBS
/*     */   extends BSSupport
/*     */   implements IEvent
/*     */ {
/*     */   private BenefitConfirmSaveDTO benefitConfirmSaveDTO;
/*     */   private List<BenefitConfirmItemDTO> items;
/*     */   
/*     */   public BenefitConfirmSaveDTO getBenefitConfirmSaveDTO() {
/*  43 */     return this.benefitConfirmSaveDTO;
/*     */   }
/*     */   
/*     */   public void setBenefitConfirmSaveDTO(BenefitConfirmSaveDTO benefitConfirmSaveDTO) {
/*  47 */     this.benefitConfirmSaveDTO = benefitConfirmSaveDTO;
/*     */   }
/*     */   
/*     */   public List<BenefitConfirmItemDTO> getItems() {
/*  51 */     return this.items;
/*     */   }
/*     */   
/*     */   public void setItems(List<BenefitConfirmItemDTO> items) {
/*  55 */     this.items = items;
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
/*     */   public void checkAlreadyConfirm(Long aaz127) throws AppException {
/*  67 */     HBSession session = HBUtil.getHBSession();
/*  68 */     String hql = "from Lc04 a where a.aaz127=:aaz127";
/*  69 */     Query query = session.createQuery(hql);
/*  70 */     query.setLong("aaz127", aaz127.longValue());
/*  71 */     Lc04 lc04 = (Lc04)query.uniqueResult();
/*  72 */     if (lc04 != null) {
/*  73 */       throw new AppException("璇ヤ汉鍛樺凡缁忓姙鐞嗚繃宸ヤ激寰呴亣鏍稿畾锛?);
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
/*     */   public BenefitConfirmDTO calculateBenefit(CalculateBenefitDTO calculateBenefitDTO) throws AppException {
/*  89 */     HBSession session = HBUtil.getHBSession();
/*  90 */     String hql = "from La03 a where a.ala041=:ala041 and (a.ala040=:ala040 or a.ala040 is null) and (a.alc060=:alc060 or a.alc060 is null) and (a.aae042>=:aae041 or a.aae042 is null) and a.aae041<=:aae041 order by a.aaa036";
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  95 */     Query query = session.createQuery(hql);
/*  96 */     query.setString("ala041", calculateBenefitDTO.getAla041());
/*  97 */     query.setString("ala040", calculateBenefitDTO.getAla040());
/*  98 */     query.setString("alc060", calculateBenefitDTO.getAlc060());
/*     */     
/* 100 */     if (calculateBenefitDTO.getAla040().equals("00")) {
/*     */       
/* 102 */       query.setLong("aae041", Long.valueOf(calculateBenefitDTO.getAlc040()).longValue());
/*     */ 
/*     */     
/*     */     }
/* 106 */     else if (Long.valueOf(calculateBenefitDTO.getAlc031()).longValue() >= 201101L) {
/* 107 */       query.setLong("aae041", Long.valueOf(calculateBenefitDTO.getAlc031()).longValue());
/*     */     } else {
/*     */       
/* 110 */       query.setLong("aae041", Long.valueOf(calculateBenefitDTO.getAlc020()).longValue());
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
/* 121 */     List<La03> list = query.list();
/*     */     
/* 123 */     if (list.size() <= 0) {
/* 124 */       throw new AppException("娌℃湁绗﹀悎鏉′欢鐨勫緟閬囦俊鎭紒");
/*     */     }
/*     */ 
/*     */     
/* 128 */     BenefitConfirmDTO benefitConfirmDTO = new BenefitConfirmDTO();
/*     */     
/* 130 */     benefitConfirmDTO.setEac046(Double.valueOf("0.00"));
/*     */     
/* 132 */     benefitConfirmDTO.setEac046s(Double.valueOf("0.00"));
/*     */     
/* 134 */     List<OnceBenefitItemDTO> list_dto = new ArrayList<OnceBenefitItemDTO>();
/*     */     
/* 136 */     YearPolicyParaBS yearPolicyParaBS = new YearPolicyParaBS();
/*     */     
/* 138 */     Double localavg = null;
/*     */     
/* 140 */     BenefitItemDTO benefitItemDTO = null;
/*     */     
/* 142 */     CalcOnceBenefitBS calcOnceBenefitBS = new CalcOnceBenefitBS();
/*     */     
/* 144 */     SysCal sysCal = new SysCal();
/*     */     
/* 146 */     for (La03 la : list) {
/*     */       
/* 148 */       OnceBenefitItemDTO onceBenefitItemDTO = new OnceBenefitItemDTO();
/*     */       
/* 150 */       onceBenefitItemDTO.setAaa036(la.getAaa036());
/*     */       
/* 152 */       if (la.getEae011().equals("0")) {
/* 153 */         if (calculateBenefitDTO.getAla040().equals("00")) {
/*     */           
/* 155 */           localavg = Double.valueOf(yearPolicyParaBS.getYearPolicyPara("01", Long.valueOf(calculateBenefitDTO.getAlc040())));
/*     */         }
/* 157 */         else if (calculateBenefitDTO.getAla041().equals("03") || calculateBenefitDTO.getAla041().equals("05")) {
/*     */           
/* 159 */           localavg = Double.valueOf(yearPolicyParaBS.getYearPolicyPara("01", Long.valueOf(calculateBenefitDTO.getAlc020())));
/*     */         } else {
/*     */           
/* 162 */           localavg = Double.valueOf(yearPolicyParaBS.getYearPolicyPara("01", Long.valueOf(calculateBenefitDTO.getAlc034())));
/*     */         } 
/*     */ 
/*     */ 
/*     */         
/* 167 */         if (la.getAaa036().equals("300102")) {
/*     */           
/* 169 */           String hql_lc31 = "from Lc31 a where a.aac001=:aac001 and a.ala040='00'";
/* 170 */           Query query_lc31 = session.createQuery(hql_lc31);
/* 171 */           query_lc31.setLong("aac001", calculateBenefitDTO.getAac001().longValue());
/* 172 */           List<Lc31> list_lc31 = query_lc31.list();
/*     */           
/* 174 */           if (!list_lc31.isEmpty() && ((Lc31)list_lc31.get(0)).getAlc031() != null && (
/* 175 */             (Lc31)list_lc31.get(0)).getAlc031().after(DateUtil.parseDate("2011-01-01"))) {
/* 176 */             onceBenefitItemDTO.setAae019(Double.valueOf(Arith.round(Arith.mul(
/* 177 */                       yearPolicyParaBS.getYearPolicyPara("03", Long.valueOf(calculateBenefitDTO.getAlc020())), 20.0D), 2)));
/*     */           } else {
/*     */             
/* 180 */             onceBenefitItemDTO.setAae019(Double.valueOf(Arith.round(Arith.mul(la.getEae010().doubleValue(), Arith.div(localavg.doubleValue(), 12.0D)), 2)));
/*     */           } 
/*     */         } else {
/*     */           
/* 184 */           onceBenefitItemDTO.setAae019(Double.valueOf(Arith.round(Arith.mul(la.getEae010().doubleValue(), Arith.div(localavg.doubleValue(), 12.0D)), 2)));
/*     */         } 
/* 186 */       } else if (la.getEae011().equals("1")) {
/* 187 */         Double localavgs = Double.valueOf(yearPolicyParaBS.getYearPolicyPara("51", Long.valueOf(calculateBenefitDTO.getEae007().longValue())));
/* 188 */         Double s = Double.valueOf(Arith.sub(Arith.round(Arith.mul(la.getEae010().doubleValue(), calculateBenefitDTO.getElc001().doubleValue()), 2), localavgs.doubleValue()));
/* 189 */         if (s.doubleValue() >= 0.0D) {
/* 190 */           onceBenefitItemDTO.setAae019(Double.valueOf(Arith.round(Arith.mul(la.getEae010().doubleValue(), calculateBenefitDTO.getElc001().doubleValue()), 2)));
/*     */         } else {
/* 192 */           onceBenefitItemDTO.setAae019(localavgs);
/*     */         }
/*     */       
/*     */       }
/* 196 */       else if (la.getEae011().equals("2")) {
/*     */ 
/*     */ 
/*     */         
/* 200 */         onceBenefitItemDTO.setAae019(Double.valueOf(Arith.round(la.getEae010().doubleValue(), 2)));
/*     */       } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 208 */       if (calculateBenefitDTO.getAla040().equals("00")) {
/*     */         
/* 210 */         onceBenefitItemDTO.setAae041(Long.valueOf(calculateBenefitDTO.getAlc020()));
/*     */       } else {
/*     */         
/* 213 */         onceBenefitItemDTO.setAae041(Long.valueOf(calculateBenefitDTO.getAlc020()));
/*     */       } 
/*     */ 
/*     */       
/* 217 */       benefitItemDTO = BenefitPayBS.getFixBenefitItem(la.getAaa036());
/*     */       
/* 219 */       if (la.getAaa036().equals("300202")) {
/* 220 */         onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 221 */         onceBenefitItemDTO.setAae019(calculateBenefitDTO.getAae019());
/* 222 */         calcOnceBenefitBS.setAac001(calculateBenefitDTO.getAac001());
/* 223 */         calcOnceBenefitBS.setAaa036(la.getAaa036());
/* 224 */         calcOnceBenefitBS.setAae019(calculateBenefitDTO.getAae019());
/* 225 */         calcOnceBenefitBS.setAae041(sysCal.getPjym());
/* 226 */         calcOnceBenefitBS.setAae042(sysCal.getPjym());
/*     */       }
/*     */       else {
/*     */         
/* 230 */         onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 231 */         if (benefitItemDTO.getEae004().equals("0")) {
/* 232 */           calcOnceBenefitBS.setAac001(calculateBenefitDTO.getAac001());
/* 233 */           calcOnceBenefitBS.setAaa036(la.getAaa036());
/* 234 */           calcOnceBenefitBS.setAae019(onceBenefitItemDTO.getAae019());
/* 235 */           calcOnceBenefitBS.setAae041(calculateBenefitDTO.getEae007());
/* 236 */           if (la.getAaa036().equals("300002")) {
/* 237 */             calcOnceBenefitBS.setAae041(calculateBenefitDTO.getEae007_hlf());
/*     */           }
/* 239 */           calcOnceBenefitBS.setAae042(null);
/*     */ 
/*     */           
/* 242 */           benefitConfirmDTO.setEac046s(Double.valueOf(Arith.add(benefitConfirmDTO.getEac046s().doubleValue(), onceBenefitItemDTO.getAae019().doubleValue())));
/* 243 */         } else if (benefitItemDTO.getEae004().equals("1")) {
/* 244 */           calcOnceBenefitBS.setAac001(calculateBenefitDTO.getAac001());
/* 245 */           calcOnceBenefitBS.setAaa036(la.getAaa036());
/* 246 */           calcOnceBenefitBS.setAae019(onceBenefitItemDTO.getAae019());
/* 247 */           calcOnceBenefitBS.setAae041(sysCal.getPjym());
/* 248 */           calcOnceBenefitBS.setAae042(sysCal.getPjym());
/*     */         } 
/*     */       } 
/*     */       
/* 252 */       calcOnceBenefitBS.calc();
/*     */       
/* 254 */       onceBenefitItemDTO.setEac062(calcOnceBenefitBS.getEac062());
/*     */       
/* 256 */       onceBenefitItemDTO.setEac063(calcOnceBenefitBS.getEac063());
/*     */ 
/*     */       
/* 259 */       benefitConfirmDTO.setEac046(Double.valueOf(Arith.add(benefitConfirmDTO.getEac046().doubleValue(), onceBenefitItemDTO.getEac063().doubleValue())));
/*     */       
/* 261 */       list_dto.add(onceBenefitItemDTO);
/*     */     } 
/* 263 */     benefitConfirmDTO.setList(list_dto);
/*     */     
/* 265 */     return benefitConfirmDTO;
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
/*     */   public Object save() throws AppException {
/* 280 */     HBSession sess = HBUtil.getHBSession();
/* 281 */     Lc04 lc04 = new Lc04();
/* 282 */     BeanUtil.propertyCopy(this.benefitConfirmSaveDTO, lc04);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 290 */     sess.save(lc04);
/* 291 */     sess.flush();
/*     */     
/* 293 */     Ac72 ac72 = new Ac72();
/* 294 */     BeanUtil.propertyCopy(this.benefitConfirmSaveDTO, ac72);
/* 295 */     sess.save(ac72);
/*     */     
/* 297 */     for (int i = 0; i < this.items.size(); i++) {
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
/* 312 */       BenefitConfirmItemDTO dto = this.items.get(i);
/* 313 */       Ac73Id id = new Ac73Id();
/* 314 */       id.setAaz308(dto.getAaz308());
/* 315 */       id.setAaa036(dto.getAaa036());
/* 316 */       Ac73 ac73 = new Ac73();
/* 317 */       ac73.setId(id);
/* 318 */       if (dto.getAae019().doubleValue() != 0.0D) {
/* 319 */         ac73.setAae019(dto.getAae019());
/* 320 */         sess.save(ac73);
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 326 */     return null;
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
/* 340 */     HBSession sess = HBUtil.getHBSession();
/* 341 */     Lc04 lc04 = (Lc04)sess.load(Lc04.class, aaz308);
/* 342 */     Ac72 ac72 = (Ac72)sess.load(Ac72.class, aaz308);
/* 343 */     this.benefitConfirmSaveDTO = new BenefitConfirmSaveDTO();
/* 344 */     BeanUtil.propertyCopy(lc04, this.benefitConfirmSaveDTO);
/* 345 */     BeanUtil.propertyCopy(ac72, this.benefitConfirmSaveDTO);
/*     */     
/* 347 */     String hql = "from Ac73 ac where ac.id.aaz308=:aaz308";
/* 348 */     Query query = sess.createQuery(hql);
/* 349 */     query.setLong("aaz308", aaz308.longValue());
/* 350 */     List<Ac73> list = query.list();
/* 351 */     this.items = new ArrayList<BenefitConfirmItemDTO>();
/* 352 */     for (Ac73 a : list) {
/* 353 */       BenefitConfirmItemDTO dto = new BenefitConfirmItemDTO();
/* 354 */       dto.setAaz308(a.getId().getAaz308());
/* 355 */       dto.setAaa036(a.getId().getAaa036());
/* 356 */       dto.setAae019(a.getAae019());
/* 357 */       this.items.add(dto);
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
/*     */   public void audit() throws AppException {
/* 372 */     if (!this.benefitConfirmSaveDTO.getAla041().equals("02")) {
/*     */       return;
/*     */     }
/*     */     
/* 376 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 378 */     String hql = "from Lc31 lc where lc.aaz127=:aaz127";
/* 379 */     Query query = sess.createQuery(hql);
/* 380 */     query.setLong("aaz127", this.benefitConfirmSaveDTO.getAaz127().longValue());
/* 381 */     Lc31 lc31 = (Lc31)query.uniqueResult();
/*     */     
/* 383 */     hql = "from Ac60 ac where ac.id.aac001=:aac001 and ac.id.eae003=:eae003";
/* 384 */     query = sess.createQuery(hql);
/* 385 */     query.setLong("aac001", this.benefitConfirmSaveDTO.getAac001().longValue());
/* 386 */     query.setString("eae003", "30");
/* 387 */     Ac60 ac60 = (Ac60)query.uniqueResult();
/* 388 */     if (ac60 == null) {
/* 389 */       ac60 = new Ac60();
/* 390 */       BeanUtil.propertyCopy(this.benefitConfirmSaveDTO, ac60);
/* 391 */       Ac60Id id = new Ac60Id();
/* 392 */       id.setAac001(this.benefitConfirmSaveDTO.getAac001());
/* 393 */       id.setEae003("30");
/* 394 */       ac60.setId(id);
/* 395 */       ac60.setAae116("0");
/*     */       
/* 397 */       sess.save(ac60);
/*     */     } else {
/* 399 */       BeanUtil.propertyCopy(this.benefitConfirmSaveDTO, ac60);
/* 400 */       Ac60Id id = new Ac60Id();
/* 401 */       id.setAac001(this.benefitConfirmSaveDTO.getAac001());
/* 402 */       id.setEae003("30");
/* 403 */       ac60.setId(id);
/* 404 */       ac60.setAae116("0");
/*     */       
/* 406 */       sess.update(ac60);
/*     */     } 
/*     */     
/* 409 */     hql = "from Lc01 lc where lc.aac001=:aac001";
/* 410 */     query = sess.createQuery(hql);
/* 411 */     query.setLong("aac001", this.benefitConfirmSaveDTO.getAac001().longValue());
/* 412 */     Lc01 lc01 = (Lc01)query.uniqueResult();
/*     */     
/* 414 */     if (lc01 == null) {
/* 415 */       lc01 = new Lc01();
/* 416 */       BeanUtil.propertyCopy(this.benefitConfirmSaveDTO, lc01);
/* 417 */       lc01.setAlc020(lc31.getAlc020());
/* 418 */       lc01.setAla040(lc31.getAla040());
/* 419 */       lc01.setAlc060(lc31.getAlc060());
/*     */       
/* 421 */       sess.save(lc01);
/*     */     } else {
/* 423 */       BeanUtil.propertyCopy(this.benefitConfirmSaveDTO, lc01);
/* 424 */       lc01.setAlc020(lc31.getAlc020());
/* 425 */       lc01.setAla040(lc31.getAla040());
/* 426 */       lc01.setAlc060(lc31.getAlc060());
/*     */       
/* 428 */       sess.update(lc01);
/*     */     } 
/*     */ 
/*     */     
/* 432 */     hql = "from Ac61 ac where ac.aac001=:aac001 and ac.aaa036 in (select a.aaa036 from Aa17 a where a.eae003='30')";
/* 433 */     query = sess.createQuery(hql);
/* 434 */     query.setLong("aac001", this.benefitConfirmSaveDTO.getAac001().longValue());
/* 435 */     List<Ac61> list = query.list();
/*     */     
/* 437 */     if (list != null && !list.isEmpty()) {
/* 438 */       for (Ac61 a : list) {
/* 439 */         sess.delete(a);
/* 440 */         sess.flush();
/*     */       } 
/*     */     }
/*     */     
/* 444 */     BenefitItemDTO benefitItemDTO = null;
/* 445 */     for (BenefitConfirmItemDTO dto : this.items) {
/* 446 */       Ac61 ac61 = new Ac61();
/*     */       
/* 448 */       benefitItemDTO = BenefitPayBS.getFixBenefitItem(dto.getAaa036());
/* 449 */       if (benefitItemDTO.getEae004().equals("0")) {
/* 450 */         ac61.setAaz179(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ179"))));
/* 451 */         ac61.setAac001(this.benefitConfirmSaveDTO.getAac001());
/* 452 */         ac61.setAaa036(dto.getAaa036());
/* 453 */         ac61.setAae019(dto.getAae019());
/* 454 */         ac61.setAae041(this.benefitConfirmSaveDTO.getEae007());
/*     */         
/* 456 */         sess.save(ac61);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\injury\bs\BenefitConfirmEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
