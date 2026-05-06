/*      */ package WEB.com.insigma.siis.local.business.zerobalance;
/*      */ 
/*      */ import com.insigma.odin.framework.AppException;
/*      */ import com.insigma.odin.framework.BSSupport;
/*      */ import com.insigma.odin.framework.persistence.HBSession;
/*      */ import com.insigma.odin.framework.persistence.HBUtil;
/*      */ import com.insigma.odin.framework.sys.oplog.OpLogManager;
/*      */ import com.insigma.odin.framework.util.Arith;
/*      */ import com.insigma.odin.framework.util.BeanUtil;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ab52;
/*      */ import com.insigma.siis.local.business.benefitpay.entity.Acd8;
/*      */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*      */ import com.insigma.siis.local.business.common.entity.Ab01;
/*      */ import com.insigma.siis.local.business.common.entity.Ac01;
/*      */ import com.insigma.siis.local.business.common.entity.Ae10;
/*      */ import com.insigma.siis.local.business.feishuijiekou.bs.FeiShuiBS;
/*      */ import com.insigma.siis.local.business.finance.bs.Ad10DTO;
/*      */ import com.insigma.siis.local.business.finance.bs.Ad10DTOS;
/*      */ import com.insigma.siis.local.business.finance.bs.Ad11DTO;
/*      */ import com.insigma.siis.local.business.finance.bs.Ad11DTOS;
/*      */ import com.insigma.siis.local.business.finance.bs.FundEntryBySelfBS;
/*      */ import com.insigma.siis.local.business.finance.entity.Ad10;
/*      */ import com.insigma.siis.local.business.finance.entity.Ad11;
/*      */ import com.insigma.siis.local.business.finance.entity.Adf2;
/*      */ import com.insigma.siis.local.business.finance.entity.Adf3;
/*      */ import com.insigma.siis.local.business.finance.entity.Adf7;
/*      */ import com.insigma.siis.local.business.finance.entity.Adf8;
/*      */ import com.insigma.siis.local.business.finance.entity.Adf8Id;
/*      */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.entity.Kb01;
/*      */ import com.insigma.siis.local.business.zerobalance.CZ614DTO;
/*      */ import com.insigma.siis.local.business.zerobalance.FinanceTradeInterfaceDTO;
/*      */ import com.insigma.siis.local.business.zerobalance.RequestMessage;
/*      */ import com.insigma.siis.local.business.zerobalance.ResponseMessage;
/*      */ import com.insigma.siis.local.util.DateUtil;
/*      */ import com.insigma.siis.local.util.SysCal;
/*      */ import com.lbs.leaf.cp.util.SysUtil;
/*      */ import java.sql.CallableStatement;
/*      */ import java.text.SimpleDateFormat;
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
/*      */ public class FinanceTradeInterface2
/*      */   extends BSSupport
/*      */ {
/*      */   public void income(Long ead001, String flag) throws AppException {
/*   64 */     HBSession sess = HBUtil.getHBSession();
/*      */ 
/*      */     
/*   67 */     String CZ615CTRL = HBUtil.getValueFromTab("aaa005", "aa01", 
/*   68 */         "aaa001='CZ615CTRL'");
/*      */     
/*   70 */     if (CZ615CTRL.equals("1")) {
/*   71 */       if (flag.equals("0")) {
/*   72 */         Query query = sess.createQuery(
/*   73 */             "from Ad10 a where a.ead001=:ead001 and a.ead136='0'")
/*   74 */           .setLong("ead001", ead001.longValue());
/*   75 */         List<Ad10> list = query.list();
/*   76 */         if (list.size() < 0) {
/*   77 */           throw new AppException("璋冪敤璐㈡斂寰佹敹鎺ュ彛鍑洪敊锛氭湭鎵惧埌鐩稿簲鐨勫緛鏀舵暟鎹?);
/*      */         }
/*   79 */         Ad10 ad10 = list.get(0);
/*   80 */         String check = (new FundEntryBySelfBS()).checkFinanceSet(
/*   81 */             ad10.getAaa121());
/*   82 */         if (check.equalsIgnoreCase("0")) {
/*   83 */           throw new AppException("涓嶅厑璁歌涓氬姟浼犺緭璐㈡斂");
/*      */         }
/*   85 */         RequestMessage rm = new RequestMessage();
/*   86 */         Ad10DTOS ad10dtos = new Ad10DTOS();
/*   87 */         BeanUtil.propertyCopy(ad10, ad10dtos);
/*   88 */         ad10dtos.setAac001(ad10.getAac001().longValue());
/*   89 */         ad10dtos.setEad001(ad10.getEad001().longValue());
/*   90 */         rm.setDtos(ad10dtos);
/*   91 */         String xml = rm.toXmlls();
/*   92 */         if (CZ615CTRL.equals("1")) {
/*   93 */           ResponseMessage rms = new ResponseMessage();
/*   94 */           rms.setXml(xml);
/*   95 */           String ezd404 = rms.fromXmlByPayr();
/*   96 */           if (ezd404 == null || ezd404 == "") {
/*   97 */             throw new AppException("鏁版嵁浼犺緭閿欒");
/*      */           }
/*   99 */           ad10.setEzd404(ezd404);
/*  100 */           ad10.setEzd402("1");
/*  101 */           sess.update(ad10);
/*      */         }
/*      */       
/*      */       } else {
/*      */         
/*  106 */         Query query = sess.createQuery(
/*  107 */             "from Ad11 a where a.ead001=:ead001 and a.aae117='0'")
/*  108 */           .setLong("ead001", ead001.longValue());
/*  109 */         List<Ad11> list = query.list();
/*  110 */         if (list.size() < 0) {
/*  111 */           throw new AppException("璋冪敤璐㈡斂寰佹敹鎺ュ彛鍑洪敊锛氭湭鎵惧埌鐩稿簲鐨勫緛鏀舵暟鎹?);
/*      */         }
/*  113 */         Ad11 ad11 = list.get(0);
/*  114 */         RequestMessage rm = new RequestMessage();
/*  115 */         Ad10DTOS ad10dtos = new Ad10DTOS();
/*  116 */         BeanUtil.propertyCopy(ad11, ad10dtos);
/*  117 */         String aae140 = "0";
/*  118 */         if (ad11.getAaa121().equals("T20020") || ad11.getAaa121().equals("T20025")) {
/*  119 */           aae140 = "12";
/*  120 */         } else if (ad11.getAaa121().equals("A21004")) {
/*  121 */           aae140 = "10";
/*      */         } else {
/*  123 */           throw new AppException("璇ヤ笟鍔′笉鍏佽浼犺緭璐㈡斂");
/*      */         } 
/*  125 */         String check = (new FundEntryBySelfBS()).checkFinanceSet(
/*  126 */             ad11.getAaa121());
/*  127 */         if (check.equalsIgnoreCase("0")) {
/*  128 */           throw new AppException("涓嶅厑璁歌涓氬姟浼犺緭璐㈡斂");
/*      */         }
/*  130 */         ad10dtos.setAae140(aae140);
/*  131 */         ad10dtos.setEad168(Double.valueOf(0.0D - ad11.getEad031().doubleValue()));
/*  132 */         ad10dtos.setAac001(ad11.getAac001().longValue());
/*  133 */         ad10dtos.setAaa121(ad11.getAaa121());
/*  134 */         ad10dtos.setEad001(ad11.getEad001().longValue());
/*  135 */         rm.setDtos(ad10dtos);
/*  136 */         String xml = rm.toXmlls();
/*  137 */         if (CZ615CTRL.equals("1")) {
/*  138 */           ResponseMessage rms = new ResponseMessage();
/*  139 */           rms.setXml(xml);
/*  140 */           String ezd404 = rms.fromXmlByPayr();
/*  141 */           if (ezd404 == null || ezd404 == "") {
/*  142 */             throw new AppException("鏁版嵁浼犺緭閿欒");
/*      */           }
/*  144 */           ad11.setEzd404(ezd404);
/*  145 */           sess.update(ad11);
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
/*      */   public Long FinanceCZ615Trade(Long aac001, Long aaz001, List<FinanceTradeInterfaceDTO> list, String eab009) throws AppException {
/*  160 */     HBSession sess = HBUtil.getHBSession();
/*  161 */     Long opseno = new Long(OpLogManager.getOpseno());
/*  162 */     sess.flush();
/*  163 */     Adf2 adf2 = new Adf2();
/*  164 */     if (aaz001 == null || aaz001.longValue() == 0L) {
/*  165 */       Ac01 ac01 = (Ac01)sess.load(Ac01.class, aac001);
/*  166 */       adf2.setAac001(ac01.getAac001());
/*  167 */       adf2.setAac003(ac01.getAac003());
/*  168 */       adf2.setEac001(ac01.getEac001());
/*  169 */       adf2.setAae135(ac01.getAae135());
/*      */     } else {
/*  171 */       Ab01 ab01 = (Ab01)sess.load(Ab01.class, aaz001);
/*  172 */       Ae10 ae10 = sess.createQuery("from Ae10 a where a.aaz001=:aaz001").setLong("aaz001", aaz001.longValue()).list().get(0);
/*  173 */       adf2.setAac001(Long.valueOf(0L));
/*  174 */       adf2.setAaz001(ab01.getAaz001());
/*  175 */       adf2.setAac003(ae10.getAab004());
/*  176 */       adf2.setEac001(ab01.getAab001());
/*  177 */       adf2.setAae135(ab01.getAab001());
/*      */     } 
/*      */     
/*  180 */     Long ezd001 = Long.valueOf(HBUtil.getSequence("SQ_EZD001"));
/*  181 */     adf2.setEzd001(ezd001);
/*  182 */     adf2.setEzd006("1");
/*  183 */     adf2.setEzd002(Long.valueOf(0L));
/*  184 */     adf2.setEzd003(Double.valueOf(0.0D));
/*      */     
/*  186 */     sess.flush();
/*      */     
/*  188 */     if (eab009 == null || eab009.equals("")) {
/*  189 */       adf2.setEzd005("090001");
/*      */     } else {
/*      */       try {
/*  192 */         CallableStatement proc = null;
/*  193 */         proc = sess.connection().prepareCall("{ call SBP_FINANCE.p_getEab009(?,?,?,?,?) }");
/*  194 */         proc.setLong(1, aac001.longValue());
/*  195 */         proc.setString(2, eab009);
/*  196 */         proc.registerOutParameter(3, 12);
/*  197 */         proc.registerOutParameter(4, 4);
/*  198 */         proc.registerOutParameter(5, 12);
/*  199 */         proc.execute();
/*  200 */         eab009 = proc.getString(3);
/*  201 */         Integer ret = Integer.valueOf(proc.getInt(4));
/*  202 */         String msg = proc.getString(5);
/*  203 */         if (ret.intValue() == -1) {
/*  204 */           throw new AppException(msg);
/*      */         }
/*  206 */       } catch (Exception e) {
/*  207 */         throw new AppException("鏌ヨ浜哄憳鎵€灞為晣琛楀嚭閿欙紒\n", e);
/*      */       } 
/*      */       
/*  210 */       if (eab009 != null && !eab009.equals("")) {
/*  211 */         adf2.setEzd005(eab009);
/*      */       } else {
/*      */         
/*  214 */         adf2.setEzd005("090001");
/*      */       } 
/*      */     } 
/*      */ 
/*      */     
/*  219 */     if (!adf2.getEzd005().equals("090001")) {
/*  220 */       adf2.setEzd006("0");
/*      */     }
/*  222 */     adf2.setAae036(HBUtil.getSysdate());
/*      */     
/*  224 */     adf2.setEzd004(DateUtil.addDays(HBUtil.getSysdate(), 31));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  234 */     adf2.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  235 */     adf2.setEaz101(adf2.getAae135());
/*  236 */     adf2.setAaz001(aaz001);
/*  237 */     Long num = Long.valueOf(0L);
/*  238 */     Double money = Double.valueOf(0.0D);
/*  239 */     for (FinanceTradeInterfaceDTO i : list) {
/*  240 */       if (i.getFlag().equals("0")) {
/*  241 */         Adf3 adf3 = new Adf3();
/*  242 */         adf3.setEad001(i.getEad001());
/*  243 */         adf3.setEzd001(adf2.getEzd001());
/*  244 */         adf3.setEad130("0");
/*  245 */         Ad10 ad10 = (Ad10)sess.load(Ad10.class, i.getEad001());
/*  246 */         adf3.setAaa121(ad10.getAaa121());
/*  247 */         adf3.setAae140(ad10.getAae140());
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  252 */         if (ad10.getEzd407() != null) {
/*  253 */           adf2.setEzd004(ad10.getEzd407());
/*      */         }
/*      */         
/*  256 */         adf2.setEzd004(DateUtil.addDays(adf2.getEzd004(), 1));
/*  257 */         String ezd010 = "";
/*  258 */         Long aaz289 = Long.valueOf(0L);
/*  259 */         if (adf3.getAae140().equals("10")) {
/*  260 */           ezd010 = "0101";
/*  261 */           aaz289 = Long.valueOf(1001L);
/*  262 */         } else if (adf3.getAae140().equals("11")) {
/*  263 */           ezd010 = "0102";
/*  264 */           aaz289 = Long.valueOf(1101L);
/*  265 */         } else if (adf3.getAae140().equals("12")) {
/*  266 */           ezd010 = "0103";
/*  267 */           aaz289 = Long.valueOf(1201L);
/*  268 */         } else if (adf3.getAae140().equals("20")) {
/*  269 */           ezd010 = "0201";
/*  270 */           aaz289 = Long.valueOf(2001L);
/*  271 */         } else if (adf3.getAae140().equals("21")) {
/*  272 */           ezd010 = "0202";
/*  273 */           aaz289 = Long.valueOf(2101L);
/*  274 */         } else if (adf3.getAae140().equals("22")) {
/*  275 */           ezd010 = "0203";
/*  276 */           aaz289 = Long.valueOf(2201L);
/*  277 */         } else if (adf3.getAae140().equals("23")) {
/*  278 */           ezd010 = "0204";
/*  279 */           aaz289 = Long.valueOf(2301L);
/*  280 */         } else if (adf3.getAae140().equals("30")) {
/*  281 */           ezd010 = "0301";
/*  282 */           aaz289 = Long.valueOf(3001L);
/*  283 */         } else if (adf3.getAae140().equals("40")) {
/*  284 */           ezd010 = "0401";
/*  285 */           aaz289 = Long.valueOf(4001L);
/*  286 */         } else if (adf3.getAae140().equals("50")) {
/*  287 */           ezd010 = "0501";
/*  288 */           aaz289 = Long.valueOf(5001L);
/*      */         } 
/*  290 */         adf3.setEzd010(ezd010);
/*  291 */         adf3.setAaz289(aaz289);
/*  292 */         adf3.setEad168(ad10.getEad168());
/*  293 */         sess.save(adf3);
/*  294 */         num = Long.valueOf(num.longValue() + 1L);
/*  295 */         money = Double.valueOf(Arith.add(money.doubleValue(), adf3.getEad168().doubleValue()));
/*      */ 
/*      */         
/*  298 */         FeiShuiBS feishuibs = new FeiShuiBS();
/*  299 */         if (feishuibs.getAaa121(adf3.getAaa121())) {
/*  300 */           feishuibs.save_shouru_cz22(i.getEad001().toString(), adf2.getEzd004(), adf2.getEzd001(), i.getFlag());
/*      */         }
/*      */         continue;
/*      */       } 
/*  304 */       if (i.getFlag().equals("1")) {
/*  305 */         Adf3 adf3 = new Adf3();
/*  306 */         adf3.setEad001(i.getEad001());
/*  307 */         adf3.setEzd001(adf2.getEzd001());
/*  308 */         adf3.setEad130("1");
/*  309 */         Ad11 ad11 = (Ad11)sess.load(Ad11.class, i.getEad001());
/*  310 */         adf3.setAaa121(ad11.getAaa121());
/*  311 */         if (ad11.getAaa121().equals("A21004") || ad11.getAaa121().equals("I10046") || ad11.getAaa121().equals("I10009") || ad11.getAaa121().equals("A20126") || ad11.getAaa121().equals("A21009")) {
/*  312 */           adf3.setAae140("10");
/*      */ 
/*      */           
/*  315 */           adf3.setEzd010("0101");
/*  316 */           adf3.setAaz289(Long.valueOf(1001L));
/*  317 */         } else if (ad11.getAaa121().equals("I10052")) {
/*  318 */           adf3.setAae140("11");
/*  319 */           adf3.setEzd010("0102");
/*  320 */           adf3.setAaz289(Long.valueOf(1101L));
/*  321 */         } else if (ad11.getAaa121().equals("T20020") || ad11.getAaa121().equals("T20025") || ad11.getAaa121().equals("T20011") || ad11.getAaa121().equals("T20022")) {
/*  322 */           adf3.setAae140("12");
/*  323 */           adf3.setEzd010("1103");
/*  324 */           adf3.setAaz289(Long.valueOf(1201L));
/*  325 */         } else if (ad11.getAaa121().equals("A20127") || ad11.getAaa121().equals("K10003") || ad11.getAaa121().equals("K10002")) {
/*  326 */           adf3.setAae140("20");
/*  327 */           adf3.setEzd010("1201");
/*  328 */           adf3.setAaz289(Long.valueOf(2001L));
/*  329 */         } else if (ad11.getAaa121().equals("T20028")) {
/*  330 */           Query query = sess.createQuery("select a from Acd8 a where a.aac001=:aac001 and a.ead001=:ead001");
/*  331 */           query.setLong("aac001", aac001.longValue());
/*  332 */           query.setLong("ead001", i.getEad001().longValue());
/*  333 */           List<Acd8> list_Acd8 = query.list();
/*  334 */           if (list_Acd8.size() != 1) {
/*  335 */             throw new AppException("鍒ゆ柇鏀跺洖瀵瑰簲璐㈡斂闄╃绫诲瀷鍑洪敊锛?);
/*      */           }
/*  337 */           Acd8 acd8 = list_Acd8.get(0);
/*  338 */           adf3.setAae140(acd8.getEae003());
/*  339 */           if (acd8.getEae003().equals("90")) {
/*  340 */             adf3.setEzd010("1101");
/*  341 */             adf3.setAaz289(Long.valueOf(1001L));
/*  342 */           } else if (acd8.getEae003().equals("91")) {
/*  343 */             adf3.setEzd010("1102");
/*  344 */             adf3.setAaz289(Long.valueOf(1101L));
/*  345 */           } else if (acd8.getEae003().equals("92")) {
/*  346 */             adf3.setEzd010("1607");
/*  347 */             adf3.setAaz289(Long.valueOf(0L));
/*  348 */           } else if (acd8.getEae003().equals("93")) {
/*  349 */             adf3.setEzd010("1301");
/*  350 */             adf3.setAaz289(Long.valueOf(0L));
/*      */           }
/*      */         
/*  353 */         } else if (ad11.getAaa121().equals("T30021")) {
/*  354 */           adf3.setAae140("14");
/*  355 */           adf3.setEzd010("1103");
/*  356 */           adf3.setAaz289(Long.valueOf(0L));
/*      */         
/*      */         }
/*      */         else {
/*      */           
/*  361 */           throw new AppException("鍒ゆ柇鏀跺洖瀵瑰簲璐㈡斂闄╃绫诲瀷鍑洪敊锛?);
/*      */         } 
/*  363 */         adf3.setEad168(Double.valueOf(-ad11.getEad031().doubleValue()));
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  368 */         num = Long.valueOf(num.longValue() + 1L);
/*  369 */         money = Double.valueOf(Arith.add(money.doubleValue(), adf3.getEad168().doubleValue()));
/*  370 */         sess.save(adf3);
/*  371 */         sess.flush();
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  376 */         FeiShuiBS feishuibs = new FeiShuiBS();
/*  377 */         if (feishuibs.getAaa121(adf3.getAaa121())) {
/*  378 */           feishuibs.save_shouru_cz22(i.getEad001().toString(), adf2.getEzd004(), adf2.getEzd001(), i.getFlag());
/*      */         }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*      */         continue;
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  428 */       throw new AppException("璐㈡斂寰佹敹鎺ュ彛鍑洪敊锛氭敹鏀爣蹇楅敊璇?);
/*      */     } 
/*      */     
/*  431 */     adf2.setEzd002(num);
/*  432 */     adf2.setEzd003(money);
/*  433 */     adf2.setEae024("0");
/*  434 */     adf2.setEzd007("0");
/*      */     
/*  436 */     if (money.doubleValue() <= 0.0D) {
/*  437 */       adf2.setEzd005("090001");
/*  438 */       adf2.setEzd006("1");
/*      */     } 
/*      */     
/*  441 */     adf2.setOpseno(opseno);
/*  442 */     sess.save(adf2);
/*  443 */     sess.flush();
/*      */ 
/*      */     
/*  446 */     String ezd404 = "330401003" + (new SysCal()).getOpym().toString().substring(0, 4) + ezd001;
/*  447 */     Adf2 adf2_update = (Adf2)sess.load(Adf2.class, ezd001);
/*  448 */     adf2_update.setEzd404(ezd404);
/*  449 */     sess.update(adf2_update);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  469 */     return ezd001;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Long FinanceCZ615Trade1(Long aac001, Long aaz001, List<FinanceTradeInterfaceDTO> list, String eab009) throws AppException {
/*  479 */     HBSession sess = HBUtil.getHBSession();
/*  480 */     Long opseno = new Long(OpLogManager.getOpseno());
/*  481 */     sess.flush();
/*  482 */     Adf2 adf2 = new Adf2();
/*  483 */     if (aaz001 == null || aaz001.longValue() == 0L) {
/*  484 */       Ac01 ac01 = (Ac01)sess.load(Ac01.class, aac001);
/*  485 */       adf2.setAac001(ac01.getAac001());
/*  486 */       adf2.setAac003(ac01.getAac003());
/*  487 */       adf2.setEac001(ac01.getEac001());
/*  488 */       adf2.setAae135(ac01.getAae135());
/*      */     } else {
/*  490 */       Kb01 kb01 = (Kb01)sess.load(Kb01.class, aaz001);
/*  491 */       adf2.setAac001(Long.valueOf(0L));
/*  492 */       adf2.setAaz001(kb01.getAaz107());
/*  493 */       adf2.setAac003(kb01.getAae044());
/*  494 */       adf2.setEac001(kb01.getAkb020());
/*  495 */       adf2.setAae135(kb01.getAkb020());
/*      */     } 
/*      */     
/*  498 */     Long ezd001 = Long.valueOf(HBUtil.getSequence("SQ_EZD001"));
/*  499 */     adf2.setEzd001(ezd001);
/*  500 */     adf2.setEzd006("1");
/*  501 */     adf2.setEzd002(Long.valueOf(0L));
/*  502 */     adf2.setEzd003(Double.valueOf(0.0D));
/*      */     
/*  504 */     sess.flush();
/*      */     
/*  506 */     if (eab009 == null || eab009.equals("")) {
/*  507 */       adf2.setEzd005("090001");
/*      */     } else {
/*      */       try {
/*  510 */         CallableStatement proc = null;
/*  511 */         proc = sess.connection().prepareCall("{ call SBP_FINANCE.p_getEab009(?,?,?,?,?) }");
/*  512 */         proc.setLong(1, aac001.longValue());
/*  513 */         proc.setString(2, eab009);
/*  514 */         proc.registerOutParameter(3, 12);
/*  515 */         proc.registerOutParameter(4, 4);
/*  516 */         proc.registerOutParameter(5, 12);
/*  517 */         proc.execute();
/*  518 */         eab009 = proc.getString(3);
/*  519 */         Integer ret = Integer.valueOf(proc.getInt(4));
/*  520 */         String msg = proc.getString(5);
/*  521 */         if (ret.intValue() == -1) {
/*  522 */           throw new AppException(msg);
/*      */         }
/*  524 */       } catch (Exception e) {
/*  525 */         throw new AppException("鏌ヨ浜哄憳鎵€灞為晣琛楀嚭閿欙紒\n", e);
/*      */       } 
/*      */       
/*  528 */       if (eab009 != null && !eab009.equals("")) {
/*  529 */         adf2.setEzd005(eab009);
/*      */       } else {
/*      */         
/*  532 */         adf2.setEzd005("090001");
/*      */       } 
/*      */     } 
/*      */ 
/*      */     
/*  537 */     if (!adf2.getEzd005().equals("090001")) {
/*  538 */       adf2.setEzd006("0");
/*      */     }
/*  540 */     adf2.setAae036(HBUtil.getSysdate());
/*      */     
/*  542 */     adf2.setEzd004(DateUtil.addDays(HBUtil.getSysdate(), 31));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  551 */     adf2.setEzd004(DateUtil.compactStringToDate("20170301"));
/*  552 */     adf2.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  553 */     adf2.setEaz101(adf2.getAae135());
/*  554 */     adf2.setAaz001(aaz001);
/*  555 */     Long num = Long.valueOf(0L);
/*  556 */     Double money = Double.valueOf(0.0D);
/*  557 */     for (FinanceTradeInterfaceDTO i : list) {
/*  558 */       if (i.getFlag().equals("0")) {
/*  559 */         Adf3 adf3 = new Adf3();
/*  560 */         adf3.setEad001(i.getEad001());
/*  561 */         adf3.setEzd001(adf2.getEzd001());
/*  562 */         adf3.setEad130("0");
/*  563 */         Ad10 ad10 = (Ad10)sess.load(Ad10.class, i.getEad001());
/*  564 */         adf3.setAaa121(ad10.getAaa121());
/*  565 */         adf3.setAae140(ad10.getAae140());
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  570 */         if (ad10.getEzd407() != null) {
/*  571 */           adf2.setEzd004(ad10.getEzd407());
/*      */         }
/*      */         
/*  574 */         adf2.setEzd004(DateUtil.addDays(adf2.getEzd004(), 1));
/*  575 */         String ezd010 = "";
/*  576 */         Long aaz289 = Long.valueOf(0L);
/*  577 */         if (adf3.getAae140().equals("10")) {
/*  578 */           ezd010 = "0101";
/*  579 */           aaz289 = Long.valueOf(1001L);
/*  580 */         } else if (adf3.getAae140().equals("11")) {
/*  581 */           ezd010 = "0102";
/*  582 */           aaz289 = Long.valueOf(1101L);
/*  583 */         } else if (adf3.getAae140().equals("12")) {
/*  584 */           ezd010 = "0103";
/*  585 */           aaz289 = Long.valueOf(1201L);
/*  586 */         } else if (adf3.getAae140().equals("20")) {
/*  587 */           ezd010 = "0201";
/*  588 */           aaz289 = Long.valueOf(2001L);
/*  589 */         } else if (adf3.getAae140().equals("21")) {
/*  590 */           ezd010 = "0202";
/*  591 */           aaz289 = Long.valueOf(2101L);
/*  592 */         } else if (adf3.getAae140().equals("22")) {
/*  593 */           ezd010 = "0203";
/*  594 */           aaz289 = Long.valueOf(2201L);
/*  595 */         } else if (adf3.getAae140().equals("23")) {
/*  596 */           ezd010 = "0204";
/*  597 */           aaz289 = Long.valueOf(2301L);
/*  598 */         } else if (adf3.getAae140().equals("30")) {
/*  599 */           ezd010 = "0301";
/*  600 */           aaz289 = Long.valueOf(3001L);
/*  601 */         } else if (adf3.getAae140().equals("40")) {
/*  602 */           ezd010 = "0401";
/*  603 */           aaz289 = Long.valueOf(4001L);
/*  604 */         } else if (adf3.getAae140().equals("50")) {
/*  605 */           ezd010 = "0501";
/*  606 */           aaz289 = Long.valueOf(5001L);
/*      */         } 
/*  608 */         adf3.setEzd010(ezd010);
/*  609 */         adf3.setAaz289(aaz289);
/*  610 */         adf3.setEad168(ad10.getEad168());
/*  611 */         sess.save(adf3);
/*  612 */         num = Long.valueOf(num.longValue() + 1L);
/*  613 */         money = Double.valueOf(Arith.add(money.doubleValue(), adf3.getEad168().doubleValue())); continue;
/*  614 */       }  if (i.getFlag().equals("1")) {
/*  615 */         Adf3 adf3 = new Adf3();
/*  616 */         adf3.setEad001(i.getEad001());
/*  617 */         adf3.setEzd001(adf2.getEzd001());
/*  618 */         adf3.setEad130("1");
/*  619 */         Ad11 ad11 = (Ad11)sess.load(Ad11.class, i.getEad001());
/*  620 */         adf3.setAaa121(ad11.getAaa121());
/*  621 */         if (ad11.getAaa121().equals("A21004") || ad11.getAaa121().equals("K10003") || ad11.getAaa121().equals("I10046") || ad11.getAaa121().equals("I10009") || ad11.getAaa121().equals("A20126") || ad11.getAaa121().equals("A21009")) {
/*  622 */           adf3.setAae140("10");
/*      */ 
/*      */           
/*  625 */           adf3.setEzd010("0101");
/*  626 */           adf3.setAaz289(Long.valueOf(1001L));
/*  627 */         } else if (ad11.getAaa121().equals("I10052")) {
/*  628 */           adf3.setAae140("11");
/*  629 */           adf3.setEzd010("0102");
/*  630 */           adf3.setAaz289(Long.valueOf(1101L));
/*  631 */         } else if (ad11.getAaa121().equals("T20020") || ad11.getAaa121().equals("T20025") || ad11.getAaa121().equals("T20011") || ad11.getAaa121().equals("T20022")) {
/*  632 */           adf3.setAae140("12");
/*  633 */           adf3.setEzd010("1103");
/*  634 */           adf3.setAaz289(Long.valueOf(1201L));
/*  635 */         } else if (ad11.getAaa121().equals("A20127") || ad11.getAaa121().equals("K10070")) {
/*  636 */           adf3.setAae140("20");
/*  637 */           adf3.setEzd010("1201");
/*  638 */           adf3.setAaz289(Long.valueOf(2001L));
/*  639 */         } else if (ad11.getAaa121().equals("T20028")) {
/*  640 */           Query query = sess.createQuery("select a from Acd8 a where a.aac001=:aac001 and a.ead001=:ead001");
/*  641 */           query.setLong("aac001", aac001.longValue());
/*  642 */           query.setLong("ead001", i.getEad001().longValue());
/*  643 */           List<Acd8> list_Acd8 = query.list();
/*  644 */           if (list_Acd8.size() != 1) {
/*  645 */             throw new AppException("鍒ゆ柇鏀跺洖瀵瑰簲璐㈡斂闄╃绫诲瀷鍑洪敊锛?);
/*      */           }
/*  647 */           Acd8 acd8 = list_Acd8.get(0);
/*  648 */           adf3.setAae140(acd8.getEae003());
/*  649 */           if (acd8.getEae003().equals("90")) {
/*  650 */             adf3.setEzd010("1101");
/*  651 */             adf3.setAaz289(Long.valueOf(1001L));
/*  652 */           } else if (acd8.getEae003().equals("91")) {
/*  653 */             adf3.setEzd010("1102");
/*  654 */             adf3.setAaz289(Long.valueOf(1101L));
/*  655 */           } else if (acd8.getEae003().equals("92")) {
/*  656 */             adf3.setEzd010("1607");
/*  657 */             adf3.setAaz289(Long.valueOf(0L));
/*  658 */           } else if (acd8.getEae003().equals("93")) {
/*  659 */             adf3.setEzd010("1301");
/*  660 */             adf3.setAaz289(Long.valueOf(0L));
/*      */           
/*      */           }
/*      */ 
/*      */         
/*      */         }
/*      */         else {
/*      */           
/*  668 */           throw new AppException("鍒ゆ柇鏀跺洖瀵瑰簲璐㈡斂闄╃绫诲瀷鍑洪敊锛?);
/*      */         } 
/*  670 */         adf3.setEad168(Double.valueOf(-ad11.getEad031().doubleValue()));
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  675 */         num = Long.valueOf(num.longValue() + 1L);
/*  676 */         money = Double.valueOf(Arith.add(money.doubleValue(), adf3.getEad168().doubleValue()));
/*  677 */         sess.save(adf3);
/*  678 */         sess.flush();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*      */         continue;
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  728 */       throw new AppException("璐㈡斂寰佹敹鎺ュ彛鍑洪敊锛氭敹鏀爣蹇楅敊璇?);
/*      */     } 
/*      */     
/*  731 */     adf2.setEzd002(num);
/*  732 */     adf2.setEzd003(money);
/*  733 */     adf2.setEae024("0");
/*  734 */     adf2.setEzd007("0");
/*      */     
/*  736 */     if (money.doubleValue() <= 0.0D) {
/*  737 */       adf2.setEzd005("090001");
/*  738 */       adf2.setEzd006("1");
/*      */     } 
/*      */     
/*  741 */     adf2.setOpseno(opseno);
/*  742 */     sess.save(adf2);
/*  743 */     sess.flush();
/*      */ 
/*      */     
/*  746 */     String ezd404 = "330401003" + (new SysCal()).getOpym().toString().substring(0, 4) + ezd001;
/*  747 */     Adf2 adf2_update = (Adf2)sess.load(Adf2.class, ezd001);
/*  748 */     adf2_update.setEzd404(ezd404);
/*  749 */     sess.update(adf2_update);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  769 */     return ezd001;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean isCZ614CTRL(String aaa121) throws AppException {
/*  778 */     boolean flag = false;
/*  779 */     HBSession session = HBUtil.getHBSession();
/*  780 */     Query query = session.createQuery("select a.aaa005 from Aa01 a where a.aaa001 ='CZ614CTRL' ");
/*  781 */     List<String> list = query.list();
/*  782 */     String s = list.get(0);
/*  783 */     String[] a = s.split(","); byte b; int i; String[] arrayOfString1;
/*  784 */     for (i = (arrayOfString1 = a).length, b = 0; b < i; ) { String str = arrayOfString1[b];
/*  785 */       if (str.equalsIgnoreCase(aaa121)) {
/*  786 */         flag = true; break;
/*      */       } 
/*      */       b++; }
/*      */     
/*  790 */     return flag;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String sendCZ614(Ad11DTOS ad11dtos) throws AppException {
/*  798 */     RequestMessage rm = new RequestMessage();
/*  799 */     rm.setDto(ad11dtos);
/*  800 */     String xml = rm.toXml();
/*  801 */     ResponseMessage rms = new ResponseMessage();
/*  802 */     rms.setXml(xml);
/*  803 */     String eaz052s = rms.fromXmlByPay();
/*  804 */     if (eaz052s == null || eaz052s == "") {
/*  805 */       throw new AppException("鏁版嵁浼犺緭閿欒");
/*      */     }
/*  807 */     return eaz052s;
/*      */   }
/*      */ 
/*      */   
/*      */   public Long FinanceCZ614Trade(Long ead001) throws AppException {
/*  812 */     HBSession sess = HBUtil.getHBSession();
/*  813 */     sess.flush();
/*  814 */     Ad11 ad11 = (Ad11)sess.load(Ad11.class, ead001);
/*  815 */     CZ614DTO cz614DTO = new CZ614DTO();
/*  816 */     BeanUtil.propertyCopy(ad11, cz614DTO);
/*  817 */     List<Ad11DTO> list = new ArrayList<Ad11DTO>();
/*  818 */     Ad11DTO dto = new Ad11DTO();
/*  819 */     dto.setEad001(ad11.getEad001());
/*  820 */     dto.setEad031(ad11.getEad031());
/*  821 */     list.add(dto);
/*  822 */     cz614DTO.setList(list);
/*  823 */     if (ad11.getAae145().equals("51") || ad11.getAae145().equals("11") || ad11.getAae145().equals("21")) {
/*  824 */       if (ad11.getAae008() == null) {
/*  825 */         throw new AppException("鏀舵浜哄紑鎴烽摱琛屼笉鍙负绌?);
/*      */       }
/*  827 */       if (ad11.getAae009() == null) {
/*  828 */         throw new AppException("鏀舵浜哄紑鎴峰悕涓嶅彲涓虹┖");
/*      */       }
/*  830 */       if (ad11.getAae010() == null) {
/*  831 */         throw new AppException("鏀舵浜哄紑鎴疯处鍙蜂笉鍙负绌?);
/*      */       }
/*  833 */       cz614DTO.setReceaccname(ad11.getAae009());
/*  834 */       cz614DTO.setRecebankacc(ad11.getAae010());
/*  835 */       Ab52 ab52 = (Ab52)sess.load(Ab52.class, ad11.getAae008());
/*  836 */       cz614DTO.setRecebanknodename(ab52.getEaz073());
/*  837 */       cz614DTO.setRecebanknodecode("4");
/*      */     } else {
/*  839 */       cz614DTO.setReceaccname("null");
/*  840 */       cz614DTO.setRecebankacc("null");
/*  841 */       cz614DTO.setRecebanknodename("null");
/*  842 */       cz614DTO.setRecebanknodecode("1");
/*  843 */       throw new AppException("鏀粯鏂瑰紡蹇呴』涓鸿浆璐︼紒");
/*      */     } 
/*  845 */     cz614DTO.setMoney(dto.getEad031());
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  850 */     StringBuffer remark = new StringBuffer("ff80808144ce4d5b0144ceda50e60122");
/*      */     
/*  852 */     remark.append("鍐滀繚淇敼");
/*      */ 
/*      */     
/*  855 */     cz614DTO.setRemark(remark.toString());
/*  856 */     if ("N10081".equals(ad11.getAaa121())) {
/*  857 */       cz614DTO.setBalanceproject("2014-090001-800002");
/*  858 */     } else if ("N10082".equals(ad11.getAaa121())) {
/*  859 */       cz614DTO.setBalanceproject("2014-090001-800003");
/*  860 */     } else if ("N10083".equals(ad11.getAaa121())) {
/*  861 */       cz614DTO.setBalanceproject("2014-090001-800004");
/*      */     } else {
/*  863 */       cz614DTO.setBalanceproject("2014-090001-800001-001");
/*      */     } 
/*  865 */     cz614DTO.setPaymenttype("0202");
/*      */     
/*  867 */     cz614DTO.setIsend("1");
/*      */     
/*  869 */     return FinanceCZ614Trade(cz614DTO);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Long FinanceCZ614Trade(CZ614DTO cz614DTO) throws AppException {
/*  878 */     HBSession sess = HBUtil.getHBSession();
/*  879 */     Long ezd001 = Long.valueOf(HBUtil.getSequence("SQ_EZD001"));
/*  880 */     Date transdate = HBUtil.getSysdate();
/*  881 */     SimpleDateFormat df = new SimpleDateFormat("hh:mm:ss");
/*      */     
/*  883 */     Adf7 adf7 = new Adf7();
/*  884 */     BeanUtil.propertyCopy(cz614DTO, adf7);
/*  885 */     adf7.setEzd001(ezd001);
/*  886 */     adf7.setTranscode("CZ614");
/*  887 */     String transno = "TNO" + DateUtil.dateToCompactString(transdate) + Long.parseLong(HBUtil.getSequence("CZ_ID_SEQ"));
/*  888 */     adf7.setTransno(transno);
/*  889 */     adf7.setTransdate(transdate);
/*  890 */     adf7.setProcdate(transdate);
/*      */     
/*  892 */     Long opseno = new Long(OpLogManager.getOpseno());
/*  893 */     adf7.setEae024("0");
/*  894 */     adf7.setOpseno(opseno);
/*  895 */     sess.save(adf7);
/*      */     
/*  897 */     for (Ad11DTO dto : cz614DTO.getList()) {
/*  898 */       Adf8 adf8 = new Adf8();
/*  899 */       Adf8Id adf8id = new Adf8Id();
/*  900 */       adf8id.setEad001(dto.getEad001());
/*  901 */       adf8id.setEzd001(ezd001);
/*  902 */       adf8.setId(adf8id);
/*  903 */       adf8.setEad031(dto.getEad031());
/*  904 */       sess.save(adf8);
/*      */     } 
/*  906 */     sess.flush();
/*      */     
/*  908 */     if (adf7.getMoney().doubleValue() > 0.0D) {
/*      */       
/*  910 */       RequestMessage rm = new RequestMessage();
/*  911 */       String xml = rm.CZ614(ezd001);
/*  912 */       ResponseMessage rms = new ResponseMessage();
/*  913 */       rms.setXml(xml);
/*  914 */       String eaz052s = rms.fromXmlByPay();
/*      */       
/*  916 */       if (eaz052s == null || eaz052s == "") {
/*  917 */         throw new AppException("鏁版嵁浼犺緭閿欒");
/*      */       }
/*      */       
/*  920 */       adf7.setVouno(eaz052s);
/*      */     } 
/*      */     
/*  923 */     sess.update(adf7);
/*  924 */     sess.flush();
/*      */     
/*  926 */     return ezd001;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Long FinanceCZ614Trade_nosend(CZ614DTO cz614DTO) throws AppException {
/*  935 */     HBSession sess = HBUtil.getHBSession();
/*  936 */     Long ezd001 = Long.valueOf(HBUtil.getSequence("SQ_EZD001"));
/*  937 */     Date transdate = HBUtil.getSysdate();
/*      */ 
/*      */     
/*  940 */     Adf7 adf7 = new Adf7();
/*  941 */     BeanUtil.propertyCopy(cz614DTO, adf7);
/*  942 */     adf7.setEzd001(ezd001);
/*  943 */     adf7.setTranscode("CZ614");
/*  944 */     String transno = "TNO" + DateUtil.dateToCompactString(transdate) + Long.parseLong(HBUtil.getSequence("CZ_ID_SEQ"));
/*  945 */     adf7.setTransno(transno);
/*  946 */     adf7.setTransdate(transdate);
/*  947 */     adf7.setProcdate(transdate);
/*      */     
/*  949 */     Long opseno = new Long(OpLogManager.getOpseno());
/*  950 */     adf7.setEae024("0");
/*  951 */     adf7.setOpseno(opseno);
/*  952 */     sess.save(adf7);
/*      */     
/*  954 */     for (Ad11DTO dto : cz614DTO.getList()) {
/*  955 */       Adf8 adf8 = new Adf8();
/*  956 */       Adf8Id adf8id = new Adf8Id();
/*  957 */       adf8id.setEad001(dto.getEad001());
/*  958 */       adf8id.setEzd001(ezd001);
/*  959 */       adf8.setId(adf8id);
/*  960 */       adf8.setEad031(dto.getEad031());
/*  961 */       sess.save(adf8);
/*      */     } 
/*  963 */     sess.flush();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  982 */     return ezd001;
/*      */   }
/*      */   
/*      */   public Long FinanceCZ614TradeJZ(Long ead001) throws AppException {
/*  986 */     HBSession sess = HBUtil.getHBSession();
/*  987 */     sess.flush();
/*  988 */     Ad11 ad11 = (Ad11)sess.load(Ad11.class, ead001);
/*  989 */     CZ614DTO cz614DTO = new CZ614DTO();
/*  990 */     BeanUtil.propertyCopy(ad11, cz614DTO);
/*  991 */     List<Ad11DTO> list = new ArrayList<Ad11DTO>();
/*  992 */     Ad11DTO dto = new Ad11DTO();
/*  993 */     dto.setEad001(ad11.getEad001());
/*  994 */     dto.setEad031(ad11.getEad031());
/*  995 */     list.add(dto);
/*  996 */     cz614DTO.setList(list);
/*  997 */     if (ad11.getAae145().equals("51") || ad11.getAae145().equals("11")) {
/*  998 */       if (ad11.getAae008() == null) {
/*  999 */         throw new AppException("鏀舵浜哄紑鎴烽摱琛屼笉鍙负绌?);
/*      */       }
/* 1001 */       if (ad11.getAae009() == null) {
/* 1002 */         throw new AppException("鏀舵浜哄紑鎴峰悕涓嶅彲涓虹┖");
/*      */       }
/* 1004 */       if (ad11.getAae010() == null) {
/* 1005 */         throw new AppException("鏀舵浜哄紑鎴疯处鍙蜂笉鍙负绌?);
/*      */       }
/* 1007 */       cz614DTO.setReceaccname(ad11.getAae009());
/* 1008 */       cz614DTO.setRecebankacc(ad11.getAae010());
/* 1009 */       Ab52 ab52 = (Ab52)sess.load(Ab52.class, ad11.getAae008());
/* 1010 */       cz614DTO.setRecebanknodename(ab52.getEaz073());
/* 1011 */       cz614DTO.setRecebanknodecode("4");
/*      */     } else {
/* 1013 */       cz614DTO.setReceaccname("null");
/* 1014 */       cz614DTO.setRecebankacc("null");
/* 1015 */       cz614DTO.setRecebanknodename("null");
/* 1016 */       cz614DTO.setRecebanknodecode("1");
/* 1017 */       throw new AppException("鏀粯鏂瑰紡蹇呴』涓鸿浆璐︼紒");
/*      */     } 
/* 1019 */     cz614DTO.setMoney(dto.getEad031());
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1024 */     StringBuffer remark = new StringBuffer("ff80808144ce4d5b0144ceda50e60122");
/*      */     
/* 1026 */     remark.append(" 鍖讳繚鏈堢粨绠?);
/* 1027 */     cz614DTO.setRemark(remark.toString());
/* 1028 */     if (ad11.getAaa121().equals("K10030")) {
/* 1029 */       cz614DTO.setBalanceproject("2011-090001-000006");
/* 1030 */     } else if (ad11.getAaa121().equals("K10058")) {
/* 1031 */       cz614DTO.setBalanceproject("2011-090001-000001-001");
/* 1032 */     } else if (ad11.getAaa121().equals("N10012")) {
/* 1033 */       cz614DTO.setBalanceproject("2014-090001-800001");
/* 1034 */     } else if (ad11.getAaa121().equals("K10071")) {
/* 1035 */       cz614DTO.setBalanceproject("2011-090001-000009-002");
/*      */     } 
/*      */     
/* 1038 */     cz614DTO.setPaymenttype("0201");
/*      */     
/* 1040 */     cz614DTO.setIsend("1");
/*      */     
/* 1042 */     return FinanceCZ614Trade(cz614DTO);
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
/*      */   public Long FinanceCZ614TradeYB(Long ead001, String remarkStr, String balanceproject) throws AppException {
/* 1054 */     HBSession sess = HBUtil.getHBSession();
/* 1055 */     sess.flush();
/* 1056 */     Ad11 ad11 = (Ad11)sess.load(Ad11.class, ead001);
/* 1057 */     ad11.setAae117("7");
/* 1058 */     sess.update(ad11);
/*      */     
/* 1060 */     CZ614DTO cz614DTO = new CZ614DTO();
/* 1061 */     BeanUtil.propertyCopy(ad11, cz614DTO);
/* 1062 */     List<Ad11DTO> list = new ArrayList<Ad11DTO>();
/* 1063 */     Ad11DTO dto = new Ad11DTO();
/* 1064 */     dto.setEad001(ad11.getEad001());
/* 1065 */     dto.setEad031(ad11.getEad031());
/* 1066 */     list.add(dto);
/* 1067 */     cz614DTO.setList(list);
/*      */     
/* 1069 */     if (ad11.getAae008() == null) {
/* 1070 */       throw new AppException("鏀舵浜哄紑鎴烽摱琛屼笉鍙负绌?);
/*      */     }
/* 1072 */     if (ad11.getAae009() == null) {
/* 1073 */       throw new AppException("鏀舵浜哄紑鎴峰悕涓嶅彲涓虹┖");
/*      */     }
/* 1075 */     if (ad11.getAae010() == null) {
/* 1076 */       throw new AppException("鏀舵浜哄紑鎴疯处鍙蜂笉鍙负绌?);
/*      */     }
/* 1078 */     cz614DTO.setReceaccname(ad11.getAae009());
/* 1079 */     cz614DTO.setRecebankacc(ad11.getAae010());
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1084 */     String aae008 = "";
/* 1085 */     String sql = "select sbp_public.f_Get_Codeview('AAE008','" + ad11.getAae008() + "') aae008 from dual";
/* 1086 */     CommonQueryBS query = new CommonQueryBS();
/* 1087 */     query.setConnection(sess.connection());
/* 1088 */     query.setQuerySQL(sql);
/* 1089 */     Vector<?> vector = query.query();
/* 1090 */     Iterator<?> iterator = vector.iterator();
/* 1091 */     if (iterator.hasNext()) {
/* 1092 */       HashMap tmp = (HashMap)iterator.next();
/* 1093 */       if (tmp.get("aae008") != null)
/* 1094 */         aae008 = tmp.get("aae008").toString(); 
/*      */     } 
/* 1096 */     cz614DTO.setRecebanknodename(aae008);
/* 1097 */     cz614DTO.setRecebanknodecode("4");
/* 1098 */     cz614DTO.setMoney(dto.getEad031());
/*      */     
/* 1100 */     StringBuffer remark = new StringBuffer(SysUtil.getCacheCurrentUser().getUser().getUserid());
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1105 */     remark.append(" ");
/* 1106 */     remark.append(remarkStr);
/* 1107 */     cz614DTO.setRemark(remark.toString());
/* 1108 */     cz614DTO.setBalanceproject(balanceproject);
/* 1109 */     cz614DTO.setPaymenttype("0202");
/*      */     
/* 1111 */     cz614DTO.setIsend("0");
/*      */     
/* 1113 */     return FinanceCZ614Trade(cz614DTO);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Long FinanceCZ614TradeZS(List<Ad10DTO> Ad10list, String aae008, String aae009, String aae010) throws AppException {
/* 1123 */     HBSession sess = HBUtil.getHBSession();
/* 1124 */     sess.flush();
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1129 */     Long ezd001 = Long.valueOf(HBUtil.getSequence("SQ_EZD001"));
/* 1130 */     Date transdate = HBUtil.getSysdate();
/* 1131 */     SimpleDateFormat df = new SimpleDateFormat("hh:mm:ss");
/*      */     
/* 1133 */     Adf7 adf7 = new Adf7();
/* 1134 */     adf7.setRecebanknodename(aae008);
/* 1135 */     adf7.setReceaccname(aae009);
/* 1136 */     adf7.setRecebankacc(aae010);
/* 1137 */     adf7.setRecebanknodecode("4");
/* 1138 */     StringBuffer remark = new StringBuffer(SysUtil.getCacheCurrentUser().getUser().getUserid());
/* 1139 */     remark.append(" 閫€璐?);
/* 1140 */     adf7.setRemark(remark.toString());
/* 1141 */     if (!((Ad10DTO)Ad10list.get(0)).getAae140().equals("20")) {
/* 1142 */       adf7.setBalanceproject("2011-090001-000001-001");
/* 1143 */       remark.append("-鍏昏€?);
/*      */     } else {
/* 1145 */       adf7.setBalanceproject("2011-090001-000006");
/* 1146 */       remark.append("-鍖荤枟");
/*      */     } 
/* 1148 */     adf7.setPaymenttype("0202");
/* 1149 */     adf7.setIsend("0");
/*      */     
/* 1151 */     adf7.setEzd001(ezd001);
/* 1152 */     adf7.setTranscode("CZ614");
/* 1153 */     String transno = "TNO" + DateUtil.dateToCompactString(transdate) + Long.parseLong(HBUtil.getSequence("CZ_ID_SEQ"));
/* 1154 */     adf7.setTransno(transno);
/* 1155 */     adf7.setTransdate(transdate);
/* 1156 */     adf7.setProcdate(transdate);
/*      */     
/* 1158 */     Long opseno = new Long(OpLogManager.getOpseno());
/* 1159 */     adf7.setEae024("0");
/* 1160 */     adf7.setOpseno(opseno);
/* 1161 */     Long aac001 = Long.valueOf(0L);
/* 1162 */     double money = 0.0D;
/* 1163 */     for (Ad10DTO ad10 : Ad10list) {
/* 1164 */       Adf8 adf8 = new Adf8();
/* 1165 */       Adf8Id adf8id = new Adf8Id();
/* 1166 */       adf8id.setEad001(ad10.getEad001());
/* 1167 */       adf8id.setEzd001(ezd001);
/* 1168 */       adf8.setId(adf8id);
/* 1169 */       adf8.setEad031(ad10.getEad168());
/* 1170 */       money += ad10.getEad168().doubleValue();
/* 1171 */       sess.save(adf8);
/* 1172 */       aac001 = ad10.getAac001();
/*      */     } 
/*      */     
/* 1175 */     Ac01 ac01 = (Ac01)sess.load(Ac01.class, aac001);
/* 1176 */     remark.append("-");
/* 1177 */     remark.append(ac01.getAac003());
/*      */     
/* 1179 */     adf7.setMoney(Double.valueOf(-money));
/* 1180 */     sess.save(adf7);
/* 1181 */     sess.flush();
/*      */ 
/*      */     
/* 1184 */     if (adf7.getMoney().doubleValue() > 0.0D) {
/*      */       
/* 1186 */       RequestMessage rm = new RequestMessage();
/* 1187 */       String xml = rm.CZ614(ezd001);
/* 1188 */       ResponseMessage rms = new ResponseMessage();
/* 1189 */       rms.setXml(xml);
/* 1190 */       String eaz052s = rms.fromXmlByPay();
/*      */       
/* 1192 */       if (eaz052s == null || eaz052s == "") {
/* 1193 */         throw new AppException("鏁版嵁浼犺緭閿欒");
/*      */       }
/*      */       
/* 1196 */       adf7.setVouno(eaz052s);
/*      */     } 
/*      */     
/* 1199 */     sess.update(adf7);
/* 1200 */     sess.flush();
/*      */     
/* 1202 */     return ezd001;
/*      */   }
/*      */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\zerobalance\FinanceTradeInterface2.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
