/*     */ package WEB.com.insigma.siis.local.business.maternity.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FinancePayItemDTO;
/*     */ import com.insigma.siis.local.business.maternity.bs.MaterMonthSettlementVerifyDTO;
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
/*     */ public class MaterMonthSettlementVerifyBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<?> query(MaterMonthSettlementVerifyDTO amdto) throws AppException {
/*  34 */     StringBuffer sql = new StringBuffer();
/*  35 */     sql.append("from Kf20 a,Kb01 b where a.eke108='40' and a.aaz107 = b.aaz107  and b.akb022 = '1' ");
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
/*  50 */     if (amdto.getAaz107() != null && !amdto.getAaz107().equals("")) {
/*  51 */       sql.append(" and a.aaz107 = " + amdto.getAaz107());
/*     */     }
/*  53 */     HBSession sess = HBUtil.getHBSession();
/*  54 */     Query query = sess.createQuery(sql.toString());
/*  55 */     List<?> queryList = query.list();
/*  56 */     if (queryList.size() == 0) {
/*  57 */       return queryList;
/*     */     }
/*  59 */     return queryList;
/*     */   }
/*     */   public MaterMonthSettlementVerifyDTO queryItem(MaterMonthSettlementVerifyDTO amdto) {
/*  62 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(MaterMonthSettlementVerifyDTO amdto) throws AppException {
/*  71 */     StringBuffer sql = new StringBuffer();
/*  72 */     sql.append("from Kf20 a where a.eke108='40' and a.aaz272 = " + amdto.getAaz272());
/*  73 */     HBSession sess = HBUtil.getHBSession();
/*  74 */     Query query = sess.createQuery(sql.toString());
/*  75 */     List<Kf20> queryList = query.list();
/*  76 */     Kf20 kf20 = new Kf20();
/*  77 */     kf20 = queryList.get(0);
/*  78 */     kf20.setEkb011(amdto.getEkb011());
/*  79 */     kf20.setAkc264(new Double(amdto.getAkc264()));
/*  80 */     kf20.setEaz002("1");
/*  81 */     kf20.setAka018("1");
/*  82 */     kf20.setAae016("1");
/*  83 */     kf20.setEaz003(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  84 */     kf20.setEaz004(HBUtil.getSysdate());
/*     */     
/*  86 */     Long ead001 = null;
/*  87 */     Connection conn = HBUtil.getHBSession().connection();
/*     */     
/*     */     try {
/*  90 */       CallableStatement proc = conn
/*  91 */         .prepareCall("{ call SIM_MEDICARE.P_MonthVerify(?,?,?,?) }");
/*  92 */       proc.setLong(1, kf20.getAaz272().longValue());
/*  93 */       proc.registerOutParameter(2, 12);
/*  94 */       proc.registerOutParameter(3, 4);
/*  95 */       proc.registerOutParameter(4, 12);
/*  96 */       proc.execute();
/*  97 */       Integer retcode = Integer.valueOf(proc.getInt(3));
/*  98 */       ead001 = Long.valueOf(proc.getLong(2));
/*  99 */       if (retcode.intValue() < 0) {
/* 100 */         throw new AppException(proc.getString(4));
/*     */       }
/* 102 */     } catch (SQLException e) {
/*     */       
/* 104 */       e.printStackTrace();
/*     */     } 
/* 106 */     kf20.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 107 */     kf20.setAae015(HBUtil.getSysdate());
/* 108 */     kf20.setAae016("1");
/* 109 */     kf20.setAka018("2");
/* 110 */     sess.update(kf20);
/* 111 */     Kf30 kf30 = new Kf30();
/* 112 */     CopyIgnoreProperty.copy(kf20, kf30);
/* 113 */     kf30.setEad001(ead001);
/* 114 */     sess.save(kf30);
/* 115 */     StringBuffer sql1 = new StringBuffer();
/* 116 */     sql1.append("from Kf22 a where a.aaz272 = " + kf20.getAaz272());
/* 117 */     HBSession sess1 = HBUtil.getHBSession();
/* 118 */     Query query1 = sess1.createQuery(sql1.toString());
/* 119 */     List<Kf22> queryList1 = query1.list();
/* 120 */     int size1 = queryList1.size();
/* 121 */     for (int i = 0; i < size1; i++) {
/* 122 */       Kf22 kf22 = queryList1.get(i);
/* 123 */       Kf32 kf32 = new Kf32();
/* 124 */       CopyIgnoreProperty.copy(kf22, kf32);
/* 125 */       sess.save(kf32);
/*     */     } 
/* 127 */     StringBuffer sql2 = new StringBuffer();
/* 128 */     sql2.append("from Kf21 a where a.aaz272 = " + kf20.getAaz272());
/* 129 */     HBSession sess2 = HBUtil.getHBSession();
/* 130 */     Query query2 = sess2.createQuery(sql2.toString());
/* 131 */     List<Kf21> queryList2 = query2.list();
/* 132 */     int size2 = queryList2.size();
/* 133 */     for (int j = 0; j < size2; j++) {
/* 134 */       FinancePayItemDTO fpidto = new FinancePayItemDTO();
/* 135 */       Kf21 kf21 = queryList2.get(j);
/* 136 */       fpidto.setAaa157(kf21.getAaa157());
/* 137 */       fpidto.setEad018(kf21.getAae282());
/* 138 */       Kf31 kf31 = new Kf31();
/* 139 */       CopyIgnoreProperty.copy(kf21, kf31);
/* 140 */       sess.save(kf31);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void saveNoPass(MaterMonthSettlementVerifyDTO amdto) throws AppException {
/* 150 */     StringBuffer sql = new StringBuffer();
/* 151 */     sql.append("from Kf20 a where a.eke108='40' and a.aaz272 = " + amdto.getAaz272());
/* 152 */     HBSession sess = HBUtil.getHBSession();
/* 153 */     Query query = sess.createQuery(sql.toString());
/* 154 */     List<Kf20> queryList = query.list();
/* 155 */     Kf20 kf20 = new Kf20();
/* 156 */     kf20 = queryList.get(0);
/* 157 */     kf20.setEkb011(amdto.getEkb011());
/* 158 */     kf20.setEaz002("2");
/* 159 */     kf20.setAae016("2");
/* 160 */     kf20.setAka018("3");
/* 161 */     kf20.setEaz003(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 162 */     kf20.setEaz004(HBUtil.getSysdate());
/* 163 */     sess.update(kf20);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\maternity\bs\MaterMonthSettlementVerifyBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
