/*    */ package WEB.com.insigma.siis.local.module.dependantmgmt.archivesalter;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.benefitpay.bs.ArchivesAlterDTO;
/*    */ import com.insigma.siis.local.business.benefitpay.bs.ArchivesAlterDetailDTO;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*    */ import com.insigma.siis.local.business.dependant.bs.DependantArchivesAlterDTO;
/*    */ import com.insigma.siis.local.business.dependant.bs.DependantArchivesAlterEventBS;
/*    */ import com.insigma.siis.local.util.SysCal;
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
/*    */ public class ArchivesAlterVS
/*    */   extends VSSupport
/*    */ {
/*    */   public DependantArchivesAlterDTO retrieveDependantArchive(Long aac001) throws AppException {
/* 28 */     return (new DependantArchivesAlterEventBS()).retrieveDependantArchive(aac001);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(DependantArchivesAlterDTO oldAgeArchivesAlterDTO) throws AppException {
/* 36 */     ArchivesAlterDTO newArchivesAlterDTO = new ArchivesAlterDTO();
/* 37 */     Long aaz002 = BusinessLogBS.initializeBusLog("I20005", "2");
/* 38 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD3");
/* 39 */     Long aae002 = (new SysCal()).getPyym();
/* 40 */     newArchivesAlterDTO.setAaz002(aaz002);
/* 41 */     newArchivesAlterDTO.setAaz308(aaz308);
/* 42 */     newArchivesAlterDTO.setAae002(aae002);
/* 43 */     newArchivesAlterDTO.setAac001(oldAgeArchivesAlterDTO.getAac001());
/*    */     
/* 45 */     DependantArchivesAlterEventBS dependantAgeArchivesAlterEventBS = new DependantArchivesAlterEventBS();
/* 46 */     oldAgeArchivesAlterDTO.setAaz308(aaz308);
/* 47 */     dependantAgeArchivesAlterEventBS.setOldAgeArchivesAlterDTO(oldAgeArchivesAlterDTO);
/* 48 */     newArchivesAlterDTO.setAaz159(dependantAgeArchivesAlterEventBS.retriveAaz159());
/* 49 */     dependantAgeArchivesAlterEventBS.setArchivesAlterDTO(newArchivesAlterDTO);
/* 50 */     List<ArchivesAlterDetailDTO> ac60Items = dependantAgeArchivesAlterEventBS.compare();
/* 51 */     dependantAgeArchivesAlterEventBS.setItems(ac60Items);
/* 52 */     dependantAgeArchivesAlterEventBS.save();
/* 53 */     AuditManager.addAudit(aaz002);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {
/* 61 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 74 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\dependantmgmt\archivesalter\ArchivesAlterVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
