/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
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
/*     */ 
/*     */ 
/*     */ public class AllocateMonthlyReverifyBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<?> query(AllocateMonthlyDTO amdto) throws AppException {
/*  42 */     StringBuffer sql = new StringBuffer();
/*  43 */     String akb022 = null;
/*  44 */     if (amdto.getAkb022().equals("1") && amdto.getParam1().equals("20")) {
/*  45 */       akb022 = " in ('1','4') ";
/*     */     } else {
/*  47 */       akb022 = " = '" + amdto.getAkb022() + "' ";
/*     */     } 
/*     */ 
/*     */     
/*  51 */     if (amdto.getParam1().equals("441")) {
/*  52 */       sql.append("from Kf20 a,Kb01 b where a.aaz107 = b.aaz107  and a.aka018 in('2','3') and a.eaz002 = '1' and a.aka078='1' And a.akc264 <> 0 and b.akb022 " + 
/*  53 */           akb022);
/*  54 */     } else if (amdto.getParam1().equals("44")) {
/*  55 */       sql.append("from Kf20 a,Kb01 b where a.aaz107 = b.aaz107  and a.aka018 in('2','3') and a.eaz002 = '1' and b.akb022 " + 
/*  56 */           akb022);
/*     */     } else {
/*  58 */       sql.append("from Kf20 a,Kb01 b where a.aaz107 = b.aaz107  and a.aka018 in('2','3') and a.eaz002 = '1' and b.akb022 " + 
/*  59 */           akb022);
/*     */     } 
/*     */     
/*  62 */     if (amdto.getEke108().equals("100")) {
/*  63 */       sql.append(" and a.eke108 in ('20','25','27') ");
/*     */     } else {
/*  65 */       sql.append(" and a.eke108='" + amdto.getEke108() + "' ");
/*     */     } 
/*  67 */     if (amdto.getAkb022().equals("1") && amdto.getParam1().equals("20")) {
/*  68 */       sql.append(" and (b.akb022 = '4' and b.aaz107 in (31010020014,31010020007,31010020002) or b.akb022 = '1') ");
/*     */     }
/*  70 */     if (amdto.getAkb022().equals("4") && (amdto.getParam1().equals("44") || amdto.getParam1().equals("441"))) {
/*  71 */       sql.append(" and a.aaz107 not in (31010020014,31010020007,31010020002) ");
/*     */     }
/*  73 */     if (amdto.getAae030() != null && !amdto.getAae030().equals("")) {
/*  74 */       sql.append(" and a.ake056 >= " + DateUtil.strDateToNum(amdto.getAae030()));
/*     */     }
/*  76 */     if (amdto.getAae031() != null && !amdto.getAae031().equals("")) {
/*  77 */       sql.append(" and a.ake056 <= " + DateUtil.strDateToNum(amdto.getAae031()));
/*     */     }
/*     */ 
/*     */     
/*  81 */     if (amdto.getDrgs() != null && !amdto.getDrgs().equals("")) {
/*  82 */       if ("1".equals(amdto.getDrgs())) {
/*  83 */         sql.append(" and (a.aaz107 In (Select t.aaz107 From Kb01_drgs t Where t.aae100='1') Or a.aaz107 = 33040020002)");
/*     */       } else {
/*  85 */         sql.append(" and (a.aaz107 Not In (Select t.aaz107 From Kb01_drgs t Where t.aae100='1') And a.aaz107 <> 33040020002)");
/*     */       } 
/*     */     }
/*     */     
/*  89 */     if ("4".equals(amdto.getAka018())) {
/*  90 */       sql.append(" and a.aka018 = '2' and a.aae016='0'");
/*     */     }
/*  92 */     if ("5".equals(amdto.getAka018())) {
/*  93 */       sql.append(" and a.aka018 = '3' and a.aae016='1'");
/*     */     }
/*  95 */     if (amdto.getAka028() != null && !amdto.getAka028().equals("")) {
/*  96 */       sql.append(" and a.aka028 = " + amdto.getAka028());
/*     */     }
/*  98 */     if (amdto.getAaz107() != null && !amdto.getAaz107().equals("")) {
/*  99 */       sql.append(" and a.aaz107 = " + amdto.getAaz107());
/*     */     }
/* 101 */     if (amdto.getEkf004() != null && !amdto.getEkf004().equals("")) {
/* 102 */       sql.append(" and b.ekf004= " + amdto.getEkf004() + " ");
/*     */     }
/* 104 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 106 */     Query query = sess.createQuery(sql.toString());
/* 107 */     List<?> queryList = query.list();
/* 108 */     if (queryList.size() == 0) {
/* 109 */       return queryList;
/*     */     }
/* 111 */     return queryList;
/*     */   }
/*     */   
/*     */   public AllocateMonthlyDTO queryItem(AllocateMonthlyDTO amdto) {
/* 115 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(AllocateMonthlyDTO amdto) throws Exception {
/* 125 */     StringBuffer sql = new StringBuffer();
/* 126 */     sql.append("from Kf20 a where a.aaz272 = " + amdto.getAaz272());
/* 127 */     HBSession sess = HBUtil.getHBSession();
/* 128 */     Query query = sess.createQuery(sql.toString());
/* 129 */     List<Kf20> queryList = query.list();
/* 130 */     Kf20 kf20 = new Kf20();
/* 131 */     kf20 = queryList.get(0);
/* 132 */     kf20.setAka018("3");
/* 133 */     kf20.setAae016("1");
/* 134 */     kf20.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 135 */     kf20.setAae015(HBUtil.getSysdate());
/*     */     
/* 137 */     sess.update(kf20);
/* 138 */     sess.flush();
/*     */     
/* 140 */     Long ead001 = null;
/* 141 */     Connection conn = HBUtil.getHBSession().connection();
/*     */     
/* 143 */     if (kf20.getAkc264().doubleValue() != 0.0D) {
/*     */       
/*     */       try {
/* 146 */         CallableStatement proc = conn
/* 147 */           .prepareCall("{ call SIM_MEDICARE.P_MonthVerify(?,?,?,?) }");
/* 148 */         proc.setLong(1, kf20.getAaz272().longValue());
/* 149 */         proc.registerOutParameter(2, 12);
/* 150 */         proc.registerOutParameter(3, 4);
/* 151 */         proc.registerOutParameter(4, 12);
/* 152 */         proc.execute();
/* 153 */         Integer retcode = Integer.valueOf(proc.getInt(3));
/* 154 */         ead001 = Long.valueOf(proc.getLong(2));
/* 155 */         if (retcode.intValue() < 0) {
/* 156 */           throw new AppException(proc.getString(4));
/*     */         }
/* 158 */       } catch (SQLException e) {
/*     */         
/* 160 */         e.printStackTrace();
/*     */       } 
/*     */     }
/*     */     
/* 164 */     Kf30 kf30 = new Kf30();
/* 165 */     CopyIgnoreProperty.copy(kf20, kf30);
/* 166 */     kf30.setEad001(ead001);
/* 167 */     sess.save(kf30);
/* 168 */     StringBuffer sql1 = new StringBuffer();
/* 169 */     sql1.append("from Kf22 a where a.aaz272 = " + kf20.getAaz272());
/* 170 */     HBSession sess1 = HBUtil.getHBSession();
/* 171 */     Query query1 = sess1.createQuery(sql1.toString());
/* 172 */     List<Kf22> queryList1 = query1.list();
/* 173 */     int size1 = queryList1.size();
/* 174 */     for (int i = 0; i < size1; i++) {
/* 175 */       Kf22 kf22 = queryList1.get(i);
/* 176 */       Kf32 kf32 = new Kf32();
/* 177 */       CopyIgnoreProperty.copy(kf22, kf32);
/* 178 */       sess.save(kf32);
/*     */     } 
/* 180 */     StringBuffer sql2 = new StringBuffer();
/* 181 */     sql2.append("from Kf21 a where a.aaz272 = " + kf20.getAaz272());
/* 182 */     HBSession sess2 = HBUtil.getHBSession();
/* 183 */     Query query2 = sess2.createQuery(sql2.toString());
/* 184 */     List<Kf21> queryList2 = query2.list();
/* 185 */     int size2 = queryList2.size();
/* 186 */     for (int j = 0; j < size2; j++) {
/* 187 */       FinancePayItemDTO fpidto = new FinancePayItemDTO();
/* 188 */       Kf21 kf21 = queryList2.get(j);
/* 189 */       fpidto.setAaa157(kf21.getAaa157());
/* 190 */       fpidto.setEad018(kf21.getAae282());
/* 191 */       Kf31 kf31 = new Kf31();
/* 192 */       CopyIgnoreProperty.copy(kf21, kf31);
/* 193 */       sess.save(kf31);
/*     */     } 
/* 195 */     sess.flush();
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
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
/* 308 */     StringBuffer sql = new StringBuffer();
/* 309 */     sql.append("from Kf20 a where a.aaz272 = " + amdto.getAaz272());
/* 310 */     HBSession sess = HBUtil.getHBSession();
/* 311 */     Query query = sess.createQuery(sql.toString());
/* 312 */     List<Kf20> queryList = query.list();
/* 313 */     Kf20 kf20 = new Kf20();
/* 314 */     kf20 = queryList.get(0);
/* 315 */     kf20.setEkb011(amdto.getEkb011());
/* 316 */     kf20.setAae016("2");
/* 317 */     kf20.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 318 */     kf20.setAae015(HBUtil.getSysdate());
/* 319 */     sess.update(kf20);
/*     */     
/* 321 */     StringBuffer sql3 = new StringBuffer();
/* 322 */     sql3.append(" update kc25 a set ekz025='1',aaz272=null ");
/* 323 */     sql3.append(" where a.eke111 >=" + kf20.getAae030());
/* 324 */     sql3.append(" and a.eke111 <=" + kf20.getAae031());
/* 325 */     sql3.append(" and a.aaz107 =" + kf20.getAaz107());
/* 326 */     sql3.append(" and a.aka030 = 2 and a.ekz025 = '2' and Aaz272= " + amdto.getAaz272());
/* 327 */     if ("20".equals(kf20.getEke108())) {
/* 328 */       sql3.append(" and a.eae020 in ('20','24','29')");
/*     */     } else {
/* 330 */       sql3.append(" and a.eae020 ='" + kf20.getEke108() + "' ");
/*     */     } 
/* 332 */     HBUtil.executeUpdate(sql3.toString());
/*     */     
/* 334 */     StringBuffer sql4 = new StringBuffer();
/* 335 */     sql4.append(" update kf12 a set aae100='0',aae013='澶嶅鏈€氳繃' ");
/* 336 */     sql4.append(" where a.aaz308 >=" + kf20.getAaz308());
/* 337 */     sql4.append(" and a.aaz272 <=" + kf20.getAaz272());
/* 338 */     sql4.append(" and a.aaz107 =" + kf20.getAaz107());
/* 339 */     HBUtil.executeUpdate(sql4.toString());
/*     */     
/* 341 */     if (kf20.getEke108().equals("20")) {
/* 342 */       StringBuffer sql5 = new StringBuffer();
/* 343 */       sql5.append(" update kf10 a set aka016='0' ");
/* 344 */       sql5.append(" where a.aaz107 =" + kf20.getAaz107());
/* 345 */       sql5.append(" and a.aae002 = " + kf20.getAae002() + " and a.eae020= '20' ");
/* 346 */       sql5.append(" and a.aae100 = '1' and a.aka016 = '1' ");
/* 347 */       HBUtil.executeUpdate(sql5.toString());
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\medicalexpensesallocatemgmt\bs\AllocateMonthlyReverifyBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
