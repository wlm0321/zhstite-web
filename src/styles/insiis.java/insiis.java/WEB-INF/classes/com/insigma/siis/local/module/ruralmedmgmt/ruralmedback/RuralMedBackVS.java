/*    */ package WEB.com.insigma.siis.local.module.ruralmedmgmt.ruralmedback;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.odin.framework.sys.print.PrintManager;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*    */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*    */ import com.insigma.siis.local.business.ruralmedmgmt.bs.RuralMedBackBS;
/*    */ import com.insigma.siis.local.business.ruralmedmgmt.bs.RuralMedBackDTO;
/*    */ import com.insigma.siis.local.business.ruralmedmgmt.bs.RuralMedBackEventBS;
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
/*    */ public class RuralMedBackVS
/*    */   extends VSSupport
/*    */ {
/*    */   public RuralMedInsureDTO getVillageInfo(Long aac001, Long aae001) throws AppException {
/* 29 */     RuralMedBackBS bs = new RuralMedBackBS();
/* 30 */     return bs.getVillageInfo(aac001, aae001);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public RuralMedBackDTO getRuralMedInfo(Long aac001, Long aae001) throws AppException {
/* 40 */     RuralMedBackBS bs = new RuralMedBackBS();
/* 41 */     return bs.getRuralMedInfo(aac001, aae001);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Long save(RuralMedBackDTO backDTO) throws AppException {
/* 51 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 52 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 53 */     logDto.setAaa121("A20034");
/*    */     
/* 55 */     Long businessID = BusinessLogBS.initializeBusLog("A20034", "1");
/* 56 */     eventDto.setAaz002(businessID);
/* 57 */     eventDto.setAaz309("AC48");
/*    */     
/* 59 */     Long aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 60 */     RuralMedBackEventBS bs = new RuralMedBackEventBS();
/* 61 */     bs.setRuralmedbackDTO(backDTO);
/* 62 */     bs.getRuralmedbackDTO().setAaz308(aaz308);
/* 63 */     bs.save();
/* 64 */     AuditManager.addAudit(businessID);
/* 65 */     PrintManager.addBillPrint("YW01010025", "", "sno " + businessID, true, 1);
/* 66 */     return businessID;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit(Long businessID) throws AppException {
/* 74 */     BusinessLogBS.eventAudit(businessID, (IEventAudit)new Object(this));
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
/* 87 */     BusinessLogBS.auditBusLog(businessID, "1", "1");
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\ruralmedmgmt\ruralmedback\RuralMedBackVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
