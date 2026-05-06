/*     */ package WEB.com.insigma.siis.local.business.suburbiamgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBTransaction;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.odin.framework.util.DateUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.ArchivesCommonBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.RetirePersonnelAccountDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BankAccountInfoBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitChangeEventBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac61;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac72;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac73;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac73Id;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac82;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Acd8;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.BenefitChangedDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.BenefitTerminateDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.entity.Ac67;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.entity.Icn1;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.entity.Icn2;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.entity.Ict1;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.Connection;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class RetireBenefitTerminateBS
/*     */   extends BenefitChangeEventBS
/*     */ {
/*     */   private BenefitTerminateDTO benefitTerminateSaveDTO;
/*     */   
/*     */   public BenefitTerminateDTO getBenefitTerminateSaveDTO() {
/*  51 */     return this.benefitTerminateSaveDTO;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setBenefitTerminateSaveDTO(BenefitTerminateDTO benefitTerminateSaveDTO) {
/*  56 */     this.benefitTerminateSaveDTO = benefitTerminateSaveDTO;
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
/*     */   public BenefitChangedDTO loadBasicMessage(Long aac001) throws AppException {
/*  72 */     HBSession sess = HBUtil.getHBSession();
/*  73 */     String hql = "from Ac60 ac where ac.id.aac001=:aac001 and ac.id.eae003=:eae003";
/*  74 */     Query query = sess.createQuery(hql);
/*  75 */     query.setLong("aac001", aac001.longValue());
/*  76 */     query.setString("eae003", "12");
/*  77 */     List<Ac60> list = query.list();
/*     */     
/*  79 */     if (list.isEmpty()) {
/*  80 */       throw new AppException("璇ヤ汉鍛樹笉鏄煄涔″眳姘戝吇鑰侀€€浼戜汉鍛?涓嶈兘鍔炵悊閫€浼戠粓姝?");
/*     */     }
/*     */     
/*  83 */     Ac60 ac60 = list.get(0);
/*     */ 
/*     */     
/*  86 */     if (!ac60.getAae116().equals("0") && !ac60.getAae116().equals("1")) {
/*  87 */       throw new AppException("寰呴亣鍙戞斁鐘舵€佸凡缁忔槸缁堟鍙戞斁锛?);
/*     */     }
/*  89 */     if (ac60.getAae116().equals("1")) {
/*  90 */       throw new AppException("寰呴亣鍙戞斁鐘舵€佹槸鏆傚仠鐘舵€?璇峰厛鍋氭仮澶嶏紒");
/*     */     }
/*  92 */     BenefitChangedDTO benefitChangedDTO = new BenefitChangedDTO();
/*  93 */     String hql1 = null;
/*  94 */     hql1 = "from Icn2 ic where ic.id.aac001=:aac001 ";
/*  95 */     Query query1 = sess.createQuery(hql1);
/*  96 */     query1.setLong("aac001", aac001.longValue());
/*  97 */     Icn2 icn2 = (Icn2)query1.uniqueResult();
/*     */     
/*  99 */     benefitChangedDTO.setAaz001(ac60.getAaz001());
/* 100 */     benefitChangedDTO.setAic162(DateUtil.formatDate(icn2.getAic162()));
/* 101 */     benefitChangedDTO.setEae007(ac60.getEae007());
/* 102 */     benefitChangedDTO.setAic165(Double.valueOf(icn2.getAic165().doubleValue() + icn2.getEnc003().doubleValue()));
/* 103 */     benefitChangedDTO.setEic009(icn2.getEic009());
/* 104 */     benefitChangedDTO.setAaz159(ac60.getAaz159());
/* 105 */     benefitChangedDTO.setAic167(icn2.getAic167());
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 110 */     SysCal sysCal = new SysCal();
/* 111 */     int date = sysCal.getPyym().intValue();
/*     */     
/* 113 */     benefitChangedDTO.setEac061(Long.valueOf(date));
/*     */     
/* 115 */     hql = "from Ac61 ac where ac.aac001=:aac001 and ac.aaa036 in (select a.aaa036 from Aa17 a where a.eae003='12')";
/*     */     
/* 117 */     query = sess.createQuery(hql);
/* 118 */     query.setLong("aac001", aac001.longValue());
/* 119 */     List<Ac61> list_ac61 = query.list();
/*     */     
/* 121 */     for (Ac61 ac61 : list_ac61) {
/* 122 */       if (ac61.getAaa036().equals("120001")) {
/* 123 */         benefitChangedDTO.setElc001(ac61.getAae019()); continue;
/* 124 */       }  if (ac61.getAaa036().equals("120002")) {
/* 125 */         benefitChangedDTO.setElc002(ac61.getAae019());
/*     */       }
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 132 */     String hql2 = "from Ac01 a where a.aac001=:aac001";
/* 133 */     Query query2 = sess.createQuery(hql2);
/* 134 */     query2.setLong("aac001", aac001.longValue());
/* 135 */     Ac01 ac01 = (Ac01)query2.uniqueResult();
/* 136 */     CopyIgnoreProperty.copy(ac01, benefitChangedDTO);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 141 */     String hql3 = "from Ac67 a where a.aac001=:aac001 and a.eae003='12' ";
/* 142 */     Query query3 = sess.createQuery(hql3);
/* 143 */     query3.setLong("aac001", aac001.longValue());
/* 144 */     Ac67 ac67 = (Ac67)query3.uniqueResult();
/* 145 */     if (ac67 != null) {
/* 146 */       benefitChangedDTO.setCc(ac67.getAae019());
/*     */     }
/*     */ 
/*     */     
/* 150 */     String hql4 = " from Ac82 ic where ic.aac001=:aac001 and  ic.eae003='12' and ic.aae002=:aae002 and ic.aae145='11' ";
/* 151 */     Query query4 = sess.createQuery(hql4);
/* 152 */     query4.setLong("aac001", aac001.longValue());
/* 153 */     query4.setLong("aae002", date);
/* 154 */     List<Ac82> list4 = query4.list();
/*     */     
/* 156 */     if (list4 != null && !list4.isEmpty()) {
/* 157 */       throw new AppException("璇ヤ汉鍛樺湪鏈笟鍔℃湡鏈夎皟璧勬垨琛ュ彂锛岃鍏堝鐞嗭紝鍐嶅仛缁堟锛?);
/*     */     }
/*     */ 
/*     */     
/* 161 */     String hql_11 = "from Ac20 a where a.aac001=:aac001 and a.aae140='12' ";
/* 162 */     Query query11 = sess.createQuery(hql_11);
/* 163 */     query11.setLong("aac001", aac001.longValue());
/* 164 */     Ac20 ac20 = (Ac20)query11.uniqueResult();
/* 165 */     if (ac20 != null) {
/* 166 */       CopyIgnoreProperty.copy(ac20, benefitChangedDTO);
/*     */     }
/*     */ 
/*     */     
/* 170 */     return benefitChangedDTO;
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
/*     */   public void checkJoinInsurance(Long aac001) throws AppException {
/* 184 */     HBSession sess = HBUtil.getHBSession();
/* 185 */     String hql = "from Ict1 ic where ic.aac001=:aac001";
/* 186 */     Query query = sess.createQuery(hql);
/* 187 */     query.setLong("aac001", aac001.longValue());
/* 188 */     List<Ict1> list = query.list();
/*     */     
/* 190 */     if (list != null && !list.isEmpty()) {
/* 191 */       throw new AppException("宸茬粡鍔炵悊杩囧煄涔″眳姘戝吇鑰佺粓姝㈡敮浠橈紒");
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
/*     */   public BenefitTerminateDTO calculateBenefit(BenefitChangedDTO benefitChangedDTO) throws AppException {
/* 207 */     BenefitTerminateDTO benefitTerminateDTO = new BenefitTerminateDTO();
/*     */     
/* 209 */     HBSession sess = HBUtil.getHBSession();
/* 210 */     HBTransaction trans = null;
/*     */ 
/*     */     
/* 213 */     calculatePsAccount(benefitChangedDTO.getAac001(), benefitChangedDTO.getAaz159(), benefitChangedDTO.getEac061());
/*     */ 
/*     */ 
/*     */     
/* 217 */     List<RetirePersonnelAccountDTO> list = ArchivesCommonBS.getRetirePersonnelAccount(benefitChangedDTO.getAaz159());
/* 218 */     if (list == null || list.isEmpty()) {
/* 219 */       throw new AppException("娌℃湁璇ヤ汉鍛樼殑鍩庝埂灞呮皯鍏昏€侀€€浼戣处鎴蜂俊鎭紒");
/*     */     }
/*     */     
/* 222 */     RetirePersonnelAccountDTO retirePersonnelAccountDTO = list.get(0);
/*     */     
/* 224 */     Double eic007 = Double.valueOf(Arith.round(Arith.sub(Arith.add(retirePersonnelAccountDTO.getAic200().doubleValue(), retirePersonnelAccountDTO.getAic201().doubleValue()), 
/* 225 */             Arith.add(retirePersonnelAccountDTO.getAic340().doubleValue(), retirePersonnelAccountDTO.getAic202().doubleValue())), 2));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 233 */     String hql2 = null;
/* 234 */     hql2 = "from Icn2 ic where ic.id.aac001=:aac001 ";
/* 235 */     Query query2 = sess.createQuery(hql2);
/* 236 */     query2.setLong("aac001", benefitChangedDTO.getAac001().longValue());
/* 237 */     Icn2 icn2 = (Icn2)query2.uniqueResult();
/*     */ 
/*     */ 
/*     */     
/* 241 */     String hqlicn1 = null;
/* 242 */     hqlicn1 = "from Icn1 ic where ic.aac001=:aac001 and ic.eie002='0' ";
/* 243 */     Query queryicn1 = sess.createQuery(hqlicn1);
/* 244 */     queryicn1.setLong("aac001", benefitChangedDTO.getAac001().longValue());
/* 245 */     Icn1 icn1 = (Icn1)queryicn1.uniqueResult();
/*     */ 
/*     */ 
/*     */     
/* 249 */     benefitTerminateDTO.setEic007(Double.valueOf(Arith.round(Arith.mul(eic007.doubleValue(), icn2.getAic167().doubleValue()), 2)));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 255 */     String hql = "select nvl(sum(b.aae019),0) from Ac82 a,Ac83 b where a.aac001=:aac001 and a.eaz047=b.eaz047 and b.eac064>:eac064 and b.aaa036 in (select t.aaa036 from Aa17 t where t.aae140='12')";
/*     */ 
/*     */ 
/*     */     
/* 259 */     Query query = sess.createQuery(hql);
/* 260 */     query.setLong("aac001", benefitChangedDTO.getAac001().longValue());
/* 261 */     query.setLong("eac064", benefitChangedDTO.getEac061().longValue());
/*     */     
/* 263 */     Iterator<?> iterator = query.iterate();
/* 264 */     Double eic015 = null;
/* 265 */     if (iterator.hasNext()) {
/* 266 */       eic015 = (Double)iterator.next();
/*     */     }
/*     */     
/* 269 */     Double money = Double.valueOf(0.0D);
/* 270 */     String hql_ac01 = null;
/* 271 */     hql_ac01 = "from Ac01 ic where ic.aac001=:aac001";
/* 272 */     Query queryac01 = sess.createQuery(hql_ac01);
/* 273 */     queryac01.setLong("aac001", benefitChangedDTO.getAac001().longValue());
/* 274 */     Ac01 ac01 = (Ac01)queryac01.uniqueResult();
/*     */ 
/*     */     
/* 277 */     benefitTerminateDTO.setEic015(Double.valueOf(eic015.doubleValue() * -1.0D));
/*     */ 
/*     */     
/* 280 */     benefitTerminateDTO.setEac046(Double.valueOf(Arith.round(Arith.sub(benefitTerminateDTO.getEic007().doubleValue(), eic015.doubleValue()), 2)));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 286 */     if (icn2.getEnc001().equals("16")) {
/* 287 */       Long jfyf = Long.valueOf(0L);
/* 288 */       if (ac01.getAac006().longValue() < 19500101L) {
/* 289 */         jfyf = Long.valueOf(156L);
/*     */       } else {
/* 291 */         jfyf = Long.valueOf(139L);
/*     */       } 
/* 293 */       Ac60 ac60 = (Ac60)sess.createQuery("from Ac60 a where a.id.aac001=" + ac01.getAac001() + " and a.id.eae003='12'").uniqueResult();
/* 294 */       int month = DateUtil.monthsBetween(ac60.getEae007().intValue(), benefitChangedDTO.getEac061().intValue());
/* 295 */       month++;
/* 296 */       benefitTerminateDTO.setXcysycxbtye(Double.valueOf(Arith.round(Arith.sub(((month * 30000) / jfyf.longValue()), 30000.0D), 2)));
/* 297 */       if (benefitTerminateDTO.getXcysycxbtye().doubleValue() > 0.0D) {
/* 298 */         benefitTerminateDTO.setXcysycxbtye(Double.valueOf(0.0D));
/*     */       }
/* 300 */       benefitTerminateDTO.setEac046(Double.valueOf(Arith.round(Arith.add(benefitTerminateDTO.getEac046().doubleValue(), benefitTerminateDTO.getXcysycxbtye().doubleValue()), 2)));
/* 301 */       if (benefitTerminateDTO.getEac046().doubleValue() < 0.0D) {
/* 302 */         benefitTerminateDTO.setEac046(Double.valueOf(0.0D));
/*     */       }
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 312 */     if (ac01 != null) {
/*     */       
/* 314 */       String aae135 = null;
/* 315 */       String aac003 = null;
/* 316 */       aae135 = ac01.getAae135();
/* 317 */       aac003 = ac01.getAac003();
/* 318 */       HBSession sesss = HBUtil.getHBSession();
/* 319 */       String hql_icn6 = null;
/*     */ 
/*     */ 
/*     */       
/* 323 */       StringBuffer sql9 = new StringBuffer();
/* 324 */       sql9.append("select ic.aae135 aae135  from Icn7 ic where ic.aac003='" + aac003 + "' and ic.aae135='" + aae135 + "'");
/* 325 */       HBSession sess9 = HBUtil.getHBSession();
/* 326 */       CommonQueryBS query9 = new CommonQueryBS();
/* 327 */       query9.setConnection(sess9.connection());
/* 328 */       query9.setQuerySQL(sql9.toString());
/* 329 */       Vector<?> vector9 = query9.query();
/* 330 */       Iterator<?> iterator9 = vector9.iterator();
/* 331 */       if (iterator9.hasNext()) {
/* 332 */         String hqlac60 = null;
/* 333 */         hqlac60 = "from Ac60 ic where ic.id.aac001=:aac001 and ic.id.eae003='12' and ic.aae116='0' ";
/* 334 */         Query queryac60 = sess.createQuery(hqlac60);
/* 335 */         queryac60.setLong("aac001", benefitChangedDTO.getAac001().longValue());
/* 336 */         Ac60 ac60 = (Ac60)queryac60.uniqueResult();
/* 337 */         Long eae007 = null;
/* 338 */         if (ac60 != null) {
/* 339 */           eae007 = ac60.getEae007();
/*     */         }
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 345 */         CommonQueryBS query55 = new CommonQueryBS();
/* 346 */         query55.setConnection(sess9.connection());
/* 347 */         String sql55 = "select min(to_char(t.aae002)) aae002 from ACD8 t  where t.eae003='12'  and t.aae145='11' and t.aac001=" + benefitChangedDTO.getAac001();
/* 348 */         query55.setQuerySQL(sql55);
/* 349 */         Vector<?> vector55 = query55.query();
/* 350 */         Iterator<?> iterator55 = vector55.iterator();
/* 351 */         Long aae002 = null;
/* 352 */         if (iterator55.hasNext()) {
/* 353 */           while (iterator55.hasNext()) {
/* 354 */             Acd8 dto = new Acd8();
/* 355 */             HashMap tmp = (HashMap)iterator55.next();
/* 356 */             CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 357 */             aae002 = dto.getAae002();
/*     */           } 
/*     */         }
/* 360 */         if (eae007 != null && aae002 != null) {
/* 361 */           Long month = null;
/* 362 */           month = new Long(DateUtil.monthsBetween(eae007.intValue(), aae002.intValue()));
/* 363 */           if (month.longValue() != 0L) {
/* 364 */             CommonQueryBS query4 = new CommonQueryBS();
/* 365 */             query4.setConnection(sess9.connection());
/* 366 */             String sql4 = "select sum(t.aae019) aae019  from AC61 t  where t.aaa036 in ('120002','122507','122508','120003')  and t.aac001=" + benefitChangedDTO.getAac001();
/* 367 */             query4.setQuerySQL(sql4);
/* 368 */             Vector<?> vector4 = query4.query();
/* 369 */             Iterator<?> iterator4 = vector4.iterator();
/* 370 */             Double aae019 = null;
/* 371 */             if (iterator4.hasNext()) {
/* 372 */               while (iterator4.hasNext()) {
/* 373 */                 Ac61 dto4 = new Ac61();
/* 374 */                 HashMap tmp4 = (HashMap)iterator4.next();
/* 375 */                 CopyIgnoreProperty.copyHashMap(tmp4, dto4);
/* 376 */                 aae019 = dto4.getAae019();
/*     */               } 
/*     */             }
/* 379 */             if (aae019.doubleValue() != 0.0D && aae019 != null) {
/* 380 */               money = Double.valueOf(aae019.doubleValue() * month.longValue());
/*     */               
/* 382 */               benefitTerminateDTO.setEac046(Double.valueOf(Arith.round(Arith.sub(benefitTerminateDTO.getEac046().doubleValue(), money.doubleValue()), 2)));
/* 383 */               benefitTerminateDTO.setEic007(Double.valueOf(Arith.round(Arith.sub(benefitTerminateDTO.getEic007().doubleValue(), money.doubleValue()), 2)));
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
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
/* 398 */     return benefitTerminateDTO;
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
/* 413 */     Connection conn = HBUtil.getHBSession().connection();
/*     */     
/*     */     try {
/* 416 */       CallableStatement proc = conn.prepareCall("{ call SBP_NTBAccount.P_CalculateRtAccount(?,?,?,?) }");
/* 417 */       proc.setLong(1, aac001.longValue());
/* 418 */       proc.setLong(2, aaz159.longValue());
/* 419 */       proc.setLong(3, eac061.longValue());
/* 420 */       proc.setString(4, "2");
/* 421 */       proc.execute();
/* 422 */     } catch (Exception e) {
/* 423 */       if (e instanceof AppException) {
/* 424 */         throw (AppException)e;
/*     */       }
/* 426 */       throw new AppException("閫€浼戜汉鍛樹釜浜鸿处鎴风粨鎭け璐?, e);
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
/*     */   public List<BenefitItemDTO> queryAnnuitiesItems(Long aac001, Long eac061) throws AppException {
/* 443 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 445 */     String hql = "select distinct b.aaa036 from Ac82 a,Ac83 b where a.aac001=:aac001 and a.eaz047=b.eaz047 and b.eac064>:eac064 and b.aaa036 in (select t.aaa036 from Aa17 t where t.aae140='12')";
/*     */ 
/*     */ 
/*     */     
/* 449 */     Query query = sess.createQuery(hql);
/* 450 */     query.setLong("aac001", aac001.longValue());
/* 451 */     query.setLong("eac064", eac061.longValue());
/*     */     
/* 453 */     List<BenefitItemDTO> items = new ArrayList<BenefitItemDTO>();
/*     */     
/* 455 */     BenefitItemDTO dto = null;
/* 456 */     Iterator<?> iterator = query.iterate();
/* 457 */     while (iterator.hasNext()) {
/* 458 */       dto = new BenefitItemDTO();
/* 459 */       dto.setAaa036((String)iterator.next());
/* 460 */       items.add(dto);
/*     */     } 
/*     */     
/* 463 */     return items;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/* 474 */     super.save();
/*     */     
/* 476 */     HBSession sess = HBUtil.getHBSession();
/*     */ 
/*     */     
/* 479 */     Ict1 ict1 = new Ict1();
/* 480 */     BeanUtil.propertyCopy(this.benefitTerminateSaveDTO, ict1);
/* 481 */     ict1.setEic005(this.benefitTerminateSaveDTO.getEic007());
/* 482 */     ict1.setEic006(Double.valueOf(0.0D));
/* 483 */     if (this.benefitTerminateSaveDTO.getEic006() != null) {
/* 484 */       ict1.setEic006(this.benefitTerminateSaveDTO.getEic006());
/*     */     }
/* 486 */     ict1.setEic009(Double.valueOf(0.0D));
/* 487 */     ict1.setAic249(Double.valueOf(0.0D));
/* 488 */     sess.save(ict1);
/*     */ 
/*     */     
/* 491 */     Ac72 ac72 = new Ac72();
/* 492 */     BeanUtil.propertyCopy(this.benefitTerminateSaveDTO, ac72);
/* 493 */     sess.save(ac72);
/*     */     
/* 495 */     Ac73Id id = null;
/* 496 */     Ac73 ac73 = null;
/*     */ 
/*     */     
/* 499 */     if (this.benefitTerminateSaveDTO.getEic015().doubleValue() != 0.0D) {
/* 500 */       id = new Ac73Id();
/* 501 */       id.setAaz308(this.benefitTerminateSaveDTO.getAaz308());
/* 502 */       id.setAaa036("120003");
/* 503 */       ac73 = new Ac73();
/* 504 */       ac73.setId(id);
/* 505 */       double eic015 = Arith.round(Arith.mul(this.benefitTerminateSaveDTO.getEic015().doubleValue(), -1.0D), 2);
/* 506 */       ac73.setAae019(Double.valueOf(eic015));
/* 507 */       sess.save(ac73);
/*     */     } 
/*     */     
/* 510 */     if (this.benefitTerminateSaveDTO.getEic007().doubleValue() != 0.0D) {
/* 511 */       id = new Ac73Id();
/* 512 */       id.setAaz308(this.benefitTerminateSaveDTO.getAaz308());
/* 513 */       id.setAaa036("120004");
/* 514 */       ac73 = new Ac73();
/* 515 */       ac73.setId(id);
/* 516 */       ac73.setAae019(this.benefitTerminateSaveDTO.getEic007());
/* 517 */       sess.save(ac73);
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
/* 530 */     sess.flush();
/*     */ 
/*     */     
/* 533 */     calculatePsAccount(this.benefitTerminateSaveDTO.getAac001(), this.benefitTerminateSaveDTO.getAaz159(), this.benefitTerminateSaveDTO.getEac061());
/*     */     
/* 535 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/* 546 */     super.load(aaz308);
/*     */     
/* 548 */     HBSession sess = HBUtil.getHBSession();
/* 549 */     Ict1 ict1 = (Ict1)sess.load(Ict1.class, aaz308);
/* 550 */     Ac72 ac72 = (Ac72)sess.load(Ac72.class, aaz308);
/* 551 */     this.benefitTerminateSaveDTO = new BenefitTerminateDTO();
/* 552 */     BeanUtil.propertyCopy(ict1, this.benefitTerminateSaveDTO);
/* 553 */     BeanUtil.propertyCopy(ac72, this.benefitTerminateSaveDTO);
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
/*     */   public void audit() throws AppException {
/* 565 */     super.audit();
/*     */ 
/*     */     
/* 568 */     BankAccountInfoBS.setInsureStateIsTerminate(getBenefitChangeDTO().getAaz159(), getBenefitChangeDTO().getAaz308());
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\suburbiamgmt\bs\RetireBenefitTerminateBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
