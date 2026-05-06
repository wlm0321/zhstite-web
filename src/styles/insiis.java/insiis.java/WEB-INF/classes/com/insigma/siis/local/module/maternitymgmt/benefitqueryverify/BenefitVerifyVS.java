/*     */ package WEB.com.insigma.siis.local.module.maternitymgmt.benefitqueryverify;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.entity.Kf20;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.ExpenseVerifyDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.entity.Kc25;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ import org.hibernate.Query;
/*     */ import org.hibernate.SQLQuery;
/*     */ 
/*     */ 
/*     */ public class BenefitVerifyVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<?> querySum(String querytj) throws AppException {
/*  23 */     StringBuffer sql = new StringBuffer();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  34 */     sql.append("select nvl(sum(a.akc264),0)akc264,nvl(sum(a.elc007),0) elc007,nvl(sum(a.ekb065),0) ekb065, nvl(sum(a.ekb066),0) ekb066,nvl(sum(a.akb067),0) akb067,nvl(sum(a.ake038),0) ake038, nvl(sum(a.ake039),0) ake039,nvl(sum(decode(a.eae020,'25',0,a.ake029)),0) ake029,nvl(sum(a.ake035),0)ake035, nvl(sum(a.ake026),0) ake026,nvl(sum(a.eke024),0) eke024,nvl(sum(a.ake043),0) ake043, nvl(sum(a.ake032),0) ake032,nvl(sum(a.ake034),0) ake034,nvl(sum(a.ake036),0) ake036,    nvl(sum(a.eke048),0) eke048,nvl(sum(a.eke046),0) eke046,nvl(sum(a.eke045),0) eke045,  nvl(sum(decode(a.eae020,'25',(nvl(a.ake029,0)+nvl(a.eke133,0)),nvl(a.eke133,0))),0) eke133, nvl(sum(a.ake046),0) ake046,nvl(sum(a.ame001),0) ame001  from Kc25 a,kc29 b,mc08 c where a.aae140=40 and a.aaz217=b.aaz217 and ((a.aaz216=c.aaz217 and a.aka130=51) or (a.aaz217=c.aaz217 and a.aka130=52)) and c.aae100=1 " + 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*  42 */         querytj);
/*     */     
/*  44 */     HBSession sess = HBUtil.getHBSession();
/*  45 */     SQLQuery sQLQuery = sess.createSQLQuery(sql.toString());
/*  46 */     List<?> list = sQLQuery.list();
/*  47 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(ExpenseVerifyDTO evdto) throws Exception {
/*  53 */     System.out.printf("寮€濮嬫椂闂达細" + HBUtil.getSysdate(), new Object[0]);
/*     */     
/*  55 */     String flag = evdto.getFlag();
/*  56 */     String operatename = SysUtil.getCacheCurrentUser().getUser().getOperatorname();
/*  57 */     if (!operatename.equals(evdto.getAae011())) {
/*  58 */       throw new AppException("鎿嶄綔鍛樺嚭鐜板紓甯?);
/*     */     }
/*  60 */     String aae013 = "<" + operatename + "-" + DateUtil.sysDateToNum().toString() + "-" + evdto.getAkb022();
/*  61 */     evdto.setAae013(aae013);
/*     */     
/*  63 */     if (flag.equals("2") || flag.equals("-2")) {
/*  64 */       batchVerify(evdto);
/*     */     
/*     */     }
/*     */     else {
/*     */       
/*  69 */       JSONArray jList = JSONArray.fromObject(evdto.getGrid1Data());
/*  70 */       for (int i = 0; i < jList.size(); i++) {
/*  71 */         JSONObject jObj = jList.getJSONObject(i);
/*     */         
/*  73 */         if (!jObj.get("check").equals("") && jObj.getBoolean("check")) {
/*  74 */           Long aaz216 = Long.valueOf(jObj.getLong("aaz216"));
/*  75 */           Long aae283 = Long.valueOf(jObj.getLong("aae283"));
/*  76 */           evdto.setAaz216(aaz216);
/*  77 */           evdto.setAae283(aae283);
/*  78 */           doSave(evdto);
/*     */         } 
/*     */       } 
/*     */     } 
/*  82 */     System.out.printf("缁撴潫鏃堕棿锛? + HBUtil.getSysdate(), new Object[0]);
/*     */   }
/*     */   
/*     */   public void doSave(ExpenseVerifyDTO evdto) throws Exception {
/*  86 */     HBSession sess = HBUtil.getHBSession();
/*  87 */     StringBuffer sql = new StringBuffer();
/*  88 */     sql.append("from Kc25 a where a.aaz216 = " + evdto.getAaz216() + " and a.aae283=" + evdto.getAae283());
/*  89 */     Query query = sess.createQuery(sql.toString());
/*  90 */     List<Kc25> queryList = query.list();
/*  91 */     Kc25 kc25 = queryList.get(0);
/*  92 */     kc25.setAae013(String.valueOf(kc25.getAae013()) + evdto.getAae013());
/*  93 */     String aae013 = evdto.getAae013();
/*  94 */     if (evdto.getFlag().equals("1")) {
/*  95 */       aae013 = String.valueOf(aae013) + "-鐧诲笎>" + kc25.getAae013();
/*  96 */       kc25.setAae013(aae013);
/*  97 */       kc25.setEkz025("1");
/*  98 */       kc25.setAaz272(null);
/*  99 */       kc25.setEke111(new Long(DateUtil.dateToString(HBUtil.getSysdate(), "yyyyMMdd")));
/*     */     } else {
/*     */       
/* 102 */       aae013 = String.valueOf(aae013) + "-鍙栨秷>" + kc25.getAae013();
/* 103 */       kc25.setAae013(aae013);
/* 104 */       kc25.setEkz025("0");
/* 105 */       kc25.setAaz272(null);
/* 106 */       kc25.setEke111(null);
/*     */     } 
/* 108 */     sess.update(kc25);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void batchVerify(ExpenseVerifyDTO evdto) throws Exception {
/* 114 */     HBSession sess = HBUtil.getHBSession();
/* 115 */     String sql = "";
/* 116 */     List<Kf20> List = sess.createQuery("from Kf20 where aka018 in('1','2') and EKE108='" + evdto.getEae020() + "' and aaz107=" + evdto.getAaz107()).list();
/* 117 */     if (!List.isEmpty()) {
/* 118 */       if (List.size() > 1) {
/* 119 */         throw new AppException("缁撶畻璁板綍寮傚父");
/*     */       }
/* 121 */       Kf20 kf20 = List.get(0);
/* 122 */       sess.delete(kf20);
/* 123 */       sql = " Delete From Kf22 Where Aaz272 = " + kf20.getAaz272();
/* 124 */       HBUtil.executeUpdate(sql.toString());
/* 125 */       sql = " Delete From Kf21 Where Aaz272 = " + kf20.getAaz272();
/* 126 */       HBUtil.executeUpdate(sql.toString());
/* 127 */       sql = " Delete From Kf23 Where Aaz272 = " + kf20.getAaz272();
/* 128 */       HBUtil.executeUpdate(sql.toString());
/*     */     } 
/* 130 */     batchVerify2(evdto);
/*     */   }
/*     */   
/*     */   public void batchVerify2(ExpenseVerifyDTO evdto) throws Exception {
/* 134 */     String aae013 = evdto.getAae013();
/* 135 */     StringBuffer sql = new StringBuffer();
/* 136 */     StringBuffer sql1 = new StringBuffer();
/*     */     
/* 138 */     if (evdto.getFlag().equals("2")) {
/* 139 */       aae013 = String.valueOf(aae013) + "-鐧诲笎>";
/* 140 */       sql.append("update kc25 a set ekz025='1',eke111=to_char(sysdate,'YYYYmmdd'),aaz272=null,aae013='" + aae013 + "'||aae013 ");
/*     */     } else {
/*     */       
/* 143 */       aae013 = String.valueOf(aae013) + "-鍙栨秷>";
/* 144 */       sql.append("update kc25 a set ekz025='0',eke111=null,aae013='" + aae013 + "'||aae013 ");
/*     */     } 
/* 146 */     if ("100".equals(evdto.getEae020().trim())) {
/* 147 */       sql.append(" where a.aae140 in ('20','25') and a.aka030='2' and a.aka077 not in ('3','4') ");
/* 148 */       sql1.append(" where a.aae140 in ('20','25') and a.aka030='2' and a.aka077 not in ('3','4') ");
/* 149 */     } else if ("25".equals(evdto.getEae020().trim())) {
/* 150 */       sql.append(" where a.aae140='25' and a.aka030='2' and a.aka077 not in ('3','4') ");
/* 151 */       sql1.append(" where a.aae140='25' and a.aka030='2' and a.aka077 not in ('3','4') ");
/*     */     } else {
/* 153 */       sql.append(" where a.aae140='20' and a.aka030='2' and a.aka077 not in ('3','4') ");
/* 154 */       sql1.append(" where a.aae140='20' and a.aka030='2' and a.aka077 not in ('3','4') ");
/*     */     } 
/*     */ 
/*     */     
/* 158 */     if (evdto.getAkb022() != null && !evdto.getAkb022().equals("")) {
/* 159 */       if (evdto.getAkb022().equals("4") && evdto.getParam1().equals("4")) {
/* 160 */         sql.append(" and a.aaz107 in (select aaz107 from kb01  where akb022='" + 
/* 161 */             evdto.getAkb022() + "' and aaz107 in (31010020014,31010020007,31010020002) ");
/* 162 */         sql1.append(" and a.aaz107 in (select aaz107 from kb01 where akb022='" + 
/* 163 */             evdto.getAkb022() + "' and aaz107 in (31010020014,31010020007,31010020002) ");
/* 164 */       } else if (evdto.getAkb022().equals("4") && evdto.getParam1().equals("56")) {
/* 165 */         sql.append(" and a.aaz107 in (select aaz107 from kb01  where akb022='" + 
/* 166 */             evdto.getAkb022() + "' and aaz107 not in (31010020014,31010020007,31010020002) ");
/* 167 */         sql1.append(" and a.aaz107 in (select aaz107 from kb01 where akb022='" + 
/* 168 */             evdto.getAkb022() + "' and aaz107 not in (31010020014,31010020007,31010020002) ");
/* 169 */       } else if (evdto.getParam1().equals("56")) {
/* 170 */         sql.append(" and a.aaz107 in (select aaz107 from kb01 where (akb022='" + evdto.getAkb022() + "') ");
/* 171 */         sql1.append(" and a.aaz107 in (select aaz107 from kb01 where (akb022='" + evdto.getAkb022() + "') ");
/*     */       } else {
/* 173 */         sql.append(" and a.aaz107 in (select aaz107 from kb01 where (akb022='" + evdto.getAkb022() + "' or ( akb022 = '4' and aaz107 in (31010020014,31010020007,31010020002))) ");
/* 174 */         sql1.append(" and a.aaz107 in (select aaz107 from kb01 where (akb022='" + evdto.getAkb022() + "' or ( akb022 = '4' and aaz107 in (31010020014,31010020007,31010020002))) ");
/*     */       } 
/* 176 */       if (evdto.getEkf004() != null && !evdto.getEkf004().equals("")) {
/* 177 */         sql.append(" and ekf004= " + evdto.getEkf004());
/* 178 */         sql1.append(" and ekf004= " + evdto.getEkf004());
/*     */       } 
/* 180 */       sql.append(")");
/* 181 */       sql1.append(")");
/*     */     } 
/* 183 */     if (evdto.getAaz107() != null && !evdto.getAaz107().equals("")) {
/* 184 */       sql.append(" and a.aaz107 = " + evdto.getAaz107());
/* 185 */       sql1.append(" and a.aaz107 = " + evdto.getAaz107());
/*     */     } 
/* 187 */     if (evdto.getEkz025() != null && !evdto.getEkz025().equals("")) {
/* 188 */       sql.append(" and (a.ekz025='" + evdto.getEkz025() + "' or a.ekz025 is null)");
/* 189 */       sql1.append(" and (a.ekz025='" + evdto.getEkz025() + "' or a.ekz025 is null)");
/*     */     } else {
/* 191 */       sql.append(" and a.ekz025='" + evdto.getEkz025() + "' ");
/* 192 */       sql1.append(" and a.ekz025='" + evdto.getEkz025() + "' ");
/*     */     } 
/* 194 */     if (evdto.getAke010bg() != null && !evdto.getAke010bg().equals("")) {
/* 195 */       Long ake010bg = DateUtil.strDateToNum1(evdto.getAke010bg().replace("-", ""));
/* 196 */       sql.append(" and a.ake010 >= " + ake010bg);
/* 197 */       sql1.append(" and a.ake010 >= " + ake010bg);
/*     */     } 
/* 199 */     if (evdto.getAke010ed() != null && !evdto.getAke010ed().equals("")) {
/* 200 */       Long ake010ed = DateUtil.strDateToNum1(evdto.getAke010ed().replace("-", ""));
/* 201 */       sql.append(" and a.ake010 <= " + ake010ed);
/* 202 */       sql1.append(" and a.ake010 <= " + ake010ed);
/*     */     } 
/* 204 */     if (evdto.getAac001() != null && !evdto.getAac001().equals("")) {
/* 205 */       sql.append(" and a.aac001= " + evdto.getAac001());
/* 206 */       sql1.append(" and a.aac001= " + evdto.getAac001());
/*     */     } 
/* 208 */     if (evdto.getEac001() != null && !evdto.getEac001().equals("")) {
/* 209 */       sql.append(" and a.aac001 = (select aac001 from ac01 c where a.aac001=c.aac001 and c.eac001='" + evdto.getEac001() + "') ");
/* 210 */       sql1.append(" and a.aac001 = (select aac001 from ac01 c where a.aac001=c.aac001 and c.eac001='" + 
/* 211 */           evdto.getEac001() + "') ");
/*     */     } 
/* 213 */     if (evdto.getEae020() != null) {
/* 214 */       if (evdto.getEae020().equals("20")) {
/* 215 */         sql.append(" and a.eae020 in ('20', '24','29')");
/*     */       }
/* 217 */       if (evdto.getEae020().equals("27")) {
/* 218 */         sql.append(" and a.eae020 = '27'");
/*     */       }
/* 220 */       if (evdto.getEae020().equals("29")) {
/* 221 */         sql.append(" and a.eae020 = '29'");
/*     */       }
/*     */     } 
/* 224 */     if (evdto.getAka078() != null && !evdto.getAka078().equals("") && !evdto.getAka078().equals("0")) {
/* 225 */       sql.append(" and a.aaz217 in (select a.aaz217 from kc25 a,kc29 b where a.aaz217=b.aaz217 and b.aka078 = '" + evdto.getAka078() + "')");
/*     */     }
/* 227 */     sql.append(" ");
/*     */     
/* 229 */     HBUtil.executeUpdate(sql.toString());
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\maternitymgmt\benefitqueryverify\BenefitVerifyVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
