/*    */ package WEB.com.insigma.siis.local.module.dependantmgmt.benefitrecover;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.benefitpay.bs.BenefitChangeDTO;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*    */ import com.insigma.siis.local.business.dependant.bs.BenefitRecoverDTO;
/*    */ import com.insigma.siis.local.business.dependant.bs.BenefitRecoverEventBS;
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
/*    */ public class BenefitRecoverVS
/*    */   extends VSSupport
/*    */ {
/*    */   public BenefitRecoverDTO canChange(Long aac001) throws AppException {
/* 27 */     return (new BenefitRecoverEventBS()).canChange(aac001);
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
/* 38 */     return (new BenefitRecoverEventBS()).calcOnceBenefit(aac001, eae003, eac061);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(BenefitRecoverDTO benefitRecoverDTO) throws AppException {
/* 46 */     Long aaz002 = BusinessLogBS.initializeBusLog("I20003", "2");
/* 47 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD7");
/* 48 */     Long aae002 = (new SysCal()).getPyym();
/* 49 */     benefitRecoverDTO.setAaz002(aaz002);
/* 50 */     benefitRecoverDTO.setAaz308(aaz308);
/* 51 */     benefitRecoverDTO.setAae002(aae002);
/* 52 */     BenefitChangeDTO benefitChangeDTO = new BenefitChangeDTO();
/* 53 */     BeanUtil.propertyCopy(benefitRecoverDTO, benefitChangeDTO);
/* 54 */     BenefitRecoverEventBS benefitRecoverEventBS = new BenefitRecoverEventBS();
/* 55 */     benefitRecoverEventBS.setBenefitChangeDTO(benefitChangeDTO);
/* 56 */     benefitRecoverEventBS.save();
/* 57 */     AuditManager.addAudit(aaz002);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {
/* 65 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 78 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\dependantmgmt\benefitrecover\BenefitRecoverVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
