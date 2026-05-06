/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.common.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.cardmgmt.entity.Ac90;
/*     */ import com.insigma.siis.local.business.archivesmgmt.cardmgmt.entity.Ac90Id;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.entity.Ac58;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.entity.Kc40;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.Date;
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
/*     */ public class MedicalAccountBS
/*     */   extends BSSupport
/*     */ {
/*     */   public static void initMedicalAccount(Long aae001, Long aac001, Long aaz159, String aae140) throws AppException {
/*  37 */     HBSession sess = HBUtil.getHBSession();
/*  38 */     Query query = sess.getSession()
/*  39 */       .createQuery(" select count(*) from Ac58  where   aae100='1' and aaz159=:aaz159 and aae140=:aae140");
/*  40 */     query.setLong("aaz159", aaz159.longValue());
/*  41 */     query.setString("aae140", aae140);
/*  42 */     int year = getMedYear(new Date(HBUtil.getSysdate().getTime()));
/*     */     
/*  44 */     if (Long.valueOf(query.uniqueResult().toString()).intValue() < 1) {
/*     */       
/*  46 */       List<Ac58> t = sess.createQuery(" from Ac58 where  aae100='1' and aae140=" + aae140 + " and aac001=" + aac001 + " and aae001=" + year).list();
/*  47 */       if (t.size() > 1) {
/*  48 */         throw new AppException(" 鎵惧埌澶氭潯鍖荤枟璐︽埛");
/*     */       }
/*  50 */       if (t.size() == 1) {
/*     */ 
/*     */         
/*  53 */         Ac58 ac581 = t.get(0);
/*  54 */         ac581.setAaz159(aaz159);
/*  55 */         sess.update(ac581);
/*     */         
/*     */         return;
/*     */       } 
/*  59 */       Ac58 ac58 = new Ac58();
/*  60 */       ac58.setEkz011(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EKZ011"))));
/*  61 */       ac58.setAaz116(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ116"))));
/*  62 */       ac58.setAae140(aae140);
/*  63 */       ac58.setAae001(new Long(year));
/*  64 */       ac58.setEae020("20");
/*  65 */       ac58.setAae001(aae001);
/*  66 */       ac58.setAaz159(aaz159);
/*  67 */       ac58.setAac001(aac001);
/*  68 */       ac58.setEkb028(Double.valueOf(0.0D));
/*  69 */       ac58.setEkb029(Double.valueOf(0.0D));
/*  70 */       ac58.setEkb030(Double.valueOf(0.0D));
/*  71 */       ac58.setEkb031(Double.valueOf(0.0D));
/*  72 */       ac58.setEac005(Double.valueOf(0.0D));
/*  73 */       ac58.setEac112(Double.valueOf(0.0D));
/*  74 */       ac58.setEac043(HBUtil.getSysdate());
/*  75 */       ac58.setAae100("1");
/*  76 */       ac58.setAae013("寤虹珛璐︽埛");
/*     */       
/*  78 */       sess.save(ac58);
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
/*     */   public static void initMeAccuInfo(Long aae001, Long aac001, Long aaz159, String ezd001) throws AppException {
/*  95 */     HBSession sess = HBUtil.getHBSession();
/*  96 */     String flag = "0";
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 102 */     if ("20".equals(ezd001) || "24".equals(ezd001)) {
/*     */       
/* 104 */       Query query = sess.getSession()
/* 105 */         .createQuery(" select count(*) from Kc40 a where a.aac001=:aac001 and a.aaz159=:aaz159 and a.aae001=:aae001 and a.eae020 in ('20','24')");
/* 106 */       query.setLong("aac001", aac001.longValue());
/* 107 */       query.setLong("aaz159", aaz159.longValue());
/* 108 */       query.setLong("aae001", aae001.longValue());
/* 109 */       long l = ((Long)query.uniqueResult()).longValue();
/* 110 */       if (l > 0L) {
/* 111 */         flag = "1";
/* 112 */         List<Kc40> kc40List = sess.createQuery("from Kc40 a where a.aac001='" + aac001 + "'  and a.aae001='" + aae001 + "' and a.eae020 in ('20','24')").list();
/* 113 */         if (kc40List.size() > 1) {
/* 114 */           throw new AppException("鍖讳繚绱淇℃伅鍑虹幇澶氭潯锛岃鑱旂郴绠＄悊鍛樺鐞嗭紒");
/*     */         }
/*     */       } else {
/* 117 */         Query query1 = sess.getSession()
/* 118 */           .createQuery(" select count(*) from Kc40 a where a.aac001=:aac001  and a.aae001=:aae001 and a.eae020 in ('20','24')");
/* 119 */         query1.setLong("aac001", aac001.longValue());
/* 120 */         query1.setLong("aae001", aae001.longValue());
/* 121 */         long s = ((Long)query1.uniqueResult()).longValue();
/* 122 */         if (s > 0L)
/*     */         {
/* 124 */           flag = "1";
/* 125 */           List<Kc40> kc40List = sess.createQuery("from Kc40 a where a.aac001='" + aac001 + "'  and a.aae001='" + aae001 + "' and a.eae020 in ('20','24')").list();
/* 126 */           if (kc40List.size() > 1) {
/* 127 */             throw new AppException("鍖讳繚绱淇℃伅鍑虹幇澶氭潯锛岃鑱旂郴绠＄悊鍛樺鐞嗭紒");
/*     */           }
/* 129 */           Kc40 kc40 = kc40List.get(0);
/* 130 */           kc40.setAaz159(aaz159);
/* 131 */           sess.update(kc40);
/*     */         }
/*     */       
/*     */       } 
/* 135 */     } else if ("29".equals(ezd001)) {
/* 136 */       Query query = sess.getSession()
/* 137 */         .createQuery(" select count(*) from Kc40 a where a.aac001=:aac001 and a.aaz159=:aaz159 and a.aae001=:aae001 and a.eae020=:eae020");
/* 138 */       query.setLong("aac001", aac001.longValue());
/* 139 */       query.setLong("aaz159", aaz159.longValue());
/* 140 */       query.setLong("aae001", aae001.longValue());
/* 141 */       query.setString("eae020", ezd001);
/* 142 */       long l = ((Long)query.uniqueResult()).longValue();
/* 143 */       if (l > 0L) {
/* 144 */         flag = "1";
/*     */       }
/*     */     } 
/* 147 */     if (flag.equals("0")) {
/*     */       
/* 149 */       Kc40 kc40 = new Kc40();
/* 150 */       kc40.setAaz193(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ193"))));
/* 151 */       kc40.setAaz159(aaz159);
/* 152 */       kc40.setAae001(aae001);
/* 153 */       kc40.setAac001(aac001);
/* 154 */       kc40.setEae020(ezd001);
/* 155 */       kc40.setAkc199(new Long(0L));
/* 156 */       kc40.setAke091(new Double(0.0D));
/* 157 */       kc40.setEkc099(new Double(0.0D));
/* 158 */       kc40.setEkc100(new Double(0.0D));
/* 159 */       kc40.setEkc101(new Double(0.0D));
/* 160 */       kc40.setEkc102(new Double(0.0D));
/* 161 */       kc40.setEkc105(new Double(0.0D));
/* 162 */       kc40.setEkc103(new Double(0.0D));
/* 163 */       kc40.setEkc104(new Double(0.0D));
/* 164 */       kc40.setEkc200(new Double(0.0D));
/* 165 */       kc40.setEkc201(new Double(0.0D));
/* 166 */       kc40.setEkc202(new Double(0.0D));
/* 167 */       kc40.setEkc203(new Double(0.0D));
/* 168 */       kc40.setEkc204(new Double(0.0D));
/* 169 */       kc40.setAke092(new Double(0.0D));
/* 170 */       kc40.setEkb001(new Double(0.0D));
/* 171 */       kc40.setEkb002(new Double(0.0D));
/* 172 */       kc40.setEkb003(new Double(0.0D));
/* 173 */       kc40.setEkb004(new Double(0.0D));
/* 174 */       kc40.setEkb005(new Double(0.0D));
/* 175 */       kc40.setEkb007(new Double(0.0D));
/* 176 */       kc40.setEkb008(new Double(0.0D));
/* 177 */       kc40.setAkc200(new Long(0L));
/* 178 */       kc40.setEkc098(new Long(0L));
/* 179 */       kc40.setEkc097(new Long(0L));
/* 180 */       kc40.setEkc095(new Double(0.0D));
/* 181 */       kc40.setEac003(new Long(0L));
/* 182 */       kc40.setEkc096(new Double(0.0D));
/* 183 */       kc40.setEkc094(new Double(0.0D));
/* 184 */       sess.save(kc40);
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Long getCollectMonths(Long aac001, Long aaz159) throws AppException {
/* 237 */     HBSession session = HBUtil.getHBSession();
/* 238 */     Query query = session.createQuery("select sum(b.eac003) from Ac43 a, Ac52 b where a.aaz223=b.aaz223 and a.aac001=:aac001 and a.aaz159=:aaz159 and a.aae140='20' and b.eac074<>'0'");
/*     */     
/* 240 */     query.setLong("aac001", aac001.longValue());
/* 241 */     query.setLong("aaz159", aaz159.longValue());
/* 242 */     List<Long> list = query.list();
/* 243 */     return list.get(0);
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
/*     */   public static HashMap computeMedAccount(Long aac001, String eae020) throws AppException {
/*     */     try {
/* 256 */       HBSession session = HBUtil.getHBSession();
/* 257 */       CallableStatement proc = session.connection().prepareCall("{ call SIM_MEDICARE.P_ComputeMedAccount(?,?,?,?,?,?,?) }");
/* 258 */       proc.setLong(1, aac001.longValue());
/* 259 */       proc.setString(2, eae020);
/* 260 */       proc.registerOutParameter(3, 8);
/* 261 */       proc.registerOutParameter(4, 8);
/* 262 */       proc.registerOutParameter(5, 8);
/* 263 */       proc.registerOutParameter(6, 4);
/* 264 */       proc.registerOutParameter(7, 12);
/* 265 */       proc.execute();
/* 266 */       if (proc.getInt(6) < 0) {
/* 267 */         throw new AppException("甯愭埛鎻愬彇閲戦璁＄畻澶辫触:" + proc.getString(7));
/*     */       }
/* 269 */       HashMap<Object, Object> hashmap = new HashMap<Object, Object>();
/* 270 */       hashmap.put("principal_d", Double.valueOf(proc.getDouble(3)));
/* 271 */       hashmap.put("principal_l", Double.valueOf(proc.getDouble(4)));
/* 272 */       hashmap.put("interest", Double.valueOf(proc.getDouble(5)));
/* 273 */       if (proc != null) {
/* 274 */         proc.close();
/*     */       }
/* 276 */       return hashmap;
/* 277 */     } catch (Exception e) {
/* 278 */       if (e instanceof AppException) {
/* 279 */         throw (AppException)e;
/*     */       }
/* 281 */       throw new AppException("甯愭埛鎻愬彇閲戦璁＄畻澶辫触!", e);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int getMedYear(Date date) throws AppException {
/*     */     try {
/* 292 */       String errmsg = "";
/* 293 */       HBSession session = HBUtil.getHBSession();
/* 294 */       CallableStatement proc = session.connection().prepareCall("{ ?=call F_Getmdyearbase(?,?) }");
/* 295 */       proc.registerOutParameter(1, 4);
/* 296 */       proc.setDate(2, date);
/* 297 */       proc.setString(3, errmsg);
/* 298 */       proc.execute();
/* 299 */       if (proc.getInt(1) < 0) {
/* 300 */         throw new AppException("鑾峰彇鍖讳繚骞村害澶辫触:" + proc.getString(3));
/*     */       }
/* 302 */       return proc.getInt(1);
/* 303 */     } catch (Exception e) {
/* 304 */       if (e instanceof AppException) {
/* 305 */         throw (AppException)e;
/*     */       }
/* 307 */       throw new AppException("鑾峰彇鍖讳繚骞村害澶辫触!", e);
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
/*     */   public static void medAccountDraw(Long aac001, String eae020, String aaa097, Double aae019, Double lx, Long aaz308) throws AppException {
/*     */     try {
/* 325 */       HBSession session = HBUtil.getHBSession();
/* 326 */       CallableStatement proc = session.connection().prepareCall("{ call SIM_MEDICARE.P_MedAccountDraw(?,?,?,?,?,?,?,?,?,?) }");
/* 327 */       proc.setLong(1, aac001.longValue());
/* 328 */       proc.setString(2, eae020);
/* 329 */       proc.setString(3, aaa097);
/* 330 */       proc.setDouble(4, aae019.doubleValue());
/* 331 */       proc.setDouble(5, lx.doubleValue());
/* 332 */       proc.setString(6, SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 333 */       proc.setDate(7, new Date(HBUtil.getSysdate().getTime()));
/* 334 */       proc.setLong(8, aaz308.longValue());
/* 335 */       proc.registerOutParameter(9, 4);
/* 336 */       proc.registerOutParameter(10, 12);
/* 337 */       proc.execute();
/* 338 */       if (proc.getInt(9) < 0) {
/* 339 */         throw new AppException("甯愭埛涓€娆℃€ф彁鍙栨垨杞嚭澶辫触:" + proc.getString(10));
/*     */       }
/* 341 */       if (proc != null) {
/* 342 */         proc.close();
/*     */       }
/*     */       return;
/* 345 */     } catch (Exception e) {
/* 346 */       if (e instanceof AppException) {
/* 347 */         throw (AppException)e;
/*     */       }
/* 349 */       throw new AppException("鎵ц甯愭埛涓€娆℃€ф彁鍙栨垨杞嚭澶辫触!", e);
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
/*     */   public static void medAccountTransfer(Long aac001, Long aaz159, String aae140, String ezd001, String aaa097, Double aae019, Long aaz308, Long eac003) throws AppException {
/*     */     try {
/* 367 */       HBSession session = HBUtil.getHBSession();
/* 368 */       CallableStatement proc = session.connection().prepareCall("{ call SIM_MEDICARE.P_MedAccountTransfer(?,?,?,?,?,?,?,?,?,?,?,?) }");
/* 369 */       proc.setLong(1, aac001.longValue());
/* 370 */       proc.setLong(2, aaz159.longValue());
/* 371 */       proc.setString(3, aae140);
/* 372 */       proc.setString(4, ezd001);
/* 373 */       proc.setString(5, aaa097);
/* 374 */       proc.setDouble(6, aae019.doubleValue());
/* 375 */       proc.setString(7, SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 376 */       proc.setDate(8, new Date(HBUtil.getSysdate().getTime()));
/* 377 */       proc.setLong(9, aaz308.longValue());
/* 378 */       proc.setLong(10, eac003.longValue());
/* 379 */       proc.registerOutParameter(11, 4);
/* 380 */       proc.registerOutParameter(12, 12);
/* 381 */       proc.execute();
/* 382 */       if (proc.getInt(11) < 0) {
/* 383 */         throw new AppException("寮傚湴鍩洪噾杞叆銆佽处鎴峰垝鍏ュけ璐?" + proc.getString(12));
/*     */       }
/* 385 */       if (proc != null) {
/* 386 */         proc.close();
/*     */       }
/*     */       return;
/* 389 */     } catch (Exception e) {
/* 390 */       if (e instanceof AppException) {
/* 391 */         throw (AppException)e;
/*     */       }
/* 393 */       throw new AppException("鎵ц寮傚湴鍩洪噾杞叆銆佽处鎴峰垝鍏ュけ璐?", e);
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
/*     */   public static Boolean cheakAccountDraw(Long aac001, String aae140) throws AppException {
/* 408 */     String aae100 = "1";
/*     */     
/* 410 */     HBSession session = HBUtil.getHBSession();
/* 411 */     Query query = session.createQuery(" from Ac58 where aac001 =:aac001 and aae140=:aae140  and aae100 =:aae100");
/*     */     
/* 413 */     query.setLong("aac001", aac001.longValue());
/* 414 */     query.setString("aae140", aae140);
/* 415 */     query.setString("aae100", aae100);
/* 416 */     Ac58 ac58 = (Ac58)query.uniqueResult();
/* 417 */     if (ac58 == null) {
/* 418 */       return Boolean.valueOf(true);
/*     */     }
/*     */     
/* 421 */     return Boolean.valueOf(false);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Boolean cheakAc90(Long aac001) {
/* 432 */     HBSession sess = HBUtil.getHBSession();
/* 433 */     Query query = sess.createQuery(" from Ac90 a where a.id.aac001 = " + aac001);
/*     */     
/* 435 */     if (query.list().size() <= 0) {
/* 436 */       return Boolean.valueOf(false);
/*     */     }
/* 438 */     return Boolean.valueOf(true);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static List<Ac90> getAc90(Long aac001) throws AppException {
/* 449 */     HBSession sess = HBUtil.getHBSession();
/* 450 */     Query query = sess.createQuery(" from Ac90 a where  a.id.aac001 = " + aac001);
/* 451 */     if (query.list().size() <= 0) {
/* 452 */       throw new AppException("娌℃壘鍒板尰淇濆崱淇℃伅锛?);
/*     */     }
/* 454 */     return query.list();
/*     */   }
/*     */   
/*     */   public static Ac90Id getAc90Id(Long aac001) throws AppException {
/* 458 */     HBSession sess = HBUtil.getHBSession();
/* 459 */     Query query = sess.createQuery(" from Ac90Id a where  a.id.aac001 = " + aac001);
/* 460 */     if (query.list().size() <= 0) {
/* 461 */       throw new AppException("娌℃壘鍒板尰淇濆崱淇℃伅锛?);
/*     */     }
/* 463 */     Ac90Id ac90id = query.list().get(0);
/* 464 */     return ac90id;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\common\bs\MedicalAccountBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
