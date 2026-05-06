/*    */ package WEB.com.insigma.siis.local.module.cardmgmt.cardterminate;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.siis.local.business.archivesmgmt.cardmgmt.bs.TerminateCardEventBS;
/*    */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*    */ import com.insigma.siis.local.module.cardmgmt.cardterminate.CardTerminateVS;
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
/* 74 */     if (aaz309.equalsIgnoreCase("AC93")) {
/* 75 */       TerminateCardEventBS bs = new TerminateCardEventBS();
/*    */       try {
/* 77 */         bs.load(aaz308);
/*    */       }
/* 79 */       catch (Exception e) {
/* 80 */         throw new AppException("鑾峰彇浜嬩欢ID鍑洪敊", e);
/*    */       } 
/*    */       try {
/* 83 */         bs.setAaz308(aaz308);
/* 84 */         bs.audit();
/* 85 */       } catch (Exception e) {
/* 86 */         throw new AppException("淇濆瓨浜嬩欢鍑洪敊", e);
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\cardmgmt\cardterminate\CardTerminateVS$1.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
