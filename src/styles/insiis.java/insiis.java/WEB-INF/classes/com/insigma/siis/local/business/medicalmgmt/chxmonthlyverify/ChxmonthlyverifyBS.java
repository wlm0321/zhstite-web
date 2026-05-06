/*    */ package WEB.com.insigma.siis.local.business.medicalmgmt.chxmonthlyverify;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.medicalmgmt.chxmonthlyverify.ChxmonthlyverifyDTO;
/*    */ import java.math.BigDecimal;
/*    */ import java.sql.CallableStatement;
/*    */ import java.sql.SQLException;
/*    */ import java.util.ArrayList;
/*    */ import java.util.Date;
/*    */ import java.util.List;
/*    */ import org.hibernate.SQLQuery;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ChxmonthlyverifyBS
/*    */   extends BSSupport
/*    */ {
/*    */   public List<?> query(String aae002_str, String aae002_end, String akb020) throws AppException {
/* 23 */     HBSession sess = HBUtil.getHBSession();
/* 24 */     List<ChxmonthlyverifyDTO> return_List = new ArrayList<ChxmonthlyverifyDTO>();
/* 25 */     StringBuffer sql = new StringBuffer();
/* 26 */     sql.append(" select * from r_ch04 a where (a.aka018 =0 or a.aka018 is null) ");
/* 27 */     SQLQuery sQLQuery = sess.createSQLQuery(sql.toString());
/* 28 */     List<?> queryList = sQLQuery.list();
/* 29 */     if (queryList.size() > 0) {
/* 30 */       for (int i = 0; i < queryList.size(); i++) {
/* 31 */         ChxmonthlyverifyDTO allmondto = new ChxmonthlyverifyDTO();
/*    */         
/* 33 */         allmondto.setId((String)((Object[])queryList.get(i))[0]);
/* 34 */         allmondto.setAaa027((String)((Object[])queryList.get(i))[1]);
/* 35 */         allmondto.setAae002((Long)((Object[])queryList.get(i))[2]);
/* 36 */         allmondto.setAkb020((String)((Object[])queryList.get(i))[3]);
/* 37 */         allmondto.setAae044((String)((Object[])queryList.get(i))[4]);
/* 38 */         allmondto.setAkc194((Date)((Object[])queryList.get(i))[5]);
/* 39 */         allmondto.setAae008((String)((Object[])queryList.get(i))[6]);
/* 40 */         allmondto.setAae009((String)((Object[])queryList.get(i))[7]);
/* 41 */         allmondto.setAae010((String)((Object[])queryList.get(i))[8]);
/* 42 */         allmondto.setAkc264((BigDecimal)((Object[])queryList.get(i))[9]);
/* 43 */         allmondto.setElc007((BigDecimal)((Object[])queryList.get(i))[10]);
/* 44 */         allmondto.setAaz272((BigDecimal)((Object[])queryList.get(i))[11]);
/*    */         
/* 46 */         return_List.add(allmondto);
/*    */       } 
/*    */     }
/* 49 */     return return_List;
/*    */   }
/*    */ 
/*    */   
/*    */   public void Save(ChxmonthlyverifyDTO dto) throws AppException, SQLException {
/* 54 */     HBSession session = HBUtil.getHBSession();
/* 55 */     CallableStatement proc = null;
/* 56 */     proc = session.connection().prepareCall("{ call sbp_monthly_chx.P_Hipyacctchx(?,?,?,?,?) }");
/*    */     
/* 58 */     proc.setString(1, dto.getId());
/* 59 */     proc.setString(2, dto.getAae002().toString());
/* 60 */     proc.setString(3, dto.getAkb020());
/* 61 */     proc.registerOutParameter(4, 4);
/* 62 */     proc.registerOutParameter(5, 12);
/* 63 */     proc.execute();
/* 64 */     if (proc.getInt(4) < 0) {
/* 65 */       throw new AppException(proc.getString(5));
/*    */     }
/* 67 */     if (proc != null)
/* 68 */       proc.close(); 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\chxmonthlyverify\ChxmonthlyverifyBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
