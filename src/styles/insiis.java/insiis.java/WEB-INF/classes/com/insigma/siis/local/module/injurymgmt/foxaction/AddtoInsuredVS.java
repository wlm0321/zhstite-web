/*    */ package WEB.com.insigma.siis.local.module.injurymgmt.foxaction;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.common.bs.Aa1aBS;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*    */ import com.insigma.siis.local.business.injury.bs.AddtoInsuredBS;
/*    */ import com.insigma.siis.local.module.injurymgmt.foxaction.AddtoInsuredFormDTO;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class AddtoInsuredVS
/*    */   extends VSSupport
/*    */ {
/*    */   public void DoCounts(String eac001, String aab001, String biaoji) throws AppException {
/* 23 */     AddtoInsuredBS bs = new AddtoInsuredBS();
/* 24 */     bs.DoCounts(eac001, aab001, biaoji);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(AddtoInsuredFormDTO dto) throws AppException {
/* 33 */     Long aaz002 = BusinessLogBS.initializeBusLog("A20183", "1");
/* 34 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "Aala");
/* 35 */     Aa1aBS.save6Obj(dto, aaz002, aaz308, "");
/* 36 */     AuditManager.addAudit(aaz002);
/*    */   }
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {
/* 40 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this, aaz002));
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
/*    */     try {
/* 52 */       BusinessLogBS.auditBusLog(aaz002, "1", "1");
/* 53 */     } catch (Exception e) {
/* 54 */       throw new AppException("瀹℃牳浜嬩欢鍑洪敊", e);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\injurymgmt\foxaction\AddtoInsuredVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
