/*    */ package WEB.com.insigma.siis.local.module.oldagemgmt.benefitpaybalance2;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.oldage.bs.BenefitPayBalanceBS2;
/*    */ import com.insigma.siis.local.business.oldage.bs.BenefitPayBalanceDTO;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class BenefitPayBalanceVS2
/*    */   extends VSSupport
/*    */ {
/*    */   public void payBalance(Long aae002) throws AppException {
/* 18 */     BenefitPayBalanceDTO dto = new BenefitPayBalanceDTO();
/* 19 */     dto.setAae002(aae002);
/*    */     
/* 21 */     BenefitPayBalanceBS2 bs = new BenefitPayBalanceBS2();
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
/* 35 */     BenefitPayBalanceBS2 bs = new BenefitPayBalanceBS2();
/* 36 */     bs.rollback(dto);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void transfer(Long aae002) throws AppException {
/* 47 */     BenefitPayBalanceDTO dto = new BenefitPayBalanceDTO();
/* 48 */     dto.setAae002(aae002);
/*    */     
/* 50 */     BenefitPayBalanceBS2 bs = new BenefitPayBalanceBS2();
/* 51 */     bs.transfer(dto);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\benefitpaybalance2\BenefitPayBalanceVS2.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
