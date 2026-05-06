/*     */ package WEB.com.insigma.siis.local.module.maternitymgmt.benefitquerymonthlyverify;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.bs.AllocateMonthlyDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.bs.AllocateMonthlyVerifyBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.entity.Kf20;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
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
/*     */ 
/*     */ public class BenefitMonthlyVerifyVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<?> query(AllocateMonthlyDTO amdto) throws AppException {
/*  33 */     StringBuffer sql = new StringBuffer();
/*  34 */     sql.append("from Kf20 a,Kb01 b where a.aaz107 = b.aaz107 and a.aka018='2' and a.aae016='0' and a.eae020='40' ");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  70 */     if (amdto.getAae030() != null && !amdto.getAae030().equals("")) {
/*  71 */       sql.append(" and a.ake056 >= " + DateUtil.strDateToNum(amdto.getAae030()));
/*     */     }
/*  73 */     if (amdto.getAae031() != null && !amdto.getAae031().equals("")) {
/*  74 */       sql.append(" and a.ake056 <= " + DateUtil.strDateToNum(amdto.getAae031()));
/*     */     }
/*  76 */     if ("3".equals(amdto.getAka018())) {
/*  77 */       sql.append(" and a.eaz002 = '0'");
/*     */     }
/*  79 */     if ("4".equals(amdto.getAka018())) {
/*  80 */       sql.append(" and a.eaz002 = '1'");
/*     */     }
/*  82 */     if (amdto.getAka028() != null && !amdto.getAka028().equals("")) {
/*  83 */       sql.append(" and a.aka028 = " + amdto.getAka028());
/*     */     }
/*  85 */     if (amdto.getAaz107() != null && !amdto.getAaz107().equals("")) {
/*  86 */       sql.append(" and a.aaz107 = " + amdto.getAaz107());
/*     */     }
/*  88 */     if (amdto.getEkf004() != null && !amdto.getEkf004().equals("")) {
/*  89 */       sql.append(" and b.ekf004= " + amdto.getEkf004() + " ");
/*     */     }
/*     */ 
/*     */     
/*  93 */     HBSession sess = HBUtil.getHBSession();
/*  94 */     Query query = sess.createQuery(sql.toString());
/*  95 */     List<?> queryList = query.list();
/*  96 */     if (queryList.size() == 0) {
/*  97 */       return queryList;
/*     */     }
/*     */     
/* 100 */     AllocateMonthlyDTO aaaa = new AllocateMonthlyDTO();
/* 101 */     CopyIgnoreProperty.copy(queryList.get(0), aaaa);
/* 102 */     return queryList;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public AllocateMonthlyDTO queryItem(AllocateMonthlyDTO amdto) {
/* 110 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(AllocateMonthlyDTO amdto) throws Exception {
/* 118 */     AllocateMonthlyVerifyBS amvbs = new AllocateMonthlyVerifyBS();
/* 119 */     if (amdto.getFlag().equals("1")) {
/* 120 */       StringBuffer sql = new StringBuffer();
/* 121 */       sql.append("from Kf20 a where a.aaz272 = " + amdto.getAaz272());
/* 122 */       HBSession sess = HBUtil.getHBSession();
/* 123 */       Query query = sess.createQuery(sql.toString());
/* 124 */       List<Kf20> queryList = query.list();
/* 125 */       Kf20 kf20 = new Kf20();
/* 126 */       kf20 = queryList.get(0);
/* 127 */       kf20.setEkb011(amdto.getEkb011());
/* 128 */       kf20.setAkc264(new Double(amdto.getAkc264().doubleValue()));
/*     */       
/* 130 */       kf20.setEaz002("1");
/*     */       
/* 132 */       kf20.setEaz003(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 133 */       kf20.setEaz004(HBUtil.getSysdate());
/* 134 */       kf20.setAae015(null);
/* 135 */       kf20.setAae014(null);
/* 136 */       kf20.setAae016("0");
/*     */       
/* 138 */       sess.update(kf20);
/* 139 */       sess.flush();
/*     */     } 
/* 141 */     if (amdto.getFlag().equals("2")) {
/* 142 */       StringBuffer sql = new StringBuffer();
/* 143 */       sql.append("from Kf20Sy a where a.aaz272 = " + amdto.getAaz272());
/* 144 */       HBSession sess = HBUtil.getHBSession();
/* 145 */       Query query = sess.createQuery(sql.toString());
/* 146 */       List<Kf20> queryList = query.list();
/* 147 */       Kf20 kf20 = new Kf20();
/* 148 */       kf20 = queryList.get(0);
/* 149 */       kf20.setEkb011(amdto.getEkb011());
/* 150 */       kf20.setEaz002("2");
/* 151 */       kf20.setEaz003(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 152 */       kf20.setEaz004(HBUtil.getSysdate());
/* 153 */       sess.update(kf20);
/*     */       
/* 155 */       StringBuffer sql3 = new StringBuffer();
/* 156 */       sql3.append(" update kc25 a set ekz025='1',aaz272=null ");
/* 157 */       sql3.append(" where a.eke111 >=" + kf20.getAae030());
/* 158 */       sql3.append(" and a.eke111 <=" + kf20.getAae031());
/* 159 */       sql3.append(" and a.aaz107 =" + kf20.getAaz107());
/* 160 */       sql3.append(" and a.aka030 = '2' and a.ekz025 = '2' and Aaz272 = " + amdto.getAaz272());
/* 161 */       if ("20".equals(kf20.getEke108())) {
/* 162 */         sql3.append(" and a.eae020 in ('20','24','29')");
/*     */       } else {
/* 164 */         sql3.append(" and a.eae020 ='" + kf20.getEke108() + "' ");
/*     */       } 
/* 166 */       HBUtil.executeUpdate(sql3.toString());
/*     */       
/* 168 */       StringBuffer sql4 = new StringBuffer();
/* 169 */       sql4.append(" update kf12 a set aae100='0',aae013='鍒濆鏈€氳繃' ");
/* 170 */       sql4.append(" where a.aaz308 >=" + kf20.getAaz308());
/* 171 */       sql4.append(" and a.aaz272 <=" + kf20.getAaz272());
/* 172 */       sql4.append(" and a.aaz107 =" + kf20.getAaz107());
/* 173 */       HBUtil.executeUpdate(sql4.toString());
/*     */       
/* 175 */       if (kf20.getEke108().equals("20")) {
/* 176 */         StringBuffer sql5 = new StringBuffer();
/* 177 */         sql5.append(" update kf10 a set aka016='0' ");
/* 178 */         sql5.append(" where a.aaz107 =" + kf20.getAaz107());
/* 179 */         sql5.append(" and a.aae002 = " + kf20.getAae002() + " and a.eae020= '20' ");
/* 180 */         sql5.append(" and a.aae100 = '1' and a.aka016 = '1' ");
/* 181 */         HBUtil.executeUpdate(sql5.toString());
/*     */       } 
/*     */     } 
/* 184 */     if (amdto.getFlag().equals("3")) {
/* 185 */       JSONArray jList = JSONArray.fromObject(amdto.getGrid1Data());
/* 186 */       for (int i = 0; i < jList.size(); i++) {
/* 187 */         JSONObject jObj = jList.getJSONObject(i);
/* 188 */         boolean checked = jObj.getBoolean("check");
/* 189 */         String eaz002 = jObj.getString("eaz002");
/* 190 */         if (checked && eaz002.equals("0")) {
/* 191 */           HBSession sess = HBUtil.getHBSession();
/* 192 */           Query query = sess.createQuery(" from Kf20 a where a.aaz272 = " + jObj.getString("aaz272"));
/* 193 */           List<Kf20> queryList = query.list();
/* 194 */           Kf20 kf20 = new Kf20();
/* 195 */           kf20 = queryList.get(0);
/* 196 */           kf20.setEaz002("1");
/* 197 */           kf20.setEaz003(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 198 */           kf20.setEaz004(HBUtil.getSysdate());
/* 199 */           kf20.setAae015(null);
/* 200 */           kf20.setAae014(null);
/* 201 */           kf20.setAae016("0");
/*     */           
/* 203 */           sess.update(kf20);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\maternitymgmt\benefitquerymonthlyverify\BenefitMonthlyVerifyVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
