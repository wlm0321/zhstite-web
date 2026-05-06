/*    */ package WEB.com.insigma.siis.local.module.injurymgmt.injuryinforeg;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*    */ import com.insigma.siis.local.business.injury.bs.InjuryInfoRegBS;
/*    */ import com.insigma.siis.local.business.injury.bs.InjuryInfoRegDTO;
/*    */ import com.lbs.leaf.cp.util.SysUtil;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class InjuryInfoRegVS
/*    */   extends VSSupport
/*    */ {
/*    */   public InjuryInfoRegDTO getInfo(String aae135) throws AppException {
/* 25 */     InjuryInfoRegBS bs = new InjuryInfoRegBS();
/* 26 */     return bs.getInfo(aae135);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(InjuryInfoRegDTO dto) throws AppException {
/* 35 */     dto.setAaz002(BusinessLogBS.initializeBusLog("L10011", "1"));
/* 36 */     dto.setAaz308(BusinessLogBS.initializeBusEvent(dto.getAaz002(), "LC21"));
/* 37 */     dto.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 38 */     dto.setAae036(HBUtil.getSysdate());
/* 39 */     InjuryInfoRegBS bs = new InjuryInfoRegBS();
/* 40 */     bs.setDto(dto);
/* 41 */     bs.save();
/* 42 */     AuditManager.addAudit(dto.getAaz002());
/*    */   }
/*    */ 
/*    */   
/*    */   public void audit(Long businessID) throws AppException {
/* 47 */     BusinessLogBS.eventAudit(businessID, (IEventAudit)new Object(this));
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
/* 62 */     BusinessLogBS.auditBusLog(businessID, "1", "1");
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\injurymgmt\injuryinforeg\InjuryInfoRegVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
