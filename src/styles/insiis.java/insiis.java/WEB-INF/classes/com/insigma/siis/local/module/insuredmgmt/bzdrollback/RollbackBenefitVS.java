/*    */ package WEB.com.insigma.siis.local.module.insuredmgmt.bzdrollback;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.bzd.bs.DataInteractionBS;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.module.insuredmgmt.bzdrollback.RollbackBenefitDTO;
/*    */ 
/*    */ public class RollbackBenefitVS
/*    */   extends VSSupport
/*    */ {
/* 14 */   private DataInteractionBS bs = new DataInteractionBS();
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public RollbackBenefitDTO getDy0011Base(Long aac001) throws AppException {
/* 25 */     return this.bs.getDy0011Base(aac001);
/*    */   }
/*    */   
/*    */   public void save(RollbackBenefitDTO dto) throws AppException {
/* 29 */     Long aaz002 = BusinessLogBS.initializeBusLog("DYC001", "1");
/* 30 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 31 */     eventDto.setAaz002(aaz002);
/* 32 */     eventDto.setAaz309("DY0012");
/* 33 */     Long aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 34 */     Long aac001 = dto.getAac001();
/*    */     
/* 36 */     this.bs.saveDy0012(aac001);
/* 37 */     AuditManager.addAudit(aaz002);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {
/* 44 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\bzdrollback\RollbackBenefitVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
