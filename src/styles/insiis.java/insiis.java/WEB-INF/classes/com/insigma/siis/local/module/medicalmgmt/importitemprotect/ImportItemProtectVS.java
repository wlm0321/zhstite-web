/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.importitemprotect;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.bs.CatalogDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.bs.ImportItemProtectBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.bs.PaymentItemMgmtDTO;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ImportItemProtectVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<?> startQuery(PaymentItemMgmtDTO pimdto) {
/* 21 */     ImportItemProtectBS iipbs = new ImportItemProtectBS();
/* 22 */     return iipbs.startQuery();
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public CatalogDTO queryCatalog(CatalogDTO cdto) throws AppException {
/* 31 */     ImportItemProtectBS iipbs = new ImportItemProtectBS();
/* 32 */     return iipbs.queryCatalog(cdto);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void updateCatalog(CatalogDTO cdto) throws AppException {
/* 40 */     ImportItemProtectBS iipbs = new ImportItemProtectBS();
/* 41 */     iipbs.updateCatalog(cdto);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\importitemprotect\ImportItemProtectVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
