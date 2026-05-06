/*     */ package WEB.com.insigma.siis.local.business.suburbiamgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.print.PrintManager;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.YearPolicyParaBS;
/*     */ import com.insigma.siis.local.business.common.entity.Aa02;
/*     */ import com.insigma.siis.local.business.common.entity.Aa03;
/*     */ import com.insigma.siis.local.business.common.entity.Aa10;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.entity.Adb4s;
/*     */ import com.insigma.siis.local.business.finance.entity.Adf2;
/*     */ import com.insigma.siis.local.business.finance.entity.Adf3;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ab10;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac43;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.JuBaoCollectInfoDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.JuBaoDeferredApplyDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.JuBaoDeferredcontrApplyDTO;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.SQLException;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ import org.hibernate.SQLQuery;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class JuBaoDeferredcontrApplyBS
/*     */   extends BSSupport
/*     */ {
/*     */   public String PaymentOver15Years(Long aac001) throws AppException {
/*  46 */     HBSession sess = HBUtil.getHBSession();
/*  47 */     Query query = sess.createQuery("from Ac02 a where a.aac001=:aac001 and a.aae140='12' and a.aac033>=20140701").setLong("aac001", aac001.longValue());
/*  48 */     List<Ac02> list = query.list();
/*     */     
/*  50 */     if (list.size() == 1) {
/*  51 */       return "1";
/*     */     }
/*  53 */     return "0";
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void checkPersonStatus(Long aac001) throws AppException {
/*  63 */     HBSession sess = HBUtil.getHBSession();
/*  64 */     Ac01 ac01 = (Ac01)sess.load(Ac01.class, aac001);
/*  65 */     if (ac01.getEac068() != null && (ac01.getEac068().equals("9") || ac01.getEac068().equals("11") || 
/*  66 */       ac01.getEac068().equals("12") || ac01.getEac068().equals("13"))) {
/*  67 */       throw new AppException("璇ヤ汉鍛樹负鐗规畩浜哄憳锛屼笉鍏佽鍦ㄦ杩涜鎿嶄綔锛?);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*  72 */     SQLQuery sQLQuery = sess.createSQLQuery("select a.bac150 from Bc15 a where a.aac147=:aac147");
/*  73 */     sQLQuery.setString("aac147", ac01.getAae135());
/*  74 */     if (sQLQuery.uniqueResult() == null || sQLQuery.uniqueResult().equals(""))
/*     */     {
/*     */       
/*  77 */       if (ac01.getAac006().longValue() <= 19491231L) {
/*  78 */         throw new AppException("璇ヤ汉鍛樺凡瓒呰繃閫€浼戝勾榫勪笉鑳借ˉ缂达紒");
/*     */       }
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String checkPersonNowCollect(Long aac001) throws AppException {
/*  90 */     HBSession sess = HBUtil.getHBSession();
/*  91 */     Query query = sess.createQuery("from Ac43 a where a.aac001=:aac001 and a.aae140='12' and substr(a.aae003,0,4)=to_char(sysdate,'yyyy') and a.aaa115='1' and a.eac002='0' and a.aae017='0'").setLong("aac001", aac001.longValue());
/*  92 */     List<Ac43> list = query.list();
/*     */     
/*  94 */     if (list.size() == 1) {
/*  95 */       return "1";
/*     */     }
/*  97 */     return "0";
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
/*     */   public void checkBujiao(Long aac001) throws AppException {
/* 109 */     HBSession sess = HBUtil.getHBSession();
/* 110 */     Query query = sess.createQuery("from Ac43 a where a.aac001=:aac001 and a.aae140='12' and substr(a.aae003,0,4)=to_char(sysdate,'yyyy') and a.aaa115='1' and a.aae017='0'").setLong("aac001", aac001.longValue());
/* 111 */     List<Ac43> list = query.list();
/*     */     
/* 113 */     if (list.size() == 0) {
/* 114 */       Ac01 ac01 = (Ac01)HBUtil.getHBSession().load(Ac01.class, aac001);
/* 115 */       if (ac01.getAac006().longValue() + 600000L <= DateUtil.sysDateToNum().longValue()) {
/* 116 */         throw new AppException("瓒呰繃60鍛ㄥ瞾浜哄憳锛屽綋骞存湭缂磋垂锛屼笉鍏佽琛ョ即锛?);
/*     */       }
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
/*     */   public Long getInsureInfo(Long aac001) throws AppException {
/* 129 */     HBSession sess = HBUtil.getHBSession();
/* 130 */     Query query = sess.createQuery("from Ac02 a where a.aac001=:aac001 and a.aae140='12' and a.eac070='0' and a.aac008='1'");
/* 131 */     query.setLong("aac001", aac001.longValue());
/* 132 */     List<Ac02> list = query.list();
/* 133 */     if (list.size() < 1) {
/* 134 */       throw new AppException("璇ヤ汉鍛樻病鏈夋甯稿弬淇濈殑灞呬繚闄╃锛?);
/*     */     }
/* 136 */     if (list.size() > 1) {
/* 137 */       throw new AppException("璇ヤ汉鍛樻湁澶氭潯姝ｅ父鍙備繚鐨勫眳淇濋櫓绉嶏紒");
/*     */     }
/* 139 */     return ((Ac02)list.get(0)).getAaz159();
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
/*     */   public JuBaoDeferredApplyDTO queryCollectInfo(Long aac001, Long aaz159) throws AppException {
/* 151 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 153 */     Query query = sess.createQuery("from Ac43 a where a.aae140='12' and a.aae017='0' and a.eac002='0' and a.aac001=:aac001 and a.aaz159=:aaz159 order by a.aae003 asc");
/* 154 */     query.setLong("aac001", aac001.longValue());
/* 155 */     query.setLong("aaz159", aaz159.longValue());
/* 156 */     List<Ac43> listAc43 = query.list();
/* 157 */     List<JuBaoCollectInfoDTO> CollectInfolist = new ArrayList<JuBaoCollectInfoDTO>();
/* 158 */     Long eac003 = Long.valueOf(0L);
/* 159 */     Long start = Long.valueOf(0L);
/* 160 */     if (listAc43.size() == 0) {
/* 161 */       start = Long.valueOf(2010L);
/*     */     } else {
/* 163 */       start = Long.valueOf(((Ac43)listAc43.get(0)).getAae003().longValue() / 100L);
/*     */     } 
/*     */     
/* 166 */     for (Ac43 i : listAc43) {
/* 167 */       JuBaoCollectInfoDTO dto = new JuBaoCollectInfoDTO();
/* 168 */       eac003 = Long.valueOf(eac003.longValue() + i.getEac003().longValue());
/* 169 */       BeanUtil.propertyCopy(i, dto);
/* 170 */       dto.setAae001(Long.valueOf(i.getAae003().longValue() / 100L));
/* 171 */       dto.setEac003(Long.valueOf(dto.getEac003().longValue() / 12L));
/* 172 */       CollectInfolist.add(dto);
/*     */     } 
/*     */     
/* 175 */     query = sess.createQuery("from Ac20 a where a.aaz159=:aaz159 and a.aac001=:aac001 and a.aae140='12' order by a.aaz157 desc");
/* 176 */     query.setLong("aac001", aac001.longValue());
/* 177 */     query.setLong("aaz159", aaz159.longValue());
/* 178 */     if (query.list().size() < 1) {
/* 179 */       throw new AppException("璇ヤ汉鍛樺眳淇濆弬淇濅俊鎭湁璇紒");
/*     */     }
/* 181 */     Ac20 ac20 = query.list().get(0);
/* 182 */     query = sess.createQuery("from Aa10 a where a.aaa100='EAA022' and a.aae100='1' and a.aaa105=:aaa105").setString("aaa105", ac20.getAaz289().toString());
/* 183 */     if (query.list().size() != 1) {
/* 184 */       throw new AppException("鑾峰彇浜哄憳灞呬繚寰佺即瑙勫垯鏈夎锛?);
/*     */     }
/* 186 */     Aa10 aa10 = query.list().get(0);
/*     */ 
/*     */     
/* 189 */     YearPolicyParaBS parabs = new YearPolicyParaBS();
/* 190 */     Double aic020 = Double.valueOf(parabs.getYearPolicyPara(aa10.getAaa102(), Long.valueOf(DateUtil.sysDateToNum().longValue() / 100L)));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 208 */     query = sess.createQuery("From Aa03 b Where b.eaa024='12' And b.aae001<=to_char(Sysdate,'yyyy')-1 And b.aae001>=2010 and b.aae001 not in (select substr(a.aae003,0,4) from Ac43 a where a.aae140='12' and a.aae017='0' and a.eac002='0' and a.aac001=:aac001 and a.aaz159=:aaz159) order by b.aae001 asc");
/*     */ 
/*     */     
/* 211 */     query.setLong("aac001", aac001.longValue());
/* 212 */     query.setLong("aaz159", aaz159.longValue());
/* 213 */     List<Aa03> listAa03 = query.list();
/* 214 */     List<JuBaoDeferredcontrApplyDTO> DeferredInfolist = new ArrayList<JuBaoDeferredcontrApplyDTO>();
/* 215 */     for (Aa03 i : listAa03) {
/* 216 */       JuBaoDeferredcontrApplyDTO dto = new JuBaoDeferredcontrApplyDTO();
/* 217 */       dto.setAae001(i.getAae001());
/* 218 */       dto.setAaa115("8");
/* 219 */       dto.setEac003(Long.valueOf(1L));
/* 220 */       dto.setAic020(aic020);
/* 221 */       DeferredInfolist.add(dto);
/* 222 */       eac003 = Long.valueOf(eac003.longValue() + 12L);
/*     */     } 
/*     */     
/* 225 */     if (eac003.longValue() < 180L) {
/* 226 */       Ac01 ac01 = (Ac01)sess.load(Ac01.class, aac001);
/* 227 */       if (ac01.getAac006().longValue() / 10000L + 60L <= DateUtil.sysDateToNum().longValue() / 10000L && ac01.getAac006().longValue() >= 19500101L) {
/*     */ 
/*     */         
/* 230 */         JuBaoDeferredcontrApplyDTO dto = new JuBaoDeferredcontrApplyDTO();
/* 231 */         dto.setAaa115("4");
/* 232 */         if (start.longValue() > 2010L) {
/* 233 */           start = Long.valueOf(2009L);
/* 234 */           dto.setAae001(Long.valueOf(start.longValue() - 1L));
/*     */         } else {
/* 236 */           dto.setAae001(Long.valueOf(start.longValue() - 1L));
/*     */         } 
/* 238 */         dto.setEac003(Long.valueOf((180L - eac003.longValue()) / 12L));
/* 239 */         dto.setAic020(aic020);
/* 240 */         DeferredInfolist.add(dto);
/*     */       } else {
/*     */         
/* 243 */         SQLQuery sQLQuery = sess.createSQLQuery("select a.bac150 from Bc15 a where a.aac147=:aac147");
/* 244 */         sQLQuery.setString("aac147", ac01.getAae135());
/* 245 */         if (sQLQuery.list().size() > 0) {
/* 246 */           JuBaoDeferredcontrApplyDTO dto = new JuBaoDeferredcontrApplyDTO();
/* 247 */           dto.setAaa115("4");
/* 248 */           if (start.longValue() > 2010L) {
/* 249 */             start = Long.valueOf(2009L);
/* 250 */             dto.setAae001(Long.valueOf(start.longValue() - 1L));
/*     */           } else {
/* 252 */             dto.setAae001(Long.valueOf(start.longValue() - 1L));
/*     */           } 
/* 254 */           dto.setEac003(Long.valueOf((180L - eac003.longValue()) / 12L));
/* 255 */           dto.setAic020(aic020);
/* 256 */           DeferredInfolist.add(dto);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 264 */     JuBaoDeferredApplyDTO deferredDTO = new JuBaoDeferredApplyDTO();
/* 265 */     deferredDTO.setGrid1(DeferredInfolist);
/* 266 */     deferredDTO.setGrid2(CollectInfolist);
/* 267 */     return deferredDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public JuBaoDeferredApplyDTO queryCollectInfo2(Long aac001, Long aaz159) throws AppException {
/* 278 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 280 */     Query query = sess.createQuery("from Ac43 a where a.aae140='12' and  ( A.AAA121 IS NULL or  A.AAA121 <> 'A20992') and ( A.AAA121 IS NULL or  A.AAA121 <> 'A20999') and a.aae017='0' and a.eac002='0' and a.aac001=:aac001 and a.aaz159=:aaz159 order by a.aae003 asc");
/* 281 */     query.setLong("aac001", aac001.longValue());
/* 282 */     query.setLong("aaz159", aaz159.longValue());
/* 283 */     List<Ac43> listAc43 = query.list();
/* 284 */     List<JuBaoCollectInfoDTO> CollectInfolist = new ArrayList<JuBaoCollectInfoDTO>();
/* 285 */     Long eac003 = Long.valueOf(0L);
/* 286 */     Long start = Long.valueOf(0L);
/* 287 */     if (listAc43.size() == 0) {
/* 288 */       start = Long.valueOf(2010L);
/*     */     } else {
/* 290 */       start = Long.valueOf(((Ac43)listAc43.get(0)).getAae003().longValue() / 100L);
/*     */     } 
/*     */     
/* 293 */     for (Ac43 i : listAc43) {
/*     */       
/* 295 */       JuBaoCollectInfoDTO dto = new JuBaoCollectInfoDTO();
/* 296 */       eac003 = Long.valueOf(eac003.longValue() + i.getEac003().longValue());
/* 297 */       BeanUtil.propertyCopy(i, dto);
/* 298 */       dto.setAae001(Long.valueOf(i.getAae003().longValue() / 100L));
/* 299 */       dto.setEac003(Long.valueOf(dto.getEac003().longValue() / 12L));
/* 300 */       if (i.getAaz001() != null && i.getAaz001().longValue() == 43018L) {
/* 301 */         eac003 = Long.valueOf(eac003.longValue() - i.getEac003().longValue());
/*     */       }
/* 303 */       CollectInfolist.add(dto);
/*     */     } 
/*     */     
/* 306 */     query = sess.createQuery("from Ac20 a where a.aaz159=:aaz159 and a.aac001=:aac001 and a.aae140='12' order by a.aaz157 desc");
/* 307 */     query.setLong("aac001", aac001.longValue());
/* 308 */     query.setLong("aaz159", aaz159.longValue());
/* 309 */     if (query.list().size() < 1) {
/* 310 */       throw new AppException("璇ヤ汉鍛樺眳淇濆弬淇濅俊鎭湁璇紒");
/*     */     }
/* 312 */     Ac20 ac20 = query.list().get(0);
/* 313 */     query = sess.createQuery("from Aa10 a where a.aaa100='EAA022' and a.aae100='1' and a.aaa105=:aaa105").setString("aaa105", ac20.getAaz289().toString());
/* 314 */     if (query.list().size() != 1) {
/* 315 */       throw new AppException("鑾峰彇浜哄憳灞呬繚寰佺即瑙勫垯鏈夎锛?);
/*     */     }
/* 317 */     Aa10 aa10 = query.list().get(0);
/*     */ 
/*     */     
/* 320 */     YearPolicyParaBS parabs = new YearPolicyParaBS();
/* 321 */     Double aic020 = Double.valueOf(parabs.getYearPolicyPara(aa10.getAaa102(), Long.valueOf(DateUtil.sysDateToNum().longValue() / 100L)));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 339 */     query = sess.createQuery("From Aa03 b Where b.eaa024='12' And b.aae001<=to_char(Sysdate,'yyyy')-1 And b.aae001>=2010 and b.aae001 not in (select substr(a.aae003,0,4) from Ac43 a where a.aae140='12' and a.aae017='0' and a.eac002='0' and a.aac001=:aac001 and a.aaz159=:aaz159) order by b.aae001 asc");
/*     */ 
/*     */     
/* 342 */     query.setLong("aac001", aac001.longValue());
/* 343 */     query.setLong("aaz159", aaz159.longValue());
/* 344 */     List<Aa03> listAa03 = query.list();
/* 345 */     List<JuBaoDeferredcontrApplyDTO> DeferredInfolist = new ArrayList<JuBaoDeferredcontrApplyDTO>();
/* 346 */     for (Aa03 i : listAa03) {
/* 347 */       JuBaoDeferredcontrApplyDTO dto = new JuBaoDeferredcontrApplyDTO();
/* 348 */       dto.setAae001(i.getAae001());
/* 349 */       dto.setAaa115("8");
/* 350 */       dto.setEac003(Long.valueOf(1L));
/* 351 */       dto.setAic020(aic020);
/* 352 */       DeferredInfolist.add(dto);
/* 353 */       eac003 = Long.valueOf(eac003.longValue() + 12L);
/*     */     } 
/*     */     
/* 356 */     if (eac003.longValue() < 180L) {
/* 357 */       Ac01 ac01 = (Ac01)sess.load(Ac01.class, aac001);
/* 358 */       if (ac01.getAac006().longValue() / 10000L + 60L <= DateUtil.sysDateToNum().longValue() / 10000L && ac01.getAac006().longValue() >= 19500101L) {
/*     */ 
/*     */         
/* 361 */         JuBaoDeferredcontrApplyDTO dto = new JuBaoDeferredcontrApplyDTO();
/* 362 */         dto.setAaa115("4");
/* 363 */         if (start.longValue() > 2010L) {
/* 364 */           start = Long.valueOf(2009L);
/* 365 */           dto.setAae001(Long.valueOf(start.longValue() - 1L));
/*     */         } else {
/* 367 */           dto.setAae001(Long.valueOf(start.longValue() - 1L));
/*     */         } 
/* 369 */         dto.setEac003(Long.valueOf((180L - eac003.longValue()) / 12L));
/* 370 */         dto.setAic020(aic020);
/* 371 */         DeferredInfolist.add(dto);
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 376 */     JuBaoDeferredApplyDTO deferredDTO = new JuBaoDeferredApplyDTO();
/* 377 */     deferredDTO.setGrid1(DeferredInfolist);
/* 378 */     deferredDTO.setGrid2(CollectInfolist);
/* 379 */     return deferredDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long checkPersonCollect(Long aac001, Long aaz159) throws AppException {
/* 388 */     HBSession sess = HBUtil.getHBSession();
/* 389 */     Query query = sess.createQuery("from Ac43 a where a.aae140='12' and substr(a.aae003,0,4)=2009 and a.aae017='0' and a.aac001=:aac001 and a.aaz159=:aaz159");
/* 390 */     query.setLong("aac001", aac001.longValue());
/* 391 */     query.setLong("aaz159", aaz159.longValue());
/* 392 */     if (query.list().size() > 0) {
/* 393 */       return Long.valueOf(2009L);
/*     */     }
/* 395 */     return Long.valueOf(0L);
/*     */   }
/*     */ 
/*     */   
/*     */   public Long save(List<JuBaoDeferredcontrApplyDTO> list, Long aac001, Long aaz159, Long aaz002, Long aae003) throws AppException {
/* 400 */     HBSession sess = HBUtil.getHBSession();
/* 401 */     Query query = sess.createQuery("from Ac20 a where a.aac001=:aac001 and a.aaz159=:aaz159 and a.aae140='12' order by a.aaz157 desc");
/* 402 */     query.setLong("aac001", aac001.longValue());
/* 403 */     query.setLong("aaz159", aaz159.longValue());
/* 404 */     if (query.list().size() < 1) {
/* 405 */       throw new AppException("鏈壘鍒颁汉鍛樺弬淇濅俊鎭紒");
/*     */     }
/* 407 */     Ac20 ac20 = new Ac20();
/* 408 */     ac20 = query.list().get(0);
/*     */     
/* 410 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "AC43");
/* 411 */     Long eaz035 = Long.valueOf(HBUtil.getSequence("SQ_EAZ035"));
/* 412 */     Ac01 ac01 = (Ac01)sess.load(Ac01.class, aac001);
/*     */     
/* 414 */     Query query_aa02 = sess.createQuery("from Aa02 a where eaa022 = '1783' ");
/* 415 */     List<Aa02> aa02Lst = query_aa02.list();
/* 416 */     Aa02 aa02 = new Aa02();
/* 417 */     if (aa02Lst.size() > 0) {
/* 418 */       aa02 = aa02Lst.get(0);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 424 */     for (JuBaoDeferredcontrApplyDTO dto : list) {
/* 425 */       Ac43 ac43 = new Ac43();
/* 426 */       Long aaz223 = Long.valueOf(HBUtil.getSequence("SQ_AAZ223"));
/* 427 */       ac43.setAaz223(aaz223);
/* 428 */       ac43.setEaz058(Long.valueOf(0L));
/* 429 */       ac43.setEaz035(eaz035);
/* 430 */       ac43.setAaa027("330400");
/* 431 */       ac43.setAae002(Long.valueOf(DateUtil.sysDateToNum().longValue() / 100L));
/* 432 */       ac43.setAae003(Long.valueOf(dto.getAae001().longValue() * 100L + 1L));
/* 433 */       ac43.setAaa115(dto.getAaa115());
/* 434 */       ac43.setAab033("3");
/* 435 */       ac43.setAac001(aac001);
/* 436 */       ac43.setAaz001(ac20.getAaz001());
/* 437 */       ac43.setAae140("12");
/* 438 */       ac43.setEac002("0");
/* 439 */       ac43.setEac003(Long.valueOf(dto.getEac003().longValue() * 12L));
/* 440 */       ac43.setAic020(dto.getAic020());
/* 441 */       ac43.setAae020(Double.valueOf(0.0D));
/* 442 */       ac43.setAae021(Double.valueOf(0.0D));
/* 443 */       ac43.setAae022(dto.getAae022());
/* 444 */       ac43.setAae023(dto.getAae022());
/*     */       
/* 446 */       ac43.setAae024(Double.valueOf(0.0D));
/* 447 */       ac43.setAae025(Double.valueOf(0.0D));
/* 448 */       ac43.setAae026(Double.valueOf(0.0D));
/* 449 */       ac43.setAae027(Double.valueOf(0.0D));
/* 450 */       ac43.setAae028(Double.valueOf(0.0D));
/* 451 */       ac43.setAae029(Double.valueOf(0.0D));
/*     */       
/* 453 */       ac43.setAae058(dto.getAae022());
/* 454 */       ac43.setEac066(ac01.getEac068());
/* 455 */       ac43.setAac013(ac20.getAac013());
/* 456 */       ac43.setAaz157(ac20.getAaz157());
/* 457 */       ac43.setAaz159(ac20.getAaz159());
/* 458 */       ac43.setAaz289(ac20.getAaz289());
/* 459 */       ac43.setAae017("0");
/* 460 */       ac43.setEzd001("00");
/* 461 */       ac43.setAaz308(aaz308);
/* 462 */       ac43.setAae078("0");
/* 463 */       ac43.setAaa121("T20092");
/* 464 */       if (aa02Lst.size() > 0) {
/* 465 */         aa02 = aa02Lst.get(0);
/* 466 */         if (ac20.getAaz289().doubleValue() == aa02.getEaa023().doubleValue()) {
/* 467 */           ac43.setAae078("1");
/* 468 */           ac43.setAae079((new SysCal()).getSysdate());
/*     */         } 
/*     */       } 
/* 471 */       sess.save(ac43);
/*     */ 
/*     */       
/* 474 */       if (!dto.getAaa115().equals("8")) {
/*     */ 
/*     */         
/* 477 */         query = sess.createQuery("from Ac20 a where a.aac001=:aac001 and a.aae140='17' order by a.aaz157 desc");
/* 478 */         query.setLong("aac001", aac001.longValue());
/* 479 */         if (query.list().size() < 1) {
/* 480 */           throw new AppException("鏈壘鍒颁汉鍛樺弬淇濅俊鎭紒");
/*     */         }
/* 482 */         Ac20 ac201 = query.list().get(0);
/*     */         
/* 484 */         ac43 = new Ac43();
/* 485 */         aaz223 = Long.valueOf(HBUtil.getSequence("SQ_AAZ223"));
/* 486 */         ac43.setAaz223(aaz223);
/* 487 */         ac43.setEaz058(Long.valueOf(0L));
/* 488 */         ac43.setEaz035(eaz035);
/* 489 */         ac43.setAaa027("330400");
/* 490 */         ac43.setAae002(Long.valueOf(DateUtil.sysDateToNum().longValue() / 100L));
/* 491 */         ac43.setAae003(Long.valueOf(dto.getAae001().longValue() * 100L + 1L));
/* 492 */         ac43.setAaa115(dto.getAaa115());
/* 493 */         ac43.setAab033("3");
/* 494 */         ac43.setAac001(aac001);
/* 495 */         ac43.setAaz001(ac20.getAaz001());
/* 496 */         ac43.setAae140("17");
/* 497 */         ac43.setEac002("0");
/* 498 */         ac43.setEac003(Long.valueOf(dto.getEac003().longValue() * 12L));
/* 499 */         ac43.setAic020(dto.getAic020());
/* 500 */         ac43.setAae020(Double.valueOf(0.0D));
/* 501 */         ac43.setAae021(Double.valueOf(0.0D));
/* 502 */         ac43.setAae022(Double.valueOf(0.0D));
/* 503 */         ac43.setAae023(dto.getAae024());
/* 504 */         ac43.setAae024(Double.valueOf(0.0D));
/* 505 */         ac43.setAae025(Double.valueOf(0.0D));
/* 506 */         ac43.setAae026(Double.valueOf(0.0D));
/* 507 */         ac43.setAae027(Double.valueOf(0.0D));
/* 508 */         ac43.setAae028(Double.valueOf(0.0D));
/* 509 */         ac43.setAae029(Double.valueOf(0.0D));
/* 510 */         ac43.setAae058(dto.getAae024());
/* 511 */         ac43.setEac066(ac01.getEac068());
/* 512 */         ac43.setAac013(ac201.getAac013());
/* 513 */         ac43.setAaz157(ac201.getAaz157());
/* 514 */         ac43.setAaz159(ac201.getAaz159());
/* 515 */         ac43.setAaz289(ac201.getAaz289());
/* 516 */         ac43.setAae017("0");
/* 517 */         ac43.setEzd001("00");
/* 518 */         ac43.setAaz308(aaz308);
/* 519 */         ac43.setAae078("0");
/* 520 */         ac43.setAaa121("T20092");
/* 521 */         if (aa02Lst.size() > 0) {
/* 522 */           aa02 = aa02Lst.get(0);
/* 523 */           if (ac20.getAaz289().doubleValue() == aa02.getEaa023().doubleValue()) {
/* 524 */             ac43.setAae078("1");
/* 525 */             ac43.setAae079((new SysCal()).getSysdate());
/*     */           } 
/*     */         } 
/* 528 */         sess.save(ac43);
/*     */         
/*     */         continue;
/*     */       } 
/*     */       
/* 533 */       query = sess.createQuery("from Ac20 a where a.aac001=:aac001 and a.aae140='17' order by a.aaz157 desc");
/* 534 */       query.setLong("aac001", aac001.longValue());
/* 535 */       if (query.list().size() < 1) {
/* 536 */         throw new AppException("鏈壘鍒颁汉鍛樺弬淇濅俊鎭紒");
/*     */       }
/* 538 */       Ac20 ac20_buzhu = query.list().get(0);
/*     */       
/* 540 */       ac43 = new Ac43();
/* 541 */       aaz223 = Long.valueOf(HBUtil.getSequence("SQ_AAZ223"));
/* 542 */       ac43.setAaz223(aaz223);
/* 543 */       ac43.setEaz058(Long.valueOf(0L));
/* 544 */       ac43.setEaz035(eaz035);
/* 545 */       ac43.setAaa027("330400");
/* 546 */       ac43.setAae002(Long.valueOf(DateUtil.sysDateToNum().longValue() / 100L));
/* 547 */       ac43.setAae003(Long.valueOf(dto.getAae001().longValue() * 100L + 1L));
/* 548 */       ac43.setAaa115(dto.getAaa115());
/* 549 */       ac43.setAab033("3");
/* 550 */       ac43.setAac001(aac001);
/* 551 */       ac43.setAaz001(ac20.getAaz001());
/* 552 */       ac43.setAae140("17");
/* 553 */       ac43.setEac002("0");
/* 554 */       ac43.setEac003(Long.valueOf(dto.getEac003().longValue() * 12L));
/* 555 */       ac43.setAic020(dto.getAic020());
/* 556 */       ac43.setAae020(Double.valueOf(0.0D));
/* 557 */       ac43.setAae021(Double.valueOf(0.0D));
/* 558 */       ac43.setAae022(Double.valueOf(0.0D));
/* 559 */       ac43.setAae023(Double.valueOf(0.0D));
/* 560 */       ac43.setAae024(Double.valueOf(0.0D));
/* 561 */       ac43.setAae025(Double.valueOf(0.0D));
/* 562 */       ac43.setAae026(Double.valueOf(0.0D));
/* 563 */       ac43.setAae027(Double.valueOf(0.0D));
/* 564 */       ac43.setAae028(Double.valueOf(0.0D));
/* 565 */       ac43.setAae029(Double.valueOf(0.0D));
/* 566 */       ac43.setAae058(Double.valueOf(0.0D));
/* 567 */       ac43.setEac066(ac01.getEac068());
/* 568 */       ac43.setAac013(ac20_buzhu.getAac013());
/* 569 */       ac43.setAaz157(ac20_buzhu.getAaz157());
/* 570 */       ac43.setAaz159(ac20_buzhu.getAaz159());
/* 571 */       ac43.setAaz289(ac20_buzhu.getAaz289());
/* 572 */       ac43.setAae017("0");
/* 573 */       ac43.setEzd001("00");
/* 574 */       ac43.setAaz308(aaz308);
/* 575 */       ac43.setAae078("0");
/* 576 */       ac43.setAaa121("T20092");
/* 577 */       if (aa02Lst.size() > 0) {
/* 578 */         aa02 = aa02Lst.get(0);
/* 579 */         if (ac20.getAaz289().doubleValue() == aa02.getEaa023().doubleValue()) {
/* 580 */           ac43.setAae078("1");
/* 581 */           ac43.setAae079((new SysCal()).getSysdate());
/*     */         } 
/*     */       } 
/* 584 */       sess.save(ac43);
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 590 */     sess.flush();
/* 591 */     if (aa02Lst.size() <= 0 || ac20.getAaz289().doubleValue() != aa02.getEaa023().doubleValue()) {
/*     */       
/* 593 */       CallableStatement proc = null;
/*     */       try {
/* 595 */         proc = sess.connection().prepareCall(
/* 596 */             "{ call Sbp_Denizenoldmgmt.p_JubaoBalancebill(?,?,?,?,?,?) }");
/*     */         
/* 598 */         proc.setLong(1, eaz035.longValue());
/* 599 */         proc.setLong(2, DateUtil.sysDateToNum().longValue() / 100L);
/* 600 */         proc.setString(3, "T20092");
/* 601 */         proc.setString(4, SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 602 */         proc.registerOutParameter(5, 4);
/* 603 */         proc.registerOutParameter(6, 12);
/* 604 */         proc.execute();
/* 605 */         Integer ret = Integer.valueOf(proc.getInt(5));
/* 606 */         String msg = proc.getString(6);
/* 607 */         if (ret.intValue() == -1) {
/* 608 */           throw new AppException(msg);
/*     */         }
/* 610 */         sess.flush();
/* 611 */       } catch (SQLException e) {
/* 612 */         throw new AppException("涓汉缂磋垂鏍稿畾澶辫触", e);
/*     */       } finally {
/*     */         try {
/* 615 */           if (proc != null)
/* 616 */             proc.close(); 
/* 617 */         } catch (SQLException ex) {
/* 618 */           throw new AppException("", ex);
/*     */         } 
/*     */       } 
/*     */ 
/*     */       
/*     */       try {
/* 624 */         proc = sess.connection().prepareCall(
/* 625 */             "{ call Sbp_Denizenoldmgmt.p_Patifycollect_Peson(?,?,?,?) }");
/*     */         
/* 627 */         proc.setLong(1, eaz035.longValue());
/* 628 */         proc.setString(2, SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 629 */         proc.registerOutParameter(3, 4);
/* 630 */         proc.registerOutParameter(4, 12);
/* 631 */         proc.execute();
/* 632 */         Integer ret = Integer.valueOf(proc.getInt(3));
/* 633 */         String msg = proc.getString(4);
/* 634 */         if (ret.intValue() == -1) {
/* 635 */           throw new AppException(msg);
/*     */         }
/* 637 */         sess.flush();
/* 638 */       } catch (SQLException e) {
/* 639 */         throw new AppException("鍙戦€佽储鍔″け璐ワ紒", e);
/*     */       } finally {
/*     */         try {
/* 642 */           if (proc != null)
/* 643 */             proc.close(); 
/* 644 */         } catch (SQLException ex) {
/* 645 */           throw new AppException("", ex);
/*     */         } 
/*     */       } 
/*     */       
/* 649 */       query = sess.createQuery("from Ab10 a where a.eaz035=:eaz035 and a.aac001=:aac001 and a.aae140='12'");
/* 650 */       query.setLong("eaz035", eaz035.longValue());
/* 651 */       query.setLong("aac001", aac001.longValue());
/* 652 */       List<Ab10> list_Ab10 = query.list();
/* 653 */       if (list_Ab10.size() != 1) {
/* 654 */         throw new AppException("鎵句笉鍒板搴旂殑琛ョ即璁板綍锛?);
/*     */       }
/* 656 */       query = sess.createQuery("from Adf3 a where a.ead001=:ead001").setLong("ead001", ((Ab10)list_Ab10.get(0)).getEad001().longValue());
/* 657 */       List<Adf3> list_Adf3 = query.list();
/* 658 */       if (list_Adf3.size() != 1) {
/* 659 */         throw new AppException("鎵句笉鍒板搴旂殑寰呭彂閫佹暟鎹紒");
/*     */       }
/*     */ 
/*     */       
/* 663 */       Adb4s adb4s = new Adb4s();
/* 664 */       adb4s.setEad184(HBUtil.getSequence("SQ_EAD184"));
/* 665 */       adb4s.setAaz002(aaz002);
/* 666 */       adb4s.setAae002(Long.valueOf(DateUtil.sysDateToNum().longValue() / 100L));
/* 667 */       adb4s.setAaa121("T20092");
/* 668 */       adb4s.setAac001(aac001);
/* 669 */       adb4s.setAaz001(ac20.getAaz001());
/* 670 */       adb4s.setAac003(ac01.getAac003());
/* 671 */       adb4s.setAae135(ac01.getAae135());
/* 672 */       adb4s.setEad186(((Adf3)list_Adf3.get(0)).getEad168().doubleValue());
/* 673 */       adb4s.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 674 */       adb4s.setAae036(HBUtil.getSysdate());
/* 675 */       adb4s.setEad189("0");
/* 676 */       adb4s.setEad001(((Ab10)list_Ab10.get(0)).getEad001());
/* 677 */       sess.save(adb4s);
/*     */ 
/*     */       
/* 680 */       send(((Adf3)list_Adf3.get(0)).getEzd001());
/* 681 */       PrintManager.addBillPrint("JX01019034", "", "sno " + aaz002 + " aac001 " + aac001, true, 1);
/*     */     } 
/* 683 */     return aaz002;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long getAaz289(Long aaz159) throws AppException {
/* 693 */     HBSession sess = HBUtil.getHBSession();
/* 694 */     Query query = sess.createQuery("from Ac20 a where a.aae140='12' and a.aaz159=:aaz159 order by aaz157 desc");
/* 695 */     query.setLong("aaz159", aaz159.longValue());
/* 696 */     if (query.list().size() > 0) {
/* 697 */       Ac20 ac20 = query.list().get(0);
/* 698 */       return ac20.getAaz289();
/*     */     } 
/* 700 */     throw new AppException("鏈壘鍒颁汉鍛樼殑灞呬繚鍙備繚淇℃伅");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void send(Long ezd001) throws AppException {
/* 707 */     HBSession sess = HBUtil.getHBSession();
/* 708 */     String ezd404 = "330401003" + (new SysCal()).getOpym().toString().substring(0, 4) + ezd001;
/* 709 */     Adf2 adf2_update = (Adf2)sess.load(Adf2.class, ezd001);
/* 710 */     adf2_update.setEzd404(ezd404);
/* 711 */     sess.update(adf2_update);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\suburbiamgmt\bs\JuBaoDeferredcontrApplyBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
