/*     */ package WEB.com.insigma.siis.demo.ibmmq;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ad09;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Acd8;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.finance.bs.Ad10DTOS;
/*     */ import com.insigma.siis.local.business.finance.bs.Ad11DTOS;
/*     */ import com.insigma.siis.local.business.finance.entity.Ad10;
/*     */ import com.insigma.siis.local.business.finance.entity.Adf2;
/*     */ import com.insigma.siis.local.business.finance.entity.Adf7;
/*     */ import com.insigma.siis.local.business.zerobalance.Acd10;
/*     */ import com.insigma.siis.local.business.zerobalance.ITrade;
/*     */ import com.insigma.siis.local.business.zerobalance.ResponseMessage;
/*     */ import com.insigma.siis.local.business.zerobalance.TradeService;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.math.BigDecimal;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.Connection;
/*     */ import java.text.DecimalFormat;
/*     */ import java.text.SimpleDateFormat;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Date;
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
/*     */ public class RequestMessage
/*     */ {
/*     */   public Ad11DTOS dto;
/*     */   public Ad10DTOS dtos;
/*     */   
/*     */   public Ad10DTOS getDtos() {
/*  47 */     return this.dtos;
/*     */   }
/*     */   
/*     */   public void setDtos(Ad10DTOS dtos) {
/*  51 */     this.dtos = dtos;
/*     */   }
/*     */   
/*     */   public Ad11DTOS getDto() {
/*  55 */     return this.dto;
/*     */   }
/*     */   
/*     */   public void setDto(Ad11DTOS dto) {
/*  59 */     this.dto = dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toXml() throws AppException {
/*  68 */     int e = 0;
/*  69 */     HBUtil.getSysdate();
/*  70 */     DateUtil dutil = new DateUtil();
/*  71 */     String date = DateUtil.dateToCompactString(HBUtil.getSysdate());
/*  72 */     String dates = DateUtil.dateToNormalString(HBUtil.getSysdate());
/*  73 */     SimpleDateFormat df = new SimpleDateFormat("hh:mm:ss");
/*     */     
/*  75 */     StringBuffer sbXml = new StringBuffer();
/*  76 */     String aaa121 = this.dto.getAaa121().substring(0, 1);
/*  77 */     String aaa121s = "";
/*  78 */     String aac003 = "";
/*  79 */     sbXml.append("<Req>");
/*  80 */     sbXml.append("<TransCode>CZ614</TransCode>");
/*  81 */     sbXml.append("<TransNo>TNO" + date + Long.parseLong(HBUtil.getSequence("CZ_ID_SEQ")) + "</TransNo>");
/*  82 */     sbXml.append("<TransDate>" + dates + "</TransDate>");
/*  83 */     sbXml.append("<TransTime>" + df.format(new Date()) + "</TransTime>");
/*  84 */     sbXml.append("<ProcDate>" + this.dto.getAae036s().substring(0, 10) + "</ProcDate>");
/*  85 */     sbXml.append("<ProcTime>" + this.dto.getAae036s().substring(11, 19) + "</ProcTime>");
/*  86 */     sbXml.append("<ReceAccName>" + this.dto.getAae009() + "</ReceAccName>");
/*  87 */     sbXml.append("<ReceBankAcc>" + this.dto.getAae010() + "</ReceBankAcc>");
/*  88 */     sbXml.append("<ReceBankNodeName>" + this.dto.getAae008() + "</ReceBankNodeName>");
/*  89 */     sbXml.append("<ReceBankNodeCode>" + this.dto.getAae010() + "</ReceBankNodeCode>");
/*  90 */     sbXml.append("<Money>" + this.dto.getSum() + "</Money>");
/*     */ 
/*     */     
/*  93 */     if (aaa121.equals("K") && !this.dto.getAaa121().equals("K10053") && !this.dto.getAaa121().equals("K10003") && !this.dto.getAaa121().equals("K10073") && !this.dto.getAaa121().equals("K10074")) {
/*  94 */       aaa121s = "2011-090001-000006";
/*  95 */       aac003 = "鍖讳繚鎶ラ攢";
/*  96 */     } else if (aaa121.equals("L") && !this.dto.getAaa121().equals("L10026")) {
/*  97 */       aaa121s = "2011-090001-000007";
/*  98 */       aac003 = "宸ヤ激";
/*  99 */     } else if (aaa121.equals("M")) {
/* 100 */       aaa121s = "2011-090001-000008";
/* 101 */       aac003 = "鐢熻偛";
/* 102 */     } else if (aaa121.equals("T")) {
/* 103 */       aac003 = "灞呬繚";
/* 104 */       if (this.dto.getAaa121().equals("T20013")) {
/* 105 */         aaa121s = "2011-090001-000001-001";
/*     */       } else {
/* 107 */         aaa121s = "2011-090001-000004";
/* 108 */         if (this.dto.getAaa121().equals("T20028")) {
/* 109 */           aac003 = "绮剧畝";
/* 110 */           aaa121s = "2011-090001-000009-003";
/*     */         }
/*     */       
/*     */       } 
/* 114 */     } else if (this.dto.getAaa121().equals("K10053") || this.dto.getAaa121().equals("K10003") || this.dto.getAaa121().equals("K10058") || 
/* 115 */       this.dto.getAaa121().equals("A20027") || this.dto.getAaa121().equals("A20029") || this.dto.getAaa121().equals("L10026")) {
/* 116 */       aac003 = "鍏昏€?;
/* 117 */       aaa121s = "2011-090001-000001-001";
/* 118 */     } else if (this.dto.getAaa121().equals("A20028") || this.dto.getAaa121().equals("A20120")) {
/* 119 */       aac003 = "鍏昏€?;
/* 120 */       aaa121s = "2011-090001-000002-001";
/* 121 */     } else if (this.dto.getAaa121().equals("A20024")) {
/* 122 */       aac003 = "鍖荤枟杞Щ";
/* 123 */       aaa121s = "2011-090001-000006";
/* 124 */     } else if (this.dto.getAaa121().equals("A20043")) {
/* 125 */       aac003 = "鍖荤枟鏀粯";
/* 126 */       aaa121s = "2011-090001-000006";
/*     */     
/*     */     }
/* 129 */     else if (this.dto.getAaa121().equals("K10073")) {
/*     */       
/* 131 */       aac003 = "绂讳紤閰嶅伓鏁戝姪鍙戞斁";
/* 132 */       aaa121s = "2011-090001-000009-010";
/*     */     }
/* 134 */     else if (this.dto.getAaa121().equals("K10074")) {
/*     */       
/* 136 */       aac003 = "鏀胯皟浼佸尰鑽垂鏁戝姪";
/* 137 */       aaa121s = "2011-090001-000009-009";
/*     */     }
/* 139 */     else if (aaa121.equals("I")) {
/* 140 */       aac003 = "鍏昏€?;
/* 141 */       if (this.dto.getAaa121().equals("I20006") || this.dto.getAaa121().equals("I10045")) {
/* 142 */         if (this.dto.getAaa121().equals("I20006")) {
/* 143 */           aaa121s = "2011-090001-000009-003";
/*     */         }
/* 145 */         if (this.dto.getAaa121().equals("I10045")) {
/* 146 */           aaa121s = "2011-090001-000002-001";
/*     */         }
/*     */       }
/*     */       else {
/*     */         
/* 151 */         HBSession session = HBUtil.getHBSession();
/* 152 */         if (this.dto.getAaa121().equals("I10032") || this.dto.getAaa121().equals("I10047")) {
/* 153 */           String hqls = "select aae140 from ic05 where aaz308 in (select max(a.aaz308) from ic05 a,ad11 b where a.aae140 in ('10','11','16','13') and a.aac001=b.aac001 and b.aaa121='" + this.dto.getAaa121() + "' and a.aac001=" + this.dto.getAac001s() + " ) ";
/* 154 */           SQLQuery sQLQuery = session.createSQLQuery(hqls);
/* 155 */           List<?> list1 = sQLQuery.list();
/* 156 */           if (list1.size() <= 0) {
/* 157 */             throw new AppException("鏃犲湪鑱屾槑缁嗘暟鎹?);
/*     */           }
/* 159 */           String aae140 = (String)list1.get(0);
/* 160 */           if (aae140.equals("10")) {
/* 161 */             aaa121s = "2011-090001-000001-001";
/* 162 */           } else if (aae140.equals("13")) {
/*     */ 
/*     */             
/* 165 */             aaa121s = "2011-090001-000001-001";
/* 166 */           } else if (aae140.equals("16")) {
/*     */ 
/*     */             
/* 169 */             aaa121s = "2011-090001-000001-001";
/* 170 */           } else if (aae140.equals("11")) {
/* 171 */             aaa121s = "2011-090001-000002-001";
/*     */           } 
/* 173 */         } else if (this.dto.getAaa121().equals("I10018")) {
/* 174 */           aac003 = "鍏昏€?;
/* 175 */           aaa121s = "2011-090001-000009-002";
/*     */         } else {
/* 177 */           String hql = "from Acd8 a where a.ead001=:ead001";
/* 178 */           Query query = session.createQuery(hql);
/* 179 */           query.setString("ead001", this.dto.getEad001s());
/* 180 */           Acd8 acd8 = (Acd8)query.uniqueResult();
/* 181 */           String eae003 = acd8.getEae003();
/* 182 */           if (this.dto.getAaa121().equals("I10009") || this.dto.getAaa121().equals("I10024") || this.dto.getAaa121().equals("I10032") || 
/* 183 */             this.dto.getAaa121().equals("I10031") || this.dto.getAaa121().equals("I10037") || this.dto.getAaa121().equals("I10014")) {
/* 184 */             if (eae003.equals("10")) {
/* 185 */               if (this.dto.getAaa121().equals("I10024"))
/* 186 */               { String hqlss = "select d.aae019 from ad11 a,acd8 b,ac82 c,ac83 d where a.ead001=b.ead001 and b.eaz070=c.eaz070 and c.eaz047=d.eaz047 and d.aaa036 in ('111414','101348') and a.ead001=" + this.dto.getEad001s() + " ";
/* 187 */                 SQLQuery sQLQuery = session.createSQLQuery(hqlss);
/* 188 */                 List<?> lists = sQLQuery.list();
/* 189 */                 if (lists.size() > 0) {
/* 190 */                   aaa121s = "2011-090001-000009-002";
/*     */                 } else {
/* 192 */                   String sql = "select d.aae019 from ad11 a,acd8 b,ac82 c,ac83 d where a.ead001=b.ead001 and b.eaz070=c.eaz070 and c.eaz047=d.eaz047 and d.aaa036 in ('105044') and a.ead001=" + this.dto.getEad001s() + " ";
/* 193 */                   SQLQuery sQLQuery1 = session.createSQLQuery(hqlss);
/* 194 */                   List<?> list2 = sQLQuery1.list();
/* 195 */                   if (list2.size() > 0) {
/* 196 */                     aaa121s = "2011-090001-000001-004";
/*     */                   } else {
/* 198 */                     aaa121s = "2011-090001-000001-001";
/*     */                   } 
/*     */                 }  }
/*     */               else
/* 202 */               { aaa121s = "2011-090001-000001-001"; } 
/* 203 */             } else if (eae003.equals("13")) {
/*     */ 
/*     */               
/* 206 */               aaa121s = "2011-090001-000001-001";
/* 207 */             } else if (eae003.equals("16")) {
/*     */ 
/*     */               
/* 210 */               aaa121s = "2011-090001-000001-001";
/* 211 */             } else if (eae003.equals("11")) {
/* 212 */               aaa121s = "2011-090001-000002-001";
/*     */             } 
/* 214 */           } else if (this.dto.getAaa121().equals("I10026")) {
/* 215 */             aaa121s = "2011-090001-000002-001";
/* 216 */           } else if (this.dto.getAaa121().equals("I20010")) {
/* 217 */             if (eae003.equals("90")) {
/* 218 */               aaa121s = "2011-090001-000001-001";
/* 219 */             } else if (eae003.equals("91")) {
/* 220 */               aaa121s = "2011-090001-000002-001";
/* 221 */             } else if (eae003.equals("92")) {
/* 222 */               aaa121s = "2011-090001-000009-003";
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/* 227 */     } else if (this.dto.getAaa121().equals("A20129")) {
/* 228 */       aac003 = "鍏昏€?;
/* 229 */       aaa121s = "2011-090001-000001-001";
/*     */     } 
/*     */     
/* 232 */     sbXml.append("<Remark>" + SysUtil.getCacheCurrentUser().getUser().getUserid() + aac003 + this.dto.getAac003() + this.dto.getEad050() + "</Remark>");
/* 233 */     sbXml.append("<BalanceProject>" + aaa121s + "</BalanceProject>");
/* 234 */     sbXml.append("<PaymentType>0202</PaymentType>");
/* 235 */     if (this.dto.getAae117s()) {
/* 236 */       e = 1;
/*     */     } else {
/* 238 */       e = 0;
/*     */     } 
/* 240 */     sbXml.append("<ISEND>" + e + "</ISEND>");
/* 241 */     sbXml.append("</Req>");
/* 242 */     int s = (sbXml.toString().getBytes()).length;
/* 243 */     String length = String.valueOf(s);
/* 244 */     while (length.length() < 10) {
/* 245 */       length = String.valueOf(length) + " ";
/*     */     }
/* 247 */     String xml = String.valueOf(length) + sbXml.toString();
/* 248 */     System.out.println(xml);
/* 249 */     TradeService ts = TradeService.getInstance();
/* 250 */     ITrade it = ts.getITrade();
/* 251 */     String output = it.send(xml).toString();
/* 252 */     System.out.println(output);
/* 253 */     return output;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toXmls(String procdate) throws AppException {
/* 261 */     HBUtil.getSysdate();
/* 262 */     DateUtil dutil = new DateUtil();
/* 263 */     String date = DateUtil.dateToCompactString(HBUtil.getSysdate());
/* 264 */     String dates = DateUtil.dateToNormalString(HBUtil.getSysdate());
/* 265 */     SimpleDateFormat df = new SimpleDateFormat("hh:mm:ss");
/* 266 */     int k = 0;
/* 267 */     int a = 0;
/* 268 */     int b = 0;
/* 269 */     int d = 0;
/* 270 */     int n = 0;
/* 271 */     int c = 0;
/*     */     
/* 273 */     date = HBUtil.getValueFromTab("aaa005", "aa01", "aaa001='BNO'");
/* 274 */     String bizNo = "BNO" + date;
/* 275 */     Long procdates = DateUtil.strDateToNum(procdate);
/* 276 */     HBSession session = HBUtil.getHBSession();
/* 277 */     String sql = "select sum(a.money),count(a.num) from Acd10 a where a.aae002=" + procdates;
/*     */     
/* 279 */     SQLQuery sQLQuery1 = session.createSQLQuery(sql);
/* 280 */     List<?> list1 = sQLQuery1.list();
/* 281 */     if (list1.size() <= 0) {
/* 282 */       throw new AppException("鏃犳槑缁嗘暟鎹?);
/*     */     }
/* 284 */     k = ((BigDecimal)((Object[])list1.get(0))[1]).intValue();
/* 285 */     if (k % 500 > 0) {
/* 286 */       d = k / 500 + 1;
/*     */     } else {
/* 288 */       d = k / 500;
/*     */     } 
/* 290 */     String hql = "";
/* 291 */     String hqls = "";
/* 292 */     String Sqls = "select nvl(max(eaz083),0),nvl(max(num),0),nvl(max(BIZNO),'0') from Acd_log";
/* 293 */     SQLQuery sQLQuery2 = session.createSQLQuery(Sqls);
/* 294 */     List<?> list = sQLQuery2.list();
/* 295 */     int zz = (int)((BigDecimal)((Object[])list.get(0))[0]).longValue();
/* 296 */     int zs = (int)((BigDecimal)((Object[])list.get(0))[1]).longValue();
/* 297 */     String bizno_old = ((Object[])list.get(0))[2].toString();
/*     */     
/* 299 */     if (zz != 0) {
/* 300 */       a = zz + 500;
/* 301 */       bizNo = bizno_old;
/*     */     } else {
/* 303 */       a = 0;
/*     */     } 
/* 305 */     for (int x = zs; x < d; ) {
/* 306 */       x++;
/*     */       
/* 308 */       if (k - a > 0) {
/* 309 */         b = a + 500;
/*     */       } else {
/* 311 */         b = k;
/*     */       } 
/* 313 */       hql = "select * from Acd10 a where  a.num >" + a + " and a.num<=" + b + " and a.aae002=" + procdates;
/* 314 */       hqls = "select count(*),sum(a.money) from Acd10 a where  a.aae002=" + procdates + " and a.num >" + a + " and a.num<=" + b;
/* 315 */       long eaz083 = a;
/* 316 */       a = b;
/* 317 */       SQLQuery sQLQuery = session.createSQLQuery(hqls);
/* 318 */       CommonQueryBS query = new CommonQueryBS();
/* 319 */       query.setConnection(session.connection());
/* 320 */       query.setQuerySQL(hql);
/* 321 */       Vector<?> vector = query.query();
/* 322 */       Iterator<?> iterator = vector.iterator();
/* 323 */       List<Acd10> lst = new ArrayList<Acd10>();
/* 324 */       while (iterator.hasNext()) {
/* 325 */         HashMap tmp = (HashMap)iterator.next();
/* 326 */         Acd10 dto = new Acd10();
/* 327 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 328 */         lst.add(dto);
/*     */       } 
/*     */       
/* 331 */       List<?> list2 = sQLQuery.list();
/* 332 */       if (list2.size() <= 0) {
/* 333 */         throw new AppException("鏃犳槑缁嗘暟鎹?);
/*     */       }
/* 335 */       n = ((BigDecimal)((Object[])list2.get(0))[0]).intValue();
/*     */       
/* 337 */       if (lst != null && !lst.isEmpty()) {
/* 338 */         StringBuffer sbXml = new StringBuffer();
/* 339 */         sbXml.append("<Req>");
/* 340 */         sbXml.append("<Head>");
/* 341 */         sbXml.append("<BizNo>" + bizNo + "</BizNo>");
/* 342 */         sbXml.append("<TransCode>CZ613</TransCode>");
/* 343 */         sbXml.append("<TransNo>TNO" + date + x + "</TransNo>");
/* 344 */         if (x == d) {
/* 345 */           c = 1;
/*     */         } else {
/* 347 */           c = 0;
/*     */         } 
/* 349 */         sbXml.append("<LastTrans>" + c + "</LastTrans>");
/* 350 */         sbXml.append("<TransDate>" + dates + "</TransDate>");
/* 351 */         sbXml.append("<TransTime>" + df.format(new Date()) + "</TransTime>");
/* 352 */         sbXml.append("<TotalTrans>" + d + "</TotalTrans>");
/* 353 */         sbXml.append("<TotalRecord>" + k + "</TotalRecord>");
/* 354 */         if (list1.size() > 0) {
/* 355 */           sbXml.append("<TotalMoney>" + Double.valueOf(((BigDecimal)((Object[])list1.get(0))[0]).doubleValue()) + "</TotalMoney>");
/*     */         }
/* 357 */         sbXml.append("<CurTotalRecord>" + n + "</CurTotalRecord>");
/* 358 */         sbXml.append("<CurTotalMoney>" + Double.valueOf(((BigDecimal)((Object[])list2.get(0))[1]).doubleValue()) + "</CurTotalMoney>");
/* 359 */         sbXml.append("</Head>");
/*     */         
/* 361 */         for (int j = 0; j < lst.size(); j++) {
/* 362 */           sbXml.append("<Body>");
/*     */           
/* 364 */           sbXml.append("<Sequ>" + ((Acd10)lst.get(j)).getNum() + "</Sequ>");
/* 365 */           sbXml.append("<ProcDate>" + ((Acd10)lst.get(j)).getProcdate() + "</ProcDate>");
/* 366 */           sbXml.append("<ProcTime>" + ((Acd10)lst.get(j)).getProctime() + "</ProcTime>");
/* 367 */           sbXml.append("<ND>" + ((Acd10)lst.get(j)).getNd() + "</ND>");
/* 368 */           sbXml.append("<Month>" + ((Acd10)lst.get(j)).getMonth() + "</Month>");
/* 369 */           sbXml.append("<Day>" + ((Acd10)lst.get(j)).getDay() + "</Day>");
/* 370 */           sbXml.append("<ProjectCode>" + ((Acd10)lst.get(j)).getProjectcode() + "</ProjectCode>");
/* 371 */           sbXml.append("<ProjectName>" + ((Acd10)lst.get(j)).getProjectname() + "</ProjectName>");
/* 372 */           sbXml.append("<AssuranceCode>" + ((Acd10)lst.get(j)).getAssurancecode() + "</AssuranceCode>");
/* 373 */           sbXml.append("<AssuranceName>" + ((Acd10)lst.get(j)).getAssurancename() + "</AssuranceName>");
/* 374 */           sbXml.append("<RetireTypeCode>" + ((Acd10)lst.get(j)).getRetiretypecode() + "</RetireTypeCode>");
/* 375 */           sbXml.append("<RetireTypeName>" + ((Acd10)lst.get(j)).getRetiretypename() + "</RetireTypeName>");
/* 376 */           sbXml.append("<IndividualCode>" + ((Acd10)lst.get(j)).getIndividualcode() + "</IndividualCode>");
/* 377 */           sbXml.append("<HandbookNo>" + ((Acd10)lst.get(j)).getHandbookno() + "</HandbookNo>");
/* 378 */           sbXml.append("<IdentityCard>" + ((Acd10)lst.get(j)).getIdentitycard() + "</IdentityCard>");
/* 379 */           sbXml.append("<UserName>" + ((Acd10)lst.get(j)).getUsername() + "</UserName>");
/* 380 */           sbXml.append("<SsNo>" + ((Acd10)lst.get(j)).getSsno() + "</SsNo>");
/* 381 */           sbXml.append("<Tel>" + ((Acd10)lst.get(j)).getTel() + "</Tel>");
/* 382 */           sbXml.append("<Addr>" + ((Acd10)lst.get(j)).getAddr() + "</Addr>");
/* 383 */           sbXml.append("<PostCode>" + ((Acd10)lst.get(j)).getPostcode() + "</PostCode>");
/* 384 */           sbXml.append("<Money>" + ((Acd10)lst.get(j)).getMoney() + "</Money>");
/* 385 */           sbXml.append("<PayBankCode>" + ((Acd10)lst.get(j)).getPaybankcode() + "</PayBankCode>");
/* 386 */           sbXml.append("<PayBankName>" + ((Acd10)lst.get(j)).getPaybankname() + "</PayBankName>");
/* 387 */           sbXml.append("<PayBankAcc>" + ((Acd10)lst.get(j)).getPaybankacc() + "</PayBankAcc>");
/* 388 */           sbXml.append("<ReceAccName>" + ((Acd10)lst.get(j)).getReceaccname() + "</ReceAccName>");
/* 389 */           sbXml.append("<ReceBankAcc>" + ((Acd10)lst.get(j)).getRecebankacc() + "</ReceBankAcc>");
/* 390 */           sbXml.append("<ReceBankNodeName>" + ((Acd10)lst.get(j)).getRecebanknodename() + "</ReceBankNodeName>");
/* 391 */           sbXml.append("<ReceBankNodeCode>" + ((Acd10)lst.get(j)).getRecebankacccode() + "</ReceBankNodeCode>");
/* 392 */           sbXml.append("<OtherPlace>" + ((Acd10)lst.get(j)).getOtherplace() + "</OtherPlace>");
/* 393 */           sbXml.append("<UserTypeCode>" + ((Acd10)lst.get(j)).getUsertypecode() + "</UserTypeCode>");
/* 394 */           sbXml.append("<UserTypeName>" + ((Acd10)lst.get(j)).getUsertypename() + "</UserTypeName>");
/* 395 */           sbXml.append("<CoTypeCode>" + ((Acd10)lst.get(j)).getCotypecode() + "</CoTypeCode>");
/* 396 */           sbXml.append("<CoTypeName>" + ((Acd10)lst.get(j)).getCotypename() + "</CoTypeName>");
/* 397 */           sbXml.append("<Remark> </Remark>");
/* 398 */           sbXml.append("<BalanceProject>" + ((Acd10)lst.get(j)).getBalanceproject() + "</BalanceProject>");
/* 399 */           sbXml.append("</Body>");
/*     */         } 
/* 401 */         sbXml.append("</Req>");
/* 402 */         int s = (sbXml.toString().getBytes()).length;
/* 403 */         String length = String.valueOf(s);
/* 404 */         while (length.length() < 10) {
/* 405 */           length = String.valueOf(length) + " ";
/*     */         }
/* 407 */         String xml = String.valueOf(length) + sbXml.toString();
/* 408 */         TradeService ts = TradeService.getInstance();
/* 409 */         ITrade it = ts.getITrade();
/* 410 */         String output = it.sends(xml).toString();
/*     */         
/* 412 */         ResponseMessage rms = new ResponseMessage();
/* 413 */         rms.setXml(output);
/* 414 */         rms.fromXmlByPays();
/*     */ 
/*     */         
/* 417 */         Connection conn = HBUtil.getHBSession().connection();
/*     */         try {
/* 419 */           CallableStatement proc = conn.prepareCall("{ call TEST.P_LogSuccess(?,?,?) }");
/* 420 */           proc.setLong(1, eaz083);
/* 421 */           proc.setLong(2, x);
/* 422 */           proc.setString(3, bizNo);
/* 423 */           proc.execute();
/* 424 */         } catch (Exception e) {
/* 425 */           e.printStackTrace();
/* 426 */           throw new AppException("璐㈡斂鍙戦€佹棩蹇楀紓甯革紒");
/*     */         } 
/*     */       } 
/*     */     } 
/* 430 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toXmlls() throws AppException {
/* 438 */     int e = 0;
/* 439 */     String as = "";
/* 440 */     String bm = "";
/* 441 */     HBUtil.getSysdate();
/* 442 */     DateUtil dutil = new DateUtil();
/* 443 */     String date = DateUtil.dateToCompactString(HBUtil.getSysdate());
/* 444 */     String dates = DateUtil.dateToNormalString(HBUtil.getSysdate());
/* 445 */     SimpleDateFormat df = new SimpleDateFormat("hh:mm:ss");
/* 446 */     this.dtos.setEad168(Double.valueOf((new DecimalFormat("#0.00")).format(this.dtos.getEad168())));
/* 447 */     StringBuffer sbXml = new StringBuffer();
/* 448 */     String aaa121 = this.dtos.getAaa121().substring(0, 1);
/* 449 */     HBSession sess = HBUtil.getHBSession();
/* 450 */     String hql = "select a.eac001,a.aae135,a.aac003 from Ac01 a where a.aac001=" + this.dtos.getAac001();
/* 451 */     SQLQuery sQLQuery = sess.createSQLQuery(hql);
/* 452 */     List<?> list = sQLQuery.list();
/* 453 */     if (list.size() > 0) {
/* 454 */       this.dtos.setAae135((String)((Object[])list.get(0))[1]);
/* 455 */       this.dtos.setEac001((String)((Object[])list.get(0))[0]);
/* 456 */       this.dtos.setAac003((String)((Object[])list.get(0))[2]);
/*     */     } 
/* 458 */     sbXml.append("<Req>");
/* 459 */     sbXml.append("<Head>");
/* 460 */     sbXml.append("<TransCode>CZ615</TransCode>");
/* 461 */     String sy = HBUtil.getSequence("CZ_ID_SEQ");
/* 462 */     int st = (sy.getBytes()).length;
/* 463 */     String lengths = String.valueOf(st);
/* 464 */     while (sy.length() < 10) {
/* 465 */       sy = "0" + sy;
/*     */     }
/* 467 */     sbXml.append("<TransNo>TNO" + date + sy + "</TransNo>");
/* 468 */     sbXml.append("<TransDate>" + dates + "</TransDate>");
/* 469 */     sbXml.append("<TransTime>" + df.format(new Date()) + "</TransTime>");
/*     */     
/* 471 */     Query query = sess.createQuery("from Ad09 a where a.aaz002=(select a.aaz002 from Ad09 a where a.ead001=:ead001) and a.ead001!=:ead001")
/* 472 */       .setLong("ead001", this.dtos.getEad001());
/* 473 */     List<Ad09> listAd09 = query.list();
/* 474 */     int count = listAd09.size() + 1;
/*     */ 
/*     */     
/* 477 */     sbXml.append("<TotalRecord>" + count + "</TotalRecord>");
/*     */     
/* 479 */     sbXml.append("<TotalMoney>" + this.dtos.getEad168() + "</TotalMoney>");
/* 480 */     sbXml.append("<ChargeeName>" + this.dtos.getAac003() + "</ChargeeName>");
/* 481 */     if (aaa121.equals("T") && !this.dtos.getAae140().equals("12")) {
/* 482 */       sbXml.append("<TownCode>" + this.dtos.getEab009() + "</TownCode>");
/*     */     } else {
/* 484 */       sbXml.append("<TownCode>090001</TownCode>");
/*     */     } 
/* 486 */     sbXml.append("<LastPayDate></LastPayDate>");
/* 487 */     sbXml.append("<SsNo>" + this.dtos.getEac001() + "</SsNo>");
/* 488 */     if (aaa121.equals("T") && !this.dtos.getAaa121().equals("T20020") && !this.dtos.getAaa121().equals("T20025")) {
/* 489 */       sbXml.append("<Type>0</Type>");
/*     */     } else {
/* 491 */       sbXml.append("<Type>1</Type>");
/*     */     } 
/* 493 */     sbXml.append("<Ss01>" + this.dtos.getAae135() + "</Ss01>");
/* 494 */     sbXml.append("<Ss02></Ss02>");
/* 495 */     sbXml.append("<Ss03></Ss03>");
/* 496 */     sbXml.append("<Ss04></Ss04>");
/* 497 */     sbXml.append("<Ss05></Ss05>");
/* 498 */     sbXml.append("<Ss06></Ss06>");
/* 499 */     sbXml.append("<Ss07></Ss07>");
/* 500 */     sbXml.append("<Ss08></Ss08>");
/* 501 */     sbXml.append("<Ss09></Ss09>");
/* 502 */     sbXml.append("<Ss10></Ss10>");
/* 503 */     sbXml.append("</Head>");
/*     */     
/* 505 */     sbXml.append("<Body>");
/*     */ 
/*     */     
/* 508 */     if (count > 1) {
/* 509 */       if (count != 2) {
/* 510 */         throw new AppException("璋冪敤璐㈡斂鎺ュ彛鍑洪敊锛氳亴淇濇姷鎵ｄ笉鑳借秴杩囦袱绗斻€?);
/*     */       }
/* 512 */       query = sess.createQuery("from Ad10 b where b.ead001 in (select a.ead001 from Ad09 a where a.aaz002=(select a.aaz002 from Ad09 a where a.ead001=:ead001) and a.ead001!=:ead001)")
/*     */         
/* 514 */         .setLong("ead001", this.dtos.getEad001());
/*     */ 
/*     */       
/* 517 */       List<Ad10> list_ad10 = query.list();
/* 518 */       Double ead168 = Double.valueOf(0.0D);
/* 519 */       for (Ad10 i : list_ad10)
/*     */       {
/* 521 */         ead168 = Double.valueOf(Arith.add(ead168.doubleValue(), i.getEad168().doubleValue()));
/*     */       }
/* 523 */       Double sum = Double.valueOf(Arith.add(ead168.doubleValue(), this.dtos.getEad168().doubleValue()));
/*     */       
/* 525 */       for (int num = 1; num <= 2; num++) {
/* 526 */         String aae140; if (num == 2) {
/* 527 */           sbXml.append("</Body>");
/* 528 */           sbXml.append("<Body>");
/*     */         } 
/* 530 */         sbXml.append("<Sequ>" + num + "</Sequ>");
/* 531 */         if (this.dtos.getAae140().equals("10")) {
/* 532 */           as = "0101";
/*     */         } else {
/* 534 */           throw new AppException("璋冪敤璐㈡斂鎺ュ彛鍑洪敊锛氫笉鍏佽闈炶亴淇濈殑鎶垫墸銆?);
/*     */         } 
/*     */         
/* 537 */         if (num == 1) {
/* 538 */           aae140 = "10";
/* 539 */           as = "0101";
/*     */         } else {
/* 541 */           aae140 = "12";
/* 542 */           as = "0103";
/*     */         } 
/*     */         
/* 545 */         sbXml.append("<AssuranceCode>" + as + "</AssuranceCode>");
/* 546 */         String hqls = "from Ac20 a where a.aac001=" + this.dtos.getAac001() + " and a.aae140='" + aae140 + "' order by a.aaz157 desc";
/* 547 */         Query querys = sess.createQuery(hqls);
/* 548 */         List<Ac20> lists = querys.list();
/* 549 */         if (lists.size() > 0) {
/* 550 */           bm = ((Ac20)lists.get(0)).getAaz289().toString();
/*     */         }
/*     */         
/* 553 */         sbXml.append("<ChargeStdprcCode>" + bm + "</ChargeStdprcCode>");
/* 554 */         if (num == 1) {
/* 555 */           sbXml.append("<Money>" + sum + "</Money>");
/*     */         } else {
/* 557 */           sbXml.append("<Money>" + -ead168.doubleValue() + "</Money>");
/*     */         } 
/*     */ 
/*     */         
/* 561 */         sbXml.append("<Remark> </Remark>");
/* 562 */         sbXml.append("<Yl01> </Yl01>");
/* 563 */         sbXml.append("<Yl02> </Yl02>");
/* 564 */         sbXml.append("<Yl03> </Yl03>");
/* 565 */         sbXml.append("<Yl04> </Yl04>");
/* 566 */         sbXml.append("<Yl05> </Yl05>");
/* 567 */         sbXml.append("<Yl06> </Yl06>");
/* 568 */         sbXml.append("<Yl07> </Yl07>");
/* 569 */         sbXml.append("<Yl08> </Yl08>");
/* 570 */         sbXml.append("<Yl09> </Yl09>");
/* 571 */         sbXml.append("<Yl10> </Yl10>");
/*     */       } 
/*     */     } else {
/* 574 */       sbXml.append("<Sequ>1</Sequ>");
/* 575 */       if (this.dtos.getAae140().equals("10")) {
/* 576 */         as = "0101";
/* 577 */       } else if (this.dtos.getAae140().equals("11")) {
/* 578 */         as = "0102";
/* 579 */       } else if (this.dtos.getAae140().equals("12")) {
/* 580 */         as = "0103";
/* 581 */       } else if (this.dtos.getAae140().equals("20")) {
/* 582 */         as = "0201";
/* 583 */       } else if (this.dtos.getAae140().equals("30")) {
/* 584 */         as = "0301";
/* 585 */       } else if (this.dtos.getAae140().equals("40")) {
/* 586 */         as = "0401";
/* 587 */       } else if (this.dtos.getAae140().equals("50")) {
/* 588 */         as = "0501";
/*     */       } 
/* 590 */       if ((this.dtos.getAaa121().equals("T20020") || this.dtos.getAaa121().equals("T20025")) && this.dtos.getAae140().equals("12")) {
/* 591 */         as = "1103";
/*     */       }
/* 593 */       if (this.dtos.getAaa121().equals("A21004") && this.dtos.getAae140().equals("10")) {
/* 594 */         as = "1101";
/*     */       }
/* 596 */       sbXml.append("<AssuranceCode>" + as + "</AssuranceCode>");
/* 597 */       String hqls = "select a.aaz289 from ac20 a where a.aac001=" + this.dtos.getAac001() + " and a.aae140='" + this.dtos.getAae140() + "' ";
/* 598 */       SQLQuery sQLQuery1 = sess.createSQLQuery(hqls);
/* 599 */       List<?> lists = sQLQuery1.list();
/* 600 */       if (lists.size() > 0) {
/* 601 */         bm = (String)((Object[])list.get(0))[0];
/*     */       }
/* 603 */       if (bm == null || bm.equals("")) {
/* 604 */         bm = "2001";
/*     */       }
/* 606 */       sbXml.append("<ChargeStdprcCode>" + bm + "</ChargeStdprcCode>");
/* 607 */       sbXml.append("<Money>" + this.dtos.getEad168() + "</Money>");
/* 608 */       sbXml.append("<Remark> </Remark>");
/* 609 */       sbXml.append("<Yl01> </Yl01>");
/* 610 */       sbXml.append("<Yl02> </Yl02>");
/* 611 */       sbXml.append("<Yl03> </Yl03>");
/* 612 */       sbXml.append("<Yl04> </Yl04>");
/* 613 */       sbXml.append("<Yl05> </Yl05>");
/* 614 */       sbXml.append("<Yl06> </Yl06>");
/* 615 */       sbXml.append("<Yl07> </Yl07>");
/* 616 */       sbXml.append("<Yl08> </Yl08>");
/* 617 */       sbXml.append("<Yl09> </Yl09>");
/* 618 */       sbXml.append("<Yl10> </Yl10>");
/*     */     } 
/*     */     
/* 621 */     sbXml.append("</Body>");
/* 622 */     sbXml.append("</Req>");
/*     */     
/* 624 */     int s = (sbXml.toString().getBytes()).length;
/* 625 */     String length = String.valueOf(s);
/* 626 */     while (length.length() < 10) {
/* 627 */       length = String.valueOf(length) + " ";
/*     */     }
/*     */     
/* 630 */     String xml = String.valueOf(length) + sbXml.toString();
/* 631 */     System.out.println(xml);
/* 632 */     TradeService ts = TradeService.getInstance();
/* 633 */     ITrade it = ts.getITrade();
/* 634 */     String output = it.send(xml).toString();
/*     */     
/* 636 */     return output;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String CZ615(Long ezd001) throws AppException {
/* 647 */     String date = DateUtil.dateToCompactString(HBUtil.getSysdate());
/* 648 */     String dates = DateUtil.dateToNormalString(HBUtil.getSysdate());
/* 649 */     SimpleDateFormat df = new SimpleDateFormat("hh:mm:ss");
/* 650 */     StringBuffer sbXml = new StringBuffer();
/* 651 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 653 */     sbXml.append("<Req>");
/* 654 */     sbXml.append("<Head>");
/* 655 */     sbXml.append("<TransCode>CZ615</TransCode>");
/* 656 */     String sy = HBUtil.getSequence("CZ_ID_SEQ");
/* 657 */     while (sy.length() < 10) {
/* 658 */       sy = "0" + sy;
/*     */     }
/* 660 */     sbXml.append("<TransNo>TNO" + date + sy + "</TransNo>");
/* 661 */     sbXml.append("<TransDate>" + dates + "</TransDate>");
/* 662 */     sbXml.append("<TransTime>" + df.format(new Date()) + "</TransTime>");
/*     */     
/* 664 */     Query query = sess.createQuery("from Adf2 a where a.ezd001=:ezd001").setLong("ezd001", ezd001.longValue());
/* 665 */     Adf2 adf2 = (Adf2)query.uniqueResult();
/*     */     
/* 667 */     String sql = "select count(distinct a.ezd010) mxts from Adf3 a where a.ezd001=" + ezd001;
/* 668 */     CommonQueryBS query_2 = new CommonQueryBS();
/* 669 */     query_2.setConnection(sess.connection());
/* 670 */     query_2.setQuerySQL(sql);
/* 671 */     Vector<?> vector1 = query_2.query();
/* 672 */     Iterator<?> iterator1 = vector1.iterator();
/* 673 */     Long ezd002 = Long.valueOf(0L);
/* 674 */     if (iterator1.hasNext()) {
/* 675 */       HashMap tmp = (HashMap)iterator1.next();
/*     */       
/* 677 */       if (tmp.get("mxts") != null) {
/* 678 */         ezd002 = Long.valueOf(tmp.get("mxts").toString());
/*     */       }
/*     */     } 
/*     */     
/* 682 */     sbXml.append("<TotalRecord>" + ezd002 + "</TotalRecord>");
/* 683 */     sbXml.append("<TotalMoney>" + Double.valueOf((new DecimalFormat("#0.00")).format(adf2.getEzd003())) + "</TotalMoney>");
/* 684 */     sbXml.append("<ChargeeName>" + adf2.getAac003() + "</ChargeeName>");
/* 685 */     sbXml.append("<TownCode>" + adf2.getEzd005() + "</TownCode>");
/* 686 */     sbXml.append("<LastPayDate>" + DateUtil.dateToNormalString(adf2.getEzd004()) + "</LastPayDate>");
/* 687 */     sbXml.append("<SsNo>" + adf2.getEac001() + "</SsNo>");
/* 688 */     sbXml.append("<Type>" + adf2.getEzd006() + "</Type>");
/* 689 */     sbXml.append("<Ss01>" + adf2.getEaz101() + "</Ss01>");
/* 690 */     sbXml.append("<Ss02></Ss02>");
/* 691 */     sbXml.append("<Ss03></Ss03>");
/* 692 */     sbXml.append("<Ss04></Ss04>");
/* 693 */     sbXml.append("<Ss05></Ss05>");
/* 694 */     sbXml.append("<Ss06></Ss06>");
/* 695 */     sbXml.append("<Ss07>" + adf2.getEaz107() + "</Ss07>");
/* 696 */     sbXml.append("<Ss08></Ss08>");
/* 697 */     sbXml.append("<Ss09></Ss09>");
/* 698 */     sbXml.append("<Ss10></Ss10>");
/* 699 */     sbXml.append("</Head>");
/*     */ 
/*     */     
/* 702 */     sql = "select a.ezd010 ezd010,a.aaz289 aaz289,sum(ead168) ead168 from Adf3 a where a.ezd001=" + ezd001 + " group by a.ezd010,a.aaz289";
/* 703 */     CommonQueryBS query_3 = new CommonQueryBS();
/* 704 */     query_3.setConnection(sess.connection());
/* 705 */     query_3.setQuerySQL(sql);
/* 706 */     Vector<?> vector2 = query_3.query();
/* 707 */     Iterator<?> iterator2 = vector2.iterator();
/* 708 */     int num = 0;
/* 709 */     if (iterator2.hasNext()) {
/* 710 */       String ezd010 = "";
/* 711 */       String aaz289 = "";
/* 712 */       String ead168 = "";
/* 713 */       while (iterator2.hasNext()) {
/* 714 */         HashMap tmp = (HashMap)iterator2.next();
/* 715 */         if (tmp.get("ezd010") != null) {
/* 716 */           ezd010 = tmp.get("ezd010").toString();
/*     */         }
/* 718 */         if (tmp.get("aaz289") != null) {
/* 719 */           aaz289 = tmp.get("aaz289").toString();
/*     */         }
/* 721 */         if (tmp.get("ead168") != null) {
/* 722 */           ead168 = tmp.get("ead168").toString();
/*     */         }
/*     */         
/* 725 */         num++;
/* 726 */         sbXml.append("<Body>");
/* 727 */         sbXml.append("<Sequ>" + num + "</Sequ>");
/* 728 */         sbXml.append("<AssuranceCode>" + ezd010 + "</AssuranceCode>");
/* 729 */         sbXml.append("<ChargeStdprcCode>" + aaz289 + "</ChargeStdprcCode>");
/* 730 */         sbXml.append("<Money>" + ead168 + "</Money>");
/* 731 */         sbXml.append("<Remark> </Remark>");
/* 732 */         sbXml.append("<Yl01>" + adf2.getAae135() + "</Yl01>");
/* 733 */         sbXml.append("<Yl02> </Yl02>");
/* 734 */         sbXml.append("<Yl03> </Yl03>");
/* 735 */         sbXml.append("<Yl04> </Yl04>");
/* 736 */         sbXml.append("<Yl05> </Yl05>");
/* 737 */         sbXml.append("<Yl06> </Yl06>");
/* 738 */         sbXml.append("<Yl07> </Yl07>");
/* 739 */         sbXml.append("<Yl08> </Yl08>");
/* 740 */         sbXml.append("<Yl09> </Yl09>");
/* 741 */         sbXml.append("<Yl10> </Yl10>");
/* 742 */         sbXml.append("</Body>");
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 748 */     sbXml.append("</Req>");
/*     */     
/* 750 */     int s = (sbXml.toString().getBytes()).length;
/* 751 */     String length = String.valueOf(s);
/* 752 */     while (length.length() < 10) {
/* 753 */       length = String.valueOf(length) + " ";
/*     */     }
/* 755 */     String xml = String.valueOf(length) + sbXml.toString();
/* 756 */     System.out.println(xml);
/* 757 */     String sql_insert = "insert into adf4 (ezd001,xml_send,ezd407) values (" + ezd001 + ",'" + xml + "',sysdate)";
/* 758 */     HBUtil.executeUpdate(sql_insert);
/* 759 */     TradeService ts = TradeService.getInstance();
/* 760 */     ITrade it = ts.getITrade();
/* 761 */     String output = it.send(xml).toString();
/*     */     
/* 763 */     return output;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String BackCZ615(Long ezd001) throws AppException {
/* 774 */     String date = DateUtil.dateToCompactString(HBUtil.getSysdate());
/* 775 */     String dates = DateUtil.dateToNormalString(HBUtil.getSysdate());
/* 776 */     SimpleDateFormat df = new SimpleDateFormat("hh:mm:ss");
/* 777 */     StringBuffer sbXml = new StringBuffer();
/* 778 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 780 */     sbXml.append("<Req>");
/* 781 */     sbXml.append("<Head>");
/* 782 */     sbXml.append("<TransCode>CZ615</TransCode>");
/* 783 */     String sy = HBUtil.getSequence("CZ_ID_SEQ");
/* 784 */     while (sy.length() < 10) {
/* 785 */       sy = "0" + sy;
/*     */     }
/* 787 */     sbXml.append("<TransNo>TNO" + date + sy + "</TransNo>");
/* 788 */     sbXml.append("<TransDate>" + dates + "</TransDate>");
/* 789 */     sbXml.append("<TransTime>" + df.format(new Date()) + "</TransTime>");
/*     */     
/* 791 */     Query query = sess.createQuery("from Adf2 a where a.ezd001=:ezd001").setLong("ezd001", ezd001.longValue());
/* 792 */     Adf2 adf2 = (Adf2)query.uniqueResult();
/*     */     
/* 794 */     String sql = "select count(distinct a.ezd010) mxts from Adf3 a where a.ezd001=" + ezd001 + " and a.aaa121<>'T20023'";
/* 795 */     CommonQueryBS query_2 = new CommonQueryBS();
/* 796 */     query_2.setConnection(sess.connection());
/* 797 */     query_2.setQuerySQL(sql);
/* 798 */     Vector<?> vector1 = query_2.query();
/* 799 */     Iterator<?> iterator1 = vector1.iterator();
/* 800 */     Long ezd002 = Long.valueOf(0L);
/* 801 */     if (iterator1.hasNext()) {
/* 802 */       HashMap tmp = (HashMap)iterator1.next();
/*     */       
/* 804 */       if (tmp.get("mxts") != null) {
/* 805 */         ezd002 = Long.valueOf(tmp.get("mxts").toString());
/*     */       }
/*     */     } 
/*     */     
/* 809 */     sbXml.append("<TotalRecord>" + ezd002 + "</TotalRecord>");
/* 810 */     sbXml.append("<TotalMoney>" + Double.valueOf((new DecimalFormat("#0.00")).format(adf2.getEzd003())) + "</TotalMoney>");
/* 811 */     sbXml.append("<ChargeeName>" + adf2.getAac003() + "</ChargeeName>");
/* 812 */     sbXml.append("<TownCode>" + adf2.getEzd005() + "</TownCode>");
/*     */     
/* 814 */     sbXml.append("<LastPayDate></LastPayDate>");
/* 815 */     sbXml.append("<SsNo>" + adf2.getEac001() + "</SsNo>");
/* 816 */     sbXml.append("<Type>" + adf2.getEzd006() + "</Type>");
/* 817 */     sbXml.append("<Ss01>" + adf2.getEaz101() + "</Ss01>");
/* 818 */     sbXml.append("<Ss02>1</Ss02>");
/* 819 */     sbXml.append("<Ss03>" + adf2.getEzd404() + "</Ss03>");
/* 820 */     sbXml.append("<Ss04></Ss04>");
/* 821 */     sbXml.append("<Ss05></Ss05>");
/* 822 */     sbXml.append("<Ss06></Ss06>");
/* 823 */     sbXml.append("<Ss07>" + adf2.getEaz101() + "</Ss07>");
/* 824 */     sbXml.append("<Ss08></Ss08>");
/* 825 */     sbXml.append("<Ss09></Ss09>");
/* 826 */     sbXml.append("<Ss10></Ss10>");
/* 827 */     sbXml.append("</Head>");
/*     */ 
/*     */     
/* 830 */     sql = "select a.ezd010 ezd010,a.aaz289 aaz289,sum(ead168) ead168 from Adf3 a where a.ezd001=" + ezd001 + " and a.aaa121<>'T20023' group by a.ezd010,a.aaz289";
/* 831 */     CommonQueryBS query_3 = new CommonQueryBS();
/* 832 */     query_3.setConnection(sess.connection());
/* 833 */     query_3.setQuerySQL(sql);
/* 834 */     Vector<?> vector2 = query_3.query();
/* 835 */     Iterator<?> iterator2 = vector2.iterator();
/* 836 */     int num = 0;
/* 837 */     if (iterator2.hasNext()) {
/* 838 */       String ezd010 = "";
/* 839 */       String aaz289 = "";
/* 840 */       String ead168 = "";
/* 841 */       while (iterator2.hasNext()) {
/* 842 */         HashMap tmp = (HashMap)iterator2.next();
/* 843 */         if (tmp.get("ezd010") != null) {
/* 844 */           ezd010 = tmp.get("ezd010").toString();
/*     */         }
/* 846 */         if (tmp.get("aaz289") != null) {
/* 847 */           aaz289 = tmp.get("aaz289").toString();
/*     */         }
/* 849 */         if (tmp.get("ead168") != null) {
/* 850 */           ead168 = tmp.get("ead168").toString();
/*     */         }
/*     */         
/* 853 */         num++;
/* 854 */         sbXml.append("<Body>");
/* 855 */         sbXml.append("<Sequ>" + num + "</Sequ>");
/* 856 */         sbXml.append("<AssuranceCode>" + ezd010 + "</AssuranceCode>");
/* 857 */         sbXml.append("<ChargeStdprcCode>" + aaz289 + "</ChargeStdprcCode>");
/* 858 */         sbXml.append("<Money>" + ead168 + "</Money>");
/* 859 */         sbXml.append("<Remark> </Remark>");
/* 860 */         sbXml.append("<Yl01> </Yl01>");
/* 861 */         sbXml.append("<Yl02> </Yl02>");
/* 862 */         sbXml.append("<Yl03> </Yl03>");
/* 863 */         sbXml.append("<Yl04> </Yl04>");
/* 864 */         sbXml.append("<Yl05> </Yl05>");
/* 865 */         sbXml.append("<Yl06> </Yl06>");
/* 866 */         sbXml.append("<Yl07> </Yl07>");
/* 867 */         sbXml.append("<Yl08> </Yl08>");
/* 868 */         sbXml.append("<Yl09> </Yl09>");
/* 869 */         sbXml.append("<Yl10> </Yl10>");
/* 870 */         sbXml.append("</Body>");
/*     */       } 
/*     */     } 
/*     */     
/* 874 */     sbXml.append("</Req>");
/*     */     
/* 876 */     int s = (sbXml.toString().getBytes()).length;
/* 877 */     String length = String.valueOf(s);
/* 878 */     while (length.length() < 10) {
/* 879 */       length = String.valueOf(length) + " ";
/*     */     }
/* 881 */     String xml = String.valueOf(length) + sbXml.toString();
/* 882 */     System.out.println(xml);
/* 883 */     String sql_insert = "insert into adf4 (ezd001,xml_send,ezd407) values (" + ezd001 + ",'" + xml + "',sysdate)";
/* 884 */     HBUtil.executeUpdate(sql_insert);
/* 885 */     TradeService ts = TradeService.getInstance();
/* 886 */     ITrade it = ts.getITrade();
/* 887 */     String output = it.send(xml).toString();
/*     */     
/* 889 */     return output;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String CZ614(Long ezd001) throws AppException {
/* 899 */     HBSession sess = HBUtil.getHBSession();
/* 900 */     StringBuffer sbXml = new StringBuffer();
/* 901 */     SimpleDateFormat df = new SimpleDateFormat("hh:mm:ss");
/*     */     
/* 903 */     Adf7 adf7 = (Adf7)sess.load(Adf7.class, ezd001);
/* 904 */     String Receaccname = adf7.getReceaccname();
/* 905 */     String Recebanknodename = adf7.getRecebanknodename();
/* 906 */     String Remark = adf7.getRemark();
/*     */ 
/*     */     
/* 909 */     sbXml.append("<Req>");
/* 910 */     sbXml.append("<TransCode>CZ614</TransCode>");
/* 911 */     sbXml.append("<TransNo>" + adf7.getTransno() + "</TransNo>");
/* 912 */     sbXml.append("<TransDate>" + DateUtil.dateToNormalString(adf7.getTransdate()) + "</TransDate>");
/* 913 */     sbXml.append("<TransTime>" + df.format(adf7.getTransdate()) + "</TransTime>");
/* 914 */     sbXml.append("<ProcDate>" + DateUtil.dateToNormalString(adf7.getProcdate()) + "</ProcDate>");
/* 915 */     sbXml.append("<ProcTime>" + df.format(adf7.getProcdate()) + "</ProcTime>");
/* 916 */     sbXml.append("<ReceAccName>" + Receaccname + "</ReceAccName>");
/* 917 */     sbXml.append("<ReceBankAcc>" + adf7.getRecebankacc() + "</ReceBankAcc>");
/* 918 */     sbXml.append("<ReceBankNodeName>" + Recebanknodename + "</ReceBankNodeName>");
/* 919 */     sbXml.append("<ReceBankNodeCode>" + adf7.getRecebanknodecode() + "</ReceBankNodeCode>");
/* 920 */     sbXml.append("<Money>" + adf7.getMoney() + "</Money>");
/* 921 */     sbXml.append("<Remark>" + Remark + "</Remark>");
/* 922 */     sbXml.append("<BalanceProject>" + adf7.getBalanceproject() + "</BalanceProject>");
/* 923 */     sbXml.append("<PaymentType>" + adf7.getPaymenttype() + "</PaymentType>");
/* 924 */     sbXml.append("<ISEND>" + adf7.getIsend() + "</ISEND>");
/* 925 */     sbXml.append("</Req>");
/*     */ 
/*     */     
/* 928 */     int s = (sbXml.toString().getBytes()).length;
/* 929 */     String length = String.valueOf(s);
/* 930 */     while (length.length() < 10) {
/* 931 */       length = String.valueOf(length) + " ";
/*     */     }
/* 933 */     String xml = String.valueOf(length) + sbXml.toString();
/* 934 */     System.out.println(xml);
/* 935 */     String sql_insert = "insert into adf9 (ezd001,xml_send,ezd407) values (" + ezd001 + ",'" + xml + "',sysdate)";
/* 936 */     HBUtil.executeUpdate(sql_insert);
/* 937 */     TradeService ts = TradeService.getInstance();
/* 938 */     ITrade it = ts.getITrade();
/* 939 */     String output = it.send(xml).toString();
/* 940 */     System.out.println(output);
/* 941 */     return output;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\demo\ibmmq\RequestMessage.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
