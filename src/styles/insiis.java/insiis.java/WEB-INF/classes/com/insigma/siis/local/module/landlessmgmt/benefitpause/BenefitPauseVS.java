/*    */ package WEB.com.insigma.siis.local.module.landlessmgmt.benefitpause;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.benefitpay.bs.BenefitChangeDTO;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*    */ import com.insigma.siis.local.business.landlessmgmt.bs.BenefitChangedDTO;
/*    */ import com.insigma.siis.local.business.landlessmgmt.bs.BenefitPauseBS;
/*    */ import com.insigma.siis.local.module.landlessmgmt.benefitpause.LandLessBenefitPauseFormDTO;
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
/*    */ public class BenefitPauseVS
/*    */   extends VSSupport
/*    */ {
/*    */   public BenefitChangedDTO loadBasicMessage(Long aac001) throws AppException {
/* 28 */     BenefitPauseBS benefitPauseBS = new BenefitPauseBS();
/* 29 */     return benefitPauseBS.loadBasicMessage(aac001);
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
/*    */   
/*    */   public void save(LandLessBenefitPauseFormDTO benefitPauseFormDTO) throws AppException {
/* 45 */     Long aaz002 = BusinessLogBS.initializeBusLog("T10002", "2");
/*    */     
/* 47 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD7");
/*    */ 
/*    */     
/* 50 */     SysCal syscal = new SysCal();
/*    */     
/* 52 */     BenefitChangeDTO benefitChangeDTO = new BenefitChangeDTO();
/* 53 */     BeanUtil.propertyCopy(benefitPauseFormDTO, benefitChangeDTO);
/*    */     
/* 55 */     benefitChangeDTO.setAaz308(aaz308);
/* 56 */     benefitChangeDTO.setAaz002(aaz002);
/* 57 */     benefitChangeDTO.setAae002(syscal.getPjym());
/* 58 */     benefitChangeDTO.setEae003("13");
/* 59 */     benefitChangeDTO.setEac059("5001");
/*    */     
/* 61 */     BenefitPauseBS benefitPauseBS = new BenefitPauseBS();
/* 62 */     benefitPauseBS.setBenefitChangeDTO(benefitChangeDTO);
/*    */     
/* 64 */     benefitPauseBS.save();
/*    */     
/* 66 */     AuditManager.addAudit(aaz002);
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
/* 79 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 87 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\landlessmgmt\benefitpause\BenefitPauseVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
