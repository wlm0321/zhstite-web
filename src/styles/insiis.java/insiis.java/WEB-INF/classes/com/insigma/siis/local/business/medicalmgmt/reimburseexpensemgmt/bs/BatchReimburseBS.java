/*    */ package WEB.com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.entity.Kl19;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.entity.Kl22;
/*    */ import java.sql.CallableStatement;
/*    */ import java.sql.Connection;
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
/*    */ public class BatchReimburseBS
/*    */   extends BSSupport
/*    */ {
/*    */   public void doInsertKl19(Kl19 kl19) throws AppException {
/* 26 */     HBSession sess = HBUtil.getHBSession();
/* 27 */     sess.save(kl19);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void doInsertKl22(Kl22 kl22) throws NumberFormatException, AppException {
/* 36 */     HBSession sess = HBUtil.getHBSession();
/* 37 */     Long mxbm = Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_MXBH")));
/* 38 */     kl22.setMxbm(mxbm);
/* 39 */     sess.save(kl22);
/*    */   }
/*    */   public void doCalcAndSave() throws SQLException, AppException {
/* 42 */     Connection conn = HBUtil.getHBSession().connection();
/* 43 */     CallableStatement proc = conn.prepareCall("{ call Sim_Medicare.p_Batchreimburse(?,?)}");
/* 44 */     proc.registerOutParameter(1, 4);
/* 45 */     proc.registerOutParameter(2, 12);
/* 46 */     proc.execute();
/* 47 */     if (proc.getInt(1) < 0) {
/* 48 */       throw new AppException(proc.getString(2));
/*    */     }
/* 50 */     if (proc != null) {
/* 51 */       proc.close();
/*    */     }
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void doDeleteall() throws SQLException, AppException {
/* 60 */     Connection conn = HBUtil.getHBSession().connection();
/* 61 */     CallableStatement proc = conn.prepareCall("{ call Sim_Medicare.p_DelTempInfo(?,?,?)}");
/* 62 */     proc.setLong(1, 0L);
/* 63 */     proc.registerOutParameter(2, 4);
/* 64 */     proc.registerOutParameter(3, 12);
/* 65 */     proc.execute();
/* 66 */     if (proc.getInt(2) == -1) {
/* 67 */       throw new AppException(proc.getString(3));
/*    */     }
/* 69 */     if (proc != null)
/* 70 */       proc.close(); 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\reimburseexpensemgmt\bs\BatchReimburseBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
