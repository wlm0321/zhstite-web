/*    */ package WEB.com.insigma.siis.local.business.zerobalance;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.util.GlobalNames;
/*    */ import com.insigma.siis.local.business.zerobalance.ITrade;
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
/*    */ public class TradeService
/*    */ {
/*    */   private static com.insigma.siis.local.business.zerobalance.TradeService ts;
/*    */   
/*    */   public static com.insigma.siis.local.business.zerobalance.TradeService getInstance() {
/* 25 */     if (ts == null) {
/* 26 */       ts = new com.insigma.siis.local.business.zerobalance.TradeService();
/*    */     }
/* 28 */     return ts;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public ITrade getITrade() throws AppException {
/* 37 */     String className = (String)GlobalNames.sysConfig.get("TRADE_CLASS");
/* 38 */     if (className == null) {
/* 39 */       className = "com.insigma.siis.local.business.zerobalance.SocketTrade";
/*    */     }
/* 41 */     return getITrade(className);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public ITrade getITrade(String className) throws AppException {
/* 50 */     ITrade trade = null;
/*    */     try {
/* 52 */       trade = (ITrade)Class.forName(className).newInstance();
/* 53 */     } catch (Exception e) {
/* 54 */       e.printStackTrace();
/* 55 */       throw new AppException("鍒涘缓浜ゆ槗鍙戦€佺被鏃跺彂鐢熶簡寮傚父锛?, e);
/*    */     } 
/* 57 */     return trade;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\zerobalance\TradeService.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
