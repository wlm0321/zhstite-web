/*    */ package WEB.com.insigma.siis.local.module.ruralmedmgmt.ruralmedinsureadd;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*    */ import com.insigma.siis.local.business.ruralmedmgmt.bs.PoliceDataMaintainBS;
/*    */ import com.insigma.siis.local.business.ruralmedmgmt.bs.RuralMedInsureAddDTO;
/*    */ import com.insigma.siis.local.business.ruralmedmgmt.bs.RuralMedInsureAddEventBS;
/*    */ import com.insigma.siis.local.business.ruralmedmgmt.bs.RuralMedInsureAlterBS;
/*    */ import com.insigma.siis.local.business.ruralmedmgmt.bs.RuralMedInsureDTO;
/*    */ import java.util.List;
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
/*    */ public class RuralMedInsureAddVS
/*    */   extends VSSupport
/*    */ {
/*    */   public RuralMedInsureDTO getPoliceData(String aae135, Long aae001) throws AppException {
/* 30 */     PoliceDataMaintainBS bs = new PoliceDataMaintainBS();
/* 31 */     return bs.getPoliceData(aae135, aae001);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public List<RuralMedInsureDTO> getRuralMedInsureInfo(Long aae001, String eaz088) throws AppException {
/* 41 */     RuralMedInsureAlterBS bs = new RuralMedInsureAlterBS();
/* 42 */     return bs.getRuralMedInsureInfo(aae001, eaz088);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(RuralMedInsureAddDTO rmInsAddDTO) throws AppException {
/* 51 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 52 */     Long businessID = BusinessLogBS.initializeBusLog("A20056", "1");
/* 53 */     eventDto.setAaz002(businessID);
/* 54 */     eventDto.setAaz309("AC07");
/* 55 */     Long aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 56 */     RuralMedInsureAddEventBS bs = new RuralMedInsureAddEventBS();
/* 57 */     rmInsAddDTO.setAaz308(aaz308);
/* 58 */     bs.setRmInsAddDTO(rmInsAddDTO);
/* 59 */     bs.save();
/* 60 */     AuditManager.addAudit(businessID);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit(Long businessID) throws AppException {
/* 67 */     BusinessLogBS.eventAudit(businessID, (IEventAudit)new Object(this));
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 76 */     BusinessLogBS.auditBusLog(businessID, "1", "1");
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\ruralmedmgmt\ruralmedinsureadd\RuralMedInsureAddVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
