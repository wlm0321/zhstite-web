/*    */ package WEB.com.insigma.siis.local.module.oldagemgmt.benefitrecover;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.odin.framework.sys.oplog.OpLogManager;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.benefitpay.bs.BenefitChangeDTO;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*    */ import com.insigma.siis.local.business.oldage.bs.BenefitRecoverDTO;
/*    */ import com.insigma.siis.local.business.oldage.bs.BenefitRecoverEventBS;
/*    */ import com.insigma.siis.local.common.qmcb.QmcbService;
/*    */ import com.insigma.siis.local.util.SysCal;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class BenefitRecoverVS
/*    */   extends VSSupport
/*    */ {
/*    */   public BenefitRecoverDTO canChange(Long aac001, String param1) throws AppException {
/* 28 */     return (new BenefitRecoverEventBS()).canChange(aac001, param1);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public BenefitRecoverDTO calcOnceBenefit(Long aac001, String eae003, Long eac061) throws AppException {
/* 39 */     return (new BenefitRecoverEventBS()).calcOnceBenefit(aac001, eae003, eac061);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(BenefitRecoverDTO benefitRecoverDTO) throws AppException {
/* 47 */     Long aaz002 = BusinessLogBS.initializeBusLog("I10007", "2");
/* 48 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD7");
/* 49 */     Long aae002 = (new SysCal()).getPyym();
/* 50 */     benefitRecoverDTO.setAaz002(aaz002);
/* 51 */     benefitRecoverDTO.setAaz308(aaz308);
/* 52 */     benefitRecoverDTO.setAae002(aae002);
/* 53 */     BenefitChangeDTO benefitChangeDTO = new BenefitChangeDTO();
/* 54 */     BeanUtil.propertyCopy(benefitRecoverDTO, benefitChangeDTO);
/* 55 */     BenefitRecoverEventBS benefitRecoverEventBS = new BenefitRecoverEventBS();
/* 56 */     benefitRecoverEventBS.setBenefitChangeDTO(benefitChangeDTO);
/* 57 */     benefitRecoverEventBS.save();
/* 58 */     AuditManager.addAudit(aaz002);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {
/* 66 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 79 */     (new QmcbService()).qmcb_send(Long.valueOf(OpLogManager.getOpseno()));
/*    */     
/* 81 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\benefitrecover\BenefitRecoverVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
