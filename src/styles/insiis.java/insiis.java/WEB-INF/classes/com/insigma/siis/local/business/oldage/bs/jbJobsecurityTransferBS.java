/*     */ package WEB.com.insigma.siis.local.business.oldage.bs;
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.OldageTransoutApplyEventBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FinanacePayAssistantDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FinancePayDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.finance.bs.FinanceInterface;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac43;
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.ItemDTO;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ac69;
/*     */ import com.insigma.siis.local.module.oldagemgmt.jbJobsecuritytransfer.jbJobsecuritytransferDTO;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.KeyAndValueDTO;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ import org.hibernate.Query;
/*     */ import org.hibernate.SQLQuery;
/*     */ 
/*     */ public class jbJobsecurityTransferBS extends BSSupport {
/*     */   public jbJobsecurityTransferBS(Long aaz002) {
/*  35 */     this.aaz002 = aaz002;
/*     */   }
/*     */   private Long aaz002;
/*     */   public jbJobsecurityTransferBS() {}
/*     */   
/*     */   public void save(jbJobsecuritytransferDTO JBCalcDTO) throws NumberFormatException, AppException {
/*  41 */     SysCal syscal = new SysCal();
/*  42 */     HBSession sess = HBUtil.getHBSession();
/*  43 */     String name = SysUtil.getCacheCurrentUser().getUser().getUsername();
/*  44 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/*  45 */     eventDto.setAaz002(JBCalcDTO.getAaz002());
/*  46 */     List<Ac01> ac01lst = getAc01info(JBCalcDTO.getAac001());
/*  47 */     List<Ac02> ac02lst = getAc02info(JBCalcDTO.getAac001());
/*  48 */     List<Ac20> ac20lst = getAc20(JBCalcDTO.getAac001());
/*  49 */     List<Ac43> ac43lst = getAc43info(JBCalcDTO.getAac001());
/*     */     
/*  51 */     eventDto.setAaz309("AC69");
/*  52 */     Long aaz308_ac69 = null;
/*     */     try {
/*  54 */       aaz308_ac69 = BusinessLogBS.initializeBusEvent(eventDto);
/*  55 */     } catch (Exception e) {
/*  56 */       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */     } 
/*  58 */     Ac69 ac69 = new Ac69();
/*  59 */     ac69.setAaz308(aaz308_ac69);
/*  60 */     ac69.setAaz002(JBCalcDTO.getAaz002());
/*  61 */     ac69.setAac001(JBCalcDTO.getAac001());
/*  62 */     ac69.setAac177(JBCalcDTO.getEac061());
/*  63 */     ac69.setAac178(JBCalcDTO.getEic005());
/*  64 */     ac69.setEic014(JBCalcDTO.getEic014());
/*  65 */     ac69.setEac046(JBCalcDTO.getEac046());
/*  66 */     ac69.setAac179(JBCalcDTO.getAac179());
/*  67 */     ac69.setAac180(JBCalcDTO.getAac180());
/*  68 */     ac69.setAac181("1");
/*  69 */     ac69.setAaz157(((Ac20)ac20lst.get(0)).getAaz157());
/*  70 */     ac69.setAaz159(((Ac20)ac20lst.get(0)).getAaz159());
/*  71 */     ac69.setEac062(Long.valueOf(DateUtil.sysDateToNum().toString().substring(0, 8)));
/*  72 */     sess.save(ac69);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {
/*  80 */     HBSession session = HBUtil.getHBSession();
/*  81 */     List<ItemDTO> listi = new ArrayList<ItemDTO>();
/*     */     
/*  83 */     Query query1 = session.createQuery("from Ac69 i where i.aaz002=:aaz002");
/*  84 */     query1.setLong("aaz002", this.aaz002.longValue());
/*  85 */     List<Ac69> ac69List = query1.list();
/*  86 */     Long aac001 = ((Ac69)ac69List.get(0)).getAac001();
/*     */ 
/*     */     
/*  89 */     SQLQuery query = session.createSQLQuery("  Select e.aaa121,a.aaz002,a.aac177,a.aac180,a.aac001,b.eac001,b.aac003,g.aaz001,c.aab001,f.aab004,c.aab019,c.aab020,g.aae140,a.aac178 ,a.eac046,g.aac013 From ac69 a, ac01 b, ab01 c, aa50 d, ae02 e, ae10 f, ac20 g Where a.aac001 = b.aac001 and a.aac001 = g.aac001 and g.aae140 = '10' And g.aaz001 = c.aaz001 And c.aaz001 = f.aaz001 And a.aaz308 = d.aaz308 And d.aaz002 = e.aaz002 And a.aaz002 = :aaz002  ");
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  94 */     query.setLong("aaz002", this.aaz002.longValue());
/*  95 */     Iterator<Object[]> ite = query.list().iterator();
/*  96 */     System.out.print(query);
/*  97 */     if (!ite.hasNext()) {
/*  98 */       throw new AppException("鏈壘鍒拌亴淇濅繚杞眳淇濅簨浠?);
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
/* 109 */     if (ite.hasNext()) {
/*     */       
/* 111 */       Object[] obj = ite.next();
/* 112 */       String aaa121 = obj[0].toString();
/* 113 */       Long aaz002 = Long.valueOf(obj[1].toString());
/* 114 */       Long aae002 = Long.valueOf(obj[2].toString());
/* 115 */       Double aac180 = Double.valueOf(obj[3].toString());
/*     */       
/* 117 */       String eac001 = obj[5].toString();
/* 118 */       String aac003 = obj[6].toString();
/* 119 */       Long aaz001_s = Long.valueOf(obj[7].toString());
/* 120 */       String aab001 = obj[8].toString();
/* 121 */       String aab004 = obj[9].toString();
/* 122 */       String aab019 = obj[10].toString();
/* 123 */       String aab020 = obj[11].toString();
/* 124 */       String aae140 = obj[12].toString();
/* 125 */       Double aac178 = Double.valueOf(obj[13].toString());
/* 126 */       Double eac046 = Double.valueOf(obj[14].toString());
/* 127 */       String aac013 = obj[15].toString();
/*     */ 
/*     */       
/* 130 */       FinancePayDTO ft = new FinancePayDTO();
/* 131 */       List<ItemDTO> fundList = new ArrayList<ItemDTO>();
/* 132 */       FinanacePayAssistantDTO fpa = new FinanacePayAssistantDTO();
/*     */       
/* 134 */       ItemDTO dto1 = new ItemDTO();
/*     */ 
/*     */ 
/*     */       
/* 138 */       dto1.setAaa157("100031");
/* 139 */       dto1.setEad018(eac046);
/* 140 */       listi.add(dto1);
/*     */       
/* 142 */       ft.setAaa121("T20013");
/* 143 */       ft.setAaz002(this.aaz002);
/* 144 */       ft.setAae002(aae002);
/* 145 */       ft.setAab033("0");
/* 146 */       ft.setAae140(aae140);
/* 147 */       ft.setAae020("0");
/* 148 */       ft.setAae022(Double.valueOf(eac046.doubleValue()));
/* 149 */       ft.setAae024("0");
/* 150 */       ft.setAae026("0");
/* 151 */       ft.setAae028("0");
/* 152 */       ft.setEzd001("00");
/* 153 */       ft.setEab024("0");
/* 154 */       ft.setAab084("0");
/* 155 */       ft.setAae145("21");
/* 156 */       ft.setAae008("");
/* 157 */       ft.setAae009("");
/* 158 */       ft.setAae010("");
/* 159 */       if (ft.getEad031() != null)
/* 160 */       { ft.setEad031(Double.valueOf(Arith.add(eac046.doubleValue(), ft.getEad031().doubleValue()))); }
/* 161 */       else { ft.setEad031(Double.valueOf(eac046.doubleValue())); }
/*     */       
/* 163 */       ft.setAac001(aac001);
/* 164 */       ft.setAaz001(aaz001_s);
/*     */       
/* 166 */       fpa.setAab004(aab004);
/* 167 */       fpa.setAab001(aab001);
/* 168 */       fpa.setEac001(eac001);
/* 169 */       fpa.setAac003(aac003);
/* 170 */       fpa.setAab019(aab019);
/* 171 */       fpa.setAab020(aab020);
/*     */       
/* 173 */       List<ItemDTO> list = listi;
/* 174 */       if (list != null && !list.isEmpty()) {
/* 175 */         fundList.addAll(list);
/*     */       }
/* 177 */       ft.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 178 */       StringBuffer qs = new StringBuffer();
/* 179 */       JSONObject jsonin = JSONObject.fromObject(ft);
/* 180 */       qs.append(jsonin.toString());
/* 181 */       qs.append(";");
/* 182 */       JSONArray jsonarr = JSONArray.fromObject(fundList);
/* 183 */       qs.append(jsonarr.toString());
/* 184 */       qs.append(";");
/* 185 */       jsonin = JSONObject.fromObject(fpa);
/* 186 */       qs.append(jsonin.toString());
/*     */       
/* 188 */       String jsonout = (new FinanceInterface()).financeinterface(qs.toString());
/* 189 */       JSONObject jsonobj = JSONObject.fromObject(jsonout);
/* 190 */       if (jsonobj.getInt("ri_ret") != 0) {
/* 191 */         throw new AppException("璋冪敤璐㈠姟鎺ュ彛澶辫触锛? + jsonobj.getString("rv_msg"));
/*     */       }
/*     */ 
/*     */       
/* 195 */       ft = new FinancePayDTO();
/* 196 */       fundList = new ArrayList<ItemDTO>();
/* 197 */       fpa = new FinanacePayAssistantDTO();
/* 198 */       List<ItemDTO> list_2 = new ArrayList<ItemDTO>();
/* 199 */       dto1 = new ItemDTO();
/* 200 */       if (aac013 != null && aac013.equals("2")) {
/*     */         
/* 202 */         dto1.setAaa157("120535");
/*     */       } else {
/*     */         
/* 205 */         dto1.setAaa157("12053F");
/*     */       } 
/*     */       
/* 208 */       dto1.setEad018(eac046);
/* 209 */       list_2.add(dto1);
/*     */       
/* 211 */       ft.setAaa121("T20015");
/* 212 */       ft.setAaz002(this.aaz002);
/* 213 */       ft.setAae002(aae002);
/* 214 */       ft.setAab033("0");
/* 215 */       ft.setAae140("12");
/* 216 */       ft.setAae020("0");
/* 217 */       ft.setAae022(Double.valueOf(eac046.doubleValue()));
/* 218 */       ft.setAae024("0");
/* 219 */       ft.setAae026("0");
/* 220 */       ft.setAae028("0");
/* 221 */       ft.setEzd001("00");
/* 222 */       ft.setEab024("0");
/* 223 */       ft.setAab084("0");
/* 224 */       ft.setAae145("21");
/* 225 */       ft.setAae008("");
/* 226 */       ft.setAae009("");
/* 227 */       ft.setAae010("");
/* 228 */       if (ft.getEad031() != null)
/* 229 */       { ft.setEad031(Double.valueOf(Arith.add(eac046.doubleValue(), ft.getEad031().doubleValue()))); }
/* 230 */       else { ft.setEad031(Double.valueOf(eac046.doubleValue())); }
/*     */       
/* 232 */       ft.setAac001(aac001);
/* 233 */       ft.setAaz001(aaz001_s);
/*     */       
/* 235 */       fpa.setAab004(aab004);
/* 236 */       fpa.setAab001(aab001);
/* 237 */       fpa.setEac001(eac001);
/* 238 */       fpa.setAac003(aac003);
/* 239 */       fpa.setAab019(aab019);
/* 240 */       fpa.setAab020(aab020);
/*     */       
/* 242 */       List<ItemDTO> list1 = list_2;
/* 243 */       if (list1 != null && !list1.isEmpty()) {
/* 244 */         fundList.addAll(list1);
/*     */       }
/* 246 */       ft.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 247 */       StringBuffer qs1 = new StringBuffer();
/* 248 */       JSONObject jsonin1 = JSONObject.fromObject(ft);
/* 249 */       qs1.append(jsonin1.toString());
/* 250 */       qs1.append(";");
/* 251 */       JSONArray jsonarr1 = JSONArray.fromObject(fundList);
/* 252 */       qs1.append(jsonarr1.toString());
/* 253 */       qs1.append(";");
/* 254 */       jsonin1 = JSONObject.fromObject(fpa);
/* 255 */       qs1.append(jsonin1.toString());
/*     */       
/* 257 */       String jsonout1 = (new FinanceInterface()).financeinterface(qs1.toString());
/* 258 */       JSONObject jsonobj1 = JSONObject.fromObject(jsonout1);
/* 259 */       if (jsonobj1.getInt("ri_ret") != 0) {
/* 260 */         throw new AppException("璋冪敤璐㈠姟鎺ュ彛澶辫触锛? + jsonobj1.getString("rv_msg"));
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<BenefitDTO> calculateBenefitOnline(Long aac001, String aae140) throws AppException {
/* 278 */     HBSession session = HBUtil.getHBSession();
/* 279 */     SQLQuery sqlquery = null;
/* 280 */     List<BenefitDTO> list_aaz159 = null;
/* 281 */     if ("-1".equals(aae140)) {
/* 282 */       sqlquery = session.createSQLQuery("select a.aaz159,a.aae140,nvl(a.aic001,0) aic001 from ac02 a where a.aac001 = :aac001 and a.aae140 like '1%' and a.eac070 in ('0','1')  and a.aac008 = '4' and not exists(Select 1 From ic03 b Where a.aaz159 = b.aaz159 and b.aae160 in ('60','62')) and not exists(Select 1 From ic05 c Where a.aaz159 = c.aaz159)");
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 287 */       sqlquery.setLong("aac001", aac001.longValue());
/*     */     } else {
/* 289 */       sqlquery = session.createSQLQuery("select a.aaz159,a.aae140,nvl(a.aic001,0) aic001 from ac02 a where a.aac001 = :aac001 and a.aae140 =:aae140 and a.eac070 in ('0','1')  and a.aac008 = '4' and not exists(Select 1 From ic03 b Where a.aaz159 = b.aaz159 and b.aae160 in ('60','62')) and not exists(Select 1 From ic05 c Where a.aaz159 = c.aaz159)");
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 294 */       sqlquery.setLong("aac001", aac001.longValue());
/* 295 */       sqlquery.setString("aae140", aae140);
/*     */     } 
/* 297 */     Iterator<Object[]> ite = sqlquery.list().iterator();
/* 298 */     if (!ite.hasNext())
/* 299 */       throw new AppException("璇ヤ汉鍛樻病鏈夊彲鏀粯鐨勫湪鑱屽吇鑰侀櫓绉嶏紝璇锋牳鏌ヨ浜哄憳鐨勫弬淇濅俊鎭紒"); 
/* 300 */     list_aaz159 = new ArrayList<BenefitDTO>();
/* 301 */     while (ite.hasNext()) {
/* 302 */       Object[] obj = ite.next();
/* 303 */       Long aaz159_temp = Long.valueOf(obj[0].toString());
/* 304 */       String aae140_temp = obj[1].toString();
/* 305 */       Long aic001_temp = Long.valueOf(obj[2].toString());
/* 306 */       list_aaz159.add(new BenefitDTO(aaz159_temp, aae140_temp, Double.valueOf(0.0D), Double.valueOf(0.0D), Long.valueOf(0L), aic001_temp));
/*     */     } 
/* 308 */     return list_aaz159;
/*     */   }
/*     */ 
/*     */   
/*     */   public static List<Ac01> getAc01info(Long aac001) throws AppException {
/* 313 */     HBSession sess = HBUtil.getHBSession();
/* 314 */     StringBuffer sql = new StringBuffer();
/* 315 */     Long today = Long.valueOf(Long.parseLong(DateUtil.formatDate(HBUtil.getSysdate()).replaceAll("-", "")));
/* 316 */     Query query = sess.createQuery("from Ac01 where aac001 = :aac001 ");
/* 317 */     query.setLong("aac001", aac001.longValue());
/* 318 */     List<Ac01> ac01Lst = query.list();
/* 319 */     Long aac006 = ((Ac01)ac01Lst.get(0)).getAac006();
/* 320 */     if (ac01Lst != null && !ac01Lst.isEmpty()) {
/* 321 */       String aac004 = ((Ac01)ac01Lst.get(0)).getAac004();
/* 322 */       if (aac004.equals("1")) {
/* 323 */         sql.append("select * from ac01 where " + (today.longValue() / 100L) + "-" + (aac006.longValue() / 100L) + ">=6000 and aac001 = " + aac001);
/* 324 */         SQLQuery sQLQuery = sess.createSQLQuery(sql.toString());
/* 325 */         List<Ac01> ac01list = sQLQuery.list();
/* 326 */         return ac01list;
/* 327 */       }  if (aac004.equals("2")) {
/* 328 */         sql.append("select * from ac01 where " + (today.longValue() / 100L) + "-" + (aac006.longValue() / 100L) + ">=5000 and aac001 = " + aac001);
/* 329 */         SQLQuery sQLQuery = sess.createSQLQuery(sql.toString());
/* 330 */         List<Ac01> ac01list = sQLQuery.list();
/* 331 */         return ac01list;
/*     */       } 
/*     */       
/* 334 */       throw new AppException("浜哄憳鎬у埆鏈櫥璁帮紝璇峰鐞?");
/*     */     } 
/*     */     
/* 337 */     throw new AppException("璇ヤ汉鍛?涓嶅瓨鍦紒");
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
/*     */   public void OldAccountAccrual(List<BenefitDTO> list, String eac040, Long aae030) throws AppException {
/* 350 */     OldageTransoutApplyEventBS bs = new OldageTransoutApplyEventBS();
/* 351 */     if (list == null || list.isEmpty())
/*     */       return; 
/* 353 */     for (int i = 0; i < list.size(); i++) {
/* 354 */       bs.OldAccountCalculate(((BenefitDTO)list.get(i)).getAaz159(), aae030, "2");
/*     */     }
/*     */   }
/*     */   
/*     */   public static List<Ac02> getAc02info(Long aac001) {
/* 359 */     HBSession sess = HBUtil.getHBSession();
/* 360 */     Query query = sess.createQuery("from Ac02 i where i.aac001=:aac001 and  i.aae140='10' and i.aac008='4' ");
/*     */     
/* 362 */     query.setLong("aac001", aac001.longValue());
/* 363 */     List<Ac02> ac02List = query.list();
/* 364 */     return ac02List;
/*     */   }
/*     */   public static List<Ac02> getAc02(Long aac001) {
/* 367 */     HBSession sess = HBUtil.getHBSession();
/* 368 */     Query query = sess.createQuery("from Ac02 i where i.aac001=:aac001 and  i.aae140='12' and i.aac008='1' ");
/*     */     
/* 370 */     query.setLong("aac001", aac001.longValue());
/* 371 */     List<Ac02> ac02List = query.list();
/* 372 */     return ac02List;
/*     */   }
/*     */   
/*     */   public static List<Ac20> getAc20(Long aac001) {
/* 376 */     HBSession sess = HBUtil.getHBSession();
/* 377 */     Query query = sess.createQuery("from Ac20 i where i.aac001=:aac001 and  i.aae140 ='12'  ");
/*     */     
/* 379 */     query.setLong("aac001", aac001.longValue());
/* 380 */     List<Ac20> ac20List = query.list();
/* 381 */     return ac20List;
/*     */   }
/*     */ 
/*     */   
/*     */   public static List<Ac43> getAc43info(Long aac001) {
/* 386 */     HBSession sess = HBUtil.getHBSession();
/* 387 */     Query query = sess.createQuery("from Ac43 i where i.aac001=:aac001 and  i.aae140='10' order by i.aae003 desc ");
/*     */     
/* 389 */     query.setLong("aac001", aac001.longValue());
/* 390 */     List<Ac43> ac43List = query.list();
/* 391 */     return ac43List;
/*     */   }
/*     */   
/*     */   public static List<Ac20> getAc20info(Long aac001) {
/* 395 */     HBSession sess = HBUtil.getHBSession();
/* 396 */     Query query = sess.createQuery("from Ac20 i where i.aac001=:aac001 and  i.aae140='10'  ");
/*     */     
/* 398 */     query.setLong("aac001", aac001.longValue());
/* 399 */     List<Ac20> ac20List = query.list();
/* 400 */     return ac20List;
/*     */   }
/*     */   
/*     */   public static List<Ac69> getAc69info(Long aac001) {
/* 404 */     HBSession sess = HBUtil.getHBSession();
/* 405 */     Query query = sess.createQuery("from Ac69 i where i.aac001=:aac001 and  i.eic014 is not null and i.aac181 = '1' ");
/*     */     
/* 407 */     query.setLong("aac001", aac001.longValue());
/* 408 */     List<Ac69> ac69List = query.list();
/* 409 */     return ac69List;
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
/*     */   public Long getAae041(List<BenefitDTO> list_aaz159, Long aac001, String eac040) throws AppException {
/* 423 */     Long aae041 = null;
/* 424 */     List<Long> list = new ArrayList<Long>();
/* 425 */     List<String> list_aae140 = new ArrayList<String>();
/* 426 */     if (list_aaz159 == null || list_aaz159.isEmpty())
/* 427 */       return null; 
/* 428 */     for (int i = 0; i < list_aaz159.size(); i++) {
/* 429 */       list.add(((BenefitDTO)list_aaz159.get(i)).getAaz159());
/* 430 */       list_aae140.add(((BenefitDTO)list_aaz159.get(i)).getAae140());
/*     */     } 
/* 432 */     if (list.isEmpty())
/* 433 */       return null; 
/* 434 */     HBSession session = HBUtil.getHBSession();
/* 435 */     List<Long> list_aaz223 = new ArrayList<Long>();
/* 436 */     List<Ac43> list_ac43 = null;
/* 437 */     SQLQuery query = session.createSQLQuery("Select aaz223 From ac43 Where Aaz159 in (:aaz159) And aae078 = '0' and eac002 = '0' and aae017 = '0' And aae140 in ('10','11') And  Aae003 >Sbp_Public.f_Add_Month(Sbp_Public.f_Get_Yearmonth(Sysdate, 1),-1 *Sbp_Public.f_Get_Policypara('JFDZZHYS'))");
/*     */ 
/*     */ 
/*     */     
/* 441 */     query.setParameterList("aaz159", list);
/* 442 */     Iterator ite = query.list().iterator();
/* 443 */     while (ite.hasNext()) {
/* 444 */       Object aaz223 = ite.next();
/* 445 */       list_aaz223.add(Long.valueOf(aaz223.toString()));
/*     */       
/* 447 */       if (list_aaz223 != null && !list_aaz223.isEmpty()) {
/* 448 */         Query query_ac43 = session.createQuery("select a from Ac43 a where a.aaz223 in (:aaz223)");
/* 449 */         query_ac43.setParameterList("aaz223", list_aaz223);
/* 450 */         list_ac43 = query_ac43.list();
/* 451 */         if (list_ac43 != null && !list_ac43.isEmpty()) {
/* 452 */           for (int j = 0; j < list_ac43.size(); j++) {
/* 453 */             ((Ac43)list_ac43.get(j)).setAae078("3");
/* 454 */             session.update(list_ac43.get(j));
/*     */           } 
/*     */         }
/*     */       } 
/* 458 */       session.flush();
/*     */     } 
/* 460 */     SQLQuery sqlquery = session.createSQLQuery(" Select Max(aae003) From  (select max(aae003) aae003 from Ac43 where aaz159 in (:aaz159)  and aae017 = '0' and aae078<>'0' and eac002 = '0' Union All  Select max(to_number(aae001||Lpad(aic079,2,'0'))) aae003 From  ica5 Where aac001 = :aac001 And aae140 in (:aae140) and aae001<1998 And aic079<>0)");
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 465 */     sqlquery.setParameterList("aaz159", list);
/* 466 */     sqlquery.setParameterList("aae140", list_aae140);
/* 467 */     sqlquery.setLong("aac001", aac001.longValue());
/* 468 */     Object obj = sqlquery.uniqueResult();
/* 469 */     if (obj != null)
/* 470 */       aae041 = Long.valueOf(obj.toString()); 
/* 471 */     if (list_ac43 != null && !list_ac43.isEmpty()) {
/* 472 */       for (int j = 0; j < list_ac43.size(); j++) {
/* 473 */         ((Ac43)list_ac43.get(j)).setAae078("0");
/* 474 */         session.update(list_ac43.get(j));
/*     */       } 
/*     */     }
/* 477 */     session.flush();
/* 478 */     return aae041;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private Long getEac003Sum(Long aac001, String flag) throws AppException {
/* 489 */     HBSession session = HBUtil.getHBSession();
/* 490 */     StringBuffer sql = new StringBuffer();
/* 491 */     if (flag.equals("1")) {
/* 492 */       sql.append("select nvl(sum(eac003),0) eac003 from ic13 where aac001=:aac001");
/* 493 */     } else if (flag.equals("2")) {
/* 494 */       sql.append("select nvl(sum(eac003),0) eac003 from ic13 where aae001<=1997 and aac001=:aac001");
/* 495 */     } else if (flag.equals("3")) {
/* 496 */       sql.append("select nvl(sum(eac003),0) eac003 from ic13 where aae001>=1998 and aac001=:aac001");
/*     */     } 
/* 498 */     SQLQuery sqlquery = session.createSQLQuery(sql.toString());
/* 499 */     sqlquery.setLong("aac001", aac001.longValue());
/* 500 */     return Long.valueOf(sqlquery.uniqueResult().toString());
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
/*     */   private Double getCalcAvgWageTow(Long aac001, Long aaz159, Long aae042, Long aic001) throws AppException {
/* 512 */     String field = "sbp_benefitpay.F_CalcAvgWageIndexJob( " + aac001 + "," + aaz159 + "," + aic001 + "," + aae042 + ")";
/* 513 */     String avgWage = HBUtil.getValueFromTab(field, "dual", "");
/* 514 */     if (avgWage == null || avgWage.equals("")) {
/* 515 */       return Double.valueOf(0.0D);
/*     */     }
/* 517 */     return Double.valueOf(avgWage);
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
/*     */   public KeyAndValueDTO<Double, Long> getCalcAvgWageIndex(List<BenefitDTO> list_aaz159, Long aac001, Long aac006, String eac044) throws AppException {
/* 529 */     Double eac014 = Double.valueOf(0.0D);
/* 530 */     Long aab050 = Long.valueOf(0L);
/* 531 */     Long aic001 = Long.valueOf(0L);
/* 532 */     KeyAndValueDTO<Double, Long> dto = new KeyAndValueDTO(eac014, aab050);
/* 533 */     if (!"02".equals(eac044) && !"03".equals(eac044))
/* 534 */       return dto; 
/* 535 */     if (list_aaz159 == null || list_aaz159.isEmpty())
/* 536 */       return dto; 
/* 537 */     List<Long> list = new ArrayList<Long>();
/* 538 */     for (int i = 0; i < list_aaz159.size(); i++) {
/* 539 */       if ("10".equals(((BenefitDTO)list_aaz159.get(i)).getAae140()) && 
/* 540 */         !list.contains(((BenefitDTO)list_aaz159.get(i)).getAaz159())) {
/* 541 */         list.add(((BenefitDTO)list_aaz159.get(i)).getAaz159());
/*     */       }
/*     */     } 
/* 544 */     if (list.isEmpty())
/* 545 */       return dto; 
/* 546 */     if (list.size() > 1)
/* 547 */       throw new AppException("璇ヤ汉鍛樺瓨鍦ㄥ鏉′紒涓氬吇鑰佸弬淇濊褰曪紒"); 
/* 548 */     HBSession session = HBUtil.getHBSession();
/* 549 */     Ac02 ac02 = (Ac02)session.get(Ac02.class, list.get(0));
/* 550 */     if (ac02 == null)
/* 551 */       throw new AppException("璇ヤ汉鍛樹笉瀛樺湪浼佷笟鍏昏€佸弬淇濊褰曪紒"); 
/* 552 */     if (ac02.getAic001() != null)
/* 553 */       aic001 = ac02.getAic001(); 
/* 554 */     aab050 = ac02.getAab050();
/* 555 */     list_aaz159.clear();
/* 556 */     list_aaz159.add(new BenefitDTO(ac02.getAaz159(), ac02.getAae140(), Double.valueOf(0.0D), Double.valueOf(0.0D), Long.valueOf(0L), Long.valueOf(0L)));
/* 557 */     Long lasttime = getAae041(list_aaz159, aac001, "2");
/* 558 */     if (lasttime.intValue() > aac006.intValue())
/* 559 */       aac006 = lasttime; 
/* 560 */     Double eac015 = getCalcAvgWageTow(ac02.getAac001(), ac02.getAaz159(), aac006, aic001);
/* 561 */     SQLQuery sqlquery = session.createSQLQuery("select round(a.eaa023/12,2) eaa023 from Aa02 a where eaa022='02' and  a.eaa021= (select Max(eaa021) from Aa02  where eaa022='02'  and SubStr(eaa021,1,4) <= :eaa021)");
/*     */ 
/*     */     
/* 564 */     sqlquery.setString("eaa021", aac006.toString().substring(0, 4));
/* 565 */     Object obj = sqlquery.uniqueResult();
/* 566 */     if (obj == null)
/* 567 */       throw new AppException("鍙栦笉鍒板叏鐪佸湪宀楄亴宸ュ钩鍧囧伐璧勫弬鏁?"); 
/* 568 */     if (eac044.equalsIgnoreCase("02")) {
/*     */       
/* 570 */       double ym = getEac003Sum(ac02.getAac001(), "2").doubleValue();
/* 571 */       sqlquery.setString("eaa021", "1997");
/* 572 */       Object obj1 = sqlquery.uniqueResult();
/* 573 */       if (obj1 == null)
/* 574 */         throw new AppException("鍙栦笉鍒板叏鐪佸湪宀楄亴宸ュ钩鍧囧伐璧勫弬鏁?"); 
/* 575 */       double month_sum = ym + aic001.longValue();
/* 576 */       Double year = Double.valueOf(HBUtil.getValueFromTab(" floor(" + month_sum + "/12) ", " dual ", ""));
/* 577 */       Double aae006 = Double.valueOf(Arith.round(Arith.mul(Double.valueOf(obj1.toString()).doubleValue(), eac015.doubleValue()), 2));
/* 578 */       eac014 = Double.valueOf(Arith.mul(Arith.round(Arith.mul(aae006.doubleValue(), year.doubleValue()), 2), 2.0D));
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 583 */       dto.setKey(eac014);
/* 584 */       dto.setValue(aab050);
/*     */     
/*     */     }
/* 587 */     else if (eac044.equalsIgnoreCase("03")) {
/* 588 */       double ym = getEac003Sum(ac02.getAac001(), "1").doubleValue();
/* 589 */       double month_sum = ym + aic001.longValue();
/* 590 */       Double year = Double.valueOf(HBUtil.getValueFromTab(" floor(" + month_sum + "/12) ", " dual ", ""));
/* 591 */       Double aae006 = Double.valueOf(Arith.round(Arith.mul(Double.valueOf(obj.toString()).doubleValue(), eac015.doubleValue()), 2));
/* 592 */       eac014 = Double.valueOf(Arith.round(Arith.mul(aae006.doubleValue(), year.doubleValue()), 2));
/* 593 */       dto.setKey(eac014);
/* 594 */       dto.setValue(aab050);
/*     */     } 
/* 596 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public KeyAndValueDTO<Double, Double> getIncumbencyPersonnelAccount(List<BenefitDTO> list_aaz159) throws AppException {
/* 605 */     List<Long> list = null;
/* 606 */     KeyAndValueDTO<Double, Double> dto = new KeyAndValueDTO(Double.valueOf(0.0D), Double.valueOf(0.0D));
/* 607 */     if (list_aaz159 == null || list_aaz159.isEmpty())
/* 608 */       return dto; 
/* 609 */     list = new ArrayList<Long>();
/* 610 */     for (int i = 0; i < list_aaz159.size(); i++) {
/* 611 */       if (!"13".equals(((BenefitDTO)list_aaz159.get(i)).getAae140()))
/*     */       {
/* 613 */         list.add(((BenefitDTO)list_aaz159.get(i)).getAaz159()); } 
/*     */     } 
/* 615 */     if (list.isEmpty())
/* 616 */       return dto; 
/* 617 */     HBSession session = HBUtil.getHBSession();
/* 618 */     SQLQuery sqlquery = session.createSQLQuery("Select nvl(sum(a.eac027+a.eac028+a.eac029+a.eac030),0) eic005,nvl(Sum(a.eac028+a.eac030),0) eic006  From Ic02 a,(Select Max(a.aae001) aae001,a.aaz159 From ic02 a Where a.aaz159 In (:aaz159) Group By a.aaz159) b Where a.aaz159 = b.aaz159 And a.aae001 = b.aae001 ");
/*     */ 
/*     */ 
/*     */     
/* 622 */     sqlquery.setParameterList("aaz159", list);
/* 623 */     Object[] obj = (Object[])sqlquery.uniqueResult();
/* 624 */     if (obj != null) {
/* 625 */       dto.setKey(Double.valueOf(obj[0].toString()));
/* 626 */       dto.setValue(Double.valueOf(obj[1].toString()));
/*     */     } 
/* 628 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Double getAac180(Long eac061) throws AppException {
/* 638 */     Double aac180 = null;
/*     */     
/* 640 */     HBSession session = HBUtil.getHBSession();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 650 */     SQLQuery sqlquery = session.createSQLQuery("select aic020 from aa18 where aaz289=1203 and aac013=2 and eaa021=:eaa021");
/* 651 */     sqlquery.setParameter("eaa021", eac061.toString().substring(0, 4));
/* 652 */     Object obj = sqlquery.uniqueResult();
/* 653 */     if (obj != null) {
/* 654 */       aac180 = Double.valueOf(obj.toString());
/*     */     }
/* 656 */     return aac180;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\oldage\bs\jbJobsecurityTransferBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
