/*     */ package WEB.com.insigma.siis.local.module.medicalmgmt.allocatemonthlydrgsreverify;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FinancePayItemDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.entity.Kf21;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.entity.Kf22;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.entity.Kf24;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.entity.Kf30;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.entity.Kf31;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.entity.Kf32;
/*     */ import com.insigma.siis.local.module.medicalmgmt.allocatemonthlydrgsreverify.AllocateMonthlyDrgsDTO;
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
/*     */ public class AllocateMonthlyDrgsReverifyBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<?> query(AllocateMonthlyDrgsDTO amdto) throws AppException {
/*  39 */     StringBuffer sql = new StringBuffer();
/*  40 */     String akb022 = null;
/*  41 */     if (amdto.getAkb022().equals("1") && amdto.getParam1().equals("20")) {
/*  42 */       akb022 = " in ('1','4') ";
/*     */     } else {
/*  44 */       akb022 = " = '" + amdto.getAkb022() + "' ";
/*     */     } 
/*  46 */     if (amdto.getParam1().equals("441")) {
/*  47 */       sql.append("from Kf24 a,Kb01 b where a.aaz107 = b.aaz107  and a.aka018 in('2','3') and a.eaz002 = '1' and a.aka078='1' And a.akc264 <> 0 and b.akb022 " + 
/*  48 */           akb022);
/*  49 */     } else if (amdto.getParam1().equals("44")) {
/*  50 */       sql.append("from Kf24 a,Kb01 b where a.aaz107 = b.aaz107  and a.aka018 in('2','3') and a.eaz002 = '1' and nvl(a.aka078,'2')='2' And a.akc264 <> 0 and b.akb022 " + 
/*  51 */           akb022);
/*     */     } else {
/*  53 */       sql.append("from Kf24 a,Kb01 b where a.aaz107 = b.aaz107  and a.aka018 in('2','3') and a.eaz002 = '1' And a.akc264 <> 0 and b.akb022 " + 
/*  54 */           akb022);
/*     */     } 
/*     */     
/*  57 */     if (amdto.getEke108().equals("100")) {
/*  58 */       sql.append(" and a.eke108 in ('20','25','27') ");
/*     */     } else {
/*  60 */       sql.append(" and a.eke108='" + amdto.getEke108() + "' ");
/*     */     } 
/*  62 */     if (amdto.getAkb022().equals("1") && amdto.getParam1().equals("20")) {
/*  63 */       sql.append(" and (b.akb022 = '4' and b.aaz107 in (31010020014,31010020007,31010020002) or b.akb022 = '1') ");
/*     */     }
/*  65 */     if (amdto.getAkb022().equals("4") && (amdto.getParam1().equals("44") || amdto.getParam1().equals("441"))) {
/*  66 */       sql.append(" and a.aaz107 not in (31010020014,31010020007,31010020002) ");
/*     */     }
/*  68 */     if (amdto.getAae030() != null && !amdto.getAae030().equals("")) {
/*  69 */       sql.append(" and a.ake056 >= " + DateUtil.strDateToNum(amdto.getAae030()));
/*     */     }
/*  71 */     if (amdto.getAae031() != null && !amdto.getAae031().equals("")) {
/*  72 */       sql.append(" and a.ake056 <= " + DateUtil.strDateToNum(amdto.getAae031()));
/*     */     }
/*  74 */     if ("4".equals(amdto.getAka018())) {
/*  75 */       sql.append(" and a.aka018 = '2' and a.aae016='0'");
/*     */     }
/*  77 */     if ("5".equals(amdto.getAka018())) {
/*  78 */       sql.append(" and a.aka018 = '3' and a.aae016='1'");
/*     */     }
/*  80 */     if (amdto.getAka028() != null && !amdto.getAka028().equals("")) {
/*  81 */       sql.append(" and a.aka028 = " + amdto.getAka028());
/*     */     }
/*  83 */     if (amdto.getAaz107() != null && !amdto.getAaz107().equals("")) {
/*  84 */       sql.append(" and a.aaz107 = " + amdto.getAaz107());
/*     */     }
/*  86 */     if (amdto.getEkf004() != null && !amdto.getEkf004().equals("")) {
/*  87 */       sql.append(" and b.ekf004= " + amdto.getEkf004() + " ");
/*     */     }
/*  89 */     HBSession sess = HBUtil.getHBSession();
/*  90 */     Query query = sess.createQuery(sql.toString());
/*  91 */     List<?> queryList = query.list();
/*  92 */     if (queryList.size() == 0) {
/*  93 */       return queryList;
/*     */     }
/*  95 */     return queryList;
/*     */   }
/*     */   
/*     */   public AllocateMonthlyDrgsDTO queryItem(AllocateMonthlyDrgsDTO amdto) {
/*  99 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(AllocateMonthlyDrgsDTO amdto) throws Exception {
/* 109 */     StringBuffer sql = new StringBuffer();
/* 110 */     sql.append("from Kf24 a where a.aaz272 = " + amdto.getAaz272());
/* 111 */     HBSession sess = HBUtil.getHBSession();
/* 112 */     Query query = sess.createQuery(sql.toString());
/* 113 */     List<Kf24> queryList = query.list();
/* 114 */     Kf24 Kf24 = new Kf24();
/* 115 */     Kf24 = queryList.get(0);
/* 116 */     Kf24.setAka018("3");
/* 117 */     Kf24.setAae016("1");
/* 118 */     Kf24.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 119 */     Kf24.setAae015(HBUtil.getSysdate());
/*     */     
/* 121 */     sess.update(Kf24);
/* 122 */     sess.flush();
/*     */     
/* 124 */     Long ead001 = null;
/* 125 */     Connection conn = HBUtil.getHBSession().connection();
/*     */ 
/*     */     
/*     */     try {
/* 129 */       CallableStatement proc = conn
/* 130 */         .prepareCall("{ call Sim_Medbigcare_Drgs.p_Monthverify(?,?,?,?) }");
/* 131 */       proc.setLong(1, Kf24.getAaz272().longValue());
/* 132 */       proc.registerOutParameter(2, 12);
/* 133 */       proc.registerOutParameter(3, 4);
/* 134 */       proc.registerOutParameter(4, 12);
/* 135 */       proc.execute();
/* 136 */       Integer retcode = Integer.valueOf(proc.getInt(3));
/* 137 */       ead001 = Long.valueOf(proc.getLong(2));
/* 138 */       if (retcode.intValue() < 0) {
/* 139 */         throw new AppException(proc.getString(4));
/*     */       }
/* 141 */     } catch (SQLException e) {
/* 142 */       e.printStackTrace();
/*     */     } 
/*     */     
/* 145 */     Kf30 kf30 = new Kf30();
/* 146 */     CopyIgnoreProperty.copy(Kf24, kf30);
/* 147 */     kf30.setEad001(ead001);
/* 148 */     sess.save(kf30);
/* 149 */     StringBuffer sql1 = new StringBuffer();
/* 150 */     sql1.append("from Kf22 a where a.aaz272 = " + Kf24.getAaz272());
/* 151 */     HBSession sess1 = HBUtil.getHBSession();
/* 152 */     Query query1 = sess1.createQuery(sql1.toString());
/* 153 */     List<Kf22> queryList1 = query1.list();
/* 154 */     int size1 = queryList1.size();
/* 155 */     for (int i = 0; i < size1; i++) {
/* 156 */       Kf22 kf22 = queryList1.get(i);
/* 157 */       Kf32 kf32 = new Kf32();
/* 158 */       CopyIgnoreProperty.copy(kf22, kf32);
/* 159 */       sess.save(kf32);
/*     */     } 
/* 161 */     StringBuffer sql2 = new StringBuffer();
/* 162 */     sql2.append("from Kf21 a where a.aaz272 = " + Kf24.getAaz272());
/* 163 */     HBSession sess2 = HBUtil.getHBSession();
/* 164 */     Query query2 = sess2.createQuery(sql2.toString());
/* 165 */     List<Kf21> queryList2 = query2.list();
/* 166 */     int size2 = queryList2.size();
/* 167 */     for (int j = 0; j < size2; j++) {
/* 168 */       FinancePayItemDTO fpidto = new FinancePayItemDTO();
/* 169 */       Kf21 kf21 = queryList2.get(j);
/* 170 */       fpidto.setAaa157(kf21.getAaa157());
/* 171 */       fpidto.setEad018(kf21.getAae282());
/* 172 */       Kf31 kf31 = new Kf31();
/* 173 */       CopyIgnoreProperty.copy(kf21, kf31);
/* 174 */       sess.save(kf31);
/*     */     } 
/* 176 */     sess.flush();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void saveNoPass(AllocateMonthlyDrgsDTO amdto) throws AppException {
/* 186 */     StringBuffer sql = new StringBuffer();
/* 187 */     sql.append("from Kf24 a where a.aaz272 = " + amdto.getAaz272());
/* 188 */     HBSession sess = HBUtil.getHBSession();
/* 189 */     Query query = sess.createQuery(sql.toString());
/* 190 */     List<Kf24> queryList = query.list();
/* 191 */     Kf24 Kf24 = new Kf24();
/* 192 */     Kf24 = queryList.get(0);
/* 193 */     Kf24.setEkb011(amdto.getEkb011());
/* 194 */     Kf24.setAae016("2");
/* 195 */     Kf24.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 196 */     Kf24.setAae015(HBUtil.getSysdate());
/* 197 */     sess.update(Kf24);
/*     */     
/* 199 */     StringBuffer sql3 = new StringBuffer();
/* 200 */     sql3.append(" update kc25 a set ekz025='1',aaz272=null ");
/* 201 */     sql3.append(" where a.ake010 >=" + Kf24.getAae030());
/* 202 */     sql3.append(" and a.ake010 <=" + Kf24.getAae031());
/* 203 */     sql3.append(" and a.aaz107 =" + Kf24.getAaz107());
/* 204 */     sql3.append(" and a.aka030 = 2 and a.ekz025 = '2' and Aaz272= " + amdto.getAaz272());
/* 205 */     if ("20".equals(Kf24.getEke108())) {
/* 206 */       sql3.append(" and a.eae020 in ('20','24','29')");
/*     */     } else {
/* 208 */       sql3.append(" and a.eae020 ='" + Kf24.getEke108() + "' ");
/*     */     } 
/* 210 */     HBUtil.executeUpdate(sql3.toString());
/*     */ 
/*     */     
/* 213 */     if (Kf24.getEke108().equals("20")) {
/* 214 */       StringBuffer sql5 = new StringBuffer();
/* 215 */       sql5.append(" update kf10 a set aka016='0' ");
/* 216 */       sql5.append(" where a.aaz107 =" + Kf24.getAaz107());
/* 217 */       sql5.append(" and a.aae002 = " + Kf24.getAae002() + " and a.eae020= '20' ");
/* 218 */       sql5.append(" and a.aae100 = '1' and a.aka016 = '1' ");
/* 219 */       HBUtil.executeUpdate(sql5.toString());
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\allocatemonthlydrgsreverify\AllocateMonthlyDrgsReverifyBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
