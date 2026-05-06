/*    */ package WEB.com.insigma.siis.local.module.oldagemgmt.benefitpaybalance3;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.oldage.bs.BenefitPayBalance3BS;
/*    */ import com.insigma.siis.local.business.oldage.bs.BenefitPayBalanceDTO;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class BenefitPayBalance3VS
/*    */   extends VSSupport
/*    */ {
/*    */   public void payBalance(Long aae002, String aaa036s) throws AppException {
/* 18 */     BenefitPayBalanceDTO dto = new BenefitPayBalanceDTO();
/* 19 */     dto.setAae002(aae002);
/* 20 */     dto.setAaa036s(aaa036s);
/*    */     
/* 22 */     BenefitPayBalance3BS bs = new BenefitPayBalance3BS();
/* 23 */     bs.payBalance(dto);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void rollback(Long eaz035) throws AppException {
/* 33 */     BenefitPayBalanceDTO dto = new BenefitPayBalanceDTO();
/* 34 */     dto.setEaz035(eaz035);
/*    */     
/* 36 */     BenefitPayBalance3BS bs = new BenefitPayBalance3BS();
/* 37 */     bs.rollback(dto);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\benefitpaybalance3\BenefitPayBalance3VS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
