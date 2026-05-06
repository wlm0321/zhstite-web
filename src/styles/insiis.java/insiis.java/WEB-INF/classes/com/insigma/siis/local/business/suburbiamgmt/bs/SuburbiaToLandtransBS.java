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
/*     */ import com.insigma.siis.local.business.accountmanage.entity.Ic02;
/*     */ import com.insigma.siis.local.business.accountmanage.entity.Ic12;
/*     */ import com.insigma.siis.local.business.accountmanage.entity.Ic53;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelInsuranceBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelInsuranceDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitPayBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60Id;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac61;
/*     */ import com.insigma.siis.local.business.common.bs.YearPolicyParaBS;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac43;
/*     */ import com.insigma.siis.local.business.landtransmgmt.entity.Acd9;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ic10;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ic10Id;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.SuburbiaToLandtransDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.SuburbiaToLandtransSaveDTO;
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
/*     */ public class SuburbiaToLandtransBS
/*     */   extends BSSupport
/*     */   implements IEvent
/*     */ {
/*     */   private SuburbiaToLandtransSaveDTO suburbiaToLandtransSaveDTO;
/*     */   
/*     */   public SuburbiaToLandtransSaveDTO getSuburbiaToLandtransSaveDTO() {
/*  50 */     return this.suburbiaToLandtransSaveDTO;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setSuburbiaToLandtransSaveDTO(SuburbiaToLandtransSaveDTO suburbiaToLandtransSaveDTO) {
/*  55 */     this.suburbiaToLandtransSaveDTO = suburbiaToLandtransSaveDTO;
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
/*     */   public SuburbiaToLandtransDTO loadBasicMessage(Long aac001) throws AppException {
/*  70 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/*  72 */     Query query_t = sess.createQuery("from Acd9 a, Aa50 b where a.aaz308=b.aaz308 and b.aae016='0' and a.aac001=:aac001 and a.eac059='6004'");
/*  73 */     query_t.setLong("aac001", aac001.longValue());
/*  74 */     if (!query_t.list().isEmpty()) {
/*  75 */       throw new AppException("璇ヤ汉鍛樺凡鍋氳繃鍩庝埂灞呮皯鍏昏€佽浆鍦熷湴娴佽浆鐢宠,杩樻湭瀹℃牳!");
/*     */     }
/*     */     
/*  78 */     PersonnelInsuranceDTO personelDto = (new PersonnelInsuranceBS())
/*  79 */       .getPersonnelInsuranceOne(aac001.longValue(), "12");
/*     */     
/*  81 */     SuburbiaToLandtransDTO suburbiaToLandtransDTO = new SuburbiaToLandtransDTO();
/*     */     
/*  83 */     suburbiaToLandtransDTO.setAac001(aac001);
/*  84 */     suburbiaToLandtransDTO.setAaz159(personelDto.getAaz159());
/*  85 */     suburbiaToLandtransDTO.setAaz001(personelDto.getAaz001());
/*  86 */     suburbiaToLandtransDTO.setEac070(personelDto.getEac070());
/*     */     
/*  88 */     SysCal sysCal = new SysCal();
/*  89 */     int date = DateUtil.addMonths(sysCal.getPjym().intValue(), 1);
/*  90 */     suburbiaToLandtransDTO.setEac061(Long.valueOf(date));
/*     */     
/*  92 */     if (suburbiaToLandtransDTO.getEac070().equals("2")) {
/*     */       
/*  94 */       String hql = "from Ac60 ac where ac.id.aac001=:aac001 and ac.id.eae003=:eae003";
/*  95 */       Query query = sess.createQuery(hql);
/*  96 */       query.setLong("aac001", aac001.longValue());
/*  97 */       query.setString("eae003", "12");
/*  98 */       List<Ac60> list = query.list();
/*     */       
/* 100 */       if (list.isEmpty()) {
/* 101 */         throw new AppException("璇ヤ汉鍛樻病鏈夊煄涔″眳姘戝吇鑰侀€€浼戝熀纭€妗ｆ!");
/*     */       }
/*     */       
/* 104 */       Ac60 ac60 = list.get(0);
/*     */       
/* 106 */       hql = "from Ic10 ic where ic.id.aac001=:aac001 and ic.id.aae140='12'";
/* 107 */       query = sess.createQuery(hql);
/* 108 */       query.setLong("aac001", aac001.longValue());
/* 109 */       Ic10 ic10 = (Ic10)query.uniqueResult();
/*     */       
/* 111 */       if (ic10 == null) {
/* 112 */         throw new AppException("璇ヤ汉鍛樻病鏈夊煄涔″眳姘戝吇鑰侀€€浼戞。妗?");
/*     */       }
/*     */       
/* 115 */       suburbiaToLandtransDTO.setAic162(DateUtil.formatDate(ic10.getAic162()));
/* 116 */       suburbiaToLandtransDTO.setEae007(ac60.getEae007());
/* 117 */       suburbiaToLandtransDTO.setAic165(ic10.getAic165());
/*     */       
/* 119 */       hql = "from Ac61 ac where ac.aac001=:aac001 and ac.aaa036 in (select a.aaa036 from Aa17 a where a.eae003='12')";
/*     */       
/* 121 */       query = sess.createQuery(hql);
/* 122 */       query.setLong("aac001", aac001.longValue());
/* 123 */       List<Ac61> list_ac61 = query.list();
/*     */       
/* 125 */       List<OnceBenefitItemDTO> grid1 = new ArrayList<OnceBenefitItemDTO>();
/* 126 */       BenefitItemDTO benefitItemDTO = null;
/*     */       
/* 128 */       for (Ac61 ac61 : list_ac61) {
/* 129 */         OnceBenefitItemDTO dto = new OnceBenefitItemDTO();
/* 130 */         BeanUtil.propertyCopy(ac61, dto);
/* 131 */         benefitItemDTO = BenefitPayBS.getFixBenefitItem(dto.getAaa036());
/* 132 */         dto.setAaa037(benefitItemDTO.getAaa037());
/* 133 */         grid1.add(dto);
/*     */       } 
/* 135 */       suburbiaToLandtransDTO.setList(grid1);
/*     */     } 
/*     */     
/* 138 */     return suburbiaToLandtransDTO;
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
/*     */   public SuburbiaToLandtransDTO calculateBenefit(SuburbiaToLandtransDTO suburbiaToLandtransDTO) throws AppException {
/* 153 */     HBSession sess = HBUtil.getHBSession();
/* 154 */     HBTransaction trans = null;
/*     */ 
/*     */ 
/*     */     
/* 158 */     try { trans = sess.beginTransaction();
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
/*     */        }
/*     */     
/* 245 */     catch (Exception e)
/* 246 */     { if (e instanceof AppException) {
/* 247 */         throw (AppException)e;
/*     */       }
/* 249 */       throw new AppException("璁＄畻寰呴亣澶辫触", e); }
/*     */     finally
/*     */     
/* 252 */     { if (trans != null) trans.rollback();  }  if (trans != null) trans.rollback();
/*     */ 
/*     */     
/* 255 */     return suburbiaToLandtransDTO;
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
/*     */   public void calculatePsAccount(Long aac001, Long aaz159, Long eac061) throws AppException {
/* 271 */     Connection conn = HBUtil.getHBSession().connection();
/*     */     
/*     */     try {
/* 274 */       CallableStatement proc = conn.prepareCall("{ call SBP_NTBAccount.P_CalculateRtAccount(?,?,?,?) }");
/* 275 */       proc.setLong(1, aac001.longValue());
/* 276 */       proc.setLong(2, aaz159.longValue());
/* 277 */       proc.setLong(3, eac061.longValue());
/* 278 */       proc.setString(4, "2");
/* 279 */       proc.execute();
/* 280 */     } catch (Exception e) {
/* 281 */       if (e instanceof AppException) {
/* 282 */         throw (AppException)e;
/*     */       }
/* 284 */       throw new AppException("閫€浼戜汉鍛樹釜浜鸿处鎴风粨鎭け璐?, e);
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
/*     */   public void calculatePsAccountPri(Long aac001, Long aaz159, Long eac061) throws AppException {
/* 301 */     Connection conn = HBUtil.getHBSession().connection();
/*     */     
/*     */     try {
/* 304 */       CallableStatement proc = conn.prepareCall("{ call SBP_NTBAccount.P_CalculatePsAccountPri(?,?,?,?) }");
/* 305 */       proc.setLong(1, aac001.longValue());
/* 306 */       proc.setLong(2, aaz159.longValue());
/* 307 */       proc.setLong(3, eac061.longValue());
/* 308 */       proc.setString(4, "2");
/* 309 */       proc.execute();
/* 310 */     } catch (Exception e) {
/* 311 */       if (e instanceof AppException) {
/* 312 */         throw (AppException)e;
/*     */       }
/* 314 */       throw new AppException("涓汉璐︽埛缁撴伅澶辫触", e);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/* 321 */     HBSession sess = HBUtil.getHBSession();
/* 322 */     Acd9 acd9 = new Acd9();
/* 323 */     BeanUtil.propertyCopy(this.suburbiaToLandtransSaveDTO, acd9);
/* 324 */     sess.save(acd9);
/*     */     
/* 326 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/* 332 */     HBSession sess = HBUtil.getHBSession();
/* 333 */     Acd9 acd9 = (Acd9)sess.load(Acd9.class, aaz308);
/* 334 */     this.suburbiaToLandtransSaveDTO = new SuburbiaToLandtransSaveDTO();
/* 335 */     BeanUtil.propertyCopy(acd9, this.suburbiaToLandtransSaveDTO);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {
/* 342 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 344 */     String hql = "from Ac02 a where a.aaz159=:aaz159";
/* 345 */     Query query = sess.createQuery(hql);
/* 346 */     query.setLong("aaz159", this.suburbiaToLandtransSaveDTO.getAaz159().longValue());
/* 347 */     Ac02 ac02 = (Ac02)query.uniqueResult();
/* 348 */     ac02.setAae140("15");
/*     */     
/* 350 */     sess.update(ac02);
/*     */     
/* 352 */     hql = "from Ac20 a where a.aaz159=:aaz159";
/* 353 */     query = sess.createQuery(hql);
/* 354 */     query.setLong("aaz159", this.suburbiaToLandtransSaveDTO.getAaz159().longValue());
/* 355 */     List<Ac20> list_ac20 = query.list();
/* 356 */     for (Ac20 ac20 : list_ac20) {
/* 357 */       ac20.setAae140("15");
/* 358 */       ac20.setAaz001(this.suburbiaToLandtransSaveDTO.getAaz001());
/* 359 */       ac20.setAae030(Long.valueOf(this.suburbiaToLandtransSaveDTO.getEac061().longValue() * 100L + 1L));
/* 360 */       sess.update(ac20);
/*     */     } 
/*     */     
/* 363 */     hql = "from Ac43 a where a.aaz159=:aaz159";
/* 364 */     query = sess.createQuery(hql);
/* 365 */     query.setLong("aaz159", this.suburbiaToLandtransSaveDTO.getAaz159().longValue());
/* 366 */     List<Ac43> list_ac43 = query.list();
/* 367 */     for (Ac43 ac43 : list_ac43) {
/* 368 */       ac43.setAae140("15");
/* 369 */       sess.update(ac43);
/*     */     } 
/*     */     
/* 372 */     hql = "from Ic53 a where a.aaz159=:aaz159";
/* 373 */     query = sess.createQuery(hql);
/* 374 */     query.setLong("aaz159", this.suburbiaToLandtransSaveDTO.getAaz159().longValue());
/* 375 */     List<Ic53> list_ic53 = query.list();
/* 376 */     for (Ic53 ic53 : list_ic53) {
/* 377 */       ic53.setAaa119("15");
/* 378 */       sess.update(ic53);
/*     */     } 
/*     */     
/* 381 */     hql = "from Ic02 a where a.aaz159=:aaz159";
/* 382 */     query = sess.createQuery(hql);
/* 383 */     query.setLong("aaz159", this.suburbiaToLandtransSaveDTO.getAaz159().longValue());
/* 384 */     List<Ic02> list_ic02 = query.list();
/* 385 */     for (Ic02 ic02 : list_ic02) {
/* 386 */       ic02.setAaa119("15");
/* 387 */       sess.update(ic02);
/*     */     } 
/* 389 */     sess.flush();
/*     */     
/* 391 */     if (this.suburbiaToLandtransSaveDTO.getEac070().equals("2")) {
/*     */       
/* 393 */       hql = "from Ac60 ac where ac.id.aac001=:aac001 and ac.id.eae003='12'";
/* 394 */       query = sess.createQuery(hql);
/* 395 */       query.setLong("aac001", this.suburbiaToLandtransSaveDTO.getAac001().longValue());
/* 396 */       Ac60 ac60 = (Ac60)query.uniqueResult();
/* 397 */       if (ac60 == null) {
/* 398 */         throw new AppException("娌℃湁閫€浼戝熀纭€妗ｆ锛?);
/*     */       }
/* 400 */       Ac60 ac60_new = new Ac60();
/* 401 */       BeanUtil.propertyCopy(ac60, ac60_new);
/* 402 */       sess.delete(ac60);
/* 403 */       sess.flush();
/*     */       
/* 405 */       Ac60Id ac60id = new Ac60Id();
/* 406 */       ac60id.setEae003("15");
/* 407 */       ac60id.setAac001(this.suburbiaToLandtransSaveDTO.getAac001());
/* 408 */       ac60_new.setId(ac60id);
/* 409 */       ac60_new.setEae007(this.suburbiaToLandtransSaveDTO.getEac061());
/* 410 */       ac60_new.setAaz001(this.suburbiaToLandtransSaveDTO.getAaz001());
/* 411 */       sess.save(ac60_new);
/*     */ 
/*     */ 
/*     */       
/* 415 */       hql = "from Ic10 a where a.id.aac001=:aac001 and a.id.aae140='12'";
/* 416 */       query = sess.createQuery(hql);
/* 417 */       query.setLong("aac001", this.suburbiaToLandtransSaveDTO.getAac001().longValue());
/* 418 */       Ic10 ic10 = (Ic10)query.uniqueResult();
/* 419 */       if (ic10 == null) {
/* 420 */         throw new AppException("娌℃湁閫€浼戞。妗堬紒");
/*     */       }
/* 422 */       Ic10 ic10_new = new Ic10();
/* 423 */       BeanUtil.propertyCopy(ic10, ic10_new);
/* 424 */       sess.delete(ic10);
/* 425 */       sess.flush();
/*     */       
/* 427 */       Ic10Id ic10id = new Ic10Id();
/* 428 */       ic10id.setAae140("15");
/* 429 */       ic10id.setAac001(this.suburbiaToLandtransSaveDTO.getAac001());
/* 430 */       ic10_new.setId(ic10id);
/* 431 */       sess.save(ic10_new);
/*     */ 
/*     */       
/* 434 */       hql = "from Ic12 a where a.aaz159=:aaz159";
/* 435 */       query = sess.createQuery(hql);
/* 436 */       query.setLong("aaz159", this.suburbiaToLandtransSaveDTO.getAaz159().longValue());
/* 437 */       List<Ic12> list_ic12 = query.list();
/* 438 */       for (Ic12 ic12 : list_ic12) {
/* 439 */         ic12.setAae140("15");
/* 440 */         sess.update(ic12);
/*     */       } 
/* 442 */       sess.flush();
/*     */ 
/*     */       
/* 445 */       hql = "from Ac61 ac where ac.aac001=:aac001 and ac.aaa036 in (select a.aaa036 from Aa17 a where a.eae003='12') order by ac.aaa036 desc";
/* 446 */       query = sess.createQuery(hql);
/* 447 */       query.setLong("aac001", this.suburbiaToLandtransSaveDTO.getAac001().longValue());
/* 448 */       List<Ac61> list_ac61 = query.list();
/*     */       
/* 450 */       double temp = 0.0D;
/* 451 */       for (Ac61 ac61 : list_ac61) {
/* 452 */         if (ac61.getAaa036().equals("120002")) {
/* 453 */           ac61.setAaa036("150002");
/* 454 */           ac61.setAae041(this.suburbiaToLandtransSaveDTO.getEac061());
/* 455 */           temp = ac61.getAae019().doubleValue();
/* 456 */           sess.update(ac61);
/* 457 */           sess.flush(); continue;
/* 458 */         }  if (ac61.getAaa036().equals("120001")) {
/* 459 */           ac61.setAaa036("150001");
/* 460 */           ac61.setAae041(this.suburbiaToLandtransSaveDTO.getEac061());
/* 461 */           ac61.setAae019(Double.valueOf(Arith.round(Arith.sub((new YearPolicyParaBS()).getYearPolicyPara("16", (new SysCal()).getPyym()), temp), 1)));
/* 462 */           sess.update(ac61);
/* 463 */           sess.flush();
/*     */         } 
/*     */       } 
/* 466 */       sess.flush();
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\suburbiamgmt\bs\SuburbiaToLandtransBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
