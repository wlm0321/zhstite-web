/*    */ package WEB.com.insigma.siis.local.module.civilmgmt.medicalrescuepaybalance;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.civilmgmt.benefitpaybalance.MedicalRescuePayBalanceBS;
/*    */ import com.insigma.siis.local.business.oldage.bs.BenefitPayBalanceDTO;
/*    */ import com.insigma.siis.local.module.civilmgmt.medicalrescuepaybalance.MedicalRescuePayBalanceDTO;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class MedicalRescuePayBalanceVS
/*    */   extends VSSupport
/*    */ {
/*    */   public void payBalance(MedicalRescuePayBalanceDTO mrdto) throws AppException {
/* 17 */     BenefitPayBalanceDTO dto = new BenefitPayBalanceDTO();
/* 18 */     dto.setAae002(mrdto.getAae002());
/*    */     
/* 20 */     MedicalRescuePayBalanceBS bs = new MedicalRescuePayBalanceBS();
/* 21 */     bs.payBalance(mrdto.getAae002(), mrdto.getAab301());
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\civilmgmt\medicalrescuepaybalance\MedicalRescuePayBalanceVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
