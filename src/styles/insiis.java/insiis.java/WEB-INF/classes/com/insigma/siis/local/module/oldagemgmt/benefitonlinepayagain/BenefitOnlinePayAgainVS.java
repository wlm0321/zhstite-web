/*    */ package WEB.com.insigma.siis.local.module.oldagemgmt.benefitonlinepayagain;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.odin.framework.sys.print.PrintManager;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.YearPolicyParaBS;
/*    */ import com.insigma.siis.local.business.oldage.bs.BeneFitOnlinePayBS;
/*    */ import com.insigma.siis.local.business.oldage.bs.BenefitCalculateDTO;
/*    */ import com.insigma.siis.local.business.oldage.bs.BenefitOnlinePayAgainBS;
/*    */ import com.insigma.siis.local.business.oldage.bs.BenefitOnlinePayAgainDTO;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class BenefitOnlinePayAgainVS
/*    */   extends VSSupport
/*    */ {
/*    */   public BenefitOnlinePayAgainDTO getCheckPerson(Long aac001) throws AppException {
/* 22 */     return (new BenefitOnlinePayAgainBS()).getCheckPerson(aac001);
/*    */   }
/*    */   
/*    */   public BenefitCalculateDTO calculateBenefitAgain(Long aac001, String eac044, String aae140, String eac157) throws AppException {
/* 26 */     BenefitCalculateDTO benefitCalculateDTO = new BenefitCalculateDTO();
/* 27 */     benefitCalculateDTO.setAic249(Double.valueOf(0.0D));
/* 28 */     benefitCalculateDTO.setAic250(Double.valueOf(0.0D));
/* 29 */     if (eac044.equals("01")) {
/* 30 */       YearPolicyParaBS bs = new YearPolicyParaBS();
/* 31 */       benefitCalculateDTO.setAic249(Double.valueOf(bs.getYearPolicyPara("1001", Long.valueOf(eac157.substring(0, 6)))));
/* 32 */       if (!aae140.equals("13")) {
/* 33 */         benefitCalculateDTO.setAic250(Double.valueOf(bs.getYearPolicyPara("1002", Long.valueOf(eac157.substring(0, 6)))));
/*    */       }
/*    */     } 
/* 36 */     return benefitCalculateDTO;
/*    */   }
/*    */   
/*    */   public Long save(BenefitOnlinePayAgainDTO dto) throws AppException {
/* 40 */     Long aaz002 = BusinessLogBS.initializeBusLog("I10047", "2");
/* 41 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "IC05");
/* 42 */     dto.setAaz002(aaz002);
/* 43 */     dto.setAaz308(aaz308);
/* 44 */     BenefitOnlinePayAgainBS bs = new BenefitOnlinePayAgainBS();
/* 45 */     bs.save(dto);
/* 46 */     AuditManager.addAudit(aaz002);
/* 47 */     PrintManager.addBillPrint("JX01010126", "", "aaz002 " + aaz002, true, 1);
/* 48 */     PrintManager.addBillPrint("JX01010127", "", "aaz002 " + aaz002, true, 2);
/* 49 */     PrintManager.addBillPrint("JX01010128", "", "aaz002 " + aaz002, true, 3);
/* 50 */     return aaz002;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {
/* 57 */     BeneFitOnlinePayBS bs = new BeneFitOnlinePayBS(aaz002);
/* 58 */     bs.audit();
/* 59 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\benefitonlinepayagain\BenefitOnlinePayAgainVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
