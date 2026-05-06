/*    */ package WEB.com.insigma.siis.local.module.oldagemgmt.benefitgovbonusbatchadjust;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.oldage.bs.BenefitGovBonusBatchBS;
/*    */ import com.insigma.siis.local.business.oldage.bs.BenefitGovBonusBatchDTO;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class BenefitGovBonusBatchVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<BenefitGovBonusBatchDTO> loadPersonInfo(Long aaz001) throws AppException {
/* 23 */     BenefitGovBonusBatchBS bs = new BenefitGovBonusBatchBS();
/* 24 */     return bs.loadPersonInfo(aaz001);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public Long save(BenefitGovBonusBatchDTO dto) throws AppException {
/* 30 */     Long aaz002 = BusinessLogBS.initializeBusLog("I10015", "2");
/* 31 */     BenefitGovBonusBatchBS bs = new BenefitGovBonusBatchBS();
/* 32 */     bs.save(dto.getAaz001(), aaz002);
/* 33 */     AuditManager.addAudit(aaz002);
/* 34 */     return aaz002;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\benefitgovbonusbatchadjust\BenefitGovBonusBatchVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
