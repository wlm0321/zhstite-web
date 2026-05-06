/*    */ package WEB.com.insigma.siis.local.module.injurymgmt.allaroundquery;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.injury.bs.AllAroundQueryBS;
/*    */ import com.insigma.siis.local.business.injury.bs.AllAroundQueryDTO;
/*    */ import com.insigma.siis.local.business.injury.bs.InjuryMessageQueryDTO;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class AllAroundQueryVS
/*    */   extends VSSupport
/*    */ {
/*    */   public AllAroundQueryDTO loadBasicMessage(Long aac001) throws AppException {
/* 21 */     AllAroundQueryBS allAroundQueryBS = new AllAroundQueryBS();
/* 22 */     return allAroundQueryBS.loadBasicMessage(aac001);
/*    */   }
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
/*    */   public InjuryMessageQueryDTO loadInjuryMessage(Long aac001) throws AppException {
/* 36 */     AllAroundQueryBS allAroundQueryBS = new AllAroundQueryBS();
/* 37 */     return allAroundQueryBS.loadInjuryMessage(aac001);
/*    */   }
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
/*    */   public InjuryMessageQueryDTO loadConfirmMessage(Long aac001) throws AppException {
/* 50 */     AllAroundQueryBS allAroundQueryBS = new AllAroundQueryBS();
/* 51 */     return allAroundQueryBS.loadConfirmMessage(aac001);
/*    */   }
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
/*    */   public InjuryMessageQueryDTO loadMedFeeMessage(Long aac001) throws AppException {
/* 64 */     AllAroundQueryBS allAroundQueryBS = new AllAroundQueryBS();
/* 65 */     return allAroundQueryBS.loadMedFeeMessage(aac001);
/*    */   }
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
/*    */   public InjuryMessageQueryDTO loadBenefitPayMessage(Long aac001) throws AppException {
/* 78 */     AllAroundQueryBS allAroundQueryBS = new AllAroundQueryBS();
/* 79 */     return allAroundQueryBS.loadBenefitPayMessage(aac001);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\injurymgmt\allaroundquery\AllAroundQueryVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
