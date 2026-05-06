/*     */ package WEB.com.insigma.siis.local.business.suburbiamgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBTransaction;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.odin.framework.util.DateUtil;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.StatAccountMaintainDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelInsuranceBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelInsuranceDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.ArchivesCommonBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitConfirmItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60Id;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac61;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac72;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac73;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac73Id;
/*     */ import com.insigma.siis.local.business.common.bs.YearPolicyParaBS;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ic09;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ic10;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ic10Id;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.BenefitConfirmDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.BenefitConfirmSaveDTO;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.Connection;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class BenefitConfirmBS
/*     */   extends BSSupport
/*     */   implements IEvent
/*     */ {
/*     */   private BenefitConfirmSaveDTO benefitConfirmSaveDTO;
/*     */   private List<BenefitConfirmItemDTO> items;
/*     */   
/*     */   public BenefitConfirmSaveDTO getBenefitConfirmSaveDTO() {
/*  47 */     return this.benefitConfirmSaveDTO;
/*     */   }
/*     */   
/*     */   public void setBenefitConfirmSaveDTO(BenefitConfirmSaveDTO benefitConfirmSaveDTO) {
/*  51 */     this.benefitConfirmSaveDTO = benefitConfirmSaveDTO;
/*     */   }
/*     */   
/*     */   public List<BenefitConfirmItemDTO> getItems() {
/*  55 */     return this.items;
/*     */   }
/*     */   
/*     */   public void setItems(List<BenefitConfirmItemDTO> items) {
/*  59 */     this.items = items;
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
/*     */   public void checkIsNotAudit(Long aac001) throws AppException {
/*  72 */     HBSession session = HBUtil.getHBSession();
/*  73 */     String hql = "from Ic09 a where a.aac001=:aac001 and a.aae140='12'";
/*  74 */     Query query = session.createQuery(hql);
/*  75 */     query.setLong("aac001", aac001.longValue());
/*  76 */     List<Ic09> list = query.list();
/*     */     
/*  78 */     if (list.size() > 0) {
/*  79 */       throw new AppException("璇ヤ汉鍛樺姙鐞嗚繃鍩庝埂灞呮皯鍏昏€侀€€浼戝緟閬囨牳瀹?浣嗘湭瀹℃牳锛?);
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
/*  93 */     HBSession session = HBUtil.getHBSession();
/*  94 */     String hql = "from Ic10 a where a.id.aac001=:aac001 and (a.id.aae140='10' or a.id.aae140='11') and (a.aic161 like '1_' or a.aic161 like '2_' or a.aic161 like '3_')";
/*  95 */     Query query = session.createQuery(hql);
/*  96 */     query.setLong("aac001", aac001.longValue());
/*  97 */     List<Ic10> list = query.list();
/*     */     
/*  99 */     if (list.size() > 0) {
/* 100 */       throw new AppException("璇ヤ汉鍛樼殑鍏昏€佸凡閫€浼?鍩庝埂灞呮皯鍏昏€佷笉鑳藉啀閫€浼戯紒");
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
/*     */   public BenefitConfirmDTO calculateBenefit(BenefitConfirmDTO benefitConfirmDTO) throws AppException {
/* 114 */     HBSession sess = HBUtil.getHBSession();
/* 115 */     HBTransaction trans = null;
/*     */ 
/*     */     
/*     */     try {
/* 119 */       trans = sess.beginTransaction();
/*     */       
/* 121 */       PersonnelInsuranceDTO personelDto = (new PersonnelInsuranceBS())
/* 122 */         .getPersonnelInsuranceOne(benefitConfirmDTO.getAac001().longValue(), "12");
/*     */ 
/*     */       
/* 125 */       Long eac038 = Long.valueOf(DateUtil.getYM(benefitConfirmDTO.getAic162()).longValue());
/*     */ 
/*     */       
/* 128 */       calculatePsAccount(benefitConfirmDTO.getAac001(), personelDto.getAaz159(), eac038);
/*     */ 
/*     */       
/* 131 */       List<StatAccountMaintainDTO> list = ArchivesCommonBS.getIncumbencyPersonnelAccount(personelDto.getAaz159());
/* 132 */       if (list == null || list.isEmpty()) {
/* 133 */         throw new AppException("娌℃湁璇ヤ汉鍛樼殑鍩庝埂灞呮皯鍏昏€佸湪鑱岃处鎴蜂俊鎭紒");
/*     */       }
/*     */ 
/*     */       
/* 137 */       StatAccountMaintainDTO statAccountMaintainDTO = list.get(0);
/*     */       
/* 139 */       double aic165 = Arith.add(statAccountMaintainDTO.getEac028().doubleValue(), statAccountMaintainDTO.getEac030().doubleValue());
/* 140 */       aic165 = Arith.add(aic165, statAccountMaintainDTO.getEac027().doubleValue());
/* 141 */       aic165 = Arith.add(aic165, statAccountMaintainDTO.getEac029().doubleValue());
/*     */ 
/*     */       
/* 144 */       benefitConfirmDTO.setAic165(Double.valueOf(Arith.round(aic165, 2)));
/*     */ 
/*     */       
/* 147 */       Double elc002 = Double.valueOf(Arith.div(benefitConfirmDTO.getAic165().doubleValue(), 120.0D));
/* 148 */       String elc002s = Integer.toString((int)(elc002.doubleValue() * 100.0D));
/* 149 */       int num = Integer.parseInt(elc002s.substring(elc002s.length() - 1));
/* 150 */       if (num > 0) {
/* 151 */         if (num > 4) {
/* 152 */           elc002 = Double.valueOf(Arith.round(elc002.doubleValue(), 1));
/*     */         } else {
/* 154 */           elc002 = Double.valueOf(Arith.round(Arith.add(elc002.doubleValue(), 0.05D), 1));
/*     */         } 
/*     */       }
/* 157 */       benefitConfirmDTO.setElc002(Double.valueOf(Arith.round(elc002.doubleValue(), 1)));
/*     */ 
/*     */       
/* 160 */       SysCal syscal = new SysCal();
/*     */ 
/*     */       
/* 163 */       YearPolicyParaBS yearPolicyParaBS = new YearPolicyParaBS();
/*     */ 
/*     */       
/* 166 */       benefitConfirmDTO.setEic009(Double.valueOf(yearPolicyParaBS.getYearPolicyPara("15", syscal.getPyym())));
/*     */ 
/*     */       
/* 169 */       benefitConfirmDTO.setElc001(Double.valueOf(Arith.round(Arith.sub(benefitConfirmDTO.getEic009().doubleValue(), benefitConfirmDTO.getElc002().doubleValue()), 1)));
/*     */       
/* 171 */       int month = DateUtil.monthsBetween(benefitConfirmDTO.getEae007().intValue(), syscal.getPjym().intValue()) + 1;
/* 172 */       if (month < 0) {
/* 173 */         month = 0;
/*     */       }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 180 */       benefitConfirmDTO.setEac063(Double.valueOf(Arith.round(Arith.mul(benefitConfirmDTO.getEic009().doubleValue(), month), 2)));
/*     */     }
/* 182 */     catch (Exception e) {
/* 183 */       if (e instanceof AppException) {
/* 184 */         throw (AppException)e;
/*     */       }
/* 186 */       throw new AppException("璁＄畻寰呴亣澶辫触", e);
/*     */     } finally {
/*     */       
/* 189 */       if (trans != null) trans.rollback();
/*     */     
/*     */     } 
/* 192 */     return benefitConfirmDTO;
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
/*     */   public void calculatePsAccount(Long aac001, Long aaz159, Long eac038) throws AppException {
/* 208 */     Connection conn = HBUtil.getHBSession().connection();
/*     */     
/*     */     try {
/* 211 */       CallableStatement proc = conn.prepareCall("{ call SBP_NTBAccount.P_CalculatePsAccountPri(?,?,?,?) }");
/* 212 */       proc.setLong(1, aac001.longValue());
/* 213 */       proc.setLong(2, aaz159.longValue());
/* 214 */       proc.setLong(3, eac038.longValue());
/* 215 */       proc.setString(4, "4");
/* 216 */       proc.execute();
/* 217 */     } catch (Exception e) {
/* 218 */       if (e instanceof AppException) {
/* 219 */         throw (AppException)e;
/*     */       }
/* 221 */       throw new AppException("涓汉甯愭埛缁撴伅澶辫触", e);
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
/*     */   public Object save() throws AppException {
/* 235 */     HBSession sess = HBUtil.getHBSession();
/* 236 */     Ic09 ic09 = new Ic09();
/* 237 */     BeanUtil.propertyCopy(this.benefitConfirmSaveDTO, ic09);
/* 238 */     sess.save(ic09);
/*     */     
/* 240 */     Ac72 ac72 = new Ac72();
/* 241 */     BeanUtil.propertyCopy(this.benefitConfirmSaveDTO, ac72);
/* 242 */     sess.save(ac72);
/*     */     
/* 244 */     for (int i = 0; i < this.items.size(); i++) {
/* 245 */       BenefitConfirmItemDTO dto = this.items.get(i);
/*     */       
/* 247 */       Ac73Id id = new Ac73Id();
/* 248 */       id.setAaz308(dto.getAaz308());
/* 249 */       id.setAaa036(dto.getAaa036());
/* 250 */       Ac73 ac73 = new Ac73();
/* 251 */       ac73.setId(id);
/* 252 */       if (dto.getAae019().doubleValue() != 0.0D) {
/* 253 */         ac73.setAae019(dto.getAae019());
/* 254 */         sess.save(ac73);
/*     */       } 
/*     */     } 
/*     */     
/* 258 */     sess.flush();
/*     */ 
/*     */     
/* 261 */     Long eac038 = Long.valueOf(DateUtil.getYM(this.benefitConfirmSaveDTO.getAic162()).longValue());
/*     */ 
/*     */     
/* 264 */     calculatePsAccount(this.benefitConfirmSaveDTO.getAac001(), this.benefitConfirmSaveDTO.getAaz159(), eac038);
/*     */     
/* 266 */     return null;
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
/* 280 */     HBSession sess = HBUtil.getHBSession();
/* 281 */     Ic09 ic09 = (Ic09)sess.load(Ic09.class, aaz308);
/* 282 */     Ac72 ac72 = (Ac72)sess.load(Ac72.class, aaz308);
/* 283 */     this.benefitConfirmSaveDTO = new BenefitConfirmSaveDTO();
/* 284 */     BeanUtil.propertyCopy(ic09, this.benefitConfirmSaveDTO);
/* 285 */     BeanUtil.propertyCopy(ac72, this.benefitConfirmSaveDTO);
/*     */     
/* 287 */     String hql = "from Ac73 ac where ac.id.aaz308=:aaz308";
/* 288 */     Query query = sess.createQuery(hql);
/* 289 */     query.setLong("aaz308", aaz308.longValue());
/* 290 */     List<Ac73> list = query.list();
/* 291 */     this.items = new ArrayList<BenefitConfirmItemDTO>();
/* 292 */     for (Ac73 a : list) {
/* 293 */       BenefitConfirmItemDTO dto = new BenefitConfirmItemDTO();
/* 294 */       dto.setAaz308(a.getId().getAaz308());
/* 295 */       dto.setAaa036(a.getId().getAaa036());
/* 296 */       dto.setAae019(a.getAae019());
/* 297 */       this.items.add(dto);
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
/*     */   public void audit() throws AppException {
/* 311 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 313 */     String hql = "from Ac60 ac where ac.id.aac001=:aac001 and ac.id.eae003='12'";
/* 314 */     Query query = sess.createQuery(hql);
/* 315 */     query.setLong("aac001", this.benefitConfirmSaveDTO.getAac001().longValue());
/* 316 */     Ac60 ac60 = (Ac60)query.uniqueResult();
/* 317 */     if (ac60 == null) {
/* 318 */       ac60 = new Ac60();
/* 319 */       BeanUtil.propertyCopy(this.benefitConfirmSaveDTO, ac60);
/* 320 */       Ac60Id id = new Ac60Id();
/* 321 */       id.setAac001(this.benefitConfirmSaveDTO.getAac001());
/* 322 */       id.setEae003("12");
/* 323 */       ac60.setId(id);
/* 324 */       ac60.setAaz001(this.benefitConfirmSaveDTO.getAae199());
/* 325 */       ac60.setAae116("0");
/*     */       
/* 327 */       sess.save(ac60);
/*     */     } else {
/* 329 */       BeanUtil.propertyCopy(this.benefitConfirmSaveDTO, ac60);
/* 330 */       Ac60Id id = new Ac60Id();
/* 331 */       id.setAac001(this.benefitConfirmSaveDTO.getAac001());
/* 332 */       id.setEae003("12");
/* 333 */       ac60.setId(id);
/* 334 */       ac60.setAaz001(this.benefitConfirmSaveDTO.getAae199());
/* 335 */       ac60.setAae116("0");
/*     */       
/* 337 */       sess.update(ac60);
/*     */     } 
/*     */     
/* 340 */     hql = "from Ic10 a where a.id.aac001=:aac001 and a.id.aae140='12'";
/* 341 */     query = sess.createQuery(hql);
/* 342 */     query.setLong("aac001", this.benefitConfirmSaveDTO.getAac001().longValue());
/* 343 */     Ic10 ic10 = (Ic10)query.uniqueResult();
/* 344 */     if (ic10 == null) {
/* 345 */       ic10 = new Ic10();
/* 346 */       BeanUtil.propertyCopy(this.benefitConfirmSaveDTO, ic10);
/* 347 */       Ic10Id ic10id = new Ic10Id();
/* 348 */       ic10id.setAac001(this.benefitConfirmSaveDTO.getAac001());
/* 349 */       ic10id.setAae140(this.benefitConfirmSaveDTO.getAae140());
/* 350 */       ic10.setId(ic10id);
/* 351 */       ic10.setEkc008(new Double(0.0D));
/* 352 */       sess.save(ic10);
/*     */     } else {
/* 354 */       BeanUtil.propertyCopy(this.benefitConfirmSaveDTO, ic10);
/* 355 */       Ic10Id ic10id = new Ic10Id();
/* 356 */       ic10id.setAac001(this.benefitConfirmSaveDTO.getAac001());
/* 357 */       ic10id.setAae140(this.benefitConfirmSaveDTO.getAae140());
/* 358 */       ic10.setId(ic10id);
/* 359 */       ic10.setEkc008(new Double(0.0D));
/* 360 */       sess.update(ic10);
/*     */     } 
/*     */ 
/*     */     
/* 364 */     hql = "from Ac61 ac where ac.aac001=:aac001 and ac.aaa036 in (select a.aaa036 from Aa17 a where a.eae003='12')";
/* 365 */     query = sess.createQuery(hql);
/* 366 */     query.setLong("aac001", this.benefitConfirmSaveDTO.getAac001().longValue());
/* 367 */     List<Ac61> list = query.list();
/* 368 */     if (list != null && !list.isEmpty()) {
/* 369 */       for (Ac61 a : list) {
/* 370 */         sess.delete(a);
/*     */       }
/*     */     }
/* 373 */     sess.flush();
/*     */     
/* 375 */     for (BenefitConfirmItemDTO dto : this.items) {
/* 376 */       Ac61 ac61 = new Ac61();
/* 377 */       ac61.setAaz179(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ179"))));
/* 378 */       ac61.setAac001(this.benefitConfirmSaveDTO.getAac001());
/* 379 */       ac61.setAaa036(dto.getAaa036());
/* 380 */       ac61.setAae019(dto.getAae019());
/*     */       
/* 382 */       sess.save(ac61);
/*     */     } 
/*     */ 
/*     */     
/* 386 */     ArchivesCommonBS.setTreatmentIsRetire(this.benefitConfirmSaveDTO.getAaz159());
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\suburbiamgmt\bs\BenefitConfirmBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
