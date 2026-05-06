/*    */ package WEB.com.insigma.siis.local.module.insuredmgmt.increinsurance;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.IncreInsuranceDTO;
/*    */ import com.insigma.siis.local.business.common.bs.Aa1aBS;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.IEventAudit;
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
/*    */ public class IncreInsuranceVS
/*    */   extends VSSupport
/*    */ {
/*    */   public void save(IncreInsuranceDTO increInsuranceDto) throws AppException {
/* 37 */     Long aaz002 = BusinessLogBS.initializeBusLog("A20007", "1");
/* 38 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "Aala");
/* 39 */     Aa1aBS.save6Obj(increInsuranceDto, aaz002, aaz308, "");
/* 40 */     AuditManager.addAudit(aaz002);
/*    */   }
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {
/* 44 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this, aaz002));
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/*    */     try {
/* 54 */       BusinessLogBS.auditBusLog(aaz002, "1", "1");
/* 55 */     } catch (Exception e) {
/* 56 */       throw new AppException("瀹℃牳浜嬩欢鍑洪敊", e);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\increinsurance\IncreInsuranceVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
