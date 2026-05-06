/*      */ package WEB.com.insigma.siis.local.business.task.tasktable;
/*      */ 
/*      */ import com.insigma.odin.framework.AppException;
/*      */ import com.insigma.odin.framework.BSSupport;
/*      */ import com.insigma.odin.framework.persistence.HBSession;
/*      */ import com.insigma.odin.framework.persistence.HBUtil;
/*      */ import com.insigma.siis.local.business.common.entity.Ac01;
/*      */ import com.insigma.siis.local.business.task.taskdto.BJ8001DTO;
/*      */ import com.insigma.siis.local.business.task.taskdto.BJ8003DTO;
/*      */ import com.insigma.siis.local.business.task.taskdto.BJ8006DTO;
/*      */ import com.insigma.siis.local.business.task.taskdto.BJ8008DTO;
/*      */ import com.insigma.siis.local.business.task.taskdto.BJ8009DTO;
/*      */ import com.insigma.siis.local.business.task.taskdto.UploadTableDTO;
/*      */ import com.insigma.siis.local.business.task.taskdto.YLCHPZDTO;
/*      */ import com.insigma.siis.local.business.task.taskdto.YLCHPZQKBDTO;
/*      */ import com.insigma.siis.local.business.task.taskdto.ZY7100DTO;
/*      */ import com.insigma.siis.local.business.task.taskdto.ZY7102DTO;
/*      */ import com.insigma.siis.local.business.task.taskdto.ZY7103CRDTO;
/*      */ import com.insigma.siis.local.business.task.taskdto.ZY7103DTO;
/*      */ import com.insigma.siis.local.business.task.taskdto.ZY7104DTO;
/*      */ import com.insigma.siis.local.business.task.taskdto.ZY7105DTO;
/*      */ import com.insigma.siis.local.business.task.taskdto.ZYD01DTO;
/*      */ import com.insigma.siis.local.business.task.taskdto.ZYD02DTO;
/*      */ import com.insigma.siis.local.business.task.tasktable.moneyToChineseDemo;
/*      */ import com.insigma.siis.local.business.task.tasktable.oracle_jdbc;
/*      */ import com.insigma.siis.local.util.DateUtil;
/*      */ import com.lbs.leaf.cp.util.SysUtil;
/*      */ import java.math.BigDecimal;
/*      */ import java.sql.CallableStatement;
/*      */ import java.sql.Date;
/*      */ import java.sql.PreparedStatement;
/*      */ import java.sql.SQLException;
/*      */ import java.sql.Timestamp;
/*      */ import java.util.Iterator;
/*      */ import org.hibernate.Query;
/*      */ import org.hibernate.SQLQuery;
/*      */ 
/*      */ public class TaskTableBS
/*      */   extends BSSupport
/*      */ {
/*      */   public Long getaaz308() throws AppException {
/*   42 */     oracle_jdbc jdbc = new oracle_jdbc();
/*   43 */     jdbc.getConnection();
/*   44 */     CallableStatement proc = null;
/*   45 */     String retmsg = "";
/*   46 */     Long aaz308 = Long.valueOf(0L);
/*      */     
/*      */     try {
/*   49 */       proc = jdbc.getConn().prepareCall("{call getaaz308(?)}");
/*   50 */       proc.registerOutParameter(1, 4);
/*   51 */       proc.execute();
/*      */       
/*   53 */       aaz308 = Long.valueOf(proc.getLong(1));
/*      */       
/*   55 */       if (jdbc.getConn() != null) {
/*   56 */         jdbc.getConn().close();
/*      */       }
/*   58 */       if (proc != null) {
/*   59 */         proc.close();
/*   60 */         proc = null;
/*      */       }
/*      */     
/*   63 */     } catch (Exception e) {
/*      */       
/*   65 */       e.printStackTrace();
/*      */     } finally {
/*      */       
/*      */       try {
/*   69 */         if (jdbc.getConn() != null) {
/*   70 */           jdbc.getConn().close();
/*      */         }
/*   72 */         if (proc != null) {
/*   73 */           proc.close();
/*   74 */           proc = null;
/*      */         }
/*      */       
/*   77 */       } catch (Exception e) {
/*   78 */         System.out.println(e);
/*      */       } 
/*      */     } 
/*   81 */     return aaz308;
/*      */   }
/*      */   
/*      */   public String getAGA001(String aaz308) throws AppException {
/*   85 */     oracle_jdbc jdbc = new oracle_jdbc();
/*   86 */     jdbc.getConnection();
/*   87 */     CallableStatement proc = null;
/*   88 */     String retmsg = "";
/*   89 */     String aga001 = "";
/*      */     
/*      */     try {
/*   92 */       proc = jdbc.getConn().prepareCall("{call Pkg_Trans.Pro_8001(?,?,?,?)}");
/*   93 */       proc.setString(1, aaz308);
/*   94 */       proc.registerOutParameter(2, 12);
/*   95 */       proc.registerOutParameter(3, 12);
/*   96 */       proc.registerOutParameter(4, 12);
/*   97 */       proc.execute();
/*      */       
/*   99 */       String Retcode = proc.getString(3);
/*  100 */       String Retmsg = proc.getString(4);
/*  101 */       if (Retcode.equals("0")) {
/*  102 */         aga001 = proc.getString(2);
/*      */       } else {
/*  104 */         throw new AppException("娌℃湁鑾峰彇鍒版祦姘村彿!" + Retmsg);
/*      */       } 
/*  106 */       if (jdbc.getConn() != null) {
/*  107 */         jdbc.getConn().close();
/*      */       }
/*  109 */       if (proc != null) {
/*  110 */         proc.close();
/*  111 */         proc = null;
/*      */       }
/*      */     
/*  114 */     } catch (Exception e) {
/*      */       
/*  116 */       e.printStackTrace();
/*      */     } finally {
/*      */       
/*      */       try {
/*  120 */         if (jdbc.getConn() != null) {
/*  121 */           jdbc.getConn().close();
/*      */         }
/*  123 */         if (proc != null) {
/*  124 */           proc.close();
/*  125 */           proc = null;
/*      */         }
/*      */       
/*  128 */       } catch (Exception e) {
/*  129 */         System.out.println(e);
/*      */       } 
/*      */     } 
/*  132 */     return aga001;
/*      */   }
/*      */ 
/*      */   
/*      */   public Long jy8002(String aga001) throws AppException {
/*  137 */     oracle_jdbc jdbc = new oracle_jdbc();
/*  138 */     jdbc.getConnection();
/*  139 */     CallableStatement proc = null;
/*  140 */     String retmsg = "";
/*      */     
/*      */     try {
/*  143 */       proc = jdbc.getConn().prepareCall("{call Pkg_Trans.Pro_8002(?,?,?)}");
/*  144 */       proc.setString(1, aga001);
/*  145 */       proc.registerOutParameter(2, 12);
/*  146 */       proc.registerOutParameter(3, 12);
/*  147 */       proc.execute();
/*      */ 
/*      */       
/*  150 */       if (jdbc.getConn() != null) {
/*  151 */         jdbc.getConn().close();
/*      */       }
/*  153 */       if (proc != null) {
/*  154 */         proc.close();
/*  155 */         proc = null;
/*      */       }
/*      */     
/*  158 */     } catch (Exception e) {
/*      */       
/*  160 */       e.printStackTrace();
/*      */     } finally {
/*      */       
/*      */       try {
/*  164 */         if (jdbc.getConn() != null) {
/*  165 */           jdbc.getConn().close();
/*      */         }
/*  167 */         if (proc != null) {
/*  168 */           proc.close();
/*  169 */           proc = null;
/*      */         }
/*      */       
/*  172 */       } catch (Exception e) {
/*  173 */         System.out.println(e);
/*      */       } 
/*      */     } 
/*  176 */     return null;
/*      */   }
/*      */   
/*      */   public String jy7100(String aaz308) throws AppException {
/*  180 */     oracle_jdbc jdbc = new oracle_jdbc();
/*  181 */     jdbc.getConnection();
/*  182 */     CallableStatement proc = null;
/*  183 */     String retmsg = "";
/*  184 */     String Retcode = "";
/*      */     
/*      */     try {
/*  187 */       proc = jdbc.getConn().prepareCall("{call Pkg_Trans.Pro_7100(?,?,?)}");
/*  188 */       proc.setString(1, aaz308);
/*  189 */       proc.registerOutParameter(2, 12);
/*  190 */       proc.registerOutParameter(3, 12);
/*  191 */       proc.execute();
/*      */       
/*  193 */       Retcode = proc.getString(2);
/*  194 */       String Retmsg = proc.getString(3);
/*      */       
/*  196 */       if (jdbc.getConn() != null) {
/*  197 */         jdbc.getConn().close();
/*      */       }
/*  199 */       if (proc != null) {
/*  200 */         proc.close();
/*  201 */         proc = null;
/*      */       }
/*      */     
/*  204 */     } catch (Exception e) {
/*      */       
/*  206 */       e.printStackTrace();
/*      */     } finally {
/*      */       
/*      */       try {
/*  210 */         if (jdbc.getConn() != null) {
/*  211 */           jdbc.getConn().close();
/*      */         }
/*  213 */         if (proc != null) {
/*  214 */           proc.close();
/*  215 */           proc = null;
/*      */         }
/*      */       
/*  218 */       } catch (Exception e) {
/*  219 */         System.out.println(e);
/*      */       } 
/*      */     } 
/*  222 */     return Retcode;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getAab301(String aac001, String aae140, String aac008) throws AppException {
/*  230 */     HBSession sess = HBUtil.getHBSession();
/*  231 */     SQLQuery query = sess.createSQLQuery("select distinct d.aab301 from Ac01 a, Ac02 b, Ac20 c, Ae10 d where a.aac001 = b.aac001  and b.aaz159 = c.aaz159 and c.aaz001 = d.aaz001 and a.aac001 =:aac001 and c.aae140 =:aae140 and b.aac008 = :aac008 ");
/*      */     
/*  233 */     query.setString("aac001", aac001);
/*  234 */     query.setString("aae140", aae140);
/*  235 */     query.setString("aac008", aac008);
/*  236 */     String aab301 = "";
/*  237 */     if (query.list().size() > 0) {
/*  238 */       aab301 = query.list().get(0).toString();
/*      */     } else {
/*  240 */       throw new AppException("娌℃湁鑾峰彇鍒拌浜哄憳缁熺鍖?");
/*      */     } 
/*      */     
/*  243 */     return aab301;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void SaveZy_7103Zhu(ZY7103CRDTO dto) throws AppException {
/*  249 */     HBSession sess = HBUtil.getHBSession();
/*      */     
/*  251 */     Query ac01query = sess.createQuery("from Ac01 where aac001=:aac001");
/*  252 */     ac01query.setString("aac001", dto.getAac001());
/*  253 */     Ac01 ac01 = ac01query.list().get(0);
/*  254 */     Long nl = Long.valueOf(0L);
/*  255 */     ZY7102DTO dto7102 = new ZY7102DTO();
/*  256 */     String aae005 = null;
/*  257 */     SQLQuery query = sess.createSQLQuery("select aga001,aaa027,aac002,aac003,nvl(floor((sbp_common.F_CalcMonthsMar(substr(:aac006,0,6),to_char(sysdate,'yyyymm'))-1)/12),0),aae005 from ZY_7102 where aaz308=:aaz308");
/*  258 */     query.setLong("aac006", ac01.getAac006().longValue());
/*  259 */     query.setLong("aaz308", dto.getAaz308_7102().longValue());
/*  260 */     Iterator<Object[]> ite = query.list().iterator();
/*  261 */     while (ite.hasNext()) {
/*  262 */       Object[] obj = ite.next();
/*      */       
/*  264 */       dto7102.setAga001(obj[0].toString());
/*  265 */       dto7102.setAaa027(obj[1].toString());
/*  266 */       dto7102.setAac002(obj[2].toString());
/*  267 */       dto7102.setAac003(obj[3].toString());
/*      */       
/*  269 */       nl = Long.valueOf(Long.parseLong(obj[4].toString()));
/*  270 */       aae005 = obj[5].toString();
/*      */     } 
/*      */ 
/*      */     
/*  274 */     String aab301 = getAab301(dto.getAac001(), "20", "1");
/*  275 */     if (aab301 == null || aab301.equals("")) {
/*  276 */       throw new AppException("娌℃湁鑾峰彇鍒拌浜哄憳缁熺鍖?");
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*  281 */     Long aaz308 = getaaz308();
/*      */ 
/*      */     
/*  284 */     ZY7103DTO dto_7103 = new ZY7103DTO();
/*  285 */     dto_7103.setAaz308(aaz308);
/*  286 */     dto_7103.setAga001(dto7102.getAga001());
/*  287 */     dto_7103.setAac077(dto.getAac077());
/*  288 */     SaveZy_7103(dto_7103);
/*      */     
/*  290 */     ZYD02DTO dto_d02 = new ZYD02DTO();
/*  291 */     dto_d02.setAaz308(aaz308);
/*  292 */     dto_d02.setAga001(dto7102.getAga001());
/*  293 */     dto_d02.setAab299(dto7102.getAaa027());
/*  294 */     dto_d02.setAab301(aab301);
/*  295 */     dto_d02.setAac002(ac01.getAae135());
/*  296 */     dto_d02.setAac003(dto7102.getAac003());
/*  297 */     dto_d02.setAac004(ac01.getAac004());
/*  298 */     dto_d02.setBkc120(nl);
/*  299 */     dto_d02.setAae005((dto.getAae005() == null) ? "12345" : dto.getAae005());
/*  300 */     dto_d02.setAac009(ac01.getAac009());
/*  301 */     dto_d02.setAae140("310");
/*  302 */     dto_d02.setAac010((ac01.getAac010() == null) ? "娌″～" : ac01.getAac010());
/*  303 */     dto_d02.setAae006((ac01.getAae006() == null) ? "娌″～" : ac01.getAae006());
/*  304 */     if (aab301.equals("330411")) {
/*  305 */       dto_d02.setAae007("314031");
/*  306 */       dto_d02.setAae009("鍢夊叴甯傝储鏀垮眬鍖荤枟淇濋櫓鍩洪噾涓撴埛");
/*  307 */       dto_d02.setBae214("鍢夊叴甯傛垚绉€璺?28鍙?);
/*  308 */       dto_d02.setBae007("314031");
/*      */     } else {
/*  310 */       dto_d02.setAae007("314000");
/*  311 */       dto_d02.setAae009("鍢夊叴甯傝储鏀垮眬鍖荤枟淇濋櫓鍩洪噾涓撴埛");
/*  312 */       dto_d02.setBae214("鍢夊叴甯傚噷鍏璺?683鍙?);
/*  313 */       dto_d02.setBae007("314000");
/*      */     } 
/*  315 */     dto_d02.setBac200("1");
/*  316 */     dto_d02.setAae008("313335081013");
/*  317 */     dto_d02.setAae010("110101800200003542");
/*  318 */     dto_d02.setEab218("鍢夊叴閾惰鎬昏钀ヤ笟閮?);
/*  319 */     dto_d02.setAae011(SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/*  320 */     dto_d02.setBae005("0573-82053408");
/*  321 */     SaveZy_D02(dto_d02);
/*      */ 
/*      */     
/*  324 */     BJ8006DTO dto_8006 = new BJ8006DTO();
/*  325 */     dto_8006.setAaz308(aaz308);
/*  326 */     dto_8006.setProjid(dto7102.getAga001());
/*  327 */     dto_8006.setOperatoruid(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  328 */     dto_8006.setOperatorname(SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/*  329 */     if (aab301.equals("330411")) {
/*  330 */       dto_8006.setDeptcode("001008004002076");
/*      */     } else {
/*  332 */       dto_8006.setDeptcode("001008004001096");
/*      */     } 
/*      */     
/*  335 */     dto_8006.setAreacode(aab301);
/*  336 */     dto_8006.setDeptname("鍖讳繚杞Щ澶?);
/*  337 */     dto_8006.setGmtaccept(HBUtil.getSysdate());
/*  338 */     dto_8006.setPromisetime(DateUtil.addDays(HBUtil.getSysdate(), 15));
/*  339 */     dto_8006.setPROMISEVALUE("2");
/*  340 */     dto_8006.setPROMISETYPE("1");
/*  341 */     Save_Bj8006(dto_8006);
/*      */ 
/*      */ 
/*      */     
/*  345 */     UploadTableDTO uploaddto = new UploadTableDTO();
/*  346 */     uploaddto.setAga001(dto7102.getAga001());
/*  347 */     uploaddto.setAaz308(aaz308);
/*  348 */     uploaddto.setBz("01");
/*  349 */     uploaddto.setJyh("7103");
/*  350 */     uploaddto.setAae014(SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/*  351 */     uploaddto.setClzt("0");
/*  352 */     uploaddto.setAaz002(dto.getAaz002());
/*  353 */     Save_UploadTable(uploaddto);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void SaveZy_7105Zhu(Long aaz308_7104, String aac001, Long aaz002) throws AppException {
/*  360 */     HBSession sess = HBUtil.getHBSession();
/*      */     
/*  362 */     Query ac01query = sess.createQuery("from Ac01 where aac001=:aac001");
/*  363 */     ac01query.setString("aac001", aac001);
/*  364 */     Ac01 ac01 = ac01query.list().get(0);
/*      */     
/*  366 */     ZY7104DTO dto7104 = new ZY7104DTO();
/*  367 */     SQLQuery query = sess.createSQLQuery("select aaz159,aaz308,aga001,aab301,aab299,aac002,aac003,aac004,bkc120,aae005,aac009,aae140,aac010,aae006,aae007,bac200,aae009,aae008,aae010,eab218,bae214,bae007,aae011,aae036 from ZY_7104 where aaz308=:aaz308");
/*  368 */     query.setLong("aaz308", aaz308_7104.longValue());
/*  369 */     Iterator<Object[]> ite = query.list().iterator();
/*  370 */     while (ite.hasNext()) {
/*  371 */       Object[] obj = ite.next();
/*  372 */       dto7104.setAaz159(Long.valueOf(Long.parseLong(obj[0].toString())));
/*  373 */       dto7104.setAaz308(Long.valueOf(Long.parseLong(obj[1].toString())));
/*  374 */       dto7104.setAga001((obj[2] == null) ? "" : obj[2].toString());
/*  375 */       dto7104.setAab301((obj[3] == null) ? "" : obj[3].toString());
/*  376 */       dto7104.setAab299((obj[4] == null) ? "" : obj[4].toString());
/*  377 */       dto7104.setAac002((obj[5] == null) ? "" : obj[5].toString());
/*  378 */       dto7104.setAac003((obj[6] == null) ? "" : obj[6].toString());
/*  379 */       dto7104.setAac004((obj[7] == null) ? "" : obj[7].toString());
/*  380 */       dto7104.setBkc120((obj[8] == null) ? "" : obj[8].toString());
/*  381 */       dto7104.setAae005((obj[9] == null) ? "" : obj[9].toString());
/*  382 */       dto7104.setAac009((obj[10] == null) ? "" : obj[10].toString());
/*  383 */       dto7104.setAae140((obj[11] == null) ? "" : obj[11].toString());
/*  384 */       dto7104.setAac010((obj[12] == null) ? "" : obj[12].toString());
/*  385 */       dto7104.setAae006((obj[13] == null) ? "" : obj[13].toString());
/*  386 */       dto7104.setAae007((obj[14] == null) ? "" : obj[14].toString());
/*  387 */       dto7104.setBac200((obj[15] == null) ? "" : obj[15].toString());
/*  388 */       dto7104.setAae009((obj[16] == null) ? "" : obj[16].toString());
/*  389 */       dto7104.setAae008((obj[17] == null) ? "" : obj[17].toString());
/*  390 */       dto7104.setAae010((obj[18] == null) ? "" : obj[18].toString());
/*  391 */       dto7104.setEab218((obj[19] == null) ? "" : obj[19].toString());
/*  392 */       dto7104.setBae214((obj[20] == null) ? "" : obj[20].toString());
/*  393 */       dto7104.setBae007((obj[21] == null) ? "" : obj[21].toString());
/*  394 */       dto7104.setAae011((obj[22] == null) ? "" : obj[22].toString());
/*  395 */       dto7104.setAae036((obj[23] == null) ? "" : obj[23].toString());
/*      */     } 
/*      */     
/*  398 */     Long begin_aae003 = Long.valueOf(0L);
/*  399 */     Long end_aae003 = Long.valueOf(0L);
/*      */     
/*  401 */     Double aae019 = Double.valueOf(0.0D);
/*      */ 
/*      */     
/*  404 */     String aab301 = getAab301(aac001, "20", "4");
/*  405 */     if (aab301 == null || aab301.equals("")) {
/*  406 */       throw new AppException("娌℃湁鑾峰彇鍒拌浜哄憳缁熺鍖?");
/*      */     }
/*      */ 
/*      */     
/*  410 */     CallableStatement proc = null;
/*  411 */     String msg = "";
/*      */     try {
/*  413 */       proc = sess
/*  414 */         .connection()
/*  415 */         .prepareCall(
/*  416 */           "{ call getylchpz(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)}");
/*  417 */       proc.setString(1, aaz002.toString());
/*  418 */       proc.registerOutParameter(2, 12);
/*  419 */       proc.registerOutParameter(3, 12);
/*  420 */       proc.registerOutParameter(4, 12);
/*  421 */       proc.registerOutParameter(5, 12);
/*  422 */       proc.registerOutParameter(6, 12);
/*  423 */       proc.registerOutParameter(7, 12);
/*  424 */       proc.registerOutParameter(8, 12);
/*  425 */       proc.registerOutParameter(9, 12);
/*  426 */       proc.registerOutParameter(10, 12);
/*  427 */       proc.registerOutParameter(11, 12);
/*  428 */       proc.registerOutParameter(12, 12);
/*  429 */       proc.registerOutParameter(13, 8);
/*  430 */       proc.registerOutParameter(14, 12);
/*  431 */       proc.registerOutParameter(15, 12);
/*  432 */       proc.registerOutParameter(16, 12);
/*  433 */       proc.registerOutParameter(17, 12);
/*  434 */       proc.registerOutParameter(18, 12);
/*  435 */       proc.registerOutParameter(19, 12);
/*  436 */       proc.registerOutParameter(20, 12);
/*  437 */       proc.execute();
/*  438 */       begin_aae003 = Long.valueOf(proc.getLong(19));
/*  439 */       end_aae003 = Long.valueOf(proc.getLong(20));
/*      */       
/*  441 */       aae019 = Double.valueOf(proc.getDouble(13));
/*      */       
/*  443 */       sess.flush();
/*  444 */     } catch (Exception e) {
/*  445 */       throw new AppException(msg, e);
/*      */     } finally {
/*      */       try {
/*  448 */         if (proc != null)
/*  449 */           proc.close(); 
/*  450 */       } catch (SQLException ex) {
/*  451 */         throw new AppException("", ex);
/*      */       } 
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/*  457 */     Long aaz308 = getaaz308();
/*      */     
/*  459 */     ZY7105DTO dto_7105 = new ZY7105DTO();
/*  460 */     dto_7105.setAaz308(aaz308);
/*  461 */     dto_7105.setAga001(dto7104.getAga001());
/*  462 */     dto_7105.setAac002(dto7104.getAac002());
/*  463 */     dto_7105.setAac003(dto7104.getAac003());
/*  464 */     dto_7105.setAac004(dto7104.getAac004());
/*  465 */     dto_7105.setAkc336(aae019);
/*  466 */     dto_7105.setAae011(SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/*  467 */     dto_7105.setBkc013(Long.valueOf(1L));
/*  468 */     SaveZy_7105(dto_7105);
/*      */ 
/*      */ 
/*      */     
/*  472 */     Save_ylchpz(aaz308, aaz002);
/*  473 */     Save_ylchpzqkb(aaz308, aaz002, aac001);
/*      */ 
/*      */ 
/*      */     
/*  477 */     BJ8006DTO dto_8006 = new BJ8006DTO();
/*  478 */     dto_8006.setAaz308(aaz308);
/*  479 */     dto_8006.setProjid(dto7104.getAga001());
/*  480 */     dto_8006.setOperatoruid(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  481 */     dto_8006.setOperatorname(SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/*  482 */     if (aab301.equals("330411")) {
/*  483 */       dto_8006.setDeptcode("001008004002076");
/*  484 */       dto_8006.setAreacode("330411");
/*      */     } else {
/*  486 */       dto_8006.setDeptcode("001008004001096");
/*  487 */       dto_8006.setAreacode("330402");
/*      */     } 
/*  489 */     dto_8006.setDeptname("鍖讳繚杞Щ澶?);
/*  490 */     dto_8006.setGmtaccept(HBUtil.getSysdate());
/*  491 */     dto_8006.setPromisetime(DateUtil.addDays(HBUtil.getSysdate(), 5));
/*  492 */     dto_8006.setPROMISEVALUE("3");
/*  493 */     dto_8006.setPROMISETYPE("1");
/*  494 */     Save_Bj8006(dto_8006);
/*      */ 
/*      */     
/*  497 */     BJ8008DTO dto_8008 = new BJ8008DTO();
/*  498 */     dto_8008.setAaz308(aaz308);
/*  499 */     dto_8008.setProjid(dto7104.getAga001());
/*  500 */     dto_8008.setOperatoruid(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  501 */     dto_8008.setOperatorname(SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/*  502 */     if (aab301.equals("330411")) {
/*  503 */       dto_8008.setDeptcode("001008004002076");
/*      */     } else {
/*      */       
/*  506 */       dto_8008.setDeptcode("001008004001096");
/*      */     } 
/*  508 */     dto_8008.setAreacode(aab301);
/*  509 */     dto_8008.setDeptname("鍖讳繚杞Щ澶?);
/*  510 */     dto_8008.setGmtservice(HBUtil.getSysdate());
/*  511 */     dto_8008.setResult("08");
/*  512 */     Save_Bj8008(dto_8008);
/*      */ 
/*      */     
/*  515 */     BJ8009DTO dto_8009 = new BJ8009DTO();
/*  516 */     dto_8009.setAaz308(aaz308);
/*  517 */     dto_8009.setProjid(dto7104.getAga001());
/*  518 */     dto_8009.setAreacode(aab301);
/*  519 */     dto_8009.setTake_receive_name(dto7104.getAac003());
/*  520 */     dto_8009.setTake_receive_phone(ac01.getEac101());
/*      */     
/*  522 */     dto_8009.setTake_code("111");
/*  523 */     dto_8009.setTake_way("99");
/*  524 */     dto_8009.setTake_address((ac01.getAac010() == null) ? "娌″～" : ac01.getAac010());
/*  525 */     Save_Bj8009(dto_8009);
/*      */ 
/*      */ 
/*      */     
/*  529 */     UploadTableDTO dto = new UploadTableDTO();
/*  530 */     dto.setAga001(dto7104.getAga001());
/*  531 */     dto.setAaz308(aaz308);
/*  532 */     dto.setBz("02");
/*  533 */     dto.setJyh("7105");
/*  534 */     dto.setAae014(SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/*  535 */     dto.setClzt("0");
/*  536 */     dto.setAaz002(aaz002);
/*  537 */     Save_UploadTable(dto);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void SaveZy_7106Zhu(Long aaz308_7106, String aac001, Long aaz002) throws AppException {
/*  544 */     HBSession sess = HBUtil.getHBSession();
/*  545 */     SQLQuery query = sess.createSQLQuery("select aga001 from task_table  where aaz308=:aaz308 ");
/*  546 */     query.setLong("aaz308", aaz308_7106.longValue());
/*      */     
/*  548 */     String aga001 = "";
/*  549 */     if (query.list().size() > 0) {
/*  550 */       aga001 = query.list().get(0).toString();
/*      */     }
/*      */     
/*  553 */     Query ac01query = sess.createQuery("from Ac01 where aac001=:aac001");
/*  554 */     ac01query.setString("aac001", aac001);
/*  555 */     Ac01 ac01 = ac01query.list().get(0);
/*      */ 
/*      */ 
/*      */     
/*  559 */     String aab301 = getAab301(aac001, "20", "1");
/*  560 */     if (aab301 == null || aab301.equals("")) {
/*  561 */       throw new AppException("娌℃湁鑾峰彇鍒拌浜哄憳缁熺鍖?");
/*      */     }
/*      */ 
/*      */     
/*  565 */     Long aaz308 = getaaz308();
/*      */     
/*  567 */     BJ8008DTO dto_8008 = new BJ8008DTO();
/*  568 */     dto_8008.setAaz308(aaz308);
/*  569 */     dto_8008.setProjid(aga001);
/*  570 */     dto_8008.setOperatoruid(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  571 */     dto_8008.setOperatorname(SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/*  572 */     if (aab301.equals("330411")) {
/*  573 */       dto_8008.setDeptcode("001008004002076");
/*      */     } else {
/*      */       
/*  576 */       dto_8008.setDeptcode("001008004001096");
/*      */     } 
/*  578 */     dto_8008.setDeptname("鍖讳繚杞Щ澶?);
/*  579 */     dto_8008.setAreacode(aab301);
/*  580 */     dto_8008.setGmtservice(HBUtil.getSysdate());
/*  581 */     dto_8008.setResult("10");
/*  582 */     Save_Bj8008(dto_8008);
/*      */ 
/*      */     
/*  585 */     BJ8009DTO dto_8009 = new BJ8009DTO();
/*  586 */     dto_8009.setAaz308(aaz308);
/*  587 */     dto_8009.setProjid(aga001);
/*  588 */     dto_8009.setAreacode(aab301);
/*  589 */     dto_8009.setTake_receive_name(ac01.getAac003());
/*  590 */     dto_8009.setTake_receive_phone(ac01.getEac101());
/*      */     
/*  592 */     dto_8009.setTake_code("111");
/*  593 */     dto_8009.setTake_way("99");
/*  594 */     dto_8009.setTake_address((ac01.getAac010() == null) ? "娌″～" : ac01.getAac010());
/*  595 */     Save_Bj8009(dto_8009);
/*      */ 
/*      */ 
/*      */     
/*  599 */     UploadTableDTO dto = new UploadTableDTO();
/*  600 */     dto.setAga001(aga001);
/*  601 */     dto.setAaz308(aaz308);
/*  602 */     dto.setBz("03");
/*  603 */     dto.setJyh("8008t");
/*  604 */     dto.setAae014(SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/*  605 */     dto.setClzt("0");
/*  606 */     dto.setAaz002(aaz002);
/*  607 */     Save_UploadTable(dto);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void SaveZy_7100(ZY7100DTO dto) throws AppException {
/*  617 */     String sql_7100 = "insert into ZY_7100(aaz308,aga001,aab301,aaa027,aac002,aac003,aae005,aae100,aae036,bke420,aae011,aae013) values (?,?,?,?,?,?,?,?,sysdate,?,?,?)";
/*  618 */     oracle_jdbc jdbc = new oracle_jdbc();
/*      */     
/*  620 */     PreparedStatement pre = null;
/*      */     
/*      */     try {
/*  623 */       jdbc.getConnection();
/*  624 */       pre = jdbc.getConn().prepareStatement(sql_7100);
/*  625 */       pre.setLong(1, dto.getAaz308().longValue());
/*  626 */       pre.setString(2, dto.getAga001());
/*  627 */       pre.setString(3, dto.getAab031());
/*  628 */       pre.setString(4, dto.getAaa027());
/*  629 */       pre.setString(5, dto.getAac002());
/*  630 */       pre.setString(6, dto.getAac003());
/*  631 */       pre.setString(7, dto.getAae005());
/*  632 */       pre.setString(8, dto.getAae100());
/*  633 */       pre.setString(9, dto.getBke420());
/*  634 */       pre.setString(10, dto.getAae011());
/*  635 */       pre.setString(11, dto.getAae013());
/*  636 */       pre.executeUpdate();
/*  637 */       pre.close();
/*  638 */     } catch (SQLException e) {
/*      */       
/*  640 */       e.printStackTrace();
/*  641 */       throw new AppException("淇濆瓨ZY_7100鎶ラ敊!");
/*      */     } finally {
/*      */       try {
/*  644 */         if (jdbc.getConn() != null) jdbc.getConn().close(); 
/*  645 */         if (pre != null) pre.close(); 
/*  646 */       } catch (SQLException e) {
/*      */         
/*  648 */         e.printStackTrace();
/*  649 */         throw new AppException("淇濆瓨ZY_7100鎶ラ敊!");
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
/*      */   public void SaveZy_7103(ZY7103DTO dto) throws AppException {
/*  663 */     String sql_7103 = "insert into ZY_7103(aaz308,aga001,aac077) values (?,?,?)";
/*  664 */     oracle_jdbc jdbc = new oracle_jdbc();
/*      */     
/*  666 */     PreparedStatement pre = null;
/*      */     
/*      */     try {
/*  669 */       jdbc.getConnection();
/*  670 */       pre = jdbc.getConn().prepareStatement(sql_7103);
/*  671 */       pre.setLong(1, dto.getAaz308().longValue());
/*  672 */       pre.setString(2, dto.getAga001());
/*  673 */       pre.setString(3, dto.getAac077());
/*  674 */       pre.executeUpdate();
/*  675 */       pre.close();
/*  676 */     } catch (SQLException e) {
/*      */       
/*  678 */       e.printStackTrace();
/*  679 */       throw new AppException("淇濆瓨ZY_7103鎶ラ敊!");
/*      */     } finally {
/*      */       try {
/*  682 */         if (jdbc.getConn() != null) jdbc.getConn().close(); 
/*  683 */         if (pre != null) pre.close(); 
/*  684 */       } catch (SQLException e) {
/*      */         
/*  686 */         e.printStackTrace();
/*  687 */         throw new AppException("淇濆瓨ZY_7103鎶ラ敊!");
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void SaveZy_7105(ZY7105DTO dto) throws AppException {
/*  697 */     String sql_7105 = "insert into ZY_7105(aaz308,aga001,aac002,aac003,aac004,akc336,aae011,aae036,bkc013) values (?,?,?,?,?,?,?,sysdate,?)";
/*  698 */     oracle_jdbc jdbc = new oracle_jdbc();
/*      */     
/*  700 */     PreparedStatement pre = null;
/*      */     
/*      */     try {
/*  703 */       jdbc.getConnection();
/*  704 */       pre = jdbc.getConn().prepareStatement(sql_7105);
/*  705 */       pre.setLong(1, dto.getAaz308().longValue());
/*  706 */       pre.setString(2, dto.getAga001());
/*  707 */       pre.setString(3, dto.getAac002());
/*  708 */       pre.setString(4, dto.getAac003());
/*  709 */       pre.setString(5, dto.getAac004());
/*  710 */       pre.setDouble(6, dto.getAkc336().doubleValue());
/*  711 */       pre.setString(7, dto.getAae011());
/*  712 */       pre.setLong(8, dto.getBkc013().longValue());
/*  713 */       pre.executeUpdate();
/*  714 */       pre.close();
/*  715 */     } catch (SQLException e) {
/*      */       
/*  717 */       e.printStackTrace();
/*  718 */       throw new AppException("淇濆瓨ZY_7105鎶ラ敊!");
/*      */     } finally {
/*      */       try {
/*  721 */         if (jdbc.getConn() != null) jdbc.getConn().close(); 
/*  722 */         if (pre != null) pre.close(); 
/*  723 */       } catch (SQLException e) {
/*      */         
/*  725 */         e.printStackTrace();
/*  726 */         throw new AppException("淇濆瓨ZY_7105鎶ラ敊!");
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void SaveZy_D01(ZYD01DTO dto) throws AppException {
/*  736 */     String sql_D01 = "insert into ZY_D01(aaz308,xh,aab301,aae140,bac213,aae030,aae031) values (?,sq_tradeid.nextval,?,?,?,?,?)";
/*  737 */     oracle_jdbc jdbc = new oracle_jdbc();
/*      */     
/*  739 */     PreparedStatement pre = null;
/*      */     
/*      */     try {
/*  742 */       jdbc.getConnection();
/*  743 */       pre = jdbc.getConn().prepareStatement(sql_D01);
/*  744 */       pre.setLong(1, dto.getAaz308().longValue());
/*  745 */       pre.setString(2, dto.getAab301());
/*  746 */       pre.setString(3, dto.getAae140());
/*  747 */       pre.setString(4, dto.getBac213());
/*  748 */       pre.setString(5, dto.getAae030());
/*  749 */       pre.setString(6, dto.getAae031());
/*  750 */       pre.executeUpdate();
/*  751 */       pre.close();
/*  752 */     } catch (SQLException e) {
/*      */       
/*  754 */       e.printStackTrace();
/*  755 */       throw new AppException("淇濆瓨ZY_D01鎶ラ敊!");
/*      */     } finally {
/*      */       try {
/*  758 */         if (jdbc.getConn() != null) jdbc.getConn().close(); 
/*  759 */         if (pre != null) pre.close(); 
/*  760 */       } catch (SQLException e) {
/*      */         
/*  762 */         e.printStackTrace();
/*  763 */         throw new AppException("淇濆瓨ZY_D01鎶ラ敊!");
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void SaveZy_D02(ZYD02DTO dto) throws AppException {
/*  773 */     oracle_jdbc jdbc = new oracle_jdbc();
/*  774 */     PreparedStatement pre = null;
/*  775 */     String sql_D02 = "insert into ZY_D02(aaz308,aga001,aab301,aab299,aac002,aac003,aac004,bkc120,aae005,aac009,aae140,aac010,aae006,aae007,bac200,aae009,aae008,aae010,eab218,bae214,bae007,aae011,aae036,bae005) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,sysdate,?) ";
/*      */ 
/*      */     
/*      */     try {
/*  779 */       jdbc.getConnection();
/*  780 */       pre = jdbc.getConn().prepareStatement(sql_D02);
/*  781 */       pre.setLong(1, dto.getAaz308().longValue());
/*  782 */       pre.setString(2, dto.getAga001());
/*  783 */       pre.setString(3, dto.getAab301());
/*  784 */       pre.setString(4, dto.getAab299());
/*  785 */       pre.setString(5, dto.getAac002());
/*  786 */       pre.setString(6, dto.getAac003());
/*  787 */       pre.setString(7, dto.getAac004());
/*  788 */       pre.setString(8, dto.getBkc120().toString());
/*  789 */       pre.setString(9, dto.getAae005());
/*  790 */       pre.setString(10, dto.getAac009());
/*  791 */       pre.setString(11, dto.getAae140());
/*  792 */       pre.setString(12, dto.getAac010());
/*  793 */       pre.setString(13, dto.getAae006());
/*  794 */       pre.setString(14, dto.getAae007());
/*  795 */       pre.setString(15, dto.getBac200());
/*  796 */       pre.setString(16, dto.getAae009());
/*  797 */       pre.setString(17, dto.getAae008());
/*  798 */       pre.setString(18, dto.getAae010());
/*  799 */       pre.setString(19, dto.getEab218());
/*  800 */       pre.setString(20, dto.getBae214());
/*  801 */       pre.setString(21, dto.getBae007());
/*  802 */       pre.setString(22, dto.getAae011());
/*  803 */       pre.setString(23, dto.getBae005());
/*  804 */       pre.executeUpdate();
/*  805 */       pre.close();
/*  806 */     } catch (SQLException e) {
/*      */       
/*  808 */       e.printStackTrace();
/*  809 */       throw new AppException("淇濆瓨ZY_D02鎶ラ敊!");
/*      */     } finally {
/*      */       try {
/*  812 */         if (jdbc.getConn() != null) jdbc.getConn().close(); 
/*  813 */         if (pre != null) pre.close(); 
/*  814 */       } catch (SQLException e) {
/*      */         
/*  816 */         e.printStackTrace();
/*  817 */         throw new AppException("淇濆瓨ZY_D02鎶ラ敊!");
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void Save_Bj8001(BJ8001DTO dto) throws AppException {
/*  826 */     oracle_jdbc jdbc = new oracle_jdbc();
/*  827 */     PreparedStatement pre = null;
/*  828 */     String sql_BJ8009 = "insert into BJ_8001(deptld, areacode, servicecodeld, applyname, applicantuid, applycardtype, applycardnumber, vctype, bustype, relbusid, applyform, memo, aaz308,operatorcode)  values (?,?,?,?,?,?,?,?,?,?,?,?,?,?) ";
/*      */ 
/*      */     
/*      */     try {
/*  832 */       jdbc.getConnection();
/*  833 */       pre = jdbc.getConn().prepareStatement(sql_BJ8009);
/*  834 */       pre.setString(1, dto.getDeptld());
/*  835 */       pre.setString(2, dto.getAreacode());
/*  836 */       pre.setString(3, dto.getServicecodeld());
/*  837 */       pre.setString(4, dto.getApplyname());
/*  838 */       pre.setString(5, dto.getApplicantuid());
/*  839 */       pre.setString(6, dto.getApplycardtype());
/*  840 */       pre.setString(7, dto.getApplycardnumber());
/*  841 */       pre.setString(8, dto.getVctype());
/*  842 */       pre.setString(9, dto.getBustype());
/*  843 */       pre.setString(10, dto.getRelbusid());
/*  844 */       pre.setString(11, dto.getApplyform());
/*  845 */       pre.setString(12, dto.getMemo());
/*  846 */       pre.setLong(13, dto.getAaz308().longValue());
/*  847 */       pre.setString(14, dto.getOperatorcode());
/*  848 */       pre.executeUpdate();
/*  849 */       pre.close();
/*  850 */     } catch (SQLException e) {
/*      */       
/*  852 */       e.printStackTrace();
/*  853 */       throw new AppException("淇濆瓨BJ8001鎶ラ敊!");
/*      */     } finally {
/*      */       try {
/*  856 */         if (jdbc.getConn() != null) jdbc.getConn().close(); 
/*  857 */         if (pre != null) pre.close(); 
/*  858 */       } catch (SQLException e) {
/*      */         
/*  860 */         e.printStackTrace();
/*  861 */         throw new AppException("淇濆瓨BJ8001鎶ラ敊!");
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void Save_Bj8003(BJ8003DTO dto) throws AppException {
/*  871 */     oracle_jdbc jdbc = new oracle_jdbc();
/*  872 */     PreparedStatement pre = null;
/*  873 */     String sql_BJ8003 = "insert into BJ_8003(projid,mattercode,deptcode,biztype,affairtype,relbizid,projectname,projectnature,recvdeptcode,recvdeptname,execdeptorgcode,applyorigin,approvetype,recvusertype,recvuserid,recvusername,affforminfo,maincode,memo,gmtapply,areacode,aaz308,OPERATORCODE,ORGCODE)  values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?) ";
/*      */ 
/*      */     
/*      */     try {
/*  877 */       jdbc.getConnection();
/*  878 */       pre = jdbc.getConn().prepareStatement(sql_BJ8003);
/*  879 */       pre.setString(1, dto.getProjid());
/*  880 */       pre.setString(2, dto.getMattercode());
/*  881 */       pre.setString(3, dto.getDeptcode());
/*  882 */       pre.setString(4, dto.getBiztype());
/*  883 */       pre.setString(5, dto.getAffairtype());
/*  884 */       pre.setString(6, dto.getRelbizid());
/*  885 */       pre.setString(7, dto.getProjectname());
/*  886 */       pre.setString(8, dto.getProjectnature());
/*  887 */       pre.setString(9, dto.getRecvdeptcode());
/*  888 */       pre.setString(10, dto.getRecvdeptname());
/*  889 */       pre.setString(11, dto.getExecdeptorgcode());
/*  890 */       pre.setString(12, dto.getApplyorigin());
/*  891 */       pre.setString(13, dto.getApprovetype());
/*  892 */       pre.setString(14, dto.getRecvusertype());
/*  893 */       pre.setString(15, dto.getRecvuserid());
/*  894 */       pre.setString(16, dto.getRecvusername());
/*  895 */       pre.setClob(17, dto.getAffforminfo());
/*  896 */       pre.setString(18, dto.getMaincode());
/*  897 */       pre.setString(19, dto.getMemo());
/*  898 */       pre.setDate(20, new Date(dto.getGmtapply().getTime()));
/*  899 */       pre.setString(21, dto.getAreacode());
/*  900 */       pre.setLong(22, dto.getAaz308().longValue());
/*  901 */       pre.setString(23, dto.getOPERATORCODE());
/*  902 */       pre.setString(24, dto.getORGCODE());
/*  903 */       pre.executeUpdate();
/*  904 */       pre.close();
/*  905 */     } catch (SQLException e) {
/*      */       
/*  907 */       e.printStackTrace();
/*  908 */       throw new AppException("淇濆瓨BJ_8003鎶ラ敊!");
/*      */     } finally {
/*      */       try {
/*  911 */         if (jdbc.getConn() != null) jdbc.getConn().close(); 
/*  912 */         if (pre != null) pre.close(); 
/*  913 */       } catch (SQLException e) {
/*      */         
/*  915 */         e.printStackTrace();
/*  916 */         throw new AppException("淇濆瓨BJ_8003鎶ラ敊!");
/*      */       } 
/*      */     } 
/*      */ 
/*      */     
/*  921 */     String sql_ApplicantVO = "insert into ApplicantVO(aaz308,applyuid,applyname,applycardtype,applycardno,isagent,contactuid,contactname,contactcardtype,contactcardno,contacttelno,address,applytype,legalman,legalcardno,legalcardtype)  values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?) ";
/*      */ 
/*      */     
/*      */     try {
/*  925 */       jdbc.getConnection();
/*  926 */       pre = jdbc.getConn().prepareStatement(sql_ApplicantVO);
/*  927 */       pre.setLong(1, dto.getAaz308().longValue());
/*  928 */       pre.setString(2, dto.getApplyuid());
/*  929 */       pre.setString(3, dto.getApplyname());
/*  930 */       pre.setString(4, dto.getApplycardtype());
/*  931 */       pre.setString(5, dto.getApplycardno());
/*  932 */       pre.setString(6, dto.getIsagent());
/*  933 */       pre.setString(7, dto.getContactuid());
/*  934 */       pre.setString(8, dto.getContactname());
/*  935 */       pre.setString(9, dto.getContactcardtype());
/*  936 */       pre.setString(10, dto.getContactcardno());
/*  937 */       pre.setString(11, dto.getContacttelno());
/*  938 */       pre.setString(12, dto.getAddress());
/*  939 */       pre.setString(13, dto.getApplytype());
/*  940 */       pre.setString(14, dto.getLegalman());
/*  941 */       pre.setString(15, dto.getLegalcardno());
/*  942 */       pre.setString(16, dto.getLegalcardtype());
/*      */       
/*  944 */       pre.executeUpdate();
/*  945 */       pre.close();
/*  946 */     } catch (SQLException e) {
/*      */       
/*  948 */       e.printStackTrace();
/*  949 */       throw new AppException("淇濆瓨ApplicantVO鎶ラ敊!");
/*      */     } finally {
/*      */       try {
/*  952 */         if (jdbc.getConn() != null) jdbc.getConn().close(); 
/*  953 */         if (pre != null) pre.close(); 
/*  954 */       } catch (SQLException e) {
/*      */         
/*  956 */         e.printStackTrace();
/*  957 */         throw new AppException("淇濆瓨ApplicantVO鎶ラ敊!");
/*      */       } 
/*      */     } 
/*      */ 
/*      */     
/*  962 */     String sql_suffInfoList = "insert into SUFFINFOLIST(aaz308,stuffname,stufftype,stuffuniid,fetchmode,stuffnum,attachname,attachpath,memo)  values (?,?,?,?,?,?,?,?,?) ";
/*      */ 
/*      */     
/*      */     try {
/*  966 */       jdbc.getConnection();
/*  967 */       pre = jdbc.getConn().prepareStatement(sql_suffInfoList);
/*  968 */       pre.setLong(1, dto.getAaz308().longValue());
/*  969 */       pre.setString(2, dto.getStuffname());
/*  970 */       pre.setString(3, dto.getStufftype());
/*  971 */       pre.setString(4, dto.getStuffuniid());
/*  972 */       pre.setString(5, dto.getFetchmode());
/*  973 */       pre.setString(6, dto.getStuffnum());
/*  974 */       pre.setString(7, dto.getAttachname());
/*  975 */       pre.setString(8, dto.getAttachpath());
/*  976 */       pre.setString(9, dto.getMemo());
/*      */       
/*  978 */       pre.executeUpdate();
/*  979 */       pre.close();
/*  980 */     } catch (SQLException e) {
/*      */       
/*  982 */       e.printStackTrace();
/*  983 */       throw new AppException("淇濆瓨SUFFINFOLIST鎶ラ敊!");
/*      */     } finally {
/*      */       try {
/*  986 */         if (jdbc.getConn() != null) jdbc.getConn().close(); 
/*  987 */         if (pre != null) pre.close(); 
/*  988 */       } catch (SQLException e) {
/*      */         
/*  990 */         e.printStackTrace();
/*  991 */         throw new AppException("淇濆瓨SUFFINFOLIST鎶ラ敊!");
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
/*      */   public void Save_Bj8006(BJ8006DTO dto) throws AppException {
/* 1008 */     oracle_jdbc jdbc = new oracle_jdbc();
/* 1009 */     PreparedStatement pre = null;
/* 1010 */     String sql_BJ8006 = "insert into BJ_8006(aaz308,projid,operatoruid,operatorname,deptcode,deptname,areacode,gmtaccept,promisetime,memo,PROMISEVALUE,PROMISETYPE)  values (?,?,?,?,?,?,?,?,?,?,?,?) ";
/*      */ 
/*      */     
/*      */     try {
/* 1014 */       jdbc.getConnection();
/* 1015 */       pre = jdbc.getConn().prepareStatement(sql_BJ8006);
/* 1016 */       pre.setLong(1, dto.getAaz308().longValue());
/* 1017 */       pre.setString(2, dto.getProjid());
/* 1018 */       pre.setString(3, dto.getOperatoruid());
/* 1019 */       pre.setString(4, dto.getOperatorname());
/* 1020 */       pre.setString(5, dto.getDeptcode());
/* 1021 */       pre.setString(6, dto.getDeptname());
/* 1022 */       pre.setString(7, dto.getAreacode());
/* 1023 */       pre.setTimestamp(8, new Timestamp(dto.getGmtaccept().getTime()));
/* 1024 */       pre.setTimestamp(9, new Timestamp(dto.getPromisetime().getTime()));
/* 1025 */       pre.setString(10, dto.getMemo());
/* 1026 */       pre.setString(11, dto.getPROMISEVALUE());
/* 1027 */       pre.setString(12, dto.getPROMISETYPE());
/* 1028 */       pre.executeUpdate();
/* 1029 */       pre.close();
/* 1030 */     } catch (SQLException e) {
/*      */       
/* 1032 */       e.printStackTrace();
/* 1033 */       throw new AppException("淇濆瓨BJ8006鎶ラ敊!");
/*      */     } finally {
/*      */       try {
/* 1036 */         if (jdbc.getConn() != null) jdbc.getConn().close(); 
/* 1037 */         if (pre != null) pre.close(); 
/* 1038 */       } catch (SQLException e) {
/*      */         
/* 1040 */         e.printStackTrace();
/* 1041 */         throw new AppException("淇濆瓨BJ8006鎶ラ敊!");
/*      */       } 
/*      */     } 
/*      */     
/* 1045 */     if (dto.getAttname() != null && !dto.getAttname().equals("")) {
/*      */       
/* 1047 */       String sql_attachMentVOs = "insert into attachMentVOs(aaz308,attname,attpath,memo,base64strlist)  values (?,?,?,?,?) ";
/*      */ 
/*      */       
/*      */       try {
/* 1051 */         jdbc.getConnection();
/* 1052 */         pre = jdbc.getConn().prepareStatement(sql_attachMentVOs);
/* 1053 */         pre.setLong(1, dto.getAaz308().longValue());
/* 1054 */         pre.setString(2, dto.getAttname());
/* 1055 */         pre.setString(3, dto.getAttpath());
/* 1056 */         pre.setString(4, dto.getMemo());
/* 1057 */         pre.setBlob(5, dto.getBase64strlist());
/* 1058 */         pre.executeUpdate();
/* 1059 */         pre.close();
/* 1060 */       } catch (SQLException e) {
/*      */         
/* 1062 */         e.printStackTrace();
/* 1063 */         throw new AppException("淇濆瓨attachMentVOs鎶ラ敊!");
/*      */       } finally {
/*      */         try {
/* 1066 */           if (jdbc.getConn() != null) jdbc.getConn().close(); 
/* 1067 */           if (pre != null) pre.close(); 
/* 1068 */         } catch (SQLException e) {
/*      */           
/* 1070 */           e.printStackTrace();
/* 1071 */           throw new AppException("淇濆瓨attachMentVOs鎶ラ敊!");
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
/*      */   public void Save_Bj8008(BJ8008DTO dto) throws AppException {
/* 1086 */     oracle_jdbc jdbc = new oracle_jdbc();
/* 1087 */     PreparedStatement pre = null;
/* 1088 */     String sql_BJ8008 = "insert into BJ_8008(aaz308,projid,operatoruid,operatorname,deptcode,deptname,areacode,gmtservice,result,resultcode,resultdesc,memo)  values (?,?,?,?,?,?,?,?,?,?,?,?) ";
/*      */ 
/*      */     
/*      */     try {
/* 1092 */       jdbc.getConnection();
/* 1093 */       pre = jdbc.getConn().prepareStatement(sql_BJ8008);
/* 1094 */       pre.setLong(1, dto.getAaz308().longValue());
/* 1095 */       pre.setString(2, dto.getProjid());
/* 1096 */       pre.setString(3, dto.getOperatoruid());
/* 1097 */       pre.setString(4, dto.getOperatorname());
/* 1098 */       pre.setString(5, dto.getDeptcode());
/* 1099 */       pre.setString(6, dto.getDeptname());
/* 1100 */       pre.setString(7, dto.getAreacode());
/* 1101 */       pre.setDate(8, new Date(dto.getGmtservice().getTime()));
/* 1102 */       pre.setString(9, dto.getResult());
/* 1103 */       pre.setString(10, dto.getResultcode());
/* 1104 */       pre.setString(11, dto.getResultdesc());
/* 1105 */       pre.setString(12, dto.getMemo());
/* 1106 */       pre.executeUpdate();
/* 1107 */       pre.close();
/* 1108 */     } catch (SQLException e) {
/*      */       
/* 1110 */       e.printStackTrace();
/* 1111 */       throw new AppException("淇濆瓨BJ8008鎶ラ敊!");
/*      */     } finally {
/*      */       try {
/* 1114 */         if (jdbc.getConn() != null) jdbc.getConn().close(); 
/* 1115 */         if (pre != null) pre.close(); 
/* 1116 */       } catch (SQLException e) {
/*      */         
/* 1118 */         e.printStackTrace();
/* 1119 */         throw new AppException("淇濆瓨BJ8008鎶ラ敊!");
/*      */       } 
/*      */     } 
/*      */     
/* 1123 */     if (dto.getAttname() != null && !dto.getAttname().equals("")) {
/*      */       
/* 1125 */       String sql_attachMentVOs = "insert into attachMentVOs(aaz308,attname,attpath,memo,base64strlist)  values (?,?,?,?,?) ";
/*      */ 
/*      */       
/*      */       try {
/* 1129 */         jdbc.getConnection();
/* 1130 */         pre = jdbc.getConn().prepareStatement(sql_attachMentVOs);
/* 1131 */         pre.setLong(1, dto.getAaz308().longValue());
/* 1132 */         pre.setString(2, dto.getAttname());
/* 1133 */         pre.setString(3, dto.getAttpath());
/* 1134 */         pre.setString(4, dto.getMemo());
/* 1135 */         pre.setBlob(5, dto.getBase64strlist());
/* 1136 */         pre.executeUpdate();
/* 1137 */         pre.close();
/* 1138 */       } catch (SQLException e) {
/*      */         
/* 1140 */         e.printStackTrace();
/* 1141 */         throw new AppException("淇濆瓨attachMentVOs鎶ラ敊!");
/*      */       } finally {
/*      */         try {
/* 1144 */           if (jdbc.getConn() != null) jdbc.getConn().close(); 
/* 1145 */           if (pre != null) pre.close(); 
/* 1146 */         } catch (SQLException e) {
/*      */           
/* 1148 */           e.printStackTrace();
/* 1149 */           throw new AppException("淇濆瓨attachMentVOs鎶ラ敊!");
/*      */         } 
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void Save_Bj8009(BJ8009DTO dto) throws AppException {
/* 1160 */     oracle_jdbc jdbc = new oracle_jdbc();
/* 1161 */     PreparedStatement pre = null;
/* 1162 */     String sql_BJ8009 = "insert into BJ_8009(aaz308,projid,areacode,take_receive_name,take_receive_phone,take_time,take_code,take_way,take_address,receive_time,receive_person,send_person,memo)  values (?,?,?,?,?,to_char(sysdate,'yyyymmdd'),?,?,?,?,?,?,?) ";
/*      */ 
/*      */     
/*      */     try {
/* 1166 */       jdbc.getConnection();
/* 1167 */       pre = jdbc.getConn().prepareStatement(sql_BJ8009);
/* 1168 */       pre.setLong(1, dto.getAaz308().longValue());
/* 1169 */       pre.setString(2, dto.getProjid());
/* 1170 */       pre.setString(3, dto.getAreacode());
/* 1171 */       pre.setString(4, dto.getTake_receive_name());
/* 1172 */       pre.setString(5, dto.getTake_receive_phone());
/*      */       
/* 1174 */       pre.setString(6, dto.getTake_code());
/* 1175 */       pre.setString(7, dto.getTake_way());
/* 1176 */       pre.setString(8, dto.getTake_address());
/* 1177 */       pre.setString(9, dto.getReceive_time());
/* 1178 */       pre.setString(10, dto.getReceive_person());
/* 1179 */       pre.setString(11, dto.getSend_person());
/* 1180 */       pre.setString(12, dto.getMemo());
/* 1181 */       pre.executeUpdate();
/* 1182 */       pre.close();
/* 1183 */     } catch (SQLException e) {
/*      */       
/* 1185 */       e.printStackTrace();
/* 1186 */       throw new AppException("淇濆瓨BJ8009鎶ラ敊!");
/*      */     } finally {
/*      */       try {
/* 1189 */         if (jdbc.getConn() != null) jdbc.getConn().close(); 
/* 1190 */         if (pre != null) pre.close(); 
/* 1191 */       } catch (SQLException e) {
/*      */         
/* 1193 */         e.printStackTrace();
/* 1194 */         throw new AppException("淇濆瓨BJ8009鎶ラ敊!");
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
/*      */   public void Save_UploadTable(UploadTableDTO dto) throws AppException {
/* 1207 */     String sql_uploadtable = "insert into UPLOAD_TABLE(id,aga001,aaz308,bz,jyh,aae014,aae015,clzt,aaz002) values (sq_tradeid.nextval,?,?,?,?,?,sysdate,0,?)";
/* 1208 */     oracle_jdbc jdbc = new oracle_jdbc();
/*      */     
/* 1210 */     PreparedStatement pre = null;
/*      */     
/*      */     try {
/* 1213 */       jdbc.getConnection();
/* 1214 */       pre = jdbc.getConn().prepareStatement(sql_uploadtable);
/* 1215 */       pre.setString(1, dto.getAga001());
/* 1216 */       pre.setLong(2, dto.getAaz308().longValue());
/* 1217 */       pre.setString(3, dto.getBz());
/* 1218 */       pre.setString(4, dto.getJyh());
/* 1219 */       pre.setString(5, dto.getAae014());
/* 1220 */       pre.setLong(6, dto.getAaz002().longValue());
/* 1221 */       pre.executeUpdate();
/* 1222 */       pre.close();
/* 1223 */     } catch (SQLException e) {
/*      */       
/* 1225 */       e.printStackTrace();
/* 1226 */       throw new AppException("淇濆瓨UPLOAD_TABLE鎶ラ敊!");
/*      */     } finally {
/*      */       try {
/* 1229 */         if (jdbc.getConn() != null) jdbc.getConn().close(); 
/* 1230 */         if (pre != null) pre.close(); 
/* 1231 */       } catch (SQLException e) {
/*      */         
/* 1233 */         e.printStackTrace();
/* 1234 */         throw new AppException("淇濆瓨UPLOAD_TABLE鎶ラ敊!");
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void Save_ylchpz(Long aaz308, Long aaz002) throws AppException {
/* 1243 */     YLCHPZDTO ylchpzdto = new YLCHPZDTO();
/* 1244 */     HBSession sess = HBUtil.getHBSession();
/*      */     
/* 1246 */     CallableStatement proc = null;
/* 1247 */     String msg = "";
/*      */     try {
/* 1249 */       proc = sess
/* 1250 */         .connection()
/* 1251 */         .prepareCall(
/* 1252 */           "{ call getylchpz(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)}");
/* 1253 */       proc.setString(1, aaz002.toString());
/* 1254 */       proc.registerOutParameter(2, 12);
/* 1255 */       proc.registerOutParameter(3, 12);
/* 1256 */       proc.registerOutParameter(4, 12);
/* 1257 */       proc.registerOutParameter(5, 12);
/* 1258 */       proc.registerOutParameter(6, 12);
/* 1259 */       proc.registerOutParameter(7, 12);
/* 1260 */       proc.registerOutParameter(8, 12);
/* 1261 */       proc.registerOutParameter(9, 12);
/* 1262 */       proc.registerOutParameter(10, 12);
/* 1263 */       proc.registerOutParameter(11, 12);
/* 1264 */       proc.registerOutParameter(12, 12);
/* 1265 */       proc.registerOutParameter(13, 8);
/* 1266 */       proc.registerOutParameter(14, 12);
/* 1267 */       proc.registerOutParameter(15, 12);
/* 1268 */       proc.registerOutParameter(16, 12);
/* 1269 */       proc.registerOutParameter(17, 12);
/* 1270 */       proc.registerOutParameter(18, 12);
/* 1271 */       proc.registerOutParameter(19, 12);
/* 1272 */       proc.registerOutParameter(20, 12);
/* 1273 */       proc.execute();
/* 1274 */       ylchpzdto.setAaz308(aaz308);
/* 1275 */       ylchpzdto.setXm(proc.getString(2));
/* 1276 */       ylchpzdto.setSfz(proc.getString(3));
/* 1277 */       ylchpzdto.setHjszd(proc.getString(4));
/* 1278 */       ylchpzdto.setHjlx(proc.getString(5));
/* 1279 */       ylchpzdto.setSjjfys(proc.getString(6));
/* 1280 */       ylchpzdto.setYlbzh(proc.getString(7));
/* 1281 */       ylchpzdto.setChqssj(proc.getString(11));
/* 1282 */       ylchpzdto.setChjssj(proc.getString(12));
/* 1283 */       ylchpzdto.setGzye(proc.getString(13));
/* 1284 */       ylchpzdto.setJgmc(proc.getString(16));
/* 1285 */       ylchpzdto.setDz(proc.getString(17));
/* 1286 */       ylchpzdto.setYzbm(proc.getString(18));
/* 1287 */       ylchpzdto.setZcd("鍢夊叴");
/* 1288 */       ylchpzdto.setJbylbxlx("鑱屽伐鍩烘湰鍖荤枟淇濋櫓");
/* 1289 */       ylchpzdto.setXzqhdm("330499");
/* 1290 */       ylchpzdto.setLxr(SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/* 1291 */       ylchpzdto.setLxdh("0573-89993065/82726683");
/* 1292 */       sess.flush();
/* 1293 */     } catch (Exception e) {
/* 1294 */       throw new AppException(msg, e);
/*      */     } finally {
/*      */       try {
/* 1297 */         if (proc != null)
/* 1298 */           proc.close(); 
/* 1299 */       } catch (SQLException ex) {
/* 1300 */         throw new AppException("", ex);
/*      */       } 
/*      */     } 
/*      */ 
/*      */     
/* 1305 */     SQLQuery query = sess.createSQLQuery("select ' 娴?鍢夊叴 2021 绗?'||lpad(JXYBZY.NEXTVAL,7,'0')||' 鍙?' pzh,to_char(sysdate,'yyyy')||' 骞?'||to_char(sysdate,'mm')||' 鏈?'||to_char(sysdate,'dd')||' 鏃?' jbsj from dual");
/* 1306 */     Iterator<Object[]> ite = query.list().iterator();
/* 1307 */     while (ite.hasNext()) {
/* 1308 */       Object[] obj = ite.next();
/* 1309 */       ylchpzdto.setPzh(obj[0].toString());
/* 1310 */       ylchpzdto.setCcrq(obj[1].toString());
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/* 1315 */     String sql_ylchpz = "insert into YLCHPZ(aaz308,pzh,ccrq,xm,sfz,ylbzh,hjszd,hjlx,jbylbxlx,zcd,chqssj,chjssj,sjjfys,gzye,jgmc,dz,xzqhdm,yzbm,lxr,lxdh,gzyedx) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
/* 1316 */     oracle_jdbc jdbc = new oracle_jdbc();
/*      */     
/* 1318 */     PreparedStatement pre = null;
/*      */     
/*      */     try {
/* 1321 */       jdbc.getConnection();
/* 1322 */       pre = jdbc.getConn().prepareStatement(sql_ylchpz);
/* 1323 */       pre.setLong(1, ylchpzdto.getAaz308().longValue());
/* 1324 */       pre.setString(2, ylchpzdto.getPzh());
/* 1325 */       pre.setString(3, ylchpzdto.getCcrq());
/* 1326 */       pre.setString(4, ylchpzdto.getXm());
/* 1327 */       pre.setString(5, ylchpzdto.getSfz());
/* 1328 */       pre.setString(6, ylchpzdto.getYlbzh());
/* 1329 */       pre.setString(7, ylchpzdto.getHjszd());
/* 1330 */       pre.setString(8, ylchpzdto.getHjlx());
/* 1331 */       pre.setString(9, ylchpzdto.getJbylbxlx());
/* 1332 */       pre.setString(10, ylchpzdto.getZcd());
/* 1333 */       pre.setString(11, ylchpzdto.getChqssj());
/* 1334 */       pre.setString(12, ylchpzdto.getChjssj());
/* 1335 */       pre.setString(13, ylchpzdto.getSjjfys());
/* 1336 */       pre.setString(14, ylchpzdto.getGzye());
/* 1337 */       pre.setString(15, ylchpzdto.getJgmc());
/* 1338 */       pre.setString(16, ylchpzdto.getDz());
/* 1339 */       pre.setString(17, ylchpzdto.getXzqhdm());
/* 1340 */       pre.setString(18, ylchpzdto.getYzbm());
/* 1341 */       pre.setString(19, ylchpzdto.getLxr());
/* 1342 */       pre.setString(20, ylchpzdto.getLxdh());
/* 1343 */       moneyToChineseDemo mbs = new moneyToChineseDemo();
/* 1344 */       BigDecimal monney = new BigDecimal(ylchpzdto.getGzye());
/* 1345 */       pre.setString(21, moneyToChineseDemo.moneyToChinese(monney));
/* 1346 */       pre.executeUpdate();
/* 1347 */       pre.close();
/* 1348 */     } catch (SQLException e) {
/*      */       
/* 1350 */       e.printStackTrace();
/* 1351 */       throw new AppException("淇濆瓨YLCHPZ鎶ラ敊!");
/*      */     } finally {
/*      */       try {
/* 1354 */         if (jdbc.getConn() != null) jdbc.getConn().close(); 
/* 1355 */         if (pre != null) pre.close(); 
/* 1356 */       } catch (SQLException e) {
/*      */         
/* 1358 */         e.printStackTrace();
/* 1359 */         throw new AppException("淇濆瓨YLCHPZ鎶ラ敊!");
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void Save_ylchpzqkb(Long aaz308, Long aaz002, String aac001) throws AppException {
/* 1370 */     YLCHPZQKBDTO ylchqkbdto = new YLCHPZQKBDTO();
/* 1371 */     HBSession sess = HBUtil.getHBSession();
/*      */     
/* 1373 */     CallableStatement proc = null;
/* 1374 */     String msg = "";
/*      */     try {
/* 1376 */       proc = sess
/* 1377 */         .connection()
/* 1378 */         .prepareCall(
/* 1379 */           "{ call getylchpzqkb(?,?,?)}");
/* 1380 */       proc.setString(1, aaz002.toString());
/* 1381 */       proc.setString(2, aac001.toString());
/* 1382 */       proc.setString(3, aaz308.toString());
/* 1383 */       proc.execute();
/* 1384 */       sess.flush();
/* 1385 */     } catch (Exception e) {
/* 1386 */       throw new AppException(msg, e);
/*      */     } finally {
/*      */       try {
/* 1389 */         if (proc != null)
/* 1390 */           proc.close(); 
/* 1391 */       } catch (SQLException ex) {
/* 1392 */         throw new AppException("", ex);
/*      */       } 
/*      */     } 
/*      */ 
/*      */     
/* 1397 */     YLCHPZQKBDTO yldto = new YLCHPZQKBDTO();
/* 1398 */     PreparedStatement pre = null;
/*      */     
/* 1400 */     SQLQuery query = sess.createSQLQuery("select aaz308,xh,time,ylbzlx,ys,ylbzh,wzgzye,xzqdm,jbjgmc,yzgzye,begin,end from YLCHPZQKB where aaz308=:aaz308");
/* 1401 */     query.setLong("aaz308", aaz308.longValue());
/* 1402 */     Iterator<Object[]> ite = query.list().iterator();
/* 1403 */     while (ite.hasNext()) {
/* 1404 */       Object[] obj = ite.next();
/* 1405 */       yldto.setAaz308(Long.valueOf((obj[0] == null) ? 0L : Long.parseLong(obj[0].toString())));
/* 1406 */       yldto.setXh((obj[1] == null) ? "" : obj[1].toString());
/* 1407 */       yldto.setTime((obj[2] == null) ? "" : obj[2].toString());
/* 1408 */       yldto.setYlbzlx((obj[3] == null) ? "" : obj[3].toString());
/* 1409 */       yldto.setYs((obj[4] == null) ? "" : obj[4].toString());
/* 1410 */       yldto.setYlbzh((obj[5] == null) ? "" : obj[5].toString());
/* 1411 */       yldto.setWzgzye((obj[6] == null) ? "" : obj[6].toString());
/* 1412 */       yldto.setXzqdm((obj[7] == null) ? "" : obj[7].toString());
/* 1413 */       yldto.setJbjgmc((obj[8] == null) ? "" : obj[8].toString());
/* 1414 */       yldto.setYzgzye((obj[9] == null) ? "" : obj[9].toString());
/* 1415 */       moneyToChineseDemo mbs = new moneyToChineseDemo();
/* 1416 */       BigDecimal monney = new BigDecimal((obj[9] == null) ? "" : obj[9].toString());
/* 1417 */       yldto.setYzgzyedx(moneyToChineseDemo.moneyToChinese(monney));
/*      */ 
/*      */       
/* 1420 */       ZYD01DTO dto_d01 = new ZYD01DTO();
/* 1421 */       dto_d01.setAaz308(aaz308);
/* 1422 */       dto_d01.setAab301("鍢夊叴甯傜ぞ浼氫繚闅滀簨鍔′腑蹇?);
/* 1423 */       dto_d01.setAae140("310");
/* 1424 */       dto_d01.setBac213(yldto.getYs());
/* 1425 */       dto_d01.setAae030((obj[10] == null) ? "" : obj[10].toString());
/* 1426 */       dto_d01.setAae031((obj[11] == null) ? "" : obj[11].toString());
/* 1427 */       SaveZy_D01(dto_d01);
/*      */       
/* 1429 */       String sql_ylchpzqkb = "update YLCHPZQKB a set a.YZGZYEDX=? where a.aaz308=?";
/* 1430 */       oracle_jdbc jdbc = new oracle_jdbc();
/*      */       try {
/* 1432 */         jdbc.getConnection();
/* 1433 */         pre = jdbc.getConn().prepareStatement(sql_ylchpzqkb);
/* 1434 */         pre.setString(1, yldto.getYzgzyedx());
/* 1435 */         pre.setLong(2, yldto.getAaz308().longValue());
/* 1436 */         pre.executeUpdate();
/* 1437 */         pre.close();
/* 1438 */       } catch (SQLException e) {
/*      */         
/* 1440 */         e.printStackTrace();
/* 1441 */         throw new AppException("鏇存柊YLCHPZQKB鎶ラ敊!");
/*      */       } finally {
/*      */         try {
/* 1444 */           if (jdbc.getConn() != null) jdbc.getConn().close(); 
/* 1445 */           if (pre != null) pre.close(); 
/* 1446 */         } catch (SQLException e) {
/*      */           
/* 1448 */           e.printStackTrace();
/* 1449 */           throw new AppException("淇濆瓨YLCHPZQKB鎶ラ敊!");
/*      */         } 
/*      */       } 
/*      */     } 
/*      */   }
/*      */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\task\tasktable\TaskTableBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
