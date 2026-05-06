/*      */ package WEB.com.insigma.siis.local.business.zerobalance;
/*      */ 
/*      */ import com.insigma.odin.framework.AppException;
/*      */ import com.insigma.odin.framework.persistence.HBSession;
/*      */ import com.insigma.odin.framework.persistence.HBUtil;
/*      */ import com.insigma.odin.framework.util.Arith;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ad09;
/*      */ import com.insigma.siis.local.business.benefitpay.entity.Acd8;
/*      */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*      */ import com.insigma.siis.local.business.finance.bs.Ad10DTOS;
/*      */ import com.insigma.siis.local.business.finance.bs.Ad11DTOS;
/*      */ import com.insigma.siis.local.business.finance.entity.Ad10;
/*      */ import com.insigma.siis.local.business.finance.entity.Adf2;
/*      */ import com.insigma.siis.local.business.finance.entity.Adf7;
/*      */ import com.insigma.siis.local.business.zerobalance.Acd10;
/*      */ import com.insigma.siis.local.business.zerobalance.ITrade;
/*      */ import com.insigma.siis.local.business.zerobalance.ResponseMessage;
/*      */ import com.insigma.siis.local.business.zerobalance.TradeService;
/*      */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*      */ import com.insigma.siis.local.util.DateUtil;
/*      */ import com.lbs.leaf.cp.util.SysUtil;
/*      */ import java.math.BigDecimal;
/*      */ import java.sql.CallableStatement;
/*      */ import java.sql.Connection;
/*      */ import java.text.DecimalFormat;
/*      */ import java.text.SimpleDateFormat;
/*      */ import java.util.ArrayList;
/*      */ import java.util.Date;
/*      */ import java.util.HashMap;
/*      */ import java.util.Iterator;
/*      */ import java.util.List;
/*      */ import java.util.Vector;
/*      */ import org.hibernate.Query;
/*      */ import org.hibernate.SQLQuery;
/*      */ 
/*      */ public class RequestMessage {
/*      */   public Ad11DTOS dto;
/*      */   
/*      */   public Ad10DTOS getDtos() {
/*   41 */     return this.dtos;
/*      */   }
/*      */   public Ad10DTOS dtos;
/*      */   public void setDtos(Ad10DTOS dtos) {
/*   45 */     this.dtos = dtos;
/*      */   }
/*      */   
/*      */   public Ad11DTOS getDto() {
/*   49 */     return this.dto;
/*      */   }
/*      */   
/*      */   public void setDto(Ad11DTOS dto) {
/*   53 */     this.dto = dto;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String toXml() throws AppException {
/*   62 */     int e = 0;
/*   63 */     HBUtil.getSysdate();
/*   64 */     DateUtil dutil = new DateUtil();
/*   65 */     String date = DateUtil.dateToCompactString(HBUtil.getSysdate());
/*   66 */     String dates = DateUtil.dateToNormalString(HBUtil.getSysdate());
/*   67 */     SimpleDateFormat df = new SimpleDateFormat("hh:mm:ss");
/*      */     
/*   69 */     StringBuffer sbXml = new StringBuffer();
/*   70 */     String aaa121 = this.dto.getAaa121().substring(0, 1);
/*   71 */     String aaa121s = "";
/*   72 */     String aac003 = "";
/*   73 */     sbXml.append("<Req>");
/*   74 */     sbXml.append("<TransCode>CZ614</TransCode>");
/*   75 */     sbXml.append("<TransNo>TNO" + date + Long.parseLong(HBUtil.getSequence("CZ_ID_SEQ")) + "</TransNo>");
/*   76 */     sbXml.append("<TransDate>" + dates + "</TransDate>");
/*   77 */     sbXml.append("<TransTime>" + df.format(new Date()) + "</TransTime>");
/*   78 */     sbXml.append("<ProcDate>" + this.dto.getAae036s().substring(0, 10) + "</ProcDate>");
/*   79 */     sbXml.append("<ProcTime>" + this.dto.getAae036s().substring(11, 19) + "</ProcTime>");
/*   80 */     sbXml.append("<ReceAccName>" + this.dto.getAae009() + "</ReceAccName>");
/*   81 */     sbXml.append("<ReceBankAcc>" + this.dto.getAae010() + "</ReceBankAcc>");
/*   82 */     sbXml.append("<ReceBankNodeName>" + this.dto.getAae008() + "</ReceBankNodeName>");
/*   83 */     sbXml.append("<ReceBankNodeCode>" + this.dto.getAae010() + "</ReceBankNodeCode>");
/*   84 */     sbXml.append("<Money>" + this.dto.getSum() + "</Money>");
/*      */ 
/*      */     
/*   87 */     if (aaa121.equals("K") && 
/*   88 */       !this.dto.getAaa121().equals("K10003") && !this.dto.getAaa121().equals("K10073") && !this.dto.getAaa121().equals("K10074")) {
/*      */       
/*   90 */       aaa121s = "090002##415030101##1";
/*   91 */       aac003 = "鍖讳繚鎶ラ攢";
/*   92 */     } else if (aaa121.equals("L") && !this.dto.getAaa121().equals("L10026")) {
/*      */       
/*   94 */       aaa121s = "090005##41504##1";
/*   95 */       aac003 = "宸ヤ激";
/*   96 */     } else if (aaa121.equals("M")) {
/*      */       
/*   98 */       aaa121s = "090002##415030101##1";
/*   99 */       aac003 = "鐢熻偛";
/*  100 */     } else if (aaa121.equals("T") || this.dto.getAaa121().equals("A20047")) {
/*  101 */       aac003 = "灞呬繚";
/*  102 */       if (this.dto.getAaa121().equals("T20013")) {
/*      */         
/*  104 */         aaa121s = "090001##415010101##1";
/*      */       } else {
/*      */         
/*  107 */         aaa121s = "090001##415010301##1";
/*  108 */         if (this.dto.getAaa121().equals("T20028")) {
/*      */           
/*  110 */           HBSession session = HBUtil.getHBSession();
/*  111 */           String hql = "from Acd8 a where a.ead001=:ead001";
/*  112 */           Query query = session.createQuery(hql);
/*  113 */           query.setString("ead001", this.dto.getEad001s());
/*  114 */           Acd8 acd8 = (Acd8)query.uniqueResult();
/*  115 */           String eae003 = acd8.getEae003();
/*      */           
/*  117 */           if (eae003.equals("90")) {
/*  118 */             aac003 = "浼佷笟渚涘吇";
/*      */             
/*  120 */             aaa121s = "090001##415010101##1";
/*  121 */           } else if (eae003.equals("91")) {
/*  122 */             aac003 = "浜嬩笟渚涘吇";
/*      */             
/*  124 */             aaa121s = "090001##415010201##1";
/*  125 */           } else if (eae003.equals("93")) {
/*  126 */             aac003 = "宸ヤ激渚涘吇";
/*      */             
/*  128 */             aaa121s = "090005##41504##1";
/*      */           } else {
/*  130 */             aac003 = "绮剧畝";
/*      */             
/*  132 */             aaa121s = "090005##4150603##1";
/*      */           } 
/*      */         } 
/*      */ 
/*      */         
/*  137 */         if (this.dto.getAaa121().equals("T30018") || this.dto.getAaa121().equals("T30019") || this.dto.getAaa121().equals("T30013")) {
/*  138 */           aac003 = "鍐滀繚";
/*      */           
/*  140 */           aaa121s = "090001##415010401##1";
/*      */         }
/*      */       
/*      */       }
/*      */     
/*  145 */     } else if (this.dto.getAaa121().equals("K10003") || 
/*  146 */       this.dto.getAaa121().equals("A20027") || this.dto.getAaa121().equals("A20029") || this.dto.getAaa121().equals("L10026")) {
/*  147 */       aac003 = "鍏昏€?;
/*      */       
/*  149 */       aaa121s = "090001##415010101##1";
/*  150 */     } else if (this.dto.getAaa121().equals("A20028") || this.dto.getAaa121().equals("A20120")) {
/*  151 */       aac003 = "鍏昏€?;
/*      */       
/*  153 */       aaa121s = "090001##415010201##1";
/*  154 */     } else if (this.dto.getAaa121().equals("A20024")) {
/*  155 */       aac003 = "鍖荤枟杞Щ";
/*      */       
/*  157 */       aaa121s = "090002##415030101##2";
/*  158 */     } else if (this.dto.getAaa121().equals("A20043")) {
/*  159 */       aac003 = "鍖讳繚涓处";
/*      */       
/*  161 */       aaa121s = "090002##415030101##1";
/*      */     
/*      */     }
/*  164 */     else if (this.dto.getAaa121().equals("K10073")) {
/*      */       
/*  166 */       aac003 = "绂讳紤閰嶅伓鏁戝姪鍙戞斁";
/*      */       
/*  168 */       aaa121s = "090002##41528##1";
/*      */     
/*      */     }
/*  171 */     else if (this.dto.getAaa121().equals("K10074")) {
/*      */ 
/*      */       
/*  174 */       aac003 = "鏀胯皟浼?;
/*      */       
/*  176 */       aaa121s = "2011-090001-000009-009";
/*      */     }
/*  178 */     else if (aaa121.equals("I")) {
/*  179 */       aac003 = "鍏昏€?;
/*  180 */       if (this.dto.getAaa121().equals("I20006") || this.dto.getAaa121().equals("I10045")) {
/*  181 */         if (this.dto.getAaa121().equals("I20006"))
/*      */         {
/*  183 */           aaa121s = "090005##4150603##1";
/*      */         }
/*  185 */         if (this.dto.getAaa121().equals("I10045"))
/*      */         {
/*  187 */           aaa121s = "090001##415010201##1";
/*      */         }
/*      */       }
/*      */       else {
/*      */         
/*  192 */         HBSession session = HBUtil.getHBSession();
/*  193 */         if (this.dto.getAaa121().equals("I10032") || this.dto.getAaa121().equals("I10047")) {
/*  194 */           String hqls = "select aae140 from ic05 where aaz308 in (select max(a.aaz308) from ic05 a,ad11 b where a.aae140 in ('10','11','16','13') and a.aac001=b.aac001 and b.aaa121='" + this.dto.getAaa121() + "' and a.aac001=" + this.dto.getAac001s() + " ) ";
/*  195 */           SQLQuery sQLQuery = session.createSQLQuery(hqls);
/*  196 */           List<?> list1 = sQLQuery.list();
/*  197 */           if (list1.size() <= 0) {
/*  198 */             throw new AppException("鏃犲湪鑱屾槑缁嗘暟鎹?);
/*      */           }
/*  200 */           String aae140 = (String)list1.get(0);
/*  201 */           if (aae140.equals("10")) {
/*      */             
/*  203 */             aaa121s = "090001##415010101##1";
/*  204 */           } else if (aae140.equals("13")) {
/*      */ 
/*      */ 
/*      */             
/*  208 */             aaa121s = "090001##415010101##1";
/*  209 */           } else if (aae140.equals("16")) {
/*      */ 
/*      */ 
/*      */             
/*  213 */             aaa121s = "090001##415010101##1";
/*  214 */           } else if (aae140.equals("11")) {
/*      */             
/*  216 */             aaa121s = "090001##415010201##1";
/*      */           } 
/*  218 */         } else if (this.dto.getAaa121().equals("I10018")) {
/*  219 */           aac003 = "鍏昏€?;
/*      */           
/*  221 */           aaa121s = "090001##415060201##1";
/*      */         } else {
/*  223 */           String hql = "from Acd8 a where a.ead001=:ead001";
/*  224 */           Query query = session.createQuery(hql);
/*  225 */           query.setString("ead001", this.dto.getEad001s());
/*  226 */           Acd8 acd8 = (Acd8)query.uniqueResult();
/*  227 */           String eae003 = acd8.getEae003();
/*  228 */           if (this.dto.getAaa121().equals("I10009") || this.dto.getAaa121().equals("I10024") || this.dto.getAaa121().equals("I10032") || 
/*  229 */             this.dto.getAaa121().equals("I10031") || this.dto.getAaa121().equals("I10037") || this.dto.getAaa121().equals("I10014")) {
/*  230 */             if (eae003.equals("10")) {
/*  231 */               if (this.dto.getAaa121().equals("I10024")) {
/*  232 */                 String hqlss = "select d.aae019 from ad11 a,acd8 b,ac82 c,ac83 d where a.ead001=b.ead001 and b.eaz070=c.eaz070 and c.eaz047=d.eaz047 and d.aaa036 in ('111414','101348') and a.ead001=" + this.dto.getEad001s() + " ";
/*  233 */                 SQLQuery sQLQuery = session.createSQLQuery(hqlss);
/*  234 */                 List<?> lists = sQLQuery.list();
/*  235 */                 if (lists.size() > 0) {
/*      */                   
/*  237 */                   aaa121s = "090001##415060201##1";
/*      */                 } else {
/*  239 */                   String sql = "select d.aae019 from ad11 a,acd8 b,ac82 c,ac83 d where a.ead001=b.ead001 and b.eaz070=c.eaz070 and c.eaz047=d.eaz047 and d.aaa036 in ('105044') and a.ead001=" + this.dto.getEad001s() + " ";
/*  240 */                   SQLQuery sQLQuery1 = session.createSQLQuery(hqlss);
/*  241 */                   List<?> list2 = sQLQuery1.list();
/*  242 */                   if (list2.size() > 0) {
/*  243 */                     aaa121s = "2011-090001-000001-004";
/*      */                   } else {
/*      */                     
/*  246 */                     aaa121s = "090001##415010101##1";
/*      */                   } 
/*      */                 } 
/*      */               } else {
/*      */                 
/*  251 */                 aaa121s = "090001##415010101##1";
/*      */               } 
/*  253 */             } else if (eae003.equals("13")) {
/*      */ 
/*      */ 
/*      */               
/*  257 */               aaa121s = "090001##415010101##1";
/*  258 */             } else if (eae003.equals("16")) {
/*      */ 
/*      */ 
/*      */               
/*  262 */               aaa121s = "090001##415010101##1";
/*  263 */             } else if (eae003.equals("11")) {
/*      */               
/*  265 */               aaa121s = "090001##415010201##1";
/*      */             } 
/*  267 */           } else if (this.dto.getAaa121().equals("I10026")) {
/*      */             
/*  269 */             aaa121s = "090001##415010201##1";
/*  270 */           } else if (this.dto.getAaa121().equals("I20010")) {
/*  271 */             if (eae003.equals("90")) {
/*      */               
/*  273 */               aaa121s = "090001##415010101##1";
/*  274 */             } else if (eae003.equals("91")) {
/*      */               
/*  276 */               aaa121s = "090001##415010201##1";
/*  277 */             } else if (eae003.equals("92")) {
/*      */               
/*  279 */               aaa121s = "090005##4150603##1";
/*      */             } 
/*      */           } 
/*      */         } 
/*      */       } 
/*  284 */     } else if (this.dto.getAaa121().equals("A20129")) {
/*  285 */       aac003 = "鍏昏€?;
/*      */       
/*  287 */       aaa121s = "090001##415010101##1";
/*  288 */     } else if (this.dto.getAaa121().equals("T30018") || this.dto.getAaa121().equals("T30019")) {
/*  289 */       aac003 = "鍐滀繚";
/*      */       
/*  291 */       aaa121s = "090001##415010401##1";
/*  292 */     } else if (this.dto.getAaa121().equals("DF0001")) {
/*  293 */       aac003 = "鍏昏€佷唬鍙?;
/*      */       
/*  295 */       aaa121s = "090001##415010201##1";
/*  296 */     } else if (this.dto.getAaa121().equals("A21014")) {
/*  297 */       aac003 = "鏈哄叧鍏昏€?;
/*      */       
/*  299 */       aaa121s = "090001##415010201##1";
/*      */     } 
/*      */     
/*  302 */     sbXml.append("<Remark>" + SysUtil.getCacheCurrentUser().getUser().getUserid() + aac003 + this.dto.getAac003() + this.dto.getEad050() + "</Remark>");
/*  303 */     sbXml.append("<BalanceProject>" + aaa121s + "</BalanceProject>");
/*  304 */     sbXml.append("<PaymentType>0202</PaymentType>");
/*  305 */     if (this.dto.getAae117s()) {
/*  306 */       e = 1;
/*      */     } else {
/*  308 */       e = 0;
/*      */     } 
/*  310 */     sbXml.append("<ISEND>" + e + "</ISEND>");
/*  311 */     sbXml.append("</Req>");
/*  312 */     int s = (sbXml.toString().getBytes()).length;
/*  313 */     String length = String.valueOf(s);
/*  314 */     while (length.length() < 10) {
/*  315 */       length = String.valueOf(length) + " ";
/*      */     }
/*  317 */     String xml = String.valueOf(length) + sbXml.toString();
/*  318 */     System.out.println(xml);
/*  319 */     TradeService ts = TradeService.getInstance();
/*  320 */     ITrade it = ts.getITrade();
/*  321 */     String output = it.send(xml).toString();
/*  322 */     System.out.println(output);
/*  323 */     return output;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String toXmls(String procdate) throws AppException {
/*  331 */     HBUtil.getSysdate();
/*  332 */     DateUtil dutil = new DateUtil();
/*  333 */     String date = DateUtil.dateToCompactString(HBUtil.getSysdate());
/*  334 */     String dates = DateUtil.dateToNormalString(HBUtil.getSysdate());
/*  335 */     SimpleDateFormat df = new SimpleDateFormat("hh:mm:ss");
/*  336 */     int k = 0;
/*  337 */     int a = 0;
/*  338 */     int b = 0;
/*  339 */     int d = 0;
/*  340 */     int n = 0;
/*  341 */     int c = 0;
/*      */     
/*  343 */     date = HBUtil.getValueFromTab("aaa005", "aa01", "aaa001='BNO'");
/*  344 */     String bizNo = "BNO" + date;
/*  345 */     Long procdates = DateUtil.strDateToNum(procdate);
/*  346 */     HBSession session = HBUtil.getHBSession();
/*  347 */     String sql = "select sum(a.money),count(a.num) from Acd10 a where a.aae002=" + procdates;
/*      */     
/*  349 */     SQLQuery sQLQuery1 = session.createSQLQuery(sql);
/*  350 */     List<?> list1 = sQLQuery1.list();
/*  351 */     if (list1.size() <= 0) {
/*  352 */       throw new AppException("鏃犳槑缁嗘暟鎹?);
/*      */     }
/*  354 */     k = ((BigDecimal)((Object[])list1.get(0))[1]).intValue();
/*  355 */     if (k % 500 > 0) {
/*  356 */       d = k / 500 + 1;
/*      */     } else {
/*  358 */       d = k / 500;
/*      */     } 
/*  360 */     String hql = "";
/*  361 */     String hqls = "";
/*  362 */     String Sqls = "select nvl(max(eaz083),0),nvl(max(num),0),nvl(max(BIZNO),'0') from Acd_log";
/*  363 */     SQLQuery sQLQuery2 = session.createSQLQuery(Sqls);
/*  364 */     List<?> list = sQLQuery2.list();
/*  365 */     int zz = (int)((BigDecimal)((Object[])list.get(0))[0]).longValue();
/*  366 */     int zs = (int)((BigDecimal)((Object[])list.get(0))[1]).longValue();
/*  367 */     String bizno_old = ((Object[])list.get(0))[2].toString();
/*      */     
/*  369 */     if (zz != 0) {
/*  370 */       a = zz + 500;
/*  371 */       bizNo = bizno_old;
/*      */     } else {
/*  373 */       a = 0;
/*      */     } 
/*  375 */     for (int x = zs; x < d; ) {
/*  376 */       x++;
/*      */       
/*  378 */       if (k - a > 0) {
/*  379 */         b = a + 500;
/*      */       } else {
/*  381 */         b = k;
/*      */       } 
/*  383 */       hql = "select * from Acd10 a where  a.num >" + a + " and a.num<=" + b + " and a.aae002=" + procdates;
/*  384 */       hqls = "select count(*),sum(a.money) from Acd10 a where  a.aae002=" + procdates + " and a.num >" + a + " and a.num<=" + b;
/*  385 */       long eaz083 = a;
/*  386 */       a = b;
/*  387 */       SQLQuery sQLQuery = session.createSQLQuery(hqls);
/*  388 */       CommonQueryBS query = new CommonQueryBS();
/*  389 */       query.setConnection(session.connection());
/*  390 */       query.setQuerySQL(hql);
/*  391 */       Vector<?> vector = query.query();
/*  392 */       Iterator<?> iterator = vector.iterator();
/*  393 */       List<Acd10> lst = new ArrayList<Acd10>();
/*  394 */       while (iterator.hasNext()) {
/*  395 */         HashMap tmp = (HashMap)iterator.next();
/*  396 */         Acd10 dto = new Acd10();
/*  397 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/*  398 */         lst.add(dto);
/*      */       } 
/*      */       
/*  401 */       List<?> list2 = sQLQuery.list();
/*  402 */       if (list2.size() <= 0) {
/*  403 */         throw new AppException("鏃犳槑缁嗘暟鎹?);
/*      */       }
/*  405 */       n = ((BigDecimal)((Object[])list2.get(0))[0]).intValue();
/*      */       
/*  407 */       if (lst != null && !lst.isEmpty()) {
/*  408 */         StringBuffer sbXml = new StringBuffer();
/*  409 */         sbXml.append("<Req>");
/*  410 */         sbXml.append("<Head>");
/*  411 */         sbXml.append("<BizNo>" + bizNo + "</BizNo>");
/*  412 */         sbXml.append("<TransCode>CZ613</TransCode>");
/*  413 */         sbXml.append("<TransNo>TNO" + date + x + "</TransNo>");
/*  414 */         if (x == d) {
/*  415 */           c = 1;
/*      */         } else {
/*  417 */           c = 0;
/*      */         } 
/*  419 */         sbXml.append("<LastTrans>" + c + "</LastTrans>");
/*  420 */         sbXml.append("<TransDate>" + dates + "</TransDate>");
/*  421 */         sbXml.append("<TransTime>" + df.format(new Date()) + "</TransTime>");
/*  422 */         sbXml.append("<TotalTrans>" + d + "</TotalTrans>");
/*  423 */         sbXml.append("<TotalRecord>" + k + "</TotalRecord>");
/*  424 */         if (list1.size() > 0) {
/*  425 */           sbXml.append("<TotalMoney>" + Double.valueOf(((BigDecimal)((Object[])list1.get(0))[0]).doubleValue()) + "</TotalMoney>");
/*      */         }
/*  427 */         sbXml.append("<CurTotalRecord>" + n + "</CurTotalRecord>");
/*  428 */         sbXml.append("<CurTotalMoney>" + Double.valueOf(((BigDecimal)((Object[])list2.get(0))[1]).doubleValue()) + "</CurTotalMoney>");
/*  429 */         sbXml.append("</Head>");
/*      */         
/*  431 */         for (int j = 0; j < lst.size(); j++) {
/*  432 */           sbXml.append("<Body>");
/*      */           
/*  434 */           sbXml.append("<Sequ>" + ((Acd10)lst.get(j)).getNum() + "</Sequ>");
/*  435 */           sbXml.append("<ProcDate>" + ((Acd10)lst.get(j)).getProcdate() + "</ProcDate>");
/*  436 */           sbXml.append("<ProcTime>" + ((Acd10)lst.get(j)).getProctime() + "</ProcTime>");
/*  437 */           sbXml.append("<ND>" + ((Acd10)lst.get(j)).getNd() + "</ND>");
/*  438 */           sbXml.append("<Month>" + ((Acd10)lst.get(j)).getMonth() + "</Month>");
/*  439 */           sbXml.append("<Day>" + ((Acd10)lst.get(j)).getDay() + "</Day>");
/*  440 */           sbXml.append("<ProjectCode>" + ((Acd10)lst.get(j)).getProjectcode() + "</ProjectCode>");
/*  441 */           sbXml.append("<ProjectName>" + ((Acd10)lst.get(j)).getProjectname() + "</ProjectName>");
/*  442 */           sbXml.append("<AssuranceCode>" + ((Acd10)lst.get(j)).getAssurancecode() + "</AssuranceCode>");
/*  443 */           sbXml.append("<AssuranceName>" + ((Acd10)lst.get(j)).getAssurancename() + "</AssuranceName>");
/*  444 */           sbXml.append("<RetireTypeCode>" + ((Acd10)lst.get(j)).getRetiretypecode() + "</RetireTypeCode>");
/*  445 */           sbXml.append("<RetireTypeName>" + ((Acd10)lst.get(j)).getRetiretypename() + "</RetireTypeName>");
/*  446 */           sbXml.append("<IndividualCode>" + ((Acd10)lst.get(j)).getIndividualcode() + "</IndividualCode>");
/*  447 */           sbXml.append("<HandbookNo>" + ((Acd10)lst.get(j)).getHandbookno() + "</HandbookNo>");
/*  448 */           sbXml.append("<IdentityCard>" + ((Acd10)lst.get(j)).getIdentitycard() + "</IdentityCard>");
/*  449 */           sbXml.append("<UserName>" + ((Acd10)lst.get(j)).getUsername() + "</UserName>");
/*  450 */           sbXml.append("<SsNo>" + ((Acd10)lst.get(j)).getSsno() + "</SsNo>");
/*  451 */           sbXml.append("<Tel>" + ((Acd10)lst.get(j)).getTel() + "</Tel>");
/*  452 */           sbXml.append("<Addr>" + ((Acd10)lst.get(j)).getAddr() + "</Addr>");
/*  453 */           sbXml.append("<PostCode>" + ((Acd10)lst.get(j)).getPostcode() + "</PostCode>");
/*  454 */           sbXml.append("<Money>" + ((Acd10)lst.get(j)).getMoney() + "</Money>");
/*  455 */           sbXml.append("<PayBankCode>" + ((Acd10)lst.get(j)).getPaybankcode() + "</PayBankCode>");
/*  456 */           sbXml.append("<PayBankName>" + ((Acd10)lst.get(j)).getPaybankname() + "</PayBankName>");
/*  457 */           sbXml.append("<PayBankAcc>" + ((Acd10)lst.get(j)).getPaybankacc() + "</PayBankAcc>");
/*  458 */           sbXml.append("<ReceAccName>" + ((Acd10)lst.get(j)).getReceaccname() + "</ReceAccName>");
/*  459 */           sbXml.append("<ReceBankAcc>" + ((Acd10)lst.get(j)).getRecebankacc() + "</ReceBankAcc>");
/*  460 */           sbXml.append("<ReceBankNodeName>" + ((Acd10)lst.get(j)).getRecebanknodename() + "</ReceBankNodeName>");
/*  461 */           sbXml.append("<ReceBankNodeCode>" + ((Acd10)lst.get(j)).getRecebankacccode() + "</ReceBankNodeCode>");
/*  462 */           sbXml.append("<OtherPlace>" + ((Acd10)lst.get(j)).getOtherplace() + "</OtherPlace>");
/*  463 */           sbXml.append("<UserTypeCode>" + ((Acd10)lst.get(j)).getUsertypecode() + "</UserTypeCode>");
/*  464 */           sbXml.append("<UserTypeName>" + ((Acd10)lst.get(j)).getUsertypename() + "</UserTypeName>");
/*  465 */           sbXml.append("<CoTypeCode>" + ((Acd10)lst.get(j)).getCotypecode() + "</CoTypeCode>");
/*  466 */           sbXml.append("<CoTypeName>" + ((Acd10)lst.get(j)).getCotypename() + "</CoTypeName>");
/*  467 */           sbXml.append("<Remark> </Remark>");
/*  468 */           sbXml.append("<BalanceProject>" + ((Acd10)lst.get(j)).getBalanceproject() + "</BalanceProject>");
/*  469 */           sbXml.append("</Body>");
/*      */         } 
/*  471 */         sbXml.append("</Req>");
/*  472 */         int s = (sbXml.toString().getBytes()).length;
/*  473 */         String length = String.valueOf(s);
/*  474 */         while (length.length() < 10) {
/*  475 */           length = String.valueOf(length) + " ";
/*      */         }
/*  477 */         String xml = String.valueOf(length) + sbXml.toString();
/*  478 */         TradeService ts = TradeService.getInstance();
/*  479 */         ITrade it = ts.getITrade();
/*  480 */         String output = it.sends(xml).toString();
/*      */         
/*  482 */         ResponseMessage rms = new ResponseMessage();
/*  483 */         rms.setXml(output);
/*  484 */         rms.fromXmlByPays();
/*      */ 
/*      */         
/*  487 */         Connection conn = HBUtil.getHBSession().connection();
/*      */         try {
/*  489 */           CallableStatement proc = conn.prepareCall("{ call TEST.P_LogSuccess(?,?,?) }");
/*  490 */           proc.setLong(1, eaz083);
/*  491 */           proc.setLong(2, x);
/*  492 */           proc.setString(3, bizNo);
/*  493 */           proc.execute();
/*  494 */         } catch (Exception e) {
/*  495 */           e.printStackTrace();
/*  496 */           throw new AppException("璐㈡斂鍙戦€佹棩蹇楀紓甯革紒");
/*      */         } 
/*      */       } 
/*      */     } 
/*  500 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String toXmlls() throws AppException {
/*  508 */     int e = 0;
/*  509 */     String as = "";
/*  510 */     String bm = "";
/*  511 */     HBUtil.getSysdate();
/*  512 */     DateUtil dutil = new DateUtil();
/*  513 */     String date = DateUtil.dateToCompactString(HBUtil.getSysdate());
/*  514 */     String dates = DateUtil.dateToNormalString(HBUtil.getSysdate());
/*  515 */     SimpleDateFormat df = new SimpleDateFormat("hh:mm:ss");
/*  516 */     this.dtos.setEad168(Double.valueOf((new DecimalFormat("#0.00")).format(this.dtos.getEad168())));
/*  517 */     StringBuffer sbXml = new StringBuffer();
/*  518 */     String aaa121 = this.dtos.getAaa121().substring(0, 1);
/*  519 */     HBSession sess = HBUtil.getHBSession();
/*  520 */     String hql = "select a.eac001,a.aae135,a.aac003 from Ac01 a where a.aac001=" + this.dtos.getAac001();
/*  521 */     SQLQuery sQLQuery = sess.createSQLQuery(hql);
/*  522 */     List<?> list = sQLQuery.list();
/*  523 */     if (list.size() > 0) {
/*  524 */       this.dtos.setAae135((String)((Object[])list.get(0))[1]);
/*  525 */       this.dtos.setEac001((String)((Object[])list.get(0))[0]);
/*  526 */       this.dtos.setAac003((String)((Object[])list.get(0))[2]);
/*      */     } 
/*  528 */     sbXml.append("<Req>");
/*  529 */     sbXml.append("<Head>");
/*  530 */     sbXml.append("<TransCode>CZ615</TransCode>");
/*  531 */     String sy = HBUtil.getSequence("CZ_ID_SEQ");
/*  532 */     int st = (sy.getBytes()).length;
/*  533 */     String lengths = String.valueOf(st);
/*  534 */     while (sy.length() < 10) {
/*  535 */       sy = "0" + sy;
/*      */     }
/*  537 */     sbXml.append("<TransNo>TNO" + date + sy + "</TransNo>");
/*  538 */     sbXml.append("<TransDate>" + dates + "</TransDate>");
/*  539 */     sbXml.append("<TransTime>" + df.format(new Date()) + "</TransTime>");
/*      */     
/*  541 */     Query query = sess.createQuery("from Ad09 a where a.aaz002=(select a.aaz002 from Ad09 a where a.ead001=:ead001) and a.ead001!=:ead001")
/*  542 */       .setLong("ead001", this.dtos.getEad001());
/*  543 */     List<Ad09> listAd09 = query.list();
/*  544 */     int count = listAd09.size() + 1;
/*      */ 
/*      */     
/*  547 */     sbXml.append("<TotalRecord>" + count + "</TotalRecord>");
/*      */     
/*  549 */     sbXml.append("<TotalMoney>" + this.dtos.getEad168() + "</TotalMoney>");
/*  550 */     sbXml.append("<ChargeeName>" + this.dtos.getAac003() + "</ChargeeName>");
/*  551 */     if (aaa121.equals("T") && !this.dtos.getAae140().equals("12")) {
/*  552 */       sbXml.append("<TownCode>" + this.dtos.getEab009() + "</TownCode>");
/*      */     } else {
/*  554 */       sbXml.append("<TownCode>090001</TownCode>");
/*      */     } 
/*  556 */     sbXml.append("<LastPayDate></LastPayDate>");
/*  557 */     sbXml.append("<SsNo>" + this.dtos.getEac001() + "</SsNo>");
/*  558 */     if (aaa121.equals("T") && !this.dtos.getAaa121().equals("T20020") && !this.dtos.getAaa121().equals("T20025")) {
/*  559 */       sbXml.append("<Type>0</Type>");
/*      */     } else {
/*  561 */       sbXml.append("<Type>1</Type>");
/*      */     } 
/*  563 */     sbXml.append("<Ss01>" + this.dtos.getAae135() + "</Ss01>");
/*  564 */     sbXml.append("<Ss02></Ss02>");
/*  565 */     sbXml.append("<Ss03></Ss03>");
/*  566 */     sbXml.append("<Ss04></Ss04>");
/*  567 */     sbXml.append("<Ss05></Ss05>");
/*  568 */     sbXml.append("<Ss06></Ss06>");
/*  569 */     sbXml.append("<Ss07></Ss07>");
/*  570 */     sbXml.append("<Ss08></Ss08>");
/*  571 */     sbXml.append("<Ss09></Ss09>");
/*  572 */     sbXml.append("<Ss10></Ss10>");
/*  573 */     sbXml.append("</Head>");
/*      */     
/*  575 */     sbXml.append("<Body>");
/*      */ 
/*      */     
/*  578 */     if (count > 1) {
/*  579 */       if (count != 2) {
/*  580 */         throw new AppException("璋冪敤璐㈡斂鎺ュ彛鍑洪敊锛氳亴淇濇姷鎵ｄ笉鑳借秴杩囦袱绗斻€?);
/*      */       }
/*  582 */       query = sess.createQuery("from Ad10 b where b.ead001 in (select a.ead001 from Ad09 a where a.aaz002=(select a.aaz002 from Ad09 a where a.ead001=:ead001) and a.ead001!=:ead001)")
/*      */         
/*  584 */         .setLong("ead001", this.dtos.getEad001());
/*      */ 
/*      */       
/*  587 */       List<Ad10> list_ad10 = query.list();
/*  588 */       Double ead168 = Double.valueOf(0.0D);
/*  589 */       for (Ad10 i : list_ad10)
/*      */       {
/*  591 */         ead168 = Double.valueOf(Arith.add(ead168.doubleValue(), i.getEad168().doubleValue()));
/*      */       }
/*  593 */       Double sum = Double.valueOf(Arith.add(ead168.doubleValue(), this.dtos.getEad168().doubleValue()));
/*      */       
/*  595 */       for (int num = 1; num <= 2; num++) {
/*  596 */         String aae140; if (num == 2) {
/*  597 */           sbXml.append("</Body>");
/*  598 */           sbXml.append("<Body>");
/*      */         } 
/*  600 */         sbXml.append("<Sequ>" + num + "</Sequ>");
/*  601 */         if (this.dtos.getAae140().equals("10")) {
/*  602 */           as = "0101";
/*      */         } else {
/*  604 */           throw new AppException("璋冪敤璐㈡斂鎺ュ彛鍑洪敊锛氫笉鍏佽闈炶亴淇濈殑鎶垫墸銆?);
/*      */         } 
/*      */         
/*  607 */         if (num == 1) {
/*  608 */           aae140 = "10";
/*  609 */           as = "0101";
/*      */         } else {
/*  611 */           aae140 = "12";
/*  612 */           as = "0103";
/*      */         } 
/*      */         
/*  615 */         sbXml.append("<AssuranceCode>" + as + "</AssuranceCode>");
/*  616 */         String hqls = "from Ac20 a where a.aac001=" + this.dtos.getAac001() + " and a.aae140='" + aae140 + "' order by a.aaz157 desc";
/*  617 */         Query querys = sess.createQuery(hqls);
/*  618 */         List<Ac20> lists = querys.list();
/*  619 */         if (lists.size() > 0) {
/*  620 */           bm = ((Ac20)lists.get(0)).getAaz289().toString();
/*      */         }
/*      */         
/*  623 */         sbXml.append("<ChargeStdprcCode>" + bm + "</ChargeStdprcCode>");
/*  624 */         if (num == 1) {
/*  625 */           sbXml.append("<Money>" + sum + "</Money>");
/*      */         } else {
/*  627 */           sbXml.append("<Money>" + -ead168.doubleValue() + "</Money>");
/*      */         } 
/*      */ 
/*      */         
/*  631 */         sbXml.append("<Remark> </Remark>");
/*  632 */         sbXml.append("<Yl01> </Yl01>");
/*  633 */         sbXml.append("<Yl02> </Yl02>");
/*  634 */         sbXml.append("<Yl03> </Yl03>");
/*  635 */         sbXml.append("<Yl04> </Yl04>");
/*  636 */         sbXml.append("<Yl05> </Yl05>");
/*  637 */         sbXml.append("<Yl06> </Yl06>");
/*  638 */         sbXml.append("<Yl07> </Yl07>");
/*  639 */         sbXml.append("<Yl08> </Yl08>");
/*  640 */         sbXml.append("<Yl09> </Yl09>");
/*  641 */         sbXml.append("<Yl10> </Yl10>");
/*      */       } 
/*      */     } else {
/*  644 */       sbXml.append("<Sequ>1</Sequ>");
/*  645 */       if (this.dtos.getAae140().equals("10")) {
/*  646 */         as = "0101";
/*  647 */       } else if (this.dtos.getAae140().equals("11")) {
/*  648 */         as = "0102";
/*  649 */       } else if (this.dtos.getAae140().equals("12")) {
/*  650 */         as = "0103";
/*  651 */       } else if (this.dtos.getAae140().equals("20")) {
/*  652 */         as = "0201";
/*  653 */       } else if (this.dtos.getAae140().equals("30")) {
/*  654 */         as = "0301";
/*  655 */       } else if (this.dtos.getAae140().equals("40")) {
/*  656 */         as = "0401";
/*  657 */       } else if (this.dtos.getAae140().equals("50")) {
/*  658 */         as = "0501";
/*      */       } 
/*  660 */       if ((this.dtos.getAaa121().equals("T20020") || this.dtos.getAaa121().equals("T20025")) && this.dtos.getAae140().equals("12")) {
/*  661 */         as = "1103";
/*      */       }
/*  663 */       if (this.dtos.getAaa121().equals("A21004") && this.dtos.getAae140().equals("10")) {
/*  664 */         as = "1101";
/*      */       }
/*  666 */       sbXml.append("<AssuranceCode>" + as + "</AssuranceCode>");
/*  667 */       String hqls = "select a.aaz289 from ac20 a where a.aac001=" + this.dtos.getAac001() + " and a.aae140='" + this.dtos.getAae140() + "' ";
/*  668 */       SQLQuery sQLQuery1 = sess.createSQLQuery(hqls);
/*  669 */       List<?> lists = sQLQuery1.list();
/*  670 */       if (lists.size() > 0) {
/*  671 */         bm = (String)((Object[])list.get(0))[0];
/*      */       }
/*  673 */       if (bm == null || bm.equals("")) {
/*  674 */         bm = "2001";
/*      */       }
/*  676 */       sbXml.append("<ChargeStdprcCode>" + bm + "</ChargeStdprcCode>");
/*  677 */       sbXml.append("<Money>" + this.dtos.getEad168() + "</Money>");
/*  678 */       sbXml.append("<Remark> </Remark>");
/*  679 */       sbXml.append("<Yl01> </Yl01>");
/*  680 */       sbXml.append("<Yl02> </Yl02>");
/*  681 */       sbXml.append("<Yl03> </Yl03>");
/*  682 */       sbXml.append("<Yl04> </Yl04>");
/*  683 */       sbXml.append("<Yl05> </Yl05>");
/*  684 */       sbXml.append("<Yl06> </Yl06>");
/*  685 */       sbXml.append("<Yl07> </Yl07>");
/*  686 */       sbXml.append("<Yl08> </Yl08>");
/*  687 */       sbXml.append("<Yl09> </Yl09>");
/*  688 */       sbXml.append("<Yl10> </Yl10>");
/*      */     } 
/*      */     
/*  691 */     sbXml.append("</Body>");
/*  692 */     sbXml.append("</Req>");
/*      */     
/*  694 */     int s = (sbXml.toString().getBytes()).length;
/*  695 */     String length = String.valueOf(s);
/*  696 */     while (length.length() < 10) {
/*  697 */       length = String.valueOf(length) + " ";
/*      */     }
/*      */     
/*  700 */     String xml = String.valueOf(length) + sbXml.toString();
/*  701 */     System.out.println(xml);
/*  702 */     TradeService ts = TradeService.getInstance();
/*  703 */     ITrade it = ts.getITrade();
/*  704 */     String output = it.send(xml).toString();
/*      */     
/*  706 */     return output;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String CZ615(Long ezd001) throws AppException {
/*  717 */     String date = DateUtil.dateToCompactString(HBUtil.getSysdate());
/*  718 */     String dates = DateUtil.dateToNormalString(HBUtil.getSysdate());
/*  719 */     SimpleDateFormat df = new SimpleDateFormat("hh:mm:ss");
/*  720 */     StringBuffer sbXml = new StringBuffer();
/*  721 */     HBSession sess = HBUtil.getHBSession();
/*      */     
/*  723 */     sbXml.append("<Req>");
/*  724 */     sbXml.append("<Head>");
/*  725 */     sbXml.append("<TransCode>CZ615</TransCode>");
/*  726 */     String sy = HBUtil.getSequence("CZ_ID_SEQ");
/*  727 */     while (sy.length() < 10) {
/*  728 */       sy = "0" + sy;
/*      */     }
/*  730 */     sbXml.append("<TransNo>TNO" + date + sy + "</TransNo>");
/*  731 */     sbXml.append("<TransDate>" + dates + "</TransDate>");
/*  732 */     sbXml.append("<TransTime>" + df.format(new Date()) + "</TransTime>");
/*      */     
/*  734 */     Query query = sess.createQuery("from Adf2 a where a.ezd001=:ezd001").setLong("ezd001", ezd001.longValue());
/*  735 */     Adf2 adf2 = (Adf2)query.uniqueResult();
/*      */     
/*  737 */     String sql = "select count(distinct a.ezd010) mxts from Adf3 a where a.ezd001=" + ezd001;
/*  738 */     CommonQueryBS query_2 = new CommonQueryBS();
/*  739 */     query_2.setConnection(sess.connection());
/*  740 */     query_2.setQuerySQL(sql);
/*  741 */     Vector<?> vector1 = query_2.query();
/*  742 */     Iterator<?> iterator1 = vector1.iterator();
/*  743 */     Long ezd002 = Long.valueOf(0L);
/*  744 */     if (iterator1.hasNext()) {
/*  745 */       HashMap tmp = (HashMap)iterator1.next();
/*      */       
/*  747 */       if (tmp.get("mxts") != null) {
/*  748 */         ezd002 = Long.valueOf(tmp.get("mxts").toString());
/*      */       }
/*      */     } 
/*      */     
/*  752 */     sbXml.append("<TotalRecord>" + ezd002 + "</TotalRecord>");
/*  753 */     sbXml.append("<TotalMoney>" + Double.valueOf((new DecimalFormat("#0.00")).format(adf2.getEzd003())) + "</TotalMoney>");
/*  754 */     sbXml.append("<ChargeeName>" + adf2.getAac003() + "</ChargeeName>");
/*  755 */     sbXml.append("<TownCode>" + adf2.getEzd005() + "</TownCode>");
/*  756 */     sbXml.append("<LastPayDate>" + DateUtil.dateToNormalString(adf2.getEzd004()) + "</LastPayDate>");
/*  757 */     sbXml.append("<SsNo>" + adf2.getEac001() + "</SsNo>");
/*  758 */     sbXml.append("<Type>" + adf2.getEzd006() + "</Type>");
/*  759 */     sbXml.append("<Ss01>" + adf2.getEaz101() + "</Ss01>");
/*  760 */     sbXml.append("<Ss02></Ss02>");
/*  761 */     sbXml.append("<Ss03></Ss03>");
/*  762 */     sbXml.append("<Ss04></Ss04>");
/*  763 */     sbXml.append("<Ss05></Ss05>");
/*  764 */     sbXml.append("<Ss06></Ss06>");
/*  765 */     sbXml.append("<Ss07>" + adf2.getEaz107() + "</Ss07>");
/*  766 */     sbXml.append("<Ss08></Ss08>");
/*  767 */     sbXml.append("<Ss09></Ss09>");
/*  768 */     sbXml.append("<Ss10></Ss10>");
/*  769 */     sbXml.append("</Head>");
/*      */ 
/*      */     
/*  772 */     sql = "select a.ezd010 ezd010,a.aaz289 aaz289,sum(ead168) ead168 from Adf3 a where a.ezd001=" + ezd001 + " group by a.ezd010,a.aaz289";
/*  773 */     CommonQueryBS query_3 = new CommonQueryBS();
/*  774 */     query_3.setConnection(sess.connection());
/*  775 */     query_3.setQuerySQL(sql);
/*  776 */     Vector<?> vector2 = query_3.query();
/*  777 */     Iterator<?> iterator2 = vector2.iterator();
/*  778 */     int num = 0;
/*  779 */     if (iterator2.hasNext()) {
/*  780 */       String ezd010 = "";
/*  781 */       String aaz289 = "";
/*  782 */       String ead168 = "";
/*  783 */       while (iterator2.hasNext()) {
/*  784 */         HashMap tmp = (HashMap)iterator2.next();
/*  785 */         if (tmp.get("ezd010") != null) {
/*  786 */           ezd010 = tmp.get("ezd010").toString();
/*      */         }
/*  788 */         if (tmp.get("aaz289") != null) {
/*  789 */           aaz289 = tmp.get("aaz289").toString();
/*      */         }
/*  791 */         if (tmp.get("ead168") != null) {
/*  792 */           ead168 = tmp.get("ead168").toString();
/*      */         }
/*      */         
/*  795 */         num++;
/*  796 */         sbXml.append("<Body>");
/*  797 */         sbXml.append("<Sequ>" + num + "</Sequ>");
/*  798 */         sbXml.append("<AssuranceCode>" + ezd010 + "</AssuranceCode>");
/*  799 */         sbXml.append("<ChargeStdprcCode>" + aaz289 + "</ChargeStdprcCode>");
/*  800 */         sbXml.append("<Money>" + ead168 + "</Money>");
/*  801 */         sbXml.append("<Remark> </Remark>");
/*  802 */         sbXml.append("<Yl01>" + adf2.getAae135() + "</Yl01>");
/*  803 */         sbXml.append("<Yl02> </Yl02>");
/*  804 */         sbXml.append("<Yl03> </Yl03>");
/*  805 */         sbXml.append("<Yl04> </Yl04>");
/*  806 */         sbXml.append("<Yl05> </Yl05>");
/*  807 */         sbXml.append("<Yl06> </Yl06>");
/*  808 */         sbXml.append("<Yl07> </Yl07>");
/*  809 */         sbXml.append("<Yl08> </Yl08>");
/*  810 */         sbXml.append("<Yl09> </Yl09>");
/*  811 */         sbXml.append("<Yl10> </Yl10>");
/*  812 */         sbXml.append("</Body>");
/*      */       } 
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/*  818 */     sbXml.append("</Req>");
/*      */     
/*  820 */     int s = (sbXml.toString().getBytes()).length;
/*  821 */     String length = String.valueOf(s);
/*  822 */     while (length.length() < 10) {
/*  823 */       length = String.valueOf(length) + " ";
/*      */     }
/*  825 */     String xml = String.valueOf(length) + sbXml.toString();
/*  826 */     System.out.println(xml);
/*  827 */     String sql_insert = "insert into adf4 (ezd001,xml_send,ezd407) values (" + ezd001 + ",'" + xml + "',sysdate)";
/*  828 */     HBUtil.executeUpdate(sql_insert);
/*  829 */     TradeService ts = TradeService.getInstance();
/*  830 */     ITrade it = ts.getITrade();
/*  831 */     String output = it.send(xml).toString();
/*      */     
/*  833 */     return output;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String BackCZ615(Long ezd001) throws AppException {
/*  844 */     String date = DateUtil.dateToCompactString(HBUtil.getSysdate());
/*  845 */     String dates = DateUtil.dateToNormalString(HBUtil.getSysdate());
/*  846 */     SimpleDateFormat df = new SimpleDateFormat("hh:mm:ss");
/*  847 */     StringBuffer sbXml = new StringBuffer();
/*  848 */     HBSession sess = HBUtil.getHBSession();
/*      */     
/*  850 */     sbXml.append("<Req>");
/*  851 */     sbXml.append("<Head>");
/*  852 */     sbXml.append("<TransCode>CZ615</TransCode>");
/*  853 */     String sy = HBUtil.getSequence("CZ_ID_SEQ");
/*  854 */     while (sy.length() < 10) {
/*  855 */       sy = "0" + sy;
/*      */     }
/*  857 */     sbXml.append("<TransNo>TNO" + date + sy + "</TransNo>");
/*  858 */     sbXml.append("<TransDate>" + dates + "</TransDate>");
/*  859 */     sbXml.append("<TransTime>" + df.format(new Date()) + "</TransTime>");
/*      */     
/*  861 */     Query query = sess.createQuery("from Adf2 a where a.ezd001=:ezd001").setLong("ezd001", ezd001.longValue());
/*  862 */     Adf2 adf2 = (Adf2)query.uniqueResult();
/*      */     
/*  864 */     String sql = "select count(distinct a.ezd010) mxts from Adf3 a where a.ezd001=" + ezd001 + " and a.aaa121<>'T20023'";
/*  865 */     CommonQueryBS query_2 = new CommonQueryBS();
/*  866 */     query_2.setConnection(sess.connection());
/*  867 */     query_2.setQuerySQL(sql);
/*  868 */     Vector<?> vector1 = query_2.query();
/*  869 */     Iterator<?> iterator1 = vector1.iterator();
/*  870 */     Long ezd002 = Long.valueOf(0L);
/*  871 */     if (iterator1.hasNext()) {
/*  872 */       HashMap tmp = (HashMap)iterator1.next();
/*      */       
/*  874 */       if (tmp.get("mxts") != null) {
/*  875 */         ezd002 = Long.valueOf(tmp.get("mxts").toString());
/*      */       }
/*      */     } 
/*      */     
/*  879 */     sbXml.append("<TotalRecord>" + ezd002 + "</TotalRecord>");
/*  880 */     sbXml.append("<TotalMoney>" + Double.valueOf((new DecimalFormat("#0.00")).format(adf2.getEzd003())) + "</TotalMoney>");
/*  881 */     sbXml.append("<ChargeeName>" + adf2.getAac003() + "</ChargeeName>");
/*  882 */     sbXml.append("<TownCode>" + adf2.getEzd005() + "</TownCode>");
/*      */     
/*  884 */     sbXml.append("<LastPayDate></LastPayDate>");
/*  885 */     sbXml.append("<SsNo>" + adf2.getEac001() + "</SsNo>");
/*  886 */     sbXml.append("<Type>" + adf2.getEzd006() + "</Type>");
/*  887 */     sbXml.append("<Ss01>" + adf2.getEaz101() + "</Ss01>");
/*  888 */     sbXml.append("<Ss02>1</Ss02>");
/*  889 */     sbXml.append("<Ss03>" + adf2.getEzd404() + "</Ss03>");
/*  890 */     sbXml.append("<Ss04></Ss04>");
/*  891 */     sbXml.append("<Ss05></Ss05>");
/*  892 */     sbXml.append("<Ss06></Ss06>");
/*  893 */     sbXml.append("<Ss07>" + adf2.getEaz101() + "</Ss07>");
/*  894 */     sbXml.append("<Ss08></Ss08>");
/*  895 */     sbXml.append("<Ss09></Ss09>");
/*  896 */     sbXml.append("<Ss10></Ss10>");
/*  897 */     sbXml.append("</Head>");
/*      */ 
/*      */     
/*  900 */     sql = "select a.ezd010 ezd010,a.aaz289 aaz289,sum(ead168) ead168 from Adf3 a where a.ezd001=" + ezd001 + " and a.aaa121<>'T20023' group by a.ezd010,a.aaz289";
/*  901 */     CommonQueryBS query_3 = new CommonQueryBS();
/*  902 */     query_3.setConnection(sess.connection());
/*  903 */     query_3.setQuerySQL(sql);
/*  904 */     Vector<?> vector2 = query_3.query();
/*  905 */     Iterator<?> iterator2 = vector2.iterator();
/*  906 */     int num = 0;
/*  907 */     if (iterator2.hasNext()) {
/*  908 */       String ezd010 = "";
/*  909 */       String aaz289 = "";
/*  910 */       String ead168 = "";
/*  911 */       while (iterator2.hasNext()) {
/*  912 */         HashMap tmp = (HashMap)iterator2.next();
/*  913 */         if (tmp.get("ezd010") != null) {
/*  914 */           ezd010 = tmp.get("ezd010").toString();
/*      */         }
/*  916 */         if (tmp.get("aaz289") != null) {
/*  917 */           aaz289 = tmp.get("aaz289").toString();
/*      */         }
/*  919 */         if (tmp.get("ead168") != null) {
/*  920 */           ead168 = tmp.get("ead168").toString();
/*      */         }
/*      */         
/*  923 */         num++;
/*  924 */         sbXml.append("<Body>");
/*  925 */         sbXml.append("<Sequ>" + num + "</Sequ>");
/*  926 */         sbXml.append("<AssuranceCode>" + ezd010 + "</AssuranceCode>");
/*  927 */         sbXml.append("<ChargeStdprcCode>" + aaz289 + "</ChargeStdprcCode>");
/*  928 */         sbXml.append("<Money>" + ead168 + "</Money>");
/*  929 */         sbXml.append("<Remark> </Remark>");
/*  930 */         sbXml.append("<Yl01> </Yl01>");
/*  931 */         sbXml.append("<Yl02> </Yl02>");
/*  932 */         sbXml.append("<Yl03> </Yl03>");
/*  933 */         sbXml.append("<Yl04> </Yl04>");
/*  934 */         sbXml.append("<Yl05> </Yl05>");
/*  935 */         sbXml.append("<Yl06> </Yl06>");
/*  936 */         sbXml.append("<Yl07> </Yl07>");
/*  937 */         sbXml.append("<Yl08> </Yl08>");
/*  938 */         sbXml.append("<Yl09> </Yl09>");
/*  939 */         sbXml.append("<Yl10> </Yl10>");
/*  940 */         sbXml.append("</Body>");
/*      */       } 
/*      */     } 
/*      */     
/*  944 */     sbXml.append("</Req>");
/*      */     
/*  946 */     int s = (sbXml.toString().getBytes()).length;
/*  947 */     String length = String.valueOf(s);
/*  948 */     while (length.length() < 10) {
/*  949 */       length = String.valueOf(length) + " ";
/*      */     }
/*  951 */     String xml = String.valueOf(length) + sbXml.toString();
/*  952 */     System.out.println(xml);
/*  953 */     String sql_insert = "insert into adf4 (ezd001,xml_send,ezd407) values (" + ezd001 + ",'" + xml + "',sysdate)";
/*  954 */     HBUtil.executeUpdate(sql_insert);
/*  955 */     TradeService ts = TradeService.getInstance();
/*  956 */     ITrade it = ts.getITrade();
/*  957 */     String output = it.send(xml).toString();
/*      */     
/*  959 */     return output;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String CZ614(Long ezd001) throws AppException {
/*  969 */     HBSession sess = HBUtil.getHBSession();
/*  970 */     StringBuffer sbXml = new StringBuffer();
/*  971 */     SimpleDateFormat df = new SimpleDateFormat("hh:mm:ss");
/*      */     
/*  973 */     Adf7 adf7 = (Adf7)sess.load(Adf7.class, ezd001);
/*  974 */     String Receaccname = adf7.getReceaccname();
/*  975 */     String Recebanknodename = adf7.getRecebanknodename();
/*  976 */     String Remark = adf7.getRemark();
/*      */ 
/*      */     
/*  979 */     sbXml.append("<Req>");
/*  980 */     sbXml.append("<TransCode>CZ614</TransCode>");
/*  981 */     sbXml.append("<TransNo>" + adf7.getTransno() + "</TransNo>");
/*  982 */     sbXml.append("<TransDate>" + DateUtil.dateToNormalString(adf7.getTransdate()) + "</TransDate>");
/*  983 */     sbXml.append("<TransTime>" + df.format(adf7.getTransdate()) + "</TransTime>");
/*  984 */     sbXml.append("<ProcDate>" + DateUtil.dateToNormalString(adf7.getProcdate()) + "</ProcDate>");
/*  985 */     sbXml.append("<ProcTime>" + df.format(adf7.getProcdate()) + "</ProcTime>");
/*  986 */     sbXml.append("<ReceAccName>" + Receaccname + "</ReceAccName>");
/*  987 */     sbXml.append("<ReceBankAcc>" + adf7.getRecebankacc() + "</ReceBankAcc>");
/*  988 */     sbXml.append("<ReceBankNodeName>" + Recebanknodename + "</ReceBankNodeName>");
/*  989 */     sbXml.append("<ReceBankNodeCode>" + adf7.getRecebanknodecode() + "</ReceBankNodeCode>");
/*  990 */     sbXml.append("<Money>" + adf7.getMoney() + "</Money>");
/*  991 */     sbXml.append("<Remark>" + Remark + "</Remark>");
/*  992 */     sbXml.append("<BalanceProject>" + adf7.getBalanceproject() + "</BalanceProject>");
/*  993 */     sbXml.append("<PaymentType>" + adf7.getPaymenttype() + "</PaymentType>");
/*  994 */     sbXml.append("<ISEND>" + adf7.getIsend() + "</ISEND>");
/*  995 */     sbXml.append("</Req>");
/*      */ 
/*      */     
/*  998 */     int s = (sbXml.toString().getBytes()).length;
/*  999 */     String length = String.valueOf(s);
/* 1000 */     while (length.length() < 10) {
/* 1001 */       length = String.valueOf(length) + " ";
/*      */     }
/* 1003 */     String xml = String.valueOf(length) + sbXml.toString();
/* 1004 */     System.out.println(xml);
/* 1005 */     String sql_insert = "insert into adf9 (ezd001,xml_send,ezd407) values (" + ezd001 + ",'" + xml + "',sysdate)";
/* 1006 */     HBUtil.executeUpdate(sql_insert);
/* 1007 */     TradeService ts = TradeService.getInstance();
/* 1008 */     ITrade it = ts.getITrade();
/* 1009 */     String output = it.send(xml).toString();
/* 1010 */     System.out.println(output);
/* 1011 */     return output;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String CZ614Hz(Adf7 adf7) throws AppException {
/* 1020 */     HBSession sess = HBUtil.getHBSession();
/* 1021 */     StringBuffer sbXml = new StringBuffer();
/* 1022 */     SimpleDateFormat df = new SimpleDateFormat("hh:mm:ss");
/*      */     
/* 1024 */     String Receaccname = adf7.getReceaccname();
/* 1025 */     String Recebanknodename = adf7.getRecebanknodename();
/* 1026 */     String Remark = adf7.getRemark();
/*      */ 
/*      */     
/* 1029 */     sbXml.append("<Req>");
/* 1030 */     sbXml.append("<TransCode>CZ614</TransCode>");
/* 1031 */     sbXml.append("<TransNo>" + adf7.getTransno() + "</TransNo>");
/* 1032 */     sbXml.append("<TransDate>" + DateUtil.dateToNormalString(adf7.getTransdate()) + "</TransDate>");
/* 1033 */     sbXml.append("<TransTime>" + df.format(adf7.getTransdate()) + "</TransTime>");
/* 1034 */     sbXml.append("<ProcDate>" + DateUtil.dateToNormalString(adf7.getProcdate()) + "</ProcDate>");
/* 1035 */     sbXml.append("<ProcTime>" + df.format(adf7.getProcdate()) + "</ProcTime>");
/* 1036 */     sbXml.append("<ReceAccName>闆朵綑棰濅唬鍙戞埛</ReceAccName>");
/* 1037 */     sbXml.append("<ReceBankAcc>00000000</ReceBankAcc>");
/* 1038 */     sbXml.append("<ReceBankNodeName>000000</ReceBankNodeName>");
/* 1039 */     sbXml.append("<ReceBankNodeCode>" + adf7.getRecebanknodecode() + "</ReceBankNodeCode>");
/* 1040 */     sbXml.append("<Money>" + adf7.getMoney() + "</Money>");
/* 1041 */     sbXml.append("<Remark>" + Remark + "</Remark>");
/* 1042 */     sbXml.append("<BalanceProject>" + adf7.getBalanceproject() + "</BalanceProject>");
/* 1043 */     sbXml.append("<PaymentType>" + adf7.getPaymenttype() + "</PaymentType>");
/* 1044 */     sbXml.append("<ISEND>" + adf7.getIsend() + "</ISEND>");
/* 1045 */     sbXml.append("</Req>");
/*      */ 
/*      */     
/* 1048 */     int s = (sbXml.toString().getBytes()).length;
/* 1049 */     String length = String.valueOf(s);
/* 1050 */     while (length.length() < 10) {
/* 1051 */       length = String.valueOf(length) + " ";
/*      */     }
/* 1053 */     String xml = String.valueOf(length) + sbXml.toString();
/* 1054 */     System.out.println(xml);
/* 1055 */     String sql_insert = "insert into adf9 (ezd001,xml_send,ezd407) values (" + HBUtil.getSequence("SQ_EZD001") + ",'" + xml + "',sysdate)";
/* 1056 */     HBUtil.executeUpdate(sql_insert);
/* 1057 */     TradeService ts = TradeService.getInstance();
/* 1058 */     ITrade it = ts.getITrade();
/* 1059 */     String output = it.send(xml).toString();
/* 1060 */     System.out.println(output);
/* 1061 */     return output;
/*      */   }
/*      */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\zerobalance\RequestMessage.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
