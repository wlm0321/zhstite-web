/*     */ package WEB.com.insigma.siis.local.module.maternitymgmt.benefitsubsidymonthly;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PropertyAlterDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Aa17;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.bs.YearPolicyParaBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.PersonnelCollectBS;
/*     */ import com.insigma.siis.local.business.maternity.bs.MaternityBenefitDTO;
/*     */ import com.insigma.siis.local.business.maternity.bs.dwysDTO;
/*     */ import com.insigma.siis.local.business.maternity.entity.Ma01;
/*     */ import com.insigma.siis.local.business.maternity.entity.Mc09;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.bs.AllocateMonthlyDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.entity.Kf12;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.entity.Kf20;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.entity.Kb01;
/*     */ import com.insigma.siis.local.module.maternitymgmt.benefitsubsidymonthly.BenefitMonthlyDTO;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.SQLException;
/*     */ import java.text.SimpleDateFormat;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Date;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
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
/*     */ 
/*     */ 
/*     */ public class BenefitMonthlyVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<?> query0(String hql) throws AppException {
/*  54 */     StringBuffer sql = new StringBuffer();
/*  55 */     sql.append(hql);
/*  56 */     HBSession sess = HBUtil.getHBSession();
/*  57 */     SQLQuery sQLQuery = sess.createSQLQuery(sql.toString());
/*  58 */     List<?> list = sQLQuery.list();
/*     */     
/*  60 */     return list;
/*     */   }
/*     */   
/*     */   public void save(BenefitMonthlyDTO bdto) throws AppException, SQLException {
/*  64 */     JSONArray jList = JSONArray.fromObject(bdto.getGrid1Data());
/*  65 */     for (int i = 0; i < jList.size(); i++) {
/*  66 */       JSONObject jObj = jList.getJSONObject(i);
/*  67 */       boolean checked = jObj.getBoolean("check");
/*  68 */       if (checked) {
/*  69 */         SimpleDateFormat sdf = new SimpleDateFormat("yyyyMM");
/*  70 */         Long aae002 = Long.valueOf(Long.parseLong(sdf.format(new Date())));
/*  71 */         Long aaz308 = Long.valueOf(jObj.getLong("aaz308"));
/*     */ 
/*     */         
/*  74 */         String aaa121 = "M10011";
/*  75 */         Long aaz002 = BusinessLogBS.initializeBusLog(aaa121, "2");
/*  76 */         Long aaz3081 = BusinessLogBS.initializeBusEvent(aaz002, "MC09");
/*     */         
/*  78 */         HBSession session = HBUtil.getHBSession();
/*  79 */         String sql0 = "SELECT 1 FROM kc25_sy a,ac01 b,ac02 c,ac20 d,kc29 e,mc08 f where a.aac001=b.aac001 and a.aac001=c.aac001 and d.aae140=40 and d.aac031=1 and a.aac001=d.aac001 and a.aaz217=e.aaz217 and ((a.aaz217=f.aaz217 and a.aka130=52) or (a.aaz216=f.aaz217 and a.aka130=51)) and a.aaz308=" + 
/*  80 */           aaz308;
/*  81 */         SQLQuery sQLQuery = session.createSQLQuery(sql0.toString());
/*  82 */         if (!sQLQuery.list().isEmpty()) {
/*  83 */           String sql1 = "SELECT b.aac001,NVL(b.amc020,to_date('2019-12-20','yyyy-MM-dd')) as amc020,c.aaz001,d.amc026,b.akc196 as amc024,b.amc028,d.aae101 as amc030 FROM kc25_Sy a,kc29 b,ac20 c,mc08 d WHERE a.aaz217=b.aaz217 AND a.aac001=c.aac001 and c.aae140=40 and c.aac031=1 and ((a.aaz217=d.aaz217 and a.aka130=52) or (a.aaz216=d.aaz217 and a.aka130=51)) AND a.aaz308=" + 
/*     */             
/*  85 */             aaz308;
/*     */           
/*  87 */           SQLQuery sQLQuery1 = session.createSQLQuery(sql1.toString());
/*  88 */           if (sQLQuery1.list().isEmpty()) {
/*  89 */             throw new AppException("鑾峰彇淇℃伅澶辫触!");
/*     */           }
/*  91 */           Object[] obj = sQLQuery1.list().iterator().next();
/*  92 */           Mc09 mc09 = new Mc09();
/*  93 */           mc09.setAac001(Long.valueOf(Long.parseLong(obj[0].toString())));
/*     */           
/*  95 */           mc09.setAaz001(Long.valueOf(Long.parseLong(obj[2].toString())));
/*  96 */           mc09.setAmc026(obj[3].toString());
/*  97 */           mc09.setAmc024(obj[4].toString());
/*  98 */           mc09.setAmc028(Long.valueOf(Long.parseLong(obj[5].toString())));
/*  99 */           mc09.setAmc030(obj[6].toString());
/*     */           
/* 101 */           String amc020 = obj[1].toString();
/*     */ 
/*     */           
/* 104 */           if (checkContinuousCollect(mc09.getAac001(), amc020) || !checkContinuousCollect(mc09.getAac001(), amc020)) {
/*     */             
/* 106 */             Double emc001 = get12AveragePay(mc09.getAac001(), amc020, mc09.getAaz001());
/*     */             
/* 108 */             Double eac044 = calcMaternityBenefit2(mc09.getAmc026(), mc09.getAmc024(), mc09.getAmc028(), emc001, amc020, mc09.getAmc030());
/* 109 */             Double eac045 = calcMaternityBenefit(mc09.getAmc026(), mc09.getAmc024(), mc09.getAmc028(), emc001, amc020, mc09.getAmc030());
/*     */ 
/*     */             
/* 112 */             CallableStatement proc = session.connection().prepareCall("{ call sim_medicaresy.p_Subsidymonthly(?,?,?,?,?,?,?,?,?) }");
/* 113 */             proc.setLong(1, Long.valueOf(aaz308.longValue()).longValue());
/* 114 */             proc.setLong(2, aaz3081.longValue());
/* 115 */             proc.setLong(3, aaz002.longValue());
/* 116 */             proc.setLong(4, Long.valueOf(aae002.longValue()).longValue());
/* 117 */             proc.setDouble(5, emc001.doubleValue());
/* 118 */             proc.setDouble(6, eac044.doubleValue());
/* 119 */             proc.setDouble(7, eac045.doubleValue());
/* 120 */             proc.registerOutParameter(8, 4);
/* 121 */             proc.registerOutParameter(9, 12);
/* 122 */             proc.execute();
/* 123 */             if (proc.getInt(8) < 0) {
/* 124 */               throw new AppException(proc.getString(9));
/*     */             }
/* 126 */             if (proc != null) {
/* 127 */               proc.close();
/*     */             }
/*     */             
/* 130 */             String sql = "update kc25_Sy set ekz025='2' where ekz025='1' and aaz308=" + aaz308;
/* 131 */             HBUtil.executeUpdate(sql.toString());
/*     */           } else {
/* 133 */             throw new AppException("鍙備繚浜哄憳鏈繛缁即璐规弧12涓湀!");
/*     */           } 
/*     */         } else {
/*     */           
/* 137 */           throw new AppException("鑾峰彇浜哄憳鐢熻偛淇℃伅鍑洪敊锛屼俊鎭笉瀹屾暣!");
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */   public void save0(String msg) throws AppException, SQLException {
/* 143 */     if (msg != null && msg != "") {
/* 144 */       String eke111_bg = msg.substring(0, 8);
/* 145 */       String eke111_ed = msg.substring(8, 16);
/* 146 */       String aae002 = msg.substring(16, 22);
/* 147 */       String aaz308 = msg.substring(22);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 153 */       String aaa121 = "M10011";
/* 154 */       Long aaz002 = BusinessLogBS.initializeBusLog(aaa121, "2");
/* 155 */       Long aaz3081 = BusinessLogBS.initializeBusEvent(aaz002, "MC09");
/*     */       
/* 157 */       HBSession session = HBUtil.getHBSession();
/* 158 */       String sql0 = "SELECT 1 FROM kc25_sy a,ac01 b,ac02 c,ac20 d,kc29 e,mc08 f where a.aac001=b.aac001 and a.aac001=c.aac001 and a.aac001=d.aac001 and a.aaz217=e.aaz217 and a.aaz217=f.aaz217 and a.aaz308=" + 
/* 159 */         aaz308;
/* 160 */       SQLQuery sQLQuery = session.createSQLQuery(sql0.toString());
/* 161 */       if (!sQLQuery.list().isEmpty()) {
/* 162 */         String sql1 = "SELECT b.aac001,b.amc020,c.aaz001,d.amc026,b.akc196 as amc024,b.amc028,d.aae101 as amc030 FROM kc25_Sy a,kc29 b,ac20 c,mc08 d WHERE a.aaz217=b.aaz217 AND a.aac001=c.aac001 and a.aaz217=d.aaz217 AND a.aaz308=" + 
/*     */           
/* 164 */           aaz308;
/* 165 */         SQLQuery sQLQuery1 = session.createSQLQuery(sql1.toString());
/* 166 */         if (sQLQuery1.list().isEmpty()) {
/* 167 */           throw new AppException("鑾峰彇淇℃伅澶辫触!");
/*     */         }
/* 169 */         Object[] obj = sQLQuery1.list().iterator().next();
/* 170 */         Mc09 mc09 = new Mc09();
/* 171 */         mc09.setAac001(Long.valueOf(Long.parseLong(obj[0].toString())));
/*     */         
/* 173 */         mc09.setAaz001(Long.valueOf(Long.parseLong(obj[2].toString())));
/* 174 */         mc09.setAmc026(obj[3].toString());
/* 175 */         mc09.setAmc024(obj[4].toString());
/* 176 */         mc09.setAmc028(Long.valueOf(Long.parseLong(obj[5].toString())));
/* 177 */         mc09.setAmc030(obj[6].toString());
/*     */ 
/*     */ 
/*     */         
/* 181 */         if (checkContinuousCollect(mc09.getAac001(), obj[1].toString())) {
/*     */           
/* 183 */           Double emc001 = get12AveragePay(mc09.getAac001(), obj[1].toString(), mc09.getAaz001());
/*     */           
/* 185 */           String amc020 = obj[1].toString();
/*     */           
/* 187 */           if (amc020.isEmpty()) {
/* 188 */             amc020 = "2019-09-20";
/*     */           }
/* 190 */           Double eac044 = calcMaternityBenefit2(mc09.getAmc026(), mc09.getAmc024(), mc09.getAmc028(), emc001, amc020, mc09.getAmc030());
/* 191 */           Double eac045 = calcMaternityBenefit(mc09.getAmc026(), mc09.getAmc024(), mc09.getAmc028(), emc001, amc020, mc09.getAmc030());
/*     */ 
/*     */           
/* 194 */           CallableStatement proc = session.connection().prepareCall("{ call sim_medicaresy.p_Subsidymonthly(?,?,?,?,?,?,?,?,?) }");
/* 195 */           proc.setLong(1, Long.valueOf(aaz308).longValue());
/* 196 */           proc.setLong(2, aaz3081.longValue());
/* 197 */           proc.setLong(3, aaz002.longValue());
/* 198 */           proc.setLong(4, Long.valueOf(aae002).longValue());
/* 199 */           proc.setDouble(5, emc001.doubleValue());
/* 200 */           proc.setDouble(6, eac044.doubleValue());
/* 201 */           proc.setDouble(7, eac045.doubleValue());
/* 202 */           proc.registerOutParameter(8, 4);
/* 203 */           proc.registerOutParameter(9, 12);
/* 204 */           proc.execute();
/* 205 */           if (proc.getInt(8) < 0) {
/* 206 */             throw new AppException(proc.getString(9));
/*     */           }
/* 208 */           if (proc != null) {
/* 209 */             proc.close();
/*     */           }
/*     */           
/* 212 */           String sql = "update kc25_Sy set ekz025='2' where ekz025='1' and aaz308=" + aaz308;
/* 213 */           HBUtil.executeUpdate(sql.toString());
/*     */         } else {
/* 215 */           throw new AppException("鍙備繚浜哄憳鏈繛缁即璐规弧12涓湀!");
/*     */         } 
/*     */       } else {
/*     */         
/* 219 */         throw new AppException("鑾峰彇浜哄憳鐢熻偛淇℃伅鍑洪敊锛屼俊鎭笉瀹屾暣!");
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Double calcMaternityBenefit(String amc026, String amc024, Long amc028, Double emc001, String amc020, String amc030) throws AppException {
/* 227 */     Double eac045 = Double.valueOf(0.0D);
/*     */     
/* 229 */     List<MaternityBenefitDTO> benefitList = new ArrayList<MaternityBenefitDTO>();
/* 230 */     HBSession sess = HBUtil.getHBSession();
/* 231 */     if (amc030.equals("1")) {
/* 232 */       Long maternityTime = Long.valueOf(DateUtil.getYM(amc020).intValue());
/* 233 */       String eae012 = DateUtil.dateToCompactString(DateUtil.addMonths(DateUtil.parseDate(amc020), -1));
/* 234 */       String eae012Num = eae012.substring(4, 6);
/* 235 */       String queryString = "from Ma01 where amc026=:amc026 and (amc028=:amc028 or amc028 is null) and aae041<=:maternityTime and (:maternityTime<=aae042 or aae042 is null)and eae012 like '%" + eae012Num + "%'";
/* 236 */       Query query = sess.createQuery(queryString);
/* 237 */       query.setString("amc026", amc026);
/* 238 */       query.setLong("amc028", amc028.longValue());
/* 239 */       query.setLong("maternityTime", maternityTime.longValue());
/* 240 */       List<Ma01> list = query.list();
/* 241 */       if (list.size() <= 0) {
/* 242 */         throw new AppException("娌℃湁绗﹀悎鏉′欢鐨勫緟閬囦俊鎭紒");
/*     */       }
/* 244 */       for (int i = 0; i < list.size(); i++) {
/* 245 */         Ma01 ma01 = list.get(i);
/* 246 */         if (ma01.getAae041().longValue() > 10L) {
/* 247 */           MaternityBenefitDTO maternityBenefitDTO = new MaternityBenefitDTO();
/* 248 */           maternityBenefitDTO.setAaa036(ma01.getAaa036());
/* 249 */           if (ma01.getEae011().equals("0")) {
/* 250 */             Double localavg = Double.valueOf((new YearPolicyParaBS()).getYearPolicyPara("01", maternityTime));
/*     */             
/* 252 */             maternityBenefitDTO.setAaa036Name(getAaa036Name(ma01.getAaa036()));
/* 253 */             maternityBenefitDTO.setBenefit(Double.valueOf(Math.ceil(Arith.mul(ma01.getEae010().doubleValue(), Arith.div(localavg.doubleValue(), 12.0D))) * 10.0D / 10.0D));
/* 254 */           } else if (ma01.getEae011().equals("1")) {
/*     */             
/* 256 */             maternityBenefitDTO.setAaa036Name(getAaa036Name(ma01.getAaa036()));
/* 257 */             maternityBenefitDTO.setBenefit(Double.valueOf(Math.ceil(Arith.mul(ma01.getEae010().doubleValue(), emc001.doubleValue()) * 10.0D) / 10.0D));
/* 258 */             benefitList.add(maternityBenefitDTO);
/* 259 */           } else if (ma01.getEae011().equals("2")) {
/*     */             
/* 261 */             maternityBenefitDTO.setAaa036Name(getAaa036Name(ma01.getAaa036()));
/* 262 */             maternityBenefitDTO.setBenefit(ma01.getEae010());
/* 263 */             benefitList.add(maternityBenefitDTO);
/*     */           } 
/*     */           
/* 266 */           eac045 = maternityBenefitDTO.getBenefit();
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 271 */     return eac045;
/*     */   }
/*     */   public Double calcMaternityBenefit2(String amc026, String amc024, Long amc028, Double emc001, String amc020, String amc030) throws AppException {
/* 274 */     Double eac044 = Double.valueOf(0.0D);
/* 275 */     List<MaternityBenefitDTO> benefitList = new ArrayList<MaternityBenefitDTO>();
/* 276 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 278 */     Long maternityTime = Long.valueOf(DateUtil.getYM(amc020).intValue());
/* 279 */     String query1 = "from Ma01 where amc026=:amc024 and aae041<=:maternityTime and (:maternityTime<=aae042 or aae042 is null)";
/* 280 */     Query query2 = sess.createQuery(query1);
/* 281 */     query2.setString("amc024", amc024);
/* 282 */     query2.setLong("maternityTime", maternityTime.longValue());
/* 283 */     List<Ma01> list1 = query2.list();
/* 284 */     if (list1.size() <= 0) {
/* 285 */       throw new AppException("娌℃湁绗﹀悎鏉′欢鐨勫緟閬囦俊鎭紒");
/*     */     }
/* 287 */     MaternityBenefitDTO maternityBenefitDTO1 = new MaternityBenefitDTO();
/* 288 */     for (int i = 0; i < list1.size(); i++) {
/* 289 */       Ma01 ma = list1.get(i);
/* 290 */       maternityBenefitDTO1.setAaa036(ma.getAaa036());
/*     */       
/* 292 */       maternityBenefitDTO1.setAaa036Name(getAaa036Name(ma.getAaa036()));
/* 293 */       maternityBenefitDTO1.setBenefit(ma.getEae010());
/* 294 */       maternityBenefitDTO1.setBenefit2(ma.getEae010());
/* 295 */       benefitList.add(maternityBenefitDTO1);
/*     */     } 
/*     */     
/* 298 */     eac044 = maternityBenefitDTO1.getBenefit2();
/* 299 */     return eac044;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getAaa036Name(String aaa036) {
/* 304 */     HBSession sess = HBUtil.getHBSession();
/* 305 */     String aaa036Name = "";
/* 306 */     Query query = sess.createQuery("from Aa17  where aaa036 =:aaa036");
/* 307 */     query.setString("aaa036", aaa036);
/* 308 */     if (!query.list().isEmpty()) {
/* 309 */       Aa17 aa17 = query.list().get(0);
/* 310 */       aaa036Name = aa17.getAaa037();
/*     */     } 
/* 312 */     return aaa036Name;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Double get12AveragePay(Long aac001, String amc020, Long aaz001) throws AppException {
/* 318 */     int lastMonth = DateUtil.addMonths(DateUtil.getYM(amc020).intValue(), -1);
/* 319 */     Long aae003 = new Long(lastMonth);
/*     */ 
/*     */ 
/*     */     
/* 323 */     double salary = get12AveragePay(aac001, amc020, aaz001, aae003).doubleValue();
/*     */ 
/*     */     
/* 326 */     return Double.valueOf(salary);
/*     */   }
/*     */ 
/*     */   
/*     */   public Double get12AveragePay(Long aac001, String amc020, Long aaz001, Long aae003) throws AppException {
/* 331 */     HBSession session = HBUtil.getHBSession();
/* 332 */     Double salary = Double.valueOf(0.0D);
/* 333 */     if (DateUtil.getYM(amc020).intValue() < 201107) {
/*     */       
/* 335 */       PersonnelCollectBS personnelCollectBS = new PersonnelCollectBS();
/* 336 */       salary = Double.valueOf(personnelCollectBS.getSomePayFee(aac001, aae003));
/* 337 */     } else if (DateUtil.getYM(amc020).intValue() < 202001) {
/* 338 */       CommonQueryBS query = new CommonQueryBS();
/* 339 */       query.setConnection(session.connection());
/* 340 */       String sql = "select a.eaa023 from Ma02 a where a.aaz001=" + 
/* 341 */         aaz001 + 
/* 342 */         " and a.eaa021 = (select max(b.eaa021) from Ma02 b where b.aaz001=" + 
/* 343 */         aaz001 + " and b.eaa021 <=" + 
/* 344 */         DateUtil.getYM(amc020).intValue() + ")";
/* 345 */       query.setQuerySQL(sql);
/* 346 */       Vector<?> vector = query.query();
/* 347 */       Iterator<?> iterator = vector.iterator();
/* 348 */       if (iterator.hasNext()) {
/* 349 */         HashMap tmp = (HashMap)iterator.next();
/* 350 */         salary = Double.valueOf(tmp.get("eaa023").toString());
/*     */       } else {
/*     */         
/* 353 */         salary = Double.valueOf(0.0D);
/* 354 */         int begin = DateUtil.getYM(amc020).intValue() / 100 * 100 + 1;
/* 355 */         query = new CommonQueryBS();
/* 356 */         query.setConnection(session.connection());
/* 357 */         sql = "select round(nvl(sum(aic020),0)/nvl(sum(eac003),1),2) salary from Ac43 a where a.aaz001=" + 
/* 358 */           aaz001 + 
/* 359 */           "  and a.aae140 in ('10','11') and a.aae003>=" + 
/* 360 */           begin + 
/* 361 */           " and a.aae003<=" + 
/* 362 */           DateUtil.getYM(amc020).intValue();
/* 363 */         query.setQuerySQL(sql);
/* 364 */         vector = query.query();
/* 365 */         iterator = vector.iterator();
/* 366 */         if (iterator.hasNext()) {
/* 367 */           HashMap tmp = (HashMap)iterator.next();
/* 368 */           salary = Double.valueOf(tmp.get("salary").toString());
/*     */         } 
/*     */       } 
/*     */     } else {
/* 372 */       CommonQueryBS query = new CommonQueryBS();
/* 373 */       query.setConnection(session.connection());
/* 374 */       String sql = "SELECT aaz001,sum(EAC003) eac033 FROM ac43 WHERE aae140 ='20' and aac001=" + aac001 + " and aae003 between sbp_public.f_Add_Month(" + DateUtil.getYM(amc020).intValue() + ", -11) and sbp_public.f_Add_Month(" + DateUtil.getYM(amc020).intValue() + ", -1)  group by aaz001";
/* 375 */       query.setQuerySQL(sql);
/* 376 */       Vector<?> vector = query.query();
/* 377 */       Iterator<?> iterator = vector.iterator();
/* 378 */       List<dwysDTO> list = new ArrayList<dwysDTO>();
/* 379 */       if (iterator.hasNext()) {
/* 380 */         while (iterator.hasNext()) {
/* 381 */           HashMap tmp = (HashMap)iterator.next();
/* 382 */           dwysDTO dto = new dwysDTO();
/* 383 */           CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 384 */           list.add(dto);
/*     */         } 
/*     */       }
/*     */       
/* 388 */       Long aaz001_1 = Long.valueOf(0L);
/* 389 */       CommonQueryBS query2 = new CommonQueryBS();
/* 390 */       query2.setConnection(session.connection());
/* 391 */       String sql2 = "SELECT max(aaz001) aaz001 FROM ac43 WHERE aae140 ='20' and aac001=" + aac001 + " and aae003 ='" + DateUtil.getYM(amc020).intValue() + "' group by aaz001";
/* 392 */       query2.setQuerySQL(sql2);
/* 393 */       Vector<?> vector2 = query2.query();
/* 394 */       Iterator<?> iterator2 = vector2.iterator();
/* 395 */       if (iterator2.hasNext()) {
/* 396 */         while (iterator2.hasNext()) {
/* 397 */           HashMap tmp = (HashMap)iterator2.next();
/* 398 */           aaz001_1 = Long.valueOf(tmp.get("aaz001").toString());
/*     */         } 
/*     */       } else {
/* 401 */         aaz001_1 = aaz001;
/*     */       } 
/*     */       
/* 404 */       double month = 0.0D;
/* 405 */       if (list.size() > 0) {
/* 406 */         for (int i = 0; i < list.size(); i++) {
/* 407 */           PropertyAlterDTO propertydto = getPersonInfotoo(((dwysDTO)list.get(i)).getAaz001());
/* 408 */           if (!propertydto.getEab014().equals("8"))
/*     */           {
/*     */             
/* 411 */             month += ((dwysDTO)list.get(i)).getEac033().longValue();
/*     */           }
/*     */         } 
/* 414 */         PropertyAlterDTO propertydto1 = getPersonInfotoo(aaz001_1);
/* 415 */         if (!propertydto1.getEab014().equals("8"))
/*     */         {
/*     */           
/* 418 */           month++;
/*     */         }
/*     */       } 
/* 421 */       CommonQueryBS query1 = new CommonQueryBS();
/* 422 */       query1.setConnection(session.connection());
/* 423 */       String sql1 = "select a.eaa023 from Ma02 a where a.aaz001=" + 
/* 424 */         aaz001_1 + 
/* 425 */         " and a.eaa021 = (select max(b.eaa021) from Ma02 b where b.aaz001=" + 
/* 426 */         aaz001_1 + " and b.eaa021 <=" + 
/* 427 */         DateUtil.getYM(amc020).intValue() + ")";
/* 428 */       query1.setQuerySQL(sql1);
/* 429 */       Vector<?> vector1 = query1.query();
/* 430 */       Iterator<?> iterator1 = vector1.iterator();
/* 431 */       if (iterator1.hasNext()) {
/* 432 */         HashMap tmp = (HashMap)iterator1.next();
/* 433 */         double eaa023 = Double.valueOf(tmp.get("eaa023").toString()).doubleValue();
/* 434 */         salary = Double.valueOf(Math.round(eaa023 * month / 12.0D * 100.0D) * 0.01D);
/*     */         
/* 436 */         if (salary == null || salary.doubleValue() == 0.0D) {
/*     */           
/* 438 */           HBSession sess = HBUtil.getHBSession();
/*     */           try {
/* 440 */             CallableStatement cs = sess.connection().prepareCall("{call p_getsalary(?,?,?,?,?,?,?)}");
/* 441 */             cs.setLong(1, aac001.longValue());
/* 442 */             cs.setString(2, DateUtil.compactStringDateToNormal(amc020));
/* 443 */             cs.setLong(3, aaz001.longValue());
/* 444 */             cs.setLong(4, aae003.longValue());
/* 445 */             cs.registerOutParameter(5, 8);
/* 446 */             cs.registerOutParameter(6, 4);
/* 447 */             cs.registerOutParameter(7, 12);
/* 448 */             cs.execute();
/* 449 */             Integer ret = Integer.valueOf(cs.getInt(6));
/* 450 */             if (ret.intValue() == 0) {
/* 451 */               salary = Double.valueOf(cs.getDouble(5));
/*     */             }
/* 453 */           } catch (SQLException e) {
/*     */             
/* 455 */             e.printStackTrace();
/*     */           } 
/*     */         } 
/*     */       } else {
/*     */         
/* 460 */         salary = Double.valueOf(0.0D);
/* 461 */         int begin = DateUtil.getYM(amc020).intValue() / 100 * 100 + 1;
/* 462 */         query = new CommonQueryBS();
/* 463 */         query.setConnection(session.connection());
/* 464 */         sql = "select round(nvl(sum(aic020),0)/nvl(sum(eac003),1),2) salary from Ac43 a where a.aaz001=" + 
/* 465 */           aaz001 + 
/* 466 */           "  and a.aae140 in ('10','11') and a.aae003>=" + 
/* 467 */           begin + 
/* 468 */           " and a.aae003<=" + 
/* 469 */           DateUtil.getYM(amc020).intValue();
/* 470 */         query.setQuerySQL(sql);
/* 471 */         vector = query.query();
/* 472 */         iterator = vector.iterator();
/* 473 */         if (iterator.hasNext()) {
/* 474 */           HashMap tmp = (HashMap)iterator.next();
/* 475 */           salary = Double.valueOf(tmp.get("salary").toString());
/*     */         } 
/*     */         
/* 478 */         if (salary == null || salary.doubleValue() == 0.0D) {
/*     */           
/* 480 */           HBSession sess = HBUtil.getHBSession();
/*     */           try {
/* 482 */             CallableStatement cs = sess.connection().prepareCall("{call p_getsalary(?,?,?,?,?,?,?)}");
/* 483 */             cs.setLong(1, aac001.longValue());
/* 484 */             cs.setString(2, DateUtil.compactStringDateToNormal(amc020));
/* 485 */             cs.setLong(3, aaz001.longValue());
/* 486 */             cs.setLong(4, aae003.longValue());
/* 487 */             cs.registerOutParameter(5, 8);
/* 488 */             cs.registerOutParameter(6, 4);
/* 489 */             cs.registerOutParameter(7, 12);
/* 490 */             cs.execute();
/* 491 */             Integer ret = Integer.valueOf(cs.getInt(6));
/* 492 */             if (ret.intValue() == 0) {
/* 493 */               salary = Double.valueOf(cs.getDouble(5));
/*     */             }
/* 495 */           } catch (SQLException e) {
/*     */             
/* 497 */             e.printStackTrace();
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 503 */     return salary;
/*     */   }
/*     */   
/*     */   public boolean checkContinuousCollect(Long aac001, String amc020) throws AppException {
/* 507 */     int lastMonth = DateUtil.getYM(amc020).intValue();
/* 508 */     lastMonth = DateUtil.addMonths(lastMonth, -1);
/* 509 */     boolean flag = checkInsureSixMonth(aac001, amc020);
/* 510 */     if (flag) {
/* 511 */       return (new PersonnelCollectBS()).checkCollectIsSequential(aac001.longValue(), "40", lastMonth, 12);
/*     */     }
/*     */ 
/*     */     
/* 515 */     return false;
/*     */   }
/*     */   
/*     */   public boolean checkInsureSixMonth(Long aac001, String amc020) throws AppException {
/* 519 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 521 */     Query query = sess
/* 522 */       .createQuery("Select Min(a.aac033) From Ac02 a Where a.aac001=:aac001 And a.aae140='40' And a.aac008='1'");
/* 523 */     query.setLong("aac001", aac001.longValue());
/* 524 */     List<Long> list = query.list();
/* 525 */     if (list.isEmpty()) {
/* 526 */       throw new AppException("璇ヤ汉鍛樻病鏈夊弬淇濈敓鑲蹭繚闄?);
/*     */     }
/* 528 */     Long aac033 = list.get(0);
/* 529 */     if (aac033 != null && !aac033.equals("") && aac033.toString().length() == 6) {
/* 530 */       int lastMonth = DateUtil.getYM(amc020).intValue();
/* 531 */       if (DateUtil.addMonths(aac033.intValue(), 12) > lastMonth)
/*     */       {
/* 533 */         return false;
/*     */       }
/* 535 */       return true;
/*     */     } 
/* 537 */     System.out.println(aac033);
/* 538 */     Long lastDate = 
/* 539 */       DateUtil.strDateToNum1(amc020.substring(0, 10));
/* 540 */     int insMonth = Integer.valueOf(aac033.toString().substring(0, 6)).intValue();
/*     */     
/* 542 */     int insMonth_12 = DateUtil.addMonths(insMonth, 12) * 100 + 
/* 543 */       Integer.valueOf(aac033.toString().substring(6, 8)).intValue();
/* 544 */     if (insMonth_12 > lastDate.intValue())
/*     */     {
/* 546 */       return false;
/*     */     }
/* 548 */     return true;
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
/*     */   public void savexx(BenefitMonthlyDTO amdto) throws AppException, SQLException {
/* 562 */     if (amdto.getAka028() == null || amdto.getAka028().equals("")) {
/* 563 */       amdto.setAka028("0");
/*     */     }
/* 565 */     String aaa121 = "M10011";
/* 566 */     Long aaz002 = BusinessLogBS.initializeBusLog(aaa121, "2");
/*     */ 
/*     */     
/* 569 */     JSONArray jList = JSONArray.fromObject(amdto.getGrid1Data());
/* 570 */     for (int i = 0; i < jList.size(); i++) {
/* 571 */       Long aaz272 = Long.valueOf(0L);
/* 572 */       JSONObject jObj = jList.getJSONObject(i);
/* 573 */       boolean checked = jObj.getBoolean("check");
/* 574 */       if (checked) {
/*     */         Long aaz308; try {
/* 576 */           aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "KF20");
/* 577 */         } catch (Exception e) {
/* 578 */           throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*     */         } 
/* 580 */         amdto.setAaz107(Long.valueOf(jObj.getLong("aaz107")));
/* 581 */         amdto.setAae044(jObj.getString("aae044"));
/* 582 */         amdto.setAaz002(aaz002);
/* 583 */         amdto.setAaz308(aaz308);
/*     */         
/* 585 */         amdto.setEke108(jObj.getString("eae020"));
/*     */         
/* 587 */         if ("1".equals(amdto.getType())) {
/* 588 */           amdto.setFlag("0");
/* 589 */           aaz272 = Long.valueOf(1L);
/*     */         }
/* 591 */         else if ("2".equals(amdto.getType())) {
/*     */           
/* 593 */           aaz272 = save2(amdto);
/*     */           
/* 595 */           amdto.setFlag("1");
/* 596 */           amdto.setAae013("鎵嬪伐鐢熸垚鏈堢粨绠楀悗琛ュ綍璁″垝");
/* 597 */           amdto.setAaz272(aaz272);
/*     */         } 
/* 599 */         if (aaz272.longValue() > 0L) {
/* 600 */           deletePlan(amdto);
/* 601 */           savePlan2(amdto);
/*     */         } 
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
/*     */   public Long save2(BenefitMonthlyDTO amdto) throws SQLException, AppException {
/* 614 */     HBSession session = HBUtil.getHBSession();
/* 615 */     Long aaz272 = Long.valueOf(0L);
/*     */     
/* 617 */     CallableStatement proc = null;
/* 618 */     if (amdto.getAkb022().equals("4") && amdto.getParam1().equals("44")) {
/* 619 */       proc = session.connection().prepareCall("{ call SIM_MEDBIGCARE.p_HipyacctCP(?,?,?,?,?,?,?,?,?,?,?,?) }");
/*     */     } else {
/* 621 */       proc = session.connection().prepareCall("{ call SIM_MEDBIGCARE.p_HipyacctZH(?,?,?,?,?,?,?,?,?,?,?,?) }");
/*     */     } 
/*     */     
/* 624 */     proc.setLong(1, amdto.getAaz002().longValue());
/* 625 */     proc.setLong(2, amdto.getAaz308().longValue());
/* 626 */     proc.setLong(3, Long.valueOf(amdto.getAae030()).longValue());
/* 627 */     proc.setLong(4, Long.valueOf(amdto.getAae031()).longValue());
/* 628 */     proc.setLong(5, amdto.getAaz107().longValue());
/* 629 */     proc.setString(6, amdto.getEke108());
/* 630 */     proc.setString(7, amdto.getAka028());
/* 631 */     proc.setString(8, SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 632 */     proc.setLong(9, amdto.getAae002().longValue());
/* 633 */     proc.registerOutParameter(10, 12);
/* 634 */     proc.registerOutParameter(11, 4);
/* 635 */     proc.registerOutParameter(12, 12);
/* 636 */     proc.execute();
/* 637 */     if (proc.getInt(11) < 0) {
/* 638 */       throw new AppException(proc.getString(12));
/*     */     }
/* 640 */     aaz272 = Long.valueOf(proc.getLong(10));
/* 641 */     if (proc != null) {
/* 642 */       proc.close();
/*     */     }
/* 644 */     String sql = "update kf20 set aae002='" + amdto.getAae002() + "' where aaz272=" + aaz272;
/* 645 */     HBUtil.executeUpdate(sql.toString());
/* 646 */     return aaz272;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void deletePlan(BenefitMonthlyDTO amdto) throws AppException {
/* 654 */     HBSession sess = HBUtil.getHBSession();
/* 655 */     if ("".equals(amdto.getAae209()) || amdto.getAae209() == null) {
/* 656 */       amdto.setAae209(Long.valueOf(amdto.getAae031().substring(0, 6)));
/*     */     }
/* 658 */     String sql = " from Kf12 where aaz107=" + amdto.getAaz107() + " and aka028='" + amdto.getAka028() + "' and eke108='" + amdto.getEke108() + "' and aae100='1' and (" + 
/* 659 */       " (aae030>=" + amdto.getAae030() + " and aae030<=" + amdto.getAae031() + ") or " + 
/* 660 */       " (aae031>=" + amdto.getAae030() + " and aae031<=" + amdto.getAae031() + ") or " + 
/* 661 */       " (aae030>=" + amdto.getAae030() + " and aae031<=" + amdto.getAae031() + ") ) ";
/* 662 */     Query query = sess.createQuery(sql);
/* 663 */     if (!query.list().isEmpty()) {
/* 664 */       for (int i = 0; i < query.list().size(); i++) {
/* 665 */         Kf12 kf121 = query.list().get(i);
/* 666 */         if (kf121.getAaz272() != null && kf121.getAaz272().longValue() > 0L && "1".equals(kf121.getFlag())) {
/* 667 */           throw new AppException("瀹氱偣鏈烘瀯<" + amdto.getAae044() + ">宸插瓨鍦ㄧ櫥甯愭椂闂存" + kf121.getAae030() + "-" + kf121.getAae031() + "鐨勫凡鎵ц瀹屾瘯鐨勮鍒掞紝鍗冲凡鐢熸垚鏈堢粨绠楁暟鎹?");
/*     */         }
/*     */         
/* 670 */         sess.delete(kf121);
/*     */       } 
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void savePlan2(BenefitMonthlyDTO amdto) throws AppException {
/* 681 */     HBSession sess = HBUtil.getHBSession();
/* 682 */     Kf12 kf12 = new Kf12();
/* 683 */     CopyEventBeanExtends.copy(amdto, kf12);
/* 684 */     kf12.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 685 */     kf12.setAae036(HBUtil.getSysdate());
/* 686 */     kf12.setAae100("1");
/* 687 */     sess.save(kf12);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void saveTiaoZhen(AllocateMonthlyDTO amdto) throws Exception {
/* 697 */     HBSession sess = HBUtil.getHBSession();
/* 698 */     StringBuffer sql1 = new StringBuffer();
/* 699 */     if ("25".equals(amdto.getEke108())) {
/* 700 */       sql1.append(" from Kc25 a where a.aka030='2' and a.ekz025 ='1' and aae140='25' and a.eae020='40' and (aaz272 is null  or aaz272 <> " + amdto.getAaz272() + ")");
/*     */     } else {
/* 702 */       sql1.append(" from Kc25 a where a.aka030='2' and a.ekz025 ='1' and aae140='20' and a.eae020='40' and (aaz272 is null  or aaz272 <> " + amdto.getAaz272() + ")");
/*     */     } 
/* 704 */     sql1.append(" and a.aaz107 = " + amdto.getAaz107());
/* 705 */     sql1.append(" and a.eke111 >=" + amdto.getAae030());
/* 706 */     sql1.append(" and a.eke111 <=" + amdto.getAae031());
/*     */ 
/*     */     
/* 709 */     Query f = sess.createQuery(sql1.toString());
/* 710 */     if (!f.list().isEmpty()) {
/* 711 */       throw new AppException("璇ュ尰闄㈢櫥甯愭暟鎹湁鍙樺姩璇烽噸鏂扮敓鎴愭湀缁撶畻鏁版嵁锛?);
/*     */     }
/*     */     
/* 714 */     Query query = sess.createQuery("from Kf20 where aaz272=" + amdto.getAaz272());
/* 715 */     Kf20 kf20 = (Kf20)query.uniqueResult();
/* 716 */     kf20.setEkb011(amdto.getEkb011());
/* 717 */     kf20.setEkb029(new Double(amdto.getEkb029().doubleValue()));
/* 718 */     kf20.setEkb020(new Double(amdto.getEkb020().doubleValue()));
/* 719 */     kf20.setEkb028(new Double(amdto.getEkb028().doubleValue()));
/* 720 */     kf20.setEkb027(new Double(amdto.getEkb027().doubleValue()));
/* 721 */     kf20.setAkb070(new Double(amdto.getAkb070().doubleValue()));
/* 722 */     kf20.setAkb071(new Double(amdto.getAkb071().doubleValue()));
/* 723 */     kf20.setAkc264(new Double(amdto.getAkc264().doubleValue()));
/* 724 */     kf20.setAae013(amdto.getAae013());
/* 725 */     kf20.setAkb090(amdto.getAkb090());
/* 726 */     kf20.setEaz002("0");
/* 727 */     kf20.setEaz003(null);
/* 728 */     kf20.setEaz004(null);
/* 729 */     kf20.setAae015(null);
/* 730 */     kf20.setAae014(null);
/* 731 */     kf20.setAae016("0");
/* 732 */     kf20.setAka018("2");
/* 733 */     kf20.setAae002(amdto.getAae002());
/* 734 */     sess.update(kf20);
/* 735 */     StringBuffer sql = new StringBuffer();
/* 736 */     sql.append(" update kc25 a set ekz025='2' ");
/* 737 */     sql.append(" where a.eke111 >=" + kf20.getAae030());
/* 738 */     sql.append(" and a.eke111 <=" + kf20.getAae031());
/* 739 */     sql.append(" and a.aaz107 =" + amdto.getAaz107());
/* 740 */     sql.append(" and a.aka030 = '2' and a.ekz025 ='1' and Aaz272=" + kf20.getAaz272());
/* 741 */     if (amdto.getEke108().equals("20")) {
/* 742 */       sql.append(" and a.eae020 in ('20','24','29')");
/*     */     } else {
/* 744 */       sql.append(" and a.eae020 ='" + amdto.getEke108() + "' ");
/*     */     } 
/* 746 */     HBUtil.executeUpdate(sql.toString());
/*     */   }
/*     */ 
/*     */   
/*     */   public void saveToAll(String grid1Data) throws AppException {
/* 751 */     JSONArray jList = JSONArray.fromObject(grid1Data);
/* 752 */     for (int i = 0; i < jList.size(); i++) {
/* 753 */       JSONObject jObj = jList.getJSONObject(i);
/* 754 */       boolean checked = jObj.getBoolean("check");
/* 755 */       String aka018 = jObj.getString("aka018");
/* 756 */       if (checked && aka018.equals("1")) {
/* 757 */         HBSession sess = HBUtil.getHBSession();
/* 758 */         StringBuffer sql1 = new StringBuffer();
/*     */         
/* 760 */         String eke108 = jObj.getString("eae020");
/* 761 */         String aaz272 = jObj.getString("aaz272");
/* 762 */         String aaz107 = jObj.getString("aaz107");
/* 763 */         String aae030 = jObj.getString("aae030");
/* 764 */         String aae031 = jObj.getString("aae031");
/*     */         
/* 766 */         if ("25".equals(eke108)) {
/* 767 */           sql1.append(" from Kc25 a where a.aka030='2' and a.ekz025 ='1' and aae140='25' and (aaz272 is null  or aaz272 <> " + aaz272 + ")");
/*     */         } else {
/* 769 */           sql1.append(" from Kc25 a where a.aka030='2' and a.ekz025 ='1' and aae140='20' and (aaz272 is null  or aaz272 <> " + aaz272 + ")");
/*     */         } 
/* 771 */         sql1.append(" and a.aaz107 = " + aaz107);
/* 772 */         sql1.append(" and a.eke111 >=" + aae030);
/* 773 */         sql1.append(" and a.eke111 <=" + aae031);
/* 774 */         if (eke108.equals("20")) {
/* 775 */           sql1.append(" and a.eae020 in ('20','24','29')");
/*     */         } else {
/* 777 */           sql1.append(" and a.eae020=" + eke108);
/*     */         } 
/*     */         
/* 780 */         Query f = sess.createQuery(sql1.toString());
/* 781 */         if (!f.list().isEmpty()) {
/* 782 */           Kb01 kb01 = (Kb01)sess.createQuery("from Kb01 where aaz107=" + aaz107).uniqueResult();
/* 783 */           throw new AppException(String.valueOf(kb01.getAae044()) + "鐧诲笎鏁版嵁鏈夊彉鍔ㄨ閲嶆柊鐢熸垚鏈堢粨绠楁暟鎹紒");
/*     */         } 
/*     */         
/* 786 */         Query query = sess.createQuery(" from Kf20 a where a.aaz272 = " + aaz272);
/* 787 */         List<Kf20> queryList = query.list();
/* 788 */         Kf20 kf20 = new Kf20();
/* 789 */         kf20 = queryList.get(0);
/* 790 */         kf20.setEkb029(Double.valueOf(0.0D));
/* 791 */         kf20.setEkb028(Double.valueOf(0.0D));
/* 792 */         kf20.setEkb027(Double.valueOf(0.0D));
/* 793 */         kf20.setEaz002("0");
/* 794 */         kf20.setEaz003(null);
/* 795 */         kf20.setEaz004(null);
/* 796 */         kf20.setAae015(null);
/* 797 */         kf20.setAae014(null);
/* 798 */         kf20.setAae016("0");
/* 799 */         kf20.setAka018("2");
/* 800 */         sess.update(kf20);
/*     */         
/* 802 */         StringBuffer sql = new StringBuffer();
/* 803 */         sql.append(" update kc25 a set ekz025='2' a.eae020 ='40' ");
/* 804 */         sql.append(" where a.eke111 >=" + kf20.getAae030());
/* 805 */         sql.append(" and a.eke111 <=" + kf20.getAae031());
/* 806 */         sql.append(" and a.aaz107 =" + aaz107);
/* 807 */         sql.append(" and a.aka030 = '2' and a.ekz025 ='1' and Aaz272=" + kf20.getAaz272());
/* 808 */         HBUtil.executeUpdate(sql.toString());
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save3(BenefitMonthlyDTO bdto) throws AppException, SQLException {
/* 817 */     Long aaz308 = bdto.getAaz308();
/* 818 */     Long aae002 = bdto.getAae002();
/* 819 */     Double emc001 = bdto.getEmc001();
/* 820 */     Double eac044 = bdto.getEac044();
/* 821 */     Double eac045 = bdto.getEac045();
/* 822 */     Double eac046 = bdto.getEac046();
/*     */     
/* 824 */     String aaa121 = "M10011";
/* 825 */     Long aaz002 = BusinessLogBS.initializeBusLog(aaa121, "2");
/* 826 */     Long aaz3081 = BusinessLogBS.initializeBusEvent(aaz002, "MC09");
/*     */ 
/*     */     
/* 829 */     String sql1 = "INSERT INTO mc09(Aaz308,Aaz002,Aae002,aac001,aaz159,aaz001,aaz217,akc190,amc026,amc020,amc021,amc022,amc028,emc001,eac079,eac080,eac081,eac082, emc002,emc003,eac044,eac045,eac046,aae013,amc024,aka107,amc027, amc030,aaz313,akb020,alc200,aae005,alc202,aae006,aae007,amc031) SELECT '" + 
/*     */ 
/*     */ 
/*     */       
/* 833 */       aaz3081 + "','" + aaz002 + "','" + aae002 + "'," + 
/* 834 */       "b.aac001,c.aaz159,d.aaz001,f.aaz217,e.akc190,f.amc026,f.aae036,NULL,NULL,e.amc028,'" + 
/* 835 */       emc001 + "',NULL,NULL,NULL,NULL,NULL,NULL,'" + eac044 + "','" + eac045 + "','" + eac046 + "'," + 
/* 836 */       "a.aae013,e.akc196,f.aka130,NULL,f.aae101,NULL,NULL,NULL,b.aae005,NULL,b.aae006,b.aae007,NULL " + 
/* 837 */       "FROM kc25_sy a,ac01 b,ac02 c,ac20 d,kc29 e,mc08 f " + 
/* 838 */       "where a.aac001=b.aac001 and a.aac001=c.aac001 and c.aae140=40 and a.aac001=d.aac001 and c.aaz159=d.aaz159 " + 
/* 839 */       "and a.aaz217=e.aaz217 and a.aaz216=f.aaz217 and f.aae100=1 and a.aaz308=" + aaz308;
/* 840 */     HBUtil.executeUpdate(sql1.toString());
/*     */     
/* 842 */     String sql2 = "update kc25_sy set ekz025='2' where ekz025='1' and aaz308=" + aaz308;
/* 843 */     HBUtil.executeUpdate(sql2.toString());
/*     */   }
/*     */   
/*     */   public PropertyAlterDTO getPersonInfotoo(Long aaz001) throws AppException {
/* 847 */     StringBuffer sql = new StringBuffer();
/* 848 */     sql
/* 849 */       .append("select eab014 from ab01 where aaz001=" + aaz001);
/* 850 */     HBSession sess = HBUtil.getHBSession();
/* 851 */     CommonQueryBS query = new CommonQueryBS();
/* 852 */     query.setConnection(sess.connection());
/* 853 */     query.setQuerySQL(sql.toString());
/* 854 */     Vector<?> vector = query.query();
/* 855 */     Iterator<?> iterator = vector.iterator();
/* 856 */     PropertyAlterDTO dto = new PropertyAlterDTO();
/* 857 */     while (iterator.hasNext()) {
/* 858 */       HashMap tmp = (HashMap)iterator.next();
/* 859 */       CopyIgnoreProperty.copyHashMap(tmp, dto);
/*     */     } 
/* 861 */     return dto;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\maternitymgmt\benefitsubsidymonthly\BenefitMonthlyVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
