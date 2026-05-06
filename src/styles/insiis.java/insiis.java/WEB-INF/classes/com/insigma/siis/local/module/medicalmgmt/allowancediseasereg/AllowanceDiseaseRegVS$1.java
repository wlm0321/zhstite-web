/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.allowancediseasereg;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs.AllowanceDiseaseRegBS;
/*    */ import com.insigma.siis.local.module.medicalmgmt.allowancediseasereg.AllowanceDiseaseRegVS;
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
/*    */   public void eventAudit(Long aaz308, String aaz267) throws AppException {
/* 28 */     if (aaz267.equalsIgnoreCase("KC41")) {
/* 29 */       AllowanceDiseaseRegBS bs = new AllowanceDiseaseRegBS();
/*    */       try {
/* 31 */         bs.load(aaz308);
/* 32 */       } catch (Exception e) {
/* 33 */         throw new AppException("鑾峰彇浜嬩欢ID鍑洪敊", e);
/*    */       } 
/*    */       try {
/* 36 */         bs.setAaz308(aaz308);
/* 37 */         bs.audit();
/* 38 */       } catch (Exception e) {
/* 39 */         throw new AppException("淇濆瓨浜嬩欢鍑洪敊", e);
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\allowancediseasereg\AllowanceDiseaseRegVS$1.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
