/*     */ package WEB.com.insigma.siis.local.business.archivesmgmt.comm.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelInsuranceBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac05;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac22;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.ArchivesCommonBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.HangAccountDTO;
/*     */ import com.insigma.siis.local.business.common.bs.YearCal;
/*     */ import com.insigma.siis.local.business.common.entity.Aa50;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.Fill;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ab10;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac43;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.ArrayList;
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
/*     */ public class FillChargeBS
/*     */   extends BSSupport
/*     */ {
/*     */   public static void insureRegFillCharge(Long aaz002, String aab454) throws AppException {
/*  41 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/*  43 */     Query query = sess.createQuery("from Aa50 a where a.aaz002=:aaz002 and a.aaz309=:aaz309");
/*  44 */     query.setLong("aaz002", aaz002.longValue());
/*  45 */     query.setString("aaz309", "AC22");
/*  46 */     List<Aa50> aa50Lst = query.list();
/*     */     
/*  48 */     Fill fill = new Fill();
/*  49 */     List<Fill.Parameters> list = new ArrayList<Fill.Parameters>();
/*  50 */     String aaa121 = null;
/*  51 */     com.insigma.siis.local.business.archivesmgmt.comm.bs.FillChargeBS bs = new com.insigma.siis.local.business.archivesmgmt.comm.bs.FillChargeBS();
/*  52 */     for (int i = 0; i < aa50Lst.size(); i++) {
/*  53 */       Aa50 aa50 = aa50Lst.get(i);
/*  54 */       Query query_ac22 = sess.createQuery("from Ac22 a where a.aaz308=:aaz308");
/*  55 */       query_ac22.setLong("aaz308", aa50.getAaz308().longValue());
/*  56 */       List<Ac22> ac22Lst = query_ac22.list();
/*  57 */       for (int j = 0; j < ac22Lst.size(); j++) {
/*  58 */         Ac22 ac22 = ac22Lst.get(j);
/*     */         
/*  60 */         SysCal syscal = new SysCal();
/*  61 */         Long aae042 = DateUtil.addMonths(syscal, 0, 1);
/*     */ 
/*     */ 
/*     */         
/*  65 */         String sql = "select count(1) as count from ac20 where aae140=" + ac22.getAae140() + " and aac001=" + ac22.getAac001();
/*  66 */         List<HashMap> hmLst = ArchivesCommonBS.getQueryInfoByManulSQL(sql);
/*  67 */         int count = 0;
/*  68 */         if (hmLst.size() > 0) {
/*  69 */           HashMap hp = hmLst.get(0);
/*  70 */           count = Integer.parseInt(hp.get("count").toString());
/*     */         } 
/*  72 */         if (count > 1) {
/*  73 */           aaa121 = "A20031";
/*     */         } else {
/*     */           
/*  76 */           aaa121 = "A20030";
/*     */         } 
/*  78 */         if (ArchivesCommonBS.checkFillCharge(aaa121, ac22.getAae140()).booleanValue()) {
/*  79 */           String aab033 = ac22.getAab033();
/*  80 */           if (aab454 != null && !aab454.equalsIgnoreCase("") && (aab454.equalsIgnoreCase("1") || aab454.equalsIgnoreCase("2")) && 
/*  81 */             !ac22.getAab033().equalsIgnoreCase("0") && !ac22.getAab033().equalsIgnoreCase("3") && !ac22.getAab033().equalsIgnoreCase("6")) {
/*  82 */             aab033 = "2";
/*     */           }
/*  84 */           if (ac22.getAae140().equalsIgnoreCase("21")) {
/*  85 */             aab033 = "6";
/*     */           }
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/*     */     try {
/*  92 */       if (list.size() > 0) {
/*  93 */         fill.save(aaz002, aaa121, list, false, "1");
/*  94 */         fill.setSno(aaz002);
/*  95 */         fill.audit();
/*     */       } 
/*  97 */     } catch (Exception e) {
/*  98 */       throw new AppException(e.toString());
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void terminateFillCharge(Long aaz002, String aab454) throws AppException {
/* 109 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 111 */     Query query = sess.createQuery("from Aa50 a where a.aaz002=:aaz002 and a.aaz309=:aaz309");
/* 112 */     query.setLong("aaz002", aaz002.longValue());
/* 113 */     query.setString("aaz309", "AC05");
/* 114 */     List<Aa50> aa50Lst = query.list();
/*     */     
/* 116 */     Fill fill = new Fill();
/* 117 */     List<Fill.Parameters> list = new ArrayList<Fill.Parameters>();
/* 118 */     String aaa121 = "A20103";
/* 119 */     com.insigma.siis.local.business.archivesmgmt.comm.bs.FillChargeBS bs = new com.insigma.siis.local.business.archivesmgmt.comm.bs.FillChargeBS();
/* 120 */     for (int i = 0; i < aa50Lst.size(); i++) {
/* 121 */       Aa50 aa50 = aa50Lst.get(i);
/* 122 */       Query query_ac05 = sess.createQuery("from Ac05 a where a.aaz308=:aaz308");
/* 123 */       query_ac05.setLong("aaz308", aa50.getAaz308().longValue());
/* 124 */       List<Ac05> ac05Lst = query_ac05.list();
/* 125 */       for (int j = 0; j < ac05Lst.size(); j++) {
/* 126 */         Ac05 ac05 = ac05Lst.get(j);
/* 127 */         Long aae041 = Long.valueOf(ac05.getAae035().toString().substring(0, 6));
/*     */ 
/*     */ 
/*     */         
/* 131 */         SysCal syscal = new SysCal();
/* 132 */         Long opym = DateUtil.addMonths(syscal, 0, 3);
/* 133 */         if (aae041.intValue() < opym.intValue()) {
/*     */           break;
/*     */         }
/* 136 */         if (aae041.intValue() > opym.intValue()) {
/* 137 */           throw new AppException("鍙樺姩鏃ユ湡澶т簬涓氬姟鏈燂紝璇蜂粩缁嗙‘璁?);
/*     */         }
/*     */ 
/*     */         
/* 141 */         if (bs.checkInsureFillChargeState(ac05.getAaz159(), opym, opym).booleanValue()) {
/*     */ 
/*     */ 
/*     */           
/* 145 */           Query query_ac20 = sess.createQuery("from Ac20 a where a.aaz157=:aaz157");
/* 146 */           query_ac20.setLong("aaz157", ac05.getAaz157().longValue());
/* 147 */           List<Ac20> ac20Lst = query_ac20.list();
/* 148 */           if (ac20Lst.size() > 0) {
/* 149 */             Ac20 ac20 = ac20Lst.get(0);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           }
/*     */           else {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 162 */             throw new AppException("璇ヤ汉鍛樿ˉ缂翠俊鎭笉鍏紝涓嶈兘琛ョ即");
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     try {
/* 168 */       if (list.size() > 0) {
/* 169 */         fill.save(aaz002, aaa121, list, false, "0");
/* 170 */         fill.setSno(aaz002);
/* 171 */         fill.audit();
/*     */       } 
/* 173 */     } catch (Exception e) {
/* 174 */       throw new AppException(e.toString());
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void retireFillCharge(Long aaz002, String aab454, String aab019) throws AppException {
/* 185 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 187 */     PersonnelInsuranceBS personnelInsuranceBS = new PersonnelInsuranceBS();
/* 188 */     Query query = sess.createQuery("from Aa50 a where a.aaz002=:aaz002 and a.aaz309=:aaz309");
/* 189 */     query.setLong("aaz002", aaz002.longValue());
/* 190 */     query.setString("aaz309", "AC05");
/* 191 */     List<Aa50> aa50Lst = query.list();
/*     */     
/* 193 */     Fill fill = new Fill();
/* 194 */     List<Fill.Parameters> list = new ArrayList<Fill.Parameters>();
/* 195 */     String aaa121 = "A20099";
/* 196 */     com.insigma.siis.local.business.archivesmgmt.comm.bs.FillChargeBS bs = new com.insigma.siis.local.business.archivesmgmt.comm.bs.FillChargeBS();
/* 197 */     SysCal syscal = new SysCal();
/* 198 */     for (int i = 0; i < aa50Lst.size(); i++) {
/* 199 */       Aa50 aa50 = aa50Lst.get(i);
/* 200 */       Query query_ac05 = sess.createQuery("from Ac05 a where a.aaz308=:aaz308");
/* 201 */       query_ac05.setLong("aaz308", aa50.getAaz308().longValue());
/* 202 */       List<Ac05> ac05Lst = query_ac05.list();
/* 203 */       for (int j = 0; j < ac05Lst.size(); j++) {
/* 204 */         Ac05 ac05 = ac05Lst.get(j);
/*     */ 
/*     */         
/* 207 */         Long aae042 = Long.valueOf(ac05.getAae035().toString().substring(0, 6));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 215 */         Query query_ac20 = sess.createQuery("from Ac20 a where a.aaz157=:aaz157");
/* 216 */         query_ac20.setLong("aaz157", ac05.getAaz157().longValue());
/* 217 */         List<Ac20> ac20Lst = query_ac20.list();
/* 218 */         if (ac20Lst.size() > 0) {
/* 219 */           String eaa035 = "1";
/* 220 */           Ac20 ac20 = ac20Lst.get(0);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*     */         }
/*     */         else {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 241 */           throw new AppException("璇ヤ汉鍛樿ˉ缂翠俊鎭笉鍏紝涓嶈兘琛ョ即");
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/*     */     try {
/* 247 */       if (list.size() > 0) {
/* 248 */         fill.save(aaz002, aaa121, list, false, "0");
/* 249 */         fill.setSno(aaz002);
/* 250 */         fill.audit();
/* 251 */         Long eaz035 = (Long)fill.getRp().getParameterone();
/* 252 */         Query query_ab10 = sess.createQuery("from Ab10 a where a.eaz035=:eaz035");
/* 253 */         query_ab10.setLong("eaz035", eaz035.longValue());
/* 254 */         List<Ab10> ab10List = query_ab10.list();
/* 255 */         for (int j = 0; j < ab10List.size(); j++) {
/* 256 */           Ab10 ab10 = ab10List.get(j);
/* 257 */           ArchivesCommonBS.balanceenterAccount(ab10.getEaz058(), DateUtil.sysDateToNum(), "0");
/*     */         }
/*     */       
/*     */       } 
/* 261 */     } catch (Exception e) {
/* 262 */       throw new AppException(e.getMessage());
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
/*     */   public static void accountBalanceacCrual(Long aaz002) throws AppException {
/* 274 */     HBSession sess = HBUtil.getHBSession();
/* 275 */     Query query = sess.createQuery("from Aa50 a where a.aaz002=:aaz002 and a.aaz309=:aaz309");
/* 276 */     query.setLong("aaz002", aaz002.longValue());
/* 277 */     query.setString("aaz309", "AC05");
/* 278 */     List<Aa50> aa50Lst = query.list();
/*     */     
/* 280 */     YearCal yearCal = new YearCal();
/* 281 */     SysCal sysCal = new SysCal();
/* 282 */     for (int i = 0; i < aa50Lst.size(); i++) {
/* 283 */       Aa50 aa50 = aa50Lst.get(i);
/* 284 */       Query query_ac05 = sess.createQuery("from Ac05 a where a.aaz308=:aaz308");
/* 285 */       query_ac05.setLong("aaz308", aa50.getAaz308().longValue());
/* 286 */       List<Ac05> ac05Lst = query_ac05.list();
/* 287 */       for (int j = 0; j < ac05Lst.size(); j++) {
/* 288 */         Ac05 ac05 = ac05Lst.get(j);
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean checkInsureFillChargeState2(Long aac001, String aae140, Long aae041, Long aae042) throws AppException {
/* 309 */     if (aae041.longValue() > aae042.longValue()) {
/* 310 */       return Boolean.valueOf(false);
/*     */     }
/* 312 */     HBSession session = HBUtil.getHBSession();
/* 313 */     Query query = session.createQuery("from Ac43 a where a.aac001 =:aac001 and a.aae140=:aae140 and a.eac002 = '0' and a.aaa115 in ('1','8','9') and a.aae003 between :aae041 and :aae042 ");
/* 314 */     query.setLong("aac001", aac001.longValue());
/* 315 */     query.setString("aae140", aae140);
/* 316 */     query.setLong("aae041", aae041.longValue());
/* 317 */     query.setLong("aae042", aae042.longValue());
/* 318 */     List<Ac43> list = query.list();
/* 319 */     if (list.size() > 0) {
/* 320 */       return Boolean.valueOf(true);
/*     */     }
/* 322 */     return Boolean.valueOf(false);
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
/*     */   private Boolean checkInsureFillChargeState(Long aaz159, Long aae041, Long aae042) throws AppException {
/* 334 */     if (aae041.longValue() > aae042.longValue()) {
/* 335 */       return Boolean.valueOf(false);
/*     */     }
/* 337 */     if (aaz159 != null && aaz159.longValue() != 0L) {
/* 338 */       List<Ac43> listac43 = gemination(aae041, aae042, aaz159);
/* 339 */       if (listac43 != null && listac43.size() > 0) {
/* 340 */         return Boolean.valueOf(false);
/*     */       }
/*     */     } 
/* 343 */     return Boolean.valueOf(true);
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
/*     */   private List<Ac43> gemination(Long aae041, Long aae042, Long aaz159) throws AppException {
/* 356 */     HBSession session = HBUtil.getHBSession();
/*     */ 
/*     */     
/* 359 */     Query query = session.createQuery("from Ac43 a where a.aaz159 =:aaz159 and a.eac002 = '0' and a.aaa115 in ('1','8','9') and a.aae003 between :aae041 and :aae042 ");
/*     */     
/* 361 */     query.setLong("aaz159", aaz159.longValue());
/* 362 */     query.setLong("aae041", aae041.longValue());
/* 363 */     query.setLong("aae042", aae042.longValue());
/* 364 */     List<Ac43> list = query.list();
/* 365 */     return list;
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
/*     */   public List<HangAccountDTO> getHangAccountInfo(Long aaz001, String aae140, Long aae030, Long aae031, String aab051) throws AppException {
/* 400 */     String sql = "select aae140,aae002,sum(aae020) aae020 from (select aae140,aae002,aae020 from ab66  where aaz001=" + aaz001 + " " + 
/* 401 */       "union " + 
/* 402 */       "select  " + 
/* 403 */       "aae140,aae002,aae020 from ab66 where  " + 
/* 404 */       "aaz001 in (select eab013 from ab60 where eab012 =" + aaz001 + ")   " + 
/* 405 */       "union " + 
/* 406 */       "select " + 
/* 407 */       "aae140,aae002,aae020 from ab66 where  " + 
/* 408 */       "aaz001 in (select eab012 from ab60 where eab013 =" + aaz001 + ") " + 
/* 409 */       "union  " + 
/* 410 */       "select " + 
/* 411 */       "aae140,aae002,aae020 from ab66 where  " + 
/* 412 */       "aaz001 in (select eab013 from ab60 where eab012 =(select eab012 from ab60 where eab013 =" + aaz001 + "))) " + 
/* 413 */       "group by aae140,aae002 order by aae002 asc,aae140 asc";
/* 414 */     List<HashMap> hpLst = ArchivesCommonBS.getQueryInfoByManulSQL(sql);
/* 415 */     List<HangAccountDTO> dtoLst = new ArrayList<HangAccountDTO>();
/* 416 */     for (int i = 0; i < hpLst.size(); i++) {
/* 417 */       HashMap hp = hpLst.get(i);
/* 418 */       HangAccountDTO dto = new HangAccountDTO();
/* 419 */       CopyIgnoreProperty.copyHashMap(hp, dto);
/* 420 */       dtoLst.add(dto);
/*     */     } 
/* 422 */     return dtoLst;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\comm\bs\FillChargeBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
