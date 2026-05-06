/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.bs.ReimburseEspeciallyDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.entity.Kfz1;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.entity.Kb01;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.SQLException;
/*     */ import java.util.ArrayList;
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
/*     */ public class ReimburseEspeciallyBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<?> query(ReimburseEspeciallyDTO redto) throws AppException {
/*  34 */     List<ReimburseEspeciallyDTO> return_List = new ArrayList<ReimburseEspeciallyDTO>();
/*  35 */     StringBuffer sql = new StringBuffer();
/*  36 */     Long aae030 = DateUtil.strDateToNum(redto.getAae030());
/*  37 */     Long aae031 = DateUtil.strDateToNum(redto.getAae031());
/*  38 */     sql.append("from Kb01 a");
/*  39 */     sql.append(" where a.akb022 = '1'");
/*  40 */     sql.append(" and a.aaz107 = " + redto.getAaz107());
/*  41 */     sql.append(" and a.aae030 <=" + aae030);
/*  42 */     sql.append(" and (a.aae031 >=" + aae031 + " or a.aae031 is null)");
/*  43 */     HBSession sess = HBUtil.getHBSession();
/*  44 */     Query query = sess.createQuery(sql.toString());
/*  45 */     List<Kb01> queryList = query.list();
/*     */     
/*  47 */     int size = queryList.size();
/*  48 */     for (int i = 0; i < size; i++) {
/*  49 */       Long aaz107 = ((Kb01)queryList.get(i)).getAaz107();
/*  50 */       ReimburseEspeciallyDTO reiedto = new ReimburseEspeciallyDTO();
/*  51 */       StringBuffer sql1 = new StringBuffer();
/*  52 */       sql1.append("from Kfz1 a where a.aaz107 = " + aaz107);
/*  53 */       sql1.append(" and a.aae030 =" + aae030);
/*  54 */       sql1.append(" and a.aae031 =" + aae031);
/*  55 */       sql1.append(" and a.aka018 in('0','1')");
/*  56 */       sql1.append(" and a.aka028 = '3'");
/*  57 */       sql1.append(" and a.aae016 in('0')");
/*  58 */       HBSession sess1 = HBUtil.getHBSession();
/*  59 */       Query query1 = sess1.createQuery(sql1.toString());
/*  60 */       List<Kfz1> kfz1_List = query1.list();
/*  61 */       if (kfz1_List.size() > 0) {
/*  62 */         CopyIgnoreProperty.copy(kfz1_List.get(0), reiedto);
/*  63 */         reiedto.setAae044(((Kb01)queryList.get(i)).getAae044());
/*  64 */         return_List.add(reiedto);
/*     */       } else {
/*  66 */         reiedto.setAkb020(((Kb01)queryList.get(i)).getAkb020());
/*  67 */         reiedto.setAaz107(((Kb01)queryList.get(i)).getAaz107());
/*  68 */         reiedto.setAae044(((Kb01)queryList.get(i)).getAae044());
/*  69 */         return_List.add(reiedto);
/*     */       } 
/*     */     } 
/*  72 */     return return_List;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(ReimburseEspeciallyDTO redto) throws AppException, SQLException {
/*  82 */     Long aae030 = DateUtil.strDateToNum(redto.getAae030());
/*  83 */     Long aae031 = DateUtil.strDateToNum(redto.getAae031());
/*  84 */     String eka024 = "20";
/*  85 */     String flag = "3";
/*  86 */     HBSession session = HBUtil.getHBSession();
/*  87 */     CallableStatement proc = session.connection().prepareCall(
/*  88 */         "{ call Sim_Medicare.p_Appmondata(?,?,?,?,?,?,?,?,?,?) }");
/*  89 */     proc.setLong(1, redto.getAaz002().longValue());
/*  90 */     proc.setLong(2, redto.getAaz308().longValue());
/*  91 */     proc.setLong(3, aae030.longValue());
/*  92 */     proc.setLong(4, aae031.longValue());
/*  93 */     proc.setLong(5, redto.getAaz107().longValue());
/*  94 */     proc.setString(6, eka024);
/*  95 */     proc.setString(7, SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  96 */     proc.setString(8, flag);
/*  97 */     proc.registerOutParameter(9, 4);
/*  98 */     proc.registerOutParameter(10, 12);
/*  99 */     proc.execute();
/* 100 */     if (proc.getInt(9) < 0) {
/* 101 */       throw new AppException(proc.getString(10));
/*     */     }
/* 103 */     if (proc != null)
/* 104 */       proc.close(); 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\medicalexpensesallocatemgmt\bs\ReimburseEspeciallyBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
