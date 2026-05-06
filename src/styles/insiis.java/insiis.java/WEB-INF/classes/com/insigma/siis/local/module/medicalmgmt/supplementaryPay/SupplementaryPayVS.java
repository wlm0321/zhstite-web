/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.supplementaryPay;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.module.medicalmgmt.supplementaryPay.SupplementaryPayBS;
/*    */ import com.insigma.siis.local.module.medicalmgmt.supplementaryPay.SupplementaryPayDTO;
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
/*    */ public class SupplementaryPayVS
/*    */   extends VSSupport
/*    */ {
/*    */   public SupplementaryPayDTO getCardInfo(Long aac001, String eaz050) throws AppException {
/* 25 */     return (new SupplementaryPayBS()).getCardInfo(aac001, eaz050);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(SupplementaryPayDTO ccdto) throws AppException {
/* 35 */     SupplementaryPayBS ccbs = new SupplementaryPayBS();
/* 36 */     Long aaz002 = BusinessLogBS.initializeBusLog(ccdto.getAaa121(), "2");
/* 37 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "KC50");
/* 38 */     ccdto.setAaz002(aaz002);
/* 39 */     ccdto.setAaz308(aaz308);
/* 40 */     if (ccdto.getAaz328().longValue() > 0L) {
/* 41 */       ccbs.delete(ccdto);
/*    */     }
/* 43 */     (new SupplementaryPayBS()).save(ccdto);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\supplementaryPay\SupplementaryPayVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
