/*    */ package WEB.com.insigma.siis.local.module.retireesocializemanage.rollout;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.retireesocializemanage.bs.RollOutBS;
/*    */ import com.insigma.siis.local.module.retireesocializemanage.rollout.RollOutDto;
/*    */ 
/*    */ public class RollOutVS
/*    */   extends VSSupport {
/*    */   public String getEab009ByAac001(Long aac001) throws AppException {
/* 13 */     RollOutBS bs = new RollOutBS();
/* 14 */     return bs.getEab009ByAac001(aac001);
/*    */   }
/*    */   
/*    */   public Long save(RollOutDto dto) throws AppException {
/* 18 */     Long aaz002 = null;
/*    */     try {
/* 20 */       aaz002 = BusinessLogBS.initializeBusLog("I30005", "2");
/* 21 */     } catch (Exception exception) {}
/*    */ 
/*    */     
/* 24 */     dto.setAaz002(aaz002);
/* 25 */     RollOutBS bs = new RollOutBS();
/* 26 */     bs.save(dto);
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


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\retireesocializemanage\rollout\RollOutVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
