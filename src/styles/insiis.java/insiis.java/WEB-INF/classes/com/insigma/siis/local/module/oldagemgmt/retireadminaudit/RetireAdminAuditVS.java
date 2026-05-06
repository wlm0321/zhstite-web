/*    */ package WEB.com.insigma.siis.local.module.oldagemgmt.retireadminaudit;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*    */ import com.insigma.siis.local.business.oldage.bs.RetireAdminAuditBackDTO;
/*    */ import com.insigma.siis.local.business.oldage.bs.RetireAdminAuditDTO;
/*    */ import com.insigma.siis.local.business.oldage.bs.RetireAdminAuditEventBS;
/*    */ import com.insigma.siis.local.util.SysCal;
/*    */ 
/*    */ 
/*    */ public class RetireAdminAuditVS
/*    */   extends VSSupport
/*    */ {
/*    */   public RetireAdminAuditBackDTO checkAudit(Long aac001) throws AppException {
/* 18 */     return (new RetireAdminAuditEventBS()).checkAudit(aac001);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(RetireAdminAuditDTO retireAdminAuditDto) throws AppException {
/* 28 */     Long aaz002 = BusinessLogBS.initializeBusLog("I10001", "2");
/* 29 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "IC08");
/* 30 */     Long aae002 = (new SysCal()).getPyym();
/* 31 */     retireAdminAuditDto.setAae002(aae002);
/* 32 */     retireAdminAuditDto.setAaz002(aaz002);
/* 33 */     retireAdminAuditDto.setAaz308(aaz308);
/*    */     
/* 35 */     RetireAdminAuditEventBS bs = new RetireAdminAuditEventBS();
/* 36 */     bs.setRetireAdminAuditDTO(retireAdminAuditDto);
/* 37 */     bs.save();
/*    */     
/* 39 */     AuditManager.addAudit(aaz002);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {
/* 47 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\retireadminaudit\RetireAdminAuditVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
