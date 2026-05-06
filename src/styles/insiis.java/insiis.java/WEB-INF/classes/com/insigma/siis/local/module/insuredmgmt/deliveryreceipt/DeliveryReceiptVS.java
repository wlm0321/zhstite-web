/*    */ package WEB.com.insigma.siis.local.module.insuredmgmt.deliveryreceipt;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.odin.framework.sys.print.PrintManager;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.fundcollect.bs.DeliveryReceiptBS;
/*    */ import com.insigma.siis.local.module.insuredmgmt.deliveryreceipt.DeliveryReceiptDto;
/*    */ 
/*    */ public class DeliveryReceiptVS
/*    */   extends VSSupport
/*    */ {
/*    */   public Long save(DeliveryReceiptDto dto) throws AppException {
/* 15 */     Long aaz002 = null;
/*    */     try {
/* 17 */       aaz002 = BusinessLogBS.initializeBusLog("A21109", "1");
/* 18 */     } catch (Exception exception) {}
/*    */ 
/*    */ 
/*    */     
/* 22 */     dto.setAaz002(aaz002);
/* 23 */     DeliveryReceiptBS bs = new DeliveryReceiptBS();
/* 24 */     bs.save(dto);
/* 25 */     AuditManager.addAudit(aaz002);
/* 26 */     PrintManager.addBillPrint("JX01011002", "", " aaz002 " + aaz002, true, 1);
/* 27 */     return aaz002;
/*    */   }
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {}
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\deliveryreceipt\DeliveryReceiptVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
