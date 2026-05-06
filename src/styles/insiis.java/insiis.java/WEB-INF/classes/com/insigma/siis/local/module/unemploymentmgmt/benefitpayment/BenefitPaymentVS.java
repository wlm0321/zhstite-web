/*    */ package WEB.com.insigma.siis.local.module.unemploymentmgmt.benefitpayment;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.unemployment.bs.BenefitPaymentBS;
/*    */ 
/*    */ public class BenefitPaymentVS
/*    */   extends VSSupport {
/*    */   public void dochanges(Long aae002) throws AppException {
/* 10 */     BenefitPaymentBS BS = new BenefitPaymentBS();
/* 11 */     BS.dochanges(aae002);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void payBalance(Long aae002) throws AppException {
/* 20 */     BenefitPaymentBS BS = new BenefitPaymentBS();
/* 21 */     BS.payBalance(aae002);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void rollback(Long aae002) throws AppException {
/* 31 */     BenefitPaymentBS BS = new BenefitPaymentBS();
/* 32 */     BS.rollback(aae002);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\modul\\unemploymentmgmt\benefitpayment\BenefitPaymentVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
