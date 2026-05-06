/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FinancePayItemDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.bs.ReimburseEspeciallyDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.entity.Kf21;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.entity.Kf22;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.entity.Kf31;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.entity.Kf32;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.entity.Kfz1;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.entity.Kfz2;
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
/*     */ public class ReimburseEspeciallyVerifyBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<?> query(ReimburseEspeciallyDTO redto) throws AppException {
/*  38 */     StringBuffer sql = new StringBuffer();
/*  39 */     Long aae030 = DateUtil.strDateToNum(redto.getAae030());
/*  40 */     Long aae031 = DateUtil.strDateToNum(redto.getAae031());
/*  41 */     sql.append("select a.aka018,a.akb020,b.aae044,a.aaz107,a.eaz016,a.eaz020,a.eaz021,a.eaz022,a.eaz023,a.akb094,a.akb081,a.aae194,a.eaz024 from Kfz1 a,Kb01 b where 1=1");
/*  42 */     sql.append(" and a.aaz107 = b.aaz107 ");
/*  43 */     if (redto.getAaz107() != null && !redto.getAaz107().equals("")) {
/*  44 */       sql.append(" and a.aaz107 = " + redto.getAaz107());
/*     */     }
/*  46 */     sql.append(" and a.aka028 = '3'");
/*  47 */     sql.append(" and a.aae016 = '0'");
/*  48 */     sql.append(" and a.aae030 <=" + aae030);
/*  49 */     sql.append(" and (a.aae031 >=" + aae031 + " or a.aae031 is null)");
/*  50 */     HBSession sess = HBUtil.getHBSession();
/*  51 */     Query query = sess.createQuery(sql.toString());
/*  52 */     List<?> queryList = query.list();
/*  53 */     return queryList;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Kfz2 save(ReimburseEspeciallyDTO redto) throws AppException, SQLException {
/*  64 */     StringBuffer sql = new StringBuffer();
/*  65 */     sql.append("from Kfz1 a where a.eaz024 = " + redto.getEaz024());
/*  66 */     HBSession sess = HBUtil.getHBSession();
/*  67 */     Query query = sess.createQuery(sql.toString());
/*  68 */     List<Kfz1> queryList = query.list();
/*  69 */     Kfz1 kfz1 = new Kfz1();
/*  70 */     kfz1 = queryList.get(0);
/*  71 */     kfz1.setAae194(redto.getAae194());
/*  72 */     kfz1.setAka018("1");
/*  73 */     kfz1.setAae016("1");
/*  74 */     kfz1.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  75 */     kfz1.setAae015(HBUtil.getSysdate());
/*  76 */     sess.update(kfz1);
/*  77 */     Kfz2 kfz2 = new Kfz2();
/*  78 */     CopyIgnoreProperty.copy(kfz1, kfz2);
/*  79 */     sess.save(kfz2);
/*  80 */     StringBuffer sql1 = new StringBuffer();
/*  81 */     sql1.append("from Kf22 a where a.aaz272 = " + kfz1.getEaz024());
/*  82 */     HBSession sess1 = HBUtil.getHBSession();
/*  83 */     Query query1 = sess1.createQuery(sql1.toString());
/*  84 */     List<Kf22> queryList1 = query1.list();
/*  85 */     int size1 = queryList1.size();
/*  86 */     for (int i = 0; i < size1; i++) {
/*  87 */       Kf22 kf22 = queryList1.get(i);
/*  88 */       Kf32 kf32 = new Kf32();
/*  89 */       CopyIgnoreProperty.copy(kf22, kf32);
/*  90 */       sess.save(kf32);
/*     */     } 
/*  92 */     StringBuffer sql2 = new StringBuffer();
/*  93 */     sql2.append("from Kf21 a where a.aaz272 = " + kfz1.getEaz024());
/*  94 */     HBSession sess2 = HBUtil.getHBSession();
/*  95 */     Query query2 = sess2.createQuery(sql2.toString());
/*  96 */     List<Kf21> queryList2 = query2.list();
/*  97 */     int size2 = queryList2.size();
/*  98 */     for (int j = 0; j < size2; j++) {
/*  99 */       FinancePayItemDTO fpidto = new FinancePayItemDTO();
/* 100 */       Kf21 kf21 = queryList2.get(j);
/* 101 */       fpidto.setAaa157(kf21.getAaa157());
/* 102 */       fpidto.setEad018(kf21.getAae282());
/* 103 */       Kf31 kf31 = new Kf31();
/* 104 */       CopyIgnoreProperty.copy(kf21, kf31);
/* 105 */       sess.save(kf31);
/*     */     } 
/*     */     
/* 108 */     Connection conn = HBUtil.getHBSession().connection();
/* 109 */     CallableStatement proc = conn.prepareCall("{ call Sim_Medicare.p_AppmonVerify(?,?,?,?)}");
/* 110 */     proc.setLong(1, redto.getEaz024().longValue());
/* 111 */     proc.registerOutParameter(2, 4);
/* 112 */     proc.registerOutParameter(3, 4);
/* 113 */     proc.registerOutParameter(4, 12);
/* 114 */     proc.execute();
/* 115 */     if (proc.getInt(3) == -1) {
/* 116 */       throw new AppException(proc.getString(4));
/*     */     }
/* 118 */     if (proc != null) {
/* 119 */       proc.close();
/*     */     }
/* 121 */     return kfz2;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void unsave(ReimburseEspeciallyDTO redto) {
/* 129 */     StringBuffer sql = new StringBuffer();
/* 130 */     sql.append("from Kfz1 a where a.eaz024 = " + redto.getEaz024());
/* 131 */     HBSession sess = HBUtil.getHBSession();
/* 132 */     Query query = sess.createQuery(sql.toString());
/* 133 */     List<Kfz1> queryList = query.list();
/* 134 */     Kfz1 kfz1 = new Kfz1();
/* 135 */     kfz1 = queryList.get(0);
/* 136 */     kfz1.setAae016("2");
/* 137 */     sess.update(kfz1);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\medicalexpensesallocatemgmt\bs\ReimburseEspeciallyVerifyBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
