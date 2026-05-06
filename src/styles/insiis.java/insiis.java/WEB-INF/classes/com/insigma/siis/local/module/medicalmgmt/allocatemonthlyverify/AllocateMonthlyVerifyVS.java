/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.allocatemonthlyverify;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.bs.AllocateMonthlyDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.bs.AllocateMonthlyVerifyBS;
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
/*    */ public class AllocateMonthlyVerifyVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<?> query(AllocateMonthlyDTO amdto) throws AppException {
/* 22 */     AllocateMonthlyVerifyBS amvbs = new AllocateMonthlyVerifyBS();
/* 23 */     return amvbs.query(amdto);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public AllocateMonthlyDTO queryItem(AllocateMonthlyDTO amdto) {
/* 31 */     return (new AllocateMonthlyVerifyBS()).queryItem(amdto);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(AllocateMonthlyDTO amdto) throws Exception {
/* 39 */     AllocateMonthlyVerifyBS amvbs = new AllocateMonthlyVerifyBS();
/* 40 */     if (amdto.getFlag().equals("1")) {
/* 41 */       amvbs.save(amdto);
/*    */     }
/*    */     
/* 44 */     if (amdto.getFlag().equals("2")) {
/* 45 */       amvbs.saveNoPass(amdto);
/*    */     }
/* 47 */     if (amdto.getFlag().equals("3"))
/* 48 */       amvbs.saveToAll(amdto); 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\allocatemonthlyverify\AllocateMonthlyVerifyVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
