/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.bs.AllocateMonthlyDTO;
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
/*     */ 
/*     */ public class AllocateMonthlyVerifyBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<?> query(AllocateMonthlyDTO amdto) throws AppException {
/*  33 */     StringBuffer sql = new StringBuffer();
/*     */ 
/*     */ 
/*     */     
/*  37 */     String akb022 = null;
/*  38 */     if (amdto.getAkb022().equals("1") && amdto.getParam1().equals("20")) {
/*  39 */       akb022 = " in ('1','4') ";
/*     */     } else {
/*  41 */       akb022 = " = '" + amdto.getAkb022() + "' ";
/*     */     } 
/*  43 */     if (amdto.getParam1().equals("441")) {
/*  44 */       sql.append("from Kf20 a,Kb01 b where a.aaz107 = b.aaz107   and a.aka018='2' and a.aae016='0' and a.aka078='1' and b.akb022 " + 
/*  45 */           akb022);
/*  46 */     } else if (amdto.getParam1().equals("44")) {
/*  47 */       sql.append("from Kf20 a,Kb01 b where a.aaz107 = b.aaz107   and a.aka018='2' and a.aae016='0' and b.akb022 " + 
/*  48 */           akb022);
/*     */     } else {
/*  50 */       sql.append("from Kf20 a,Kb01 b where a.aaz107 = b.aaz107   and a.aka018='2' and a.aae016='0' and b.akb022 " + 
/*  51 */           akb022);
/*     */     } 
/*     */     
/*  54 */     if (amdto.getEke108().equals("100")) {
/*  55 */       sql.append(" and a.eke108 in ('20','25','27') ");
/*     */     } else {
/*  57 */       sql.append(" and a.eke108='" + amdto.getEke108() + "' ");
/*     */     } 
/*  59 */     if (amdto.getAkb022().equals("1") && amdto.getParam1().equals("20")) {
/*  60 */       sql.append(" and (b.akb022 = '4' and b.aaz107 in (31010020014,31010020007,31010020002) or b.akb022 = '1') ");
/*     */     }
/*  62 */     if (amdto.getAkb022().equals("4") && (amdto.getParam1().equals("44") || amdto.getParam1().equals("441"))) {
/*  63 */       sql.append(" and a.aaz107 not in (31010020014,31010020007,31010020002) ");
/*     */     }
/*  65 */     if (amdto.getAae030() != null && !amdto.getAae030().equals("")) {
/*  66 */       sql.append(" and a.ake056 >= " + DateUtil.strDateToNum(amdto.getAae030()));
/*     */     }
/*  68 */     if (amdto.getAae031() != null && !amdto.getAae031().equals("")) {
/*  69 */       sql.append(" and a.ake056 <= " + DateUtil.strDateToNum(amdto.getAae031()));
/*     */     }
/*     */ 
/*     */     
/*  73 */     if (amdto.getDrgs() != null && !amdto.getDrgs().equals("")) {
/*  74 */       if ("1".equals(amdto.getDrgs())) {
/*  75 */         sql.append(" and (a.aaz107 In (Select t.aaz107 From Kb01_drgs t Where t.aae100='1') Or a.aaz107 = 33040020002)");
/*     */       } else {
/*  77 */         sql.append(" and (a.aaz107 Not In (Select t.aaz107 From Kb01_drgs t Where t.aae100='1') And a.aaz107 <> 33040020002)");
/*     */       } 
/*     */     }
/*     */     
/*  81 */     if ("3".equals(amdto.getAka018())) {
/*  82 */       sql.append(" and a.eaz002 = '0'");
/*     */     }
/*  84 */     if ("4".equals(amdto.getAka018())) {
/*  85 */       sql.append(" and a.eaz002 = '1'");
/*     */     }
/*  87 */     if (amdto.getAka028() != null && !amdto.getAka028().equals("")) {
/*  88 */       sql.append(" and a.aka028 = " + amdto.getAka028());
/*     */     }
/*  90 */     if (amdto.getAaz107() != null && !amdto.getAaz107().equals("")) {
/*  91 */       sql.append(" and a.aaz107 = " + amdto.getAaz107());
/*     */     }
/*  93 */     if (amdto.getEkf004() != null && !amdto.getEkf004().equals("")) {
/*  94 */       sql.append(" and b.ekf004= " + amdto.getEkf004() + " ");
/*     */     }
/*     */ 
/*     */     
/*  98 */     HBSession sess = HBUtil.getHBSession();
/*  99 */     Query query = sess.createQuery(sql.toString());
/* 100 */     List<?> queryList = query.list();
/* 101 */     if (queryList.size() == 0) {
/* 102 */       return queryList;
/*     */     }
/*     */     
/* 105 */     AllocateMonthlyDTO aaaa = new AllocateMonthlyDTO();
/* 106 */     CopyIgnoreProperty.copy(queryList.get(0), aaaa);
/*     */     
/* 108 */     return queryList;
/*     */   }
/*     */   
/*     */   public AllocateMonthlyDTO queryItem(AllocateMonthlyDTO amdto) {
/* 112 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public void saveToAll(AllocateMonthlyDTO amdto) throws Exception {
/* 117 */     JSONArray jList = JSONArray.fromObject(amdto.getGrid1Data());
/* 118 */     for (int i = 0; i < jList.size(); i++) {
/* 119 */       JSONObject jObj = jList.getJSONObject(i);
/* 120 */       boolean checked = jObj.getBoolean("check");
/* 121 */       String eaz002 = jObj.getString("eaz002");
/* 122 */       if (checked && eaz002.equals("0")) {
/* 123 */         HBSession sess = HBUtil.getHBSession();
/* 124 */         Query query = sess.createQuery(" from Kf20 a where a.aaz272 = " + jObj.getString("aaz272"));
/* 125 */         List<Kf20> queryList = query.list();
/* 126 */         Kf20 kf20 = new Kf20();
/* 127 */         kf20 = queryList.get(0);
/* 128 */         kf20.setEaz002("1");
/* 129 */         kf20.setEaz003(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 130 */         kf20.setEaz004(HBUtil.getSysdate());
/* 131 */         kf20.setAae015(null);
/* 132 */         kf20.setAae014(null);
/* 133 */         kf20.setAae016("0");
/*     */         
/* 135 */         sess.update(kf20);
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(AllocateMonthlyDTO amdto) throws Exception {
/* 203 */     StringBuffer sql = new StringBuffer();
/* 204 */     sql.append("from Kf20 a where a.aaz272 = " + amdto.getAaz272());
/* 205 */     HBSession sess = HBUtil.getHBSession();
/* 206 */     Query query = sess.createQuery(sql.toString());
/* 207 */     List<Kf20> queryList = query.list();
/* 208 */     Kf20 kf20 = new Kf20();
/* 209 */     kf20 = queryList.get(0);
/* 210 */     kf20.setEkb011(amdto.getEkb011());
/* 211 */     kf20.setAkc264(new Double(amdto.getAkc264().doubleValue()));
/*     */     
/* 213 */     kf20.setEaz002("1");
/*     */     
/* 215 */     kf20.setEaz003(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 216 */     kf20.setEaz004(HBUtil.getSysdate());
/* 217 */     kf20.setAae015(null);
/* 218 */     kf20.setAae014(null);
/* 219 */     kf20.setAae016("0");
/*     */     
/* 221 */     sess.update(kf20);
/* 222 */     sess.flush();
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void saveNoPass(AllocateMonthlyDTO amdto) throws AppException {
/* 287 */     StringBuffer sql = new StringBuffer();
/* 288 */     sql.append("from Kf20 a where a.aaz272 = " + amdto.getAaz272());
/* 289 */     HBSession sess = HBUtil.getHBSession();
/* 290 */     Query query = sess.createQuery(sql.toString());
/* 291 */     List<Kf20> queryList = query.list();
/* 292 */     Kf20 kf20 = new Kf20();
/* 293 */     kf20 = queryList.get(0);
/* 294 */     kf20.setEkb011(amdto.getEkb011());
/* 295 */     kf20.setEaz002("2");
/* 296 */     kf20.setEaz003(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 297 */     kf20.setEaz004(HBUtil.getSysdate());
/* 298 */     sess.update(kf20);
/*     */     
/* 300 */     StringBuffer sql3 = new StringBuffer();
/* 301 */     sql3.append(" update kc25 a set ekz025='1',aaz272=null ");
/* 302 */     sql3.append(" where a.eke111 >=" + kf20.getAae030());
/* 303 */     sql3.append(" and a.eke111 <=" + kf20.getAae031());
/* 304 */     sql3.append(" and a.aaz107 =" + kf20.getAaz107());
/* 305 */     sql3.append(" and a.aka030 = '2' and a.ekz025 = '2' and Aaz272 = " + amdto.getAaz272());
/* 306 */     if ("20".equals(kf20.getEke108())) {
/* 307 */       sql3.append(" and a.eae020 in ('20','24','29')");
/*     */     } else {
/* 309 */       sql3.append(" and a.eae020 ='" + kf20.getEke108() + "' ");
/*     */     } 
/* 311 */     HBUtil.executeUpdate(sql3.toString());
/*     */     
/* 313 */     StringBuffer sql4 = new StringBuffer();
/* 314 */     sql4.append(" update kf12 a set aae100='0',aae013='鍒濆鏈€氳繃' ");
/* 315 */     sql4.append(" where a.aaz308 >=" + kf20.getAaz308());
/* 316 */     sql4.append(" and a.aaz272 <=" + kf20.getAaz272());
/* 317 */     sql4.append(" and a.aaz107 =" + kf20.getAaz107());
/* 318 */     HBUtil.executeUpdate(sql4.toString());
/*     */     
/* 320 */     if (kf20.getEke108().equals("20")) {
/* 321 */       StringBuffer sql5 = new StringBuffer();
/* 322 */       sql5.append(" update kf10 a set aka016='0' ");
/* 323 */       sql5.append(" where a.aaz107 =" + kf20.getAaz107());
/* 324 */       sql5.append(" and a.aae002 = " + kf20.getAae002() + " and a.eae020= '20' ");
/* 325 */       sql5.append(" and a.aae100 = '1' and a.aka016 = '1' ");
/* 326 */       HBUtil.executeUpdate(sql5.toString());
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\medicalexpensesallocatemgmt\bs\AllocateMonthlyVerifyBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
