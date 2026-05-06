/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.allocateyearlyverify;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.bs.AllocateYearlyVerifyBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.bs.ReimburseEspeciallyDTO;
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
/*    */ 
/*    */ 
/*    */ public class AllocateYearlyVerifyVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<?> query(ReimburseEspeciallyDTO redto) throws AppException {
/* 24 */     AllocateYearlyVerifyBS ayvbs = new AllocateYearlyVerifyBS();
/* 25 */     return ayvbs.query(redto);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(ReimburseEspeciallyDTO redto) throws Exception {
/* 34 */     AllocateYearlyVerifyBS ayvbs = new AllocateYearlyVerifyBS();
/* 35 */     if (redto.getFlag().equals("1")) {
/* 36 */       ayvbs.save(redto);
/*    */     } else {
/* 38 */       ayvbs.unsave(redto);
/*    */     } 
/*    */   }
/*    */   
/*    */   public List<?> allocateYearlyList(ReimburseEspeciallyDTO redto) throws AppException {
/* 43 */     AllocateYearlyVerifyBS ambs = new AllocateYearlyVerifyBS();
/* 44 */     return ambs.allocateYearlyList(redto);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\allocateyearlyverify\AllocateYearlyVerifyVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
