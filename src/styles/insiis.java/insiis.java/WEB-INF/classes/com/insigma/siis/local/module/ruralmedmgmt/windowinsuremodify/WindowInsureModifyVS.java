/*    */ package WEB.com.insigma.siis.local.module.ruralmedmgmt.windowinsuremodify;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*    */ import com.insigma.siis.local.business.ruralmedmgmt.bs.RuralMedInsureDTO;
/*    */ import com.insigma.siis.local.business.ruralmedmgmt.bs.RuralMedTypeAlterDTO;
/*    */ import com.insigma.siis.local.business.ruralmedmgmt.bs.WindowInsureModifyEventBS;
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
/*    */ public class WindowInsureModifyVS
/*    */   extends VSSupport
/*    */ {
/*    */   public RuralMedInsureDTO getInsInfo(String aae135, Long aae001) throws AppException {
/* 27 */     WindowInsureModifyEventBS bs = new WindowInsureModifyEventBS();
/* 28 */     return bs.getInsInfo(aae135, aae001);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Long getAaz289(String eaz090, String eae049) throws AppException {
/* 40 */     WindowInsureModifyEventBS bs = new WindowInsureModifyEventBS();
/* 41 */     return bs.getAaz289(eaz090, eae049);
/*    */   }
/*    */   
/*    */   public void save(RuralMedTypeAlterDTO rurmedalertDTO) throws AppException {
/* 45 */     Long aaz002 = BusinessLogBS.initializeBusLog("A20073", "1");
/* 46 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 47 */     eventDto.setAaz002(aaz002);
/* 48 */     eventDto.setAaz309("AC09");
/* 49 */     Long aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 50 */     rurmedalertDTO.setAaz308(aaz308);
/* 51 */     WindowInsureModifyEventBS bs = new WindowInsureModifyEventBS();
/* 52 */     bs.setRurmedalertDTO(rurmedalertDTO);
/* 53 */     bs.save();
/* 54 */     AuditManager.addAudit(aaz002);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit(Long businessID) throws AppException {
/* 61 */     BusinessLogBS.eventAudit(businessID, (IEventAudit)new Object(this));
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
/* 74 */     BusinessLogBS.auditBusLog(businessID, "1", "1");
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\ruralmedmgmt\windowinsuremodify\WindowInsureModifyVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
