/*    */ package WEB.com.insigma.siis.local.module.injurymgmt.monthsettlementverify;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.injury.bs.MonthSettlementVerifyBS;
/*    */ import com.insigma.siis.local.business.injury.bs.MonthSettlementVerifyDTO;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class MonthSettlementVerifyVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<?> query(MonthSettlementVerifyDTO amdto) throws AppException {
/* 18 */     MonthSettlementVerifyBS amvbs = new MonthSettlementVerifyBS();
/* 19 */     return amvbs.query(amdto);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public MonthSettlementVerifyDTO queryItem(MonthSettlementVerifyDTO amdto) {
/* 27 */     return (new MonthSettlementVerifyBS()).queryItem(amdto);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(MonthSettlementVerifyDTO amdto) throws AppException {
/* 35 */     MonthSettlementVerifyBS amvbs = new MonthSettlementVerifyBS();
/* 36 */     if (amdto.getFlag().equals("1")) {
/* 37 */       amvbs.save(amdto);
/*    */     }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 44 */     if (amdto.getFlag().equals("2"))
/* 45 */       amvbs.saveNoPass(amdto); 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\injurymgmt\monthsettlementverify\MonthSettlementVerifyVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
