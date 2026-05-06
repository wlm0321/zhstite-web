/*     */ package WEB.com.insigma.siis.local.business.landlessmgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PeopertyDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ShuXingAlterBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitPayDetailDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.CalcOnceBenefitBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FinanacePayAssistantDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FinancePayDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FinancePayItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60Id;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac61;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac82;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac83;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Acd8;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.entity.Aa02;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.common.entity.Ae02;
/*     */ import com.insigma.siis.local.business.common.entity.Ae10;
/*     */ import com.insigma.siis.local.business.finance.bs.FinanceInterface;
/*     */ import com.insigma.siis.local.business.landlessmgmt.bs.CxshbtffbzdDTO;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class CxshbtffbzdBS
/*     */ {
/*     */   List<OnceBenefitItemDTO> items;
/*     */   
/*     */   public CxshbtffbzdDTO getPersonInfo(Long aac001) throws AppException {
/*  53 */     HBSession sess = HBUtil.getHBSession();
/*  54 */     CxshbtffbzdDTO dto = new CxshbtffbzdDTO();
/*  55 */     Query query_ac01 = sess.createQuery("from Ac01 a where a.aac001=:aac001");
/*  56 */     query_ac01.setLong("aac001", aac001.longValue());
/*  57 */     List<Ac01> ac01Lst = query_ac01.list();
/*  58 */     Ac01 ac01 = new Ac01();
/*  59 */     if (ac01Lst.size() > 0) {
/*  60 */       ac01 = ac01Lst.get(0);
/*     */     } else {
/*  62 */       throw new AppException("娌¤浜哄憳淇℃伅锛?);
/*     */     } 
/*  64 */     CopyIgnoreProperty.copy(ac01, dto);
/*     */ 
/*     */     
/*  67 */     SQLQuery sQLQuery1 = sess.createSQLQuery("select opseno from Sbds_userlog where aac001 = '" + aac001.toString() + "' and eae024 = '0' and functionid = '1d125b8f42fd42dc585216e2b59cd5d4' ");
/*  68 */     if (sQLQuery1.list().size() > 0) {
/*  69 */       throw new AppException("娌¤浜哄憳宸茬粡鍋氳繃鍩庝埂鐢熸椿琛ヨ创鍙戞斁涓嶅厑璁稿啀娆℃搷浣滐紒");
/*     */     }
/*     */ 
/*     */     
/*  73 */     if (!ac01.getAac004().equals("2")) {
/*  74 */       throw new AppException("璇ヤ汉鍛樹笉涓哄コ鎬э紝涓嶈兘浜彈璇ユ斂绛栵紒");
/*     */     }
/*  76 */     int nl = DateUtil.monthsBetween_D(Long.valueOf(DateUtil.dateToString(HBUtil.getSysdate(), "yyyyMMdd")), ac01.getAac006());
/*  77 */     if (nl >= 720 || nl < 600) {
/*  78 */       throw new AppException("璇ヤ汉鍛樺勾榫勪笉鍦?0-60涔嬮棿锛屼笉绗﹀悎瑕佹眰锛?);
/*     */     }
/*     */     
/*  81 */     String sql = "select a.aac001 from ac60 a,ac61 b where a.aac001 = b.aac001 and a.eae003 = '12' and a.aae116 ='0' and a.aac001 = " + aac001;
/*  82 */     List<Ac60> list_ac60 = sess.createSQLQuery(sql).list();
/*  83 */     if (list_ac60.size() > 0) {
/*  84 */       throw new AppException("璇ヤ汉鍛樺凡缁忓湪浜彈鍩庝埂寰呴亣锛?);
/*     */     }
/*     */     
/*  87 */     SQLQuery sQLQuery2 = sess.createSQLQuery("select a.aaz159,a.aaz001,a.aaz289,a.aaz157,a.aac001 from ac20 a, ac02 b  where a.aae140 = '12' and a.aaz159 = b.aaz159 and   a.aac001 = b.aac001 and eac070 ='0' and b.aac008 = '1'  and a.aac001 =:aac001 ");
/*     */ 
/*     */ 
/*     */     
/*  91 */     sQLQuery2.setLong("aac001", aac001.longValue());
/*  92 */     List<Ac20> ac20Lst = sQLQuery2.list();
/*  93 */     if (ac20Lst.size() > 0) {
/*  94 */       Iterator<Object[]> ite = sQLQuery2.list().iterator();
/*  95 */       while (ite.hasNext()) {
/*  96 */         Object[] obj = ite.next();
/*  97 */         if (obj[0] != null)
/*  98 */           dto.setAaz159(Long.valueOf(obj[0].toString())); 
/*  99 */         if (obj[1] != null)
/* 100 */           dto.setAaz001(Long.valueOf(obj[1].toString())); 
/* 101 */         if (obj[2] != null)
/* 102 */           dto.setAaz289(Long.valueOf(obj[2].toString())); 
/* 103 */         if (obj[3] != null)
/* 104 */           dto.setAaz157(Long.valueOf(obj[3].toString())); 
/*     */       } 
/*     */     } else {
/* 107 */       throw new AppException("娌¤浜哄憳鍩庝埂灞呮皯鍙備繚淇℃伅锛?);
/*     */     } 
/*     */     
/* 110 */     Query query_aa02 = sess.createQuery("from Aa02 a where eaa022 in('1782') ");
/* 111 */     List<Aa02> aa02Lst = query_aa02.list();
/* 112 */     Aa02 aa02 = new Aa02();
/* 113 */     if (aa02Lst.size() > 0) {
/* 114 */       aa02 = aa02Lst.get(0);
/* 115 */       Query query_aa02_xn = sess.createQuery("from Aa02 a where eaa022 in('1783') ");
/* 116 */       List<Aa02> aa02Lst_xn = query_aa02_xn.list();
/* 117 */       Aa02 aa02_xn = new Aa02();
/* 118 */       if (aa02Lst_xn.size() > 0) {
/* 119 */         aa02_xn = aa02Lst_xn.get(0);
/*     */       } else {
/* 121 */         throw new AppException("鏌ヨ涓嶅埌瀵瑰簲鐨勫煄涔¤櫄鎷熼珮妗ｆ鍙傛暟锛?);
/*     */       } 
/* 123 */       if (dto.getAaz289().doubleValue() != aa02.getEaa023().doubleValue() && dto.getAaz289().doubleValue() != aa02_xn.getEaa023().doubleValue()) {
/* 124 */         throw new AppException("璇ヤ汉鍛樻病鏈夊弬鍔犻珮妗ｆ鍩庝埂锛屼笉绗﹀悎瑕佹眰锛?);
/*     */       }
/*     */     } else {
/* 127 */       throw new AppException("鏌ヨ涓嶅埌瀵瑰簲鐨勫煄涔￠珮妗ｆ鍙傛暟锛?);
/*     */     } 
/* 129 */     SQLQuery sQLQuery3 = sess.createSQLQuery("select a.bac150 from Bc15 a where a.aac147=:aac147");
/* 130 */     sQLQuery3.setString("aac147", ac01.getAae135());
/* 131 */     if (sQLQuery3.list().get(0) != null && !sQLQuery3.list().get(0).equals("")) {
/* 132 */       String lx = sQLQuery3.list().get(0).toString();
/* 133 */       if (!lx.equals("C") && !lx.equals("E") && !lx.equals("F")) {
/* 134 */         throw new AppException("闈濩/E/F绫讳汉鍛樹笉鍏佽姝ゆ搷浣滐紒");
/*     */       }
/* 136 */       dto.setBac150(lx);
/* 137 */       ShuXingAlterBS bs = new ShuXingAlterBS();
/* 138 */       PeopertyDTO dto1 = bs.getPeopertyDTO1(aac001);
/* 139 */       dto.setEaa082(dto1.getEaa082());
/* 140 */       dto.setEaa083(dto1.getEaa083());
/*     */     } else {
/* 142 */       throw new AppException("璇ヤ汉鍛樻病鏈夎繘琛岃寰佸湴鍒嗙被锛?);
/*     */     } 
/* 144 */     SQLQuery sQLQuery4 = sess.createSQLQuery("select sum(a.eac003) from ac43 a where   a.aac001=:aac001 and a.aae140 ='13' and a.eac002 ='0' and a.aae017 ='0' and a.aae078 ='1' ");
/*     */ 
/*     */     
/* 147 */     sQLQuery4.setLong("aac001", ac01.getAac001().longValue());
/* 148 */     if (sQLQuery4.list().get(0) != null && !sQLQuery4.list().get(0).equals("")) {
/* 149 */       Long eac003 = Long.valueOf(sQLQuery4.list().get(0).toString());
/* 150 */       if (eac003.longValue() < 180L) {
/* 151 */         throw new AppException("璇ヤ汉鍛樼即璐逛笉婊?5骞达紝涓嶇鍚堟潯浠讹紒");
/*     */       }
/*     */     } else {
/* 154 */       throw new AppException("璇ヤ汉鍛樻棤缂磋垂淇℃伅锛屼笉绗﹀悎鏉′欢锛?);
/*     */     } 
/*     */     
/* 157 */     SQLQuery sQLQuery5 = sess.createSQLQuery("select 202101 , to_char(add_months(to_date(aac006,'yyyyMMdd'),720),'yyyyMM'),nvl((select a.eaa023 from Aa02 a,bc15 b  where eaa022 = (decode(b.bac150,'E','1799','C','1795','F','1796','G','1797','H','1798')) and b.aac147 = m.aae135 ),0) from ac01 m where  m.aac001=:aac001 ");
/*     */ 
/*     */     
/* 160 */     sQLQuery5.setLong("aac001", ac01.getAac001().longValue());
/* 161 */     Iterator<Object[]> ite1 = sQLQuery5.list().iterator();
/* 162 */     while (ite1.hasNext()) {
/* 163 */       Object[] obj = ite1.next();
/* 164 */       if (obj[0] != null)
/* 165 */         dto.setAae041(Long.valueOf(obj[0].toString())); 
/* 166 */       if (obj[1] != null)
/* 167 */         dto.setAae042(Long.valueOf(obj[1].toString())); 
/* 168 */       if (obj[2] != null) {
/* 169 */         dto.setEic112(Double.valueOf(obj[2].toString()));
/*     */       }
/*     */     } 
/* 172 */     SysCal syscal = new SysCal();
/* 173 */     Long Pjym = Long.valueOf(syscal.getPjym().longValue() * 100L + 1L);
/* 174 */     int nl1 = DateUtil.monthsBetween_D(Pjym, Long.valueOf(dto.getAae041().longValue() * 100L + 1L)) + 1;
/* 175 */     dto.setBfys(nl1);
/* 176 */     dto.setBfje(Double.valueOf(nl1 * dto.getEic112().doubleValue()));
/*     */ 
/*     */ 
/*     */     
/* 180 */     SQLQuery sQLQuery6 = sess.createSQLQuery("select aae145,aae008,aae010,nvl(aae009,b.aac003) from ac60 a,ac01 b where eae003 = '13' and a.aac001 = b.aac001 and a.aac001 = :aac001 ");
/*     */     
/* 182 */     sQLQuery6.setLong("aac001", ac01.getAac001().longValue());
/* 183 */     Iterator<Object[]> ite2 = sQLQuery6.list().iterator();
/* 184 */     while (ite2.hasNext()) {
/* 185 */       Object[] obj = ite2.next();
/* 186 */       if (obj[0] != null && !"".equals(obj[0]))
/* 187 */         dto.setAae145(obj[0].toString()); 
/* 188 */       if (obj[1] != null && !"".equals(obj[1]))
/* 189 */         dto.setAae008(obj[1].toString()); 
/* 190 */       if (obj[2] != null && !"".equals(obj[2]))
/* 191 */         dto.setAae010(obj[2].toString()); 
/* 192 */       if (obj[3] != null && !"".equals(obj[3])) {
/* 193 */         dto.setAae009(obj[3].toString());
/*     */       }
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 200 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save(CxshbtffbzdDTO savedto) throws AppException {
/* 210 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 212 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 213 */     eventDto.setAaz002(savedto.getAaz002());
/* 214 */     eventDto.setAaz309("AC60");
/* 215 */     Long aaz308 = null;
/*     */     try {
/* 217 */       aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 218 */     } catch (Exception e) {
/* 219 */       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */     } 
/*     */     
/* 222 */     Ac60 ac60 = new Ac60();
/* 223 */     BeanUtil.propertyCopy(savedto, ac60);
/* 224 */     Ac60Id id = new Ac60Id();
/* 225 */     id.setAac001(savedto.getAac001());
/* 226 */     id.setEae003("12");
/* 227 */     ac60.setId(id);
/* 228 */     ac60.setEae007(savedto.getAae041());
/* 229 */     ac60.setAaz001(savedto.getAaz001());
/* 230 */     ac60.setAae116("0");
/*     */     
/* 232 */     sess.save(ac60);
/* 233 */     Ac61 ac61 = new Ac61();
/* 234 */     ac61.setAaz179(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ179"))));
/* 235 */     ac61.setAac001(savedto.getAac001());
/* 236 */     ac61.setAaa036("129996");
/* 237 */     ac61.setAae019(savedto.getEic112());
/* 238 */     ac61.setAae041(Long.valueOf(savedto.getAae041().longValue()));
/* 239 */     ac61.setAae042(Long.valueOf(savedto.getAae042().longValue()));
/* 240 */     sess.save(ac61);
/* 241 */     SysCal syscal = new SysCal();
/* 242 */     if (savedto.getAae041().longValue() < syscal.getPyym().longValue()) {
/* 243 */       ycxzfaudit(savedto, aaz308);
/*     */     }
/* 245 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void ycxzfaudit(CxshbtffbzdDTO cxdto, Long aaz308) throws AppException {
/* 252 */     HBSession sess = HBUtil.getHBSession();
/* 253 */     Ac82 ac82 = new Ac82();
/* 254 */     BeanUtil.propertyCopy(cxdto, ac82);
/* 255 */     if ((cxdto.getAae009() == null || cxdto.getAae009().equals("")) && cxdto.getAae010() != null && !cxdto.getAae010().equals("")) {
/* 256 */       ac82.setAae009(cxdto.getAac003());
/*     */     }
/* 258 */     Long eaz047 = new Long(HBUtil.getSequence("SQ_EAZ047"));
/* 259 */     SysCal syscal = new SysCal();
/* 260 */     ac82.setEaz047(eaz047);
/* 261 */     ac82.setAae002(syscal.getPyym());
/* 262 */     ac82.setEae014("1");
/* 263 */     ac82.setEae003("12");
/* 264 */     ac82.setAaz308(aaz308);
/*     */     
/* 266 */     Ae02 ae02 = (Ae02)sess.load(Ae02.class, cxdto.getAaz002());
/* 267 */     String aaa121 = ae02.getAaa121();
/* 268 */     double eac046 = 0.0D;
/* 269 */     int count = 0;
/*     */     
/* 271 */     CalcOnceBenefitBS cobBS = new CalcOnceBenefitBS();
/* 272 */     cobBS.setAac001(cxdto.getAac001());
/* 273 */     cobBS.setAaa036("129996");
/* 274 */     cobBS.setAae019(cxdto.getEic112());
/* 275 */     cobBS.setAae041(cxdto.getAae041());
/* 276 */     cobBS.setAae042(cxdto.getAae042());
/* 277 */     cobBS.calc();
/* 278 */     for (int j = 0; j < cobBS.getDetailList().size(); j++) {
/* 279 */       Long eaz048 = new Long(HBUtil.getSequence("SQ_EAZ048"));
/* 280 */       BenefitPayDetailDTO detailDTO = cobBS.getDetailList().get(j);
/* 281 */       Ac83 ac83 = new Ac83();
/* 282 */       BeanUtil.propertyCopy(detailDTO, ac83);
/* 283 */       ac83.setEaz048(eaz048);
/* 284 */       ac83.setEaz047(eaz047);
/* 285 */       sess.save(ac83);
/* 286 */       eac046 = Arith.add(eac046, ac83.getAae019().doubleValue());
/* 287 */       count++;
/*     */     } 
/*     */     
/* 290 */     if (count > 0) {
/* 291 */       Long eaz070 = null;
/* 292 */       Long eaz035 = null;
/* 293 */       if (ac82.getAae145().equals("21")) {
/* 294 */         eaz070 = new Long(HBUtil.getSequence("SQ_EAZ070"));
/* 295 */         eaz035 = new Long(HBUtil.getSequence("SQ_EAZ035"));
/*     */       } else {
/* 297 */         eaz070 = new Long(0L);
/* 298 */         eaz035 = new Long(0L);
/*     */       } 
/* 300 */       ac82.setEaz070(eaz070);
/* 301 */       ac82.setEaz035(eaz035);
/* 302 */       ac82.setEac046(Double.valueOf(eac046));
/* 303 */       double eic013 = 0.0D;
/* 304 */       ac82.setEic013(new Double(eic013));
/* 305 */       sess.save(ac82);
/*     */ 
/*     */       
/* 308 */       if (ac82.getAae145().equals("21") && !ac82.getEae003().equals("50")) {
/* 309 */         Long aac001 = ac82.getAac001();
/*     */         
/* 311 */         FinancePayDTO fp = new FinancePayDTO();
/* 312 */         Ae10 ae10 = (Ae10)sess.load(Ae10.class, ac82.getAaz001());
/* 313 */         Ab01 ab01 = (Ab01)sess.load(Ab01.class, ac82.getAaz001());
/* 314 */         Ac01 ac01 = (Ac01)sess.load(Ac01.class, aac001);
/* 315 */         fp.setAaa121(ae02.getAaa121());
/* 316 */         fp.setAaz002(cxdto.getAaz002());
/* 317 */         fp.setAae002(ac82.getAae002());
/* 318 */         fp.setAae145(ac82.getAae145());
/* 319 */         fp.setEad031(ac82.getEac046());
/* 320 */         fp.setAaz001(ac82.getAaz001());
/* 321 */         fp.setAac001(aac001);
/* 322 */         fp.setAae008(ac82.getEaz049());
/* 323 */         if ((ac82.getEaz049() == null || ac82.getEaz049().equals("")) && ac82.getAae008() != null && !ac82.getAae008().equals("")) {
/* 324 */           fp.setAae008(ac82.getAae008());
/*     */         }
/* 326 */         fp.setAae009(ac82.getAae009());
/* 327 */         fp.setAae010(ac82.getAae010());
/* 328 */         fp.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 329 */         FinanacePayAssistantDTO fpa = new FinanacePayAssistantDTO();
/* 330 */         fpa.setAaz159(ac82.getAaz159());
/* 331 */         fpa.setAab001(ab01.getAab001());
/* 332 */         fpa.setAab004(ae10.getAab004());
/* 333 */         fpa.setEac001(ac01.getEac001());
/* 334 */         fpa.setAac003(ac01.getAac003());
/*     */ 
/*     */ 
/*     */         
/* 338 */         fpa.setAab019(ab01.getAab019());
/* 339 */         fpa.setAab020(ab01.getAab020());
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 345 */         Iterator<Object[]> it = sess.createQuery("select c.aaa157,sum(b.aae019) from Ac82 a,Ac83 b,Aa17 c where a.eaz047=b.eaz047 and b.aaa036=c.aaa036 and a.aaz308=:aaz308 group by c.aaa157")
/* 346 */           .setLong("aaz308", ac82.getAaz308().longValue()).list().iterator();
/* 347 */         ArrayList<FinancePayItemDTO> fundList = new ArrayList<FinancePayItemDTO>();
/* 348 */         while (it.hasNext()) {
/* 349 */           Object[] obj = it.next();
/* 350 */           FinancePayItemDTO item = new FinancePayItemDTO();
/* 351 */           item.setAaa157((String)obj[0]);
/* 352 */           item.setEad018((Double)obj[1]);
/* 353 */           fundList.add(item);
/*     */         } 
/* 355 */         StringBuffer sb = new StringBuffer();
/* 356 */         JSONObject jsonin = JSONObject.fromObject(fp);
/* 357 */         sb.append(jsonin.toString());
/* 358 */         sb.append(";");
/* 359 */         JSONArray jsonarr = JSONArray.fromObject(fundList);
/* 360 */         sb.append(jsonarr.toString());
/* 361 */         sb.append(";");
/* 362 */         jsonin = JSONObject.fromObject(fpa);
/* 363 */         sb.append(jsonin.toString());
/*     */         
/* 365 */         String jsonout = (new FinanceInterface()).financeinterface(sb.toString());
/* 366 */         JSONObject jsonobj = JSONObject.fromObject(jsonout);
/* 367 */         if (jsonobj.getInt("ri_ret") != 0) {
/* 368 */           throw new AppException("璋冪敤璐㈠姟鎺ュ彛澶辫触锛? + jsonobj.getString("rv_msg"));
/*     */         }
/* 370 */         Long ead001 = Long.valueOf(jsonobj.getLong("ead001"));
/*     */ 
/*     */         
/* 373 */         Acd8 acd8 = new Acd8();
/* 374 */         BeanUtil.propertyCopy(ac82, acd8);
/* 375 */         acd8.setEad001(ead001);
/* 376 */         acd8.setEaz035(eaz035);
/* 377 */         acd8.setEac063(acd8.getEac046());
/* 378 */         sess.save(acd8);
/* 379 */         sess.flush();
/*     */ 
/*     */         
/* 382 */         String sql = "insert into abc1(aae002,ead001,eaz035,eae003,aae008,aae145,aaz001,eac046,eac063,eac090) ";
/* 383 */         sql = String.valueOf(sql) + "select aae002,ead001,eaz035,eae003,aae008,aae145,aaz001,eac046,eac063,eac090 ";
/* 384 */         sql = String.valueOf(sql) + "from (select a.aae002,a.ead001,a.eaz035,a.eae003,'9999' aae008,a.aae145,a.aaz001,sum(a.eac046) eac046,sum(a.eac063) eac063,count(distinct a.aac001) eac090 ";
/* 385 */         sql = String.valueOf(sql) + "from acd8 a where a.eaz070=" + eaz070;
/* 386 */         sql = String.valueOf(sql) + " group by a.aae002,a.ead001,a.eaz035,a.eae003,a.aae145,a.aaz001)";
/* 387 */         HBUtil.executeUpdate(sql);
/*     */ 
/*     */         
/* 390 */         sql = "insert into abc2(aae002,ead001,eaz035,eae003,aae008,aae145,aaz001,aab019,aaa157,eac046) ";
/* 391 */         sql = String.valueOf(sql) + "select  aae002,ead001,eaz035,eae003,aae008,aae145,aaz001,aab019,aaa157,eac046 ";
/* 392 */         sql = String.valueOf(sql) + "from (select a.aae002,a.ead001,a.eaz035,a.eae003,'9999' aae008,a.aae145,a.aaz001,d.aab019,e.aaa157,sum(c.aae019) eac046 ";
/* 393 */         sql = String.valueOf(sql) + "from acd8 a,ac82 b,ac83 c,ab01 d,aa17 e ";
/* 394 */         sql = String.valueOf(sql) + "where a.eaz070=" + eaz070 + " and a.eaz070=b.eaz070 and b.eaz047=c.eaz047 and a.aaz001=d.aaz001 and c.aaa036=e.aaa036 ";
/* 395 */         sql = String.valueOf(sql) + "group by a.aae002,a.ead001,a.eaz035,a.eae003,a.aae145,a.aaz001,d.aab019,e.aaa157)";
/* 396 */         HBUtil.executeUpdate(sql);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\landlessmgmt\bs\CxshbtffbzdBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
