/*    */ package WEB.com.insigma.siis.local.business.civiladmin.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.civiladmin.bs.MonthlyDTO;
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
/*    */ public class MonthCalcAuditBS
/*    */   extends BSSupport
/*    */ {
/*    */   public List<?> queryAuditInfo(MonthlyDTO amdto) throws AppException {
/* 30 */     HBSession session = HBUtil.getHBSession();
/* 31 */     List<MonthlyDTO> list = new ArrayList<MonthlyDTO>();
/* 32 */     String sql = "select a.aaz272,a.aka018,a.aka030,a.aae209,a.ake056,a.ekb016,a.ekb007,a.ekb008,a.aae036,a.aae011,b.aae044,b.akb020  from Kfi1 a,Kb01 b where a.aaz107= b.aaz107 and a.aae030>=" + 
/* 33 */       amdto.getAae030() + "   and a.aae031<=" + amdto.getAae031() + "  ";
/* 34 */     if (amdto.getAaz107() != null && !amdto.getAaz107().toString().equalsIgnoreCase("")) {
/* 35 */       sql = String.valueOf(sql) + " and a.aaz107=" + amdto.getAaz107();
/*    */     }
/* 37 */     if (amdto.getAka030() != null && !amdto.getAka030().equalsIgnoreCase("")) {
/* 38 */       sql = String.valueOf(sql) + " and a.aka030='" + amdto.getAka030() + "'";
/*    */     }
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
/* 54 */       dto.setAae044((String)((Object[])queryList.get(0))[10]);
/* 55 */       dto.setAkb020((String)((Object[])queryList.get(0))[11]);
/* 56 */       list.add(dto);
/*    */     } else {
/* 58 */       throw new AppException("娌℃湁瑕佸鏍哥殑鏁版嵁锛佽妫€鏌ヤ綘鐨勬煡璇㈡潯浠?);
/*    */     } 
/* 60 */     return list;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(MonthlyDTO monthdto) throws SQLException, AppException {
/* 69 */     HBSession session = HBUtil.getHBSession();
/* 70 */     CallableStatement proc = session.connection().prepareCall("{ call Sim_Medicare.p_CivilAdminHipyacctVerify(?,?,?) }");
/* 71 */     proc.setLong(1, monthdto.getAaz272().longValue());
/* 72 */     proc.registerOutParameter(2, 12);
/* 73 */     proc.registerOutParameter(3, 4);
/* 74 */     proc.execute();
/* 75 */     if (proc.getInt(3) < 0) {
/* 76 */       throw new AppException(proc.getString(2));
/*    */     }
/* 78 */     if (proc != null)
/* 79 */       proc.close(); 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\civiladmin\bs\MonthCalcAuditBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
