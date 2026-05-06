/*     */ package WEB.com.insigma.siis.local.business.benefitpay.bs;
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
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac82;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac83;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Acd1;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Acd2;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Acd2Id;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Acd8;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.common.entity.Ae02;
/*     */ import com.insigma.siis.local.business.common.entity.Ae10;
/*     */ import com.insigma.siis.local.business.dependant.entity.Ac80;
/*     */ import com.insigma.siis.local.business.finance.bs.FinanceInterface;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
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
/*     */ public class OnceBenefitEventBS
/*     */   implements IEvent
/*     */ {
/*     */   OnceBenefitDTO onceBenefitDTO;
/*     */   List<OnceBenefitItemDTO> items;
/*     */   
/*     */   public Object save() throws AppException {
/*  56 */     HBSession sess = HBUtil.getHBSession();
/*  57 */     Acd1 acd1 = new Acd1();
/*  58 */     BeanUtil.propertyCopy(this.onceBenefitDTO, acd1);
/*  59 */     sess.save(acd1);
/*     */     
/*  61 */     for (int i = 0; i < this.items.size(); i++) {
/*  62 */       OnceBenefitItemDTO obiDTO = this.items.get(i);
/*  63 */       Acd2 acd2 = new Acd2();
/*  64 */       BeanUtil.propertyCopy(obiDTO, acd2);
/*  65 */       Acd2Id id = new Acd2Id();
/*  66 */       id.setAaz308(obiDTO.getAaz308());
/*  67 */       id.setAaa036(obiDTO.getAaa036());
/*  68 */       acd2.setId(id);
/*  69 */       sess.save(acd2);
/*     */     } 
/*  71 */     return null;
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
/*  82 */     HBSession sess = HBUtil.getHBSession();
/*  83 */     Acd1 acd1 = (Acd1)sess.load(Acd1.class, aaz308);
/*  84 */     this.onceBenefitDTO = new OnceBenefitDTO();
/*  85 */     BeanUtil.propertyCopy(acd1, this.onceBenefitDTO);
/*     */     
/*  87 */     this.items = new ArrayList<OnceBenefitItemDTO>();
/*  88 */     List<Acd2> acd2List = sess.createQuery("from Acd2 a where a.id.aaz308=" + aaz308).list();
/*  89 */     for (int i = 0; i < acd2List.size(); i++) {
/*  90 */       Acd2 acd2 = acd2List.get(i);
/*  91 */       OnceBenefitItemDTO obiDTO = new OnceBenefitItemDTO();
/*  92 */       BeanUtil.propertyCopy(acd2, obiDTO);
/*  93 */       obiDTO.setAaz308(acd2.getId().getAaz308());
/*  94 */       obiDTO.setAaa036(acd2.getId().getAaa036());
/*  95 */       this.items.add(obiDTO);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {
/* 106 */     HBSession sess = HBUtil.getHBSession();
/* 107 */     Ac82 ac82 = new Ac82();
/* 108 */     BeanUtil.propertyCopy(this.onceBenefitDTO, ac82);
/* 109 */     if ((this.onceBenefitDTO.getAae009() == null || this.onceBenefitDTO.getAae009().equals("")) && this.onceBenefitDTO.getAae010() != null && !this.onceBenefitDTO.getAae010().equals("") && this.onceBenefitDTO.getAae133() != null && !this.onceBenefitDTO.getAae133().equals("")) {
/* 110 */       ac82.setAae009(this.onceBenefitDTO.getAae133());
/*     */     }
/* 112 */     Long eaz047 = new Long(HBUtil.getSequence("SQ_EAZ047"));
/* 113 */     SysCal syscal = new SysCal();
/* 114 */     ac82.setEaz047(eaz047);
/* 115 */     ac82.setAae002(syscal.getPyym());
/* 116 */     ac82.setEae014("1");
/*     */ 
/*     */     
/* 119 */     Ae02 ae02 = (Ae02)sess.load(Ae02.class, this.onceBenefitDTO.getAaz002());
/*     */     
/* 121 */     String aaa121 = ae02.getAaa121();
/*     */     
/* 123 */     double eac046 = 0.0D;
/* 124 */     int count = 0;
/* 125 */     for (int i = 0; i < this.items.size(); i++) {
/* 126 */       OnceBenefitItemDTO obiDTO = this.items.get(i);
/* 127 */       CalcOnceBenefitBS cobBS = new CalcOnceBenefitBS();
/* 128 */       cobBS.setAac001(ac82.getAac001());
/* 129 */       cobBS.setAaa036(obiDTO.getAaa036());
/* 130 */       cobBS.setAae019(obiDTO.getAae019());
/* 131 */       cobBS.setAae041(obiDTO.getAae041());
/* 132 */       cobBS.setAae042(obiDTO.getAae042());
/*     */       
/* 134 */       if (aaa121.equals("I10009") || aaa121.equals("I10014") || aaa121.equals("J10002") || aaa121.equals("J10014") || aaa121.equals("T10004") || aaa121.equals("T20004") || aaa121.equals("T20050") || aaa121.equals("J10007") || aaa121.equals("T20011") || aaa121.equals("T20020") || aaa121.equals("T20025") || aaa121.equals("T20022") || aaa121.equals("T20028") || aaa121.equals("T30016") || 
/* 135 */         aaa121.equals("I10002") || aaa121.equals("I10020") || aaa121.equals("I10042") || aaa121.equals("I10038") || aaa121.equals("I10039") || aaa121.equals("I10041") || aaa121.equals("I20011") || aaa121.equals("T30020") || aaa121.equals("T30021")) {
/* 136 */         cobBS.setCheckTermYM(false);
/*     */       }
/*     */       
/* 139 */       if (aaa121.equals("L10003") || aaa121.equals("L10025") || aaa121.equals("M10003") || aaa121.equals("I10045") || aaa121.equals("I10024") || aaa121.equals("I10026") || aaa121.equals("I10046")) {
/* 140 */         cobBS.setIgnoreOnceItemCompare(true);
/*     */       }
/*     */       
/* 143 */       if (aaa121.equals("I10012")) {
/* 144 */         cobBS.setIgnoreBenefitItem(false);
/*     */       }
/*     */ 
/*     */       
/* 148 */       if ((aaa121.equals("I10021") || aaa121.equals("I10005")) && this.onceBenefitDTO.getEae003().equals("13")) {
/* 149 */         cobBS.setIgnorelandbfje(false);
/*     */       }
/*     */       
/* 152 */       cobBS.calc();
/* 153 */       for (int j = 0; j < cobBS.getDetailList().size(); j++) {
/* 154 */         Long eaz048 = new Long(HBUtil.getSequence("SQ_EAZ048"));
/* 155 */         BenefitPayDetailDTO detailDTO = cobBS.getDetailList().get(j);
/* 156 */         Ac83 ac83 = new Ac83();
/* 157 */         BeanUtil.propertyCopy(detailDTO, ac83);
/* 158 */         ac83.setEaz048(eaz048);
/* 159 */         ac83.setEaz047(eaz047);
/* 160 */         sess.save(ac83);
/* 161 */         eac046 = Arith.add(eac046, ac83.getAae019().doubleValue());
/* 162 */         count++;
/*     */       } 
/*     */     } 
/* 165 */     if (count > 0) {
/* 166 */       Long eaz070 = null;
/* 167 */       Long eaz035 = null;
/* 168 */       if (ac82.getAae145().equals("21")) {
/* 169 */         eaz070 = new Long(HBUtil.getSequence("SQ_EAZ070"));
/* 170 */         eaz035 = new Long(HBUtil.getSequence("SQ_EAZ035"));
/*     */       } else {
/* 172 */         eaz070 = new Long(0L);
/* 173 */         eaz035 = new Long(0L);
/*     */       } 
/* 175 */       ac82.setEaz070(eaz070);
/* 176 */       ac82.setEaz035(eaz035);
/* 177 */       ac82.setEac046(Double.valueOf(eac046));
/* 178 */       double eic013 = 0.0D;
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
/* 199 */       if (ac82.getEae003().equals("10") || ac82.getEae003().equals("11") || ac82.getEae003().equals("13") || ac82.getEae003().equals("16")) {
/* 200 */         sess.flush();
/* 201 */         eic013 = Double.parseDouble(HBUtil.getValueFromTab("nvl(sum(aae019),0)", "ac83", "eaz047=" + eaz047 + " and aaa036 in ('101020','111012','111402','131020','161020')"));
/*     */       } 
/* 203 */       ac82.setEic013(new Double(eic013));
/* 204 */       sess.save(ac82);
/*     */ 
/*     */       
/* 207 */       if (ac82.getAae145().equals("21") && !ac82.getEae003().equals("50")) {
/*     */ 
/*     */         
/* 210 */         Long aac001 = ac82.getAac001();
/* 211 */         if (ae02.getAaa121().equals("L20001")) {
/* 212 */           List<Ac80> Ac80List = sess.createQuery("from Ac80 a where a.aaz002=:aaz002 and a.eac049='17' and a.eje002='1'").setLong("aaz002", ae02.getAaz002().longValue()).list();
/* 213 */           if (!Ac80List.isEmpty() && ((Ac80)Ac80List.get(0)).getAaz253() != null) {
/* 214 */             aac001 = ((Ac80)Ac80List.get(0)).getAaz253();
/*     */           }
/*     */         } 
/*     */ 
/*     */ 
/*     */         
/* 220 */         FinancePayDTO fp = new FinancePayDTO();
/* 221 */         Ae10 ae10 = (Ae10)sess.load(Ae10.class, ac82.getAaz001());
/* 222 */         Ab01 ab01 = (Ab01)sess.load(Ab01.class, ac82.getAaz001());
/*     */ 
/*     */ 
/*     */         
/* 226 */         Ac01 ac01 = (Ac01)sess.load(Ac01.class, aac001);
/*     */ 
/*     */         
/* 229 */         if (ae02.getAaa121().equalsIgnoreCase("I10012")) {
/* 230 */           String eae003 = this.onceBenefitDTO.getEae003();
/* 231 */           if (eae003.equals("10") || eae003.equals("91")) {
/* 232 */             fp.setAaa121("I10009");
/* 233 */           } else if (eae003.equals("11") || eae003.equals("92")) {
/* 234 */             fp.setAaa121("I10014");
/* 235 */           } else if (eae003.equals("30") || eae003.equals("93")) {
/* 236 */             fp.setAaa121("L10002");
/* 237 */           } else if (eae003.equals("40")) {
/* 238 */             fp.setAaa121("M10001");
/* 239 */           } else if (eae003.equals("50")) {
/* 240 */             fp.setAaa121("J10002");
/*     */           } 
/*     */         } else {
/* 243 */           fp.setAaa121(ae02.getAaa121());
/*     */         } 
/* 245 */         fp.setAaz002(this.onceBenefitDTO.getAaz002());
/* 246 */         fp.setAae002(ac82.getAae002());
/* 247 */         fp.setAae145(ac82.getAae145());
/* 248 */         fp.setEad031(ac82.getEac046());
/* 249 */         fp.setAaz001(ac82.getAaz001());
/*     */         
/* 251 */         fp.setAac001(aac001);
/* 252 */         fp.setAae008(ac82.getEaz049());
/* 253 */         if ((ac82.getEaz049() == null || ac82.getEaz049().equals("")) && ac82.getAae008() != null && !ac82.getAae008().equals("")) {
/* 254 */           fp.setAae008(ac82.getAae008());
/*     */         }
/*     */         
/* 257 */         fp.setAae009(ac82.getAae009());
/* 258 */         fp.setAae010(ac82.getAae010());
/* 259 */         fp.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 260 */         FinanacePayAssistantDTO fpa = new FinanacePayAssistantDTO();
/* 261 */         fpa.setAaz159(ac82.getAaz159());
/* 262 */         fpa.setAab001(ab01.getAab001());
/* 263 */         fpa.setAab004(ae10.getAab004());
/* 264 */         fpa.setEac001(ac01.getEac001());
/* 265 */         fpa.setAac003(ac01.getAac003());
/* 266 */         fpa.setEae021(this.onceBenefitDTO.getEae021());
/* 267 */         fpa.setAae133(this.onceBenefitDTO.getAae133());
/* 268 */         fpa.setAae136(this.onceBenefitDTO.getAae136());
/* 269 */         fpa.setAab019(ab01.getAab019());
/* 270 */         fpa.setAab020(ab01.getAab020());
/* 271 */         fpa.setEae055(this.onceBenefitDTO.getEae055());
/* 272 */         fpa.setEae056(this.onceBenefitDTO.getEae056());
/*     */ 
/*     */ 
/*     */         
/* 276 */         Iterator<Object[]> it = sess.createQuery("select c.aaa157,sum(b.aae019) from Ac82 a,Ac83 b,Aa17 c where a.eaz047=b.eaz047 and b.aaa036=c.aaa036 and a.aaz308=:aaz308 group by c.aaa157")
/* 277 */           .setLong("aaz308", ac82.getAaz308().longValue()).list().iterator();
/* 278 */         ArrayList<FinancePayItemDTO> fundList = new ArrayList<FinancePayItemDTO>();
/* 279 */         while (it.hasNext()) {
/* 280 */           Object[] obj = it.next();
/* 281 */           FinancePayItemDTO item = new FinancePayItemDTO();
/* 282 */           item.setAaa157((String)obj[0]);
/* 283 */           item.setEad018((Double)obj[1]);
/* 284 */           fundList.add(item);
/*     */         } 
/*     */ 
/*     */         
/* 288 */         StringBuffer sb = new StringBuffer();
/* 289 */         JSONObject jsonin = JSONObject.fromObject(fp);
/* 290 */         sb.append(jsonin.toString());
/* 291 */         sb.append(";");
/* 292 */         JSONArray jsonarr = JSONArray.fromObject(fundList);
/* 293 */         sb.append(jsonarr.toString());
/* 294 */         sb.append(";");
/* 295 */         jsonin = JSONObject.fromObject(fpa);
/* 296 */         sb.append(jsonin.toString());
/*     */         
/* 298 */         String jsonout = (new FinanceInterface()).financeinterface(sb.toString());
/* 299 */         JSONObject jsonobj = JSONObject.fromObject(jsonout);
/* 300 */         if (jsonobj.getInt("ri_ret") != 0) {
/* 301 */           throw new AppException("璋冪敤璐㈠姟鎺ュ彛澶辫触锛? + jsonobj.getString("rv_msg"));
/*     */         }
/* 303 */         Long ead001 = Long.valueOf(jsonobj.getLong("ead001"));
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 308 */         if (this.onceBenefitDTO.getEaz049() != null && !this.onceBenefitDTO.getEaz049().equals("") && 
/* 309 */           this.onceBenefitDTO.getAae009() != null && !this.onceBenefitDTO.getAae009().equals("") && 
/* 310 */           this.onceBenefitDTO.getAae010() != null && !this.onceBenefitDTO.getAae010().equals(""))
/*     */         {
/* 312 */           if (!aaa121.equals("I10009") && !aaa121.equals("I10014") && !aaa121.equals("M10001") && 
/* 313 */             !aaa121.equals("L10002") && !aaa121.equals("L10003") && !aaa121.equals("L10004")) aaa121.equals("L10009");
/*     */         
/*     */         }
/*     */ 
/*     */ 
/*     */         
/* 319 */         Acd8 acd8 = new Acd8();
/* 320 */         BeanUtil.propertyCopy(ac82, acd8);
/* 321 */         acd8.setEad001(ead001);
/* 322 */         acd8.setEaz035(eaz035);
/* 323 */         acd8.setEac063(acd8.getEac046());
/* 324 */         sess.save(acd8);
/* 325 */         sess.flush();
/*     */ 
/*     */         
/* 328 */         String sql = "insert into abc1(aae002,ead001,eaz035,eae003,aae008,aae145,aaz001,eac046,eac063,eac090) ";
/* 329 */         sql = String.valueOf(sql) + "select aae002,ead001,eaz035,eae003,aae008,aae145,aaz001,eac046,eac063,eac090 ";
/* 330 */         sql = String.valueOf(sql) + "from (select a.aae002,a.ead001,a.eaz035,a.eae003,'9999' aae008,a.aae145,a.aaz001,sum(a.eac046) eac046,sum(a.eac063) eac063,count(distinct a.aac001) eac090 ";
/* 331 */         sql = String.valueOf(sql) + "from acd8 a where a.eaz070=" + eaz070;
/* 332 */         sql = String.valueOf(sql) + " group by a.aae002,a.ead001,a.eaz035,a.eae003,a.aae145,a.aaz001)";
/* 333 */         HBUtil.executeUpdate(sql);
/*     */ 
/*     */         
/* 336 */         sql = "insert into abc2(aae002,ead001,eaz035,eae003,aae008,aae145,aaz001,aab019,aaa157,eac046) ";
/* 337 */         sql = String.valueOf(sql) + "select  aae002,ead001,eaz035,eae003,aae008,aae145,aaz001,aab019,aaa157,eac046 ";
/* 338 */         sql = String.valueOf(sql) + "from (select a.aae002,a.ead001,a.eaz035,a.eae003,'9999' aae008,a.aae145,a.aaz001,d.aab019,e.aaa157,sum(c.aae019) eac046 ";
/* 339 */         sql = String.valueOf(sql) + "from acd8 a,ac82 b,ac83 c,ab01 d,aa17 e ";
/* 340 */         sql = String.valueOf(sql) + "where a.eaz070=" + eaz070 + " and a.eaz070=b.eaz070 and b.eaz047=c.eaz047 and a.aaz001=d.aaz001 and c.aaa036=e.aaa036 ";
/* 341 */         sql = String.valueOf(sql) + "group by a.aae002,a.ead001,a.eaz035,a.eae003,a.aae145,a.aaz001,d.aab019,e.aaa157)";
/* 342 */         HBUtil.executeUpdate(sql);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public OnceBenefitDTO getOnceBenefitDTO() {
/* 351 */     return this.onceBenefitDTO;
/*     */   }
/*     */   
/*     */   public void setOnceBenefitDTO(OnceBenefitDTO onceBenefitDTO) {
/* 355 */     this.onceBenefitDTO = onceBenefitDTO;
/*     */   }
/*     */   
/*     */   public List<OnceBenefitItemDTO> getItems() {
/* 359 */     return this.items;
/*     */   }
/*     */   
/*     */   public void setItems(List<OnceBenefitItemDTO> items) {
/* 363 */     this.items = items;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\benefitpay\bs\OnceBenefitEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
