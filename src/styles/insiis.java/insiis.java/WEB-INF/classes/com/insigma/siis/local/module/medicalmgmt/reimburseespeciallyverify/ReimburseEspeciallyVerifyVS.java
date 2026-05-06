/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.reimburseespeciallyverify;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.bs.ReimburseEspeciallyDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.bs.ReimburseEspeciallyVerifyBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.entity.Kfz2;
/*    */ import java.sql.SQLException;
/*    */ import java.util.List;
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
/*    */ public class ReimburseEspeciallyVerifyVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<?> query(ReimburseEspeciallyDTO redto) throws AppException {
/* 24 */     ReimburseEspeciallyVerifyBS revbs = new ReimburseEspeciallyVerifyBS();
/* 25 */     return revbs.query(redto);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Kfz2 save(ReimburseEspeciallyDTO redto) throws AppException, SQLException {
/* 34 */     ReimburseEspeciallyVerifyBS revbs = new ReimburseEspeciallyVerifyBS();
/* 35 */     Kfz2 kfz2 = null;
/* 36 */     if (redto.getFlag().equals("2")) {
/* 37 */       revbs.unsave(redto);
/*    */     } else {
/* 39 */       kfz2 = revbs.save(redto);
/*    */     } 
/* 41 */     return kfz2;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\reimburseespeciallyverify\ReimburseEspeciallyVerifyVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
