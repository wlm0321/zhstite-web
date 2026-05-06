/*    */ package WEB.com.insigma.siis.local.business.medicalmgmt.blacklistmgmt.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.medicalmgmt.blacklistmgmt.bs.KeyMonitorDTO;
/*    */ import java.sql.CallableStatement;
/*    */ import java.sql.SQLException;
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
/*    */ public class KeyMonitorBS
/*    */   extends BSSupport
/*    */ {
/*    */   public int createData(KeyMonitorDTO dto) throws AppException {
/* 24 */     HBSession sess = HBUtil.getHBSession();
/*    */     
/*    */     try {
/* 27 */       CallableStatement proc = sess.connection().prepareCall("{? = call CreateData(?,?,?,?,?,?)}");
/* 28 */       proc.setLong(2, dto.getAaz001().longValue());
/* 29 */       proc.setString(3, dto.getEae020());
/* 30 */       proc.setString(4, dto.getAae030());
/* 31 */       proc.setString(5, dto.getAae031());
/* 32 */       proc.setString(6, dto.getAka130());
/* 33 */       proc.setString(7, dto.getThreemonth());
/*    */       
/* 35 */       proc.registerOutParameter(1, 4);
/*    */       
/* 37 */       proc.execute();
/*    */       
/* 39 */       return proc.getInt(1);
/* 40 */     } catch (SQLException e) {
/* 41 */       e.printStackTrace();
/*    */       
/* 43 */       return 0;
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public int createUnusualData(KeyMonitorDTO dto) throws AppException {
/* 52 */     HBSession sess = HBUtil.getHBSession();
/*    */     
/* 54 */     Integer retcode = Integer.valueOf(0);
/*    */     try {
/* 56 */       CallableStatement proc = sess.connection().prepareCall("{ call CreateUnusualData(?,?,?,?,?,?,?,?,?,?,?,?)}");
/*    */       
/* 58 */       proc.setLong(1, dto.getAaz001().longValue());
/* 59 */       proc.setLong(2, dto.getAaz107().longValue());
/* 60 */       proc.setString(3, dto.getEae020());
/* 61 */       proc.setString(4, dto.getAae030());
/* 62 */       proc.setString(5, dto.getAae031());
/* 63 */       proc.setString(6, dto.getAka130());
/* 64 */       proc.setString(7, dto.getAka078());
/* 65 */       proc.setString(8, dto.getHosinterval());
/* 66 */       proc.setString(9, dto.getExctimes());
/* 67 */       proc.setString(10, dto.getMedtimes());
/*    */       
/* 69 */       proc.registerOutParameter(11, 4);
/* 70 */       proc.registerOutParameter(12, 12);
/*    */       
/* 72 */       proc.execute();
/*    */       
/* 74 */       retcode = Integer.valueOf(proc.getInt(11));
/* 75 */       if (retcode.intValue() < 0) {
/* 76 */         throw new AppException(proc.getString(12));
/*    */       }
/* 78 */     } catch (SQLException e) {
/* 79 */       e.printStackTrace();
/*    */     } 
/* 81 */     return retcode.intValue();
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\blacklistmgmt\bs\KeyMonitorBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
