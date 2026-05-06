/*      */ package WEB.com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs;
/*      */ 
/*      */ import com.insigma.odin.framework.AppException;
/*      */ import com.insigma.odin.framework.BSSupport;
/*      */ import com.insigma.odin.framework.comm.CodeManager;
/*      */ import com.insigma.odin.framework.persistence.HBSession;
/*      */ import com.insigma.odin.framework.persistence.HBUtil;
/*      */ import com.insigma.odin.framework.util.BeanUtil;
/*      */ import com.insigma.siis.local.business.accountmanage.bs.AccoutPublicBS;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ArchiveQueryDTO;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ArchiveregDTO;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.CollectRuleDTO;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.OrgInfoPublicBS;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicDTO;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelInsuranceDTO;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.RetireInjureTerminateDTO;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.SaveOrgInsDTO;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsPublicBS;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ab02;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac05;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac25;
/*      */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.ArchivesCommonBS;
/*      */ import com.insigma.siis.local.business.civiladmin.entity.Kc61;
/*      */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*      */ import com.insigma.siis.local.business.common.entity.Ab01;
/*      */ import com.insigma.siis.local.business.common.entity.Ae10;
/*      */ import com.insigma.siis.local.business.fundcollect.bs.PersonnelCollectBS;
/*      */ import com.insigma.siis.local.business.fundcollect.entity.Ac43;
/*      */ import com.insigma.siis.local.business.medicalmgmt.blacklistmgmt.entity.Kc51;
/*      */ import com.insigma.siis.local.business.medicalmgmt.blacklistmgmt.entity.Kc53;
/*      */ import com.insigma.siis.local.module.accoutmgmt.oldagetransoutapply.Ac43AccoutmgmtDTO;
/*      */ import com.insigma.siis.local.module.fundcollection.contrbaseadjapply.Ac20DataDTO;
/*      */ import com.insigma.siis.local.module.organizationmgmt.abnormalunit.UnitInsureDTO;
/*      */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*      */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*      */ import com.insigma.siis.local.util.DateUtil;
/*      */ import com.insigma.siis.local.util.FourParameter;
/*      */ import com.insigma.siis.local.util.KeyAndValueDTO;
/*      */ import com.insigma.siis.local.util.SysCal;
/*      */ import java.util.ArrayList;
/*      */ import java.util.Date;
/*      */ import java.util.HashMap;
/*      */ import java.util.Iterator;
/*      */ import java.util.LinkedList;
/*      */ import java.util.List;
/*      */ import java.util.Vector;
/*      */ import org.hibernate.Query;
/*      */ import org.hibernate.SQLQuery;
/*      */ 
/*      */ 
/*      */ public class PersonnelInsuranceBS
/*      */   extends BSSupport
/*      */ {
/*   56 */   final String enterpriseInsu = "10";
/*   57 */   final String departmentInsu = "11";
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean checkInsureIsNatural(long aac001, String aae140) throws AppException {
/*   71 */     PersonnelInsuranceDTO pi = getPersonnelInsuranceOne(aac001, aae140);
/*   72 */     if (pi.getAac031().equals("1")) {
/*   73 */       return true;
/*      */     }
/*      */     
/*   76 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean checkIsInsured(Long aac001, String aae140) throws AppException {
/*   85 */     HBSession session = HBUtil.getHBSession();
/*   86 */     Query query = session
/*   87 */       .createQuery("select count(*) from Ac02 a where a.aac001=:aac001 and a.aae140 =:aae140 and a.aac008='1'");
/*   88 */     query.setLong("aac001", aac001.longValue());
/*   89 */     query.setString("aae140", aae140);
/*      */     
/*   91 */     if (((Long)query.uniqueResult()).longValue() > 0L) {
/*   92 */       return true;
/*      */     }
/*   94 */     return false;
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
/*      */   public List<KeyAndValueDTO<Long, String>> getPersonnelInsuranceCompany(long aac001) throws AppException {
/*  106 */     HBSession session = HBUtil.getHBSession();
/*  107 */     CommonQueryBS query = new CommonQueryBS();
/*  108 */     query.setConnection(session.connection());
/*  109 */     String sql = "select distinct a.aaz001,a.aab004 from Ae10 a,Ac20 b where a.aaz001 = b.aaz001 and b.aae140  like '2%' and b.aae140 not in('13','14') and b.aac001=" + 
/*  110 */       aac001 + " and b.aac031='1'";
/*  111 */     query.setQuerySQL(sql);
/*  112 */     Vector<?> vector = query.query();
/*  113 */     Iterator<?> iterator = vector.iterator();
/*  114 */     List<KeyAndValueDTO<Long, String>> companylst = new LinkedList<KeyAndValueDTO<Long, String>>();
/*  115 */     if (iterator.hasNext()) {
/*  116 */       while (iterator.hasNext()) {
/*  117 */         KeyAndValueDTO<Long, String> companydto = new KeyAndValueDTO();
/*  118 */         HashMap tmp = (HashMap)iterator.next();
/*  119 */         companydto.setKey(Long.valueOf(tmp.get("aaz001").toString()));
/*  120 */         companydto.setValue(tmp.get("aab004").toString());
/*  121 */         companylst.add(companydto);
/*      */       } 
/*      */     } else {
/*  124 */       throw new AppException("鏃犳甯哥即璐瑰鎵樺崟浣嶇殑淇℃伅锛?);
/*      */     } 
/*  126 */     return companylst;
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
/*      */   public List<KeyAndValueDTO<Long, String>> getPersonnelInsurance(long aac001) throws AppException {
/*  138 */     HBSession session = HBUtil.getHBSession();
/*  139 */     CommonQueryBS query = new CommonQueryBS();
/*  140 */     query.setConnection(session.connection());
/*  141 */     String sql = "select distinct a.aaz001,a.aae044 from Ae10 a,Ac20 b where a.aaz001 = b.aaz001 and b.aac001=" + 
/*  142 */       aac001 + " and (b.aac031='1' or b.aac031 = '4')";
/*  143 */     query.setQuerySQL(sql);
/*  144 */     Vector<?> vector = query.query();
/*  145 */     Iterator<?> iterator = vector.iterator();
/*  146 */     List<KeyAndValueDTO<Long, String>> companylst = new LinkedList<KeyAndValueDTO<Long, String>>();
/*  147 */     if (iterator.hasNext()) {
/*  148 */       while (iterator.hasNext()) {
/*  149 */         KeyAndValueDTO<Long, String> companydto = new KeyAndValueDTO();
/*  150 */         HashMap tmp = (HashMap)iterator.next();
/*  151 */         companydto.setKey(Long.valueOf(tmp.get("aaz001").toString()));
/*  152 */         companydto.setValue(tmp.get("aae044").toString());
/*  153 */         companylst.add(companydto);
/*      */       } 
/*      */     }
/*      */     
/*  157 */     return companylst;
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
/*      */   public List<KeyAndValueDTO<String, String>> getPersonnelInsuranceType(long aac001) throws AppException {
/*  169 */     HBSession session = HBUtil.getHBSession();
/*  170 */     CommonQueryBS query = new CommonQueryBS();
/*  171 */     query.setConnection(session.connection());
/*  172 */     String sql = "select distinct b.aae140,a.aaa103 from Aa10 a,Ac20 b where a.aaa102 = b.aae140 and a.aaa100 ='AAE140' and a.aaa102<>'21' and b.aac001=" + 
/*  173 */       aac001 + " and b.aac031='1'";
/*  174 */     query.setQuerySQL(sql);
/*  175 */     Vector<?> vector = query.query();
/*  176 */     Iterator<?> iterator = vector.iterator();
/*  177 */     List<KeyAndValueDTO<String, String>> insurancetypelst = new ArrayList<KeyAndValueDTO<String, String>>();
/*  178 */     if (iterator.hasNext()) {
/*  179 */       while (iterator.hasNext()) {
/*  180 */         KeyAndValueDTO<String, String> itdto = new KeyAndValueDTO();
/*  181 */         HashMap tmp = (HashMap)iterator.next();
/*  182 */         itdto.setKey(tmp.get("aae140").toString());
/*  183 */         itdto.setValue(tmp.get("aaa103").toString());
/*  184 */         insurancetypelst.add(itdto);
/*      */       } 
/*      */     }
/*      */     
/*  188 */     return insurancetypelst;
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
/*      */   public KeyAndValueDTO<Long, String> getPersonnelInsuranceType(long aac001, long aaz001, String aae140) throws AppException {
/*  202 */     HBSession session = HBUtil.getHBSession();
/*  203 */     CommonQueryBS query = new CommonQueryBS();
/*  204 */     query.setConnection(session.connection());
/*  205 */     aae140 = aae140.replaceAll("'", "'");
/*  206 */     String sql = "select distinct b.aaz157,b.aac031 from Ac20 b where b.aae140 = '" + 
/*  207 */       aae140 + 
/*  208 */       "' and b.aaz001 = " + 
/*  209 */       aaz001 + 
/*  210 */       " and b.aac001=" + 
/*  211 */       aac001 + " and (b.aac031='1' or b.aac031='2')";
/*  212 */     query.setQuerySQL(sql);
/*  213 */     Vector<?> vector = query.query();
/*  214 */     Iterator<?> iterator = vector.iterator();
/*  215 */     KeyAndValueDTO<Long, String> aaz157 = new KeyAndValueDTO();
/*  216 */     if (iterator.hasNext()) {
/*  217 */       while (iterator.hasNext()) {
/*  218 */         HashMap tmp = (HashMap)iterator.next();
/*  219 */         aaz157.setKey(Long.valueOf(tmp.get("aaz157").toString()));
/*  220 */         aaz157.setValue(tmp.get("aac031").toString());
/*      */       } 
/*      */     }
/*  223 */     return aaz157;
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
/*      */   public KeyAndValueDTO<Long, String> getPersonnelInsurance(long aac001, long aaz001, String aae140) throws AppException {
/*  237 */     HBSession session = HBUtil.getHBSession();
/*  238 */     CommonQueryBS query = new CommonQueryBS();
/*  239 */     query.setConnection(session.connection());
/*  240 */     aae140 = aae140.replaceAll("'", "'");
/*  241 */     String sql = "select distinct b.aaz157,b.aac031 from Ac20 b where b.aae140 = '" + 
/*  242 */       aae140 + 
/*  243 */       "' and b.aaz001 = " + 
/*  244 */       aaz001 + 
/*  245 */       " and b.aac001=" + 
/*  246 */       aac001 + " and (b.aac031='1' or b.aac031='4')";
/*  247 */     query.setQuerySQL(sql);
/*  248 */     Vector<?> vector = query.query();
/*  249 */     Iterator<?> iterator = vector.iterator();
/*  250 */     KeyAndValueDTO<Long, String> aaz157 = new KeyAndValueDTO();
/*  251 */     if (iterator.hasNext()) {
/*  252 */       while (iterator.hasNext()) {
/*  253 */         HashMap tmp = (HashMap)iterator.next();
/*  254 */         aaz157.setKey(Long.valueOf(tmp.get("aaz157").toString()));
/*  255 */         aaz157.setValue(tmp.get("aac031").toString());
/*      */       } 
/*      */     }
/*  258 */     return aaz157;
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
/*      */   public PersonnelInsuranceDTO getPersonnelInsuranceOneRecently(long aac001, String aae140) throws AppException {
/*  271 */     HBSession session = HBUtil.getHBSession();
/*  272 */     PersonnelInsuranceDTO pi = new PersonnelInsuranceDTO();
/*      */ 
/*      */     
/*  275 */     Query query = session
/*  276 */       .createQuery("from Ac02 a where a.aac001=:aac001 and a.aae140 =:aae140 and a.aaz159=(select max(b.aaz159) from Ac02 b where b.aac001=:aac001 and b.aae140=:aae140)");
/*  277 */     query.setLong("aac001", aac001);
/*  278 */     query.setString("aae140", aae140);
/*  279 */     List<Ac02> list = query.list();
/*  280 */     if (list.size() <= 0) {
/*  281 */       throw new AppException("璇ヤ汉鍛樻病鏈夋甯稿弬淇? + 
/*  282 */           CodeManager.getValueByCode("AAE140", aae140) + "闄╃!");
/*      */     }
/*  284 */     Ac02 ac02 = list.get(0);
/*  285 */     BeanUtil.propertyCopy(ac02, pi);
/*  286 */     query = session
/*  287 */       .createQuery("from Ac20 a where a.aaz157 = (select max(b.aaz157) from Ac20 b where b.aaz159 = :aaz159)");
/*  288 */     query.setLong("aaz159", pi.getAaz159().longValue());
/*  289 */     List<Ac20> listac20 = query.list();
/*  290 */     if (listac20.size() <= 0) {
/*  291 */       throw new AppException("璇ヤ汉鍛樻病鏈夊鎵樺叧绯?");
/*      */     }
/*  293 */     Ac20 ac20 = new Ac20();
/*  294 */     ac20 = listac20.get(0);
/*  295 */     BeanUtil.propertyCopy(ac20, pi);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  311 */     return pi;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public PersonnelInsuranceDTO getPersonnelInsuranceOne(long aac001, String aae140) throws AppException {
/*  322 */     HBSession session = HBUtil.getHBSession();
/*  323 */     PersonnelInsuranceDTO pi = new PersonnelInsuranceDTO();
/*      */ 
/*      */     
/*  326 */     Query query = session
/*  327 */       .createQuery("from Ac02 a where a.aac001=:aac001 and a.aae140 =:aae140 and a.aac008='1'");
/*  328 */     query.setLong("aac001", aac001);
/*  329 */     query.setString("aae140", aae140);
/*  330 */     List<Ac02> list = query.list();
/*  331 */     if (list.size() <= 0) {
/*  332 */       throw new AppException("璇ヤ汉鍛樻病鏈夋甯稿弬淇? + 
/*  333 */           CodeManager.getValueByCode("AAE140", aae140) + "闄╃!");
/*      */     }
/*  335 */     Ac02 ac02 = list.get(0);
/*  336 */     BeanUtil.propertyCopy(ac02, pi);
/*  337 */     query = session
/*  338 */       .createQuery("from Ac20 a where a.aaz157 = (select max(b.aaz157) from Ac20 b where b.aaz159 = :aaz159 and aac031<>'3')");
/*  339 */     query.setLong("aaz159", pi.getAaz159().longValue());
/*  340 */     List<Ac20> listac20 = query.list();
/*  341 */     if (listac20.size() > 0) {
/*      */       
/*  343 */       Ac20 ac20 = new Ac20();
/*  344 */       ac20 = listac20.get(0);
/*  345 */       BeanUtil.propertyCopy(ac20, pi);
/*  346 */       pi.setFlag("0");
/*      */     } else {
/*  348 */       query = session
/*  349 */         .createQuery("from Ac25 a where   a.aaz159 = :aaz159  and aac031<>'3' ");
/*  350 */       query.setLong("aaz159", pi.getAaz159().longValue());
/*  351 */       List<Ac25> listac25 = query.list();
/*  352 */       if (listac25.size() > 0) {
/*      */         
/*  354 */         Ac25 ac25 = new Ac25();
/*  355 */         ac25 = listac25.get(0);
/*  356 */         BeanUtil.propertyCopy(ac25, pi);
/*  357 */         pi.setFlag("1");
/*      */       } else {
/*  359 */         throw new AppException("璇ヤ汉鍛樻病鏈夊鎵樺叧绯?");
/*      */       } 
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
/*  381 */     return pi;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public PersonnelInsuranceDTO getPersonnelInsuranceOne2(long aac001, String aae140) throws AppException {
/*  392 */     HBSession session = HBUtil.getHBSession();
/*  393 */     PersonnelInsuranceDTO pi = new PersonnelInsuranceDTO();
/*      */ 
/*      */     
/*  396 */     Query query = session
/*  397 */       .createQuery("from Ac02 a where a.aac001=:aac001 and a.aae140 =:aae140 ");
/*  398 */     query.setLong("aac001", aac001);
/*  399 */     query.setString("aae140", aae140);
/*  400 */     List<Ac02> list = query.list();
/*  401 */     if (list.size() <= 0) {
/*  402 */       throw new AppException("璇ヤ汉鍛樻病鏈夋甯稿弬淇? + 
/*  403 */           CodeManager.getValueByCode("AAE140", aae140) + "闄╃!");
/*      */     }
/*  405 */     Ac02 ac02 = list.get(0);
/*  406 */     BeanUtil.propertyCopy(ac02, pi);
/*  407 */     query = session
/*  408 */       .createQuery("from Ac20 a where a.aaz157 = (select max(b.aaz157) from Ac20 b where b.aaz159 = :aaz159 )");
/*  409 */     query.setLong("aaz159", pi.getAaz159().longValue());
/*  410 */     List<Ac20> listac20 = query.list();
/*  411 */     if (listac20.size() > 0) {
/*      */       
/*  413 */       Ac20 ac20 = new Ac20();
/*  414 */       ac20 = listac20.get(0);
/*  415 */       BeanUtil.propertyCopy(ac20, pi);
/*  416 */       pi.setFlag("0");
/*      */     } else {
/*  418 */       query = session
/*  419 */         .createQuery("from Ac25 a where   a.aaz159 = :aaz159   ");
/*  420 */       query.setLong("aaz159", pi.getAaz159().longValue());
/*  421 */       List<Ac25> listac25 = query.list();
/*  422 */       if (listac25.size() > 0) {
/*      */         
/*  424 */         Ac25 ac25 = new Ac25();
/*  425 */         ac25 = listac25.get(0);
/*  426 */         BeanUtil.propertyCopy(ac25, pi);
/*  427 */         pi.setFlag("1");
/*      */       } else {
/*  429 */         throw new AppException("璇ヤ汉鍛樻病鏈夊鎵樺叧绯?");
/*      */       } 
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
/*  451 */     return pi;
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
/*      */   public PersonnelInsuranceDTO getPersonnelInsuranceByRecent(Long aac001, Long aaz001, String aae140) throws AppException {
/*  466 */     HBSession session = HBUtil.getHBSession();
/*  467 */     Query query = session
/*  468 */       .createQuery("from Ac02 a where a.aac001=:aac001 and a.aae140 =:aae140 and a.aac008='1'");
/*  469 */     query.setLong("aac001", aac001.longValue());
/*  470 */     query.setString("aae140", aae140);
/*  471 */     List<Ac02> list = query.list();
/*  472 */     if (list.size() <= 0) {
/*  473 */       throw new AppException("璇ヤ汉鍛樻病鏈夋甯稿弬淇? + 
/*  474 */           CodeManager.getValueByCode("AAE140", aae140) + "闄╃!");
/*      */     }
/*  476 */     PersonnelInsuranceDTO pi = new PersonnelInsuranceDTO();
/*  477 */     Ac02 ac02 = list.get(0);
/*  478 */     BeanUtil.propertyCopy(ac02, pi);
/*  479 */     query = session
/*  480 */       .createQuery("from Ac20 a where a.aae030 = (select max(b.aae030) from Ac20 b where b.aaz159 = :aaz159) and a.aaz001=:aaz001");
/*  481 */     query.setLong("aaz159", pi.getAaz159().longValue());
/*  482 */     query.setLong("aaz001", aaz001.longValue());
/*  483 */     List<Ac20> listac20 = query.list();
/*  484 */     if (listac20.size() <= 0) {
/*  485 */       throw new AppException("璇ヤ汉鍛樻病鏈夊鎵樺叧绯?");
/*      */     }
/*  487 */     Ac20 ac20 = new Ac20();
/*  488 */     ac20 = listac20.get(0);
/*  489 */     BeanUtil.propertyCopy(ac20, pi);
/*  490 */     return pi;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String get_EndowmentInsurance(Long aac001) throws AppException {
/*  500 */     if (checkIsInsured(aac001, "10")) {
/*  501 */       return "10";
/*      */     }
/*      */     
/*  504 */     if (checkIsInsured(aac001, "11")) {
/*  505 */       return "11";
/*      */     }
/*  507 */     return null;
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
/*      */   public int countPersonnelInsuranceInfo(Long aac001, String queryFlag) throws AppException {
/*  519 */     HBSession sess = HBUtil.getHBSession();
/*  520 */     int flag = 0;
/*  521 */     if (queryFlag.equalsIgnoreCase("check")) {
/*  522 */       Iterator<?> iterator = sess
/*  523 */         .createQuery(
/*  524 */           "select a.aac001 from Ac20 a,Ac02 b where a.aac001=b.aac001 and a.aaz159=b.aaz159 and a.aac031='3' and b.aac008='4' and a.aac001=" + 
/*  525 */           aac001).iterate();
/*  526 */       if (iterator.hasNext()) {
/*  527 */         return 0;
/*      */       }
/*  529 */       Iterator<?> iterator2 = sess
/*  530 */         .createQuery(
/*  531 */           "select a.aac001 from Ac20 a,Ac02 b where a.aac001=b.aac001 and a.aaz159=b.aaz159 and a.aac031='3' and b.aac008='1' and a.aac001=" + 
/*  532 */           aac001).iterate();
/*  533 */       if (iterator2.hasNext()) {
/*  534 */         return 1;
/*      */       }
/*      */     } 
/*  537 */     if (queryFlag.equalsIgnoreCase("count")) {
/*  538 */       Iterator<?> iterator3 = sess
/*  539 */         .createQuery(
/*  540 */           "select a.aae140 from Ac20 a,Ac02 b where a.aac001=b.aac001 and a.aaz159=b.aaz159 and a.aac031='1' and b.aac008='1' and a.aac001=" + 
/*  541 */           aac001).iterate();
/*  542 */       while (iterator3.hasNext()) {
/*  543 */         iterator3.next();
/*  544 */         flag++;
/*      */       } 
/*      */     } 
/*  547 */     return flag;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Boolean checkPersonStateIsRetireOrNot(Long aac001) throws AppException {
/*  558 */     HBSession sess = HBUtil.getHBSession();
/*  559 */     Query query = sess
/*  560 */       .createQuery("from Ac02 a where a.aac001=" + aac001 + "  and a.aac008='1' and a.eac070='0'");
/*  561 */     List<Ac02> ac02Lst = query.list();
/*  562 */     if (ac02Lst.size() > 0) {
/*  563 */       return Boolean.valueOf(true);
/*      */     }
/*  565 */     throw new AppException("璇ヤ汉鍛樹笉鏄湪鑱屽弬淇濅汉鍛橈紝鏃犳硶鍋氬湪鑱岃浆閫€浼戜笟鍔?);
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
/*      */   public List<ArchiveregDTO> getPersonnelInsuranceInfo(Long aac001) throws AppException {
/*  579 */     HBSession sess = HBUtil.getHBSession();
/*      */     
/*  581 */     List<ArchiveregDTO> insureLst = new ArrayList<ArchiveregDTO>();
/*  582 */     Query query_ac20 = sess
/*  583 */       .createQuery("from Ac20 a where a.aac001=:aac001 and a.aac031 in ('1','4') and a.aae140 not in ('12','13','14')");
/*  584 */     query_ac20.setLong("aac001", aac001.longValue());
/*      */     
/*  586 */     List<Ac20> ac20Lst = query_ac20.list();
/*  587 */     Long aaz001 = null;
/*  588 */     if (ac20Lst.size() > 0) {
/*  589 */       aaz001 = ((Ac20)ac20Lst.get(0)).getAaz001();
/*      */     } else {
/*      */       
/*  592 */       List<ArchiveregDTO.ArchiveInsurePara> pLst1 = getPersonnelInsuranceInfo(aac001, "1", null, null);
/*  593 */       pLst1.size();
/*      */ 
/*      */       
/*  596 */       List<ArchiveregDTO.ArchiveInsurePara> pLst = getPersonnelInsuranceInfo(aac001, "1", "3", null);
/*  597 */       int size = pLst.size();
/*  598 */       if (size < 0) {
/*  599 */         throw new AppException("鑱屽伐涓嶆槸涓柇鐘舵€?涓嶈兘鍔炵悊浜哄憳缁堟涓氬姟!");
/*      */       }
/*  601 */       if (size > 0) {
/*  602 */         aaz001 = ((ArchiveregDTO.ArchiveInsurePara)pLst.get(0)).getAaz001();
/*  603 */         PersonnelInsuranceDTO personnelInsureDto = getPersonnelInsuranceOne(aac001.longValue(), ((ArchiveregDTO.ArchiveInsurePara)pLst.get(0)).getAae140());
/*  604 */         for (int j = 0; j < pLst.size(); j++) {
/*  605 */           OrgInfoPublicBS bs = new OrgInfoPublicBS();
/*  606 */           ArchiveregDTO dto = new ArchiveregDTO();
/*  607 */           ArchiveregDTO.ArchiveInsurePara p = pLst.get(j);
/*  608 */           dto.setAae140(p.getAae140());
/*  609 */           dto.setAae030(p.getAae030().toString());
/*  610 */           if (p.getAic020() != null) {
/*  611 */             dto.setAae180(p.getAic020().toString());
/*      */           }
/*  613 */           dto.setAaz289(p.getAaz289().toString());
/*  614 */           SaveOrgInsDTO orgPubDto = bs.getInfoByAaz001(aaz001);
/*  615 */           dto.setAab004(orgPubDto.getAab004());
/*  616 */           dto.setAab001(orgPubDto.getAab001());
/*  617 */           dto.setAaz157(p.getAaz157().toString());
/*  618 */           dto.setAab033(p.getAab033());
/*  619 */           dto.setAaz159(p.getAaz159().toString());
/*  620 */           if (personnelInsureDto.getAae200() != null && !personnelInsureDto.getAae200().equals("")) {
/*  621 */             dto.setAae200(personnelInsureDto.getAae200().toString());
/*      */           }
/*  623 */           Long aaz001_new = p.getAaz001();
/*  624 */           dto.setAaz001(p.getAaz001().toString());
/*  625 */           if (!aaz001_new.toString().equalsIgnoreCase(aaz001.toString())) {
/*  626 */             aaz001 = aaz001_new;
/*  627 */             dto.setAab004(bs.getInfoByAaz001(aaz001_new).getAab004());
/*  628 */             dto.setAab001(bs.getInfoByAaz001(aaz001_new).getAab001());
/*      */           } 
/*  630 */           insureLst.add(dto);
/*      */         } 
/*  632 */         return insureLst;
/*      */       } 
/*  634 */       if (getPersonnelInsuranceInfo(aac001, "4", "3", null).size() > 0) {
/*  635 */         throw new AppException("鑱屽伐宸茬粡鍙備繚缁堟,涓嶈兘鍔炵悊浜哄憳鍑忓皯涓氬姟!");
/*      */       }
/*  637 */       throw new AppException("鑱屽伐涓嶆槸鍦ㄨ亴缂磋垂鐘舵€?涓嶈兘鍔炵悊浜哄憳鍑忓皯涓氬姟!");
/*      */     } 
/*  639 */     for (int i = 0; i < ac20Lst.size(); i++) {
/*  640 */       OrgInfoPublicBS bs = new OrgInfoPublicBS();
/*  641 */       ArchiveregDTO dto = new ArchiveregDTO();
/*  642 */       Ac20 ac20 = ac20Lst.get(i);
/*  643 */       dto.setAaz159(ac20.getAaz159().toString());
/*  644 */       dto.setAae140(ac20.getAae140());
/*  645 */       dto.setAae030(ac20.getAae030().toString());
/*  646 */       if (ac20.getAic020() != null) {
/*  647 */         dto.setAae180(ac20.getAic020().toString());
/*      */       }
/*  649 */       dto.setAaz289(ac20.getAaz289().toString());
/*  650 */       SaveOrgInsDTO orgPubDto = bs.getInfoByAaz001(aaz001);
/*  651 */       dto.setAab004(orgPubDto.getAab004());
/*  652 */       dto.setAab001(orgPubDto.getAab001());
/*  653 */       dto.setAaz157(ac20.getAaz157().toString());
/*  654 */       dto.setAab033(ac20.getAab033());
/*  655 */       Long aaz001_new = ac20.getAaz001();
/*  656 */       dto.setAaz001(ac20.getAaz001().toString());
/*  657 */       if (!aaz001_new.toString().equalsIgnoreCase(aaz001.toString()) && aaz001_new.longValue() != 0L) {
/*  658 */         aaz001 = aaz001_new;
/*  659 */         dto.setAab004(bs.getInfoByAaz001(aaz001_new).getAab004());
/*  660 */         dto.setAab001(bs.getInfoByAaz001(aaz001_new).getAab001());
/*      */       } 
/*  662 */       insureLst.add(dto);
/*      */     } 
/*  664 */     return insureLst;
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
/*      */   public List<ArchiveregDTO> getPayInsuranceInfoByAaz001(Long aac001, Long aaz001) throws AppException {
/*  678 */     HBSession sess = HBUtil.getHBSession();
/*      */     
/*  680 */     List<ArchiveregDTO> insureLst = new ArrayList<ArchiveregDTO>();
/*  681 */     Query query_ac20 = sess
/*  682 */       .createQuery("from Ac20 a where a.aac001=:aac001 and a.aaz001=:aaz001 and a.aac031=:aac031 order by a.aae140 asc");
/*  683 */     query_ac20.setLong("aac001", aac001.longValue());
/*  684 */     query_ac20.setLong("aaz001", aaz001.longValue());
/*  685 */     query_ac20.setString("aac031", "1");
/*  686 */     List<Ac20> ac20Lst = query_ac20.list();
/*  687 */     for (int i = 0; i < ac20Lst.size(); i++) {
/*  688 */       OrgInfoPublicBS bs = new OrgInfoPublicBS();
/*  689 */       ArchiveregDTO dto = new ArchiveregDTO();
/*  690 */       Ac20 ac20 = ac20Lst.get(i);
/*  691 */       dto.setAae140(ac20.getAae140());
/*  692 */       dto.setAae030(ac20.getAae030().toString());
/*  693 */       if (ac20.getAic020() != null) {
/*  694 */         dto.setAae180(ac20.getAic020().toString());
/*      */       }
/*  696 */       dto.setAaz157(ac20.getAaz157().toString());
/*  697 */       dto.setAaz159(ac20.getAaz159().toString());
/*  698 */       dto.setAaz289(ac20.getAaz289().toString());
/*  699 */       dto.setAab033(ac20.getAab033());
/*  700 */       SaveOrgInsDTO orgPubDto = bs.getInfoByAaz001(aaz001);
/*  701 */       dto.setAab004(orgPubDto.getAab004());
/*  702 */       dto.setAab001(orgPubDto.getAab001());
/*  703 */       dto.setAaz001(aaz001.toString());
/*  704 */       insureLst.add(dto);
/*      */     } 
/*  706 */     return insureLst;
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
/*      */   public List<Ac20DataDTO> getPersonnelInsuranceInfoByAaz001(Long aac001, Long aaz001) throws AppException {
/*  720 */     HBSession sess = HBUtil.getHBSession();
/*  721 */     Query query_ac20 = sess
/*  722 */       .createQuery("from Ac20 a where a.aac001=:aac001 and a.aaz001=:aaz001  and a.aac031='1'  order by a.aae140 asc");
/*  723 */     query_ac20.setLong("aac001", aac001.longValue());
/*  724 */     query_ac20.setLong("aaz001", aaz001.longValue());
/*  725 */     List<Ac20> ac20Lst = query_ac20.list();
/*  726 */     List<Ac20DataDTO> list = new ArrayList<Ac20DataDTO>();
/*  727 */     if (ac20Lst == null || ac20Lst.isEmpty()) {
/*  728 */       throw new AppException("璇ヤ汉鍦ㄦ鍗曚綅涓嬫棤姝ｅ父缂磋垂鐨勯櫓绉嶏紒");
/*      */     }
/*  730 */     for (int i = 0; i < ac20Lst.size(); i++) {
/*  731 */       if (!((Ac20)ac20Lst.get(i)).getAae140().substring(0, 1).equals("2")) {
/*  732 */         Ac20DataDTO dto = new Ac20DataDTO();
/*  733 */         CopyIgnoreProperty.copy(ac20Lst.get(i), dto);
/*  734 */         UnitsPublicBS bs = new UnitsPublicBS();
/*  735 */         SysCal syscal = new SysCal();
/*  736 */         Long aae035 = syscal.getOpym();
/*  737 */         CollectRuleDTO ruledto = bs.getAic020ByPayBaseControl(dto.getAaz289(), aae035);
/*  738 */         System.out.println(ruledto.getAae180_lower());
/*  739 */         dto.setAae180_lower(ruledto.getAae180_lower());
/*  740 */         dto.setAae180_upper(ruledto.getAae180_upper());
/*  741 */         list.add(dto);
/*  742 */       } else if (((Ac20)ac20Lst.get(i)).getAae140().equalsIgnoreCase("20") && !((Ac20)ac20Lst.get(i)).getAaz289().equals("2008")) {
/*  743 */         Ac20DataDTO dto = new Ac20DataDTO();
/*  744 */         CopyIgnoreProperty.copy(ac20Lst.get(i), dto);
/*  745 */         UnitsPublicBS bs = new UnitsPublicBS();
/*  746 */         SysCal syscal = new SysCal();
/*  747 */         Long aae035 = syscal.getOpym();
/*  748 */         CollectRuleDTO ruledto = bs.getAic020ByPayBaseControldw(dto.getAaz289(), aae035);
/*  749 */         System.out.println(ruledto.getAae180_lower());
/*  750 */         dto.setAae180_lower(ruledto.getAae180_lower());
/*  751 */         dto.setAae180_upper(ruledto.getAae180_upper());
/*  752 */         list.add(dto);
/*      */       } 
/*      */     } 
/*      */     
/*  756 */     return list;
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
/*      */   public List<Ac20DataDTO> getPersonnelInsuranceInfoByAaz001yb(Long aac001, Long aaz001) throws AppException {
/*  770 */     HBSession sess = HBUtil.getHBSession();
/*  771 */     Query query_ac20 = sess
/*  772 */       .createQuery("from Ac20 a where a.aac001=:aac001 and a.aaz001=:aaz001  and a.aac031='1' and (aae140 like '2%' or aae140 ='40') order by a.aae140 asc");
/*  773 */     query_ac20.setLong("aac001", aac001.longValue());
/*  774 */     query_ac20.setLong("aaz001", aaz001.longValue());
/*  775 */     List<Ac20> ac20Lst = query_ac20.list();
/*  776 */     List<Ac20DataDTO> list = new ArrayList<Ac20DataDTO>();
/*  777 */     if (ac20Lst == null || ac20Lst.isEmpty()) {
/*  778 */       throw new AppException("璇ヤ汉鍦ㄦ鍗曚綅涓嬫棤姝ｅ父缂磋垂鐨勯櫓绉嶏紒");
/*      */     }
/*  780 */     for (int i = 0; i < ac20Lst.size(); i++) {
/*  781 */       if (!((Ac20)ac20Lst.get(i)).getAae140().substring(0, 1).equals("2")) {
/*  782 */         Ac20DataDTO dto = new Ac20DataDTO();
/*  783 */         CopyIgnoreProperty.copy(ac20Lst.get(i), dto);
/*  784 */         UnitsPublicBS bs = new UnitsPublicBS();
/*  785 */         SysCal syscal = new SysCal();
/*  786 */         Long aae035 = syscal.getOpym();
/*  787 */         CollectRuleDTO ruledto = bs.getAic020ByPayBaseControl(dto.getAaz289(), aae035);
/*  788 */         System.out.println(ruledto.getAae180_lower());
/*  789 */         dto.setAae180_lower(ruledto.getAae180_lower());
/*  790 */         dto.setAae180_upper(ruledto.getAae180_upper());
/*  791 */         list.add(dto);
/*  792 */       } else if (((Ac20)ac20Lst.get(i)).getAae140().equalsIgnoreCase("20") && !((Ac20)ac20Lst.get(i)).getAaz289().equals("2008")) {
/*  793 */         Ac20DataDTO dto = new Ac20DataDTO();
/*  794 */         CopyIgnoreProperty.copy(ac20Lst.get(i), dto);
/*  795 */         UnitsPublicBS bs = new UnitsPublicBS();
/*  796 */         SysCal syscal = new SysCal();
/*  797 */         Long aae035 = syscal.getOpym();
/*  798 */         CollectRuleDTO ruledto = bs.getAic020ByPayBaseControldw(dto.getAaz289(), aae035);
/*  799 */         System.out.println(ruledto.getAae180_lower());
/*  800 */         dto.setAae180_lower(ruledto.getAae180_lower());
/*  801 */         dto.setAae180_upper(ruledto.getAae180_upper());
/*  802 */         list.add(dto);
/*      */       } 
/*      */     } 
/*      */     
/*  806 */     return list;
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
/*      */   public List<ArchiveregDTO> getPersonnelInsuranceInfoExceptRetireByAaz001(Long aac001, Long aaz001) throws AppException {
/*  820 */     HBSession sess = HBUtil.getHBSession();
/*      */     
/*  822 */     List<ArchiveregDTO> insureLst = new ArrayList<ArchiveregDTO>();
/*  823 */     Query query_ac20 = sess
/*  824 */       .createQuery("from Ac20 a where a.aac001=:aac001 and a.aaz001=:aaz001 and a.aae140 not in ('12','13','14') and a.aac031 in ('1','4') order by a.aae140 asc");
/*  825 */     query_ac20.setLong("aac001", aac001.longValue());
/*  826 */     query_ac20.setLong("aaz001", aaz001.longValue());
/*      */     
/*  828 */     List<Ac20> ac20Lst = query_ac20.list();
/*  829 */     for (int i = 0; i < ac20Lst.size(); i++) {
/*  830 */       OrgInfoPublicBS bs = new OrgInfoPublicBS();
/*  831 */       ArchiveregDTO dto = new ArchiveregDTO();
/*  832 */       Ac20 ac20 = ac20Lst.get(i);
/*  833 */       dto.setAae140(ac20.getAae140());
/*  834 */       dto.setAae030(ac20.getAae030().toString());
/*  835 */       if (ac20.getAic020() != null) {
/*  836 */         dto.setAae180(ac20.getAic020().toString());
/*      */       }
/*  838 */       dto.setAaz157(ac20.getAaz157().toString());
/*  839 */       dto.setAaz159(ac20.getAaz159().toString());
/*  840 */       dto.setAaz289(ac20.getAaz289().toString());
/*  841 */       dto.setAab033(ac20.getAab033());
/*  842 */       SaveOrgInsDTO orgPubDto = bs.getInfoByAaz001(aaz001);
/*  843 */       dto.setAab004(orgPubDto.getAab004());
/*  844 */       dto.setAab001(orgPubDto.getAab001());
/*  845 */       dto.setAaz001(aaz001.toString());
/*  846 */       Query query_ac02 = sess.createQuery("from Ac02 a where a.aaz159=:aaz159 and a.aac008='1' and a.eac070 in ('1','2')");
/*  847 */       query_ac02.setLong("aaz159", ac20.getAaz159().longValue());
/*  848 */       List<Ac02> ac02Lst = query_ac02.list();
/*  849 */       if (ac02Lst.size() <= 0)
/*      */       {
/*      */         
/*  852 */         insureLst.add(dto); } 
/*      */     } 
/*  854 */     return insureLst;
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
/*      */   public List<ArchiveregDTO> getAllPersonnelInsuranceInfoByAaz001(Long aac001, Long aaz001) throws AppException {
/*  881 */     HBSession sess = HBUtil.getHBSession();
/*  882 */     List<ArchiveregDTO> insureLst_compare = new ArrayList<ArchiveregDTO>();
/*  883 */     List<ArchiveregDTO> insureLst = new ArrayList<ArchiveregDTO>();
/*  884 */     AccoutPublicBS accoutBs = new AccoutPublicBS();
/*      */     
/*  886 */     Query query_ab02 = sess
/*  887 */       .createQuery("from Ab02 a where  a.aaz001=:aaz001 and a.aab051=:aab051 order by a.aae140 asc");
/*  888 */     query_ab02.setLong("aaz001", aaz001.longValue());
/*  889 */     query_ab02.setString("aab051", "1");
/*  890 */     List<Ab02> ab02Lst = query_ab02.list();
/*      */     
/*  892 */     Query query_ac20 = sess
/*  893 */       .createQuery("from Ac20 a where a.aac001=:aac001 and a.aaz001=:aaz001 and a.aac031 in ('1','4') order by a.aae140 asc");
/*  894 */     query_ac20.setLong("aac001", aac001.longValue());
/*  895 */     query_ac20.setLong("aaz001", aaz001.longValue());
/*      */     
/*  897 */     List<Ac20> ac20Lst = query_ac20.list();
/*      */ 
/*      */     
/*  900 */     for (int i = 0; i < ab02Lst.size(); i++) {
/*  901 */       boolean check = false;
/*  902 */       Ab02 ab02 = ab02Lst.get(i);
/*  903 */       OrgInfoPublicBS bs = new OrgInfoPublicBS();
/*  904 */       ArchiveregDTO dto = new ArchiveregDTO();
/*  905 */       dto.setAaz289(ab02.getAaz289().toString());
/*  906 */       Query query_ac02 = sess.createQuery("from Ac02 a where a.aac001=:aac001 and a.aae140=:aae140 and a.aac008='1' and a.aaz159=(select b.aaz159 from Ac20 b where b.aac001=:aac001 and b.aae140=:aae140 and b.aac031='1' and b.aaz001=:aaz001)");
/*      */       
/*  908 */       query_ac02.setLong("aac001", aac001.longValue());
/*  909 */       query_ac02.setString("aae140", ab02.getAae140());
/*  910 */       query_ac02.setLong("aaz001", aaz001.longValue());
/*  911 */       Ac02 ac02 = (Ac02)query_ac02.uniqueResult();
/*  912 */       if (ac02 != null && ac02.getAic001() != null && !ac02.getAic001().equals("")) {
/*  913 */         dto.setAae200(ac02.getAic001().toString());
/*      */       }
/*  915 */       for (int k = 0; k < ac20Lst.size(); k++) {
/*  916 */         Ac20 ac20 = ac20Lst.get(k);
/*  917 */         if (ab02.getAae140().equalsIgnoreCase(ac20.getAae140())) {
/*  918 */           check = true;
/*  919 */           dto.setAae030(ac20.getAae030().toString());
/*  920 */           if (ac20.getAic020() != null) {
/*  921 */             dto.setAae180(ac20.getAic020().toString());
/*      */           }
/*  923 */           if (ac20.getAac013() != null) {
/*  924 */             dto.setAac013(ac20.getAac013());
/*      */           }
/*  926 */           if (ac20.getEac066() != null) {
/*  927 */             dto.setEac066(ac20.getEac066());
/*      */           }
/*  929 */           Long aae200 = accoutBs.getLikePayForMonths(ac20.getAaz159());
/*  930 */           if (aae200 != null && !aae200.equals("")) {
/*  931 */             dto.setAae200(aae200.toString());
/*      */           }
/*  933 */           dto.setAab033(ac20.getAab033());
/*  934 */           dto.setAaz157(ac20.getAaz157().toString());
/*  935 */           dto.setAaz289(ac20.getAaz289().toString());
/*      */           
/*      */           break;
/*      */         } 
/*      */       } 
/*  940 */       dto.setAae140(ab02.getAae140());
/*  941 */       SaveOrgInsDTO orgPubDto = bs.getInfoByAaz001(aaz001);
/*  942 */       dto.setAab004(orgPubDto.getAab004());
/*  943 */       dto.setAab001(orgPubDto.getAab001());
/*  944 */       dto.setCheck(check);
/*  945 */       insureLst.add(dto);
/*  946 */       if (check) {
/*  947 */         insureLst_compare.add(dto);
/*      */       }
/*      */     } 
/*      */ 
/*      */     
/*  952 */     List<ArchiveregDTO> exceptAaz001Lst = 
/*  953 */       getPersonnelInsuranceInfoExceptAaz001(aac001, aaz001);
/*  954 */     for (int j = 0; j < insureLst.size(); j++) {
/*  955 */       ArchiveregDTO regDto = insureLst.get(j);
/*  956 */       if (exceptAaz001Lst.size() == 0 && 
/*  957 */         !regDto.isCheck()) {
/*  958 */         insureLst_compare.add(regDto);
/*      */       }
/*      */       
/*  961 */       for (int k = 0; k < exceptAaz001Lst.size(); k++) {
/*      */         
/*  963 */         ArchiveregDTO exceptDto = exceptAaz001Lst
/*  964 */           .get(k);
/*  965 */         if (!regDto.isCheck()) {
/*  966 */           if (regDto.getAae140().equalsIgnoreCase(
/*  967 */               exceptDto.getAae140()))
/*  968 */             if (!regDto.getAae140().equalsIgnoreCase("30"))
/*      */               break;  
/*  970 */           if (regDto.getAae140().equalsIgnoreCase(
/*  971 */               exceptDto.getAae140()))
/*  972 */             if (regDto.getAae140().equalsIgnoreCase("30")) {
/*  973 */               insureLst_compare.add(regDto); break;
/*      */             }  
/*  975 */           if (regDto.getAae140().equalsIgnoreCase("11") && 
/*  976 */             exceptDto.getAae140().equalsIgnoreCase("10"))
/*      */             break; 
/*  978 */           if (exceptDto.getAae140().equalsIgnoreCase("20") && (
/*  979 */             regDto.getAae140().equalsIgnoreCase("22") || 
/*  980 */             regDto.getAae140().equalsIgnoreCase("23")))
/*      */             break; 
/*  982 */           if (regDto.getAae140().equalsIgnoreCase("20") && (
/*  983 */             exceptDto.getAae140().equalsIgnoreCase("22") || 
/*  984 */             exceptDto.getAae140().equalsIgnoreCase("23")))
/*      */             break; 
/*  986 */           if (regDto.getAae140().equalsIgnoreCase("22") && 
/*  987 */             exceptDto.getAae140().equalsIgnoreCase("23"))
/*      */             break; 
/*  989 */           if (regDto.getAae140().equalsIgnoreCase("23") && 
/*  990 */             exceptDto.getAae140().equalsIgnoreCase("22"))
/*      */             break; 
/*  992 */           if (k == exceptAaz001Lst.size() - 1) {
/*  993 */             insureLst_compare.add(regDto);
/*      */ 
/*      */             
/*      */             break;
/*      */           } 
/*      */         } 
/*      */       } 
/*      */     } 
/*      */     
/* 1002 */     return insureLst_compare;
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
/*      */   public List<ArchiveregDTO> getPersonnelInsuranceInfoExceptAaz001(Long aac001, Long aaz001) throws AppException {
/* 1016 */     HBSession sess = HBUtil.getHBSession();
/* 1017 */     AccoutPublicBS accoutBs = new AccoutPublicBS();
/* 1018 */     List<ArchiveregDTO> insureLst = new ArrayList<ArchiveregDTO>();
/* 1019 */     Query query_ac20 = sess
/* 1020 */       .createQuery("from Ac20 a where a.aac001=:aac001 and a.aaz001<>:aaz001 and a.aac031=:aac031 order by a.aae140 asc");
/* 1021 */     query_ac20.setLong("aac001", aac001.longValue());
/* 1022 */     query_ac20.setLong("aaz001", aaz001.longValue());
/* 1023 */     query_ac20.setString("aac031", "1");
/* 1024 */     List<Ac20> ac20Lst = query_ac20.list();
/* 1025 */     for (int i = 0; i < ac20Lst.size(); i++) {
/* 1026 */       OrgInfoPublicBS bs = new OrgInfoPublicBS();
/* 1027 */       ArchiveregDTO dto = new ArchiveregDTO();
/* 1028 */       Ac20 ac20 = ac20Lst.get(i);
/* 1029 */       Long aae200 = accoutBs.getLikePayForMonths(ac20.getAaz159());
/* 1030 */       Long aaz001_other = ac20.getAaz001();
/* 1031 */       dto.setAae140(ac20.getAae140());
/* 1032 */       dto.setAae030(ac20.getAae030().toString());
/* 1033 */       dto.setAab033(ac20.getAab033());
/* 1034 */       if (ac20.getAic020() != null) {
/* 1035 */         dto.setAae180(ac20.getAic020().toString());
/*      */       }
/* 1037 */       dto.setAaz289(ac20.getAaz289().toString());
/* 1038 */       SaveOrgInsDTO orgPubDto = bs.getInfoByAaz001(aaz001_other);
/* 1039 */       dto.setAab004(orgPubDto.getAab004());
/* 1040 */       dto.setAab001(orgPubDto.getAab001());
/* 1041 */       dto.setAae140(ac20.getAae140());
/* 1042 */       dto.setAae030(ac20.getAae030().toString());
/* 1043 */       if (ac20.getAaz001() != null) {
/* 1044 */         dto.setAaz001(ac20.getAaz001().toString());
/*      */       }
/* 1046 */       if (aae200 != null && !aae200.equals("")) {
/* 1047 */         dto.setAae200(aae200.toString());
/*      */       }
/* 1049 */       dto.setAac001(ac20.getAac001().toString());
/* 1050 */       insureLst.add(dto);
/*      */     } 
/* 1052 */     return insureLst;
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
/*      */   public Boolean getPersonnelInsuranceInfo2ExceptAaz001(Long aaz159, Long aaz001) throws AppException {
/* 1066 */     HBSession sess = HBUtil.getHBSession();
/* 1067 */     Query query_ac20 = sess
/* 1068 */       .createQuery("from Ac20 a where a.aaz159=:aaz159 and a.aaz001<>:aaz001 and a.aac031=:aac031");
/* 1069 */     query_ac20.setLong("aaz159", aaz159.longValue());
/* 1070 */     query_ac20.setLong("aaz001", aaz001.longValue());
/* 1071 */     query_ac20.setString("aac031", "1");
/* 1072 */     List<Ac20> ac20Lst = query_ac20.list();
/* 1073 */     if (ac20Lst.size() > 0) {
/* 1074 */       return Boolean.valueOf(true);
/*      */     }
/* 1076 */     return Boolean.valueOf(false);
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
/*      */   public List<PersonPublicDTO> getPersonInfoByAaz001(Long aaz001) throws AppException {
/* 1088 */     HBSession sess = HBUtil.getHBSession();
/* 1089 */     CommonQueryBS query = new CommonQueryBS();
/* 1090 */     query.setConnection(sess.connection());
/* 1091 */     query.setQuerySQL("select /*+rule*/distinct b.aac001,a.aac003,a.aae135,a.eac001,a.aac004,a.aac006,a.aac007,a.aac009,a.aac012 from ac01 a,ac20 b,ac02 c where  b.aac031='1' and c.aac008='1' and not exists (Select 1 from ac02 d where d.aac001 = a.aac001 and d.aac008='1' and d.eac070 in ('1','2')) and c.eac070='0' and a.aac001=b.aac001 and b.aaz159=c.aaz159 and b.aae030=(select max(d.aae030) from Ac20 d where d.aac031='1' and d.aaz159=b.aaz159) and b.aaz001=" + 
/*      */ 
/*      */         
/* 1094 */         aaz001);
/* 1095 */     Vector<?> vector = query.query();
/* 1096 */     Iterator<?> iterator = vector.iterator();
/*      */     
/* 1098 */     List<PersonPublicDTO> personLst = new ArrayList<PersonPublicDTO>();
/* 1099 */     while (iterator.hasNext()) {
/*      */       
/* 1101 */       HashMap tmp = (HashMap)iterator.next();
/* 1102 */       PersonPublicDTO dto = new PersonPublicDTO();
/* 1103 */       CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 1104 */       personLst.add(dto);
/*      */     } 
/* 1106 */     return personLst;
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
/*      */   public List<PersonPublicDTO> getAac001ByAaz001(Long aaz001) throws AppException {
/* 1118 */     HBSession sess = HBUtil.getHBSession();
/* 1119 */     CommonQueryBS query = new CommonQueryBS();
/* 1120 */     query.setConnection(sess.connection());
/* 1121 */     String sql = "select distinct a.aac001 from ac20 a where a.aaz001=" + aaz001 + " and aac031='1' and not exists (select 1 from ac02 b where b.aac001=a.aac001 and b.aac008='1' and b.eac070 in ('1','2'))";
/* 1122 */     query.setQuerySQL(sql);
/* 1123 */     Vector<?> vector = query.query();
/* 1124 */     Iterator<?> iterator = vector.iterator();
/*      */     
/* 1126 */     List<PersonPublicDTO> personLst = new ArrayList<PersonPublicDTO>();
/* 1127 */     while (iterator.hasNext()) {
/*      */       
/* 1129 */       HashMap tmp = (HashMap)iterator.next();
/* 1130 */       PersonPublicDTO dto = new PersonPublicDTO();
/* 1131 */       CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 1132 */       personLst.add(dto);
/*      */     } 
/* 1134 */     return personLst;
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
/*      */   public List<PersonnelInsuranceDTO> getPersonnelInsuranceInfoFromAc02AndAc20(Long aac001) throws AppException {
/* 1146 */     HBSession sess = HBUtil.getHBSession();
/*      */     
/* 1148 */     Query query_ac02 = sess.createQuery("from Ac02 a where a.aac001=:aac001 and a.aac008='1'");
/* 1149 */     query_ac02.setLong("aac001", aac001.longValue());
/* 1150 */     List<Ac02> ac02Lst = query_ac02.list();
/*      */     
/* 1152 */     List<PersonnelInsuranceDTO> lst = new ArrayList<PersonnelInsuranceDTO>();
/* 1153 */     for (int i = 0; i < ac02Lst.size(); i++) {
/* 1154 */       Ac02 ac02 = ac02Lst.get(i);
/* 1155 */       List<Ac20> ac20Lst = null;
/*      */       
/* 1157 */       Query query_ac20 = sess.createQuery("from Ac20 a where a.aaz159=:aaz159 and (a.aac031='1' or a.aac031='4')");
/* 1158 */       query_ac20.setLong("aaz159", ac02.getAaz159().longValue());
/* 1159 */       ac20Lst = query_ac20.list();
/* 1160 */       CommonQueryBS query_ac43 = new CommonQueryBS();
/* 1161 */       query_ac43.setConnection(sess.connection());
/* 1162 */       query_ac43.setQuerySQL("select max(aae003) as aae003 from ac43 b where b.aaz159 =" + ac02.getAaz159());
/* 1163 */       Vector<?> vector_ac43 = query_ac43.query();
/* 1164 */       Iterator<?> iterator_ac43 = vector_ac43.iterator();
/* 1165 */       Ac43 ac43 = null;
/* 1166 */       while (iterator_ac43.hasNext()) {
/*      */         
/* 1168 */         ac43 = new Ac43();
/* 1169 */         HashMap tmp = (HashMap)iterator_ac43.next();
/* 1170 */         CopyIgnoreProperty.copyHashMap(tmp, ac43);
/*      */       } 
/* 1172 */       OrgInfoPublicBS orgBs = new OrgInfoPublicBS();
/*      */       
/* 1174 */       for (int j = 0; j < ac20Lst.size(); j++) {
/* 1175 */         Ac20 ac20 = ac20Lst.get(j);
/* 1176 */         SaveOrgInsDTO orgDto = orgBs.getInfoByAaz001(ac20.getAaz001());
/* 1177 */         PersonnelInsuranceDTO dto = new PersonnelInsuranceDTO();
/* 1178 */         dto.setEac070(ac02.getEac070());
/* 1179 */         dto.setAae140(ac02.getAae140());
/* 1180 */         dto.setAae041(ac02.getAae030());
/* 1181 */         dto.setAac033(ac02.getAac033());
/* 1182 */         dto.setAic020(ac20.getAic020());
/* 1183 */         dto.setAaz289(ac20.getAaz289());
/* 1184 */         dto.setAac008(ac02.getAac008());
/* 1185 */         dto.setAac031(ac20.getAac031());
/* 1186 */         dto.setAae030(ac20.getAae030());
/* 1187 */         dto.setAab004(orgDto.getAab004());
/* 1188 */         dto.setAae036(ac20.getAae036());
/* 1189 */         dto.setAac013(ac20.getAac013());
/* 1190 */         dto.setEac066(ac20.getEac066());
/* 1191 */         if (ac43 != null) {
/* 1192 */           dto.setAae003(ac43.getAae003());
/*      */         }
/* 1194 */         lst.add(dto);
/*      */       } 
/*      */     } 
/* 1197 */     return lst;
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
/*      */   public List<PersonnelInsuranceDTO> getPersonnelInsuranceInfoFromAc02AndAc20(Long aac001, String eac070, String queryFlag) throws AppException {
/* 1219 */     String sql1 = "select b.ezd001,b.aic020,b.aaz157,a.aic001, a.aaz159,a.eac070,a.aae140,a.aac033,b.aaz289,b.aab033,a.aac008,b.aac031,b.aae030,d.aab004,to_char(b.aae036,'yyyy-mm-dd hh24:mi:ss') aae036,b.aac013,b.eac066,max(c.aae003) aae003,a.aab050 from ac02 a,ac20 b,ac43 c,ae10 d where a.aaz159=b.aaz159(+) and b.aaz001=d.aaz001(+) and a.aaz159=c.aaz159(+) and a.aac008='1' and a.aaz159=c.aaz159(+) and (b.aaz157 in (select e.aaz157 from ac20 e where  e.aaz159=a.aaz159  and e.aac031 in ('1','4'))  or b.aaz157 is null) and a.aac001=" + 
/*      */       
/* 1221 */       aac001 + " " + 
/* 1222 */       "group by b.ezd001,b.aic020,b.aaz157,a.aic001,a.aaz159,a.eac070,a.aae140,a.aac033,b.aaz289,b.aab033,a.aac008," + 
/* 1223 */       "b.aac031,b.aae030,d.aab004,b.aae036,b.aac013,b.eac066,a.aab050 " + 
/* 1224 */       "union " + 
/* 1225 */       "select  b.ezd001,b.aic020,b.aaz157,a.aic001,a.aaz159,a.eac070,a.aae140,a.aac033,b.aaz289,b.aab033,a.aac008,b.aac031,b.aae030,d.aab004,to_char(b.aae036,'yyyy-mm-dd hh24:mi:ss') aae036," + 
/* 1226 */       "b.aac013,b.eac066,max(c.aae003) aae003,a.aab050 from ac02 a,ac20 b,ac43 c,ae10 d where a.aaz159=b.aaz159(+) and b.aaz001=d.aaz001(+) and a.aaz159=c.aaz159(+) " + 
/* 1227 */       "and a.aac008='1' and a.aaz159=c.aaz159(+) and (b.aaz157 =(select max(g.aaz157) from ac20 g where g.aaz159=a.aaz159)  or b.aaz157 is null) and a.aac001=" + aac001 + " and a.aaz159 not  " + 
/* 1228 */       "in (select h.aaz159 from ac02 h,ac20 k where h.aaz159=k.aaz159 and h.aac008='1' and k.aac031 in ('1','4') and h.aac001=" + aac001 + ") " + 
/* 1229 */       "group by b.ezd001,b.aic020,b.aaz157,a.aic001,a.aaz159,a.eac070,a.aae140,a.aac033,b.aaz289,b.aab033,a.aac008," + 
/* 1230 */       "b.aac031,b.aae030,d.aab004,b.aae036,b.aac013,b.eac066,a.aab050 order by aae140 asc,aae036 desc";
/* 1231 */     String sql2 = "select b.ezd001,b.aic020,b.aaz157,a.aic001,a.aaz159,a.eac070,a.aae140,a.aac033,b.aaz289,b.aab033,a.aac008,b.aac031,b.aae030,d.aab004,to_char(b.aae036,'yyyy-mm-dd hh24:mi:ss') aae036,b.aac013,b.eac066,max(c.aae003) aae003,a.aab050 from ac02 a,ac20 b,ac43 c,ae10 d where a.aaz159=b.aaz159(+) and b.aaz001=d.aaz001(+) and a.aaz159=c.aaz159(+) and a.aac008='1' and a.aaz159=c.aaz159(+) and (b.aaz157 is null or b.aaz157=(select max(e.aaz157) from ac20 e where e.aaz159=a.aaz159 and e.aaz001=b.aaz001)) and a.aac001=" + 
/*      */ 
/*      */       
/* 1234 */       aac001 + " and a.eac070 in " + eac070 + 
/* 1235 */       "group by b.ezd001,b.aic020,b.aaz157,a.aic001,a.aaz159,a.eac070,a.aae140,a.aac033,b.aaz289,b.aab033,a.aac008,b.aac031,b.aae030,d.aab004,b.aae036,b.aac013,b.eac066,a.aab050 " + 
/* 1236 */       "order by aae140 asc,aae036 desc";
/* 1237 */     String sql3 = "select b.ezd001,b.aic020,b.aaz157,a.aic001,a.aaz159,a.eac070,a.aae140,a.aac033,b.aaz289,b.aab033,a.aac008,b.aac031,b.aae030,d.aab004,to_char(b.aae036,'yyyy-mm-dd hh24:mi:ss') aae036,b.aac013,b.eac066,max(c.aae003) aae003,a.aab050 from V_AC02 a,V_AC20 b,ac43 c,ae10 d where a.aaz159=b.aaz159(+) and b.aaz001=d.aaz001(+) and a.aaz159=c.aaz159(+) and a.aac008='1' and a.aaz159=c.aaz159(+) and b.aac031='2'and a.aac001=" + 
/*      */ 
/*      */       
/* 1240 */       aac001 + " " + 
/* 1241 */       "group by b.ezd001,b.aic020,b.aaz157,a.aic001,a.aaz159,a.eac070,a.aae140,a.aac033,b.aaz289,b.aab033,a.aac008,b.aac031,b.aae030,d.aab004,b.aae036,b.aac013,b.eac066,a.aab050 " + 
/* 1242 */       "order by aae140 asc,aae036 desc";
/* 1243 */     String sql4 = "select b.ezd001,b.aic020,b.aaz157,a.aic001,a.aaz159,a.eac070,a.aae140,a.aac033,b.aaz289,b.aab033,a.aac008,b.aac031,b.aae030,d.aab004,to_char(b.aae036,'yyyy-mm-dd hh24:mi:ss') aae036,b.aac013,b.eac066,max(c.aae003) aae003,a.aab050 from ac02 a,ac20 b,ac43 c,ae10 d where a.aaz159=b.aaz159(+) and b.aaz001=d.aaz001(+) and a.aaz159=c.aaz159(+) and a.aaz159=c.aaz159(+) and a.aac001=" + 
/*      */ 
/*      */       
/* 1246 */       aac001 + " " + 
/* 1247 */       "group by b.ezd001,b.aic020, b.aaz157,a.aic001,a.aaz159,a.eac070,a.aae140,a.aac033,b.aaz289,b.aab033,a.aac008,b.aac031,b.aae030,d.aab004,b.aae036,b.aac013,b.eac066,a.aab050 " + 
/* 1248 */       "order by aae140 asc,aae036 desc";
/* 1249 */     String sql = null;
/* 1250 */     if (eac070.equalsIgnoreCase("") && queryFlag.equalsIgnoreCase("currentInsure")) {
/* 1251 */       sql = sql1;
/*      */     }
/* 1253 */     if (!eac070.equalsIgnoreCase("") && queryFlag.equalsIgnoreCase("retireInsure")) {
/* 1254 */       sql = sql2;
/*      */     }
/* 1256 */     if (eac070.equalsIgnoreCase("") && queryFlag.equalsIgnoreCase("currentAndHistoryInsure")) {
/* 1257 */       sql = sql3;
/*      */     }
/* 1259 */     if (eac070.equalsIgnoreCase("") && queryFlag.equalsIgnoreCase("allInsure")) {
/* 1260 */       sql = sql4;
/*      */     }
/* 1262 */     List<PersonnelInsuranceDTO> lst = new ArrayList<PersonnelInsuranceDTO>();
/* 1263 */     List<HashMap> hpLst = ArchivesCommonBS.getQueryInfoByManulSQL(sql);
/* 1264 */     for (int i = 0; i < hpLst.size(); i++) {
/* 1265 */       HashMap tmp = hpLst.get(i);
/* 1266 */       PersonnelInsuranceDTO dto = new PersonnelInsuranceDTO();
/* 1267 */       CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 1268 */       Date aae036 = DateUtil.parseDateTime((String)tmp.get("aae036"));
/* 1269 */       Long aae031 = Long.valueOf(0L);
/* 1270 */       if (dto.getAaz157().longValue() != 0L && dto.getAaz157() != null) {
/* 1271 */         aae031 = getAae031(dto.getAaz159(), dto.getAaz157());
/*      */       }
/* 1273 */       if (aae031 != null && aae031.longValue() != 0L) {
/* 1274 */         dto.setAae031(aae031);
/*      */       }
/* 1276 */       dto.setAae036(aae036);
/* 1277 */       Long aab050 = Long.valueOf((String)tmp.get("aab050"));
/* 1278 */       dto.setAab050(aab050);
/* 1279 */       lst.add(dto);
/*      */     } 
/* 1281 */     return lst;
/*      */   }
/*      */ 
/*      */   
/*      */   public List<PersonnelInsuranceDTO> getPersonnelInfo(Long aac001) throws AppException {
/* 1286 */     HBSession session = HBUtil.getHBSession();
/* 1287 */     SQLQuery query = session.createSQLQuery("select b.aaz159,b.aae140,c.ezd001,b.eac070,b.aac008, nvl(b.aac033,0),nvl(b.aae030,0),c.aac031,c.aaz289,c.aic020,nvl(b.aic001,0), nvl(c.eac066,''),nvl(c.aac013,''),d.aab004 from ac01 a,ac02 b,ac20ac25 c,ae10 d where a.aac001 = b.aac001 and b.aaz159 = c.aaz159 AND c.aaz001 = d.aaz001 and c.aac001 =:aac001");
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1292 */     query.setLong("aac001", aac001.longValue());
/* 1293 */     Iterator<Object[]> ite = query.list().iterator();
/* 1294 */     List<PersonnelInsuranceDTO> dto = new ArrayList<PersonnelInsuranceDTO>();
/* 1295 */     while (ite.hasNext()) {
/* 1296 */       PersonnelInsuranceDTO o = new PersonnelInsuranceDTO();
/* 1297 */       Object[] obj = ite.next();
/* 1298 */       if (obj[0] != null)
/* 1299 */         o.setAaz159(Long.valueOf(obj[0].toString())); 
/* 1300 */       if (obj[1] != null)
/* 1301 */         o.setAae140(obj[1].toString()); 
/* 1302 */       if (obj[2] != null)
/* 1303 */         o.setEzd001(obj[2].toString()); 
/* 1304 */       if (obj[3] != null)
/* 1305 */         o.setEac070(obj[3].toString()); 
/* 1306 */       if (obj[4] != null)
/* 1307 */         o.setAac008(obj[4].toString()); 
/* 1308 */       if (obj[5] != null)
/* 1309 */         o.setAac033(Long.valueOf(obj[5].toString())); 
/* 1310 */       if (obj[6] != null)
/* 1311 */         o.setAae030(Long.valueOf(obj[6].toString())); 
/* 1312 */       if (obj[7] != null)
/* 1313 */         o.setAac031(obj[7].toString()); 
/* 1314 */       if (obj[8] != null)
/* 1315 */         o.setAaz289(Long.valueOf(obj[8].toString())); 
/* 1316 */       if (obj[9] != null)
/* 1317 */         o.setAic020(Double.valueOf(obj[9].toString())); 
/* 1318 */       if (obj[10] != null)
/* 1319 */         o.setAic001(Long.valueOf(obj[10].toString())); 
/* 1320 */       if (obj[11] != null)
/* 1321 */         o.setEac066(obj[11].toString()); 
/* 1322 */       if (obj[12] != null)
/* 1323 */         o.setAac013(obj[12].toString()); 
/* 1324 */       if (obj[13] != null)
/* 1325 */         o.setAab004(obj[13].toString()); 
/* 1326 */       dto.add(o);
/*      */     } 
/* 1328 */     return dto;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<PersonnelInsuranceDTO> getInsureInfo(Long aac001, String aae140, Long aae030, Long aae031, String aac008, String aac031) throws AppException {
/* 1339 */     HBSession session = HBUtil.getHBSession();
/* 1340 */     PersonnelCollectBS bs = new PersonnelCollectBS();
/* 1341 */     CommonQueryBS query = new CommonQueryBS();
/* 1342 */     query.setConnection(session.connection());
/* 1343 */     StringBuffer buffer = new StringBuffer();
/* 1344 */     buffer.append("select a.aic001,a.aac033,a.eac070,a.aac008,a.aab050,b.aaz159,b.aaz001,b.aac001,b.aae140,b.eac066,b.aac013,b.aaz289,b.aab033,b.aic020,b.aac031,b.ezd001,b.aae030 aae030_ac20,a.aae030 aae030_ac02,a.aab050,a.aaa121 aaa121_ac02,b.aaa121 aaa121_ac20,a.opseno opseno_ac02,b.opseno opseno_ac20,e.aab004,f.aab001銆€from (select * from Ac02 a,Aa50 b,Ae02 c,OPERATIONAUDIT d where a.aaz308=b.aaz308(+) and b.aaz002=c.aaz002(+) and c.aaz002=d.seno(+) and a.aac001=" + 
/*      */         
/* 1346 */         aac001 + " order by a.aae036 desc ) a," + 
/* 1347 */         "銆€(select a.aaz159,d.opseno,c.aaa121,a.eac066,a.aac013,a.ezd001,a.aic020,a.aaz289,a.aab033,a.aac031,a.aae030,a.aaz001,a.aac001,a.aae140 " + 
/* 1348 */         " from (select * from Ac20 union all select * from ac25 ) a,Aa50 b,Ae02 c,OPERATIONAUDIT d where a.aaz308=b.aaz308(+) and b.aaz002=c.aaz002(+) and c.aaz002=d.seno(+) and a.aac001=" + aac001 + " order by a.aae036 desc ) b," + 
/* 1349 */         " ae10 e,ab01 f where a.aaz159=b.aaz159 And b.aaz001 = e.aaz001 And e.aaz001=f.aaz001 ");
/* 1350 */     if (aae140 != null && !"".equals(aae140)) {
/* 1351 */       buffer.append("  and b.aae140='");
/* 1352 */       buffer.append(aae140);
/* 1353 */       buffer.append("'");
/*      */     } 
/* 1355 */     if (aae030 != null && aae030.longValue() > 0L) {
/* 1356 */       buffer.append("  and b.aae030>=");
/* 1357 */       buffer.append(aae030);
/*      */     } 
/* 1359 */     if (aac008 != null && !"".equals(aac008)) {
/* 1360 */       buffer.append("  and a.aac008='");
/* 1361 */       buffer.append(aac008);
/* 1362 */       buffer.append("'");
/*      */     } 
/* 1364 */     if (aac031 != null && !"".equals(aac031)) {
/* 1365 */       buffer.append("  and b.aac031='");
/* 1366 */       buffer.append(aac031);
/* 1367 */       buffer.append("'");
/*      */     } 
/* 1369 */     buffer.append(" order by aae030_ac20 desc,aae030_ac02 desc,b.aae140");
/* 1370 */     query.setQuerySQL(buffer.toString());
/* 1371 */     Vector<?> vector = query.query();
/* 1372 */     Iterator<?> iterator = vector.iterator();
/* 1373 */     List<PersonnelInsuranceDTO> list = null;
/* 1374 */     if (iterator.hasNext()) {
/* 1375 */       list = new ArrayList<PersonnelInsuranceDTO>();
/* 1376 */       while (iterator.hasNext()) {
/* 1377 */         PersonnelInsuranceDTO dto = new PersonnelInsuranceDTO();
/* 1378 */         HashMap tmp = (HashMap)iterator.next();
/* 1379 */         CopyEventBeanExtends.copyHashMap(tmp, dto);
/* 1380 */         FourParameter<Long, Long, Long, String> fpstring = bs.getPersonPaymentMonthTongss(dto.getAaz159(), dto.getAac008(), dto.getAae140());
/* 1381 */         dto.setAic079((Long)fpstring.getValue());
/* 1382 */         dto.setTong((Long)fpstring.getTongzhang());
/* 1383 */         dto.setAic001(dto.getAic001());
/* 1384 */         list.add(dto);
/*      */       } 
/*      */     } 
/* 1387 */     return list;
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
/*      */   public List<PersonnelInsuranceDTO> getHangAccountInfo(Long aac001, String aae140, Long aae030, Long aae031, String aac008, String aac031) throws AppException {
/* 1404 */     HBSession session = HBUtil.getHBSession();
/* 1405 */     CommonQueryBS query = new CommonQueryBS();
/* 1406 */     query.setConnection(session.connection());
/* 1407 */     StringBuffer buffer = new StringBuffer();
/* 1408 */     buffer.append("select a.aic001,a.aac033,a.eac070,a.aac008,a.aab050,b.aaz001,b.aac001,b.aae140,b.eac066,b.aac013,b.aaz289,b.aab033,b.aic020,b.aac031,b.ezd001,a.aae031 aae031_ea30,b.aae031 aae031_acea31,b.aae030 aae030_ea31,a.aae030 aae030_ea30,a.aab050,a.aaa121 aaa121_ac02,b.aaa121 aaa121_ac20,a.opseno opseno_ac02,b.opseno opseno_ac20,e.aab004 from (select * from Ea30 a,Aa50 b,Ae02 c,OPERATIONAUDIT d where a.aaz308=b.aaz308(+) and b.aaz002=c.aaz002(+) and c.aaz002=d.seno(+) and a.aac001=" + 
/*      */         
/* 1410 */         aac001 + " order by a.aae036 desc ) a," + 
/* 1411 */         "(select a.aae031,a.aaz159,d.opseno,c.aaa121,a.eac066,a.aac013,a.ezd001,a.aic020,a.aaz289,a.aab033,a.aac031,a.aae030,a.aaz001,a.aac001,a.aae140 " + 
/* 1412 */         "from Ea31 a,Aa50 b,Ae02 c,OPERATIONAUDIT d where a.aaz308=b.aaz308(+) and b.aaz002=c.aaz002(+) and c.aaz002=d.seno(+) and a.aac001=" + aac001 + " order by a.aae036 desc ) b," + 
/* 1413 */         "ae10 e where a.aaz159=b.aaz159(+) And b.aaz001 = e.aaz001 ");
/* 1414 */     if (aae140 != null && !"".equals(aae140)) {
/* 1415 */       buffer.append("  and a.aae140='");
/* 1416 */       buffer.append(aae140);
/* 1417 */       buffer.append("'");
/*      */     } 
/* 1419 */     if (aae030 != null && aae030.longValue() > 0L) {
/* 1420 */       buffer.append("  and b.aae030>=");
/* 1421 */       buffer.append(aae030);
/*      */     } 
/* 1423 */     if (aae031 != null && aae031.longValue() > 0L) {
/* 1424 */       buffer.append("  and b.aae031<=");
/* 1425 */       buffer.append(aae031);
/*      */     } 
/* 1427 */     if (aac008 != null && !"".equals(aac008)) {
/* 1428 */       buffer.append("  and a.aac008='");
/* 1429 */       buffer.append(aac008);
/* 1430 */       buffer.append("'");
/*      */     } 
/* 1432 */     if (aac031 != null && !"".equals(aac031)) {
/* 1433 */       buffer.append("  and b.aac031='");
/* 1434 */       buffer.append(aac031);
/* 1435 */       buffer.append("'");
/*      */     } 
/* 1437 */     buffer.append(" order by aae030_ea31 desc,aae030_ea30 desc,b.aae140 desc");
/* 1438 */     query.setQuerySQL(buffer.toString());
/* 1439 */     Vector<?> vector = query.query();
/* 1440 */     Iterator<?> iterator = vector.iterator();
/* 1441 */     List<PersonnelInsuranceDTO> list = null;
/* 1442 */     if (iterator.hasNext()) {
/* 1443 */       list = new ArrayList<PersonnelInsuranceDTO>();
/* 1444 */       while (iterator.hasNext()) {
/* 1445 */         PersonnelInsuranceDTO dto = new PersonnelInsuranceDTO();
/* 1446 */         HashMap tmp = (HashMap)iterator.next();
/* 1447 */         CopyEventBeanExtends.copyHashMap(tmp, dto);
/* 1448 */         list.add(dto);
/*      */       } 
/*      */     } 
/* 1451 */     return list;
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
/*      */   public List<PersonnelInsuranceDTO> getInsuranceInfoFromAc02AndAc20(Long aac001) throws AppException {
/* 1468 */     String sql = "select a.aaz159,a.aae140,b.ezd001,a.eac070,a.aac008,b.aac031,a.aac033,b.aae030,b.aic020,b.aaz289,b.aab033,a.aic001 from ac02 a,ac20 b where a.aac001=" + aac001 + " and a.eac070='0' and a.aaz159=b.aaz159 ";
/* 1469 */     List<PersonnelInsuranceDTO> lst = new ArrayList<PersonnelInsuranceDTO>();
/* 1470 */     List<HashMap> hpLst = ArchivesCommonBS.getQueryInfoByManulSQL(sql);
/* 1471 */     for (int i = 0; i < hpLst.size(); i++) {
/* 1472 */       HashMap tmp = hpLst.get(i);
/* 1473 */       PersonnelInsuranceDTO dto = new PersonnelInsuranceDTO();
/* 1474 */       CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 1475 */       lst.add(dto);
/*      */     } 
/* 1477 */     return lst;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Long getAae031(Long aaz159, Long aaz157) throws AppException {
/* 1488 */     HBSession sess = HBUtil.getHBSession();
/* 1489 */     Query query = sess
/* 1490 */       .createQuery("from Ac05 where aaz159=:aaz159 and aaz157=:aaz157 and aac050='07'");
/* 1491 */     query.setLong("aaz159", aaz159.longValue());
/* 1492 */     query.setLong("aaz157", aaz157.longValue());
/* 1493 */     List<Ac05> ac05Lst = query.list();
/* 1494 */     Long aae035 = Long.valueOf(0L);
/* 1495 */     if (ac05Lst != null && ac05Lst.size() > 0) {
/* 1496 */       aae035 = ((Ac05)ac05Lst.get(0)).getAae035();
/*      */     }
/* 1498 */     return aae035;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<PersonnelInsuranceDTO> getPersonnelHistoryInsuranceInfo(Long aac001) throws AppException {
/* 1509 */     HBSession sess = HBUtil.getHBSession();
/* 1510 */     OrgInfoPublicBS orgBs = new OrgInfoPublicBS();
/* 1511 */     Query query = sess
/* 1512 */       .createQuery("select a.aae140,a.aac033,a.aae041,a.aae042,b.aae036,b.aae180,b.aaz289,a.aac008,b.aac031,b.aaz001,a.eac070 from Ac02 a,Ac20 b where a.aaz159=b.aaz159  and b.aac031 not in ('1','4') and b.aac001=:aac001 order by a.aae140 asc,b.aaz157 desc");
/*      */     
/* 1514 */     query.setLong("aac001", aac001.longValue());
/* 1515 */     Iterator<?> iterator = query.iterate();
/* 1516 */     List<PersonnelInsuranceDTO> lst = new ArrayList<PersonnelInsuranceDTO>();
/* 1517 */     while (iterator.hasNext()) {
/* 1518 */       PersonnelInsuranceDTO dto = new PersonnelInsuranceDTO();
/* 1519 */       Object[] obj = (Object[])iterator.next();
/* 1520 */       dto.setAae140((String)obj[0]);
/* 1521 */       dto.setAac033((Long)obj[1]);
/* 1522 */       dto.setAae041((Long)obj[2]);
/* 1523 */       dto.setAae042((Long)obj[3]);
/* 1524 */       dto.setAae036((Date)obj[4]);
/* 1525 */       dto.setAic020((Double)obj[5]);
/* 1526 */       dto.setAaz289((Long)obj[6]);
/* 1527 */       dto.setAac008((String)obj[7]);
/* 1528 */       dto.setAac031((String)obj[8]);
/* 1529 */       dto.setAaz001((Long)obj[9]);
/* 1530 */       dto.setEac070((String)obj[10]);
/* 1531 */       lst.add(dto);
/*      */     } 
/* 1533 */     for (int i = 0; i < lst.size(); i++) {
/* 1534 */       PersonnelInsuranceDTO dto = lst.get(i);
/* 1535 */       dto.setAab004(orgBs.getInfoByAaz001(dto.getAaz001()).getAab004());
/*      */     } 
/* 1537 */     return lst;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<PersonnelInsuranceDTO> getPersonnelNaturalInsuranceInfo(Long aac001) throws AppException {
/* 1548 */     HBSession sess = HBUtil.getHBSession();
/* 1549 */     Query query = sess.createQuery("from Ac02 a where a.aac008='1' and a.aac001=:aac001 order by a.aae140 asc");
/* 1550 */     query.setLong("aac001", aac001.longValue());
/* 1551 */     List<Ac02> ac02Lst = query.list();
/* 1552 */     List<PersonnelInsuranceDTO> pLst = new ArrayList<PersonnelInsuranceDTO>();
/* 1553 */     for (int i = 0; i < ac02Lst.size(); i++) {
/* 1554 */       PersonnelInsuranceDTO dto = new PersonnelInsuranceDTO();
/* 1555 */       Ac02 ac02 = ac02Lst.get(i);
/* 1556 */       CopyIgnoreProperty.copy(ac02, dto);
/* 1557 */       pLst.add(dto);
/*      */     } 
/* 1559 */     return pLst;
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
/*      */   public Long getAaz159FromAc02(Long aac001, String aae140) throws AppException {
/* 1572 */     HBSession sess = HBUtil.getHBSession();
/* 1573 */     Query query = sess.createQuery("from Ac02 a where a.aac001=:aac001 and a.aae140=:aae140 and a.aac008=:aac008");
/* 1574 */     query.setLong("aac001", aac001.longValue());
/* 1575 */     query.setString("aae140", aae140);
/* 1576 */     query.setString("aac008", "1");
/* 1577 */     List<Ac02> ac02Lst = query.list();
/* 1578 */     if (ac02Lst.size() <= 0) {
/* 1579 */       throw new AppException("鍙備繚鍏崇郴ID涓嶅瓨鍦紒");
/*      */     }
/* 1581 */     return ((Ac02)ac02Lst.get(0)).getAaz159();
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
/*      */   public Long getAaz159FromAc02s(Long aac001, String aae140) throws AppException {
/* 1594 */     HBSession sess = HBUtil.getHBSession();
/* 1595 */     Query query = sess.createQuery("from Ac02 a where a.aac001=:aac001 and a.aae140=:aae140 ");
/* 1596 */     query.setLong("aac001", aac001.longValue());
/* 1597 */     query.setString("aae140", aae140);
/* 1598 */     List<Ac02> ac02Lst = query.list();
/* 1599 */     if (ac02Lst.size() <= 0) {
/* 1600 */       throw new AppException("鍙備繚鍏崇郴ID涓嶅瓨鍦紒");
/*      */     }
/* 1602 */     return ((Ac02)ac02Lst.get(0)).getAaz159();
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
/*      */   public ArchiveQueryDTO getInsureCollectInfotwo(Long aac001, String aae140, Long aae003beg, Long aae003end, String aae078, String aac008, String aae017) throws AppException {
/* 1618 */     HBSession sess = HBUtil.getHBSession();
/* 1619 */     CommonQueryBS query_ac43 = new CommonQueryBS();
/* 1620 */     ArchiveQueryDTO archiveQueryDTO = new ArchiveQueryDTO();
/* 1621 */     ArchiveQueryDTO dto = new ArchiveQueryDTO();
/* 1622 */     query_ac43.setConnection(sess.connection());
/* 1623 */     String sql = "select  a.aaz157,a.aaz223,a.aae140,a.ezd001,a.aae002,a.aae003,a.aab033,a.eac002,a.aae020,a.aae021,a.eac003,a.aae022,a.aae023,a.aae024,a.aae025,a.aae026,a.aae027,a.aae028,a.aae029,a.aae058,a.aic020,a.aaz289,a.eac066,a.aaz289,a.aac013,a.eaz058, a.eaz035,a.aae078,a.aae017,to_char(a.aae079,'yyyy-mm-dd hh24:mi:ss') as aae079,a.aaz001,a.aaa115,c.aab001,b.aab004,a.eac002,a.aaa121 from ac43 a,ae10 b,ab01 c  ";
/*      */ 
/*      */     
/* 1626 */     if (aac001 != null && !aac001.toString().equalsIgnoreCase("")) {
/* 1627 */       sql = String.valueOf(sql) + "where a.aac001=" + aac001 + "  and a.aaz001=b.aaz001(+) and b.aaz001=c.aaz001(+) ";
/*      */     }
/* 1629 */     if (aae140 != null && !aae140.equalsIgnoreCase("璇锋偍閫夋嫨...") && !aae140.equalsIgnoreCase("")) {
/* 1630 */       if (aae140.substring(0, 1).equals("2")) {
/* 1631 */         sql = String.valueOf(sql) + " and a.aae140='" + aae140 + "' ";
/*      */       } else {
/* 1633 */         Long aaz159 = getAaz159FromAc02s(aac001, aae140);
/* 1634 */         sql = String.valueOf(sql) + " and a.aaz159=" + aaz159;
/*      */       } 
/*      */     }
/* 1637 */     if (aae003beg != null && !aae003beg.toString().equalsIgnoreCase("")) {
/* 1638 */       sql = String.valueOf(sql) + " and a.aae003>='" + aae003beg + "'";
/*      */     }
/* 1640 */     if (aae003end != null && !aae003end.toString().equalsIgnoreCase("")) {
/* 1641 */       sql = String.valueOf(sql) + " and a.aae003<='" + aae003end + "'";
/*      */     }
/* 1643 */     if (aae078 != null && !aae078.equalsIgnoreCase("")) {
/* 1644 */       sql = String.valueOf(sql) + " and a.aae078='" + aae078 + "'";
/*      */     }
/* 1646 */     if (aae017 != null && !aae017.equalsIgnoreCase("")) {
/* 1647 */       sql = String.valueOf(sql) + " and a.aae017='" + aae017 + "'";
/*      */     }
/*      */     
/* 1650 */     sql = String.valueOf(sql) + "   order by a.aae003 desc";
/* 1651 */     query_ac43.setQuerySQL(sql);
/* 1652 */     Vector<?> vector_ac43 = query_ac43.query();
/* 1653 */     Iterator<?> iterator_ac43 = vector_ac43.iterator();
/* 1654 */     List<ArchiveQueryDTO.ArchiveQueryCollectPara> ac43Lst = new ArrayList<ArchiveQueryDTO.ArchiveQueryCollectPara>();
/* 1655 */     while (iterator_ac43.hasNext()) {
/*      */       
/* 1657 */       HashMap tmp = (HashMap)iterator_ac43.next();
/* 1658 */       dto.getClass(); ArchiveQueryDTO.ArchiveQueryCollectPara p = new ArchiveQueryDTO.ArchiveQueryCollectPara(dto);
/* 1659 */       CopyIgnoreProperty.copyHashMap(tmp, p);
/* 1660 */       if (tmp.get("aae079") != null) {
/* 1661 */         p.setAae079(tmp.get("aae079").toString());
/*      */       }
/* 1663 */       if (tmp.get("aae003") != null && !tmp.get("aae003").equals("0") && !tmp.get("aae003").equals("")) {
/* 1664 */         p.setYear(Long.valueOf(p.getAae003().substring(0, 4)));
/*      */       }
/* 1666 */       ac43Lst.add(p);
/*      */     } 
/* 1668 */     archiveQueryDTO.setAc43Lst(ac43Lst);
/* 1669 */     return archiveQueryDTO;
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
/*      */   public ArchiveQueryDTO getInsureCollectInfo(Long aac001, String aae140, Long aae003beg, Long aae003end, String aae078, String aac008, String aae017) throws AppException {
/* 1688 */     HBSession sess = HBUtil.getHBSession();
/* 1689 */     CommonQueryBS query_ac43 = new CommonQueryBS();
/* 1690 */     ArchiveQueryDTO archiveQueryDTO = new ArchiveQueryDTO();
/* 1691 */     ArchiveQueryDTO dto = new ArchiveQueryDTO();
/* 1692 */     query_ac43.setConnection(sess.connection());
/* 1693 */     String sql = "select  a.aaa027,a.aaz157,a.aaz223,a.aae140,a.ezd001,a.aae002,a.aae003,a.aab033,a.eac002,a.aae020,a.aae021,a.eac003,a.aae022,a.aae023,a.aae024,a.aae025,a.aae026,a.aae027,a.aae028,a.aae029,a.aae058,a.aic020,a.aaz289,a.eac066,a.aaz289,a.aac013,a.eaz058, a.eaz035,a.aae078,a.aae017,to_char(a.aae079,'yyyy-mm-dd hh24:mi:ss') as aae079,a.aaz001,a.aaa115,c.aab001,b.aab004,a.eac002,a.aaa121 from ac43 a,ae10 b,ab01 c  ";
/*      */ 
/*      */     
/* 1696 */     if (aac001 != null && !aac001.toString().equalsIgnoreCase("")) {
/* 1697 */       sql = String.valueOf(sql) + "where a.aac001=" + aac001 + "  and a.aaz001=b.aaz001(+) and b.aaz001=c.aaz001(+) ";
/*      */     }
/* 1699 */     if (aae140 != null && !aae140.equalsIgnoreCase("璇锋偍閫夋嫨...") && !aae140.equalsIgnoreCase("")) {
/* 1700 */       if (aae140.substring(0, 1).equals("2")) {
/* 1701 */         sql = String.valueOf(sql) + " and a.aae140='" + aae140 + "' ";
/*      */       } else {
/* 1703 */         Long aaz159 = getAaz159FromAc02s(aac001, aae140);
/* 1704 */         sql = String.valueOf(sql) + " and a.aaz159=" + aaz159;
/*      */       } 
/*      */     }
/* 1707 */     if (aae003beg != null && !aae003beg.toString().equalsIgnoreCase("")) {
/* 1708 */       sql = String.valueOf(sql) + " and a.aae003>='" + aae003beg + "'";
/*      */     }
/* 1710 */     if (aae003end != null && !aae003end.toString().equalsIgnoreCase("")) {
/* 1711 */       sql = String.valueOf(sql) + " and a.aae003<='" + aae003end + "'";
/*      */     }
/* 1713 */     if (aae078 != null && !aae078.equalsIgnoreCase("")) {
/* 1714 */       sql = String.valueOf(sql) + " and a.aae078='" + aae078 + "'";
/*      */     }
/* 1716 */     if (aae017 != null && !aae017.equalsIgnoreCase("")) {
/* 1717 */       sql = String.valueOf(sql) + " and a.aae017='" + aae017 + "'";
/*      */     }
/*      */     
/* 1720 */     sql = String.valueOf(sql) + "  and eac002='0' order by a.aae003 desc";
/* 1721 */     query_ac43.setQuerySQL(sql);
/* 1722 */     Vector<?> vector_ac43 = query_ac43.query();
/* 1723 */     Iterator<?> iterator_ac43 = vector_ac43.iterator();
/* 1724 */     List<ArchiveQueryDTO.ArchiveQueryCollectPara> ac43Lst = new ArrayList<ArchiveQueryDTO.ArchiveQueryCollectPara>();
/* 1725 */     while (iterator_ac43.hasNext()) {
/*      */       
/* 1727 */       HashMap tmp = (HashMap)iterator_ac43.next();
/* 1728 */       dto.getClass(); ArchiveQueryDTO.ArchiveQueryCollectPara p = new ArchiveQueryDTO.ArchiveQueryCollectPara(dto);
/* 1729 */       CopyIgnoreProperty.copyHashMap(tmp, p);
/* 1730 */       if (tmp.get("aae079") != null) {
/* 1731 */         p.setAae079(tmp.get("aae079").toString());
/*      */       }
/* 1733 */       if (tmp.get("aae003") != null && !tmp.get("aae003").equals("0") && !tmp.get("aae003").equals("")) {
/* 1734 */         p.setYear(Long.valueOf(p.getAae003().substring(0, 4)));
/*      */       }
/* 1736 */       ac43Lst.add(p);
/*      */     } 
/* 1738 */     archiveQueryDTO.setAc43Lst(ac43Lst);
/* 1739 */     return archiveQueryDTO;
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
/*      */   public ArchiveQueryDTO getInsureCollectInfo(Long aac001, Long aaz001) throws AppException {
/* 1751 */     HBSession sess = HBUtil.getHBSession();
/* 1752 */     Query query = sess.createQuery("from Ac43 a where a.aac001=:aac001 and a.aaz001=:aaz001 and a.aae003=(select max(b.aae003) from Ac43 b where b.aac001=:aac001) and a.eaz035=(select max(c.eaz035) from Ac43 c where c.aac001=:aac001 and c.aaz001=:aaz001 and c.eac002='0') and a.eac002='0'");
/*      */     
/* 1754 */     query.setLong("aac001", aac001.longValue());
/* 1755 */     query.setLong("aaz001", aaz001.longValue());
/* 1756 */     List<Ac43> ac43Lst = query.list();
/* 1757 */     List<ArchiveQueryDTO.ArchiveQueryCollectPara> ArchiveQueryCollectParaLst = new ArrayList<ArchiveQueryDTO.ArchiveQueryCollectPara>();
/* 1758 */     ArchiveQueryDTO dto = new ArchiveQueryDTO();
/* 1759 */     for (int i = 0; i < ac43Lst.size(); i++) {
/* 1760 */       Ac43 ac43 = ac43Lst.get(i);
/* 1761 */       dto.getClass(); ArchiveQueryDTO.ArchiveQueryCollectPara p = new ArchiveQueryDTO.ArchiveQueryCollectPara(dto);
/* 1762 */       CopyIgnoreProperty.copy(ac43, p);
/* 1763 */       p.setYear(Long.valueOf(p.getAae003().substring(0, 4)));
/* 1764 */       ArchiveQueryCollectParaLst.add(p);
/*      */     } 
/* 1766 */     dto.setAc43Lst(ArchiveQueryCollectParaLst);
/* 1767 */     return dto;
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
/*      */   public List<ArchiveregDTO.ArchiveInsurePara> getRecentlyPersonnelInsuranceInfo(Long aac001, Long aaz001) throws AppException {
/* 1780 */     HBSession sess = HBUtil.getHBSession();
/* 1781 */     List<ArchiveregDTO.ArchiveInsurePara> insureLst = new ArrayList<ArchiveregDTO.ArchiveInsurePara>();
/* 1782 */     ArchiveregDTO dto = new ArchiveregDTO();
/* 1783 */     if (aac001 != null && !aac001.toString().equalsIgnoreCase("")) {
/* 1784 */       String sql = "select distinct a.aaz159,a.aae140,a.aaz001,a.aaz157,a.aaz289,e.aab004  from Ac20 a,Ac02 b,Ae10 e where a.aac001=" + 
/* 1785 */         aac001 + 
/* 1786 */         " and a.aac031 in ('1','4') and b.aac008='1' and a.aaz159=b.aaz159 and e.aaz001=a.aaz001 ";
/* 1787 */       if (aaz001 != null)
/* 1788 */         sql = String.valueOf(sql) + " and a.aaz001=" + aaz001; 
/* 1789 */       sql = String.valueOf(sql) + " order by a.aae140 asc,a.aaz159 desc ";
/* 1790 */       Iterator<?> iterator = sess.createQuery(sql).iterate();
/* 1791 */       while (iterator.hasNext()) {
/* 1792 */         Object[] tmp = (Object[])iterator.next();
/* 1793 */         dto.getClass(); ArchiveregDTO.ArchiveInsurePara p = new ArchiveregDTO.ArchiveInsurePara(dto);
/* 1794 */         p.setAaz159((Long)tmp[0]);
/* 1795 */         p.setAae140((String)tmp[1]);
/* 1796 */         p.setAaz001((Long)tmp[2]);
/* 1797 */         p.setAaz157((Long)tmp[3]);
/* 1798 */         p.setAaz289((Long)tmp[4]);
/* 1799 */         p.setAab004((String)tmp[5]);
/* 1800 */         insureLst.add(p);
/*      */       } 
/*      */     } 
/* 1803 */     return insureLst;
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
/*      */   public List<ArchiveregDTO.ArchiveInsurePara> getPersonnelInsuranceInfo(Long aac001, String aac008, String aac031, String aae140) throws AppException {
/* 1818 */     HBSession sess = HBUtil.getHBSession();
/* 1819 */     List<ArchiveregDTO.ArchiveInsurePara> insureLst = new ArrayList<ArchiveregDTO.ArchiveInsurePara>();
/* 1820 */     ArchiveregDTO dto = new ArchiveregDTO();
/* 1821 */     if (aac008 != null && !"".equalsIgnoreCase(aac008) && aac031 == null && 
/* 1822 */       aae140 == null) {
/* 1823 */       Query query_ac02 = sess
/* 1824 */         .createQuery("from Ac02 a where a.aac001=:aac001 and a.aac008=:aac008 and a.eac070<>:eac070");
/* 1825 */       query_ac02.setLong("aac001", aac001.longValue());
/* 1826 */       query_ac02.setString("eac070", "0");
/* 1827 */       query_ac02.setString("aac008", aac008);
/* 1828 */       List<Ac02> ac02Lst = query_ac02.list();
/*      */       
/* 1830 */       for (int i = 0; i < ac02Lst.size(); i++) {
/* 1831 */         dto.getClass(); ArchiveregDTO.ArchiveInsurePara p = new ArchiveregDTO.ArchiveInsurePara(dto);
/* 1832 */         CopyIgnoreProperty.copy(ac02Lst.get(i), p);
/* 1833 */         insureLst.add(p);
/*      */       } 
/*      */     } 
/* 1836 */     if (aac008 != null && !"".equalsIgnoreCase(aac008) && aac031 == null && aae140 != null && !"".equalsIgnoreCase(aae140)) {
/* 1837 */       Query query_ac02 = sess.createQuery("from Ac02 a where  a.aac001=:aac001 and a.aac008=:aac008 and a.aae140=:aae140)");
/* 1838 */       query_ac02.setString("aae140", aae140);
/* 1839 */       query_ac02.setLong("aac001", aac001.longValue());
/* 1840 */       query_ac02.setString("aac008", aac008);
/* 1841 */       Ac02 ac02 = (Ac02)query_ac02.uniqueResult();
/* 1842 */       dto.getClass(); ArchiveregDTO.ArchiveInsurePara p = new ArchiveregDTO.ArchiveInsurePara(dto);
/* 1843 */       if (ac02 != null) {
/* 1844 */         CopyIgnoreProperty.copy(ac02, p);
/*      */       }
/* 1846 */       insureLst.add(p);
/*      */     } 
/* 1848 */     if (aac031 != null && !aac031.equalsIgnoreCase("") && aac008 == null && 
/* 1849 */       aae140 == null) {
/* 1850 */       Query query_ac20 = sess
/* 1851 */         .createQuery("from Ac20 a where a.aac001=:aac001  and a.aac031=:aac031");
/* 1852 */       query_ac20.setLong("aac001", aac001.longValue());
/* 1853 */       query_ac20.setString("aac031", aac031);
/* 1854 */       List<Ac20> ac20Lst = query_ac20.list();
/* 1855 */       for (int i = 0; i < ac20Lst.size(); i++) {
/* 1856 */         dto.getClass(); ArchiveregDTO.ArchiveInsurePara p = new ArchiveregDTO.ArchiveInsurePara(dto);
/* 1857 */         CopyIgnoreProperty.copy(ac20Lst.get(i), p);
/* 1858 */         insureLst.add(p);
/*      */       } 
/*      */     } 
/* 1861 */     if (aac001 != null && !aac001.toString().equalsIgnoreCase("") && aac008 == null && aac031 == null && aae140 == null) {
/* 1862 */       Iterator<?> iterator = sess
/* 1863 */         .createQuery(
/* 1864 */           "select distinct a.aaz159,a.aae140,a.aaz001,b.aac008,b.eac070  from Ac20Ac25 a,Ac02 b where a.aac001=" + 
/* 1865 */           aac001 + 
/* 1866 */           "  and a.aaz159=b.aaz159 and  b.aae140 in (10,11) )")
/* 1867 */         .iterate();
/* 1868 */       while (iterator.hasNext()) {
/* 1869 */         Object[] tmp = (Object[])iterator.next();
/* 1870 */         dto.getClass(); ArchiveregDTO.ArchiveInsurePara p = new ArchiveregDTO.ArchiveInsurePara(dto);
/* 1871 */         p.setAae140((String)tmp[1]);
/* 1872 */         p.setAaz159((Long)tmp[0]);
/* 1873 */         p.setAaz001((Long)tmp[2]);
/* 1874 */         p.setAac008((String)tmp[3]);
/* 1875 */         p.setEac070((String)tmp[4]);
/* 1876 */         insureLst.add(p);
/*      */       } 
/*      */     } 
/* 1879 */     if (aac001 != null && !aac001.toString().equalsIgnoreCase("") && aac008 != null && !aac008.equalsIgnoreCase("") && aac031 != null && 
/* 1880 */       !aac031.equalsIgnoreCase("") && aae140 == null) {
/* 1881 */       Iterator<?> iterator = sess
/* 1882 */         .createQuery(
/* 1883 */           "select distinct a.aaz159,a.aae140,a.aaz001,a.aic020,a.aae030,a.aaz289,a.aab033,a.aae030,a.aaz157,a.eac066,a.aac013  from Ac20 a,Ac02 b where a.aac001=" + 
/* 1884 */           aac001 + 
/* 1885 */           " and a.aac031='" + 
/* 1886 */           aac031 + 
/* 1887 */           "' and b.aac008='" + 
/* 1888 */           aac008 + 
/* 1889 */           "' and a.aac001=b.aac001 and a.aaz159=b.aaz159 and b.aae140 not in ('12','13','14') order by a.aae140 asc ")
/* 1890 */         .iterate();
/* 1891 */       while (iterator.hasNext()) {
/* 1892 */         Object[] tmp = (Object[])iterator.next();
/* 1893 */         dto.getClass(); ArchiveregDTO.ArchiveInsurePara p = new ArchiveregDTO.ArchiveInsurePara(dto);
/* 1894 */         p.setAae140((String)tmp[1]);
/* 1895 */         p.setAaz159((Long)tmp[0]);
/* 1896 */         p.setAaz001((Long)tmp[2]);
/* 1897 */         p.setAic020((Double)tmp[3]);
/* 1898 */         p.setAae030((Long)tmp[4]);
/* 1899 */         p.setAaz289((Long)tmp[5]);
/* 1900 */         p.setAab033((String)tmp[6]);
/* 1901 */         p.setAaz157((Long)tmp[7]);
/* 1902 */         p.setAae031((Long)tmp[8]);
/* 1903 */         p.setEac066((String)tmp[9]);
/* 1904 */         p.setAac013((String)tmp[10]);
/* 1905 */         insureLst.add(p);
/*      */       } 
/*      */     } 
/* 1908 */     if (aac001 != null && !aac001.toString().equalsIgnoreCase("") && aac031 == null && aae140 != null && aac008 == null) {
/*      */       
/* 1910 */       StringBuffer sql = new StringBuffer();
/* 1911 */       sql.append("select distinct a.aaz159,a.aae140,a.aaz001,a.aac031,b.aac033,a.aic020,a.aae030,a.aaz289,a.aab033,a.aaz157,a.aac013,b.eac070,a.eac066 from Ac20Ac25 a,Ac02 b  where a.aac001=" + 
/*      */           
/* 1913 */           aac001 + " and a.aaz159=b.aaz159 and a.aae140=" + aae140 + " order by a.aae140 asc ");
/* 1914 */       CommonQueryBS query = new CommonQueryBS();
/* 1915 */       query.setConnection(sess.connection());
/* 1916 */       query.setQuerySQL(sql.toString());
/* 1917 */       Vector<?> vector = query.query();
/* 1918 */       Iterator<?> iterator = vector.iterator();
/* 1919 */       while (iterator.hasNext()) {
/* 1920 */         HashMap hp = (HashMap)iterator.next();
/* 1921 */         dto.getClass(); ArchiveregDTO.ArchiveInsurePara p = new ArchiveregDTO.ArchiveInsurePara(dto);
/* 1922 */         CopyIgnoreProperty.copyHashMap(hp, p);
/* 1923 */         insureLst.add(p);
/*      */       } 
/*      */     } 
/* 1926 */     if (aac001 != null && !aac001.toString().equalsIgnoreCase("") && aac031 != null && !aac031.equalsIgnoreCase("") && aae140 != null && 
/* 1927 */       !aae140.equalsIgnoreCase("") && aac008 != null && 
/* 1928 */       !aac008.equalsIgnoreCase("")) {
/*      */       
/* 1930 */       StringBuffer sql = new StringBuffer();
/* 1931 */       sql.append("select distinct a.aaz159,a.aae140,a.aaz001,a.aac031,b.aac033,a.aic020,a.aae030,a.aaz289,a.aab033,a.aaz157,a.aac013,b.eac070,a.eac066 from Ac20Ac25 a,Ac02 b  where a.aac001=" + 
/*      */           
/* 1933 */           aac001 + "  and a.aaz159=b.aaz159 and b.aac008=" + aac008 + " and a.aac031=" + aac031 + " and a.aae140=" + aae140 + " order by a.aae140 asc ");
/* 1934 */       CommonQueryBS query = new CommonQueryBS();
/* 1935 */       query.setConnection(sess.connection());
/* 1936 */       query.setQuerySQL(sql.toString());
/* 1937 */       Vector<?> vector = query.query();
/* 1938 */       Iterator<?> iterator = vector.iterator();
/* 1939 */       while (iterator.hasNext()) {
/* 1940 */         HashMap hp = (HashMap)iterator.next();
/* 1941 */         dto.getClass(); ArchiveregDTO.ArchiveInsurePara p = new ArchiveregDTO.ArchiveInsurePara(dto);
/* 1942 */         CopyIgnoreProperty.copyHashMap(hp, p);
/* 1943 */         insureLst.add(p);
/*      */       } 
/*      */     } 
/* 1946 */     return insureLst;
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
/*      */   public Boolean checkPersonInsureStateByAppointOrgAndDate(Long aac001, String aae140, Long aaz001, Date date) throws AppException {
/* 1962 */     HBSession sess = HBUtil.getHBSession();
/*      */     
/* 1964 */     String hql = "from Ac20 a where a.aac001=:aac001 and a.aae140=:aae140 and a.aaz001=:aaz001 ";
/* 1965 */     if (date != null && !date.toString().equalsIgnoreCase("")) {
/* 1966 */       hql = String.valueOf(hql) + " and (a.eac114<=:date or a.eac114 is null) and (a.aae031>=to_number(to_char(:date,'yyyymmdd')) or (a.aae031<10000000 and a.aae031>=to_number(to_char(:date,'yyyymm'))) or a.aae031 is null) ";
/*      */     }
/* 1968 */     Query query = sess.createQuery(hql);
/* 1969 */     query.setLong("aac001", aac001.longValue());
/* 1970 */     query.setString("aae140", aae140);
/* 1971 */     query.setLong("aaz001", aaz001.longValue());
/* 1972 */     if (date != null && !date.toString().equalsIgnoreCase("")) {
/* 1973 */       query.setTime("date", date);
/*      */     }
/* 1975 */     List<Ac20> ac20Lst = query.list();
/*      */ 
/*      */     
/* 1978 */     if (ac20Lst.size() > 0)
/*      */     {
/* 1980 */       return Boolean.valueOf(true);
/*      */     }
/* 1982 */     throw new AppException("鍙備繚浜哄憳鍦ㄦ椂闂磠" + DateUtil.dateToString(date, "yyyy-MM-dd") + "}娌℃湁鍙備繚" + CodeManager.getValueByCode("AAE140", aae140));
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
/*      */   public Boolean checkAaz159IsExistOrNot(Long aaz159, Long aac001, String flag) throws AppException {
/* 2001 */     HBSession sess = HBUtil.getHBSession();
/* 2002 */     if (flag.equalsIgnoreCase("AC20")) {
/* 2003 */       Query query = sess.createQuery("from Ac20 a where a.aaz159=:aaz159");
/* 2004 */       query.setLong("aaz159", aaz159.longValue());
/* 2005 */       if (query.list().size() > 0) {
/* 2006 */         return Boolean.valueOf(true);
/*      */       }
/*      */     } 
/* 2009 */     if (flag.equalsIgnoreCase("KC53")) {
/* 2010 */       Query query = sess.createQuery("from Kc53 k where k.aaz159=:aaz159 and k.eaz026='1' and k.eae020='20'");
/* 2011 */       query.setLong("aaz159", aaz159.longValue());
/* 2012 */       List<Kc53> kc53Lst = query.list();
/* 2013 */       if (kc53Lst.size() > 0) {
/* 2014 */         return Boolean.valueOf(false);
/*      */       }
/* 2016 */       return Boolean.valueOf(true);
/*      */     } 
/*      */     
/* 2019 */     return Boolean.valueOf(true);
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
/*      */   public Long getFillChargeTime(Long aac001, String aae140) throws AppException {
/* 2031 */     HBSession sess = HBUtil.getHBSession();
/* 2032 */     List<ArchiveregDTO.ArchiveInsurePara> paraList = getPersonnelInsuranceInfo(aac001, "1", "3", aae140);
/* 2033 */     if (paraList.size() > 0) {
/* 2034 */       ArchiveregDTO.ArchiveInsurePara p = paraList.get(0);
/* 2035 */       Query query = sess.createQuery("from Ac43 a where a.aaz159=:aaz159 and a.eac002='0' and a.aae003=(select max(b.aae003) from Ac43 b where b.aaz159=:aaz159 and b.eac002='0')");
/* 2036 */       query.setLong("aaz159", p.getAaz159().longValue());
/* 2037 */       List<Ac43> ac43List = query.list();
/* 2038 */       if (ac43List.size() > 0) {
/* 2039 */         Ac43 ac43 = ac43List.get(0);
/* 2040 */         return Long.valueOf(DateUtil.addMonths(Integer.parseInt(ac43.getAae003().toString()), 1));
/*      */       } 
/* 2042 */       return Long.valueOf(DateUtil.sysDateToNum().toString().substring(0, 6));
/*      */     } 
/*      */     
/* 2045 */     return Long.valueOf(DateUtil.sysDateToNum().toString().substring(0, 6));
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
/*      */   public Long getFillChargeTimeForRetire(Long aac001, String aae140) throws AppException {
/* 2058 */     HBSession sess = HBUtil.getHBSession();
/* 2059 */     List<ArchiveregDTO.ArchiveInsurePara> paraList = null;
/* 2060 */     if (aae140.equalsIgnoreCase("20")) {
/* 2061 */       paraList = getPersonnelInsuranceInfo(aac001, "1", "4", aae140);
/*      */     }
/* 2063 */     if (aae140.equalsIgnoreCase("21") || aae140.equalsIgnoreCase("22") || aae140.equalsIgnoreCase("23")) {
/* 2064 */       paraList = getPersonnelInsuranceInfo(aac001, "1", "1", aae140);
/*      */     }
/* 2066 */     if (!aae140.equalsIgnoreCase("20") && !aae140.equalsIgnoreCase("21") && !aae140.equalsIgnoreCase("22") && !aae140.equalsIgnoreCase("23")) {
/* 2067 */       paraList = getPersonnelInsuranceInfo(aac001, "1", "3", aae140);
/*      */     }
/*      */     
/* 2070 */     if (paraList.size() > 0) {
/* 2071 */       ArchiveregDTO.ArchiveInsurePara p = paraList.get(0);
/* 2072 */       Query query = sess.createQuery("from Ac43 a where a.aaz159=:aaz159 and a.eac002='0' and a.aae003=(select max(b.aae003) from Ac43 b where b.aaz159=:aaz159 and b.eac002='0' and b.aaa115 in ('1','8','9'))");
/* 2073 */       query.setLong("aaz159", p.getAaz159().longValue());
/* 2074 */       List<Ac43> ac43List = query.list();
/* 2075 */       if (ac43List.size() > 0) {
/* 2076 */         Ac43 ac43 = ac43List.get(0);
/* 2077 */         return Long.valueOf(DateUtil.addMonths(Integer.parseInt(ac43.getAae003().toString()), 1));
/*      */       } 
/* 2079 */       return Long.valueOf(DateUtil.addMonths(Integer.parseInt(DateUtil.sysDateToNum().toString().substring(0, 6)), 1));
/*      */     } 
/*      */     
/* 2082 */     return Long.valueOf(DateUtil.addMonths(Integer.parseInt(DateUtil.sysDateToNum().toString().substring(0, 6)), 1));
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
/*      */   public Long getFirstInsureTime(Long aac001, String aae140) throws AppException {
/* 2095 */     HBSession sess = HBUtil.getHBSession();
/* 2096 */     Query query = sess.createQuery("from Ac02 a where  a.aaz159=(select max(b.aaz159) from Ac02 b where b.aac001=:aac001 and b.aae140=:aae140)");
/* 2097 */     query.setLong("aac001", aac001.longValue());
/* 2098 */     query.setString("aae140", aae140);
/* 2099 */     List<Ac02> ac02Lst = query.list();
/* 2100 */     if (ac02Lst.size() > 0) {
/* 2101 */       return ((Ac02)ac02Lst.get(0)).getAac033();
/*      */     }
/* 2103 */     return null;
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
/*      */   public List<ArchiveregDTO.ArchiveInsurePara> getPersonnelInsuranceInfo(Long aac001, String aac008, String aac031, String eac070, String aae140, Long aaz001) throws AppException {
/* 2117 */     HBSession sess = HBUtil.getHBSession();
/* 2118 */     List<ArchiveregDTO.ArchiveInsurePara> insureLst = new ArrayList<ArchiveregDTO.ArchiveInsurePara>();
/* 2119 */     ArchiveregDTO dto = new ArchiveregDTO();
/* 2120 */     Ae10 ae10 = (Ae10)sess.load(Ae10.class, aaz001);
/* 2121 */     if (aac001 != null && !aac001.toString().equalsIgnoreCase("") && aac008 != null && !aac008.equalsIgnoreCase("") && aac031 != null && 
/* 2122 */       !aac031.equalsIgnoreCase("") && aae140 == null && aaz001 != null && !aaz001.toString().equalsIgnoreCase("")) {
/* 2123 */       String hql = "select distinct a.aaz159,a.aae140,a.aaz001,a.aae180,a.aae030,a.aaz289,a.aab033,a.aaz157,a.aae031  from Ac20 a,Ac02 b where a.aac001=" + 
/* 2124 */         aac001 + 
/* 2125 */         " and a.aac031='" + 
/* 2126 */         aac031 + 
/* 2127 */         "' and b.aac008='" + 
/* 2128 */         aac008 + 
/* 2129 */         "' and a.aaz159=b.aaz159 and a.aaz157=(select max(c.aaz157) from Ac20 c where c.aaz159=a.aaz159 and c.aac031='" + aac031 + "' and c.aaz001=a.aaz001 ) and a.aaz001=" + aaz001 + " ";
/* 2130 */       if (eac070 != null && !eac070.equalsIgnoreCase("")) {
/* 2131 */         hql = String.valueOf(hql) + " and b.eac070='" + eac070 + "'";
/*      */       }
/* 2133 */       hql = String.valueOf(hql) + " order by a.aae140 asc";
/* 2134 */       Iterator<?> iterator = sess
/* 2135 */         .createQuery(hql).iterate();
/* 2136 */       while (iterator.hasNext()) {
/* 2137 */         Object[] tmp = (Object[])iterator.next();
/* 2138 */         dto.getClass(); ArchiveregDTO.ArchiveInsurePara p = new ArchiveregDTO.ArchiveInsurePara(dto);
/* 2139 */         p.setAae140((String)tmp[1]);
/* 2140 */         p.setAaz159((Long)tmp[0]);
/* 2141 */         p.setAaz001((Long)tmp[2]);
/* 2142 */         p.setAic020((Double)tmp[3]);
/* 2143 */         p.setAae030((Long)tmp[4]);
/* 2144 */         p.setAaz289((Long)tmp[5]);
/* 2145 */         p.setAab033((String)tmp[6]);
/* 2146 */         p.setAaz157((Long)tmp[7]);
/* 2147 */         p.setAae031((Long)tmp[8]);
/* 2148 */         p.setAab004(ae10.getAab004());
/* 2149 */         insureLst.add(p);
/*      */       } 
/*      */     } 
/* 2152 */     return insureLst;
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
/*      */   public List<ArchiveregDTO> getPersonnelInsuranceInfo(Long aac001, Long aaz001) throws AppException {
/* 2165 */     HBSession sess = HBUtil.getHBSession();
/*      */     
/* 2167 */     List<ArchiveregDTO> insureLst = new ArrayList<ArchiveregDTO>();
/*      */     
/* 2169 */     Query query_ac20 = sess
/* 2170 */       .createQuery("from Ac20 a where a.aac001=:aac001 and a.aaz001=:aaz001 and a.aac031 in ('1','4') order by a.aae140 asc");
/* 2171 */     query_ac20.setLong("aac001", aac001.longValue());
/* 2172 */     query_ac20.setLong("aaz001", aaz001.longValue());
/*      */     
/* 2174 */     List<Ac20> ac20Lst = query_ac20.list();
/* 2175 */     for (int i = 0; i < ac20Lst.size(); i++) {
/* 2176 */       OrgInfoPublicBS bs = new OrgInfoPublicBS();
/* 2177 */       ArchiveregDTO dto = new ArchiveregDTO();
/* 2178 */       Ac20 ac20 = ac20Lst.get(i);
/* 2179 */       dto.setAae140(ac20.getAae140());
/* 2180 */       dto.setAae030(ac20.getAae030().toString());
/* 2181 */       if (ac20.getAic020() != null) {
/* 2182 */         dto.setAae180(ac20.getAic020().toString());
/*      */       }
/* 2184 */       dto.setAaz157(ac20.getAaz157().toString());
/* 2185 */       dto.setAaz159(ac20.getAaz159().toString());
/* 2186 */       dto.setAaz289(ac20.getAaz289().toString());
/* 2187 */       dto.setAab033(ac20.getAab033());
/* 2188 */       SaveOrgInsDTO orgPubDto = bs.getInfoByAaz001(aaz001);
/* 2189 */       dto.setAab004(orgPubDto.getAab004());
/* 2190 */       dto.setAab001(orgPubDto.getAab001());
/* 2191 */       dto.setAaz001(aaz001.toString());
/* 2192 */       insureLst.add(dto);
/*      */     } 
/* 2194 */     return insureLst;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<RetireInjureTerminateDTO> getPersonInjureNeedTerminate(String sex) throws AppException {
/* 2205 */     Long aac006 = null;
/* 2206 */     if (sex != null && sex.equalsIgnoreCase("1")) {
/* 2207 */       aac006 = Long.valueOf((Long.valueOf(DateUtil.sysDateToNum().toString().substring(0, 4)).longValue() - 60L) + DateUtil.sysDateToNum().toString().substring(4, 8).toString());
/*      */     }
/* 2209 */     if (sex != null && sex.equalsIgnoreCase("2")) {
/* 2210 */       aac006 = Long.valueOf((Long.valueOf(DateUtil.sysDateToNum().toString().substring(0, 4)).longValue() - 50L) + DateUtil.sysDateToNum().toString().substring(4, 8).toString());
/*      */     }
/* 2212 */     String sql = "select distinct b.aac001,b.aac003,b.aae135,d.aab001,e.aab004,d.aaz001 from ac20 a,ac01 b,ab01 d,ae10 e  where a.aac031='1' and b.aac004='" + 
/*      */       
/* 2214 */       sex + "' and b.aac006<" + aac006 + " and a.aae140='30' " + 
/* 2215 */       "and a.aac001=b.aac001  " + 
/* 2216 */       "and a.aaz001=d.aaz001 and d.aaz001=e.aaz001 and d.aab019 not in ('20','21','22','23','30','80') " + 
/* 2217 */       "and not exists (select aac001 from ac20 where aac031 in ('1','4') and aae140 <> '30' and aac001=b.aac001) order by d.aaz001 desc ";
/* 2218 */     List<HashMap> hmLst = ArchivesCommonBS.getQueryInfoByManulSQL(sql);
/* 2219 */     List<RetireInjureTerminateDTO> retireLst = new ArrayList<RetireInjureTerminateDTO>();
/* 2220 */     for (int i = 0; i < hmLst.size(); i++) {
/* 2221 */       RetireInjureTerminateDTO dto = new RetireInjureTerminateDTO();
/* 2222 */       HashMap hp = hmLst.get(i);
/* 2223 */       CopyIgnoreProperty.copyHashMap(hp, dto);
/* 2224 */       retireLst.add(dto);
/*      */     } 
/* 2226 */     return retireLst;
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
/*      */   public ArchiveQueryDTO getMedicalTreatmentInfo(Long aac001, String medicalAccountState) throws AppException {
/* 2238 */     HBSession sess = HBUtil.getHBSession();
/* 2239 */     String hql = "from Kc51 k where k.aac001=:aac001 ";
/* 2240 */     if ("city".equalsIgnoreCase(medicalAccountState)) {
/* 2241 */       hql = String.valueOf(hql) + " and k.eae020 ='20'";
/*      */     } else {
/* 2243 */       hql = String.valueOf(hql) + " and k.eae020 in ('25','26','27')";
/*      */     } 
/* 2245 */     hql = String.valueOf(hql) + " order by k.ekz004 desc";
/* 2246 */     Query query = sess.createQuery(hql);
/* 2247 */     query.setLong("aac001", aac001.longValue());
/* 2248 */     List<Kc51> kc51Lst = query.list();
/* 2249 */     List<ArchiveQueryDTO.ArchivePersonMedicalTreatment> archivePersonMedicalTreatmentLst = new ArrayList<ArchiveQueryDTO.ArchivePersonMedicalTreatment>();
/* 2250 */     ArchiveQueryDTO dto = new ArchiveQueryDTO();
/* 2251 */     for (int i = 0; i < kc51Lst.size(); i++) {
/* 2252 */       Kc51 kc51 = kc51Lst.get(i);
/* 2253 */       dto.getClass(); ArchiveQueryDTO.ArchivePersonMedicalTreatment p = new ArchiveQueryDTO.ArchivePersonMedicalTreatment(dto);
/* 2254 */       CopyIgnoreProperty.copy(kc51, p);
/* 2255 */       archivePersonMedicalTreatmentLst.add(p);
/*      */     } 
/*      */     
/* 2258 */     HBSession sess1 = HBUtil.getHBSession();
/* 2259 */     String hql1 = "from Kc61 k where k.aac001=:aac001 and k.aae100='1'";
/* 2260 */     hql = String.valueOf(hql) + " order by k.ekz004 desc";
/* 2261 */     Query query1 = sess1.createQuery(hql1);
/* 2262 */     query1.setLong("aac001", aac001.longValue());
/* 2263 */     List<Kc61> kc61Lst = query1.list();
/* 2264 */     for (int j = 0; j < kc61Lst.size(); j++) {
/* 2265 */       Kc61 kc61 = kc61Lst.get(j);
/* 2266 */       dto.getClass(); ArchiveQueryDTO.ArchivePersonMedicalTreatment p = new ArchiveQueryDTO.ArchivePersonMedicalTreatment(dto);
/* 2267 */       CopyIgnoreProperty.copy(kc61, p);
/* 2268 */       archivePersonMedicalTreatmentLst.add(p);
/*      */     } 
/* 2270 */     dto.setArchivePersonMedicalTreatmentLst(archivePersonMedicalTreatmentLst);
/* 2271 */     return dto;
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
/*      */   public ArchiveQueryDTO getInsureCollectInfonos(Long aac001, String aae140, Long aae003beg, Long aae003end) throws AppException {
/* 2285 */     HBSession session = HBUtil.getHBSession();
/* 2286 */     List<ArchiveQueryDTO.ArchiveQueryCollectPara> ac43Lst = new ArrayList<ArchiveQueryDTO.ArchiveQueryCollectPara>();
/* 2287 */     ArchiveQueryDTO dto = new ArchiveQueryDTO();
/* 2288 */     ArchiveQueryDTO archiveQueryDTO = new ArchiveQueryDTO();
/* 2289 */     Query query = session.createQuery("Select a.aae003 from Ac43 a where a.aac001=:aac001 and a.aae140=:aae140 and a.aae017 = '0' and a.eac002 = '0' and eac003='1' and aaa115 not in ('009','039','029') order by a.aae003 ");
/* 2290 */     query.setLong("aac001", aac001.longValue());
/* 2291 */     query.setString("aae140", aae140);
/* 2292 */     List<Long> list = query.list();
/*      */ 
/*      */     
/* 2295 */     int end_month = (new SysCal()).getOpym().intValue();
/* 2296 */     while (list != null && !list.isEmpty()) {
/* 2297 */       int next_month, begin_month = ((Long)list.get(0)).intValue();
/* 2298 */       if (list.size() > 1) {
/* 2299 */         next_month = ((Long)list.get(1)).intValue();
/*      */       } else {
/* 2301 */         next_month = end_month;
/* 2302 */       }  for (int i = DateUtil.addMonths(begin_month, 1); i < next_month; i = DateUtil.addMonths(i, 1)) {
/* 2303 */         dto.getClass(); ArchiveQueryDTO.ArchiveQueryCollectPara p = new ArchiveQueryDTO.ArchiveQueryCollectPara(dto);
/* 2304 */         p.setAae003(Long.valueOf(i).toString());
/* 2305 */         p.setAae140(aae140);
/* 2306 */         ac43Lst.add(p);
/*      */       } 
/* 2308 */       list.remove(0);
/*      */     } 
/* 2310 */     archiveQueryDTO.setAc43Lst(ac43Lst);
/* 2311 */     return archiveQueryDTO;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void deleteAc43(Long aaz159) throws AppException {
/* 2321 */     HBSession sess = HBUtil.getHBSession();
/* 2322 */     List<Ac43> ac43Lst = sess.createQuery("from Ac43 t where t.aaz159=:aaz159 and t.aaa121='A90112'").setLong("aaz159", aaz159.longValue()).list();
/* 2323 */     for (int j = 0; j < ac43Lst.size(); j++) {
/* 2324 */       sess.delete(ac43Lst.get(j));
/*      */     }
/* 2326 */     sess.flush();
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
/*      */   public Ac43AccoutmgmtDTO DBaccoutAlert(Long aac001) throws AppException {
/* 2340 */     HBSession sess = HBUtil.getHBSession();
/* 2341 */     SysCal syscal = new SysCal();
/* 2342 */     Ac43AccoutmgmtDTO ac43dto = new Ac43AccoutmgmtDTO();
/* 2343 */     Query query = sess.createQuery("from Ac02 a where a.aac001=:aac001 and a.aae140='10' ");
/* 2344 */     query.setLong("aac001", aac001.longValue());
/* 2345 */     List<Ac02> ac02Lst = query.list();
/* 2346 */     if (ac02Lst != null && !ac02Lst.isEmpty()) {
/* 2347 */       Long aaz159 = ((Ac02)ac02Lst.get(0)).getAaz159();
/* 2348 */       ac43dto.setAaz159(aaz159);
/* 2349 */       ac43dto.setAae030(((Ac02)ac02Lst.get(0)).getAae030());
/* 2350 */       String sql = "With s_ac43 As( select aae003,aac001,aae140,sum(aic020) aic020,sum(aae058) aae058,aaz159,aaz157,aae078,min(aae079) aae079 from (select aae003,aac001,aae140,sum(aic020) aic020,sum(aae021 + aae023) aae058,aaz159,aaz157,aae078,aae079 from ac43  where eac002 = '0' and aae017 = '0' and aae140 = '10' and aae003<=200512 and aae003>=199801  and aac001 = " + 
/*      */         
/* 2352 */         aac001 + " and aaz159 = " + aaz159 + " and to_char(aae079, 'yyyymm') <= 200512 " + 
/* 2353 */         " and aaa115 not in ('009','029','039','010') group by aae003,aae140,aac001,aaz159,aaz157,aae078,aae079 order by aae003 ) group by aae003,aac001,aae140,aaz159,aaz157,aae078 ) " + 
/* 2354 */         " select aae003,aac001,aae140,aic020,(aic020*0.11-aae058) aae021,aaz159,aaz157,aae078,aae079 from s_ac43 where trunc(aae058/aic020,2)<0.11 and aae058!=0 ";
/*      */       
/* 2356 */       List<HashMap> hmLst = ArchivesCommonBS.getQueryInfoByManulSQL(sql);
/* 2357 */       List<Ac43AccoutmgmtDTO> retireLst = new ArrayList<Ac43AccoutmgmtDTO>();
/* 2358 */       for (int i = 0; i < hmLst.size(); i++) {
/* 2359 */         Ac43AccoutmgmtDTO dto = new Ac43AccoutmgmtDTO();
/* 2360 */         HashMap hp = hmLst.get(i);
/* 2361 */         CopyIgnoreProperty.copyHashMap(hp, dto);
/* 2362 */         retireLst.add(dto);
/*      */       } 
/*      */       
/* 2365 */       if (retireLst != null && !retireLst.isEmpty()) {
/* 2366 */         for (int j = 0; j < retireLst.size(); j++) {
/* 2367 */           Ac43 ac43Dto = new Ac43();
/* 2368 */           ac43Dto.setAaz223(Long.valueOf(HBUtil.getSequence("SQ_AAZ223")));
/* 2369 */           ac43Dto.setEaz058(Long.valueOf(0L));
/* 2370 */           ac43Dto.setEaz035(Long.valueOf(0L));
/* 2371 */           ac43Dto.setAae002(syscal.getOpym());
/* 2372 */           ac43Dto.setAae003(((Ac43AccoutmgmtDTO)retireLst.get(j)).getAae003());
/* 2373 */           ac43Dto.setAaa115("83");
/* 2374 */           ac43Dto.setAab033("0");
/* 2375 */           ac43Dto.setAac001(aac001);
/* 2376 */           ac43Dto.setAaz001(Long.valueOf(0L));
/* 2377 */           ac43Dto.setAae140(((Ac43AccoutmgmtDTO)retireLst.get(j)).getAae140());
/* 2378 */           ac43Dto.setEac002("0");
/* 2379 */           ac43Dto.setEac003(Long.valueOf(0L));
/* 2380 */           ac43Dto.setAic020(Double.valueOf(0.0D));
/* 2381 */           ac43Dto.setAae020(Double.valueOf(0.0D));
/* 2382 */           ac43Dto.setAae021(((Ac43AccoutmgmtDTO)retireLst.get(j)).getAae021());
/* 2383 */           ac43Dto.setAae022(Double.valueOf(0.0D));
/* 2384 */           ac43Dto.setAae023(Double.valueOf(0.0D));
/* 2385 */           ac43Dto.setAae024(Double.valueOf(0.0D));
/* 2386 */           ac43Dto.setAae025(Double.valueOf(0.0D));
/* 2387 */           ac43Dto.setAae026(Double.valueOf(0.0D));
/* 2388 */           ac43Dto.setAae027(Double.valueOf(0.0D));
/* 2389 */           ac43Dto.setAae028(Double.valueOf(0.0D));
/* 2390 */           ac43Dto.setAae029(Double.valueOf(0.0D));
/* 2391 */           ac43Dto.setAae058(((Ac43AccoutmgmtDTO)retireLst.get(j)).getAae021());
/* 2392 */           ac43Dto.setAaz159(((Ac43AccoutmgmtDTO)retireLst.get(j)).getAaz159());
/* 2393 */           ac43Dto.setAaz157(((Ac43AccoutmgmtDTO)retireLst.get(j)).getAaz157());
/* 2394 */           ac43Dto.setAaz289(Long.valueOf(0L));
/* 2395 */           ac43Dto.setAae017("0");
/* 2396 */           ac43Dto.setEzd001("10");
/* 2397 */           ac43Dto.setAaz308(Long.valueOf(0L));
/* 2398 */           ac43Dto.setAae078(((Ac43AccoutmgmtDTO)retireLst.get(j)).getAae078());
/* 2399 */           if (!((Ac43AccoutmgmtDTO)retireLst.get(j)).getAae078().equalsIgnoreCase("0")) {
/*      */             
/* 2401 */             ac43Dto.setAae079(((Ac43AccoutmgmtDTO)retireLst.get(j)).getAae079());
/*      */           } else {
/* 2403 */             ac43Dto.setAae079(null);
/*      */           } 
/* 2405 */           ac43Dto.setAaa121("A90112");
/* 2406 */           sess.save(ac43Dto);
/*      */         } 
/*      */         
/* 2409 */         sess.flush();
/*      */         
/* 2411 */         return ac43dto;
/*      */       } 
/*      */       
/* 2414 */       return null;
/*      */     } 
/*      */     
/* 2417 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<UnitInsureDTO> getAbnormalInsure(Long aac001) throws AppException {
/* 2424 */     HBSession session = HBUtil.getHBSession();
/* 2425 */     String aab001 = null;
/* 2426 */     Query qu = session.createQuery("select a from Ab01 a,Ac20ac25 b where a.aaz001=b.aaz001 and b.aae140='20' and b.aac031='1' and b.aac001=:aac001");
/* 2427 */     qu.setLong("aac001", aac001.longValue());
/* 2428 */     if (qu.list().isEmpty()) {
/* 2429 */       return null;
/*      */     }
/* 2431 */     Ab01 ab01 = qu.list().get(0);
/* 2432 */     aab001 = ab01.getAab001();
/*      */     
/* 2434 */     CommonQueryBS query = new CommonQueryBS();
/* 2435 */     query.setConnection(session.connection());
/* 2436 */     List<UnitInsureDTO> list = new ArrayList<UnitInsureDTO>();
/* 2437 */     String sql = "select a.aab001,a.aab004,a.aae035,a.aae160,a.aae036,a.aae161,a.aae011,a.aae012,aae014,aae015 from kk05 a";
/* 2438 */     if (aab001 != null) {
/* 2439 */       sql = String.valueOf(sql) + " where a.aab001='" + aab001 + "'";
/*      */     }
/* 2441 */     query.setQuerySQL(sql);
/* 2442 */     Vector<?> vector = query.query();
/* 2443 */     Iterator<?> iterator = vector.iterator();
/* 2444 */     while (iterator.hasNext()) {
/* 2445 */       HashMap map = (HashMap)iterator.next();
/* 2446 */       UnitInsureDTO dto = new UnitInsureDTO();
/* 2447 */       CopyIgnoreProperty.copyHashMap(map, dto);
/* 2448 */       list.add(dto);
/*      */     } 
/* 2450 */     return list;
/*      */   }
/*      */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\archivesbuild\bs\PersonnelInsuranceBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
