/*    */ package WEB.com.insigma.siis.local.module.insuredmgmt.bzdupload;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.bzd.bs.DataInteractionBS;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.module.insuredmgmt.bzdupload.UploadBenefitDTO;
/*    */ import net.sf.json.JSONArray;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class UploadBenefitVS
/*    */   extends VSSupport
/*    */ {
/* 17 */   private DataInteractionBS bs = new DataInteractionBS();
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public UploadBenefitDTO getBenefitInfo(Long aac001) throws AppException {
/* 26 */     return this.bs.getBenefitInfo(aac001);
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
/*    */   
/*    */   public void save(UploadBenefitDTO dto) throws AppException {
/* 39 */     Long aaz002 = BusinessLogBS.initializeBusLog("DYB001", "1");
/* 40 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 41 */     eventDto.setAaz002(aaz002);
/* 42 */     eventDto.setAaz309("DY0011");
/* 43 */     Long aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 44 */     JSONArray jList = JSONArray.fromObject(dto.getGridData());
/* 45 */     this.bs.saveDy0011(dto.getAac001(), dto.getAaz001(), jList, dto);
/* 46 */     AuditManager.addAudit(aaz002);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {
/* 53 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\bzdupload\UploadBenefitVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
