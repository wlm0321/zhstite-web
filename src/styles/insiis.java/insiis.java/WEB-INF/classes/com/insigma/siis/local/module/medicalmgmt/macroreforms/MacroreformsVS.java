/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.macroreforms;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.medicalmgmt.diseasecatalogmgmt.bs.DiseaseCategoryDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.bs.PaymentItemMgmtEventBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.bs.OrgInstitusectionDTO;
/*    */ import com.insigma.siis.local.module.medicalmgmt.macroreforms.MacroreformsDTO;
/*    */ import com.insigma.siis.local.module.medicalmgmt.macroreforms.MacroreformsEventBS;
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
/*    */ public class MacroreformsVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<MacroreformsDTO> query(OrgInstitusectionDTO oiDTO) throws AppException {
/* 27 */     return (new MacroreformsEventBS()).query(oiDTO);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Object save(MacroreformsDTO pimDTO) throws AppException {
/* 36 */     MacroreformsEventBS bs = new MacroreformsEventBS();
/*    */     
/* 38 */     Object object = bs.save(pimDTO);
/*    */     
/* 40 */     return object;
/*    */   }
/*    */   public DiseaseCategoryDTO getIme(String aka110) throws AppException {
/* 43 */     return (new PaymentItemMgmtEventBS()).getIme(aka110);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\macroreforms\MacroreformsVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
