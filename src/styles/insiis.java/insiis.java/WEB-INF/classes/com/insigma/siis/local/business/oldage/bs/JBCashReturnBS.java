/*     */ package WEB.com.insigma.siis.local.business.oldage.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ArchiveQueryDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FinanacePayAssistantDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FinancePayDTO;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.finance.bs.FinanceInterface;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.Ac43DTO;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac14;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac43;
/*     */ import com.insigma.siis.local.business.oldage.bs.ItemDTO;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ac71;
/*     */ import com.insigma.siis.local.module.oldagemgmt.JBCashReturn.JBCashReturnDTO;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.KeyAndValueDTO;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.ArrayList;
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
/*     */ 
/*     */ public class JBCashReturnBS
/*     */   extends BSSupport
/*     */ {
/*     */   private Long aaz308;
/*     */   private Ac14 ac14;
/*     */   private List<Ac14> ac14List;
/*     */   private List<Ac43> ac43List;
/*     */   
/*     */   public String getInsState(Long aac001) throws AppException {
/*  55 */     HBSession sess = HBUtil.getHBSession();
/*  56 */     Query queryInsState = sess.createQuery("select a.aac008 from Ac02 a where a.aac001=:aac001");
/*  57 */     queryInsState.setLong("aac001", aac001.longValue());
/*  58 */     List<String> list = queryInsState.list();
/*  59 */     if (list.size() <= 0) {
/*  60 */       throw new AppException("鏈壘鍒拌浜哄憳鐨勫弬淇濅俊鎭?);
/*     */     }
/*  62 */     for (String i : list) {
/*  63 */       if (i.equals("1")) {
/*  64 */         return "1";
/*     */       }
/*     */     } 
/*  67 */     return "0";
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public KeyAndValueDTO<Long, String> getPersonnelInsuranceCompany(long aac001) throws AppException {
/*  77 */     HBSession session = HBUtil.getHBSession();
/*  78 */     KeyAndValueDTO<Long, String> companydto = new KeyAndValueDTO();
/*  79 */     SQLQuery sqlquery = session.createSQLQuery("select distinct b.aaz001,c.aab004 from Ab01 a,Ac20 b ,ae10 c where a.aaz001 = b.aaz001 and a.aaz001 = c.aaz001 and  b.aac001= :aac001 and b.aae140 in('12','17') ");
/*     */     
/*  81 */     sqlquery.setParameter("aac001", Long.valueOf(aac001));
/*  82 */     Object[] obj = (Object[])sqlquery.uniqueResult();
/*  83 */     if (obj != null) {
/*     */       
/*  85 */       companydto.setKey(Long.valueOf(obj[0].toString()));
/*  86 */       companydto.setValue(obj[1].toString());
/*     */     } else {
/*  88 */       throw new AppException("鏃犳甯哥即璐瑰鎵樺崟浣嶇殑淇℃伅锛?);
/*     */     } 
/*  90 */     return companydto;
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
/*     */   public ArchiveQueryDTO getCashInfo(Long aac001, Long aae041, Long aae042) throws AppException {
/* 105 */     HBSession sess = HBUtil.getHBSession();
/* 106 */     ArchiveQueryDTO archiveQueryDTO = new ArchiveQueryDTO();
/* 107 */     String sql = "select a.aaz223,a.eaz058,a.eaz035,a.aaa027,a.aae002, a.aae003, a.aaa115, a.aab033, a.aac001, a.aaz001, a.aae140, a.eac002, a.eac003, a.aic020, a.aae020, a.aae021, a.aae022, a.aae023, a.aae024, a.aae025, a.aae026, a.aae027, a.aae028, a.aae029,  a.aae058,a.eac066, a.aac013, a.aaz157, a.aaz159, a.aaz289, a.aae017, a.ezd001, a.aae300, a.aaz308, a.aae078, a.aae079 from Ac43 a where a.eac002='0' and a.aae140 in('12','17') and a.aae003 between " + 
/*     */ 
/*     */       
/* 110 */       aae041 + " and " + aae042;
/* 111 */     if (aac001.longValue() != 0L && aac001 != null) {
/*     */       
/* 113 */       sql = String.valueOf(sql) + " and a.aac001=" + aac001;
/*     */     } else {
/*     */       
/* 116 */       sql = String.valueOf(sql) + " and a.aae140 in('12')";
/*     */     } 
/* 118 */     sql = String.valueOf(sql) + " order by a.aae002 desc,a.aae003 desc";
/* 119 */     CommonQueryBS query = new CommonQueryBS();
/* 120 */     query.setConnection(sess.connection());
/* 121 */     query.setQuerySQL(sql);
/* 122 */     Vector<?> vector = query.query();
/* 123 */     Iterator<?> iterator = vector.iterator();
/* 124 */     List<Ac43DTO> ac43Lst = new ArrayList<Ac43DTO>();
/* 125 */     while (iterator.hasNext()) {
/*     */       
/* 127 */       HashMap tmp = (HashMap)iterator.next();
/* 128 */       Ac43DTO ac43dto = new Ac43DTO();
/* 129 */       CopyIgnoreProperty.copyHashMap(tmp, ac43dto);
/* 130 */       if (tmp.get("aae003") != null && !tmp.get("aae003").equals("0") && !tmp.get("aae003").equals("")) {
/* 131 */         ac43dto.setYear(ac43dto.getAae003().toString().substring(0, 4));
/*     */       }
/* 133 */       ac43Lst.add(ac43dto);
/*     */     } 
/* 135 */     archiveQueryDTO.setAc43Lst(ac43Lst);
/* 136 */     return archiveQueryDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(JBCashReturnDTO dto) throws AppException {
/* 146 */     HBSession sess = HBUtil.getHBSession();
/* 147 */     if (dto.getAc43Data() != null && dto.getAc43Data() != "") {
/* 148 */       Ac71 ac71 = new Ac71();
/* 149 */       CopyEventBeanExtends.copy(dto, ac71);
/* 150 */       sess.save(ac71);
/* 151 */       JSONArray jList = JSONArray.fromObject(dto.getAc43Data());
/* 152 */       for (int i = 0; i < jList.size(); i++) {
/*     */         
/* 154 */         JSONObject jObj = jList.getJSONObject(i);
/* 155 */         boolean checked = jObj.getBoolean("check");
/* 156 */         if (checked) {
/*     */           
/* 158 */           Ac14 ac14 = new Ac14();
/* 159 */           ac14.setAaz223(Long.valueOf(jObj.getLong("aaz223")));
/* 160 */           ac14.setAaz308(ac71.getAaz308());
/* 161 */           ac14.setEaz039(Long.valueOf(HBUtil.getSequence("SQ_EAZ039")));
/* 162 */           sess.save(ac14);
/*     */         } 
/*     */       } 
/* 165 */       sess.flush();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/* 173 */     this.aaz308 = aaz308;
/*     */ 
/*     */     
/* 176 */     HBSession sess = HBUtil.getHBSession();
/* 177 */     Query queryAc14 = sess.createQuery(
/* 178 */         "from Ac14 a where a.aaz308=:aaz308");
/* 179 */     queryAc14.setLong("aaz308", aaz308.longValue());
/* 180 */     this.ac14List = queryAc14.list();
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
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 200 */     HBSession sess = HBUtil.getHBSession();
/* 201 */     SysCal syscal = new SysCal();
/* 202 */     String eaz035 = HBUtil.getSequence("SQ_EAZ035");
/* 203 */     Ac43DTO ac43DTO = new Ac43DTO();
/* 204 */     for (int i = 0; i < this.ac14List.size(); i++) {
/*     */       
/* 206 */       this.ac14 = this.ac14List.get(i);
/* 207 */       Query queryAc43 = sess.createQuery(
/* 208 */           "from Ac43 a where a.aaz223=:aaz223");
/* 209 */       queryAc43.setLong("aaz223", this.ac14.getAaz223().longValue());
/* 210 */       Ac43 ac43 = queryAc43.list().get(0);
/* 211 */       BeanUtil.propertyCopy(ac43, ac43DTO);
/* 212 */       ac43.setEac002("1");
/* 213 */       sess.update(ac43);
/*     */       
/* 215 */       Ac43 ac43_1 = new Ac43();
/* 216 */       ac43DTO.setAae020(Double.valueOf(0.0D - ac43DTO.getAae020().doubleValue()));
/* 217 */       ac43DTO.setAae021(Double.valueOf(0.0D - ac43DTO.getAae021().doubleValue()));
/* 218 */       ac43DTO.setAae022(Double.valueOf(0.0D - ac43DTO.getAae022().doubleValue()));
/* 219 */       ac43DTO.setAae023(Double.valueOf(0.0D - ac43DTO.getAae023().doubleValue()));
/* 220 */       ac43DTO.setAae024(Double.valueOf(0.0D - ac43DTO.getAae024().doubleValue()));
/* 221 */       ac43DTO.setAae025(Double.valueOf(0.0D - ac43DTO.getAae025().doubleValue()));
/* 222 */       ac43DTO.setAae026(Double.valueOf(0.0D - ac43DTO.getAae026().doubleValue()));
/* 223 */       ac43DTO.setAae027(Double.valueOf(0.0D - ac43DTO.getAae027().doubleValue()));
/* 224 */       ac43DTO.setAae028(Double.valueOf(0.0D - ac43DTO.getAae028().doubleValue()));
/* 225 */       ac43DTO.setAae029(Double.valueOf(0.0D - ac43DTO.getAae029().doubleValue()));
/* 226 */       ac43DTO.setAae058(Double.valueOf(0.0D - ac43DTO.getAae058().doubleValue()));
/* 227 */       ac43DTO.setEac003(Long.valueOf(0L - ac43DTO.getEac003().longValue()));
/* 228 */       ac43DTO.setAae079(DateUtil.compactStringToDate(DateUtil.sysDateToNum().toString()));
/* 229 */       ac43DTO.setAaz223(Long.valueOf(HBUtil.getSequence("SQ_AAZ223")));
/* 230 */       ac43DTO.setAaa115("2");
/* 231 */       ac43DTO.setEac002("2");
/* 232 */       ac43DTO.setAaa121("T20014");
/* 233 */       ac43DTO.setAaz308(this.aaz308);
/* 234 */       ac43DTO.setEaz035(Long.valueOf(Long.parseLong(eaz035)));
/* 235 */       CopyEventBeanExtends.copy(ac43DTO, ac43_1);
/* 236 */       sess.save(ac43_1);
/* 237 */       sess.flush();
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 274 */     List<ItemDTO> listi = new ArrayList<ItemDTO>();
/* 275 */     SQLQuery query = sess.createSQLQuery(" select a.aaz002,a.aac001,a.aaz001,a.aae008,a.aae009,a.aae010, (select sum(b.aae058)  from ac71 a, ac43 b, ac14 c where a.aaz308 = c.aaz308  and b.aaz223 = c.aaz223 and a.aaz002 = :aaz002) aae058, b.aae140,d.aab020,c.aab004,d.aab001,e.eac001,e.aac003,b.aae002  ,d.aab019 from ac71 a ,ac43 b,ae10 c,ab01 d,ac01 e  where a.aaz308 =b.aaz308 and a.aaz001 = c.aaz001 and a.aaz001 = d.aaz001 and a.aac001=b.aac001  and b.aae140 ='12' and a.aac001 = e.aac001 and a.aaz002 =:aaz002  group by a.aaz002,a.aac001,a.aaz001, a.aae008,a.aae009,a.aae010,  b.aae140,d.aab020,d.aab001,c.aab004,e.eac001,e.aac003,b.aae002,d.aab019");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 283 */     query.setLong("aaz002", aaz002.longValue());
/*     */     
/* 285 */     Iterator<Object[]> ite = query.list().iterator();
/* 286 */     if (!ite.hasNext()) {
/* 287 */       throw new AppException("鏈壘鍒板眳淇濈即璐归€€杩樹簨浠?);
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
/* 298 */     if (ite.hasNext()) {
/*     */       
/* 300 */       Object[] obj = ite.next();
/* 301 */       Long aaz002_1 = Long.valueOf(obj[0].toString());
/* 302 */       Long aac001 = Long.valueOf(obj[1].toString());
/* 303 */       Long aaz001 = Long.valueOf(obj[2].toString());
/* 304 */       String aae008 = null;
/* 305 */       if (obj[3] != null) aae008 = obj[3].toString(); 
/* 306 */       String aae009 = null;
/* 307 */       if (obj[4] != null) aae009 = obj[4].toString(); 
/* 308 */       String aae010 = null;
/* 309 */       if (obj[5] != null) aae010 = obj[5].toString(); 
/* 310 */       Double aae058 = Double.valueOf(obj[6].toString());
/*     */       
/* 312 */       String aae140 = obj[7].toString();
/* 313 */       String aab020 = obj[8].toString();
/* 314 */       String aab004 = obj[9].toString();
/* 315 */       String aab001 = obj[10].toString();
/* 316 */       String eac001 = obj[11].toString();
/* 317 */       String aac003 = obj[12].toString();
/* 318 */       Long aae002 = Long.valueOf(obj[13].toString());
/* 319 */       String aab019 = obj[14].toString();
/*     */ 
/*     */       
/* 322 */       FinancePayDTO ft = new FinancePayDTO();
/* 323 */       List<ItemDTO> fundList = new ArrayList<ItemDTO>();
/* 324 */       FinanacePayAssistantDTO fpa = new FinanacePayAssistantDTO();
/*     */       
/* 326 */       ItemDTO dto1 = new ItemDTO();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 334 */       dto1.setAaa157("12056K");
/* 335 */       dto1.setEad018(aae058);
/*     */       
/* 337 */       listi.add(dto1);
/*     */ 
/*     */       
/* 340 */       ft.setAaa121("T20014");
/* 341 */       ft.setAaz002(aaz002);
/* 342 */       ft.setAae002(aae002);
/*     */       
/* 344 */       ft.setAab033("0");
/* 345 */       ft.setAae140(aae140);
/* 346 */       ft.setAae020("0");
/* 347 */       ft.setAae022(aae058);
/* 348 */       ft.setAae024("0");
/* 349 */       ft.setAae026("0");
/* 350 */       ft.setAae028("0");
/* 351 */       ft.setEzd001("00");
/* 352 */       ft.setEab024("0");
/* 353 */       ft.setAab084("0");
/* 354 */       ft.setAae145("21");
/* 355 */       ft.setAae008(aae008);
/* 356 */       ft.setAae009(aae009);
/* 357 */       ft.setAae010(aae010);
/* 358 */       if (ft.getEad031() != null)
/* 359 */       { ft.setEad031(Double.valueOf(Arith.add(aae058.doubleValue(), ft.getEad031().doubleValue()))); }
/* 360 */       else { ft.setEad031(Double.valueOf(aae058.doubleValue())); }
/*     */       
/* 362 */       ft.setAac001(aac001);
/* 363 */       ft.setAaz001(aaz001);
/*     */       
/* 365 */       fpa.setAab004(aab004);
/* 366 */       fpa.setAab001(aab001);
/* 367 */       fpa.setEac001(eac001);
/* 368 */       fpa.setAac003(aac003);
/* 369 */       fpa.setAab019(aab019);
/* 370 */       fpa.setAab020(aab020);
/*     */       
/* 372 */       List<ItemDTO> list = listi;
/* 373 */       if (list != null && !list.isEmpty()) {
/* 374 */         fundList.addAll(list);
/*     */       }
/* 376 */       ft.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 377 */       StringBuffer qs = new StringBuffer();
/* 378 */       JSONObject jsonin = JSONObject.fromObject(ft);
/* 379 */       qs.append(jsonin.toString());
/* 380 */       qs.append(";");
/* 381 */       JSONArray jsonarr = JSONArray.fromObject(fundList);
/* 382 */       qs.append(jsonarr.toString());
/* 383 */       qs.append(";");
/* 384 */       jsonin = JSONObject.fromObject(fpa);
/* 385 */       qs.append(jsonin.toString());
/*     */       
/* 387 */       String jsonout = (new FinanceInterface()).financeinterface(qs.toString());
/* 388 */       JSONObject jsonobj = JSONObject.fromObject(jsonout);
/* 389 */       if (jsonobj.getInt("ri_ret") != 0)
/* 390 */         throw new AppException("璋冪敤璐㈠姟鎺ュ彛澶辫触锛? + jsonobj.getString("rv_msg")); 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\oldage\bs\JBCashReturnBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
