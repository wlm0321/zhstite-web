/*    */ package WEB.com.insigma.siis.local.module.injurymgmt.injuryyearlyverify;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.injury.bs.InjuryYearlyDTO;
/*    */ import com.insigma.siis.local.business.injury.bs.InjuryYearlyVerifyBS;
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
/*    */ public class InjuryYearlyVerifyVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<?> query(InjuryYearlyDTO redto) throws AppException {
/* 23 */     InjuryYearlyVerifyBS ayvbs = new InjuryYearlyVerifyBS();
/* 24 */     return ayvbs.query(redto);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(InjuryYearlyDTO redto) throws Exception {
/* 33 */     InjuryYearlyVerifyBS ayvbs = new InjuryYearlyVerifyBS();
/* 34 */     if (redto.getFlag().equals("1")) {
/* 35 */       ayvbs.save(redto);
/*    */ 
/*    */     
/*    */     }
/*    */     else {
/*    */ 
/*    */       
/* 42 */       ayvbs.unsave(redto);
/*    */     } 
/*    */   }
/*    */   
/*    */   public List allocateYearlyList(InjuryYearlyDTO redto) throws AppException {
/* 47 */     InjuryYearlyVerifyBS ambs = new InjuryYearlyVerifyBS();
/* 48 */     return ambs.allocateYearlyList(redto);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\injurymgmt\injuryyearlyverify\InjuryYearlyVerifyVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
