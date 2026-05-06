/*    */ package WEB.com.insigma.siis.local.module.ruralmgmt.rubenefitpause;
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
/*    */ 
/*    */ 
/*    */ public class RuBenefitPauseVS
/*    */   extends VSSupport
/*    */ {
/*    */   public BenefitPauseDTO canChange(Long aac001) throws AppException {
/* 31 */     return (new BenefitPauseEventBS()).canChange(aac001);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(BenefitPauseDTO benefitPauseDTO) throws AppException {
/* 41 */     Long aaz002 = BusinessLogBS.initializeBusLog("T30011", "2");
/* 42 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD7");
/* 43 */     Long aae002 = (new SysCal()).getPyym();
/* 44 */     benefitPauseDTO.setAaz002(aaz002);
/* 45 */     benefitPauseDTO.setAaz308(aaz308);
/* 46 */     benefitPauseDTO.setAae002(aae002);
/* 47 */     BenefitChangeDTO benefitChangeDTO = new BenefitChangeDTO();
/* 48 */     BeanUtil.propertyCopy(benefitPauseDTO, benefitChangeDTO);
/* 49 */     BenefitPauseEventBS benefitPauseEventBS = new BenefitPauseEventBS();
/* 50 */     benefitPauseEventBS.setBenefitChangeDTO(benefitChangeDTO);
/* 51 */     benefitPauseEventBS.save();
/* 52 */     AuditManager.addAudit(aaz002);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {
/* 60 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 73 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\ruralmgmt\rubenefitpause\RuBenefitPauseVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
