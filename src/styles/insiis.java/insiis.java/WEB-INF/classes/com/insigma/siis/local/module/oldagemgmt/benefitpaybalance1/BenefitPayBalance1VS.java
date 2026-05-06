/*    */ package WEB.com.insigma.siis.local.module.oldagemgmt.benefitpaybalance1;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.oldage.bs.BenefitPayBalance1BS;
/*    */ import com.insigma.siis.local.business.oldage.bs.BenefitPayBalanceDTO;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class BenefitPayBalance1VS
/*    */   extends VSSupport
/*    */ {
/*    */   public void payBalance(Long aae002, String aaa036s) throws AppException {
/* 17 */     BenefitPayBalanceDTO dto = new BenefitPayBalanceDTO();
/* 18 */     dto.setAae002(aae002);
/* 19 */     dto.setAaa036s(aaa036s);
/*    */     
/* 21 */     BenefitPayBalance1BS bs = new BenefitPayBalance1BS();
/* 22 */     bs.payBalance(dto);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void rollback(Long eaz035) throws AppException {
/* 32 */     BenefitPayBalanceDTO dto = new BenefitPayBalanceDTO();
/* 33 */     dto.setEaz035(eaz035);
/*    */     
/* 35 */     BenefitPayBalance1BS bs = new BenefitPayBalance1BS();
/* 36 */     bs.rollback(dto);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\benefitpaybalance1\BenefitPayBalance1VS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
