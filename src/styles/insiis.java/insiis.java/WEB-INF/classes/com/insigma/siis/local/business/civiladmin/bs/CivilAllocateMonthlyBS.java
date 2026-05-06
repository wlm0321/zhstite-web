/*    */ package WEB.com.insigma.siis.local.business.civiladmin.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.civiladmin.bs.MonthlyDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.entity.Kb01;
/*    */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*    */ import com.lbs.leaf.cp.util.SysUtil;
/*    */ import java.sql.CallableStatement;
/*    */ import java.sql.SQLException;
/*    */ import java.util.ArrayList;
/*    */ import java.util.Date;
/*    */ import java.util.List;
/*    */ import org.hibernate.Query;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class CivilAllocateMonthlyBS
/*    */   extends BSSupport
/*    */ {
/*    */   public List<?> queryInfo(MonthlyDTO amdto) throws AppException {
/* 33 */     HBSession session = HBUtil.getHBSession();
/* 34 */     List<MonthlyDTO> list = new ArrayList<MonthlyDTO>();
/* 35 */     Query kb01Query = session.createQuery("from Kb01 a where a.aaz107=" + amdto.getAaz107());
/* 36 */     List<Kb01> kb01List = kb01Query.list();
/* 37 */     String sql = "select a.aaz272,a.aka018,a.aka030,a.aae209,a.ake056,a.ekb016,a.ekb007,a.ekb008,a.aae036,a.aae011  from Kfi1 a where a.aae030>=" + 
/* 38 */       amdto.getAae030() + "   and a.aae031<=" + amdto.getAae031() + "  " + 
/* 39 */       "and a.aka030='" + amdto.getAka030() + "'  and a.aaz107=" + amdto.getAaz107() + "  ";
/* 40 */     Query query = session.createQuery(sql);
/* 41 */     List<?> queryList = query.list();
/* 42 */     if (queryList.size() > 0) {
/* 43 */       MonthlyDTO dto = new MonthlyDTO();
/* 44 */       dto.setAaz272((Long)((Object[])queryList.get(0))[0]);
/* 45 */       dto.setAka018((String)((Object[])queryList.get(0))[1]);
/* 46 */       dto.setAka030((String)((Object[])queryList.get(0))[2]);
/* 47 */       dto.setAae209((Long)((Object[])queryList.get(0))[3]);
/* 48 */       dto.setAke056((Long)((Object[])queryList.get(0))[4]);
/* 49 */       dto.setEkb016((Double)((Object[])queryList.get(0))[5]);
/* 50 */       dto.setEkb007((Double)((Object[])queryList.get(0))[6]);
/* 51 */       dto.setEkb008((Double)((Object[])queryList.get(0))[7]);
/* 52 */       dto.setAae036((Date)((Object[])queryList.get(0))[8]);
/* 53 */       dto.setAae011((String)((Object[])queryList.get(0))[9]);
/* 54 */       dto.setAkb020(((Kb01)kb01List.get(0)).getAka020());
/* 55 */       dto.setAae044(((Kb01)kb01List.get(0)).getAae044());
/* 56 */       list.add(dto);
/*    */     } else {
/* 58 */       MonthlyDTO dto = new MonthlyDTO();
/* 59 */       CopyIgnoreProperty.copy(kb01List.get(0), dto);
/* 60 */       list.add(dto);
/*    */     } 
/* 62 */     return list;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(MonthlyDTO monthdto) throws SQLException, AppException {
/* 73 */     Long aae030 = monthdto.getAae030();
/* 74 */     Long aae031 = monthdto.getAae031();
/* 75 */     HBSession session = HBUtil.getHBSession();
/* 76 */     CallableStatement proc = session.connection().prepareCall("{ call Sim_Medicare.p_CivilAdminHipyacct(?,?,?,?,?,?,?,?,?) }");
/* 77 */     proc.setLong(1, monthdto.getAaz002().longValue());
/* 78 */     proc.setLong(2, monthdto.getAaz308().longValue());
/* 79 */     proc.setString(3, monthdto.getAka030());
/* 80 */     proc.setLong(4, aae030.longValue());
/* 81 */     proc.setLong(5, aae031.longValue());
/* 82 */     proc.setLong(6, monthdto.getAaz107().longValue());
/* 83 */     proc.setString(7, SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 84 */     proc.registerOutParameter(8, 4);
/* 85 */     proc.registerOutParameter(9, 12);
/* 86 */     proc.execute();
/* 87 */     if (proc.getInt(8) < 0) {
/* 88 */       throw new AppException(proc.getString(9));
/*    */     }
/* 90 */     if (proc != null)
/* 91 */       proc.close(); 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\civiladmin\bs\CivilAllocateMonthlyBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
