/*    */ package WEB.com.insigma.siis.local.module.oldagemgmt.benefitterminate;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.odin.framework.sys.oplog.OpLogManager;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.benefitpay.bs.BenefitChangeDTO;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*    */ import com.insigma.siis.local.business.oldage.bs.BenefitTerminateDTO;
/*    */ import com.insigma.siis.local.business.oldage.bs.BenefitTerminateEventBS;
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
/*    */ public class BenefitTerminateVS
/*    */   extends VSSupport
/*    */ {
/*    */   public BenefitTerminateDTO canChange(Long aac001, String param1) throws AppException {
/* 28 */     return (new BenefitTerminateEventBS()).canChange(aac001, param1);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void isInHospital(Long aac001) throws AppException {
/* 38 */     (new BenefitTerminateEventBS()).isInHospital(aac001);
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
/*    */   public void save(BenefitTerminateDTO benefitTerminateDTO) throws AppException {
/* 50 */     Long aaz002 = BusinessLogBS.initializeBusLog("I10008", "2");
/* 51 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD7");
/* 52 */     Long aae002 = (new SysCal()).getPyym();
/* 53 */     benefitTerminateDTO.setAaz002(aaz002);
/* 54 */     benefitTerminateDTO.setAaz308(aaz308);
/* 55 */     benefitTerminateDTO.setAae002(aae002);
/* 56 */     BenefitChangeDTO benefitChangeDTO = new BenefitChangeDTO();
/* 57 */     BeanUtil.propertyCopy(benefitTerminateDTO, benefitChangeDTO);
/* 58 */     BenefitTerminateEventBS benefitTerminateEventBS = new BenefitTerminateEventBS();
/* 59 */     benefitTerminateEventBS.setBenefitChangeDTO(benefitChangeDTO);
/* 60 */     benefitTerminateEventBS.save();
/* 61 */     AuditManager.addAudit(aaz002);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {
/* 69 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 82 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/* 83 */     (new QmcbService()).qmcb_send(Long.valueOf(OpLogManager.getOpseno()));
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\benefitterminate\BenefitTerminateVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
