/*    */ package WEB.com.insigma.siis.local.module.cooperativemedicalcare.gradechange;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.cooperativemedicalcare.bs.GradechangeBS;
/*    */ import com.insigma.siis.local.business.cooperativemedicalcare.bs.GradechangeDTO;
/*    */ import com.insigma.siis.local.module.cooperativemedicalcare.gradechange.GradechangeFromDTO;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class GradechangeVS
/*    */   extends VSSupport
/*    */ {
/*    */   public GradechangeDTO checkJoinInsurance(Long aac001) throws AppException {
/* 19 */     GradechangeDTO dto = new GradechangeDTO();
/* 20 */     return (new GradechangeBS()).checkJoinInsurance(aac001);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Long save(GradechangeFromDTO dto) throws AppException {
/* 27 */     Long aaz002 = null;
/* 28 */     aaz002 = BusinessLogBS.initializeBusLog("A60001", "2");
/* 29 */     (new GradechangeBS()).save(dto.getAac001());
/*    */     
/* 31 */     AuditManager.addAudit(aaz002);
/* 32 */     return aaz002;
/*    */   }
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {}
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\cooperativemedicalcare\gradechange\GradechangeVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
