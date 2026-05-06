/*      */ package WEB.com.insigma.siis.local.business.archivesmgmt.comm.bs;
/*      */ 
/*      */ import com.insigma.odin.framework.AppException;
/*      */ import com.insigma.odin.framework.BSSupport;
/*      */ import com.insigma.odin.framework.persistence.HBSession;
/*      */ import com.insigma.odin.framework.persistence.HBTransaction;
/*      */ import com.insigma.odin.framework.persistence.HBUtil;
/*      */ import com.insigma.odin.framework.sys.entity.Operationaudit;
/*      */ import com.insigma.odin.framework.sys.entity.SbdsUserlog;
/*      */ import com.insigma.siis.local.business.accountmanage.bs.StatAccountMaintainDTO;
/*      */ import com.insigma.siis.local.business.accountmanage.entity.Ic02;
/*      */ import com.insigma.siis.local.business.accountmanage.entity.Ic12;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ArchiveregDTO;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelInsuranceBS;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac25;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ae52;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.OrgAccountDTO;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ea06;
/*      */ import com.insigma.siis.local.business.archivesmgmt.cardmgmt.entity.Ac90;
/*      */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.RetirePersonnelAccountDTO;
/*      */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.RuleDefinitionDTO;
/*      */ import com.insigma.siis.local.business.archivesmgmt.comm.entity.Aa08;
/*      */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*      */ import com.insigma.siis.local.business.common.entity.Aa50;
/*      */ import com.insigma.siis.local.business.common.entity.Ae02;
/*      */ import com.insigma.siis.local.business.fundcollect.entity.Aa51;
/*      */ import com.insigma.siis.local.business.medicalmgmt.blacklistmgmt.bs.PersonnelBlacklistBS;
/*      */ import com.insigma.siis.local.business.medicalmgmt.blacklistmgmt.entity.Kc51;
/*      */ import com.insigma.siis.local.business.medicalmgmt.blacklistmgmt.entity.Kc53;
/*      */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*      */ import com.insigma.siis.local.util.DateUtil;
/*      */ import com.insigma.siis.local.util.SysCal;
/*      */ import com.lbs.leaf.cp.util.SysUtil;
/*      */ import java.sql.CallableStatement;
/*      */ import java.sql.Timestamp;
/*      */ import java.util.ArrayList;
/*      */ import java.util.Date;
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
/*      */ public class ArchivesCommonBS
/*      */   extends BSSupport
/*      */ {
/*      */   public static void setTreatmentIsRetire(Long aaz159) throws AppException {
/*   87 */     HBSession sess = HBUtil.getHBSession();
/*   88 */     Ac02 ac02 = (Ac02)sess.load(Ac02.class, aaz159);
/*   89 */     ac02.setEac070("2");
/*   90 */     sess.update(ac02);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void setTreatmentIsByGive(Long aaz159) throws AppException {
/*   99 */     HBSession sess = HBUtil.getHBSession();
/*  100 */     Ac02 ac02 = (Ac02)sess.load(Ac02.class, aaz159);
/*  101 */     ac02.setEac070("3");
/*  102 */     sess.update(ac02);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void setMedicalIsRetire(Long aac001, Long aaz308) throws AppException {
/*  112 */     HBSession sess = HBUtil.getHBSession();
/*      */     
/*  114 */     Query query = sess
/*  115 */       .createQuery("from Ac02 a where a.aac001=:aac001 and a.aac008='1' and aae140 like '2%' ");
/*  116 */     query.setLong("aac001", aac001.longValue());
/*  117 */     List<Ac02> lst = query.list();
/*  118 */     for (int i = 0; i < lst.size(); i++) {
/*  119 */       Ac02 ac02 = lst.get(i);
/*      */       
/*  121 */       ac02.setAaz308(aaz308);
/*  122 */       ac02.setEac070("2");
/*  123 */       ac02.setAaz308(aaz308);
/*      */       
/*  125 */       ac02.setAae011(
/*  126 */           SysUtil.getCacheCurrentUser().getUser().getUsername());
/*      */       
/*  128 */       ac02.setAae036(HBUtil.getSysdate());
/*      */       
/*  130 */       sess.update(ac02);
/*      */     } 
/*      */     
/*  133 */     query = sess.createQuery("from Ac20 a where a.aac001=:aac001    and aae140 like '2%' ");
/*  134 */     query.setLong("aac001", aac001.longValue());
/*  135 */     List<Ac20> lst1 = query.list();
/*  136 */     lst1 = query.list();
/*  137 */     for (int j = 0; j < lst1.size(); j++) {
/*  138 */       Ac20 ac20 = lst1.get(j);
/*      */ 
/*      */       
/*  141 */       if (ac20.getAaz289().longValue() == 2001L || ac20.getAaz289().longValue() == 2003L) {
/*  142 */         ac20.setAaz289(new Long(2002L));
/*      */       }
/*      */       
/*  145 */       if (ac20.getAaz289().longValue() == 2004L) {
/*  146 */         ac20.setAaz289(new Long(2005L));
/*      */       }
/*      */       
/*  149 */       if (ac20.getAaz289().longValue() == 2006L || ac20.getAaz289().longValue() == 2008L) {
/*  150 */         ac20.setAaz289(new Long(2007L));
/*      */       }
/*      */       
/*  153 */       ac20.getAaz289().longValue();
/*      */ 
/*      */ 
/*      */       
/*  157 */       if (ac20.getAaz289().longValue() != 2101L) ac20.getAaz289().longValue();
/*      */ 
/*      */       
/*  160 */       if (ac20.getAaz289().longValue() == 2201L) {
/*  161 */         ac20.setAaz289(new Long(2202L));
/*      */       }
/*  163 */       if (ac20.getAaz289().longValue() == 2301L) {
/*  164 */         ac20.setAaz289(new Long(2302L));
/*      */       }
/*  166 */       ac20.setAaz308(aaz308);
/*  167 */       ac20.setAae011(
/*  168 */           SysUtil.getCacheCurrentUser().getUser().getUsername());
/*      */       
/*  170 */       ac20.setAae036(HBUtil.getSysdate());
/*  171 */       sess.update(ac20);
/*      */     } 
/*  173 */     query = sess.createQuery("from Ac25 a where a.aac001=:aac001   and aae140 like '2%' ");
/*  174 */     query.setLong("aac001", aac001.longValue());
/*  175 */     List<Ac25> lst25 = query.list();
/*  176 */     for (int k = 0; k < lst25.size(); k++) {
/*  177 */       Ac25 ac25 = lst25.get(k);
/*  178 */       if (ac25.getAaz289().longValue() == 2009L) {
/*  179 */         ac25.setAaz289(new Long(2010L));
/*      */       }
/*      */       
/*  182 */       if (ac25.getAaz289().longValue() == 2013L) {
/*  183 */         ac25.setAaz289(new Long(2014L));
/*      */       }
/*  185 */       ac25.setAaz308(aaz308);
/*  186 */       ac25.setAae011(
/*  187 */           SysUtil.getCacheCurrentUser().getUser().getUsername());
/*      */       
/*  189 */       ac25.setAae036(HBUtil.getSysdate());
/*  190 */       sess.update(ac25);
/*      */     } 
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
/*      */   public static void addBlacklist(String aaa121, String aac050, Long aac001, Long aaz159, String aae140, Long eaz029, Long eac091, Long aae030, Long aae035) throws Exception, AppException {
/*  300 */     HBSession sess = HBUtil.getHBSession();
/*  301 */     String hql = "from Aa08 a where ";
/*  302 */     if (aaa121 != null && !aaa121.equals("")) {
/*  303 */       hql = String.valueOf(hql) + "a.aaa121=:aaa121";
/*      */     }
/*  305 */     if (aac050 != null && !aac050.equals("")) {
/*  306 */       hql = String.valueOf(hql) + "a.aac050=:aac050";
/*      */     }
/*  308 */     Query query = sess.createQuery(hql);
/*  309 */     if (aaa121 != null && !aaa121.equals("")) {
/*  310 */       query.setString("aaa121", "aaa121");
/*      */     }
/*  312 */     if (aac050 != null && !aac050.equals("")) {
/*  313 */       query.setString("aac050", aac050);
/*      */     }
/*  315 */     List<Aa08> list = query.list();
/*  316 */     if (list.size() > 0) {
/*  317 */       Aa08 aa08 = list.get(0);
/*  318 */       String eaz028 = aa08.getEaz028();
/*      */       
/*  320 */       String eaz084 = aa08.getEaz084();
/*  321 */       String eaz085 = aa08.getEaz085();
/*  322 */       Date eaz027 = null;
/*      */       
/*  324 */       String ymd = null;
/*  325 */       if (!eaz084.equalsIgnoreCase("0")) {
/*  326 */         SysCal syscal; int opym, ym, eaz084_num = Integer.parseInt(eaz084);
/*  327 */         switch (eaz084_num) {
/*      */           case 1:
/*  329 */             eaz027 = HBUtil.getSysdate();
/*      */             break;
/*      */           case 2:
/*  332 */             syscal = new SysCal();
/*  333 */             opym = syscal.getOpym().intValue();
/*  334 */             ym = Integer.parseInt(aae035.toString().substring(0, 6));
/*  335 */             if (opym > ym) {
/*  336 */               eaz027 = HBUtil.getSysdate(); break;
/*  337 */             }  if (opym == ym) {
/*  338 */               ymd = DateUtil.addMonths(ym, 1) + "01";
/*  339 */               eaz027 = DateUtil.stringToDate(DateUtil.numDateToStr(
/*  340 */                     Long.valueOf(ymd)), "yyyy-MM-dd");
/*      */             }  break;
/*      */         } 
/*      */       } else {
/*  344 */         int eaz085_num = Integer.parseInt(eaz085);
/*  345 */         switch (eaz085_num) {
/*      */           case 1:
/*  347 */             eaz027 = new Date(); break;
/*      */         } 
/*      */       } 
/*  350 */       String aae011 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/*  351 */       PersonnelBlacklistBS.addBlacklist(aac001, aaz159, aae140, eaz028, 
/*  352 */           new Timestamp(eaz027.getTime()), eaz029, eac091, aae011, 
/*  353 */           new Timestamp(HBUtil.getSysdate().getTime()));
/*      */     } 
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
/*      */   public static RuleDefinitionDTO getRuleDefinition(String aac050, String aae140) throws AppException {
/*  366 */     HBSession sess = HBUtil.getHBSession();
/*  367 */     Query query_all = sess
/*  368 */       .createQuery("from Ea06 e where e.aac050=:aac050");
/*  369 */     query_all.setString("aac050", aac050);
/*  370 */     List<Ea06> ea06Lst_all = query_all.list();
/*  371 */     RuleDefinitionDTO dto = null;
/*  372 */     for (int i = 0; i < ea06Lst_all.size(); i++) {
/*  373 */       Ea06 ea06 = ea06Lst_all.get(i);
/*  374 */       String aae140_characterstring = ((Ea06)ea06Lst_all.get(i))
/*  375 */         .getAae140();
/*  376 */       String[] aae140_data = (String[])null;
/*  377 */       if (aae140_characterstring.indexOf(",") >= 0) {
/*  378 */         aae140_data = aae140_characterstring.split(",");
/*  379 */         for (int j = 0; j < aae140_data.length; j++) {
/*  380 */           if (aae140_data[j].equalsIgnoreCase(aae140)) {
/*  381 */             dto = new RuleDefinitionDTO();
/*  382 */             CopyIgnoreProperty.copy(ea06, dto);
/*  383 */             return dto;
/*      */           } 
/*      */         } 
/*      */       } else {
/*  387 */         dto = new RuleDefinitionDTO();
/*  388 */         CopyIgnoreProperty.copy(ea06, dto);
/*      */       } 
/*      */     } 
/*  391 */     return dto;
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
/*      */   public static Boolean checkFillCharge(String aaa121, String aae140) throws AppException {
/*  403 */     HBSession sess = HBUtil.getHBSession();
/*  404 */     Query query = sess.createQuery("from Aa51 a where a.aaa121=:aaa121 and a.aae140=:aae140");
/*  405 */     query.setString("aaa121", aaa121);
/*  406 */     query.setString("aae140", aae140);
/*  407 */     List<Aa51> lst = query.list();
/*  408 */     if (lst.size() > 0) {
/*  409 */       return Boolean.valueOf(true);
/*      */     }
/*  411 */     return Boolean.valueOf(false);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String getBusLogName(Long aaz002) throws AppException {
/*  421 */     HBSession sess = HBUtil.getHBSession();
/*  422 */     Ae02 ae02 = (Ae02)sess.load(Ae02.class, aaz002);
/*  423 */     return ae02.getAaa121();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Long getBusLogID(Long aaz308) throws AppException {
/*  433 */     HBSession sess = HBUtil.getHBSession();
/*  434 */     Aa50 aa50 = (Aa50)sess.load(Aa50.class, aaz308);
/*  435 */     return aa50.getAaz002();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static List<ArchiveregDTO.ArchiveInsurePara> getPersonnelInsuranceInfo(Long aac001) throws AppException {
/*  445 */     PersonnelInsuranceBS bs = new PersonnelInsuranceBS();
/*  446 */     return bs.getPersonnelInsuranceInfo(aac001, null, null, null);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static List<RetirePersonnelAccountDTO> getRetirePersonnelAccount(Long aaz159) throws AppException {
/*  457 */     HBSession sess = HBUtil.getHBSession();
/*  458 */     Query query = sess.createQuery("from Ic12 i where i.aaz159=:aaz159 and i.aae001=(select max (a.aae001) from Ic12 a where a.aaz159=:aaz159)");
/*      */     
/*  460 */     query.setLong("aaz159", aaz159.longValue());
/*  461 */     List<Ic12> ic12Lst = query.list();
/*  462 */     List<RetirePersonnelAccountDTO> retireDtoLst = new ArrayList<RetirePersonnelAccountDTO>();
/*  463 */     for (int i = 0; i < ic12Lst.size(); i++) {
/*  464 */       Ic12 ic12 = ic12Lst.get(i);
/*  465 */       RetirePersonnelAccountDTO dto = new RetirePersonnelAccountDTO();
/*  466 */       CopyIgnoreProperty.copy(ic12, dto);
/*  467 */       retireDtoLst.add(dto);
/*      */     } 
/*  469 */     return retireDtoLst;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static List<StatAccountMaintainDTO> getIncumbencyPersonnelAccount(Long aaz159) throws AppException {
/*  479 */     HBSession sess = HBUtil.getHBSession();
/*  480 */     Query query = sess.createQuery("from Ic02 i where i.aaz159=:aaz159 and i.aae001=(select max (a.aae001) from Ic02 a where a.aaz159=:aaz159)");
/*      */     
/*  482 */     query.setLong("aaz159", aaz159.longValue());
/*  483 */     List<Ic02> ic02Lst = query.list();
/*  484 */     List<StatAccountMaintainDTO> incumbencyDtoLst = new ArrayList<StatAccountMaintainDTO>();
/*  485 */     for (int i = 0; i < ic02Lst.size(); i++) {
/*  486 */       Ic02 ic02 = ic02Lst.get(i);
/*  487 */       StatAccountMaintainDTO dto = new StatAccountMaintainDTO();
/*  488 */       CopyIgnoreProperty.copy(ic02, dto);
/*  489 */       incumbencyDtoLst.add(dto);
/*      */     } 
/*  491 */     return incumbencyDtoLst;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static List<StatAccountMaintainDTO> getIncumbencyPersonnelAccount2(Long aaz159, Long aae001) throws AppException {
/*  501 */     HBSession sess = HBUtil.getHBSession();
/*  502 */     Query query = sess.createQuery("from Ic02 i where i.aaz159=:aaz159 and i.aae001=:aae001 ");
/*  503 */     query.setLong("aaz159", aaz159.longValue());
/*  504 */     query.setLong("aae001", aae001.longValue());
/*  505 */     List<Ic02> ic02Lst = query.list();
/*  506 */     List<StatAccountMaintainDTO> incumbencyDtoLst = new ArrayList<StatAccountMaintainDTO>();
/*  507 */     for (int i = 0; i < ic02Lst.size(); i++) {
/*  508 */       Ic02 ic02 = ic02Lst.get(i);
/*  509 */       StatAccountMaintainDTO dto = new StatAccountMaintainDTO();
/*  510 */       CopyIgnoreProperty.copy(ic02, dto);
/*  511 */       incumbencyDtoLst.add(dto);
/*      */     } 
/*  513 */     return incumbencyDtoLst;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static List<StatAccountMaintainDTO> getIncumbencyPersonnelAccount3(Long aaz159, Long aae001) throws AppException {
/*  524 */     HBSession sess = HBUtil.getHBSession();
/*  525 */     Query query = sess.createQuery("from Ic02 i where i.aaz159=:aaz159 and i.aaa119='17' and i.aae001=:aae001 ");
/*  526 */     query.setLong("aaz159", aaz159.longValue());
/*  527 */     query.setLong("aae001", aae001.longValue());
/*  528 */     List<Ic02> ic02Lst = query.list();
/*  529 */     List<StatAccountMaintainDTO> incumbencyDtoLst = new ArrayList<StatAccountMaintainDTO>();
/*  530 */     for (int i = 0; i < ic02Lst.size(); i++) {
/*  531 */       Ic02 ic02 = ic02Lst.get(i);
/*  532 */       StatAccountMaintainDTO dto = new StatAccountMaintainDTO();
/*  533 */       CopyIgnoreProperty.copy(ic02, dto);
/*  534 */       incumbencyDtoLst.add(dto);
/*      */     } 
/*  536 */     return incumbencyDtoLst;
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
/*      */   public static List<OrgAccountDTO> getBankAccountInfo(Long aaz001, String aaa082) throws AppException {
/*  548 */     HBSession sess = HBUtil.getHBSession();
/*  549 */     Query query = sess.createQuery("from Ae52 a where a.aaz001=:aaz001 and a.aaa082=:aaa082 order by a.aaz311 desc");
/*  550 */     query.setLong("aaz001", aaz001.longValue());
/*  551 */     query.setString("aaa082", aaa082);
/*  552 */     List<Ae52> ae52Lst = query.list();
/*  553 */     List<OrgAccountDTO> BankLst = new ArrayList<OrgAccountDTO>();
/*  554 */     for (int i = 0; i < ae52Lst.size(); i++) {
/*  555 */       Ae52 ae52 = ae52Lst.get(i);
/*  556 */       OrgAccountDTO dto = new OrgAccountDTO();
/*  557 */       CopyIgnoreProperty.copy(ae52, dto);
/*  558 */       BankLst.add(dto);
/*      */     } 
/*  560 */     return BankLst;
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
/*      */   public static void balanceenterAccount(Long eaz058, Long aae228, String aae078) throws AppException {
/*      */     try {
/*  600 */       HBSession sess = HBUtil.getHBSession();
/*  601 */       sess.flush();
/*  602 */       CallableStatement proc = sess.connection().prepareCall("{ call SBP_ACCOUNT.p_Balanceenteraccount(?,?,?,?,?,?) }");
/*  603 */       proc.setLong(1, eaz058.longValue());
/*  604 */       proc.setLong(2, aae228.longValue());
/*  605 */       proc.setString(3, aae078);
/*  606 */       proc.setString(4, SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  607 */       proc.registerOutParameter(5, 4);
/*  608 */       proc.registerOutParameter(6, 12);
/*  609 */       proc.execute();
/*  610 */       if (proc.getInt(5) < 0) {
/*  611 */         throw new AppException("琛ョ即瑙嗗悓鍒板笎:" + proc.getString(6));
/*      */       }
/*  613 */       if (proc != null) {
/*  614 */         proc.close();
/*      */       }
/*  616 */     } catch (Exception e) {
/*  617 */       if (e instanceof AppException) {
/*  618 */         throw (AppException)e;
/*      */       }
/*  620 */       throw new AppException("琛ョ即瑙嗗悓鍒板笎!", e);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void setMediclPersonState() throws AppException {
/*      */     try {
/*  630 */       HBSession sess = HBUtil.getHBSession();
/*  631 */       sess.flush();
/*  632 */       CallableStatement proc = sess.connection().prepareCall("{ call Test_Ac10.Updateac10(?,?) }");
/*  633 */       proc.registerOutParameter(1, 4);
/*  634 */       proc.registerOutParameter(2, 12);
/*  635 */       proc.execute();
/*  636 */       if (proc.getInt(1) < 0) {
/*  637 */         throw new AppException("鎻掑叆鍖讳繚浜哄憳绫诲埆鍑洪敊:" + proc.getString(2));
/*      */       }
/*  639 */       if (proc != null) {
/*  640 */         proc.close();
/*      */       }
/*  642 */     } catch (Exception e) {
/*  643 */       if (e instanceof AppException) {
/*  644 */         throw (AppException)e;
/*      */       }
/*  646 */       throw new AppException("鎻掑叆鍖讳繚浜哄憳绫诲埆鍑洪敊", e);
/*      */     } 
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
/*      */   public static <entityName> List<entityName> getEventInfoByAaz002ForEveryEvent(Long aaz002, int rownum, entityName entity, String tableName) throws AppException {
/* 1048 */     HBSession sess = HBUtil.getHBSession();
/* 1049 */     String hql = null;
/* 1050 */     if (rownum == 1) {
/* 1051 */       hql = "from " + tableName + " a where a.aaz308 =(select b.aaz308 from Aa50 b where b.aaz002=:aaz002 and b.aaz309='" + tableName.toUpperCase() + "' and rownum='1')";
/*      */     } else {
/* 1053 */       hql = "from " + tableName + " a where a.aaz308 in (select b.aaz308 from Aa50 b where b.aaz002=:aaz002 and b.aaz309='" + tableName.toUpperCase() + "')";
/*      */     } 
/*      */     
/* 1056 */     Query query = sess.createQuery(hql);
/* 1057 */     query.setLong("aaz002", aaz002.longValue());
/* 1058 */     List<entityName> entityNameLst = query.list();
/* 1059 */     return entityNameLst;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static <entityName> List<entityName> getQueryInfoByManulHQL(String hql) throws AppException {
/* 1070 */     HBSession sess = HBUtil.getHBSession();
/* 1071 */     Query query = sess.createQuery(hql);
/* 1072 */     List<entityName> lst = query.list();
/* 1073 */     return lst;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static List<HashMap> getQueryInfoByManulSQL(String sql) throws AppException {
/* 1084 */     HBSession sess = HBUtil.getHBSession();
/* 1085 */     CommonQueryBS query = new CommonQueryBS();
/* 1086 */     query.setConnection(sess.connection());
/* 1087 */     query.setQuerySQL(sql);
/* 1088 */     Vector<?> vector = query.query();
/* 1089 */     Iterator<?> iterator = vector.iterator();
/* 1090 */     List<HashMap> hmLst = new ArrayList<HashMap>();
/* 1091 */     while (iterator.hasNext()) {
/*      */       
/* 1093 */       HashMap tmp = (HashMap)iterator.next();
/* 1094 */       hmLst.add(tmp);
/*      */     } 
/* 1096 */     return hmLst;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void operationAudit(Long aaz002, String aac001, String aaz001, String functionId) throws AppException {
/* 1107 */     HBSession sess = HBUtil.getHBSession();
/* 1108 */     Operationaudit audit = new Operationaudit();
/* 1109 */     Long opseno = Long.valueOf(HBUtil.getSequence("SB_OPSENO"));
/* 1110 */     audit.setOpseno(opseno);
/* 1111 */     audit.setSeno(aaz002);
/* 1112 */     audit.setAuflag("1");
/* 1113 */     sess.save(audit);
/* 1114 */     SbdsUserlog log = new SbdsUserlog();
/* 1115 */     log.setOpseno(opseno);
/* 1116 */     log.setAac001(aac001);
/* 1117 */     log.setAab001(aaz001);
/* 1118 */     log.setFunctionid(functionId);
/* 1119 */     log.setAae002(Integer.valueOf(Integer.parseInt(DateUtil.sysDateToNum().toString().substring(0, 6))));
/* 1120 */     log.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 1121 */     log.setAae036(HBUtil.getSysdate());
/* 1122 */     log.setEae024("0");
/* 1123 */     sess.save(log);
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
/*      */   public static void handMadeAddBlacklist(Long aac001) throws AppException {
/* 1137 */     HBSession sess = HBUtil.getHBSession();
/* 1138 */     HBTransaction trans = sess.beginTransaction();
/* 1139 */     Query query = sess.createQuery("from Ac02 a where a.aac001=:aac001 and a.aac008='1' and a.aae140='20'");
/* 1140 */     query.setLong("aac001", aac001.longValue());
/* 1141 */     Ac02 ac02 = (Ac02)query.uniqueResult();
/* 1142 */     Kc53 kc53 = new Kc53();
/* 1143 */     kc53.setAac001(aac001);
/* 1144 */     kc53.setAae011("鍚庡彴鏇存柊");
/* 1145 */     kc53.setAae013("瀵煎叆鐨勮€佹暟鎹腑榛戝悕鍗曟病瀵艰繃鏉?);
/* 1146 */     kc53.setAae036(HBUtil.getSysdate());
/* 1147 */     kc53.setAaz159(ac02.getAaz159());
/*      */     
/* 1149 */     kc53.setAaz308(Long.valueOf(HBUtil.getSequence("SQ_AAZ308")));
/*      */ 
/*      */ 
/*      */     
/* 1153 */     String sql = "select max(aae003) as aae003 from ac43 where aae140='20' and aac001=" + aac001;
/* 1154 */     List<HashMap> hpLst = getQueryInfoByManulSQL(sql);
/* 1155 */     if (hpLst.size() > 0) {
/* 1156 */       HashMap hp = hpLst.get(0);
/* 1157 */       if (hp.get("aae003") == null) {
/* 1158 */         kc53.setEaa033(DateUtil.stringToDate(String.valueOf(DateUtil.sysDateToNum().toString().substring(0, 4)) + "0101", "yyyyMMdd"));
/*      */       } else {
/* 1160 */         String aae003 = hp.get("aae003").toString();
/* 1161 */         DateUtil.addMonths(Integer.parseInt(aae003), 1);
/* 1162 */         kc53.setEaa033(DateUtil.stringToDate(DateUtil.addMonths(Integer.parseInt(aae003), 1) + "01", "yyyyMMdd"));
/*      */       } 
/*      */     } else {
/* 1165 */       kc53.setEaa033(DateUtil.stringToDate(String.valueOf(DateUtil.sysDateToNum().toString().substring(0, 6)) + "01", "yyyyMMdd"));
/*      */     } 
/* 1167 */     kc53.setEae020("20");
/* 1168 */     kc53.setEaz025("3");
/* 1169 */     kc53.setEaz026("1");
/* 1170 */     sess.save(kc53);
/* 1171 */     trans.commit();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void setMediclPersonState(Long aac001, Long aae030, String akc021) throws AppException {
/*      */     try {
/* 1183 */       HBSession sess = HBUtil.getHBSession();
/* 1184 */       sess.flush();
/* 1185 */       CallableStatement proc = sess.connection().prepareCall("{ call Sim_Medicare.P_UpdateMedType(?,?,?,?,?,?) }");
/* 1186 */       proc.setLong(1, aac001.longValue());
/* 1187 */       proc.setString(2, akc021);
/* 1188 */       proc.setLong(3, aae030.longValue());
/* 1189 */       proc.setString(4, SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 1190 */       proc.registerOutParameter(5, 4);
/* 1191 */       proc.registerOutParameter(6, 12);
/* 1192 */       proc.execute();
/* 1193 */       if (proc.getInt(5) < 0) {
/* 1194 */         throw new AppException("淇敼鍖讳繚浜哄憳绫诲埆鍑洪敊:" + proc.getString(6));
/*      */       }
/* 1196 */       if (proc != null) {
/* 1197 */         proc.close();
/*      */       }
/* 1199 */     } catch (Exception e) {
/* 1200 */       if (e instanceof AppException) {
/* 1201 */         throw (AppException)e;
/*      */       }
/* 1203 */       throw new AppException("淇敼鍖讳繚浜哄憳绫诲埆鍑洪敊", e);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void setPersonTownInsureIsTerminate(Long aac001) throws AppException {
/* 1214 */     HBSession sess = HBUtil.getHBSession();
/* 1215 */     PersonnelInsuranceBS bs = new PersonnelInsuranceBS();
/* 1216 */     List<ArchiveregDTO.ArchiveInsurePara> pLst = bs.getPersonnelInsuranceInfo(aac001, "1", "4", "23");
/* 1217 */     if (pLst.size() == 0) {
/* 1218 */       pLst = bs.getPersonnelInsuranceInfo(aac001, "1", "1", "23");
/*      */     }
/* 1220 */     if (pLst.size() > 0) {
/* 1221 */       ArchiveregDTO.ArchiveInsurePara p = pLst.get(0);
/* 1222 */       Ac20 ac20 = (Ac20)sess.load(Ac20.class, p.getAaz157());
/* 1223 */       ac20.setAac031("3");
/* 1224 */       sess.update(ac20);
/* 1225 */       Query query_kc51 = sess.createQuery("from Kc51 k where k.ekz004=(select max(b.ekz004) from Kc51 b where b.aac001=:aac001 and b.aae100='1')");
/*      */       
/* 1227 */       query_kc51.setLong("aac001", aac001.longValue());
/* 1228 */       Kc51 kc51 = (Kc51)query_kc51.uniqueResult();
/* 1229 */       kc51.setAkc021("11");
/* 1230 */       sess.update(kc51);
/*      */     } 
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void setRetirePersonOrgId(Long aac001, Long aaz001) throws AppException {
/* 1393 */     HBSession sess = HBUtil.getHBSession();
/* 1394 */     Query query = sess.createQuery("from Ac20 a where a.aaz159 in (select b.aaz159 from Ac02 b where b.aac008='1' and b.eac070<>'0' and b.aac001=:aac001) and a.aac031 in ('1','4')");
/* 1395 */     query.setLong("aac001", aac001.longValue());
/* 1396 */     List<Ac20> ac20Lst = query.list();
/* 1397 */     for (int i = 0; i < ac20Lst.size(); i++) {
/* 1398 */       Ac20 ac20 = ac20Lst.get(i);
/* 1399 */       ac20.setAaz001(aaz001);
/* 1400 */       sess.update(ac20);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void setRetirePersonTownInsure(Long aac001, String eac070) throws AppException {
/*      */     try {
/* 1413 */       HBSession sess = HBUtil.getHBSession();
/* 1414 */       sess.flush();
/* 1415 */       CallableStatement proc = sess.connection().prepareCall("{ call Test_Ac10.Insertinsureforretire(?,?,?,?) }");
/* 1416 */       proc.setLong(1, aac001.longValue());
/* 1417 */       proc.setString(2, eac070);
/* 1418 */       proc.registerOutParameter(3, 4);
/* 1419 */       proc.registerOutParameter(4, 12);
/* 1420 */       proc.execute();
/* 1421 */       if (proc.getInt(3) < 0) {
/* 1422 */         throw new AppException("鎻掑叆鍩庨晣鑱屽伐琛ュ姪鍑洪敊:" + proc.getString(4));
/*      */       }
/* 1424 */       if (proc != null) {
/* 1425 */         proc.close();
/*      */       }
/* 1427 */     } catch (Exception e) {
/* 1428 */       if (e instanceof AppException) {
/* 1429 */         throw (AppException)e;
/*      */       }
/* 1431 */       throw new AppException("鎻掑叆鍩庨晣鑱屽伐琛ュ姪鍑洪敊", e);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void updateBlackListInfo(Long aac001) throws AppException {
/* 1441 */     HBSession sess = HBUtil.getHBSession();
/* 1442 */     HBTransaction trans = sess.beginTransaction();
/* 1443 */     Query query = sess.createQuery("from Kc53 a where a.aaz159 = (select b.aaz159 from Ac02 b where b.aac001=:aac001 and b.aae140='20' and b.aac008='1') and a.eaz025='1' and a.eaz026='1'");
/*      */     
/* 1445 */     query.setLong("aac001", aac001.longValue());
/* 1446 */     Kc53 kc53 = (Kc53)query.uniqueResult();
/* 1447 */     if (kc53 != null) {
/* 1448 */       kc53.setEaz026("0");
/* 1449 */       kc53.setEaa034(HBUtil.getSysdate());
/* 1450 */       sess.update(kc53);
/*      */     } 
/* 1452 */     trans.commit();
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
/*      */   public List<Object> getMedicalCollectNotConcatenationInfo(Long aac001, Long aae003) throws AppException {
/* 1465 */     SysCal sysCal = new SysCal();
/* 1466 */     Long opym = sysCal.getOpym();
/* 1467 */     if (aae003.intValue() == opym.intValue()) {
/* 1468 */       aae003 = Long.valueOf(DateUtil.addMonths(aae003.intValue(), -1));
/*      */     }
/* 1470 */     String sql1 = "select nvl(min(aae003),0) first,nvl(max(aae003),0) end from ac43 where aac001=" + aac001 + " and aae140='20' and eac002='0' and aaa115 not in ('2','6') and aae003<=" + aae003;
/* 1471 */     String sql2 = "select nvl(sum(eac003),0) eac003 from ac43 where aac001=" + aac001 + " and aae140='20' and eac002='0' and aae078 <>'0' and aaa115 not in ('2','6') and aae003<=" + aae003;
/* 1472 */     String sql3 = "select nvl(((to_number(substr(max(aae003),1,4))-to_number(substr(min(aae003),1,4)))*12+to_number(substr(max(aae003),5,6))-to_number(substr(min(aae003),5,6))+1),0) eac003 from ac43 where aac001=" + 
/* 1473 */       aac001 + " and aae140='20' and eac002='0' and aaa115 not in ('2','6') and aae003<=" + aae003;
/*      */ 
/*      */     
/* 1476 */     List<HashMap> hpLst1 = getQueryInfoByManulSQL(sql1);
/* 1477 */     List<HashMap> hpLst2 = getQueryInfoByManulSQL(sql2);
/* 1478 */     List<HashMap> hpLst3 = getQueryInfoByManulSQL(sql3);
/*      */     
/* 1480 */     List<Object> hpLst = new ArrayList();
/* 1481 */     hpLst.add(0, Boolean.valueOf(false));
/* 1482 */     Long first = null;
/* 1483 */     Long end = null;
/* 1484 */     if (hpLst1.size() > 0) {
/* 1485 */       HashMap hp = hpLst1.get(0);
/* 1486 */       first = Long.valueOf(hp.get("first").toString());
/* 1487 */       end = Long.valueOf(hp.get("end").toString());
/*      */     } 
/*      */     
/* 1490 */     Long aae003_fromsql2 = null;
/* 1491 */     Long aae003_fromsql3 = null;
/* 1492 */     if (hpLst2.size() > 0) {
/* 1493 */       HashMap hp = hpLst2.get(0);
/* 1494 */       aae003_fromsql2 = Long.valueOf(hp.get("eac003").toString());
/*      */     } 
/* 1496 */     if (hpLst3.size() > 0) {
/* 1497 */       HashMap hp = hpLst3.get(0);
/* 1498 */       aae003_fromsql3 = Long.valueOf(hp.get("eac003").toString());
/*      */     } 
/* 1500 */     String sql4 = "select nvl(aae003,0) aae003 from ac43 where aac001=" + aac001 + " " + 
/* 1501 */       "and aae140='20' and eac002='0' and aaa115 not in ('2','6') and aae078 <>'0' and aae003<=" + aae003;
/*      */     
/* 1503 */     List<HashMap> hpLst4 = getQueryInfoByManulSQL(sql4);
/* 1504 */     List<Object> lst5 = new ArrayList();
/* 1505 */     Long aae003_first = first;
/* 1506 */     if (end.intValue() < aae003.intValue()) {
/* 1507 */       end = aae003;
/*      */     }
/* 1509 */     while (aae003_first.intValue() <= end.intValue()) {
/* 1510 */       lst5.add(aae003_first);
/* 1511 */       aae003_first = Long.valueOf(DateUtil.addMonths(aae003_first.intValue(), 1));
/*      */     } 
/*      */ 
/*      */     
/* 1515 */     String msgInfo = "璧峰搴斿緛骞存湀:" + first + ",鏈€杩戝簲寰佸勾鏈?" + end + "銆?;
/* 1516 */     msgInfo = String.valueOf(msgInfo) + "瀹為檯缂磋垂鐨勬湀鏁?" + aae003_fromsql2 + ",褰撳墠搴旂即璐圭殑鏈堟暟:" + aae003_fromsql3 + "銆?;
/* 1517 */     String aae003info = "鏈即璐瑰勾鏈堟槑缁?";
/* 1518 */     for (int i = 0; i < lst5.size(); i++) {
/* 1519 */       Long ym = (Long)lst5.get(i);
/* 1520 */       for (int j = 0; j < hpLst4.size(); j++) {
/* 1521 */         HashMap hp = hpLst4.get(j);
/* 1522 */         Long aae003_query = Long.valueOf(hp.get("aae003").toString());
/* 1523 */         if (ym.intValue() == aae003_query.intValue()) {
/* 1524 */           lst5.remove(i);
/* 1525 */           i--; break;
/*      */         } 
/* 1527 */         if (j == hpLst4.size() - 1) {
/* 1528 */           if (i == 0) {
/* 1529 */             aae003info = String.valueOf(aae003info) + ym;
/*      */           } else {
/* 1531 */             aae003info = String.valueOf(aae003info) + " : " + ym;
/*      */           } 
/*      */         }
/*      */       } 
/*      */     } 
/* 1536 */     if (!aae003info.equalsIgnoreCase("鏈即璐瑰勾鏈堟槑缁?")) {
/* 1537 */       hpLst.add(0, Boolean.valueOf(true));
/*      */     }
/* 1539 */     msgInfo = String.valueOf(msgInfo) + aae003info;
/* 1540 */     hpLst.add(1, msgInfo);
/*      */     
/* 1542 */     return hpLst;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void terminateCard(Long aac001) throws AppException {
/* 1552 */     HBSession sess = HBUtil.getHBSession();
/* 1553 */     Query query_ac02 = sess.createQuery("from Ac02 a where a.aac001=:aac001 and a.aac008='1' and a.aae140 in ('10','11','20')");
/* 1554 */     query_ac02.setLong("aac001", aac001.longValue());
/* 1555 */     List<Ac02> ac02Lst = query_ac02.list();
/* 1556 */     if (ac02Lst.size() == 0) {
/* 1557 */       Query query = sess.createQuery("from Ac90 a where a.id.aac001=:aac001 and a.eac054 not in ('3','4')");
/* 1558 */       query.setLong("aac001", aac001.longValue());
/* 1559 */       List<Ac90> ac90Lst = query.list();
/* 1560 */       for (int i = 0; i < ac90Lst.size(); i++) {
/* 1561 */         Ac90 ac90 = ac90Lst.get(i);
/* 1562 */         ac90.setEac054("4");
/* 1563 */         sess.save(ac90);
/*      */       } 
/*      */     } 
/*      */   }
/*      */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\comm\bs\ArchivesCommonBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
