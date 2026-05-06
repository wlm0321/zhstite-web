/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.ExpenseVerifyDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.entity.Kc25;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import java.util.List;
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
/*     */ public class ExpenseVerifyBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<?> query(ExpenseVerifyDTO evdto) throws AppException {
/*  35 */     String flag = evdto.getFlag();
/*  36 */     StringBuffer sql = new StringBuffer();
/*  37 */     sql.append("select a.aaz217,a.aaz216,a.aaz208,a.aac001,a.aac003,a.ake010,b.aae044,a.aaz107,a.ake021,a.ake023, a.ekc004,a.akb081,a.akc264,a.elc007,a.akb067,a.akc021,a.ake035,a.ake029,a.eke024,a.ake043  from Kc24 a, Kb01 b ");
/*     */ 
/*     */     
/*  40 */     sql.append(" where a.aaz107 = b.aaz107 and a.aka030 = '2' and a.ekz025 = '0' and a.eke044='0' ");
/*  41 */     if (flag.equals("1")) {
/*  42 */       sql.append(" and (a.eae020 = '25' or a.eae020 = '26')");
/*     */     }
/*  44 */     if (flag.equals("2")) {
/*  45 */       sql.append(" and a.eae020 = '20'");
/*     */     }
/*  47 */     if (evdto.getAaz107() != null && !evdto.getAaz107().equals("")) {
/*  48 */       sql.append(" and a.aaz107 = " + evdto.getAaz107());
/*     */     }
/*  50 */     if (evdto.getAke010bg() != null && !evdto.getAke010bg().equals("")) {
/*  51 */       Long ake010bg = DateUtil.strDateToNum1(evdto.getAke010bg());
/*  52 */       sql.append(" and a.ake010 >= " + ake010bg);
/*     */     } 
/*  54 */     if (evdto.getAke010ed() != null && !evdto.getAke010ed().equals("")) {
/*  55 */       Long ake010ed = DateUtil.strDateToNum1(evdto.getAke010ed());
/*  56 */       sql.append(" and a.ake010 < " + ake010ed);
/*     */     } 
/*  58 */     if (evdto.getAka130() != null && !evdto.getAka130().equals("")) {
/*  59 */       if (evdto.getAka130().equals("1")) {
/*  60 */         sql.append(" and a.aka130 like '1%'");
/*     */       }
/*  62 */       if (evdto.getAka130().equals("2")) {
/*  63 */         sql.append(" and a.aka130 like '2%'");
/*     */       }
/*     */     } 
/*  66 */     HBSession sess = HBUtil.getHBSession();
/*  67 */     Query query = sess.createQuery(sql.toString());
/*  68 */     query.setFirstResult(0);
/*  69 */     query.setMaxResults(50);
/*  70 */     List<?> queryList = query.list();
/*  71 */     return queryList;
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
/*     */   public List<?> querySum(ExpenseVerifyDTO evdto) throws AppException {
/*  93 */     StringBuffer sql = new StringBuffer();
/*  94 */     sql.append("select nvl(sum(a.akc264),0)akc264,nvl(sum(a.elc007),0) elc007,nvl(sum(a.ekb065),0) ekb065, nvl(sum(a.ekb066),0) ekb066,nvl(sum(a.akb067),0) akb067,nvl(sum(a.ake038),0) ake038, nvl(sum(a.ake039),0) ake039,nvl(sum(decode(a.eae020,'25',0,a.ake029)),0) ake029,nvl(sum(a.ake035),0)ake035, nvl(sum(a.ake026),0) ake026,nvl(sum(a.eke024),0) eke024,nvl(sum(a.ake043),0) ake043, nvl(sum(a.ake032),0) ake032,nvl(sum(a.ake034),0) ake034,nvl(sum(a.ake036),0) ake036,    nvl(sum(a.eke048),0) eke048,nvl(sum(a.eke046),0) eke046,nvl(sum(a.eke045),0) eke045,  nvl(sum(decode(a.eae020,'25',(nvl(a.ake029,0)+nvl(a.eke133,0)+Nvl(a.Eke134, 0)),nvl(a.eke133,0)+Nvl(a.Eke134, 0))),0) eke133, nvl(sum(a.ake046),0) ake046,Nvl(Sum(Nvl(a.ake060,0)),0) ake060,nvl(sum(a.eke050),0) eke050,nvl(sum(a.ake069),0) ake069   from Kc25 a,kc29 b where a.aae140 in ('20','25') and a.aaz217=b.aaz217 and a.aka030='2' and a.aka130 <> '10' and a.aka077 not in ('3','4') ");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 103 */     if (evdto.getQuerysql() != null && !evdto.getQuerysql().equals("")) {
/* 104 */       sql.append(evdto.getQuerysql());
/*     */     }
/* 106 */     HBSession sess = HBUtil.getHBSession();
/* 107 */     SQLQuery sQLQuery = sess.createSQLQuery(sql.toString());
/* 108 */     List<?> list = sQLQuery.list();
/* 109 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void doSave(ExpenseVerifyDTO evdto) throws Exception {
/* 118 */     HBSession sess = HBUtil.getHBSession();
/* 119 */     StringBuffer sql = new StringBuffer();
/* 120 */     sql.append("from Kc25 a where a.aaz216 = " + evdto.getAaz216() + " and a.aae283=" + evdto.getAae283());
/* 121 */     Query query = sess.createQuery(sql.toString());
/* 122 */     List<Kc25> queryList = query.list();
/* 123 */     Kc25 kc25 = queryList.get(0);
/* 124 */     kc25.setAae013(String.valueOf(kc25.getAae013()) + evdto.getAae013());
/* 125 */     String aae013 = evdto.getAae013();
/* 126 */     if (evdto.getFlag().equals("1")) {
/* 127 */       aae013 = String.valueOf(aae013) + "-鐧诲笎>" + kc25.getAae013();
/* 128 */       kc25.setAae013(aae013);
/* 129 */       kc25.setEkz025("1");
/* 130 */       kc25.setAaz272(null);
/* 131 */       kc25.setEke111(new Long(DateUtil.dateToString(HBUtil.getSysdate(), "yyyyMMdd")));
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
/*     */     }
/*     */     else {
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
/* 199 */       aae013 = String.valueOf(aae013) + "-鍙栨秷>" + kc25.getAae013();
/* 200 */       kc25.setAae013(aae013);
/* 201 */       kc25.setEkz025("0");
/* 202 */       kc25.setAaz272(null);
/* 203 */       kc25.setEke111(null);
/*     */     } 
/* 205 */     sess.update(kc25);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void batchVerify(ExpenseVerifyDTO evdto) throws Exception {
/* 215 */     String aae013 = evdto.getAae013();
/* 216 */     StringBuffer sql = new StringBuffer();
/* 217 */     StringBuffer sql1 = new StringBuffer();
/*     */     
/* 219 */     if (evdto.getFlag().equals("2")) {
/* 220 */       aae013 = String.valueOf(aae013) + "-鐧诲笎>";
/* 221 */       sql.append("update kc25 a set ekz025='1',eke111=to_char(sysdate,'YYYYmmdd'),aaz272=null,aae013='" + aae013 + "'||aae013 ");
/*     */     } else {
/*     */       
/* 224 */       aae013 = String.valueOf(aae013) + "-鍙栨秷>";
/* 225 */       sql.append("update kc25 a set ekz025='0',eke111=null,aae013='" + aae013 + "'||aae013 ");
/*     */     } 
/* 227 */     if ("100".equals(evdto.getEae020().trim())) {
/* 228 */       sql.append(" where a.aae140 in ('20','25') and a.aka030='2' And a.Aka130 <> '10' and a.aka077 not in ('3','4') ");
/* 229 */       sql1.append(" where a.aae140 in ('20','25') and a.aka030='2' And a.Aka130 <> '10' and a.aka077 not in ('3','4') ");
/* 230 */     } else if ("25".equals(evdto.getEae020().trim())) {
/* 231 */       sql.append(" where a.aae140='25' and a.aka030='2' And a.Aka130 <> '10' and a.aka077 not in ('3','4') ");
/* 232 */       sql1.append(" where a.aae140='25' and a.aka030='2' And a.Aka130 <> '10' and a.aka077 not in ('3','4') ");
/*     */     } else {
/* 234 */       sql.append(" where a.aae140='20' and a.aka030='2' And a.Aka130 <> '10' and a.aka077 not in ('3','4') ");
/* 235 */       sql1.append(" where a.aae140='20' and a.aka030='2' And a.Aka130 <> '10' and a.aka077 not in ('3','4') ");
/*     */     } 
/*     */ 
/*     */     
/* 239 */     if (evdto.getAkb022() != null && !evdto.getAkb022().equals("")) {
/* 240 */       if (evdto.getAkb022().equals("4") && evdto.getParam1().equals("4")) {
/* 241 */         sql.append(" and a.aaz107 in (select aaz107 from kb01  where akb022='" + 
/* 242 */             evdto.getAkb022() + "' and aaz107 in (31010020014,31010020007,31010020002) ");
/* 243 */         sql1.append(" and a.aaz107 in (select aaz107 from kb01 where akb022='" + 
/* 244 */             evdto.getAkb022() + "' and aaz107 in (31010020014,31010020007,31010020002) ");
/* 245 */       } else if (evdto.getAkb022().equals("4") && evdto.getParam1().equals("56")) {
/* 246 */         sql.append(" and a.aaz107 in (select aaz107 from kb01  where akb022='" + 
/* 247 */             evdto.getAkb022() + "' and aaz107 not in (31010020014,31010020007,31010020002) ");
/* 248 */         sql1.append(" and a.aaz107 in (select aaz107 from kb01 where akb022='" + 
/* 249 */             evdto.getAkb022() + "' and aaz107 not in (31010020014,31010020007,31010020002) ");
/* 250 */       } else if (evdto.getParam1().equals("56")) {
/* 251 */         sql.append(" and a.aaz107 in (select aaz107 from kb01 where (akb022='" + evdto.getAkb022() + "') ");
/* 252 */         sql1.append(" and a.aaz107 in (select aaz107 from kb01 where (akb022='" + evdto.getAkb022() + "') ");
/*     */       } else {
/* 254 */         sql.append(" and a.aaz107 in (select aaz107 from kb01 where (akb022='" + evdto.getAkb022() + "' or ( akb022 = '4' and aaz107 in (31010020014,31010020007,31010020002))) ");
/* 255 */         sql1.append(" and a.aaz107 in (select aaz107 from kb01 where (akb022='" + evdto.getAkb022() + "' or ( akb022 = '4' and aaz107 in (31010020014,31010020007,31010020002))) ");
/*     */       } 
/* 257 */       if (evdto.getEkf004() != null && !evdto.getEkf004().equals("")) {
/* 258 */         sql.append(" and ekf004= " + evdto.getEkf004());
/* 259 */         sql1.append(" and ekf004= " + evdto.getEkf004());
/*     */       } 
/* 261 */       sql.append(")");
/* 262 */       sql1.append(")");
/*     */     } 
/* 264 */     if (evdto.getAaz107() != null && !evdto.getAaz107().equals("")) {
/* 265 */       sql.append(" and a.aaz107 = " + evdto.getAaz107());
/* 266 */       sql1.append(" and a.aaz107 = " + evdto.getAaz107());
/*     */     } 
/* 268 */     if (evdto.getEkz025() != null && !evdto.getEkz025().equals("")) {
/* 269 */       sql.append(" and (a.ekz025='" + evdto.getEkz025() + "' or a.ekz025 is null)");
/* 270 */       sql1.append(" and (a.ekz025='" + evdto.getEkz025() + "' or a.ekz025 is null)");
/*     */     } else {
/* 272 */       sql.append(" and a.ekz025='" + evdto.getEkz025() + "' ");
/* 273 */       sql1.append(" and a.ekz025='" + evdto.getEkz025() + "' ");
/*     */     } 
/* 275 */     if (evdto.getAke010bg() != null && !evdto.getAke010bg().equals("")) {
/* 276 */       Long ake010bg = DateUtil.strDateToNum1(evdto.getAke010bg().replace("-", ""));
/* 277 */       sql.append(" and a.ake010 >= " + ake010bg);
/* 278 */       sql1.append(" and a.ake010 >= " + ake010bg);
/*     */     } 
/* 280 */     if (evdto.getAke010ed() != null && !evdto.getAke010ed().equals("")) {
/* 281 */       Long ake010ed = DateUtil.strDateToNum1(evdto.getAke010ed().replace("-", ""));
/* 282 */       sql.append(" and a.ake010 <= " + ake010ed);
/* 283 */       sql1.append(" and a.ake010 <= " + ake010ed);
/*     */     } 
/* 285 */     if (evdto.getAac001() != null && !evdto.getAac001().equals("")) {
/* 286 */       sql.append(" and a.aac001= " + evdto.getAac001());
/* 287 */       sql1.append(" and a.aac001= " + evdto.getAac001());
/*     */     } 
/* 289 */     if (evdto.getEac001() != null && !evdto.getEac001().equals("")) {
/* 290 */       sql.append(" and a.aac001 = (select aac001 from ac01 c where a.aac001=c.aac001 and c.eac001='" + evdto.getEac001() + "') ");
/* 291 */       sql1.append(" and a.aac001 = (select aac001 from ac01 c where a.aac001=c.aac001 and c.eac001='" + 
/* 292 */           evdto.getEac001() + "') ");
/*     */     } 
/* 294 */     if (evdto.getEae020() != null) {
/* 295 */       if (evdto.getEae020().equals("20")) {
/* 296 */         sql.append(" and a.eae020 in ('20', '24','29')");
/*     */       }
/* 298 */       if (evdto.getEae020().equals("27")) {
/* 299 */         sql.append(" and a.eae020 = '27'");
/*     */       }
/* 301 */       if (evdto.getEae020().equals("29")) {
/* 302 */         sql.append(" and a.eae020 = '29'");
/*     */       }
/*     */     } 
/* 305 */     if (evdto.getAka078() != null && !evdto.getAka078().equals("") && !evdto.getAka078().equals("0")) {
/* 306 */       sql.append(" and a.aaz217 in (select a.aaz217 from kc25 a,kc29 b where a.aaz217=b.aaz217 and b.aka078 = '" + evdto.getAka078() + "')");
/*     */     }
/* 308 */     sql.append(" ");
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
/* 401 */     HBUtil.executeUpdate(sql.toString());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void saveEke111Time(ExpenseVerifyDTO evdto) throws AppException {
/* 410 */     HBSession sess = HBUtil.getHBSession();
/* 411 */     StringBuffer sql = new StringBuffer();
/* 412 */     sql.append("from Kc25 a where a.aaz216 = " + evdto.getAaz216() + " and a.aae283=" + evdto.getAae283());
/* 413 */     Query query = sess.createQuery(sql.toString());
/* 414 */     List<Kc25> queryList = query.list();
/* 415 */     Kc25 kc25 = queryList.get(0);
/* 416 */     kc25.setEkz025("1");
/* 417 */     kc25.setEke111(DateUtil.strDateToNum1(evdto.getEke111()));
/* 418 */     sess.update(kc25);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\reimburseexpensemgmt\bs\ExpenseVerifyBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
