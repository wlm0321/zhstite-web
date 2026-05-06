/*     */ package WEB.com.insigma.siis.local.business.injury.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.injury.bs.MonthSettlementDTO;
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
/*     */ public class MonthSettlementBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<?> query(MonthSettlementDTO amdto) throws AppException {
/*  29 */     List<MonthSettlementDTO> return_List = new ArrayList<MonthSettlementDTO>();
/*  30 */     StringBuffer sql = new StringBuffer();
/*  31 */     Long aae030 = DateUtil.strDateToNum(amdto.getAae030());
/*     */     
/*  33 */     Long aae031 = DateUtil.strDateToNum(amdto.getAae031());
/*  34 */     sql.append("select b.akb020,b.aaz107,b.aae044   from  Kb01 b where b.akb022 = '1' ");
/*     */ 
/*     */ 
/*     */     
/*  38 */     if (amdto.getAaz107() != null && !amdto.getAaz107().equals("")) {
/*  39 */       sql.append(" and b.aaz107 = " + amdto.getAaz107());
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
/*  52 */       MonthSettlementDTO allmondto = new MonthSettlementDTO();
/*  53 */       StringBuffer sql1 = new StringBuffer();
/*  54 */       sql1.append("from Kf20 a where a.eke108='30' and a.aaz107 = " + aaz107);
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
/*  66 */       HBSession sess1 = HBUtil.getHBSession();
/*  67 */       Query query1 = sess1.createQuery(sql1.toString());
/*  68 */       List<Kf20> kf20_List = query1.list();
/*  69 */       if (kf20_List.size() > 0) {
/*  70 */         CopyIgnoreProperty.copy(kf20_List.get(0), allmondto);
/*  71 */         allmondto.setAae044((String)((Object[])queryList.get(i))[2]);
/*  72 */         allmondto.setAkb020((String)((Object[])queryList.get(i))[0]);
/*  73 */         allmondto.setAaz107((Long)((Object[])queryList.get(i))[1]);
/*  74 */         return_List.add(allmondto);
/*     */       } else {
/*  76 */         allmondto.setAkb020((String)((Object[])queryList.get(i))[0]);
/*  77 */         allmondto.setAaz107((Long)((Object[])queryList.get(i))[1]);
/*  78 */         allmondto.setAae044((String)((Object[])queryList.get(i))[2]);
/*     */ 
/*     */         
/*  81 */         return_List.add(allmondto);
/*     */       } 
/*     */     } 
/*  84 */     return return_List;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(MonthSettlementDTO amdto) throws SQLException, AppException {
/*  93 */     Long aae030 = DateUtil.strDateToNum(amdto.getAae030());
/*  94 */     Long aae031 = DateUtil.strDateToNum(amdto.getAae031());
/*  95 */     if (amdto.getAka028() == null) {
/*  96 */       amdto.setAka028("0");
/*     */     }
/*     */     
/*  99 */     HBSession session = HBUtil.getHBSession();
/* 100 */     CallableStatement proc = session.connection().prepareCall("{ call Sim_Medicare.p_Hipyacct(?,?,?,?,?,?,?,?,?,?) }");
/* 101 */     proc.setLong(1, amdto.getAaz002().longValue());
/* 102 */     proc.setLong(2, amdto.getAaz308().longValue());
/* 103 */     proc.setLong(3, aae030.longValue());
/* 104 */     proc.setLong(4, aae031.longValue());
/* 105 */     proc.setLong(5, amdto.getAaz107().longValue());
/* 106 */     proc.setString(6, amdto.getEae020());
/* 107 */     proc.setString(7, amdto.getAka028());
/* 108 */     proc.setString(8, SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 109 */     proc.registerOutParameter(9, 4);
/* 110 */     proc.registerOutParameter(10, 12);
/* 111 */     proc.execute();
/* 112 */     if (proc.getInt(9) < 0) {
/* 113 */       throw new AppException(proc.getString(10));
/*     */     }
/* 115 */     if (proc != null)
/* 116 */       proc.close(); 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\injury\bs\MonthSettlementBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
