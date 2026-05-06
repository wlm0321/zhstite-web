/*      */ package WEB.com.insigma.siis.local.business.ygzwutil.bs;
/*      */ 
/*      */ import com.insigma.odin.framework.AppException;
/*      */ import com.insigma.odin.framework.persistence.HBSession;
/*      */ import com.insigma.odin.framework.persistence.HBUtil;
/*      */ import com.insigma.odin.framework.sys.oplog.OpLogManager;
/*      */ import com.insigma.siis.local.business.common.entity.Aa01;
/*      */ import com.insigma.siis.local.business.common.entity.Aa10;
/*      */ import com.insigma.siis.local.business.common.entity.Ab01;
/*      */ import com.insigma.siis.local.business.common.entity.Ac01;
/*      */ import com.insigma.siis.local.business.common.entity.Ae10;
/*      */ import com.insigma.siis.local.business.ygzwutil.bs.YgzwDTO;
/*      */ import com.insigma.siis.local.business.ygzwutil.entity.PreAccept;
/*      */ import com.insigma.siis.local.business.ygzwutil.entity.PreApasinfo;
/*      */ import com.insigma.siis.local.business.ygzwutil.entity.PreAttr;
/*      */ import com.insigma.siis.local.business.ygzwutil.entity.PreCommForm;
/*      */ import com.insigma.siis.local.business.ygzwutil.entity.PreNode;
/*      */ import com.insigma.siis.local.business.ygzwutil.entity.PrePhase;
/*      */ import com.insigma.siis.local.business.ygzwutil.entity.PreTake;
/*      */ import com.insigma.siis.local.business.ygzwutil.entity.PreTransact;
/*      */ import com.insigma.siis.local.business.ygzwutil.entity.Yg03;
/*      */ import com.insigma.siis.local.util.DateUtil;
/*      */ import com.lbs.leaf.cp.util.SysUtil;
/*      */ import java.sql.CallableStatement;
/*      */ import java.util.ArrayList;
/*      */ import java.util.List;
/*      */ import org.hibernate.Query;
/*      */ import org.hibernate.SQLQuery;
/*      */ import soa.report.domain.biz.pre.PreAcceptData;
/*      */ import soa.report.domain.biz.pre.PreApasinfoData;
/*      */ import soa.report.domain.biz.pre.PreAttrData;
/*      */ import soa.report.domain.biz.pre.PreChargeData;
/*      */ import soa.report.domain.biz.pre.PreCommFormData;
/*      */ import soa.report.domain.biz.pre.PreFormFileData;
/*      */ import soa.report.domain.biz.pre.PreNodeData;
/*      */ import soa.report.domain.biz.pre.PrePhaseData;
/*      */ import soa.report.domain.biz.pre.PreTakeData;
/*      */ import soa.report.domain.biz.pre.PreTransactData;
/*      */ import soa.report.domain.result.BizResult;
/*      */ import soa.report.sdk.api.SpApiCaller;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class YgzwUtil
/*      */ {
/*      */   public String ygzwtrade(YgzwDTO ygzw) throws Exception, AppException {
/*   59 */     HBSession session = HBUtil.getHBSession();
/*      */     
/*   61 */     String ayg004 = "";
/*   62 */     String ayg002 = "";
/*   63 */     String ayg003 = "";
/*   64 */     String ayg002x = "";
/*   65 */     String ayg003x = "";
/*   66 */     String ayg004x = "";
/*   67 */     String ayg003_max = "";
/*      */     
/*   69 */     String sync_status = "";
/*   70 */     String ret = "";
/*   71 */     String duixiang = "";
/*      */     
/*   73 */     if (ygzw.getAac001() != null && !ygzw.getAac001().equals("")) {
/*   74 */       duixiang = ygzw.getAac001();
/*   75 */     } else if (ygzw.getAaz001() != null && !ygzw.getAaz001().equals("")) {
/*   76 */       duixiang = ygzw.getAaz001();
/*      */     } else {
/*   78 */       throw new AppException("娌℃湁涓讳綋瀵硅薄锛?);
/*      */     } 
/*      */ 
/*      */     
/*   82 */     String strx = "select a.ayg002,a.ayg004,b.ayg003,functionidname  from yg02 a,yg01 b where a.ayg002=b.ayg002 and a.ayg004=b.ayg004 and  a.functionid='" + ygzw.getFunctionid() + "'";
/*   83 */     SQLQuery sQLQuery = session.createSQLQuery(strx);
/*   84 */     if (sQLQuery.list().size() > 0) {
/*      */       
/*   86 */       Object[] yg02obj = sQLQuery.list().get(0);
/*   87 */       ayg002 = yg02obj[0].toString();
/*   88 */       ayg004 = yg02obj[1].toString();
/*   89 */       ayg003 = yg02obj[2].toString();
/*   90 */       ygzw.setYwbdmc(yg02obj[3].toString());
/*   91 */       ygzw.setAyg002(ayg002);
/*   92 */       String sql = "select max(ayg003) from yg01 where ayg002='" + ayg002 + "'";
/*   93 */       SQLQuery sQLQuery1 = session.createSQLQuery(sql);
/*   94 */       ayg003_max = sQLQuery1.list().get(0).toString();
/*      */       
/*   96 */       if (!ygzw.getPhaseCode().equals(ayg004)) {
/*   97 */         throw new AppException("鍔炰欢娴佺▼鍑洪敊锛岃纭鍙傛暟琛紒");
/*      */       }
/*      */     } else {
/*      */       
/*  101 */       throw new AppException("鎵句笉鍒扮浉搴旂殑functionid锛? + ygzw.getFunctionid());
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/*  106 */     if (ayg002 != "") {
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  111 */       String strx1 = " select a.ayg002,ayg003,a.ayg004 from yg03 a, yg01 b   where a.ayg002 = b.ayg002    and a.aac001 = '" + 
/*  112 */         duixiang + "' and a.ayg002='" + ayg002 + "' " + 
/*  113 */         " and a.ayg004 =b.ayg004 and not exists (select 1 from yg03 where aac001=a.aac001  and to_number(unid)>to_number(a.unid) ) group by a.ayg002,ayg003,a.ayg004";
/*      */ 
/*      */ 
/*      */       
/*  117 */       SQLQuery sQLQuery1 = session.createSQLQuery(strx1);
/*  118 */       if (sQLQuery1.list().size() > 0) {
/*      */ 
/*      */         
/*  121 */         Object[] obj = sQLQuery1.list().get(0);
/*      */         
/*  123 */         ayg002x = obj[0].toString();
/*  124 */         ayg003x = obj[1].toString();
/*  125 */         ayg004x = obj[2].toString();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  145 */         if (ayg003_max.equals("5") || ayg003_max.equals("4")) {
/*  146 */           if (ayg004x.equals("01")) {
/*  147 */             if (!ayg004.equals("02")) {
/*  148 */               throw new AppException("涓嬩竴涓簨椤归『搴忎负 鍙楃悊 锛?);
/*      */             }
/*  150 */           } else if (ayg004x.equals("02")) {
/*  151 */             if (!ayg004.equals("03") && !ayg004.equals("04")) {
/*  152 */               throw new AppException("涓嬩竴涓簨椤归『搴忎负 鍔炵悊 鎴?鍔炵粨 锛?);
/*      */             }
/*  154 */           } else if (ayg004x.equals("03")) {
/*  155 */             if (!ayg004.equals("04")) {
/*  156 */               throw new AppException("涓嬩竴涓簨椤归『搴忎负 鍔炵粨 锛?);
/*      */             }
/*  158 */           } else if (ayg004x.equals("04")) {
/*  159 */             if (!ayg004.equals("01") && !ayg004.equals("05")) {
/*  160 */               throw new AppException("涓嬩竴涓簨椤归『搴忎负 鐢宠 鎴?鍔炵粨 鎴?閫佽揪 锛?);
/*      */             }
/*  162 */           } else if (ayg004x.equals("05")) {
/*  163 */             if (!ayg004.equals("01")) {
/*  164 */               throw new AppException("涓嬩竴涓簨椤归『搴忎负 鐢宠 锛?);
/*      */             }
/*      */           } else {
/*  167 */             throw new AppException("浜嬮」椤哄簭鍒ゆ柇鏈夎锛岃鑱旂郴绠＄悊鍛橈紒");
/*      */           } 
/*      */         } else {
/*  170 */           throw new AppException("浜嬮」鎺у埗鏈夎锛岃鑱旂郴绠＄悊鍛橈紒");
/*      */         }
/*      */       
/*  173 */       } else if (!ygzw.getPhaseCode().equals("01")) {
/*  174 */         throw new AppException("璇峰厛鍔炵悊鐢虫姤锛?);
/*      */       } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  188 */       sync_status = "I";
/*      */       
/*  190 */       ygzw.setSyncStatus(sync_status);
/*  191 */       ret = ygzwtradesend(ygzw);
/*      */     } 
/*  193 */     return ret;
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
/*      */   public String ygzwtradesend(YgzwDTO ygzw) throws Exception, AppException {
/*  209 */     HBSession session = HBUtil.getHBSession();
/*  210 */     String uid = "";
/*  211 */     String ayg005 = "";
/*  212 */     String ayg006 = "";
/*      */     
/*  214 */     String duixiang = "";
/*      */     
/*  216 */     if (ygzw.getAac001() != null && !ygzw.getAac001().equals("")) {
/*  217 */       duixiang = ygzw.getAac001();
/*  218 */     } else if (ygzw.getAaz001() != null && !ygzw.getAaz001().equals("")) {
/*  219 */       duixiang = ygzw.getAaz001();
/*      */     } else {
/*  221 */       throw new AppException("娌℃湁涓讳綋瀵硅薄锛?);
/*      */     } 
/*      */     
/*  224 */     String strx = "select projid from yg03 a where aac001='" + duixiang + "' " + 
/*  225 */       " and not exists (select 1 from yg03 where aac001=a.aac001 and unid>a.unid )";
/*  226 */     SQLQuery sQLQuery = session.createSQLQuery(strx);
/*  227 */     if (sQLQuery.list().size() > 0)
/*      */     {
/*      */       
/*  230 */       ygzw.setProjid(sQLQuery.list().get(0).toString());
/*      */     }
/*      */     
/*  233 */     if (ygzw.getPhaseCode().equals("01")) {
/*      */ 
/*      */       
/*  236 */       ygzw.setProjid(getProjid(ygzw.getFromdata()));
/*  237 */       shenbao(ygzw);
/*  238 */       ayg005 = "鐢虫姤";
/*      */     } 
/*      */     
/*  241 */     if (ygzw.getPhaseCode().equals("02")) {
/*      */       
/*  243 */       shouli(ygzw);
/*  244 */       ayg005 = "鍙楃悊";
/*      */     } 
/*      */     
/*  247 */     if (ygzw.getPhaseCode().equals("03")) {
/*      */       
/*  249 */       banli(ygzw);
/*  250 */       ayg005 = "鍔炵悊";
/*      */     } 
/*      */     
/*  253 */     if (ygzw.getPhaseCode().equals("04")) {
/*      */       
/*  255 */       banjie(ygzw);
/*  256 */       ayg005 = "鍔炵粨";
/*      */     } 
/*      */     
/*  259 */     if (ygzw.getPhaseCode().equals("05")) {
/*      */       
/*  261 */       songda(ygzw);
/*  262 */       ayg005 = "閫佽揪";
/*      */     } 
/*  264 */     uid = getUnid(ygzw.getProjid());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  275 */     if (ygzw.getPrephase() != null) {
/*  276 */       PrePhase prephase = ygzw.getPrephase();
/*  277 */       session.save(prephase);
/*  278 */       session.flush();
/*      */     } 
/*  280 */     if (ygzw.getPreApasinfo() != null) {
/*  281 */       PreApasinfo preApasinfo = ygzw.getPreApasinfo();
/*  282 */       session.save(preApasinfo);
/*  283 */       session.flush();
/*      */     } 
/*  285 */     if (ygzw.getPreaccept() != null) {
/*  286 */       PreAccept preaccept = ygzw.getPreaccept();
/*  287 */       session.save(preaccept);
/*  288 */       session.flush();
/*      */     } 
/*  290 */     if (ygzw.getPreattr() != null) {
/*  291 */       PreAttr preattr = ygzw.getPreattr();
/*  292 */       session.save(preattr);
/*  293 */       session.flush();
/*      */     } 
/*  295 */     if (ygzw.getPrecommform() != null) {
/*  296 */       PreCommForm precommform = ygzw.getPrecommform();
/*  297 */       session.save(precommform);
/*  298 */       session.flush();
/*      */     } 
/*  300 */     if (ygzw.getPrenode() != null) {
/*  301 */       PreNode prenode = ygzw.getPrenode();
/*  302 */       session.save(prenode);
/*  303 */       session.flush();
/*      */     } 
/*  305 */     if (ygzw.getPretransact() != null) {
/*  306 */       PreTransact pretransact = ygzw.getPretransact();
/*  307 */       session.save(pretransact);
/*  308 */       session.flush();
/*      */     } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  318 */     if (ygzw.getPretake() != null) {
/*  319 */       PreTake pretake = ygzw.getPretake();
/*  320 */       session.save(pretake);
/*  321 */       session.flush();
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/*  326 */     Yg03 yg03 = new Yg03();
/*  327 */     yg03.setUnid(uid);
/*  328 */     yg03.setProjid(ygzw.getProjid());
/*  329 */     yg03.setAac001(duixiang);
/*  330 */     yg03.setFunctionid(ygzw.getFunctionid());
/*  331 */     yg03.setAyg002(ygzw.getAyg002());
/*  332 */     yg03.setAyg004(ygzw.getPhaseCode());
/*  333 */     yg03.setAyg005(ayg005);
/*  334 */     yg03.setAyg006(ygzw.getAyg006());
/*  335 */     yg03.setPrseno(Long.valueOf(Long.parseLong(HBUtil.getSequence("SB_PRSENO"))));
/*  336 */     yg03.setAyg008(ygzw.getAyg008());
/*  337 */     yg03.setAyg009(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd HH:mm:ss"));
/*  338 */     yg03.setOpseno(Long.valueOf(OpLogManager.getOpseno()));
/*  339 */     session.save(yg03);
/*  340 */     session.flush();
/*      */     
/*  342 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public String getProjid(String dataFrom) throws AppException {
/*  348 */     String projid = "33040116" + DateUtil.dateToString(HBUtil.getSysdate(), "yyMMdd") + dataFrom + String.format("%06d", new Object[] { Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_PROJID"))) });
/*  349 */     return projid;
/*      */   }
/*      */   
/*      */   public String getUnid(String projid) throws AppException {
/*  353 */     String uid = HBUtil.getSequence("SQ_UNID");
/*  354 */     String unid = String.format("%05d", new Object[] { Long.valueOf(Long.parseLong(uid)) });
/*  355 */     unid = String.valueOf(projid) + unid;
/*  356 */     return unid;
/*      */   }
/*      */   
/*      */   public Aa10 getServiceCode(String aaa121) throws AppException {
/*  360 */     HBSession sess = HBUtil.getHBSession();
/*  361 */     Query query = sess.createQuery("from Aa10 where aaa100 = 'QLSXBM' and aaa102 = '" + aaa121 + "'");
/*  362 */     if (query.list().size() == 1) {
/*  363 */       Aa10 aa10 = query.list().get(0);
/*  364 */       return aa10;
/*      */     } 
/*  366 */     throw new AppException("鏁版嵁瀛楀吀杩斿洖闆舵潯鎴栧鏉★紝璇锋牳瀹烇紒");
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Aa10 getYwssbm(String aaa121) throws AppException {
/*  373 */     HBSession sess = HBUtil.getHBSession();
/*  374 */     Query query = sess.createQuery("from Aa10 where aaa100 = 'YWSSBM' and aaa105 = '" + aaa121 + "'");
/*  375 */     if (query.list().size() == 1) {
/*  376 */       Aa10 aa10 = query.list().get(0);
/*  377 */       return aa10;
/*      */     } 
/*  379 */     throw new AppException("鏁版嵁瀛楀吀杩斿洖闆舵潯鎴栧鏉★紝璇锋牳瀹烇紒");
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Aa10 getSsOrgcode(String aaa121) throws AppException {
/*  386 */     HBSession sess = HBUtil.getHBSession();
/*  387 */     Query query = sess.createQuery("from Aa10 where aaa100 = 'SSORGCODE' and aaa105 = '" + aaa121 + "'");
/*  388 */     if (query.list().size() == 1) {
/*  389 */       Aa10 aa10 = query.list().get(0);
/*  390 */       return aa10;
/*      */     } 
/*  392 */     throw new AppException("鏁版嵁瀛楀吀杩斿洖闆舵潯鎴栧鏉★紝璇锋牳瀹烇紒");
/*      */   }
/*      */ 
/*      */   
/*      */   public String getServiceversion(String aaa121) throws AppException {
/*  397 */     HBSession sess = HBUtil.getHBSession();
/*  398 */     Query query = sess.createQuery("from Aa10 where aaa100 = 'SERVICEVERSION' and aaa102 = '" + aaa121 + "'");
/*  399 */     if (query.list().size() == 1) {
/*  400 */       Aa10 aa10 = query.list().get(0);
/*  401 */       return aa10.getAaa105().toString();
/*      */     } 
/*  403 */     return "1";
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public List<Aa10> getAttr(String serviceCode) throws AppException {
/*  409 */     HBSession sess = HBUtil.getHBSession();
/*  410 */     List<Aa10> aa10Lst = sess.createQuery("from Aa10 where aaa100 = 'QLCLBM' and aaa105 = '" + serviceCode + "'").list();
/*  411 */     return aa10Lst;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public PrePhaseData getPrePhaseData(YgzwDTO ygzw) throws AppException {
/*  422 */     String projid = ygzw.getProjid();
/*  423 */     String systemid = ygzw.getSystemid();
/*  424 */     String phaseCode = ygzw.getPhaseCode();
/*  425 */     String unid = getUnid(projid);
/*  426 */     String phaseName = ygzw.getBlhj();
/*  427 */     String systemName = "";
/*  428 */     String syncStatus = "U";
/*  429 */     String dataversion = "";
/*  430 */     if (ygzw.getDataversion() == null || ygzw.getDataversion().equals("")) {
/*  431 */       dataversion = "1";
/*      */     } else {
/*  433 */       dataversion = ygzw.getDataversion();
/*      */     } 
/*  435 */     if (systemid.equals("005")) {
/*  436 */       systemName = "鍖讳繚绯荤粺";
/*      */     } else {
/*  438 */       systemName = "绀句繚绯荤粺";
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/*  443 */     syncStatus = "I";
/*      */     
/*  445 */     PrePhase prephase = new PrePhase();
/*  446 */     prephase.setUnid(unid);
/*  447 */     prephase.setProjid(projid);
/*  448 */     prephase.setPhaseName(phaseName);
/*  449 */     prephase.setPhaseCode(phaseCode);
/*  450 */     prephase.setHandlestart(phaseName);
/*  451 */     prephase.setNodeName(phaseName);
/*  452 */     prephase.setBelongsystem("33040116003");
/*  453 */     prephase.setCreateTime(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd HH:mm:ss"));
/*  454 */     prephase.setSyncStatus(syncStatus);
/*  455 */     prephase.setDataversion(Long.valueOf(Long.parseLong(dataversion)));
/*      */ 
/*      */     
/*  458 */     prephase.setAreacode("330401");
/*      */     
/*  460 */     ygzw.setPrephase(prephase);
/*      */     
/*  462 */     PrePhaseData prePhaseData = PrePhaseData.create()
/*  463 */       .addUnid(unid)
/*  464 */       .addProjid(projid)
/*  465 */       .addPhaseName(phaseName)
/*  466 */       .addPhaseCode(phaseCode)
/*  467 */       .addHandlestart(phaseName)
/*  468 */       .addNodeName(phaseName)
/*  469 */       .addBelongsystem("33040116003")
/*  470 */       .addCreateTime(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd HH:mm:ss"))
/*  471 */       .addSyncStatus(syncStatus)
/*  472 */       .addDataversion(Integer.parseInt(dataversion))
/*  473 */       .addAreacode("330401");
/*  474 */     return prePhaseData;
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
/*      */   public PreApasinfoData getPreApasinfoData(YgzwDTO ygzw) throws AppException {
/*  488 */     String projid = ygzw.getProjid();
/*  489 */     String systemid = ygzw.getSystemid();
/*  490 */     String phaseCode = ygzw.getPhaseCode();
/*  491 */     HBSession sess = HBUtil.getHBSession();
/*  492 */     String duixiang = "";
/*  493 */     Ac01 ac01 = null;
/*  494 */     Ab01 ab01 = null;
/*  495 */     Ae10 ae10 = null;
/*  496 */     String flag = "";
/*  497 */     if (ygzw.getAac001() != null && !ygzw.getAac001().equals("")) {
/*  498 */       ac01 = (Ac01)sess.createQuery("from Ac01 where aac001 = '" + ygzw.getAac001() + "'").uniqueResult();
/*  499 */     } else if (ygzw.getAaz001() != null && !ygzw.getAaz001().equals("")) {
/*  500 */       flag = "1";
/*  501 */       ab01 = (Ab01)sess.createQuery("from Ab01 where aaz001 = '" + ygzw.getAaz001() + "'").uniqueResult();
/*  502 */       ae10 = (Ae10)sess.createQuery("from Ae10 where aaz001 = '" + ygzw.getAaz001() + "'").uniqueResult();
/*      */     } else {
/*  504 */       throw new AppException("娌℃湁涓讳綋瀵硅薄锛?);
/*      */     } 
/*      */     
/*  507 */     String syncStatus = "U";
/*      */ 
/*      */ 
/*      */     
/*  511 */     syncStatus = "I";
/*      */     
/*  513 */     PreApasinfo preApasinfo = new PreApasinfo();
/*  514 */     preApasinfo.setProjid(projid);
/*  515 */     preApasinfo.setProjpwd("123456");
/*  516 */     preApasinfo.setServicecode(ygzw.getQlsxbm());
/*  517 */     preApasinfo.setServiceversion(Long.valueOf(Long.parseLong(getServiceversion(ygzw.getAaa121()))));
/*  518 */     preApasinfo.setServicename(ygzw.getQlsxmc());
/*  519 */     if (flag.equals("")) {
/*  520 */       preApasinfo.setProjectname("鍏充簬" + ac01.getAac003() + "鐨? + ygzw.getQlsxmc());
/*  521 */       preApasinfo.setApplyname(ac01.getAac003());
/*  522 */       preApasinfo.setApplyCardnumber(ac01.getAae135());
/*  523 */       preApasinfo.setContactman(ac01.getAac003());
/*  524 */       preApasinfo.setApplyCardtype("韬唤璇?);
/*  525 */       preApasinfo.setContactmanCardtype("韬唤璇?);
/*  526 */       preApasinfo.setContactmanCardnumber(ac01.getAae135());
/*  527 */       preApasinfo.setReceiveUseid(ac01.getEac001());
/*      */     } else {
/*  529 */       preApasinfo.setProjectname("鍏充簬" + ae10.getAab004() + "鐨? + ygzw.getQlsxmc());
/*  530 */       preApasinfo.setApplyname(ae10.getAab004());
/*  531 */       preApasinfo.setApplyCardnumber(ab01.getAab030());
/*  532 */       preApasinfo.setApplyCardtype("绋庡姟鐧昏璇?);
/*  533 */       preApasinfo.setContactmanCardtype("绋庡姟鐧昏璇?);
/*  534 */       preApasinfo.setContactman(ae10.getAab004());
/*  535 */       preApasinfo.setContactmanCardnumber(ab01.getAab030());
/*  536 */       preApasinfo.setReceiveUseid(ab01.getAab001());
/*      */     } 
/*      */     
/*  539 */     preApasinfo.setInfotype((ygzw.getInfotype() == null) ? "鍗冲姙浠? : ygzw.getInfotype());
/*  540 */     preApasinfo.setBusType("0");
/*  541 */     preApasinfo.setTelphone("12345678901");
/*  542 */     preApasinfo.setDeptid("001008006007011");
/*  543 */     preApasinfo.setDeptname("鍢夊叴甯傜ぞ浼氫繚闅滀簨鍔′腑蹇?);
/*  544 */     preApasinfo.setSsOrgcode(ygzw.getSsorgcode());
/*  545 */     preApasinfo.setReceiveName((SysUtil.getCacheCurrentUser() == null) ? "admin" : SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/*  546 */     preApasinfo.setApplyfrom("1");
/*  547 */     preApasinfo.setApproveType("01");
/*  548 */     preApasinfo.setApplyPropertiy("99");
/*  549 */     preApasinfo.setReceivetime(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd HH:mm:ss"));
/*  550 */     preApasinfo.setAreacode("330104");
/*  551 */     preApasinfo.setDatastate("1");
/*  552 */     preApasinfo.setBelongsystem("33040116003");
/*  553 */     preApasinfo.setCreateTime(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd HH:mm:ss"));
/*  554 */     preApasinfo.setSyncStatus(syncStatus);
/*  555 */     preApasinfo.setDataversion(Long.valueOf(Long.parseLong("1")));
/*  556 */     preApasinfo.setIsMulti("0");
/*  557 */     preApasinfo.setExtend(ygzw.getExtend());
/*  558 */     ygzw.setPreApasinfo(preApasinfo);
/*  559 */     PreApasinfoData preApasinfoData = null;
/*  560 */     if (flag.equals("")) {
/*  561 */       preApasinfoData = PreApasinfoData.create()
/*  562 */         .addProjid(projid)
/*  563 */         .addProjpwd("123456")
/*  564 */         .addServicecode(ygzw.getQlsxbm())
/*  565 */         .addServiceversion(Integer.valueOf(preApasinfo.getServiceversion().toString()).intValue())
/*  566 */         .addServicename(ygzw.getQlsxmc())
/*  567 */         .addProjectname("鍏充簬" + ac01.getAac003() + "鐨? + ygzw.getQlsxmc())
/*  568 */         .addInfotype((ygzw.getInfotype() == null) ? "鍗冲姙浠? : ygzw.getInfotype())
/*  569 */         .addBusType("0")
/*      */         
/*  571 */         .addApplyname(ac01.getAac003())
/*  572 */         .addApplyCardtype("韬唤璇?)
/*  573 */         .addApplyCardnumber(ac01.getAae135())
/*  574 */         .addContactman(ac01.getAac003())
/*  575 */         .addContactmanCardtype("韬唤璇?)
/*  576 */         .addContactmanCardnumber(ac01.getAae135())
/*  577 */         .addTelphone("12345678901")
/*  578 */         .addDeptid("001008006007011")
/*  579 */         .addDeptname("鍢夊叴甯傜ぞ浼氫繚闅滀簨鍔′腑蹇?)
/*  580 */         .addSsOrgcode(ygzw.getSsorgcode())
/*  581 */         .addReceiveUseid(ac01.getEac001())
/*  582 */         .addReceiveName((SysUtil.getCacheCurrentUser() == null) ? "admin" : SysUtil.getCacheCurrentUser().getUser().getOperatorname())
/*  583 */         .addApplyfrom("1")
/*  584 */         .addApproveType("01")
/*  585 */         .addApplyPropertiy("99")
/*  586 */         .addReceivetime(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd HH:mm:ss"))
/*  587 */         .addAreacode("330401")
/*  588 */         .addDatastate("1")
/*  589 */         .addBelongsystem("33040116003")
/*  590 */         .addCreateTime(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd HH:mm:ss"))
/*  591 */         .addSyncStatus(syncStatus)
/*  592 */         .addExtend(ygzw.getExtend())
/*  593 */         .addDataversion(1);
/*      */     } else {
/*  595 */       preApasinfoData = PreApasinfoData.create()
/*  596 */         .addProjid(projid)
/*  597 */         .addProjpwd("123456")
/*  598 */         .addServicecode(ygzw.getQlsxbm())
/*  599 */         .addServiceversion(Integer.valueOf(preApasinfo.getServiceversion().toString()).intValue())
/*  600 */         .addServicename(ygzw.getQlsxmc())
/*  601 */         .addProjectname("鍏充簬" + ae10.getAab004() + "鐨? + ygzw.getQlsxmc())
/*  602 */         .addInfotype((ygzw.getInfotype() == null) ? "鍗冲姙浠? : ygzw.getInfotype())
/*  603 */         .addBusType("0")
/*      */         
/*  605 */         .addApplyname(ae10.getAab004())
/*  606 */         .addApplyCardtype("绋庡姟鐧昏璇?)
/*  607 */         .addApplyCardnumber(ab01.getAab030())
/*  608 */         .addContactman(ae10.getAab004())
/*  609 */         .addContactmanCardtype("绋庡姟鐧昏璇?)
/*  610 */         .addContactmanCardnumber(ab01.getAab030())
/*  611 */         .addTelphone("12345678901")
/*  612 */         .addDeptid("001008006007011")
/*  613 */         .addDeptname("鍢夊叴甯傜ぞ浼氫繚闅滀簨鍔′腑蹇?)
/*  614 */         .addSsOrgcode(ygzw.getSsorgcode())
/*  615 */         .addReceiveUseid(ab01.getAab001())
/*  616 */         .addReceiveName((SysUtil.getCacheCurrentUser() == null) ? "admin" : SysUtil.getCacheCurrentUser().getUser().getOperatorname())
/*  617 */         .addApplyfrom("1")
/*  618 */         .addApproveType("01")
/*  619 */         .addApplyPropertiy("99")
/*  620 */         .addReceivetime(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd HH:mm:ss"))
/*  621 */         .addAreacode("330401")
/*  622 */         .addDatastate("1")
/*  623 */         .addBelongsystem("33040116003")
/*  624 */         .addCreateTime(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd HH:mm:ss"))
/*  625 */         .addSyncStatus(syncStatus)
/*  626 */         .addExtend(ygzw.getExtend())
/*  627 */         .addDataversion(1);
/*      */     } 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  633 */     return preApasinfoData;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public PreAttrData getPreAttrData(YgzwDTO ygzw) throws AppException {
/*  643 */     String projid = ygzw.getProjid();
/*  644 */     String systemid = ygzw.getSystemid();
/*  645 */     String phaseCode = ygzw.getPhaseCode();
/*  646 */     String unid = getUnid(projid);
/*  647 */     String syncStatus = "U";
/*      */ 
/*      */ 
/*      */     
/*  651 */     syncStatus = "I";
/*  652 */     PreAttr preattr = new PreAttr();
/*  653 */     preattr.setUnid(unid);
/*  654 */     preattr.setProjid(projid);
/*  655 */     preattr.setAttrname(ygzw.getClsqmc());
/*  656 */     preattr.setAttrid(ygzw.getClid());
/*  657 */     preattr.setTaketype("绾歌川鏀跺彇");
/*  658 */     preattr.setIstake("1");
/*  659 */     preattr.setTaketime(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd HH:mm:ss"));
/*  660 */     preattr.setBelongsystem("33040116003");
/*  661 */     preattr.setCreateTime(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd HH:mm:ss"));
/*  662 */     preattr.setSyncStatus(syncStatus);
/*  663 */     preattr.setDataversion(Long.valueOf(Long.parseLong("1")));
/*  664 */     ygzw.setPreattr(preattr);
/*      */     
/*  666 */     PreAttrData preAttrData = PreAttrData.create().addUnid(unid)
/*  667 */       .addProjid(projid)
/*  668 */       .addAttrname(ygzw.getClsqmc())
/*      */       
/*  670 */       .addAttrid(ygzw.getClid())
/*      */       
/*  672 */       .addTaketype("绾歌川鏀跺彇")
/*  673 */       .addIstake("1")
/*      */       
/*  675 */       .addTaketime(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd HH:mm:ss"))
/*  676 */       .addBelongsystem("33040116003")
/*  677 */       .addCreateTime(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd HH:mm:ss"))
/*  678 */       .addSyncStatus(syncStatus)
/*      */       
/*  680 */       .addDataversion(1);
/*      */     
/*  682 */     return preAttrData;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public PreCommFormData getPreCommFormData(YgzwDTO ygzw) throws AppException {
/*  692 */     String projid = ygzw.getProjid();
/*  693 */     String systemid = ygzw.getSystemid();
/*  694 */     String phaseCode = ygzw.getPhaseCode();
/*  695 */     String unid = getUnid(projid);
/*  696 */     String syncStatus = "U";
/*      */ 
/*      */ 
/*      */     
/*  700 */     syncStatus = "I";
/*  701 */     PreCommForm precommform = new PreCommForm();
/*  702 */     precommform.setUnid(unid);
/*  703 */     precommform.setProjid(projid);
/*  704 */     precommform.setFormName(ygzw.getYwbdmc());
/*  705 */     precommform.setFormSort(Long.valueOf(Long.parseLong("1")));
/*  706 */     precommform.setUseUnid(projid);
/*  707 */     precommform.setUseType(phaseCode);
/*  708 */     precommform.setItemValues("11");
/*  709 */     precommform.setBelongsystem("33040116003");
/*  710 */     precommform.setCreateTime(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd HH:mm:ss"));
/*  711 */     precommform.setSyncStatus(syncStatus);
/*  712 */     precommform.setDataversion(Long.valueOf(Long.parseLong("1")));
/*  713 */     precommform.setAreacode("330401");
/*  714 */     ygzw.setPrecommform(precommform);
/*      */     
/*  716 */     PreCommFormData preCommFormData = PreCommFormData.create().addUnid(unid)
/*  717 */       .addProjid(projid)
/*      */       
/*  719 */       .addFormName(ygzw.getYwbdmc())
/*  720 */       .addFormSort(1)
/*  721 */       .addUseUnid(projid)
/*  722 */       .addUseType(phaseCode)
/*  723 */       .addItemValues("11")
/*  724 */       .addBelongsystem("33040116003")
/*  725 */       .addCreateTime(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd HH:mm:ss"))
/*  726 */       .addSyncStatus(syncStatus)
/*  727 */       .addAreacode("330401")
/*  728 */       .addDataversion(1);
/*      */     
/*  730 */     return preCommFormData;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public PreAcceptData getPreAcceptData(YgzwDTO ygzw) throws AppException {
/*  740 */     String projid = ygzw.getProjid();
/*  741 */     String systemid = ygzw.getSystemid();
/*  742 */     String phaseCode = ygzw.getPhaseCode();
/*  743 */     String syncStatus = "U";
/*      */ 
/*      */ 
/*      */     
/*  747 */     syncStatus = "I";
/*  748 */     PreAccept preaccept = new PreAccept();
/*  749 */     preaccept.setProjid(projid);
/*  750 */     preaccept.setAcceptMan((SysUtil.getCacheCurrentUser() == null) ? "admin" : SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/*  751 */     preaccept.setHanderDeptname("鍢夊叴甯傜ぞ浼氫繚闅滀簨鍔′腑蹇?);
/*  752 */     preaccept.setHanderDeptid("001008004008011");
/*  753 */     preaccept.setAreacode("330401");
/*  754 */     preaccept.setAcceptTime(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd HH:mm:ss"));
/*  755 */     preaccept.setPromisevalue("10");
/*  756 */     preaccept.setPromisetype("宸ヤ綔鏃?);
/*  757 */     preaccept.setPromiseEtime(DateUtil.dateToString(DateUtil.addDays(HBUtil.getSysdate(), 10), "yyyy-MM-dd HH:mm:ss"));
/*  758 */     preaccept.setBelongsystem("33040116003");
/*  759 */     preaccept.setCreateTime(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd HH:mm:ss"));
/*  760 */     preaccept.setSyncStatus(syncStatus);
/*  761 */     preaccept.setDataversion(Long.valueOf(Long.parseLong("1")));
/*  762 */     preaccept.setBusType("0");
/*  763 */     ygzw.setPreaccept(preaccept);
/*      */     
/*  765 */     PreAcceptData preAcceptData = PreAcceptData.create()
/*  766 */       .addProjid(projid)
/*  767 */       .addAcceptMan((SysUtil.getCacheCurrentUser() == null) ? "admin" : SysUtil.getCacheCurrentUser().getUser().getOperatorname())
/*  768 */       .addHanderDeptname("鍢夊叴甯傜ぞ浼氫繚闅滀簨鍔′腑蹇?)
/*  769 */       .addHanderDeptid("001008004008011")
/*  770 */       .addAreacode("330104")
/*  771 */       .addAcceptTime(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd HH:mm:ss"))
/*  772 */       .addPromisevalue("10")
/*  773 */       .addPromisetype("宸ヤ綔鏃?)
/*  774 */       .addPromiseEtime(DateUtil.dateToString(DateUtil.addDays(HBUtil.getSysdate(), 10), "yyyy-MM-dd HH:mm:ss"))
/*  775 */       .addBelongsystem("33040116003")
/*  776 */       .addCreateTime(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd HH:mm:ss"))
/*  777 */       .addSyncStatus(syncStatus)
/*  778 */       .addDataversion(1);
/*      */     
/*  780 */     return preAcceptData;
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
/*      */   public PreFormFileData getPreFormFileData(YgzwDTO ygzw) throws AppException {
/*  797 */     PreFormFileData preFormFileData = PreFormFileData.create();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  812 */     return preFormFileData;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public PreNodeData getPreNodeData(YgzwDTO ygzw) throws AppException {
/*  823 */     String projid = ygzw.getProjid();
/*  824 */     String systemid = ygzw.getSystemid();
/*  825 */     String phaseCode = ygzw.getPhaseCode();
/*  826 */     String unid = getUnid(projid);
/*      */     
/*  828 */     ygzw.setSyncStatus("I");
/*      */ 
/*      */ 
/*      */     
/*  832 */     String nodeName = ygzw.getBlhj();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  839 */     PreNode prenode = new PreNode();
/*  840 */     prenode.setUnid(unid);
/*  841 */     prenode.setProjid(projid);
/*  842 */     prenode.setAction("鎻愪氦");
/*  843 */     prenode.setNodeName(nodeName);
/*  844 */     prenode.setName((SysUtil.getCacheCurrentUser() == null) ? "admin" : SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/*  845 */     prenode.setOpinion("鍚屾剰");
/*  846 */     prenode.setStartTime(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd HH:mm:ss"));
/*  847 */     prenode.setEndTime(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd HH:mm:ss"));
/*  848 */     prenode.setBelongsystem("33040116003");
/*  849 */     prenode.setCreateTime(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd HH:mm:ss"));
/*  850 */     prenode.setSyncStatus(ygzw.getSyncStatus());
/*  851 */     prenode.setDataversion(Long.valueOf(Long.parseLong("1")));
/*  852 */     prenode.setHanderDeptname("鍢夊叴甯傜ぞ浼氫繚闅滀簨鍔′腑蹇?);
/*  853 */     prenode.setHanderDeptid("001008004008011");
/*  854 */     prenode.setAreacode("330401");
/*  855 */     ygzw.setPrenode(prenode);
/*      */     
/*  857 */     PreNodeData preNodeData = PreNodeData.create()
/*  858 */       .addUnid(unid)
/*  859 */       .addProjid(projid)
/*  860 */       .addAction("鎻愪氦")
/*  861 */       .addNodeName(nodeName)
/*  862 */       .addName((SysUtil.getCacheCurrentUser() == null) ? "admin" : SysUtil.getCacheCurrentUser().getUser().getOperatorname())
/*  863 */       .addHanderDeptname("鍢夊叴甯傜ぞ浼氫繚闅滀簨鍔′腑蹇?)
/*  864 */       .addHanderDeptid("001008004008011")
/*  865 */       .addAreacode("330401")
/*  866 */       .addOpinion("鍚屾剰")
/*  867 */       .addStartTime(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd HH:mm:ss"))
/*  868 */       .addEndTime(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd HH:mm:ss"))
/*      */       
/*  870 */       .addBelongsystem("33040116003")
/*  871 */       .addCreateTime(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd HH:mm:ss"))
/*  872 */       .addSyncStatus(ygzw.getSyncStatus())
/*  873 */       .addDataversion(1);
/*      */     
/*  875 */     return preNodeData;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public PreChargeData getPreChargeData() {
/*  884 */     return PreChargeData.create();
/*      */   }
/*      */   
/*      */   public PreTransactData getPreTransactData(YgzwDTO ygzw) throws AppException {
/*  888 */     String projid = ygzw.getProjid();
/*  889 */     String systemid = ygzw.getSystemid();
/*  890 */     String phaseCode = ygzw.getPhaseCode();
/*  891 */     String syncStatus = "U";
/*  892 */     String transactresult = "";
/*  893 */     String dataversion = "";
/*  894 */     if (ygzw.getDataversion() == null || ygzw.getDataversion().equals("")) {
/*  895 */       dataversion = "1";
/*      */     } else {
/*  897 */       dataversion = ygzw.getDataversion();
/*      */     } 
/*  899 */     if (ygzw.getEae024().equals("1")) {
/*  900 */       transactresult = "浣滃簾鍔炵粨";
/*      */     } else {
/*  902 */       transactresult = "鍔炵粨";
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/*  907 */     syncStatus = "I";
/*  908 */     PreTransact pretransact = new PreTransact();
/*  909 */     pretransact.setProjid(projid);
/*  910 */     pretransact.setTransactUser((SysUtil.getCacheCurrentUser() == null) ? "admin" : SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/*  911 */     pretransact.setTransactTime(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd HH:mm:ss"));
/*      */     
/*  913 */     pretransact.setTransactResult(transactresult);
/*  914 */     pretransact.setTransactDescribe("鍔炵粨");
/*  915 */     pretransact.setResultCode(projid);
/*  916 */     pretransact.setBelongsystem("33040116003");
/*  917 */     pretransact.setCreateTime(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd HH:mm:ss"));
/*  918 */     pretransact.setSyncStatus(syncStatus);
/*  919 */     pretransact.setDataversion(Long.valueOf(Long.parseLong(dataversion)));
/*  920 */     pretransact.setHanderDeptname("鍢夊叴甯傜ぞ浼氫繚闅滀簨鍔′腑蹇?);
/*  921 */     pretransact.setHanderDeptid("001008004008011");
/*  922 */     pretransact.setAreacode("330401");
/*  923 */     ygzw.setPretransact(pretransact);
/*      */     
/*  925 */     PreTransactData preTransactData = PreTransactData.create()
/*  926 */       .addProjid(projid)
/*  927 */       .addTransactUser((SysUtil.getCacheCurrentUser() == null) ? "admin" : SysUtil.getCacheCurrentUser().getUser().getOperatorname())
/*  928 */       .addTransactTime(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd HH:mm:ss"))
/*  929 */       .addTransactResult(transactresult)
/*  930 */       .addTransactDescribe("鍔炵粨")
/*  931 */       .addResultCode(projid)
/*      */       
/*  933 */       .addHanderDeptname("鍢夊叴甯傜ぞ浼氫繚闅滀簨鍔′腑蹇?)
/*  934 */       .addHanderDeptid("001008004008011")
/*  935 */       .addAreacode("330401")
/*  936 */       .addBelongsystem("33040116003")
/*  937 */       .addCreateTime(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd HH:mm:ss"))
/*  938 */       .addSyncStatus(syncStatus)
/*  939 */       .addDataversion(Integer.parseInt(dataversion));
/*      */     
/*  941 */     return preTransactData;
/*      */   }
/*      */   
/*      */   public PreTakeData getPreTakeData(YgzwDTO ygzw) throws AppException {
/*  945 */     String projid = ygzw.getProjid();
/*  946 */     String systemid = ygzw.getSystemid();
/*  947 */     String phaseCode = ygzw.getPhaseCode();
/*  948 */     String syncStatus = "U";
/*  949 */     HBSession sess = HBUtil.getHBSession();
/*      */     
/*  951 */     String duixiang = "";
/*  952 */     String lxdh = "";
/*  953 */     String takecode = "";
/*  954 */     String takeAddress = "";
/*  955 */     Ac01 ac01 = null;
/*  956 */     Ab01 ab01 = null;
/*  957 */     Ae10 ae10 = null;
/*  958 */     String flag = "";
/*  959 */     if (ygzw.getAac001() != null && !ygzw.getAac001().equals("")) {
/*  960 */       ac01 = (Ac01)sess.createQuery("from Ac01 where aac001 = '" + ygzw.getAac001() + "'").uniqueResult();
/*  961 */       duixiang = ac01.getAac003();
/*  962 */       lxdh = ac01.getEac101();
/*  963 */       takecode = ac01.getAae135();
/*  964 */       takeAddress = ac01.getAae006();
/*  965 */     } else if (ygzw.getAaz001() != null && !ygzw.getAaz001().equals("")) {
/*  966 */       flag = "1";
/*  967 */       ab01 = (Ab01)sess.createQuery("from Ab01 where aaz001 = '" + ygzw.getAaz001() + "'").uniqueResult();
/*  968 */       ae10 = (Ae10)sess.createQuery("from Ae10 where aaz001 = '" + ygzw.getAaz001() + "'").uniqueResult();
/*  969 */       duixiang = ae10.getAab004();
/*  970 */       lxdh = ae10.getEac101();
/*  971 */       takecode = ab01.getAab030();
/*  972 */       takeAddress = ae10.getAae006();
/*      */     } else {
/*  974 */       throw new AppException("娌℃湁涓讳綋瀵硅薄锛?);
/*      */     } 
/*      */ 
/*      */     
/*  978 */     String transactresult = "";
/*  979 */     String dataversion = "";
/*  980 */     if (ygzw.getDataversion() == null || ygzw.getDataversion().equals("")) {
/*  981 */       dataversion = "1";
/*      */     } else {
/*  983 */       dataversion = ygzw.getDataversion();
/*      */     } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  993 */     syncStatus = "I";
/*  994 */     PreTake pretake = new PreTake();
/*  995 */     pretake.setProjid(projid);
/*  996 */     pretake.setTakereceivename(duixiang);
/*  997 */     pretake.setTakereveicephone(lxdh);
/*  998 */     pretake.setTaketime(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd HH:mm:ss"));
/*  999 */     pretake.setTakecode(takecode);
/* 1000 */     pretake.setTakeway("99");
/* 1001 */     pretake.setTakeaddress((takeAddress == null) ? "鏃犲湴鍧€" : takeAddress);
/* 1002 */     pretake.setReceivetime(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd HH:mm:ss"));
/* 1003 */     pretake.setReceiveperson(duixiang);
/* 1004 */     pretake.setSendperson((SysUtil.getCacheCurrentUser() == null) ? "admin" : SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/* 1005 */     pretake.setBelongsystem("33040116003");
/* 1006 */     pretake.setAreacode("330401");
/* 1007 */     pretake.setCreatetime(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd HH:mm:ss"));
/* 1008 */     pretake.setSyncstauts(syncStatus);
/* 1009 */     pretake.setDataversion(Long.valueOf(Long.parseLong(dataversion)));
/* 1010 */     ygzw.setPretake(pretake);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1027 */     PreTakeData reTakeData = PreTakeData.create()
/* 1028 */       .addProjid(projid)
/* 1029 */       .addTakeReceiveName(duixiang)
/* 1030 */       .addTakeReceivePhone(lxdh)
/* 1031 */       .addTakeTime(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd HH:mm:ss"))
/* 1032 */       .addTakeCode(takecode)
/* 1033 */       .addTakeWay("99")
/* 1034 */       .addTakeAddress((takeAddress == null) ? "鏃犲湴鍧€" : takeAddress)
/* 1035 */       .addReceiveTime(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd HH:mm:ss"))
/* 1036 */       .addReceivePerson(duixiang)
/* 1037 */       .addSendPerson((SysUtil.getCacheCurrentUser() == null) ? "admin" : SysUtil.getCacheCurrentUser().getUser().getOperatorname())
/* 1038 */       .addBelongsystem("33040116003")
/* 1039 */       .addAreacode("330401")
/* 1040 */       .addCreateTime(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd HH:mm:ss"))
/* 1041 */       .addSyncStatus(syncStatus)
/* 1042 */       .addDataversion(Integer.parseInt(dataversion));
/*      */     
/* 1044 */     return reTakeData;
/*      */   }
/*      */   
/*      */   public void shenbao(YgzwDTO ygzw) throws AppException {
/* 1048 */     ygzw.setSystemid("003");
/* 1049 */     HBSession session = HBUtil.getHBSession();
/*      */     
/* 1051 */     Aa10 aa10_1 = getServiceCode(ygzw.getAaa121());
/*      */     
/* 1053 */     ygzw.setQlsxbm(aa10_1.getAaa105());
/* 1054 */     ygzw.setQlsxmc(aa10_1.getAaa103());
/* 1055 */     Aa10 aa10_2 = getSsOrgcode(aa10_1.getAaa105());
/* 1056 */     ygzw.setSsorgcode(aa10_2.getAaa102());
/* 1057 */     Aa10 aa10_3 = getYwssbm(aa10_1.getAaa105());
/* 1058 */     ygzw.setExtend(aa10_3.getAaa103());
/*      */ 
/*      */ 
/*      */     
/* 1062 */     PrePhaseData prePhaseData = getPrePhaseData(ygzw);
/*      */     
/* 1064 */     PreApasinfoData preApasinfoData = getPreApasinfoData(ygzw);
/*      */     
/* 1066 */     List<PreAttrData> preAttrDatas = new ArrayList<PreAttrData>();
/* 1067 */     List<Aa10> aa10Lst = getAttr(ygzw.getQlsxbm());
/* 1068 */     for (Aa10 aa10 : aa10Lst) {
/* 1069 */       ygzw.setClid(aa10.getAaa102());
/* 1070 */       ygzw.setClsqmc(aa10.getAaa103());
/* 1071 */       preAttrDatas.add(getPreAttrData(ygzw));
/*      */     } 
/*      */ 
/*      */     
/* 1075 */     List<PreCommFormData> preCommFormDatas = new ArrayList<PreCommFormData>();
/* 1076 */     preCommFormDatas.add(getPreCommFormData(ygzw));
/*      */     
/* 1078 */     List<Aa01> aa01List = session.createQuery("from Aa01 where aaa001='YGZWKQ'").list();
/* 1079 */     Aa01 aa01 = aa01List.get(0);
/* 1080 */     if (aa01.getAaa005().equals("1")) {
/* 1081 */       BizResult result = SpApiCaller.shenbao(prePhaseData, preApasinfoData, preAttrDatas, preCommFormDatas);
/*      */       
/* 1083 */       if (result.getValidateResult().getStatusLevel().equals("Normal") || result.getValidateResult().getStatusLevel().equals("Warning")) {
/* 1084 */         ygzw.setAyg006("鎵ц鎴愬姛");
/*      */       } else {
/* 1086 */         ygzw.setAyg006("鎵ц澶辫触");
/*      */       } 
/*      */       
/* 1089 */       ygzw.setAyg008(result.getValidateResult().getMessage());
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
/*      */   public void shouli(YgzwDTO ygzw) throws AppException {
/* 1113 */     ygzw.setSystemid("003");
/*      */ 
/*      */ 
/*      */     
/* 1117 */     PrePhaseData prePhaseData = getPrePhaseData(ygzw);
/*      */     
/* 1119 */     PreAcceptData preAcceptData = getPreAcceptData(ygzw);
/* 1120 */     List<PreFormFileData> ListPreFormFileData = new ArrayList<PreFormFileData>();
/*      */     
/* 1122 */     PreFormFileData preFormFileData = getPreFormFileData(ygzw);
/* 1123 */     ListPreFormFileData.add(preFormFileData);
/*      */     
/* 1125 */     List<Aa01> aa01List = HBUtil.getHBSession().createQuery("from Aa01 where aaa001='YGZWKQ'").list();
/* 1126 */     Aa01 aa01 = aa01List.get(0);
/* 1127 */     if (aa01.getAaa005().equals("1")) {
/* 1128 */       BizResult result = SpApiCaller.shouli(prePhaseData, preAcceptData, null);
/*      */       
/* 1130 */       if (result.getValidateResult().getStatusLevel().equals("Normal") || result.getValidateResult().getStatusLevel().equals("Warning")) {
/* 1131 */         ygzw.setAyg006("鎵ц鎴愬姛");
/*      */       } else {
/* 1133 */         ygzw.setAyg006("鎵ц澶辫触");
/*      */       } 
/*      */       
/* 1136 */       ygzw.setAyg008(result.getValidateResult().getMessage());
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
/*      */   public void banli(YgzwDTO ygzw) throws AppException {
/* 1153 */     ygzw.setSystemid("003");
/*      */ 
/*      */ 
/*      */     
/* 1157 */     PrePhaseData prePhaseData = getPrePhaseData(ygzw);
/*      */     
/* 1159 */     PreNodeData preNodeData = getPreNodeData(ygzw);
/*      */     
/* 1161 */     List<PreCommFormData> preCommFormDatas = new ArrayList<PreCommFormData>();
/* 1162 */     preCommFormDatas.add(getPreCommFormData(ygzw));
/*      */     
/* 1164 */     List<PreFormFileData> ListPreFormFileData = new ArrayList<PreFormFileData>();
/* 1165 */     ListPreFormFileData.add(getPreFormFileData(ygzw));
/*      */     
/* 1167 */     List<PreChargeData> ListPreChargeData = new ArrayList<PreChargeData>();
/* 1168 */     ListPreChargeData.add(getPreChargeData());
/*      */     
/* 1170 */     List<Aa01> aa01List = HBUtil.getHBSession().createQuery("from Aa01 where aaa001='YGZWKQ'").list();
/* 1171 */     Aa01 aa01 = aa01List.get(0);
/* 1172 */     if (aa01.getAaa005().equals("1")) {
/* 1173 */       BizResult result = SpApiCaller.banli(prePhaseData, preNodeData, preCommFormDatas, null, null);
/*      */       
/* 1175 */       if (result.getValidateResult().getStatusLevel().equals("Normal") || result.getValidateResult().getStatusLevel().equals("Warning")) {
/* 1176 */         ygzw.setAyg006("鎵ц鎴愬姛");
/*      */       } else {
/* 1178 */         ygzw.setAyg006("鎵ц澶辫触");
/*      */       } 
/*      */       
/* 1181 */       ygzw.setAyg008(result.getValidateResult().getMessage());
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
/*      */   public void banjie(YgzwDTO ygzw) throws AppException {
/* 1199 */     ygzw.setSystemid("003");
/*      */ 
/*      */ 
/*      */     
/* 1203 */     PrePhaseData prePhaseData = getPrePhaseData(ygzw);
/*      */     
/* 1205 */     PreTransactData preTransactData = getPreTransactData(ygzw);
/*      */     
/* 1207 */     List<PreCommFormData> preCommFormDatas = new ArrayList<PreCommFormData>();
/* 1208 */     preCommFormDatas.add(getPreCommFormData(ygzw));
/*      */     
/* 1210 */     List<PreFormFileData> ListPreFormFileData = new ArrayList<PreFormFileData>();
/* 1211 */     ListPreFormFileData.add(getPreFormFileData(ygzw));
/*      */     
/* 1213 */     List<PreChargeData> ListPreChargeData = new ArrayList<PreChargeData>();
/* 1214 */     ListPreChargeData.add(getPreChargeData());
/*      */     
/* 1216 */     List<Aa01> aa01List = HBUtil.getHBSession().createQuery("from Aa01 where aaa001='YGZWKQ'").list();
/* 1217 */     Aa01 aa01 = aa01List.get(0);
/* 1218 */     if (aa01.getAaa005().equals("1")) {
/* 1219 */       BizResult result = SpApiCaller.banjie(prePhaseData, preTransactData, preCommFormDatas, null, null);
/*      */       
/* 1221 */       if (result.getValidateResult().getStatusLevel().equals("Normal") || result.getValidateResult().getStatusLevel().equals("Warning")) {
/* 1222 */         ygzw.setAyg006("鎵ц鎴愬姛");
/*      */       } else {
/* 1224 */         ygzw.setAyg006("鎵ц澶辫触");
/*      */       } 
/*      */       
/* 1227 */       ygzw.setAyg008(result.getValidateResult().getMessage());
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
/*      */   public void songda(YgzwDTO ygzw) throws AppException {
/* 1245 */     ygzw.setSystemid("003");
/*      */ 
/*      */ 
/*      */     
/* 1249 */     PrePhaseData prePhaseData = getPrePhaseData(ygzw);
/*      */ 
/*      */ 
/*      */     
/* 1253 */     PreTakeData preTakeData = getPreTakeData(ygzw);
/*      */     
/* 1255 */     List<Aa01> aa01List = HBUtil.getHBSession().createQuery("from Aa01 where aaa001='YGZWKQ'").list();
/* 1256 */     Aa01 aa01 = aa01List.get(0);
/* 1257 */     if (aa01.getAaa005().equals("1")) {
/* 1258 */       BizResult result = SpApiCaller.songda(prePhaseData, preTakeData);
/*      */       
/* 1260 */       if (result.getValidateResult().getStatusLevel().equals("Normal") || result.getValidateResult().getStatusLevel().equals("Warning")) {
/* 1261 */         ygzw.setAyg006("鎵ц鎴愬姛");
/*      */       } else {
/* 1263 */         ygzw.setAyg006("鎵ц澶辫触");
/*      */       } 
/*      */       
/* 1266 */       ygzw.setAyg008(result.getValidateResult().getMessage());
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
/*      */   public void TongyBack(Long opseno) throws AppException {
/* 1284 */     HBSession session = HBUtil.getHBSession();
/* 1285 */     String ayg005 = "";
/* 1286 */     String projid = "";
/* 1287 */     String dataversion = "";
/*      */     
/* 1289 */     String strx = "select a.ayg005, a.projid, a.aac001, c.functionid, c.functionidname from yg03 a, yg01 b, yg02 c where a.ayg002 = b.ayg002 and a.ayg004 = b.ayg004 and a.functionid = c.functionid  and (a.aac001,a.unid) in (select aac001,max(unid) from yg03 where (aac001,projid) in (select distinct aac001, projid from yg03 where opseno = '" + 
/* 1290 */       opseno + "') group by aac001)";
/* 1291 */     SQLQuery sQLQuery = session.createSQLQuery(strx);
/* 1292 */     if (sQLQuery.list().size() > 0) {
/* 1293 */       for (int i = 0; i < sQLQuery.list().size(); i++) {
/* 1294 */         Object[] obj = sQLQuery.list().get(i);
/* 1295 */         ayg005 = obj[0].toString();
/* 1296 */         projid = obj[1].toString();
/* 1297 */         String strh = "from Yg03 where projid='" + projid + "' and ayg005='鍙楃悊'";
/* 1298 */         Query queryh = session.createQuery(strh);
/* 1299 */         if (queryh.list().size() < 1) {
/* 1300 */           throw new AppException("鍔炰欢ID " + projid + " 杩樻湭鍙楃悊锛屾棤娉曡皟鐢ㄩ槼鍏夋斂鍔″洖閫€锛岃鍏堝彈鐞嗭紒 ");
/*      */         }
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1306 */         String strx1 = "select nvl(max(dataversion),0) from pre_transact where projid='" + projid + "'";
/* 1307 */         SQLQuery sQLQuery1 = session.createSQLQuery(strx1);
/* 1308 */         dataversion = session.createSQLQuery(strx1).list().get(0).toString();
/*      */         
/* 1310 */         dataversion = String.valueOf(Integer.valueOf(dataversion).intValue() + 1);
/* 1311 */         YgzwDTO ygzw = new YgzwDTO();
/* 1312 */         ygzw.setAac001(obj[2].toString());
/* 1313 */         ygzw.setFunctionid(obj[3].toString());
/* 1314 */         ygzw.setSyncStatus("I");
/* 1315 */         ygzw.setSystemid("003");
/* 1316 */         ygzw.setFromdata("0");
/* 1317 */         ygzw.setEae024("1");
/* 1318 */         ygzw.setDataversion(dataversion);
/* 1319 */         ygzw.setProjid(projid);
/* 1320 */         ygzw.setPhaseCode("04");
/* 1321 */         ygzw.setBlhj("鍔炵粨");
/* 1322 */         ygzw.setYwbdmc(obj[4].toString());
/* 1323 */         banjie(ygzw);
/*      */         
/* 1325 */         if (ygzw.getPrephase() != null) {
/* 1326 */           PrePhase prephase = ygzw.getPrephase();
/* 1327 */           session.save(prephase);
/* 1328 */           session.flush();
/*      */         } 
/* 1330 */         if (ygzw.getPreApasinfo() != null) {
/* 1331 */           PreApasinfo preApasinfo = ygzw.getPreApasinfo();
/* 1332 */           session.save(preApasinfo);
/* 1333 */           session.flush();
/*      */         } 
/* 1335 */         if (ygzw.getPreaccept() != null) {
/* 1336 */           PreAccept preaccept = ygzw.getPreaccept();
/* 1337 */           session.save(preaccept);
/* 1338 */           session.flush();
/*      */         } 
/* 1340 */         if (ygzw.getPreattr() != null) {
/* 1341 */           PreAttr preattr = ygzw.getPreattr();
/* 1342 */           session.save(preattr);
/* 1343 */           session.flush();
/*      */         } 
/* 1345 */         if (ygzw.getPrecommform() != null) {
/* 1346 */           PreCommForm precommform = ygzw.getPrecommform();
/* 1347 */           session.save(precommform);
/* 1348 */           session.flush();
/*      */         } 
/* 1350 */         if (ygzw.getPrenode() != null) {
/* 1351 */           PreNode prenode = ygzw.getPrenode();
/* 1352 */           session.save(prenode);
/* 1353 */           session.flush();
/*      */         } 
/* 1355 */         if (ygzw.getPretransact() != null) {
/* 1356 */           PreTransact pretransact = ygzw.getPretransact();
/* 1357 */           session.save(pretransact);
/* 1358 */           session.flush();
/*      */         }
/*      */       
/*      */       } 
/*      */     } else {
/*      */       
/* 1364 */       throw new AppException("YG03娌℃湁瀵?" + opseno + " 鐨勭敤鍔炰欢娴佺▼锛屾棤娉曡皟鐢ㄩ槼鍏夋斂鍔″洖閫€锛?");
/*      */     } 
/*      */     
/*      */     try {
/* 1368 */       CallableStatement proc = session.connection().prepareCall(
/* 1369 */           "{call personcalculate.p_tongybackyg03}");
/* 1370 */       proc.execute();
/* 1371 */     } catch (Exception e) {
/* 1372 */       throw new AppException("yg03娓呴櫎鏈夎", e);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static void main(String[] args) throws AppException {
/* 1379 */     System.out.println((new com.insigma.siis.local.business.ygzwutil.bs.YgzwUtil()).getProjid("3"));
/*      */   }
/*      */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\ygzwutil\bs\YgzwUtil.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
