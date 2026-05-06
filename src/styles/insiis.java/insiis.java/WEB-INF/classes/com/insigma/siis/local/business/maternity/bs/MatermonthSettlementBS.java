/*     */ package WEB.com.insigma.siis.local.business.maternity.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.maternity.bs.MatermonthSettlementDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.entity.Kf20;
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
/*     */ public class MatermonthSettlementBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<?> query(MatermonthSettlementDTO amdto) throws AppException {
/*  29 */     List<MatermonthSettlementDTO> return_List = new ArrayList<MatermonthSettlementDTO>();
/*  30 */     StringBuffer sql = new StringBuffer();
/*  31 */     Long aae030 = DateUtil.strDateToNum(amdto.getAae030());
/*     */     
/*  33 */     Long aae031 = DateUtil.strDateToNum(amdto.getAae031());
/*  34 */     sql.append("select b.akb020,b.aaz107,b.aae044   from  Kb01 b where b.akb022 = '1' ");
/*     */ 
/*     */ 
/*     */     
/*  38 */     if (amdto.getAaz107() != null && !amdto.getAaz107().equals("")) {
/*  39 */       sql.append(" and  b.aaz107 = " + amdto.getAaz107());
/*     */     }
/*  41 */     HBSession sess = HBUtil.getHBSession();
/*  42 */     Query query = sess.createQuery(sql.toString());
/*  43 */     List<?> queryList = query.list();
/*  44 */     if (queryList.isEmpty()) {
/*  45 */       throw new AppException("璇ュ尰闄b01 涓嶅瓨鍦ㄤ俊鎭?);
/*     */     }
/*  47 */     int size = queryList.size();
/*     */ 
/*     */     
/*  50 */     for (int i = 0; i < size; i++) {
/*  51 */       Long aaz107 = (Long)((Object[])queryList.get(i))[1];
/*  52 */       MatermonthSettlementDTO allmondto = new MatermonthSettlementDTO();
/*  53 */       StringBuffer sql1 = new StringBuffer();
/*  54 */       sql1.append("from Kf20 a where a.eke108='40' and a.aaz107 = " + aaz107);
/*  55 */       if (amdto.getAka018() != null && !amdto.getAka018().equals("")) {
/*  56 */         sql1.append(" and a.aka018 = " + amdto.getAka018());
/*     */       }
/*  58 */       if (amdto.getAka028() != null && !amdto.getAka028().equals("")) {
/*  59 */         sql1.append(" and a.aka028 = " + amdto.getAka028());
/*     */       } else {
/*  61 */         sql1.append(" and a.aka028 = " + amdto.getAka028());
/*     */       } 
/*  63 */       sql1.append(" and a.aae030 =" + aae030);
/*  64 */       sql1.append(" and a.aae031 =" + aae031);
/*     */ 
/*     */       
/*  67 */       HBSession sess1 = HBUtil.getHBSession();
/*  68 */       Query query1 = sess1.createQuery(sql1.toString());
/*  69 */       List<Kf20> kf20_List = query1.list();
/*  70 */       if (kf20_List.size() > 0) {
/*  71 */         CopyIgnoreProperty.copy(kf20_List.get(0), allmondto);
/*  72 */         allmondto.setAae044((String)((Object[])queryList.get(i))[2]);
/*  73 */         allmondto.setAkb020((String)((Object[])queryList.get(i))[0]);
/*  74 */         allmondto.setAaz107((Long)((Object[])queryList.get(i))[1]);
/*  75 */         return_List.add(allmondto);
/*     */       } else {
/*  77 */         allmondto.setAkb020((String)((Object[])queryList.get(i))[0]);
/*  78 */         allmondto.setAaz107((Long)((Object[])queryList.get(i))[1]);
/*  79 */         allmondto.setAae044((String)((Object[])queryList.get(i))[2]);
/*     */ 
/*     */         
/*  82 */         return_List.add(allmondto);
/*     */       } 
/*     */     } 
/*  85 */     return return_List;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(MatermonthSettlementDTO amdto) throws SQLException, AppException {
/*  94 */     Long aae030 = DateUtil.strDateToNum(amdto.getAae030());
/*  95 */     Long aae031 = DateUtil.strDateToNum(amdto.getAae031());
/*  96 */     if (amdto.getAka028() == null) {
/*  97 */       amdto.setAka028("0");
/*     */     }
/*     */     
/* 100 */     HBSession session = HBUtil.getHBSession();
/* 101 */     CallableStatement proc = session.connection().prepareCall("{ call Sim_Medicare.p_Hipyacct(?,?,?,?,?,?,?,?,?,?) }");
/* 102 */     proc.setLong(1, amdto.getAaz002().longValue());
/* 103 */     proc.setLong(2, amdto.getAaz308().longValue());
/* 104 */     proc.setLong(3, aae030.longValue());
/* 105 */     proc.setLong(4, aae031.longValue());
/* 106 */     proc.setLong(5, amdto.getAaz107().longValue());
/* 107 */     proc.setString(6, amdto.getEae020());
/* 108 */     proc.setString(7, amdto.getAka028());
/* 109 */     proc.setString(8, SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 110 */     proc.registerOutParameter(9, 4);
/* 111 */     proc.registerOutParameter(10, 12);
/* 112 */     proc.execute();
/* 113 */     if (proc.getInt(9) < 0) {
/* 114 */       throw new AppException(proc.getString(10));
/*     */     }
/* 116 */     if (proc != null)
/* 117 */       proc.close(); 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\maternity\bs\MatermonthSettlementBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
