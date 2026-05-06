/*    */ package WEB.com.insigma.siis.local.module.landtransmgmt.allaroundquery;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.landtransmgmt.bs.AllAroundQueryBS;
/*    */ import com.insigma.siis.local.business.landtransmgmt.bs.AllAroundQueryDTO;
/*    */ import com.insigma.siis.local.business.oldage.bs.HistoryPayInfoDTO;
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
/*    */ 
/*    */ 
/*    */ public class AllAroundQueryVS
/*    */   extends VSSupport
/*    */ {
/*    */   public AllAroundQueryDTO loadBasicMessage(Long aac001) throws AppException {
/* 24 */     AllAroundQueryBS allAroundQueryBS = new AllAroundQueryBS();
/* 25 */     return allAroundQueryBS.loadBasicMessage(aac001);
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
/*    */   
/*    */   public AllAroundQueryDTO loadRetireMessage(Long aac001) throws AppException {
/* 40 */     AllAroundQueryBS allAroundQueryBS = new AllAroundQueryBS();
/* 41 */     return allAroundQueryBS.loadRetireMessage(aac001);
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
/*    */   
/*    */   public AllAroundQueryDTO loadBenefitPayMessage(Long aac001) throws AppException {
/* 56 */     AllAroundQueryBS allAroundQueryBS = new AllAroundQueryBS();
/* 57 */     return allAroundQueryBS.loadBenefitPayMessage(aac001);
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
/*    */   public AllAroundQueryDTO loadRetrieAccountInfo(Long aac001) throws AppException {
/* 70 */     AllAroundQueryBS allAroundQueryBS = new AllAroundQueryBS();
/* 71 */     return allAroundQueryBS.loadRetrieAccountInfo(aac001);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public List<HistoryPayInfoDTO> retrieveHisPayInfo(Long aac001, Long eaz047) throws AppException {
/* 82 */     return (new AllAroundQueryBS()).retrieveHisPayInfo(aac001, eaz047);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\landtransmgmt\allaroundquery\AllAroundQueryVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
