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
/*     */ import com.insigma.siis.local.business.landtransmgmt.bs.LandtransToLandlessDTO;
/*     */ import com.insigma.siis.local.business.landtransmgmt.bs.LandtransToLandlessSaveDTO;
/*     */ import com.insigma.siis.local.business.landtransmgmt.entity.Acd9;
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
/*     */ 
/*     */ 
/*     */ public class LandtransToLandlessBS
/*     */   extends BSSupport
/*     */   implements IEvent
/*     */ {
/*     */   private LandtransToLandlessSaveDTO landtransToLandlessSaveDTO;
/*     */   
/*     */   public LandtransToLandlessSaveDTO getLandtransToLandlessSaveDTO() {
/*  52 */     return this.landtransToLandlessSaveDTO;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setLandtransToLandlessSaveDTO(LandtransToLandlessSaveDTO landtransToLandlessSaveDTO) {
/*  57 */     this.landtransToLandlessSaveDTO = landtransToLandlessSaveDTO;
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
/*     */   public LandtransToLandlessDTO loadBasicMessage(Long aac001) throws AppException {
/*  72 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/*  74 */     Query query_t = sess.createQuery("from Acd9 a, Aa50 b where a.aaz308=b.aaz308 and b.aae016='0' and a.aac001=:aac001 and a.eac059='7005'");
/*  75 */     query_t.setLong("aac001", aac001.longValue());
/*  76 */     if (!query_t.list().isEmpty()) {
/*  77 */       throw new AppException("璇ヤ汉鍛樺凡鍋氳繃鍦熷湴娴佽浆杞寰佸湴鍏昏€佺敵璇?杩樻湭瀹℃牳!");
/*     */     }
/*     */     
/*  80 */     PersonnelInsuranceDTO personelDto = (new PersonnelInsuranceBS())
/*  81 */       .getPersonnelInsuranceOne(aac001.longValue(), "15");
/*     */     
/*  83 */     LandtransToLandlessDTO landtransToLandlessDTO = new LandtransToLandlessDTO();
/*     */     
/*  85 */     landtransToLandlessDTO.setAac001(aac001);
/*  86 */     landtransToLandlessDTO.setAaz159(personelDto.getAaz159());
/*  87 */     landtransToLandlessDTO.setAaz001(personelDto.getAaz001());
/*  88 */     landtransToLandlessDTO.setEac070(personelDto.getEac070());
/*     */     
/*  90 */     SysCal sysCal = new SysCal();
/*  91 */     int date = DateUtil.addMonths(sysCal.getPjym().intValue(), 1);
/*  92 */     landtransToLandlessDTO.setEac061(Long.valueOf(date));
/*     */     
/*  94 */     if (landtransToLandlessDTO.getEac070().equals("2")) {
/*     */       
/*  96 */       String hql = "from Ac60 ac where ac.id.aac001=:aac001 and ac.id.eae003=:eae003";
/*  97 */       Query query = sess.createQuery(hql);
/*  98 */       query.setLong("aac001", aac001.longValue());
/*  99 */       query.setString("eae003", "15");
/* 100 */       List<Ac60> list = query.list();
/*     */       
/* 102 */       if (list.isEmpty()) {
/* 103 */         throw new AppException("璇ヤ汉鍛樻病鏈夊湡鍦版祦杞€€浼戝熀纭€妗ｆ!");
/*     */       }
/*     */       
/* 106 */       Ac60 ac60 = list.get(0);
/*     */       
/* 108 */       hql = "from Ic10 ic where ic.id.aac001=:aac001 and ic.id.aae140='15'";
/* 109 */       query = sess.createQuery(hql);
/* 110 */       query.setLong("aac001", aac001.longValue());
/* 111 */       Ic10 ic10 = (Ic10)query.uniqueResult();
/*     */       
/* 113 */       if (ic10 == null) {
/* 114 */         throw new AppException("璇ヤ汉鍛樻病鏈夊湡鍦版祦杞€€浼戞。妗?");
/*     */       }
/*     */       
/* 117 */       landtransToLandlessDTO.setAic162(DateUtil.formatDate(ic10.getAic162()));
/* 118 */       landtransToLandlessDTO.setEae007(ac60.getEae007());
/* 119 */       landtransToLandlessDTO.setAic165(ic10.getAic165());
/*     */       
/* 121 */       hql = "from Ac61 ac where ac.aac001=:aac001 and ac.aaa036 in (select a.aaa036 from Aa17 a where a.eae003='15')";
/*     */       
/* 123 */       query = sess.createQuery(hql);
/* 124 */       query.setLong("aac001", aac001.longValue());
/* 125 */       List<Ac61> list_ac61 = query.list();
/*     */       
/* 127 */       List<OnceBenefitItemDTO> grid1 = new ArrayList<OnceBenefitItemDTO>();
/* 128 */       BenefitItemDTO benefitItemDTO = null;
/*     */       
/* 130 */       for (Ac61 ac61 : list_ac61) {
/* 131 */         OnceBenefitItemDTO dto = new OnceBenefitItemDTO();
/* 132 */         BeanUtil.propertyCopy(ac61, dto);
/* 133 */         benefitItemDTO = BenefitPayBS.getFixBenefitItem(dto.getAaa036());
/* 134 */         dto.setAaa037(benefitItemDTO.getAaa037());
/* 135 */         grid1.add(dto);
/*     */       } 
/* 137 */       landtransToLandlessDTO.setList(grid1);
/*     */     } 
/*     */     
/* 140 */     return landtransToLandlessDTO;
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
/*     */   public LandtransToLandlessDTO calculateBenefit(LandtransToLandlessDTO landtransToLandlessDTO) throws AppException {
/* 155 */     HBSession sess = HBUtil.getHBSession();
/* 156 */     HBTransaction trans = null;
/*     */ 
/*     */ 
/*     */     
/* 160 */     try { trans = sess.beginTransaction();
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
/* 280 */     catch (Exception e)
/* 281 */     { if (e instanceof AppException) {
/* 282 */         throw (AppException)e;
/*     */       }
/* 284 */       throw new AppException("璁＄畻寰呴亣澶辫触", e); }
/*     */     finally
/*     */     
/* 287 */     { if (trans != null) trans.rollback();  }  if (trans != null) trans.rollback();
/*     */ 
/*     */     
/* 290 */     return landtransToLandlessDTO;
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
/*     */   public void calculatePsAccount(Long aac001, Long aaz159, Long eac061) throws AppException {
/* 305 */     Connection conn = HBUtil.getHBSession().connection();
/*     */     
/*     */     try {
/* 308 */       CallableStatement proc = conn.prepareCall("{ call SBP_NTBAccount.P_CalculateRtAccount(?,?,?,?) }");
/* 309 */       proc.setLong(1, aac001.longValue());
/* 310 */       proc.setLong(2, aaz159.longValue());
/* 311 */       proc.setLong(3, eac061.longValue());
/* 312 */       proc.setString(4, "2");
/* 313 */       proc.execute();
/* 314 */     } catch (Exception e) {
/* 315 */       if (e instanceof AppException) {
/* 316 */         throw (AppException)e;
/*     */       }
/* 318 */       throw new AppException("閫€浼戜汉鍛樹釜浜鸿处鎴风粨鎭け璐?, e);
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
/*     */   public void calculatePsAccountPri(Long aac001, Long aaz159, Long eac061) throws AppException {
/* 334 */     Connection conn = HBUtil.getHBSession().connection();
/*     */     
/*     */     try {
/* 337 */       CallableStatement proc = conn.prepareCall("{ call SBP_NTBAccount.P_CalculatePsAccountPri(?,?,?,?) }");
/* 338 */       proc.setLong(1, aac001.longValue());
/* 339 */       proc.setLong(2, aaz159.longValue());
/* 340 */       proc.setLong(3, eac061.longValue());
/* 341 */       proc.setString(4, "2");
/* 342 */       proc.execute();
/* 343 */     } catch (Exception e) {
/* 344 */       if (e instanceof AppException) {
/* 345 */         throw (AppException)e;
/*     */       }
/* 347 */       throw new AppException("涓汉璐︽埛缁撴伅澶辫触", e);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/* 354 */     HBSession sess = HBUtil.getHBSession();
/* 355 */     Acd9 acd9 = new Acd9();
/* 356 */     BeanUtil.propertyCopy(this.landtransToLandlessSaveDTO, acd9);
/* 357 */     sess.save(acd9);
/*     */     
/* 359 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/* 364 */     HBSession sess = HBUtil.getHBSession();
/* 365 */     Acd9 acd9 = (Acd9)sess.load(Acd9.class, aaz308);
/* 366 */     this.landtransToLandlessSaveDTO = new LandtransToLandlessSaveDTO();
/* 367 */     BeanUtil.propertyCopy(acd9, this.landtransToLandlessSaveDTO);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {
/* 374 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 376 */     String hql = "from Ac02 a where a.aaz159=:aaz159";
/* 377 */     Query query = sess.createQuery(hql);
/* 378 */     query.setLong("aaz159", this.landtransToLandlessSaveDTO.getAaz159().longValue());
/* 379 */     Ac02 ac02 = (Ac02)query.uniqueResult();
/* 380 */     ac02.setAae140("13");
/*     */     
/* 382 */     sess.update(ac02);
/*     */     
/* 384 */     hql = "from Ac20 a where a.aaz159=:aaz159";
/* 385 */     query = sess.createQuery(hql);
/* 386 */     query.setLong("aaz159", this.landtransToLandlessSaveDTO.getAaz159().longValue());
/* 387 */     List<Ac20> list_ac20 = query.list();
/* 388 */     for (Ac20 ac20 : list_ac20) {
/* 389 */       ac20.setAae140("13");
/* 390 */       ac20.setAaz001(this.landtransToLandlessSaveDTO.getAaz001());
/* 391 */       ac20.setAae030(Long.valueOf(this.landtransToLandlessSaveDTO.getEac061().longValue() * 100L + 1L));
/* 392 */       sess.update(ac20);
/*     */     } 
/*     */     
/* 395 */     hql = "from Ac43 a where a.aaz159=:aaz159";
/* 396 */     query = sess.createQuery(hql);
/* 397 */     query.setLong("aaz159", this.landtransToLandlessSaveDTO.getAaz159().longValue());
/* 398 */     List<Ac43> list_ac43 = query.list();
/* 399 */     for (Ac43 ac43 : list_ac43) {
/* 400 */       ac43.setAae140("13");
/* 401 */       sess.update(ac43);
/*     */     } 
/*     */     
/* 404 */     hql = "from Ic53 a where a.aaz159=:aaz159";
/* 405 */     query = sess.createQuery(hql);
/* 406 */     query.setLong("aaz159", this.landtransToLandlessSaveDTO.getAaz159().longValue());
/* 407 */     List<Ic53> list_ic53 = query.list();
/* 408 */     for (Ic53 ic53 : list_ic53) {
/* 409 */       ic53.setAaa119("13");
/* 410 */       sess.update(ic53);
/*     */     } 
/*     */     
/* 413 */     hql = "from Ic02 a where a.aaz159=:aaz159";
/* 414 */     query = sess.createQuery(hql);
/* 415 */     query.setLong("aaz159", this.landtransToLandlessSaveDTO.getAaz159().longValue());
/* 416 */     List<Ic02> list_ic02 = query.list();
/* 417 */     for (Ic02 ic02 : list_ic02) {
/* 418 */       ic02.setAaa119("13");
/* 419 */       sess.update(ic02);
/*     */     } 
/* 421 */     sess.flush();
/*     */     
/* 423 */     if (this.landtransToLandlessSaveDTO.getEac070().equals("2")) {
/*     */       
/* 425 */       hql = "from Ac60 ac where ac.id.aac001=:aac001 and ac.id.eae003='15'";
/* 426 */       query = sess.createQuery(hql);
/* 427 */       query.setLong("aac001", this.landtransToLandlessSaveDTO.getAac001().longValue());
/* 428 */       Ac60 ac60 = (Ac60)query.uniqueResult();
/* 429 */       if (ac60 == null) {
/* 430 */         throw new AppException("娌℃湁閫€浼戝熀纭€妗ｆ锛?);
/*     */       }
/* 432 */       Ac60 ac60_new = new Ac60();
/* 433 */       BeanUtil.propertyCopy(ac60, ac60_new);
/* 434 */       sess.delete(ac60);
/* 435 */       sess.flush();
/*     */       
/* 437 */       Ac60Id ac60id = new Ac60Id();
/* 438 */       ac60id.setEae003("13");
/* 439 */       ac60id.setAac001(this.landtransToLandlessSaveDTO.getAac001());
/* 440 */       ac60_new.setId(ac60id);
/* 441 */       ac60_new.setEae007(this.landtransToLandlessSaveDTO.getEac061());
/* 442 */       ac60_new.setAaz001(this.landtransToLandlessSaveDTO.getAaz001());
/* 443 */       sess.save(ac60_new);
/*     */ 
/*     */       
/* 446 */       hql = "from Ic10 a where a.id.aac001=:aac001 and a.id.aae140='15'";
/* 447 */       query = sess.createQuery(hql);
/* 448 */       query.setLong("aac001", this.landtransToLandlessSaveDTO.getAac001().longValue());
/* 449 */       Ic10 ic10 = (Ic10)query.uniqueResult();
/* 450 */       if (ic10 == null) {
/* 451 */         throw new AppException("娌℃湁閫€浼戞。妗堬紒");
/*     */       }
/* 453 */       Ic10 ic10_new = new Ic10();
/* 454 */       BeanUtil.propertyCopy(ic10, ic10_new);
/* 455 */       sess.delete(ic10);
/* 456 */       sess.flush();
/*     */       
/* 458 */       Ic10Id ic10id = new Ic10Id();
/* 459 */       ic10id.setAae140("13");
/* 460 */       ic10id.setAac001(this.landtransToLandlessSaveDTO.getAac001());
/* 461 */       ic10_new.setId(ic10id);
/* 462 */       sess.save(ic10_new);
/*     */ 
/*     */       
/* 465 */       hql = "from Ic12 a where a.aaz159=:aaz159";
/* 466 */       query = sess.createQuery(hql);
/* 467 */       query.setLong("aaz159", this.landtransToLandlessSaveDTO.getAaz159().longValue());
/* 468 */       List<Ic12> list_ic12 = query.list();
/* 469 */       for (Ic12 ic12 : list_ic12) {
/* 470 */         ic12.setAae140("13");
/* 471 */         sess.update(ic12);
/*     */       } 
/* 473 */       sess.flush();
/*     */ 
/*     */       
/* 476 */       hql = "from Ac61 ac where ac.aac001=:aac001 and ac.aaa036 in (select a.aaa036 from Aa17 a where a.eae003='15') order by ac.aaa036 desc";
/* 477 */       query = sess.createQuery(hql);
/* 478 */       query.setLong("aac001", this.landtransToLandlessSaveDTO.getAac001().longValue());
/* 479 */       List<Ac61> list_ac61 = query.list();
/*     */       
/* 481 */       double temp = 0.0D;
/* 482 */       for (Ac61 ac61 : list_ac61) {
/* 483 */         if (ac61.getAaa036().equals("150002")) {
/* 484 */           ac61.setAaa036("130002");
/* 485 */           ac61.setAae041(this.landtransToLandlessSaveDTO.getEac061());
/* 486 */           temp = ac61.getAae019().doubleValue();
/* 487 */           sess.update(ac61);
/* 488 */           sess.flush(); continue;
/* 489 */         }  if (ac61.getAaa036().equals("150001")) {
/* 490 */           ac61.setAaa036("130001");
/* 491 */           ac61.setAae041(this.landtransToLandlessSaveDTO.getEac061());
/* 492 */           ac61.setAae019(Double.valueOf(Arith.round(Arith.sub((new YearPolicyParaBS()).getYearPolicyPara("14", (new SysCal()).getPyym()), temp), 1)));
/* 493 */           sess.update(ac61);
/* 494 */           sess.flush();
/*     */         } 
/*     */       } 
/* 497 */       sess.flush();
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\landtransmgmt\bs\LandtransToLandlessBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
