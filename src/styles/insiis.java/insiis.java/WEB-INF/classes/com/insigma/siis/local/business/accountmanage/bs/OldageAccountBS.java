/*     */ package WEB.com.insigma.siis.local.business.accountmanage.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.AccoutPublicBS;
/*     */ import com.insigma.siis.local.business.accountmanage.entity.Ic02;
/*     */ import com.insigma.siis.local.business.accountmanage.entity.Ic50;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ArchiveQueryDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.ArchivesCommonBS;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.Date;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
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
/*     */ public class OldageAccountBS
/*     */   extends BSSupport
/*     */ {
/*     */   public static void initOldageAccount(Long aac001, Long aaz159, String aaa119, String aac050) throws AppException {
/*  47 */     HBSession sess = HBUtil.getHBSession();
/*  48 */     Query query = sess.createQuery("select count(*) from Ic50 where aaz159=:aaz159 and aaa119=:aaa119");
/*  49 */     query.setLong("aaz159", aaz159.longValue());
/*  50 */     query.setString("aaa119", aaa119);
/*  51 */     if (Long.valueOf(query.uniqueResult().toString()).longValue() > 0L)
/*     */       return; 
/*  53 */     Ic50 ic50 = new Ic50();
/*  54 */     SysCal sysCal = new SysCal();
/*  55 */     ic50.setAaz116(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ116"))));
/*     */     
/*  57 */     ic50.setAaa119(aaa119);
/*  58 */     ic50.setAac001(aac001);
/*  59 */     ic50.setAae100("1");
/*  60 */     ic50.setAae206(sysCal.getOpym());
/*  61 */     ic50.setAae237(DateUtil.sysDateToNum());
/*  62 */     ic50.setAae238(Double.valueOf("0"));
/*     */     
/*  64 */     ic50.setAae240(Double.valueOf("0"));
/*  65 */     ic50.setAaz159(aaz159);
/*     */ 
/*     */     
/*  68 */     ic50.setEac047(Long.valueOf("0"));
/*     */     
/*  70 */     sess.save(ic50);
/*  71 */     sess.flush();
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
/*     */   public static void accountBalanceacCrual(Long aaz159, Long aae001, String aaa119, Long eac038, String eac040, Long aac001) throws AppException {
/*     */     try {
/*  86 */       HBSession sess = HBUtil.getHBSession();
/*  87 */       sess.flush();
/*  88 */       CallableStatement proc = sess.connection().prepareCall("{ call SBP_ACCOUNT.p_Calculatepsaccountpri(?,?,?,?,?) }");
/*  89 */       proc.setLong(1, aaz159.longValue());
/*  90 */       proc.setLong(2, eac038.longValue());
/*  91 */       proc.setString(3, eac040);
/*  92 */       proc.registerOutParameter(4, 4);
/*  93 */       proc.registerOutParameter(5, 12);
/*  94 */       proc.execute();
/*  95 */       if (proc.getInt(4) < 0) {
/*  96 */         throw new AppException("鍏昏€佸勾搴﹁处鎴风粨鎭け璐?" + proc.getString(5));
/*     */       }
/*  98 */       if (proc != null) {
/*  99 */         proc.close();
/*     */       }
/* 101 */     } catch (Exception e) {
/* 102 */       if (e instanceof AppException) {
/* 103 */         throw (AppException)e;
/*     */       }
/* 105 */       throw new AppException("鍏昏€佸勾搴﹁处鎴风粨鎭け璐?", e);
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
/*     */   public static ArchiveQueryDTO getAccountBalanceacCrual(Long aaz159, Long aae001, String aaa119, Long eac038, String eac040, Long aac001) throws AppException {
/*     */     try {
/* 122 */       HBSession sess = HBUtil.getHBSession();
/* 123 */       sess.flush();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 138 */       ArchiveQueryDTO archiveQueryDTO = new ArchiveQueryDTO();
/* 139 */       CommonQueryBS query_ic02 = new CommonQueryBS();
/* 140 */       query_ic02.setConnection(sess.connection());
/* 141 */       query_ic02.setQuerySQL("select t.aaa119,t.aae001,t.aae253+t.aae256+t.aae254+t.aae257 as lastYearMoney,t.aae254+t.aae257 as lastYearPersonMoney,t.aae259+t.aae260 as lastYearAccrual,t.aae260 as lastYearPersonAccrual,t.aic080+t.eac012 as payBase,t.aic079+t.eac013+t.eac020 as payMonths,t.aae262+t.aae264+t.eac033+t.eac017+t.eac021+t.eac022 as thisYearMoney,t.aae264+t.eac017+t.eac022 as thisYearPersonMoney,t.aae263+t.aae265+t.eac034+t.eac018+t.eac023+t.eac024 as thisYearAccrual,t.aae265+t.eac018+t.eac024 as thisYearPersonAccrual,t.eac027+t.eac029+t.eac028+t.eac030 as laterYearMoney,t.eac028+t.eac030 as laterYearPersonMoney,t.eia001 as eia001,t.eac038 as eac038,t.eic209,t.eic208,t.eac058,(t.aic079+t.eac013) as aic079,t.aic042,t.eac020 from Ic02 t where t.aac001=" + 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 148 */           aac001 + " and t.aae001=" + aae001 + " and t.aaz159=" + aaz159 + " order by aae001 desc ");
/*     */       
/* 150 */       Vector<?> vector_ic02 = query_ic02.query();
/* 151 */       Iterator<?> iterator_ic02 = vector_ic02.iterator();
/*     */       
/* 153 */       archiveQueryDTO.getClass(); ArchiveQueryDTO.ArchiveQueryOrgAccountPara p = new ArchiveQueryDTO.ArchiveQueryOrgAccountPara(archiveQueryDTO);
/* 154 */       archiveQueryDTO.getClass(); ArchiveQueryDTO.ArchiveQueryOrgAccountPara2 p2 = new ArchiveQueryDTO.ArchiveQueryOrgAccountPara2(archiveQueryDTO);
/* 155 */       AccoutPublicBS bs = new AccoutPublicBS();
/* 156 */       Long aae200 = bs.getLikePayForMonths(aaz159);
/* 157 */       if (iterator_ic02.hasNext()) {
/* 158 */         HashMap obj = (HashMap)iterator_ic02.next();
/* 159 */         CopyIgnoreProperty.copyHashMap(obj, p2);
/* 160 */         p2.setAae200(aae200);
/*     */       } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 183 */       String sql3 = "select nvl(sum(eac003),0) eac003 from ic53 t where t.aac001=" + aac001 + " and substr(aae003,1,4) <= 1997 and t.aaa097='001'";
/* 184 */       List<HashMap> hpLst = ArchivesCommonBS.getQueryInfoByManulSQL(sql3);
/* 185 */       if (hpLst.size() > 0) {
/* 186 */         HashMap hp = hpLst.get(0);
/* 187 */         if (hp.get("eac003") != null) {
/* 188 */           p2.setTzqzhys(Long.valueOf(hp.get("eac003").toString()));
/*     */         } else {
/* 190 */           p2.setTzqzhys(Long.valueOf(0L));
/*     */         } 
/*     */       } else {
/* 193 */         p2.setTzqzhys(Long.valueOf(0L));
/*     */       } 
/* 195 */       archiveQueryDTO.setArchiveQueryOrgAccountPara(p);
/* 196 */       archiveQueryDTO.setArchiveQueryOrgAccountPara2(p2);
/* 197 */       return archiveQueryDTO;
/* 198 */     } catch (Exception e) {
/* 199 */       if (e instanceof AppException) {
/* 200 */         throw (AppException)e;
/*     */       }
/* 202 */       throw new AppException("鍏昏€佸勾搴﹁处鎴风粨鎭け璐?", e);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long getEac003FromIc13(Long aac001) throws AppException {
/* 213 */     HBSession sess = HBUtil.getHBSession();
/* 214 */     Query query = sess.createQuery("select sum(i.eac003) from Ic13 i where i.id.aac001=:aac001 and i.id.aae001<=1997");
/* 215 */     query.setLong("aac001", aac001.longValue());
/* 216 */     Object obj = query.iterate().next();
/* 217 */     if (obj != null) {
/* 218 */       return (Long)obj;
/*     */     }
/* 220 */     return Long.valueOf(0L);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long getIc02Query(Long aac001, Long aaz159) throws AppException {
/* 231 */     HBSession sess = HBUtil.getHBSession();
/* 232 */     Query query = sess.createQuery(" from Ic02  where aac001=:aac001 and aae001=1998 and aaz159=:aaz159");
/* 233 */     query.setLong("aac001", aac001.longValue());
/* 234 */     query.setLong("aaz159", aaz159.longValue());
/* 235 */     List<Ic02> ic02Lst = query.list();
/* 236 */     if (ic02Lst != null && !ic02Lst.isEmpty()) {
/* 237 */       return ((Ic02)ic02Lst.get(0)).getAic042();
/*     */     }
/* 239 */     return Long.valueOf(0L);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void calculatertOldAgeAccount(Long aaz159, Long eac038, String eac040) throws AppException {
/*     */     try {
/* 251 */       HBSession sess = HBUtil.getHBSession();
/* 252 */       sess.flush();
/* 253 */       CallableStatement proc = sess.connection().prepareCall("{ call SBP_ACCOUNT.p_Calculatertaccount(?,?,?,?,?) }");
/* 254 */       proc.setLong(1, aaz159.longValue());
/* 255 */       proc.setLong(2, eac038.longValue());
/* 256 */       proc.setString(3, eac040);
/* 257 */       proc.registerOutParameter(4, 4);
/* 258 */       proc.registerOutParameter(5, 12);
/* 259 */       proc.execute();
/* 260 */       if (proc.getInt(4) < 0) {
/* 261 */         throw new AppException("鍏昏€侀€€浼戣处鎴风粨鎭け璐?" + proc.getString(5));
/*     */       }
/* 263 */       if (proc != null) {
/* 264 */         proc.close();
/*     */       }
/* 266 */     } catch (Exception e) {
/* 267 */       if (e instanceof AppException) {
/* 268 */         throw (AppException)e;
/*     */       }
/* 270 */       throw new AppException("鍏昏€侀€€浼戣处鎴风粨鎭け璐?", e);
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
/*     */   public static void calculatertAccount(Long aaz159, Long eac038, String eac040) throws AppException {
/*     */     try {
/* 283 */       HBSession sess = HBUtil.getHBSession();
/* 284 */       sess.flush();
/* 285 */       CallableStatement proc = sess.connection().prepareCall("{ call SBP_ACCOUNT.p_Calculatepsaccountpri(?,?,?,?,?) }");
/* 286 */       proc.setLong(1, aaz159.longValue());
/* 287 */       proc.setLong(2, eac038.longValue());
/* 288 */       proc.setString(3, eac040);
/* 289 */       proc.registerOutParameter(4, 4);
/* 290 */       proc.registerOutParameter(5, 12);
/* 291 */       proc.execute();
/* 292 */       if (proc.getInt(4) < 0) {
/* 293 */         throw new AppException("鍏昏€侀€€浼戣处鎴风粨鎭け璐?" + proc.getString(5));
/*     */       }
/* 295 */       if (proc != null) {
/* 296 */         proc.close();
/*     */       }
/* 298 */     } catch (Exception e) {
/* 299 */       if (e instanceof AppException) {
/* 300 */         throw (AppException)e;
/*     */       }
/* 302 */       throw new AppException("鍏昏€侀€€浼戣处鎴风粨鎭け璐?", e);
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
/*     */   public static void transactOldAgeTransferAccount(String aaa119, String aaa097, Long aaz159, Double aae058, Long aae003, String aaa121, Long eaz058, Double aae021, Double aae023, Long aaz223, Long aaz308) throws AppException {
/*     */     try {
/* 324 */       HBSession sess = HBUtil.getHBSession();
/* 325 */       sess.flush();
/* 326 */       CallableStatement proc = sess.connection().prepareCall("{ call SBP_ACCOUNT.p_Transferaccount(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?) }");
/* 327 */       proc.setString(1, aaa119);
/* 328 */       proc.setString(2, aaa097);
/* 329 */       proc.setLong(3, aaz159.longValue());
/* 330 */       proc.setDouble(4, aae058.doubleValue());
/* 331 */       proc.setLong(5, aae003.longValue());
/* 332 */       proc.setString(6, aaa121);
/* 333 */       proc.setLong(7, eaz058.longValue());
/* 334 */       proc.setDouble(8, aae021.doubleValue());
/* 335 */       proc.setDouble(9, aae023.doubleValue());
/* 336 */       proc.setLong(10, aaz223.longValue());
/* 337 */       proc.setLong(11, aaz308.longValue());
/* 338 */       proc.setString(12, SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 339 */       proc.setDate(13, new Date(HBUtil.getSysdate().getTime()));
/* 340 */       proc.registerOutParameter(14, 4);
/* 341 */       proc.registerOutParameter(15, 12);
/* 342 */       proc.execute();
/* 343 */       if (proc.getInt(14) < 0) {
/* 344 */         throw new AppException("鍏昏€佸笎鎴疯浆鍏ュ叆璐﹀け璐?" + proc.getString(15));
/*     */       }
/* 346 */       if (proc != null) {
/* 347 */         proc.close();
/*     */       }
/* 349 */     } catch (Exception e) {
/* 350 */       if (e instanceof AppException) {
/* 351 */         throw (AppException)e;
/*     */       }
/* 353 */       throw new AppException("鍏昏€佸笎鎴疯浆鍏ュ叆璐﹀け璐?", e);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void yearAccountCarryForward(Long aae002, String aae140) throws AppException {
/*     */     try {
/* 365 */       HBSession sess = HBUtil.getHBSession();
/* 366 */       sess.flush();
/* 367 */       CallableStatement proc = sess.connection().prepareCall("{ call SBP_ACCOUNT.p_Yearaccountcarryforward(?,?,?,?) }");
/* 368 */       proc.setLong(1, aae002.longValue());
/* 369 */       proc.setString(2, aae140);
/* 370 */       proc.registerOutParameter(3, 4);
/* 371 */       proc.registerOutParameter(4, 12);
/* 372 */       proc.execute();
/* 373 */       if (proc.getInt(3) < 0) {
/* 374 */         throw new AppException("鍏昏€佸笎鎴峰勾搴︾粨杞け璐?" + proc.getString(4));
/*     */       }
/* 376 */       if (proc != null) {
/* 377 */         proc.close();
/*     */       }
/* 379 */     } catch (Exception e) {
/* 380 */       if (e instanceof AppException) {
/* 381 */         throw (AppException)e;
/*     */       }
/* 383 */       throw new AppException("鍏昏€佸笎鎴峰勾搴︾粨杞け璐?", e);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void yearRetireAccCarryForward(Long aae002, String aae140) throws AppException {
/*     */     try {
/* 395 */       HBSession sess = HBUtil.getHBSession();
/* 396 */       sess.flush();
/* 397 */       CallableStatement proc = sess.connection().prepareCall("{ call SBP_ACCOUNT.p_Yearretireacccarryforward(?,?,?,?) }");
/* 398 */       proc.setLong(1, aae002.longValue());
/* 399 */       proc.setString(2, aae140);
/* 400 */       proc.registerOutParameter(3, 4);
/* 401 */       proc.registerOutParameter(4, 12);
/* 402 */       proc.execute();
/* 403 */       if (proc.getInt(3) < 0) {
/* 404 */         throw new AppException("閫€浼戜汉鍛樺吇鑰佸笎鎴峰勾搴︾粨杞け璐?" + proc.getString(4));
/*     */       }
/* 406 */       if (proc != null) {
/* 407 */         proc.close();
/*     */       }
/* 409 */     } catch (Exception e) {
/* 410 */       if (e instanceof AppException) {
/* 411 */         throw (AppException)e;
/*     */       }
/* 413 */       throw new AppException("閫€浼戜汉鍛樺吇鑰佸笎鎴峰勾搴︾粨杞け璐?", e);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void deleteAccountByAaz159(Long aaz159) throws AppException {
/* 424 */     HBSession sess = HBUtil.getHBSession();
/* 425 */     Query query = sess.createQuery("from Ic02 i where i.aaz159=:aaz159");
/* 426 */     query.setLong("aaz159", aaz159.longValue());
/* 427 */     List<Ic02> ic02Lst = query.list();
/* 428 */     for (int i = 0; i < ic02Lst.size(); i++) {
/* 429 */       Ic02 ic02 = ic02Lst.get(i);
/* 430 */       sess.delete(ic02);
/*     */     } 
/* 432 */     sess.flush();
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\accountmanage\bs\OldageAccountBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
