/*      */ package WEB.com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs;
/*      */ import com.insigma.odin.framework.AppException;
/*      */ import com.insigma.odin.framework.comm.CodeManager;
/*      */ import com.insigma.odin.framework.persistence.HBSession;
/*      */ import com.insigma.odin.framework.persistence.HBTransaction;
/*      */ import com.insigma.odin.framework.persistence.HBUtil;
/*      */ import com.insigma.odin.framework.util.Arith;
/*      */ import com.insigma.odin.framework.util.BeanUtil;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ArchiveQueryDTO;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PeopertyDTO;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonInsuranceDTO;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicDTO;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelShuXingDTO;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PropertyAlterDTO;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.RetireInfoDTO;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac10;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20ac25;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20ac25Id;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac34;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac38;
/*      */ import com.insigma.siis.local.business.benefitpay.bs.BankAccountInfoBS;
/*      */ import com.insigma.siis.local.business.benefitpay.bs.LandlessInfoDTO;
/*      */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*      */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*      */ import com.insigma.siis.local.business.common.bs.YearPolicyParaBS;
/*      */ import com.insigma.siis.local.business.common.entity.Ab01;
/*      */ import com.insigma.siis.local.business.common.entity.Ac01;
/*      */ import com.insigma.siis.local.business.common.entity.Ae10;
/*      */ import com.insigma.siis.local.business.finance.entity.Ad10;
/*      */ import com.insigma.siis.local.business.fundcollect.bs.Aa51DTO;
/*      */ import com.insigma.siis.local.business.fundcollect.bs.Ac43DTO;
/*      */ import com.insigma.siis.local.business.fundcollect.bs.Ac45DTO;
/*      */ import com.insigma.siis.local.business.fundcollect.bs.PersonnelCollectBS;
/*      */ import com.insigma.siis.local.business.fundcollect.bs.SubsequentCollectionCalculateIntFace;
/*      */ import com.insigma.siis.local.business.fundcollect.bs.SubsequentCollectionDTO;
/*      */ import com.insigma.siis.local.business.fundcollect.entity.Aa52;
/*      */ import com.insigma.siis.local.business.fundcollect.entity.Ac43;
/*      */ import com.insigma.siis.local.business.fundcollect.entity.Ac45;
/*      */ import com.insigma.siis.local.business.medicalmgmt.blacklistmgmt.entity.Kc51;
/*      */ import com.insigma.siis.local.business.oldage.bs.OldAgeElementComparator;
/*      */ import com.insigma.siis.local.business.oldage.bs.OldAgeElementDTO;
/*      */ import com.insigma.siis.local.business.oldage.entity.Ic10;
/*      */ import com.insigma.siis.local.business.oldage.entity.Ic13;
/*      */ import com.insigma.siis.local.business.oldage.entity.Ic13Id;
/*      */ import com.insigma.siis.local.business.oldage.entity.Ica2;
/*      */ import com.insigma.siis.local.business.oldage.entity.Ica2Id;
/*      */ import com.insigma.siis.local.module.fundcollection.financedealwith.Ac38DTO;
/*      */ import com.insigma.siis.local.module.insuredmgmt.archivereg.PersonAccountDTO;
/*      */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac02DTO;
/*      */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac20DTO;
/*      */ import com.insigma.siis.local.module.insuredmgmt.insurereg.AddRegNewReadDTO;
/*      */ import com.insigma.siis.local.module.insuredmgmt.insurereg.CheckAae140DTO;
/*      */ import com.insigma.siis.local.util.CopyEventBean;
/*      */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*      */ import com.insigma.siis.local.util.DateUtil;
/*      */ import com.insigma.siis.local.util.FourParameter;
/*      */ import com.insigma.siis.local.util.KeyAndValueDTO;
/*      */ import com.insigma.siis.local.util.SysCal;
/*      */ import java.sql.Connection;
/*      */ import java.sql.PreparedStatement;
/*      */ import java.sql.SQLException;
/*      */ import java.util.ArrayList;
/*      */ import java.util.Collections;
/*      */ import java.util.HashMap;
/*      */ import java.util.Iterator;
/*      */ import java.util.LinkedList;
/*      */ import java.util.List;
/*      */ import java.util.Vector;
/*      */ import java.util.regex.Matcher;
/*      */ import java.util.regex.Pattern;
/*      */ import org.hibernate.Query;
/*      */ import org.hibernate.SQLQuery;
/*      */ 
/*      */ public class ShuXingAlterBS extends BSSupport {
/*      */   public void getEac151(Long aac001, String eac151) throws AppException {
/*   78 */     HBSession session = HBUtil.getHBSession();
/*   79 */     Connection connection = null;
/*   80 */     PreparedStatement statementinsert = null;
/*   81 */     String insertSql = " Merge Into ac10 a Using (Select * From ac10 Where aac001=? and aac155='EAC151' and aac156=?) b On (a.aac001 = b.aac001 And a.aac156 = b.aac156 and a.aac155 ='EAC151') When Matched Then Update ac10 set aac156=? where aac001=? and aac155='EAC151' When Not Matched Then Insert Values (Sq_Aaz305.Nextval,?,'EAC151',?, 0) ";
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*   86 */     CommonQueryBS common = new CommonQueryBS();
/*      */     try {
/*   88 */       connection = session.connection();
/*   89 */       connection.setAutoCommit(false);
/*   90 */       statementinsert = common.getPreparedStatement(connection, insertSql);
/*   91 */       session.flush();
/*      */       
/*   93 */       statementinsert.setObject(1, aac001);
/*   94 */       statementinsert.setObject(2, eac151);
/*   95 */       statementinsert.setObject(3, eac151);
/*   96 */       statementinsert.setObject(4, aac001);
/*   97 */       statementinsert.setObject(5, aac001);
/*   98 */       statementinsert.setObject(5, eac151);
/*      */       
/*  100 */       session.flush();
/*  101 */       statementinsert.executeBatch();
/*  102 */     } catch (SQLException e) {
/*  103 */       common.isColse();
/*  104 */       throw new AppException("", e);
/*      */     } finally {
/*  106 */       common.isColse();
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
/*      */   public PersonnelShuXingDTO getPersonnelShuXing(Long aac001) throws AppException {
/*  125 */     HBSession sess = HBUtil.getHBSession();
/*  126 */     PersonnelShuXingDTO dto = new PersonnelShuXingDTO();
/*      */     
/*  128 */     Query query_ac01 = sess
/*  129 */       .createQuery("from Ac01 a where a.aac001=:aac001");
/*  130 */     query_ac01.setLong("aac001", aac001.longValue());
/*  131 */     List<Ac01> ac01Lst = query_ac01.list();
/*  132 */     Ac01 ac01 = new Ac01();
/*  133 */     if (ac01Lst.size() > 0) {
/*  134 */       ac01 = ac01Lst.get(0);
/*      */     }
/*  136 */     CopyIgnoreProperty.copy(ac01, dto);
/*      */     
/*  138 */     Query query_ac34 = sess
/*  139 */       .createQuery("from Ac34 a where a.aac001=:aac001 and a.aaz222=(select max(b.aaz222) from Ac34 b where b.aac001=:aac001)");
/*  140 */     query_ac34.setLong("aac001", aac001.longValue());
/*  141 */     List<Ac34> ac34Lst = query_ac34.list();
/*  142 */     Ac34 ac34 = new Ac34();
/*  143 */     if (ac34Lst.size() > 0) {
/*  144 */       ac34 = ac34Lst.get(0);
/*      */     }
/*  146 */     CopyIgnoreProperty.copy(ac34, dto);
/*      */     
/*  148 */     Query query_ac10 = sess
/*  149 */       .createQuery("from Ac10 a where a.aac001=:aac001");
/*  150 */     query_ac10.setLong("aac001", aac001.longValue());
/*  151 */     List<Ac10> ac10Lst = query_ac10.list();
/*  152 */     for (int i = 0; i < ac10Lst.size(); i++) {
/*  153 */       CopyEventBean.eventCopyToBasicFinally(dto, (
/*  154 */           (Ac10)ac10Lst.get(i)).getAac155(), ((Ac10)ac10Lst.get(i)).getAac156());
/*      */     }
/*      */     
/*  157 */     return dto;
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
/*      */   public PersonnelShuXingDTO getshuxingDao(Long aac001) throws AppException {
/*  171 */     HBSession sess = HBUtil.getHBSession();
/*  172 */     PersonnelShuXingDTO dto = new PersonnelShuXingDTO();
/*      */     
/*  174 */     Query query_ac = sess
/*  175 */       .createQuery(" from Ac05 a,Ac20 b,Ac01 c where a.aaz159=b.aaz159 and b.aac001= c.aac001 and b.aae140='50' and c.aac001=" + aac001);
/*  176 */     List<?> list = query_ac.list();
/*  177 */     dto.setList(list);
/*      */     
/*  179 */     return dto;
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
/*      */   public List<PersonInsuranceDTO> checkbzd(Long aac001, String aae140) throws AppException {
/*  198 */     StringBuffer sql = new StringBuffer();
/*  199 */     sql
/*  200 */       .append(" Select a.aae140,a.aaz159,a.aaz308,a.eaz132,a.aaa027,a.aac001,a.aae030,a.aic001,a.aac033,a.aae206,a.eac070,a.aac008,a.aab050,a.eac086,b.aaz157,b.aaz001,b.eac066,b.aac013,b.aaz289,b.aab033,b.aic020,b.aae300,b.ezd001,decode(b.aac031,null,'3',b.aac031) aac031 From ac02 a,ac20 b Where a.aaz159 = b.aaz159(+)   And a.aac001 =" + 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  205 */         aac001 + 
/*  206 */         " and a.aae140='" + 
/*  207 */         aae140 + "'");
/*  208 */     HBSession sess = HBUtil.getHBSession();
/*  209 */     CommonQueryBS query = new CommonQueryBS();
/*  210 */     query.setConnection(sess.connection());
/*  211 */     query.setQuerySQL(sql.toString());
/*  212 */     Vector<?> vector = query.query();
/*  213 */     Iterator<?> iterator = vector.iterator();
/*  214 */     List<PersonInsuranceDTO> list = new ArrayList<PersonInsuranceDTO>();
/*  215 */     if (iterator.hasNext()) {
/*  216 */       while (iterator.hasNext()) {
/*  217 */         HashMap tmp = (HashMap)iterator.next();
/*  218 */         PersonInsuranceDTO dto = new PersonInsuranceDTO();
/*  219 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/*  220 */         list.add(dto);
/*      */       } 
/*      */     } else {
/*  223 */       list = null;
/*      */     } 
/*  225 */     return list;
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
/*      */   public List<CheckAae140DTO> checkAae140(Long aac001, String aae140) throws AppException {
/*  240 */     HBSession sess = HBUtil.getHBSession();
/*  241 */     Query query_ac43 = sess
/*  242 */       .createQuery("from Ac43 a where a.aac001=:aac001 and a.aae140=:aae140 and a.eac002='0' and a.aae017='0' order by a.aae003");
/*  243 */     query_ac43.setLong("aac001", aac001.longValue());
/*  244 */     query_ac43.setString("aae140", aae140);
/*  245 */     List<Ac43> ac43Lst = query_ac43.list();
/*  246 */     List<CheckAae140DTO> list = new ArrayList<CheckAae140DTO>();
/*  247 */     SysCal syscal = new SysCal();
/*  248 */     Long maxmonth = Long.valueOf(DateUtil.addMonths(Integer.parseInt(syscal
/*  249 */             .getOpym().toString()), -1));
/*  250 */     if (ac43Lst != null && !ac43Lst.isEmpty())
/*      */     {
/*  252 */       for (int i = 0; i < ac43Lst.size(); i++) {
/*  253 */         Long min = ((Ac43)ac43Lst.get(i)).getAae003();
/*  254 */         Long max = ((Ac43)ac43Lst.get(ac43Lst.size() - 1)).getAae003();
/*  255 */         if (min.longValue() < max.longValue()) {
/*  256 */           Long min1 = ((Ac43)ac43Lst.get(i + 1)).getAae003();
/*  257 */           int minnew = Integer.parseInt(min.toString());
/*  258 */           String next1 = 
/*  259 */             String.valueOf(DateUtil.addMonths(minnew, 1));
/*  260 */           if ((Long.valueOf(next1).longValue() < max.longValue() || Long.valueOf(next1) == max) && (
/*  261 */             min1.longValue() < max.longValue() || min1 == max) && 
/*  262 */             !min1.toString().equals(next1)) {
/*  263 */             int s = DateUtil.monthsBetween_L(min1, 
/*  264 */                 Long.valueOf(next1));
/*  265 */             if (s > 3) {
/*  266 */               for (int x = 0; x < s; x++) {
/*  267 */                 CheckAae140DTO dto = new CheckAae140DTO();
/*  268 */                 String ss = String.valueOf(
/*  269 */                     DateUtil.addMonths(Integer.parseInt(next1), 
/*  270 */                       x));
/*  271 */                 dto.setAae003(Long.valueOf(ss));
/*  272 */                 dto.setAae140(aae140);
/*  273 */                 dto.setFlag2(true);
/*  274 */                 list.add(dto);
/*      */               }
/*      */             
/*      */             }
/*      */           } 
/*  279 */         } else if (min.longValue() == max.longValue() && 
/*  280 */           max.longValue() < maxmonth.longValue()) {
/*  281 */           int s = DateUtil.monthsBetween_L(maxmonth, max);
/*  282 */           if (s > 3) {
/*  283 */             for (int x = 0; x < s; x++) {
/*  284 */               CheckAae140DTO dto = new CheckAae140DTO();
/*  285 */               String ss = String.valueOf(DateUtil.addMonths(
/*  286 */                     Integer.parseInt(max.toString()), x));
/*  287 */               dto.setAae003(Long.valueOf(ss));
/*  288 */               dto.setAae140(aae140);
/*  289 */               dto.setFlag2(true);
/*  290 */               list.add(dto);
/*      */             } 
/*      */           }
/*      */         } 
/*      */       } 
/*      */     }
/*      */ 
/*      */     
/*  298 */     if (list != null && !list.isEmpty()) {
/*  299 */       for (int l = 0; l < list.size(); l++) {
/*  300 */         ((CheckAae140DTO)list.get(l)).setFlag2(true);
/*      */       }
/*      */     } else {
/*  303 */       list = null;
/*      */     } 
/*      */     
/*  306 */     return list;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean checkPhone(String phone) {
/*  311 */     if (phone.substring(0, 2).equals("13")) {
/*  312 */       Pattern pattern = Pattern.compile("^13[0-9]{9}$");
/*  313 */       Matcher matcher = pattern.matcher(phone);
/*  314 */       if (matcher.matches()) {
/*  315 */         return true;
/*      */       }
/*  317 */     } else if (phone.substring(0, 3).equals("158")) {
/*  318 */       Pattern pattern = Pattern.compile("^158[0-9]{8}$");
/*  319 */       Matcher matcher = pattern.matcher(phone);
/*  320 */       if (matcher.matches()) {
/*  321 */         return true;
/*      */       }
/*      */     } 
/*  324 */     if (phone.substring(0, 3).equals("159")) {
/*  325 */       Pattern pattern = Pattern.compile("^159[0-9]{8}$");
/*  326 */       Matcher matcher = pattern.matcher(phone);
/*  327 */       if (matcher.matches()) {
/*  328 */         return true;
/*      */       }
/*      */     } 
/*      */     
/*  332 */     return false;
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
/*      */   public PropertyAlterDTO getPersonInfotoo(Long aac001, Long aaz001) throws AppException {
/*  347 */     StringBuffer sql = new StringBuffer();
/*  348 */     sql
/*  349 */       .append("select a.aac003,c.eab014 from Ac01 a,Ac20ac25 b,Ab01 c where a.aac001=" + 
/*  350 */         aac001 + 
/*  351 */         " and b.aac001=a.aac001 and b.aaz001=c.aaz001 and c.aaz001=" + 
/*  352 */         aaz001);
/*  353 */     HBSession sess = HBUtil.getHBSession();
/*  354 */     CommonQueryBS query = new CommonQueryBS();
/*  355 */     query.setConnection(sess.connection());
/*  356 */     query.setQuerySQL(sql.toString());
/*  357 */     Vector<?> vector = query.query();
/*  358 */     Iterator<?> iterator = vector.iterator();
/*  359 */     PropertyAlterDTO dto = new PropertyAlterDTO();
/*  360 */     while (iterator.hasNext()) {
/*  361 */       HashMap tmp = (HashMap)iterator.next();
/*  362 */       CopyIgnoreProperty.copyHashMap(tmp, dto);
/*      */     } 
/*  364 */     return dto;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getEab014(Long aaz001) throws AppException {
/*  375 */     HBSession sess = HBUtil.getHBSession();
/*  376 */     Query query = sess.createQuery("from Ab01 a where a.aaz001=:aaz001 ");
/*  377 */     query.setLong("aaz001", aaz001.longValue());
/*  378 */     Ab01 ab01 = query.list().get(0);
/*  379 */     String eab014 = ab01.getEab014();
/*  380 */     return eab014;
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
/*      */   public Ac10 getAkc021(Long aac001) throws AppException {
/*  394 */     StringBuffer sql = new StringBuffer();
/*  395 */     sql
/*  396 */       .append("select a.* from Ac10 a where a.aac001=" + 
/*  397 */         aac001 + 
/*  398 */         " and a.aac155='AKC021' and a.aaz305=(select max(b.aaz305) aaz305 from ac10 b where b.aac001=" + 
/*  399 */         aac001 + " and b.aac155='AKC021')");
/*  400 */     HBSession sess = HBUtil.getHBSession();
/*  401 */     CommonQueryBS query = new CommonQueryBS();
/*  402 */     query.setConnection(sess.connection());
/*  403 */     query.setQuerySQL(sql.toString());
/*  404 */     Vector<?> vector = query.query();
/*  405 */     Iterator<?> iterator = vector.iterator();
/*  406 */     Ac10 ac10 = new Ac10();
/*  407 */     while (iterator.hasNext()) {
/*  408 */       HashMap tmp = (HashMap)iterator.next();
/*  409 */       CopyIgnoreProperty.copyHashMap(tmp, ac10);
/*      */     } 
/*  411 */     return ac10;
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
/*      */   public PersonnelShuXingDTO getPersonnelShuXing1(Long aac001) throws AppException {
/*  425 */     HBSession sess = HBUtil.getHBSession();
/*  426 */     PersonnelShuXingDTO dto = new PersonnelShuXingDTO();
/*  427 */     Query query_ac34 = sess
/*  428 */       .createQuery("from Ac34 a where a.aac001=:aac001 and a.aaz222=(select max(b.aaz222) from Ac34 b where b.aac001=:aac001)");
/*  429 */     query_ac34.setLong("aac001", aac001.longValue());
/*  430 */     List<Ac34> ac34Lst = query_ac34.list();
/*  431 */     Ac34 ac34 = new Ac34();
/*  432 */     if (ac34Lst.size() > 0) {
/*  433 */       ac34 = ac34Lst.get(0);
/*  434 */       CopyIgnoreProperty.copy(ac34, dto);
/*      */     } 
/*  436 */     Query query_ac10 = sess
/*  437 */       .createQuery("from Ac10 a where a.aac001=:aac001");
/*  438 */     query_ac10.setLong("aac001", aac001.longValue());
/*  439 */     List<Ac10> ac10Lst = query_ac10.list();
/*  440 */     if (ac10Lst != null && !ac10Lst.isEmpty()) {
/*  441 */       for (int i = 0; i < ac10Lst.size(); i++) {
/*  442 */         CopyEventBean.eventCopyToBasicFinally(dto, (
/*  443 */             (Ac10)ac10Lst.get(i)).getAac155(), (
/*  444 */             (Ac10)ac10Lst.get(i)).getAac156());
/*      */       }
/*      */     }
/*  447 */     return dto;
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
/*      */   public PeopertyDTO getPeopertyDTO(Long aac001) throws AppException {
/*  460 */     HBSession sess = HBUtil.getHBSession();
/*  461 */     PeopertyDTO dto = new PeopertyDTO();
/*  462 */     Query query_ac01 = sess
/*  463 */       .createQuery("from Ac01 a where a.aac001=:aac001");
/*  464 */     query_ac01.setLong("aac001", aac001.longValue());
/*  465 */     List<Ac01> ac01Lst = query_ac01.list();
/*  466 */     Ac01 ac01 = new Ac01();
/*  467 */     if (ac01Lst.size() > 0) {
/*  468 */       CopyIgnoreProperty.copy(ac01, dto);
/*      */     } else {
/*  470 */       throw new AppException("鍩烘湰淇℃伅鏈櫥璁?);
/*      */     } 
/*      */     
/*  473 */     Query query_ac34 = sess
/*  474 */       .createQuery("from Ac34 a where a.aac001=:aac001 and a.aaz222=(select max(b.aaz222) from Ac34 b where b.aac001=:aac001)");
/*  475 */     query_ac34.setLong("aac001", aac001.longValue());
/*  476 */     List<Ac34> ac34Lst = query_ac34.list();
/*  477 */     Ac34 ac34 = new Ac34();
/*  478 */     if (ac34Lst.size() > 0) {
/*  479 */       ac34 = ac34Lst.get(0);
/*  480 */       CopyIgnoreProperty.copy(ac34, dto);
/*      */     } 
/*      */     
/*  483 */     Query query_ac10 = sess
/*  484 */       .createQuery("from Ac10 a where a.aac001=:aac001");
/*  485 */     query_ac10.setLong("aac001", aac001.longValue());
/*  486 */     List<Ac10> ac10Lst = query_ac10.list();
/*  487 */     if (ac10Lst.size() > 0) {
/*  488 */       for (int i = 0; i < ac10Lst.size(); i++) {
/*  489 */         CopyEventBean.eventCopyToBasicFinally(dto, (
/*  490 */             (Ac10)ac10Lst.get(i)).getAac155(), (
/*  491 */             (Ac10)ac10Lst.get(i)).getAac156());
/*      */       }
/*      */     }
/*  494 */     return dto;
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
/*      */   public PeopertyDTO getPeopertyDTO1(Long aac001) throws AppException {
/*  507 */     HBSession sess = HBUtil.getHBSession();
/*  508 */     PeopertyDTO dto = new PeopertyDTO();
/*  509 */     Query query_ac01 = sess
/*  510 */       .createQuery("from Ac01 a where a.aac001=:aac001");
/*  511 */     query_ac01.setLong("aac001", aac001.longValue());
/*  512 */     List<Ac01> ac01Lst = query_ac01.list();
/*  513 */     Ac01 ac01 = new Ac01();
/*  514 */     if (ac01Lst.size() > 0) {
/*  515 */       CopyIgnoreProperty.copy(ac01, dto);
/*      */     } else {
/*  517 */       throw new AppException("鍩烘湰淇℃伅鏈櫥璁?);
/*      */     } 
/*      */     
/*  520 */     Query query_ac10 = sess
/*  521 */       .createQuery("from Ac10 a where a.aac001=:aac001");
/*  522 */     query_ac10.setLong("aac001", aac001.longValue());
/*  523 */     List<Ac10> ac10Lst = query_ac10.list();
/*  524 */     if (ac10Lst.size() > 0) {
/*  525 */       for (int i = 0; i < ac10Lst.size(); i++) {
/*  526 */         CopyEventBean.eventCopyToBasicFinally(dto, (
/*  527 */             (Ac10)ac10Lst.get(i)).getAac155(), (
/*  528 */             (Ac10)ac10Lst.get(i)).getAac156());
/*      */       }
/*      */     }
/*  531 */     return dto;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getPersonReg(Long aaz159, String aac031) throws AppException {
/*  542 */     HBSession sess = HBUtil.getHBSession();
/*  543 */     Query query = sess.createQuery("from Ac20ac25 a where a.aaz159=:aaz159 ");
/*  544 */     query.setLong("aaz159", aaz159.longValue());
/*  545 */     List<Ac20ac25> ac20lst = query.list();
/*  546 */     if (ac20lst != null && !ac20lst.isEmpty()) {
/*  547 */       return ((Ac20ac25)ac20lst.get(0)).getEzd001();
/*      */     }
/*  549 */     return null;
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
/*      */   public boolean checkybinsure(Long aac001, Long aaz001) throws AppException {
/*  574 */     StringBuffer sql = new StringBuffer();
/*  575 */     sql
/*  576 */       .append("select a.* from Ac02 a,Ac20ac25 b where a.aaz159=b.aaz159 and a.aac001=" + 
/*  577 */         aac001 + 
/*  578 */         " and b.aaz001=" + 
/*  579 */         aaz001 + 
/*  580 */         " and a.eac070!='0' and b.aae140 like '2%'");
/*  581 */     HBSession sess = HBUtil.getHBSession();
/*  582 */     CommonQueryBS query = new CommonQueryBS();
/*  583 */     query.setConnection(sess.connection());
/*  584 */     query.setQuerySQL(sql.toString());
/*  585 */     Vector<?> vector = query.query();
/*  586 */     Iterator<?> iterator = vector.iterator();
/*  587 */     if (iterator.hasNext()) {
/*  588 */       return false;
/*      */     }
/*  590 */     return true;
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
/*      */   public List<PersonInsuranceDTO> getPeopleInsureInfo(Long aac001) throws AppException {
/*  606 */     StringBuffer sql = new StringBuffer();
/*  607 */     sql
/*  608 */       .append(" Select a.aae140,a.aaz159,a.aaz308,a.eaz132,a.aaa027,a.aac001,a.aae030,a.aic001,a.aac033,a.aae206,a.eac070,a.aac008,a.aab050,a.eac086,b.aaz157,b.aaz001,b.eac066,b.aac013,b.aaz289,b.aab033,b.aic020,b.aae300,b.ezd001,decode(b.aac031,null,'3',b.aac031) aac031,c.aab004 From ac02 a,ac20ac25 b,ae10 c Where a.aaz159 = b.aaz159(+) and b.aaz001=c.aaz001(+)  And a.aac001 =" + 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  613 */         aac001 + 
/*  614 */         " order by a.aae140,b.aaz289");
/*  615 */     HBSession sess = HBUtil.getHBSession();
/*  616 */     CommonQueryBS query = new CommonQueryBS();
/*  617 */     query.setConnection(sess.connection());
/*  618 */     query.setQuerySQL(sql.toString());
/*  619 */     Vector<?> vector = query.query();
/*  620 */     Iterator<?> iterator = vector.iterator();
/*  621 */     List<PersonInsuranceDTO> list = new ArrayList<PersonInsuranceDTO>();
/*  622 */     while (iterator.hasNext()) {
/*  623 */       HashMap tmp = (HashMap)iterator.next();
/*  624 */       PersonInsuranceDTO dto = new PersonInsuranceDTO();
/*  625 */       CopyIgnoreProperty.copyHashMap(tmp, dto);
/*  626 */       list.add(dto);
/*      */     } 
/*  628 */     return list;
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
/*      */   public List<PersonInsuranceDTO> getPeopleInsureInfo(Long aac001, String aae140, String aaz289, String ezd001) throws AppException {
/*  642 */     StringBuffer sql = new StringBuffer();
/*  643 */     sql
/*  644 */       .append(" Select a.aae140,a.aaz159,a.aaz308,a.eaz132,a.aaa027,a.aac001,a.aae030,a.aic001,a.aac033,a.aae206,a.eac070,a.aac008,a.aab050,a.eac086,b.aaz157,b.aaz001,b.eac066,b.aac013,b.aaz289,b.aab033,b.aic020,b.aae300,b.ezd001,decode(b.aac031,null,'3',b.aac031) aac031,c.aab004 From ac02 a,ac20 b,ae10 c Where a.aaz159 = b.aaz159(+) and b.aaz001=c.aaz001(+)  And a.aac001 =" + 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  649 */         aac001 + 
/*  650 */         " and b.aaz289=" + 
/*  651 */         aaz289 + 
/*  652 */         " and a.aae140=" + 
/*  653 */         aae140 + 
/*  654 */         " and b.ezd001=" + 
/*  655 */         ezd001);
/*  656 */     HBSession sess = HBUtil.getHBSession();
/*  657 */     CommonQueryBS query = new CommonQueryBS();
/*  658 */     query.setConnection(sess.connection());
/*  659 */     query.setQuerySQL(sql.toString());
/*  660 */     Vector<?> vector = query.query();
/*  661 */     Iterator<?> iterator = vector.iterator();
/*  662 */     List<PersonInsuranceDTO> list = new ArrayList<PersonInsuranceDTO>();
/*  663 */     if (iterator.hasNext()) {
/*  664 */       while (iterator.hasNext()) {
/*  665 */         HashMap tmp = (HashMap)iterator.next();
/*  666 */         PersonInsuranceDTO dto = new PersonInsuranceDTO();
/*  667 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/*  668 */         list.add(dto);
/*      */       } 
/*      */     } else {
/*  671 */       return null;
/*      */     } 
/*  673 */     return list;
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
/*      */   public List<PersonInsuranceDTO> getPeopleQTInsureInfo(Long aac001) throws AppException {
/*  687 */     StringBuffer sql = new StringBuffer();
/*  688 */     sql
/*  689 */       .append(" Select a.aae140,a.aaz159,a.aaz308,a.eaz132,a.aaa027,a.aac001,a.aae030,a.aic001,a.aac033,a.aae206,a.eac070,a.aac008,a.aab050,a.eac086,b.aaz157,b.aaz001,b.eac066,b.aac013,b.aaz289,b.aab033,b.aic020,b.aae300,b.ezd001,b.aac031 From ac02 a,ac20 b Where a.aaz159 = b.aaz159(+)  And a.aac001 =" + 
/*      */ 
/*      */         
/*  692 */         aac001);
/*  693 */     HBSession sess = HBUtil.getHBSession();
/*  694 */     CommonQueryBS query = new CommonQueryBS();
/*  695 */     query.setConnection(sess.connection());
/*  696 */     query.setQuerySQL(sql.toString());
/*  697 */     Vector<?> vector = query.query();
/*  698 */     Iterator<?> iterator = vector.iterator();
/*  699 */     List<PersonInsuranceDTO> list = new ArrayList<PersonInsuranceDTO>();
/*  700 */     while (iterator.hasNext()) {
/*  701 */       HashMap tmp = (HashMap)iterator.next();
/*  702 */       PersonInsuranceDTO dto = new PersonInsuranceDTO();
/*  703 */       CopyIgnoreProperty.copyHashMap(tmp, dto);
/*  704 */       list.add(dto);
/*      */     } 
/*  706 */     return list;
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
/*      */   public List<PersonInsuranceDTO> getPeopleInsureInfo2(Long aac001, Long aaz001, String eac066, String aae140) throws AppException {
/*  720 */     StringBuffer sql = new StringBuffer();
/*  721 */     sql
/*  722 */       .append("With ab02_temp As (Select a.* From ab02 a,ea34 b Where a.aaz001=" + 
/*  723 */         aaz001 + 
/*  724 */         " And a.aab051='1'  And b.eac066=" + 
/*  725 */         eac066 + 
/*  726 */         " And b.aae100='1'" + 
/*  727 */         " And a.Aae140=b.Aae140  And a.Ezd001 = b.Ezd001)" + 
/*  728 */         " Select a.aae140,a.aaz159,a.aaz308,a.eaz132,a.aaa027,a.aac001,a.aae030," + 
/*  729 */         "a.aic001,a.aac033,a.aae206,a.eac070,a.aac008,a.aab050,a.eac086," + 
/*  730 */         "b.aaz157,b.aaz001,b.eac066,b.aac013,b.aaz289,b.aab033,b.aic020,b.aae300," + 
/*  731 */         "b.ezd001,decode(b.aac031,null,'3',b.aac031) aac031 From ac02 a,ac20 b,ab02_temp c Where a.aaz159 = b.aaz159(+) And a.aae140 = c.aae140 " + 
/*  732 */         " And a.aac001 =" + 
/*  733 */         aac001 + 
/*  734 */         " And a.aae140 =" + 
/*  735 */         aae140);
/*  736 */     HBSession sess = HBUtil.getHBSession();
/*  737 */     CommonQueryBS query = new CommonQueryBS();
/*  738 */     query.setConnection(sess.connection());
/*  739 */     query.setQuerySQL(sql.toString());
/*  740 */     Vector<?> vector = query.query();
/*  741 */     Iterator<?> iterator = vector.iterator();
/*  742 */     List<PersonInsuranceDTO> list = new ArrayList<PersonInsuranceDTO>();
/*  743 */     while (iterator.hasNext()) {
/*  744 */       HashMap tmp = (HashMap)iterator.next();
/*  745 */       PersonInsuranceDTO dto = new PersonInsuranceDTO();
/*  746 */       CopyIgnoreProperty.copyHashMap(tmp, dto);
/*  747 */       list.add(dto);
/*      */     } 
/*  749 */     return list;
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
/*      */   public boolean queryac02_check(Long aac001, String aae140) throws AppException {
/*  763 */     HBSession sess = HBUtil.getHBSession();
/*  764 */     Query query_ac02 = sess
/*  765 */       .createQuery("from Ac02 a where a.aac001=:aac001 and a.aae140=:aae140 and a.aac008='1'");
/*  766 */     query_ac02.setLong("aac001", aac001.longValue());
/*  767 */     query_ac02.setString("aae140", aae140);
/*  768 */     List<Ac02> ac02Lst = query_ac02.list();
/*  769 */     if (ac02Lst.size() > 0) {
/*  770 */       return false;
/*      */     }
/*  772 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<KeyAndValueDTO<Long, String>> findGzdtj(Long aac001) throws AppException {
/*  780 */     HBSession sess = HBUtil.getHBSession();
/*  781 */     Query query_ac02 = sess
/*  782 */       .createQuery("from Ac02 a where a.aac001=:aac001 and a.aae140 in('10,11')");
/*  783 */     query_ac02.setLong("aac001", aac001.longValue());
/*  784 */     List<Ac02> ac02Lst = query_ac02.list();
/*  785 */     List<KeyAndValueDTO<Long, String>> list = new ArrayList<KeyAndValueDTO<Long, String>>();
/*  786 */     if (ac02Lst != null && !ac02Lst.isEmpty()) {
/*  787 */       for (int i = 0; i < ac02Lst.size(); i++) {
/*  788 */         KeyAndValueDTO<Long, String> dto = new KeyAndValueDTO();
/*  789 */         dto.setKey(((Ac02)ac02Lst.get(i)).getAaz159());
/*  790 */         dto.setValue(((Ac02)ac02Lst.get(i)).getAae140());
/*  791 */         list.add(dto);
/*      */       } 
/*      */     } else {
/*  794 */       throw new AppException("璇ヤ汉娌℃湁浼佷簨涓氬吇鑰佸弬淇?");
/*      */     } 
/*  796 */     return list;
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
/*      */   public boolean queryac20_check(Long aac001, Long aaz001, String aae140) throws AppException {
/*  810 */     HBSession sess = HBUtil.getHBSession();
/*  811 */     Query query_check = sess
/*  812 */       .createQuery("from Ac20 a where a.aac001=:aac001 and a.aaz001=:aaz001 and a.aae140=:aae140 and a.aac031='1'");
/*  813 */     query_check.setLong("aac001", aac001.longValue());
/*  814 */     query_check.setLong("aaz001", aaz001.longValue());
/*  815 */     query_check.setString("aae140", aae140);
/*  816 */     List<Ac20> checkLst = query_check.list();
/*  817 */     if (checkLst.size() > 0) {
/*  818 */       return false;
/*      */     }
/*  820 */     return true;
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
/*      */   public PersonPublicDTO findPersonInfo(Long aac001) throws AppException {
/*  836 */     Query query = HBUtil.getHBSession().createQuery(
/*  837 */         "from Ac01 a where a.aac001=:aac001");
/*  838 */     query.setLong("aac001", aac001.longValue());
/*  839 */     List<Ac01> ac01Lst = query.list();
/*  840 */     PersonPublicDTO dto = new PersonPublicDTO();
/*  841 */     if (ac01Lst.isEmpty()) {
/*  842 */       return null;
/*      */     }
/*  844 */     BeanUtil.propertyCopy(ac01Lst.get(0), dto);
/*  845 */     return dto;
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
/*      */   public String findEac086_old(Long aaz159) throws AppException {
/*  859 */     Query query = HBUtil.getHBSession().createQuery(
/*  860 */         "from Ac02 a where a.aaz159=:aaz159");
/*  861 */     query.setLong("aaz159", aaz159.longValue());
/*  862 */     List<Ac02> ac02Lst = query.list();
/*  863 */     if (ac02Lst.isEmpty()) {
/*  864 */       return null;
/*      */     }
/*  866 */     String eac086 = ((Ac02)ac02Lst.get(0)).getEac086();
/*  867 */     return eac086;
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
/*      */   public List<KeyAndValueDTO<String, String>> getEac066(String aac012) throws AppException {
/*  882 */     StringBuffer sql = new StringBuffer();
/*  883 */     sql
/*  884 */       .append("Select a.aaa102,a.aaa103 From aa10 a Where a.aaa100 ='EAC066' And a.aae100='1'  And  Instr((Select b.aaa105 From aa10 b Where b.aaa100='AAC012'  And  b.aaa102=" + 
/*      */ 
/*      */         
/*  887 */         aac012 + 
/*  888 */         " And  b.aae100='1'),a.aaa102)>0");
/*  889 */     HBSession sess = HBUtil.getHBSession();
/*  890 */     CommonQueryBS query = new CommonQueryBS();
/*  891 */     query.setConnection(sess.connection());
/*  892 */     query.setQuerySQL(sql.toString());
/*  893 */     Vector<?> vector = query.query();
/*  894 */     Iterator<?> iterator = vector.iterator();
/*  895 */     List<KeyAndValueDTO<String, String>> list = new ArrayList<KeyAndValueDTO<String, String>>();
/*  896 */     while (iterator.hasNext()) {
/*  897 */       HashMap tmp = (HashMap)iterator.next();
/*  898 */       KeyAndValueDTO<String, String> dto = new KeyAndValueDTO();
/*  899 */       if (tmp.containsKey("aaa102"))
/*  900 */         dto.setKey(tmp.get("aaa102").toString()); 
/*  901 */       if (tmp.containsKey("aaa103"))
/*  902 */         dto.setValue(tmp.get("aaa103").toString()); 
/*  903 */       list.add(dto);
/*      */     } 
/*  905 */     return list;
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
/*      */   public List<Ac01> findAc01(String aae135) throws AppException {
/*  918 */     Query query = HBUtil.getHBSession().createQuery(
/*  919 */         "from Ac01 a where a.aae135=:aae135 ");
/*  920 */     query.setString("aae135", aae135);
/*      */     
/*  922 */     List<Ac01> ac01Lst = query.list();
/*  923 */     if (!ac01Lst.isEmpty()) {
/*  924 */       return ac01Lst;
/*      */     }
/*  926 */     return null;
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
/*      */   public List<Ac02> findAc02(Long aac001, String aae140) throws AppException {
/*  939 */     Query query = HBUtil.getHBSession().createQuery(
/*  940 */         "from Ac02 a where a.aac001=:aac001 and a.aae140=:aae140 and a.aac008='1'");
/*  941 */     query.setLong("aac001", aac001.longValue());
/*  942 */     query.setString("aae140", aae140);
/*  943 */     List<Ac02> ac02Lst = query.list();
/*  944 */     if (!ac02Lst.isEmpty())
/*      */     {
/*  946 */       return ac02Lst;
/*      */     }
/*  948 */     return null;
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
/*      */   public List<Ac20> findPersonInsureInfo(Long aac001, Long aaz001, String aae140, Long aaz289, String ezd001) throws AppException {
/*  965 */     Query query = 
/*  966 */       HBUtil.getHBSession()
/*  967 */       .createQuery(
/*  968 */         "from Ac20 a where a.aaz001=:aaz001 and a.aac031 in ('1','2') and a.aac001=:aac001 and a.aae140=:aae140 and a.aaz289=:aaz289 and a.ezd001=:ezd001");
/*  969 */     query.setLong("aac001", aac001.longValue());
/*  970 */     query.setLong("aaz001", aaz001.longValue());
/*  971 */     query.setString("aae140", aae140);
/*  972 */     query.setLong("aaz289", aaz289.longValue());
/*  973 */     query.setString("ezd001", ezd001);
/*  974 */     List<Ac20> ac20Lst = query.list();
/*  975 */     if (ac20Lst == null || ac20Lst.isEmpty()) {
/*  976 */       return null;
/*      */     }
/*  978 */     return ac20Lst;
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
/*      */   public List<Ac20> findPersonInsureInfo(Long aac001, List<String> aae140List, Long aaz001, String aac031) throws AppException {
/*  992 */     StringBuffer sql = new StringBuffer();
/*      */     
/*  994 */     String a = "";
/*  995 */     for (int i = 1; i <= aae140List.size(); i++) {
/*  996 */       if (i == aae140List.size()) {
/*  997 */         a = String.valueOf(a) + "'" + (String)aae140List.get(i - 1) + "'";
/*      */       } else {
/*  999 */         a = String.valueOf(a) + "'" + (String)aae140List.get(i - 1) + "',";
/*      */       } 
/*      */     } 
/* 1002 */     sql
/* 1003 */       .append("With  aa  As (Select a.* From ac20ac25 a Where a.aaz001 =" + 
/* 1004 */         aaz001 + 
/* 1005 */         "  and aac001 in(" + 
/* 1006 */         aac001 + 
/* 1007 */         ")  And a.aae140 In (" + 
/* 1008 */         a + 
/* 1009 */         ") And a.aae140 <>'21' and a.aac031 in (" + 
/* 1010 */         aac031 + 
/* 1011 */         ")) " + 
/* 1012 */         " Select * From aa " + 
/* 1013 */         " Union All " + 
/* 1014 */         " Select b.* From ac20ac25 b Where Exists(Select 1 From aa Where b.aaz001 = aaz001 And aac001 = b.aac001 And aae140 = '20' ) And b.aae140 = '21' and b.aac031 in (" + 
/* 1015 */         aac031 + ") " + " And b.aaz001 =" + aaz001);
/* 1016 */     HBSession sess = HBUtil.getHBSession();
/* 1017 */     CommonQueryBS query = new CommonQueryBS();
/* 1018 */     query.setConnection(sess.connection());
/* 1019 */     query.setQuerySQL(sql.toString());
/* 1020 */     Vector<?> vector = query.query();
/* 1021 */     Iterator<?> iterator = vector.iterator();
/* 1022 */     List<Ac20> ac20Lst = new ArrayList<Ac20>();
/* 1023 */     if (iterator.hasNext()) {
/* 1024 */       while (iterator.hasNext()) {
/* 1025 */         HashMap tmp = (HashMap)iterator.next();
/* 1026 */         Ac20 dto = new Ac20();
/* 1027 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 1028 */         ac20Lst.add(dto);
/*      */       } 
/*      */     } else {
/* 1031 */       return null;
/*      */     } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1058 */     return ac20Lst;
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
/*      */   public List<Ac20> findInsureInfo(Long aac001, Long aaz001) throws AppException {
/* 1071 */     Query query = 
/* 1072 */       HBUtil.getHBSession()
/* 1073 */       .createQuery(
/* 1074 */         "Select a from Ac20ac25 a,Ac02 b where a.aaz159=b.aaz159  and  a.aaz001=:aaz001 and a.aac031 in ('1','2') and  a.aac001=:aac001  and a.aae140 not in ('10','30','50')");
/*      */     
/* 1076 */     query.setLong("aac001", aac001.longValue());
/* 1077 */     query.setLong("aaz001", aaz001.longValue());
/* 1078 */     List<Ac20> ac20Lst = query.list();
/* 1079 */     if (ac20Lst == null || ac20Lst.isEmpty()) {
/* 1080 */       return null;
/*      */     }
/* 1082 */     return ac20Lst;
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
/*      */   public List<Ac20> findInsureInfojgb(Long aac001, Long aaz001) throws AppException {
/* 1096 */     Query query = 
/* 1097 */       HBUtil.getHBSession()
/* 1098 */       .createQuery(
/* 1099 */         "Select a from Ac20ac25 a,Ac02 b where a.aaz159=b.aaz159  and  a.aaz001=:aaz001 and a.aac031 in ('1','2') and  a.aac001=:aac001  and a.aae140 not in ('10','30','50','20')");
/*      */     
/* 1101 */     query.setLong("aac001", aac001.longValue());
/* 1102 */     query.setLong("aaz001", aaz001.longValue());
/* 1103 */     List<Ac20> ac20Lst = query.list();
/* 1104 */     if (ac20Lst == null || ac20Lst.isEmpty()) {
/* 1105 */       return null;
/*      */     }
/* 1107 */     return ac20Lst;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<Ac20> findInsureInfotwo(Long aac001) throws AppException {
/* 1114 */     Query query = HBUtil.getHBSession().createQuery("Select a from Ac20ac25 a where   a.aac031='1' and  a.aac001=:aac001 and a.aae140 in ('20','21') and a.aaz001 in (4837,1169,246852) ");
/* 1115 */     query.setLong("aac001", aac001.longValue());
/* 1116 */     List<Ac20> ac20Lst = query.list();
/* 1117 */     if (ac20Lst == null || ac20Lst.isEmpty()) {
/* 1118 */       return null;
/*      */     }
/* 1120 */     return ac20Lst;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public List<Ac20> findInsureInfothree(Long aac001) throws AppException {
/* 1126 */     Query query = HBUtil.getHBSession().createQuery("Select a from Ac20ac25 a where   a.aac031='1' and  a.aac001=:aac001 and a.aae140 in ('20','21') and a.aaz001 not in (4837,1169,246852) ");
/* 1127 */     query.setLong("aac001", aac001.longValue());
/* 1128 */     List<Ac20> ac20Lst = query.list();
/* 1129 */     if (ac20Lst == null || ac20Lst.isEmpty()) {
/* 1130 */       return null;
/*      */     }
/* 1132 */     return ac20Lst;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<Ac20> findInsuretwo(Long aac001, Long aaz001) throws AppException {
/* 1139 */     Query query = 
/* 1140 */       HBUtil.getHBSession()
/* 1141 */       .createQuery(
/* 1142 */         "Select a from Ac20ac25 a where    a.aaz001=:aaz001 and a.aac031 in ('1','2') and  a.aac001=:aac001 and a.aae140 in ('20') ");
/* 1143 */     query.setLong("aac001", aac001.longValue());
/* 1144 */     query.setLong("aaz001", aaz001.longValue());
/* 1145 */     List<Ac20> ac20Lst = query.list();
/* 1146 */     if (ac20Lst == null || ac20Lst.isEmpty()) {
/* 1147 */       return null;
/*      */     }
/* 1149 */     return ac20Lst;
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
/*      */   public List<Ac20> findInsureInfoAlate(Long aac001, Long aaz001) throws AppException {
/* 1164 */     Query query = 
/* 1165 */       HBUtil.getHBSession()
/* 1166 */       .createQuery(
/* 1167 */         "Select a from Ac20 a,Ac02 b where a.aaz159=b.aaz159  and  a.aaz001=:aaz001 and a.aac031 in ('1','2') and  a.aac001=:aac001 and a.aae140 in('10','20','21','11','22','23','30','40','50') and ezd001<>'27' ");
/*      */     
/* 1169 */     query.setLong("aac001", aac001.longValue());
/* 1170 */     query.setLong("aaz001", aaz001.longValue());
/* 1171 */     List<Ac20> ac20Lst = query.list();
/* 1172 */     if (ac20Lst == null || ac20Lst.isEmpty()) {
/* 1173 */       return null;
/*      */     }
/* 1175 */     return ac20Lst;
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
/*      */   public List<Ac20DTO> findAlterInsure(Long aac001, Long aaz001) throws AppException {
/* 1189 */     Query query = 
/* 1190 */       HBUtil.getHBSession()
/* 1191 */       .createQuery(
/* 1192 */         "Select a from Ac20 a where (a.aae140 like '2%' or a.aae140='40') and  a.aaz001=:aaz001 and a.aac031 in ('1','2') and  a.aac001=:aac001 ");
/* 1193 */     query.setLong("aac001", aac001.longValue());
/* 1194 */     query.setLong("aaz001", aaz001.longValue());
/* 1195 */     List<Ac20DTO> ac20Lst = query.list();
/* 1196 */     if (ac20Lst == null || ac20Lst.isEmpty()) {
/* 1197 */       return null;
/*      */     }
/* 1199 */     return ac20Lst;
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
/*      */   public List<Ac02DTO> findInsureInfo(Long aac001) throws AppException {
/* 1212 */     StringBuffer sql = new StringBuffer();
/* 1213 */     HBSession sess = HBUtil.getHBSession();
/* 1214 */     sql
/* 1215 */       .append("select distinct a.* from Ac02 a where (a.aae140 like '2%' or a.aae140 in (11,12,13,40)) and a.aac008='1' and a.aac001=" + 
/* 1216 */         aac001 + " order by a.aae140");
/* 1217 */     CommonQueryBS query = new CommonQueryBS();
/* 1218 */     query.setConnection(sess.connection());
/* 1219 */     query.setQuerySQL(sql.toString());
/* 1220 */     Vector<?> vector = query.query();
/* 1221 */     Iterator<?> iterator = vector.iterator();
/* 1222 */     List<Ac02DTO> list = new ArrayList<Ac02DTO>();
/* 1223 */     if (iterator.hasNext()) {
/* 1224 */       while (iterator.hasNext()) {
/* 1225 */         HashMap tmp = (HashMap)iterator.next();
/* 1226 */         Ac02DTO dto = new Ac02DTO();
/* 1227 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 1228 */         list.add(dto);
/*      */       } 
/*      */     } else {
/* 1231 */       throw new AppException("娌℃湁姝ｅ父鍙備繚鐨勯櫓绉嶏紒");
/*      */     } 
/* 1233 */     return list;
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
/*      */   public List<Ac02DTO> findInsureInfo2(Long aac001) throws AppException {
/* 1245 */     StringBuffer sql = new StringBuffer();
/* 1246 */     HBSession sess = HBUtil.getHBSession();
/* 1247 */     sql
/* 1248 */       .append("select distinct a.* from Ac02 a where  a.aac008='1' and a.aac001=" + 
/* 1249 */         aac001 + " order by a.aae140");
/* 1250 */     CommonQueryBS query = new CommonQueryBS();
/* 1251 */     query.setConnection(sess.connection());
/* 1252 */     query.setQuerySQL(sql.toString());
/* 1253 */     Vector<?> vector = query.query();
/* 1254 */     Iterator<?> iterator = vector.iterator();
/* 1255 */     List<Ac02DTO> list = new ArrayList<Ac02DTO>();
/* 1256 */     if (iterator.hasNext()) {
/* 1257 */       while (iterator.hasNext()) {
/* 1258 */         HashMap tmp = (HashMap)iterator.next();
/* 1259 */         Ac02DTO dto = new Ac02DTO();
/* 1260 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 1261 */         list.add(dto);
/*      */       } 
/*      */     } else {
/* 1264 */       return null;
/*      */     } 
/* 1266 */     return list;
/*      */   }
/*      */ 
/*      */   
/*      */   public List<Ac02DTO> checkInsureInfo(Long aac001) throws AppException {
/* 1271 */     Query query = HBUtil.getHBSession().createQuery(
/* 1272 */         "from Ac02 a where  a.aac008='1' and a.aac001=:aac001 ");
/* 1273 */     query.setLong("aac001", aac001.longValue());
/* 1274 */     List<Ac02DTO> ac20Lst = query.list();
/* 1275 */     if (ac20Lst == null || ac20Lst.isEmpty()) {
/* 1276 */       return null;
/*      */     }
/* 1278 */     return ac20Lst;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<Ac02> checkInsureInfo(Long aac001, String aae140) throws AppException {
/* 1285 */     Query query = HBUtil.getHBSession().createQuery(
/* 1286 */         "from Ac02 a where   a.aac001=:aac001 and a.aae140=:aae140 ");
/* 1287 */     query.setLong("aac001", aac001.longValue());
/* 1288 */     query.setString("aae140", aae140);
/* 1289 */     List<Ac02> ac20Lst = query.list();
/* 1290 */     if (ac20Lst == null || ac20Lst.isEmpty()) {
/* 1291 */       return null;
/*      */     }
/* 1293 */     return ac20Lst;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<Ac02> checkInsureInfotwo(Long aac001, String aae140) throws AppException {
/* 1300 */     Query query = HBUtil.getHBSession().createQuery(
/* 1301 */         "from Ac02 a where   a.aac001=:aac001 and a.aae140=:aae140 and a.aac008='1'");
/* 1302 */     query.setLong("aac001", aac001.longValue());
/* 1303 */     query.setString("aae140", aae140);
/* 1304 */     List<Ac02> ac20Lst = query.list();
/* 1305 */     if (ac20Lst == null || ac20Lst.isEmpty()) {
/* 1306 */       return null;
/*      */     }
/* 1308 */     return ac20Lst;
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
/*      */   public List<Ac20> findInsureBathApplyInfo(Long aac001, Long aaz001) throws AppException {
/* 1322 */     Query query = 
/* 1323 */       HBUtil.getHBSession()
/* 1324 */       .createQuery(
/* 1325 */         "from Ac20 a where a.aaz001=:aaz001 and a.aac031='1' and a.aac001=:aac001 ");
/* 1326 */     query.setLong("aac001", aac001.longValue());
/* 1327 */     query.setLong("aaz001", aaz001.longValue());
/* 1328 */     List<Ac20> ac20Lst = query.list();
/* 1329 */     if (ac20Lst == null || ac20Lst.isEmpty()) {
/* 1330 */       return null;
/*      */     }
/* 1332 */     return ac20Lst;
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
/*      */   public List<RetireInfoDTO> getInsureInfo(Long aac001, Long aaz001, Long time) throws AppException {
/* 1346 */     PersonnelCollectBS bs = new PersonnelCollectBS();
/* 1347 */     StringBuffer sql = new StringBuffer();
/* 1348 */     sql
/* 1349 */       .append("select distinct a.*,b.aac004,c.aaz001 from Ac02 a,Ac01 b,Ac20ac25 c where a.aac001=b.aac001 and  a.eac070='0' and  a.aac008='1' and a.aac001=" + 
/* 1350 */         aac001 + "  and a.aaz159=c.aaz159 and a.aae140 not in ('14','16','86','30','50') order by a.aae140");
/* 1351 */     HBSession sess = HBUtil.getHBSession();
/* 1352 */     CommonQueryBS query = new CommonQueryBS();
/* 1353 */     query.setConnection(sess.connection());
/* 1354 */     query.setQuerySQL(sql.toString());
/* 1355 */     Vector<?> vector = query.query();
/* 1356 */     if (vector.size() <= 0) {
/* 1357 */       throw new AppException("娌℃湁鍦ㄨ亴鍙備繚鐨勯櫓绉嶏紒");
/*      */     }
/* 1359 */     Iterator<?> iterator = vector.iterator();
/* 1360 */     List<RetireInfoDTO> list = new ArrayList<RetireInfoDTO>();
/* 1361 */     while (iterator.hasNext()) {
/* 1362 */       HashMap tmp = (HashMap)iterator.next();
/* 1363 */       RetireInfoDTO dto = new RetireInfoDTO();
/* 1364 */       CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 1365 */       if (dto.getAae140().equals("10") || dto.getAae140().equals("20") || 
/* 1366 */         dto.getAae140().equals("11") || 
/* 1367 */         dto.getAae140().equals("13")) {
/* 1368 */         FourParameter<Long, Long, Long, String> fpstring = bs
/* 1369 */           .getPersonPaymentMonthTong(dto.getAaz159(), 
/* 1370 */             dto.getAac008(), dto.getAae140());
/* 1371 */         int sum1 = (new UnitsPublicBS()).getsumTimes(dto.getAaz159(), 
/* 1372 */             time);
/* 1373 */         dto.setAic079(
/* 1374 */             Long.valueOf(((Long)fpstring.getValue()).longValue() + Long.valueOf(sum1).longValue()));
/* 1375 */         dto.setTong((Long)fpstring.getTongzhang());
/* 1376 */         dto.setAic001((Long)fpstring.getKey());
/*      */       } 
/* 1378 */       list.add(dto);
/*      */     } 
/* 1380 */     return list;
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
/*      */   public RetireInfoDTO getInsureInfo(Long aac001, String aae140) throws AppException {
/* 1393 */     StringBuffer sql = new StringBuffer();
/* 1394 */     sql
/* 1395 */       .append("select a.*,e.eac001,c.aab001,d.aab004 from Ac02 a,Ac20 b,Ab01 c,Ae10 d,Ac01 e where a.aac001=" + 
/* 1396 */         aac001 + 
/* 1397 */         " and a.aae140='" + 
/* 1398 */         aae140 + 
/* 1399 */         "' and a.eac070='0' and a.aac008='1' and a.aaz159=b.aaz159" + 
/* 1400 */         " and b.aaz001=c.aaz001 and c.aaz001=d.aaz001 and a.aac001=e.aac001");
/* 1401 */     HBSession sess = HBUtil.getHBSession();
/* 1402 */     CommonQueryBS query = new CommonQueryBS();
/* 1403 */     query.setConnection(sess.connection());
/* 1404 */     query.setQuerySQL(sql.toString());
/* 1405 */     Vector<?> vector = query.query();
/* 1406 */     Iterator<?> iterator = vector.iterator();
/* 1407 */     RetireInfoDTO dto = new RetireInfoDTO();
/* 1408 */     if (iterator.hasNext()) {
/* 1409 */       while (iterator.hasNext()) {
/* 1410 */         HashMap tmp = (HashMap)iterator.next();
/* 1411 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/*      */       } 
/*      */     } else {
/* 1414 */       return null;
/*      */     } 
/* 1416 */     return dto;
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
/*      */   public List<Ac20ac25Id> findInsureInfo1(Long aaz159, Long aac001, String aae140, Long aaz001) throws AppException {
/* 1429 */     StringBuffer sql = new StringBuffer();
/* 1430 */     sql.append("select * from Ac20ac25 a where a.aaz159=" + aaz159 + 
/* 1431 */         " and a.aac001=" + aac001 + " and a.aae140='" + aae140 + 
/* 1432 */         "' and a.aaz001=" + aaz001);
/* 1433 */     HBSession sess = HBUtil.getHBSession();
/* 1434 */     CommonQueryBS query = new CommonQueryBS();
/* 1435 */     query.setConnection(sess.connection());
/* 1436 */     query.setQuerySQL(sql.toString());
/* 1437 */     Vector<?> vector = query.query();
/* 1438 */     Iterator<?> iterator = vector.iterator();
/* 1439 */     List<Ac20ac25Id> list = new ArrayList<Ac20ac25Id>();
/* 1440 */     if (iterator.hasNext()) {
/* 1441 */       while (iterator.hasNext()) {
/* 1442 */         HashMap tmp = (HashMap)iterator.next();
/* 1443 */         Ac20ac25Id dto = new Ac20ac25Id();
/* 1444 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 1445 */         list.add(dto);
/*      */       } 
/*      */     } else {
/* 1448 */       return null;
/*      */     } 
/* 1450 */     return list;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<Ac20DTO> checkAae140Byaaz001(String aae135, Long aaz001) throws AppException {
/* 1457 */     StringBuffer sql = new StringBuffer();
/* 1458 */     sql
/* 1459 */       .append("select b.aae140,b.aaz289,b.aac031,b.aaz159,b.aaz157,b.aac001 from ac01 a,ac20 b where a.aac001=b.aac001  and a.aae135='" + 
/* 1460 */         aae135 + "' and b.aaz001=" + aaz001);
/* 1461 */     sql
/* 1462 */       .append(" union All select b.aae140,b.aaz289,b.aac031,b.aaz159,b.aaz157,b.aac001 from ac01 a, ea31 b where a.aac001=b.aac001 and a.aae135='" + 
/* 1463 */         aae135 + "' and b.aaz001=" + aaz001);
/* 1464 */     HBSession sess = HBUtil.getHBSession();
/* 1465 */     CommonQueryBS query = new CommonQueryBS();
/* 1466 */     query.setConnection(sess.connection());
/* 1467 */     query.setQuerySQL(sql.toString());
/* 1468 */     Vector<?> vector = query.query();
/* 1469 */     Iterator<?> iterator = vector.iterator();
/* 1470 */     List<Ac20DTO> list = new ArrayList<Ac20DTO>();
/* 1471 */     if (iterator.hasNext()) {
/* 1472 */       while (iterator.hasNext()) {
/* 1473 */         HashMap tmp = (HashMap)iterator.next();
/* 1474 */         Ac20DTO dto = new Ac20DTO();
/* 1475 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 1476 */         list.add(dto);
/*      */       } 
/*      */     } else {
/* 1479 */       return null;
/*      */     } 
/* 1481 */     return list;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<Ac20> ac20check(Long aac001, Long aaz001, String aae140) throws AppException {
/* 1488 */     Query query = 
/* 1489 */       HBUtil.getHBSession()
/* 1490 */       .createQuery(
/* 1491 */         "from Ac20 where aac001=:aac001 and aaz001=:aaz001 and aae140=:aae140");
/* 1492 */     query.setLong("aac001", aac001.longValue());
/* 1493 */     query.setLong("aaz001", aaz001.longValue());
/* 1494 */     query.setString("aae140", aae140);
/* 1495 */     List<Ac20> list = query.list();
/* 1496 */     if (list == null || list.isEmpty()) {
/* 1497 */       return null;
/*      */     }
/* 1499 */     return list;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<Ac20DTO> checkPerson(Long aac001) throws AppException {
/* 1506 */     StringBuffer sql = new StringBuffer();
/* 1507 */     sql
/* 1508 */       .append("select a.aae140,a.aac008,decode(b.aac031,null,'3',b.aac031) aac031 from ac02 a,ac20 b where a.aaz159=b.aaz159(+) and a.aae140 in('10','20') and a.aac008='1' and b.aac001=" + 
/* 1509 */         aac001);
/* 1510 */     HBSession sess = HBUtil.getHBSession();
/* 1511 */     CommonQueryBS query = new CommonQueryBS();
/* 1512 */     query.setConnection(sess.connection());
/* 1513 */     query.setQuerySQL(sql.toString());
/* 1514 */     Vector<?> vector = query.query();
/* 1515 */     Iterator<?> iterator = vector.iterator();
/* 1516 */     List<Ac20DTO> list = new ArrayList<Ac20DTO>();
/* 1517 */     if (iterator.hasNext()) {
/* 1518 */       while (iterator.hasNext()) {
/* 1519 */         HashMap tmp = (HashMap)iterator.next();
/* 1520 */         Ac20DTO dto = new Ac20DTO();
/* 1521 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 1522 */         list.add(dto);
/*      */       } 
/*      */     } else {
/* 1525 */       return null;
/*      */     } 
/* 1527 */     return list;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<Ac20DTO> checkPerson(Long aac001, String aae140) throws AppException {
/* 1534 */     StringBuffer sql = new StringBuffer();
/* 1535 */     sql
/* 1536 */       .append("select a.aae140,a.aac008,decode(b.aac031,null,'3',b.aac031) aac031,a.aaz159,b.aaz157 from ac02 a,ac20 b where a.aaz159=b.aaz159(+) and a.aae140='" + aae140 + "' and a.aac008='1' and b.aac001=" + 
/* 1537 */         aac001);
/* 1538 */     HBSession sess = HBUtil.getHBSession();
/* 1539 */     CommonQueryBS query = new CommonQueryBS();
/* 1540 */     query.setConnection(sess.connection());
/* 1541 */     query.setQuerySQL(sql.toString());
/* 1542 */     Vector<?> vector = query.query();
/* 1543 */     Iterator<?> iterator = vector.iterator();
/* 1544 */     List<Ac20DTO> list = new ArrayList<Ac20DTO>();
/* 1545 */     if (iterator.hasNext()) {
/* 1546 */       while (iterator.hasNext()) {
/* 1547 */         HashMap tmp = (HashMap)iterator.next();
/* 1548 */         Ac20DTO dto = new Ac20DTO();
/* 1549 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 1550 */         list.add(dto);
/*      */       } 
/*      */     } else {
/* 1553 */       return null;
/*      */     } 
/* 1555 */     return list;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<Ad10> checkAc39Ad10(Long aac001) throws AppException {
/* 1564 */     StringBuffer sql = new StringBuffer();
/* 1565 */     sql.append("select b.* from ac39 a,ad10 b where a.ead001=b.ead001 and b.aae017='0' and a.aac001=" + aac001 + " order by b.aae036 desc");
/* 1566 */     HBSession sess = HBUtil.getHBSession();
/* 1567 */     CommonQueryBS query = new CommonQueryBS();
/* 1568 */     query.setConnection(sess.connection());
/* 1569 */     query.setQuerySQL(sql.toString());
/* 1570 */     Vector<?> vector = query.query();
/* 1571 */     Iterator<?> iterator = vector.iterator();
/* 1572 */     List<Ad10> list = new ArrayList<Ad10>();
/* 1573 */     if (iterator.hasNext()) {
/* 1574 */       while (iterator.hasNext()) {
/* 1575 */         HashMap tmp = (HashMap)iterator.next();
/* 1576 */         Ad10 dto = new Ad10();
/* 1577 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 1578 */         list.add(dto);
/*      */       } 
/*      */     } else {
/* 1581 */       return null;
/*      */     } 
/* 1583 */     return list;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<Ac20DTO> checkAae140Byaaz001(Long aac001) throws AppException {
/* 1593 */     StringBuffer sql = new StringBuffer();
/* 1594 */     sql.append("select b.* from ac20 b where  b.aac001=" + aac001);
/* 1595 */     HBSession sess = HBUtil.getHBSession();
/* 1596 */     CommonQueryBS query = new CommonQueryBS();
/* 1597 */     query.setConnection(sess.connection());
/* 1598 */     query.setQuerySQL(sql.toString());
/* 1599 */     Vector<?> vector = query.query();
/* 1600 */     Iterator<?> iterator = vector.iterator();
/* 1601 */     List<Ac20DTO> list = new ArrayList<Ac20DTO>();
/* 1602 */     if (iterator.hasNext()) {
/* 1603 */       while (iterator.hasNext()) {
/* 1604 */         HashMap tmp = (HashMap)iterator.next();
/* 1605 */         Ac20DTO dto = new Ac20DTO();
/* 1606 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 1607 */         list.add(dto);
/*      */       } 
/*      */     } else {
/* 1610 */       return null;
/*      */     } 
/* 1612 */     return list;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<Ac20DTO> checkAae140Byaaz001two(Long aac001) throws AppException {
/* 1619 */     StringBuffer sql = new StringBuffer();
/* 1620 */     sql.append("select b.* from ac20ac25 b where  b.aac001=" + aac001);
/* 1621 */     HBSession sess = HBUtil.getHBSession();
/* 1622 */     CommonQueryBS query = new CommonQueryBS();
/* 1623 */     query.setConnection(sess.connection());
/* 1624 */     query.setQuerySQL(sql.toString());
/* 1625 */     Vector<?> vector = query.query();
/* 1626 */     Iterator<?> iterator = vector.iterator();
/* 1627 */     List<Ac20DTO> list = new ArrayList<Ac20DTO>();
/* 1628 */     if (iterator.hasNext()) {
/* 1629 */       while (iterator.hasNext()) {
/* 1630 */         HashMap tmp = (HashMap)iterator.next();
/* 1631 */         Ac20DTO dto = new Ac20DTO();
/* 1632 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 1633 */         list.add(dto);
/*      */       } 
/*      */     } else {
/* 1636 */       return null;
/*      */     } 
/* 1638 */     return list;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public List<Ac20DTO> checkPerson(String aae135) throws AppException {
/* 1644 */     StringBuffer sql = new StringBuffer();
/* 1645 */     sql
/* 1646 */       .append("select b.* from ac01 a,ac20 b where a.aac001=b.aac001 and  a.aae135='" + 
/* 1647 */         aae135 + "'");
/* 1648 */     HBSession sess = HBUtil.getHBSession();
/* 1649 */     CommonQueryBS query = new CommonQueryBS();
/* 1650 */     query.setConnection(sess.connection());
/* 1651 */     query.setQuerySQL(sql.toString());
/* 1652 */     Vector<?> vector = query.query();
/* 1653 */     Iterator<?> iterator = vector.iterator();
/* 1654 */     List<Ac20DTO> list = new ArrayList<Ac20DTO>();
/* 1655 */     if (iterator.hasNext()) {
/* 1656 */       while (iterator.hasNext()) {
/* 1657 */         HashMap tmp = (HashMap)iterator.next();
/* 1658 */         Ac20DTO dto = new Ac20DTO();
/* 1659 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 1660 */         list.add(dto);
/*      */       } 
/*      */     } else {
/* 1663 */       return null;
/*      */     } 
/* 1665 */     return list;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public List<Ac20DTO> checkPersontwo(String aae135) throws AppException {
/* 1671 */     StringBuffer sql = new StringBuffer();
/* 1672 */     sql
/* 1673 */       .append("select b.* from ac01 a,ac20ac25 b where a.aac001=b.aac001 and  a.aae135='" + 
/* 1674 */         aae135 + "'");
/* 1675 */     HBSession sess = HBUtil.getHBSession();
/* 1676 */     CommonQueryBS query = new CommonQueryBS();
/* 1677 */     query.setConnection(sess.connection());
/* 1678 */     query.setQuerySQL(sql.toString());
/* 1679 */     Vector<?> vector = query.query();
/* 1680 */     Iterator<?> iterator = vector.iterator();
/* 1681 */     List<Ac20DTO> list = new ArrayList<Ac20DTO>();
/* 1682 */     if (iterator.hasNext()) {
/* 1683 */       while (iterator.hasNext()) {
/* 1684 */         HashMap tmp = (HashMap)iterator.next();
/* 1685 */         Ac20DTO dto = new Ac20DTO();
/* 1686 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 1687 */         list.add(dto);
/*      */       } 
/*      */     } else {
/* 1690 */       return null;
/*      */     } 
/* 1692 */     return list;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<Ac43DTO> getLasttime(Long aaz159, Long aae035) throws AppException {
/* 1699 */     Query query = 
/* 1700 */       HBUtil.getHBSession()
/* 1701 */       .createQuery(
/* 1702 */         "from Ac43 where aaz159=:aaz159 and aae003=:aae003 and eac002='0' and aae017='0' and eac003='1' and aaa115 not in ('009','029','039')  ");
/* 1703 */     query.setLong("aaz159", aaz159.longValue());
/* 1704 */     query.setLong("aae003", aae035.longValue());
/* 1705 */     List<Ac43DTO> ac43Lst = query.list();
/* 1706 */     if (ac43Lst != null && !ac43Lst.isEmpty()) {
/* 1707 */       return ac43Lst;
/*      */     }
/* 1709 */     return null;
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
/*      */   public ArchiveQueryDTO getOldAgeAccountInfo(Long aac001, String aae140) throws AppException {
/* 1723 */     HBSession sess = HBUtil.getHBSession();
/* 1724 */     ArchiveQueryDTO archiveQueryDTO = new ArchiveQueryDTO();
/*      */     
/* 1726 */     CommonQueryBS query_ic02 = new CommonQueryBS();
/* 1727 */     query_ic02.setConnection(sess.connection());
/* 1728 */     if (aae140.equals("") || aae140 == null) {
/* 1729 */       query_ic02
/* 1730 */         .setQuerySQL("select t.aaz159,t.aaz117,t.aaa119,t.aae001,t.eac040,t.aae253+t.aae256+t.aae254+t.aae257 as lastYearMoney,t.aae254+t.aae257 as lastYearPersonMoney,t.aae259+t.aae260 as lastYearAccrual,t.aae260 as lastYearPersonAccrual,t.aic080+t.eac012 as payBase,t.aic079+t.eac013+t.eac020 as payMonths,t.eac058,t.aae262+t.aae264+t.eac033+t.eac017+t.eac021+t.eac022 as thisYearMoney,t.aae264+t.eac017+t.eac022 as thisYearPersonMoney,t.aae263+t.aae265+t.eac034+t.eac018+t.eac023+t.eac024 as thisYearAccrual,t.aae265+t.eac018+t.eac024 as thisYearPersonAccrual,t.eac027+t.eac029+t.eac028+t.eac030 as laterYearMoney,t.eac028+t.eac030 as laterYearPersonMoney,t.eia001 as eia001,t.eac038 as eac038,t.eic209,t.eic208 from Ic02 t where t.aac001=" + 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/* 1738 */           aac001 + 
/* 1739 */           " and t.aaz159 in (select b.aaz159 from ac02 b where b.aac001=" + 
/* 1740 */           aac001 + 
/* 1741 */           " and b.aac008='1' " + 
/* 1742 */           "and b.aae140 like '1%' ) order by t.aaa119 asc,t.aae001 desc");
/*      */     } else {
/* 1744 */       query_ic02
/* 1745 */         .setQuerySQL("select t.aaz159,t.aaz117,t.aaa119,t.aae001,t.eac040,t.aae253+t.aae256+t.aae254+t.aae257 as lastYearMoney,t.aae254+t.aae257 as lastYearPersonMoney,t.aae259+t.aae260 as lastYearAccrual,t.aae260 as lastYearPersonAccrual,t.aic080+t.eac012 as payBase,t.aic079+t.eac013+t.eac020 as payMonths,t.eac058,t.aae262+t.aae264+t.eac033+t.eac017+t.eac021+t.eac022 as thisYearMoney,t.aae264+t.eac017+t.eac022 as thisYearPersonMoney,t.aae263+t.aae265+t.eac034+t.eac018+t.eac023+t.eac024 as thisYearAccrual,t.aae265+t.eac018+t.eac024 as thisYearPersonAccrual,t.eac027+t.eac029+t.eac028+t.eac030 as laterYearMoney,t.eac028+t.eac030 as laterYearPersonMoney,t.eia001 as eia001,t.eac038 as eac038,t.eic209,t.eic208 from Ic02 t where t.aac001=" + 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/* 1753 */           aac001 + 
/* 1754 */           " and t.aaz159 in (select b.aaz159 from ac02 b where b.aac001=" + 
/* 1755 */           aac001 + 
/* 1756 */           " and b.aac008='1' " + 
/* 1757 */           "and b.aae140='" + 
/* 1758 */           aae140 + 
/* 1759 */           "' ) order by t.aaa119 asc,t.aae001 desc");
/*      */     } 
/* 1761 */     Vector<?> vector_ic02 = query_ic02.query();
/* 1762 */     Iterator<?> iterator_ic02 = vector_ic02.iterator();
/* 1763 */     List<ArchiveQueryDTO.ArchiveQueryOrgAccountPara> pLst = new ArrayList<ArchiveQueryDTO.ArchiveQueryOrgAccountPara>();
/* 1764 */     while (iterator_ic02.hasNext()) {
/* 1765 */       HashMap obj = (HashMap)iterator_ic02.next();
/* 1766 */       archiveQueryDTO.getClass(); ArchiveQueryDTO.ArchiveQueryOrgAccountPara p = new ArchiveQueryDTO.ArchiveQueryOrgAccountPara(archiveQueryDTO);
/* 1767 */       CopyIgnoreProperty.copyHashMap(obj, p);
/* 1768 */       pLst.add(p);
/*      */     } 
/* 1770 */     archiveQueryDTO.setIc02Lst(pLst);
/* 1771 */     return archiveQueryDTO;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void createElementInfo(Long aac001, String aae140, Long aaz002, Long aae042) throws AppException {
/* 1779 */     Query query_ac02 = HBUtil.getHBSession().createQuery(
/* 1780 */         "from Ac02 a where a.aac001=:aac001 and a.aae140=:aae140 ");
/* 1781 */     query_ac02.setLong("aac001", aac001.longValue());
/* 1782 */     query_ac02.setString("aae140", aae140);
/* 1783 */     List<Ac02> list_ac02 = query_ac02.list();
/* 1784 */     if (list_ac02.size() > 0) {
/* 1785 */       Ac02 ac02 = list_ac02.get(0);
/* 1786 */       List<OldAgeElementDTO> list = newElementInfo(aac001, 
/* 1787 */           ac02.getAaz159(), aae042);
/* 1788 */       if (!list.isEmpty()) {
/* 1789 */         HBSession sess = HBUtil.getHBSession();
/*      */         
/* 1791 */         List<Ic13> ic13Lst = sess.createQuery(
/* 1792 */             "from Ic13 t where t.id.aac001=:aac001").setLong(
/* 1793 */             "aac001", aac001.longValue()).list();
/* 1794 */         for (int j = 0; j < ic13Lst.size(); j++) {
/* 1795 */           sess.delete(ic13Lst.get(j));
/*      */         }
/* 1797 */         sess.flush();
/*      */         
/* 1799 */         Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ICA2");
/* 1800 */         for (OldAgeElementDTO dto : list) {
/* 1801 */           Ica2 ica2 = new Ica2();
/* 1802 */           BeanUtil.propertyCopy(dto, ica2);
/* 1803 */           Ica2Id id1 = new Ica2Id();
/* 1804 */           BeanUtil.propertyCopy(dto, id1);
/* 1805 */           ica2.setAaz002(aaz002);
/* 1806 */           id1.setAaz308(aaz308);
/* 1807 */           ica2.setId(id1);
/* 1808 */           sess.save(ica2);
/*      */           
/* 1810 */           Ic13 ic13 = new Ic13();
/* 1811 */           Ic13Id id = new Ic13Id();
/* 1812 */           BeanUtil.propertyCopy(dto, ic13);
/* 1813 */           BeanUtil.propertyCopy(dto, id);
/* 1814 */           ic13.setId(id);
/* 1815 */           sess.save(ic13);
/*      */         } 
/*      */       } 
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
/*      */   public List<OldAgeElementDTO> newElementInfo(Long aac001, Long aaz159, Long aae042) throws AppException {
/* 1834 */     HBSession sess = HBUtil.getHBSession();
/* 1835 */     HBTransaction trans = null;
/*      */     
/* 1837 */     boolean flag1 = false;
/* 1838 */     boolean flag2 = false;
/* 1839 */     int last_month = DateUtil.addMonths(aae042.intValue(), -1);
/* 1840 */     String hql_ac20 = "from Ac20 a where a.aaz159=:aaz159";
/* 1841 */     Query query_ac20 = sess.createQuery(hql_ac20);
/* 1842 */     query_ac20.setLong("aaz159", aaz159.longValue());
/* 1843 */     List<Ac20> ac20list = query_ac20.list();
/*      */     
/* 1845 */     if (((Ac20)ac20list.get(0)).getAaz001().longValue() != 1169L && (
/* 1846 */       (Ac20)ac20list.get(0)).getAaz001().longValue() != 19471L) {
/* 1847 */       Query query_ac43 = sess.createQuery("from Ac43 t where t.aac001=" + 
/* 1848 */           aac001 + " and t.aae140='" + ((Ac20)ac20list.get(0)).getAae140() + 
/* 1849 */           "' and t.aae003<=" + aae042 + " and t.aae003>=" + 
/* 1850 */           last_month + " and t.eac002='0' and t.aae078='0'");
/* 1851 */       List<Ac43> list = query_ac43.list();
/* 1852 */       if (!list.isEmpty())
/*      */       {
/* 1854 */         for (Ac43 ac43 : list) {
/* 1855 */           if (ac43.getAae003().intValue() == aae042.intValue()) {
/* 1856 */             flag1 = true;
/* 1857 */             ac43.setAae079(
/* 1858 */                 DateUtil.stringToDate(aae042 + "01", "yyyyMMdd"));
/*      */           } else {
/* 1860 */             flag2 = true;
/* 1861 */             ac43.setAae079(
/* 1862 */                 DateUtil.stringToDate(String.valueOf(last_month) + "01", "yyyyMMdd"));
/*      */           } 
/* 1864 */           ac43.setAae078("1");
/* 1865 */           sess.update(ac43);
/* 1866 */           sess.flush();
/*      */         } 
/*      */       }
/*      */     } 
/*      */ 
/*      */     
/* 1872 */     SQLQuery sQLQuery = 
/* 1873 */       HBUtil.getHBSession()
/* 1874 */       .createSQLQuery(
/* 1875 */         "select aae001,sum(aic020) aic020,sum(eac003) eac003,max(eae026) eae026,sum(eic002) eic002,sum(eic003) eic003,max(aaz001) aaz001 from ( select aae001,aic020,eac003,sbp_common.F_GetYearParam('02',aae001*100+1) eae026,eic002,eic003,aaz001 from (select aae001,sum(aic020) aic020,sum(eac003) eac003,sum(eic002) eic002,sum(eic003) eic003,max(aaz001) aaz001 from ( select floor(to_number(to_char(a.aae079,'yyyyMMdd'))/10000) aae001,sum(a.aic020) aic020,sum(a.eac003) eac003, round(sum(a.aic020)/sbp_common.F_GetYearParam('02',floor(to_number(to_char(a.aae079,'yyyyMMdd'))/10000)*100+1),5) eic002, round(sum(a.aic020)/sbp_common.F_GetYearParam('02',floor(to_number(to_char(a.aae079,'yyyyMMdd'))/10000)*100+1),5) eic003,max(a.aaz001) aaz001 from ac43 a where a.aae078<>'0' and a.eac002='0' and a.aac001=:aac001 and a.aaz159=:aaz159 and a.aae017='0' and (a.aaa121 IS NULL OR a.aaa121<>'A20079') group by floor(to_number(to_char(a.aae079,'yyyyMMdd'))/10000) union all select aae001,aic020,eac003,decode(sign(aic020-0),1,decode(sign(eic003-0.05*eac003),1,eic003,0.05*eac003),0) eic002,eic003,aaz001 from ( select floor(a.aae003/100) aae001,sum(a.aic020) aic020,sum(a.eac003) eac003, round(sum(a.aic020)/sbp_common.F_GetYearParam('02',floor(a.aae003/100)*100+1),5) eic003,max(a.aaz001) aaz001 from ac43 a where a.aae078<>'0' and a.eac002='0' and a.aac001=:aac001 and a.aaz159=:aaz159 and a.aae017='0' and a.aaa121='A20079' group by floor(a.aae003/100))) group by aae001) union all select aae001,aic080 aic020,aic079 eac003,sbp_common.F_GetYearParam('02',aae001*100+1) eae026, round(aic080/sbp_common.F_GetYearParam('02',aae001*100+1),5) eic002,round(aic080/sbp_common.F_GetYearParam('02',aae001*100+1),5) eic003,aaz001 from ica5 where aac001=:aac001 and aae140 in ('10','11') and aae001<=1997) group by aae001 order by aae001");
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1892 */     sQLQuery.setLong("aac001", aac001.longValue());
/* 1893 */     sQLQuery.setLong("aaz159", aaz159.longValue());
/* 1894 */     List<?> queryLst = sQLQuery.list();
/* 1895 */     List<OldAgeElementDTO> elementLst = new ArrayList<OldAgeElementDTO>();
/* 1896 */     if (queryLst.size() == 0) {
/* 1897 */       return elementLst;
/*      */     }
/* 1899 */     for (int i = 0; i < queryLst.size(); i++) {
/* 1900 */       OldAgeElementDTO oldAgeElementDTO = new OldAgeElementDTO();
/* 1901 */       oldAgeElementDTO.setAae001(Long.valueOf(
/* 1902 */             String.valueOf(((Object[])queryLst.get(i))[0])));
/* 1903 */       oldAgeElementDTO.setAic020(Double.valueOf(
/* 1904 */             String.valueOf(((Object[])queryLst.get(i))[1])));
/* 1905 */       oldAgeElementDTO.setEac003(Long.valueOf(
/* 1906 */             String.valueOf(((Object[])queryLst.get(i))[2])));
/* 1907 */       oldAgeElementDTO.setEae026(Double.valueOf(
/* 1908 */             String.valueOf(((Object[])queryLst.get(i))[3])));
/* 1909 */       oldAgeElementDTO.setEic002(Double.valueOf(
/* 1910 */             String.valueOf(((Object[])queryLst.get(i))[4])));
/* 1911 */       oldAgeElementDTO.setEic003(Double.valueOf(
/* 1912 */             String.valueOf(((Object[])queryLst.get(i))[5])));
/* 1913 */       oldAgeElementDTO.setAaz001(Long.valueOf(
/* 1914 */             String.valueOf(((Object[])queryLst.get(i))[6])));
/* 1915 */       oldAgeElementDTO.setAac001(aac001);
/* 1916 */       elementLst.add(oldAgeElementDTO);
/*      */     } 
/*      */ 
/*      */     
/* 1920 */     String hql_ac01 = "from Ac01 a where a.aac001=:aac001";
/* 1921 */     Query query_ac01 = sess.createQuery(hql_ac01);
/* 1922 */     query_ac01.setLong("aac001", aac001.longValue());
/* 1923 */     Ac01 ac01 = (Ac01)query_ac01.uniqueResult();
/*      */     
/* 1925 */     if (ac01.getAac007() == null) {
/* 1926 */       throw new AppException("璇ヤ汉鍛樼殑鈥滃弬鍔犲伐浣滄椂闂粹€濅负绌猴紒");
/*      */     }
/*      */     
/* 1929 */     Long aac007 = Long.valueOf(ac01.getAac007().longValue() / 100L);
/* 1930 */     String hql_ac02 = "from Ac02 a where a.aaz159=:aaz159";
/* 1931 */     Query query_ac02 = sess.createQuery(hql_ac02);
/* 1932 */     query_ac02.setLong("aaz159", aaz159.longValue());
/* 1933 */     Ac02 ac02 = (Ac02)query_ac02.uniqueResult();
/*      */     
/* 1935 */     if (ac02.getAic001() == null) {
/* 1936 */       throw new AppException("璇ヤ汉鍛樼殑鈥滃吇鑰佽鍚岀即璐规湀鏁扳€濅负绌猴紒");
/*      */     }
/* 1938 */     Long aic001 = ac02.getAic001();
/*      */     
/* 1940 */     int begin_date = DateUtil.addMonths(aac007.intValue(), 
/* 1941 */         aic001.intValue());
/*      */     
/* 1943 */     LandlessInfoDTO dto = (new BankAccountInfoBS()).loadLandFeeList(aac001);
/* 1944 */     if (dto.getEic020().longValue() > 0L && 
/* 1945 */       begin_date < 
/* 1946 */       DateUtil.addMonths((new Integer(dto.getAae031())).intValue(), 1)) {
/* 1947 */       begin_date = 
/* 1948 */         DateUtil.addMonths((new Integer(dto.getAae031())).intValue(), 1);
/*      */     }
/*      */ 
/*      */     
/* 1952 */     int begin_year = begin_date / 100;
/* 1953 */     if (begin_year < 1988) {
/* 1954 */       begin_year = 1988;
/*      */     }
/*      */     
/* 1957 */     int end_year = aae042.intValue() / 100;
/*      */ 
/*      */ 
/*      */     
/* 1961 */     if (((OldAgeElementDTO)elementLst.get(elementLst.size() - 1)).getAae001().intValue() > end_year) {
/* 1962 */       end_year = ((OldAgeElementDTO)elementLst.get(elementLst.size() - 1)).getAae001()
/* 1963 */         .intValue();
/*      */     }
/*      */ 
/*      */ 
/*      */     
/* 1968 */     boolean flag = true;
/* 1969 */     while (begin_year <= end_year) {
/* 1970 */       for (OldAgeElementDTO o : elementLst) {
/*      */         
/* 1972 */         if (o.getAae001().intValue() == begin_year) {
/* 1973 */           flag = false;
/*      */           
/*      */           break;
/*      */         } 
/*      */       } 
/* 1978 */       if (flag) {
/* 1979 */         OldAgeElementDTO oldAgeElementDTO = new OldAgeElementDTO();
/* 1980 */         oldAgeElementDTO.setAae001(new Long(begin_year));
/* 1981 */         oldAgeElementDTO.setAic020(new Double(0.0D));
/* 1982 */         oldAgeElementDTO.setEac003(new Long(0L));
/* 1983 */         oldAgeElementDTO
/* 1984 */           .setEae026(Double.valueOf((new YearPolicyParaBS()).getYearPolicyPara(
/* 1985 */                 "02", new Long((begin_year * 100 + 1)))));
/* 1986 */         oldAgeElementDTO.setEic003(new Double(0.0D));
/* 1987 */         oldAgeElementDTO.setEic002(new Double(0.0D));
/* 1988 */         oldAgeElementDTO.setAaz001(
/* 1989 */             loadFeeList(aac001, new Long(begin_year)));
/* 1990 */         oldAgeElementDTO.setAac001(aac001);
/* 1991 */         elementLst.add(oldAgeElementDTO);
/*      */       } 
/* 1993 */       flag = true;
/* 1994 */       begin_year++;
/*      */     } 
/*      */     
/* 1997 */     OldAgeElementComparator oldAgeElementComparator = new OldAgeElementComparator();
/* 1998 */     Collections.sort(elementLst, (Comparator<? super OldAgeElementDTO>)oldAgeElementComparator);
/*      */     
/* 2000 */     if (flag1 || flag2) {
/* 2001 */       Query query_ac43 = sess.createQuery("from Ac43 t where t.aac001=" + 
/* 2002 */           aac001 + " and t.aae140 in ('10','11') and t.aae003<=" + 
/* 2003 */           aae042 + " and t.aae003>=" + last_month + 
/* 2004 */           " and t.eac002='0'");
/* 2005 */       List<Ac43> list = query_ac43.list();
/* 2006 */       if (!list.isEmpty())
/*      */       {
/* 2008 */         for (Ac43 ac43 : list) {
/* 2009 */           if (ac43.getAae003().intValue() == aae042.intValue()) {
/* 2010 */             if (flag1) {
/* 2011 */               ac43.setAae078("0");
/* 2012 */               ac43.setAae079(null);
/* 2013 */               sess.update(ac43);
/* 2014 */               sess.flush();
/*      */             }  continue;
/*      */           } 
/* 2017 */           if (flag2) {
/* 2018 */             ac43.setAae078("0");
/* 2019 */             ac43.setAae079(null);
/* 2020 */             sess.update(ac43);
/* 2021 */             sess.flush();
/*      */           } 
/*      */         } 
/*      */       }
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/* 2029 */     return elementLst;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public Long loadFeeList(Long aac001, Long aae001) throws AppException {
/* 2035 */     HBSession session = HBUtil.getHBSession();
/*      */     
/* 2037 */     String hql_ae10 = "from Ae10 a where a.aaz001=:aaz001";
/* 2038 */     Query query_ae10 = session.createQuery(hql_ae10);
/* 2039 */     query_ae10.setLong("aaz001", 1169L);
/* 2040 */     Ae10 ae10 = (Ae10)query_ae10.uniqueResult();
/* 2041 */     Long aaz001_zd = null;
/* 2042 */     if (ae10 == null) {
/* 2043 */       aaz001_zd = new Long(0L);
/*      */     } else {
/* 2045 */       aaz001_zd = ae10.getAaz001();
/*      */     } 
/*      */     
/* 2048 */     StringBuffer sql = new StringBuffer();
/* 2049 */     sql
/* 2050 */       .append("select nvl(count(*),0) aae022,nvl(max(aaz001),0) aaz001 from ac43 WHERE aac001=" + 
/* 2051 */         aac001 + 
/* 2052 */         " and aae140 in ('10','11') and eac002='0' and floor(aae003/100)=" + 
/* 2053 */         aae001);
/* 2054 */     CommonQueryBS query1 = new CommonQueryBS();
/* 2055 */     query1.setConnection(session.connection());
/* 2056 */     query1.setQuerySQL(sql.toString());
/* 2057 */     Vector<?> vector = query1.query();
/* 2058 */     Iterator<?> iterator = vector.iterator();
/* 2059 */     if (iterator.hasNext()) {
/* 2060 */       HashMap tmp = (HashMap)iterator.next();
/* 2061 */       if (Long.valueOf(tmp.get("aae022").toString()).longValue() == 0L) {
/* 2062 */         return aaz001_zd;
/*      */       }
/* 2064 */       return Long.valueOf(tmp.get("aaz001").toString());
/*      */     } 
/*      */ 
/*      */     
/* 2068 */     return new Long(0L);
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
/*      */   public List<Ac20> findPersonInsureInfotwo(Long aac001, Long aaz001, String aac031) throws AppException {
/* 2081 */     StringBuffer sql = new StringBuffer();
/*      */     
/* 2083 */     sql
/* 2084 */       .append("With  aa  As (Select a.* From ac20 a Where a.aaz001 =" + 
/* 2085 */         aaz001 + 
/* 2086 */         "  and aac001 in(" + 
/* 2087 */         aac001 + 
/* 2088 */         ")   And a.Aae140 Not In( '21','30','50','10','12','17')  and a.aac031 in (" + 
/* 2089 */         aac031 + 
/* 2090 */         ") union all Select a.* From ac25 a Where a.aaz001 =" + 
/* 2091 */         aaz001 + 
/* 2092 */         "  and aac001 in(" + 
/* 2093 */         aac001 + 
/* 2094 */         ") and a.aac031 in (" + 
/* 2095 */         aac031 + 
/* 2096 */         ")) " + 
/* 2097 */         " Select * From aa " + 
/* 2098 */         " Union All " + 
/* 2099 */         " Select b.* From ac20 b Where Exists(Select 1 From aa Where b.aaz001 = aaz001 And aac001 = b.aac001 And aae140 = '20' ) And b.aae140 = '21' and b.aac031 in (" + 
/* 2100 */         aac031 + ") " + " And b.aaz001 =" + aaz001);
/* 2101 */     HBSession sess = HBUtil.getHBSession();
/* 2102 */     CommonQueryBS query = new CommonQueryBS();
/* 2103 */     query.setConnection(sess.connection());
/* 2104 */     query.setQuerySQL(sql.toString());
/* 2105 */     Vector<?> vector = query.query();
/* 2106 */     Iterator<?> iterator = vector.iterator();
/* 2107 */     List<Ac20> ac20Lst = new ArrayList<Ac20>();
/* 2108 */     if (iterator.hasNext()) {
/* 2109 */       while (iterator.hasNext()) {
/* 2110 */         HashMap tmp = (HashMap)iterator.next();
/* 2111 */         Ac20 dto = new Ac20();
/* 2112 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 2113 */         ac20Lst.add(dto);
/*      */       } 
/*      */     } else {
/* 2116 */       return null;
/*      */     } 
/* 2118 */     return ac20Lst;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<Ic10> getAic162two(Long aac001) throws AppException {
/* 2129 */     HBSession sess = HBUtil.getHBSession();
/* 2130 */     Query query = sess
/* 2131 */       .createQuery("from Ic10 a where a.id.aac001=:aac001 and a.id.aae140 in ('10','11')");
/* 2132 */     query.setLong("aac001", aac001.longValue());
/* 2133 */     List<Ic10> ic10 = query.list();
/* 2134 */     Long aic162 = Long.valueOf(0L);
/* 2135 */     if (ic10 != null && !ic10.isEmpty()) {
/* 2136 */       return ic10;
/*      */     }
/* 2138 */     return null;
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
/*      */   public List<Ac20DTO> medadjustCheck(Long aac001, String aae140, String ezd001) throws AppException {
/* 2155 */     StringBuffer sql = new StringBuffer();
/* 2156 */     sql
/* 2157 */       .append("Select a.aac001,a.aac031,b.aab001,a.aaz159,a.aaz001,a.aic020 from Ac20ac25 a,Ab01 b where a.aaz001=b.aaz001 and a.aac001=" + 
/* 2158 */         aac001 + 
/* 2159 */         " and a.aae140='" + 
/* 2160 */         aae140 + 
/* 2161 */         "' and a.ezd001='" + ezd001 + "' ");
/* 2162 */     HBSession sess = HBUtil.getHBSession();
/* 2163 */     CommonQueryBS query = new CommonQueryBS();
/* 2164 */     query.setConnection(sess.connection());
/* 2165 */     query.setQuerySQL(sql.toString());
/* 2166 */     Vector<?> vector = query.query();
/* 2167 */     Iterator<?> iterator = vector.iterator();
/* 2168 */     List<Ac20DTO> list = new ArrayList<Ac20DTO>();
/* 2169 */     if (iterator.hasNext()) {
/* 2170 */       while (iterator.hasNext()) {
/* 2171 */         HashMap tmp = (HashMap)iterator.next();
/* 2172 */         Ac20DTO dto = new Ac20DTO();
/* 2173 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 2174 */         list.add(dto);
/*      */       } 
/*      */     } else {
/* 2177 */       return null;
/*      */     } 
/* 2179 */     return list;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<Ac45DTO> calculate(SubsequentCollectionDTO dto, SubsequentCollectionCalculateIntFace ifs, boolean flag) throws AppException {
/* 2189 */     if (dto.getList().size() < 1)
/* 2190 */       throw new AppException("娌℃湁闇€瑕佺即璐圭殑淇℃伅锛?); 
/* 2191 */     HBSession session = HBUtil.getHBSession();
/* 2192 */     for (int i = 0; i < dto.getList().size(); i++) {
/* 2193 */       ((SubsequentCollectionDTO.Inner)dto.getList().get(i)).setAab033(dto.getAab033());
/* 2194 */       if (ifs.getNoSubsequentCollectionInsurance().contains((
/* 2195 */           (SubsequentCollectionDTO.Inner)dto.getList().get(i)).getAae140())) {
/* 2196 */         throw new AppException(
/* 2197 */             String.valueOf(CodeManager.getValueByCode("AAE140", ((SubsequentCollectionDTO.Inner)dto.getList().get(i)).getAae140())) + 
/* 2198 */             "涓嶈兘缂磋垂锛?);
/*      */       }
/*      */     } 
/* 2201 */     List<Ac45DTO> list = new ArrayList<Ac45DTO>();
/* 2202 */     List<Aa51DTO> list_aa51 = new ArrayList<Aa51DTO>();
/* 2203 */     Ac01 ac01 = null;
/* 2204 */     Long aaa054 = new Long(0L);
/* 2205 */     for (int j = 0; j < dto.getList().size(); j++) {
/* 2206 */       ifs.checkBegin(((SubsequentCollectionDTO.Inner)dto.getList().get(j)).getEaz036(), (
/* 2207 */           (SubsequentCollectionDTO.Inner)dto.getList().get(j)).getEaz037(), ((SubsequentCollectionDTO.Inner)dto.getList().get(j)).getAae140());
/* 2208 */       list_aa51.clear();
/* 2209 */       Query query = session
/* 2210 */         .createQuery("select a from Ac01 a,Ac02 b where a.aac001 = b.aac001 and b.aaz159=:aaz159");
/* 2211 */       query.setLong("aaz159", ((SubsequentCollectionDTO.Inner)dto.getList().get(j)).getAaz159().longValue());
/* 2212 */       if (((SubsequentCollectionDTO.Inner)dto.getList().get(j)).getAae140().startsWith("2")) {
/* 2213 */         ac01 = query.list().get(0);
/* 2214 */         aaa054 = Long.valueOf(String.valueOf((int)Arith.div(
/* 2215 */                 DateUtil.monthsBetween_D(DateUtil.sysDateToNum(), 
/* 2216 */                   ac01.getAac006()), 12.0D)));
/*      */       } 
/* 2218 */       list_aa51 = get_DeferredPara(dto.getAaa121(), (
/* 2219 */           (SubsequentCollectionDTO.Inner)dto.getList().get(j)).getEaz036(), ((SubsequentCollectionDTO.Inner)dto.getList().get(j)).getEaz037(), (
/* 2220 */           (SubsequentCollectionDTO.Inner)dto.getList().get(j)).getAaz157(), (
/* 2221 */           (SubsequentCollectionDTO.Inner)dto.getList().get(j)).getEaa048(), ((SubsequentCollectionDTO.Inner)dto.getList().get(j)).getAae140(), (
/* 2222 */           (SubsequentCollectionDTO.Inner)dto.getList().get(j)).getEzd001(), aaa054, flag);
/* 2223 */       list.addAll(
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/* 2230 */           calculatetwo(dto.getAaa121(), ((SubsequentCollectionDTO.Inner)dto.getList().get(j)).getAaz157(), ((SubsequentCollectionDTO.Inner)dto.getList().get(j)).getAaz159(), ((SubsequentCollectionDTO.Inner)dto.getList().get(j)).getAaz001(), ((SubsequentCollectionDTO.Inner)dto.getList().get(j)).getAac001(), ((SubsequentCollectionDTO.Inner)dto.getList().get(j)).getAae140(), ((SubsequentCollectionDTO.Inner)dto.getList().get(j)).getEzd001(), ((SubsequentCollectionDTO.Inner)dto.getList().get(j)).getAab033(), dto.getEaa035(), dto.getEaz133(), ((SubsequentCollectionDTO.Inner)dto.getList().get(j)).getEac003(), dto.getAaa115(), list_aa51, ifs));
/*      */     } 
/* 2232 */     return list;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<Ac45DTO> calculatetwo(String aaa121, Long aaz157, Long aaz159, Long aaz001, Long aac001, String aae140, String ezd001, String aab033, String eaa035, String eaz133, Long eac003, String aaa115, List<Aa51DTO> lst, SubsequentCollectionCalculateIntFace ifs) throws AppException {
/* 2240 */     if (lst == null || lst.size() < 1)
/* 2241 */       return null; 
/* 2242 */     List<Ac45DTO> list = new ArrayList<Ac45DTO>();
/* 2243 */     for (int i = 0; i < lst.size(); i++) {
/* 2244 */       Ac45DTO ac45 = new Ac45DTO();
/* 2245 */       ac45.setAaa121(aaa121);
/* 2246 */       ac45.setAaz157(aaz157);
/* 2247 */       ac45.setAaz159(aaz159);
/* 2248 */       ac45.setAaz001(aaz001);
/* 2249 */       ac45.setAac001(aac001);
/* 2250 */       ac45.setAae140(((Aa51DTO)lst.get(i)).getAae140());
/* 2251 */       ac45.setAab033(aab033);
/* 2252 */       ac45.setEac003(eac003);
/* 2253 */       ac45.setAaa115(aaa115);
/* 2254 */       ac45.setEaa035(eaa035);
/* 2255 */       ac45.setEaz133(eaz133);
/* 2256 */       ac45.setEzd001(ezd001);
/* 2257 */       ifs.calculate(ac45, lst.get(i), eac003);
/* 2258 */       list.add(ac45);
/*      */     } 
/* 2260 */     return list;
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
/*      */   public List<Aa51DTO> get_DeferredPara(String aaa121, Long eaz036, Long eaz037, Long aaz157, double eaa048, String aae140, String ezd001, Long aaa054, boolean flag) throws AppException {
/* 2292 */     if (!flag) {
/* 2293 */       if (aaz157 == null)
/* 2294 */         throw new AppException("娌℃湁浜哄憳淇濋櫓鏄庣粏"); 
/* 2295 */       if (aaz157.longValue() == 0L)
/* 2296 */         throw new AppException("娌℃湁浜哄憳淇濋櫓鏄庣粏"); 
/*      */     } 
/* 2298 */     List<Aa51DTO> lst = new LinkedList<Aa51DTO>();
/*      */     
/* 2300 */     Aa51DTO aa51dto = new Aa51DTO();
/* 2301 */     aa51dto.setAaz314(Long.valueOf(HBUtil.getSequence("SQ_AAZ314")));
/* 2302 */     aa51dto.setAaa121(aaa121);
/* 2303 */     aa51dto.setAae140(aae140);
/* 2304 */     aa51dto.setEzd001(ezd001);
/* 2305 */     aa51dto.setEaz036(eaz036);
/* 2306 */     aa51dto.setEaz037(eaz037);
/* 2307 */     if (eaz036.toString().substring(0, 4).equals("2002")) {
/* 2308 */       aa51dto.setEaa006(1364.0D);
/*      */       
/* 2310 */       aa51dto.setAaa042(0.08D);
/* 2311 */     } else if (eaz036.toString().substring(0, 4).equals("2003")) {
/* 2312 */       aa51dto.setEaa006(1465.0D);
/* 2313 */       aa51dto.setAaa042(0.08D);
/* 2314 */     } else if (eaz036.toString().substring(0, 4).equals("2004")) {
/* 2315 */       aa51dto.setEaa006(1557.0D);
/* 2316 */       aa51dto.setAaa042(0.08D);
/* 2317 */     } else if (eaz036.toString().substring(0, 4).equals("2005")) {
/* 2318 */       aa51dto.setEaa006(1676.0D);
/* 2319 */       aa51dto.setAaa042(0.08D);
/* 2320 */     } else if (eaz036.toString().substring(0, 4).equals("2006")) {
/* 2321 */       aa51dto.setEaa006(1839.0D);
/* 2322 */       aa51dto.setAaa042(0.08D);
/* 2323 */     } else if (eaz036.toString().substring(0, 4).equals("2007")) {
/* 2324 */       aa51dto.setEaa006(2050.0D);
/* 2325 */       aa51dto.setAaa042(0.08D);
/* 2326 */     } else if (eaz036.toString().substring(0, 4).equals("2008")) {
/* 2327 */       aa51dto.setEaa006(2160.0D);
/* 2328 */       aa51dto.setAaa042(0.06D);
/* 2329 */     } else if (eaz036.toString().substring(0, 4).equals("2009")) {
/* 2330 */       aa51dto.setEaa006(2290.0D);
/* 2331 */       aa51dto.setAaa042(0.03D);
/* 2332 */     } else if (eaz036.longValue() > 201004L || eaz036.longValue() == 201004L) {
/* 2333 */       aa51dto.setEaa006(2290.0D);
/* 2334 */       aa51dto.setAaa042(0.02D);
/* 2335 */     } else if (eaz036.longValue() > 200912L && eaz036.longValue() < 201004L) {
/* 2336 */       aa51dto.setEaa006(2290.0D);
/* 2337 */       aa51dto.setAaa042(0.03D);
/*      */     } 
/* 2339 */     aa51dto.setEaa010(0.0D);
/* 2340 */     aa51dto.setAaa041(0.0D);
/* 2341 */     aa51dto.setEaa007(0.0D);
/* 2342 */     aa51dto.setAaa046(0.0D);
/* 2343 */     aa51dto.setEaa013(0.0D);
/* 2344 */     aa51dto.setAaa048(0.0D);
/* 2345 */     aa51dto.setEaa014(0.0D);
/* 2346 */     aa51dto.setAaa050(0.0D);
/* 2347 */     aa51dto.setEaa040(0.0D);
/* 2348 */     aa51dto.setAaa045(0.0D);
/* 2349 */     aa51dto.setEaa042(0.0D);
/* 2350 */     aa51dto.setAaa043(0.0D);
/* 2351 */     aa51dto.setEaa043(0.0D);
/* 2352 */     aa51dto.setAaa047(0.0D);
/* 2353 */     aa51dto.setEaa044(0.0D);
/* 2354 */     aa51dto.setAaa049(0.0D);
/* 2355 */     aa51dto.setEaa045(0.0D);
/* 2356 */     aa51dto.setAaa051(0.0D);
/* 2357 */     aa51dto.setEaa046(0.0D);
/* 2358 */     lst.add(aa51dto);
/*      */     
/* 2360 */     return lst;
/*      */   }
/*      */ 
/*      */   
/*      */   public String medicalInsuranceInterrupt(Long aac001, String aae140) throws AppException {
/* 2365 */     StringBuffer sql = new StringBuffer();
/* 2366 */     sql.append("select a.* from Ac43 a where  a.aaz001>0 and a.aac001=" + aac001 + " and a.aae140='" + aae140 + "' and a.aae017 = '0' and a.eac002 = '0' and a.aaa115 not in ('009','029','039') order by a.aae003");
/* 2367 */     HBSession sess = HBUtil.getHBSession();
/* 2368 */     CommonQueryBS query = new CommonQueryBS();
/* 2369 */     query.setConnection(sess.connection());
/* 2370 */     query.setQuerySQL(sql.toString());
/* 2371 */     Vector<?> vector = query.query();
/* 2372 */     Iterator<?> iterator = vector.iterator();
/* 2373 */     List<Ac43DTO> list = new ArrayList<Ac43DTO>();
/* 2374 */     if (iterator.hasNext()) {
/* 2375 */       while (iterator.hasNext()) {
/* 2376 */         HashMap tmp = (HashMap)iterator.next();
/* 2377 */         Ac43DTO dto = new Ac43DTO();
/* 2378 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 2379 */         list.add(dto);
/*      */       } 
/*      */       
/* 2382 */       Long end_month = Long.valueOf(String.valueOf((new SysCal()).getOpym().toString()) + "01");
/* 2383 */       Long begin_month = Long.valueOf(String.valueOf(((Ac43DTO)list.get(list.size() - 1)).getAae003().toString()) + "01");
/* 2384 */       int between = DateUtil.monthsBetween_D(end_month, begin_month);
/* 2385 */       if (between > 4) {
/* 2386 */         return (new StringBuilder(String.valueOf(between - 1))).toString();
/*      */       }
/* 2388 */       return "false";
/*      */     } 
/*      */ 
/*      */     
/* 2392 */     return "false";
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public String medicalInsuranceInterruptOther(Long aaz159) throws AppException {
/* 2398 */     StringBuffer sql = new StringBuffer();
/* 2399 */     sql.append("select a.* from Ac43 a where  a.aaz001>0 and a.aaz159=" + aaz159 + " and a.aae017 = '0' and a.eac002 = '0' and a.aaa115 not in ('009','029','039') order by a.aae003");
/* 2400 */     HBSession sess = HBUtil.getHBSession();
/* 2401 */     CommonQueryBS query = new CommonQueryBS();
/* 2402 */     query.setConnection(sess.connection());
/* 2403 */     query.setQuerySQL(sql.toString());
/* 2404 */     Vector<?> vector = query.query();
/* 2405 */     Iterator<?> iterator = vector.iterator();
/* 2406 */     List<Ac43DTO> list = new ArrayList<Ac43DTO>();
/* 2407 */     if (iterator.hasNext()) {
/* 2408 */       while (iterator.hasNext()) {
/* 2409 */         HashMap tmp = (HashMap)iterator.next();
/* 2410 */         Ac43DTO dto = new Ac43DTO();
/* 2411 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 2412 */         list.add(dto);
/*      */       } 
/*      */       
/* 2415 */       Long end_month = Long.valueOf(String.valueOf((new SysCal()).getOpym().toString()) + "01");
/* 2416 */       Long begin_month = Long.valueOf(String.valueOf(((Ac43DTO)list.get(list.size() - 1)).getAae003().toString()) + "01");
/* 2417 */       int between = DateUtil.monthsBetween_D(end_month, begin_month);
/* 2418 */       if (between > 4) {
/* 2419 */         return (new StringBuilder(String.valueOf(between - 1))).toString();
/*      */       }
/* 2421 */       return "false";
/*      */     } 
/*      */ 
/*      */     
/* 2425 */     return "false";
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<Long> checkAac001(Long aaz002) throws AppException {
/* 2432 */     StringBuffer sql = new StringBuffer();
/*      */ 
/*      */     
/* 2435 */     sql.append("select distinct a.aac001 from ac22 a,aa50 b,ab01 c where a.aaz308=b.aaz308  and a.aaz001=c.aaz001 and c.EAB014='8' and b.aaz002 = " + aaz002);
/*      */     
/* 2437 */     HBSession sess = HBUtil.getHBSession();
/* 2438 */     CommonQueryBS query = new CommonQueryBS();
/* 2439 */     query.setConnection(sess.connection());
/* 2440 */     query.setQuerySQL(sql.toString());
/* 2441 */     Vector<?> vector = query.query();
/* 2442 */     Iterator<?> iterator = vector.iterator();
/* 2443 */     List<Long> list = new ArrayList<Long>();
/* 2444 */     if (iterator.hasNext()) {
/* 2445 */       while (iterator.hasNext()) {
/* 2446 */         HashMap tmp = (HashMap)iterator.next();
/* 2447 */         Long aac001 = Long.valueOf(tmp.get("aac001").toString());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 2454 */         list.add(aac001);
/*      */       } 
/*      */ 
/*      */ 
/*      */       
/* 2459 */       return list;
/*      */     } 
/* 2461 */     return null;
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
/*      */   public List<PersonAccountDTO> getPersonAccountInfo(String aab023, String eab009, String aab001, String aab002, String eac001, String eac002, String aac031, String aae140, String aab301) throws AppException {
/* 2478 */     HBSession sess = HBUtil.getHBSession();
/*      */     
/* 2480 */     StringBuffer sql = new StringBuffer();
/* 2481 */     sql.append("select distinct d.eac001,d.aac001,d.aac003,a.aaz159,c.aab001 from ac02 a,ac20 b,ab01 c,ac01 d,ae10 e where a.aaz159=b.aaz159 and b.aaz001=c.aaz001 and c.aaz001=e.aaz001 and b.aac001=d.aac001 and a.eac070 in ('0','1')   and a.aac008='1' ");
/*      */ 
/*      */ 
/*      */     
/* 2485 */     if (!aac031.equals("") && aac031 != null) {
/* 2486 */       sql.append(" and b.aac031='" + aac031 + "'");
/*      */     }
/* 2488 */     if (!aae140.equals("") && aae140 != null) {
/* 2489 */       sql.append(" and b.aae140='" + aae140 + "'");
/*      */     } else {
/* 2491 */       sql.append(" and b.aae140 in ('10','11') ");
/*      */     } 
/* 2493 */     if (!aab023.equals("") && aab023 != null) {
/* 2494 */       sql.append(" and c.aab023='" + aab023 + "'");
/*      */     }
/* 2496 */     if (!eab009.equals("") && eab009 != null) {
/* 2497 */       sql.append(" and c.eab009='" + eab009 + "'");
/*      */     }
/* 2499 */     if (!aab001.equals("") && aab001 != null) {
/* 2500 */       sql.append(" and c.aab001>='" + aab001 + "'");
/*      */     }
/* 2502 */     if (!aab002.equals("") && aab002 != null) {
/* 2503 */       sql.append(" and c.aab001<='" + aab002 + "'");
/*      */     }
/* 2505 */     if (!eac001.equals("") && eac001 != null) {
/* 2506 */       sql.append(" and d.eac001>='" + eac001 + "'");
/*      */     }
/* 2508 */     if (!eac002.equals("") && eac002 != null) {
/* 2509 */       sql.append(" and d.eac001<='" + eac002 + "'");
/*      */     }
/* 2511 */     if (!aab301.equals("") && aab301 != null) {
/* 2512 */       sql.append(" and e.aab301<='" + aab301 + "'");
/*      */     }
/* 2514 */     sql.append("  order by c.aab001,d.eac001");
/* 2515 */     CommonQueryBS query = new CommonQueryBS();
/* 2516 */     query.setConnection(sess.connection());
/* 2517 */     query.setQuerySQL(sql.toString());
/* 2518 */     Vector<?> vector = query.query();
/* 2519 */     Iterator<?> iterator = vector.iterator();
/* 2520 */     List<PersonAccountDTO> dtoLst = new ArrayList<PersonAccountDTO>();
/* 2521 */     if (iterator.hasNext()) {
/* 2522 */       while (iterator.hasNext()) {
/* 2523 */         HashMap tmp = (HashMap)iterator.next();
/* 2524 */         PersonAccountDTO dto = new PersonAccountDTO();
/* 2525 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 2526 */         dtoLst.add(dto);
/*      */       } 
/* 2528 */       return dtoLst;
/*      */     } 
/* 2530 */     return null;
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
/*      */   public List<PersonAccountDTO> getPersonAccountInfotwo(String aab023, String eab009, String aab001, String aab002, String eac001, String eac002, String aac031, String aae140, String aab301) throws AppException {
/* 2547 */     HBSession sess = HBUtil.getHBSession();
/*      */     
/* 2549 */     StringBuffer sql = new StringBuffer();
/* 2550 */     sql.append("select distinct c.aab001,e.aab004,count(b.aac001) counts from ac02 a,ac20 b,ab01 c,ac01 d,ae10 e where a.aaz159=b.aaz159 and b.aaz001=c.aaz001 and b.aac001=d.aac001 and c.aaz001=e.aaz001 and a.eac070 in ('0','1')   and a.aac008='1' ");
/*      */ 
/*      */ 
/*      */     
/* 2554 */     if (!aae140.equals("") && aae140 != null) {
/* 2555 */       sql.append(" and b.aae140='" + aae140 + "'");
/*      */     } else {
/* 2557 */       sql.append(" and b.aae140 in ('10','11') ");
/*      */     } 
/* 2559 */     if (!aac031.equals("") && aac031 != null) {
/* 2560 */       sql.append(" and b.aac031='" + aac031 + "'");
/*      */     }
/* 2562 */     if (!aab023.equals("") && aab023 != null) {
/* 2563 */       sql.append(" and c.aab023='" + aab023 + "'");
/*      */     }
/* 2565 */     if (!eab009.equals("") && eab009 != null) {
/* 2566 */       sql.append(" and c.eab009='" + eab009 + "'");
/*      */     }
/* 2568 */     if (!aab001.equals("") && aab001 != null) {
/* 2569 */       sql.append(" and c.aab001>='" + aab001 + "'");
/*      */     }
/* 2571 */     if (!aab002.equals("") && aab002 != null) {
/* 2572 */       sql.append(" and c.aab001<='" + aab002 + "'");
/*      */     }
/* 2574 */     if (!eac001.equals("") && eac001 != null) {
/* 2575 */       sql.append(" and d.eac001>='" + eac001 + "'");
/*      */     }
/* 2577 */     if (!eac002.equals("") && eac002 != null) {
/* 2578 */       sql.append(" and d.eac001<='" + eac002 + "'");
/*      */     }
/* 2580 */     if (!aab301.equals("") && aab301 != null) {
/* 2581 */       sql.append(" and e.aab301<='" + aab301 + "'");
/*      */     }
/* 2583 */     sql.append(" group by c.aab001,e.aab004  order by c.aab001");
/* 2584 */     CommonQueryBS query = new CommonQueryBS();
/* 2585 */     query.setConnection(sess.connection());
/* 2586 */     query.setQuerySQL(sql.toString());
/* 2587 */     Vector<?> vector = query.query();
/* 2588 */     Iterator<?> iterator = vector.iterator();
/* 2589 */     List<PersonAccountDTO> dtoLst = new ArrayList<PersonAccountDTO>();
/* 2590 */     if (iterator.hasNext()) {
/* 2591 */       while (iterator.hasNext()) {
/* 2592 */         HashMap tmp = (HashMap)iterator.next();
/* 2593 */         PersonAccountDTO dto = new PersonAccountDTO();
/* 2594 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 2595 */         dtoLst.add(dto);
/*      */       } 
/* 2597 */       return dtoLst;
/*      */     } 
/* 2599 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void alertEac151(Long aac001, String aac155, String aac156) throws AppException {
/* 2608 */     HBSession sess = HBUtil.getHBSession();
/* 2609 */     if (aac156 != null && !aac156.equalsIgnoreCase("")) {
/* 2610 */       Query query_ac10 = sess.createQuery("from Ac10 a where a.aac001=:aac001 and a.aac155=:aac155 ");
/* 2611 */       query_ac10.setLong("aac001", aac001.longValue());
/* 2612 */       query_ac10.setString("aac155", aac155);
/* 2613 */       List<Ac10> list_ac10 = query_ac10.list();
/* 2614 */       if (list_ac10 != null && !list_ac10.isEmpty()) {
/* 2615 */         if (!((Ac10)list_ac10.get(0)).getAac156().equalsIgnoreCase(aac156)) {
/* 2616 */           Ac10 ac10 = list_ac10.get(0);
/* 2617 */           ac10.setAac156(aac156);
/* 2618 */           sess.save(ac10);
/*      */         } 
/*      */       } else {
/*      */         
/* 2622 */         Ac10 ac10 = new Ac10();
/* 2623 */         ac10.setAac001(aac001);
/* 2624 */         ac10.setAaz305(Long.valueOf(HBUtil.getSequence("SQ_AAZ305")));
/* 2625 */         ac10.setAac155(aac155);
/* 2626 */         ac10.setAac156(aac156);
/* 2627 */         sess.save(ac10);
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public List<AddRegNewReadDTO> checkDslw(Long aac001) throws AppException {
/* 2634 */     HBSession sess = HBUtil.getHBSession();
/* 2635 */     StringBuffer sql = new StringBuffer();
/* 2636 */     sql.append("select b.aaz002,b.eac151,a.aac001,a.aac003,a.aae135,a.eac001  from ac01 a,dslw b where a.aac001=b.aac001 and flag='0' and a.aac001=" + aac001);
/* 2637 */     CommonQueryBS query = new CommonQueryBS();
/* 2638 */     query.setConnection(sess.connection());
/* 2639 */     query.setQuerySQL(sql.toString());
/* 2640 */     Vector<?> vector = query.query();
/* 2641 */     Iterator<?> iterator = vector.iterator();
/* 2642 */     List<AddRegNewReadDTO> dtoLst = new ArrayList<AddRegNewReadDTO>();
/* 2643 */     if (iterator.hasNext()) {
/* 2644 */       while (iterator.hasNext()) {
/* 2645 */         HashMap tmp = (HashMap)iterator.next();
/* 2646 */         AddRegNewReadDTO dto = new AddRegNewReadDTO();
/* 2647 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 2648 */         dtoLst.add(dto);
/*      */       } 
/* 2650 */       return dtoLst;
/*      */     } 
/* 2652 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void checkInjury(Long aac001) throws AppException {
/* 2658 */     HBSession sess = HBUtil.getHBSession();
/* 2659 */     StringBuffer sql = new StringBuffer();
/* 2660 */     sql.append("select a.* from ac20 a,ab01 b where a.aac031='1' and a.aaz001=b.aaz001 and b.eab014='0' and a.aac001=" + aac001);
/* 2661 */     CommonQueryBS query = new CommonQueryBS();
/* 2662 */     query.setConnection(sess.connection());
/* 2663 */     query.setQuerySQL(sql.toString());
/* 2664 */     Vector<?> vector = query.query();
/* 2665 */     Iterator<?> iterator = vector.iterator();
/* 2666 */     if (iterator.hasNext()) {
/* 2667 */       throw new AppException("璇ヤ汉杩樻湁鍙傚姞杩囨甯稿崟浣嶄簲闄╋紝璇峰厛鍑忓皯鍐嶅鍔?);
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void checkInjurytwo(Long aac001, Long aaz001) throws AppException {
/* 2675 */     HBSession sess = HBUtil.getHBSession();
/* 2676 */     String eac145 = "0";
/* 2677 */     Query queryHql = sess.createQuery("from Ac10 a where a.aac001=:aac001 and a.aac155='EAC145' and a.aac001=:aac001").setLong("aac001", aac001.longValue());
/* 2678 */     if (queryHql.list().size() == 1) {
/* 2679 */       Ac10 ac10 = queryHql.list().get(0);
/* 2680 */       eac145 = ac10.getAac156();
/*      */     } 
/* 2682 */     if (!eac145.equals("1")) {
/*      */       
/* 2684 */       StringBuffer sql = new StringBuffer();
/* 2685 */       sql.append("select a.* from ac20 a where a.aae140='10' and a.aaz001=" + aaz001 + " and a.aac001=" + aac001);
/* 2686 */       CommonQueryBS query = new CommonQueryBS();
/* 2687 */       query.setConnection(sess.connection());
/* 2688 */       query.setQuerySQL(sql.toString());
/* 2689 */       Vector<?> vector = query.query();
/* 2690 */       Iterator<?> iterator = vector.iterator();
/* 2691 */       if (iterator.hasNext()) {
/* 2692 */         throw new AppException("涓嶈兘鍦ㄥ悓涓€瀹跺崟浣嶅仛浜旈櫓鍜屽崟鐙伐浼ょ殑鍒囨崲");
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public int checkPension(Long aac001) throws AppException {
/* 2702 */     HBSession sess = HBUtil.getHBSession();
/* 2703 */     Query query_ac01 = sess.createQuery("from Ac02 a where a.aac001=:aac001 and a.aae140 in ('13','12','11') and a.aac008='1' ");
/* 2704 */     query_ac01.setLong("aac001", aac001.longValue());
/* 2705 */     List<Ac02> ac01Lst = query_ac01.list();
/* 2706 */     if (ac01Lst != null && !ac01Lst.isEmpty()) {
/* 2707 */       throw new AppException("璇ヤ汉鍦ㄥ弬鍔犱簨涓氬吇鑰侊紝鍦熷緛鎴栧眳淇濆湪淇濊姹傚厛閫€淇濇敮浠樻帀涓笎鍚庡啀鏉ュ仛璇ユā蹇弬淇?);
/*      */     }
/*      */     
/* 2710 */     Query query_ac02 = sess.createQuery("from Ac02 a where a.aac001=:aac001 and a.aae140='10' and a.aac008='1' ");
/* 2711 */     query_ac02.setLong("aac001", aac001.longValue());
/* 2712 */     List<Ac02> ac02Lst = query_ac02.list();
/* 2713 */     if (ac02Lst != null && !ac02Lst.isEmpty()) {
/* 2714 */       return 0;
/*      */     }
/*      */     
/* 2717 */     Query query = sess.createQuery("from Ac02 a where a.aac001=:aac001 and a.aae140 in ('10') and a.aac008='4' ");
/* 2718 */     query.setLong("aac001", aac001.longValue());
/* 2719 */     List<Ac02> ac02 = query_ac02.list();
/* 2720 */     if (ac02 != null && !ac02.isEmpty()) {
/* 2721 */       return 1;
/*      */     }
/* 2723 */     return 2;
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
/*      */   public List<Ac45DTO> calculates(String aab034, Double aic020, SubsequentCollectionDTO dto, SubsequentCollectionCalculateIntFace ifs, boolean flag) throws AppException {
/* 2759 */     if (dto.getList().size() < 1)
/* 2760 */       throw new AppException("娌℃湁闇€瑕佺即璐圭殑淇℃伅锛?); 
/* 2761 */     HBSession session = HBUtil.getHBSession();
/* 2762 */     for (int i = 0; i < dto.getList().size(); i++) {
/* 2763 */       ((SubsequentCollectionDTO.Inner)dto.getList().get(i)).setAab033(dto.getAab033());
/* 2764 */       if (ifs.getNoSubsequentCollectionInsurance().contains((
/* 2765 */           (SubsequentCollectionDTO.Inner)dto.getList().get(i)).getAae140())) {
/* 2766 */         throw new AppException(
/* 2767 */             String.valueOf(CodeManager.getValueByCode("AAE140", ((SubsequentCollectionDTO.Inner)dto.getList().get(i)).getAae140())) + 
/* 2768 */             "涓嶈兘缂磋垂锛?);
/*      */       }
/*      */     } 
/* 2771 */     List<Ac45DTO> list = new ArrayList<Ac45DTO>();
/* 2772 */     List<Aa51DTO> list_aa51 = new ArrayList<Aa51DTO>();
/* 2773 */     Ac01 ac01 = null;
/* 2774 */     Long aaa054 = new Long(0L);
/* 2775 */     for (int j = 0; j < dto.getList().size(); j++) {
/* 2776 */       ifs.checkBegin(((SubsequentCollectionDTO.Inner)dto.getList().get(j)).getEaz036(), (
/* 2777 */           (SubsequentCollectionDTO.Inner)dto.getList().get(j)).getEaz037(), ((SubsequentCollectionDTO.Inner)dto.getList().get(j)).getAae140());
/* 2778 */       list_aa51.clear();
/* 2779 */       Query query = session
/* 2780 */         .createQuery("select a from Ac01 a,Ac02 b where a.aac001 = b.aac001 and b.aaz159=:aaz159");
/* 2781 */       query.setLong("aaz159", ((SubsequentCollectionDTO.Inner)dto.getList().get(j)).getAaz159().longValue());
/* 2782 */       if (((SubsequentCollectionDTO.Inner)dto.getList().get(j)).getAae140().startsWith("2")) {
/* 2783 */         ac01 = query.list().get(0);
/* 2784 */         aaa054 = Long.valueOf(String.valueOf((int)Arith.div(
/* 2785 */                 DateUtil.monthsBetween_D(DateUtil.sysDateToNum(), 
/* 2786 */                   ac01.getAac006()), 12.0D)));
/*      */       } 
/* 2788 */       list_aa51 = get_DeferredParas(aab034, aic020, dto.getAaa121(), (
/* 2789 */           (SubsequentCollectionDTO.Inner)dto.getList().get(j)).getEaz036(), ((SubsequentCollectionDTO.Inner)dto.getList().get(j)).getEaz037(), (
/* 2790 */           (SubsequentCollectionDTO.Inner)dto.getList().get(j)).getAaz157(), (
/* 2791 */           (SubsequentCollectionDTO.Inner)dto.getList().get(j)).getEaa048(), ((SubsequentCollectionDTO.Inner)dto.getList().get(j)).getAae140(), (
/* 2792 */           (SubsequentCollectionDTO.Inner)dto.getList().get(j)).getEzd001(), aaa054, flag);
/* 2793 */       list.addAll(
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/* 2800 */           calculatethree(dto.getAaa121(), ((SubsequentCollectionDTO.Inner)dto.getList().get(j)).getAaz157(), ((SubsequentCollectionDTO.Inner)dto.getList().get(j)).getAaz159(), ((SubsequentCollectionDTO.Inner)dto.getList().get(j)).getAaz001(), ((SubsequentCollectionDTO.Inner)dto.getList().get(j)).getAac001(), ((SubsequentCollectionDTO.Inner)dto.getList().get(j)).getAae140(), ((SubsequentCollectionDTO.Inner)dto.getList().get(j)).getEzd001(), ((SubsequentCollectionDTO.Inner)dto.getList().get(j)).getAab033(), dto.getEaa035(), dto.getEaz133(), ((SubsequentCollectionDTO.Inner)dto.getList().get(j)).getEac003(), dto.getAaa115(), list_aa51, ifs));
/*      */     } 
/* 2802 */     return list;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<Ac45DTO> calculatethree(String aaa121, Long aaz157, Long aaz159, Long aaz001, Long aac001, String aae140, String ezd001, String aab033, String eaa035, String eaz133, Long eac003, String aaa115, List<Aa51DTO> lst, SubsequentCollectionCalculateIntFace ifs) throws AppException {
/* 2810 */     if (lst == null || lst.size() < 1)
/* 2811 */       return null; 
/* 2812 */     List<Ac45DTO> list = new ArrayList<Ac45DTO>();
/* 2813 */     for (int i = 0; i < lst.size(); i++) {
/* 2814 */       Ac45DTO ac45 = new Ac45DTO();
/* 2815 */       ac45.setAaa121(aaa121);
/* 2816 */       ac45.setAaz157(aaz157);
/* 2817 */       ac45.setAaz159(aaz159);
/* 2818 */       ac45.setAaz001(aaz001);
/* 2819 */       ac45.setAac001(aac001);
/* 2820 */       ac45.setAae140(((Aa51DTO)lst.get(i)).getAae140());
/* 2821 */       ac45.setAab033(aab033);
/* 2822 */       ac45.setEac003(eac003);
/* 2823 */       ac45.setAaa115(aaa115);
/* 2824 */       ac45.setEaa035(eaa035);
/* 2825 */       ac45.setEaz133(eaz133);
/* 2826 */       ac45.setEzd001(ezd001);
/* 2827 */       ifs.calculate(ac45, lst.get(i), eac003);
/* 2828 */       list.add(ac45);
/*      */     } 
/* 2830 */     return list;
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
/*      */   public List<Aa51DTO> get_DeferredParas(String aab034, Double aic020, String aaa121, Long eaz036, Long eaz037, Long aaz157, double eaa048, String aae140, String ezd001, Long aaa054, boolean flag) throws AppException {
/* 2862 */     if (!flag) {
/* 2863 */       if (aaz157 == null)
/* 2864 */         throw new AppException("娌℃湁浜哄憳淇濋櫓鏄庣粏"); 
/* 2865 */       if (aaz157.longValue() == 0L)
/* 2866 */         throw new AppException("娌℃湁浜哄憳淇濋櫓鏄庣粏"); 
/*      */     } 
/* 2868 */     List<Aa51DTO> lst = new LinkedList<Aa51DTO>();
/*      */     
/* 2870 */     Aa51DTO aa51dto = new Aa51DTO();
/* 2871 */     aa51dto.setAaz314(Long.valueOf(HBUtil.getSequence("SQ_AAZ314")));
/* 2872 */     aa51dto.setAaa121(aaa121);
/* 2873 */     aa51dto.setAae140(aae140);
/* 2874 */     aa51dto.setEzd001(ezd001);
/* 2875 */     aa51dto.setEaz036(eaz036);
/* 2876 */     aa51dto.setEaz037(eaz037);
/* 2877 */     if (aab034.equals("1")) {
/* 2878 */       aa51dto.setEaa006(aic020.doubleValue());
/* 2879 */       aa51dto.setAaa041(0.08D);
/* 2880 */       aa51dto.setAaa042(0.04D);
/* 2881 */     } else if (aab034.equals("2")) {
/* 2882 */       aa51dto.setEaa006(aic020.doubleValue());
/* 2883 */       aa51dto.setAaa041(0.08D);
/* 2884 */       aa51dto.setAaa042(0.1D);
/*      */     } 
/* 2886 */     aa51dto.setEaa010(0.0D);
/* 2887 */     aa51dto.setEaa007(0.0D);
/* 2888 */     aa51dto.setAaa046(0.0D);
/* 2889 */     aa51dto.setEaa013(0.0D);
/* 2890 */     aa51dto.setAaa048(0.0D);
/* 2891 */     aa51dto.setEaa014(0.0D);
/* 2892 */     aa51dto.setAaa050(0.0D);
/* 2893 */     aa51dto.setEaa040(0.0D);
/* 2894 */     aa51dto.setAaa045(0.08D);
/* 2895 */     aa51dto.setEaa042(0.0D);
/* 2896 */     aa51dto.setAaa043(0.0D);
/* 2897 */     aa51dto.setEaa043(0.0D);
/* 2898 */     aa51dto.setAaa047(0.0D);
/* 2899 */     aa51dto.setEaa044(0.0D);
/* 2900 */     aa51dto.setAaa049(0.0D);
/* 2901 */     aa51dto.setEaa045(0.0D);
/* 2902 */     aa51dto.setAaa051(0.0D);
/* 2903 */     aa51dto.setEaa046(0.0D);
/* 2904 */     lst.add(aa51dto);
/*      */     
/* 2906 */     return lst;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<Ac38DTO> findAc38Data(Long aac001) throws AppException {
/* 2913 */     HBSession sess = HBUtil.getHBSession();
/* 2914 */     Query query_ac38 = sess.createQuery("from Ac38 a where a.aac001=:aac001 and a.aae078='0' ");
/* 2915 */     query_ac38.setLong("aac001", aac001.longValue());
/* 2916 */     List<Ac38> ac38Lst = query_ac38.list();
/* 2917 */     List<Ac38DTO> list = new ArrayList<Ac38DTO>();
/* 2918 */     if (ac38Lst != null && !ac38Lst.isEmpty()) {
/* 2919 */       for (int i = 0; i < ac38Lst.size(); i++) {
/* 2920 */         Ac38DTO dto = new Ac38DTO();
/* 2921 */         CopyIgnoreProperty.copy(ac38Lst.get(i), dto);
/* 2922 */         list.add(dto);
/*      */       } 
/* 2924 */       return list;
/*      */     } 
/* 2926 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public Double getAic010(Long aic002, String aaa121) throws AppException {
/* 2932 */     HBSession sess = HBUtil.getHBSession();
/* 2933 */     Query query = sess.createQuery("from Aa52 a where a.aaa121=:aaa121 and a.aae100='1' ");
/* 2934 */     query.setString("aaa121", aaa121);
/* 2935 */     List<Aa52> aa52Lst = query.list();
/* 2936 */     if (aa52Lst != null && !aa52Lst.isEmpty()) {
/* 2937 */       return Double.valueOf(Arith.mul(((Aa52)aa52Lst.get(0)).getEaa007().doubleValue(), aic002.longValue()));
/*      */     }
/* 2939 */     throw new AppException("鍙栦笉鍒?21鍖讳繚琛ョ即瑙勫垯鍙傛暟");
/*      */   }
/*      */ 
/*      */   
/*      */   public Long getAic162(Long aac001) throws AppException {
/* 2944 */     HBSession sess = HBUtil.getHBSession();
/* 2945 */     Query query = sess.createQuery("from Ic10 a where a.id.aac001=:aac001 and a.id.aae140 in ('10','11') ");
/* 2946 */     query.setLong("aac001", aac001.longValue());
/* 2947 */     List<Ic10> ic10Lst = query.list();
/* 2948 */     if (ic10Lst != null && !ic10Lst.isEmpty()) {
/* 2949 */       return Long.valueOf(DateUtil.dateToString(((Ic10)ic10Lst.get(0)).getAic162(), "yyyyMM"));
/*      */     }
/* 2951 */     return Long.valueOf(0L);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean checkAlate(Long aac001) throws AppException {
/* 2960 */     HBSession sess = HBUtil.getHBSession();
/* 2961 */     StringBuffer sql = new StringBuffer();
/* 2962 */     sql.append("select a.* from v_ac20 a,aa50 b,ae02 c where a.aaz308=b.aaz308 and b.aaz002=c.aaz002  and a.aae140='12' and a.aac001=" + aac001 + " and c.aaa121='A20083'");
/* 2963 */     CommonQueryBS query = new CommonQueryBS();
/* 2964 */     query.setConnection(sess.connection());
/* 2965 */     query.setQuerySQL(sql.toString());
/* 2966 */     Vector<?> vector = query.query();
/* 2967 */     Iterator<?> iterator = vector.iterator();
/* 2968 */     List<PersonAccountDTO> dtoLst = new ArrayList<PersonAccountDTO>();
/* 2969 */     if (iterator.hasNext()) {
/* 2970 */       return false;
/*      */     }
/* 2972 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean checkAac001Aae140(Long aac001) throws AppException {
/* 2979 */     HBSession sess = HBUtil.getHBSession();
/*      */ 
/*      */     
/* 2982 */     Query query = sess.createQuery("from Ad10 a where a.aaa121 in ('A20062','A20033') and a.aae017='0' and a.ead136<>'0' and aac001=:aac001");
/* 2983 */     query.setLong("aac001", aac001.longValue());
/* 2984 */     List<Ad10> ad10Lst = query.list();
/*      */     
/* 2986 */     Query query2 = sess.createQuery("from Ac45 a where a.aaa121='A20033' and a.aac001=:aac001");
/* 2987 */     query2.setLong("aac001", aac001.longValue());
/* 2988 */     List<Ac45> ac45Lst = query2.list();
/* 2989 */     if (ad10Lst.size() > 0 || ac45Lst.size() > 0) {
/* 2990 */       return true;
/*      */     }
/* 2992 */     Query query_1 = sess.createQuery("from Ac10 where aac001=:aac001 and aac155='AKC021' and aac156<>'99' and (aac156 like '8%' or aac156 like '2%' or aac156 like '9%')");
/* 2993 */     query_1.setLong("aac001", aac001.longValue());
/* 2994 */     List<Ac10> ac10Lst = query_1.list();
/* 2995 */     if (ac10Lst != null && !ac10Lst.isEmpty()) {
/*      */       
/* 2997 */       Query query_kc51 = sess.createQuery("from Kc51 a where a.aac001=:aac001 and a.eae020<>'25' and to_char(sysdate,'yyyymmdd') between aae030 and nvl(aae031,'99999999') and a.aae100='1'");
/* 2998 */       query_kc51.setLong("aac001", aac001.longValue());
/* 2999 */       List<Kc51> list_kc51 = query_kc51.list();
/* 3000 */       if (list_kc51.size() > 0) {
/* 3001 */         String eae020 = ((Kc51)list_kc51.get(0)).getEae020();
/* 3002 */         String akc021 = ((Kc51)list_kc51.get(0)).getAkc021();
/* 3003 */         if (eae020.equals("24")) {
/* 3004 */           query_kc51 = sess.createQuery("from Kc51 a where a.eae020<>'29' and a.eae020<>'25' and a.aac001=:aac001 and 20101231 between aae030 and nvl(aae031,'99999999') and a.aae100='1'").setLong("aac001", aac001.longValue());
/* 3005 */           if (query_kc51.list().size() > 0) {
/* 3006 */             return true;
/*      */           }
/* 3008 */           return false;
/*      */         } 
/*      */         
/* 3011 */         if (eae020.equals("20")) {
/* 3012 */           query_kc51 = sess.createQuery("from Kc51 a where a.eae020='20' and (a.akc021 like '2%' or a.akc021 like '9%') and a.aac001=:aac001 and 20100431 between aae030 and nvl(aae031,'99999999') and a.aae100='1'").setLong("aac001", aac001.longValue());
/* 3013 */           if (query_kc51.list().size() > 0) {
/* 3014 */             return true;
/*      */           }
/* 3016 */           return false;
/*      */         } 
/*      */       } 
/*      */ 
/*      */ 
/*      */       
/* 3022 */       return false;
/*      */     } 
/*      */     
/* 3025 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public int checkAc38Info(Long aac001) throws AppException {
/* 3032 */     HBSession sess = HBUtil.getHBSession();
/* 3033 */     Query query = sess.createQuery("from Ac38 where aaa121='T20022' and aae078=0 and aac001=:aac001");
/* 3034 */     query.setLong("aac001", aac001.longValue());
/* 3035 */     List<Ac38> ac45Lst = query.list();
/* 3036 */     if (ac45Lst != null && !ac45Lst.isEmpty()) {
/* 3037 */       return 1;
/*      */     }
/* 3039 */     Query query_1 = sess.createQuery("from Ac38 where aaa121='A21001' and aae078=0 and aac001=:aac001");
/* 3040 */     query_1.setLong("aac001", aac001.longValue());
/* 3041 */     List<Ac38> ac10Lst = query_1.list();
/* 3042 */     if (ac10Lst != null && !ac10Lst.isEmpty()) {
/* 3043 */       return 2;
/*      */     }
/* 3045 */     return 0;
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
/*      */   public KeyAndValueDTO<Long, Long> getAae030(Long aac001) throws AppException {
/* 3057 */     HBSession sess = HBUtil.getHBSession();
/* 3058 */     Query query = sess.createQuery("from Ac01 where aac001=:aac001");
/* 3059 */     query.setLong("aac001", aac001.longValue());
/* 3060 */     List<Ac01> ac01Lst = query.list();
/* 3061 */     KeyAndValueDTO<Long, Long> dto = new KeyAndValueDTO();
/* 3062 */     StringBuffer sql = new StringBuffer();
/* 3063 */     sql.append("select Sbp_Public.f_Add_Month(to_char(b.aae079,'yyyymm'),-1) aae079 from ac39 a,ad10 b where a.aaa121=b.aaa121 and b.aae140='20' and b.aac001=" + aac001 + " and a.aac001=b.aac001 and ead136<>'0'");
/* 3064 */     CommonQueryBS query_ad10 = new CommonQueryBS();
/* 3065 */     query_ad10.setConnection(sess.connection());
/* 3066 */     query_ad10.setQuerySQL(sql.toString());
/* 3067 */     Vector<?> vector = query_ad10.query();
/* 3068 */     Iterator<?> iterator = vector.iterator();
/* 3069 */     Long aae079 = Long.valueOf(0L);
/* 3070 */     while (iterator.hasNext()) {
/* 3071 */       HashMap tmp = (HashMap)iterator.next();
/* 3072 */       aae079 = Long.valueOf(tmp.get("aae079").toString());
/*      */     } 
/* 3074 */     if (aae079.longValue() == 0L) {
/* 3075 */       throw new AppException(String.valueOf(((Ac01)ac01Lst.get(0)).getAae135()) + "璇ヤ汉鍛樻病鏈夊埌璐︽暟鎹?);
/*      */     }
/* 3077 */     dto.setValue(aae079);
/* 3078 */     if (ac01Lst != null && !ac01Lst.isEmpty()) {
/* 3079 */       Long aac006 = Long.valueOf(((Ac01)ac01Lst.get(0)).getAac006().toString().substring(0, 6));
/* 3080 */       Long month = Long.valueOf(Long.valueOf(DateUtil.monthsBetween_L(Long.valueOf(201112L), aac006)).longValue() + 1L);
/* 3081 */       if (((Ac01)ac01Lst.get(0)).getAac004().equalsIgnoreCase("1")) {
/* 3082 */         if (month.longValue() < 720L) {
/* 3083 */           dto.setKey(Long.valueOf(0L));
/*      */         } else {
/* 3085 */           dto.setKey(Long.valueOf(201111L));
/*      */         } 
/* 3087 */       } else if (((Ac01)ac01Lst.get(0)).getAac004().equalsIgnoreCase("2")) {
/* 3088 */         if (month.longValue() < 600L) {
/* 3089 */           dto.setKey(Long.valueOf(0L));
/*      */         } else {
/* 3091 */           dto.setKey(Long.valueOf(201111L));
/*      */         } 
/*      */       } else {
/* 3094 */         throw new AppException("娌℃湁鎵惧埌璇ヤ汉鍛樼殑鍩烘湰淇℃伅涓殑鎬у埆鏈夐棶棰樿缁存姢");
/*      */       } 
/*      */     } else {
/* 3097 */       throw new AppException("娌℃湁鎵惧埌璇ヤ汉鍛樼殑鍩烘湰淇℃伅");
/*      */     } 
/* 3099 */     return dto;
/*      */   }
/*      */   public boolean getInjury(Long aac001) throws AppException {
/* 3102 */     HBSession sess = HBUtil.getHBSession();
/* 3103 */     Query query_ac20 = sess.createQuery("from Ac20 a where a.aac001=:aac001 and a.aac031='1' and a.aae140='30' and a.aaz289=3004");
/* 3104 */     query_ac20.setLong("aac001", aac001.longValue());
/* 3105 */     List<Ac20> ac20Lst = query_ac20.list();
/* 3106 */     if (!ac20Lst.isEmpty()) {
/* 3107 */       return true;
/*      */     }
/* 3109 */     return false;
/*      */   }
/*      */ 
/*      */   
/*      */   public PropertyAlterDTO getAac003Eab014(Long aac001, Long aaz001) throws AppException {
/* 3114 */     PropertyAlterDTO pro = new PropertyAlterDTO();
/* 3115 */     HBSession sess = HBUtil.getHBSession();
/* 3116 */     List<Ac01> ac01List = sess.createQuery("from Ac01 where aac001=" + aac001).list();
/* 3117 */     pro.setAac003(((Ac01)ac01List.get(0)).getAac003());
/* 3118 */     List<Ab01> ab01List = sess.createQuery("from Ab01 where aaz001=" + aaz001).list();
/* 3119 */     pro.setEab014(((Ab01)ab01List.get(0)).getEab014());
/* 3120 */     return pro;
/*      */   }
/*      */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\archivesbuild\bs\ShuXingAlterBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
