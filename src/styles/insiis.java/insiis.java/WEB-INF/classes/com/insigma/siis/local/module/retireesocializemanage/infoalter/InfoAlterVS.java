/*    */ package WEB.com.insigma.siis.local.module.retireesocializemanage.infoalter;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.retireesocializemanage.bs.InfoAlterBS;
/*    */ import com.insigma.siis.local.business.retireesocializemanage.bs.RetireeSocializeManageBS;
/*    */ import com.insigma.siis.local.business.retireesocializemanage.entity.If01;
/*    */ 
/*    */ public class InfoAlterVS
/*    */   extends VSSupport
/*    */ {
/*    */   public If01 getIf01(Long aac001) throws AppException {
/* 15 */     return (new RetireeSocializeManageBS()).getIf01(aac001);
/*    */   }
/*    */   
/*    */   public Long save(If01 if01) throws AppException {
/* 19 */     Long aaz002 = null;
/*    */     try {
/* 21 */       aaz002 = BusinessLogBS.initializeBusLog("I30003", "1");
/* 22 */     } catch (Exception exception) {}
/*    */ 
/*    */     
/* 25 */     InfoAlterBS bs = new InfoAlterBS();
/* 26 */     bs.save(if01, aaz002);
/* 27 */     AuditManager.addAudit(aaz002);
/* 28 */     return aaz002;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {
/* 36 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\retireesocializemanage\infoalter\InfoAlterVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
