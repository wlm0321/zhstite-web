/*    */ package WEB.com.insigma.siis.local.module.fundcollection.complementarymedicine;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.fundcollect.bs.ComplementaryMedicineBS;
/*    */ import com.insigma.siis.local.module.fundcollection.complementarymedicine.Abe7Dto;
/*    */ import java.util.List;
/*    */ 
/*    */ public class ComplementaryMedicineVS
/*    */   extends VSSupport
/*    */ {
/*    */   public Double getEaa023(Long aae002) throws AppException {
/* 14 */     return (new ComplementaryMedicineBS()).getEaa023(aae002);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void createAbe7Info(Long aae002) throws AppException {
/* 21 */     (new ComplementaryMedicineBS()).createAbe7Info(aae002);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean checkAbe7(Long aae002) throws AppException {
/* 31 */     return (new ComplementaryMedicineBS()).checkAbe7(aae002);
/*    */   }
/*    */   
/*    */   public List<Abe7Dto> queryAbe7(Long aae002) throws AppException {
/* 35 */     return (new ComplementaryMedicineBS()).queryAbe7(aae002);
/*    */   }
/*    */   
/*    */   public Long save(List<Abe7Dto> lists) throws AppException {
/* 39 */     Long aaz002 = null;
/*    */     try {
/* 41 */       aaz002 = BusinessLogBS.initializeBusLog("A10020", "1");
/* 42 */       Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ABE7");
/* 43 */     } catch (Exception exception) {}
/*    */ 
/*    */ 
/*    */     
/* 47 */     ComplementaryMedicineBS bs = new ComplementaryMedicineBS();
/*    */     
/* 49 */     bs.save(lists);
/*    */ 
/*    */     
/* 52 */     return Long.valueOf(0L);
/*    */   }
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {}
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\fundcollection\complementarymedicine\ComplementaryMedicineVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
