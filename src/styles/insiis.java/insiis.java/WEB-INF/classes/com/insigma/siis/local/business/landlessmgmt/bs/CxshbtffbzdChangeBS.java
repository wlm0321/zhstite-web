/*     */ package WEB.com.insigma.siis.local.business.landlessmgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitPayDetailDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.CalcOnceBenefitBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FinanacePayAssistantDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FinancePayDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FinancePayItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac82;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac83;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Acd8;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.common.entity.Ae02;
/*     */ import com.insigma.siis.local.business.common.entity.Ae10;
/*     */ import com.insigma.siis.local.business.finance.bs.FinanceInterface;
/*     */ import com.insigma.siis.local.business.landlessmgmt.bs.CxshbtffbzdChangeDTO;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class CxshbtffbzdChangeBS
/*     */ {
/*     */   List<OnceBenefitItemDTO> items;
/*     */   
/*     */   public CxshbtffbzdChangeDTO getPersonInfo(Long aac001) throws AppException {
/*  54 */     HBSession sess = HBUtil.getHBSession();
/*  55 */     CxshbtffbzdChangeDTO dto = new CxshbtffbzdChangeDTO();
/*  56 */     Query query_ac01 = sess.createQuery("from Ac01 a where a.aac001=:aac001");
/*  57 */     query_ac01.setLong("aac001", aac001.longValue());
/*  58 */     List<Ac01> ac01Lst = query_ac01.list();
/*  59 */     Ac01 ac01 = new Ac01();
/*  60 */     if (ac01Lst.size() > 0) {
/*  61 */       ac01 = ac01Lst.get(0);
/*     */     } else {
/*  63 */       throw new AppException("娌¤浜哄憳淇℃伅锛?);
/*     */     } 
/*  65 */     CopyIgnoreProperty.copy(ac01, dto);
/*     */ 
/*     */     
/*  68 */     SQLQuery sQLQuery1 = sess.createSQLQuery("select opseno from Sbds_userlog where aac001 = '" + aac001.toString() + "' and eae024 = '0' and functionid = '1d125b8f42fd42dc585216e2b59cd5d4' ");
/*  69 */     sQLQuery1.list().size();
/*     */ 
/*     */     
/*  72 */     String sql = "select a.aac001 from ac60 a,ac61 b where a.aac001 = b.aac001 and a.eae003 = '12' and a.aae116 ='0' and a.aac001 = " + aac001;
/*  73 */     List<Ac60> list_ac60 = sess.createSQLQuery(sql).list();
/*  74 */     if (list_ac60.size() == 0) {
/*  75 */       throw new AppException("璇ヤ汉鍛樻棤寰呴亣淇℃伅涓嶈兘杩涜璇ユ搷浣滐紒");
/*     */     }
/*  77 */     SQLQuery sQLQuery2 = sess.createSQLQuery("select aae145,aae008,aae010,nvl(aae009,b.aac003) from ac60 a,ac01 b where eae003 = '12' and a.aac001 = b.aac001 and a.aac001 = :aac001 ");
/*     */     
/*  79 */     sQLQuery2.setLong("aac001", ac01.getAac001().longValue());
/*  80 */     Iterator<Object[]> ite2 = sQLQuery2.list().iterator();
/*  81 */     while (ite2.hasNext()) {
/*  82 */       Object[] obj = ite2.next();
/*  83 */       if (obj[0] != null && !"".equals(obj[0]))
/*  84 */         dto.setAae145(obj[0].toString()); 
/*  85 */       if (obj[1] != null && !"".equals(obj[1]))
/*  86 */         dto.setAae008(obj[1].toString()); 
/*  87 */       if (obj[2] != null && !"".equals(obj[2]))
/*  88 */         dto.setAae010(obj[2].toString()); 
/*  89 */       if (obj[3] != null && !"".equals(obj[3]))
/*  90 */         dto.setAae009(obj[3].toString()); 
/*     */     } 
/*  92 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save(CxshbtffbzdChangeDTO savedto) throws AppException {
/* 102 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 104 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 105 */     eventDto.setAaz002(savedto.getAaz002());
/* 106 */     eventDto.setAaz309("AC60");
/* 107 */     Long aaz308 = null;
/*     */     try {
/* 109 */       aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 110 */     } catch (Exception e) {
/* 111 */       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */     } 
/*     */ 
/*     */     
/* 115 */     String hql = "from Ac60 where aac001 = :aac001 and eae003 in ('12') ";
/* 116 */     Query query = sess.createQuery(hql);
/* 117 */     query.setLong("aac001", savedto.getAac001().longValue());
/* 118 */     List<Ac60> Ac60list = query.list();
/* 119 */     if (Ac60list.size() > 0) {
/* 120 */       for (Ac60 Ac60 : Ac60list) {
/*     */         
/* 122 */         Ac60.setAae008(savedto.getAae008());
/* 123 */         Ac60.setAae010(savedto.getAae010());
/* 124 */         Ac60.setAae009(savedto.getAae009());
/* 125 */         Ac60.setAae145(savedto.getAae145());
/* 126 */         sess.update(Ac60);
/*     */       } 
/*     */     }
/*     */     
/* 130 */     String hql1 = "from Ac82 where aac001 = :aac001 and eae003 in ('12') and eaz070 = 0 ";
/* 131 */     Query query1 = sess.createQuery(hql1);
/* 132 */     query1.setLong("aac001", savedto.getAac001().longValue());
/* 133 */     List<Ac82> Ac82list = query1.list();
/* 134 */     if (Ac82list.size() > 0) {
/* 135 */       for (Ac82 Ac82 : Ac82list) {
/*     */         
/* 137 */         Ac82.setAae008(savedto.getAae008());
/* 138 */         Ac82.setAae010(savedto.getAae010());
/* 139 */         Ac82.setAae009(savedto.getAae009());
/* 140 */         Ac82.setAae145(savedto.getAae145());
/* 141 */         sess.update(Ac82);
/*     */       } 
/*     */     }
/*     */     
/* 145 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void ycxzfaudit(CxshbtffbzdChangeDTO cxdto, Long aaz308) throws AppException {
/* 152 */     HBSession sess = HBUtil.getHBSession();
/* 153 */     Ac82 ac82 = new Ac82();
/* 154 */     BeanUtil.propertyCopy(cxdto, ac82);
/* 155 */     if ((cxdto.getAae009() == null || cxdto.getAae009().equals("")) && cxdto.getAae010() != null && !cxdto.getAae010().equals("")) {
/* 156 */       ac82.setAae009(cxdto.getAac003());
/*     */     }
/* 158 */     Long eaz047 = new Long(HBUtil.getSequence("SQ_EAZ047"));
/* 159 */     SysCal syscal = new SysCal();
/* 160 */     ac82.setEaz047(eaz047);
/* 161 */     ac82.setAae002(syscal.getPyym());
/* 162 */     ac82.setEae014("1");
/* 163 */     ac82.setEae003("12");
/* 164 */     ac82.setAaz308(aaz308);
/*     */     
/* 166 */     Ae02 ae02 = (Ae02)sess.load(Ae02.class, cxdto.getAaz002());
/* 167 */     String aaa121 = ae02.getAaa121();
/* 168 */     double eac046 = 0.0D;
/* 169 */     int count = 0;
/*     */     
/* 171 */     CalcOnceBenefitBS cobBS = new CalcOnceBenefitBS();
/* 172 */     cobBS.setAac001(cxdto.getAac001());
/* 173 */     cobBS.setAaa036("129996");
/* 174 */     cobBS.setAae019(cxdto.getEic112());
/* 175 */     cobBS.setAae041(cxdto.getAae041());
/* 176 */     cobBS.setAae042(cxdto.getAae042());
/* 177 */     cobBS.calc();
/* 178 */     for (int j = 0; j < cobBS.getDetailList().size(); j++) {
/* 179 */       Long eaz048 = new Long(HBUtil.getSequence("SQ_EAZ048"));
/* 180 */       BenefitPayDetailDTO detailDTO = cobBS.getDetailList().get(j);
/* 181 */       Ac83 ac83 = new Ac83();
/* 182 */       BeanUtil.propertyCopy(detailDTO, ac83);
/* 183 */       ac83.setEaz048(eaz048);
/* 184 */       ac83.setEaz047(eaz047);
/* 185 */       sess.save(ac83);
/* 186 */       eac046 = Arith.add(eac046, ac83.getAae019().doubleValue());
/* 187 */       count++;
/*     */     } 
/*     */     
/* 190 */     if (count > 0) {
/* 191 */       Long eaz070 = null;
/* 192 */       Long eaz035 = null;
/* 193 */       if (ac82.getAae145().equals("21")) {
/* 194 */         eaz070 = new Long(HBUtil.getSequence("SQ_EAZ070"));
/* 195 */         eaz035 = new Long(HBUtil.getSequence("SQ_EAZ035"));
/*     */       } else {
/* 197 */         eaz070 = new Long(0L);
/* 198 */         eaz035 = new Long(0L);
/*     */       } 
/* 200 */       ac82.setEaz070(eaz070);
/* 201 */       ac82.setEaz035(eaz035);
/* 202 */       ac82.setEac046(Double.valueOf(eac046));
/* 203 */       double eic013 = 0.0D;
/* 204 */       ac82.setEic013(new Double(eic013));
/* 205 */       sess.save(ac82);
/*     */ 
/*     */       
/* 208 */       if (ac82.getAae145().equals("21") && !ac82.getEae003().equals("50")) {
/* 209 */         Long aac001 = ac82.getAac001();
/*     */         
/* 211 */         FinancePayDTO fp = new FinancePayDTO();
/* 212 */         Ae10 ae10 = (Ae10)sess.load(Ae10.class, ac82.getAaz001());
/* 213 */         Ab01 ab01 = (Ab01)sess.load(Ab01.class, ac82.getAaz001());
/* 214 */         Ac01 ac01 = (Ac01)sess.load(Ac01.class, aac001);
/* 215 */         fp.setAaa121(ae02.getAaa121());
/* 216 */         fp.setAaz002(cxdto.getAaz002());
/* 217 */         fp.setAae002(ac82.getAae002());
/* 218 */         fp.setAae145(ac82.getAae145());
/* 219 */         fp.setEad031(ac82.getEac046());
/* 220 */         fp.setAaz001(ac82.getAaz001());
/* 221 */         fp.setAac001(aac001);
/* 222 */         fp.setAae008(ac82.getEaz049());
/* 223 */         if ((ac82.getEaz049() == null || ac82.getEaz049().equals("")) && ac82.getAae008() != null && !ac82.getAae008().equals("")) {
/* 224 */           fp.setAae008(ac82.getAae008());
/*     */         }
/* 226 */         fp.setAae009(ac82.getAae009());
/* 227 */         fp.setAae010(ac82.getAae010());
/* 228 */         fp.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 229 */         FinanacePayAssistantDTO fpa = new FinanacePayAssistantDTO();
/* 230 */         fpa.setAaz159(ac82.getAaz159());
/* 231 */         fpa.setAab001(ab01.getAab001());
/* 232 */         fpa.setAab004(ae10.getAab004());
/* 233 */         fpa.setEac001(ac01.getEac001());
/* 234 */         fpa.setAac003(ac01.getAac003());
/*     */ 
/*     */ 
/*     */         
/* 238 */         fpa.setAab019(ab01.getAab019());
/* 239 */         fpa.setAab020(ab01.getAab020());
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 245 */         Iterator<Object[]> it = sess.createQuery("select c.aaa157,sum(b.aae019) from Ac82 a,Ac83 b,Aa17 c where a.eaz047=b.eaz047 and b.aaa036=c.aaa036 and a.aaz308=:aaz308 group by c.aaa157")
/* 246 */           .setLong("aaz308", ac82.getAaz308().longValue()).list().iterator();
/* 247 */         ArrayList<FinancePayItemDTO> fundList = new ArrayList<FinancePayItemDTO>();
/* 248 */         while (it.hasNext()) {
/* 249 */           Object[] obj = it.next();
/* 250 */           FinancePayItemDTO item = new FinancePayItemDTO();
/* 251 */           item.setAaa157((String)obj[0]);
/* 252 */           item.setEad018((Double)obj[1]);
/* 253 */           fundList.add(item);
/*     */         } 
/* 255 */         StringBuffer sb = new StringBuffer();
/* 256 */         JSONObject jsonin = JSONObject.fromObject(fp);
/* 257 */         sb.append(jsonin.toString());
/* 258 */         sb.append(";");
/* 259 */         JSONArray jsonarr = JSONArray.fromObject(fundList);
/* 260 */         sb.append(jsonarr.toString());
/* 261 */         sb.append(";");
/* 262 */         jsonin = JSONObject.fromObject(fpa);
/* 263 */         sb.append(jsonin.toString());
/*     */         
/* 265 */         String jsonout = (new FinanceInterface()).financeinterface(sb.toString());
/* 266 */         JSONObject jsonobj = JSONObject.fromObject(jsonout);
/* 267 */         if (jsonobj.getInt("ri_ret") != 0) {
/* 268 */           throw new AppException("璋冪敤璐㈠姟鎺ュ彛澶辫触锛? + jsonobj.getString("rv_msg"));
/*     */         }
/* 270 */         Long ead001 = Long.valueOf(jsonobj.getLong("ead001"));
/*     */ 
/*     */         
/* 273 */         Acd8 acd8 = new Acd8();
/* 274 */         BeanUtil.propertyCopy(ac82, acd8);
/* 275 */         acd8.setEad001(ead001);
/* 276 */         acd8.setEaz035(eaz035);
/* 277 */         acd8.setEac063(acd8.getEac046());
/* 278 */         sess.save(acd8);
/* 279 */         sess.flush();
/*     */ 
/*     */         
/* 282 */         String sql = "insert into abc1(aae002,ead001,eaz035,eae003,aae008,aae145,aaz001,eac046,eac063,eac090) ";
/* 283 */         sql = String.valueOf(sql) + "select aae002,ead001,eaz035,eae003,aae008,aae145,aaz001,eac046,eac063,eac090 ";
/* 284 */         sql = String.valueOf(sql) + "from (select a.aae002,a.ead001,a.eaz035,a.eae003,'9999' aae008,a.aae145,a.aaz001,sum(a.eac046) eac046,sum(a.eac063) eac063,count(distinct a.aac001) eac090 ";
/* 285 */         sql = String.valueOf(sql) + "from acd8 a where a.eaz070=" + eaz070;
/* 286 */         sql = String.valueOf(sql) + " group by a.aae002,a.ead001,a.eaz035,a.eae003,a.aae145,a.aaz001)";
/* 287 */         HBUtil.executeUpdate(sql);
/*     */ 
/*     */         
/* 290 */         sql = "insert into abc2(aae002,ead001,eaz035,eae003,aae008,aae145,aaz001,aab019,aaa157,eac046) ";
/* 291 */         sql = String.valueOf(sql) + "select  aae002,ead001,eaz035,eae003,aae008,aae145,aaz001,aab019,aaa157,eac046 ";
/* 292 */         sql = String.valueOf(sql) + "from (select a.aae002,a.ead001,a.eaz035,a.eae003,'9999' aae008,a.aae145,a.aaz001,d.aab019,e.aaa157,sum(c.aae019) eac046 ";
/* 293 */         sql = String.valueOf(sql) + "from acd8 a,ac82 b,ac83 c,ab01 d,aa17 e ";
/* 294 */         sql = String.valueOf(sql) + "where a.eaz070=" + eaz070 + " and a.eaz070=b.eaz070 and b.eaz047=c.eaz047 and a.aaz001=d.aaz001 and c.aaa036=e.aaa036 ";
/* 295 */         sql = String.valueOf(sql) + "group by a.aae002,a.ead001,a.eaz035,a.eae003,a.aae145,a.aaz001,d.aab019,e.aaa157)";
/* 296 */         HBUtil.executeUpdate(sql);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\landlessmgmt\bs\CxshbtffbzdChangeBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
