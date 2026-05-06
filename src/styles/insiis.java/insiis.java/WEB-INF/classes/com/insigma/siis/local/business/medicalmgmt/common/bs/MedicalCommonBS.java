/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.common.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.common.entity.Aa03;
/*     */ import com.insigma.siis.local.business.medicalmgmt.blacklistmgmt.entity.Kc51;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.entity.Kcl9;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.entity.Kci2;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.Connection;
/*     */ import java.sql.Date;
/*     */ import java.util.Date;
/*     */ import java.util.HashMap;
/*     */ import java.util.List;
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
/*     */ public class MedicalCommonBS
/*     */   extends BSSupport
/*     */ {
/*     */   public static String getMedType(String eac076, String eac078, String eac077, String ezd001, String aae140, String eac070) throws Exception, AppException {
/*  52 */     Connection conn = HBUtil.getHBSession().connection();
/*  53 */     CallableStatement proc = conn
/*  54 */       .prepareCall("{ call SIM_MEDPUBLIC.P_GetMedType(?,?,?,?,?,?,?) }");
/*  55 */     proc.setString(1, eac076);
/*  56 */     proc.setString(2, eac078);
/*  57 */     proc.setString(3, eac077);
/*  58 */     proc.setString(4, ezd001);
/*  59 */     proc.setString(5, aae140);
/*  60 */     proc.setString(6, eac070);
/*     */     
/*  62 */     proc.registerOutParameter(7, 12);
/*  63 */     proc.execute();
/*  64 */     String akc021 = proc.getString(7);
/*  65 */     if (akc021 == null || akc021.equals("")) {
/*  66 */       throw new AppException("鑾峰彇鍖讳繚寰呴亣绫诲埆澶辫触");
/*     */     }
/*  68 */     if (proc != null) {
/*  69 */       proc.close();
/*     */     }
/*  71 */     return akc021;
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
/*     */   public static String getChangeQualification(String aac001, String type, String eac076, String eac078, String eac077, String eac070, Date date, String aae011, Long flag) throws Exception, AppException {
/*  87 */     String akc021 = null;
/*  88 */     Connection conn = HBUtil.getHBSession().connection();
/*  89 */     CallableStatement proc = null;
/*     */ 
/*     */     
/*     */     try {
/*  93 */       proc = conn
/*  94 */         .prepareCall("{ call SIM_MEDICARE.P_ChangeQualification(?,?,?,?,?,?,?,?,?,?,?,?) }");
/*  95 */       proc.setString(1, aac001);
/*     */       
/*  97 */       proc.setString(2, type);
/*  98 */       proc.setString(3, eac076);
/*  99 */       proc.setString(4, eac078);
/* 100 */       proc.setString(5, eac077);
/* 101 */       proc.setString(6, eac070);
/* 102 */       proc.setDate(7, new Date(date.getTime()));
/* 103 */       proc.setString(8, aae011);
/* 104 */       proc.setLong(9, flag.longValue());
/* 105 */       proc.registerOutParameter(10, 12);
/* 106 */       proc.registerOutParameter(11, 4);
/* 107 */       proc.registerOutParameter(12, 12);
/* 108 */       proc.execute();
/* 109 */       Integer retcode = Integer.valueOf(proc.getInt(11));
/* 110 */       akc021 = proc.getString(10);
/* 111 */       if (retcode.intValue() < 0) {
/* 112 */         throw new AppException(proc.getString(12));
/*     */       }
/* 114 */     } catch (Exception e) {
/* 115 */       throw (AppException)e;
/*     */     } finally {
/* 117 */       if (proc != null) {
/* 118 */         proc.close();
/*     */       }
/*     */     } 
/* 121 */     return akc021;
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
/*     */   public static String getMedRetiredMgmtFor(String aac001, String type, String eac076, String eac078, String eac077, String eac070, Date date, String aae011) throws Exception, AppException {
/*     */     String akc021;
/* 140 */     Connection conn = HBUtil.getHBSession().connection();
/* 141 */     CallableStatement proc = null;
/*     */ 
/*     */     
/*     */     try {
/* 145 */       proc = conn
/* 146 */         .prepareCall("{ call SIM_MEDICARE.P_MedRetiredMgmtFor(?,?,?,?,?,?,?,?,?,?,?) }");
/* 147 */       proc.setString(1, aac001);
/*     */       
/* 149 */       proc.setString(2, type);
/* 150 */       proc.setString(3, eac076);
/* 151 */       proc.setString(4, eac078);
/* 152 */       proc.setString(5, eac077);
/* 153 */       proc.setString(6, eac070);
/* 154 */       proc.setDate(7, new Date(date.getTime()));
/* 155 */       proc.setString(8, aae011);
/*     */       
/* 157 */       proc.registerOutParameter(9, 12);
/* 158 */       proc.registerOutParameter(10, 4);
/* 159 */       proc.registerOutParameter(11, 12);
/* 160 */       proc.execute();
/* 161 */       Integer retcode = Integer.valueOf(proc.getInt(10));
/* 162 */       akc021 = proc.getString(9);
/* 163 */       if (retcode.intValue() < 0) {
/* 164 */         throw new AppException(proc.getString(11));
/*     */       }
/* 166 */     } catch (Exception e) {
/* 167 */       throw (AppException)e;
/*     */     } finally {
/* 169 */       if (proc != null) {
/* 170 */         proc.close();
/*     */       }
/*     */     } 
/* 173 */     return akc021;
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
/*     */   public static String getPerMedType(Long aac001) throws AppException {
/* 190 */     return getQualification(aac001, HBUtil.getSysdate()).get(Integer.valueOf(2)).toString();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String getPerMedType1(Long aac001) throws AppException {
/*     */     try {
/* 201 */       Connection conn = HBUtil.getHBSession().connection();
/* 202 */       CallableStatement proc = conn
/* 203 */         .prepareCall("{ call SIM_MEDICARE.P_GetCityQualification(?,?,?,?,?,?) }");
/* 204 */       proc.setLong(1, aac001.longValue());
/* 205 */       proc.setDate(2, new Date(HBUtil.getSysdate().getTime()));
/* 206 */       proc.registerOutParameter(3, 12);
/* 207 */       proc.registerOutParameter(4, 12);
/* 208 */       proc.registerOutParameter(5, 12);
/* 209 */       proc.registerOutParameter(6, 4);
/* 210 */       proc.execute();
/* 211 */       String akc021 = proc.getString(4);
/* 212 */       Integer retcode = Integer.valueOf(proc.getInt(6));
/* 213 */       if (retcode.intValue() < 0) {
/* 214 */         throw new AppException(proc.getString(5));
/*     */       }
/* 216 */       return akc021;
/* 217 */     } catch (Exception e) {
/* 218 */       if (e instanceof AppException) {
/* 219 */         throw (AppException)e;
/*     */       }
/* 221 */       throw new AppException("鑾峰彇浜哄憳鍖讳繚寰呴亣绫诲埆澶辫触", e);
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
/*     */ 
/*     */   
/*     */   public static HashMap getQualification(Long aac001, Date date) throws AppException {
/*     */     try {
/* 237 */       HashMap<Object, Object> hashMap = new HashMap<Object, Object>();
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 242 */       Connection conn = HBUtil.getHBSession().connection();
/* 243 */       CallableStatement proc = conn.prepareCall("{ call SIM_MEDPUBLIC.P_GetQualification(?,?,?,?,?,?,?) }");
/* 244 */       proc.setLong(1, aac001.longValue());
/* 245 */       proc.setDate(2, new Date(date.getTime()));
/* 246 */       proc.registerOutParameter(3, 12);
/* 247 */       proc.registerOutParameter(4, 12);
/* 248 */       proc.registerOutParameter(5, 12);
/* 249 */       proc.registerOutParameter(6, 12);
/* 250 */       proc.registerOutParameter(7, 4);
/* 251 */       proc.execute();
/* 252 */       String aae140 = proc.getString(3);
/* 253 */       String eae020 = proc.getString(4);
/* 254 */       String akc021 = proc.getString(5);
/* 255 */       Integer retcode = Integer.valueOf(proc.getInt(7));
/* 256 */       if (retcode.intValue() < 0) {
/* 257 */         throw new AppException(proc.getString(6));
/*     */       }
/* 259 */       hashMap.put(Integer.valueOf(1), eae020);
/* 260 */       hashMap.put(Integer.valueOf(2), akc021);
/* 261 */       hashMap.put(Integer.valueOf(3), aae140);
/* 262 */       return hashMap;
/* 263 */     } catch (Exception e) {
/* 264 */       if (e instanceof AppException) {
/* 265 */         throw (AppException)e;
/*     */       }
/* 267 */       throw new AppException("鑾峰彇浜哄憳鍖讳繚寰呴亣绫诲埆澶辫触", e);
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static HashMap getQualification1(Long aac001, Date date) throws AppException {
/*     */     try {
/* 296 */       HashMap<Object, Object> hashMap = new HashMap<Object, Object>();
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 301 */       Connection conn = HBUtil.getHBSession().connection();
/* 302 */       CallableStatement proc = conn
/* 303 */         .prepareCall("{ call SIM_MEDPUBLIC.P_GetQualification(?,?,?,?,?,?,?) }");
/* 304 */       proc.setLong(1, aac001.longValue());
/* 305 */       proc.setDate(2, new Date(date.getTime()));
/* 306 */       proc.registerOutParameter(3, 12);
/* 307 */       proc.registerOutParameter(4, 12);
/* 308 */       proc.registerOutParameter(5, 12);
/* 309 */       proc.registerOutParameter(6, 12);
/* 310 */       proc.registerOutParameter(7, 4);
/* 311 */       proc.execute();
/* 312 */       String aae140 = proc.getString(3);
/* 313 */       String eae020 = proc.getString(4);
/* 314 */       String akc021 = proc.getString(5);
/* 315 */       Integer retcode = Integer.valueOf(proc.getInt(7));
/* 316 */       if (retcode.intValue() < 0) {
/* 317 */         throw new AppException(proc.getString(6));
/*     */       }
/* 319 */       hashMap.put(Integer.valueOf(1), aae140);
/* 320 */       hashMap.put(Integer.valueOf(2), eae020);
/* 321 */       hashMap.put(Integer.valueOf(3), akc021);
/*     */       
/* 323 */       return hashMap;
/* 324 */     } catch (Exception e) {
/* 325 */       if (e instanceof AppException) {
/* 326 */         throw (AppException)e;
/*     */       }
/* 328 */       throw new AppException("鑾峰彇浜哄憳鍖讳繚寰呴亣绫诲埆澶辫触", e);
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
/*     */ 
/*     */   
/*     */   public static HashMap checkqualification(Long aac001, String eae020, Date date) throws AppException {
/*     */     try {
/* 344 */       HashMap<Object, Object> hashMap = new HashMap<Object, Object>();
/*     */ 
/*     */ 
/*     */       
/* 348 */       Connection conn = HBUtil.getHBSession().connection();
/* 349 */       CallableStatement proc = conn
/* 350 */         .prepareCall("{ call SIM_MEDICARE.P_Checkqualification(?,?,?,?,?) }");
/* 351 */       proc.setLong(1, aac001.longValue());
/* 352 */       proc.setString(2, eae020);
/* 353 */       proc.setDate(3, new Date(date.getTime()));
/* 354 */       proc.registerOutParameter(4, 4);
/* 355 */       proc.registerOutParameter(5, 12);
/* 356 */       proc.execute();
/*     */       
/* 358 */       Integer retcode = Integer.valueOf(proc.getInt(4));
/* 359 */       if (retcode.intValue() < 0) {
/* 360 */         throw new AppException(proc.getString(5));
/*     */       }
/* 362 */       hashMap.put(Integer.valueOf(1), retcode);
/*     */       
/* 364 */       return hashMap;
/* 365 */     } catch (Exception e) {
/* 366 */       if (e instanceof AppException) {
/* 367 */         throw (AppException)e;
/*     */       }
/* 369 */       throw new AppException("鑾峰彇浜哄憳鍖讳繚寰呴亣绫诲埆澶辫触", e);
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void changeMedType(Long aac001, String akc021, String akc021_new, Long aae030) throws AppException {
/* 396 */     HBSession sess = HBUtil.getHBSession();
/* 397 */     Query query = sess
/* 398 */       .createQuery(" from Kc51 where aac001 =:aac001 and akc021 =:akc021 and eae020='20' and (aae031 is null or aae031='')");
/*     */     
/* 400 */     query.setLong("aac001", aac001.longValue());
/* 401 */     query.setString("akc021", akc021);
/*     */     
/* 403 */     List<Kc51> list = query.list();
/* 404 */     if (list == null || list.isEmpty()) {
/* 405 */       throw new AppException("鍙栦汉鍛樺尰鐤椾汉鍛樼被鍒彉鏇村墠璁板綍澶辫触锛?);
/*     */     }
/* 407 */     for (int i = 0; i < list.size(); i++) {
/* 408 */       Kc51 kc511 = list.get(i);
/* 409 */       kc511.setAae031(aae030);
/* 410 */       kc511.setAae011(
/* 411 */           SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 412 */       kc511.setAae036(HBUtil.getSysdate());
/* 413 */       sess.update(kc511);
/*     */     } 
/* 415 */     Kc51 kc51 = new Kc51();
/* 416 */     kc51.setEkz004(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EKZ004"))));
/* 417 */     kc51.setAac001(aac001);
/* 418 */     kc51.setAkc021(akc021_new);
/* 419 */     kc51.setEae020("20");
/* 420 */     kc51.setAae030(aae030);
/* 421 */     kc51.setAae100("1");
/* 422 */     kc51.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 423 */     kc51.setAae036(HBUtil.getSysdate());
/*     */     
/* 425 */     sess.save(kc51);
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
/*     */   public static void endTreatDate(Long aac001, String aae140, Long aae031) throws AppException {
/* 440 */     HBSession sess = HBUtil.getHBSession();
/* 441 */     Query query = sess
/* 442 */       .createQuery(" from Kc51 where aac001 =:aac001 and aae140 =:aae140  and (aae031 is null or aae031='') order by aae030 desc");
/*     */     
/* 444 */     query.setLong("aac001", aac001.longValue());
/* 445 */     query.setString("aae140", aae140);
/* 446 */     List<Kc51> list = query.list();
/* 447 */     if (list.size() == 0) {
/* 448 */       throw new AppException("娌℃壘鍒板尰淇濆緟閬囦韩鍙楁棩鏈熺浉鍏宠褰曪紒");
/*     */     }
/* 450 */     Kc51 kc51 = list.get(0);
/* 451 */     kc51.setAae031(aae031);
/* 452 */     sess.update(kc51);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Boolean isInHospitalInfo(Long aac001) {
/* 462 */     Kci2 kci2 = new Kci2();
/* 463 */     HBSession session = HBUtil.getHBSession();
/* 464 */     Query query = session
/* 465 */       .createQuery(" from Kci2 where aka130 = '21' and aac001 =:aac001");
/* 466 */     query.setLong("aac001", aac001.longValue());
/* 467 */     kci2 = (Kci2)query.uniqueResult();
/* 468 */     if (kci2 == null) {
/* 469 */       return Boolean.valueOf(true);
/*     */     }
/* 471 */     return Boolean.valueOf(false);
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
/*     */   public static Long getMedND(Long sysdate) throws AppException {
/* 483 */     Long aae001 = null;
/* 484 */     HBSession session = HBUtil.getHBSession();
/* 485 */     String sql = "from Aa03 a where a.eaa024 ='20' and a.aae041 <=substr(" + sysdate + ",1,6) and a.aae042 >=substr(" + sysdate + ",1,6)";
/* 486 */     Query query = session.createQuery(sql);
/* 487 */     List<Aa03> list = query.list();
/* 488 */     if (list.size() > 0) {
/* 489 */       Aa03 aa03 = list.get(0);
/* 490 */       aae001 = aa03.getAae001();
/*     */     } else {
/* 492 */       throw new AppException("娌℃壘鍒板尰淇濆勾搴︾浉鍏宠褰曪紒");
/*     */     } 
/* 494 */     return aae001;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String getMedTsryNztx(Long aac001, Long dateLong) throws AppException {
/* 505 */     HBSession session = HBUtil.getHBSession();
/* 506 */     String sql = "from Kcl9 a where a.eka019='33' and a.aac001 = " + aac001 + " and a.aae001=" + getMedND(dateLong);
/* 507 */     Query query = session.createQuery(sql);
/* 508 */     List<Kcl9> list = query.list();
/* 509 */     if (list.size() > 0) {
/* 510 */       return "1";
/*     */     }
/* 512 */     return "0";
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\common\bs\MedicalCommonBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
