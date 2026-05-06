/*     */ package WEB.com.insigma.siis.local.module.medicalmgmt.allocatemonthlydrgsverify;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.entity.Kf24;
/*     */ import com.insigma.siis.local.module.medicalmgmt.allocatemonthlydrgsverify.AllocateMonthlyDrgsDTO;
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
/*     */ public class AllocateMonthlyDrgsVerifyBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<?> query(AllocateMonthlyDrgsDTO amdto) throws AppException {
/*  32 */     StringBuffer sql = new StringBuffer();
/*  33 */     String akb022 = null;
/*  34 */     if (amdto.getAkb022().equals("1") && amdto.getParam1().equals("20")) {
/*  35 */       akb022 = " in ('1','4') ";
/*     */     } else {
/*  37 */       akb022 = " = '" + amdto.getAkb022() + "' ";
/*     */     } 
/*  39 */     if (amdto.getParam1().equals("441")) {
/*  40 */       sql.append("from Kf24 a,Kb01 b where a.aaz107 = b.aaz107   and a.aka018='2' and a.aae016='0' and a.aka078='1' and b.akb022 " + 
/*  41 */           akb022);
/*  42 */     } else if (amdto.getParam1().equals("44")) {
/*  43 */       sql.append("from Kf24 a,Kb01 b where a.aaz107 = b.aaz107   and a.aka018='2' and a.aae016='0' and nvl(a.aka078,'2')='2' and b.akb022 " + 
/*  44 */           akb022);
/*     */     } else {
/*  46 */       sql.append("from Kf24 a,Kb01 b where a.aaz107 = b.aaz107   and a.aka018='2' and a.aae016='0' and b.akb022 " + 
/*  47 */           akb022);
/*     */     } 
/*     */     
/*  50 */     if (amdto.getEke108().equals("100")) {
/*  51 */       sql.append(" and a.eke108 in ('20','25','27') ");
/*     */     } else {
/*  53 */       sql.append(" and a.eke108='" + amdto.getEke108() + "' ");
/*     */     } 
/*  55 */     if (amdto.getAkb022().equals("1") && amdto.getParam1().equals("20")) {
/*  56 */       sql.append(" and (b.akb022 = '4' and b.aaz107 in (31010020014,31010020007,31010020002) or b.akb022 = '1') ");
/*     */     }
/*  58 */     if (amdto.getAkb022().equals("4") && (amdto.getParam1().equals("44") || amdto.getParam1().equals("441"))) {
/*  59 */       sql.append(" and a.aaz107 not in (31010020014,31010020007,31010020002) ");
/*     */     }
/*  61 */     if (amdto.getAae030() != null && !amdto.getAae030().equals("")) {
/*  62 */       sql.append(" and a.ake056 >= " + DateUtil.strDateToNum(amdto.getAae030()));
/*     */     }
/*  64 */     if (amdto.getAae031() != null && !amdto.getAae031().equals("")) {
/*  65 */       sql.append(" and a.ake056 <= " + DateUtil.strDateToNum(amdto.getAae031()));
/*     */     }
/*  67 */     if ("3".equals(amdto.getAka018())) {
/*  68 */       sql.append(" and a.eaz002 = '0'");
/*     */     }
/*  70 */     if ("4".equals(amdto.getAka018())) {
/*  71 */       sql.append(" and a.eaz002 = '1'");
/*     */     }
/*  73 */     if (amdto.getAka028() != null && !amdto.getAka028().equals("")) {
/*  74 */       sql.append(" and a.aka028 = " + amdto.getAka028());
/*     */     }
/*  76 */     if (amdto.getAaz107() != null && !amdto.getAaz107().equals("")) {
/*  77 */       sql.append(" and a.aaz107 = " + amdto.getAaz107());
/*     */     }
/*  79 */     if (amdto.getEkf004() != null && !amdto.getEkf004().equals("")) {
/*  80 */       sql.append(" and b.ekf004= " + amdto.getEkf004() + " ");
/*     */     }
/*     */     
/*  83 */     System.out.println("sql " + sql);
/*  84 */     HBSession sess = HBUtil.getHBSession();
/*  85 */     Query query = sess.createQuery(sql.toString());
/*  86 */     List<?> queryList = query.list();
/*  87 */     if (queryList.size() == 0) {
/*  88 */       return queryList;
/*     */     }
/*     */     
/*  91 */     AllocateMonthlyDrgsDTO aaaa = new AllocateMonthlyDrgsDTO();
/*  92 */     CopyIgnoreProperty.copy(queryList.get(0), aaaa);
/*  93 */     return queryList;
/*     */   }
/*     */   
/*     */   public AllocateMonthlyDrgsDTO queryItem(AllocateMonthlyDrgsDTO amdto) {
/*  97 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public void saveToAll(AllocateMonthlyDrgsDTO amdto) throws Exception {
/* 102 */     JSONArray jList = JSONArray.fromObject(amdto.getGrid1Data());
/* 103 */     for (int i = 0; i < jList.size(); i++) {
/* 104 */       JSONObject jObj = jList.getJSONObject(i);
/* 105 */       boolean checked = jObj.getBoolean("check");
/* 106 */       String eaz002 = jObj.getString("eaz002");
/* 107 */       if (checked && eaz002.equals("0")) {
/* 108 */         HBSession sess = HBUtil.getHBSession();
/* 109 */         Query query = sess.createQuery(" from Kf24 a where a.aaz272 = " + jObj.getString("aaz272"));
/* 110 */         List<Kf24> queryList = query.list();
/* 111 */         Kf24 kf24 = new Kf24();
/* 112 */         kf24 = queryList.get(0);
/* 113 */         kf24.setEaz002("1");
/* 114 */         kf24.setEaz003(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 115 */         kf24.setEaz004(HBUtil.getSysdate());
/* 116 */         kf24.setAae015(null);
/* 117 */         kf24.setAae014(null);
/* 118 */         kf24.setAae016("0");
/*     */         
/* 120 */         sess.update(kf24);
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
/*     */   public void save(AllocateMonthlyDrgsDTO amdto) throws Exception {
/* 135 */     StringBuffer sql = new StringBuffer();
/* 136 */     sql.append("from Kf24 a where a.aaz272 = " + amdto.getAaz272());
/* 137 */     HBSession sess = HBUtil.getHBSession();
/* 138 */     Query query = sess.createQuery(sql.toString());
/* 139 */     List<Kf24> queryList = query.list();
/* 140 */     Kf24 kf24 = new Kf24();
/* 141 */     kf24 = queryList.get(0);
/* 142 */     kf24.setEkb011(amdto.getEkb011());
/* 143 */     kf24.setAkc264(new Double(amdto.getAkc264().doubleValue()));
/*     */     
/* 145 */     kf24.setEaz002("1");
/*     */     
/* 147 */     kf24.setEaz003(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 148 */     kf24.setEaz004(HBUtil.getSysdate());
/* 149 */     kf24.setAae015(null);
/* 150 */     kf24.setAae014(null);
/* 151 */     kf24.setAae016("0");
/*     */     
/* 153 */     sess.update(kf24);
/* 154 */     sess.flush();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void saveNoPass(AllocateMonthlyDrgsDTO amdto) throws AppException {
/* 165 */     StringBuffer sql = new StringBuffer();
/* 166 */     sql.append("from Kf24 a where a.aaz272 = " + amdto.getAaz272());
/* 167 */     HBSession sess = HBUtil.getHBSession();
/* 168 */     Query query = sess.createQuery(sql.toString());
/* 169 */     List<Kf24> queryList = query.list();
/* 170 */     Kf24 kf24 = new Kf24();
/* 171 */     kf24 = queryList.get(0);
/* 172 */     kf24.setEkb011(amdto.getEkb011());
/* 173 */     kf24.setEaz002("2");
/* 174 */     kf24.setEaz003(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 175 */     kf24.setEaz004(HBUtil.getSysdate());
/* 176 */     sess.update(kf24);
/*     */     
/* 178 */     StringBuffer sql3 = new StringBuffer();
/* 179 */     sql3.append(" update kc25 a set ekz025='1',aaz272=null ");
/* 180 */     sql3.append(" where a.ake010 >=" + kf24.getAae030());
/* 181 */     sql3.append(" and a.ake010 <=" + kf24.getAae031());
/* 182 */     sql3.append(" and a.aaz107 =" + kf24.getAaz107());
/* 183 */     sql3.append(" and a.aka030 = '2' and a.ekz025 = '2' and Aaz272 = " + amdto.getAaz272());
/* 184 */     if ("20".equals(kf24.getEke108())) {
/* 185 */       sql3.append(" and a.eae020 in ('20','24','29')");
/*     */     } else {
/* 187 */       sql3.append(" and a.eae020 ='" + kf24.getEke108() + "' ");
/*     */     } 
/* 189 */     HBUtil.executeUpdate(sql3.toString());
/*     */ 
/*     */     
/* 192 */     if (kf24.getEke108().equals("20")) {
/* 193 */       StringBuffer sql5 = new StringBuffer();
/* 194 */       sql5.append(" update kf10 a set aka016='0' ");
/* 195 */       sql5.append(" where a.aaz107 =" + kf24.getAaz107());
/* 196 */       sql5.append(" and a.aae002 = " + kf24.getAae002() + " and a.eae020= '20' ");
/* 197 */       sql5.append(" and a.aae100 = '1' and a.aka016 = '1' ");
/* 198 */       HBUtil.executeUpdate(sql5.toString());
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\allocatemonthlydrgsverify\AllocateMonthlyDrgsVerifyBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
