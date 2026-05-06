/*     */ package WEB.com.insigma.siis.local.business.injury.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FinancePayItemDTO;
/*     */ import com.insigma.siis.local.business.injury.bs.MonthSettlementVerifyDTO;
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
/*     */ public class MonthSettlementVerifyBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<?> query(MonthSettlementVerifyDTO amdto) throws AppException {
/*  34 */     StringBuffer sql = new StringBuffer();
/*  35 */     sql.append("from Kf20 a,Kb01 b where a.aaz107 = b.aaz107 and a.eke108='30' and b.akb022 = '1' ");
/*  36 */     if (amdto.getAae030() != null && !amdto.getAae030().equals("")) {
/*  37 */       sql.append(" and a.aae030 = " + DateUtil.strDateToNum(amdto.getAae030()));
/*     */     }
/*  39 */     if (amdto.getAae031() != null && !amdto.getAae031().equals("")) {
/*  40 */       sql.append(" and a.aae031 = " + DateUtil.strDateToNum(amdto.getAae031()));
/*     */     }
/*  42 */     if (amdto.getAka018() != null && !amdto.getAka018().equals("")) {
/*  43 */       sql.append(" and a.aka018 = " + amdto.getAka018());
/*     */     }
/*  45 */     if (amdto.getAka028() != null && !amdto.getAka028().equals("")) {
/*  46 */       sql.append(" and a.aka028 = " + amdto.getAka028());
/*     */     } else {
/*  48 */       sql.append(" and a.aka028 = '0' ");
/*     */     } 
/*     */     
/*  51 */     if (amdto.getAaz107() != null && !amdto.getAaz107().equals("")) {
/*  52 */       sql.append(" and a.aaz107 = " + amdto.getAaz107());
/*     */     }
/*     */     
/*  55 */     HBSession sess = HBUtil.getHBSession();
/*  56 */     Query query = sess.createQuery(sql.toString());
/*  57 */     List<?> queryList = query.list();
/*  58 */     if (queryList.size() == 0) {
/*  59 */       return queryList;
/*     */     }
/*  61 */     return queryList;
/*     */   }
/*     */   
/*     */   public MonthSettlementVerifyDTO queryItem(MonthSettlementVerifyDTO amdto) {
/*  65 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(MonthSettlementVerifyDTO amdto) throws AppException {
/*  74 */     StringBuffer sql = new StringBuffer();
/*  75 */     sql.append("from Kf20 a where a.eke108='30' and a.aaz272 = " + amdto.getAaz272());
/*  76 */     HBSession sess = HBUtil.getHBSession();
/*  77 */     Query query = sess.createQuery(sql.toString());
/*  78 */     List<Kf20> queryList = query.list();
/*  79 */     Kf20 kf20 = new Kf20();
/*  80 */     kf20 = queryList.get(0);
/*  81 */     kf20.setEkb011(amdto.getEkb011());
/*  82 */     kf20.setAkc264(new Double(amdto.getAkc264()));
/*     */     
/*  84 */     kf20.setEaz002("1");
/*  85 */     kf20.setAka018("1");
/*  86 */     kf20.setAae016("1");
/*  87 */     kf20.setEaz003(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  88 */     kf20.setEaz004(HBUtil.getSysdate());
/*     */ 
/*     */ 
/*     */     
/*  92 */     Long ead001 = null;
/*  93 */     Connection conn = HBUtil.getHBSession().connection();
/*     */ 
/*     */     
/*     */     try {
/*  97 */       CallableStatement proc = conn
/*  98 */         .prepareCall("{ call SIM_MEDICARE.P_MonthVerify(?,?,?,?) }");
/*  99 */       proc.setLong(1, kf20.getAaz272().longValue());
/* 100 */       proc.registerOutParameter(2, 12);
/* 101 */       proc.registerOutParameter(3, 4);
/* 102 */       proc.registerOutParameter(4, 12);
/* 103 */       proc.execute();
/* 104 */       Integer retcode = Integer.valueOf(proc.getInt(3));
/* 105 */       ead001 = Long.valueOf(proc.getLong(2));
/* 106 */       if (retcode.intValue() < 0) {
/* 107 */         throw new AppException(proc.getString(4));
/*     */       }
/* 109 */     } catch (SQLException e) {
/*     */       
/* 111 */       e.printStackTrace();
/*     */     } 
/* 113 */     kf20.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 114 */     kf20.setAae015(HBUtil.getSysdate());
/* 115 */     kf20.setAae016("1");
/* 116 */     kf20.setAka018("2");
/* 117 */     sess.update(kf20);
/* 118 */     Kf30 kf30 = new Kf30();
/* 119 */     CopyIgnoreProperty.copy(kf20, kf30);
/* 120 */     kf30.setEad001(ead001);
/* 121 */     sess.save(kf30);
/* 122 */     StringBuffer sql1 = new StringBuffer();
/* 123 */     sql1.append("from Kf22 a where a.aaz272 = " + kf20.getAaz272());
/* 124 */     HBSession sess1 = HBUtil.getHBSession();
/* 125 */     Query query1 = sess1.createQuery(sql1.toString());
/* 126 */     List<Kf22> queryList1 = query1.list();
/* 127 */     int size1 = queryList1.size();
/* 128 */     for (int i = 0; i < size1; i++) {
/* 129 */       Kf22 kf22 = queryList1.get(i);
/* 130 */       Kf32 kf32 = new Kf32();
/* 131 */       CopyIgnoreProperty.copy(kf22, kf32);
/* 132 */       sess.save(kf32);
/*     */     } 
/* 134 */     StringBuffer sql2 = new StringBuffer();
/* 135 */     sql2.append("from Kf21 a where a.aaz272 = " + kf20.getAaz272());
/* 136 */     HBSession sess2 = HBUtil.getHBSession();
/* 137 */     Query query2 = sess2.createQuery(sql2.toString());
/* 138 */     List<Kf21> queryList2 = query2.list();
/* 139 */     int size2 = queryList2.size();
/* 140 */     for (int j = 0; j < size2; j++) {
/* 141 */       FinancePayItemDTO fpidto = new FinancePayItemDTO();
/* 142 */       Kf21 kf21 = queryList2.get(j);
/* 143 */       fpidto.setAaa157(kf21.getAaa157());
/* 144 */       fpidto.setEad018(kf21.getAae282());
/* 145 */       Kf31 kf31 = new Kf31();
/* 146 */       CopyIgnoreProperty.copy(kf21, kf31);
/* 147 */       sess.save(kf31);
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
/*     */   public void saveNoPass(MonthSettlementVerifyDTO amdto) throws AppException {
/* 161 */     StringBuffer sql = new StringBuffer();
/* 162 */     sql.append("from Kf20 a where a.eke108='30' and a.aaz272 = " + amdto.getAaz272());
/* 163 */     HBSession sess = HBUtil.getHBSession();
/* 164 */     Query query = sess.createQuery(sql.toString());
/* 165 */     List<Kf20> queryList = query.list();
/* 166 */     Kf20 kf20 = new Kf20();
/* 167 */     kf20 = queryList.get(0);
/* 168 */     kf20.setEkb011(amdto.getEkb011());
/* 169 */     kf20.setEaz002("2");
/* 170 */     kf20.setAae016("2");
/* 171 */     kf20.setAka018("3");
/* 172 */     kf20.setEaz003(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 173 */     kf20.setEaz004(HBUtil.getSysdate());
/* 174 */     sess.update(kf20);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\injury\bs\MonthSettlementVerifyBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
