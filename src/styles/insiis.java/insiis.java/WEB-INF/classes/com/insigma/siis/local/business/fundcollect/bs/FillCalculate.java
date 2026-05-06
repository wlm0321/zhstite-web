/*     */ package WEB.com.insigma.siis.local.business.fundcollect.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.odin.framework.util.DateUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ab60;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.finance.bs.PublicDefrayal;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.Aa51DTO;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.Ac43DTO;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.Ac45DTO;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.PersonCollectListBS;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ab66;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac43;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac45;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.KeyAndValueDTO;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.Date;
/*     */ import java.sql.SQLException;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Date;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.LinkedList;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public abstract class FillCalculate
/*     */   extends PersonCollectListBS
/*     */ {
/*     */   private Long aaz308;
/*     */   private double aae180;
/*     */   private double aae020;
/*     */   private double aae021;
/*     */   private double aae022;
/*     */   private double aae023;
/*     */   private double aae024;
/*     */   private double aae025;
/*     */   private double aae026;
/*     */   private double aae027;
/*     */   private double aae028;
/*     */   private double aae029;
/*     */   private String aaa121;
/*     */   private Long eaz036;
/*     */   private Long eaz037;
/*     */   private List<Ac45> list;
/*     */   
/*     */   private final boolean discrimination(String aaa121) {
/* 123 */     boolean flag = false;
/* 124 */     HBSession session = HBUtil.getHBSession();
/* 125 */     Query query = session.createQuery("select a.aaa005 from Aa01 a where a.aaa001 ='AAA121' ");
/* 126 */     List<String> list = query.list();
/* 127 */     String s = list.get(0);
/* 128 */     String[] a = s.split(","); byte b; int i; String[] arrayOfString1;
/* 129 */     for (i = (arrayOfString1 = a).length, b = 0; b < i; ) { String str = arrayOfString1[b];
/* 130 */       if (str.equalsIgnoreCase(aaa121)) {
/* 131 */         flag = true; break;
/*     */       } 
/*     */       b++; }
/*     */     
/* 135 */     return flag;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected Long saveAc43(List<Ac45> lists) throws AppException {
/* 143 */     String eaz035 = HBUtil.getSequence("SQ_EAZ035");
/* 144 */     String flag = "1";
/*     */     
/* 146 */     Long aac001 = Long.valueOf(0L);
/* 147 */     int count = 0;
/* 148 */     for (int i = 0; i < lists.size(); i++) {
/* 149 */       Ac45 ac45 = lists.get(i);
/* 150 */       if (!ac45.getAac001().equals(aac001)) {
/* 151 */         aac001 = ac45.getAac001();
/* 152 */         count++;
/*     */       } 
/* 154 */       Long aaz159 = Long.valueOf(0L);
/* 155 */       if (!ac45.getAaa121().equalsIgnoreCase("A20057") && !ac45.getAaa121().equalsIgnoreCase("A20058") && !discrimination(ac45.getAaa121())) {
/* 156 */         if (ac45.getAaz157() != null && ac45.getAaz157().longValue() != 0L) {
/* 157 */           aaz159 = getAaz159(ac45.getAaz157());
/*     */         }
/* 159 */         HBSession session = HBUtil.getHBSession();
/* 160 */         Ac02 ac02 = (Ac02)session.get(Ac02.class, aaz159);
/* 161 */         Ac01 ac01 = (Ac01)session.get(Ac01.class, ac02.getAac001());
/* 162 */         List<Ac43> listac43 = gemination(ac45.getEaz036(), ac45.getEaz037(), aaz159);
/* 163 */         if (listac43 != null && listac43.size() > 0) {
/* 164 */           StringBuffer buff = new StringBuffer();
/* 165 */           PublicDefrayal pb = new PublicDefrayal();
/* 166 */           for (int j = 0; j < listac43.size(); j++) {
/* 167 */             buff.append("濮撳悕:" + ac01.getAac003() + " 闄╃淇℃伅:" + (String)((KeyAndValueDTO)pb.getDataDictionary("AAE140", ((Ac43)listac43.get(j)).getAae140()).get(0)).getValue() + ".");
/* 168 */             if (j == listac43.size() - 1) {
/* 169 */               buff.append("缂磋垂鏃ユ湡锛?" + ((Ac43)listac43.get(j)).getAae003().toString());
/*     */             } else {
/* 171 */               buff.append("缂磋垂鏃ユ湡锛?" + ((Ac43)listac43.get(j)).getAae003().toString() + ",");
/*     */             } 
/* 173 */           }  throw new AppException(String.valueOf(buff.toString()) + "\n宸叉湁缂磋垂,涓嶈兘杩涜琛ョ即");
/*     */         } 
/*     */       } 
/* 176 */       Ac43DTO dto = ac45ToAc43DTO(ac45);
/* 177 */       dto.setEaz035(Long.valueOf(eaz035));
/* 178 */       flag = ac45.getEaa035();
/* 179 */       if (discrimination(dto.getAaa121())) {
/* 180 */         dto.setAae003(ac45.getEaz036());
/* 181 */         super.setAaz308(((Ac45)lists.get(i)).getAaz308());
/* 182 */         setAc43DTO(dto);
/* 183 */         save();
/*     */       } else {
/*     */         
/* 186 */         Long date = dto.getEac003();
/* 187 */         if (date.longValue() != 0L) {
/* 188 */           dto.setAae020(Double.valueOf(Arith.div(dto.getAae020().doubleValue(), date.doubleValue(), 2)));
/* 189 */           dto.setAae021(Double.valueOf(Arith.div(dto.getAae021().doubleValue(), date.doubleValue(), 2)));
/* 190 */           dto.setAae022(Double.valueOf(Arith.div(dto.getAae022().doubleValue(), date.doubleValue(), 2)));
/* 191 */           dto.setAae023(Double.valueOf(Arith.div(dto.getAae023().doubleValue(), date.doubleValue(), 2)));
/* 192 */           dto.setAae024(Double.valueOf(Arith.div(dto.getAae024().doubleValue(), date.doubleValue(), 2)));
/* 193 */           dto.setAae025(Double.valueOf(Arith.div(dto.getAae025().doubleValue(), date.doubleValue(), 2)));
/* 194 */           dto.setAae026(Double.valueOf(Arith.div(dto.getAae026().doubleValue(), date.doubleValue(), 2)));
/* 195 */           dto.setAae027(Double.valueOf(Arith.div(dto.getAae027().doubleValue(), date.doubleValue(), 2)));
/* 196 */           dto.setAae028(Double.valueOf(Arith.div(dto.getAae028().doubleValue(), date.doubleValue(), 2)));
/* 197 */           dto.setAae029(Double.valueOf(Arith.div(dto.getAae029().doubleValue(), date.doubleValue(), 2)));
/* 198 */           dto.setEac003(Long.valueOf(dto.getEac003().longValue() / date.longValue()));
/* 199 */           dto.setAae058(Double.valueOf(Arith.div(dto.getAae058().doubleValue(), date.doubleValue(), 2)));
/* 200 */           for (int j = 0; j < date.intValue(); j++) {
/* 201 */             Long a = Long.valueOf(String.valueOf(DateUtil.addMonths(ac45.getEaz036().intValue(), j)));
/* 202 */             dto.setAae003(a);
/* 203 */             super.setAaz308(((Ac45)lists.get(i)).getAaz308());
/* 204 */             setAc43DTO(dto);
/* 205 */             save();
/*     */           } 
/*     */         } else {
/* 208 */           dto.setAae003(ac45.getEaz037());
/* 209 */           super.setAaz308(((Ac45)lists.get(i)).getAaz308());
/* 210 */           setAc43DTO(dto);
/* 211 */           save();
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
/* 242 */     if (flag.trim().equals("2") || flag.trim().equals("0"))
/* 243 */       atifycollectPeson(Long.valueOf(eaz035)); 
/* 244 */     remitAccount(Long.valueOf(eaz035));
/* 245 */     if (((Ac45)lists.get(0)).getAaa121().equals("A20033") || ((Ac45)lists.get(0)).getAaa121().equals("A20070")) {
/* 246 */       HBSession session = HBUtil.getHBSession();
/* 247 */       CallableStatement proc = null;
/*     */       try {
/* 249 */         proc = session.connection().prepareCall("{ call Sim_Medicare. p_Addblacklist(?,?,?,?,?,?,?,?,?,?,?) }");
/* 250 */         proc.setLong(1, ((Ac45)lists.get(0)).getAac001().longValue());
/* 251 */         Ac20 ac20 = (Ac20)session.load(Ac20.class, ((Ac45)lists.get(0)).getAaz157());
/* 252 */         proc.setLong(2, ac20.getAaz159().longValue());
/* 253 */         proc.setString(3, ((Ac45)lists.get(0)).getAae140());
/* 254 */         proc.setString(4, "7");
/* 255 */         Integer ym = DateUtil.getYM((new SysCal()).getSysdate());
/* 256 */         ym = Integer.valueOf(DateUtil.addMonths(ym.intValue(), 1));
/* 257 */         String yyyymmdd = String.valueOf(ym.toString()) + "01";
/* 258 */         Date ymd = DateUtil.stringToDate(yyyymmdd, "yyyyMMdd");
/* 259 */         Date eaz027 = new Date(ymd.getTime());
/* 260 */         proc.setDate(5, eaz027);
/* 261 */         proc.setInt(6, 0);
/* 262 */         proc.setInt(7, 0);
/* 263 */         String aae011 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 264 */         proc.setString(8, aae011);
/* 265 */         Date date = new Date((new SysCal()).getSysdate().getTime());
/* 266 */         proc.setDate(9, date);
/* 267 */         proc.registerOutParameter(10, 4);
/* 268 */         proc.registerOutParameter(11, 12);
/* 269 */         proc.execute();
/* 270 */         Integer ret = Integer.valueOf(proc.getInt(10));
/* 271 */         String msg = proc.getString(11);
/* 272 */         if (ret.intValue() == -1) {
/* 273 */           throw new AppException(msg);
/*     */         }
/* 275 */         session.flush();
/* 276 */       } catch (SQLException e) {
/* 277 */         throw new AppException("鐢熸垚閫€浼戣ˉ缂撮粦鍚嶅崟澶辫触", e);
/*     */       } finally {
/*     */         try {
/* 280 */           if (proc != null)
/* 281 */             proc.close(); 
/* 282 */         } catch (SQLException ex) {
/* 283 */           throw new AppException("", ex);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 288 */     return Long.valueOf(eaz035);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void remitAccount(Long eaz035) throws AppException {
/* 296 */     HBSession session = HBUtil.getHBSession();
/* 297 */     CallableStatement proc = null;
/*     */     try {
/* 299 */       proc = session
/* 300 */         .connection()
/* 301 */         .prepareCall(
/* 302 */           "{ call Sbp_Fundcollect. p_Schzmx(?,?,?) }");
/*     */       
/* 304 */       proc.setLong(1, eaz035.longValue());
/* 305 */       proc.registerOutParameter(2, 4);
/* 306 */       proc.registerOutParameter(3, 12);
/* 307 */       proc.execute();
/* 308 */       Integer ret = Integer.valueOf(proc.getInt(2));
/* 309 */       String msg = proc.getString(3);
/* 310 */       if (ret.intValue() == -1) {
/* 311 */         throw new AppException(msg);
/*     */       }
/* 313 */       session.flush();
/* 314 */     } catch (SQLException e) {
/* 315 */       throw new AppException("鍒掑笎澶辫触", e);
/*     */     } finally {
/*     */       try {
/* 318 */         if (proc != null)
/* 319 */           proc.close(); 
/* 320 */       } catch (SQLException ex) {
/* 321 */         throw new AppException("", ex);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void atifycollectPeson(Long eaz035) throws AppException {
/* 332 */     HBSession session = HBUtil.getHBSession();
/* 333 */     CallableStatement proc = null;
/*     */     try {
/* 335 */       proc = session
/* 336 */         .connection()
/* 337 */         .prepareCall(
/* 338 */           "{ call Sbp_Fundcollect.p_Patifycollect_Peson(?,?,?,?) }");
/*     */       
/* 340 */       proc.setLong(1, eaz035.longValue());
/* 341 */       proc.setString(2, SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 342 */       proc.registerOutParameter(3, 4);
/* 343 */       proc.registerOutParameter(4, 12);
/* 344 */       proc.execute();
/* 345 */       Integer ret = Integer.valueOf(proc.getInt(3));
/* 346 */       String msg = proc.getString(4);
/* 347 */       if (ret.intValue() == -1) {
/* 348 */         throw new AppException(msg);
/*     */       }
/* 350 */       session.flush();
/* 351 */     } catch (SQLException e) {
/* 352 */       throw new AppException("涓汉缂磋垂鏍稿畾澶辫触", e);
/*     */     } finally {
/*     */       try {
/* 355 */         if (proc != null)
/* 356 */           proc.close(); 
/* 357 */       } catch (SQLException ex) {
/* 358 */         throw new AppException("", ex);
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
/*     */   private final Ac43DTO ac45ToAc43DTO(Ac45 ac45) throws AppException {
/* 370 */     HBSession session = HBUtil.getHBSession();
/* 371 */     Ac20 ac20 = (Ac20)session.get(Ac20.class, ac45.getAaz157());
/* 372 */     if (ac20 == null)
/* 373 */       throw new AppException("浜哄憳涓嶅瓨鍦ㄥ鎵樺叧绯?); 
/* 374 */     Ac43DTO ac43dto = new Ac43DTO();
/* 375 */     CopyIgnoreProperty.copy(ac45, ac43dto);
/* 376 */     ac43dto.setEac002("0");
/* 377 */     ac43dto.setAae058(Double.valueOf(ac45.getAae020().doubleValue() + ac45.getAae022().doubleValue() + ac45.getAae024().doubleValue() + ac45.getAae026().doubleValue() + ac45.getAae028().doubleValue()));
/* 378 */     ac43dto.setAaz159(ac20.getAaz159());
/* 379 */     ac43dto.setAaz289(Long.valueOf(0L));
/* 380 */     ac43dto.setEac066(ac20.getEac066());
/* 381 */     ac43dto.setAac013(ac20.getAac013());
/* 382 */     ac43dto.setEaz058(Long.valueOf(0L));
/* 383 */     if (ac45.getAae140().equals("21")) {
/* 384 */       ac43dto.setAab033("6");
/*     */     }
/* 386 */     return ac43dto;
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
/*     */   protected final List<Ac45DTO> calculates(String aaa121, Long aae041, Long aae042, double aae180, Long aaz157, Long aae159, String aae140, String aab033, Long eac003, Long aac001, Long aaz001, boolean status, String eaa035, boolean flag, String eab026) throws AppException {
/* 410 */     Inner inner = getFillParameter(aaa121, aae041, aae042, aae180, aaz157, aae159, aae140, flag);
/* 411 */     if (Inner.access$0(inner) == null)
/* 412 */       throw new AppException("璇ヤ汉鍛樹笉瀛樺湪琛ョ即瑙勫垯"); 
/* 413 */     List<Ac45DTO> lists = new LinkedList<Ac45DTO>();
/* 414 */     for (int i = 0; i < Inner.access$0(inner).size(); i++) {
/* 415 */       Ac45DTO ac45dto = calculate(Inner.access$0(inner).get(i), Inner.access$1(inner), aae140, aab033, eac003, aac001, aaz001, status, flag, eab026);
/* 416 */       ac45dto.setEaa035(eaa035);
/* 417 */       lists.add(ac45dto);
/*     */     } 
/* 419 */     return lists;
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
/*     */   protected double chargeToAccount(Long aaz001, Long aae002, String aae140) throws AppException {
/* 431 */     HBSession session = HBUtil.getHBSession();
/* 432 */     CommonQueryBS query = new CommonQueryBS();
/* 433 */     query.setConnection(session.connection());
/*     */     
/* 435 */     Query query_Ab60 = session.createQuery("from Ab60 a where a.eab012=:aaz001 or a.eab013=:aaz001");
/* 436 */     query_Ab60.setLong("aaz001", aaz001.longValue());
/* 437 */     List<Ab60> list_Ab60 = query_Ab60.list();
/* 438 */     StringBuffer buff = new StringBuffer();
/* 439 */     if (list_Ab60.size() <= 0) {
/* 440 */       buff.append("select sum(aae020) eab025 from ab66 where aaz001=");
/* 441 */       buff.append(aaz001);
/* 442 */       buff.append(" and aae002 =");
/* 443 */       buff.append(aae002);
/* 444 */       buff.append(" and aae140 ='");
/* 445 */       buff.append(aae140);
/* 446 */       buff.append("' group by aaz001,aae002,aae140");
/*     */     } else {
/*     */       
/* 449 */       aaz001 = ((Ab60)list_Ab60.get(0)).getEab012();
/* 450 */       buff.append("select aae140,aae002,sum(aae020) eab025 from ab66 where aaz001 = ");
/* 451 */       buff.append(aaz001);
/* 452 */       buff.append(" and aae002 =");
/* 453 */       buff.append(aae002);
/* 454 */       buff.append(" and aae140 ='");
/* 455 */       buff.append(aae140);
/* 456 */       buff.append("' group by aae140,aae002");
/* 457 */       buff.append(" union all");
/* 458 */       buff.append(" select aae140,aae002,sum(aae020) eab025 from ab66 where");
/* 459 */       buff.append(" aae002 =");
/* 460 */       buff.append(aae002);
/* 461 */       buff.append(" and aae140 ='");
/* 462 */       buff.append(aae140);
/* 463 */       buff.append("' and aaz001 in (select eab013 from ab60 where eab012 = ");
/* 464 */       buff.append(aaz001);
/* 465 */       buff.append(") group by aae140,aae002");
/* 466 */       buff.append(" order by aae002 asc,aae140 asc");
/*     */     } 
/*     */     
/* 469 */     query.setQuerySQL(buff.toString());
/* 470 */     Vector<?> vector = query.query();
/* 471 */     Iterator<?> iterator = vector.iterator();
/* 472 */     List<Double> list = null;
/* 473 */     double ead025 = 0.0D;
/* 474 */     if (iterator.hasNext()) {
/* 475 */       list = new ArrayList<Double>();
/* 476 */       while (iterator.hasNext()) {
/* 477 */         HashMap tmp = (HashMap)iterator.next();
/* 478 */         ead025 += Double.valueOf(tmp.get("eab025").toString()).doubleValue();
/*     */       } 
/*     */     } 
/* 481 */     if (list == null) {
/* 482 */       return -1.0D;
/*     */     }
/* 484 */     return ead025;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected List<Ab66> unitPayfee(Long eaz035) throws AppException {
/* 494 */     HBSession session = HBUtil.getHBSession();
/* 495 */     CommonQueryBS query = new CommonQueryBS();
/* 496 */     query.setConnection(session.connection());
/* 497 */     StringBuffer buff = new StringBuffer();
/* 498 */     buff.append("Select b.aaz001,b.aae002,b.aae140,sum(b.aae020) aae020 From ");
/* 499 */     buff.append("(Select decode(b.Eab012,Null,a.aaz001,b.eab012) aaz001,a.aae003 aae002,a.aae140,Sum(a.aae020) aae020 From ac43 a,ab60 b Where a.aaz001 = b.Eab013(+)");
/* 500 */     buff.append(" and a.aae140 in ('10','20','30','40','50') and a.eaz035 =");
/* 501 */     buff.append(eaz035);
/* 502 */     buff.append(" Group By a.aaz001,b.eab012,a.aae003,a.aae140) b  Group By b.aaz001,b.aae002,b.aae140");
/* 503 */     query.setQuerySQL(buff.toString());
/* 504 */     Vector<?> vector = query.query();
/* 505 */     Iterator<?> iterator = vector.iterator();
/* 506 */     List<Ab66> list = null;
/* 507 */     if (iterator.hasNext()) {
/* 508 */       list = new ArrayList<Ab66>();
/* 509 */       while (iterator.hasNext()) {
/* 510 */         Ab66 ab66 = new Ab66();
/* 511 */         HashMap tmp = (HashMap)iterator.next();
/* 512 */         ab66.setAaz001(Long.valueOf(tmp.get("aaz001").toString()));
/* 513 */         ab66.setAae002(Long.valueOf(tmp.get("aae002").toString()));
/* 514 */         ab66.setAae140(tmp.get("aae140").toString());
/* 515 */         ab66.setAae020(Double.valueOf(tmp.get("aae020").toString()));
/* 516 */         list.add(ab66);
/*     */       } 
/*     */     } 
/* 519 */     return list;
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
/*     */   private final Inner getFillParameter(String aaa121, Long aae041, Long aae042, double aae180, Long aaz157, Long aaz159, String aae140, boolean flag) throws AppException {
/* 538 */     if (discrimination(aaa121)) {
/* 539 */       Long date = (new SysCal()).getOpym();
/* 540 */       aae041 = date;
/* 541 */       aae042 = date;
/*     */     }
/* 543 */     else if (!flag && !aaa121.equalsIgnoreCase("A20057") && !aaa121.equalsIgnoreCase("A20058")) {
/* 544 */       if (aaz157 != null && aaz157.longValue() != 0L) {
/* 545 */         aaz159 = getAaz159(aaz157);
/*     */       }
/* 547 */       HBSession session = HBUtil.getHBSession();
/* 548 */       Ac02 ac02 = (Ac02)session.get(Ac02.class, aaz159);
/* 549 */       Ac01 ac01 = (Ac01)session.get(Ac01.class, ac02.getAac001());
/* 550 */       if (aaz159 != null && aaz159.longValue() != 0L) {
/* 551 */         List<Ac43> listac43 = gemination(aae041, aae042, aaz159);
/* 552 */         if (listac43 != null && listac43.size() > 0) {
/* 553 */           StringBuffer buff = new StringBuffer();
/* 554 */           PublicDefrayal pb = new PublicDefrayal();
/* 555 */           for (int i = 0; i < listac43.size(); i++) {
/* 556 */             buff.append("濮撳悕:" + ac01.getAac003() + " 闄╃淇℃伅:" + (String)((KeyAndValueDTO)pb.getDataDictionary("AAE140", ((Ac43)listac43.get(i)).getAae140()).get(0)).getValue() + ".");
/* 557 */             if (i == listac43.size() - 1) {
/* 558 */               buff.append("缂磋垂鏃ユ湡锛?" + ((Ac43)listac43.get(i)).getAae003().toString());
/*     */             } else {
/* 560 */               buff.append("缂磋垂鏃ユ湡锛?" + ((Ac43)listac43.get(i)).getAae003().toString() + ",");
/*     */             } 
/* 562 */           }  throw new AppException(String.valueOf(buff.toString()) + "\n宸叉湁缂磋垂,涓嶈兘杩涜琛ョ即");
/*     */         } 
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 569 */     return null;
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
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private Long getAaz159(Long aaz157) throws AppException {
/* 611 */     HBSession session = HBUtil.getHBSession();
/* 612 */     Ac20 ac20 = (Ac20)session.get(Ac20.class, aaz157);
/* 613 */     if (ac20 == null) {
/* 614 */       return null;
/*     */     }
/* 616 */     return ac20.getAaz159();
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
/*     */   protected final Ac45DTO calculate(Aa51DTO dto, Long aaz157, String aae140, String aab033, Long eac003, Long aac001, Long aaz001, boolean status, boolean flag, String eab026) throws AppException {
/* 637 */     Ac45DTO ac45dto = null;
/* 638 */     HBSession session = HBUtil.getHBSession();
/* 639 */     Ac20 ac20 = (Ac20)session.get(Ac20.class, aaz157);
/* 640 */     if (!flag) {
/* 641 */       if (status) {
/* 642 */         if (ac20 == null) {
/* 643 */           throw new AppException("璇ヤ汉鍛樹笉瀛樺湪淇濋櫓鏄庣粏ID");
/*     */         }
/* 645 */         aac001 = ac20.getAac001();
/* 646 */         aaz001 = ac20.getAaz001();
/*     */       } else {
/*     */         
/* 649 */         if (aaz157 == null)
/* 650 */           throw new AppException("娌℃湁浜哄憳淇濋櫓鏄庣粏"); 
/* 651 */         if (aaz157.longValue() == 0L)
/* 652 */           throw new AppException("娌℃湁浜哄憳淇濋櫓鏄庣粏"); 
/* 653 */         if (aaz001 == null)
/* 654 */           throw new AppException("娌℃湁缁勭粐ID"); 
/* 655 */         if (aaz001.longValue() == 0L)
/* 656 */           throw new AppException("娌℃湁缁勭粐ID"); 
/* 657 */         if (aac001 == null)
/* 658 */           throw new AppException("娌℃湁浜哄憳ID"); 
/* 659 */         if (aac001.longValue() == 0L) {
/* 660 */           throw new AppException("娌℃湁浜哄憳ID");
/*     */         }
/*     */       } 
/*     */     }
/* 664 */     if (discrimination(dto.getAaa121())) {
/* 665 */       ac45dto = fillMedYearCalculate(dto, aaz157, aae140, aac001, aaz001, aab033, eac003);
/*     */     }
/*     */     else {
/*     */       
/* 669 */       ac45dto = otherCalculate(dto, aaz157, aae140, aac001, aaz001, aab033, eab026);
/*     */     } 
/* 671 */     return ac45dto;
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
/*     */   private List<Ac43> gemination(Long aae041, Long aae042, Long aaz159) throws AppException {
/* 685 */     HBSession session = HBUtil.getHBSession();
/* 686 */     Ac02 ac02 = (Ac02)session.load(Ac02.class, aaz159);
/* 687 */     Query query = session.createQuery("select a from Ac43 a where a.aac001 =:aac001 and a.aae140 =:aae140 and a.eac002 = '0' and (a.aaa115='1' or a.aaa115='8' or a.aaa115='9') and a.aae003 between :aae041 and :aae042 ");
/*     */     
/* 689 */     query.setLong("aac001", ac02.getAac001().longValue());
/* 690 */     query.setString("aae140", ac02.getAae140());
/* 691 */     query.setLong("aae041", aae041.longValue());
/* 692 */     query.setLong("aae042", aae042.longValue());
/* 693 */     List<Ac43> list = query.list();
/* 694 */     return list;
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
/*     */   protected void parameter(Aa51DTO dto, Long eac003) throws AppException {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected Ac45DTO fillMedYearCalculate(Aa51DTO dto, Long aaz157, String aae140, Long aac001, Long aaz001, String aab033, Long eac003) throws AppException {
/* 753 */     Long date = (new SysCal()).getOpym();
/* 754 */     parameter(dto, eac003);
/* 755 */     Ac45DTO ac45dto = new Ac45DTO();
/* 756 */     ac45dto.setAac001(aac001);
/* 757 */     ac45dto.setAaz001(aaz001);
/* 758 */     ac45dto.setAaz157(aaz157);
/* 759 */     ac45dto.setAab033(aab033);
/* 760 */     ac45dto.setAae140(aae140);
/* 761 */     ac45dto.setAaa121(this.aaa121);
/* 762 */     ac45dto.setAaz314(dto.getAaz314());
/*     */     
/* 764 */     ac45dto.setEac003(eac003);
/* 765 */     ac45dto.setEaz036(date);
/* 766 */     ac45dto.setEaz037(date);
/* 767 */     ac45dto.setAae020(Double.valueOf(this.aae020));
/* 768 */     ac45dto.setAae021(Double.valueOf(this.aae021));
/* 769 */     ac45dto.setAae022(Double.valueOf(this.aae022));
/* 770 */     ac45dto.setAae023(Double.valueOf(this.aae023));
/* 771 */     ac45dto.setAae024(Double.valueOf(this.aae024));
/* 772 */     ac45dto.setAae025(Double.valueOf(this.aae025));
/* 773 */     ac45dto.setAae026(Double.valueOf(this.aae026));
/* 774 */     ac45dto.setAae027(Double.valueOf(this.aae027));
/* 775 */     ac45dto.setAae028(Double.valueOf(this.aae028));
/* 776 */     ac45dto.setAae029(Double.valueOf(this.aae029));
/* 777 */     ac45dto.setAaa121(this.aaa121);
/* 778 */     ac45dto.setAaa115("81");
/*     */     
/* 780 */     return ac45dto;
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
/*     */   protected Ac45DTO otherCalculate(Aa51DTO dto, Long aaz157, String aae140, Long aac001, Long aaz001, String aab033, String eab026) throws AppException {
/* 804 */     Ac45DTO ac45dto = new Ac45DTO();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 829 */     return ac45dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(Ac45DTO ac45dto) throws AppException {
/* 838 */     Ac45 ac45 = new Ac45();
/* 839 */     CopyIgnoreProperty.copy(ac45dto, ac45);
/* 840 */     HBSession session = HBUtil.getHBSession();
/* 841 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 842 */     eventDto.setAaz002(ac45dto.getSno());
/* 843 */     eventDto.setAaz309("AC45");
/*     */     try {
/* 845 */       this.aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 846 */     } catch (Exception e) {
/* 847 */       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!!");
/*     */     } 
/* 849 */     ac45.setAaz308(this.aaz308);
/*     */     
/* 851 */     if (!ac45.getAaa121().equals("A20057") && !ac45.getAaa121().equals("A20058") && 
/* 852 */       !ac45.getAaa121().equals("A20033") && !ac45.getAaa121().equals("A20070")) {
/* 853 */       Query query = session.createQuery("from Ac45 a, Aa50 b, Ae02 c where a.aaz308=b.aaz308 and b.aaz002=c.aaz002 and c.aae016='0' and a.aac001=:aac001 and a.aae140=:aae140 and ((a.eaz036<=:eaz036 and a.eaz037>=:eaz036) or (a.eaz036<=:eaz037 and a.eaz037>=:eaz037)) and a.aaa121 not in ('A20033','A20070')");
/*     */ 
/*     */       
/* 856 */       query.setLong("aac001", ac45dto.getAac001().longValue());
/* 857 */       query.setString("aae140", ac45dto.getAae140());
/* 858 */       query.setLong("eaz036", ac45dto.getEaz036().longValue());
/* 859 */       query.setLong("eaz037", ac45dto.getEaz037().longValue());
/* 860 */       List<Ac45> list = query.list();
/* 861 */       if (list.size() > 0) {
/* 862 */         throw new AppException("浜哄憳宸茶繘琛岃ˉ缂?鑰屾湭瀹℃牳");
/*     */       }
/*     */     } 
/* 865 */     session.save(ac45);
/* 866 */     session.flush();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/* 876 */     HBSession session = HBUtil.getHBSession();
/* 877 */     Query query = session.createQuery("select a from Ac45 a where a.aaz308=:aaz308");
/* 878 */     query.setLong("aaz308", aaz308.longValue());
/* 879 */     this.aaz308 = aaz308;
/* 880 */     this.list = query.list();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long getAaz308() {
/* 887 */     return this.aaz308;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setAaz308(Long newVal) {
/* 896 */     this.aaz308 = newVal;
/*     */   }
/*     */   public List<Ac45> getList() {
/* 899 */     return this.list;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\fundcollect\bs\FillCalculate.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
