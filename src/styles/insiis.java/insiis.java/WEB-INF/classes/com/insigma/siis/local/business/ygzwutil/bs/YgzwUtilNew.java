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
/*      */ import com.insigma.siis.local.business.common.entity.Ygsj;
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
/*      */ import java.io.BufferedReader;
/*      */ import java.io.InputStream;
/*      */ import java.io.InputStreamReader;
/*      */ import java.io.OutputStream;
/*      */ import java.net.HttpURLConnection;
/*      */ import java.net.URL;
/*      */ import java.sql.CallableStatement;
/*      */ import java.util.ArrayList;
/*      */ import java.util.List;
/*      */ import net.sf.json.JSONException;
/*      */ import net.sf.json.JSONObject;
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class YgzwUtilNew
/*      */ {
/*      */   public String ygzwtrade(YgzwDTO ygzw) throws Exception, AppException {
/*   74 */     HBSession session = HBUtil.getHBSession();
/*      */     
/*   76 */     String ayg004 = "";
/*   77 */     String ayg002 = "";
/*   78 */     String ayg003 = "";
/*   79 */     String ayg002x = "";
/*   80 */     String ayg003x = "";
/*   81 */     String ayg004x = "";
/*   82 */     String ayg003_max = "";
/*      */     
/*   84 */     String sync_status = "";
/*   85 */     String ret = "";
/*   86 */     String duixiang = "";
/*      */     
/*   88 */     if (ygzw.getAac001() != null && !ygzw.getAac001().equals("")) {
/*   89 */       duixiang = ygzw.getAac001();
/*   90 */     } else if (ygzw.getAaz001() != null && !ygzw.getAaz001().equals("")) {
/*   91 */       duixiang = ygzw.getAaz001();
/*      */     } else {
/*   93 */       throw new AppException("娌℃湁涓讳綋瀵硅薄锛?);
/*      */     } 
/*      */ 
/*      */     
/*   97 */     String strx = "select a.ayg002,a.ayg004,b.ayg003,functionidname  from yg02 a,yg01 b where a.ayg002=b.ayg002 and a.ayg004=b.ayg004 and  a.functionid='" + ygzw.getFunctionid() + "'";
/*   98 */     SQLQuery sQLQuery = session.createSQLQuery(strx);
/*   99 */     if (sQLQuery.list().size() > 0) {
/*      */       
/*  101 */       Object[] yg02obj = sQLQuery.list().get(0);
/*  102 */       ayg002 = yg02obj[0].toString();
/*  103 */       ayg004 = yg02obj[1].toString();
/*  104 */       ayg003 = yg02obj[2].toString();
/*  105 */       ygzw.setYwbdmc(yg02obj[3].toString());
/*  106 */       ygzw.setAyg002(ayg002);
/*  107 */       String sql = "select max(ayg003) from yg01 where ayg002='" + ayg002 + "'";
/*  108 */       SQLQuery sQLQuery1 = session.createSQLQuery(sql);
/*  109 */       ayg003_max = sQLQuery1.list().get(0).toString();
/*      */       
/*  111 */       if (!ygzw.getPhaseCode().equals(ayg004)) {
/*  112 */         throw new AppException("鍔炰欢娴佺▼鍑洪敊锛岃纭鍙傛暟琛紒");
/*      */       }
/*      */     } else {
/*      */       
/*  116 */       throw new AppException("鎵句笉鍒扮浉搴旂殑functionid锛? + ygzw.getFunctionid());
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/*  121 */     if (ayg002 != "") {
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  126 */       String strx1 = " select a.ayg002,ayg003,a.ayg004 from yg03 a, yg01 b   where a.ayg002 = b.ayg002    and a.aac001 = '" + 
/*  127 */         duixiang + "' and a.ayg002='" + ayg002 + "' " + 
/*  128 */         " and a.ayg004 =b.ayg004 and not exists (select 1 from yg03 where aac001=a.aac001  and to_number(unid)>to_number(a.unid) ) group by a.ayg002,ayg003,a.ayg004";
/*      */ 
/*      */ 
/*      */       
/*  132 */       SQLQuery sQLQuery1 = session.createSQLQuery(strx1);
/*  133 */       if (sQLQuery1.list().size() > 0) {
/*      */ 
/*      */         
/*  136 */         Object[] obj = sQLQuery1.list().get(0);
/*      */         
/*  138 */         ayg002x = obj[0].toString();
/*  139 */         ayg003x = obj[1].toString();
/*  140 */         ayg004x = obj[2].toString();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  160 */         if (ayg003_max.equals("5") || ayg003_max.equals("4")) {
/*  161 */           if (ayg004x.equals("01")) {
/*  162 */             if (!ayg004.equals("02")) {
/*  163 */               throw new AppException("涓嬩竴涓簨椤归『搴忎负 鍙楃悊 锛?);
/*      */             }
/*  165 */           } else if (ayg004x.equals("02")) {
/*  166 */             if (!ayg004.equals("03") && !ayg004.equals("04")) {
/*  167 */               throw new AppException("涓嬩竴涓簨椤归『搴忎负 鍔炵悊 鎴?鍔炵粨 锛?);
/*      */             }
/*  169 */           } else if (ayg004x.equals("03")) {
/*  170 */             if (!ayg004.equals("04")) {
/*  171 */               throw new AppException("涓嬩竴涓簨椤归『搴忎负 鍔炵粨 锛?);
/*      */             }
/*  173 */           } else if (ayg004x.equals("04")) {
/*  174 */             if (!ayg004.equals("01") && !ayg004.equals("05")) {
/*  175 */               throw new AppException("涓嬩竴涓簨椤归『搴忎负 鐢宠 鎴?鍔炵粨 鎴?閫佽揪 锛?);
/*      */             }
/*  177 */           } else if (ayg004x.equals("05")) {
/*  178 */             if (!ayg004.equals("01")) {
/*  179 */               throw new AppException("涓嬩竴涓簨椤归『搴忎负 鐢宠 锛?);
/*      */             }
/*      */           } else {
/*  182 */             throw new AppException("浜嬮」椤哄簭鍒ゆ柇鏈夎锛岃鑱旂郴绠＄悊鍛橈紒");
/*      */           } 
/*      */         } else {
/*  185 */           throw new AppException("浜嬮」鎺у埗鏈夎锛岃鑱旂郴绠＄悊鍛橈紒");
/*      */         }
/*      */       
/*  188 */       } else if (!ygzw.getPhaseCode().equals("01")) {
/*  189 */         throw new AppException("璇峰厛鍔炵悊鐢虫姤锛?);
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
/*  203 */       sync_status = "I";
/*      */       
/*  205 */       ygzw.setSyncStatus(sync_status);
/*  206 */       ret = ygzwtradesend(ygzw);
/*      */     } 
/*  208 */     return ret;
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
/*      */   public String ygzwtradesend(YgzwDTO ygzw) throws Exception, AppException {
/*  225 */     HBSession session = HBUtil.getHBSession();
/*  226 */     String uid = "";
/*  227 */     String ayg005 = "";
/*  228 */     String ayg006 = "";
/*  229 */     String ret = "";
/*      */     
/*  231 */     String duixiang = "";
/*      */     
/*  233 */     if (ygzw.getAac001() != null && !ygzw.getAac001().equals("")) {
/*  234 */       duixiang = ygzw.getAac001();
/*  235 */     } else if (ygzw.getAaz001() != null && !ygzw.getAaz001().equals("")) {
/*  236 */       duixiang = ygzw.getAaz001();
/*      */     } else {
/*  238 */       throw new AppException("娌℃湁涓讳綋瀵硅薄锛?);
/*      */     } 
/*      */     
/*  241 */     String strx = "select projid from yg03 a where aac001='" + duixiang + "' " + 
/*  242 */       " and not exists (select 1 from yg03 where aac001=a.aac001 and unid>a.unid )";
/*  243 */     SQLQuery sQLQuery = session.createSQLQuery(strx);
/*  244 */     if (sQLQuery.list().size() > 0)
/*      */     {
/*      */       
/*  247 */       ygzw.setProjid(sQLQuery.list().get(0).toString());
/*      */     }
/*      */     
/*  250 */     if (ygzw.getPhaseCode().equals("01")) {
/*      */ 
/*      */       
/*  253 */       ygzw.setProjid(getProjId());
/*  254 */       ret = shenbao(ygzw);
/*  255 */       update(Long.valueOf(Long.parseLong(ygzw.getYg001())), getProjId());
/*  256 */       ayg005 = "鐢虫姤";
/*      */     } 
/*      */     
/*  259 */     if (ygzw.getPhaseCode().equals("02")) {
/*      */       
/*  261 */       ret = shouli(ygzw);
/*  262 */       ayg005 = "鍙楃悊";
/*      */     } 
/*      */     
/*  265 */     if (ygzw.getPhaseCode().equals("03")) {
/*      */       
/*  267 */       ret = banli(ygzw);
/*  268 */       ayg005 = "鍔炵悊";
/*      */     } 
/*      */     
/*  271 */     if (ygzw.getPhaseCode().equals("04")) {
/*      */       
/*  273 */       ret = banjie(ygzw);
/*  274 */       ayg005 = "鍔炵粨";
/*      */     } 
/*      */     
/*  277 */     if (ygzw.getPhaseCode().equals("05")) {
/*      */       
/*  279 */       ret = songda(ygzw);
/*  280 */       ayg005 = "閫佽揪";
/*      */     } 
/*  282 */     uid = getUnid(ygzw.getProjid());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  293 */     if (ygzw.getPrephase() != null) {
/*  294 */       PrePhase prephase = ygzw.getPrephase();
/*  295 */       session.save(prephase);
/*  296 */       session.flush();
/*      */     } 
/*  298 */     if (ygzw.getPreApasinfo() != null) {
/*  299 */       PreApasinfo preApasinfo = ygzw.getPreApasinfo();
/*  300 */       session.save(preApasinfo);
/*  301 */       session.flush();
/*      */     } 
/*  303 */     if (ygzw.getPreaccept() != null) {
/*  304 */       PreAccept preaccept = ygzw.getPreaccept();
/*  305 */       session.save(preaccept);
/*  306 */       session.flush();
/*      */     } 
/*  308 */     if (ygzw.getPreattr() != null) {
/*  309 */       PreAttr preattr = ygzw.getPreattr();
/*  310 */       session.save(preattr);
/*  311 */       session.flush();
/*      */     } 
/*  313 */     if (ygzw.getPrecommform() != null) {
/*  314 */       PreCommForm precommform = ygzw.getPrecommform();
/*  315 */       session.save(precommform);
/*  316 */       session.flush();
/*      */     } 
/*  318 */     if (ygzw.getPrenode() != null) {
/*  319 */       PreNode prenode = ygzw.getPrenode();
/*  320 */       session.save(prenode);
/*  321 */       session.flush();
/*      */     } 
/*  323 */     if (ygzw.getPretransact() != null) {
/*  324 */       PreTransact pretransact = ygzw.getPretransact();
/*  325 */       session.save(pretransact);
/*  326 */       session.flush();
/*      */     } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  336 */     if (ygzw.getPretake() != null) {
/*  337 */       PreTake pretake = ygzw.getPretake();
/*  338 */       session.save(pretake);
/*  339 */       session.flush();
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/*  344 */     Yg03 yg03 = new Yg03();
/*  345 */     yg03.setUnid(uid);
/*  346 */     yg03.setProjid(ygzw.getProjid());
/*  347 */     yg03.setAac001(duixiang);
/*  348 */     yg03.setFunctionid(ygzw.getFunctionid());
/*  349 */     yg03.setAyg002(ygzw.getAyg002());
/*  350 */     yg03.setAyg004(ygzw.getPhaseCode());
/*  351 */     yg03.setAyg005(ayg005);
/*  352 */     yg03.setAyg006(ygzw.getAyg006());
/*  353 */     yg03.setPrseno(Long.valueOf(Long.parseLong(HBUtil.getSequence("SB_PRSENO"))));
/*  354 */     yg03.setAyg008(ygzw.getAyg008());
/*  355 */     yg03.setAyg009(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd HH:mm:ss"));
/*  356 */     yg03.setOpseno(Long.valueOf(OpLogManager.getOpseno()));
/*  357 */     session.save(yg03);
/*  358 */     session.flush();
/*      */     
/*  360 */     return ret;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getUnid(String projid) throws AppException {
/*  371 */     String uid = HBUtil.getSequence("SQ_UNID");
/*  372 */     String unid = String.format("%05d", new Object[] { Long.valueOf(Long.parseLong(uid)) });
/*  373 */     unid = String.valueOf(projid) + unid;
/*  374 */     return unid;
/*      */   }
/*      */   
/*      */   public Aa10 getServiceCode(String aaa121) throws AppException {
/*  378 */     HBSession sess = HBUtil.getHBSession();
/*  379 */     Query query = sess.createQuery("from Aa10 where aaa100 = 'QLSXBM' and aaa102 = '" + aaa121 + "'");
/*  380 */     if (query.list().size() == 1) {
/*  381 */       Aa10 aa10 = query.list().get(0);
/*  382 */       return aa10;
/*      */     } 
/*  384 */     throw new AppException("鏁版嵁瀛楀吀杩斿洖闆舵潯鎴栧鏉★紝璇锋牳瀹烇紒");
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Aa10 getYwssbm(String aaa121) throws AppException {
/*  391 */     HBSession sess = HBUtil.getHBSession();
/*  392 */     Query query = sess.createQuery("from Aa10 where aaa100 = 'YWSSBM' and aaa105 = '" + aaa121 + "'");
/*  393 */     if (query.list().size() == 1) {
/*  394 */       Aa10 aa10 = query.list().get(0);
/*  395 */       return aa10;
/*      */     } 
/*  397 */     throw new AppException("鏁版嵁瀛楀吀杩斿洖闆舵潯鎴栧鏉★紝璇锋牳瀹烇紒");
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Aa10 getSsOrgcode(String aaa121) throws AppException {
/*  404 */     HBSession sess = HBUtil.getHBSession();
/*  405 */     Query query = sess.createQuery("from Aa10 where aaa100 = 'SSORGCODE' and aaa105 = '" + aaa121 + "'");
/*  406 */     if (query.list().size() == 1) {
/*  407 */       Aa10 aa10 = query.list().get(0);
/*  408 */       return aa10;
/*      */     } 
/*  410 */     throw new AppException("鏁版嵁瀛楀吀杩斿洖闆舵潯鎴栧鏉★紝璇锋牳瀹烇紒");
/*      */   }
/*      */ 
/*      */   
/*      */   public String getServiceversion(String aaa121) throws AppException {
/*  415 */     HBSession sess = HBUtil.getHBSession();
/*  416 */     Query query = sess.createQuery("from Aa10 where aaa100 = 'SERVICEVERSION' and aaa102 = '" + aaa121 + "'");
/*  417 */     if (query.list().size() == 1) {
/*  418 */       Aa10 aa10 = query.list().get(0);
/*  419 */       return aa10.getAaa105().toString();
/*      */     } 
/*  421 */     return "1";
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public List<Aa10> getAttr(String serviceCode) throws AppException {
/*  427 */     HBSession sess = HBUtil.getHBSession();
/*  428 */     List<Aa10> aa10Lst = sess.createQuery("from Aa10 where aaa100 = 'QLCLBM' and aaa105 = '" + serviceCode + "'").list();
/*  429 */     return aa10Lst;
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
/*  440 */     String projid = ygzw.getProjid();
/*  441 */     String systemid = ygzw.getSystemid();
/*  442 */     String phaseCode = ygzw.getPhaseCode();
/*  443 */     String unid = getUnid(projid);
/*  444 */     String phaseName = ygzw.getBlhj();
/*  445 */     String systemName = "";
/*  446 */     String syncStatus = "U";
/*  447 */     String dataversion = "";
/*  448 */     if (ygzw.getDataversion() == null || ygzw.getDataversion().equals("")) {
/*  449 */       dataversion = "1";
/*      */     } else {
/*  451 */       dataversion = ygzw.getDataversion();
/*      */     } 
/*  453 */     if (systemid.equals("005")) {
/*  454 */       systemName = "鍖讳繚绯荤粺";
/*      */     } else {
/*  456 */       systemName = "绀句繚绯荤粺";
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/*  461 */     syncStatus = "I";
/*      */     
/*  463 */     PrePhase prephase = new PrePhase();
/*  464 */     prephase.setUnid(unid);
/*  465 */     prephase.setProjid(projid);
/*  466 */     prephase.setPhaseName(phaseName);
/*  467 */     prephase.setPhaseCode(phaseCode);
/*  468 */     prephase.setHandlestart(phaseName);
/*  469 */     prephase.setNodeName(phaseName);
/*  470 */     prephase.setBelongsystem("33040116003");
/*  471 */     prephase.setCreateTime(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd HH:mm:ss"));
/*  472 */     prephase.setSyncStatus(syncStatus);
/*  473 */     prephase.setDataversion(Long.valueOf(Long.parseLong(dataversion)));
/*      */ 
/*      */     
/*  476 */     prephase.setAreacode("330401");
/*      */     
/*  478 */     ygzw.setPrephase(prephase);
/*      */     
/*  480 */     PrePhaseData prePhaseData = PrePhaseData.create()
/*  481 */       .addUnid(unid)
/*  482 */       .addProjid(projid)
/*  483 */       .addPhaseName(phaseName)
/*  484 */       .addPhaseCode(phaseCode)
/*  485 */       .addHandlestart(phaseName)
/*  486 */       .addNodeName(phaseName)
/*  487 */       .addBelongsystem("33040116003")
/*  488 */       .addCreateTime(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd HH:mm:ss"))
/*  489 */       .addSyncStatus(syncStatus)
/*  490 */       .addDataversion(Integer.parseInt(dataversion))
/*  491 */       .addAreacode("330401")
/*  492 */       .addServicecode("0")
/*  493 */       .addXk_lydw("0")
/*  494 */       .addXk_lydwdm("0")
/*  495 */       .addService_deptid("0");
/*      */     
/*  497 */     return prePhaseData;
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
/*  511 */     String projid = ygzw.getProjid();
/*  512 */     String systemid = ygzw.getSystemid();
/*  513 */     String phaseCode = ygzw.getPhaseCode();
/*  514 */     HBSession sess = HBUtil.getHBSession();
/*  515 */     String duixiang = "";
/*  516 */     Ac01 ac01 = null;
/*  517 */     Ab01 ab01 = null;
/*  518 */     Ae10 ae10 = null;
/*  519 */     String flag = "";
/*  520 */     if (ygzw.getAac001() != null && !ygzw.getAac001().equals("")) {
/*  521 */       ac01 = (Ac01)sess.createQuery("from Ac01 where aac001 = '" + ygzw.getAac001() + "'").uniqueResult();
/*  522 */     } else if (ygzw.getAaz001() != null && !ygzw.getAaz001().equals("")) {
/*  523 */       flag = "1";
/*  524 */       ab01 = (Ab01)sess.createQuery("from Ab01 where aaz001 = '" + ygzw.getAaz001() + "'").uniqueResult();
/*  525 */       ae10 = (Ae10)sess.createQuery("from Ae10 where aaz001 = '" + ygzw.getAaz001() + "'").uniqueResult();
/*      */     } else {
/*  527 */       throw new AppException("娌℃湁涓讳綋瀵硅薄锛?);
/*      */     } 
/*      */     
/*  530 */     String syncStatus = "U";
/*      */ 
/*      */ 
/*      */     
/*  534 */     syncStatus = "I";
/*      */     
/*  536 */     PreApasinfo preApasinfo = new PreApasinfo();
/*  537 */     preApasinfo.setProjid(projid);
/*  538 */     preApasinfo.setProjpwd("123456");
/*  539 */     preApasinfo.setServicecode(ygzw.getQlsxbm());
/*  540 */     preApasinfo.setServiceversion(Long.valueOf(Long.parseLong(getServiceversion(ygzw.getAaa121()))));
/*  541 */     preApasinfo.setServicename(ygzw.getQlsxmc());
/*  542 */     if (flag.equals("")) {
/*  543 */       preApasinfo.setProjectname("鍏充簬" + ac01.getAac003() + "鐨? + ygzw.getQlsxmc());
/*  544 */       preApasinfo.setApplyname(ac01.getAac003());
/*  545 */       preApasinfo.setApplyCardnumber(ac01.getAae135());
/*  546 */       preApasinfo.setContactman(ac01.getAac003());
/*  547 */       preApasinfo.setApplyCardtype("韬唤璇?);
/*  548 */       preApasinfo.setContactmanCardtype("韬唤璇?);
/*  549 */       preApasinfo.setContactmanCardnumber(ac01.getAae135());
/*  550 */       preApasinfo.setReceiveUseid(ac01.getEac001());
/*      */     } else {
/*  552 */       preApasinfo.setProjectname("鍏充簬" + ae10.getAab004() + "鐨? + ygzw.getQlsxmc());
/*  553 */       preApasinfo.setApplyname(ae10.getAab004());
/*  554 */       preApasinfo.setApplyCardnumber(ab01.getAab030());
/*  555 */       preApasinfo.setApplyCardtype("绋庡姟鐧昏璇?);
/*  556 */       preApasinfo.setContactmanCardtype("绋庡姟鐧昏璇?);
/*  557 */       preApasinfo.setContactman(ae10.getAab004());
/*  558 */       preApasinfo.setContactmanCardnumber(ab01.getAab030());
/*  559 */       preApasinfo.setReceiveUseid(ab01.getAab001());
/*      */     } 
/*      */     
/*  562 */     preApasinfo.setInfotype((ygzw.getInfotype() == null) ? "鍗冲姙浠? : ygzw.getInfotype());
/*  563 */     preApasinfo.setBusType("0");
/*  564 */     preApasinfo.setTelphone("12345678901");
/*  565 */     preApasinfo.setDeptid("001008006007011");
/*  566 */     preApasinfo.setDeptname("鍢夊叴甯傜ぞ浼氫繚闅滀簨鍔′腑蹇?);
/*  567 */     preApasinfo.setSsOrgcode(ygzw.getSsorgcode());
/*  568 */     preApasinfo.setReceiveName((SysUtil.getCacheCurrentUser() == null) ? "admin" : SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/*  569 */     preApasinfo.setApplyfrom("1");
/*  570 */     preApasinfo.setApproveType("01");
/*  571 */     preApasinfo.setApplyPropertiy("99");
/*  572 */     preApasinfo.setReceivetime(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd HH:mm:ss"));
/*  573 */     preApasinfo.setAreacode("330104");
/*  574 */     preApasinfo.setDatastate("1");
/*  575 */     preApasinfo.setBelongsystem("33040116003");
/*  576 */     preApasinfo.setCreateTime(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd HH:mm:ss"));
/*  577 */     preApasinfo.setSyncStatus(syncStatus);
/*  578 */     preApasinfo.setDataversion(Long.valueOf(Long.parseLong("1")));
/*  579 */     preApasinfo.setIsMulti("0");
/*  580 */     preApasinfo.setExtend(ygzw.getExtend());
/*  581 */     ygzw.setPreApasinfo(preApasinfo);
/*  582 */     PreApasinfoData preApasinfoData = null;
/*  583 */     if (flag.equals("")) {
/*  584 */       preApasinfoData = PreApasinfoData.create()
/*  585 */         .addProjid(projid)
/*  586 */         .addProjpwd("123456")
/*  587 */         .addServicecode(ygzw.getQlsxbm())
/*  588 */         .addServiceversion(Integer.valueOf(preApasinfo.getServiceversion().toString()).intValue())
/*  589 */         .addServicename(ygzw.getQlsxmc())
/*  590 */         .addProjectname("鍏充簬" + ac01.getAac003() + "鐨? + ygzw.getQlsxmc())
/*  591 */         .addInfotype((ygzw.getInfotype() == null) ? "鍗冲姙浠? : ygzw.getInfotype())
/*  592 */         .addBusType("0")
/*      */         
/*  594 */         .addApplyname(ac01.getAac003())
/*  595 */         .addApplyCardtype("31")
/*  596 */         .addApplyCardnumber(ac01.getAae135())
/*  597 */         .addContactman(ac01.getAac003())
/*  598 */         .addContactmanCardtype("31")
/*  599 */         .addContactmanCardnumber(ac01.getAae135())
/*  600 */         .addTelphone("12345678901")
/*  601 */         .addDeptid("001008006007011")
/*  602 */         .addDeptname("鍢夊叴甯傜ぞ浼氫繚闅滀簨鍔′腑蹇?)
/*  603 */         .addSsOrgcode(ygzw.getSsorgcode())
/*  604 */         .addReceiveUseid(ac01.getEac001())
/*  605 */         .addReceiveName((SysUtil.getCacheCurrentUser() == null) ? "admin" : SysUtil.getCacheCurrentUser().getUser().getOperatorname())
/*  606 */         .addApplyfrom("1")
/*  607 */         .addApproveType("01")
/*  608 */         .addApplyPropertiy("99")
/*  609 */         .addReceivetime(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd HH:mm:ss"))
/*  610 */         .addAreacode("330401")
/*  611 */         .addDatastate("1")
/*  612 */         .addBelongsystem("33040116003")
/*  613 */         .addCreateTime(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd HH:mm:ss"))
/*  614 */         .addSyncStatus(syncStatus)
/*  615 */         .addExtend(ygzw.getExtend())
/*  616 */         .addDataversion(1)
/*  617 */         .addXk_lydw("0")
/*  618 */         .addXk_lydwdm("0")
/*  619 */         .addServicecode_id("0")
/*  620 */         .addReceiveuseid_type("0");
/*      */     } else {
/*  622 */       preApasinfoData = PreApasinfoData.create()
/*  623 */         .addProjid(projid)
/*  624 */         .addProjpwd("123456")
/*  625 */         .addServicecode(ygzw.getQlsxbm())
/*  626 */         .addServiceversion(Integer.valueOf(preApasinfo.getServiceversion().toString()).intValue())
/*  627 */         .addServicename(ygzw.getQlsxmc())
/*  628 */         .addProjectname("鍏充簬" + ae10.getAab004() + "鐨? + ygzw.getQlsxmc())
/*  629 */         .addInfotype((ygzw.getInfotype() == null) ? "鍗冲姙浠? : ygzw.getInfotype())
/*  630 */         .addBusType("0")
/*      */         
/*  632 */         .addApplyname(ae10.getAab004())
/*  633 */         .addApplyCardtype("52")
/*  634 */         .addApplyCardnumber(ab01.getAab030())
/*  635 */         .addContactman(ae10.getAab004())
/*  636 */         .addContactmanCardtype("52")
/*  637 */         .addContactmanCardnumber(ab01.getAab030())
/*  638 */         .addTelphone("12345678901")
/*  639 */         .addDeptid("001008006007011")
/*  640 */         .addDeptname("鍢夊叴甯傜ぞ浼氫繚闅滀簨鍔′腑蹇?)
/*  641 */         .addSsOrgcode(ygzw.getSsorgcode())
/*  642 */         .addReceiveUseid(ab01.getAab001())
/*  643 */         .addReceiveName((SysUtil.getCacheCurrentUser() == null) ? "admin" : SysUtil.getCacheCurrentUser().getUser().getOperatorname())
/*  644 */         .addApplyfrom("1")
/*  645 */         .addApproveType("01")
/*  646 */         .addApplyPropertiy("99")
/*  647 */         .addReceivetime(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd HH:mm:ss"))
/*  648 */         .addAreacode("330401")
/*  649 */         .addDatastate("1")
/*  650 */         .addBelongsystem("33040116003")
/*  651 */         .addCreateTime(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd HH:mm:ss"))
/*  652 */         .addSyncStatus(syncStatus)
/*  653 */         .addExtend(ygzw.getExtend())
/*  654 */         .addDataversion(1)
/*  655 */         .addXk_lydw("0")
/*  656 */         .addXk_lydwdm("0")
/*  657 */         .addServicecode_id("0")
/*  658 */         .addReceiveuseid_type("0");
/*      */     } 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  664 */     return preApasinfoData;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public PreAttrData getPreAttrData(YgzwDTO ygzw) throws AppException {
/*  674 */     String projid = ygzw.getProjid();
/*  675 */     String systemid = ygzw.getSystemid();
/*  676 */     String phaseCode = ygzw.getPhaseCode();
/*  677 */     String unid = getUnid(projid);
/*  678 */     String syncStatus = "U";
/*      */ 
/*      */ 
/*      */     
/*  682 */     syncStatus = "I";
/*  683 */     PreAttr preattr = new PreAttr();
/*  684 */     preattr.setUnid(unid);
/*  685 */     preattr.setProjid(projid);
/*  686 */     preattr.setAttrname(ygzw.getClsqmc());
/*  687 */     preattr.setAttrid(ygzw.getClid());
/*  688 */     preattr.setTaketype("绾歌川鏀跺彇");
/*  689 */     preattr.setIstake("1");
/*  690 */     preattr.setTaketime(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd HH:mm:ss"));
/*  691 */     preattr.setBelongsystem("33040116003");
/*  692 */     preattr.setCreateTime(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd HH:mm:ss"));
/*  693 */     preattr.setSyncStatus(syncStatus);
/*  694 */     preattr.setDataversion(Long.valueOf(Long.parseLong("1")));
/*  695 */     ygzw.setPreattr(preattr);
/*      */     
/*  697 */     PreAttrData preAttrData = PreAttrData.create().addUnid(unid)
/*  698 */       .addProjid(projid)
/*  699 */       .addAttrname(ygzw.getClsqmc())
/*      */       
/*  701 */       .addAttrid(ygzw.getClid())
/*      */       
/*  703 */       .addTaketype("绾歌川鏀跺彇")
/*  704 */       .addIstake("1")
/*      */       
/*  706 */       .addTaketime(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd HH:mm:ss"))
/*  707 */       .addBelongsystem("33040116003")
/*  708 */       .addCreateTime(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd HH:mm:ss"))
/*  709 */       .addSyncStatus(syncStatus)
/*      */       
/*  711 */       .addDataversion(1);
/*      */     
/*  713 */     return preAttrData;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public PreCommFormData getPreCommFormData(YgzwDTO ygzw) throws AppException {
/*  723 */     String projid = ygzw.getProjid();
/*  724 */     String systemid = ygzw.getSystemid();
/*  725 */     String phaseCode = ygzw.getPhaseCode();
/*  726 */     String unid = getUnid(projid);
/*  727 */     String syncStatus = "U";
/*      */ 
/*      */ 
/*      */     
/*  731 */     syncStatus = "I";
/*  732 */     PreCommForm precommform = new PreCommForm();
/*  733 */     precommform.setUnid(unid);
/*  734 */     precommform.setProjid(projid);
/*  735 */     precommform.setFormName(ygzw.getYwbdmc());
/*  736 */     precommform.setFormSort(Long.valueOf(Long.parseLong("1")));
/*  737 */     precommform.setUseUnid(projid);
/*  738 */     precommform.setUseType(phaseCode);
/*  739 */     precommform.setItemValues("11");
/*  740 */     precommform.setBelongsystem("33040116003");
/*  741 */     precommform.setCreateTime(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd HH:mm:ss"));
/*  742 */     precommform.setSyncStatus(syncStatus);
/*  743 */     precommform.setDataversion(Long.valueOf(Long.parseLong("1")));
/*  744 */     precommform.setAreacode("330401");
/*  745 */     ygzw.setPrecommform(precommform);
/*      */     
/*  747 */     PreCommFormData preCommFormData = PreCommFormData.create().addUnid(unid)
/*  748 */       .addProjid(projid)
/*      */       
/*  750 */       .addFormName(ygzw.getYwbdmc())
/*  751 */       .addFormSort(1)
/*  752 */       .addUseUnid(projid)
/*  753 */       .addUseType(phaseCode)
/*  754 */       .addItemValues("11")
/*  755 */       .addBelongsystem("33040116003")
/*  756 */       .addCreateTime(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd HH:mm:ss"))
/*  757 */       .addSyncStatus(syncStatus)
/*  758 */       .addAreacode("330401")
/*  759 */       .addDataversion(1)
/*  760 */       .addXk_lydw("0")
/*  761 */       .addXk_lydwdm("0")
/*  762 */       .addService_deptid("0")
/*  763 */       .addServicecode("0");
/*      */     
/*  765 */     return preCommFormData;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public PreAcceptData getPreAcceptData(YgzwDTO ygzw) throws AppException {
/*  775 */     String projid = ygzw.getProjid();
/*  776 */     String systemid = ygzw.getSystemid();
/*  777 */     String phaseCode = ygzw.getPhaseCode();
/*  778 */     String syncStatus = "U";
/*      */ 
/*      */ 
/*      */     
/*  782 */     syncStatus = "I";
/*  783 */     PreAccept preaccept = new PreAccept();
/*  784 */     preaccept.setProjid(projid);
/*  785 */     preaccept.setAcceptMan((SysUtil.getCacheCurrentUser() == null) ? "admin" : SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/*  786 */     preaccept.setHanderDeptname("鍢夊叴甯傜ぞ浼氫繚闅滀簨鍔′腑蹇?);
/*  787 */     preaccept.setHanderDeptid("001008004008011");
/*  788 */     preaccept.setAreacode("330401");
/*  789 */     preaccept.setAcceptTime(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd HH:mm:ss"));
/*  790 */     preaccept.setPromisevalue("10");
/*  791 */     preaccept.setPromisetype("宸ヤ綔鏃?);
/*  792 */     preaccept.setPromiseEtime(DateUtil.dateToString(DateUtil.addDays(HBUtil.getSysdate(), 10), "yyyy-MM-dd HH:mm:ss"));
/*  793 */     preaccept.setBelongsystem("33040116003");
/*  794 */     preaccept.setCreateTime(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd HH:mm:ss"));
/*  795 */     preaccept.setSyncStatus(syncStatus);
/*  796 */     preaccept.setDataversion(Long.valueOf(Long.parseLong("1")));
/*  797 */     preaccept.setBusType("0");
/*  798 */     ygzw.setPreaccept(preaccept);
/*      */     
/*  800 */     PreAcceptData preAcceptData = PreAcceptData.create()
/*  801 */       .addProjid(projid)
/*  802 */       .addAcceptMan((SysUtil.getCacheCurrentUser() == null) ? "admin" : SysUtil.getCacheCurrentUser().getUser().getOperatorname())
/*  803 */       .addHanderDeptname("鍢夊叴甯傜ぞ浼氫繚闅滀簨鍔′腑蹇?)
/*  804 */       .addHanderDeptid("001008004008011")
/*  805 */       .addAreacode("330104")
/*  806 */       .addAcceptTime(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd HH:mm:ss"))
/*  807 */       .addPromisevalue("10")
/*  808 */       .addPromisetype("宸ヤ綔鏃?)
/*  809 */       .addPromiseEtime(DateUtil.dateToString(DateUtil.addDays(HBUtil.getSysdate(), 10), "yyyy-MM-dd HH:mm:ss"))
/*  810 */       .addBelongsystem("33040116003")
/*  811 */       .addCreateTime(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd HH:mm:ss"))
/*  812 */       .addSyncStatus(syncStatus)
/*  813 */       .addDataversion(1)
/*  814 */       .addService_deptid("0")
/*  815 */       .addServicecode("0")
/*  816 */       .addXk_lydw("0")
/*  817 */       .addXk_lydwdm("0");
/*      */     
/*  819 */     return preAcceptData;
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
/*  836 */     PreFormFileData preFormFileData = PreFormFileData.create();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  851 */     return preFormFileData;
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
/*  862 */     String projid = ygzw.getProjid();
/*  863 */     String systemid = ygzw.getSystemid();
/*  864 */     String phaseCode = ygzw.getPhaseCode();
/*  865 */     String unid = getUnid(projid);
/*      */     
/*  867 */     ygzw.setSyncStatus("I");
/*      */ 
/*      */ 
/*      */     
/*  871 */     String nodeName = ygzw.getBlhj();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  878 */     PreNode prenode = new PreNode();
/*  879 */     prenode.setUnid(unid);
/*  880 */     prenode.setProjid(projid);
/*  881 */     prenode.setAction("鎻愪氦");
/*  882 */     prenode.setNodeName(nodeName);
/*  883 */     prenode.setName((SysUtil.getCacheCurrentUser() == null) ? "admin" : SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/*  884 */     prenode.setOpinion("鍚屾剰");
/*  885 */     prenode.setStartTime(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd HH:mm:ss"));
/*  886 */     prenode.setEndTime(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd HH:mm:ss"));
/*  887 */     prenode.setBelongsystem("33040116003");
/*  888 */     prenode.setCreateTime(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd HH:mm:ss"));
/*  889 */     prenode.setSyncStatus(ygzw.getSyncStatus());
/*  890 */     prenode.setDataversion(Long.valueOf(Long.parseLong("1")));
/*  891 */     prenode.setHanderDeptname("鍢夊叴甯傜ぞ浼氫繚闅滀簨鍔′腑蹇?);
/*  892 */     prenode.setHanderDeptid("001008004008011");
/*  893 */     prenode.setAreacode("330401");
/*  894 */     ygzw.setPrenode(prenode);
/*      */     
/*  896 */     PreNodeData preNodeData = PreNodeData.create()
/*  897 */       .addUnid(unid)
/*  898 */       .addProjid(projid)
/*  899 */       .addAction("鎻愪氦")
/*  900 */       .addNodeName(nodeName)
/*  901 */       .addName((SysUtil.getCacheCurrentUser() == null) ? "admin" : SysUtil.getCacheCurrentUser().getUser().getOperatorname())
/*  902 */       .addHanderDeptname("鍢夊叴甯傜ぞ浼氫繚闅滀簨鍔′腑蹇?)
/*  903 */       .addHanderDeptid("001008004008011")
/*  904 */       .addAreacode("330401")
/*  905 */       .addOpinion("鍚屾剰")
/*  906 */       .addStartTime(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd HH:mm:ss"))
/*  907 */       .addEndTime(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd HH:mm:ss"))
/*      */       
/*  909 */       .addBelongsystem("33040116003")
/*  910 */       .addCreateTime(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd HH:mm:ss"))
/*  911 */       .addSyncStatus(ygzw.getSyncStatus())
/*  912 */       .addDataversion(1)
/*  913 */       .addXk_lydwdm("0")
/*  914 */       .addXk_lydw("0")
/*  915 */       .addService_deptid("0")
/*  916 */       .addServicecode("0");
/*      */     
/*  918 */     return preNodeData;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public PreChargeData getPreChargeData() {
/*  927 */     return PreChargeData.create();
/*      */   }
/*      */   
/*      */   public PreTransactData getPreTransactData(YgzwDTO ygzw) throws AppException {
/*  931 */     String projid = ygzw.getProjid();
/*  932 */     String systemid = ygzw.getSystemid();
/*  933 */     String phaseCode = ygzw.getPhaseCode();
/*  934 */     String syncStatus = "U";
/*  935 */     String transactresult = "";
/*  936 */     String dataversion = "";
/*  937 */     if (ygzw.getDataversion() == null || ygzw.getDataversion().equals("")) {
/*  938 */       dataversion = "1";
/*      */     } else {
/*  940 */       dataversion = ygzw.getDataversion();
/*      */     } 
/*  942 */     if (ygzw.getEae024().equals("1")) {
/*  943 */       transactresult = "浣滃簾鍔炵粨";
/*      */     } else {
/*  945 */       transactresult = "鍔炵粨";
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/*  950 */     syncStatus = "I";
/*  951 */     PreTransact pretransact = new PreTransact();
/*  952 */     pretransact.setProjid(projid);
/*  953 */     pretransact.setTransactUser((SysUtil.getCacheCurrentUser() == null) ? "admin" : SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/*  954 */     pretransact.setTransactTime(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd HH:mm:ss"));
/*      */     
/*  956 */     pretransact.setTransactResult(transactresult);
/*  957 */     pretransact.setTransactDescribe("鍔炵粨");
/*  958 */     pretransact.setResultCode(projid);
/*  959 */     pretransact.setBelongsystem("33040116003");
/*  960 */     pretransact.setCreateTime(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd HH:mm:ss"));
/*  961 */     pretransact.setSyncStatus(syncStatus);
/*  962 */     pretransact.setDataversion(Long.valueOf(Long.parseLong(dataversion)));
/*  963 */     pretransact.setHanderDeptname("鍢夊叴甯傜ぞ浼氫繚闅滀簨鍔′腑蹇?);
/*  964 */     pretransact.setHanderDeptid("001008004008011");
/*  965 */     pretransact.setAreacode("330401");
/*  966 */     ygzw.setPretransact(pretransact);
/*      */     
/*  968 */     PreTransactData preTransactData = PreTransactData.create()
/*  969 */       .addProjid(projid)
/*  970 */       .addTransactUser((SysUtil.getCacheCurrentUser() == null) ? "admin" : SysUtil.getCacheCurrentUser().getUser().getOperatorname())
/*  971 */       .addTransactTime(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd HH:mm:ss"))
/*  972 */       .addTransactResult(transactresult)
/*  973 */       .addTransactDescribe("鍔炵粨")
/*  974 */       .addResultCode(projid)
/*      */       
/*  976 */       .addHanderDeptname("鍢夊叴甯傜ぞ浼氫繚闅滀簨鍔′腑蹇?)
/*  977 */       .addHanderDeptid("001008004008011")
/*  978 */       .addAreacode("330401")
/*  979 */       .addBelongsystem("33040116003")
/*  980 */       .addCreateTime(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd HH:mm:ss"))
/*  981 */       .addSyncStatus(syncStatus)
/*  982 */       .addDataversion(Integer.parseInt(dataversion))
/*  983 */       .addXk_yxqz("0")
/*  984 */       .addXk_yxqzi("0")
/*  985 */       .addXk_xkjgdm("0")
/*  986 */       .addXk_lydwdm("0")
/*  987 */       .addXk_lydw("0")
/*  988 */       .addService_deptid("0")
/*  989 */       .addServicecode("0");
/*      */     
/*  991 */     return preTransactData;
/*      */   }
/*      */   
/*      */   public PreTakeData getPreTakeData(YgzwDTO ygzw) throws AppException {
/*  995 */     String projid = ygzw.getProjid();
/*  996 */     String systemid = ygzw.getSystemid();
/*  997 */     String phaseCode = ygzw.getPhaseCode();
/*  998 */     String syncStatus = "U";
/*  999 */     HBSession sess = HBUtil.getHBSession();
/*      */     
/* 1001 */     String duixiang = "";
/* 1002 */     String lxdh = "";
/* 1003 */     String takecode = "";
/* 1004 */     String takeAddress = "";
/* 1005 */     Ac01 ac01 = null;
/* 1006 */     Ab01 ab01 = null;
/* 1007 */     Ae10 ae10 = null;
/* 1008 */     String flag = "";
/* 1009 */     if (ygzw.getAac001() != null && !ygzw.getAac001().equals("")) {
/* 1010 */       ac01 = (Ac01)sess.createQuery("from Ac01 where aac001 = '" + ygzw.getAac001() + "'").uniqueResult();
/* 1011 */       duixiang = ac01.getAac003();
/* 1012 */       lxdh = ac01.getEac101();
/* 1013 */       takecode = ac01.getAae135();
/* 1014 */       takeAddress = ac01.getAae006();
/* 1015 */     } else if (ygzw.getAaz001() != null && !ygzw.getAaz001().equals("")) {
/* 1016 */       flag = "1";
/* 1017 */       ab01 = (Ab01)sess.createQuery("from Ab01 where aaz001 = '" + ygzw.getAaz001() + "'").uniqueResult();
/* 1018 */       ae10 = (Ae10)sess.createQuery("from Ae10 where aaz001 = '" + ygzw.getAaz001() + "'").uniqueResult();
/* 1019 */       duixiang = ae10.getAab004();
/* 1020 */       lxdh = ae10.getEac101();
/* 1021 */       takecode = ab01.getAab030();
/* 1022 */       takeAddress = ae10.getAae006();
/*      */     } else {
/* 1024 */       throw new AppException("娌℃湁涓讳綋瀵硅薄锛?);
/*      */     } 
/*      */ 
/*      */     
/* 1028 */     String transactresult = "";
/* 1029 */     String dataversion = "";
/* 1030 */     if (ygzw.getDataversion() == null || ygzw.getDataversion().equals("")) {
/* 1031 */       dataversion = "1";
/*      */     } else {
/* 1033 */       dataversion = ygzw.getDataversion();
/*      */     } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1043 */     syncStatus = "I";
/* 1044 */     PreTake pretake = new PreTake();
/* 1045 */     pretake.setProjid(projid);
/* 1046 */     pretake.setTakereceivename(duixiang);
/* 1047 */     pretake.setTakereveicephone(lxdh);
/* 1048 */     pretake.setTaketime(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd HH:mm:ss"));
/* 1049 */     pretake.setTakecode(takecode);
/* 1050 */     pretake.setTakeway("99");
/* 1051 */     pretake.setTakeaddress((takeAddress == null) ? "鏃犲湴鍧€" : takeAddress);
/* 1052 */     pretake.setReceivetime(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd HH:mm:ss"));
/* 1053 */     pretake.setReceiveperson(duixiang);
/* 1054 */     pretake.setSendperson((SysUtil.getCacheCurrentUser() == null) ? "admin" : SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/* 1055 */     pretake.setBelongsystem("33040116003");
/* 1056 */     pretake.setAreacode("330401");
/* 1057 */     pretake.setCreatetime(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd HH:mm:ss"));
/* 1058 */     pretake.setSyncstauts(syncStatus);
/* 1059 */     pretake.setDataversion(Long.valueOf(Long.parseLong(dataversion)));
/* 1060 */     ygzw.setPretake(pretake);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1077 */     PreTakeData reTakeData = PreTakeData.create()
/* 1078 */       .addProjid(projid)
/* 1079 */       .addTakeReceiveName(duixiang)
/* 1080 */       .addTakeReceivePhone(lxdh)
/* 1081 */       .addTakeTime(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd HH:mm:ss"))
/* 1082 */       .addTakeCode(takecode)
/* 1083 */       .addTakeWay("99")
/* 1084 */       .addTakeAddress((takeAddress == null) ? "鏃犲湴鍧€" : takeAddress)
/* 1085 */       .addReceiveTime(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd HH:mm:ss"))
/* 1086 */       .addReceivePerson(duixiang)
/* 1087 */       .addSendPerson((SysUtil.getCacheCurrentUser() == null) ? "admin" : SysUtil.getCacheCurrentUser().getUser().getOperatorname())
/* 1088 */       .addBelongsystem("33040116003")
/* 1089 */       .addAreacode("330401")
/* 1090 */       .addCreateTime(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd HH:mm:ss"))
/* 1091 */       .addSyncStatus(syncStatus)
/* 1092 */       .addDataversion(Integer.parseInt(dataversion))
/* 1093 */       .addXk_lydw("0")
/* 1094 */       .addXk_lydwdm("0")
/* 1095 */       .addService_deptid("0")
/* 1096 */       .addServicecode("0");
/*      */     
/* 1098 */     return reTakeData;
/*      */   }
/*      */   
/*      */   public String shenbao(YgzwDTO ygzw) throws AppException {
/* 1102 */     String flag = "0";
/* 1103 */     ygzw.setSystemid("003");
/* 1104 */     HBSession session = HBUtil.getHBSession();
/*      */     
/* 1106 */     Aa10 aa10_1 = getServiceCode(ygzw.getAaa121());
/*      */     
/* 1108 */     ygzw.setQlsxbm(aa10_1.getAaa105());
/* 1109 */     ygzw.setQlsxmc(aa10_1.getAaa103());
/* 1110 */     Aa10 aa10_2 = getSsOrgcode(aa10_1.getAaa105());
/* 1111 */     ygzw.setSsorgcode(aa10_2.getAaa102());
/* 1112 */     Aa10 aa10_3 = getYwssbm(aa10_1.getAaa105());
/* 1113 */     ygzw.setExtend(aa10_3.getAaa103());
/*      */ 
/*      */ 
/*      */     
/* 1117 */     PrePhaseData prePhaseData = getPrePhaseData(ygzw);
/*      */     
/* 1119 */     PreApasinfoData preApasinfoData = getPreApasinfoData(ygzw);
/*      */     
/* 1121 */     List<PreAttrData> preAttrDatas = new ArrayList<PreAttrData>();
/* 1122 */     List<Aa10> aa10Lst = getAttr(ygzw.getQlsxbm());
/* 1123 */     for (Aa10 aa10 : aa10Lst) {
/* 1124 */       ygzw.setClid(aa10.getAaa102());
/* 1125 */       ygzw.setClsqmc(aa10.getAaa103());
/* 1126 */       preAttrDatas.add(getPreAttrData(ygzw));
/*      */     } 
/*      */ 
/*      */     
/* 1130 */     List<PreCommFormData> preCommFormDatas = new ArrayList<PreCommFormData>();
/* 1131 */     preCommFormDatas.add(getPreCommFormData(ygzw));
/*      */     
/* 1133 */     List<Aa01> aa01List = session.createQuery("from Aa01 where aaa001='YGZWKQ'").list();
/* 1134 */     Aa01 aa01 = aa01List.get(0);
/* 1135 */     if (aa01.getAaa005().equals("1")) {
/* 1136 */       BizResult result = SpApiCaller.shenbao(prePhaseData, preApasinfoData, preAttrDatas, preCommFormDatas);
/*      */       
/* 1138 */       ygzw.setAyg008(result.getValidateResult().getMessage());
/*      */       
/* 1140 */       if (result.getValidateResult().getStatusLevel().equals("Normal") || result.getValidateResult().getStatusLevel().equals("Warning")) {
/* 1141 */         ygzw.setAyg006("鎵ц鎴愬姛");
/* 1142 */         flag = "1";
/*      */       } else {
/* 1144 */         ygzw.setAyg006("鎵ц澶辫触");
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
/*      */     
/* 1167 */     return flag;
/*      */   }
/*      */   
/*      */   public String shouli(YgzwDTO ygzw) throws AppException {
/* 1171 */     String flag = "0";
/* 1172 */     ygzw.setSystemid("003");
/*      */ 
/*      */ 
/*      */     
/* 1176 */     PrePhaseData prePhaseData = getPrePhaseData(ygzw);
/*      */     
/* 1178 */     PreAcceptData preAcceptData = getPreAcceptData(ygzw);
/* 1179 */     List<PreFormFileData> ListPreFormFileData = new ArrayList<PreFormFileData>();
/*      */     
/* 1181 */     PreFormFileData preFormFileData = getPreFormFileData(ygzw);
/* 1182 */     ListPreFormFileData.add(preFormFileData);
/*      */     
/* 1184 */     List<Aa01> aa01List = HBUtil.getHBSession().createQuery("from Aa01 where aaa001='YGZWKQ'").list();
/* 1185 */     Aa01 aa01 = aa01List.get(0);
/* 1186 */     if (aa01.getAaa005().equals("1")) {
/* 1187 */       BizResult result = SpApiCaller.shouli(prePhaseData, preAcceptData, null);
/*      */       
/* 1189 */       if (result.getValidateResult().getStatusLevel().equals("Normal") || result.getValidateResult().getStatusLevel().equals("Warning")) {
/* 1190 */         ygzw.setAyg006("鎵ц鎴愬姛");
/* 1191 */         flag = "1";
/*      */       } else {
/* 1193 */         ygzw.setAyg006("鎵ц澶辫触");
/* 1194 */         flag = "0|" + result.getValidateResult().getMessage();
/*      */       } 
/*      */       
/* 1197 */       ygzw.setAyg008(result.getValidateResult().getMessage());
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
/* 1211 */     return flag;
/*      */   }
/*      */   
/*      */   public String banli(YgzwDTO ygzw) throws AppException {
/* 1215 */     String flag = "0";
/* 1216 */     ygzw.setSystemid("003");
/*      */ 
/*      */ 
/*      */     
/* 1220 */     PrePhaseData prePhaseData = getPrePhaseData(ygzw);
/*      */     
/* 1222 */     PreNodeData preNodeData = getPreNodeData(ygzw);
/*      */     
/* 1224 */     List<PreCommFormData> preCommFormDatas = new ArrayList<PreCommFormData>();
/* 1225 */     preCommFormDatas.add(getPreCommFormData(ygzw));
/*      */     
/* 1227 */     List<PreFormFileData> ListPreFormFileData = new ArrayList<PreFormFileData>();
/* 1228 */     ListPreFormFileData.add(getPreFormFileData(ygzw));
/*      */     
/* 1230 */     List<PreChargeData> ListPreChargeData = new ArrayList<PreChargeData>();
/* 1231 */     ListPreChargeData.add(getPreChargeData());
/*      */     
/* 1233 */     List<Aa01> aa01List = HBUtil.getHBSession().createQuery("from Aa01 where aaa001='YGZWKQ'").list();
/* 1234 */     Aa01 aa01 = aa01List.get(0);
/* 1235 */     if (aa01.getAaa005().equals("1")) {
/* 1236 */       BizResult result = SpApiCaller.banli(prePhaseData, preNodeData, preCommFormDatas, null, null);
/*      */       
/* 1238 */       if (result.getValidateResult().getStatusLevel().equals("Normal") || result.getValidateResult().getStatusLevel().equals("Warning")) {
/* 1239 */         ygzw.setAyg006("鎵ц鎴愬姛");
/* 1240 */         flag = "1";
/*      */       } else {
/* 1242 */         ygzw.setAyg006("鎵ц澶辫触");
/* 1243 */         flag = "0|" + result.getValidateResult().getMessage();
/*      */       } 
/*      */ 
/*      */       
/* 1247 */       ygzw.setAyg008(result.getValidateResult().getMessage());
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
/* 1261 */     return flag;
/*      */   }
/*      */   
/*      */   public String banjie(YgzwDTO ygzw) throws AppException {
/* 1265 */     String flag = "0";
/* 1266 */     ygzw.setSystemid("003");
/*      */ 
/*      */ 
/*      */     
/* 1270 */     PrePhaseData prePhaseData = getPrePhaseData(ygzw);
/*      */     
/* 1272 */     PreTransactData preTransactData = getPreTransactData(ygzw);
/*      */     
/* 1274 */     List<PreCommFormData> preCommFormDatas = new ArrayList<PreCommFormData>();
/* 1275 */     preCommFormDatas.add(getPreCommFormData(ygzw));
/*      */     
/* 1277 */     List<PreFormFileData> ListPreFormFileData = new ArrayList<PreFormFileData>();
/* 1278 */     ListPreFormFileData.add(getPreFormFileData(ygzw));
/*      */     
/* 1280 */     List<PreChargeData> ListPreChargeData = new ArrayList<PreChargeData>();
/* 1281 */     ListPreChargeData.add(getPreChargeData());
/*      */     
/* 1283 */     List<Aa01> aa01List = HBUtil.getHBSession().createQuery("from Aa01 where aaa001='YGZWKQ'").list();
/* 1284 */     Aa01 aa01 = aa01List.get(0);
/* 1285 */     if (aa01.getAaa005().equals("1")) {
/* 1286 */       BizResult result = SpApiCaller.banjie(prePhaseData, preTransactData, preCommFormDatas, null, null);
/*      */       
/* 1288 */       if (result.getValidateResult().getStatusLevel().equals("Normal") || result.getValidateResult().getStatusLevel().equals("Warning")) {
/* 1289 */         ygzw.setAyg006("鎵ц鎴愬姛");
/* 1290 */         flag = "1";
/*      */       } else {
/* 1292 */         ygzw.setAyg006("鎵ц澶辫触");
/* 1293 */         flag = "0|" + result.getValidateResult().getMessage();
/*      */       } 
/*      */ 
/*      */       
/* 1297 */       ygzw.setAyg008(result.getValidateResult().getMessage());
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
/* 1311 */     return flag;
/*      */   }
/*      */ 
/*      */   
/*      */   public String songda(YgzwDTO ygzw) throws AppException {
/* 1316 */     String flag = "0";
/* 1317 */     ygzw.setSystemid("003");
/*      */ 
/*      */ 
/*      */     
/* 1321 */     PrePhaseData prePhaseData = getPrePhaseData(ygzw);
/*      */ 
/*      */ 
/*      */     
/* 1325 */     PreTakeData preTakeData = getPreTakeData(ygzw);
/*      */     
/* 1327 */     List<Aa01> aa01List = HBUtil.getHBSession().createQuery("from Aa01 where aaa001='YGZWKQ'").list();
/* 1328 */     Aa01 aa01 = aa01List.get(0);
/* 1329 */     if (aa01.getAaa005().equals("1")) {
/* 1330 */       BizResult result = SpApiCaller.songda(prePhaseData, preTakeData);
/*      */       
/* 1332 */       if (result.getValidateResult().getStatusLevel().equals("Normal") || result.getValidateResult().getStatusLevel().equals("Warning")) {
/* 1333 */         ygzw.setAyg006("鎵ц鎴愬姛");
/* 1334 */         flag = "1";
/*      */       } else {
/* 1336 */         ygzw.setAyg006("鎵ц澶辫触");
/* 1337 */         flag = "0|" + result.getValidateResult().getMessage();
/*      */       } 
/*      */ 
/*      */       
/* 1341 */       ygzw.setAyg008(result.getValidateResult().getMessage());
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
/* 1355 */     return flag;
/*      */   }
/*      */   
/*      */   public void TongyBack(Long opseno) throws AppException {
/* 1359 */     HBSession session = HBUtil.getHBSession();
/* 1360 */     String ayg005 = "";
/* 1361 */     String projid = "";
/* 1362 */     String dataversion = "";
/*      */     
/* 1364 */     String strx = "select a.ayg005, a.projid, a.aac001, c.functionid, c.functionidname from yg03 a, yg01 b, yg02 c where a.ayg002 = b.ayg002 and a.ayg004 = b.ayg004 and a.functionid = c.functionid  and (a.aac001,a.unid) in (select aac001,max(unid) from yg03 where (aac001,projid) in (select distinct aac001, projid from yg03 where opseno = '" + 
/* 1365 */       opseno + "') group by aac001)";
/* 1366 */     SQLQuery sQLQuery = session.createSQLQuery(strx);
/* 1367 */     if (sQLQuery.list().size() > 0) {
/* 1368 */       for (int i = 0; i < sQLQuery.list().size(); i++) {
/* 1369 */         Object[] obj = sQLQuery.list().get(i);
/* 1370 */         ayg005 = obj[0].toString();
/* 1371 */         projid = obj[1].toString();
/* 1372 */         String strh = "from Yg03 where projid='" + projid + "' and ayg005='鍙楃悊'";
/* 1373 */         Query queryh = session.createQuery(strh);
/* 1374 */         if (queryh.list().size() < 1) {
/* 1375 */           throw new AppException("鍔炰欢ID " + projid + " 杩樻湭鍙楃悊锛屾棤娉曡皟鐢ㄩ槼鍏夋斂鍔″洖閫€锛岃鍏堝彈鐞嗭紒 ");
/*      */         }
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1381 */         String strx1 = "select nvl(max(dataversion),0) from pre_transact where projid='" + projid + "'";
/* 1382 */         SQLQuery sQLQuery1 = session.createSQLQuery(strx1);
/* 1383 */         dataversion = session.createSQLQuery(strx1).list().get(0).toString();
/*      */         
/* 1385 */         dataversion = String.valueOf(Integer.valueOf(dataversion).intValue() + 1);
/* 1386 */         YgzwDTO ygzw = new YgzwDTO();
/* 1387 */         ygzw.setAac001(obj[2].toString());
/* 1388 */         ygzw.setFunctionid(obj[3].toString());
/* 1389 */         ygzw.setSyncStatus("I");
/* 1390 */         ygzw.setSystemid("003");
/* 1391 */         ygzw.setFromdata("0");
/* 1392 */         ygzw.setEae024("1");
/* 1393 */         ygzw.setDataversion(dataversion);
/* 1394 */         ygzw.setProjid(projid);
/* 1395 */         ygzw.setPhaseCode("04");
/* 1396 */         ygzw.setBlhj("鍔炵粨");
/* 1397 */         ygzw.setYwbdmc(obj[4].toString());
/* 1398 */         banjie(ygzw);
/*      */         
/* 1400 */         if (ygzw.getPrephase() != null) {
/* 1401 */           PrePhase prephase = ygzw.getPrephase();
/* 1402 */           session.save(prephase);
/* 1403 */           session.flush();
/*      */         } 
/* 1405 */         if (ygzw.getPreApasinfo() != null) {
/* 1406 */           PreApasinfo preApasinfo = ygzw.getPreApasinfo();
/* 1407 */           session.save(preApasinfo);
/* 1408 */           session.flush();
/*      */         } 
/* 1410 */         if (ygzw.getPreaccept() != null) {
/* 1411 */           PreAccept preaccept = ygzw.getPreaccept();
/* 1412 */           session.save(preaccept);
/* 1413 */           session.flush();
/*      */         } 
/* 1415 */         if (ygzw.getPreattr() != null) {
/* 1416 */           PreAttr preattr = ygzw.getPreattr();
/* 1417 */           session.save(preattr);
/* 1418 */           session.flush();
/*      */         } 
/* 1420 */         if (ygzw.getPrecommform() != null) {
/* 1421 */           PreCommForm precommform = ygzw.getPrecommform();
/* 1422 */           session.save(precommform);
/* 1423 */           session.flush();
/*      */         } 
/* 1425 */         if (ygzw.getPrenode() != null) {
/* 1426 */           PreNode prenode = ygzw.getPrenode();
/* 1427 */           session.save(prenode);
/* 1428 */           session.flush();
/*      */         } 
/* 1430 */         if (ygzw.getPretransact() != null) {
/* 1431 */           PreTransact pretransact = ygzw.getPretransact();
/* 1432 */           session.save(pretransact);
/* 1433 */           session.flush();
/*      */         }
/*      */       
/*      */       } 
/*      */     } else {
/*      */       
/* 1439 */       throw new AppException("YG03娌℃湁瀵?" + opseno + " 鐨勭敤鍔炰欢娴佺▼锛屾棤娉曡皟鐢ㄩ槼鍏夋斂鍔″洖閫€锛?");
/*      */     } 
/*      */     
/*      */     try {
/* 1443 */       CallableStatement proc = session.connection().prepareCall(
/* 1444 */           "{call personcalculate.p_tongybackyg03}");
/* 1445 */       proc.execute();
/* 1446 */     } catch (Exception e) {
/* 1447 */       throw new AppException("yg03娓呴櫎鏈夎", e);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public String getProjId() {
/* 1453 */     JSONObject jsonObjectbase = new JSONObject();
/* 1454 */     JSONObject jsonObjectdata = new JSONObject();
/* 1455 */     JSONObject jsonObject2 = new JSONObject();
/*      */ 
/*      */ 
/*      */     
/*      */     try {
/* 1460 */       jsonObjectbase.put("appKey", "tybjbm");
/* 1461 */       jsonObjectbase.put("appSecret", "tybjbm");
/* 1462 */       jsonObjectbase.put("qname", "Bmsbxt.hqbm");
/* 1463 */       jsonObjectdata.put("deptId", "001008001024002");
/* 1464 */       jsonObjectdata.put("applyName", "闄堜附");
/* 1465 */       jsonObjectdata.put("applyFrom", "0");
/* 1466 */       jsonObjectdata.put("belongSystem", "33010116002");
/* 1467 */       jsonObjectdata.put("areaCode", "330483");
/* 1468 */       jsonObjectdata.put("serviceCodeId", "10-01002-000");
/* 1469 */       jsonObjectdata.put("applyCardNumber", "412821197210057247");
/* 1470 */       jsonObjectdata.put("applyCardType", "31");
/* 1471 */       jsonObjectdata.put("busType", "0");
/* 1472 */       jsonObject2.put("base", jsonObjectbase);
/* 1473 */       jsonObject2.put("data", jsonObjectdata);
/* 1474 */     } catch (JSONException e) {
/*      */       
/* 1476 */       e.printStackTrace();
/*      */     } 
/*      */     
/* 1479 */     System.out.println(jsonObject2);
/* 1480 */     String url = "http://10.80.79.16:8888/services/tybm/uncode/tybmjk";
/* 1481 */     String data = getJsonData(jsonObject2, url);
/* 1482 */     JSONObject jsonObject1 = JSONObject.fromObject(data);
/* 1483 */     System.out.println(jsonObject1);
/* 1484 */     String projId = JSONObject.fromObject(jsonObject1.getString("data")).getString("projId");
/* 1485 */     System.out.println(projId);
/* 1486 */     System.out.println(data);
/* 1487 */     return projId;
/*      */   }
/*      */ 
/*      */   
/*      */   public static String getJsonData(JSONObject jsonParam, String urls) {
/* 1492 */     StringBuffer sb = new StringBuffer();
/* 1493 */     HttpURLConnection conn = null;
/*      */     
/*      */     try {
/* 1496 */       URL url = new URL(urls);
/*      */       
/* 1498 */       conn = (HttpURLConnection)url.openConnection();
/*      */       
/* 1500 */       conn.setDoInput(true);
/*      */       
/* 1502 */       conn.setDoOutput(true);
/*      */       
/* 1504 */       conn.setRequestMethod("POST");
/*      */       
/* 1506 */       conn.setUseCaches(false);
/*      */       
/* 1508 */       conn.setRequestProperty("Connection", "Keep-Alive");
/*      */       
/* 1510 */       conn.setRequestProperty("Charset", "UTF-8");
/*      */       
/* 1512 */       byte[] data = jsonParam.toString().getBytes("UTF-8");
/*      */       
/* 1514 */       conn.setRequestProperty("Content-Length", 
/* 1515 */           String.valueOf(data.length));
/*      */       
/* 1517 */       conn.setRequestProperty("Content-Type", "application/json");
/*      */       
/* 1519 */       conn.connect();
/* 1520 */       OutputStream out = conn.getOutputStream();
/*      */       
/* 1522 */       out.write(jsonParam.toString().getBytes("UTF-8"));
/* 1523 */       out.flush();
/* 1524 */       out.close();
/* 1525 */       System.out.println(conn.getResponseCode());
/*      */       
/* 1527 */       if (200 == conn.getResponseCode()) {
/* 1528 */         System.out.println("杩炴帴鎴愬姛");
/*      */         
/* 1530 */         InputStream in = conn.getInputStream();
/*      */         try {
/* 1532 */           String readLine = new String();
/* 1533 */           BufferedReader responseReader = new BufferedReader(
/* 1534 */               new InputStreamReader(in, "gbk"));
/* 1535 */           while ((readLine = responseReader.readLine()) != null) {
/* 1536 */             sb.append(readLine).append("\n");
/*      */           }
/* 1538 */           responseReader.close();
/* 1539 */           in.close();
/*      */         }
/* 1541 */         catch (Exception e1) {
/* 1542 */           e1.printStackTrace();
/* 1543 */           in.close();
/*      */         } 
/*      */       } else {
/* 1546 */         System.out.println("error++");
/*      */       } 
/* 1548 */     } catch (Exception e) {
/* 1549 */       System.out.println(e);
/*      */     } finally {
/* 1551 */       conn.disconnect();
/*      */     } 
/* 1553 */     return sb.toString();
/*      */   }
/*      */ 
/*      */   
/*      */   public void update(Long yg001, String projid) throws AppException {
/* 1558 */     HBSession session = HBUtil.getHBSession();
/* 1559 */     List<Ygsj> YgsjList = session.createQuery("from Ygsj where yg001='" + yg001 + "'").list();
/* 1560 */     if (YgsjList.size() > 0) {
/* 1561 */       Ygsj ygsj = YgsjList.get(0);
/* 1562 */       ygsj.setProjid(projid);
/* 1563 */       session.update(ygsj);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static void main(String[] args) throws AppException {}
/*      */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\ygzwutil\bs\YgzwUtilNew.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
