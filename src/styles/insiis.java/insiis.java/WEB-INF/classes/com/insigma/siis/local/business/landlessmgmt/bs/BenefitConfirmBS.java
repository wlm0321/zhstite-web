/*     */ package WEB.com.insigma.siis.local.business.landlessmgmt.bs;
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
/*     */ import com.insigma.siis.local.business.landlessmgmt.bs.BenefitConfirmDTO;
/*     */ import com.insigma.siis.local.business.landlessmgmt.bs.BenefitConfirmSaveDTO;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ic09;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ic10;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ic10Id;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.Connection;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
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
/*  45 */     return this.benefitConfirmSaveDTO;
/*     */   }
/*     */   
/*     */   public void setBenefitConfirmSaveDTO(BenefitConfirmSaveDTO benefitConfirmSaveDTO) {
/*  49 */     this.benefitConfirmSaveDTO = benefitConfirmSaveDTO;
/*     */   }
/*     */   
/*     */   public List<BenefitConfirmItemDTO> getItems() {
/*  53 */     return this.items;
/*     */   }
/*     */   
/*     */   public void setItems(List<BenefitConfirmItemDTO> items) {
/*  57 */     this.items = items;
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
/*  70 */     HBSession session = HBUtil.getHBSession();
/*  71 */     String hql = "from Ic09 a where a.aac001=:aac001 and a.aae140='13'";
/*  72 */     Query query = session.createQuery(hql);
/*  73 */     query.setLong("aac001", aac001.longValue());
/*  74 */     List<Ic09> list = query.list();
/*     */     
/*  76 */     if (list.size() > 0) {
/*  77 */       throw new AppException("璇ヤ汉鍛樺姙鐞嗚繃鍦熶繚閫€浼戝緟閬囨牳瀹?浣嗘湭瀹℃牳锛?);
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
/*  91 */     HBSession session = HBUtil.getHBSession();
/*  92 */     String hql = "from Ic10 a where a.id.aac001=:aac001 and (a.id.aae140='10' or a.id.aae140='11') and (a.aic161 like '1_' or a.aic161 like '2_' or a.aic161 like '3_')";
/*  93 */     Query query = session.createQuery(hql);
/*  94 */     query.setLong("aac001", aac001.longValue());
/*  95 */     List<Ic10> list = query.list();
/*     */     
/*  97 */     if (list.size() > 0) {
/*  98 */       throw new AppException("璇ヤ汉鍛樼殑鍏昏€佸凡閫€浼?鍦熶繚涓嶈兘鍐嶉€€浼戯紒");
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
/* 112 */     HBSession sess = HBUtil.getHBSession();
/* 113 */     HBTransaction trans = null;
/*     */ 
/*     */     
/*     */     try {
/* 117 */       trans = sess.beginTransaction();
/*     */       
/* 119 */       PersonnelInsuranceDTO personelDto = (new PersonnelInsuranceBS())
/* 120 */         .getPersonnelInsuranceOne(benefitConfirmDTO.getAac001().longValue(), "10");
/*     */ 
/*     */       
/* 123 */       Long eac038 = Long.valueOf(DateUtil.getYM(benefitConfirmDTO.getAic162()).longValue());
/*     */ 
/*     */       
/* 126 */       calculatePsAccount(benefitConfirmDTO.getAac001(), personelDto.getAaz159(), eac038);
/*     */ 
/*     */       
/* 129 */       List<StatAccountMaintainDTO> list = ArchivesCommonBS.getIncumbencyPersonnelAccount(personelDto.getAaz159());
/* 130 */       if (list == null || list.isEmpty()) {
/* 131 */         throw new AppException("娌℃湁璇ヤ汉鍛樼殑鍦熶繚鍏昏€佸湪鑱岃处鎴蜂俊鎭紒");
/*     */       }
/*     */ 
/*     */       
/* 135 */       StatAccountMaintainDTO statAccountMaintainDTO = list.get(0);
/*     */       
/* 137 */       double aic165 = Arith.add(statAccountMaintainDTO.getEac028().doubleValue(), statAccountMaintainDTO.getEac030().doubleValue());
/* 138 */       aic165 = Arith.add(aic165, statAccountMaintainDTO.getEac027().doubleValue());
/* 139 */       aic165 = Arith.add(aic165, statAccountMaintainDTO.getEac029().doubleValue());
/*     */ 
/*     */       
/* 142 */       benefitConfirmDTO.setAic165(Double.valueOf(Arith.round(aic165, 2)));
/*     */ 
/*     */       
/* 145 */       Double elc002 = Double.valueOf(Arith.div(benefitConfirmDTO.getAic165().doubleValue(), 120.0D));
/* 146 */       String elc002s = Integer.toString((int)(elc002.doubleValue() * 100.0D));
/* 147 */       int num = Integer.parseInt(elc002s.substring(elc002s.length() - 1));
/* 148 */       if (num > 0) {
/* 149 */         if (num > 4) {
/* 150 */           elc002 = Double.valueOf(Arith.round(elc002.doubleValue(), 1));
/*     */         } else {
/* 152 */           elc002 = Double.valueOf(Arith.round(Arith.add(elc002.doubleValue(), 0.05D), 1));
/*     */         } 
/*     */       }
/* 155 */       benefitConfirmDTO.setElc002(Double.valueOf(Arith.round(elc002.doubleValue(), 1)));
/*     */ 
/*     */       
/* 158 */       SysCal syscal = new SysCal();
/*     */ 
/*     */       
/* 161 */       YearPolicyParaBS yearPolicyParaBS = new YearPolicyParaBS();
/*     */ 
/*     */       
/* 164 */       benefitConfirmDTO.setEic009(Double.valueOf(yearPolicyParaBS.getYearPolicyPara("14", syscal.getPyym())));
/*     */ 
/*     */       
/* 167 */       benefitConfirmDTO.setElc001(Double.valueOf(Arith.round(Arith.sub(benefitConfirmDTO.getEic009().doubleValue(), benefitConfirmDTO.getElc002().doubleValue()), 1)));
/*     */       
/* 169 */       int month = DateUtil.monthsBetween(benefitConfirmDTO.getEae007().intValue(), syscal.getPjym().intValue()) + 1;
/* 170 */       if (month < 0) {
/* 171 */         month = 0;
/*     */       }
/*     */ 
/*     */       
/* 175 */       benefitConfirmDTO.setEac062(new Long(month));
/*     */ 
/*     */       
/* 178 */       benefitConfirmDTO.setEac063(Double.valueOf(Arith.round(Arith.mul(benefitConfirmDTO.getEic009().doubleValue(), month), 2)));
/*     */     }
/* 180 */     catch (Exception e) {
/* 181 */       if (e instanceof AppException) {
/* 182 */         throw (AppException)e;
/*     */       }
/* 184 */       throw new AppException("璁＄畻寰呴亣澶辫触", e);
/*     */     } finally {
/*     */       
/* 187 */       if (trans != null) trans.rollback();
/*     */     
/*     */     } 
/* 190 */     return benefitConfirmDTO;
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
/*     */   public void calculatePsAccount(Long aac001, Long aaz159, Long eac038) throws AppException {
/* 205 */     Connection conn = HBUtil.getHBSession().connection();
/*     */     
/*     */     try {
/* 208 */       CallableStatement proc = conn.prepareCall("{ call SBP_NTBAccount.P_CalculatePsAccountPri(?,?,?,?) }");
/* 209 */       proc.setLong(1, aac001.longValue());
/* 210 */       proc.setLong(2, aaz159.longValue());
/* 211 */       proc.setLong(3, eac038.longValue());
/* 212 */       proc.setString(4, "4");
/* 213 */       proc.execute();
/* 214 */     } catch (Exception e) {
/* 215 */       if (e instanceof AppException) {
/* 216 */         throw (AppException)e;
/*     */       }
/* 218 */       throw new AppException("涓汉甯愭埛缁撴伅澶辫触", e);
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
/*     */   public Object save() throws AppException {
/* 233 */     HBSession sess = HBUtil.getHBSession();
/* 234 */     Ic09 ic09 = new Ic09();
/* 235 */     BeanUtil.propertyCopy(this.benefitConfirmSaveDTO, ic09);
/* 236 */     sess.save(ic09);
/*     */     
/* 238 */     Ac72 ac72 = new Ac72();
/* 239 */     BeanUtil.propertyCopy(this.benefitConfirmSaveDTO, ac72);
/* 240 */     sess.save(ac72);
/*     */ 
/*     */ 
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
/*     */   
/*     */   public void audit() throws AppException {
/* 312 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 314 */     String hql = "from Ac60 ac where ac.id.aac001=:aac001 and ac.id.eae003='13'";
/* 315 */     Query query = sess.createQuery(hql);
/* 316 */     query.setLong("aac001", this.benefitConfirmSaveDTO.getAac001().longValue());
/* 317 */     Ac60 ac60 = (Ac60)query.uniqueResult();
/* 318 */     if (ac60 == null) {
/* 319 */       ac60 = new Ac60();
/* 320 */       BeanUtil.propertyCopy(this.benefitConfirmSaveDTO, ac60);
/* 321 */       Ac60Id id = new Ac60Id();
/* 322 */       id.setAac001(this.benefitConfirmSaveDTO.getAac001());
/* 323 */       id.setEae003("13");
/* 324 */       ac60.setId(id);
/* 325 */       ac60.setAaz001(this.benefitConfirmSaveDTO.getAae199());
/* 326 */       ac60.setAae116("0");
/*     */       
/* 328 */       sess.save(ac60);
/*     */     } else {
/* 330 */       BeanUtil.propertyCopy(this.benefitConfirmSaveDTO, ac60);
/* 331 */       Ac60Id id = new Ac60Id();
/* 332 */       id.setAac001(this.benefitConfirmSaveDTO.getAac001());
/* 333 */       id.setEae003("13");
/* 334 */       ac60.setId(id);
/* 335 */       ac60.setAaz001(this.benefitConfirmSaveDTO.getAae199());
/* 336 */       ac60.setAae116("0");
/*     */       
/* 338 */       sess.update(ac60);
/*     */     } 
/*     */     
/* 341 */     hql = "from Ic10 a where a.id.aac001=:aac001 and a.id.aae140='13'";
/* 342 */     query = sess.createQuery(hql);
/* 343 */     query.setLong("aac001", this.benefitConfirmSaveDTO.getAac001().longValue());
/* 344 */     Ic10 ic10 = (Ic10)query.uniqueResult();
/* 345 */     if (ic10 == null) {
/* 346 */       ic10 = new Ic10();
/* 347 */       BeanUtil.propertyCopy(this.benefitConfirmSaveDTO, ic10);
/* 348 */       Ic10Id ic10id = new Ic10Id();
/* 349 */       ic10id.setAac001(this.benefitConfirmSaveDTO.getAac001());
/* 350 */       ic10id.setAae140(this.benefitConfirmSaveDTO.getAae140());
/* 351 */       ic10.setId(ic10id);
/* 352 */       ic10.setEkc008(new Double(0.0D));
/* 353 */       sess.save(ic10);
/*     */     } else {
/* 355 */       BeanUtil.propertyCopy(this.benefitConfirmSaveDTO, ic10);
/* 356 */       Ic10Id ic10id = new Ic10Id();
/* 357 */       ic10id.setAac001(this.benefitConfirmSaveDTO.getAac001());
/* 358 */       ic10id.setAae140(this.benefitConfirmSaveDTO.getAae140());
/* 359 */       ic10.setId(ic10id);
/* 360 */       ic10.setEkc008(new Double(0.0D));
/* 361 */       sess.update(ic10);
/*     */     } 
/*     */ 
/*     */     
/* 365 */     hql = "from Ac61 ac where ac.aac001=:aac001 and ac.aaa036 in (select a.aaa036 from Aa17 a where a.eae003='13')";
/* 366 */     query = sess.createQuery(hql);
/* 367 */     query.setLong("aac001", this.benefitConfirmSaveDTO.getAac001().longValue());
/* 368 */     List<Ac61> list = query.list();
/* 369 */     if (list != null && !list.isEmpty()) {
/* 370 */       for (Ac61 a : list) {
/* 371 */         sess.delete(a);
/*     */       }
/*     */     }
/* 374 */     sess.flush();
/*     */     
/* 376 */     for (BenefitConfirmItemDTO dto : this.items) {
/* 377 */       Ac61 ac61 = new Ac61();
/* 378 */       ac61.setAaz179(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ179"))));
/* 379 */       ac61.setAac001(this.benefitConfirmSaveDTO.getAac001());
/* 380 */       ac61.setAaa036(dto.getAaa036());
/* 381 */       ac61.setAae019(dto.getAae019());
/* 382 */       ac61.setAae041(this.benefitConfirmSaveDTO.getEae007());
/* 383 */       sess.save(ac61);
/*     */     } 
/*     */ 
/*     */     
/* 387 */     ArchivesCommonBS.setTreatmentIsRetire(this.benefitConfirmSaveDTO.getAaz159());
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\landlessmgmt\bs\BenefitConfirmBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
