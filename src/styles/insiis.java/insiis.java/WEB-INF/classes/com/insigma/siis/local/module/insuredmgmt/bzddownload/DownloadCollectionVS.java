/*    */ package WEB.com.insigma.siis.local.module.insuredmgmt.bzddownload;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.bzd.bs.DataInteractionBS;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.module.insuredmgmt.bzddownload.DownloadCollectionDTO;
/*    */ 
/*    */ public class DownloadCollectionVS
/*    */   extends VSSupport {
/* 13 */   private DataInteractionBS bs = new DataInteractionBS();
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public DownloadCollectionDTO getAc43List(Long aac001) throws AppException {
/* 23 */     return this.bs.getAc43List(aac001);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public DownloadCollectionDTO getDy0010RetList(Long aac001) throws AppException {
/* 34 */     return this.bs.getDy0010RetList(aac001);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void saveDy0010ByAac001(Long aac001) throws AppException {
/* 44 */     this.bs.saveDy0010ByAac001(aac001);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(DownloadCollectionDTO dto) throws AppException {
/* 54 */     Long aaz002 = BusinessLogBS.initializeBusLog("DYA001", "1");
/* 55 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 56 */     eventDto.setAaz002(aaz002);
/* 57 */     eventDto.setAaz309("DY0010");
/* 58 */     Long aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 59 */     Long aac001 = dto.getAac001();
/*    */     
/* 61 */     this.bs.saveAc43FromDy0010Ret(aac001, aaz308);
/* 62 */     AuditManager.addAudit(aaz002);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {
/* 69 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\bzddownload\DownloadCollectionVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
