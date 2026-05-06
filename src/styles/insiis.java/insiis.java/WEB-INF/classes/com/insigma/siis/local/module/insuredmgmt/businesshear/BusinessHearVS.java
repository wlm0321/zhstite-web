/*    */ package WEB.com.insigma.siis.local.module.insuredmgmt.businesshear;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.odin.framework.sys.print.PrintManager;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.fundcollect.bs.BusinessHearBS;
/*    */ import com.insigma.siis.local.module.insuredmgmt.businesshear.BusinessHearDto;
/*    */ 
/*    */ public class BusinessHearVS extends VSSupport {
/*    */   public Long save(BusinessHearDto dto) throws AppException {
/* 13 */     Long aaz002 = null;
/*    */     try {
/* 15 */       aaz002 = BusinessLogBS.initializeBusLog("A21108", "1");
/* 16 */     } catch (Exception exception) {}
/*    */ 
/*    */ 
/*    */     
/* 20 */     dto.setAaz002(aaz002);
/* 21 */     BusinessHearBS bs = new BusinessHearBS();
/* 22 */     bs.save(dto);
/* 23 */     AuditManager.addAudit(aaz002);
/*    */     
/* 25 */     PrintManager.addBillPrint("JX01019095", "", " aaz002 " + aaz002, true, 1);
/* 26 */     PrintManager.addBillPrint("JX01019096", "", " aaz002 " + aaz002, true, 1);
/*    */     
/* 28 */     return aaz002;
/*    */   }
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {}
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\businesshear\BusinessHearVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
