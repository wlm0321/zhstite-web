/*    */ package WEB.com.insigma.siis.local.module.oldagemgmt.benefittermrecover;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.benefitpay.bs.BenefitChangeDTO;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*    */ import com.insigma.siis.local.business.oldage.bs.BenefitRecoverDTO;
/*    */ import com.insigma.siis.local.business.oldage.bs.BenefitTermRecoverBS;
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
/*    */ public class BenefitTermRecoverVS
/*    */   extends VSSupport
/*    */ {
/*    */   public BenefitRecoverDTO canChange(Long aac001, String param1) throws AppException {
/* 26 */     return (new BenefitTermRecoverBS()).canChange(aac001, param1);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(BenefitRecoverDTO benefitRecoverDTO) throws AppException {
/* 36 */     Long aaz002 = null;
/* 37 */     if (benefitRecoverDTO.getParams().equals("RTTRMT_CALC_CORP")) {
/* 38 */       aaz002 = BusinessLogBS.initializeBusLog("I10043", "2");
/*    */     }
/* 40 */     else if (benefitRecoverDTO.getParams().equals("RTTRMT_CALC_JB")) {
/* 41 */       aaz002 = BusinessLogBS.initializeBusLog("T20027", "2");
/* 42 */       benefitRecoverDTO.setEae003("12");
/*    */     } 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 49 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD7");
/* 50 */     Long aae002 = (new SysCal()).getPyym();
/* 51 */     benefitRecoverDTO.setAaz002(aaz002);
/* 52 */     benefitRecoverDTO.setAaz308(aaz308);
/* 53 */     benefitRecoverDTO.setAae002(aae002);
/* 54 */     BenefitChangeDTO benefitChangeDTO = new BenefitChangeDTO();
/* 55 */     BeanUtil.propertyCopy(benefitRecoverDTO, benefitChangeDTO);
/* 56 */     BenefitTermRecoverBS benefitRecoverEventBS = new BenefitTermRecoverBS();
/* 57 */     benefitRecoverEventBS.setBenefitChangeDTO(benefitChangeDTO);
/* 58 */     benefitRecoverEventBS.save(benefitRecoverDTO.getAac001(), benefitRecoverDTO.getParams());
/*    */ 
/*    */     
/* 61 */     AuditManager.addAudit(aaz002);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {
/* 70 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 80 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\benefittermrecover\BenefitTermRecoverVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
