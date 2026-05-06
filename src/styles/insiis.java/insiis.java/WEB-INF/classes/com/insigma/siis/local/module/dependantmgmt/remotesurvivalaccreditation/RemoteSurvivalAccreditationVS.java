/*    */ package WEB.com.insigma.siis.local.module.dependantmgmt.remotesurvivalaccreditation;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.odin.framework.sys.print.PrintManager;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*    */ import com.insigma.siis.local.business.dependant.bs.RemotesurvivalaccreditationBS;
/*    */ import com.insigma.siis.local.business.dependant.bs.RemotesurvivalaccreditationDTO;
/*    */ import com.insigma.siis.local.business.dependant.bs.RemotesurvivalaccreditationSaveDTO;
/*    */ import com.insigma.siis.local.module.dependantmgmt.remotesurvivalaccreditation.RemoteSurvivalAccreditationFormDTO;
/*    */ import com.insigma.siis.local.util.SysCal;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ public class RemoteSurvivalAccreditationVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<RemotesurvivalaccreditationDTO> findOldageInfo(Long aaz001, String flag) throws AppException {
/* 21 */     return (new RemotesurvivalaccreditationBS()).findOldageInfo(aaz001, flag);
/*    */   }
/*    */   
/*    */   public Long save(RemoteSurvivalAccreditationFormDTO remotesurvivalaccreditationFormDTO) throws AppException {
/* 25 */     RemotesurvivalaccreditationSaveDTO saveDTO = new RemotesurvivalaccreditationSaveDTO();
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 30 */     Long aaz002 = BusinessLogBS.initializeBusLog("I10017", "2");
/*    */ 
/*    */     
/* 33 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ICA4");
/*    */ 
/*    */     
/* 36 */     SysCal syscal = new SysCal();
/* 37 */     saveDTO.setAaz308(aaz308);
/* 38 */     saveDTO.setAaz002(aaz002);
/* 39 */     saveDTO.setAae002(syscal.getPyym());
/* 40 */     saveDTO.setEae003(new Long(90L));
/* 41 */     saveDTO.setAae001(remotesurvivalaccreditationFormDTO.getAae001());
/*    */ 
/*    */     
/* 44 */     RemotesurvivalaccreditationBS remotesurvivalaccreditationBS = new RemotesurvivalaccreditationBS();
/* 45 */     remotesurvivalaccreditationBS.setRemotesurvivalaccreditationSaveDTO(saveDTO);
/* 46 */     remotesurvivalaccreditationBS.setItems(remotesurvivalaccreditationFormDTO.getList());
/*    */ 
/*    */ 
/*    */     
/* 50 */     remotesurvivalaccreditationBS.save();
/* 51 */     PrintManager.addBillPrint("JX02010003", "", "YWRZID " + aaz002 + " 鑱旂郴浜?" + remotesurvivalaccreditationFormDTO.getAa() + " 鑱旂郴鐢佃瘽 " + remotesurvivalaccreditationFormDTO.getBb() + "  鍥炲瘎鎴嚦鏃堕棿 " + remotesurvivalaccreditationFormDTO.getCc(), true, 1);
/*    */     
/* 53 */     AuditManager.addAudit(aaz002);
/*    */     
/* 55 */     return aaz002;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {
/* 64 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 77 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\dependantmgmt\remotesurvivalaccreditation\RemoteSurvivalAccreditationVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
