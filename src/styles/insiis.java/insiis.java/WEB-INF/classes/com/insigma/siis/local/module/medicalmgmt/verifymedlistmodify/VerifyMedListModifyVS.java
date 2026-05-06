/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.verifymedlistmodify;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.bs.CatalogDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.bs.VerifyMedListModifyBS;
/*    */ 
/*    */ public class VerifyMedListModifyVS
/*    */   extends VSSupport {
/*    */   public void saveToDate(CatalogDTO cdto) throws AppException {
/* 11 */     if ("1".equals(cdto.getSaveno())) {
/* 12 */       (new VerifyMedListModifyBS()).saveNO(cdto);
/*    */     } else {
/* 14 */       (new VerifyMedListModifyBS()).saveToDate(cdto);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\verifymedlistmodify\VerifyMedListModifyVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
