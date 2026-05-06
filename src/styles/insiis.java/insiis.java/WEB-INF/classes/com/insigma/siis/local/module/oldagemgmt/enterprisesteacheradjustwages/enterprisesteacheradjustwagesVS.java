/*    */ package WEB.com.insigma.siis.local.module.oldagemgmt.enterprisesteacheradjustwages;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.benefitpay.bs.BenefitItemDTO;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.oldage.bs.enterprisesteacheradjustwagesBS;
/*    */ import com.insigma.siis.local.module.oldagemgmt.enterprisesteacheradjustwages.enterprisesteacheradjustwagesDtoo;
/*    */ import java.util.List;
/*    */ 
/*    */ public class enterprisesteacheradjustwagesVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<BenefitItemDTO> loadAllBenefitItem() throws AppException {
/* 15 */     return (new enterprisesteacheradjustwagesBS()).loadAllBenefitItem();
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public List getEnterprisesTeacher() throws AppException {
/* 23 */     List list = (new enterprisesteacheradjustwagesBS()).getEnterprisesTeacher();
/* 24 */     return list;
/*    */   }
/*    */ 
/*    */   
/*    */   public Long save(enterprisesteacheradjustwagesDtoo dtoo) throws AppException {
/* 29 */     Long aaz002 = null;
/*    */     try {
/* 31 */       aaz002 = BusinessLogBS.initializeBusLog("I10049", "1");
/* 32 */     } catch (Exception exception) {}
/*    */ 
/*    */     
/* 35 */     enterprisesteacheradjustwagesBS bs = new enterprisesteacheradjustwagesBS();
/* 36 */     bs.save(dtoo, aaz002);
/* 37 */     return aaz002;
/*    */   }
/*    */ 
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {
/* 42 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\enterprisesteacheradjustwages\enterprisesteacheradjustwagesVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
