/*      */ package WEB.com.insigma.siis.local.business.fundcollect.bs;
/*      */ 
/*      */ import com.insigma.odin.framework.AppException;
/*      */ import com.insigma.odin.framework.comm.CodeManager;
/*      */ import com.insigma.odin.framework.persistence.HBSession;
/*      */ import com.insigma.odin.framework.persistence.HBUtil;
/*      */ import com.insigma.odin.framework.util.DateUtil;
/*      */ import com.insigma.siis.local.business.accountmanage.bs.StatAccountMaintainDTO;
/*      */ import com.insigma.siis.local.business.accountmanage.entity.Ic02;
/*      */ import com.insigma.siis.local.business.accountmanage.entity.Ic12;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.Ab02DataDTO;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.CutInsureDTO;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PeopleInsuranceDTO;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonInsuranceDTO;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ShuXingAlterBS;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20ac25;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ae52;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.AlertRetireEbentBS;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.CutInsureEventBS;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.OrgAccountDTO;
/*      */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.RetirePersonnelAccountDTO;
/*      */ import com.insigma.siis.local.business.archivesmgmt.comm.entity.VAc02;
/*      */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*      */ import com.insigma.siis.local.business.fundcollect.bs.CollectArrearageDTO;
/*      */ import com.insigma.siis.local.module.insuredmgmt.insurereg.CheckAae140DTO;
/*      */ import com.insigma.siis.local.module.insuredmgmt.terminatereg.CutInsureVS;
/*      */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*      */ import com.insigma.siis.local.util.FourParameter;
/*      */ import com.insigma.siis.local.util.KeyAndValueDTO;
/*      */ import com.insigma.siis.local.util.SysCal;
/*      */ import com.insigma.siis.local.util.ThreeParameter;
/*      */ import java.util.ArrayList;
/*      */ import java.util.HashMap;
/*      */ import java.util.Iterator;
/*      */ import java.util.List;
/*      */ import java.util.Vector;
/*      */ import org.hibernate.Query;
/*      */ import org.hibernate.SQLQuery;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class PersonnelCollectBS
/*      */ {
/*      */   public Boolean checkPersonInsureStateByAppointOrgAndDate(Long aac001, String aae140, Long aaz001, Long date) throws AppException {
/*   54 */     HBSession session = HBUtil.getHBSession();
/*   55 */     Query query = session.createQuery("from Ac20ac25 a where a.aac001 =:aac001 and a.aae140 =:aae140 and a.aaz001 =:aaz001 and ((case when length(a.aae030)<8 then to_number(substr(a.aae030,1,6)||'01')  else a.aae030  end)<:date and (a.aae031>=:date or a.aae031 is null))");
/*   56 */     query.setLong("aac001", aac001.longValue());
/*   57 */     query.setString("aae140", aae140);
/*   58 */     query.setLong("aaz001", aaz001.longValue());
/*   59 */     query.setLong("date", date.longValue());
/*   60 */     List<Ac20ac25> list = query.list();
/*   61 */     if (list != null && list.size() > 0)
/*   62 */       return Boolean.valueOf(true); 
/*   63 */     return Boolean.valueOf(false);
/*      */   }
/*      */ 
/*      */   
/*      */   public List<Ac02> checkPersonNowInsuredStatus(Long aac001, String aae140, String aac008) throws AppException {
/*   68 */     HBSession session = HBUtil.getHBSession();
/*   69 */     Query query = null;
/*   70 */     List<Ac02> list = null;
/*   71 */     if (aac008 != null && !aac008.equals("")) {
/*   72 */       query = session.createQuery("from Ac02 where aac001 =:aac001 and aae140 =:aae140 and aac008 =:aac008");
/*   73 */       query.setLong("aac001", aac001.longValue());
/*   74 */       query.setString("aae140", aae140);
/*   75 */       query.setString("aac008", aac008);
/*   76 */       list = query.list();
/*      */     } else {
/*   78 */       query = session.createQuery("from Ac02 where aac001 =:aac001 and aae140 =:aae140");
/*   79 */       query.setLong("aac001", aac001.longValue());
/*   80 */       query.setString("aae140", aae140);
/*   81 */       list = query.list();
/*      */     } 
/*   83 */     return list;
/*      */   }
/*      */ 
/*      */   
/*      */   public List<VAc02> checkPersonFullInsuredStatus(Long aac001, String aae140, String aac008) throws AppException {
/*   88 */     HBSession session = HBUtil.getHBSession();
/*   89 */     Query query = null;
/*   90 */     List<VAc02> list = null;
/*   91 */     if (aac008 != null && !aac008.equals("")) {
/*   92 */       query = session.createQuery("from VAc02 where id.aac001 =:aac001 and id.aae140 =:aae140 and id.aac008 =:aac008 order by id.aae030 desc");
/*   93 */       query.setLong("aac001", aac001.longValue());
/*   94 */       query.setString("aae140", aae140);
/*   95 */       query.setString("aac008", aac008);
/*   96 */       list = query.list();
/*      */     } else {
/*   98 */       query = session.createQuery("from VAc02 where id.aac001 =:aac001 and id.aae140 =:aae140 order by id.aae030 desc");
/*   99 */       query.setLong("aac001", aac001.longValue());
/*  100 */       query.setString("aae140", aae140);
/*  101 */       list = query.list();
/*      */     } 
/*  103 */     return list;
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
/*      */   public static List<OrgAccountDTO> getBankAccountInfo(Long aaz001, String aaa082) throws AppException {
/*  116 */     HBSession sess = HBUtil.getHBSession();
/*  117 */     Query query = sess.createQuery("from Ae52 a where a.aaz001=:aaz001 and a.aaa082=:aaa082 order by a.aaz311 desc");
/*  118 */     query.setLong("aaz001", aaz001.longValue());
/*  119 */     query.setString("aaa082", aaa082);
/*  120 */     List<Ae52> ae52Lst = query.list();
/*  121 */     List<OrgAccountDTO> BankLst = new ArrayList<OrgAccountDTO>();
/*  122 */     for (int i = 0; i < ae52Lst.size(); i++) {
/*  123 */       Ae52 ae52 = ae52Lst.get(i);
/*  124 */       OrgAccountDTO dto = new OrgAccountDTO();
/*  125 */       CopyIgnoreProperty.copy(ae52, dto);
/*  126 */       BankLst.add(dto);
/*      */     } 
/*  128 */     return BankLst;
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
/*      */   public List<CollectArrearageDTO> getCollectArrearage(long aac001, String aae140) throws AppException {
/*  142 */     HBSession session = HBUtil.getHBSession();
/*  143 */     CommonQueryBS query = new CommonQueryBS();
/*  144 */     query.setConnection(session.connection());
/*  145 */     String sql = "select a.aac001,a.aaz159,a.aae140,a.aae003,a.eac003,a.aic020,a.aae058,a.aae020,a.aae022 from Ac43 a where a.aaz001>0 and  a.aac001=" + aac001 + " and a.aae140 ='" + aae140 + "'" + " and a.eac002='0' and a.aae078='0' and a.aae017='0' order by a.aae140 desc, a.aae003 desc";
/*  146 */     query.setQuerySQL(sql);
/*  147 */     Vector<?> vector = query.query();
/*  148 */     Iterator<?> iterator = vector.iterator();
/*  149 */     List<CollectArrearageDTO> ac43lst = new ArrayList<CollectArrearageDTO>();
/*  150 */     if (iterator.hasNext()) {
/*  151 */       while (iterator.hasNext()) {
/*  152 */         CollectArrearageDTO ac43dto = new CollectArrearageDTO();
/*  153 */         HashMap tmp = (HashMap)iterator.next();
/*  154 */         CopyIgnoreProperty.copyHashMap(tmp, ac43dto);
/*  155 */         ac43dto.setYear(ac43dto.getAae003().toString().substring(0, 4));
/*  156 */         ac43lst.add(ac43dto);
/*      */       } 
/*      */     }
/*  159 */     return ac43lst;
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
/*      */   public List<CollectArrearageDTO> getCollect(long aac001, String aae140) throws AppException {
/*  173 */     HBSession session = HBUtil.getHBSession();
/*  174 */     CommonQueryBS query = new CommonQueryBS();
/*  175 */     query.setConnection(session.connection());
/*  176 */     String sql = "select a.aac001,a.aaz159,a.aae140,a.aae003,a.eac003,a.aic020,a.aae058,a.aae020,a.aae022 from Ac43 a where a.aaz001>0 and  a.aac001=" + aac001 + " and a.aae140 ='" + aae140 + "'" + " and a.eac002='0' and a.aae017='0' order by a.aae140 desc, a.aae003 desc";
/*  177 */     query.setQuerySQL(sql);
/*  178 */     Vector<?> vector = query.query();
/*  179 */     Iterator<?> iterator = vector.iterator();
/*  180 */     List<CollectArrearageDTO> ac43lst = new ArrayList<CollectArrearageDTO>();
/*  181 */     if (iterator.hasNext()) {
/*  182 */       while (iterator.hasNext()) {
/*  183 */         CollectArrearageDTO ac43dto = new CollectArrearageDTO();
/*  184 */         HashMap tmp = (HashMap)iterator.next();
/*  185 */         CopyIgnoreProperty.copyHashMap(tmp, ac43dto);
/*  186 */         ac43dto.setYear(ac43dto.getAae003().toString().substring(0, 4));
/*  187 */         ac43lst.add(ac43dto);
/*      */       } 
/*      */     }
/*  190 */     return ac43lst;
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
/*      */   public boolean checkCollectIsSequential(long aac001, String aae140, int lastmonth, int monthsNum) throws AppException {
/*  204 */     HBSession session = HBUtil.getHBSession();
/*  205 */     int count = 0;
/*  206 */     String time = "";
/*  207 */     int startmonth = DateUtil.addMonths(lastmonth, -monthsNum);
/*  208 */     CommonQueryBS query = new CommonQueryBS();
/*  209 */     query.setConnection(session.connection());
/*  210 */     StringBuffer buffer = new StringBuffer();
/*  211 */     buffer.append("select aae003 from ac43 where aaz001>0 and aac001=");
/*  212 */     buffer.append(aac001);
/*  213 */     buffer.append(" and aae140='");
/*  214 */     buffer.append(aae140);
/*  215 */     buffer.append("' and eac002='0' ");
/*  216 */     buffer.append(" and aae017<>'1' ");
/*  217 */     buffer.append(" and aae078 <>'0' ");
/*  218 */     buffer.append(" and aae003>");
/*  219 */     buffer.append(startmonth);
/*  220 */     buffer.append(" and aae003<=");
/*  221 */     buffer.append(lastmonth);
/*  222 */     buffer.append("  and aaa115 not in('2','6')");
/*  223 */     query.setQuerySQL(buffer.toString());
/*  224 */     Vector<?> vector = query.query();
/*  225 */     Iterator<?> iterator = vector.iterator();
/*  226 */     if (iterator.hasNext()) {
/*  227 */       while (iterator.hasNext()) {
/*  228 */         HashMap tmp = (HashMap)iterator.next();
/*  229 */         if (tmp.containsKey("aae003")) {
/*  230 */           if (time == "") {
/*  231 */             time = tmp.get("aae003").toString(); continue;
/*      */           } 
/*  233 */           time = String.valueOf(time) + "," + tmp.get("aae003").toString();
/*      */         } 
/*      */       } 
/*      */     } else {
/*      */       
/*  238 */       return false;
/*  239 */     }  int j = DateUtil.addMonths(startmonth, 1);
/*  240 */     for (int checkmonth = DateUtil.addMonths(startmonth, 1); checkmonth <= lastmonth; checkmonth = DateUtil.addMonths(checkmonth, 1)) {
/*  241 */       if (DateUtil.addMonths(j, 1) < checkmonth) {
/*  242 */         count = 0;
/*      */       }
/*  244 */       if (!time.contains((new StringBuilder(String.valueOf(checkmonth))).toString())) {
/*  245 */         j = checkmonth;
/*  246 */         if ("20".equalsIgnoreCase(aae140)) {
/*  247 */           count++;
/*  248 */           if (count > 3)
/*  249 */             return false; 
/*      */         } else {
/*  251 */           return false;
/*      */         } 
/*      */       } 
/*  254 */     }  return true;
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
/*      */   public boolean checkCollectIsSequential(long aac001, String aae140, Long aaz001, int lastmonth, int monthsNum) throws AppException {
/*  271 */     HBSession session = HBUtil.getHBSession();
/*  272 */     int count = 0;
/*  273 */     String time = "";
/*  274 */     int startmonth = DateUtil.addMonths(lastmonth, -monthsNum);
/*  275 */     CommonQueryBS query = new CommonQueryBS();
/*  276 */     query.setConnection(session.connection());
/*  277 */     StringBuffer buffer = new StringBuffer();
/*  278 */     buffer.append("select aae003 from ac43 where aaz001=");
/*  279 */     buffer.append(aaz001);
/*  280 */     buffer.append(" and aac001=");
/*  281 */     buffer.append(aac001);
/*  282 */     buffer.append(" and aae140='");
/*  283 */     buffer.append(aae140);
/*  284 */     buffer.append("' and eac002='0' ");
/*  285 */     buffer.append(" and aae017<>'1' ");
/*  286 */     buffer.append(" and aae078 <>'0' ");
/*  287 */     buffer.append(" and aae003>");
/*  288 */     buffer.append(startmonth);
/*  289 */     buffer.append(" and aae003<=");
/*  290 */     buffer.append(lastmonth);
/*  291 */     buffer.append("  and aaa115 not in('2','6')");
/*  292 */     query.setQuerySQL(buffer.toString());
/*  293 */     Vector<?> vector = query.query();
/*  294 */     Iterator<?> iterator = vector.iterator();
/*  295 */     if (iterator.hasNext()) {
/*  296 */       while (iterator.hasNext()) {
/*  297 */         HashMap tmp = (HashMap)iterator.next();
/*  298 */         if (tmp.containsKey("aae003")) {
/*  299 */           if (time == "") {
/*  300 */             time = tmp.get("aae003").toString(); continue;
/*      */           } 
/*  302 */           time = String.valueOf(time) + "," + tmp.get("aae003").toString();
/*      */         } 
/*      */       } 
/*      */     } else {
/*  306 */       return false;
/*  307 */     }  int j = DateUtil.addMonths(startmonth, 1);
/*  308 */     for (int checkmonth = DateUtil.addMonths(startmonth, 1); checkmonth <= lastmonth; checkmonth = DateUtil.addMonths(checkmonth, 1)) {
/*  309 */       if (DateUtil.addMonths(j, 1) < checkmonth)
/*  310 */         count = 0; 
/*  311 */       if (!time.contains((new StringBuilder(String.valueOf(checkmonth))).toString())) {
/*  312 */         j = checkmonth;
/*  313 */         if ("20".equalsIgnoreCase(aae140)) {
/*  314 */           count++;
/*  315 */           if (count > 3)
/*  316 */             return false; 
/*      */         } else {
/*  318 */           return false;
/*      */         } 
/*      */       } 
/*  321 */     }  return true;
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
/*      */   public Double getAveragePay(Long aac001, String aae140, int endMonth, int months) throws AppException {
/*  336 */     int beginMonth = DateUtil.addMonths(endMonth, -months);
/*  337 */     HBSession session = HBUtil.getHBSession();
/*  338 */     CommonQueryBS query = new CommonQueryBS();
/*  339 */     query.setConnection(session.connection());
/*  340 */     aae140 = aae140.replaceAll("'", "'");
/*  341 */     String sql = "select nvl(sum(a.EAC003),0) as eac003 ,nvl(sum(a.AIC020),0) as aic020 from Ac43 a where a.aaz001>0 and a.aac001=" + aac001 + " and a.aae140 ='" + aae140 + "'" + " and a.aae003 > " + beginMonth + " and a.aae003 <= " + endMonth + " and a.aae078<>'0' and a.aae017='0' and a.eac002='0'";
/*  342 */     query.setQuerySQL(sql);
/*  343 */     Vector<?> vector = query.query();
/*  344 */     Iterator<?> iterator = vector.iterator();
/*  345 */     if (iterator.hasNext()) {
/*  346 */       HashMap tmp = (HashMap)iterator.next();
/*  347 */       Long eac003 = Long.valueOf(tmp.get("eac003").toString());
/*  348 */       if (eac003.intValue() == 0) {
/*  349 */         return Double.valueOf(0.0D);
/*      */       }
/*  351 */       Double aic020 = Double.valueOf(tmp.get("aic020").toString());
/*  352 */       return Double.valueOf(aic020.doubleValue() / eac003.longValue());
/*      */     } 
/*      */     
/*  355 */     return Double.valueOf(0.0D);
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
/*      */   public Double getAveragePay(Long aac001, String aae140, Long aaz001, int endMonth, int months) throws AppException {
/*  369 */     int beginMonth = DateUtil.addMonths(endMonth, -months);
/*  370 */     HBSession session = HBUtil.getHBSession();
/*  371 */     CommonQueryBS query = new CommonQueryBS();
/*  372 */     query.setConnection(session.connection());
/*  373 */     String sql = "select nvl(sum(a.EAC003),0) as eac003 ,nvl(sum(a.aic020),0) as aic020 from Ac43 a where  a.aac001=" + aac001 + " and a.aae140 ='" + aae140 + "'" + " and a.aaz001=" + aaz001 + " and a.aae003 > " + beginMonth + " and a.aae003 <= " + endMonth + " and a.aae078<>'0' and a.aae017='0' and a.eac002='0'";
/*  374 */     query.setQuerySQL(sql);
/*  375 */     Vector<?> vector = query.query();
/*  376 */     Iterator<?> iterator = vector.iterator();
/*  377 */     if (iterator.hasNext()) {
/*  378 */       HashMap tmp = (HashMap)iterator.next();
/*  379 */       Long eac003 = Long.valueOf(tmp.get("eac003").toString());
/*  380 */       if (eac003.intValue() == 0) {
/*  381 */         return Double.valueOf(0.0D);
/*      */       }
/*  383 */       Double aic020 = Double.valueOf(tmp.get("aic020").toString());
/*  384 */       return Double.valueOf(aic020.doubleValue() / eac003.longValue());
/*      */     } 
/*      */     
/*  387 */     return Double.valueOf(0.0D);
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
/*      */   public double getSomePayFee(Long aac001, Long aae003) throws AppException {
/*  402 */     HBSession session = HBUtil.getHBSession();
/*  403 */     CommonQueryBS query = new CommonQueryBS();
/*  404 */     query.setConnection(session.connection());
/*  405 */     StringBuffer buffer = new StringBuffer();
/*  406 */     if (aac001 == null)
/*  407 */       throw new AppException("浜哄憳ID涓嶈兘涓虹┖"); 
/*  408 */     if (aae003 == null)
/*  409 */       throw new AppException("瀵瑰簲璐规鎵€灞炴湡涓嶈兘涓虹┖"); 
/*  410 */     buffer.append("select nvl(sum(a.aic020),0) aic020 from Ac43 a where a.aaz001>0 and a.aac001=" + aac001 + " and a.aae003=" + aae003 + " and aae140 in('10','11')");
/*  411 */     double sum = 0.0D;
/*  412 */     query.setQuerySQL(buffer.toString());
/*  413 */     Vector<?> vector = query.query();
/*  414 */     Iterator<?> iterator = vector.iterator();
/*  415 */     if (iterator.hasNext()) {
/*  416 */       while (iterator.hasNext()) {
/*  417 */         HashMap tmp = (HashMap)iterator.next();
/*  418 */         sum = Double.valueOf(tmp.get("aic020").toString()).doubleValue();
/*      */       } 
/*      */     }
/*  421 */     return sum;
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
/*      */   public KeyAndValueDTO<Long, String> getPersonPaymentMonth(Long aaz159, String aac008, String aae140) throws AppException {
/*  435 */     String aae140_temp = aae140;
/*  436 */     long sum = 0L;
/*  437 */     HBSession session = HBUtil.getHBSession();
/*  438 */     Ac02 ac02 = null;
/*  439 */     Query query = session.createQuery("from Ac02 where aaz159=:aaz159 and aac008=:aac008");
/*  440 */     query.setLong("aaz159", aaz159.longValue());
/*  441 */     query.setString("aac008", aac008);
/*  442 */     if (query.list() == null || query.list().size() < 1)
/*  443 */       throw new AppException("鏈壘鍒颁汉鍛樺弬淇濅俊鎭紒"); 
/*  444 */     ac02 = query.list().get(0);
/*  445 */     if ("20".equals(aae140)) {
/*  446 */       aae140_temp = "10";
/*  447 */       query = session.createQuery("from Ac02 where aac001=:aac001 and aae140=:aae140 and aac008=:aac008");
/*  448 */       query.setLong("aac001", ac02.getAac001().longValue());
/*  449 */       query.setString("aae140", aae140_temp);
/*  450 */       query.setString("aac008", aac008);
/*  451 */       if (query.list() == null || query.list().size() < 1) {
/*  452 */         aae140_temp = "11";
/*  453 */         query = session.createQuery("from Ac02 where aac001=:aac001 and aae140=:aae140 and aac008=:aac008");
/*  454 */         query.setLong("aac001", ac02.getAac001().longValue());
/*  455 */         query.setString("aae140", aae140_temp);
/*  456 */         query.setString("aac008", aac008);
/*  457 */         if (query.list() == null || query.list().size() < 1)
/*  458 */           return new KeyAndValueDTO(Long.valueOf(0L), "鏈壘鍒颁汉鍛樺吇鑰佷俊鎭紒"); 
/*  459 */         ac02 = query.list().get(0);
/*      */       } else {
/*  461 */         ac02 = query.list().get(0);
/*      */       } 
/*      */     } 
/*      */     
/*  465 */     StringBuffer sql = new StringBuffer();
/*  466 */     sql.append("select nvl(sum(a.eac003),0) sum from Ac43 a where aaz159=" + ac02.getAaz159() + " and eac002 = '0' and aae017='0' and aae078<>'0'");
/*  467 */     CommonQueryBS query1 = new CommonQueryBS();
/*  468 */     query1.setConnection(session.connection());
/*  469 */     query1.setQuerySQL(sql.toString());
/*  470 */     Vector<?> vector = query1.query();
/*  471 */     Iterator<?> iterator = vector.iterator();
/*  472 */     while (iterator.hasNext()) {
/*  473 */       HashMap tmp = (HashMap)iterator.next();
/*  474 */       sum = Long.valueOf(tmp.get("sum").toString()).longValue();
/*      */     } 
/*  476 */     if (sum != 0L)
/*  477 */       sum += sum; 
/*  478 */     if (ac02.getAic001() == null) {
/*  479 */       ac02.setAic001(Long.valueOf(0L));
/*      */     }
/*  481 */     sum += ac02.getAic001().longValue();
/*  482 */     if ("20".equals(aae140)) {
/*  483 */       query = session.createQuery("select nvl(sum(a.eac003),0) from Ac43 a,Ab10 b Where a.eaz058 = b.eaz058 and a.aaz159=:aaz159  and a.eac002 = '0' and a.aae017='0' and a.aae078<>'0' And b.aaa121=:aaa121");
/*  484 */       query.setLong("aaz159", aaz159.longValue());
/*  485 */       query.setString("aaa121", "A20033");
/*  486 */       Object obj = query.uniqueResult();
/*  487 */       if (obj != null && obj != "" && !"".equals(obj))
/*  488 */         sum += Long.valueOf(obj.toString()).longValue(); 
/*      */     } 
/*  490 */     return new KeyAndValueDTO(Long.valueOf(sum), "");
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
/*      */   public ThreeParameter<Long, Long, String> getPersonPaymentMonths(Long aaz159, String aac008, String aae140) throws AppException {
/*  503 */     String aae140_temp = aae140;
/*  504 */     long sum = 0L;
/*  505 */     long tong = 0L;
/*  506 */     HBSession session = HBUtil.getHBSession();
/*  507 */     Ac02 ac02 = null;
/*  508 */     Query query = session.createQuery("select a from Ac02 a where a.aaz159=:aaz159 and a.aac008=:aac008");
/*  509 */     query.setLong("aaz159", aaz159.longValue());
/*  510 */     query.setString("aac008", aac008);
/*  511 */     if (query.list() == null || query.list().size() < 1)
/*  512 */       throw new AppException("鏈壘鍒颁汉鍛樺弬淇濅俊鎭紒"); 
/*  513 */     ac02 = query.list().get(0);
/*  514 */     if ("20".equals(aae140)) {
/*  515 */       aae140_temp = "10";
/*  516 */       query = session.createQuery("from Ac02 where aac001=:aac001 and aae140=:aae140 and aac008=:aac008");
/*  517 */       query.setLong("aac001", ac02.getAac001().longValue());
/*  518 */       query.setString("aae140", aae140_temp);
/*  519 */       query.setString("aac008", aac008);
/*  520 */       if (query.list() == null || query.list().size() < 1) {
/*  521 */         aae140_temp = "11";
/*  522 */         query = session.createQuery("from Ac02 where aac001=:aac001 and aae140=:aae140 and aac008=:aac008");
/*  523 */         query.setLong("aac001", ac02.getAac001().longValue());
/*  524 */         query.setString("aae140", aae140_temp);
/*  525 */         query.setString("aac008", aac008);
/*  526 */         if (query.list() == null || query.list().size() < 1)
/*  527 */           return new ThreeParameter(Long.valueOf(0L), Long.valueOf(0L), "鏈壘鍒颁汉鍛樺吇鑰佷俊鎭紒"); 
/*  528 */         ac02 = query.list().get(0);
/*      */       } else {
/*  530 */         ac02 = query.list().get(0);
/*      */       } 
/*  532 */     }  CommonQueryBS query2 = new CommonQueryBS();
/*  533 */     query2.setConnection(session.connection());
/*  534 */     query2.setQuerySQL("select nvl(sum(aic079),0) as aic079 from Ica5 where aac001=" + ac02.getAac001() + " and aae140='" + ac02.getAae140() + "'  and aae001<1998");
/*  535 */     Vector<?> vector1 = query2.query();
/*  536 */     Iterator<?> iterator1 = vector1.iterator();
/*  537 */     while (iterator1.hasNext()) {
/*  538 */       HashMap tmp = (HashMap)iterator1.next();
/*  539 */       tong = Long.valueOf(tmp.get("aic079").toString()).longValue();
/*      */     } 
/*  541 */     StringBuffer sql = new StringBuffer();
/*  542 */     sql.append("select nvl(sum(a.eac003),0) sum from Ac43 a where a.aaz159=" + ac02.getAaz159() + " and a.eac002 = '0' and a.aae017='0' and a.aae078<>'0'");
/*  543 */     CommonQueryBS query1 = new CommonQueryBS();
/*  544 */     query1.setConnection(session.connection());
/*  545 */     query1.setQuerySQL(sql.toString());
/*  546 */     Vector<?> vector = query1.query();
/*  547 */     Iterator<?> iterator = vector.iterator();
/*  548 */     while (iterator.hasNext()) {
/*  549 */       HashMap tmp = (HashMap)iterator.next();
/*  550 */       sum = Long.valueOf(tmp.get("sum").toString()).longValue();
/*      */     } 
/*  552 */     if (ac02.getAic001() == null) {
/*  553 */       ac02.setAic001(Long.valueOf(0L));
/*      */     }
/*      */     
/*  556 */     long mrdz = 0L;
/*  557 */     String sql3 = "select nvl(sum(b.eac003), 0) mrdz  from Ac43 b where b.aaz159 = " + aaz159 + " and b.eac002 = '0' and b.aae017 = '0'  and b.aae078 = '0'  and b.aae003 =(SELECT MAX(AAE003) FROM AC43 WHERE AAE140=20 AND AAC001=B.AAC001)";
/*  558 */     CommonQueryBS query3 = new CommonQueryBS();
/*  559 */     query3.setConnection(session.connection());
/*  560 */     query3.setQuerySQL(sql3.toString());
/*  561 */     Vector<?> vector3 = query3.query();
/*  562 */     Iterator<?> iterator3 = vector3.iterator();
/*  563 */     while (iterator3.hasNext()) {
/*  564 */       HashMap tmp = (HashMap)iterator3.next();
/*  565 */       mrdz = Long.valueOf(tmp.get("mrdz").toString()).longValue();
/*      */     } 
/*      */     
/*  568 */     sum += mrdz;
/*  569 */     return new ThreeParameter(Long.valueOf(ac02.getAic001().longValue() + tong), Long.valueOf(sum), "");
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
/*      */   public FourParameter<Long, Long, Long, String> getPersonPaymentMonthTong(Long aaz159, String aac008, String aae140) throws AppException {
/*  582 */     String aae140_temp = aae140;
/*  583 */     long sum = 0L;
/*  584 */     long tong = 0L;
/*  585 */     HBSession session = HBUtil.getHBSession();
/*  586 */     Ac02 ac02 = null;
/*  587 */     Query query = session.createQuery("select a from Ac02 a where a.aaz159=:aaz159 and a.aac008=:aac008");
/*  588 */     query.setLong("aaz159", aaz159.longValue());
/*  589 */     query.setString("aac008", aac008);
/*  590 */     if (query.list() == null || query.list().size() < 1)
/*  591 */       throw new AppException("鏈壘鍒颁汉鍛樺弬淇濅俊鎭紒"); 
/*  592 */     ac02 = query.list().get(0);
/*  593 */     if ("20".equals(aae140)) {
/*  594 */       aae140_temp = "10";
/*  595 */       query = session.createQuery("from Ac02 where aac001=:aac001 and aae140=:aae140 and aac008=:aac008");
/*  596 */       query.setLong("aac001", ac02.getAac001().longValue());
/*  597 */       query.setString("aae140", aae140_temp);
/*  598 */       query.setString("aac008", aac008);
/*  599 */       if (query.list() == null || query.list().size() < 1) {
/*  600 */         aae140_temp = "11";
/*  601 */         query = session.createQuery("from Ac02 where aac001=:aac001 and aae140=:aae140 and aac008=:aac008");
/*  602 */         query.setLong("aac001", ac02.getAac001().longValue());
/*  603 */         query.setString("aae140", aae140_temp);
/*  604 */         query.setString("aac008", aac008);
/*  605 */         if (query.list() == null || query.list().size() < 1)
/*  606 */           return new FourParameter(Long.valueOf(0L), Long.valueOf(0L), Long.valueOf(0L), "鏈壘鍒颁汉鍛樺吇鑰佷俊鎭紒"); 
/*  607 */         ac02 = query.list().get(0);
/*      */       } else {
/*  609 */         ac02 = query.list().get(0);
/*      */       } 
/*  611 */     }  CommonQueryBS query2 = new CommonQueryBS();
/*  612 */     query2.setConnection(session.connection());
/*  613 */     query2.setQuerySQL("select nvl(sum(aic079),0) as aic079 from Ica5 where aac001=" + ac02.getAac001() + " and aae140='" + ac02.getAae140() + "'  and aae001<1998");
/*  614 */     Vector<?> vector1 = query2.query();
/*  615 */     Iterator<?> iterator1 = vector1.iterator();
/*  616 */     while (iterator1.hasNext()) {
/*  617 */       HashMap tmp = (HashMap)iterator1.next();
/*  618 */       tong = Long.valueOf(tmp.get("aic079").toString()).longValue();
/*      */     } 
/*  620 */     StringBuffer sql = new StringBuffer();
/*  621 */     sql.append("select nvl(sum(a.eac003),0) sum from Ac43 a where a.aaz159=" + ac02.getAaz159() + " and a.eac002 = '0' and a.aae017='0' ");
/*  622 */     CommonQueryBS query1 = new CommonQueryBS();
/*  623 */     query1.setConnection(session.connection());
/*  624 */     query1.setQuerySQL(sql.toString());
/*  625 */     Vector<?> vector = query1.query();
/*  626 */     Iterator<?> iterator = vector.iterator();
/*  627 */     while (iterator.hasNext()) {
/*  628 */       HashMap tmp = (HashMap)iterator.next();
/*  629 */       sum = Long.valueOf(tmp.get("sum").toString()).longValue();
/*      */     } 
/*  631 */     if (ac02.getAic001() == null) {
/*  632 */       ac02.setAic001(Long.valueOf(0L));
/*      */     }
/*  634 */     return new FourParameter(ac02.getAic001(), Long.valueOf(sum), Long.valueOf(tong), "");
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
/*      */   public FourParameter<Long, Long, Long, String> getPersonPaymentMonthTongss(Long aaz159, String aac008, String aae140) throws AppException {
/*  651 */     long sum = 0L;
/*  652 */     long tong = 0L;
/*  653 */     HBSession session = HBUtil.getHBSession();
/*  654 */     Ac02 ac02 = null;
/*  655 */     Query query = session.createQuery("from Ac02 a where a.aaz159=:aaz159 and a.aac008=:aac008");
/*  656 */     query.setLong("aaz159", aaz159.longValue());
/*  657 */     query.setString("aac008", aac008);
/*  658 */     if (query.list() == null || query.list().size() < 1)
/*  659 */       throw new AppException("鏈壘鍒颁汉鍛樺弬淇濅俊鎭紒"); 
/*  660 */     ac02 = query.list().get(0);
/*  661 */     CommonQueryBS query2 = new CommonQueryBS();
/*  662 */     query2.setConnection(session.connection());
/*  663 */     query2.setQuerySQL("select nvl(sum(aic079),0) as aic079 from Ica5 where aac001=" + ac02.getAac001() + " and aae140='" + ac02.getAae140() + "'  and aae001<1998");
/*  664 */     Vector<?> vector1 = query2.query();
/*  665 */     Iterator<?> iterator1 = vector1.iterator();
/*  666 */     while (iterator1.hasNext()) {
/*  667 */       HashMap tmp = (HashMap)iterator1.next();
/*  668 */       tong = Long.valueOf(tmp.get("aic079").toString()).longValue();
/*      */     } 
/*  670 */     StringBuffer sql = new StringBuffer();
/*  671 */     if (!aae140.startsWith("2")) {
/*  672 */       sql.append("select nvl(sum(a.eac003),0) sum from Ac43 a where a.aaz159=" + ac02.getAaz159() + " and a.aae140 = '" + ac02.getAae140() + "' and a.eac002 = '0' and a.aae017='0' and a.aae078<>'0'");
/*      */     } else {
/*  674 */       sql.append("select nvl(sum(a.eac003),0) sum from Ac43 a where a.aac001=" + ac02.getAac001() + " and a.aae140 = '" + ac02.getAae140() + "' and a.eac002 = '0' and a.aae017='0' and a.aae078<>'0'");
/*  675 */     }  CommonQueryBS query1 = new CommonQueryBS();
/*  676 */     query1.setConnection(session.connection());
/*  677 */     query1.setQuerySQL(sql.toString());
/*  678 */     Vector<?> vector = query1.query();
/*  679 */     Iterator<?> iterator = vector.iterator();
/*  680 */     while (iterator.hasNext()) {
/*  681 */       HashMap tmp = (HashMap)iterator.next();
/*  682 */       sum = Long.valueOf(tmp.get("sum").toString()).longValue();
/*      */     } 
/*  684 */     if (ac02.getAic001() == null) {
/*  685 */       ac02.setAic001(Long.valueOf(0L));
/*      */     }
/*  687 */     return new FourParameter(ac02.getAic001(), Long.valueOf(sum), Long.valueOf(tong), "");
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
/*      */   public PersonInsuranceDTO getPeopleInsureInfo(Long aac001, Long aaz001, String aae140) throws AppException {
/*  701 */     PersonInsuranceDTO dto = new PersonInsuranceDTO();
/*  702 */     StringBuffer sql = new StringBuffer();
/*  703 */     sql.append("select a.*,b.* from Ac02 a,Ac20ac25 b where a.aac001=" + aac001 + " and a.aaz159=b.aaz159(+) " + 
/*  704 */         "and b.aaz001=" + aaz001 + " and b.aae140='" + aae140 + "'");
/*  705 */     HBSession sess = HBUtil.getHBSession();
/*  706 */     CommonQueryBS query = new CommonQueryBS();
/*  707 */     query.setConnection(sess.connection());
/*  708 */     query.setQuerySQL(sql.toString());
/*  709 */     Vector<?> vector = query.query();
/*  710 */     Iterator<?> iterator = vector.iterator();
/*  711 */     while (iterator.hasNext()) {
/*  712 */       HashMap tmp = (HashMap)iterator.next();
/*  713 */       CopyIgnoreProperty.copyHashMap(tmp, dto);
/*      */     } 
/*  715 */     return dto;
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
/*      */   public PeopleInsuranceDTO getPersonInsureInfo(Long aac001, String aae140) throws AppException {
/*  729 */     PeopleInsuranceDTO dto = new PeopleInsuranceDTO();
/*  730 */     Query query_ac02 = HBUtil.getHBSession().createQuery("from Ac02 a where a.aac001=:aac001 and a.aae140=:aae140");
/*  731 */     query_ac02.setLong("aac001", aac001.longValue());
/*  732 */     query_ac02.setString("aae140", aae140);
/*  733 */     List<Ac02> list = query_ac02.list();
/*  734 */     if (list.size() <= 0) {
/*  735 */       throw new AppException("璇ヤ汉鍛樻病鏈夊弬淇? + 
/*  736 */           CodeManager.getValueByCode("AAE140", aae140) + "闄╃!");
/*      */     }
/*  738 */     Ac02 ac02 = list.get(0);
/*  739 */     CopyIgnoreProperty.copy(ac02, dto);
/*      */     
/*  741 */     Query query_ac20 = HBUtil.getHBSession().createQuery("from Ac20ac25 a where a.aac001=:aac001 and a.aae140=:aae140 and a.aaz159=:aaz159");
/*  742 */     query_ac20.setLong("aac001", aac001.longValue());
/*  743 */     query_ac20.setString("aae140", aae140);
/*  744 */     query_ac20.setLong("aaz159", ac02.getAaz159().longValue());
/*      */     
/*  746 */     List<Ac20ac25> listac20 = query_ac20.list();
/*  747 */     if (listac20.size() <= 0) {
/*  748 */       throw new AppException("璇ヤ汉鍛樻病鏈夊鎵樺叧绯?");
/*      */     }
/*      */     
/*  751 */     dto.setAc20List(listac20);
/*      */     
/*  753 */     return dto;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Boolean getPersonInsureInfo(Long aac001) throws AppException {
/*  760 */     Query query_ac02 = HBUtil.getHBSession().createQuery("from Ac02 a where a.aac001=:aac001 and a.aac008='1'");
/*  761 */     query_ac02.setLong("aac001", aac001.longValue());
/*  762 */     List<Ac02> ac02List = query_ac02.list();
/*  763 */     if (ac02List.size() <= 0) {
/*  764 */       return Boolean.valueOf(false);
/*      */     }
/*  766 */     return Boolean.valueOf(true);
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
/*      */   public PeopleInsuranceDTO getPersonInsureInfoByStatus(Long aac001, String aae140) throws AppException {
/*  778 */     PeopleInsuranceDTO dto = new PeopleInsuranceDTO();
/*  779 */     Query query_ac02 = HBUtil.getHBSession().createQuery("from Ac02 a where a.aac001=:aac001 and a.aae140=:aae140 and a.aac008='1'");
/*  780 */     query_ac02.setLong("aac001", aac001.longValue());
/*  781 */     query_ac02.setString("aae140", aae140);
/*  782 */     List<Ac02> list = query_ac02.list();
/*  783 */     if (list.size() <= 0) {
/*  784 */       throw new AppException("璇ヤ汉鍛樻病鏈夋甯稿弬淇? + 
/*  785 */           CodeManager.getValueByCode("AAE140", aae140) + "闄╃!");
/*      */     }
/*  787 */     Ac02 ac02 = list.get(0);
/*  788 */     CopyIgnoreProperty.copy(ac02, dto);
/*      */     
/*  790 */     Query query_ac20 = HBUtil.getHBSession().createQuery("from Ac20ac25 a where a.aac001=:aac001 and a.aae140=:aae140 and a.aaz159=:aaz159");
/*  791 */     query_ac20.setLong("aac001", aac001.longValue());
/*  792 */     query_ac20.setString("aae140", aae140);
/*  793 */     query_ac20.setLong("aaz159", ac02.getAaz159().longValue());
/*      */     
/*  795 */     List<Ac20ac25> listac20 = query_ac20.list();
/*  796 */     if (listac20.size() <= 0) {
/*  797 */       throw new AppException("璇ヤ汉鍛樻病鏈夊鎵樺叧绯?");
/*      */     }
/*  799 */     dto.setAc20List(listac20);
/*      */     
/*  801 */     return dto;
/*      */   }
/*      */ 
/*      */   
/*      */   public PeopleInsuranceDTO getPersonInsureInfoByStatus1(Long aac001, String aae140) throws AppException {
/*  806 */     PeopleInsuranceDTO dto = new PeopleInsuranceDTO();
/*  807 */     Query query_ac02 = HBUtil.getHBSession().createQuery("from Ac02 a where a.aac001=:aac001 and a.aae140=:aae140");
/*  808 */     query_ac02.setLong("aac001", aac001.longValue());
/*  809 */     query_ac02.setString("aae140", aae140);
/*  810 */     List<Ac02> list = query_ac02.list();
/*  811 */     if (list.size() <= 0) {
/*  812 */       throw new AppException("璇ヤ汉鍛樻病鏈夊弬淇? + 
/*  813 */           CodeManager.getValueByCode("AAE140", aae140) + "闄╃!");
/*      */     }
/*  815 */     Ac02 ac02 = list.get(0);
/*  816 */     CopyIgnoreProperty.copy(ac02, dto);
/*      */     
/*  818 */     Query query_ac20 = HBUtil.getHBSession().createQuery("from Ac20ac25 a where a.aac001=:aac001 and a.aae140=:aae140 and a.aaz159=:aaz159");
/*  819 */     query_ac20.setLong("aac001", aac001.longValue());
/*  820 */     query_ac20.setString("aae140", aae140);
/*  821 */     query_ac20.setLong("aaz159", ac02.getAaz159().longValue());
/*      */     
/*  823 */     List<Ac20ac25> listac20 = query_ac20.list();
/*  824 */     if (listac20.size() <= 0) {
/*  825 */       throw new AppException("璇ヤ汉鍛樻病鏈夊鎵樺叧绯?");
/*      */     }
/*      */     
/*  828 */     dto.setAc20List(listac20);
/*      */     
/*  830 */     return dto;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public PeopleInsuranceDTO getPersonInsureInfoBy(Long aac001) throws AppException {
/*  836 */     PeopleInsuranceDTO dto = new PeopleInsuranceDTO();
/*      */     
/*  838 */     Query query_ac02 = HBUtil.getHBSession().createQuery("from Ac02 a where a.aac001=:aac001 and a.aae140 in ('10','11','13')");
/*  839 */     query_ac02.setLong("aac001", aac001.longValue());
/*  840 */     List<Ac02> list = query_ac02.list();
/*      */     
/*  842 */     if (list == null || list.isEmpty()) {
/*  843 */       throw new AppException("璇ヤ汉鍛樻病鏈夊弬淇濃€? + 
/*  844 */           CodeManager.getValueByCode("AAE140", "10") + "鈥濇垨鈥? + 
/*  845 */           CodeManager.getValueByCode("AAE140", "13") + "鈥濇垨鈥? + 
/*  846 */           CodeManager.getValueByCode("AAE140", "11") + "鈥濋櫓绉?");
/*      */     }
/*      */     
/*  849 */     Ac02 ac02 = list.get(0);
/*  850 */     CopyIgnoreProperty.copy(ac02, dto);
/*  851 */     Query query_ac20 = HBUtil.getHBSession().createQuery("from Ac20ac25 a where a.aac001=:aac001 and a.aae140=:aae140 and a.aaz159=:aaz159");
/*  852 */     query_ac20.setLong("aac001", aac001.longValue());
/*  853 */     query_ac20.setString("aae140", ac02.getAae140());
/*  854 */     query_ac20.setLong("aaz159", ac02.getAaz159().longValue());
/*      */     
/*  856 */     List<Ac20ac25> listac20 = query_ac20.list();
/*  857 */     if (listac20.size() <= 0) {
/*  858 */       throw new AppException("璇ヤ汉鍛樻病鏈夊鎵樺叧绯?");
/*      */     }
/*      */     
/*  861 */     dto.setAc20List(listac20);
/*      */     
/*  863 */     return dto;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public PeopleInsuranceDTO getPersonInsureInfoByStatus1(Long aac001) throws AppException {
/*  871 */     PeopleInsuranceDTO dto = new PeopleInsuranceDTO();
/*      */     
/*  873 */     Query query_ac02 = HBUtil.getHBSession().createQuery("from Ac02 a where a.aac001=:aac001 and a.aae140 in ('10','11')");
/*  874 */     query_ac02.setLong("aac001", aac001.longValue());
/*  875 */     List<Ac02> list = query_ac02.list();
/*      */     
/*  877 */     if (list == null || list.isEmpty()) {
/*  878 */       throw new AppException("璇ヤ汉鍛樻病鏈夊弬淇濃€? + 
/*  879 */           CodeManager.getValueByCode("AAE140", "10") + "鈥濇垨鈥? + 
/*  880 */           CodeManager.getValueByCode("AAE140", "11") + "鈥濋櫓绉?");
/*      */     }
/*      */     
/*  883 */     Ac02 ac02 = list.get(0);
/*  884 */     CopyIgnoreProperty.copy(ac02, dto);
/*  885 */     Query query_ac20 = HBUtil.getHBSession().createQuery("from Ac20ac25 a where a.aac001=:aac001 and a.aae140=:aae140 and a.aaz159=:aaz159");
/*  886 */     query_ac20.setLong("aac001", aac001.longValue());
/*  887 */     query_ac20.setString("aae140", ac02.getAae140());
/*  888 */     query_ac20.setLong("aaz159", ac02.getAaz159().longValue());
/*      */     
/*  890 */     List<Ac20ac25> listac20 = query_ac20.list();
/*  891 */     if (listac20.size() <= 0) {
/*  892 */       throw new AppException("璇ヤ汉鍛樻病鏈夊鎵樺叧绯?");
/*      */     }
/*      */     
/*  895 */     dto.setAc20List(listac20);
/*      */     
/*  897 */     return dto;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public PeopleInsuranceDTO getPersonInsureInfoByStatus(Long aac001) throws AppException {
/*  903 */     PeopleInsuranceDTO dto = new PeopleInsuranceDTO();
/*      */     
/*  905 */     Query query_ac02 = HBUtil.getHBSession().createQuery("from Ac02 a where a.aac001=:aac001 and a.aae140 in ('10','13','16') and a.aac008='1'");
/*  906 */     query_ac02.setLong("aac001", aac001.longValue());
/*  907 */     List<Ac02> list = query_ac02.list();
/*      */     
/*  909 */     if (list == null || list.isEmpty()) {
/*  910 */       throw new AppException("璇ヤ汉鍛樻病鏈夋甯稿弬淇濃€? + 
/*  911 */           CodeManager.getValueByCode("AAE140", "10") + "鈥濇垨鈥? + 
/*  912 */           CodeManager.getValueByCode("AAE140", "13") + "鈥濇垨鈥? + 
/*  913 */           CodeManager.getValueByCode("AAE140", "16") + "鈥濋櫓绉?");
/*      */     }
/*      */     
/*  916 */     Ac02 ac02 = list.get(0);
/*  917 */     CopyIgnoreProperty.copy(ac02, dto);
/*  918 */     Query query_ac20 = HBUtil.getHBSession().createQuery("from Ac20ac25 a where a.aac001=:aac001 and a.aae140=:aae140 and a.aaz159=:aaz159");
/*  919 */     query_ac20.setLong("aac001", aac001.longValue());
/*  920 */     query_ac20.setString("aae140", ac02.getAae140());
/*  921 */     query_ac20.setLong("aaz159", ac02.getAaz159().longValue());
/*      */     
/*  923 */     List<Ac20ac25> listac20 = query_ac20.list();
/*  924 */     if (listac20.size() <= 0) {
/*  925 */       throw new AppException("璇ヤ汉鍛樻病鏈夊鎵樺叧绯?");
/*      */     }
/*  927 */     dto.setAc20List(listac20);
/*      */     
/*  929 */     return dto;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public PeopleInsuranceDTO getPersonInsureInfoByStatus3(Long aac001) throws AppException {
/*  935 */     PeopleInsuranceDTO dto = new PeopleInsuranceDTO();
/*      */     
/*  937 */     Query query_ac02 = HBUtil.getHBSession().createQuery("from Ac02 a where a.aac001=:aac001 and a.aae140 in ('10','13','16')");
/*  938 */     query_ac02.setLong("aac001", aac001.longValue());
/*  939 */     List<Ac02> list = query_ac02.list();
/*      */     
/*  941 */     if (list == null || list.isEmpty()) {
/*  942 */       throw new AppException("璇ヤ汉鍛樻病鏈夊弬淇濃€? + 
/*  943 */           CodeManager.getValueByCode("AAE140", "10") + "鈥濇垨鈥? + 
/*  944 */           CodeManager.getValueByCode("AAE140", "13") + "鈥濇垨鈥? + 
/*  945 */           CodeManager.getValueByCode("AAE140", "16") + "鈥濋櫓绉?");
/*      */     }
/*      */     
/*  948 */     Ac02 ac02 = list.get(0);
/*  949 */     CopyIgnoreProperty.copy(ac02, dto);
/*  950 */     Query query_ac20 = HBUtil.getHBSession().createQuery("from Ac20ac25 a where a.aac001=:aac001 and a.aae140=:aae140 and a.aaz159=:aaz159");
/*  951 */     query_ac20.setLong("aac001", aac001.longValue());
/*  952 */     query_ac20.setString("aae140", ac02.getAae140());
/*  953 */     query_ac20.setLong("aaz159", ac02.getAaz159().longValue());
/*      */     
/*  955 */     List<Ac20ac25> listac20 = query_ac20.list();
/*  956 */     if (listac20.size() <= 0) {
/*  957 */       throw new AppException("璇ヤ汉鍛樻病鏈夊鎵樺叧绯?");
/*      */     }
/*  959 */     dto.setAc20List(listac20);
/*      */     
/*  961 */     return dto;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public PeopleInsuranceDTO getPersonInsureInfoByStatus4(Long aaz159) throws AppException {
/*  967 */     PeopleInsuranceDTO dto = new PeopleInsuranceDTO();
/*      */     
/*  969 */     Query query_ac02 = HBUtil.getHBSession().createQuery("from Ac02 a where a.aaz159=:aaz159");
/*  970 */     query_ac02.setLong("aaz159", aaz159.longValue());
/*  971 */     List<Ac02> list = query_ac02.list();
/*      */     
/*  973 */     if (list == null || list.isEmpty()) {
/*  974 */       throw new AppException("璇ヤ汉鍛樻病鏈夊弬淇濃€? + 
/*  975 */           CodeManager.getValueByCode("AAE140", "10") + "鈥濇垨鈥? + 
/*  976 */           CodeManager.getValueByCode("AAE140", "13") + "鈥濇垨鈥? + 
/*  977 */           CodeManager.getValueByCode("AAE140", "16") + "鈥濋櫓绉?");
/*      */     }
/*      */     
/*  980 */     Ac02 ac02 = list.get(0);
/*  981 */     CopyIgnoreProperty.copy(ac02, dto);
/*  982 */     Query query_ac20 = HBUtil.getHBSession().createQuery("from Ac20ac25 a where a.aac001=:aac001 and a.aae140=:aae140 and a.aaz159=:aaz159");
/*  983 */     query_ac20.setLong("aac001", ac02.getAac001().longValue());
/*  984 */     query_ac20.setString("aae140", ac02.getAae140());
/*  985 */     query_ac20.setLong("aaz159", ac02.getAaz159().longValue());
/*      */     
/*  987 */     List<Ac20ac25> listac20 = query_ac20.list();
/*  988 */     if (listac20.size() <= 0) {
/*  989 */       throw new AppException("璇ヤ汉鍛樻病鏈夊鎵樺叧绯?");
/*      */     }
/*  991 */     dto.setAc20List(listac20);
/*      */     
/*  993 */     return dto;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<PeopleInsuranceDTO> getPersonInsureInfoByStatus2(Long aac001) throws AppException {
/* 1000 */     Query query_ac02 = HBUtil.getHBSession().createQuery("from Ac02 a where a.aac001=:aac001 and a.aae140 in ('10','13')");
/* 1001 */     query_ac02.setLong("aac001", aac001.longValue());
/* 1002 */     List<Ac02> list = query_ac02.list();
/*      */     
/* 1004 */     if (list == null || list.isEmpty()) {
/* 1005 */       throw new AppException("璇ヤ汉鍛樻病鏈夊弬淇濃€? + 
/* 1006 */           CodeManager.getValueByCode("AAE140", "10") + "鈥濇垨鈥? + 
/* 1007 */           CodeManager.getValueByCode("AAE140", "13") + "鈥濋櫓绉?");
/*      */     }
/*      */     
/* 1010 */     List<PeopleInsuranceDTO> items = new ArrayList<PeopleInsuranceDTO>();
/* 1011 */     PeopleInsuranceDTO dto = null;
/*      */     
/* 1013 */     for (Ac02 ac02 : list) {
/* 1014 */       dto = new PeopleInsuranceDTO();
/* 1015 */       CopyIgnoreProperty.copy(ac02, dto);
/*      */       
/* 1017 */       Query query_ac20 = HBUtil.getHBSession().createQuery("from Ac20ac25 a where a.aac001=:aac001 and a.aae140=:aae140 and a.aaz159=:aaz159");
/* 1018 */       query_ac20.setLong("aac001", aac001.longValue());
/* 1019 */       query_ac20.setString("aae140", ac02.getAae140());
/* 1020 */       query_ac20.setLong("aaz159", ac02.getAaz159().longValue());
/*      */       
/* 1022 */       List<Ac20ac25> listac20 = query_ac20.list();
/* 1023 */       if (listac20.size() <= 0) {
/* 1024 */         throw new AppException("璇ヤ汉鍛樼殑鈥? + 
/* 1025 */             CodeManager.getValueByCode("AAE140", ac02.getAae140()) + "鈥濋櫓绉? + 
/* 1026 */             "娌℃湁濮旀墭鍏崇郴!");
/*      */       }
/* 1028 */       dto.setAc20List(listac20);
/*      */       
/* 1030 */       items.add(dto);
/*      */     } 
/*      */     
/* 1033 */     return items;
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
/* 1044 */     HBSession sess = HBUtil.getHBSession();
/* 1045 */     Query query = sess.createQuery("from Ic12 i where i.aaz159=:aaz159 and i.aae001=(select max (a.aae001) from Ic12 a where a.aaz159=:aaz159)");
/*      */     
/* 1047 */     query.setLong("aaz159", aaz159.longValue());
/* 1048 */     List<Ic12> ic12Lst = query.list();
/* 1049 */     List<RetirePersonnelAccountDTO> retireDtoLst = new ArrayList<RetirePersonnelAccountDTO>();
/* 1050 */     for (int i = 0; i < ic12Lst.size(); i++) {
/* 1051 */       Ic12 ic12 = ic12Lst.get(i);
/* 1052 */       RetirePersonnelAccountDTO dto = new RetirePersonnelAccountDTO();
/* 1053 */       CopyIgnoreProperty.copy(ic12, dto);
/* 1054 */       retireDtoLst.add(dto);
/*      */     } 
/* 1056 */     return retireDtoLst;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static List<StatAccountMaintainDTO> getIncumbencyPersonnelAccount(Long aaz159) throws AppException {
/* 1066 */     HBSession sess = HBUtil.getHBSession();
/* 1067 */     Query query = sess.createQuery("from Ic02 i where i.aaz159=:aaz159 and i.aae001=(select max (a.aae001) from Ic02 a where a.aaz159=:aaz159)");
/*      */     
/* 1069 */     query.setLong("aaz159", aaz159.longValue());
/* 1070 */     List<Ic02> ic02Lst = query.list();
/* 1071 */     List<StatAccountMaintainDTO> incumbencyDtoLst = new ArrayList<StatAccountMaintainDTO>();
/* 1072 */     for (int i = 0; i < ic02Lst.size(); i++) {
/* 1073 */       Ic02 ic02 = ic02Lst.get(i);
/* 1074 */       StatAccountMaintainDTO dto = new StatAccountMaintainDTO();
/* 1075 */       CopyIgnoreProperty.copy(ic02, dto);
/* 1076 */       incumbencyDtoLst.add(dto);
/*      */     } 
/* 1078 */     return incumbencyDtoLst;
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
/*      */   public List<CheckAae140DTO> getdDiscontinueThreeMonths(Long aac001, String aae140) throws AppException {
/* 1090 */     HBSession session = HBUtil.getHBSession();
/* 1091 */     Query query = session.createQuery("Select a.aae003 from Ac43 a where  a.aac001=:aac001 and a.aae140=:aae140 and a.aae017 = '0' and a.eac002 = '0' order by a.aae003");
/* 1092 */     query.setLong("aac001", aac001.longValue());
/* 1093 */     query.setString("aae140", aae140);
/* 1094 */     List<Long> list = query.list();
/* 1095 */     if (list == null || list.isEmpty())
/* 1096 */       return null; 
/* 1097 */     List<CheckAae140DTO> list_months = null;
/*      */ 
/*      */     
/* 1100 */     int end_month = (new SysCal()).getOpym().intValue();
/* 1101 */     while (list != null && !list.isEmpty()) {
/* 1102 */       int next_month, begin_month = ((Long)list.get(0)).intValue();
/* 1103 */       if (list.size() > 1) {
/* 1104 */         next_month = ((Long)list.get(1)).intValue();
/*      */       } else {
/* 1106 */         next_month = end_month;
/* 1107 */       }  int between = DateUtil.monthsBetween(begin_month, next_month);
/* 1108 */       if (between > 4) {
/* 1109 */         for (int i = DateUtil.addMonths(begin_month, 4); i < next_month; i = DateUtil.addMonths(i, 1)) {
/* 1110 */           if (list_months == null)
/* 1111 */             list_months = new ArrayList<CheckAae140DTO>(); 
/* 1112 */           CheckAae140DTO dto = new CheckAae140DTO();
/* 1113 */           dto.setAae003(Long.valueOf(i));
/* 1114 */           dto.setAae140(aae140);
/* 1115 */           list_months.add(dto);
/*      */         } 
/*      */       }
/* 1118 */       list.remove(0);
/*      */     } 
/* 1120 */     return list_months;
/*      */   }
/*      */ 
/*      */   
/*      */   public void cutInsureSave(Long aac001, Long aaz001, Long lasttime, Long aaz002) throws AppException {
/* 1125 */     SysCal syscal = new SysCal();
/* 1126 */     CutInsureDTO dto = new CutInsureDTO();
/* 1127 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/* 1128 */     CutInsureEventBS ciebs = new CutInsureEventBS();
/* 1129 */     CutInsureVS cutvs = new CutInsureVS();
/* 1130 */     dto.setAae160("5A");
/* 1131 */     dto.setAac050("05");
/* 1132 */     dto.setAae035(lasttime.toString());
/* 1133 */     dto.setAac001(aac001);
/* 1134 */     dto.setAab033("2");
/* 1135 */     dto.setEaa035("1");
/* 1136 */     dto.setAaz002(aaz002);
/* 1137 */     Long systime = syscal.getOpym();
/* 1138 */     Long lasttime1 = Long.valueOf(lasttime.toString().substring(0, 6));
/* 1139 */     if (lasttime1.longValue() < systime.longValue()) {
/* 1140 */       dto.setChecked("1");
/*      */     } else {
/* 1142 */       dto.setChecked("0");
/*      */     } 
/* 1144 */     List<Ac20> ac02List = bs.findInsureInfoAlate(aac001, aaz001);
/* 1145 */     if (ac02List != null && !ac02List.isEmpty()) {
/* 1146 */       List<Ab02DataDTO> ab02List = new ArrayList<Ab02DataDTO>();
/* 1147 */       for (int i = 0; i < ac02List.size(); i++) {
/* 1148 */         Ab02DataDTO ac02dto = new Ab02DataDTO();
/* 1149 */         CopyIgnoreProperty.copy(ac02List.get(i), ac02dto);
/* 1150 */         ab02List.add(ac02dto);
/*      */       } 
/* 1152 */       dto.setAb02List(ab02List);
/* 1153 */       ciebs.save(dto);
/* 1154 */       cutvs.audit(aaz002);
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
/*      */   public PeopleInsuranceDTO getPersonUnit(Long aac001, String aae140) throws AppException {
/* 1166 */     PeopleInsuranceDTO dto = new PeopleInsuranceDTO();
/* 1167 */     HBSession session = HBUtil.getHBSession();
/*      */     
/* 1169 */     Long aaz001 = Long.valueOf(1169L);
/* 1170 */     Query query = session.createQuery("from Ac02 a where a.aac001=:aac001 and a.aae140=:aae140 and a.aac008='1' ");
/* 1171 */     query.setLong("aac001", aac001.longValue());
/* 1172 */     query.setString("aae140", aae140);
/* 1173 */     List<Ac02> list = query.list();
/* 1174 */     if (list.size() <= 0) {
/* 1175 */       throw new AppException("璇ヤ汉鍛樻病鏈夋甯稿弬淇? + 
/* 1176 */           CodeManager.getValueByCode("AAE140", aae140) + "闄╃!");
/*      */     }
/* 1178 */     Ac02 ac02 = list.get(0);
/* 1179 */     CopyIgnoreProperty.copy(ac02, dto);
/*      */     
/* 1181 */     Long aae030 = (new AlertRetireEbentBS()).getTueiXTime(aac001);
/* 1182 */     SQLQuery sqlquery = null;
/* 1183 */     if (aae030 == null) {
/* 1184 */       sqlquery = session.createSQLQuery("select a.aaz001,a.aaa121 from ac43 a where a.aaz159 = :aaz159 and a.aaz157>0  and a.eac002 = '0' and a.aae017='0' and a.aae003 =  (select max(aae003) from ac43  where aaz159 = :aaz159 and aaz157>0  and eac002 = '0' and aae017='0' )");
/*      */       
/* 1186 */       sqlquery.setLong("aaz159", ac02.getAaz159().longValue());
/*      */     } else {
/* 1188 */       sqlquery = session.createSQLQuery("select a.aaz001,a.aaa121 from ac43 a where a.aaz159 = :aaz159 and a.aaz157>0 and a.aae003 =:aae003  and eac002 = '0'  and a.aae017='0' and a.eac003 = '1' ");
/* 1189 */       sqlquery.setLong("aaz159", ac02.getAaz159().longValue());
/* 1190 */       sqlquery.setLong("aae003", aae030.longValue());
/*      */     } 
/* 1192 */     Iterator<Object[]> ite = sqlquery.list().iterator();
/* 1193 */     while (ite.hasNext()) {
/* 1194 */       Object[] obj = ite.next();
/* 1195 */       if (obj[1] != null && "A20079".equalsIgnoreCase(obj[1].toString())) {
/* 1196 */         aaz001 = Long.valueOf(obj[0].toString());
/*      */         break;
/*      */       } 
/* 1199 */       aaz001 = Long.valueOf(obj[0].toString());
/*      */     } 
/* 1201 */     dto.setAaz001(aaz001);
/* 1202 */     return dto;
/*      */   }
/*      */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\fundcollect\bs\PersonnelCollectBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
