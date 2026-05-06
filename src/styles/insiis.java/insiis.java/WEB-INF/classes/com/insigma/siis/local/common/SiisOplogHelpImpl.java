/*     */ package WEB.com.insigma.siis.local.common;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.SysfunctionManager;
/*     */ import com.insigma.odin.framework.sys.entity.Operationaudit;
/*     */ import com.insigma.odin.framework.sys.entity.SbdsUserlog;
/*     */ import com.insigma.odin.framework.sys.oplog.OplogHelp;
/*     */ import com.insigma.odin.framework.sysmanager.comm.entity.Sysfunction;
/*     */ import com.insigma.odin.framework.util.DateUtil;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.common.entity.Ae10;
/*     */ import com.insigma.siis.local.business.finance.entity.Adf2;
/*     */ import com.insigma.siis.local.business.jyinterface.RBDTO;
/*     */ import com.insigma.siis.local.common.qmcb.QmcbService;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.CurrentUser;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.Connection;
/*     */ import java.sql.PreparedStatement;
/*     */ import java.sql.SQLException;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
/*     */ import org.hibernate.Query;
/*     */ import org.hibernate.SQLQuery;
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
/*     */ public class SiisOplogHelpImpl
/*     */   implements OplogHelp
/*     */ {
/*     */   public Integer getBusinessPeriod(Long opseno, String functionid) throws AppException {
/*  60 */     Sysfunction fn = SysfunctionManager.getModuleSysfunction(functionid);
/*  61 */     SysCal syscal = new SysCal();
/*  62 */     Integer ym = null;
/*  63 */     if (fn == null) {
/*  64 */       ym = DateUtil.getYM(syscal.getSysdate());
/*     */     }
/*  66 */     else if (fn.getUptype() == null || fn.getUptype().equals("0")) {
/*  67 */       ym = new Integer(syscal.getOpym().intValue());
/*     */     } else {
/*  69 */       ym = new Integer(syscal.getPyym().intValue());
/*     */     } 
/*     */ 
/*     */     
/*  73 */     return ym;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean checkRollBackStatus(Long opseno) throws AppException {
/*  84 */     HBSession sess = HBUtil.getHBSession();
/*  85 */     SbdsUserlog userlog = (SbdsUserlog)sess.load(SbdsUserlog.class, opseno);
/*  86 */     Sysfunction fn = SysfunctionManager.getModuleSysfunction(userlog.getFunctionid());
/*  87 */     SysCal syscal = new SysCal();
/*  88 */     CurrentUser currentUser = SysUtil.getCacheCurrentUser();
/*     */     
/*  90 */     if (fn.getRbflag().equals("0")) {
/*  91 */       throw new AppException("姝や笟鍔′笉鍏佽琚洖閫€锛?);
/*     */     }
/*     */     
/*  94 */     if (fn.getUptype() != null && ((fn.getUptype().equals("0") && syscal.getOpFlag() == 0) || (
/*  95 */       fn.getUptype().equals("1") && syscal.getPyFlag() == 0))) {
/*  96 */       throw new AppException("绯荤粺鐩墠杩涘叆缁撶畻鏈燂紝涓嶈兘鍥為€€涓氬姟锛?);
/*     */     }
/*     */     
/*  99 */     if (!userlog.getAae011().equals(currentUser.getUser().getUsername())) {
/* 100 */       throw new AppException("姝や笟鍔′笉鏄偍鍔炵悊鐨勶紝鎮ㄤ笉鑳藉洖閫€锛?);
/*     */     }
/*     */     
/* 103 */     if (userlog.getEae024().equals("1")) {
/* 104 */       throw new AppException("姝や笟鍔″凡琚洖閫€锛屼笉鑳藉啀娆″洖閫€锛?);
/*     */     }
/*     */     
/* 107 */     if (fn.getUptype() != null) {
/* 108 */       if (fn.getUptype().equals("0") && userlog.getAae002().intValue() != syscal.getOpym().intValue())
/* 109 */         throw new AppException("姝や笟鍔′笉鏄湪鏈笟鍔℃湡鍐呭姙鐞嗙殑锛屼笉鑳借繘琛屽洖閫€锛?); 
/* 110 */       if (fn.getUptype().equals("1") && userlog.getAae002().intValue() != syscal.getPyym().intValue()) {
/* 111 */         throw new AppException("姝や笟鍔′笉鏄湪鏈笟鍔℃湡鍐呭姙鐞嗙殑锛屼笉鑳借繘琛屽洖閫€锛?);
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/* 116 */     if (userlog.getAab001() != null && !userlog.getAab001().equals("") && (userlog.getAac001() == null || userlog.getAac001().equals(""))) {
/* 117 */       Ae10 ae10 = (Ae10)sess.load(Ae10.class, new Long(userlog.getAab001()));
/* 118 */       Ab01 ab01 = (Ab01)sess.load(Ab01.class, ae10.getAaz001());
/* 119 */       Iterator<?> lists = sess.createQuery("select nvl(count(*),0) from SbdsUserlog a where a.aab001='" + userlog.getAab001() + "' and a.aac001 is null and a.eae024='0' and a.aae036>to_date('" + DateUtil.formatDateTime(userlog.getAae036()) + "','yyyy-mm-dd hh24:mi:ss')").iterate();
/* 120 */       int count = ((Long)lists.next()).intValue();
/* 121 */       if (count > 0) {
/* 122 */         lists = sess.createQuery("select max(a.opseno) from SbdsUserlog a where a.aab001='" + userlog.getAab001() + "' and a.aac001 is null and a.eae024='0' and a.aae036>to_date('" + DateUtil.formatDateTime(userlog.getAae036()) + "','yyyy-mm-dd hh24:mi:ss')").iterate();
/* 123 */         long maxopseno = ((Long)lists.next()).longValue();
/* 124 */         SbdsUserlog maxuserlog = (SbdsUserlog)sess.load(SbdsUserlog.class, new Long(maxopseno));
/* 125 */         Sysfunction sysfun = (Sysfunction)sess.load(Sysfunction.class, maxuserlog.getFunctionid());
/* 126 */         String msg = String.valueOf(ae10.getAab004()) + "(" + ab01.getAab001() + ")宸插仛銆? + sysfun.getTitle() + "銆戜笟鍔★紒\n";
/* 127 */         msg = String.valueOf(msg) + "鎿嶄綔鍛橈細" + maxuserlog.getAae011() + "\n";
/* 128 */         msg = String.valueOf(msg) + "鎿嶄綔鏃堕棿锛? + DateUtil.formatDateTime(maxuserlog.getAae036()) + "\n";
/* 129 */         msg = String.valueOf(msg) + "濡傝鍥為€€鏈笟鍔¤鍏堝洖閫€璇ュ崟浣嶇殑銆? + sysfun.getTitle() + "銆戜笟鍔★紒";
/* 130 */         throw new AppException(msg);
/*     */       } 
/*     */ 
/*     */       
/* 134 */       if ("4028c7bc16eb58440116ebc046290002".equalsIgnoreCase(userlog.getFunctionid()) || 
/* 135 */         "150b3d96f48ebaee7346bb9d2281fb8d".equalsIgnoreCase(userlog.getFunctionid()) || 
/* 136 */         "2996f3641cf64bd334aac8a28036339b".equalsIgnoreCase(userlog.getFunctionid()) || 
/* 137 */         "2d5f461e6aa219f7731d6aa6b6c71e98".equalsIgnoreCase(userlog.getFunctionid()) || 
/* 138 */         "6732029cdadb24cd15bad77a46b6fcaf".equalsIgnoreCase(userlog.getFunctionid()) || 
/* 139 */         "7af7696243bd5bfa7ae207bba5dec7e2".equalsIgnoreCase(userlog.getFunctionid())) {
/* 140 */         Long nCount = Long.valueOf(0L);
/* 141 */         CommonQueryBS query = new CommonQueryBS();
/* 142 */         query.setConnection(sess.connection());
/* 143 */         String sql = "select nvl(count(1),0) ncount from Ac20Ac25 a  where a.aaz001 = " + ab01.getAaz001();
/* 144 */         query.setQuerySQL(sql);
/* 145 */         Vector<?> vector = query.query();
/* 146 */         Iterator<?> iterator = vector.iterator();
/* 147 */         if (iterator != null)
/*     */         {
/* 149 */           while (iterator.hasNext()) {
/*     */             
/* 151 */             HashMap tmp = (HashMap)iterator.next();
/* 152 */             String temp = tmp.get("ncount").toString();
/* 153 */             nCount = Long.valueOf(Long.parseLong(temp));
/*     */           } 
/*     */         }
/*     */ 
/*     */ 
/*     */         
/* 159 */         if (nCount.longValue() > 0L) {
/* 160 */           throw new AppException(String.valueOf(ae10.getAab004()) + "宸插姙鐞嗚繃浜哄憳鍙備繚涓氬姟锛屼笉鍏佽鍥為€€锛?);
/*     */         }
/*     */       } 
/* 163 */     } else if (userlog.getAac001() != null && !userlog.getAac001().equals("")) {
/* 164 */       Ac01 ac01 = (Ac01)sess.get(Ac01.class, new Long(userlog.getAac001()));
/* 165 */       Iterator<?> lists = sess.createQuery("select nvl(count(*),0) from SbdsUserlog a where a.functionid not in ('batchInsure','batchInsureadd','batchinsureterminate','batchterminate') and  a.aac001='" + userlog.getAac001() + "' and a.eae024='0' and a.aae036>to_date('" + DateUtil.formatDateTime(userlog.getAae036()) + "','yyyy-mm-dd hh24:mi:ss')").iterate();
/* 166 */       int count = ((Long)lists.next()).intValue();
/* 167 */       if (count > 0) {
/* 168 */         lists = sess.createQuery("select max(a.opseno) from SbdsUserlog a where a.functionid not in ('batchInsure','batchInsureadd','batchinsureterminate','batchterminate') and a.aac001='" + userlog.getAac001() + "' and a.eae024='0' and a.aae036>to_date('" + DateUtil.formatDateTime(userlog.getAae036()) + "','yyyy-mm-dd hh24:mi:ss')").iterate();
/* 169 */         long maxopseno = ((Long)lists.next()).longValue();
/* 170 */         SbdsUserlog maxuserlog = (SbdsUserlog)sess.load(SbdsUserlog.class, new Long(maxopseno));
/* 171 */         Sysfunction sysfun = (Sysfunction)sess.load(Sysfunction.class, maxuserlog.getFunctionid());
/* 172 */         String msg = String.valueOf(ac01.getAac003()) + "(" + ac01.getEac001() + ")宸插仛銆? + sysfun.getTitle() + "銆戜笟鍔★紒\n";
/* 173 */         msg = String.valueOf(msg) + "鎿嶄綔鍛橈細" + maxuserlog.getAae011() + "\n";
/* 174 */         msg = String.valueOf(msg) + "鎿嶄綔鏃堕棿锛? + DateUtil.formatDateTime(maxuserlog.getAae036()) + "\n";
/* 175 */         msg = String.valueOf(msg) + "濡傝鍥為€€鏈笟鍔¤鍏堝洖閫€璇ヤ汉鍛樼殑銆? + sysfun.getTitle() + "銆戜笟鍔★紒";
/* 176 */         throw new AppException(msg);
/*     */       } 
/*     */       
/* 179 */       SQLQuery sqlquery = sess.createSQLQuery("Select Distinct aac001 From (Select a.first_id aac001 From mergeperson  a Where a.first_id = :aac001 Union All Select a.second_id aac001 From mergeperson  a Where a.second_id = :aac001 Union All Select a.second_id aac001 From mergeperson  a Where a.first_id = :aac001 Union All Select a.second_id aac001 From mergeperson  a Where a.second_id = :aac001)");
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 184 */       sqlquery.setLong("aac001", Long.valueOf(userlog.getAac001()).longValue());
/* 185 */       Iterator ite = sqlquery.list().iterator();
/* 186 */       List<String> list = null;
/* 187 */       if (ite.hasNext()) {
/* 188 */         list = new ArrayList<String>();
/* 189 */         while (ite.hasNext()) {
/* 190 */           Object obj = ite.next();
/* 191 */           list.add(obj.toString());
/*     */         } 
/*     */       } 
/* 194 */       if (list != null && !list.isEmpty()) {
/* 195 */         SQLQuery query = sess.createSQLQuery("select count(a.aac001) from Sbds_Userlog a where a.functionid not in ('batchInsure','batchInsureadd','batchinsureterminate','batchterminate') and  a.aac001 in (:aac001) and a.eae024='0' and a.aae036>:aae036");
/* 196 */         query.setParameter("aae036", userlog.getAae036());
/* 197 */         query.setParameterList("aac001", list);
/* 198 */         lists = query.list().iterator();
/* 199 */         String counts = lists.next().toString();
/* 200 */         count = Integer.valueOf(counts).intValue();
/* 201 */         if (count > 0) {
/* 202 */           query = sess.createSQLQuery("select max(a.opseno) from Sbds_Userlog a where a.functionid not in ('batchInsure','batchInsureadd','batchinsureterminate','batchterminate') and a.aac001 in (:aac001) and a.eae024='0' and a.aae036>:aae036");
/* 203 */           query.setParameter("aae036", userlog.getAae036());
/* 204 */           query.setParameterList("aac001", list);
/* 205 */           lists = query.list().iterator();
/* 206 */           long maxopseno = ((Long)lists.next()).longValue();
/* 207 */           SbdsUserlog maxuserlog = (SbdsUserlog)sess.load(SbdsUserlog.class, new Long(maxopseno));
/* 208 */           Sysfunction sysfun = (Sysfunction)sess.load(Sysfunction.class, maxuserlog.getFunctionid());
/* 209 */           ac01 = (Ac01)sess.get(Ac01.class, new Long(maxuserlog.getAac001()));
/* 210 */           String msg = String.valueOf(ac01.getAac003()) + "(" + ac01.getEac001() + ")宸插仛銆? + sysfun.getTitle() + "銆戜笟鍔★紒\n";
/* 211 */           msg = String.valueOf(msg) + "鎿嶄綔鍛橈細" + maxuserlog.getAae011() + "\n";
/* 212 */           msg = String.valueOf(msg) + "鎿嶄綔鏃堕棿锛? + DateUtil.formatDateTime(maxuserlog.getAae036()) + "\n";
/* 213 */           msg = String.valueOf(msg) + "濡傝鍥為€€鏈笟鍔¤鍏堝洖閫€璇ヤ汉鍛樼殑銆? + sysfun.getTitle() + "銆戜笟鍔★紒";
/* 214 */           throw new AppException(msg);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 219 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void doBeforeRollBack(Long opseno) throws AppException {
/* 224 */     HBSession sess = HBUtil.getHBSession();
/* 225 */     SbdsUserlog userlog = (SbdsUserlog)sess.load(SbdsUserlog.class, opseno);
/*     */     
/* 227 */     if ("427CF21069B9A217674F300542675821".equalsIgnoreCase(userlog.getFunctionid())) {
/* 228 */       List<Object[]> li_aac001 = sess.createSQLQuery("select ac01.aac001,ac01.aac003 from sbds_syslog a,ac01 ac01 where a.tabname in('AC01','ac01') and ac01.prseno=a.prseno and a.opseno=" + 
/* 229 */           opseno).list();
/* 230 */       for (int i = 0; i < li_aac001.size(); i++) {
/*     */         try {
/* 232 */           (new QmcbService()).Qmcb_6130(((Object[])li_aac001.get(i))[0].toString(), Long.valueOf(0L));
/* 233 */         } catch (Exception e) {
/*     */           
/* 235 */           System.out.println(String.valueOf(((Object[])li_aac001.get(i))[1].toString()) + "鍏ㄦ皯鍙備繚閿欒" + e);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 241 */     CommonQueryBS query1 = new CommonQueryBS();
/* 242 */     query1.setConnection(sess.connection());
/* 243 */     String sql5 = "select count(1) qmcbsum from QMCB_USERLOG a where a.aab149='" + userlog.getFunctionid() + "'" + 
/* 244 */       "and a.aab149 not in (" + "'2dbfc87ff1f232635045b0b2e9da7f03'" + 
/* 245 */       ",'57d8d3ccee136f5425e43f54e8c1de12'" + 
/* 246 */       ",'4028c97d16b224470116b2549fb00002'" + 
/* 247 */       ")";
/* 248 */     query1.setQuerySQL(sql5);
/* 249 */     Vector<?> vector = query1.query();
/* 250 */     Iterator<?> iterator = vector.iterator();
/* 251 */     if (iterator != null)
/*     */     {
/* 253 */       while (iterator.hasNext()) {
/*     */         
/* 255 */         HashMap tmp = (HashMap)iterator.next();
/* 256 */         Long qmcbsum = Long.valueOf(Long.parseLong(tmp.get("qmcbsum").toString()));
/* 257 */         if (qmcbsum.longValue() > 0L) {
/* 258 */           (new QmcbService()).qmcb_back(opseno); continue;
/*     */         } 
/* 260 */         if ("57d8d3ccee136f5425e43f54e8c1de12".equals(userlog.getFunctionid())) {
/* 261 */           (new QmcbService()).qmcb_6111(Long.valueOf(Long.parseLong(userlog.getAab001())));
/*     */         }
/*     */       } 
/*     */     }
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
/* 364 */     if (userlog.getFunctionid().equalsIgnoreCase("4028c7bc16f055340116f0d4618e000b")) {
/* 365 */       Operationaudit audit = (Operationaudit)sess.load(Operationaudit.class, opseno);
/* 366 */       Query query = sess.createQuery("from SbdsUserlog s where s.functionid ='batchInsure' and s.aae002=:aae002 and s.aae013=:seno");
/* 367 */       query.setInteger("aae002", userlog.getAae002().intValue());
/* 368 */       query.setLong("seno", audit.getSeno().longValue());
/* 369 */       List<SbdsUserlog> logLst = query.list();
/* 370 */       for (int i = 0; i < logLst.size(); i++) {
/* 371 */         SbdsUserlog log = logLst.get(i);
/* 372 */         sess.delete(log);
/*     */       } 
/*     */     } 
/* 375 */     if (userlog.getFunctionid().equalsIgnoreCase("52B945EFEDD9C38942C5E8EB94144CA3")) {
/* 376 */       Operationaudit audit = (Operationaudit)sess.load(Operationaudit.class, opseno);
/* 377 */       Query query = sess.createQuery("from SbdsUserlog s where s.functionid ='batchInsureadd' and s.aae002=:aae002 and s.aae013=:seno");
/* 378 */       query.setInteger("aae002", userlog.getAae002().intValue());
/* 379 */       query.setLong("seno", audit.getSeno().longValue());
/* 380 */       List<SbdsUserlog> logLst = query.list();
/* 381 */       for (int i = 0; i < logLst.size(); i++) {
/* 382 */         SbdsUserlog log = logLst.get(i);
/* 383 */         sess.delete(log);
/*     */       } 
/*     */     } 
/* 386 */     if (userlog.getFunctionid().equalsIgnoreCase("4028c7bc16f055340116f0d6583d000d")) {
/* 387 */       Operationaudit audit = (Operationaudit)sess.load(Operationaudit.class, opseno);
/* 388 */       Query query = sess.createQuery("from SbdsUserlog s where s.functionid ='batchterminate' and s.aae002=:aae002 and s.aae013=:seno");
/* 389 */       query.setInteger("aae002", userlog.getAae002().intValue());
/* 390 */       query.setLong("seno", audit.getSeno().longValue());
/* 391 */       List<SbdsUserlog> logLst = query.list();
/* 392 */       for (int i = 0; i < logLst.size(); i++) {
/* 393 */         SbdsUserlog log = logLst.get(i);
/* 394 */         sess.delete(log);
/*     */       } 
/*     */     } 
/* 397 */     if (userlog.getFunctionid().equalsIgnoreCase("7bcae97aca83f0e12a73855374a681a0")) {
/* 398 */       Operationaudit audit = (Operationaudit)sess.load(Operationaudit.class, opseno);
/* 399 */       Query query = sess.createQuery("from SbdsUserlog s where s.functionid ='batchinsureterminate' and s.aae002=:aae002 and s.aae013=:seno");
/* 400 */       query.setInteger("aae002", userlog.getAae002().intValue());
/* 401 */       query.setLong("seno", audit.getSeno().longValue());
/* 402 */       List<SbdsUserlog> logLst = query.list();
/* 403 */       for (int i = 0; i < logLst.size(); i++) {
/* 404 */         SbdsUserlog log = logLst.get(i);
/* 405 */         sess.delete(log);
/*     */       } 
/*     */     } 
/*     */     
/* 409 */     if ("4CBBB0A85FFA10ACA830A72A80563087".equalsIgnoreCase(userlog.getFunctionid()) || 
/* 410 */       "3dc3596c6252f17336f9566d35d185a2".equalsIgnoreCase(userlog.getFunctionid()) || 
/* 411 */       "59d03ef76ffb124b1b7766dcfb8aa874".equalsIgnoreCase(userlog.getFunctionid()) || 
/* 412 */       "5c83ebd3392256d8639b2ec155cf651c".equalsIgnoreCase(userlog.getFunctionid()) || 
/* 413 */       "69e25f775c5a66e466c0a135698ed7d2".equalsIgnoreCase(userlog.getFunctionid()) || 
/* 414 */       "6b442a8f1396cd2b4c7c8762ab9f4584".equalsIgnoreCase(userlog.getFunctionid()) || 
/* 415 */       "5c4aac938e94b1d9659faef0889fb87d".equalsIgnoreCase(userlog.getFunctionid()) || 
/* 416 */       "3d09387dff521a0b4f09bdbfbe6e0e8e".equalsIgnoreCase(userlog.getFunctionid())) {
/* 417 */       int count = 0;
/* 418 */       CommonQueryBS queryNet_ae02 = new CommonQueryBS();
/* 419 */       queryNet_ae02.setConnection(sess.connection());
/* 420 */       String sql = "select * from net_ae02@SB_NET_LINK where cae016='2' and cae100=" + opseno;
/* 421 */       queryNet_ae02.setQuerySQL(sql);
/* 422 */       Vector<?> vectorNet_ae02 = queryNet_ae02.query();
/* 423 */       Iterator<?> iterator_org = vectorNet_ae02.iterator();
/* 424 */       while (iterator_org.hasNext()) {
/* 425 */         HashMap tmp = (HashMap)iterator_org.next();
/* 426 */         Long cae001 = Long.valueOf(Long.parseLong(tmp.get("cae001").toString()));
/* 427 */         PreparedStatement pstmt = null;
/* 428 */         Connection conn = sess.connection();
/* 429 */         String sql1 = "update net_ae02@SB_NET_LINK a set a.cae006='0',a.cae007='',a.cae100='' where a.cae001=" + cae001;
/* 430 */         String sql2 = "delete from net_ae11@SB_NET_LINK where cae001=" + cae001;
/* 431 */         String sql3 = "update net_ae10@SB_NET_LINK set cae006='2',cae009='' where cae001=" + cae001;
/*     */         try {
/* 433 */           pstmt = conn.prepareStatement(sql1);
/* 434 */           count = pstmt.executeUpdate();
/* 435 */           if (count < 1)
/* 436 */             throw new AppException("鏈壘鍒扮綉涓婄敵鎶ユ暟鎹紒"); 
/* 437 */           pstmt = conn.prepareStatement(sql2);
/* 438 */           count = pstmt.executeUpdate();
/* 439 */           if (count < 1)
/* 440 */             throw new AppException("鏈壘鍒扮綉涓婄敵鎶ユ暟鎹紒"); 
/* 441 */           pstmt = conn.prepareStatement(sql3);
/* 442 */           count = pstmt.executeUpdate();
/* 443 */           if (count < 1)
/* 444 */             throw new AppException("鏈壘鍒扮綉涓婄敵鎶ユ暟鎹紒"); 
/* 445 */         } catch (SQLException e) {
/* 446 */           e.printStackTrace();
/*     */         } 
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 452 */     if ("431916247945b37c7f2144cce3d8d6ac".equalsIgnoreCase(userlog.getFunctionid())) {
/* 453 */       int count = 0;
/* 454 */       CommonQueryBS queryNet_ae02 = new CommonQueryBS();
/* 455 */       queryNet_ae02.setConnection(sess.connection());
/* 456 */       String sql = "select * from sb_ae10_app@jxsmk31 where  cae013='" + opseno + "'";
/* 457 */       queryNet_ae02.setQuerySQL(sql);
/* 458 */       Vector<?> vectorNet_ae02 = queryNet_ae02.query();
/* 459 */       Iterator<?> iterator_org = vectorNet_ae02.iterator();
/* 460 */       while (iterator_org.hasNext()) {
/* 461 */         HashMap tmp = (HashMap)iterator_org.next();
/* 462 */         Long cae001 = Long.valueOf(Long.parseLong(tmp.get("cae001").toString()));
/* 463 */         PreparedStatement pstmt = null;
/* 464 */         Connection conn = sess.connection();
/* 465 */         String sql1 = "update sb_ae10_app@jxsmk31 a set a.cae006='2',a.cae009='',clbz='0',clsj='' where a.cae001=" + cae001;
/* 466 */         String sql2 = "update sb_ac21_app@jxsmk31 a set clbz='0',clsj='' where cae001=" + cae001;
/* 467 */         String sql3 = "update sb_ac22_app@jxsmk31 a set clbz='0',clsj='' where cae001=" + cae001;
/*     */         try {
/* 469 */           pstmt = conn.prepareStatement(sql1);
/* 470 */           count = pstmt.executeUpdate();
/* 471 */           if (count < 1)
/* 472 */             throw new AppException("鏈壘鍒癮pp鐢虫姤鏁版嵁锛?); 
/* 473 */           pstmt = conn.prepareStatement(sql2);
/* 474 */           count = pstmt.executeUpdate();
/* 475 */           if (count < 1)
/* 476 */             throw new AppException("鏈壘鍒癮pp鐢虫姤鏁版嵁锛?); 
/* 477 */           pstmt = conn.prepareStatement(sql3);
/* 478 */           count = pstmt.executeUpdate();
/* 479 */           if (count < 1)
/* 480 */             throw new AppException("鏈壘鍒癮pp鐢虫姤鏁版嵁锛?); 
/* 481 */         } catch (SQLException e) {
/* 482 */           e.printStackTrace();
/*     */         } 
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 489 */     if ("37efd075cf23a4ef4877014a958d28f6".equalsIgnoreCase(userlog.getFunctionid())) {
/* 490 */       int count = 0;
/* 491 */       CommonQueryBS queryNet_ae02 = new CommonQueryBS();
/* 492 */       queryNet_ae02.setConnection(sess.connection());
/* 493 */       String sql = "select * from sb_ae10_app@jxsmk31 where  cae013='" + opseno + "'";
/* 494 */       queryNet_ae02.setQuerySQL(sql);
/* 495 */       Vector<?> vectorNet_ae02 = queryNet_ae02.query();
/* 496 */       Iterator<?> iterator_org = vectorNet_ae02.iterator();
/* 497 */       while (iterator_org.hasNext()) {
/* 498 */         HashMap tmp = (HashMap)iterator_org.next();
/* 499 */         Long cae001 = Long.valueOf(Long.parseLong(tmp.get("cae001").toString()));
/* 500 */         PreparedStatement pstmt = null;
/* 501 */         Connection conn = sess.connection();
/* 502 */         String sql1 = "update sb_ae10_app@jxsmk31 a set a.cae006='2',a.cae009='',clbz='0',clsj='' where a.cae001=" + cae001;
/* 503 */         String sql2 = "update sb_ac23_app@jxsmk31 a set clbz='0',clsj='' where cae001=" + cae001;
/*     */         
/*     */         try {
/* 506 */           pstmt = conn.prepareStatement(sql1);
/* 507 */           count = pstmt.executeUpdate();
/* 508 */           if (count < 1)
/* 509 */             throw new AppException("鏈壘鍒癮pp鐢虫姤鏁版嵁锛?); 
/* 510 */           pstmt = conn.prepareStatement(sql2);
/* 511 */           count = pstmt.executeUpdate();
/* 512 */           if (count < 1) {
/* 513 */             throw new AppException("鏈壘鍒癮pp鐢虫姤鏁版嵁锛?);
/*     */ 
/*     */           
/*     */           }
/*     */ 
/*     */         
/*     */         }
/* 520 */         catch (SQLException e) {
/* 521 */           e.printStackTrace();
/*     */         } 
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 527 */     if (userlog.getFunctionid().equalsIgnoreCase("300a8511c64e9f40203fe72e9028e62d") || 
/* 528 */       userlog.getFunctionid().equalsIgnoreCase("4028c7cb16f5a2230116f5e8b455000c") || 
/* 529 */       userlog.getFunctionid().equalsIgnoreCase("7cb9ef4fde93c4bb742dbf890cbc73c1") || 
/* 530 */       userlog.getFunctionid().equalsIgnoreCase("7532745C780D03C5EE793A2F0F8B9F3D") || 
/* 531 */       userlog.getFunctionid().equalsIgnoreCase("7aa22a39c468a1402b7373647719c384") || 
/* 532 */       userlog.getFunctionid().equalsIgnoreCase("6BE16D00ACB53F5B2630FE53A2F1C887") || 
/* 533 */       userlog.getFunctionid().equalsIgnoreCase("36911b2ccff0cf6415f024636aa76d3c") || 
/* 534 */       userlog.getFunctionid().equalsIgnoreCase("2ddb5325a847236f1bbd3cba674d400d") || 
/* 535 */       userlog.getFunctionid().equalsIgnoreCase("4e906420b8db05822c3bfb75df9d2977") || 
/* 536 */       userlog.getFunctionid().equalsIgnoreCase("60bd2ea9f7f475ae137d8a02d8114605") || 
/* 537 */       userlog.getFunctionid().equalsIgnoreCase("4c0514b9c7adb05117db97e59e92026c") || 
/* 538 */       userlog.getFunctionid().equalsIgnoreCase("526bee7e98b2285f6df9c05bf5923fc7") || 
/* 539 */       userlog.getFunctionid().equalsIgnoreCase("4166DF48D3651A5B5DF0888C4B6D53B4") || 
/* 540 */       userlog.getFunctionid().equalsIgnoreCase("330f42a3b430a02f2aabd91c9bf968ed") || 
/* 541 */       userlog.getFunctionid().equalsIgnoreCase("1624355c704f0277672d536e23c382de") || 
/* 542 */       userlog.getFunctionid().equalsIgnoreCase("424911c5656b6ce920bbcbd865d675fa") || 
/* 543 */       userlog.getFunctionid().equalsIgnoreCase("4377f70fe0af95d2560510ca450d1ea2") || 
/* 544 */       userlog.getFunctionid().equalsIgnoreCase("3333317f1690462d64dacb81ca2e7614") || 
/* 545 */       userlog.getFunctionid().equalsIgnoreCase("589f475bf9f1c8d1464e94a58e395f9a") || 
/* 546 */       userlog.getFunctionid().equalsIgnoreCase("3aa757268347d109177a23cc7b4c0d97") || 
/* 547 */       userlog.getFunctionid().equalsIgnoreCase("3fcc459b65c967172f5d8886b6a32b70") || 
/* 548 */       userlog.getFunctionid().equalsIgnoreCase("6b7f8af6eef0579c3ab0c44786c36055") || 
/* 549 */       userlog.getFunctionid().equalsIgnoreCase("4b30bcde6b8b8239180376b7422454b9") || 
/* 550 */       userlog.getFunctionid().equalsIgnoreCase("1c71eadce70d097f3e049d71dcb6a943") || 
/* 551 */       userlog.getFunctionid().equalsIgnoreCase("6A2E80F8734C64159DF446BD354E1492") || 
/* 552 */       userlog.getFunctionid().equalsIgnoreCase("7e5ba5facc3637bd46caa150d22764bf") || 
/* 553 */       userlog.getFunctionid().equalsIgnoreCase("68F74A3F843D5EAA68303BCEAEE696E6")) {
/*     */ 
/*     */ 
/*     */       
/* 557 */       List<Adf2> adf2List = sess.createQuery("from Adf2 a where a.opseno=:opseno and a.eae024='0'").setLong("opseno", opseno.longValue()).list();
/* 558 */       if (adf2List.size() == 1) {
/* 559 */         Adf2 adf2 = adf2List.get(0);
/* 560 */         if (adf2.getEzd007().equals("1")) {
/* 561 */           throw new AppException("璐㈡斂宸插埌璐︿笉鍏佽鍥為€€锛?);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*     */         }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       }
/* 578 */       else if (adf2List.size() > 1) {
/*     */         
/* 580 */         for (Adf2 adf2 : adf2List) {
/*     */           
/* 582 */           if (adf2.getEzd007().equals("1")) {
/* 583 */             throw new AppException("璐㈡斂宸插埌璐︿笉鍏佽鍥為€€锛?);
/*     */           }
/*     */         } 
/*     */       } 
/*     */     } 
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
/* 605 */     if (userlog.getFunctionid().equalsIgnoreCase("544b276535774eb119d4dfdba84f4f9c")) {
/* 606 */       HBSession session = HBUtil.getHBSession();
/* 607 */       session.flush();
/* 608 */       CallableStatement proc = null;
/* 609 */       String msg = "";
/*     */       try {
/* 611 */         proc = session.connection().prepareCall("{ call sbp_lfjkbdh_interface_jx.p_xcbht(?,?,?) }");
/* 612 */         proc.setLong(1, userlog.getOpseno().longValue());
/* 613 */         proc.registerOutParameter(2, 12);
/* 614 */         proc.registerOutParameter(3, 12);
/* 615 */         proc.execute();
/* 616 */         Integer ret = Integer.valueOf(proc.getInt(2));
/* 617 */         msg = proc.getString(3);
/* 618 */         if (ret.intValue() < 0) {
/* 619 */           throw new AppException(msg);
/*     */         }
/* 621 */         if (proc != null) {
/* 622 */           proc.close();
/*     */         }
/* 624 */       } catch (Exception e) {
/* 625 */         throw new AppException(msg, e);
/*     */       } 
/*     */     } 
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
/* 647 */     sess.flush();
/*     */   }
/*     */ 
/*     */   
/*     */   public void doAfterRollBack(Long opseno) throws AppException {
/* 652 */     HBSession sess = HBUtil.getHBSession();
/* 653 */     sess.flush();
/* 654 */     SbdsUserlog userlog = (SbdsUserlog)sess.load(SbdsUserlog.class, opseno);
/*     */     
/* 656 */     if ("admin".equals(SysUtil.getCacheCurrentUser().getUser().getUsername())) {
/* 657 */       CommonQueryBS query = new CommonQueryBS();
/* 658 */       query.setConnection(sess.connection());
/* 659 */       String sql = "select count(1) qmcbsum from QMCB_USERLOG a where a.aab149='" + userlog.getFunctionid() + "'" + 
/* 660 */         "and a.aab149 in (" + "'2dbfc87ff1f232635045b0b2e9da7f03'" + 
/* 661 */         ",'57d8d3ccee136f5425e43f54e8c1de12'" + 
/* 662 */         ")";
/*     */       
/* 664 */       query.setQuerySQL(sql);
/* 665 */       Vector<?> vector = query.query();
/* 666 */       Iterator<?> iterator = vector.iterator();
/* 667 */       if (iterator != null)
/*     */       {
/* 669 */         while (iterator.hasNext()) {
/*     */           
/* 671 */           HashMap tmp = (HashMap)iterator.next();
/* 672 */           Long qmcbsum = Long.valueOf(Long.parseLong(tmp.get("qmcbsum").toString()));
/* 673 */           if (qmcbsum.longValue() > 0L) {
/* 674 */             (new QmcbService()).qmcb_back(opseno);
/*     */           }
/*     */         } 
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/* 681 */     RBDTO dto = new RBDTO();
/* 682 */     dto.setIN_MODSEQ(String.valueOf(opseno));
/* 683 */     dto.setIN_AAB301("330499");
/*     */     
/* 685 */     if (!"1D6516B83FCEDE71CF85C71C88262894".equals(userlog.getFunctionid()) && !"35641b6612a47a4f5b547a2646ba7b43".equals(userlog.getFunctionid()))
/*     */     {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 696 */       if (!"111443779680740d5b9180a6e263c156".equals(userlog.getFunctionid())) "28ad5d1da4aa677265bb2b08f51e349d".equals(userlog.getFunctionid()); 
/*     */     }
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\common\SiisOplogHelpImpl.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
