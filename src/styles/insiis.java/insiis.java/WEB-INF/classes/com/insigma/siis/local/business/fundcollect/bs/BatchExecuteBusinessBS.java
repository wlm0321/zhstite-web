/*     */ package WEB.com.insigma.siis.local.business.fundcollect.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.business.finance.bs.Ad10DTO;
/*     */ import com.insigma.siis.local.business.finance.entity.Ad10;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.Aa60AndAa61DTO;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.Ab90DTO;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.BatchExecuteBusinessDTO;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ab90;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Db03;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.SQLException;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.LinkedList;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class BatchExecuteBusinessBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<Aa60AndAa61DTO> getExecutePlan(String aaa121, Long aae002) throws AppException {
/*  49 */     HBSession session = HBUtil.getHBSession();
/*  50 */     CommonQueryBS query = new CommonQueryBS();
/*  51 */     query.setConnection(session.connection());
/*  52 */     List<Aa60AndAa61DTO> list = null;
/*  53 */     StringBuffer sql = new StringBuffer();
/*  54 */     sql.append("select a.aaa121,a.eaa026,a.eaa027,a.eaa025,a.eaa028,a.eaa032,b.aae002,b.eaz083,b.eaa030,b.eaa031 from AA60 a ,AA61 b ");
/*  55 */     sql.append(" where a.eaz082 = b.eaz082 and to_date(b.aae002,'yyyy-mm') between to_date(sbp_public.f_Add_Month(to_char(");
/*  56 */     sql.append(aae002);
/*  57 */     sql.append("),-1),'yyyy-mm') ");
/*  58 */     sql.append("and to_date(");
/*  59 */     sql.append(aae002);
/*  60 */     sql.append(",'yyyy-mm')  and a.aae100 = '1' and b.eaa030 in ('0','2') ");
/*  61 */     if (aaa121 != null && !aaa121.equals("")) {
/*  62 */       aaa121 = aaa121.replaceAll("'", "'");
/*  63 */       sql.append(" and a.aaa121 = '");
/*  64 */       sql.append(aaa121);
/*  65 */       sql.append("'");
/*     */     } 
/*  67 */     query.setQuerySQL(sql.toString());
/*  68 */     Vector<?> vector = query.query();
/*  69 */     Iterator<?> iterator = vector.iterator();
/*  70 */     list = new LinkedList<Aa60AndAa61DTO>();
/*  71 */     if (iterator.hasNext()) {
/*  72 */       while (iterator.hasNext()) {
/*  73 */         Aa60AndAa61DTO aa60andaa61dto = new Aa60AndAa61DTO();
/*  74 */         HashMap tmp = (HashMap)iterator.next();
/*  75 */         aa60andaa61dto.setAaa121(tmp.get("aaa121").toString());
/*  76 */         aa60andaa61dto.setAae002(Long.valueOf(tmp.get("aae002").toString()));
/*  77 */         aa60andaa61dto.setEaa025(tmp.get("eaa025").toString());
/*  78 */         aa60andaa61dto.setEaa026(tmp.get("eaa026").toString());
/*  79 */         aa60andaa61dto.setEaa027(tmp.get("eaa027").toString());
/*  80 */         aa60andaa61dto.setEaa028(tmp.get("eaa028").toString());
/*  81 */         aa60andaa61dto.setEaa030(tmp.get("eaa030").toString());
/*  82 */         if (tmp.get("eaa031") != null)
/*  83 */           aa60andaa61dto.setEaa031(tmp.get("eaa031").toString()); 
/*  84 */         if (tmp.get("eaa032") != null)
/*  85 */           aa60andaa61dto.setEaa032(tmp.get("eaa032").toString()); 
/*  86 */         aa60andaa61dto.setEaz083(Long.valueOf(tmp.get("eaz083").toString()));
/*  87 */         list.add(aa60andaa61dto);
/*     */       } 
/*     */     }
/*  90 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String execute(BatchExecuteBusinessDTO dto) throws AppException {
/* 101 */     HBSession session = HBUtil.getHBSession();
/* 102 */     List<Aa60AndAa61DTO> list = dto.getAa60dtolist();
/* 103 */     CallableStatement proc = null;
/* 104 */     String flag = null;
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
/*     */     try {  }
/* 146 */     catch (Exception e)
/* 147 */     { throw new AppException(flag, e); }
/*     */     finally
/*     */     { 
/* 150 */       try { if (proc != null)
/* 151 */           proc.close();  }
/* 152 */       catch (SQLException e)
/* 153 */       { throw new AppException(String.valueOf(flag) + e); }  }  try { if (proc != null) proc.close();  } catch (SQLException e) { throw new AppException(String.valueOf(flag) + e); }
/*     */ 
/*     */ 
/*     */     
/* 157 */     session.flush();
/* 158 */     if (list != null && list.size() > 0) {
/* 159 */       for (Aa60AndAa61DTO aa60dto : list) {
/*     */         try {
/* 161 */           proc = session.connection().prepareCall("{call Sbp_Fundcollect.p_Ratifycollectall(?,?,?,?,?,?)}");
/* 162 */           proc.setLong(1, aa60dto.getAae002().longValue());
/* 163 */           proc.setLong(2, 0L);
/* 164 */           proc.setLong(3, aa60dto.getEaz083().longValue());
/* 165 */           proc.setString(4, SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 166 */           proc.registerOutParameter(5, 4);
/* 167 */           proc.registerOutParameter(6, 12);
/* 168 */           proc.execute();
/* 169 */           Integer ret = Integer.valueOf(proc.getInt(5));
/* 170 */           String msg = proc.getString(6);
/* 171 */           proc.close();
/* 172 */           if (ret.intValue() == -1) {
/* 173 */             throw new AppException(msg);
/*     */           }
/*     */         }
/* 176 */         catch (Exception e) {
/* 177 */           throw new AppException("璋冪敤鍙戦€佽储鍔″瓨鍌ㄨ繃绋嬪嚭閿?, e);
/*     */         } 
/*     */       } 
/*     */     }
/* 181 */     session.flush();
/* 182 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Ab90DTO> getBusinessRecord(Long eaz083) throws AppException {
/* 193 */     HBSession session = HBUtil.getHBSession();
/* 194 */     Query query = session.createQuery("select a from Ab90 a where a.eaz083 =:eaz083 and a.ead025 = '-1' ");
/* 195 */     query.setLong("eaz083", eaz083.longValue());
/* 196 */     List<Ab90> list = query.list();
/* 197 */     List<Ab90DTO> lists = null;
/* 198 */     if (list != null && list.size() > 0) {
/* 199 */       lists = new LinkedList<Ab90DTO>();
/* 200 */       for (Ab90 ab90 : list) {
/* 201 */         Ab90DTO ab90dto = new Ab90DTO();
/* 202 */         ab90dto.setAae002(ab90.getAae002());
/* 203 */         ab90dto.setAae030(ab90.getAae030().toString());
/* 204 */         ab90dto.setAae031(ab90.getAae031().toString());
/* 205 */         ab90dto.setAae036(ab90.getAae036().toString());
/* 206 */         ab90dto.setAaz001(ab90.getAaz001());
/* 207 */         ab90dto.setAaz315(ab90.getAaz315());
/* 208 */         ab90dto.setEad025(ab90.getEad025());
/* 209 */         ab90dto.setEad026(ab90.getEad026());
/* 210 */         ab90dto.setEaz083(ab90.getEaz083());
/* 211 */         lists.add(ab90dto);
/*     */       } 
/*     */     } 
/* 214 */     return lists;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void rollbackall(Long aae002, Long eaz083) throws AppException {
/* 224 */     HBSession session = HBUtil.getHBSession();
/* 225 */     CallableStatement proc = null;
/*     */     try {
/* 227 */       proc = session.connection().prepareCall("{call Sbp_Fundcollect.p_Collection_Monthrollback(?,?,?,?)}");
/* 228 */       proc.setLong(1, aae002.longValue());
/* 229 */       proc.setLong(2, eaz083.longValue());
/* 230 */       proc.registerOutParameter(3, 4);
/* 231 */       proc.registerOutParameter(4, 12);
/* 232 */       proc.execute();
/* 233 */       Integer ret = Integer.valueOf(proc.getInt(3));
/* 234 */       String msg = proc.getString(4);
/* 235 */       proc.close();
/* 236 */       if (ret.intValue() == -1) {
/* 237 */         throw new AppException(msg);
/*     */       }
/*     */     }
/* 240 */     catch (Exception e) {
/* 241 */       throw new AppException("璋冪敤瀛樺偍杩囩▼鍑洪敊", e);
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
/*     */   public void rollbackunit(Long aaz001, Long aae002, Long eaz083) throws AppException {
/* 253 */     HBSession session = HBUtil.getHBSession();
/* 254 */     CallableStatement proc = null;
/*     */     try {
/* 256 */       proc = session.connection().prepareCall("{call Sbp_Fundcollect.p_Collection_unit_Rollback(?,?,?,?,?)}");
/* 257 */       proc.setLong(1, aaz001.longValue());
/* 258 */       proc.setLong(2, aae002.longValue());
/* 259 */       proc.setLong(3, eaz083.longValue());
/* 260 */       proc.registerOutParameter(4, 4);
/* 261 */       proc.registerOutParameter(5, 12);
/* 262 */       proc.execute();
/* 263 */       Integer ret = Integer.valueOf(proc.getInt(4));
/* 264 */       String msg = proc.getString(5);
/* 265 */       proc.close();
/* 266 */       if (ret.intValue() == -1) {
/* 267 */         throw new AppException(msg);
/*     */       }
/*     */     }
/* 270 */     catch (Exception e) {
/* 271 */       throw new AppException("璋冪敤瀛樺偍杩囩▼鍑洪敊", e);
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
/*     */   public void execute_org(Long aaz001, Long aae002, Long eaz083) throws AppException {
/* 283 */     HBSession sess = HBUtil.getHBSession();
/* 284 */     Ab01 ab01 = (Ab01)sess.load(Ab01.class, aaz001);
/* 285 */     CallableStatement proc = null;
/*     */     try {
/* 287 */       proc = sess.connection().prepareCall("{call Sbp_Fundcollect.p_Monthlycollectionall(?,?,?,?,?,?,?,?)}");
/* 288 */       proc.setLong(1, aaz001.longValue());
/* 289 */       proc.setString(2, ab01.getAab019());
/* 290 */       proc.setString(3, ab01.getAab020());
/* 291 */       proc.setLong(4, aae002.longValue());
/* 292 */       proc.setLong(5, eaz083.longValue());
/* 293 */       proc.setString(6, SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 294 */       proc.registerOutParameter(7, 4);
/* 295 */       proc.registerOutParameter(8, 12);
/* 296 */       proc.execute();
/* 297 */       Integer ret = Integer.valueOf(proc.getInt(7));
/* 298 */       String msg = proc.getString(8);
/* 299 */       proc.close();
/* 300 */       if (ret.intValue() == -1) {
/* 301 */         throw new AppException(msg);
/*     */       }
/*     */     }
/* 304 */     catch (Exception e) {
/* 305 */       throw new AppException("璋冪敤瀛樺偍杩囩▼鍑洪敊", e);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void sendfinance(Long aae002, Long aaz001, Long eaz083) throws AppException {
/* 316 */     HBSession session = HBUtil.getHBSession();
/* 317 */     CallableStatement proc = null;
/*     */     try {
/* 319 */       proc = session.connection().prepareCall("{call Sbp_Fundcollect.p_Ratifycollectall(?,?,?,?,?,?)}");
/* 320 */       proc.setLong(1, aae002.longValue());
/* 321 */       proc.setLong(2, aaz001.longValue());
/* 322 */       proc.setLong(3, eaz083.longValue());
/* 323 */       proc.setString(4, SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 324 */       proc.registerOutParameter(5, 4);
/* 325 */       proc.registerOutParameter(6, 12);
/* 326 */       proc.execute();
/* 327 */       Integer ret = Integer.valueOf(proc.getInt(5));
/* 328 */       String msg = proc.getString(6);
/* 329 */       proc.close();
/* 330 */       if (ret.intValue() == -1) {
/* 331 */         throw new AppException(msg);
/*     */       }
/*     */     }
/* 334 */     catch (Exception e) {
/* 335 */       throw new AppException("璋冪敤瀛樺偍杩囩▼鍑洪敊", e);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer complete(Long aae002) throws AppException {
/* 346 */     HBSession session = HBUtil.getHBSession();
/* 347 */     CommonQueryBS query = new CommonQueryBS();
/* 348 */     query.setConnection(session.connection());
/* 349 */     Integer count = Integer.valueOf(0);
/* 350 */     String sql = "select Count(1) count from v_ratifycollect_summmary t Where t.aae002 = " + aae002 + " And aae140<>'21'";
/* 351 */     query.setQuerySQL(sql);
/* 352 */     Vector<?> vector = query.query();
/* 353 */     Iterator<?> iterator = vector.iterator();
/* 354 */     if (iterator.hasNext()) {
/* 355 */       while (iterator.hasNext()) {
/* 356 */         HashMap tmp = (HashMap)iterator.next();
/* 357 */         count = Integer.valueOf(Integer.parseInt((String)tmp.get("count")));
/*     */       } 
/*     */     }
/* 360 */     return count;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void backfinance(Long aae002) throws AppException {
/* 369 */     HBSession session = HBUtil.getHBSession();
/* 370 */     CallableStatement proc = null;
/*     */     try {
/* 372 */       proc = session.connection().prepareCall("{call Sbp_Fundcollect.p_Collection_Rollbackfinance(?,?,?)}");
/* 373 */       proc.setLong(1, aae002.longValue());
/* 374 */       proc.registerOutParameter(2, 4);
/* 375 */       proc.registerOutParameter(3, 12);
/* 376 */       proc.execute();
/* 377 */       Integer ret = Integer.valueOf(proc.getInt(2));
/* 378 */       String msg = proc.getString(3);
/* 379 */       proc.close();
/* 380 */       if (ret.intValue() == -1) {
/* 381 */         throw new AppException(msg);
/*     */       }
/*     */     }
/* 384 */     catch (Exception e) {
/* 385 */       throw new AppException("璋冪敤瀛樺偍杩囩▼鍑洪敊", e);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void backsinglefinance(Long aaz001, Long aae002) throws AppException {
/* 396 */     HBSession session = HBUtil.getHBSession();
/* 397 */     CallableStatement proc = null;
/*     */     try {
/* 399 */       proc = session.connection().prepareCall("{call Sbp_Fundcollect.p_Single_Rollbackfinance(?,?,?,?)}");
/* 400 */       proc.setLong(1, aaz001.longValue());
/* 401 */       proc.setLong(2, aae002.longValue());
/* 402 */       proc.registerOutParameter(3, 4);
/* 403 */       proc.registerOutParameter(4, 12);
/* 404 */       proc.execute();
/* 405 */       Integer ret = Integer.valueOf(proc.getInt(3));
/* 406 */       String msg = proc.getString(4);
/* 407 */       proc.close();
/* 408 */       if (ret.intValue() == -1) {
/* 409 */         throw new AppException(msg);
/*     */       }
/*     */     }
/* 412 */     catch (Exception e) {
/* 413 */       throw new AppException("璋冪敤瀛樺偍杩囩▼鍑洪敊", e);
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
/*     */   public List<Ad10DTO> getFinanceData(Long aaz001, Long aae002) throws AppException {
/* 425 */     HBSession sess = HBUtil.getHBSession();
/* 426 */     Query query = sess.createQuery("from Ad10 a where a.aaz001=:aaz001 and a.aae002=:aae002 and a.aaa121 in ('A10020','A10021')");
/* 427 */     query.setLong("aaz001", aaz001.longValue());
/* 428 */     query.setLong("aae002", aae002.longValue());
/* 429 */     List<Ad10> list = query.list();
/* 430 */     if (list.size() <= 0) {
/* 431 */       throw new AppException("鏈壘鍒拌鍗曚綅鐨勮储鍔℃暟鎹?);
/*     */     }
/* 433 */     List<Ad10DTO> list_Ad10DTO = new ArrayList<Ad10DTO>();
/* 434 */     for (Ad10 i : list) {
/* 435 */       Ad10DTO ad10DTO = new Ad10DTO();
/* 436 */       BeanUtil.propertyCopy(i, ad10DTO);
/* 437 */       list_Ad10DTO.add(ad10DTO);
/*     */     } 
/* 439 */     return list_Ad10DTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void sendTax(Long aae002, String grid) throws AppException {
/* 449 */     JSONArray jList = JSONArray.fromObject(grid);
/* 450 */     List<Long> list = new ArrayList<Long>();
/* 451 */     for (int i = 0; i < jList.size(); i++) {
/* 452 */       JSONObject jObj = jList.getJSONObject(i);
/* 453 */       boolean checked = jObj.getBoolean("check");
/* 454 */       if (checked) {
/* 455 */         Long ead001 = Long.valueOf(jObj.getLong("ead001"));
/* 456 */         list.add(ead001);
/*     */       } 
/*     */     } 
/* 459 */     HBSession session = HBUtil.getHBSession();
/* 460 */     CallableStatement proc = null;
/* 461 */     if (list.size() <= 0) {
/*     */       try {
/* 463 */         proc = session.connection().prepareCall("{call Sbp_Fundcollect.p_Send_Tax(?,?,?,?)}");
/* 464 */         proc.setLong(1, 0L);
/* 465 */         proc.setLong(2, aae002.longValue());
/* 466 */         proc.registerOutParameter(3, 4);
/* 467 */         proc.registerOutParameter(4, 12);
/* 468 */         proc.execute();
/* 469 */         Integer ret = Integer.valueOf(proc.getInt(3));
/* 470 */         String msg = proc.getString(4);
/* 471 */         proc.close();
/* 472 */         if (ret.intValue() == -1) {
/* 473 */           throw new AppException(msg);
/*     */         }
/*     */       }
/* 476 */       catch (Exception e) {
/* 477 */         throw new AppException("璋冪敤瀛樺偍杩囩▼鍑洪敊", e);
/*     */       } 
/*     */     } else {
/*     */       
/* 481 */       for (Long long_ : list) {
/*     */         try {
/* 483 */           proc = session.connection().prepareCall("{call Sbp_Fundcollect.p_Send_Tax(?,?,?,?)}");
/* 484 */           proc.setLong(1, long_.longValue());
/* 485 */           proc.setLong(2, aae002.longValue());
/* 486 */           proc.registerOutParameter(3, 4);
/* 487 */           proc.registerOutParameter(4, 12);
/* 488 */           proc.execute();
/* 489 */           Integer ret = Integer.valueOf(proc.getInt(3));
/* 490 */           String msg = proc.getString(4);
/* 491 */           proc.close();
/* 492 */           if (ret.intValue() == -1) {
/* 493 */             throw new AppException(msg);
/*     */           }
/*     */         }
/* 496 */         catch (Exception e) {
/* 497 */           throw new AppException("璋冪敤瀛樺偍杩囩▼鍑洪敊", e);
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
/*     */   public void resend(Long ead001) throws AppException {
/* 510 */     HBSession sess = HBUtil.getHBSession();
/* 511 */     Query query = sess.createQuery("from Db03 a where a.ywlsh=:ywlsh");
/* 512 */     query.setString("ywlsh", ead001.toString());
/* 513 */     List<Db03> list = query.list();
/* 514 */     if (list.size() <= 0) {
/* 515 */       throw new AppException("鏈壘鍒扮浉鍏虫暟鎹?);
/*     */     }
/* 517 */     for (Db03 i : list) {
/* 518 */       Long time = DateUtil.sysDateToNum();
/* 519 */       i.setTime(time);
/* 520 */       i.setFlag("0");
/* 521 */       sess.update(i);
/*     */     } 
/* 523 */     sess.flush();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean checkBlack(Long aae002) throws AppException {
/* 533 */     HBSession sess = HBUtil.getHBSession();
/* 534 */     Query query = sess.createQuery("from SbdsUserlog a where a.aae002=:aae002 and a.functionid='5ef9f51e007cbf453510f6ed071ab4c7'  and a.eae024='0'");
/* 535 */     query.setLong("aae002", aae002.longValue());
/* 536 */     if (query.list().isEmpty()) {
/* 537 */       return Boolean.valueOf(false);
/*     */     }
/*     */     
/* 540 */     return Boolean.valueOf(true);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\fundcollect\bs\BatchExecuteBusinessBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
