/*    */ package WEB.com.insigma.siis.local.module.oldagemgmt.remotesurvivalprint;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.odin.framework.sys.print.PrintManager;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*    */ import com.insigma.siis.local.business.oldage.bs.RemoteSurvivalPrintBS;
/*    */ import com.insigma.siis.local.business.oldage.bs.RemoteSurvivalPrintDTO;
/*    */ import com.insigma.siis.local.business.oldage.bs.RemoteSurvivalPrintItemDTO;
/*    */ import com.insigma.siis.local.business.oldage.bs.RemoteSurvivalPrintSaveDTO;
/*    */ import com.insigma.siis.local.module.oldagemgmt.remotesurvivalprint.RemoteSurvivalPrintFormDTO;
/*    */ import com.insigma.siis.local.util.SysCal;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import net.sf.json.JSONArray;
/*    */ import net.sf.json.JSONObject;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class RemoteSurvivalPrintVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<RemoteSurvivalPrintDTO> findOldageInfo(String aae001) throws AppException {
/* 27 */     return (new RemoteSurvivalPrintBS()).findOldageInfo(aae001);
/*    */   }
/*    */   
/*    */   public Long save(RemoteSurvivalPrintFormDTO remotesurvivalaccreditationFormDTO) throws AppException {
/* 31 */     RemoteSurvivalPrintSaveDTO saveDTO = new RemoteSurvivalPrintSaveDTO();
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 36 */     Long aaz002 = BusinessLogBS.initializeBusLog("I10017", "2");
/*    */ 
/*    */     
/* 39 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "LCA4");
/*    */ 
/*    */     
/* 42 */     SysCal syscal = new SysCal();
/* 43 */     saveDTO.setAaz308(aaz308);
/* 44 */     saveDTO.setAaz002(aaz002);
/* 45 */     saveDTO.setAae002(syscal.getPyym());
/* 46 */     saveDTO.setEae003(new Long(10L));
/* 47 */     saveDTO.setAae001(remotesurvivalaccreditationFormDTO.getAae001());
/* 48 */     JSONArray jList = JSONArray.fromObject(remotesurvivalaccreditationFormDTO.getListData());
/*    */     
/* 50 */     List<RemoteSurvivalPrintItemDTO> list_dto = new ArrayList<RemoteSurvivalPrintItemDTO>();
/* 51 */     for (int i = 0; i < jList.size(); i++) {
/* 52 */       JSONObject jObj = jList.getJSONObject(i);
/* 53 */       RemoteSurvivalPrintItemDTO dto = new RemoteSurvivalPrintItemDTO();
/* 54 */       dto.setAaz308(aaz308);
/* 55 */       dto.setAac001(Long.valueOf(jObj.getString("aac001")));
/* 56 */       dto.setAaz159(Long.valueOf(jObj.getString("aaz159")));
/* 57 */       dto.setAaz001(Long.valueOf(jObj.getString("aaz001")));
/* 58 */       list_dto.add(dto);
/*    */     } 
/*    */ 
/*    */     
/* 62 */     RemoteSurvivalPrintBS remotesurvivalaccreditationBS = new RemoteSurvivalPrintBS();
/* 63 */     remotesurvivalaccreditationBS.setRemotesurvivalaccreditationSaveDTO(saveDTO);
/* 64 */     remotesurvivalaccreditationBS.setItems(list_dto);
/*    */ 
/*    */ 
/*    */     
/* 68 */     remotesurvivalaccreditationBS.save();
/* 69 */     PrintManager.addBillPrint("JX02010010", "", "YWRZID " + aaz002 + " 鑱旂郴浜?" + remotesurvivalaccreditationFormDTO.getAa() + " 鑱旂郴鐢佃瘽 " + remotesurvivalaccreditationFormDTO.getBb() + "  鍥炲瘎鎴嚦鏃堕棿 " + remotesurvivalaccreditationFormDTO.getCc(), true, 1);
/*    */     
/* 71 */     AuditManager.addAudit(aaz002);
/*    */     
/* 73 */     return aaz002;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {
/* 82 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 95 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\remotesurvivalprint\RemoteSurvivalPrintVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
