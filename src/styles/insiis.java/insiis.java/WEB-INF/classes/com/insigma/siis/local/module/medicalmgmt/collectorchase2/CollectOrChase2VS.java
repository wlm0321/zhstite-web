/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.collectorchase2;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.CollectOrChaseDTO;
/*    */ import com.insigma.siis.local.module.medicalmgmt.collectorchase2.CollectOrChase2BS;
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
/*    */ public class CollectOrChase2VS
/*    */   extends VSSupport
/*    */ {
/*    */   public void save(CollectOrChaseDTO ccdto) throws AppException {
/* 27 */     CollectOrChase2BS ccbs = new CollectOrChase2BS();
/* 28 */     Long aaz002 = BusinessLogBS.initializeBusLog(ccdto.getAaa121(), "2");
/* 29 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "KC59");
/* 30 */     ccdto.setAaz002(aaz002);
/* 31 */     ccdto.setAaz308(aaz308);
/* 32 */     if (ccdto.getAaz328().longValue() > 0L) {
/* 33 */       ccbs.delete(ccdto);
/*    */     }
/* 35 */     (new CollectOrChase2BS()).save(ccdto);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\collectorchase2\CollectOrChase2VS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
