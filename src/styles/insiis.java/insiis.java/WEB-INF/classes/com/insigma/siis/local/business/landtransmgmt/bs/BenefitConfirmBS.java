/*     */ package WEB.com.insigma.siis.local.business.landtransmgmt.bs;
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
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.ArchivesCommonBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitConfirmItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60Id;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac61;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac72;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac73;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac73Id;
/*     */ import com.insigma.siis.local.business.common.bs.YearPolicyParaBS;
/*     */ import com.insigma.siis.local.business.landtransmgmt.bs.BenefitConfirmDTO;
/*     */ import com.insigma.siis.local.business.landtransmgmt.bs.BenefitConfirmSaveDTO;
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
/*  49 */     return this.benefitConfirmSaveDTO;
/*     */   }
/*     */   
/*     */   public void setBenefitConfirmSaveDTO(BenefitConfirmSaveDTO benefitConfirmSaveDTO) {
/*  53 */     this.benefitConfirmSaveDTO = benefitConfirmSaveDTO;
/*     */   }
/*     */   
/*     */   public List<BenefitConfirmItemDTO> getItems() {
/*  57 */     return this.items;
/*     */   }
/*     */   
/*     */   public void setItems(List<BenefitConfirmItemDTO> items) {
/*  61 */     this.items = items;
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
/*  74 */     HBSession session = HBUtil.getHBSession();
/*  75 */     String hql = "from Ic09 a where a.aac001=:aac001 and a.aae140='15'";
/*  76 */     Query query = session.createQuery(hql);
/*  77 */     query.setLong("aac001", aac001.longValue());
/*  78 */     List<Ic09> list = query.list();
/*     */     
/*  80 */     if (list.size() > 0) {
/*  81 */       throw new AppException("璇ヤ汉鍛樺姙鐞嗚繃鍦熷湴娴佽浆閫€浼戝緟閬囨牳瀹?浣嗘湭瀹℃牳锛?);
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
/*     */   public void checkCanRetire(Long aac001) throws AppException {
/*  95 */     HBSession session = HBUtil.getHBSession();
/*  96 */     String hql = "from Ac02 a where a.aac001=:aac001 and a.aae140 in ('10','11','12','13') and a.aac008='1' and a.eac070<>'3'";
/*  97 */     Query query = session.createQuery(hql);
/*  98 */     query.setLong("aac001", aac001.longValue());
/*  99 */     List<Ac02> list = query.list();
/* 100 */     if (list.size() > 0) {
/* 101 */       throw new AppException("璇ヤ汉鍛樹笉鑳藉姙鐞嗗湡鍦版祦杞€€浼戯紒\n鍘熷洜锛氳浜哄憳宸插弬鍔犱紒涓氬吇鑰侊紝鏈哄叧鍏昏€侊紝鍩庝埂灞呮皯鍏昏€佹垨琚緛鍦板吇鑰佷繚闄╋紒");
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
/*     */   public BenefitConfirmDTO calculateBenefit(BenefitConfirmDTO benefitConfirmDTO) throws AppException {
/* 117 */     HBSession sess = HBUtil.getHBSession();
/* 118 */     HBTransaction trans = null;
/*     */ 
/*     */     
/*     */     try {
/* 122 */       trans = sess.beginTransaction();
/*     */       
/* 124 */       PersonnelInsuranceDTO personelDto = (new PersonnelInsuranceBS())
/* 125 */         .getPersonnelInsuranceOne(benefitConfirmDTO.getAac001().longValue(), "15");
/*     */ 
/*     */       
/* 128 */       Long eac038 = Long.valueOf(DateUtil.getYM(benefitConfirmDTO.getAic162()).longValue());
/*     */ 
/*     */       
/* 131 */       calculatePsAccount(benefitConfirmDTO.getAac001(), personelDto.getAaz159(), eac038);
/*     */ 
/*     */       
/* 134 */       List<StatAccountMaintainDTO> list = ArchivesCommonBS.getIncumbencyPersonnelAccount(personelDto.getAaz159());
/* 135 */       if (list == null || list.isEmpty()) {
/* 136 */         throw new AppException("娌℃湁璇ヤ汉鍛樼殑鍦熷湴娴佽浆鍏昏€佸湪鑱岃处鎴蜂俊鎭紒");
/*     */       }
/*     */ 
/*     */       
/* 140 */       StatAccountMaintainDTO statAccountMaintainDTO = list.get(0);
/*     */       
/* 142 */       double aic165 = Arith.add(statAccountMaintainDTO.getEac028().doubleValue(), statAccountMaintainDTO.getEac030().doubleValue());
/* 143 */       aic165 = Arith.add(aic165, statAccountMaintainDTO.getEac027().doubleValue());
/* 144 */       aic165 = Arith.add(aic165, statAccountMaintainDTO.getEac029().doubleValue());
/*     */ 
/*     */       
/* 147 */       benefitConfirmDTO.setAic165(Double.valueOf(Arith.round(aic165, 2)));
/*     */ 
/*     */       
/* 150 */       Double elc002 = Double.valueOf(Arith.div(benefitConfirmDTO.getAic165().doubleValue(), 120.0D));
/* 151 */       String elc002s = Integer.toString((int)(elc002.doubleValue() * 100.0D));
/* 152 */       int num = Integer.parseInt(elc002s.substring(elc002s.length() - 1));
/* 153 */       if (num > 0) {
/* 154 */         if (num > 4) {
/* 155 */           elc002 = Double.valueOf(Arith.round(elc002.doubleValue(), 1));
/*     */         } else {
/* 157 */           elc002 = Double.valueOf(Arith.round(Arith.add(elc002.doubleValue(), 0.05D), 1));
/*     */         } 
/*     */       }
/* 160 */       benefitConfirmDTO.setElc002(Double.valueOf(Arith.round(elc002.doubleValue(), 1)));
/*     */ 
/*     */       
/* 163 */       SysCal syscal = new SysCal();
/*     */ 
/*     */       
/* 166 */       YearPolicyParaBS yearPolicyParaBS = new YearPolicyParaBS();
/*     */ 
/*     */       
/* 169 */       benefitConfirmDTO.setEic009(Double.valueOf(yearPolicyParaBS.getYearPolicyPara("16", syscal.getPyym())));
/*     */ 
/*     */       
/* 172 */       benefitConfirmDTO.setElc001(Double.valueOf(Arith.round(Arith.sub(benefitConfirmDTO.getEic009().doubleValue(), benefitConfirmDTO.getElc002().doubleValue()), 1)));
/*     */       
/* 174 */       int month = DateUtil.monthsBetween(benefitConfirmDTO.getEae007().intValue(), syscal.getPjym().intValue()) + 1;
/* 175 */       if (month < 0) {
/* 176 */         month = 0;
/*     */       }
/*     */ 
/*     */       
/* 180 */       benefitConfirmDTO.setEac062(new Long(month));
/*     */ 
/*     */       
/* 183 */       benefitConfirmDTO.setEac063(Double.valueOf(Arith.round(Arith.mul(benefitConfirmDTO.getEic009().doubleValue(), month), 2)));
/*     */     }
/* 185 */     catch (Exception e) {
/* 186 */       if (e instanceof AppException) {
/* 187 */         throw (AppException)e;
/*     */       }
/* 189 */       throw new AppException("璁＄畻寰呴亣澶辫触", e);
/*     */     } finally {
/*     */       
/* 192 */       if (trans != null) trans.rollback();
/*     */     
/*     */     } 
/* 195 */     return benefitConfirmDTO;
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
/* 210 */     Connection conn = HBUtil.getHBSession().connection();
/*     */     
/*     */     try {
/* 213 */       CallableStatement proc = conn.prepareCall("{ call SBP_NTBAccount.P_CalculatePsAccountPri(?,?,?,?) }");
/* 214 */       proc.setLong(1, aac001.longValue());
/* 215 */       proc.setLong(2, aaz159.longValue());
/* 216 */       proc.setLong(3, eac038.longValue());
/* 217 */       proc.setString(4, "4");
/* 218 */       proc.execute();
/* 219 */     } catch (Exception e) {
/* 220 */       if (e instanceof AppException) {
/* 221 */         throw (AppException)e;
/*     */       }
/* 223 */       throw new AppException("涓汉甯愭埛缁撴伅澶辫触", e);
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
/* 238 */     HBSession sess = HBUtil.getHBSession();
/* 239 */     Ic09 ic09 = new Ic09();
/* 240 */     BeanUtil.propertyCopy(this.benefitConfirmSaveDTO, ic09);
/* 241 */     sess.save(ic09);
/*     */     
/* 243 */     Ac72 ac72 = new Ac72();
/* 244 */     BeanUtil.propertyCopy(this.benefitConfirmSaveDTO, ac72);
/* 245 */     sess.save(ac72);
/*     */     
/* 247 */     for (int i = 0; i < this.items.size(); i++) {
/* 248 */       BenefitConfirmItemDTO dto = this.items.get(i);
/*     */       
/* 250 */       Ac73Id id = new Ac73Id();
/* 251 */       id.setAaz308(dto.getAaz308());
/* 252 */       id.setAaa036(dto.getAaa036());
/* 253 */       Ac73 ac73 = new Ac73();
/* 254 */       ac73.setId(id);
/* 255 */       if (dto.getAae019().doubleValue() != 0.0D) {
/* 256 */         ac73.setAae019(dto.getAae019());
/* 257 */         sess.save(ac73);
/*     */       } 
/*     */     } 
/*     */     
/* 261 */     sess.flush();
/*     */ 
/*     */     
/* 264 */     Long eac038 = Long.valueOf(DateUtil.getYM(this.benefitConfirmSaveDTO.getAic162()).longValue());
/*     */ 
/*     */     
/* 267 */     calculatePsAccount(this.benefitConfirmSaveDTO.getAac001(), this.benefitConfirmSaveDTO.getAaz159(), eac038);
/*     */     
/* 269 */     return null;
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
/* 283 */     HBSession sess = HBUtil.getHBSession();
/* 284 */     Ic09 ic09 = (Ic09)sess.load(Ic09.class, aaz308);
/* 285 */     Ac72 ac72 = (Ac72)sess.load(Ac72.class, aaz308);
/* 286 */     this.benefitConfirmSaveDTO = new BenefitConfirmSaveDTO();
/* 287 */     BeanUtil.propertyCopy(ic09, this.benefitConfirmSaveDTO);
/* 288 */     BeanUtil.propertyCopy(ac72, this.benefitConfirmSaveDTO);
/*     */     
/* 290 */     String hql = "from Ac73 ac where ac.id.aaz308=:aaz308";
/* 291 */     Query query = sess.createQuery(hql);
/* 292 */     query.setLong("aaz308", aaz308.longValue());
/* 293 */     List<Ac73> list = query.list();
/* 294 */     this.items = new ArrayList<BenefitConfirmItemDTO>();
/* 295 */     for (Ac73 a : list) {
/* 296 */       BenefitConfirmItemDTO dto = new BenefitConfirmItemDTO();
/* 297 */       dto.setAaz308(a.getId().getAaz308());
/* 298 */       dto.setAaa036(a.getId().getAaa036());
/* 299 */       dto.setAae019(a.getAae019());
/* 300 */       this.items.add(dto);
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
/* 315 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 317 */     String hql = "from Ac60 ac where ac.id.aac001=:aac001 and ac.id.eae003='15'";
/* 318 */     Query query = sess.createQuery(hql);
/* 319 */     query.setLong("aac001", this.benefitConfirmSaveDTO.getAac001().longValue());
/* 320 */     Ac60 ac60 = (Ac60)query.uniqueResult();
/* 321 */     if (ac60 == null) {
/* 322 */       ac60 = new Ac60();
/* 323 */       BeanUtil.propertyCopy(this.benefitConfirmSaveDTO, ac60);
/* 324 */       Ac60Id id = new Ac60Id();
/* 325 */       id.setAac001(this.benefitConfirmSaveDTO.getAac001());
/* 326 */       id.setEae003("15");
/* 327 */       ac60.setId(id);
/* 328 */       ac60.setAaz001(this.benefitConfirmSaveDTO.getAae199());
/* 329 */       ac60.setAae116("0");
/*     */       
/* 331 */       sess.save(ac60);
/*     */     } else {
/* 333 */       BeanUtil.propertyCopy(this.benefitConfirmSaveDTO, ac60);
/* 334 */       Ac60Id id = new Ac60Id();
/* 335 */       id.setAac001(this.benefitConfirmSaveDTO.getAac001());
/* 336 */       id.setEae003("15");
/* 337 */       ac60.setId(id);
/* 338 */       ac60.setAaz001(this.benefitConfirmSaveDTO.getAae199());
/* 339 */       ac60.setAae116("0");
/*     */       
/* 341 */       sess.update(ac60);
/*     */     } 
/*     */     
/* 344 */     hql = "from Ic10 a where a.id.aac001=:aac001 and a.id.aae140='15'";
/* 345 */     query = sess.createQuery(hql);
/* 346 */     query.setLong("aac001", this.benefitConfirmSaveDTO.getAac001().longValue());
/* 347 */     Ic10 ic10 = (Ic10)query.uniqueResult();
/* 348 */     if (ic10 == null) {
/* 349 */       ic10 = new Ic10();
/* 350 */       BeanUtil.propertyCopy(this.benefitConfirmSaveDTO, ic10);
/* 351 */       Ic10Id ic10id = new Ic10Id();
/* 352 */       ic10id.setAac001(this.benefitConfirmSaveDTO.getAac001());
/* 353 */       ic10id.setAae140(this.benefitConfirmSaveDTO.getAae140());
/* 354 */       ic10.setId(ic10id);
/* 355 */       ic10.setEkc008(new Double(0.0D));
/* 356 */       sess.save(ic10);
/*     */     } else {
/* 358 */       BeanUtil.propertyCopy(this.benefitConfirmSaveDTO, ic10);
/* 359 */       Ic10Id ic10id = new Ic10Id();
/* 360 */       ic10id.setAac001(this.benefitConfirmSaveDTO.getAac001());
/* 361 */       ic10id.setAae140(this.benefitConfirmSaveDTO.getAae140());
/* 362 */       ic10.setId(ic10id);
/* 363 */       ic10.setEkc008(new Double(0.0D));
/* 364 */       sess.update(ic10);
/*     */     } 
/*     */ 
/*     */     
/* 368 */     hql = "from Ac61 ac where ac.aac001=:aac001 and ac.aaa036 in (select a.aaa036 from Aa17 a where a.eae003='15')";
/* 369 */     query = sess.createQuery(hql);
/* 370 */     query.setLong("aac001", this.benefitConfirmSaveDTO.getAac001().longValue());
/* 371 */     List<Ac61> list = query.list();
/* 372 */     if (list != null && !list.isEmpty()) {
/* 373 */       for (Ac61 a : list) {
/* 374 */         sess.delete(a);
/*     */       }
/*     */     }
/* 377 */     sess.flush();
/*     */     
/* 379 */     for (BenefitConfirmItemDTO dto : this.items) {
/* 380 */       Ac61 ac61 = new Ac61();
/* 381 */       ac61.setAaz179(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ179"))));
/* 382 */       ac61.setAac001(this.benefitConfirmSaveDTO.getAac001());
/* 383 */       ac61.setAaa036(dto.getAaa036());
/* 384 */       ac61.setAae019(dto.getAae019());
/* 385 */       ac61.setAae041(this.benefitConfirmSaveDTO.getEae007());
/* 386 */       sess.save(ac61);
/*     */     } 
/*     */ 
/*     */     
/* 390 */     ArchivesCommonBS.setTreatmentIsRetire(this.benefitConfirmSaveDTO.getAaz159());
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\landtransmgmt\bs\BenefitConfirmBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
