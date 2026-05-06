/*    */ package WEB.com.insigma.siis.local.module.ruralmgmt.benefitterminate;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.benefitpay.bs.BenefitChangeDTO;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*    */ import com.insigma.siis.local.business.ruralmgmt.bs.BenefitChangedDTO;
/*    */ import com.insigma.siis.local.business.ruralmgmt.bs.BenefitTerminateBS;
/*    */ import com.insigma.siis.local.module.ruralmgmt.benefitterminate.RuralTerminateFormDTO;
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
/*    */ 
/*    */ 
/*    */ public class BenefitTerminateVS
/*    */   extends VSSupport
/*    */ {
/*    */   public BenefitChangedDTO loadBasicMessage(Long aac001) throws AppException {
/* 32 */     BenefitTerminateBS benefitTerminateBS = new BenefitTerminateBS();
/* 33 */     return benefitTerminateBS.loadBasicMessage(aac001);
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
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(RuralTerminateFormDTO ruralTerminateFormDTO) throws AppException {
/* 48 */     Long aaz002 = BusinessLogBS.initializeBusLog("T30004", "2");
/*    */     
/* 50 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD7");
/*    */ 
/*    */     
/* 53 */     SysCal syscal = new SysCal();
/*    */     
/* 55 */     BenefitChangeDTO benefitChangeDTO = new BenefitChangeDTO();
/* 56 */     BeanUtil.propertyCopy(ruralTerminateFormDTO, benefitChangeDTO);
/*    */     
/* 58 */     benefitChangeDTO.setAaz308(aaz308);
/* 59 */     benefitChangeDTO.setAaz002(aaz002);
/* 60 */     benefitChangeDTO.setAae002(syscal.getPjym());
/* 61 */     benefitChangeDTO.setEae003("14");
/* 62 */     benefitChangeDTO.setEac059("6003");
/*    */     
/* 64 */     BenefitTerminateBS benefitTerminateBS = new BenefitTerminateBS();
/* 65 */     benefitTerminateBS.setBenefitChangeDTO(benefitChangeDTO);
/*    */ 
/*    */     
/* 68 */     benefitTerminateBS.save();
/*    */     
/* 70 */     AuditManager.addAudit(aaz002);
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
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {
/* 83 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 91 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\ruralmgmt\benefitterminate\BenefitTerminateVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
