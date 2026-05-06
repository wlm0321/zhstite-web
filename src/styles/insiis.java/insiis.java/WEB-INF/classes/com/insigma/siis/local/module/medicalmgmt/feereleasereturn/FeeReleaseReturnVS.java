/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.feereleasereturn;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.odin.framework.sys.print.PrintManager;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.bs.FeeReleaseReturnBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.bs.FeeReleaseReturnDTO;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class FeeReleaseReturnVS
/*    */   extends VSSupport
/*    */ {
/*    */   public FeeReleaseReturnDTO getInfo(Long aac001) throws AppException {
/* 24 */     FeeReleaseReturnBS bs = new FeeReleaseReturnBS();
/* 25 */     return bs.getInfo(aac001);
/*    */   }
/*    */   
/*    */   public Long save(FeeReleaseReturnDTO dto) throws AppException {
/* 29 */     Long aaz002 = BusinessLogBS.initializeBusLog("K10003", "2");
/* 30 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "KCIE");
/* 31 */     dto.setAaz002(aaz002);
/* 32 */     dto.setAaz308(aaz308);
/* 33 */     FeeReleaseReturnBS bs = new FeeReleaseReturnBS();
/* 34 */     bs.setReturndto(dto);
/* 35 */     bs.save();
/* 36 */     AuditManager.addAudit(aaz002);
/* 37 */     PrintManager.addBillPrint("JX03010034", "", "sno " + aaz002, true, 1);
/* 38 */     return aaz002;
/*    */   }
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {
/* 42 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 53 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\feereleasereturn\FeeReleaseReturnVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
