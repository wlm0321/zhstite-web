/*     */ package WEB.com.insigma.siis.local.business.fundcollect.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.print.PrintManager;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ab02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ab05;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ab60;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ea01;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.OrgInsureInfoDTO;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.BuildInjuryDTO;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ab06;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ab10;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.SQLException;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Date;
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
/*     */ public class BuildInjuryBS
/*     */   extends BSSupport
/*     */ {
/*     */   public void save(BuildInjuryDTO dto) throws AppException {
/*  45 */     HBSession sess = HBUtil.getHBSession();
/*  46 */     String hql = "from Ab06 a,Ae02 b where a.aaz002=b.aaz002 and a.aaz001=:aaz001 and b.aae016='0' ";
/*  47 */     Query query = sess.createQuery(hql);
/*  48 */     query.setLong("aaz001", dto.getAaz001().longValue());
/*  49 */     List list = query.list();
/*  50 */     if (list.size() > 0) {
/*  51 */       throw new AppException("璇ュ崟浣嶅瓨鍦ㄥ崟浣嶇即璐规牳瀹氭湭瀹℃牳涓氬姟!");
/*     */     }
/*  53 */     Ab06 ab06 = new Ab06();
/*  54 */     CopyIgnoreProperty.copy(dto, ab06);
/*     */     
/*  56 */     sess.save(ab06);
/*     */   }
/*     */ 
/*     */   
/*     */   public void audit(Long aaz308) throws AppException {
/*  61 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/*  63 */     String hql = "from Ab06 a where a.aaz308=:aaz308 ";
/*  64 */     Query query = sess.createQuery(hql);
/*  65 */     query.setLong("aaz308", aaz308.longValue());
/*  66 */     Ab06 ab06 = (Ab06)query.uniqueResult();
/*  67 */     if (ab06 == null) {
/*  68 */       throw new AppException("鍗曚綅缂磋垂鏍稿畾浜嬩欢!");
/*     */     }
/*  70 */     Long eaz058 = new Long(HBUtil.getSequence("SQ_EAZ058"));
/*  71 */     Long eaz035 = new Long(HBUtil.getSequence("SQ_EAZ035"));
/*     */     
/*  73 */     Ab10 ab10 = new Ab10();
/*  74 */     ab10.setAaz001(ab06.getAaz001());
/*  75 */     ab10.setEaz058(eaz058);
/*  76 */     ab10.setEaz035(eaz035);
/*  77 */     ab10.setAaa027("");
/*  78 */     ab10.setAaa121("A10022");
/*  79 */     ab10.setAab033(ab06.getAab033());
/*     */ 
/*     */     
/*  82 */     ab10.setAab119(Long.valueOf(0L));
/*  83 */     ab10.setAab120(Double.valueOf(0.0D));
/*  84 */     ab10.setAac001(Long.valueOf(0L));
/*  85 */     ab10.setEaa035("2");
/*  86 */     ab10.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  87 */     ab10.setAae036(HBUtil.getSysdate());
/*  88 */     SysCal syscal = new SysCal();
/*  89 */     Long aae002 = Long.valueOf(syscal.getOpym().longValue() + syscal.getColMode());
/*  90 */     ab10.setAae002(aae002);
/*  91 */     ab10.setAae017("0");
/*  92 */     ab10.setAae020(ab06.getAae020());
/*  93 */     ab10.setAae021(Double.valueOf(0.0D));
/*  94 */     ab10.setAae022(Double.valueOf(0.0D));
/*  95 */     ab10.setAae023(Double.valueOf(0.0D));
/*  96 */     ab10.setAae024(Double.valueOf(0.0D));
/*  97 */     ab10.setAae025(Double.valueOf(0.0D));
/*  98 */     ab10.setAae026(Double.valueOf(0.0D));
/*  99 */     ab10.setAae027(Double.valueOf(0.0D));
/* 100 */     ab10.setAae028(Double.valueOf(0.0D));
/* 101 */     ab10.setAae029(Double.valueOf(0.0D));
/*     */ 
/*     */     
/* 104 */     ab10.setAae140("30");
/* 105 */     ab10.setAaz001(ab10.getAaz001());
/* 106 */     ab10.setAae078("0");
/* 107 */     ab10.setEad001(new Long(0L));
/* 108 */     query = sess.createQuery("from Ab01 a where a.aaz001=:aaz001");
/* 109 */     query.setLong("aaz001", ab06.getAaz001().longValue());
/* 110 */     Ab01 ab01 = (Ab01)query.uniqueResult();
/* 111 */     if (ab01 != null) {
/* 112 */       ab10.setAab019(ab01.getAab019());
/* 113 */       ab10.setAab020(ab01.getAab020());
/*     */     } else {
/* 115 */       throw new AppException("鏈壘鍒板崟浣嶄俊鎭紒");
/*     */     } 
/*     */     
/* 118 */     ab10.setAaz308(ab06.getAaz308());
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 169 */     sess.save(ab10);
/* 170 */     sess.flush();
/* 171 */     atifycollectPeson(eaz035);
/* 172 */     if (ab06.getAab033().equals("3")) {
/* 173 */       PrintManager.addBillPrint("YW01010032", "", " aaz002 " + ab06.getAaz002(), true, 1);
/*     */     }
/* 175 */     else if (ab06.getAab033().equals("1")) {
/* 176 */       PrintManager.addBillPrint("YW01010044", "", "sno " + ab06.getAaz002() + " xz " + "30", true, 1);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String checkPersonInsureStateByAppointOrgAndDate(String aae140, Long aaz001, Date date) throws AppException {
/* 184 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 186 */     String falg = "9";
/* 187 */     Ab01 ab01 = (Ab01)sess.get(Ab01.class, aaz001);
/* 188 */     if (ab01 != null && 
/* 189 */       "97".equals(ab01.getAab019())) {
/* 190 */       Query query = sess.createQuery("from Ab02 a where a.aaz001=:aaz001 and aae140=:aae140 ");
/* 191 */       query.setString("aae140", aae140);
/* 192 */       query.setLong("aaz001", aaz001.longValue());
/* 193 */       List<Ab02> ab02list = query.list();
/* 194 */       if (ab02list == null || ab02list.size() == 0) {
/* 195 */         return falg = "0";
/*     */       }
/*     */       
/* 198 */       Ab05 ab05 = (Ab05)sess.get(Ab05.class, aaz001);
/* 199 */       if (ab05 == null) {
/* 200 */         return falg = "1";
/*     */       }
/*     */       
/* 203 */       Long elb001 = Long.valueOf(DateUtil.dateToString(date, "yyyyMMdd"));
/* 204 */       query = sess.createQuery("from Ab05 a where a.aaz001=:aaz001 and a.elb001<=:elb001 and a.elb002>=:elb001 ");
/* 205 */       query.setLong("elb001", elb001.longValue());
/* 206 */       query.setLong("aaz001", aaz001.longValue());
/* 207 */       List<Ab05> ab05list = query.list();
/* 208 */       if (ab05list == null || ab05list.size() == 0) {
/* 209 */         return falg = "2";
/*     */       }
/*     */       
/* 212 */       query = sess.createQuery("from Ab10 a where a.aaz001=:aaz001 ");
/* 213 */       query.setLong("aaz001", aaz001.longValue());
/* 214 */       List<Ab10> ab10list = query.list();
/* 215 */       if (ab10list != null && ab10list.size() > 0) {
/* 216 */         Ab10 ab10 = ab10list.get(0);
/* 217 */         if (!"9".equals(ab10.getAae078())) {
/* 218 */           return falg = "3";
/*     */         }
/*     */       } else {
/*     */         
/* 222 */         return falg = "4";
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 228 */     return falg;
/*     */   }
/*     */   
/*     */   public Long getAb02aaz289(Long aaz001) throws AppException {
/* 232 */     HBSession sess = HBUtil.getHBSession();
/* 233 */     Query query = sess.createQuery("from Ab02 a where a.aaz001=:aaz001 and aae140=:aae140 ");
/* 234 */     query.setString("aae140", "30");
/* 235 */     query.setLong("aaz001", aaz001.longValue());
/* 236 */     List<Ab02> ab02list = query.list();
/* 237 */     if (ab02list == null && ab02list.size() == 0)
/*     */     {
/* 239 */       throw new AppException("寤鸿宸ヤ激鏈壘鍒板緛缂磋鍒橧D锛?);
/*     */     }
/* 241 */     return ((Ab02)ab02list.get(0)).getAaz289();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean checkinjury(Long aac001, Long aaz001) throws AppException {
/* 251 */     HBSession sess = HBUtil.getHBSession();
/* 252 */     Query query = sess.createQuery("from Ab01 a where a.aaz001=:aaz001 ");
/* 253 */     query.setLong("aaz001", aaz001.longValue());
/* 254 */     List<Ab01> ab01list = query.list();
/* 255 */     if (ab01list != null && ab01list.size() > 0) {
/* 256 */       Ab01 ab01 = ab01list.get(0);
/*     */       
/* 258 */       if ("97".equals(ab01.getAab019())) {
/* 259 */         query = sess.createQuery("from Ab60 a where a.eab013=:aaz001 ");
/* 260 */         query.setLong("aaz001", aaz001.longValue());
/* 261 */         List<Ab60> ab60list = query.list();
/*     */         
/* 263 */         if (ab60list != null && ab60list.size() > 0) {
/* 264 */           Ab60 ab60 = ab60list.get(0);
/* 265 */           query = sess.createQuery("from Ac20 a where a.aaz001=:aaz001 and a.aac001=:aac001 and a.aae140='30' and a.aac031='1' ");
/* 266 */           query.setLong("aaz001", ab60.getEab012().longValue());
/* 267 */           query.setLong("aac001", aac001.longValue());
/* 268 */           List<Ac20> ac20list = query.list();
/* 269 */           if (ac20list != null && ac20list.size() > 0) {
/* 270 */             return true;
/*     */           }
/*     */         } 
/*     */       } 
/*     */     } 
/* 275 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void atifycollectPeson1(Long eaz035) throws AppException {
/* 285 */     HBSession session = HBUtil.getHBSession();
/* 286 */     CallableStatement proc = null;
/*     */     try {
/* 288 */       proc = session
/* 289 */         .connection()
/* 290 */         .prepareCall(
/* 291 */           "{ call Sbp_Fundcollect.p_Patifycollect_Peson(?,?,?,?) }");
/*     */       
/* 293 */       proc.setLong(1, eaz035.longValue());
/* 294 */       proc.setString(2, SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 295 */       proc.registerOutParameter(3, 4);
/* 296 */       proc.registerOutParameter(4, 12);
/* 297 */       proc.execute();
/* 298 */       Integer ret = Integer.valueOf(proc.getInt(3));
/* 299 */       String msg = proc.getString(4);
/* 300 */       if (ret.intValue() == -1) {
/* 301 */         throw new AppException(msg);
/*     */       }
/* 303 */       session.flush();
/* 304 */     } catch (SQLException e) {
/* 305 */       throw new AppException("涓汉缂磋垂鏍稿畾澶辫触", e);
/*     */     } finally {
/*     */       try {
/* 308 */         if (proc != null)
/* 309 */           proc.close(); 
/* 310 */       } catch (SQLException ex) {
/* 311 */         throw new AppException("", ex);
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
/*     */   
/*     */   public List<OrgInsureInfoDTO> getOrgInsureaae140(Long aaz001) throws AppException {
/* 326 */     HBSession session = HBUtil.getHBSession();
/* 327 */     Query query = session
/* 328 */       .createQuery("from Ab02 a where a.aaz001=:aaz001 and a.aab051=:aab051");
/* 329 */     query.setLong("aaz001", aaz001.longValue());
/* 330 */     query.setString("aab051", "1");
/* 331 */     List<Ab02> ab02Lst = query.list();
/* 332 */     List<OrgInsureInfoDTO> dtolst = new ArrayList<OrgInsureInfoDTO>();
/* 333 */     List<OrgInsureInfoDTO> dto2Lst = new ArrayList<OrgInsureInfoDTO>();
/*     */     
/* 335 */     Query queryAb01 = session
/* 336 */       .createQuery("from Ab01 a where a.aaz001=:aaz001");
/* 337 */     queryAb01.setLong("aaz001", aaz001.longValue());
/* 338 */     List<Ab01> ab01Lst = queryAb01.list();
/* 339 */     if (ab01Lst.size() <= 0) {
/* 340 */       throw new AppException("鏃犲崟浣嶄俊鎭?);
/*     */     }
/* 342 */     if ("97".equals(((Ab01)ab01Lst.get(0)).getAab019())) {
/* 343 */       Query queryEa01 = session
/* 344 */         .createQuery("from Ea01 a where a.aaz289=:aaz289 ");
/* 345 */       queryEa01.setLong("aaz289", ((Ab02)ab02Lst.get(0)).getAaz289().longValue());
/* 346 */       List<Ea01> ea01Lst = queryEa01.list();
/* 347 */       if (ea01Lst.size() > 0) {
/* 348 */         OrgInsureInfoDTO dto2 = new OrgInsureInfoDTO();
/* 349 */         dto2.setEaa018("1");
/* 350 */         dto2.setAaz040(new Long(((Ab02)ab02Lst.get(0)).getAaz040().longValue()));
/* 351 */         dto2.setAaz289(((Ab02)ab02Lst.get(0)).getAaz289());
/* 352 */         dto2.setAab033(((Ab02)ab02Lst.get(0)).getAab033());
/*     */         
/* 354 */         dto2.setAab051(((Ab02)ab02Lst.get(0)).getAab051());
/* 355 */         dto2.setAae140(((Ab02)ab02Lst.get(0)).getAae140());
/* 356 */         dto2Lst.add(dto2);
/*     */       } else {
/*     */         
/* 359 */         throw new AppException("鍗曚綅鏃犲弬淇濈殑闄╃");
/*     */       } 
/*     */     } else {
/* 362 */       throw new AppException("璇ュ崟浣嶆湭鍙傚姞寤鸿宸ヤ激锛?);
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 367 */     return dto2Lst;
/*     */   }
/*     */   
/*     */   private void atifycollectPeson(Long eaz035) throws AppException {
/* 371 */     HBSession session = HBUtil.getHBSession();
/* 372 */     CallableStatement proc = null;
/*     */     try {
/* 374 */       proc = session
/* 375 */         .connection()
/* 376 */         .prepareCall(
/* 377 */           "{ call Sbp_Fundcollect.p_Patifycollect_Peson(?,?,?,?) }");
/*     */       
/* 379 */       proc.setLong(1, eaz035.longValue());
/* 380 */       proc.setString(2, SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 381 */       proc.registerOutParameter(3, 4);
/* 382 */       proc.registerOutParameter(4, 12);
/* 383 */       proc.execute();
/* 384 */       Integer ret = Integer.valueOf(proc.getInt(3));
/* 385 */       String msg = proc.getString(4);
/* 386 */       if (ret.intValue() == -1) {
/* 387 */         throw new AppException(msg);
/*     */       }
/* 389 */       session.flush();
/* 390 */     } catch (SQLException e) {
/* 391 */       throw new AppException("涓汉缂磋垂鏍稿畾澶辫触", e);
/*     */     } finally {
/*     */       try {
/* 394 */         if (proc != null)
/* 395 */           proc.close(); 
/* 396 */       } catch (SQLException ex) {
/* 397 */         throw new AppException("", ex);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\fundcollect\bs\BuildInjuryBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
