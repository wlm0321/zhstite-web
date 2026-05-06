/*    */ package WEB.com.insigma.siis.local.module.ruralmgmt.benefitstop;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.benefitpay.bs.BenefitChangeDTO;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*    */ import com.insigma.siis.local.business.oldage.bs.BenefitPauseDTO;
/*    */ import com.insigma.siis.local.business.ruralmgmt.bs.BenefitStopEventBS;
/*    */ import com.insigma.siis.local.module.ruralmgmt.benefitstop.BenefitStopDTO;
/*    */ import com.insigma.siis.local.util.SysCal;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class BenefitStopVS
/*    */   extends VSSupport
/*    */ {
/*    */   public BenefitPauseDTO canChange(Long aac001) throws AppException {
/* 25 */     return (new BenefitStopEventBS()).canChange(aac001);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(BenefitStopDTO benefitStopDTO) throws AppException {
/* 35 */     Long aaz002 = BusinessLogBS.initializeBusLog("T30004", "2");
/* 36 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD7");
/* 37 */     Long aae002 = (new SysCal()).getPyym();
/* 38 */     benefitStopDTO.setAaz002(aaz002);
/* 39 */     benefitStopDTO.setAaz308(aaz308);
/* 40 */     benefitStopDTO.setAae002(aae002);
/* 41 */     BenefitChangeDTO benefitChangeDTO = new BenefitChangeDTO();
/* 42 */     BeanUtil.propertyCopy(benefitStopDTO, benefitChangeDTO);
/* 43 */     BenefitStopEventBS benefitStopEventBS = new BenefitStopEventBS();
/* 44 */     benefitStopEventBS.setBenefitChangeDTO(benefitChangeDTO);
/* 45 */     benefitStopEventBS.save();
/* 46 */     AuditManager.addAudit(aaz002);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {
/* 54 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 67 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\ruralmgmt\benefitstop\BenefitStopVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
