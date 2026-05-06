/*    */ package WEB.com.insigma.siis.local.module.suburbiamgmt.benefitpaybalance;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.suburbiamgmt.bs.BenefitPayBalanceBS;
/*    */ import com.insigma.siis.local.business.suburbiamgmt.bs.BenefitPayBalanceDTO;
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
/*    */ public class BenefitPayBalanceVS
/*    */   extends VSSupport
/*    */ {
/*    */   public void payBalance(Long aae002) throws AppException {
/* 21 */     BenefitPayBalanceDTO dto = new BenefitPayBalanceDTO();
/* 22 */     dto.setAae002(aae002);
/*    */     
/* 24 */     BenefitPayBalanceBS bs = new BenefitPayBalanceBS();
/* 25 */     bs.payBalance(dto);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void rollback(Long eaz035) throws AppException {
/* 35 */     BenefitPayBalanceDTO dto = new BenefitPayBalanceDTO();
/* 36 */     dto.setEaz035(eaz035);
/*    */     
/* 38 */     BenefitPayBalanceBS bs = new BenefitPayBalanceBS();
/* 39 */     bs.rollback(dto);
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
/* 50 */     BenefitPayBalanceDTO dto = new BenefitPayBalanceDTO();
/* 51 */     dto.setAae002(aae002);
/*    */     
/* 53 */     BenefitPayBalanceBS bs = new BenefitPayBalanceBS();
/* 54 */     bs.transfer(dto);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\suburbiamgmt\benefitpaybalance\BenefitPayBalanceVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
