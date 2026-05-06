/*      */ package WEB.com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs;
/*      */ 
/*      */ import com.insigma.odin.framework.AppException;
/*      */ import com.insigma.odin.framework.BSSupport;
/*      */ import com.insigma.odin.framework.comm.CodeManager;
/*      */ import com.insigma.odin.framework.persistence.HBSession;
/*      */ import com.insigma.odin.framework.persistence.HBUtil;
/*      */ import com.insigma.odin.framework.util.Arith;
/*      */ import com.insigma.siis.local.business.accountmanage.bs.Ica5DTO;
/*      */ import com.insigma.siis.local.business.accountmanage.entity.Ic02;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.BatchInsureAndTerminateDTO;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.CollectRuleDTO;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.InsureDTO;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsInsureDTO;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ab02;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac23;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac25;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac38;
/*      */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*      */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*      */ import com.insigma.siis.local.business.common.bs.YearPolicyParaBS;
/*      */ import com.insigma.siis.local.business.common.entity.Aa01;
/*      */ import com.insigma.siis.local.business.common.entity.Aa02;
/*      */ import com.insigma.siis.local.business.common.entity.Aa05;
/*      */ import com.insigma.siis.local.business.common.entity.Ab01;
/*      */ import com.insigma.siis.local.business.common.entity.Ac01;
/*      */ import com.insigma.siis.local.business.common.entity.Ea31;
/*      */ import com.insigma.siis.local.business.fundcollect.bs.Ac02DTO;
/*      */ import com.insigma.siis.local.business.fundcollect.bs.Ac43DTO;
/*      */ import com.insigma.siis.local.business.fundcollect.bs.Ac43InfoDTO;
/*      */ import com.insigma.siis.local.business.fundcollect.entity.Aa06;
/*      */ import com.insigma.siis.local.business.fundcollect.entity.Ac43;
/*      */ import com.insigma.siis.local.business.medicalmgmt.blacklistmgmt.entity.Kc51;
/*      */ import com.insigma.siis.local.business.oldage.entity.Ica5;
/*      */ import com.insigma.siis.local.business.task.tasktable.SuccDTO;
/*      */ import com.insigma.siis.local.business.transfer.util.DateFactory;
/*      */ import com.insigma.siis.local.common.qmcb.QmcbService;
/*      */ import com.insigma.siis.local.module.accoutmgmt.oldagetransinapply.Ic54DTO;
/*      */ import com.insigma.siis.local.module.insuredmgmt.alertretire.MedicalAccountDTO;
/*      */ import com.insigma.siis.local.module.insuredmgmt.insureaccount.Ac41DTO;
/*      */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac20DTO;
/*      */ import com.insigma.siis.local.module.insuredmgmt.insuresynthesize.Ab02DTO;
/*      */ import com.insigma.siis.local.module.insuredmgmt.stopsixmonths.Ac23DTO;
/*      */ import com.insigma.siis.local.module.insuredmgmt.stopsixmonths.InsureAlertTimeDTO;
/*      */ import com.insigma.siis.local.module.task.tasktable.TaskTableVS;
/*      */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*      */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*      */ import com.insigma.siis.local.util.DateUtil;
/*      */ import com.insigma.siis.local.util.KeyAndValueDTO;
/*      */ import com.insigma.siis.local.util.SysCal;
/*      */ import java.text.DecimalFormat;
/*      */ import java.util.ArrayList;
/*      */ import java.util.Date;
/*      */ import java.util.HashMap;
/*      */ import java.util.Iterator;
/*      */ import java.util.List;
/*      */ import java.util.Vector;
/*      */ import org.hibernate.Query;
/*      */ import org.hibernate.SQLQuery;
/*      */ 
/*      */ 
/*      */ 
/*      */ public class UnitsPublicBS
/*      */   extends BSSupport
/*      */ {
/*      */   public Long getUnitsId(String aab001) throws AppException {
/*   69 */     HBSession session = HBUtil.getHBSession();
/*      */     
/*   71 */     Query query = session.createQuery(
/*   72 */         "from Ab01 a where a.aab001=:aab001");
/*   73 */     query.setString("aab001", aab001);
/*   74 */     List<Ab01> list = query.list();
/*   75 */     if (list.size() <= 0) {
/*   76 */       throw new AppException("鍗曚綅缂栫爜涓嶅瓨鍦?);
/*      */     }
/*   78 */     Ab01 ab01 = list.get(0);
/*   79 */     Long aaz001 = ab01.getAaz001();
/*   80 */     return aaz001;
/*      */   }
/*      */   
/*      */   public String getInsureInfo(Long aac001) throws AppException {
/*   84 */     HBSession sess = HBUtil.getHBSession();
/*   85 */     Query query = sess.createQuery("from Ac01 where aac001=:aac001");
/*   86 */     query.setLong("aac001", aac001.longValue());
/*   87 */     List<Ac01> li_ac01 = query.list();
/*   88 */     String tip = "";
/*   89 */     if (li_ac01.size() > 0) {
/*   90 */       QmcbService qs = new QmcbService();
/*   91 */       String errcode = qs.qmcb_6330(null, null, null, ((Ac01)li_ac01.get(0)).getAae135());
/*   92 */       if (errcode.equals("0")) {
/*   93 */         List<Object> ob1 = sess.createSQLQuery("select aac002 from QMCB_CX_BC21 where aac002= '" + ((Ac01)li_ac01.get(0)).getAae135() + 
/*   94 */             "' and aac008='1' and aac031='1' and aab301 not in('330499','330400') and aae140 in" + 
/*   95 */             "('110','120','210','410','510','310','320','150','160','170')").list();
/*      */ 
/*      */ 
/*      */         
/*   99 */         if (ob1.size() > 0) {
/*  100 */           SQLQuery sQLQuery = sess.createSQLQuery("select distinct (select aaa103 from aa10 where aaa100='AAA027' and aaa102=t.aab301)aab301,to_char(wm_concat(decode(t.aae140, '110', '浼佷笟鍏昏€?, '120', '鏈哄叧鍏昏€?, '150','鍩庝埂灞呬繚','160','鍩庝埂灞呬繚','170','鍩庝埂灞呬繚','210', '澶变笟淇濋櫓','310', '鍩烘湰鍖荤枟', '320', '鍏姟鍛樿ˉ鍔?,'410', '宸ヤ激淇濋櫓', '510', '鐢熻偛淇濋櫓',''))) aae140 from QMCB_CX_BC21 t where t.aac002= '" + ((Ac01)li_ac01.get(0)).getAae135() + "' and t.aac008='1' and t.aac031='1' and t.aab301 not in('330499','330400') and t.aae140 in ('100','110','120','150','160''170','310','320','410','510') group by t.aab301");
/*  101 */           List<Object[]> li_ob = sQLQuery.list();
/*  102 */           String[] str = { "姝や汉宸插湪", "鍙備繚" };
/*  103 */           for (int i = 0; i < li_ob.size(); i++) {
/*  104 */             if (i == li_ob.size() - 1)
/*  105 */             { tip = String.valueOf(tip) + str[0] + ((Object[])li_ob.get(0))[0] + str[1] + ((Object[])li_ob.get(0))[1]; }
/*  106 */             else { tip = String.valueOf(tip) + str[0] + ((Object[])li_ob.get(0))[0] + str[1] + ((Object[])li_ob.get(0))[1] + ","; }
/*      */           
/*      */           } 
/*      */         } 
/*      */       } 
/*  111 */     }  return tip;
/*      */   }
/*      */ 
/*      */   
/*      */   public String getInsureInfo_4004(Long aac001) throws AppException {
/*  116 */     HBSession sess = HBUtil.getHBSession();
/*  117 */     TaskTableVS tas = new TaskTableVS();
/*  118 */     SuccDTO succdto = tas.Ybdzjspz_Pro_4004(aac001);
/*  119 */     String tip = "";
/*  120 */     if (succdto.getRet() == 0) {
/*  121 */       List<Object[]> li_ob = sess.createSQLQuery("select distinct (select aaa103 from aa10 where aaa100 = 'AAB301' and aaa102 = t.aab301) aab301,to_char(decode(t.aae140,'310','鑱屽伐鍩烘湰鍖荤枟淇濋櫓','390','鍩庝埂灞呮皯鍩烘湰鍖荤枟淇濋櫓','')) aae140 from task.psnInsureInfo_cx t where aac001 = '330499||" + 
/*      */           
/*  123 */           aac001 + "' and aae140 in (310, 390) and aac008 = 1 and AAC031 = '01' and aab301 not in ('330499', '330400')").list();
/*  124 */       String[] str = { "姝や汉宸插湪", "鍙備繚" };
/*  125 */       for (int i = 0; i < li_ob.size(); i++) {
/*  126 */         if (i == li_ob.size() - 1)
/*  127 */         { tip = String.valueOf(tip) + str[0] + ((Object[])li_ob.get(0))[0] + str[1] + ((Object[])li_ob.get(0))[1]; }
/*  128 */         else { tip = String.valueOf(tip) + str[0] + ((Object[])li_ob.get(0))[0] + str[1] + ((Object[])li_ob.get(0))[1] + ","; }
/*      */       
/*      */       } 
/*      */     } else {
/*  132 */       throw new AppException(succdto.getMsg());
/*      */     } 
/*      */ 
/*      */     
/*  136 */     return tip;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Long findlasttime(Long aac001, String aae140) throws AppException {
/*  144 */     HBSession session = HBUtil.getHBSession();
/*  145 */     Query query = session.createQuery("select  a.aae003 from Ac43 a where a.aac001=:aac001 and a.aae140=:aae140 and a.eac002='0' and a.aae017='0' and a.eac003!=0 and a.aaa115 not in ('009','029','039') order by a.aae003");
/*  146 */     query.setString("aae140", aae140);
/*  147 */     query.setLong("aac001", aac001.longValue());
/*  148 */     List<Long> aae003list = query.list();
/*  149 */     Long aae003 = Long.valueOf(0L);
/*  150 */     if (aae003list != null && !aae003list.isEmpty()) {
/*  151 */       aae003 = aae003list.get(aae003list.size() - 1);
/*      */     }
/*  153 */     return aae003;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Long findlasttime(Long aaz159) throws AppException {
/*  160 */     HBSession session = HBUtil.getHBSession();
/*  161 */     Query query = session.createQuery("select  a.aae003 from Ac43 a where a.aaz159=:aaz159 and a.eac002='0' and a.aae017='0' order by a.aae003");
/*  162 */     query.setLong("aaz159", aaz159.longValue());
/*  163 */     List<Long> aae003list = query.list();
/*  164 */     Long aae003 = Long.valueOf(0L);
/*  165 */     if (aae003list != null && !aae003list.isEmpty()) {
/*  166 */       aae003 = aae003list.get(aae003list.size() - 1);
/*      */     }
/*  168 */     return aae003;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Long getLastTime(Long aaz159, Long aac001) throws AppException {
/*  175 */     HBSession session = HBUtil.getHBSession();
/*  176 */     Query query = session.createQuery("select  a.aae003 from Ac43 a where a.aaz159=:aaz159 and a.eac002='0' and a.aae017='0' and aaa115 in ('8','4','1') order by a.aae003");
/*  177 */     query.setLong("aaz159", aaz159.longValue());
/*  178 */     List<Long> aae003list = query.list();
/*  179 */     Long aae003 = Long.valueOf(0L);
/*  180 */     if (aae003list != null && !aae003list.isEmpty()) {
/*  181 */       aae003 = aae003list.get(aae003list.size() - 1);
/*      */     } else {
/*  183 */       Query query_1 = session.createQuery("from Ica5  where aac001=:aac001 and aae001<=1997");
/*  184 */       query_1.setLong("aac001", aac001.longValue());
/*  185 */       List<Ica5> Ica5Lst = query_1.list();
/*  186 */       if (Ica5Lst != null && !Ica5Lst.isEmpty()) {
/*  187 */         Long long_1; Ica5 ica5 = Ica5Lst.get(Ica5Lst.size() - 1);
/*  188 */         Long year = ica5.getAae001();
/*  189 */         String aic079 = null;
/*  190 */         if (ica5.getAic079().toString().length() == 1) {
/*  191 */           aic079 = "0" + ica5.getAic079();
/*  192 */         } else if (ica5.getAic079().toString().length() == 2) {
/*  193 */           long_1 = ica5.getAic079();
/*      */         } 
/*  195 */         aae003 = Long.valueOf(year + long_1);
/*      */       } else {
/*  197 */         return aae003;
/*      */       } 
/*      */     } 
/*      */     
/*  201 */     return aae003;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public Long getLastTime(Long aac001, String aae140) throws AppException {
/*  207 */     HBSession session = HBUtil.getHBSession();
/*  208 */     Query query = session.createQuery("select  a.aae003 from Ac43 a,Ac02 b where b.aac001=:aac001 and b.aae140=:aae140 and a.aaz159=b.aaz159 and a.eac002='0' and a.aae017='0'  order by a.aae003");
/*  209 */     query.setLong("aac001", aac001.longValue());
/*  210 */     query.setString("aae140", aae140);
/*  211 */     List<Long> aae003list = query.list();
/*  212 */     Long aae003 = Long.valueOf(0L);
/*  213 */     if (aae003list != null && !aae003list.isEmpty()) {
/*  214 */       aae003 = aae003list.get(aae003list.size() - 1);
/*      */     }
/*  216 */     return aae003;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public int getsumTimes(Long aaz159, Long time) throws AppException {
/*  222 */     HBSession session = HBUtil.getHBSession();
/*  223 */     Query query1 = session.createQuery("select  a.aaa005 from Aa01 a where a.aaa001='JFDZZHYS'");
/*  224 */     String adds = "-" + (String)query1.uniqueResult();
/*  225 */     Long maxmonth = Long.valueOf(DateUtil.addMonths(Integer.parseInt(time.toString()), Integer.parseInt(adds)));
/*  226 */     Query query = session.createQuery("from Ac43 a where a.aaz159=:aaz159 and a.eac002='0' and a.aae017='0' and a.aae078='0' and a.aae003>:aae003 and a.aae003=:aae004 order by a.aae003");
/*  227 */     query.setLong("aaz159", aaz159.longValue());
/*  228 */     query.setLong("aae003", maxmonth.longValue());
/*  229 */     query.setLong("aae004", time.longValue());
/*  230 */     List<Ac43> aae003list = query.list();
/*  231 */     int sum = 0;
/*  232 */     if (aae003list != null && !aae003list.isEmpty()) {
/*  233 */       sum = aae003list.size();
/*      */     } else {
/*  235 */       return 0;
/*      */     } 
/*  237 */     return sum;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Double findEaa023() throws AppException {
/*  248 */     HBSession session = HBUtil.getHBSession();
/*  249 */     Query query = session.createQuery("from Aa01  where  aaa001='MEDICAL_REWAGE_RULE'");
/*  250 */     List<Aa01> list = query.list();
/*  251 */     String aaa005 = ((Aa01)list.get(0)).getAaa005();
/*  252 */     Double eaa023 = Double.valueOf(0.0D);
/*  253 */     if (aaa005.equals("1")) {
/*  254 */       Query query_aa02 = session.createQuery("from Aa02 where eaa022='95'  order by eaa021");
/*  255 */       List<Aa02> aa02list = query_aa02.list();
/*  256 */       for (int i = 0; i < aa02list.size(); i++) {
/*  257 */         eaa023 = ((Aa02)aa02list.get(aa02list.size() - 1)).getEaa023();
/*      */       }
/*      */     } 
/*  260 */     return eaa023;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<Ac43> checkac43(Long aac001, Long begintime, Long endtime, String aae140, Long aaz001) throws AppException {
/*  270 */     HBSession session = HBUtil.getHBSession();
/*  271 */     Query query = session.createQuery("from Ac43  a where a.aaz001=:aaz001 and a.aac001=:aac001 and a.aae003>=:begintime and a.aae003<=:endtime and a.aae140=:aae140 and a.aae017 = '0' and a.eac002 = '0' and a.aaa115 not in('009','029','039') order by a.aae003 ");
/*  272 */     query.setLong("aac001", aac001.longValue());
/*  273 */     query.setLong("begintime", begintime.longValue());
/*  274 */     query.setLong("endtime", endtime.longValue());
/*  275 */     query.setString("aae140", aae140);
/*  276 */     query.setLong("aaz001", aaz001.longValue());
/*  277 */     List<Ac43> ac43Lst = query.list();
/*  278 */     if (ac43Lst == null || ac43Lst.isEmpty()) {
/*  279 */       return null;
/*      */     }
/*  281 */     return ac43Lst;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Long findcuttime(Long aac001, String aae140) throws AppException {
/*  292 */     HBSession session = HBUtil.getHBSession();
/*  293 */     Query query = session.createQuery("from Ac20  a where a.aac001=:aac001 and a.aae140=:aae140 and a.aac031!='1' ");
/*  294 */     query.setLong("aac001", aac001.longValue());
/*  295 */     query.setString("aae140", aae140);
/*  296 */     List<Ac20> ac20Lst = query.list();
/*  297 */     if (ac20Lst == null || ac20Lst.isEmpty()) {
/*  298 */       return null;
/*      */     }
/*  300 */     Long aae030 = Long.valueOf(((Ac20)ac20Lst.get(0)).getAae030().toString().substring(0, 6));
/*  301 */     return aae030;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<Ac43> checkac43two(Long aac001, Long begintime, Long endtime, String aae140, Long aaz001) throws AppException {
/*  312 */     HBSession session = HBUtil.getHBSession();
/*  313 */     Query query = session.createQuery("from Ac43  a where a.aaz001=:aaz001 and a.aac001=:aac001 and a.aae003>=:begintime and a.aae003<=:endtime and a.aae140=:aae140 and  a.aae017 = '0' and a.eac002 = '0' and a.aaa115 not in('009','029','039') order by a.aae003 ");
/*  314 */     query.setLong("aac001", aac001.longValue());
/*  315 */     query.setLong("begintime", begintime.longValue());
/*  316 */     query.setLong("endtime", endtime.longValue());
/*  317 */     query.setString("aae140", aae140);
/*  318 */     query.setLong("aaz001", aaz001.longValue());
/*  319 */     List<Ac43> ac43Lst = query.list();
/*  320 */     if (ac43Lst == null || ac43Lst.isEmpty()) {
/*  321 */       return null;
/*      */     }
/*  323 */     return ac43Lst;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Ab01 checkaaz001(Long aaz001) throws AppException {
/*  334 */     HBSession session = HBUtil.getHBSession();
/*  335 */     Query query = session.createQuery(
/*  336 */         "from Ab01 a where a.aaz001=:aaz001");
/*  337 */     query.setLong("aaz001", aaz001.longValue());
/*  338 */     List<Ab01> list = query.list();
/*  339 */     if (list.size() <= 0) {
/*  340 */       throw new AppException("鍗曚綅涓嶅瓨鍦?);
/*      */     }
/*  342 */     Ab01 ab01 = list.get(0);
/*  343 */     return ab01;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<Ab02DTO> insurecheck(Long aaz001) throws AppException {
/*  353 */     HBSession session = HBUtil.getHBSession();
/*  354 */     StringBuffer sql = new StringBuffer();
/*  355 */     sql.append("Select b.aae140,b.aab033,b.aaz289,b.ezd001,b.eac086 From ab01 a,ab02 b Where a.aaz001=b.aaz001 and a.eab026!='1' and b.aab033='0' and b.aab051!='3' and  a.aaz001=" + aaz001);
/*  356 */     CommonQueryBS query = new CommonQueryBS();
/*  357 */     query.setConnection(session.connection());
/*  358 */     query.setQuerySQL(sql.toString());
/*  359 */     Vector<?> vector = query.query();
/*  360 */     Iterator<?> iterator = vector.iterator();
/*  361 */     List<Ab02DTO> list = new ArrayList<Ab02DTO>();
/*  362 */     SysCal syscal = new SysCal();
/*  363 */     Long aae035 = syscal.getOpym();
/*  364 */     if (iterator.hasNext()) {
/*  365 */       while (iterator.hasNext()) {
/*  366 */         Ab02DTO dto = new Ab02DTO();
/*  367 */         HashMap tmp = (HashMap)iterator.next();
/*  368 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/*      */         
/*  370 */         Long aaz289 = dto.getAaz289();
/*  371 */         CollectRuleDTO ruledto = getAic020ByPayBaseControl(aaz289, aae035);
/*  372 */         if (ruledto != null) {
/*  373 */           dto.setAae180_lower(ruledto.getAae180_lower());
/*  374 */           dto.setAae180_upper(ruledto.getAae180_upper());
/*      */         } else {
/*  376 */           dto.setAae180_lower(Double.valueOf(0.0D));
/*  377 */           dto.setAae180_upper(Double.valueOf(0.0D));
/*      */         } 
/*      */ 
/*      */         
/*  381 */         list.add(dto);
/*      */       } 
/*      */     } else {
/*  384 */       throw new AppException("璇ュ崟浣嶆病鏈夊弬鍔犲弻缂村弻淇濊鍒?);
/*      */     } 
/*  386 */     return list;
/*      */   }
/*      */   
/*      */   public String lastAcount(Long aac001) {
/*  390 */     HBSession sess = HBUtil.getHBSession();
/*  391 */     List<Date> li_aae079 = sess.createSQLQuery("select Max(aae079) from Ac43 where aae078='1' and aae140='12' and aac001=" + aac001).list();
/*  392 */     if (li_aae079.size() > 0 && li_aae079.get(0) != null) {
/*      */       try {
/*  394 */         return DateFactory.DateTranString(li_aae079.get(0), "yyyy-MM-dd");
/*  395 */       } catch (AppException e) {
/*      */         
/*  397 */         e.printStackTrace();
/*      */       } 
/*      */     }
/*  400 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<Ac25> checkInsuPay(Long aac001) throws AppException {
/*  411 */     HBSession session = HBUtil.getHBSession();
/*  412 */     Query query_ac25 = session.createQuery("from Ac25 where  aac001=:aac001 and aac031='1'");
/*  413 */     query_ac25.setLong("aac001", aac001.longValue());
/*  414 */     List<Ac25> list = query_ac25.list();
/*  415 */     if (list == null || list.isEmpty()) {
/*  416 */       return null;
/*      */     }
/*  418 */     List<Ac25> list1 = new ArrayList<Ac25>();
/*  419 */     for (int j = 0; j < list.size(); j++) {
/*  420 */       if (((Ac25)list.get(j)).getAae140().equals("10") || ((Ac25)list.get(j)).getAae140().equals("20")) {
/*  421 */         list1.add(list.get(j));
/*      */       }
/*      */     } 
/*  424 */     return list1;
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
/*      */   public List<Ac25> checkInsuPayFalse(Long aac001, String aae140) throws AppException {
/*  437 */     HBSession session = HBUtil.getHBSession();
/*  438 */     Query query_ac25 = session.createQuery("from Ac25 where  aac001=:aac001 and aae140=:aae140 and aac031='1'");
/*  439 */     query_ac25.setLong("aac001", aac001.longValue());
/*  440 */     query_ac25.setString("aae140", aae140);
/*  441 */     List<Ac25> list = query_ac25.list();
/*  442 */     if (list == null || list.isEmpty()) {
/*  443 */       return null;
/*      */     }
/*  445 */     return list;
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
/*      */   public List<Ac20DTO> findPersonInsureInfo(Long aac001) throws AppException {
/*  459 */     StringBuffer sql = new StringBuffer();
/*  460 */     sql.append("select a.*,c.aab004,b.aab001 from Ac25 a,Ab01 b,AE10 c where  a.aac001=" + aac001 + " and a.aaz001=b.aaz001 and a.aaz001=c.aaz001  ");
/*  461 */     HBSession sess = HBUtil.getHBSession();
/*  462 */     CommonQueryBS query = new CommonQueryBS();
/*  463 */     query.setConnection(sess.connection());
/*  464 */     query.setQuerySQL(sql.toString());
/*  465 */     Vector<?> vector = query.query();
/*  466 */     Iterator<?> iterator = vector.iterator();
/*  467 */     List<Ac20DTO> list1 = new ArrayList<Ac20DTO>();
/*  468 */     if (iterator.hasNext()) {
/*  469 */       while (iterator.hasNext()) {
/*  470 */         HashMap tmp = (HashMap)iterator.next();
/*  471 */         Ac20DTO dto = new Ac20DTO();
/*  472 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/*  473 */         list1.add(dto);
/*      */       } 
/*  475 */       return list1;
/*      */     } 
/*  477 */     throw new AppException("璇ヤ汉鍛樻病鏈夊弬鍔犲弻缂村弻淇濇垨鐩寸锛?);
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
/*      */   public List<Ac20DTO> personinsurecheck(Long aac001, Long aaz001) throws AppException {
/*  489 */     HBSession session = HBUtil.getHBSession();
/*  490 */     List<Ac20DTO> dtoLst = new ArrayList<Ac20DTO>();
/*  491 */     Query query_ac02 = session.createQuery("from Ac20 where  aac001=:aac001 and aaz001=:aaz001");
/*  492 */     query_ac02.setLong("aac001", aac001.longValue());
/*  493 */     query_ac02.setLong("aaz001", aaz001.longValue());
/*  494 */     List<Ac20> ac02Lst = query_ac02.list();
/*  495 */     if (ac02Lst != null && !ac02Lst.isEmpty()) {
/*  496 */       for (int i = 0; i < ac02Lst.size(); i++) {
/*  497 */         Ac20DTO dto = new Ac20DTO();
/*  498 */         CopyIgnoreProperty.copy(ac02Lst.get(i), dto);
/*  499 */         dtoLst.add(dto);
/*      */       } 
/*      */     } else {
/*  502 */       dtoLst = null;
/*      */     } 
/*  504 */     Query query_ea31 = session.createQuery("from Ea31 where  aac001=:aac001 and aaz001=:aaz001");
/*  505 */     query_ea31.setLong("aac001", aac001.longValue());
/*  506 */     query_ea31.setLong("aaz001", aaz001.longValue());
/*  507 */     List<Ea31> ea31Lst = query_ea31.list();
/*  508 */     if (ea31Lst != null && !ea31Lst.isEmpty()) {
/*  509 */       for (int i = 0; i < ea31Lst.size(); i++) {
/*  510 */         Ac20DTO dto = new Ac20DTO();
/*  511 */         CopyIgnoreProperty.copy(ea31Lst.get(i), dto);
/*  512 */         dtoLst.add(dto);
/*      */       } 
/*      */     }
/*      */     
/*  516 */     return dtoLst;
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
/*      */   public List<Ac20DTO> personinsurecheck(Long aac001, String aae140) throws AppException {
/*  529 */     HBSession session = HBUtil.getHBSession();
/*  530 */     List<Ac20DTO> dtoLst = new ArrayList<Ac20DTO>();
/*  531 */     Query query_ac02 = session.createQuery("from Ac20 where  aac001=:aac001 and aae140=:aae140");
/*  532 */     query_ac02.setLong("aac001", aac001.longValue());
/*  533 */     query_ac02.setString("aae140", aae140);
/*  534 */     List<Ac20> ac02Lst = query_ac02.list();
/*  535 */     if (ac02Lst != null && !ac02Lst.isEmpty()) {
/*  536 */       for (int i = 0; i < ac02Lst.size(); i++) {
/*  537 */         Ac20DTO dto = new Ac20DTO();
/*  538 */         CopyIgnoreProperty.copy(ac02Lst.get(i), dto);
/*  539 */         dtoLst.add(dto);
/*      */       } 
/*      */     } else {
/*  542 */       dtoLst = null;
/*      */     } 
/*  544 */     Query query_ea31 = session.createQuery("from Ea31 where  aac001=:aac001 and aaz001=:aae140");
/*  545 */     query_ea31.setLong("aac001", aac001.longValue());
/*  546 */     query_ea31.setString("aae140", aae140);
/*  547 */     List<Ea31> ea31Lst = query_ea31.list();
/*  548 */     if (ea31Lst != null && !ea31Lst.isEmpty()) {
/*  549 */       for (int i = 0; i < ea31Lst.size(); i++) {
/*  550 */         Ac20DTO dto = new Ac20DTO();
/*  551 */         CopyIgnoreProperty.copy(ea31Lst.get(i), dto);
/*  552 */         dtoLst.add(dto);
/*      */       } 
/*      */     }
/*      */     
/*  556 */     return dtoLst;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public int findinsurecheck(Long aac001, String aae140) throws AppException {
/*  562 */     HBSession session = HBUtil.getHBSession();
/*  563 */     Query query_ac02 = session.createQuery("from Ac02 where  aac001=:aac001 and aae140=:aae140 and aac008='1'");
/*  564 */     query_ac02.setLong("aac001", aac001.longValue());
/*  565 */     query_ac02.setString("aae140", aae140);
/*  566 */     List<Ac02> ac02Lst = query_ac02.list();
/*  567 */     int flag1 = 0;
/*  568 */     if (ac02Lst != null && !ac02Lst.isEmpty()) {
/*  569 */       flag1 = 1;
/*      */     } else {
/*  571 */       Query query_ac43 = session.createQuery("from Ac43 where  aac001=:aac001 and aae140=:aae140  and aae017 = '0' ");
/*  572 */       query_ac43.setLong("aac001", aac001.longValue());
/*  573 */       query_ac43.setString("aae140", aae140);
/*  574 */       List<Ac43> ac43Lst = query_ac43.list();
/*  575 */       if (ac43Lst != null && !ac43Lst.isEmpty()) {
/*  576 */         flag1 = 2;
/*      */       } else {
/*  578 */         flag1 = 0;
/*      */       } 
/*      */     } 
/*  581 */     return flag1;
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
/*      */   public CollectRuleDTO getAic020ByPayBaseControl(Long aaz289, Long aae035) throws AppException {
/*  599 */     HBSession sess = HBUtil.getHBSession();
/*  600 */     Query query = sess.createQuery("from Aa05 a where a.aaz289=:aaz289 and a.aae100='1'");
/*  601 */     if (aaz289 == null || aaz289.toString().equalsIgnoreCase("")) {
/*  602 */       throw new AppException("寰佹敹璐圭巼涓嶈兘涓虹┖");
/*      */     }
/*      */     
/*  605 */     query.setLong("aaz289", aaz289.longValue());
/*      */     
/*  607 */     List<Aa05> aa05Lst = query.list();
/*  608 */     Aa05 aa05 = null;
/*  609 */     if (aa05Lst.size() > 0) {
/*  610 */       aa05 = aa05Lst.get(0);
/*      */     }
/*  612 */     if (aa05 == null) {
/*  613 */       return null;
/*      */     }
/*      */     
/*  616 */     if (aa05.getAaz136() == null || aa05.getAaz136().longValue() == 0L) {
/*  617 */       return null;
/*      */     }
/*  619 */     Aa06 aa06 = (Aa06)sess.load(Aa06.class, aa05.getAaz136());
/*  620 */     if (aa06.getEaa015() == null || aa06.getEaa016() == null) {
/*  621 */       throw new AppException("鍙栦笂涓嬮檺鍊煎弬鑰冪被鍨嬪け璐?);
/*      */     }
/*  623 */     if (!"13".equalsIgnoreCase(aa05.getAae140()))
/*  624 */       aae035 = (new SysCal()).getOpym(); 
/*  625 */     YearPolicyParaBS bs = new YearPolicyParaBS();
/*      */ 
/*      */     
/*  628 */     Double aic020_upper = Double.valueOf(bs.getYearPolicyPara(aa06.getEaa015().toString(), 
/*  629 */           aae035));
/*  630 */     Double aic020_lower = Double.valueOf(bs.getYearPolicyPara(aa06.getEaa016().toString(), 
/*  631 */           aae035));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  643 */     CollectRuleDTO dto = new CollectRuleDTO();
/*  644 */     dto.setAae180_upper(aic020_upper);
/*  645 */     dto.setAae180_lower(aic020_lower);
/*  646 */     return dto;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public CollectRuleDTO getAic020ByPayBaseControldw(Long aaz289, Long aae035) throws AppException {
/*  652 */     HBSession sess = HBUtil.getHBSession();
/*  653 */     Query query = sess.createQuery("from Aa05 a where a.aaz289=:aaz289 and a.aae100='1'");
/*  654 */     if (aaz289 == null || aaz289.toString().equalsIgnoreCase("")) {
/*  655 */       throw new AppException("寰佹敹璐圭巼涓嶈兘涓虹┖");
/*      */     }
/*      */     
/*  658 */     query.setLong("aaz289", aaz289.longValue());
/*      */     
/*  660 */     List<Aa05> aa05Lst = query.list();
/*  661 */     Aa05 aa05 = null;
/*  662 */     if (aa05Lst.size() > 0) {
/*  663 */       aa05 = aa05Lst.get(0);
/*      */     }
/*  665 */     if (aa05 == null) {
/*  666 */       return null;
/*      */     }
/*      */     
/*  669 */     if (aa05.getAaz136() == null || aa05.getAaz136().longValue() == 0L) {
/*  670 */       return null;
/*      */     }
/*  672 */     Long aaz136 = null;
/*  673 */     Aa06 aa06 = null;
/*  674 */     if (aa05.getAae140().equals("20")) {
/*  675 */       aaz136 = Long.valueOf(620L);
/*  676 */     } else if (aa05.getAae140().equals("21")) {
/*  677 */       aaz136 = Long.valueOf(621L);
/*  678 */     } else if (aa05.getAae140().equals("22")) {
/*  679 */       aaz136 = Long.valueOf(622L);
/*  680 */     } else if (aa05.getAae140().equals("23")) {
/*  681 */       aaz136 = Long.valueOf(623L);
/*      */     } else {
/*  683 */       aaz136 = aa05.getAaz136();
/*      */     } 
/*      */     
/*  686 */     Query queryaa06 = sess.createQuery("from Aa06 a where a.aaz136=:aaz136 ");
/*  687 */     if (aaz136 == null || aaz136.toString().equalsIgnoreCase("")) {
/*  688 */       throw new AppException("AA06鏍稿畾瑙勫垯鍙傛暟涓嶈兘涓虹┖");
/*      */     }
/*      */     
/*  691 */     queryaa06.setLong("aaz136", aaz136.longValue());
/*      */     
/*  693 */     List<Aa06> aa06Lst = queryaa06.list();
/*  694 */     if (aa06Lst.size() > 0) {
/*  695 */       aa06 = aa06Lst.get(0);
/*      */     }
/*      */     
/*  698 */     if (aa06.getEaa015() == null || aa06.getEaa016() == null) {
/*  699 */       throw new AppException("鍙栦笂涓嬮檺鍊煎弬鑰冪被鍨嬪け璐?);
/*      */     }
/*  701 */     if (!"13".equalsIgnoreCase(aa05.getAae140())) {
/*  702 */       aae035 = (new SysCal()).getOpym();
/*      */     }
/*      */ 
/*      */     
/*  706 */     YearPolicyParaBS bs = new YearPolicyParaBS();
/*      */ 
/*      */     
/*  709 */     Double aic020_upper = Double.valueOf(bs.getYearPolicyPara(aa06.getEaa015().toString(), 
/*  710 */           aae035));
/*  711 */     Double aic020_lower = Double.valueOf(bs.getYearPolicyPara(aa06.getEaa016().toString(), 
/*  712 */           aae035));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  724 */     CollectRuleDTO dto = new CollectRuleDTO();
/*  725 */     dto.setAae180_upper(aic020_upper);
/*  726 */     dto.setAae180_lower(aic020_lower);
/*  727 */     return dto;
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
/*      */   public List<InsureDTO> getUnitsInfo(Long aaz001) throws AppException {
/*  741 */     HBSession session = HBUtil.getHBSession();
/*  742 */     Query query_ab02 = session.createQuery("from Ab02 a where a.aaz001=:aaz001 and a.aab051='1' and (aae140 in ('40','11') or aae140 like '2%') order by a.aae140,a.aaz289 asc");
/*  743 */     query_ab02.setLong("aaz001", aaz001.longValue());
/*  744 */     List<InsureDTO> list_ab02 = query_ab02.list();
/*  745 */     if (list_ab02 == null || list_ab02.size() <= 0) {
/*  746 */       throw new AppException("鍗曚綅鏃犳甯稿弬淇濓紒");
/*      */     }
/*  748 */     return list_ab02;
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
/*      */   public List<InsureDTO> getUnitsInfo(Long aaz001, String aae140, Long aaz289, String ezd001) throws AppException {
/*  761 */     HBSession session = HBUtil.getHBSession();
/*  762 */     StringBuffer sql = new StringBuffer();
/*  763 */     if (!aae140.equals("20") && !aae140.equals("23") && !aae140.equals("22")) {
/*  764 */       sql.append("Select  a.* from Ab02 a where a.aaz001=" + aaz001 + " and a.aab051='1' and a.aae140='" + aae140 + "' and a.aaz289!=" + aaz289 + " and a.aab033!='0' order by a.aaz289 asc");
/*  765 */     } else if (aae140.equals("20")) {
/*  766 */       if (ezd001.equals("29")) {
/*  767 */         sql.append("Select  a.* from Ab02 a where a.aaz001=" + aaz001 + " and a.aab051='1' and substr(a.aae140,0,1)='2' and a.aae140!='21' and a.aaz289!=" + aaz289 + " and a.aab033!='0' order by a.aaz289 asc");
/*      */       } else {
/*  769 */         sql.append("Select  a.* from Ab02 a where a.aaz001=" + aaz001 + " and a.aab051='1' and a.aae140='" + aae140 + "' and a.aaz289!=" + aaz289 + " and a.aab033!='0' order by a.aaz289 asc");
/*      */       } 
/*  771 */     } else if (aae140.equals("23") || aae140.equals("22")) {
/*  772 */       sql.append("Select  a.* from Ab02 a where a.aaz001=" + aaz001 + " and a.aab051='1' and a.aae140 in ('22','23') and a.aab033!='0' order by a.aaz289 asc");
/*      */     } 
/*  774 */     CommonQueryBS query = new CommonQueryBS();
/*  775 */     query.setConnection(session.connection());
/*  776 */     query.setQuerySQL(sql.toString());
/*  777 */     Vector<?> vector = query.query();
/*  778 */     Iterator<?> iterator = vector.iterator();
/*  779 */     List<InsureDTO> dtoLst = new ArrayList<InsureDTO>();
/*  780 */     if (iterator.hasNext()) {
/*  781 */       while (iterator.hasNext()) {
/*  782 */         HashMap tmp = (HashMap)iterator.next();
/*  783 */         InsureDTO dto = new InsureDTO();
/*  784 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/*  785 */         dtoLst.add(dto);
/*      */       } 
/*      */     } else {
/*  788 */       return null;
/*      */     } 
/*  790 */     return dtoLst;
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
/*      */   public List<UnitsInsureDTO> findUnits(Long aaz001, String eac066, Long aae035) throws AppException {
/*  802 */     StringBuffer sql = new StringBuffer();
/*  803 */     sql.append("Select distinct a.* From ab02 a  Where a.aaz001=" + aaz001 + " And a.aab051='1' And (a.aae140 Like '2%' Or a.aae140 in ('40','11')) order by a.aae140,a.aaz289 ");
/*  804 */     HBSession sess = HBUtil.getHBSession();
/*  805 */     List<Ab01> li_ab01 = sess.createQuery("from Ab01 where aaz001=" + aaz001).list();
/*  806 */     String aab019 = "";
/*  807 */     String eab014 = "";
/*  808 */     if (li_ab01.size() > 0) {
/*  809 */       aab019 = ((Ab01)li_ab01.get(0)).getAab019();
/*  810 */       eab014 = ((Ab01)li_ab01.get(0)).getEab014();
/*      */     } 
/*  812 */     CommonQueryBS query = new CommonQueryBS();
/*  813 */     query.setConnection(sess.connection());
/*  814 */     query.setQuerySQL(sql.toString());
/*  815 */     Vector<?> vector = query.query();
/*  816 */     Iterator<?> iterator = vector.iterator();
/*  817 */     List<UnitsInsureDTO> list = new ArrayList<UnitsInsureDTO>();
/*  818 */     if (iterator.hasNext()) {
/*  819 */       while (iterator.hasNext()) {
/*  820 */         HashMap tmp = (HashMap)iterator.next();
/*  821 */         UnitsInsureDTO dto = new UnitsInsureDTO();
/*  822 */         dto.setAab019(aab019);
/*  823 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/*  824 */         if (dto.getAaz289().longValue() != 1009L && dto.getAaz289().longValue() != 1010L && 
/*  825 */           dto.getAaz289().longValue() != 2009L && dto.getAaz289().longValue() != 2010L && dto.getAaz289().longValue() != 2012L) {
/*  826 */           Long aaz289 = dto.getAaz289();
/*  827 */           CollectRuleDTO ruledto = getAic020ByPayBaseControl(aaz289, aae035);
/*  828 */           if (!eab014.equals("3") && !eab014.equals("8") && dto.getAaz289().longValue() != 2201L && dto.getAaz289().longValue() != 2202L && dto.getAaz289().longValue() != 2203L && dto.getAaz289().longValue() != 2204L && 
/*  829 */             dto.getAaz289().longValue() != 2301L && dto.getAaz289().longValue() != 2302L && dto.getAaz289().longValue() != 2303L && dto.getAaz289().longValue() != 2304L) {
/*  830 */             ruledto = getAic020ByPayBaseControldw(aaz289, aae035);
/*      */           }
/*  832 */           if (ruledto != null) {
/*  833 */             dto.setAae180_lower(ruledto.getAae180_lower());
/*  834 */             dto.setAae180_upper(ruledto.getAae180_upper());
/*      */           } else {
/*  836 */             dto.setAae180_lower(Double.valueOf(0.0D));
/*  837 */             dto.setAae180_upper(Double.valueOf(0.0D));
/*      */           } 
/*      */         } 
/*      */         
/*  841 */         list.add(dto);
/*      */       } 
/*      */     } else {
/*  844 */       return null;
/*      */     } 
/*  846 */     List<UnitsInsureDTO> yblist = new ArrayList<UnitsInsureDTO>();
/*  847 */     List<UnitsInsureDTO> qtlist = new ArrayList<UnitsInsureDTO>();
/*  848 */     for (int i = 0; i < list.size(); i++) {
/*  849 */       if (((UnitsInsureDTO)list.get(i)).getAae140().startsWith("2")) {
/*  850 */         yblist.add(list.get(i));
/*      */       } else {
/*  852 */         qtlist.add(list.get(i));
/*      */       } 
/*      */     } 
/*  855 */     if (yblist != null && !yblist.isEmpty()) {
/*  856 */       qtlist.addAll(yblist);
/*      */     }
/*      */     
/*  859 */     return qtlist;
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
/*      */   public List<UnitsInsureDTO> findUnitsJB(Long aaz001, String eac066, Long aae035) throws AppException {
/*  872 */     StringBuffer sql = new StringBuffer();
/*      */ 
/*      */     
/*  875 */     sql.append("Select distinct a.* From ab02 a  Where a.aaz001=" + aaz001 + " And a.aab051='1' and aaz289 not in ('1206','1209','1706','1709')  order by a.aae140,a.aaz289 ");
/*      */ 
/*      */     
/*  878 */     HBSession sess = HBUtil.getHBSession();
/*  879 */     List<Ab01> li_ab01 = sess.createQuery("from Ab01 where aaz001=" + aaz001).list();
/*  880 */     String aab019 = "";
/*  881 */     String eab014 = "";
/*  882 */     if (li_ab01.size() > 0) {
/*  883 */       aab019 = ((Ab01)li_ab01.get(0)).getAab019();
/*  884 */       eab014 = ((Ab01)li_ab01.get(0)).getEab014();
/*      */     } 
/*  886 */     CommonQueryBS query = new CommonQueryBS();
/*  887 */     query.setConnection(sess.connection());
/*  888 */     query.setQuerySQL(sql.toString());
/*  889 */     Vector<?> vector = query.query();
/*  890 */     Iterator<?> iterator = vector.iterator();
/*  891 */     List<UnitsInsureDTO> list = new ArrayList<UnitsInsureDTO>();
/*  892 */     if (iterator.hasNext()) {
/*  893 */       while (iterator.hasNext()) {
/*  894 */         HashMap tmp = (HashMap)iterator.next();
/*  895 */         UnitsInsureDTO dto = new UnitsInsureDTO();
/*  896 */         dto.setAab019(aab019);
/*  897 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/*  898 */         if (dto.getAaz289().longValue() != 1009L && dto.getAaz289().longValue() != 1010L && 
/*  899 */           dto.getAaz289().longValue() != 2009L && dto.getAaz289().longValue() != 2010L && dto.getAaz289().longValue() != 2012L) {
/*  900 */           Long aaz289 = dto.getAaz289();
/*  901 */           CollectRuleDTO ruledto = getAic020ByPayBaseControl(aaz289, aae035);
/*  902 */           if (!eab014.equals("3") && !eab014.equals("8") && dto.getAaz289().longValue() != 2201L && dto.getAaz289().longValue() != 2202L && dto.getAaz289().longValue() != 2203L && dto.getAaz289().longValue() != 2204L && 
/*  903 */             dto.getAaz289().longValue() != 2301L && dto.getAaz289().longValue() != 2302L && dto.getAaz289().longValue() != 2303L && dto.getAaz289().longValue() != 2304L) {
/*  904 */             ruledto = getAic020ByPayBaseControldw(aaz289, aae035);
/*      */           }
/*  906 */           if (ruledto != null) {
/*  907 */             dto.setAae180_lower(ruledto.getAae180_lower());
/*  908 */             dto.setAae180_upper(ruledto.getAae180_upper());
/*      */           } else {
/*  910 */             dto.setAae180_lower(Double.valueOf(0.0D));
/*  911 */             dto.setAae180_upper(Double.valueOf(0.0D));
/*      */           } 
/*      */         } 
/*      */         
/*  915 */         list.add(dto);
/*      */       } 
/*      */     } else {
/*  918 */       return null;
/*      */     } 
/*  920 */     List<UnitsInsureDTO> yblist = new ArrayList<UnitsInsureDTO>();
/*  921 */     List<UnitsInsureDTO> qtlist = new ArrayList<UnitsInsureDTO>();
/*  922 */     for (int i = 0; i < list.size(); i++) {
/*  923 */       if (((UnitsInsureDTO)list.get(i)).getAae140().startsWith("2")) {
/*  924 */         yblist.add(list.get(i));
/*      */       } else {
/*  926 */         qtlist.add(list.get(i));
/*      */       } 
/*      */     } 
/*  929 */     if (yblist != null && !yblist.isEmpty()) {
/*  930 */       qtlist.addAll(yblist);
/*      */     }
/*      */     
/*  933 */     return qtlist;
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
/*      */   public List<UnitsInsureDTO> findUnits(Long aaz001) throws AppException {
/*  945 */     HBSession session = HBUtil.getHBSession();
/*  946 */     Query query = session.createQuery("from Ab02 where aaz001=:aaz001 and aae140='50'");
/*  947 */     query.setLong("aaz001", aaz001.longValue());
/*  948 */     List<UnitsInsureDTO> ab02Lst = query.list();
/*  949 */     if (ab02Lst != null && !ab02Lst.isEmpty()) {
/*  950 */       return ab02Lst;
/*      */     }
/*  952 */     throw new AppException("璇ュ崟浣嶆病鏈夎鍙傚姞鐨勫け涓氫繚闄╋紒");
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
/*      */   public List<UnitsInsureDTO> findUnits(Long aaz001, String aae140) throws AppException {
/*  964 */     HBSession session = HBUtil.getHBSession();
/*  965 */     SysCal syscal = new SysCal();
/*  966 */     Long aae035 = syscal.getOpym();
/*  967 */     Query query = session.createQuery("from Ab02 where aaz001=:aaz001 and aae140=:aae140 and aaz289 not in (3001,3002,3003)");
/*  968 */     query.setLong("aaz001", aaz001.longValue());
/*  969 */     query.setString("aae140", aae140);
/*  970 */     List<Ab02> ab02Lst = query.list();
/*  971 */     List<UnitsInsureDTO> newAb02Lst = new ArrayList<UnitsInsureDTO>();
/*  972 */     if (ab02Lst != null && !ab02Lst.isEmpty()) {
/*  973 */       for (int j = 0; j < ab02Lst.size(); j++) {
/*  974 */         UnitsInsureDTO dto = new UnitsInsureDTO();
/*  975 */         CopyEventBeanExtends.copy(ab02Lst.get(j), dto);
/*  976 */         CollectRuleDTO ruledto = getAic020ByPayBaseControl(dto.getAaz289(), aae035);
/*  977 */         if (ruledto != null) {
/*  978 */           dto.setAae180_lower(ruledto.getAae180_lower());
/*  979 */           dto.setAae180_upper(ruledto.getAae180_upper());
/*      */         } else {
/*  981 */           dto.setAae180_lower(Double.valueOf(0.0D));
/*  982 */           dto.setAae180_upper(Double.valueOf(0.0D));
/*      */         } 
/*  984 */         newAb02Lst.add(dto);
/*      */       } 
/*  986 */       return newAb02Lst;
/*      */     } 
/*  988 */     throw new AppException("璇ュ崟浣嶆病鏈夎鍙傚姞鐨勫伐浼や繚闄╋紒");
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
/*      */   public List<UnitsInsureDTO> findUnitstwo(Long aaz001) throws AppException {
/* 1001 */     HBSession session = HBUtil.getHBSession();
/* 1002 */     SysCal syscal = new SysCal();
/* 1003 */     Long aae035 = syscal.getOpym();
/* 1004 */     Query query = session.createQuery("from Ab02 where aaz001=:aaz001 ");
/* 1005 */     query.setLong("aaz001", aaz001.longValue());
/* 1006 */     List<Ab02> ab02Lst = query.list();
/* 1007 */     List<UnitsInsureDTO> newAb02Lst = new ArrayList<UnitsInsureDTO>();
/* 1008 */     if (ab02Lst != null && !ab02Lst.isEmpty()) {
/* 1009 */       for (int j = 0; j < ab02Lst.size(); j++) {
/* 1010 */         UnitsInsureDTO dto = new UnitsInsureDTO();
/* 1011 */         CopyEventBeanExtends.copy(ab02Lst.get(j), dto);
/* 1012 */         CollectRuleDTO ruledto = getAic020ByPayBaseControl(dto.getAaz289(), aae035);
/* 1013 */         if (ruledto != null) {
/* 1014 */           dto.setAae180_lower(ruledto.getAae180_lower());
/* 1015 */           dto.setAae180_upper(ruledto.getAae180_upper());
/*      */         } else {
/* 1017 */           dto.setAae180_lower(Double.valueOf(0.0D));
/* 1018 */           dto.setAae180_upper(Double.valueOf(0.0D));
/*      */         } 
/* 1020 */         newAb02Lst.add(dto);
/*      */       } 
/* 1022 */       return newAb02Lst;
/*      */     } 
/* 1024 */     throw new AppException("璇ュ崟浣嶆病鏈夎鍙傚姞鐨勪繚闄╋紒");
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
/*      */   public List<KeyAndValueDTO<Long, String>> getUnitsInsureInfo(Long aac001) throws AppException {
/* 1038 */     StringBuffer sql = new StringBuffer();
/* 1039 */     sql.append("select distinct a.aaz001,b.aab004 from ac20ac25 a,ae10 b,ac02 c where a.aaz001=b.aaz001 and a.aaz159=c.aaz159 and a.aac031 in ('1','2') and c.aac008='1' and a.aae140 not in ('10','30','50') and a.aac001=" + 
/*      */         
/* 1041 */         aac001);
/* 1042 */     HBSession sess = HBUtil.getHBSession();
/* 1043 */     CommonQueryBS query = new CommonQueryBS();
/* 1044 */     query.setConnection(sess.connection());
/* 1045 */     query.setQuerySQL(sql.toString());
/* 1046 */     Vector<?> vector = query.query();
/* 1047 */     if (vector.size() <= 0) {
/* 1048 */       throw new AppException("鎵句笉鍒颁汉鍛樺崟浣嶄俊鎭紒");
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1057 */     Iterator<?> iterator = vector.iterator();
/* 1058 */     List<KeyAndValueDTO<Long, String>> list = new ArrayList<KeyAndValueDTO<Long, String>>();
/* 1059 */     while (iterator.hasNext()) {
/* 1060 */       HashMap tmp = (HashMap)iterator.next();
/* 1061 */       KeyAndValueDTO<Long, String> dto = new KeyAndValueDTO();
/* 1062 */       if (tmp.containsKey("aaz001"))
/* 1063 */         dto.setKey(Long.valueOf(tmp.get("aaz001").toString())); 
/* 1064 */       if (tmp.containsKey("aab004"))
/* 1065 */         dto.setValue(tmp.get("aab004").toString()); 
/* 1066 */       list.add(dto);
/*      */     } 
/* 1068 */     return list;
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
/*      */   public List<KeyAndValueDTO<Long, String>> getUnitsInsureInfoEnd(Long aac001) throws AppException {
/* 1080 */     StringBuffer sql = new StringBuffer();
/* 1081 */     sql.append("select distinct a.aaz001,b.aab004 from ac20 a,ae10 b,ac02 c where a.aaz001=b.aaz001 and a.aaz159=c.aaz159 and c.aac008='1'  and a.aac001=" + aac001);
/* 1082 */     HBSession sess = HBUtil.getHBSession();
/* 1083 */     CommonQueryBS query = new CommonQueryBS();
/* 1084 */     query.setConnection(sess.connection());
/* 1085 */     query.setQuerySQL(sql.toString());
/* 1086 */     Vector<?> vector = query.query();
/* 1087 */     if (vector.size() <= 0) {
/* 1088 */       throw new AppException("鎵句笉鍒颁汉鍛樺崟浣嶄俊鎭紒");
/*      */     }
/* 1090 */     Iterator<?> iterator = vector.iterator();
/* 1091 */     List<KeyAndValueDTO<Long, String>> list = new ArrayList<KeyAndValueDTO<Long, String>>();
/* 1092 */     while (iterator.hasNext()) {
/* 1093 */       HashMap tmp = (HashMap)iterator.next();
/* 1094 */       KeyAndValueDTO<Long, String> dto = new KeyAndValueDTO();
/* 1095 */       if (tmp.containsKey("aaz001"))
/* 1096 */         dto.setKey(Long.valueOf(tmp.get("aaz001").toString())); 
/* 1097 */       if (tmp.containsKey("aab004"))
/* 1098 */         dto.setValue(tmp.get("aab004").toString()); 
/* 1099 */       list.add(dto);
/*      */     } 
/* 1101 */     return list;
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
/*      */   public List<KeyAndValueDTO<Long, String>> getUnitsInsureInfoAlert(Long aac001) throws AppException {
/* 1113 */     StringBuffer sql = new StringBuffer();
/* 1114 */     sql.append("select distinct a.aaz001,b.aab004 from (select * from ac20 union all select * from ac25 ) a,ae10 b,ac02 c where a.aaz001=b.aaz001 and a.aaz159=c.aaz159  and c.aac008='1' and c.eac070='0'  and a.aac001=" + aac001);
/* 1115 */     HBSession sess = HBUtil.getHBSession();
/* 1116 */     CommonQueryBS query = new CommonQueryBS();
/* 1117 */     query.setConnection(sess.connection());
/* 1118 */     query.setQuerySQL(sql.toString());
/* 1119 */     Vector<?> vector = query.query();
/* 1120 */     if (vector.size() <= 0) {
/* 1121 */       throw new AppException("鎵句笉鍒颁汉鍛樺崟浣嶄俊鎭紒");
/*      */     }
/* 1123 */     Iterator<?> iterator = vector.iterator();
/* 1124 */     List<KeyAndValueDTO<Long, String>> list = new ArrayList<KeyAndValueDTO<Long, String>>();
/* 1125 */     while (iterator.hasNext()) {
/* 1126 */       HashMap tmp = (HashMap)iterator.next();
/* 1127 */       KeyAndValueDTO<Long, String> dto = new KeyAndValueDTO();
/* 1128 */       if (tmp.containsKey("aaz001"))
/* 1129 */         dto.setKey(Long.valueOf(tmp.get("aaz001").toString())); 
/* 1130 */       if (tmp.containsKey("aab004"))
/* 1131 */         dto.setValue(tmp.get("aab004").toString()); 
/* 1132 */       list.add(dto);
/*      */     } 
/* 1134 */     return list;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<KeyAndValueDTO<Long, String>> checkaaz289() throws AppException {
/* 1144 */     HBSession session = HBUtil.getHBSession();
/* 1145 */     Query query = session.createQuery("from Aa05");
/* 1146 */     List<Aa05> aa05Lst = query.list();
/* 1147 */     List<KeyAndValueDTO<Long, String>> list = new ArrayList<KeyAndValueDTO<Long, String>>();
/* 1148 */     if (aa05Lst != null && !aa05Lst.isEmpty()) {
/* 1149 */       for (int i = 0; i < list.size(); i++) {
/* 1150 */         KeyAndValueDTO<Long, String> dto = new KeyAndValueDTO();
/* 1151 */         dto.setKey(((Aa05)aa05Lst.get(i)).getAaz289());
/* 1152 */         dto.setValue(((Aa05)aa05Lst.get(i)).getAaa044());
/* 1153 */         list.add(dto);
/*      */       } 
/*      */     } else {
/* 1156 */       throw new AppException("鏃犲緛缂磋鍒欙紒");
/*      */     } 
/* 1158 */     return list;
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
/*      */   public List<KeyAndValueDTO<Long, String>> getUnitsInfo(String eab014) throws AppException {
/* 1172 */     StringBuffer sql = new StringBuffer();
/* 1173 */     sql.append("select distinct a.aaz001,c.aab004 from ab01 a,ab02 b,ae10 c where a.aaz001=b.aaz001 and a.aaz001=c.aaz001 and b.aab051='1' and a.eab014='" + eab014 + "'");
/* 1174 */     HBSession sess = HBUtil.getHBSession();
/* 1175 */     CommonQueryBS query = new CommonQueryBS();
/* 1176 */     query.setConnection(sess.connection());
/* 1177 */     query.setQuerySQL(sql.toString());
/* 1178 */     Vector<?> vector = query.query();
/* 1179 */     if (vector.size() <= 0) {
/* 1180 */       throw new AppException("鎵句笉鍒颁汉鍛樺崟浣嶄俊鎭紒");
/*      */     }
/* 1182 */     Iterator<?> iterator = vector.iterator();
/* 1183 */     List<KeyAndValueDTO<Long, String>> list = new ArrayList<KeyAndValueDTO<Long, String>>();
/* 1184 */     while (iterator.hasNext()) {
/* 1185 */       HashMap tmp = (HashMap)iterator.next();
/* 1186 */       KeyAndValueDTO<Long, String> dto = new KeyAndValueDTO();
/* 1187 */       if (tmp.containsKey("aaz001"))
/* 1188 */         dto.setKey(Long.valueOf(tmp.get("aaz001").toString())); 
/* 1189 */       if (tmp.containsKey("aab004"))
/* 1190 */         dto.setValue(tmp.get("aab004").toString()); 
/* 1191 */       list.add(dto);
/*      */     } 
/* 1193 */     return list;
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
/*      */   public List<BatchInsureAndTerminateDTO> getPersonInfoByAaz001(Long aaz001) throws AppException {
/* 1207 */     StringBuffer sql = new StringBuffer();
/* 1208 */     sql.append("select distinct b.aac001,a.aac003,a.aae135,a.eac001,a.aac004,a.aac006,a.aac007,a.aac009,a.aac012 from ac01 a,ac20 b,ac02 c where  b.aac031 in ('1','2') and c.aac008='1'  and a.aac001=b.aac001 and b.aaz159=c.aaz159 and b.aaz001=" + 
/*      */         
/* 1210 */         aaz001);
/* 1211 */     HBSession sess = HBUtil.getHBSession();
/* 1212 */     CommonQueryBS query = new CommonQueryBS();
/* 1213 */     query.setConnection(sess.connection());
/* 1214 */     query.setQuerySQL(sql.toString());
/* 1215 */     Vector<?> vector = query.query();
/* 1216 */     Iterator<?> iterator = vector.iterator();
/* 1217 */     List<BatchInsureAndTerminateDTO> list = new ArrayList<BatchInsureAndTerminateDTO>();
/* 1218 */     if (iterator.hasNext()) {
/* 1219 */       while (iterator.hasNext()) {
/* 1220 */         HashMap tmp = (HashMap)iterator.next();
/* 1221 */         BatchInsureAndTerminateDTO dto = new BatchInsureAndTerminateDTO();
/* 1222 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 1223 */         list.add(dto);
/*      */       } 
/*      */     } else {
/* 1226 */       throw new AppException("鏃犱汉鍛樺湪璇ュ崟浣嶅弬淇濓紒");
/*      */     } 
/* 1228 */     return list;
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
/*      */   public List<BatchInsureAndTerminateDTO> checkPersonUnits(Long aaz001) throws AppException {
/* 1244 */     StringBuffer sql = new StringBuffer();
/* 1245 */     sql.append("select distinct a.aac001,a.aac003,a.aae135 from ac01 a,ac20 b where a.aac001=b.aac001 and b.aaz001=" + aaz001);
/* 1246 */     sql.append(" union All select distinct a.aac001,a.aac003,a.aae135 from ac01 a, ea31 b where a.aac001=b.aac001  and b.aaz001=" + aaz001);
/* 1247 */     HBSession sess = HBUtil.getHBSession();
/* 1248 */     CommonQueryBS query = new CommonQueryBS();
/* 1249 */     query.setConnection(sess.connection());
/* 1250 */     query.setQuerySQL(sql.toString());
/* 1251 */     Vector<?> vector = query.query();
/* 1252 */     Iterator<?> iterator = vector.iterator();
/* 1253 */     List<BatchInsureAndTerminateDTO> list = new ArrayList<BatchInsureAndTerminateDTO>();
/* 1254 */     if (iterator.hasNext()) {
/* 1255 */       while (iterator.hasNext()) {
/* 1256 */         HashMap tmp = (HashMap)iterator.next();
/* 1257 */         BatchInsureAndTerminateDTO ac01 = new BatchInsureAndTerminateDTO();
/* 1258 */         CopyIgnoreProperty.copyHashMap(tmp, ac01);
/* 1259 */         list.add(ac01);
/*      */       } 
/*      */     } else {
/* 1262 */       return null;
/*      */     } 
/* 1264 */     return list;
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
/*      */   public List<BatchInsureAndTerminateDTO> findPersonInfoByAaz001(Long aaz001) throws AppException {
/* 1277 */     StringBuffer sql = new StringBuffer();
/* 1278 */     sql.append("select distinct b.aac001,a.aac003,a.aae135,b.aaz001,b.eac066 from ac01 a,ac20ac25 b,ac02 c where  b.aac031='1' and c.aac008='1' and a.aac001=b.aac001 and b.aaz159=c.aaz159 and b.aaz001=" + 
/*      */         
/* 1280 */         aaz001);
/* 1281 */     HBSession sess = HBUtil.getHBSession();
/* 1282 */     CommonQueryBS query = new CommonQueryBS();
/* 1283 */     query.setConnection(sess.connection());
/* 1284 */     query.setQuerySQL(sql.toString());
/* 1285 */     Vector<?> vector = query.query();
/* 1286 */     if (vector.size() <= 0) {
/* 1287 */       throw new AppException("鏃犱汉鍛樺湪璇ュ崟浣嶅弬淇濓紒");
/*      */     }
/* 1289 */     Iterator<?> iterator = vector.iterator();
/* 1290 */     List<BatchInsureAndTerminateDTO> list = new ArrayList<BatchInsureAndTerminateDTO>();
/* 1291 */     while (iterator.hasNext()) {
/* 1292 */       HashMap tmp = (HashMap)iterator.next();
/* 1293 */       BatchInsureAndTerminateDTO dto = new BatchInsureAndTerminateDTO();
/* 1294 */       CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 1295 */       list.add(dto);
/*      */     } 
/* 1297 */     return list;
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
/*      */   public Ac20 checkInsure(Long aac001, String aae140, Long aaz001) throws AppException {
/* 1309 */     HBSession session = HBUtil.getHBSession();
/* 1310 */     Query query = session.createQuery("from Ac20 where aac001=:aac001 and aaz001=:aaz001 and aae140=:aae140 and aac031='1' ");
/* 1311 */     query.setLong("aac001", aac001.longValue());
/* 1312 */     query.setLong("aaz001", aaz001.longValue());
/* 1313 */     query.setString("aae140", aae140);
/* 1314 */     List<Ac20> ac20Lst = query.list();
/* 1315 */     if (ac20Lst != null && !ac20Lst.isEmpty()) {
/* 1316 */       return ac20Lst.get(0);
/*      */     }
/* 1318 */     return null;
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
/*      */   public List<InsureDTO> getUnitsInfotwo(Long aaz001) throws AppException {
/* 1333 */     HBSession session = HBUtil.getHBSession();
/* 1334 */     Query query_ab02 = session.createQuery("from Ab02 a where a.aaz001=:aaz001 and a.aab051='1' order by a.aae140,a.aaz289 asc");
/* 1335 */     query_ab02.setLong("aaz001", aaz001.longValue());
/* 1336 */     List<Ab02> list_ab02 = query_ab02.list();
/* 1337 */     List<InsureDTO> ab02Lst = new ArrayList<InsureDTO>();
/* 1338 */     if (list_ab02 == null || list_ab02.isEmpty()) {
/* 1339 */       throw new AppException("鍗曚綅鏃犳甯稿弬淇濓紒");
/*      */     }
/* 1341 */     for (int i = 0; i < list_ab02.size(); i++) {
/* 1342 */       if (!((Ab02)list_ab02.get(i)).getAae140().toString().substring(0, 1).equalsIgnoreCase("2")) {
/* 1343 */         InsureDTO dto = new InsureDTO();
/* 1344 */         CopyIgnoreProperty.copy(list_ab02.get(i), dto);
/* 1345 */         ab02Lst.add(dto);
/*      */       } 
/*      */     } 
/*      */     
/* 1349 */     if (ab02Lst != null && !ab02Lst.isEmpty()) {
/* 1350 */       return ab02Lst;
/*      */     }
/* 1352 */     throw new AppException("鍗曚綅鏃犺璋冩暣鍩烘暟鐨勯櫓绉嶏紒");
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
/*      */   public List<Ac43InfoDTO> checkAc43(Long aac001, List<Long> timeList, String aae140, Long aaz001) throws AppException {
/* 1369 */     StringBuffer sql = new StringBuffer();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1378 */     String b = "";
/* 1379 */     for (int i = 1; i <= timeList.size(); i++) {
/* 1380 */       if (i == timeList.size()) {
/* 1381 */         b = String.valueOf(b) + "'" + timeList.get(i - 1) + "'";
/*      */       } else {
/* 1383 */         b = String.valueOf(b) + "'" + timeList.get(i - 1) + "'" + ",";
/*      */       } 
/*      */     } 
/*      */     
/* 1387 */     sql.append("select sum(a.aic020) aic020,a.aac001,a.aae140,a.ezd001,a.aae003,a.aaz001 from Ac43 a where  a.aac001 in (" + 
/* 1388 */         aac001 + ") and a.aaz001=" + aaz001 + " and a.aae140=" + aae140 + "  and " + 
/* 1389 */         "a.aae003 in (" + b + ") and  a.aae017='0' and a.eac002='0' group by a.aac001 , a.aae140 , a.ezd001 , a.aae003, a.aaz001");
/* 1390 */     HBSession sess = HBUtil.getHBSession();
/* 1391 */     CommonQueryBS query = new CommonQueryBS();
/* 1392 */     query.setConnection(sess.connection());
/* 1393 */     query.setQuerySQL(sql.toString());
/* 1394 */     Vector<?> vector = query.query();
/* 1395 */     Iterator<?> iterator = vector.iterator();
/* 1396 */     List<Ac43InfoDTO> ac43List = new ArrayList<Ac43InfoDTO>();
/* 1397 */     if (iterator.hasNext()) {
/* 1398 */       while (iterator.hasNext()) {
/* 1399 */         HashMap tmp = (HashMap)iterator.next();
/* 1400 */         Ac43InfoDTO dto = new Ac43InfoDTO();
/* 1401 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 1402 */         ac43List.add(dto);
/*      */       } 
/* 1404 */       return ac43List;
/*      */     } 
/* 1406 */     return null;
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
/*      */   public List<Ac43InfoDTO> checkAc43Info(Long aac001, List<Long> timeList, String aae140, String ezd001, Long aaz001) throws AppException {
/* 1419 */     StringBuffer sql = new StringBuffer();
/* 1420 */     String b = "";
/* 1421 */     for (int i = 1; i <= timeList.size(); i++) {
/* 1422 */       if (i == timeList.size()) {
/* 1423 */         b = String.valueOf(b) + "'" + timeList.get(i - 1) + "'";
/*      */       } else {
/* 1425 */         b = String.valueOf(b) + "'" + timeList.get(i - 1) + "'" + ",";
/*      */       } 
/*      */     } 
/*      */     
/* 1429 */     sql.append("select sum(a.aic020) aic020,a.aac001,a.aae140,a.ezd001,a.aae003,a.aaz001 from Ac43 a where  a.aac001=" + 
/* 1430 */         aac001 + " and a.aaz001=" + aaz001 + " and a.aae140=" + aae140 + "  and " + 
/* 1431 */         "a.aae003 in (" + b + ") and  a.aae017='0' and a.eac002='0' group by a.aac001 , a.aae140 , a.ezd001 , a.aae003, a.aaz001");
/* 1432 */     HBSession sess = HBUtil.getHBSession();
/* 1433 */     CommonQueryBS query = new CommonQueryBS();
/* 1434 */     query.setConnection(sess.connection());
/* 1435 */     query.setQuerySQL(sql.toString());
/* 1436 */     Vector<?> vector = query.query();
/* 1437 */     Iterator<?> iterator = vector.iterator();
/* 1438 */     List<Ac43InfoDTO> ac43List = new ArrayList<Ac43InfoDTO>();
/* 1439 */     if (iterator.hasNext()) {
/* 1440 */       while (iterator.hasNext()) {
/* 1441 */         HashMap tmp = (HashMap)iterator.next();
/* 1442 */         Ac43InfoDTO dto = new Ac43InfoDTO();
/* 1443 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 1444 */         ac43List.add(dto);
/*      */       } 
/* 1446 */       return ac43List;
/*      */     } 
/* 1448 */     return null;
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
/*      */   public List<Ac43InfoDTO> checkAc43Aae140(Long aac001, String aae140) throws AppException {
/* 1460 */     HBSession session = HBUtil.getHBSession();
/* 1461 */     Query query = session.createQuery("from Ac43 a where a.aac001=:aac001 and a.aae140=:aae140 and a.aae017='0'");
/* 1462 */     query.setLong("aac001", aac001.longValue());
/* 1463 */     query.setString("aae140", aae140);
/* 1464 */     List<Ac43InfoDTO> ac43Lst = query.list();
/* 1465 */     if (ac43Lst == null || ac43Lst.isEmpty()) {
/* 1466 */       return null;
/*      */     }
/* 1468 */     return ac43Lst;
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
/*      */   public List<Ac02DTO> yltxcheck(Long aac001) throws AppException {
/* 1480 */     StringBuffer sql = new StringBuffer();
/* 1481 */     sql.append("select a.aac006,a.aac004,b.* from ac01 a,ac02 b where a.aac001=b.aac001 and b.aac008='1' and b.eac070='0' and b.aae140 in ('10','11') and a.aac001=" + aac001);
/* 1482 */     HBSession sess = HBUtil.getHBSession();
/* 1483 */     CommonQueryBS query = new CommonQueryBS();
/* 1484 */     query.setConnection(sess.connection());
/* 1485 */     query.setQuerySQL(sql.toString());
/* 1486 */     Vector<?> vector = query.query();
/* 1487 */     Iterator<?> iterator = vector.iterator();
/* 1488 */     List<Ac02DTO> ac02Lst = new ArrayList<Ac02DTO>();
/* 1489 */     if (iterator.hasNext()) {
/* 1490 */       while (iterator.hasNext()) {
/* 1491 */         HashMap tmp = (HashMap)iterator.next();
/* 1492 */         Ac02DTO dto = new Ac02DTO();
/* 1493 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 1494 */         ac02Lst.add(dto);
/*      */       } 
/* 1496 */       return ac02Lst;
/*      */     } 
/* 1498 */     return null;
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
/*      */   public List<Ica5DTO> getIca5Info(Long aac001, String aae140) throws AppException {
/* 1510 */     StringBuffer sql = new StringBuffer();
/* 1511 */     sql.append("select a.*,b.aab001,c.aab004 from Ica5 a,ab01 b,ae10 c where a.aaz001=b.aaz001 and b.aaz001=c.aaz001 and a.aac001=" + aac001);
/* 1512 */     if (!aae140.equals("") && aae140 != null) {
/* 1513 */       sql.append(" and a.aae140='" + aae140 + "'");
/*      */     }
/* 1515 */     HBSession sess = HBUtil.getHBSession();
/* 1516 */     CommonQueryBS query = new CommonQueryBS();
/* 1517 */     query.setConnection(sess.connection());
/* 1518 */     query.setQuerySQL(sql.toString());
/* 1519 */     Vector<?> vector = query.query();
/* 1520 */     Iterator<?> iterator = vector.iterator();
/* 1521 */     List<Ica5DTO> Ica5Lst = new ArrayList<Ica5DTO>();
/* 1522 */     if (iterator.hasNext()) {
/* 1523 */       while (iterator.hasNext()) {
/* 1524 */         HashMap tmp = (HashMap)iterator.next();
/* 1525 */         Ica5DTO dto = new Ica5DTO();
/* 1526 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 1527 */         if (dto.getAae001().intValue() < 1998) {
/* 1528 */           Ica5Lst.add(dto);
/*      */         }
/*      */       } 
/*      */       
/* 1532 */       return Ica5Lst;
/*      */     } 
/* 1534 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<Ac23DTO> findStopInfo(String aac001) throws AppException {
/* 1545 */     StringBuffer sql = new StringBuffer();
/* 1546 */     sql.append("select b.aaz308,b.aaz002,b.aac001,b.eac159,b.eac160,b.ead164,a.eac001,a.aae135,a.aac003,b.aae030  from ac01 a,ac23 b where b.ead164='0' and a.aac001=b.aac001");
/* 1547 */     if (!aac001.equals("") && aac001 != null) {
/* 1548 */       sql.append(" and a.aac001=" + Long.valueOf(aac001));
/*      */     }
/* 1550 */     HBSession sess = HBUtil.getHBSession();
/* 1551 */     CommonQueryBS query = new CommonQueryBS();
/* 1552 */     query.setConnection(sess.connection());
/* 1553 */     query.setQuerySQL(sql.toString());
/* 1554 */     Vector<?> vector = query.query();
/* 1555 */     Iterator<?> iterator = vector.iterator();
/* 1556 */     List<Ac23DTO> ac23Lst = new ArrayList<Ac23DTO>();
/* 1557 */     if (iterator.hasNext()) {
/* 1558 */       while (iterator.hasNext()) {
/* 1559 */         HashMap tmp = (HashMap)iterator.next();
/* 1560 */         Ac23DTO dto = new Ac23DTO();
/* 1561 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 1562 */         ac23Lst.add(dto);
/*      */       } 
/* 1564 */       return ac23Lst;
/*      */     } 
/* 1566 */     return null;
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
/*      */   public Ac23 findStopInfo(Long aaz308) throws AppException {
/* 1578 */     HBSession session = HBUtil.getHBSession();
/* 1579 */     Query query = session.createQuery("from Ac23 a where a.aaz308=:aaz308");
/* 1580 */     query.setLong("aaz308", aaz308.longValue());
/* 1581 */     Ac23 ac23 = (Ac23)query.uniqueResult();
/* 1582 */     return ac23;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Long findOPSENO(Long aaz002) throws AppException {
/* 1593 */     StringBuffer sql = new StringBuffer();
/* 1594 */     sql.append("select a.OPSENO  from operationaudit a where a.SENO=" + aaz002);
/* 1595 */     HBSession sess = HBUtil.getHBSession();
/* 1596 */     CommonQueryBS query = new CommonQueryBS();
/* 1597 */     query.setConnection(sess.connection());
/* 1598 */     query.setQuerySQL(sql.toString());
/* 1599 */     Vector<?> vector = query.query();
/* 1600 */     Iterator<?> iterator = vector.iterator();
/* 1601 */     Long OPSENO = Long.valueOf(0L);
/* 1602 */     if (iterator.hasNext()) {
/* 1603 */       while (iterator.hasNext()) {
/* 1604 */         HashMap tmp = (HashMap)iterator.next();
/* 1605 */         OPSENO = Long.valueOf(tmp.get("opseno").toString());
/*      */       } 
/*      */     }
/* 1608 */     return OPSENO;
/*      */   }
/*      */ 
/*      */   
/*      */   public List<Aa05> getAaz289too(String aae140) throws AppException {
/* 1613 */     HBSession sess = HBUtil.getHBSession();
/* 1614 */     Query query = sess.createQuery("from Aa05 a where a.aae140=:aae140");
/* 1615 */     query.setString("aae140", aae140);
/* 1616 */     List<Aa05> aa05Lst = query.list();
/* 1617 */     if (aa05Lst == null || aa05Lst.isEmpty()) {
/* 1618 */       throw new AppException("鏃犲緛缂磋鍒?);
/*      */     }
/* 1620 */     return aa05Lst;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public Long getaic079all(Long aac001, String aae140) throws AppException {
/* 1626 */     HBSession session = HBUtil.getHBSession();
/* 1627 */     CommonQueryBS query2 = new CommonQueryBS();
/* 1628 */     query2.setConnection(session.connection());
/* 1629 */     query2.setQuerySQL("select nvl(sum(aic079),0) as aic079 from Ica5 where aac001=" + aac001 + " and aae140='" + aae140 + "'  and aae001<1998");
/* 1630 */     Vector<?> vector1 = query2.query();
/* 1631 */     Iterator<?> iterator1 = vector1.iterator();
/* 1632 */     Long tong = Long.valueOf(0L);
/* 1633 */     while (iterator1.hasNext()) {
/* 1634 */       HashMap tmp = (HashMap)iterator1.next();
/* 1635 */       tong = Long.valueOf(tmp.get("aic079").toString());
/*      */     } 
/*      */     
/* 1638 */     StringBuffer sql = new StringBuffer();
/* 1639 */     sql.append("select nvl(sum(a.eac003),0) sum from Ac43 a where aac001=" + aac001 + " and aae140='" + aae140 + "'  and a.eac002 = '0' and a.aae017='0' and a.aae078<>'0'");
/* 1640 */     CommonQueryBS query1 = new CommonQueryBS();
/* 1641 */     query1.setConnection(session.connection());
/* 1642 */     query1.setQuerySQL(sql.toString());
/* 1643 */     Vector<?> vector = query1.query();
/* 1644 */     Iterator<?> iterator = vector.iterator();
/* 1645 */     Long sum = Long.valueOf(0L);
/* 1646 */     while (iterator.hasNext()) {
/* 1647 */       HashMap tmp = (HashMap)iterator.next();
/* 1648 */       sum = Long.valueOf(tmp.get("sum").toString());
/*      */     } 
/* 1650 */     return Long.valueOf(tong.longValue() + sum.longValue());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Double getEic008all(Long aac001, String aae140) throws AppException {
/* 1657 */     HBSession sess = HBUtil.getHBSession();
/* 1658 */     String hql = "from Ac43 a where a.aac001=:aac001 and a.aae140=:aae140 and a.aae078<>'0' and a.eac002 = '0' and a.aae017 = '0'";
/* 1659 */     Query query = sess.createQuery(hql);
/* 1660 */     query.setLong("aac001", aac001.longValue());
/* 1661 */     query.setString("aae140", aae140);
/* 1662 */     List<Ac43> list = query.list();
/*      */     
/* 1664 */     double aae022 = 0.0D;
/* 1665 */     for (Ac43 a : list)
/*      */     {
/* 1667 */       aae022 = Arith.add(a.getAae022().doubleValue(), aae022);
/*      */     }
/*      */     
/* 1670 */     aae022 = Arith.mul(aae022, 0.3D);
/* 1671 */     DecimalFormat df = new DecimalFormat(".##");
/* 1672 */     aae022 = Double.valueOf(df.format(aae022)).doubleValue();
/* 1673 */     return Double.valueOf(aae022);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public KeyAndValueDTO<Double, Long> getCalcAvgWageIndex(Long aac001, Long aae042, String eac044) throws AppException {
/* 1684 */     KeyAndValueDTO<Double, Long> dto = new KeyAndValueDTO();
/* 1685 */     HBSession sess = HBUtil.getHBSession();
/* 1686 */     Query query = sess.createQuery("from Ac02 a where a.aac001=:aac001 and a.aae140 in ('10','11') and a.eac070='0' and aac008='4'");
/* 1687 */     query.setLong("aac001", aac001.longValue());
/* 1688 */     List<Ac02> ac02Lst = query.list();
/* 1689 */     Double eac014 = Double.valueOf(0.0D);
/* 1690 */     Long aab050 = Long.valueOf(0L);
/* 1691 */     if (ac02Lst != null && !ac02Lst.isEmpty()) {
/* 1692 */       Long aaz159 = ((Ac02)ac02Lst.get(0)).getAaz159();
/* 1693 */       Long aic001 = ((Ac02)ac02Lst.get(0)).getAic001();
/* 1694 */       aab050 = ((Ac02)ac02Lst.get(0)).getAab050();
/* 1695 */       Long aae004 = Long.valueOf(0L);
/*      */       
/* 1697 */       if (aic001 == null) {
/* 1698 */         aic001 = Long.valueOf(0L);
/*      */       }
/* 1700 */       Long lasttime = Long.valueOf(getLastTime(aaz159, aac001).longValue());
/* 1701 */       if (lasttime.longValue() > aae042.longValue()) {
/* 1702 */         aae004 = Long.valueOf(String.valueOf(lasttime.toString().substring(0, 4)) + "01");
/*      */       } else {
/* 1704 */         aae004 = Long.valueOf(String.valueOf(aae042.toString().substring(0, 4)) + "01");
/*      */       } 
/*      */ 
/*      */       
/* 1708 */       Double eac015 = getCalcAvgWageTow(aac001, aaz159, aae004, aic001);
/*      */ 
/*      */       
/* 1711 */       Query query1 = sess.createQuery("from Aa02 where eaa022='02' and eaa021<=" + aae004 + " order by eaa021");
/* 1712 */       List<Aa02> aa02Lst = query1.list();
/* 1713 */       Aa02 aa02 = aa02Lst.get(aa02Lst.size() - 1);
/* 1714 */       Double aae005 = Double.valueOf(Arith.div(aa02.getEaa023().doubleValue(), 12.0D, 2));
/* 1715 */       Double aae006 = Double.valueOf(Arith.mul(aae005.doubleValue(), eac015.doubleValue()));
/*      */       
/* 1717 */       if (eac044.equalsIgnoreCase("03")) {
/* 1718 */         Long long_1 = getEac003Sum(aac001, "1");
/* 1719 */         Long long_2 = Long.valueOf(long_1.longValue() + aic001.longValue());
/* 1720 */         if (long_2.longValue() == 0L) {
/* 1721 */           dto.setKey(Double.valueOf(0.0D));
/* 1722 */           dto.setValue(aab050);
/* 1723 */           return dto;
/*      */         } 
/* 1725 */         Double double_ = Double.valueOf((Integer.parseInt(long_2.toString()) / 12));
/* 1726 */         eac014 = Double.valueOf(Arith.mul(double_.doubleValue(), aae006.doubleValue()));
/* 1727 */         dto.setKey(eac014);
/* 1728 */         dto.setValue(aab050);
/* 1729 */         return dto;
/*      */       } 
/*      */       
/* 1732 */       Long month = getEac003Sum(aac001, "2");
/* 1733 */       Long sum = Long.valueOf(month.longValue() + aic001.longValue());
/* 1734 */       Query query2 = sess.createQuery("from Aa02 where eaa022='02' and eaa021<=199701 order by eaa021");
/* 1735 */       List<Aa02> aa02Lst2 = query2.list();
/* 1736 */       Aa02 aa02_2 = aa02Lst2.get(aa02Lst2.size() - 1);
/* 1737 */       Double aae005_2 = Double.valueOf(Arith.div(aa02_2.getEaa023().doubleValue(), 12.0D, 2));
/* 1738 */       Double aae006_2 = Double.valueOf(Arith.mul(aae005_2.doubleValue(), eac015.doubleValue()));
/* 1739 */       Double eac014_1 = Double.valueOf(0.0D);
/* 1740 */       Double eac014_2 = Double.valueOf(0.0D);
/* 1741 */       if (sum.longValue() != 0L) {
/* 1742 */         Double double_ = Double.valueOf((Integer.parseInt(sum.toString()) / 12));
/* 1743 */         eac014_1 = Double.valueOf(Arith.mul(Arith.mul(double_.doubleValue(), aae006_2.doubleValue()), 2.0D));
/*      */       } 
/* 1745 */       Long month_2 = getEac003Sum(aac001, "3");
/* 1746 */       Double year = Double.valueOf((Integer.parseInt(month_2.toString()) / 12));
/* 1747 */       eac014_2 = Double.valueOf(Arith.mul(year.doubleValue(), aae006.doubleValue()));
/* 1748 */       eac014 = Double.valueOf(eac014_1.doubleValue() + eac014_2.doubleValue());
/* 1749 */       dto.setKey(eac014);
/* 1750 */       dto.setValue(aab050);
/* 1751 */       return dto;
/*      */     } 
/*      */ 
/*      */     
/* 1755 */     dto.setKey(Double.valueOf(0.0D));
/* 1756 */     dto.setValue(aab050);
/* 1757 */     return dto;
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
/*      */   public Long getEac003Sum(Long aac001, String flag) throws AppException {
/* 1770 */     HBSession sess = HBUtil.getHBSession();
/* 1771 */     StringBuffer sql = new StringBuffer();
/* 1772 */     if (flag.equals("1")) {
/* 1773 */       sql.append("select nvl(sum(eac003),0) eac003 from ic13 where aac001=" + aac001);
/* 1774 */     } else if (flag.equals("2")) {
/* 1775 */       sql.append("select nvl(sum(eac003),0) eac003 from ic13 where aae001<=1997 and aac001=" + aac001);
/* 1776 */     } else if (flag.equals("3")) {
/* 1777 */       sql.append("select nvl(sum(eac003),0) eac003 from ic13 where aae001>=1998 and aac001=" + aac001);
/*      */     } 
/* 1779 */     CommonQueryBS query2 = new CommonQueryBS();
/* 1780 */     query2.setConnection(sess.connection());
/* 1781 */     query2.setQuerySQL(sql.toString());
/* 1782 */     Vector<?> vector = query2.query();
/* 1783 */     Iterator<?> iterator1 = vector.iterator();
/* 1784 */     Long month = Long.valueOf(0L);
/* 1785 */     if (iterator1.hasNext()) {
/* 1786 */       while (iterator1.hasNext()) {
/* 1787 */         HashMap tmp = (HashMap)iterator1.next();
/* 1788 */         month = Long.valueOf(tmp.get("eac003").toString());
/*      */       } 
/*      */     }
/* 1791 */     return month;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Double getCalcAvgWageTow(Long aac001, Long aaz159, Long aae042, Long aic001) throws AppException {
/* 1801 */     String field = "sbp_benefitpay.F_CalcAvgWageIndexJob( " + aac001 + "," + aaz159 + "," + aic001 + "," + aae042 + ")";
/* 1802 */     String avgWage = HBUtil.getValueFromTab(field, "dual", "");
/* 1803 */     if (avgWage == null || avgWage.equals("")) {
/* 1804 */       return Double.valueOf("0");
/*      */     }
/*      */     
/* 1807 */     return Double.valueOf(avgWage);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean checkJBInsure(Long aac001) throws AppException {
/* 1814 */     HBSession sess = HBUtil.getHBSession();
/* 1815 */     Query query = sess.createQuery("from Ac02 where aac001=:aac001 and aae140='12' and aac008='1'");
/* 1816 */     query.setLong("aac001", aac001.longValue());
/* 1817 */     List<Ac02> ac02Lst = query.list();
/* 1818 */     if (ac02Lst != null && !ac02Lst.isEmpty()) {
/* 1819 */       return true;
/*      */     }
/* 1821 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<Ac20DTO> checkPersonInsure(Long aac001, Long aaz001) throws AppException {
/* 1828 */     StringBuffer sql = new StringBuffer();
/* 1829 */     sql.append("select * from ac20 where aac001=" + aac001 + " and aae140 in('11','20','40') and aac031 in ('1','2')");
/* 1830 */     HBSession sess = HBUtil.getHBSession();
/* 1831 */     CommonQueryBS query = new CommonQueryBS();
/* 1832 */     query.setConnection(sess.connection());
/* 1833 */     query.setQuerySQL(sql.toString());
/* 1834 */     Vector<?> vector = query.query();
/* 1835 */     Iterator<?> iterator = vector.iterator();
/* 1836 */     List<Ac20DTO> list = new ArrayList<Ac20DTO>();
/* 1837 */     if (iterator.hasNext()) {
/* 1838 */       while (iterator.hasNext()) {
/* 1839 */         HashMap tmp = (HashMap)iterator.next();
/* 1840 */         Ac20DTO dto = new Ac20DTO();
/* 1841 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 1842 */         list.add(dto);
/*      */       } 
/*      */     } else {
/* 1845 */       return null;
/*      */     } 
/* 1847 */     return list;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean syqfcheck(Long aaz159, Long aae030) throws AppException {
/* 1858 */     HBSession sess = HBUtil.getHBSession();
/* 1859 */     SysCal syscal = new SysCal();
/* 1860 */     Long maxmonth = Long.valueOf(DateUtil.addMonths(Integer.parseInt(syscal.getOpym().toString()), -2));
/* 1861 */     Query query = sess.createQuery("from Ac43 where aaz159=:aaz159 and aae017='0' and eac002='0' and aae078='0' and aae003<:aae003");
/* 1862 */     query.setLong("aaz159", aaz159.longValue());
/* 1863 */     query.setLong("aae003", maxmonth.longValue());
/* 1864 */     List<Ac43DTO> ac43Lst = query.list();
/* 1865 */     if (ac43Lst != null && !ac43Lst.isEmpty()) {
/* 1866 */       return true;
/*      */     }
/* 1868 */     return false;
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
/*      */   public KeyAndValueDTO<Long, String> checkac20(Long aac001, String aae140) throws AppException {
/* 1880 */     HBSession sess = HBUtil.getHBSession();
/*      */     
/* 1882 */     StringBuffer sql = new StringBuffer();
/* 1883 */     sql.append("select * from Ac20ac25  where aac001=" + aac001 + " and aac031 in('1','2') and aae140='" + aae140 + "'");
/* 1884 */     CommonQueryBS query = new CommonQueryBS();
/* 1885 */     query.setConnection(sess.connection());
/* 1886 */     query.setQuerySQL(sql.toString());
/* 1887 */     Vector<?> vector = query.query();
/* 1888 */     Iterator<?> iterator = vector.iterator();
/* 1889 */     if (iterator.hasNext()) {
/* 1890 */       KeyAndValueDTO<Long, String> dto = new KeyAndValueDTO();
/* 1891 */       while (iterator.hasNext()) {
/* 1892 */         HashMap tmp = (HashMap)iterator.next();
/* 1893 */         Ac20DTO ac20dto = new Ac20DTO();
/* 1894 */         CopyIgnoreProperty.copyHashMap(tmp, ac20dto);
/* 1895 */         dto.setKey(ac20dto.getAae030());
/* 1896 */         dto.setValue(CodeManager.getValueByCode("AAE140", aae140));
/*      */       } 
/* 1898 */       return dto;
/*      */     } 
/* 1900 */     return null;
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
/*      */   public List<KeyAndValueDTO<Long, String>> checkac20Lst(Long aac001, List<String> aae140Lst) throws AppException {
/* 1913 */     String a = "";
/* 1914 */     for (int i = 1; i <= aae140Lst.size(); i++) {
/* 1915 */       if (i == aae140Lst.size()) {
/* 1916 */         a = String.valueOf(a) + "'" + (String)aae140Lst.get(i - 1) + "'";
/*      */       } else {
/* 1918 */         a = String.valueOf(a) + "'" + (String)aae140Lst.get(i - 1) + "',";
/*      */       } 
/*      */     } 
/*      */     
/* 1922 */     StringBuffer sql = new StringBuffer();
/* 1923 */     sql.append("Select a.aae030,a.aae140 From ac20 a Where  a.aac001 =" + aac001 + "  And a.aae140 In (" + a + ")  and a.aac031 in ('1','2') ");
/* 1924 */     HBSession sess = HBUtil.getHBSession();
/* 1925 */     CommonQueryBS query = new CommonQueryBS();
/* 1926 */     query.setConnection(sess.connection());
/* 1927 */     query.setQuerySQL(sql.toString());
/* 1928 */     Vector<?> vector = query.query();
/* 1929 */     Iterator<?> iterator = vector.iterator();
/* 1930 */     List<KeyAndValueDTO<Long, String>> ac20Lst = new ArrayList<KeyAndValueDTO<Long, String>>();
/* 1931 */     if (iterator.hasNext()) {
/* 1932 */       while (iterator.hasNext()) {
/* 1933 */         HashMap tmp = (HashMap)iterator.next();
/* 1934 */         KeyAndValueDTO<Long, String> dto = new KeyAndValueDTO();
/* 1935 */         dto.setKey(Long.valueOf(tmp.get("aae030").toString()));
/* 1936 */         dto.setValue(CodeManager.getValueByCode("AAE140", tmp.get("aae140").toString()));
/* 1937 */         ac20Lst.add(dto);
/*      */       } 
/*      */     } else {
/* 1940 */       return null;
/*      */     } 
/* 1942 */     return ac20Lst;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<Ac43DTO> getAc43Lst(Long aac001) throws AppException {
/* 1952 */     HBSession sess = HBUtil.getHBSession();
/* 1953 */     Query query = sess.createQuery("from Ac43 where aac001=:aac001 and aae017='0' and eac002='0'  and ezd001 in ('20','24','27')");
/* 1954 */     query.setLong("aac001", aac001.longValue());
/* 1955 */     List<Ac43DTO> ac43Lst = query.list();
/* 1956 */     if (ac43Lst != null && !ac43Lst.isEmpty()) {
/* 1957 */       return ac43Lst;
/*      */     }
/* 1959 */     return null;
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
/*      */   public boolean checkac23(Long aac001) throws AppException {
/* 1972 */     HBSession sess = HBUtil.getHBSession();
/* 1973 */     Query query = sess.createQuery("from Ac23 where aac001=:aac001 ");
/* 1974 */     query.setLong("aac001", aac001.longValue());
/* 1975 */     List<Ac23> ac23Lst = query.list();
/* 1976 */     if (ac23Lst != null && !ac23Lst.isEmpty()) {
/* 1977 */       return true;
/*      */     }
/* 1979 */     return false;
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
/*      */   public InsureAlertTimeDTO findAc02Info(Long aac001) throws AppException {
/* 1991 */     StringBuffer sql = new StringBuffer();
/* 1992 */     sql.append("select a.aaz159,b.aaz157,a.aae030 aae030c,a.aae206,a.aac033,b.aae030 aae030j from ac02 a,ac20 b where a.aaz159=b.aaz159 and a.aae140 in ('10','11') and a.aac001=" + aac001);
/* 1993 */     HBSession sess = HBUtil.getHBSession();
/* 1994 */     CommonQueryBS query = new CommonQueryBS();
/* 1995 */     query.setConnection(sess.connection());
/* 1996 */     query.setQuerySQL(sql.toString());
/* 1997 */     Vector<?> vector = query.query();
/* 1998 */     Iterator<?> iterator = vector.iterator();
/* 1999 */     InsureAlertTimeDTO dto = new InsureAlertTimeDTO();
/* 2000 */     if (iterator.hasNext()) {
/* 2001 */       while (iterator.hasNext()) {
/* 2002 */         HashMap tmp = (HashMap)iterator.next();
/* 2003 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/*      */       } 
/* 2005 */       return dto;
/*      */     } 
/* 2007 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<Ac20DTO> checkAaz001now(Long aac001, Long aaz001) throws AppException {
/* 2014 */     HBSession session = HBUtil.getHBSession();
/* 2015 */     List<Ac20DTO> dtoLst = new ArrayList<Ac20DTO>();
/* 2016 */     Query query_ac02 = session.createQuery("from Ac20 where  aac001=:aac001 and aaz001=:aaz001 and aae140 in ('10','11') and aac031 in('1','2')");
/* 2017 */     query_ac02.setLong("aac001", aac001.longValue());
/* 2018 */     query_ac02.setLong("aaz001", aaz001.longValue());
/* 2019 */     List<Ac20> ac02Lst = query_ac02.list();
/* 2020 */     if (ac02Lst != null && !ac02Lst.isEmpty()) {
/* 2021 */       for (int i = 0; i < ac02Lst.size(); i++) {
/* 2022 */         Ac20DTO dto = new Ac20DTO();
/* 2023 */         CopyIgnoreProperty.copy(ac02Lst.get(i), dto);
/* 2024 */         dtoLst.add(dto);
/*      */       } 
/*      */     } else {
/* 2027 */       dtoLst = null;
/*      */     } 
/*      */     
/* 2030 */     return dtoLst;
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
/*      */   public List<KeyAndValueDTO<Long, String>> checkac20Lsttwo(Long aac001, List<Long> aaz289List) throws AppException {
/* 2043 */     String a = "";
/* 2044 */     for (int i = 1; i <= aaz289List.size(); i++) {
/* 2045 */       if (i == aaz289List.size()) {
/* 2046 */         a = String.valueOf(a) + aaz289List.get(i - 1);
/*      */       } else {
/* 2048 */         a = String.valueOf(a) + aaz289List.get(i - 1) + ",";
/*      */       } 
/*      */     } 
/*      */     
/* 2052 */     StringBuffer sql = new StringBuffer();
/* 2053 */     sql.append("Select a.aae030,a.aae140 From ac20 a Where  a.aac001 =" + aac001 + "  And a.aaz289 In (" + a + ")  and a.aac031 in ('1','2') ");
/* 2054 */     HBSession sess = HBUtil.getHBSession();
/* 2055 */     CommonQueryBS query = new CommonQueryBS();
/* 2056 */     query.setConnection(sess.connection());
/* 2057 */     query.setQuerySQL(sql.toString());
/* 2058 */     Vector<?> vector = query.query();
/* 2059 */     Iterator<?> iterator = vector.iterator();
/* 2060 */     List<KeyAndValueDTO<Long, String>> ac20Lst = new ArrayList<KeyAndValueDTO<Long, String>>();
/* 2061 */     if (iterator.hasNext()) {
/* 2062 */       while (iterator.hasNext()) {
/* 2063 */         HashMap tmp = (HashMap)iterator.next();
/* 2064 */         KeyAndValueDTO<Long, String> dto = new KeyAndValueDTO();
/* 2065 */         dto.setKey(Long.valueOf(tmp.get("aae030").toString()));
/* 2066 */         dto.setValue(CodeManager.getValueByCode("AAE140", tmp.get("aae140").toString()));
/* 2067 */         ac20Lst.add(dto);
/*      */       } 
/*      */     } else {
/* 2070 */       return null;
/*      */     } 
/* 2072 */     return ac20Lst;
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
/*      */   public List<KeyAndValueDTO<Long, String>> checkac20LstThree(Long aac001) throws AppException {
/* 2085 */     StringBuffer sql = new StringBuffer();
/* 2086 */     sql.append("Select a.aae030,a.aae140 From ac20 a Where  a.aac001 =" + aac001 + "  And a.aae140 In ('10','11')  and a.aac031 in ('1','2') ");
/* 2087 */     HBSession sess = HBUtil.getHBSession();
/* 2088 */     CommonQueryBS query = new CommonQueryBS();
/* 2089 */     query.setConnection(sess.connection());
/* 2090 */     query.setQuerySQL(sql.toString());
/* 2091 */     Vector<?> vector = query.query();
/* 2092 */     Iterator<?> iterator = vector.iterator();
/* 2093 */     List<KeyAndValueDTO<Long, String>> ac20Lst = new ArrayList<KeyAndValueDTO<Long, String>>();
/* 2094 */     if (iterator.hasNext()) {
/* 2095 */       while (iterator.hasNext()) {
/* 2096 */         HashMap tmp = (HashMap)iterator.next();
/* 2097 */         KeyAndValueDTO<Long, String> dto = new KeyAndValueDTO();
/* 2098 */         dto.setKey(Long.valueOf(tmp.get("aae030").toString()));
/* 2099 */         dto.setValue(CodeManager.getValueByCode("AAE140", tmp.get("aae140").toString()));
/* 2100 */         ac20Lst.add(dto);
/*      */       } 
/*      */     } else {
/* 2103 */       return null;
/*      */     } 
/* 2105 */     return ac20Lst;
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
/*      */   public List<BatchInsureAndTerminateDTO> getPersonInfoByAaz001(Long aaz001, List<InsureDTO> dtoLst) throws AppException {
/* 2118 */     StringBuffer sql = new StringBuffer();
/* 2119 */     String a = "";
/* 2120 */     for (int i = 1; i <= dtoLst.size(); i++) {
/* 2121 */       if (i == dtoLst.size()) {
/* 2122 */         a = String.valueOf(a) + ((InsureDTO)dtoLst.get(i - 1)).getAaz289();
/*      */       } else {
/* 2124 */         a = String.valueOf(a) + ((InsureDTO)dtoLst.get(i - 1)).getAaz289() + ",";
/*      */       } 
/*      */     } 
/* 2127 */     sql.append("select distinct b.aac001,a.aac003,a.aae135,a.eac001,a.aac004,a.aac006,a.aac007,a.aac009,a.aac012 from ac01 a,ac20 b,ac02 c where  b.aac031 in ('1','2') and c.aac008='1' And b.aaz289 In (" + 
/* 2128 */         a + ") " + 
/* 2129 */         "and a.aac001=b.aac001 and b.aaz159=c.aaz159 and c.eac070 in ('0','1') and b.aaz001=" + aaz001);
/* 2130 */     HBSession sess = HBUtil.getHBSession();
/* 2131 */     CommonQueryBS query = new CommonQueryBS();
/* 2132 */     query.setConnection(sess.connection());
/* 2133 */     query.setQuerySQL(sql.toString());
/* 2134 */     Vector<?> vector = query.query();
/* 2135 */     Iterator<?> iterator = vector.iterator();
/* 2136 */     List<BatchInsureAndTerminateDTO> list = new ArrayList<BatchInsureAndTerminateDTO>();
/* 2137 */     if (iterator.hasNext()) {
/* 2138 */       while (iterator.hasNext()) {
/* 2139 */         HashMap tmp = (HashMap)iterator.next();
/* 2140 */         BatchInsureAndTerminateDTO dto = new BatchInsureAndTerminateDTO();
/* 2141 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 2142 */         list.add(dto);
/*      */       } 
/*      */     } else {
/* 2145 */       throw new AppException("鏃犱汉鍛樺湪璇ュ崟浣嶅弬鍔犳墍鍕鹃€夌殑闄╃锛?);
/*      */     } 
/* 2147 */     return list;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public List<BatchInsureAndTerminateDTO> getPersonInfoByAaz001(Long aac001, Long aaz001, List<InsureDTO> dtoLst) throws AppException {
/* 2153 */     StringBuffer sql = new StringBuffer();
/* 2154 */     String a = "";
/* 2155 */     for (int i = 1; i <= dtoLst.size(); i++) {
/* 2156 */       if (i == dtoLst.size()) {
/* 2157 */         a = String.valueOf(a) + ((InsureDTO)dtoLst.get(i - 1)).getAaz289();
/*      */       } else {
/* 2159 */         a = String.valueOf(a) + ((InsureDTO)dtoLst.get(i - 1)).getAaz289() + ",";
/*      */       } 
/*      */     } 
/* 2162 */     sql.append("select distinct b.aac001,a.aac003,a.aae135,a.eac001,a.aac004,a.aac006,a.aac007,a.aac009,a.aac012 from ac01 a,ac20 b,ac02 c where  b.aac031 in ('1','2') and c.aac008='1' And b.aaz289 In (" + 
/* 2163 */         a + ") " + 
/* 2164 */         "and a.aac001=b.aac001 and b.aaz159=c.aaz159 and b.aaz001=" + aaz001 + " and  b.aac001=" + aac001);
/* 2165 */     HBSession sess = HBUtil.getHBSession();
/* 2166 */     CommonQueryBS query = new CommonQueryBS();
/* 2167 */     query.setConnection(sess.connection());
/* 2168 */     query.setQuerySQL(sql.toString());
/* 2169 */     Vector<?> vector = query.query();
/* 2170 */     Iterator<?> iterator = vector.iterator();
/* 2171 */     List<BatchInsureAndTerminateDTO> list = new ArrayList<BatchInsureAndTerminateDTO>();
/* 2172 */     if (iterator.hasNext()) {
/* 2173 */       while (iterator.hasNext()) {
/* 2174 */         HashMap tmp = (HashMap)iterator.next();
/* 2175 */         BatchInsureAndTerminateDTO dto = new BatchInsureAndTerminateDTO();
/* 2176 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 2177 */         list.add(dto);
/*      */       } 
/*      */     } else {
/* 2180 */       return null;
/*      */     } 
/* 2182 */     return list;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean checkCareerMiddleMan(Long aac001) throws AppException {
/* 2187 */     HBSession session = HBUtil.getHBSession();
/* 2188 */     Query query_ac02 = session.createQuery("from Ac02 where  aac001=:aac001  and aae140='11' and aac008='1'");
/* 2189 */     query_ac02.setLong("aac001", aac001.longValue());
/* 2190 */     List<Ac20> ac02Lst = query_ac02.list();
/* 2191 */     if (ac02Lst != null && !ac02Lst.isEmpty()) {
/* 2192 */       Query query_ac021 = session.createQuery("from Ac02 where  aac001=:aac001  and aae140='10' and aac008='1'");
/* 2193 */       query_ac021.setLong("aac001", aac001.longValue());
/* 2194 */       List<Ac02> ac021Lst = query_ac021.list();
/* 2195 */       if (ac021Lst != null && !ac021Lst.isEmpty()) {
/* 2196 */         return false;
/*      */       }
/* 2198 */       return true;
/*      */     } 
/*      */     
/* 2201 */     throw new AppException("璇ヤ汉鍛樹笉鏄簨涓氫腑浜轰笉鑳藉仛璇ヤ笟鍔★紒");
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
/*      */   public List<MedicalAccountDTO> getMedicalAccountQuery(String aac001, String aaz001, Long aae001) throws AppException {
/* 2213 */     StringBuffer sql = new StringBuffer();
/* 2214 */     sql.append("select a.aac001,b.aac003 ,a.eae020,d.akc021,b.aac004 , b.eac001 , b.aae135 ,sum(nvl(a.ekb029,0)) ekb029,sum(nvl(a.ekb028,0))+sum(nvl(a.ekb029,0)) ljhrje,sum(nvl(a.ekb028,0)) ekb028,sum(nvl(a.eke132,0)) eke132, sum(nvl(a.ekb030,0))+sum(nvl(a.ekb031,0)) ljsyje,sum(nvl(a.ekb030,0)) ekb030,sum(nvl(a.ekb028,0))-sum(nvl(a.ekb030,0)) bnzhye,sum(nvl(a.ekb029,0))-sum(nvl(a.ekb031,0)) lnzhye,sum(nvl(a.ekb028,0))-sum(nvl(a.ekb030,0))+sum(nvl(a.ekb029,0))-sum(nvl(a.ekb031,0))  zhyehj from ac58 a,kc51 d, ac01 b, ac20ac25 c where a.aac001=d.aac001 and d.AAE100='1' and d.eae020=a.eae020 and a.aac001 = b.aac001 and b.aac001 = c.aac001 and c.aac031 = '1' and c.aae140='20' and a.aae001=" + 
/*      */ 
/*      */ 
/*      */         
/* 2218 */         aae001);
/*      */     
/* 2220 */     if (!aac001.equals("") && aac001 != null) {
/* 2221 */       sql.append(" and b.aac001=" + aac001);
/*      */     }
/* 2223 */     if (!aaz001.equals("") && aaz001 != null) {
/* 2224 */       sql.append(" and c.aaz001=" + aaz001);
/*      */     }
/*      */     
/* 2227 */     sql.append(" group by a.aac001, b.aac003 , a.eae020,d.akc021, b.aac004 ,b.eac001 , b.aae135");
/*      */     
/* 2229 */     HBSession sess = HBUtil.getHBSession();
/* 2230 */     CommonQueryBS query = new CommonQueryBS();
/* 2231 */     query.setConnection(sess.connection());
/* 2232 */     query.setQuerySQL(sql.toString());
/* 2233 */     Vector<?> vector = query.query();
/* 2234 */     Iterator<?> iterator = vector.iterator();
/* 2235 */     List<MedicalAccountDTO> Ac58Lst = new ArrayList<MedicalAccountDTO>();
/* 2236 */     if (iterator.hasNext()) {
/* 2237 */       while (iterator.hasNext()) {
/* 2238 */         HashMap tmp = (HashMap)iterator.next();
/* 2239 */         MedicalAccountDTO dto = new MedicalAccountDTO();
/* 2240 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 2241 */         Ac58Lst.add(dto);
/*      */       } 
/* 2243 */       return Ac58Lst;
/*      */     } 
/* 2245 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<MedicalAccountDTO> getMedicalAccountQueryNew(String aac001, String aaz001, Long aae001) throws AppException {
/* 2256 */     StringBuffer sql = new StringBuffer();
/* 2257 */     sql.append("select a.aac001,b.aac003 ,a.eae020,(Select akc021 From kc51 m Where m.aae100='1'  and m.aac001=a.aac001 And to_char(Sysdate,'yyyymmdd') Between aae030 And nvl(aae031,99999999) And Rownum=1) akc021,b.aac004 , b.eac001 , b.aae135 ,sum(nvl(a.ekb029,0)) ekb029,sum(nvl(a.ekb028,0))+sum(nvl(a.ekb029,0)) ljhrje,sum(nvl(a.ekb028,0)) ekb028,sum(nvl(a.eke132,0)) eke132, sum(nvl(a.ekb030,0))+sum(nvl(a.ekb031,0)) ljsyje,sum(nvl(a.ekb030,0)) ekb030,sum(nvl(a.ekb028,0))-sum(nvl(a.ekb030,0)) bnzhye,sum(nvl(a.ekb029,0))-sum(nvl(a.ekb031,0)) lnzhye,sum(nvl(a.ekb028,0))-sum(nvl(a.ekb030,0))+sum(nvl(a.ekb029,0))-sum(nvl(a.ekb031,0))  zhyehj from ac58 a, ac01 b, ac20ac25 c where a.aac001 = b.aac001 and b.aac001 = c.aac001 and c.aac031 = '1' and a.aae140=20 and c.aae140='20' and a.aae001=" + 
/*      */ 
/*      */ 
/*      */         
/* 2261 */         aae001);
/*      */     
/* 2263 */     if (!aac001.equals("") && aac001 != null) {
/* 2264 */       sql.append(" and b.aac001=" + aac001);
/*      */     }
/* 2266 */     if (!aaz001.equals("") && aaz001 != null) {
/* 2267 */       sql.append(" and c.aaz001=" + aaz001);
/*      */     }
/*      */     
/* 2270 */     sql.append(" group by a.aac001, b.aac003 , a.eae020, b.aac004 ,b.eac001 , b.aae135");
/*      */     
/* 2272 */     HBSession sess = HBUtil.getHBSession();
/* 2273 */     CommonQueryBS query = new CommonQueryBS();
/* 2274 */     query.setConnection(sess.connection());
/* 2275 */     query.setQuerySQL(sql.toString());
/* 2276 */     Vector<?> vector = query.query();
/* 2277 */     Iterator<?> iterator = vector.iterator();
/* 2278 */     List<MedicalAccountDTO> Ac58Lst = new ArrayList<MedicalAccountDTO>();
/* 2279 */     if (iterator.hasNext()) {
/* 2280 */       while (iterator.hasNext()) {
/* 2281 */         HashMap tmp = (HashMap)iterator.next();
/* 2282 */         MedicalAccountDTO dto = new MedicalAccountDTO();
/* 2283 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 2284 */         Ac58Lst.add(dto);
/*      */       } 
/* 2286 */       return Ac58Lst;
/*      */     } 
/* 2288 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<Ic54DTO> getIc54Infos(Long aaz308) throws AppException {
/* 2299 */     List<Ic54DTO> ic54Lst = new ArrayList<Ic54DTO>();
/* 2300 */     StringBuffer sql = new StringBuffer();
/* 2301 */     sql.append("select aae001,aaa027, sum(eac003) eac003,sum(aae180) aic080,sum(dyjf) aae020,sum(grjf) aae022, sum(eac021) eac021,sum(eac022) eac022,sum(eac023) eac023,sum(eac024) eac024,sum(eac027) eac027,sum(eac028) eac028 from (select aae001,aaa027,eac003,eac003 * aae180 aae180,eac003 * aae180 * aaa042 dyjf, eac003 * aae180 * aaa041 grjf,eac021,eac022,eac023, eac024,eac027,eac028 from ic54 where aaz308 = " + 
/*      */ 
/*      */         
/* 2304 */         aaz308 + ") group by aae001,aaa027 order by aae001");
/* 2305 */     HBSession sess = HBUtil.getHBSession();
/* 2306 */     CommonQueryBS query = new CommonQueryBS();
/* 2307 */     query.setConnection(sess.connection());
/* 2308 */     query.setQuerySQL(sql.toString());
/* 2309 */     Vector<?> vector = query.query();
/* 2310 */     Iterator<?> iterator = vector.iterator();
/* 2311 */     if (iterator.hasNext()) {
/* 2312 */       while (iterator.hasNext()) {
/* 2313 */         HashMap tmp = (HashMap)iterator.next();
/* 2314 */         Ic54DTO dto = new Ic54DTO();
/* 2315 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 2316 */         ic54Lst.add(dto);
/*      */       } 
/* 2318 */       return ic54Lst;
/*      */     } 
/* 2320 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<Ic02> getIc02Infos(Long aac001, Long aaz159) throws AppException {
/* 2327 */     List<Ic02> ic02Lst = new ArrayList<Ic02>();
/* 2328 */     StringBuffer sql = new StringBuffer();
/* 2329 */     sql.append("select * from ic02 where aac001=" + aac001 + " and aaz159=" + aaz159 + " order by aae001");
/* 2330 */     HBSession sess = HBUtil.getHBSession();
/* 2331 */     CommonQueryBS query = new CommonQueryBS();
/* 2332 */     query.setConnection(sess.connection());
/* 2333 */     query.setQuerySQL(sql.toString());
/* 2334 */     Vector<?> vector = query.query();
/* 2335 */     Iterator<?> iterator = vector.iterator();
/* 2336 */     if (iterator.hasNext()) {
/* 2337 */       while (iterator.hasNext()) {
/* 2338 */         HashMap tmp = (HashMap)iterator.next();
/* 2339 */         Ic02 dto = new Ic02();
/* 2340 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 2341 */         ic02Lst.add(dto);
/*      */       } 
/* 2343 */       return ic02Lst;
/*      */     } 
/* 2345 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<Ac41DTO> checkac41Info(Long aac001, String eac151, Long aae003) throws AppException {
/* 2356 */     HBSession session = HBUtil.getHBSession();
/* 2357 */     StringBuffer sql = new StringBuffer();
/* 2358 */     sql.append("select aaz224,aae140,eac151,aae003 from ac41 where aac001=" + aac001 + " and aae140 in ('10','20','21','11') and aae078='0'  and aae003 like '" + aae003 + "%'");
/* 2359 */     if (!eac151.equals("") && eac151 != null) {
/* 2360 */       sql.append(" and eac151='" + eac151 + "'");
/*      */     }
/* 2362 */     sql.append(" order by aae140,aae003");
/* 2363 */     CommonQueryBS query = new CommonQueryBS();
/* 2364 */     query.setConnection(session.connection());
/* 2365 */     query.setQuerySQL(sql.toString());
/* 2366 */     Vector<?> vector = query.query();
/* 2367 */     Iterator<?> iterator = vector.iterator();
/* 2368 */     List<Ac41DTO> list = new ArrayList<Ac41DTO>();
/* 2369 */     if (iterator.hasNext()) {
/* 2370 */       while (iterator.hasNext()) {
/* 2371 */         Ac41DTO dto = new Ac41DTO();
/* 2372 */         HashMap tmp = (HashMap)iterator.next();
/* 2373 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 2374 */         list.add(dto);
/*      */       } 
/*      */     } else {
/* 2377 */       throw new AppException("姝や汉娌℃湁鏈埌璐︾殑鏁版嵁");
/*      */     } 
/* 2379 */     return list;
/*      */   }
/*      */ 
/*      */   
/*      */   public List<Kc51> checkkc51Info(Long aac001) throws AppException {
/* 2384 */     HBSession session = HBUtil.getHBSession();
/* 2385 */     Query query_ac02 = session.createQuery("from Kc51 where aae100='1' and aac001=:aac001");
/* 2386 */     query_ac02.setLong("aac001", aac001.longValue());
/* 2387 */     List<Kc51> kc51Lst = query_ac02.list();
/* 2388 */     return kc51Lst;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public List<MedicalAccountDTO> getMedicalAccountS(String aae135, Long aae001) throws AppException {
/* 2394 */     StringBuffer sql = new StringBuffer();
/* 2395 */     sql.append("select a.ekb028,a.eke132 from ac58 a,ac01 b where a.aac001=b.aac001 and a.aae001=" + aae001 + " and b.aae135='" + aae135 + "' and a.aae140='20'");
/* 2396 */     HBSession sess = HBUtil.getHBSession();
/* 2397 */     CommonQueryBS query = new CommonQueryBS();
/* 2398 */     query.setConnection(sess.connection());
/* 2399 */     query.setQuerySQL(sql.toString());
/* 2400 */     Vector<?> vector = query.query();
/* 2401 */     Iterator<?> iterator = vector.iterator();
/* 2402 */     List<MedicalAccountDTO> Ac58Lst = new ArrayList<MedicalAccountDTO>();
/* 2403 */     if (iterator.hasNext()) {
/* 2404 */       while (iterator.hasNext()) {
/* 2405 */         HashMap tmp = (HashMap)iterator.next();
/* 2406 */         MedicalAccountDTO dto = new MedicalAccountDTO();
/* 2407 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 2408 */         Ac58Lst.add(dto);
/*      */       } 
/* 2410 */       return Ac58Lst;
/*      */     } 
/* 2412 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean checkAac001(Long aac001, Long aaz001, Long aae002) throws AppException {
/* 2422 */     StringBuffer sql = new StringBuffer();
/* 2423 */     sql.append("select a.* from v_ac20 a,aa50 b,ae02 c where c.aae002=" + aae002 + " and a.aaz001=" + aaz001 + " and a.aac001=" + aac001 + " and a.aaz308=b.aaz308" + 
/* 2424 */         " and b.aaz002=c.aaz002 and c.aaa121 in ('A20002','A40003','A20007','A20052','A20053','A40008','A40004','A21052')");
/* 2425 */     HBSession sess = HBUtil.getHBSession();
/* 2426 */     CommonQueryBS query = new CommonQueryBS();
/* 2427 */     query.setConnection(sess.connection());
/* 2428 */     query.setQuerySQL(sql.toString());
/* 2429 */     Vector<?> vector = query.query();
/* 2430 */     Iterator<?> iterator = vector.iterator();
/* 2431 */     if (iterator.hasNext()) {
/* 2432 */       return false;
/*      */     }
/* 2434 */     return true;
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
/*      */   public boolean checkAac001(Long aac001, String aab001, Long aae002) throws AppException {
/* 2447 */     StringBuffer sql = new StringBuffer();
/* 2448 */     sql.append("select a.* from v_ac20 a,aa50 b,ae02 c where c.aae002=" + aae002 + " and a.aaz001=(select aaz001 from ab01 where aab001='" + aab001 + "') " + 
/* 2449 */         "and a.aac001=" + aac001 + " and a.aaz308=b.aaz308 and b.aaz002=c.aaz002 and c.aaa121 in ('A20002','A40003','A20007','A20052','A20053','A40008','A40004','A40010','A40011')");
/* 2450 */     HBSession sess = HBUtil.getHBSession();
/* 2451 */     CommonQueryBS query = new CommonQueryBS();
/* 2452 */     query.setConnection(sess.connection());
/* 2453 */     query.setQuerySQL(sql.toString());
/* 2454 */     Vector<?> vector = query.query();
/* 2455 */     Iterator<?> iterator = vector.iterator();
/* 2456 */     if (iterator.hasNext()) {
/* 2457 */       return false;
/*      */     }
/* 2459 */     return true;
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
/*      */   public boolean checkcxjb(Long aac001) throws AppException {
/* 2473 */     HBSession session = HBUtil.getHBSession();
/*      */ 
/*      */     
/* 2476 */     List<Ac43> list_ac43 = session.createQuery("from Ac43 where aac001=" + aac001 + " and aae140 In ('17','12') And aae017='0' And aae078='0' ").list();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 2482 */     Query query_ac02 = session.createQuery("from Ac02 where aae140='12' and aac001=:aac001 and aac008='1'");
/* 2483 */     query_ac02.setLong("aac001", aac001.longValue());
/* 2484 */     List<Ac02> ac02Lst = query_ac02.list();
/* 2485 */     if (ac02Lst != null && !ac02Lst.isEmpty()) {
/* 2486 */       Query query = session.createQuery("from Ac02 where aae140 in ('10','11') and aac001=:aac001 and aac008='1'");
/* 2487 */       query.setLong("aac001", aac001.longValue());
/* 2488 */       List<Ac02> ac02newLst = query.list();
/* 2489 */       if (ac02newLst != null && !ac02newLst.isEmpty()) {
/* 2490 */         return false;
/*      */       }
/* 2492 */       return true;
/*      */     } 
/*      */     
/* 2495 */     return true;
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
/*      */   public boolean checkInsure(Long aac001) throws AppException {
/* 2508 */     HBSession session = HBUtil.getHBSession();
/* 2509 */     Query query_ac20 = session.createQuery("from Ac20 where aaz001 in(47231,246860) and aac001=:aac001 and aac031='1'");
/* 2510 */     query_ac20.setLong("aac001", aac001.longValue());
/* 2511 */     List<Ac20> ac20Lst = query_ac20.list();
/* 2512 */     if (ac20Lst != null && !ac20Lst.isEmpty()) {
/* 2513 */       return false;
/*      */     }
/* 2515 */     return true;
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
/*      */   public boolean checkyl(Long aac001) throws AppException {
/* 2528 */     HBSession session = HBUtil.getHBSession();
/* 2529 */     Query query_ac20 = session.createQuery("from Ac02 where aac008='1' and eac070='4' and aae140 in ('10','11') and aac001=:aac001");
/* 2530 */     query_ac20.setLong("aac001", aac001.longValue());
/* 2531 */     List<Ac20> ac20Lst = query_ac20.list();
/* 2532 */     if (ac20Lst != null && !ac20Lst.isEmpty()) {
/* 2533 */       return false;
/*      */     }
/* 2535 */     return true;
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
/*      */   public boolean checkInsuretwo(Long aac001, Long aae002) throws AppException {
/* 2549 */     HBSession session = HBUtil.getHBSession();
/* 2550 */     Query query_ac20 = session.createQuery("from Ac20 where aaz001=47231 and aac001=:aac001 and aac031='1' and aae002=:aae002");
/* 2551 */     query_ac20.setLong("aac001", aac001.longValue());
/* 2552 */     query_ac20.setLong("aae002", aae002.longValue());
/* 2553 */     List<Ac20> ac20Lst = query_ac20.list();
/* 2554 */     if (ac20Lst != null && !ac20Lst.isEmpty()) {
/* 2555 */       return false;
/*      */     }
/* 2557 */     return true;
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
/*      */   public String checkaab001(Long aac001, String aae140) throws AppException {
/* 2569 */     HBSession session = HBUtil.getHBSession();
/* 2570 */     StringBuffer sql = new StringBuffer();
/* 2571 */     sql.append("select a.aab001 from ac20 b,ab01 a where a.aaz001=b.aaz001 and a.eab014='0' and b.aae140='" + aae140 + "' and b.aac031='1' and b.aaz001 not in (1169,4837,246852) and  b.aac001=" + aac001);
/* 2572 */     CommonQueryBS query = new CommonQueryBS();
/* 2573 */     query.setConnection(session.connection());
/* 2574 */     query.setQuerySQL(sql.toString());
/* 2575 */     Vector<?> vector = query.query();
/* 2576 */     Iterator<?> iterator = vector.iterator();
/* 2577 */     String aab001 = null;
/* 2578 */     if (iterator.hasNext()) {
/* 2579 */       while (iterator.hasNext()) {
/* 2580 */         HashMap tmp = (HashMap)iterator.next();
/* 2581 */         aab001 = tmp.get("aab001").toString();
/*      */       } 
/*      */     } else {
/* 2584 */       return null;
/*      */     } 
/* 2586 */     return aab001;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public double findAc38Mx(Long aac001) throws AppException {
/* 2593 */     HBSession session = HBUtil.getHBSession();
/*      */     
/* 2595 */     StringBuffer sql = new StringBuffer();
/* 2596 */     sql.append("select distinct a.* from ae02 a,aa50 b,ac43 c where b.aaz308=c.aaz308 and a.aaz002=b.aaz002 and a.aaa121='A10103' and c.aac001=" + aac001);
/* 2597 */     HBSession sess = HBUtil.getHBSession();
/* 2598 */     CommonQueryBS query = new CommonQueryBS();
/* 2599 */     query.setConnection(sess.connection());
/* 2600 */     query.setQuerySQL(sql.toString());
/* 2601 */     Vector<?> vector = query.query();
/* 2602 */     Iterator<?> iterator = vector.iterator();
/* 2603 */     if (iterator.hasNext()) {
/* 2604 */       throw new AppException("鏀逛汉鍛樺凡缁忓仛杩囬€€鍥炶ˉ缂?6%");
/*      */     }
/*      */ 
/*      */ 
/*      */     
/* 2609 */     Query query_ac38 = session.createQuery("from Ac38 where  aac001=:aac001 and aaa121='A21001'");
/* 2610 */     query_ac38.setLong("aac001", aac001.longValue());
/* 2611 */     List<Ac38> ac38Lst = query_ac38.list();
/* 2612 */     if (ac38Lst != null && !ac38Lst.isEmpty()) {
/* 2613 */       Query query_ac382 = session.createQuery("from Ac38 where  aac001=:aac001 and aaa121='A21009'");
/* 2614 */       query_ac382.setLong("aac001", aac001.longValue());
/* 2615 */       List<Ac38> ac382Lst = query_ac382.list();
/* 2616 */       if (ac382Lst != null && !ac382Lst.isEmpty()) {
/* 2617 */         double money = 0.0D;
/* 2618 */         for (int i = 0; i < ac382Lst.size(); i++) {
/* 2619 */           money = money + ((Ac38)ac382Lst.get(i)).getAae020().doubleValue() + ((Ac38)ac382Lst.get(i)).getAae022().doubleValue();
/*      */         }
/* 2621 */         return money;
/*      */       } 
/* 2623 */       throw new AppException("璇ヤ汉鍛樻病鍋氳繃鍏昏€佽ˉ缂翠笉闇€瑕佸仛閫€璐?);
/*      */     } 
/*      */     
/* 2626 */     throw new AppException("璇ヤ汉鍛樻病鍋氳繃2000/8000涓氬姟涓嶉渶瑕佸仛閫€璐?);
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
/*      */   public boolean checdependant(Long aac001) throws AppException {
/* 2638 */     HBSession session = HBUtil.getHBSession();
/* 2639 */     Query query = session.createQuery("from Ac60 a where a.id.aac001=:aac001 and a.id.eae003 in ('90','91','92','93') and a.aae116<>'2'");
/* 2640 */     query.setLong("aac001", aac001.longValue());
/* 2641 */     List<Ac60> ac60List = query.list();
/* 2642 */     if (ac60List != null && !ac60List.isEmpty()) {
/* 2643 */       return true;
/*      */     }
/* 2645 */     return false;
/*      */   }
/*      */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\archivesbuild\bs\UnitsPublicBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
