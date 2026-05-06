/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.entity.Kc25;
/*     */ import com.insigma.siis.local.module.medicalmgmt.expenseverifycrosspro.ExpenseVerifyCrossProDTO;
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
/*     */ 
/*     */ public class ExpenseVerifyCrossProBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<?> query(ExpenseVerifyCrossProDTO evdto) throws AppException {
/*  36 */     String flag = evdto.getFlag();
/*  37 */     StringBuffer sql = new StringBuffer();
/*  38 */     sql.append("select a.aaz217,a.aaz216,a.aaz208,a.aac001,a.aac003,a.ake010,b.aae044,a.aaz107,a.ake021,a.ake023, a.ekc004,a.akb081,a.akc264,a.elc007,a.akb067,a.akc021,a.ake035,a.ake029,a.eke024,a.ake043  from Kc24 a, Kb01 b ");
/*     */ 
/*     */     
/*  41 */     sql.append(" where a.aaz107 = b.aaz107 and a.aka030 = '2' and a.ekz025 = '0' and a.eke044='0' ");
/*  42 */     if (flag.equals("1")) {
/*  43 */       sql.append(" and (a.eae020 = '25' or a.eae020 = '26')");
/*     */     }
/*  45 */     if (flag.equals("2")) {
/*  46 */       sql.append(" and a.eae020 = '20'");
/*     */     }
/*  48 */     if (evdto.getAaz107() != null && !evdto.getAaz107().equals("")) {
/*  49 */       sql.append(" and a.aaz107 = " + evdto.getAaz107());
/*     */     }
/*  51 */     if (evdto.getAke010bg() != null && !evdto.getAke010bg().equals("")) {
/*  52 */       Long ake010bg = DateUtil.strDateToNum1(evdto.getAke010bg());
/*  53 */       sql.append(" and a.ake010 >= " + ake010bg);
/*     */     } 
/*  55 */     if (evdto.getAke010ed() != null && !evdto.getAke010ed().equals("")) {
/*  56 */       Long ake010ed = DateUtil.strDateToNum1(evdto.getAke010ed());
/*  57 */       sql.append(" and a.ake010 < " + ake010ed);
/*     */     } 
/*  59 */     if (evdto.getAka130() != null && !evdto.getAka130().equals("")) {
/*  60 */       if (evdto.getAka130().equals("1")) {
/*  61 */         sql.append(" and a.aka130 like '1%'");
/*     */       }
/*  63 */       if (evdto.getAka130().equals("2")) {
/*  64 */         sql.append(" and a.aka130 like '2%'");
/*     */       }
/*     */     } 
/*  67 */     HBSession sess = HBUtil.getHBSession();
/*  68 */     Query query = sess.createQuery(sql.toString());
/*  69 */     query.setFirstResult(0);
/*  70 */     query.setMaxResults(50);
/*  71 */     List<?> queryList = query.list();
/*  72 */     return queryList;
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
/*     */   public List<?> querySum(ExpenseVerifyCrossProDTO evdto) throws AppException {
/*  94 */     StringBuffer sql = new StringBuffer();
/*  95 */     if (evdto.getParam1().equals("2")) {
/*  96 */       sql.append("select nvl(sum(a.akc264),0)akc264,nvl(sum(a.elc007),0) elc007,nvl(sum(a.ekb065),0) ekb065, nvl(sum(a.ekb066),0) ekb066,nvl(sum(a.akb067),0) akb067,nvl(sum(a.ake038),0) ake038, nvl(sum(a.ake039),0) ake039,nvl(sum(decode(a.eae020,'25',0,a.ake029)),0) ake029,nvl(sum(a.ake035),0)ake035, nvl(sum(a.ake026),0) ake026,nvl(sum(a.eke024),0) eke024,nvl(sum(a.ake043),0) ake043, nvl(sum(a.ake032),0) ake032,nvl(sum(a.ake034),0) ake034,nvl(sum(a.ake036),0) ake036,    nvl(sum(a.eke048),0) eke048,nvl(sum(a.eke046),0) eke046,nvl(sum(a.eke045),0) eke045,  nvl(sum(decode(a.eae020,'25',(nvl(a.ake029,0)+nvl(a.eke133,0)),nvl(a.eke133,0))),0) eke133, nvl(sum(a.ake046),0) ake046,nvl(sum(a.eke050),0) eke050,nvl(sum(a.ake069),0) ake069  from Kc25 a,kc29 b,ks16 d where a.aae140 in ('20','25') and a.aaz217=b.aaz217 and a.aka030='2'  and a.aaz107=d.akb020 and a.aaz216=d.aaz216 and d.aae139='1' and d.ake017='1' ");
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
/* 107 */       sql.append("select nvl(sum(a.akc264),0)akc264,nvl(sum(a.elc007),0) elc007,nvl(sum(a.ekb065),0) ekb065, nvl(sum(a.ekb066),0) ekb066,nvl(sum(a.akb067),0) akb067,nvl(sum(a.ake038),0) ake038, nvl(sum(a.ake039),0) ake039,nvl(sum(decode(a.eae020,'25',0,a.ake029)),0) ake029,nvl(sum(a.ake035),0)ake035, nvl(sum(a.ake026),0) ake026,nvl(sum(a.eke024),0) eke024,nvl(sum(a.ake043),0) ake043, nvl(sum(a.ake032),0) ake032,nvl(sum(a.ake034),0) ake034,nvl(sum(a.ake036),0) ake036,    nvl(sum(a.eke048),0) eke048,nvl(sum(a.eke046),0) eke046,nvl(sum(a.eke045),0) eke045,  nvl(sum(decode(a.eae020,'25',(nvl(a.ake029,0)+nvl(a.eke133,0)),nvl(a.eke133,0))),0) eke133, nvl(sum(a.ake046),0) ake046,nvl(sum(a.eke050),0) eke050  from Kc25 a,kc29 b,ks18 d where a.aae140 in ('20','25') and a.aaz217=b.aaz217 and a.aka030='2'  and a.aaz107=d.akb020 and a.aaz216=d.aaz216 and d.aae139='1' and d.ake017='1' ");
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 118 */     if (evdto.getQuerysql() != null && !evdto.getQuerysql().equals("")) {
/* 119 */       sql.append(evdto.getQuerysql());
/*     */     }
/* 121 */     HBSession sess = HBUtil.getHBSession();
/* 122 */     SQLQuery sQLQuery = sess.createSQLQuery(sql.toString());
/* 123 */     List<?> list = sQLQuery.list();
/* 124 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void doSave(ExpenseVerifyCrossProDTO evdto) throws Exception {
/* 133 */     HBSession sess = HBUtil.getHBSession();
/* 134 */     StringBuffer sql = new StringBuffer();
/* 135 */     sql.append("from Kc25 a where a.aaz216 = " + evdto.getAaz216() + " and a.aae283=" + evdto.getAae283());
/* 136 */     Query query = sess.createQuery(sql.toString());
/* 137 */     List<Kc25> queryList = query.list();
/* 138 */     Kc25 kc25 = queryList.get(0);
/* 139 */     kc25.setAae013(String.valueOf(kc25.getAae013()) + evdto.getAae013());
/* 140 */     String aae013 = evdto.getAae013();
/* 141 */     if (evdto.getFlag().equals("1")) {
/* 142 */       aae013 = String.valueOf(aae013) + "-鐧诲笎>" + kc25.getAae013();
/* 143 */       kc25.setAae013(aae013);
/* 144 */       kc25.setEkz025("1");
/* 145 */       kc25.setAaz272(null);
/* 146 */       kc25.setEke111(new Long(DateUtil.dateToString(HBUtil.getSysdate(), "yyyyMMdd")));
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
/* 214 */       aae013 = String.valueOf(aae013) + "-鍙栨秷>" + kc25.getAae013();
/* 215 */       kc25.setAae013(aae013);
/* 216 */       kc25.setEkz025("0");
/* 217 */       kc25.setAaz272(null);
/* 218 */       kc25.setEke111(null);
/*     */     } 
/* 220 */     sess.update(kc25);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void batchVerify(ExpenseVerifyCrossProDTO evdto) throws Exception {
/* 230 */     String aae013 = evdto.getAae013();
/* 231 */     StringBuffer sql = new StringBuffer();
/* 232 */     StringBuffer sql1 = new StringBuffer();
/*     */     
/* 234 */     if (evdto.getFlag().equals("2")) {
/* 235 */       aae013 = String.valueOf(aae013) + "-鐧诲笎>";
/* 236 */       sql.append("update kc25 a set ekz025='1',eke111=to_char(sysdate,'YYYYmmdd'),aaz272=null,aae013='" + aae013 + "'||aae013 ");
/*     */     } else {
/*     */       
/* 239 */       aae013 = String.valueOf(aae013) + "-鍙栨秷>";
/* 240 */       sql.append("update kc25 a set ekz025='0',eke111=null,aae013='" + aae013 + "'||aae013 ");
/*     */     } 
/* 242 */     if ("100".equals(evdto.getEae020().trim())) {
/* 243 */       sql.append(" where a.aae140 in ('20','25') and a.aka030='2' ");
/* 244 */       sql1.append(" where a.aae140 in ('20','25') and a.aka030='2' ");
/* 245 */     } else if ("25".equals(evdto.getEae020().trim())) {
/* 246 */       sql.append(" where a.aae140='25' and a.aka030='2' ");
/* 247 */       sql1.append(" where a.aae140='25' and a.aka030='2' ");
/*     */     } else {
/* 249 */       sql.append(" where a.aae140='20' and a.aka030='2' ");
/* 250 */       sql1.append(" where a.aae140='20' and a.aka030='2' ");
/*     */     } 
/*     */ 
/*     */     
/* 254 */     if (evdto.getAkb022() != null && !evdto.getAkb022().equals("")) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 261 */       sql.append(" and a.aaz107 in (select aaz107 from kb01  where akb022='" + 
/* 262 */           evdto.getAkb022() + "' and aaz107 not in (31010020014,31010020007,31010020002) ");
/* 263 */       sql1.append(" and a.aaz107 in (select aaz107 from kb01 where akb022='" + 
/* 264 */           evdto.getAkb022() + "' and aaz107 not in (31010020014,31010020007,31010020002) ");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 273 */       sql.append(")");
/* 274 */       sql1.append(")");
/*     */     } 
/* 276 */     if (evdto.getAaz107() != null && !evdto.getAaz107().equals("")) {
/* 277 */       sql.append(" and a.aaz107 = " + evdto.getAaz107());
/* 278 */       sql1.append(" and a.aaz107 = " + evdto.getAaz107());
/*     */     } 
/* 280 */     if (evdto.getEkz025() != null && !evdto.getEkz025().equals("")) {
/* 281 */       sql.append(" and (a.ekz025='" + evdto.getEkz025() + "' or a.ekz025 is null)");
/* 282 */       sql1.append(" and (a.ekz025='" + evdto.getEkz025() + "' or a.ekz025 is null)");
/*     */     } else {
/* 284 */       sql.append(" and a.ekz025='" + evdto.getEkz025() + "' ");
/* 285 */       sql1.append(" and a.ekz025='" + evdto.getEkz025() + "' ");
/*     */     } 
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
/* 297 */     if (evdto.getAae002() != null && !evdto.getAae002().equals("")) {
/* 298 */       Long aae002 = evdto.getAae002();
/* 299 */       if (evdto.getParam1().equals("2")) {
/* 300 */         sql.append(" and exists(select 1 from ks16 where aaz216=a.aaz216 and akb020=a.aaz107 and aae139='1' and aae041= " + aae002 + " ) ");
/* 301 */         sql1.append(" and exists(select 1 from ks16 where aaz216=a.aaz216 and akb020=a.aaz107 and aae139='1' and aae041= " + aae002 + " ) ");
/*     */       } else {
/* 303 */         sql.append(" and exists(select 1 from ks18 where aaz216=a.aaz216 and akb020=a.aaz107 and aae139='1' and aae041= " + aae002 + " ) ");
/* 304 */         sql1.append(" and exists(select 1 from ks18 where aaz216=a.aaz216 and akb020=a.aaz107 and aae139='1' and aae041= " + aae002 + " ) ");
/*     */       } 
/*     */     } 
/* 307 */     if (evdto.getAac001() != null && !evdto.getAac001().equals("")) {
/* 308 */       sql.append(" and a.aac001= " + evdto.getAac001());
/* 309 */       sql1.append(" and a.aac001= " + evdto.getAac001());
/*     */     } 
/* 311 */     if (evdto.getEac001() != null && !evdto.getEac001().equals("")) {
/* 312 */       sql.append(" and a.aac001 = (select aac001 from ac01 c where a.aac001=c.aac001 and c.eac001='" + evdto.getEac001() + "') ");
/* 313 */       sql1.append(" and a.aac001 = (select aac001 from ac01 c where a.aac001=c.aac001 and c.eac001='" + 
/* 314 */           evdto.getEac001() + "') ");
/*     */     } 
/* 316 */     if (evdto.getEae020() != null) {
/* 317 */       if (evdto.getEae020().equals("20")) {
/* 318 */         sql.append(" and a.eae020 in ('20', '24','29')");
/*     */       }
/* 320 */       if (evdto.getEae020().equals("27")) {
/* 321 */         sql.append(" and a.eae020 = '27'");
/*     */       }
/* 323 */       if (evdto.getEae020().equals("29")) {
/* 324 */         sql.append(" and a.eae020 = '29'");
/*     */       }
/*     */     } 
/* 327 */     if (evdto.getAka078() != null && !evdto.getAka078().equals("") && !evdto.getAka078().equals("0")) {
/* 328 */       sql.append(" and a.aaz217 in (select a.aaz217 from kc25 a,kc29 b where a.aaz217=b.aaz217 and b.aka078 = '" + evdto.getAka078() + "')");
/*     */     }
/* 330 */     sql.append(" ");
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
/* 423 */     HBUtil.executeUpdate(sql.toString());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void saveEke111Time(ExpenseVerifyCrossProDTO evdto) throws AppException {
/* 432 */     HBSession sess = HBUtil.getHBSession();
/* 433 */     StringBuffer sql = new StringBuffer();
/* 434 */     sql.append("from Kc25 a where a.aaz216 = " + evdto.getAaz216() + " and a.aae283=" + evdto.getAae283());
/* 435 */     Query query = sess.createQuery(sql.toString());
/* 436 */     List<Kc25> queryList = query.list();
/* 437 */     Kc25 kc25 = queryList.get(0);
/* 438 */     kc25.setEkz025("1");
/* 439 */     kc25.setEke111(DateUtil.strDateToNum1(evdto.getEke111()));
/* 440 */     sess.update(kc25);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\reimburseexpensemgmt\bs\ExpenseVerifyCrossProBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
