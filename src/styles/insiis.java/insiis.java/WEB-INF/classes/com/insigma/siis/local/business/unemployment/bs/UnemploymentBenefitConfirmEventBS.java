/*     */ package WEB.com.insigma.siis.local.business.unemployment.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitConfirmItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Aa17;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60Id;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac61;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac72;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac73;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac73Id;
/*     */ import com.insigma.siis.local.business.common.bs.YearPolicyParaBS;
/*     */ import com.insigma.siis.local.business.unemployment.bs.CalcUnemploymentBenefitOutDTO;
/*     */ import com.insigma.siis.local.business.unemployment.bs.RelationDTO;
/*     */ import com.insigma.siis.local.business.unemployment.bs.TotalMonthsDTO;
/*     */ import com.insigma.siis.local.business.unemployment.bs.UnemploymentBenefitDTO;
/*     */ import com.insigma.siis.local.business.unemployment.entity.Jc10;
/*     */ import com.insigma.siis.local.business.unemployment.entity.Jc20;
/*     */ import com.insigma.siis.local.business.unemployment.entity.Jc22;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.io.Serializable;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import org.hibernate.Hibernate;
/*     */ import org.hibernate.Query;
/*     */ import org.hibernate.SQLQuery;
/*     */ import org.hibernate.type.Type;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class UnemploymentBenefitConfirmEventBS
/*     */   implements IEvent
/*     */ {
/*     */   private UnemploymentBenefitDTO unemploymentBenefitDTO;
/*     */   private List<BenefitConfirmItemDTO> ac73ItemLst;
/*     */   RelationDTO relationDTO;
/*     */   
/*     */   public List<BenefitConfirmItemDTO> getAc73ItemLst() {
/*  46 */     return this.ac73ItemLst;
/*     */   }
/*     */   
/*     */   public void setAc73ItemLst(List<BenefitConfirmItemDTO> ac73ItemLst) {
/*  50 */     this.ac73ItemLst = ac73ItemLst;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public CalcUnemploymentBenefitOutDTO calcUnemploymentCheck(Long aac001) throws AppException {
/*  57 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/*  59 */     String queryString = "from Jc20 t where t.aac001=:aac001 order by t.aaz308 desc";
/*  60 */     Query query = sess.createQuery(queryString);
/*  61 */     query.setLong("aac001", aac001.longValue());
/*  62 */     List<Jc20> list = query.list();
/*     */     
/*  64 */     if (list == null || list.isEmpty()) {
/*  65 */       throw new AppException("姝や汉杩樻湭澶变笟鐧昏");
/*     */     }
/*  67 */     Jc20 jc20 = list.get(0);
/*  68 */     String ejc005 = jc20.getEjc005();
/*  69 */     if (ejc005.equals("1")) {
/*  70 */       throw new AppException("姝や汉杩樻湭澶变笟鐧昏!");
/*     */     }
/*     */ 
/*     */     
/*  74 */     jc20 = list.get(0);
/*  75 */     String ejc001 = jc20.getEjc001();
/*  76 */     Query jc10Query = sess.createQuery("from Jc10 t where t.ejc001 =:ejc001").setString("ejc001", ejc001);
/*  77 */     if (jc10Query.list().size() > 0) {
/*  78 */       throw new AppException("姝や汉宸茬粡杩涜杩囧け涓氭牳瀹氾紒");
/*     */     }
/*  80 */     Query jc22Query = sess.createQuery("from Jc22 t where t.ejc001=:ejc001").setString("ejc001", ejc001);
/*  81 */     if (jc22Query.list().size() > 0) {
/*  82 */       throw new AppException("姝や汉宸茬粡杩涜杩囧け涓氭牳瀹?浣嗚繕鏈鏍革紝璇峰姞蹇鏍歌繘搴︼紒");
/*     */     }
/*     */     
/*  85 */     CalcUnemploymentBenefitOutDTO calcBenefitDTO = new CalcUnemploymentBenefitOutDTO();
/*  86 */     calcBenefitDTO.setEjc001(ejc001);
/*  87 */     calcBenefitDTO.setAjc059(calcLastBenefit(aac001));
/*  88 */     calcBenefitDTO.setAjc092(jc20.getAjc092());
/*  89 */     calcBenefitDTO.setEjc006(jc20.getEjc006());
/*  90 */     calcBenefitDTO.setAae005(jc20.getAae005());
/*  91 */     calcBenefitDTO.setAae007(jc20.getAae007());
/*  92 */     calcBenefitDTO.setAae006(jc20.getAae006());
/*  93 */     calcBenefitDTO.setEab036(jc20.getEab036());
/*  94 */     calcBenefitDTO.setEab037(jc20.getEab037());
/*     */     
/*  96 */     return calcBenefitDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int calcLastBenefit(Long aac001) throws AppException {
/* 107 */     HBSession sess = HBUtil.getHBSession();
/* 108 */     int last = 0;
/*     */     
/* 110 */     String qs1 = "from Jc10 t where t.aac001 =:aac001";
/* 111 */     Query query = sess.createQuery(qs1);
/* 112 */     query.setLong("aac001", aac001.longValue());
/* 113 */     List<Jc10> list1 = query.list();
/* 114 */     if (list1.size() != 0) {
/* 115 */       Jc10 jc10 = list1.get(0);
/* 116 */       Long ajc097 = jc10.getAjc097();
/*     */       
/* 118 */       String qs2 = "from Ac60 t where t.id.aac001 = :aac001 and t.id.eae003 =:eae003 order by t.eae007";
/* 119 */       query = sess.createQuery(qs2);
/* 120 */       query.setLong("aac001", aac001.longValue());
/* 121 */       query.setString("eae003", "50");
/* 122 */       List<?> list2 = query.list();
/* 123 */       Ac60 ac60 = (Ac60)list2.get(0);
/*     */       
/* 125 */       Long start = ac60.getEae007();
/* 126 */       String qs3 = "select count(*) as cnt from (select b.eac064 from Ac82 a,Ac83 b where a.eaz047 = b.eaz047 and aaa036 = :aaa036 and a.aac001 = :aac001 and b.eac064 >= :start group by eac064 having sum(aae019) > 0)";
/*     */ 
/*     */       
/* 129 */       SQLQuery query1 = sess.createSQLQuery(qs3);
/* 130 */       query1.setString("aaa036", "500001");
/* 131 */       query1.setLong("aac001", aac001.longValue());
/* 132 */       query1.setLong("start", start.longValue());
/* 133 */       query1.addScalar("cnt", (Type)Hibernate.LONG);
/* 134 */       Long a = Long.valueOf(ajc097.longValue() - ((Long)query1.uniqueResult()).longValue());
/* 135 */       last = a.intValue();
/*     */     } else {
/* 137 */       last = 0;
/*     */     } 
/*     */     
/* 140 */     return last;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean calcLastEjc001(Long aac001, String ejc001) throws AppException {
/* 150 */     HBSession sess = HBUtil.getHBSession();
/* 151 */     String query = "select ejc001  from Jc22 where aac001 = :aac001 and ejc001 =:ejc001";
/* 152 */     SQLQuery queryLastEjc001 = sess.createSQLQuery(query);
/* 153 */     queryLastEjc001.setLong("aac001", aac001.longValue());
/* 154 */     queryLastEjc001.setString("ejc001", ejc001);
/* 155 */     List<?> list2 = queryLastEjc001.list();
/* 156 */     if (list2.size() != 0) {
/* 157 */       return false;
/*     */     }
/* 159 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String queryEjc001(Long aac001) throws AppException {
/* 169 */     HBSession sess = HBUtil.getHBSession();
/* 170 */     String query = "select ejc001 from Jc20 where aaz308 = (select max(aaz308) from Jc20 where aac001 = :aac001)";
/*     */ 
/*     */     
/* 173 */     SQLQuery queryLastEjc001 = sess.createSQLQuery(query);
/* 174 */     queryLastEjc001.setLong("aac001", aac001.longValue());
/* 175 */     queryLastEjc001.addScalar("ejc001", (Type)Hibernate.STRING);
/*     */     
/* 177 */     String ejc001 = queryLastEjc001.list().get(0);
/* 178 */     return ejc001;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public TotalMonthsDTO queryAjc092(Long aac001) throws AppException {
/* 188 */     HBSession sess = HBUtil.getHBSession();
/* 189 */     String query = "from Jc20 t where t.aac001=:aac001 order by t.aaz308 desc";
/* 190 */     Query queryLastAjc092 = sess.createQuery(query);
/* 191 */     queryLastAjc092.setLong("aac001", aac001.longValue());
/* 192 */     TotalMonthsDTO totalMonthsDTO = new TotalMonthsDTO();
/* 193 */     Jc20 jc20 = queryLastAjc092.list().get(0);
/* 194 */     totalMonthsDTO.setAjc092(jc20.getAjc092());
/* 195 */     totalMonthsDTO.setEjc006(jc20.getEjc006());
/*     */     
/* 197 */     return totalMonthsDTO;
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
/*     */   public CalcUnemploymentBenefitOutDTO calcUnemploymentBenefit(Long aac001, Long ajc092, Long ajc059, Long ejc006) throws AppException {
/* 211 */     CalcUnemploymentBenefitOutDTO calcBenefitDTO = new CalcUnemploymentBenefitOutDTO();
/*     */     
/* 213 */     int lowMonth = calcBenefitMonth(ejc006);
/* 214 */     int normalMonth = calcBenefitMonth(ajc092);
/*     */     
/* 216 */     int ajc097 = ajc059.intValue() + normalMonth + (int)Math.round(lowMonth * 0.4D);
/* 217 */     calcBenefitDTO.setAaa111(normalMonth + (int)Math.round(lowMonth * 0.4D));
/*     */     
/* 219 */     if (ajc097 > 24) {
/* 220 */       calcBenefitDTO.setAjc097(24);
/*     */     } else {
/* 222 */       calcBenefitDTO.setAjc097(ajc097);
/*     */     } 
/*     */ 
/*     */     
/* 226 */     Double ajc151 = Double.valueOf((new YearPolicyParaBS()).getYearPolicyPara("12", (new SysCal()).getPyym()));
/* 227 */     calcBenefitDTO.setAjc151(ajc151);
/* 228 */     Double ajc076 = Double.valueOf((new YearPolicyParaBS()).getYearPolicyPara("13", (new SysCal()).getPyym()));
/* 229 */     calcBenefitDTO.setAjc076(ajc076);
/*     */     
/* 231 */     Long a = (new SysCal()).getOpym();
/* 232 */     if (calcBenefitDTO.getAjc097() > 0) {
/* 233 */       calcBenefitDTO.setEae007(String.valueOf(DateUtil.addMonths(
/* 234 */               a.intValue(), 1)));
/* 235 */       calcBenefitDTO.setEae008(String.valueOf(DateUtil.addMonths(
/* 236 */               a.intValue(), calcBenefitDTO.getAjc097())));
/*     */     } else {
/*     */       
/* 239 */       throw new AppException("娌℃湁澶变笟寰呴亣鍙互浜彈锛?);
/*     */     } 
/*     */     
/* 242 */     if (ajc092.longValue() == 0L) {
/* 243 */       calcBenefitDTO.setEac046(Double.valueOf(Arith.round(Arith.mul(Arith.mul(ajc151.doubleValue(), calcBenefitDTO.getAjc097()), 0.4D), 2)));
/*     */     } else {
/* 245 */       calcBenefitDTO.setEac046(new Double(0.0D));
/*     */     } 
/*     */     
/* 248 */     return calcBenefitDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public CalcUnemploymentBenefitOutDTO calcUnemploymentBenefit1(Long aac001, Long ajc092, Long ajc059, Long ejc006, String eje002) throws AppException {
/* 254 */     CalcUnemploymentBenefitOutDTO calcBenefitDTO = new CalcUnemploymentBenefitOutDTO();
/*     */     
/* 256 */     int lowMonth = calcBenefitMonth(ejc006);
/* 257 */     int normalMonth = calcBenefitMonth(ajc092);
/*     */     
/* 259 */     int ajc097 = ajc059.intValue() + normalMonth + (int)Math.round(lowMonth * 0.4D);
/* 260 */     calcBenefitDTO.setAaa111(normalMonth + (int)Math.round(lowMonth * 0.4D));
/*     */     
/* 262 */     if (ajc097 > 24) {
/* 263 */       calcBenefitDTO.setAjc097(24);
/*     */     } else {
/* 265 */       calcBenefitDTO.setAjc097(ajc097);
/*     */     } 
/*     */     
/* 268 */     Double ajc151 = Double.valueOf((new YearPolicyParaBS()).getYearPolicyPara("12", (new SysCal()).getPyym()));
/* 269 */     calcBenefitDTO.setAjc151(ajc151);
/* 270 */     Double ajc076 = Double.valueOf((new YearPolicyParaBS()).getYearPolicyPara("13", (new SysCal()).getPyym()));
/* 271 */     calcBenefitDTO.setAjc076(ajc076);
/*     */     
/* 273 */     Long a = (new SysCal()).getOpym();
/* 274 */     if (calcBenefitDTO.getAjc097() > 0) {
/* 275 */       calcBenefitDTO.setEae007(String.valueOf(DateUtil.addMonths(
/* 276 */               a.intValue(), 1)));
/* 277 */       calcBenefitDTO.setEae008(String.valueOf(DateUtil.addMonths(
/* 278 */               a.intValue(), calcBenefitDTO.getAjc097())));
/*     */     } else {
/*     */       
/* 281 */       throw new AppException("娌℃湁澶变笟寰呴亣鍙互浜彈锛?);
/*     */     } 
/*     */     
/* 284 */     if (eje002.equals("1")) {
/* 285 */       calcBenefitDTO.setEac046(Double.valueOf(Arith.round(Arith.mul(Arith.mul(ajc151.doubleValue(), calcBenefitDTO.getAjc097()), 0.4D), 2)));
/*     */     } else {
/* 287 */       calcBenefitDTO.setEac046(new Double(0.0D));
/*     */     } 
/*     */     
/* 290 */     return calcBenefitDTO;
/*     */   }
/*     */ 
/*     */   
/*     */   public int calcBenefitMonth(Long monthNum) throws AppException {
/* 295 */     int num = 0;
/* 296 */     if (monthNum.longValue() < 12L) {
/* 297 */       num = 0;
/*     */     } else {
/* 299 */       int temp = (monthNum.intValue() - 12) / 8;
/* 300 */       int residue = (monthNum.intValue() - 12) % 8;
/* 301 */       if (residue >= 4) {
/* 302 */         num = temp + 3;
/*     */       } else {
/* 304 */         num = temp + 2;
/*     */       } 
/*     */     } 
/* 307 */     return num;
/*     */   }
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/* 312 */     Jc22 jc22 = new Jc22();
/* 313 */     jc22.setEje002(this.unemploymentBenefitDTO.getEje002());
/* 314 */     BeanUtil.propertyCopy(this.unemploymentBenefitDTO, jc22);
/* 315 */     HBSession sess = HBUtil.getHBSession();
/* 316 */     sess.save(jc22);
/* 317 */     Ac72 ac72 = new Ac72();
/* 318 */     BeanUtil.propertyCopy(this.relationDTO, ac72);
/* 319 */     sess.save(ac72);
/* 320 */     for (int i = 0; i < this.ac73ItemLst.size(); i++) {
/* 321 */       Ac73 ac73 = new Ac73();
/* 322 */       Ac73Id ac73Id = new Ac73Id();
/* 323 */       ac73Id.setAaa036(((BenefitConfirmItemDTO)this.ac73ItemLst.get(i)).getAaa036());
/* 324 */       ac73Id.setAaz308(this.unemploymentBenefitDTO.getAaz308());
/* 325 */       ac73.setAae019(((BenefitConfirmItemDTO)this.ac73ItemLst.get(i)).getAae019());
/* 326 */       ac73.setId(ac73Id);
/* 327 */       sess.save(ac73);
/*     */     } 
/* 329 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/* 334 */     HBSession sess = HBUtil.getHBSession();
/* 335 */     Jc22 jc22 = (Jc22)sess.load(Jc22.class, aaz308);
/* 336 */     Ac72 ac72 = (Ac72)sess.load(Ac72.class, aaz308);
/* 337 */     this.unemploymentBenefitDTO = new UnemploymentBenefitDTO();
/* 338 */     BeanUtil.propertyCopy(jc22, this.unemploymentBenefitDTO);
/*     */     
/* 340 */     BeanUtil.propertyCopy(ac72, this.unemploymentBenefitDTO);
/* 341 */     Query query = sess.createQuery("from Ac73 where aaz308=:aaz308");
/* 342 */     query.setLong("aaz308", aaz308.longValue());
/* 343 */     Iterator<Ac73> ac73Lst = query.list().iterator();
/* 344 */     this.ac73ItemLst = new ArrayList<BenefitConfirmItemDTO>();
/* 345 */     while (ac73Lst.hasNext()) {
/* 346 */       BenefitConfirmItemDTO benefitConfirmItemDTO = new BenefitConfirmItemDTO();
/* 347 */       Ac73 ac73 = ac73Lst.next();
/* 348 */       benefitConfirmItemDTO.setAaz308(aaz308);
/* 349 */       benefitConfirmItemDTO.setAae019(ac73.getAae019());
/* 350 */       benefitConfirmItemDTO.setAaa036(ac73.getId().getAaa036());
/* 351 */       Aa17 aa17 = (Aa17)sess.load(Aa17.class, benefitConfirmItemDTO.getAaa036());
/* 352 */       if (aa17.getEae004().equals("0")) {
/* 353 */         this.ac73ItemLst.add(benefitConfirmItemDTO);
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {
/* 361 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 363 */     Jc10 jc10 = new Jc10();
/* 364 */     Query query = sess.createQuery("from Jc10 where aac001=:aac001");
/* 365 */     query.setLong("aac001", this.unemploymentBenefitDTO.getAac001().longValue());
/* 366 */     if (query.list().size() > 0) {
/* 367 */       Jc10 old_Jc10 = query.list().get(0);
/* 368 */       sess.delete(old_Jc10);
/*     */     } 
/* 370 */     BeanUtil.propertyCopy(this.unemploymentBenefitDTO, jc10);
/* 371 */     sess.save(jc10);
/*     */ 
/*     */     
/* 374 */     Ac60Id ac60Id = new Ac60Id();
/* 375 */     ac60Id.setAac001(this.unemploymentBenefitDTO.getAac001());
/* 376 */     ac60Id.setEae003("50");
/* 377 */     Ac60 old_Ac60 = (Ac60)sess.get(Ac60.class, (Serializable)ac60Id);
/* 378 */     if (old_Ac60 != null) {
/* 379 */       sess.delete(old_Ac60);
/*     */     }
/* 381 */     Ac60 ac60 = new Ac60();
/* 382 */     BeanUtil.propertyCopy(this.unemploymentBenefitDTO, ac60);
/* 383 */     if (this.unemploymentBenefitDTO.getEje002().equals("1")) {
/* 384 */       ac60.setAae116("2");
/*     */     } else {
/* 386 */       ac60.setAae116("0");
/*     */     } 
/* 388 */     ac60.setId(ac60Id);
/* 389 */     sess.save(ac60);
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
/* 419 */     List<Ac61> ac61List = sess.createQuery("from Ac61 a where a.aac001=:aac001 and a.aaa036 in (select b.aaa036 from Aa17 b where b.eae003='50')")
/* 420 */       .setLong("aac001", this.unemploymentBenefitDTO.getAac001().longValue()).list(); int i;
/* 421 */     for (i = 0; i < ac61List.size(); i++) {
/* 422 */       sess.delete(ac61List.get(i));
/*     */     }
/* 424 */     sess.flush();
/* 425 */     for (i = 0; i < this.ac73ItemLst.size(); i++) {
/* 426 */       BenefitConfirmItemDTO benefitConfirmItemDTO = this.ac73ItemLst.get(i);
/* 427 */       Ac61 ac61 = new Ac61();
/* 428 */       Long aaz179 = Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ179")));
/* 429 */       ac61.setAaz179(aaz179);
/* 430 */       ac61.setAac001(this.unemploymentBenefitDTO.getAac001());
/* 431 */       ac61.setAaa036(benefitConfirmItemDTO.getAaa036());
/* 432 */       ac61.setAae019(benefitConfirmItemDTO.getAae019());
/* 433 */       ac61.setAae041(this.unemploymentBenefitDTO.getEae007());
/* 434 */       sess.save(ac61);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public UnemploymentBenefitDTO getUnemploymentBenefitDTO() {
/* 440 */     return this.unemploymentBenefitDTO;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setUnemploymentBenefitDTO(UnemploymentBenefitDTO unemploymentBenefitDTO) {
/* 445 */     this.unemploymentBenefitDTO = unemploymentBenefitDTO;
/*     */   }
/*     */   
/*     */   public RelationDTO getRelationDTO() {
/* 449 */     return this.relationDTO;
/*     */   }
/*     */   
/*     */   public void setRelationDTO(RelationDTO relationDTO) {
/* 453 */     this.relationDTO = relationDTO;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\busines\\unemployment\bs\UnemploymentBenefitConfirmEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
