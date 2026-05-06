/*     */ package WEB.com.insigma.siis.local.business.injury.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac10;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitConfirmItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitPayDetailDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.CalcOnceBenefitBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FinanacePayAssistantDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FinancePayDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FinancePayItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac72;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac73;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac73Id;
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
/*     */ import com.insigma.siis.local.business.maternity.entity.Mc02;
/*     */ import com.insigma.siis.local.business.maternity.entity.Mc06;
/*     */ import com.insigma.siis.local.business.maternity.entity.Mc07;
/*     */ import com.insigma.siis.local.module.maternitymgmt.benefitconfirmbufa.BenefitConfirmBuFaForm;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.text.SimpleDateFormat;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class BenefitConfirmBuFaBS
/*     */ {
/*     */   OnceBenefitDTO onceBenefitDTO;
/*     */   List<OnceBenefitItemDTO> items;
/*     */   
/*     */   public void save(BenefitConfirmBuFaForm form, Long aaz308, Long aaz002) throws AppException {
/*  58 */     SysCal syscal = new SysCal();
/*  59 */     HBSession sess = HBUtil.getHBSession();
/*  60 */     Ac10 ac10 = new Ac10();
/*  61 */     ac10.setAac001(Long.valueOf(Long.parseLong(form.getAac001())));
/*  62 */     ac10.setAac155("MC02PR");
/*  63 */     ac10.setAac156((String)form.getAaz308());
/*  64 */     ac10.setAaz305(Long.valueOf(Long.parseLong(HBUtil.getSequence("sq_aaz305"))));
/*  65 */     sess.save(ac10);
/*  66 */     Mc02 mc02 = new Mc02();
/*  67 */     BeanUtil.propertyCopy(form, mc02);
/*  68 */     mc02.setAae002(syscal.getPyym());
/*  69 */     mc02.setAka107("2");
/*  70 */     mc02.setAaz002(aaz002);
/*  71 */     mc02.setAaz308(aaz308);
/*  72 */     sess.save(mc02);
/*     */     
/*  74 */     Ac72 ac72 = new Ac72();
/*  75 */     BeanUtil.propertyCopy(form, ac72);
/*  76 */     ac72.setAaz308(aaz308);
/*  77 */     sess.save(ac72);
/*  78 */     List<BenefitConfirmItemDTO> items = new ArrayList<BenefitConfirmItemDTO>();
/*  79 */     JSONArray jList = JSONArray.fromObject(form.getGrid2Data());
/*  80 */     for (int i = 0; i < jList.size(); i++) {
/*  81 */       JSONObject jObj = jList.getJSONObject(i);
/*  82 */       Ac73Id id = new Ac73Id();
/*  83 */       id.setAaz308(aaz308);
/*  84 */       id.setAaa036(jObj.getString("aaa036"));
/*  85 */       Ac73 ac73 = new Ac73();
/*  86 */       ac73.setId(id);
/*  87 */       ac73.setAae019(Double.valueOf(jObj.getDouble("benefit")));
/*  88 */       sess.save(ac73);
/*     */     } 
/*     */ 
/*     */     
/*  92 */     SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
/*  93 */     Long ymd = Long.valueOf(sdf.format(HBUtil.getSysdate()));
/*     */     
/*  95 */     String hql = "from Mc07 a where a.maz062<=" + ymd + " and a.maz063>=" + 
/*  96 */       ymd;
/*  97 */     Query query = sess.createQuery(hql);
/*  98 */     List<Mc07> list = query.list();
/*  99 */     Long aae002 = ((Mc07)list.get(0)).getAae002();
/*     */ 
/*     */ 
/*     */     
/* 103 */     Query query2 = sess.createQuery("from Mc06 a where a.aaz308=:aaz308")
/* 104 */       .setLong("aaz308", aaz308.longValue());
/* 105 */     List<Mc06> list2 = query2.list();
/* 106 */     if (list2.size() > 0) {
/* 107 */       throw new AppException("宸插瓨鍦ㄦ嫧浠樺崟鍙凤紒");
/*     */     }
/* 109 */     Mc06 mc06 = new Mc06();
/* 110 */     mc06.setEmc004(Long.valueOf(HBUtil.getSequence("SQ_EMC004")));
/* 111 */     mc06.setAaz308(aaz308);
/* 112 */     mc06.setAae002(aae002);
/* 113 */     Query query3 = sess.createQuery(
/* 114 */         "from Mc06 a where a.aae002=:aae002 order by a.emc005")
/* 115 */       .setLong("aae002", aae002.longValue());
/* 116 */     List<Mc06> list3 = query3.list();
/* 117 */     if (list3.size() == 0) {
/* 118 */       mc06.setEmc005(Long.valueOf(10001L));
/*     */     } else {
/* 120 */       mc06.setEmc005(Long.valueOf(((Mc06)list3.get(list3.size() - 1)).getEmc005().longValue() + 1L));
/*     */     } 
/* 122 */     sess.save(mc06);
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
/*     */   public Object save() throws AppException {
/* 141 */     HBSession sess = HBUtil.getHBSession();
/* 142 */     Acd1 acd1 = new Acd1();
/* 143 */     BeanUtil.propertyCopy(this.onceBenefitDTO, acd1);
/* 144 */     sess.save(acd1);
/*     */     
/* 146 */     for (int i = 0; i < this.items.size(); i++) {
/* 147 */       OnceBenefitItemDTO obiDTO = this.items.get(i);
/* 148 */       Acd2 acd2 = new Acd2();
/* 149 */       BeanUtil.propertyCopy(obiDTO, acd2);
/* 150 */       Acd2Id id = new Acd2Id();
/* 151 */       id.setAaz308(obiDTO.getAaz308());
/* 152 */       id.setAaa036(obiDTO.getAaa036());
/* 153 */       acd2.setId(id);
/* 154 */       sess.save(acd2);
/*     */     } 
/* 156 */     return null;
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
/* 167 */     HBSession sess = HBUtil.getHBSession();
/* 168 */     Acd1 acd1 = (Acd1)sess.load(Acd1.class, aaz308);
/* 169 */     this.onceBenefitDTO = new OnceBenefitDTO();
/* 170 */     BeanUtil.propertyCopy(acd1, this.onceBenefitDTO);
/*     */     
/* 172 */     this.items = new ArrayList<OnceBenefitItemDTO>();
/* 173 */     List<Acd2> acd2List = sess.createQuery("from Acd2 a where a.id.aaz308=" + aaz308).list();
/* 174 */     for (int i = 0; i < acd2List.size(); i++) {
/* 175 */       Acd2 acd2 = acd2List.get(i);
/* 176 */       OnceBenefitItemDTO obiDTO = new OnceBenefitItemDTO();
/* 177 */       BeanUtil.propertyCopy(acd2, obiDTO);
/* 178 */       obiDTO.setAaz308(acd2.getId().getAaz308());
/* 179 */       obiDTO.setAaa036(acd2.getId().getAaa036());
/* 180 */       this.items.add(obiDTO);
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
/* 191 */     HBSession sess = HBUtil.getHBSession();
/* 192 */     Ac82 ac82 = new Ac82();
/* 193 */     BeanUtil.propertyCopy(this.onceBenefitDTO, ac82);
/* 194 */     if ((this.onceBenefitDTO.getAae009() == null || this.onceBenefitDTO.getAae009().equals("")) && this.onceBenefitDTO.getAae010() != null && !this.onceBenefitDTO.getAae010().equals("") && this.onceBenefitDTO.getAae133() != null && !this.onceBenefitDTO.getAae133().equals("")) {
/* 195 */       ac82.setAae009(this.onceBenefitDTO.getAae133());
/*     */     }
/* 197 */     Long eaz047 = new Long(HBUtil.getSequence("SQ_EAZ047"));
/* 198 */     SysCal syscal = new SysCal();
/* 199 */     ac82.setEaz047(eaz047);
/* 200 */     ac82.setAae002(syscal.getPyym());
/* 201 */     ac82.setEae014("1");
/*     */ 
/*     */     
/* 204 */     Ae02 ae02 = (Ae02)sess.load(Ae02.class, this.onceBenefitDTO.getAaz002());
/*     */     
/* 206 */     String aaa121 = ae02.getAaa121();
/*     */     
/* 208 */     double eac046 = 0.0D;
/* 209 */     int count = 0;
/* 210 */     for (int i = 0; i < this.items.size(); i++) {
/* 211 */       OnceBenefitItemDTO obiDTO = this.items.get(i);
/* 212 */       CalcOnceBenefitBS cobBS = new CalcOnceBenefitBS();
/* 213 */       cobBS.setAac001(ac82.getAac001());
/* 214 */       cobBS.setAaa036(obiDTO.getAaa036());
/* 215 */       cobBS.setAae019(obiDTO.getAae019());
/* 216 */       cobBS.setAae041(obiDTO.getAae041());
/* 217 */       cobBS.setAae042(obiDTO.getAae042());
/*     */       
/* 219 */       if (aaa121.equals("I10009") || aaa121.equals("I10014") || aaa121.equals("J10002") || aaa121.equals("J10014") || aaa121.equals("T10004") || aaa121.equals("T20004") || aaa121.equals("J10007") || aaa121.equals("T20011") || aaa121.equals("T20020") || aaa121.equals("T20025") || aaa121.equals("T20022") || aaa121.equals("T20028") || aaa121.equals("T30016") || 
/* 220 */         aaa121.equals("I10002") || aaa121.equals("I10020") || aaa121.equals("I10042") || aaa121.equals("I10038") || aaa121.equals("I10039") || aaa121.equals("I10041") || aaa121.equals("I20011") || aaa121.equals("T30020") || aaa121.equals("T30021")) {
/* 221 */         cobBS.setCheckTermYM(false);
/*     */       }
/*     */       
/* 224 */       if (aaa121.equals("L10003") || aaa121.equals("L10025") || aaa121.equals("M10003") || aaa121.equals("I10045") || aaa121.equals("I10024") || aaa121.equals("I10026") || aaa121.equals("I10046")) {
/* 225 */         cobBS.setIgnoreOnceItemCompare(true);
/*     */       }
/*     */       
/* 228 */       if (aaa121.equals("I10012")) {
/* 229 */         cobBS.setIgnoreBenefitItem(false);
/*     */       }
/*     */ 
/*     */       
/* 233 */       if ((aaa121.equals("I10021") || aaa121.equals("I10005")) && this.onceBenefitDTO.getEae003().equals("13")) {
/* 234 */         cobBS.setIgnorelandbfje(false);
/*     */       }
/*     */       
/* 237 */       cobBS.calc();
/* 238 */       for (int j = 0; j < cobBS.getDetailList().size(); j++) {
/* 239 */         Long eaz048 = new Long(HBUtil.getSequence("SQ_EAZ048"));
/* 240 */         BenefitPayDetailDTO detailDTO = cobBS.getDetailList().get(j);
/* 241 */         Ac83 ac83 = new Ac83();
/* 242 */         BeanUtil.propertyCopy(detailDTO, ac83);
/* 243 */         ac83.setEaz048(eaz048);
/* 244 */         ac83.setEaz047(eaz047);
/* 245 */         sess.save(ac83);
/* 246 */         eac046 = Arith.add(eac046, ac83.getAae019().doubleValue());
/* 247 */         count++;
/*     */       } 
/*     */     } 
/* 250 */     if (count > 0) {
/* 251 */       Long eaz070 = null;
/* 252 */       Long eaz035 = null;
/* 253 */       if (ac82.getAae145().equals("21")) {
/* 254 */         eaz070 = new Long(HBUtil.getSequence("SQ_EAZ070"));
/* 255 */         eaz035 = new Long(HBUtil.getSequence("SQ_EAZ035"));
/*     */       } else {
/* 257 */         eaz070 = new Long(0L);
/* 258 */         eaz035 = new Long(0L);
/*     */       } 
/* 260 */       ac82.setEaz070(eaz070);
/* 261 */       ac82.setEaz035(eaz035);
/* 262 */       ac82.setEac046(Double.valueOf(eac046));
/* 263 */       double eic013 = 0.0D;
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
/* 284 */       if (ac82.getEae003().equals("10") || ac82.getEae003().equals("11") || ac82.getEae003().equals("13") || ac82.getEae003().equals("16")) {
/* 285 */         sess.flush();
/* 286 */         eic013 = Double.parseDouble(HBUtil.getValueFromTab("nvl(sum(aae019),0)", "ac83", "eaz047=" + eaz047 + " and aaa036 in ('101020','111012','111402','131020','161020')"));
/*     */       } 
/* 288 */       ac82.setEic013(new Double(eic013));
/* 289 */       sess.save(ac82);
/*     */ 
/*     */       
/* 292 */       if (ac82.getAae145().equals("21") && !ac82.getEae003().equals("50")) {
/*     */ 
/*     */         
/* 295 */         Long aac001 = ac82.getAac001();
/* 296 */         if (ae02.getAaa121().equals("L20001")) {
/* 297 */           List<Ac80> Ac80List = sess.createQuery("from Ac80 a where a.aaz002=:aaz002 and a.eac049='17' and a.eje002='1'").setLong("aaz002", ae02.getAaz002().longValue()).list();
/* 298 */           if (!Ac80List.isEmpty() && ((Ac80)Ac80List.get(0)).getAaz253() != null) {
/* 299 */             aac001 = ((Ac80)Ac80List.get(0)).getAaz253();
/*     */           }
/*     */         } 
/*     */ 
/*     */ 
/*     */         
/* 305 */         FinancePayDTO fp = new FinancePayDTO();
/* 306 */         Ae10 ae10 = (Ae10)sess.load(Ae10.class, ac82.getAaz001());
/* 307 */         Ab01 ab01 = (Ab01)sess.load(Ab01.class, ac82.getAaz001());
/*     */ 
/*     */ 
/*     */         
/* 311 */         Ac01 ac01 = (Ac01)sess.load(Ac01.class, aac001);
/*     */ 
/*     */         
/* 314 */         if (ae02.getAaa121().equalsIgnoreCase("I10012")) {
/* 315 */           String eae003 = this.onceBenefitDTO.getEae003();
/* 316 */           if (eae003.equals("10") || eae003.equals("91")) {
/* 317 */             fp.setAaa121("I10009");
/* 318 */           } else if (eae003.equals("11") || eae003.equals("92")) {
/* 319 */             fp.setAaa121("I10014");
/* 320 */           } else if (eae003.equals("30") || eae003.equals("93")) {
/* 321 */             fp.setAaa121("L10002");
/* 322 */           } else if (eae003.equals("40")) {
/* 323 */             fp.setAaa121("M10010");
/* 324 */           } else if (eae003.equals("50")) {
/* 325 */             fp.setAaa121("J10002");
/*     */           } 
/*     */         } else {
/* 328 */           fp.setAaa121(ae02.getAaa121());
/*     */         } 
/* 330 */         fp.setAaz002(this.onceBenefitDTO.getAaz002());
/* 331 */         fp.setAae002(ac82.getAae002());
/* 332 */         fp.setAae145(ac82.getAae145());
/* 333 */         fp.setEad031(ac82.getEac046());
/* 334 */         fp.setAaz001(ac82.getAaz001());
/*     */         
/* 336 */         fp.setAac001(aac001);
/* 337 */         fp.setAae008(ac82.getEaz049());
/* 338 */         if ((ac82.getEaz049() == null || ac82.getEaz049().equals("")) && ac82.getAae008() != null && !ac82.getAae008().equals("")) {
/* 339 */           fp.setAae008(ac82.getAae008());
/*     */         }
/*     */         
/* 342 */         fp.setAae009(ac82.getAae009());
/* 343 */         fp.setAae010(ac82.getAae010());
/* 344 */         fp.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 345 */         FinanacePayAssistantDTO fpa = new FinanacePayAssistantDTO();
/* 346 */         fpa.setAaz159(ac82.getAaz159());
/* 347 */         fpa.setAab001(ab01.getAab001());
/* 348 */         fpa.setAab004(ae10.getAab004());
/* 349 */         fpa.setEac001(ac01.getEac001());
/* 350 */         fpa.setAac003(ac01.getAac003());
/* 351 */         fpa.setEae021(this.onceBenefitDTO.getEae021());
/* 352 */         fpa.setAae133(this.onceBenefitDTO.getAae133());
/* 353 */         fpa.setAae136(this.onceBenefitDTO.getAae136());
/* 354 */         fpa.setAab019(ab01.getAab019());
/* 355 */         fpa.setAab020(ab01.getAab020());
/* 356 */         fpa.setEae055(this.onceBenefitDTO.getEae055());
/* 357 */         fpa.setEae056(this.onceBenefitDTO.getEae056());
/*     */ 
/*     */ 
/*     */         
/* 361 */         Iterator<Object[]> it = sess.createQuery("select c.aaa157,sum(b.aae019) from Ac82 a,Ac83 b,Aa17 c where a.eaz047=b.eaz047 and b.aaa036=c.aaa036 and a.aaz308=:aaz308 group by c.aaa157")
/* 362 */           .setLong("aaz308", ac82.getAaz308().longValue()).list().iterator();
/* 363 */         ArrayList<FinancePayItemDTO> fundList = new ArrayList<FinancePayItemDTO>();
/* 364 */         while (it.hasNext()) {
/* 365 */           Object[] obj = it.next();
/* 366 */           FinancePayItemDTO item = new FinancePayItemDTO();
/* 367 */           item.setAaa157((String)obj[0]);
/* 368 */           item.setEad018((Double)obj[1]);
/* 369 */           fundList.add(item);
/*     */         } 
/*     */ 
/*     */         
/* 373 */         StringBuffer sb = new StringBuffer();
/* 374 */         JSONObject jsonin = JSONObject.fromObject(fp);
/* 375 */         sb.append(jsonin.toString());
/* 376 */         sb.append(";");
/* 377 */         JSONArray jsonarr = JSONArray.fromObject(fundList);
/* 378 */         sb.append(jsonarr.toString());
/* 379 */         sb.append(";");
/* 380 */         jsonin = JSONObject.fromObject(fpa);
/* 381 */         sb.append(jsonin.toString());
/*     */         
/* 383 */         String jsonout = (new FinanceInterface()).financeinterface(sb.toString());
/* 384 */         JSONObject jsonobj = JSONObject.fromObject(jsonout);
/* 385 */         if (jsonobj.getInt("ri_ret") != 0) {
/* 386 */           throw new AppException("璋冪敤璐㈠姟鎺ュ彛澶辫触锛? + jsonobj.getString("rv_msg"));
/*     */         }
/* 388 */         Long ead001 = Long.valueOf(jsonobj.getLong("ead001"));
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 393 */         if (this.onceBenefitDTO.getEaz049() != null && !this.onceBenefitDTO.getEaz049().equals("") && 
/* 394 */           this.onceBenefitDTO.getAae009() != null && !this.onceBenefitDTO.getAae009().equals("") && 
/* 395 */           this.onceBenefitDTO.getAae010() != null && !this.onceBenefitDTO.getAae010().equals(""))
/*     */         {
/* 397 */           if (!aaa121.equals("I10009") && !aaa121.equals("I10014") && !aaa121.equals("M10010") && 
/* 398 */             !aaa121.equals("L10002") && !aaa121.equals("L10003") && !aaa121.equals("L10004")) aaa121.equals("L10009");
/*     */         
/*     */         }
/*     */ 
/*     */ 
/*     */         
/* 404 */         Acd8 acd8 = new Acd8();
/* 405 */         BeanUtil.propertyCopy(ac82, acd8);
/* 406 */         acd8.setEad001(ead001);
/* 407 */         acd8.setEaz035(eaz035);
/* 408 */         acd8.setEac063(acd8.getEac046());
/* 409 */         sess.save(acd8);
/* 410 */         sess.flush();
/*     */ 
/*     */         
/* 413 */         String sql = "insert into abc1(aae002,ead001,eaz035,eae003,aae008,aae145,aaz001,eac046,eac063,eac090) ";
/* 414 */         sql = String.valueOf(sql) + "select aae002,ead001,eaz035,eae003,aae008,aae145,aaz001,eac046,eac063,eac090 ";
/* 415 */         sql = String.valueOf(sql) + "from (select a.aae002,a.ead001,a.eaz035,a.eae003,'9999' aae008,a.aae145,a.aaz001,sum(a.eac046) eac046,sum(a.eac063) eac063,count(distinct a.aac001) eac090 ";
/* 416 */         sql = String.valueOf(sql) + "from acd8 a where a.eaz070=" + eaz070;
/* 417 */         sql = String.valueOf(sql) + " group by a.aae002,a.ead001,a.eaz035,a.eae003,a.aae145,a.aaz001)";
/* 418 */         HBUtil.executeUpdate(sql);
/*     */ 
/*     */         
/* 421 */         sql = "insert into abc2(aae002,ead001,eaz035,eae003,aae008,aae145,aaz001,aab019,aaa157,eac046) ";
/* 422 */         sql = String.valueOf(sql) + "select  aae002,ead001,eaz035,eae003,aae008,aae145,aaz001,aab019,aaa157,eac046 ";
/* 423 */         sql = String.valueOf(sql) + "from (select a.aae002,a.ead001,a.eaz035,a.eae003,'9999' aae008,a.aae145,a.aaz001,d.aab019,e.aaa157,sum(c.aae019) eac046 ";
/* 424 */         sql = String.valueOf(sql) + "from acd8 a,ac82 b,ac83 c,ab01 d,aa17 e ";
/* 425 */         sql = String.valueOf(sql) + "where a.eaz070=" + eaz070 + " and a.eaz070=b.eaz070 and b.eaz047=c.eaz047 and a.aaz001=d.aaz001 and c.aaa036=e.aaa036 ";
/* 426 */         sql = String.valueOf(sql) + "group by a.aae002,a.ead001,a.eaz035,a.eae003,a.aae145,a.aaz001,d.aab019,e.aaa157)";
/* 427 */         HBUtil.executeUpdate(sql);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public OnceBenefitDTO getOnceBenefitDTO() {
/* 436 */     return this.onceBenefitDTO;
/*     */   }
/*     */   
/*     */   public void setOnceBenefitDTO(OnceBenefitDTO onceBenefitDTO) {
/* 440 */     this.onceBenefitDTO = onceBenefitDTO;
/*     */   }
/*     */   
/*     */   public List<OnceBenefitItemDTO> getItems() {
/* 444 */     return this.items;
/*     */   }
/*     */   
/*     */   public void setItems(List<OnceBenefitItemDTO> items) {
/* 448 */     this.items = items;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\injury\bs\BenefitConfirmBuFaBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
