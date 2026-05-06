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
/*     */ public class AllocateMonthlyReexamineBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<?> query(AllocateMonthlyDTO amdto) throws AppException {
/*  37 */     StringBuffer sql = new StringBuffer();
/*  38 */     sql.append("from Kf20 a,Kb01 b where 1=1 and a.aaz107 = b.aaz107 and a.eaz002 = '1'and a.aae016 in ('0','2') ");
/*  39 */     if (amdto.getAae030() != null && !amdto.getAae030().equals("")) {
/*  40 */       sql.append(" and a.aae030 = " + DateUtil.strDateToNum(amdto.getAae030()));
/*     */     }
/*  42 */     if (amdto.getAae031() != null && !amdto.getAae031().equals("")) {
/*  43 */       sql.append(" and a.aae031 = " + DateUtil.strDateToNum(amdto.getAae031()));
/*     */     }
/*  45 */     if (amdto.getAaz107() != null && !amdto.getAaz107().equals("")) {
/*  46 */       sql.append(" and a.aaz107 = " + amdto.getAaz107());
/*     */     }
/*  48 */     if (amdto.getEka024() != null && !amdto.getEka024().equals("")) {
/*  49 */       sql.append(" and a.eka024 = " + amdto.getEka024());
/*     */     }
/*  51 */     HBSession sess = HBUtil.getHBSession();
/*  52 */     Query query = sess.createQuery(sql.toString());
/*  53 */     List<?> queryList = query.list();
/*  54 */     if (queryList.size() == 0) {
/*  55 */       throw new AppException("鏃犳煡璇㈡暟鎹?);
/*     */     }
/*  57 */     return queryList;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(AllocateMonthlyDTO amdto) throws AppException, SQLException {
/*  67 */     StringBuffer sql = new StringBuffer();
/*  68 */     sql.append("from Kf20 a where a.aaz272 = " + amdto.getAaz272());
/*  69 */     HBSession sess = HBUtil.getHBSession();
/*  70 */     Query query = sess.createQuery(sql.toString());
/*  71 */     List<Kf20> queryList = query.list();
/*  72 */     Kf20 kf20 = new Kf20();
/*  73 */     kf20 = queryList.get(0);
/*  74 */     if (amdto.getFlag().equals("1")) {
/*  75 */       Connection conn = HBUtil.getHBSession().connection();
/*  76 */       CallableStatement proc = conn.prepareCall("{ call Sim_Medicare.p_MonthVerify(?,?,?,?)}");
/*  77 */       proc.setLong(1, amdto.getAaz272().longValue());
/*  78 */       proc.registerOutParameter(2, 4);
/*  79 */       proc.registerOutParameter(3, 4);
/*  80 */       proc.registerOutParameter(4, 12);
/*  81 */       proc.execute();
/*  82 */       if (proc.getInt(3) == -1) {
/*  83 */         throw new AppException(proc.getString(4));
/*     */       }
/*  85 */       Long ead001 = Long.valueOf(proc.getLong(2));
/*  86 */       kf20.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  87 */       kf20.setAae015(HBUtil.getSysdate());
/*  88 */       kf20.setAae016("1");
/*  89 */       kf20.setAka018("2");
/*  90 */       sess.update(kf20);
/*  91 */       Kf30 kf30 = new Kf30();
/*  92 */       CopyIgnoreProperty.copy(kf20, kf30);
/*  93 */       kf30.setEad001(ead001);
/*  94 */       sess.save(kf30);
/*  95 */       StringBuffer sql1 = new StringBuffer();
/*  96 */       sql1.append("from Kf22 a where a.aaz272 = " + kf20.getAaz272());
/*  97 */       HBSession sess1 = HBUtil.getHBSession();
/*  98 */       Query query1 = sess1.createQuery(sql1.toString());
/*  99 */       List<Kf22> queryList1 = query1.list();
/* 100 */       int size1 = queryList1.size();
/* 101 */       for (int i = 0; i < size1; i++) {
/* 102 */         Kf22 kf22 = queryList1.get(i);
/* 103 */         Kf32 kf32 = new Kf32();
/* 104 */         CopyIgnoreProperty.copy(kf22, kf32);
/* 105 */         sess.save(kf32);
/*     */       } 
/* 107 */       StringBuffer sql2 = new StringBuffer();
/* 108 */       sql2.append("from Kf21 a where a.aaz272 = " + kf20.getAaz272());
/* 109 */       HBSession sess2 = HBUtil.getHBSession();
/* 110 */       Query query2 = sess2.createQuery(sql2.toString());
/* 111 */       List<Kf21> queryList2 = query2.list();
/* 112 */       int size2 = queryList2.size();
/* 113 */       for (int j = 0; j < size2; j++) {
/* 114 */         FinancePayItemDTO fpidto = new FinancePayItemDTO();
/* 115 */         Kf21 kf21 = queryList2.get(j);
/* 116 */         fpidto.setAaa157(kf21.getAaa157());
/* 117 */         fpidto.setEad018(kf21.getAae282());
/* 118 */         Kf31 kf31 = new Kf31();
/* 119 */         CopyIgnoreProperty.copy(kf21, kf31);
/* 120 */         sess.save(kf31);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     }
/*     */     else {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 145 */       kf20.setAae016("2");
/* 146 */       kf20.setEaz002("0");
/* 147 */       sess.update(kf20);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\medicalexpensesallocatemgmt\bs\AllocateMonthlyReexamineBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
