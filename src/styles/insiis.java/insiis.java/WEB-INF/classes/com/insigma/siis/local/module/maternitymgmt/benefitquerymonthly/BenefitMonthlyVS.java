/*     */ package WEB.com.insigma.siis.local.module.maternitymgmt.benefitquerymonthly;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sysmanager.comm.entity.Sysuser;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.bs.AllocateMonthlyDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.entity.Kf12;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.entity.Kf20;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.entity.Kb01;
/*     */ import com.insigma.siis.local.module.maternitymgmt.benefitquerymonthly.BenefitMonthlyDTO;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.SQLException;
/*     */ import java.util.ArrayList;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class BenefitMonthlyVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<?> query0(String hql) throws AppException {
/*  48 */     StringBuffer sql = new StringBuffer();
/*  49 */     sql.append(hql);
/*  50 */     HBSession sess = HBUtil.getHBSession();
/*  51 */     SQLQuery sQLQuery = sess.createSQLQuery(sql.toString());
/*  52 */     List<?> list = sQLQuery.list();
/*     */     
/*  54 */     return list;
/*     */   }
/*     */ 
/*     */   
/*     */   public List<?> save0(String msg) throws AppException, SQLException {
/*  59 */     List<?> list = new ArrayList();
/*  60 */     if (msg != null && msg != "") {
/*  61 */       String eke111_bg = msg.substring(0, 8);
/*  62 */       String eke111_ed = msg.substring(8, 16);
/*  63 */       String aae002 = msg.substring(16, 22);
/*  64 */       String aaz107 = msg.substring(22);
/*     */ 
/*     */       
/*  67 */       String aaa121 = "M10012";
/*  68 */       Long aaz002 = BusinessLogBS.initializeBusLog(aaa121, "2");
/*  69 */       Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "KF20");
/*     */       
/*  71 */       Long aaz272 = Long.valueOf(0L);
/*     */       
/*  73 */       HBSession session = HBUtil.getHBSession();
/*  74 */       CallableStatement proc = session.connection().prepareCall("{ call sim_medicaresy.p_HipyacctZH(?,?,?,?,?,?,?,?,?,?,?,?) }");
/*  75 */       proc.setLong(1, aaz002.longValue());
/*  76 */       proc.setLong(2, aaz308.longValue());
/*  77 */       proc.setLong(3, Long.valueOf(eke111_bg).longValue());
/*  78 */       proc.setLong(4, Long.valueOf(eke111_ed).longValue());
/*  79 */       proc.setLong(5, Long.valueOf(aaz107).longValue());
/*  80 */       proc.setString(6, "40");
/*  81 */       proc.setString(7, "0");
/*  82 */       proc.setString(8, SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  83 */       proc.setLong(9, Long.valueOf(aae002).longValue());
/*  84 */       proc.registerOutParameter(10, 12);
/*  85 */       proc.registerOutParameter(11, 4);
/*  86 */       proc.registerOutParameter(12, 12);
/*  87 */       proc.execute();
/*  88 */       if (proc.getInt(11) < 0) {
/*  89 */         throw new AppException(proc.getString(12));
/*     */       }
/*  91 */       aaz272 = Long.valueOf(proc.getLong(10));
/*  92 */       if (proc != null) {
/*  93 */         proc.close();
/*     */       }
/*  95 */       String sql = "update kf20 set aae002='" + aae002 + "',eae020='40' where aaz272=" + aaz272;
/*  96 */       HBUtil.executeUpdate(sql.toString());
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 181 */     return list;
/*     */   }
/*     */   public void save1(String msg) throws AppException, SQLException {
/* 184 */     String[] strs = msg.split(";");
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
/*     */   public List<?> query(BenefitMonthlyDTO amdto) throws AppException {
/* 222 */     List<BenefitMonthlyDTO> return_List = new ArrayList<BenefitMonthlyDTO>();
/* 223 */     if (amdto.getEke108().equals("100")) {
/* 224 */       amdto.setEke108("20");
/* 225 */       queryAll(amdto, return_List);
/* 226 */       amdto.setEke108("25");
/* 227 */       queryAll(amdto, return_List);
/* 228 */       amdto.setEke108("27");
/* 229 */       queryAll(amdto, return_List);
/*     */     } else {
/* 231 */       queryAll(amdto, return_List);
/*     */     } 
/* 233 */     return return_List;
/*     */   }
/*     */ 
/*     */   
/*     */   public void queryAll(BenefitMonthlyDTO amdto, List<BenefitMonthlyDTO> listAll) throws AppException {
/* 238 */     HBSession sess = HBUtil.getHBSession();
/* 239 */     StringBuffer sql = new StringBuffer();
/* 240 */     String akb022 = null;
/* 241 */     if (amdto.getAkb022().equals("1") && amdto.getParam1().equals("20")) {
/* 242 */       akb022 = " in ('1','4') ";
/*     */     } else {
/* 244 */       akb022 = " = '" + amdto.getAkb022() + "' ";
/*     */     } 
/*     */     
/* 247 */     if (amdto.getAka018().equals("0")) {
/* 248 */       sql.append("select b.akb020,b.aaz107,b.aae044,b.aae008,b.aae009,b.aae010 from  Kb01 b where b.akb022 " + akb022 + 
/* 249 */           " and b.aaz107 in (select distinct a.aaz107 from Kc25 a where a.aaz107 = b.aaz107 and a.ekz025='1' " + 
/* 250 */           " and a.aka030='2' and a.eke111 is not null and (a.Aaz272 Is Null Or Not exists(Select 1 From Kf20 cc Where cc.aaz272=a.aaz272 And cc.Eaz002 <> '2'And cc.Aae016 <> '2')) ");
/* 251 */       if (amdto.getEke108().equals("20")) {
/* 252 */         sql.append(" and a.eae020 in ('20','24','29') ");
/*     */       }
/* 254 */       else if (amdto.getEke108().equals("27")) {
/* 255 */         sql.append(" and a.eae020 in ('27') ");
/*     */       }
/* 257 */       else if (amdto.getEke108().equals("25")) {
/* 258 */         sql.append(" and a.eae020 in ('25') ");
/*     */       } 
/* 260 */       if (amdto.getAkb022().equals("1") && amdto.getParam1().equals("20")) {
/* 261 */         sql.append(" and (b.akb022 = '4' and b.aaz107 in (31010020014,31010020007,31010020002) or b.akb022 = '1') ");
/*     */       }
/* 263 */       if (amdto.getAkb022().equals("4") && amdto.getParam1().equals("44")) {
/* 264 */         sql.append(" and a.aaz107 not in (31010020014,31010020007,31010020002) ");
/*     */       }
/* 266 */       if (amdto.getEke111_bg() != null && !amdto.getEke111_bg().equals("")) {
/* 267 */         sql.append(" and a.eke111 >=" + DateUtil.strDateToNum(amdto.getEke111_bg()));
/*     */       }
/* 269 */       if (amdto.getEke111_ed() != null && !amdto.getEke111_ed().equals("")) {
/* 270 */         sql.append(" and a.eke111 <=" + DateUtil.strDateToNum(amdto.getEke111_ed()));
/*     */       }
/* 272 */       sql.append(") and b.aaz107 not in (select k.aaz107 from Kf20 k where eaz002<>'2' and aae016<>'2' and k.eke108='" + amdto.getEke108() + "'");
/* 273 */       sql.append(" and k.aka028 ='0' ");
/* 274 */       if (amdto.getAke056_bg() != null && !amdto.getAke056_bg().equals("")) {
/* 275 */         sql.append(" and k.ake056 >=" + DateUtil.strDateToNum(amdto.getAke056_bg()));
/*     */       }
/* 277 */       if (amdto.getAke056_ed() != null && !amdto.getAke056_ed().equals("")) {
/* 278 */         sql.append(" and k.ake056 <=" + DateUtil.strDateToNum(amdto.getAke056_ed()));
/*     */       }
/* 280 */       sql.append(")");
/* 281 */       if (amdto.getAaz107() != null && !amdto.getAaz107().equals("")) {
/* 282 */         sql.append(" and b.aaz107 = " + amdto.getAaz107());
/*     */       }
/* 284 */       if (amdto.getEkf004() != null && !amdto.getEkf004().equals("")) {
/* 285 */         sql.append(" and b.ekf004= " + amdto.getEkf004() + " ");
/*     */       }
/* 287 */       sql.append(" order by b.aae013 ");
/*     */       
/* 289 */       SQLQuery sQLQuery = sess.createSQLQuery(sql.toString());
/* 290 */       List<?> queryList = sQLQuery.list();
/* 291 */       if (queryList.size() > 0) {
/* 292 */         for (int i = 0; i < queryList.size(); i++) {
/* 293 */           BenefitMonthlyDTO allmondto = new BenefitMonthlyDTO();
/* 294 */           CopyIgnoreProperty.copy(queryList.get(0), allmondto);
/* 295 */           allmondto.setAae044((String)((Object[])queryList.get(i))[2]);
/* 296 */           allmondto.setAkb020((String)((Object[])queryList.get(i))[0]);
/*     */           
/* 298 */           Object[] obj = (Object[])queryList.get(i);
/* 299 */           allmondto.setAaz107(Long.valueOf(obj[1].toString().trim()));
/*     */           
/* 301 */           allmondto.setAae008((String)((Object[])queryList.get(i))[3]);
/* 302 */           allmondto.setAae009((String)((Object[])queryList.get(i))[4]);
/* 303 */           allmondto.setAae010((String)((Object[])queryList.get(i))[5]);
/*     */           
/* 305 */           if (amdto.getEke108().equals("20")) {
/* 306 */             allmondto.setEae020("20");
/* 307 */           } else if (amdto.getEke108().equals("25")) {
/* 308 */             allmondto.setEae020("25");
/* 309 */           } else if (amdto.getEke108().equals("27")) {
/* 310 */             allmondto.setEae020("27");
/*     */           } 
/*     */           
/* 313 */           listAll.add(allmondto);
/*     */         } 
/*     */       }
/*     */     } 
/*     */     
/* 318 */     StringBuffer sql2 = new StringBuffer();
/*     */     
/* 320 */     if ("1".equals(amdto.getAka018())) {
/* 321 */       sql2.append(" from Kf20 a,Kb01 b,Sysuser s where a.aaz107=b.aaz107 and s.username=a.aae011 and a.eke108='" + amdto.getEke108() + "' and b.akb022 " + akb022);
/* 322 */       if (amdto.getAkb022().equals("1") && amdto.getParam1().equals("20")) {
/* 323 */         sql.append(" and (b.akb022 = '4' and b.aaz107 in (31010020014,31010020007,31010020002) or b.akb022 = '1') ");
/*     */       }
/* 325 */       if (amdto.getAkb022().equals("4") && amdto.getParam1().equals("44")) {
/* 326 */         sql2.append(" and a.aaz107 not in (31010020014,31010020007,31010020002) ");
/*     */       }
/* 328 */       if (amdto.getAaz107() != null && !amdto.getAaz107().equals("")) {
/* 329 */         sql2.append(" and b.aaz107 = " + amdto.getAaz107());
/*     */       }
/* 331 */       if (amdto.getAka018() != null && !amdto.getAka018().equals("")) {
/* 332 */         sql2.append(" and a.aka018 = " + amdto.getAka018());
/*     */       }
/* 334 */       sql.append(" and a.aka028 ='0' ");
/* 335 */       if (amdto.getAke056_bg() != null && !amdto.getAke056_bg().equals("")) {
/* 336 */         sql2.append(" and a.ake056 >=" + DateUtil.strDateToNum(amdto.getAke056_bg()));
/*     */       }
/* 338 */       if (amdto.getAke056_ed() != null && !amdto.getAke056_ed().equals("")) {
/* 339 */         sql2.append(" and a.ake056<=" + DateUtil.strDateToNum(amdto.getAke056_ed()));
/*     */       }
/* 341 */       if (amdto.getEkf004() != null && !amdto.getEkf004().equals("")) {
/* 342 */         sql2.append(" and b.ekf004= " + amdto.getEkf004() + " ");
/*     */       }
/* 344 */       sql2.append(" order by b.aae013 ");
/*     */       
/* 346 */       Query query1 = sess.createQuery(sql2.toString());
/* 347 */       List list = query1.list();
/* 348 */       for (int i = 0; i < list.size(); i++) {
/* 349 */         BenefitMonthlyDTO allmondto = new BenefitMonthlyDTO();
/* 350 */         Kb01 k = (Kb01)((Object[])list.get(i))[1];
/* 351 */         CopyIgnoreProperty.copy(((Object[])list.get(i))[0], allmondto);
/* 352 */         allmondto.setAae044(k.getAae044());
/* 353 */         allmondto.setAkb020(k.getAkb020());
/* 354 */         Sysuser s = (Sysuser)((Object[])list.get(i))[2];
/* 355 */         allmondto.setAae011(s.getOperatorname());
/*     */ 
/*     */         
/* 358 */         allmondto.setAae008(k.getAae008());
/* 359 */         allmondto.setAae009(k.getAae009());
/* 360 */         allmondto.setAae010(k.getAae010());
/*     */         
/* 362 */         if (amdto.getEke108().equals("20")) {
/* 363 */           allmondto.setEae020("20");
/* 364 */         } else if (amdto.getEke108().equals("25")) {
/* 365 */           allmondto.setEae020("25");
/* 366 */         } else if (amdto.getEke108().equals("27")) {
/* 367 */           allmondto.setEae020("27");
/*     */         } 
/*     */         
/* 370 */         listAll.add(allmondto);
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
/*     */   public void savePlan(BenefitMonthlyDTO amdto) throws AppException {
/* 382 */     String aaa121 = "M10012";
/* 383 */     Long aaz002 = BusinessLogBS.initializeBusLog(aaa121, "2");
/* 384 */     amdto.setAaz002(aaz002);
/* 385 */     JSONArray jList = JSONArray.fromObject(amdto.getGrid1Data());
/*     */     
/* 387 */     for (int i = 0; i < jList.size(); i++) {
/* 388 */       JSONObject jObj = jList.getJSONObject(i);
/* 389 */       boolean checked = jObj.getBoolean("check");
/* 390 */       if (checked) {
/*     */         try {
/* 392 */           amdto.setAaz308(BusinessLogBS.initializeBusEvent(aaz002, "KF20"));
/* 393 */         } catch (Exception e) {
/* 394 */           throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*     */         } 
/* 396 */         amdto.setAaz107(Long.valueOf(jObj.getLong("aaz107")));
/* 397 */         deletePlan(amdto);
/* 398 */         amdto.setAae044(jObj.getString("aae044"));
/* 399 */         amdto.setFlag("0");
/* 400 */         savePlan(amdto);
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
/*     */   public void save(BenefitMonthlyDTO amdto) throws AppException, SQLException {
/* 414 */     if (amdto.getAka028() == null || amdto.getAka028().equals("")) {
/* 415 */       amdto.setAka028("0");
/*     */     }
/* 417 */     String aaa121 = "M10012";
/* 418 */     Long aaz002 = BusinessLogBS.initializeBusLog(aaa121, "2");
/*     */ 
/*     */     
/* 421 */     JSONArray jList = JSONArray.fromObject(amdto.getGrid1Data());
/* 422 */     for (int i = 0; i < jList.size(); i++) {
/* 423 */       Long aaz272 = Long.valueOf(0L);
/* 424 */       JSONObject jObj = jList.getJSONObject(i);
/* 425 */       boolean checked = jObj.getBoolean("check");
/* 426 */       if (checked) {
/*     */         Long aaz308; try {
/* 428 */           aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "KF20");
/* 429 */         } catch (Exception e) {
/* 430 */           throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*     */         } 
/* 432 */         amdto.setAaz107(Long.valueOf(jObj.getLong("aaz107")));
/* 433 */         amdto.setAae044(jObj.getString("aae044"));
/* 434 */         amdto.setAaz002(aaz002);
/* 435 */         amdto.setAaz308(aaz308);
/*     */         
/* 437 */         amdto.setEke108(jObj.getString("eae020"));
/*     */         
/* 439 */         if ("1".equals(amdto.getType())) {
/* 440 */           amdto.setFlag("0");
/* 441 */           aaz272 = Long.valueOf(1L);
/*     */         }
/* 443 */         else if ("2".equals(amdto.getType())) {
/*     */           
/* 445 */           aaz272 = save2(amdto);
/*     */           
/* 447 */           amdto.setFlag("1");
/* 448 */           amdto.setAae013("鎵嬪伐鐢熸垚鏈堢粨绠楀悗琛ュ綍璁″垝");
/* 449 */           amdto.setAaz272(aaz272);
/*     */         } 
/* 451 */         if (aaz272.longValue() > 0L) {
/* 452 */           deletePlan(amdto);
/* 453 */           savePlan2(amdto);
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
/* 466 */     HBSession session = HBUtil.getHBSession();
/* 467 */     Long aaz272 = Long.valueOf(0L);
/*     */     
/* 469 */     CallableStatement proc = null;
/* 470 */     if (amdto.getAkb022().equals("4") && amdto.getParam1().equals("44")) {
/* 471 */       proc = session.connection().prepareCall("{ call SIM_MEDBIGCARE.p_HipyacctCP(?,?,?,?,?,?,?,?,?,?,?,?) }");
/*     */     } else {
/* 473 */       proc = session.connection().prepareCall("{ call SIM_MEDBIGCARE.p_HipyacctZH(?,?,?,?,?,?,?,?,?,?,?,?) }");
/*     */     } 
/*     */     
/* 476 */     proc.setLong(1, amdto.getAaz002().longValue());
/* 477 */     proc.setLong(2, amdto.getAaz308().longValue());
/* 478 */     proc.setLong(3, Long.valueOf(amdto.getAae030()).longValue());
/* 479 */     proc.setLong(4, Long.valueOf(amdto.getAae031()).longValue());
/* 480 */     proc.setLong(5, amdto.getAaz107().longValue());
/* 481 */     proc.setString(6, amdto.getEke108());
/* 482 */     proc.setString(7, amdto.getAka028());
/* 483 */     proc.setString(8, SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 484 */     proc.setLong(9, amdto.getAae002().longValue());
/* 485 */     proc.registerOutParameter(10, 12);
/* 486 */     proc.registerOutParameter(11, 4);
/* 487 */     proc.registerOutParameter(12, 12);
/* 488 */     proc.execute();
/* 489 */     if (proc.getInt(11) < 0) {
/* 490 */       throw new AppException(proc.getString(12));
/*     */     }
/* 492 */     aaz272 = Long.valueOf(proc.getLong(10));
/* 493 */     if (proc != null) {
/* 494 */       proc.close();
/*     */     }
/* 496 */     String sql = "update kf20 set aae002='" + amdto.getAae002() + "' where aaz272=" + aaz272;
/* 497 */     HBUtil.executeUpdate(sql.toString());
/* 498 */     return aaz272;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void deletePlan(BenefitMonthlyDTO amdto) throws AppException {
/* 506 */     HBSession sess = HBUtil.getHBSession();
/* 507 */     if ("".equals(amdto.getAae209()) || amdto.getAae209() == null) {
/* 508 */       amdto.setAae209(Long.valueOf(amdto.getAae031().substring(0, 6)));
/*     */     }
/* 510 */     String sql = " from Kf12 where aaz107=" + amdto.getAaz107() + " and aka028='" + amdto.getAka028() + "' and eke108='" + amdto.getEke108() + "' and aae100='1' and (" + 
/* 511 */       " (aae030>=" + amdto.getAae030() + " and aae030<=" + amdto.getAae031() + ") or " + 
/* 512 */       " (aae031>=" + amdto.getAae030() + " and aae031<=" + amdto.getAae031() + ") or " + 
/* 513 */       " (aae030>=" + amdto.getAae030() + " and aae031<=" + amdto.getAae031() + ") ) ";
/* 514 */     Query query = sess.createQuery(sql);
/* 515 */     if (!query.list().isEmpty()) {
/* 516 */       for (int i = 0; i < query.list().size(); i++) {
/* 517 */         Kf12 kf121 = query.list().get(i);
/* 518 */         if (kf121.getAaz272() != null && kf121.getAaz272().longValue() > 0L && "1".equals(kf121.getFlag())) {
/* 519 */           throw new AppException("瀹氱偣鏈烘瀯<" + amdto.getAae044() + ">宸插瓨鍦ㄧ櫥甯愭椂闂存" + kf121.getAae030() + "-" + kf121.getAae031() + "鐨勫凡鎵ц瀹屾瘯鐨勮鍒掞紝鍗冲凡鐢熸垚鏈堢粨绠楁暟鎹?");
/*     */         }
/*     */         
/* 522 */         sess.delete(kf121);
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
/* 533 */     HBSession sess = HBUtil.getHBSession();
/* 534 */     Kf12 kf12 = new Kf12();
/* 535 */     CopyEventBeanExtends.copy(amdto, kf12);
/* 536 */     kf12.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 537 */     kf12.setAae036(HBUtil.getSysdate());
/* 538 */     kf12.setAae100("1");
/* 539 */     sess.save(kf12);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void saveTiaoZhen(AllocateMonthlyDTO amdto) throws Exception {
/* 549 */     HBSession sess = HBUtil.getHBSession();
/* 550 */     StringBuffer sql1 = new StringBuffer();
/* 551 */     if ("25".equals(amdto.getEke108())) {
/* 552 */       sql1.append(" from Kc25 a where a.aka030='2' and a.ekz025 ='1' and aae140='25' and a.eae020='40' and (aaz272 is null  or aaz272 <> " + amdto.getAaz272() + ")");
/*     */     } else {
/* 554 */       sql1.append(" from Kc25 a where a.aka030='2' and a.ekz025 ='1' and aae140='20' and a.eae020='40' and (aaz272 is null  or aaz272 <> " + amdto.getAaz272() + ")");
/*     */     } 
/* 556 */     sql1.append(" and a.aaz107 = " + amdto.getAaz107());
/* 557 */     sql1.append(" and a.eke111 >=" + amdto.getAae030());
/* 558 */     sql1.append(" and a.eke111 <=" + amdto.getAae031());
/*     */ 
/*     */     
/* 561 */     Query f = sess.createQuery(sql1.toString());
/* 562 */     if (!f.list().isEmpty()) {
/* 563 */       throw new AppException("璇ュ尰闄㈢櫥甯愭暟鎹湁鍙樺姩璇烽噸鏂扮敓鎴愭湀缁撶畻鏁版嵁锛?);
/*     */     }
/*     */     
/* 566 */     Query query = sess.createQuery("from Kf20 where aaz272=" + amdto.getAaz272());
/* 567 */     Kf20 kf20 = (Kf20)query.uniqueResult();
/* 568 */     kf20.setEkb011(amdto.getEkb011());
/* 569 */     kf20.setEkb029(new Double(amdto.getEkb029().doubleValue()));
/* 570 */     kf20.setEkb020(new Double(amdto.getEkb020().doubleValue()));
/* 571 */     kf20.setEkb028(new Double(amdto.getEkb028().doubleValue()));
/* 572 */     kf20.setEkb027(new Double(amdto.getEkb027().doubleValue()));
/* 573 */     kf20.setAkb070(new Double(amdto.getAkb070().doubleValue()));
/* 574 */     kf20.setAkb071(new Double(amdto.getAkb071().doubleValue()));
/* 575 */     kf20.setAkc264(new Double(amdto.getAkc264().doubleValue()));
/* 576 */     kf20.setAae013(amdto.getAae013());
/* 577 */     kf20.setAkb090(amdto.getAkb090());
/* 578 */     kf20.setEaz002("0");
/* 579 */     kf20.setEaz003(null);
/* 580 */     kf20.setEaz004(null);
/* 581 */     kf20.setAae015(null);
/* 582 */     kf20.setAae014(null);
/* 583 */     kf20.setAae016("0");
/* 584 */     kf20.setAka018("2");
/* 585 */     kf20.setAae002(amdto.getAae002());
/* 586 */     sess.update(kf20);
/* 587 */     StringBuffer sql = new StringBuffer();
/* 588 */     sql.append(" update kc25 a set ekz025='2' ");
/* 589 */     sql.append(" where a.eke111 >=" + kf20.getAae030());
/* 590 */     sql.append(" and a.eke111 <=" + kf20.getAae031());
/* 591 */     sql.append(" and a.aaz107 =" + amdto.getAaz107());
/* 592 */     sql.append(" and a.aka030 = '2' and a.ekz025 ='1' and Aaz272=" + kf20.getAaz272());
/* 593 */     if (amdto.getEke108().equals("20")) {
/* 594 */       sql.append(" and a.eae020 in ('20','24','29')");
/*     */     } else {
/* 596 */       sql.append(" and a.eae020 ='" + amdto.getEke108() + "' ");
/*     */     } 
/* 598 */     HBUtil.executeUpdate(sql.toString());
/*     */   }
/*     */ 
/*     */   
/*     */   public void saveToAll(String grid1Data) throws AppException {
/* 603 */     JSONArray jList = JSONArray.fromObject(grid1Data);
/* 604 */     for (int i = 0; i < jList.size(); i++) {
/* 605 */       JSONObject jObj = jList.getJSONObject(i);
/* 606 */       boolean checked = jObj.getBoolean("check");
/* 607 */       String aka018 = jObj.getString("aka018");
/* 608 */       if (checked && aka018.equals("1")) {
/* 609 */         HBSession sess = HBUtil.getHBSession();
/* 610 */         StringBuffer sql1 = new StringBuffer();
/*     */         
/* 612 */         String eke108 = jObj.getString("eae020");
/* 613 */         String aaz272 = jObj.getString("aaz272");
/* 614 */         String aaz107 = jObj.getString("aaz107");
/* 615 */         String aae030 = jObj.getString("aae030");
/* 616 */         String aae031 = jObj.getString("aae031");
/*     */         
/* 618 */         if ("25".equals(eke108)) {
/* 619 */           sql1.append(" from Kc25 a where a.aka030='2' and a.ekz025 ='1' and aae140='25' and (aaz272 is null  or aaz272 <> " + aaz272 + ")");
/*     */         } else {
/* 621 */           sql1.append(" from Kc25 a where a.aka030='2' and a.ekz025 ='1' and aae140='20' and (aaz272 is null  or aaz272 <> " + aaz272 + ")");
/*     */         } 
/* 623 */         sql1.append(" and a.aaz107 = " + aaz107);
/* 624 */         sql1.append(" and a.eke111 >=" + aae030);
/* 625 */         sql1.append(" and a.eke111 <=" + aae031);
/* 626 */         if (eke108.equals("20")) {
/* 627 */           sql1.append(" and a.eae020 in ('20','24','29')");
/*     */         } else {
/* 629 */           sql1.append(" and a.eae020=" + eke108);
/*     */         } 
/*     */         
/* 632 */         Query f = sess.createQuery(sql1.toString());
/* 633 */         if (!f.list().isEmpty()) {
/* 634 */           Kb01 kb01 = (Kb01)sess.createQuery("from Kb01 where aaz107=" + aaz107).uniqueResult();
/* 635 */           throw new AppException(String.valueOf(kb01.getAae044()) + "鐧诲笎鏁版嵁鏈夊彉鍔ㄨ閲嶆柊鐢熸垚鏈堢粨绠楁暟鎹紒");
/*     */         } 
/*     */         
/* 638 */         Query query = sess.createQuery(" from Kf20 a where a.aaz272 = " + aaz272);
/* 639 */         List<Kf20> queryList = query.list();
/* 640 */         Kf20 kf20 = new Kf20();
/* 641 */         kf20 = queryList.get(0);
/* 642 */         kf20.setEkb029(Double.valueOf(0.0D));
/* 643 */         kf20.setEkb028(Double.valueOf(0.0D));
/* 644 */         kf20.setEkb027(Double.valueOf(0.0D));
/* 645 */         kf20.setEaz002("0");
/* 646 */         kf20.setEaz003(null);
/* 647 */         kf20.setEaz004(null);
/* 648 */         kf20.setAae015(null);
/* 649 */         kf20.setAae014(null);
/* 650 */         kf20.setAae016("0");
/* 651 */         kf20.setAka018("2");
/* 652 */         sess.update(kf20);
/*     */         
/* 654 */         StringBuffer sql = new StringBuffer();
/* 655 */         sql.append(" update kc25 a set ekz025='2' a.eae020 ='40' ");
/* 656 */         sql.append(" where a.eke111 >=" + kf20.getAae030());
/* 657 */         sql.append(" and a.eke111 <=" + kf20.getAae031());
/* 658 */         sql.append(" and a.aaz107 =" + aaz107);
/* 659 */         sql.append(" and a.aka030 = '2' and a.ekz025 ='1' and Aaz272=" + kf20.getAaz272());
/* 660 */         HBUtil.executeUpdate(sql.toString());
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\maternitymgmt\benefitquerymonthly\BenefitMonthlyVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
