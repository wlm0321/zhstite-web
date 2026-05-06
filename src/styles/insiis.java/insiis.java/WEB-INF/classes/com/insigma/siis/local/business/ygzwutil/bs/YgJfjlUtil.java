/*      */ package WEB.com.insigma.siis.local.business.ygzwutil.bs;
/*      */ 
/*      */ import com.insigma.odin.framework.AppException;
/*      */ import com.insigma.odin.framework.persistence.HBSession;
/*      */ import com.insigma.odin.framework.persistence.HBUtil;
/*      */ import com.insigma.odin.framework.sys.oplog.OpLogManager;
/*      */ import com.insigma.siis.local.business.common.entity.Aa10;
/*      */ import com.insigma.siis.local.business.common.entity.Ac01;
/*      */ import com.insigma.siis.local.business.ygzwutil.bs.YgJfDTO;
/*      */ import com.insigma.siis.local.business.ygzwutil.bs.YgzwUtil;
/*      */ import com.insigma.siis.local.business.ygzwutil.entity.JfjlAccept;
/*      */ import com.insigma.siis.local.business.ygzwutil.entity.JfjlAttr;
/*      */ import com.insigma.siis.local.business.ygzwutil.entity.JfjlCommForm;
/*      */ import com.insigma.siis.local.business.ygzwutil.entity.JfjlFormFile;
/*      */ import com.insigma.siis.local.business.ygzwutil.entity.JfjlJdxx;
/*      */ import com.insigma.siis.local.business.ygzwutil.entity.JfjlNode;
/*      */ import com.insigma.siis.local.business.ygzwutil.entity.JfjlSqxx;
/*      */ import com.insigma.siis.local.business.ygzwutil.entity.JfjlZxqk;
/*      */ import com.insigma.siis.local.business.ygzwutil.entity.Yg03;
/*      */ import com.insigma.siis.local.business.ygzwutil.entity.Yg91;
/*      */ import com.insigma.siis.local.util.DateUtil;
/*      */ import com.lbs.leaf.cp.util.SysUtil;
/*      */ import java.sql.CallableStatement;
/*      */ import java.util.ArrayList;
/*      */ import java.util.List;
/*      */ import org.hibernate.Query;
/*      */ import org.hibernate.SQLQuery;
/*      */ import org.hibernate.Session;
/*      */ import org.hibernate.SessionFactory;
/*      */ import org.hibernate.Transaction;
/*      */ import org.hibernate.cfg.Configuration;
/*      */ import org.hibernate.classic.Session;
/*      */ import soa.report.domain.biz.jfjl.JfjlAcceptData;
/*      */ import soa.report.domain.biz.jfjl.JfjlAttrData;
/*      */ import soa.report.domain.biz.jfjl.JfjlCommFormData;
/*      */ import soa.report.domain.biz.jfjl.JfjlFormFileData;
/*      */ import soa.report.domain.biz.jfjl.JfjlJdxxData;
/*      */ import soa.report.domain.biz.jfjl.JfjlNodeData;
/*      */ import soa.report.domain.biz.jfjl.JfjlSqxxData;
/*      */ import soa.report.domain.biz.jfjl.JfjlZxqkData;
/*      */ import soa.report.domain.result.BizResult;
/*      */ import soa.report.sdk.api.JfApiCaller;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class YgJfjlUtil
/*      */ {
/*      */   public String ygzwjftrade(YgJfDTO ygjfdto) throws Exception, AppException {
/*   82 */     HBSession session = HBUtil.getHBSession();
/*      */     
/*   84 */     String ayg004 = "";
/*   85 */     String ayg002 = "";
/*   86 */     String ayg003 = "";
/*   87 */     String ayg002x = "";
/*   88 */     String ayg003x = "";
/*   89 */     String ayg004x = "";
/*   90 */     String ayg003_max = "";
/*      */     
/*   92 */     String sync_status = "";
/*   93 */     String ret = "";
/*      */ 
/*      */     
/*   96 */     String strx = "select a.ayg002,a.ayg004,b.ayg003,functionidname  from yg02 a,yg01 b where a.ayg002=b.ayg002 and a.ayg004=b.ayg004 and  a.functionid='" + ygjfdto.getFunctionid() + "'";
/*   97 */     SQLQuery sQLQuery = session.createSQLQuery(strx);
/*   98 */     if (sQLQuery.list().size() > 0) {
/*      */       
/*  100 */       Object[] yg02obj = sQLQuery.list().get(0);
/*  101 */       ayg002 = yg02obj[0].toString();
/*  102 */       ayg004 = yg02obj[1].toString();
/*  103 */       ayg003 = yg02obj[2].toString();
/*  104 */       ygjfdto.setYwbdmc(yg02obj[3].toString());
/*  105 */       ygjfdto.setAyg002(ayg002);
/*  106 */       String sql = "select max(ayg003) from yg01 where ayg002='" + ayg002 + "'";
/*  107 */       SQLQuery sQLQuery1 = session.createSQLQuery(sql);
/*  108 */       ayg003_max = sQLQuery1.list().get(0).toString();
/*      */       
/*  110 */       if (!ygjfdto.getPhaseCode().equals(ayg004)) {
/*  111 */         throw new AppException("鍔炰欢娴佺▼鍑洪敊锛岃纭鍙傛暟琛紒");
/*      */       }
/*      */     } else {
/*      */       
/*  115 */       throw new AppException("鎵句笉鍒扮浉搴旂殑functionid锛? + ygjfdto.getFunctionid());
/*      */     } 
/*      */     
/*  118 */     if (ayg002 != "") {
/*      */ 
/*      */       
/*  121 */       String strx1 = " select a.ayg002,ayg003,a.ayg004 from yg03 a, yg01 b   where a.ayg002 = b.ayg002     and a.aac001 = '" + 
/*  122 */         ygjfdto.getAac001() + "' and a.ayg002='" + ayg002 + "' " + 
/*  123 */         " and a.ayg004 =b.ayg004 and not exists (select 1 from yg03 where aac001=a.aac001 and unid>a.unid ) group by a.ayg002,ayg003,a.ayg004";
/*      */ 
/*      */ 
/*      */       
/*  127 */       SQLQuery sQLQuery1 = session.createSQLQuery(strx1);
/*  128 */       if (sQLQuery1.list().size() > 0) {
/*      */ 
/*      */         
/*  131 */         Object[] obj = sQLQuery1.list().get(0);
/*      */         
/*  133 */         ayg002x = obj[0].toString();
/*  134 */         ayg003x = obj[1].toString();
/*  135 */         ayg004x = obj[2].toString();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  155 */         if (ayg003_max.equals("4")) {
/*  156 */           if (ayg004x.equals("01")) {
/*  157 */             if (!ayg004.equals("02")) {
/*  158 */               throw new AppException("涓嬩竴涓簨椤归『搴忎负 鍙楃悊 锛?);
/*      */             }
/*  160 */           } else if (ayg004x.equals("02")) {
/*  161 */             if (!ayg004.equals("03") && !ayg004.equals("04")) {
/*  162 */               throw new AppException("涓嬩竴涓簨椤归『搴忎负 鍔炵悊 鎴?鍔炵粨 锛?);
/*      */             }
/*  164 */           } else if (ayg004x.equals("03")) {
/*  165 */             if (!ayg004.equals("04")) {
/*  166 */               throw new AppException("涓嬩竴涓簨椤归『搴忎负 鍔炵粨 锛?);
/*      */             }
/*  168 */           } else if (ayg004x.equals("04")) {
/*  169 */             if (!ayg004.equals("01")) {
/*  170 */               throw new AppException("涓嬩竴涓簨椤归『搴忎负 鐢宠 鎴?鍔炵粨 锛?);
/*      */             }
/*      */           } else {
/*  173 */             throw new AppException("浜嬮」椤哄簭鍒ゆ柇鏈夎锛岃鑱旂郴绠＄悊鍛橈紒");
/*      */           } 
/*  175 */         } else if (ayg003_max.equals("5")) {
/*  176 */           if (ayg004x.equals("01")) {
/*  177 */             if (!ayg004.equals("02")) {
/*  178 */               throw new AppException("涓嬩竴涓簨椤归『搴忎负 鍙楃悊 锛?);
/*      */             }
/*  180 */           } else if (ayg004x.equals("02")) {
/*  181 */             if (!ayg004.equals("03") && !ayg004.equals("04")) {
/*  182 */               throw new AppException("涓嬩竴涓簨椤归『搴忎负 鍔炵悊 鎴?鍔炵粨 锛?);
/*      */             }
/*  184 */           } else if (ayg004x.equals("03")) {
/*  185 */             if (!ayg004.equals("04")) {
/*  186 */               throw new AppException("涓嬩竴涓簨椤归『搴忎负 鍔炵粨 锛?);
/*      */             }
/*  188 */           } else if (ayg004x.equals("04")) {
/*  189 */             if (!ayg004.equals("05")) {
/*  190 */               throw new AppException("涓嬩竴涓簨椤归『搴忎负 鎵ц 锛?);
/*      */             }
/*  192 */           } else if (ayg004x.equals("05")) {
/*  193 */             if (!ayg004.equals("01")) {
/*  194 */               throw new AppException("涓嬩竴涓簨椤归『搴忎负 鐢宠 鎴?鎵ц 锛?);
/*      */             }
/*      */           } else {
/*  197 */             throw new AppException("浜嬮」椤哄簭鍒ゆ柇鏈夎锛岃鑱旂郴绠＄悊鍛橈紒");
/*      */           } 
/*      */         } else {
/*  200 */           throw new AppException("浜嬮」鎺у埗鏈夎锛岃鑱旂郴绠＄悊鍛橈紒");
/*      */         }
/*      */       
/*  203 */       } else if (!ygjfdto.getPhaseCode().equals("01")) {
/*  204 */         throw new AppException("璇峰厛鍔炵悊鐢虫姤锛?);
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
/*  218 */       sync_status = "I";
/*      */       
/*  220 */       ygjfdto.setSyncStatus(sync_status);
/*  221 */       ret = ygzwjftradesend(ygjfdto);
/*      */     } 
/*  223 */     return ret;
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
/*      */   public String ygzwjftradesend(YgJfDTO ygjfdto) throws Exception, AppException {
/*  240 */     Session session = null;
/*  241 */     Configuration config = (new Configuration()).configure();
/*  242 */     SessionFactory sessionFactory = config.buildSessionFactory();
/*  243 */     Session session1 = sessionFactory.openSession();
/*  244 */     Transaction trans = session1.beginTransaction();
/*      */ 
/*      */     
/*  247 */     String uid = "";
/*  248 */     String ayg005 = "";
/*  249 */     String ayg006 = "";
/*  250 */     String strx = "select projid from yg03 a where aac001='" + ygjfdto.getAac001() + "' " + 
/*  251 */       " and not exists (select 1 from yg03 where aac001=a.aac001 and unid>a.unid )";
/*  252 */     SQLQuery sQLQuery = session1.createSQLQuery(strx);
/*  253 */     if (sQLQuery.list().size() > 0)
/*      */     {
/*      */       
/*  256 */       ygjfdto.setProjid(sQLQuery.list().get(0).toString());
/*      */     }
/*      */     
/*  259 */     if (ygjfdto.getPhaseCode().equals("01")) {
/*      */ 
/*      */       
/*  262 */       ygjfdto.setProjid(getProjid(ygjfdto.getFromdata()));
/*  263 */       shenbao(ygjfdto);
/*  264 */       ayg005 = "鐢虫姤";
/*      */     } 
/*      */     
/*  267 */     if (ygjfdto.getPhaseCode().equals("02")) {
/*      */       
/*  269 */       shouli(ygjfdto);
/*  270 */       ayg005 = "鍙楃悊";
/*      */     } 
/*      */     
/*  273 */     if (ygjfdto.getPhaseCode().equals("03")) {
/*      */       
/*  275 */       banli(ygjfdto);
/*  276 */       ayg005 = "鍔炵悊";
/*      */     } 
/*      */     
/*  279 */     if (ygjfdto.getPhaseCode().equals("04")) {
/*      */       
/*  281 */       banjie(ygjfdto);
/*  282 */       ayg005 = "鍔炵粨";
/*      */     } 
/*      */ 
/*      */     
/*  286 */     if (ygjfdto.getPhaseCode().equals("05")) {
/*      */       
/*  288 */       zhixing(ygjfdto);
/*  289 */       ayg005 = "鎵ц鎯呭喌";
/*      */     } 
/*      */     
/*  292 */     uid = getUnid(ygjfdto.getProjid());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  303 */     if (ygjfdto.getJfjlFormFile() != null) {
/*  304 */       JfjlFormFile jfjlFormFile = ygjfdto.getJfjlFormFile();
/*  305 */       session1.save(jfjlFormFile);
/*      */     } 
/*      */     
/*  308 */     if (ygjfdto.getJfjlCommForm() != null) {
/*  309 */       JfjlCommForm jfjlCommForm = ygjfdto.getJfjlCommForm();
/*  310 */       session1.save(jfjlCommForm);
/*      */     } 
/*      */     
/*  313 */     if (ygjfdto.getJfjlSqxx() != null) {
/*  314 */       JfjlSqxx jfjlSqxx = ygjfdto.getJfjlSqxx();
/*  315 */       session1.save(jfjlSqxx);
/*      */     } 
/*      */     
/*  318 */     if (ygjfdto.getJfjlAttr() != null) {
/*  319 */       JfjlAttr jfjlAttr = ygjfdto.getJfjlAttr();
/*  320 */       session1.save(jfjlAttr);
/*      */     } 
/*      */     
/*  323 */     if (ygjfdto.getJfjlAccept() != null) {
/*  324 */       JfjlAccept jfjlAccept = ygjfdto.getJfjlAccept();
/*  325 */       session1.save(jfjlAccept);
/*      */     } 
/*      */     
/*  328 */     if (ygjfdto.getJfjlNode() != null) {
/*  329 */       JfjlNode jfjlNode = ygjfdto.getJfjlNode();
/*  330 */       session1.save(jfjlNode);
/*      */     } 
/*      */     
/*  333 */     if (ygjfdto.getJfjlJdxx() != null) {
/*  334 */       JfjlJdxx jfjlJdxx = ygjfdto.getJfjlJdxx();
/*  335 */       session1.save(jfjlJdxx);
/*      */     } 
/*      */     
/*  338 */     if (ygjfdto.getJfjlZxqk() != null) {
/*  339 */       JfjlZxqk jfjlzxqk = ygjfdto.getJfjlZxqk();
/*  340 */       session1.save(jfjlzxqk);
/*      */     } 
/*      */ 
/*      */     
/*  344 */     if (ygjfdto.getPhaseCode().equals("04")) {
/*      */       
/*  346 */       Yg91 yg91 = new Yg91();
/*  347 */       yg91.setAac001(ygjfdto.getAac001());
/*  348 */       yg91.setAyg002(ygjfdto.getAyg002());
/*  349 */       yg91.setAyg004(ygjfdto.getPhaseCode());
/*  350 */       yg91.setAyg009(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd HH:mm:ss"));
/*  351 */       yg91.setProjid(ygjfdto.getProjid());
/*  352 */       yg91.setTotle(ygjfdto.getApplyAmount());
/*  353 */       yg91.setZfaae135(ygjfdto.getZfaae135());
/*  354 */       yg91.setZfperson(ygjfdto.getZfperson());
/*  355 */       yg91.setAae100("1");
/*  356 */       session1.save(yg91);
/*      */     } 
/*      */ 
/*      */     
/*  360 */     if (ygjfdto.getPhaseCode().equals("05")) {
/*      */       
/*  362 */       List<Yg91> yg91List = session1.createQuery("from Yg91 where ayg002='" + ygjfdto.getAyg002() + "' and ayg004='04' and aae100='1' and aac001='" + ygjfdto.getAac001() + "'").list();
/*  363 */       Yg91 yg91 = yg91List.get(0);
/*  364 */       yg91.setAyg004("05");
/*  365 */       session1.update(yg91);
/*      */     } 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  371 */     Yg03 yg03 = new Yg03();
/*  372 */     yg03.setUnid(uid);
/*  373 */     yg03.setProjid(ygjfdto.getProjid());
/*  374 */     yg03.setAac001(ygjfdto.getAac001());
/*  375 */     yg03.setFunctionid(ygjfdto.getFunctionid());
/*  376 */     yg03.setAyg002(ygjfdto.getAyg002());
/*  377 */     yg03.setAyg004(ygjfdto.getPhaseCode());
/*  378 */     yg03.setAyg005(ayg005);
/*  379 */     yg03.setAyg006(ygjfdto.getAyg006());
/*  380 */     yg03.setPrseno(Long.valueOf(Long.parseLong(HBUtil.getSequence("SB_PRSENO"))));
/*  381 */     yg03.setAyg008(ygjfdto.getAyg008());
/*  382 */     yg03.setAyg009(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd HH:mm:ss"));
/*  383 */     yg03.setOpseno(Long.valueOf(OpLogManager.getOpseno()));
/*  384 */     session1.save(yg03);
/*      */ 
/*      */     
/*  387 */     trans.commit();
/*  388 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getProjid(String dataFrom) throws AppException {
/*  396 */     String projid = "33040116" + DateUtil.dateToString(HBUtil.getSysdate(), "yyMMdd") + dataFrom + String.format("%06d", new Object[] { Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_PROJID"))) });
/*  397 */     return projid;
/*      */   }
/*      */   
/*      */   public String getUnid(String projid) throws AppException {
/*  401 */     String uid = HBUtil.getSequence("SQ_UNID");
/*  402 */     String unid = String.format("%05d", new Object[] { Long.valueOf(Long.parseLong(uid)) });
/*  403 */     unid = String.valueOf(projid) + unid;
/*  404 */     return unid;
/*      */   }
/*      */   
/*      */   public Aa10 getYwssbm(String aaa121) throws AppException {
/*  408 */     HBSession sess = HBUtil.getHBSession();
/*  409 */     Query query = sess.createQuery("from Aa10 where aaa100 = 'YWSSBM' and aaa105 = '" + aaa121 + "'");
/*  410 */     if (query.list().size() == 1) {
/*  411 */       Aa10 aa10 = query.list().get(0);
/*  412 */       return aa10;
/*      */     } 
/*  414 */     throw new AppException("鏁版嵁瀛楀吀杩斿洖闆舵潯鎴栧鏉★紝璇锋牳瀹烇紒");
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Aa10 getServiceCode(String aaa121) throws AppException {
/*  421 */     HBSession sess = HBUtil.getHBSession();
/*  422 */     Query query = sess.createQuery("from Aa10 where aaa100 = 'QLSXBM' and aaa102 = '" + aaa121 + "'");
/*  423 */     if (query.list().size() == 1) {
/*  424 */       Aa10 aa10 = query.list().get(0);
/*  425 */       return aa10;
/*      */     } 
/*  427 */     throw new AppException("鏁版嵁瀛楀吀杩斿洖闆舵潯鎴栧鏉★紝璇锋牳瀹烇紒");
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Aa10 getSsOrgcode(String aaa121) throws AppException {
/*  434 */     HBSession sess = HBUtil.getHBSession();
/*  435 */     Query query = sess.createQuery("from Aa10 where aaa100 = 'SSORGCODE' and aaa105 = '" + aaa121 + "'");
/*  436 */     if (query.list().size() == 1) {
/*  437 */       Aa10 aa10 = query.list().get(0);
/*  438 */       return aa10;
/*      */     } 
/*  440 */     throw new AppException("鏁版嵁瀛楀吀杩斿洖闆舵潯鎴栧鏉★紝璇锋牳瀹烇紒");
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public List<Aa10> getAttr(String serviceCode) throws AppException {
/*  446 */     HBSession sess = HBUtil.getHBSession();
/*  447 */     List<Aa10> aa10Lst = sess.createQuery("from Aa10 where aaa100 = 'QLCLBM' and aaa105 = '" + serviceCode + "'").list();
/*  448 */     return aa10Lst;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public JfjlFormFileData getJfjlFormFileData(YgJfDTO ygjfdto) throws AppException {
/*  455 */     String projid = ygjfdto.getProjid();
/*  456 */     String unid = getUnid(projid);
/*  457 */     String phaseCode = ygjfdto.getPhaseCode();
/*      */ 
/*      */     
/*  460 */     JfjlFormFile jfjlFormFile = new JfjlFormFile();
/*  461 */     jfjlFormFile.setUnid(unid);
/*  462 */     jfjlFormFile.setProjid(projid);
/*  463 */     jfjlFormFile.setBelongto(projid);
/*  464 */     jfjlFormFile.setType(phaseCode);
/*  465 */     jfjlFormFile.setName("鐢宠鍗?);
/*  466 */     jfjlFormFile.setFilepath("/201406/鐢虫姤鍙?闄勪欢鍞竴鏍囪瘑.鍚庣紑");
/*      */ 
/*      */     
/*  469 */     jfjlFormFile.setBelongsystem("33040116003");
/*  470 */     jfjlFormFile.setExtend(ygjfdto.getExtend());
/*  471 */     jfjlFormFile.setCreateTime(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd HH:mm:ss"));
/*  472 */     jfjlFormFile.setSyncStatus("I");
/*      */     
/*  474 */     jfjlFormFile.setDataversion(Long.valueOf(Long.parseLong("1")));
/*      */     
/*  476 */     ygjfdto.setJfjlFormFile(jfjlFormFile);
/*      */     
/*  478 */     HBSession sess = HBUtil.getHBSession();
/*  479 */     JfjlFormFileData jfjlFormFileData = JfjlFormFileData.create()
/*  480 */       .addUnid(unid)
/*  481 */       .addProjid(projid)
/*  482 */       .addBelongto(projid)
/*  483 */       .addType(phaseCode)
/*  484 */       .addName("鐢宠鍗?)
/*  485 */       .addFilepath("/201406/鐢虫姤鍙?闄勪欢鍞竴鏍囪瘑.鍚庣紑")
/*      */ 
/*      */       
/*  488 */       .addBelongsystem("33040116003")
/*  489 */       .addExtend(ygjfdto.getExtend())
/*  490 */       .addCreateTime(HBUtil.getSysdate())
/*  491 */       .addSyncStatus("I")
/*      */       
/*  493 */       .addDataversion(1L);
/*      */ 
/*      */     
/*  496 */     return jfjlFormFileData;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public JfjlCommFormData getJfjlCommFormData(YgJfDTO ygjfdto) throws AppException {
/*  503 */     String projid = ygjfdto.getProjid();
/*  504 */     String unid = getUnid(projid);
/*  505 */     String phaseCode = ygjfdto.getPhaseCode();
/*      */     
/*  507 */     HBSession sess = HBUtil.getHBSession();
/*  508 */     JfjlCommForm jfjlCommForm = new JfjlCommForm();
/*  509 */     jfjlCommForm.setUnid(unid);
/*  510 */     jfjlCommForm.setProjid(projid);
/*  511 */     jfjlCommForm.setFormName(ygjfdto.getYwbdmc());
/*      */     
/*  513 */     jfjlCommForm.setFormSort(Long.valueOf(Long.parseLong("1")));
/*  514 */     jfjlCommForm.setUseUnid(projid);
/*  515 */     jfjlCommForm.setUseType(phaseCode);
/*  516 */     jfjlCommForm.setItemValues("11");
/*      */     
/*  518 */     jfjlCommForm.setBelongsystem("33040116003");
/*  519 */     jfjlCommForm.setExtend(ygjfdto.getExtend());
/*  520 */     jfjlCommForm.setCreateTime(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd HH:mm:ss"));
/*  521 */     jfjlCommForm.setSyncStatus("I");
/*      */     
/*  523 */     jfjlCommForm.setDataversion(Long.valueOf(Long.parseLong("1")));
/*      */     
/*  525 */     ygjfdto.setJfjlCommForm(jfjlCommForm);
/*      */     
/*  527 */     JfjlCommFormData jfjlCommFormData = JfjlCommFormData.create()
/*  528 */       .addUnid(unid)
/*  529 */       .addProjid(projid)
/*  530 */       .addFormName(ygjfdto.getYwbdmc())
/*      */       
/*  532 */       .addFormSort(1)
/*  533 */       .addUseUnid(projid)
/*  534 */       .addUseType(phaseCode)
/*  535 */       .addItemValues("11")
/*      */       
/*  537 */       .addBelongsystem("33040116003")
/*  538 */       .addExtend(ygjfdto.getExtend())
/*  539 */       .addCreateTime(HBUtil.getSysdate())
/*  540 */       .addSyncStatus("I")
/*      */       
/*  542 */       .addDataversion(1L);
/*      */ 
/*      */ 
/*      */     
/*  546 */     return jfjlCommFormData;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public JfjlSqxxData getJfjlSqxxData(YgJfDTO ygjfdto) throws AppException {
/*  553 */     HBSession sess = HBUtil.getHBSession();
/*  554 */     Ac01 ac01 = (Ac01)sess.createQuery("from Ac01 where aac001 = '" + ygjfdto.getAac001() + "'").uniqueResult();
/*  555 */     ygjfdto.setApplyReason("鍏充簬" + ac01.getAac003() + "鐨? + ygjfdto.getQlsxmc());
/*      */     
/*  557 */     JfjlSqxx jfjlsqxx = new JfjlSqxx();
/*  558 */     jfjlsqxx.setProjid(ygjfdto.getProjid());
/*  559 */     jfjlsqxx.setProjpwd("123456");
/*  560 */     jfjlsqxx.setServicecode(ygjfdto.getQlsxbm());
/*  561 */     jfjlsqxx.setServiceversion(Long.valueOf(Long.parseLong((new YgzwUtil()).getServiceversion(ygjfdto.getAaa121()))));
/*  562 */     jfjlsqxx.setServicename(ygjfdto.getQlsxmc());
/*  563 */     jfjlsqxx.setProjectname("鍏充簬" + ac01.getAac003() + "鐨? + ygjfdto.getQlsxmc());
/*  564 */     jfjlsqxx.setApplyname(ac01.getAac003());
/*  565 */     jfjlsqxx.setApplyCardtype("韬唤璇?);
/*  566 */     jfjlsqxx.setApplyCardnumber(ac01.getAae135());
/*  567 */     jfjlsqxx.setContactman(ac01.getAac003());
/*  568 */     jfjlsqxx.setContactmanCardtype("韬唤璇?);
/*  569 */     jfjlsqxx.setContactmanCardnumber(ac01.getAae135());
/*  570 */     jfjlsqxx.setTelphone("12345678901");
/*  571 */     jfjlsqxx.setPostcode((ac01.getAae007() == null) ? "314500" : ac01.getAae007());
/*  572 */     jfjlsqxx.setAddress((ac01.getAae006() == null) ? "鍢夊叴甯? : ac01.getAae006());
/*      */     
/*  574 */     jfjlsqxx.setDeptid("001008006007011");
/*  575 */     jfjlsqxx.setDeptname("鍢夊叴甯傜ぞ浼氫繚闅滀簨鍔′腑蹇?);
/*  576 */     jfjlsqxx.setSsOrgcode(ygjfdto.getSsorgcode());
/*  577 */     jfjlsqxx.setReceiveUseid(ac01.getEac001());
/*  578 */     jfjlsqxx.setReceiveName((SysUtil.getCacheCurrentUser() == null) ? "admin" : SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/*  579 */     jfjlsqxx.setApplyfrom("1");
/*  580 */     jfjlsqxx.setReceivetime(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd HH:mm:ss"));
/*  581 */     jfjlsqxx.setAreacode("330401");
/*  582 */     jfjlsqxx.setApplyReason(ygjfdto.getApplyReason());
/*  583 */     jfjlsqxx.setType("1");
/*      */     
/*  585 */     jfjlsqxx.setApplyAmount(ygjfdto.getApplyAmount());
/*  586 */     jfjlsqxx.setAmountUnit("Z");
/*  587 */     jfjlsqxx.setDatastate("1");
/*  588 */     jfjlsqxx.setBelongsystem("33040116003");
/*  589 */     jfjlsqxx.setExtend(ygjfdto.getExtend());
/*  590 */     jfjlsqxx.setCreateTime(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd HH:mm:ss"));
/*  591 */     jfjlsqxx.setSyncStatus("I");
/*      */     
/*  593 */     jfjlsqxx.setDataversion(Long.valueOf(Long.parseLong("1")));
/*      */ 
/*      */ 
/*      */     
/*  597 */     ygjfdto.setJfjlSqxx(jfjlsqxx);
/*      */     
/*  599 */     JfjlSqxxData jfjlSqxxData = JfjlSqxxData.create()
/*  600 */       .addProjid(ygjfdto.getProjid())
/*  601 */       .addProjpwd("123456")
/*  602 */       .addServicecode(ygjfdto.getQlsxbm())
/*  603 */       .addServiceversion(Long.parseLong((new YgzwUtil()).getServiceversion(ygjfdto.getAaa121())))
/*  604 */       .addServicename(ygjfdto.getQlsxmc())
/*  605 */       .addProjectname("鍏充簬" + ac01.getAac003() + "鐨? + ygjfdto.getQlsxmc())
/*  606 */       .addApplyname(ac01.getAac003())
/*  607 */       .addApplyCardtype("韬唤璇?)
/*  608 */       .addApplyCardnumber(ac01.getAae135())
/*  609 */       .addContactman(ac01.getAac003())
/*  610 */       .addContactmanCardtype("韬唤璇?)
/*  611 */       .addContactmanCardnumber(ac01.getAae135())
/*  612 */       .addTelphone("12345678901")
/*  613 */       .addPostcode(ac01.getAae007())
/*  614 */       .addAddress(ac01.getAae006())
/*      */       
/*  616 */       .addDeptid("001008006007011")
/*  617 */       .addDeptname("鍢夊叴甯傜ぞ浼氫繚闅滀簨鍔′腑蹇?)
/*  618 */       .addSsOrgcode(ygjfdto.getSsorgcode())
/*  619 */       .addReceiveUseid(ac01.getEac001())
/*  620 */       .addReceiveName((SysUtil.getCacheCurrentUser() == null) ? "admin" : SysUtil.getCacheCurrentUser().getUser().getOperatorname())
/*  621 */       .addApplyfrom("1")
/*  622 */       .addReceivetime(HBUtil.getSysdate())
/*  623 */       .addAreacode("330401")
/*  624 */       .addApplyReason(ygjfdto.getApplyReason())
/*  625 */       .addType("1")
/*      */       
/*  627 */       .addApplyAmount((ygjfdto.getApplyAmount() == null) ? 0.0D : ygjfdto.getApplyAmount().doubleValue())
/*  628 */       .addAmountUnit("Z")
/*  629 */       .addDatastate("1")
/*  630 */       .addBelongsystem("33040116003")
/*  631 */       .addExtend(ygjfdto.getExtend())
/*  632 */       .addCreateTime(HBUtil.getSysdate())
/*  633 */       .addSyncStatus("I")
/*      */       
/*  635 */       .addDataversion(1L);
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  640 */     return jfjlSqxxData;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public JfjlAttrData getJfjlAttrData(YgJfDTO ygjfdto) throws AppException {
/*  647 */     String projid = ygjfdto.getProjid();
/*  648 */     String unid = getUnid(projid);
/*      */ 
/*      */     
/*  651 */     JfjlAttr jfjlattr = new JfjlAttr();
/*  652 */     jfjlattr.setUnid(unid);
/*  653 */     jfjlattr.setProjid(projid);
/*  654 */     jfjlattr.setAttrname(ygjfdto.getClsqmc());
/*  655 */     jfjlattr.setAttrid(ygjfdto.getClid());
/*  656 */     jfjlattr.setSortid(ygjfdto.getSORTID());
/*  657 */     jfjlattr.setTaketype(ygjfdto.getTaketype());
/*  658 */     jfjlattr.setIstake("1");
/*  659 */     jfjlattr.setAmount(ygjfdto.getAmount().toString());
/*  660 */     jfjlattr.setTaketime(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd HH:mm:ss"));
/*      */     
/*  662 */     jfjlattr.setBelongsystem("33040116003");
/*  663 */     jfjlattr.setExtend(ygjfdto.getExtend());
/*  664 */     jfjlattr.setCreateTime(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd HH:mm:ss"));
/*      */ 
/*      */     
/*  667 */     jfjlattr.setSyncStatus("I");
/*      */     
/*  669 */     jfjlattr.setDataversion(Long.valueOf(Long.parseLong("1")));
/*      */     
/*  671 */     ygjfdto.setJfjlAttr(jfjlattr);
/*      */     
/*  673 */     JfjlAttrData jfjlAttrData = JfjlAttrData.create()
/*  674 */       .addUnid(unid)
/*  675 */       .addProjid(projid)
/*  676 */       .addAttrname(ygjfdto.getClsqmc())
/*  677 */       .addAttrid(ygjfdto.getClid())
/*  678 */       .addSortid(ygjfdto.getSORTID())
/*  679 */       .addTaketype(ygjfdto.getTaketype())
/*  680 */       .addIstake("1")
/*  681 */       .addAmount(ygjfdto.getAmount())
/*  682 */       .addTaketime(HBUtil.getSysdate())
/*      */       
/*  684 */       .addBelongsystem("33040116003")
/*  685 */       .addExtend(ygjfdto.getExtend())
/*  686 */       .addCreateTime(HBUtil.getSysdate())
/*      */ 
/*      */       
/*  689 */       .addSyncStatus("I")
/*      */       
/*  691 */       .addDataversion(1L);
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  696 */     return jfjlAttrData;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public JfjlAcceptData getJfjlAcceptData(YgJfDTO ygjfdto) throws AppException {
/*  704 */     JfjlAccept jfjlaccept = new JfjlAccept();
/*  705 */     jfjlaccept.setProjid(ygjfdto.getProjid());
/*  706 */     jfjlaccept.setAcceptMan((SysUtil.getCacheCurrentUser() == null) ? "admin" : SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/*  707 */     jfjlaccept.setAcceptTime(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd HH:mm:ss"));
/*  708 */     jfjlaccept.setPromisevalue("10");
/*  709 */     jfjlaccept.setPromisetype("宸ヤ綔鏃?);
/*  710 */     jfjlaccept.setPromiseEtime(DateUtil.dateToString(DateUtil.addDays(HBUtil.getSysdate(), 10), "yyyy-MM-dd HH:mm:ss"));
/*  711 */     jfjlaccept.setBelongsystem("33040116003");
/*  712 */     jfjlaccept.setExtend(ygjfdto.getExtend());
/*  713 */     jfjlaccept.setCreateTime(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd HH:mm:ss"));
/*  714 */     jfjlaccept.setSyncStatus("I");
/*      */     
/*  716 */     jfjlaccept.setDataversion(Long.valueOf(Long.parseLong("1")));
/*      */     
/*  718 */     ygjfdto.setJfjlAccept(jfjlaccept);
/*      */     
/*  720 */     JfjlAcceptData jfjlAcceptData = JfjlAcceptData.create()
/*  721 */       .addProjid(ygjfdto.getProjid())
/*  722 */       .addAcceptMan((SysUtil.getCacheCurrentUser() == null) ? "admin" : SysUtil.getCacheCurrentUser().getUser().getOperatorname())
/*  723 */       .addAcceptTime(HBUtil.getSysdate())
/*  724 */       .addPromisevalue("10")
/*  725 */       .addPromisetype("宸ヤ綔鏃?)
/*  726 */       .addPromiseEtime(DateUtil.addDays(HBUtil.getSysdate(), 10))
/*  727 */       .addBelongsystem("33040116003")
/*  728 */       .addExtend(ygjfdto.getExtend())
/*  729 */       .addCreateTime(HBUtil.getSysdate())
/*  730 */       .addSyncStatus("I")
/*      */       
/*  732 */       .addDataversion(1L);
/*      */ 
/*      */ 
/*      */     
/*  736 */     return jfjlAcceptData;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public JfjlNodeData getJfjlNodeData(YgJfDTO ygjfdto) throws AppException {
/*  743 */     String projid = ygjfdto.getProjid();
/*  744 */     String unid = getUnid(projid);
/*  745 */     String nodeName = ygjfdto.getBlhj();
/*      */     
/*  747 */     JfjlNode jfjlnode = new JfjlNode();
/*  748 */     jfjlnode.setUnid(unid);
/*  749 */     jfjlnode.setProjid(projid);
/*  750 */     jfjlnode.setAction("鎻愪氦");
/*  751 */     jfjlnode.setNodeName(nodeName);
/*  752 */     jfjlnode.setName((SysUtil.getCacheCurrentUser() == null) ? "admin" : SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/*  753 */     jfjlnode.setSprbm("ceshi");
/*  754 */     jfjlnode.setOpinion("鍚屾剰");
/*  755 */     jfjlnode.setStartTime(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd HH:mm:ss"));
/*  756 */     jfjlnode.setEndTime(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd HH:mm:ss"));
/*      */     
/*  758 */     jfjlnode.setBelongsystem("33040116003");
/*  759 */     jfjlnode.setExtend(ygjfdto.getExtend());
/*  760 */     jfjlnode.setCreateTime(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd HH:mm:ss"));
/*  761 */     jfjlnode.setSyncStatus("I");
/*      */     
/*  763 */     jfjlnode.setDataversion(Long.valueOf(Long.parseLong("1")));
/*      */     
/*  765 */     ygjfdto.setJfjlNode(jfjlnode);
/*      */     
/*  767 */     JfjlNodeData jfjlNodeData = JfjlNodeData.create()
/*  768 */       .addUnid(unid)
/*  769 */       .addProjid(projid)
/*  770 */       .addAction("鎻愪氦")
/*  771 */       .addNodeName(nodeName)
/*  772 */       .addName((SysUtil.getCacheCurrentUser() == null) ? "admin" : SysUtil.getCacheCurrentUser().getUser().getOperatorname())
/*  773 */       .addSprbm("ceshi")
/*  774 */       .addOpinion("鍚屾剰")
/*  775 */       .addStartTime(HBUtil.getSysdate())
/*  776 */       .addEndTime(HBUtil.getSysdate())
/*      */       
/*  778 */       .addBelongsystem("33040116003")
/*  779 */       .addExtend(ygjfdto.getExtend())
/*  780 */       .addCreateTime(HBUtil.getSysdate())
/*  781 */       .addSyncStatus("I")
/*      */       
/*  783 */       .addDataversion(1L);
/*      */ 
/*      */     
/*  786 */     return jfjlNodeData;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public JfjlJdxxData getJfjlJdxxData(YgJfDTO ygjfdto) throws AppException {
/*  794 */     JfjlJdxx jfjljdxx = new JfjlJdxx();
/*  795 */     jfjljdxx.setProjid(ygjfdto.getProjid());
/*  796 */     jfjljdxx.setBmbh("001008004008011");
/*  797 */     jfjljdxx.setBmmc("鍢夊叴甯備汉鍔涚ぞ淇濆眬");
/*  798 */     jfjljdxx.setClrxm((SysUtil.getCacheCurrentUser() == null) ? "admin" : SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/*  799 */     jfjljdxx.setClrbm((SysUtil.getCacheCurrentUser() == null) ? "admin" : SysUtil.getCacheCurrentUser().getUser().getUserid());
/*  800 */     jfjljdxx.setJdyj("鍚屾剰缁欎粯");
/*      */     
/*  802 */     jfjljdxx.setBjsj(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd HH:mm:ss"));
/*  803 */     jfjljdxx.setBjjg("0");
/*      */ 
/*      */     
/*  806 */     jfjljdxx.setJfxs("1");
/*  807 */     jfjljdxx.setSqnrms("miaoshu");
/*  808 */     jfjljdxx.setGdblsx(Double.valueOf(Double.parseDouble(ygjfdto.getApplyAmount().toString())));
/*  809 */     jfjljdxx.setDatastate("1");
/*  810 */     jfjljdxx.setBelongsystem("33040116003");
/*  811 */     jfjljdxx.setExtend(ygjfdto.getExtend());
/*  812 */     jfjljdxx.setCreateTime(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd HH:mm:ss"));
/*  813 */     jfjljdxx.setSyncStatus("I");
/*      */     
/*  815 */     jfjljdxx.setDataversion(Long.valueOf(Long.parseLong("1")));
/*      */     
/*  817 */     ygjfdto.setJfjlJdxx(jfjljdxx);
/*      */     
/*  819 */     JfjlJdxxData jfjlJdxxData = JfjlJdxxData.create()
/*  820 */       .addProjid(ygjfdto.getProjid())
/*  821 */       .addBmbh("001008004008011")
/*  822 */       .addBmmc("鍢夊叴甯備汉鍔涚ぞ淇濆眬")
/*  823 */       .addClrxm((SysUtil.getCacheCurrentUser() == null) ? "admin" : SysUtil.getCacheCurrentUser().getUser().getOperatorname())
/*  824 */       .addClrbm((SysUtil.getCacheCurrentUser() == null) ? "admin" : SysUtil.getCacheCurrentUser().getUser().getUserid())
/*  825 */       .addJdyj("鍚屾剰缁欎粯")
/*      */       
/*  827 */       .addBjsj(HBUtil.getSysdate())
/*  828 */       .addBjjg("0")
/*      */ 
/*      */       
/*  831 */       .addJfxs("1")
/*  832 */       .addSqnrms("miaoshu")
/*  833 */       .addGdblsx(ygjfdto.getApplyAmount().doubleValue())
/*  834 */       .addDatastate("1")
/*  835 */       .addBelongsystem("33040116003")
/*  836 */       .addExtend(ygjfdto.getExtend())
/*  837 */       .addCreateTime(HBUtil.getSysdate())
/*  838 */       .addSyncStatus("I")
/*      */       
/*  840 */       .addDataversion(1L);
/*      */ 
/*      */     
/*  843 */     return jfjlJdxxData;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public JfjlZxqkData getJfjlZxqkData(YgJfDTO ygjfdto) throws AppException {
/*  851 */     JfjlZxqk jfjlzxqk = new JfjlZxqk();
/*  852 */     jfjlzxqk.setProjid(ygjfdto.getProjid());
/*  853 */     jfjlzxqk.setJfxs("1");
/*  854 */     jfjlzxqk.setZxjgdm("0");
/*      */     
/*  856 */     jfjlzxqk.setCffl("0");
/*      */     
/*  858 */     jfjlzxqk.setMsjz(ygjfdto.getApplyAmount());
/*      */     
/*  860 */     jfjlzxqk.setZxcfry(ygjfdto.getZfperson());
/*  861 */     jfjlzxqk.setZjhm(ygjfdto.getZfaae135());
/*  862 */     jfjlzxqk.setZxsj(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd HH:mm:ss"));
/*  863 */     jfjlzxqk.setBlryxm((SysUtil.getCacheCurrentUser() == null) ? "admin" : SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/*  864 */     jfjlzxqk.setBlrybm((SysUtil.getCacheCurrentUser() == null) ? "admin" : SysUtil.getCacheCurrentUser().getUser().getUserid());
/*  865 */     jfjlzxqk.setBlbmmc("鍢夊叴甯備汉鍔涚ぞ淇濆眬");
/*  866 */     jfjlzxqk.setBlbmbm("001008004008011");
/*  867 */     jfjlzxqk.setDatastate("1");
/*  868 */     jfjlzxqk.setBelongsystem("33040116003");
/*  869 */     jfjlzxqk.setExtend(ygjfdto.getExtend());
/*  870 */     jfjlzxqk.setCreateTime(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd HH:mm:ss"));
/*  871 */     jfjlzxqk.setSyncStatus("I");
/*      */     
/*  873 */     jfjlzxqk.setDataversion(Long.valueOf(Long.parseLong("1")));
/*      */ 
/*      */     
/*  876 */     ygjfdto.setJfjlZxqk(jfjlzxqk);
/*      */     
/*  878 */     JfjlZxqkData jfjlzxqkdata = JfjlZxqkData.create()
/*  879 */       .addProjid(ygjfdto.getProjid())
/*  880 */       .addJfxs("1")
/*  881 */       .addZxjgdm("0")
/*      */       
/*  883 */       .addCffl("0")
/*      */       
/*  885 */       .addMsjz(Long.valueOf(String.valueOf(Math.floor(ygjfdto.getApplyAmount().doubleValue())).substring(0, String.valueOf(Math.floor(ygjfdto.getApplyAmount().doubleValue())).indexOf("."))).longValue())
/*      */       
/*  887 */       .addZxcfry(ygjfdto.getZfperson())
/*  888 */       .addZjhm(ygjfdto.getZfaae135())
/*  889 */       .addZxsj(HBUtil.getSysdate())
/*  890 */       .addBlryxm((SysUtil.getCacheCurrentUser() == null) ? "admin" : SysUtil.getCacheCurrentUser().getUser().getOperatorname())
/*  891 */       .addBlrybm((SysUtil.getCacheCurrentUser() == null) ? "admin" : SysUtil.getCacheCurrentUser().getUser().getUserid())
/*  892 */       .addBlbmmc("鍢夊叴甯備汉鍔涚ぞ淇濆眬")
/*  893 */       .addBlbmbm("001008004008011")
/*  894 */       .addDatastate("1")
/*  895 */       .addBelongsystem("33040116003")
/*  896 */       .addExtend(ygjfdto.getExtend())
/*  897 */       .addCreateTime(HBUtil.getSysdate())
/*  898 */       .addSyncStatus("I")
/*      */       
/*  900 */       .addDataversion(1L);
/*      */ 
/*      */ 
/*      */     
/*  904 */     return jfjlzxqkdata;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void shenbao(YgJfDTO ygjfdto) throws AppException {
/*  915 */     HBSession session = HBUtil.getHBSession();
/*      */     
/*  917 */     Aa10 aa10_1 = getServiceCode(ygjfdto.getAaa121());
/*      */     
/*  919 */     ygjfdto.setQlsxbm(aa10_1.getAaa105());
/*  920 */     ygjfdto.setQlsxmc(aa10_1.getAaa103());
/*  921 */     Aa10 aa10_2 = getSsOrgcode(aa10_1.getAaa105());
/*  922 */     ygjfdto.setSsorgcode(aa10_2.getAaa102());
/*  923 */     Aa10 aa10_3 = getYwssbm(aa10_1.getAaa105());
/*  924 */     ygjfdto.setExtend(aa10_3.getAaa103());
/*      */     
/*  926 */     JfjlSqxxData jfjlSqxxData = getJfjlSqxxData(ygjfdto);
/*      */ 
/*      */     
/*  929 */     List<JfjlAttrData> jfjlAttrData = new ArrayList<JfjlAttrData>();
/*  930 */     List<Aa10> aa10Lst = getAttr(ygjfdto.getQlsxbm());
/*  931 */     for (int i = 0; i < aa10Lst.size(); i++) {
/*  932 */       Aa10 aa10 = aa10Lst.get(i);
/*  933 */       ygjfdto.setClid(aa10.getAaa102());
/*  934 */       ygjfdto.setClsqmc(aa10.getAaa103());
/*  935 */       ygjfdto.setSORTID(String.valueOf(i + 1));
/*  936 */       jfjlAttrData.add(getJfjlAttrData(ygjfdto));
/*      */     } 
/*      */ 
/*      */     
/*  940 */     List<JfjlCommFormData> jfjlCommFormData = new ArrayList<JfjlCommFormData>();
/*  941 */     jfjlCommFormData.add(getJfjlCommFormData(ygjfdto));
/*      */     
/*  943 */     BizResult result = JfApiCaller.shenbao(jfjlSqxxData, jfjlAttrData, jfjlCommFormData);
/*      */     
/*  945 */     if (result.getValidateResult().getStatusLevel().equals("Normal") || result.getValidateResult().getStatusLevel().equals("Warning")) {
/*  946 */       ygjfdto.setAyg006("鎵ц鎴愬姛");
/*      */     } else {
/*  948 */       ygjfdto.setAyg006("鎵ц澶辫触");
/*      */     } 
/*      */     
/*  951 */     ygjfdto.setAyg008(result.getValidateResult().getMessage());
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
/*      */   public void shouli(YgJfDTO ygjfdto) throws AppException {
/*  979 */     JfjlAcceptData jfjlAcceptData = getJfjlAcceptData(ygjfdto);
/*      */ 
/*      */     
/*  982 */     List<JfjlFormFileData> jfjlFormFileData = new ArrayList<JfjlFormFileData>();
/*  983 */     jfjlFormFileData.add(getJfjlFormFileData(ygjfdto));
/*      */     
/*  985 */     BizResult result = JfApiCaller.shouli(jfjlAcceptData, jfjlFormFileData);
/*      */     
/*  987 */     if (result.getValidateResult().getStatusLevel().equals("Normal") || result.getValidateResult().getStatusLevel().equals("Warning")) {
/*  988 */       ygjfdto.setAyg006("鎵ц鎴愬姛");
/*      */     } else {
/*  990 */       ygjfdto.setAyg006("鎵ц澶辫触");
/*      */     } 
/*      */     
/*  993 */     ygjfdto.setAyg008(result.getValidateResult().getMessage());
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
/*      */   public void banli(YgJfDTO ygjfdto) throws AppException {
/* 1016 */     JfjlNodeData jfjlNodeData = getJfjlNodeData(ygjfdto);
/*      */     
/* 1018 */     List<JfjlCommFormData> jfjlCommFormData = new ArrayList<JfjlCommFormData>();
/* 1019 */     jfjlCommFormData.add(getJfjlCommFormData(ygjfdto));
/*      */     
/* 1021 */     List<JfjlFormFileData> jfjlFormFileData = new ArrayList<JfjlFormFileData>();
/* 1022 */     jfjlFormFileData.add(getJfjlFormFileData(ygjfdto));
/*      */ 
/*      */ 
/*      */     
/* 1026 */     BizResult result = JfApiCaller.banli(jfjlNodeData, jfjlCommFormData, jfjlFormFileData);
/*      */     
/* 1028 */     if (result.getValidateResult().getStatusLevel().equals("Normal") || result.getValidateResult().getStatusLevel().equals("Warning")) {
/* 1029 */       ygjfdto.setAyg006("鎵ц鎴愬姛");
/*      */     } else {
/* 1031 */       ygjfdto.setAyg006("鎵ц澶辫触");
/*      */     } 
/*      */     
/* 1034 */     ygjfdto.setAyg008(result.getValidateResult().getMessage());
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
/*      */   public void banjie(YgJfDTO ygjfdto) throws AppException {
/* 1057 */     JfjlJdxxData jfjlJdxxData = getJfjlJdxxData(ygjfdto);
/*      */     
/* 1059 */     List<JfjlCommFormData> jfjlCommFormData = new ArrayList<JfjlCommFormData>();
/* 1060 */     jfjlCommFormData.add(getJfjlCommFormData(ygjfdto));
/*      */     
/* 1062 */     List<JfjlFormFileData> jfjlFormFileData = new ArrayList<JfjlFormFileData>();
/* 1063 */     jfjlFormFileData.add(getJfjlFormFileData(ygjfdto));
/*      */     
/* 1065 */     BizResult result = JfApiCaller.banjie(jfjlJdxxData, jfjlCommFormData, jfjlFormFileData);
/*      */     
/* 1067 */     if (result.getValidateResult().getStatusLevel().equals("Normal") || result.getValidateResult().getStatusLevel().equals("Warning")) {
/* 1068 */       ygjfdto.setAyg006("鎵ц鎴愬姛");
/*      */     } else {
/* 1070 */       ygjfdto.setAyg006("鎵ц澶辫触");
/*      */     } 
/*      */     
/* 1073 */     ygjfdto.setAyg008(result.getValidateResult().getMessage());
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
/*      */   public void zhixing(YgJfDTO ygjfdto) throws AppException {
/* 1096 */     JfjlZxqkData jfjlzxqkdate = getJfjlZxqkData(ygjfdto);
/*      */     
/* 1098 */     List<JfjlCommFormData> jfjlCommFormData = new ArrayList<JfjlCommFormData>();
/* 1099 */     jfjlCommFormData.add(getJfjlCommFormData(ygjfdto));
/*      */     
/* 1101 */     List<JfjlFormFileData> jfjlFormFileData = new ArrayList<JfjlFormFileData>();
/* 1102 */     jfjlFormFileData.add(getJfjlFormFileData(ygjfdto));
/*      */ 
/*      */     
/* 1105 */     BizResult result = JfApiCaller.zhixingqingkuang(jfjlzxqkdate, jfjlCommFormData, jfjlFormFileData);
/*      */     
/* 1107 */     if (result.getValidateResult().getStatusLevel().equals("Normal") || result.getValidateResult().getStatusLevel().equals("Warning")) {
/* 1108 */       ygjfdto.setAyg006("鎵ц鎴愬姛");
/*      */     } else {
/* 1110 */       ygjfdto.setAyg006("鎵ц澶辫触");
/*      */     } 
/*      */     
/* 1113 */     ygjfdto.setAyg008(result.getValidateResult().getMessage());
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
/*      */   public void TongyBackJf(Long opseno) throws AppException {
/* 1129 */     HBSession session = HBUtil.getHBSession();
/* 1130 */     String ayg005 = "";
/* 1131 */     String projid = "";
/* 1132 */     String dataversion = "";
/*      */     
/* 1134 */     String strx = "select a.ayg005, a.projid, a.aac001, c.functionid, c.functionidname from yg03 a, yg01 b, yg02 c where a.ayg002 = b.ayg002 and a.ayg004 = b.ayg004 and a.functionid = c.functionid  and (a.aac001,a.unid) in (select aac001,max(unid) from yg03 where (aac001,projid) in (select distinct aac001, projid from yg03 where opseno = '" + 
/* 1135 */       opseno + "') group by aac001)";
/* 1136 */     SQLQuery sQLQuery = session.createSQLQuery(strx);
/* 1137 */     if (sQLQuery.list().size() > 0) {
/* 1138 */       for (int i = 0; i < sQLQuery.list().size(); i++) {
/* 1139 */         Object[] obj = sQLQuery.list().get(i);
/* 1140 */         ayg005 = obj[0].toString();
/* 1141 */         projid = obj[1].toString();
/* 1142 */         String strh = "from Yg03 where projid='" + projid + "' and ayg005='鍙楃悊'";
/* 1143 */         Query queryh = session.createQuery(strh);
/* 1144 */         if (queryh.list().size() < 1) {
/* 1145 */           throw new AppException("鍔炰欢ID " + projid + " 杩樻湭鍙楃悊锛屾棤娉曡皟鐢ㄩ槼鍏夋斂鍔″洖閫€锛岃鍏堝彈鐞嗭紒 ");
/*      */         }
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1151 */         String strx1 = "select nvl(max(dataversion),0) from Jfjl_Jdxx where projid='" + projid + "'";
/* 1152 */         SQLQuery sQLQuery1 = session.createSQLQuery(strx1);
/* 1153 */         dataversion = session.createSQLQuery(strx1).list().get(0).toString();
/*      */         
/* 1155 */         dataversion = String.valueOf(Integer.valueOf(dataversion).intValue() + 1);
/* 1156 */         YgJfDTO ygjfdto = new YgJfDTO();
/* 1157 */         ygjfdto.setAac001(obj[2].toString());
/* 1158 */         ygjfdto.setFunctionid(obj[3].toString());
/* 1159 */         ygjfdto.setSyncStatus("I");
/* 1160 */         ygjfdto.setSystemid("003");
/* 1161 */         ygjfdto.setFromdata("0");
/* 1162 */         ygjfdto.setEae024("1");
/*      */         
/* 1164 */         ygjfdto.setProjid(projid);
/* 1165 */         ygjfdto.setPhaseCode("04");
/* 1166 */         ygjfdto.setBlhj("鍔炵粨");
/* 1167 */         ygjfdto.setYwbdmc(obj[4].toString());
/* 1168 */         ygjfdto.setApplyAmount(Double.valueOf(0.0D));
/*      */ 
/*      */ 
/*      */         
/* 1172 */         JfjlJdxx jfjljdxx = new JfjlJdxx();
/* 1173 */         jfjljdxx.setProjid(ygjfdto.getProjid());
/* 1174 */         jfjljdxx.setBmbh("001008004008011");
/* 1175 */         jfjljdxx.setBmmc("鍢夊叴甯備汉鍔涚ぞ淇濆眬");
/* 1176 */         jfjljdxx.setClrxm((SysUtil.getCacheCurrentUser() == null) ? "admin" : SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/* 1177 */         jfjljdxx.setClrbm((SysUtil.getCacheCurrentUser() == null) ? "admin" : SysUtil.getCacheCurrentUser().getUser().getUserid());
/* 1178 */         jfjljdxx.setJdyj("鍔炰欢浣滃簾");
/*      */         
/* 1180 */         jfjljdxx.setBjsj(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd HH:mm:ss"));
/* 1181 */         jfjljdxx.setBjjg("2");
/*      */ 
/*      */         
/* 1184 */         jfjljdxx.setJfxs("1");
/* 1185 */         jfjljdxx.setSqnrms("miaoshu");
/* 1186 */         jfjljdxx.setGdblsx(Double.valueOf(Double.parseDouble(ygjfdto.getApplyAmount().toString())));
/* 1187 */         jfjljdxx.setDatastate("1");
/* 1188 */         jfjljdxx.setBelongsystem("33040116003");
/* 1189 */         jfjljdxx.setExtend(ygjfdto.getExtend());
/* 1190 */         jfjljdxx.setCreateTime(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd HH:mm:ss"));
/* 1191 */         jfjljdxx.setSyncStatus("I");
/*      */         
/* 1193 */         jfjljdxx.setDataversion(Long.valueOf(Long.parseLong("1")));
/*      */         
/* 1195 */         ygjfdto.setJfjlJdxx(jfjljdxx);
/*      */         
/* 1197 */         JfjlJdxxData jfjlJdxxData = JfjlJdxxData.create()
/* 1198 */           .addProjid(ygjfdto.getProjid())
/* 1199 */           .addBmbh("001008004008011")
/* 1200 */           .addBmmc("鍢夊叴甯備汉鍔涚ぞ淇濆眬")
/* 1201 */           .addClrxm((SysUtil.getCacheCurrentUser() == null) ? "admin" : SysUtil.getCacheCurrentUser().getUser().getOperatorname())
/* 1202 */           .addClrbm((SysUtil.getCacheCurrentUser() == null) ? "admin" : SysUtil.getCacheCurrentUser().getUser().getUserid())
/* 1203 */           .addJdyj("鍔炰欢浣滃簾")
/*      */           
/* 1205 */           .addBjsj(HBUtil.getSysdate())
/* 1206 */           .addBjjg("2")
/*      */ 
/*      */           
/* 1209 */           .addJfxs("1")
/* 1210 */           .addSqnrms("miaoshu")
/* 1211 */           .addGdblsx(ygjfdto.getApplyAmount().doubleValue())
/* 1212 */           .addDatastate("1")
/* 1213 */           .addBelongsystem("33040116003")
/* 1214 */           .addExtend(ygjfdto.getExtend())
/* 1215 */           .addCreateTime(HBUtil.getSysdate())
/* 1216 */           .addSyncStatus("I")
/*      */           
/* 1218 */           .addDataversion(1L);
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1223 */         List<JfjlCommFormData> jfjlCommFormData = new ArrayList<JfjlCommFormData>();
/* 1224 */         jfjlCommFormData.add(getJfjlCommFormData(ygjfdto));
/*      */         
/* 1226 */         List<JfjlFormFileData> jfjlFormFileData = new ArrayList<JfjlFormFileData>();
/* 1227 */         jfjlFormFileData.add(getJfjlFormFileData(ygjfdto));
/*      */         
/* 1229 */         BizResult result = JfApiCaller.banjie(jfjlJdxxData, jfjlCommFormData, jfjlFormFileData);
/* 1230 */         if (result.getValidateResult().getStatusLevel().equals("Normal") || result.getValidateResult().getStatusLevel().equals("Warning")) {
/* 1231 */           ygjfdto.setAyg006("鎵ц鎴愬姛");
/*      */         } else {
/* 1233 */           ygjfdto.setAyg006("鎵ц澶辫触");
/*      */         } 
/*      */         
/* 1236 */         ygjfdto.setAyg008(result.getValidateResult().getMessage());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1253 */         if (ygjfdto.getJfjlFormFile() != null) {
/* 1254 */           JfjlFormFile jfjlFormFile = ygjfdto.getJfjlFormFile();
/* 1255 */           session.save(jfjlFormFile);
/* 1256 */           session.flush();
/*      */         } 
/* 1258 */         if (ygjfdto.getJfjlCommForm() != null) {
/* 1259 */           JfjlCommForm jfjlCommForm = ygjfdto.getJfjlCommForm();
/* 1260 */           session.save(jfjlCommForm);
/* 1261 */           session.flush();
/*      */         } 
/* 1263 */         if (ygjfdto.getJfjlSqxx() != null) {
/* 1264 */           JfjlSqxx jfjlSqxx = ygjfdto.getJfjlSqxx();
/* 1265 */           session.save(jfjlSqxx);
/* 1266 */           session.flush();
/*      */         } 
/* 1268 */         if (ygjfdto.getJfjlAttr() != null) {
/* 1269 */           JfjlAttr jfjlAttr = ygjfdto.getJfjlAttr();
/* 1270 */           session.save(jfjlAttr);
/* 1271 */           session.flush();
/*      */         } 
/* 1273 */         if (ygjfdto.getJfjlAccept() != null) {
/* 1274 */           JfjlAccept jfjlAccept = ygjfdto.getJfjlAccept();
/* 1275 */           session.save(jfjlAccept);
/* 1276 */           session.flush();
/*      */         } 
/* 1278 */         if (ygjfdto.getJfjlNode() != null) {
/* 1279 */           JfjlNode jfjlNode = ygjfdto.getJfjlNode();
/* 1280 */           session.save(jfjlNode);
/* 1281 */           session.flush();
/*      */         } 
/* 1283 */         if (ygjfdto.getJfjlJdxx() != null) {
/* 1284 */           JfjlJdxx jfjlJdxx = ygjfdto.getJfjlJdxx();
/* 1285 */           session.save(jfjlJdxx);
/* 1286 */           session.flush();
/*      */         } 
/* 1288 */         if (ygjfdto.getJfjlZxqk() != null) {
/* 1289 */           JfjlZxqk jfjlzxqk = ygjfdto.getJfjlZxqk();
/* 1290 */           session.save(jfjlzxqk);
/* 1291 */           session.flush();
/*      */         } 
/*      */       } 
/*      */     } else {
/*      */       
/* 1296 */       throw new AppException("YG03娌℃湁瀵?" + opseno + " 鐨勭敤鍔炰欢娴佺▼锛屾棤娉曡皟鐢ㄩ槼鍏夋斂鍔＄粰浠樺洖閫€锛?");
/*      */     } 
/*      */     
/*      */     try {
/* 1300 */       CallableStatement proc = session.connection().prepareCall("{call personcalculate.p_tongybackyg03}");
/* 1301 */       proc.execute();
/* 1302 */     } catch (Exception e) {
/* 1303 */       throw new AppException("yg03娓呴櫎鏈夎", e);
/*      */     } 
/*      */   }
/*      */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\ygzwutil\bs\YgJfjlUtil.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
