/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.allocatemonthlydrgsverify;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.module.medicalmgmt.allocatemonthlydrgsverify.AllocateMonthlyDrgsDTO;
/*    */ import com.insigma.siis.local.module.medicalmgmt.allocatemonthlydrgsverify.AllocateMonthlyDrgsVerifyBS;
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
/*    */ public class AllocateMonthlyDrgsVerifyVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<?> query(AllocateMonthlyDrgsDTO amdto) throws AppException {
/* 22 */     AllocateMonthlyDrgsVerifyBS amvbs = new AllocateMonthlyDrgsVerifyBS();
/* 23 */     return amvbs.query(amdto);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public AllocateMonthlyDrgsDTO queryItem(AllocateMonthlyDrgsDTO amdto) {
/* 31 */     return (new AllocateMonthlyDrgsVerifyBS()).queryItem(amdto);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(AllocateMonthlyDrgsDTO amdto) throws Exception {
/* 39 */     AllocateMonthlyDrgsVerifyBS amvbs = new AllocateMonthlyDrgsVerifyBS();
/* 40 */     if (amdto.getFlag().equals("1")) {
/* 41 */       amvbs.save(amdto);
/*    */     }
/* 43 */     if (amdto.getFlag().equals("2")) {
/* 44 */       amvbs.saveNoPass(amdto);
/*    */     }
/* 46 */     if (amdto.getFlag().equals("3"))
/* 47 */       amvbs.saveToAll(amdto); 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\allocatemonthlydrgsverify\AllocateMonthlyDrgsVerifyVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
