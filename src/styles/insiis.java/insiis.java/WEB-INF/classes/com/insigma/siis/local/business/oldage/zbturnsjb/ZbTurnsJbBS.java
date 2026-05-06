/*     */ package WEB.com.insigma.siis.local.business.oldage.zbturnsjb;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.oplog.OpLogManager;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FinanacePayAssistantDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FinancePayDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.finance.bs.FinanceInterface;
/*     */ import com.insigma.siis.local.business.finance.entity.Adf2;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac43;
/*     */ import com.insigma.siis.local.business.oldage.bs.ItemDTO;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ac70;
/*     */ import com.insigma.siis.local.business.zerobalance.FinanceTradeInterface;
/*     */ import com.insigma.siis.local.business.zerobalance.FinanceTradeInterfaceDTO;
/*     */ import com.insigma.siis.local.business.zerobalance.RequestMessage;
/*     */ import com.insigma.siis.local.business.zerobalance.ResponseMessage;
/*     */ import com.insigma.siis.local.module.oldagemgmt.zbturnsjb.ZbTurnsJbDTO;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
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
/*     */ public class ZbTurnsJbBS
/*     */   extends BSSupport
/*     */ {
/*     */   public ZbTurnsJbDTO getAc70Bass(Long aac001) throws AppException {
/*  48 */     HBSession sess = HBUtil.getHBSession();
/*  49 */     List<Ac70> list_ac70 = sess.createQuery(
/*  50 */         "from Ac70 a where a.aac001=:aac001").setLong("aac001", aac001.longValue())
/*  51 */       .list();
/*  52 */     if (list_ac70.size() == 1) {
/*  53 */       ZbTurnsJbDTO dto = new ZbTurnsJbDTO();
/*  54 */       CopyIgnoreProperty.copy(list_ac70.get(0), dto);
/*  55 */       return dto;
/*     */     } 
/*  57 */     if (list_ac70.size() > 1) {
/*  58 */       throw new AppException("璇ヤ汉鍛樺凡鍋氳亴淇濋噸鏂拌浆灞呬繚涓氬姟锛?);
/*     */     }
/*  60 */     throw new AppException("璇ヤ汉鍛樻湭鍋氳繃灞呬繚杞亴淇濅笟鍔★紒");
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public ZbTurnsJbDTO save(ZbTurnsJbDTO dto) throws AppException {
/*  66 */     HBSession sess = HBUtil.getHBSession();
/*  67 */     Long aaz002 = null;
/*     */     try {
/*  69 */       aaz002 = BusinessLogBS.initializeBusLog("T20013", "1");
/*  70 */     } catch (Exception e) {
/*  71 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/*  73 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/*     */     
/*  75 */     eventDto.setAaz002(aaz002);
/*  76 */     eventDto.setAaz309("AC70");
/*  77 */     Long aaz308 = null;
/*     */     try {
/*  79 */       aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/*  80 */     } catch (Exception e) {
/*  81 */       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */     } 
/*  83 */     dto.setAaz002(aaz002);
/*  84 */     dto.setAaz308(aaz308);
/*     */     
/*  86 */     Ac70 ac70 = new Ac70();
/*  87 */     List<Ac70> list_ac70 = sess.createQuery(
/*  88 */         "from Ac70 a where a.aac001=:aac001").setLong("aac001", 
/*  89 */         dto.getAac001().longValue()).list();
/*  90 */     if (list_ac70.size() > 0) {
/*  91 */       CopyIgnoreProperty.copy(list_ac70.get(0), ac70);
/*     */     }
/*     */ 
/*     */     
/*  95 */     CopyIgnoreProperty.copy(dto, ac70);
/*  96 */     sess.save(ac70);
/*     */ 
/*     */     
/*  99 */     ac43Update(dto.getAac001());
/*     */     
/* 101 */     ac20Update(dto.getAac001());
/*     */     
/* 103 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void ac43Update(Long aac001) {
/* 109 */     HBSession sess = HBUtil.getHBSession();
/* 110 */     List<Ac43> list_ac43 = sess.createQuery("from Ac43 a where a.aac001=:aac001 and a.aaz001=17207 and a.aae140='10' and aae017='0' and a.aaa121='T20009'")
/* 111 */       .setLong("aac001", aac001.longValue()).list();
/* 112 */     if (list_ac43.size() > 0)
/*     */     {
/* 114 */       for (int i = 0; i < list_ac43.size(); i++) {
/*     */         
/* 116 */         ((Ac43)list_ac43.get(i)).setAae017("1");
/* 117 */         sess.save(list_ac43.get(i));
/*     */       } 
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void ac20Update(Long aac001) {
/* 125 */     HBSession sess = HBUtil.getHBSession();
/* 126 */     List<Ac20> list_1 = sess.createQuery("from Ac20 a where a.aac001=:aac001 and a.aae140='10'").setLong("aac001", aac001.longValue()).list();
/* 127 */     if (list_1.size() > 0)
/*     */     {
/* 129 */       for (int i = 0; i < list_1.size(); i++) {
/*     */         
/* 131 */         ((Ac20)list_1.get(i)).setAac031("3");
/* 132 */         sess.save(list_1.get(i));
/*     */       } 
/*     */     }
/* 135 */     List<Ac02> list_11 = sess.createQuery("from Ac02 a where a.aac001=:aac001 and a.aae140='10'").setLong("aac001", aac001.longValue()).list();
/* 136 */     if (list_11.size() > 0)
/*     */     {
/* 138 */       for (int i = 0; i < list_11.size(); i++) {
/*     */         
/* 140 */         ((Ac02)list_11.get(i)).setAac008("4");
/* 141 */         sess.save(list_11.get(i));
/*     */       } 
/*     */     }
/* 144 */     List<Ac20> list_2 = sess.createQuery("from Ac20 a where a.aac001=:aac001 and a.aae140 in('12','17')").setLong("aac001", aac001.longValue()).list();
/* 145 */     if (list_2.size() > 0)
/*     */     {
/* 147 */       for (int i = 0; i < list_2.size(); i++) {
/*     */         
/* 149 */         ((Ac20)list_2.get(i)).setAac031("1");
/* 150 */         sess.save(list_2.get(i));
/*     */       } 
/*     */     }
/* 153 */     List<Ac02> list_22 = sess.createQuery("from Ac02 a where a.aac001=:aac001 and a.aae140 in('12','17')").setLong("aac001", aac001.longValue()).list();
/* 154 */     if (list_22.size() > 0)
/*     */     {
/* 156 */       for (int i = 0; i < list_22.size(); i++) {
/*     */         
/* 158 */         ((Ac02)list_22.get(i)).setAac008("1");
/* 159 */         sess.save(list_22.get(i));
/*     */       } 
/*     */     }
/*     */   }
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 165 */     HBSession session = HBUtil.getHBSession();
/*     */ 
/*     */ 
/*     */     
/* 169 */     List<ItemDTO> listi = new ArrayList<ItemDTO>();
/* 170 */     Query query1 = session
/* 171 */       .createQuery("from Ac70 i where i.aaz002=:aaz002");
/* 172 */     query1.setLong("aaz002", aaz002.longValue());
/* 173 */     List<Ac70> ac70List = query1.list();
/* 174 */     Long aac001 = ((Ac70)ac70List.get(0)).getAac001();
/* 175 */     SQLQuery query = session
/* 176 */       .createSQLQuery("Select e.aaa121,a.aaz002,a.aac177, a.aac183,a.aac001,b.eac001,b.aac003,g.aaz001,c.aab001,f.aab004, c.aab019,c.aab020,g.aae140,a.aac178,a.eac046,g.aac013,round(a.aac178*(a.eic007/a.eac046),2),round(a.aac178*(a.eac048/a.eac046),2), round(a.aac178*(a.aac182/a.eac046),2),round(a.aac183*(a.eic007/a.eac046),2),a.eae021,a.aae133,a.aae136,a.aae008,a.aae010,a.eaz049,a.aae009 From ac70 a,ac01 b,ab01 c,aa50 d, ae02 e,ae10 f,ac20 g Where a.aac001 = b.aac001 and a.aac001=g.aac001 and g.aae140='10' And g.aaz001 = c.aaz001  And c.aaz001 = f.aaz001 And a.aaz308 = d.aaz308 And  d.aaz002 = e.aaz002 And a.aaz002 = :aaz002");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 183 */     query.setLong("aaz002", aaz002.longValue());
/* 184 */     Iterator<Object[]> ite = query.list().iterator();
/* 185 */     if (!ite.hasNext()) {
/* 186 */       throw new AppException("鏈壘鍒板眳淇濊浆鑱屼繚浜嬩欢");
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 195 */     if (ite.hasNext()) {
/*     */ 
/*     */       
/* 198 */       Object[] obj = ite.next();
/* 199 */       Long aae002 = Long.valueOf(obj[2].toString());
/* 200 */       String eac001 = obj[5].toString();
/* 201 */       String aac003 = obj[6].toString();
/* 202 */       Long aaz001_s = Long.valueOf(obj[7].toString());
/* 203 */       String aab001 = obj[8].toString();
/* 204 */       String aab004 = obj[9].toString();
/* 205 */       String aab019 = obj[10].toString();
/* 206 */       String aab020 = obj[11].toString();
/* 207 */       Double aac178 = Double.valueOf(Double.valueOf(obj[16].toString()).doubleValue() + 
/* 208 */           Double.valueOf(obj[17].toString()).doubleValue() + 
/* 209 */           Double.valueOf(obj[18].toString()).doubleValue());
/* 210 */       String aac013 = obj[15].toString();
/* 211 */       Double eic007 = Double.valueOf(obj[16].toString());
/* 212 */       Double eac048 = Double.valueOf(obj[17].toString());
/* 213 */       Double aac182 = Double.valueOf(obj[18].toString());
/* 214 */       Double aac183_1 = Double.valueOf(obj[19].toString());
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
/* 226 */       FinancePayDTO ft = new FinancePayDTO();
/* 227 */       List<ItemDTO> fundList = new ArrayList<ItemDTO>();
/* 228 */       FinanacePayAssistantDTO fpa = new FinanacePayAssistantDTO();
/*     */       
/* 230 */       if (obj[23] != null) {
/* 231 */         String aae008 = obj[23].toString();
/* 232 */         ft.setAae008(aae008);
/*     */       } 
/* 234 */       if (obj[24] != null) {
/* 235 */         String aae010 = obj[24].toString();
/* 236 */         ft.setAae010(aae010);
/*     */       } 
/*     */       
/* 239 */       if (obj[26] != null) {
/* 240 */         String aae009 = obj[26].toString();
/* 241 */         ft.setAae009(aae009);
/*     */       } 
/* 243 */       if (obj[20] != null) {
/* 244 */         String eae021 = obj[20].toString();
/* 245 */         fpa.setEae021(eae021);
/*     */       } 
/* 247 */       if (obj[21] != null) {
/* 248 */         String aae133 = obj[21].toString();
/* 249 */         fpa.setAae133(aae133);
/*     */       } 
/* 251 */       if (obj[22] != null) {
/* 252 */         String aae136 = obj[22].toString();
/* 253 */         fpa.setAae136(aae136);
/*     */       } 
/*     */       
/* 256 */       ItemDTO dto = new ItemDTO();
/* 257 */       if (aac013 != null && aac013.equals("2")) {
/* 258 */         dto.setAaa157("120571");
/*     */       } else {
/* 260 */         dto.setAaa157("120570");
/*     */       } 
/* 262 */       dto.setEad018(aac183_1);
/* 263 */       listi.add(dto);
/*     */ 
/*     */       
/* 266 */       ft.setAaa121("T20009");
/* 267 */       ft.setAaz002(aaz002);
/* 268 */       ft.setAae002(aae002);
/* 269 */       if (ft.getEad031() != null) {
/* 270 */         ft.setEad031(
/* 271 */             Double.valueOf(Arith.add(aac183_1.doubleValue(), ft.getEad031().doubleValue())));
/*     */       } else {
/* 273 */         ft.setEad031(Double.valueOf(aac183_1.doubleValue()));
/*     */       } 
/* 275 */       ft.setAac001(aac001);
/* 276 */       ft.setAaz001(aaz001_s);
/*     */       
/* 278 */       fpa.setAab004(aab004);
/* 279 */       fpa.setAab001(aab001);
/* 280 */       fpa.setEac001(eac001);
/* 281 */       fpa.setAac003(aac003);
/* 282 */       fpa.setAab019(aab019);
/* 283 */       fpa.setAab020(aab020);
/*     */       
/* 285 */       List<ItemDTO> list = listi;
/* 286 */       if (list != null && !list.isEmpty()) {
/* 287 */         fundList.addAll(list);
/*     */       }
/* 289 */       ft.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 290 */       StringBuffer sb = new StringBuffer();
/* 291 */       JSONObject jsonin = JSONObject.fromObject(ft);
/* 292 */       sb.append(jsonin.toString());
/* 293 */       sb.append(";");
/* 294 */       JSONArray jsonarr = JSONArray.fromObject(fundList);
/* 295 */       sb.append(jsonarr.toString());
/* 296 */       sb.append(";");
/* 297 */       jsonin = JSONObject.fromObject(fpa);
/* 298 */       sb.append(jsonin.toString());
/*     */       
/* 300 */       String jsonout = (new FinanceInterface()).financeinterface(
/* 301 */           sb.toString());
/* 302 */       JSONObject jsonobj_1 = JSONObject.fromObject(jsonout);
/* 303 */       if (jsonobj_1.getInt("ri_ret") != 0) {
/* 304 */         throw new AppException("璋冪敤璐㈠姟鎺ュ彛澶辫触锛? + 
/* 305 */             jsonobj_1.getString("rv_msg"));
/*     */       }
/*     */ 
/*     */       
/* 309 */       ft = new FinancePayDTO();
/* 310 */       fundList = new ArrayList<ItemDTO>();
/* 311 */       fpa = new FinanacePayAssistantDTO();
/*     */       
/* 313 */       if (obj[23] != null) {
/* 314 */         String aae008 = obj[23].toString();
/* 315 */         ft.setAae008(aae008);
/*     */       } 
/* 317 */       if (obj[24] != null) {
/* 318 */         String aae010 = obj[24].toString();
/* 319 */         ft.setAae010(aae010);
/*     */       } 
/*     */       
/* 322 */       if (obj[26] != null) {
/* 323 */         String aae009 = obj[26].toString();
/* 324 */         ft.setAae009(aae009);
/*     */       } 
/* 326 */       if (obj[20] != null) {
/* 327 */         String eae021 = obj[20].toString();
/* 328 */         fpa.setEae021(eae021);
/*     */       } 
/* 330 */       if (obj[21] != null) {
/* 331 */         String aae133 = obj[21].toString();
/* 332 */         fpa.setAae133(aae133);
/*     */       } 
/* 334 */       if (obj[22] != null) {
/* 335 */         String aae136 = obj[22].toString();
/* 336 */         fpa.setAae136(aae136);
/*     */       } 
/*     */       
/* 339 */       List<ItemDTO> list1 = new ArrayList<ItemDTO>();
/* 340 */       List<ItemDTO> list2 = new ArrayList<ItemDTO>();
/* 341 */       List<ItemDTO> list3 = new ArrayList<ItemDTO>();
/*     */       
/* 343 */       if (eic007.doubleValue() != 0.0D && eic007 != null) {
/* 344 */         ItemDTO dto1 = new ItemDTO();
/* 345 */         if (aac013 != null && aac013.equals("2")) {
/* 346 */           dto1.setAaa157("120564");
/*     */         } else {
/* 348 */           dto1.setAaa157("12056E");
/*     */         } 
/* 350 */         dto1.setEad018(eic007);
/* 351 */         list1.add(dto1);
/*     */       } 
/* 353 */       if (eac048.doubleValue() != 0.0D && eac048 != null) {
/* 354 */         ItemDTO dto2 = new ItemDTO();
/* 355 */         if (aac013 != null && aac013.equals("2")) {
/* 356 */           dto2.setAaa157("120565");
/*     */         } else {
/* 358 */           dto2.setAaa157("12056H");
/*     */         } 
/* 360 */         dto2.setEad018(eac048);
/* 361 */         list2.add(dto2);
/*     */       } 
/* 363 */       if (aac182.doubleValue() != 0.0D && aac182 != null) {
/* 364 */         ItemDTO dto3 = new ItemDTO();
/* 365 */         if (aac013 != null && aac013.equals("2")) {
/* 366 */           dto3.setAaa157("120555");
/*     */         } else {
/* 368 */           dto3.setAaa157("12055E");
/*     */         } 
/* 370 */         dto3.setEad018(aac182);
/* 371 */         list3.add(dto3);
/*     */       } 
/*     */       
/* 374 */       ft.setAaa121("T20012");
/* 375 */       ft.setAaz002(aaz002);
/* 376 */       ft.setAae002(aae002);
/* 377 */       if (ft.getEad031() != null) {
/* 378 */         ft.setEad031(
/* 379 */             Double.valueOf(Arith.add(aac178.doubleValue(), ft.getEad031().doubleValue())));
/*     */       } else {
/* 381 */         ft.setEad031(Double.valueOf(aac178.doubleValue()));
/*     */       } 
/* 383 */       ft.setAac001(aac001);
/* 384 */       ft.setAaz001(aaz001_s);
/*     */       
/* 386 */       fpa.setAab004(aab004);
/* 387 */       fpa.setAab001(aab001);
/* 388 */       fpa.setEac001(eac001);
/* 389 */       fpa.setAac003(aac003);
/* 390 */       fpa.setAab019(aab019);
/* 391 */       fpa.setAab020(aab020);
/*     */       
/* 393 */       if (list1 != null && !list1.isEmpty())
/* 394 */         fundList.addAll(list1); 
/* 395 */       if (list2 != null && !list2.isEmpty())
/* 396 */         fundList.addAll(list2); 
/* 397 */       if (list3 != null && !list3.isEmpty())
/* 398 */         fundList.addAll(list3); 
/* 399 */       ft.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 400 */       sb = new StringBuffer();
/* 401 */       jsonin = JSONObject.fromObject(ft);
/* 402 */       sb.append(jsonin.toString());
/* 403 */       sb.append(";");
/* 404 */       jsonarr = JSONArray.fromObject(fundList);
/* 405 */       sb.append(jsonarr.toString());
/* 406 */       sb.append(";");
/* 407 */       jsonin = JSONObject.fromObject(fpa);
/* 408 */       sb.append(jsonin.toString());
/*     */       
/* 410 */       jsonout = (new FinanceInterface()).financeinterface(sb.toString());
/* 411 */       JSONObject jsonobj_2 = JSONObject.fromObject(jsonout);
/* 412 */       if (jsonobj_2.getInt("ri_ret") != 0) {
/* 413 */         throw new AppException("璋冪敤璐㈠姟鎺ュ彛澶辫触锛? + 
/* 414 */             jsonobj_2.getString("rv_msg"));
/*     */       }
/*     */ 
/*     */ 
/*     */       
/* 419 */       ft = new FinancePayDTO();
/* 420 */       fundList = new ArrayList<ItemDTO>();
/* 421 */       fpa = new FinanacePayAssistantDTO();
/*     */       
/* 423 */       if (obj[23] != null) {
/* 424 */         String aae008 = obj[23].toString();
/* 425 */         ft.setAae008(aae008);
/*     */       } 
/* 427 */       if (obj[24] != null) {
/* 428 */         String aae010 = obj[24].toString();
/* 429 */         ft.setAae010(aae010);
/*     */       } 
/*     */       
/* 432 */       if (obj[26] != null) {
/* 433 */         String aae009 = obj[26].toString();
/* 434 */         ft.setAae009(aae009);
/*     */       } 
/* 436 */       if (obj[20] != null) {
/* 437 */         String eae021 = obj[20].toString();
/* 438 */         fpa.setEae021(eae021);
/*     */       } 
/* 440 */       if (obj[21] != null) {
/* 441 */         String aae133 = obj[21].toString();
/* 442 */         fpa.setAae133(aae133);
/*     */       } 
/* 444 */       if (obj[22] != null) {
/* 445 */         String aae136 = obj[22].toString();
/* 446 */         fpa.setAae136(aae136);
/*     */       } 
/*     */       
/* 449 */       List<ItemDTO> list4 = new ArrayList<ItemDTO>();
/* 450 */       ItemDTO dto4 = new ItemDTO();
/* 451 */       dto4.setAaa157("100006");
/* 452 */       dto4.setEad018(aac178);
/* 453 */       list4.add(dto4);
/*     */ 
/*     */       
/* 456 */       ft.setAaa121("I20016");
/* 457 */       ft.setAaz002(aaz002);
/* 458 */       ft.setAae002(aae002);
/* 459 */       ft.setAab033("0");
/* 460 */       ft.setAae020("0");
/* 461 */       ft.setAae140("10");
/* 462 */       ft.setAae022(aac178);
/* 463 */       ft.setAae024("0");
/* 464 */       ft.setAae026("0");
/* 465 */       ft.setAae028("0");
/* 466 */       ft.setEzd001("00");
/* 467 */       ft.setEab024("0");
/* 468 */       ft.setAab084("0");
/* 469 */       ft.setAae145("21");
/* 470 */       ft.setAae008("");
/* 471 */       ft.setAae009("");
/* 472 */       ft.setAae010("");
/* 473 */       if (ft.getEad031() != null) {
/* 474 */         ft.setEad031(
/* 475 */             Double.valueOf(Arith.add(aac178.doubleValue(), ft.getEad031().doubleValue())));
/*     */       } else {
/* 477 */         ft.setEad031(Double.valueOf(aac178.doubleValue()));
/*     */       } 
/* 479 */       ft.setAac001(aac001);
/* 480 */       ft.setAaz001(aaz001_s);
/*     */       
/* 482 */       fpa.setAab004(aab004);
/* 483 */       fpa.setAab001(aab001);
/* 484 */       fpa.setEac001(eac001);
/* 485 */       fpa.setAac003(aac003);
/* 486 */       fpa.setAab019(aab019);
/* 487 */       fpa.setAab020(aab020);
/*     */       
/* 489 */       if (list4 != null && !list4.isEmpty())
/* 490 */         fundList.addAll(list4); 
/* 491 */       ft.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 492 */       sb = new StringBuffer();
/* 493 */       jsonin = JSONObject.fromObject(ft);
/* 494 */       sb.append(jsonin.toString());
/* 495 */       sb.append(";");
/* 496 */       jsonarr = JSONArray.fromObject(fundList);
/* 497 */       sb.append(jsonarr.toString());
/* 498 */       sb.append(";");
/* 499 */       jsonin = JSONObject.fromObject(fpa);
/* 500 */       sb.append(jsonin.toString());
/*     */       
/* 502 */       jsonout = (new FinanceInterface()).financeinterface(sb.toString());
/* 503 */       JSONObject jsonobj_3 = JSONObject.fromObject(jsonout);
/* 504 */       if (jsonobj_3.getInt("ri_ret") != 0) {
/* 505 */         throw new AppException("璋冪敤璐㈠姟鎺ュ彛澶辫触锛? + 
/* 506 */             jsonobj_3.getString("rv_msg"));
/*     */       }
/* 508 */       session.flush();
/*     */ 
/*     */       
/* 511 */       List<FinanceTradeInterfaceDTO> list_ftf = new ArrayList<FinanceTradeInterfaceDTO>();
/* 512 */       FinanceTradeInterfaceDTO ftf = new FinanceTradeInterfaceDTO();
/* 513 */       ftf.setEad001(Long.valueOf(jsonobj_1.getLong("ead001")));
/* 514 */       ftf.setFlag("1");
/* 515 */       list_ftf.add(ftf);
/* 516 */       FinanceTradeInterface ftif = new FinanceTradeInterface();
/* 517 */       Long back = ftif.FinanceCZ615Trade(aac001, Long.valueOf(0L), list_ftf, "");
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 522 */       Long opseno = new Long(OpLogManager.getOpseno());
/* 523 */       Adf2 adf2 = (Adf2)session.createQuery("from Adf2 a where a.opseno=:opseno").setLong("opseno", opseno.longValue()).uniqueResult();
/* 524 */       String CZ615CTRL = HBUtil.getValueFromTab("aaa005", "aa01", "aaa001='CZ615CTRL'");
/* 525 */       if (CZ615CTRL.equals("1") && adf2.getEzd003().doubleValue() != 0.0D) {
/* 526 */         String xml = (new RequestMessage()).CZ615(adf2.getEzd001());
/* 527 */         ResponseMessage rms = new ResponseMessage();
/* 528 */         rms.setXml(xml);
/* 529 */         String ezd404 = rms.fromXmlByPayr();
/* 530 */         if (ezd404 == null || ezd404 == "") {
/* 531 */           throw new AppException("鏁版嵁浼犺緭閿欒!");
/*     */         }
/* 533 */         adf2.setEzd404(ezd404);
/* 534 */         session.update(adf2);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\oldage\zbturnsjb\ZbTurnsJbBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
