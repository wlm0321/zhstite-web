/*    */ package WEB.com.insigma.siis.local.module.ruralmgmt.ruralbenefitrecover;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.benefitpay.bs.BenefitChangeDTO;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*    */ import com.insigma.siis.local.business.oldage.bs.BenefitRecoverDTO;
/*    */ import com.insigma.siis.local.business.ruralmgmt.bs.BenefitRecoverEventBS;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ public class RuralBenefitRecoverVS
/*    */   extends VSSupport
/*    */ {
/*    */   public BenefitRecoverDTO canChange(Long aac001) throws AppException {
/* 29 */     return (new BenefitRecoverEventBS()).canChange(aac001);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public BenefitRecoverDTO calcOnceBenefit(Long aac001, String eae003, Long eac061) throws AppException {
/* 41 */     return (new BenefitRecoverEventBS()).calcOnceBenefit(aac001, eae003, eac061);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(BenefitRecoverDTO benefitRecoverDTO) throws AppException {
/* 49 */     Long aaz002 = BusinessLogBS.initializeBusLog("T30012", "2");
/* 50 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD7");
/* 51 */     Long aae002 = (new SysCal()).getPyym();
/* 52 */     benefitRecoverDTO.setAaz002(aaz002);
/* 53 */     benefitRecoverDTO.setAaz308(aaz308);
/* 54 */     benefitRecoverDTO.setAae002(aae002);
/* 55 */     BenefitChangeDTO benefitChangeDTO = new BenefitChangeDTO();
/* 56 */     BeanUtil.propertyCopy(benefitRecoverDTO, benefitChangeDTO);
/* 57 */     BenefitRecoverEventBS benefitRecoverEventBS = new BenefitRecoverEventBS();
/* 58 */     benefitRecoverEventBS.setBenefitChangeDTO(benefitChangeDTO);
/* 59 */     benefitRecoverEventBS.save();
/* 60 */     AuditManager.addAudit(aaz002);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {
/* 68 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 81 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\ruralmgmt\ruralbenefitrecover\RuralBenefitRecoverVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
