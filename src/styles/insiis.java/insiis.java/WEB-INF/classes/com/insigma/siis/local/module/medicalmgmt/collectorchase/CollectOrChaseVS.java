/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.collectorchase;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.CollectOrChaseBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.CollectOrChaseDTO;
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
/*    */ 
/*    */ 
/*    */ public class CollectOrChaseVS
/*    */   extends VSSupport
/*    */ {
/*    */   public CollectOrChaseDTO getCardInfo(Long aac001, String eaz050) throws AppException {
/* 27 */     return (new CollectOrChaseBS()).getCardInfo(aac001, eaz050);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(CollectOrChaseDTO ccdto) throws AppException {
/* 37 */     CollectOrChaseBS ccbs = new CollectOrChaseBS();
/* 38 */     Long aaz002 = BusinessLogBS.initializeBusLog(ccdto.getAaa121(), "2");
/* 39 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "KC50");
/* 40 */     ccdto.setAaz002(aaz002);
/* 41 */     ccdto.setAaz308(aaz308);
/* 42 */     if (ccdto.getAaz328().longValue() > 0L) {
/* 43 */       ccbs.delete(ccdto);
/*    */     }
/* 45 */     (new CollectOrChaseBS()).save(ccdto);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\collectorchase\CollectOrChaseVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
