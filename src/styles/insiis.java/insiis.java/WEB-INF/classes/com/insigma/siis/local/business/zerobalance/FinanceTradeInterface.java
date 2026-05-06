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
/*      */ import java.util.Calendar;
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
/*      */ public class FinanceTradeInterface
/*      */   extends BSSupport
/*      */ {
/*      */   public void income(Long ead001, String flag) throws AppException {
/*   65 */     HBSession sess = HBUtil.getHBSession();
/*      */ 
/*      */     
/*   68 */     String CZ615CTRL = HBUtil.getValueFromTab("aaa005", "aa01", 
/*   69 */         "aaa001='CZ615CTRL'");
/*      */     
/*   71 */     if (CZ615CTRL.equals("1")) {
/*   72 */       if (flag.equals("0")) {
/*   73 */         Query query = sess.createQuery(
/*   74 */             "from Ad10 a where a.ead001=:ead001 and a.ead136='0'")
/*   75 */           .setLong("ead001", ead001.longValue());
/*   76 */         List<Ad10> list = query.list();
/*   77 */         if (list.size() < 0) {
/*   78 */           throw new AppException("璋冪敤璐㈡斂寰佹敹鎺ュ彛鍑洪敊锛氭湭鎵惧埌鐩稿簲鐨勫緛鏀舵暟鎹?);
/*      */         }
/*   80 */         Ad10 ad10 = list.get(0);
/*   81 */         String check = (new FundEntryBySelfBS()).checkFinanceSet(
/*   82 */             ad10.getAaa121());
/*   83 */         if (check.equalsIgnoreCase("0")) {
/*   84 */           throw new AppException("涓嶅厑璁歌涓氬姟浼犺緭璐㈡斂");
/*      */         }
/*   86 */         RequestMessage rm = new RequestMessage();
/*   87 */         Ad10DTOS ad10dtos = new Ad10DTOS();
/*   88 */         BeanUtil.propertyCopy(ad10, ad10dtos);
/*   89 */         ad10dtos.setAac001(ad10.getAac001().longValue());
/*   90 */         ad10dtos.setEad001(ad10.getEad001().longValue());
/*   91 */         rm.setDtos(ad10dtos);
/*   92 */         String xml = rm.toXmlls();
/*   93 */         if (CZ615CTRL.equals("1")) {
/*   94 */           ResponseMessage rms = new ResponseMessage();
/*   95 */           rms.setXml(xml);
/*   96 */           String ezd404 = rms.fromXmlByPayr();
/*   97 */           if (ezd404 == null || ezd404 == "") {
/*   98 */             throw new AppException("鏁版嵁浼犺緭閿欒");
/*      */           }
/*  100 */           ad10.setEzd404(ezd404);
/*  101 */           ad10.setEzd402("1");
/*  102 */           sess.update(ad10);
/*      */         }
/*      */       
/*      */       } else {
/*      */         
/*  107 */         Query query = sess.createQuery(
/*  108 */             "from Ad11 a where a.ead001=:ead001 and a.aae117='0'")
/*  109 */           .setLong("ead001", ead001.longValue());
/*  110 */         List<Ad11> list = query.list();
/*  111 */         if (list.size() < 0) {
/*  112 */           throw new AppException("璋冪敤璐㈡斂寰佹敹鎺ュ彛鍑洪敊锛氭湭鎵惧埌鐩稿簲鐨勫緛鏀舵暟鎹?);
/*      */         }
/*  114 */         Ad11 ad11 = list.get(0);
/*  115 */         RequestMessage rm = new RequestMessage();
/*  116 */         Ad10DTOS ad10dtos = new Ad10DTOS();
/*  117 */         BeanUtil.propertyCopy(ad11, ad10dtos);
/*  118 */         String aae140 = "0";
/*  119 */         if (ad11.getAaa121().equals("T20020") || ad11.getAaa121().equals("T20025")) {
/*  120 */           aae140 = "12";
/*  121 */         } else if (ad11.getAaa121().equals("A21004")) {
/*  122 */           aae140 = "10";
/*      */         } else {
/*  124 */           throw new AppException("璇ヤ笟鍔′笉鍏佽浼犺緭璐㈡斂");
/*      */         } 
/*  126 */         String check = (new FundEntryBySelfBS()).checkFinanceSet(
/*  127 */             ad11.getAaa121());
/*  128 */         if (check.equalsIgnoreCase("0")) {
/*  129 */           throw new AppException("涓嶅厑璁歌涓氬姟浼犺緭璐㈡斂");
/*      */         }
/*  131 */         ad10dtos.setAae140(aae140);
/*  132 */         ad10dtos.setEad168(Double.valueOf(0.0D - ad11.getEad031().doubleValue()));
/*  133 */         ad10dtos.setAac001(ad11.getAac001().longValue());
/*  134 */         ad10dtos.setAaa121(ad11.getAaa121());
/*  135 */         ad10dtos.setEad001(ad11.getEad001().longValue());
/*  136 */         rm.setDtos(ad10dtos);
/*  137 */         String xml = rm.toXmlls();
/*  138 */         if (CZ615CTRL.equals("1")) {
/*  139 */           ResponseMessage rms = new ResponseMessage();
/*  140 */           rms.setXml(xml);
/*  141 */           String ezd404 = rms.fromXmlByPayr();
/*  142 */           if (ezd404 == null || ezd404 == "") {
/*  143 */             throw new AppException("鏁版嵁浼犺緭閿欒");
/*      */           }
/*  145 */           ad11.setEzd404(ezd404);
/*  146 */           sess.update(ad11);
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
/*  161 */     HBSession sess = HBUtil.getHBSession();
/*  162 */     Long opseno = new Long(OpLogManager.getOpseno());
/*  163 */     sess.flush();
/*  164 */     Adf2 adf2 = new Adf2();
/*  165 */     if (aaz001 == null || aaz001.longValue() == 0L) {
/*  166 */       Ac01 ac01 = (Ac01)sess.load(Ac01.class, aac001);
/*  167 */       adf2.setAac001(ac01.getAac001());
/*  168 */       adf2.setAac003(ac01.getAac003());
/*  169 */       adf2.setEac001(ac01.getEac001());
/*  170 */       adf2.setAae135(ac01.getAae135());
/*      */     } else {
/*  172 */       Ab01 ab01 = (Ab01)sess.load(Ab01.class, aaz001);
/*  173 */       Ae10 ae10 = sess.createQuery("from Ae10 a where a.aaz001=:aaz001").setLong("aaz001", aaz001.longValue()).list().get(0);
/*  174 */       adf2.setAac001(Long.valueOf(0L));
/*  175 */       adf2.setAaz001(ab01.getAaz001());
/*  176 */       adf2.setAac003(ae10.getAab004());
/*  177 */       adf2.setEac001(ab01.getAab001());
/*  178 */       adf2.setAae135(ab01.getAab001());
/*      */     } 
/*      */     
/*  181 */     Long ezd001 = Long.valueOf(HBUtil.getSequence("SQ_EZD001"));
/*  182 */     adf2.setEzd001(ezd001);
/*  183 */     adf2.setEzd006("1");
/*  184 */     adf2.setEzd002(Long.valueOf(0L));
/*  185 */     adf2.setEzd003(Double.valueOf(0.0D));
/*      */     
/*  187 */     sess.flush();
/*      */     
/*  189 */     if (eab009 == null || eab009.equals("")) {
/*  190 */       adf2.setEzd005("090001");
/*      */     } else {
/*      */       try {
/*  193 */         CallableStatement proc = null;
/*  194 */         proc = sess.connection().prepareCall("{ call SBP_FINANCE.p_getEab009(?,?,?,?,?) }");
/*  195 */         proc.setLong(1, aac001.longValue());
/*  196 */         proc.setString(2, eab009);
/*  197 */         proc.registerOutParameter(3, 12);
/*  198 */         proc.registerOutParameter(4, 4);
/*  199 */         proc.registerOutParameter(5, 12);
/*  200 */         proc.execute();
/*  201 */         eab009 = proc.getString(3);
/*  202 */         Integer ret = Integer.valueOf(proc.getInt(4));
/*  203 */         String msg = proc.getString(5);
/*  204 */         if (ret.intValue() == -1) {
/*  205 */           throw new AppException(msg);
/*      */         }
/*  207 */       } catch (Exception e) {
/*  208 */         throw new AppException("鏌ヨ浜哄憳鎵€灞為晣琛楀嚭閿欙紒\n", e);
/*      */       } 
/*      */       
/*  211 */       if (eab009 != null && !eab009.equals("")) {
/*  212 */         adf2.setEzd005(eab009);
/*      */       } else {
/*      */         
/*  215 */         adf2.setEzd005("090001");
/*      */       } 
/*      */     } 
/*      */ 
/*      */     
/*  220 */     if (!adf2.getEzd005().equals("090001")) {
/*  221 */       adf2.setEzd006("0");
/*      */     }
/*  223 */     adf2.setAae036(HBUtil.getSysdate());
/*      */     
/*  225 */     adf2.setEzd004(DateUtil.addDays(HBUtil.getSysdate(), 31));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  235 */     adf2.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  236 */     adf2.setEaz101(adf2.getAae135());
/*  237 */     adf2.setAaz001(aaz001);
/*  238 */     Long num = Long.valueOf(0L);
/*  239 */     Double money = Double.valueOf(0.0D);
/*  240 */     for (FinanceTradeInterfaceDTO i : list) {
/*  241 */       if (i.getFlag().equals("0")) {
/*  242 */         Adf3 adf3 = new Adf3();
/*  243 */         adf3.setEad001(i.getEad001());
/*  244 */         adf3.setEzd001(adf2.getEzd001());
/*  245 */         adf3.setEad130("0");
/*  246 */         Ad10 ad10 = (Ad10)sess.load(Ad10.class, i.getEad001());
/*  247 */         adf3.setAaa121(ad10.getAaa121());
/*  248 */         adf3.setAae140(ad10.getAae140());
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  253 */         if (ad10.getEzd407() != null) {
/*  254 */           adf2.setEzd004(ad10.getEzd407());
/*      */         }
/*      */         
/*  257 */         adf2.setEzd004(DateUtil.addDays(adf2.getEzd004(), 1));
/*  258 */         String ezd010 = "";
/*  259 */         Long aaz289 = Long.valueOf(0L);
/*  260 */         if (adf3.getAae140().equals("10")) {
/*  261 */           ezd010 = "0101";
/*  262 */           aaz289 = Long.valueOf(1001L);
/*  263 */         } else if (adf3.getAae140().equals("11")) {
/*  264 */           ezd010 = "0102";
/*  265 */           aaz289 = Long.valueOf(1101L);
/*  266 */         } else if (adf3.getAae140().equals("12")) {
/*  267 */           ezd010 = "0103";
/*  268 */           aaz289 = Long.valueOf(1201L);
/*  269 */         } else if (adf3.getAae140().equals("20")) {
/*  270 */           ezd010 = "0201";
/*  271 */           aaz289 = Long.valueOf(2001L);
/*  272 */         } else if (adf3.getAae140().equals("21")) {
/*  273 */           ezd010 = "0202";
/*  274 */           aaz289 = Long.valueOf(2101L);
/*  275 */         } else if (adf3.getAae140().equals("22")) {
/*  276 */           ezd010 = "0203";
/*  277 */           aaz289 = Long.valueOf(2201L);
/*  278 */         } else if (adf3.getAae140().equals("23")) {
/*  279 */           ezd010 = "0204";
/*  280 */           aaz289 = Long.valueOf(2301L);
/*  281 */         } else if (adf3.getAae140().equals("30")) {
/*  282 */           ezd010 = "0301";
/*  283 */           aaz289 = Long.valueOf(3001L);
/*  284 */         } else if (adf3.getAae140().equals("40")) {
/*  285 */           ezd010 = "0401";
/*  286 */           aaz289 = Long.valueOf(4001L);
/*  287 */         } else if (adf3.getAae140().equals("50")) {
/*  288 */           ezd010 = "0501";
/*  289 */           aaz289 = Long.valueOf(5001L);
/*      */         } 
/*  291 */         adf3.setEzd010(ezd010);
/*  292 */         adf3.setAaz289(aaz289);
/*  293 */         adf3.setEad168(ad10.getEad168());
/*  294 */         sess.save(adf3);
/*  295 */         num = Long.valueOf(num.longValue() + 1L);
/*  296 */         money = Double.valueOf(Arith.add(money.doubleValue(), adf3.getEad168().doubleValue()));
/*      */ 
/*      */         
/*  299 */         FeiShuiBS feishuibs = new FeiShuiBS();
/*  300 */         if (ad10.getAaa121().equals("T20022")) {
/*  301 */           feishuibs.save_shouru_dikou(ad10.getAaa121(), ad10.getAae002(), ad10.getAac001(), ad10.getAaz001(), adf3.getAae140(), adf3.getEad168(), i.getEad001().toString(), adf2.getEzd004(), adf2.getEzd001()); continue;
/*      */         } 
/*  303 */         if (feishuibs.getAaa121(adf3.getAaa121())) {
/*  304 */           feishuibs.save_shouru_cz22(i.getEad001().toString(), adf2.getEzd004(), adf2.getEzd001(), i.getFlag());
/*      */         }
/*      */ 
/*      */         
/*      */         continue;
/*      */       } 
/*      */       
/*  311 */       if (i.getFlag().equals("1")) {
/*  312 */         Adf3 adf3 = new Adf3();
/*  313 */         adf3.setEad001(i.getEad001());
/*  314 */         adf3.setEzd001(adf2.getEzd001());
/*  315 */         adf3.setEad130("1");
/*  316 */         Ad11 ad11 = (Ad11)sess.load(Ad11.class, i.getEad001());
/*  317 */         adf3.setAaa121(ad11.getAaa121());
/*  318 */         if (ad11.getAaa121().equals("A21004") || ad11.getAaa121().equals("I10046") || ad11.getAaa121().equals("I10009") || ad11.getAaa121().equals("A20126") || ad11.getAaa121().equals("A21009") || ad11.getAaa121().equals("A21006")) {
/*      */ 
/*      */ 
/*      */           
/*  322 */           adf3.setAae140("10");
/*  323 */           adf3.setEzd010("0101");
/*  324 */           adf3.setAaz289(Long.valueOf(1001L));
/*  325 */         } else if (ad11.getAaa121().equals("I10052")) {
/*  326 */           adf3.setAae140("11");
/*  327 */           adf3.setEzd010("0102");
/*  328 */           adf3.setAaz289(Long.valueOf(1101L));
/*  329 */         } else if (ad11.getAaa121().equals("T20020") || ad11.getAaa121().equals("T20025") || ad11.getAaa121().equals("T20011") || 
/*  330 */           ad11.getAaa121().equals("T20022") || ad11.getAaa121().equals("T20023") || ad11.getAaa121().equals("T20009") || 
/*  331 */           ad11.getAaa121().equals("T20012") || ad11.getAaa121().equals("T20026")) {
/*  332 */           adf3.setAae140("12");
/*  333 */           adf3.setEzd010("1103");
/*  334 */           adf3.setAaz289(Long.valueOf(1201L));
/*  335 */         } else if (ad11.getAaa121().equals("A20127") || ad11.getAaa121().equals("K10003") || ad11.getAaa121().equals("K10002") || 
/*  336 */           ad11.getAaa121().equals("K10091") || ad11.getAaa121().equals("K10092") || ad11.getAaa121().equals("K10093")) {
/*  337 */           adf3.setAae140("20");
/*  338 */           adf3.setEzd010("1201");
/*  339 */           adf3.setAaz289(Long.valueOf(2001L));
/*  340 */         } else if (ad11.getAaa121().equals("N10003") || ad11.getAaa121().equals("N10091") || ad11.getAaa121().equals("N10092") || 
/*  341 */           ad11.getAaa121().equals("N10093")) {
/*  342 */           adf3.setAae140("25");
/*  343 */           adf3.setEzd010("1206");
/*  344 */           adf3.setAaz289(Long.valueOf(2501L));
/*  345 */         } else if (ad11.getAaa121().equals("T20028")) {
/*  346 */           Query query = sess.createQuery("select a from Acd8 a where a.aac001=:aac001 and a.ead001=:ead001");
/*  347 */           query.setLong("aac001", aac001.longValue());
/*  348 */           query.setLong("ead001", i.getEad001().longValue());
/*  349 */           List<Acd8> list_Acd8 = query.list();
/*  350 */           if (list_Acd8.size() != 1) {
/*  351 */             throw new AppException("鍒ゆ柇鏀跺洖瀵瑰簲璐㈡斂闄╃绫诲瀷鍑洪敊锛?);
/*      */           }
/*  353 */           Acd8 acd8 = list_Acd8.get(0);
/*  354 */           adf3.setAae140(acd8.getEae003());
/*  355 */           if (acd8.getEae003().equals("90")) {
/*  356 */             adf3.setEzd010("1101");
/*  357 */             adf3.setAaz289(Long.valueOf(1001L));
/*  358 */           } else if (acd8.getEae003().equals("91")) {
/*  359 */             adf3.setEzd010("1102");
/*  360 */             adf3.setAaz289(Long.valueOf(1101L));
/*  361 */           } else if (acd8.getEae003().equals("92")) {
/*  362 */             adf3.setEzd010("1607");
/*  363 */             adf3.setAaz289(Long.valueOf(0L));
/*  364 */           } else if (acd8.getEae003().equals("93")) {
/*  365 */             adf3.setEzd010("1301");
/*  366 */             adf3.setAaz289(Long.valueOf(0L));
/*      */           
/*      */           }
/*      */ 
/*      */         
/*      */         }
/*      */         else {
/*      */           
/*  374 */           throw new AppException("鍒ゆ柇鏀跺洖瀵瑰簲璐㈡斂闄╃绫诲瀷鍑洪敊锛?);
/*      */         } 
/*  376 */         adf3.setEad168(Double.valueOf(-ad11.getEad031().doubleValue()));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  382 */         num = Long.valueOf(num.longValue() + 1L);
/*  383 */         money = Double.valueOf(Arith.add(money.doubleValue(), adf3.getEad168().doubleValue()));
/*  384 */         sess.save(adf3);
/*  385 */         sess.flush();
/*      */ 
/*      */ 
/*      */         
/*  389 */         FeiShuiBS feishuibs = new FeiShuiBS();
/*  390 */         if (ad11.getAaa121().equals("T20022")) {
/*  391 */           feishuibs.save_shouru_dikou(ad11.getAaa121(), ad11.getAae002(), ad11.getAac001(), ad11.getAaz001(), adf3.getAae140(), adf3.getEad168(), i.getEad001().toString(), adf2.getEzd004(), adf2.getEzd001()); continue;
/*      */         } 
/*  393 */         if (feishuibs.getAaa121(adf3.getAaa121())) {
/*  394 */           feishuibs.save_shouru_cz22(i.getEad001().toString(), adf2.getEzd004(), adf2.getEzd001(), i.getFlag());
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
/*      */       
/*  446 */       throw new AppException("璐㈡斂寰佹敹鎺ュ彛鍑洪敊锛氭敹鏀爣蹇楅敊璇?);
/*      */     } 
/*      */     
/*  449 */     adf2.setEzd002(num);
/*  450 */     adf2.setEzd003(money);
/*  451 */     adf2.setEae024("0");
/*  452 */     adf2.setEzd007("0");
/*      */     
/*  454 */     if (money.doubleValue() <= 0.0D) {
/*  455 */       adf2.setEzd005("090001");
/*  456 */       adf2.setEzd006("1");
/*      */     } 
/*      */     
/*  459 */     adf2.setOpseno(opseno);
/*  460 */     sess.save(adf2);
/*  461 */     sess.flush();
/*      */ 
/*      */     
/*  464 */     (new FeiShuiBS()).update_cz22_aaa121(adf2.getEzd001());
/*      */ 
/*      */     
/*  467 */     String ezd404 = "330401003" + (new SysCal()).getOpym().toString().substring(0, 4) + ezd001;
/*  468 */     Adf2 adf2_update = (Adf2)sess.load(Adf2.class, ezd001);
/*  469 */     adf2_update.setEzd404(ezd404);
/*  470 */     sess.update(adf2_update);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  490 */     return ezd001;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Long FinanceCZ615Trade1(Long aac001, Long aaz001, List<FinanceTradeInterfaceDTO> list, String eab009) throws AppException {
/*  500 */     HBSession sess = HBUtil.getHBSession();
/*  501 */     Long opseno = new Long(OpLogManager.getOpseno());
/*  502 */     sess.flush();
/*  503 */     Adf2 adf2 = new Adf2();
/*  504 */     if (aaz001 == null || aaz001.longValue() == 0L) {
/*  505 */       Ac01 ac01 = (Ac01)sess.load(Ac01.class, aac001);
/*  506 */       adf2.setAac001(ac01.getAac001());
/*  507 */       adf2.setAac003(ac01.getAac003());
/*  508 */       adf2.setEac001(ac01.getEac001());
/*  509 */       adf2.setAae135(ac01.getAae135());
/*      */     } else {
/*  511 */       Kb01 kb01 = (Kb01)sess.load(Kb01.class, aaz001);
/*  512 */       adf2.setAac001(Long.valueOf(0L));
/*  513 */       adf2.setAaz001(kb01.getAaz107());
/*  514 */       adf2.setAac003(kb01.getAae044());
/*  515 */       adf2.setEac001(kb01.getAkb020());
/*  516 */       adf2.setAae135(kb01.getAkb020());
/*      */     } 
/*      */     
/*  519 */     Long ezd001 = Long.valueOf(HBUtil.getSequence("SQ_EZD001"));
/*  520 */     adf2.setEzd001(ezd001);
/*  521 */     adf2.setEzd006("1");
/*  522 */     adf2.setEzd002(Long.valueOf(0L));
/*  523 */     adf2.setEzd003(Double.valueOf(0.0D));
/*      */     
/*  525 */     sess.flush();
/*      */     
/*  527 */     if (eab009 == null || eab009.equals("")) {
/*  528 */       adf2.setEzd005("090001");
/*      */     } else {
/*      */       try {
/*  531 */         CallableStatement proc = null;
/*  532 */         proc = sess.connection().prepareCall("{ call SBP_FINANCE.p_getEab009(?,?,?,?,?) }");
/*  533 */         proc.setLong(1, aac001.longValue());
/*  534 */         proc.setString(2, eab009);
/*  535 */         proc.registerOutParameter(3, 12);
/*  536 */         proc.registerOutParameter(4, 4);
/*  537 */         proc.registerOutParameter(5, 12);
/*  538 */         proc.execute();
/*  539 */         eab009 = proc.getString(3);
/*  540 */         Integer ret = Integer.valueOf(proc.getInt(4));
/*  541 */         String msg = proc.getString(5);
/*  542 */         if (ret.intValue() == -1) {
/*  543 */           throw new AppException(msg);
/*      */         }
/*  545 */       } catch (Exception e) {
/*  546 */         throw new AppException("鏌ヨ浜哄憳鎵€灞為晣琛楀嚭閿欙紒\n", e);
/*      */       } 
/*      */       
/*  549 */       if (eab009 != null && !eab009.equals("")) {
/*  550 */         adf2.setEzd005(eab009);
/*      */       } else {
/*      */         
/*  553 */         adf2.setEzd005("090001");
/*      */       } 
/*      */     } 
/*      */ 
/*      */     
/*  558 */     if (!adf2.getEzd005().equals("090001")) {
/*  559 */       adf2.setEzd006("0");
/*      */     }
/*  561 */     adf2.setAae036(HBUtil.getSysdate());
/*      */ 
/*      */ 
/*      */     
/*  565 */     Calendar calendar = Calendar.getInstance();
/*  566 */     calendar.setTime(new Date());
/*  567 */     calendar.add(2, 1);
/*  568 */     calendar.set(5, calendar.getActualMaximum(5));
/*  569 */     adf2.setEzd004(calendar.getTime());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  580 */     adf2.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  581 */     adf2.setEaz101(adf2.getAae135());
/*  582 */     adf2.setAaz001(aaz001);
/*  583 */     Long num = Long.valueOf(0L);
/*  584 */     Double money = Double.valueOf(0.0D);
/*  585 */     for (FinanceTradeInterfaceDTO i : list) {
/*  586 */       if (i.getFlag().equals("0")) {
/*  587 */         Adf3 adf3 = new Adf3();
/*  588 */         adf3.setEad001(i.getEad001());
/*  589 */         adf3.setEzd001(adf2.getEzd001());
/*  590 */         adf3.setEad130("0");
/*  591 */         Ad10 ad10 = (Ad10)sess.load(Ad10.class, i.getEad001());
/*  592 */         adf3.setAaa121(ad10.getAaa121());
/*  593 */         adf3.setAae140(ad10.getAae140());
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  598 */         if (ad10.getEzd407() != null) {
/*  599 */           adf2.setEzd004(ad10.getEzd407());
/*      */         }
/*      */         
/*  602 */         adf2.setEzd004(DateUtil.addDays(adf2.getEzd004(), 1));
/*  603 */         String ezd010 = "";
/*  604 */         Long aaz289 = Long.valueOf(0L);
/*  605 */         if (adf3.getAae140().equals("10")) {
/*  606 */           ezd010 = "0101";
/*  607 */           aaz289 = Long.valueOf(1001L);
/*  608 */         } else if (adf3.getAae140().equals("11")) {
/*  609 */           ezd010 = "0102";
/*  610 */           aaz289 = Long.valueOf(1101L);
/*  611 */         } else if (adf3.getAae140().equals("12")) {
/*  612 */           ezd010 = "0103";
/*  613 */           aaz289 = Long.valueOf(1201L);
/*  614 */         } else if (adf3.getAae140().equals("20")) {
/*  615 */           ezd010 = "0201";
/*  616 */           aaz289 = Long.valueOf(2001L);
/*  617 */         } else if (adf3.getAae140().equals("21")) {
/*  618 */           ezd010 = "0202";
/*  619 */           aaz289 = Long.valueOf(2101L);
/*  620 */         } else if (adf3.getAae140().equals("22")) {
/*  621 */           ezd010 = "0203";
/*  622 */           aaz289 = Long.valueOf(2201L);
/*  623 */         } else if (adf3.getAae140().equals("23")) {
/*  624 */           ezd010 = "0204";
/*  625 */           aaz289 = Long.valueOf(2301L);
/*  626 */         } else if (adf3.getAae140().equals("30")) {
/*  627 */           ezd010 = "0301";
/*  628 */           aaz289 = Long.valueOf(3001L);
/*  629 */         } else if (adf3.getAae140().equals("40")) {
/*  630 */           ezd010 = "0401";
/*  631 */           aaz289 = Long.valueOf(4001L);
/*  632 */         } else if (adf3.getAae140().equals("50")) {
/*  633 */           ezd010 = "0501";
/*  634 */           aaz289 = Long.valueOf(5001L);
/*      */         } 
/*  636 */         adf3.setEzd010(ezd010);
/*  637 */         adf3.setAaz289(aaz289);
/*  638 */         adf3.setEad168(ad10.getEad168());
/*  639 */         sess.save(adf3);
/*  640 */         num = Long.valueOf(num.longValue() + 1L);
/*  641 */         money = Double.valueOf(Arith.add(money.doubleValue(), adf3.getEad168().doubleValue()));
/*      */ 
/*      */         
/*  644 */         FeiShuiBS feishuibs = new FeiShuiBS();
/*  645 */         if (ad10.getAaa121().equals("T20022")) {
/*  646 */           feishuibs.save_shouru_dikou(ad10.getAaa121(), ad10.getAae002(), ad10.getAac001(), ad10.getAaz001(), adf3.getAae140(), adf3.getEad168(), i.getEad001().toString(), adf2.getEzd004(), adf2.getEzd001()); continue;
/*      */         } 
/*  648 */         if (feishuibs.getAaa121(adf3.getAaa121())) {
/*  649 */           feishuibs.save_shouru_cz22(i.getEad001().toString(), adf2.getEzd004(), adf2.getEzd001(), i.getFlag());
/*      */         }
/*      */         
/*      */         continue;
/*      */       } 
/*  654 */       if (i.getFlag().equals("1")) {
/*  655 */         Adf3 adf3 = new Adf3();
/*  656 */         adf3.setEad001(i.getEad001());
/*  657 */         adf3.setEzd001(adf2.getEzd001());
/*  658 */         adf3.setEad130("1");
/*  659 */         Ad11 ad11 = (Ad11)sess.load(Ad11.class, i.getEad001());
/*  660 */         adf3.setAaa121(ad11.getAaa121());
/*  661 */         if (ad11.getAaa121().equals("A21004") || ad11.getAaa121().equals("K10003") || ad11.getAaa121().equals("I10046") || ad11.getAaa121().equals("I10009") || ad11.getAaa121().equals("A20126") || ad11.getAaa121().equals("A21009")) {
/*      */ 
/*      */ 
/*      */           
/*  665 */           adf3.setAae140("10");
/*  666 */           adf3.setEzd010("0101");
/*  667 */           adf3.setAaz289(Long.valueOf(1001L));
/*  668 */         } else if (ad11.getAaa121().equals("I10052")) {
/*  669 */           adf3.setAae140("11");
/*  670 */           adf3.setEzd010("0102");
/*  671 */           adf3.setAaz289(Long.valueOf(1101L));
/*  672 */         } else if (ad11.getAaa121().equals("T20020") || ad11.getAaa121().equals("T20025") || ad11.getAaa121().equals("T20011") || ad11.getAaa121().equals("T20022")) {
/*  673 */           adf3.setAae140("12");
/*  674 */           adf3.setEzd010("1103");
/*  675 */           adf3.setAaz289(Long.valueOf(1201L));
/*  676 */         } else if (ad11.getAaa121().equals("A20127") || ad11.getAaa121().equals("K10070") || ad11.getAaa121().equals("K10078")) {
/*  677 */           adf3.setAae140("20");
/*  678 */           adf3.setEzd010("1201");
/*  679 */           adf3.setAaz289(Long.valueOf(2001L));
/*  680 */         } else if (ad11.getAaa121().equals("T20028")) {
/*  681 */           Query query = sess.createQuery("select a from Acd8 a where a.aac001=:aac001 and a.ead001=:ead001");
/*  682 */           query.setLong("aac001", aac001.longValue());
/*  683 */           query.setLong("ead001", i.getEad001().longValue());
/*  684 */           List<Acd8> list_Acd8 = query.list();
/*  685 */           if (list_Acd8.size() != 1) {
/*  686 */             throw new AppException("鍒ゆ柇鏀跺洖瀵瑰簲璐㈡斂闄╃绫诲瀷鍑洪敊锛?);
/*      */           }
/*  688 */           Acd8 acd8 = list_Acd8.get(0);
/*  689 */           adf3.setAae140(acd8.getEae003());
/*  690 */           if (acd8.getEae003().equals("90")) {
/*  691 */             adf3.setEzd010("1101");
/*  692 */             adf3.setAaz289(Long.valueOf(1001L));
/*  693 */           } else if (acd8.getEae003().equals("91")) {
/*  694 */             adf3.setEzd010("1102");
/*  695 */             adf3.setAaz289(Long.valueOf(1101L));
/*  696 */           } else if (acd8.getEae003().equals("92")) {
/*  697 */             adf3.setEzd010("1607");
/*  698 */             adf3.setAaz289(Long.valueOf(0L));
/*  699 */           } else if (acd8.getEae003().equals("93")) {
/*  700 */             adf3.setEzd010("1301");
/*  701 */             adf3.setAaz289(Long.valueOf(0L));
/*      */           
/*      */           }
/*      */ 
/*      */         
/*      */         }
/*      */         else {
/*      */           
/*  709 */           throw new AppException("鍒ゆ柇鏀跺洖瀵瑰簲璐㈡斂闄╃绫诲瀷鍑洪敊锛?);
/*      */         } 
/*  711 */         adf3.setEad168(Double.valueOf(-ad11.getEad031().doubleValue()));
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  716 */         num = Long.valueOf(num.longValue() + 1L);
/*  717 */         money = Double.valueOf(Arith.add(money.doubleValue(), adf3.getEad168().doubleValue()));
/*  718 */         sess.save(adf3);
/*  719 */         sess.flush();
/*      */ 
/*      */ 
/*      */         
/*  723 */         FeiShuiBS feishuibs = new FeiShuiBS();
/*  724 */         if (ad11.getAaa121().equals("T20022")) {
/*  725 */           feishuibs.save_shouru_dikou(ad11.getAaa121(), ad11.getAae002(), ad11.getAac001(), ad11.getAaz001(), adf3.getAae140(), adf3.getEad168(), i.getEad001().toString(), adf2.getEzd004(), adf2.getEzd001()); continue;
/*      */         } 
/*  727 */         if (feishuibs.getAaa121(adf3.getAaa121())) {
/*  728 */           feishuibs.save_shouru_cz22(i.getEad001().toString(), adf2.getEzd004(), adf2.getEzd001(), i.getFlag());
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
/*  779 */       throw new AppException("璐㈡斂寰佹敹鎺ュ彛鍑洪敊锛氭敹鏀爣蹇楅敊璇?);
/*      */     } 
/*      */     
/*  782 */     adf2.setEzd002(num);
/*  783 */     adf2.setEzd003(money);
/*  784 */     adf2.setEae024("0");
/*  785 */     adf2.setEzd007("0");
/*      */     
/*  787 */     if (money.doubleValue() <= 0.0D) {
/*  788 */       adf2.setEzd005("090001");
/*  789 */       adf2.setEzd006("1");
/*      */     } 
/*      */     
/*  792 */     adf2.setOpseno(opseno);
/*  793 */     sess.save(adf2);
/*  794 */     sess.flush();
/*      */ 
/*      */     
/*  797 */     (new FeiShuiBS()).update_cz22_aaa121(adf2.getEzd001());
/*      */ 
/*      */     
/*  800 */     String ezd404 = "330401003" + (new SysCal()).getOpym().toString().substring(0, 4) + ezd001;
/*  801 */     Adf2 adf2_update = (Adf2)sess.load(Adf2.class, ezd001);
/*  802 */     adf2_update.setEzd404(ezd404);
/*  803 */     sess.update(adf2_update);
/*      */ 
/*      */ 
/*      */     
/*  807 */     String CZ615CTRL = HBUtil.getValueFromTab("aaa005", "aa01", "aaa001='CZ615CTRL'");
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  823 */     return ezd001;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean isCZ614CTRL(String aaa121) throws AppException {
/*  832 */     boolean flag = false;
/*  833 */     HBSession session = HBUtil.getHBSession();
/*  834 */     Query query = session.createQuery("select a.aaa005 from Aa01 a where a.aaa001 ='CZ614CTRL' ");
/*  835 */     List<String> list = query.list();
/*  836 */     String s = list.get(0);
/*  837 */     String[] a = s.split(","); byte b; int i; String[] arrayOfString1;
/*  838 */     for (i = (arrayOfString1 = a).length, b = 0; b < i; ) { String str = arrayOfString1[b];
/*  839 */       if (str.equalsIgnoreCase(aaa121)) {
/*  840 */         flag = true; break;
/*      */       } 
/*      */       b++; }
/*      */     
/*  844 */     return flag;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String sendCZ614(Ad11DTOS ad11dtos) throws AppException {
/*  852 */     RequestMessage rm = new RequestMessage();
/*  853 */     rm.setDto(ad11dtos);
/*  854 */     String xml = rm.toXml();
/*  855 */     ResponseMessage rms = new ResponseMessage();
/*  856 */     rms.setXml(xml);
/*  857 */     String eaz052s = rms.fromXmlByPay();
/*  858 */     if (eaz052s == null || eaz052s == "") {
/*  859 */       throw new AppException("鏁版嵁浼犺緭閿欒");
/*      */     }
/*  861 */     return eaz052s;
/*      */   }
/*      */ 
/*      */   
/*      */   public Long FinanceCZ614Trade(Long ead001) throws AppException {
/*  866 */     HBSession sess = HBUtil.getHBSession();
/*  867 */     sess.flush();
/*  868 */     Ad11 ad11 = (Ad11)sess.load(Ad11.class, ead001);
/*  869 */     CZ614DTO cz614DTO = new CZ614DTO();
/*  870 */     BeanUtil.propertyCopy(ad11, cz614DTO);
/*  871 */     List<Ad11DTO> list = new ArrayList<Ad11DTO>();
/*  872 */     Ad11DTO dto = new Ad11DTO();
/*  873 */     dto.setEad001(ad11.getEad001());
/*  874 */     dto.setEad031(ad11.getEad031());
/*  875 */     list.add(dto);
/*  876 */     cz614DTO.setList(list);
/*  877 */     if (ad11.getAae145().equals("51") || ad11.getAae145().equals("11") || ad11.getAae145().equals("21")) {
/*  878 */       if (ad11.getAae008() == null) {
/*  879 */         throw new AppException("鏀舵浜哄紑鎴烽摱琛屼笉鍙负绌?);
/*      */       }
/*  881 */       if (ad11.getAae009() == null) {
/*  882 */         throw new AppException("鏀舵浜哄紑鎴峰悕涓嶅彲涓虹┖");
/*      */       }
/*  884 */       if (ad11.getAae010() == null) {
/*  885 */         throw new AppException("鏀舵浜哄紑鎴疯处鍙蜂笉鍙负绌?);
/*      */       }
/*  887 */       cz614DTO.setReceaccname(ad11.getAae009());
/*  888 */       cz614DTO.setRecebankacc(ad11.getAae010());
/*  889 */       Ab52 ab52 = (Ab52)sess.load(Ab52.class, ad11.getAae008());
/*  890 */       cz614DTO.setRecebanknodename(ab52.getEaz073());
/*  891 */       cz614DTO.setRecebanknodecode("4");
/*      */     } else {
/*  893 */       cz614DTO.setReceaccname("null");
/*  894 */       cz614DTO.setRecebankacc("null");
/*  895 */       cz614DTO.setRecebanknodename("null");
/*  896 */       cz614DTO.setRecebanknodecode("1");
/*  897 */       throw new AppException("鏀粯鏂瑰紡蹇呴』涓鸿浆璐︼紒");
/*      */     } 
/*  899 */     cz614DTO.setMoney(dto.getEad031());
/*      */     
/*  901 */     StringBuffer remark = new StringBuffer(SysUtil.getCacheCurrentUser().getUser().getUserid());
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  906 */     if (ad11.getAaa121().equals("A20034")) {
/*  907 */       remark.append(" 灞呮皯鍖讳繚閫€璐?);
/*  908 */     } else if (ad11.getAaa121().equals("K10017")) {
/*  909 */       remark.append(" 灞呮皯鍖讳繚琛€閫?);
/*  910 */     } else if (ad11.getAaa121().equals("A20068")) {
/*  911 */       remark.append(" 灞呮皯鍖讳繚鎻愮幇");
/*  912 */     } else if (ad11.getAaa121().equals("N20007")) {
/*  913 */       remark.append(" 灞呮皯鍖讳繚閫€璐?);
/*  914 */     } else if (ad11.getAaa121().equals("N10081")) {
/*  915 */       remark.append(" 灞呮皯鍖讳繚姘戞斂鏁戝姪");
/*  916 */     } else if (ad11.getAaa121().equals("N10082")) {
/*  917 */       remark.append(" 灞呮皯鍖讳繚姘戞斂浼樻姎");
/*  918 */     } else if (ad11.getAaa121().equals("N10083")) {
/*  919 */       remark.append(" 灞呮皯鍖讳繚娈嬬柧鏁戝姪");
/*      */     } else {
/*  921 */       remark.append(" 灞呮皯鍖讳繚鎶ラ攢");
/*      */     } 
/*      */     
/*  924 */     cz614DTO.setRemark(remark.toString());
/*  925 */     if ("N10081".equals(ad11.getAaa121()) || "K10086".equals(ad11.getAaa121())) {
/*      */       
/*  927 */       cz614DTO.setBalanceproject("090002##41508##1");
/*  928 */     } else if ("N10082".equals(ad11.getAaa121())) {
/*      */       
/*  930 */       cz614DTO.setBalanceproject("090002##41527##1");
/*  931 */     } else if ("N10083".equals(ad11.getAaa121())) {
/*      */       
/*  933 */       cz614DTO.setBalanceproject("090002##41526##1");
/*      */     } else {
/*      */       
/*  936 */       cz614DTO.setBalanceproject("090002##415030102##1");
/*      */     } 
/*  938 */     cz614DTO.setPaymenttype("0202");
/*      */ 
/*      */     
/*  941 */     cz614DTO.setIsend("0");
/*      */     
/*  943 */     return FinanceCZ614Trade(cz614DTO);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Long FinanceCZ614Trade(CZ614DTO cz614DTO) throws AppException {
/*  952 */     HBSession sess = HBUtil.getHBSession();
/*  953 */     Long ezd001 = Long.valueOf(HBUtil.getSequence("SQ_EZD001"));
/*  954 */     Date transdate = HBUtil.getSysdate();
/*  955 */     SimpleDateFormat df = new SimpleDateFormat("hh:mm:ss");
/*      */     
/*  957 */     Adf7 adf7 = new Adf7();
/*  958 */     BeanUtil.propertyCopy(cz614DTO, adf7);
/*  959 */     adf7.setEzd001(ezd001);
/*  960 */     adf7.setTranscode("CZ614");
/*  961 */     String transno = "TNO" + DateUtil.dateToCompactString(transdate) + Long.parseLong(HBUtil.getSequence("CZ_ID_SEQ"));
/*  962 */     adf7.setTransno(transno);
/*  963 */     adf7.setTransdate(transdate);
/*  964 */     adf7.setProcdate(transdate);
/*      */     
/*  966 */     Long opseno = new Long(OpLogManager.getOpseno());
/*  967 */     adf7.setEae024("0");
/*  968 */     adf7.setOpseno(opseno);
/*  969 */     sess.save(adf7);
/*      */     
/*  971 */     for (Ad11DTO dto : cz614DTO.getList()) {
/*  972 */       Adf8 adf8 = new Adf8();
/*  973 */       Adf8Id adf8id = new Adf8Id();
/*  974 */       adf8id.setEad001(dto.getEad001());
/*  975 */       adf8id.setEzd001(ezd001);
/*  976 */       adf8.setId(adf8id);
/*  977 */       adf8.setEad031(dto.getEad031());
/*  978 */       sess.save(adf8);
/*      */     } 
/*  980 */     sess.flush();
/*      */     
/*  982 */     if (adf7.getMoney().doubleValue() > 0.0D) {
/*      */       
/*  984 */       RequestMessage rm = new RequestMessage();
/*  985 */       String xml = rm.CZ614(ezd001);
/*  986 */       ResponseMessage rms = new ResponseMessage();
/*  987 */       rms.setXml(xml);
/*  988 */       String eaz052s = rms.fromXmlByPay();
/*      */       
/*  990 */       if (eaz052s == null || eaz052s == "") {
/*  991 */         throw new AppException("鏁版嵁浼犺緭閿欒");
/*      */       }
/*      */       
/*  994 */       adf7.setVouno(eaz052s);
/*      */     } 
/*      */     
/*  997 */     sess.update(adf7);
/*  998 */     sess.flush();
/*      */     
/* 1000 */     return ezd001;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Long FinanceCZ614Trade_nosend(CZ614DTO cz614DTO) throws AppException {
/* 1009 */     HBSession sess = HBUtil.getHBSession();
/* 1010 */     Long ezd001 = Long.valueOf(HBUtil.getSequence("SQ_EZD001"));
/* 1011 */     Date transdate = HBUtil.getSysdate();
/*      */ 
/*      */     
/* 1014 */     Adf7 adf7 = new Adf7();
/* 1015 */     BeanUtil.propertyCopy(cz614DTO, adf7);
/* 1016 */     adf7.setEzd001(ezd001);
/* 1017 */     adf7.setTranscode("CZ614");
/* 1018 */     String transno = "TNO" + DateUtil.dateToCompactString(transdate) + Long.parseLong(HBUtil.getSequence("CZ_ID_SEQ"));
/* 1019 */     adf7.setTransno(transno);
/* 1020 */     adf7.setTransdate(transdate);
/* 1021 */     adf7.setProcdate(transdate);
/*      */     
/* 1023 */     Long opseno = new Long(OpLogManager.getOpseno());
/* 1024 */     adf7.setEae024("0");
/* 1025 */     adf7.setOpseno(opseno);
/* 1026 */     sess.save(adf7);
/*      */     
/* 1028 */     for (Ad11DTO dto : cz614DTO.getList()) {
/* 1029 */       Adf8 adf8 = new Adf8();
/* 1030 */       Adf8Id adf8id = new Adf8Id();
/* 1031 */       adf8id.setEad001(dto.getEad001());
/* 1032 */       adf8id.setEzd001(ezd001);
/* 1033 */       adf8.setId(adf8id);
/* 1034 */       adf8.setEad031(dto.getEad031());
/* 1035 */       sess.save(adf8);
/*      */     } 
/* 1037 */     sess.flush();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1056 */     return ezd001;
/*      */   }
/*      */   
/*      */   public Long FinanceCZ614TradeJZ(Long ead001) throws AppException {
/* 1060 */     HBSession sess = HBUtil.getHBSession();
/* 1061 */     sess.flush();
/* 1062 */     Ad11 ad11 = (Ad11)sess.load(Ad11.class, ead001);
/* 1063 */     CZ614DTO cz614DTO = new CZ614DTO();
/* 1064 */     BeanUtil.propertyCopy(ad11, cz614DTO);
/* 1065 */     List<Ad11DTO> list = new ArrayList<Ad11DTO>();
/* 1066 */     Ad11DTO dto = new Ad11DTO();
/* 1067 */     dto.setEad001(ad11.getEad001());
/* 1068 */     dto.setEad031(ad11.getEad031());
/* 1069 */     list.add(dto);
/* 1070 */     cz614DTO.setList(list);
/* 1071 */     if (ad11.getAae145().equals("51") || ad11.getAae145().equals("11")) {
/* 1072 */       if (ad11.getAae008() == null) {
/* 1073 */         throw new AppException("鏀舵浜哄紑鎴烽摱琛屼笉鍙负绌?);
/*      */       }
/* 1075 */       if (ad11.getAae009() == null) {
/* 1076 */         throw new AppException("鏀舵浜哄紑鎴峰悕涓嶅彲涓虹┖");
/*      */       }
/* 1078 */       if (ad11.getAae010() == null) {
/* 1079 */         throw new AppException("鏀舵浜哄紑鎴疯处鍙蜂笉鍙负绌?);
/*      */       }
/* 1081 */       cz614DTO.setReceaccname(ad11.getAae009());
/* 1082 */       cz614DTO.setRecebankacc(ad11.getAae010());
/* 1083 */       Ab52 ab52 = (Ab52)sess.load(Ab52.class, ad11.getAae008());
/* 1084 */       cz614DTO.setRecebanknodename(ab52.getEaz073());
/* 1085 */       cz614DTO.setRecebanknodecode("4");
/*      */     } else {
/* 1087 */       cz614DTO.setReceaccname("null");
/* 1088 */       cz614DTO.setRecebankacc("null");
/* 1089 */       cz614DTO.setRecebanknodename("null");
/* 1090 */       cz614DTO.setRecebanknodecode("1");
/* 1091 */       throw new AppException("鏀粯鏂瑰紡蹇呴』涓鸿浆璐︼紒");
/*      */     } 
/* 1093 */     cz614DTO.setMoney(dto.getEad031());
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1098 */     StringBuffer remark = new StringBuffer("ff80808144ce4d5b0144ceda50e60122");
/*      */     
/* 1100 */     remark.append(" 鍖讳繚鏈堢粨绠?);
/* 1101 */     cz614DTO.setRemark(remark.toString());
/* 1102 */     if (ad11.getAaa121().equals("K10030")) {
/*      */       
/* 1104 */       cz614DTO.setBalanceproject("090002##415030101##1");
/* 1105 */     } else if (ad11.getAaa121().equals("K10058")) {
/*      */       
/* 1107 */       cz614DTO.setBalanceproject("090001##415010101##1");
/* 1108 */     } else if (ad11.getAaa121().equals("N10012")) {
/*      */       
/* 1110 */       cz614DTO.setBalanceproject("090002##415030102##1");
/* 1111 */     } else if (ad11.getAaa121().equals("K10071")) {
/*      */       
/* 1113 */       cz614DTO.setBalanceproject("090004##415060202##1");
/*      */     } 
/*      */     
/* 1116 */     cz614DTO.setPaymenttype("0201");
/*      */     
/* 1118 */     cz614DTO.setIsend("1");
/*      */     
/* 1120 */     return FinanceCZ614Trade(cz614DTO);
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
/* 1132 */     HBSession sess = HBUtil.getHBSession();
/* 1133 */     sess.flush();
/* 1134 */     Ad11 ad11 = (Ad11)sess.load(Ad11.class, ead001);
/* 1135 */     ad11.setAae117("7");
/* 1136 */     sess.update(ad11);
/*      */     
/* 1138 */     CZ614DTO cz614DTO = new CZ614DTO();
/* 1139 */     BeanUtil.propertyCopy(ad11, cz614DTO);
/* 1140 */     List<Ad11DTO> list = new ArrayList<Ad11DTO>();
/* 1141 */     Ad11DTO dto = new Ad11DTO();
/* 1142 */     dto.setEad001(ad11.getEad001());
/* 1143 */     dto.setEad031(ad11.getEad031());
/* 1144 */     list.add(dto);
/* 1145 */     cz614DTO.setList(list);
/*      */     
/* 1147 */     if (ad11.getAae008() == null) {
/* 1148 */       throw new AppException("鏀舵浜哄紑鎴烽摱琛屼笉鍙负绌?);
/*      */     }
/* 1150 */     if (ad11.getAae009() == null) {
/* 1151 */       throw new AppException("鏀舵浜哄紑鎴峰悕涓嶅彲涓虹┖");
/*      */     }
/* 1153 */     if (ad11.getAae010() == null) {
/* 1154 */       throw new AppException("鏀舵浜哄紑鎴疯处鍙蜂笉鍙负绌?);
/*      */     }
/* 1156 */     cz614DTO.setReceaccname(ad11.getAae009());
/* 1157 */     cz614DTO.setRecebankacc(ad11.getAae010());
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1162 */     String aae008 = "";
/* 1163 */     String sql = "select sbp_public.f_Get_Codeview('AAE008','" + ad11.getAae008() + "') aae008 from dual";
/* 1164 */     CommonQueryBS query = new CommonQueryBS();
/* 1165 */     query.setConnection(sess.connection());
/* 1166 */     query.setQuerySQL(sql);
/* 1167 */     Vector<?> vector = query.query();
/* 1168 */     Iterator<?> iterator = vector.iterator();
/* 1169 */     if (iterator.hasNext()) {
/* 1170 */       HashMap tmp = (HashMap)iterator.next();
/* 1171 */       if (tmp.get("aae008") != null)
/* 1172 */         aae008 = tmp.get("aae008").toString(); 
/*      */     } 
/* 1174 */     cz614DTO.setRecebanknodename(aae008);
/* 1175 */     cz614DTO.setRecebanknodecode("4");
/* 1176 */     cz614DTO.setMoney(dto.getEad031());
/*      */     
/* 1178 */     StringBuffer remark = new StringBuffer(SysUtil.getCacheCurrentUser().getUser().getUserid());
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1183 */     remark.append(" ");
/* 1184 */     remark.append(remarkStr);
/* 1185 */     cz614DTO.setRemark(remarkStr);
/* 1186 */     cz614DTO.setBalanceproject(balanceproject);
/* 1187 */     cz614DTO.setPaymenttype("0202");
/*      */     
/* 1189 */     cz614DTO.setIsend("0");
/*      */     
/* 1191 */     return FinanceCZ614Trade(cz614DTO);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Long FinanceCZ614TradeZS(List<Ad10DTO> Ad10list, String aae008, String aae009, String aae010) throws AppException {
/* 1201 */     HBSession sess = HBUtil.getHBSession();
/* 1202 */     sess.flush();
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1207 */     Long ezd001 = Long.valueOf(HBUtil.getSequence("SQ_EZD001"));
/* 1208 */     Date transdate = HBUtil.getSysdate();
/* 1209 */     SimpleDateFormat df = new SimpleDateFormat("hh:mm:ss");
/*      */     
/* 1211 */     Adf7 adf7 = new Adf7();
/* 1212 */     adf7.setRecebanknodename(aae008);
/* 1213 */     adf7.setReceaccname(aae009);
/* 1214 */     adf7.setRecebankacc(aae010);
/* 1215 */     adf7.setRecebanknodecode("4");
/* 1216 */     StringBuffer remark = new StringBuffer(SysUtil.getCacheCurrentUser().getUser().getUserid());
/* 1217 */     remark.append(" 閫€璐?);
/* 1218 */     adf7.setRemark(remark.toString());
/* 1219 */     if (!((Ad10DTO)Ad10list.get(0)).getAae140().equals("20")) {
/* 1220 */       if (((Ad10DTO)Ad10list.get(0)).getAae140().equals("11")) {
/*      */         
/* 1222 */         adf7.setBalanceproject("090001##415010201##1");
/* 1223 */         remark.append("-鏈哄叧鍏昏€?);
/*      */       } else {
/*      */         
/* 1226 */         adf7.setBalanceproject("090001##415010101##1");
/* 1227 */         remark.append("-鍏昏€?);
/*      */       }
/*      */     
/*      */     } else {
/*      */       
/* 1232 */       adf7.setBalanceproject("090002##415030101##1");
/* 1233 */       remark.append("-鍖荤枟");
/*      */     } 
/* 1235 */     adf7.setPaymenttype("0202");
/* 1236 */     adf7.setIsend("0");
/*      */     
/* 1238 */     adf7.setEzd001(ezd001);
/* 1239 */     adf7.setTranscode("CZ614");
/* 1240 */     String transno = "TNO" + DateUtil.dateToCompactString(transdate) + Long.parseLong(HBUtil.getSequence("CZ_ID_SEQ"));
/* 1241 */     adf7.setTransno(transno);
/* 1242 */     adf7.setTransdate(transdate);
/* 1243 */     adf7.setProcdate(transdate);
/*      */     
/* 1245 */     Long opseno = new Long(OpLogManager.getOpseno());
/* 1246 */     adf7.setEae024("0");
/* 1247 */     adf7.setOpseno(opseno);
/* 1248 */     Long aac001 = Long.valueOf(0L);
/* 1249 */     double money = 0.0D;
/* 1250 */     for (Ad10DTO ad10 : Ad10list) {
/* 1251 */       Adf8 adf8 = new Adf8();
/* 1252 */       Adf8Id adf8id = new Adf8Id();
/* 1253 */       adf8id.setEad001(ad10.getEad001());
/* 1254 */       adf8id.setEzd001(ezd001);
/* 1255 */       adf8.setId(adf8id);
/* 1256 */       adf8.setEad031(ad10.getEad168());
/* 1257 */       money += ad10.getEad168().doubleValue();
/* 1258 */       sess.save(adf8);
/* 1259 */       aac001 = ad10.getAac001();
/*      */     } 
/*      */     
/* 1262 */     Ac01 ac01 = (Ac01)sess.load(Ac01.class, aac001);
/* 1263 */     remark.append("-");
/* 1264 */     remark.append(ac01.getAac003());
/*      */     
/* 1266 */     adf7.setMoney(Double.valueOf(-money));
/* 1267 */     sess.save(adf7);
/* 1268 */     sess.flush();
/*      */ 
/*      */     
/* 1271 */     if (adf7.getMoney().doubleValue() > 0.0D) {
/*      */       
/* 1273 */       RequestMessage rm = new RequestMessage();
/* 1274 */       String xml = rm.CZ614(ezd001);
/* 1275 */       ResponseMessage rms = new ResponseMessage();
/* 1276 */       rms.setXml(xml);
/* 1277 */       String eaz052s = rms.fromXmlByPay();
/*      */       
/* 1279 */       if (eaz052s == null || eaz052s == "") {
/* 1280 */         throw new AppException("鏁版嵁浼犺緭閿欒");
/*      */       }
/*      */       
/* 1283 */       adf7.setVouno(eaz052s);
/*      */     } 
/*      */     
/* 1286 */     sess.update(adf7);
/* 1287 */     sess.flush();
/*      */     
/* 1289 */     return ezd001;
/*      */   }
/*      */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\zerobalance\FinanceTradeInterface.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
