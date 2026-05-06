/*    */ package WEB.com.insigma.siis.local.module.oldagemgmt.benefitrecoverby221;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*    */ import com.insigma.siis.local.business.oldage.bs.BenefitRecoverEventBS;
/*    */ import com.insigma.siis.local.business.oldage.bs.BenefitTerminateEventBS;
/*    */ import com.insigma.siis.local.module.oldagemgmt.benefitrecoverby221.BenefitRecoverBy221VS;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ final class null
/*    */   implements IEventAudit
/*    */ {
/*    */   public void eventAudit(Long aaz308, String aaz309) throws AppException {
/* 89 */     if (aaz309.equalsIgnoreCase("ACD7")) {
/* 90 */       BenefitRecoverEventBS benefitRecoverEventBS = new BenefitRecoverEventBS();
/* 91 */       benefitRecoverEventBS.load(aaz308);
/* 92 */       benefitRecoverEventBS.audit();
/*    */     } 
/* 94 */     if (aaz309.equalsIgnoreCase("IC05")) {
/* 95 */       BenefitTerminateEventBS benefitTerminateEventBS = new BenefitTerminateEventBS();
/* 96 */       benefitTerminateEventBS.load(aaz308);
/* 97 */       benefitTerminateEventBS.audit();
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\benefitrecoverby221\BenefitRecoverBy221VS$1.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
