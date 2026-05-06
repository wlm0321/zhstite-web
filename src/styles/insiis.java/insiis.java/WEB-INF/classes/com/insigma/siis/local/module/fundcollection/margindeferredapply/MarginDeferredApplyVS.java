/*    */ package WEB.com.insigma.siis.local.module.fundcollection.margindeferredapply;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.print.PrintManager;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.fundcollect.bs.MarginDeferredApplyBS;
/*    */ import com.insigma.siis.local.business.fundcollect.bs.MarginDeferredApplyDTO;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class MarginDeferredApplyVS
/*    */   extends VSSupport
/*    */ {
/*    */   public MarginDeferredApplyDTO getMargin(Long aac001) throws AppException {
/* 16 */     MarginDeferredApplyBS bs = new MarginDeferredApplyBS();
/* 17 */     return bs.getMargin(aac001);
/*    */   }
/*    */   
/*    */   public void save(MarginDeferredApplyDTO dto) throws AppException {
/* 21 */     Long aaz002 = BusinessLogBS.initializeBusLog("A21023", "1");
/* 22 */     dto.setAaz002(aaz002);
/* 23 */     dto.setAaa121("A21023");
/* 24 */     MarginDeferredApplyBS bs = new MarginDeferredApplyBS();
/* 25 */     bs.save(dto);
/* 26 */     PrintManager.addBillPrint("JX01010027", "", "aac001 " + dto.getAac001(), true, 1);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\fundcollection\margindeferredapply\MarginDeferredApplyVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
