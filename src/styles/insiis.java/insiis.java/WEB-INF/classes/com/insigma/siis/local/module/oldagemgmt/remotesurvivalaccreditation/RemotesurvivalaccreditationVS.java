/*    */ package WEB.com.insigma.siis.local.module.oldagemgmt.remotesurvivalaccreditation;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*    */ import com.insigma.siis.local.business.oldage.bs.RemotesurvivalaccreditationBS;
/*    */ import com.insigma.siis.local.business.oldage.bs.RemotesurvivalaccreditationDTO;
/*    */ import com.insigma.siis.local.business.oldage.bs.RemotesurvivalaccreditationSaveDTO;
/*    */ import com.insigma.siis.local.module.oldagemgmt.remotesurvivalaccreditation.RemotesurvivalaccreditationFormDTO;
/*    */ import com.insigma.siis.local.util.SysCal;
/*    */ import java.util.List;
/*    */ 
/*    */ public class RemotesurvivalaccreditationVS
/*    */   extends VSSupport {
/*    */   public List<RemotesurvivalaccreditationDTO> findOldageInfo(String aae001, String eae003, String eab009, String eab030) throws AppException {
/* 18 */     return (new RemotesurvivalaccreditationBS()).findOldageInfo(aae001, eae003, eab009, eab030);
/*    */   }
/*    */ 
/*    */   
/*    */   public void save(RemotesurvivalaccreditationFormDTO remotesurvivalaccreditationFormDTO) throws AppException {
/* 23 */     RemotesurvivalaccreditationSaveDTO saveDTO = new RemotesurvivalaccreditationSaveDTO();
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 28 */     Long aaz002 = BusinessLogBS.initializeBusLog("I10017", "2");
/*    */ 
/*    */     
/* 31 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ICA4");
/*    */ 
/*    */     
/* 34 */     SysCal syscal = new SysCal();
/* 35 */     saveDTO.setAaz308(aaz308);
/* 36 */     saveDTO.setAaz002(aaz002);
/* 37 */     saveDTO.setAae002(syscal.getPyym());
/* 38 */     saveDTO.setEae003(remotesurvivalaccreditationFormDTO.getEae003());
/* 39 */     saveDTO.setAae001(remotesurvivalaccreditationFormDTO.getAae001());
/* 40 */     saveDTO.setAae013(remotesurvivalaccreditationFormDTO.getAae013());
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 45 */     RemotesurvivalaccreditationBS remotesurvivalaccreditationBS = new RemotesurvivalaccreditationBS();
/* 46 */     remotesurvivalaccreditationBS.setRemotesurvivalaccreditationSaveDTO(saveDTO);
/*    */ 
/*    */ 
/*    */     
/* 50 */     remotesurvivalaccreditationBS.setItems(remotesurvivalaccreditationFormDTO.getList());
/*    */ 
/*    */ 
/*    */     
/* 54 */     remotesurvivalaccreditationBS.save();
/*    */ 
/*    */     
/* 57 */     AuditManager.addAudit(aaz002);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {
/* 66 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 79 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\remotesurvivalaccreditation\RemotesurvivalaccreditationVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
