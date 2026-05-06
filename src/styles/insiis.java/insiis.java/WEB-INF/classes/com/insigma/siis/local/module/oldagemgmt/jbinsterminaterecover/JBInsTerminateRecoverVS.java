/*    */ package WEB.com.insigma.siis.local.module.oldagemgmt.jbinsterminaterecover;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*    */ import com.insigma.siis.local.business.oldage.bs.JBInsTerminateRecoverBS;
/*    */ import com.insigma.siis.local.business.oldage.bs.JBInsTerminateRecoverDTO;
/*    */ 
/*    */ public class JBInsTerminateRecoverVS
/*    */   extends VSSupport {
/*    */   public void checkPerson(Long aac001) throws AppException {
/* 14 */     JBInsTerminateRecoverBS bs = new JBInsTerminateRecoverBS();
/* 15 */     bs.checkPerson(aac001);
/*    */   }
/*    */ 
/*    */   
/*    */   public void save(JBInsTerminateRecoverDTO dto) throws AppException {
/* 20 */     Long aaz002 = BusinessLogBS.initializeBusLog("A21098", "1");
/* 21 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACJ1");
/* 22 */     dto.setAaz002(aaz002);
/* 23 */     dto.setAaz308(aaz308);
/* 24 */     JBInsTerminateRecoverBS bs = new JBInsTerminateRecoverBS();
/* 25 */     bs.setJbrecoverdto(dto);
/* 26 */     bs.save();
/* 27 */     AuditManager.addAudit(aaz002);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {
/* 35 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 48 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\jbinsterminaterecover\JBInsTerminateRecoverVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
