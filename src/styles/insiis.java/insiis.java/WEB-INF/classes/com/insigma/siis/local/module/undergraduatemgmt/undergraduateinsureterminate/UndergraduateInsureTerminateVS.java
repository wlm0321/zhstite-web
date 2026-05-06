/*    */ package WEB.com.insigma.siis.local.module.undergraduatemgmt.undergraduateinsureterminate;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*    */ import com.insigma.siis.local.business.undergraduatemgmt.bs.UndergraduateInsureDTO;
/*    */ import com.insigma.siis.local.business.undergraduatemgmt.bs.UndergraduateInsureTerminateEventBS;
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
/*    */ public class UndergraduateInsureTerminateVS
/*    */   extends VSSupport
/*    */ {
/*    */   public UndergraduateInsureDTO getInsureInfo(Long aac001, Long aae001) throws AppException {
/* 26 */     UndergraduateInsureTerminateEventBS bs = new UndergraduateInsureTerminateEventBS();
/* 27 */     return bs.getInsureInfo(aac001, aae001);
/*    */   }
/*    */   
/*    */   public void save(UndergraduateInsureDTO dto) throws AppException {
/* 31 */     Long aaz002 = BusinessLogBS.initializeBusLog("A20111", "1");
/* 32 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "AC86");
/* 33 */     dto.setAaz308(aaz308);
/* 34 */     UndergraduateInsureTerminateEventBS bs = new UndergraduateInsureTerminateEventBS();
/* 35 */     bs.setDto(dto);
/* 36 */     bs.save();
/* 37 */     AuditManager.addAudit(aaz002);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {
/* 46 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 59 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\modul\\undergraduatemgm\\undergraduateinsureterminate\UndergraduateInsureTerminateVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
