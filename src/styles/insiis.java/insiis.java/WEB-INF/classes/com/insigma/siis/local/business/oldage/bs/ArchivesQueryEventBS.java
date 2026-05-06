/*     */ package WEB.com.insigma.siis.local.business.oldage.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.comm.CodeManager;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.accountmanage.entity.Ic12;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BankAccountInfoBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitPayBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FixBenefitItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.LandlessInfoDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Aa17;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac61;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac72;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Acd8;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.business.oldage.bs.AlertQueryDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.ArchivesQueryDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.ArchivesQueryPayDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitItemDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitOtherOncePayQueryDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.HistoryPayInfoDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.MonthPayDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.OldAccountDTO;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ic05;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ic09;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ic10;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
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
/*     */ 
/*     */ public class ArchivesQueryEventBS
/*     */   extends BSSupport
/*     */ {
/*     */   ArchivesQueryDTO archivesQueryDTO;
/*     */   
/*     */   public ArchivesQueryDTO retrieveArchives(Long aac001, String param1) throws AppException {
/*  55 */     HBSession sess = HBUtil.getHBSession();
/*  56 */     String sql_ic10 = null;
/*  57 */     if (param1.equals("RTTRMT_CALC_CORP")) {
/*  58 */       sql_ic10 = "from Ic10 t where t.id.aac001=:aac001 and t.id.aae140 in ('10','13','16') and t.id.aae140 not in (select b.eae003 from Acd7 b where b.aac001=:aac001 and b.eae003='10' and b.eac059='1003' and b.eac060='100305')";
/*     */     }
/*     */     else {
/*     */       
/*  62 */       sql_ic10 = "from Ic10 t where t.id.aac001=:aac001 and t.id.aae140 in ('11')";
/*     */     } 
/*  64 */     Query ic10Query = sess.createQuery(sql_ic10);
/*  65 */     ic10Query.setLong("aac001", aac001.longValue());
/*  66 */     if (!ic10Query.list().isEmpty()) {
/*  67 */       Ic10 ic10 = ic10Query.list().get(0);
/*  68 */       this.archivesQueryDTO = new ArchivesQueryDTO();
/*  69 */       this.archivesQueryDTO.setAac001(ic10.getId().getAac001());
/*  70 */       this.archivesQueryDTO.setAae140(ic10.getId().getAae140());
/*     */       
/*  72 */       this.archivesQueryDTO.setAic161(ic10.getAic161());
/*  73 */       this.archivesQueryDTO.setAic162(ic10.getAic162());
/*  74 */       this.archivesQueryDTO.setEic022(ic10.getEic022());
/*  75 */       this.archivesQueryDTO.setAae200(ic10.getAae200());
/*  76 */       this.archivesQueryDTO.setAae201(ic10.getAae201());
/*  77 */       this.archivesQueryDTO.setEic071(ic10.getEic071());
/*  78 */       this.archivesQueryDTO.setEic016(ic10.getEic016());
/*  79 */       this.archivesQueryDTO.setEic017(ic10.getEic017());
/*     */       
/*  81 */       this.archivesQueryDTO.setAac019(ic10.getAac019());
/*  82 */       this.archivesQueryDTO.setEac065(ic10.getEac065());
/*  83 */       this.archivesQueryDTO.setAae204(ic10.getAae204());
/*     */       
/*  85 */       this.archivesQueryDTO.setAaa152(ic10.getAaa152());
/*  86 */       this.archivesQueryDTO.setAac022(ic10.getAac022());
/*  87 */       this.archivesQueryDTO.setAae203(ic10.getAae203());
/*     */       
/*  89 */       this.archivesQueryDTO.setEic024(ic10.getEic024());
/*  90 */       this.archivesQueryDTO.setEic025(ic10.getEic025());
/*  91 */       this.archivesQueryDTO.setEic036(ic10.getEic036());
/*     */       
/*  93 */       this.archivesQueryDTO.setAae030(String.valueOf(ic10.getAae030()));
/*  94 */       this.archivesQueryDTO.setAae031(String.valueOf(ic10.getAae031()));
/*  95 */       this.archivesQueryDTO.setEic019(ic10.getEic019());
/*  96 */       this.archivesQueryDTO.setEic020(ic10.getEic020());
/*     */       
/*  98 */       this.archivesQueryDTO.setAaa154(ic10.getAaa154());
/*  99 */       this.archivesQueryDTO.setAac054(ic10.getAac054());
/*     */       
/* 101 */       this.archivesQueryDTO.setAac014(ic10.getAac014());
/* 102 */       this.archivesQueryDTO.setAac015(ic10.getAac015());
/* 103 */       this.archivesQueryDTO.setAac020(ic10.getAac020());
/* 104 */       this.archivesQueryDTO.setEic073(ic10.getEic073());
/* 105 */       this.archivesQueryDTO.setTda002(ic10.getTda002());
/* 106 */       if (ic10.getId().getAae140().equals("10")) {
/* 107 */         this.archivesQueryDTO.setEic112(ic10.getEic112());
/*     */       } else {
/* 109 */         this.archivesQueryDTO.setEic112(ic10.getEic009());
/*     */       } 
/*     */       
/* 112 */       this.archivesQueryDTO.setAic164(ic10.getAic164());
/* 113 */       this.archivesQueryDTO.setAic165(ic10.getAic165());
/* 114 */       this.archivesQueryDTO.setAic167(ic10.getAic167());
/*     */       
/* 116 */       this.archivesQueryDTO.setEic072(ic10.getEic072());
/* 117 */       this.archivesQueryDTO.setEac152(ic10.getEac152());
/* 118 */       this.archivesQueryDTO.setEic027(ic10.getEic027());
/*     */       
/* 120 */       this.archivesQueryDTO.setEic081(ic10.getEic081());
/* 121 */       this.archivesQueryDTO.setEic083(ic10.getEic083());
/*     */       
/* 123 */       if (ic10.getEac304() == null) {
/* 124 */         this.archivesQueryDTO.setEac304(Long.valueOf(0L));
/*     */       } else {
/* 126 */         this.archivesQueryDTO.setEac304(ic10.getEac304());
/*     */       } 
/*     */ 
/*     */       
/* 130 */       if (!ic10.getEac115().equals("0")) {
/* 131 */         this.archivesQueryDTO.setEac115(ic10.getEac115());
/*     */       }
/* 133 */       this.archivesQueryDTO.setEae035(ic10.getEae035());
/* 134 */       this.archivesQueryDTO.setEic035(ic10.getEic035());
/*     */       
/* 136 */       this.archivesQueryDTO.setAae013(ic10.getAae013());
/*     */       
/* 138 */       this.archivesQueryDTO.setEic090(ic10.getEic090());
/* 139 */       this.archivesQueryDTO.setEic091(ic10.getEic091());
/* 140 */       this.archivesQueryDTO.setEic092(ic10.getEic092());
/* 141 */       this.archivesQueryDTO.setEac310(ic10.getEac310());
/*     */       
/* 143 */       if (ic10.getEic097() == null) {
/* 144 */         this.archivesQueryDTO.setEic097(Long.valueOf(0L));
/*     */       } else {
/* 146 */         this.archivesQueryDTO.setEic097(ic10.getEic097());
/*     */       } 
/*     */       
/* 149 */       if (ic10.getEic028() != null || !"".equals(ic10.getEic028())) {
/* 150 */         this.archivesQueryDTO.setEic028(ic10.getEic028());
/*     */       }
/* 152 */       if (ic10.getEic033() != null || !"".equals(ic10.getEic033())) {
/* 153 */         this.archivesQueryDTO.setEic033(ic10.getEic033());
/*     */       }
/* 155 */       if (ic10.getEic034() != null || !"".equals(ic10.getEic034())) {
/* 156 */         this.archivesQueryDTO.setEic034(ic10.getEic034());
/*     */       }
/*     */     } else {
/* 159 */       throw new AppException("璇ヤ汉鍛樹笉浜彈鍏昏€佸緟閬?);
/*     */     } 
/*     */     
/* 162 */     String sql_ac60 = null;
/* 163 */     if (param1.equals("RTTRMT_CALC_CORP")) {
/* 164 */       sql_ac60 = "from Ac60 t where t.id.aac001=:aac001 and aae116='0' and t.id.eae003 in ('10','13','16')  and t.id.eae003 not in (select b.eae003 from Acd7 b where b.aac001=:aac001 and b.eae003='10' and b.eac059='1003' and b.eac060='100305')";
/*     */     } else {
/* 166 */       sql_ac60 = "from Ac60 t where t.id.aac001=:aac001 and t.id.eae003 in ('11')";
/*     */     } 
/* 168 */     Query ac60Query = sess.createQuery(sql_ac60);
/* 169 */     ac60Query.setLong("aac001", aac001.longValue());
/* 170 */     Ac60 ac60 = new Ac60();
/* 171 */     if (param1.equals("RTTRMT_CALC_CORP") && ac60Query.list().isEmpty()) {
/* 172 */       sql_ac60 = "from Ac60 t where t.id.aac001=:aac001 and t.id.eae003 in ('10','13','16')  and t.id.eae003 not in (select b.eae003 from Acd7 b where b.aac001=:aac001 and b.eae003='10' and b.eac059='1003' and b.eac060='100305')";
/* 173 */       ac60Query = sess.createQuery(sql_ac60);
/* 174 */       ac60Query.setLong("aac001", aac001.longValue());
/*     */     } 
/* 176 */     if (ac60Query.list().isEmpty()) {
/* 177 */       throw new AppException("璇ヤ汉鍛樹笉浜彈鍏昏€佸緟閬?);
/*     */     }
/* 179 */     ac60 = ac60Query.list().get(0);
/*     */     
/* 181 */     this.archivesQueryDTO.setEae003(ac60.getId().getEae003());
/* 182 */     this.archivesQueryDTO.setEae007(ac60.getEae007());
/* 183 */     this.archivesQueryDTO.setAae116(ac60.getAae116());
/* 184 */     this.archivesQueryDTO.setEab009(ac60.getEab009());
/* 185 */     this.archivesQueryDTO.setEab030(ac60.getEab030());
/* 186 */     this.archivesQueryDTO.setAae006(ac60.getAae006());
/* 187 */     this.archivesQueryDTO.setAae005(ac60.getAae005());
/* 188 */     this.archivesQueryDTO.setAae007(ac60.getAae007());
/* 189 */     this.archivesQueryDTO.setAae008(ac60.getAae008());
/* 190 */     this.archivesQueryDTO.setAae010(ac60.getAae010());
/* 191 */     this.archivesQueryDTO.setEaz049(ac60.getEaz049());
/*     */     
/* 193 */     Ab01 ab01 = (Ab01)sess.load(Ab01.class, ac60.getAaz001());
/* 194 */     this.archivesQueryDTO.setAab001(ab01.getAab001());
/*     */     
/* 196 */     List<FixBenefitItemDTO> oldLst = BenefitPayBS.retrieveFixBenefitItems(
/* 197 */         aac001, ac60.getId().getEae003());
/* 198 */     List<BenefitItemDTO> items = new ArrayList<BenefitItemDTO>();
/*     */     
/* 200 */     for (FixBenefitItemDTO fixBenefitItemDTO : oldLst) {
/*     */       
/* 202 */       BenefitItemDTO benefitItemDTO = new BenefitItemDTO();
/* 203 */       benefitItemDTO.setAaa036(fixBenefitItemDTO.getAaa036());
/* 204 */       benefitItemDTO.setAae019(fixBenefitItemDTO.getAae019());
/*     */       
/* 206 */       String sql_aa17 = "from Aa17 t where t.aaa036=:aaa036";
/* 207 */       Query Query_aa17 = sess.createQuery(sql_aa17);
/* 208 */       Query_aa17.setString("aaa036", fixBenefitItemDTO.getAaa036());
/* 209 */       Aa17 aa17 = (Aa17)Query_aa17.uniqueResult();
/* 210 */       benefitItemDTO.setAaa037(aa17.getAaa037());
/* 211 */       benefitItemDTO.setEae005(aa17.getEae005());
/*     */       
/* 213 */       Ac61 ac61 = HBUtil.getHBSession().createQuery(
/* 214 */           "from Ac61 where aac001=:aac001 and aaa036=:aaa036")
/* 215 */         .setLong("aac001", aac001.longValue()).setString("aaa036", 
/* 216 */           fixBenefitItemDTO.getAaa036()).list().get(0);
/* 217 */       benefitItemDTO.setAae041(ac61.getAae041());
/* 218 */       benefitItemDTO.setAae042(ac61.getAae042());
/* 219 */       benefitItemDTO.setAae013(ac61.getAae013());
/* 220 */       benefitItemDTO.setFlag("0");
/*     */       
/* 222 */       items.add(benefitItemDTO);
/*     */     } 
/*     */ 
/*     */     
/* 226 */     CommonQueryBS query = new CommonQueryBS();
/* 227 */     query.setConnection(sess.connection());
/* 228 */     StringBuffer sql = new StringBuffer();
/* 229 */     sql.append("SELECT y.aaa036,y.aaa037,x.ksny aae041,x.jsny aae042,x.aae019,'1' flag FROM (SELECT b.aaa036,min(b.eac064) ksny,MAX(b.eac064) jsny,sum(b.aae019) aae019 FROM ac82 a,ac83 b WHERE a.aac001=" + 
/*     */         
/* 231 */         aac001 + " AND a.aae002=" + (new SysCal()).getPyym() + " AND a.eae014='1'" + 
/* 232 */         " AND a.eae003 IN ('10','11','13','16') AND a.eaz047=b.eaz047 and a.aae145='11' and a.eaz035=0 " + 
/* 233 */         " GROUP BY b.aaa036) x,aa17 y WHERE x.aaa036=y.aaa036 and y.eae003 IN ('10','11','13','16') order by x.aaa036");
/*     */ 
/*     */ 
/*     */     
/* 237 */     query.setQuerySQL(sql.toString());
/* 238 */     Vector<?> vector = query.query();
/* 239 */     Iterator<?> iterator = vector.iterator();
/* 240 */     while (iterator.hasNext()) {
/* 241 */       HashMap tmp = (HashMap)iterator.next();
/* 242 */       BenefitItemDTO benefitItemDTO = new BenefitItemDTO();
/* 243 */       CopyIgnoreProperty.copyHashMap(tmp, benefitItemDTO);
/* 244 */       items.add(benefitItemDTO);
/*     */     } 
/*     */     
/* 247 */     this.archivesQueryDTO.setOldLst(items);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 252 */     Query queryIc10 = sess.createQuery("from Ic10 a where a.id.aac001=:aac001 and a.eic037='1'");
/* 253 */     queryIc10.setLong("aac001", aac001.longValue());
/* 254 */     if (queryIc10.list().isEmpty()) {
/*     */       
/* 256 */       this.archivesQueryDTO.setEic037("0");
/*     */     }
/*     */     else {
/*     */       
/* 260 */       this.archivesQueryDTO.setEic037("1");
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 265 */     BankAccountInfoBS bankbs = new BankAccountInfoBS();
/* 266 */     LandlessInfoDTO dto = bankbs.loadLandFeeList(aac001);
/* 267 */     this.archivesQueryDTO.setEic019(dto.getEic019());
/* 268 */     this.archivesQueryDTO.setEic020(dto.getEic020());
/* 269 */     this.archivesQueryDTO.setAae030(dto.getAae030());
/* 270 */     this.archivesQueryDTO.setAae031(dto.getAae031());
/*     */     
/* 272 */     return this.archivesQueryDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public List<MonthPayDTO> retriveMonthPayInfo(Long aac001) throws AppException {
/* 278 */     List<Acd8> acd8Lst = 
/* 279 */       HBUtil.getHBSession()
/* 280 */       .createQuery(
/* 281 */         "from Ac82 t where t.aac001=:aac001 and t.eae003 in('10','11','13','16') order by t.aae002")
/* 282 */       .setLong("aac001", aac001.longValue()).list();
/* 283 */     List<MonthPayDTO> MonthPayLst = new ArrayList<MonthPayDTO>();
/* 284 */     for (int i = 0; i < acd8Lst.size(); i++) {
/* 285 */       MonthPayDTO monthPayDTO = new MonthPayDTO();
/* 286 */       BeanUtil.propertyCopy(acd8Lst.get(i), monthPayDTO);
/* 287 */       MonthPayLst.add(monthPayDTO);
/*     */     } 
/* 289 */     return MonthPayLst;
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
/*     */   public List<HistoryPayInfoDTO> retrieveHisPayInfo(Long aac001, Long eaz047) {
/* 301 */     Query query = 
/* 302 */       HBUtil.getHBSession()
/* 303 */       .createQuery(
/* 304 */         "select t.aae002,t.aae145,m.eac064,m.aaa036,m.aae019,x.aaa037,x.eae004 from Ac82 t,Ac83 m,Aa17 x,Acd8 y where t.eae003 in ('10','11','13','16') and y.eaz070=:eaz070 and t.eaz070=y.eaz070 and t.aac001=:aac001 and t.eaz047=m.eaz047 and m.aaa036=x.aaa036 order by t.aae002, t.aae145, m.aaa036 desc  ,m.eac064 asc");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 315 */     query.setLong("aac001", aac001.longValue());
/* 316 */     query.setLong("eaz070", eaz047.longValue());
/* 317 */     List<?> list = query.list();
/* 318 */     List<HistoryPayInfoDTO> hisPayInfoLst = new ArrayList<HistoryPayInfoDTO>();
/* 319 */     for (int i = 0; i < list.size(); i++) {
/* 320 */       HistoryPayInfoDTO historyPayInfoDTO = new HistoryPayInfoDTO();
/* 321 */       historyPayInfoDTO.setAae002(Long.valueOf(
/* 322 */             String.valueOf(((Object[])list.get(i))[0])));
/* 323 */       historyPayInfoDTO.setAae145(
/* 324 */           String.valueOf(((Object[])list.get(i))[1]));
/* 325 */       historyPayInfoDTO.setEac064(Long.valueOf(
/* 326 */             String.valueOf(((Object[])list.get(i))[2])));
/* 327 */       historyPayInfoDTO.setAaa036(
/* 328 */           String.valueOf(((Object[])list.get(i))[3]));
/* 329 */       historyPayInfoDTO.setAaa037(
/* 330 */           String.valueOf(((Object[])list.get(i))[5]));
/* 331 */       historyPayInfoDTO.setAae019(Double.valueOf(
/* 332 */             String.valueOf(((Object[])list.get(i))[4])));
/*     */ 
/*     */       
/* 335 */       String eae004 = String.valueOf(((Object[])list.get(i))[6]);
/* 336 */       if (historyPayInfoDTO.getAae002().longValue() > historyPayInfoDTO.getEac064().longValue()) {
/* 337 */         historyPayInfoDTO.setFlag("琛ュ彂");
/*     */       }
/* 339 */       else if (eae004.equals("1")) {
/* 340 */         historyPayInfoDTO.setFlag("琛ュ彂");
/*     */       } else {
/* 342 */         historyPayInfoDTO.setFlag("");
/*     */       } 
/*     */ 
/*     */       
/* 346 */       hisPayInfoLst.add(historyPayInfoDTO);
/*     */     } 
/*     */     
/* 349 */     return hisPayInfoLst;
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
/*     */   public List<OldAccountDTO> retrieveOldAccountInfo(Long aac001) throws AppException {
/* 364 */     Query query = HBUtil.getHBSession().createQuery(
/* 365 */         "from Ic12 t where t.aac001=:aac001 and t.aae140 in ('10','11','13','16') order by t.aae001 desc");
/* 366 */     query.setLong("aac001", aac001.longValue());
/* 367 */     List<OldAccountDTO> oldAccount = new ArrayList<OldAccountDTO>();
/* 368 */     if (!query.list().isEmpty()) {
/* 369 */       for (int i = 0; i < query.list().size(); i++) {
/* 370 */         Ic12 ic12 = query.list().get(i);
/* 371 */         OldAccountDTO oldAccountDTO = new OldAccountDTO();
/* 372 */         BeanUtil.propertyCopy(ic12, oldAccountDTO);
/* 373 */         oldAccount.add(oldAccountDTO);
/*     */       } 
/*     */     }
/* 376 */     return oldAccount;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<ArchivesQueryPayDTO> retriveMonthPayInfo1(Long aac001, String bgAae002, String edAae002, String param1) throws AppException {
/* 383 */     HBSession sess = HBUtil.getHBSession();
/* 384 */     String sql_ic09 = "from Ic09 t where t.aac001=:aac001 and t.aae140='10' and t.eic081='05'";
/* 385 */     Query ic09Query = sess.createQuery(sql_ic09);
/* 386 */     ic09Query.setLong("aac001", aac001.longValue());
/* 387 */     List<Ic09> list_ic09 = ic09Query.list();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 393 */     List<ArchivesQueryPayDTO> list = new ArrayList<ArchivesQueryPayDTO>();
/* 394 */     CommonQueryBS query = new CommonQueryBS();
/* 395 */     query.setConnection(sess.connection());
/*     */     
/* 397 */     String sql = null;
/* 398 */     if (param1.equals("RTTRMT_CALC_CORP")) {
/*     */       
/* 400 */       sql = "select t.eaz070,t.aae002,t.eac046,t.eac063,t.eic013,t.aae145,t.aae008,t.aae010,t.eaz049,t.aae009, c.aab001,d.aab004,to_char(a.aic162,'yyyyMMdd') aic162,b.eae007, decode(t.eae003,'10',decode(nvl((a.eic022),0),0,'',decode(sign(mod((a.eic022),12)-9),1,floor((a.eic022)/12)||'.'||mod((a.eic022),12),floor((a.eic022)/12)||'.0'||mod((a.eic022),12))), decode(nvl((a.aae200+a.aae201),0),0,'',decode(sign(mod((a.aae200+a.aae201),12)-9),1,floor((a.aae200+a.aae201)/12)||'.'||mod((a.aae200+a.aae201),12),floor((a.aae200+a.aae201)/12)||'.0'||mod((a.aae200+a.aae201),12)))) eic022, decode(t.eae003,'13',a.eac115,'') eac115 from acd8 t,ic10 a,ac60 b,ab01 c,ae10 d  where t.aac001=" + 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 406 */         aac001 + " and t.aac001=a.aac001 and t.aac001=b.aac001 and t.eae003 in ('10','13','16') and t.eae003=a.aae140 and a.aae140=b.eae003 and c.aaz001=b.aaz001 and d.aaz001=c.aaz001 and t.aae145='11'";
/*     */     }
/*     */     else {
/*     */       
/* 410 */       sql = "select t.eaz070,t.aae002,t.eac046,t.eac063,t.eic013,t.aae145,t.aae008,t.aae010,t.eaz049,t.aae009, c.aab001,d.aab004,to_char(a.aic162,'yyyyMMdd') aic162,b.eae007, '' eic022,'' eac115 from acd8 t,ic10 a,ac60 b,ab01 c,ae10 d  where t.aac001=" + 
/*     */ 
/*     */ 
/*     */         
/* 414 */         aac001 + " and t.aac001=a.aac001 and t.aac001=b.aac001 and t.eae003 in ('11') and t.eae003=a.aae140 and a.aae140=b.eae003 and c.aaz001=b.aaz001 and d.aaz001=c.aaz001 and t.aae145='11'";
/*     */     } 
/*     */ 
/*     */     
/* 418 */     if (bgAae002 != null && !bgAae002.equals("")) {
/* 419 */       sql = String.valueOf(sql) + " and t.aae002 >=" + bgAae002;
/*     */     }
/*     */     
/* 422 */     if (edAae002 != null && !edAae002.equals("")) {
/* 423 */       sql = String.valueOf(sql) + " and t.aae002 <=" + edAae002;
/*     */     }
/*     */     
/* 426 */     sql = String.valueOf(sql) + " order by t.aae002 desc,eac046 asc";
/*     */     
/* 428 */     query.setQuerySQL(sql.toString());
/* 429 */     Vector<?> vector = query.query();
/* 430 */     Iterator<?> iterator = vector.iterator();
/* 431 */     while (iterator.hasNext()) {
/* 432 */       HashMap tmp = (HashMap)iterator.next();
/* 433 */       ArchivesQueryPayDTO dto = new ArchivesQueryPayDTO();
/* 434 */       CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 435 */       if (!list_ic09.isEmpty()) {
/* 436 */         Ic09 ic09 = list_ic09.get(0);
/* 437 */         if (dto.getAae002().longValue() < ic09.getAae002().longValue()) {
/* 438 */           double eic022y = Arith.round((new Double(dto.getEic022())).doubleValue(), 0) * 12.0D;
/* 439 */           double eic022m = Arith.sub((new Double(dto.getEic022())).doubleValue(), Arith.round((new Double(dto.getEic022())).doubleValue(), 0)) * 100.0D;
/* 440 */           double eic022 = eic022y + eic022m;
/* 441 */           double eic022n = eic022 - ic09.getEic083().longValue();
/* 442 */           dto.setEic022(Double.toString(Math.floor(eic022n / 12.0D) + Arith.round((eic022n - Math.floor(eic022n / 12.0D) * 12.0D) * 0.01D, 2)));
/*     */         } 
/*     */       } 
/* 445 */       list.add(dto);
/*     */     } 
/*     */     
/* 448 */     return list;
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
/*     */   public List<AlertQueryDTO> AlertQuery(Long aac001) throws AppException {
/* 463 */     List<AlertQueryDTO> list1 = new ArrayList<AlertQueryDTO>();
/* 464 */     HBSession sess = HBUtil.getHBSession();
/* 465 */     CommonQueryBS query = new CommonQueryBS();
/* 466 */     query.setConnection(sess.connection());
/* 467 */     StringBuffer sql = new StringBuffer();
/* 468 */     sql.append("select b.eic021,b.aae002,c.eae001,c.eae016,c.eae017,c.eae018,c.eae015,d.operatorname aae011,to_char(e.aae036,'yyyy-mm-dd hh24:mi:ss') aae036  from ac60 a,acd3 b,acd4 c,sysuser d,sbds_userlog e,OPERATIONAUDIT f where b.aaz308=c.aaz308 and a.aac001= " + 
/*     */ 
/*     */         
/* 471 */         aac001 + 
/* 472 */         " and a.eae003 in ('10','11','13','16') and a.aac001=b.aac001 and a.aaz159=b.aaz159 " + 
/* 473 */         "  and f.seno=b.aaz002 and f.opseno=e.opseno and e.aae011=d.username " + 
/* 474 */         " order by aae002 desc ");
/*     */     
/* 476 */     query.setQuerySQL(sql.toString());
/* 477 */     Vector<?> vector = query.query();
/* 478 */     Iterator<?> iterator = vector.iterator();
/* 479 */     while (iterator.hasNext()) {
/* 480 */       HashMap tmp = (HashMap)iterator.next();
/* 481 */       AlertQueryDTO dto = new AlertQueryDTO();
/* 482 */       CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 483 */       list1.add(dto);
/*     */     } 
/*     */     
/* 486 */     for (AlertQueryDTO dto : list1) {
/* 487 */       if (dto.getEae015().equals("AAE200") || dto.getEae015().equals("AAE201") || dto.getEae015().equals("EIC022")) {
/* 488 */         dto.setEae017(String.valueOf((new Long(dto.getEae017())).longValue() / 12L) + "骞? + ((new Long(dto.getEae017())).longValue() % 12L) + "鏈?);
/* 489 */         dto.setEae018(String.valueOf((new Long(dto.getEae018())).longValue() / 12L) + "骞? + ((new Long(dto.getEae018())).longValue() % 12L) + "鏈?); continue;
/*     */       } 
/* 491 */       if (dto.getEae017() != null) {
/* 492 */         dto.setEae017(CodeManager.getValueByCode(dto.getEae015(), dto.getEae017()));
/*     */       }
/* 494 */       if (dto.getEae018() != null) {
/* 495 */         dto.setEae018(CodeManager.getValueByCode(dto.getEae015(), dto.getEae018()));
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/* 500 */     return list1;
/*     */   }
/*     */   
/*     */   public ArchivesQueryDTO finddeadperson(Long aac001) throws AppException {
/* 504 */     ArchivesQueryDTO deaddto = new ArchivesQueryDTO();
/* 505 */     if (aac001 != null) {
/* 506 */       HBSession sess = HBUtil.getHBSession();
/* 507 */       String sql_ic05 = null;
/* 508 */       String sql_ac72 = null;
/* 509 */       sql_ic05 = "from Ic05 t where t.aac001=:aac001 ";
/*     */       
/* 511 */       Query ic05Query = sess.createQuery(sql_ic05);
/* 512 */       ic05Query.setLong("aac001", aac001.longValue());
/* 513 */       if (!ic05Query.list().isEmpty()) {
/* 514 */         Ic05 ic05 = ic05Query.list().get(0);
/*     */         
/* 516 */         CopyIgnoreProperty.copy(ic05, deaddto);
/* 517 */         if (ic05.getEac157() != null) {
/* 518 */           deaddto.setEac157(DateUtil.dateToNormalString(ic05.getEac157()));
/*     */         }
/*     */ 
/*     */         
/* 522 */         sql_ac72 = "from Ac72 t where t.aaz308=:aaz308 ";
/* 523 */         Query ac72Query = sess.createQuery(sql_ac72);
/* 524 */         ac72Query.setLong("aaz308", ic05.getAaz308().longValue());
/* 525 */         Ac72 ac72 = ac72Query.list().get(0);
/* 526 */         CopyIgnoreProperty.copy(ac72, deaddto);
/*     */       } 
/*     */     } 
/* 529 */     return deaddto;
/*     */   }
/*     */   
/*     */   public List<BenefitOtherOncePayQueryDTO> BenefitOtherOncePay(Long aac001) throws AppException {
/* 533 */     List<BenefitOtherOncePayQueryDTO> list1 = new ArrayList<BenefitOtherOncePayQueryDTO>();
/* 534 */     HBSession sess = HBUtil.getHBSession();
/* 535 */     CommonQueryBS query = new CommonQueryBS();
/* 536 */     query.setConnection(sess.connection());
/* 537 */     StringBuffer sql = new StringBuffer();
/* 538 */     sql.append("select t.aae002 ,T.aae042,( select B.AAA103  from AA10 B where B.aaa100='EIC023'  AND B.AAA102=T.EIC023) eic023,  T.eac046 ,T.aae013,(select B.AAA103  from AA10 B where B.aaa100='AAE145'  AND B.AAA102=A.AAE145) aae145,(select B.AAA103  from AA10 B where B.aaa100='EAE021'  AND B.AAA102=A.EAE021) eae021,A.aae133,A.aae136  ,(select t.operatorname from SYSUSER t where t.username=b.aae011)  aae011 ,b.aae217 aae036             from IC06 t ,ac72 a,ae02 b where t.aaz002=b.aaz002 and b.AAE016='1' and  t.aae140 in ('10','11','13','16')  and t.aaz308=a.aaz308 and t.aac001=" + aac001);
/* 539 */     query.setQuerySQL(sql.toString());
/*     */     
/* 541 */     Vector<?> vector = query.query();
/* 542 */     Iterator<?> iterator = vector.iterator();
/* 543 */     while (iterator.hasNext()) {
/* 544 */       HashMap tmp = (HashMap)iterator.next();
/* 545 */       BenefitOtherOncePayQueryDTO dto = new BenefitOtherOncePayQueryDTO();
/* 546 */       CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 547 */       list1.add(dto);
/*     */     } 
/* 549 */     return list1;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\oldage\bs\ArchivesQueryEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
