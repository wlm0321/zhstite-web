/*    */ package WEB.com.insigma.siis.local.business.medicalmgmt.blacklistmgmt.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import java.sql.CallableStatement;
/*    */ import java.sql.Connection;
/*    */ import java.sql.Timestamp;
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
/*    */ public class PersonnelBlacklistBS
/*    */   extends BSSupport
/*    */ {
/*    */   public static int addBlacklist(Long aac001, Long aaz159, String eae020, String eaz028, Timestamp eaz027, Long eaz029, Long eac091, String aae011, Timestamp aae036) throws AppException {
/*    */     try {
/* 37 */       Connection conn = HBUtil.getHBSession().connection();
/* 38 */       CallableStatement proc = conn.prepareCall("{ call SIM_MEDICARE.P_AddBlackList(?,?,?,?,?,?,?,?,?,?,?) }");
/* 39 */       proc.setLong(1, aac001.longValue());
/* 40 */       proc.setLong(2, aaz159.longValue());
/* 41 */       proc.setString(3, eae020);
/* 42 */       proc.setString(4, eaz028);
/* 43 */       proc.setTimestamp(5, eaz027);
/* 44 */       proc.setLong(6, eaz029.longValue());
/* 45 */       proc.setLong(7, eac091.longValue());
/* 46 */       proc.setString(8, aae011);
/* 47 */       proc.setTimestamp(9, aae036);
/* 48 */       proc.registerOutParameter(10, 4);
/* 49 */       proc.registerOutParameter(11, 12);
/* 50 */       proc.execute();
/* 51 */       Integer retCode = Integer.valueOf(proc.getInt(10));
/* 52 */       if (retCode.intValue() < 0) {
/* 53 */         if (retCode.intValue() == -1000 || retCode.intValue() == -2000) {
/* 54 */           throw new AppException(retCode);
/*    */         }
/* 56 */         throw new AppException(proc.getString(11));
/*    */       } 
/* 58 */       if (proc != null) {
/* 59 */         proc.close();
/*    */       }
/* 61 */       return retCode.intValue();
/* 62 */     } catch (Exception e) {
/* 63 */       if (e instanceof AppException) {
/* 64 */         throw (AppException)e;
/*    */       }
/* 66 */       throw new AppException("鐢熸垚鍖讳繚榛戝悕鍗曞け璐?, e);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\blacklistmgmt\bs\PersonnelBlacklistBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
