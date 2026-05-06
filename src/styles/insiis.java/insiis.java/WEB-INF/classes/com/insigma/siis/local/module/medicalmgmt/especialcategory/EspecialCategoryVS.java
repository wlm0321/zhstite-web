/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.especialcategory;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.medicalmgmt.diseasecatalogmgmt.bs.DiseaseCategoryDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.diseasecatalogmgmt.bs.DiseaseCategoryMgmtEventBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalmaintainmgmt.bs.EspecialCategoryBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalmaintainmgmt.bs.EspecialCategoryDTO;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class EspecialCategoryVS
/*    */   extends VSSupport
/*    */ {
/*    */   public EspecialCategoryDTO getInfo(EspecialCategoryDTO eDTO) throws AppException {
/* 17 */     return (new EspecialCategoryBS()).getInfo(eDTO);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(EspecialCategoryDTO ecDTO) throws AppException {
/* 25 */     EspecialCategoryBS ecBS = new EspecialCategoryBS();
/* 26 */     ecBS.save(ecDTO);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public DiseaseCategoryDTO getIme(String ekz021) throws AppException {
/* 36 */     return (new DiseaseCategoryMgmtEventBS()).getIme(ekz021);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\especialcategory\EspecialCategoryVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
