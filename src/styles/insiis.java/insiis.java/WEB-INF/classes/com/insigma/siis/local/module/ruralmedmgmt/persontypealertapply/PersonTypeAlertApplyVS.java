/*    */ package WEB.com.insigma.siis.local.module.ruralmedmgmt.persontypealertapply;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*    */ import com.insigma.siis.local.business.ruralmedmgmt.bs.PersonTypeAlertApplyEventBS;
/*    */ import com.insigma.siis.local.business.ruralmedmgmt.bs.PoliceDataMaintainBS;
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
/*    */ public class PersonTypeAlertApplyVS
/*    */   extends VSSupport
/*    */ {
/*    */   public RuralMedInsureDTO getPoliceData(String aae135, Long aae001) throws AppException {
/* 25 */     PoliceDataMaintainBS bs = new PoliceDataMaintainBS();
/* 26 */     RuralMedInsureDTO dto = bs.getPoliceData(aae135, aae001);
/* 27 */     return dto;
/*    */   }
/*    */   
/*    */   public void save(RuralMedInsureDTO rurmedDTO) throws AppException {
/* 31 */     Long businessID = BusinessLogBS.initializeBusLog("A20066", "1");
/* 32 */     PersonTypeAlertApplyEventBS bs = new PersonTypeAlertApplyEventBS();
/* 33 */     rurmedDTO.setBusinessID(businessID);
/* 34 */     bs.setRurmedDTO(rurmedDTO);
/* 35 */     bs.save();
/* 36 */     AuditManager.addAudit(businessID);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit(Long businessID) throws AppException {
/* 42 */     BusinessLogBS.eventAudit(businessID, (IEventAudit)new Object(this));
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
/* 55 */     BusinessLogBS.auditBusLog(businessID, "1", "1");
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\ruralmedmgmt\persontypealertapply\PersonTypeAlertApplyVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
