/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.verifymedlist;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.bs.CatalogDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.bs.VerifyMedListBS;
/*    */ import java.util.List;
/*    */ 
/*    */ public class VerifyMedListVS
/*    */   extends VSSupport
/*    */ {
/*    */   private Long aaz002;
/*    */   private Long aaz308;
/*    */   
/*    */   public List<?> queryList(CatalogDTO cdto) throws AppException {
/* 16 */     VerifyMedListBS vmlbs = new VerifyMedListBS();
/* 17 */     return vmlbs.queryList(cdto);
/*    */   }
/*    */   public void save(CatalogDTO cdto) throws AppException {
/* 20 */     VerifyMedListBS vmlbs = new VerifyMedListBS();
/*    */     
/* 22 */     if (cdto.getFlag().equals("-1")) {
/* 23 */       vmlbs.verifyLost(cdto);
/*    */     }
/* 25 */     if (cdto.getFlag().equals("1"))
/*    */     {
/*    */       
/* 28 */       vmlbs.pass(cdto);
/*    */     }
/* 30 */     if (cdto.getFlag().equals("0"))
/*    */     {
/*    */       
/* 33 */       vmlbs.updatetime(cdto);
/*    */     }
/*    */   }
/*    */   
/*    */   public void saveToAll(CatalogDTO cdto) throws AppException {
/* 38 */     VerifyMedListBS vmlbs = new VerifyMedListBS();
/* 39 */     vmlbs.saveToAll(cdto);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\verifymedlist\VerifyMedListVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
