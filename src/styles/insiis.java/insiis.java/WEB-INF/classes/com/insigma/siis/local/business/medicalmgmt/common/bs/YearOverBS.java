/*    */ package WEB.com.insigma.siis.local.business.medicalmgmt.common.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.medicalmgmt.common.bs.MedInfoDTO;
/*    */ import java.sql.CallableStatement;
/*    */ import java.sql.Connection;
/*    */ import java.sql.SQLException;
/*    */ 
/*    */ public class YearOverBS
/*    */   extends BSSupport
/*    */ {
/*    */   public void save(MedInfoDTO midto) throws SQLException, AppException {
/* 15 */     Long aae001 = midto.getAae001();
/* 16 */     Connection conn = HBUtil.getHBSession().connection();
/* 17 */     CallableStatement proc = conn.prepareCall("{ call Sim_Medicare.P_InitAccountYear(?,?,?) }");
/* 18 */     proc.setLong(1, aae001.longValue());
/* 19 */     proc.registerOutParameter(2, 4);
/* 20 */     proc.registerOutParameter(3, 12);
/* 21 */     proc.execute();
/* 22 */     if (proc.getInt(2) == -1) {
/* 23 */       throw new AppException(proc.getString(3));
/*    */     }
/* 25 */     if (proc != null)
/* 26 */       proc.close(); 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\common\bs\YearOverBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
