/*    */ package WEB.com.insigma.siis.local.module.ruralmedmgmt.ruralmedaccountpay;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.odin.framework.sys.print.PrintManager;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*    */ import com.insigma.siis.local.business.ruralmedmgmt.bs.RuralMedAccountPayEventBS;
/*    */ import com.insigma.siis.local.business.ruralmedmgmt.bs.RuralMedBackDTO;
/*    */ import com.insigma.siis.local.business.ruralmedmgmt.bs.RuralMedInsureDTO;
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
/*    */ public class RuralMedAccountPayVS
/*    */   extends VSSupport
/*    */ {
/*    */   public RuralMedInsureDTO getInsinfo(Long aac001, Long aae001) throws AppException {
/* 26 */     RuralMedAccountPayEventBS bs = new RuralMedAccountPayEventBS();
/* 27 */     return bs.getInsinfo(aac001, aae001);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Long save(RuralMedBackDTO ruralmedbackDTO) throws AppException {
/* 36 */     Long businessID = BusinessLogBS.initializeBusLog("A20068", "1");
/* 37 */     ruralmedbackDTO.setAaz002(businessID);
/* 38 */     RuralMedAccountPayEventBS bs = new RuralMedAccountPayEventBS();
/* 39 */     bs.setRuralmedbackDTO(ruralmedbackDTO);
/* 40 */     bs.save();
/* 41 */     AuditManager.addAudit(businessID);
/* 42 */     PrintManager.addBillPrint("YW01010025", "", "sno " + businessID, true, 1);
/* 43 */     return businessID;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit(Long businessID) throws AppException {
/* 50 */     BusinessLogBS.eventAudit(businessID, (IEventAudit)new Object(this));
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
/* 63 */     BusinessLogBS.auditBusLog(businessID, "1", "1");
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\ruralmedmgmt\ruralmedaccountpay\RuralMedAccountPayVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
