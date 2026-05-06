/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.especialheadcategory;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalmaintainmgmt.bs.EspecialHeadCategoryBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalmaintainmgmt.bs.EspecialHeadCategoryDTO;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class EspecialHeadCategoryVS
/*    */   extends VSSupport
/*    */ {
/*    */   public EspecialHeadCategoryDTO query(EspecialHeadCategoryDTO ehDTO) throws AppException {
/* 20 */     return (new EspecialHeadCategoryBS()).query(ehDTO);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(EspecialHeadCategoryDTO ehcDTO) throws AppException {
/* 28 */     EspecialHeadCategoryBS ehcBS = new EspecialHeadCategoryBS();
/* 29 */     ehcBS.save(ehcDTO);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\especialheadcategory\EspecialHeadCategoryVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
