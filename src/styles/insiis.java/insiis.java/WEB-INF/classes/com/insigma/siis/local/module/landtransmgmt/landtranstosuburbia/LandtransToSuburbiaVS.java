/*    */ package WEB.com.insigma.siis.local.module.landtransmgmt.landtranstosuburbia;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*    */ import com.insigma.siis.local.business.landtransmgmt.bs.LandtransToSuburbiaBS;
/*    */ import com.insigma.siis.local.business.landtransmgmt.bs.LandtransToSuburbiaDTO;
/*    */ import com.insigma.siis.local.util.SysCal;
/*    */ 
/*    */ public class LandtransToSuburbiaVS
/*    */   extends VSSupport {
/*    */   public LandtransToSuburbiaDTO loadBasicInfo(Long aac001) throws AppException {
/* 15 */     LandtransToSuburbiaBS bs = new LandtransToSuburbiaBS();
/* 16 */     return bs.loadBasicInfo(aac001);
/*    */   }
/*    */   
/*    */   public LandtransToSuburbiaDTO calculateBenefit(Long aac001, Long aaz159, String eac070, Long eac061) throws AppException {
/* 20 */     LandtransToSuburbiaBS bs = new LandtransToSuburbiaBS();
/* 21 */     return bs.calculateBenefit(aac001, aaz159, eac070, eac061);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(LandtransToSuburbiaDTO dto) throws AppException {
/* 27 */     Long aaz002 = BusinessLogBS.initializeBusLog("T40007", "2");
/*    */     
/* 29 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD9");
/*    */     
/* 31 */     SysCal syscal = new SysCal();
/*    */     
/* 33 */     dto.setAaz002(aaz002);
/* 34 */     dto.setAaz308(aaz308);
/* 35 */     dto.setAae002(syscal.getPjym());
/* 36 */     LandtransToSuburbiaBS bs = new LandtransToSuburbiaBS();
/* 37 */     bs.setLandtransToSuburbiaDTO(dto);
/* 38 */     bs.save();
/* 39 */     AuditManager.addAudit(aaz002);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit(Long businessID) throws AppException {
/* 46 */     BusinessLogBS.eventAudit(businessID, (IEventAudit)new Object(this));
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 56 */     BusinessLogBS.auditBusLog(businessID, "1", "1");
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\landtransmgmt\landtranstosuburbia\LandtransToSuburbiaVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
