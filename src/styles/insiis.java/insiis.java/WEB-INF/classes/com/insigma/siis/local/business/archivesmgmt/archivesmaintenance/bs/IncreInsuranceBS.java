/*    */ package WEB.com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.IncreInsuranceDTO;
/*    */ import java.sql.CallableStatement;
/*    */ import java.sql.SQLException;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class IncreInsuranceBS
/*    */   extends BSSupport
/*    */ {
/*    */   public void save(IncreInsuranceDTO dto) throws AppException {
/* 20 */     HBSession sess = HBUtil.getHBSession();
/* 21 */     CallableStatement proc = null;
/* 22 */     String msg = "";
/*    */     
/*    */     try {
/* 25 */       proc = sess
/* 26 */         .connection()
/* 27 */         .prepareCall(
/* 28 */           "{ call SBP_INSURE.p_pension(?,?,?,?,?,?)}");
/* 29 */       proc.setString(1, dto.getEac001());
/* 30 */       proc.setString(2, dto.getAab001());
/* 31 */       proc.setString(3, dto.getAae140());
/* 32 */       proc.setLong(4, dto.getAae030().longValue());
/* 33 */       proc.registerOutParameter(5, 4);
/* 34 */       proc.registerOutParameter(6, 12);
/* 35 */       proc.execute();
/* 36 */       Integer ret = Integer.valueOf(proc.getInt(5));
/* 37 */       msg = proc.getString(6);
/* 38 */       if (ret.intValue() == -1) {
/* 39 */         throw new AppException(msg);
/*    */       }
/* 41 */       sess.flush();
/* 42 */     } catch (Exception e) {
/* 43 */       throw new AppException(msg, e);
/*    */     } finally {
/*    */       try {
/* 46 */         if (proc != null)
/* 47 */           proc.close(); 
/* 48 */       } catch (SQLException ex) {
/* 49 */         throw new AppException("", ex);
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\archivesmaintenance\bs\IncreInsuranceBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
