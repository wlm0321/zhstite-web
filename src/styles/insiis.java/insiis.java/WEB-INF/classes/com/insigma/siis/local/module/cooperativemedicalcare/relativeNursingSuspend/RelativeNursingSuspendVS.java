/*    */ package WEB.com.insigma.siis.local.module.cooperativemedicalcare.relativeNursingSuspend;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*    */ import com.insigma.siis.local.business.cooperativemedicalcare.bs.RelativeNursingSuspendBS;
/*    */ import com.insigma.siis.local.business.cooperativemedicalcare.entity.Ac75;
/*    */ import com.insigma.siis.local.module.cooperativemedicalcare.relativeNursingSuspend.RelativeNursingSuspendDTO;
/*    */ 
/*    */ public class RelativeNursingSuspendVS extends VSSupport {
/* 13 */   RelativeNursingSuspendBS bs = new RelativeNursingSuspendBS();
/*    */   public void checkdy(Long aac001) throws AppException {
/* 15 */     this.bs.checkdy(aac001);
/*    */   }
/*    */   
/*    */   public Ac75 getdy(Long aac001) throws AppException {
/* 19 */     return this.bs.getdy(aac001);
/*    */   }
/*    */   
/*    */   public Long save(RelativeNursingSuspendDTO dto) throws AppException {
/* 23 */     Long aaz002 = null;
/* 24 */     aaz002 = BusinessLogBS.initializeBusLog("N20034", "2");
/* 25 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "AC76");
/* 26 */     dto.setAaz308(aaz308);
/* 27 */     dto.setAaz002(aaz002);
/* 28 */     this.bs.save(dto);
/* 29 */     AuditManager.addAudit(aaz002);
/* 30 */     return aaz002;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {
/* 38 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 51 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\cooperativemedicalcare\relativeNursingSuspend\RelativeNursingSuspendVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
