/*     */ package WEB.com.insigma.siis.local.business.suburbiamgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.odin.framework.util.DateUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac38;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.ArchivesCommonBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.RetirePersonnelAccountDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitChangeEventBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitConfirmItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac61;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac72;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac73;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac73Id;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Acd8;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.finance.entity.Ad11;
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitOtherOncePayItemDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.jbbenefitonline221BS;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ic06;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.BenefitChangedDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.BenefitTerminateDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.entity.Ac67;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.entity.Icn1;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.entity.Icn2;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.entity.Ict1;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.entity.Ict5;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ public class RetireBenefitTerminate1BS
/*     */   extends BenefitChangeEventBS
/*     */ {
/*     */   private BenefitTerminateDTO benefitTerminateSaveDTO;
/*     */   private List<BenefitConfirmItemDTO> ac73ItemLst;
/*     */   private BenefitOtherOncePayItemDTO item;
/*     */   
/*     */   public List<BenefitConfirmItemDTO> getAc73ItemLst() {
/*  60 */     return this.ac73ItemLst;
/*     */   }
/*     */   
/*     */   public void setAc73ItemLst(List<BenefitConfirmItemDTO> ac73ItemLst) {
/*  64 */     this.ac73ItemLst = ac73ItemLst;
/*     */   }
/*     */   
/*     */   public BenefitOtherOncePayItemDTO getItem() {
/*  68 */     return this.item;
/*     */   }
/*     */   
/*     */   public void setItem(BenefitOtherOncePayItemDTO item) {
/*  72 */     this.item = item;
/*     */   }
/*     */   
/*     */   public BenefitTerminateDTO getBenefitTerminateSaveDTO() {
/*  76 */     return this.benefitTerminateSaveDTO;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setBenefitTerminateSaveDTO(BenefitTerminateDTO benefitTerminateSaveDTO) {
/*  81 */     this.benefitTerminateSaveDTO = benefitTerminateSaveDTO;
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
/*  97 */     HBSession sess = HBUtil.getHBSession();
/*  98 */     String hql = "from Ac60 ac where ac.id.aac001=:aac001 and ac.id.eae003=:eae003";
/*  99 */     Query query = sess.createQuery(hql);
/* 100 */     query.setLong("aac001", aac001.longValue());
/* 101 */     query.setString("eae003", "12");
/* 102 */     List<Ac60> list = query.list();
/*     */     
/* 104 */     if (list.isEmpty()) {
/* 105 */       throw new AppException("璇ヤ汉鍛樹笉鏄煄涔″眳姘戝吇鑰侀€€浼戜汉鍛?涓嶈兘鍔炵悊缁堟!");
/*     */     }
/*     */     
/* 108 */     Ac60 ac60 = list.get(0);
/*     */ 
/*     */     
/* 111 */     if (!ac60.getAae116().equals("0") && !ac60.getAae116().equals("1")) {
/* 112 */       throw new AppException("寰呴亣鍙戞斁鐘舵€佸凡缁忔槸缁堟鍙戞斁锛?);
/*     */     }
/* 114 */     if (ac60.getAae116().equals("1")) {
/* 115 */       throw new AppException("寰呴亣鍙戞斁鐘舵€佹槸鏆傚仠鐘舵€?璇峰厛鍋氭仮澶嶏紒");
/*     */     }
/* 117 */     BenefitChangedDTO benefitChangedDTO = new BenefitChangedDTO();
/* 118 */     String hql1 = null;
/* 119 */     hql1 = "from Icn2 ic where ic.id.aac001=:aac001 ";
/* 120 */     Query query1 = sess.createQuery(hql1);
/* 121 */     query1.setLong("aac001", aac001.longValue());
/* 122 */     Icn2 icn2 = (Icn2)query1.uniqueResult();
/*     */     
/* 124 */     benefitChangedDTO.setAaz001(ac60.getAaz001());
/* 125 */     benefitChangedDTO.setAic162(DateUtil.formatDate(icn2.getAic162()));
/* 126 */     benefitChangedDTO.setEae007(ac60.getEae007());
/* 127 */     benefitChangedDTO.setAic165(Double.valueOf(icn2.getAic165().doubleValue() + icn2.getEnc003().doubleValue()));
/* 128 */     benefitChangedDTO.setEic009(icn2.getEic009());
/* 129 */     benefitChangedDTO.setAaz159(ac60.getAaz159());
/* 130 */     benefitChangedDTO.setAic167(icn2.getAic167());
/* 131 */     benefitChangedDTO.setEnc010(icn2.getEnc010());
/*     */ 
/*     */ 
/*     */     
/* 135 */     SysCal sysCal = new SysCal();
/* 136 */     int date = sysCal.getPjym().intValue();
/*     */     
/* 138 */     benefitChangedDTO.setEac061(Long.valueOf(date));
/*     */     
/* 140 */     hql = "from Ac61 ac where ac.aac001=:aac001 and ac.aaa036 in (select a.aaa036 from Aa17 a where a.eae003='12')";
/*     */     
/* 142 */     query = sess.createQuery(hql);
/* 143 */     query.setLong("aac001", aac001.longValue());
/* 144 */     List<Ac61> list_ac61 = query.list();
/*     */     
/* 146 */     for (Ac61 ac61 : list_ac61) {
/* 147 */       if (ac61.getAaa036().equals("120001")) {
/* 148 */         benefitChangedDTO.setElc001(ac61.getAae019()); continue;
/* 149 */       }  if (ac61.getAaa036().equals("120002")) {
/* 150 */         benefitChangedDTO.setElc002(ac61.getAae019());
/*     */       }
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 157 */     String hql2 = "from Ac01 a where a.aac001=:aac001";
/* 158 */     Query query2 = sess.createQuery(hql2);
/* 159 */     query2.setLong("aac001", aac001.longValue());
/* 160 */     Ac01 ac01 = (Ac01)query2.uniqueResult();
/* 161 */     CopyIgnoreProperty.copy(ac01, benefitChangedDTO);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 166 */     String hql3 = "from Ac67 a where a.aac001=:aac001 and a.eae003='12' ";
/* 167 */     Query query3 = sess.createQuery(hql3);
/* 168 */     query3.setLong("aac001", aac001.longValue());
/* 169 */     Ac67 ac67 = (Ac67)query3.uniqueResult();
/* 170 */     if (ac67 != null) {
/* 171 */       benefitChangedDTO.setCc(ac67.getAae019());
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 178 */     String hql_11 = "from Ac20 a where a.aac001=:aac001 and a.aae140='12' ";
/* 179 */     Query query11 = sess.createQuery(hql_11);
/* 180 */     query11.setLong("aac001", aac001.longValue());
/* 181 */     Ac20 ac20 = (Ac20)query11.uniqueResult();
/* 182 */     if (ac20 != null) {
/* 183 */       CopyIgnoreProperty.copy(ac20, benefitChangedDTO);
/*     */     }
/*     */     
/* 186 */     if (icn2.getEnc001().equals("05")) {
/* 187 */       throw new AppException("璇ョ簿绠€鑱屽伐鍜岄仐灞烇紝鏆傚仠鍔炵悊锛?);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 194 */     String hql_jj = "from Ac60 ac where ac.id.aac001=:aac001 and ac.id.eae003 in('90','91','92','93') and ac.aae116 in ('0','1') ";
/* 195 */     Query query_jj = sess.createQuery(hql_jj);
/* 196 */     query_jj.setLong("aac001", aac001.longValue());
/* 197 */     List<Ac60> list_jj = query_jj.list();
/* 198 */     if (!list_jj.isEmpty()) {
/*     */       
/* 200 */       String hql_Ic06 = "from Ic06 a where a.aac001=:aac001 and a.eac046<0";
/* 201 */       Query query_Ic06 = sess.createQuery(hql_Ic06);
/* 202 */       query_Ic06.setLong("aac001", aac001.longValue());
/* 203 */       Ic06 ic06 = (Ic06)query_Ic06.uniqueResult();
/* 204 */       if (ic06 == null) {
/* 205 */         throw new AppException("璇ヤ汉鍛樹韩鍙楃簿绠€寰呴亣锛岃鍏堝洖绀句繚鏀跺洖澶氬彂鐨勫墠鍑犱釜鏈堝伐璧勶紒");
/*     */       }
/* 207 */       throw new AppException("璇ヤ汉鍛樹韩鍙楃簿绠€寰呴亣,璇峰厛缁堟寰呴亣锛?);
/*     */     } 
/* 209 */     return benefitChangedDTO;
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
/* 223 */     HBSession sess = HBUtil.getHBSession();
/* 224 */     String hql = "from Ict1 ic where ic.aac001=:aac001";
/* 225 */     Query query = sess.createQuery(hql);
/* 226 */     query.setLong("aac001", aac001.longValue());
/* 227 */     List<Ict1> list = query.list();
/*     */     
/* 229 */     if (list != null && !list.isEmpty()) {
/* 230 */       throw new AppException("宸茬粡鍔炵悊杩囧煄涔″眳姘戝吇鑰佺粓姝㈡敮浠橈紒");
/*     */     }
/*     */     
/* 233 */     SysCal syscal = new SysCal();
/* 234 */     String hql_Icn1 = "from Icn1 ic where ic.aac001=:aac001 and ic.aae002=:aae002";
/* 235 */     Query query_Icn1 = sess.createQuery(hql_Icn1);
/* 236 */     query_Icn1.setLong("aac001", aac001.longValue());
/* 237 */     query_Icn1.setLong("aae002", syscal.getPyym().longValue());
/* 238 */     List<Icn1> list_Icn1 = query_Icn1.list();
/*     */     
/* 240 */     if (list_Icn1 != null && !list_Icn1.isEmpty()) {
/* 241 */       throw new AppException("璇ヤ汉鏈湀鍒氬仛杩囪鍙戯紝璇峰厛鍥為€€璁板彂锛屽啀浠庡緛缂撮€€淇濇ā鍧楀仛鎶垫墸锛?);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 246 */     Query query3 = HBUtil.getHBSession().createQuery("from Ac82 a where a.aac001=:aac001 and a.aae002=:aae002  and a.eae003='12' ");
/* 247 */     query3.setLong("aac001", aac001.longValue());
/* 248 */     query3.setLong("aae002", syscal.getPyym().longValue());
/* 249 */     if (!query3.list().isEmpty())
/*     */     {
/*     */       
/* 252 */       throw new AppException("璇ヤ汉鏈湀鏈変竴娆℃€цˉ鍙戦噾棰濓紝璇烽€€鍥炵ぞ淇濆洖閫€琛ュ彂涓氬姟锛?);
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
/* 268 */     BenefitTerminateDTO benefitTerminateDTO = new BenefitTerminateDTO();
/*     */     
/* 270 */     HBSession sess = HBUtil.getHBSession();
/*     */ 
/*     */ 
/*     */     
/* 274 */     String hql2 = null;
/* 275 */     hql2 = "from Icn2 ic where ic.id.aac001=:aac001 ";
/* 276 */     Query query2 = sess.createQuery(hql2);
/* 277 */     query2.setLong("aac001", benefitChangedDTO.getAac001().longValue());
/* 278 */     Icn2 icn2 = (Icn2)query2.uniqueResult();
/* 279 */     Double eic007 = Double.valueOf(0.0D);
/*     */ 
/*     */ 
/*     */     
/* 283 */     if (icn2.getEnc010().equals("0"))
/*     */     {
/*     */       
/* 286 */       if (benefitChangedDTO.getEac061().longValue() > DateUtil.getYM(icn2.getAic162()).intValue()) {
/* 287 */         calculatePsAccount(benefitChangedDTO.getAac001(), benefitChangedDTO.getAaz159(), benefitChangedDTO.getEac061());
/*     */         
/* 289 */         List<RetirePersonnelAccountDTO> list = ArchivesCommonBS.getRetirePersonnelAccount(benefitChangedDTO.getAaz159());
/* 290 */         if (list == null || list.isEmpty()) {
/* 291 */           throw new AppException("娌℃湁璇ヤ汉鍛樼殑鍩庝埂灞呮皯鍏昏€侀€€浼戣处鎴蜂俊鎭紒");
/*     */         }
/*     */         
/* 294 */         RetirePersonnelAccountDTO retirePersonnelAccountDTO = list.get(0);
/* 295 */         eic007 = Double.valueOf(Arith.round(Arith.sub(Arith.add(retirePersonnelAccountDTO.getAic200().doubleValue(), retirePersonnelAccountDTO.getAic201().doubleValue()), 
/* 296 */                 Arith.add(retirePersonnelAccountDTO.getAic340().doubleValue(), retirePersonnelAccountDTO.getAic202().doubleValue())), 2));
/* 297 */       } else if (benefitChangedDTO.getEac061().longValue() <= DateUtil.getYM(icn2.getAic162()).intValue()) {
/* 298 */         eic007 = icn2.getAic165();
/*     */       } 
/*     */     }
/* 301 */     benefitTerminateDTO.setEic007(eic007);
/*     */ 
/*     */     
/* 304 */     String hql3 = "from Ac67 a where a.aac001=:aac001 and a.eae003='12' ";
/* 305 */     Query query3 = sess.createQuery(hql3);
/* 306 */     query3.setLong("aac001", benefitChangedDTO.getAac001().longValue());
/* 307 */     Ac67 ac67 = (Ac67)query3.uniqueResult();
/* 308 */     if (ac67 != null) {
/* 309 */       benefitChangedDTO.setCc(ac67.getAae019());
/* 310 */       benefitTerminateDTO.setEic015(ac67.getAae019());
/* 311 */       benefitTerminateDTO.setEic007(Double.valueOf(benefitTerminateDTO.getEic007().doubleValue() + ac67.getAae019().doubleValue()));
/*     */     } 
/* 313 */     if (ac67 != null && 
/* 314 */       ac67.getAae019().doubleValue() < 0.0D) {
/* 315 */       throw new AppException("璇ヤ汉鍛樺湪绯荤粺涓湁娆犳锛岃鍥炲競绀句繚灞€缂存竻鍐嶅仛!");
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 320 */     Double money = Double.valueOf(0.0D);
/* 321 */     String hql_ac01 = null;
/* 322 */     hql_ac01 = "from Ac01 ic where ic.aac001=:aac001";
/* 323 */     Query queryac01 = sess.createQuery(hql_ac01);
/* 324 */     queryac01.setLong("aac001", benefitChangedDTO.getAac001().longValue());
/* 325 */     Ac01 ac01 = (Ac01)queryac01.uniqueResult();
/* 326 */     if (ac01 != null) {
/*     */       
/* 328 */       String aae135 = null;
/* 329 */       String aac003 = null;
/* 330 */       aae135 = ac01.getAae135();
/* 331 */       aac003 = ac01.getAac003();
/* 332 */       HBSession sesss = HBUtil.getHBSession();
/* 333 */       String hql_icn6 = null;
/*     */       
/* 335 */       StringBuffer sql9 = new StringBuffer();
/* 336 */       sql9.append("select ic.aae135 aae135  from Icn7 ic where ic.aac003='" + aac003 + "' and ic.aae135='" + aae135 + "'");
/* 337 */       HBSession sess9 = HBUtil.getHBSession();
/* 338 */       CommonQueryBS query9 = new CommonQueryBS();
/* 339 */       query9.setConnection(sess9.connection());
/* 340 */       query9.setQuerySQL(sql9.toString());
/* 341 */       Vector<?> vector9 = query9.query();
/* 342 */       Iterator<?> iterator9 = vector9.iterator();
/* 343 */       if (iterator9.hasNext()) {
/* 344 */         String hqlac60 = null;
/* 345 */         hqlac60 = "from Ac60 ic where ic.id.aac001=:aac001 and ic.id.eae003='12' and ic.aae116='0' ";
/* 346 */         Query queryac60 = sess.createQuery(hqlac60);
/* 347 */         queryac60.setLong("aac001", benefitChangedDTO.getAac001().longValue());
/* 348 */         Ac60 ac60 = (Ac60)queryac60.uniqueResult();
/* 349 */         Long eae007 = null;
/* 350 */         if (ac60 != null) {
/* 351 */           eae007 = ac60.getEae007();
/*     */         }
/*     */ 
/*     */ 
/*     */         
/* 356 */         HBSession session = HBUtil.getHBSession();
/* 357 */         CommonQueryBS query = new CommonQueryBS();
/* 358 */         query.setConnection(session.connection());
/* 359 */         String sql = "select min(a.eac064) aae002 from ac82 t,ac83  a  where t.eae003='12'  and t.aae145='11'  and a.eaz047=t.eaz047 and t.aac001=" + benefitChangedDTO.getAac001();
/* 360 */         query.setQuerySQL(sql);
/* 361 */         Vector<?> vector = query.query();
/* 362 */         Iterator<?> iterator = vector.iterator();
/* 363 */         Long aae002 = null;
/* 364 */         if (iterator.hasNext()) {
/* 365 */           while (iterator.hasNext()) {
/* 366 */             Acd8 dto = new Acd8();
/* 367 */             HashMap tmp = (HashMap)iterator.next();
/* 368 */             CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 369 */             aae002 = dto.getAae002();
/*     */           } 
/*     */         }
/* 372 */         if (eae007 != null && aae002 != null) {
/* 373 */           Long month = null;
/* 374 */           month = new Long(DateUtil.monthsBetween(eae007.intValue(), aae002.intValue()));
/* 375 */           if (month.longValue() != 0L) {
/* 376 */             CommonQueryBS query4 = new CommonQueryBS();
/* 377 */             query4.setConnection(session.connection());
/* 378 */             String sql4 = "select sum(t.aae019) aae019  from AC61 t  where t.aaa036 in ('120002','122507','122508','120003')  and t.aac001=" + benefitChangedDTO.getAac001();
/* 379 */             query4.setQuerySQL(sql4);
/* 380 */             Vector<?> vector4 = query4.query();
/* 381 */             Iterator<?> iterator4 = vector4.iterator();
/* 382 */             Double aae019 = null;
/* 383 */             if (iterator4.hasNext()) {
/* 384 */               while (iterator4.hasNext()) {
/* 385 */                 Ac61 dto4 = new Ac61();
/* 386 */                 HashMap tmp4 = (HashMap)iterator4.next();
/* 387 */                 CopyIgnoreProperty.copyHashMap(tmp4, dto4);
/* 388 */                 aae019 = dto4.getAae019();
/*     */               } 
/*     */             }
/* 391 */             if (aae019.doubleValue() != 0.0D && aae019 != null) {
/* 392 */               money = Double.valueOf(aae019.doubleValue() * month.longValue());
/*     */             }
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 400 */     Double money3 = calMoney(benefitChangedDTO.getAac001(), benefitChangedDTO.getEac061(), Long.valueOf(0L));
/*     */     
/* 402 */     Double money1 = Double.valueOf(0.0D);
/* 403 */     Double money2 = Double.valueOf(0.0D);
/* 404 */     money1 = Double.valueOf(Arith.round(money.doubleValue() * icn2.getAic167().doubleValue(), 2));
/* 405 */     money2 = Double.valueOf(Arith.round(money.doubleValue() - money1.doubleValue(), 2));
/* 406 */     Double eic007s = Double.valueOf(0.0D);
/* 407 */     Double eic006s = Double.valueOf(0.0D);
/* 408 */     Double eic007ss = Double.valueOf(0.0D);
/* 409 */     Double eic006ss = Double.valueOf(0.0D);
/* 410 */     Double eac046 = Double.valueOf(0.0D);
/* 411 */     eic007s = benefitTerminateDTO.getEic007();
/* 412 */     eic006s = Double.valueOf(benefitTerminateDTO.getEic007().doubleValue() * (1.0D - icn2.getAic167().doubleValue()));
/* 413 */     eic007ss = Double.valueOf(benefitTerminateDTO.getEic007().doubleValue() * icn2.getAic167().doubleValue() - money1.doubleValue());
/* 414 */     eic006ss = Double.valueOf(benefitTerminateDTO.getEic007().doubleValue() * (1.0D - icn2.getAic167().doubleValue()) - money2.doubleValue());
/* 415 */     eic006ss = Double.valueOf(Arith.sub(eic006ss.doubleValue(), money3.doubleValue()));
/* 416 */     eac046 = Double.valueOf(benefitTerminateDTO.getEic007().doubleValue() - money.doubleValue());
/* 417 */     eac046 = Double.valueOf(Arith.sub(eac046.doubleValue(), money3.doubleValue()));
/*     */     
/* 419 */     benefitTerminateDTO.setEic007(Double.valueOf(Arith.round(eic007ss.doubleValue(), 2)));
/* 420 */     benefitTerminateDTO.setEic006(Double.valueOf(Arith.round(eic006ss.doubleValue(), 2)));
/*     */     
/* 422 */     benefitTerminateDTO.setEac046(Double.valueOf(Arith.round(eac046.doubleValue(), 2)));
/*     */ 
/*     */     
/* 425 */     Double eic006sss = Double.valueOf(0.0D);
/* 426 */     Double eac046sss = Double.valueOf(0.0D);
/* 427 */     Double eic005sss = Double.valueOf(0.0D);
/* 428 */     CommonQueryBS query_ic02 = new CommonQueryBS();
/* 429 */     query_ic02.setConnection(sess.connection());
/* 430 */     query_ic02.setQuerySQL("select nvl(sum(decode(t.aaa036,'120002',t.aae019,'120003',t.aae019,'122507',t.aae019,'122508',t.aae019,0)),0) eic005sss ,nvl(sum(t.aae019),0)  eac046sss from AC83 t,ac82 a,aa17 b  where  t.eaz047=a.eaz047 and t.eac064>" + benefitChangedDTO.getEac061() + "  and  t.aaa036=b.aaa036  and b.eae003='12'  and a.eae003='12' and a.aac001=" + benefitChangedDTO.getAac001());
/* 431 */     Vector<?> vector_ic02 = query_ic02.query();
/* 432 */     Iterator<?> iterator_ic02 = vector_ic02.iterator();
/* 433 */     if (iterator_ic02.hasNext()) {
/* 434 */       HashMap obj = (HashMap)iterator_ic02.next();
/* 435 */       CopyIgnoreProperty.copyHashMap(obj, benefitTerminateDTO);
/*     */     } 
/*     */     
/* 438 */     if (icn2.getEnc010().equals("1")) {
/* 439 */       benefitTerminateDTO.setEic005sss(Double.valueOf(0.0D));
/* 440 */       benefitTerminateDTO.setEic006sss(benefitTerminateDTO.getEac046sss());
/* 441 */       benefitTerminateDTO.setEic006(Double.valueOf(0.0D));
/* 442 */       benefitTerminateDTO.setEic007(Double.valueOf(0.0D));
/* 443 */       benefitTerminateDTO.setEac046(Double.valueOf(0.0D));
/* 444 */     } else if (icn2.getEnc010().equals("0")) {
/* 445 */       benefitTerminateDTO.setEic006sss(Double.valueOf(Arith.round(Arith.sub(benefitTerminateDTO.getEac046sss().doubleValue(), benefitTerminateDTO.getEic005sss().doubleValue()), 2)));
/*     */     } else {
/* 447 */       throw new AppException("璇ヤ汉鍛樿韩浠芥湁閿?");
/*     */     } 
/*     */ 
/*     */     
/* 451 */     return benefitTerminateDTO;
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
/* 466 */     Connection conn = HBUtil.getHBSession().connection();
/*     */     
/*     */     try {
/* 469 */       CallableStatement proc = conn.prepareCall("{ call SBP_NTBAccount.P_CalculateRtAccount(?,?,?,?) }");
/* 470 */       proc.setLong(1, aac001.longValue());
/* 471 */       proc.setLong(2, aaz159.longValue());
/* 472 */       proc.setLong(3, eac061.longValue());
/* 473 */       proc.setString(4, "2");
/* 474 */       proc.execute();
/* 475 */     } catch (Exception e) {
/* 476 */       if (e instanceof AppException) {
/* 477 */         throw (AppException)e;
/*     */       }
/* 479 */       throw new AppException("閫€浼戜汉鍛樹釜浜鸿处鎴风粨鎭け璐?, e);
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
/* 496 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 498 */     String hql = "select distinct b.aaa036 from Ac82 a,Ac83 b where a.aac001=:aac001 and a.eaz047=b.eaz047 and b.eac064>:eac064 and b.aaa036 in (select t.aaa036 from Aa17 t where t.aae140='12')";
/*     */ 
/*     */ 
/*     */     
/* 502 */     Query query = sess.createQuery(hql);
/* 503 */     query.setLong("aac001", aac001.longValue());
/* 504 */     query.setLong("eac064", eac061.longValue());
/*     */     
/* 506 */     List<BenefitItemDTO> items = new ArrayList<BenefitItemDTO>();
/*     */     
/* 508 */     BenefitItemDTO dto = null;
/* 509 */     Iterator<?> iterator = query.iterate();
/* 510 */     while (iterator.hasNext()) {
/* 511 */       dto = new BenefitItemDTO();
/* 512 */       dto.setAaa036((String)iterator.next());
/* 513 */       items.add(dto);
/*     */     } 
/*     */     
/* 516 */     return items;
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
/* 527 */     SysCal syscal = new SysCal();
/* 528 */     super.save();
/*     */     
/* 530 */     HBSession sess = HBUtil.getHBSession();
/*     */ 
/*     */     
/* 533 */     Ict1 ict1 = new Ict1();
/* 534 */     BeanUtil.propertyCopy(this.benefitTerminateSaveDTO, ict1);
/* 535 */     ict1.setEic005(this.benefitTerminateSaveDTO.getEic007());
/* 536 */     ict1.setEic006(this.benefitTerminateSaveDTO.getEic006());
/*     */     
/* 538 */     ict1.setEic009(Double.valueOf(0.0D));
/* 539 */     ict1.setAic249(Double.valueOf(0.0D));
/* 540 */     sess.save(ict1);
/*     */ 
/*     */     
/* 543 */     Ac72 ac72 = new Ac72();
/* 544 */     BeanUtil.propertyCopy(this.benefitTerminateSaveDTO, ac72);
/* 545 */     sess.save(ac72);
/*     */     
/* 547 */     Ac73Id id = null;
/* 548 */     Ac73 ac73 = null;
/*     */ 
/*     */     
/* 551 */     if (this.benefitTerminateSaveDTO.getEic015().doubleValue() != 0.0D) {
/* 552 */       id = new Ac73Id();
/* 553 */       id.setAaz308(this.benefitTerminateSaveDTO.getAaz308());
/* 554 */       id.setAaa036("120003");
/* 555 */       ac73 = new Ac73();
/* 556 */       ac73.setId(id);
/* 557 */       double eic015 = Arith.round(Arith.mul(this.benefitTerminateSaveDTO.getEic015().doubleValue(), -1.0D), 2);
/* 558 */       ac73.setAae019(Double.valueOf(eic015));
/* 559 */       sess.save(ac73);
/*     */     } 
/*     */     
/* 562 */     if (this.benefitTerminateSaveDTO.getEic007().doubleValue() != 0.0D) {
/* 563 */       id = new Ac73Id();
/* 564 */       id.setAaz308(this.benefitTerminateSaveDTO.getAaz308());
/* 565 */       id.setAaa036("120004");
/* 566 */       ac73 = new Ac73();
/* 567 */       ac73.setId(id);
/* 568 */       ac73.setAae019(this.benefitTerminateSaveDTO.getEic007());
/* 569 */       sess.save(ac73);
/*     */     } 
/*     */     
/* 572 */     Ic06 ic06 = new Ic06();
/* 573 */     CopyIgnoreProperty.copy(this.benefitTerminateSaveDTO, ic06);
/* 574 */     ic06.setEic023("16");
/* 575 */     ic06.setAae042(syscal.getPyym());
/* 576 */     ic06.setAaz308(this.benefitTerminateSaveDTO.getAaz308s());
/* 577 */     sess.save(ic06);
/*     */     
/* 579 */     Ac72 ac72s = new Ac72();
/* 580 */     BeanUtil.propertyCopy(this.item, ac72s);
/* 581 */     ac72s.setAaz308(this.item.getAaz308());
/* 582 */     sess.save(ac72s);
/*     */ 
/*     */     
/* 585 */     for (int i = 0; i < this.ac73ItemLst.size(); i++) {
/* 586 */       Ac73 ac73s = new Ac73();
/* 587 */       Ac73Id ac73Id = new Ac73Id();
/* 588 */       ac73Id.setAaa036(((BenefitConfirmItemDTO)this.ac73ItemLst.get(i)).getAaa036());
/* 589 */       ac73Id.setAaz308(this.benefitTerminateSaveDTO.getAaz308s());
/* 590 */       ac73s.setAae019(((BenefitConfirmItemDTO)this.ac73ItemLst.get(i)).getAae019());
/* 591 */       ac73s.setId(ac73Id);
/* 592 */       sess.save(ac73s);
/*     */     } 
/*     */ 
/*     */     
/* 596 */     if (this.benefitTerminateSaveDTO.getEic006().doubleValue() + this.benefitTerminateSaveDTO.getEic007().doubleValue() != 0.0D) {
/*     */       
/* 598 */       Ac38 ac38 = new Ac38();
/* 599 */       BeanUtil.propertyCopy(this.benefitTerminateSaveDTO, ac38);
/* 600 */       ac38.setAaa121("T20022");
/* 601 */       ac38.setEac070("2");
/* 602 */       ac38.setAae002(syscal.getPyym());
/* 603 */       ac38.setAae020(this.benefitTerminateSaveDTO.getEic006());
/* 604 */       ac38.setAae022(this.benefitTerminateSaveDTO.getEic007());
/* 605 */       ac38.setAae078("0");
/* 606 */       ac38.setAaz308(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ308"))));
/* 607 */       ac38.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 608 */       ac38.setAae036(HBUtil.getSysdate());
/* 609 */       ac38.setEaz035(new Long(0L));
/* 610 */       sess.save(ac38);
/*     */     } 
/*     */ 
/*     */     
/* 614 */     Ac38 ac38s = new Ac38();
/* 615 */     BeanUtil.propertyCopy(this.benefitTerminateSaveDTO, ac38s);
/* 616 */     ac38s.setAaa121("T20025");
/* 617 */     ac38s.setEac070("2");
/* 618 */     ac38s.setAae002(syscal.getPyym());
/* 619 */     ac38s.setAae020(this.benefitTerminateSaveDTO.getEic006sss());
/* 620 */     ac38s.setAae022(this.benefitTerminateSaveDTO.getEic005sss());
/* 621 */     ac38s.setAae078("0");
/* 622 */     ac38s.setAaz308(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ308"))));
/* 623 */     ac38s.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 624 */     ac38s.setAae036(HBUtil.getSysdate());
/* 625 */     ac38s.setEaz035(new Long(0L));
/* 626 */     sess.save(ac38s);
/*     */ 
/*     */     
/* 629 */     sess.flush();
/*     */ 
/*     */ 
/*     */     
/* 633 */     return null;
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
/* 644 */     super.load(aaz308);
/*     */     
/* 646 */     HBSession sess = HBUtil.getHBSession();
/* 647 */     Ict1 ict1 = (Ict1)sess.load(Ict1.class, aaz308);
/* 648 */     Ac72 ac72 = (Ac72)sess.load(Ac72.class, aaz308);
/* 649 */     this.benefitTerminateSaveDTO = new BenefitTerminateDTO();
/* 650 */     BeanUtil.propertyCopy(ict1, this.benefitTerminateSaveDTO);
/* 651 */     BeanUtil.propertyCopy(ac72, this.benefitTerminateSaveDTO);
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
/* 663 */     super.audit();
/*     */     
/* 665 */     jbbenefitonline221BS bs = new jbbenefitonline221BS();
/* 666 */     bs.endinsure(getBenefitChangeDTO().getAac001());
/*     */ 
/*     */     
/* 669 */     calMoney(getBenefitChangeDTO().getAac001(), getBenefitChangeDTO().getEac061(), getBenefitChangeDTO().getAaz308());
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateac38(Long aaz002) throws AppException {
/* 674 */     SysCal syscal = new SysCal();
/* 675 */     HBSession sess = HBUtil.getHBSession();
/*     */ 
/*     */     
/* 678 */     String hql2 = "from Ic06 a where a.aaz002=:aaz002";
/* 679 */     Query query2 = sess.createQuery(hql2);
/* 680 */     query2.setLong("aaz002", aaz002.longValue());
/* 681 */     Ic06 ic06 = (Ic06)query2.uniqueResult();
/*     */ 
/*     */     
/* 684 */     String hql11 = "from Ac38 t where t.aac001=:aac001 and t.aaa121='T20025' ";
/* 685 */     Query query11 = sess.createQuery(hql11);
/* 686 */     query11.setLong("aac001", ic06.getAac001().longValue());
/* 687 */     Ac38 ac38s = (Ac38)query11.uniqueResult();
/*     */ 
/*     */     
/* 690 */     String hql_Ad11 = "from Ad11 a where a.aac001=:aac001 and a.aaa121='T20025' ";
/* 691 */     Query query_Ad11 = sess.createQuery(hql_Ad11);
/* 692 */     query_Ad11.setLong("aac001", ic06.getAac001().longValue());
/* 693 */     Ad11 ad11 = (Ad11)query_Ad11.uniqueResult();
/* 694 */     if (ad11 != null && 
/* 695 */       ad11.getEad001() != null) {
/* 696 */       ac38s.setEad001(ad11.getEad001());
/*     */     }
/*     */ 
/*     */     
/* 700 */     sess.update(ac38s);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Double calMoney(Long aac001, Long eae008, Long aaz308) {
/* 710 */     Double aae019 = new Double(0.0D);
/* 711 */     HBSession sess = HBUtil.getHBSession();
/* 712 */     Ict5 ict5 = (Ict5)sess.createQuery("from Ict5 where aac001=" + aac001).uniqueResult();
/* 713 */     if (ict5 != null) {
/* 714 */       Long between = new Long(DateUtil.monthsBetween(ict5.getEae007().intValue(), eae008.intValue() + 1));
/* 715 */       if (between != null && between.intValue() < 0) {
/* 716 */         between = Long.valueOf(0L);
/*     */       }
/* 718 */       aae019 = Double.valueOf(Arith.sub(ict5.getAae019().doubleValue(), Arith.mul(ict5.getEnc003().doubleValue(), between.longValue())));
/* 719 */       if (aae019.doubleValue() < 0.0D) {
/* 720 */         aae019 = Double.valueOf(0.0D);
/*     */       }
/* 722 */       if (aaz308 != null && aaz308.intValue() != 0) {
/* 723 */         ict5.setAaz308(aaz308);
/* 724 */         ict5.setEae008(eae008);
/* 725 */         ict5.setEac046(aae019);
/* 726 */         ict5.setEac062(between);
/* 727 */         sess.update(ict5);
/*     */       } 
/*     */     } 
/* 730 */     return aae019;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\suburbiamgmt\bs\RetireBenefitTerminate1BS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
