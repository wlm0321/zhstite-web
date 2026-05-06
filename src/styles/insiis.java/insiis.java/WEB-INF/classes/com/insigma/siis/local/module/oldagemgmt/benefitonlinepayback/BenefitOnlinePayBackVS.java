/*    */ package WEB.com.insigma.siis.local.module.oldagemgmt.benefitonlinepayback;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.odin.framework.sys.print.PrintManager;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*    */ import com.insigma.siis.local.business.oldage.bs.BenefitOnlinePayBackBS;
/*    */ import com.insigma.siis.local.business.oldage.bs.BenefitOtherOncePayDTO;
/*    */ import com.insigma.siis.local.module.oldagemgmt.benefitonlinepayback.BenefitOncePayBackFormDTO;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class BenefitOnlinePayBackVS
/*    */   extends VSSupport
/*    */ {
/*    */   public BenefitOtherOncePayDTO loadBasicMessage(Long aac001) throws AppException {
/* 39 */     BenefitOnlinePayBackBS bs = new BenefitOnlinePayBackBS();
/* 40 */     return bs.loadBasicMessage(aac001);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Long save(BenefitOncePayBackFormDTO benefitOncePayBackFormDTO) throws AppException {
/* 51 */     Long aaz002 = BusinessLogBS.initializeBusLog("I10046", "2");
/* 52 */     benefitOncePayBackFormDTO.setAaz002(aaz002);
/* 53 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "IC05");
/* 54 */     benefitOncePayBackFormDTO.setAaz308(aaz308);
/* 55 */     BenefitOnlinePayBackBS bs = new BenefitOnlinePayBackBS();
/* 56 */     bs.setBenefitOncePayBackFormDTO(benefitOncePayBackFormDTO);
/* 57 */     bs.save();
/* 58 */     AuditManager.addAudit(aaz002);
/* 59 */     PrintManager.addBillPrint("JX02010142", "", "aaz002 " + aaz002, true, 1);
/* 60 */     PrintManager.addBillPrint("JX02010143", "", "aaz002 " + aaz002, true, 2);
/* 61 */     PrintManager.addBillPrint("JX02010144", "", "aaz002 " + aaz002, true, 3);
/* 62 */     PrintManager.addBillPrint("JX02010145", "", "aaz002 " + aaz002, true, 4);
/* 63 */     return aaz002;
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
/* 76 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
/*    */ 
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


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\benefitonlinepayback\BenefitOnlinePayBackVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
