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
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.SQLException;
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
/*     */ 
/*     */ 
/*     */ public class JBSwtfBS
/*     */   extends BSSupport
/*     */ {
/*     */   private Long aaz308;
/*     */   private Ac14 ac14;
/*     */   private List<Ac14> ac14List;
/*     */   private List<Ac43> ac43List;
/*     */   
/*     */   public ArchiveQueryDTO getCashInfo(Long aac001, Long aae041, Long aae042) throws AppException {
/*  58 */     HBSession sess = HBUtil.getHBSession();
/*  59 */     ArchiveQueryDTO archiveQueryDTO = new ArchiveQueryDTO();
/*  60 */     String sql = "select a.aaz223,a.eaz058,a.eaz035,a.aaa027,a.aae002, a.aae003, a.aaa115, a.aab033, a.aac001, a.aaz001, a.aae140, a.eac002, a.eac003, a.aic020, a.aae020, a.aae021, a.aae022, a.aae023, a.aae024, a.aae025, a.aae026, a.aae027, a.aae028, a.aae029,  a.aae058,a.eac066, a.aac013, a.aaz157, a.aaz159, a.aaz289, a.aae017, a.ezd001, a.aae300, a.aaz308, a.aae078, a.aae079 from Ac43 a where a.eac002='0' and a.aae140 in('12','17') and a.aae003 between " + 
/*     */ 
/*     */       
/*  63 */       aae041 + " and " + aae042;
/*  64 */     if (aac001.longValue() != 0L && aac001 != null) {
/*     */       
/*  66 */       sql = String.valueOf(sql) + " and a.aac001=" + aac001;
/*     */     } else {
/*     */       
/*  69 */       sql = String.valueOf(sql) + " and a.aae140 in('12')";
/*  70 */     }  sql = String.valueOf(sql) + " and  exists(select 1 from tax6208 t,tax6211 h where t.ywlsh=h.swlsh and t.flag=0 and h.sblsh=a.aaz223 and h.cxbz=0) ";
/*  71 */     sql = String.valueOf(sql) + " order by a.aae002 desc,a.aae003 desc";
/*  72 */     CommonQueryBS query = new CommonQueryBS();
/*  73 */     query.setConnection(sess.connection());
/*  74 */     query.setQuerySQL(sql);
/*  75 */     Vector<?> vector = query.query();
/*  76 */     Iterator<?> iterator = vector.iterator();
/*  77 */     List<Ac43DTO> ac43Lst = new ArrayList<Ac43DTO>();
/*  78 */     while (iterator.hasNext()) {
/*     */       
/*  80 */       HashMap tmp = (HashMap)iterator.next();
/*  81 */       Ac43DTO ac43dto = new Ac43DTO();
/*  82 */       CopyIgnoreProperty.copyHashMap(tmp, ac43dto);
/*  83 */       if (tmp.get("aae003") != null && !tmp.get("aae003").equals("0") && !tmp.get("aae003").equals("")) {
/*  84 */         ac43dto.setYear(ac43dto.getAae003().toString().substring(0, 4));
/*     */       }
/*  86 */       ac43Lst.add(ac43dto);
/*     */     } 
/*  88 */     archiveQueryDTO.setAc43Lst(ac43Lst);
/*  89 */     return archiveQueryDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(JBCashReturnDTO dto) throws AppException {
/* 100 */     HBSession sess = HBUtil.getHBSession();
/* 101 */     if (dto.getAc43Data() != null && dto.getAc43Data() != "") {
/* 102 */       Ac71 ac71 = new Ac71();
/* 103 */       CopyEventBeanExtends.copy(dto, ac71);
/* 104 */       sess.save(ac71);
/* 105 */       JSONArray jList = JSONArray.fromObject(dto.getAc43Data());
/* 106 */       for (int i = 0; i < jList.size(); i++) {
/*     */         
/* 108 */         JSONObject jObj = jList.getJSONObject(i);
/* 109 */         boolean checked = jObj.getBoolean("check");
/* 110 */         if (checked) {
/*     */           
/* 112 */           Ac14 ac14 = new Ac14();
/* 113 */           ac14.setAaz223(Long.valueOf(jObj.getLong("aaz223")));
/* 114 */           ac14.setAaz308(ac71.getAaz308());
/* 115 */           ac14.setEaz039(Long.valueOf(HBUtil.getSequence("SQ_EAZ039")));
/* 116 */           sess.save(ac14);
/*     */         } 
/*     */       } 
/* 119 */       sess.flush();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/* 127 */     this.aaz308 = aaz308;
/*     */ 
/*     */     
/* 130 */     HBSession sess = HBUtil.getHBSession();
/* 131 */     Query queryAc14 = sess.createQuery(
/* 132 */         "from Ac14 a where a.aaz308=:aaz308");
/* 133 */     queryAc14.setLong("aaz308", aaz308.longValue());
/* 134 */     this.ac14List = queryAc14.list();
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
/* 154 */     HBSession sess = HBUtil.getHBSession();
/* 155 */     SysCal syscal = new SysCal();
/* 156 */     String eaz035 = HBUtil.getSequence("SQ_EAZ035");
/* 157 */     Ac43DTO ac43DTO = new Ac43DTO();
/* 158 */     for (int i = 0; i < this.ac14List.size(); i++) {
/*     */       
/* 160 */       this.ac14 = this.ac14List.get(i);
/* 161 */       Query queryAc43 = sess.createQuery(
/* 162 */           "from Ac43 a where a.aaz223=:aaz223");
/* 163 */       queryAc43.setLong("aaz223", this.ac14.getAaz223().longValue());
/* 164 */       Ac43 ac43 = queryAc43.list().get(0);
/* 165 */       BeanUtil.propertyCopy(ac43, ac43DTO);
/* 166 */       ac43.setEac002("1");
/* 167 */       sess.update(ac43);
/* 168 */       Long aaz223 = Long.valueOf(HBUtil.getSequence("SQ_AAZ223"));
/* 169 */       Ac43 ac43_1 = new Ac43();
/* 170 */       ac43DTO.setAae020(Double.valueOf(0.0D - ac43DTO.getAae020().doubleValue()));
/* 171 */       ac43DTO.setAae021(Double.valueOf(0.0D - ac43DTO.getAae021().doubleValue()));
/* 172 */       ac43DTO.setAae022(Double.valueOf(0.0D - ac43DTO.getAae022().doubleValue()));
/* 173 */       ac43DTO.setAae023(Double.valueOf(0.0D - ac43DTO.getAae023().doubleValue()));
/* 174 */       ac43DTO.setAae024(Double.valueOf(0.0D - ac43DTO.getAae024().doubleValue()));
/* 175 */       ac43DTO.setAae025(Double.valueOf(0.0D - ac43DTO.getAae025().doubleValue()));
/* 176 */       ac43DTO.setAae026(Double.valueOf(0.0D - ac43DTO.getAae026().doubleValue()));
/* 177 */       ac43DTO.setAae027(Double.valueOf(0.0D - ac43DTO.getAae027().doubleValue()));
/* 178 */       ac43DTO.setAae028(Double.valueOf(0.0D - ac43DTO.getAae028().doubleValue()));
/* 179 */       ac43DTO.setAae029(Double.valueOf(0.0D - ac43DTO.getAae029().doubleValue()));
/* 180 */       ac43DTO.setAae058(Double.valueOf(0.0D - ac43DTO.getAae058().doubleValue()));
/* 181 */       ac43DTO.setEac003(Long.valueOf(0L - ac43DTO.getEac003().longValue()));
/* 182 */       ac43DTO.setAae079(DateUtil.compactStringToDate(DateUtil.sysDateToNum().toString()));
/* 183 */       ac43DTO.setAaz223(aaz223);
/* 184 */       ac43DTO.setAaa115("2");
/* 185 */       ac43DTO.setEac002("2");
/* 186 */       ac43DTO.setAaa121("T20014");
/* 187 */       ac43DTO.setAaz308(this.aaz308);
/* 188 */       ac43DTO.setEaz035(Long.valueOf(Long.parseLong(eaz035)));
/* 189 */       CopyEventBeanExtends.copy(ac43DTO, ac43_1);
/* 190 */       sess.save(ac43_1);
/* 191 */       CallableStatement proc = null;
/* 192 */       String msg = "";
/*     */       try {
/* 194 */         proc = sess
/* 195 */           .connection()
/* 196 */           .prepareCall(
/* 197 */             "{ call sbp_lfjkbdh_interface_jx.updatetax6208(?,?,?,?)}");
/* 198 */         proc.setLong(1, aaz223.longValue());
/* 199 */         proc.setLong(2, this.ac14.getAaz223().longValue());
/* 200 */         proc.registerOutParameter(3, 4);
/* 201 */         proc.registerOutParameter(4, 12);
/* 202 */         proc.execute();
/* 203 */         Integer ret = Integer.valueOf(proc.getInt(3));
/* 204 */         msg = proc.getString(4);
/* 205 */         if (ret.intValue() == -1) {
/* 206 */           throw new AppException(msg);
/*     */         }
/* 208 */         sess.flush();
/* 209 */       } catch (Exception e) {
/* 210 */         throw new AppException(msg, e);
/*     */       } finally {
/*     */         try {
/* 213 */           if (proc != null)
/* 214 */             proc.close(); 
/* 215 */         } catch (SQLException ex) {
/* 216 */           throw new AppException("", ex);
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 259 */     List<ItemDTO> listi = new ArrayList<ItemDTO>();
/* 260 */     SQLQuery query = sess.createSQLQuery(" select a.aaz002,a.aac001,a.aaz001,a.aae008,a.aae009,a.aae010, (select sum(b.aae058)  from ac71 a, ac43 b, ac14 c where a.aaz308 = c.aaz308  and b.aaz223 = c.aaz223 and a.aaz002 = :aaz002) aae058, b.aae140,d.aab020,c.aab004,d.aab001,e.eac001,e.aac003,b.aae002  ,d.aab019 from ac71 a ,ac43 b,ae10 c,ab01 d,ac01 e  where a.aaz308 =b.aaz308 and a.aaz001 = c.aaz001 and a.aaz001 = d.aaz001 and a.aac001=b.aac001  and b.aae140 ='12' and a.aac001 = e.aac001 and a.aaz002 =:aaz002  group by a.aaz002,a.aac001,a.aaz001, a.aae008,a.aae009,a.aae010,  b.aae140,d.aab020,d.aab001,c.aab004,e.eac001,e.aac003,b.aae002,d.aab019");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 268 */     query.setLong("aaz002", aaz002.longValue());
/*     */     
/* 270 */     Iterator<Object[]> ite = query.list().iterator();
/* 271 */     if (!ite.hasNext()) {
/* 272 */       throw new AppException("鏈壘鍒板眳淇濈即璐归€€杩樹簨浠?);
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
/* 283 */     if (ite.hasNext()) {
/*     */       
/* 285 */       Object[] obj = ite.next();
/* 286 */       Long aaz002_1 = Long.valueOf(obj[0].toString());
/* 287 */       Long aac001 = Long.valueOf(obj[1].toString());
/* 288 */       Long aaz001 = Long.valueOf(obj[2].toString());
/* 289 */       String aae008 = null;
/* 290 */       if (obj[3] != null) aae008 = obj[3].toString(); 
/* 291 */       String aae009 = null;
/* 292 */       if (obj[4] != null) aae009 = obj[4].toString(); 
/* 293 */       String aae010 = null;
/* 294 */       if (obj[5] != null) aae010 = obj[5].toString(); 
/* 295 */       Double aae058 = Double.valueOf(obj[6].toString());
/*     */       
/* 297 */       String aae140 = obj[7].toString();
/* 298 */       String aab020 = obj[8].toString();
/* 299 */       String aab004 = obj[9].toString();
/* 300 */       String aab001 = obj[10].toString();
/* 301 */       String eac001 = obj[11].toString();
/* 302 */       String aac003 = obj[12].toString();
/* 303 */       Long aae002 = Long.valueOf(obj[13].toString());
/* 304 */       String aab019 = obj[14].toString();
/*     */ 
/*     */       
/* 307 */       FinancePayDTO ft = new FinancePayDTO();
/* 308 */       List<ItemDTO> fundList = new ArrayList<ItemDTO>();
/* 309 */       FinanacePayAssistantDTO fpa = new FinanacePayAssistantDTO();
/*     */       
/* 311 */       ItemDTO dto1 = new ItemDTO();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 319 */       dto1.setAaa157("12056K");
/* 320 */       dto1.setEad018(aae058);
/*     */       
/* 322 */       listi.add(dto1);
/*     */ 
/*     */       
/* 325 */       ft.setAaa121("T20014");
/* 326 */       ft.setAaz002(aaz002);
/* 327 */       ft.setAae002(aae002);
/*     */       
/* 329 */       ft.setAab033("0");
/* 330 */       ft.setAae140(aae140);
/* 331 */       ft.setAae020("0");
/* 332 */       ft.setAae022(aae058);
/* 333 */       ft.setAae024("0");
/* 334 */       ft.setAae026("0");
/* 335 */       ft.setAae028("0");
/* 336 */       ft.setEzd001("00");
/* 337 */       ft.setEab024("0");
/* 338 */       ft.setAab084("0");
/* 339 */       ft.setAae145("21");
/* 340 */       ft.setAae008(aae008);
/* 341 */       ft.setAae009(aae009);
/* 342 */       ft.setAae010(aae010);
/* 343 */       if (ft.getEad031() != null)
/* 344 */       { ft.setEad031(Double.valueOf(Arith.add(aae058.doubleValue(), ft.getEad031().doubleValue()))); }
/* 345 */       else { ft.setEad031(Double.valueOf(aae058.doubleValue())); }
/*     */       
/* 347 */       ft.setAac001(aac001);
/* 348 */       ft.setAaz001(aaz001);
/*     */       
/* 350 */       fpa.setAab004(aab004);
/* 351 */       fpa.setAab001(aab001);
/* 352 */       fpa.setEac001(eac001);
/* 353 */       fpa.setAac003(aac003);
/* 354 */       fpa.setAab019(aab019);
/* 355 */       fpa.setAab020(aab020);
/*     */       
/* 357 */       List<ItemDTO> list = listi;
/* 358 */       if (list != null && !list.isEmpty()) {
/* 359 */         fundList.addAll(list);
/*     */       }
/* 361 */       ft.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 362 */       StringBuffer qs = new StringBuffer();
/* 363 */       JSONObject jsonin = JSONObject.fromObject(ft);
/* 364 */       qs.append(jsonin.toString());
/* 365 */       qs.append(";");
/* 366 */       JSONArray jsonarr = JSONArray.fromObject(fundList);
/* 367 */       qs.append(jsonarr.toString());
/* 368 */       qs.append(";");
/* 369 */       jsonin = JSONObject.fromObject(fpa);
/* 370 */       qs.append(jsonin.toString());
/*     */       
/* 372 */       String jsonout = (new FinanceInterface()).financeinterface(qs.toString());
/* 373 */       JSONObject jsonobj = JSONObject.fromObject(jsonout);
/* 374 */       if (jsonobj.getInt("ri_ret") != 0)
/* 375 */         throw new AppException("璋冪敤璐㈠姟鎺ュ彛澶辫触锛? + jsonobj.getString("rv_msg")); 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\oldage\bs\JBSwtfBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
