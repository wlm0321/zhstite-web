/*    */ package WEB.com.insigma.siis.local.module.injurymgmt.injuryquery;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*    */ import com.insigma.siis.local.business.injury.bs.InjuryQueryBS;
/*    */ import com.insigma.siis.local.business.injury.bs.InjuryQueryDTO;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class InjuryQueryVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<InjuryQueryDTO> getquery(String elc303, String elc306) throws AppException {
/* 19 */     return (new InjuryQueryBS()).getquery(elc303, elc306);
/*    */   }
/*    */ 
/*    */   
/*    */   public List<InjuryQueryDTO> selectLc02(String elc308) throws AppException {
/* 24 */     return (new InjuryQueryBS()).selectLc02(elc308);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(InjuryQueryDTO dto) throws AppException {
/* 34 */     Long aaz002 = BusinessLogBS.initializeBusLog("L10030", "2");
/*    */     
/* 36 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "LC02");
/*    */     
/* 38 */     InjuryQueryBS bs = new InjuryQueryBS();
/* 39 */     dto.setElc308(aaz308);
/* 40 */     bs.setIdto(dto);
/* 41 */     bs.save(dto);
/* 42 */     AuditManager.addAudit(aaz002);
/*    */   }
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
/* 57 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\injurymgmt\injuryquery\InjuryQueryVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
