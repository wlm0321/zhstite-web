/*    */ package WEB.com.insigma.siis.local.module.landtransmgmt.benefitpause;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.benefitpay.bs.BenefitChangeDTO;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*    */ import com.insigma.siis.local.business.landtransmgmt.bs.BenefitChangedDTO;
/*    */ import com.insigma.siis.local.business.landtransmgmt.bs.BenefitPauseBS;
/*    */ import com.insigma.siis.local.module.landtransmgmt.benefitpause.LandtransBenefitPauseFormDTO;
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
/*    */ public class BenefitPauseVS
/*    */   extends VSSupport
/*    */ {
/*    */   public BenefitChangedDTO loadBasicMessage(Long aac001) throws AppException {
/* 27 */     BenefitPauseBS benefitPauseBS = new BenefitPauseBS();
/* 28 */     return benefitPauseBS.loadBasicMessage(aac001);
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
/*    */   public void save(LandtransBenefitPauseFormDTO benefitPauseFormDTO) throws AppException {
/* 43 */     Long aaz002 = BusinessLogBS.initializeBusLog("T40002", "2");
/*    */     
/* 45 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD7");
/*    */ 
/*    */     
/* 48 */     SysCal syscal = new SysCal();
/*    */     
/* 50 */     BenefitChangeDTO benefitChangeDTO = new BenefitChangeDTO();
/* 51 */     BeanUtil.propertyCopy(benefitPauseFormDTO, benefitChangeDTO);
/*    */     
/* 53 */     benefitChangeDTO.setAaz308(aaz308);
/* 54 */     benefitChangeDTO.setAaz002(aaz002);
/* 55 */     benefitChangeDTO.setAae002(syscal.getPjym());
/* 56 */     benefitChangeDTO.setEae003("15");
/* 57 */     benefitChangeDTO.setEac059("7001");
/*    */     
/* 59 */     BenefitPauseBS benefitPauseBS = new BenefitPauseBS();
/* 60 */     benefitPauseBS.setBenefitChangeDTO(benefitChangeDTO);
/*    */     
/* 62 */     benefitPauseBS.save();
/*    */     
/* 64 */     AuditManager.addAudit(aaz002);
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
/* 77 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 85 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\landtransmgmt\benefitpause\BenefitPauseVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
