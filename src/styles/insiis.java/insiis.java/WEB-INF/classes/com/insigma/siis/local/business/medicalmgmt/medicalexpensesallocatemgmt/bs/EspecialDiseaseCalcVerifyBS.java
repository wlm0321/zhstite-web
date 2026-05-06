/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.bs.EspecialDiseaseCalcDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.entity.Kfz3;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.entity.Kfz4;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.SQLException;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class EspecialDiseaseCalcVerifyBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<?> getEspecialDiseaseCalc(EspecialDiseaseCalcDTO edcdto) {
/*  21 */     Long ake010bg = Long.valueOf(Long.parseLong(edcdto.getAke010bg().replace("-", "")));
/*  22 */     Long ake010ed = Long.valueOf(Long.parseLong(edcdto.getAke010ed().replace("-", "")));
/*  23 */     StringBuffer sql = new StringBuffer();
/*  24 */     sql.append(" from Kfz3 a,Kb01 b where 1=1 and a.aaz107 = b.aaz107 and a.aka018 = '0'");
/*  25 */     sql.append(" and a.aae030 >= " + ake010bg);
/*  26 */     sql.append(" and a.aae031 <= " + ake010ed);
/*  27 */     sql.append(" and a.aaz107 =" + edcdto.getAaz107());
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  39 */     HBSession sess = HBUtil.getHBSession();
/*  40 */     Query query = sess.createQuery(sql.toString());
/*  41 */     List<?> return_List = query.list();
/*  42 */     return return_List;
/*     */   }
/*     */   
/*     */   public void verfyKfz3(EspecialDiseaseCalcDTO edcdto) throws SQLException, AppException {
/*  46 */     HBSession session = HBUtil.getHBSession();
/*  47 */     CallableStatement proc = session.connection().prepareCall("{ call Sim_Medicare.P_DiseaseCalcVerify(?,?,?,?) }");
/*  48 */     proc.setLong(1, edcdto.getEaz024().longValue());
/*  49 */     proc.registerOutParameter(2, 4);
/*  50 */     proc.registerOutParameter(3, 4);
/*  51 */     proc.registerOutParameter(4, 12);
/*  52 */     proc.execute();
/*  53 */     if (proc.getInt(3) < 0) {
/*  54 */       throw new AppException(proc.getString(4));
/*     */     }
/*  56 */     if (proc != null) {
/*  57 */       proc.close();
/*     */     }
/*     */   }
/*     */   
/*     */   public void unVerfyKfz3(EspecialDiseaseCalcDTO edcdto) throws AppException, SQLException {
/*  62 */     StringBuffer sql = new StringBuffer();
/*  63 */     HBSession sess = HBUtil.getHBSession();
/*  64 */     sql.append(" from Kfz3 a where a.eaz024 = " + edcdto.getEaz024());
/*  65 */     Query query = sess.createQuery(sql.toString());
/*  66 */     if (query.list().size() == 0) {
/*  67 */       throw new AppException("鎵句笉鍒板搴旇褰曪紒");
/*     */     }
/*  69 */     Kfz3 kfz3 = query.list().get(0);
/*  70 */     String bz = String.valueOf(kfz3.getAae030().toString()) + "~" + kfz3.getAae031().toString();
/*     */     
/*  72 */     CallableStatement proc = sess.connection().prepareCall("{ call Sim_Medicare.p_EspecialDiseaseCalc(?,?,?,?,?,?) }");
/*  73 */     proc.setLong(1, kfz3.getAae030().longValue());
/*  74 */     proc.setLong(2, kfz3.getAae031().longValue());
/*  75 */     proc.setLong(3, edcdto.getAaz107().longValue());
/*  76 */     proc.setString(4, "2");
/*  77 */     proc.registerOutParameter(5, 4);
/*  78 */     proc.registerOutParameter(6, 12);
/*  79 */     proc.execute();
/*  80 */     if (proc.getInt(5) == -1) {
/*  81 */       throw new AppException(proc.getString(6));
/*     */     }
/*  83 */     if (proc != null) {
/*  84 */       proc.close();
/*     */     }
/*  86 */     kfz3.setAae013(bz);
/*  87 */     kfz3.setAae030(new Long(99999999L));
/*  88 */     kfz3.setAae031(new Long(99999999L));
/*  89 */     sess.update(kfz3);
/*     */   }
/*     */ 
/*     */   
/*     */   public List<Kfz4> getKfz4(EspecialDiseaseCalcDTO edcdto) throws AppException {
/*  94 */     StringBuffer sql = new StringBuffer();
/*  95 */     HBSession sess = HBUtil.getHBSession();
/*  96 */     sql.append(" from Kfz4 a where a.eaz024 = " + edcdto.getEaz024());
/*  97 */     Query query = sess.createQuery(sql.toString());
/*  98 */     if (query.list().size() == 0) {
/*  99 */       throw new AppException("鎵句笉鍒板搴旇褰曪紒");
/*     */     }
/* 101 */     List<Kfz4> return_List = query.list();
/* 102 */     return return_List;
/*     */   }
/*     */   
/*     */   public List<?> getReimburse(EspecialDiseaseCalcDTO edcdto) {
/* 106 */     StringBuffer sql = new StringBuffer();
/* 107 */     HBSession sess = HBUtil.getHBSession();
/* 108 */     sql.append(" from Kfz3 a where a.eaz024 = " + edcdto.getEaz024());
/* 109 */     Query query = sess.createQuery(sql.toString());
/* 110 */     if (query.list().size() == 0) {
/*     */       try {
/* 112 */         throw new AppException("鎵句笉鍒板搴旇褰曪紒");
/* 113 */       } catch (AppException e) {
/* 114 */         e.printStackTrace();
/*     */       } 
/*     */     }
/* 117 */     Kfz3 kfz3 = query.list().get(0);
/* 118 */     StringBuffer sql1 = new StringBuffer();
/* 119 */     HBSession sess1 = HBUtil.getHBSession();
/* 120 */     sql1.append("select b.aaz217,b.aaz216,b.aaz208,b.aac001,b.aac003,b.akc021,b.akb081,b.ake034,b.ake039,b.ake035,b.ake029,b.ake024,b.ake043,b.aae030,b.aae031,c.aae044,c.aaz107,b.ake021,b.ake023,b.ekc004 from Kcz1 a, Kc24 b, Kb01 c where a.aaz216 = b.aaz216 and a.eaz002 = '1' and b.aaz107 = c.aaz107 and a.eaz006 <> '1' and a.ekz025 = '2' ");
/* 121 */     sql1.append(" and b.ake010 >= " + kfz3.getAae030());
/* 122 */     sql1.append(" and b.ake010 <= " + kfz3.getAae031());
/* 123 */     sql1.append(" and b.aaz107 = " + kfz3.getAaz107());
/* 124 */     Query query1 = sess1.createQuery(sql1.toString());
/* 125 */     return query1.list();
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\medicalexpensesallocatemgmt\bs\EspecialDiseaseCalcVerifyBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
