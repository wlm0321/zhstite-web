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
/*     */ import com.insigma.siis.local.business.common.entity.Aa03;
/*     */ import com.insigma.siis.local.business.common.entity.Aa10;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.entity.Adb4s;
/*     */ import com.insigma.siis.local.business.finance.entity.Adf3;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ab10;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac43;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.JuBaoCollectInfoDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.JuBaoDeferredApplyDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.JuBaoDeferredcontrApplyBS;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.JuBaoDeferredcontrApplyDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.entity.Aa20;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.SQLException;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Date;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class JubaoSpecialFundCalcBS
/*     */   extends BSSupport
/*     */ {
/*     */   public String PaymentOver15Years(Long aac001) throws AppException {
/*  43 */     HBSession sess = HBUtil.getHBSession();
/*  44 */     Query query = sess.createQuery("from Ac02 a where a.aac001=:aac001 and a.aae140='12' and a.aac033>=20140701").setLong("aac001", aac001.longValue());
/*  45 */     List<Ac02> list = query.list();
/*     */     
/*  47 */     if (list.size() == 1) {
/*  48 */       return "1";
/*     */     }
/*  50 */     return "0";
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void checkPersonStatus(Long aac001) throws AppException {
/*  61 */     HBSession sess = HBUtil.getHBSession();
/*  62 */     Ac01 ac01 = (Ac01)sess.load(Ac01.class, aac001);
/*  63 */     if (ac01.getEac068() == null || (!ac01.getEac068().equals("9") && !ac01.getEac068().equals("11") && 
/*  64 */       !ac01.getEac068().equals("12") && !ac01.getEac068().equals("13") && !ac01.getEac068().equals("14") && 
/*  65 */       !ac01.getEac068().equals("18") && !ac01.getEac068().equals("10")))
/*     */     {
/*     */ 
/*     */       
/*  69 */       throw new AppException("璇ヤ汉鍛樹笉鏄壒娈婁汉鍛橈紝涓嶅厑璁稿湪姝よ繘琛屾搷浣滐紒");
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
/*     */   public JuBaoDeferredApplyDTO queryCollectInfo(Long aac001, Long aaz159) throws AppException {
/*  81 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/*  83 */     Query query = sess.createQuery("from Ac43 a where a.aae140='12' and a.aae017='0' and a.aac001=:aac001 and a.aaz159=:aaz159 order by a.aae003 asc");
/*  84 */     query.setLong("aac001", aac001.longValue());
/*  85 */     query.setLong("aaz159", aaz159.longValue());
/*  86 */     List<Ac43> listAc43 = query.list();
/*  87 */     List<JuBaoCollectInfoDTO> CollectInfolist = new ArrayList<JuBaoCollectInfoDTO>();
/*  88 */     Long eac003 = Long.valueOf(0L);
/*  89 */     Long start = Long.valueOf(0L);
/*  90 */     if (listAc43.size() == 0) {
/*  91 */       start = Long.valueOf(2010L);
/*     */     } else {
/*  93 */       start = Long.valueOf(((Ac43)listAc43.get(0)).getAae003().longValue() / 100L);
/*     */     } 
/*  95 */     for (Ac43 i : listAc43) {
/*  96 */       JuBaoCollectInfoDTO dto = new JuBaoCollectInfoDTO();
/*  97 */       eac003 = Long.valueOf(eac003.longValue() + i.getEac003().longValue());
/*  98 */       BeanUtil.propertyCopy(i, dto);
/*  99 */       dto.setAae001(Long.valueOf(i.getAae003().longValue() / 100L));
/* 100 */       dto.setEac003(Long.valueOf(dto.getEac003().longValue() / 12L));
/* 101 */       CollectInfolist.add(dto);
/*     */     } 
/*     */     
/* 104 */     query = sess.createQuery("from Ac20 a where a.aaz159=:aaz159 and a.aac001=:aac001 and a.aae140='12' order by a.aaz157 desc");
/* 105 */     query.setLong("aac001", aac001.longValue());
/* 106 */     query.setLong("aaz159", aaz159.longValue());
/* 107 */     if (query.list().size() < 1) {
/* 108 */       throw new AppException("璇ヤ汉鍛樺眳淇濆弬淇濅俊鎭湁璇紒");
/*     */     }
/* 110 */     Ac20 ac20 = query.list().get(0);
/* 111 */     query = sess.createQuery("from Aa10 a where a.aaa100='EAA022' and a.aae100='1' and a.aaa105=:aaa105").setString("aaa105", ac20.getAaz289().toString());
/* 112 */     if (query.list().size() != 1) {
/* 113 */       throw new AppException("鑾峰彇浜哄憳灞呬繚寰佺即瑙勫垯鏈夎锛?);
/*     */     }
/* 115 */     Aa10 aa10 = query.list().get(0);
/*     */ 
/*     */     
/* 118 */     YearPolicyParaBS parabs = new YearPolicyParaBS();
/* 119 */     Double aic020 = Double.valueOf(parabs.getYearPolicyPara(aa10.getAaa102(), Long.valueOf(DateUtil.sysDateToNum().longValue() / 100L)));
/* 120 */     List<JuBaoDeferredcontrApplyDTO> DeferredInfolist = new ArrayList<JuBaoDeferredcontrApplyDTO>();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 136 */     query = sess.createQuery("From Aa03 b Where b.eaa024='12' And b.aae001<=to_char(Sysdate,'yyyy')-1 And b.aae001>=2010 and b.aae001 not in (select substr(a.aae003,0,4) from Ac43 a where a.aae140='12' and a.aae017='0' and a.aac001=:aac001 and a.aaz159=:aaz159) order by b.aae001 asc");
/*     */     
/* 138 */     query.setLong("aac001", aac001.longValue());
/* 139 */     query.setLong("aaz159", aaz159.longValue());
/* 140 */     Ac01 ac01 = (Ac01)sess.load(Ac01.class, aac001);
/* 141 */     List<Aa03> listAa03 = query.list();
/* 142 */     for (Aa03 i : listAa03) {
/* 143 */       JuBaoDeferredcontrApplyDTO dto = new JuBaoDeferredcontrApplyDTO();
/* 144 */       dto.setAae001(i.getAae001());
/* 145 */       dto.setAaa115("8");
/* 146 */       dto.setEac003(Long.valueOf(1L));
/* 147 */       dto.setAic020(aic020);
/* 148 */       if (aic020.doubleValue() - 500.0D == 0.0D && ac01.getEac068() != null && (
/* 149 */         ac01.getEac068().equals("14") || ac01.getEac068().equals("18") || 
/* 150 */         ac01.getEac068().equals("10") || ac01.getEac068().equals("12") || ac01.getEac068().equals("13"))) {
/* 151 */         dto.setAae024(Double.valueOf(500.0D));
/* 152 */         dto.setAae022(Double.valueOf(0.0D));
/*     */       } else {
/* 154 */         dto.setAae024(Double.valueOf(aic020.doubleValue() * 0.65D));
/* 155 */         dto.setAae022(Double.valueOf(aic020.doubleValue() - dto.getAae024().doubleValue()));
/*     */       } 
/* 157 */       DeferredInfolist.add(dto);
/* 158 */       eac003 = Long.valueOf(eac003.longValue() + 12L);
/*     */     } 
/*     */     
/* 161 */     if (eac003.longValue() < 180L)
/*     */     {
/* 163 */       if (ac01.getAac006().longValue() / 10000L + 60L <= DateUtil.sysDateToNum().longValue() / 10000L && ac01.getAac006().longValue() >= 19500101L) {
/*     */ 
/*     */         
/* 166 */         JuBaoDeferredcontrApplyDTO dto = new JuBaoDeferredcontrApplyDTO();
/* 167 */         dto.setAaa115("4");
/* 168 */         if (start.longValue() > 2010L) {
/* 169 */           start = Long.valueOf(2009L);
/* 170 */           dto.setAae001(Long.valueOf(start.longValue() - 1L));
/*     */         } else {
/* 172 */           dto.setAae001(Long.valueOf(start.longValue() - 1L));
/*     */         } 
/* 174 */         dto.setEac003(Long.valueOf((180L - eac003.longValue()) / 12L));
/* 175 */         dto.setAic020(aic020);
/* 176 */         if (ac20.getAaz289().longValue() - 1204L == 0L && ac01.getEac068() != null && (
/* 177 */           ac01.getEac068().equals("14") || ac01.getEac068().equals("18") || 
/* 178 */           ac01.getEac068().equals("10") || ac01.getEac068().equals("12") || ac01.getEac068().equals("13"))) {
/* 179 */           dto.setAae024(Double.valueOf(aic020.doubleValue() * dto.getEac003().longValue()));
/* 180 */           dto.setAae022(Double.valueOf(0.0D));
/* 181 */         } else if (ac01.getEac068() != null && (ac01.getEac068().equals("14") || ac01.getEac068().equals("18") || 
/* 182 */           ac01.getEac068().equals("10") || ac01.getEac068().equals("12") || ac01.getEac068().equals("13"))) {
/* 183 */           dto.setAae024(Double.valueOf(aic020.doubleValue() * 0.65D * dto.getEac003().longValue()));
/* 184 */           dto.setAae022(Double.valueOf(aic020.doubleValue() * dto.getEac003().longValue() - dto.getAae024().doubleValue()));
/*     */         } else {
/* 186 */           dto.setAae024(Double.valueOf(aic020.doubleValue() * dto.getEac003().longValue()));
/* 187 */           dto.setAae022(Double.valueOf(aic020.doubleValue() * dto.getEac003().longValue() - dto.getAae024().doubleValue()));
/*     */         } 
/* 189 */         DeferredInfolist.add(dto);
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/* 194 */     JuBaoDeferredApplyDTO deferredDTO = new JuBaoDeferredApplyDTO();
/* 195 */     deferredDTO.setGrid1(DeferredInfolist);
/* 196 */     deferredDTO.setGrid2(CollectInfolist);
/* 197 */     return deferredDTO;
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
/*     */   public JuBaoDeferredApplyDTO queryCollectInfo2(Long aac001, Long aaz159) throws AppException {
/* 209 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 211 */     Query query = sess.createQuery("from Ac43 a where a.aae140='12' and a.aae017='0' and a.aac001=:aac001 and a.aaz159=:aaz159 order by a.aae003 asc");
/* 212 */     query.setLong("aac001", aac001.longValue());
/* 213 */     query.setLong("aaz159", aaz159.longValue());
/* 214 */     List<Ac43> listAc43 = query.list();
/* 215 */     List<JuBaoCollectInfoDTO> CollectInfolist = new ArrayList<JuBaoCollectInfoDTO>();
/* 216 */     Long eac003 = Long.valueOf(0L);
/* 217 */     Long start = Long.valueOf(0L);
/* 218 */     if (listAc43.size() == 0) {
/* 219 */       start = Long.valueOf(2010L);
/*     */     } else {
/* 221 */       start = Long.valueOf(((Ac43)listAc43.get(0)).getAae003().longValue() / 100L);
/*     */     } 
/* 223 */     for (Ac43 i : listAc43) {
/* 224 */       JuBaoCollectInfoDTO dto = new JuBaoCollectInfoDTO();
/* 225 */       eac003 = Long.valueOf(eac003.longValue() + i.getEac003().longValue());
/* 226 */       BeanUtil.propertyCopy(i, dto);
/* 227 */       dto.setAae001(Long.valueOf(i.getAae003().longValue() / 100L));
/* 228 */       dto.setEac003(Long.valueOf(dto.getEac003().longValue() / 12L));
/* 229 */       if (i.getAaz001() != null && i.getAaz001().longValue() == 43018L) {
/* 230 */         eac003 = Long.valueOf(eac003.longValue() - i.getEac003().longValue());
/*     */       }
/* 232 */       CollectInfolist.add(dto);
/*     */     } 
/*     */     
/* 235 */     query = sess.createQuery("from Ac20 a where a.aaz159=:aaz159 and a.aac001=:aac001 and a.aae140='12' order by a.aaz157 desc");
/* 236 */     query.setLong("aac001", aac001.longValue());
/* 237 */     query.setLong("aaz159", aaz159.longValue());
/* 238 */     if (query.list().size() < 1) {
/* 239 */       throw new AppException("璇ヤ汉鍛樺眳淇濆弬淇濅俊鎭湁璇紒");
/*     */     }
/* 241 */     Ac20 ac20 = query.list().get(0);
/* 242 */     query = sess.createQuery("from Aa10 a where a.aaa100='EAA022' and a.aae100='1' and a.aaa105=:aaa105").setString("aaa105", ac20.getAaz289().toString());
/* 243 */     if (query.list().size() != 1) {
/* 244 */       throw new AppException("鑾峰彇浜哄憳灞呬繚寰佺即瑙勫垯鏈夎锛?);
/*     */     }
/* 246 */     Aa10 aa10 = query.list().get(0);
/*     */ 
/*     */     
/* 249 */     YearPolicyParaBS parabs = new YearPolicyParaBS();
/* 250 */     Double aic020 = Double.valueOf(parabs.getYearPolicyPara(aa10.getAaa102(), Long.valueOf(DateUtil.sysDateToNum().longValue() / 100L)));
/* 251 */     List<JuBaoDeferredcontrApplyDTO> DeferredInfolist = new ArrayList<JuBaoDeferredcontrApplyDTO>();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 267 */     query = sess.createQuery("From Aa03 b Where b.eaa024='12' And b.aae001<=to_char(Sysdate,'yyyy')-1 And b.aae001>=2010 and b.aae001 not in (select substr(a.aae003,0,4) from Ac43 a where a.aae140='12' and a.aae017='0' and a.aac001=:aac001 and a.aaz159=:aaz159) order by b.aae001 asc");
/*     */     
/* 269 */     query.setLong("aac001", aac001.longValue());
/* 270 */     query.setLong("aaz159", aaz159.longValue());
/* 271 */     Ac01 ac01 = (Ac01)sess.load(Ac01.class, aac001);
/* 272 */     List<Aa03> listAa03 = query.list();
/* 273 */     for (Aa03 i : listAa03) {
/* 274 */       JuBaoDeferredcontrApplyDTO dto = new JuBaoDeferredcontrApplyDTO();
/* 275 */       dto.setAae001(i.getAae001());
/* 276 */       dto.setAaa115("8");
/* 277 */       dto.setEac003(Long.valueOf(1L));
/* 278 */       dto.setAic020(aic020);
/* 279 */       if (aic020.doubleValue() - 500.0D == 0.0D && ac01.getEac068() != null && (
/* 280 */         ac01.getEac068().equals("14") || ac01.getEac068().equals("18") || 
/* 281 */         ac01.getEac068().equals("10") || ac01.getEac068().equals("12"))) {
/* 282 */         dto.setAae024(Double.valueOf(500.0D));
/* 283 */         dto.setAae022(Double.valueOf(0.0D));
/*     */       } else {
/* 285 */         dto.setAae024(Double.valueOf(aic020.doubleValue() * 0.65D));
/* 286 */         dto.setAae022(Double.valueOf(aic020.doubleValue() - dto.getAae024().doubleValue()));
/*     */       } 
/* 288 */       DeferredInfolist.add(dto);
/* 289 */       eac003 = Long.valueOf(eac003.longValue() + 12L);
/*     */     } 
/*     */     
/* 292 */     if (eac003.longValue() < 180L)
/*     */     {
/* 294 */       if (ac01.getAac006().longValue() / 10000L + 60L <= DateUtil.sysDateToNum().longValue() / 10000L && ac01.getAac006().longValue() >= 19500101L) {
/*     */ 
/*     */         
/* 297 */         JuBaoDeferredcontrApplyDTO dto = new JuBaoDeferredcontrApplyDTO();
/* 298 */         dto.setAaa115("4");
/* 299 */         if (start.longValue() > 2010L) {
/* 300 */           start = Long.valueOf(2009L);
/* 301 */           dto.setAae001(Long.valueOf(start.longValue() - 1L));
/*     */         } else {
/* 303 */           dto.setAae001(Long.valueOf(start.longValue() - 1L));
/*     */         } 
/* 305 */         dto.setEac003(Long.valueOf((180L - eac003.longValue()) / 12L));
/* 306 */         dto.setAic020(aic020);
/* 307 */         if (ac20.getAaz289().longValue() - 1204L == 0L && ac01.getEac068() != null && (
/* 308 */           ac01.getEac068().equals("14") || ac01.getEac068().equals("18") || 
/* 309 */           ac01.getEac068().equals("10") || ac01.getEac068().equals("12"))) {
/* 310 */           dto.setAae024(Double.valueOf(aic020.doubleValue() * dto.getEac003().longValue()));
/* 311 */           dto.setAae022(Double.valueOf(0.0D));
/* 312 */         } else if (ac01.getEac068() != null && (ac01.getEac068().equals("14") || ac01.getEac068().equals("18") || 
/* 313 */           ac01.getEac068().equals("10") || ac01.getEac068().equals("12"))) {
/* 314 */           dto.setAae024(Double.valueOf(aic020.doubleValue() * 0.65D * dto.getEac003().longValue()));
/* 315 */           dto.setAae022(Double.valueOf(aic020.doubleValue() * dto.getEac003().longValue() - dto.getAae024().doubleValue()));
/*     */         } else {
/* 317 */           dto.setAae024(Double.valueOf(aic020.doubleValue() * dto.getEac003().longValue()));
/* 318 */           dto.setAae022(Double.valueOf(aic020.doubleValue() * dto.getEac003().longValue() - dto.getAae024().doubleValue()));
/*     */         } 
/* 320 */         DeferredInfolist.add(dto);
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/* 325 */     JuBaoDeferredApplyDTO deferredDTO = new JuBaoDeferredApplyDTO();
/* 326 */     deferredDTO.setGrid1(DeferredInfolist);
/* 327 */     deferredDTO.setGrid2(CollectInfolist);
/* 328 */     return deferredDTO;
/*     */   }
/*     */ 
/*     */   
/*     */   public Long save(List<JuBaoDeferredcontrApplyDTO> list, Long aac001, Long aaz159, Long aaz002, Long aae003) throws AppException {
/* 333 */     HBSession sess = HBUtil.getHBSession();
/* 334 */     Query query = sess.createQuery("from Ac20 a where a.aac001=:aac001 and a.aaz159=:aaz159 and a.aae140='12' order by a.aaz157 desc");
/* 335 */     query.setLong("aac001", aac001.longValue());
/* 336 */     query.setLong("aaz159", aaz159.longValue());
/* 337 */     if (query.list().size() < 1) {
/* 338 */       throw new AppException("鏈壘鍒颁汉鍛樺弬淇濅俊鎭紒");
/*     */     }
/* 340 */     Ac20 ac20 = new Ac20();
/* 341 */     ac20 = query.list().get(0);
/*     */     
/* 343 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "AC43");
/* 344 */     Long eaz035 = Long.valueOf(HBUtil.getSequence("SQ_EAZ035"));
/* 345 */     Ac01 ac01 = (Ac01)sess.load(Ac01.class, aac001);
/*     */     
/* 347 */     for (JuBaoDeferredcontrApplyDTO dto : list) {
/* 348 */       if (ac01.getEac068() != null && (ac01.getEac068().equals("14") || ac01.getEac068().equals("18") || 
/* 349 */         ac01.getEac068().equals("10") || ac01.getEac068().equals("12") || ac01.getEac068().equals("13"))) {
/*     */         
/* 351 */         Ac43 ac431 = new Ac43();
/* 352 */         Long long_ = Long.valueOf(HBUtil.getSequence("SQ_AAZ223"));
/* 353 */         ac431.setAaz223(long_);
/* 354 */         ac431.setEaz058(Long.valueOf(0L));
/* 355 */         ac431.setEaz035(eaz035);
/* 356 */         ac431.setAaa027("330400");
/* 357 */         ac431.setAae002(Long.valueOf(DateUtil.sysDateToNum().longValue() / 100L));
/* 358 */         ac431.setAae003(Long.valueOf(dto.getAae001().longValue() * 100L + 1L));
/* 359 */         ac431.setAaa115(dto.getAaa115());
/* 360 */         ac431.setAab033("3");
/* 361 */         ac431.setAac001(aac001);
/* 362 */         ac431.setAaz001(ac20.getAaz001());
/* 363 */         ac431.setAae140("12");
/* 364 */         ac431.setEac002("0");
/* 365 */         ac431.setEac003(Long.valueOf(dto.getEac003().longValue() * 12L));
/* 366 */         ac431.setAic020(dto.getAic020());
/* 367 */         ac431.setAae020(Double.valueOf(0.0D));
/* 368 */         ac431.setAae021(Double.valueOf(0.0D));
/* 369 */         ac431.setAae022(dto.getAae022());
/* 370 */         ac431.setAae023(Double.valueOf(dto.getAae022().doubleValue() + dto.getAae024().doubleValue()));
/*     */         
/* 372 */         ac431.setAae024(dto.getAae024());
/* 373 */         ac431.setAae025(Double.valueOf(0.0D));
/* 374 */         ac431.setAae026(Double.valueOf(0.0D));
/* 375 */         ac431.setAae027(Double.valueOf(0.0D));
/* 376 */         ac431.setAae028(Double.valueOf(0.0D));
/* 377 */         ac431.setAae029(Double.valueOf(0.0D));
/*     */         
/* 379 */         ac431.setAae058(dto.getAae022());
/* 380 */         ac431.setEac066(ac01.getEac068());
/* 381 */         ac431.setAac013(ac20.getAac013());
/* 382 */         ac431.setAaz157(ac20.getAaz157());
/* 383 */         ac431.setAaz159(ac20.getAaz159());
/* 384 */         ac431.setAaz289(ac20.getAaz289());
/* 385 */         ac431.setAae017("0");
/* 386 */         ac431.setEzd001("00");
/* 387 */         ac431.setAaz308(aaz308);
/* 388 */         if (ac20.getAaz289().longValue() - 1204L == 0L) {
/* 389 */           ac431.setAae078("1");
/* 390 */           ac431.setAae079(new Date());
/*     */         } else {
/* 392 */           ac431.setAae078("0");
/*     */         } 
/* 394 */         ac431.setAae079(new Date());
/* 395 */         ac431.setAaa121("T20093");
/* 396 */         sess.save(ac431);
/*     */ 
/*     */         
/* 399 */         if (!dto.getAaa115().equals("8") && !dto.getAaa115().equals("4")) {
/*     */           
/* 401 */           query = sess.createQuery("from Ac20 a where a.aac001=:aac001 and a.aae140='17' order by a.aaz157 desc");
/* 402 */           query.setLong("aac001", aac001.longValue());
/* 403 */           if (query.list().size() < 1) {
/* 404 */             throw new AppException("鏈壘鍒颁汉鍛樺弬淇濅俊鎭紒");
/*     */           }
/* 406 */           Ac20 ac202 = query.list().get(0);
/*     */           
/* 408 */           ac431 = new Ac43();
/* 409 */           long_ = Long.valueOf(HBUtil.getSequence("SQ_AAZ223"));
/* 410 */           ac431.setAaz223(long_);
/* 411 */           ac431.setEaz058(Long.valueOf(0L));
/* 412 */           ac431.setEaz035(eaz035);
/* 413 */           ac431.setAaa027("330400");
/* 414 */           ac431.setAae002(Long.valueOf(DateUtil.sysDateToNum().longValue() / 100L));
/* 415 */           ac431.setAae003(Long.valueOf(dto.getAae001().longValue() * 100L + 1L));
/* 416 */           ac431.setAaa115(dto.getAaa115());
/* 417 */           ac431.setAab033("3");
/* 418 */           ac431.setAac001(aac001);
/* 419 */           ac431.setAaz001(ac20.getAaz001());
/* 420 */           ac431.setAae140("17");
/* 421 */           ac431.setEac002("0");
/* 422 */           ac431.setEac003(Long.valueOf(dto.getEac003().longValue() * 12L));
/* 423 */           ac431.setAic020(dto.getAic020());
/* 424 */           ac431.setAae020(Double.valueOf(0.0D));
/* 425 */           ac431.setAae021(Double.valueOf(0.0D));
/* 426 */           ac431.setAae022(Double.valueOf(0.0D));
/* 427 */           ac431.setAae023(dto.getAae024());
/* 428 */           ac431.setAae024(dto.getAae024());
/* 429 */           ac431.setAae025(Double.valueOf(0.0D));
/* 430 */           ac431.setAae026(Double.valueOf(0.0D));
/* 431 */           ac431.setAae027(Double.valueOf(0.0D));
/* 432 */           ac431.setAae028(Double.valueOf(0.0D));
/* 433 */           ac431.setAae029(Double.valueOf(0.0D));
/* 434 */           ac431.setAae058(dto.getAae024());
/* 435 */           ac431.setEac066(ac01.getEac068());
/* 436 */           ac431.setAac013(ac202.getAac013());
/* 437 */           ac431.setAaz157(ac202.getAaz157());
/* 438 */           ac431.setAaz159(ac202.getAaz159());
/* 439 */           ac431.setAaz289(ac202.getAaz289());
/* 440 */           ac431.setAae017("0");
/* 441 */           ac431.setEzd001("00");
/* 442 */           ac431.setAaz308(aaz308);
/* 443 */           if (ac20.getAaz289().longValue() - 1204L == 0L) {
/* 444 */             ac431.setAae078("1");
/* 445 */             ac431.setAae079(new Date());
/*     */           } else {
/* 447 */             ac431.setAae078("0");
/*     */           } 
/* 449 */           ac431.setAaa121("T20093");
/* 450 */           sess.save(ac431);
/*     */           continue;
/*     */         } 
/* 453 */         query = sess.createQuery("from Ac20 a where a.aac001=:aac001 and a.aae140='17' order by a.aaz157 desc");
/* 454 */         query.setLong("aac001", aac001.longValue());
/* 455 */         if (query.list().size() < 1) {
/* 456 */           throw new AppException("鏈壘鍒颁汉鍛樺弬淇濅俊鎭紒");
/*     */         }
/* 458 */         Ac20 ac201 = query.list().get(0);
/*     */         
/* 460 */         ac431 = new Ac43();
/* 461 */         long_ = Long.valueOf(HBUtil.getSequence("SQ_AAZ223"));
/* 462 */         ac431.setAaz223(long_);
/* 463 */         ac431.setEaz058(Long.valueOf(0L));
/* 464 */         ac431.setEaz035(eaz035);
/* 465 */         ac431.setAaa027("330400");
/* 466 */         ac431.setAae002(Long.valueOf(DateUtil.sysDateToNum().longValue() / 100L));
/* 467 */         ac431.setAae003(Long.valueOf(dto.getAae001().longValue() * 100L + 1L));
/* 468 */         ac431.setAaa115(dto.getAaa115());
/* 469 */         ac431.setAab033("3");
/* 470 */         ac431.setAac001(aac001);
/* 471 */         ac431.setAaz001(ac20.getAaz001());
/* 472 */         ac431.setAae140("17");
/* 473 */         ac431.setEac002("0");
/* 474 */         ac431.setEac003(Long.valueOf(dto.getEac003().longValue() * 12L));
/* 475 */         ac431.setAic020(dto.getAic020());
/* 476 */         ac431.setAae020(Double.valueOf(0.0D));
/* 477 */         ac431.setAae021(Double.valueOf(0.0D));
/* 478 */         ac431.setAae022(Double.valueOf(0.0D));
/* 479 */         ac431.setAae023(Double.valueOf(0.0D));
/* 480 */         ac431.setAae024(Double.valueOf(0.0D));
/* 481 */         ac431.setAae025(Double.valueOf(0.0D));
/* 482 */         ac431.setAae026(Double.valueOf(0.0D));
/* 483 */         ac431.setAae027(Double.valueOf(0.0D));
/* 484 */         ac431.setAae028(Double.valueOf(0.0D));
/* 485 */         ac431.setAae029(Double.valueOf(0.0D));
/* 486 */         ac431.setAae058(Double.valueOf(0.0D));
/* 487 */         ac431.setEac066(ac01.getEac068());
/* 488 */         ac431.setAac013(ac201.getAac013());
/* 489 */         ac431.setAaz157(ac201.getAaz157());
/* 490 */         ac431.setAaz159(ac201.getAaz159());
/* 491 */         ac431.setAaz289(ac201.getAaz289());
/* 492 */         ac431.setAae017("0");
/* 493 */         ac431.setEzd001("00");
/* 494 */         ac431.setAaz308(aaz308);
/* 495 */         if (ac20.getAaz289().longValue() - 1204L == 0L) {
/* 496 */           ac431.setAae078("1");
/* 497 */           ac431.setAae079(new Date());
/*     */         } else {
/* 499 */           ac431.setAae078("0");
/*     */         } 
/* 501 */         ac431.setAaa121("T20093");
/* 502 */         sess.save(ac431);
/*     */         
/*     */         continue;
/*     */       } 
/* 506 */       Ac43 ac43 = new Ac43();
/* 507 */       Long aaz223 = Long.valueOf(HBUtil.getSequence("SQ_AAZ223"));
/* 508 */       ac43.setAaz223(aaz223);
/* 509 */       ac43.setEaz058(Long.valueOf(0L));
/* 510 */       ac43.setEaz035(eaz035);
/* 511 */       ac43.setAaa027("330400");
/* 512 */       ac43.setAae002(Long.valueOf(DateUtil.sysDateToNum().longValue() / 100L));
/* 513 */       ac43.setAae003(Long.valueOf(dto.getAae001().longValue() * 100L + 1L));
/* 514 */       ac43.setAaa115(dto.getAaa115());
/* 515 */       ac43.setAab033("3");
/* 516 */       ac43.setAac001(aac001);
/* 517 */       ac43.setAaz001(ac20.getAaz001());
/* 518 */       ac43.setAae140("12");
/* 519 */       ac43.setEac002("0");
/* 520 */       ac43.setEac003(Long.valueOf(dto.getEac003().longValue() * 12L));
/* 521 */       ac43.setAic020(dto.getAic020());
/* 522 */       ac43.setAae020(Double.valueOf(0.0D));
/* 523 */       ac43.setAae021(Double.valueOf(0.0D));
/* 524 */       ac43.setAae022(dto.getAae022());
/* 525 */       ac43.setAae023(Double.valueOf(dto.getAae022().doubleValue() + dto.getAae026().doubleValue()));
/*     */       
/* 527 */       ac43.setAae024(dto.getAae024());
/* 528 */       ac43.setAae025(Double.valueOf(0.0D));
/* 529 */       ac43.setAae026(Double.valueOf(0.0D));
/* 530 */       ac43.setAae027(Double.valueOf(0.0D));
/* 531 */       ac43.setAae028(Double.valueOf(0.0D));
/* 532 */       ac43.setAae029(Double.valueOf(0.0D));
/*     */       
/* 534 */       ac43.setAae058(dto.getAae022());
/* 535 */       ac43.setEac066(ac01.getEac068());
/* 536 */       ac43.setAac013(ac20.getAac013());
/* 537 */       ac43.setAaz157(ac20.getAaz157());
/* 538 */       ac43.setAaz159(ac20.getAaz159());
/* 539 */       ac43.setAaz289(ac20.getAaz289());
/* 540 */       ac43.setAae017("0");
/* 541 */       ac43.setEzd001("00");
/* 542 */       ac43.setAaz308(aaz308);
/* 543 */       ac43.setAae078("0");
/* 544 */       ac43.setAaa121("T20093");
/* 545 */       sess.save(ac43);
/*     */ 
/*     */       
/* 548 */       if (!dto.getAaa115().equals("8")) {
/*     */         
/* 550 */         query = sess.createQuery("from Ac20 a where a.aac001=:aac001 and a.aae140='17' order by a.aaz157 desc");
/* 551 */         query.setLong("aac001", aac001.longValue());
/* 552 */         if (query.list().size() < 1) {
/* 553 */           throw new AppException("鏈壘鍒颁汉鍛樺弬淇濅俊鎭紒");
/*     */         }
/* 555 */         Ac20 ac201 = query.list().get(0);
/*     */         
/* 557 */         ac43 = new Ac43();
/* 558 */         aaz223 = Long.valueOf(HBUtil.getSequence("SQ_AAZ223"));
/* 559 */         ac43.setAaz223(aaz223);
/* 560 */         ac43.setEaz058(Long.valueOf(0L));
/* 561 */         ac43.setEaz035(eaz035);
/* 562 */         ac43.setAaa027("330400");
/* 563 */         ac43.setAae002(Long.valueOf(DateUtil.sysDateToNum().longValue() / 100L));
/* 564 */         ac43.setAae003(Long.valueOf(dto.getAae001().longValue() * 100L + 1L));
/* 565 */         ac43.setAaa115(dto.getAaa115());
/* 566 */         ac43.setAab033("3");
/* 567 */         ac43.setAac001(aac001);
/* 568 */         ac43.setAaz001(ac20.getAaz001());
/* 569 */         ac43.setAae140("17");
/* 570 */         ac43.setEac002("0");
/* 571 */         ac43.setEac003(Long.valueOf(dto.getEac003().longValue() * 12L));
/* 572 */         ac43.setAic020(dto.getAic020());
/* 573 */         ac43.setAae020(dto.getAae024());
/* 574 */         ac43.setAae021(Double.valueOf(0.0D));
/* 575 */         ac43.setAae022(Double.valueOf(0.0D));
/* 576 */         ac43.setAae023(dto.getAae024());
/* 577 */         ac43.setAae024(Double.valueOf(0.0D));
/* 578 */         ac43.setAae025(Double.valueOf(0.0D));
/* 579 */         ac43.setAae026(Double.valueOf(0.0D));
/* 580 */         ac43.setAae027(Double.valueOf(0.0D));
/* 581 */         ac43.setAae028(Double.valueOf(0.0D));
/* 582 */         ac43.setAae029(Double.valueOf(0.0D));
/* 583 */         ac43.setAae058(ac43.getAae020());
/* 584 */         ac43.setEac066(ac01.getEac068());
/* 585 */         ac43.setAac013(ac201.getAac013());
/* 586 */         ac43.setAaz157(ac201.getAaz157());
/* 587 */         ac43.setAaz159(ac201.getAaz159());
/* 588 */         ac43.setAaz289(ac201.getAaz289());
/* 589 */         ac43.setAae017("0");
/* 590 */         ac43.setEzd001("00");
/* 591 */         ac43.setAaz308(aaz308);
/* 592 */         ac43.setAae078("0");
/* 593 */         ac43.setAaa121("T20093");
/* 594 */         sess.save(ac43);
/*     */         continue;
/*     */       } 
/* 597 */       query = sess.createQuery("from Ac20 a where a.aac001=:aac001 and a.aae140='17' order by a.aaz157 desc");
/* 598 */       query.setLong("aac001", aac001.longValue());
/* 599 */       if (query.list().size() < 1) {
/* 600 */         throw new AppException("鏈壘鍒颁汉鍛樺弬淇濅俊鎭紒");
/*     */       }
/* 602 */       Ac20 ac20_buzhu = query.list().get(0);
/*     */       
/* 604 */       ac43 = new Ac43();
/* 605 */       aaz223 = Long.valueOf(HBUtil.getSequence("SQ_AAZ223"));
/* 606 */       ac43.setAaz223(aaz223);
/* 607 */       ac43.setEaz058(Long.valueOf(0L));
/* 608 */       ac43.setEaz035(eaz035);
/* 609 */       ac43.setAaa027("330400");
/* 610 */       ac43.setAae002(Long.valueOf(DateUtil.sysDateToNum().longValue() / 100L));
/* 611 */       ac43.setAae003(Long.valueOf(dto.getAae001().longValue() * 100L + 1L));
/* 612 */       ac43.setAaa115(dto.getAaa115());
/* 613 */       ac43.setAab033("3");
/* 614 */       ac43.setAac001(aac001);
/* 615 */       ac43.setAaz001(ac20.getAaz001());
/* 616 */       ac43.setAae140("17");
/* 617 */       ac43.setEac002("0");
/* 618 */       ac43.setEac003(Long.valueOf(dto.getEac003().longValue() * 12L));
/* 619 */       ac43.setAic020(dto.getAic020());
/* 620 */       ac43.setAae020(Double.valueOf(0.0D));
/* 621 */       ac43.setAae021(Double.valueOf(0.0D));
/* 622 */       ac43.setAae022(Double.valueOf(0.0D));
/* 623 */       ac43.setAae023(Double.valueOf(0.0D));
/* 624 */       ac43.setAae024(Double.valueOf(0.0D));
/* 625 */       ac43.setAae025(Double.valueOf(0.0D));
/* 626 */       ac43.setAae026(Double.valueOf(0.0D));
/* 627 */       ac43.setAae027(Double.valueOf(0.0D));
/* 628 */       ac43.setAae028(Double.valueOf(0.0D));
/* 629 */       ac43.setAae029(Double.valueOf(0.0D));
/* 630 */       ac43.setAae058(ac43.getAae020());
/* 631 */       ac43.setEac066(ac01.getEac068());
/* 632 */       ac43.setAac013(ac20_buzhu.getAac013());
/* 633 */       ac43.setAaz157(ac20_buzhu.getAaz157());
/* 634 */       ac43.setAaz159(ac20_buzhu.getAaz159());
/* 635 */       ac43.setAaz289(ac20_buzhu.getAaz289());
/* 636 */       ac43.setAae017("0");
/* 637 */       ac43.setEzd001("00");
/* 638 */       ac43.setAaz308(aaz308);
/* 639 */       ac43.setAae078("0");
/* 640 */       ac43.setAaa121("T20093");
/* 641 */       sess.save(ac43);
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 646 */     if (ac20.getAaz289().longValue() - 1204L != 0L || ac01.getEac068() == null || (!ac01.getEac068().equals("14") && !ac01.getEac068().equals("18") && 
/* 647 */       !ac01.getEac068().equals("10") && !ac01.getEac068().equals("12") && !ac01.getEac068().equals("13"))) {
/*     */ 
/*     */       
/* 650 */       sess.flush();
/* 651 */       CallableStatement proc = null;
/*     */       try {
/* 653 */         proc = sess.connection().prepareCall(
/* 654 */             "{ call Sbp_Denizenoldmgmt.p_JubaoBalancebill(?,?,?,?,?,?) }");
/*     */         
/* 656 */         proc.setLong(1, eaz035.longValue());
/* 657 */         proc.setLong(2, DateUtil.sysDateToNum().longValue() / 100L);
/* 658 */         proc.setString(3, "T20093");
/* 659 */         proc.setString(4, SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 660 */         proc.registerOutParameter(5, 4);
/* 661 */         proc.registerOutParameter(6, 12);
/* 662 */         proc.execute();
/* 663 */         Integer ret = Integer.valueOf(proc.getInt(5));
/* 664 */         String msg = proc.getString(6);
/* 665 */         if (ret.intValue() == -1) {
/* 666 */           throw new AppException(msg);
/*     */         }
/* 668 */         sess.flush();
/* 669 */       } catch (SQLException e) {
/* 670 */         throw new AppException("涓汉缂磋垂鏍稿畾澶辫触", e);
/*     */       } finally {
/*     */         try {
/* 673 */           if (proc != null)
/* 674 */             proc.close(); 
/* 675 */         } catch (SQLException ex) {
/* 676 */           throw new AppException("", ex);
/*     */         } 
/*     */       } 
/*     */ 
/*     */       
/*     */       try {
/* 682 */         proc = sess.connection().prepareCall(
/* 683 */             "{ call Sbp_Denizenoldmgmt.p_Patifycollect_Peson(?,?,?,?) }");
/*     */         
/* 685 */         proc.setLong(1, eaz035.longValue());
/* 686 */         proc.setString(2, SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 687 */         proc.registerOutParameter(3, 4);
/* 688 */         proc.registerOutParameter(4, 12);
/* 689 */         proc.execute();
/* 690 */         Integer ret = Integer.valueOf(proc.getInt(3));
/* 691 */         String msg = proc.getString(4);
/* 692 */         if (ret.intValue() == -1) {
/* 693 */           throw new AppException(msg);
/*     */         }
/* 695 */         sess.flush();
/* 696 */       } catch (SQLException e) {
/* 697 */         throw new AppException("鍙戦€佽储鍔″け璐ワ紒", e);
/*     */       } finally {
/*     */         try {
/* 700 */           if (proc != null)
/* 701 */             proc.close(); 
/* 702 */         } catch (SQLException ex) {
/* 703 */           throw new AppException("", ex);
/*     */         } 
/*     */       } 
/*     */       
/* 707 */       query = sess.createQuery("from Ab10 a where a.eaz035=:eaz035 and a.aac001=:aac001 and a.aae140='12'");
/* 708 */       query.setLong("eaz035", eaz035.longValue());
/* 709 */       query.setLong("aac001", aac001.longValue());
/* 710 */       List<Ab10> list_Ab10 = query.list();
/* 711 */       if (list_Ab10.size() != 1) {
/* 712 */         throw new AppException("鎵句笉鍒板搴旂殑琛ョ即璁板綍锛?);
/*     */       }
/* 714 */       query = sess.createQuery("from Adf3 a where a.ead001=:ead001").setLong("ead001", ((Ab10)list_Ab10.get(0)).getEad001().longValue());
/* 715 */       List<Adf3> list_Adf3 = query.list();
/* 716 */       if (list_Adf3.size() != 1) {
/* 717 */         throw new AppException("鎵句笉鍒板搴旂殑寰呭彂閫佹暟鎹紒");
/*     */       }
/*     */ 
/*     */       
/* 721 */       Adb4s adb4s = new Adb4s();
/* 722 */       adb4s.setEad184(HBUtil.getSequence("SQ_EAD184"));
/* 723 */       adb4s.setAaz002(aaz002);
/* 724 */       adb4s.setAae002(Long.valueOf(DateUtil.sysDateToNum().longValue() / 100L));
/* 725 */       adb4s.setAaa121("T20093");
/* 726 */       adb4s.setAac001(aac001);
/* 727 */       adb4s.setAaz001(ac20.getAaz001());
/* 728 */       adb4s.setAac003(ac01.getAac003());
/* 729 */       adb4s.setAae135(ac01.getAae135());
/* 730 */       adb4s.setEad186(((Adf3)list_Adf3.get(0)).getEad168().doubleValue());
/* 731 */       adb4s.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 732 */       adb4s.setAae036(HBUtil.getSysdate());
/* 733 */       adb4s.setEad189("0");
/* 734 */       adb4s.setEad001(((Ab10)list_Ab10.get(0)).getEad001());
/* 735 */       sess.save(adb4s);
/*     */       
/* 737 */       JuBaoDeferredcontrApplyBS bs = new JuBaoDeferredcontrApplyBS();
/* 738 */       bs.send(((Adf3)list_Adf3.get(0)).getEzd001());
/* 739 */       PrintManager.addBillPrint("JX01019034", "", "sno " + aaz002 + " aac001 " + aac001, true, 1);
/*     */     } 
/* 741 */     return aaz002;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Double calc2011Jiaofei(Long aac001) throws AppException {
/* 751 */     HBSession sess = HBUtil.getHBSession();
/* 752 */     Ac01 ac01 = (Ac01)sess.load(Ac01.class, aac001);
/* 753 */     if (ac01.getEac068().equals("12") || ac01.getEac068().equals("13")) {
/*     */       
/* 755 */       Query query = sess.createQuery("from Ac20 a where a.aac001=:aac001 and a.aac031='1' and a.aae140='12'");
/* 756 */       query.setLong("aac001", aac001.longValue());
/* 757 */       List<Ac20> list = query.list();
/* 758 */       if (list.size() != 1) {
/* 759 */         throw new AppException("鏌ヨ浜哄憳灞呬繚鎬ц川寮傚父锛?);
/*     */       }
/* 761 */       String aac013 = ((Ac20)list.get(0)).getAac013();
/* 762 */       Long aaz289 = ((Ac20)list.get(0)).getAaz289();
/* 763 */       query = sess.createQuery("from Aa20 a where a.eac068=:eac068 and a.aac013=:aac013 and a.aaz289=:aaz289");
/* 764 */       query.setString("eac068", ac01.getEac068());
/* 765 */       query.setString("aac013", aac013);
/* 766 */       query.setLong("aaz289", aaz289.longValue());
/* 767 */       List<Aa20> list_aa20 = query.list();
/* 768 */       if (list.size() != 1) {
/* 769 */         throw new AppException("鏌ヨ灞呬繚鐗规畩浜哄憳缂磋垂鏍囧噯寮傚父锛?);
/*     */       }
/* 771 */       Double eaa116 = ((Aa20)list_aa20.get(0)).getEaa116();
/* 772 */       String eaa120 = ((Aa20)list_aa20.get(0)).getEaa120();
/* 773 */       YearPolicyParaBS parabs = new YearPolicyParaBS();
/*     */       
/* 775 */       Double js = Double.valueOf(parabs.getYearPolicyPara(eaa120, Long.valueOf(DateUtil.sysDateToNum().longValue() / 100L)));
/* 776 */       return Double.valueOf(Math.floor(js.doubleValue() * eaa116.doubleValue()));
/*     */     } 
/*     */     
/* 779 */     return Double.valueOf(0.0D);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getPersonStatus(Long aac001) throws AppException {
/* 789 */     HBSession sess = HBUtil.getHBSession();
/* 790 */     Ac01 ac01 = (Ac01)sess.load(Ac01.class, aac001);
/* 791 */     return ac01.getEac068();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Double calcLandLittleJiaofei(Long aac001, Long aae001, Long year) throws AppException {
/* 800 */     HBSession sess = HBUtil.getHBSession();
/* 801 */     Ac01 ac01 = (Ac01)sess.load(Ac01.class, aac001);
/* 802 */     if (ac01.getEac068().equals("9")) {
/*     */       
/* 804 */       Query query = sess.createQuery("from Ac20 a where a.aac001=:aac001 and a.aac031='1' and a.aae140='12'");
/* 805 */       query.setLong("aac001", aac001.longValue());
/* 806 */       List<Ac20> list = query.list();
/* 807 */       if (list.size() != 1) {
/* 808 */         throw new AppException("鏌ヨ浜哄憳灞呬繚鎬ц川寮傚父锛?);
/*     */       }
/* 810 */       String aac013 = ((Ac20)list.get(0)).getAac013();
/* 811 */       Long aaz289 = ((Ac20)list.get(0)).getAaz289();
/* 812 */       query = sess.createQuery("from Aa20 a where a.eac068=:eac068 and a.aac013=:aac013 and a.aaz289=:aaz289");
/* 813 */       query.setString("eac068", ac01.getEac068());
/* 814 */       query.setString("aac013", aac013);
/* 815 */       query.setLong("aaz289", aaz289.longValue());
/* 816 */       List<Aa20> list_aa20 = query.list();
/* 817 */       if (list.size() != 1) {
/* 818 */         throw new AppException("鏌ヨ灞呬繚鐗规畩浜哄憳缂磋垂鏍囧噯寮傚父锛?);
/*     */       }
/* 820 */       Double eaa116 = ((Aa20)list_aa20.get(0)).getEaa116();
/* 821 */       String eaa118 = ((Aa20)list_aa20.get(0)).getEaa118();
/* 822 */       YearPolicyParaBS parabs = new YearPolicyParaBS();
/* 823 */       Double js = Double.valueOf(parabs.getYearPolicyPara(eaa118, aae001));
/* 824 */       return Double.valueOf(Math.floor(js.doubleValue() * eaa116.doubleValue() * year.longValue()));
/*     */     } 
/*     */     
/* 827 */     return Double.valueOf(0.0D);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\suburbiamgmt\bs\JubaoSpecialFundCalcBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
