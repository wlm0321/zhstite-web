/*    */ package WEB.com.insigma.siis.local.module.ruralmgmt.benefitpause;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.benefitpay.bs.BenefitChangeDTO;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*    */ import com.insigma.siis.local.business.oldage.bs.BenefitPauseDTO;
/*    */ import com.insigma.siis.local.business.ruralmgmt.bs.BenefitPauseEventBS;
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
/*    */ public class BenefitPauseVS
/*    */   extends VSSupport
/*    */ {
/*    */   public BenefitPauseDTO canChange(Long aac001) throws AppException {
/* 29 */     return (new BenefitPauseEventBS()).canChange(aac001);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(BenefitPauseDTO benefitPauseDTO) throws AppException {
/* 39 */     Long aaz002 = BusinessLogBS.initializeBusLog("T30011", "2");
/* 40 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD7");
/* 41 */     Long aae002 = (new SysCal()).getPyym();
/* 42 */     benefitPauseDTO.setAaz002(aaz002);
/* 43 */     benefitPauseDTO.setAaz308(aaz308);
/* 44 */     benefitPauseDTO.setAae002(aae002);
/* 45 */     BenefitChangeDTO benefitChangeDTO = new BenefitChangeDTO();
/* 46 */     BeanUtil.propertyCopy(benefitPauseDTO, benefitChangeDTO);
/* 47 */     BenefitPauseEventBS benefitPauseEventBS = new BenefitPauseEventBS();
/* 48 */     benefitPauseEventBS.setBenefitChangeDTO(benefitChangeDTO);
/* 49 */     benefitPauseEventBS.save();
/* 50 */     AuditManager.addAudit(aaz002);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {
/* 58 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 71 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\ruralmgmt\benefitpause\BenefitPauseVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
