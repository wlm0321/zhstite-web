/*     */ package WEB.com.insigma.siis.local.module.maternitymgmt.benefitsubsidyverify;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.ExpenseVerifyDTO;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class BenefitVerifyVS
/*     */   extends VSSupport
/*     */ {
/*     */   public void save(ExpenseVerifyDTO evdto) throws Exception {
/*  45 */     System.out.printf("寮€濮嬫椂闂达細" + HBUtil.getSysdate(), new Object[0]);
/*     */     
/*  47 */     String flag = evdto.getFlag();
/*  48 */     String operatename = SysUtil.getCacheCurrentUser().getUser().getOperatorname();
/*  49 */     if (!operatename.equals(evdto.getAae011())) {
/*  50 */       throw new AppException("鎿嶄綔鍛樺嚭鐜板紓甯?);
/*     */     }
/*  52 */     String aae013 = "<" + operatename + "-" + DateUtil.sysDateToNum().toString() + "-" + evdto.getAkb022();
/*  53 */     evdto.setAae013(aae013);
/*     */     
/*  55 */     if (flag.equals("2") || flag.equals("-2")) {
/*  56 */       System.out.println("鎵ц浜嗘壒閲忔搷浣溿€?);
/*  57 */       batchVerify2(evdto);
/*     */     
/*     */     }
/*     */     else {
/*     */       
/*  62 */       JSONArray jList = JSONArray.fromObject(evdto.getGrid1Data());
/*  63 */       for (int i = 0; i < jList.size(); i++) {
/*  64 */         JSONObject jObj = jList.getJSONObject(i);
/*  65 */         if (!jObj.get("check").equals("") && jObj.getBoolean("check")) {
/*  66 */           Long aaz216 = Long.valueOf(jObj.getLong("aaz216"));
/*  67 */           Long aae283 = Long.valueOf(jObj.getLong("aae283"));
/*  68 */           evdto.setAaz216(aaz216);
/*  69 */           evdto.setAae283(aae283);
/*  70 */           doSave(evdto);
/*     */         } 
/*     */       } 
/*     */     } 
/*  74 */     System.out.printf("缁撴潫鏃堕棿锛? + HBUtil.getSysdate(), new Object[0]);
/*     */   }
/*     */   
/*     */   public void doSave(ExpenseVerifyDTO evdto) throws Exception {
/*  78 */     HBSession sess = HBUtil.getHBSession();
/*     */ 
/*     */     
/*  81 */     if (evdto.getFlag().equals("1")) {
/*  82 */       CallableStatement proc = sess.connection().prepareCall("{ call sim_medicaresy.p_Subsidyverify(?,?,?,?) }");
/*     */       
/*  84 */       proc.setLong(1, evdto.getAaz216().longValue());
/*  85 */       proc.setLong(2, evdto.getAae283().longValue());
/*  86 */       proc.registerOutParameter(3, 12);
/*     */       
/*  88 */       proc.registerOutParameter(4, 12);
/*  89 */       proc.execute();
/*     */       
/*  91 */       if (proc != null) {
/*  92 */         proc.close();
/*     */       }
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 118 */     if (!evdto.getFlag().equals("1")) {
/* 119 */       CallableStatement proc = sess.connection().prepareCall("{ call sim_medicaresy.p_Subsidyverify2(?,?,?,?) }");
/*     */       
/* 121 */       proc.setLong(1, evdto.getAaz216().longValue());
/* 122 */       proc.setLong(2, evdto.getAae283().longValue());
/* 123 */       proc.registerOutParameter(3, 12);
/*     */       
/* 125 */       proc.registerOutParameter(4, 12);
/* 126 */       proc.execute();
/*     */       
/* 128 */       if (proc != null) {
/* 129 */         proc.close();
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void batchVerify2(ExpenseVerifyDTO evdto) throws Exception {
/* 157 */     String aae013 = evdto.getAae013();
/* 158 */     StringBuffer sql = new StringBuffer();
/* 159 */     StringBuffer sql1 = new StringBuffer();
/*     */     
/* 161 */     if (evdto.getFlag().equals("2")) {
/* 162 */       aae013 = String.valueOf(aae013) + "-鐧诲笎>";
/* 163 */       sql.append("update kc25_sy a set ekz025='1',eke111=to_char(sysdate,'YYYYmmdd'),aaz272=null,aae013='" + aae013 + "'||aae013 ");
/*     */     } else {
/*     */       
/* 166 */       aae013 = String.valueOf(aae013) + "-鍙栨秷>";
/* 167 */       sql.append("update kc25_sy a set ekz025='0',eke111=null,aae013='" + aae013 + "'||aae013 ");
/*     */     } 
/* 169 */     if ("100".equals(evdto.getEae020().trim())) {
/* 170 */       sql.append(" where a.aae140 in ('20','25') and a.aka030='2' and a.aka077 not in ('3','4') ");
/* 171 */       sql1.append(" where a.aae140 in ('20','25') and a.aka030='2' and a.aka077 not in ('3','4') ");
/* 172 */     } else if ("25".equals(evdto.getEae020().trim())) {
/* 173 */       sql.append(" where a.aae140='25' and a.aka030='2' and a.aka077 not in ('3','4') ");
/* 174 */       sql1.append(" where a.aae140='25' and a.aka030='2' and a.aka077 not in ('3','4') ");
/*     */     } else {
/* 176 */       sql.append(" where a.aae140='20' and a.aka030='2' and a.aka077 not in ('3','4') ");
/* 177 */       sql1.append(" where a.aae140='20' and a.aka030='2' and a.aka077 not in ('3','4') ");
/*     */     } 
/*     */ 
/*     */     
/* 181 */     if (evdto.getAkb022() != null && !evdto.getAkb022().equals("")) {
/* 182 */       if (evdto.getAkb022().equals("4") && evdto.getParam1().equals("4")) {
/* 183 */         sql.append(" and a.aaz107 in (select aaz107 from kb01  where akb022='" + 
/* 184 */             evdto.getAkb022() + "' and aaz107 in (31010020014,31010020007,31010020002) ");
/* 185 */         sql1.append(" and a.aaz107 in (select aaz107 from kb01 where akb022='" + 
/* 186 */             evdto.getAkb022() + "' and aaz107 in (31010020014,31010020007,31010020002) ");
/* 187 */       } else if (evdto.getAkb022().equals("4") && evdto.getParam1().equals("56")) {
/* 188 */         sql.append(" and a.aaz107 in (select aaz107 from kb01  where akb022='" + 
/* 189 */             evdto.getAkb022() + "' and aaz107 not in (31010020014,31010020007,31010020002) ");
/* 190 */         sql1.append(" and a.aaz107 in (select aaz107 from kb01 where akb022='" + 
/* 191 */             evdto.getAkb022() + "' and aaz107 not in (31010020014,31010020007,31010020002) ");
/* 192 */       } else if (evdto.getParam1().equals("56")) {
/* 193 */         sql.append(" and a.aaz107 in (select aaz107 from kb01 where (akb022='" + evdto.getAkb022() + "') ");
/* 194 */         sql1.append(" and a.aaz107 in (select aaz107 from kb01 where (akb022='" + evdto.getAkb022() + "') ");
/*     */       } else {
/* 196 */         sql.append(" and a.aaz107 in (select aaz107 from kb01 where (akb022='" + evdto.getAkb022() + "' or ( akb022 = '4' and aaz107 in (31010020014,31010020007,31010020002))) ");
/* 197 */         sql1.append(" and a.aaz107 in (select aaz107 from kb01 where (akb022='" + evdto.getAkb022() + "' or ( akb022 = '4' and aaz107 in (31010020014,31010020007,31010020002))) ");
/*     */       } 
/* 199 */       if (evdto.getEkf004() != null && !evdto.getEkf004().equals("")) {
/* 200 */         sql.append(" and ekf004= " + evdto.getEkf004());
/* 201 */         sql1.append(" and ekf004= " + evdto.getEkf004());
/*     */       } 
/* 203 */       sql.append(")");
/* 204 */       sql1.append(")");
/*     */     } 
/* 206 */     if (evdto.getAaz107() != null && !evdto.getAaz107().equals("")) {
/* 207 */       sql.append(" and a.aaz107 = " + evdto.getAaz107());
/* 208 */       sql1.append(" and a.aaz107 = " + evdto.getAaz107());
/*     */     } 
/* 210 */     if (evdto.getEkz025() != null && !evdto.getEkz025().equals("")) {
/* 211 */       sql.append(" and (a.ekz025='" + evdto.getEkz025() + "' or a.ekz025 is null)");
/* 212 */       sql1.append(" and (a.ekz025='" + evdto.getEkz025() + "' or a.ekz025 is null)");
/*     */     } else {
/* 214 */       sql.append(" and a.ekz025='" + evdto.getEkz025() + "' ");
/* 215 */       sql1.append(" and a.ekz025='" + evdto.getEkz025() + "' ");
/*     */     } 
/* 217 */     if (evdto.getAke010bg() != null && !evdto.getAke010bg().equals("")) {
/* 218 */       Long ake010bg = DateUtil.strDateToNum1(evdto.getAke010bg().replace("-", ""));
/* 219 */       sql.append(" and a.ake010 >= " + ake010bg);
/* 220 */       sql1.append(" and a.ake010 >= " + ake010bg);
/*     */     } 
/* 222 */     if (evdto.getAke010ed() != null && !evdto.getAke010ed().equals("")) {
/* 223 */       Long ake010ed = DateUtil.strDateToNum1(evdto.getAke010ed().replace("-", ""));
/* 224 */       sql.append(" and a.ake010 <= " + ake010ed);
/* 225 */       sql1.append(" and a.ake010 <= " + ake010ed);
/*     */     } 
/* 227 */     if (evdto.getAac001() != null && !evdto.getAac001().equals("")) {
/* 228 */       sql.append(" and a.aac001= " + evdto.getAac001());
/* 229 */       sql1.append(" and a.aac001= " + evdto.getAac001());
/*     */     } 
/* 231 */     if (evdto.getEac001() != null && !evdto.getEac001().equals("")) {
/* 232 */       sql.append(" and a.aac001 = (select aac001 from ac01 c where a.aac001=c.aac001 and c.eac001='" + evdto.getEac001() + "') ");
/* 233 */       sql1.append(" and a.aac001 = (select aac001 from ac01 c where a.aac001=c.aac001 and c.eac001='" + 
/* 234 */           evdto.getEac001() + "') ");
/*     */     } 
/* 236 */     if (evdto.getEae020() != null) {
/* 237 */       if (evdto.getEae020().equals("20")) {
/* 238 */         sql.append(" and a.eae020 in ('20', '24','29')");
/*     */       }
/* 240 */       if (evdto.getEae020().equals("27")) {
/* 241 */         sql.append(" and a.eae020 = '27'");
/*     */       }
/* 243 */       if (evdto.getEae020().equals("29")) {
/* 244 */         sql.append(" and a.eae020 = '29'");
/*     */       }
/*     */     } 
/* 247 */     if (evdto.getAka078() != null && !evdto.getAka078().equals("") && !evdto.getAka078().equals("0")) {
/* 248 */       sql.append(" and a.aaz217 in (select a.aaz217 from kc25_sy a,kc29 b where a.aaz217=b.aaz217 and b.aka078 = '" + evdto.getAka078() + "')");
/*     */     }
/* 250 */     sql.append(" ");
/*     */     
/* 252 */     HBUtil.executeUpdate(sql.toString());
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\maternitymgmt\benefitsubsidyverify\BenefitVerifyVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
