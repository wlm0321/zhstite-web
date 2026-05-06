/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.especialdiseasemgmt;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.medicalmgmt.diseasecatalogmgmt.bs.EspDiseaseCatalogDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.diseasecatalogmgmt.bs.EspecialDiseaseMgmtEventBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.diseasecatalogmgmt.bs.ItemListDTO;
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
/*    */ 
/*    */ public class EspecialDiseaseMgmtVS
/*    */   extends VSSupport
/*    */ {
/*    */   public ItemListDTO getInfo(EspDiseaseCatalogDTO edcDTO) throws AppException {
/* 25 */     return (new EspecialDiseaseMgmtEventBS()).getInfo(edcDTO);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public ItemListDTO queryInfo(EspDiseaseCatalogDTO edcDTO) throws AppException {
/* 35 */     return (new EspecialDiseaseMgmtEventBS()).queryInfo(edcDTO);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(ItemListDTO ilDTO) throws AppException {
/* 44 */     EspecialDiseaseMgmtEventBS bs = new EspecialDiseaseMgmtEventBS();
/* 45 */     bs.save(ilDTO);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\especialdiseasemgmt\EspecialDiseaseMgmtVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
