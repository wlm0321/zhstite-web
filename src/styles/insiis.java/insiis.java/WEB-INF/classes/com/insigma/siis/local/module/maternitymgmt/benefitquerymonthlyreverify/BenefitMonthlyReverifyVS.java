/*     */ package WEB.com.insigma.siis.local.module.maternitymgmt.benefitquerymonthlyreverify;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FinancePayItemDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.bs.AllocateMonthlyDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.entity.Kf20;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.entity.Kf21;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.entity.Kf22;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.entity.Kf30;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.entity.Kf31;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.entity.Kf32;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.Connection;
/*     */ import java.sql.SQLException;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class BenefitMonthlyReverifyVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<?> query(AllocateMonthlyDTO amdto) throws AppException {
/*  40 */     StringBuffer sql = new StringBuffer();
/*  41 */     String akb022 = null;
/*  42 */     if (amdto.getAkb022().equals("1") && amdto.getParam1().equals("20")) {
/*  43 */       akb022 = " in ('1','4') ";
/*     */     } else {
/*  45 */       akb022 = " = '" + amdto.getAkb022() + "' ";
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
/*  60 */     sql.append("from Kf20 a,Kb01 b where a.aaz107 = b.aaz107  and a.aka018 in('2','3') and a.eaz002 = '1' and a.eke108=40 and a.eae020=40 and b.akb022 " + 
/*  61 */         akb022);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  74 */     if (amdto.getAae030() != null && !amdto.getAae030().equals("")) {
/*  75 */       sql.append(" and a.ake056 >= " + DateUtil.strDateToNum(amdto.getAae030()));
/*     */     }
/*  77 */     if (amdto.getAae031() != null && !amdto.getAae031().equals("")) {
/*  78 */       sql.append(" and a.ake056 <= " + DateUtil.strDateToNum(amdto.getAae031()));
/*     */     }
/*  80 */     if ("4".equals(amdto.getAka018())) {
/*  81 */       sql.append(" and a.aka018 = '2' and a.aae016='0'");
/*     */     }
/*  83 */     if ("5".equals(amdto.getAka018())) {
/*  84 */       sql.append(" and a.aka018 = '3' and a.aae016='1'");
/*     */     }
/*  86 */     if (amdto.getAka028() != null && !amdto.getAka028().equals("")) {
/*  87 */       sql.append(" and a.aka028 = " + amdto.getAka028());
/*     */     }
/*  89 */     if (amdto.getAaz107() != null && !amdto.getAaz107().equals("")) {
/*  90 */       sql.append(" and a.aaz107 = " + amdto.getAaz107());
/*     */     }
/*  92 */     if (amdto.getEkf004() != null && !amdto.getEkf004().equals("")) {
/*  93 */       sql.append(" and b.ekf004= " + amdto.getEkf004() + " ");
/*     */     }
/*  95 */     HBSession sess = HBUtil.getHBSession();
/*  96 */     Query query = sess.createQuery(sql.toString());
/*  97 */     List<?> queryList = query.list();
/*  98 */     if (queryList.size() == 0) {
/*  99 */       return queryList;
/*     */     }
/* 101 */     return queryList;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public AllocateMonthlyDTO queryItem(AllocateMonthlyDTO amdto) {
/* 109 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void saveToAll(AllocateMonthlyDTO amdto) throws Exception {
/* 117 */     JSONArray jList = JSONArray.fromObject(amdto.getGrid1Data());
/* 118 */     AllocateMonthlyDTO amdto1 = new AllocateMonthlyDTO();
/* 119 */     for (int i = 0; i < jList.size(); i++) {
/* 120 */       JSONObject jObj = jList.getJSONObject(i);
/* 121 */       boolean checked = jObj.getBoolean("check");
/* 122 */       String aae016 = jObj.getString("aae016");
/* 123 */       if (checked && aae016.equals("0")) {
/* 124 */         amdto1.setAaz272(Long.valueOf(jObj.getLong("aaz272")));
/* 125 */         save1(amdto1);
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public void save(AllocateMonthlyDTO amdto) throws Exception {
/* 131 */     if (amdto.getFlag().equals("3")) {
/* 132 */       saveToAll(amdto);
/*     */     }
/* 134 */     if (amdto.getFlag().equals("1")) {
/* 135 */       save1(amdto);
/*     */     }
/* 137 */     if (amdto.getFlag().equals("2")) {
/* 138 */       saveNoPass(amdto);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void save1(AllocateMonthlyDTO amdto) throws Exception {
/* 144 */     StringBuffer sql = new StringBuffer();
/* 145 */     sql.append("from Kf20 a where a.aaz272 = " + amdto.getAaz272());
/* 146 */     HBSession sess = HBUtil.getHBSession();
/* 147 */     Query query = sess.createQuery(sql.toString());
/* 148 */     List<Kf20> queryList = query.list();
/* 149 */     Kf20 kf20 = new Kf20();
/* 150 */     kf20 = queryList.get(0);
/* 151 */     kf20.setAka018("3");
/* 152 */     kf20.setAae016("1");
/* 153 */     kf20.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 154 */     kf20.setAae015(HBUtil.getSysdate());
/*     */     
/* 156 */     sess.update(kf20);
/* 157 */     sess.flush();
/*     */     
/* 159 */     Long ead001 = null;
/* 160 */     Connection conn = HBUtil.getHBSession().connection();
/*     */ 
/*     */     
/*     */     try {
/* 164 */       CallableStatement proc = conn.prepareCall("{ call sim_medicaresy.P_MonthVerify(?,?,?,?) }");
/* 165 */       proc.setLong(1, kf20.getAaz272().longValue());
/* 166 */       proc.registerOutParameter(2, 12);
/* 167 */       proc.registerOutParameter(3, 4);
/* 168 */       proc.registerOutParameter(4, 12);
/* 169 */       proc.execute();
/* 170 */       Integer retcode = Integer.valueOf(proc.getInt(3));
/* 171 */       ead001 = Long.valueOf(proc.getLong(2));
/* 172 */       if (retcode.intValue() < 0) {
/* 173 */         throw new AppException(proc.getString(4));
/*     */       }
/* 175 */     } catch (SQLException e) {
/*     */       
/* 177 */       e.printStackTrace();
/*     */     } 
/*     */     
/* 180 */     Kf30 kf30 = new Kf30();
/* 181 */     CopyIgnoreProperty.copy(kf20, kf30);
/* 182 */     kf30.setEad001(ead001);
/* 183 */     sess.save(kf30);
/* 184 */     StringBuffer sql1 = new StringBuffer();
/* 185 */     sql1.append("from Kf22 a where a.aaz272 = " + kf20.getAaz272());
/* 186 */     HBSession sess1 = HBUtil.getHBSession();
/* 187 */     Query query1 = sess1.createQuery(sql1.toString());
/* 188 */     List<Kf22> queryList1 = query1.list();
/* 189 */     int size1 = queryList1.size();
/* 190 */     for (int i = 0; i < size1; i++) {
/* 191 */       Kf22 kf22 = queryList1.get(i);
/* 192 */       Kf32 kf32 = new Kf32();
/* 193 */       CopyIgnoreProperty.copy(kf22, kf32);
/* 194 */       sess.save(kf32);
/*     */     } 
/* 196 */     StringBuffer sql2 = new StringBuffer();
/* 197 */     sql2.append("from Kf21 a where a.aaz272 = " + kf20.getAaz272());
/* 198 */     HBSession sess2 = HBUtil.getHBSession();
/* 199 */     Query query2 = sess2.createQuery(sql2.toString());
/* 200 */     List<Kf21> queryList2 = query2.list();
/* 201 */     int size2 = queryList2.size();
/* 202 */     for (int j = 0; j < size2; j++) {
/* 203 */       FinancePayItemDTO fpidto = new FinancePayItemDTO();
/* 204 */       Kf21 kf21 = queryList2.get(j);
/* 205 */       fpidto.setAaa157(kf21.getAaa157());
/* 206 */       fpidto.setEad018(kf21.getAae282());
/* 207 */       Kf31 kf31 = new Kf31();
/* 208 */       CopyIgnoreProperty.copy(kf21, kf31);
/* 209 */       sess.save(kf31);
/*     */     } 
/* 211 */     sess.flush();
/*     */   }
/*     */   public void saveNoPass(AllocateMonthlyDTO amdto) throws AppException {
/* 214 */     StringBuffer sql = new StringBuffer();
/* 215 */     sql.append("from Kf20Sy a where a.aaz272 = " + amdto.getAaz272());
/* 216 */     HBSession sess = HBUtil.getHBSession();
/* 217 */     Query query = sess.createQuery(sql.toString());
/* 218 */     List<Kf20> queryList = query.list();
/* 219 */     Kf20 kf20 = new Kf20();
/* 220 */     kf20 = queryList.get(0);
/* 221 */     kf20.setEkb011(amdto.getEkb011());
/* 222 */     kf20.setAae016("2");
/* 223 */     kf20.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 224 */     kf20.setAae015(HBUtil.getSysdate());
/* 225 */     sess.update(kf20);
/*     */     
/* 227 */     StringBuffer sql3 = new StringBuffer();
/* 228 */     sql3.append(" update kc25 a set ekz025='1',aaz272=null ");
/* 229 */     sql3.append(" where a.eke111 >=" + kf20.getAae030());
/* 230 */     sql3.append(" and a.eke111 <=" + kf20.getAae031());
/* 231 */     sql3.append(" and a.aaz107 =" + kf20.getAaz107());
/* 232 */     sql3.append(" and a.aka030 = 2 and a.ekz025 = '2' and Aaz272= " + amdto.getAaz272());
/* 233 */     if ("20".equals(kf20.getEke108())) {
/* 234 */       sql3.append(" and a.eae020 in ('20','24','29')");
/*     */     } else {
/* 236 */       sql3.append(" and a.eae020 ='" + kf20.getEke108() + "' ");
/*     */     } 
/* 238 */     HBUtil.executeUpdate(sql3.toString());
/*     */     
/* 240 */     StringBuffer sql4 = new StringBuffer();
/* 241 */     sql4.append(" update kf12 a set aae100='0',aae013='澶嶅鏈€氳繃' ");
/* 242 */     sql4.append(" where a.aaz308 >=" + kf20.getAaz308());
/* 243 */     sql4.append(" and a.aaz272 <=" + kf20.getAaz272());
/* 244 */     sql4.append(" and a.aaz107 =" + kf20.getAaz107());
/* 245 */     HBUtil.executeUpdate(sql4.toString());
/*     */     
/* 247 */     if (kf20.getEke108().equals("20")) {
/* 248 */       StringBuffer sql5 = new StringBuffer();
/* 249 */       sql5.append(" update kf10 a set aka016='0' ");
/* 250 */       sql5.append(" where a.aaz107 =" + kf20.getAaz107());
/* 251 */       sql5.append(" and a.aae002 = " + kf20.getAae002() + " and a.eae020= '20' ");
/* 252 */       sql5.append(" and a.aae100 = '1' and a.aka016 = '1' ");
/* 253 */       HBUtil.executeUpdate(sql5.toString());
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\maternitymgmt\benefitquerymonthlyreverify\BenefitMonthlyReverifyVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
