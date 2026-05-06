/*    */ package WEB.com.insigma.siis.local.module.ruralmedmgmt.ruralmedtypealter;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*    */ import com.insigma.siis.local.business.ruralmedmgmt.bs.RuralMedInsureDTO;
/*    */ import com.insigma.siis.local.business.ruralmedmgmt.bs.RuralMedTypeAlterBS;
/*    */ import com.insigma.siis.local.business.ruralmedmgmt.bs.RuralMedTypeAlterDTO;
/*    */ import com.insigma.siis.local.business.ruralmedmgmt.bs.RuralMedTypeAlterEventBS;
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
/*    */ public class RuralMedTypeAlterVS
/*    */   extends VSSupport
/*    */ {
/*    */   public RuralMedInsureDTO getRuralMedInfo(Long aac001, Long aae001) throws AppException {
/* 27 */     RuralMedTypeAlterBS bs = new RuralMedTypeAlterBS();
/* 28 */     return bs.getRuralMedInfo(aac001, aae001);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(RuralMedTypeAlterDTO rmtypealterDTO) throws AppException {
/* 37 */     Long businessID = null;
/* 38 */     businessID = BusinessLogBS.initializeBusLog("A20042", "1");
/* 39 */     BusinessEventDTO eventDTO = new BusinessEventDTO();
/* 40 */     eventDTO.setAaz002(businessID);
/* 41 */     eventDTO.setAaz309("AC49");
/*    */     
/* 43 */     Long aaz308 = BusinessLogBS.initializeBusEvent(eventDTO);
/* 44 */     rmtypealterDTO.setAaz308(aaz308);
/* 45 */     RuralMedTypeAlterEventBS bs = new RuralMedTypeAlterEventBS();
/* 46 */     bs.setRmtypealterDTO(rmtypealterDTO);
/* 47 */     bs.save();
/* 48 */     AuditManager.addAudit(businessID);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit(Long businessID) throws AppException {
/* 54 */     BusinessLogBS.eventAudit(businessID, (IEventAudit)new Object(this));
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 64 */     BusinessLogBS.auditBusLog(businessID, "1", "1");
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\ruralmedmgmt\ruralmedtypealter\RuralMedTypeAlterVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
