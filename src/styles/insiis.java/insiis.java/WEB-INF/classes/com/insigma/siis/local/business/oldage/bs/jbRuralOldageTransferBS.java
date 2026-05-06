/*     */ package WEB.com.insigma.siis.local.business.oldage.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.CollectRuleDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FinanacePayAssistantDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FinancePayDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.YearPolicyParaBS;
/*     */ import com.insigma.siis.local.business.common.entity.Aa05;
/*     */ import com.insigma.siis.local.business.finance.bs.FinanceInterface;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.Ac43DTO;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Aa06;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac43;
/*     */ import com.insigma.siis.local.business.oldage.bs.ItemDTO;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ac69;
/*     */ import com.insigma.siis.local.module.oldagemgmt.jbruraloldagetransfer.Grid1DataDTO;
/*     */ import com.insigma.siis.local.module.oldagemgmt.jbruraloldagetransfer.jbRuralOldageTransferTDO;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ public class jbRuralOldageTransferBS
/*     */   extends BSSupport
/*     */ {
/*     */   private Long aaz002;
/*     */   
/*     */   public jbRuralOldageTransferBS(Long aaz002) {
/*  50 */     this.aaz002 = aaz002;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public jbRuralOldageTransferBS() {}
/*     */ 
/*     */   
/*     */   public void save(jbRuralOldageTransferTDO JBCalcDTO) throws NumberFormatException, AppException {
/*  59 */     List<Ac43> ac43lst = getAc43info(JBCalcDTO.getAac001());
/*  60 */     SysCal syscal = new SysCal();
/*  61 */     HBSession sess = HBUtil.getHBSession();
/*  62 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/*  63 */     eventDto.setAaz002(JBCalcDTO.getAaz002());
/*  64 */     Long aac001 = JBCalcDTO.getAac001();
/*  65 */     double aic080 = 0.0D;
/*  66 */     int year_s = 0;
/*  67 */     List<Ac20> Ac20List = sess.createQuery("from Ac20 where aae140='12' and aac001=" + JBCalcDTO.getAac001()).list();
/*  68 */     Long aaz157 = ((Ac20)Ac20List.get(0)).getAaz157();
/*  69 */     Long aaz159 = ((Ac20)Ac20List.get(0)).getAaz159();
/*  70 */     List<Ac20> liac20 = sess.createQuery(" from Ac20 where aae140='14' and aac001=" + JBCalcDTO.getAac001()).list();
/*  71 */     for (int i = 0; i < liac20.size(); i++) {
/*  72 */       ((Ac20)liac20.get(i)).setAac031("3");
/*  73 */       sess.update(liac20.get(i));
/*     */     } 
/*  75 */     List<Ac02> liac02 = sess.createQuery(" from Ac02 where aae140='14' and aac001=" + JBCalcDTO.getAac001()).list();
/*  76 */     for (int k = 0; k < liac02.size(); k++) {
/*  77 */       ((Ac02)liac02.get(k)).setAac008("4");
/*  78 */       sess.update(liac20.get(k));
/*     */     } 
/*  80 */     for (int j = 0; j < JBCalcDTO.getGrid1List().size(); j++) {
/*  81 */       Ac69 ac69 = new Ac69();
/*  82 */       ac69.setAaz157(aaz157);
/*  83 */       ac69.setAaz159(aaz159);
/*  84 */       ac69.setAaz002(JBCalcDTO.getAaz002());
/*  85 */       Long aaz308 = null;
/*  86 */       eventDto.setAaz309("AC69");
/*     */       try {
/*  88 */         aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/*  89 */       } catch (Exception e) {
/*  90 */         throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */       } 
/*  92 */       ac69.setAaz308(aaz308);
/*  93 */       ac69.setAac001(aac001);
/*  94 */       ac69.setAac177(((Grid1DataDTO)JBCalcDTO.getGrid1List().get(j)).getEac061());
/*  95 */       ac69.setAac178(((Grid1DataDTO)JBCalcDTO.getGrid1List().get(j)).getMoney_s());
/*  96 */       ac69.setAac179(((Grid1DataDTO)JBCalcDTO.getGrid1List().get(j)).getYear_s());
/*  97 */       ac69.setAac180(((Grid1DataDTO)JBCalcDTO.getGrid1List().get(j)).getYear_m());
/*  98 */       ac69.setEac046(((Grid1DataDTO)JBCalcDTO.getGrid1List().get(j)).getEac046());
/*  99 */       ac69.setEac062(((Grid1DataDTO)JBCalcDTO.getGrid1List().get(j)).getEac062());
/* 100 */       sess.save(ac69);
/*     */       
/* 102 */       Double eac046 = ((Grid1DataDTO)JBCalcDTO.getGrid1List().get(j)).getEac046();
/* 103 */       aic080 += eac046.doubleValue();
/*     */     } 
/*     */ 
/*     */     
/* 107 */     int aa = (int)aic080 % 920;
/* 108 */     if (aa != 48) {
/*     */       
/* 110 */       year_s = ((int)aic080 / 920 + 1) * 12;
/*     */     } else {
/* 112 */       year_s = (int)aic080 / 920 * 12;
/*     */     } 
/*     */ 
/*     */     
/* 116 */     Ac43 ac43 = new Ac43();
/* 117 */     Ac43DTO dto = new Ac43DTO();
/* 118 */     CopyEventBeanExtends.copy(Ac20List.get(0), dto);
/* 119 */     dto.setAaz223(Long.valueOf(HBUtil.getSequence("SQ_AAZ223")));
/* 120 */     dto.setEaz058(Long.valueOf(0L));
/* 121 */     dto.setEaz035(Long.valueOf(0L));
/* 122 */     if (((Ac20)Ac20List.get(0)).getAaa027() != "0" || ((Ac20)Ac20List.get(0)).getAaa027() != null)
/* 123 */     { dto.setAaa027(((Ac20)Ac20List.get(0)).getAaa027()); }
/* 124 */     else { dto.setAaa027("330400"); }
/*     */     
/* 126 */     dto.setAae002(syscal.getOpym());
/* 127 */     dto.setAae003(Long.valueOf(201012L));
/* 128 */     dto.setAaa115("1");
/* 129 */     dto.setAab033("1");
/* 130 */     dto.setAac001(((Ac20)Ac20List.get(0)).getAac001());
/* 131 */     dto.setAaz001(Long.valueOf(43018L));
/* 132 */     dto.setAae140("12");
/* 133 */     dto.setEac002("0");
/*     */     
/* 135 */     if (year_s > 180) {
/*     */       
/* 137 */       dto.setEac003(Long.valueOf("180"));
/*     */     } else {
/* 139 */       dto.setEac003(Long.valueOf(year_s));
/*     */     } 
/* 141 */     dto.setAic020(Double.valueOf(920.0D));
/* 142 */     dto.setAae020(Double.valueOf(0.0D));
/* 143 */     dto.setAae021(Double.valueOf(0.0D));
/* 144 */     dto.setAae022(Double.valueOf(0.0D));
/* 145 */     dto.setAae023(Double.valueOf(aic080));
/* 146 */     dto.setAae024(Double.valueOf(0.0D));
/* 147 */     dto.setAae025(Double.valueOf(0.0D));
/* 148 */     dto.setAae026(Double.valueOf(0.0D));
/* 149 */     dto.setAae027(Double.valueOf(0.0D));
/* 150 */     dto.setAae028(Double.valueOf(0.0D));
/* 151 */     dto.setAae029(Double.valueOf(0.0D));
/* 152 */     dto.setAae058(Double.valueOf(aic080));
/* 153 */     dto.setEac066("70");
/* 154 */     dto.setAaz157(((Ac20)Ac20List.get(0)).getAaz157());
/* 155 */     dto.setAaz159(((Ac20)Ac20List.get(0)).getAaz159());
/* 156 */     dto.setAaz289(Long.valueOf(1201L));
/* 157 */     dto.setAae017("0");
/* 158 */     dto.setEzd001("00");
/* 159 */     dto.setAaz308(Long.valueOf(0L));
/* 160 */     dto.setAae078("1");
/* 161 */     dto.setAae079(DateUtil.compactStringToDate(JBCalcDTO.getAae079().toString()));
/*     */     
/* 163 */     if (dto.getAaa121() == null || dto.getAaa121().equals("")) {
/* 164 */       dto.setAaa121("T20010");
/*     */     }
/*     */ 
/*     */     
/* 168 */     CopyEventBeanExtends.copy(dto, ac43);
/* 169 */     sess.save(ac43);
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
/*     */   private int SubStrToNum(String eac046_1) {
/* 185 */     return 0;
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
/*     */   public CollectRuleDTO getAic020ByPayBaseControl(Long aaz289, Long aae035) throws AppException {
/* 203 */     HBSession sess = HBUtil.getHBSession();
/* 204 */     Query query = sess.createQuery("from Aa05 a where a.aaz289=:aaz289 and a.aae100='1'");
/* 205 */     if (aaz289 == null || aaz289.toString().equalsIgnoreCase("")) {
/* 206 */       throw new AppException("寰佹敹璐圭巼涓嶈兘涓虹┖");
/*     */     }
/*     */     
/* 209 */     query.setLong("aaz289", aaz289.longValue());
/*     */     
/* 211 */     List<Aa05> aa05Lst = query.list();
/* 212 */     Aa05 aa05 = null;
/* 213 */     if (aa05Lst.size() > 0) {
/* 214 */       aa05 = aa05Lst.get(0);
/*     */     }
/* 216 */     if (aa05 == null) {
/* 217 */       return null;
/*     */     }
/*     */     
/* 220 */     if (aa05.getAaz136() == null || aa05.getAaz136().longValue() == 0L) {
/* 221 */       return null;
/*     */     }
/* 223 */     Aa06 aa06 = (Aa06)sess.load(Aa06.class, aa05.getAaz136());
/* 224 */     if (aa06.getEaa015() == null || aa06.getEaa016() == null) {
/* 225 */       throw new AppException("鍙栦笂涓嬮檺鍊煎弬鑰冪被鍨嬪け璐?);
/*     */     }
/* 227 */     if (!"13".equalsIgnoreCase(aa05.getAae140()))
/* 228 */       aae035 = (new SysCal()).getOpym(); 
/* 229 */     YearPolicyParaBS bs = new YearPolicyParaBS();
/*     */ 
/*     */     
/* 232 */     Double aic020_upper = Double.valueOf(bs.getYearPolicyPara(aa06.getEaa015().toString(), 
/* 233 */           aae035));
/* 234 */     Double aic020_lower = Double.valueOf(bs.getYearPolicyPara(aa06.getEaa016().toString(), 
/* 235 */           aae035));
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
/* 247 */     CollectRuleDTO dto = new CollectRuleDTO();
/* 248 */     dto.setAae180_upper(aic020_upper);
/* 249 */     dto.setAae180_lower(aic020_lower);
/* 250 */     dto.setAaa041(aa05.getAaa041());
/* 251 */     return dto;
/*     */   }
/*     */ 
/*     */   
/*     */   public void saveAc43(Long year, double year_m, List<Ac20> ac20lst) throws NumberFormatException, AppException {
/* 256 */     HBSession sess = HBUtil.getHBSession();
/* 257 */     Ac43 ac43 = new Ac43();
/* 258 */     Ac43DTO dto = new Ac43DTO();
/* 259 */     CopyEventBeanExtends.copy(ac20lst.get(0), dto);
/* 260 */     dto.setAaz223(Long.valueOf(HBUtil.getSequence("SQ_AAZ223")));
/* 261 */     dto.setEaz058(Long.valueOf(0L));
/* 262 */     dto.setEaz035(Long.valueOf(0L));
/* 263 */     if (((Ac20)ac20lst.get(0)).getAaa027() != "0" || ((Ac20)ac20lst.get(0)).getAaa027() != null)
/* 264 */     { dto.setAaa027(((Ac20)ac20lst.get(0)).getAaa027()); }
/* 265 */     else { dto.setAaa027("330400"); }
/*     */     
/* 267 */     dto.setAae002(year);
/* 268 */     dto.setAae003(year);
/* 269 */     dto.setAaa115("1");
/* 270 */     dto.setAab033("1");
/* 271 */     dto.setAac001(((Ac20)ac20lst.get(0)).getAac001());
/* 272 */     dto.setAaz001(Long.valueOf(43018L));
/* 273 */     dto.setAae140("12");
/* 274 */     dto.setEac002("0");
/* 275 */     dto.setEac003(Long.valueOf(12L));
/* 276 */     dto.setAic020(Double.valueOf(0.0D));
/* 277 */     dto.setAae020(Double.valueOf(0.0D));
/* 278 */     dto.setAae021(Double.valueOf(0.0D));
/* 279 */     dto.setAae022(Double.valueOf(year_m));
/* 280 */     dto.setAae023(Double.valueOf(year_m));
/* 281 */     dto.setAae024(Double.valueOf(0.0D));
/* 282 */     dto.setAae025(Double.valueOf(0.0D));
/* 283 */     dto.setAae026(Double.valueOf(0.0D));
/* 284 */     dto.setAae027(Double.valueOf(0.0D));
/* 285 */     dto.setAae028(Double.valueOf(0.0D));
/* 286 */     dto.setAae029(Double.valueOf(0.0D));
/* 287 */     dto.setAae058(Double.valueOf(year_m));
/* 288 */     dto.setEac066("70");
/* 289 */     dto.setAaz157(((Ac20)ac20lst.get(0)).getAaz157());
/* 290 */     dto.setAaz159(((Ac20)ac20lst.get(0)).getAaz159());
/* 291 */     dto.setAaz289(Long.valueOf(1201L));
/* 292 */     dto.setAae017("0");
/* 293 */     dto.setEzd001("00");
/* 294 */     dto.setAaz308(Long.valueOf(0L));
/* 295 */     dto.setAae078("1");
/*     */     
/* 297 */     dto.setAae079(DateUtil.compactStringToDate(DateUtil.sysDateToNum().toString()));
/*     */     
/* 299 */     CopyEventBeanExtends.copy(dto, ac43);
/*     */     
/* 301 */     sess.save(ac43);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static List<Ac43> getAc43info(Long aac001) {
/* 308 */     HBSession sess = HBUtil.getHBSession();
/* 309 */     Query query = sess.createQuery("from Ac43 i where i.aac001=:aac001 and  i.aae140='12' order by i.aae003 desc ");
/*     */     
/* 311 */     query.setLong("aac001", aac001.longValue());
/* 312 */     List<Ac43> ac43List = query.list();
/* 313 */     return ac43List;
/*     */   }
/*     */   
/*     */   public static List<Ac20> getAc20info(Long aac001) {
/* 317 */     HBSession sess = HBUtil.getHBSession();
/* 318 */     Query query = sess.createQuery("from Ac20 i where i.aac001=:aac001 and  i.aae140='12'  ");
/*     */     
/* 320 */     query.setLong("aac001", aac001.longValue());
/* 321 */     List<Ac20> ac20List = query.list();
/* 322 */     return ac20List;
/*     */   }
/*     */   public static List<Ac02> getAc02info(Long aac001) {
/* 325 */     HBSession sess = HBUtil.getHBSession();
/* 326 */     Query query = sess.createQuery("from Ac02 i where i.aac001=:aac001 and  i.aae140='12' and i.aac008='1' ");
/*     */     
/* 328 */     query.setLong("aac001", aac001.longValue());
/* 329 */     List<Ac02> ac02List = query.list();
/* 330 */     return ac02List;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {
/* 337 */     HBSession session = HBUtil.getHBSession();
/* 338 */     List<ItemDTO> listi = new ArrayList<ItemDTO>();
/*     */     
/* 340 */     Query query1 = session.createQuery("from Ac69 i where i.aaz002=:aaz002");
/* 341 */     query1.setLong("aaz002", this.aaz002.longValue());
/* 342 */     List<Ac69> ac69List = query1.list();
/* 343 */     Long aac001 = ((Ac69)ac69List.get(0)).getAac001();
/*     */ 
/*     */     
/* 346 */     SQLQuery query = session.createSQLQuery("  Select e.aaa121,a.aaz002,a.aac177,a.aac180,a.aac001,b.eac001,b.aac003,g.aaz001,c.aab001,f.aab004,c.aab019,c.aab020,g.aae140,sum(a.aac178) aac178,sum(a.eac046) eac046,g.aac013 From ac69 a, ac01 b, ab01 c, aa50 d, ae02 e, ae10 f, ac20 g Where a.aac001 = b.aac001 and a.aac001 = g.aac001 and g.aae140 = '12' And g.aaz001 = c.aaz001 And c.aaz001 = f.aaz001 And a.aaz308 = d.aaz308 And d.aaz002 = e.aaz002 And a.aaz002 = :aaz002  group by e.aaa121,a.aaz002,a.aac177,a.aac180,a.aac001,b.eac001,b.aac003,g.aaz001,c.aab001,f.aab004,c.aab019,c.aab020,g.aae140,g.aac013");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 352 */     query.setLong("aaz002", this.aaz002.longValue());
/* 353 */     Iterator<Object[]> ite = query.list().iterator();
/* 354 */     System.out.print(query);
/* 355 */     if (!ite.hasNext()) {
/* 356 */       throw new AppException("鏈壘鍒板啘淇濊浆灞呬繚浜嬩欢");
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
/* 367 */     if (ite.hasNext()) {
/*     */       
/* 369 */       Object[] obj = ite.next();
/* 370 */       String aaa121 = obj[0].toString();
/* 371 */       Long aaz002 = Long.valueOf(obj[1].toString());
/* 372 */       Long aae002 = Long.valueOf(obj[2].toString());
/* 373 */       Double aac180 = Double.valueOf(obj[3].toString());
/* 374 */       String eac001 = obj[5].toString();
/* 375 */       String aac003 = obj[6].toString();
/* 376 */       Long aaz001_s = Long.valueOf(obj[7].toString());
/* 377 */       String aab001 = obj[8].toString();
/* 378 */       String aab004 = obj[9].toString();
/* 379 */       String aab019 = obj[10].toString();
/* 380 */       String aab020 = obj[11].toString();
/* 381 */       String aae140 = obj[12].toString();
/* 382 */       Double aac178 = Double.valueOf(obj[13].toString());
/* 383 */       Double eac046 = Double.valueOf(obj[14].toString());
/* 384 */       String aac013 = obj[15].toString();
/*     */ 
/*     */       
/* 387 */       FinancePayDTO ft = new FinancePayDTO();
/* 388 */       List<ItemDTO> fundList = new ArrayList<ItemDTO>();
/* 389 */       FinanacePayAssistantDTO fpa = new FinanacePayAssistantDTO();
/* 390 */       List<ItemDTO> list_2 = new ArrayList<ItemDTO>();
/* 391 */       ItemDTO dto1 = new ItemDTO();
/* 392 */       dto1.setAaa157("140999");
/* 393 */       dto1.setEad018(eac046);
/* 394 */       list_2.add(dto1);
/*     */       
/* 396 */       ft.setAaa121("T20017");
/* 397 */       ft.setAaz002(this.aaz002);
/* 398 */       ft.setAae002(aae002);
/* 399 */       ft.setAab033("0");
/* 400 */       ft.setAae140(aae140);
/* 401 */       ft.setAae020("0");
/* 402 */       ft.setAae022(eac046);
/* 403 */       ft.setAae024("0");
/* 404 */       ft.setAae026("0");
/* 405 */       ft.setAae028("0");
/* 406 */       ft.setEzd001("00");
/* 407 */       ft.setEab024("0");
/* 408 */       ft.setAab084("0");
/* 409 */       ft.setAae145("21");
/* 410 */       ft.setAae008("");
/* 411 */       ft.setAae009("");
/* 412 */       ft.setAae010("");
/* 413 */       if (ft.getEad031() != null)
/* 414 */       { ft.setEad031(Double.valueOf(Arith.add(eac046.doubleValue(), ft.getEad031().doubleValue()))); }
/* 415 */       else { ft.setEad031(Double.valueOf(eac046.doubleValue())); }
/*     */       
/* 417 */       ft.setAac001(aac001);
/* 418 */       ft.setAaz001(aaz001_s);
/*     */       
/* 420 */       fpa.setAab004(aab004);
/* 421 */       fpa.setAab001(aab001);
/* 422 */       fpa.setEac001(eac001);
/* 423 */       fpa.setAac003(aac003);
/* 424 */       fpa.setAab019(aab019);
/* 425 */       fpa.setAab020(aab020);
/*     */       
/* 427 */       List<ItemDTO> list1 = list_2;
/* 428 */       if (list1 != null && !list1.isEmpty()) {
/* 429 */         fundList.addAll(list1);
/*     */       }
/* 431 */       ft.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 432 */       StringBuffer qs1 = new StringBuffer();
/* 433 */       JSONObject jsonin1 = JSONObject.fromObject(ft);
/* 434 */       qs1.append(jsonin1.toString());
/* 435 */       qs1.append(";");
/* 436 */       JSONArray jsonarr1 = JSONArray.fromObject(fundList);
/* 437 */       qs1.append(jsonarr1.toString());
/* 438 */       qs1.append(";");
/* 439 */       jsonin1 = JSONObject.fromObject(fpa);
/* 440 */       qs1.append(jsonin1.toString());
/*     */       
/* 442 */       String jsonout1 = (new FinanceInterface()).financeinterface(qs1.toString());
/* 443 */       JSONObject jsonobj1 = JSONObject.fromObject(jsonout1);
/* 444 */       if (jsonobj1.getInt("ri_ret") != 0) {
/* 445 */         throw new AppException("璋冪敤璐㈠姟鎺ュ彛澶辫触锛? + jsonobj1.getString("rv_msg"));
/*     */       }
/*     */ 
/*     */ 
/*     */       
/* 450 */       ft = new FinancePayDTO();
/* 451 */       fundList = new ArrayList<ItemDTO>();
/* 452 */       fpa = new FinanacePayAssistantDTO();
/*     */       
/* 454 */       dto1 = new ItemDTO();
/* 455 */       if (aac013 != null && aac013.equals("2")) {
/* 456 */         dto1.setAaa157("120535");
/*     */       } else {
/*     */         
/* 459 */         dto1.setAaa157("12053F");
/*     */       } 
/*     */       
/* 462 */       dto1.setEad018(Double.valueOf(eac046.doubleValue()));
/*     */       
/* 464 */       listi.add(dto1);
/*     */ 
/*     */       
/* 467 */       ft.setAaa121("T20010");
/* 468 */       ft.setAaz002(this.aaz002);
/* 469 */       ft.setAae002(aae002);
/*     */       
/* 471 */       ft.setAab033("0");
/* 472 */       ft.setAae140("12");
/* 473 */       ft.setAae020("0");
/* 474 */       ft.setAae022(eac046);
/* 475 */       ft.setAae024("0");
/* 476 */       ft.setAae026("0");
/* 477 */       ft.setAae028("0");
/* 478 */       ft.setEzd001("00");
/* 479 */       ft.setEab024("0");
/* 480 */       ft.setAab084("0");
/* 481 */       ft.setAae145("");
/* 482 */       ft.setAae008("");
/* 483 */       ft.setAae009("");
/* 484 */       ft.setAae010("");
/* 485 */       if (ft.getEad031() != null)
/* 486 */       { ft.setEad031(Double.valueOf(Arith.add(eac046.doubleValue(), ft.getEad031().doubleValue()))); }
/* 487 */       else { ft.setEad031(Double.valueOf(eac046.doubleValue())); }
/*     */       
/* 489 */       ft.setAac001(aac001);
/* 490 */       ft.setAaz001(aaz001_s);
/*     */       
/* 492 */       fpa.setAab004(aab004);
/* 493 */       fpa.setAab001(aab001);
/* 494 */       fpa.setEac001(eac001);
/* 495 */       fpa.setAac003(aac003);
/* 496 */       fpa.setAab019(aab019);
/* 497 */       fpa.setAab020(aab020);
/*     */       
/* 499 */       List<ItemDTO> list = listi;
/* 500 */       if (list != null && !list.isEmpty()) {
/* 501 */         fundList.addAll(list);
/*     */       }
/* 503 */       ft.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 504 */       StringBuffer qs = new StringBuffer();
/* 505 */       JSONObject jsonin = JSONObject.fromObject(ft);
/* 506 */       qs.append(jsonin.toString());
/* 507 */       qs.append(";");
/* 508 */       JSONArray jsonarr = JSONArray.fromObject(fundList);
/* 509 */       qs.append(jsonarr.toString());
/* 510 */       qs.append(";");
/* 511 */       jsonin = JSONObject.fromObject(fpa);
/* 512 */       qs.append(jsonin.toString());
/*     */       
/* 514 */       String jsonout = (new FinanceInterface()).financeinterface(qs.toString());
/* 515 */       JSONObject jsonobj = JSONObject.fromObject(jsonout);
/* 516 */       if (jsonobj.getInt("ri_ret") != 0)
/* 517 */         throw new AppException("璋冪敤璐㈠姟鎺ュ彛澶辫触锛? + jsonobj.getString("rv_msg")); 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\oldage\bs\jbRuralOldageTransferBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
