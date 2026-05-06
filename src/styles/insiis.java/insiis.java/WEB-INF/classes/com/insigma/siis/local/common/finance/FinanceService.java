/*     */ package WEB.com.insigma.siis.local.common.finance;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.oplog.OpLogManager;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.odin.framework.util.StringUtil;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.common.entity.Ae10;
/*     */ import com.insigma.siis.local.business.finance.entity.Ad10;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ab10;
/*     */ import com.insigma.siis.local.common.finance.Adf1;
/*     */ import com.insigma.siis.local.common.finance.FinanceBill;
/*     */ import com.insigma.siis.local.common.finance.FinanceSocket;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.Timestamp;
/*     */ import java.text.SimpleDateFormat;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Date;
/*     */ import java.util.List;
/*     */ import org.hibernate.Transaction;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class FinanceService
/*     */ {
/*     */   static final String DWBM = "070203";
/*     */   static final String SEPARATOR = "|";
/*     */   static final String RECORD_SEPARATOR = ";";
/*     */   static final String FIELD_SEPARATOR = "/";
/*     */   
/*     */   public static void s0551(Long ead001) throws AppException {
/*  40 */     String send = "";
/*  41 */     String eaz101 = "";
/*     */ 
/*     */     
/*  44 */     String eaz104 = "";
/*  45 */     String eaz105 = "";
/*     */ 
/*     */     
/*  48 */     String aae011 = "070203111";
/*  49 */     Date aae036 = HBUtil.getSysdate();
/*  50 */     String eaz108 = "";
/*  51 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/*  53 */     Ad10 ad10 = (Ad10)sess.load(Ad10.class, ead001);
/*  54 */     if (!ad10.getAab033().equals("7")) {
/*  55 */       throw new AppException("缂磋垂鏂瑰紡涓嶆槸璐㈡斂寰佹敹锛?);
/*     */     }
/*     */ 
/*     */     
/*  59 */     if (ad10.getAaa121().equals("A20078")) {
/*  60 */       eaz101 = "90009003";
/*  61 */     } else if (ad10.getAaa121().equals("A20080")) {
/*  62 */       eaz101 = "90009034";
/*  63 */     } else if (ad10.getAaa121().equals("A20082")) {
/*  64 */       eaz101 = "90009037";
/*     */     
/*     */     }
/*     */     else {
/*     */       
/*  69 */       throw new AppException("璇ヤ笟鍔′笉鏀寔璐㈡斂寰佹敹锛?);
/*     */     } 
/*     */     
/*  72 */     List<Ab10> ab10List = sess.createQuery("from Ab10 a where a.ead001=:ead001").setLong("ead001", ead001.longValue()).list();
/*  73 */     Ab10 ab10 = ab10List.get(0);
/*     */     
/*  75 */     Double eaz102 = new Double(ab10.getAab119().longValue());
/*     */     
/*  77 */     Double eaz106 = new Double(Arith.add(ad10.getAae020().doubleValue(), ad10.getAae022().doubleValue()));
/*     */     
/*  79 */     Double eaz103 = Double.valueOf(Arith.round(Arith.div(eaz106.doubleValue(), eaz102.doubleValue()), 2));
/*     */ 
/*     */ 
/*     */     
/*  83 */     if (ad10.getAac001().longValue() == 0L) {
/*     */       
/*  85 */       Ae10 ae10 = (Ae10)sess.load(Ae10.class, ad10.getAaz001());
/*  86 */       eaz105 = ae10.getAab004();
/*     */     } else {
/*     */       
/*  89 */       Ac01 ac01 = (Ac01)sess.load(Ac01.class, ad10.getAac001());
/*  90 */       eaz105 = ac01.getAac003();
/*     */     } 
/*  92 */     eaz104 = "1";
/*  93 */     Long opseno = new Long(OpLogManager.getOpseno());
/*  94 */     Adf1 adf1 = new Adf1();
/*  95 */     adf1.setEad001(ead001);
/*  96 */     adf1.setEaz101(eaz101);
/*  97 */     adf1.setEaz102(eaz102);
/*  98 */     adf1.setEaz103(eaz103);
/*  99 */     adf1.setEaz104(eaz104);
/* 100 */     adf1.setEaz105(eaz105);
/* 101 */     adf1.setEaz106(eaz106);
/* 102 */     adf1.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 103 */     adf1.setAae036(aae036);
/* 104 */     adf1.setEaz109("0");
/* 105 */     adf1.setEae024("0");
/* 106 */     adf1.setOpseno(opseno);
/* 107 */     sess.save(adf1);
/* 108 */     sess.flush();
/* 109 */     sess.refresh(adf1);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 114 */     send = "0551|" + aae011 + "|" + "070203" + "|" + adf1.getEad001() + "|" + adf1.getEaz101() + "|" + adf1.getEaz102() + "|" + adf1.getEaz103() + "|" + 
/* 115 */       adf1.getEaz104() + "|" + adf1.getEaz105() + "|" + adf1.getEaz106() + "|" + "|" + "|" + DateUtil.dateToCompactString(ad10.getAae036()) + "|";
/* 116 */     String receive = FinanceSocket.request(send);
/*     */ 
/*     */     
/* 119 */     String[] rtn = StringUtil.split(receive, "|");
/* 120 */     if (!rtn[0].equals("0000")) {
/* 121 */       throw new AppException("寮€鍏蜂氦娆鹃€氱煡涔﹀け璐?" + rtn[0] + ")锛岃涓庣郴缁熺鐞嗗憳鑱旂郴!");
/*     */     }
/*     */     
/* 124 */     eaz108 = rtn[1];
/*     */     try {
/* 126 */       adf1.setEaz108(eaz108);
/* 127 */       sess.update(adf1);
/* 128 */       sess.flush();
/* 129 */     } catch (Exception e) {
/*     */       
/*     */       try {
/* 132 */         s0552(eaz108);
/* 133 */       } catch (AppException ae) {
/* 134 */         throw new AppException("鍒犻櫎浜ゆ閫氱煡涔﹀け璐ワ紝閫氱煡涔D锛? + eaz108 + "\n璇疯涓嬮€氱煡涔D骞朵笌绯荤粺绠＄悊鍛樿仈绯伙紝鎵嬪伐鍒犻櫎浜ゆ閫氱煡涔?", ae);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void s0552(String eaz108) throws AppException {
/* 148 */     String aae011 = "070203111";
/* 149 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 151 */     List<Adf1> adf1List = sess.createQuery("from Adf1 a where a.eaz108=:eaz108").setString("eaz108", eaz108).list();
/* 152 */     if (adf1List.size() == 1) {
/* 153 */       Adf1 adf1 = adf1List.get(0);
/* 154 */       sess.refresh(adf1);
/* 155 */       if (adf1.getEae024().equals("1")) {
/* 156 */         throw new AppException("閫氱煡涔D锛? + eaz108 + "锛夊凡缁忓垹闄わ紝涓嶈兘鍐嶆鍒犻櫎!");
/*     */       }
/* 158 */       if (adf1.getEaz109().equals("1")) {
/* 159 */         throw new AppException("閫氱煡涔D锛? + eaz108 + "锛夊凡鍒拌处锛屼笉鑳藉垹闄?");
/*     */       }
/* 161 */       adf1.setEae024("1");
/* 162 */       adf1.setEae124(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 163 */       adf1.setEae125(HBUtil.getSysdate());
/* 164 */       sess.update(adf1);
/* 165 */     } else if (adf1List.size() > 1) {
/* 166 */       throw new AppException("閫氱煡涔D锛? + eaz108 + "锛夊搴斿浠戒氦娆鹃€氱煡涔︼紝涓嶈兘鍒犻櫎锛岃涓庣郴缁熺鐞嗗憳鑱旂郴!");
/*     */     } 
/* 168 */     sess.flush();
/*     */ 
/*     */     
/* 171 */     FinanceBill bill = s0553(eaz108);
/* 172 */     if (bill != null && bill.getStatus().equals("宸蹭氦娆?)) {
/* 173 */       throw new AppException("閫氱煡涔D锛? + eaz108 + "锛夎储鏀垮凡鍒拌处锛屼笉鑳藉垹闄?");
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 179 */     if (bill != null) {
/* 180 */       String send = "0552|" + aae011 + "|" + "070203" + "|" + eaz108 + "|";
/* 181 */       String receive = FinanceSocket.request(send);
/* 182 */       String[] rtn = StringUtil.split(receive, "|");
/* 183 */       if (!rtn[0].equals("0000")) {
/* 184 */         throw new AppException("鍒犻櫎浜ゆ閫氱煡涔﹀け璐?" + rtn[0] + ")锛岃涓庣郴缁熺鐞嗗憳鑱旂郴!");
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static FinanceBill s0553(String eaz108) throws AppException {
/* 198 */     String aae011 = "070203111";
/*     */ 
/*     */     
/* 201 */     String send = "0553|" + aae011 + "|" + "070203" + "|" + eaz108 + "|";
/* 202 */     String receive = FinanceSocket.request(send);
/*     */     
/* 204 */     String[] rtn = StringUtil.split(receive, "|");
/* 205 */     if (rtn[0].equals("0000"))
/*     */     {
/* 207 */       throw new AppException("璐㈡斂涓嶅瓨鍦ㄦ閫氱煡涔D锛? + eaz108 + "锛夛紝璇蜂笌绯荤粺绠＄悊鍛樿仈绯?"); } 
/* 208 */     if (rtn[0].equals("0001")) {
/* 209 */       List<FinanceBill> billList = fileToFinanceBillList(rtn[2]);
/* 210 */       if (Integer.parseInt(rtn[1]) != 1) {
/* 211 */         throw new AppException("璐㈡斂杩斿洖璁板綍淇℃伅閿欒锛岃涓庣郴缁熺鐞嗗憳鑱旂郴!");
/*     */       }
/* 213 */       if (Integer.parseInt(rtn[1]) != billList.size()) {
/* 214 */         throw new AppException("璐㈡斂杩斿洖璁板綍淇℃伅閿欒锛岃涓庣郴缁熺鐞嗗憳鑱旂郴!");
/*     */       }
/* 216 */       return billList.get(0);
/* 217 */     }  if (rtn[0].equals("0075")) {
/* 218 */       return null;
/*     */     }
/* 220 */     throw new AppException("鍚戣储鏀挎煡璇氦娆鹃€氱煡涔﹀け璐?" + rtn[0] + ")锛岃涓庣郴缁熺鐞嗗憳鑱旂郴!");
/*     */   }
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
/*     */   public static List<FinanceBill> s0554(String sdate, String edate) throws AppException {
/* 234 */     String aae011 = "070203111";
/* 235 */     String stime = "000000";
/* 236 */     String flag = "0";
/*     */ 
/*     */ 
/*     */     
/* 240 */     String send = "0554|" + aae011 + "|" + "070203" + "|" + sdate + "|" + stime + "|" + edate + "|" + flag + "|";
/* 241 */     String receive = FinanceSocket.request(send);
/*     */     
/* 243 */     String[] rtn = StringUtil.split(receive, "|");
/* 244 */     if (rtn[0].equals("0000"))
/* 245 */       return new ArrayList<FinanceBill>(); 
/* 246 */     if (rtn[0].equals("0001")) {
/* 247 */       List<FinanceBill> billList = fileToFinanceBillList(rtn[2]);
/* 248 */       if (Integer.parseInt(rtn[1]) != billList.size()) {
/* 249 */         throw new AppException("璐㈡斂杩斿洖璁板綍淇℃伅閿欒锛岃涓庣郴缁熺鐞嗗憳鑱旂郴!");
/*     */       }
/* 251 */       return billList;
/* 252 */     }  if (rtn[0].equals("0075")) {
/* 253 */       return new ArrayList<FinanceBill>();
/*     */     }
/*     */     
/* 256 */     throw new AppException("鍚戣储鏀挎煡璇氦娆鹃€氱煡涔﹀け璐?" + rtn[0] + ")锛岃涓庣郴缁熺鐞嗗憳鑱旂郴!");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static List<FinanceBill> fileToFinanceBillList(String file) throws AppException {
/* 267 */     SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
/* 268 */     SimpleDateFormat sdftime = new SimpleDateFormat("yyyyMMdd HHmmss");
/* 269 */     ArrayList<FinanceBill> billList = new ArrayList<FinanceBill>();
/*     */     
/*     */     try {
/* 272 */       String[] records = StringUtil.split(file, ";");
/* 273 */       for (int i = 0; i < records.length; i++) {
/*     */         
/* 275 */         if (records[i] != null && !records[i].equals("")) {
/* 276 */           String[] fields = StringUtil.split(records[i], "/");
/* 277 */           FinanceBill bill = new FinanceBill();
/* 278 */           bill.setDwbm(fields[0]);
/* 279 */           bill.setDwmc(fields[1]);
/* 280 */           bill.setEaz108(fields[2]);
/* 281 */           bill.setEad001(new Long(fields[3]));
/* 282 */           bill.setEaz107(fields[4]);
/* 283 */           bill.setStatus(fields[5]);
/* 284 */           bill.setEaz106(new Double(fields[6]));
/* 285 */           bill.setEaz104(fields[7]);
/* 286 */           bill.setEaz105(fields[8]);
/* 287 */           bill.setAae036(sdf.parse(fields[9]));
/* 288 */           if (fields[10] != null && !fields[10].equals("") && fields[11] != null && !fields[11].equals("")) {
/* 289 */             bill.setAae079(sdftime.parse(String.valueOf(fields[10]) + " " + fields[11]));
/*     */           }
/* 291 */           bill.setOpcode(fields[12]);
/* 292 */           bill.setOpname(fields[13]);
/* 293 */           bill.setAae013(fields[14]);
/* 294 */           bill.setEaz101(fields[15]);
/* 295 */           bill.setEaz101Name(fields[16]);
/* 296 */           bill.setEaz102(new Double(fields[17]));
/* 297 */           bill.setEaz103(new Double(fields[18]));
/* 298 */           bill.setJe1(new Double(fields[19]));
/* 299 */           billList.add(bill);
/*     */         } 
/*     */       } 
/* 302 */     } catch (Exception e) {
/* 303 */       throw new AppException("璐㈡斂杩斿洖淇℃伅瑙ｆ瀽澶辫触锛岃涓庣郴缁熺鐞嗗憳鑱旂郴!", e);
/*     */     } 
/*     */     
/* 306 */     return billList;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void financeInAcctByBankTime() {
/* 313 */     Date sysdate = new Date();
/* 314 */     String sdate = DateUtil.dateToCompactString(sysdate);
/* 315 */     String edate = sdate;
/* 316 */     HBSession sess = HBUtil.getHBSession();
/*     */     try {
/* 318 */       List<FinanceBill> billList = s0554(sdate, edate);
/* 319 */       for (int i = 0; i < billList.size(); i++) {
/* 320 */         FinanceBill bill = billList.get(i);
/* 321 */         if (bill != null && bill.getStatus().equals("宸蹭氦娆?)) {
/* 322 */           financeInAcct(bill.getEaz108(), bill.getAae079(), bill.getEaz101(), bill.getEaz106(), "admin");
/*     */         }
/*     */       } 
/* 325 */     } catch (Exception e) {
/* 326 */       System.out.println(String.valueOf(DateUtil.formatDateTime(new Date())) + " 璐㈡斂缂磋垂鍒拌处澶辫触锛? + e);
/* 327 */       e.printStackTrace();
/*     */     } finally {
/* 329 */       if (sess != null) sess.closeSession();
/*     */     
/*     */     } 
/*     */   }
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
/*     */   public static void financeInAcct(String eaz108, Date aae079, String eaz101, Double eaz106, String aae011) {
/* 344 */     HBSession sess = HBUtil.getHBSession();
/*     */     try {
/* 346 */       CallableStatement cstmt = sess.connection().prepareCall("{call Sbp_Finance.p_Fundentry_Financial(?,?,?,?)}");
/* 347 */       cstmt.setString(1, eaz108);
/* 348 */       cstmt.setDouble(2, eaz106.doubleValue());
/* 349 */       cstmt.setString(3, aae011);
/*     */       
/* 351 */       cstmt.setTimestamp(4, new Timestamp(aae079.getTime()));
/* 352 */       cstmt.execute();
/* 353 */       if (cstmt != null) cstmt.close(); 
/* 354 */     } catch (Exception e) {
/* 355 */       System.out.println(String.valueOf(DateUtil.formatDateTime(new Date())) + " 璐㈡斂缂磋垂鍒拌处澶辫触锛? + e);
/* 356 */       e.printStackTrace();
/*     */     } 
/*     */   }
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
/*     */   public static void deleteUninAcctData(String eaz108) throws AppException {
/* 391 */     Transaction trans = null;
/* 392 */     HBSession sess = null;
/*     */     try {
/* 394 */       sess = HBUtil.getHBSession();
/* 395 */       List<Adf1> adf1List = sess.createQuery("from Adf1 a where a.eaz108=:eaz108").setString("eaz108", eaz108).list();
/* 396 */       if (adf1List.size() <= 0) {
/* 397 */         throw new AppException("閫氱煡涔D锛? + eaz108 + "锛変笉瀛樺湪锛屼笉鑳藉垹闄?");
/*     */       }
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
/* 409 */       trans = sess.getSession().beginTransaction();
/* 410 */       OpLogManager.dutab();
/*     */       
/* 412 */       HBUtil.executeUpdate("delete from ac43 where eaz058 in (select eaz058 from ab10 where ead001 in (select ead001 from adf1 where eaz108='" + eaz108 + "'))");
/* 413 */       HBUtil.executeUpdate("delete from ic53 where eaz058 in (select eaz058 from ab10 where ead001 in (select ead001 from adf1 where eaz108='" + eaz108 + "'))");
/* 414 */       HBUtil.executeUpdate("delete from ab10 where ead001 in (select ead001 from adf1 where eaz108='" + eaz108 + "')");
/* 415 */       HBUtil.executeUpdate("delete from ad10 where ead001 in (select ead001 from adf1 where eaz108='" + eaz108 + "')");
/*     */       
/* 417 */       HBUtil.executeUpdate("update adf1 set aae013=aae013||' 鏈埌璐﹀垹闄? where eaz108='" + eaz108 + "'");
/* 418 */       sess.flush();
/*     */ 
/*     */       
/* 421 */       s0552(eaz108);
/*     */       
/* 423 */       trans.commit();
/* 424 */     } catch (Exception e) {
/* 425 */       if (trans != null) try { trans.rollback(); } catch (Exception exception) {} 
/* 426 */       if (e instanceof AppException) {
/* 427 */         throw (AppException)e;
/*     */       }
/* 429 */       throw new AppException("鍒犻櫎澶辫触", e);
/*     */     } finally {
/*     */       
/* 432 */       if (sess != null) sess.closeSession(); 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\common\finance\FinanceService.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
