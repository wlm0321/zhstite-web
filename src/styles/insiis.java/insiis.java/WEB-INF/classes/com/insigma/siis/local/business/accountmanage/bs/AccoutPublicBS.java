/*      */ package WEB.com.insigma.siis.local.business.accountmanage.bs;
/*      */ 
/*      */ import com.insigma.odin.framework.AppException;
/*      */ import com.insigma.odin.framework.BSSupport;
/*      */ import com.insigma.odin.framework.persistence.HBSession;
/*      */ import com.insigma.odin.framework.persistence.HBUtil;
/*      */ import com.insigma.odin.framework.util.Arith;
/*      */ import com.insigma.siis.local.business.accountmanage.bs.OldageTransoutApplyDTO;
/*      */ import com.insigma.siis.local.business.accountmanage.entity.Ac94;
/*      */ import com.insigma.siis.local.business.accountmanage.entity.Ic02;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ArchiveQueryDTO;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ArchiveregDTO;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicBS;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelInsuranceBS;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac05;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac22;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ic03;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ic18;
/*      */ import com.insigma.siis.local.business.archivesmgmt.cardmgmt.entity.Ac90;
/*      */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.ArchivesCommonBS;
/*      */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*      */ import com.insigma.siis.local.business.common.bs.YearCal;
/*      */ import com.insigma.siis.local.business.common.bs.YearPolicyParaBS;
/*      */ import com.insigma.siis.local.business.medicalmgmt.common.entity.Ac58;
/*      */ import com.insigma.siis.local.business.medicalmgmt.common.entity.Ac59;
/*      */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.entity.Kb01;
/*      */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.entity.Kc24;
/*      */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*      */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*      */ import com.insigma.siis.local.util.DateUtil;
/*      */ import com.insigma.siis.local.util.KeyAndValueDTO;
/*      */ import com.insigma.siis.local.util.SysCal;
/*      */ import java.util.ArrayList;
/*      */ import java.util.HashMap;
/*      */ import java.util.Iterator;
/*      */ import java.util.List;
/*      */ import java.util.Vector;
/*      */ import org.hibernate.Query;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class AccoutPublicBS
/*      */   extends BSSupport
/*      */ {
/*      */   public Boolean checkPersonIsOldageTransferOrNot(Long aac001, String aac008, String aac031, String transferFlag) throws AppException {
/*   71 */     HBSession sess = HBUtil.getHBSession();
/*   72 */     PersonnelInsuranceBS bs = new PersonnelInsuranceBS();
/*   73 */     List<ArchiveregDTO.ArchiveInsurePara> pLst = bs.getPersonnelInsuranceInfo(aac001, aac008, aac031, "10");
/*   74 */     if (pLst.size() == 0) {
/*   75 */       pLst = bs.getPersonnelInsuranceInfo(aac001, aac008, aac031, "11");
/*      */     }
/*   77 */     ArchiveregDTO.ArchiveInsurePara p = null;
/*   78 */     for (int i = 0; i < pLst.size(); i++) {
/*   79 */       p = pLst.get(i);
/*   80 */       if (p.getAae140().equalsIgnoreCase("10") || p.getAae140().equalsIgnoreCase("11")) {
/*   81 */         if (transferFlag.equalsIgnoreCase("in")) {
/*   82 */           Query query_in = sess.createQuery("from Ic03 i where i.aaz159=:aaz159 and i.aae160 in ('30','31')");
/*   83 */           query_in.setLong("aaz159", p.getAaz159().longValue());
/*   84 */           List<Ic03> ic03Lst_in = query_in.list();
/*   85 */           if (ic03Lst_in.size() > 0) {
/*   86 */             return Boolean.valueOf(true);
/*      */           }
/*      */         } 
/*   89 */         if (transferFlag.equalsIgnoreCase("out")) {
/*   90 */           Query query_out = sess.createQuery("from Ic03 i where i.aaz159=:aaz159 and i.aae160 in ('60','62')");
/*   91 */           query_out.setLong("aaz159", p.getAaz159().longValue());
/*      */           
/*   93 */           List<Ic03> ic03Lst_out = query_out.list();
/*      */           
/*   95 */           if (ic03Lst_out.size() > 0) {
/*   96 */             return Boolean.valueOf(true);
/*      */           }
/*      */         } 
/*      */       } 
/*      */     } 
/*  101 */     return Boolean.valueOf(false);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Boolean checkPersonIsOldageTransferOrNot(Long aac001, String aac008, String aac031, String transferFlag, String aae140) throws AppException {
/*  118 */     HBSession sess = HBUtil.getHBSession();
/*  119 */     PersonnelInsuranceBS bs = new PersonnelInsuranceBS();
/*  120 */     List<ArchiveregDTO.ArchiveInsurePara> pLst = bs.getPersonnelInsuranceInfo(aac001, aac008, aac031, aae140);
/*      */ 
/*      */ 
/*      */     
/*  124 */     ArchiveregDTO.ArchiveInsurePara p = null;
/*  125 */     for (int i = 0; i < pLst.size(); i++) {
/*  126 */       p = pLst.get(i);
/*  127 */       if (p.getAae140().equalsIgnoreCase("10") || p.getAae140().equalsIgnoreCase("11")) {
/*  128 */         if (transferFlag.equalsIgnoreCase("in")) {
/*  129 */           Query query_in = sess.createQuery("from Ic03 i where i.aaz159=:aaz159 and i.aae160 in ('30','31')");
/*  130 */           query_in.setLong("aaz159", p.getAaz159().longValue());
/*  131 */           List<Ic03> ic03Lst_in = query_in.list();
/*  132 */           if (ic03Lst_in.size() > 0) {
/*  133 */             return Boolean.valueOf(true);
/*      */           }
/*      */         } 
/*  136 */         if (transferFlag.equalsIgnoreCase("out")) {
/*  137 */           Query query_out = sess.createQuery("from Ic03 i where i.aaz159=:aaz159 and i.aae160 in ('60','62')");
/*  138 */           query_out.setLong("aaz159", p.getAaz159().longValue());
/*      */           
/*  140 */           List<Ic03> ic03Lst_out = query_out.list();
/*      */           
/*  142 */           if (ic03Lst_out.size() > 0) {
/*  143 */             return Boolean.valueOf(true);
/*      */           }
/*      */         } 
/*      */       } 
/*      */     } 
/*  148 */     return Boolean.valueOf(false);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Boolean checkPersonIsOldageTransferOrNotjb(Long aac001, String aac008, String aac031, String transferFlag, String aae140) throws AppException {
/*  165 */     HBSession sess = HBUtil.getHBSession();
/*  166 */     PersonnelInsuranceBS bs = new PersonnelInsuranceBS();
/*  167 */     List<ArchiveregDTO.ArchiveInsurePara> pLst = bs.getPersonnelInsuranceInfo(aac001, aac008, aac031, aae140);
/*      */ 
/*      */ 
/*      */     
/*  171 */     ArchiveregDTO.ArchiveInsurePara p = null;
/*  172 */     for (int i = 0; i < pLst.size(); i++) {
/*  173 */       p = pLst.get(i);
/*  174 */       if (p.getAae140().equalsIgnoreCase("12")) {
/*  175 */         if (transferFlag.equalsIgnoreCase("in")) {
/*  176 */           Query query_in = sess.createQuery("from Ic18 i where i.aaz159=:aaz159 and i.aae160 in ('30','31')");
/*  177 */           query_in.setLong("aaz159", p.getAaz159().longValue());
/*  178 */           List<Ic18> ic18Lst_in = query_in.list();
/*  179 */           if (ic18Lst_in.size() > 0) {
/*  180 */             return Boolean.valueOf(true);
/*      */           }
/*      */         } 
/*  183 */         if (transferFlag.equalsIgnoreCase("out")) {
/*  184 */           Query query_out = sess.createQuery("from Ic18 i where i.aaz159=:aaz159 and i.aae160 in ('60','62')");
/*  185 */           query_out.setLong("aaz159", p.getAaz159().longValue());
/*      */           
/*  187 */           List<Ic18> ic18Lst_out = query_out.list();
/*      */           
/*  189 */           if (ic18Lst_out.size() > 0) {
/*  190 */             return Boolean.valueOf(true);
/*      */           }
/*      */         } 
/*      */       } 
/*      */     } 
/*  195 */     return Boolean.valueOf(false);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Boolean checkPersonIsMedicalTransferOrNot(Long aac001, String aac008, String aac031, String transferFlag) throws AppException {
/*  209 */     HBSession sess = HBUtil.getHBSession();
/*  210 */     PersonnelInsuranceBS bs = new PersonnelInsuranceBS();
/*  211 */     List<ArchiveregDTO.ArchiveInsurePara> pLst = bs.getPersonnelInsuranceInfo(aac001, aac008, aac031, "20");
/*  212 */     ArchiveregDTO.ArchiveInsurePara p = null;
/*  213 */     for (int i = 0; i < pLst.size(); i++) {
/*  214 */       p = pLst.get(i);
/*  215 */       if (p.getAae140().equalsIgnoreCase("20") || p.getAae140().equalsIgnoreCase("25") || p.getAae140().equalsIgnoreCase("26")) {
/*  216 */         if (transferFlag.equalsIgnoreCase("in")) {
/*  217 */           Query query_in = sess.createQuery("from Kc05 i where i.aaz159=:aaz159 and i.aae160 in ('30','31')");
/*  218 */           query_in.setLong("aaz159", p.getAaz159().longValue());
/*  219 */           List<Ic03> ic03Lst_in = query_in.list();
/*  220 */           if (ic03Lst_in.size() > 0) {
/*  221 */             return Boolean.valueOf(true);
/*      */           }
/*      */         } 
/*  224 */         if (transferFlag.equalsIgnoreCase("out")) {
/*  225 */           Query query_out = sess.createQuery("from Kc05 i where i.aaz159=:aaz159 and i.aae160 in ('60','62')");
/*  226 */           query_out.setLong("aaz159", p.getAaz159().longValue());
/*  227 */           List<Ic03> ic03Lst_out = query_out.list();
/*  228 */           if (ic03Lst_out.size() > 0) {
/*  229 */             return Boolean.valueOf(true);
/*      */           }
/*      */         } 
/*  232 */         if (transferFlag.equalsIgnoreCase("out2")) {
/*  233 */           Query query_out2 = sess.createQuery("from Ac94 i where i.aaz159=:aaz159");
/*  234 */           query_out2.setLong("aaz159", p.getAaz159().longValue());
/*  235 */           List<Ac94> ac94List_out = query_out2.list();
/*  236 */           if (ac94List_out.size() > 0) {
/*  237 */             return Boolean.valueOf(true);
/*      */           }
/*      */         } 
/*      */       } 
/*      */     } 
/*  242 */     return Boolean.valueOf(false);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Boolean checkPersonIsMedicalTransferOrNot2(Long aac001, String aac008, String aac031, String transferFlag) throws AppException {
/*  257 */     HBSession sess = HBUtil.getHBSession();
/*  258 */     PersonnelInsuranceBS bs = new PersonnelInsuranceBS();
/*  259 */     List<ArchiveregDTO.ArchiveInsurePara> pLst = bs.getPersonnelInsuranceInfo(aac001, aac008, aac031, "25");
/*  260 */     ArchiveregDTO.ArchiveInsurePara p = null;
/*  261 */     for (int i = 0; i < pLst.size(); i++) {
/*  262 */       p = pLst.get(i);
/*  263 */       if ((p.getAae140().equalsIgnoreCase("20") || p.getAae140().equalsIgnoreCase("25") || p.getAae140().equalsIgnoreCase("26")) && 
/*  264 */         transferFlag.equalsIgnoreCase("out2")) {
/*  265 */         Query query_out2 = sess.createQuery("from Ac94 i where i.aaz159=:aaz159");
/*  266 */         query_out2.setLong("aaz159", p.getAaz159().longValue());
/*  267 */         List<Ac94> ac94List_out = query_out2.list();
/*  268 */         if (ac94List_out.size() > 0) {
/*  269 */           return Boolean.valueOf(true);
/*      */         }
/*      */       } 
/*      */     } 
/*      */     
/*  274 */     return Boolean.valueOf(false);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getMedTransinApplyReason(Long aac001, Long aaz159) throws AppException {
/*  286 */     HBSession sess = HBUtil.getHBSession();
/*  287 */     Query query = sess.createQuery("from Ac22 a where a.aac001=:aac001 and a.aaz159=:aaz159 and a.aaz157 = (select max(b.aaz157) from Ac22 b where b.aaz159=:aaz159)");
/*  288 */     query.setLong("aac001", aac001.longValue());
/*  289 */     query.setLong("aaz159", aaz159.longValue());
/*  290 */     List<Ac22> ac22Lst = query.list();
/*  291 */     if (ac22Lst.size() > 0) {
/*  292 */       String aae160 = null;
/*  293 */       String aac050 = ((Ac22)ac22Lst.get(0)).getAac050();
/*  294 */       if (aac050.equalsIgnoreCase("03")) {
/*  295 */         aae160 = "131";
/*      */       }
/*  297 */       return aae160;
/*      */     } 
/*  299 */     Query query_ac20 = sess.createQuery("from Ac20 a where a.aaz159=:aaz159 and a.aac031='1'");
/*  300 */     query_ac20.setLong("aaz159", aaz159.longValue());
/*  301 */     Ac20 ac20 = (Ac20)query_ac20.uniqueResult();
/*  302 */     if (ac20 != null) {
/*  303 */       return "131";
/*      */     }
/*  305 */     throw new AppException("璇ヤ汉鍛樺尰鐤楅櫓绉嶄笉鏄湪鑱岀即璐圭姸鎬侊紝鏃犳硶鍋氬熀閲戠殑寮傚湴杞叆锛?);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getMedTransoutApplyReason(Long aac001, Long aaz159) throws AppException {
/*  318 */     HBSession sess = HBUtil.getHBSession();
/*  319 */     Query query = sess.createQuery("from Ac05 a where a.aac001=:aac001 and a.aac050 in(23,24) and a.aaz159=:aaz159 and a.aaz157 = (select max(b.aaz157) from Ac05 b  where b.aaz159=:aaz159)");
/*  320 */     query.setLong("aac001", aac001.longValue());
/*  321 */     query.setLong("aaz159", aaz159.longValue());
/*  322 */     List<Ac05> ac05Lst = query.list();
/*  323 */     if (ac05Lst.size() > 0) {
/*  324 */       String aae160 = null;
/*  325 */       String aac050 = ((Ac05)ac05Lst.get(0)).getAac050();
/*  326 */       if (aac050.equalsIgnoreCase("23")) {
/*  327 */         aae160 = "231";
/*      */       }
/*  329 */       if (aac050.equalsIgnoreCase("24")) {
/*  330 */         aae160 = "241";
/*      */       }
/*  332 */       return aae160;
/*      */     } 
/*  334 */     throw new AppException("璇ヤ汉鍛樺尰鐤楅櫓绉嶄笉鏄粓姝㈢即璐圭姸鎬侊紝鏃犳硶鍋氬熀閲戠殑寮傚湴杞嚭锛?);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getOrgTransinApplyReason(Long aac001, Long aaz159) throws AppException {
/*  347 */     HBSession sess = HBUtil.getHBSession();
/*  348 */     Query query = sess.createQuery("from Ac22 a where a.aac001=:aac001  and a.aaz159=:aaz159 and a.aaz157 = (select max(b.aaz157) from Ac22 b where b.aaz159=:aaz159)");
/*  349 */     query.setLong("aac001", aac001.longValue());
/*  350 */     query.setLong("aaz159", aaz159.longValue());
/*  351 */     List<Ac22> ac22Lst = query.list();
/*  352 */     if (ac22Lst.size() > 0) {
/*  353 */       String aae160 = null;
/*  354 */       String aac050 = ((Ac22)ac22Lst.get(0)).getAac050();
/*  355 */       if (aac050.equalsIgnoreCase("03")) {
/*  356 */         aae160 = "131";
/*      */       }
/*  358 */       if (aac050.equalsIgnoreCase("06")) {
/*  359 */         aae160 = "131";
/*      */       }
/*  361 */       return aae160;
/*      */     } 
/*  363 */     throw new AppException("璇ヤ汉鍛樺吇鑰侀櫓绉嶄笉鏄湪鑱岀即璐圭姸鎬侊紝鏃犳硶鍋氬熀閲戠殑寮傚湴杞叆锛?);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getOrgTransoutApplyReason(Long aac001, Long aaz159) throws AppException {
/*  376 */     HBSession sess = HBUtil.getHBSession();
/*  377 */     Query query = sess.createQuery("from Ac05 a where a.aac001=:aac001 and a.aac050 in(23,24) and a.aaz159=:aaz159 and a.aaz157 = (select max(b.aaz157) from Ac05 b where b.aaz159=:aaz159)");
/*  378 */     query.setLong("aac001", aac001.longValue());
/*  379 */     query.setLong("aaz159", aaz159.longValue());
/*  380 */     List<Ac05> ac05Lst = query.list();
/*  381 */     if (ac05Lst.size() > 0) {
/*  382 */       String aae160 = null;
/*  383 */       String aac050 = ((Ac05)ac05Lst.get(0)).getAac050();
/*  384 */       if (aac050.equalsIgnoreCase("06")) {
/*  385 */         aae160 = ((Ac05)ac05Lst.get(0)).getAae160();
/*      */       }
/*  387 */       return aae160;
/*      */     } 
/*  389 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getPersonJobForm(Long aaz159, String aac031) throws AppException {
/*  403 */     HBSession sess = HBUtil.getHBSession();
/*  404 */     Query query = sess.createQuery("from Ac20 a where a.aaz159=:aaz159 and a.aac031=:aac031");
/*  405 */     query.setLong("aaz159", aaz159.longValue());
/*  406 */     query.setString("aac031", aac031);
/*  407 */     List<Ac20> ac20Lst = query.list();
/*  408 */     if (ac20Lst.size() > 0) {
/*  409 */       return ((Ac20)ac20Lst.get(0)).getAac013();
/*      */     }
/*  411 */     throw new AppException("浜哄憳鍙備繚鍏崇郴ID涓嶅瓨鍦紒");
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Long getLikePayForMonths(Long aaz159) throws AppException {
/*  422 */     HBSession sess = HBUtil.getHBSession();
/*  423 */     Ac02 ac02 = (Ac02)sess.load(Ac02.class, aaz159);
/*  424 */     if (ac02 == null) {
/*  425 */       throw new AppException("鍙備繚鍏崇郴ID鍦ㄤ汉鍛樺弬淇濊〃涓湭鎵惧埌淇℃伅锛岃鑱旂郴鏁版嵁澶勭悊浜哄憳锛?);
/*      */     }
/*  427 */     return ac02.getAic001();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Long getCollectMonths(Long aaz159) throws AppException {
/*  438 */     HBSession sess = HBUtil.getHBSession();
/*  439 */     PersonPublicBS bs = new PersonPublicBS();
/*  440 */     String aae140 = bs.getAae140ByAaz159(aaz159);
/*  441 */     YearCal yearBs = new YearCal();
/*  442 */     SysCal sysCal = new SysCal();
/*  443 */     Long year = yearBs.getYear(aae140, sysCal.getOpym());
/*  444 */     Query query_ic02 = sess.createQuery("from Ic02 i where i.aaz159=:aaz159 and i.aae001=:aae001");
/*  445 */     query_ic02.setLong("aaz159", aaz159.longValue());
/*  446 */     query_ic02.setLong("aae001", year.longValue());
/*  447 */     List<Ic02> ic02Lst = query_ic02.list();
/*  448 */     if (ic02Lst.size() > 0) {
/*  449 */       return ((Ic02)ic02Lst.get(0)).getEac058();
/*      */     }
/*  451 */     throw new AppException("鑾峰彇瀹為檯缂磋垂鏈堟暟澶辫触锛?);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public ArchiveQueryDTO getOldAgeAccountInfo(Long aac001, String aae140) throws AppException {
/*  463 */     HBSession sess = HBUtil.getHBSession();
/*  464 */     ArchiveQueryDTO archiveQueryDTO = new ArchiveQueryDTO();
/*      */ 
/*      */     
/*  467 */     CommonQueryBS query_ic02 = new CommonQueryBS();
/*  468 */     query_ic02.setConnection(sess.connection());
/*  469 */     if (aae140.equals("") || aae140 == null) {
/*  470 */       query_ic02.setQuerySQL("select t.aaz117,t.aaa119,t.aae001,t.eac040,t.aae253+t.aae256+t.aae254+t.aae257 as lastYearMoney,t.aae254+t.aae257 as lastYearPersonMoney,t.aae259+t.aae260 as lastYearAccrual,t.aae260 as lastYearPersonAccrual,t.aic080+t.eac012 as payBase,t.aic079+t.eac013+t.eac020 as payMonths,t.eac058,t.aae262+t.aae264+t.eac033+t.eac017+t.eac021+t.eac022 as thisYearMoney,t.aae264+t.eac017+t.eac022 as thisYearPersonMoney,t.aae263+t.aae265+t.eac034+t.eac018+t.eac023+t.eac024 as thisYearAccrual,t.aae265+t.eac018+t.eac024 as thisYearPersonAccrual,t.eac027+t.eac029+t.eac028+t.eac030 as laterYearMoney,t.eac028+t.eac030 as laterYearPersonMoney,t.eia001 as eia001,t.eac038 as eac038,t.eic209,t.eic208 from Ic02 t where t.aac001=" + 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*  477 */           aac001 + " and t.aaz159 in (select b.aaz159 from ac02 b where b.aac001=" + aac001 + 
/*  478 */           "and b.aae140 like '1%' ) order by t.aaa119 asc,t.aae001 desc");
/*      */     } else {
/*  480 */       query_ic02.setQuerySQL("select t.aaz117,t.aaa119,t.aae001,t.eac040,t.aae253+t.aae256+t.aae254+t.aae257 as lastYearMoney,t.aae254+t.aae257 as lastYearPersonMoney,t.aae259+t.aae260 as lastYearAccrual,t.aae260 as lastYearPersonAccrual,t.aic080+t.eac012 as payBase,t.aic079+t.eac013+t.eac020 as payMonths,t.eac058,t.aae262+t.aae264+t.eac033+t.eac017+t.eac021+t.eac022 as thisYearMoney,t.aae264+t.eac017+t.eac022 as thisYearPersonMoney,t.aae263+t.aae265+t.eac034+t.eac018+t.eac023+t.eac024 as thisYearAccrual,t.aae265+t.eac018+t.eac024 as thisYearPersonAccrual,t.eac027+t.eac029+t.eac028+t.eac030 as laterYearMoney,t.eac028+t.eac030 as laterYearPersonMoney,t.eia001 as eia001,t.eac038 as eac038,t.eic209,t.eic208 from Ic02 t where t.aac001=" + 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*  487 */           aac001 + " and t.aaz159 in (select b.aaz159 from ac02 b where b.aac001=" + aac001 + 
/*  488 */           "and b.aae140='" + aae140 + "' ) order by t.aaa119 asc,t.aae001 desc");
/*      */     } 
/*      */     
/*  491 */     Vector<?> vector_ic02 = query_ic02.query();
/*  492 */     Iterator<?> iterator_ic02 = vector_ic02.iterator();
/*  493 */     List<ArchiveQueryDTO.ArchiveQueryOrgAccountPara> pLst = new ArrayList<ArchiveQueryDTO.ArchiveQueryOrgAccountPara>();
/*  494 */     while (iterator_ic02.hasNext()) {
/*  495 */       HashMap obj = (HashMap)iterator_ic02.next();
/*  496 */       archiveQueryDTO.getClass(); ArchiveQueryDTO.ArchiveQueryOrgAccountPara p = new ArchiveQueryDTO.ArchiveQueryOrgAccountPara(archiveQueryDTO);
/*  497 */       CopyIgnoreProperty.copyHashMap(obj, p);
/*  498 */       pLst.add(p);
/*      */     } 
/*  500 */     archiveQueryDTO.setIc02Lst(pLst);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  508 */     return archiveQueryDTO;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public ArchiveQueryDTO getMedicalAccountInfo(Long aac001, String aae140) throws AppException {
/*  520 */     HBSession sess = HBUtil.getHBSession();
/*  521 */     ArchiveQueryDTO dto = new ArchiveQueryDTO();
/*      */     
/*  523 */     if (aae140 == null || aae140.equalsIgnoreCase("")) {
/*  524 */       aae140 = "20";
/*      */     }
/*  526 */     Iterator<?> iterator = sess
/*  527 */       .createQuery(
/*  528 */         "select sum(a.akc087),sum(a.ekc001),sum(a.eac005) from Ac58 a where a.aac001=" + 
/*  529 */         aac001 + " and a.aae140=" + aae140).iterate();
/*  530 */     dto.getClass(); ArchiveQueryDTO.ArchiveQueryMedicalPara medicalPara = new ArchiveQueryDTO.ArchiveQueryMedicalPara(dto);
/*  531 */     if (iterator.hasNext()) {
/*  532 */       Object[] tmp = (Object[])iterator.next();
/*  533 */       medicalPara.setAkc087((Double)tmp[0]);
/*  534 */       medicalPara.setEkc001((Double)tmp[1]);
/*  535 */       medicalPara.setEac005((Double)tmp[2]);
/*  536 */       if ((Double)tmp[0] != null && (Double)tmp[1] != null) {
/*  537 */         medicalPara.setMedicalMoney(Double.valueOf(Arith.add(((Double)tmp[0]).doubleValue(), ((Double)tmp[1]).doubleValue())));
/*      */       }
/*      */     } 
/*  540 */     Query query_ac58_insure = sess.createQuery("from Ac58 t where t.aac001=:aac001 and t.aae140=:aae140");
/*  541 */     query_ac58_insure.setLong("aac001", aac001.longValue());
/*  542 */     query_ac58_insure.setString("aae140", aae140);
/*  543 */     List<Ac58> ac58Lst = query_ac58_insure.list();
/*  544 */     int i = 0; if (i < ac58Lst.size()) {
/*  545 */       Ac58 ac58 = ac58Lst.get(i);
/*      */       
/*  547 */       medicalPara.setAae100(ac58.getAae100());
/*  548 */       medicalPara.setAae140(ac58.getAae140());
/*      */     } 
/*      */ 
/*      */     
/*  552 */     if (ac58Lst.size() == 0) {
/*  553 */       medicalPara.setAae100("0");
/*  554 */       medicalPara.setAae140(aae140);
/*      */     } 
/*  556 */     Query query_ac90 = sess.createQuery("from Ac90 a where a.id.aac001=:aac001 and a.id.eac051=(select max(b.id.eac051) from Ac90 b where b.id.aac001=:aac001 and b.eac055='1')");
/*      */     
/*  558 */     query_ac90.setLong("aac001", aac001.longValue());
/*  559 */     List<Ac90> ac90Lst = query_ac90.list();
/*  560 */     if (ac90Lst.size() > 0) {
/*  561 */       Ac90 ac90 = ac90Lst.get(0);
/*  562 */       medicalPara.setEac054(ac90.getEac054());
/*      */     } 
/*  564 */     dto.setMedicalPara(medicalPara);
/*  565 */     return dto;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Double getMedicalAccountByAccountState(Long aac001, String medicalAccountState) throws AppException {
/*  576 */     HBSession sess = HBUtil.getHBSession();
/*  577 */     String hql = "";
/*  578 */     if (medicalAccountState.equalsIgnoreCase("city")) {
/*  579 */       hql = String.valueOf(hql) + " and a.aae140 in ('20','22','23')";
/*      */     } else {
/*  581 */       hql = String.valueOf(hql) + " and a.aae140 in ('25','26')";
/*      */     } 
/*  583 */     Iterator<?> iterator = sess
/*  584 */       .createQuery(
/*  585 */         "select sum(a.akc087),sum(a.ekc001) from Ac58 a where a.aac001=" + 
/*  586 */         aac001 + " and a.aae100='1' " + hql).iterate();
/*  587 */     Double money = null;
/*  588 */     if (iterator.hasNext()) {
/*  589 */       Object[] tmp = (Object[])iterator.next();
/*  590 */       if ((Double)tmp[0] != null && (Double)tmp[1] != null) {
/*  591 */         money = Double.valueOf(Arith.add(((Double)tmp[0]).doubleValue(), ((Double)tmp[1]).doubleValue()));
/*      */       }
/*      */     } 
/*  594 */     return money;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public ArchiveQueryDTO getMedicalDeskAccountInfo(Long aac001, String eke054, String ake010beg, String ake010end, String aka078, String aka030, String medicalAccountState) throws AppException {
/*  613 */     HBSession sess = HBUtil.getHBSession();
/*  614 */     ArchiveQueryDTO archiveQueryDTO = new ArchiveQueryDTO();
/*  615 */     String hql = "from Kc24 k where k.aac001=:aac001";
/*  616 */     if (eke054 != null && !eke054.equalsIgnoreCase("")) {
/*  617 */       hql = String.valueOf(hql) + " and k.eke054=:eke054";
/*      */     }
/*  619 */     if (ake010beg != null && !ake010beg.equalsIgnoreCase("")) {
/*  620 */       hql = String.valueOf(hql) + " and k.ake010 >=:ake010beg";
/*      */     }
/*  622 */     if (ake010end != null && !ake010end.equalsIgnoreCase("")) {
/*  623 */       hql = String.valueOf(hql) + " and k.ake010 <=:ake010end";
/*      */     }
/*  625 */     if (aka078 != null && !aka078.equalsIgnoreCase("")) {
/*  626 */       hql = String.valueOf(hql) + " and k.aka078 =:aka078";
/*      */     }
/*  628 */     if (aka030 != null && !aka030.equalsIgnoreCase("")) {
/*  629 */       hql = String.valueOf(hql) + " and k.aka030 =:aka030";
/*      */     }
/*  631 */     if (medicalAccountState != null && medicalAccountState.equalsIgnoreCase("city")) {
/*  632 */       hql = String.valueOf(hql) + " and k.eae020='20'";
/*      */     }
/*  634 */     if (medicalAccountState != null && medicalAccountState.equalsIgnoreCase("country")) {
/*  635 */       hql = String.valueOf(hql) + " and k.eae020 in ('25','26')";
/*      */     }
/*  637 */     hql = String.valueOf(hql) + " order by k.aae030 desc";
/*      */     
/*  639 */     Query query_kc24 = sess.createQuery(hql);
/*  640 */     query_kc24.setLong("aac001", aac001.longValue());
/*  641 */     if (eke054 != null && !eke054.toString().equalsIgnoreCase("")) {
/*  642 */       query_kc24.setLong("eke054", Long.valueOf(eke054).longValue());
/*      */     }
/*  644 */     if (ake010beg != null && !ake010beg.equalsIgnoreCase("")) {
/*  645 */       Long ake010 = DateUtil.strDateToNum(ake010beg);
/*  646 */       query_kc24.setLong("ake010beg", ake010.longValue());
/*      */     } 
/*  648 */     if (ake010end != null && !ake010end.equalsIgnoreCase("")) {
/*  649 */       Long ake010 = DateUtil.strDateToNum(ake010end);
/*  650 */       query_kc24.setLong("ake010end", ake010.longValue());
/*      */     } 
/*  652 */     if (aka078 != null && !aka078.equalsIgnoreCase("")) {
/*  653 */       query_kc24.setString("aka078", aka078);
/*      */     }
/*  655 */     if (aka030 != null && !aka030.equalsIgnoreCase("")) {
/*  656 */       query_kc24.setString("aka030", aka030);
/*      */     }
/*  658 */     List<Kc24> kc24Lst = query_kc24.list();
/*  659 */     List<ArchiveQueryDTO.ArchiveMedicalDeskAccountPara> pLst = new ArrayList<ArchiveQueryDTO.ArchiveMedicalDeskAccountPara>();
/*  660 */     for (int i = 0; i < kc24Lst.size(); i++) {
/*  661 */       Kc24 kc24 = kc24Lst.get(i);
/*  662 */       archiveQueryDTO.getClass(); ArchiveQueryDTO.ArchiveMedicalDeskAccountPara p = new ArchiveQueryDTO.ArchiveMedicalDeskAccountPara(archiveQueryDTO);
/*  663 */       CopyIgnoreProperty.copy(kc24, p);
/*  664 */       Kb01 kb01 = (Kb01)sess.load(Kb01.class, kc24.getAaz107());
/*  665 */       p.setAaz107name(kb01.getAae044());
/*  666 */       pLst.add(p);
/*      */     } 
/*  668 */     archiveQueryDTO.setKc24Lst(pLst);
/*  669 */     return archiveQueryDTO;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public OldageTransoutApplyDTO getOldAgePayBaseInfo(Long aac001) throws AppException {
/*  680 */     OldageTransoutApplyDTO dto = new OldageTransoutApplyDTO();
/*      */     
/*  682 */     String sql = "select x.aae001,x.aic080,x.aic079,x.eaa023,x.eac020,x.eac013,x.eac012 from (select a.aae001 as aae001,a.aic020 as aic080,a.eac003 as aic079,a.eae026 as eaa023,0 as eac020,0 as eac013,0 as eac012 from ic13 a where a.aac001=" + aac001 + ") x order by x.aae001 asc";
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  695 */     List<HashMap> hpLst = ArchivesCommonBS.getQueryInfoByManulSQL(sql);
/*  696 */     List<OldageTransoutApplyDTO.OldagePayBasePara> oldagePayBaseParaLst = new ArrayList<OldageTransoutApplyDTO.OldagePayBasePara>();
/*  697 */     for (int i = 0; i < hpLst.size(); i++) {
/*  698 */       HashMap hp = hpLst.get(i);
/*  699 */       dto.getClass(); OldageTransoutApplyDTO.OldagePayBasePara p = new OldageTransoutApplyDTO.OldagePayBasePara(dto);
/*  700 */       CopyIgnoreProperty.copyHashMap(hp, p);
/*  701 */       oldagePayBaseParaLst.add(p);
/*      */     } 
/*  703 */     dto.setOldagePayBaseParaLst(oldagePayBaseParaLst);
/*  704 */     return dto;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public ArchiveQueryDTO getMedicalAccountInfo(Long aac001, Long aae001, String aae036beg, String aae036end, String medicalAccountState) throws AppException {
/*  719 */     HBSession sess = HBUtil.getHBSession();
/*  720 */     ArchiveQueryDTO dto = new ArchiveQueryDTO();
/*  721 */     String hql = "from Ac59 a where a.aac001=" + aac001 + " ";
/*  722 */     if (aae001 != null && !aae001.toString().equalsIgnoreCase("0")) {
/*  723 */       hql = String.valueOf(hql) + " and a.aae001=" + aae001;
/*      */     }
/*  725 */     if (aae036beg != null && !aae036beg.toString().equalsIgnoreCase("")) {
/*  726 */       hql = String.valueOf(hql) + " and a.aae036 >= to_date('" + aae036beg + "','yyyy-mm-dd')";
/*      */     }
/*  728 */     if (aae036end != null && !aae036end.toString().equalsIgnoreCase("")) {
/*  729 */       hql = String.valueOf(hql) + " and a.aae036 <= to_date('" + aae036end + "','yyyy-mm-dd')";
/*      */     }
/*  731 */     if (medicalAccountState.equalsIgnoreCase("city")) {
/*  732 */       hql = String.valueOf(hql) + " and a.aae140 in ('20','21','22','23')";
/*      */     } else {
/*  734 */       hql = String.valueOf(hql) + " and a.aae140 in ('25','26')";
/*      */     } 
/*  736 */     hql = String.valueOf(hql) + " order by a.aae036 desc";
/*  737 */     Query query = sess.createQuery(hql);
/*  738 */     List<Ac59> ac59Lst = query.list();
/*  739 */     List<ArchiveQueryDTO.ArchiveMedicalAccountInfoPara> pLst = new ArrayList<ArchiveQueryDTO.ArchiveMedicalAccountInfoPara>();
/*  740 */     for (int i = 0; i < ac59Lst.size(); i++) {
/*  741 */       dto.getClass(); ArchiveQueryDTO.ArchiveMedicalAccountInfoPara p = new ArchiveQueryDTO.ArchiveMedicalAccountInfoPara(dto);
/*  742 */       Ac59 ac59 = ac59Lst.get(i);
/*  743 */       CopyIgnoreProperty.copy(ac59, p);
/*  744 */       p.setHeji(Double.valueOf(Arith.add(p.getAae019().doubleValue(), p.getEke078().doubleValue())));
/*  745 */       pLst.add(p);
/*      */     } 
/*  747 */     dto.setAc59Lst(pLst);
/*  748 */     return dto;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public ArchiveQueryDTO getOrgCollectInfoByEaz058(Long eaz058, Long ead001, Long eaz035) throws AppException {
/*  759 */     HBSession sess = HBUtil.getHBSession();
/*  760 */     String sql = null;
/*      */     
/*  762 */     sql = "select b.aae002,b.aae003,b.aae140,b.aic020,b.eac003,b.aae058,b.aae020,b.aae022,b.aae021,b.aae023,b.aaa115,  a.aac003,c.aab004,b.ezd001,d.aab001 from Ac01 a,Ac43 b,Ae10 c,Ab01 d where a.aac001=b.aac001 and b.aaz001=c.aaz001 and c.aaz001=d.aaz001 and  b.eaz035=" + 
/*  763 */       eaz035 + " and b.eaz058= " + eaz058 + 
/*  764 */       " order by b.aae002 desc";
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  770 */     CommonQueryBS query = new CommonQueryBS();
/*  771 */     query.setConnection(sess.connection());
/*  772 */     query.setQuerySQL(sql);
/*  773 */     Vector<?> vector = query.query();
/*  774 */     Iterator<?> iterator = vector.iterator();
/*  775 */     ArchiveQueryDTO dto = new ArchiveQueryDTO();
/*  776 */     List<ArchiveQueryDTO.ArchiveQueryCollectPara> pLst = new ArrayList<ArchiveQueryDTO.ArchiveQueryCollectPara>();
/*  777 */     if (iterator.hasNext()) {
/*  778 */       while (iterator.hasNext()) {
/*  779 */         HashMap tmp = (HashMap)iterator.next();
/*  780 */         dto.getClass(); ArchiveQueryDTO.ArchiveQueryCollectPara p = new ArchiveQueryDTO.ArchiveQueryCollectPara(dto);
/*  781 */         CopyEventBeanExtends.copyHashMap(tmp, p);
/*  782 */         p.setYear(Long.valueOf(p.getAae003().substring(0, 4)));
/*  783 */         pLst.add(p);
/*      */       } 
/*      */     }
/*      */     
/*  787 */     dto.setAc43Lst(pLst);
/*  788 */     return dto;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Long getPersonOldAgeInsureId(Long aac001) throws AppException {
/*  829 */     HBSession sess = HBUtil.getHBSession();
/*  830 */     Query query = sess.createQuery("from Ac02 a where a.aac001=:aac001  and a.aae140 in (10,11) and a.aac008='4'");
/*  831 */     query.setLong("aac001", aac001.longValue());
/*  832 */     List<Ac02> ac02Lst = query.list();
/*  833 */     if (ac02Lst.size() > 0) {
/*  834 */       return ((Ac02)ac02Lst.get(0)).getAaz159();
/*      */     }
/*  836 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Long getPersonOldAgeInsureId(Long aac001, String aae140) throws AppException {
/*  846 */     HBSession sess = HBUtil.getHBSession();
/*  847 */     Query query = sess.createQuery("from Ac02 a where a.aac001=:aac001  and a.aae140=:aae140 and a.aac008='4'");
/*  848 */     query.setLong("aac001", aac001.longValue());
/*  849 */     query.setString("aae140", aae140);
/*  850 */     List<Ac02> ac02Lst = query.list();
/*  851 */     if (ac02Lst.size() > 0) {
/*  852 */       return ((Ac02)ac02Lst.get(0)).getAaz159();
/*      */     }
/*  854 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Long getPersonMedicalInsureId(Long aac001) throws AppException {
/*  864 */     HBSession sess = HBUtil.getHBSession();
/*  865 */     CommonQueryBS query = new CommonQueryBS();
/*  866 */     query.setConnection(sess.connection());
/*  867 */     query.setQuerySQL("select * from V_Ac02 a where a.aac001=" + aac001 + "  and a.aae140 ='20' and a.aac008='4'");
/*  868 */     Vector<?> vector = query.query();
/*  869 */     Iterator<?> iterator = vector.iterator();
/*  870 */     List<Ac02> hpLst = new ArrayList<Ac02>();
/*  871 */     while (iterator.hasNext()) {
/*      */       
/*  873 */       HashMap tmp = (HashMap)iterator.next();
/*  874 */       Ac02 ac02 = new Ac02();
/*  875 */       CopyIgnoreProperty.copyHashMap(tmp, ac02);
/*  876 */       hpLst.add(ac02);
/*      */     } 
/*  878 */     if (hpLst.size() > 0 && !hpLst.isEmpty()) {
/*  879 */       return ((Ac02)hpLst.get(0)).getAaz159();
/*      */     }
/*  881 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Long getPersonMedicalInsureId2(Long aac001) throws AppException {
/*  891 */     HBSession sess = HBUtil.getHBSession();
/*  892 */     CommonQueryBS query = new CommonQueryBS();
/*  893 */     query.setConnection(sess.connection());
/*  894 */     query.setQuerySQL("select * from V_Ac02 a where a.aac001=" + aac001 + "  and a.aae140 ='25' and a.aac008='4'");
/*  895 */     Vector<?> vector = query.query();
/*  896 */     Iterator<?> iterator = vector.iterator();
/*  897 */     List<Ac02> hpLst = new ArrayList<Ac02>();
/*  898 */     while (iterator.hasNext()) {
/*      */       
/*  900 */       HashMap tmp = (HashMap)iterator.next();
/*  901 */       Ac02 ac02 = new Ac02();
/*  902 */       CopyIgnoreProperty.copyHashMap(tmp, ac02);
/*  903 */       hpLst.add(ac02);
/*      */     } 
/*  905 */     if (hpLst.size() > 0 && !hpLst.isEmpty()) {
/*  906 */       return ((Ac02)hpLst.get(0)).getAaz159();
/*      */     }
/*  908 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Long getPersonMedicalInsureId2(Long aac001, String aae140) throws AppException {
/*  918 */     HBSession sess = HBUtil.getHBSession();
/*  919 */     CommonQueryBS query = new CommonQueryBS();
/*  920 */     query.setConnection(sess.connection());
/*  921 */     query.setQuerySQL("select * from V_Ac02 a where a.aac001=" + aac001 + "  and a.aae140 ='" + aae140 + "' and a.aac008='4' ");
/*  922 */     Vector<?> vector = query.query();
/*  923 */     Iterator<?> iterator = vector.iterator();
/*  924 */     List<Ac02> ac02Lst = new ArrayList<Ac02>();
/*  925 */     while (iterator.hasNext()) {
/*      */       
/*  927 */       HashMap tmp = (HashMap)iterator.next();
/*  928 */       Ac02 ac02 = new Ac02();
/*  929 */       CopyIgnoreProperty.copyHashMap(tmp, ac02);
/*  930 */       ac02Lst.add(ac02);
/*      */     } 
/*  932 */     if (ac02Lst.size() > 0) {
/*  933 */       return ((Ac02)ac02Lst.get(0)).getAaz159();
/*      */     }
/*  935 */     return null;
/*      */   }
/*      */ 
/*      */   
/*      */   public ArchiveregDTO getPersonOldAgeCollectionRelation(Long aaz159) throws AppException {
/*  940 */     HBSession sess = HBUtil.getHBSession();
/*  941 */     Query query = sess.createQuery("from Ac20 a where a.aaz159=:aaz159 and a.aac031='3' order by a.aaz157 desc");
/*  942 */     query.setLong("aaz159", aaz159.longValue());
/*  943 */     List<Ac20> ac20Lst = query.list();
/*  944 */     if (ac20Lst.size() > 0) {
/*  945 */       ArchiveregDTO dto = new ArchiveregDTO();
/*  946 */       Ac20 ac20 = ac20Lst.get(0);
/*  947 */       CopyIgnoreProperty.copy(ac20, dto);
/*  948 */       return dto;
/*      */     } 
/*  950 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Double getProvinceAveragePayBase(Long year) throws AppException {
/*  961 */     Double eaa023 = Double.valueOf((new YearPolicyParaBS()).getYearPolicyPara("02", Long.valueOf(String.valueOf(year.toString()) + "01")));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  966 */     return Double.valueOf(Arith.div(eaa023.doubleValue(), 12.0D, 2));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public KeyAndValueDTO<Double, Double> getAccounttcbf(Long aaz159, String eac165) throws AppException {
/*  980 */     HBSession sess = HBUtil.getHBSession();
/*  981 */     KeyAndValueDTO<Double, Double> dto = new KeyAndValueDTO();
/*  982 */     Query query_1 = sess.createQuery("from Ac02 a where a.aaz159=:aaz159");
/*  983 */     query_1.setLong("aaz159", aaz159.longValue());
/*  984 */     List<Ac02> ac02Lst = query_1.list();
/*  985 */     if (ac02Lst != null && !ac02Lst.isEmpty()) {
/*  986 */       if (((Ac02)ac02Lst.get(0)).getAae140().equalsIgnoreCase("11")) {
/*  987 */         return null;
/*      */       }
/*  989 */       CommonQueryBS query = new CommonQueryBS();
/*  990 */       query.setConnection(sess.connection());
/*  991 */       if (eac165.equalsIgnoreCase("1")) {
/*      */ 
/*      */         
/*  994 */         query.setQuerySQL("select nvl(sum(a.aic020 * decode(b.eab014,'8',0.12,decode(a.aic020,0,decode(substr(a.aae003,0,4),2010,(decode(substr(a.aae003,5,2),1,0.15,2,0.15,3,0.15,0.14)),2009,0.15,2008,0.18,0.20),decode(sign(substr(a.aae003,0,4)-2010),1, round(a.aae020/a.aic020,2),decode(substr(a.aae003,0,4),2010,(decode(substr(a.aae003,5,2),1,0.15,2,0.15,3,0.15,0.14)),2009,0.15,2008,0.18,0.20))))),0) sum,nvl(sum(a.aae020), 0) dwsum from ac43 a,ab01 b where a.aaz001=b.aaz001 and a.eac002 = '0' and a.aae017 = '0' and a.aae078 in ('1', '9') and substr(a.aae003, 0, 4) >= 1998 and a.aaz159 = " + 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */             
/* 1002 */             aaz159 + " group by a.aae140");
/*      */       } else {
/* 1004 */         query.setQuerySQL("select nvl(sum(a.aic020*0.12),0) sum,nvl(sum(a.aae020),0) dwsum from ac43 a where a.eac002='0' and a.aae017='0' and a.aae078 in ('1','9') and substr(a.aae003,0,4)>=1998 and a.aaz159=" + aaz159 + " group by a.aae140");
/*      */       } 
/* 1006 */       Vector<?> vector = query.query();
/* 1007 */       Iterator<?> iterator = vector.iterator();
/* 1008 */       Double accout = Double.valueOf(0.0D);
/* 1009 */       Double dwaccout = Double.valueOf(0.0D);
/* 1010 */       if (iterator.hasNext()) {
/* 1011 */         while (iterator.hasNext()) {
/* 1012 */           HashMap tmp = (HashMap)iterator.next();
/* 1013 */           accout = Double.valueOf(tmp.get("sum").toString());
/* 1014 */           dwaccout = Double.valueOf(tmp.get("dwsum").toString());
/* 1015 */           dto.setKey(accout);
/* 1016 */           dto.setValue(dwaccout);
/*      */         } 
/*      */       } else {
/* 1019 */         return null;
/*      */       } 
/*      */     } else {
/*      */       
/* 1023 */       return null;
/*      */     } 
/* 1025 */     return dto;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public String findEac165(Long aac001) throws AppException {
/* 1031 */     HBSession sess = HBUtil.getHBSession();
/* 1032 */     CommonQueryBS query = new CommonQueryBS();
/* 1033 */     String flag1 = null;
/* 1034 */     query.setConnection(sess.connection());
/* 1035 */     query.setQuerySQL("select Decode(eac165,null,0,1,1,0) eac165 from ac01 where aac001=" + aac001);
/* 1036 */     Vector<?> vector = query.query();
/* 1037 */     Iterator<?> iterator = vector.iterator();
/* 1038 */     if (iterator.hasNext()) {
/* 1039 */       while (iterator.hasNext()) {
/* 1040 */         HashMap tmp = (HashMap)iterator.next();
/* 1041 */         flag1 = tmp.get("eac165").toString();
/*      */       } 
/*      */     } else {
/* 1044 */       throw new AppException("鏁版嵁搴撴病鏈夋浜轰俊鎭?);
/*      */     } 
/* 1046 */     return flag1;
/*      */   }
/*      */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\accountmanage\bs\AccoutPublicBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
